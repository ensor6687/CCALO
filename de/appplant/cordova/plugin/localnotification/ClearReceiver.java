package de.appplant.cordova.plugin.localnotification;

import de.appplant.cordova.plugin.notification.Notification;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ClearReceiver extends de.appplant.cordova.plugin.notification.ClearReceiver {
    @Override // de.appplant.cordova.plugin.notification.ClearReceiver, de.appplant.cordova.plugin.notification.AbstractClearReceiver
    public void onClear(Notification notification) {
        super.onClear(notification);
        LocalNotification.fireEvent("clear", notification);
    }
}
