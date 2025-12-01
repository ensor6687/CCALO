package org.altbeacon.beacon.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.SystemClock;
import java.util.ArrayList;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BuildConfig;
import org.altbeacon.beacon.distance.ModelSpecificDistanceCalculator;
import org.altbeacon.beacon.logging.LogManager;
import org.altbeacon.beacon.utils.ProcessUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ScanJob extends JobService {
    private static final String TAG = "ScanJob";
    private static int sOverrideImmediateScanJobId = -1;
    private static int sOverridePeriodicScanJobId = -1;
    private ScanHelper mScanHelper;
    private ScanState mScanState = null;
    private Handler mStopHandler = new Handler();
    private boolean mInitialized = false;
    private boolean mStopCalled = false;

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        LogManager.i(TAG, "ScanJob Lifecycle START: " + this, new Object[0]);
        this.mStopCalled = false;
        new Thread(new AnonymousClass1(jobParameters)).start();
        return true;
    }

    /* renamed from: org.altbeacon.beacon.service.ScanJob$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ JobParameters val$jobParameters;

        AnonymousClass1(JobParameters jobParameters) {
            this.val$jobParameters = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zStartScanning;
            IntentScanStrategyCoordinator intentScanStrategyCoordinator = BeaconManager.getInstanceForApplication(ScanJob.this).getIntentScanStrategyCoordinator();
            if (intentScanStrategyCoordinator == null) {
                if (!ScanJob.this.initialzeScanHelper()) {
                    LogManager.e(ScanJob.TAG, "Cannot allocate a scanner to look for beacons.  System resources are low.", new Object[0]);
                    ScanJob.this.jobFinished(this.val$jobParameters, false);
                }
                ScanJobScheduler.getInstance().ensureNotificationProcessorSetup(ScanJob.this.getApplicationContext());
                if (this.val$jobParameters.getJobId() == ScanJob.getImmediateScanJobId(ScanJob.this)) {
                    LogManager.i(ScanJob.TAG, "Running immediate scan job: instance is " + ScanJob.this, new Object[0]);
                } else {
                    LogManager.i(ScanJob.TAG, "Running periodic scan job: instance is " + ScanJob.this, new Object[0]);
                }
                ArrayList<ScanResult> arrayList = new ArrayList(ScanJobScheduler.getInstance().dumpBackgroundScanResultQueue());
                LogManager.d(ScanJob.TAG, "Processing %d queued scan results", Integer.valueOf(arrayList.size()));
                for (ScanResult scanResult : arrayList) {
                    ScanRecord scanRecord = scanResult.getScanRecord();
                    if (scanRecord != null && ScanJob.this.mScanHelper != null) {
                        ScanJob.this.mScanHelper.processScanResult(scanResult.getDevice(), scanResult.getRssi(), scanRecord.getBytes(), (scanResult.getTimestampNanos() / 1000000) + (System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                    }
                }
                LogManager.d(ScanJob.TAG, "Done processing queued scan results", new Object[0]);
                synchronized (ScanJob.this) {
                    if (ScanJob.this.mStopCalled) {
                        LogManager.d(ScanJob.TAG, "Quitting scan job before we even start.  Somebody told us to stop.", new Object[0]);
                        ScanJob.this.jobFinished(this.val$jobParameters, false);
                        return;
                    }
                    if (ScanJob.this.mInitialized) {
                        LogManager.d(ScanJob.TAG, "Scanning already started.  Resetting for current parameters", new Object[0]);
                        zStartScanning = ScanJob.this.restartScanning();
                    } else {
                        zStartScanning = ScanJob.this.startScanning();
                    }
                    ScanJob.this.mStopHandler.removeCallbacksAndMessages(null);
                    if (zStartScanning) {
                        if (ScanJob.this.mScanState != null) {
                            LogManager.i(ScanJob.TAG, "Scan job running for " + ScanJob.this.mScanState.getScanJobRuntimeMillis() + " millis", new Object[0]);
                            ScanJob.this.mStopHandler.postDelayed(new Runnable() { // from class: org.altbeacon.beacon.service.ScanJob.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    LogManager.i(ScanJob.TAG, "Scan job runtime expired: " + ScanJob.this, new Object[0]);
                                    ScanJob.this.stopScanning();
                                    ScanJob.this.mScanState.save();
                                    ScanJob.this.jobFinished(AnonymousClass1.this.val$jobParameters, false);
                                    ScanJob.this.mStopHandler.post(new Runnable() { // from class: org.altbeacon.beacon.service.ScanJob.1.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ScanJob.this.scheduleNextScan();
                                        }
                                    });
                                }
                            }, ScanJob.this.mScanState.getScanJobRuntimeMillis());
                        }
                    } else {
                        LogManager.i(ScanJob.TAG, "Scanning not started so Scan job is complete.", new Object[0]);
                        ScanJob.this.stopScanning();
                        ScanJob.this.mScanState.save();
                        LogManager.d(ScanJob.TAG, "ScanJob Lifecycle STOP (start fail): " + ScanJob.this, new Object[0]);
                        ScanJob.this.jobFinished(this.val$jobParameters, false);
                    }
                    return;
                }
            }
            synchronized (ScanJob.this) {
                if (ScanJob.this.mStopCalled) {
                    LogManager.d(ScanJob.TAG, "Quitting scan job before we even start.  Somebody told us to stop.", new Object[0]);
                    ScanJob.this.jobFinished(this.val$jobParameters, false);
                } else {
                    LogManager.d(ScanJob.TAG, "Scan job calling IntentScanStrategyCoordinator", new Object[0]);
                    intentScanStrategyCoordinator.performPeriodicProcessing(ScanJob.this);
                    LogManager.d(ScanJob.TAG, "Scan job finished.  Calling jobFinished", new Object[0]);
                    ScanJob.this.jobFinished(this.val$jobParameters, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNextScan() {
        ScanState scanState = this.mScanState;
        if (scanState != null) {
            if (!scanState.getBackgroundMode().booleanValue()) {
                LogManager.d(TAG, "In foreground mode, schedule next scan", new Object[0]);
                ScanJobScheduler.getInstance().forceScheduleNextScan(this);
            } else {
                startPassiveScanIfNeeded();
            }
        }
    }

    private void startPassiveScanIfNeeded() {
        if (this.mScanState != null) {
            String str = TAG;
            LogManager.d(str, "Checking to see if we need to start a passive scan", new Object[0]);
            if (this.mScanState.getMonitoringStatus().insideAnyRegion()) {
                LogManager.i(str, "We are inside a beacon region.  We will not scan between cycles.", new Object[0]);
                return;
            }
            ScanHelper scanHelper = this.mScanHelper;
            if (scanHelper != null) {
                scanHelper.startAndroidOBackgroundScan(this.mScanState.getBeaconParsers());
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        String str = TAG;
        LogManager.d(str, "onStopJob called", new Object[0]);
        synchronized (this) {
            this.mStopCalled = true;
            if (jobParameters.getJobId() == getPeriodicScanJobId(this)) {
                LogManager.i(str, "onStopJob called for periodic scan " + this, new Object[0]);
            } else {
                LogManager.i(str, "onStopJob called for immediate scan " + this, new Object[0]);
            }
            LogManager.i(str, "ScanJob Lifecycle STOP: " + this, new Object[0]);
            this.mStopHandler.removeCallbacksAndMessages(null);
            if (BeaconManager.getInstanceForApplication(this).getIntentScanStrategyCoordinator() != null) {
                LogManager.d(str, "ScanJob completed for intent scan strategy.", new Object[0]);
                return false;
            }
            stopScanning();
            startPassiveScanIfNeeded();
            ScanHelper scanHelper = this.mScanHelper;
            if (scanHelper != null) {
                scanHelper.terminateThreads();
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopScanning() {
        this.mInitialized = false;
        if (this.mScanHelper != null) {
            this.mScanHelper.stopAndroidOBackgroundScan();
            if (this.mScanHelper.getCycledScanner() != null) {
                this.mScanHelper.getCycledScanner().stop();
                this.mScanHelper.getCycledScanner().destroy();
            }
        }
        LogManager.d(TAG, "Scanning stopped", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean initialzeScanHelper() {
        ScanState scanStateRestore = ScanState.restore(this);
        this.mScanState = scanStateRestore;
        if (scanStateRestore == null) {
            return false;
        }
        ScanHelper scanHelper = new ScanHelper(this);
        this.mScanState.setLastScanStartTimeMillis(System.currentTimeMillis());
        scanHelper.setMonitoringStatus(this.mScanState.getMonitoringStatus());
        scanHelper.setRangedRegionState(this.mScanState.getRangedRegionState());
        scanHelper.setBeaconParsers(this.mScanState.getBeaconParsers());
        scanHelper.setExtraDataBeaconTracker(this.mScanState.getExtraBeaconDataTracker());
        if (scanHelper.getCycledScanner() == null) {
            try {
                scanHelper.createCycledLeScanner(this.mScanState.getBackgroundMode().booleanValue(), null);
            } catch (OutOfMemoryError unused) {
                LogManager.w(TAG, "Failed to create CycledLeScanner thread.", new Object[0]);
                return false;
            }
        }
        this.mScanHelper = scanHelper;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean restartScanning() {
        if (this.mScanState == null || this.mScanHelper == null) {
            return false;
        }
        this.mScanHelper.stopAndroidOBackgroundScan();
        long jLongValue = (this.mScanState.getBackgroundMode().booleanValue() ? this.mScanState.getBackgroundScanPeriod() : this.mScanState.getForegroundScanPeriod()).longValue();
        long jLongValue2 = (this.mScanState.getBackgroundMode().booleanValue() ? this.mScanState.getBackgroundBetweenScanPeriod() : this.mScanState.getForegroundBetweenScanPeriod()).longValue();
        if (this.mScanHelper.getCycledScanner() != null) {
            this.mScanHelper.getCycledScanner().setScanPeriods(jLongValue, jLongValue2, this.mScanState.getBackgroundMode().booleanValue());
        }
        this.mInitialized = true;
        if (jLongValue <= 0) {
            LogManager.w(TAG, "Starting scan with scan period of zero.  Exiting ScanJob.", new Object[0]);
            if (this.mScanHelper.getCycledScanner() != null) {
                this.mScanHelper.getCycledScanner().stop();
            }
            return false;
        }
        if (this.mScanHelper.getRangedRegionState().size() > 0 || this.mScanHelper.getMonitoringStatus().regions().size() > 0) {
            if (this.mScanHelper.getCycledScanner() != null) {
                this.mScanHelper.getCycledScanner().start();
            }
            return true;
        }
        if (this.mScanHelper.getCycledScanner() != null) {
            this.mScanHelper.getCycledScanner().stop();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean startScanning() {
        BeaconManager instanceForApplication = BeaconManager.getInstanceForApplication(getApplicationContext());
        instanceForApplication.setScannerInSameProcess(true);
        if (instanceForApplication.isMainProcess()) {
            LogManager.i(TAG, "scanJob version %s is starting up on the main process", BuildConfig.VERSION_NAME);
        } else {
            String str = TAG;
            LogManager.i(str, "beaconScanJob library version %s is starting up on a separate process", BuildConfig.VERSION_NAME);
            ProcessUtils processUtils = new ProcessUtils(this);
            LogManager.i(str, "beaconScanJob PID is " + processUtils.getPid() + " with process name " + processUtils.getProcessName(), new Object[0]);
        }
        Beacon.setDistanceCalculator(new ModelSpecificDistanceCalculator(this, BeaconManager.getDistanceModelUpdateUrl()));
        return restartScanning();
    }

    public static void setOverrideImmediateScanJobId(int i) {
        sOverrideImmediateScanJobId = i;
    }

    public static void setOverridePeriodicScanJobId(int i) {
        sOverridePeriodicScanJobId = i;
    }

    public static int getImmediateScanJobId(Context context) {
        if (sOverrideImmediateScanJobId >= 0) {
            LogManager.i(TAG, "Using ImmediateScanJobId from static override: " + sOverrideImmediateScanJobId, new Object[0]);
            return sOverrideImmediateScanJobId;
        }
        return getJobIdFromManifest(context, "immediateScanJobId");
    }

    public static int getPeriodicScanJobId(Context context) {
        if (sOverrideImmediateScanJobId >= 0) {
            LogManager.i(TAG, "Using PeriodicScanJobId from static override: " + sOverridePeriodicScanJobId, new Object[0]);
            return sOverridePeriodicScanJobId;
        }
        return getJobIdFromManifest(context, "periodicScanJobId");
    }

    private static int getJobIdFromManifest(Context context, String str) throws PackageManager.NameNotFoundException {
        ServiceInfo serviceInfo;
        try {
            serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ScanJob.class), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            serviceInfo = null;
        }
        if (serviceInfo != null && ((PackageItemInfo) serviceInfo).metaData != null && ((PackageItemInfo) serviceInfo).metaData.get(str) != null) {
            int i = ((PackageItemInfo) serviceInfo).metaData.getInt(str);
            LogManager.i(TAG, "Using " + str + " from manifest: " + i, new Object[0]);
            return i;
        }
        throw new RuntimeException("Cannot get job id from manifest.  Make sure that the " + str + " is configured in the manifest for the ScanJob.");
    }
}
