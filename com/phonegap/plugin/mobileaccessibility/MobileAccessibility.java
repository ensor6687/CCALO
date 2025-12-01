package com.phonegap.plugin.mobileaccessibility;

import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class MobileAccessibility extends CordovaPlugin {
    private AbstractMobileAccessibilityHelper mMobileAccessibilityHelper;
    private CallbackContext mCallbackContext = null;
    private boolean mIsScreenReaderRunning = false;
    private boolean mClosedCaptioningEnabled = false;
    private boolean mTouchExplorationEnabled = false;
    private boolean mCachedIsScreenReaderRunning = false;
    private float mFontScale = 1.0f;

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
        KitKatMobileAccessibilityHelper kitKatMobileAccessibilityHelper = new KitKatMobileAccessibilityHelper();
        this.mMobileAccessibilityHelper = kitKatMobileAccessibilityHelper;
        kitKatMobileAccessibilityHelper.initialize(this);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        try {
        } catch (JSONException e) {
            e.printStackTrace();
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.JSON_EXCEPTION));
        }
        if (str.equals("isScreenReaderRunning")) {
            isScreenReaderRunning(callbackContext);
            return true;
        }
        if (str.equals("isClosedCaptioningEnabled")) {
            isClosedCaptioningEnabled(callbackContext);
            return true;
        }
        if (str.equals("isTouchExplorationEnabled")) {
            isTouchExplorationEnabled(callbackContext);
            return true;
        }
        if (str.equals("postNotification")) {
            if (jSONArray.length() > 1) {
                String string = jSONArray.getString(1);
                if (!string.isEmpty()) {
                    announceForAccessibility(string, callbackContext);
                }
            }
            return true;
        }
        if (str.equals("getTextZoom")) {
            getTextZoom(callbackContext);
            return true;
        }
        if (str.equals("setTextZoom")) {
            if (jSONArray.length() > 0) {
                double d = jSONArray.getDouble(0);
                if (d > 0.0d) {
                    setTextZoom(d, callbackContext);
                }
            }
            return true;
        }
        if (str.equals("updateTextZoom")) {
            updateTextZoom(callbackContext);
            return true;
        }
        if (str.equals("start")) {
            start(callbackContext);
            return true;
        }
        if (str.equals("stop")) {
            stop();
            return true;
        }
        return false;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onPause(boolean z) {
        this.mCachedIsScreenReaderRunning = this.mIsScreenReaderRunning;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onResume(boolean z) {
        boolean z2 = this.mIsScreenReaderRunning;
        if (!z2 || this.mCachedIsScreenReaderRunning) {
            return;
        }
        this.mCachedIsScreenReaderRunning = z2;
        stop();
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.1
            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                try {
                    try {
                        ((WebView) MobileAccessibility.this.webView).reload();
                    } catch (NoSuchMethodException e) {
                        e.printStackTrace();
                    } catch (InvocationTargetException e2) {
                        e2.printStackTrace();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } catch (ClassCastException unused) {
                    MobileAccessibility.this.webView.getClass().getMethod("getView", new Class[0]).invoke(MobileAccessibility.this.webView, new Object[0]).getClass().getMethod("reload", new Class[0]).invoke(MobileAccessibility.this.webView, new Object[0]);
                }
            }
        });
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        stop();
    }

    private void isScreenReaderRunning(final CallbackContext callbackContext) {
        this.mIsScreenReaderRunning = this.mMobileAccessibilityHelper.isScreenReaderRunning();
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.2
            @Override // java.lang.Runnable
            public void run() {
                callbackContext.success(MobileAccessibility.this.mIsScreenReaderRunning ? 1 : 0);
            }
        });
    }

    protected boolean isScreenReaderRunning() {
        boolean zIsScreenReaderRunning = this.mMobileAccessibilityHelper.isScreenReaderRunning();
        this.mIsScreenReaderRunning = zIsScreenReaderRunning;
        return zIsScreenReaderRunning;
    }

    private void isClosedCaptioningEnabled(final CallbackContext callbackContext) {
        this.mClosedCaptioningEnabled = this.mMobileAccessibilityHelper.isClosedCaptioningEnabled();
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.3
            @Override // java.lang.Runnable
            public void run() {
                callbackContext.success(MobileAccessibility.this.mClosedCaptioningEnabled ? 1 : 0);
            }
        });
    }

    protected boolean isClosedCaptioningEnabled() {
        boolean zIsClosedCaptioningEnabled = this.mMobileAccessibilityHelper.isClosedCaptioningEnabled();
        this.mClosedCaptioningEnabled = zIsClosedCaptioningEnabled;
        return zIsClosedCaptioningEnabled;
    }

    private void isTouchExplorationEnabled(final CallbackContext callbackContext) {
        this.mTouchExplorationEnabled = this.mMobileAccessibilityHelper.isTouchExplorationEnabled();
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.4
            @Override // java.lang.Runnable
            public void run() {
                callbackContext.success(MobileAccessibility.this.mTouchExplorationEnabled ? 1 : 0);
            }
        });
    }

    protected boolean isTouchExplorationEnabled() {
        boolean zIsTouchExplorationEnabled = this.mMobileAccessibilityHelper.isTouchExplorationEnabled();
        this.mTouchExplorationEnabled = zIsTouchExplorationEnabled;
        return zIsTouchExplorationEnabled;
    }

    private void announceForAccessibility(CharSequence charSequence, CallbackContext callbackContext) throws JSONException {
        this.mMobileAccessibilityHelper.announceForAccessibility(charSequence);
        if (callbackContext != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("stringValue", charSequence);
                jSONObject.put("wasSuccessful", this.mIsScreenReaderRunning);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            callbackContext.success(jSONObject);
        }
    }

    public void onAccessibilityStateChanged(boolean z) {
        this.mIsScreenReaderRunning = z;
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.5
            @Override // java.lang.Runnable
            public void run() {
                MobileAccessibility.this.sendMobileAccessibilityStatusChangedCallback();
            }
        });
    }

    public void onCaptioningEnabledChanged(boolean z) {
        this.mClosedCaptioningEnabled = z;
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.6
            @Override // java.lang.Runnable
            public void run() {
                MobileAccessibility.this.sendMobileAccessibilityStatusChangedCallback();
            }
        });
    }

    public void onTouchExplorationStateChanged(boolean z) {
        this.mTouchExplorationEnabled = z;
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.7
            @Override // java.lang.Runnable
            public void run() {
                MobileAccessibility.this.sendMobileAccessibilityStatusChangedCallback();
            }
        });
    }

    private void getTextZoom(final CallbackContext callbackContext) {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.8
            @Override // java.lang.Runnable
            public void run() {
                double textZoom = MobileAccessibility.this.mMobileAccessibilityHelper.getTextZoom();
                CallbackContext callbackContext2 = callbackContext;
                if (callbackContext2 != null) {
                    callbackContext2.success((int) textZoom);
                }
            }
        });
    }

    private void setTextZoom(final double d, final CallbackContext callbackContext) {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.9
            @Override // java.lang.Runnable
            public void run() {
                MobileAccessibility.this.mMobileAccessibilityHelper.setTextZoom(d);
                CallbackContext callbackContext2 = callbackContext;
                if (callbackContext2 != null) {
                    callbackContext2.success((int) MobileAccessibility.this.mMobileAccessibilityHelper.getTextZoom());
                }
            }
        });
    }

    public void setTextZoom(final double d) {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: com.phonegap.plugin.mobileaccessibility.MobileAccessibility.10
            @Override // java.lang.Runnable
            public void run() {
                MobileAccessibility.this.mMobileAccessibilityHelper.setTextZoom(d);
            }
        });
    }

    private void updateTextZoom(CallbackContext callbackContext) {
        float f = this.f221cordova.getActivity().getResources().getConfiguration().fontScale;
        if (f != this.mFontScale) {
            this.mFontScale = f;
        }
        setTextZoom(Math.round(this.mFontScale * 100.0f), callbackContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMobileAccessibilityStatusChangedCallback() {
        if (this.mCallbackContext != null) {
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, getMobileAccessibilityStatus());
            pluginResult.setKeepCallback(true);
            this.mCallbackContext.sendPluginResult(pluginResult);
        }
    }

    private JSONObject getMobileAccessibilityStatus() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isScreenReaderRunning", this.mIsScreenReaderRunning);
            jSONObject.put("isClosedCaptioningEnabled", this.mClosedCaptioningEnabled);
            jSONObject.put("isTouchExplorationEnabled", this.mTouchExplorationEnabled);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private void start(CallbackContext callbackContext) {
        this.mCallbackContext = callbackContext;
        this.mMobileAccessibilityHelper.addStateChangeListeners();
        sendMobileAccessibilityStatusChangedCallback();
    }

    private void stop() {
        if (this.mCallbackContext != null) {
            sendMobileAccessibilityStatusChangedCallback();
            this.mMobileAccessibilityHelper.removeStateChangeListeners();
            this.mCallbackContext = null;
        }
    }
}
