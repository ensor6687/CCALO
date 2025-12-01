package org.altbeacon.beacon.service;

import android.content.Context;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.Region;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class SettingsData implements Serializable {
    private static final String SETTINGS_DATA_KEY = "SettingsData";
    private static final String TAG = "SettingsData";
    Boolean mAndroidLScanningDisabled;
    ArrayList<BeaconParser> mBeaconParsers;
    Boolean mHardwareEqualityEnforced;
    Long mRegionExitPeriod;
    Boolean mRegionStatePersistenceEnabled;
    Boolean mUseTrackingCache;

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(SETTINGS_DATA_KEY, this);
        return bundle;
    }

    public static SettingsData fromBundle(Bundle bundle) {
        bundle.setClassLoader(Region.class.getClassLoader());
        if (bundle.get(SETTINGS_DATA_KEY) != null) {
            return (SettingsData) bundle.getSerializable(SETTINGS_DATA_KEY);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void apply(org.altbeacon.beacon.service.BeaconService r7) {
        /*
            r6 = this;
            java.lang.String r4 = org.altbeacon.beacon.service.SettingsData.TAG
            r3 = 0
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "Applying settings changes to scanner in other process"
            org.altbeacon.beacon.logging.LogManager.d(r4, r0, r1)
            org.altbeacon.beacon.BeaconManager r5 = org.altbeacon.beacon.BeaconManager.getInstanceForApplication(r7)
            java.util.List r2 = r5.getBeaconParsers()
            int r1 = r2.size()
            java.util.ArrayList<org.altbeacon.beacon.BeaconParser> r0 = r6.mBeaconParsers
            int r0 = r0.size()
            if (r1 != r0) goto Lcf
            r4 = r3
        L1f:
            int r0 = r2.size()
            if (r4 >= r0) goto Lc5
            java.lang.Object r1 = r2.get(r4)
            org.altbeacon.beacon.BeaconParser r1 = (org.altbeacon.beacon.BeaconParser) r1
            java.util.ArrayList<org.altbeacon.beacon.BeaconParser> r0 = r6.mBeaconParsers
            java.lang.Object r0 = r0.get(r4)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lc1
            java.lang.String r2 = org.altbeacon.beacon.service.SettingsData.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Beacon parsers have changed to: "
            r1.<init>(r0)
            java.util.ArrayList<org.altbeacon.beacon.BeaconParser> r0 = r6.mBeaconParsers
            java.lang.Object r0 = r0.get(r4)
            org.altbeacon.beacon.BeaconParser r0 = (org.altbeacon.beacon.BeaconParser) r0
            java.lang.String r0 = r0.getLayout()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[r3]
            org.altbeacon.beacon.logging.LogManager.d(r2, r1, r0)
        L59:
            java.lang.String r2 = org.altbeacon.beacon.service.SettingsData.TAG
            java.lang.String r1 = "Updating beacon parsers"
            java.lang.Object[] r0 = new java.lang.Object[r3]
            org.altbeacon.beacon.logging.LogManager.d(r2, r1, r0)
            java.util.List r0 = r5.getBeaconParsers()
            r0.clear()
            java.util.List r1 = r5.getBeaconParsers()
            java.util.ArrayList<org.altbeacon.beacon.BeaconParser> r0 = r6.mBeaconParsers
            r1.addAll(r0)
            r7.reloadParsers()
        L75:
            org.altbeacon.beacon.service.MonitoringStatus r1 = org.altbeacon.beacon.service.MonitoringStatus.getInstanceForApplication(r7)
            boolean r0 = r1.isStatePreservationOn()
            if (r0 == 0) goto Laf
            java.lang.Boolean r0 = r6.mRegionStatePersistenceEnabled
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Laf
            r1.stopStatusPreservation()
        L8a:
            java.lang.Boolean r0 = r6.mAndroidLScanningDisabled
            boolean r0 = r0.booleanValue()
            org.altbeacon.beacon.BeaconManager.setAndroidLScanningDisabled(r0)
            java.lang.Long r0 = r6.mRegionExitPeriod
            long r0 = r0.longValue()
            org.altbeacon.beacon.BeaconManager.setRegionExitPeriod(r0)
            java.lang.Boolean r0 = r6.mUseTrackingCache
            boolean r0 = r0.booleanValue()
            org.altbeacon.beacon.service.RangeState.setUseTrackingCache(r0)
            java.lang.Boolean r0 = r6.mHardwareEqualityEnforced
            boolean r0 = r0.booleanValue()
            org.altbeacon.beacon.Beacon.setHardwareEqualityEnforced(r0)
            return
        Laf:
            boolean r0 = r1.isStatePreservationOn()
            if (r0 != 0) goto L8a
            java.lang.Boolean r0 = r6.mRegionStatePersistenceEnabled
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8a
            r1.startStatusPreservation()
            goto L8a
        Lc1:
            int r4 = r4 + 1
            goto L1f
        Lc5:
            java.lang.String r2 = org.altbeacon.beacon.service.SettingsData.TAG
            java.lang.String r1 = "Beacon parsers unchanged."
            java.lang.Object[] r0 = new java.lang.Object[r3]
            org.altbeacon.beacon.logging.LogManager.d(r2, r1, r0)
            goto L75
        Lcf:
            java.lang.String r1 = "Beacon parsers have been added or removed."
            java.lang.Object[] r0 = new java.lang.Object[r3]
            org.altbeacon.beacon.logging.LogManager.d(r4, r1, r0)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.beacon.service.SettingsData.apply(org.altbeacon.beacon.service.BeaconService):void");
    }

    public SettingsData collect(Context context) {
        BeaconManager instanceForApplication = BeaconManager.getInstanceForApplication(context);
        this.mBeaconParsers = new ArrayList<>(instanceForApplication.getBeaconParsers());
        this.mRegionStatePersistenceEnabled = Boolean.valueOf(instanceForApplication.isRegionStatePersistenceEnabled());
        this.mAndroidLScanningDisabled = Boolean.valueOf(BeaconManager.isAndroidLScanningDisabled());
        this.mRegionExitPeriod = Long.valueOf(BeaconManager.getRegionExitPeriod());
        this.mUseTrackingCache = Boolean.valueOf(RangeState.getUseTrackingCache());
        this.mHardwareEqualityEnforced = Boolean.valueOf(Beacon.getHardwareEqualityEnforced());
        return this;
    }
}
