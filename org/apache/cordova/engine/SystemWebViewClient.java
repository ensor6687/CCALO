package org.apache.cordova.engine;

import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.WebViewAssetLoader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Hashtable;
import org.apache.cordova.AuthenticationToken;
import org.apache.cordova.CordovaBridge;
import org.apache.cordova.CordovaClientCertRequest;
import org.apache.cordova.CordovaHttpAuthHandler;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaResourceApi;
import org.apache.cordova.LOG;
import org.apache.cordova.NativeToJsMessageQueue;
import org.apache.cordova.PluginManager;
import qe.AbstractC0283bU;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class SystemWebViewClient extends WebViewClient {
    private static final String TAG;
    private final WebViewAssetLoader assetLoader;
    boolean isCurrentlyLoading;
    public final SystemWebViewEngine parentEngine;
    private boolean doClearHistory = false;
    public Hashtable<String, AuthenticationToken> authenticationTokens = new Hashtable<>();

    static {
        int i = ((~183871818) & 2041867763) | ((~2041867763) & 183871818);
        TAG = C0317gZ.KU("q\u0017\u0010\u0010\u007f\u0007o|xk}x\nT|xs{\u0001", (short) (Xe.UU() ^ (((~(-1933681699)) & i) | ((~i) & (-1933681699)))));
    }

    public SystemWebViewClient(final SystemWebViewEngine systemWebViewEngine) {
        this.parentEngine = systemWebViewEngine;
        WebViewAssetLoader.Builder builder = new WebViewAssetLoader.Builder();
        CordovaPreferences cordovaPreferences = systemWebViewEngine.preferences;
        int iUU = Xe.UU();
        short s = (short) (((~(-9492)) & iUU) | ((~iUU) & (-9492)));
        int[] iArr = new int["y\u0002\u0003\u0005\u0004w\u0001y".length()];
        Xr xr = new Xr("y\u0002\u0003\u0005\u0004w\u0001y");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((((~i) & s) | ((~s) & i)) + abstractC0283bUUU.bj(iHm));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        String str = new String(iArr, 0, i);
        int iUU2 = GZ.UU();
        short s2 = (short) ((iUU2 | 8387) & ((~iUU2) | (~8387)));
        short sUU = (short) (GZ.UU() ^ 25998);
        int[] iArr2 = new int["35(%/*033".length()];
        Xr xr2 = new Xr("35(%/*033");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i4 = s2 + s3;
            iArr2[s3] = abstractC0283bUUU2.kj(((i4 & iBj) + (i4 | iBj)) - sUU);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
        }
        WebViewAssetLoader.Builder httpAllowed = builder.setDomain(cordovaPreferences.getString(str, new String(iArr2, 0, s3))).setHttpAllowed(true);
        WebViewAssetLoader.PathHandler pathHandler = new WebViewAssetLoader.PathHandler() { // from class: org.apache.cordova.engine.SystemWebViewClient$$ExternalSyntheticLambda0
            @Override // androidx.webkit.WebViewAssetLoader.PathHandler
            public final WebResourceResponse handle(String str2) {
                return this.f$0.m2064lambda$new$0$orgapachecordovaengineSystemWebViewClient(systemWebViewEngine, str2);
            }
        };
        short sUU2 = (short) (C0333iU.UU() ^ 54);
        int[] iArr3 = new int["\u000f".length()];
        Xr xr3 = new Xr("\u000f");
        int i7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i8 = sUU2 + sUU2;
            int i9 = sUU2;
            while (i9 != 0) {
                int i10 = i8 ^ i9;
                i9 = (i8 & i9) << 1;
                i8 = i10;
            }
            iArr3[i7] = abstractC0283bUUU3.kj(iBj2 - (i8 + i7));
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i7 ^ i11;
                i11 = (i7 & i11) << 1;
                i7 = i12;
            }
        }
        httpAllowed.addPathHandler(new String(iArr3, 0, i7), pathHandler);
        this.assetLoader = httpAllowed.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    private static boolean needsContentUrlFix(Uri uri) {
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-32573)) & ((~iUU) | (~(-32573))));
        short sUU = (short) (Xe.UU() ^ (-27839));
        int[] iArr = new int["Va_dT\\a".length()];
        Xr xr = new Xr("Va_dT\\a");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = s + s2 + abstractC0283bUUU.bj(iHm);
            iArr[s2] = abstractC0283bUUU.kj((iBj & sUU) + (iBj | sUU));
            s2 = (s2 & 1) + (s2 | 1);
        }
        return new String(iArr, 0, s2).equals(uri.getScheme());
    }

    private static boolean needsSpecialsInAssetUrlFix(Uri uri) {
        if (CordovaResourceApi.getUriType(uri) != 1) {
            return false;
        }
        if (uri.getQuery() != null || uri.getFragment() != null) {
            return true;
        }
        String string = uri.toString();
        int iUU = GZ.UU();
        string.contains(C0470xS.bU("H", (short) ((iUU | 30106) & ((~iUU) | (~30106)))));
        return false;
    }

    public void clearAuthenticationTokens() {
        this.authenticationTokens.clear();
    }

    public AuthenticationToken getAuthenticationToken(String str, String str2) {
        AuthenticationToken authenticationToken = this.authenticationTokens.get(str.concat(str2));
        if (authenticationToken != null) {
            return authenticationToken;
        }
        AuthenticationToken authenticationToken2 = this.authenticationTokens.get(str);
        if (authenticationToken2 == null) {
            authenticationToken2 = this.authenticationTokens.get(str2);
        }
        return authenticationToken2 == null ? this.authenticationTokens.get("") : authenticationToken2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019d  */
    /* JADX WARN: Type inference failed for: r0v82, types: [int] */
    /* renamed from: lambda$new$0$org-apache-cordova-engine-SystemWebViewClient, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    /* synthetic */ android.webkit.WebResourceResponse m2064lambda$new$0$orgapachecordovaengineSystemWebViewClient(org.apache.cordova.engine.SystemWebViewEngine r14, java.lang.String r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.engine.SystemWebViewClient.m2064lambda$new$0$orgapachecordovaengineSystemWebViewClient(org.apache.cordova.engine.SystemWebViewEngine, java.lang.String):android.webkit.WebResourceResponse");
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (!this.isCurrentlyLoading) {
            int iUU = KK.UU();
            short s = (short) ((iUU | (-32229)) & ((~iUU) | (~(-32229))));
            int iUU2 = KK.UU();
            short s2 = (short) ((iUU2 | (-8382)) & ((~iUU2) | (~(-8382))));
            int[] iArr = new int["-M\u00115hl".length()];
            Xr xr = new Xr("-M\u00115hl");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(((i * s2) ^ s) + abstractC0283bUUU.bj(iHm));
                i++;
            }
            if (!str.startsWith(new String(iArr, 0, i))) {
                return;
            }
        }
        this.isCurrentlyLoading = false;
        if (this.doClearHistory) {
            webView.clearHistory();
            this.doClearHistory = false;
        }
        this.parentEngine.client.onPageFinishedLoading(str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.isCurrentlyLoading = true;
        CordovaBridge cordovaBridge = this.parentEngine.bridge;
        NativeToJsMessageQueue nativeToJsMessageQueue = cordovaBridge.jsMessageQueue;
        synchronized (nativeToJsMessageQueue) {
            nativeToJsMessageQueue.queue.clear();
            nativeToJsMessageQueue.setBridgeMode(-1);
        }
        cordovaBridge.clearBridgeSecret();
        this.parentEngine.client.onPageStarted(str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        PluginManager pluginManager = this.parentEngine.pluginManager;
        if (pluginManager == null || !pluginManager.onReceivedClientCertRequest(null, new CordovaClientCertRequest(clientCertRequest))) {
            super.onReceivedClientCertRequest(webView, clientCertRequest);
        } else {
            this.parentEngine.client.clearLoadTimeoutTimer();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        if (this.isCurrentlyLoading) {
            Object[] objArr = {Integer.valueOf(i), str, str2};
            int iUU = KK.UU();
            short s = (short) ((iUU | (-24333)) & ((~iUU) | (~(-24333))));
            int[] iArr = new int["sDp\u0016\u00071;y+\u0004\u0015r1~4\u0018:E\u0004".length()];
            Xr xr = new Xr("sDp\u0016\u00071;y+\u0004\u0015r1~4\u0018:E\u0004");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                int i2 = s + s2;
                iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i2) & ((~s3) | (~i2))));
                s2 = (s2 & 1) + (s2 | 1);
            }
            String str3 = new String(iArr, 0, s2);
            int iUU2 = GZ.UU();
            short s4 = (short) ((iUU2 | 20799) & ((~iUU2) | (~20799)));
            int[] iArr2 = new int["X\u0004\u0006v\u0001\u0007pernasn\u007fJrniqv/omPb_`co][;gfbd+\u00104`_[]\nLWKK\"\tV\u0002%ERAOEKNBGE\u0013yGr'#\u001c\fr@".length()];
            Xr xr2 = new Xr("X\u0004\u0006v\u0001\u0007pernasn\u007fJrniqv/omPb_`co][;gfbd+\u00104`_[]\nLWKK\"\tV\u0002%ERAOEKNBGE\u0013yGr'#\u001c\fr@");
            short s5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s5] = abstractC0283bUUU2.kj((s4 & s5) + (s4 | s5) + abstractC0283bUUU2.bj(iHm2));
                int i3 = 1;
                while (i3 != 0) {
                    int i4 = s5 ^ i3;
                    i3 = (s5 & i3) << 1;
                    s5 = i4 == true ? 1 : 0;
                }
            }
            LOG.d(str3, new String(iArr2, 0, s5), objArr);
            if (i == -10) {
                this.parentEngine.client.clearLoadTimeoutTimer();
                if (webView.canGoBack()) {
                    webView.goBack();
                    return;
                }
                super.onReceivedError(webView, i, str, str2);
            }
            this.parentEngine.client.onReceivedError(i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        AuthenticationToken authenticationToken = this.authenticationTokens.get(str.concat(str2));
        if (authenticationToken == null) {
            authenticationToken = this.authenticationTokens.get(str);
            if (authenticationToken == null) {
                authenticationToken = this.authenticationTokens.get(str2);
            }
            if (authenticationToken == null) {
                authenticationToken = this.authenticationTokens.get("");
            }
        }
        if (authenticationToken != null) {
            httpAuthHandler.proceed(authenticationToken.userName, authenticationToken.password);
            return;
        }
        PluginManager pluginManager = this.parentEngine.pluginManager;
        if (pluginManager == null || !pluginManager.onReceivedHttpAuthRequest(null, new CordovaHttpAuthHandler(httpAuthHandler), str, str2)) {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } else {
            this.parentEngine.client.clearLoadTimeoutTimer();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            if ((-1) - (((-1) - this.parentEngine.f226cordova.getActivity().getPackageManager().getApplicationInfo(this.parentEngine.f226cordova.getActivity().getPackageName(), 128).flags) | ((-1) - 2)) != 0) {
                sslErrorHandler.proceed();
            } else {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    public AuthenticationToken removeAuthenticationToken(String str, String str2) {
        return this.authenticationTokens.remove(str.concat(str2));
    }

    public void setAuthenticationToken(AuthenticationToken authenticationToken, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        this.authenticationTokens.put(str.concat(str2), authenticationToken);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return this.assetLoader.shouldInterceptRequest(webResourceRequest.getUrl());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [int] */
    /* JADX WARN: Type inference failed for: r0v66, types: [int] */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        short sUU = (short) (ZK.UU() ^ 16065);
        int[] iArr = new int["!F??/6\u001f,(\u001b-(9\u0004,(#+0".length()];
        Xr xr = new Xr("!F??/6\u001f,(\u001b-(9\u0004,(#+0");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU) + i;
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = i ^ i3;
                i3 = (i & i3) << 1;
                i = i4;
            }
        }
        String str2 = new String(iArr, 0, i);
        String strQU = C0300eb.QU("-\u001d/*c$\u001f\u0013*.", (short) (C0478xe.UU() ^ (-32705)));
        short sUU2 = (short) (ZK.UU() ^ 3993);
        int iUU = ZK.UU();
        short s = (short) ((iUU | 5473) & ((~iUU) | (~5473)));
        int[] iArr2 = new int["\u001a\u0018\tnx".length()];
        Xr xr2 = new Xr("\u001a\u0018\tnx");
        short s2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i5 = sUU2 + s2;
            iArr2[s2] = abstractC0283bUUU2.kj(((i5 & iBj2) + (i5 | iBj2)) - s);
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str3 = new String(iArr2, 0, s2);
        int iUU2 = KK.UU();
        short s3 = (short) ((iUU2 | (-32079)) & ((~iUU2) | (~(-32079))));
        int[] iArr3 = new int["'% t8CG<E@@|@X\u007fBNOS\\\u0006SQ\\^%\f".length()];
        Xr xr3 = new Xr("'% t8CG<E@@|@X\u007fBNOS\\\u0006SQ\\^%\f");
        int i6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s4 = s3;
            int i7 = s3;
            while (i7 != 0) {
                int i8 = s4 ^ i7;
                i7 = (s4 & i7) << 1;
                s4 = i8 == true ? 1 : 0;
            }
            int i9 = (s4 & s3) + (s4 | s3);
            int i10 = i6;
            while (i10 != 0) {
                int i11 = i9 ^ i10;
                i10 = (i9 & i10) << 1;
                i9 = i11;
            }
            iArr3[i6] = abstractC0283bUUU3.kj(iBj3 - i9);
            i6 = (i6 & 1) + (i6 | 1);
        }
        String str4 = new String(iArr3, 0, i6);
        try {
            if (!this.parentEngine.pluginManager.shouldAllowRequest(str)) {
                LOG.w(str2, str4 + str);
                return new WebResourceResponse(strQU, str3, null);
            }
            CordovaResourceApi cordovaResourceApi = this.parentEngine.resourceApi;
            Uri uri = Uri.parse(str);
            Uri uriRemapUri = cordovaResourceApi.remapUri(uri);
            if (uri.equals(uriRemapUri) && !needsSpecialsInAssetUrlFix(uri)) {
                int iUU3 = qd.UU();
                short s5 = (short) (((~(-16227)) & iUU3) | ((~iUU3) & (-16227)));
                short sUU3 = (short) (qd.UU() ^ (-15160));
                int[] iArr4 = new int["XcafV^c".length()];
                Xr xr4 = new Xr("XcafV^c");
                short s6 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i12 = s5 + s6;
                    while (iBj4 != 0) {
                        int i13 = i12 ^ iBj4;
                        iBj4 = (i12 & iBj4) << 1;
                        i12 = i13;
                    }
                    iArr4[s6] = abstractC0283bUUU4.kj(i12 + sUU3);
                    s6 = (s6 & 1) + (s6 | 1);
                }
                if (!new String(iArr4, 0, s6).equals(uri.getScheme())) {
                    return null;
                }
            }
            CordovaResourceApi.OpenForReadResult openForReadResultOpenForRead = cordovaResourceApi.openForRead(uriRemapUri, true);
            return new WebResourceResponse(openForReadResultOpenForRead.mimeType, str3, openForReadResultOpenForRead.inputStream);
        } catch (IOException e) {
            if (!(e instanceof FileNotFoundException)) {
                int iUU4 = GZ.UU();
                LOG.e(str2, C0470xS.bU("\r;<:>l=23FDE99uN@BF@{IM@DJPJ\u0004F\u0006MQUO\u000b\u0014_Scec`\\b\\\u0016X\u0018-*/%+", (short) ((iUU4 | 24499) & ((~iUU4) | (~24499)))), e);
            }
            return new WebResourceResponse(strQU, str3, null);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return this.parentEngine.client.onNavigationAttempt(str);
    }
}
