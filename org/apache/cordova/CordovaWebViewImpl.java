package org.apache.cordova;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.cordova.CordovaWebViewEngine;
import org.apache.cordova.NativeToJsMessageQueue;
import org.apache.cordova.engine.SystemWebViewEngine;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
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
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CordovaWebViewImpl implements CordovaWebView {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TAG;
    private CoreAndroid appPlugin;

    /* renamed from: cordova, reason: collision with root package name */
    private CordovaInterface f222cordova;
    protected final CordovaWebViewEngine engine;
    private boolean hasPausedEver;
    String loadedUrl;
    private View mCustomView;
    private WebChromeClient.CustomViewCallback mCustomViewCallback;
    private NativeToJsMessageQueue nativeToJsMessageQueue;
    private PluginManager pluginManager;
    private CordovaPreferences preferences;
    private CordovaResourceApi resourceApi;
    public int loadUrlTimeout = 0;
    private EngineClient engineClient = new EngineClient();
    private Set<Integer> boundKeyCodes = new HashSet();

    public class EngineClient implements CordovaWebViewEngine.Client {
        protected EngineClient() {
        }

        @Override // org.apache.cordova.CordovaWebViewEngine.Client
        public void clearLoadTimeoutTimer() {
            CordovaWebViewImpl.this.loadUrlTimeout++;
        }

        @Override // org.apache.cordova.CordovaWebViewEngine.Client
        public Boolean onDispatchKeyEvent(KeyEvent keyEvent) {
            String strUU;
            int keyCode = keyEvent.getKeyCode();
            boolean z = keyCode == 4;
            if (keyEvent.getAction() == 0) {
                if ((z && CordovaWebViewImpl.this.mCustomView != null) || CordovaWebViewImpl.this.boundKeyCodes.contains(Integer.valueOf(keyCode))) {
                    return true;
                }
                if (z) {
                    return Boolean.valueOf(CordovaWebViewImpl.this.engine.canGoBack());
                }
            } else if (keyEvent.getAction() == 1) {
                if (z && CordovaWebViewImpl.this.mCustomView != null) {
                    CordovaWebViewImpl.this.hideCustomView();
                    return true;
                }
                if (CordovaWebViewImpl.this.boundKeyCodes.contains(Integer.valueOf(keyCode))) {
                    if (keyCode == 4) {
                        strUU = C0470xS.UU("HHKTL``a]]", (short) (Bf.UU() ^ (-1711)));
                    } else if (keyCode == 82) {
                        int iUU = Xe.UU();
                        short s = (short) (((~(-20102)) & iUU) | ((~iUU) & (-20102)));
                        int iUU2 = Xe.UU();
                        strUU = LX.pU("@.\u00070,(uMW$", s, (short) (((~(-24958)) & iUU2) | ((~iUU2) & (-24958))));
                    } else if (keyCode == 84) {
                        int iUU3 = KK.UU();
                        strUU = Lq.xU("\u001a<(\u001f\u0001;O\u001cB43\n", (short) ((iUU3 | (-12050)) & ((~iUU3) | (~(-12050)))));
                    } else if (keyCode == 24) {
                        strUU = QS.PU("( \u001c$\u001b\u0012!\u001b\f\u001e\u001c\u001b\u0015\u0013", (short) (Bf.UU() ^ (-21769)));
                    } else if (keyCode != 25) {
                        strUU = null;
                    } else {
                        short sUU = (short) (KK.UU() ^ (-24797));
                        int iUU4 = KK.UU();
                        short s2 = (short) (((~(-27780)) & iUU4) | ((~iUU4) & (-27780)));
                        int[] iArr = new int["4.,6/((4=5*>>?;;".length()];
                        Xr xr = new Xr("4.,6/((4=5*>>?;;");
                        int i = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s3 = sUU;
                            int i2 = i;
                            while (i2 != 0) {
                                int i3 = s3 ^ i2;
                                i2 = (s3 & i2) << 1;
                                s3 = i3 == true ? 1 : 0;
                            }
                            iArr[i] = abstractC0283bUUU.kj((iBj - s3) - s2);
                            i++;
                        }
                        strUU = new String(iArr, 0, i);
                    }
                    if (strUU != null) {
                        CordovaWebViewImpl.this.sendJavascriptEvent(strUU);
                        return true;
                    }
                } else if (z) {
                    return Boolean.valueOf(CordovaWebViewImpl.this.engine.goBack());
                }
            }
            return null;
        }

        @Override // org.apache.cordova.CordovaWebViewEngine.Client
        public boolean onNavigationAttempt(String str) throws URISyntaxException {
            if (CordovaWebViewImpl.this.pluginManager.onOverrideUrlLoading(str)) {
                return true;
            }
            if (CordovaWebViewImpl.this.pluginManager.shouldAllowNavigation(str)) {
                return false;
            }
            if (CordovaWebViewImpl.this.pluginManager.shouldOpenExternalUrl(str).booleanValue()) {
                CordovaWebViewImpl.this.showWebPage(str, true, false, null);
                return true;
            }
            int iUU = Bf.UU();
            String str2 = ServiceConnectionC0361kT.XU("e\u0011\u0015\n\u0013\u000e\u000eJS\u001d\u001d\"#\u001a\u0014\u001f-T),\u001ae -\u001d*#g_/#9-,';188j@<m=??~4@AEN==y0.)\u0018~", (short) (((~(-14481)) & iUU) | ((~iUU) & (-14481))), (short) (Bf.UU() ^ (-6666))) + str;
            int iUU2 = KK.UU();
            LOG.w(TL.JU("{\u001d6N\u0010+<(\\m\u0018\u0011#,\"\\&8", (short) ((iUU2 | (-18960)) & ((~iUU2) | (~(-18960)))), (short) (KK.UU() ^ (-8437))), str2);
            return true;
        }

        @Override // org.apache.cordova.CordovaWebViewEngine.Client
        public void onPageFinishedLoading(String str) {
            int iUU = Xe.UU();
            short s = (short) ((iUU | (-53)) & ((~iUU) | (~(-53))));
            int[] iArr = new int["E\u001dL6S\u0004\u0019D\u001eeqH\u0016\u001b6".length()];
            Xr xr = new Xr("E\u001dL6S\u0004\u0019D\u001eeqH\u0016\u001b6");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i % C0495yd.UU.length];
                short s3 = s;
                int i2 = i;
                while (i2 != 0) {
                    int i3 = s3 ^ i2;
                    i2 = (s3 & i2) << 1;
                    s3 = i3 == true ? 1 : 0;
                }
                iArr[i] = abstractC0283bUUU.kj(iBj - (((~s3) & s2) | ((~s2) & s3)));
                i++;
            }
            String str2 = new String(iArr, 0, i) + str + ServiceConnectionC0361kT.gU("\u0011", (short) (C0478xe.UU() ^ (-20192)));
            int iUU2 = GZ.UU();
            short s4 = (short) ((iUU2 | 12396) & ((~iUU2) | (~12396)));
            int[] iArr2 = new int["\n57(28\"\u0017$ \u0013% 1\u0002%'\"".length()];
            Xr xr2 = new Xr("\n57(28\"\u0017$ \u0013% 1\u0002%'\"");
            short s5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s6 = s4;
                int i4 = s4;
                while (i4 != 0) {
                    int i5 = s6 ^ i4;
                    i4 = (s6 & i4) << 1;
                    s6 = i5 == true ? 1 : 0;
                }
                int i6 = s6 + s5;
                while (iBj2 != 0) {
                    int i7 = i6 ^ iBj2;
                    iBj2 = (i6 & iBj2) << 1;
                    i6 = i7;
                }
                iArr2[s5] = abstractC0283bUUU2.kj(i6);
                int i8 = 1;
                while (i8 != 0) {
                    int i9 = s5 ^ i8;
                    i8 = (s5 & i8) << 1;
                    s5 = i9 == true ? 1 : 0;
                }
            }
            LOG.d(new String(iArr2, 0, s5), str2);
            clearLoadTimeoutTimer();
            CordovaWebViewImpl.this.pluginManager.postMessage(C0300eb.QU("YY<NUT6ZPLWMKK", (short) (Bf.UU() ^ (-19336))), str);
            if (CordovaWebViewImpl.this.engine.getView().getVisibility() != 0) {
                new Thread(new Runnable() { // from class: org.apache.cordova.CordovaWebViewImpl.EngineClient.1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
                    /* JADX WARN: Type inference failed for: r0v33, types: [int] */
                    @Override // java.lang.Runnable
                    public void run() throws InterruptedException {
                        try {
                            Thread.sleep(2000L);
                            if (CordovaWebViewImpl.this.f222cordova.getActivity() != null) {
                                CordovaWebViewImpl.this.f222cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.CordovaWebViewImpl.EngineClient.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        PluginManager pluginManager = CordovaWebViewImpl.this.pluginManager;
                                        int iUU3 = Bf.UU();
                                        String strUU = C0470xS.UU("omgmnft", (short) (((~(-10449)) & iUU3) | ((~iUU3) & (-10449))));
                                        int iUU4 = C0333iU.UU();
                                        pluginManager.postMessage(strUU, ServiceConnectionC0361kT.XU(",.*,", (short) ((iUU4 | 19510) & ((~iUU4) | (~19510))), (short) (C0333iU.UU() ^ 16704)));
                                    }
                                });
                            } else {
                                int iUU3 = KK.UU();
                                short s7 = (short) (((~(-11043)) & iUU3) | ((~iUU3) & (-11043)));
                                int iUU4 = KK.UU();
                                short s8 = (short) (((~(-19760)) & iUU4) | ((~iUU4) & (-19760)));
                                int[] iArr3 = new int["\u001f\u0015|=1~V\u0013\u0006P+\u0007Q(hU;\u0005".length()];
                                Xr xr3 = new Xr("\u001f\u0015|=1~V\u0013\u0006P+\u0007Q(hU;\u0005");
                                short s9 = 0;
                                while (xr3.zm()) {
                                    int iHm3 = xr3.hm();
                                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                                    int i10 = s9 * s8;
                                    int i11 = (i10 | s7) & ((~i10) | (~s7));
                                    while (iBj3 != 0) {
                                        int i12 = i11 ^ iBj3;
                                        iBj3 = (i11 & iBj3) << 1;
                                        i11 = i12;
                                    }
                                    iArr3[s9] = abstractC0283bUUU3.kj(i11);
                                    s9 = (s9 & 1) + (s9 | 1);
                                }
                                String str3 = new String(iArr3, 0, s9);
                                short sUU = (short) (ZK.UU() ^ 24470);
                                int[] iArr4 = new int["nE8\f\u0004/}-#Ud\u007f9.5`-\u007fCqD-&/4kO=<t\u001aw".length()];
                                Xr xr4 = new Xr("nE8\f\u0004/}-#Ud\u007f9.5`-\u007fCqD-&/4kO=<t\u001aw");
                                short s10 = 0;
                                while (xr4.zm()) {
                                    int iHm4 = xr4.hm();
                                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                                    short s11 = C0495yd.UU[s10 % C0495yd.UU.length];
                                    int i13 = sUU + s10;
                                    iArr4[s10] = abstractC0283bUUU4.kj(iBj4 - ((s11 | i13) & ((~s11) | (~i13))));
                                    s10 = (s10 & 1) + (s10 | 1);
                                }
                                LOG.d(str3, new String(iArr4, 0, s10));
                            }
                        } catch (InterruptedException unused) {
                        }
                    }
                }).start();
            }
            int iUU3 = C0478xe.UU();
            short s7 = (short) ((iUU3 | (-20036)) & ((~iUU3) | (~(-20036))));
            int iUU4 = C0478xe.UU();
            if (str.equals(C0290cX.uU("EEQVT\u0019@I=IE", s7, (short) (((~(-12678)) & iUU4) | ((~iUU4) & (-12678)))))) {
                PluginManager pluginManager = CordovaWebViewImpl.this.pluginManager;
                int iUU5 = Bf.UU();
                short s8 = (short) (((~(-24341)) & iUU5) | ((~iUU5) & (-24341)));
                int[] iArr3 = new int["4H:F".length()];
                Xr xr3 = new Xr("4H:F");
                short s9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s10 = s8;
                    int i10 = s8;
                    while (i10 != 0) {
                        int i11 = s10 ^ i10;
                        i10 = (s10 & i10) << 1;
                        s10 = i11 == true ? 1 : 0;
                    }
                    int i12 = s8;
                    while (i12 != 0) {
                        int i13 = s10 ^ i12;
                        i12 = (s10 & i12) << 1;
                        s10 = i13 == true ? 1 : 0;
                    }
                    iArr3[s9] = abstractC0283bUUU3.kj(iBj3 - ((s10 & s9) + (s10 | s9)));
                    int i14 = 1;
                    while (i14 != 0) {
                        int i15 = s9 ^ i14;
                        i14 = (s9 & i14) << 1;
                        s9 = i15 == true ? 1 : 0;
                    }
                }
                pluginManager.postMessage(new String(iArr3, 0, s9), null);
            }
        }

        @Override // org.apache.cordova.CordovaWebViewEngine.Client
        public void onPageStarted(String str) {
            int iUU = ZK.UU();
            short s = (short) ((iUU | 25442) & ((~iUU) | (~25442)));
            int iUU2 = ZK.UU();
            StringBuilder sbAppend = new StringBuilder(C0388nq.GU("31\u0012\"'$\u0002& \t\u001b/!\u001e\u0017)\u0019Z", s, (short) (((~3233) & iUU2) | ((~iUU2) & 3233)))).append(str);
            int iUU3 = GZ.UU();
            String string = sbAppend.append(C0470xS.bU("<", (short) ((iUU3 | 5312) & ((~iUU3) | (~5312))))).toString();
            int iUU4 = GZ.UU();
            short s2 = (short) ((iUU4 | 9826) & ((~iUU4) | (~9826)));
            short sUU = (short) (GZ.UU() ^ 22949);
            int[] iArr = new int["=E,^\t\nNq UyTLij,*1".length()];
            Xr xr = new Xr("=E,^\t\nNq UyTLij,*1");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                int i = (s2 & s2) + (s2 | s2) + (s3 * sUU);
                int i2 = ((~i) & s4) | ((~s4) & i);
                while (iBj != 0) {
                    int i3 = i2 ^ iBj;
                    iBj = (i2 & iBj) << 1;
                    i2 = i3;
                }
                iArr[s3] = abstractC0283bUUU.kj(i2);
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = s3 ^ i4;
                    i4 = (s3 & i4) << 1;
                    s3 = i5 == true ? 1 : 0;
                }
            }
            LOG.d(new String(iArr, 0, s3), string);
            CordovaWebViewImpl.this.boundKeyCodes.clear();
            PluginManager pluginManager = CordovaWebViewImpl.this.pluginManager;
            synchronized (pluginManager.pluginMap) {
                for (CordovaPlugin cordovaPlugin : pluginManager.pluginMap.values()) {
                    if (cordovaPlugin != null) {
                        cordovaPlugin.onReset();
                    }
                }
            }
            PluginManager pluginManager2 = CordovaWebViewImpl.this.pluginManager;
            int iUU5 = C0478xe.UU();
            pluginManager2.postMessage(uq.vU("ppSelkZ|j|\u007fqq", (short) (((~(-26297)) & iUU5) | ((~iUU5) & (-26297)))), str);
        }

        @Override // org.apache.cordova.CordovaWebViewEngine.Client
        public void onReceivedError(int i, String str, String str2) throws JSONException {
            clearLoadTimeoutTimer();
            JSONObject jSONObject = new JSONObject();
            short sUU = (short) (C0333iU.UU() ^ 30927);
            int iUU = C0333iU.UU();
            short s = (short) (((~24675) & iUU) | ((~iUU) & 24675));
            int[] iArr = new int["(Ps\u00168)v\u000f3".length()];
            Xr xr = new Xr("(Ps\u00168)v\u000f3");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i3 = i2 * s;
                iArr[i2] = abstractC0283bUUU.kj(iBj - (((~sUU) & i3) | ((~i3) & sUU)));
                i2++;
            }
            try {
                jSONObject.put(new String(iArr, 0, i2), i);
                short sUU2 = (short) (C0333iU.UU() ^ 19506);
                int iUU2 = C0333iU.UU();
                jSONObject.put(C0368kv.BU("\u0003\u0005\u0014\u0005\u0015\r\u0015\u001a\u0010\u0017\u0017", sUU2, (short) ((iUU2 | 13613) & ((~iUU2) | (~13613)))), str);
                short sUU3 = (short) (C0478xe.UU() ^ (-29182));
                int[] iArr2 = new int["-)\"".length()];
                Xr xr2 = new Xr("-)\"");
                int i4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int i5 = (sUU3 & sUU3) + (sUU3 | sUU3);
                    iArr2[i4] = abstractC0283bUUU2.kj((i5 & sUU3) + (i5 | sUU3) + i4 + abstractC0283bUUU2.bj(iHm2));
                    i4 = (i4 & 1) + (i4 | 1);
                }
                jSONObject.put(new String(iArr2, 0, i4), str2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            PluginManager pluginManager = CordovaWebViewImpl.this.pluginManager;
            int iUU3 = ZK.UU();
            pluginManager.postMessage(Lq.xU("3k=0f.^j1\u0004fm9,3", (short) (((~9519) & iUU3) | ((~iUU3) & 9519))), jSONObject);
        }
    }

    public static class WrapperView extends FrameLayout {
        private final CordovaWebViewEngine engine;

        public WrapperView(Context context, CordovaWebViewEngine cordovaWebViewEngine) {
            super(context);
            this.engine = cordovaWebViewEngine;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            boolean zDispatchKeyEvent = this.engine.getView().dispatchKeyEvent(keyEvent);
            return !zDispatchKeyEvent ? super.dispatchKeyEvent(keyEvent) : zDispatchKeyEvent;
        }
    }

    static {
        short sUU = (short) (ZK.UU() ^ 2064);
        int iUU = ZK.UU();
        TAG = LX.pU("B4HB;\u0002!X~\b\u000fj\u0016pT'\u000f\u0016", sUU, (short) ((iUU | 10548) & ((~iUU) | (~10548))));
    }

    public CordovaWebViewImpl(CordovaWebViewEngine cordovaWebViewEngine) {
        this.engine = cordovaWebViewEngine;
    }

    static /* synthetic */ int access$108(CordovaWebViewImpl cordovaWebViewImpl) {
        int i = cordovaWebViewImpl.loadUrlTimeout;
        int i2 = 1;
        int i3 = i;
        while (i2 != 0) {
            int i4 = i3 ^ i2;
            i2 = (i3 & i2) << 1;
            i3 = i4;
        }
        cordovaWebViewImpl.loadUrlTimeout = i3;
        return i;
    }

    public static CordovaWebViewEngine createEngine(Context context, CordovaPreferences cordovaPreferences) {
        String canonicalName = SystemWebViewEngine.class.getCanonicalName();
        short sUU = (short) (C0478xe.UU() ^ (-29517));
        int[] iArr = new int["B1/D85H".length()];
        Xr xr = new Xr("B1/D85H");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (sUU + s));
            int i = 1;
            while (i != 0) {
                int i2 = s ^ i;
                i = (s & i) << 1;
                s = i2 == true ? 1 : 0;
            }
        }
        try {
            return (CordovaWebViewEngine) Class.forName(cordovaPreferences.getString(new String(iArr, 0, s), canonicalName)).getConstructor(Context.class, CordovaPreferences.class).newInstance(context, cordovaPreferences);
        } catch (Exception e) {
            short sUU2 = (short) (qd.UU() ^ (-23));
            int iUU = qd.UU();
            short s2 = (short) (((~(-18370)) & iUU) | ((~iUU) & (-18370)));
            int[] iArr2 = new int["\u0007#,0**f<8i.>2/C5pI86K?<O\u0007y".length()];
            Xr xr2 = new Xr("\u0007#,0**f<8i.>2/C5pI86K?<O\u0007y");
            int i3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i3] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((sUU2 & i3) + (sUU2 | i3))) + s2);
                i3++;
            }
            throw new RuntimeException(new String(iArr2, 0, i3), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendJavascriptEvent(String str) {
        if (this.appPlugin == null) {
            PluginManager pluginManager = this.pluginManager;
            int iUU = C0478xe.UU();
            this.appPlugin = (CoreAndroid) pluginManager.getPlugin(TL.JU("\f@<W,Zp{\u001a\u0014\b", (short) ((iUU | (-30923)) & ((~iUU) | (~(-30923)))), (short) (C0478xe.UU() ^ (-3087))));
        }
        CoreAndroid coreAndroid = this.appPlugin;
        if (coreAndroid != null) {
            coreAndroid.fireJavascriptEvent(str);
            return;
        }
        int iUU2 = Bf.UU();
        String strVU = C0520zr.VU("g[|\u0012\u0006H\u000bx4pNwEe'dC1", (short) (((~(-3063)) & iUU2) | ((~iUU2) & (-3063))));
        short sUU = (short) (ZK.UU() ^ 14882);
        int[] iArr = new int[" 8**3+d82a')1#\\!1\u001f',V-\u001e(\u001b!&$N\u0013%\u0015\u001e\u001e\u0012\u0016\u000eE\u0015\u0010\u0018\t\n\u000e".length()];
        Xr xr = new Xr(" 8**3+d82a')1#\\!1\u001f',V-\u001e(\u001b!&$N\u0013%\u0015\u001e\u001e\u0012\u0016\u000eE\u0015\u0010\u0018\t\n\u000e");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = sUU + i;
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            i++;
        }
        LOG.w(strVU, new String(iArr, 0, i));
    }

    @Override // org.apache.cordova.CordovaWebView
    public boolean backHistory() {
        return this.engine.goBack();
    }

    @Override // org.apache.cordova.CordovaWebView
    public boolean canGoBack() {
        return this.engine.canGoBack();
    }

    @Override // org.apache.cordova.CordovaWebView
    public void clearCache() {
        this.engine.clearCache();
    }

    @Override // org.apache.cordova.CordovaWebView
    @Deprecated
    public void clearCache(boolean z) {
        this.engine.clearCache();
    }

    @Override // org.apache.cordova.CordovaWebView
    public void clearHistory() {
        this.engine.clearHistory();
    }

    @Override // org.apache.cordova.CordovaWebView
    public Context getContext() {
        return this.engine.getView().getContext();
    }

    @Override // org.apache.cordova.CordovaWebView
    public ICordovaCookieManager getCookieManager() {
        return this.engine.getCookieManager();
    }

    @Override // org.apache.cordova.CordovaWebView
    public CordovaWebViewEngine getEngine() {
        return this.engine;
    }

    @Override // org.apache.cordova.CordovaWebView
    public PluginManager getPluginManager() {
        return this.pluginManager;
    }

    @Override // org.apache.cordova.CordovaWebView
    public CordovaPreferences getPreferences() {
        return this.preferences;
    }

    @Override // org.apache.cordova.CordovaWebView
    public CordovaResourceApi getResourceApi() {
        return this.resourceApi;
    }

    @Override // org.apache.cordova.CordovaWebView
    public String getUrl() {
        return this.engine.getUrl();
    }

    @Override // org.apache.cordova.CordovaWebView
    public View getView() {
        return this.engine.getView();
    }

    @Override // org.apache.cordova.CordovaWebView
    public void handleDestroy() {
        if (isInitialized()) {
            int i = this.loadUrlTimeout;
            this.loadUrlTimeout = (i & 1) + (i | 1);
            this.pluginManager.onDestroy();
            int iUU = Bf.UU();
            short s = (short) ((iUU | (-31103)) & ((~iUU) | (~(-31103))));
            int[] iArr = new int["QQ]b`%LUIUQ".length()];
            Xr xr = new Xr("QQ]b`%LUIUQ");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i3 = s;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
                iArr[i2] = abstractC0283bUUU.kj((s2 & i2) + (s2 | i2) + iBj);
                i2++;
            }
            loadUrl(new String(iArr, 0, i2));
            this.engine.destroy();
            hideCustomView();
        }
    }

    @Override // org.apache.cordova.CordovaWebView
    public void handlePause(boolean z) {
        if (isInitialized()) {
            this.hasPausedEver = true;
            this.pluginManager.onPause(z);
            int iUU = ZK.UU();
            short s = (short) ((iUU | 27242) & ((~iUU) | (~27242)));
            int[] iArr = new int["#\u0015*)\u001c".length()];
            Xr xr = new Xr("#\u0015*)\u001c");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj((((~i) & s) | ((~s) & i)) + abstractC0283bUUU.bj(iHm));
                i = (i & 1) + (i | 1);
            }
            sendJavascriptEvent(new String(iArr, 0, i));
            if (z) {
                return;
            }
            this.engine.setPaused(true);
        }
    }

    @Override // org.apache.cordova.CordovaWebView
    public void handleResume(boolean z) {
        if (isInitialized()) {
            this.engine.setPaused(false);
            PluginManager pluginManager = this.pluginManager;
            synchronized (pluginManager.pluginMap) {
                for (CordovaPlugin cordovaPlugin : pluginManager.pluginMap.values()) {
                    if (cordovaPlugin != null) {
                        cordovaPlugin.onResume(z);
                    }
                }
            }
            if (this.hasPausedEver) {
                int iUU = KK.UU();
                short s = (short) ((iUU | (-28706)) & ((~iUU) | (~(-28706))));
                int iUU2 = KK.UU();
                sendJavascriptEvent(C0290cX.uU(">0=>5,", s, (short) (((~(-31496)) & iUU2) | ((~iUU2) & (-31496)))));
            }
        }
    }

    @Override // org.apache.cordova.CordovaWebView
    public void handleStart() {
        if (isInitialized()) {
            PluginManager pluginManager = this.pluginManager;
            synchronized (pluginManager.pluginMap) {
                Iterator<CordovaPlugin> it2 = pluginManager.pluginMap.values().iterator();
                while (it2.hasNext()) {
                    if (it2.next() != null) {
                    }
                }
            }
        }
    }

    @Override // org.apache.cordova.CordovaWebView
    public void handleStop() {
        if (isInitialized()) {
            PluginManager pluginManager = this.pluginManager;
            synchronized (pluginManager.pluginMap) {
                Iterator<CordovaPlugin> it2 = pluginManager.pluginMap.values().iterator();
                while (it2.hasNext()) {
                    if (it2.next() != null) {
                    }
                }
            }
        }
    }

    @Override // org.apache.cordova.CordovaWebView
    @Deprecated
    public void hideCustomView() {
        if (this.mCustomView == null) {
            return;
        }
        int iUU = GZ.UU();
        short s = (short) ((iUU | 31179) & ((~iUU) | (~31179)));
        int[] iArr = new int["z(,\u001f+3\u001f\u0016%#\u0018,)<\u000f485".length()];
        Xr xr = new Xr("z(,\u001f+3\u001f\u0016%#\u0018,)<\u000f485");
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
            int i4 = s;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - ((s2 & i) + (s2 | i)));
            i++;
        }
        String str = new String(iArr, 0, i);
        short sUU = (short) (C0478xe.UU() ^ (-22557));
        int iUU2 = C0478xe.UU();
        LOG.d(str, C0388nq.GU("Wwquyq)K|yysp\"Widu", sUU, (short) ((iUU2 | (-21527)) & ((~iUU2) | (~(-21527))))));
        this.mCustomView.setVisibility(8);
        ((ViewGroup) this.engine.getView().getParent()).removeView(this.mCustomView);
        this.mCustomView = null;
        this.mCustomViewCallback.onCustomViewHidden();
        this.engine.getView().setVisibility(0);
        this.engine.getView().requestFocus();
    }

    public void init(CordovaInterface cordovaInterface) {
        init(cordovaInterface, new ArrayList(), new CordovaPreferences());
    }

    @Override // org.apache.cordova.CordovaWebView
    public void init(CordovaInterface cordovaInterface, List<PluginEntry> list, CordovaPreferences cordovaPreferences) {
        if (this.f222cordova != null) {
            throw new IllegalStateException();
        }
        this.f222cordova = cordovaInterface;
        this.preferences = cordovaPreferences;
        this.pluginManager = new PluginManager(this, this.f222cordova, list);
        this.resourceApi = new CordovaResourceApi(this.engine.getView().getContext(), this.pluginManager);
        NativeToJsMessageQueue nativeToJsMessageQueue = new NativeToJsMessageQueue();
        this.nativeToJsMessageQueue = nativeToJsMessageQueue;
        nativeToJsMessageQueue.addBridgeMode(new NativeToJsMessageQueue.NoOpBridgeMode());
        this.nativeToJsMessageQueue.addBridgeMode(new NativeToJsMessageQueue.LoadUrlBridgeMode(this.engine, cordovaInterface));
        if (cordovaPreferences.getBoolean(C0470xS.bU("\u00106A0<=AJ#K;IK<LJHI", (short) (C0333iU.UU() ^ 26955)), false)) {
            this.engine.getView().setOverScrollMode(2);
        }
        this.engine.init(this, cordovaInterface, this.engineClient, this.resourceApi, this.pluginManager, this.nativeToJsMessageQueue);
        PluginManager pluginManager = this.pluginManager;
        short sUU = (short) (qd.UU() ^ (-21028));
        int iUU = qd.UU();
        String strJU = XW.jU("5)4B\u0019o\u0015H'nA", sUU, (short) ((iUU | (-5659)) & ((~iUU) | (~(-5659)))));
        short sUU2 = (short) (ZK.UU() ^ 3635);
        int[] iArr = new int["[_Q\u0019IYGJLJ\u0010FOSBNR>\b\u001eGK;\u0018B9DB95".length()];
        Xr xr = new Xr("[_Q\u0019IYGJLJ\u0010FOSBNR>\b\u001eGK;\u0018B9DB95");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (sUU2 ^ i));
            i++;
        }
        pluginManager.addService(new PluginEntry(strJU, new String(iArr, 0, i), false));
        this.pluginManager.init();
    }

    @Override // org.apache.cordova.CordovaWebView
    public boolean isButtonPlumbedToJs(int i) {
        return this.boundKeyCodes.contains(Integer.valueOf(i));
    }

    @Override // org.apache.cordova.CordovaWebView
    @Deprecated
    public boolean isCustomViewShowing() {
        return this.mCustomView != null;
    }

    @Override // org.apache.cordova.CordovaWebView
    public boolean isInitialized() {
        return this.f222cordova != null;
    }

    @Override // org.apache.cordova.CordovaWebView
    public void loadUrl(String str) {
        loadUrlIntoView(str, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v80, types: [int] */
    @Override // org.apache.cordova.CordovaWebView
    public void loadUrlIntoView(final String str, boolean z) {
        int iUU = C0333iU.UU();
        StringBuilder sbAppend = new StringBuilder(LK.qU("\u0004\u0012'\u0017hy\u0001\u0012\u000e9H\u0012", (short) ((iUU | 21399) & ((~iUU) | (~21399))), (short) (C0333iU.UU() ^ 10238))).append(str);
        int iUU2 = Xe.UU();
        short s = (short) (((~(-17319)) & iUU2) | ((~iUU2) & (-17319)));
        int iUU3 = Xe.UU();
        short s2 = (short) ((iUU3 | (-4828)) & ((~iUU3) | (~(-4828))));
        int[] iArr = new int["b".length()];
        Xr xr = new Xr("b");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + s3)) - s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        String string = sbAppend.append(new String(iArr, 0, s3)).toString();
        int iUU4 = Xe.UU();
        String strPU = QS.PU("Bmo`jpZO\\XK]Xi:]_Z", (short) (((~(-25340)) & iUU4) | ((~iUU4) & (-25340))));
        LOG.d(strPU, string);
        int iUU5 = ZK.UU();
        short s4 = (short) (((~12657) & iUU5) | ((~iUU5) & 12657));
        int[] iArr2 = new int["A\u00130STGQE\u0019\t\u0002".length()];
        Xr xr2 = new Xr("A\u00130STGQE\u0019\t\u0002");
        int i = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s5 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = s4 + s4;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            int i5 = (s5 | i2) & ((~s5) | (~i2));
            iArr2[i] = abstractC0283bUUU2.kj((i5 & iBj) + (i5 | iBj));
            i = (i & 1) + (i | 1);
        }
        if (!str.equals(new String(iArr2, 0, i))) {
            int iUU6 = C0333iU.UU();
            short s6 = (short) (((~29521) & iUU6) | ((~iUU6) & 29521));
            int iUU7 = C0333iU.UU();
            if (!str.startsWith(LX.pU("2QT.\u000fL\u0004\u0006S\u0005*", s6, (short) (((~4706) & iUU7) | ((~iUU7) & 4706))))) {
                final boolean z2 = z || this.loadedUrl == null;
                if (z2) {
                    if (this.loadedUrl != null) {
                        this.appPlugin = null;
                        this.pluginManager.init();
                    }
                    this.loadedUrl = str;
                }
                final int i6 = this.loadUrlTimeout;
                CordovaPreferences cordovaPreferences = this.preferences;
                int iUU8 = KK.UU();
                short s7 = (short) (((~(-24138)) & iUU8) | ((~iUU8) & (-24138)));
                int[] iArr3 = new int["2VIM?]XAW\\U`ggJVbl]".length()];
                Xr xr3 = new Xr("2VIM?]XAW\\U`ggJVbl]");
                short s8 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[s8] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s7 & s8) + (s7 | s8)));
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = s8 ^ i7;
                        i7 = (s8 & i7) << 1;
                        s8 = i8 == true ? 1 : 0;
                    }
                }
                final int integer = cordovaPreferences.getInteger(new String(iArr3, 0, s8), 20000);
                final Runnable runnable = new Runnable() { // from class: org.apache.cordova.CordovaWebViewImpl.1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v65, types: [int] */
                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        CordovaWebViewImpl.this.stopLoading();
                        short sUU = (short) (Xe.UU() ^ (-18134));
                        int iUU9 = Xe.UU();
                        String strGU = C0388nq.GU("\u0011<>/9?)\u001e+'\u001a,'8\t,.)", sUU, (short) ((iUU9 | (-8649)) & ((~iUU9) | (~(-8649)))));
                        int iUU10 = qd.UU();
                        LOG.e(strGU, C0470xS.bU("l\u001a\u001e\u0011\u001d%\u0011\b\u0017\u0015\n\u001e\u001b.qX\u000e\u0004\t\u0002\r\u0014\u0014`\u0007\u0015\u0016\u0014\u0018g", (short) (((~(-29615)) & iUU10) | ((~iUU10) & (-29615)))));
                        JSONObject jSONObject = new JSONObject();
                        short sUU2 = (short) (Xe.UU() ^ (-1978));
                        int iUU11 = Xe.UU();
                        try {
                            jSONObject.put(XW.jU("NM\u0001(3d/H9", sUU2, (short) (((~(-19300)) & iUU11) | ((~iUU11) & (-19300)))), -6);
                            int iUU12 = GZ.UU();
                            short s9 = (short) (((~11529) & iUU12) | ((~iUU12) & 11529));
                            int[] iArr4 = new int["79D5IAEJDKG".length()];
                            Xr xr4 = new Xr("79D5IAEJDKG");
                            int i9 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                iArr4[i9] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((~i9) & s9) | ((~s9) & i9)));
                                i9 = (i9 & 1) + (i9 | 1);
                            }
                            String str2 = new String(iArr4, 0, i9);
                            int iUU13 = ZK.UU();
                            short s10 = (short) ((iUU13 | 10092) & ((~iUU13) | (~10092)));
                            int iUU14 = ZK.UU();
                            short s11 = (short) ((iUU14 | 22717) & ((~iUU14) | (~22717)));
                            int[] iArr5 = new int["5;'S\b\u0004scK;;\"\u0019\b*nZ|@&\u0014>\u0003dbX65S\u001buw\u0015\\D;.\f|nm_AB*[".length()];
                            Xr xr5 = new Xr("5;'S\b\u0004scK;;\"\u0019\b*nZ|@&\u0014>\u0003dbX65S\u001buw\u0015\\D;.\f|nm_AB*[");
                            short s12 = 0;
                            while (xr5.zm()) {
                                int iHm5 = xr5.hm();
                                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                int iBj2 = abstractC0283bUUU5.bj(iHm5);
                                int i10 = s12 * s11;
                                iArr5[s12] = abstractC0283bUUU5.kj(iBj2 - (((~s10) & i10) | ((~i10) & s10)));
                                s12 = (s12 & 1) + (s12 | 1);
                            }
                            jSONObject.put(str2, new String(iArr5, 0, s12));
                            int iUU15 = Xe.UU();
                            short s13 = (short) ((iUU15 | (-12819)) & ((~iUU15) | (~(-12819))));
                            int iUU16 = Xe.UU();
                            short s14 = (short) (((~(-20879)) & iUU16) | ((~iUU16) & (-20879)));
                            int[] iArr6 = new int["jhc".length()];
                            Xr xr6 = new Xr("jhc");
                            int i11 = 0;
                            while (xr6.zm()) {
                                int iHm6 = xr6.hm();
                                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                int iBj3 = abstractC0283bUUU6.bj(iHm6);
                                short s15 = s13;
                                int i12 = i11;
                                while (i12 != 0) {
                                    int i13 = s15 ^ i12;
                                    i12 = (s15 & i12) << 1;
                                    s15 = i13 == true ? 1 : 0;
                                }
                                iArr6[i11] = abstractC0283bUUU6.kj((iBj3 - s15) - s14);
                                int i14 = 1;
                                while (i14 != 0) {
                                    int i15 = i11 ^ i14;
                                    i14 = (i11 & i14) << 1;
                                    i11 = i15;
                                }
                            }
                            jSONObject.put(new String(iArr6, 0, i11), str);
                        } catch (JSONException unused) {
                        }
                        PluginManager pluginManager = CordovaWebViewImpl.this.pluginManager;
                        int iUU17 = C0333iU.UU();
                        short s16 = (short) (((~21920) & iUU17) | ((~iUU17) & 21920));
                        int[] iArr7 = new int["97\u001a,)*-9'%\u000510,.".length()];
                        Xr xr7 = new Xr("97\u001a,)*-9'%\u000510,.");
                        int i16 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            int iBj4 = abstractC0283bUUU7.bj(iHm7);
                            int i17 = s16 + s16;
                            int i18 = (i17 & s16) + (i17 | s16);
                            int i19 = (i18 & i16) + (i18 | i16);
                            while (iBj4 != 0) {
                                int i20 = i19 ^ iBj4;
                                iBj4 = (i19 & iBj4) << 1;
                                i19 = i20;
                            }
                            iArr7[i16] = abstractC0283bUUU7.kj(i19);
                            int i21 = 1;
                            while (i21 != 0) {
                                int i22 = i16 ^ i21;
                                i21 = (i16 & i21) << 1;
                                i16 = i22;
                            }
                        }
                        pluginManager.postMessage(new String(iArr7, 0, i16), jSONObject);
                    }
                };
                final Runnable runnable2 = new Runnable() { // from class: org.apache.cordova.CordovaWebViewImpl.2
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            synchronized (this) {
                                wait(integer);
                            }
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        if (CordovaWebViewImpl.this.loadUrlTimeout == i6 && CordovaWebViewImpl.this.f222cordova.getActivity() != null) {
                            CordovaWebViewImpl.this.f222cordova.getActivity().runOnUiThread(runnable);
                            return;
                        }
                        if (CordovaWebViewImpl.this.f222cordova.getActivity() == null) {
                            int iUU9 = qd.UU();
                            String strXU = Lq.xU("\u0001]\u0003\u0019s/qh\u0019V@}(<}H\u007f\u0012", (short) ((iUU9 | (-29814)) & ((~iUU9) | (~(-29814)))));
                            short sUU = (short) (ZK.UU() ^ 20732);
                            short sUU2 = (short) (ZK.UU() ^ 28408);
                            int[] iArr4 = new int["\u0006_ Zrn5~*\u007fTJ.N\u00039\u0003\u0005\tFvFtGy\u0019b\u001a|6\"g".length()];
                            Xr xr4 = new Xr("\u0006_ Zrn5~*\u007fTJ.N\u00039\u0003\u0005\tFvFtGy\u0019b\u001a|6\"g");
                            short s9 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                int iBj2 = abstractC0283bUUU4.bj(iHm4);
                                short s10 = C0495yd.UU[s9 % C0495yd.UU.length];
                                int i9 = s9 * sUU2;
                                int i10 = (i9 & sUU) + (i9 | sUU);
                                iArr4[s9] = abstractC0283bUUU4.kj(iBj2 - (((~i10) & s10) | ((~s10) & i10)));
                                s9 = (s9 & 1) + (s9 | 1);
                            }
                            LOG.d(strXU, new String(iArr4, 0, s9));
                        }
                    }
                };
                if (this.f222cordova.getActivity() != null) {
                    this.f222cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.CordovaWebViewImpl.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (integer > 0) {
                                CordovaWebViewImpl.this.f222cordova.getThreadPool().execute(runnable2);
                            }
                            CordovaWebViewImpl.this.engine.loadUrl(str, z2);
                        }
                    });
                    return;
                }
                int iUU9 = qd.UU();
                short s9 = (short) (((~(-12787)) & iUU9) | ((~iUU9) & (-12787)));
                int iUU10 = qd.UU();
                LOG.d(strPU, ServiceConnectionC0361kT.XU("p\u001e\"\u0015!)\u0015T\u0017\u001a,\"0$06]#/&5b24:f-A3>@z", s9, (short) (((~(-23536)) & iUU10) | ((~iUU10) & (-23536)))));
                return;
            }
        }
        this.engine.loadUrl(str, false);
    }

    @Override // org.apache.cordova.CordovaWebView
    public void onNewIntent(Intent intent) {
        PluginManager pluginManager = this.pluginManager;
        if (pluginManager != null) {
            synchronized (pluginManager.pluginMap) {
                for (CordovaPlugin cordovaPlugin : pluginManager.pluginMap.values()) {
                    if (cordovaPlugin != null) {
                        cordovaPlugin.onNewIntent(intent);
                    }
                }
            }
        }
    }

    @Override // org.apache.cordova.CordovaWebView
    public Object postMessage(String str, Object obj) {
        return this.pluginManager.postMessage(str, obj);
    }

    @Override // org.apache.cordova.CordovaWebView
    @Deprecated
    public void sendJavascript(String str) {
        this.nativeToJsMessageQueue.addJavaScript(str);
    }

    @Override // org.apache.cordova.CordovaWebView
    public void sendPluginResult(PluginResult pluginResult, String str) {
        this.nativeToJsMessageQueue.addPluginResult(pluginResult, str);
    }

    @Override // org.apache.cordova.CordovaWebView
    public void setButtonPlumbedToJs(int i, boolean z) {
        if (i != 4 && i != 82 && i != 24 && i != 25) {
            int iUU = C0333iU.UU();
            short s = (short) (((~10051) & iUU) | ((~iUU) & 10051));
            int iUU2 = C0333iU.UU();
            throw new IllegalArgumentException(TL.JU("\u0005\t\u0015\u0002\u0004.5 ,CMqDh\u0003Xl\b\u0014O@", s, (short) ((iUU2 | 12404) & ((~iUU2) | (~12404)))) + i);
        }
        if (z) {
            this.boundKeyCodes.add(Integer.valueOf(i));
        } else {
            this.boundKeyCodes.remove(Integer.valueOf(i));
        }
    }

    @Override // org.apache.cordova.CordovaWebView
    @Deprecated
    public void showCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        int iUU = C0478xe.UU();
        LOG.d(C0520zr.VU("osB\u0012\u0004.;f\u001a\u0019\r\u007f-3nrQI", (short) ((iUU | (-32091)) & ((~iUU) | (~(-32091))))), ServiceConnectionC0361kT.gU("\u001c\u0010\u0016\u001d\u000e\u0012\nAc\u0015\u0012\u0012\f\t:o\u0002|\u000e", (short) (Xe.UU() ^ (-9967))));
        if (this.mCustomView != null) {
            customViewCallback.onCustomViewHidden();
            return;
        }
        WrapperView wrapperView = new WrapperView(getContext(), this.engine);
        wrapperView.addView(view);
        this.mCustomView = wrapperView;
        this.mCustomViewCallback = customViewCallback;
        ViewGroup viewGroup = (ViewGroup) this.engine.getView().getParent();
        viewGroup.addView(wrapperView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.engine.getView().setVisibility(8);
        viewGroup.setVisibility(0);
        viewGroup.bringToFront();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [int] */
    /* JADX WARN: Type inference failed for: r0v56, types: [int] */
    @Override // org.apache.cordova.CordovaWebView
    public void showWebPage(String str, boolean z, boolean z2, Map<String, Object> map) throws URISyntaxException {
        Intent intent;
        short sUU = (short) (ZK.UU() ^ 32469);
        int[] iArr = new int["\u001d!&\u0016\u001e#g[Z".length()];
        Xr xr = new Xr("\u001d!&\u0016\u001e#g[Z");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = sUU + sUU;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i ^ i5;
                i5 = (i & i5) << 1;
                i = i6;
            }
        }
        String str2 = new String(iArr, 0, i);
        Object[] objArr = {str, Boolean.valueOf(z), Boolean.valueOf(z2)};
        int iUU = C0333iU.UU();
        String strQU = C0300eb.QU("\u0013@@3;C+\"-+\u001c0)<\u000b0PM", (short) ((iUU | 14461) & ((~iUU) | (~14461))));
        short sUU2 = (short) (C0333iU.UU() ^ 20538);
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | 5001) & ((~iUU2) | (~5001)));
        int[] iArr2 = new int["znt{ZgcP`eb$ m%\u0018\u001cX!\u0014\u0018T\u001d\u00107O`T8KY\u0011".length()];
        Xr xr2 = new Xr("znt{ZgcP`eb$ m%\u0018\u001cX!\u0014\u0018T\u001d\u00107O`T8KY\u0011");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s2 = sUU2;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s2 ^ i8;
                i8 = (s2 & i8) << 1;
                s2 = i9 == true ? 1 : 0;
            }
            iArr2[i7] = abstractC0283bUUU2.kj((s2 + iBj2) - s);
            int i10 = 1;
            while (i10 != 0) {
                int i11 = i7 ^ i10;
                i10 = (i7 & i10) << 1;
                i7 = i11;
            }
        }
        LOG.d(strQU, new String(iArr2, 0, i7), objArr);
        if (z2) {
            this.engine.clearHistory();
        }
        if (!z) {
            if (this.pluginManager.shouldAllowNavigation(str)) {
                loadUrlIntoView(str, true);
                return;
            }
            short sUU3 = (short) (Xe.UU() ^ (-27775));
            int[] iArr3 = new int["tjr{\\kiXjqpF-`tv\u0007\u0006|\u0003|6\f\b9\u0007\u000b}\u0002>trmB\r\u0013\u001a\u0016G \u000f\r\"\u0016\u0013&O$\u001b!\u0017\u001aU ,X#.[+-3_*0b8-+f\u0004*67;Dz=1G;:5I?FF\u0017y<HIMV\u007fMKVX\u0013\u0006<:5'".length()];
            Xr xr3 = new Xr("tjr{\\kiXjqpF-`tv\u0007\u0006|\u0003|6\f\b9\u0007\u000b}\u0002>trmB\r\u0013\u001a\u0016G \u000f\r\"\u0016\u0013&O$\u001b!\u0017\u001aU ,X#.[+-3_*0b8-+f\u0004*67;Dz=1G;:5I?FF\u0017y<HIMV\u007fMKVX\u0013\u0006<:5'");
            int i12 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                short s3 = sUU3;
                int i13 = sUU3;
                while (i13 != 0) {
                    int i14 = s3 ^ i13;
                    i13 = (s3 & i13) << 1;
                    s3 = i14 == true ? 1 : 0;
                }
                iArr3[i12] = abstractC0283bUUU3.kj(iBj3 - ((s3 + sUU3) + i12));
                i12 = (i12 & 1) + (i12 | 1);
            }
            LOG.w(strQU, new String(iArr3, 0, i12) + str);
            return;
        }
        if (!this.pluginManager.shouldOpenExternalUrl(str).booleanValue()) {
            int iUU3 = Bf.UU();
            short s4 = (short) (((~(-29513)) & iUU3) | ((~iUU3) & (-29513)));
            int iUU4 = Bf.UU();
            short s5 = (short) ((iUU4 | (-17942)) & ((~iUU4) | (~(-17942))));
            int[] iArr4 = new int["`TZa@MI6FKH\u001c\u00012DDRODH@wKEtG8@5o8<A19>h.68d\u0019\u0015\u000e`3(, !Z#-W )T\"\"&P\u0019\u001dM!\u0014\u0010Id\t\u0013\u0012\u0014\u001bO\u000b\u000f\u0014\u0004\f\u0011Y:z\u0005\u0004\u0006\r4\u007f{\u0005\u0005=.b^WG".length()];
            Xr xr4 = new Xr("`TZa@MI6FKH\u001c\u00012DDRODH@wKEtG8@5o8<A19>h.68d\u0019\u0015\u000e`3(, !Z#-W )T\"\"&P\u0019\u001dM!\u0014\u0010Id\t\u0013\u0012\u0014\u001bO\u000b\u000f\u0014\u0004\f\u0011Y:z\u0005\u0004\u0006\r4\u007f{\u0005\u0005=.b^WG");
            int i15 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                short s6 = s4;
                int i16 = i15;
                while (i16 != 0) {
                    int i17 = s6 ^ i16;
                    i16 = (s6 & i16) << 1;
                    s6 = i17 == true ? 1 : 0;
                }
                iArr4[i15] = abstractC0283bUUU4.kj((s6 & iBj4) + (s6 | iBj4) + s5);
                int i18 = 1;
                while (i18 != 0) {
                    int i19 = i15 ^ i18;
                    i18 = (i15 & i18) << 1;
                    i15 = i19;
                }
            }
            LOG.w(strQU, new String(iArr4, 0, i15) + str);
            return;
        }
        Intent intent2 = null;
        try {
            try {
                if (str.startsWith(str2)) {
                    intent = Intent.parseUri(str, 1);
                } else {
                    intent = new Intent(C0470xS.bU("We\\kid`+gmtfpw2fi{qxx9bVSf", (short) (C0333iU.UU() ^ 15496)));
                    short sUU4 = (short) (KK.UU() ^ (-17642));
                    int iUU5 = KK.UU();
                    try {
                        intent.addCategory(XW.jU("~[Zr\u0004\u00106O\u0019\u0013\u0014\b;\f*+f+\u001d\u0011;\u00029dA=\u0014I\u001fGETN", sUU4, (short) (((~(-9469)) & iUU5) | ((~iUU5) & (-9469)))));
                        Uri uri = Uri.parse(str);
                        int iUU6 = C0478xe.UU();
                        if (uq.vU("z~\u0003|", (short) ((iUU6 | (-10901)) & ((~iUU6) | (~(-10901))))).equals(uri.getScheme())) {
                            intent.setDataAndType(uri, this.resourceApi.getMimeType(uri));
                        } else {
                            intent.setData(uri);
                        }
                    } catch (ActivityNotFoundException e) {
                        e = e;
                        intent2 = intent;
                        if (str.startsWith(str2) && intent2 != null) {
                            int iUU7 = qd.UU();
                            short s7 = (short) (((~(-5411)) & iUU7) | ((~iUU7) & (-5411)));
                            int iUU8 = qd.UU();
                            short s8 = (short) (((~(-14484)) & iUU8) | ((~iUU8) & (-14484)));
                            int[] iArr5 = new int["0A?HE8F4<8DE<<?H=TRM".length()];
                            Xr xr5 = new Xr("0A?HE8F4<8DE<<?H=TRM");
                            short s9 = 0;
                            while (xr5.zm()) {
                                int iHm5 = xr5.hm();
                                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                iArr5[s9] = abstractC0283bUUU5.kj((abstractC0283bUUU5.bj(iHm5) - (s7 + s9)) - s8);
                                s9 = (s9 & 1) + (s9 | 1);
                            }
                            String str3 = new String(iArr5, 0, s9);
                            if (intent2.getStringExtra(str3) != null) {
                                showWebPage(intent2.getStringExtra(str3), z, z2, map);
                                return;
                            }
                        }
                        short sUU5 = (short) (GZ.UU() ^ 22779);
                        int[] iArr6 = new int["\u000621-/[')\u001a\u001c $\u001cS($\u001dO".length()];
                        Xr xr6 = new Xr("\u000621-/[')\u001a\u001c $\u001cS($\u001dO");
                        short s10 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj5 = abstractC0283bUUU6.bj(iHm6);
                            short s11 = sUU5;
                            int i20 = sUU5;
                            while (i20 != 0) {
                                int i21 = s11 ^ i20;
                                i20 = (s11 & i20) << 1;
                                s11 = i21 == true ? 1 : 0;
                            }
                            int i22 = sUU5;
                            while (i22 != 0) {
                                int i23 = s11 ^ i22;
                                i22 = (s11 & i22) << 1;
                                s11 = i23 == true ? 1 : 0;
                            }
                            int i24 = s11 + s10;
                            while (iBj5 != 0) {
                                int i25 = i24 ^ iBj5;
                                iBj5 = (i24 & iBj5) << 1;
                                i24 = i25;
                            }
                            iArr6[s10] = abstractC0283bUUU6.kj(i24);
                            s10 = (s10 & 1) + (s10 | 1);
                        }
                        LOG.e(strQU, new String(iArr6, 0, s10) + str, e);
                        return;
                    }
                }
                Intent intent3 = intent;
                if (this.f222cordova.getActivity() != null) {
                    this.f222cordova.getActivity().startActivity(intent3);
                } else {
                    LOG.d(strQU, LK.qU("*.\rfe4zp\u0016ol9\u001aT;\b\">5\u000348rkD783wyFW", (short) (Bf.UU() ^ (-24286)), (short) (Bf.UU() ^ (-9366))));
                }
            } catch (ActivityNotFoundException e2) {
                e = e2;
            }
        } catch (URISyntaxException e3) {
            int iUU9 = ZK.UU();
            LOG.e(strQU, Lq.xU("\u0019\u0017Z>bdGZ.\u0002oX \\0\u0016d\u007f", (short) (((~29298) & iUU9) | ((~iUU9) & 29298))) + str, e3);
        }
    }

    @Override // org.apache.cordova.CordovaWebView
    public void stopLoading() {
        int i = this.loadUrlTimeout;
        this.loadUrlTimeout = (i & 1) + (i | 1);
    }
}
