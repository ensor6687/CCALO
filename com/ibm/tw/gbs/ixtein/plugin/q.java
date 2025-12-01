package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.app.ActivityManager;
import android.util.Log;
import com.adobe.phonegap.push.PushConstants;
import com.ibm.tw.gbs.ixtein.MainPlugin;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Security;
import java.util.HashMap;
import java.util.List;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class q extends AbstractC0096c {
    public static final String f = "Logger:".concat(q.class.getName());

    @Override // com.ibm.tw.gbs.ixtein.plugin.AbstractC0096c
    public final void a(JSONArray jSONArray, CallbackContext callbackContext) throws Exception {
        try {
            String string = jSONArray.get(0).toString();
            String str = f;
            Log.d(str, "##$## execute main task method = " + string);
            if ("getConfig".equals(string)) {
                Log.d(str, "##$## execute main task GET_CONFIG");
                String str2 = (String) this.d.get(jSONArray.get(1).toString());
                if ("".equals(str2)) {
                    throw new Exception("parameter is null");
                }
                callbackContext.success(str2);
                return;
            }
            if ("getServerConfig".equals(string)) {
                Log.d(str, "##$## execute main task GET_SERVER_CONFIG");
                a(callbackContext);
                return;
            }
            if ("moveToForeground".equals(string)) {
                Log.d(str, "##$## execute main task MOVE_TO_FOREGROUND");
                b(callbackContext);
                return;
            }
            if ("showToast".equals(string)) {
                String string2 = jSONArray.getJSONObject(1).getString(PushConstants.MESSAGE);
                Log.d(str, "##$## execute main task SHOW_TOAST");
                Activity activity = (Activity) this.f21a.getContext();
                activity.runOnUiThread(new p(activity, string2));
                callbackContext.success("true");
                return;
            }
            if ("start".equals(string)) {
                Log.d(str, "###CALLBACK" + callbackContext.getCallbackId());
                PluginResult pluginResult = new PluginResult(PluginResult.Status.NO_RESULT);
                pluginResult.setKeepCallback(true);
                callbackContext.sendPluginResult(pluginResult);
                return;
            }
            if ("stop".equals(string)) {
                MainPlugin.clearScreenshotContext();
                callbackContext.success();
            }
        } catch (Exception e) {
            Log.e(f, e.getMessage());
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, e.getMessage()));
        }
    }

    public final void b(CallbackContext callbackContext) throws SecurityException {
        Log.d("LOG", "call moveToForeground");
        ActivityManager activityManager = (ActivityManager) ((Activity) this.f21a.getContext()).getSystemService("activity");
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(Integer.MAX_VALUE);
        for (int i = 0; i < runningTasks.size(); i++) {
            Log.d("LOG", "Task name = " + runningTasks.get(i).baseActivity.toShortString());
            if (runningTasks.get(i).baseActivity.toShortString().indexOf("rakuten") > -1) {
                activityManager.moveTaskToFront(runningTasks.get(i).id, 1);
            }
        }
        callbackContext.success();
    }

    public final void a(CallbackContext callbackContext) throws JSONException, NoSuchAlgorithmException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("serverUrl", this.d.get("serverUrl"));
        jSONObject.put("androidVersion", this.d.get("androidVersion"));
        jSONObject.put("directUpdateUrl", this.d.get("directUpdateUrl"));
        String str = f;
        Log.d(str, "##$## serverUrl = " + ((String) this.d.get("serverUrl")));
        Log.d(str, "##$## androidVersion = " + ((String) this.d.get("androidVersion")));
        HashMap map = new HashMap();
        Security.addProvider(new BouncyCastleProvider());
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(1024, new k());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        map.put("privateKey", t.a(keyPairGenerateKeyPair.getPrivate().getEncoded()));
        map.put("publicKey", t.a(publicKey.getEncoded()));
        String str2 = (String) map.get("publicKey");
        String str3 = (String) map.get("privateKey");
        jSONObject.put("pubk", str2);
        a("ixtein.public.key", str2);
        a("ixtein.private.key", str3);
        callbackContext.success(jSONObject);
    }
}
