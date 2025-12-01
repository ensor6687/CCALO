package org.scriptotek.appinfo;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class AppInfo extends CordovaPlugin {
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException, PackageManager.NameNotFoundException {
        if (str.equals("getAppInfo")) {
            getAppInfo(callbackContext);
            return true;
        }
        if (str.equals("getVersion")) {
            getVersion(callbackContext);
            return true;
        }
        if (!str.equals("getIdentifier")) {
            return false;
        }
        getIdentifier(callbackContext);
        return true;
    }

    private void getAppInfo(CallbackContext callbackContext) throws JSONException, PackageManager.NameNotFoundException {
        Object obj;
        String packageName = this.f221cordova.getActivity().getPackageName();
        Object string = "";
        try {
            PackageInfo packageInfo = this.f221cordova.getActivity().getPackageManager().getPackageInfo(packageName, 0);
            obj = packageInfo.versionName;
            try {
                string = Integer.toString(packageInfo.versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            obj = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("identifier", packageName);
            jSONObject.put("version", obj);
            jSONObject.put("build", string);
            jSONObject.put("sdkVersion", Build.VERSION.SDK_INT);
        } catch (JSONException e) {
            callbackContext.error(e.getMessage());
        }
        callbackContext.success(jSONObject);
    }

    private void getVersion(CallbackContext callbackContext) {
        String str;
        try {
            str = this.f221cordova.getActivity().getPackageManager().getPackageInfo(this.f221cordova.getActivity().getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "";
        }
        callbackContext.success(str);
    }

    private void getIdentifier(CallbackContext callbackContext) {
        callbackContext.success(this.f221cordova.getActivity().getPackageName());
    }
}
