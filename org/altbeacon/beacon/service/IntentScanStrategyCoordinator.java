package org.altbeacon.beacon.service;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.distance.ModelSpecificDistanceCalculator;
import org.altbeacon.beacon.logging.LogManager;

/* compiled from: IntentScanStrategyCoordinator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020%J\u0012\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020(H\u0002J\u000e\u0010*\u001a\u00020%2\u0006\u0010\u0002\u001a\u00020\u0003J\u0018\u0010+\u001a\u00020%2\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0-H\u0007J\u0006\u0010/\u001a\u00020%J\b\u00100\u001a\u00020%H\u0007J\u0010\u00101\u001a\u00020%2\u0006\u0010\u0002\u001a\u00020\u0003H\u0007J\b\u00102\u001a\u00020%H\u0007J\b\u00103\u001a\u00020%H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001a¨\u00065"}, d2 = {"Lorg/altbeacon/beacon/service/IntentScanStrategyCoordinator;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "disableOnFailure", "", "getDisableOnFailure", "()Z", "setDisableOnFailure", "(Z)V", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "initialized", "lastCycleEnd", "", "lastStrategyFailureDetectionCount", "", "getLastStrategyFailureDetectionCount", "()I", "setLastStrategyFailureDetectionCount", "(I)V", "longScanForcingEnabled", "scanHelper", "Lorg/altbeacon/beacon/service/ScanHelper;", "scanState", "Lorg/altbeacon/beacon/service/ScanState;", "started", "strategyFailureDetectionCount", "getStrategyFailureDetectionCount", "setStrategyFailureDetectionCount", "applySettings", "", "ensureInitialized", "getManifestMetadataValue", "", "key", "performPeriodicProcessing", "processScanResults", "scanResults", "Ljava/util/ArrayList;", "Landroid/bluetooth/le/ScanResult;", "reinitialize", "restartBackgroundScan", "runBackupScan", "start", "stop", "Companion", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class IntentScanStrategyCoordinator {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "IntentScanCoord";
    private final Context context;
    private boolean disableOnFailure;
    private final ExecutorService executor;
    private boolean initialized;
    private long lastCycleEnd;
    private int lastStrategyFailureDetectionCount;
    private boolean longScanForcingEnabled;
    private ScanHelper scanHelper;
    private ScanState scanState;
    private boolean started;
    private int strategyFailureDetectionCount;

    public IntentScanStrategyCoordinator(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.executor = Executors.newFixedThreadPool(1);
    }

    public static final /* synthetic */ ScanHelper access$getScanHelper$p(IntentScanStrategyCoordinator intentScanStrategyCoordinator) {
        ScanHelper scanHelper = intentScanStrategyCoordinator.scanHelper;
        if (scanHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        return scanHelper;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getStrategyFailureDetectionCount() {
        return this.strategyFailureDetectionCount;
    }

    public final void setStrategyFailureDetectionCount(int i) {
        this.strategyFailureDetectionCount = i;
    }

    public final int getLastStrategyFailureDetectionCount() {
        return this.lastStrategyFailureDetectionCount;
    }

    public final void setLastStrategyFailureDetectionCount(int i) {
        this.lastStrategyFailureDetectionCount = i;
    }

    public final boolean getDisableOnFailure() {
        return this.disableOnFailure;
    }

    public final void setDisableOnFailure(boolean z) {
        this.disableOnFailure = z;
    }

    public final ExecutorService getExecutor() {
        return this.executor;
    }

    public final void ensureInitialized() {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        this.scanHelper = new ScanHelper(this.context);
        if (Beacon.getDistanceCalculator() == null) {
            Beacon.setDistanceCalculator(new ModelSpecificDistanceCalculator(this.context, BeaconManager.getDistanceModelUpdateUrl()));
        }
        reinitialize();
    }

    public final void reinitialize() {
        if (!this.initialized) {
            ensureInitialized();
            return;
        }
        ScanState scanStateRestore = ScanState.restore(this.context);
        if (scanStateRestore == null) {
            scanStateRestore = new ScanState(this.context);
        }
        this.scanState = scanStateRestore;
        if (scanStateRestore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanState");
        }
        scanStateRestore.setLastScanStartTimeMillis(System.currentTimeMillis());
        ScanHelper scanHelper = this.scanHelper;
        if (scanHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        ScanState scanState = this.scanState;
        if (scanState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanState");
        }
        scanHelper.setMonitoringStatus(scanState.getMonitoringStatus());
        ScanHelper scanHelper2 = this.scanHelper;
        if (scanHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        ScanState scanState2 = this.scanState;
        if (scanState2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanState");
        }
        scanHelper2.setRangedRegionState(scanState2.getRangedRegionState());
        ScanHelper scanHelper3 = this.scanHelper;
        if (scanHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        ScanState scanState3 = this.scanState;
        if (scanState3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanState");
        }
        scanHelper3.setBeaconParsers(scanState3.getBeaconParsers());
        ScanHelper scanHelper4 = this.scanHelper;
        if (scanHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        ScanState scanState4 = this.scanState;
        if (scanState4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanState");
        }
        scanHelper4.setExtraDataBeaconTracker(scanState4.getExtraBeaconDataTracker());
    }

    public final void applySettings() {
        ScanState scanState = this.scanState;
        if (scanState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanState");
        }
        scanState.applyChanges(BeaconManager.getInstanceForApplication(this.context));
        reinitialize();
        restartBackgroundScan();
    }

    public final void start() throws PackageManager.NameNotFoundException {
        this.started = true;
        ensureInitialized();
        BeaconManager instanceForApplication = BeaconManager.getInstanceForApplication(this.context);
        Intrinsics.checkNotNullExpressionValue(instanceForApplication, "BeaconManager.getInstanceForApplication(context)");
        ScanHelper scanHelper = this.scanHelper;
        if (scanHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        scanHelper.setExtraDataBeaconTracker(new ExtraDataBeaconTracker());
        instanceForApplication.setScannerInSameProcess(true);
        String manifestMetadataValue = getManifestMetadataValue("longScanForcingEnabled");
        if (manifestMetadataValue != null && Intrinsics.areEqual(manifestMetadataValue, "true")) {
            LogManager.i(BeaconService.TAG, "longScanForcingEnabled to keep scans going on Android N for > 30 minutes", new Object[0]);
            this.longScanForcingEnabled = true;
        }
        ScanHelper scanHelper2 = this.scanHelper;
        if (scanHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        scanHelper2.reloadParsers();
        LogManager.d(TAG, "starting background scan", new Object[0]);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (Region region : instanceForApplication.getRangedRegions()) {
            Intrinsics.checkNotNullExpressionValue(region, "region");
            if (region.getIdentifiers().size() == 0) {
                hashSet2.add(region);
            } else {
                hashSet.add(region);
            }
        }
        for (Region region2 : instanceForApplication.getMonitoredRegions()) {
            Intrinsics.checkNotNullExpressionValue(region2, "region");
            if (region2.getIdentifiers().size() == 0) {
                hashSet2.add(region2);
            } else {
                hashSet.add(region2);
            }
        }
        if (hashSet2.size() > 0) {
            if (hashSet.size() > 0) {
                LogManager.w(TAG, "Wildcard regions are being used for beacon ranging or monitoring.  The wildcard regions are ignored with intent scan strategy active.", new Object[0]);
            } else {
                hashSet = hashSet2;
            }
        }
        ScanHelper scanHelper3 = this.scanHelper;
        if (scanHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        ScanState scanState = this.scanState;
        if (scanState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanState");
        }
        scanHelper3.startAndroidOBackgroundScan(scanState.getBeaconParsers(), new ArrayList(hashSet));
        this.lastCycleEnd = System.currentTimeMillis();
        ScanJobScheduler.getInstance().scheduleForIntentScanStrategy(this.context);
    }

    private final String getManifestMetadataValue(String key) throws PackageManager.NameNotFoundException {
        try {
            ServiceInfo serviceInfo = this.context.getPackageManager().getServiceInfo(new ComponentName(this.context, (Class<?>) BeaconService.class), 128);
            Intrinsics.checkNotNullExpressionValue(serviceInfo, "context.getPackageManage…T_META_DATA\n            )");
            ServiceInfo serviceInfo2 = serviceInfo;
            if (serviceInfo2 != null && ((PackageItemInfo) serviceInfo2).metaData != null) {
                return String.valueOf(((PackageItemInfo) serviceInfo2).metaData.get(key));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public final void stop() {
        ensureInitialized();
        LogManager.d(TAG, "stopping background scan", new Object[0]);
        ScanHelper scanHelper = this.scanHelper;
        if (scanHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        scanHelper.stopAndroidOBackgroundScan();
        ScanJobScheduler.getInstance().cancelSchedule(this.context);
        this.started = false;
    }

    public final void restartBackgroundScan() {
        ensureInitialized();
        LogManager.d(TAG, "restarting background scan", new Object[0]);
        ScanHelper scanHelper = this.scanHelper;
        if (scanHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        scanHelper.stopAndroidOBackgroundScan();
        ScanHelper scanHelper2 = this.scanHelper;
        if (scanHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        ScanState scanState = this.scanState;
        if (scanState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanState");
        }
        scanHelper2.startAndroidOBackgroundScan(scanState.getBeaconParsers());
    }

    public final void processScanResults(ArrayList<ScanResult> scanResults) {
        Intrinsics.checkNotNullParameter(scanResults, "scanResults");
        ensureInitialized();
        Iterator<ScanResult> it2 = scanResults.iterator();
        while (it2.hasNext()) {
            ScanResult next = it2.next();
            if (next != null) {
                ScanHelper scanHelper = this.scanHelper;
                if (scanHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
                }
                BluetoothDevice device = next.getDevice();
                int rssi = next.getRssi();
                ScanRecord scanRecord = next.getScanRecord();
                scanHelper.processScanResult(device, rssi, scanRecord != null ? scanRecord.getBytes() : null, next.getTimestampNanos() / 1000);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BeaconManager instanceForApplication = BeaconManager.getInstanceForApplication(this.context);
        Intrinsics.checkNotNullExpressionValue(instanceForApplication, "BeaconManager.getInstanceForApplication(context)");
        long foregroundScanPeriod = instanceForApplication.getForegroundScanPeriod();
        if (instanceForApplication.getBackgroundMode()) {
            foregroundScanPeriod = instanceForApplication.getBackgroundScanPeriod();
        }
        if (jCurrentTimeMillis - this.lastCycleEnd > foregroundScanPeriod) {
            LogManager.d(TAG, "End of scan cycle", new Object[0]);
            this.lastCycleEnd = jCurrentTimeMillis;
            ScanHelper scanHelper2 = this.scanHelper;
            if (scanHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
            }
            scanHelper2.getCycledLeScanCallback().onCycleEnd();
        }
    }

    public final void performPeriodicProcessing(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        processScanResults(new ArrayList<>());
        runBackupScan(context);
    }

    public final void runBackupScan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.started) {
            LogManager.i(TAG, "Not doing backup scan because we are not started", new Object[0]);
            return;
        }
        ScanHelper scanHelper = this.scanHelper;
        if (scanHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHelper");
        }
        if (scanHelper.anyBeaconsDetectedThisCycle()) {
            LogManager.d(TAG, "We have detected beacons with the intent scan.  No need to do a backup scan.", new Object[0]);
            this.strategyFailureDetectionCount = 0;
            this.lastStrategyFailureDetectionCount = 0;
        } else {
            LogManager.i(TAG, "Starting backup scan on background thread", new Object[0]);
            this.executor.execute(new AnonymousClass1(context));
        }
    }

    /* compiled from: IntentScanStrategyCoordinator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 2})
    /* renamed from: org.altbeacon.beacon.service.IntentScanStrategyCoordinator$runBackupScan$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context $context;

        AnonymousClass1(Context context) {
            this.$context = context;
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            LogManager.i(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "Starting backup scan", new Object[0]);
            Object systemService = this.$context.getSystemService("bluetooth");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.bluetooth.BluetoothManager");
            }
            BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (adapter != null) {
                final BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    ScanCallback scanCallback = new ScanCallback() { // from class: org.altbeacon.beacon.service.IntentScanStrategyCoordinator$runBackupScan$1$callback$1
                        @Override // android.bluetooth.le.ScanCallback
                        public void onScanResult(int callbackType, ScanResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            super.onScanResult(callbackType, result);
                            ScanHelper scanHelperAccess$getScanHelper$p = IntentScanStrategyCoordinator.access$getScanHelper$p(IntentScanStrategyCoordinator.this);
                            BluetoothDevice device = result.getDevice();
                            int rssi = result.getRssi();
                            ScanRecord scanRecord = result.getScanRecord();
                            scanHelperAccess$getScanHelper$p.processScanResult(device, rssi, scanRecord != null ? scanRecord.getBytes() : null, result.getTimestampNanos());
                            try {
                                bluetoothLeScanner.stopScan(this);
                            } catch (IllegalStateException unused) {
                            }
                        }

                        @Override // android.bluetooth.le.ScanCallback
                        public void onBatchScanResults(List<ScanResult> results) {
                            Intrinsics.checkNotNullParameter(results, "results");
                            super.onBatchScanResults(results);
                        }

                        @Override // android.bluetooth.le.ScanCallback
                        public void onScanFailed(int errorCode) {
                            super.onScanFailed(errorCode);
                            LogManager.d(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "Sending onScanFailed event", new Object[0]);
                        }
                    };
                    try {
                        bluetoothLeScanner.startScan(scanCallback);
                        while (true) {
                            LogManager.d(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "Waiting for beacon detection...", new Object[0]);
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused) {
                            }
                            if (System.currentTimeMillis() - jCurrentTimeMillis > 30000) {
                                break;
                            }
                            if (IntentScanStrategyCoordinator.access$getScanHelper$p(IntentScanStrategyCoordinator.this).anyBeaconsDetectedThisCycle()) {
                                if (IntentScanStrategyCoordinator.this.getStrategyFailureDetectionCount() == IntentScanStrategyCoordinator.this.getLastStrategyFailureDetectionCount()) {
                                    LogManager.e(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "We have detected a beacon with the backup scan without a filter.  We never detected one with the intent scan with a filter.  This technique will not work.", new Object[0]);
                                }
                                IntentScanStrategyCoordinator intentScanStrategyCoordinator = IntentScanStrategyCoordinator.this;
                                intentScanStrategyCoordinator.setLastStrategyFailureDetectionCount(intentScanStrategyCoordinator.getStrategyFailureDetectionCount());
                                IntentScanStrategyCoordinator intentScanStrategyCoordinator2 = IntentScanStrategyCoordinator.this;
                                intentScanStrategyCoordinator2.setStrategyFailureDetectionCount(intentScanStrategyCoordinator2.getStrategyFailureDetectionCount() + 1);
                            }
                        }
                        LogManager.d(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "Timeout running backup scan to look for beacons", new Object[0]);
                        bluetoothLeScanner.stopScan(scanCallback);
                    } catch (IllegalStateException unused2) {
                        LogManager.d(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "Bluetooth is off.  Cannot run backup scan", new Object[0]);
                    } catch (NullPointerException e) {
                        LogManager.e(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "NullPointerException. Cannot run backup scan", e);
                    }
                } else {
                    LogManager.d(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "Cannot get scanner", new Object[0]);
                }
            }
            LogManager.d(IntentScanStrategyCoordinator.INSTANCE.getTAG(), "backup scan complete", new Object[0]);
            if (IntentScanStrategyCoordinator.this.getDisableOnFailure() && IntentScanStrategyCoordinator.this.getStrategyFailureDetectionCount() > 0) {
                BeaconManager.getInstanceForApplication(this.$context).handleStategyFailover();
            }
            IntentScanStrategyCoordinator.this.processScanResults(new ArrayList<>());
        }
    }

    /* compiled from: IntentScanStrategyCoordinator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lorg/altbeacon/beacon/service/IntentScanStrategyCoordinator$Companion;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return IntentScanStrategyCoordinator.TAG;
        }
    }
}
