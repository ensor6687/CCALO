package org.apache.cordova.splashscreen;

import android.R;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.Display;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaWebView;
import org.json.JSONArray;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.Lq;
import qe.QS;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class SplashScreen extends CordovaPlugin {
    private static final int DEFAULT_SPLASHSCREEN_DURATION = 3000;
    private static final boolean HAS_BUILT_IN_SPLASH_SCREEN;
    private static final String LOG_TAG;
    private static boolean firstShow = false;
    private static boolean lastHideAfterDelay = false;
    private static ProgressDialog spinnerDialog = null;
    private static Dialog splashDialog = null;
    private int orientation;
    private ImageView splashImageView;

    /* renamed from: org.apache.cordova.splashscreen.SplashScreen$5, reason: invalid class name */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SplashScreen.this.spinnerStop();
            SplashScreen.spinnerDialog = new ProgressDialog(SplashScreen.this.webView.getContext());
            SplashScreen.spinnerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: org.apache.cordova.splashscreen.SplashScreen.5.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    SplashScreen.spinnerDialog = null;
                }
            });
            SplashScreen.spinnerDialog.setCancelable(false);
            SplashScreen.spinnerDialog.setIndeterminate(true);
            RelativeLayout relativeLayout = new RelativeLayout(SplashScreen.this.f221cordova.getActivity());
            relativeLayout.setGravity(17);
            relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            ProgressBar progressBar = new ProgressBar(SplashScreen.this.webView.getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            progressBar.setLayoutParams(layoutParams);
            relativeLayout.addView(progressBar);
            SplashScreen.spinnerDialog.getWindow().clearFlags(2);
            SplashScreen.spinnerDialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            SplashScreen.spinnerDialog.show();
            SplashScreen.spinnerDialog.setContentView(relativeLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* renamed from: -$$Nest$misMaintainAspectRatio, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m2147$$Nest$misMaintainAspectRatio(SplashScreen splashScreen) {
        CordovaPreferences cordovaPreferences = splashScreen.preferences;
        short sUU = (short) (C0333iU.UU() ^ 1264);
        int iUU = C0333iU.UU();
        short s = (short) (((~21914) & iUU) | ((~iUU) & 21914));
        int[] iArr = new int["M^R$#$u9PF\u0011\u001f:BSc\rr\u00013\u001c6s\u0017\u001a".length()];
        Xr xr = new Xr("M^R$#$u9PF\u0011\u001f:BSc\rr\u00013\u001c6s\u0017\u001a");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            short s4 = sUU;
            int i = sUU;
            while (i != 0) {
                int i2 = s4 ^ i;
                i = (s4 & i) << 1;
                s4 = i2 == true ? 1 : 0;
            }
            iArr[s2] = abstractC0283bUUU.kj((s3 ^ (s4 + (s2 * s))) + iBj);
            s2 = (s2 & 1) + (s2 | 1);
        }
        return cordovaPreferences.getBoolean(new String(iArr, 0, s2), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    static {
        int iUU = C0478xe.UU();
        short s = (short) (((~(-12262)) & iUU) | ((~iUU) & (-12262)));
        int[] iArr = new int["\u001f;:.;/\u001d,6(+3".length()];
        Xr xr = new Xr("\u001f;:.;/\u001d,6(+3");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s | s2) & ((~s) | (~s2))));
            s2 = (s2 & 1) + (s2 | 1);
        }
        LOG_TAG = new String(iArr, 0, s2);
        int iUU2 = GZ.UU();
        String strQU = LK.qU("Ti=V2J", (short) ((iUU2 | 23112) & ((~iUU2) | (~23112))), (short) (GZ.UU() ^ 6522));
        int iUU3 = GZ.UU();
        short s3 = (short) (((~1436) & iUU3) | ((~iUU3) & 1436));
        int iUU4 = GZ.UU();
        HAS_BUILT_IN_SPLASH_SCREEN = Integer.valueOf(strQU.split(C0368kv.BU("2\u0005", s3, (short) (((~26102) & iUU4) | ((~iUU4) & 26102))))[0]).intValue() < 4;
        firstShow = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    public int getFadeDuration() {
        int integer;
        if (this.preferences.getBoolean(QS.PU("c}\u007f\u007fl\t\u0004w\t|fu\u0004ut|", (short) (Bf.UU() ^ (-19528))), true)) {
            CordovaPreferences cordovaPreferences = this.preferences;
            int iUU = C0333iU.UU();
            short s = (short) (((~7551) & iUU) | ((~iUU) & 7551));
            int[] iArr = new int["t?f\rmP.tZPS\bF-[\f\u0007@f;\u00124^c".length()];
            Xr xr = new Xr("t?f\rmP.tZPS\bF-[\f\u0007@f;\u00124^c");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                short s4 = s;
                int i = s;
                while (i != 0) {
                    int i2 = s4 ^ i;
                    i = (s4 & i) << 1;
                    s4 = i2 == true ? 1 : 0;
                }
                int i3 = s3 ^ (s4 + s2);
                iArr[s2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                s2 = (s2 & 1) + (s2 | 1);
            }
            integer = cordovaPreferences.getInteger(new String(iArr, 0, s2), 3000);
        } else {
            integer = 0;
        }
        return integer < 30 ? integer * 1000 : integer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    private View getView() {
        try {
            Class<?> cls = this.webView.getClass();
            int iUU = qd.UU();
            short s = (short) (((~(-1739)) & iUU) | ((~iUU) & (-1739)));
            short sUU = (short) (qd.UU() ^ (-10299));
            int[] iArr = new int["}\u0017?LnN\u0018".length()];
            Xr xr = new Xr("}\u0017?LnN\u0018");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                int i = (s2 * sUU) + s;
                iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i) & s3) | ((~s3) & i)));
                s2 = (s2 & 1) + (s2 | 1);
            }
            return (View) cls.getMethod(new String(iArr, 0, s2), new Class[0]).invoke(this.webView, new Object[0]);
        } catch (Exception unused) {
            return (View) this.webView;
        }
    }

    private boolean isMaintainAspectRatio() {
        return this.preferences.getBoolean(C0470xS.UU("B`]Sf\\BW`fm[dj>qoedvUeyov", (short) (ZK.UU() ^ 14210)), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSplashScreen(final boolean z) {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.splashscreen.SplashScreen.3
            @Override // java.lang.Runnable
            public void run() {
                if (SplashScreen.splashDialog == null || !SplashScreen.splashDialog.isShowing()) {
                    return;
                }
                int fadeDuration = SplashScreen.this.getFadeDuration();
                if (fadeDuration <= 0 || z) {
                    SplashScreen.this.spinnerStop();
                    SplashScreen.splashDialog.dismiss();
                    SplashScreen.splashDialog = null;
                    SplashScreen.this.splashImageView = null;
                    return;
                }
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setInterpolator(new DecelerateInterpolator());
                alphaAnimation.setDuration(fadeDuration);
                SplashScreen.this.splashImageView.setAnimation(alphaAnimation);
                SplashScreen.this.splashImageView.startAnimation(alphaAnimation);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: org.apache.cordova.splashscreen.SplashScreen.3.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        if (SplashScreen.splashDialog == null || !SplashScreen.splashDialog.isShowing()) {
                            return;
                        }
                        SplashScreen.splashDialog.dismiss();
                        SplashScreen.splashDialog = null;
                        SplashScreen.this.splashImageView = null;
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        SplashScreen.this.spinnerStop();
                    }
                });
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    private void showSplashScreen(final boolean z) {
        CordovaPreferences cordovaPreferences = this.preferences;
        short sUU = (short) (Xe.UU() ^ (-31921));
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-17765)) & ((~iUU) | (~(-17765))));
        int[] iArr = new int["8VSI\\R>O_ST^5W_Un".length()];
        Xr xr = new Xr("8VSI\\R>O_ST^5W_Un");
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
            iArr[i] = abstractC0283bUUU.kj((iBj - s2) + s);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        int integer = cordovaPreferences.getInteger(new String(iArr, 0, i), 3000);
        CordovaPreferences cordovaPreferences2 = this.preferences;
        int iUU2 = KK.UU();
        short s3 = (short) (((~(-3372)) & iUU2) | ((~iUU2) & (-3372)));
        short sUU2 = (short) (KK.UU() ^ (-11806));
        int[] iArr2 = new int["tsR'\u001c0myLAN1\u001es~t".length()];
        Xr xr2 = new Xr("tsR'\u001c0myLAN1\u001es~t");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s4] = abstractC0283bUUU2.kj(((s4 * sUU2) ^ s3) + abstractC0283bUUU2.bj(iHm2));
            s4 = (s4 & 1) + (s4 | 1);
        }
        final int integer2 = cordovaPreferences2.getInteger(new String(iArr2, 0, s4), 0);
        final int iMax = Math.max(0, integer - getFadeDuration());
        lastHideAfterDelay = z;
        Dialog dialog = splashDialog;
        if ((dialog == null || !dialog.isShowing()) && integer2 != 0) {
            if (integer > 0 || !z) {
                this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.splashscreen.SplashScreen.4
                    @Override // java.lang.Runnable
                    public void run() {
                        Display defaultDisplay = SplashScreen.this.f221cordova.getActivity().getWindowManager().getDefaultDisplay();
                        Context context = SplashScreen.this.webView.getContext();
                        SplashScreen.this.splashImageView = new ImageView(context);
                        SplashScreen.this.splashImageView.setImageResource(integer2);
                        SplashScreen.this.splashImageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                        SplashScreen.this.splashImageView.setMinimumHeight(defaultDisplay.getHeight());
                        SplashScreen.this.splashImageView.setMinimumWidth(defaultDisplay.getWidth());
                        ImageView imageView = SplashScreen.this.splashImageView;
                        CordovaPreferences cordovaPreferences3 = SplashScreen.this.preferences;
                        short sUU3 = (short) (Bf.UU() ^ (-10314));
                        int[] iArr3 = new int["vty\u0001\u007f\n\n\u000fzoQ||~\u0005".length()];
                        Xr xr3 = new Xr("vty\u0001\u007f\n\n\u000fzoQ||~\u0005");
                        short s5 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            iArr3[s5] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU3 | s5) & ((~sUU3) | (~s5))));
                            int i6 = 1;
                            while (i6 != 0) {
                                int i7 = s5 ^ i6;
                                i6 = (s5 & i6) << 1;
                                s5 = i7 == true ? 1 : 0;
                            }
                        }
                        imageView.setBackgroundColor(cordovaPreferences3.getInteger(new String(iArr3, 0, s5), ViewCompat.MEASURED_STATE_MASK));
                        CordovaPreferences cordovaPreferences4 = SplashScreen.this.preferences;
                        int iUU3 = C0333iU.UU();
                        short s6 = (short) (((~26061) & iUU3) | ((~iUU3) & 26061));
                        int iUU4 = C0333iU.UU();
                        if (cordovaPreferences4.getBoolean(LK.qU("\u001a\u0012,vfAEo\u0016@cfJ5e-Hc\u0001o#\u0010I[t", s6, (short) ((iUU4 | 17182) & ((~iUU4) | (~17182)))), false)) {
                            SplashScreen.this.splashImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        } else {
                            SplashScreen.this.splashImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        }
                        SplashScreen.splashDialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
                        if ((SplashScreen.this.f221cordova.getActivity().getWindow().getAttributes().flags & 1024) == 1024) {
                            SplashScreen.splashDialog.getWindow().setFlags(1024, 1024);
                        }
                        SplashScreen.splashDialog.setContentView(SplashScreen.this.splashImageView);
                        SplashScreen.splashDialog.setCancelable(false);
                        SplashScreen.splashDialog.show();
                        CordovaPreferences cordovaPreferences5 = SplashScreen.this.preferences;
                        int iUU5 = ZK.UU();
                        if (cordovaPreferences5.getBoolean(C0368kv.BU("5KS\\9WTJ]S?P`TU_Ec]cd\\j", (short) ((iUU5 | 10811) & ((~iUU5) | (~10811))), (short) (ZK.UU() ^ 23408)), true)) {
                            SplashScreen splashScreen = SplashScreen.this;
                            splashScreen.f221cordova.getActivity().runOnUiThread(splashScreen.new AnonymousClass5());
                        }
                        if (z) {
                            new Handler().postDelayed(new Runnable() { // from class: org.apache.cordova.splashscreen.SplashScreen.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (SplashScreen.lastHideAfterDelay) {
                                        SplashScreen.this.removeSplashScreen(false);
                                    }
                                }
                            }, iMax);
                        }
                    }
                });
            }
        }
    }

    private void spinnerStart() {
        this.f221cordova.getActivity().runOnUiThread(new AnonymousClass5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void spinnerStop() {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.splashscreen.SplashScreen.6
            @Override // java.lang.Runnable
            public void run() {
                if (SplashScreen.spinnerDialog == null || !SplashScreen.spinnerDialog.isShowing()) {
                    return;
                }
                SplashScreen.spinnerDialog.dismiss();
                SplashScreen.spinnerDialog = null;
            }
        });
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        int iUU = C0478xe.UU();
        if (str.equals(C0520zr.VU("yH!~", (short) (((~(-27031)) & iUU) | ((~iUU) & (-27031)))))) {
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.splashscreen.SplashScreen.1
                @Override // java.lang.Runnable
                public void run() {
                    CordovaWebView cordovaWebView = SplashScreen.this.webView;
                    short sUU = (short) (Bf.UU() ^ (-16735));
                    int[] iArr = new int["\u001d\u001b\u0018\u000e!\u0017#\u0014$\u0018\u0019#".length()];
                    Xr xr = new Xr("\u001d\u001b\u0018\u000e!\u0017#\u0014$\u0018\u0019#");
                    int i = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i2 = (sUU & sUU) + (sUU | sUU);
                        int i3 = (i2 & sUU) + (i2 | sUU);
                        int i4 = i;
                        while (i4 != 0) {
                            int i5 = i3 ^ i4;
                            i4 = (i3 & i4) << 1;
                            i3 = i5;
                        }
                        iArr[i] = abstractC0283bUUU.kj(iBj - i3);
                        i = (i & 1) + (i | 1);
                    }
                    String str2 = new String(iArr, 0, i);
                    int iUU2 = Bf.UU();
                    short s = (short) (((~(-19176)) & iUU2) | ((~iUU2) & (-19176)));
                    int iUU3 = Bf.UU();
                    short s2 = (short) (((~(-17888)) & iUU3) | ((~iUU3) & (-17888)));
                    int[] iArr2 = new int["}}ww".length()];
                    Xr xr2 = new Xr("}}ww");
                    int i6 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s3 = s;
                        int i7 = i6;
                        while (i7 != 0) {
                            int i8 = s3 ^ i7;
                            i7 = (s3 & i7) << 1;
                            s3 = i8 == true ? 1 : 0;
                        }
                        int i9 = (s3 & iBj2) + (s3 | iBj2);
                        iArr2[i6] = abstractC0283bUUU2.kj((i9 & s2) + (i9 | s2));
                        int i10 = 1;
                        while (i10 != 0) {
                            int i11 = i6 ^ i10;
                            i10 = (i6 & i10) << 1;
                            i6 = i11;
                        }
                    }
                    cordovaWebView.postMessage(str2, new String(iArr2, 0, i6));
                }
            });
        } else {
            short sUU = (short) (Xe.UU() ^ (-18111));
            int[] iArr = new int[", &-".length()];
            Xr xr = new Xr(", &-");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s] = abstractC0283bUUU.kj(sUU + s + abstractC0283bUUU.bj(iHm));
                int i = 1;
                while (i != 0) {
                    int i2 = s ^ i;
                    i = (s & i) << 1;
                    s = i2 == true ? 1 : 0;
                }
            }
            if (!str.equals(new String(iArr, 0, s))) {
                return false;
            }
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.splashscreen.SplashScreen.2
                @Override // java.lang.Runnable
                public void run() {
                    CordovaWebView cordovaWebView = SplashScreen.this.webView;
                    int iUU2 = C0478xe.UU();
                    String strBU = C0470xS.bU("\u0015\u0013\u0010\u0006\u0019\u000f\u001b\f\u001c\u0010\u0011\u001b", (short) ((iUU2 | (-10584)) & ((~iUU2) | (~(-10584)))));
                    int iUU3 = C0333iU.UU();
                    short s2 = (short) (((~28760) & iUU3) | ((~iUU3) & 28760));
                    int iUU4 = C0333iU.UU();
                    cordovaWebView.postMessage(strBU, XW.jU("jF61", s2, (short) (((~3738) & iUU4) | ((~iUU4) & 3738))));
                }
            });
        }
        callbackContext.success();
        return true;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onConfigurationChanged(Configuration configuration) {
        int integer;
        if (configuration.orientation != this.orientation) {
            this.orientation = configuration.orientation;
            if (this.splashImageView == null || (integer = this.preferences.getInteger(C0317gZ.KU(" <7+<0\u000b8&;$$-%\b\"", (short) (C0333iU.UU() ^ 6423)), 0)) == 0) {
                return;
            }
            this.splashImageView.setImageDrawable(this.f221cordova.getActivity().getResources().getDrawable(integer));
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        if (HAS_BUILT_IN_SPLASH_SCREEN) {
            return;
        }
        removeSplashScreen(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public Object onMessage(String str, Object obj) {
        if (HAS_BUILT_IN_SPLASH_SCREEN) {
            return null;
        }
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-14595)) & ((~iUU) | (~(-14595))));
        int[] iArr = new int["}yth\u0002u\u007fn\u0005vu}".length()];
        Xr xr = new Xr("}yth\u0002u\u007fn\u0005vu}");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((((~i) & s) | ((~s) & i)) + abstractC0283bUUU.bj(iHm));
            i++;
        }
        if (new String(iArr, 0, i).equals(str)) {
            int iUU2 = Bf.UU();
            if (C0290cX.uU("SSMM", (short) ((iUU2 | (-23105)) & ((~iUU2) | (~(-23105)))), (short) (Bf.UU() ^ (-26737))).equals(obj.toString())) {
                removeSplashScreen(false);
            } else {
                showSplashScreen(false);
            }
        } else {
            int iUU3 = GZ.UU();
            if (C0470xS.kU("omgmnft", (short) ((iUU3 | 14731) & ((~iUU3) | (~14731)))).equals(str)) {
                int iUU4 = ZK.UU();
                short s2 = (short) ((iUU4 | 10243) & ((~iUU4) | (~10243)));
                int iUU5 = ZK.UU();
                short s3 = (short) (((~32051) & iUU5) | ((~iUU5) & 32051));
                int[] iArr2 = new int["wwqq".length()];
                Xr xr2 = new Xr("wwqq");
                short s4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    int i2 = (s2 & s4) + (s2 | s4);
                    while (iBj != 0) {
                        int i3 = i2 ^ iBj;
                        iBj = (i2 & iBj) << 1;
                        i2 = i3;
                    }
                    iArr2[s4] = abstractC0283bUUU2.kj((i2 & s3) + (i2 | s3));
                    s4 = (s4 & 1) + (s4 | 1);
                }
                if (new String(iArr2, 0, s4).equals(obj.toString())) {
                    getView().setVisibility(0);
                }
            } else {
                int iUU6 = C0478xe.UU();
                if (C0470xS.bU("@@%98;@N>> NOMQ", (short) ((iUU6 | (-14557)) & ((~iUU6) | (~(-14557))))).equals(str)) {
                    spinnerStop();
                }
            }
        }
        return null;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onPause(boolean z) {
        if (HAS_BUILT_IN_SPLASH_SCREEN) {
            return;
        }
        removeSplashScreen(true);
    }

    @Override // org.apache.cordova.CordovaPlugin
    protected void pluginInitialize() {
        if (HAS_BUILT_IN_SPLASH_SCREEN) {
            return;
        }
        getView().setVisibility(4);
        CordovaPreferences cordovaPreferences = this.preferences;
        int iUU = Bf.UU();
        String strJU = XW.jU("\u0007qqz\u0015>\u0006*R\u0010\u0014)rpt=", (short) ((iUU | (-26287)) & ((~iUU) | (~(-26287)))), (short) (Bf.UU() ^ (-16753)));
        if (cordovaPreferences.getInteger(strJU, 0) == 0) {
            CordovaPreferences cordovaPreferences2 = this.preferences;
            int iUU2 = ZK.UU();
            String strVU = uq.vU("\u00151, 1%\u000f\u001e,\u001e\u001d%", (short) (((~22642) & iUU2) | ((~iUU2) & 22642)));
            int iUU3 = KK.UU();
            short s = (short) ((iUU3 | (-12387)) & ((~iUU3) | (~(-12387))));
            int iUU4 = KK.UU();
            short s2 = (short) (((~(-32669)) & iUU4) | ((~iUU4) & (-32669)));
            int[] iArr = new int["F\u0003*Q\u000eC".length()];
            Xr xr = new Xr("F\u0003*Q\u000eC");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = i * s2;
                iArr[i] = abstractC0283bUUU.kj(iBj - ((i2 | s) & ((~i2) | (~s))));
                i++;
            }
            String string = cordovaPreferences2.getString(strVU, new String(iArr, 0, i));
            if (string != null) {
                Resources resources = this.f221cordova.getActivity().getResources();
                String name = this.f221cordova.getActivity().getClass().getPackage().getName();
                int iUU5 = Bf.UU();
                short s3 = (short) (((~(-9747)) & iUU5) | ((~iUU5) & (-9747)));
                int iUU6 = Bf.UU();
                String strBU = C0368kv.BU("4C3J57B<", s3, (short) (((~(-20877)) & iUU6) | ((~iUU6) & (-20877))));
                int identifier = resources.getIdentifier(string, strBU, name);
                if (identifier == 0) {
                    identifier = this.f221cordova.getActivity().getResources().getIdentifier(string, strBU, this.f221cordova.getActivity().getPackageName());
                }
                this.preferences.set(strJU, "" + identifier);
            }
        }
        this.orientation = this.f221cordova.getActivity().getResources().getConfiguration().orientation;
        if (firstShow) {
            CordovaPreferences cordovaPreferences3 = this.preferences;
            int iUU7 = Bf.UU();
            short s4 = (short) (((~(-16373)) & iUU7) | ((~iUU7) & (-16373)));
            int[] iArr2 = new int["S\u0007\u0005~Vvpp]ythymWftfem".length()];
            Xr xr2 = new Xr("S\u0007\u0005~Vvpp]ythymWftfem");
            int i3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i4 = s4 + s4;
                int i5 = (i4 & s4) + (i4 | s4);
                iArr2[i3] = abstractC0283bUUU2.kj((i5 & i3) + (i5 | i3) + iBj2);
                i3++;
            }
            showSplashScreen(cordovaPreferences3.getBoolean(new String(iArr2, 0, i3), true));
        }
        if (this.preferences.getBoolean(Lq.xU("YG\u0005a3M\\![W\u0005J\u0018\u0017c,zu>U.\u000e,", (short) (C0478xe.UU() ^ (-500))), true)) {
            firstShow = false;
        }
    }
}
