package com.phonegap.plugins.nativesettings;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.adobe.phonegap.push.PushConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class NativeSettings extends CordovaPlugin {
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        Intent intent;
        Context applicationContext = this.f221cordova.getActivity().getApplicationContext();
        PluginResult.Status status = PluginResult.Status.OK;
        Uri uri = Uri.parse("package:" + this.f221cordova.getActivity().getPackageName());
        String string = jSONArray.getString(0);
        if (string.equals("accessibility")) {
            intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        } else if (string.equals("account")) {
            intent = new Intent("android.settings.ADD_ACCOUNT_SETTINGS");
        } else if (string.equals("airplane_mode")) {
            intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
        } else if (string.equals("apn")) {
            intent = new Intent("android.settings.APN_SETTINGS");
        } else if (string.equals("application_details")) {
            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri);
        } else if (string.equals("application_development")) {
            intent = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS");
        } else if (string.equals("application")) {
            intent = new Intent("android.settings.APPLICATION_SETTINGS");
        } else if (string.equals("battery_optimization")) {
            intent = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        } else if (string.equals("bluetooth")) {
            intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
        } else if (string.equals("captioning")) {
            intent = new Intent("android.settings.CAPTIONING_SETTINGS");
        } else if (string.equals("cast")) {
            intent = new Intent("android.settings.CAST_SETTINGS");
        } else if (string.equals("data_roaming")) {
            intent = new Intent("android.settings.DATA_ROAMING_SETTINGS");
        } else if (string.equals("date")) {
            intent = new Intent("android.settings.DATE_SETTINGS");
        } else if (string.equals("about")) {
            intent = new Intent("android.settings.DEVICE_INFO_SETTINGS");
        } else if (string.equals(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)) {
            intent = new Intent("android.settings.DISPLAY_SETTINGS");
        } else if (string.equals("dream")) {
            intent = new Intent("android.settings.DREAM_SETTINGS");
        } else if (string.equals("home")) {
            intent = new Intent("android.settings.HOME_SETTINGS");
        } else if (string.equals("keyboard")) {
            intent = new Intent("android.settings.INPUT_METHOD_SETTINGS");
        } else if (string.equals("keyboard_subtype")) {
            intent = new Intent("android.settings.INPUT_METHOD_SUBTYPE_SETTINGS");
        } else if (string.equals("storage")) {
            intent = new Intent("android.settings.INTERNAL_STORAGE_SETTINGS");
        } else if (string.equals("locale")) {
            intent = new Intent("android.settings.LOCALE_SETTINGS");
        } else if (string.equals(FirebaseAnalytics.Param.LOCATION)) {
            intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        } else if (string.equals("manage_all_applications")) {
            intent = new Intent("android.settings.MANAGE_ALL_APPLICATIONS_SETTINGS");
        } else if (string.equals("manage_applications")) {
            intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
        } else if (string.equals("memory_card")) {
            intent = new Intent("android.settings.MEMORY_CARD_SETTINGS");
        } else if (string.equals("network")) {
            intent = new Intent("android.settings.NETWORK_OPERATOR_SETTINGS");
        } else if (string.equals("nfcsharing")) {
            intent = new Intent("android.settings.NFCSHARING_SETTINGS");
        } else if (string.equals("nfc_payment")) {
            intent = new Intent("android.settings.NFC_PAYMENT_SETTINGS");
        } else if (string.equals("nfc_settings")) {
            intent = new Intent("android.settings.NFC_SETTINGS");
        } else if (string.equals("notification_id")) {
            intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", applicationContext.getPackageName());
        } else if (string.equals("print")) {
            intent = new Intent("android.settings.ACTION_PRINT_SETTINGS");
        } else if (string.equals("privacy")) {
            intent = new Intent("android.settings.PRIVACY_SETTINGS");
        } else if (string.equals("quick_launch")) {
            intent = new Intent("android.settings.QUICK_LAUNCH_SETTINGS");
        } else if (string.equals(FirebaseAnalytics.Event.SEARCH)) {
            intent = new Intent("android.search.action.SEARCH_SETTINGS");
        } else if (string.equals("security")) {
            intent = new Intent("android.settings.SECURITY_SETTINGS");
        } else if (string.equals("settings")) {
            intent = new Intent("android.settings.SETTINGS");
        } else if (string.equals("show_regulatory_info")) {
            intent = new Intent("android.settings.SHOW_REGULATORY_INFO");
        } else if (string.equals(PushConstants.SOUND)) {
            intent = new Intent("android.settings.SOUND_SETTINGS");
        } else if (string.equals("store")) {
            intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + this.f221cordova.getActivity().getPackageName()));
        } else if (string.equals("sync")) {
            intent = new Intent("android.settings.SYNC_SETTINGS");
        } else if (string.equals("usage")) {
            intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        } else if (string.equals("user_dictionary")) {
            intent = new Intent("android.settings.USER_DICTIONARY_SETTINGS");
        } else if (string.equals("voice_input")) {
            intent = new Intent("android.settings.VOICE_INPUT_SETTINGS");
        } else if (string.equals("wifi_ip")) {
            intent = new Intent("android.settings.WIFI_IP_SETTINGS");
        } else if (string.equals("wifi")) {
            intent = new Intent("android.settings.WIFI_SETTINGS");
        } else if (string.equals("wireless")) {
            intent = new Intent("android.settings.WIRELESS_SETTINGS");
        } else {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.INVALID_ACTION, ""));
            return false;
        }
        if (jSONArray.length() > 1 && jSONArray.getBoolean(1)) {
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        }
        this.f221cordova.getActivity().startActivity(intent);
        callbackContext.sendPluginResult(new PluginResult(status, ""));
        return true;
    }
}
