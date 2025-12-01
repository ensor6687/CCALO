package org.apache.cordova;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.cordova.CordovaResourceApi;
import org.json.JSONArray;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0317gZ;
import qe.C0478xe;
import qe.KK;
import qe.ServiceConnectionC0361kT;
import qe.Xr;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CordovaPlugin {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* renamed from: cordova, reason: collision with root package name */
    public CordovaInterface f221cordova;
    public CordovaPreferences preferences;
    private String serviceName;
    public CordovaWebView webView;

    public boolean execute(String str, String str2, CallbackContext callbackContext) throws JSONException {
        return execute(str, new JSONArray(str2), callbackContext);
    }

    public boolean execute(String str, CordovaArgs cordovaArgs, CallbackContext callbackContext) throws JSONException {
        return false;
    }

    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        return execute(str, new CordovaArgs(jSONArray), callbackContext);
    }

    protected Uri fromPluginUri(Uri uri) {
        int iUU = Bf.UU();
        return Uri.parse(uri.getQueryParameter(ServiceConnectionC0361kT.gU("|~tq^zp", (short) ((iUU | (-30855)) & ((~iUU) | (~(-30855)))))));
    }

    public CordovaPluginPathHandler getPathHandler() {
        return null;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public CordovaResourceApi.OpenForReadResult handleOpenForRead(Uri uri) throws IOException {
        int iUU = C0478xe.UU();
        throw new FileNotFoundException(C0317gZ.KU("\u000b&.\u001f $T\u0017\u0014 W$N\u0016\u000e\u001a\u000f\u0016\u000eG\u001c\u0018\u000e]B", (short) ((iUU | (-32034)) & ((~iUU) | (~(-32034))))) + uri);
    }

    public boolean hasPermisssion() {
        return true;
    }

    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDestroy() {
    }

    public Object onMessage(String str, Object obj) {
        return null;
    }

    public void onNewIntent(Intent intent) {
    }

    public boolean onOverrideUrlLoading(String str) {
        return false;
    }

    public void onPause(boolean z) {
    }

    public boolean onReceivedClientCertRequest(CordovaWebView cordovaWebView, ICordovaClientCertRequest iCordovaClientCertRequest) {
        return false;
    }

    public boolean onReceivedHttpAuthRequest(CordovaWebView cordovaWebView, ICordovaHttpAuthHandler iCordovaHttpAuthHandler, String str, String str2) {
        return false;
    }

    @Deprecated
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) throws JSONException {
    }

    public void onReset() {
    }

    public void onRestoreStateForActivityResult(Bundle bundle, CallbackContext callbackContext) {
    }

    public void onResume(boolean z) {
    }

    public Bundle onSaveInstanceState() {
        return null;
    }

    public void onStart() {
    }

    public void onStop() {
    }

    protected void pluginInitialize() {
    }

    public final void privateInitialize(String str, CordovaInterface cordovaInterface, CordovaWebView cordovaWebView, CordovaPreferences cordovaPreferences) {
        this.serviceName = str;
        this.f221cordova = cordovaInterface;
        this.webView = cordovaWebView;
        this.preferences = cordovaPreferences;
        initialize(cordovaInterface, cordovaWebView);
        pluginInitialize();
    }

    public Uri remapUri(Uri uri) {
        return null;
    }

    public void requestPermissions(int i) {
    }

    public Boolean shouldAllowBridgeAccess(String str) {
        return shouldAllowNavigation(str);
    }

    public Boolean shouldAllowNavigation(String str) {
        return null;
    }

    public Boolean shouldAllowRequest(String str) {
        return null;
    }

    public Boolean shouldOpenExternalUrl(String str) {
        return null;
    }

    protected Uri toPluginUri(Uri uri) {
        Uri.Builder builder = new Uri.Builder();
        int iUU = KK.UU();
        short s = (short) ((iUU | (-6792)) & ((~iUU) | (~(-6792))));
        int[] iArr = new int["DDUNIQBCG".length()];
        Xr xr = new Xr("DDUNIQBCG");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = ((~i) & s) | ((~s) & i);
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = i ^ i3;
                i3 = (i & i3) << 1;
                i = i4;
            }
        }
        Uri.Builder builderAuthority = builder.scheme(new String(iArr, 0, i)).authority(this.serviceName);
        int iUU2 = C0478xe.UU();
        short s2 = (short) ((iUU2 | (-8655)) & ((~iUU2) | (~(-8655))));
        int iUU3 = C0478xe.UU();
        short s3 = (short) ((iUU3 | (-9520)) & ((~iUU3) | (~(-9520))));
        int[] iArr2 = new int["\u0017\u0019\u000f\fx\u0015\u000b".length()];
        Xr xr2 = new Xr("\u0017\u0019\u000f\fx\u0015\u000b");
        int i5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = s2;
            int i6 = i5;
            while (i6 != 0) {
                int i7 = s4 ^ i6;
                i6 = (s4 & i6) << 1;
                s4 = i7 == true ? 1 : 0;
            }
            while (iBj2 != 0) {
                int i8 = s4 ^ iBj2;
                iBj2 = (s4 & iBj2) << 1;
                s4 = i8 == true ? 1 : 0;
            }
            iArr2[i5] = abstractC0283bUUU2.kj(s4 - s3);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = i5 ^ i9;
                i9 = (i5 & i9) << 1;
                i5 = i10;
            }
        }
        return builderAuthority.appendQueryParameter(new String(iArr2, 0, i5), uri.toString()).build();
    }
}
