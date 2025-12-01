package org.apache.cordova;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Locale;
import org.apache.cordova.CordovaInterfaceImpl;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Aq;
import qe.Bf;
import qe.C0233Kp;
import qe.C0249Qp;
import qe.C0290cX;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0376lq;
import qe.C0388nq;
import qe.C0419qp;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0498yp;
import qe.C0519zp;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LX;
import qe.Lq;
import qe.Mq;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.YW;
import qe.ZK;
import qe.Zd;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CordovaActivity extends AppCompatActivity {
    private static int ACTIVITY_EXITING = 2;
    private static int ACTIVITY_RUNNING = 1;
    private static int ACTIVITY_STARTING = 0;
    public static String TAG = "";
    public CordovaWebView appView;
    protected CordovaInterfaceImpl cordovaInterface;
    protected boolean immersiveMode;
    protected boolean keepRunning = true;
    public String launchUrl;
    public ArrayList<PluginEntry> pluginEntries;
    public CordovaPreferences preferences;

    /* renamed from: org.apache.cordova.CordovaActivity$1, reason: invalid class name */
    public class AnonymousClass1 extends CordovaInterfaceImpl {
        public AnonymousClass1(AppCompatActivity appCompatActivity) {
            super(appCompatActivity);
        }

        @Override // org.apache.cordova.CordovaInterfaceImpl, org.apache.cordova.CordovaInterface
        public Object onMessage(String str, Object obj) throws JSONException {
            CordovaActivity cordovaActivity = CordovaActivity.this;
            if (!C0470xS.kU("**\u000f#\"%*8((\n897;", (short) (KK.UU() ^ (-18086))).equals(str)) {
                int iUU = GZ.UU();
                short s = (short) ((iUU | 17421) & ((~iUU) | (~17421)));
                short sUU = (short) (GZ.UU() ^ 5661);
                int[] iArr = new int["\t.\u0003r".length()];
                Xr xr = new Xr("\t.\u0003r");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i = s2 * sUU;
                    iArr[s2] = abstractC0283bUUU.kj(iBj - ((i | s) & ((~i) | (~s))));
                    int i2 = 1;
                    while (i2 != 0) {
                        int i3 = s2 ^ i2;
                        i2 = (s2 & i2) << 1;
                        s2 = i3 == true ? 1 : 0;
                    }
                }
                if (!new String(iArr, 0, s2).equals(str)) {
                    return null;
                }
                cordovaActivity.finish();
                return null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            int iUU2 = KK.UU();
            try {
                int i4 = jSONObject.getInt(C0388nq.GU("\u001b'&\"$s\u001f\u0013\u0013", (short) ((iUU2 | (-15620)) & ((~iUU2) | (~(-15620)))), (short) (KK.UU() ^ (-9368))));
                int iUU3 = Bf.UU();
                String string = jSONObject.getString(C0470xS.bU("qs\u0003s\u0004{\u0004\t~\u0006\u0006", (short) ((iUU3 | (-28037)) & ((~iUU3) | (~(-28037))))));
                int iUU4 = Xe.UU();
                short s3 = (short) (((~(-10355)) & iUU4) | ((~iUU4) & (-10355)));
                int iUU5 = Xe.UU();
                short s4 = (short) (((~(-8408)) & iUU5) | ((~iUU5) & (-8408)));
                int[] iArr2 = new int["$\u0014\u0015".length()];
                Xr xr2 = new Xr("$\u0014\u0015");
                int i5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s5 = C0495yd.UU[i5 % C0495yd.UU.length];
                    int i6 = (s3 & s3) + (s3 | s3);
                    int i7 = i5 * s4;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                    iArr2[i5] = abstractC0283bUUU2.kj((((~i6) & s5) | ((~s5) & i6)) + iBj2);
                    i5++;
                }
                String string2 = jSONObject.getString(new String(iArr2, 0, i5));
                CordovaPreferences cordovaPreferences = cordovaActivity.preferences;
                int iUU6 = KK.UU();
                String string3 = cordovaPreferences.getString(uq.vU("GSVRP2RK", (short) ((iUU6 | (-18363)) & ((~iUU6) | (~(-18363))))), null);
                if (string3 == null || string2.equals(string3) || cordovaActivity.appView == null) {
                    cordovaActivity.runOnUiThread(cordovaActivity.new AnonymousClass3(i4 != -2, cordovaActivity, string, string2));
                } else {
                    cordovaActivity.runOnUiThread(cordovaActivity.new AnonymousClass2(cordovaActivity, string3));
                }
                return null;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: org.apache.cordova.CordovaActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String val$errorUrl;
        final /* synthetic */ CordovaActivity val$me;

        public AnonymousClass2(CordovaActivity cordovaActivity, String str) {
            this.val$me = cordovaActivity;
            this.val$errorUrl = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$me.appView.showWebPage(this.val$errorUrl, false, true, null);
        }
    }

    /* renamed from: org.apache.cordova.CordovaActivity$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String val$description;
        final /* synthetic */ boolean val$exit;
        final /* synthetic */ String val$failingUrl;
        final /* synthetic */ CordovaActivity val$me;

        public AnonymousClass3(boolean z, CordovaActivity cordovaActivity, String str, String str2) {
            this.val$exit = z;
            this.val$me = cordovaActivity;
            this.val$description = str;
            this.val$failingUrl = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.val$exit) {
                this.val$me.appView.getView().setVisibility(8);
                CordovaActivity cordovaActivity = this.val$me;
                StringBuilder sbAppend = new StringBuilder().append(this.val$description);
                int iUU = qd.UU();
                short s = (short) ((iUU | (-3059)) & ((~iUU) | (~(-3059))));
                int iUU2 = qd.UU();
                short s2 = (short) ((iUU2 | (-11759)) & ((~iUU2) | (~(-11759))));
                int[] iArr = new int["h)".length()];
                Xr xr = new Xr("h)");
                short s3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                    int i = s3 * s2;
                    int i2 = (i & s) + (i | s);
                    iArr[s3] = abstractC0283bUUU.kj(iBj - (((~i2) & s4) | ((~s4) & i2)));
                    int i3 = 1;
                    while (i3 != 0) {
                        int i4 = s3 ^ i3;
                        i3 = (s3 & i3) << 1;
                        s3 = i4 == true ? 1 : 0;
                    }
                }
                StringBuilder sbAppend2 = sbAppend.append(new String(iArr, 0, s3)).append(this.val$failingUrl);
                int iUU3 = KK.UU();
                short s5 = (short) ((iUU3 | (-29627)) & ((~iUU3) | (~(-29627))));
                int[] iArr2 = new int[ExifInterface.GPS_MEASUREMENT_3D.length()];
                Xr xr2 = new Xr(ExifInterface.GPS_MEASUREMENT_3D);
                int i5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s6 = s5;
                    int i6 = i5;
                    while (i6 != 0) {
                        int i7 = s6 ^ i6;
                        i6 = (s6 & i6) << 1;
                        s6 = i7 == true ? 1 : 0;
                    }
                    iArr2[i5] = abstractC0283bUUU2.kj(iBj2 - s6);
                    i5 = (i5 & 1) + (i5 | 1);
                }
                String string = sbAppend2.append(new String(iArr2, 0, i5)).toString();
                int iUU4 = GZ.UU();
                short s7 = (short) (((~3959) & iUU4) | ((~iUU4) & 3959));
                short sUU = (short) (GZ.UU() ^ 29012);
                int[] iArr3 = new int["\u0001}".length()];
                Xr xr3 = new Xr("\u0001}");
                short s8 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3) - (s7 + s8);
                    int i8 = sUU;
                    while (i8 != 0) {
                        int i9 = iBj3 ^ i8;
                        i8 = (iBj3 & i8) << 1;
                        iBj3 = i9;
                    }
                    iArr3[s8] = abstractC0283bUUU3.kj(iBj3);
                    int i10 = 1;
                    while (i10 != 0) {
                        int i11 = s8 ^ i10;
                        i10 = (s8 & i10) << 1;
                        s8 = i11 == true ? 1 : 0;
                    }
                }
                String str = new String(iArr3, 0, s8);
                boolean z = this.val$exit;
                short sUU2 = (short) (ZK.UU() ^ 10456);
                int iUU5 = ZK.UU();
                short s9 = (short) ((iUU5 | 30029) & ((~iUU5) | (~30029)));
                int[] iArr4 = new int["K\u001fA`\u007f\u001d=s\u000b4U*qBc\u0004)".length()];
                Xr xr4 = new Xr("K\u001fA`\u007f\u001d=s\u000b4U*qBc\u0004)");
                int i12 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i13 = i12 * s9;
                    int i14 = ((~sUU2) & i13) | ((~i13) & sUU2);
                    iArr4[i12] = abstractC0283bUUU4.kj((i14 & iBj4) + (i14 | iBj4));
                    i12++;
                }
                cordovaActivity.runOnUiThread(cordovaActivity.new AnonymousClass4(cordovaActivity, string, new String(iArr4, 0, i12), str, z));
            }
        }
    }

    /* renamed from: org.apache.cordova.CordovaActivity$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String val$button;
        final /* synthetic */ boolean val$exit;
        final /* synthetic */ CordovaActivity val$me;
        final /* synthetic */ String val$message;
        final /* synthetic */ String val$title;

        public AnonymousClass4(CordovaActivity cordovaActivity, String str, String str2, String str3, boolean z) {
            this.val$me = cordovaActivity;
            this.val$message = str;
            this.val$title = str2;
            this.val$button = str3;
            this.val$exit = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AlertDialog.Builder builder = new AlertDialog.Builder(this.val$me);
                builder.setMessage(this.val$message);
                builder.setTitle(this.val$title);
                builder.setCancelable(false);
                builder.setPositiveButton(this.val$button, new DialogInterface.OnClickListener() { // from class: org.apache.cordova.CordovaActivity.4.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        if (AnonymousClass4.this.val$exit) {
                            CordovaActivity.this.finish();
                        }
                    }
                });
                builder.create();
                builder.show();
            } catch (Exception unused) {
                CordovaActivity.this.finish();
            }
        }
    }

    static {
        String str = TAG;
        int iUU = qd.UU();
        short s = (short) (((~(-2184)) & iUU) | ((~iUU) & (-2184)));
        int iUU2 = qd.UU();
        TAG = C0368kv.BU("8ei\\hp\\=`rhvjv|", s, (short) (((~(-26767)) & iUU2) | ((~iUU2) & (-26767))));
    }

    protected void createViews() {
        this.appView.getView().setId(100);
        this.appView.getView().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setContentView(this.appView.getView());
        CordovaPreferences cordovaPreferences = this.preferences;
        int iUU = ZK.UU();
        short s = (short) (((~24429) & iUU) | ((~iUU) & 24429));
        int iUU2 = ZK.UU();
        String strBU = C0368kv.BU("\f,/85A?F@7\u0017DBFJ", s, (short) ((iUU2 | 22682) & ((~iUU2) | (~22682))));
        if (cordovaPreferences.contains(strBU)) {
            try {
                this.appView.getView().setBackgroundColor(this.preferences.getInteger(strBU, ViewCompat.MEASURED_STATE_MASK));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        this.appView.getView().requestFocusFromTouch();
    }

    public void displayError(String str, String str2, String str3, boolean z) {
        runOnUiThread(new AnonymousClass4(this, str2, str, str3, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v68, types: [int] */
    /* JADX WARN: Type inference failed for: r0v74, types: [int] */
    public void init() throws JSONException {
        this.appView = new CordovaWebViewImpl(CordovaWebViewImpl.createEngine(this, this.preferences));
        this.appView.getView().setId(100);
        this.appView.getView().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setContentView(this.appView.getView());
        CordovaPreferences cordovaPreferences = this.preferences;
        int iUU = qd.UU();
        short s = (short) (((~(-7478)) & iUU) | ((~iUU) & (-7478)));
        int[] iArr = new int["+IJQLVRWOD\"MIKM".length()];
        Xr xr = new Xr("+IJQLVRWOD\"MIKM");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (s & s) + (s | s) + s + i;
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[i] = abstractC0283bUUU.kj(i2);
            i = (i & 1) + (i | 1);
        }
        String str = new String(iArr, 0, i);
        if (cordovaPreferences.contains(str)) {
            try {
                this.appView.getView().setBackgroundColor(this.preferences.getInteger(str, ViewCompat.MEASURED_STATE_MASK));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        this.appView.getView().requestFocusFromTouch();
        if (!this.appView.isInitialized()) {
            this.appView.init(this.cordovaInterface, this.pluginEntries, this.preferences);
        }
        CordovaInterfaceImpl cordovaInterfaceImpl = this.cordovaInterface;
        PluginManager pluginManager = this.appView.getPluginManager();
        cordovaInterfaceImpl.pluginManager = pluginManager;
        CordovaInterfaceImpl.ActivityResultHolder activityResultHolder = cordovaInterfaceImpl.savedResult;
        if (activityResultHolder != null) {
            cordovaInterfaceImpl.onActivityResult(activityResultHolder.requestCode, cordovaInterfaceImpl.savedResult.resultCode, cordovaInterfaceImpl.savedResult.intent);
        } else if (cordovaInterfaceImpl.activityWasDestroyed) {
            cordovaInterfaceImpl.activityWasDestroyed = false;
            if (pluginManager != null) {
                int iUU2 = ZK.UU();
                CoreAndroid coreAndroid = (CoreAndroid) pluginManager.getPlugin(Lq.xU("y}\u000f\u001dQ$\nw,UR", (short) (((~3511) & iUU2) | ((~iUU2) & 3511))));
                if (coreAndroid != null) {
                    JSONObject jSONObject = new JSONObject();
                    int iUU3 = Xe.UU();
                    short s2 = (short) ((iUU3 | (-29557)) & ((~iUU3) | (~(-29557))));
                    int iUU4 = Xe.UU();
                    short s3 = (short) (((~(-30610)) & iUU4) | ((~iUU4) & (-30610)));
                    int[] iArr2 = new int["\u001b';\u001b4%".length()];
                    Xr xr2 = new Xr("\u001b';\u001b4%");
                    int i4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s4 = C0495yd.UU[i4 % C0495yd.UU.length];
                        int i5 = (i4 * s3) + s2;
                        iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - (((~i5) & s4) | ((~s4) & i5)));
                        i4++;
                    }
                    String str2 = new String(iArr2, 0, i4);
                    short sUU = (short) (C0478xe.UU() ^ (-8127));
                    int[] iArr3 = new int["\u0006y\t\f\u0005}".length()];
                    Xr xr3 = new Xr("\u0006y\t\f\u0005}");
                    int i6 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU & i6) + (sUU | i6)));
                        i6++;
                    }
                    try {
                        jSONObject.put(str2, new String(iArr3, 0, i6));
                    } catch (JSONException e2) {
                        int iUU5 = qd.UU();
                        short s5 = (short) (((~(-28418)) & iUU5) | ((~iUU5) & (-28418)));
                        int iUU6 = qd.UU();
                        short s6 = (short) (((~(-5140)) & iUU6) | ((~iUU6) & (-5140)));
                        int[] iArr4 = new int["k\u0019\u001d\u0010\u001c$\u0010x\u001f&\u0018&\u001b\u0017\u001a\u001d\u0002'+(".length()];
                        Xr xr4 = new Xr("k\u0019\u001d\u0010\u001c$\u0010x\u001f&\u0018&\u001b\u0017\u001a\u001d\u0002'+(");
                        short s7 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj3 = abstractC0283bUUU4.bj(iHm4) - ((s5 & s7) + (s5 | s7));
                            int i7 = s6;
                            while (i7 != 0) {
                                int i8 = iBj3 ^ i7;
                                i7 = (iBj3 & i7) << 1;
                                iBj3 = i8;
                            }
                            iArr4[s7] = abstractC0283bUUU4.kj(iBj3);
                            s7 = (s7 & 1) + (s7 | 1);
                        }
                        String str3 = new String(iArr4, 0, s7);
                        short sUU2 = (short) (GZ.UU() ^ 25928);
                        int iUU7 = GZ.UU();
                        short s8 = (short) (((~29478) & iUU7) | ((~iUU7) & 29478));
                        int[] iArr5 = new int["$FS\u001e\u0018[\u001e{4kw\f}?[\u0013J\u001bqe1<l\u0002zMTK\u000f\u0014".length()];
                        Xr xr5 = new Xr("$FS\u001e\u0018[\u001e{4kw\f}?[\u0013J\u001bqe1<l\u0002zMTK\u000f\u0014");
                        short s9 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj4 = abstractC0283bUUU5.bj(iHm5);
                            int i9 = s9 * s8;
                            int i10 = ((~sUU2) & i9) | ((~i9) & sUU2);
                            while (iBj4 != 0) {
                                int i11 = i10 ^ iBj4;
                                iBj4 = (i10 & iBj4) << 1;
                                i10 = i11;
                            }
                            iArr5[s9] = abstractC0283bUUU5.kj(i10);
                            s9 = (s9 & 1) + (s9 | 1);
                        }
                        LOG.e(str3, new String(iArr5, 0, s9), e2);
                    }
                    coreAndroid.sendResumeEvent(new PluginResult(PluginResult.Status.OK, jSONObject));
                }
            }
        }
        CordovaPreferences cordovaPreferences2 = this.preferences;
        int iUU8 = GZ.UU();
        String lowerCase = cordovaPreferences2.getString(C0520zr.VU("\u0007o\u0003!u wY\u0018X_y\u001f\u001f,O\u001a\b[", (short) (((~9384) & iUU8) | ((~iUU8) & 9384))), "").toLowerCase(Locale.ENGLISH);
        short sUU3 = (short) (KK.UU() ^ (-4799));
        int[] iArr6 = new int["%\u001c\u001a\u001e\u0015".length()];
        Xr xr6 = new Xr("%\u001c\u001a\u001e\u0015");
        int i12 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj5 = abstractC0283bUUU6.bj(iHm6);
            short s10 = sUU3;
            int i13 = i12;
            while (i13 != 0) {
                int i14 = s10 ^ i13;
                i13 = (s10 & i13) << 1;
                s10 = i14 == true ? 1 : 0;
            }
            iArr6[i12] = abstractC0283bUUU6.kj(s10 + iBj5);
            int i15 = 1;
            while (i15 != 0) {
                int i16 = i12 ^ i15;
                i15 = (i12 & i15) << 1;
                i12 = i16;
            }
        }
        if (new String(iArr6, 0, i12).equals(lowerCase)) {
            setVolumeControlStream(3);
        }
    }

    protected void loadConfig() {
        ConfigXmlParser configXmlParser = new ConfigXmlParser();
        configXmlParser.parse(this);
        CordovaPreferences preferences = configXmlParser.getPreferences();
        this.preferences = preferences;
        preferences.setPreferencesBundle(getIntent().getExtras());
        this.launchUrl = configXmlParser.getLaunchUrl();
        this.pluginEntries = configXmlParser.getPluginEntries();
        Config.parser = configXmlParser;
    }

    public void loadUrl(String str) throws Exception {
        Zd.gU();
        C0376lq.kU();
        Zd.gU();
        C0419qp.gU();
        Zd.gU();
        C0498yp.kU();
        C0249Qp.JU();
        Zd.gU();
        C0519zp.kU();
        C0233Kp.KU();
        Zd.gU();
        Aq.gU();
        Zd.gU();
        Mq.VU();
        Zd.gU();
        YW.kU();
        if (this.appView == null) {
            init();
        }
        CordovaPreferences cordovaPreferences = this.preferences;
        short sUU = (short) (Bf.UU() ^ (-9714));
        int[] iArr = new int["F_^hIkcb\\`X".length()];
        Xr xr = new Xr("F_^hIkcb\\`X");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU);
            int i3 = (i2 & i) + (i2 | i);
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(i3);
            i++;
        }
        this.keepRunning = cordovaPreferences.getBoolean(new String(iArr, 0, i), true);
        this.appView.loadUrlIntoView(str, true);
    }

    protected CordovaInterfaceImpl makeCordovaInterface() {
        return new AnonymousClass1(this);
    }

    protected CordovaWebView makeWebView() {
        return new CordovaWebViewImpl(CordovaWebViewImpl.createEngine(this, this.preferences));
    }

    protected CordovaWebViewEngine makeWebViewEngine() {
        return CordovaWebViewImpl.createEngine(this, this.preferences);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        String str = TAG;
        short sUU = (short) (KK.UU() ^ (-3390));
        int[] iArr = new int["|!\u0019$\u001d\u0018 \u0018[\r#0-#.fCt\u000b\u0016\u0015\u0004\u0015\u0015K\u000e\u001d\u0011\rFfH".length()];
        Xr xr = new Xr("|!\u0019$\u001d\u0018 \u0018[\r#0-#.fCt\u000b\u0016\u0015\u0004\u0015\u0015K\u000e\u001d\u0011\rFfH");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = (sUU | s) & ((~sUU) | (~s));
            iArr[s] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            s = (s & 1) + (s | 1);
        }
        LOG.d(str, new String(iArr, 0, s) + i);
        super.onActivityResult(i, i2, intent);
        this.cordovaInterface.onActivityResult(i, i2, intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        PluginManager pluginManager;
        super.onConfigurationChanged(configuration);
        CordovaWebView cordovaWebView = this.appView;
        if (cordovaWebView == null || (pluginManager = cordovaWebView.getPluginManager()) == null) {
            return;
        }
        synchronized (pluginManager.pluginMap) {
            for (CordovaPlugin cordovaPlugin : pluginManager.pluginMap.values()) {
                if (cordovaPlugin != null) {
                    cordovaPlugin.onConfigurationChanged(configuration);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v192, types: [int] */
    /* JADX WARN: Type inference failed for: r0v75, types: [int] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ConfigXmlParser configXmlParser = new ConfigXmlParser();
        configXmlParser.parse(this);
        CordovaPreferences preferences = configXmlParser.getPreferences();
        this.preferences = preferences;
        preferences.setPreferencesBundle(getIntent().getExtras());
        this.launchUrl = configXmlParser.getLaunchUrl();
        this.pluginEntries = configXmlParser.getPluginEntries();
        Config.parser = configXmlParser;
        CordovaPreferences cordovaPreferences = this.preferences;
        short sUU = (short) (Xe.UU() ^ (-10678));
        int iUU = Xe.UU();
        String string = cordovaPreferences.getString(C0290cX.uU("y{rvn~lr", sUU, (short) ((iUU | (-924)) & ((~iUU) | (~(-924))))), C0470xS.kU("\u0005\u0013\u0014\u0012\u0016", (short) (C0478xe.UU() ^ (-13966))));
        int iUU2 = C0333iU.UU();
        if (C0388nq.GU(")\u0017#\u0012\u001e!\u0012", (short) ((iUU2 | 13122) & ((~iUU2) | (~13122))), (short) (C0333iU.UU() ^ 6105)).equals(string)) {
            LOG.LOGLEVEL = 2;
        } else {
            int iUU3 = GZ.UU();
            short s = (short) (((~31905) & iUU3) | ((~iUU3) & 31905));
            int[] iArr = new int["tvt\t{".length()];
            Xr xr = new Xr("tvt\t{");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = s;
                int i = s;
                while (i != 0) {
                    int i2 = s3 ^ i;
                    i = (s3 & i) << 1;
                    s3 = i2 == true ? 1 : 0;
                }
                iArr[s2] = abstractC0283bUUU.kj(iBj - (s3 + s2));
                s2 = (s2 & 1) + (s2 | 1);
            }
            if (new String(iArr, 0, s2).equals(string)) {
                LOG.LOGLEVEL = 3;
            } else {
                short sUU2 = (short) (C0478xe.UU() ^ (-26057));
                int iUU4 = C0478xe.UU();
                short s4 = (short) ((iUU4 | (-19123)) & ((~iUU4) | (~(-19123))));
                int[] iArr2 = new int["qjfd".length()];
                Xr xr2 = new Xr("qjfd");
                int i3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s5 = C0495yd.UU[i3 % C0495yd.UU.length];
                    int i4 = sUU2 + sUU2;
                    int i5 = i3 * s4;
                    int i6 = (i4 & i5) + (i4 | i5);
                    int i7 = ((~i6) & s5) | ((~s5) & i6);
                    iArr2[i3] = abstractC0283bUUU2.kj((i7 & iBj2) + (i7 | iBj2));
                    i3++;
                }
                if (new String(iArr2, 0, i3).equals(string)) {
                    LOG.LOGLEVEL = 4;
                } else {
                    int iUU5 = C0333iU.UU();
                    if (uq.vU("I2B=", (short) ((iUU5 | 10463) & ((~iUU5) | (~10463)))).equals(string)) {
                        LOG.LOGLEVEL = 5;
                    } else {
                        int iUU6 = C0478xe.UU();
                        short s6 = (short) (((~(-11771)) & iUU6) | ((~iUU6) & (-11771)));
                        int iUU7 = C0478xe.UU();
                        short s7 = (short) (((~(-24048)) & iUU7) | ((~iUU7) & (-24048)));
                        int[] iArr3 = new int["qI<\u000fD".length()];
                        Xr xr3 = new Xr("qI<\u000fD");
                        short s8 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj3 = abstractC0283bUUU3.bj(iHm3);
                            int i8 = s8 * s7;
                            iArr3[s8] = abstractC0283bUUU3.kj(iBj3 - (((~s6) & i8) | ((~i8) & s6)));
                            int i9 = 1;
                            while (i9 != 0) {
                                int i10 = s8 ^ i9;
                                i9 = (s8 & i9) << 1;
                                s8 = i10 == true ? 1 : 0;
                            }
                        }
                        if (new String(iArr3, 0, s8).equals(string)) {
                            LOG.LOGLEVEL = 6;
                        }
                    }
                }
            }
        }
        short sUU3 = (short) (KK.UU() ^ (-13168));
        int iUU8 = KK.UU();
        short s9 = (short) ((iUU8 | (-13994)) & ((~iUU8) | (~(-13994))));
        int[] iArr4 = new int["1WQ_Y\\b\\\u0016cg`\u001agasck uq#".length()];
        Xr xr4 = new Xr("1WQ_Y\\b\\\u0016cg`\u001agasck uq#");
        short s10 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s10] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - (sUU3 + s10)) - s9);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = s10 ^ i11;
                i11 = (s10 & i11) << 1;
                s10 = i12 == true ? 1 : 0;
            }
        }
        StringBuilder sbAppend = new StringBuilder(new String(iArr4, 0, s10)).append(string);
        int iUU9 = KK.UU();
        short s11 = (short) ((iUU9 | (-28563)) & ((~iUU9) | (~(-28563))));
        int[] iArr5 = new int["j".length()];
        Xr xr5 = new Xr("j");
        int i13 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            int i14 = (s11 & s11) + (s11 | s11);
            int i15 = (i14 & s11) + (i14 | s11);
            int i16 = i13;
            while (i16 != 0) {
                int i17 = i15 ^ i16;
                i16 = (i15 & i16) << 1;
                i15 = i17;
            }
            iArr5[i13] = abstractC0283bUUU5.kj(i15 + iBj4);
            i13++;
        }
        StringBuilder sbAppend2 = sbAppend.append(new String(iArr5, 0, i13)).append(LOG.LOGLEVEL);
        int iUU10 = ZK.UU();
        short s12 = (short) ((iUU10 | 27145) & ((~iUU10) | (~27145)));
        int[] iArr6 = new int["R".length()];
        Xr xr6 = new Xr("R");
        int i18 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj5 = abstractC0283bUUU6.bj(iHm6);
            int i19 = (s12 & s12) + (s12 | s12);
            int i20 = C0495yd.UU[i18 % C0495yd.UU.length] ^ ((i19 & i18) + (i19 | i18));
            iArr6[i18] = abstractC0283bUUU6.kj((i20 & iBj5) + (i20 | iBj5));
            int i21 = 1;
            while (i21 != 0) {
                int i22 = i18 ^ i21;
                i21 = (i18 & i21) << 1;
                i18 = i22;
            }
        }
        sbAppend2.append(new String(iArr6, 0, i18)).toString();
        int iUU11 = qd.UU();
        short s13 = (short) (((~(-11171)) & iUU11) | ((~iUU11) & (-11171)));
        int iUU12 = qd.UU();
        LX.pU("z\u007fD#\nGg^^#", s13, (short) ((iUU12 | (-24066)) & ((~iUU12) | (~(-24066)))));
        String str = TAG;
        int iUU13 = C0333iU.UU();
        short s14 = (short) ((iUU13 | 21991) & ((~iUU13) | (~21991)));
        int[] iArr7 = new int["\u0012B47=;v\u001bHL?KS?~NBVLZJ\u0006WTJ^Q[_[\u000ffVdf]dd\u0017))(,*-\u001ehs!uwewzpvp".length()];
        Xr xr7 = new Xr("\u0012B47=;v\u001bHL?KS?~NBVLZJ\u0006WTJ^Q[_[\u000ffVdf]dd\u0017))(,*-\u001ehs!uwewzpvp");
        short s15 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            iArr7[s15] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - ((s14 & s15) + (s14 | s15)));
            int i23 = 1;
            while (i23 != 0) {
                int i24 = s15 ^ i23;
                i23 = (s15 & i23) << 1;
                s15 = i24 == true ? 1 : 0;
            }
        }
        LOG.i(str, new String(iArr7, 0, s15));
        String str2 = TAG;
        int iUU14 = C0478xe.UU();
        LOG.d(str2, ServiceConnectionC0361kT.XU("\u007f-1$08$\u0005(:0>2>Dy<<\u0012B63G9|~", (short) ((iUU14 | (-17440)) & ((~iUU14) | (~(-17440)))), (short) (C0478xe.UU() ^ (-18750))));
        CordovaPreferences cordovaPreferences2 = this.preferences;
        int iUU15 = qd.UU();
        short s16 = (short) ((iUU15 | (-3658)) & ((~iUU15) | (~(-3658))));
        int iUU16 = qd.UU();
        if (!cordovaPreferences2.getBoolean(TL.JU("+(\u0018\u0010\u0013\u0010s\f{", s16, (short) ((iUU16 | (-25890)) & ((~iUU16) | (~(-25890))))), false)) {
            getWindow().requestFeature(1);
        }
        CordovaPreferences cordovaPreferences3 = this.preferences;
        int iUU17 = ZK.UU();
        short s17 = (short) (((~26437) & iUU17) | ((~iUU17) & 26437));
        int[] iArr8 = new int["\\<\u001dO/Xt4d@9\u0017t".length()];
        Xr xr8 = new Xr("\\<\u001dO/Xt4d@9\u0017t");
        int i25 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj6 = abstractC0283bUUU8.bj(iHm8);
            short s18 = C0495yd.UU[i25 % C0495yd.UU.length];
            int i26 = s17 + i25;
            iArr8[i25] = abstractC0283bUUU8.kj(iBj6 - ((s18 | i26) & ((~s18) | (~i26))));
            i25++;
        }
        boolean z = cordovaPreferences3.getBoolean(new String(iArr8, 0, i25), false);
        int iUU18 = KK.UU();
        short s19 = (short) (((~(-26613)) & iUU18) | ((~iUU18) & (-26613)));
        int[] iArr9 = new int["m\u001c\u0012\u0011\u0017\u0006\u0014\u0006\u0005\r".length()];
        Xr xr9 = new Xr("m\u001c\u0012\u0011\u0017\u0006\u0014\u0006\u0005\r");
        short s20 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj7 = abstractC0283bUUU9.bj(iHm9);
            int i27 = (s19 & s20) + (s19 | s20);
            while (iBj7 != 0) {
                int i28 = i27 ^ iBj7;
                iBj7 = (i27 & iBj7) << 1;
                i27 = i28;
            }
            iArr9[s20] = abstractC0283bUUU9.kj(i27);
            s20 = (s20 & 1) + (s20 | 1);
        }
        String str3 = new String(iArr9, 0, s20);
        if (z) {
            String str4 = TAG;
            int iUU19 = Bf.UU();
            short s21 = (short) ((iUU19 | (-32011)) & ((~iUU19) | (~(-32011))));
            int[] iArr10 = new int["|\u0010\fEw\t\u0017g\u0016\f\u000b\u0011\u007f\u000e\u007f~\u00077y\u0005\u0003y{x\u0006\u0002o\u0002uzx)qz&iistfc`rb`\u001bcg\u0018]Wkce\u0012`V\u000f4bXW]LZLKS\u0010\u0003COD~UFHGy;=vH:ABH64n7;k,i/=;;7)b8&22',*h".length()];
            Xr xr10 = new Xr("|\u0010\fEw\t\u0017g\u0016\f\u000b\u0011\u007f\u000e\u007f~\u00077y\u0005\u0003y{x\u0006\u0002o\u0002uzx)qz&iistfc`rb`\u001bcg\u0018]Wkce\u0012`V\u000f4bXW]LZLKS\u0010\u0003COD~UFHGy;=vH:ABH64n7;k,i/=;;7)b8&22',*h");
            int i29 = 0;
            while (xr10.zm()) {
                int iHm10 = xr10.hm();
                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                int iBj8 = abstractC0283bUUU10.bj(iHm10);
                short s22 = s21;
                int i30 = s21;
                while (i30 != 0) {
                    int i31 = s22 ^ i30;
                    i30 = (s22 & i30) << 1;
                    s22 = i31 == true ? 1 : 0;
                }
                int i32 = i29;
                while (i32 != 0) {
                    int i33 = s22 ^ i32;
                    i32 = (s22 & i32) << 1;
                    s22 = i33 == true ? 1 : 0;
                }
                iArr10[i29] = abstractC0283bUUU10.kj((s22 & iBj8) + (s22 | iBj8));
                i29 = (i29 & 1) + (i29 | 1);
            }
            LOG.d(str4, new String(iArr10, 0, i29));
            this.preferences.set(str3, "true");
        }
        if (this.preferences.getBoolean(str3, false)) {
            CordovaPreferences cordovaPreferences4 = this.preferences;
            short sUU4 = (short) (GZ.UU() ^ 13957);
            int[] iArr11 = new int["|+%$.\u001d/!$,\u000f/7\u000b21\f\u0018\u001c\u0011!\u000f".length()];
            Xr xr11 = new Xr("|+%$.\u001d/!$,\u000f/7\u000b21\f\u0018\u001c\u0011!\u000f");
            short s23 = 0;
            while (xr11.zm()) {
                int iHm11 = xr11.hm();
                AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                int iBj9 = abstractC0283bUUU11.bj(iHm11);
                int i34 = sUU4 ^ s23;
                iArr11[s23] = abstractC0283bUUU11.kj((i34 & iBj9) + (i34 | iBj9));
                int i35 = 1;
                while (i35 != 0) {
                    int i36 = s23 ^ i35;
                    i35 = (s23 & i35) << 1;
                    s23 = i36 == true ? 1 : 0;
                }
            }
            if (cordovaPreferences4.getBoolean(new String(iArr11, 0, s23), false)) {
                getWindow().setFlags(1024, 1024);
            } else {
                this.immersiveMode = true;
                setImmersiveUiVisibility();
            }
        } else {
            getWindow().setFlags(2048, 2048);
        }
        super.onCreate(bundle);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        this.cordovaInterface = anonymousClass1;
        if (bundle != null) {
            int iUU20 = C0333iU.UU();
            short s24 = (short) (((~8333) & iUU20) | ((~iUU20) & 8333));
            int iUU21 = C0333iU.UU();
            short s25 = (short) (((~8056) & iUU21) | ((~iUU21) & 8056));
            int[] iArr12 = new int["96@?423:!2>A3,-".length()];
            Xr xr12 = new Xr("96@?423:!2>A3,-");
            int i37 = 0;
            while (xr12.zm()) {
                int iHm12 = xr12.hm();
                AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                int iBj10 = abstractC0283bUUU12.bj(iHm12);
                int i38 = (s24 & i37) + (s24 | i37);
                while (iBj10 != 0) {
                    int i39 = i38 ^ iBj10;
                    iBj10 = (i38 & iBj10) << 1;
                    i38 = i39;
                }
                iArr12[i37] = abstractC0283bUUU12.kj(i38 - s25);
                i37++;
            }
            anonymousClass1.initCallbackService = bundle.getString(new String(iArr12, 0, i37));
            int iUU22 = C0333iU.UU();
            anonymousClass1.savedPluginState = bundle.getBundle(C0470xS.kU("(%/\"%+", (short) (((~5454) & iUU22) | ((~iUU22) & 5454))));
            anonymousClass1.activityWasDestroyed = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        CordovaWebView cordovaWebView = this.appView;
        if (cordovaWebView != null) {
            PluginManager pluginManager = cordovaWebView.getPluginManager();
            int iUU = qd.UU();
            short s = (short) ((iUU | (-22919)) & ((~iUU) | (~(-22919))));
            int iUU2 = qd.UU();
            short s2 = (short) (((~(-24399)) & iUU2) | ((~iUU2) & (-24399)));
            int[] iArr = new int["*({*\u001c\u0017)\u0019\u0002\"%\u0019\u001e\u001c x\u0010\u0018\u001e".length()];
            Xr xr = new Xr("*({*\u001c\u0017)\u0019\u0002\"%\u0019\u001e\u001c x\u0010\u0018\u001e");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i = s + s3;
                int i2 = (i & iBj) + (i | iBj);
                int i3 = s2;
                while (i3 != 0) {
                    int i4 = i2 ^ i3;
                    i3 = (i2 & i3) << 1;
                    i2 = i4;
                }
                iArr[s3] = abstractC0283bUUU.kj(i2);
                s3 = (s3 & 1) + (s3 | 1);
            }
            pluginManager.postMessage(new String(iArr, 0, s3), menu);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        String str = TAG;
        int iUU = C0333iU.UU();
        LOG.d(str, C0470xS.bU("BosfrzfGj|r\u0001t\u0001\u0007<~~Uw\u0007\t\b\u0006\u0011@B", (short) (((~8574) & iUU) | ((~iUU) & 8574))));
        super.onDestroy();
        CordovaWebView cordovaWebView = this.appView;
        if (cordovaWebView != null) {
            cordovaWebView.handleDestroy();
        }
    }

    public Object onMessage(String str, Object obj) throws JSONException {
        short sUU = (short) (C0333iU.UU() ^ 25331);
        int iUU = C0333iU.UU();
        if (!XW.jU("Z'\u001e,(/T_Jd0Re\"\u000e", sUU, (short) (((~24160) & iUU) | ((~iUU) & 24160))).equals(str)) {
            if (!Lq.xU("L\r2[", (short) (C0478xe.UU() ^ (-5258))).equals(str)) {
                return null;
            }
            finish();
            return null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        int iUU2 = C0478xe.UU();
        short s = (short) (((~(-5072)) & iUU2) | ((~iUU2) & (-5072)));
        int[] iArr = new int["r~}y{Kvjz".length()];
        Xr xr = new Xr("r~}y{Kvjz");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((~i) & s) | ((~s) & i)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        try {
            int i4 = jSONObject.getInt(new String(iArr, 0, i));
            int iUU3 = qd.UU();
            short s2 = (short) ((iUU3 | (-30977)) & ((~iUU3) | (~(-30977))));
            int iUU4 = qd.UU();
            short s3 = (short) (((~(-2422)) & iUU4) | ((~iUU4) & (-2422)));
            int[] iArr2 = new int["\u001a=w\u0016Ni~4My)".length()];
            Xr xr2 = new Xr("\u001a=w\u0016Ni~4My)");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                int i5 = s4 * s3;
                iArr2[s4] = abstractC0283bUUU2.kj(iBj - ((i5 | s2) & ((~i5) | (~s2))));
                int i6 = 1;
                while (i6 != 0) {
                    int i7 = s4 ^ i6;
                    i6 = (s4 & i6) << 1;
                    s4 = i7 == true ? 1 : 0;
                }
            }
            String string = jSONObject.getString(new String(iArr2, 0, s4));
            String string2 = jSONObject.getString(C0368kv.BU("\f\n\u0005", (short) (qd.UU() ^ (-5312)), (short) (qd.UU() ^ (-25196))));
            CordovaPreferences cordovaPreferences = this.preferences;
            int iUU5 = qd.UU();
            String string3 = cordovaPreferences.getString(QS.PU("conjlNjc", (short) (((~(-14715)) & iUU5) | ((~iUU5) & (-14715)))), null);
            if (string3 == null || string2.equals(string3) || this.appView == null) {
                runOnUiThread(new AnonymousClass3(i4 != -2, this, string, string2));
            } else {
                runOnUiThread(new AnonymousClass2(this, string3));
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        CordovaWebView cordovaWebView = this.appView;
        if (cordovaWebView != null) {
            cordovaWebView.onNewIntent(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        CordovaWebView cordovaWebView = this.appView;
        if (cordovaWebView == null) {
            return true;
        }
        PluginManager pluginManager = cordovaWebView.getPluginManager();
        int iUU = Xe.UU();
        pluginManager.postMessage(LX.pU("\u0005E3BT\u0006\u0011\u0016Jh\u0006-}N,\u0012+vyR8", (short) ((iUU | (-32291)) & ((~iUU) | (~(-32291)))), (short) (Xe.UU() ^ (-16223))), menuItem);
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        String str = TAG;
        int iUU = ZK.UU();
        short s = (short) ((iUU | 25324) & ((~iUU) | (~25324)));
        int[] iArr = new int["'9NM@@|RGE\u0001CFXN\\P\\b\u0018".length()];
        Xr xr = new Xr("'9NM@@|RGE\u0001CFXN\\P\\b\u0018");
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
            iArr[i] = abstractC0283bUUU.kj(iBj - s2);
            i = (i & 1) + (i | 1);
        }
        LOG.d(str, new String(iArr, 0, i));
        if (this.appView != null) {
            this.appView.handlePause(this.keepRunning || this.cordovaInterface.activityResultCallback != null);
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        CordovaWebView cordovaWebView = this.appView;
        if (cordovaWebView == null) {
            return true;
        }
        PluginManager pluginManager = cordovaWebView.getPluginManager();
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-24828)) & ((~iUU) | (~(-24828))));
        int iUU2 = Xe.UU();
        pluginManager.postMessage(ServiceConnectionC0361kT.XU("\r\ro\u0013\u0007\u0013\u0005\u0017\u000bu\u0018\u001d\u0013\u001a\u001a z\u0014\u001e&", s, (short) ((iUU2 | (-10065)) & ((~iUU2) | (~(-10065))))), menu);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    public void onReceivedError(int i, String str, String str2) {
        CordovaPreferences cordovaPreferences = this.preferences;
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-8202)) & ((~iUU) | (~(-8202))));
        int iUU2 = Xe.UU();
        short s2 = (short) (((~(-11604)) & iUU2) | ((~iUU2) & (-11604)));
        int[] iArr = new int["b}\\=\u001fgQi".length()];
        Xr xr = new Xr("b}\\=\u001fgQi");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj(((s3 * s2) ^ s) + abstractC0283bUUU.bj(iHm));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String string = cordovaPreferences.getString(new String(iArr, 0, s3), null);
        if (string == null || str2.equals(string) || this.appView == null) {
            runOnUiThread(new AnonymousClass3(i != -2, this, str, str2));
        } else {
            runOnUiThread(new AnonymousClass2(this, string));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Pair<CordovaPlugin, Integer> pair;
        super.onRequestPermissionsResult(i, strArr, iArr);
        try {
            CallbackMap callbackMap = this.cordovaInterface.permissionResultCallbacks;
            synchronized (callbackMap) {
                pair = callbackMap.callbacks.get(i);
                callbackMap.callbacks.remove(i);
            }
            if (pair != null) {
                ((CordovaPlugin) pair.first).onRequestPermissionResult(((Integer) pair.second).intValue(), strArr, iArr);
            }
        } catch (JSONException e) {
            String str = TAG;
            int iUU = qd.UU();
            LOG.d(str, C0520zr.VU("}@h\u0005RI\u0016m>SHn?~>N\u001b8L\u001f\\\u0011ah_e\b6!(cJ6\r\u000b\u000fpG\u0001B4)na\n7C,1\bOr_kr\u000e\u001f6e", (short) ((iUU | (-4177)) & ((~iUU) | (~(-4177))))));
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LOG.d(TAG, ServiceConnectionC0361kT.gU("(:GH?64nB51j+,<0<.8<o", (short) (C0478xe.UU() ^ (-24358))));
        if (this.appView == null) {
            return;
        }
        if (!getWindow().getDecorView().hasFocus()) {
            getWindow().getDecorView().requestFocus();
        }
        this.appView.handleResume(this.keepRunning);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        Bundle bundleOnSaveInstanceState;
        CordovaInterfaceImpl cordovaInterfaceImpl = this.cordovaInterface;
        CordovaPlugin cordovaPlugin = cordovaInterfaceImpl.activityResultCallback;
        if (cordovaPlugin != null) {
            String serviceName = cordovaPlugin.getServiceName();
            short sUU = (short) (ZK.UU() ^ 5233);
            int[] iArr = new int["85?>3129 1=@2+,".length()];
            Xr xr = new Xr("85?>3129 1=@2+,");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = sUU;
                int i = sUU;
                while (i != 0) {
                    int i2 = s2 ^ i;
                    i = (s2 & i) << 1;
                    s2 = i2 == true ? 1 : 0;
                }
                int i3 = s2 + s;
                while (iBj != 0) {
                    int i4 = i3 ^ iBj;
                    iBj = (i3 & iBj) << 1;
                    i3 = i4;
                }
                iArr[s] = abstractC0283bUUU.kj(i3);
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = s ^ i5;
                    i5 = (s & i5) << 1;
                    s = i6 == true ? 1 : 0;
                }
            }
            bundle.putString(new String(iArr, 0, s), serviceName);
        }
        PluginManager pluginManager = cordovaInterfaceImpl.pluginManager;
        if (pluginManager != null) {
            int iUU = ZK.UU();
            short s3 = (short) ((iUU | 21783) & ((~iUU) | (~21783)));
            int[] iArr2 = new int["94@1.2".length()];
            Xr xr2 = new Xr("94@1.2");
            int i7 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i8 = ((~i7) & s3) | ((~s3) & i7);
                iArr2[i7] = abstractC0283bUUU2.kj((i8 & iBj2) + (i8 | iBj2));
                i7++;
            }
            String str = new String(iArr2, 0, i7);
            Bundle bundle2 = new Bundle();
            synchronized (pluginManager.pluginMap) {
                for (CordovaPlugin cordovaPlugin2 : pluginManager.pluginMap.values()) {
                    if (cordovaPlugin2 != null && (bundleOnSaveInstanceState = cordovaPlugin2.onSaveInstanceState()) != null) {
                        bundle2.putBundle(cordovaPlugin2.getServiceName(), bundleOnSaveInstanceState);
                    }
                }
            }
            bundle.putBundle(str, bundle2);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        String str = TAG;
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-30436)) & ((~iUU) | (~(-30436))));
        int iUU2 = Bf.UU();
        short s2 = (short) ((iUU2 | (-3632)) & ((~iUU2) | (~(-3632))));
        int[] iArr = new int["MmYijZX\u0013fYU\u000fOP`T`R\\`\u0014".length()];
        Xr xr = new Xr("MmYijZX\u0013fYU\u000fOP`T`R\\`\u0014");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((((s & i) + (s | i)) + abstractC0283bUUU.bj(iHm)) - s2);
            i++;
        }
        LOG.d(str, new String(iArr, 0, i));
        CordovaWebView cordovaWebView = this.appView;
        if (cordovaWebView == null) {
            return;
        }
        cordovaWebView.handleStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        String str = TAG;
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-26632)) & ((~iUU) | (~(-26632))));
        int[] iArr = new int["=_[]^TT\u0011f[Y\u0015WZlbpdpv,".length()];
        Xr xr = new Xr("=_[]^TT\u0011f[Y\u0015WZlbpdpv,");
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
            iArr[i] = abstractC0283bUUU.kj(iBj - ((s2 + s) + i));
            i = (i & 1) + (i | 1);
        }
        LOG.d(str, new String(iArr, 0, i));
        CordovaWebView cordovaWebView = this.appView;
        if (cordovaWebView == null) {
            return;
        }
        cordovaWebView.handleStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.immersiveMode) {
            setImmersiveUiVisibility();
        }
    }

    protected void setImmersiveUiVisibility() {
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        this.cordovaInterface.setActivityResultRequestCode(i);
        super.startActivityForResult(intent, i, bundle);
    }
}
