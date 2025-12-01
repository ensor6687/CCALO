package com.adobe.phonegap.push;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationManagerCompat;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.function.Predicate;
import me.leolin.shortcutbadger.ShortcutBadger;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PermissionHelper;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class PushPlugin extends CordovaPlugin implements PushConstants {
    public static final String LOG_TAG = "Push_Plugin";
    private static CordovaWebView gWebView = null;
    private static CallbackContext pushContext = null;
    private static List<Bundle> gCachedExtras = Collections.synchronizedList(new ArrayList());
    private static boolean gForeground = false;
    private static String registration_id = "";

    /* JADX INFO: Access modifiers changed from: private */
    public Context getApplicationContext() {
        return this.f221cordova.getActivity().getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONArray listChannels() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (NotificationChannel notificationChannel : ((NotificationManager) this.f221cordova.getActivity().getSystemService("notification")).getNotificationChannels()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PushConstants.CHANNEL_ID, notificationChannel.getId());
            jSONObject.put(PushConstants.CHANNEL_DESCRIPTION, notificationChannel.getDescription());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteChannel(String str) {
        ((NotificationManager) this.f221cordova.getActivity().getSystemService("notification")).deleteNotificationChannel(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createChannel(JSONObject jSONObject) throws JSONException {
        NotificationManager notificationManager = (NotificationManager) this.f221cordova.getActivity().getSystemService("notification");
        String packageName = getApplicationContext().getPackageName();
        NotificationChannel notificationChannel = new NotificationChannel(jSONObject.getString(PushConstants.CHANNEL_ID), jSONObject.optString(PushConstants.CHANNEL_DESCRIPTION, ""), jSONObject.optInt(PushConstants.CHANNEL_IMPORTANCE, 3));
        int iOptInt = jSONObject.optInt(PushConstants.CHANNEL_LIGHT_COLOR, -1);
        if (iOptInt != -1) {
            notificationChannel.setLightColor(iOptInt);
        }
        notificationChannel.setLockscreenVisibility(jSONObject.optInt("visibility", 1));
        notificationChannel.setShowBadge(jSONObject.optBoolean(PushConstants.BADGE, true));
        String strOptString = jSONObject.optString(PushConstants.SOUND, PushConstants.SOUND_DEFAULT);
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setContentType(4).setUsage(6).build();
        if (PushConstants.SOUND_RINGTONE.equals(strOptString)) {
            notificationChannel.setSound(Settings.System.DEFAULT_RINGTONE_URI, audioAttributesBuild);
        } else if (strOptString != null && !strOptString.contentEquals(PushConstants.SOUND_DEFAULT)) {
            notificationChannel.setSound(Uri.parse("android.resource://" + packageName + "/raw/" + strOptString), audioAttributesBuild);
        } else {
            notificationChannel.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, audioAttributesBuild);
        }
        notificationManager.createNotificationChannel(notificationChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createDefaultNotificationChannelIfNeeded(JSONObject jSONObject) {
        NotificationManager notificationManager = (NotificationManager) this.f221cordova.getActivity().getSystemService("notification");
        if (notificationManager.getNotificationChannels().stream().filter(new Predicate() { // from class: com.adobe.phonegap.push.PushPlugin$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return "CTBC_PUSH_CHANNEL".equals(((NotificationChannel) obj).getId());
            }
        }).findAny().isPresent()) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("CTBC_PUSH_CHANNEL", PushConstants.CTBC_PUSH_TITLE, 4);
        notificationChannel.enableVibration(jSONObject.optBoolean(PushConstants.VIBRATE, true));
        notificationChannel.setShowBadge(true);
        notificationManager.createNotificationChannel(notificationChannel);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, final JSONArray jSONArray, final CallbackContext callbackContext) {
        Log.v(LOG_TAG, "execute: action=" + str);
        gWebView = this.webView;
        if (PushConstants.INITIALIZE.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.1
                /* JADX WARN: Removed duplicated region for block: B:29:0x014f  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x01e4  */
                /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 533
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adobe.phonegap.push.PushPlugin.AnonymousClass1.run():void");
                }
            });
            return true;
        }
        if (PushConstants.UNREGISTER.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        SharedPreferences sharedPreferences = PushPlugin.this.getApplicationContext().getSharedPreferences(PushConstants.COM_ADOBE_PHONEGAP_PUSH, 0);
                        JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(0);
                        if (jSONArrayOptJSONArray != null && !"".equals(PushPlugin.registration_id)) {
                            PushPlugin.this.unsubscribeFromTopics(jSONArrayOptJSONArray, PushPlugin.registration_id);
                        } else {
                            FirebaseInstanceId.getInstance().deleteInstanceId();
                            Log.v(PushPlugin.LOG_TAG, "UNREGISTER");
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.remove(PushConstants.SOUND);
                            editorEdit.remove(PushConstants.VIBRATE);
                            editorEdit.remove(PushConstants.CLEAR_BADGE);
                            editorEdit.remove(PushConstants.CLEAR_NOTIFICATIONS);
                            editorEdit.remove(PushConstants.FORCE_SHOW);
                            editorEdit.remove(PushConstants.SENDER_ID);
                            editorEdit.commit();
                        }
                        callbackContext.success();
                    } catch (IOException e) {
                        Log.e(PushPlugin.LOG_TAG, "execute: Got JSON Exception " + e.getMessage());
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if (PushConstants.FINISH.equals(str)) {
            callbackContext.success();
            return true;
        }
        if (PushConstants.HAS_PERMISSION.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.3
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        Log.d(PushPlugin.LOG_TAG, "has permission: " + NotificationManagerCompat.from(PushPlugin.this.getApplicationContext()).areNotificationsEnabled());
                        jSONObject.put("isEnabled", NotificationManagerCompat.from(PushPlugin.this.getApplicationContext()).areNotificationsEnabled());
                        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
                        pluginResult.setKeepCallback(true);
                        callbackContext.sendPluginResult(pluginResult);
                    } catch (UnknownError e) {
                        callbackContext.error(e.getMessage());
                    } catch (JSONException e2) {
                        callbackContext.error(e2.getMessage());
                    }
                }
            });
            return true;
        }
        if (PushConstants.SET_APPLICATION_ICON_BADGE_NUMBER.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.4
                @Override // java.lang.Runnable
                public void run() {
                    Log.v(PushPlugin.LOG_TAG, "setApplicationIconBadgeNumber: data=" + jSONArray.toString());
                    try {
                        PushPlugin.setApplicationIconBadgeNumber(PushPlugin.this.getApplicationContext(), jSONArray.getJSONObject(0).getInt(PushConstants.BADGE));
                    } catch (JSONException e) {
                        callbackContext.error(e.getMessage());
                    }
                    callbackContext.success();
                }
            });
            return true;
        }
        if (PushConstants.GET_APPLICATION_ICON_BADGE_NUMBER.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.5
                @Override // java.lang.Runnable
                public void run() {
                    Log.v(PushPlugin.LOG_TAG, PushConstants.GET_APPLICATION_ICON_BADGE_NUMBER);
                    callbackContext.success(PushPlugin.getApplicationIconBadgeNumber(PushPlugin.this.getApplicationContext()));
                }
            });
            return true;
        }
        if (PushConstants.CLEAR_ALL_NOTIFICATIONS.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.6
                @Override // java.lang.Runnable
                public void run() {
                    Log.v(PushPlugin.LOG_TAG, PushConstants.CLEAR_ALL_NOTIFICATIONS);
                    PushPlugin.this.clearAllNotifications();
                    callbackContext.success();
                }
            });
            return true;
        }
        if (PushConstants.SUBSCRIBE.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.7
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        PushPlugin.this.subscribeToTopic(jSONArray.getString(0), PushPlugin.registration_id);
                        callbackContext.success();
                    } catch (JSONException e) {
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if (PushConstants.UNSUBSCRIBE.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.8
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        PushPlugin.this.unsubscribeFromTopic(jSONArray.getString(0), PushPlugin.registration_id);
                        callbackContext.success();
                    } catch (JSONException e) {
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if (PushConstants.CREATE_CHANNEL.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PushPlugin.this.createChannel(jSONArray.getJSONObject(0));
                        callbackContext.success();
                    } catch (JSONException e) {
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if (PushConstants.DELETE_CHANNEL.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.10
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        PushPlugin.this.deleteChannel(jSONArray.getString(0));
                        callbackContext.success();
                    } catch (JSONException e) {
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if (PushConstants.LIST_CHANNELS.equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.adobe.phonegap.push.PushPlugin.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        callbackContext.success(PushPlugin.this.listChannels());
                    } catch (JSONException e) {
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        Log.e(LOG_TAG, "Invalid action : " + str);
        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.INVALID_ACTION));
        return false;
    }

    public static void sendEvent(JSONObject jSONObject) {
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
        pluginResult.setKeepCallback(true);
        CallbackContext callbackContext = pushContext;
        if (callbackContext != null) {
            callbackContext.sendPluginResult(pluginResult);
        }
    }

    public static void sendError(String str) {
        PluginResult pluginResult = new PluginResult(PluginResult.Status.ERROR, str);
        pluginResult.setKeepCallback(true);
        CallbackContext callbackContext = pushContext;
        if (callbackContext != null) {
            callbackContext.sendPluginResult(pluginResult);
        }
    }

    public static void sendExtras(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString(PushConstants.NO_CACHE);
            if (gWebView != null) {
                sendEvent(convertBundleToJson(bundle));
            } else if (!"1".equals(string)) {
                Log.v(LOG_TAG, "sendExtras: caching extras to send at a later time.");
                gCachedExtras.add(bundle);
            }
        }
    }

    public static int getApplicationIconBadgeNumber(Context context) {
        return context.getSharedPreferences(PushConstants.BADGE, 0).getInt(PushConstants.BADGE, 0);
    }

    public static void setApplicationIconBadgeNumber(Context context, int i) {
        if (i > 0) {
            ShortcutBadger.applyCount(context, i);
        } else {
            ShortcutBadger.removeCount(context);
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PushConstants.BADGE, 0).edit();
        editorEdit.putInt(PushConstants.BADGE, Math.max(i, 0));
        editorEdit.apply();
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
        if (Build.VERSION.SDK_INT >= 33 && !PermissionHelper.hasPermission(this, "android.permission.POST_NOTIFICATIONS")) {
            PermissionHelper.requestPermission(this, 0, "android.permission.POST_NOTIFICATIONS");
        }
        gForeground = true;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onPause(boolean z) {
        super.onPause(z);
        gForeground = false;
        if (getApplicationContext().getSharedPreferences(PushConstants.COM_ADOBE_PHONEGAP_PUSH, 0).getBoolean(PushConstants.CLEAR_NOTIFICATIONS, true)) {
            clearAllNotifications();
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onResume(boolean z) {
        super.onResume(z);
        gForeground = true;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        super.onDestroy();
        gForeground = false;
        gWebView = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllNotifications() {
        ((NotificationManager) this.f221cordova.getActivity().getSystemService("notification")).cancelAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void subscribeToTopics(JSONArray jSONArray, String str) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                subscribeToTopic(jSONArray.optString(i, null), str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void subscribeToTopic(String str, String str2) {
        if (str != null) {
            Log.d(LOG_TAG, "Subscribing to topic: " + str);
            FirebaseMessaging.getInstance().subscribeToTopic(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unsubscribeFromTopics(JSONArray jSONArray, String str) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                unsubscribeFromTopic(jSONArray.optString(i, null), str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unsubscribeFromTopic(String str, String str2) {
        if (str != null) {
            Log.d(LOG_TAG, "Unsubscribing to topic: " + str);
            FirebaseMessaging.getInstance().unsubscribeFromTopic(str);
        }
    }

    private static JSONObject convertBundleToJson(Bundle bundle) throws JSONException {
        Log.d(LOG_TAG, "convert extras to json");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            HashSet hashSet = new HashSet();
            Collections.addAll(hashSet, "title", PushConstants.MESSAGE, "count", PushConstants.SOUND, PushConstants.IMAGE);
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                Log.d(LOG_TAG, "key = " + str);
                if (hashSet.contains(str)) {
                    jSONObject.put(str, obj);
                } else if (str.equals(PushConstants.COLDSTART)) {
                    jSONObject2.put(str, bundle.getBoolean(PushConstants.COLDSTART));
                } else if (str.equals(PushConstants.SEND_ONLY_DATA)) {
                    jSONObject2.put(str, bundle.getBoolean(PushConstants.SEND_ONLY_DATA));
                } else if (str.equals(PushConstants.FOREGROUND)) {
                    jSONObject2.put(str, bundle.getBoolean(PushConstants.FOREGROUND));
                } else if (str.equals(PushConstants.DISMISSED)) {
                    jSONObject2.put(str, bundle.getBoolean(PushConstants.DISMISSED));
                } else if (obj instanceof String) {
                    String str2 = (String) obj;
                    try {
                        if (str2.startsWith("{")) {
                            jSONObject2.put(str, new JSONObject(str2));
                        } else if (str2.startsWith("[")) {
                            jSONObject2.put(str, new JSONArray(str2));
                        } else {
                            jSONObject2.put(str, obj);
                        }
                    } catch (Exception unused) {
                        jSONObject2.put(str, obj);
                    }
                }
            }
            jSONObject.put(PushConstants.ADDITIONAL_DATA, jSONObject2);
            Log.v(LOG_TAG, "extrasToJSON: " + jSONObject.toString());
            return jSONObject;
        } catch (JSONException unused2) {
            Log.e(LOG_TAG, "extrasToJSON: JSON exception");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getStringResourceByName(String str) {
        AppCompatActivity activity = this.f221cordova.getActivity();
        return activity.getString(activity.getResources().getIdentifier(str, TypedValues.Custom.S_STRING, activity.getPackageName()));
    }

    public static boolean isInForeground() {
        return gForeground;
    }

    public static boolean isActive() {
        return gWebView != null;
    }

    protected static void setRegistrationID(String str) {
        registration_id = str;
    }
}
