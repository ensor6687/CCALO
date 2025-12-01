package com.unarin.cordova.beacon;

import org.altbeacon.beacon.Region;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public interface IBeaconServiceNotifier {
    void didChangeAuthorizationStatus(String str);

    void didStartMonitoringForRegion(Region region);

    void monitoringDidFailForRegion(Region region, Exception exc);

    void rangingBeaconsDidFailForRegion(Region region, Exception exc);
}
