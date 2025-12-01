package org.altbeacon.beacon.service;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.bluetooth.le.ScanResult;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.altbeacon.beacon.BeaconLocalBroadcastProcessor;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.logging.LogManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ScanJobScheduler {
    private static final long MIN_MILLIS_BETWEEN_SCAN_JOB_SCHEDULING = 10000;
    private static final Object SINGLETON_LOCK = new Object();
    private static final String TAG = "ScanJobScheduler";
    private static volatile ScanJobScheduler sInstance = null;
    private BeaconLocalBroadcastProcessor mBeaconNotificationProcessor;
    private Long mScanJobScheduleTime = 0L;
    private List<ScanResult> mBackgroundScanResultQueue = new ArrayList();
    private boolean mBackgroundScanJobFirstRun = true;

    public static ScanJobScheduler getInstance() {
        ScanJobScheduler scanJobScheduler = sInstance;
        if (scanJobScheduler == null) {
            synchronized (SINGLETON_LOCK) {
                scanJobScheduler = sInstance;
                if (scanJobScheduler == null) {
                    scanJobScheduler = new ScanJobScheduler();
                    sInstance = scanJobScheduler;
                }
            }
        }
        return scanJobScheduler;
    }

    private ScanJobScheduler() {
    }

    void ensureNotificationProcessorSetup(Context context) {
        if (this.mBeaconNotificationProcessor == null) {
            this.mBeaconNotificationProcessor = BeaconLocalBroadcastProcessor.getInstance(context);
        }
        this.mBeaconNotificationProcessor.register();
    }

    List<ScanResult> dumpBackgroundScanResultQueue() {
        List<ScanResult> list = this.mBackgroundScanResultQueue;
        this.mBackgroundScanResultQueue = new ArrayList();
        return list;
    }

    private void applySettingsToScheduledJob(Context context, BeaconManager beaconManager, ScanState scanState) {
        scanState.applyChanges(beaconManager);
        String str = TAG;
        boolean z = false;
        LogManager.d(str, "Applying scan job settings with background mode " + scanState.getBackgroundMode(), new Object[0]);
        if (this.mBackgroundScanJobFirstRun && scanState.getBackgroundMode().booleanValue()) {
            LogManager.d(str, "This is the first time we schedule a job and we are in background, set immediate scan flag to true in order to trigger the HW filter install.", new Object[0]);
            z = true;
        }
        schedule(context, scanState, z);
    }

    public void applySettingsToScheduledJob(Context context, BeaconManager beaconManager) {
        LogManager.d(TAG, "Applying settings to ScanJob", new Object[0]);
        applySettingsToScheduledJob(context, beaconManager, ScanState.restore(context));
    }

    public void cancelSchedule(Context context) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.cancel(ScanJob.getImmediateScanJobId(context));
        jobScheduler.cancel(ScanJob.getPeriodicScanJobId(context));
        BeaconLocalBroadcastProcessor beaconLocalBroadcastProcessor = this.mBeaconNotificationProcessor;
        if (beaconLocalBroadcastProcessor != null) {
            beaconLocalBroadcastProcessor.unregister();
        }
        this.mBackgroundScanJobFirstRun = true;
    }

    public void scheduleAfterBackgroundWakeup(Context context, List<ScanResult> list) {
        if (list != null) {
            this.mBackgroundScanResultQueue.addAll(list);
        }
        synchronized (this) {
            if (System.currentTimeMillis() - this.mScanJobScheduleTime.longValue() > 10000) {
                LogManager.d(TAG, "scheduling an immediate scan job because last did " + (System.currentTimeMillis() - this.mScanJobScheduleTime.longValue()) + "millis ago.", new Object[0]);
                this.mScanJobScheduleTime = Long.valueOf(System.currentTimeMillis());
                schedule(context, ScanState.restore(context), true);
                return;
            }
            LogManager.d(TAG, "Not scheduling an immediate scan job because we just did recently.", new Object[0]);
        }
    }

    public void forceScheduleNextScan(Context context) {
        schedule(context, ScanState.restore(context), false);
    }

    public void scheduleForIntentScanStrategy(Context context) {
        JobInfo.Builder extras = new JobInfo.Builder(ScanJob.getPeriodicScanJobId(context), new ComponentName(context, (Class<?>) ScanJob.class)).setPersisted(true).setExtras(new PersistableBundle());
        extras.setPeriodic(900000L, 0L).build();
        JobInfo jobInfoBuild = extras.build();
        String str = TAG;
        LogManager.d(str, "Scheduling periodic ScanJob " + jobInfoBuild + " to run every 15 minutes", new Object[0]);
        int iSchedule = ((JobScheduler) context.getSystemService("jobscheduler")).schedule(jobInfoBuild);
        if (iSchedule < 0) {
            LogManager.e(str, "Failed to schedule a periodic scan job to look for region exits. Error: " + iSchedule, new Object[0]);
        }
    }

    private void schedule(Context context, ScanState scanState, boolean z) {
        long jElapsedRealtime;
        ensureNotificationProcessorSetup(context);
        long scanJobIntervalMillis = scanState.getScanJobIntervalMillis() - scanState.getScanJobRuntimeMillis();
        if (z) {
            LogManager.d(TAG, "We just woke up in the background based on a new scan result or first run of the app. Start scan job immediately.", new Object[0]);
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = scanJobIntervalMillis > 0 ? SystemClock.elapsedRealtime() % scanState.getScanJobIntervalMillis() : 0L;
            if (jElapsedRealtime < 50) {
                jElapsedRealtime = 50;
            }
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (scanState.getMonitoringStatus().regions().size() + scanState.getRangedRegionState().size() > 0) {
            if (!z && scanState.getBackgroundMode().booleanValue()) {
                LogManager.d(TAG, "Not scheduling an immediate scan because we are in background mode.   Cancelling existing immediate ScanJob.", new Object[0]);
                jobScheduler.cancel(ScanJob.getImmediateScanJobId(context));
            } else if (jElapsedRealtime < scanState.getScanJobIntervalMillis() - 50) {
                String str = TAG;
                LogManager.d(str, "Scheduling immediate ScanJob to run in " + jElapsedRealtime + " millis", new Object[0]);
                int iSchedule = jobScheduler.schedule(new JobInfo.Builder(ScanJob.getImmediateScanJobId(context), new ComponentName(context, (Class<?>) ScanJob.class)).setPersisted(true).setExtras(new PersistableBundle()).setMinimumLatency(jElapsedRealtime).setOverrideDeadline(jElapsedRealtime).build());
                if (iSchedule < 0) {
                    LogManager.e(str, "Failed to schedule an immediate scan job.  Beacons will not be detected. Error: " + iSchedule, new Object[0]);
                } else if (this.mBackgroundScanJobFirstRun) {
                    LogManager.d(str, "First immediate scan job scheduled successful, change the flag to false.", new Object[0]);
                    this.mBackgroundScanJobFirstRun = false;
                }
            } else {
                LogManager.d(TAG, "Not scheduling immediate scan, assuming periodic is about to run", new Object[0]);
            }
            JobInfo.Builder extras = new JobInfo.Builder(ScanJob.getPeriodicScanJobId(context), new ComponentName(context, (Class<?>) ScanJob.class)).setPersisted(true).setExtras(new PersistableBundle());
            extras.setPeriodic(scanState.getScanJobIntervalMillis(), 0L).build();
            JobInfo jobInfoBuild = extras.build();
            String str2 = TAG;
            LogManager.d(str2, "Scheduling periodic ScanJob " + jobInfoBuild + " to run every " + scanState.getScanJobIntervalMillis() + " millis", new Object[0]);
            int iSchedule2 = jobScheduler.schedule(jobInfoBuild);
            if (iSchedule2 < 0) {
                LogManager.e(str2, "Failed to schedule a periodic scan job.  Beacons will not be detected. Error: " + iSchedule2, new Object[0]);
                return;
            }
            return;
        }
        LogManager.d(TAG, "We are not monitoring or ranging any regions.  We are going to cancel all scan jobs.", new Object[0]);
        jobScheduler.cancel(ScanJob.getImmediateScanJobId(context));
        jobScheduler.cancel(ScanJob.getPeriodicScanJobId(context));
        new ScanHelper(context).stopAndroidOBackgroundScan();
    }
}
