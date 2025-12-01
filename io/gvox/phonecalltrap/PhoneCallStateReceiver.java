package io.gvox.phonecalltrap;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.telephony.TelephonyManager;
import org.apache.cordova.CallbackContext;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class PhoneCallStateReceiver extends BroadcastReceiver {
    private CallStateListener callStateListener;
    private CallbackContext callbackContext;
    private PhoneCallStateListener phoneCallStateListener;

    public void setCallbackContext(CallbackContext callbackContext) {
        this.callbackContext = callbackContext;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (Build.VERSION.SDK_INT >= 31) {
            if (this.phoneCallStateListener == null) {
                PhoneCallStateListener phoneCallStateListener = new PhoneCallStateListener();
                this.phoneCallStateListener = phoneCallStateListener;
                phoneCallStateListener.setCallbackContext(this.callbackContext);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), this.phoneCallStateListener);
                return;
            }
            return;
        }
        if (this.callStateListener == null) {
            CallStateListener callStateListener = new CallStateListener();
            this.callStateListener = callStateListener;
            callStateListener.setCallbackContext(this.callbackContext);
            telephonyManager.listen(this.callStateListener, 32);
        }
    }

    public void onDestroy(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (Build.VERSION.SDK_INT >= 31) {
            PhoneCallStateListener phoneCallStateListener = this.phoneCallStateListener;
            if (phoneCallStateListener != null) {
                telephonyManager.unregisterTelephonyCallback(phoneCallStateListener);
                this.phoneCallStateListener = null;
                return;
            }
            return;
        }
        CallStateListener callStateListener = this.callStateListener;
        if (callStateListener != null) {
            telephonyManager.listen(callStateListener, 0);
            this.callStateListener = null;
        }
    }
}
