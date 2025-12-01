package de.appplant.cordova.plugin.notification;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class TriggerReceiver extends AbstractTriggerReceiver {
    @Override // de.appplant.cordova.plugin.notification.AbstractTriggerReceiver
    public void onTrigger(Notification notification, boolean z) {
        notification.show();
    }

    @Override // de.appplant.cordova.plugin.notification.AbstractTriggerReceiver
    public Notification buildNotification(Builder builder) {
        return builder.build();
    }
}
