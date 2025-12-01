package org.apache.cordova.inappbrowser;

import android.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.concurrent.TimeUnit;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0288bv;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.DW;
import qe.GZ;
import qe.HW;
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
import qe.YV;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class InAppBrowser extends CordovaPlugin {
    private static final String BEFORELOAD;
    private static final String CLEAR_ALL_CACHE;
    private static final String CLEAR_DATA;
    private static final String CLEAR_SESSION_CACHE;
    private static final String CLOSE_BUTTON_CAPTION;
    private static final String CLOSE_BUTTON_COLOR;
    private static final Boolean DEFAULT_HARDWARE_BACK;
    private static final String EXIT_EVENT;
    private static final int FILECHOOSER_REQUESTCODE = 1;
    private static final int FILECHOOSER_REQUESTCODE_LOLLIPOP = 2;
    private static final String FOOTER;
    private static final String FOOTER_COLOR;
    private static final String HARDWARE_BACK_BUTTON;
    private static final String HIDDEN;
    private static final String HIDE_NAVIGATION;
    private static final String HIDE_URL;
    private static final String LEFT_TO_RIGHT;
    private static final String LOAD_ERROR_EVENT;
    private static final String LOAD_FINISH_EVENT;
    private static final String LOAD_START_EVENT;
    private static final String LOAD_STOP_EVENT;
    private static final String LOCATION;
    protected static final String LOG_TAG;
    private static final String MEDIA_PLAYBACK_REQUIRES_USER_ACTION;
    private static final String MESSAGE_EVENT;
    public static final String[] MORE_MENU_ITEMS;
    private static final String NAVIGATION_COLOR;
    private static final String NEW_TASK;
    private static final String NULL;
    private static final String PINNING;
    private static final String SELF;
    private static final String SHOULD_PAUSE;
    private static final String SYSTEM;
    private static final String TOOLBAR_COLOR;
    private static final String URI_SCHEME;
    private static final String[] URL_DOMAIN;
    public static final String[] URL_DOMAIN_EXCLUDE;
    public static final String[] URL_EXTERNAL_OPEN;
    private static final String USER_WIDE_VIEW_PORT;
    private static final String ZOOM;
    private static final List customizableOptions;
    public TextView addrLabel;
    public String[] allowedSchemes;
    public ImageButton backButton;
    private CallbackContext callbackContext;
    public InAppBrowserClient currentClient;
    private InAppBrowserDialog dialog;
    public EditText edittext;
    public TextView errorDescLabel;
    public ImageButton forwardButton;
    public WebView inAppWebView;
    public ValueCallback<Uri> mUploadCallback;
    public ValueCallback<Uri[]> mUploadCallbackLollipop;
    public ImageButton moreButton;
    public TextView titleLabel;
    public ViewSwitcher viewSwitcher;
    private boolean showLocationBar = true;
    public boolean showZoomControls = true;
    public boolean openWindowHidden = false;
    public boolean clearData = false;
    public boolean clearAllCache = false;
    public boolean clearSessionCache = false;
    public boolean hadwareBackButton = true;
    public boolean mediaPlaybackRequiresUserGesture = false;
    private boolean shouldPauseInAppBrowser = false;
    public boolean useWideViewPort = true;
    private String closeButtonCaption = "";
    private String closeButtonColor = "";
    private boolean leftToRight = false;
    private int toolbarColor = -3355444;
    private boolean hideNavigationButtons = false;
    private String navigationButtonColor = "";
    private boolean hideUrlBar = false;
    private boolean showFooter = false;
    private String footerColor = "";
    public String beforeload = "";
    private boolean ctbcmode = false;

    /* renamed from: org.apache.cordova.inappbrowser.InAppBrowser$8, reason: invalid class name */
    public class AnonymousClass8 implements PopupMenu.OnMenuItemClickListener {
        public AnonymousClass8() {
        }

        @Override // android.widget.PopupMenu.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            switch (menuItem.getItemId()) {
                case 100:
                    InAppBrowser inAppBrowser = InAppBrowser.this;
                    Intent intent = new Intent();
                    int iUU = GZ.UU();
                    intent.setAction(C0300eb.QU(")5.;;42z)-6&27s&\u001b+#(*h\u0011\u0002}r", (short) ((iUU | 12813) & ((~iUU) | (~12813)))));
                    String url = inAppBrowser.inAppWebView.getUrl();
                    int iUU2 = ZK.UU();
                    short s = (short) ((iUU2 | 30426) & ((~iUU2) | (~30426)));
                    short sUU = (short) (ZK.UU() ^ 17562);
                    int[] iArr = new int["=I>KG@:\u0003=AF6>C{2D?<*u\u001b\u000b\u001d\u0018".length()];
                    Xr xr = new Xr("=I>KG@:\u0003=AF6>C{2D?<*u\u001b\u000b\u001d\u0018");
                    int i = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = s;
                        int i2 = i;
                        while (i2 != 0) {
                            int i3 = s2 ^ i2;
                            i2 = (s2 & i2) << 1;
                            s2 = i3 == true ? 1 : 0;
                        }
                        iArr[i] = abstractC0283bUUU.kj(((s2 & iBj) + (s2 | iBj)) - sUU);
                        i = (i & 1) + (i | 1);
                    }
                    intent.putExtra(new String(iArr, 0, i), url);
                    intent.setType(C0470xS.kU("E7KH\u0004FC9BH", (short) (Xe.UU() ^ (-11598))));
                    inAppBrowser.f221cordova.getActivity().startActivity(Intent.createChooser(intent, inAppBrowser.inAppWebView.getTitle()));
                    break;
                case 101:
                    InAppBrowser inAppBrowser2 = InAppBrowser.this;
                    AppCompatActivity activity = inAppBrowser2.f221cordova.getActivity();
                    int iUU3 = KK.UU();
                    short s3 = (short) (((~(-527)) & iUU3) | ((~iUU3) & (-527)));
                    int[] iArr2 = new int["084:+7(8)".length()];
                    Xr xr2 = new Xr("084:+7(8)");
                    int i4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s4 = s3;
                        int i5 = s3;
                        while (i5 != 0) {
                            int i6 = s4 ^ i5;
                            i5 = (s4 & i5) << 1;
                            s4 = i6 == true ? 1 : 0;
                        }
                        int i7 = s4 + i4;
                        while (iBj2 != 0) {
                            int i8 = i7 ^ iBj2;
                            iBj2 = (i7 & iBj2) << 1;
                            i7 = i8;
                        }
                        iArr2[i4] = abstractC0283bUUU2.kj(i7);
                        i4++;
                    }
                    ((ClipboardManager) activity.getSystemService(new String(iArr2, 0, i4))).setPrimaryClip(ClipData.newPlainText(inAppBrowser2.inAppWebView.getUrl(), inAppBrowser2.inAppWebView.getUrl()));
                    break;
                case 102:
                    InAppBrowser inAppBrowser3 = InAppBrowser.this;
                    inAppBrowser3.openExternal(inAppBrowser3.inAppWebView.getUrl());
                    break;
                case 103:
                    InAppBrowser.this.inAppWebView.reload();
                    break;
            }
            return true;
        }
    }

    public class InAppBrowserClient extends WebViewClient {
        String beforeload;
        EditText edittext;
        boolean hasError = false;
        boolean waitForBeforeload;
        CordovaWebView webView;

        public InAppBrowserClient(CordovaWebView cordovaWebView, EditText editText, String str) {
            this.webView = cordovaWebView;
            this.edittext = editText;
            this.beforeload = str;
            this.waitForBeforeload = str != null;
        }

        private boolean sendBeforeLoad(String str, String str2) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                short sUU = (short) (qd.UU() ^ (-6444));
                int iUU = qd.UU();
                short s = (short) (((~(-13468)) & iUU) | ((~iUU) & (-13468)));
                int[] iArr = new int["\u0016\u001a\u0010\u0004".length()];
                Xr xr = new Xr("\u0016\u001a\u0010\u0004");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = sUU;
                    int i2 = i;
                    while (i2 != 0) {
                        int i3 = s2 ^ i2;
                        i2 = (s2 & i2) << 1;
                        s2 = i3 == true ? 1 : 0;
                    }
                    iArr[i] = abstractC0283bUUU.kj((s2 & iBj) + (s2 | iBj) + s);
                    i++;
                }
                String str3 = new String(iArr, 0, i);
                short sUU2 = (short) (C0333iU.UU() ^ 32018);
                int[] iArr2 = new int["\r\u0011\u0013\u001d!\u0015\u001d!\u0014\u0018".length()];
                Xr xr2 = new Xr("\r\u0011\u0013\u001d!\u0015\u001d!\u0014\u0018");
                int i4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s3 = sUU2;
                    int i5 = sUU2;
                    while (i5 != 0) {
                        int i6 = s3 ^ i5;
                        i5 = (s3 & i5) << 1;
                        s3 = i6 == true ? 1 : 0;
                    }
                    iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - ((s3 & i4) + (s3 | i4)));
                    i4++;
                }
                jSONObject.put(str3, new String(iArr2, 0, i4));
                short sUU3 = (short) (Bf.UU() ^ (-24746));
                int iUU2 = Bf.UU();
                short s4 = (short) (((~(-8841)) & iUU2) | ((~iUU2) & (-8841)));
                int[] iArr3 = new int["+\u000fr".length()];
                Xr xr3 = new Xr("+\u000fr");
                int i7 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s5 = C0495yd.UU[i7 % C0495yd.UU.length];
                    short s6 = sUU3;
                    int i8 = sUU3;
                    while (i8 != 0) {
                        int i9 = s6 ^ i8;
                        i8 = (s6 & i8) << 1;
                        s6 = i9 == true ? 1 : 0;
                    }
                    int i10 = i7 * s4;
                    while (i10 != 0) {
                        int i11 = s6 ^ i10;
                        i10 = (s6 & i10) << 1;
                        s6 = i11 == true ? 1 : 0;
                    }
                    int i12 = s5 ^ s6;
                    while (iBj3 != 0) {
                        int i13 = i12 ^ iBj3;
                        iBj3 = (i12 & iBj3) << 1;
                        i12 = i13;
                    }
                    iArr3[i7] = abstractC0283bUUU3.kj(i12);
                    i7++;
                }
                jSONObject.put(new String(iArr3, 0, i7), str);
                if (str2 != null) {
                    int iUU3 = C0333iU.UU();
                    jSONObject.put(uq.vU("*#/$(\u001e", (short) (((~21914) & iUU3) | ((~iUU3) & 21914))), str2);
                }
                InAppBrowser.m2135$$Nest$msendUpdate(InAppBrowser.this, jSONObject, true);
                return true;
            } catch (JSONException unused) {
                int iUU4 = C0478xe.UU();
                short s7 = (short) (((~(-12978)) & iUU4) | ((~iUU4) & (-12978)));
                int iUU5 = C0478xe.UU();
                String strQU = LK.qU("*5Z!T;@#N!\u0016x", s7, (short) (((~(-4091)) & iUU5) | ((~iUU5) & (-4091))));
                int iUU6 = Bf.UU();
                short s8 = (short) ((iUU6 | (-7283)) & ((~iUU6) | (~(-7283))));
                int iUU7 = Bf.UU();
                short s9 = (short) (((~(-20577)) & iUU7) | ((~iUU7) & (-20577)));
                int[] iArr4 = new int["GE=\u0015fXkl__\u001cfl\u001fhbu#gf{zmm*l,Wa^^1w\u0006\u0007\u0005\tE".length()];
                Xr xr4 = new Xr("GE=\u0015fXkl__\u001cfl\u001fhbu#gf{zmm*l,Wa^^1w\u0006\u0007\u0005\tE");
                int i14 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    short s10 = s8;
                    int i15 = i14;
                    while (i15 != 0) {
                        int i16 = s10 ^ i15;
                        i15 = (s10 & i15) << 1;
                        s10 = i16 == true ? 1 : 0;
                    }
                    iArr4[i14] = abstractC0283bUUU4.kj((iBj4 - s10) - s9);
                    int i17 = 1;
                    while (i17 != 0) {
                        int i18 = i14 ^ i17;
                        i17 = (i14 & i17) << 1;
                        i14 = i18;
                    }
                }
                LOG.e(strQU, new String(iArr4, 0, i14));
                return false;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) throws JSONException {
            super.onPageFinished(webView, str);
            InAppBrowser inAppBrowser = InAppBrowser.this;
            int iUU = ZK.UU();
            short s = (short) (((~16068) & iUU) | ((~iUU) & 16068));
            int[] iArr = new int["5&*\u001f)0e.\u001b\u0017\u001f\u001c&m+\u001c\u0013 \u001f\f\u0011\u000eo\b\u0014\t\u0010\b\u0014\u0014Y\u001a\u0001\f\u000e~\t\u000fxu~uuLt\u007f\u0002r|\u0003lirii\u0004\u0003".length()];
            Xr xr = new Xr("5&*\u001f)0e.\u001b\u0017\u001f\u001c&m+\u001c\u0013 \u001f\f\u0011\u000eo\b\u0014\t\u0010\b\u0014\u0014Y\u001a\u0001\f\u000e~\t\u000fxu~uuLt\u007f\u0002r|\u0003lirii\u0004\u0003");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = (s & s) + (s | s) + s;
                int i3 = (i2 & i) + (i2 | i);
                while (iBj != 0) {
                    int i4 = i3 ^ iBj;
                    iBj = (i3 & iBj) << 1;
                    i3 = i4;
                }
                iArr[i] = abstractC0283bUUU.kj(i3);
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = i ^ i5;
                    i5 = (i & i5) << 1;
                    i = i6;
                }
            }
            inAppBrowser.injectDeferredObject(new String(iArr, 0, i), null);
            CookieManager.getInstance().flush();
            boolean z = InAppBrowser.this.ctbcmode;
            short sUU = (short) (Xe.UU() ^ (-30865));
            int[] iArr2 = new int["ur\u0015\u001e\t0>\r\\uk\u0015".length()];
            Xr xr2 = new Xr("ur\u0015\u001e\t0>\r\\uk\u0015");
            int i7 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s2 = C0495yd.UU[i7 % C0495yd.UU.length];
                short s3 = sUU;
                int i8 = sUU;
                while (i8 != 0) {
                    int i9 = s3 ^ i8;
                    i8 = (s3 & i8) << 1;
                    s3 = i9 == true ? 1 : 0;
                }
                iArr2[i7] = abstractC0283bUUU2.kj((s2 ^ (s3 + i7)) + iBj2);
                i7++;
            }
            String str2 = new String(iArr2, 0, i7);
            if (z && !this.hasError) {
                String title = InAppBrowser.this.inAppWebView.getTitle();
                TextView textView = InAppBrowser.this.titleLabel;
                if (str.equals(title)) {
                    title = "";
                }
                textView.setText(title);
                try {
                    InAppBrowser.this.addrLabel.setText(new URL(str).getHost());
                } catch (MalformedURLException e) {
                    int iUU2 = ZK.UU();
                    LOG.e(str2, LX.pU("^L.\u0019|>',j\u00131\u000f\u00079\u0002.s", (short) ((iUU2 | 8266) & ((~iUU2) | (~8266))), (short) (ZK.UU() ^ 12365)), e);
                }
            }
            this.hasError = false;
            webView.clearFocus();
            webView.requestFocus();
            try {
                JSONObject jSONObject = new JSONObject();
                String strUU = C0470xS.UU("$*\"\u0018", (short) (Xe.UU() ^ (-7171)));
                short sUU2 = (short) (Bf.UU() ^ (-18124));
                int iUU3 = Bf.UU();
                short s4 = (short) ((iUU3 | (-2735)) & ((~iUU3) | (~(-2735))));
                int[] iArr3 = new int["37*.>@<>".length()];
                Xr xr3 = new Xr("37*.>@<>");
                int i10 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[i10] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - ((sUU2 & i10) + (sUU2 | i10))) + s4);
                    i10++;
                }
                jSONObject.put(strUU, new String(iArr3, 0, i10));
                int iUU4 = C0478xe.UU();
                jSONObject.put(TL.JU("D@y", (short) ((iUU4 | (-7200)) & ((~iUU4) | (~(-7200)))), (short) (C0478xe.UU() ^ (-361))), str);
                InAppBrowser.m2135$$Nest$msendUpdate(InAppBrowser.this, jSONObject, true);
            } catch (JSONException unused) {
                LOG.d(str2, C0520zr.VU("A\u000b>q6Y7+[R9.\rQtc\u000b\u0010N", (short) (GZ.UU() ^ 21046)));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00a7  */
        /* JADX WARN: Type inference failed for: r0v113, types: [int] */
        /* JADX WARN: Type inference failed for: r0v128, types: [int] */
        /* JADX WARN: Type inference failed for: r0v165, types: [int] */
        /* JADX WARN: Type inference failed for: r0v45, types: [int] */
        @Override // android.webkit.WebViewClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onPageStarted(android.webkit.WebView r18, java.lang.String r19, android.graphics.Bitmap r20) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1049
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.inappbrowser.InAppBrowser.InAppBrowserClient.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v114, types: [int] */
        /* JADX WARN: Type inference failed for: r0v118, types: [int] */
        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) throws JSONException {
            super.onReceivedError(webView, i, str, str2);
            if (InAppBrowser.this.ctbcmode) {
                AppCompatActivity activity = InAppBrowser.this.f221cordova.getActivity();
                ImageButton imageButton = InAppBrowser.this.backButton;
                boolean zCanGoBack = InAppBrowser.this.inAppWebView.canGoBack();
                int iUU = GZ.UU();
                InAppBrowser.changeButtonState(activity, imageButton, zCanGoBack, ServiceConnectionC0361kT.XU("E>@>ASTR[DRLN]", (short) ((iUU | 16401) & ((~iUU) | (~16401))), (short) (GZ.UU() ^ 32610)));
                AppCompatActivity activity2 = InAppBrowser.this.f221cordova.getActivity();
                ImageButton imageButton2 = InAppBrowser.this.forwardButton;
                boolean zCanGoForward = InAppBrowser.this.inAppWebView.canGoForward();
                int iUU2 = KK.UU();
                short s = (short) (((~(-2099)) & iUU2) | ((~iUU2) & (-2099)));
                int iUU3 = KK.UU();
                short s2 = (short) (((~(-22835)) & iUU3) | ((~iUU3) & (-22835)));
                int[] iArr = new int["\u0018>8c!PY]\b|\"h\tO(".length()];
                Xr xr = new Xr("\u0018>8c!PY]\b|\"h\tO(");
                short s3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = (s3 * s2) ^ s;
                    while (iBj != 0) {
                        int i3 = i2 ^ iBj;
                        iBj = (i2 & iBj) << 1;
                        i2 = i3;
                    }
                    iArr[s3] = abstractC0283bUUU.kj(i2);
                    s3 = (s3 & 1) + (s3 | 1);
                }
                InAppBrowser.changeButtonState(activity2, imageButton2, zCanGoForward, new String(iArr, 0, s3));
                AppCompatActivity activity3 = InAppBrowser.this.f221cordova.getActivity();
                ImageButton imageButton3 = InAppBrowser.this.moreButton;
                short sUU = (short) (ZK.UU() ^ 27384);
                int[] iArr2 = new int["De\u0013FK(|N".length()];
                Xr xr2 = new Xr("De\u0013FK(|N");
                short s4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
                    int i4 = (sUU & s4) + (sUU | s4);
                    iArr2[s4] = abstractC0283bUUU2.kj(iBj2 - (((~i4) & s5) | ((~s5) & i4)));
                    s4 = (s4 & 1) + (s4 | 1);
                }
                InAppBrowser.changeButtonState(activity3, imageButton3, false, new String(iArr2, 0, s4));
                InAppBrowser.this.titleLabel.setVisibility(4);
                InAppBrowser.this.addrLabel.setVisibility(4);
                if (InAppBrowser.this.viewSwitcher.getNextView().getId() != InAppBrowser.this.inAppWebView.getId()) {
                    InAppBrowser.this.viewSwitcher.showNext();
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ServiceConnectionC0361kT.gU("*.$\u0018", (short) (C0333iU.UU() ^ 19517)), C0317gZ.KU("KM>@@LKGI", (short) (KK.UU() ^ (-20642))));
                int iUU4 = GZ.UU();
                short s6 = (short) (((~3881) & iUU4) | ((~iUU4) & 3881));
                int[] iArr3 = new int["\b\u0004\u0001".length()];
                Xr xr3 = new Xr("\b\u0004\u0001");
                int i5 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    int i6 = ((~i5) & s6) | ((~s6) & i5);
                    while (iBj3 != 0) {
                        int i7 = i6 ^ iBj3;
                        iBj3 = (i6 & iBj3) << 1;
                        i6 = i7;
                    }
                    iArr3[i5] = abstractC0283bUUU3.kj(i6);
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i5 ^ i8;
                        i8 = (i5 & i8) << 1;
                        i5 = i9;
                    }
                }
                jSONObject.put(new String(iArr3, 0, i5), str2);
                int iUU5 = C0478xe.UU();
                short s7 = (short) (((~(-28104)) & iUU5) | ((~iUU5) & (-28104)));
                int iUU6 = C0478xe.UU();
                jSONObject.put(C0290cX.uU("3>22", s7, (short) ((iUU6 | (-16341)) & ((~iUU6) | (~(-16341))))), i);
                short sUU2 = (short) (Xe.UU() ^ (-10849));
                int[] iArr4 = new int["jcrsbih".length()];
                Xr xr4 = new Xr("jcrsbih");
                int i10 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    iArr4[i10] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((sUU2 + sUU2) + sUU2) + i10));
                    int i11 = 1;
                    while (i11 != 0) {
                        int i12 = i10 ^ i11;
                        i11 = (i10 & i11) << 1;
                        i10 = i12;
                    }
                }
                jSONObject.put(new String(iArr4, 0, i10), str);
                InAppBrowser.this.sendUpdate(jSONObject, true, PluginResult.Status.ERROR);
            } catch (JSONException unused) {
                int iUU7 = ZK.UU();
                String strGU = C0388nq.GU("\u0017;\r;:\u000b:6=8)5", (short) (((~17334) & iUU7) | ((~iUU7) & 17334)), (short) (ZK.UU() ^ 25998));
                int iUU8 = C0333iU.UU();
                short s8 = (short) ((iUU8 | 27066) & ((~iUU8) | (~27066)));
                int[] iArr5 = new int["{\u0012\u001a!\u0019\u0012N\u001e\u0016(\u0018&T\u001e\u0018()\u001f)".length()];
                Xr xr5 = new Xr("{\u0012\u001a!\u0019\u0012N\u001e\u0016(\u0018&T\u001e\u0018()\u001f)");
                int i13 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int i14 = s8 + s8;
                    iArr5[i13] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((i14 & i13) + (i14 | i13)));
                    i13 = (i13 & 1) + (i13 | 1);
                }
                LOG.d(strGU, new String(iArr5, 0, i13));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.webkit.WebViewClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onReceivedHttpAuthRequest(android.webkit.WebView r13, android.webkit.HttpAuthHandler r14, java.lang.String r15, java.lang.String r16) {
            /*
                Method dump skipped, instructions count: 242
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.inappbrowser.InAppBrowser.InAppBrowserClient.onReceivedHttpAuthRequest(android.webkit.WebView, android.webkit.HttpAuthHandler, java.lang.String, java.lang.String):void");
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (InAppBrowser.this.ctbcmode && webResourceRequest.isForMainFrame()) {
                AppCompatActivity activity = InAppBrowser.this.f221cordova.getActivity();
                ImageButton imageButton = InAppBrowser.this.backButton;
                boolean zCanGoBack = InAppBrowser.this.inAppWebView.canGoBack();
                short sUU = (short) (C0478xe.UU() ^ (-23681));
                int iUU = C0478xe.UU();
                short s = (short) (((~(-4308)) & iUU) | ((~iUU) & (-4308)));
                int[] iArr = new int["-&(&);<:C,:46E".length()];
                Xr xr = new Xr("-&(&);<:C,:46E");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (sUU + i)) - s);
                    i++;
                }
                InAppBrowser.changeButtonState(activity, imageButton, zCanGoBack, new String(iArr, 0, i));
                AppCompatActivity activity2 = InAppBrowser.this.f221cordova.getActivity();
                ImageButton imageButton2 = InAppBrowser.this.forwardButton;
                boolean zCanGoForward = InAppBrowser.this.inAppWebView.canGoForward();
                int iUU2 = C0333iU.UU();
                short s2 = (short) (((~27883) & iUU2) | ((~iUU2) & 27883));
                int[] iArr2 = new int[".%%!\"21-4\u001b-#  +".length()];
                Xr xr2 = new Xr(".%%!\"21-4\u001b-#  +");
                int i2 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    short s3 = s2;
                    int i3 = s2;
                    while (i3 != 0) {
                        int i4 = s3 ^ i3;
                        i3 = (s3 & i3) << 1;
                        s3 = i4 == true ? 1 : 0;
                    }
                    int i5 = (s3 & s2) + (s3 | s2);
                    int i6 = i2;
                    while (i6 != 0) {
                        int i7 = i5 ^ i6;
                        i6 = (i5 & i6) << 1;
                        i5 = i7;
                    }
                    iArr2[i2] = abstractC0283bUUU2.kj((i5 & iBj) + (i5 | iBj));
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i2 ^ i8;
                        i8 = (i2 & i8) << 1;
                        i2 = i9;
                    }
                }
                InAppBrowser.changeButtonState(activity2, imageButton2, zCanGoForward, new String(iArr2, 0, i2));
                AppCompatActivity activity3 = InAppBrowser.this.f221cordova.getActivity();
                ImageButton imageButton3 = InAppBrowser.this.moreButton;
                short sUU2 = (short) (GZ.UU() ^ 12966);
                int[] iArr3 = new int[")j=\"h\u0018'q".length()];
                Xr xr3 = new Xr(")j=\"h\u0018'q");
                int i10 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    short s4 = C0495yd.UU[i10 % C0495yd.UU.length];
                    int i11 = sUU2 + sUU2;
                    int i12 = i10;
                    while (i12 != 0) {
                        int i13 = i11 ^ i12;
                        i12 = (i11 & i12) << 1;
                        i11 = i13;
                    }
                    int i14 = ((~i11) & s4) | ((~s4) & i11);
                    iArr3[i10] = abstractC0283bUUU3.kj((i14 & iBj2) + (i14 | iBj2));
                    i10++;
                }
                InAppBrowser.changeButtonState(activity3, imageButton3, false, new String(iArr3, 0, i10));
                InAppBrowser.this.titleLabel.setVisibility(4);
                InAppBrowser.this.addrLabel.setVisibility(4);
                if (InAppBrowser.this.viewSwitcher.getNextView().getId() != InAppBrowser.this.inAppWebView.getId()) {
                    InAppBrowser.this.viewSwitcher.showNext();
                }
                this.hasError = true;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                int iUU3 = qd.UU();
                short s5 = (short) (((~(-3356)) & iUU3) | ((~iUU3) & (-3356)));
                int iUU4 = qd.UU();
                short s6 = (short) ((iUU4 | (-9511)) & ((~iUU4) | (~(-9511))));
                int[] iArr4 = new int["hDbc".length()];
                Xr xr4 = new Xr("hDbc");
                int i15 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    short s7 = C0495yd.UU[i15 % C0495yd.UU.length];
                    int i16 = (i15 * s6) + s5;
                    iArr4[i15] = abstractC0283bUUU4.kj(iBj3 - ((s7 | i16) & ((~s7) | (~i16))));
                    i15++;
                }
                String str = new String(iArr4, 0, i15);
                short sUU3 = (short) (ZK.UU() ^ 2210);
                int[] iArr5 = new int["<@379GHFJ".length()];
                Xr xr5 = new Xr("<@379GHFJ");
                int i17 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj4 = abstractC0283bUUU5.bj(iHm5);
                    short s8 = sUU3;
                    int i18 = i17;
                    while (i18 != 0) {
                        int i19 = s8 ^ i18;
                        i18 = (s8 & i18) << 1;
                        s8 = i19 == true ? 1 : 0;
                    }
                    iArr5[i17] = abstractC0283bUUU5.kj(iBj4 - s8);
                    int i20 = 1;
                    while (i20 != 0) {
                        int i21 = i17 ^ i20;
                        i20 = (i17 & i20) << 1;
                        i17 = i21;
                    }
                }
                jSONObject.put(str, new String(iArr5, 0, i17));
                int iUU5 = qd.UU();
                short s9 = (short) ((iUU5 | (-6582)) & ((~iUU5) | (~(-6582))));
                int iUU6 = qd.UU();
                short s10 = (short) (((~(-13423)) & iUU6) | ((~iUU6) & (-13423)));
                int[] iArr6 = new int["\f\n\u0005".length()];
                Xr xr6 = new Xr("\f\n\u0005");
                int i22 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj5 = abstractC0283bUUU6.bj(iHm6);
                    short s11 = s9;
                    int i23 = i22;
                    while (i23 != 0) {
                        int i24 = s11 ^ i23;
                        i23 = (s11 & i23) << 1;
                        s11 = i24 == true ? 1 : 0;
                    }
                    int i25 = iBj5 - s11;
                    iArr6[i22] = abstractC0283bUUU6.kj((i25 & s10) + (i25 | s10));
                    i22 = (i22 & 1) + (i22 | 1);
                }
                jSONObject.put(new String(iArr6, 0, i22), webResourceRequest.getUrl());
                int iUU7 = KK.UU();
                short s12 = (short) ((iUU7 | (-30637)) & ((~iUU7) | (~(-30637))));
                int iUU8 = KK.UU();
                jSONObject.put(TL.JU("S\u0002p{", s12, (short) ((iUU8 | (-5001)) & ((~iUU8) | (~(-5001))))), Integer.valueOf(webResourceResponse.getStatusCode()));
                int iUU9 = C0333iU.UU();
                jSONObject.put(C0520zr.VU("Di*FE&s", (short) ((iUU9 | 22392) & ((~iUU9) | (~22392)))), webResourceResponse.getReasonPhrase());
                InAppBrowser.this.sendUpdate(jSONObject, true, PluginResult.Status.ERROR);
            } catch (JSONException unused) {
                int iUU10 = C0333iU.UU();
                String strGU = ServiceConnectionC0361kT.gU("k\u0010a\u0010\u000f_\u000f\u000b\u0012\r}\n", (short) (((~23915) & iUU10) | ((~iUU10) & 23915)));
                int iUU11 = Bf.UU();
                short s13 = (short) ((iUU11 | (-6520)) & ((~iUU11) | (~(-6520))));
                int[] iArr7 = new int["Rflqg^\u0019f\\lZf\u0013ZR`_S[".length()];
                Xr xr7 = new Xr("Rflqg^\u0019f\\lZf\u0013ZR`_S[");
                int i26 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    int iBj6 = abstractC0283bUUU7.bj(iHm7);
                    int i27 = (s13 & s13) + (s13 | s13);
                    int i28 = i26;
                    while (i28 != 0) {
                        int i29 = i27 ^ i28;
                        i28 = (i27 & i28) << 1;
                        i27 = i29;
                    }
                    iArr7[i26] = abstractC0283bUUU7.kj(i27 + iBj6);
                    i26 = (i26 & 1) + (i26 | 1);
                }
                LOG.d(strGU, new String(iArr7, 0, i26));
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return !PinningUtils.checkPinning(webResourceRequest.getUrl()) ? new WebResourceResponse(null, null, null) : shouldInterceptRequest(webResourceRequest.getUrl().toString(), super.shouldInterceptRequest(webView, webResourceRequest), webResourceRequest.getMethod());
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            return shouldInterceptRequest(str, super.shouldInterceptRequest(webView, str), null);
        }

        public WebResourceResponse shouldInterceptRequest(String str, WebResourceResponse webResourceResponse, String str2) {
            return webResourceResponse;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return shouldOverrideUrlLoading(webResourceRequest.getUrl().toString(), webResourceRequest.getMethod());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return shouldOverrideUrlLoading(str, (String) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:300:0x0acb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:310:0x0a45 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:5:0x0025  */
        /* JADX WARN: Type inference failed for: r0v144, types: [int] */
        /* JADX WARN: Type inference failed for: r0v369, types: [int] */
        /* JADX WARN: Type inference failed for: r0v387, types: [int] */
        /* JADX WARN: Type inference failed for: r0v44, types: [int] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean shouldOverrideUrlLoading(java.lang.String r24, java.lang.String r25) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 2823
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.inappbrowser.InAppBrowser.InAppBrowserClient.shouldOverrideUrlLoading(java.lang.String, java.lang.String):boolean");
        }
    }

    /* renamed from: -$$Nest$mdoCopyURL, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m2127$$Nest$mdoCopyURL(InAppBrowser inAppBrowser) {
        AppCompatActivity activity = inAppBrowser.f221cordova.getActivity();
        short sUU = (short) (C0478xe.UU() ^ (-2687));
        int iUU = C0478xe.UU();
        short s = (short) (((~(-30899)) & iUU) | ((~iUU) & (-30899)));
        int[] iArr = new int["v9s$C\n)t\u0004".length()];
        Xr xr = new Xr("v9s$C\n)t\u0004");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = i * s;
            iArr[i] = abstractC0283bUUU.kj(((i2 | sUU) & ((~i2) | (~sUU))) + iBj);
            i++;
        }
        ((ClipboardManager) activity.getSystemService(new String(iArr, 0, i))).setPrimaryClip(ClipData.newPlainText(inAppBrowser.inAppWebView.getUrl(), inAppBrowser.inAppWebView.getUrl()));
        return true;
    }

    /* renamed from: -$$Nest$mdoOpenSystemBrowser, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m2128$$Nest$mdoOpenSystemBrowser(InAppBrowser inAppBrowser) {
        inAppBrowser.openExternal(inAppBrowser.inAppWebView.getUrl());
        return true;
    }

    /* renamed from: -$$Nest$mdoRefresh, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m2129$$Nest$mdoRefresh(InAppBrowser inAppBrowser) {
        inAppBrowser.inAppWebView.reload();
        return true;
    }

    /* renamed from: -$$Nest$mdoShare, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m2130$$Nest$mdoShare(InAppBrowser inAppBrowser) {
        Intent intent = new Intent();
        short sUU = (short) (Xe.UU() ^ (-30477));
        int[] iArr = new int[":t\u0019KY\u0016p\u001b\u001b08G!\u001d.D\u0001\u00141;~fi_]#".length()];
        Xr xr = new Xr(":t\u0019KY\u0016p\u001b\u001b08G!\u001d.D\u0001\u00141;~fi_]#");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            short s2 = sUU;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - ((s | s2) & ((~s) | (~s2))));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        intent.setAction(new String(iArr, 0, i));
        intent.putExtra(ServiceConnectionC0361kT.gU("\u0010\u001c\u0011\u001e\u001a\u0013\rU\u0010\u0014\u0019\t\u0011\u0016N\u0005\u0017\u0012\u000f|Hm]oj", (short) (KK.UU() ^ (-25286))), inAppBrowser.inAppWebView.getUrl());
        int iUU = Xe.UU();
        intent.setType(C0317gZ.KU(".\u001e0+d% \u0014\u001b\u001f", (short) ((iUU | (-30277)) & ((~iUU) | (~(-30277))))));
        inAppBrowser.f221cordova.getActivity().startActivity(Intent.createChooser(intent, inAppBrowser.inAppWebView.getTitle()));
        return true;
    }

    /* renamed from: -$$Nest$mgetInAppBrowser, reason: not valid java name */
    static /* bridge */ /* synthetic */ InAppBrowser m2131$$Nest$mgetInAppBrowser(InAppBrowser inAppBrowser) {
        return inAppBrowser;
    }

    /* renamed from: -$$Nest$mgoForward, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2132$$Nest$mgoForward(InAppBrowser inAppBrowser) {
        if (inAppBrowser.inAppWebView.canGoForward()) {
            inAppBrowser.inAppWebView.goForward();
        }
    }

    /* renamed from: -$$Nest$mmore, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2134$$Nest$mmore(InAppBrowser inAppBrowser, View view) {
        PopupMenu popupMenu = new PopupMenu(inAppBrowser.f221cordova.getActivity(), view);
        int i = 0;
        while (true) {
            String[] strArr = MORE_MENU_ITEMS;
            if (i >= strArr.length) {
                popupMenu.setOnMenuItemClickListener(inAppBrowser.new AnonymousClass8());
                popupMenu.show();
                return;
            } else {
                popupMenu.getMenu().add(1, (i & 100) + (100 | i), i, getResourceString(inAppBrowser.f221cordova.getActivity(), strArr[i]));
                i++;
            }
        }
    }

    /* renamed from: -$$Nest$msendUpdate, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2135$$Nest$msendUpdate(InAppBrowser inAppBrowser, JSONObject jSONObject, boolean z) {
        inAppBrowser.sendUpdate(jSONObject, z, PluginResult.Status.OK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v317, types: [int] */
    /* JADX WARN: Type inference failed for: r0v358, types: [int] */
    /* JADX WARN: Type inference failed for: r0v369, types: [int] */
    /* JADX WARN: Type inference failed for: r0v377, types: [int] */
    /* JADX WARN: Type inference failed for: r0v386, types: [int] */
    /* JADX WARN: Type inference failed for: r0v393, types: [int] */
    /* JADX WARN: Type inference failed for: r0v414, types: [int] */
    static {
        int iUU = C0333iU.UU();
        ZOOM = C0300eb.QU("ymli", (short) (((~16508) & iUU) | ((~iUU) & 16508)));
        short sUU = (short) (ZK.UU() ^ 7676);
        int iUU2 = ZK.UU();
        USER_WIDE_VIEW_PORT = C0290cX.uU("TQB3D>>.@;L$BDE", sUU, (short) (((~5808) & iUU2) | ((~iUU2) & 5808)));
        URI_SCHEME = C0470xS.kU("(:)+69-59311?=", (short) (C0478xe.UU() ^ (-16205)));
        int iUU3 = ZK.UU();
        short s = (short) (((~29270) & iUU3) | ((~iUU3) & 29270));
        int iUU4 = ZK.UU();
        short s2 = (short) ((iUU4 | 27241) & ((~iUU4) | (~27241)));
        int[] iArr = new int["wqpla_o_jfhj".length()];
        Xr xr = new Xr("wqpla_o_jfhj");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            int i4 = (s3 & iBj) + (s3 | iBj);
            int i5 = s2;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            i = (i & 1) + (i | 1);
        }
        TOOLBAR_COLOR = new String(iArr, 0, i);
        int iUU5 = KK.UU();
        SYSTEM = C0470xS.bU("\u001b0724&/", (short) ((iUU5 | (-27624)) & ((~iUU5) | (~(-27624)))));
        short sUU2 = (short) (C0478xe.UU() ^ (-11240));
        int iUU6 = C0478xe.UU();
        SHOULD_PAUSE = XW.jU("hyhNU!DhG.6s[7fM&oJ\\", sUU2, (short) (((~(-15099)) & iUU6) | ((~iUU6) & (-15099))));
        short sUU3 = (short) (qd.UU() ^ (-29650));
        int[] iArr2 = new int["[n_ef".length()];
        Xr xr2 = new Xr("[n_ef");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i7] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (sUU3 ^ i7));
            i7++;
        }
        SELF = new String(iArr2, 0, i7);
        int iUU7 = qd.UU();
        short s4 = (short) ((iUU7 | (-29710)) & ((~iUU7) | (~(-29710))));
        int iUU8 = qd.UU();
        short s5 = (short) (((~(-32002)) & iUU8) | ((~iUU8) & (-32002)));
        int[] iArr3 = new int[")\bW\u007f1~\u0003".length()];
        Xr xr3 = new Xr(")\bW\u007f1~\u0003");
        short s6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i8 = s6 * s5;
            iArr3[s6] = abstractC0283bUUU3.kj(iBj2 - (((~s4) & i8) | ((~i8) & s4)));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s6 ^ i9;
                i9 = (s6 & i9) << 1;
                s6 = i10 == true ? 1 : 0;
            }
        }
        PINNING = new String(iArr3, 0, s6);
        int iUU9 = GZ.UU();
        short s7 = (short) ((iUU9 | 2774) & ((~iUU9) | (~2774)));
        int iUU10 = GZ.UU();
        short s8 = (short) (((~3989) & iUU10) | ((~iUU10) & 3989));
        int[] iArr4 = new int["y\u0002yz".length()];
        Xr xr4 = new Xr("y\u0002yz");
        short s9 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s9] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - ((s7 & s9) + (s7 | s9))) - s8);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = s9 ^ i11;
                i11 = (s9 & i11) << 1;
                s9 = i12 == true ? 1 : 0;
            }
        }
        NULL = new String(iArr4, 0, s9);
        int iUU11 = KK.UU();
        NEW_TASK = QS.PU("F<M)5F=", (short) ((iUU11 | (-28651)) & ((~iUU11) | (~(-28651)))));
        int iUU12 = Bf.UU();
        short s10 = (short) ((iUU12 | (-21618)) & ((~iUU12) | (~(-21618))));
        int[] iArr5 = new int["$IP\u001fkCvjL\u001b\r\u0002PZ]:T~3R\u0011".length()];
        Xr xr5 = new Xr("$IP\u001fkCvjL\u001b\r\u0002PZ]:T~3R\u0011");
        int i13 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            short s11 = C0495yd.UU[i13 % C0495yd.UU.length];
            int i14 = (s10 & s10) + (s10 | s10);
            int i15 = (i14 & i13) + (i14 | i13);
            int i16 = ((~i15) & s11) | ((~s11) & i15);
            iArr5[i13] = abstractC0283bUUU5.kj((i16 & iBj3) + (i16 | iBj3));
            int i17 = 1;
            while (i17 != 0) {
                int i18 = i13 ^ i17;
                i17 = (i13 & i17) << 1;
                i13 = i18;
            }
        }
        NAVIGATION_COLOR = new String(iArr5, 0, i13);
        short sUU4 = (short) (GZ.UU() ^ 22623);
        int iUU13 = GZ.UU();
        short s12 = (short) ((iUU13 | 26735) & ((~iUU13) | (~26735)));
        int[] iArr6 = new int["&A\u0017qM \u0014".length()];
        Xr xr6 = new Xr("&A\u0017qM \u0014");
        int i19 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6);
            short s13 = C0495yd.UU[i19 % C0495yd.UU.length];
            int i20 = (i19 * s12) + sUU4;
            iArr6[i19] = abstractC0283bUUU6.kj(iBj4 - ((s13 | i20) & ((~s13) | (~i20))));
            i19++;
        }
        MESSAGE_EVENT = new String(iArr6, 0, i19);
        short sUU5 = (short) (Xe.UU() ^ (-32713));
        int[] iArr7 = new int["\u001a\u0013\u0013\u0019\u0012\u0002\u001f\u0015.\u0018\u0018\u001b$\f -2'1%4\u00176)7\u0007*<299".length()];
        Xr xr7 = new Xr("\u001a\u0013\u0013\u0019\u0012\u0002\u001f\u0015.\u0018\u0018\u001b$\f -2'1%4\u00176)7\u0007*<299");
        int i21 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            short s14 = sUU5;
            int i22 = i21;
            while (i22 != 0) {
                int i23 = s14 ^ i22;
                i22 = (s14 & i22) << 1;
                s14 = i23 == true ? 1 : 0;
            }
            iArr7[i21] = abstractC0283bUUU7.kj(iBj5 - s14);
            i21++;
        }
        MEDIA_PLAYBACK_REQUIRES_USER_ACTION = new String(iArr7, 0, i21);
        int iUU14 = Xe.UU();
        short s15 = (short) ((iUU14 | (-8265)) & ((~iUU14) | (~(-8265))));
        short sUU6 = (short) (Xe.UU() ^ (-12426));
        int[] iArr8 = new int["*P$TU(YW`]P^".length()];
        Xr xr8 = new Xr("*P$TU(YW`]P^");
        int i24 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            iArr8[i24] = abstractC0283bUUU8.kj((abstractC0283bUUU8.bj(iHm8) - ((s15 & i24) + (s15 | i24))) + sUU6);
            i24++;
        }
        LOG_TAG = new String(iArr8, 0, i24);
        int iUU15 = C0333iU.UU();
        short s16 = (short) ((iUU15 | 15136) & ((~iUU15) | (~15136)));
        int iUU16 = C0333iU.UU();
        LOCATION = TL.JU("\u0007a\u0015O\"O\u0011P", s16, (short) (((~18355) & iUU16) | ((~iUU16) & 18355)));
        int iUU17 = Xe.UU();
        LOAD_STOP_EVENT = C0520zr.VU("'dB$x<ap", (short) (((~(-20912)) & iUU17) | ((~iUU17) & (-20912))));
        LOAD_START_EVENT = ServiceConnectionC0361kT.gU("uwhjxxdtu", (short) (KK.UU() ^ (-15295)));
        int iUU18 = Bf.UU();
        short s17 = (short) (((~(-15418)) & iUU18) | ((~iUU18) & (-15418)));
        int[] iArr9 = new int["uwhjkmqkth".length()];
        Xr xr9 = new Xr("uwhjkmqkth");
        int i25 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj6 = abstractC0283bUUU9.bj(iHm9);
            int i26 = (s17 & s17) + (s17 | s17) + i25;
            iArr9[i25] = abstractC0283bUUU9.kj((i26 & iBj6) + (i26 | iBj6));
            i25 = (i25 & 1) + (i25 | 1);
        }
        LOAD_FINISH_EVENT = new String(iArr9, 0, i25);
        int iUU19 = Xe.UU();
        LOAD_ERROR_EVENT = C0300eb.QU("BF9=7EFD@", (short) ((iUU19 | (-1566)) & ((~iUU19) | (~(-1566)))));
        short sUU7 = (short) (C0333iU.UU() ^ 31113);
        int iUU20 = C0333iU.UU();
        LEFT_TO_RIGHT = C0290cX.uU("`XXed^`VSS^", sUU7, (short) (((~14516) & iUU20) | ((~iUU20) & 14516)));
        HIDE_URL = C0470xS.kU("$&\"$53.%%7", (short) (ZK.UU() ^ 20577));
        int iUU21 = C0333iU.UU();
        short s18 = (short) ((iUU21 | 23344) & ((~iUU21) | (~23344)));
        short sUU8 = (short) (C0333iU.UU() ^ 31777);
        int[] iArr10 = new int["KKEEM?SEB;MAFD7IGF@>B".length()];
        Xr xr10 = new Xr("KKEEM?SEB;MAFD7IGF@>B");
        int i27 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            int iBj7 = abstractC0283bUUU10.bj(iHm10);
            short s19 = s18;
            int i28 = i27;
            while (i28 != 0) {
                int i29 = s19 ^ i28;
                i28 = (s19 & i28) << 1;
                s19 = i29 == true ? 1 : 0;
            }
            while (iBj7 != 0) {
                int i30 = s19 ^ iBj7;
                iBj7 = (s19 & iBj7) << 1;
                s19 = i30 == true ? 1 : 0;
            }
            iArr10[i27] = abstractC0283bUUU10.kj((s19 & sUU8) + (s19 | sUU8));
            i27++;
        }
        HIDE_NAVIGATION = new String(iArr10, 0, i27);
        short sUU9 = (short) (Xe.UU() ^ (-6902));
        int[] iArr11 = new int["|~z{}\b".length()];
        Xr xr11 = new Xr("|~z{}\b");
        short s20 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int iBj8 = abstractC0283bUUU11.bj(iHm11);
            short s21 = sUU9;
            int i31 = sUU9;
            while (i31 != 0) {
                int i32 = s21 ^ i31;
                i31 = (s21 & i31) << 1;
                s21 = i32 == true ? 1 : 0;
            }
            iArr11[s20] = abstractC0283bUUU11.kj(iBj8 - ((s21 & s20) + (s21 | s20)));
            s20 = (s20 & 1) + (s20 | 1);
        }
        HIDDEN = new String(iArr11, 0, s20);
        int iUU22 = C0333iU.UU();
        short s22 = (short) ((iUU22 | 29230) & ((~iUU22) | (~29230)));
        int iUU23 = C0333iU.UU();
        short s23 = (short) ((iUU23 | 14358) & ((~iUU23) | (~14358)));
        int[] iArr12 = new int["K~}v6\u0016\u0019g18Zk".length()];
        Xr xr12 = new Xr("K~}v6\u0016\u0019g18Zk");
        short s24 = 0;
        while (xr12.zm()) {
            int iHm12 = xr12.hm();
            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
            int iBj9 = abstractC0283bUUU12.bj(iHm12);
            short s25 = C0495yd.UU[s24 % C0495yd.UU.length];
            int i33 = s22 + s22;
            int i34 = s24 * s23;
            while (i34 != 0) {
                int i35 = i33 ^ i34;
                i34 = (i33 & i34) << 1;
                i33 = i35;
            }
            int i36 = ((~i33) & s25) | ((~s25) & i33);
            while (iBj9 != 0) {
                int i37 = i36 ^ iBj9;
                iBj9 = (i36 & iBj9) << 1;
                i36 = i37;
            }
            iArr12[s24] = abstractC0283bUUU12.kj(i36);
            int i38 = 1;
            while (i38 != 0) {
                int i39 = s24 ^ i38;
                i38 = (s24 & i38) << 1;
                s24 = i39 == true ? 1 : 0;
            }
        }
        HARDWARE_BACK_BUTTON = new String(iArr12, 0, s24);
        short sUU10 = (short) (Bf.UU() ^ (-22233));
        int[] iArr13 = new int["8BCI;I;H6:>".length()];
        Xr xr13 = new Xr("8BCI;I;H6:>");
        int i40 = 0;
        while (xr13.zm()) {
            int iHm13 = xr13.hm();
            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
            iArr13[i40] = abstractC0283bUUU13.kj(abstractC0283bUUU13.bj(iHm13) - ((sUU10 | i40) & ((~sUU10) | (~i40))));
            i40++;
        }
        FOOTER_COLOR = new String(iArr13, 0, i40);
        short sUU11 = (short) (Bf.UU() ^ (-5559));
        short sUU12 = (short) (Bf.UU() ^ (-26094));
        int[] iArr14 = new int["N-\u0011mD9".length()];
        Xr xr14 = new Xr("N-\u0011mD9");
        short s26 = 0;
        while (xr14.zm()) {
            int iHm14 = xr14.hm();
            AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
            int iBj10 = abstractC0283bUUU14.bj(iHm14);
            int i41 = s26 * sUU12;
            iArr14[s26] = abstractC0283bUUU14.kj(iBj10 - (((~sUU11) & i41) | ((~i41) & sUU11)));
            s26 = (s26 & 1) + (s26 | 1);
        }
        FOOTER = new String(iArr14, 0, s26);
        short sUU13 = (short) (GZ.UU() ^ 21941);
        int iUU24 = GZ.UU();
        short s27 = (short) ((iUU24 | 1905) & ((~iUU24) | (~1905)));
        int[] iArr15 = new int["9M?K".length()];
        Xr xr15 = new Xr("9M?K");
        short s28 = 0;
        while (xr15.zm()) {
            int iHm15 = xr15.hm();
            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
            iArr15[s28] = abstractC0283bUUU15.kj((abstractC0283bUUU15.bj(iHm15) - ((sUU13 & s28) + (sUU13 | s28))) - s27);
            s28 = (s28 & 1) + (s28 | 1);
        }
        EXIT_EVENT = new String(iArr15, 0, s28);
        int iUU25 = ZK.UU();
        CLOSE_BUTTON_COLOR = QS.PU("\u000f\u0017\u0019\u001c\r\t\u001b\u0019\u0018\u0012\u0010\u0004\u000f\u000b\r\u000f", (short) (((~26192) & iUU25) | ((~iUU25) & 26192)));
        int iUU26 = Xe.UU();
        CLOSE_BUTTON_CAPTION = Lq.xU("\u001ds\u00070t\u0017\u0014|4`cpY`F\u0018j]", (short) ((iUU26 | (-4357)) & ((~iUU26) | (~(-4357)))));
        int iUU27 = Bf.UU();
        CLEAR_SESSION_CACHE = LX.pU("b>FJ2W%TOc\u000bPW-\rsM", (short) ((iUU27 | (-30963)) & ((~iUU27) | (~(-30963)))), (short) (Bf.UU() ^ (-3554)));
        int iUU28 = KK.UU();
        CLEAR_DATA = C0470xS.UU("\b\u0012\f\t\u001b\u000e\f \u000e", (short) (((~(-6041)) & iUU28) | ((~iUU28) & (-6041))));
        int iUU29 = ZK.UU();
        short s29 = (short) (((~18257) & iUU29) | ((~iUU29) & 18257));
        int iUU30 = ZK.UU();
        short s30 = (short) (((~20785) & iUU30) | ((~iUU30) & 20785));
        int[] iArr16 = new int["/930B436<:".length()];
        Xr xr16 = new Xr("/930B436<:");
        int i42 = 0;
        while (xr16.zm()) {
            int iHm16 = xr16.hm();
            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
            int iBj11 = abstractC0283bUUU16.bj(iHm16);
            short s31 = s29;
            int i43 = i42;
            while (i43 != 0) {
                int i44 = s31 ^ i43;
                i43 = (s31 & i43) << 1;
                s31 = i44 == true ? 1 : 0;
            }
            iArr16[i42] = abstractC0283bUUU16.kj((iBj11 - s31) + s30);
            int i45 = 1;
            while (i45 != 0) {
                int i46 = i42 ^ i45;
                i45 = (i42 & i45) << 1;
                i42 = i46;
            }
        }
        CLEAR_ALL_CACHE = new String(iArr16, 0, i42);
        int iUU31 = qd.UU();
        BEFORELOAD = TL.JU("cF\"\rh>\u001f\u0006R7", (short) (((~(-32451)) & iUU31) | ((~iUU31) & (-32451))), (short) (qd.UU() ^ (-19189)));
        String[] strArr = new String[3];
        int iUU32 = C0478xe.UU();
        short s32 = (short) (((~(-16416)) & iUU32) | ((~iUU32) & (-16416)));
        int[] iArr17 = new int[">*gC".length()];
        Xr xr17 = new Xr(">*gC");
        short s33 = 0;
        while (xr17.zm()) {
            int iHm17 = xr17.hm();
            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
            iArr17[s33] = abstractC0283bUUU17.kj(abstractC0283bUUU17.bj(iHm17) - (C0495yd.UU[s33 % C0495yd.UU.length] ^ ((s32 & s33) + (s32 | s33))));
            s33 = (s33 & 1) + (s33 | 1);
        }
        strArr[0] = new String(iArr17, 0, s33);
        short sUU14 = (short) (C0478xe.UU() ^ (-21609));
        int[] iArr18 = new int["\u0004\u0004w\u007f\u0001~w{\u0001".length()];
        Xr xr18 = new Xr("\u0004\u0004w\u007f\u0001~w{\u0001");
        short s34 = 0;
        while (xr18.zm()) {
            int iHm18 = xr18.hm();
            AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
            int iBj12 = abstractC0283bUUU18.bj(iHm18);
            int i47 = sUU14 + s34;
            iArr18[s34] = abstractC0283bUUU18.kj((i47 & iBj12) + (i47 | iBj12));
            s34 = (s34 & 1) + (s34 | 1);
        }
        strArr[1] = new String(iArr18, 0, s34);
        int iUU33 = C0333iU.UU();
        strArr[2] = C0317gZ.KU("\u001f##'\u0019+(*''", (short) ((iUU33 | 9109) & ((~iUU33) | (~9109))));
        URL_DOMAIN = strArr;
        String[] strArr2 = new String[1];
        short sUU15 = (short) (Xe.UU() ^ (-28271));
        int[] iArr19 = new int["\u000ezvvzr\u0005".length()];
        Xr xr19 = new Xr("\u000ezvvzr\u0005");
        int i48 = 0;
        while (xr19.zm()) {
            int iHm19 = xr19.hm();
            AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
            iArr19[i48] = abstractC0283bUUU19.kj(((sUU15 | i48) & ((~sUU15) | (~i48))) + abstractC0283bUUU19.bj(iHm19));
            i48++;
        }
        strArr2[0] = new String(iArr19, 0, i48);
        URL_DOMAIN_EXCLUDE = strArr2;
        String[] strArr3 = new String[5];
        int iUU34 = Xe.UU();
        strArr3[0] = C0290cX.uU("z</0", (short) (((~(-6956)) & iUU34) | ((~iUU34) & (-6956))), (short) (Xe.UU() ^ (-21510)));
        int iUU35 = ZK.UU();
        strArr3[1] = C0470xS.kU("H\u007f\f\u0001", (short) (((~12169) & iUU35) | ((~iUU35) & 12169)));
        int iUU36 = Xe.UU();
        short s35 = (short) (((~(-18225)) & iUU36) | ((~iUU36) & (-18225)));
        int iUU37 = Xe.UU();
        short s36 = (short) ((iUU37 | (-19092)) & ((~iUU37) | (~(-19092))));
        int[] iArr20 = new int["\rBL?S".length()];
        Xr xr20 = new Xr("\rBL?S");
        short s37 = 0;
        while (xr20.zm()) {
            int iHm20 = xr20.hm();
            AbstractC0283bU abstractC0283bUUU20 = AbstractC0283bU.UU(iHm20);
            int iBj13 = abstractC0283bUUU20.bj(iHm20);
            int i49 = (s35 & s37) + (s35 | s37);
            while (iBj13 != 0) {
                int i50 = i49 ^ iBj13;
                iBj13 = (i49 & iBj13) << 1;
                i49 = i50;
            }
            iArr20[s37] = abstractC0283bUUU20.kj(i49 + s36);
            s37 = (s37 & 1) + (s37 | 1);
        }
        strArr3[2] = new String(iArr20, 0, s37);
        int iUU38 = Xe.UU();
        short s38 = (short) ((iUU38 | (-950)) & ((~iUU38) | (~(-950))));
        int[] iArr21 = new int["]+\u001b#".length()];
        Xr xr21 = new Xr("]+\u001b#");
        int i51 = 0;
        while (xr21.zm()) {
            int iHm21 = xr21.hm();
            AbstractC0283bU abstractC0283bUUU21 = AbstractC0283bU.UU(iHm21);
            int iBj14 = abstractC0283bUUU21.bj(iHm21);
            int i52 = (s38 & s38) + (s38 | s38);
            int i53 = i51;
            while (i53 != 0) {
                int i54 = i52 ^ i53;
                i53 = (i52 & i53) << 1;
                i52 = i54;
            }
            iArr21[i51] = abstractC0283bUUU21.kj(iBj14 - i52);
            i51++;
        }
        strArr3[3] = new String(iArr21, 0, i51);
        short sUU16 = (short) (KK.UU() ^ (-32700));
        int iUU39 = KK.UU();
        short s39 = (short) (((~(-19792)) & iUU39) | ((~iUU39) & (-19792)));
        int[] iArr22 = new int["\u000bT7\u0016n#\u000b`[\n".length()];
        Xr xr22 = new Xr("\u000bT7\u0016n#\u000b`[\n");
        int i55 = 0;
        while (xr22.zm()) {
            int iHm22 = xr22.hm();
            AbstractC0283bU abstractC0283bUUU22 = AbstractC0283bU.UU(iHm22);
            int iBj15 = abstractC0283bUUU22.bj(iHm22);
            short s40 = C0495yd.UU[i55 % C0495yd.UU.length];
            int i56 = (sUU16 & sUU16) + (sUU16 | sUU16) + (i55 * s39);
            iArr22[i55] = abstractC0283bUUU22.kj(((s40 | i56) & ((~s40) | (~i56))) + iBj15);
            i55++;
        }
        strArr3[4] = new String(iArr22, 0, i55);
        URL_EXTERNAL_OPEN = strArr3;
        String[] strArr4 = new String[4];
        int iUU40 = GZ.UU();
        strArr4[0] = uq.vU("\u0010\u0006{\u000e\u0006", (short) ((iUU40 | 1545) & ((~iUU40) | (~1545))));
        short sUU17 = (short) (KK.UU() ^ (-13260));
        int iUU41 = KK.UU();
        short s41 = (short) ((iUU41 | (-5956)) & ((~iUU41) | (~(-5956))));
        int[] iArr23 = new int["\u001eA`8p\u007fT".length()];
        Xr xr23 = new Xr("\u001eA`8p\u007fT");
        int i57 = 0;
        while (xr23.zm()) {
            int iHm23 = xr23.hm();
            AbstractC0283bU abstractC0283bUUU23 = AbstractC0283bU.UU(iHm23);
            iArr23[i57] = abstractC0283bUUU23.kj(abstractC0283bUUU23.bj(iHm23) - ((i57 * s41) ^ sUU17));
            i57++;
        }
        strArr4[1] = new String(iArr23, 0, i57);
        int iUU42 = C0478xe.UU();
        short s42 = (short) (((~(-32067)) & iUU42) | ((~iUU42) & (-32067)));
        int iUU43 = C0478xe.UU();
        short s43 = (short) ((iUU43 | (-14651)) & ((~iUU43) | (~(-14651))));
        int[] iArr24 = new int["vxnxTz`\b\u0003\u0005v\u007f".length()];
        Xr xr24 = new Xr("vxnxTz`\b\u0003\u0005v\u007f");
        short s44 = 0;
        while (xr24.zm()) {
            int iHm24 = xr24.hm();
            AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
            iArr24[s44] = abstractC0283bUUU24.kj((abstractC0283bUUU24.bj(iHm24) - ((s42 & s44) + (s42 | s44))) - s43);
            int i58 = 1;
            while (i58 != 0) {
                int i59 = s44 ^ i58;
                i58 = (s44 & i58) << 1;
                s44 = i59 == true ? 1 : 0;
            }
        }
        strArr4[2] = new String(iArr24, 0, s44);
        int iUU44 = Xe.UU();
        strArr4[3] = QS.PU("@22=/<0", (short) ((iUU44 | (-22530)) & ((~iUU44) | (~(-22530)))));
        MORE_MENU_ITEMS = strArr4;
        DEFAULT_HARDWARE_BACK = true;
        String[] strArr5 = new String[5];
        int iUU45 = Bf.UU();
        short s45 = (short) (((~(-17601)) & iUU45) | ((~iUU45) & (-17601)));
        int[] iArr25 = new int["x3d\t\u000bdK#q\u0001y\u0011Yvf}@]".length()];
        Xr xr25 = new Xr("x3d\t\u000bdK#q\u0001y\u0011Yvf}@]");
        int i60 = 0;
        while (xr25.zm()) {
            int iHm25 = xr25.hm();
            AbstractC0283bU abstractC0283bUUU25 = AbstractC0283bU.UU(iHm25);
            int iBj16 = abstractC0283bUUU25.bj(iHm25);
            short s46 = C0495yd.UU[i60 % C0495yd.UU.length];
            int i61 = (s45 & s45) + (s45 | s45) + i60;
            int i62 = ((~i61) & s46) | ((~s46) & i61);
            while (iBj16 != 0) {
                int i63 = i62 ^ iBj16;
                iBj16 = (i62 & iBj16) << 1;
                i62 = i63;
            }
            iArr25[i60] = abstractC0283bUUU25.kj(i62);
            int i64 = 1;
            while (i64 != 0) {
                int i65 = i60 ^ i64;
                i64 = (i60 & i64) << 1;
                i60 = i65;
            }
        }
        strArr5[0] = new String(iArr25, 0, i60);
        int iUU46 = Xe.UU();
        short s47 = (short) ((iUU46 | (-10654)) & ((~iUU46) | (~(-10654))));
        int iUU47 = Xe.UU();
        short s48 = (short) ((iUU47 | (-6716)) & ((~iUU47) | (~(-6716))));
        int[] iArr26 = new int["p\u007fM8\u001b*nD?\u0012\u0016B".length()];
        Xr xr26 = new Xr("p\u007fM8\u001b*nD?\u0012\u0016B");
        short s49 = 0;
        while (xr26.zm()) {
            int iHm26 = xr26.hm();
            AbstractC0283bU abstractC0283bUUU26 = AbstractC0283bU.UU(iHm26);
            iArr26[s49] = abstractC0283bUUU26.kj(abstractC0283bUUU26.bj(iHm26) - (C0495yd.UU[s49 % C0495yd.UU.length] ^ ((s49 * s48) + s47)));
            s49 = (s49 & 1) + (s49 | 1);
        }
        strArr5[1] = new String(iArr26, 0, s49);
        short sUU18 = (short) (Xe.UU() ^ (-16321));
        int[] iArr27 = new int["\"\u0016, \u001f\u001a.$++ 44511'426:".length()];
        Xr xr27 = new Xr("\"\u0016, \u001f\u001a.$++ 44511'426:");
        int i66 = 0;
        while (xr27.zm()) {
            int iHm27 = xr27.hm();
            AbstractC0283bU abstractC0283bUUU27 = AbstractC0283bU.UU(iHm27);
            int iBj17 = abstractC0283bUUU27.bj(iHm27);
            short s50 = sUU18;
            int i67 = i66;
            while (i67 != 0) {
                int i68 = s50 ^ i67;
                i67 = (s50 & i67) << 1;
                s50 = i68 == true ? 1 : 0;
            }
            iArr27[i66] = abstractC0283bUUU27.kj(iBj17 - s50);
            i66 = (i66 & 1) + (i66 | 1);
        }
        strArr5[2] = new String(iArr27, 0, i66);
        short sUU19 = (short) (Xe.UU() ^ (-17344));
        int iUU48 = Xe.UU();
        strArr5[3] = ServiceConnectionC0361kT.XU("HRV[NL``a]]S`^bf", sUU19, (short) (((~(-5886)) & iUU48) | ((~iUU48) & (-5886))));
        short sUU20 = (short) (C0478xe.UU() ^ (-7720));
        int iUU49 = C0478xe.UU();
        strArr5[4] = TL.JU("9\u001d{[J2\u0002HcA\u0003", sUU20, (short) ((iUU49 | (-17330)) & ((~iUU49) | (~(-17330)))));
        customizableOptions = Arrays.asList(strArr5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    protected static void changeButtonState(Activity activity, ImageButton imageButton, boolean z, String str) {
        imageButton.setEnabled(z);
        Resources resources = activity.getResources();
        if (!z) {
            StringBuilder sbAppend = new StringBuilder().append(str);
            short sUU = (short) (KK.UU() ^ (-16029));
            int[] iArr = new int["2\u0001\u0016BO\u0013\u0003J\u001e".length()];
            Xr xr = new Xr("2\u0001\u0016BO\u0013\u0003J\u001e");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[s % C0495yd.UU.length];
                int i = sUU + s;
                iArr[s] = abstractC0283bUUU.kj(iBj - ((s2 | i) & ((~s2) | (~i))));
                s = (s & 1) + (s | 1);
            }
            str = sbAppend.append(new String(iArr, 0, s)).toString();
        }
        short sUU2 = (short) (C0333iU.UU() ^ 21329);
        int[] iArr2 = new int["\\iWlUU^V".length()];
        Xr xr2 = new Xr("\\iWlUU^V");
        int i2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i2] = abstractC0283bUUU2.kj((sUU2 & i2) + (sUU2 | i2) + abstractC0283bUUU2.bj(iHm2));
            i2++;
        }
        int identifier = resources.getIdentifier(str, new String(iArr2, 0, i2), activity.getPackageName());
        if (identifier != 0) {
            imageButton.setImageResource(identifier);
        }
    }

    private boolean doCopyURL() {
        AppCompatActivity activity = this.f221cordova.getActivity();
        int iUU = Xe.UU();
        ((ClipboardManager) activity.getSystemService(C0317gZ.KU("BJFL=I:J;", (short) (((~(-17342)) & iUU) | ((~iUU) & (-17342)))))).setPrimaryClip(ClipData.newPlainText(this.inAppWebView.getUrl(), this.inAppWebView.getUrl()));
        return true;
    }

    private boolean doOpenSystemBrowser() {
        openExternal(this.inAppWebView.getUrl());
        return true;
    }

    private boolean doRefresh() {
        this.inAppWebView.reload();
        return true;
    }

    private boolean doShare() {
        Intent intent = new Intent();
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-31306)) & ((~iUU) | (~(-31306))));
        int[] iArr = new int["(6)82-%o(.1#)0f\u001b:L>EA\u0002$\u0017\u001d\u0014".length()];
        Xr xr = new Xr("(6)82-%o(.1#)0f\u001b:L>EA\u0002$\u0017\u001d\u0014");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (s | i) & ((~s) | (~i));
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            i++;
        }
        intent.setAction(new String(iArr, 0, i));
        intent.putExtra(C0290cX.uU("<H=JF?9\u0002<@E5=Bz1C>;)t\u001a\n\u001c\u0017", (short) (GZ.UU() ^ 6898), (short) (GZ.UU() ^ 21820)), this.inAppWebView.getUrl());
        int iUU2 = GZ.UU();
        short s2 = (short) (((~21911) & iUU2) | ((~iUU2) & 21911));
        int[] iArr2 = new int["I;OL\bJG=FL".length()];
        Xr xr2 = new Xr("I;OL\bJG=FL");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int i4 = s2 + s2;
            iArr2[i3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (((i4 & s2) + (i4 | s2)) + i3));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i3 ^ i5;
                i5 = (i3 & i5) << 1;
                i3 = i6;
            }
        }
        intent.setType(new String(iArr2, 0, i3));
        this.f221cordova.getActivity().startActivity(Intent.createChooser(intent, this.inAppWebView.getTitle()));
        return true;
    }

    private InAppBrowser getInAppBrowser() {
        return this;
    }

    public static String getResourceString(Activity activity, String str) {
        Resources resources = activity.getResources();
        return resources.getString(resources.getIdentifier(str, C0388nq.GU("OOLBF>", (short) (C0333iU.UU() ^ 19079), (short) (C0333iU.UU() ^ 2733)), activity.getPackageName()));
    }

    private boolean getShowLocationBar() {
        return this.showLocationBar;
    }

    private void goForward() {
        if (this.inAppWebView.canGoForward()) {
            this.inAppWebView.goForward();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void injectDeferredObject(final String str, String str2) {
        if (this.inAppWebView == null) {
            int iUU = Bf.UU();
            String strBU = C0470xS.bU("Ci=mnArpyviw", (short) ((iUU | (-30961)) & ((~iUU) | (~(-30961)))));
            short sUU = (short) (KK.UU() ^ (-17519));
            int iUU2 = KK.UU();
            LOG.d(strBU, XW.jU("h<p[\u001c>~skQt\u001f\u001bw\u000f\u000b\u0003qCUok\u000b:9?\u0019i.l0Y\\!{}vy\u0010\u0019j", sUU, (short) (((~(-20894)) & iUU2) | ((~iUU2) & (-20894)))));
            return;
        }
        if (str2 != null) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(str);
            String string = jSONArray.toString();
            str = String.format(str2, string.substring(1, string.length() - 1));
        }
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.inappbrowser.InAppBrowser.5
            @Override // java.lang.Runnable
            public void run() {
                InAppBrowser.this.inAppWebView.evaluateJavascript(str, null);
            }
        });
    }

    private void more(View view) {
        PopupMenu popupMenu = new PopupMenu(this.f221cordova.getActivity(), view);
        int i = 0;
        while (true) {
            String[] strArr = MORE_MENU_ITEMS;
            if (i >= strArr.length) {
                popupMenu.setOnMenuItemClickListener(new AnonymousClass8());
                popupMenu.show();
                return;
            }
            popupMenu.getMenu().add(1, i + 100, i, getResourceString(this.f221cordova.getActivity(), strArr[i]));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fe  */
    /* JADX WARN: Type inference failed for: r0v42, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void navigate(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.inappbrowser.InAppBrowser.navigate(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    private void openExternalExcludeCurrentApp(Intent intent) {
        String packageName = this.f221cordova.getActivity().getPackageName();
        List<ResolveInfo> listQueryIntentActivities = this.f221cordova.getActivity().getPackageManager().queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        ?? r5 = false;
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (packageName.equals(resolveInfo.activityInfo.packageName)) {
                r5 = true;
            } else {
                Intent intent2 = (Intent) intent.clone();
                intent2.setPackage(resolveInfo.activityInfo.packageName);
                arrayList.add(intent2);
            }
        }
        if (!r5 == true || arrayList.size() == 0) {
            this.f221cordova.getActivity().startActivity(intent);
            return;
        }
        if (arrayList.size() == 1) {
            this.f221cordova.getActivity().startActivity((Intent) arrayList.get(0));
            return;
        }
        if (arrayList.size() > 0) {
            Intent intentCreateChooser = Intent.createChooser((Intent) arrayList.remove(arrayList.size() - 1), null);
            Parcelable[] parcelableArr = (Parcelable[]) arrayList.toArray(new Parcelable[0]);
            short sUU = (short) (GZ.UU() ^ 16854);
            int[] iArr = new int["wS]\n\u0019?\u0006^e>B\u0011ii+@)\u0017\\\u0013\u001b\u0002TKR;\u0015EJ\u0006fL%\u0010\u0019U".length()];
            Xr xr = new Xr("wS]\n\u0019?\u0006^e>B\u0011ii+@)\u0017\\\u0013\u001b\u0002TKR;\u0015EJ\u0006fL%\u0010\u0019U");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[s % C0495yd.UU.length];
                short s3 = sUU;
                int i = sUU;
                while (i != 0) {
                    int i2 = s3 ^ i;
                    i = (s3 & i) << 1;
                    s3 = i2 == true ? 1 : 0;
                }
                int i3 = s3 + s;
                int i4 = (s2 | i3) & ((~s2) | (~i3));
                while (iBj != 0) {
                    int i5 = i4 ^ iBj;
                    iBj = (i4 & iBj) << 1;
                    i4 = i5;
                }
                iArr[s] = abstractC0283bUUU.kj(i4);
                s = (s & 1) + (s | 1);
            }
            intentCreateChooser.putExtra(new String(iArr, 0, s), parcelableArr);
            this.f221cordova.getActivity().startActivity(intentCreateChooser);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [int] */
    /* JADX WARN: Type inference failed for: r0v60, types: [int] */
    private HashMap<String, String> parseFeature(String str) {
        int iUU = C0478xe.UU();
        short s = (short) (((~(-23507)) & iUU) | ((~iUU) & (-23507)));
        int iUU2 = C0478xe.UU();
        short s2 = (short) (((~(-27598)) & iUU2) | ((~iUU2) & (-27598)));
        int[] iArr = new int["_qzv".length()];
        Xr xr = new Xr("_qzv");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s3 % C0495yd.UU.length] ^ ((i & s) + (i | s))));
            s3 = (s3 & 1) + (s3 | 1);
        }
        if (str.equals(new String(iArr, 0, s3))) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        StringTokenizer stringTokenizer = new StringTokenizer(str, C0470xS.UU("\u001f", (short) (C0478xe.UU() ^ (-3967))));
        while (stringTokenizer.hasMoreElements()) {
            String strNextToken = stringTokenizer.nextToken();
            short sUU = (short) (C0478xe.UU() ^ (-18038));
            short sUU2 = (short) (C0478xe.UU() ^ (-6899));
            int[] iArr2 = new int["x".length()];
            Xr xr2 = new Xr("x");
            int i2 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i2] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((sUU & i2) + (sUU | i2))) + sUU2);
                i2++;
            }
            StringTokenizer stringTokenizer2 = new StringTokenizer(strNextToken, new String(iArr2, 0, i2));
            if (stringTokenizer2.hasMoreElements()) {
                String strNextToken2 = stringTokenizer2.nextToken();
                String strNextToken3 = stringTokenizer2.nextToken();
                if (!customizableOptions.contains(strNextToken2)) {
                    short sUU3 = (short) (C0478xe.UU() ^ (-24788));
                    int iUU3 = C0478xe.UU();
                    String strJU = TL.JU("\u0019d\u001b", sUU3, (short) (((~(-5448)) & iUU3) | ((~iUU3) & (-5448))));
                    if (!strNextToken3.equals(strJU)) {
                        short sUU4 = (short) (KK.UU() ^ (-7130));
                        int[] iArr3 = new int["J\u0014".length()];
                        Xr xr3 = new Xr("J\u0014");
                        short s4 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj = abstractC0283bUUU3.bj(iHm3);
                            short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
                            int i3 = sUU4 + s4;
                            iArr3[s4] = abstractC0283bUUU3.kj(iBj - ((s5 | i3) & ((~s5) | (~i3))));
                            s4 = (s4 & 1) + (s4 | 1);
                        }
                        if (!strNextToken3.equals(new String(iArr3, 0, s4))) {
                            strNextToken3 = strJU;
                        }
                    }
                }
                map.put(strNextToken2, strNextToken3);
            }
        }
        return map;
    }

    private void sendUpdate(JSONObject jSONObject, boolean z) {
        sendUpdate(jSONObject, z, PluginResult.Status.OK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendUpdate(JSONObject jSONObject, boolean z, PluginResult.Status status) {
        if (this.callbackContext != null) {
            PluginResult pluginResult = new PluginResult(status, jSONObject);
            pluginResult.setKeepCallback(z);
            this.callbackContext.sendPluginResult(pluginResult);
            if (z) {
                return;
            }
            this.callbackContext = null;
        }
    }

    public boolean canGoBack() {
        return this.inAppWebView.canGoBack();
    }

    public void closeDialog() {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.inappbrowser.InAppBrowser.6
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                WebView webView = InAppBrowser.this.inAppWebView;
                if (webView == null) {
                    return;
                }
                webView.setWebViewClient(new WebViewClient() { // from class: org.apache.cordova.inappbrowser.InAppBrowser.6.1
                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView2, String str) {
                        if (InAppBrowser.this.dialog == null || InAppBrowser.this.f221cordova.getActivity().isFinishing()) {
                            return;
                        }
                        InAppBrowser.this.dialog.dismiss();
                        InAppBrowser.this.dialog = null;
                    }
                });
                int iUU = Xe.UU();
                webView.loadUrl(C0290cX.uU("\u001a\u001a&+)m\u0015\u001e\u0012\u001e\u001a", (short) (((~(-23155)) & iUU) | ((~iUU) & (-23155))), (short) (Xe.UU() ^ (-26965))));
                try {
                    JSONObject jSONObject = new JSONObject();
                    int iUU2 = Bf.UU();
                    String strKU = C0470xS.kU("@F>4", (short) ((iUU2 | (-31830)) & ((~iUU2) | (~(-31830)))));
                    short sUU = (short) (KK.UU() ^ (-3842));
                    int iUU3 = KK.UU();
                    jSONObject.put(strKU, C0388nq.GU("7I9C", sUU, (short) (((~(-13839)) & iUU3) | ((~iUU3) & (-13839)))));
                    InAppBrowser.m2135$$Nest$msendUpdate(InAppBrowser.this, jSONObject, false);
                } catch (JSONException unused) {
                    int iUU4 = C0478xe.UU();
                    short s = (short) (((~(-31576)) & iUU4) | ((~iUU4) & (-31576)));
                    int[] iArr = new int["4Z.^_2cajgZh".length()];
                    Xr xr = new Xr("4Z.^_2cajgZh");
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
                        int i4 = i;
                        while (i4 != 0) {
                            int i5 = s2 ^ i4;
                            i4 = (s2 & i4) << 1;
                            s2 = i5 == true ? 1 : 0;
                        }
                        iArr[i] = abstractC0283bUUU.kj(iBj - s2);
                        i = (i & 1) + (i | 1);
                    }
                    String str = new String(iArr, 0, i);
                    int iUU5 = Xe.UU();
                    short s3 = (short) (((~(-26718)) & iUU5) | ((~iUU5) & (-26718)));
                    int iUU6 = Xe.UU();
                    short s4 = (short) (((~(-31628)) & iUU6) | ((~iUU6) & (-31628)));
                    int[] iArr2 = new int["R@f#f\u0011d-mK al}|Je\u001e/".length()];
                    Xr xr2 = new Xr("R@f#f\u0011d-mK al}|Je\u001e/");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
                        short s7 = s3;
                        int i6 = s3;
                        while (i6 != 0) {
                            int i7 = s7 ^ i6;
                            i6 = (s7 & i6) << 1;
                            s7 = i7 == true ? 1 : 0;
                        }
                        int i8 = s6 ^ (s7 + (s5 * s4));
                        while (iBj2 != 0) {
                            int i9 = i8 ^ iBj2;
                            iBj2 = (i8 & iBj2) << 1;
                            i8 = i9;
                        }
                        iArr2[s5] = abstractC0283bUUU2.kj(i8);
                        int i10 = 1;
                        while (i10 != 0) {
                            int i11 = s5 ^ i10;
                            i10 = (s5 & i10) << 1;
                            s5 = i11 == true ? 1 : 0;
                        }
                    }
                    LOG.d(str, new String(iArr2, 0, s5));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARN: Type inference failed for: r0v125, types: [int] */
    /* JADX WARN: Type inference failed for: r0v185, types: [int] */
    /* JADX WARN: Type inference failed for: r0v76, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean execute(java.lang.String r14, org.apache.cordova.CordovaArgs r15, final org.apache.cordova.CallbackContext r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.inappbrowser.InAppBrowser.execute(java.lang.String, org.apache.cordova.CordovaArgs, org.apache.cordova.CallbackContext):boolean");
    }

    public void goBack() {
        if (this.inAppWebView.canGoBack()) {
            this.inAppWebView.goBack();
        }
    }

    public boolean hardwareBack() {
        return this.hadwareBackButton;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        ValueCallback<Uri[]> valueCallback;
        int iUU = ZK.UU();
        short s = (short) ((iUU | 27418) & ((~iUU) | (~27418)));
        short sUU = (short) (ZK.UU() ^ 9384);
        int[] iArr = new int["'K\u001dKJ\u001bJFMH9E".length()];
        Xr xr = new Xr("'K\u001dKJ\u001bJFMH9E");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s + s2;
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[s2] = abstractC0283bUUU.kj(i3 - sUU);
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str = new String(iArr, 0, s2);
        int iUU2 = ZK.UU();
        short s3 = (short) (((~19657) & iUU2) | ((~iUU2) & 19657));
        int[] iArr2 = new int["wwKn\u0001v\u0005x\u0005\u000bdx\b\u000b\u0003\f8A`\u000b\u000f=_\u000e\u0005\u0014\u0012\r\tEddH^X[U".length()];
        Xr xr2 = new Xr("wwKn\u0001v\u0005x\u0005\u000bdx\b\u000b\u0003\f8A`\u000b\u000f=_\u000e\u0005\u0014\u0012\r\tEddH^X[U");
        int i5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i6 = s3 + s3;
            int i7 = s3;
            while (i7 != 0) {
                int i8 = i6 ^ i7;
                i7 = (i6 & i7) << 1;
                i6 = i8;
            }
            int i9 = i5;
            while (i9 != 0) {
                int i10 = i6 ^ i9;
                i9 = (i6 & i9) << 1;
                i6 = i10;
            }
            iArr2[i5] = abstractC0283bUUU2.kj(iBj2 - i6);
            i5++;
        }
        LOG.d(str, new String(iArr2, 0, i5));
        if (i != 2 || (valueCallback = this.mUploadCallbackLollipop) == null) {
            super.onActivityResult(i, i2, intent);
        } else {
            valueCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i2, intent));
            this.mUploadCallbackLollipop = null;
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        closeDialog();
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onPause(boolean z) {
        if (this.shouldPauseInAppBrowser) {
            this.inAppWebView.onPause();
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onReset() {
        closeDialog();
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onResume(boolean z) {
        if (this.shouldPauseInAppBrowser) {
            this.inAppWebView.onResume();
        }
    }

    public String openExternal(String str) {
        try {
            int iUU = C0333iU.UU();
            short s = (short) ((iUU | 14827) & ((~iUU) | (~14827)));
            int iUU2 = C0333iU.UU();
            Intent intent = new Intent(C0388nq.GU(">J?LHA;\u0004>BG7?D|/0@497u\u001d\u000f\n\u001b", s, (short) (((~11937) & iUU2) | ((~iUU2) & 11937))));
            Uri uri = Uri.parse(str);
            int iUU3 = Xe.UU();
            if (C0470xS.bU("?CGA", (short) ((iUU3 | (-26928)) & ((~iUU3) | (~(-26928))))).equals(uri.getScheme())) {
                intent.setDataAndType(uri, this.webView.getResourceApi().getMimeType(uri));
            } else {
                intent.setData(uri);
            }
            short sUU = (short) (Bf.UU() ^ (-30735));
            int iUU4 = Bf.UU();
            short s2 = (short) (((~(-26630)) & iUU4) | ((~iUU4) & (-26630)));
            int[] iArr = new int["o{:CO{y;d\u0004,Dvb<wg pa}4=6d'\u000e\u0004n$n1E?".length()];
            Xr xr = new Xr("o{:CO{y;d\u0004,Dvb<wg pa}4=6d'\u000e\u0004n$n1E?");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[i % C0495yd.UU.length];
                int i2 = sUU + sUU;
                int i3 = i * s2;
                int i4 = (i2 & i3) + (i2 | i3);
                iArr[i] = abstractC0283bUUU.kj((((~i4) & s3) | ((~s3) & i4)) + iBj);
                i++;
            }
            intent.putExtra(new String(iArr, 0, i), this.f221cordova.getActivity().getPackageName());
            String packageName = this.f221cordova.getActivity().getPackageName();
            List<ResolveInfo> listQueryIntentActivities = this.f221cordova.getActivity().getPackageManager().queryIntentActivities(intent, 0);
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                if (packageName.equals(resolveInfo.activityInfo.packageName)) {
                    z = true;
                } else {
                    Intent intent2 = (Intent) intent.clone();
                    intent2.setPackage(resolveInfo.activityInfo.packageName);
                    arrayList.add(intent2);
                }
            }
            if (!z || arrayList.size() == 0) {
                this.f221cordova.getActivity().startActivity(intent);
                return "";
            }
            if (arrayList.size() == 1) {
                this.f221cordova.getActivity().startActivity((Intent) arrayList.get(0));
                return "";
            }
            if (arrayList.size() <= 0) {
                return "";
            }
            Intent intentCreateChooser = Intent.createChooser((Intent) arrayList.remove(arrayList.size() - 1), null);
            Parcelable[] parcelableArr = (Parcelable[]) arrayList.toArray(new Parcelable[0]);
            int iUU5 = C0333iU.UU();
            intentCreateChooser.putExtra(uq.vU("LZM\\VQI\u0014LRUGMT\u000bCspk[%AC?G=2>N9;BPZ]]", (short) ((iUU5 | 31266) & ((~iUU5) | (~31266)))), parcelableArr);
            this.f221cordova.getActivity().startActivity(intentCreateChooser);
            return "";
        } catch (RuntimeException e) {
            int iUU6 = C0333iU.UU();
            StringBuilder sbAppend = new StringBuilder(LK.qU("QA\u0018B>\u001dOIM\u0014J\n\u0016H0qv}E'6\u00062q;J@tMn-\u001b", (short) ((iUU6 | TypedValues.Position.TYPE_PERCENT_WIDTH) & ((~iUU6) | (~TypedValues.Position.TYPE_PERCENT_WIDTH))), (short) (C0333iU.UU() ^ 8034))).append(str);
            int iUU7 = Xe.UU();
            short s4 = (short) ((iUU7 | (-2553)) & ((~iUU7) | (~(-2553))));
            int iUU8 = Xe.UU();
            String string = sbAppend.append(C0368kv.BU(ExifInterface.LATITUDE_SOUTH, s4, (short) ((iUU8 | (-24571)) & ((~iUU8) | (~(-24571)))))).append(e.toString()).toString();
            int iUU9 = ZK.UU();
            short s5 = (short) ((iUU9 | 635) & ((~iUU9) | (~635)));
            int[] iArr2 = new int["Gk=kj;jfmhYe".length()];
            Xr xr2 = new Xr("Gk=kj;jfmhYe");
            int i5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i6 = s5 + s5;
                int i7 = (i6 & s5) + (i6 | s5);
                int i8 = i5;
                while (i8 != 0) {
                    int i9 = i7 ^ i8;
                    i8 = (i7 & i8) << 1;
                    i7 = i9;
                }
                while (iBj2 != 0) {
                    int i10 = i7 ^ iBj2;
                    iBj2 = (i7 & iBj2) << 1;
                    i7 = i10;
                }
                iArr2[i5] = abstractC0283bUUU2.kj(i7);
                i5++;
            }
            LOG.d(new String(iArr2, 0, i5), string);
            return e.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    /* JADX WARN: Type inference failed for: r0v53, types: [int] */
    public String openExternal(String str, boolean z) {
        try {
            int iUU = qd.UU();
            Intent intent = new Intent(Lq.xU("\u001b\u0002\u00063x\u0018~(\u001bCKVJF\u0014\"po=K\u0001\t\u0013\u0002Db", (short) ((iUU | (-17369)) & ((~iUU) | (~(-17369))))));
            Uri uri = Uri.parse(str);
            int iUU2 = GZ.UU();
            if (LX.pU("U@.\n", (short) ((iUU2 | 22924) & ((~iUU2) | (~22924))), (short) (GZ.UU() ^ 11197)).equals(uri.getScheme())) {
                intent.setDataAndType(uri, this.webView.getResourceApi().getMimeType(uri));
            } else {
                intent.setData(uri);
            }
            if (z) {
                intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            }
            short sUU = (short) (C0478xe.UU() ^ (-22623));
            int[] iArr = new int["MZY\u001bO]Tca\\X#Xigpm`n+_opmkfeyovvhso".length()];
            Xr xr = new Xr("MZY\u001bO]Tca\\X#Xigpm`n+_opmkfeyovvhso");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU & s) + (sUU | s)));
                s = (s & 1) + (s | 1);
            }
            intent.putExtra(new String(iArr, 0, s), this.f221cordova.getActivity().getPackageName());
            this.f221cordova.getActivity().startActivity(intent);
            return "";
        } catch (RuntimeException e) {
            int iUU3 = C0333iU.UU();
            StringBuilder sbAppend = new StringBuilder(ServiceConnectionC0361kT.XU("h\u000fb\u0013\u0014f\u0018\u0016\u001f\u001c\u000f\u001deLr!\" $R $\u0017\u001b!'!Z1/*^", (short) ((iUU3 | 16349) & ((~iUU3) | (~16349))), (short) (C0333iU.UU() ^ 22573))).append(str);
            int iUU4 = ZK.UU();
            short s2 = (short) (((~17402) & iUU4) | ((~iUU4) & 17402));
            short sUU2 = (short) (ZK.UU() ^ 3505);
            int[] iArr2 = new int["\f".length()];
            Xr xr2 = new Xr("\f");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                int i = s3 * sUU2;
                iArr2[s3] = abstractC0283bUUU2.kj(((i | s2) & ((~i) | (~s2))) + iBj);
                s3 = (s3 & 1) + (s3 | 1);
            }
            String string = sbAppend.append(new String(iArr2, 0, s3)).append(e.toString()).toString();
            int iUU5 = GZ.UU();
            LOG.d(C0520zr.VU("G! t2Ga4}\u001f\u0011>", (short) ((iUU5 | 19514) & ((~iUU5) | (~19514)))), string);
            return e.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v226, types: [int] */
    /* JADX WARN: Type inference failed for: r0v313, types: [int] */
    /* JADX WARN: Type inference failed for: r0v347, types: [int] */
    /* JADX WARN: Type inference failed for: r0v456, types: [int] */
    /* JADX WARN: Type inference failed for: r3v81, types: [org.json.JSONObject] */
    public String showWebPage(final String str, final String str2, String str3, HashMap<String, String> map) throws Exception {
        C0288bv c0288bv;
        DW dw;
        JSONArray jSONArray;
        this.showLocationBar = true;
        this.showZoomControls = true;
        this.openWindowHidden = false;
        this.mediaPlaybackRequiresUserGesture = false;
        int iUU = qd.UU();
        String str4 = map.get(ServiceConnectionC0361kT.gU("UMQPJNF", (short) ((iUU | (-24223)) & ((~iUU) | (~(-24223))))));
        short sUU = (short) (qd.UU() ^ (-6870));
        int[] iArr = new int["^IV".length()];
        Xr xr = new Xr("^IV");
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
            iArr[i] = abstractC0283bUUU.kj(i2 + iBj);
            i++;
        }
        String str5 = new String(iArr, 0, i);
        if (str5.equals(str4)) {
            if (!PinningUtils.isReady()) {
                try {
                    Context context = this.f221cordova.getContext();
                    String url = this.webView.getUrl();
                    try {
                        short sUU2 = (short) (ZK.UU() ^ 12062);
                        int[] iArr2 = new int["456n\u001c\u001f-0\u001e\u001c \u001b\u0012&\u0018'{702u:4:3/5/n,63K".length()];
                        Xr xr2 = new Xr("456n\u001c\u001f-0\u001e\u001c \u001b\u0012&\u0018'{702u:4:3/5/n,63K");
                        int i5 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            int i6 = ((~i5) & sUU2) | ((~sUU2) & i5);
                            while (iBj2 != 0) {
                                int i7 = i6 ^ iBj2;
                                iBj2 = (i6 & iBj2) << 1;
                                i6 = i7;
                            }
                            iArr2[i5] = abstractC0283bUUU2.kj(i6);
                            i5 = (i5 & 1) + (i5 | 1);
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(PinningUtils.getInputStream(context, url, new String(iArr2, 0, i5))));
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line).append(System.lineSeparator());
                            }
                            JSONObject jSONObject = new JSONObject(sb.toString());
                            try {
                                Iterator<String> itKeys = jSONObject.keys();
                                while (itKeys.hasNext()) {
                                    ?? jSONObject2 = jSONObject.getJSONObject(itKeys.next());
                                    int iUU2 = qd.UU();
                                    short s = (short) ((iUU2 | (-18766)) & ((~iUU2) | (~(-18766))));
                                    int iUU3 = qd.UU();
                                    short s2 = (short) (((~(-6595)) & iUU3) | ((~iUU3) & (-6595)));
                                    int[] iArr3 = new int["yq\u0003vr\u007f".length()];
                                    Xr xr3 = new Xr("yq\u0003vr\u007f");
                                    int i8 = 0;
                                    while (xr3.zm()) {
                                        int iHm3 = xr3.hm();
                                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                                        short s3 = s;
                                        int i9 = i8;
                                        while (i9 != 0) {
                                            int i10 = s3 ^ i9;
                                            i9 = (s3 & i9) << 1;
                                            s3 = i10 == true ? 1 : 0;
                                        }
                                        iArr3[i8] = abstractC0283bUUU3.kj((s3 + iBj3) - s2);
                                        i8 = (i8 & 1) + (i8 | 1);
                                    }
                                    String str6 = new String(iArr3, 0, i8);
                                    if (jSONObject2.has(str6)) {
                                        jSONArray = jSONObject2.getJSONArray(str6);
                                    } else {
                                        jSONArray = new JSONArray();
                                        jSONObject2.put(str6, jSONArray);
                                    }
                                    short sUU3 = (short) (qd.UU() ^ (-3539));
                                    int[] iArr4 = new int["kosm|".length()];
                                    Xr xr4 = new Xr("kosm|");
                                    int i11 = 0;
                                    while (xr4.zm()) {
                                        int iHm4 = xr4.hm();
                                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                        int iBj4 = abstractC0283bUUU4.bj(iHm4);
                                        int i12 = (sUU3 & sUU3) + (sUU3 | sUU3) + sUU3;
                                        int i13 = i11;
                                        while (i13 != 0) {
                                            int i14 = i12 ^ i13;
                                            i13 = (i12 & i13) << 1;
                                            i12 = i14;
                                        }
                                        iArr4[i11] = abstractC0283bUUU4.kj(iBj4 - i12);
                                        int i15 = 1;
                                        while (i15 != 0) {
                                            int i16 = i11 ^ i15;
                                            i15 = (i11 & i15) << 1;
                                            i11 = i16;
                                        }
                                    }
                                    String str7 = new String(iArr4, 0, i11);
                                    if (jSONObject2.has(str7)) {
                                        JSONArray jSONArray2 = jSONObject2.getJSONArray(str7);
                                        if (jSONArray2.length() > 0) {
                                            for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                                                String string = jSONArray2.getString(i17);
                                                try {
                                                    jSONArray.put(PinningUtils.computeHashFromCertFile(context, url, string));
                                                } catch (Exception e) {
                                                    int iUU4 = qd.UU();
                                                    String str8 = C0388nq.GU("htsoq\u001eik\\^bf^\u0016XYef\u0011VXZR&\u000b", (short) (((~(-12850)) & iUU4) | ((~iUU4) & (-12850))), (short) (qd.UU() ^ (-5814))) + string;
                                                    short sUU4 = (short) (C0478xe.UU() ^ (-15033));
                                                    int[] iArr5 = new int["_^".length()];
                                                    Xr xr5 = new Xr("_^");
                                                    int i18 = 0;
                                                    while (xr5.zm()) {
                                                        int iHm5 = xr5.hm();
                                                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                                        int iBj5 = abstractC0283bUUU5.bj(iHm5);
                                                        short s4 = sUU4;
                                                        int i19 = sUU4;
                                                        while (i19 != 0) {
                                                            int i20 = s4 ^ i19;
                                                            i19 = (s4 & i19) << 1;
                                                            s4 = i20 == true ? 1 : 0;
                                                        }
                                                        iArr5[i18] = abstractC0283bUUU5.kj(iBj5 - (s4 + i18));
                                                        i18++;
                                                    }
                                                    new String(iArr5, 0, i18);
                                                }
                                            }
                                        }
                                    }
                                }
                                PinningUtils.pinningConfig = jSONObject;
                                c0288bv = new C0288bv();
                                int iUU5 = qd.UU();
                                short s5 = (short) (((~(-5090)) & iUU5) | ((~iUU5) & (-5090)));
                                short sUU5 = (short) (qd.UU() ^ (-26609));
                                int[] iArr6 = new int["N.6LD\u0013^Hm]l(ih".length()];
                                Xr xr6 = new Xr("N.6LD\u0013^Hm]l(ih");
                                short s6 = 0;
                                while (xr6.zm()) {
                                    int iHm6 = xr6.hm();
                                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                    int iBj6 = abstractC0283bUUU6.bj(iHm6);
                                    short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                                    int i21 = s5 + s5 + (s6 * sUU5);
                                    iArr6[s6] = abstractC0283bUUU6.kj((((~i21) & s7) | ((~s7) & i21)) + iBj6);
                                    s6 = (s6 & 1) + (s6 | 1);
                                }
                                String str9 = new String(iArr6, 0, s6);
                                HW hw = new HW();
                                try {
                                    Iterator<String> itKeys2 = PinningUtils.pinningConfig.keys();
                                    while (itKeys2.hasNext()) {
                                        String next = itKeys2.next();
                                        JSONObject jSONObject3 = PinningUtils.pinningConfig.getJSONObject(next);
                                        if (jSONObject3.has(str9)) {
                                            String string2 = jSONObject3.getString(str9);
                                            int iUU6 = GZ.UU();
                                            try {
                                            } catch (ParseException e2) {
                                                int iUU7 = C0333iU.UU();
                                                short s8 = (short) (((~26054) & iUU7) | ((~iUU7) & 26054));
                                                int iUU8 = C0333iU.UU();
                                                short s9 = (short) ((iUU8 | 9136) & ((~iUU8) | (~9136)));
                                                int[] iArr7 = new int[" R".length()];
                                                Xr xr7 = new Xr(" R");
                                                int i22 = 0;
                                                while (xr7.zm()) {
                                                    int iHm7 = xr7.hm();
                                                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                                    int iBj7 = abstractC0283bUUU7.bj(iHm7);
                                                    int i23 = i22 * s9;
                                                    iArr7[i22] = abstractC0283bUUU7.kj(iBj7 - (((~s8) & i23) | ((~i23) & s8)));
                                                    i22++;
                                                }
                                                new String(iArr7, 0, i22);
                                                short sUU6 = (short) (GZ.UU() ^ 11525);
                                                int iUU9 = GZ.UU();
                                                C0368kv.BU("[ijhl\u001bl^prioi#i}vpzj~t{{Rp\u0005v", sUU6, (short) ((iUU9 | 23551) & ((~iUU9) | (~23551))));
                                            }
                                            if (new SimpleDateFormat(uq.vU("3456d\u0004\u0005g&'", (short) ((iUU6 | 2175) & ((~iUU6) | (~2175))))).parse(string2).getTime() < System.currentTimeMillis()) {
                                            }
                                        }
                                        JSONArray jSONArray3 = jSONObject3.getJSONArray(QS.PU("\u0010\b\u0019\r\t\u0016", (short) (GZ.UU() ^ 32450)));
                                        for (int i24 = 0; i24 < jSONArray3.length(); i24++) {
                                            String[] strArr = new String[1];
                                            int iUU10 = Bf.UU();
                                            strArr[0] = Lq.xU("\u0016QZQN{V", (short) ((iUU10 | (-32141)) & ((~iUU10) | (~(-32141))))) + jSONArray3.getString(i24);
                                            hw = hw;
                                        }
                                    }
                                    dw = (DW) hw.mnz(2, new Object[0]);
                                } catch (Exception e3) {
                                    throw new RuntimeException(e3);
                                }
                            } catch (Exception e4) {
                                int iUU11 = ZK.UU();
                                short s10 = (short) (((~23575) & iUU11) | ((~iUU11) & 23575));
                                short sUU7 = (short) (ZK.UU() ^ 31227);
                                int[] iArr8 = new int["u\u001f".length()];
                                Xr xr8 = new Xr("u\u001f");
                                int i25 = 0;
                                while (xr8.zm()) {
                                    int iHm8 = xr8.hm();
                                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                                    int iBj8 = abstractC0283bUUU8.bj(iHm8);
                                    short s11 = C0495yd.UU[i25 % C0495yd.UU.length];
                                    int i26 = (i25 * sUU7) + s10;
                                    iArr8[i25] = abstractC0283bUUU8.kj(iBj8 - (((~i26) & s11) | ((~s11) & i26)));
                                    i25++;
                                }
                                new String(iArr8, 0, i25);
                                int iUU12 = Bf.UU();
                                short s12 = (short) ((iUU12 | (-31946)) & ((~iUU12) | (~(-31946))));
                                int[] iArr9 = new int["\u0014\"#!%S%\u0017)+\"(\"[ --&*)".length()];
                                Xr xr9 = new Xr("\u0014\"#!%S%\u0017)+\"(\"[ --&*)");
                                short s13 = 0;
                                while (xr9.zm()) {
                                    int iHm9 = xr9.hm();
                                    AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                                    iArr9[s13] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - ((s12 & s13) + (s12 | s13)));
                                    s13 = (s13 & 1) + (s13 | 1);
                                }
                                new String(iArr9, 0, s13);
                            }
                            if (dw == null) {
                                int iUU13 = C0333iU.UU();
                                throw new NullPointerException(C0470xS.kU("BESVLJNIH\\N:TZ[Sa\u0010./\u0013bjbc", (short) ((iUU13 | 7031) & ((~iUU13) | (~7031)))));
                            }
                            c0288bv.uU = dw;
                            PinningUtils.httpClient = (YV) ((C0288bv) ((C0288bv) c0288bv.mnz(56655, 10L, TimeUnit.SECONDS)).mnz(103019, 30L, TimeUnit.SECONDS)).mnz(484103, new Object[0]);
                            bufferedReader.close();
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        short sUU8 = (short) (Xe.UU() ^ (-20993));
                        int[] iArr10 = new int["\"\u001f".length()];
                        Xr xr10 = new Xr("\"\u001f");
                        short s14 = 0;
                        while (xr10.zm()) {
                            int iHm10 = xr10.hm();
                            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                            int iBj9 = abstractC0283bUUU10.bj(iHm10);
                            int i27 = (sUU8 | s14) & ((~sUU8) | (~s14));
                            while (iBj9 != 0) {
                                int i28 = i27 ^ iBj9;
                                iBj9 = (i27 & iBj9) << 1;
                                i27 = i28;
                            }
                            iArr10[s14] = abstractC0283bUUU10.kj(i27);
                            int i29 = 1;
                            while (i29 != 0) {
                                int i30 = s14 ^ i29;
                                i29 = (s14 & i29) << 1;
                                s14 = i30 == true ? 1 : 0;
                            }
                        }
                        new String(iArr10, 0, s14);
                        int iUU14 = KK.UU();
                        short s15 = (short) ((iUU14 | (-32688)) & ((~iUU14) | (~(-32688))));
                        short sUU9 = (short) (KK.UU() ^ (-9980));
                        int[] iArr11 = new int["MYXTV\u0003KOISG>HDT:L@ECs9ACo?7;:480".length()];
                        Xr xr11 = new Xr("MYXTV\u0003KOISG>HDT:L@ECs9ACo?7;:480");
                        short s16 = 0;
                        while (xr11.zm()) {
                            int iHm11 = xr11.hm();
                            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                            int iBj10 = abstractC0283bUUU11.bj(iHm11);
                            int i31 = (s15 & s16) + (s15 | s16);
                            iArr11[s16] = abstractC0283bUUU11.kj(((i31 & iBj10) + (i31 | iBj10)) - sUU9);
                            s16 = (s16 & 1) + (s16 | 1);
                        }
                        new String(iArr11, 0, s16);
                        throw e5;
                    }
                } catch (Exception e6) {
                    short sUU10 = (short) (KK.UU() ^ (-3229));
                    int iUU15 = KK.UU();
                    short s17 = (short) ((iUU15 | (-31382)) & ((~iUU15) | (~(-31382))));
                    int[] iArr12 = new int["'M!QR%VT]ZM[".length()];
                    Xr xr12 = new Xr("'M!QR%VT]ZM[");
                    int i32 = 0;
                    while (xr12.zm()) {
                        int iHm12 = xr12.hm();
                        AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                        int iBj11 = abstractC0283bUUU12.bj(iHm12);
                        short s18 = sUU10;
                        int i33 = i32;
                        while (i33 != 0) {
                            int i34 = s18 ^ i33;
                            i33 = (s18 & i33) << 1;
                            s18 = i34 == true ? 1 : 0;
                        }
                        iArr12[i32] = abstractC0283bUUU12.kj((iBj11 - s18) + s17);
                        i32++;
                    }
                    String str10 = new String(iArr12, 0, i32);
                    short sUU11 = (short) (Xe.UU() ^ (-4901));
                    int iUU16 = Xe.UU();
                    LOG.e(str10, TL.JU("\ti&]\u0010L|lm\u001aK\u000e:i,`)W\"K\rG,&\\\u0010Fr,/VZ\u00126\u0006Kxoj\u001fS\u0001@$\u001fj G\u0002/", sUU11, (short) (((~(-12826)) & iUU16) | ((~iUU16) & (-12826)))), e6);
                }
            }
            PinningUtils.enablePinning = true;
        } else {
            PinningUtils.disablePinning();
        }
        if (map != null) {
            int iUU17 = GZ.UU();
            short s19 = (short) ((iUU17 | 16004) & ((~iUU17) | (~16004)));
            int[] iArr13 = new int["'aG!t5ca".length()];
            Xr xr13 = new Xr("'aG!t5ca");
            int i35 = 0;
            while (xr13.zm()) {
                int iHm13 = xr13.hm();
                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                int iBj12 = abstractC0283bUUU13.bj(iHm13);
                short s20 = C0495yd.UU[i35 % C0495yd.UU.length];
                short s21 = s19;
                int i36 = i35;
                while (i36 != 0) {
                    int i37 = s21 ^ i36;
                    i36 = (s21 & i36) << 1;
                    s21 = i37 == true ? 1 : 0;
                }
                iArr13[i35] = abstractC0283bUUU13.kj(iBj12 - (((~s21) & s20) | ((~s20) & s21)));
                i35++;
            }
            String str11 = map.get(new String(iArr13, 0, i35));
            if (str11 != null) {
                this.showLocationBar = str11.equals(str5);
            }
            if (this.showLocationBar) {
                int iUU18 = C0333iU.UU();
                String str12 = map.get(ServiceConnectionC0361kT.gU("wwqqyk\u007fqngymrpcusrljn", (short) (((~17637) & iUU18) | ((~iUU18) & 17637))));
                int iUU19 = Bf.UU();
                short s22 = (short) ((iUU19 | (-1233)) & ((~iUU19) | (~(-1233))));
                int[] iArr14 = new int["  \u001a\u001a)%\u001e\u0013\u0011!".length()];
                Xr xr14 = new Xr("  \u001a\u001a)%\u001e\u0013\u0011!");
                int i38 = 0;
                while (xr14.zm()) {
                    int iHm14 = xr14.hm();
                    AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                    int iBj13 = abstractC0283bUUU14.bj(iHm14);
                    int i39 = s22 + s22;
                    int i40 = i38;
                    while (i40 != 0) {
                        int i41 = i39 ^ i40;
                        i40 = (i39 & i40) << 1;
                        i39 = i41;
                    }
                    iArr14[i38] = abstractC0283bUUU14.kj((i39 & iBj13) + (i39 | iBj13));
                    i38++;
                }
                String str13 = map.get(new String(iArr14, 0, i38));
                if (str12 != null) {
                    this.hideNavigationButtons = str12.equals(str5);
                }
                if (str13 != null) {
                    this.hideUrlBar = str13.equals(str5);
                }
            }
            int iUU20 = KK.UU();
            short s23 = (short) (((~(-725)) & iUU20) | ((~iUU20) & (-725)));
            int[] iArr15 = new int["wmnm".length()];
            Xr xr15 = new Xr("wmnm");
            int i42 = 0;
            while (xr15.zm()) {
                int iHm15 = xr15.hm();
                AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                int iBj14 = abstractC0283bUUU15.bj(iHm15);
                int i43 = ((~i42) & s23) | ((~s23) & i42);
                iArr15[i42] = abstractC0283bUUU15.kj((i43 & iBj14) + (i43 | iBj14));
                i42 = (i42 & 1) + (i42 | 1);
            }
            String str14 = map.get(new String(iArr15, 0, i42));
            if (str14 != null) {
                this.showZoomControls = str14.equals(str5);
            }
            int iUU21 = C0478xe.UU();
            short s24 = (short) (((~(-10247)) & iUU21) | ((~iUU21) & (-10247)));
            int iUU22 = C0478xe.UU();
            short s25 = (short) ((iUU22 | (-20890)) & ((~iUU22) | (~(-20890))));
            int[] iArr16 = new int["zztss{".length()];
            Xr xr16 = new Xr("zztss{");
            int i44 = 0;
            while (xr16.zm()) {
                int iHm16 = xr16.hm();
                AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                int iBj15 = abstractC0283bUUU16.bj(iHm16);
                int i45 = s24 + i44;
                iArr16[i44] = abstractC0283bUUU16.kj(((i45 & iBj15) + (i45 | iBj15)) - s25);
                i44++;
            }
            String str15 = map.get(new String(iArr16, 0, i44));
            if (str15 != null) {
                this.openWindowHidden = str15.equals(str5);
            }
            int iUU23 = KK.UU();
            String str16 = map.get(C0470xS.kU("_Yk^r]ocaadm", (short) (((~(-12344)) & iUU23) | ((~iUU23) & (-12344)))));
            if (str16 != null) {
                this.hadwareBackButton = str16.equals(str5);
            } else {
                this.hadwareBackButton = DEFAULT_HARDWARE_BACK.booleanValue();
            }
            int iUU24 = ZK.UU();
            short s26 = (short) ((iUU24 | 6820) & ((~iUU24) | (~6820)));
            int iUU25 = ZK.UU();
            short s27 = (short) ((iUU25 | 5365) & ((~iUU25) | (~5365)));
            int[] iArr17 = new int["/&$(\u001f\r(\u001c3\u001b\u0019\u001a!\u0007\u0019$'\u001a\"\u0014!\u0002\u001f\u0010\u001ci\u000b\u001b\u000f\u0014\u0012".length()];
            Xr xr17 = new Xr("/&$(\u001f\r(\u001c3\u001b\u0019\u001a!\u0007\u0019$'\u001a\"\u0014!\u0002\u001f\u0010\u001ci\u000b\u001b\u000f\u0014\u0012");
            short s28 = 0;
            while (xr17.zm()) {
                int iHm17 = xr17.hm();
                AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                int iBj16 = (s26 & s28) + (s26 | s28) + abstractC0283bUUU17.bj(iHm17);
                iArr17[s28] = abstractC0283bUUU17.kj((iBj16 & s27) + (iBj16 | s27));
                s28 = (s28 & 1) + (s28 | 1);
            }
            String str17 = map.get(new String(iArr17, 0, s28));
            if (str17 != null) {
                this.mediaPlaybackRequiresUserGesture = str17.equals(str5);
            }
            int iUU26 = C0478xe.UU();
            short s29 = (short) ((iUU26 | (-5604)) & ((~iUU26) | (~(-5604))));
            int[] iArr18 = new int["MWQN`RQTZX".length()];
            Xr xr18 = new Xr("MWQN`RQTZX");
            int i46 = 0;
            while (xr18.zm()) {
                int iHm18 = xr18.hm();
                AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                iArr18[i46] = abstractC0283bUUU18.kj(abstractC0283bUUU18.bj(iHm18) - (((s29 & s29) + (s29 | s29)) + i46));
                i46 = (i46 & 1) + (i46 | 1);
            }
            String str18 = map.get(new String(iArr18, 0, i46));
            if (str18 != null) {
                this.clearAllCache = str18.equals(str5);
            } else {
                short sUU12 = (short) (GZ.UU() ^ 17122);
                int iUU27 = GZ.UU();
                short s30 = (short) (((~4705) & iUU27) | ((~iUU27) & 4705));
                int[] iArr19 = new int["n,\u001c\u0013\u0011|\u001aPE_\u0011N\u0019\u0017:^G".length()];
                Xr xr19 = new Xr("n,\u001c\u0013\u0011|\u001aPE_\u0011N\u0019\u0017:^G");
                int i47 = 0;
                while (xr19.zm()) {
                    int iHm19 = xr19.hm();
                    AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
                    int i48 = sUU12 + sUU12;
                    int i49 = i47 * s30;
                    iArr19[i47] = abstractC0283bUUU19.kj((C0495yd.UU[i47 % C0495yd.UU.length] ^ ((i48 & i49) + (i48 | i49))) + abstractC0283bUUU19.bj(iHm19));
                    i47++;
                }
                String str19 = map.get(new String(iArr19, 0, i47));
                if (str19 != null) {
                    this.clearSessionCache = str19.equals(str5);
                }
            }
            String str20 = map.get(uq.vU("mwqn\u0001sq\u0006c", (short) (qd.UU() ^ (-10491))));
            if (str20 != null) {
                this.clearData = str20.equals(str5);
            }
            String str21 = map.get(LK.qU("gW]^TG2>\u0012\u000b{`~^\u007fx5%-\u001e", (short) (qd.UU() ^ (-28626)), (short) (qd.UU() ^ (-25091))));
            if (str21 != null) {
                this.shouldPauseInAppBrowser = str21.equals(str5);
            }
            String str22 = map.get(C0368kv.BU("ML?2EAC5IFY3SWZ", (short) (Bf.UU() ^ (-11294)), (short) (Bf.UU() ^ (-25638))));
            if (str22 != null) {
                this.useWideViewPort = str22.equals(str5);
            }
            int iUU28 = C0478xe.UU();
            short s31 = (short) (((~(-11843)) & iUU28) | ((~iUU28) & (-11843)));
            int[] iArr20 = new int["&.03$ 20/)'\u001b\u0018&)\u001d\" ".length()];
            Xr xr20 = new Xr("&.03$ 20/)'\u001b\u0018&)\u001d\" ");
            int i50 = 0;
            while (xr20.zm()) {
                int iHm20 = xr20.hm();
                AbstractC0283bU abstractC0283bUUU20 = AbstractC0283bU.UU(iHm20);
                int iBj17 = abstractC0283bUUU20.bj(iHm20);
                int i51 = s31 + s31 + s31;
                int i52 = i50;
                while (i52 != 0) {
                    int i53 = i51 ^ i52;
                    i52 = (i51 & i52) << 1;
                    i51 = i53;
                }
                iArr20[i50] = abstractC0283bUUU20.kj(i51 + iBj17);
                int i54 = 1;
                while (i54 != 0) {
                    int i55 = i50 ^ i54;
                    i54 = (i50 & i54) << 1;
                    i50 = i55;
                }
            }
            String str23 = map.get(new String(iArr20, 0, i50));
            if (str23 != null) {
                this.closeButtonCaption = str23;
            }
            String str24 = map.get(Lq.xU("E&bHL\u001fHh,\u0005{X45&\u0011", (short) (C0333iU.UU() ^ 12307)));
            if (str24 != null) {
                this.closeButtonColor = str24;
            }
            int iUU29 = Xe.UU();
            short s32 = (short) (((~(-24834)) & iUU29) | ((~iUU29) & (-24834)));
            short sUU13 = (short) (Xe.UU() ^ (-22812));
            int[] iArr21 = new int["v`YZ8mtJi\rX".length()];
            Xr xr21 = new Xr("v`YZ8mtJi\rX");
            short s33 = 0;
            while (xr21.zm()) {
                int iHm21 = xr21.hm();
                AbstractC0283bU abstractC0283bUUU21 = AbstractC0283bU.UU(iHm21);
                iArr21[s33] = abstractC0283bUUU21.kj(abstractC0283bUUU21.bj(iHm21) - (C0495yd.UU[s33 % C0495yd.UU.length] ^ ((s33 * sUU13) + s32)));
                int i56 = 1;
                while (i56 != 0) {
                    int i57 = s33 ^ i56;
                    i56 = (s33 & i56) << 1;
                    s33 = i57 == true ? 1 : 0;
                }
            }
            String str25 = map.get(new String(iArr21, 0, s33));
            if (str25 != null) {
                this.leftToRight = str25.equals(str5);
            }
            int iUU30 = qd.UU();
            String str26 = map.get(C0470xS.UU("{wxvmm\u007fq~|\u0001\u0005", (short) (((~(-26994)) & iUU30) | ((~iUU30) & (-26994)))));
            if (str26 != null) {
                this.toolbarColor = Color.parseColor(str26);
            }
            int iUU31 = qd.UU();
            short s34 = (short) ((iUU31 | (-26876)) & ((~iUU31) | (~(-26876))));
            short sUU14 = (short) (qd.UU() ^ (-1546));
            int[] iArr22 = new int["#\u0017-! \u001b/%,,!55622(537;".length()];
            Xr xr22 = new Xr("#\u0017-! \u001b/%,,!55622(537;");
            int i58 = 0;
            while (xr22.zm()) {
                int iHm22 = xr22.hm();
                AbstractC0283bU abstractC0283bUUU22 = AbstractC0283bU.UU(iHm22);
                int iBj18 = abstractC0283bUUU22.bj(iHm22);
                short s35 = s34;
                int i59 = i58;
                while (i59 != 0) {
                    int i60 = s35 ^ i59;
                    i59 = (s35 & i59) << 1;
                    s35 = i60 == true ? 1 : 0;
                }
                int i61 = iBj18 - s35;
                int i62 = sUU14;
                while (i62 != 0) {
                    int i63 = i61 ^ i62;
                    i62 = (i61 & i62) << 1;
                    i61 = i63;
                }
                iArr22[i58] = abstractC0283bUUU22.kj(i61);
                int i64 = 1;
                while (i64 != 0) {
                    int i65 = i58 ^ i64;
                    i64 = (i58 & i64) << 1;
                    i58 = i65;
                }
            }
            String str27 = map.get(new String(iArr22, 0, i58));
            if (str27 != null) {
                this.navigationButtonColor = str27;
            }
            int iUU32 = ZK.UU();
            short s36 = (short) (((~30624) & iUU32) | ((~iUU32) & 30624));
            int iUU33 = ZK.UU();
            String str28 = map.get(TL.JU("\u0019\u0014fD\u0007f", s36, (short) ((iUU33 | 19394) & ((~iUU33) | (~19394)))));
            if (str28 != null) {
                this.showFooter = str28.equals(str5);
            }
            short sUU15 = (short) (GZ.UU() ^ 18913);
            int[] iArr23 = new int["\u0018q\u007f%u5\u001avHGL".length()];
            Xr xr23 = new Xr("\u0018q\u007f%u5\u001avHGL");
            short s37 = 0;
            while (xr23.zm()) {
                int iHm23 = xr23.hm();
                AbstractC0283bU abstractC0283bUUU23 = AbstractC0283bU.UU(iHm23);
                int iBj19 = abstractC0283bUUU23.bj(iHm23);
                short s38 = C0495yd.UU[s37 % C0495yd.UU.length];
                int i66 = (sUU15 & s37) + (sUU15 | s37);
                iArr23[s37] = abstractC0283bUUU23.kj(iBj19 - (((~i66) & s38) | ((~s38) & i66)));
                int i67 = 1;
                while (i67 != 0) {
                    int i68 = s37 ^ i67;
                    i67 = (s37 & i67) << 1;
                    s37 = i68 == true ? 1 : 0;
                }
            }
            String str29 = map.get(new String(iArr23, 0, s37));
            if (str29 != null) {
                this.footerColor = str29;
            }
            int iUU34 = C0478xe.UU();
            String strGU = ServiceConnectionC0361kT.gU("jlltvhnpac", (short) (((~(-14608)) & iUU34) | ((~iUU34) & (-14608))));
            if (map.get(strGU) != null) {
                this.beforeload = map.get(strGU);
            }
            int iUU35 = KK.UU();
            this.ctbcmode = str5.equalsIgnoreCase(map.get(C0317gZ.KU("\n\u001a\u0007\u0007\u0010\u0011\u0005\u0005", (short) ((iUU35 | (-1453)) & ((~iUU35) | (~(-1453)))))));
        }
        final CordovaWebView cordovaWebView = this.webView;
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.inappbrowser.InAppBrowser.7

            /* renamed from: org.apache.cordova.inappbrowser.InAppBrowser$7$1, reason: invalid class name */
            public class AnonymousClass1 implements View.OnClickListener {
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    InAppBrowser.this.closeDialog();
                }
            }

            /* renamed from: org.apache.cordova.inappbrowser.InAppBrowser$7$3, reason: invalid class name */
            public class AnonymousClass3 implements View.OnClickListener {
                public AnonymousClass3() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    InAppBrowser.this.goBack();
                }
            }

            /* renamed from: org.apache.cordova.inappbrowser.InAppBrowser$7$4, reason: invalid class name */
            public class AnonymousClass4 implements View.OnClickListener {
                public AnonymousClass4() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    InAppBrowser inAppBrowser = InAppBrowser.this;
                    if (inAppBrowser.inAppWebView.canGoForward()) {
                        inAppBrowser.inAppWebView.goForward();
                    }
                }
            }

            /* renamed from: org.apache.cordova.inappbrowser.InAppBrowser$7$5, reason: invalid class name */
            public class AnonymousClass5 implements View.OnClickListener {
                final /* synthetic */ ImageButton val$more;

                public AnonymousClass5(ImageButton imageButton) {
                    this.val$more = imageButton;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    InAppBrowser inAppBrowser = InAppBrowser.this;
                    PopupMenu popupMenu = new PopupMenu(inAppBrowser.f221cordova.getActivity(), this.val$more);
                    int i = 0;
                    while (true) {
                        String[] strArr = InAppBrowser.MORE_MENU_ITEMS;
                        if (i >= strArr.length) {
                            popupMenu.setOnMenuItemClickListener(inAppBrowser.new AnonymousClass8());
                            popupMenu.show();
                            return;
                        }
                        popupMenu.getMenu().add(1, i + 100, i, InAppBrowser.getResourceString(inAppBrowser.f221cordova.getActivity(), strArr[i]));
                        int i2 = 1;
                        while (i2 != 0) {
                            int i3 = i ^ i2;
                            i2 = (i & i2) << 1;
                            i = i3;
                        }
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v120, types: [int] */
            /* JADX WARN: Type inference failed for: r0v129, types: [int] */
            /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.widget.RelativeLayout] */
            /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View, android.widget.LinearLayout] */
            /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.TextView] */
            /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, android.widget.TextView] */
            /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, android.widget.RelativeLayout] */
            /* JADX WARN: Type inference failed for: r9v0, types: [android.view.View, android.widget.RelativeLayout] */
            private View buildErrorView() {
                ?? linearLayout = new LinearLayout(InAppBrowser.this.f221cordova.getActivity());
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                Integer num = 9;
                linearLayout.setId(num.intValue());
                int iUU36 = Bf.UU();
                short s39 = (short) (((~(-23964)) & iUU36) | ((~iUU36) & (-23964)));
                int iUU37 = Bf.UU();
                linearLayout.setBackgroundColor(Color.parseColor(LX.pU("Ax\u00037QG-", s39, (short) (((~(-1232)) & iUU37) | ((~iUU37) & (-1232))))));
                linearLayout.setOrientation(1);
                ?? relativeLayout = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(14);
                ImageView imageView = new ImageView(InAppBrowser.this.f221cordova.getActivity());
                Resources resources = InAppBrowser.this.f221cordova.getActivity().getResources();
                String packageName = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU38 = GZ.UU();
                short s40 = (short) (((~6627) & iUU38) | ((~iUU38) & 6627));
                int[] iArr24 = new int["yrtry\b\t\u0007\u000b".length()];
                Xr xr24 = new Xr("yrtry\b\t\u0007\u000b");
                short s41 = 0;
                while (xr24.zm()) {
                    int iHm24 = xr24.hm();
                    AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
                    iArr24[s41] = abstractC0283bUUU24.kj(abstractC0283bUUU24.bj(iHm24) - (s40 + s41));
                    int i69 = 1;
                    while (i69 != 0) {
                        int i70 = s41 ^ i69;
                        i69 = (s41 & i69) << 1;
                        s41 = i70 == true ? 1 : 0;
                    }
                }
                String str30 = new String(iArr24, 0, s41);
                short sUU16 = (short) (Xe.UU() ^ (-7103));
                int iUU39 = Xe.UU();
                short s42 = (short) (((~(-7350)) & iUU39) | ((~iUU39) & (-7350)));
                int[] iArr25 = new int["crbydfqk".length()];
                Xr xr25 = new Xr("crbydfqk");
                short s43 = 0;
                while (xr25.zm()) {
                    int iHm25 = xr25.hm();
                    AbstractC0283bU abstractC0283bUUU25 = AbstractC0283bU.UU(iHm25);
                    int iBj20 = abstractC0283bUUU25.bj(iHm25) - (sUU16 + s43);
                    iArr25[s43] = abstractC0283bUUU25.kj((iBj20 & s42) + (iBj20 | s42));
                    s43 = (s43 & 1) + (s43 | 1);
                }
                imageView.setImageResource(resources.getIdentifier(str30, new String(iArr25, 0, s43), packageName));
                imageView.setLayoutParams(layoutParams);
                imageView.setBackground(null);
                imageView.setPadding(0, dpToPixels(80), 0, 0);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                relativeLayout.addView(imageView);
                linearLayout.addView(relativeLayout);
                ?? relativeLayout2 = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(14);
                relativeLayout2.setLayoutParams(layoutParams2);
                ?? textView = new TextView(InAppBrowser.this.f221cordova.getActivity());
                AppCompatActivity activity = InAppBrowser.this.f221cordova.getActivity();
                int iUU40 = C0333iU.UU();
                short s44 = (short) ((iUU40 | 20486) & ((~iUU40) | (~20486)));
                int iUU41 = C0333iU.UU();
                short s45 = (short) ((iUU41 | 13550) & ((~iUU41) | (~13550)));
                int[] iArr26 = new int["4<=(".length()];
                Xr xr26 = new Xr("4<=(");
                short s46 = 0;
                while (xr26.zm()) {
                    int iHm26 = xr26.hm();
                    AbstractC0283bU abstractC0283bUUU26 = AbstractC0283bU.UU(iHm26);
                    int iBj21 = abstractC0283bUUU26.bj(iHm26);
                    int i71 = (s46 * s45) ^ s44;
                    while (iBj21 != 0) {
                        int i72 = i71 ^ iBj21;
                        iBj21 = (i71 & iBj21) << 1;
                        i71 = i72;
                    }
                    iArr26[s46] = abstractC0283bUUU26.kj(i71);
                    s46 = (s46 & 1) + (s46 | 1);
                }
                textView.setText(InAppBrowser.getResourceString(activity, new String(iArr26, 0, s46)));
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams3.addRule(14);
                textView.setLayoutParams(layoutParams3);
                textView.setTypeface(null, 1);
                textView.setTextSize(1, 20.0f);
                int iUU42 = qd.UU();
                short s47 = (short) (((~(-23847)) & iUU42) | ((~iUU42) & (-23847)));
                int[] iArr27 = new int["C!qKO\u0004*".length()];
                Xr xr27 = new Xr("C!qKO\u0004*");
                int i73 = 0;
                while (xr27.zm()) {
                    int iHm27 = xr27.hm();
                    AbstractC0283bU abstractC0283bUUU27 = AbstractC0283bU.UU(iHm27);
                    iArr27[i73] = abstractC0283bUUU27.kj(abstractC0283bUUU27.bj(iHm27) - (C0495yd.UU[i73 % C0495yd.UU.length] ^ ((s47 & i73) + (s47 | i73))));
                    i73++;
                }
                textView.setTextColor(Color.parseColor(new String(iArr27, 0, i73)));
                textView.setPadding(24, dpToPixels(16), 24, 0);
                textView.setTextAlignment(4);
                relativeLayout2.addView(textView);
                linearLayout.addView(relativeLayout2);
                ?? relativeLayout3 = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams4.addRule(14);
                relativeLayout3.setLayoutParams(layoutParams4);
                ?? textView2 = new TextView(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams5.addRule(14);
                textView2.setLayoutParams(layoutParams5);
                textView2.setSingleLine(false);
                textView2.setTextSize(1, 17.0f);
                int iUU43 = Bf.UU();
                textView2.setTextColor(Color.parseColor(ServiceConnectionC0361kT.gU("\u001e-/,+*9", (short) ((iUU43 | (-8267)) & ((~iUU43) | (~(-8267)))))));
                textView2.setTextAlignment(4);
                textView2.setPadding(24, dpToPixels(16), 24, 0);
                AppCompatActivity activity2 = InAppBrowser.this.f221cordova.getActivity();
                int iUU44 = Xe.UU();
                short s48 = (short) ((iUU44 | (-32318)) & ((~iUU44) | (~(-32318))));
                int[] iArr28 = new int["}uqsszpFrqmo".length()];
                Xr xr28 = new Xr("}uqsszpFrqmo");
                short s49 = 0;
                while (xr28.zm()) {
                    int iHm28 = xr28.hm();
                    AbstractC0283bU abstractC0283bUUU28 = AbstractC0283bU.UU(iHm28);
                    int iBj22 = abstractC0283bUUU28.bj(iHm28);
                    short s50 = s48;
                    int i74 = s48;
                    while (i74 != 0) {
                        int i75 = s50 ^ i74;
                        i74 = (s50 & i74) << 1;
                        s50 = i75 == true ? 1 : 0;
                    }
                    int i76 = (s50 & s49) + (s50 | s49);
                    while (iBj22 != 0) {
                        int i77 = i76 ^ iBj22;
                        iBj22 = (i76 & iBj22) << 1;
                        i76 = i77;
                    }
                    iArr28[s49] = abstractC0283bUUU28.kj(i76);
                    int i78 = 1;
                    while (i78 != 0) {
                        int i79 = s49 ^ i78;
                        i78 = (s49 & i78) << 1;
                        s49 = i79 == true ? 1 : 0;
                    }
                }
                textView2.setText(InAppBrowser.getResourceString(activity2, new String(iArr28, 0, s49)));
                InAppBrowser.this.errorDescLabel = textView2;
                relativeLayout3.addView(textView2);
                linearLayout.addView(relativeLayout3);
                return linearLayout;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v209, types: [int] */
            /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.widget.ImageButton] */
            /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.widget.ImageButton] */
            /* JADX WARN: Type inference failed for: r26v0, types: [android.widget.LinearLayout] */
            /* JADX WARN: Type inference failed for: r4v7, types: [android.view.View, android.widget.ImageButton] */
            /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, android.widget.RelativeLayout] */
            /* JADX WARN: Type inference failed for: r9v6, types: [android.view.View, android.widget.ImageButton] */
            private void buildLayout(LinearLayout linearLayout) {
                ?? relativeLayout = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                relativeLayout.setBackgroundColor(-1);
                relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, dpToPixels(44)));
                relativeLayout.setPadding(0, 0, 0, 0);
                relativeLayout.setHorizontalGravity(3);
                relativeLayout.setVerticalGravity(16);
                ?? imageButton = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams.addRule(5);
                imageButton.setLayoutParams(layoutParams);
                Integer num = 2;
                imageButton.setId(num.intValue());
                Resources resources = InAppBrowser.this.f221cordova.getActivity().getResources();
                String packageName = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU36 = C0333iU.UU();
                short s39 = (short) (((~6397) & iUU36) | ((~iUU36) & 6397));
                int[] iArr24 = new int["yrpnm\u007f|z\u007fhrljy".length()];
                Xr xr24 = new Xr("yrpnm\u007f|z\u007fhrljy");
                int i69 = 0;
                while (xr24.zm()) {
                    int iHm24 = xr24.hm();
                    AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
                    iArr24[i69] = abstractC0283bUUU24.kj((((~i69) & s39) | ((~s39) & i69)) + abstractC0283bUUU24.bj(iHm24));
                    i69 = (i69 & 1) + (i69 | 1);
                }
                String str30 = new String(iArr24, 0, i69);
                int iUU37 = qd.UU();
                String strUU = C0290cX.uU("\u0017$\u0012'\u0010\u0010\u0019\u0011", (short) ((iUU37 | (-27964)) & ((~iUU37) | (~(-27964)))), (short) (qd.UU() ^ (-13786)));
                imageButton.setImageResource(resources.getIdentifier(str30, strUU, packageName));
                imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton.setPadding(dpToPixels(16), dpToPixels(14), dpToPixels(12), dpToPixels(14));
                imageButton.setBackground(null);
                imageButton.getAdjustViewBounds();
                imageButton.setOnClickListener(new AnonymousClass3());
                InAppBrowser.this.backButton = imageButton;
                relativeLayout.addView(imageButton);
                ?? imageButton2 = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams2.addRule(1, 2);
                imageButton2.setLayoutParams(layoutParams2);
                Integer num2 = 3;
                imageButton2.setId(num2.intValue());
                String packageName2 = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU38 = C0333iU.UU();
                short s40 = (short) ((iUU38 | 16783) & ((~iUU38) | (~16783)));
                int[] iArr25 = new int["^WYWZlmkt]qihjw".length()];
                Xr xr25 = new Xr("^WYWZlmkt]qihjw");
                int i70 = 0;
                while (xr25.zm()) {
                    int iHm25 = xr25.hm();
                    AbstractC0283bU abstractC0283bUUU25 = AbstractC0283bU.UU(iHm25);
                    int iBj20 = abstractC0283bUUU25.bj(iHm25);
                    short s41 = s40;
                    int i71 = s40;
                    while (i71 != 0) {
                        int i72 = s41 ^ i71;
                        i71 = (s41 & i71) << 1;
                        s41 = i72 == true ? 1 : 0;
                    }
                    iArr25[i70] = abstractC0283bUUU25.kj(iBj20 - (((s41 & s40) + (s41 | s40)) + i70));
                    i70++;
                }
                imageButton2.setImageResource(resources.getIdentifier(new String(iArr25, 0, i70), strUU, packageName2));
                imageButton2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton2.setPadding(dpToPixels(12), dpToPixels(14), dpToPixels(12), dpToPixels(14));
                imageButton2.setBackground(null);
                imageButton2.getAdjustViewBounds();
                imageButton2.setOnClickListener(new AnonymousClass4());
                InAppBrowser.this.forwardButton = imageButton2;
                relativeLayout.addView(imageButton2);
                InAppBrowser.this.titleLabel = new TextView(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, dpToPixels(23));
                layoutParams3.addRule(14);
                layoutParams3.addRule(6);
                layoutParams3.addRule(1, 3);
                layoutParams3.addRule(0, 4);
                TextView textView = InAppBrowser.this.titleLabel;
                AppCompatActivity activity = InAppBrowser.this.f221cordova.getActivity();
                int iUU39 = Xe.UU();
                short s42 = (short) (((~(-3062)) & iUU39) | ((~iUU39) & (-3062)));
                int iUU40 = Xe.UU();
                short s43 = (short) (((~(-6071)) & iUU40) | ((~iUU40) & (-6071)));
                int[] iArr26 = new int["\u0018\u001a\u000b\r\u0011\u0015\r".length()];
                Xr xr26 = new Xr("\u0018\u001a\u000b\r\u0011\u0015\r");
                short s44 = 0;
                while (xr26.zm()) {
                    int iHm26 = xr26.hm();
                    AbstractC0283bU abstractC0283bUUU26 = AbstractC0283bU.UU(iHm26);
                    int iBj21 = s42 + s44 + abstractC0283bUUU26.bj(iHm26);
                    iArr26[s44] = abstractC0283bUUU26.kj((iBj21 & s43) + (iBj21 | s43));
                    s44 = (s44 & 1) + (s44 | 1);
                }
                String str31 = new String(iArr26, 0, s44);
                textView.setText(InAppBrowser.getResourceString(activity, str31));
                Integer num3 = 6;
                InAppBrowser.this.titleLabel.setId(num3.intValue());
                InAppBrowser.this.titleLabel.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                InAppBrowser.this.titleLabel.setTypeface(null, 1);
                InAppBrowser.this.titleLabel.setTextSize(1, 17.0f);
                InAppBrowser.this.titleLabel.setLayoutParams(layoutParams3);
                InAppBrowser.this.titleLabel.setGravity(17);
                InAppBrowser.this.titleLabel.setBackground(null);
                InAppBrowser.this.titleLabel.setEllipsize(TextUtils.TruncateAt.END);
                InAppBrowser.this.titleLabel.setLines(1);
                relativeLayout.addView(InAppBrowser.this.titleLabel);
                InAppBrowser.this.addrLabel = new TextView(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, dpToPixels(21));
                layoutParams4.addRule(14);
                layoutParams4.addRule(12);
                layoutParams4.addRule(1, 3);
                layoutParams4.addRule(0, 4);
                InAppBrowser.this.addrLabel.setText(InAppBrowser.getResourceString(InAppBrowser.this.f221cordova.getActivity(), str31));
                Integer num4 = 7;
                InAppBrowser.this.addrLabel.setId(num4.intValue());
                TextView textView2 = InAppBrowser.this.addrLabel;
                int iUU41 = qd.UU();
                textView2.setTextColor(Color.parseColor(C0470xS.bU("Pg\u0016i\u0018k\u001a", (short) ((iUU41 | (-660)) & ((~iUU41) | (~(-660)))))));
                InAppBrowser.this.addrLabel.setTypeface(null, 1);
                InAppBrowser.this.addrLabel.setTextSize(1, 13.0f);
                InAppBrowser.this.addrLabel.setLayoutParams(layoutParams4);
                InAppBrowser.this.addrLabel.setGravity(17);
                InAppBrowser.this.addrLabel.setBackground(null);
                InAppBrowser.this.addrLabel.setEllipsize(TextUtils.TruncateAt.END);
                InAppBrowser.this.addrLabel.setLines(1);
                relativeLayout.addView(InAppBrowser.this.addrLabel);
                ?? imageButton3 = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams5.addRule(0, 5);
                imageButton3.setLayoutParams(layoutParams5);
                Integer num5 = 4;
                imageButton3.setId(num5.intValue());
                String packageName3 = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU42 = Xe.UU();
                short s45 = (short) (((~(-15223)) & iUU42) | ((~iUU42) & (-15223)));
                int iUU43 = Xe.UU();
                imageButton3.setImageResource(resources.getIdentifier(XW.jU("\\\u001f~e\u001d:\\q", s45, (short) (((~(-11805)) & iUU43) | ((~iUU43) & (-11805)))), strUU, packageName3));
                imageButton3.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton3.setPadding(dpToPixels(12), dpToPixels(14), dpToPixels(12), dpToPixels(14));
                imageButton3.setBackground(null);
                imageButton3.getAdjustViewBounds();
                imageButton3.setOnClickListener(new AnonymousClass5(imageButton3));
                InAppBrowser.this.moreButton = imageButton3;
                relativeLayout.addView(imageButton3);
                Resources resources2 = InAppBrowser.this.f221cordova.getActivity().getResources();
                ?? imageButton4 = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                String packageName4 = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU44 = qd.UU();
                String strVU = uq.vU("1*,*/9=B5", (short) ((iUU44 | (-21219)) & ((~iUU44) | (~(-21219)))));
                short sUU16 = (short) (Xe.UU() ^ (-31665));
                int iUU45 = Xe.UU();
                imageButton4.setImageResource(resources2.getIdentifier(strVU, LK.qU("p4x\u001c[j*x", sUU16, (short) ((iUU45 | (-21844)) & ((~iUU45) | (~(-21844))))), packageName4));
                imageButton4.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton4.setPadding(dpToPixels(12), dpToPixels(14), dpToPixels(24), dpToPixels(14));
                imageButton4.getAdjustViewBounds();
                RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams6.addRule(11);
                imageButton4.setLayoutParams(layoutParams6);
                imageButton4.setBackground(null);
                Integer num6 = 5;
                imageButton4.setId(num6.intValue());
                imageButton4.setOnClickListener(new AnonymousClass1());
                relativeLayout.addView(imageButton4);
                linearLayout.addView(relativeLayout);
                if (InAppBrowser.this.ctbcmode) {
                    return;
                }
                InAppBrowser.this.titleLabel.setText(str2);
                InAppBrowser.this.addrLabel.setVisibility(4);
                InAppBrowser.this.backButton.setVisibility(4);
                InAppBrowser.this.forwardButton.setVisibility(4);
                InAppBrowser.this.moreButton.setVisibility(4);
            }

            private View createCloseButton(int i69) {
                Resources resources = InAppBrowser.this.f221cordova.getActivity().getResources();
                ImageButton imageButton = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                String packageName = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU36 = C0478xe.UU();
                short s39 = (short) (((~(-5831)) & iUU36) | ((~iUU36) & (-5831)));
                int iUU37 = C0478xe.UU();
                String strBU = C0368kv.BU("F?A?DNRWJ", s39, (short) ((iUU37 | (-5276)) & ((~iUU37) | (~(-5276)))));
                int iUU38 = C0333iU.UU();
                short s40 = (short) (((~21765) & iUU38) | ((~iUU38) & 21765));
                int[] iArr24 = new int["S`NcLLUM".length()];
                Xr xr24 = new Xr("S`NcLLUM");
                int i70 = 0;
                while (xr24.zm()) {
                    int iHm24 = xr24.hm();
                    AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
                    int iBj20 = abstractC0283bUUU24.bj(iHm24);
                    int i71 = s40 + s40;
                    int i72 = s40;
                    while (i72 != 0) {
                        int i73 = i71 ^ i72;
                        i72 = (i71 & i72) << 1;
                        i71 = i73;
                    }
                    int i74 = i71 + i70;
                    iArr24[i70] = abstractC0283bUUU24.kj((i74 & iBj20) + (i74 | iBj20));
                    i70++;
                }
                imageButton.setImageResource(resources.getIdentifier(strBU, new String(iArr24, 0, i70), packageName));
                imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton.setPadding(dpToPixels(12), dpToPixels(14), dpToPixels(24), dpToPixels(14));
                imageButton.getAdjustViewBounds();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams.addRule(11);
                imageButton.setLayoutParams(layoutParams);
                imageButton.setBackground(null);
                imageButton.setId(Integer.valueOf(i69).intValue());
                imageButton.setOnClickListener(new AnonymousClass1());
                return imageButton;
            }

            private int dpToPixels(int i69) {
                return (int) TypedValue.applyDimension(1, i69, InAppBrowser.this.f221cordova.getActivity().getResources().getDisplayMetrics());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v468, types: [android.widget.ViewSwitcher] */
            /* JADX WARN: Type inference failed for: r0v587, types: [int] */
            /* JADX WARN: Type inference failed for: r0v595, types: [int] */
            /* JADX WARN: Type inference failed for: r0v610, types: [int] */
            /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, android.widget.ImageButton] */
            /* JADX WARN: Type inference failed for: r13v16, types: [android.view.View, android.widget.RelativeLayout] */
            /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, android.widget.LinearLayout] */
            /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.widget.ImageButton] */
            /* JADX WARN: Type inference failed for: r1v18, types: [org.apache.cordova.inappbrowser.InAppBrowserDialog] */
            /* JADX WARN: Type inference failed for: r4v1, types: [android.view.View, android.widget.RelativeLayout] */
            /* JADX WARN: Type inference failed for: r4v27, types: [android.view.View, android.widget.LinearLayout] */
            /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, android.widget.ImageButton] */
            /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, android.widget.ImageButton] */
            /* JADX WARN: Type inference failed for: r7v31, types: [android.view.View, android.widget.TextView] */
            /* JADX WARN: Type inference failed for: r8v14, types: [android.view.View, android.widget.RelativeLayout] */
            /* JADX WARN: Type inference failed for: r8v15, types: [android.view.View, android.widget.TextView] */
            /* JADX WARN: Type inference failed for: r8v16, types: [android.view.View, android.widget.RelativeLayout] */
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (InAppBrowser.this.dialog != null) {
                    InAppBrowser.this.dialog.dismiss();
                }
                InAppBrowser.this.dialog = new InAppBrowserDialog(InAppBrowser.this.f221cordova.getActivity(), R.style.Theme.NoTitleBar);
                InAppBrowser.this.dialog.getWindow().getAttributes().windowAnimations = R.style.Animation.Dialog;
                InAppBrowser.this.dialog.requestWindowFeature(1);
                InAppBrowser.this.dialog.setCancelable(true);
                InAppBrowser.this.dialog.inAppBrowser = InAppBrowser.this;
                ?? linearLayout = new LinearLayout(InAppBrowser.this.f221cordova.getActivity());
                linearLayout.setOrientation(1);
                ?? relativeLayout = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                relativeLayout.setBackgroundColor(-1);
                relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, dpToPixels(44)));
                relativeLayout.setPadding(0, 0, 0, 0);
                relativeLayout.setHorizontalGravity(3);
                relativeLayout.setVerticalGravity(16);
                ?? imageButton = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams.addRule(5);
                imageButton.setLayoutParams(layoutParams);
                Integer num = 2;
                imageButton.setId(num.intValue());
                Resources resources = InAppBrowser.this.f221cordova.getActivity().getResources();
                String packageName = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU36 = KK.UU();
                short s39 = (short) (((~(-20221)) & iUU36) | ((~iUU36) & (-20221)));
                int[] iArr24 = new int["E\u0016X2K\u0001)N\tQ4W''".length()];
                Xr xr24 = new Xr("E\u0016X2K\u0001)N\tQ4W''");
                short s40 = 0;
                while (xr24.zm()) {
                    int iHm24 = xr24.hm();
                    AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
                    int iBj20 = abstractC0283bUUU24.bj(iHm24);
                    short s41 = C0495yd.UU[s40 % C0495yd.UU.length];
                    short s42 = s39;
                    int i69 = s39;
                    while (i69 != 0) {
                        int i70 = s42 ^ i69;
                        i69 = (s42 & i69) << 1;
                        s42 = i70 == true ? 1 : 0;
                    }
                    int i71 = (s42 & s40) + (s42 | s40);
                    iArr24[s40] = abstractC0283bUUU24.kj(((s41 | i71) & ((~s41) | (~i71))) + iBj20);
                    s40 = (s40 & 1) + (s40 | 1);
                }
                String str30 = new String(iArr24, 0, s40);
                String strPU = LX.pU("\u001f`% \u0002SM\u001c", (short) (ZK.UU() ^ 19295), (short) (ZK.UU() ^ 4395));
                imageButton.setImageResource(resources.getIdentifier(str30, strPU, packageName));
                imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton.setPadding(dpToPixels(16), dpToPixels(14), dpToPixels(12), dpToPixels(14));
                imageButton.setBackground(null);
                imageButton.getAdjustViewBounds();
                imageButton.setOnClickListener(new AnonymousClass3());
                InAppBrowser.this.backButton = imageButton;
                relativeLayout.addView(imageButton);
                ?? imageButton2 = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams2.addRule(1, 2);
                imageButton2.setLayoutParams(layoutParams2);
                Integer num2 = 3;
                imageButton2.setId(num2.intValue());
                String packageName2 = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU37 = qd.UU();
                short s43 = (short) (((~(-822)) & iUU37) | ((~iUU37) & (-822)));
                int[] iArr25 = new int["g`b`cuvt}fzrqs\u0001".length()];
                Xr xr25 = new Xr("g`b`cuvt}fzrqs\u0001");
                short s44 = 0;
                while (xr25.zm()) {
                    int iHm25 = xr25.hm();
                    AbstractC0283bU abstractC0283bUUU25 = AbstractC0283bU.UU(iHm25);
                    iArr25[s44] = abstractC0283bUUU25.kj(abstractC0283bUUU25.bj(iHm25) - ((s43 & s44) + (s43 | s44)));
                    int i72 = 1;
                    while (i72 != 0) {
                        int i73 = s44 ^ i72;
                        i72 = (s44 & i72) << 1;
                        s44 = i73 == true ? 1 : 0;
                    }
                }
                imageButton2.setImageResource(resources.getIdentifier(new String(iArr25, 0, s44), strPU, packageName2));
                imageButton2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton2.setPadding(dpToPixels(12), dpToPixels(14), dpToPixels(12), dpToPixels(14));
                imageButton2.setBackground(null);
                imageButton2.getAdjustViewBounds();
                imageButton2.setOnClickListener(new AnonymousClass4());
                InAppBrowser.this.forwardButton = imageButton2;
                relativeLayout.addView(imageButton2);
                InAppBrowser.this.titleLabel = new TextView(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, dpToPixels(23));
                layoutParams3.addRule(14);
                layoutParams3.addRule(6);
                layoutParams3.addRule(1, 3);
                layoutParams3.addRule(0, 4);
                TextView textView = InAppBrowser.this.titleLabel;
                AppCompatActivity activity = InAppBrowser.this.f221cordova.getActivity();
                int iUU38 = GZ.UU();
                short s45 = (short) ((iUU38 | 4992) & ((~iUU38) | (~4992)));
                int iUU39 = GZ.UU();
                String strXU = ServiceConnectionC0361kT.XU("37*.4:4", s45, (short) ((iUU39 | 19187) & ((~iUU39) | (~19187))));
                textView.setText(InAppBrowser.getResourceString(activity, strXU));
                Integer num3 = 6;
                InAppBrowser.this.titleLabel.setId(num3.intValue());
                InAppBrowser.this.titleLabel.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                InAppBrowser.this.titleLabel.setTypeface(null, 1);
                InAppBrowser.this.titleLabel.setTextSize(1, 17.0f);
                InAppBrowser.this.titleLabel.setLayoutParams(layoutParams3);
                InAppBrowser.this.titleLabel.setGravity(17);
                InAppBrowser.this.titleLabel.setBackground(null);
                InAppBrowser.this.titleLabel.setEllipsize(TextUtils.TruncateAt.END);
                InAppBrowser.this.titleLabel.setLines(1);
                relativeLayout.addView(InAppBrowser.this.titleLabel);
                InAppBrowser.this.addrLabel = new TextView(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, dpToPixels(21));
                layoutParams4.addRule(14);
                layoutParams4.addRule(12);
                layoutParams4.addRule(1, 3);
                layoutParams4.addRule(0, 4);
                InAppBrowser.this.addrLabel.setText(InAppBrowser.getResourceString(InAppBrowser.this.f221cordova.getActivity(), strXU));
                Integer num4 = 7;
                InAppBrowser.this.addrLabel.setId(num4.intValue());
                TextView textView2 = InAppBrowser.this.addrLabel;
                short sUU16 = (short) (Xe.UU() ^ (-11454));
                short sUU17 = (short) (Xe.UU() ^ (-30005));
                int[] iArr26 = new int["\r{z&]\f\b".length()];
                Xr xr26 = new Xr("\r{z&]\f\b");
                short s46 = 0;
                while (xr26.zm()) {
                    int iHm26 = xr26.hm();
                    AbstractC0283bU abstractC0283bUUU26 = AbstractC0283bU.UU(iHm26);
                    iArr26[s46] = abstractC0283bUUU26.kj(((s46 * sUU17) ^ sUU16) + abstractC0283bUUU26.bj(iHm26));
                    s46 = (s46 & 1) + (s46 | 1);
                }
                textView2.setTextColor(Color.parseColor(new String(iArr26, 0, s46)));
                InAppBrowser.this.addrLabel.setTypeface(null, 1);
                InAppBrowser.this.addrLabel.setTextSize(1, 13.0f);
                InAppBrowser.this.addrLabel.setLayoutParams(layoutParams4);
                InAppBrowser.this.addrLabel.setGravity(17);
                InAppBrowser.this.addrLabel.setBackground(null);
                InAppBrowser.this.addrLabel.setEllipsize(TextUtils.TruncateAt.END);
                InAppBrowser.this.addrLabel.setLines(1);
                relativeLayout.addView(InAppBrowser.this.addrLabel);
                ?? imageButton3 = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams5.addRule(0, 5);
                imageButton3.setLayoutParams(layoutParams5);
                Integer num5 = 4;
                imageButton3.setId(num5.intValue());
                String packageName3 = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU40 = Xe.UU();
                imageButton3.setImageResource(resources.getIdentifier(C0520zr.VU("j<\rh%a~ ", (short) (((~(-31162)) & iUU40) | ((~iUU40) & (-31162)))), strPU, packageName3));
                imageButton3.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton3.setPadding(dpToPixels(12), dpToPixels(14), dpToPixels(12), dpToPixels(14));
                imageButton3.setBackground(null);
                imageButton3.getAdjustViewBounds();
                imageButton3.setOnClickListener(new AnonymousClass5(imageButton3));
                InAppBrowser.this.moreButton = imageButton3;
                relativeLayout.addView(imageButton3);
                Resources resources2 = InAppBrowser.this.f221cordova.getActivity().getResources();
                ?? imageButton4 = new ImageButton(InAppBrowser.this.f221cordova.getActivity());
                String packageName4 = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU41 = C0333iU.UU();
                short s47 = (short) ((iUU41 | 15126) & ((~iUU41) | (~15126)));
                int[] iArr27 = new int["ULLHKSUXI".length()];
                Xr xr27 = new Xr("ULLHKSUXI");
                short s48 = 0;
                while (xr27.zm()) {
                    int iHm27 = xr27.hm();
                    AbstractC0283bU abstractC0283bUUU27 = AbstractC0283bU.UU(iHm27);
                    int iBj21 = abstractC0283bUUU27.bj(iHm27);
                    int i74 = s47 + s48;
                    while (iBj21 != 0) {
                        int i75 = i74 ^ iBj21;
                        iBj21 = (i74 & iBj21) << 1;
                        i74 = i75;
                    }
                    iArr27[s48] = abstractC0283bUUU27.kj(i74);
                    s48 = (s48 & 1) + (s48 | 1);
                }
                String str31 = new String(iArr27, 0, s48);
                short sUU18 = (short) (C0333iU.UU() ^ 3015);
                int[] iArr28 = new int["\u001c)\u0017,\u0015\u0015\u001e\u0016".length()];
                Xr xr28 = new Xr("\u001c)\u0017,\u0015\u0015\u001e\u0016");
                int i76 = 0;
                while (xr28.zm()) {
                    int iHm28 = xr28.hm();
                    AbstractC0283bU abstractC0283bUUU28 = AbstractC0283bU.UU(iHm28);
                    int iBj22 = abstractC0283bUUU28.bj(iHm28);
                    int i77 = sUU18 + sUU18;
                    int i78 = (i77 & i76) + (i77 | i76);
                    while (iBj22 != 0) {
                        int i79 = i78 ^ iBj22;
                        iBj22 = (i78 & iBj22) << 1;
                        i78 = i79;
                    }
                    iArr28[i76] = abstractC0283bUUU28.kj(i78);
                    i76 = (i76 & 1) + (i76 | 1);
                }
                imageButton4.setImageResource(resources2.getIdentifier(str31, new String(iArr28, 0, i76), packageName4));
                imageButton4.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageButton4.setPadding(dpToPixels(12), dpToPixels(14), dpToPixels(24), dpToPixels(14));
                imageButton4.getAdjustViewBounds();
                RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams6.addRule(11);
                imageButton4.setLayoutParams(layoutParams6);
                imageButton4.setBackground(null);
                Integer num6 = 5;
                imageButton4.setId(num6.intValue());
                imageButton4.setOnClickListener(new AnonymousClass1());
                relativeLayout.addView(imageButton4);
                linearLayout.addView(relativeLayout);
                if (!InAppBrowser.this.ctbcmode) {
                    InAppBrowser.this.titleLabel.setText(str2);
                    InAppBrowser.this.addrLabel.setVisibility(4);
                    InAppBrowser.this.backButton.setVisibility(4);
                    InAppBrowser.this.forwardButton.setVisibility(4);
                    InAppBrowser.this.moreButton.setVisibility(4);
                }
                InAppBrowser.this.inAppWebView = new WebView(InAppBrowser.this.f221cordova.getActivity());
                InAppBrowser.this.inAppWebView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                Integer num7 = 8;
                InAppBrowser.this.inAppWebView.setId(num7.intValue());
                InAppBrowser.this.inAppWebView.setWebChromeClient(new InAppChromeClient(cordovaWebView) { // from class: org.apache.cordova.inappbrowser.InAppBrowser.7.2
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i80) throws JSONException {
                        super.onProgressChanged(webView, i80);
                        if (i80 != 100) {
                            AppCompatActivity activity2 = InAppBrowser.this.f221cordova.getActivity();
                            int iUU42 = qd.UU();
                            short s49 = (short) (((~(-11954)) & iUU42) | ((~iUU42) & (-11954)));
                            int iUU43 = qd.UU();
                            short s50 = (short) (((~(-16460)) & iUU43) | ((~iUU43) & (-16460)));
                            int[] iArr29 = new int["26)-393".length()];
                            Xr xr29 = new Xr("26)-393");
                            int i81 = 0;
                            while (xr29.zm()) {
                                int iHm29 = xr29.hm();
                                AbstractC0283bU abstractC0283bUUU29 = AbstractC0283bU.UU(iHm29);
                                int iBj23 = abstractC0283bUUU29.bj(iHm29);
                                short s51 = s49;
                                int i82 = i81;
                                while (i82 != 0) {
                                    int i83 = s51 ^ i82;
                                    i82 = (s51 & i82) << 1;
                                    s51 = i83 == true ? 1 : 0;
                                }
                                iArr29[i81] = abstractC0283bUUU29.kj((iBj23 - s51) + s50);
                                int i84 = 1;
                                while (i84 != 0) {
                                    int i85 = i81 ^ i84;
                                    i84 = (i81 & i84) << 1;
                                    i81 = i85;
                                }
                            }
                            if (InAppBrowser.getResourceString(activity2, new String(iArr29, 0, i81)).equals(InAppBrowser.this.addrLabel.getText())) {
                                try {
                                    InAppBrowser.this.addrLabel.setText(new URL(str).getHost());
                                    return;
                                } catch (MalformedURLException e7) {
                                    e7.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        if (InAppBrowser.this.ctbcmode) {
                            AppCompatActivity activity3 = InAppBrowser.this.f221cordova.getActivity();
                            ImageButton imageButton5 = InAppBrowser.this.backButton;
                            boolean zCanGoBack = InAppBrowser.this.inAppWebView.canGoBack();
                            int iUU44 = GZ.UU();
                            short s52 = (short) ((iUU44 | 3593) & ((~iUU44) | (~3593)));
                            int[] iArr30 = new int["unljq\u0004\u0001~\ft~x~\u000e".length()];
                            Xr xr30 = new Xr("unljq\u0004\u0001~\ft~x~\u000e");
                            int i86 = 0;
                            while (xr30.zm()) {
                                int iHm30 = xr30.hm();
                                AbstractC0283bU abstractC0283bUUU30 = AbstractC0283bU.UU(iHm30);
                                iArr30[i86] = abstractC0283bUUU30.kj(abstractC0283bUUU30.bj(iHm30) - (((~i86) & s52) | ((~s52) & i86)));
                                int i87 = 1;
                                while (i87 != 0) {
                                    int i88 = i86 ^ i87;
                                    i87 = (i86 & i87) << 1;
                                    i86 = i88;
                                }
                            }
                            InAppBrowser.changeButtonState(activity3, imageButton5, zCanGoBack, new String(iArr30, 0, i86));
                            AppCompatActivity activity4 = InAppBrowser.this.f221cordova.getActivity();
                            ImageButton imageButton6 = InAppBrowser.this.forwardButton;
                            boolean zCanGoForward = InAppBrowser.this.inAppWebView.canGoForward();
                            int iUU45 = C0478xe.UU();
                            short s53 = (short) ((iUU45 | (-18327)) & ((~iUU45) | (~(-18327))));
                            int iUU46 = C0478xe.UU();
                            short s54 = (short) (((~(-21377)) & iUU46) | ((~iUU46) & (-21377)));
                            int[] iArr31 = new int["V [e\u001e\u00045J\u0005?\u0007\u0014A\u0019U".length()];
                            Xr xr31 = new Xr("V [e\u001e\u00045J\u0005?\u0007\u0014A\u0019U");
                            short s55 = 0;
                            while (xr31.zm()) {
                                int iHm31 = xr31.hm();
                                AbstractC0283bU abstractC0283bUUU31 = AbstractC0283bU.UU(iHm31);
                                int iBj24 = abstractC0283bUUU31.bj(iHm31);
                                int i89 = s55 * s54;
                                iArr31[s55] = abstractC0283bUUU31.kj(iBj24 - (((~s53) & i89) | ((~i89) & s53)));
                                int i90 = 1;
                                while (i90 != 0) {
                                    int i91 = s55 ^ i90;
                                    i90 = (s55 & i90) << 1;
                                    s55 = i91 == true ? 1 : 0;
                                }
                            }
                            InAppBrowser.changeButtonState(activity4, imageButton6, zCanGoForward, new String(iArr31, 0, s55));
                            try {
                                JSONObject jSONObject4 = new JSONObject();
                                int iUU47 = Bf.UU();
                                String strBU = C0368kv.BU("ciaW", (short) (((~(-31534)) & iUU47) | ((~iUU47) & (-31534))), (short) (Bf.UU() ^ (-28888)));
                                short sUU19 = (short) (C0478xe.UU() ^ (-199));
                                int[] iArr32 = new int["UWHJKMQKTH".length()];
                                Xr xr32 = new Xr("UWHJKMQKTH");
                                int i92 = 0;
                                while (xr32.zm()) {
                                    int iHm32 = xr32.hm();
                                    AbstractC0283bU abstractC0283bUUU32 = AbstractC0283bU.UU(iHm32);
                                    int iBj25 = abstractC0283bUUU32.bj(iHm32);
                                    int i93 = sUU19 + sUU19;
                                    int i94 = sUU19;
                                    while (i94 != 0) {
                                        int i95 = i93 ^ i94;
                                        i94 = (i93 & i94) << 1;
                                        i93 = i95;
                                    }
                                    int i96 = i92;
                                    while (i96 != 0) {
                                        int i97 = i93 ^ i96;
                                        i96 = (i93 & i96) << 1;
                                        i93 = i97;
                                    }
                                    iArr32[i92] = abstractC0283bUUU32.kj(i93 + iBj25);
                                    int i98 = 1;
                                    while (i98 != 0) {
                                        int i99 = i92 ^ i98;
                                        i98 = (i92 & i98) << 1;
                                        i92 = i99;
                                    }
                                }
                                jSONObject4.put(strBU, new String(iArr32, 0, i92));
                                int iUU48 = qd.UU();
                                jSONObject4.put(Lq.xU("\u007f4R", (short) ((iUU48 | (-438)) & ((~iUU48) | (~(-438))))), InAppBrowser.this.inAppWebView.getUrl());
                                InAppBrowser.m2135$$Nest$msendUpdate(InAppBrowser.this, jSONObject4, true);
                            } catch (JSONException unused) {
                                int iUU49 = Bf.UU();
                                short s56 = (short) ((iUU49 | (-24452)) & ((~iUU49) | (~(-24452))));
                                int iUU50 = Bf.UU();
                                short s57 = (short) ((iUU50 | (-22016)) & ((~iUU50) | (~(-22016))));
                                int[] iArr33 = new int["s\u001a98SJ\bBE\u007f\u000e\u0007".length()];
                                Xr xr33 = new Xr("s\u001a98SJ\bBE\u007f\u000e\u0007");
                                short s58 = 0;
                                while (xr33.zm()) {
                                    int iHm33 = xr33.hm();
                                    AbstractC0283bU abstractC0283bUUU33 = AbstractC0283bU.UU(iHm33);
                                    int iBj26 = abstractC0283bUUU33.bj(iHm33);
                                    short s59 = C0495yd.UU[s58 % C0495yd.UU.length];
                                    int i100 = s58 * s57;
                                    int i101 = s56;
                                    while (i101 != 0) {
                                        int i102 = i100 ^ i101;
                                        i101 = (i100 & i101) << 1;
                                        i100 = i102;
                                    }
                                    iArr33[s58] = abstractC0283bUUU33.kj(iBj26 - ((s59 | i100) & ((~s59) | (~i100))));
                                    int i103 = 1;
                                    while (i103 != 0) {
                                        int i104 = s58 ^ i103;
                                        i103 = (s58 & i103) << 1;
                                        s58 = i104 == true ? 1 : 0;
                                    }
                                }
                                String str32 = new String(iArr33, 0, s58);
                                int iUU51 = qd.UU();
                                LOG.e(str32, C0470xS.UU("][o]\u001dmajfew$ugz{nn+\u0001|.\u007f\u007f\u0005\u0007`y\t\nx\u007f~:\u0004}\u0011>\u0003\u0002\u0017\u0016\t\tE\bGr|yyL\u0013!\" $`", (short) ((iUU51 | (-24185)) & ((~iUU51) | (~(-24185))))));
                            }
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                        int iUU42 = KK.UU();
                        String strJU = TL.JU(")$8|B\u001a\u001d[l>.\u000e", (short) ((iUU42 | (-371)) & ((~iUU42) | (~(-371)))), (short) (KK.UU() ^ (-20955)));
                        int iUU43 = GZ.UU();
                        short s49 = (short) (((~17862) & iUU43) | ((~iUU43) & 17862));
                        int[] iArr29 = new int["3!q[lZ$;\u0014hTKI\\M2s".length()];
                        Xr xr29 = new Xr("3!q[lZ$;\u0014hTKI\\M2s");
                        int i80 = 0;
                        while (xr29.zm()) {
                            int iHm29 = xr29.hm();
                            AbstractC0283bU abstractC0283bUUU29 = AbstractC0283bU.UU(iHm29);
                            int iBj23 = abstractC0283bUUU29.bj(iHm29);
                            short s50 = C0495yd.UU[i80 % C0495yd.UU.length];
                            short s51 = s49;
                            int i81 = i80;
                            while (i81 != 0) {
                                int i82 = s51 ^ i81;
                                i81 = (s51 & i81) << 1;
                                s51 = i82 == true ? 1 : 0;
                            }
                            iArr29[i80] = abstractC0283bUUU29.kj(iBj23 - (s50 ^ s51));
                            i80 = (i80 & 1) + (i80 | 1);
                        }
                        LOG.d(strJU, new String(iArr29, 0, i80));
                        if (InAppBrowser.this.mUploadCallbackLollipop != null) {
                            InAppBrowser.this.mUploadCallbackLollipop.onReceiveValue(null);
                        }
                        InAppBrowser.this.mUploadCallbackLollipop = valueCallback;
                        int iUU44 = Bf.UU();
                        Intent intent = new Intent(ServiceConnectionC0361kT.gU("WcXeaZT\u001dW[`PX]\u0016HIYMRP\u000f'$2<\u001f*(-\u001d%*", (short) ((iUU44 | (-31355)) & ((~iUU44) | (~(-31355))))));
                        int iUU45 = KK.UU();
                        intent.addCategory(C0317gZ.KU("1=2?;4.v15:*27o$!3#$+-3f\u0007\u0007z\u0003tt}u", (short) ((iUU45 | (-2673)) & ((~iUU45) | (~(-2673))))));
                        intent.setType(C0300eb.QU("\u0005\u000b\u0003", (short) (C0333iU.UU() ^ 3677)));
                        CordovaInterface cordovaInterface = InAppBrowser.this.f221cordova;
                        InAppBrowser inAppBrowser = InAppBrowser.this;
                        short sUU19 = (short) (qd.UU() ^ (-23320));
                        int iUU46 = qd.UU();
                        short s52 = (short) ((iUU46 | (-11834)) & ((~iUU46) | (~(-11834))));
                        int[] iArr30 = new int["\u001e/5-*:d\n,.&".length()];
                        Xr xr30 = new Xr("\u001e/5-*:d\n,.&");
                        int i83 = 0;
                        while (xr30.zm()) {
                            int iHm30 = xr30.hm();
                            AbstractC0283bU abstractC0283bUUU30 = AbstractC0283bU.UU(iHm30);
                            int iBj24 = abstractC0283bUUU30.bj(iHm30);
                            short s53 = sUU19;
                            int i84 = i83;
                            while (i84 != 0) {
                                int i85 = s53 ^ i84;
                                i84 = (s53 & i84) << 1;
                                s53 = i85 == true ? 1 : 0;
                            }
                            iArr30[i83] = abstractC0283bUUU30.kj((s53 + iBj24) - s52);
                            int i86 = 1;
                            while (i86 != 0) {
                                int i87 = i83 ^ i86;
                                i86 = (i83 & i86) << 1;
                                i83 = i87;
                            }
                        }
                        cordovaInterface.startActivityForResult(inAppBrowser, Intent.createChooser(intent, new String(iArr30, 0, i83)), 2);
                        return true;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v41, types: [int] */
                    public void openFileChooser(ValueCallback<Uri> valueCallback, String str32) {
                        short sUU19 = (short) (qd.UU() ^ (-25411));
                        int[] iArr29 = new int[" F\u001aJK\u001eOMVSFT".length()];
                        Xr xr29 = new Xr(" F\u001aJK\u001eOMVSFT");
                        int i80 = 0;
                        while (xr29.zm()) {
                            int iHm29 = xr29.hm();
                            AbstractC0283bU abstractC0283bUUU29 = AbstractC0283bU.UU(iHm29);
                            int iBj23 = abstractC0283bUUU29.bj(iHm29);
                            int i81 = sUU19 + sUU19;
                            int i82 = sUU19;
                            while (i82 != 0) {
                                int i83 = i81 ^ i82;
                                i82 = (i81 & i82) << 1;
                                i81 = i83;
                            }
                            iArr29[i80] = abstractC0283bUUU29.kj(iBj23 - (i81 + i80));
                            int i84 = 1;
                            while (i84 != 0) {
                                int i85 = i80 ^ i84;
                                i84 = (i80 & i84) << 1;
                                i80 = i85;
                            }
                        }
                        String str33 = new String(iArr29, 0, i80);
                        short sUU20 = (short) (qd.UU() ^ (-5896));
                        int iUU42 = qd.UU();
                        short s49 = (short) ((iUU42 | (-1773)) & ((~iUU42) | (~(-1773))));
                        int[] iArr30 = new int["\u00168:2k\u000e287:+7cuopj".length()];
                        Xr xr30 = new Xr("\u00168:2k\u000e287:+7cuopj");
                        int i86 = 0;
                        while (xr30.zm()) {
                            int iHm30 = xr30.hm();
                            AbstractC0283bU abstractC0283bUUU30 = AbstractC0283bU.UU(iHm30);
                            int iBj24 = abstractC0283bUUU30.bj(iHm30);
                            short s50 = sUU20;
                            int i87 = i86;
                            while (i87 != 0) {
                                int i88 = s50 ^ i87;
                                i87 = (s50 & i87) << 1;
                                s50 = i88 == true ? 1 : 0;
                            }
                            int i89 = s50 + iBj24;
                            int i90 = s49;
                            while (i90 != 0) {
                                int i91 = i89 ^ i90;
                                i90 = (i89 & i90) << 1;
                                i89 = i91;
                            }
                            iArr30[i86] = abstractC0283bUUU30.kj(i89);
                            i86++;
                        }
                        LOG.d(str33, new String(iArr30, 0, i86));
                        InAppBrowser.this.mUploadCallback = valueCallback;
                        int iUU43 = GZ.UU();
                        short s51 = (short) (((~11808) & iUU43) | ((~iUU43) & 11808));
                        int[] iArr31 = new int["LZQ`^YU \\bi[el'[^pfmm.HGWcHUU\\NX_".length()];
                        Xr xr31 = new Xr("LZQ`^YU \\bi[el'[^pfmm.HGWcHUU\\NX_");
                        short s52 = 0;
                        while (xr31.zm()) {
                            int iHm31 = xr31.hm();
                            AbstractC0283bU abstractC0283bUUU31 = AbstractC0283bU.UU(iHm31);
                            int iBj25 = abstractC0283bUUU31.bj(iHm31);
                            short s53 = s51;
                            int i92 = s51;
                            while (i92 != 0) {
                                int i93 = s53 ^ i92;
                                i92 = (s53 & i92) << 1;
                                s53 = i93 == true ? 1 : 0;
                            }
                            iArr31[s52] = abstractC0283bUUU31.kj(iBj25 - ((s53 & s52) + (s53 | s52)));
                            s52 = (s52 & 1) + (s52 | 1);
                        }
                        Intent intent = new Intent(new String(iArr31, 0, s52));
                        int iUU44 = ZK.UU();
                        intent.addCategory(XW.jU("\u00059\f\u0002IFh\u0017G\u000eE~\u0005>9\b0T\u001d3.'>p7/\u000f\u0013&tlO", (short) (((~28047) & iUU44) | ((~iUU44) & 28047)), (short) (ZK.UU() ^ 25396)));
                        CordovaInterface cordovaInterface = InAppBrowser.this.f221cordova;
                        InAppBrowser inAppBrowser = InAppBrowser.this;
                        int iUU45 = Xe.UU();
                        cordovaInterface.startActivityForResult(inAppBrowser, Intent.createChooser(intent, uq.vU("\u0003\u0016\u001e\u0018\u0017)U|\u0011\u0015\u000f", (short) (((~(-30583)) & iUU45) | ((~iUU45) & (-30583))))), 1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v56, types: [int] */
                    public void openFileChooser(ValueCallback<Uri> valueCallback, String str32, String str33) {
                        short sUU19 = (short) (C0333iU.UU() ^ 24174);
                        short sUU20 = (short) (C0333iU.UU() ^ 9585);
                        int[] iArr29 = new int[" \u0006\u0014\u0004/?+\u0014`\u001a0|".length()];
                        Xr xr29 = new Xr(" \u0006\u0014\u0004/?+\u0014`\u001a0|");
                        short s49 = 0;
                        while (xr29.zm()) {
                            int iHm29 = xr29.hm();
                            AbstractC0283bU abstractC0283bUUU29 = AbstractC0283bU.UU(iHm29);
                            int iBj23 = abstractC0283bUUU29.bj(iHm29);
                            int i80 = s49 * sUU20;
                            iArr29[s49] = abstractC0283bUUU29.kj(iBj23 - (((~sUU19) & i80) | ((~i80) & sUU19)));
                            int i81 = 1;
                            while (i81 != 0) {
                                int i82 = s49 ^ i81;
                                i81 = (s49 & i81) << 1;
                                s49 = i82 == true ? 1 : 0;
                            }
                        }
                        String str34 = new String(iArr29, 0, s49);
                        int iUU42 = Xe.UU();
                        short s50 = (short) ((iUU42 | (-15498)) & ((~iUU42) | (~(-15498))));
                        int iUU43 = Xe.UU();
                        LOG.d(str34, C0368kv.BU("\u0006*.(c\b.67</=k\u0001{\u007fz", s50, (short) ((iUU43 | (-24824)) & ((~iUU43) | (~(-24824))))));
                        int iUU44 = C0478xe.UU();
                        String strPU2 = QS.PU("Ae7ed5d`gbS_", (short) (((~(-25995)) & iUU44) | ((~iUU44) & (-25995))));
                        int iUU45 = C0478xe.UU();
                        short s51 = (short) ((iUU45 | (-12179)) & ((~iUU45) | (~(-12179))));
                        int[] iArr30 = new int["\u0016\n\\<\u0018_/`\u0017}sXp{h\u0007N".length()];
                        Xr xr30 = new Xr("\u0016\n\\<\u0018_/`\u0017}sXp{h\u0007N");
                        int i83 = 0;
                        while (xr30.zm()) {
                            int iHm30 = xr30.hm();
                            AbstractC0283bU abstractC0283bUUU30 = AbstractC0283bU.UU(iHm30);
                            int iBj24 = abstractC0283bUUU30.bj(iHm30);
                            short s52 = C0495yd.UU[i83 % C0495yd.UU.length];
                            int i84 = s51 + s51;
                            int i85 = i83;
                            while (i85 != 0) {
                                int i86 = i84 ^ i85;
                                i85 = (i84 & i85) << 1;
                                i84 = i86;
                            }
                            iArr30[i83] = abstractC0283bUUU30.kj((s52 ^ i84) + iBj24);
                            int i87 = 1;
                            while (i87 != 0) {
                                int i88 = i83 ^ i87;
                                i87 = (i83 & i87) << 1;
                                i83 = i88;
                            }
                        }
                        LOG.d(strPU2, new String(iArr30, 0, i83));
                        InAppBrowser.this.mUploadCallback = valueCallback;
                        int iUU46 = C0478xe.UU();
                        short s53 = (short) ((iUU46 | (-32497)) & ((~iUU46) | (~(-32497))));
                        int iUU47 = C0478xe.UU();
                        short s54 = (short) ((iUU47 | (-2617)) & ((~iUU47) | (~(-2617))));
                        int[] iArr31 = new int["z|7\u0007\u007f\u000f8Q\u0015#\u0013d\u0005kx'7F]Q);{\u001d\ti\u0006t=\u0002B\u0014K".length()];
                        Xr xr31 = new Xr("z|7\u0007\u007f\u000f8Q\u0015#\u0013d\u0005kx'7F]Q);{\u001d\ti\u0006t=\u0002B\u0014K");
                        short s55 = 0;
                        while (xr31.zm()) {
                            int iHm31 = xr31.hm();
                            AbstractC0283bU abstractC0283bUUU31 = AbstractC0283bU.UU(iHm31);
                            int iBj25 = abstractC0283bUUU31.bj(iHm31);
                            short s56 = C0495yd.UU[s55 % C0495yd.UU.length];
                            int i89 = s55 * s54;
                            int i90 = (i89 & s53) + (i89 | s53);
                            iArr31[s55] = abstractC0283bUUU31.kj(iBj25 - (((~i90) & s56) | ((~s56) & i90)));
                            s55 = (s55 & 1) + (s55 | 1);
                        }
                        Intent intent = new Intent(new String(iArr31, 0, s55));
                        int iUU48 = C0478xe.UU();
                        intent.addCategory(C0470xS.UU(";I@OMHD\u000fKQXJT[\u0016LK_QT]ai\u001fAC9C79D>", (short) ((iUU48 | (-24437)) & ((~iUU48) | (~(-24437))))));
                        CordovaInterface cordovaInterface = InAppBrowser.this.f221cordova;
                        InAppBrowser inAppBrowser = InAppBrowser.this;
                        int iUU49 = Xe.UU();
                        cordovaInterface.startActivityForResult(inAppBrowser, Intent.createChooser(intent, ServiceConnectionC0361kT.XU("5HPJI[\b/SWQ", (short) (((~(-12341)) & iUU49) | ((~iUU49) & (-12341))), (short) (Xe.UU() ^ (-6630)))), 1);
                    }
                });
                InAppBrowser inAppBrowser = InAppBrowser.this;
                InAppBrowser inAppBrowser2 = InAppBrowser.this;
                inAppBrowser.currentClient = inAppBrowser2.new InAppBrowserClient(cordovaWebView, inAppBrowser2.edittext, InAppBrowser.this.beforeload);
                InAppBrowser.this.inAppWebView.setWebViewClient(InAppBrowser.this.currentClient);
                WebSettings settings = InAppBrowser.this.inAppWebView.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setJavaScriptCanOpenWindowsAutomatically(true);
                settings.setBuiltInZoomControls(InAppBrowser.this.showZoomControls);
                settings.setPluginState(WebSettings.PluginState.ON);
                settings.setMediaPlaybackRequiresUserGesture(InAppBrowser.this.mediaPlaybackRequiresUserGesture);
                WebView webView = InAppBrowser.this.inAppWebView;
                Object obj = new Object() { // from class: org.apache.cordova.inappbrowser.InAppBrowser.7.1JsObject
                    @JavascriptInterface
                    public void postMessage(String str32) throws JSONException {
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            short sUU19 = (short) (Xe.UU() ^ (-9608));
                            int[] iArr29 = new int["nrl`".length()];
                            Xr xr29 = new Xr("nrl`");
                            int i80 = 0;
                            while (xr29.zm()) {
                                int iHm29 = xr29.hm();
                                AbstractC0283bU abstractC0283bUUU29 = AbstractC0283bU.UU(iHm29);
                                iArr29[i80] = abstractC0283bUUU29.kj(abstractC0283bUUU29.bj(iHm29) - (sUU19 ^ i80));
                                i80++;
                            }
                            String str33 = new String(iArr29, 0, i80);
                            int iUU42 = C0333iU.UU();
                            short s49 = (short) (((~5099) & iUU42) | ((~iUU42) & 5099));
                            short sUU20 = (short) (C0333iU.UU() ^ 29322);
                            int[] iArr30 = new int["=\u000b\u001f\u0015hdW".length()];
                            Xr xr30 = new Xr("=\u000b\u001f\u0015hdW");
                            int i81 = 0;
                            while (xr30.zm()) {
                                int iHm30 = xr30.hm();
                                AbstractC0283bU abstractC0283bUUU30 = AbstractC0283bU.UU(iHm30);
                                iArr30[i81] = abstractC0283bUUU30.kj(abstractC0283bUUU30.bj(iHm30) - ((i81 * sUU20) ^ s49));
                                i81++;
                            }
                            jSONObject4.put(str33, new String(iArr30, 0, i81));
                            int iUU43 = qd.UU();
                            jSONObject4.put(C0368kv.BU("75I7", (short) (((~(-3307)) & iUU43) | ((~iUU43) & (-3307))), (short) (qd.UU() ^ (-21033))), new JSONObject(str32));
                            InAppBrowser.m2135$$Nest$msendUpdate(InAppBrowser.this, jSONObject4, true);
                        } catch (JSONException unused) {
                            int iUU44 = C0478xe.UU();
                            short s50 = (short) ((iUU44 | (-7974)) & ((~iUU44) | (~(-7974))));
                            int[] iArr31 = new int["MqCqpAplsn_k".length()];
                            Xr xr31 = new Xr("MqCqpAplsn_k");
                            int i82 = 0;
                            while (xr31.zm()) {
                                int iHm31 = xr31.hm();
                                AbstractC0283bU abstractC0283bUUU31 = AbstractC0283bU.UU(iHm31);
                                int iBj23 = abstractC0283bUUU31.bj(iHm31);
                                int i83 = (s50 & s50) + (s50 | s50) + s50 + i82;
                                iArr31[i82] = abstractC0283bUUU31.kj((i83 & iBj23) + (i83 | iBj23));
                                i82++;
                            }
                            LOG.e(new String(iArr31, 0, i82), Lq.xU("*WN\u001e\u001e\"+u\u0013\u007f\t\u001c\u001b\u0010@)OR(F\u0004~gl\u00032/ *^b\u000f/\u000e\u0007Ht?{\u000e H`{{S72Kix \u0006*q>C\\", (short) (Xe.UU() ^ (-28602))));
                        }
                    }
                };
                int iUU42 = KK.UU();
                short s49 = (short) ((iUU42 | (-3438)) & ((~iUU42) | (~(-3438))));
                int[] iArr29 = new int["FQWHNTB?TKO".length()];
                Xr xr29 = new Xr("FQWHNTB?TKO");
                int i80 = 0;
                while (xr29.zm()) {
                    int iHm29 = xr29.hm();
                    AbstractC0283bU abstractC0283bUUU29 = AbstractC0283bU.UU(iHm29);
                    iArr29[i80] = abstractC0283bUUU29.kj((s49 ^ i80) + abstractC0283bUUU29.bj(iHm29));
                    i80++;
                }
                webView.addJavascriptInterface(obj, new String(iArr29, 0, i80));
                CordovaPreferences cordovaPreferences = InAppBrowser.this.preferences;
                int iUU43 = Bf.UU();
                short s50 = (short) (((~(-27365)) & iUU43) | ((~iUU43) & (-27365)));
                short sUU19 = (short) (Bf.UU() ^ (-13466));
                int[] iArr30 = new int["'M;GF<66%B3?\r2/7<".length()];
                Xr xr30 = new Xr("'M;GF<66%B3?\r2/7<");
                int i81 = 0;
                while (xr30.zm()) {
                    int iHm30 = xr30.hm();
                    AbstractC0283bU abstractC0283bUUU30 = AbstractC0283bU.UU(iHm30);
                    int iBj23 = abstractC0283bUUU30.bj(iHm30);
                    short s51 = s50;
                    int i82 = i81;
                    while (i82 != 0) {
                        int i83 = s51 ^ i82;
                        i82 = (s51 & i82) << 1;
                        s51 = i83 == true ? 1 : 0;
                    }
                    while (iBj23 != 0) {
                        int i84 = s51 ^ iBj23;
                        iBj23 = (s51 & iBj23) << 1;
                        s51 = i84 == true ? 1 : 0;
                    }
                    iArr30[i81] = abstractC0283bUUU30.kj(s51 - sUU19);
                    int i85 = 1;
                    while (i85 != 0) {
                        int i86 = i81 ^ i85;
                        i85 = (i81 & i85) << 1;
                        i81 = i86;
                    }
                }
                String string3 = cordovaPreferences.getString(new String(iArr30, 0, i81), null);
                CordovaPreferences cordovaPreferences2 = InAppBrowser.this.preferences;
                int iUU44 = Xe.UU();
                String string4 = cordovaPreferences2.getString(C0470xS.kU("/_`V`WIh[i9`_ip", (short) ((iUU44 | (-23039)) & ((~iUU44) | (~(-23039))))), null);
                if (string3 != null) {
                    settings.setUserAgentString(string3);
                }
                if (string4 != null) {
                    StringBuilder sbAppend = new StringBuilder().append(settings.getUserAgentString());
                    int iUU45 = KK.UU();
                    short s52 = (short) ((iUU45 | (-10257)) & ((~iUU45) | (~(-10257))));
                    int iUU46 = KK.UU();
                    settings.setUserAgentString(sbAppend.append(C0388nq.GU("~", s52, (short) ((iUU46 | (-4230)) & ((~iUU46) | (~(-4230)))))).append(string4).toString());
                }
                Bundle extras = InAppBrowser.this.f221cordova.getActivity().getIntent().getExtras();
                if (extras == null) {
                    z = true;
                } else {
                    short sUU20 = (short) (Xe.UU() ^ (-14894));
                    int[] iArr31 = new int["o\u0016i\u001a\u001bm\u001f\u001d&#\u0016$\u0006($(\u0018\u001f\u001e~)\u001d\u001f*$$".length()];
                    Xr xr31 = new Xr("o\u0016i\u001a\u001bm\u001f\u001d&#\u0016$\u0006($(\u0018\u001f\u001e~)\u001d\u001f*$$");
                    int i87 = 0;
                    while (xr31.zm()) {
                        int iHm31 = xr31.hm();
                        AbstractC0283bU abstractC0283bUUU31 = AbstractC0283bU.UU(iHm31);
                        int i88 = (sUU20 & sUU20) + (sUU20 | sUU20);
                        iArr31[i87] = abstractC0283bUUU31.kj(abstractC0283bUUU31.bj(iHm31) - ((i88 & i87) + (i88 | i87)));
                        int i89 = 1;
                        while (i89 != 0) {
                            int i90 = i87 ^ i89;
                            i89 = (i87 & i89) << 1;
                            i87 = i90;
                        }
                    }
                    z = extras.getBoolean(new String(iArr31, 0, i87), true);
                }
                if (z) {
                    Context applicationContext = InAppBrowser.this.f221cordova.getActivity().getApplicationContext();
                    short sUU21 = (short) (Bf.UU() ^ (-18059));
                    int iUU47 = Bf.UU();
                    settings.setDatabasePath(applicationContext.getDir(XW.jU("c(\u00130W6:\u001a)Bm, \u0017", sUU21, (short) (((~(-11494)) & iUU47) | ((~iUU47) & (-11494)))), 0).getPath());
                    settings.setDatabaseEnabled(true);
                }
                settings.setDomStorageEnabled(true);
                boolean z2 = InAppBrowser.this.clearAllCache;
                int iUU48 = GZ.UU();
                short s53 = (short) ((iUU48 | 11292) & ((~iUU48) | (~11292)));
                int[] iArr32 = new int["/S%SR#RNe`Q]".length()];
                Xr xr32 = new Xr("/S%SR#RNe`Q]");
                int i91 = 0;
                while (xr32.zm()) {
                    int iHm32 = xr32.hm();
                    AbstractC0283bU abstractC0283bUUU32 = AbstractC0283bU.UU(iHm32);
                    iArr32[i91] = abstractC0283bUUU32.kj(abstractC0283bUUU32.bj(iHm32) - (((~i91) & s53) | ((~s53) & i91)));
                    i91 = (i91 & 1) + (i91 | 1);
                }
                String str32 = new String(iArr32, 0, i91);
                if (z2) {
                    LOG.i(str32, LK.qU("/`e\ncZ\u0012:Q\u0018&S\u0019", (short) (Xe.UU() ^ (-7336)), (short) (Xe.UU() ^ (-8672))));
                    CookieManager.getInstance().removeAllCookie();
                } else if (InAppBrowser.this.clearSessionCache) {
                    int iUU49 = Bf.UU();
                    short s54 = (short) ((iUU49 | (-19144)) & ((~iUU49) | (~(-19144))));
                    int iUU50 = Bf.UU();
                    short s55 = (short) (((~(-9176)) & iUU50) | ((~iUU50) & (-9176)));
                    int[] iArr33 = new int["1;52D&9HI@GG\u001d<?EC".length()];
                    Xr xr33 = new Xr("1;52D&9HI@GG\u001d<?EC");
                    int i92 = 0;
                    while (xr33.zm()) {
                        int iHm33 = xr33.hm();
                        AbstractC0283bU abstractC0283bUUU33 = AbstractC0283bU.UU(iHm33);
                        int iBj24 = abstractC0283bUUU33.bj(iHm33);
                        short s56 = s54;
                        int i93 = i92;
                        while (i93 != 0) {
                            int i94 = s56 ^ i93;
                            i93 = (s56 & i93) << 1;
                            s56 = i94 == true ? 1 : 0;
                        }
                        iArr33[i92] = abstractC0283bUUU33.kj((iBj24 - s56) - s55);
                        i92++;
                    }
                    LOG.i(str32, new String(iArr33, 0, i92));
                    CookieManager.getInstance().removeSessionCookie();
                }
                if (InAppBrowser.this.clearData) {
                    int iUU51 = Xe.UU();
                    LOG.i(str32, QS.PU("_g_Zj;WiU", (short) ((iUU51 | (-15769)) & ((~iUU51) | (~(-15769))))));
                    InAppBrowser.this.inAppWebView.clearCache(true);
                }
                CookieManager.getInstance().setAcceptThirdPartyCookies(InAppBrowser.this.inAppWebView, true);
                InAppBrowser.this.inAppWebView.loadUrl(str);
                InAppBrowser.this.inAppWebView.getSettings().setLoadWithOverviewMode(true);
                InAppBrowser.this.inAppWebView.getSettings().setUseWideViewPort(InAppBrowser.this.useWideViewPort);
                InAppBrowser.this.inAppWebView.getSettings().setSupportZoom(false);
                InAppBrowser.this.inAppWebView.requestFocus();
                InAppBrowser.this.inAppWebView.requestFocusFromTouch();
                InAppBrowser.this.viewSwitcher = new ViewSwitcher(InAppBrowser.this.f221cordova.getActivity());
                InAppBrowser.this.viewSwitcher.setBackground(null);
                InAppBrowser.this.viewSwitcher.setBackground(null);
                ?? linearLayout2 = new LinearLayout(InAppBrowser.this.f221cordova.getActivity());
                linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                Integer num8 = 9;
                linearLayout2.setId(num8.intValue());
                int iUU52 = ZK.UU();
                short s57 = (short) ((iUU52 | 9504) & ((~iUU52) | (~9504)));
                int[] iArr34 = new int["PD\u0005vA\u0004\u0011".length()];
                Xr xr34 = new Xr("PD\u0005vA\u0004\u0011");
                int i95 = 0;
                while (xr34.zm()) {
                    int iHm34 = xr34.hm();
                    AbstractC0283bU abstractC0283bUUU34 = AbstractC0283bU.UU(iHm34);
                    int iBj25 = abstractC0283bUUU34.bj(iHm34);
                    short s58 = C0495yd.UU[i95 % C0495yd.UU.length];
                    short s59 = s57;
                    int i96 = s57;
                    while (i96 != 0) {
                        int i97 = s59 ^ i96;
                        i96 = (s59 & i96) << 1;
                        s59 = i97 == true ? 1 : 0;
                    }
                    int i98 = (s59 & i95) + (s59 | i95);
                    int i99 = (s58 | i98) & ((~s58) | (~i98));
                    iArr34[i95] = abstractC0283bUUU34.kj((i99 & iBj25) + (i99 | iBj25));
                    i95++;
                }
                linearLayout2.setBackgroundColor(Color.parseColor(new String(iArr34, 0, i95)));
                linearLayout2.setOrientation(1);
                ?? relativeLayout2 = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams7.addRule(14);
                ImageView imageView = new ImageView(InAppBrowser.this.f221cordova.getActivity());
                Resources resources3 = InAppBrowser.this.f221cordova.getActivity().getResources();
                String packageName5 = InAppBrowser.this.f221cordova.getActivity().getPackageName();
                int iUU53 = Xe.UU();
                String strPU2 = LX.pU("4yJ ^)L{M", (short) ((iUU53 | (-5464)) & ((~iUU53) | (~(-5464)))), (short) (Xe.UU() ^ (-1093)));
                int iUU54 = KK.UU();
                imageView.setImageResource(resources3.getIdentifier(strPU2, C0470xS.UU("O^NePR]W", (short) (((~(-18902)) & iUU54) | ((~iUU54) & (-18902)))), packageName5));
                imageView.setLayoutParams(layoutParams7);
                imageView.setBackground(null);
                imageView.setPadding(0, dpToPixels(80), 0, 0);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                relativeLayout2.addView(imageView);
                linearLayout2.addView(relativeLayout2);
                ?? relativeLayout3 = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams8.addRule(14);
                relativeLayout3.setLayoutParams(layoutParams8);
                ?? textView3 = new TextView(InAppBrowser.this.f221cordova.getActivity());
                textView3.setText(InAppBrowser.getResourceString(InAppBrowser.this.f221cordova.getActivity(), ServiceConnectionC0361kT.XU("346:", (short) (C0478xe.UU() ^ (-12909)), (short) (C0478xe.UU() ^ (-11333)))));
                RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams9.addRule(14);
                textView3.setLayoutParams(layoutParams9);
                textView3.setTypeface(null, 1);
                textView3.setTextSize(1, 20.0f);
                int iUU55 = GZ.UU();
                short s60 = (short) ((iUU55 | 16552) & ((~iUU55) | (~16552)));
                int iUU56 = GZ.UU();
                textView3.setTextColor(Color.parseColor(TL.JU("*n:\u0007X\u001cr", s60, (short) (((~28111) & iUU56) | ((~iUU56) & 28111)))));
                textView3.setPadding(24, dpToPixels(16), 24, 0);
                textView3.setTextAlignment(4);
                relativeLayout3.addView(textView3);
                linearLayout2.addView(relativeLayout3);
                ?? relativeLayout4 = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams10.addRule(14);
                relativeLayout4.setLayoutParams(layoutParams10);
                ?? textView4 = new TextView(InAppBrowser.this.f221cordova.getActivity());
                RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams11.addRule(14);
                textView4.setLayoutParams(layoutParams11);
                textView4.setSingleLine(false);
                textView4.setTextSize(1, 17.0f);
                int iUU57 = C0333iU.UU();
                textView4.setTextColor(Color.parseColor(C0520zr.VU("D\u001epUK\u0016H", (short) (((~3520) & iUU57) | ((~iUU57) & 3520)))));
                textView4.setTextAlignment(4);
                textView4.setPadding(24, dpToPixels(16), 24, 0);
                textView4.setText(InAppBrowser.getResourceString(InAppBrowser.this.f221cordova.getActivity(), ServiceConnectionC0361kT.gU("G?;==D:\u0010<;79", (short) (ZK.UU() ^ 17140))));
                InAppBrowser.this.errorDescLabel = textView4;
                relativeLayout4.addView(textView4);
                linearLayout2.addView(relativeLayout4);
                InAppBrowser.this.viewSwitcher.addView(InAppBrowser.this.inAppWebView);
                InAppBrowser.this.viewSwitcher.addView(linearLayout2);
                RelativeLayout relativeLayout5 = new RelativeLayout(InAppBrowser.this.f221cordova.getActivity());
                InAppBrowser.this.viewSwitcher.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                relativeLayout5.addView(InAppBrowser.this.viewSwitcher);
                linearLayout.addView(relativeLayout5);
                WindowManager.LayoutParams layoutParams12 = new WindowManager.LayoutParams();
                layoutParams12.copyFrom(InAppBrowser.this.dialog.getWindow().getAttributes());
                layoutParams12.width = -1;
                layoutParams12.height = -1;
                if (InAppBrowser.this.dialog != null) {
                    InAppBrowser.this.dialog.setContentView(linearLayout);
                    InAppBrowser.this.dialog.show();
                    InAppBrowser.this.dialog.getWindow().setAttributes(layoutParams12);
                }
                if (!InAppBrowser.this.openWindowHidden || InAppBrowser.this.dialog == null) {
                    return;
                }
                InAppBrowser.this.dialog.hide();
            }
        });
        return "";
    }
}
