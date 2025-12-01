package com.ctbc.tw.plugin.gtm;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class GTMPlugin extends CordovaPlugin {
    private FirebaseAnalytics mFirebaseAnalytics;

    private boolean initFirebase(JSONArray jSONArray, CallbackContext callbackContext) {
        if (this.mFirebaseAnalytics == null) {
            this.mFirebaseAnalytics = FirebaseAnalytics.getInstance(this.f221cordova.getContext());
        }
        callbackContext.success("OK");
        return true;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if ("sendEvent".equals(str)) {
            return sendEvent(jSONArray, callbackContext);
        }
        if ("initFirebase".equals(str)) {
            return initFirebase(jSONArray, callbackContext);
        }
        if ("setUserProperty".equals(str)) {
            return setUserProperty(jSONArray, callbackContext);
        }
        if ("setDefaultEventParameters".equals(str)) {
            return setDefaultEventParameters(jSONArray, callbackContext);
        }
        return false;
    }

    private boolean setUserProperty(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (jSONArray.length() != 1) {
            callbackContext.error("args length must be 1");
        }
        try {
            JSONObject jSONObject = jSONArray.getJSONObject(0);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.mFirebaseAnalytics.setUserProperty(next, jSONObject.isNull(next) ? null : jSONObject.getString(next));
            }
            callbackContext.success("OK");
            return true;
        } catch (Exception e) {
            LOG.e("GTM", "error getting args", e);
            callbackContext.error("error getting args: " + e.getMessage());
            return false;
        }
    }

    private boolean setDefaultEventParameters(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (jSONArray.length() != 1) {
            callbackContext.error("args length must be 1");
        }
        try {
            JSONObject jSONObject = jSONArray.getJSONObject(0);
            Bundle bundle = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObject.isNull(next) ? null : jSONObject.getString(next));
            }
            this.mFirebaseAnalytics.setDefaultEventParameters(bundle);
            callbackContext.success("OK");
            return true;
        } catch (Exception e) {
            LOG.e("GTM", "error getting args", e);
            callbackContext.error("error getting args: " + e.getMessage());
            return false;
        }
    }

    private boolean sendEvent(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (jSONArray.length() != 2) {
            callbackContext.error("args length must be 2");
        }
        try {
            String string = jSONArray.getString(0);
            JSONObject jSONObject = jSONArray.getJSONObject(1);
            Bundle bundle = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObject.getString(next));
            }
            this.mFirebaseAnalytics.logEvent(string, bundle);
            callbackContext.success("OK");
            return true;
        } catch (Exception e) {
            LOG.e("GTM", "error getting args", e);
            callbackContext.error("error getting args: " + e.getMessage());
            return false;
        }
    }
}
