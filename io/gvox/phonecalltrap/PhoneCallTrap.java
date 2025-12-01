package io.gvox.phonecalltrap;

import android.content.IntentFilter;
import android.telephony.TelephonyManager;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class PhoneCallTrap extends CordovaPlugin {
    private PhoneCallStateReceiver receiver;

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        unregisterReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        this.receiver = new PhoneCallStateReceiver();
        this.f221cordova.getContext().registerReceiver(this.receiver, intentFilter);
        this.receiver.setCallbackContext(callbackContext);
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, PhoneCallUtil.getStateMsg(((TelephonyManager) this.f221cordova.getContext().getSystemService("phone")).getCallState()));
        pluginResult.setKeepCallback(true);
        callbackContext.sendPluginResult(pluginResult);
        return true;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        unregisterReceiver();
        super.onDestroy();
    }

    private void unregisterReceiver() {
        PhoneCallStateReceiver phoneCallStateReceiver = this.receiver;
        if (phoneCallStateReceiver != null) {
            phoneCallStateReceiver.onDestroy(this.f221cordova.getContext());
            this.f221cordova.getActivity().unregisterReceiver(this.receiver);
            this.receiver = null;
        }
    }
}
