package com.adobe.phonegap.push;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.RemoteInput;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class BackgroundActionButtonHandler extends BroadcastReceiver implements PushConstants {
    private static String LOG_TAG = "Push_BGActionButton";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        Log.d(LOG_TAG, "BackgroundActionButtonHandler = " + extras);
        int intExtra = intent.getIntExtra(PushConstants.NOT_ID, 0);
        Log.d(LOG_TAG, "not id = " + intExtra);
        ((NotificationManager) context.getSystemService("notification")).cancel(FCMService.getAppName(context), intExtra);
        if (extras != null) {
            Bundle bundle = extras.getBundle(PushConstants.PUSH_BUNDLE);
            bundle.putBoolean(PushConstants.FOREGROUND, false);
            bundle.putBoolean(PushConstants.COLDSTART, false);
            bundle.putString(PushConstants.ACTION_CALLBACK, extras.getString(PushConstants.CALLBACK));
            Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
            if (resultsFromIntent != null) {
                String string = resultsFromIntent.getCharSequence(PushConstants.INLINE_REPLY).toString();
                Log.d(LOG_TAG, "response: " + string);
                bundle.putString(PushConstants.INLINE_REPLY, string);
            }
            PushPlugin.sendExtras(bundle);
        }
    }
}
