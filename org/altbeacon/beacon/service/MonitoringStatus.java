package org.altbeacon.beacon.service;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.logging.LogManager;
import org.altbeacon.beacon.service.scanner.CycledLeScanner;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class MonitoringStatus {
    private static final int MAX_REGIONS_FOR_STATUS_PRESERVATION = 50;
    private static final int MAX_STATUS_PRESERVATION_FILE_AGE_TO_RESTORE_SECS = 1800;
    private static final Object SINGLETON_LOCK = new Object();
    public static final String STATUS_PRESERVATION_FILE_NAME = "org.altbeacon.beacon.service.monitoring_status_state";
    private static final String TAG = "MonitoringStatus";
    private static volatile MonitoringStatus sInstance = null;
    private Context mContext;
    private Map<Region, RegionMonitoringState> mRegionsStatesMap;
    private boolean mStatePreservationIsOn = true;

    public static MonitoringStatus getInstanceForApplication(Context context) {
        MonitoringStatus monitoringStatus = sInstance;
        if (monitoringStatus == null) {
            synchronized (SINGLETON_LOCK) {
                monitoringStatus = sInstance;
                if (monitoringStatus == null) {
                    monitoringStatus = new MonitoringStatus(context.getApplicationContext());
                    sInstance = monitoringStatus;
                }
            }
        }
        return monitoringStatus;
    }

    public MonitoringStatus(Context context) {
        this.mContext = context;
    }

    public synchronized void addRegion(Region region, Callback callback) {
        addLocalRegion(region, callback);
        saveMonitoringStatusIfOn();
    }

    public synchronized void removeRegion(Region region) {
        removeLocalRegion(region);
        saveMonitoringStatusIfOn();
    }

    public synchronized Set<Region> regions() {
        return getRegionsStateMap().keySet();
    }

    public synchronized int regionsCount() {
        return regions().size();
    }

    public synchronized RegionMonitoringState stateOf(Region region) {
        return getRegionsStateMap().get(region);
    }

    public synchronized void updateNewlyOutside() {
        boolean z = false;
        for (Region region : regions()) {
            RegionMonitoringState regionMonitoringStateStateOf = stateOf(region);
            if (regionMonitoringStateStateOf.markOutsideIfExpired()) {
                LogManager.d(TAG, "found a monitor that expired: %s", region);
                regionMonitoringStateStateOf.getCallback().call(this.mContext, "monitoringData", new MonitoringData(regionMonitoringStateStateOf.getInside(), region).toBundle());
                z = true;
            }
        }
        if (z) {
            saveMonitoringStatusIfOn();
        } else {
            updateMonitoringStatusTime(System.currentTimeMillis());
        }
    }

    public synchronized boolean insideAnyRegion() {
        Iterator<Region> it2 = regions().iterator();
        while (it2.hasNext()) {
            RegionMonitoringState regionMonitoringStateStateOf = stateOf(it2.next());
            if (regionMonitoringStateStateOf != null && regionMonitoringStateStateOf.getInside()) {
                return true;
            }
        }
        return false;
    }

    public synchronized void updateNewlyInsideInRegionsContaining(Beacon beacon) {
        boolean z = false;
        for (Region region : regionsMatchingTo(beacon)) {
            RegionMonitoringState regionMonitoringState = getRegionsStateMap().get(region);
            if (regionMonitoringState != null && regionMonitoringState.markInside()) {
                regionMonitoringState.getCallback().call(this.mContext, "monitoringData", new MonitoringData(regionMonitoringState.getInside(), region).toBundle());
                z = true;
            }
        }
        if (z) {
            saveMonitoringStatusIfOn();
        } else {
            updateMonitoringStatusTime(System.currentTimeMillis());
        }
    }

    private Map<Region, RegionMonitoringState> getRegionsStateMap() throws Throwable {
        if (this.mRegionsStatesMap == null) {
            restoreOrInitializeMonitoringStatus();
        }
        return this.mRegionsStatesMap;
    }

    private void restoreOrInitializeMonitoringStatus() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis() - getLastMonitoringStatusUpdateTime();
        this.mRegionsStatesMap = new ConcurrentHashMap();
        if (!this.mStatePreservationIsOn) {
            LogManager.d(TAG, "Not restoring monitoring state because persistence is disabled", new Object[0]);
        } else if (jCurrentTimeMillis > CycledLeScanner.ANDROID_N_MAX_SCAN_DURATION_MILLIS) {
            LogManager.d(TAG, "Not restoring monitoring state because it was recorded too many milliseconds ago: " + jCurrentTimeMillis, new Object[0]);
        } else {
            restoreMonitoringStatus();
            LogManager.d(TAG, "Done restoring monitoring status", new Object[0]);
        }
    }

    private List<Region> regionsMatchingTo(Beacon beacon) {
        ArrayList arrayList = new ArrayList();
        for (Region region : regions()) {
            if (region.matchesBeacon(beacon)) {
                arrayList.add(region);
            } else {
                LogManager.d(TAG, "This region (%s) does not match beacon: %s", region, beacon);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void saveMonitoringStatusIfOn() throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r7.mStatePreservationIsOn
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r4 = org.altbeacon.beacon.service.MonitoringStatus.TAG
            java.lang.String r1 = "saveMonitoringStatusIfOn()"
            r3 = 0
            java.lang.Object[] r0 = new java.lang.Object[r3]
            org.altbeacon.beacon.logging.LogManager.d(r4, r1, r0)
            java.util.Map r0 = r7.getRegionsStateMap()
            int r1 = r0.size()
            r0 = 50
            java.lang.String r2 = "org.altbeacon.beacon.service.monitoring_status_state"
            if (r1 <= r0) goto L2a
            java.lang.String r1 = "Too many regions being monitored.  Will not persist region state"
            java.lang.Object[] r0 = new java.lang.Object[r3]
            org.altbeacon.beacon.logging.LogManager.w(r4, r1, r0)
            android.content.Context r0 = r7.mContext
            r0.deleteFile(r2)
        L29:
            return
        L2a:
            r1 = 0
            android.content.Context r0 = r7.mContext     // Catch: java.io.IOException -> L6b java.lang.Throwable -> L89
            java.io.FileOutputStream r6 = r0.openFileOutput(r2, r3)     // Catch: java.io.IOException -> L6b java.lang.Throwable -> L89
            java.io.ObjectOutputStream r5 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L68 java.lang.Throwable -> L8f
            r5.<init>(r6)     // Catch: java.io.IOException -> L68 java.lang.Throwable -> L8f
            java.util.Map r4 = r7.getRegionsStateMap()     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            r3.<init>()     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            java.util.Set r0 = r4.keySet()     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            java.util.Iterator r2 = r0.iterator()     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
        L47:
            boolean r0 = r2.hasNext()     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            if (r0 == 0) goto L5d
            java.lang.Object r1 = r2.next()     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            org.altbeacon.beacon.Region r1 = (org.altbeacon.beacon.Region) r1     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            java.lang.Object r0 = r4.get(r1)     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            org.altbeacon.beacon.service.RegionMonitoringState r0 = (org.altbeacon.beacon.service.RegionMonitoringState) r0     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            r3.put(r1, r0)     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            goto L47
        L5d:
            r5.writeObject(r3)     // Catch: java.io.IOException -> L66 java.lang.Throwable -> L8d
            if (r6 == 0) goto L85
            r6.close()     // Catch: java.io.IOException -> L85
            goto L85
        L66:
            r3 = move-exception
            goto L6e
        L68:
            r3 = move-exception
            r5 = r1
            goto L6e
        L6b:
            r3 = move-exception
            r5 = r1
            r6 = r5
        L6e:
            java.lang.String r2 = org.altbeacon.beacon.service.MonitoringStatus.TAG     // Catch: java.lang.Throwable -> L8d
            java.lang.String r1 = "Error while saving monitored region states to file "
            java.lang.Object[] r0 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L8d
            org.altbeacon.beacon.logging.LogManager.e(r2, r1, r0)     // Catch: java.lang.Throwable -> L8d
            java.io.PrintStream r0 = java.lang.System.err     // Catch: java.lang.Throwable -> L8d
            r3.printStackTrace(r0)     // Catch: java.lang.Throwable -> L8d
            if (r6 == 0) goto L83
            r6.close()     // Catch: java.io.IOException -> L83
        L83:
            if (r5 == 0) goto L29
        L85:
            r5.close()     // Catch: java.io.IOException -> L29
            goto L29
        L89:
            r0 = move-exception
            r5 = r1
            r6 = r5
            goto L91
        L8d:
            r0 = move-exception
            goto L91
        L8f:
            r0 = move-exception
            r5 = r1
        L91:
            if (r6 == 0) goto L96
            r6.close()     // Catch: java.io.IOException -> L96
        L96:
            if (r5 == 0) goto L9b
            r5.close()     // Catch: java.io.IOException -> L9b
        L9b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.beacon.service.MonitoringStatus.saveMonitoringStatusIfOn():void");
    }

    protected void updateMonitoringStatusTime(long j) {
        this.mContext.getFileStreamPath(STATUS_PRESERVATION_FILE_NAME).setLastModified(j);
    }

    protected long getLastMonitoringStatusUpdateTime() {
        return this.mContext.getFileStreamPath(STATUS_PRESERVATION_FILE_NAME).lastModified();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7 A[Catch: all -> 0x00eb, TryCatch #6 {all -> 0x00eb, blocks: (B:40:0x00c3, B:42:0x00c7, B:43:0x00d1), top: B:67:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d1 A[Catch: all -> 0x00eb, TryCatch #6 {all -> 0x00eb, blocks: (B:40:0x00c3, B:42:0x00c7, B:43:0x00d1), top: B:67:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void restoreMonitoringStatus() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.beacon.service.MonitoringStatus.restoreMonitoringStatus():void");
    }

    public synchronized void stopStatusPreservation() {
        this.mContext.deleteFile(STATUS_PRESERVATION_FILE_NAME);
        this.mStatePreservationIsOn = false;
    }

    public synchronized void startStatusPreservation() {
        if (!this.mStatePreservationIsOn) {
            this.mStatePreservationIsOn = true;
            saveMonitoringStatusIfOn();
        }
    }

    public boolean isStatePreservationOn() {
        return this.mStatePreservationIsOn;
    }

    public synchronized void clear() {
        this.mContext.deleteFile(STATUS_PRESERVATION_FILE_NAME);
        getRegionsStateMap().clear();
    }

    public void updateLocalState(Region region, Integer num) {
        RegionMonitoringState regionMonitoringStateAddLocalRegion = getRegionsStateMap().get(region);
        if (regionMonitoringStateAddLocalRegion == null) {
            regionMonitoringStateAddLocalRegion = addLocalRegion(region);
        }
        if (num != null) {
            if (num.intValue() == 0) {
                regionMonitoringStateAddLocalRegion.markOutside();
            }
            if (num.intValue() == 1) {
                regionMonitoringStateAddLocalRegion.markInside();
            }
        }
    }

    public void removeLocalRegion(Region region) {
        getRegionsStateMap().remove(region);
    }

    public RegionMonitoringState addLocalRegion(Region region) {
        return addLocalRegion(region, new Callback(null));
    }

    private RegionMonitoringState addLocalRegion(Region region, Callback callback) {
        if (getRegionsStateMap().containsKey(region)) {
            Iterator<Region> it2 = getRegionsStateMap().keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Region next = it2.next();
                if (next.equals(region)) {
                    if (next.hasSameIdentifiers(region)) {
                        return getRegionsStateMap().get(next);
                    }
                    String str = TAG;
                    LogManager.d(str, "Replacing region with unique identifier " + region.getUniqueId(), new Object[0]);
                    LogManager.d(str, "Old definition: " + next, new Object[0]);
                    LogManager.d(str, "New definition: " + region, new Object[0]);
                    LogManager.d(str, "clearing state", new Object[0]);
                    getRegionsStateMap().remove(region);
                }
            }
        }
        RegionMonitoringState regionMonitoringState = new RegionMonitoringState(callback);
        getRegionsStateMap().put(region, regionMonitoringState);
        return regionMonitoringState;
    }
}
