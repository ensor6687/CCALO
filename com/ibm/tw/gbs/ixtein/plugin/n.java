package com.ibm.tw.gbs.ixtein.plugin;

import com.ibm.tw.gbs.ixtein.IXActionReceiver;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class n implements IXActionReceiver {
    public static final String b = "Logger:".concat(n.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final CallbackContext f26a;

    public n(CallbackContext callbackContext) {
        this.f26a = callbackContext;
    }

    @Override // com.ibm.tw.gbs.ixtein.IXActionReceiver
    public final void onActionReceived(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("action", str);
            jSONObject2.put("data", jSONObject);
        } catch (JSONException unused) {
            LOG.d(b, "onActionReceived :: failed to generate JSON response");
        }
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject2);
        pluginResult.setKeepCallback(true);
        this.f26a.sendPluginResult(pluginResult);
        LOG.d(b, "onActionReceived :: sent to JS");
    }
}
