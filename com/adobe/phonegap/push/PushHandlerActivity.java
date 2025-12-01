package com.adobe.phonegap.push;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.RemoteInput;
import androidx.core.view.accessibility.AccessibilityEventCompat;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class PushHandlerActivity extends Activity implements PushConstants {
    private static String LOG_TAG = "Push_HandlerActivity";

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        FCMService fCMService = new FCMService();
        Intent intent = getIntent();
        int i = intent.getExtras().getInt(PushConstants.NOT_ID, 0);
        Log.d(LOG_TAG, "not id = " + i);
        fCMService.setNotification(i, "");
        super.onCreate(bundle);
        Log.v(LOG_TAG, "onCreate");
        Log.d(LOG_TAG, "callback = " + getIntent().getExtras().getString(PushConstants.CALLBACK));
        boolean z = getIntent().getExtras().getBoolean(PushConstants.FOREGROUND, true);
        boolean z2 = getIntent().getExtras().getBoolean(PushConstants.START_IN_BACKGROUND, false);
        boolean z3 = getIntent().getExtras().getBoolean(PushConstants.DISMISSED, false);
        Log.d(LOG_TAG, "dismissed = " + z3);
        if (!z2) {
            ((NotificationManager) getSystemService("notification")).cancel(FCMService.getAppName(this), i);
        }
        boolean zIsActive = PushPlugin.isActive();
        boolean zProcessPushBundle = processPushBundle(zIsActive, intent);
        Log.d(LOG_TAG, "bringToForeground = " + z);
        finish();
        if (!z3) {
            Log.d(LOG_TAG, "isPushPluginActive = " + zIsActive);
            if (!zIsActive && z && zProcessPushBundle) {
                Log.d(LOG_TAG, "forceMainActivityReload");
                forceMainActivityReload(false);
            } else if (z2) {
                Log.d(LOG_TAG, "startOnBackgroundTrue");
                forceMainActivityReload(true);
            } else {
                Log.d(LOG_TAG, "don't want main activity");
            }
        }
    }

    private boolean processPushBundle(boolean z, Intent intent) {
        Bundle resultsFromIntent;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            Bundle bundle = extras.getBundle(PushConstants.PUSH_BUNDLE);
            bundle.putBoolean(PushConstants.FOREGROUND, false);
            bundle.putBoolean(PushConstants.COLDSTART, !z);
            bundle.putBoolean(PushConstants.DISMISSED, extras.getBoolean(PushConstants.DISMISSED));
            bundle.putString(PushConstants.ACTION_CALLBACK, extras.getString(PushConstants.CALLBACK));
            bundle.remove(PushConstants.NO_CACHE);
            resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
            if (resultsFromIntent != null) {
                String string = resultsFromIntent.getCharSequence(PushConstants.INLINE_REPLY).toString();
                Log.d(LOG_TAG, "response: " + string);
                bundle.putString(PushConstants.INLINE_REPLY, string);
            }
            PushPlugin.sendExtras(bundle);
        } else {
            resultsFromIntent = null;
        }
        return resultsFromIntent == null;
    }

    private void forceMainActivityReload(boolean z) {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getApplicationContext().getPackageName());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            Bundle bundle = extras.getBundle(PushConstants.PUSH_BUNDLE);
            if (bundle != null) {
                launchIntentForPackage.putExtras(bundle);
            }
            launchIntentForPackage.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            launchIntentForPackage.addFlags(4);
            launchIntentForPackage.putExtra(PushConstants.START_IN_BACKGROUND, z);
        }
        startActivity(launchIntentForPackage);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        ((NotificationManager) getSystemService("notification")).cancelAll();
    }
}
