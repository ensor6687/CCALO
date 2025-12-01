package org.apache.cordova.engine;

import android.R;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import java.util.Arrays;
import org.apache.cordova.CordovaDialogsHelper;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass1;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass2;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass3;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass4;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass5;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass6;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass7;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass8;
import org.apache.cordova.CordovaDialogsHelper.AnonymousClass9;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginManager;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0333iU;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.ServiceConnectionC0361kT;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class SystemWebChromeClient extends WebChromeClient {
    private static final int FILECHOOSER_RESULTCODE = 5173;
    private static final String LOG_TAG;
    private long MAX_QUOTA = 104857600;
    private Context appContext;
    public CordovaDialogsHelper dialogsHelper;
    private View mCustomView;
    private WebChromeClient.CustomViewCallback mCustomViewCallback;
    private View mVideoProgressView;
    protected final SystemWebViewEngine parentEngine;

    static {
        int i = (523725944 | 523717618) & ((~523725944) | (~523717618));
        int i2 = 768257008 ^ 1772466944;
        int i3 = ((~1148149391) & i2) | ((~i2) & 1148149391);
        int iUU = ZK.UU();
        LOG_TAG = XW.jU("FahVdfKmB$3./@[MM)\rf\u0019", (short) ((iUU | i) & ((~iUU) | (~i))), (short) (ZK.UU() ^ i3));
    }

    public SystemWebChromeClient(SystemWebViewEngine systemWebViewEngine) {
        this.parentEngine = systemWebViewEngine;
        this.appContext = systemWebViewEngine.webView.getContext();
        this.dialogsHelper = new CordovaDialogsHelper(this.appContext);
    }

    public void destroyLastDialog() {
        AlertDialog alertDialog = this.dialogsHelper.lastHandledDialog;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        if (this.mVideoProgressView == null) {
            LinearLayout linearLayout = new LinearLayout(this.parentEngine.getView().getContext());
            linearLayout.setOrientation(1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            linearLayout.setLayoutParams(layoutParams);
            ProgressBar progressBar = new ProgressBar(this.parentEngine.getView().getContext());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 17;
            progressBar.setLayoutParams(layoutParams2);
            linearLayout.addView(progressBar);
            this.mVideoProgressView = linearLayout;
        }
        return this.mVideoProgressView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    @Override // android.webkit.WebChromeClient
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        Object[] objArr = {Long.valueOf(j2), Long.valueOf(j), Long.valueOf(j3)};
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-116)) & ((~iUU) | (~(-116))));
        int[] iArr = new int["l\u0012\u000f\u000fz\u0002n{sS{\u0005|ytQ\u0016\u0012\u0011\u0019\u001a".length()];
        Xr xr = new Xr("l\u0012\u000f\u000fz\u0002n{sS{\u0005|ytQ\u0016\u0012\u0011\u0019\u001a");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s | s2) & ((~s) | (~s2))));
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str3 = new String(iArr, 0, s2);
        int iUU2 = Bf.UU();
        LOG.d(str3, LK.qU("7?YIx\u0015\u001bb\u001abX~G~D_u T@R`\u0001\f&>Er=\u000b$\u001e\u0013\fv\u0014rQ>\u001bb\u0017\u001b:QXNI)9\u001c99\u0018\n^HWm1)\u0007\u0006f\u0018]L\u0003;\u0005'Td3Vyc\u0003\t", (short) (((~(-4463)) & iUU2) | ((~iUU2) & (-4463))), (short) (Bf.UU() ^ (-31902))), objArr);
        quotaUpdater.updateQuota(this.MAX_QUOTA);
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        callback.invoke(str, true, false);
        PluginManager pluginManager = this.parentEngine.pluginManager;
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 21235) & ((~iUU) | (~21235)));
        int iUU2 = C0333iU.UU();
        short s2 = (short) ((iUU2 | 24325) & ((~iUU2) | (~24325)));
        int[] iArr = new int["n\u000e\u0019\u0017\u001b\u0010\u000f#\u0019  ".length()];
        Xr xr = new Xr("n\u000e\u0019\u0017\u001b\u0010\u000f#\u0019  ");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & i) + (s | i))) - s2);
            i++;
        }
        CordovaPlugin plugin = pluginManager.getPlugin(new String(iArr, 0, i));
        if (plugin == null || plugin.hasPermisssion()) {
            return;
        }
        plugin.requestPermissions(0);
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        this.parentEngine.getCordovaWebView().hideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        CordovaDialogsHelper cordovaDialogsHelper = this.dialogsHelper;
        CordovaDialogsHelper.Result result = new CordovaDialogsHelper.Result() { // from class: org.apache.cordova.engine.SystemWebChromeClient.1
            @Override // org.apache.cordova.CordovaDialogsHelper.Result
            public void gotResult(boolean z, String str3) {
                if (z) {
                    jsResult.confirm();
                } else {
                    jsResult.cancel();
                }
            }
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(cordovaDialogsHelper.context);
        builder.setMessage(str2);
        short sUU = (short) (Bf.UU() ^ (-31898));
        int[] iArr = new int["(RJVW".length()];
        Xr xr = new Xr("(RJVW");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = sUU + sUU + sUU;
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
        builder.setTitle(new String(iArr, 0, i));
        builder.setCancelable(true);
        builder.setPositiveButton(R.string.ok, cordovaDialogsHelper.new AnonymousClass1(result));
        builder.setOnCancelListener(cordovaDialogsHelper.new AnonymousClass2(result));
        builder.setOnKeyListener(cordovaDialogsHelper.new AnonymousClass3(result));
        cordovaDialogsHelper.lastHandledDialog = builder.show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        CordovaDialogsHelper cordovaDialogsHelper = this.dialogsHelper;
        CordovaDialogsHelper.Result result = new CordovaDialogsHelper.Result() { // from class: org.apache.cordova.engine.SystemWebChromeClient.2
            @Override // org.apache.cordova.CordovaDialogsHelper.Result
            public void gotResult(boolean z, String str3) {
                if (z) {
                    jsResult.confirm();
                } else {
                    jsResult.cancel();
                }
            }
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(cordovaDialogsHelper.context);
        builder.setMessage(str2);
        short sUU = (short) (KK.UU() ^ (-2548));
        int[] iArr = new int["'{hE?\u00158".length()];
        Xr xr = new Xr("'{hE?\u00158");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (sUU & sUU) + (sUU | sUU);
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            int i5 = ((~i2) & s) | ((~s) & i2);
            iArr[i] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i ^ i6;
                i6 = (i & i6) << 1;
                i = i7;
            }
        }
        builder.setTitle(new String(iArr, 0, i));
        builder.setCancelable(true);
        builder.setPositiveButton(R.string.ok, cordovaDialogsHelper.new AnonymousClass4(result));
        builder.setNegativeButton(R.string.cancel, cordovaDialogsHelper.new AnonymousClass5(result));
        builder.setOnCancelListener(cordovaDialogsHelper.new AnonymousClass6(result));
        builder.setOnKeyListener(cordovaDialogsHelper.new AnonymousClass7(result));
        cordovaDialogsHelper.lastHandledDialog = builder.show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, final JsPromptResult jsPromptResult) throws NumberFormatException {
        String strPromptOnJsPrompt = this.parentEngine.bridge.promptOnJsPrompt(str, str2, str3);
        if (strPromptOnJsPrompt != null) {
            jsPromptResult.confirm(strPromptOnJsPrompt);
            return true;
        }
        CordovaDialogsHelper cordovaDialogsHelper = this.dialogsHelper;
        CordovaDialogsHelper.Result result = new CordovaDialogsHelper.Result() { // from class: org.apache.cordova.engine.SystemWebChromeClient.3
            @Override // org.apache.cordova.CordovaDialogsHelper.Result
            public void gotResult(boolean z, String str4) {
                if (z) {
                    jsPromptResult.confirm(str4);
                } else {
                    jsPromptResult.cancel();
                }
            }
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(cordovaDialogsHelper.context);
        builder.setMessage(str2);
        EditText editText = new EditText(cordovaDialogsHelper.context);
        if (str3 != null) {
            editText.setText(str3);
        }
        builder.setView(editText);
        builder.setCancelable(false);
        builder.setPositiveButton(R.string.ok, cordovaDialogsHelper.new AnonymousClass8(editText, result));
        builder.setNegativeButton(R.string.cancel, cordovaDialogsHelper.new AnonymousClass9(result));
        cordovaDialogsHelper.lastHandledDialog = builder.show();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        short sUU = (short) (C0478xe.UU() ^ (-8823));
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-17473)) & ((~iUU) | (~(-17473))));
        int[] iArr = new int["5:\u0014@,\u001bl\u000b\u001f\u000b\u0019V;\byRO-F\u0005\u000b".length()];
        Xr xr = new Xr("5:\u0014@,\u001bl\u000b\u001f\u000b\u0019V;\byRO-F\u0005\u000b");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i = s2 * s;
            int i2 = sUU;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i) & ((~s3) | (~i))));
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str = new String(iArr, 0, s2) + Arrays.toString(permissionRequest.getResources());
        int iUU2 = qd.UU();
        short s4 = (short) (((~(-27790)) & iUU2) | ((~iUU2) & (-27790)));
        int[] iArr2 = new int["|$\u001f!\u0013\u001c\u0007\u0016\u0014u\u001c'%$\u001d{&$!+2".length()];
        Xr xr2 = new Xr("|$\u001f!\u0013\u001c\u0007\u0016\u0014u\u001c'%$\u001d{&$!+2");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s4 & i4) + (s4 | i4)));
            i4++;
        }
        LOG.d(new String(iArr2, 0, i4), str);
        permissionRequest.grant(permissionRequest.getResources());
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.parentEngine.getCordovaWebView().showCustomView(view, customViewCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, final ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean z = fileChooserParams.getMode() == 1;
        Intent intentCreateIntent = fileChooserParams.createIntent();
        int iUU = GZ.UU();
        short s = (short) ((iUU | 29040) & ((~iUU) | (~29040)));
        int iUU2 = GZ.UU();
        intentCreateIntent.putExtra(ServiceConnectionC0361kT.XU("\u0002\u0010\u0007\u0016\u0014\u000f\u000bU\u0012\u0018\u001f\u0011\u001b\"\\\u0015)&%\u0015bv\u0003\u0004\b\u0011\u001a\t\u0012\n\u0013\t\u0011\u000e\b", s, (short) ((iUU2 | 13723) & ((~iUU2) | (~13723)))), z);
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        if (acceptTypes.length > 1) {
            short sUU = (short) (ZK.UU() ^ 27278);
            int iUU3 = ZK.UU();
            short s2 = (short) (((~10940) & iUU3) | ((~iUU3) & 10940));
            int[] iArr = new int["\u0001{\u001b".length()];
            Xr xr = new Xr("\u0001{\u001b");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i = (s3 * s2) ^ sUU;
                while (iBj != 0) {
                    int i2 = i ^ iBj;
                    iBj = (i & iBj) << 1;
                    i = i2;
                }
                iArr[s3] = abstractC0283bUUU.kj(i);
                s3 = (s3 & 1) + (s3 | 1);
            }
            intentCreateIntent.setType(new String(iArr, 0, s3));
            int iUU4 = Xe.UU();
            intentCreateIntent.putExtra(C0520zr.VU("G\tjfAfCrg\" 9su)\u007f:V\n\u001f%\u001eF@Eq\u0006Ne\n:", (short) (((~(-420)) & iUU4) | ((~iUU4) & (-420)))), acceptTypes);
        }
        try {
            this.parentEngine.f226cordova.startActivityForResult(new CordovaPlugin() { // from class: org.apache.cordova.engine.SystemWebChromeClient.4
                /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
                @Override // org.apache.cordova.CordovaPlugin
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onActivityResult(int r12, int r13, android.content.Intent r14) {
                    /*
                        Method dump skipped, instructions count: 275
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.engine.SystemWebChromeClient.AnonymousClass4.onActivityResult(int, int, android.content.Intent):void");
                }
            }, intentCreateIntent, FILECHOOSER_RESULTCODE);
        } catch (ActivityNotFoundException e) {
            int iUU5 = Xe.UU();
            short s4 = (short) ((iUU5 | (-29159)) & ((~iUU5) | (~(-29159))));
            int[] iArr2 = new int["\f,[\u001c\u001d-!-\u001f)-R\u0018 %\u001d\u0012L \u001aI\u0011\t\u0015\n\u0011\tB\b\n\f\u0004=\u007f\u0004\n\t\f|\t5}\u0002\u0007v~\u0004<".length()];
            Xr xr2 = new Xr("\f,[\u001c\u001d-!-\u001f)-R\u0018 %\u001d\u0012L \u001aI\u0011\t\u0015\n\u0011\tB\b\n\f\u0004=\u007f\u0004\n\t\f|\t5}\u0002\u0007v~\u0004<");
            short s5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i3 = (s4 & s5) + (s4 | s5);
                iArr2[s5] = abstractC0283bUUU2.kj((i3 & iBj2) + (i3 | iBj2));
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = s5 ^ i4;
                    i4 = (s5 & i4) << 1;
                    s5 = i5 == true ? 1 : 0;
                }
            }
            new String(iArr2, 0, s5);
            int i6 = LOG.LOGLEVEL;
            valueCallback.onReceiveValue(null);
        }
        return true;
    }
}
