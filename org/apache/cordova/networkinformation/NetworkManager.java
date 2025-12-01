package org.apache.cordova.networkinformation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.appcompat.app.AppCompatActivity;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LX;
import qe.Lq;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class NetworkManager extends CordovaPlugin {
    public static final String CDMA;
    public static final String CELLULAR;
    public static final String EDGE;
    public static final String EHRPD;
    public static final String FOUR_G;
    public static final String GPRS;
    public static final String GSM;
    public static final String HSDPA;
    public static final String HSPA;
    public static final String HSPA_PLUS;
    public static final String HSUPA;
    private static final String LOG_TAG;
    public static final String LTE;
    public static final String MOBILE;
    public static int NOT_REACHABLE = 0;
    public static final String ONEXRTT;
    public static int REACHABLE_VIA_CARRIER_DATA_NETWORK = 1;
    public static int REACHABLE_VIA_WIFI_NETWORK = 2;
    public static final String THREE_G;
    public static final String TWO_G;
    public static final String TYPE_2G;
    public static final String TYPE_3G;
    public static final String TYPE_4G;
    public static final String TYPE_ETHERNET;
    public static final String TYPE_ETHERNET_SHORT;
    public static final String TYPE_NONE;
    public static final String TYPE_UNKNOWN;
    public static final String TYPE_WIFI;
    public static final String UMB;
    public static final String UMTS;
    public static final String WIFI;
    public static final String WIMAX = C0470xS.UU("bUZOg", (short) (ZK.UU() ^ 18564));
    public CallbackContext connectionCallbackContext;
    public JSONObject lastInfo = null;
    BroadcastReceiver receiver;
    ConnectivityManager sockMan;

    /* renamed from: -$$Nest$mupdateConnectionInfo, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2143$$Nest$mupdateConnectionInfo(NetworkManager networkManager, NetworkInfo networkInfo) throws JSONException {
        String string;
        JSONObject connectionInfo = networkManager.getConnectionInfo(networkInfo);
        if (connectionInfo.equals(networkManager.lastInfo)) {
            return;
        }
        int iUU = qd.UU();
        try {
            string = connectionInfo.get(QS.PU("koeY", (short) (((~(-65)) & iUU) | ((~iUU) & (-65))))).toString();
        } catch (JSONException e) {
            LOG.d(Lq.xU("tc\u0003\u001f\u0012i\u0001tO+\"\u0004La", (short) (KK.UU() ^ (-31370))), e.getLocalizedMessage());
            string = "";
        }
        if (networkManager.connectionCallbackContext != null) {
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, string);
            pluginResult.setKeepCallback(true);
            networkManager.connectionCallbackContext.sendPluginResult(pluginResult);
        }
        CordovaWebView cordovaWebView = networkManager.webView;
        int iUU2 = Bf.UU();
        short s = (short) ((iUU2 | (-22971)) & ((~iUU2) | (~(-22971))));
        short sUU = (short) (Bf.UU() ^ (-21857));
        int[] iArr = new int["sS\u0005\u0015o\u001e[egw\f3\u0015\u0017G\u0007@".length()];
        Xr xr = new Xr("sS\u0005\u0015o\u001e[egw\f3\u0015\u0017G\u0007@");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = i * sUU;
            int i3 = (i2 & s) + (i2 | s);
            iArr[i] = abstractC0283bUUU.kj(iBj - (((~i3) & s2) | ((~s2) & i3)));
            i++;
        }
        cordovaWebView.postMessage(new String(iArr, 0, i), string);
        networkManager.lastInfo = connectionInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v236, types: [int] */
    static {
        int iUU = ZK.UU();
        WIFI = ServiceConnectionC0361kT.XU("\u0010\u0003\u0001\u0005", (short) (((~3008) & iUU) | ((~iUU) & 3008)), (short) (ZK.UU() ^ 22549));
        UMTS = TL.JU("\u0017K\u000f:", (short) (KK.UU() ^ (-18850)), (short) (KK.UU() ^ (-16020)));
        int iUU2 = GZ.UU();
        UMB = C0520zr.VU("e9}", (short) ((iUU2 | 29300) & ((~iUU2) | (~29300))));
        int iUU3 = ZK.UU();
        TYPE_WIFI = ServiceConnectionC0361kT.gU("bSOQ", (short) (((~23686) & iUU3) | ((~iUU3) & 23686)));
        short sUU = (short) (Xe.UU() ^ (-22413));
        int[] iArr = new int["G?;==D:".length()];
        Xr xr = new Xr("G?;==D:");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU);
            int i3 = (i2 & i) + (i2 | i);
            iArr[i] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            i = (i & 1) + (i | 1);
        }
        TYPE_UNKNOWN = new String(iArr, 0, i);
        int iUU4 = Xe.UU();
        TYPE_NONE = C0300eb.QU("jlh`", (short) (((~(-30500)) & iUU4) | ((~iUU4) & (-30500))));
        int iUU5 = Xe.UU();
        TYPE_ETHERNET_SHORT = C0290cX.uU("LZM", (short) (((~(-15388)) & iUU5) | ((~iUU5) & (-15388))), (short) (Xe.UU() ^ (-19103)));
        TYPE_ETHERNET = C0470xS.kU(">NCAOLDT", (short) (C0333iU.UU() ^ 26557));
        short sUU2 = (short) (Bf.UU() ^ (-14586));
        int iUU6 = Bf.UU();
        short s = (short) (((~(-1973)) & iUU6) | ((~iUU6) & (-1973)));
        int[] iArr2 = new int["e\u0018".length()];
        Xr xr2 = new Xr("e\u0018");
        short s2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i4 = sUU2 + s2;
            while (iBj2 != 0) {
                int i5 = i4 ^ iBj2;
                iBj2 = (i4 & iBj2) << 1;
                i4 = i5;
            }
            iArr2[s2] = abstractC0283bUUU2.kj((i4 & s) + (i4 | s));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
        }
        TYPE_4G = new String(iArr2, 0, s2);
        TYPE_3G = C0470xS.bU("q'", (short) (Bf.UU() ^ (-13123)));
        int iUU7 = KK.UU();
        short s3 = (short) (((~(-12473)) & iUU7) | ((~iUU7) & (-12473)));
        int iUU8 = KK.UU();
        short s4 = (short) ((iUU8 | (-13832)) & ((~iUU8) | (~(-13832))));
        int[] iArr3 = new int["\u001c\u0019".length()];
        Xr xr3 = new Xr("\u001c\u0019");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
            int i8 = s3 + s3;
            int i9 = s5 * s4;
            int i10 = (i8 & i9) + (i8 | i9);
            int i11 = (s6 | i10) & ((~s6) | (~i10));
            while (iBj3 != 0) {
                int i12 = i11 ^ iBj3;
                iBj3 = (i11 & iBj3) << 1;
                i11 = i12;
            }
            iArr3[s5] = abstractC0283bUUU3.kj(i11);
            int i13 = 1;
            while (i13 != 0) {
                int i14 = s5 ^ i13;
                i13 = (s5 & i13) << 1;
                s5 = i14 == true ? 1 : 0;
            }
        }
        TYPE_2G = new String(iArr3, 0, s5);
        int iUU9 = C0333iU.UU();
        TWO_G = uq.vU("\n@", (short) (((~12324) & iUU9) | ((~iUU9) & 12324)));
        int iUU10 = GZ.UU();
        short s7 = (short) ((iUU10 | 1386) & ((~iUU10) | (~1386)));
        short sUU3 = (short) (GZ.UU() ^ 21347);
        int[] iArr4 = new int["s\u001e".length()];
        Xr xr4 = new Xr("s\u001e");
        short s8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj4 = abstractC0283bUUU4.bj(iHm4);
            int i15 = s8 * sUU3;
            iArr4[s8] = abstractC0283bUUU4.kj(iBj4 - (((~s7) & i15) | ((~i15) & s7)));
            s8 = (s8 & 1) + (s8 | 1);
        }
        THREE_G = new String(iArr4, 0, s8);
        int iUU11 = ZK.UU();
        short s9 = (short) (((~12087) & iUU11) | ((~iUU11) & 12087));
        int iUU12 = ZK.UU();
        ONEXRTT = C0368kv.BU("\u001de`cd", s9, (short) (((~22642) & iUU12) | ((~iUU12) & 22642)));
        int iUU13 = qd.UU();
        MOBILE = QS.PU("cdV\\^V", (short) ((iUU13 | (-16284)) & ((~iUU13) | (~(-16284)))));
        int iUU14 = Bf.UU();
        short s10 = (short) (((~(-30888)) & iUU14) | ((~iUU14) & (-30888)));
        int[] iArr5 = new int["E\u0004\u0019".length()];
        Xr xr5 = new Xr("E\u0004\u0019");
        int i16 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj5 = abstractC0283bUUU5.bj(iHm5);
            short s11 = C0495yd.UU[i16 % C0495yd.UU.length];
            int i17 = (s10 & s10) + (s10 | s10) + i16;
            int i18 = (s11 | i17) & ((~s11) | (~i17));
            while (iBj5 != 0) {
                int i19 = i18 ^ iBj5;
                iBj5 = (i18 & iBj5) << 1;
                i18 = i19;
            }
            iArr5[i16] = abstractC0283bUUU5.kj(i18);
            i16 = (i16 & 1) + (i16 | 1);
        }
        LTE = new String(iArr5, 0, i16);
        int iUU15 = ZK.UU();
        short s12 = (short) ((iUU15 | 7945) & ((~iUU15) | (~7945)));
        int iUU16 = ZK.UU();
        short s13 = (short) ((iUU16 | 30352) & ((~iUU16) | (~30352)));
        int[] iArr6 = new int["bGa\u00019\u000fr7\bA+p\u001dV".length()];
        Xr xr6 = new Xr("bGa\u00019\u000fr7\bA+p\u001dV");
        short s14 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj6 = abstractC0283bUUU6.bj(iHm6);
            short s15 = C0495yd.UU[s14 % C0495yd.UU.length];
            int i20 = (s14 * s13) + s12;
            iArr6[s14] = abstractC0283bUUU6.kj(iBj6 - (((~i20) & s15) | ((~s15) & i20)));
            int i21 = 1;
            while (i21 != 0) {
                int i22 = s14 ^ i21;
                i21 = (s14 & i21) << 1;
                s14 = i22 == true ? 1 : 0;
            }
        }
        LOG_TAG = new String(iArr6, 0, s14);
        int iUU17 = qd.UU();
        short s16 = (short) ((iUU17 | (-17781)) & ((~iUU17) | (~(-17781))));
        int[] iArr7 = new int["+7:6(".length()];
        Xr xr7 = new Xr("+7:6(");
        int i23 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj7 = abstractC0283bUUU7.bj(iHm7);
            short s17 = s16;
            int i24 = i23;
            while (i24 != 0) {
                int i25 = s17 ^ i24;
                i24 = (s17 & i24) << 1;
                s17 = i25 == true ? 1 : 0;
            }
            iArr7[i23] = abstractC0283bUUU7.kj(iBj7 - s17);
            i23++;
        }
        HSUPA = new String(iArr7, 0, i23);
        int iUU18 = KK.UU();
        short s18 = (short) ((iUU18 | (-24896)) & ((~iUU18) | (~(-24896))));
        int iUU19 = KK.UU();
        HSPA_PLUS = ServiceConnectionC0361kT.XU("dpn`+", s18, (short) (((~(-7349)) & iUU19) | ((~iUU19) & (-7349))));
        int iUU20 = Xe.UU();
        HSPA = TL.JU("\u0007w\u007fO", (short) (((~(-28809)) & iUU20) | ((~iUU20) & (-28809))), (short) (Xe.UU() ^ (-19832)));
        short sUU4 = (short) (KK.UU() ^ (-32617));
        int[] iArr8 = new int[".\r\u000e<T".length()];
        Xr xr8 = new Xr(".\r\u000e<T");
        int i26 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj8 = abstractC0283bUUU8.bj(iHm8);
            short s19 = C0495yd.UU[i26 % C0495yd.UU.length];
            short s20 = sUU4;
            int i27 = i26;
            while (i27 != 0) {
                int i28 = s20 ^ i27;
                i27 = (s20 & i27) << 1;
                s20 = i28 == true ? 1 : 0;
            }
            iArr8[i26] = abstractC0283bUUU8.kj(iBj8 - ((s19 | s20) & ((~s19) | (~s20))));
            i26++;
        }
        HSDPA = new String(iArr8, 0, i26);
        short sUU5 = (short) (GZ.UU() ^ 1851);
        int[] iArr9 = new int["[f_".length()];
        Xr xr9 = new Xr("[f_");
        int i29 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj9 = abstractC0283bUUU9.bj(iHm9);
            short s21 = sUU5;
            int i30 = i29;
            while (i30 != 0) {
                int i31 = s21 ^ i30;
                i30 = (s21 & i30) << 1;
                s21 = i31 == true ? 1 : 0;
            }
            while (iBj9 != 0) {
                int i32 = s21 ^ iBj9;
                iBj9 = (s21 & iBj9) << 1;
                s21 = i32 == true ? 1 : 0;
            }
            iArr9[i29] = abstractC0283bUUU9.kj(s21);
            int i33 = 1;
            while (i33 != 0) {
                int i34 = i29 ^ i33;
                i33 = (i29 & i33) << 1;
                i29 = i34;
            }
        }
        GSM = new String(iArr9, 0, i29);
        int iUU21 = Bf.UU();
        short s22 = (short) (((~(-31297)) & iUU21) | ((~iUU21) & (-31297)));
        int[] iArr10 = new int["\u0007\u000f\u0010\u0010".length()];
        Xr xr10 = new Xr("\u0007\u000f\u0010\u0010");
        short s23 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            int iBj10 = abstractC0283bUUU10.bj(iHm10);
            short s24 = s22;
            int i35 = s22;
            while (i35 != 0) {
                int i36 = s24 ^ i35;
                i35 = (s24 & i35) << 1;
                s24 = i36 == true ? 1 : 0;
            }
            iArr10[s23] = abstractC0283bUUU10.kj(s24 + s23 + iBj10);
            int i37 = 1;
            while (i37 != 0) {
                int i38 = s23 ^ i37;
                i37 = (s23 & i37) << 1;
                s23 = i38 == true ? 1 : 0;
            }
        }
        GPRS = new String(iArr10, 0, s23);
        int iUU22 = Xe.UU();
        short s25 = (short) ((iUU22 | (-13269)) & ((~iUU22) | (~(-13269))));
        int[] iArr11 = new int["\u001dO".length()];
        Xr xr11 = new Xr("\u001dO");
        int i39 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int iBj11 = abstractC0283bUUU11.bj(iHm11);
            int i40 = ((~i39) & s25) | ((~s25) & i39);
            iArr11[i39] = abstractC0283bUUU11.kj((i40 & iBj11) + (i40 | iBj11));
            i39++;
        }
        FOUR_G = new String(iArr11, 0, i39);
        int iUU23 = C0333iU.UU();
        short s26 = (short) (((~25194) & iUU23) | ((~iUU23) & 25194));
        int iUU24 = C0333iU.UU();
        EHRPD = C0290cX.uU("35>;.", s26, (short) (((~5712) & iUU24) | ((~iUU24) & 5712)));
        EDGE = C0470xS.kU("[[_^", (short) (GZ.UU() ^ 17925));
        int iUU25 = Xe.UU();
        short s27 = (short) (((~(-14203)) & iUU25) | ((~iUU25) & (-14203)));
        int iUU26 = Xe.UU();
        short s28 = (short) (((~(-14586)) & iUU26) | ((~iUU26) & (-14586)));
        int[] iArr12 = new int["vw}|\u0005zn~".length()];
        Xr xr12 = new Xr("vw}|\u0005zn~");
        int i41 = 0;
        while (xr12.zm()) {
            int iHm12 = xr12.hm();
            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
            int iBj12 = abstractC0283bUUU12.bj(iHm12);
            short s29 = s27;
            int i42 = i41;
            while (i42 != 0) {
                int i43 = s29 ^ i42;
                i42 = (s29 & i42) << 1;
                s29 = i43 == true ? 1 : 0;
            }
            while (iBj12 != 0) {
                int i44 = s29 ^ iBj12;
                iBj12 = (s29 & iBj12) << 1;
                s29 = i44 == true ? 1 : 0;
            }
            int i45 = s28;
            while (i45 != 0) {
                int i46 = s29 ^ i45;
                i45 = (s29 & i45) << 1;
                s29 = i46 == true ? 1 : 0;
            }
            iArr12[i41] = abstractC0283bUUU12.kj(s29);
            i41 = (i41 & 1) + (i41 | 1);
        }
        CELLULAR = new String(iArr12, 0, i41);
        short sUU6 = (short) (KK.UU() ^ (-565));
        int[] iArr13 = new int["+-7,".length()];
        Xr xr13 = new Xr("+-7,");
        int i47 = 0;
        while (xr13.zm()) {
            int iHm13 = xr13.hm();
            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
            int iBj13 = abstractC0283bUUU13.bj(iHm13);
            int i48 = sUU6 + sUU6;
            int i49 = i47;
            while (i49 != 0) {
                int i50 = i48 ^ i49;
                i49 = (i48 & i49) << 1;
                i48 = i50;
            }
            iArr13[i47] = abstractC0283bUUU13.kj(iBj13 - i48);
            i47++;
        }
        CDMA = new String(iArr13, 0, i47);
    }

    private JSONObject getConnectionInfo(NetworkInfo networkInfo) throws JSONException {
        String extraInfo;
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-12093)) & ((~iUU) | (~(-12093))));
        int iUU2 = C0478xe.UU();
        short s2 = (short) ((iUU2 | (-9229)) & ((~iUU2) | (~(-9229))));
        int[] iArr = new int["\r,\rx".length()];
        Xr xr = new Xr("\r,\rx");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[i % C0495yd.UU.length];
            short s4 = s;
            int i2 = s;
            while (i2 != 0) {
                int i3 = s4 ^ i2;
                i2 = (s4 & i2) << 1;
                s4 = i3 == true ? 1 : 0;
            }
            int i4 = i * s2;
            int i5 = s3 ^ ((s4 & i4) + (s4 | i4));
            iArr[i] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
            i++;
        }
        String str = new String(iArr, 0, i);
        if (networkInfo != null) {
            if (networkInfo.isConnected()) {
                str = getType(networkInfo);
            }
            extraInfo = networkInfo.getExtraInfo();
        } else {
            extraInfo = "";
        }
        int iUU3 = ZK.UU();
        short s5 = (short) (((~11464) & iUU3) | ((~iUU3) & 11464));
        int[] iArr2 = new int["1\\^]OL`Tec\u0018KkaY-\u001e".length()];
        Xr xr2 = new Xr("1\\^]OL`Tec\u0018KkaY-\u001e");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s6] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s5 ^ s6));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s6 ^ i6;
                i6 = (s6 & i6) << 1;
                s6 = i7 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s6) + str;
        int iUU4 = qd.UU();
        short s7 = (short) (((~(-32727)) & iUU4) | ((~iUU4) & (-32727)));
        int iUU5 = qd.UU();
        short s8 = (short) ((iUU5 | (-30136)) & ((~iUU5) | (~(-30136))));
        int[] iArr3 = new int["c[ \u0006\u0006>\u001b\rN>AlVs".length()];
        Xr xr3 = new Xr("c[ \u0006\u0006>\u001b\rN>AlVs");
        short s9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i8 = s9 * s8;
            iArr3[s9] = abstractC0283bUUU3.kj(iBj2 - (((~s7) & i8) | ((~i8) & s7)));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s9 ^ i9;
                i9 = (s9 & i9) << 1;
                s9 = i10 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr3, 0, s9);
        LOG.d(str3, str2);
        int iUU6 = ZK.UU();
        short s10 = (short) (((~1374) & iUU6) | ((~iUU6) & 1374));
        short sUU = (short) (ZK.UU() ^ 27248);
        int[] iArr4 = new int["u##$\u001c\u001b-#**\\\u0003743#b\r3,6\u0002h".length()];
        Xr xr4 = new Xr("u##$\u001c\u001b-#**\\\u0003743#b\r3,6\u0002h");
        int i11 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s11 = s10;
            int i12 = i11;
            while (i12 != 0) {
                int i13 = s11 ^ i12;
                i12 = (s11 & i12) << 1;
                s11 = i13 == true ? 1 : 0;
            }
            iArr4[i11] = abstractC0283bUUU4.kj((iBj3 - s11) - sUU);
            i11 = (i11 & 1) + (i11 | 1);
        }
        LOG.d(str3, new String(iArr4, 0, i11) + extraInfo);
        JSONObject jSONObject = new JSONObject();
        int iUU7 = qd.UU();
        try {
            jSONObject.put(QS.PU("w{qe", (short) (((~(-19365)) & iUU7) | ((~iUU7) & (-19365)))), str);
            int iUU8 = Xe.UU();
            jSONObject.put(Lq.xU("Q*yY2W\u001b<\u0001", (short) ((iUU8 | (-21912)) & ((~iUU8) | (~(-21912))))), extraInfo);
        } catch (JSONException e) {
            LOG.d(str3, e.getLocalizedMessage());
        }
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x06a8, code lost:
    
        if (r5.equals(r4) == false) goto L160;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026a  */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v204, types: [int] */
    /* JADX WARN: Type inference failed for: r0v210, types: [int] */
    /* JADX WARN: Type inference failed for: r0v228, types: [int] */
    /* JADX WARN: Type inference failed for: r0v256, types: [int] */
    /* JADX WARN: Type inference failed for: r0v299, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String getType(android.net.NetworkInfo r14) {
        /*
            Method dump skipped, instructions count: 1854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.networkinformation.NetworkManager.getType(android.net.NetworkInfo):java.lang.String");
    }

    private void sendUpdate(String str) {
        if (this.connectionCallbackContext != null) {
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, str);
            pluginResult.setKeepCallback(true);
            this.connectionCallbackContext.sendPluginResult(pluginResult);
        }
        CordovaWebView cordovaWebView = this.webView;
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 31052) & ((~iUU) | (~31052)));
        short sUU = (short) (C0333iU.UU() ^ 18981);
        int[] iArr = new int["vlz|sumdomlb_ochf".length()];
        Xr xr = new Xr("vlz|sumdomlb_ochf");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (s & s2) + (s | s2);
            iArr[s2] = abstractC0283bUUU.kj(((i & iBj) + (i | iBj)) - sUU);
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        cordovaWebView.postMessage(new String(iArr, 0, s2), str);
    }

    private void updateConnectionInfo(NetworkInfo networkInfo) throws JSONException {
        String string;
        JSONObject connectionInfo = getConnectionInfo(networkInfo);
        if (connectionInfo.equals(this.lastInfo)) {
            return;
        }
        int iUU = KK.UU();
        short s = (short) (((~(-12267)) & iUU) | ((~iUU) & (-12267)));
        int[] iArr = new int[" &\u001e\u0014".length()];
        Xr xr = new Xr(" &\u001e\u0014");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s + s;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - i2);
            i++;
        }
        try {
            string = connectionInfo.get(new String(iArr, 0, i)).toString();
        } catch (JSONException e) {
            int iUU2 = Bf.UU();
            short s2 = (short) ((iUU2 | (-13296)) & ((~iUU2) | (~(-13296))));
            int iUU3 = Bf.UU();
            short s3 = (short) (((~(-2309)) & iUU3) | ((~iUU3) & (-2309)));
            int[] iArr2 = new int["4JXZQSK,?K=B?K".length()];
            Xr xr2 = new Xr("4JXZQSK,?K=B?K");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i5 = s2 + s4;
                while (iBj2 != 0) {
                    int i6 = i5 ^ iBj2;
                    iBj2 = (i5 & iBj2) << 1;
                    i5 = i6;
                }
                iArr2[s4] = abstractC0283bUUU2.kj((i5 & s3) + (i5 | s3));
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = s4 ^ i7;
                    i7 = (s4 & i7) << 1;
                    s4 = i8 == true ? 1 : 0;
                }
            }
            LOG.d(new String(iArr2, 0, s4), e.getLocalizedMessage());
            string = "";
        }
        if (this.connectionCallbackContext != null) {
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, string);
            pluginResult.setKeepCallback(true);
            this.connectionCallbackContext.sendPluginResult(pluginResult);
        }
        CordovaWebView cordovaWebView = this.webView;
        int iUU4 = C0333iU.UU();
        short s5 = (short) (((~16843) & iUU4) | ((~iUU4) & 16843));
        int[] iArr3 = new int["\u0019\u0011!%\u001e\"\u001c\u0015\"\"#\u001b\u001a,\"))".length()];
        Xr xr3 = new Xr("\u0019\u0011!%\u001e\"\u001c\u0015\"\"#\u001b\u001a,\"))");
        int i9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s6 = s5;
            int i10 = s5;
            while (i10 != 0) {
                int i11 = s6 ^ i10;
                i10 = (s6 & i10) << 1;
                s6 = i11 == true ? 1 : 0;
            }
            int i12 = i9;
            while (i12 != 0) {
                int i13 = s6 ^ i12;
                i12 = (s6 & i12) << 1;
                s6 = i13 == true ? 1 : 0;
            }
            iArr3[i9] = abstractC0283bUUU3.kj(iBj3 - s6);
            int i14 = 1;
            while (i14 != 0) {
                int i15 = i9 ^ i14;
                i14 = (i9 & i14) << 1;
                i9 = i15;
            }
        }
        cordovaWebView.postMessage(new String(iArr3, 0, i9), string);
        this.lastInfo = connectionInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) {
        String string;
        int iUU = qd.UU();
        short s = (short) ((iUU | (-6807)) & ((~iUU) | (~(-6807))));
        int iUU2 = qd.UU();
        short s2 = (short) ((iUU2 | (-32349)) & ((~iUU2) | (~(-32349))));
        int[] iArr = new int["Sm\u0005S*e _=\u007fYa6!B~4".length()];
        Xr xr = new Xr("Sm\u0005S*e _=\u007fYa6!B~4");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = s + s;
            int i2 = s3 * s2;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
            iArr[s3] = abstractC0283bUUU.kj((((~i) & s4) | ((~s4) & i)) + iBj);
            s3 = (s3 & 1) + (s3 | 1);
        }
        if (!str.equals(new String(iArr, 0, s3))) {
            return false;
        }
        this.connectionCallbackContext = callbackContext;
        try {
            JSONObject connectionInfo = getConnectionInfo(this.sockMan.getActiveNetworkInfo());
            int iUU3 = ZK.UU();
            string = connectionInfo.get(uq.vU("\u001f#\u001d\u0011", (short) (((~24340) & iUU3) | ((~iUU3) & 24340)))).toString();
        } catch (JSONException e) {
            int iUU4 = ZK.UU();
            short s5 = (short) (((~27384) & iUU4) | ((~iUU4) & 27384));
            int iUU5 = ZK.UU();
            short s6 = (short) ((iUU5 | 22190) & ((~iUU5) | (~22190)));
            int[] iArr2 = new int[")5HKC>+|\u0019.\u0015K9N".length()];
            Xr xr2 = new Xr(")5HKC>+|\u0019.\u0015K9N");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i5 = i4 * s6;
                iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - (((~s5) & i5) | ((~i5) & s5)));
                i4++;
            }
            LOG.d(new String(iArr2, 0, i4), e.getLocalizedMessage());
            string = "";
        }
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, string);
        pluginResult.setKeepCallback(true);
        callbackContext.sendPluginResult(pluginResult);
        return true;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
        AppCompatActivity activity = cordovaInterface.getActivity();
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-16154)) & ((~iUU) | (~(-16154))));
        int iUU2 = Bf.UU();
        short s2 = (short) (((~(-25793)) & iUU2) | ((~iUU2) & (-25793)));
        int[] iArr = new int["6CCD<;MCQEQW".length()];
        Xr xr = new Xr("6CCD<;MCQEQW");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & i) + (s | i))) - s2);
            i++;
        }
        this.sockMan = (ConnectivityManager) activity.getSystemService(new String(iArr, 0, i));
        this.connectionCallbackContext = null;
        IntentFilter intentFilter = new IntentFilter();
        int iUU3 = KK.UU();
        intentFilter.addAction(QS.PU("+7,95.(p0&4l!,*)g{\u0007\u0005\u0004yv\u0007z\u0007x\u0003\u0007\fnrjvnk", (short) (((~(-29349)) & iUU3) | ((~iUU3) & (-29349)))));
        if (this.receiver == null) {
            this.receiver = new BroadcastReceiver() { // from class: org.apache.cordova.networkinformation.NetworkManager.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) throws JSONException {
                    if (NetworkManager.this.webView != null) {
                        NetworkManager networkManager = NetworkManager.this;
                        NetworkManager.m2143$$Nest$mupdateConnectionInfo(networkManager, networkManager.sockMan.getActiveNetworkInfo());
                    }
                }
            };
            cordovaWebView.getContext().registerReceiver(this.receiver, intentFilter);
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        int iUU = Xe.UU();
        String strXU = Lq.xU("\u0015oc>c^>h\u0018\r\u000fl&#*\u0017Ch\u000b\u0019#Wrs\u0007,HB5[s\u0015Cop=(0", (short) ((iUU | (-7196)) & ((~iUU) | (~(-7196)))));
        if (this.receiver != null) {
            try {
                try {
                    this.webView.getContext().unregisterReceiver(this.receiver);
                } catch (Exception e) {
                    short sUU = (short) (KK.UU() ^ (-4527));
                    int iUU2 = KK.UU();
                    LOG.e(LX.pU("!eJ?\u0018y\u001fh_\u0013\u001b5\u0015z", sUU, (short) ((iUU2 | (-19623)) & ((~iUU2) | (~(-19623))))), strXU + e.getMessage(), e);
                }
            } finally {
                this.receiver = null;
            }
        }
    }
}
