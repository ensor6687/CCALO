package org.apache.cordova.device;

import android.content.ContentResolver;
import android.os.Build;
import android.provider.Settings;
import java.util.TimeZone;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.KK;
import qe.LX;
import qe.QS;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Device extends CordovaPlugin {
    private static final String AMAZON_DEVICE;
    private static final String AMAZON_PLATFORM;
    private static final String ANDROID_PLATFORM;
    public static final String TAG;
    public static String platform = null;
    public static String uuid = null;

    static {
        int iUU = qd.UU() ^ (((~(-520453368)) & 995353940) | ((~995353940) & (-520453368)));
        int iUU2 = Xe.UU() ^ 430311335;
        short sUU = (short) (Xe.UU() ^ iUU);
        int iUU3 = Xe.UU();
        short s = (short) ((iUU3 | iUU2) & ((~iUU3) | (~iUU2)));
        int[] iArr = new int["\u00122B4-.".length()];
        Xr xr = new Xr("\u00122B4-.");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & i) + (sUU | i);
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[i] = abstractC0283bUUU.kj(i2 - s);
            i++;
        }
        TAG = new String(iArr, 0, i);
        ANDROID_PLATFORM = C0470xS.kU("\u0013A8GE@<", (short) (KK.UU() ^ (((1557850271 | 1550612255) & ((~1557850271) | (~1550612255))) ^ (-11972772))));
        int iUU4 = KK.UU();
        int i4 = ((~(-377009147)) & iUU4) | ((~iUU4) & (-377009147));
        int i5 = ((~1357713788) & 760213934) | ((~760213934) & 1357713788);
        int i6 = (i5 | (-2107822090)) & ((~i5) | (~(-2107822090)));
        int iUU5 = Xe.UU();
        short s2 = (short) (((~i4) & iUU5) | ((~iUU5) & i4));
        int iUU6 = Xe.UU();
        short s3 = (short) (((~i6) & iUU6) | ((~iUU6) & i6));
        int[] iArr2 = new int["=H;SGE\u0003;=E7@C".length()];
        Xr xr2 = new Xr("=H;SGE\u0003;=E7@C");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i7 = (s2 & s4) + (s2 | s4);
            while (iBj2 != 0) {
                int i8 = i7 ^ iBj2;
                iBj2 = (i7 & iBj2) << 1;
                i7 = i8;
            }
            iArr2[s4] = abstractC0283bUUU2.kj(i7 + s3);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s4 ^ i9;
                i9 = (s4 & i9) << 1;
                s4 = i10 == true ? 1 : 0;
            }
        }
        AMAZON_PLATFORM = new String(iArr2, 0, s4);
        int iUU7 = Bf.UU();
        int i11 = (2009682175 | (-828736739)) & ((~2009682175) | (~(-828736739)));
        int i12 = ((~i11) & iUU7) | ((~iUU7) & i11);
        int iUU8 = qd.UU();
        AMAZON_DEVICE = C0470xS.bU("\u001eK@ZPP", (short) (((~i12) & iUU8) | ((~iUU8) & i12)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v142, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        String str2;
        if (!XW.jU("a\u001c\u0004\u0003A\u000f_a\u000f\bO\u0014D", (short) (ZK.UU() ^ 32504), (short) (ZK.UU() ^ 28147)).equals(str)) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        int iUU = ZK.UU();
        short s = (short) ((iUU | 3427) & ((~iUU) | (~3427)));
        int[] iArr = new int["\u000f\u0010\u0001|".length()];
        Xr xr = new Xr("\u000f\u0010\u0001|");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s ^ s2));
            s2 = (s2 & 1) + (s2 | 1);
        }
        jSONObject.put(new String(iArr, 0, s2), uuid);
        short sUU = (short) (ZK.UU() ^ 29902);
        int iUU2 = ZK.UU();
        short s3 = (short) (((~7221) & iUU2) | ((~iUU2) & 7221));
        int[] iArr2 = new int["\u001442%\f3$".length()];
        Xr xr2 = new Xr("\u001442%\f3$");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i = s4 * s3;
            iArr2[s4] = abstractC0283bUUU2.kj(iBj - (((~sUU) & i) | ((~i) & sUU)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s4 ^ i2;
                i2 = (s4 & i2) << 1;
                s4 = i3 == true ? 1 : 0;
            }
        }
        jSONObject.put(new String(iArr2, 0, s4), Build.VERSION.RELEASE);
        int iUU3 = C0333iU.UU();
        short s5 = (short) ((iUU3 | 13332) & ((~iUU3) | (~13332)));
        int iUU4 = C0333iU.UU();
        String strBU = C0368kv.BU("=:0D7AEA", s5, (short) ((iUU4 | 31832) & ((~iUU4) | (~31832))));
        if (isAmazonDevice()) {
            int iUU5 = ZK.UU();
            str2 = QS.PU("?J=UIG\u0005=?G9BE", (short) (((~1320) & iUU5) | ((~iUU5) & 1320)));
        } else {
            int iUU6 = C0478xe.UU();
            short s6 = (short) ((iUU6 | (-7592)) & ((~iUU6) | (~(-7592))));
            int[] iArr3 = new int["pk%\u001a\tWd".length()];
            Xr xr3 = new Xr("pk%\u001a\tWd");
            int i4 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                short s7 = C0495yd.UU[i4 % C0495yd.UU.length];
                int i5 = (s6 & s6) + (s6 | s6);
                int i6 = (i5 & i4) + (i5 | i4);
                int i7 = (s7 | i6) & ((~s7) | (~i6));
                while (iBj2 != 0) {
                    int i8 = i7 ^ iBj2;
                    iBj2 = (i7 & iBj2) << 1;
                    i7 = i8;
                }
                iArr3[i4] = abstractC0283bUUU3.kj(i7);
                i4++;
            }
            str2 = new String(iArr3, 0, i4);
        }
        jSONObject.put(strBU, str2);
        int iUU7 = KK.UU();
        short s8 = (short) (((~(-28397)) & iUU7) | ((~iUU7) & (-28397)));
        int iUU8 = KK.UU();
        jSONObject.put(LX.pU("P\u0006>\u0010#", s8, (short) (((~(-16805)) & iUU8) | ((~iUU8) & (-16805)))), Build.MODEL);
        int iUU9 = KK.UU();
        short s9 = (short) (((~(-30243)) & iUU9) | ((~iUU9) & (-30243)));
        int[] iArr4 = new int["zo}\u0006wsv\t\u000b\t|\u000b".length()];
        Xr xr4 = new Xr("zo}\u0006wsv\t\u000b\t|\u000b");
        int i9 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s10 = s9;
            int i10 = i9;
            while (i10 != 0) {
                int i11 = s10 ^ i10;
                i10 = (s10 & i10) << 1;
                s10 = i11 == true ? 1 : 0;
            }
            iArr4[i9] = abstractC0283bUUU4.kj(iBj3 - s10);
            i9 = (i9 & 1) + (i9 | 1);
        }
        jSONObject.put(new String(iArr4, 0, i9), Build.MANUFACTURER);
        int iUU10 = qd.UU();
        short s11 = (short) ((iUU10 | (-8077)) & ((~iUU10) | (~(-8077))));
        short sUU2 = (short) (qd.UU() ^ (-25476));
        int[] iArr5 = new int["ny]q{~\u0001my".length()];
        Xr xr5 = new Xr("ny]q{~\u0001my");
        int i12 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[i12] = abstractC0283bUUU5.kj((abstractC0283bUUU5.bj(iHm5) - (s11 + i12)) + sUU2);
            i12++;
        }
        String str3 = new String(iArr5, 0, i12);
        String str4 = Build.FINGERPRINT;
        int iUU11 = qd.UU();
        short s12 = (short) (((~(-4958)) & iUU11) | ((~iUU11) & (-4958)));
        int iUU12 = qd.UU();
        jSONObject.put(str3, str4.contains(TL.JU("!n:q\rD\u0001", s12, (short) ((iUU12 | (-6847)) & ((~iUU12) | (~(-6847)))))) || Build.PRODUCT.contains(C0520zr.VU("y\u001a\u0013", (short) (ZK.UU() ^ 24670))));
        int iUU13 = C0333iU.UU();
        short s13 = (short) (((~27133) & iUU13) | ((~iUU13) & 27133));
        int[] iArr6 = new int["%\u0016\"\u0018\u000f\u0019".length()];
        Xr xr6 = new Xr("%\u0016\"\u0018\u000f\u0019");
        int i13 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6);
            int i14 = (s13 & i13) + (s13 | i13);
            iArr6[i13] = abstractC0283bUUU6.kj((i14 & iBj4) + (i14 | iBj4));
            i13++;
        }
        jSONObject.put(new String(iArr6, 0, i13), Build.SERIAL);
        short sUU3 = (short) (Bf.UU() ^ (-17011));
        int[] iArr7 = new int["@DMID8O".length()];
        Xr xr7 = new Xr("@DMID8O");
        int i15 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            int i16 = (sUU3 & sUU3) + (sUU3 | sUU3);
            int i17 = (i16 & i15) + (i16 | i15);
            iArr7[i15] = abstractC0283bUUU7.kj((i17 & iBj5) + (i17 | iBj5));
            i15 = (i15 & 1) + (i15 | 1);
        }
        jSONObject.put(new String(iArr7, 0, i15), Build.DISPLAY);
        callbackContext.success(jSONObject);
        return true;
    }

    public String getBuildDisplay() {
        return Build.DISPLAY;
    }

    public String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public String getModel() {
        return Build.MODEL;
    }

    public String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    public String getPlatform() {
        if (isAmazonDevice()) {
            short sUU = (short) (ZK.UU() ^ 27808);
            int[] iArr = new int["JWHb\\\\\u0018RZdT_h".length()];
            Xr xr = new Xr("JWHb\\\\\u0018RZdT_h");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(((sUU | i) & ((~sUU) | (~i))) + abstractC0283bUUU.bj(iHm));
                i++;
            }
            return new String(iArr, 0, i);
        }
        int iUU = Xe.UU();
        short s = (short) (((~(-17524)) & iUU) | ((~iUU) & (-17524)));
        short sUU2 = (short) (Xe.UU() ^ (-16996));
        int[] iArr2 = new int["]\n~\f\b\u0001z".length()];
        Xr xr2 = new Xr("]\n~\f\b\u0001z");
        short s2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i2 = s + s2;
            iArr2[s2] = abstractC0283bUUU2.kj(((i2 & iBj) + (i2 | iBj)) - sUU2);
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        return new String(iArr2, 0, s2);
    }

    public String getProductName() {
        return Build.PRODUCT;
    }

    public String getSDKVersion() {
        return Build.VERSION.SDK;
    }

    public String getSerialNumber() {
        return Build.SERIAL;
    }

    public String getTimeZoneID() {
        return TimeZone.getDefault().getID();
    }

    public String getUuid() {
        ContentResolver contentResolver = this.f221cordova.getActivity().getContentResolver();
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-15809)) & ((~iUU) | (~(-15809))));
        int[] iArr = new int["o}t\u0004\u0002|xt\u007f{".length()];
        Xr xr = new Xr("o}t\u0004\u0002|xt\u007f{");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (s & s) + (s | s) + s;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - i2);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i ^ i5;
                i5 = (i & i5) << 1;
                i = i6;
            }
        }
        return Settings.Secure.getString(contentResolver, new String(iArr, 0, i));
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
        ContentResolver contentResolver = this.f221cordova.getActivity().getContentResolver();
        int iUU = qd.UU();
        short s = (short) ((iUU | (-20653)) & ((~iUU) | (~(-20653))));
        int iUU2 = qd.UU();
        short s2 = (short) (((~(-20414)) & iUU2) | ((~iUU2) & (-20414)));
        int[] iArr = new int["0<1>:3-'0*".length()];
        Xr xr = new Xr("0<1>:3-'0*");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + i;
            int i3 = (i2 & iBj) + (i2 | iBj);
            iArr[i] = abstractC0283bUUU.kj((i3 & s2) + (i3 | s2));
            i++;
        }
        uuid = Settings.Secure.getString(contentResolver, new String(iArr, 0, i));
    }

    public boolean isAmazonDevice() {
        String str = Build.MANUFACTURER;
        int iUU = ZK.UU();
        short s = (short) (((~7601) & iUU) | ((~iUU) & 7601));
        int[] iArr = new int["O|q\f\u0002\u0002".length()];
        Xr xr = new Xr("O|q\f\u0002\u0002");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i2 = (s & s) + (s | s);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i2 & i) + (i2 | i)));
            i++;
        }
        return str.equals(new String(iArr, 0, i));
    }

    public boolean isVirtual() {
        String str = Build.FINGERPRINT;
        int iUU = qd.UU();
        short s = (short) ((iUU | (-10742)) & ((~iUU) | (~(-10742))));
        int iUU2 = qd.UU();
        if (!str.contains(XW.jU("QzZ#f\u0011\u007f", s, (short) ((iUU2 | (-18997)) & ((~iUU2) | (~(-18997))))))) {
            String str2 = Build.PRODUCT;
            int iUU3 = Xe.UU();
            if (!str2.contains(uq.vU("aQW", (short) (((~(-30522)) & iUU3) | ((~iUU3) & (-30522)))))) {
                return false;
            }
        }
        return true;
    }
}
