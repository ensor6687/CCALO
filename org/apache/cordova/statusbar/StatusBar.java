package org.apache.cordova.statusbar;

import android.R;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.Lq;
import qe.ServiceConnectionC0361kT;
import qe.XW;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class StatusBar extends CordovaPlugin {
    private static final String TAG;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [int] */
    /* renamed from: -$$Nest$msetStatusBarBackgroundColor, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2156$$Nest$msetStatusBarBackgroundColor(StatusBar statusBar, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        short sUU = (short) (C0333iU.UU() ^ 22414);
        short sUU2 = (short) (C0333iU.UU() ^ 19666);
        int[] iArr = new int["w\u001fI>Clf\u001bL".length()];
        Xr xr = new Xr("w\u001fI>Clf\u001bL");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[s % C0495yd.UU.length];
            int i = (s * sUU2) + sUU;
            iArr[s] = abstractC0283bUUU.kj(iBj - (((~i) & s2) | ((~s2) & i)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s);
        if (str == null || str.isEmpty()) {
            return;
        }
        Window window = statusBar.f221cordova.getActivity().getWindow();
        window.clearFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        window.addFlags(Integer.MIN_VALUE);
        try {
            Class<?> cls = window.getClass();
            int iUU = C0333iU.UU();
            short s3 = (short) (((~7028) & iUU) | ((~iUU) & 7028));
            int[] iArr2 = new int["eXhHjXlnm=]oAnlpt".length()];
            Xr xr2 = new Xr("eXhHjXlnm=]oAnlpt");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s3 & s4) + (s3 | s4)));
                s4 = (s4 & 1) + (s4 | 1);
            }
            cls.getMethod(new String(iArr2, 0, s4), Integer.TYPE).invoke(window, Integer.valueOf(Color.parseColor(str)));
        } catch (IllegalArgumentException unused) {
            short sUU3 = (short) (GZ.UU() ^ 13652);
            int iUU2 = GZ.UU();
            short s5 = (short) ((iUU2 | 27994) & ((~iUU2) | (~27994)));
            int[] iArr3 = new int["*/\u0017\u001d\u0007 ~U|\u001a\tF\u0003asWs\biU*W/F+Pcz,I\u001b1\u001b=\u00189J4KB\u001d<\u001c<\u001b$".length()];
            Xr xr3 = new Xr("*/\u0017\u001d\u0007 ~U|\u001a\tF\u0003asWs\biU*W/F+Pcz,I\u001b1\u001b=\u00189J4KB\u001d<\u001c<\u001b$");
            short s6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                int i4 = s6 * s5;
                int i5 = (i4 | sUU3) & ((~i4) | (~sUU3));
                iArr3[s6] = abstractC0283bUUU3.kj((i5 & iBj2) + (i5 | iBj2));
                int i6 = 1;
                while (i6 != 0) {
                    int i7 = s6 ^ i6;
                    i6 = (s6 & i6) << 1;
                    s6 = i7 == true ? 1 : 0;
                }
            }
            LOG.e(str2, new String(iArr3, 0, s6));
        } catch (Exception unused2) {
            int iUU3 = C0478xe.UU();
            short s7 = (short) ((iUU3 | (-29300)) & ((~iUU3) | (~(-29300))));
            int iUU4 = C0478xe.UU();
            short s8 = (short) ((iUU4 | (-25047)) & ((~iUU4) | (~(-25047))));
            int[] iArr4 = new int["\u000f(8-5+g@390<E|C6F&H6JLK\u001b;M\u001fLJNR\u0001PRX\u0005LV]WN\u000bR\\`\u000fC5=\u0013`Zl\\d\u0019".length()];
            Xr xr4 = new Xr("\u000f(8-5+g@390<E|C6F&H6JLK\u001b;M\u001fLJNR\u0001PRX\u0005LV]WN\u000bR\\`\u000fC5=\u0013`Zl\\d\u0019");
            int i8 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                short s9 = s7;
                int i9 = i8;
                while (i9 != 0) {
                    int i10 = s9 ^ i9;
                    i9 = (s9 & i9) << 1;
                    s9 = i10 == true ? 1 : 0;
                }
                iArr4[i8] = abstractC0283bUUU4.kj((iBj3 - s9) + s8);
                i8 = (i8 & 1) + (i8 | 1);
            }
            LOG.w(str2, new String(iArr4, 0, i8) + Build.VERSION.SDK_INT);
        }
    }

    /* renamed from: -$$Nest$msetStatusBarTransparent, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2158$$Nest$msetStatusBarTransparent(StatusBar statusBar, boolean z) {
        Window window = statusBar.f221cordova.getActivity().getWindow();
        if (z) {
            window.getDecorView().setSystemUiVisibility(1280);
            window.setStatusBarColor(0);
        } else {
            window.getDecorView().setSystemUiVisibility(256);
        }
        ((FrameLayout) statusBar.f221cordova.getActivity().findViewById(R.id.content)).getChildAt(0).getLayoutParams().height = -1;
    }

    static {
        int i = (2028843808 | 2028835331) & ((~2028843808) | (~2028835331));
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int[] iArr = new int["P$Cy2{2\u0019\b".length()];
        Xr xr = new Xr("P$Cy2{2\u0019\b");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s2 % C0495yd.UU.length] ^ ((s & s2) + (s | s2))));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        TAG = new String(iArr, 0, s2);
    }

    private void setStatusBarBackgroundColor(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iUU = qd.UU();
        short s = (short) ((iUU | (-13630)) & ((~iUU) | (~(-13630))));
        int[] iArr = new int["i\nu\b\b\u0005Rp\u0001".length()];
        Xr xr = new Xr("i\nu\b\b\u0005Rp\u0001");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s + s2;
            iArr[s2] = abstractC0283bUUU.kj((i & iBj) + (i | iBj));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s2);
        if (str == null || str.isEmpty()) {
            return;
        }
        Window window = this.f221cordova.getActivity().getWindow();
        window.clearFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        window.addFlags(Integer.MIN_VALUE);
        try {
            Class<?> cls = window.getClass();
            int iUU2 = ZK.UU();
            short s3 = (short) ((iUU2 | 22125) & ((~iUU2) | (~22125)));
            int[] iArr2 = new int["vguSs_qqn<Zj:eace".length()];
            Xr xr2 = new Xr("vguSs_qqn<Zj:eace");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i5 = s3 + s3 + i4;
                while (iBj2 != 0) {
                    int i6 = i5 ^ iBj2;
                    iBj2 = (i5 & iBj2) << 1;
                    i5 = i6;
                }
                iArr2[i4] = abstractC0283bUUU2.kj(i5);
                i4++;
            }
            cls.getMethod(new String(iArr2, 0, i4), Integer.TYPE).invoke(window, Integer.valueOf(Color.parseColor(str)));
        } catch (IllegalArgumentException unused) {
            int iUU3 = C0478xe.UU();
            short s4 = (short) (((~(-29951)) & iUU3) | ((~iUU3) & (-29951)));
            int iUU4 = C0478xe.UU();
            LOG.e(str2, C0290cX.uU(">biS]YS\u000eUQc=]ZPTL\u0004DTHULCKP\u0007yNK<u;\u0002<\u007fpvq\u0007\u0006\u0005\u0004\u0003\u0002n", s4, (short) ((iUU4 | (-5190)) & ((~iUU4) | (~(-5190))))));
        } catch (Exception unused2) {
            int iUU5 = qd.UU();
            LOG.w(str2, C0300eb.QU("C\\lai_\u001ctW]T`i!gZzZ|j~\u0001\u007fO_qCpnrv%\u0005\u0007\r9\u0001\u000b\u0012\fr/v\u0001\u00053gYqG\u0015\u000f!\u0011\u0019M", (short) ((iUU5 | (-18614)) & ((~iUU5) | (~(-18614))))) + Build.VERSION.SDK_INT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [int] */
    public void setStatusBarStyle(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        View decorView = this.f221cordova.getActivity().getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        String[] strArr = new String[1];
        int iUU = qd.UU();
        short s = (short) ((iUU | (-7379)) & ((~iUU) | (~(-7379))));
        int[] iArr = new int["DFHDYQZ".length()];
        Xr xr = new Xr("DFHDYQZ");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s;
            int i3 = s;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - (i2 + i));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i ^ i5;
                i5 = (i & i5) << 1;
                i = i6;
            }
        }
        strArr[0] = new String(iArr, 0, i);
        String[] strArr2 = new String[3];
        short sUU = (short) (C0333iU.UU() ^ 27167);
        int iUU2 = C0333iU.UU();
        short s2 = (short) (((~16810) & iUU2) | ((~iUU2) & 16810));
        int[] iArr2 = new int["\b\u0004\u0001\u0001\fy\u0005\u0003\bw\u007f\u0005".length()];
        Xr xr2 = new Xr("\b\u0004\u0001\u0001\fy\u0005\u0003\bw\u007f\u0005");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s3] = abstractC0283bUUU2.kj((sUU & s3) + (sUU | s3) + abstractC0283bUUU2.bj(iHm2) + s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        strArr2[0] = new String(iArr2, 0, s3);
        int iUU3 = GZ.UU();
        strArr2[1] = C0470xS.bU("'2(+4>=-;A;E47AH", (short) (((~12448) & iUU3) | ((~iUU3) & 12448)));
        int iUU4 = ZK.UU();
        short s4 = (short) (((~10817) & iUU4) | ((~iUU4) & 10817));
        int iUU5 = ZK.UU();
        strArr2[2] = XW.jU("~z#PoP9\u0017\u0003\u001a*", s4, (short) ((iUU5 | 31289) & ((~iUU5) | (~31289))));
        if (Arrays.asList(strArr).contains(str.toLowerCase())) {
            decorView.setSystemUiVisibility(systemUiVisibility | 8192);
            return;
        }
        if (Arrays.asList(strArr2).contains(str.toLowerCase())) {
            decorView.setSystemUiVisibility(systemUiVisibility & (-8193));
            return;
        }
        int iUU6 = ZK.UU();
        String strVU = uq.vU("?_K]]Z(Ff", (short) ((iUU6 | 12570) & ((~iUU6) | (~12570))));
        int iUU7 = qd.UU();
        short s5 = (short) ((iUU7 | (-29963)) & ((~iUU7) | (~(-29963))));
        int iUU8 = qd.UU();
        LOG.e(strVU, LK.qU("|*\u001c#<\u0019}U7\u000f\u007f\u0011\u0016:\u001a\u0006\u001arm\u0015\u0002\u0001\rN|\u0004B9r\u001et,YX\u001e:?c\u007fdf\n9\u0011\u001b6.~\u00170\"q\u0011\u0013SH\u0006\u0005@\u0011kf-kXes`MSP]j\u0006vNf2 F[3\u0012=N\"%\u000f;@\u0018Fi'~nV[bj\f\f^jy\u0007\u0001db@", s5, (short) ((iUU8 | (-967)) & ((~iUU8) | (~(-967))))));
    }

    private void setStatusBarTransparent(boolean z) {
        Window window = this.f221cordova.getActivity().getWindow();
        if (z) {
            window.getDecorView().setSystemUiVisibility(1280);
            window.setStatusBarColor(0);
        } else {
            window.getDecorView().setSystemUiVisibility(256);
        }
        ((FrameLayout) this.f221cordova.getActivity().findViewById(R.id.content)).getChildAt(0).getLayoutParams().height = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v107, types: [int] */
    /* JADX WARN: Type inference failed for: r0v117, types: [int] */
    /* JADX WARN: Type inference failed for: r0v130, types: [int] */
    /* JADX WARN: Type inference failed for: r0v82, types: [int] */
    /* JADX WARN: Type inference failed for: r0v99, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, final CordovaArgs cordovaArgs, CallbackContext callbackContext) throws JSONException {
        short sUU = (short) (ZK.UU() ^ 23208);
        int iUU = ZK.UU();
        short s = (short) ((iUU | 27307) & ((~iUU) | (~27307)));
        int[] iArr = new int["<p^]ppflf bewmttA(".length()];
        Xr xr = new Xr("<p^]ppflf bewmttA(");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (sUU + s2)) - s);
            int i = 1;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s2) + str;
        int iUU2 = ZK.UU();
        short s3 = (short) (((~10372) & iUU2) | ((~iUU2) & 10372));
        int[] iArr2 = new int["Tt`rro=[k".length()];
        Xr xr2 = new Xr("Tt`rro=[k");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i4 = (s3 & s3) + (s3 | s3) + s3;
            int i5 = i3;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr2[i3] = abstractC0283bUUU2.kj((i4 & iBj) + (i4 | iBj));
            i3++;
        }
        LOG.v(new String(iArr2, 0, i3), str2);
        final Window window = this.f221cordova.getActivity().getWindow();
        int iUU3 = Bf.UU();
        if (Lq.xU("y<_}\u0013l", (short) ((iUU3 | (-1283)) & ((~iUU3) | (~(-1283))))).equals(str)) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, (-1) - (((-1) - window.getAttributes().flags) | ((-1) - 1024)) == 0));
            return true;
        }
        short sUU2 = (short) (qd.UU() ^ (-17238));
        int iUU4 = qd.UU();
        short s4 = (short) ((iUU4 | (-2563)) & ((~iUU4) | (~(-2563))));
        int[] iArr3 = new int["\u0013\u000e\u000e\u000b".length()];
        Xr xr3 = new Xr("\u0013\u000e\u000e\u000b");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s5] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (C0495yd.UU[s5 % C0495yd.UU.length] ^ ((s5 * s4) + sUU2)));
            s5 = (s5 & 1) + (s5 | 1);
        }
        if (new String(iArr3, 0, s5).equals(str)) {
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.2
                @Override // java.lang.Runnable
                public void run() {
                    window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & (-1029));
                    window.clearFlags(1024);
                }
            });
            return true;
        }
        int iUU5 = Bf.UU();
        if (C0470xS.UU("\u000e\u0010\f\u000e", (short) (((~(-3937)) & iUU5) | ((~iUU5) & (-3937)))).equals(str)) {
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.3
                @Override // java.lang.Runnable
                public void run() {
                    window.getDecorView().setSystemUiVisibility((-1) - (((-1) - window.getDecorView().getSystemUiVisibility()) & ((-1) - 1028)));
                    window.addFlags(1024);
                }
            });
            return true;
        }
        int iUU6 = C0478xe.UU();
        short s6 = (short) (((~(-15664)) & iUU6) | ((~iUU6) & (-15664)));
        short sUU3 = (short) (C0478xe.UU() ^ (-8483));
        int[] iArr4 = new int["77:C@LJQKB\"OMQU&^.L`<^]U[U".length()];
        Xr xr4 = new Xr("77:C@LJQKB\"OMQU&^.L`<^]U[U");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4) - (s6 + s7);
            iArr4[s7] = abstractC0283bUUU4.kj((iBj2 & sUU3) + (iBj2 | sUU3));
            s7 = (s7 & 1) + (s7 | 1);
        }
        if (new String(iArr4, 0, s7).equals(str)) {
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.4
                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    try {
                        StatusBar.m2156$$Nest$msetStatusBarBackgroundColor(StatusBar.this, cordovaArgs.getString(0));
                    } catch (JSONException unused) {
                        short sUU4 = (short) (GZ.UU() ^ 24398);
                        int iUU7 = GZ.UU();
                        short s8 = (short) ((iUU7 | 18972) & ((~iUU7) | (~18972)));
                        int[] iArr5 = new int["$wJKqM\u0002\u000fF".length()];
                        Xr xr5 = new Xr("$wJKqM\u0002\u000fF");
                        int i7 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj3 = abstractC0283bUUU5.bj(iHm5);
                            int i8 = (i7 * s8) ^ sUU4;
                            while (iBj3 != 0) {
                                int i9 = i8 ^ iBj3;
                                iBj3 = (i8 & iBj3) << 1;
                                i8 = i9;
                            }
                            iArr5[i7] = abstractC0283bUUU5.kj(i8);
                            i7++;
                        }
                        String str3 = new String(iArr5, 0, i7);
                        int iUU8 = Bf.UU();
                        LOG.e(str3, C0520zr.VU("rB:\u000b|$~+,Yjg=5(Sn=7|\u001a\u0005'#4B\u001cbFv\tgF4ep3\u001ap\u0017\u0017o\u001c:LD", (short) (((~(-13133)) & iUU8) | ((~iUU8) & (-13133)))));
                    }
                }
            });
            return true;
        }
        int iUU7 = Bf.UU();
        short s8 = (short) ((iUU7 | (-28908)) & ((~iUU7) | (~(-28908))));
        int iUU8 = Bf.UU();
        short s9 = (short) ((iUU8 | (-23713)) & ((~iUU8) | (~(-23713))));
        int[] iArr5 = new int["gR\u001a\u0010c:\u001b.;b~{hM@".length()];
        Xr xr5 = new Xr("gR\u001a\u0010c:\u001b.;b~{hM@");
        short s10 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i7 = s10 * s9;
            int i8 = (i7 | s8) & ((~i7) | (~s8));
            while (iBj3 != 0) {
                int i9 = i8 ^ iBj3;
                iBj3 = (i8 & iBj3) << 1;
                i8 = i9;
            }
            iArr5[s10] = abstractC0283bUUU5.kj(i8);
            s10 = (s10 & 1) + (s10 | 1);
        }
        if (new String(iArr5, 0, s10).equals(str)) {
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        StatusBar.m2158$$Nest$msetStatusBarTransparent(StatusBar.this, cordovaArgs.getBoolean(0));
                    } catch (JSONException unused) {
                        int iUU9 = Bf.UU();
                        String strGU = ServiceConnectionC0361kT.gU("Wwcuur@^n", (short) ((iUU9 | (-28122)) & ((~iUU9) | (~(-28122)))));
                        int iUU10 = C0333iU.UU();
                        LOG.e(strGU, C0317gZ.KU("\u0002&-\u0017!\u001d\u0017Q\u0013\u001f\u001e\u001a\u0012\r\u0019I\n\u001a\u000e\u001b\u0012\t\u0011\u0016", (short) ((iUU10 | 16664) & ((~iUU10) | (~16664)))));
                    }
                }
            });
            return true;
        }
        int iUU9 = C0478xe.UU();
        short s11 = (short) (((~(-10892)) & iUU9) | ((~iUU9) & (-10892)));
        int[] iArr6 = new int["\u000f90\u0004\r>s\u0015T9.\u001c".length()];
        Xr xr6 = new Xr("\u000f90\u0004\r>s\u0015T9.\u001c");
        short s12 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6);
            short s13 = C0495yd.UU[s12 % C0495yd.UU.length];
            int i10 = s11 + s12;
            iArr6[s12] = abstractC0283bUUU6.kj(iBj4 - (((~i10) & s13) | ((~s13) & i10)));
            s12 = (s12 & 1) + (s12 | 1);
        }
        if (new String(iArr6, 0, s12).equals(str)) {
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.6
                @Override // java.lang.Runnable
                public void run() {
                    StatusBar statusBar = StatusBar.this;
                    int iUU10 = KK.UU();
                    short s14 = (short) (((~(-19880)) & iUU10) | ((~iUU10) & (-19880)));
                    int[] iArr7 = new int["\u0014\u0014\u0014\u000e!\u0017\u001e".length()];
                    Xr xr7 = new Xr("\u0014\u0014\u0014\u000e!\u0017\u001e");
                    int i11 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj5 = abstractC0283bUUU7.bj(iHm7);
                        int i12 = ((~i11) & s14) | ((~s14) & i11);
                        while (iBj5 != 0) {
                            int i13 = i12 ^ iBj5;
                            iBj5 = (i12 & iBj5) << 1;
                            i12 = i13;
                        }
                        iArr7[i11] = abstractC0283bUUU7.kj(i12);
                        i11++;
                    }
                    statusBar.setStatusBarStyle(new String(iArr7, 0, i11));
                }
            });
            return true;
        }
        int iUU10 = C0333iU.UU();
        if (ServiceConnectionC0361kT.gU("\u0016\u0016\u001a\f\u0004i\u0006\u0003\u0003\u000e[\u0007\u0005\ny\u0002\u0007", (short) (((~12862) & iUU10) | ((~iUU10) & 12862))).equals(str)) {
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.7
                @Override // java.lang.Runnable
                public void run() {
                    StatusBar statusBar = StatusBar.this;
                    int iUU11 = C0333iU.UU();
                    short s14 = (short) ((iUU11 | 23931) & ((~iUU11) | (~23931)));
                    int iUU12 = C0333iU.UU();
                    statusBar.setStatusBarStyle(C0290cX.uU("\u0007\u0003\u007f\u007f\u000bx\u0004\u0002\u0007v~\u0004", s14, (short) (((~22442) & iUU12) | ((~iUU12) & 22442))));
                }
            });
            return true;
        }
        if (C0317gZ.KU("SSWIA\u001dF:;B*G5AE=E23;@", (short) (Bf.UU() ^ (-23331))).equals(str)) {
            this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.8
                @Override // java.lang.Runnable
                public void run() {
                    StatusBar statusBar = StatusBar.this;
                    int iUU11 = qd.UU();
                    short s14 = (short) ((iUU11 | (-11204)) & ((~iUU11) | (~(-11204))));
                    int[] iArr7 = new int["lwmpy\u0004\u0003r\u0001\u0007\u0001\u000by|\u0007\u000e".length()];
                    Xr xr7 = new Xr("lwmpy\u0004\u0003r\u0001\u0007\u0001\u000by|\u0007\u000e");
                    int i11 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj5 = abstractC0283bUUU7.bj(iHm7);
                        short s15 = s14;
                        int i12 = s14;
                        while (i12 != 0) {
                            int i13 = s15 ^ i12;
                            i12 = (s15 & i12) << 1;
                            s15 = i13 == true ? 1 : 0;
                        }
                        int i14 = s15 + s14;
                        iArr7[i11] = abstractC0283bUUU7.kj(iBj5 - ((i14 & i11) + (i14 | i11)));
                        int i15 = 1;
                        while (i15 != 0) {
                            int i16 = i11 ^ i15;
                            i15 = (i11 & i15) << 1;
                            i11 = i16;
                        }
                    }
                    statusBar.setStatusBarStyle(new String(iArr7, 0, i11));
                }
            });
            return true;
        }
        int iUU11 = Bf.UU();
        short s14 = (short) (((~(-3057)) & iUU11) | ((~iUU11) & (-3057)));
        int[] iArr7 = new int["UUYKC\u001fH<=D'G7FI8".length()];
        Xr xr7 = new Xr("UUYKC\u001fH<=D'G7FI8");
        short s15 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            int i11 = s14 ^ s15;
            while (iBj5 != 0) {
                int i12 = i11 ^ iBj5;
                iBj5 = (i11 & iBj5) << 1;
                i11 = i12;
            }
            iArr7[s15] = abstractC0283bUUU7.kj(i11);
            s15 = (s15 & 1) + (s15 | 1);
        }
        if (!new String(iArr7, 0, s15).equals(str)) {
            return false;
        }
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.9
            @Override // java.lang.Runnable
            public void run() {
                StatusBar statusBar = StatusBar.this;
                int iUU12 = qd.UU();
                statusBar.setStatusBarStyle(C0388nq.GU("\u000e\u0017\u000b\f\u0013\u0016\u0016\u0006\u0015\u0018\u0007", (short) ((iUU12 | (-24778)) & ((~iUU12) | (~(-24778)))), (short) (qd.UU() ^ (-14044))));
            }
        });
        return true;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(final CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        int iUU = qd.UU();
        short s = (short) ((iUU | (-12243)) & ((~iUU) | (~(-12243))));
        int iUU2 = qd.UU();
        String strUU = C0290cX.uU("0P<NNK\u00197G", s, (short) ((iUU2 | (-25924)) & ((~iUU2) | (~(-25924)))));
        int iUU3 = qd.UU();
        short s2 = (short) ((iUU3 | (-11640)) & ((~iUU3) | (~(-11640))));
        int[] iArr = new int["\u0004&\u0014(*)x\u0019+sZ%+'3)\".,>&:077".length()];
        Xr xr = new Xr("\u0004&\u0014(*)x\u0019+sZ%+'3)\".,>&:077");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((s2 + s2) + s2) + i));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        LOG.v(strUU, new String(iArr, 0, i));
        super.initialize(cordovaInterface, cordovaWebView);
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: org.apache.cordova.statusbar.StatusBar.1
            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                cordovaInterface.getActivity().getWindow().clearFlags(2048);
                StatusBar statusBar = StatusBar.this;
                CordovaPreferences cordovaPreferences = statusBar.preferences;
                int iUU4 = C0333iU.UU();
                short s3 = (short) ((iUU4 | 20612) & ((~iUU4) | (~20612)));
                int[] iArr2 = new int["*J6HHE\u00131A\u0010./61;7<4)\u00072.02".length()];
                Xr xr2 = new Xr("*J6HHE\u00131A\u0010./61;7<4)\u00072.02");
                int i4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    int i5 = (s3 & s3) + (s3 | s3);
                    int i6 = (i5 & s3) + (i5 | s3) + i4;
                    while (iBj != 0) {
                        int i7 = i6 ^ iBj;
                        iBj = (i6 & iBj) << 1;
                        i6 = i7;
                    }
                    iArr2[i4] = abstractC0283bUUU2.kj(i6);
                    i4 = (i4 & 1) + (i4 | 1);
                }
                String str = new String(iArr2, 0, i4);
                int iUU5 = ZK.UU();
                short s4 = (short) ((iUU5 | 28036) & ((~iUU5) | (~28036)));
                int[] iArr3 = new int["8\u0017hEU\u00122".length()];
                Xr xr3 = new Xr("8\u0017hEU\u00122");
                int i8 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int i9 = (s4 & s4) + (s4 | s4);
                    iArr3[i8] = abstractC0283bUUU3.kj((C0495yd.UU[i8 % C0495yd.UU.length] ^ ((i9 & i8) + (i9 | i8))) + abstractC0283bUUU3.bj(iHm3));
                    i8 = (i8 & 1) + (i8 | 1);
                }
                StatusBar.m2156$$Nest$msetStatusBarBackgroundColor(statusBar, cordovaPreferences.getString(str, new String(iArr3, 0, i8)));
                StatusBar statusBar2 = StatusBar.this;
                CordovaPreferences cordovaPreferences2 = statusBar2.preferences;
                short sUU = (short) (qd.UU() ^ (-4717));
                int iUU6 = qd.UU();
                short s5 = (short) ((iUU6 | (-19203)) & ((~iUU6) | (~(-19203))));
                int[] iArr4 = new int["'s\u0005G\u0013q\t\u000euv3>3:\n\u0014^#\u0005\u0019z\u001ej/".length()];
                Xr xr4 = new Xr("'s\u0005G\u0013q\t\u000euv3>3:\n\u0014^#\u0005\u0019z\u001ej/");
                short s6 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj2 = abstractC0283bUUU4.bj(iHm4);
                    short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                    int i10 = s6 * s5;
                    int i11 = (i10 & sUU) + (i10 | sUU);
                    iArr4[s6] = abstractC0283bUUU4.kj(iBj2 - ((s7 | i11) & ((~s7) | (~i11))));
                    int i12 = 1;
                    while (i12 != 0) {
                        int i13 = s6 ^ i12;
                        i12 = (s6 & i12) << 1;
                        s6 = i13 == true ? 1 : 0;
                    }
                }
                StatusBar.m2158$$Nest$msetStatusBarTransparent(statusBar2, cordovaPreferences2.getBoolean(new String(iArr4, 0, s6), false));
                StatusBar statusBar3 = StatusBar.this;
                CordovaPreferences cordovaPreferences3 = statusBar3.preferences;
                String strUU2 = C0470xS.UU("\b*\u0018,.-|\u001d/\u001139-'", (short) (C0478xe.UU() ^ (-6282)));
                int iUU7 = Bf.UU();
                short s8 = (short) (((~(-2614)) & iUU7) | ((~iUU7) & (-2614)));
                short sUU2 = (short) (Bf.UU() ^ (-10545));
                int[] iArr5 = new int["8657D4AAH:DK".length()];
                Xr xr5 = new Xr("8657D4AAH:DK");
                int i14 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj3 = abstractC0283bUUU5.bj(iHm5);
                    short s9 = s8;
                    int i15 = i14;
                    while (i15 != 0) {
                        int i16 = s9 ^ i15;
                        i15 = (s9 & i15) << 1;
                        s9 = i16 == true ? 1 : 0;
                    }
                    int i17 = iBj3 - s9;
                    iArr5[i14] = abstractC0283bUUU5.kj((i17 & sUU2) + (i17 | sUU2));
                    i14++;
                }
                statusBar3.setStatusBarStyle(cordovaPreferences3.getString(strUU2, new String(iArr5, 0, i14)));
            }
        });
    }
}
