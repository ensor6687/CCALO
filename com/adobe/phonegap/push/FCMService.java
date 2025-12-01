package com.adobe.phonegap.push;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.core.app.RemoteInput;
import androidx.core.internal.view.SupportMenu;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class FCMService extends FirebaseMessagingService implements PushConstants {
    private static final String LOG_TAG = "Push_FCMService";
    private static HashMap<Integer, ArrayList<String>> messageMap = new HashMap<>();

    public void setNotification(int i, String str) {
        ArrayList<String> arrayList = messageMap.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            messageMap.put(Integer.valueOf(i), arrayList);
        }
        if (str.isEmpty()) {
            arrayList.clear();
        } else {
            arrayList.add(str);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) throws JSONException, NumberFormatException {
        String from = remoteMessage.getFrom();
        Log.d(LOG_TAG, "onMessage - from: " + from);
        Bundle bundle = new Bundle();
        if (remoteMessage.getNotification() != null) {
            bundle.putString("title", remoteMessage.getNotification().getTitle());
            bundle.putString(PushConstants.MESSAGE, remoteMessage.getNotification().getBody());
            bundle.putString(PushConstants.SOUND, remoteMessage.getNotification().getSound());
            bundle.putString(PushConstants.ICON, remoteMessage.getNotification().getIcon());
            bundle.putString("color", remoteMessage.getNotification().getColor());
        }
        for (Map.Entry<String, String> entry : remoteMessage.getData().entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        if (isAvailableSender(from)) {
            Context applicationContext = getApplicationContext();
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PushConstants.COM_ADOBE_PHONEGAP_PUSH, 0);
            boolean z = sharedPreferences.getBoolean(PushConstants.FORCE_SHOW, false);
            boolean z2 = sharedPreferences.getBoolean(PushConstants.CLEAR_BADGE, false);
            String string = sharedPreferences.getString(PushConstants.MESSAGE_KEY, PushConstants.MESSAGE);
            String string2 = sharedPreferences.getString(PushConstants.TITLE_KEY, "title");
            Bundle bundleNormalizeExtras = normalizeExtras(applicationContext, bundle, string, string2);
            Bundle bundleNormalizeExtras2 = normalizeExtras(applicationContext, bundle, string, string2);
            bundleNormalizeExtras.putBoolean(PushConstants.SEND_ONLY_DATA, true);
            if (z2) {
                PushPlugin.setApplicationIconBadgeNumber(getApplicationContext(), 0);
            }
            if (!z && PushPlugin.isInForeground()) {
                Log.d(LOG_TAG, PushConstants.FOREGROUND);
                bundleNormalizeExtras.putBoolean(PushConstants.FOREGROUND, true);
                bundleNormalizeExtras.putBoolean(PushConstants.COLDSTART, false);
                PushPlugin.sendExtras(bundleNormalizeExtras);
                return;
            }
            if (z && PushPlugin.isInForeground()) {
                Log.d(LOG_TAG, "foreground force");
                bundleNormalizeExtras.putBoolean(PushConstants.FOREGROUND, true);
                bundleNormalizeExtras.putBoolean(PushConstants.COLDSTART, false);
                bundleNormalizeExtras2.putBoolean(PushConstants.FOREGROUND, true);
                bundleNormalizeExtras2.putBoolean(PushConstants.COLDSTART, false);
                PushPlugin.sendExtras(bundleNormalizeExtras);
                showNotificationIfPossible(applicationContext, bundleNormalizeExtras2);
                return;
            }
            Log.d(LOG_TAG, "background");
            bundleNormalizeExtras.putBoolean(PushConstants.FOREGROUND, false);
            bundleNormalizeExtras.putBoolean(PushConstants.COLDSTART, PushPlugin.isActive());
            bundleNormalizeExtras2.putBoolean(PushConstants.FOREGROUND, false);
            bundleNormalizeExtras2.putBoolean(PushConstants.COLDSTART, PushPlugin.isActive());
            PushPlugin.sendExtras(bundleNormalizeExtras);
            showNotificationIfPossible(applicationContext, bundleNormalizeExtras2);
        }
    }

    private void replaceKey(Context context, String str, String str2, Bundle bundle, Bundle bundle2) {
        Object obj = bundle.get(str);
        if (obj != null) {
            if (obj instanceof String) {
                bundle2.putString(str2, localizeKey(context, str2, (String) obj));
                return;
            }
            if (obj instanceof Boolean) {
                bundle2.putBoolean(str2, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Number) {
                bundle2.putDouble(str2, ((Number) obj).doubleValue());
            } else {
                bundle2.putString(str2, String.valueOf(obj));
            }
        }
    }

    private String localizeKey(Context context, String str, String str2) throws JSONException {
        if (!str.equals("title") && !str.equals(PushConstants.MESSAGE) && !str.equals(PushConstants.SUMMARY_TEXT)) {
            return str2;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String string = jSONObject.getString(PushConstants.LOC_KEY);
            ArrayList arrayList = new ArrayList();
            if (!jSONObject.isNull(PushConstants.LOC_DATA)) {
                JSONArray jSONArray = new JSONArray(jSONObject.getString(PushConstants.LOC_DATA));
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
            }
            String packageName = context.getPackageName();
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier(string, TypedValues.Custom.S_STRING, packageName);
            if (identifier != 0) {
                return resources.getString(identifier, arrayList.toArray());
            }
            Log.d(LOG_TAG, "can't find resource for locale key = " + string);
            return str2;
        } catch (JSONException e) {
            Log.d(LOG_TAG, "no locale found for key = " + str + ", error " + e.getMessage());
            return str2;
        }
    }

    private String normalizeKey(String str, String str2, String str3) {
        if (str.equals(PushConstants.BODY) || str.equals(PushConstants.ALERT) || str.equals(PushConstants.MP_MESSAGE) || str.equals(PushConstants.GCM_NOTIFICATION_BODY) || str.equals(PushConstants.TWILIO_BODY) || str.equals(str2)) {
            return PushConstants.MESSAGE;
        }
        if (str.equals(PushConstants.TWILIO_TITLE) || str.equals(PushConstants.SUBJECT) || str.equals(str3)) {
            return "title";
        }
        if (str.equals(PushConstants.MSGCNT) || str.equals(PushConstants.BADGE)) {
            return "count";
        }
        if (str.equals(PushConstants.SOUNDNAME) || str.equals(PushConstants.TWILIO_SOUND)) {
            return PushConstants.SOUND;
        }
        if (str.startsWith(PushConstants.GCM_NOTIFICATION)) {
            return str.substring(17, str.length());
        }
        if (str.startsWith("gcm.n.")) {
            return str.substring(7, str.length());
        }
        return str.startsWith(PushConstants.UA_PREFIX) ? str.substring(22, str.length()).toLowerCase() : str;
    }

    private Bundle normalizeExtras(Context context, Bundle bundle, String str, String str2) throws JSONException {
        JSONObject jSONObject;
        Log.d(LOG_TAG, "normalize extras");
        Bundle bundle2 = new Bundle();
        for (String str3 : bundle.keySet()) {
            Log.d(LOG_TAG, "key = " + str3);
            if (str3.equals("data") || str3.equals(PushConstants.MESSAGE) || str3.equals(str)) {
                Object obj = bundle.get(str3);
                if ((obj instanceof String) && ((String) obj).startsWith("{")) {
                    Log.d(LOG_TAG, "extracting nested message data from key = " + str3);
                    try {
                        jSONObject = new JSONObject((String) obj);
                    } catch (JSONException unused) {
                        Log.e(LOG_TAG, "normalizeExtras: JSON exception");
                    }
                    if (jSONObject.has(PushConstants.ALERT) || jSONObject.has(PushConstants.MESSAGE) || jSONObject.has(PushConstants.BODY) || jSONObject.has("title") || jSONObject.has(str) || jSONObject.has(str2)) {
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Log.d(LOG_TAG, "key = data/" + next);
                            String string = jSONObject.getString(next);
                            String strNormalizeKey = normalizeKey(next, str, str2);
                            bundle2.putString(strNormalizeKey, localizeKey(context, strNormalizeKey, string));
                        }
                    } else if (jSONObject.has(PushConstants.LOC_KEY) || jSONObject.has(PushConstants.LOC_DATA)) {
                        String strNormalizeKey2 = normalizeKey(str3, str, str2);
                        Log.d(LOG_TAG, "replace key " + str3 + " with " + strNormalizeKey2);
                        replaceKey(context, str3, strNormalizeKey2, bundle, bundle2);
                    }
                } else {
                    String strNormalizeKey3 = normalizeKey(str3, str, str2);
                    Log.d(LOG_TAG, "replace key " + str3 + " with " + strNormalizeKey3);
                    replaceKey(context, str3, strNormalizeKey3, bundle, bundle2);
                }
            } else if (str3.equals("notification")) {
                Bundle bundle3 = bundle.getBundle(str3);
                for (String str4 : bundle3.keySet()) {
                    Log.d(LOG_TAG, "notifkey = " + str4);
                    String strNormalizeKey4 = normalizeKey(str4, str, str2);
                    Log.d(LOG_TAG, "replace key " + str4 + " with " + strNormalizeKey4);
                    bundle2.putString(strNormalizeKey4, localizeKey(context, strNormalizeKey4, bundle3.getString(str4)));
                }
            } else {
                String strNormalizeKey5 = normalizeKey(str3, str, str2);
                Log.d(LOG_TAG, "replace key " + str3 + " with " + strNormalizeKey5);
                replaceKey(context, str3, strNormalizeKey5, bundle, bundle2);
            }
        }
        return bundle2;
    }

    private int extractBadgeCount(Bundle bundle) throws NumberFormatException {
        String string = bundle.getString("count");
        int i = -1;
        if (string == null) {
            return -1;
        }
        try {
            i = Integer.parseInt(string);
            return i;
        } catch (NumberFormatException e) {
            Log.e(LOG_TAG, e.getLocalizedMessage(), e);
            return i;
        }
    }

    private void showNotificationIfPossible(Context context, Bundle bundle) throws JSONException, NumberFormatException {
        String string = bundle.getString(PushConstants.MESSAGE);
        String string2 = bundle.getString("title");
        String string3 = bundle.getString(PushConstants.CONTENT_AVAILABLE);
        String string4 = bundle.getString(PushConstants.FORCE_START);
        int iExtractBadgeCount = extractBadgeCount(bundle);
        if (iExtractBadgeCount >= 0) {
            Log.d(LOG_TAG, "count =[" + iExtractBadgeCount + "]");
            PushPlugin.setApplicationIconBadgeNumber(context, iExtractBadgeCount);
        }
        Log.d(LOG_TAG, "message =[" + string + "]");
        Log.d(LOG_TAG, "title =[" + string2 + "]");
        Log.d(LOG_TAG, "contentAvailable =[" + string3 + "]");
        Log.d(LOG_TAG, "forceStart =[" + string4 + "]");
        if ((string != null && string.length() != 0) || (string2 != null && string2.length() != 0)) {
            Log.d(LOG_TAG, "create notification");
            if (string2 == null || string2.isEmpty()) {
                bundle.putString("title", getAppName(this));
            }
            createNotification(context, bundle);
        }
        if (!PushPlugin.isActive() && "1".equals(string4)) {
            Log.d(LOG_TAG, "app is not running but we should start it and put in background");
            Intent intent = new Intent(this, (Class<?>) PushHandlerActivity.class);
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            intent.putExtra(PushConstants.PUSH_BUNDLE, bundle);
            intent.putExtra(PushConstants.START_IN_BACKGROUND, true);
            intent.putExtra(PushConstants.FOREGROUND, false);
            startActivity(intent);
            return;
        }
        if ("1".equals(string3)) {
            Log.d(LOG_TAG, "app is not running and content available true");
            Log.d(LOG_TAG, "send notification event");
            PushPlugin.sendExtras(bundle);
        }
    }

    public void createNotification(Context context, Bundle bundle) throws JSONException, NumberFormatException {
        String string;
        NotificationCompat.Builder builder;
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        String appName = getAppName(this);
        String packageName = context.getPackageName();
        Resources resources = context.getResources();
        int i = parseInt(PushConstants.NOT_ID, bundle);
        Intent intent = new Intent(this, (Class<?>) PushHandlerActivity.class);
        intent.addFlags(603979776);
        intent.putExtra(PushConstants.PUSH_BUNDLE, bundle);
        intent.putExtra(PushConstants.NOT_ID, i);
        PendingIntent activity = PendingIntent.getActivity(this, new SecureRandom().nextInt(), intent, 167772160);
        Intent intent2 = new Intent(this, (Class<?>) PushDismissedHandler.class);
        intent2.putExtra(PushConstants.PUSH_BUNDLE, bundle);
        intent2.putExtra(PushConstants.NOT_ID, i);
        intent2.putExtra(PushConstants.DISMISSED, true);
        intent2.setAction(PushConstants.PUSH_DISMISSED);
        PendingIntent broadcast = PendingIntent.getBroadcast(this, new SecureRandom().nextInt(), intent2, 301989888);
        String string2 = bundle.getString(PushConstants.ANDROID_CHANNEL_ID);
        if (string2 != null) {
            builder = new NotificationCompat.Builder(context, string2);
        } else {
            List<NotificationChannel> notificationChannels = notificationManager.getNotificationChannels();
            if (notificationChannels.size() != 1) {
                string = bundle.getString(PushConstants.ANDROID_CHANNEL_ID, "CTBC_PUSH_CHANNEL");
            } else {
                string = notificationChannels.get(0).getId();
            }
            Log.d(LOG_TAG, "Using channel ID = " + string);
            builder = new NotificationCompat.Builder(context, string);
        }
        builder.setWhen(System.currentTimeMillis()).setContentTitle(fromHtml(bundle.getString("title"))).setTicker(fromHtml(bundle.getString("title"))).setContentIntent(activity).setDeleteIntent(broadcast).setAutoCancel(true);
        SharedPreferences sharedPreferences = context.getSharedPreferences(PushConstants.COM_ADOBE_PHONEGAP_PUSH, 0);
        String string3 = sharedPreferences.getString(PushConstants.ICON, null);
        String string4 = sharedPreferences.getString(PushConstants.ICON_COLOR, null);
        boolean z = sharedPreferences.getBoolean(PushConstants.SOUND, true);
        boolean z2 = sharedPreferences.getBoolean(PushConstants.VIBRATE, true);
        Log.d(LOG_TAG, "stored icon=" + string3);
        Log.d(LOG_TAG, "stored iconColor=" + string4);
        Log.d(LOG_TAG, "stored sound=" + z);
        Log.d(LOG_TAG, "stored vibrate=" + z2);
        setNotificationVibration(bundle, Boolean.valueOf(z2), builder);
        setNotificationIconColor(bundle.getString("color"), builder, string4);
        setNotificationSmallIcon(context, bundle, packageName, resources, builder, string3);
        setNotificationLargeIcon(bundle, packageName, resources, builder);
        if (z) {
            setNotificationSound(context, bundle, builder);
        }
        setNotificationLedColor(bundle, builder);
        setNotificationPriority(bundle, builder);
        setNotificationMessage(i, bundle, builder);
        setNotificationCount(context, bundle, builder);
        setNotificationOngoing(bundle, builder);
        setVisibility(context, bundle, builder);
        createActions(bundle, builder, resources, packageName, i);
        notificationManager.notify(appName, i, builder.build());
    }

    private void updateIntent(Intent intent, String str, Bundle bundle, boolean z, int i) {
        intent.putExtra(PushConstants.CALLBACK, str);
        intent.putExtra(PushConstants.PUSH_BUNDLE, bundle);
        intent.putExtra(PushConstants.FOREGROUND, z);
        intent.putExtra(PushConstants.NOT_ID, i);
    }

    private void createActions(Bundle bundle, NotificationCompat.Builder builder, Resources resources, String str, int i) throws JSONException {
        PendingIntent broadcast;
        NotificationCompat.Builder builder2 = builder;
        Log.d(LOG_TAG, "create actions: with in-line");
        String string = bundle.getString(PushConstants.ACTIONS);
        if (string != null) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                while (i2 < jSONArray.length()) {
                    int iNextInt = new SecureRandom().nextInt(2000000000) + 1;
                    Log.d(LOG_TAG, "adding action");
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    Log.d(LOG_TAG, "adding callback = " + jSONObject.getString(PushConstants.CALLBACK));
                    boolean zOptBoolean = jSONObject.optBoolean(PushConstants.FOREGROUND, true);
                    boolean zOptBoolean2 = jSONObject.optBoolean("inline", false);
                    if (zOptBoolean2) {
                        Log.d(LOG_TAG, "Version: " + Build.VERSION.SDK_INT + " = 23");
                        Log.d(LOG_TAG, "push receiver");
                        Intent intent = new Intent(this, (Class<?>) BackgroundActionButtonHandler.class);
                        updateIntent(intent, jSONObject.getString(PushConstants.CALLBACK), bundle, zOptBoolean, i);
                        Log.d(LOG_TAG, "push receiver for notId " + i);
                        broadcast = PendingIntent.getBroadcast(this, iNextInt, intent, 1107296256);
                    } else if (zOptBoolean) {
                        Intent intent2 = new Intent(this, (Class<?>) PushHandlerActivity.class);
                        updateIntent(intent2, jSONObject.getString(PushConstants.CALLBACK), bundle, zOptBoolean, i);
                        broadcast = PendingIntent.getActivity(this, iNextInt, intent2, 167772160);
                    } else {
                        Intent intent3 = new Intent(this, (Class<?>) BackgroundActionButtonHandler.class);
                        updateIntent(intent3, jSONObject.getString(PushConstants.CALLBACK), bundle, zOptBoolean, i);
                        broadcast = PendingIntent.getBroadcast(this, iNextInt, intent3, 167772160);
                    }
                    NotificationCompat.Action.Builder builder3 = new NotificationCompat.Action.Builder(getImageId(resources, jSONObject.optString(PushConstants.ICON, ""), str), jSONObject.getString("title"), broadcast);
                    if (zOptBoolean2) {
                        Log.d(LOG_TAG, "create remote input");
                        builder3.addRemoteInput(new RemoteInput.Builder(PushConstants.INLINE_REPLY).setLabel(jSONObject.optString(PushConstants.INLINE_REPLY_LABEL, "Enter your reply here")).build());
                    }
                    NotificationCompat.Action actionBuild = builder3.build();
                    arrayList.add(builder3.build());
                    if (!zOptBoolean2) {
                        builder.addAction(getImageId(resources, jSONObject.optString(PushConstants.ICON, ""), str), jSONObject.getString("title"), broadcast);
                    } else {
                        builder.addAction(actionBuild);
                    }
                    i2++;
                    builder2 = builder;
                }
                builder2.extend(new NotificationCompat.WearableExtender().addActions(arrayList));
                arrayList.clear();
            } catch (JSONException unused) {
            }
        }
    }

    private void setNotificationCount(Context context, Bundle bundle, NotificationCompat.Builder builder) throws NumberFormatException {
        int iExtractBadgeCount = extractBadgeCount(bundle);
        if (iExtractBadgeCount >= 0) {
            Log.d(LOG_TAG, "count =[" + iExtractBadgeCount + "]");
            builder.setNumber(iExtractBadgeCount);
        }
    }

    private void setVisibility(Context context, Bundle bundle, NotificationCompat.Builder builder) {
        String string = bundle.getString("visibility");
        if (string != null) {
            try {
                Integer numValueOf = Integer.valueOf(Integer.parseInt(string));
                if (numValueOf.intValue() >= -1 && numValueOf.intValue() <= 1) {
                    builder.setVisibility(numValueOf.intValue());
                } else {
                    Log.e(LOG_TAG, "Visibility parameter must be between -1 and 1");
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    private void setNotificationVibration(Bundle bundle, Boolean bool, NotificationCompat.Builder builder) {
        String string = bundle.getString(PushConstants.VIBRATION_PATTERN);
        if (string != null) {
            String[] strArrSplit = string.replaceAll("\\[", "").replaceAll("\\]", "").split(",");
            long[] jArr = new long[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                try {
                    jArr[i] = Long.parseLong(strArrSplit[i].trim());
                } catch (NumberFormatException unused) {
                }
            }
            builder.setVibrate(jArr);
            return;
        }
        if (bool.booleanValue()) {
            builder.setDefaults(2);
        }
    }

    private void setNotificationOngoing(Bundle bundle, NotificationCompat.Builder builder) {
        builder.setOngoing(Boolean.parseBoolean(bundle.getString(PushConstants.ONGOING, "false")));
    }

    private void setNotificationMessage(int i, Bundle bundle, NotificationCompat.Builder builder) {
        String string = bundle.getString(PushConstants.MESSAGE);
        String string2 = bundle.getString(PushConstants.STYLE, "text");
        if (PushConstants.STYLE_INBOX.equals(string2)) {
            setNotification(i, string);
            builder.setContentText(fromHtml(string));
            ArrayList<String> arrayList = messageMap.get(Integer.valueOf(i));
            Integer numValueOf = Integer.valueOf(arrayList.size());
            if (numValueOf.intValue() > 1) {
                String string3 = numValueOf.toString();
                String strReplace = numValueOf + " more";
                if (bundle.getString(PushConstants.SUMMARY_TEXT) != null) {
                    strReplace = bundle.getString(PushConstants.SUMMARY_TEXT).replace("%n%", string3);
                }
                NotificationCompat.InboxStyle summaryText = new NotificationCompat.InboxStyle().setBigContentTitle(fromHtml(bundle.getString("title"))).setSummaryText(fromHtml(strReplace));
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    summaryText.addLine(fromHtml(arrayList.get(size)));
                }
                builder.setStyle(summaryText);
                return;
            }
            NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle();
            if (string != null) {
                bigTextStyle.bigText(fromHtml(string));
                bigTextStyle.setBigContentTitle(fromHtml(bundle.getString("title")));
                builder.setStyle(bigTextStyle);
                return;
            }
            return;
        }
        if ("picture".equals(string2)) {
            setNotification(i, "");
            NotificationCompat.BigPictureStyle bigPictureStyle = new NotificationCompat.BigPictureStyle();
            bigPictureStyle.bigPicture(getBitmapFromURL(bundle.getString("picture")));
            bigPictureStyle.setBigContentTitle(fromHtml(bundle.getString("title")));
            bigPictureStyle.setSummaryText(fromHtml(bundle.getString(PushConstants.SUMMARY_TEXT)));
            builder.setContentTitle(fromHtml(bundle.getString("title")));
            builder.setContentText(fromHtml(string));
            builder.setStyle(bigPictureStyle);
            return;
        }
        setNotification(i, "");
        NotificationCompat.BigTextStyle bigTextStyle2 = new NotificationCompat.BigTextStyle();
        if (string != null) {
            builder.setContentText(fromHtml(string));
            bigTextStyle2.bigText(fromHtml(string));
            bigTextStyle2.setBigContentTitle(fromHtml(bundle.getString("title")));
            String string4 = bundle.getString(PushConstants.SUMMARY_TEXT);
            if (string4 != null) {
                bigTextStyle2.setSummaryText(fromHtml(string4));
            }
            builder.setStyle(bigTextStyle2);
        }
    }

    private void setNotificationSound(Context context, Bundle bundle, NotificationCompat.Builder builder) {
        String string = bundle.getString(PushConstants.SOUNDNAME);
        if (string == null) {
            string = bundle.getString(PushConstants.SOUND);
        }
        if (PushConstants.SOUND_RINGTONE.equals(string)) {
            builder.setSound(Settings.System.DEFAULT_RINGTONE_URI);
            return;
        }
        if (string != null && !string.contentEquals(PushConstants.SOUND_DEFAULT)) {
            Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + string);
            Log.d(LOG_TAG, uri.toString());
            builder.setSound(uri);
            return;
        }
        builder.setSound(Settings.System.DEFAULT_NOTIFICATION_URI);
    }

    private void setNotificationLedColor(Bundle bundle, NotificationCompat.Builder builder) {
        String string = bundle.getString(PushConstants.LED_COLOR);
        if (string != null) {
            String[] strArrSplit = string.replaceAll("\\[", "").replaceAll("\\]", "").split(",");
            int length = strArrSplit.length;
            int[] iArr = new int[length];
            for (int i = 0; i < strArrSplit.length; i++) {
                try {
                    iArr[i] = Integer.parseInt(strArrSplit[i].trim());
                } catch (NumberFormatException unused) {
                }
            }
            if (length == 4) {
                builder.setLights(Color.argb(iArr[0], iArr[1], iArr[2], iArr[3]), 500, 500);
            } else {
                Log.e(LOG_TAG, "ledColor parameter must be an array of length == 4 (ARGB)");
            }
        }
    }

    private void setNotificationPriority(Bundle bundle, NotificationCompat.Builder builder) {
        String string = bundle.getString(PushConstants.PRIORITY);
        if (string != null) {
            try {
                Integer numValueOf = Integer.valueOf(Integer.parseInt(string));
                if (numValueOf.intValue() >= -2 && numValueOf.intValue() <= 2) {
                    builder.setPriority(numValueOf.intValue());
                } else {
                    Log.e(LOG_TAG, "Priority parameter must be between -2 and 2");
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    private Bitmap getCircleBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        float width = bitmap.getWidth() / 2;
        float height = bitmap.getHeight() / 2;
        canvas.drawCircle(width, height, width < height ? width : height, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    private void setNotificationLargeIcon(Bundle bundle, String str, Resources resources, NotificationCompat.Builder builder) {
        String string = bundle.getString(PushConstants.IMAGE);
        String string2 = bundle.getString(PushConstants.IMAGE_TYPE, PushConstants.IMAGE_TYPE_SQUARE);
        if (string == null || "".equals(string)) {
            return;
        }
        if (string.startsWith("http://") || string.startsWith("https://")) {
            Bitmap bitmapFromURL = getBitmapFromURL(string);
            if (PushConstants.IMAGE_TYPE_SQUARE.equalsIgnoreCase(string2)) {
                builder.setLargeIcon(bitmapFromURL);
            } else {
                builder.setLargeIcon(getCircleBitmap(bitmapFromURL));
            }
            Log.d(LOG_TAG, "using remote large-icon from gcm");
            return;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(getAssets().open(string));
            if (PushConstants.IMAGE_TYPE_SQUARE.equalsIgnoreCase(string2)) {
                builder.setLargeIcon(bitmapDecodeStream);
            } else {
                builder.setLargeIcon(getCircleBitmap(bitmapDecodeStream));
            }
            Log.d(LOG_TAG, "using assets large-icon from gcm");
        } catch (IOException unused) {
            int imageId = getImageId(resources, string, str);
            if (imageId != 0) {
                builder.setLargeIcon(BitmapFactory.decodeResource(resources, imageId));
                Log.d(LOG_TAG, "using resources large-icon from gcm");
            } else {
                Log.d(LOG_TAG, "Not setting large icon");
            }
        }
    }

    private int getImageId(Resources resources, String str, String str2) {
        int identifier = resources.getIdentifier(str, PushConstants.DRAWABLE, str2);
        return identifier == 0 ? resources.getIdentifier(str, "mipmap", str2) : identifier;
    }

    private void setNotificationSmallIcon(Context context, Bundle bundle, String str, Resources resources, NotificationCompat.Builder builder, String str2) {
        int imageId;
        String string = bundle.getString(PushConstants.ICON);
        if (string != null && !"".equals(string)) {
            imageId = getImageId(resources, string, str);
            Log.d(LOG_TAG, "using icon from plugin options");
        } else if (str2 == null || "".equals(str2)) {
            imageId = 0;
        } else {
            imageId = getImageId(resources, str2, str);
            Log.d(LOG_TAG, "using icon from plugin options");
        }
        if (imageId == 0) {
            Log.d(LOG_TAG, "no icon resource found - using application icon");
            imageId = context.getApplicationInfo().icon;
        }
        builder.setSmallIcon(imageId);
    }

    private void setNotificationIconColor(String str, NotificationCompat.Builder builder, String str2) {
        int color;
        if (str != null && !"".equals(str)) {
            try {
                color = Color.parseColor(str);
            } catch (IllegalArgumentException unused) {
                Log.e(LOG_TAG, "couldn't parse color from android options");
            }
        } else if (str2 != null && !"".equals(str2)) {
            try {
                color = Color.parseColor(str2);
            } catch (IllegalArgumentException unused2) {
                Log.e(LOG_TAG, "couldn't parse color from android options");
            }
        } else {
            color = 0;
        }
        if (color != 0) {
            builder.setColor(color);
        }
    }

    public Bitmap getBitmapFromURL(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            return BitmapFactory.decodeStream(httpURLConnection.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getAppName(Context context) {
        return (String) context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
    }

    private int parseInt(String str, Bundle bundle) {
        try {
            return Integer.parseInt(bundle.getString(str));
        } catch (NumberFormatException e) {
            Log.e(LOG_TAG, "Number format exception - Error parsing " + str + ": " + e.getMessage());
            return 0;
        } catch (Exception e2) {
            Log.e(LOG_TAG, "Number format exception - Error parsing " + str + ": " + e2.getMessage());
            return 0;
        }
    }

    private Spanned fromHtml(String str) {
        if (str != null) {
            return Html.fromHtml(str);
        }
        return null;
    }

    private boolean isAvailableSender(String str) {
        return str.equals(getApplicationContext().getSharedPreferences(PushConstants.COM_ADOBE_PHONEGAP_PUSH, 0).getString(PushConstants.SENDER_ID, "")) || str.startsWith("/topics/");
    }
}
