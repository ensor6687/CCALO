package de.appplant.cordova.plugin.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class AbstractClearReceiver extends BroadcastReceiver {
    public abstract void onClear(Notification notification);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            onClear(new Builder(context, new JSONObject(intent.getExtras().getString("NOTIFICATION_OPTIONS"))).build());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
