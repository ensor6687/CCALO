package de.appplant.cordova.plugin.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class AbstractTriggerReceiver extends BroadcastReceiver {
    public abstract Notification buildNotification(Builder builder);

    public abstract void onTrigger(Notification notification, boolean z);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            Options options = new Options(context).parse(new JSONObject(intent.getExtras().getString("NOTIFICATION_OPTIONS")));
            if (options == null || isFirstAlarmInFuture(options).booleanValue()) {
                return;
            }
            Notification notificationBuildNotification = buildNotification(new Builder(options));
            onTrigger(notificationBuildNotification, notificationBuildNotification.isUpdate(false));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private Boolean isFirstAlarmInFuture(Options options) {
        Notification notificationBuild = new Builder(options).build();
        boolean z = false;
        if (!notificationBuild.isRepeating()) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(notificationBuild.getOptions().getTriggerDate());
        int i = calendar2.get(11);
        int i2 = calendar2.get(12);
        int i3 = calendar.get(11);
        int i4 = calendar.get(12);
        if (i3 != i && i4 != i2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
