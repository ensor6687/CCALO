package org.apache.cordova.nativestorage;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Collection;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.json.JSONArray;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.KZ;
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
public class NativeStorage extends CordovaPlugin {
    public static final String PREFS_NAME;
    public static final String TAG;
    private SharedPreferences.Editor editor;
    private SharedPreferences sharedPref;

    /* renamed from: -$$Nest$mrefreshBarcode, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2142$$Nest$mrefreshBarcode(NativeStorage nativeStorage) {
        Intent intent = new Intent(nativeStorage.f221cordova.getActivity(), (Class<?>) KZ.class);
        short sUU = (short) (Xe.UU() ^ (-16991));
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-21760)) & ((~iUU) | (~(-21760))));
        int[] iArr = new int["\f\u0018\r\u001a\u0016\u000f\tQ\u0004\u0012\u0011\u0017\b\u0002\u0004\u0001\u000fGyz\u000b~\u0004\u0002@R`_eVPRO]g\\VIEWG".length()];
        Xr xr = new Xr("\f\u0018\r\u001a\u0016\u000f\tQ\u0004\u0012\u0011\u0017\b\u0002\u0004\u0001\u000fGyz\u000b~\u0004\u0002@R`_eVPRO]g\\VIEWG");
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
            int i4 = s2 + iBj;
            iArr[i] = abstractC0283bUUU.kj((i4 & s) + (i4 | s));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i ^ i5;
                i5 = (i & i5) << 1;
                i = i6;
            }
        }
        intent.setAction(new String(iArr, 0, i));
        int[] appWidgetIds = AppWidgetManager.getInstance(nativeStorage.f221cordova.getActivity()).getAppWidgetIds(new ComponentName(nativeStorage.f221cordova.getActivity(), (Class<?>) KZ.class));
        int iUU2 = KK.UU();
        intent.putExtra(C0470xS.bU("y\n\u000br\u0006\u0002\u0006\u0005\u0015j\u0007\u0017", (short) ((iUU2 | (-14679)) & ((~iUU2) | (~(-14679))))), appWidgetIds);
        nativeStorage.f221cordova.getActivity().sendBroadcast(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    static {
        int iUU = ZK.UU();
        int i = ((~(-1610557580)) & 1032727537) | ((~1032727537) & (-1610557580));
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int i3 = (1015381649 | (-1015378086)) & ((~1015381649) | (~(-1015378086)));
        int iUU2 = Bf.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int iUU3 = Bf.UU();
        TAG = XW.jU("DA]J D+\u0003SR$o\u000e\u0002", s, (short) (((~i3) & iUU3) | ((~iUU3) & i3)));
        short sUU = (short) (Xe.UU() ^ ((1121500557 | (-1121500819)) & ((~1121500557) | (~(-1121500819)))));
        int[] iArr = new int["q\u0002rr\u0001\u0013)\u001d-\u001b\f,*,\u001e#$".length()];
        Xr xr = new Xr("q\u0002rr\u0001\u0013)\u001d-\u001b\f,*,\u001e#$");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | s2) & ((~sUU) | (~s2))));
            s2 = (s2 & 1) + (s2 | 1);
        }
        PREFS_NAME = new String(iArr, 0, s2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    private void refreshBarcode() {
        Intent intent = new Intent(this.f221cordova.getActivity(), (Class<?>) KZ.class);
        short sUU = (short) (C0333iU.UU() ^ 4347);
        int iUU = C0333iU.UU();
        short s = (short) (((~17071) & iUU) | ((~iUU) & 17071));
        int[] iArr = new int["Gh\u0014Hv&%$\u0019>s`b\u0013[o \u000fV\u001e`kW\bk4xz7^}2\u0016;{3Bkm3i".length()];
        Xr xr = new Xr("Gh\u0014Hv&%$\u0019>s`b\u0013[o \u000fV\u001e`kW\bk4xz7^}2\u0016;{3Bkm3i");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = i * s;
            iArr[i] = abstractC0283bUUU.kj(iBj - ((i2 | sUU) & ((~i2) | (~sUU))));
            i++;
        }
        intent.setAction(new String(iArr, 0, i));
        int[] appWidgetIds = AppWidgetManager.getInstance(this.f221cordova.getActivity()).getAppWidgetIds(new ComponentName(this.f221cordova.getActivity(), (Class<?>) KZ.class));
        int iUU2 = Xe.UU();
        short s2 = (short) (((~(-19562)) & iUU2) | ((~iUU2) & (-19562)));
        short sUU2 = (short) (Xe.UU() ^ (-3411));
        int[] iArr2 = new int["\f\u001c\u001d\u0005\u0018\u0014\u0018\u0017'|\u0019)".length()];
        Xr xr2 = new Xr("\f\u001c\u001d\u0005\u0018\u0014\u0018\u0017'|\u0019)");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s3] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((s2 & s3) + (s2 | s3))) - sUU2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        intent.putExtra(new String(iArr2, 0, s3), appWidgetIds);
        this.f221cordova.getActivity().sendBroadcast(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v156, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, final JSONArray jSONArray, final CallbackContext callbackContext) throws JSONException {
        int iUU = C0333iU.UU();
        short s = (short) (((~12051) & iUU) | ((~iUU) & 12051));
        int[] iArr = new int["^PWX^L".length()];
        Xr xr = new Xr("^PWX^L");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i2 = (s & s) + (s | s) + s;
            iArr[i] = abstractC0283bUUU.kj((i2 & i) + (i2 | i) + abstractC0283bUUU.bj(iHm));
            i++;
        }
        if (new String(iArr, 0, i).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v17, types: [int] */
                /* JADX WARN: Type inference failed for: r0v25, types: [int] */
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        String string = jSONArray.getString(0);
                        NativeStorage.this.editor.remove(string);
                        boolean zCommit = NativeStorage.this.editor.commit();
                        if (QS.PU("QU\\TMFG", (short) (Xe.UU() ^ (-19086))).equals(string)) {
                            NativeStorage.m2142$$Nest$mrefreshBarcode(NativeStorage.this);
                        }
                        if (zCommit) {
                            callbackContext.success();
                        } else {
                            callbackContext.error(Lq.xU("i/%\u000f%I 'O8G\u0010NIS,\u001bg\nZt5F", (short) (qd.UU() ^ (-5829))));
                        }
                    } catch (Exception e) {
                        short sUU = (short) (Xe.UU() ^ (-128));
                        int iUU2 = Xe.UU();
                        short s2 = (short) ((iUU2 | (-19691)) & ((~iUU2) | (~(-19691))));
                        int[] iArr2 = new int["[=;p\u000f\u0002\u001c\u0002#gZ\u0007*S".length()];
                        Xr xr2 = new Xr("[=;p\u000f\u0002\u001c\u0002#gZ\u0007*S");
                        short s3 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                            int i3 = s3 * s2;
                            int i4 = sUU;
                            while (i4 != 0) {
                                int i5 = i3 ^ i4;
                                i4 = (i3 & i4) << 1;
                                i3 = i5;
                            }
                            iArr2[s3] = abstractC0283bUUU2.kj(iBj - ((s4 | i3) & ((~s4) | (~i3))));
                            s3 = (s3 & 1) + (s3 | 1);
                        }
                        new String(iArr2, 0, s3);
                        int iUU3 = C0478xe.UU();
                        short s5 = (short) ((iUU3 | (-29561)) & ((~iUU3) | (~(-29561))));
                        int[] iArr3 = new int["h|\u0006\t\u0011\u0005\u000b\u0005>\u0006\u0002\u000b\u000f\t\tE`".length()];
                        Xr xr3 = new Xr("h|\u0006\t\u0011\u0005\u000b\u0005>\u0006\u0002\u000b\u000f\t\tE`");
                        short s6 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            iArr3[s6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (s5 + s6));
                            s6 = (s6 & 1) + (s6 | 1);
                        }
                        new String(iArr3, 0, s6);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if (Lq.xU("7\u0012\r0a", (short) (Xe.UU() ^ (-30546))).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        NativeStorage.this.editor.clear();
                        if (NativeStorage.this.editor.commit()) {
                            callbackContext.success();
                        } else {
                            CallbackContext callbackContext2 = callbackContext;
                            int iUU2 = GZ.UU();
                            short s2 = (short) ((iUU2 | 14402) & ((~iUU2) | (~14402)));
                            int iUU3 = GZ.UU();
                            short s3 = (short) ((iUU3 | 13513) & ((~iUU3) | (~13513)));
                            int[] iArr2 = new int["1[URd\u0013ce[iYmcjj\u001dd`imgg".length()];
                            Xr xr2 = new Xr("1[URd\u0013ce[iYmcjj\u001dd`imgg");
                            int i3 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                int iBj = abstractC0283bUUU2.bj(iHm2);
                                short s4 = s2;
                                int i4 = i3;
                                while (i4 != 0) {
                                    int i5 = s4 ^ i4;
                                    i4 = (s4 & i4) << 1;
                                    s4 = i5 == true ? 1 : 0;
                                }
                                iArr2[i3] = abstractC0283bUUU2.kj((iBj - s4) + s3);
                                int i6 = 1;
                                while (i6 != 0) {
                                    int i7 = i3 ^ i6;
                                    i6 = (i3 & i6) << 1;
                                    i3 = i7;
                                }
                            }
                            callbackContext2.error(new String(iArr2, 0, i3));
                        }
                    } catch (Exception e) {
                        int iUU4 = GZ.UU();
                        short s5 = (short) (((~18727) & iUU4) | ((~iUU4) & 18727));
                        short sUU = (short) (GZ.UU() ^ 29588);
                        int[] iArr3 = new int["[8@YZ&\u0015,\u0002YPc^8".length()];
                        Xr xr3 = new Xr("[8@YZ&\u0015,\u0002YPc^8");
                        short s6 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            int i8 = (s6 * sUU) ^ s5;
                            while (iBj2 != 0) {
                                int i9 = i8 ^ iBj2;
                                iBj2 = (i8 & iBj2) << 1;
                                i8 = i9;
                            }
                            iArr3[s6] = abstractC0283bUUU3.kj(i8);
                            int i10 = 1;
                            while (i10 != 0) {
                                int i11 = s6 ^ i10;
                                i10 = (s6 & i10) << 1;
                                s6 = i11 == true ? 1 : 0;
                            }
                        }
                        new String(iArr3, 0, s6);
                        int iUU5 = C0478xe.UU();
                        C0520zr.VU("oCj\u0017\u007f!Jsd\u001c\u0011\u00036-$B\u0003", (short) ((iUU5 | (-7846)) & ((~iUU5) | (~(-7846)))));
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        short sUU = (short) (GZ.UU() ^ 24880);
        int iUU2 = GZ.UU();
        if (LX.pU("C\u0017Yqa \u001cx\u00042", sUU, (short) (((~22641) & iUU2) | ((~iUU2) & 22641))).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.3
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v33, types: [int] */
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        String string = jSONArray.getString(0);
                        Boolean boolValueOf = Boolean.valueOf(jSONArray.getBoolean(1));
                        NativeStorage.this.editor.putBoolean(string, boolValueOf.booleanValue());
                        if (NativeStorage.this.editor.commit()) {
                            callbackContext.success(String.valueOf(boolValueOf));
                        } else {
                            CallbackContext callbackContext2 = callbackContext;
                            int iUU3 = ZK.UU();
                            short s2 = (short) (((~28386) & iUU3) | ((~iUU3) & 28386));
                            int[] iArr2 = new int["z\u0015\u000b\u0015\u0005>\u0004}\u0005\u0007~|".length()];
                            Xr xr2 = new Xr("z\u0015\u000b\u0015\u0005>\u0004}\u0005\u0007~|");
                            short s3 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                int iBj = abstractC0283bUUU2.bj(iHm2);
                                int i3 = (s2 & s3) + (s2 | s3);
                                while (iBj != 0) {
                                    int i4 = i3 ^ iBj;
                                    iBj = (i3 & iBj) << 1;
                                    i3 = i4;
                                }
                                iArr2[s3] = abstractC0283bUUU2.kj(i3);
                                s3 = (s3 & 1) + (s3 | 1);
                            }
                            callbackContext2.error(new String(iArr2, 0, s3));
                        }
                    } catch (Exception e) {
                        int iUU4 = C0333iU.UU();
                        C0317gZ.KU("FXj^jX\u0012Dd^`NSP", (short) ((iUU4 | 29461) & ((~iUU4) | (~29461))));
                        short sUU2 = (short) (C0478xe.UU() ^ (-16092));
                        int[] iArr3 = new int["\u001dCC\u00128971&4f.\"+/)!]x".length()];
                        Xr xr3 = new Xr("\u001dCC\u00128971&4f.\"+/)!]x");
                        short s4 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            int i5 = (sUU2 | s4) & ((~sUU2) | (~s4));
                            while (iBj2 != 0) {
                                int i6 = i5 ^ iBj2;
                                iBj2 = (i5 & iBj2) << 1;
                                i5 = i6;
                            }
                            iArr3[s4] = abstractC0283bUUU3.kj(i5);
                            int i7 = 1;
                            while (i7 != 0) {
                                int i8 = s4 ^ i7;
                                i7 = (s4 & i7) << 1;
                                s4 = i8 == true ? 1 : 0;
                            }
                        }
                        new String(iArr3, 0, s4);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        if (C0470xS.UU("~}\u000e\\\u000b\f\n\u0004\u0001\u000f", (short) (Bf.UU() ^ (-10575))).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.4
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        callbackContext.success(String.valueOf(Boolean.valueOf(NativeStorage.this.sharedPref.getBoolean(jSONArray.getString(0), false))));
                    } catch (Exception e) {
                        int iUU3 = KK.UU();
                        short s2 = (short) (((~(-21321)) & iUU3) | ((~iUU3) & (-21321)));
                        int iUU4 = KK.UU();
                        short s3 = (short) ((iUU4 | (-6261)) & ((~iUU4) | (~(-6261))));
                        int[] iArr2 = new int["ASeYeS\r?_Y[INK".length()];
                        Xr xr2 = new Xr("ASeYeS\r?_Y[INK");
                        int i3 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            short s4 = s2;
                            int i4 = i3;
                            while (i4 != 0) {
                                int i5 = s4 ^ i4;
                                i4 = (s4 & i4) << 1;
                                s4 = i5 == true ? 1 : 0;
                            }
                            while (iBj != 0) {
                                int i6 = s4 ^ iBj;
                                iBj = (s4 & iBj) << 1;
                                s4 = i6 == true ? 1 : 0;
                            }
                            iArr2[i3] = abstractC0283bUUU2.kj(s4 - s3);
                            i3++;
                        }
                        new String(iArr2, 0, i3);
                        int iUU5 = C0478xe.UU();
                        C0470xS.kU("h\u000f\u000f]\f\r\u000b\u0005\u0002\u0010B\n\u0006\u000f\u0013\r\rId", (short) ((iUU5 | (-24514)) & ((~iUU5) | (~(-24514)))));
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        short sUU2 = (short) (GZ.UU() ^ 31866);
        int iUU3 = GZ.UU();
        short s2 = (short) (((~3427) & iUU3) | ((~iUU3) & 3427));
        int[] iArr2 = new int["\u0017\u001d\u001dr\u0019 ".length()];
        Xr xr2 = new Xr("\u0017\u001d\u001dr\u0019 ");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s3] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((sUU2 & s3) + (sUU2 | s3))) + s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        if (new String(iArr2, 0, s3).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.5
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v39, types: [int] */
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        String string = jSONArray.getString(0);
                        int i3 = jSONArray.getInt(1);
                        NativeStorage.this.editor.putInt(string, i3);
                        if (NativeStorage.this.editor.commit()) {
                            callbackContext.success(i3);
                        } else {
                            CallbackContext callbackContext2 = callbackContext;
                            short sUU3 = (short) (C0478xe.UU() ^ (-896));
                            int iUU4 = C0478xe.UU();
                            short s4 = (short) (((~(-7121)) & iUU4) | ((~iUU4) & (-7121)));
                            int[] iArr3 = new int["m\b}\bw1vpwyqo".length()];
                            Xr xr3 = new Xr("m\b}\bw1vpwyqo");
                            short s5 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                int iBj = abstractC0283bUUU3.bj(iHm3);
                                int i4 = sUU3 + s5;
                                while (iBj != 0) {
                                    int i5 = i4 ^ iBj;
                                    iBj = (i4 & iBj) << 1;
                                    i4 = i5;
                                }
                                iArr3[s5] = abstractC0283bUUU3.kj((i4 & s4) + (i4 | s4));
                                s5 = (s5 & 1) + (s5 | 1);
                            }
                            callbackContext2.error(new String(iArr3, 0, s5));
                        }
                    } catch (Exception e) {
                        int iUU5 = C0333iU.UU();
                        short s6 = (short) (((~14665) & iUU5) | ((~iUU5) & 14665));
                        int[] iArr4 = new int["Sg{q\u007fo+_\u0002}\u0002qxw".length()];
                        Xr xr4 = new Xr("Sg{q\u007fo+_\u0002}\u0002qxw");
                        int i6 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj2 = abstractC0283bUUU4.bj(iHm4);
                            int i7 = (s6 & s6) + (s6 | s6);
                            int i8 = i6;
                            while (i8 != 0) {
                                int i9 = i7 ^ i8;
                                i8 = (i7 & i8) << 1;
                                i7 = i9;
                            }
                            iArr4[i6] = abstractC0283bUUU4.kj(iBj2 - i7);
                            i6++;
                        }
                        new String(iArr4, 0, i6);
                        short sUU4 = (short) (C0333iU.UU() ^ 21761);
                        int iUU6 = C0333iU.UU();
                        XW.jU("gR\u0015\"'PuXh\u0007\u001cqvMM", sUU4, (short) ((iUU6 | 22887) & ((~iUU6) | (~22887))));
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        int iUU4 = qd.UU();
        short s4 = (short) ((iUU4 | (-18971)) & ((~iUU4) | (~(-18971))));
        short sUU3 = (short) (qd.UU() ^ (-6669));
        int[] iArr3 = new int["y.4\fH\u0001".length()];
        Xr xr3 = new Xr("y.4\fH\u0001");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj = abstractC0283bUUU3.bj(iHm3);
            int i3 = s5 * sUU3;
            iArr3[s5] = abstractC0283bUUU3.kj(((i3 | s4) & ((~i3) | (~s4))) + iBj);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s5 ^ i4;
                i4 = (s5 & i4) << 1;
                s5 = i5 == true ? 1 : 0;
            }
        }
        if (new String(iArr3, 0, s5).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.6
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        callbackContext.success(NativeStorage.this.sharedPref.getInt(jSONArray.getString(0), -1));
                    } catch (Exception e) {
                        int iUU5 = qd.UU();
                        uq.vU("\u0006\u001a.$*\u001aU\n$ $\u0014\u0013\u0012", (short) ((iUU5 | (-31999)) & ((~iUU5) | (~(-31999)))));
                        int iUU6 = ZK.UU();
                        short s6 = (short) ((iUU6 | 18375) & ((~iUU6) | (~18375)));
                        int iUU7 = ZK.UU();
                        LK.qU("\u0011d%kC9\u001aR\u007f{0\u001fP{\u0007", s6, (short) ((iUU7 | 1597) & ((~iUU7) | (~1597))));
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        int iUU5 = C0478xe.UU();
        if (C0520zr.VU("2pa\rhJOh/", (short) (((~(-15824)) & iUU5) | ((~iUU5) & (-15824)))).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.7
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        String string = jSONArray.getString(0);
                        float f = (float) jSONArray.getDouble(1);
                        NativeStorage.this.editor.putFloat(string, f);
                        if (NativeStorage.this.editor.commit()) {
                            callbackContext.success(Float.toString(f));
                        } else {
                            CallbackContext callbackContext2 = callbackContext;
                            int iUU6 = C0333iU.UU();
                            short s6 = (short) ((iUU6 | 4244) & ((~iUU6) | (~4244)));
                            int iUU7 = C0333iU.UU();
                            callbackContext2.error(C0368kv.BU("\u00140(4&a)%.2,,", s6, (short) ((iUU7 | 29067) & ((~iUU7) | (~29067)))));
                        }
                    } catch (Exception e) {
                        int iUU8 = GZ.UU();
                        short s7 = (short) ((iUU8 | 7395) & ((~iUU8) | (~7395)));
                        int[] iArr4 = new int["\f\u001e0$0\u001eW\n*$&\u0014\u0019\u0016".length()];
                        Xr xr4 = new Xr("\f\u001e0$0\u001eW\n*$&\u0014\u0019\u0016");
                        int i6 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj2 = abstractC0283bUUU4.bj(iHm4);
                            short s8 = s7;
                            int i7 = s7;
                            while (i7 != 0) {
                                int i8 = s8 ^ i7;
                                i7 = (s8 & i7) << 1;
                                s8 = i8 == true ? 1 : 0;
                            }
                            int i9 = (s8 & s7) + (s8 | s7);
                            int i10 = (i9 & i6) + (i9 | i6);
                            while (iBj2 != 0) {
                                int i11 = i10 ^ iBj2;
                                iBj2 = (i10 & iBj2) << 1;
                                i10 = i11;
                            }
                            iArr4[i6] = abstractC0283bUUU4.kj(i10);
                            i6++;
                        }
                        new String(iArr4, 0, i6);
                        int iUU9 = KK.UU();
                        short s9 = (short) (((~(-26626)) & iUU9) | ((~iUU9) & (-26626)));
                        int[] iArr5 = new int["L*YH8p<A\u0014\u001c\u001b;ij[2\n".length()];
                        Xr xr5 = new Xr("L*YH8p<A\u0014\u001c\u001b;ij[2\n");
                        int i12 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj3 = abstractC0283bUUU5.bj(iHm5);
                            short s10 = C0495yd.UU[i12 % C0495yd.UU.length];
                            int i13 = (s9 & s9) + (s9 | s9);
                            int i14 = (i13 & i12) + (i13 | i12);
                            int i15 = (s10 | i14) & ((~s10) | (~i14));
                            while (iBj3 != 0) {
                                int i16 = i15 ^ iBj3;
                                iBj3 = (i15 & iBj3) << 1;
                                i15 = i16;
                            }
                            iArr5[i12] = abstractC0283bUUU5.kj(i15);
                            i12++;
                        }
                        new String(iArr5, 0, i12);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        int iUU6 = C0333iU.UU();
        short s6 = (short) ((iUU6 | 7271) & ((~iUU6) | (~7271)));
        int[] iArr4 = new int["\u0005\u0002\u0010^\t\u000ey\u0003z".length()];
        Xr xr4 = new Xr("\u0005\u0002\u0010^\t\u000ey\u0003z");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4);
            int i6 = s6 + s7;
            iArr4[s7] = abstractC0283bUUU4.kj((i6 & iBj2) + (i6 | iBj2));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s7 ^ i7;
                i7 = (s7 & i7) << 1;
                s7 = i8 == true ? 1 : 0;
            }
        }
        if (new String(iArr4, 0, s7).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.8
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        callbackContext.success(Float.toString(NativeStorage.this.sharedPref.getFloat(jSONArray.getString(0), -1.0f)));
                    } catch (Exception e) {
                        short sUU4 = (short) (Bf.UU() ^ (-23397));
                        short sUU5 = (short) (Bf.UU() ^ (-17319));
                        int[] iArr5 = new int["!osif\u0014t\u0019\u0010L ('4".length()];
                        Xr xr5 = new Xr("!osif\u0014t\u0019\u0010L ('4");
                        int i9 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj3 = abstractC0283bUUU5.bj(iHm5);
                            short s8 = C0495yd.UU[i9 % C0495yd.UU.length];
                            int i10 = i9 * sUU5;
                            int i11 = sUU4;
                            while (i11 != 0) {
                                int i12 = i10 ^ i11;
                                i11 = (i10 & i11) << 1;
                                i10 = i12;
                            }
                            iArr5[i9] = abstractC0283bUUU5.kj(iBj3 - (((~i10) & s8) | ((~s8) & i10)));
                            i9++;
                        }
                        new String(iArr5, 0, i9);
                        short sUU6 = (short) (KK.UU() ^ (-8096));
                        int[] iArr6 = new int["Ts\u0004V}\u0002t\t5|x\u0002\u0006\u007f\u007f<W".length()];
                        Xr xr6 = new Xr("Ts\u0004V}\u0002t\t5|x\u0002\u0006\u007f\u007f<W");
                        int i13 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj4 = abstractC0283bUUU6.bj(iHm6);
                            short s9 = sUU6;
                            int i14 = i13;
                            while (i14 != 0) {
                                int i15 = s9 ^ i14;
                                i14 = (s9 & i14) << 1;
                                s9 = i15 == true ? 1 : 0;
                            }
                            iArr6[i13] = abstractC0283bUUU6.kj(iBj4 - s9);
                            i13++;
                        }
                        new String(iArr6, 0, i13);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        short sUU4 = (short) (ZK.UU() ^ 29747);
        int[] iArr5 = new int["=A?\u001d=:04,".length()];
        Xr xr5 = new Xr("=A?\u001d=:04,");
        int i9 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i10 = (sUU4 & sUU4) + (sUU4 | sUU4) + i9;
            while (iBj3 != 0) {
                int i11 = i10 ^ iBj3;
                iBj3 = (i10 & iBj3) << 1;
                i10 = i11;
            }
            iArr5[i9] = abstractC0283bUUU5.kj(i10);
            i9 = (i9 & 1) + (i9 | 1);
        }
        if (new String(iArr5, 0, i9).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.9
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v26, types: [int] */
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        String string = jSONArray.getString(0);
                        String string2 = jSONArray.getString(1);
                        NativeStorage.this.editor.putString(string, string2);
                        boolean zCommit = NativeStorage.this.editor.commit();
                        short sUU5 = (short) (KK.UU() ^ (-8336));
                        int iUU7 = KK.UU();
                        short s8 = (short) (((~(-16300)) & iUU7) | ((~iUU7) & (-16300)));
                        int[] iArr6 = new int["[ajd_Z]".length()];
                        Xr xr6 = new Xr("[ajd_Z]");
                        int i12 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj4 = abstractC0283bUUU6.bj(iHm6);
                            short s9 = sUU5;
                            int i13 = i12;
                            while (i13 != 0) {
                                int i14 = s9 ^ i13;
                                i13 = (s9 & i13) << 1;
                                s9 = i14 == true ? 1 : 0;
                            }
                            iArr6[i12] = abstractC0283bUUU6.kj((iBj4 - s9) + s8);
                            i12 = (i12 & 1) + (i12 | 1);
                        }
                        if (new String(iArr6, 0, i12).equals(string)) {
                            NativeStorage.m2142$$Nest$mrefreshBarcode(NativeStorage.this);
                        }
                        if (zCommit) {
                            callbackContext.success(string2);
                            return;
                        }
                        CallbackContext callbackContext2 = callbackContext;
                        int iUU8 = Xe.UU();
                        callbackContext2.error(TL.JU("E'ETlmXZ\u0007Pp{", (short) ((iUU8 | (-1020)) & ((~iUU8) | (~(-1020)))), (short) (Xe.UU() ^ (-31151))));
                    } catch (Exception e) {
                        int iUU9 = KK.UU();
                        short s10 = (short) ((iUU9 | (-24782)) & ((~iUU9) | (~(-24782))));
                        int[] iArr7 = new int["$p0>a$T-\u0004loBy{".length()];
                        Xr xr7 = new Xr("$p0>a$T-\u0004loBy{");
                        short s11 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            int iBj5 = abstractC0283bUUU7.bj(iHm7);
                            short s12 = C0495yd.UU[s11 % C0495yd.UU.length];
                            int i15 = s10 + s11;
                            iArr7[s11] = abstractC0283bUUU7.kj(iBj5 - ((s12 | i15) & ((~s12) | (~i15))));
                            s11 = (s11 & 1) + (s11 | 1);
                        }
                        new String(iArr7, 0, s11);
                        short sUU6 = (short) (Xe.UU() ^ (-21670));
                        int[] iArr8 = new int["\u001264\u00122/%)!X\u001e\u0018\u001f!\u0019\u0017Qj".length()];
                        Xr xr8 = new Xr("\u001264\u00122/%)!X\u001e\u0018\u001f!\u0019\u0017Qj");
                        int i16 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            int iBj6 = abstractC0283bUUU8.bj(iHm8);
                            short s13 = sUU6;
                            int i17 = i16;
                            while (i17 != 0) {
                                int i18 = s13 ^ i17;
                                i17 = (s13 & i17) << 1;
                                s13 = i18 == true ? 1 : 0;
                            }
                            iArr8[i16] = abstractC0283bUUU8.kj((s13 & iBj6) + (s13 | iBj6));
                            i16 = (i16 & 1) + (i16 | 1);
                        }
                        new String(iArr8, 0, i16);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        int iUU7 = C0478xe.UU();
        if (C0300eb.QU("#\".\u000e43'-+", (short) (((~(-2726)) & iUU7) | ((~iUU7) & (-2726)))).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.10
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        String string = jSONArray.getString(0);
                        SharedPreferences sharedPreferences = NativeStorage.this.sharedPref;
                        short sUU5 = (short) (GZ.UU() ^ 12905);
                        int iUU8 = GZ.UU();
                        short s8 = (short) ((iUU8 | 6055) & ((~iUU8) | (~6055)));
                        int[] iArr6 = new int["B\u0003rs".length()];
                        Xr xr6 = new Xr("B\u0003rs");
                        short s9 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj4 = abstractC0283bUUU6.bj(iHm6);
                            short s10 = C0495yd.UU[s9 % C0495yd.UU.length];
                            int i12 = s9 * s8;
                            int i13 = sUU5;
                            while (i13 != 0) {
                                int i14 = i12 ^ i13;
                                i13 = (i12 & i13) << 1;
                                i12 = i14;
                            }
                            iArr6[s9] = abstractC0283bUUU6.kj(iBj4 - (((~i12) & s10) | ((~s10) & i12)));
                            int i15 = 1;
                            while (i15 != 0) {
                                int i16 = s9 ^ i15;
                                i15 = (s9 & i15) << 1;
                                s9 = i16 == true ? 1 : 0;
                            }
                        }
                        callbackContext.success(sharedPreferences.getString(string, new String(iArr6, 0, s9)));
                    } catch (Exception e) {
                        int iUU9 = C0333iU.UU();
                        short s11 = (short) (((~16899) & iUU9) | ((~iUU9) & 16899));
                        int[] iArr7 = new int["+?SIWG\u00037YUYIPO".length()];
                        Xr xr7 = new Xr("+?SIWG\u00037YUYIPO");
                        int i17 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            iArr7[i17] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - (s11 + i17));
                            i17++;
                        }
                        new String(iArr7, 0, i17);
                        short sUU6 = (short) (C0333iU.UU() ^ 12381);
                        int iUU10 = C0333iU.UU();
                        ServiceConnectionC0361kT.XU("%DT4VUMSM\u0007NJSWQQ\u000e)", sUU6, (short) ((iUU10 | 27339) & ((~iUU10) | (~27339))));
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        int iUU8 = GZ.UU();
        if (C0290cX.uU("N?M!K;B", (short) ((iUU8 | 11307) & ((~iUU8) | (~11307))), (short) (GZ.UU() ^ 15827)).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.11
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        String string = jSONArray.getString(0);
                        String string2 = jSONArray.getString(1);
                        NativeStorage.this.editor.putString(string, string2);
                        if (NativeStorage.this.editor.commit()) {
                            callbackContext.success(string2);
                        } else {
                            callbackContext.error(1);
                        }
                    } catch (Exception e) {
                        int iUU9 = C0478xe.UU();
                        TL.JU("Tm\u0013,-L\rR\u0006'\u001a-G7", (short) (((~(-8625)) & iUU9) | ((~iUU9) & (-8625))), (short) (C0478xe.UU() ^ (-670)));
                        int iUU10 = Bf.UU();
                        short s8 = (short) ((iUU10 | (-26719)) & ((~iUU10) | (~(-26719))));
                        int[] iArr6 = new int["}@+Y\"^\u0015D<".length()];
                        Xr xr6 = new Xr("}@+Y\"^\u0015D<");
                        short s9 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj4 = abstractC0283bUUU6.bj(iHm6);
                            short s10 = C0495yd.UU[s9 % C0495yd.UU.length];
                            int i12 = (s8 & s9) + (s8 | s9);
                            iArr6[s9] = abstractC0283bUUU6.kj(iBj4 - ((s10 | i12) & ((~s10) | (~i12))));
                            int i13 = 1;
                            while (i13 != 0) {
                                int i14 = s9 ^ i13;
                                i13 = (s9 & i13) << 1;
                                s9 = i14 == true ? 1 : 0;
                            }
                        }
                        new String(iArr6, 0, s9);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        int iUU9 = C0333iU.UU();
        if (C0470xS.kU("\u0010\u0003\u0013h\u0015\u0007\u0010z\u000e\u001a\u000fw\n\u001d\u001e#\u001c \u0013", (short) ((iUU9 | 18199) & ((~iUU9) | (~18199)))).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.12
                /* JADX WARN: Removed duplicated region for block: B:24:0x0092 A[Catch: Exception -> 0x00cd, TryCatch #2 {Exception -> 0x00cd, blocks: (B:3:0x0002, B:4:0x0017, B:22:0x008c, B:24:0x0092, B:26:0x00a7, B:27:0x00ae, B:28:0x00b5, B:30:0x00c9, B:6:0x001d, B:8:0x002b, B:10:0x0039, B:12:0x0047, B:14:0x0055, B:16:0x0063, B:18:0x0071, B:20:0x007f), top: B:41:0x0002, inners: #3, #4, #5, #6, #7, #8, #9 }] */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00b5 A[Catch: Exception -> 0x00cd, TRY_LEAVE, TryCatch #2 {Exception -> 0x00cd, blocks: (B:3:0x0002, B:4:0x0017, B:22:0x008c, B:24:0x0092, B:26:0x00a7, B:27:0x00ae, B:28:0x00b5, B:30:0x00c9, B:6:0x001d, B:8:0x002b, B:10:0x0039, B:12:0x0047, B:14:0x0055, B:16:0x0063, B:18:0x0071, B:20:0x007f), top: B:41:0x0002, inners: #3, #4, #5, #6, #7, #8, #9 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 310
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.nativestorage.NativeStorage.AnonymousClass12.run():void");
                }
            });
            return true;
        }
        int iUU10 = Xe.UU();
        short s8 = (short) ((iUU10 | (-31462)) & ((~iUU10) | (~(-31462))));
        int iUU11 = Xe.UU();
        short s9 = (short) (((~(-7755)) & iUU11) | ((~iUU11) & (-7755)));
        int[] iArr6 = new int[" \u001d+~)\u0019 ".length()];
        Xr xr6 = new Xr(" \u001d+~)\u0019 ");
        int i12 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6);
            int i13 = (s8 & i12) + (s8 | i12);
            int i14 = (i13 & iBj4) + (i13 | iBj4);
            iArr6[i12] = abstractC0283bUUU6.kj((i14 & s9) + (i14 | s9));
            i12++;
        }
        if (new String(iArr6, 0, i12).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.13
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    String strUU = C0290cX.uU("3%7+7%22,.\u001c!\u001e\u0017%+! ", (short) (C0333iU.UU() ^ 19048), (short) (C0333iU.UU() ^ 29140));
                    try {
                        String string = NativeStorage.this.sharedPref.getString(jSONArray.getString(0), strUU);
                        if (string.equals(strUU)) {
                            callbackContext.error(2);
                        } else {
                            callbackContext.success(string);
                        }
                    } catch (Exception e) {
                        int iUU12 = Xe.UU();
                        C0470xS.kU("Ocwm{k'[}y}mts", (short) ((iUU12 | (-21584)) & ((~iUU12) | (~(-21584)))));
                        int iUU13 = C0333iU.UU();
                        short s10 = (short) ((iUU13 | 29243) & ((~iUU13) | (~29243)));
                        int iUU14 = C0333iU.UU();
                        short s11 = (short) (((~32322) & iUU14) | ((~iUU14) & 32322));
                        int[] iArr7 = new int["A>L J:Ar829;31k\u0005".length()];
                        Xr xr7 = new Xr("A>L J:Ar829;31k\u0005");
                        int i15 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            int iBj5 = abstractC0283bUUU7.bj(iHm7);
                            short s12 = s10;
                            int i16 = i15;
                            while (i16 != 0) {
                                int i17 = s12 ^ i16;
                                i16 = (s12 & i16) << 1;
                                s12 = i17 == true ? 1 : 0;
                            }
                            while (iBj5 != 0) {
                                int i18 = s12 ^ iBj5;
                                iBj5 = (s12 & iBj5) << 1;
                                s12 = i18 == true ? 1 : 0;
                            }
                            iArr7[i15] = abstractC0283bUUU7.kj((s12 & s11) + (s12 | s11));
                            i15++;
                        }
                        new String(iArr7, 0, i15);
                        callbackContext.error(e.getMessage());
                    }
                }
            });
            return true;
        }
        int iUU12 = ZK.UU();
        short s10 = (short) ((iUU12 | 15584) & ((~iUU12) | (~15584)));
        int[] iArr7 = new int["SRb8dV_J]i^GYlmrkob".length()];
        Xr xr7 = new Xr("SRb8dV_J]i^GYlmrkob");
        int i15 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            int i16 = (s10 & s10) + (s10 | s10);
            int i17 = i15;
            while (i17 != 0) {
                int i18 = i16 ^ i17;
                i17 = (i16 & i17) << 1;
                i16 = i18;
            }
            iArr7[i15] = abstractC0283bUUU7.kj(iBj5 - i16);
            int i19 = 1;
            while (i19 != 0) {
                int i20 = i15 ^ i19;
                i19 = (i15 & i19) << 1;
                i15 = i20;
            }
        }
        if (new String(iArr7, 0, i15).equals(str)) {
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.14
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    int iUU13 = Xe.UU();
                    String strBU = C0470xS.bU("`Th^l\\kmim]dc^nvno", (short) (((~(-21365)) & iUU13) | ((~iUU13) & (-21365))));
                    try {
                        String string = jSONArray.getString(0);
                        String string2 = jSONArray.getString(1);
                        String string3 = NativeStorage.this.sharedPref.getString(string, strBU);
                        if (string3.equals(strBU)) {
                            callbackContext.error(2);
                        } else {
                            try {
                                try {
                                    try {
                                        try {
                                            callbackContext.success(Crypto.decryptPbkdf2(string3, string2));
                                        } catch (InvalidAlgorithmParameterException e) {
                                            e.printStackTrace();
                                            callbackContext.error(e.getMessage());
                                        } catch (InvalidKeyException e2) {
                                            e2.printStackTrace();
                                            callbackContext.error(e2.getMessage());
                                        }
                                    } catch (NoSuchAlgorithmException e3) {
                                        e3.printStackTrace();
                                        callbackContext.error(e3.getMessage());
                                    } catch (IllegalBlockSizeException e4) {
                                        e4.printStackTrace();
                                        callbackContext.error(e4.getMessage());
                                    }
                                } catch (InvalidKeySpecException e5) {
                                    e5.printStackTrace();
                                    callbackContext.error(e5.getMessage());
                                } catch (NoSuchPaddingException e6) {
                                    e6.printStackTrace();
                                    callbackContext.error(e6.getMessage());
                                }
                            } catch (UnsupportedEncodingException e7) {
                                e7.printStackTrace();
                                callbackContext.error(e7.getMessage());
                            } catch (BadPaddingException e8) {
                                e8.printStackTrace();
                                callbackContext.error(e8.getMessage());
                            }
                        }
                    } catch (Exception e9) {
                        short sUU5 = (short) (Xe.UU() ^ (-29998));
                        int iUU14 = Xe.UU();
                        XW.jU("bG%g\u001d\u001b\u000f\u007f9\u000bj\u0019Q\u0019", sUU5, (short) ((iUU14 | (-15262)) & ((~iUU14) | (~(-15262)))));
                        int iUU15 = qd.UU();
                        uq.vU("EBP$VFM~<6=??=w\u0011", (short) ((iUU15 | (-26826)) & ((~iUU15) | (~(-26826)))));
                        callbackContext.error(e9.getMessage());
                    }
                }
            });
            return true;
        }
        int iUU13 = Xe.UU();
        if (!XW.jU("U}\u0016r", (short) ((iUU13 | (-21093)) & ((~iUU13) | (~(-21093)))), (short) (Xe.UU() ^ (-25995))).equals(str)) {
            return false;
        }
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.nativestorage.NativeStorage.15
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v20, types: [int] */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    callbackContext.success(new JSONArray((Collection) NativeStorage.this.sharedPref.getAll().keySet()));
                } catch (Exception e) {
                    int iUU14 = ZK.UU();
                    short s11 = (short) (((~20118) & iUU14) | ((~iUU14) & 20118));
                    int iUU15 = ZK.UU();
                    LK.qU("W\u001bx\u001aq\u0005\niU|Je6X", s11, (short) ((iUU15 | 29906) & ((~iUU15) | (~29906))));
                    int iUU16 = GZ.UU();
                    short s12 = (short) ((iUU16 | 19670) & ((~iUU16) | (~19670)));
                    int iUU17 = GZ.UU();
                    short s13 = (short) (((~3649) & iUU17) | ((~iUU17) & 3649));
                    int[] iArr8 = new int["\u0006%5a.)>9f.*3711m\t".length()];
                    Xr xr8 = new Xr("\u0006%5a.)>9f.*3711m\t");
                    short s14 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        iArr8[s14] = abstractC0283bUUU8.kj((abstractC0283bUUU8.bj(iHm8) - (s12 + s14)) - s13);
                        s14 = (s14 & 1) + (s14 | 1);
                    }
                    new String(iArr8, 0, s14);
                    callbackContext.error(e.getMessage());
                }
            }
        });
        return true;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
        short sUU = (short) (qd.UU() ^ (-13694));
        int[] iArr = new int["x\u000b\u001d\u0011\u001d\u000bDv\u0017\u0011\u0013\u0001\u0006\u0003".length()];
        Xr xr = new Xr("x\u000b\u001d\u0011\u001d\u000bDv\u0017\u0011\u0013\u0001\u0006\u0003");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | i) & ((~sUU) | (~i))));
            i++;
        }
        new String(iArr, 0, i);
        int iUU = KK.UU();
        short s = (short) (((~(-20824)) & iUU) | ((~iUU) & (-20824)));
        int iUU2 = KK.UU();
        LK.qU("#\u0018UcQ\u0004Yo'8iZ>=\u0003t=>", s, (short) ((iUU2 | (-10855)) & ((~iUU2) | (~(-10855)))));
        AppCompatActivity activity = cordovaInterface.getActivity();
        int iUU3 = C0333iU.UU();
        short s2 = (short) (((~7390) & iUU3) | ((~iUU3) & 7390));
        int iUU4 = C0333iU.UU();
        SharedPreferences sharedPreferences = activity.getSharedPreferences(C0368kv.BU("J\\KMYm\u0002w\u0006ud\u0007\u0003\u0007v}|", s2, (short) ((iUU4 | 5210) & ((~iUU4) | (~5210)))), 0);
        this.sharedPref = sharedPreferences;
        this.editor = sharedPreferences.edit();
    }
}
