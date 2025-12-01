package org.apache.cordova.inappbrowser;

import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.KK;
import qe.LK;
import qe.QS;
import qe.XW;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class InAppChromeClient extends WebChromeClient {
    private String LOG_TAG = C0388nq.GU("l\u0011b\u0011\u0010a\u0006\u000f\u000b\b~[\u0004\u007fz\u0003\b", (short) (KK.UU() ^ (-30112)), (short) (KK.UU() ^ (-29236)));
    private long MAX_QUOTA = 104857600;
    private CordovaWebView webView;

    public InAppChromeClient(CordovaWebView cordovaWebView) {
        this.webView = cordovaWebView;
    }

    @Override // android.webkit.WebChromeClient
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        LOG.d(this.LOG_TAG, C0470xS.bU("\t\t`\u0015\u0001\u0004\u0005\u0005\u0007\u0007g\u0006\u001a\b\n\n\u001d\u0010|\"\u001d#\u0011P\u0017&(\u001e#\u0018,\u001e\u001e\u000e%7#x_e&bc(;9:.8?\u001dB=C1\u000bqw8tuKGM;G1PCC1VQWE\u001f\u0006\fL", (short) (qd.UU() ^ (-773))), Long.valueOf(j2), Long.valueOf(j), Long.valueOf(j3));
        quotaUpdater.updateQuota(this.MAX_QUOTA);
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        callback.invoke(str, true, false);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        PluginResult pluginResult;
        if (str3 == null) {
            return false;
        }
        short sUU = (short) (ZK.UU() ^ 20529);
        int iUU = ZK.UU();
        if (!str3.startsWith(XW.jU("I\u0013/", sUU, (short) ((iUU | 21805) & ((~iUU) | (~21805)))))) {
            return false;
        }
        if (!str3.startsWith(uq.vU("&\u001f-h$\u001b\u001bqut", (short) (KK.UU() ^ (-7841))))) {
            String str4 = this.LOG_TAG;
            int iUU2 = ZK.UU();
            short s = (short) ((iUU2 | 19053) & ((~iUU2) | (~19053)));
            int iUU3 = ZK.UU();
            LOG.w(str4, C0368kv.BU("\u0003)|-.\u00012096)7e+7.=j:<BnCFBCCGJv\u001bHL?KS?~!1+\u0003GFRS[#\n", s, (short) ((iUU3 | 8168) & ((~iUU3) | (~8168)))) + str + QS.PU("\u0010", (short) (ZK.UU() ^ 22518)) + str3);
            jsPromptResult.cancel();
            return true;
        }
        String strSubstring = str3.substring(10);
        if (!strSubstring.startsWith(LK.qU("\r^d@usW\u0002>e\fF", (short) (qd.UU() ^ (-387)), (short) (qd.UU() ^ (-13065))))) {
            return false;
        }
        if (str2 == null || str2.length() == 0) {
            pluginResult = new PluginResult(PluginResult.Status.OK, new JSONArray());
        } else {
            try {
                pluginResult = new PluginResult(PluginResult.Status.OK, new JSONArray(str2));
            } catch (JSONException e) {
                pluginResult = new PluginResult(PluginResult.Status.JSON_EXCEPTION, e.getMessage());
            }
        }
        this.webView.sendPluginResult(pluginResult, strSubstring);
        jsPromptResult.confirm("");
        return true;
    }
}
