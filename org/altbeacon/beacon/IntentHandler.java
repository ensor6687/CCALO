package org.altbeacon.beacon;

import android.content.Context;
import android.content.Intent;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.altbeacon.beacon.logging.LogManager;
import org.altbeacon.beacon.service.MonitoringData;
import org.altbeacon.beacon.service.MonitoringStatus;
import org.altbeacon.beacon.service.RangingData;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class IntentHandler {
    private static final String TAG = "IntentHandler";

    public void convertIntentsToCallbacks(Context context, Intent intent) {
        MonitoringData monitoringDataFromBundle;
        RangingData rangingDataFromBundle = null;
        if (intent != null && intent.getExtras() != null) {
            monitoringDataFromBundle = intent.getExtras().getBundle("monitoringData") != null ? MonitoringData.fromBundle(intent.getExtras().getBundle("monitoringData")) : null;
            if (intent.getExtras().getBundle("rangingData") != null) {
                rangingDataFromBundle = RangingData.fromBundle(intent.getExtras().getBundle("rangingData"));
            }
        } else {
            monitoringDataFromBundle = null;
        }
        if (rangingDataFromBundle != null) {
            String str = TAG;
            LogManager.d(str, "got ranging data", new Object[0]);
            if (rangingDataFromBundle.getBeacons() == null) {
                LogManager.w(str, "Ranging data has a null beacons collection", new Object[0]);
            }
            Set<RangeNotifier> rangingNotifiers = BeaconManager.getInstanceForApplication(context).getRangingNotifiers();
            Collection<Beacon> beacons = rangingDataFromBundle.getBeacons();
            if (rangingNotifiers != null) {
                Iterator<RangeNotifier> it2 = rangingNotifiers.iterator();
                while (it2.hasNext()) {
                    it2.next().didRangeBeaconsInRegion(beacons, rangingDataFromBundle.getRegion());
                }
            } else {
                LogManager.d(str, "but ranging notifier is null, so we're dropping it.", new Object[0]);
            }
            RangeNotifier dataRequestNotifier = BeaconManager.getInstanceForApplication(context).getDataRequestNotifier();
            if (dataRequestNotifier != null) {
                dataRequestNotifier.didRangeBeaconsInRegion(beacons, rangingDataFromBundle.getRegion());
            }
            if (BeaconManager.getInstanceForApplication(context).isRegionViewModelInitialized(rangingDataFromBundle.getRegion())) {
                BeaconManager.getInstanceForApplication(context).getRegionViewModel(rangingDataFromBundle.getRegion()).getRangedBeacons().postValue(rangingDataFromBundle.getBeacons());
            }
        }
        if (monitoringDataFromBundle != null) {
            LogManager.d(TAG, "got monitoring data", new Object[0]);
            Set<MonitorNotifier> monitoringNotifiers = BeaconManager.getInstanceForApplication(context).getMonitoringNotifiers();
            Region region = monitoringDataFromBundle.getRegion();
            Integer numValueOf = Integer.valueOf(monitoringDataFromBundle.isInside() ? 1 : 0);
            if (monitoringNotifiers != null) {
                for (MonitorNotifier monitorNotifier : monitoringNotifiers) {
                    LogManager.d(TAG, "Calling monitoring notifier: %s", monitorNotifier);
                    monitorNotifier.didDetermineStateForRegion(numValueOf.intValue(), region);
                    MonitoringStatus.getInstanceForApplication(context).updateLocalState(region, numValueOf);
                    if (monitoringDataFromBundle.isInside()) {
                        monitorNotifier.didEnterRegion(monitoringDataFromBundle.getRegion());
                    } else {
                        monitorNotifier.didExitRegion(monitoringDataFromBundle.getRegion());
                    }
                }
            }
            if (BeaconManager.getInstanceForApplication(context).isRegionViewModelInitialized(monitoringDataFromBundle.getRegion())) {
                BeaconManager.getInstanceForApplication(context).getRegionViewModel(monitoringDataFromBundle.getRegion()).getRegionState().postValue(numValueOf);
            }
        }
    }
}
