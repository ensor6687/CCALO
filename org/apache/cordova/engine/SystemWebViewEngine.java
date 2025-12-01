package org.apache.cordova.engine;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import org.apache.cordova.CordovaBridge;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaResourceApi;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.CordovaWebViewEngine;
import org.apache.cordova.ICordovaCookieManager;
import org.apache.cordova.LOG;
import org.apache.cordova.NativeToJsMessageQueue;
import org.apache.cordova.PluginManager;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.LX;
import qe.Lq;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class SystemWebViewEngine implements CordovaWebViewEngine {
    public static final String TAG;
    protected CordovaBridge bridge;
    protected CordovaWebViewEngine.Client client;
    protected final SystemCookieManager cookieManager;

    /* renamed from: cordova, reason: collision with root package name */
    protected CordovaInterface f226cordova;
    protected NativeToJsMessageQueue nativeToJsMessageQueue;
    protected CordovaWebView parentWebView;
    protected PluginManager pluginManager;
    public CordovaPreferences preferences;
    public BroadcastReceiver receiver;
    protected CordovaResourceApi resourceApi;
    public final SystemWebView webView;

    /* renamed from: org.apache.cordova.engine.SystemWebViewEngine$2, reason: invalid class name */
    public class AnonymousClass2 extends BroadcastReceiver {
        final /* synthetic */ WebSettings val$settings;

        public AnonymousClass2(WebSettings webSettings) {
            this.val$settings = webSettings;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            this.val$settings.getUserAgentString();
        }
    }

    static {
        int iUU = C0333iU.UU();
        short sUU = (short) (qd.UU() ^ (((~953472765) & iUU) | ((~iUU) & 953472765)));
        int[] iArr = new int["}n6 x-;yU]j\te1Fa0\u001bZ".length()];
        Xr xr = new Xr("}n6 x-;yU]j\te1Fa0\u001bZ");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            short s2 = sUU;
            int i2 = sUU;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            int i4 = i;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
            int i6 = (s | s2) & ((~s) | (~s2));
            iArr[i] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i ^ i7;
                i7 = (i & i7) << 1;
                i = i8;
            }
        }
        TAG = new String(iArr, 0, i);
    }

    public SystemWebViewEngine(Context context, CordovaPreferences cordovaPreferences) {
        this(new SystemWebView(context), cordovaPreferences);
    }

    public SystemWebViewEngine(SystemWebView systemWebView) {
        this(systemWebView, (CordovaPreferences) null);
    }

    public SystemWebViewEngine(SystemWebView systemWebView, CordovaPreferences cordovaPreferences) {
        this.preferences = cordovaPreferences;
        this.webView = systemWebView;
        this.cookieManager = new SystemCookieManager(systemWebView);
    }

    private void enableRemoteDebugging() {
        try {
            WebView.setWebContentsDebuggingEnabled(true);
        } catch (IllegalArgumentException e) {
            int iUU = Xe.UU();
            short s = (short) ((iUU | (-25674)) & ((~iUU) | (~(-25674))));
            int iUU2 = Xe.UU();
            String strPU = LX.pU("\u0010\u007f\u0012\u0013h''\n7S<\u0006Fpn\u001at\b5", s, (short) (((~(-10423)) & iUU2) | ((~iUU2) & (-10423))));
            int iUU3 = Xe.UU();
            LOG.d(strPU, C0470xS.UU("|\u0014\u001bF\u0010\n \u0010K\u001c\u001c\u0014O\u001b!\u0015TT\n&W-/-*\\--_\u0013'039+f\u001f.,j\u001020D78;A;uu0'.y#\u001d3#~&\"+/))\u0007\u0007", (short) ((iUU3 | (-16872)) & ((~iUU3) | (~(-16872))))));
            e.printStackTrace();
        }
    }

    private static void exposeJsInterface(WebView webView, CordovaBridge cordovaBridge) {
        SystemExposedJsApi systemExposedJsApi = new SystemExposedJsApi(cordovaBridge);
        int iUU = Xe.UU();
        webView.addJavascriptInterface(systemExposedJsApi, ServiceConnectionC0361kT.XU("8=JNAMUA/CWM[K", (short) ((iUU | (-14598)) & ((~iUU) | (~(-14598)))), (short) (Xe.UU() ^ (-1643))));
    }

    private void initWebViewSettings() {
        this.webView.setInitialScale(0);
        this.webView.setVerticalScrollBarEnabled(false);
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        String str = Build.MANUFACTURER;
        int iUU = GZ.UU();
        short s = (short) (((~25510) & iUU) | ((~iUU) & 25510));
        int iUU2 = GZ.UU();
        short s2 = (short) ((iUU2 | 18180) & ((~iUU2) | (~18180)));
        int[] iArr = new int["\u0002\u0004Y d8u \bQwg5un\u0017Pk\u0017O\u0019g\u001bu?.P#' sX\u0006l@/W\u0018L,7(\u000f.D".length()];
        Xr xr = new Xr("\u0002\u0004Y d8u \bQwg5un\u0017Pk\u0017O\u0019g\u001bu?.P#' sX\u0006l@/W\u0018L,7(\u000f.D");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s3 * s2;
            int i2 = ((~s) & i) | ((~i) & s);
            iArr[s3] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s3) + str;
        String strVU = C0520zr.VU("qk1\u0019\bBFzH\u0003\u0016qT&Q3{h6", (short) (qd.UU() ^ (-6700)));
        LOG.d(strVU, str2);
        settings.setSaveFormData(false);
        CordovaPreferences cordovaPreferences = this.preferences;
        int iUU3 = KK.UU();
        if (cordovaPreferences.getBoolean(ServiceConnectionC0361kT.gU("\u001cH=JF?9\u001dAE63D@2\u001246.\u00156**\t1##,$\"", (short) ((iUU3 | (-11042)) & ((~iUU3) | (~(-11042))))), false)) {
            int iUU4 = Xe.UU();
            LOG.d(strVU, C0317gZ.KU("\\\u0005vv\u007fwu0x|\u0001qn\u007f{m'lnph\"bcbcpo", (short) ((iUU4 | (-11178)) & ((~iUU4) | (~(-11178))))));
            settings.setAllowFileAccess(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        Context applicationContext = this.webView.getContext().getApplicationContext();
        short sUU = (short) (ZK.UU() ^ 22382);
        int[] iArr2 = new int["!\u001f3!\u001b\u001b.!".length()];
        Xr xr2 = new Xr("!\u001f3!\u001b\u001b.!");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s4] = abstractC0283bUUU2.kj((sUU ^ s4) + abstractC0283bUUU2.bj(iHm2));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s4 ^ i5;
                i5 = (s4 & i5) << 1;
                s4 = i6 == true ? 1 : 0;
            }
        }
        String path = applicationContext.getDir(new String(iArr2, 0, s4), 0).getPath();
        settings.setDatabaseEnabled(true);
        int i7 = this.webView.getContext().getApplicationContext().getApplicationInfo().flags;
        if ((i7 + 2) - (i7 | 2) != 0) {
            try {
                WebView.setWebContentsDebuggingEnabled(true);
            } catch (IllegalArgumentException e) {
                int iUU5 = qd.UU();
                short s5 = (short) ((iUU5 | (-7630)) & ((~iUU5) | (~(-7630))));
                short sUU2 = (short) (qd.UU() ^ (-31297));
                int[] iArr3 = new int["\u007f%\u001e\u001e\u000e\u0015}\u000b\u0007y\f\u0007\u0018d\r\u0005\u0006\n\u007f".length()];
                Xr xr3 = new Xr("\u007f%\u001e\u001e\u000e\u0015}\u000b\u0007y\f\u0007\u0018d\r\u0005\u0006\n\u007f");
                int i8 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    short s6 = s5;
                    int i9 = i8;
                    while (i9 != 0) {
                        int i10 = s6 ^ i9;
                        i9 = (s6 & i9) << 1;
                        s6 = i10 == true ? 1 : 0;
                    }
                    iArr3[i8] = abstractC0283bUUU3.kj(((s6 & iBj2) + (s6 | iBj2)) - sUU2);
                    int i11 = 1;
                    while (i11 != 0) {
                        int i12 = i8 ^ i11;
                        i11 = (i8 & i11) << 1;
                        i8 = i12;
                    }
                }
                String str3 = new String(iArr3, 0, i8);
                int iUU6 = ZK.UU();
                LOG.d(str3, C0470xS.kU("}\u0015\u001cG\u0011\u000b!\u0011L\u001d\u001d\u0015P\u001c\"\u0016UU\u000b'X.0.+]..`\u0014(14:,g /-k\u001131E89<B<vv1(/z$\u001e4$\u007f'#,0**\b\b", (short) ((iUU6 | 31820) & ((~iUU6) | (~31820)))));
                e.printStackTrace();
            }
        }
        settings.setGeolocationDatabasePath(path);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        String userAgentString = settings.getUserAgentString();
        CordovaPreferences cordovaPreferences2 = this.preferences;
        int iUU7 = Bf.UU();
        short s7 = (short) (((~(-5627)) & iUU7) | ((~iUU7) & (-5627)));
        int iUU8 = Bf.UU();
        String string = cordovaPreferences2.getString(C0388nq.GU("b\tv\u0003\u0002wqq`}nzHmjrw", s7, (short) ((iUU8 | (-32064)) & ((~iUU8) | (~(-32064))))), null);
        if (string != null) {
            settings.setUserAgentString(string);
        } else {
            CordovaPreferences cordovaPreferences3 = this.preferences;
            int iUU9 = C0478xe.UU();
            short s8 = (short) ((iUU9 | (-15626)) & ((~iUU9) | (~(-15626))));
            int[] iArr4 = new int["5ef\\f]Onao?feov".length()];
            Xr xr4 = new Xr("5ef\\f]Onao?feov");
            int i13 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                int i14 = (s8 & s8) + (s8 | s8);
                int i15 = i13;
                while (i15 != 0) {
                    int i16 = i14 ^ i15;
                    i15 = (i14 & i15) << 1;
                    i14 = i16;
                }
                iArr4[i13] = abstractC0283bUUU4.kj(iBj3 - i14);
                i13 = (i13 & 1) + (i13 | 1);
            }
            String string2 = cordovaPreferences3.getString(new String(iArr4, 0, i13), null);
            if (string2 != null) {
                StringBuilder sbAppend = new StringBuilder().append(userAgentString);
                short sUU3 = (short) (Bf.UU() ^ (-25136));
                int iUU10 = Bf.UU();
                settings.setUserAgentString(sbAppend.append(XW.jU("C", sUU3, (short) (((~(-16886)) & iUU10) | ((~iUU10) & (-16886))))).append(string2).toString());
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        int iUU11 = GZ.UU();
        intentFilter.addAction(uq.vU("\u001f+$1)\" h\u001f#,\u001c %a\u0014\u0011!\u0019\u001e\u0018Vnysjpmvrdv',.>\u001d!\u001d)\u001d\u001a\u001c", (short) ((iUU11 | 19062) & ((~iUU11) | (~19062)))));
        if (this.receiver == null) {
            this.receiver = new AnonymousClass2(settings);
            this.webView.getContext().registerReceiver(this.receiver, intentFilter);
        }
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public boolean canGoBack() {
        return this.webView.canGoBack();
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public void clearCache() {
        this.webView.clearCache(true);
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public void clearHistory() {
        this.webView.clearHistory();
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public void destroy() {
        AlertDialog alertDialog = this.webView.chromeClient.dialogsHelper.lastHandledDialog;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
        this.webView.destroy();
        if (this.receiver != null) {
            try {
                this.webView.getContext().unregisterReceiver(this.receiver);
            } catch (Exception e) {
                int iUU = qd.UU();
                short s = (short) ((iUU | (-29137)) & ((~iUU) | (~(-29137))));
                int iUU2 = qd.UU();
                String str = LK.qU("<rc\u0019\fe0]Qtg\u001a\u001cI'pWd\u0017@33_LF-kd\u007f\u007f)#R\u0015X~p \u0011Y8v/H", s, (short) (((~(-28846)) & iUU2) | ((~iUU2) & (-28846)))) + e.getMessage();
                short sUU = (short) (C0333iU.UU() ^ 29867);
                int iUU3 = C0333iU.UU();
                LOG.e(C0368kv.BU("n\u0016\u0011\u0013\u0005\u000ex\b\u0006z\u000f\f\u001fm\u0018\u0012\u0015\u001b\u0013", sUU, (short) ((iUU3 | 13482) & ((~iUU3) | (~13482)))), str, e);
            }
        }
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        this.webView.evaluateJavascript(str, valueCallback);
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public ICordovaCookieManager getCookieManager() {
        return this.cookieManager;
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public CordovaWebView getCordovaWebView() {
        return this.parentWebView;
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public String getUrl() {
        return this.webView.getUrl();
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public View getView() {
        return this.webView;
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public boolean goBack() {
        if (!this.webView.canGoBack()) {
            return false;
        }
        this.webView.goBack();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v116, types: [int] */
    /* JADX WARN: Type inference failed for: r0v146, types: [int] */
    /* JADX WARN: Type inference failed for: r0v156, types: [int] */
    @Override // org.apache.cordova.CordovaWebViewEngine
    public void init(CordovaWebView cordovaWebView, CordovaInterface cordovaInterface, CordovaWebViewEngine.Client client, CordovaResourceApi cordovaResourceApi, PluginManager pluginManager, NativeToJsMessageQueue nativeToJsMessageQueue) {
        if (this.f226cordova != null) {
            throw new IllegalStateException();
        }
        if (this.preferences == null) {
            this.preferences = cordovaWebView.getPreferences();
        }
        this.parentWebView = cordovaWebView;
        this.f226cordova = cordovaInterface;
        this.client = client;
        this.resourceApi = cordovaResourceApi;
        this.pluginManager = pluginManager;
        this.nativeToJsMessageQueue = nativeToJsMessageQueue;
        SystemWebView systemWebView = this.webView;
        systemWebView.f225cordova = cordovaInterface;
        systemWebView.parentEngine = this;
        if (systemWebView.viewClient == null) {
            systemWebView.setWebViewClient(new SystemWebViewClient(this));
        }
        if (systemWebView.chromeClient == null) {
            systemWebView.setWebChromeClient(new SystemWebChromeClient(this));
        }
        this.webView.setInitialScale(0);
        this.webView.setVerticalScrollBarEnabled(false);
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        String str = Build.MANUFACTURER;
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-16467)) & ((~iUU) | (~(-16467))));
        int[] iArr = new int["8ceV`fPERNASN_\u0007OX\u0004UWONHLD{JHx<<L>78q>133l.D\u0004h".length()];
        Xr xr = new Xr("8ceV`fPERNASN_\u0007OX\u0004UWONHLD{JHx<<L>78q>133l.D\u0004h");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i2 = s;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            int i4 = s2 + s;
            int i5 = i;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i4 + iBj);
            i++;
        }
        String str2 = new String(iArr, 0, i) + str;
        int iUU2 = qd.UU();
        String strXU = Lq.xU("ba]~\u0018D\u0012\t8`D(\nKbC\u000bs4", (short) (((~(-32250)) & iUU2) | ((~iUU2) & (-32250))));
        LOG.d(strXU, str2);
        settings.setSaveFormData(false);
        CordovaPreferences cordovaPreferences = this.preferences;
        int iUU3 = KK.UU();
        short s3 = (short) ((iUU3 | (-6366)) & ((~iUU3) | (~(-6366))));
        int iUU4 = KK.UU();
        short s4 = (short) (((~(-21967)) & iUU4) | ((~iUU4) & (-21967)));
        int[] iArr2 = new int["\u0017\u00040\u00059j$_UD~G2,aJ\u0001\u001cD\\f;q\t0O#]\u007fb".length()];
        Xr xr2 = new Xr("\u0017\u00040\u00059j$_UD~G2,aJ\u0001\u001cD\\f;q\t0O#]\u007fb");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
            int i7 = (s5 * s4) + s3;
            iArr2[s5] = abstractC0283bUUU2.kj(iBj2 - ((s6 | i7) & ((~s6) | (~i7))));
            s5 = (s5 & 1) + (s5 | 1);
        }
        if (cordovaPreferences.getBoolean(new String(iArr2, 0, s5), false)) {
            short sUU = (short) (ZK.UU() ^ 15059);
            int[] iArr3 = new int["h\u0013\u0007\t\u0014\u000e\u000eJ\u0015\u001b!\u0014\u0013&$\u0018S\u001b\u001f#\u001dX\u001b\u001e\u001f\"12".length()];
            Xr xr3 = new Xr("h\u0013\u0007\t\u0014\u000e\u000eJ\u0015\u001b!\u0014\u0013&$\u0018S\u001b\u001f#\u001dX\u001b\u001e\u001f\"12");
            short s7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[s7] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU & s7) + (sUU | s7)));
                s7 = (s7 & 1) + (s7 | 1);
            }
            LOG.d(strXU, new String(iArr3, 0, s7));
            settings.setAllowFileAccess(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        Context applicationContext = this.webView.getContext().getApplicationContext();
        int iUU5 = C0478xe.UU();
        short s8 = (short) (((~(-5709)) & iUU5) | ((~iUU5) & (-5709)));
        int iUU6 = C0478xe.UU();
        short s9 = (short) (((~(-17866)) & iUU6) | ((~iUU6) & (-17866)));
        int[] iArr4 = new int["KI]KMM`S".length()];
        Xr xr4 = new Xr("KI]KMM`S");
        int i8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s10 = s8;
            int i9 = i8;
            while (i9 != 0) {
                int i10 = s10 ^ i9;
                i9 = (s10 & i9) << 1;
                s10 = i10 == true ? 1 : 0;
            }
            int i11 = iBj3 - s10;
            iArr4[i8] = abstractC0283bUUU4.kj((i11 & s9) + (i11 | s9));
            i8 = (i8 & 1) + (i8 | 1);
        }
        String path = applicationContext.getDir(new String(iArr4, 0, i8), 0).getPath();
        settings.setDatabaseEnabled(true);
        int i12 = this.webView.getContext().getApplicationContext().getApplicationInfo().flags;
        if ((i12 + 2) - (i12 | 2) != 0) {
            try {
                WebView.setWebContentsDebuggingEnabled(true);
            } catch (IllegalArgumentException e) {
                int iUU7 = Bf.UU();
                String strJU = TL.JU("+!8>\u000b\u007f\u0007\\vwFgv\u0014:XU(<", (short) (((~(-26813)) & iUU7) | ((~iUU7) & (-26813))), (short) (Bf.UU() ^ (-20024)));
                int iUU8 = Bf.UU();
                LOG.d(strJU, C0520zr.VU(")\u0011bzQ\u0016MAUja@L\u0013\u0002TZISD-.YNvH:[;\u007f3[y\u001d5\"},,[\u007f9\u0003\u0004p\\g\u001cG\u001dd@V\u0005\u0004\u0011\b~\u001av)\u000b9Fw;\\\f", (short) (((~(-21854)) & iUU8) | ((~iUU8) & (-21854)))));
                e.printStackTrace();
            }
        }
        settings.setGeolocationDatabasePath(path);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        String userAgentString = settings.getUserAgentString();
        CordovaPreferences cordovaPreferences2 = this.preferences;
        int iUU9 = Xe.UU();
        String string = cordovaPreferences2.getString(ServiceConnectionC0361kT.gU("3YGSRHBB1N?K\u0019>;CH", (short) ((iUU9 | (-6301)) & ((~iUU9) | (~(-6301))))), null);
        if (string != null) {
            settings.setUserAgentString(string);
        } else {
            CordovaPreferences cordovaPreferences3 = this.preferences;
            short sUU2 = (short) (qd.UU() ^ (-29090));
            int[] iArr5 = new int["2`_S[P@]NZ(MJRW".length()];
            Xr xr5 = new Xr("2`_S[P@]NZ(MJRW");
            int i13 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr5[i13] = abstractC0283bUUU5.kj((sUU2 & sUU2) + (sUU2 | sUU2) + i13 + abstractC0283bUUU5.bj(iHm5));
                i13 = (i13 & 1) + (i13 | 1);
            }
            String string2 = cordovaPreferences3.getString(new String(iArr5, 0, i13), null);
            if (string2 != null) {
                StringBuilder sbAppend = new StringBuilder().append(userAgentString);
                int iUU10 = ZK.UU();
                short s11 = (short) ((iUU10 | 19049) & ((~iUU10) | (~19049)));
                int[] iArr6 = new int["\u0016".length()];
                Xr xr6 = new Xr("\u0016");
                int i14 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj4 = abstractC0283bUUU6.bj(iHm6);
                    int i15 = ((~i14) & s11) | ((~s11) & i14);
                    iArr6[i14] = abstractC0283bUUU6.kj((i15 & iBj4) + (i15 | iBj4));
                    int i16 = 1;
                    while (i16 != 0) {
                        int i17 = i14 ^ i16;
                        i16 = (i14 & i16) << 1;
                        i14 = i17;
                    }
                }
                settings.setUserAgentString(sbAppend.append(new String(iArr6, 0, i14)).append(string2).toString());
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        short sUU3 = (short) (Bf.UU() ^ (-9005));
        int iUU11 = Bf.UU();
        short s12 = (short) (((~(-26585)) & iUU11) | ((~iUU11) & (-26585)));
        int[] iArr7 = new int["(4)62+%m(,1!).f\u0019\u001a*\u001e#!_s~|sur\u007f{i{otr\u0003eiameb`".length()];
        Xr xr7 = new Xr("(4)62+%m(,1!).f\u0019\u001a*\u001e#!_s~|sur\u007f{i{otr\u0003eiameb`");
        short s13 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            int i18 = (sUU3 & s13) + (sUU3 | s13);
            while (iBj5 != 0) {
                int i19 = i18 ^ iBj5;
                iBj5 = (i18 & iBj5) << 1;
                i18 = i19;
            }
            iArr7[s13] = abstractC0283bUUU7.kj(i18 - s12);
            s13 = (s13 & 1) + (s13 | 1);
        }
        intentFilter.addAction(new String(iArr7, 0, s13));
        if (this.receiver == null) {
            this.receiver = new AnonymousClass2(settings);
            this.webView.getContext().registerReceiver(this.receiver, intentFilter);
        }
        nativeToJsMessageQueue.addBridgeMode(new NativeToJsMessageQueue.OnlineEventsBridgeMode(new NativeToJsMessageQueue.OnlineEventsBridgeMode.OnlineEventsBridgeModeDelegate() { // from class: org.apache.cordova.engine.SystemWebViewEngine.1
            @Override // org.apache.cordova.NativeToJsMessageQueue.OnlineEventsBridgeMode.OnlineEventsBridgeModeDelegate
            public void runOnUiThread(Runnable runnable) {
                SystemWebViewEngine.this.f226cordova.getActivity().runOnUiThread(runnable);
            }

            @Override // org.apache.cordova.NativeToJsMessageQueue.OnlineEventsBridgeMode.OnlineEventsBridgeModeDelegate
            public void setNetworkAvailable(boolean z) {
                if (SystemWebViewEngine.this.webView != null) {
                    SystemWebViewEngine.this.webView.setNetworkAvailable(z);
                }
            }
        }));
        nativeToJsMessageQueue.addBridgeMode(new NativeToJsMessageQueue.EvalBridgeMode(this, cordovaInterface));
        CordovaBridge cordovaBridge = new CordovaBridge(pluginManager, nativeToJsMessageQueue);
        this.bridge = cordovaBridge;
        SystemWebView systemWebView2 = this.webView;
        SystemExposedJsApi systemExposedJsApi = new SystemExposedJsApi(cordovaBridge);
        int iUU12 = C0333iU.UU();
        short s14 = (short) (((~9414) & iUU12) | ((~iUU12) & 9414));
        int[] iArr8 = new int["QVcgZfnZH\\pftd".length()];
        Xr xr8 = new Xr("QVcgZfnZH\\pftd");
        int i20 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj6 = abstractC0283bUUU8.bj(iHm8);
            int i21 = s14 + s14;
            int i22 = (i21 & s14) + (i21 | s14);
            int i23 = i20;
            while (i23 != 0) {
                int i24 = i22 ^ i23;
                i23 = (i22 & i23) << 1;
                i22 = i24;
            }
            iArr8[i20] = abstractC0283bUUU8.kj(iBj6 - i22);
            i20 = (i20 & 1) + (i20 | 1);
        }
        systemWebView2.addJavascriptInterface(systemExposedJsApi, new String(iArr8, 0, i20));
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public void loadUrl(String str, boolean z) {
        this.webView.loadUrl(str);
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public void setPaused(boolean z) {
        if (z) {
            this.webView.onPause();
            this.webView.pauseTimers();
        } else {
            this.webView.onResume();
            this.webView.resumeTimers();
        }
    }

    @Override // org.apache.cordova.CordovaWebViewEngine
    public void stopLoading() {
        this.webView.stopLoading();
    }
}
