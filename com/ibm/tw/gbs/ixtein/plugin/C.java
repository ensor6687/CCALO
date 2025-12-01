package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.ibm.tw.gbs.ixtein.MainPlugin;
import java.io.File;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Security;
import java.util.HashMap;
import kotlinx.coroutines.DebugKt;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSAEngine;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.util.PrivateKeyFactory;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class C extends AbstractC0096c {
    public static final String f = "Logger:".concat(C.class.getName());

    public static void c(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            String string = jSONObject.getString("publicKey");
            String string2 = jSONObject.getString("data");
            String str = f;
            Log.d(str, "##$## publicKey = " + string);
            Log.d(str, "##$## data = " + string2);
            jSONObject2.put("encryData", t.a(string2, string));
            callbackContext.success();
        } catch (Exception e) {
            jSONObject2.put(NotificationCompat.CATEGORY_STATUS, false);
            jSONObject2.put("statusDesc", e.getMessage());
            callbackContext.error(jSONObject2);
        }
    }

    public final void a(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            SharedPreferences sharedPreferencesA = a();
            sharedPreferencesA.getString("clientPublicKey", "0");
            String string = sharedPreferencesA.getString("clientPrivateKey", "0");
            String string2 = jSONObject.getString("token");
            String string3 = jSONObject.getString("data");
            String string4 = jSONObject.getString("serverPublicKey");
            jSONObject.getString("authType");
            Security.addProvider(new BouncyCastleProvider());
            AsymmetricKeyParameter asymmetricKeyParameterCreateKey = PrivateKeyFactory.createKey(t.a(string));
            PKCS1Encoding pKCS1Encoding = new PKCS1Encoding(new RSAEngine());
            pKCS1Encoding.init(false, asymmetricKeyParameterCreateKey);
            byte[] bArrA = t.a(string2);
            new String(pKCS1Encoding.processBlock(bArrA, 0, bArrA.length));
            jSONObject2.put("token", t.a(string3, string4));
            jSONObject2.put(NotificationCompat.CATEGORY_STATUS, true);
            callbackContext.success(jSONObject2);
        } catch (Exception e) {
            jSONObject2.put(NotificationCompat.CATEGORY_STATUS, false);
            jSONObject2.put("statusDesc", e.getMessage());
        }
    }

    public final void b(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            String string = jSONObject.getString("encryData");
            Log.d(f, "##$## encryData = " + string);
            String string2 = a().getString("ixtein.private.key", "");
            Security.addProvider(new BouncyCastleProvider());
            AsymmetricKeyParameter asymmetricKeyParameterCreateKey = PrivateKeyFactory.createKey(t.a(string2));
            PKCS1Encoding pKCS1Encoding = new PKCS1Encoding(new RSAEngine());
            pKCS1Encoding.init(false, asymmetricKeyParameterCreateKey);
            byte[] bArrA = t.a(string);
            jSONObject2.put("decryptData", new String(pKCS1Encoding.processBlock(bArrA, 0, bArrA.length)));
            callbackContext.success();
        } catch (Exception e) {
            jSONObject2.put(NotificationCompat.CATEGORY_STATUS, false);
            jSONObject2.put("statusDesc", e.getMessage());
            callbackContext.error(jSONObject2);
        }
    }

    public final void d(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            String string = a().getString(jSONObject.getString("key"), "");
            Log.d(f, "##$## value = " + string);
            jSONObject2.put("value", string);
            callbackContext.success(jSONObject2);
        } catch (Exception e) {
            jSONObject2.put(NotificationCompat.CATEGORY_STATUS, false);
            jSONObject2.put("statusDesc", e.getMessage());
            callbackContext.error(jSONObject2);
        }
    }

    public final void e(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException, NoSuchAlgorithmException {
        HashMap map = new HashMap();
        Security.addProvider(new BouncyCastleProvider());
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(1024, new k());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        map.put("privateKey", t.a(keyPairGenerateKeyPair.getPrivate().getEncoded()));
        map.put("publicKey", t.a(publicKey.getEncoded()));
        String str = (String) map.get("publicKey");
        String str2 = (String) map.get("privateKey");
        String str3 = f;
        Log.d(str3, "##$## publicKey = " + str);
        Log.d(str3, "##$## privateKey = " + str2);
        String string = jSONObject.getString("data");
        String string2 = jSONObject.getString("serverPublicKey");
        String string3 = jSONObject.getString("authType");
        Log.d(str3, "##$## data = " + string);
        Log.d(str3, "##$## serverPublicKey = " + string2);
        Log.d(str3, "##$## authType = " + string3);
        String strA = t.a(string, string2);
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putString("clientPublicKey", str);
        editorEdit.putString("clientPrivateKey", str2);
        editorEdit.putString("serverPublicKey", string2);
        editorEdit.commit();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("token", strA);
        jSONObject2.put("clientPublicKey", str);
        Log.d(str3, "##$## token = " + strA);
        Log.d(str3, "##$## clientPublicKey = " + str);
        callbackContext.success(jSONObject2);
    }

    public final void f(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            String string = jSONObject.getString("key");
            String string2 = jSONObject.getString("value");
            String str = f;
            Log.d(str, "##$## key = " + string);
            Log.d(str, "##$## value = " + string2);
            if (MainPlugin.PROTECTED_SCREENSHOT.equalsIgnoreCase(string)) {
                if (DebugKt.DEBUG_PROPERTY_VALUE_ON.equalsIgnoreCase(string2)) {
                    Activity activity = (Activity) this.f21a.getContext();
                    activity.runOnUiThread(new A(activity));
                } else if (DebugKt.DEBUG_PROPERTY_VALUE_OFF.equalsIgnoreCase(string2)) {
                    Activity activity2 = (Activity) this.f21a.getContext();
                    activity2.runOnUiThread(new B(activity2));
                }
            }
            a(string, string2);
            callbackContext.success();
        } catch (Exception e) {
            jSONObject2.put(NotificationCompat.CATEGORY_STATUS, false);
            jSONObject2.put("statusDesc", e.getMessage());
            callbackContext.error(jSONObject2);
        }
    }

    @Override // com.ibm.tw.gbs.ixtein.plugin.AbstractC0096c
    public final void a(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        String string;
        try {
            string = jSONArray.get(0).toString();
        } catch (Exception e) {
            Log.e(f, e.getMessage());
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, e.getMessage()));
        }
        if ("registerDevice".equals(string)) {
            e(callbackContext, jSONArray.getJSONObject(1));
            return;
        }
        if ("authDevice".equals(string)) {
            a(callbackContext, jSONArray.getJSONObject(1));
            return;
        }
        if ("isRegister".equals(string)) {
            jSONArray.getJSONObject(1);
            try {
                String string2 = a().getString("clientPrivateKey", "empty");
                if (string2 == null || "empty".equals(string2)) {
                    callbackContext.success("false");
                    return;
                }
            } catch (Exception e2) {
                callbackContext.error(e2.getMessage());
            }
            callbackContext.success("true");
            return;
        }
        if ("isCracked".equals(string)) {
            a(callbackContext);
            return;
        }
        if ("isUsbDebug".equals(string)) {
            jSONArray.getJSONObject(1);
            try {
                callbackContext.success(Settings.Secure.getInt(((Activity) this.f21a.getContext()).getContentResolver(), "adb_enabled", 0) != 1 ? "false" : "true");
                return;
            } catch (Exception unused) {
                callbackContext.success("false");
                return;
            }
        }
        if ("setAppStorage".equals(string)) {
            f(callbackContext, jSONArray.getJSONObject(1));
            return;
        }
        if ("getAppStorage".equals(string)) {
            d(callbackContext, jSONArray.getJSONObject(1));
            return;
        } else if ("encryptionByPublicKey".equals(string)) {
            c(callbackContext, jSONArray.getJSONObject(1));
            return;
        } else {
            if ("decryptionByPrivateKey".equals(string)) {
                b(callbackContext, jSONArray.getJSONObject(1));
                return;
            }
            return;
        }
        Log.e(f, e.getMessage());
        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, e.getMessage()));
    }

    public static void a(CallbackContext callbackContext) {
        try {
            String[] strArr = {"/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/system/app/Superuser.apk"};
            for (int i = 0; i < 9; i++) {
                if (new File(strArr[i]).exists()) {
                    callbackContext.success("true");
                    return;
                }
            }
            callbackContext.success("false");
        } catch (Exception e) {
            callbackContext.error(e.getMessage());
        }
        callbackContext.success("false");
    }
}
