package io.gvox.phonecalltrap;

import android.telephony.TelephonyCallback;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;

/* compiled from: PhoneCallStateReceiver.java */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class PhoneCallStateListener extends TelephonyCallback implements TelephonyCallback.CallStateListener {
    private CallbackContext callbackContext;

    PhoneCallStateListener() {
    }

    public void setCallbackContext(CallbackContext callbackContext) {
        this.callbackContext = callbackContext;
    }

    @Override // android.telephony.TelephonyCallback.CallStateListener
    public void onCallStateChanged(int i) {
        if (this.callbackContext == null) {
            return;
        }
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, PhoneCallUtil.getStateMsg(i));
        pluginResult.setKeepCallback(true);
        this.callbackContext.sendPluginResult(pluginResult);
    }
}
