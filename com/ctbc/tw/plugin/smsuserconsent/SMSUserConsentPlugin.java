package com.ctbc.tw.plugin.smsuserconsent;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class SMSUserConsentPlugin extends CordovaPlugin {
    private static final int SMS_CONSENT_REQUEST = 87878818;
    private CallbackContext callbackContext = null;
    private final BroadcastReceiver smsVerificationReceiver = new BroadcastReceiver() { // from class: com.ctbc.tw.plugin.smsuserconsent.SMSUserConsentPlugin.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            LOG.d("SUCR", "SMS_RETRIEVED_ACTION in on receive for action:" + intent.getAction());
            if (SmsRetriever.SMS_RETRIEVED_ACTION.equals(intent.getAction())) {
                LOG.d("SUCR", "SMS_RETRIEVED_ACTION in receiver");
                Bundle extras = intent.getExtras();
                int statusCode = ((Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).getStatusCode();
                if (statusCode != 0) {
                    if (statusCode != 15) {
                        return;
                    }
                    LOG.e("SUCR", "timeout when waiting sms");
                    if (SMSUserConsentPlugin.this.callbackContext == null) {
                        return;
                    }
                    SMSUserConsentPlugin.this.callbackContext.error(15);
                    return;
                }
                try {
                    SMSUserConsentPlugin.this.f221cordova.getActivity().startActivityForResult((Intent) extras.getParcelable(SmsRetriever.EXTRA_CONSENT_INTENT), SMSUserConsentPlugin.SMS_CONSENT_REQUEST);
                } catch (ActivityNotFoundException e) {
                    LOG.e("SUCR", "exeception for activityNotFound", e);
                    if (SMSUserConsentPlugin.this.callbackContext != null) {
                        SMSUserConsentPlugin.this.callbackContext.error("failed to startUserConsentAcrtivity: " + e.getMessage());
                    }
                }
            }
        }
    };

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (!str.equals("startUserConsent")) {
            return false;
        }
        startUserConsent(jSONArray.isNull(0) ? null : jSONArray.getString(0), callbackContext);
        return true;
    }

    private void startUserConsent(String str, CallbackContext callbackContext) {
        this.callbackContext = callbackContext;
        this.f221cordova.setActivityResultCallback(this);
        SmsRetriever.getClient(this.f221cordova.getContext()).startSmsUserConsent(str);
        LOG.d("SUCR", "start UserConsent for " + str);
    }

    @Override // org.apache.cordova.CordovaPlugin
    protected void pluginInitialize() {
        super.pluginInitialize();
        this.f221cordova.getActivity().registerReceiver(this.smsVerificationReceiver, new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION), "com.google.android.gms.auth.api.phone.permission.SEND", null, 3);
        LOG.d("SUCR", "receiver regisitered");
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        LOG.d("SUCR", "requestCode: " + i + ", resultCode:" + i2);
        if (i == SMS_CONSENT_REQUEST) {
            if (i2 == -1) {
                String stringExtra = intent.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE);
                CallbackContext callbackContext = this.callbackContext;
                if (callbackContext != null) {
                    callbackContext.success(stringExtra);
                    return;
                }
                return;
            }
            CallbackContext callbackContext2 = this.callbackContext;
            if (callbackContext2 != null) {
                callbackContext2.error(i2);
            }
        }
    }
}
