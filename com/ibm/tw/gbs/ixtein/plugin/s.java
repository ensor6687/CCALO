package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import com.ibm.tw.gbs.ixtein.IXtein;
import java.net.URI;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.json.JSONArray;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class s extends AbstractC0096c {
    public final void a(final boolean z, final String str) {
        ((Activity) this.f21a.getContext()).runOnUiThread(new Runnable() { // from class: com.ibm.tw.gbs.ixtein.plugin.s$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(z, str);
            }
        });
    }

    public final void b(boolean z, String str) {
        if (z) {
            this.b.getCookieManager().clearCookies();
        }
        this.b.loadUrl(str);
    }

    @Override // com.ibm.tw.gbs.ixtein.plugin.AbstractC0096c
    public final void a(JSONArray jSONArray, CallbackContext callbackContext) throws ClassNotFoundException {
        String mainPageUrl = IXtein.getInstance().getMainPageUrl();
        String str = (String) this.d.get("clearCookieOnReload");
        if (str == null || str.isEmpty()) {
            str = "true";
        }
        boolean z = Boolean.parseBoolean(str);
        try {
            Class.forName("com.ionicframework.cordova.webview.IonicWebViewEngine");
            if (!mainPageUrl.toLowerCase().contains("/android_asset/www")) {
                try {
                    if (mainPageUrl.contains("directupdate")) {
                        LOG.d("ixtein", "ReloadWebviewTask : Webview Reload from  ".concat(mainPageUrl));
                        a(z, mainPageUrl);
                    } else {
                        String path = new URI(mainPageUrl).getPath();
                        a(path.substring(0, path.indexOf("/index.html")), this.b, (Activity) this.f21a.getContext());
                    }
                    return;
                } catch (Exception e) {
                    LOG.e("ixtein", "Webview Reload Failed with the error : " + e.getMessage());
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        a(z, mainPageUrl);
    }

    public static void a(String str, CordovaWebView cordovaWebView, Activity activity) throws Exception {
        try {
            Class<?> cls = Class.forName("com.ionicframework.cordova.webview.IonicWebViewEngine");
            activity.runOnUiThread(new r(cls.getMethod("setServerBasePath", String.class), cls.cast(cordovaWebView.getEngine()), str));
        } catch (Exception e) {
            LOG.e("ixtein", "Ionic setServerBasePath API Invocation failed with error : " + e.getMessage());
            throw e;
        }
    }
}
