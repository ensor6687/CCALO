package com.ctbc.tw.plugin.vibration;

import android.content.Context;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import com.adobe.phonegap.push.PushConstants;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class VibrationPlugin extends CordovaPlugin {
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) {
        if (!str.equals(PushConstants.VIBRATE)) {
            return false;
        }
        try {
            vibrate(jSONArray.isNull(0) ? 1000 : jSONArray.getInt(0));
            callbackContext.success();
            return true;
        } catch (JSONException unused) {
            callbackContext.error("Error parsing duration");
            return true;
        }
    }

    private void vibrate(int i) {
        Vibrator defaultVibrator;
        Context applicationContext = this.f221cordova.getActivity().getApplicationContext();
        if (Build.VERSION.SDK_INT >= 31) {
            defaultVibrator = ((VibratorManager) applicationContext.getSystemService("vibrator_manager")).getDefaultVibrator();
        } else {
            defaultVibrator = (Vibrator) applicationContext.getSystemService("vibrator");
        }
        if (defaultVibrator.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= 33) {
                defaultVibrator.vibrate(VibrationEffect.createOneShot(i, -1), VibrationAttributes.createForUsage(49));
            } else {
                defaultVibrator.vibrate(i);
            }
        }
    }
}
