package org.altbeacon.beacon.service;

import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.logging.LogManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ScanState implements Serializable {
    public static int MIN_SCAN_JOB_INTERVAL_MILLIS = 300000;
    private static final String STATUS_PRESERVATION_FILE_NAME = "android-beacon-library-scan-state";
    private static final String TAG = "ScanState";
    private static final String TEMP_STATUS_PRESERVATION_FILE_NAME = "android-beacon-library-scan-state-temp";
    private long mBackgroundBetweenScanPeriod;
    private boolean mBackgroundMode;
    private long mBackgroundScanPeriod;
    private transient Context mContext;
    private long mForegroundBetweenScanPeriod;
    private long mForegroundScanPeriod;
    private transient MonitoringStatus mMonitoringStatus;
    private Map<Region, RangeState> mRangedRegionState = new HashMap();
    private Set<BeaconParser> mBeaconParsers = new HashSet();
    private ExtraDataBeaconTracker mExtraBeaconDataTracker = new ExtraDataBeaconTracker();
    private long mLastScanStartTimeMillis = 0;

    public Boolean getBackgroundMode() {
        return Boolean.valueOf(this.mBackgroundMode);
    }

    public void setBackgroundMode(Boolean bool) {
        this.mBackgroundMode = bool.booleanValue();
    }

    public Long getBackgroundBetweenScanPeriod() {
        return Long.valueOf(this.mBackgroundBetweenScanPeriod);
    }

    public void setBackgroundBetweenScanPeriod(Long l) {
        this.mBackgroundBetweenScanPeriod = l.longValue();
    }

    public Long getBackgroundScanPeriod() {
        return Long.valueOf(this.mBackgroundScanPeriod);
    }

    public void setBackgroundScanPeriod(Long l) {
        this.mBackgroundScanPeriod = l.longValue();
    }

    public Long getForegroundBetweenScanPeriod() {
        return Long.valueOf(this.mForegroundBetweenScanPeriod);
    }

    public void setForegroundBetweenScanPeriod(Long l) {
        this.mForegroundBetweenScanPeriod = l.longValue();
    }

    public Long getForegroundScanPeriod() {
        return Long.valueOf(this.mForegroundScanPeriod);
    }

    public void setForegroundScanPeriod(Long l) {
        this.mForegroundScanPeriod = l.longValue();
    }

    public ScanState(Context context) {
        this.mContext = context;
    }

    public MonitoringStatus getMonitoringStatus() {
        return this.mMonitoringStatus;
    }

    public void setMonitoringStatus(MonitoringStatus monitoringStatus) {
        this.mMonitoringStatus = monitoringStatus;
    }

    public Map<Region, RangeState> getRangedRegionState() {
        return this.mRangedRegionState;
    }

    public void setRangedRegionState(Map<Region, RangeState> map) {
        this.mRangedRegionState = map;
    }

    public ExtraDataBeaconTracker getExtraBeaconDataTracker() {
        return this.mExtraBeaconDataTracker;
    }

    public void setExtraBeaconDataTracker(ExtraDataBeaconTracker extraDataBeaconTracker) {
        this.mExtraBeaconDataTracker = extraDataBeaconTracker;
    }

    public Set<BeaconParser> getBeaconParsers() {
        return this.mBeaconParsers;
    }

    public void setBeaconParsers(Set<BeaconParser> set) {
        this.mBeaconParsers = set;
    }

    public long getLastScanStartTimeMillis() {
        return this.mLastScanStartTimeMillis;
    }

    public void setLastScanStartTimeMillis(long j) {
        this.mLastScanStartTimeMillis = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[Catch: all -> 0x00e2, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x001c, B:55:0x007f, B:57:0x0084, B:58:0x0089, B:60:0x008d, B:61:0x0094, B:62:0x00d0, B:45:0x0065, B:53:0x007a, B:70:0x00d9, B:72:0x00de, B:73:0x00e1), top: B:84:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004b A[Catch: all -> 0x006b, TryCatch #4 {all -> 0x006b, blocks: (B:7:0x0012, B:8:0x0018, B:40:0x0047, B:42:0x004b, B:43:0x0055), top: B:85:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0055 A[Catch: all -> 0x006b, TryCatch #4 {all -> 0x006b, blocks: (B:7:0x0012, B:8:0x0018, B:40:0x0047, B:42:0x004b, B:43:0x0055), top: B:85:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0084 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #0 {, blocks: (B:10:0x001c, B:55:0x007f, B:57:0x0084, B:58:0x0089, B:60:0x008d, B:61:0x0094, B:62:0x00d0, B:45:0x0065, B:53:0x007a, B:70:0x00d9, B:72:0x00de, B:73:0x00e1), top: B:84:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008d A[Catch: all -> 0x00e2, TryCatch #0 {, blocks: (B:10:0x001c, B:55:0x007f, B:57:0x0084, B:58:0x0089, B:60:0x008d, B:61:0x0094, B:62:0x00d0, B:45:0x0065, B:53:0x007a, B:70:0x00d9, B:72:0x00de, B:73:0x00e1), top: B:84:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x007f A[EXC_TOP_SPLITTER, PHI: r3 r6
  0x007f: PHI (r3v7 org.altbeacon.beacon.service.ScanState) = 
  (r3v2 org.altbeacon.beacon.service.ScanState)
  (r3v3 org.altbeacon.beacon.service.ScanState)
  (r3v14 org.altbeacon.beacon.service.ScanState)
  (r3v14 org.altbeacon.beacon.service.ScanState)
  (r3v14 org.altbeacon.beacon.service.ScanState)
 binds: [B:46:0x0068, B:54:0x007d, B:9:0x001a, B:77:0x007f, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]
  0x007f: PHI (r6v7 java.io.ObjectInputStream) = 
  (r6v5 java.io.ObjectInputStream)
  (r6v6 java.io.ObjectInputStream)
  (r6v12 java.io.ObjectInputStream)
  (r6v12 java.io.ObjectInputStream)
  (r6v12 java.io.ObjectInputStream)
 binds: [B:46:0x0068, B:54:0x007d, B:9:0x001a, B:77:0x007f, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.altbeacon.beacon.service.ScanState restore(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.beacon.service.ScanState.restore(android.content.Context):org.altbeacon.beacon.service.ScanState");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0092 A[Catch: all -> 0x00bd, TryCatch #8 {, blocks: (B:9:0x001b, B:22:0x0041, B:23:0x0044, B:25:0x0092, B:26:0x0099, B:28:0x009f, B:29:0x00a6, B:30:0x00ab, B:20:0x003c, B:38:0x00b4, B:40:0x00b9, B:41:0x00bc), top: B:60:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f A[Catch: all -> 0x00bd, TryCatch #8 {, blocks: (B:9:0x001b, B:22:0x0041, B:23:0x0044, B:25:0x0092, B:26:0x0099, B:28:0x009f, B:29:0x00a6, B:30:0x00ab, B:20:0x003c, B:38:0x00b4, B:40:0x00b9, B:41:0x00bc), top: B:60:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[Catch: all -> 0x00bd, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #8 {, blocks: (B:9:0x001b, B:22:0x0041, B:23:0x0044, B:25:0x0092, B:26:0x0099, B:28:0x009f, B:29:0x00a6, B:30:0x00ab, B:20:0x003c, B:38:0x00b4, B:40:0x00b9, B:41:0x00bc), top: B:60:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void save() {
        /*
            r9 = this;
            java.lang.String r6 = "Perm file is "
            java.lang.String r7 = "Temp file is "
            java.lang.Class<org.altbeacon.beacon.service.ScanState> r8 = org.altbeacon.beacon.service.ScanState.class
            monitor-enter(r8)
            r3 = 0
            r2 = 0
            android.content.Context r1 = r9.mContext     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L28
            java.lang.String r0 = "android-beacon-library-scan-state-temp"
            java.io.FileOutputStream r5 = r1.openFileOutput(r0, r3)     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L28
            java.io.ObjectOutputStream r4 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L21 java.lang.Throwable -> Laf
            r4.<init>(r5)     // Catch: java.io.IOException -> L21 java.lang.Throwable -> Laf
            r4.writeObject(r9)     // Catch: java.io.IOException -> L1f java.lang.Throwable -> Lad
            if (r5 == 0) goto L41
            r5.close()     // Catch: java.io.IOException -> L41 java.lang.Throwable -> Lbd
            goto L41
        L1f:
            r0 = move-exception
            goto L2b
        L21:
            r0 = move-exception
            r4 = r2
            goto L2b
        L24:
            r0 = move-exception
            r4 = r2
            goto Lb2
        L28:
            r0 = move-exception
            r4 = r2
            r5 = r4
        L2b:
            java.lang.String r2 = org.altbeacon.beacon.service.ScanState.TAG     // Catch: java.lang.Throwable -> Lad
            java.lang.String r1 = "Error while saving scan status to file: "
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> Lad
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> Lad
            org.altbeacon.beacon.logging.LogManager.e(r2, r1, r0)     // Catch: java.lang.Throwable -> Lad
            if (r5 == 0) goto L3f
            r5.close()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> Lbd
        L3f:
            if (r4 == 0) goto L44
        L41:
            r4.close()     // Catch: java.io.IOException -> L44 java.lang.Throwable -> Lbd
        L44:
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> Lbd
            android.content.Context r0 = r9.mContext     // Catch: java.lang.Throwable -> Lbd
            java.io.File r1 = r0.getFilesDir()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "android-beacon-library-scan-state"
            r5.<init>(r1, r0)     // Catch: java.lang.Throwable -> Lbd
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> Lbd
            android.content.Context r0 = r9.mContext     // Catch: java.lang.Throwable -> Lbd
            java.io.File r1 = r0.getFilesDir()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "android-beacon-library-scan-state-temp"
            r4.<init>(r1, r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r2 = org.altbeacon.beacon.service.ScanState.TAG     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbd
            r1.<init>(r7)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lbd
            org.altbeacon.beacon.logging.LogManager.d(r2, r1, r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbd
            r1.<init>(r6)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lbd
            org.altbeacon.beacon.logging.LogManager.d(r2, r1, r0)     // Catch: java.lang.Throwable -> Lbd
            boolean r0 = r5.delete()     // Catch: java.lang.Throwable -> Lbd
            if (r0 != 0) goto L99
            java.lang.String r1 = "Error while saving scan status to file: Cannot delete existing file."
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lbd
            org.altbeacon.beacon.logging.LogManager.e(r2, r1, r0)     // Catch: java.lang.Throwable -> Lbd
        L99:
            boolean r0 = r4.renameTo(r5)     // Catch: java.lang.Throwable -> Lbd
            if (r0 != 0) goto La6
            java.lang.String r1 = "Error while saving scan status to file: Cannot rename temp file."
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lbd
            org.altbeacon.beacon.logging.LogManager.e(r2, r1, r0)     // Catch: java.lang.Throwable -> Lbd
        La6:
            org.altbeacon.beacon.service.MonitoringStatus r0 = r9.mMonitoringStatus     // Catch: java.lang.Throwable -> Lbd
            r0.saveMonitoringStatusIfOn()     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lbd
            return
        Lad:
            r0 = move-exception
            goto Lb1
        Laf:
            r0 = move-exception
            r4 = r2
        Lb1:
            r2 = r5
        Lb2:
            if (r2 == 0) goto Lb7
            r2.close()     // Catch: java.io.IOException -> Lb7 java.lang.Throwable -> Lbd
        Lb7:
            if (r4 == 0) goto Lbc
            r4.close()     // Catch: java.io.IOException -> Lbc java.lang.Throwable -> Lbd
        Lbc:
            throw r0     // Catch: java.lang.Throwable -> Lbd
        Lbd:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lbd
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.beacon.service.ScanState.save():void");
    }

    public int getScanJobIntervalMillis() {
        long jLongValue;
        long jLongValue2;
        if (getBackgroundMode().booleanValue()) {
            jLongValue = getBackgroundScanPeriod().longValue();
            jLongValue2 = getBackgroundBetweenScanPeriod().longValue();
        } else {
            jLongValue = getForegroundScanPeriod().longValue();
            jLongValue2 = getForegroundBetweenScanPeriod().longValue();
        }
        long j = jLongValue + jLongValue2;
        int i = MIN_SCAN_JOB_INTERVAL_MILLIS;
        return j > ((long) i) ? (int) j : i;
    }

    public int getScanJobRuntimeMillis() {
        long jLongValue;
        LogManager.d(TAG, "ScanState says background mode for ScanJob is " + getBackgroundMode(), new Object[0]);
        if (getBackgroundMode().booleanValue()) {
            jLongValue = getBackgroundScanPeriod().longValue();
        } else {
            jLongValue = getForegroundScanPeriod().longValue();
        }
        if (!getBackgroundMode().booleanValue()) {
            int i = MIN_SCAN_JOB_INTERVAL_MILLIS;
            if (jLongValue < i) {
                return i;
            }
        }
        return (int) jLongValue;
    }

    public void applyChanges(BeaconManager beaconManager) {
        this.mBeaconParsers = new HashSet(beaconManager.getBeaconParsers());
        this.mForegroundScanPeriod = beaconManager.getForegroundScanPeriod();
        this.mForegroundBetweenScanPeriod = beaconManager.getForegroundBetweenScanPeriod();
        this.mBackgroundScanPeriod = beaconManager.getBackgroundScanPeriod();
        this.mBackgroundBetweenScanPeriod = beaconManager.getBackgroundBetweenScanPeriod();
        this.mBackgroundMode = beaconManager.getBackgroundMode();
        ArrayList arrayList = new ArrayList(this.mMonitoringStatus.regions());
        ArrayList arrayList2 = new ArrayList(this.mRangedRegionState.keySet());
        ArrayList arrayList3 = new ArrayList(beaconManager.getMonitoredRegions());
        ArrayList arrayList4 = new ArrayList(beaconManager.getRangedRegions());
        String str = TAG;
        LogManager.d(str, "ranged regions: old=" + arrayList2.size() + " new=" + arrayList4.size(), new Object[0]);
        LogManager.d(str, "monitored regions: old=" + arrayList.size() + " new=" + arrayList3.size(), new Object[0]);
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            Region region = (Region) it2.next();
            if (!arrayList2.contains(region)) {
                LogManager.d(TAG, "Starting ranging region: " + region, new Object[0]);
                this.mRangedRegionState.put(region, new RangeState(new Callback(this.mContext.getPackageName())));
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Region region2 = (Region) it3.next();
            if (!arrayList4.contains(region2)) {
                LogManager.d(TAG, "Stopping ranging region: " + region2, new Object[0]);
                this.mRangedRegionState.remove(region2);
            }
        }
        LogManager.d(TAG, "Updated state with " + arrayList4.size() + " ranging regions and " + arrayList3.size() + " monitoring regions.", new Object[0]);
        save();
    }
}
