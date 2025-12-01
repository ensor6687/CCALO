package org.devgeeks.privacyscreen;

import android.app.Activity;
import android.util.Log;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class PrivacyScreenPlugin extends CordovaPlugin {
    final String TAG = "PrivacyScreenPlugin";
    Activity activity;

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
        this.activity = this.f221cordova.getActivity();
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, final CallbackContext callbackContext) throws JSONException {
        if ("getSecureFlag".equals(str)) {
            this.activity.runOnUiThread(new Runnable() { // from class: org.devgeeks.privacyscreen.PrivacyScreenPlugin.1
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("result", (PrivacyScreenPlugin.this.activity.getWindow().getAttributes().flags & 8192) == 8192);
                        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, jSONObject));
                    } catch (Exception e) {
                        Log.e("PrivacyScreenPlugin", "getSecureFlag failed :", e);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if ("setSecureFlag".equals(str)) {
            this.activity.runOnUiThread(new Runnable() { // from class: org.devgeeks.privacyscreen.PrivacyScreenPlugin.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PrivacyScreenPlugin.this.activity.getWindow().setFlags(8192, 8192);
                        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK));
                    } catch (Exception e) {
                        Log.e("PrivacyScreenPlugin", "setSecureFlag failed :", e);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if ("clearSecureFlag".equals(str)) {
            this.activity.runOnUiThread(new Runnable() { // from class: org.devgeeks.privacyscreen.PrivacyScreenPlugin.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PrivacyScreenPlugin.this.activity.getWindow().clearFlags(8192);
                        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK));
                    } catch (Exception e) {
                        Log.e("PrivacyScreenPlugin", "clearSecureFlag failed :", e);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
        }
        return true;
    }
}
