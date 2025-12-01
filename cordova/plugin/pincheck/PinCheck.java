package cordova.plugin.pincheck;

import android.app.KeyguardManager;
import android.content.Context;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class PinCheck extends CordovaPlugin {
    private static final boolean isDeviceSecureSupported = true;

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (!str.equals("isPinSetup")) {
            return false;
        }
        pinCheck(callbackContext);
        return true;
    }

    private void pinCheck(CallbackContext callbackContext) {
        if (isDeviceSecure(this.f221cordova.getActivity().getApplicationContext())) {
            callbackContext.success("PIN_SETUP");
        } else {
            callbackContext.error("NO_PIN_SETUP");
        }
    }

    private boolean isDeviceSecure(Context context) {
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (isDeviceSecureSupported) {
            return keyguardManager.isDeviceSecure();
        }
        return keyguardManager.isKeyguardSecure();
    }
}
