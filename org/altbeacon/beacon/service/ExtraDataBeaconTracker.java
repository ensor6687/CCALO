package org.altbeacon.beacon.service;

import java.io.Serializable;
import java.util.HashMap;
import org.altbeacon.beacon.Beacon;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ExtraDataBeaconTracker implements Serializable {
    private static final String TAG = "BeaconTracker";
    private final HashMap<String, HashMap<Integer, Beacon>> mBeaconsByKey;
    private final boolean matchBeaconsByServiceUUID;

    public ExtraDataBeaconTracker() {
        this(true);
    }

    public ExtraDataBeaconTracker(boolean z) {
        this.mBeaconsByKey = new HashMap<>();
        this.matchBeaconsByServiceUUID = z;
    }

    public synchronized Beacon track(Beacon beacon) {
        if (beacon.isMultiFrameBeacon() || beacon.getServiceUuid() != -1) {
            beacon = trackGattBeacon(beacon);
        }
        return beacon;
    }

    private Beacon trackGattBeacon(Beacon beacon) {
        if (beacon.isExtraBeaconData()) {
            updateTrackedBeacons(beacon);
            return null;
        }
        String beaconKey = getBeaconKey(beacon);
        HashMap<Integer, Beacon> map = this.mBeaconsByKey.get(beaconKey);
        if (map == null) {
            map = new HashMap<>();
        } else {
            beacon.setExtraDataFields(map.values().iterator().next().getExtraDataFields());
        }
        map.put(Integer.valueOf(beacon.hashCode()), beacon);
        this.mBeaconsByKey.put(beaconKey, map);
        return beacon;
    }

    private void updateTrackedBeacons(Beacon beacon) {
        HashMap<Integer, Beacon> map = this.mBeaconsByKey.get(getBeaconKey(beacon));
        if (map != null) {
            for (Beacon beacon2 : map.values()) {
                beacon2.setRssi(beacon.getRssi());
                beacon2.setExtraDataFields(beacon.getDataFields());
            }
        }
    }

    private String getBeaconKey(Beacon beacon) {
        if (this.matchBeaconsByServiceUUID) {
            return beacon.getBluetoothAddress() + beacon.getServiceUuid();
        }
        return beacon.getBluetoothAddress();
    }
}
