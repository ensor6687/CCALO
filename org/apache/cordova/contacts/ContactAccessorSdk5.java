package org.apache.cordova.contacts;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.OperationApplicationException;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.Base64InputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.LOG;
import org.apache.cordova.contacts.ContactAccessor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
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
public class ContactAccessorSdk5 extends ContactAccessor {
    private static final String ASSET_URL_PREFIX;
    private static final String EMAIL_REGEXP;
    private static final long MAX_PHOTO_SIZE = 1048576;
    private static final Map<String, String> dbMap;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v291, types: [int] */
    /* JADX WARN: Type inference failed for: r0v381, types: [int] */
    /* JADX WARN: Type inference failed for: r0v389, types: [int] */
    static {
        int iUU = ZK.UU();
        EMAIL_REGEXP = uq.vU("|z\u0011\u007f}0\u0003\u0001tr", (short) ((iUU | 18981) & ((~iUU) | (~18981))));
        int iUU2 = GZ.UU();
        short s = (short) (((~10843) & iUU2) | ((~iUU2) & 10843));
        short sUU = (short) (GZ.UU() ^ 10313);
        int[] iArr = new int["x\u007f\f\rjgpxShcy\u007f\u0002\u0006\t3NVMd(".length()];
        Xr xr = new Xr("x\u007f\f\rjgpxShcy\u007f\u0002\u0006\t3NVMd(");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s2 * sUU) ^ s));
            int i = 1;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
        }
        ASSET_URL_PREFIX = new String(iArr, 0, s2);
        HashMap map = new HashMap();
        dbMap = map;
        short sUU2 = (short) (ZK.UU() ^ 9766);
        int iUU3 = ZK.UU();
        String strBU = C0368kv.BU("+'", sUU2, (short) (((~14943) & iUU3) | ((~iUU3) & 14943)));
        int iUU4 = qd.UU();
        map.put(strBU, QS.PU("Wb`eQRbLUO", (short) (((~(-22803)) & iUU4) | ((~iUU4) & (-22803)))));
        int iUU5 = Bf.UU();
        short s3 = (short) (((~(-16538)) & iUU5) | ((~iUU5) & (-16538)));
        int[] iArr2 = new int["xM+\u0007\u0015Fxo=<4".length()];
        Xr xr2 = new Xr("xM+\u0007\u0015Fxo=<4");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[i3 % C0495yd.UU.length];
            short s5 = s3;
            int i4 = s3;
            while (i4 != 0) {
                int i5 = s5 ^ i4;
                i4 = (s5 & i4) << 1;
                s5 = i5 == true ? 1 : 0;
            }
            int i6 = i3;
            while (i6 != 0) {
                int i7 = s5 ^ i6;
                i6 = (s5 & i6) << 1;
                s5 = i7 == true ? 1 : 0;
            }
            iArr2[i3] = abstractC0283bUUU2.kj((s4 ^ s5) + iBj);
            i3 = (i3 & 1) + (i3 | 1);
        }
        String str = new String(iArr2, 0, i3);
        int iUU6 = qd.UU();
        short s6 = (short) ((iUU6 | (-10745)) & ((~iUU6) | (~(-10745))));
        int iUU7 = qd.UU();
        map.put(str, LX.pU("r\u000e{Ag\u0019k#\fj-k", s6, (short) (((~(-2207)) & iUU7) | ((~iUU7) & (-2207)))));
        int iUU8 = C0478xe.UU();
        short s7 = (short) ((iUU8 | (-21081)) & ((~iUU8) | (~(-21081))));
        int[] iArr3 = new int["fZg`".length()];
        Xr xr3 = new Xr("fZg`");
        int i8 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s8 = s7;
            int i9 = i8;
            while (i9 != 0) {
                int i10 = s8 ^ i9;
                i9 = (s8 & i9) << 1;
                s8 = i10 == true ? 1 : 0;
            }
            iArr3[i8] = abstractC0283bUUU3.kj(iBj2 - s8);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i8 ^ i11;
                i11 = (i8 & i11) << 1;
                i8 = i12;
            }
        }
        String str2 = new String(iArr3, 0, i8);
        int iUU9 = Xe.UU();
        short s9 = (short) (((~(-27637)) & iUU9) | ((~iUU9) & (-27637)));
        int iUU10 = Xe.UU();
        short s10 = (short) ((iUU10 | (-10209)) & ((~iUU10) | (~(-10209))));
        int[] iArr4 = new int["ig{i:".length()];
        Xr xr4 = new Xr("ig{i:");
        int i13 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4) - (s9 + i13);
            iArr4[i13] = abstractC0283bUUU4.kj((iBj3 & s10) + (iBj3 | s10));
            i13++;
        }
        String str3 = new String(iArr4, 0, i13);
        map.put(str2, str3);
        int iUU11 = C0478xe.UU();
        short s11 = (short) ((iUU11 | (-21807)) & ((~iUU11) | (~(-21807))));
        int iUU12 = C0478xe.UU();
        map.put(TL.JU("?ev_+Trvh]e6**", s11, (short) ((iUU12 | (-30236)) & ((~iUU12) | (~(-30236))))), str3);
        int iUU13 = GZ.UU();
        short s12 = (short) (((~4838) & iUU13) | ((~iUU13) & 4838));
        int[] iArr5 = new int["\u000eQk\u0010HK&zOV]X<FF".length()];
        Xr xr5 = new Xr("\u000eQk\u0010HK&zOV]X<FF");
        short s13 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[s13] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (C0495yd.UU[s13 % C0495yd.UU.length] ^ (s12 + s13)));
            int i14 = 1;
            while (i14 != 0) {
                int i15 = s13 ^ i14;
                i14 = (s13 & i14) << 1;
                s13 = i15 == true ? 1 : 0;
            }
        }
        String str4 = new String(iArr5, 0, s13);
        int iUU14 = C0478xe.UU();
        short s14 = (short) ((iUU14 | (-4163)) & ((~iUU14) | (~(-4163))));
        int[] iArr6 = new int["WSeQ\"".length()];
        Xr xr6 = new Xr("WSeQ\"");
        short s15 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[s15] = abstractC0283bUUU6.kj(s14 + s15 + abstractC0283bUUU6.bj(iHm6));
            int i16 = 1;
            while (i16 != 0) {
                int i17 = s15 ^ i16;
                i16 = (s15 & i16) << 1;
                s15 = i17 == true ? 1 : 0;
            }
        }
        map.put(str4, new String(iArr6, 0, s15));
        int iUU15 = GZ.UU();
        String strKU = C0317gZ.KU("+\u001d(\u001ff\u001f ,\u001a\"\u0001\u0013\u001e\u0015", (short) (((~19929) & iUU15) | ((~iUU15) & 19929)));
        int iUU16 = qd.UU();
        map.put(strKU, C0300eb.QU("tp\u0003nF", (short) (((~(-23799)) & iUU16) | ((~iUU16) & (-23799)))));
        int iUU17 = ZK.UU();
        short s16 = (short) ((iUU17 | 8753) & ((~iUU17) | (~8753)));
        int iUU18 = ZK.UU();
        short s17 = (short) (((~6973) & iUU18) | ((~iUU18) & 6973));
        int[] iArr7 = new int["4&1(o.)#\")!\t\u001b&\u001d".length()];
        Xr xr7 = new Xr("4&1(o.)#\")!\t\u001b&\u001d");
        int i18 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj4 = abstractC0283bUUU7.bj(iHm7);
            short s18 = s16;
            int i19 = i18;
            while (i19 != 0) {
                int i20 = s18 ^ i19;
                i19 = (s18 & i19) << 1;
                s18 = i20 == true ? 1 : 0;
            }
            iArr7[i18] = abstractC0283bUUU7.kj(((s18 & iBj4) + (s18 | iBj4)) - s17);
            int i21 = 1;
            while (i21 != 0) {
                int i22 = i18 ^ i21;
                i21 = (i18 & i21) << 1;
                i18 = i22;
            }
        }
        String str5 = new String(iArr7, 0, i18);
        int iUU19 = C0478xe.UU();
        short s19 = (short) (((~(-17466)) & iUU19) | ((~iUU19) & (-17466)));
        int[] iArr8 = new int["\u001a\u0018,\u001an".length()];
        Xr xr8 = new Xr("\u001a\u0018,\u001an");
        int i23 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj5 = abstractC0283bUUU8.bj(iHm8);
            int i24 = (s19 & s19) + (s19 | s19) + s19;
            int i25 = i23;
            while (i25 != 0) {
                int i26 = i24 ^ i25;
                i25 = (i24 & i25) << 1;
                i24 = i26;
            }
            iArr8[i23] = abstractC0283bUUU8.kj(iBj5 - i24);
            i23++;
        }
        String str6 = new String(iArr8, 0, i23);
        map.put(str5, str6);
        int iUU20 = Xe.UU();
        short s20 = (short) ((iUU20 | (-25454)) & ((~iUU20) | (~(-25454))));
        int iUU21 = Xe.UU();
        String strGU = C0388nq.GU("\u0012\u0004\u000f\u0006M\u0007\r\u000b\u000b\r\u0003~\u0001ye\u0007xxz\t", s20, (short) (((~(-1226)) & iUU21) | ((~iUU21) & (-1226))));
        int iUU22 = C0478xe.UU();
        String strBU2 = C0470xS.bU("}{\u0010}Q", (short) ((iUU22 | (-24931)) & ((~iUU22) | (~(-24931)))));
        map.put(strGU, strBU2);
        short sUU3 = (short) (qd.UU() ^ (-24305));
        int iUU23 = qd.UU();
        short s21 = (short) ((iUU23 | (-12283)) & ((~iUU23) | (~(-12283))));
        int[] iArr9 = new int["\u000b4t=$$&+\u001bu\u0016vparC$\\1\r".length()];
        Xr xr9 = new Xr("\u000b4t=$$&+\u001bu\u0016vparC$\\1\r");
        short s22 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj6 = abstractC0283bUUU9.bj(iHm9);
            short s23 = C0495yd.UU[s22 % C0495yd.UU.length];
            short s24 = sUU3;
            int i27 = sUU3;
            while (i27 != 0) {
                int i28 = s24 ^ i27;
                i27 = (s24 & i27) << 1;
                s24 = i28 == true ? 1 : 0;
            }
            iArr9[s22] = abstractC0283bUUU9.kj((s23 ^ (s24 + (s22 * s21))) + iBj6);
            s22 = (s22 & 1) + (s22 | 1);
        }
        String str7 = new String(iArr9, 0, s22);
        short sUU4 = (short) (Xe.UU() ^ (-17512));
        int[] iArr10 = new int["\u0003~\u0015\u0001X".length()];
        Xr xr10 = new Xr("\u0003~\u0015\u0001X");
        short s25 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            iArr10[s25] = abstractC0283bUUU10.kj(abstractC0283bUUU10.bj(iHm10) - ((sUU4 | s25) & ((~sUU4) | (~s25))));
            s25 = (s25 & 1) + (s25 | 1);
        }
        map.put(str7, new String(iArr10, 0, s25));
        map.put(LK.qU("\u001c\u000bU(\u001ba=%", (short) (ZK.UU() ^ 26401), (short) (ZK.UU() ^ 17398)), str3);
        int iUU24 = qd.UU();
        short s26 = (short) (((~(-3736)) & iUU24) | ((~iUU24) & (-3736)));
        int iUU25 = qd.UU();
        map.put(C0368kv.BU("HAIIA+SLBFTV", s26, (short) ((iUU25 | (-20867)) & ((~iUU25) | (~(-20867))))), str3);
        short sUU5 = (short) (Xe.UU() ^ (-17734));
        int[] iArr11 = new int["vmsqgOul`bnn(oYckZ".length()];
        Xr xr11 = new Xr("vmsqgOul`bnn(oYckZ");
        int i29 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int iBj7 = abstractC0283bUUU11.bj(iHm11);
            int i30 = (sUU5 & sUU5) + (sUU5 | sUU5);
            int i31 = sUU5;
            while (i31 != 0) {
                int i32 = i30 ^ i31;
                i31 = (i30 & i31) << 1;
                i30 = i32;
            }
            int i33 = i29;
            while (i33 != 0) {
                int i34 = i30 ^ i33;
                i33 = (i30 & i33) << 1;
                i30 = i34;
            }
            while (iBj7 != 0) {
                int i35 = i30 ^ iBj7;
                iBj7 = (i30 & iBj7) << 1;
                i30 = i35;
            }
            iArr11[i29] = abstractC0283bUUU11.kj(i30);
            i29 = (i29 & 1) + (i29 | 1);
        }
        map.put(new String(iArr11, 0, i29), str3);
        int iUU26 = C0478xe.UU();
        map.put(Lq.xU("\u0015Mu\u0018|P", (short) ((iUU26 | (-8206)) & ((~iUU26) | (~(-8206))))), str3);
        int iUU27 = C0333iU.UU();
        short s27 = (short) (((~26207) & iUU27) | ((~iUU27) & 26207));
        int iUU28 = C0333iU.UU();
        map.put(LX.pU("=~\u001d`YBsW%~IZ", s27, (short) ((iUU28 | 29876) & ((~iUU28) | (~29876)))), str3);
        int iUU29 = C0478xe.UU();
        short s28 = (short) (((~(-29834)) & iUU29) | ((~iUU29) & (-29834)));
        int[] iArr12 = new int["ost\u0004w\u0007\bz\n".length()];
        Xr xr12 = new Xr("ost\u0004w\u0007\bz\n");
        int i36 = 0;
        while (xr12.zm()) {
            int iHm12 = xr12.hm();
            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
            iArr12[i36] = abstractC0283bUUU12.kj(abstractC0283bUUU12.bj(iHm12) - (s28 + i36));
            i36++;
        }
        map.put(new String(iArr12, 0, i36), str3);
        int iUU30 = ZK.UU();
        short s29 = (short) (((~7880) & iUU30) | ((~iUU30) & 7880));
        int iUU31 = ZK.UU();
        short s30 = (short) (((~5339) & iUU31) | ((~iUU31) & 5339));
        int[] iArr13 = new int["DHIXL[\\O^\u001aS]a]RfgYY".length()];
        Xr xr13 = new Xr("DHIXL[\\O^\u001aS]a]RfgYY");
        int i37 = 0;
        while (xr13.zm()) {
            int iHm13 = xr13.hm();
            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
            int iBj8 = abstractC0283bUUU13.bj(iHm13) - ((s29 & i37) + (s29 | i37));
            iArr13[i37] = abstractC0283bUUU13.kj((iBj8 & s30) + (iBj8 | s30));
            i37++;
        }
        map.put(new String(iArr13, 0, i37), str3);
        int iUU32 = ZK.UU();
        map.put(TL.JU("KS,\u001dbW4|mZ\td5\u000fcWx\u0019\u007f`6\u001dw", (short) ((iUU32 | 19069) & ((~iUU32) | (~19069))), (short) (ZK.UU() ^ 10931)), strBU2);
        int iUU33 = Bf.UU();
        short s31 = (short) ((iUU33 | (-13956)) & ((~iUU33) | (~(-13956))));
        int[] iArr14 = new int["<i[JL-AS&1mV\u0017gn\u0011SV".length()];
        Xr xr14 = new Xr("<i[JL-AS&1mV\u0017gn\u0011SV");
        int i38 = 0;
        while (xr14.zm()) {
            int iHm14 = xr14.hm();
            AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
            int iBj9 = abstractC0283bUUU14.bj(iHm14);
            short s32 = C0495yd.UU[i38 % C0495yd.UU.length];
            short s33 = s31;
            int i39 = i38;
            while (i39 != 0) {
                int i40 = s33 ^ i39;
                i39 = (s33 & i39) << 1;
                s33 = i40 == true ? 1 : 0;
            }
            iArr14[i38] = abstractC0283bUUU14.kj(iBj9 - (((~s33) & s32) | ((~s32) & s33)));
            i38 = (i38 & 1) + (i38 | 1);
        }
        String str8 = new String(iArr14, 0, i38);
        int iUU34 = Xe.UU();
        map.put(str8, ServiceConnectionC0361kT.gU("|x\u000bvK", (short) ((iUU34 | (-21320)) & ((~iUU34) | (~(-21320))))));
        int iUU35 = C0478xe.UU();
        String strKU2 = C0317gZ.KU("-/.;-:9*7p4&'(-+", (short) ((iUU35 | (-10256)) & ((~iUU35) | (~(-10256)))));
        int iUU36 = GZ.UU();
        short s34 = (short) ((iUU36 | 20801) & ((~iUU36) | (~20801)));
        int[] iArr15 = new int["$ 6\"s".length()];
        Xr xr15 = new Xr("$ 6\"s");
        int i41 = 0;
        while (xr15.zm()) {
            int iHm15 = xr15.hm();
            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
            iArr15[i41] = abstractC0283bUUU15.kj((((~i41) & s34) | ((~s34) & i41)) + abstractC0283bUUU15.bj(iHm15));
            i41 = (i41 & 1) + (i41 | 1);
        }
        map.put(strKU2, new String(iArr15, 0, i41));
        int iUU37 = GZ.UU();
        String strUU = C0290cX.uU("\u000b\r\f\u0019\u000b\u0018\u0017\b\u0015N\u0010\u000e\u0011\u0011|\u0007\\\b{{", (short) (((~2758) & iUU37) | ((~iUU37) & 2758)), (short) (GZ.UU() ^ 427));
        int iUU38 = C0333iU.UU();
        short s35 = (short) (((~30697) & iUU38) | ((~iUU38) & 30697));
        int[] iArr16 = new int["vt\tvO".length()];
        Xr xr16 = new Xr("vt\tvO");
        short s36 = 0;
        while (xr16.zm()) {
            int iHm16 = xr16.hm();
            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
            int iBj10 = abstractC0283bUUU16.bj(iHm16);
            short s37 = s35;
            int i42 = s35;
            while (i42 != 0) {
                int i43 = s37 ^ i42;
                i42 = (s37 & i42) << 1;
                s37 = i43 == true ? 1 : 0;
            }
            int i44 = s35;
            while (i44 != 0) {
                int i45 = s37 ^ i44;
                i44 = (s37 & i44) << 1;
                s37 = i45 == true ? 1 : 0;
            }
            iArr16[s36] = abstractC0283bUUU16.kj(iBj10 - (s37 + s36));
            int i46 = 1;
            while (i46 != 0) {
                int i47 = s36 ^ i46;
                i46 = (s36 & i46) << 1;
                s36 = i47 == true ? 1 : 0;
            }
        }
        map.put(strUU, new String(iArr16, 0, s36));
        short sUU6 = (short) (qd.UU() ^ (-1149));
        int iUU39 = qd.UU();
        String strGU2 = C0388nq.GU("+-,9+87(5n#.3+0-3", sUU6, (short) ((iUU39 | (-18333)) & ((~iUU39) | (~(-18333)))));
        int iUU40 = C0333iU.UU();
        short s38 = (short) (((~6482) & iUU40) | ((~iUU40) & 6482));
        int[] iArr17 = new int["\u001d\u001b/\u001dmm".length()];
        Xr xr17 = new Xr("\u001d\u001b/\u001dmm");
        int i48 = 0;
        while (xr17.zm()) {
            int iHm17 = xr17.hm();
            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
            int iBj11 = abstractC0283bUUU17.bj(iHm17);
            int i49 = s38 + s38;
            int i50 = i48;
            while (i50 != 0) {
                int i51 = i49 ^ i50;
                i50 = (i49 & i50) << 1;
                i49 = i51;
            }
            iArr17[i48] = abstractC0283bUUU17.kj(iBj11 - i49);
            i48++;
        }
        map.put(strGU2, new String(iArr17, 0, i48));
        int iUU41 = C0333iU.UU();
        map.put(XW.jU("\u000315", (short) (((~3030) & iUU41) | ((~iUU41) & 3030)), (short) (C0333iU.UU() ^ 17145)), str3);
        map.put(uq.vU("6;B}?+7A*", (short) (C0478xe.UU() ^ (-14037))), str3);
        int iUU42 = C0333iU.UU();
        short s39 = (short) ((iUU42 | 4381) & ((~iUU42) | (~4381)));
        int iUU43 = C0333iU.UU();
        map.put(LK.qU("/]\u001a:\u0017:\u0013$\u0003<m7c", s39, (short) (((~30859) & iUU43) | ((~iUU43) & 30859))), str3);
        int iUU44 = GZ.UU();
        short s40 = (short) (((~32495) & iUU44) | ((~iUU44) & 32495));
        int iUU45 = GZ.UU();
        short s41 = (short) (((~17979) & iUU45) | ((~iUU45) & 17979));
        int[] iArr18 = new int["FJ@;IEW?SIPPV\u0012SGTM".length()];
        Xr xr18 = new Xr("FJ@;IEW?SIPPV\u0012SGTM");
        int i52 = 0;
        while (xr18.zm()) {
            int iHm18 = xr18.hm();
            AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
            iArr18[i52] = abstractC0283bUUU18.kj((abstractC0283bUUU18.bj(iHm18) - ((s40 & i52) + (s40 | i52))) - s41);
            i52++;
        }
        map.put(new String(iArr18, 0, i52), str3);
        int iUU46 = qd.UU();
        short s42 = (short) ((iUU46 | (-16840)) & ((~iUU46) | (~(-16840))));
        int[] iArr19 = new int["QSG@LFV<NBGEI\u000388B2BC;2:?".length()];
        Xr xr19 = new Xr("QSG@LFV<NBGEI\u000388B2BC;2:?");
        int i53 = 0;
        while (xr19.zm()) {
            int iHm19 = xr19.hm();
            AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
            int iBj12 = abstractC0283bUUU19.bj(iHm19);
            int i54 = s42 + s42;
            int i55 = (i54 & s42) + (i54 | s42);
            int i56 = i53;
            while (i56 != 0) {
                int i57 = i55 ^ i56;
                i56 = (i55 & i56) << 1;
                i55 = i57;
            }
            iArr19[i53] = abstractC0283bUUU19.kj(i55 + iBj12);
            i53 = (i53 & 1) + (i53 | 1);
        }
        map.put(new String(iArr19, 0, i53), str6);
        int iUU47 = C0333iU.UU();
        short s43 = (short) (((~23620) & iUU47) | ((~iUU47) & 23620));
        int[] iArr20 = new int["m@\u0005]-d\b)jBD#R\u001d}W~b6".length()];
        Xr xr20 = new Xr("m@\u0005]-d\b)jBD#R\u001d}W~b6");
        int i58 = 0;
        while (xr20.zm()) {
            int iHm20 = xr20.hm();
            AbstractC0283bU abstractC0283bUUU20 = AbstractC0283bU.UU(iHm20);
            int iBj13 = abstractC0283bUUU20.bj(iHm20);
            short s44 = C0495yd.UU[i58 % C0495yd.UU.length];
            int i59 = (s43 & s43) + (s43 | s43) + i58;
            iArr20[i58] = abstractC0283bUUU20.kj((((~i59) & s44) | ((~s44) & i59)) + iBj13);
            i58 = (i58 & 1) + (i58 | 1);
        }
        map.put(new String(iArr20, 0, i58), strBU2);
        int iUU48 = Bf.UU();
        short s45 = (short) (((~(-23145)) & iUU48) | ((~iUU48) & (-23145)));
        int iUU49 = Bf.UU();
        short s46 = (short) ((iUU49 | (-5637)) & ((~iUU49) | (~(-5637))));
        int[] iArr21 = new int[";&k f%\\'".length()];
        Xr xr21 = new Xr(";&k f%\\'");
        short s47 = 0;
        while (xr21.zm()) {
            int iHm21 = xr21.hm();
            AbstractC0283bU abstractC0283bUUU21 = AbstractC0283bU.UU(iHm21);
            int iBj14 = abstractC0283bUUU21.bj(iHm21);
            short s48 = C0495yd.UU[s47 % C0495yd.UU.length];
            int i60 = s47 * s46;
            int i61 = (i60 & s45) + (i60 | s45);
            iArr21[s47] = abstractC0283bUUU21.kj(iBj14 - ((s48 | i61) & ((~s48) | (~i61))));
            int i62 = 1;
            while (i62 != 0) {
                int i63 = s47 ^ i62;
                i62 = (s47 & i62) << 1;
                s47 = i63 == true ? 1 : 0;
            }
        }
        String str9 = new String(iArr21, 0, s47);
        int iUU50 = ZK.UU();
        map.put(str9, C0470xS.UU("aZQ\u001cP^Udb]Y$Zmkmjn+gsen1fsszhk}ip\u0003r|\u0004", (short) (((~23597) & iUU50) | ((~iUU50) & 23597))));
        int iUU51 = KK.UU();
        short s49 = (short) ((iUU51 | (-20906)) & ((~iUU51) | (~(-20906))));
        int iUU52 = KK.UU();
        map.put(ServiceConnectionC0361kT.XU("9;A3", s49, (short) (((~(-6114)) & iUU52) | ((~iUU52) & (-6114)))), str3);
        int iUU53 = qd.UU();
        short s50 = (short) (((~(-8514)) & iUU53) | ((~iUU53) & (-8514)));
        int iUU54 = qd.UU();
        short s51 = (short) (((~(-17197)) & iUU54) | ((~iUU54) & (-17197)));
        int[] iArr22 = new int["+5?URi)|q\u0006\u001a\u0014".length()];
        Xr xr22 = new Xr("+5?URi)|q\u0006\u001a\u0014");
        short s52 = 0;
        while (xr22.zm()) {
            int iHm22 = xr22.hm();
            AbstractC0283bU abstractC0283bUUU22 = AbstractC0283bU.UU(iHm22);
            int iBj15 = abstractC0283bUUU22.bj(iHm22);
            int i64 = s52 * s51;
            int i65 = ((~s50) & i64) | ((~i64) & s50);
            iArr22[s52] = abstractC0283bUUU22.kj((i65 & iBj15) + (i65 | iBj15));
            int i66 = 1;
            while (i66 != 0) {
                int i67 = s52 ^ i66;
                i66 = (s52 & i66) << 1;
                s52 = i67 == true ? 1 : 0;
            }
        }
        String str10 = new String(iArr22, 0, s52);
        int iUU55 = C0478xe.UU();
        short s53 = (short) (((~(-26712)) & iUU55) | ((~iUU55) & (-26712)));
        int[] iArr23 = new int["J{a\u0005F\u001fCN)dc\r\u0010\u001a\ri-V:>\u0006#M\u000fx\r2a\u000b".length()];
        Xr xr23 = new Xr("J{a\u0005F\u001fCN)dc\r\u0010\u001a\ri-V:>\u0006#M\u000fx\r2a\u000b");
        short s54 = 0;
        while (xr23.zm()) {
            int iHm23 = xr23.hm();
            AbstractC0283bU abstractC0283bUUU23 = AbstractC0283bU.UU(iHm23);
            int iBj16 = abstractC0283bUUU23.bj(iHm23);
            short s55 = C0495yd.UU[s54 % C0495yd.UU.length];
            int i68 = s53 + s54;
            iArr23[s54] = abstractC0283bUUU23.kj(iBj16 - ((s55 | i68) & ((~s55) | (~i68))));
            s54 = (s54 & 1) + (s54 | 1);
        }
        map.put(str10, new String(iArr23, 0, s54));
        int iUU56 = KK.UU();
        map.put(ServiceConnectionC0361kT.gU("}yrx", (short) (((~(-23906)) & iUU56) | ((~iUU56) & (-23906)))), str3);
        int iUU57 = ZK.UU();
        map.put(C0317gZ.KU("ie^d\u001eeOYaP", (short) (((~29437) & iUU57) | ((~iUU57) & 29437))), str3);
    }

    public ContactAccessorSdk5(CordovaInterface cordovaInterface) {
        this.mApp = cordovaInterface;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v186, types: [int] */
    /* JADX WARN: Type inference failed for: r0v206, types: [int] */
    /* JADX WARN: Type inference failed for: r0v226, types: [int] */
    private JSONObject addressQuery(Cursor cursor) throws JSONException {
        short sUU = (short) (ZK.UU() ^ 18104);
        int[] iArr = new int["P}y\u0001ru\u0004\u0004Fifi|}vz".length()];
        Xr xr = new Xr("P}y\u0001ru\u0004\u0004Fifi|}vz");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = sUU ^ s;
            while (iBj != 0) {
                int i2 = i ^ iBj;
                iBj = (i & iBj) << 1;
                i = i2;
            }
            iArr[s] = abstractC0283bUUU.kj(i);
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s ^ i3;
                i3 = (s & i3) << 1;
                s = i4 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s);
        JSONObject jSONObject = new JSONObject();
        int iUU = GZ.UU();
        short s2 = (short) ((iUU | 26052) & ((~iUU) | (~26052)));
        int iUU2 = GZ.UU();
        short s3 = (short) (((~15134) & iUU2) | ((~iUU2) & 15134));
        int[] iArr2 = new int["nj|h8".length()];
        Xr xr2 = new Xr("nj|h8");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s4] = abstractC0283bUUU2.kj((((s2 & s4) + (s2 | s4)) + abstractC0283bUUU2.bj(iHm2)) - s3);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s4 ^ i5;
                i5 = (s4 & i5) << 1;
                s4 = i6 == true ? 1 : 0;
            }
        }
        try {
            int i7 = cursor.getInt(cursor.getColumnIndexOrThrow(new String(iArr2, 0, s4)));
            short sUU2 = (short) (qd.UU() ^ (-5455));
            int[] iArr3 = new int["\u000b\t\u001d\u000b]".length()];
            Xr xr3 = new Xr("\u000b\t\u001d\u000b]");
            int i8 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                short s5 = sUU2;
                int i9 = sUU2;
                while (i9 != 0) {
                    int i10 = s5 ^ i9;
                    i9 = (s5 & i9) << 1;
                    s5 = i10 == true ? 1 : 0;
                }
                iArr3[i8] = abstractC0283bUUU3.kj(iBj2 - ((s5 + sUU2) + i8));
                i8 = (i8 & 1) + (i8 | 1);
            }
            String string = cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr3, 0, i8)));
            if (i7 != 0) {
                if (i7 == 1) {
                    string = XW.jU("n\u00138M", (short) (KK.UU() ^ (-32291)), (short) (KK.UU() ^ (-26936)));
                } else if (i7 != 2) {
                    int iUU3 = Bf.UU();
                    short s6 = (short) (((~(-17757)) & iUU3) | ((~iUU3) & (-17757)));
                    int iUU4 = Bf.UU();
                    short s7 = (short) (((~(-25142)) & iUU4) | ((~iUU4) & (-25142)));
                    int[] iArr4 = new int["-1$ ,".length()];
                    Xr xr4 = new Xr("-1$ ,");
                    int i11 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj3 = s6 + i11 + abstractC0283bUUU4.bj(iHm4);
                        iArr4[i11] = abstractC0283bUUU4.kj((iBj3 & s7) + (iBj3 | s7));
                        i11++;
                    }
                    string = new String(iArr4, 0, i11);
                } else {
                    int iUU5 = qd.UU();
                    string = C0470xS.bU("\n\u0003\u0007\u0001", (short) (((~(-11252)) & iUU5) | ((~iUU5) & (-11252))));
                }
            }
            int iUU6 = C0333iU.UU();
            short s8 = (short) ((iUU6 | 26949) & ((~iUU6) | (~26949)));
            int[] iArr5 = new int["QK".length()];
            Xr xr5 = new Xr("QK");
            short s9 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr5[s9] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((s8 | s9) & ((~s8) | (~s9))));
                s9 = (s9 & 1) + (s9 | 1);
            }
            String str2 = new String(iArr5, 0, s9);
            short sUU3 = (short) (ZK.UU() ^ 10705);
            int iUU7 = ZK.UU();
            short s10 = (short) (((~20485) & iUU7) | ((~iUU7) & 20485));
            int[] iArr6 = new int["^3t".length()];
            Xr xr6 = new Xr("^3t");
            short s11 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj4 = abstractC0283bUUU6.bj(iHm6);
                int i12 = s11 * s10;
                iArr6[s11] = abstractC0283bUUU6.kj(iBj4 - (((~sUU3) & i12) | ((~i12) & sUU3)));
                int i13 = 1;
                while (i13 != 0) {
                    int i14 = s11 ^ i13;
                    i13 = (s11 & i13) << 1;
                    s11 = i14 == true ? 1 : 0;
                }
            }
            jSONObject.put(str2, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr6, 0, s11))));
            int iUU8 = Xe.UU();
            jSONObject.put(C0368kv.BU("\u0011\u0014\b\n", (short) ((iUU8 | (-32416)) & ((~iUU8) | (~(-32416)))), (short) (Xe.UU() ^ (-8110))), false);
            int iUU9 = C0478xe.UU();
            short s12 = (short) ((iUU9 | (-25451)) & ((~iUU9) | (~(-25451))));
            int[] iArr7 = new int["\u001b\u001f\u0015\t".length()];
            Xr xr7 = new Xr("\u001b\u001f\u0015\t");
            int i15 = 0;
            while (xr7.zm()) {
                int iHm7 = xr7.hm();
                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                int iBj5 = abstractC0283bUUU7.bj(iHm7);
                int i16 = (s12 & s12) + (s12 | s12) + s12;
                int i17 = i15;
                while (i17 != 0) {
                    int i18 = i16 ^ i17;
                    i17 = (i16 & i17) << 1;
                    i16 = i18;
                }
                iArr7[i15] = abstractC0283bUUU7.kj((i16 & iBj5) + (i16 | iBj5));
                i15 = (i15 & 1) + (i15 | 1);
            }
            jSONObject.put(new String(iArr7, 0, i15), string);
            int iUU10 = Xe.UU();
            String strXU = Lq.xU("^\u0010\u0005g#\u0004\u00108b", (short) ((iUU10 | (-19292)) & ((~iUU10) | (~(-19292)))));
            int iUU11 = Bf.UU();
            short s13 = (short) ((iUU11 | (-22693)) & ((~iUU11) | (~(-22693))));
            short sUU4 = (short) (Bf.UU() ^ (-8060));
            int[] iArr8 = new int["uY$4d".length()];
            Xr xr8 = new Xr("uY$4d");
            short s14 = 0;
            while (xr8.zm()) {
                int iHm8 = xr8.hm();
                AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                int iBj6 = abstractC0283bUUU8.bj(iHm8);
                short s15 = C0495yd.UU[s14 % C0495yd.UU.length];
                int i19 = (s14 * sUU4) + s13;
                iArr8[s14] = abstractC0283bUUU8.kj(iBj6 - (((~i19) & s15) | ((~s15) & i19)));
                s14 = (s14 & 1) + (s14 | 1);
            }
            jSONObject.put(strXU, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr8, 0, s14))));
            int iUU12 = Bf.UU();
            short s16 = (short) ((iUU12 | (-7754)) & ((~iUU12) | (~(-7754))));
            int[] iArr9 = new int["dfeYZj8\\]l`op".length()];
            Xr xr9 = new Xr("dfeYZj8\\]l`op");
            int i20 = 0;
            while (xr9.zm()) {
                int iHm9 = xr9.hm();
                AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                int iBj7 = abstractC0283bUUU9.bj(iHm9);
                short s17 = s16;
                int i21 = i20;
                while (i21 != 0) {
                    int i22 = s17 ^ i21;
                    i21 = (s17 & i21) << 1;
                    s17 = i22 == true ? 1 : 0;
                }
                iArr9[i20] = abstractC0283bUUU9.kj(iBj7 - s17);
                i20 = (i20 & 1) + (i20 | 1);
            }
            String str3 = new String(iArr9, 0, i20);
            int iUU13 = Bf.UU();
            short s18 = (short) ((iUU13 | (-2043)) & ((~iUU13) | (~(-2043))));
            int iUU14 = Bf.UU();
            jSONObject.put(str3, cursor.getString(cursor.getColumnIndexOrThrow(ServiceConnectionC0361kT.XU("75I7\u000b", s18, (short) (((~(-28707)) & iUU14) | ((~iUU14) & (-28707)))))));
            short sUU5 = (short) (GZ.UU() ^ 13805);
            int iUU15 = GZ.UU();
            short s19 = (short) (((~24543) & iUU15) | ((~iUU15) & 24543));
            int[] iArr10 = new int["\u0006g*H\"\u007f\u001a}".length()];
            Xr xr10 = new Xr("\u0006g*H\"\u007f\u001a}");
            int i23 = 0;
            while (xr10.zm()) {
                int iHm10 = xr10.hm();
                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                int iBj8 = abstractC0283bUUU10.bj(iHm10);
                int i24 = i23 * s19;
                iArr10[i23] = abstractC0283bUUU10.kj(((i24 | sUU5) & ((~i24) | (~sUU5))) + iBj8);
                i23++;
            }
            jSONObject.put(new String(iArr10, 0, i23), cursor.getString(cursor.getColumnIndexOrThrow(C0520zr.VU("n\u0013Xio", (short) (C0333iU.UU() ^ 19839)))));
            int iUU16 = ZK.UU();
            short s20 = (short) ((iUU16 | 20139) & ((~iUU16) | (~20139)));
            int[] iArr11 = new int["\u001f\u0011\u0012\u0013\u0018\u0016".length()];
            Xr xr11 = new Xr("\u001f\u0011\u0012\u0013\u0018\u0016");
            short s21 = 0;
            while (xr11.zm()) {
                int iHm11 = xr11.hm();
                AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                int iBj9 = abstractC0283bUUU11.bj(iHm11);
                int i25 = s20 + s21;
                iArr11[s21] = abstractC0283bUUU11.kj((i25 & iBj9) + (i25 | iBj9));
                s21 = (s21 & 1) + (s21 | 1);
            }
            String str4 = new String(iArr11, 0, s21);
            int iUU17 = GZ.UU();
            jSONObject.put(str4, cursor.getString(cursor.getColumnIndexOrThrow(C0317gZ.KU("LHZF\u001c", (short) (((~22427) & iUU17) | ((~iUU17) & 22427))))));
            short sUU6 = (short) (KK.UU() ^ (-1210));
            int[] iArr12 = new int["\u000f\r\u0014\u0014\u0004\u000eg\u0013\u000b\u000b".length()];
            Xr xr12 = new Xr("\u000f\r\u0014\u0014\u0004\u000eg\u0013\u000b\u000b");
            int i26 = 0;
            while (xr12.zm()) {
                int iHm12 = xr12.hm();
                AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                iArr12[i26] = abstractC0283bUUU12.kj((sUU6 ^ i26) + abstractC0283bUUU12.bj(iHm12));
                i26++;
            }
            String str5 = new String(iArr12, 0, i26);
            int iUU18 = qd.UU();
            short s22 = (short) (((~(-9606)) & iUU18) | ((~iUU18) & (-9606)));
            int iUU19 = qd.UU();
            short s23 = (short) ((iUU19 | (-29421)) & ((~iUU19) | (~(-29421))));
            int[] iArr13 = new int["gcua8".length()];
            Xr xr13 = new Xr("gcua8");
            int i27 = 0;
            while (xr13.zm()) {
                int iHm13 = xr13.hm();
                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                int iBj10 = abstractC0283bUUU13.bj(iHm13);
                int i28 = (s22 & i27) + (s22 | i27);
                iArr13[i27] = abstractC0283bUUU13.kj(((i28 & iBj10) + (i28 | iBj10)) - s23);
                i27++;
            }
            jSONObject.put(str5, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr13, 0, i27))));
            short sUU7 = (short) (GZ.UU() ^ 7264);
            int[] iArr14 = new int[",9@:A@H".length()];
            Xr xr14 = new Xr(",9@:A@H");
            int i29 = 0;
            while (xr14.zm()) {
                int iHm14 = xr14.hm();
                AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                int iBj11 = abstractC0283bUUU14.bj(iHm14);
                int i30 = sUU7 + sUU7;
                int i31 = (i30 & sUU7) + (i30 | sUU7);
                int i32 = i29;
                while (i32 != 0) {
                    int i33 = i31 ^ i32;
                    i32 = (i31 & i32) << 1;
                    i31 = i33;
                }
                iArr14[i29] = abstractC0283bUUU14.kj(iBj11 - i31);
                i29++;
            }
            String str6 = new String(iArr14, 0, i29);
            int iUU20 = Xe.UU();
            short s24 = (short) ((iUU20 | (-18826)) & ((~iUU20) | (~(-18826))));
            int iUU21 = Xe.UU();
            short s25 = (short) (((~(-21172)) & iUU21) | ((~iUU21) & (-21172)));
            int[] iArr15 = new int["WSeQ \u001e".length()];
            Xr xr15 = new Xr("WSeQ \u001e");
            int i34 = 0;
            while (xr15.zm()) {
                int iHm15 = xr15.hm();
                AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                int iBj12 = abstractC0283bUUU15.bj(iHm15);
                short s26 = s24;
                int i35 = i34;
                while (i35 != 0) {
                    int i36 = s26 ^ i35;
                    i35 = (s26 & i35) << 1;
                    s26 = i36 == true ? 1 : 0;
                }
                int i37 = s26 + iBj12;
                int i38 = s25;
                while (i38 != 0) {
                    int i39 = i37 ^ i38;
                    i38 = (i37 & i38) << 1;
                    i37 = i39;
                }
                iArr15[i34] = abstractC0283bUUU15.kj(i37);
                int i40 = 1;
                while (i40 != 0) {
                    int i41 = i34 ^ i40;
                    i40 = (i34 & i40) << 1;
                    i34 = i41;
                }
            }
            jSONObject.put(str6, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr15, 0, i34))));
        } catch (IllegalArgumentException e) {
            LOG.e(str, e.getMessage(), e);
        } catch (JSONException e2) {
            LOG.e(str, e2.getMessage(), e2);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [int] */
    /* JADX WARN: Type inference failed for: r0v65, types: [int] */
    private ContactAccessor.WhereOptions buildIdClause(Set<String> set, String str, boolean z) {
        ContactAccessor.WhereOptions whereOptions = new ContactAccessor.WhereOptions();
        short sUU = (short) (Xe.UU() ^ (-7026));
        int[] iArr = new int["?".length()];
        Xr xr = new Xr("?");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU);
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
        if (str.equals(new String(iArr, 0, i)) && !z) {
            int iUU = KK.UU();
            short s = (short) (((~(-10495)) & iUU) | ((~iUU) & (-10495)));
            int iUU2 = KK.UU();
            whereOptions.setWhere(XW.jU("|/m\u0016/\u0014:D E\u0004Fl4E?\niU)", s, (short) ((iUU2 | (-8880)) & ((~iUU2) | (~(-8880))))));
            whereOptions.setWhereArgs(new String[]{str});
            return whereOptions;
        }
        Iterator<String> it2 = set.iterator();
        int iUU3 = KK.UU();
        StringBuffer stringBuffer = new StringBuffer(uq.vU("$", (short) (((~(-30260)) & iUU3) | ((~iUU3) & (-30260)))));
        while (it2.hasNext()) {
            int iUU4 = GZ.UU();
            short s2 = (short) (((~15847) & iUU4) | ((~iUU4) & 15847));
            short sUU2 = (short) (GZ.UU() ^ 22935);
            int[] iArr2 = new int["\u0004".length()];
            Xr xr2 = new Xr("\u0004");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i7 = s3 * sUU2;
                iArr2[s3] = abstractC0283bUUU2.kj(iBj2 - (((~s2) & i7) | ((~i7) & s2)));
                s3 = (s3 & 1) + (s3 | 1);
            }
            String str2 = new String(iArr2, 0, s3);
            stringBuffer.append(str2 + it2.next() + str2);
            if (it2.hasNext()) {
                short sUU3 = (short) (C0478xe.UU() ^ (-10972));
                int iUU5 = C0478xe.UU();
                stringBuffer.append(C0368kv.BU("'", sUU3, (short) (((~(-2610)) & iUU5) | ((~iUU5) & (-2610)))));
            }
        }
        int iUU6 = C0333iU.UU();
        stringBuffer.append(QS.PU("g", (short) ((iUU6 | 13147) & ((~iUU6) | (~13147)))));
        int iUU7 = KK.UU();
        short s4 = (short) (((~(-12350)) & iUU7) | ((~iUU7) & (-12350)));
        int[] iArr3 = new int["U9\bl4Z\u0016#cQ\u0011\u0012\u0002K".length()];
        Xr xr3 = new Xr("U9\bl4Z\u0016#cQ\u0011\u0012\u0002K");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
            short s7 = s4;
            int i8 = s4;
            while (i8 != 0) {
                int i9 = s7 ^ i8;
                i8 = (s7 & i8) << 1;
                s7 = i9 == true ? 1 : 0;
            }
            int i10 = s7 + s5;
            int i11 = ((~i10) & s6) | ((~s6) & i10);
            iArr3[s5] = abstractC0283bUUU3.kj((i11 & iBj3) + (i11 | iBj3));
            s5 = (s5 & 1) + (s5 | 1);
        }
        whereOptions.setWhere(new String(iArr3, 0, s5) + stringBuffer.toString());
        whereOptions.setWhereArgs(null);
        return whereOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0bc7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0bfe  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0c4a A[LOOP:39: B:216:0x0c44->B:218:0x0c4a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0c8a  */
    /* JADX WARN: Type inference failed for: r0v486, types: [int] */
    /* JADX WARN: Type inference failed for: r0v492, types: [int] */
    /* JADX WARN: Type inference failed for: r0v499, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.apache.cordova.contacts.ContactAccessor.WhereOptions buildWhereClause(org.json.JSONArray r34, java.lang.String r35, boolean r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.contacts.ContactAccessorSdk5.buildWhereClause(org.json.JSONArray, java.lang.String, boolean):org.apache.cordova.contacts.ContactAccessor$WhereOptions");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1002, types: [int] */
    /* JADX WARN: Type inference failed for: r0v109, types: [int] */
    /* JADX WARN: Type inference failed for: r0v116, types: [int] */
    /* JADX WARN: Type inference failed for: r0v134, types: [int] */
    /* JADX WARN: Type inference failed for: r0v332, types: [int] */
    /* JADX WARN: Type inference failed for: r0v586, types: [int] */
    /* JADX WARN: Type inference failed for: r0v592, types: [int] */
    /* JADX WARN: Type inference failed for: r0v737, types: [int] */
    /* JADX WARN: Type inference failed for: r0v755, types: [int] */
    /* JADX WARN: Type inference failed for: r0v864, types: [int] */
    /* JADX WARN: Type inference failed for: r0v989, types: [int] */
    private String createNewContact(JSONObject jSONObject, String str, String str2) throws JSONException, IOException, RemoteException, OperationApplicationException {
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-21014)) & ((~iUU) | (~(-21014))));
        int[] iArr = new int["(SXNE\u007fMMQ{B?Mw<C6=?E".length()];
        Xr xr = new Xr("(SXNE\u007fMMQ{B?Mw<C6=?E");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (s & s2) + (s | s2);
            iArr[s2] = abstractC0283bUUU.kj((i & iBj) + (i | iBj));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr, 0, s2);
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
        int iUU2 = KK.UU();
        arrayList.add(builderNewInsert.withValue(C0317gZ.KU("\u0011\u0012\u0011\u001c!\u0019\u001e\b\u001c \u0016\n", (short) (((~(-12381)) & iUU2) | ((~iUU2) & (-12381)))), str).withValue(C0300eb.QU("\u000e\u0011\u000e\u001b\u001e\u0018\u001b\u0007#\u0017 \u0019", (short) (qd.UU() ^ (-7388))), str2).build());
        int iUU3 = qd.UU();
        short s3 = (short) (((~(-12280)) & iUU3) | ((~iUU3) & (-12280)));
        int iUU4 = qd.UU();
        short s4 = (short) (((~(-23196)) & iUU4) | ((~iUU4) & (-23196)));
        int[] iArr2 = new int["i[f]".length()];
        Xr xr2 = new Xr("i[f]");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s5] = abstractC0283bUUU2.kj((((s3 & s5) + (s3 | s5)) + abstractC0283bUUU2.bj(iHm2)) - s4);
            s5 = (s5 & 1) + (s5 | 1);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(new String(iArr2, 0, s5));
        int iUU5 = Xe.UU();
        ContactAccessorSdk5 contactAccessorSdk5 = this;
        String jsonString = contactAccessorSdk5.getJsonString(jSONObject, C0470xS.kU(".4?=:0I\u001f3@9", (short) ((iUU5 | (-27380)) & ((~iUU5) | (~(-27380))))));
        int iUU6 = ZK.UU();
        short s6 = (short) (((~3184) & iUU6) | ((~iUU6) & 3184));
        int iUU7 = ZK.UU();
        short s7 = (short) ((iUU7 | 3246) & ((~iUU7) | (~3246)));
        int[] iArr3 = new int["rn\u0001l<".length()];
        Xr xr3 = new Xr("rn\u0001l<");
        short s8 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = s6 + s8 + abstractC0283bUUU3.bj(iHm3);
            iArr3[s8] = abstractC0283bUUU3.kj((iBj2 & s7) + (iBj2 | s7));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s8 ^ i4;
                i4 = (s8 & i4) << 1;
                s8 = i5 == true ? 1 : 0;
            }
        }
        String str4 = new String(iArr3, 0, s8);
        int iUU8 = Xe.UU();
        String strBU = C0470xS.bU("jh|j;", (short) ((iUU8 | (-5280)) & ((~iUU8) | (~(-5280)))));
        int iUU9 = Bf.UU();
        short s9 = (short) ((iUU9 | (-21741)) & ((~iUU9) | (~(-21741))));
        short sUU = (short) (Bf.UU() ^ (-10668));
        int[] iArr4 = new int["j{dA}`6\u000f".length()];
        Xr xr4 = new Xr("j{dA}`6\u000f");
        short s10 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s11 = C0495yd.UU[s10 % C0495yd.UU.length];
            short s12 = s9;
            int i6 = s9;
            while (i6 != 0) {
                int i7 = s12 ^ i6;
                i6 = (s12 & i6) << 1;
                s12 = i7 == true ? 1 : 0;
            }
            int i8 = s10 * sUU;
            while (i8 != 0) {
                int i9 = s12 ^ i8;
                i8 = (s12 & i8) << 1;
                s12 = i9 == true ? 1 : 0;
            }
            int i10 = s11 ^ s12;
            iArr4[s10] = abstractC0283bUUU4.kj((i10 & iBj3) + (i10 | iBj3));
            s10 = (s10 & 1) + (s10 | 1);
        }
        String str5 = new String(iArr4, 0, s10);
        int iUU10 = C0478xe.UU();
        String strVU = uq.vU("-\u001d0\u0019\"/+2\u0014\u0017%\u0011 \u001c", (short) ((iUU10 | (-28275)) & ((~iUU10) | (~(-28275)))));
        int iUU11 = ZK.UU();
        short s13 = (short) (((~30738) & iUU11) | ((~iUU11) & 30738));
        int iUU12 = ZK.UU();
        short s14 = (short) (((~14305) & iUU12) | ((~iUU12) & 14305));
        int[] iArr5 = new int["&\u0004snLCE9w\u000f\u007fvujWO".length()];
        Xr xr5 = new Xr("&\u0004snLCE9w\u000f\u007fvujWO");
        short s15 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[s15] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((s15 * s14) ^ s13));
            int i11 = 1;
            while (i11 != 0) {
                int i12 = s15 ^ i11;
                i11 = (s15 & i11) << 1;
                s15 = i12 == true ? 1 : 0;
            }
        }
        String str6 = new String(iArr5, 0, s15);
        if (jsonString == null && jSONObjectOptJSONObject == null) {
            int iUU13 = C0478xe.UU();
            short s16 = (short) (((~(-6670)) & iUU13) | ((~iUU13) & (-6670)));
            int iUU14 = C0478xe.UU();
            short s17 = (short) ((iUU14 | (-974)) & ((~iUU14) | (~(-974))));
            int[] iArr6 = new int[")W]R\u000b\u000e[O\\U\u0013\u0012TbY\u0016\u0019\\bmkh^wMang%$uxvxn|\u007fur\u0002/q\u0004w3y\u0003\u0007\f\u0012".length()];
            Xr xr6 = new Xr(")W]R\u000b\u000e[O\\U\u0013\u0012TbY\u0016\u0019\\bmkh^wMang%$uxvxn|\u007fur\u0002/q\u0004w3y\u0003\u0007\f\u0012");
            int i13 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj4 = abstractC0283bUUU6.bj(iHm6);
                short s18 = s16;
                int i14 = i13;
                while (i14 != 0) {
                    int i15 = s18 ^ i14;
                    i14 = (s18 & i14) << 1;
                    s18 = i15 == true ? 1 : 0;
                }
                iArr6[i13] = abstractC0283bUUU6.kj((iBj4 - s18) - s17);
                int i16 = 1;
                while (i16 != 0) {
                    int i17 = i13 ^ i16;
                    i16 = (i13 & i16) << 1;
                    i13 = i17;
                }
            }
            LOG.d(str6, new String(iArr6, 0, i13));
        } else {
            ContentProviderOperation.Builder builderWithValueBackReference = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(strVU, 0);
            short sUU2 = (short) (GZ.UU() ^ 29969);
            int[] iArr7 = new int["i`U\u001eP\\Q^ZSM\u0016J[WWRT\u000fISCJ\u000bI;F=".length()];
            Xr xr7 = new Xr("i`U\u001eP\\Q^ZSM\u0016J[WWRT\u000fISCJ\u000bI;F=");
            int i18 = 0;
            while (xr7.zm()) {
                int iHm7 = xr7.hm();
                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                int iBj5 = abstractC0283bUUU7.bj(iHm7);
                int i19 = (sUU2 & sUU2) + (sUU2 | sUU2);
                int i20 = (i19 & sUU2) + (i19 | sUU2);
                int i21 = i18;
                while (i21 != 0) {
                    int i22 = i20 ^ i21;
                    i21 = (i20 & i21) << 1;
                    i20 = i22;
                }
                iArr7[i18] = abstractC0283bUUU7.kj(i20 + iBj5);
                i18++;
            }
            ContentProviderOperation.Builder builderWithValue = builderWithValueBackReference.withValue(str5, new String(iArr7, 0, i18)).withValue(strBU, jsonString);
            int iUU15 = qd.UU();
            short s19 = (short) ((iUU15 | (-10900)) & ((~iUU15) | (~(-10900))));
            int[] iArr8 = new int["\u001a:z\u001cyd\u0013oWP".length()];
            Xr xr8 = new Xr("\u001a:z\u001cyd\u0013oWP");
            int i23 = 0;
            while (xr8.zm()) {
                int iHm8 = xr8.hm();
                AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                int iBj6 = abstractC0283bUUU8.bj(iHm8);
                short s20 = C0495yd.UU[i23 % C0495yd.UU.length];
                short s21 = s19;
                int i24 = s19;
                while (i24 != 0) {
                    int i25 = s21 ^ i24;
                    i24 = (s21 & i24) << 1;
                    s21 = i25 == true ? 1 : 0;
                }
                int i26 = i23;
                while (i26 != 0) {
                    int i27 = s21 ^ i26;
                    i26 = (s21 & i26) << 1;
                    s21 = i27 == true ? 1 : 0;
                }
                int i28 = (s20 | s21) & ((~s20) | (~s21));
                while (iBj6 != 0) {
                    int i29 = i28 ^ iBj6;
                    iBj6 = (i28 & iBj6) << 1;
                    i28 = i29;
                }
                iArr8[i23] = abstractC0283bUUU8.kj(i28);
                i23++;
            }
            String jsonString2 = contactAccessorSdk5.getJsonString(jSONObjectOptJSONObject, new String(iArr8, 0, i23));
            int iUU16 = C0333iU.UU();
            short s22 = (short) ((iUU16 | 16481) & ((~iUU16) | (~16481)));
            int iUU17 = C0333iU.UU();
            short s23 = (short) ((iUU17 | 2790) & ((~iUU17) | (~2790)));
            int[] iArr9 = new int["b\u0013$qo".length()];
            Xr xr9 = new Xr("b\u0013$qo");
            short s24 = 0;
            while (xr9.zm()) {
                int iHm9 = xr9.hm();
                AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                int iBj7 = abstractC0283bUUU9.bj(iHm9);
                short s25 = C0495yd.UU[s24 % C0495yd.UU.length];
                int i30 = s24 * s23;
                int i31 = (i30 & s22) + (i30 | s22);
                iArr9[s24] = abstractC0283bUUU9.kj(iBj7 - ((s25 | i31) & ((~s25) | (~i31))));
                s24 = (s24 & 1) + (s24 | 1);
            }
            ContentProviderOperation.Builder builderWithValue2 = builderWithValue.withValue(new String(iArr9, 0, s24), jsonString2);
            int iUU18 = KK.UU();
            String jsonString3 = contactAccessorSdk5.getJsonString(jSONObjectOptJSONObject, C0470xS.UU("_\\XYb\\FZg`", (short) ((iUU18 | (-1837)) & ((~iUU18) | (~(-1837))))));
            int iUU19 = Bf.UU();
            short s26 = (short) ((iUU19 | (-20482)) & ((~iUU19) | (~(-20482))));
            int iUU20 = Bf.UU();
            ContentProviderOperation.Builder builderWithValue3 = builderWithValue2.withValue(ServiceConnectionC0361kT.XU("\u001e\u001c0\u001er", s26, (short) (((~(-11902)) & iUU20) | ((~iUU20) & (-11902)))), jsonString3);
            int iUU21 = C0333iU.UU();
            short s27 = (short) ((iUU21 | 18680) & ((~iUU21) | (~18680)));
            short sUU3 = (short) (C0333iU.UU() ^ 16800);
            int[] iArr10 = new int["S~A5w|\u0005ZG".length()];
            Xr xr10 = new Xr("S~A5w|\u0005ZG");
            short s28 = 0;
            while (xr10.zm()) {
                int iHm10 = xr10.hm();
                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                int iBj8 = abstractC0283bUUU10.bj(iHm10);
                int i32 = s28 * sUU3;
                int i33 = ((~s27) & i32) | ((~i32) & s27);
                iArr10[s28] = abstractC0283bUUU10.kj((i33 & iBj8) + (i33 | iBj8));
                int i34 = 1;
                while (i34 != 0) {
                    int i35 = s28 ^ i34;
                    i34 = (s28 & i34) << 1;
                    s28 = i35 == true ? 1 : 0;
                }
            }
            ContentProviderOperation.Builder builderWithValue4 = builderWithValue3.withValue(str4, contactAccessorSdk5.getJsonString(jSONObjectOptJSONObject, new String(iArr10, 0, s28)));
            int iUU22 = Xe.UU();
            String jsonString4 = contactAccessorSdk5.getJsonString(jSONObjectOptJSONObject, C0520zr.VU("xN[\u0001$M:\u000e\\Im~PYP", (short) ((iUU22 | (-22293)) & ((~iUU22) | (~(-22293))))));
            int iUU23 = C0333iU.UU();
            short s29 = (short) (((~9186) & iUU23) | ((~iUU23) & 9186));
            int[] iArr11 = new int[".*<(y".length()];
            Xr xr11 = new Xr(".*<(y");
            short s30 = 0;
            while (xr11.zm()) {
                int iHm11 = xr11.hm();
                AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                int iBj9 = abstractC0283bUUU11.bj(iHm11);
                int i36 = (s29 & s30) + (s29 | s30);
                iArr11[s30] = abstractC0283bUUU11.kj((i36 & iBj9) + (i36 | iBj9));
                s30 = (s30 & 1) + (s30 | 1);
            }
            ContentProviderOperation.Builder builderWithValue5 = builderWithValue4.withValue(new String(iArr11, 0, s30), jsonString4);
            String jsonString5 = contactAccessorSdk5.getJsonString(jSONObjectOptJSONObject, C0317gZ.KU("JPNNPFBD=,M=<>L", (short) (GZ.UU() ^ 20497)));
            short sUU4 = (short) (qd.UU() ^ (-21691));
            int[] iArr12 = new int["A=O;\u000f".length()];
            Xr xr12 = new Xr("A=O;\u000f");
            short s31 = 0;
            while (xr12.zm()) {
                int iHm12 = xr12.hm();
                AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                iArr12[s31] = abstractC0283bUUU12.kj((sUU4 ^ s31) + abstractC0283bUUU12.bj(iHm12));
                s31 = (s31 & 1) + (s31 | 1);
            }
            arrayList.add(builderWithValue5.withValue(new String(iArr12, 0, s31), jsonString5).build());
        }
        short sUU5 = (short) (C0478xe.UU() ^ (-20144));
        short sUU6 = (short) (C0478xe.UU() ^ (-8435));
        int[] iArr13 = new int["g^dbX@f]QS__".length()];
        Xr xr13 = new Xr("g^dbX@f]QS__");
        int i37 = 0;
        while (xr13.zm()) {
            int iHm13 = xr13.hm();
            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
            int iBj10 = abstractC0283bUUU13.bj(iHm13);
            short s32 = sUU5;
            int i38 = i37;
            while (i38 != 0) {
                int i39 = s32 ^ i38;
                i38 = (s32 & i38) << 1;
                s32 = i39 == true ? 1 : 0;
            }
            while (iBj10 != 0) {
                int i40 = s32 ^ iBj10;
                iBj10 = (s32 & iBj10) << 1;
                s32 = i40 == true ? 1 : 0;
            }
            iArr13[i37] = abstractC0283bUUU13.kj(s32 - sUU6);
            i37++;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(new String(iArr13, 0, i37));
            if (jSONArray != null) {
                for (int i41 = 0; i41 < jSONArray.length(); i41 = (i41 & 1) + (i41 | 1)) {
                    if (!jSONArray.isNull(i41)) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray.get(i41);
                        contactAccessorSdk5 = contactAccessorSdk5;
                        ContentProviderOperation.Builder builderNewInsert2 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                        int iUU24 = ZK.UU();
                        short s33 = (short) (((~225) & iUU24) | ((~iUU24) & 225));
                        int[] iArr14 = new int["G7N7<IIP>AS?JF".length()];
                        Xr xr14 = new Xr("G7N7<IIP>AS?JF");
                        int i42 = 0;
                        while (xr14.zm()) {
                            int iHm14 = xr14.hm();
                            AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                            int iBj11 = abstractC0283bUUU14.bj(iHm14);
                            s33 = s33;
                            int i43 = s33 + s33;
                            int i44 = s33;
                            while (i44 != 0) {
                                int i45 = i43 ^ i44;
                                i44 = (i43 & i44) << 1;
                                i43 = i45;
                            }
                            iArr14[i42] = abstractC0283bUUU14.kj(iBj11 - ((i43 & i42) + (i43 | i42)));
                            i42 = (i42 & 1) + (i42 | 1);
                        }
                        ContentProviderOperation.Builder builderWithValueBackReference2 = builderNewInsert2.withValueBackReference(new String(iArr14, 0, i42), 0);
                        short sUU7 = (short) (ZK.UU() ^ 2911);
                        int iUU25 = ZK.UU();
                        String strGU = C0388nq.GU("jeh_mqg[", sUU7, (short) ((iUU25 | 28310) & ((~iUU25) | (~28310))));
                        int iUU26 = Bf.UU();
                        ContentProviderOperation.Builder builderWithValue6 = builderWithValueBackReference2.withValue(strGU, C0470xS.bU("WPG\u0012FTKZXSO\u001aPcac`d!]i[d'ibjjb]u2", (short) (((~(-28202)) & iUU26) | ((~iUU26) & (-28202)))));
                        int iUU27 = qd.UU();
                        String jsonString6 = contactAccessorSdk5.getJsonString(jSONObject2, XW.jU("=9Cgv", (short) ((iUU27 | (-30131)) & ((~iUU27) | (~(-30131)))), (short) (qd.UU() ^ (-13470))));
                        int iUU28 = qd.UU();
                        ContentProviderOperation.Builder builderWithValue7 = builderWithValue6.withValue(uq.vU("UQgS&", (short) (((~(-28500)) & iUU28) | ((~iUU28) & (-28500)))), jsonString6);
                        short sUU8 = (short) (Bf.UU() ^ (-32716));
                        int iUU29 = Bf.UU();
                        String strQU = LK.qU("'bq ", sUU8, (short) (((~(-2482)) & iUU29) | ((~iUU29) & (-2482))));
                        Integer numValueOf = Integer.valueOf(contactAccessorSdk5.getPhoneType(contactAccessorSdk5.getJsonString(jSONObject2, strQU)));
                        int iUU30 = C0333iU.UU();
                        short s34 = (short) (((~10459) & iUU30) | ((~iUU30) & 10459));
                        short sUU9 = (short) (C0333iU.UU() ^ 22700);
                        int[] iArr15 = new int["zx\rzL".length()];
                        Xr xr15 = new Xr("zx\rzL");
                        short s35 = 0;
                        while (xr15.zm()) {
                            int iHm15 = xr15.hm();
                            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                            iArr15[s35] = abstractC0283bUUU15.kj((abstractC0283bUUU15.bj(iHm15) - ((s34 & s35) + (s34 | s35))) - sUU9);
                            int i46 = 1;
                            while (i46 != 0) {
                                int i47 = s35 ^ i46;
                                i46 = (s35 & i46) << 1;
                                s35 = i47 == true ? 1 : 0;
                            }
                        }
                        arrayList.add(builderWithValue7.withValue(new String(iArr15, 0, s35), numValueOf).withValue(QS.PU("\u0019\u0015'\u0013c", (short) (qd.UU() ^ (-31588))), contactAccessorSdk5.getJsonString(jSONObject2, strQU)).build());
                    }
                }
            }
        } catch (JSONException unused) {
            int iUU31 = Bf.UU();
            LOG.d(str6, Lq.xU("-\u00019T5=[U\u0005`&F\u0004)\"8sx\u0018>Gv=8\u0017\u000er", (short) (((~(-28486)) & iUU31) | ((~iUU31) & (-28486)))));
        }
        int iUU32 = C0333iU.UU();
        short s36 = (short) (((~22462) & iUU32) | ((~iUU32) & 22462));
        int iUU33 = C0333iU.UU();
        try {
            JSONArray jSONArray2 = jSONObject.getJSONArray(LX.pU("yI`{\u0017v", s36, (short) ((iUU33 | 9648) & ((~iUU33) | (~9648)))));
            if (jSONArray2 != null) {
                for (int i48 = 0; i48 < jSONArray2.length(); i48++) {
                    JSONObject jSONObject3 = (JSONObject) jSONArray2.get(i48);
                    contactAccessorSdk5 = contactAccessorSdk5;
                    ContentProviderOperation.Builder builderWithValueBackReference3 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(C0470xS.UU("\u001f\u000f&\u000f\u0014!!(\u0016\u0019+\u0017\"\u001e", (short) (qd.UU() ^ (-12934))), 0);
                    short sUU10 = (short) (C0333iU.UU() ^ 11847);
                    short sUU11 = (short) (C0333iU.UU() ^ 7801);
                    int[] iArr16 = new int["c`e^ntlb".length()];
                    Xr xr16 = new Xr("c`e^ntlb");
                    int i49 = 0;
                    while (xr16.zm()) {
                        int iHm16 = xr16.hm();
                        AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                        int iBj12 = abstractC0283bUUU16.bj(iHm16);
                        short s37 = sUU10;
                        int i50 = i49;
                        while (i50 != 0) {
                            int i51 = s37 ^ i50;
                            i50 = (s37 & i50) << 1;
                            s37 = i51 == true ? 1 : 0;
                        }
                        iArr16[i49] = abstractC0283bUUU16.kj((iBj12 - s37) + sUU11);
                        int i52 = 1;
                        while (i52 != 0) {
                            int i53 = i49 ^ i52;
                            i52 = (i49 & i52) << 1;
                            i49 = i53;
                        }
                    }
                    String str7 = new String(iArr16, 0, i49);
                    short sUU12 = (short) (KK.UU() ^ (-17535));
                    int iUU34 = KK.UU();
                    ContentProviderOperation.Builder builderWithValue8 = builderWithValueBackReference3.withValue(str7, TL.JU("YWwoL(H\u0004+c\b\u007f_?f\u0016D\u0005\u000bt)H\u001b\nj\u0011N\u00052S4\u001e", sUU12, (short) (((~(-29769)) & iUU34) | ((~iUU34) & (-29769)))));
                    int iUU35 = qd.UU();
                    short s38 = (short) ((iUU35 | (-26107)) & ((~iUU35) | (~(-26107))));
                    int[] iArr17 = new int["{\u001d\u001az\"".length()];
                    Xr xr17 = new Xr("{\u001d\u001az\"");
                    int i54 = 0;
                    while (xr17.zm()) {
                        int iHm17 = xr17.hm();
                        AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                        int iBj13 = abstractC0283bUUU17.bj(iHm17);
                        short s39 = C0495yd.UU[i54 % C0495yd.UU.length];
                        short s40 = s38;
                        int i55 = i54;
                        while (i55 != 0) {
                            int i56 = s40 ^ i55;
                            i55 = (s40 & i55) << 1;
                            s40 = i56 == true ? 1 : 0;
                        }
                        iArr17[i54] = abstractC0283bUUU17.kj(iBj13 - ((s39 | s40) & ((~s39) | (~s40))));
                        i54 = (i54 & 1) + (i54 | 1);
                    }
                    String jsonString7 = contactAccessorSdk5.getJsonString(jSONObject3, new String(iArr17, 0, i54));
                    int iUU36 = C0333iU.UU();
                    short s41 = (short) (((~13139) & iUU36) | ((~iUU36) & 13139));
                    int[] iArr18 = new int["\u001c\u0018*\u0016d".length()];
                    Xr xr18 = new Xr("\u001c\u0018*\u0016d");
                    int i57 = 0;
                    while (xr18.zm()) {
                        int iHm18 = xr18.hm();
                        AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                        int iBj14 = abstractC0283bUUU18.bj(iHm18);
                        short s42 = s41;
                        int i58 = i57;
                        while (i58 != 0) {
                            int i59 = s42 ^ i58;
                            i58 = (s42 & i58) << 1;
                            s42 = i59 == true ? 1 : 0;
                        }
                        iArr18[i57] = abstractC0283bUUU18.kj(s42 + iBj14);
                        i57 = (i57 & 1) + (i57 | 1);
                    }
                    ContentProviderOperation.Builder builderWithValue9 = builderWithValue8.withValue(new String(iArr18, 0, i57), jsonString7);
                    int iUU37 = GZ.UU();
                    short s43 = (short) ((iUU37 | 22318) & ((~iUU37) | (~22318)));
                    int[] iArr19 = new int["59/#".length()];
                    Xr xr19 = new Xr("59/#");
                    short s44 = 0;
                    while (xr19.zm()) {
                        int iHm19 = xr19.hm();
                        AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
                        int iBj15 = abstractC0283bUUU19.bj(iHm19);
                        short s45 = s43;
                        int i60 = s43;
                        while (i60 != 0) {
                            int i61 = s45 ^ i60;
                            i60 = (s45 & i60) << 1;
                            s45 = i61 == true ? 1 : 0;
                        }
                        iArr19[s44] = abstractC0283bUUU19.kj((s45 & s44) + (s45 | s44) + iBj15);
                        s44 = (s44 & 1) + (s44 | 1);
                    }
                    String str8 = new String(iArr19, 0, s44);
                    Integer numValueOf2 = Integer.valueOf(contactAccessorSdk5.getContactType(contactAccessorSdk5.getJsonString(jSONObject3, str8)));
                    short sUU13 = (short) (ZK.UU() ^ 6330);
                    int[] iArr20 = new int["lj~l>".length()];
                    Xr xr20 = new Xr("lj~l>");
                    int i62 = 0;
                    while (xr20.zm()) {
                        int iHm20 = xr20.hm();
                        AbstractC0283bU abstractC0283bUUU20 = AbstractC0283bU.UU(iHm20);
                        int iBj16 = abstractC0283bUUU20.bj(iHm20);
                        int i63 = ((~i62) & sUU13) | ((~sUU13) & i62);
                        iArr20[i62] = abstractC0283bUUU20.kj((i63 & iBj16) + (i63 | iBj16));
                        i62 = (i62 & 1) + (i62 | 1);
                    }
                    ContentProviderOperation.Builder builderWithValue10 = builderWithValue9.withValue(new String(iArr20, 0, i62), numValueOf2);
                    short sUU14 = (short) (KK.UU() ^ (-25009));
                    short sUU15 = (short) (KK.UU() ^ (-21775));
                    int[] iArr21 = new int["nj|h9".length()];
                    Xr xr21 = new Xr("nj|h9");
                    short s46 = 0;
                    while (xr21.zm()) {
                        int iHm21 = xr21.hm();
                        AbstractC0283bU abstractC0283bUUU21 = AbstractC0283bU.UU(iHm21);
                        int iBj17 = abstractC0283bUUU21.bj(iHm21);
                        int i64 = (sUU14 & s46) + (sUU14 | s46);
                        while (iBj17 != 0) {
                            int i65 = i64 ^ iBj17;
                            iBj17 = (i64 & iBj17) << 1;
                            i64 = i65;
                        }
                        iArr21[s46] = abstractC0283bUUU21.kj(i64 - sUU15);
                        int i66 = 1;
                        while (i66 != 0) {
                            int i67 = s46 ^ i66;
                            i66 = (s46 & i66) << 1;
                            s46 = i67 == true ? 1 : 0;
                        }
                    }
                    arrayList.add(builderWithValue10.withValue(new String(iArr21, 0, s46), contactAccessorSdk5.getJsonString(jSONObject3, str8)).build());
                }
            }
        } catch (JSONException unused2) {
            LOG.d(str6, str3);
        }
        int iUU38 = C0478xe.UU();
        short s47 = (short) ((iUU38 | (-32734)) & ((~iUU38) | (~(-32734))));
        int[] iArr22 = new int["~\u0003\u0004\u0013\u0007\u0016\u0017\n\u0019".length()];
        Xr xr22 = new Xr("~\u0003\u0004\u0013\u0007\u0016\u0017\n\u0019");
        int i68 = 0;
        while (xr22.zm()) {
            int iHm22 = xr22.hm();
            AbstractC0283bU abstractC0283bUUU22 = AbstractC0283bU.UU(iHm22);
            int iBj18 = abstractC0283bUUU22.bj(iHm22);
            s47 = s47;
            int i69 = (s47 & s47) + (s47 | s47);
            int i70 = s47;
            while (i70 != 0) {
                int i71 = i69 ^ i70;
                i70 = (i69 & i70) << 1;
                i69 = i71;
            }
            int i72 = i68;
            while (i72 != 0) {
                int i73 = i69 ^ i72;
                i72 = (i69 & i72) << 1;
                i69 = i73;
            }
            iArr22[i68] = abstractC0283bUUU22.kj(iBj18 - i69);
            i68 = (i68 & 1) + (i68 | 1);
        }
        try {
            JSONArray jSONArray3 = jSONObject.getJSONArray(new String(iArr22, 0, i68));
            if (jSONArray3 != null) {
                for (int i74 = 0; i74 < jSONArray3.length(); i74 = (i74 & 1) + (i74 | 1)) {
                    JSONObject jSONObject4 = (JSONObject) jSONArray3.get(i74);
                    contactAccessorSdk5 = contactAccessorSdk5;
                    ContentProviderOperation.Builder builderNewInsert3 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU39 = KK.UU();
                    short s48 = (short) (((~(-16575)) & iUU39) | ((~iUU39) & (-16575)));
                    int iUU40 = KK.UU();
                    ContentProviderOperation.Builder builderWithValueBackReference4 = builderNewInsert3.withValueBackReference(C0388nq.GU("\u0013\u0001\u0016|\u007f\u000b\t\u000eyz\u000bt}w", s48, (short) (((~(-32673)) & iUU40) | ((~iUU40) & (-32673)))), 0);
                    int iUU41 = C0478xe.UU();
                    short s49 = (short) ((iUU41 | (-17145)) & ((~iUU41) | (~(-17145))));
                    int[] iArr23 = new int["_\\aZjph^".length()];
                    Xr xr23 = new Xr("_\\aZjph^");
                    int i75 = 0;
                    while (xr23.zm()) {
                        int iHm23 = xr23.hm();
                        AbstractC0283bU abstractC0283bUUU23 = AbstractC0283bU.UU(iHm23);
                        s49 = s49;
                        iArr23[i75] = abstractC0283bUUU23.kj(abstractC0283bUUU23.bj(iHm23) - (((s49 & s49) + (s49 | s49)) + i75));
                        i75++;
                    }
                    String str9 = new String(iArr23, 0, i75);
                    int iUU42 = C0478xe.UU();
                    ContentProviderOperation.Builder builderWithValue11 = builderWithValueBackReference4.withValue(str9, XW.jU(".DVI\".!;\"{^[n\u0018Qx5rv\b?)pQn{LYA2\u001a}1QgH\u0017q\u000eC.", (short) ((iUU42 | (-10016)) & ((~iUU42) | (~(-10016)))), (short) (C0478xe.UU() ^ (-23711))));
                    int iUU43 = qd.UU();
                    short s50 = (short) (((~(-28331)) & iUU43) | ((~iUU43) & (-28331)));
                    int[] iArr24 = new int[";A9/".length()];
                    Xr xr24 = new Xr(";A9/");
                    short s51 = 0;
                    while (xr24.zm()) {
                        int iHm24 = xr24.hm();
                        AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
                        iArr24[s51] = abstractC0283bUUU24.kj(abstractC0283bUUU24.bj(iHm24) - (s50 ^ s51));
                        int i76 = 1;
                        while (i76 != 0) {
                            int i77 = s51 ^ i76;
                            i76 = (s51 & i76) << 1;
                            s51 = i77 == true ? 1 : 0;
                        }
                    }
                    String str10 = new String(iArr24, 0, s51);
                    Integer numValueOf3 = Integer.valueOf(contactAccessorSdk5.getAddressType(contactAccessorSdk5.getJsonString(jSONObject4, str10)));
                    short sUU16 = (short) (C0478xe.UU() ^ (-22428));
                    int iUU44 = C0478xe.UU();
                    ContentProviderOperation.Builder builderWithValue12 = builderWithValue11.withValue(LK.qU("&.\r?\u001f", sUU16, (short) (((~(-17082)) & iUU44) | ((~iUU44) & (-17082)))), numValueOf3);
                    int iUU45 = C0333iU.UU();
                    short s52 = (short) (((~5331) & iUU45) | ((~iUU45) & 5331));
                    int iUU46 = C0333iU.UU();
                    short s53 = (short) ((iUU46 | 3333) & ((~iUU46) | (~3333)));
                    int[] iArr25 = new int["LVZVK_`RR".length()];
                    Xr xr25 = new Xr("LVZVK_`RR");
                    int i78 = 0;
                    while (xr25.zm()) {
                        int iHm25 = xr25.hm();
                        AbstractC0283bU abstractC0283bUUU25 = AbstractC0283bU.UU(iHm25);
                        int iBj19 = abstractC0283bUUU25.bj(iHm25);
                        short s54 = s52;
                        int i79 = i78;
                        while (i79 != 0) {
                            int i80 = s54 ^ i79;
                            i79 = (s54 & i79) << 1;
                            s54 = i80 == true ? 1 : 0;
                        }
                        iArr25[i78] = abstractC0283bUUU25.kj((iBj19 - s54) - s53);
                        i78++;
                    }
                    String jsonString8 = contactAccessorSdk5.getJsonString(jSONObject4, new String(iArr25, 0, i78));
                    int iUU47 = GZ.UU();
                    short s55 = (short) (((~6717) & iUU47) | ((~iUU47) & 6717));
                    int[] iArr26 = new int["]YkW&".length()];
                    Xr xr26 = new Xr("]YkW&");
                    int i81 = 0;
                    while (xr26.zm()) {
                        int iHm26 = xr26.hm();
                        AbstractC0283bU abstractC0283bUUU26 = AbstractC0283bU.UU(iHm26);
                        int iBj20 = abstractC0283bUUU26.bj(iHm26);
                        short s56 = s55;
                        int i82 = s55;
                        while (i82 != 0) {
                            int i83 = s56 ^ i82;
                            i82 = (s56 & i82) << 1;
                            s56 = i83 == true ? 1 : 0;
                        }
                        int i84 = (s56 & s55) + (s56 | s55) + i81;
                        while (iBj20 != 0) {
                            int i85 = i84 ^ iBj20;
                            iBj20 = (i84 & iBj20) << 1;
                            i84 = i85;
                        }
                        iArr26[i81] = abstractC0283bUUU26.kj(i84);
                        int i86 = 1;
                        while (i86 != 0) {
                            int i87 = i81 ^ i86;
                            i86 = (i81 & i86) << 1;
                            i81 = i87;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue13 = builderWithValue12.withValue(new String(iArr26, 0, i81), jsonString8);
                    int iUU48 = Xe.UU();
                    String jsonString9 = contactAccessorSdk5.getJsonString(jSONObject4, Lq.xU("D{]/X\u001czXz{fX\u0007", (short) ((iUU48 | (-16954)) & ((~iUU48) | (~(-16954))))));
                    int iUU49 = ZK.UU();
                    short s57 = (short) (((~31181) & iUU49) | ((~iUU49) & 31181));
                    int iUU50 = ZK.UU();
                    short s58 = (short) (((~17355) & iUU50) | ((~iUU50) & 17355));
                    int[] iArr27 = new int["hu\u0010\"\u0004".length()];
                    Xr xr27 = new Xr("hu\u0010\"\u0004");
                    short s59 = 0;
                    while (xr27.zm()) {
                        int iHm27 = xr27.hm();
                        AbstractC0283bU abstractC0283bUUU27 = AbstractC0283bU.UU(iHm27);
                        int i88 = s59 * s58;
                        iArr27[s59] = abstractC0283bUUU27.kj(abstractC0283bUUU27.bj(iHm27) - (C0495yd.UU[s59 % C0495yd.UU.length] ^ ((i88 & s57) + (i88 | s57))));
                        int i89 = 1;
                        while (i89 != 0) {
                            int i90 = s59 ^ i89;
                            i89 = (s59 & i89) << 1;
                            s59 = i90 == true ? 1 : 0;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue14 = builderWithValue13.withValue(new String(iArr27, 0, s59), jsonString9);
                    String jsonString10 = contactAccessorSdk5.getJsonString(jSONObject4, C0470xS.UU("vzonzx\u0005\u000b", (short) (qd.UU() ^ (-16459))));
                    short sUU17 = (short) (GZ.UU() ^ 2574);
                    int iUU51 = GZ.UU();
                    short s60 = (short) (((~7939) & iUU51) | ((~iUU51) & 7939));
                    int[] iArr28 = new int["wu\nwN".length()];
                    Xr xr28 = new Xr("wu\nwN");
                    int i91 = 0;
                    while (xr28.zm()) {
                        int iHm28 = xr28.hm();
                        AbstractC0283bU abstractC0283bUUU28 = AbstractC0283bU.UU(iHm28);
                        int iBj21 = abstractC0283bUUU28.bj(iHm28) - (sUU17 + i91);
                        int i92 = s60;
                        while (i92 != 0) {
                            int i93 = iBj21 ^ i92;
                            i92 = (iBj21 & i92) << 1;
                            iBj21 = i93;
                        }
                        iArr28[i91] = abstractC0283bUUU28.kj(iBj21);
                        i91++;
                    }
                    ContentProviderOperation.Builder builderWithValue15 = builderWithValue14.withValue(new String(iArr28, 0, i91), jsonString10);
                    int iUU52 = C0333iU.UU();
                    short s61 = (short) ((iUU52 | 23097) & ((~iUU52) | (~23097)));
                    int iUU53 = C0333iU.UU();
                    String jsonString11 = contactAccessorSdk5.getJsonString(jSONObject4, TL.JU("@L\t(\u0018P", s61, (short) (((~1638) & iUU53) | ((~iUU53) & 1638))));
                    int iUU54 = C0333iU.UU();
                    short s62 = (short) (((~23686) & iUU54) | ((~iUU54) & 23686));
                    int[] iArr29 = new int["'sR!6".length()];
                    Xr xr29 = new Xr("'sR!6");
                    short s63 = 0;
                    while (xr29.zm()) {
                        int iHm29 = xr29.hm();
                        AbstractC0283bU abstractC0283bUUU29 = AbstractC0283bU.UU(iHm29);
                        int iBj22 = abstractC0283bUUU29.bj(iHm29);
                        short s64 = C0495yd.UU[s63 % C0495yd.UU.length];
                        int i94 = s62 + s63;
                        iArr29[s63] = abstractC0283bUUU29.kj(iBj22 - (((~i94) & s64) | ((~s64) & i94)));
                        s63 = (s63 & 1) + (s63 | 1);
                    }
                    ContentProviderOperation.Builder builderWithValue16 = builderWithValue15.withValue(new String(iArr29, 0, s63), jsonString11);
                    short sUU18 = (short) (qd.UU() ^ (-8681));
                    int[] iArr30 = new int["\u0003\u0001\u0004\u0004oyOznn".length()];
                    Xr xr30 = new Xr("\u0003\u0001\u0004\u0004oyOznn");
                    short s65 = 0;
                    while (xr30.zm()) {
                        int iHm30 = xr30.hm();
                        AbstractC0283bU abstractC0283bUUU30 = AbstractC0283bU.UU(iHm30);
                        int iBj23 = abstractC0283bUUU30.bj(iHm30);
                        int i95 = (sUU18 & s65) + (sUU18 | s65);
                        while (iBj23 != 0) {
                            int i96 = i95 ^ iBj23;
                            iBj23 = (i95 & iBj23) << 1;
                            i95 = i96;
                        }
                        iArr30[s65] = abstractC0283bUUU30.kj(i95);
                        int i97 = 1;
                        while (i97 != 0) {
                            int i98 = s65 ^ i97;
                            i97 = (s65 & i97) << 1;
                            s65 = i98 == true ? 1 : 0;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue17 = builderWithValue16.withValue(C0317gZ.KU("\u0005\u0001\u0013~U", (short) (ZK.UU() ^ 21207)), contactAccessorSdk5.getJsonString(jSONObject4, new String(iArr30, 0, s65)));
                    int iUU55 = qd.UU();
                    short s66 = (short) ((iUU55 | (-12679)) & ((~iUU55) | (~(-12679))));
                    int[] iArr31 = new int["<GLDQNT".length()];
                    Xr xr31 = new Xr("<GLDQNT");
                    short s67 = 0;
                    while (xr31.zm()) {
                        int iHm31 = xr31.hm();
                        AbstractC0283bU abstractC0283bUUU31 = AbstractC0283bU.UU(iHm31);
                        int iBj24 = abstractC0283bUUU31.bj(iHm31);
                        int i99 = s66 ^ s67;
                        iArr31[s67] = abstractC0283bUUU31.kj((i99 & iBj24) + (i99 | iBj24));
                        s67 = (s67 & 1) + (s67 | 1);
                    }
                    String jsonString12 = contactAccessorSdk5.getJsonString(jSONObject4, new String(iArr31, 0, s67));
                    int iUU56 = KK.UU();
                    short s68 = (short) ((iUU56 | (-17252)) & ((~iUU56) | (~(-17252))));
                    int iUU57 = KK.UU();
                    short s69 = (short) ((iUU57 | (-29973)) & ((~iUU57) | (~(-29973))));
                    int[] iArr32 = new int["\u0007\u0003\u0015\u0001OM".length()];
                    Xr xr32 = new Xr("\u0007\u0003\u0015\u0001OM");
                    int i100 = 0;
                    while (xr32.zm()) {
                        int iHm32 = xr32.hm();
                        AbstractC0283bU abstractC0283bUUU32 = AbstractC0283bU.UU(iHm32);
                        int iBj25 = abstractC0283bUUU32.bj(iHm32);
                        short s70 = s68;
                        int i101 = i100;
                        while (i101 != 0) {
                            int i102 = s70 ^ i101;
                            i101 = (s70 & i101) << 1;
                            s70 = i102 == true ? 1 : 0;
                        }
                        while (iBj25 != 0) {
                            int i103 = s70 ^ iBj25;
                            iBj25 = (s70 & iBj25) << 1;
                            s70 = i103 == true ? 1 : 0;
                        }
                        iArr32[i100] = abstractC0283bUUU32.kj(s70 - s69);
                        i100 = (i100 & 1) + (i100 | 1);
                    }
                    ContentProviderOperation.Builder builderWithValue18 = builderWithValue17.withValue(new String(iArr32, 0, i100), jsonString12);
                    int iUU58 = GZ.UU();
                    arrayList.add(builderWithValue18.withValue(C0470xS.kU("\u0013\u0011%\u0013e", (short) ((iUU58 | 28305) & ((~iUU58) | (~28305)))), contactAccessorSdk5.getJsonString(jSONObject4, str10)).build());
                }
            }
        } catch (JSONException unused3) {
            int iUU59 = qd.UU();
            short s71 = (short) ((iUU59 | (-21838)) & ((~iUU59) | (~(-21838))));
            int iUU60 = qd.UU();
            short s72 = (short) ((iUU60 | (-21738)) & ((~iUU60) | (~(-21738))));
            int[] iArr33 = new int["1\\aWN\tVVZ\u0005KHV\u0001ACBOANM>K".length()];
            Xr xr33 = new Xr("1\\aWN\tVVZ\u0005KHV\u0001ACBOANM>K");
            int i104 = 0;
            while (xr33.zm()) {
                int iHm33 = xr33.hm();
                AbstractC0283bU abstractC0283bUUU33 = AbstractC0283bU.UU(iHm33);
                int iBj26 = abstractC0283bUUU33.bj(iHm33);
                int i105 = s71 + i104;
                while (iBj26 != 0) {
                    int i106 = i105 ^ iBj26;
                    iBj26 = (i105 & iBj26) << 1;
                    i105 = i106;
                }
                int i107 = s72;
                while (i107 != 0) {
                    int i108 = i105 ^ i107;
                    i107 = (i105 & i107) << 1;
                    i105 = i108;
                }
                iArr33[i104] = abstractC0283bUUU33.kj(i105);
                i104++;
            }
            LOG.d(str6, new String(iArr33, 0, i104));
        }
        int iUU61 = Bf.UU();
        short s73 = (short) ((iUU61 | (-22981)) & ((~iUU61) | (~(-22981))));
        int[] iArr34 = new int["OSIDRN`H\\RYY_".length()];
        Xr xr34 = new Xr("OSIDRN`H\\RYY_");
        int i109 = 0;
        while (xr34.zm()) {
            int iHm34 = xr34.hm();
            AbstractC0283bU abstractC0283bUUU34 = AbstractC0283bU.UU(iHm34);
            int iBj27 = abstractC0283bUUU34.bj(iHm34);
            short s74 = s73;
            int i110 = s73;
            while (i110 != 0) {
                int i111 = s74 ^ i110;
                i110 = (s74 & i110) << 1;
                s74 = i111 == true ? 1 : 0;
            }
            iArr34[i109] = abstractC0283bUUU34.kj(iBj27 - (s74 + i109));
            i109++;
        }
        try {
            JSONArray jSONArray4 = jSONObject.getJSONArray(new String(iArr34, 0, i109));
            if (jSONArray4 != null) {
                int i112 = 0;
                while (i112 < jSONArray4.length()) {
                    JSONObject jSONObject5 = (JSONObject) jSONArray4.get(i112);
                    contactAccessorSdk5 = contactAccessorSdk5;
                    ContentProviderOperation.Builder builderNewInsert4 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU62 = Bf.UU();
                    short s75 = (short) ((iUU62 | (-29733)) & ((~iUU62) | (~(-29733))));
                    int iUU63 = Bf.UU();
                    ContentProviderOperation.Builder builderWithValueBackReference5 = builderNewInsert4.withValueBackReference(XW.jU("\u0004XA(BuW\u0016)B97{N", s75, (short) ((iUU63 | (-18470)) & ((~iUU63) | (~(-18470))))), 0);
                    int iUU64 = ZK.UU();
                    String strVU2 = uq.vU("C>A8FJ@4", (short) (((~8722) & iUU64) | ((~iUU64) & 8722)));
                    int iUU65 = GZ.UU();
                    short s76 = (short) (((~1886) & iUU65) | ((~iUU65) & 1886));
                    int iUU66 = GZ.UU();
                    short s77 = (short) ((iUU66 | 12726) & ((~iUU66) | (~12726)));
                    int[] iArr35 = new int["gE\u000b\u0012\u000fh?\u0018`\u0018d\u000b\td#k2\u0012\u001e\u0016g$\u0011!)i,\u0004X\"\u007f3\f]4p".length()];
                    Xr xr35 = new Xr("gE\u000b\u0012\u000fh?\u0018`\u0018d\u000b\td#k2\u0012\u001e\u0016g$\u0011!)i,\u0004X\"\u007f3\f]4p");
                    short s78 = 0;
                    while (xr35.zm()) {
                        int iHm35 = xr35.hm();
                        AbstractC0283bU abstractC0283bUUU35 = AbstractC0283bU.UU(iHm35);
                        int iBj28 = abstractC0283bUUU35.bj(iHm35);
                        int i113 = s78 * s77;
                        iArr35[s78] = abstractC0283bUUU35.kj(iBj28 - (((~s76) & i113) | ((~i113) & s76)));
                        int i114 = 1;
                        while (i114 != 0) {
                            int i115 = s78 ^ i114;
                            i114 = (s78 & i114) << 1;
                            s78 = i115 == true ? 1 : 0;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue19 = builderWithValueBackReference5.withValue(strVU2, new String(iArr35, 0, s78));
                    int iUU67 = C0478xe.UU();
                    short s79 = (short) (((~(-1612)) & iUU67) | ((~iUU67) & (-1612)));
                    short sUU19 = (short) (C0478xe.UU() ^ (-18998));
                    int[] iArr36 = new int["[aYO".length()];
                    Xr xr36 = new Xr("[aYO");
                    short s80 = 0;
                    while (xr36.zm()) {
                        int iHm36 = xr36.hm();
                        AbstractC0283bU abstractC0283bUUU36 = AbstractC0283bU.UU(iHm36);
                        iArr36[s80] = abstractC0283bUUU36.kj((abstractC0283bUUU36.bj(iHm36) - (s79 + s80)) - sUU19);
                        int i116 = 1;
                        while (i116 != 0) {
                            int i117 = s80 ^ i116;
                            i116 = (s80 & i116) << 1;
                            s80 = i117 == true ? 1 : 0;
                        }
                    }
                    String str11 = new String(iArr36, 0, s80);
                    Integer numValueOf4 = Integer.valueOf(contactAccessorSdk5.getOrgType(contactAccessorSdk5.getJsonString(jSONObject5, str11)));
                    int iUU68 = qd.UU();
                    ContentProviderOperation.Builder builderWithValue20 = builderWithValue19.withValue(QS.PU("UQcO\u001f", (short) ((iUU68 | (-12133)) & ((~iUU68) | (~(-12133))))), numValueOf4);
                    short sUU20 = (short) (Xe.UU() ^ (-7957));
                    int[] iArr37 = new int["&tO&y!De&\u000e".length()];
                    Xr xr37 = new Xr("&tO&y!De&\u000e");
                    int i118 = 0;
                    while (xr37.zm()) {
                        int iHm37 = xr37.hm();
                        AbstractC0283bU abstractC0283bUUU37 = AbstractC0283bU.UU(iHm37);
                        int iBj29 = abstractC0283bUUU37.bj(iHm37);
                        short s81 = C0495yd.UU[i118 % C0495yd.UU.length];
                        int i119 = sUU20 + sUU20;
                        int i120 = i118;
                        while (i120 != 0) {
                            int i121 = i119 ^ i120;
                            i120 = (i119 & i120) << 1;
                            i119 = i121;
                        }
                        iArr37[i118] = abstractC0283bUUU37.kj(((s81 | i119) & ((~s81) | (~i119))) + iBj29);
                        i118++;
                    }
                    String jsonString13 = contactAccessorSdk5.getJsonString(jSONObject5, new String(iArr37, 0, i118));
                    int iUU69 = qd.UU();
                    ContentProviderOperation.Builder builderWithValue21 = builderWithValue20.withValue(LX.pU("grQ\u0012\u0015", (short) (((~(-17210)) & iUU69) | ((~iUU69) & (-17210))), (short) (qd.UU() ^ (-21716))), jsonString13);
                    int iUU70 = ZK.UU();
                    short s82 = (short) ((iUU70 | 17814) & ((~iUU70) | (~17814)));
                    int[] iArr38 = new int["\u0006y\u0007\u007f".length()];
                    Xr xr38 = new Xr("\u0006y\u0007\u007f");
                    int i122 = 0;
                    while (xr38.zm()) {
                        int iHm38 = xr38.hm();
                        AbstractC0283bU abstractC0283bUUU38 = AbstractC0283bU.UU(iHm38);
                        int iBj30 = abstractC0283bUUU38.bj(iHm38);
                        short s83 = s82;
                        int i123 = i122;
                        while (i123 != 0) {
                            int i124 = s83 ^ i123;
                            i123 = (s83 & i123) << 1;
                            s83 = i124 == true ? 1 : 0;
                        }
                        iArr38[i122] = abstractC0283bUUU38.kj(iBj30 - s83);
                        int i125 = 1;
                        while (i125 != 0) {
                            int i126 = i122 ^ i125;
                            i125 = (i122 & i125) << 1;
                            i122 = i126;
                        }
                    }
                    String jsonString14 = contactAccessorSdk5.getJsonString(jSONObject5, new String(iArr38, 0, i122));
                    int iUU71 = qd.UU();
                    ContentProviderOperation.Builder builderWithValue22 = builderWithValue21.withValue(ServiceConnectionC0361kT.XU("-+?-}", (short) ((iUU71 | (-3813)) & ((~iUU71) | (~(-3813)))), (short) (qd.UU() ^ (-22160))), jsonString14);
                    int iUU72 = Bf.UU();
                    short s84 = (short) ((iUU72 | (-16770)) & ((~iUU72) | (~(-16770))));
                    int iUU73 = Bf.UU();
                    short s85 = (short) ((iUU73 | (-28506)) & ((~iUU73) | (~(-28506))));
                    int[] iArr39 = new int["x3-h1".length()];
                    Xr xr39 = new Xr("x3-h1");
                    short s86 = 0;
                    while (xr39.zm()) {
                        int iHm39 = xr39.hm();
                        AbstractC0283bU abstractC0283bUUU39 = AbstractC0283bU.UU(iHm39);
                        int iBj31 = abstractC0283bUUU39.bj(iHm39);
                        int i127 = s86 * s85;
                        int i128 = (i127 | s84) & ((~i127) | (~s84));
                        while (iBj31 != 0) {
                            int i129 = i128 ^ iBj31;
                            iBj31 = (i128 & iBj31) << 1;
                            i128 = i129;
                        }
                        iArr39[s86] = abstractC0283bUUU39.kj(i128);
                        s86 = (s86 & 1) + (s86 | 1);
                    }
                    String jsonString15 = contactAccessorSdk5.getJsonString(jSONObject5, new String(iArr39, 0, s86));
                    int iUU74 = C0478xe.UU();
                    short s87 = (short) ((iUU74 | (-19289)) & ((~iUU74) | (~(-19289))));
                    int[] iArr40 = new int["j8\u001bmm".length()];
                    Xr xr40 = new Xr("j8\u001bmm");
                    short s88 = 0;
                    while (xr40.zm()) {
                        int iHm40 = xr40.hm();
                        AbstractC0283bU abstractC0283bUUU40 = AbstractC0283bU.UU(iHm40);
                        int iBj32 = abstractC0283bUUU40.bj(iHm40);
                        short s89 = C0495yd.UU[s88 % C0495yd.UU.length];
                        int i130 = (s87 & s88) + (s87 | s88);
                        iArr40[s88] = abstractC0283bUUU40.kj(iBj32 - ((s89 | i130) & ((~s89) | (~i130))));
                        s88 = (s88 & 1) + (s88 | 1);
                    }
                    ContentProviderOperation.Builder builderWithValue23 = builderWithValue22.withValue(new String(iArr40, 0, s88), jsonString15);
                    int iUU75 = GZ.UU();
                    arrayList.add(builderWithValue23.withValue(ServiceConnectionC0361kT.gU("!\u001d/\u001bk", (short) (((~18274) & iUU75) | ((~iUU75) & 18274))), contactAccessorSdk5.getJsonString(jSONObject5, str11)).build());
                    int i131 = 1;
                    while (i131 != 0) {
                        int i132 = i112 ^ i131;
                        i131 = (i112 & i131) << 1;
                        i112 = i132;
                    }
                }
            }
        } catch (JSONException unused4) {
            int iUU76 = KK.UU();
            short s90 = (short) (((~(-25514)) & iUU76) | ((~iUU76) & (-25514)));
            int[] iArr41 = new int["Lw|ri$qqu fcq\u001cjl`Ye_oUg[`^b".length()];
            Xr xr41 = new Xr("Lw|ri$qqu fcq\u001cjl`Ye_oUg[`^b");
            int i133 = 0;
            while (xr41.zm()) {
                int iHm41 = xr41.hm();
                AbstractC0283bU abstractC0283bUUU41 = AbstractC0283bU.UU(iHm41);
                int i134 = s90 + s90;
                iArr41[i133] = abstractC0283bUUU41.kj((i134 & i133) + (i134 | i133) + abstractC0283bUUU41.bj(iHm41));
                i133++;
            }
            LOG.d(str6, new String(iArr41, 0, i133));
        }
        int iUU77 = KK.UU();
        try {
            JSONArray jSONArray5 = jSONObject.getJSONArray(C0300eb.QU("BEN", (short) (((~(-9254)) & iUU77) | ((~iUU77) & (-9254)))));
            if (jSONArray5 != null) {
                for (int i135 = 0; i135 < jSONArray5.length(); i135++) {
                    JSONObject jSONObject6 = (JSONObject) jSONArray5.get(i135);
                    contactAccessorSdk5 = contactAccessorSdk5;
                    ContentProviderOperation.Builder builderNewInsert5 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU78 = C0333iU.UU();
                    ContentProviderOperation.Builder builderWithValueBackReference6 = builderNewInsert5.withValueBackReference(C0290cX.uU("J8M47B@E12B,5/", (short) ((iUU78 | 6829) & ((~iUU78) | (~6829))), (short) (C0333iU.UU() ^ 18462)), 0);
                    int iUU79 = C0333iU.UU();
                    short s91 = (short) ((iUU79 | 30131) & ((~iUU79) | (~30131)));
                    int[] iArr42 = new int["\u001c\u0019\u001e\u0017'-%\u001b".length()];
                    Xr xr42 = new Xr("\u001c\u0019\u001e\u0017'-%\u001b");
                    int i136 = 0;
                    while (xr42.zm()) {
                        int iHm42 = xr42.hm();
                        AbstractC0283bU abstractC0283bUUU42 = AbstractC0283bU.UU(iHm42);
                        int iBj33 = abstractC0283bUUU42.bj(iHm42);
                        short s92 = s91;
                        int i137 = s91;
                        while (i137 != 0) {
                            int i138 = s92 ^ i137;
                            i137 = (s92 & i137) << 1;
                            s92 = i138 == true ? 1 : 0;
                        }
                        int i139 = (s92 & s91) + (s92 | s91);
                        iArr42[i136] = abstractC0283bUUU42.kj(iBj33 - ((i139 & i136) + (i139 | i136)));
                        i136 = (i136 & 1) + (i136 | 1);
                    }
                    String str12 = new String(iArr42, 0, i136);
                    int iUU80 = KK.UU();
                    short s93 = (short) (((~(-6643)) & iUU80) | ((~iUU80) & (-6643)));
                    int iUU81 = KK.UU();
                    short s94 = (short) ((iUU81 | (-29618)) & ((~iUU81) | (~(-29618))));
                    int[] iArr43 = new int["\u0005{p9kwlyunh1evrrmo*dn^e&_b".length()];
                    Xr xr43 = new Xr("\u0005{p9kwlyunh1evrrmo*dn^e&_b");
                    short s95 = 0;
                    while (xr43.zm()) {
                        int iHm43 = xr43.hm();
                        AbstractC0283bU abstractC0283bUUU43 = AbstractC0283bU.UU(iHm43);
                        int iBj34 = abstractC0283bUUU43.bj(iHm43);
                        int i140 = s93 + s95;
                        int i141 = (i140 & iBj34) + (i140 | iBj34);
                        int i142 = s94;
                        while (i142 != 0) {
                            int i143 = i141 ^ i142;
                            i142 = (i141 & i142) << 1;
                            i141 = i143;
                        }
                        iArr43[s95] = abstractC0283bUUU43.kj(i141);
                        int i144 = 1;
                        while (i144 != 0) {
                            int i145 = s95 ^ i144;
                            i144 = (s95 & i144) << 1;
                            s95 = i145 == true ? 1 : 0;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue24 = builderWithValueBackReference6.withValue(str12, new String(iArr43, 0, s95));
                    int iUU82 = GZ.UU();
                    short s96 = (short) ((iUU82 | 11893) & ((~iUU82) | (~11893)));
                    int[] iArr44 = new int["\u0007r~\ty".length()];
                    Xr xr44 = new Xr("\u0007r~\ty");
                    int i146 = 0;
                    while (xr44.zm()) {
                        int iHm44 = xr44.hm();
                        AbstractC0283bU abstractC0283bUUU44 = AbstractC0283bU.UU(iHm44);
                        s96 = s96;
                        int i147 = (s96 & s96) + (s96 | s96);
                        iArr44[i146] = abstractC0283bUUU44.kj(abstractC0283bUUU44.bj(iHm44) - ((i147 & i146) + (i147 | i146)));
                        i146++;
                    }
                    String jsonString16 = contactAccessorSdk5.getJsonString(jSONObject6, new String(iArr44, 0, i146));
                    short sUU21 = (short) (ZK.UU() ^ 24544);
                    int iUU83 = ZK.UU();
                    short s97 = (short) (((~21301) & iUU83) | ((~iUU83) & 21301));
                    int[] iArr45 = new int["k\u001es5#".length()];
                    Xr xr45 = new Xr("k\u001es5#");
                    int i148 = 0;
                    while (xr45.zm()) {
                        int iHm45 = xr45.hm();
                        AbstractC0283bU abstractC0283bUUU45 = AbstractC0283bU.UU(iHm45);
                        int iBj35 = abstractC0283bUUU45.bj(iHm45);
                        int i149 = C0495yd.UU[i148 % C0495yd.UU.length] ^ ((sUU21 + sUU21) + (i148 * s97));
                        iArr45[i148] = abstractC0283bUUU45.kj((i149 & iBj35) + (i149 | iBj35));
                        i148++;
                    }
                    ContentProviderOperation.Builder builderWithValue25 = builderWithValue24.withValue(new String(iArr45, 0, i148), jsonString16);
                    short sUU22 = (short) (ZK.UU() ^ 15230);
                    int[] iArr46 = new int["osi]".length()];
                    Xr xr46 = new Xr("osi]");
                    int i150 = 0;
                    while (xr46.zm()) {
                        int iHm46 = xr46.hm();
                        AbstractC0283bU abstractC0283bUUU46 = AbstractC0283bU.UU(iHm46);
                        iArr46[i150] = abstractC0283bUUU46.kj(abstractC0283bUUU46.bj(iHm46) - (((~i150) & sUU22) | ((~sUU22) & i150)));
                        i150++;
                    }
                    String str13 = new String(iArr46, 0, i150);
                    Integer numValueOf5 = Integer.valueOf(contactAccessorSdk5.getImType(contactAccessorSdk5.getJsonString(jSONObject6, str13)));
                    int iUU84 = GZ.UU();
                    short s98 = (short) (((~2671) & iUU84) | ((~iUU84) & 2671));
                    short sUU23 = (short) (GZ.UU() ^ 10897);
                    int[] iArr47 = new int["\n\"KUO".length()];
                    Xr xr47 = new Xr("\n\"KUO");
                    int i151 = 0;
                    while (xr47.zm()) {
                        int iHm47 = xr47.hm();
                        AbstractC0283bU abstractC0283bUUU47 = AbstractC0283bU.UU(iHm47);
                        iArr47[i151] = abstractC0283bUUU47.kj(abstractC0283bUUU47.bj(iHm47) - ((i151 * sUU23) ^ s98));
                        i151++;
                    }
                    ContentProviderOperation.Builder builderWithValue26 = builderWithValue25.withValue(new String(iArr47, 0, i151), numValueOf5);
                    int iUU85 = GZ.UU();
                    short s99 = (short) ((iUU85 | 15921) & ((~iUU85) | (~15921)));
                    int iUU86 = GZ.UU();
                    arrayList.add(builderWithValue26.withValue(C0368kv.BU("RPdR(", s99, (short) (((~22340) & iUU86) | ((~iUU86) & 22340))), contactAccessorSdk5.getJsonString(jSONObject6, str13)).build());
                }
            }
        } catch (JSONException unused5) {
            LOG.d(str6, str3);
        }
        int iUU87 = Xe.UU();
        String jsonString17 = contactAccessorSdk5.getJsonString(jSONObject, QS.PU("\u001c\u001c \u0010", (short) (((~(-16729)) & iUU87) | ((~iUU87) & (-16729)))));
        if (jsonString17 != null) {
            ContentProviderOperation.Builder builderWithValueBackReference7 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(strVU, 0);
            int iUU88 = C0333iU.UU();
            arrayList.add(builderWithValueBackReference7.withValue(str5, Lq.xU("'N(TyKg\bW\u0010#T8>iSsz`F\u0014/\u001ff\t\b1z", (short) (((~5583) & iUU88) | ((~iUU88) & 5583)))).withValue(strBU, jsonString17).build());
        }
        short sUU24 = (short) (C0333iU.UU() ^ 20506);
        int iUU89 = C0333iU.UU();
        String jsonString18 = contactAccessorSdk5.getJsonString(jSONObject, LX.pU("6\u0011vY!'fy", sUU24, (short) ((iUU89 | 16554) & ((~iUU89) | (~16554)))));
        if (jsonString18 != null) {
            ContentProviderOperation.Builder builderWithValueBackReference8 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(strVU, 0);
            int iUU90 = Xe.UU();
            short s100 = (short) ((iUU90 | (-16688)) & ((~iUU90) | (~(-16688))));
            int[] iArr48 = new int["RKB\rAOFUSNJ\u0015K^\\^[_\u001cXdV_\"b^YbfZg`".length()];
            Xr xr48 = new Xr("RKB\rAOFUSNJ\u0015K^\\^[_\u001cXdV_\"b^YbfZg`");
            short s101 = 0;
            while (xr48.zm()) {
                int iHm48 = xr48.hm();
                AbstractC0283bU abstractC0283bUUU48 = AbstractC0283bU.UU(iHm48);
                iArr48[s101] = abstractC0283bUUU48.kj(abstractC0283bUUU48.bj(iHm48) - (s100 + s101));
                int i152 = 1;
                while (i152 != 0) {
                    int i153 = s101 ^ i152;
                    i152 = (s101 & i152) << 1;
                    s101 = i153 == true ? 1 : 0;
                }
            }
            arrayList.add(builderWithValueBackReference8.withValue(str5, new String(iArr48, 0, s101)).withValue(strBU, jsonString18).build());
        }
        int iUU91 = Xe.UU();
        short s102 = (short) (((~(-18321)) & iUU91) | ((~iUU91) & (-18321)));
        int iUU92 = Xe.UU();
        try {
            JSONArray jSONArray6 = jSONObject.getJSONArray(ServiceConnectionC0361kT.XU("\u0015\u0013\u000e\u0016", s102, (short) ((iUU92 | (-23013)) & ((~iUU92) | (~(-23013))))));
            if (jSONArray6 != null) {
                for (int i154 = 0; i154 < jSONArray6.length(); i154 = (i154 & 1) + (i154 | 1)) {
                    JSONObject jSONObject7 = (JSONObject) jSONArray6.get(i154);
                    contactAccessorSdk5 = contactAccessorSdk5;
                    ContentProviderOperation.Builder builderNewInsert6 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    short sUU25 = (short) (GZ.UU() ^ 1390);
                    int iUU93 = GZ.UU();
                    ContentProviderOperation.Builder builderWithValueBackReference9 = builderNewInsert6.withValueBackReference(TL.JU(".Y @s0_\u001b8v;Z\u0019A", sUU25, (short) (((~5044) & iUU93) | ((~iUU93) & 5044))), 0);
                    String strVU3 = C0520zr.VU("[\u007fBY@!s@", (short) (ZK.UU() ^ 827));
                    int iUU94 = Xe.UU();
                    short s103 = (short) (((~(-30172)) & iUU94) | ((~iUU94) & (-30172)));
                    int[] iArr49 = new int["of[$VbWd`YS\u001cPa]]XZ\u0015OYIP\u0011XEAQFP@".length()];
                    Xr xr49 = new Xr("of[$VbWd`YS\u001cPa]]XZ\u0015OYIP\u0011XEAQFP@");
                    int i155 = 0;
                    while (xr49.zm()) {
                        int iHm49 = xr49.hm();
                        AbstractC0283bU abstractC0283bUUU49 = AbstractC0283bU.UU(iHm49);
                        int iBj36 = abstractC0283bUUU49.bj(iHm49);
                        int i156 = (s103 & i155) + (s103 | i155);
                        iArr49[i155] = abstractC0283bUUU49.kj((i156 & iBj36) + (i156 | iBj36));
                        i155++;
                    }
                    ContentProviderOperation.Builder builderWithValue27 = builderWithValueBackReference9.withValue(strVU3, new String(iArr49, 0, i155));
                    int iUU95 = C0478xe.UU();
                    short s104 = (short) (((~(-263)) & iUU95) | ((~iUU95) & (-263)));
                    int[] iArr50 = new int["\u0019\u0003\r\u0015\u0004".length()];
                    Xr xr50 = new Xr("\u0019\u0003\r\u0015\u0004");
                    int i157 = 0;
                    while (xr50.zm()) {
                        int iHm50 = xr50.hm();
                        AbstractC0283bU abstractC0283bUUU50 = AbstractC0283bU.UU(iHm50);
                        iArr50[i157] = abstractC0283bUUU50.kj(s104 + s104 + i157 + abstractC0283bUUU50.bj(iHm50));
                        int i158 = 1;
                        while (i158 != 0) {
                            int i159 = i157 ^ i158;
                            i158 = (i157 & i158) << 1;
                            i157 = i159;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue28 = builderWithValue27.withValue(C0300eb.QU("3/A-{", (short) (C0333iU.UU() ^ 19540)), contactAccessorSdk5.getJsonString(jSONObject7, new String(iArr50, 0, i157)));
                    short sUU26 = (short) (C0478xe.UU() ^ (-8367));
                    int iUU96 = C0478xe.UU();
                    short s105 = (short) (((~(-18584)) & iUU96) | ((~iUU96) & (-18584)));
                    int[] iArr51 = new int[">B8,".length()];
                    Xr xr51 = new Xr(">B8,");
                    short s106 = 0;
                    while (xr51.zm()) {
                        int iHm51 = xr51.hm();
                        AbstractC0283bU abstractC0283bUUU51 = AbstractC0283bU.UU(iHm51);
                        int iBj37 = abstractC0283bUUU51.bj(iHm51);
                        int i160 = (sUU26 & s106) + (sUU26 | s106);
                        while (iBj37 != 0) {
                            int i161 = i160 ^ iBj37;
                            iBj37 = (i160 & iBj37) << 1;
                            i160 = i161;
                        }
                        iArr51[s106] = abstractC0283bUUU51.kj(i160 - s105);
                        int i162 = 1;
                        while (i162 != 0) {
                            int i163 = s106 ^ i162;
                            i162 = (s106 & i162) << 1;
                            s106 = i163 == true ? 1 : 0;
                        }
                    }
                    String str14 = new String(iArr51, 0, s106);
                    Integer numValueOf6 = Integer.valueOf(contactAccessorSdk5.getContactType(contactAccessorSdk5.getJsonString(jSONObject7, str14)));
                    int iUU97 = qd.UU();
                    short s107 = (short) ((iUU97 | (-23084)) & ((~iUU97) | (~(-23084))));
                    int[] iArr52 = new int["B@TB\u0014".length()];
                    Xr xr52 = new Xr("B@TB\u0014");
                    int i164 = 0;
                    while (xr52.zm()) {
                        int iHm52 = xr52.hm();
                        AbstractC0283bU abstractC0283bUUU52 = AbstractC0283bU.UU(iHm52);
                        int iBj38 = abstractC0283bUUU52.bj(iHm52);
                        short s108 = s107;
                        int i165 = s107;
                        while (i165 != 0) {
                            int i166 = s108 ^ i165;
                            i165 = (s108 & i165) << 1;
                            s108 = i166 == true ? 1 : 0;
                        }
                        int i167 = (s108 & s107) + (s108 | s107);
                        int i168 = i164;
                        while (i168 != 0) {
                            int i169 = i167 ^ i168;
                            i168 = (i167 & i168) << 1;
                            i167 = i169;
                        }
                        iArr52[i164] = abstractC0283bUUU52.kj(iBj38 - i167);
                        i164 = (i164 & 1) + (i164 | 1);
                    }
                    ContentProviderOperation.Builder builderWithValue29 = builderWithValue28.withValue(new String(iArr52, 0, i164), numValueOf6);
                    int iUU98 = ZK.UU();
                    short s109 = (short) (((~5506) & iUU98) | ((~iUU98) & 5506));
                    int iUU99 = ZK.UU();
                    arrayList.add(builderWithValue29.withValue(C0388nq.GU("\u001e\u001a,\u0018h", s109, (short) ((iUU99 | 9263) & ((~iUU99) | (~9263)))), contactAccessorSdk5.getJsonString(jSONObject7, str14)).build());
                }
            }
        } catch (JSONException unused6) {
            int iUU100 = C0478xe.UU();
            short s110 = (short) ((iUU100 | (-22566)) & ((~iUU100) | (~(-22566))));
            int[] iArr53 = new int["\u0004180)e57=i21AmF53E<H:I".length()];
            Xr xr53 = new Xr("\u0004180)e57=i21AmF53E<H:I");
            int i170 = 0;
            while (xr53.zm()) {
                int iHm53 = xr53.hm();
                AbstractC0283bU abstractC0283bUUU53 = AbstractC0283bU.UU(iHm53);
                iArr53[i170] = abstractC0283bUUU53.kj(abstractC0283bUUU53.bj(iHm53) - ((s110 + s110) + i170));
                i170 = (i170 & 1) + (i170 | 1);
            }
            LOG.d(str6, new String(iArr53, 0, i170));
        }
        Date birthday = contactAccessorSdk5.getBirthday(jSONObject);
        if (birthday != null) {
            ContentProviderOperation.Builder builderWithValueBackReference10 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(strVU, 0);
            short sUU27 = (short) (ZK.UU() ^ 31726);
            int iUU101 = ZK.UU();
            arrayList.add(builderWithValueBackReference10.withValue(str5, XW.jU("!\u00153'Igs\r\\-L\u001eK\u0001Q\u0013'+d{=\u000bV3K\u0005X\u000e`KB\f;\u0003?3J", sUU27, (short) (((~20971) & iUU101) | ((~iUU101) & 20971)))).withValue(str4, 3).withValue(strBU, birthday.toString()).build());
        }
        int iUU102 = KK.UU();
        try {
            JSONArray jSONArray7 = jSONObject.getJSONArray(uq.vU("{tx~v{", (short) (((~(-4218)) & iUU102) | ((~iUU102) & (-4218)))));
            if (jSONArray7 != null) {
                int i171 = 0;
                while (i171 < jSONArray7.length()) {
                    JSONObject jSONObject8 = (JSONObject) jSONArray7.get(i171);
                    contactAccessorSdk5 = contactAccessorSdk5;
                    short sUU28 = (short) (Xe.UU() ^ (-11290));
                    int iUU103 = Xe.UU();
                    short s111 = (short) (((~(-25530)) & iUU103) | ((~iUU103) & (-25530)));
                    int[] iArr54 = new int["q\"d%J".length()];
                    Xr xr54 = new Xr("q\"d%J");
                    short s112 = 0;
                    while (xr54.zm()) {
                        int iHm54 = xr54.hm();
                        AbstractC0283bU abstractC0283bUUU54 = AbstractC0283bU.UU(iHm54);
                        int iBj39 = abstractC0283bUUU54.bj(iHm54);
                        int i172 = s112 * s111;
                        iArr54[s112] = abstractC0283bUUU54.kj(iBj39 - (((~sUU28) & i172) | ((~i172) & sUU28)));
                        s112 = (s112 & 1) + (s112 | 1);
                    }
                    byte[] photoBytes = contactAccessorSdk5.getPhotoBytes(contactAccessorSdk5.getJsonString(jSONObject8, new String(iArr54, 0, s112)));
                    ContentProviderOperation.Builder builderNewInsert7 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU104 = Xe.UU();
                    ContentProviderOperation.Builder builderWithValue30 = builderNewInsert7.withValueBackReference(C0368kv.BU("bRiRWddkY\\nZea", (short) (((~(-1972)) & iUU104) | ((~iUU104) & (-1972))), (short) (Xe.UU() ^ (-26281))), 0).withValue(QS.PU("!*\u0015()#\u0017#\u000f\u001f \u0016\u0019\f\u001c\"", (short) (GZ.UU() ^ 19359)), 1);
                    int iUU105 = qd.UU();
                    String strXU = Lq.xU("5aI$t.;r", (short) ((iUU105 | (-6694)) & ((~iUU105) | (~(-6694)))));
                    short sUU29 = (short) (KK.UU() ^ (-18766));
                    int iUU106 = KK.UU();
                    ContentProviderOperation.Builder builderWithValue31 = builderWithValue30.withValue(strXU, LX.pU("z\u0002]l\u007fX\u0007V<\u001a(r\u001e\tM\u007f%Iua\b2]\u007ff&ctO", sUU29, (short) ((iUU106 | (-20309)) & ((~iUU106) | (~(-20309))))));
                    int iUU107 = KK.UU();
                    arrayList.add(builderWithValue31.withValue(C0470xS.UU("xv\u000bxIN", (short) (((~(-9868)) & iUU107) | ((~iUU107) & (-9868)))), photoBytes).build());
                    int i173 = 1;
                    while (i173 != 0) {
                        int i174 = i171 ^ i173;
                        i173 = (i171 & i173) << 1;
                        i171 = i174;
                    }
                }
            }
        } catch (JSONException unused7) {
            int iUU108 = qd.UU();
            short s113 = (short) (((~(-30551)) & iUU108) | ((~iUU108) & (-30551)));
            int iUU109 = qd.UU();
            LOG.d(str6, ServiceConnectionC0361kT.XU("u#*\"\u001bW')/[$#3_1*2849", s113, (short) ((iUU109 | (-1163)) & ((~iUU109) | (~(-1163))))));
        }
        String lastPathSegment = null;
        try {
            ContentResolver contentResolver = contactAccessorSdk5.mApp.getActivity().getContentResolver();
            int iUU110 = qd.UU();
            short s114 = (short) (((~(-14747)) & iUU110) | ((~iUU110) & (-14747)));
            int iUU111 = qd.UU();
            ContentProviderResult[] contentProviderResultArrApplyBatch = contentResolver.applyBatch(TL.JU("\u00183\u0019AUJh?<\u001eaS\t]D2\u007f*#\u000b", s114, (short) ((iUU111 | (-5497)) & ((~iUU111) | (~(-5497))))), arrayList);
            if (contentProviderResultArrApplyBatch.length < 0) {
                return null;
            }
            lastPathSegment = contentProviderResultArrApplyBatch[0].uri.getLastPathSegment();
            return lastPathSegment;
        } catch (OperationApplicationException e) {
            LOG.e(str6, e.getMessage(), e);
            return lastPathSegment;
        } catch (RemoteException e2) {
            LOG.e(str6, e2.getMessage(), e2);
            return lastPathSegment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v76, types: [int] */
    /* JADX WARN: Type inference failed for: r0v90, types: [int] */
    private JSONObject emailQuery(Cursor cursor) throws JSONException {
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-1683)) & ((~iUU) | (~(-1683))));
        int[] iArr = new int["-)u\\:^\u0014SETV:xnbH".length()];
        Xr xr = new Xr("-)u\\:^\u0014SETV:xnbH");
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
            iArr[i] = abstractC0283bUUU.kj(iBj - (s2 ^ s3));
            i++;
        }
        String str = new String(iArr, 0, i);
        JSONObject jSONObject = new JSONObject();
        int iUU2 = C0333iU.UU();
        short s4 = (short) (((~27556) & iUU2) | ((~iUU2) & 27556));
        int[] iArr2 = new int["b^p\\,".length()];
        Xr xr2 = new Xr("b^p\\,");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i5 = s4 + i4;
            iArr2[i4] = abstractC0283bUUU2.kj((i5 & iBj2) + (i5 | iBj2));
            i4++;
        }
        try {
            int i6 = cursor.getInt(cursor.getColumnIndexOrThrow(new String(iArr2, 0, i4)));
            int iUU3 = KK.UU();
            String string = cursor.getString(cursor.getColumnIndexOrThrow(C0317gZ.KU(" \u001c.\u001aj", (short) (((~(-19735)) & iUU3) | ((~iUU3) & (-19735))))));
            if (i6 != 0) {
                string = getContactType(i6);
            }
            int iUU4 = qd.UU();
            String strQU = C0300eb.QU("lf", (short) (((~(-23173)) & iUU4) | ((~iUU4) & (-23173))));
            int iUU5 = C0478xe.UU();
            short s5 = (short) ((iUU5 | (-4806)) & ((~iUU5) | (~(-4806))));
            int iUU6 = C0478xe.UU();
            short s6 = (short) ((iUU6 | (-748)) & ((~iUU6) | (~(-748))));
            int[] iArr3 = new int["U^X".length()];
            Xr xr3 = new Xr("U^X");
            short s7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i7 = s5 + s7;
                iArr3[s7] = abstractC0283bUUU3.kj(((i7 & iBj3) + (i7 | iBj3)) - s6);
                s7 = (s7 & 1) + (s7 | 1);
            }
            jSONObject.put(strQU, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr3, 0, s7))));
            int iUU7 = C0333iU.UU();
            short s8 = (short) ((iUU7 | 11397) & ((~iUU7) | (~11397)));
            int[] iArr4 = new int["QTHJ".length()];
            Xr xr4 = new Xr("QTHJ");
            int i8 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int i9 = s8 + s8 + s8;
                iArr4[i8] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((i9 & i8) + (i9 | i8)));
                i8++;
            }
            jSONObject.put(new String(iArr4, 0, i8), false);
            int iUU8 = ZK.UU();
            short s9 = (short) ((iUU8 | 25887) & ((~iUU8) | (~25887)));
            int iUU9 = ZK.UU();
            String strGU = C0388nq.GU("4\u001e(0\u001f", s9, (short) ((iUU9 | 30361) & ((~iUU9) | (~30361))));
            short sUU = (short) (qd.UU() ^ (-25588));
            int[] iArr5 = new int["XVjX)".length()];
            Xr xr5 = new Xr("XVjX)");
            short s10 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                short s11 = sUU;
                int i10 = sUU;
                while (i10 != 0) {
                    int i11 = s11 ^ i10;
                    i10 = (s11 & i10) << 1;
                    s11 = i11 == true ? 1 : 0;
                }
                iArr5[s10] = abstractC0283bUUU5.kj(iBj4 - ((s11 & s10) + (s11 | s10)));
                s10 = (s10 & 1) + (s10 | 1);
            }
            jSONObject.put(strGU, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr5, 0, s10))));
            int iUU10 = ZK.UU();
            short s12 = (short) (((~12683) & iUU10) | ((~iUU10) & 12683));
            int iUU11 = ZK.UU();
            short s13 = (short) ((iUU11 | 28647) & ((~iUU11) | (~28647)));
            int[] iArr6 = new int["A=_%".length()];
            Xr xr6 = new Xr("A=_%");
            short s14 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj5 = abstractC0283bUUU6.bj(iHm6);
                short s15 = C0495yd.UU[s14 % C0495yd.UU.length];
                int i12 = (s12 & s12) + (s12 | s12) + (s14 * s13);
                int i13 = (s15 | i12) & ((~s15) | (~i12));
                iArr6[s14] = abstractC0283bUUU6.kj((i13 & iBj5) + (i13 | iBj5));
                int i14 = 1;
                while (i14 != 0) {
                    int i15 = s14 ^ i14;
                    i14 = (s14 & i14) << 1;
                    s14 = i15 == true ? 1 : 0;
                }
            }
            jSONObject.put(new String(iArr6, 0, s14), string);
        } catch (IllegalArgumentException e) {
            LOG.e(str, e.getMessage(), e);
        } catch (JSONException e2) {
            LOG.e(str, e2.getMessage(), e2);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    private int getAddressType(String str) {
        if (str == null) {
            return 3;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        int iUU = ZK.UU();
        if (uq.vU("' $\u001e", (short) ((iUU | 885) & ((~iUU) | (~885)))).equals(lowerCase)) {
            return 2;
        }
        int iUU2 = KK.UU();
        short s = (short) (((~(-21076)) & iUU2) | ((~iUU2) & (-21076)));
        short sUU = (short) (KK.UU() ^ (-593));
        int[] iArr = new int["S\u0019\u0016\u001c2".length()];
        Xr xr = new Xr("S\u0019\u0016\u001c2");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s2 * sUU) ^ s));
            s2 = (s2 & 1) + (s2 | 1);
        }
        if (new String(iArr, 0, s2).equals(lowerCase)) {
            return 3;
        }
        int iUU3 = ZK.UU();
        short s3 = (short) (((~20409) & iUU3) | ((~iUU3) & 20409));
        int iUU4 = ZK.UU();
        return C0368kv.BU("dlkd", s3, (short) ((iUU4 | 10680) & ((~iUU4) | (~10680)))).equals(lowerCase) ? 1 : 0;
    }

    private String getAddressType(int i) {
        if (i == 1) {
            int iUU = KK.UU();
            short s = (short) (((~(-23438)) & iUU) | ((~iUU) & (-23438)));
            int iUU2 = KK.UU();
            return LX.pU("\u000f\"-\u001d", s, (short) ((iUU2 | (-28823)) & ((~iUU2) | (~(-28823)))));
        }
        if (i != 2) {
            int iUU3 = ZK.UU();
            return QS.PU("Z^QMY", (short) (((~19052) & iUU3) | ((~iUU3) & 19052)));
        }
        int iUU4 = qd.UU();
        return Lq.xU("\n:\u001fs", (short) ((iUU4 | (-31042)) & ((~iUU4) | (~(-31042)))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    private Date getBirthday(Cursor cursor) {
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-13735)) & ((~iUU) | (~(-13735))));
        int[] iArr = new int["\\Zn\\-".length()];
        Xr xr = new Xr("\\Zn\\-");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + i));
            i++;
        }
        try {
            return Date.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr, 0, i))));
        } catch (IllegalArgumentException e) {
            int iUU2 = GZ.UU();
            short s2 = (short) ((iUU2 | 23784) & ((~iUU2) | (~23784)));
            int iUU3 = GZ.UU();
            short s3 = (short) (((~13474) & iUU3) | ((~iUU3) & 13474));
            int[] iArr2 = new int["+XX_MPbb1TUXghei".length()];
            Xr xr2 = new Xr("+XX_MPbb1TUXghei");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2) - (s2 + s4);
                iArr2[s4] = abstractC0283bUUU2.kj((iBj & s3) + (iBj | s3));
                s4 = (s4 & 1) + (s4 | 1);
            }
            LOG.e(new String(iArr2, 0, s4), TL.JU("&a\bh\u007f\\:d\u0004,y\u0010~Fh\u000ev1\u000b\u001b \u0010\\z !p\u0012>\u0011\u001d$\fS\\A+J&n8@g>^9", (short) (Bf.UU() ^ (-27837)), (short) (Bf.UU() ^ (-16927))), e);
            return null;
        }
    }

    private Date getBirthday(JSONObject jSONObject) {
        int iUU = KK.UU();
        try {
            return new Date(Long.valueOf(jSONObject.getLong(C0520zr.VU("<s+MP\u001fwX", (short) (((~(-527)) & iUU) | ((~iUU) & (-527)))))).longValue());
        } catch (JSONException e) {
            int iUU2 = C0478xe.UU();
            String strGU = ServiceConnectionC0361kT.gU("{'%*\u0016\u0017'%q\u0013\u0012\u0013 \u001f\u001a\u001c", (short) ((iUU2 | (-8428)) & ((~iUU2) | (~(-8428)))));
            int iUU3 = Bf.UU();
            short s = (short) (((~(-18219)) & iUU3) | ((~iUU3) & (-18219)));
            int[] iArr = new int["\u0004/4*![))-W\u001e\u001b)S\u0015\u001b#$\u0017\u0012\u000e%J\u0010\u001b\u0017\u0014Envqo@\u000f\u0001\b\u0002~\u000f".length()];
            Xr xr = new Xr("\u0004/4*![))-W\u001e\u001b)S\u0015\u001b#$\u0017\u0012\u000e%J\u0010\u001b\u0017\u0014Envqo@\u000f\u0001\b\u0002~\u000f");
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
                int i4 = s2 + i;
                while (iBj != 0) {
                    int i5 = i4 ^ iBj;
                    iBj = (i4 & iBj) << 1;
                    i4 = i5;
                }
                iArr[i] = abstractC0283bUUU.kj(i4);
                i++;
            }
            LOG.e(strGU, new String(iArr, 0, i), e);
            return null;
        }
    }

    private int getContactType(String str) {
        if (str == null) {
            return 3;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        int iUU = C0478xe.UU();
        if (C0300eb.QU("7=>5", (short) (((~(-11391)) & iUU) | ((~iUU) & (-11391)))).equals(lowerCase)) {
            return 1;
        }
        int iUU2 = Bf.UU();
        if (C0290cX.uU("1(*\"", (short) ((iUU2 | (-10897)) & ((~iUU2) | (~(-10897)))), (short) (Bf.UU() ^ (-10859))).equals(lowerCase)) {
            return 2;
        }
        int iUU3 = C0333iU.UU();
        if (C0470xS.kU("5;0.<", (short) (((~26521) & iUU3) | ((~iUU3) & 26521))).equals(lowerCase)) {
            return 3;
        }
        int iUU4 = Xe.UU();
        short s = (short) (((~(-25228)) & iUU4) | ((~iUU4) & (-25228)));
        int iUU5 = Xe.UU();
        short s2 = (short) ((iUU5 | (-2200)) & ((~iUU5) | (~(-2200))));
        int[] iArr = new int["%&\u0018\u001e \u0018".length()];
        Xr xr = new Xr("%&\u0018\u001e \u0018");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (s & i) + (s | i);
            int i3 = (i2 & iBj) + (i2 | iBj);
            iArr[i] = abstractC0283bUUU.kj((i3 & s2) + (i3 | s2));
            i++;
        }
        return new String(iArr, 0, i).equals(lowerCase) ? 4 : 0;
    }

    private String getContactType(int i) {
        if (i == 0) {
            int iUU = ZK.UU();
            short s = (short) ((iUU | 13104) & ((~iUU) | (~13104)));
            short sUU = (short) (ZK.UU() ^ 31791);
            int[] iArr = new int["fyxzvu".length()];
            Xr xr = new Xr("fyxzvu");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i3 = i2;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
                iArr[i2] = abstractC0283bUUU.kj((iBj - s2) - sUU);
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = i2 ^ i5;
                    i5 = (i2 & i5) << 1;
                    i2 = i6;
                }
            }
            return new String(iArr, 0, i2);
        }
        if (i == 1) {
            int iUU2 = Xe.UU();
            short s3 = (short) (((~(-16954)) & iUU2) | ((~iUU2) & (-16954)));
            short sUU2 = (short) (Xe.UU() ^ (-27293));
            int[] iArr2 = new int["@ff`".length()];
            Xr xr2 = new Xr("@ff`");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s4 * sUU2) ^ s3));
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = s4 ^ i7;
                    i7 = (s4 & i7) << 1;
                    s4 = i8 == true ? 1 : 0;
                }
            }
            return new String(iArr2, 0, s4);
        }
        if (i != 2) {
            if (i != 4) {
                int iUU3 = qd.UU();
                return C0470xS.bU("\u0016\u001c\u0011\u000f\u001d", (short) ((iUU3 | (-14691)) & ((~iUU3) | (~(-14691)))));
            }
            int iUU4 = Xe.UU();
            short s5 = (short) (((~(-30103)) & iUU4) | ((~iUU4) & (-30103)));
            int iUU5 = Xe.UU();
            return XW.jU("ZDT\u0007l\u0006", s5, (short) (((~(-27249)) & iUU5) | ((~iUU5) & (-27249))));
        }
        short sUU3 = (short) (KK.UU() ^ (-9213));
        int[] iArr3 = new int["aXZR".length()];
        Xr xr3 = new Xr("aXZR");
        short s6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU3 | s6) & ((~sUU3) | (~s6))));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s6 ^ i9;
                i9 = (s6 & i9) << 1;
                s6 = i10 == true ? 1 : 0;
            }
        }
        return new String(iArr3, 0, s6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v87, types: [int] */
    private int getImType(String str) {
        if (str == null) {
            return -1;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        int iUU = KK.UU();
        if (QS.PU("IPS", (short) ((iUU | (-28081)) & ((~iUU) | (~(-28081))))).equals(lowerCase)) {
            return 0;
        }
        if (Lq.xU("R\u0011tKI\u0007cB\u0002Of", (short) (GZ.UU() ^ 18888)).equals(lowerCase)) {
            return 5;
        }
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | 17029) & ((~iUU2) | (~17029)));
        int iUU3 = C0333iU.UU();
        short s2 = (short) ((iUU3 | 17218) & ((~iUU3) | (~17218)));
        int[] iArr = new int["?xR".length()];
        Xr xr = new Xr("?xR");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = (s3 * s2) + s;
            iArr[s3] = abstractC0283bUUU.kj(iBj - (((~i) & s4) | ((~s4) & i)));
            s3 = (s3 & 1) + (s3 | 1);
        }
        if (new String(iArr, 0, s3).equals(lowerCase)) {
            return 6;
        }
        int iUU4 = GZ.UU();
        short s5 = (short) ((iUU4 | 16359) & ((~iUU4) | (~16359)));
        int[] iArr2 = new int["C;=>BP".length()];
        Xr xr2 = new Xr("C;=>BP");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s6] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s5 + s6));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s6 ^ i2;
                i2 = (s6 & i2) << 1;
                s6 = i3 == true ? 1 : 0;
            }
        }
        if (new String(iArr2, 0, s6).equals(lowerCase)) {
            return 7;
        }
        int iUU5 = Bf.UU();
        short s7 = (short) (((~(-31271)) & iUU5) | ((~iUU5) & (-31271)));
        int iUU6 = Bf.UU();
        if (ServiceConnectionC0361kT.XU("dkg", s7, (short) (((~(-22472)) & iUU6) | ((~iUU6) & (-22472)))).equals(lowerCase)) {
            return 1;
        }
        int iUU7 = GZ.UU();
        short s8 = (short) (((~971) & iUU7) | ((~iUU7) & 971));
        short sUU = (short) (GZ.UU() ^ 1557);
        int[] iArr3 = new int["\u001a{Rt8Y0N\u001fY".length()];
        Xr xr3 = new Xr("\u001a{Rt8Y0N\u001fY");
        short s9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i4 = s9 * sUU;
            int i5 = (i4 | s8) & ((~i4) | (~s8));
            while (iBj2 != 0) {
                int i6 = i5 ^ iBj2;
                iBj2 = (i5 & iBj2) << 1;
                i5 = i6;
            }
            iArr3[s9] = abstractC0283bUUU3.kj(i5);
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s9 ^ i7;
                i7 = (s9 & i7) << 1;
                s9 = i8 == true ? 1 : 0;
            }
        }
        if (new String(iArr3, 0, s9).equals(lowerCase)) {
            return 8;
        }
        int iUU8 = C0333iU.UU();
        if (C0520zr.VU("\fZ", (short) (((~28774) & iUU8) | ((~iUU8) & 28774))).equals(lowerCase)) {
            return 4;
        }
        int iUU9 = C0478xe.UU();
        if (ServiceConnectionC0361kT.gU("0'4*\u001e", (short) ((iUU9 | (-3630)) & ((~iUU9) | (~(-3630))))).equals(lowerCase)) {
            return 3;
        }
        int iUU10 = qd.UU();
        return C0317gZ.KU("oV\\ba", (short) ((iUU10 | (-71)) & ((~iUU10) | (~(-71))))).equals(lowerCase) ? 2 : -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    private String getImType(int i) {
        switch (i) {
            case 0:
                int iUU = ZK.UU();
                short s = (short) (((~14749) & iUU) | ((~iUU) & 14749));
                int[] iArr = new int["FMP".length()];
                Xr xr = new Xr("FMP");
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
                    int i5 = s;
                    while (i5 != 0) {
                        int i6 = s2 ^ i5;
                        i5 = (s2 & i5) << 1;
                        s2 = i6 == true ? 1 : 0;
                    }
                    int i7 = i2;
                    while (i7 != 0) {
                        int i8 = s2 ^ i7;
                        i7 = (s2 & i7) << 1;
                        s2 = i8 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(s2 + iBj);
                    i2++;
                }
                return new String(iArr, 0, i2);
            case 1:
                short sUU = (short) (C0333iU.UU() ^ 13099);
                int iUU2 = C0333iU.UU();
                return C0368kv.BU("\u000f\u0016\u0012", sUU, (short) ((iUU2 | 30780) & ((~iUU2) | (~30780))));
            case 2:
                int iUU3 = Bf.UU();
                return LK.qU("W\u0012Gx'", (short) (((~(-6862)) & iUU3) | ((~iUU3) & (-6862))), (short) (Bf.UU() ^ (-28300)));
            case 3:
                int iUU4 = C0478xe.UU();
                short s3 = (short) (((~(-15446)) & iUU4) | ((~iUU4) & (-15446)));
                int[] iArr2 = new int["\f#4*\u001a".length()];
                Xr xr2 = new Xr("\f#4*\u001a");
                short s4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s3 | s4) & ((~s3) | (~s4))));
                    s4 = (s4 & 1) + (s4 | 1);
                }
                return new String(iArr2, 0, s4);
            case 4:
                return XW.jU("\u001ai", (short) (KK.UU() ^ (-9973)), (short) (KK.UU() ^ (-13628)));
            case 5:
                int iUU5 = ZK.UU();
                return C0470xS.bU("y#$\u001d#\u001dX\u000e\u001c((", (short) ((iUU5 | 13680) & ((~iUU5) | (~13680))));
            case 6:
                short sUU2 = (short) (ZK.UU() ^ 16059);
                int iUU6 = ZK.UU();
                return C0388nq.GU("XQ^", sUU2, (short) ((iUU6 | 20467) & ((~iUU6) | (~20467))));
            case 7:
                int iUU7 = Bf.UU();
                short s5 = (short) ((iUU7 | (-443)) & ((~iUU7) | (~(-443))));
                int[] iArr3 = new int["E]_`dr".length()];
                Xr xr3 = new Xr("E]_`dr");
                int i9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[i9] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((((s5 & s5) + (s5 | s5)) + s5) + i9));
                    int i10 = 1;
                    while (i10 != 0) {
                        int i11 = i9 ^ i10;
                        i10 = (i9 & i10) << 1;
                        i9 = i11;
                    }
                }
                return new String(iArr3, 0, i9);
            case 8:
                int iUU8 = Bf.UU();
                short s6 = (short) (((~(-11856)) & iUU8) | ((~iUU8) & (-11856)));
                int iUU9 = Bf.UU();
                return C0290cX.uU("\u0012(6\u000e%$2&*\"", s6, (short) (((~(-29088)) & iUU9) | ((~iUU9) & (-29088))));
            default:
                int iUU10 = GZ.UU();
                return C0300eb.QU("[lmmc`", (short) ((iUU10 | 6377) & ((~iUU10) | (~6377))));
        }
    }

    private int getOrgType(String str) {
        if (str == null) {
            return 2;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        int iUU = GZ.UU();
        short s = (short) ((iUU | 647) & ((~iUU) | (~647)));
        int[] iArr = new int["9yJ,".length()];
        Xr xr = new Xr("9yJ,");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            short s3 = s;
            int i2 = s;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            int i4 = s3 + i;
            iArr[i] = abstractC0283bUUU.kj(((s2 | i4) & ((~s2) | (~i4))) + iBj);
            i++;
        }
        if (new String(iArr, 0, i).equals(lowerCase)) {
            return 1;
        }
        return LX.pU("?:Y\"[", (short) (KK.UU() ^ (-13922)), (short) (KK.UU() ^ (-19044))).equals(lowerCase) ? 2 : 0;
    }

    private String getOrgType(int i) {
        if (i == 0) {
            int iUU = Xe.UU();
            short s = (short) ((iUU | (-2056)) & ((~iUU) | (~(-2056))));
            int iUU2 = Xe.UU();
            return TL.JU("\u000f/\\\u0005\u001f2", s, (short) ((iUU2 | (-11129)) & ((~iUU2) | (~(-11129)))));
        }
        if (i != 1) {
            int iUU3 = C0478xe.UU();
            short s2 = (short) ((iUU3 | (-27038)) & ((~iUU3) | (~(-27038))));
            int[] iArr = new int["w}rp~".length()];
            Xr xr = new Xr("w}rp~");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = s2;
                int i3 = i2;
                while (i3 != 0) {
                    int i4 = s3 ^ i3;
                    i3 = (s3 & i3) << 1;
                    s3 = i4 == true ? 1 : 0;
                }
                iArr[i2] = abstractC0283bUUU.kj(iBj - s3);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
        short sUU = (short) (C0333iU.UU() ^ 14594);
        int iUU4 = C0333iU.UU();
        short s4 = (short) (((~25684) & iUU4) | ((~iUU4) & 25684));
        int[] iArr2 = new int["#\u001c \u001a".length()];
        Xr xr2 = new Xr("#\u001c \u001a");
        int i5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s5 = sUU;
            int i6 = i5;
            while (i6 != 0) {
                int i7 = s5 ^ i6;
                i6 = (s5 & i6) << 1;
                s5 = i7 == true ? 1 : 0;
            }
            int i8 = iBj2 - s5;
            iArr2[i5] = abstractC0283bUUU2.kj((i8 & s4) + (i8 | s4));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = i5 ^ i9;
                i9 = (i5 & i9) << 1;
                i5 = i10;
            }
        }
        return new String(iArr2, 0, i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v51, types: [int] */
    private InputStream getPathFromUri(String str) throws IOException {
        short sUU = (short) (Xe.UU() ^ (-25948));
        int[] iArr = new int["\rYz\u0013L".length()];
        Xr xr = new Xr("\rYz\u0013L");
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
            i++;
        }
        if (str.startsWith(new String(iArr, 0, i))) {
            String strSubstring = str.substring(0, str.indexOf(44));
            String strSubstring2 = strSubstring.substring(strSubstring.indexOf(58) + 1);
            int iIndexOf = strSubstring2.indexOf(59);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = iIndexOf ^ i4;
                i4 = (iIndexOf & i4) << 1;
                iIndexOf = i5;
            }
            String strSubstring3 = strSubstring2.substring(iIndexOf);
            int iUU = KK.UU();
            if (ServiceConnectionC0361kT.gU("\b\u0006\u0017\bWT", (short) ((iUU | (-29713)) & ((~iUU) | (~(-29713))))).equalsIgnoreCase(strSubstring3)) {
                int iIndexOf2 = str.indexOf(44);
                byte[] bytes = str.substring((iIndexOf2 & 1) + (iIndexOf2 | 1)).getBytes();
                return new Base64InputStream(new ByteArrayInputStream(bytes, 0, bytes.length), 0);
            }
            int iUU2 = Xe.UU();
            String str2 = C0317gZ.KU("$OTJA{IIMw;;8C77p9</41xi\u001d0,e+380%_!\u001f0!Z\u001f'\u001b&\u001a\u001e\"\u001aQ\u001a#N", (short) ((iUU2 | (-26362)) & ((~iUU2) | (~(-26362))))) + strSubstring3;
            short sUU2 = (short) (Bf.UU() ^ (-29627));
            int[] iArr2 = new int["\u000b68=%&:8\u0011256?>=?".length()];
            Xr xr2 = new Xr("\u000b68=%&:8\u0011256?>=?");
            int i6 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i7 = (sUU2 | i6) & ((~sUU2) | (~i6));
                while (iBj2 != 0) {
                    int i8 = i7 ^ iBj2;
                    iBj2 = (i7 & iBj2) << 1;
                    i7 = i8;
                }
                iArr2[i6] = abstractC0283bUUU2.kj(i7);
                i6++;
            }
            LOG.d(new String(iArr2, 0, i6), str2);
        }
        int iUU3 = C0478xe.UU();
        short s3 = (short) ((iUU3 | (-587)) & ((~iUU3) | (~(-587))));
        int iUU4 = C0478xe.UU();
        if (str.startsWith(C0290cX.uU("p{y~nv{@", s3, (short) ((iUU4 | (-24465)) & ((~iUU4) | (~(-24465))))))) {
            return this.mApp.getActivity().getContentResolver().openInputStream(Uri.parse(str));
        }
        String strKU = C0470xS.kU("\u000b\u000f\u0013\rbXYZ\u000e\u001c\u0013\" \u001b\u0017\u0013\u0016)*\u001d-h", (short) (C0478xe.UU() ^ (-6195)));
        if (str.startsWith(strKU)) {
            return this.mApp.getActivity().getAssets().open(str.replace(strKU, ""));
        }
        int iUU5 = Bf.UU();
        short s4 = (short) (((~(-14552)) & iUU5) | ((~iUU5) & (-14552)));
        int iUU6 = Bf.UU();
        if (!str.startsWith(C0388nq.GU("\u001f*)$l", s4, (short) (((~(-22158)) & iUU6) | ((~iUU6) & (-22158)))))) {
            int iUU7 = Xe.UU();
            if (!str.startsWith(C0470xS.bU("gturv>", (short) ((iUU7 | (-19603)) & ((~iUU7) | (~(-19603))))))) {
                int iUU8 = qd.UU();
                short s5 = (short) ((iUU8 | (-27000)) & ((~iUU8) | (~(-27000))));
                int iUU9 = qd.UU();
                short s6 = (short) (((~(-24478)) & iUU9) | ((~iUU9) & (-24478)));
                int[] iArr3 = new int["Tgu{u".length()];
                Xr xr3 = new Xr("Tgu{u");
                short s7 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s8 = C0495yd.UU[s7 % C0495yd.UU.length];
                    short s9 = s5;
                    int i9 = s5;
                    while (i9 != 0) {
                        int i10 = s9 ^ i9;
                        i9 = (s9 & i9) << 1;
                        s9 = i10 == true ? 1 : 0;
                    }
                    int i11 = s7 * s6;
                    while (i11 != 0) {
                        int i12 = s9 ^ i11;
                        i11 = (s9 & i11) << 1;
                        s9 = i12 == true ? 1 : 0;
                    }
                    int i13 = ((~s9) & s8) | ((~s8) & s9);
                    while (iBj3 != 0) {
                        int i14 = i13 ^ iBj3;
                        iBj3 = (i13 & iBj3) << 1;
                        i13 = i14;
                    }
                    iArr3[s7] = abstractC0283bUUU3.kj(i13);
                    s7 = (s7 & 1) + (s7 | 1);
                }
                if (!str.startsWith(new String(iArr3, 0, s7))) {
                    return new FileInputStream(str);
                }
            }
        }
        return new URL(str).openStream();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v166, types: [int] */
    /* JADX WARN: Type inference failed for: r0v179, types: [int] */
    /* JADX WARN: Type inference failed for: r0v209, types: [int] */
    private int getPhoneType(String str) {
        if (str == null) {
            return 7;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        if (uq.vU("#+&\u001f", (short) (ZK.UU() ^ 3779)).equals(lowerCase)) {
            return 1;
        }
        if (LK.qU(")p^ljj", (short) (KK.UU() ^ (-29388)), (short) (KK.UU() ^ (-9242))).equals(lowerCase)) {
            return 2;
        }
        short sUU = (short) (ZK.UU() ^ 6308);
        int iUU = ZK.UU();
        if (C0368kv.BU(",%)#", sUU, (short) (((~469) & iUU) | ((~iUU) & 469))).equals(lowerCase)) {
            return 3;
        }
        int iUU2 = C0333iU.UU();
        if (QS.PU("ofh`\u0014YSi", (short) ((iUU2 | 30277) & ((~iUU2) | (~30277)))).equals(lowerCase)) {
            return 4;
        }
        int iUU3 = C0478xe.UU();
        short s = (short) ((iUU3 | (-5690)) & ((~iUU3) | (~(-5690))));
        int[] iArr = new int["*^P\"\u001fC\\t".length()];
        Xr xr = new Xr("*^P\"\u001fC\\t");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = s + s + i;
            int i3 = ((~i2) & s2) | ((~s2) & i2);
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(i3);
            i = (i & 1) + (i | 1);
        }
        if (new String(iArr, 0, i).equals(lowerCase)) {
            return 5;
        }
        short sUU2 = (short) (C0333iU.UU() ^ 28221);
        int iUU4 = C0333iU.UU();
        if (LX.pU("l\u001cp", sUU2, (short) (((~16536) & iUU4) | ((~iUU4) & 16536))).equals(lowerCase)) {
            return 4;
        }
        if (C0470xS.UU("\u0011\u0003\n\t\u0017", (short) (ZK.UU() ^ 19444)).equals(lowerCase)) {
            return 6;
        }
        int iUU5 = KK.UU();
        short s3 = (short) ((iUU5 | (-26871)) & ((~iUU5) | (~(-26871))));
        int iUU6 = KK.UU();
        if (ServiceConnectionC0361kT.XU("\u000b\u0011\u0006\u0004\u0012", s3, (short) ((iUU6 | (-26413)) & ((~iUU6) | (~(-26413))))).equals(lowerCase)) {
            return 7;
        }
        int iUU7 = ZK.UU();
        short s4 = (short) (((~6474) & iUU7) | ((~iUU7) & 6474));
        short sUU3 = (short) (ZK.UU() ^ 1405);
        int[] iArr2 = new int["\u0019qV".length()];
        Xr xr2 = new Xr("\u0019qV");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i5 = (s5 * sUU3) ^ s4;
            iArr2[s5] = abstractC0283bUUU2.kj((i5 & iBj2) + (i5 | iBj2));
            s5 = (s5 & 1) + (s5 | 1);
        }
        if (new String(iArr2, 0, s5).equals(lowerCase)) {
            return 9;
        }
        if (C0520zr.VU("u2^\u0001\u0011qpFI\u0019#\n", (short) (C0478xe.UU() ^ (-739))).equals(lowerCase)) {
            return 10;
        }
        int iUU8 = C0478xe.UU();
        if (ServiceConnectionC0361kT.gU("!*\u001a#", (short) (((~(-18228)) & iUU8) | ((~iUU8) & (-18228)))).equals(lowerCase)) {
            return 11;
        }
        int iUU9 = C0478xe.UU();
        short s6 = (short) (((~(-16145)) & iUU9) | ((~iUU9) & (-16145)));
        int[] iArr3 = new int["\u0004v}\u0002".length()];
        Xr xr3 = new Xr("\u0004v}\u0002");
        int i6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s7 = s6;
            int i7 = s6;
            while (i7 != 0) {
                int i8 = s7 ^ i7;
                i7 = (s7 & i7) << 1;
                s7 = i8 == true ? 1 : 0;
            }
            int i9 = i6;
            while (i9 != 0) {
                int i10 = s7 ^ i9;
                i9 = (s7 & i9) << 1;
                s7 = i10 == true ? 1 : 0;
            }
            while (iBj3 != 0) {
                int i11 = s7 ^ iBj3;
                iBj3 = (s7 & iBj3) << 1;
                s7 = i11 == true ? 1 : 0;
            }
            iArr3[i6] = abstractC0283bUUU3.kj(s7);
            int i12 = 1;
            while (i12 != 0) {
                int i13 = i6 ^ i12;
                i12 = (i6 & i12) << 1;
                i6 = i13;
            }
        }
        if (new String(iArr3, 0, i6).equals(lowerCase)) {
            return 12;
        }
        int iUU10 = Xe.UU();
        if (C0300eb.QU("\u0002\u0006|x\u0001-vp\u0003", (short) (((~(-18605)) & iUU10) | ((~iUU10) & (-18605)))).equals(lowerCase)) {
            return 13;
        }
        int iUU11 = qd.UU();
        short s8 = (short) ((iUU11 | (-4847)) & ((~iUU11) | (~(-4847))));
        int iUU12 = qd.UU();
        short s9 = (short) ((iUU12 | (-29247)) & ((~iUU12) | (~(-29247))));
        int[] iArr4 = new int["\u0002oquz".length()];
        Xr xr4 = new Xr("\u0002oquz");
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
            while (iBj4 != 0) {
                int i17 = s10 ^ iBj4;
                iBj4 = (s10 & iBj4) << 1;
                s10 = i17 == true ? 1 : 0;
            }
            iArr4[i14] = abstractC0283bUUU4.kj(s10 - s9);
            int i18 = 1;
            while (i18 != 0) {
                int i19 = i14 ^ i18;
                i18 = (i14 & i18) << 1;
                i14 = i19;
            }
        }
        if (new String(iArr4, 0, i14).equals(lowerCase)) {
            return 14;
        }
        int iUU13 = qd.UU();
        short s11 = (short) ((iUU13 | (-24287)) & ((~iUU13) | (~(-24287))));
        int[] iArr5 = new int["\by\u0002{\u0010".length()];
        Xr xr5 = new Xr("\by\u0002{\u0010");
        int i20 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[i20] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((((s11 & s11) + (s11 | s11)) + s11) + i20));
            int i21 = 1;
            while (i21 != 0) {
                int i22 = i20 ^ i21;
                i21 = (i20 & i21) << 1;
                i20 = i22;
            }
        }
        if (new String(iArr5, 0, i20).equals(lowerCase)) {
            return 15;
        }
        int iUU14 = GZ.UU();
        short s12 = (short) (((~6027) & iUU14) | ((~iUU14) & 6027));
        int iUU15 = GZ.UU();
        short s13 = (short) (((~13750) & iUU15) | ((~iUU15) & 13750));
        int[] iArr6 = new int["<35-`-. &( ".length()];
        Xr xr6 = new Xr("<35-`-. &( ");
        short s14 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj5 = (s12 & s14) + (s12 | s14) + abstractC0283bUUU6.bj(iHm6);
            int i23 = s13;
            while (i23 != 0) {
                int i24 = iBj5 ^ i23;
                i23 = (iBj5 & i23) << 1;
                iBj5 = i24;
            }
            iArr6[s14] = abstractC0283bUUU6.kj(iBj5);
            s14 = (s14 & 1) + (s14 | 1);
        }
        if (new String(iArr6, 0, s14).equals(lowerCase)) {
            return 17;
        }
        short sUU4 = (short) (Bf.UU() ^ (-26104));
        int[] iArr7 = new int["\u000b\u0004\b\u00027\tz\u0002\u0001\u000f".length()];
        Xr xr7 = new Xr("\u000b\u0004\b\u00027\tz\u0002\u0001\u000f");
        int i25 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int i26 = sUU4 + sUU4;
            iArr7[i25] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - ((i26 & i25) + (i26 | i25)));
            int i27 = 1;
            while (i27 != 0) {
                int i28 = i25 ^ i27;
                i27 = (i25 & i27) << 1;
                i25 = i28;
            }
        }
        if (new String(iArr7, 0, i25).equals(lowerCase)) {
            return 18;
        }
        int iUU16 = C0333iU.UU();
        short s15 = (short) ((iUU16 | 16973) & ((~iUU16) | (~16973)));
        int iUU17 = C0333iU.UU();
        short s16 = (short) ((iUU17 | 24139) & ((~iUU17) | (~24139)));
        int[] iArr8 = new int["E\u0006{\\&~6\u0017G".length()];
        Xr xr8 = new Xr("E\u0006{\\&~6\u0017G");
        short s17 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj6 = abstractC0283bUUU8.bj(iHm8);
            int i29 = C0495yd.UU[s17 % C0495yd.UU.length] ^ ((s15 + s15) + (s17 * s16));
            iArr8[s17] = abstractC0283bUUU8.kj((i29 & iBj6) + (i29 | iBj6));
            s17 = (s17 & 1) + (s17 | 1);
        }
        if (new String(iArr8, 0, s17).equals(lowerCase)) {
            return 19;
        }
        int iUU18 = qd.UU();
        short s18 = (short) (((~(-9864)) & iUU18) | ((~iUU18) & (-9864)));
        int[] iArr9 = new int["\u007f~\b".length()];
        Xr xr9 = new Xr("\u007f~\b");
        int i30 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            iArr9[i30] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - (((~i30) & s18) | ((~s18) & i30)));
            i30 = (i30 & 1) + (i30 | 1);
        }
        if (new String(iArr9, 0, i30).equals(lowerCase)) {
            return 20;
        }
        int iUU19 = C0478xe.UU();
        short s19 = (short) ((iUU19 | (-1752)) & ((~iUU19) | (~(-1752))));
        int iUU20 = C0478xe.UU();
        if (LK.qU("\u0013\rs/\u0001{Z\u001e", s19, (short) ((iUU20 | (-32610)) & ((~iUU20) | (~(-32610))))).equals(lowerCase)) {
            return 8;
        }
        int iUU21 = qd.UU();
        short s20 = (short) ((iUU21 | (-20970)) & ((~iUU21) | (~(-20970))));
        int iUU22 = qd.UU();
        return C0368kv.BU("128_56'", s20, (short) (((~(-2967)) & iUU22) | ((~iUU22) & (-2967)))).equals(lowerCase) ? 16 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v142, types: [int] */
    /* JADX WARN: Type inference failed for: r0v35, types: [int] */
    /* JADX WARN: Type inference failed for: r0v46, types: [int] */
    private String getPhoneType(int i) {
        switch (i) {
            case 0:
                short sUU = (short) (C0478xe.UU() ^ (-1833));
                int[] iArr = new int["J\u00031SH$".length()];
                Xr xr = new Xr("J\u00031SH$");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s = C0495yd.UU[i2 % C0495yd.UU.length];
                    int i3 = (sUU & sUU) + (sUU | sUU) + i2;
                    iArr[i2] = abstractC0283bUUU.kj((((~i3) & s) | ((~s) & i3)) + iBj);
                    int i4 = 1;
                    while (i4 != 0) {
                        int i5 = i2 ^ i4;
                        i4 = (i2 & i4) << 1;
                        i2 = i5;
                    }
                }
                return new String(iArr, 0, i2);
            case 1:
                int iUU = C0333iU.UU();
                short s2 = (short) ((iUU | 22795) & ((~iUU) | (~22795)));
                int[] iArr2 = new int["\u0015\u001b\u0018\u000f".length()];
                Xr xr2 = new Xr("\u0015\u001b\u0018\u000f");
                int i6 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i7 = (s2 & s2) + (s2 | s2);
                    int i8 = s2;
                    while (i8 != 0) {
                        int i9 = i7 ^ i8;
                        i8 = (i7 & i8) << 1;
                        i7 = i9;
                    }
                    int i10 = i6;
                    while (i10 != 0) {
                        int i11 = i7 ^ i10;
                        i10 = (i7 & i10) << 1;
                        i7 = i11;
                    }
                    iArr2[i6] = abstractC0283bUUU2.kj((i7 & iBj2) + (i7 | iBj2));
                    i6++;
                }
                return new String(iArr2, 0, i6);
            case 2:
                short sUU2 = (short) (Bf.UU() ^ (-27225));
                int iUU2 = Bf.UU();
                return C0368kv.BU("(+\u001f'+%", sUU2, (short) (((~(-10789)) & iUU2) | ((~iUU2) & (-10789))));
            case 3:
                int iUU3 = GZ.UU();
                short s3 = (short) (((~2821) & iUU3) | ((~iUU3) & 2821));
                short sUU3 = (short) (GZ.UU() ^ 31000);
                int[] iArr3 = new int["\nr*\u001a".length()];
                Xr xr3 = new Xr("\nr*\u001a");
                short s4 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    int i12 = s4 * sUU3;
                    iArr3[s4] = abstractC0283bUUU3.kj(iBj3 - (((~s3) & i12) | ((~i12) & s3)));
                    s4 = (s4 & 1) + (s4 | 1);
                }
                return new String(iArr3, 0, s4);
            case 4:
                int iUU4 = KK.UU();
                return uq.vU("qhjb\u001ec]s", (short) ((iUU4 | (-8037)) & ((~iUU4) | (~(-8037)))));
            case 5:
                return XW.jU("y#\u0004M}}K\r", (short) (ZK.UU() ^ 25522), (short) (ZK.UU() ^ 2529));
            case 6:
                int iUU5 = Bf.UU();
                return C0470xS.bU("\u0016\b\u000f\u000e\u001c", (short) (((~(-20952)) & iUU5) | ((~iUU5) & (-20952))));
            case 7:
            case 12:
            default:
                int iUU6 = Xe.UU();
                short s5 = (short) (((~(-10283)) & iUU6) | ((~iUU6) & (-10283)));
                int[] iArr4 = new int["^bUQ]".length()];
                Xr xr4 = new Xr("^bUQ]");
                int i13 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i14 = s5 + s5;
                    int i15 = s5;
                    while (i15 != 0) {
                        int i16 = i14 ^ i15;
                        i15 = (i14 & i15) << 1;
                        i14 = i16;
                    }
                    int i17 = i13;
                    while (i17 != 0) {
                        int i18 = i14 ^ i17;
                        i17 = (i14 & i17) << 1;
                        i14 = i18;
                    }
                    iArr4[i13] = abstractC0283bUUU4.kj(i14 + iBj4);
                    i13 = (i13 & 1) + (i13 | 1);
                }
                return new String(iArr4, 0, i13);
            case 8:
                return C0388nq.GU("royxmkls", (short) (Xe.UU() ^ (-8603)), (short) (Xe.UU() ^ (-16712)));
            case 9:
                short sUU4 = (short) (Bf.UU() ^ (-2865));
                int[] iArr5 = new int["yx\u000b".length()];
                Xr xr5 = new Xr("yx\u000b");
                int i19 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj5 = abstractC0283bUUU5.bj(iHm5);
                    short s6 = sUU4;
                    int i20 = sUU4;
                    while (i20 != 0) {
                        int i21 = s6 ^ i20;
                        i20 = (s6 & i20) << 1;
                        s6 = i21 == true ? 1 : 0;
                    }
                    int i22 = (s6 & sUU4) + (s6 | sUU4);
                    int i23 = i19;
                    while (i23 != 0) {
                        int i24 = i22 ^ i23;
                        i23 = (i22 & i23) << 1;
                        i22 = i24;
                    }
                    iArr5[i19] = abstractC0283bUUU5.kj(iBj5 - i22);
                    int i25 = 1;
                    while (i25 != 0) {
                        int i26 = i19 ^ i25;
                        i25 = (i19 & i25) << 1;
                        i19 = i26;
                    }
                }
                return new String(iArr5, 0, i19);
            case 10:
                short sUU5 = (short) (C0333iU.UU() ^ 20683);
                int iUU7 = C0333iU.UU();
                return C0290cX.uU("\u001e)&(\u0018$.S \u0013\u001a\u001e", sUU5, (short) (((~20750) & iUU7) | ((~iUU7) & 20750)));
            case 11:
                int iUU8 = GZ.UU();
                return C0300eb.QU("T_MX", (short) (((~25546) & iUU8) | ((~iUU8) & 25546)));
            case 13:
                int iUU9 = C0333iU.UU();
                return C0317gZ.KU("\"&\u0019\u0015!M\u0013\r#", (short) ((iUU9 | 9896) & ((~iUU9) | (~9896))));
            case 14:
                int iUU10 = ZK.UU();
                short s7 = (short) (((~25056) & iUU10) | ((~iUU10) & 25056));
                int[] iArr6 = new int["\u0012\u007f\u0002\u0006\u000b".length()];
                Xr xr6 = new Xr("\u0012\u007f\u0002\u0006\u000b");
                int i27 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj6 = abstractC0283bUUU6.bj(iHm6);
                    short s8 = s7;
                    int i28 = i27;
                    while (i28 != 0) {
                        int i29 = s8 ^ i28;
                        i28 = (s8 & i28) << 1;
                        s8 = i29 == true ? 1 : 0;
                    }
                    while (iBj6 != 0) {
                        int i30 = s8 ^ iBj6;
                        iBj6 = (s8 & iBj6) << 1;
                        s8 = i30 == true ? 1 : 0;
                    }
                    iArr6[i27] = abstractC0283bUUU6.kj(s8);
                    int i31 = 1;
                    while (i31 != 0) {
                        int i32 = i27 ^ i31;
                        i31 = (i27 & i31) << 1;
                        i27 = i32;
                    }
                }
                return new String(iArr6, 0, i27);
            case 15:
                int iUU11 = C0478xe.UU();
                short s9 = (short) ((iUU11 | (-5161)) & ((~iUU11) | (~(-5161))));
                int[] iArr7 = new int["\u001fJ\u0002\u0015\u000e".length()];
                Xr xr7 = new Xr("\u001fJ\u0002\u0015\u000e");
                short s10 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    iArr7[s10] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - (C0495yd.UU[s10 % C0495yd.UU.length] ^ (s9 + s10)));
                    int i33 = 1;
                    while (i33 != 0) {
                        int i34 = s10 ^ i33;
                        i33 = (s10 & i33) << 1;
                        s10 = i34 == true ? 1 : 0;
                    }
                }
                return new String(iArr7, 0, s10);
            case 16:
                int iUU12 = GZ.UU();
                short s11 = (short) ((iUU12 | 16206) & ((~iUU12) | (~16206)));
                int iUU13 = GZ.UU();
                return TL.JU("\u0004\u0005H\f^l*", s11, (short) (((~8700) & iUU13) | ((~iUU13) & 8700)));
            case 17:
                short sUU6 = (short) (GZ.UU() ^ 6185);
                int iUU14 = GZ.UU();
                short s12 = (short) (((~28285) & iUU14) | ((~iUU14) & 28285));
                int[] iArr8 = new int["@9=7l;>2:>8".length()];
                Xr xr8 = new Xr("@9=7l;>2:>8");
                int i35 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int iBj7 = abstractC0283bUUU8.bj(iHm8);
                    short s13 = sUU6;
                    int i36 = i35;
                    while (i36 != 0) {
                        int i37 = s13 ^ i36;
                        i36 = (s13 & i36) << 1;
                        s13 = i37 == true ? 1 : 0;
                    }
                    iArr8[i35] = abstractC0283bUUU8.kj((iBj7 - s13) + s12);
                    int i38 = 1;
                    while (i38 != 0) {
                        int i39 = i35 ^ i38;
                        i38 = (i35 & i38) << 1;
                        i35 = i39;
                    }
                }
                return new String(iArr8, 0, i35);
            case 18:
                int iUU15 = qd.UU();
                short s14 = (short) (((~(-10803)) & iUU15) | ((~iUU15) & (-10803)));
                int[] iArr9 = new int["<593h:,32@".length()];
                Xr xr9 = new Xr("<593h:,32@");
                short s15 = 0;
                while (xr9.zm()) {
                    int iHm9 = xr9.hm();
                    AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                    iArr9[s15] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - ((s14 & s15) + (s14 | s15)));
                    s15 = (s15 & 1) + (s15 | 1);
                }
                return new String(iArr9, 0, s15);
            case 19:
                int iUU16 = ZK.UU();
                short s16 = (short) (((~20618) & iUU16) | ((~iUU16) & 20618));
                int iUU17 = ZK.UU();
                short s17 = (short) (((~8692) & iUU17) | ((~iUU17) & 8692));
                int[] iArr10 = new int["zRFFm3|\u001d|".length()];
                Xr xr10 = new Xr("zRFFm3|\u001d|");
                short s18 = 0;
                while (xr10.zm()) {
                    int iHm10 = xr10.hm();
                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                    int iBj8 = abstractC0283bUUU10.bj(iHm10);
                    short s19 = C0495yd.UU[s18 % C0495yd.UU.length];
                    int i40 = (s18 * s17) + s16;
                    iArr10[s18] = abstractC0283bUUU10.kj(iBj8 - (((~i40) & s19) | ((~s19) & i40)));
                    s18 = (s18 & 1) + (s18 | 1);
                }
                return new String(iArr10, 0, s18);
            case 20:
                int iUU18 = ZK.UU();
                short s20 = (short) (((~16791) & iUU18) | ((~iUU18) & 16791));
                int[] iArr11 = new int["Q)=".length()];
                Xr xr11 = new Xr("Q)=");
                int i41 = 0;
                while (xr11.zm()) {
                    int iHm11 = xr11.hm();
                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                    int iBj9 = abstractC0283bUUU11.bj(iHm11);
                    short s21 = C0495yd.UU[i41 % C0495yd.UU.length];
                    int i42 = (s20 & s20) + (s20 | s20);
                    int i43 = i41;
                    while (i43 != 0) {
                        int i44 = i42 ^ i43;
                        i43 = (i42 & i43) << 1;
                        i42 = i44;
                    }
                    int i45 = s21 ^ i42;
                    iArr11[i41] = abstractC0283bUUU11.kj((i45 & iBj9) + (i45 | iBj9));
                    i41++;
                }
                return new String(iArr11, 0, i41);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    private byte[] getPhotoBytes(String str) throws IOException {
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-9425)) & ((~iUU) | (~(-9425))));
        int iUU2 = Bf.UU();
        short s2 = (short) ((iUU2 | (-11974)) & ((~iUU2) | (~(-11974))));
        int[] iArr = new int["'\u0010Uv\u001088k^yI:\n}d'".length()];
        Xr xr = new Xr("'\u0010Uv\u001088k^yI:\n}d'");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = s3 * s2;
            int i2 = s;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
            iArr[s3] = abstractC0283bUUU.kj(iBj - ((s4 | i) & ((~s4) | (~i))));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str2 = new String(iArr, 0, s3);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[8192];
            InputStream pathFromUri = getPathFromUri(str);
            long j = 0;
            while (true) {
                int i4 = pathFromUri.read(bArr, 0, 8192);
                if (i4 == -1 || j > 1048576) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i4);
                long j2 = i4;
                while (j2 != 0) {
                    long j3 = j ^ j2;
                    j2 = (j & j2) << 1;
                    j = j3;
                }
            }
            pathFromUri.close();
            byteArrayOutputStream.flush();
        } catch (FileNotFoundException e) {
            LOG.e(str2, e.getMessage(), e);
        } catch (IOException e2) {
            LOG.e(str2, e2.getMessage(), e2);
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v154, types: [int] */
    private JSONObject imQuery(Cursor cursor) throws JSONException {
        String str;
        int iUU = Xe.UU();
        String strUU = C0470xS.UU("\u001eKKR@CUU$GHKZ[X\\", (short) ((iUU | (-24692)) & ((~iUU) | (~(-24692)))));
        JSONObject jSONObject = new JSONObject();
        int iUU2 = KK.UU();
        short s = (short) (((~(-14225)) & iUU2) | ((~iUU2) & (-14225)));
        int iUU3 = KK.UU();
        short s2 = (short) ((iUU3 | (-16254)) & ((~iUU3) | (~(-16254))));
        int[] iArr = new int["\u0015\u0011".length()];
        Xr xr = new Xr("\u0015\u0011");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - (s + i);
            iArr[i] = abstractC0283bUUU.kj((iBj & s2) + (iBj | s2));
            i++;
        }
        String str2 = new String(iArr, 0, i);
        int iUU4 = Bf.UU();
        short s3 = (short) (((~(-2339)) & iUU4) | ((~iUU4) & (-2339)));
        short sUU = (short) (Bf.UU() ^ (-7129));
        int[] iArr2 = new int["tI}".length()];
        Xr xr2 = new Xr("tI}");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i2 = s4 * sUU;
            int i3 = ((~s3) & i2) | ((~i2) & s3);
            while (iBj2 != 0) {
                int i4 = i3 ^ iBj2;
                iBj2 = (i3 & iBj2) << 1;
                i3 = i4;
            }
            iArr2[s4] = abstractC0283bUUU2.kj(i3);
            s4 = (s4 & 1) + (s4 | 1);
        }
        try {
            jSONObject.put(str2, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr2, 0, s4))));
            int iUU5 = GZ.UU();
            jSONObject.put(C0520zr.VU("6\t\u000e3", (short) ((iUU5 | 17635) & ((~iUU5) | (~17635)))), false);
            int iUU6 = ZK.UU();
            String strGU = ServiceConnectionC0361kT.gU("`JT\\K", (short) (((~10075) & iUU6) | ((~iUU6) & 10075)));
            int iUU7 = C0478xe.UU();
            jSONObject.put(strGU, cursor.getString(cursor.getColumnIndexOrThrow(C0317gZ.KU("nj|h7", (short) ((iUU7 | (-30978)) & ((~iUU7) | (~(-30978))))))));
            int iUU8 = Bf.UU();
            short s5 = (short) ((iUU8 | (-15910)) & ((~iUU8) | (~(-15910))));
            int[] iArr3 = new int["\u0019\u0017'\u0015m".length()];
            Xr xr3 = new Xr("\u0019\u0017'\u0015m");
            int i5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i6 = (s5 | i5) & ((~s5) | (~i5));
                iArr3[i5] = abstractC0283bUUU3.kj((i6 & iBj3) + (i6 | iBj3));
                i5++;
            }
            String string = cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr3, 0, i5)));
            boolean zIsInteger = isInteger(string);
            short sUU2 = (short) (Bf.UU() ^ (-23212));
            short sUU3 = (short) (Bf.UU() ^ (-7983));
            int[] iArr4 = new int["koeY".length()];
            Xr xr4 = new Xr("koeY");
            int i7 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                short s6 = sUU2;
                int i8 = i7;
                while (i8 != 0) {
                    int i9 = s6 ^ i8;
                    i8 = (s6 & i8) << 1;
                    s6 = i9 == true ? 1 : 0;
                }
                iArr4[i7] = abstractC0283bUUU4.kj(((s6 & iBj4) + (s6 | iBj4)) - sUU3);
                i7 = (i7 & 1) + (i7 | 1);
            }
            String str3 = new String(iArr4, 0, i7);
            if (!zIsInteger || Integer.parseInt(string) == -1) {
                jSONObject.put(str3, cursor.getString(cursor.getColumnIndexOrThrow(C0470xS.UU("\\Zn\\2", (short) (KK.UU() ^ (-6912))))));
            } else {
                switch (Integer.parseInt(string)) {
                    case 0:
                        int iUU9 = Xe.UU();
                        short s7 = (short) (((~(-7891)) & iUU9) | ((~iUU9) & (-7891)));
                        int iUU10 = Xe.UU();
                        short s8 = (short) ((iUU10 | (-32453)) & ((~iUU10) | (~(-32453))));
                        int[] iArr5 = new int["$%v".length()];
                        Xr xr5 = new Xr("$%v");
                        int i10 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            iArr5[i10] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (C0495yd.UU[i10 % C0495yd.UU.length] ^ ((i10 * s8) + s7)));
                            i10++;
                        }
                        str = new String(iArr5, 0, i10);
                        break;
                    case 1:
                        str = Lq.xU("\nf%", (short) (GZ.UU() ^ 16704));
                        break;
                    case 2:
                        int iUU11 = ZK.UU();
                        str = QS.PU("JQW]\\", (short) ((iUU11 | 16379) & ((~iUU11) | (~16379))));
                        break;
                    case 3:
                        int iUU12 = ZK.UU();
                        short s9 = (short) ((iUU12 | 12977) & ((~iUU12) | (~12977)));
                        int iUU13 = ZK.UU();
                        str = C0368kv.BU("\u0012+:2(", s9, (short) (((~32534) & iUU13) | ((~iUU13) & 32534)));
                        break;
                    case 4:
                        short sUU4 = (short) (GZ.UU() ^ 10711);
                        short sUU5 = (short) (GZ.UU() ^ 21487);
                        int[] iArr6 = new int["v\u007f".length()];
                        Xr xr6 = new Xr("v\u007f");
                        short s10 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj5 = abstractC0283bUUU6.bj(iHm6);
                            int i11 = s10 * sUU5;
                            iArr6[s10] = abstractC0283bUUU6.kj(iBj5 - ((i11 | sUU4) & ((~i11) | (~sUU4))));
                            int i12 = 1;
                            while (i12 != 0) {
                                int i13 = s10 ^ i12;
                                i12 = (s10 & i12) << 1;
                                s10 = i13 == true ? 1 : 0;
                            }
                        }
                        str = new String(iArr6, 0, s10);
                        break;
                    case 5:
                        short sUU6 = (short) (C0478xe.UU() ^ (-171));
                        int[] iArr7 = new int["\r63,60g\u001d/;7".length()];
                        Xr xr7 = new Xr("\r63,60g\u001d/;7");
                        short s11 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            iArr7[s11] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - ((sUU6 | s11) & ((~sUU6) | (~s11))));
                            int i14 = 1;
                            while (i14 != 0) {
                                int i15 = s11 ^ i14;
                                i14 = (s11 & i14) << 1;
                                s11 = i15 == true ? 1 : 0;
                            }
                        }
                        str = new String(iArr7, 0, s11);
                        break;
                    case 6:
                        int iUU14 = GZ.UU();
                        short s12 = (short) (((~24480) & iUU14) | ((~iUU14) & 24480));
                        int iUU15 = GZ.UU();
                        str = XW.jU("\u001c\u0015\r", s12, (short) ((iUU15 | 24154) & ((~iUU15) | (~24154))));
                        break;
                    case 7:
                        int iUU16 = Bf.UU();
                        str = C0470xS.bU("Ldfgky", (short) ((iUU16 | (-19220)) & ((~iUU16) | (~(-19220)))));
                        break;
                    case 8:
                        int iUU17 = Xe.UU();
                        short s13 = (short) (((~(-10364)) & iUU17) | ((~iUU17) & (-10364)));
                        int iUU18 = Xe.UU();
                        short s14 = (short) (((~(-13592)) & iUU18) | ((~iUU18) & (-13592)));
                        int[] iArr8 = new int["\"8F\u001e54B6:2".length()];
                        Xr xr8 = new Xr("\"8F\u001e54B6:2");
                        int i16 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            int iBj6 = abstractC0283bUUU8.bj(iHm8);
                            short s15 = s13;
                            int i17 = i16;
                            while (i17 != 0) {
                                int i18 = s15 ^ i17;
                                i17 = (s15 & i17) << 1;
                                s15 = i18 == true ? 1 : 0;
                            }
                            while (iBj6 != 0) {
                                int i19 = s15 ^ iBj6;
                                iBj6 = (s15 & iBj6) << 1;
                                s15 = i19 == true ? 1 : 0;
                            }
                            int i20 = s14;
                            while (i20 != 0) {
                                int i21 = s15 ^ i20;
                                i20 = (s15 & i20) << 1;
                                s15 = i21 == true ? 1 : 0;
                            }
                            iArr8[i16] = abstractC0283bUUU8.kj(s15);
                            i16++;
                        }
                        str = new String(iArr8, 0, i16);
                        break;
                    default:
                        int iUU19 = C0333iU.UU();
                        str = C0470xS.kU("\u000f\"!#\u001f\u001e", (short) ((iUU19 | 20607) & ((~iUU19) | (~20607))));
                        break;
                }
                jSONObject.put(str3, str);
            }
        } catch (IllegalArgumentException e) {
            LOG.e(strUU, e.getMessage(), e);
        } catch (JSONException e2) {
            LOG.e(strUU, e2.getMessage(), e2);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v116, types: [int] */
    /* JADX WARN: Type inference failed for: r0v138, types: [int] */
    private void insertAddress(ArrayList<ContentProviderOperation> arrayList, JSONObject jSONObject) throws JSONException {
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
        int iUU = qd.UU();
        short s = (short) (((~(-32113)) & iUU) | ((~iUU) & (-32113)));
        int iUU2 = qd.UU();
        short s2 = (short) (((~(-25695)) & iUU2) | ((~iUU2) & (-25695)));
        int[] iArr = new int[";+B+0==D25G3>:".length()];
        Xr xr = new Xr(";+B+0==D25G3>:");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & s3) + (s | s3))) + s2);
            int i = 1;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
        }
        ContentProviderOperation.Builder builderWithValueBackReference = builderNewInsert.withValueBackReference(new String(iArr, 0, s3), 0);
        int iUU3 = KK.UU();
        short s4 = (short) ((iUU3 | (-24555)) & ((~iUU3) | (~(-24555))));
        int iUU4 = KK.UU();
        ContentProviderOperation.Builder builderWithValue = builderWithValueBackReference.withValue(TL.JU("k\n4V\n1Nk", s4, (short) ((iUU4 | (-7601)) & ((~iUU4) | (~(-7601))))), C0520zr.VU("\u0017;!P\u00012\b\u00078VO;\u001d1:a\u0004\t||Lm\u001ce'Fh@/hI\"9cw1Wo2_\u0013", (short) (GZ.UU() ^ 18448)));
        int iUU5 = ZK.UU();
        short s5 = (short) (((~3891) & iUU5) | ((~iUU5) & 3891));
        int[] iArr2 = new int["\u0007\u000b\u0001t".length()];
        Xr xr2 = new Xr("\u0007\u000b\u0001t");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s6 = s5;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s6 ^ i4;
                i4 = (s6 & i4) << 1;
                s6 = i5 == true ? 1 : 0;
            }
            while (iBj != 0) {
                int i6 = s6 ^ iBj;
                iBj = (s6 & iBj) << 1;
                s6 = i6 == true ? 1 : 0;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(s6);
            i3++;
        }
        String str = new String(iArr2, 0, i3);
        ContentProviderOperation.Builder builderWithValue2 = builderWithValue.withValue(C0317gZ.KU("51C/~", (short) (ZK.UU() ^ 1488)), Integer.valueOf(getAddressType(getJsonString(jSONObject, str))));
        int iUU6 = ZK.UU();
        String jsonString = getJsonString(jSONObject, C0300eb.QU("V^`ZUgfVL", (short) ((iUU6 | 30201) & ((~iUU6) | (~30201)))));
        int iUU7 = Xe.UU();
        short s7 = (short) ((iUU7 | (-5819)) & ((~iUU7) | (~(-5819))));
        int iUU8 = Xe.UU();
        ContentProviderOperation.Builder builderWithValue3 = builderWithValue2.withValue(C0290cX.uU("C?Q=\f", s7, (short) ((iUU8 | (-28707)) & ((~iUU8) | (~(-28707))))), jsonString);
        int iUU9 = KK.UU();
        short s8 = (short) ((iUU9 | (-27324)) & ((~iUU9) | (~(-27324))));
        int[] iArr3 = new int["EGF:;K\u0019=>MAPQ".length()];
        Xr xr3 = new Xr("EGF:;K\u0019=>MAPQ");
        int i7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i8 = s8 + s8;
            int i9 = (i8 & s8) + (i8 | s8);
            int i10 = i7;
            while (i10 != 0) {
                int i11 = i9 ^ i10;
                i10 = (i9 & i10) << 1;
                i9 = i11;
            }
            iArr3[i7] = abstractC0283bUUU3.kj(iBj2 - i9);
            int i12 = 1;
            while (i12 != 0) {
                int i13 = i7 ^ i12;
                i12 = (i7 & i12) << 1;
                i7 = i13;
            }
        }
        String jsonString2 = getJsonString(jSONObject, new String(iArr3, 0, i7));
        short sUU = (short) (C0478xe.UU() ^ (-18882));
        int iUU10 = C0478xe.UU();
        short s9 = (short) (((~(-7649)) & iUU10) | ((~iUU10) & (-7649)));
        int[] iArr4 = new int["fbt`2".length()];
        Xr xr4 = new Xr("fbt`2");
        short s10 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s10] = abstractC0283bUUU4.kj(sUU + s10 + abstractC0283bUUU4.bj(iHm4) + s9);
            s10 = (s10 & 1) + (s10 | 1);
        }
        ContentProviderOperation.Builder builderWithValue4 = builderWithValue3.withValue(new String(iArr4, 0, s10), jsonString2);
        short sUU2 = (short) (ZK.UU() ^ 4144);
        int[] iArr5 = new int["\u000b\u000f\u0004\u0003\u000f\r\u0019\u001f".length()];
        Xr xr5 = new Xr("\u000b\u000f\u0004\u0003\u000f\r\u0019\u001f");
        int i14 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i15 = sUU2 + sUU2;
            int i16 = i14;
            while (i16 != 0) {
                int i17 = i15 ^ i16;
                i16 = (i15 & i16) << 1;
                i15 = i17;
            }
            iArr5[i14] = abstractC0283bUUU5.kj(iBj3 - i15);
            i14 = (i14 & 1) + (i14 | 1);
        }
        String jsonString3 = getJsonString(jSONObject, new String(iArr5, 0, i14));
        int iUU11 = C0333iU.UU();
        short s11 = (short) ((iUU11 | 28325) & ((~iUU11) | (~28325)));
        int iUU12 = C0333iU.UU();
        ContentProviderOperation.Builder builderWithValue5 = builderWithValue4.withValue(XW.jU("j.B.\u000b", s11, (short) (((~4212) & iUU12) | ((~iUU12) & 4212))), jsonString3);
        int iUU13 = Xe.UU();
        short s12 = (short) ((iUU13 | (-17356)) & ((~iUU13) | (~(-17356))));
        int[] iArr6 = new int["uglmnl".length()];
        Xr xr6 = new Xr("uglmnl");
        int i18 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[i18] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - (((~i18) & s12) | ((~s12) & i18)));
            i18 = (i18 & 1) + (i18 | 1);
        }
        String jsonString4 = getJsonString(jSONObject, new String(iArr6, 0, i18));
        int iUU14 = ZK.UU();
        short s13 = (short) ((iUU14 | 10031) & ((~iUU14) | (~10031)));
        int iUU15 = ZK.UU();
        ContentProviderOperation.Builder builderWithValue6 = builderWithValue5.withValue(LK.qU("\u0007Z\u0004\u0006r", s13, (short) (((~18329) & iUU15) | ((~iUU15) & 18329))), jsonString4);
        short sUU3 = (short) (qd.UU() ^ (-24503));
        int iUU16 = qd.UU();
        String jsonString5 = getJsonString(jSONObject, C0368kv.BU("'',.\u001c(\u007f-#%", sUU3, (short) ((iUU16 | (-8446)) & ((~iUU16) | (~(-8446))))));
        int iUU17 = Xe.UU();
        short s14 = (short) ((iUU17 | (-22880)) & ((~iUU17) | (~(-22880))));
        int[] iArr7 = new int["QM_K\"".length()];
        Xr xr7 = new Xr("QM_K\"");
        short s15 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj4 = abstractC0283bUUU7.bj(iHm7);
            short s16 = s14;
            int i19 = s14;
            while (i19 != 0) {
                int i20 = s16 ^ i19;
                i19 = (s16 & i19) << 1;
                s16 = i20 == true ? 1 : 0;
            }
            int i21 = s14;
            while (i21 != 0) {
                int i22 = s16 ^ i21;
                i21 = (s16 & i21) << 1;
                s16 = i22 == true ? 1 : 0;
            }
            int i23 = s16 + s15;
            while (iBj4 != 0) {
                int i24 = i23 ^ iBj4;
                iBj4 = (i23 & iBj4) << 1;
                i23 = i24;
            }
            iArr7[s15] = abstractC0283bUUU7.kj(i23);
            s15 = (s15 & 1) + (s15 | 1);
        }
        ContentProviderOperation.Builder builderWithValue7 = builderWithValue6.withValue(new String(iArr7, 0, s15), jsonString5).withValue(LX.pU("P%GL\u0001$", (short) (ZK.UU() ^ 13471), (short) (ZK.UU() ^ 156)), getJsonString(jSONObject, Lq.xU("\b:p\u0010\u0010ZC", (short) (Bf.UU() ^ (-14725)))));
        int iUU18 = Bf.UU();
        short s17 = (short) (((~(-20586)) & iUU18) | ((~iUU18) & (-20586)));
        int[] iArr8 = new int["*(<*|".length()];
        Xr xr8 = new Xr("*(<*|");
        int i25 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            iArr8[i25] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - ((s17 & i25) + (s17 | i25)));
            i25++;
        }
        arrayList.add(builderWithValue7.withValue(new String(iArr8, 0, i25), getJsonString(jSONObject, str)).build());
    }

    private void insertEmail(ArrayList<ContentProviderOperation> arrayList, JSONObject jSONObject) throws JSONException {
        ContentProviderOperation.Builder builderWithValueBackReference = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(ServiceConnectionC0361kT.XU("qaxafsszhk}itp", (short) (C0478xe.UU() ^ (-11499)), (short) (C0478xe.UU() ^ (-28280))), 0);
        int iUU = qd.UU();
        ContentProviderOperation.Builder builderWithValue = builderWithValueBackReference.withValue(TL.JU("O\u000fHH\rMI\u0014", (short) (((~(-31081)) & iUU) | ((~iUU) & (-31081))), (short) (qd.UU() ^ (-26058))), C0520zr.VU("\u0006,TA\u0014tB(F !D/CdCr{nN\u001b7\u0011VnvL hM<U", (short) (Xe.UU() ^ (-20295))));
        short sUU = (short) (qd.UU() ^ (-23922));
        int[] iArr = new int["\u0007pz\u0003q".length()];
        Xr xr = new Xr("\u0007pz\u0003q");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = sUU + s;
            iArr[s] = abstractC0283bUUU.kj((i & iBj) + (i | iBj));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
        }
        String jsonString = getJsonString(jSONObject, new String(iArr, 0, s));
        int iUU2 = C0478xe.UU();
        short s2 = (short) ((iUU2 | (-7212)) & ((~iUU2) | (~(-7212))));
        int[] iArr2 = new int["*&8$r".length()];
        Xr xr2 = new Xr("*&8$r");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i5 = (s2 & s2) + (s2 | s2);
            int i6 = i4;
            while (i6 != 0) {
                int i7 = i5 ^ i6;
                i6 = (i5 & i6) << 1;
                i5 = i7;
            }
            iArr2[i4] = abstractC0283bUUU2.kj((i5 & iBj2) + (i5 | iBj2));
            int i8 = 1;
            while (i8 != 0) {
                int i9 = i4 ^ i8;
                i8 = (i4 & i8) << 1;
                i4 = i9;
            }
        }
        ContentProviderOperation.Builder builderWithValue2 = builderWithValue.withValue(new String(iArr2, 0, i4), jsonString);
        String strQU = C0300eb.QU("mska", (short) (C0478xe.UU() ^ (-18048)));
        Integer numValueOf = Integer.valueOf(getContactType(getJsonString(jSONObject, strQU)));
        int iUU3 = qd.UU();
        short s3 = (short) ((iUU3 | (-14151)) & ((~iUU3) | (~(-14151))));
        int iUU4 = qd.UU();
        ContentProviderOperation.Builder builderWithValue3 = builderWithValue2.withValue(C0290cX.uU("\u0007\u0003\u0015\u0001P", s3, (short) ((iUU4 | (-32600)) & ((~iUU4) | (~(-32600))))), numValueOf);
        int iUU5 = GZ.UU();
        arrayList.add(builderWithValue3.withValue(C0470xS.kU("=;O=\u0010", (short) (((~22065) & iUU5) | ((~iUU5) & 22065))), getJsonString(jSONObject, strQU)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v62, types: [int] */
    private void insertIm(ArrayList<ContentProviderOperation> arrayList, JSONObject jSONObject) throws JSONException {
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
        int iUU = KK.UU();
        ContentProviderOperation.Builder builderWithValueBackReference = builderNewInsert.withValueBackReference(C0388nq.GU("\u0013\u0001\u0016|\u007f\u000b\t\u000eyz\u000bt}w", (short) (((~(-27949)) & iUU) | ((~iUU) & (-27949))), (short) (KK.UU() ^ (-23593))), 0);
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | 16133) & ((~iUU2) | (~16133)));
        int[] iArr = new int["c`e^ntlb".length()];
        Xr xr = new Xr("c`e^ntlb");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s + s) + i));
            i++;
        }
        String str = new String(iArr, 0, i);
        int iUU3 = ZK.UU();
        short s2 = (short) (((~10050) & iUU3) | ((~iUU3) & 10050));
        short sUU = (short) (ZK.UU() ^ 23310);
        int[] iArr2 = new int["Xs\u0012se?\u0011\u0015A>jk\u0005&\"%B(V>\bs\u0005!)e".length()];
        Xr xr2 = new Xr("Xs\u0012se?\u0011\u0015A>jk\u0005&\"%B(V>\bs\u0005!)e");
        int i2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s3 = C0495yd.UU[i2 % C0495yd.UU.length];
            short s4 = s2;
            int i3 = s2;
            while (i3 != 0) {
                int i4 = s4 ^ i3;
                i3 = (s4 & i3) << 1;
                s4 = i4 == true ? 1 : 0;
            }
            int i5 = s4 + (i2 * sUU);
            iArr2[i2] = abstractC0283bUUU2.kj((((~i5) & s3) | ((~s3) & i5)) + iBj);
            i2++;
        }
        ContentProviderOperation.Builder builderWithValue = builderWithValueBackReference.withValue(str, new String(iArr2, 0, i2));
        int iUU4 = C0478xe.UU();
        String jsonString = getJsonString(jSONObject, uq.vU("9%-7$", (short) ((iUU4 | (-26727)) & ((~iUU4) | (~(-26727))))));
        short sUU2 = (short) (ZK.UU() ^ 8978);
        short sUU3 = (short) (ZK.UU() ^ 31726);
        int[] iArr3 = new int["<\u0011\rC{".length()];
        Xr xr3 = new Xr("<\u0011\rC{");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i6 = s5 * sUU3;
            iArr3[s5] = abstractC0283bUUU3.kj(iBj2 - ((i6 | sUU2) & ((~i6) | (~sUU2))));
            s5 = (s5 & 1) + (s5 | 1);
        }
        ContentProviderOperation.Builder builderWithValue2 = builderWithValue.withValue(new String(iArr3, 0, s5), jsonString);
        int iUU5 = GZ.UU();
        short s6 = (short) (((~15192) & iUU5) | ((~iUU5) & 15192));
        int iUU6 = GZ.UU();
        short s7 = (short) ((iUU6 | 25232) & ((~iUU6) | (~25232)));
        int[] iArr4 = new int["Y_WM".length()];
        Xr xr4 = new Xr("Y_WM");
        int i7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s8 = s6;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s8 ^ i8;
                i8 = (s8 & i8) << 1;
                s8 = i9 == true ? 1 : 0;
            }
            iArr4[i7] = abstractC0283bUUU4.kj((iBj3 - s8) - s7);
            i7++;
        }
        String str2 = new String(iArr4, 0, i7);
        Integer numValueOf = Integer.valueOf(getImType(getJsonString(jSONObject, str2)));
        int iUU7 = KK.UU();
        ContentProviderOperation.Builder builderWithValue3 = builderWithValue2.withValue(QS.PU("($6\"t", (short) (((~(-19687)) & iUU7) | ((~iUU7) & (-19687)))), numValueOf);
        int iUU8 = KK.UU();
        arrayList.add(builderWithValue3.withValue(Lq.xU("\u0017LO\u001aG", (short) ((iUU8 | (-11286)) & ((~iUU8) | (~(-11286))))), getJsonString(jSONObject, str2)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [int] */
    private void insertOrganization(ArrayList<ContentProviderOperation> arrayList, JSONObject jSONObject) throws JSONException {
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-6133)) & ((~iUU) | (~(-6133))));
        int iUU2 = C0478xe.UU();
        ContentProviderOperation.Builder builderWithValueBackReference = builderNewInsert.withValueBackReference(LX.pU("\\.\u0002{^\u0006\u007fBO_/KF\r", s, (short) (((~(-20147)) & iUU2) | ((~iUU2) & (-20147)))), 0);
        int iUU3 = C0333iU.UU();
        String strUU = C0470xS.UU("&#(!17/%", (short) (((~12010) & iUU3) | ((~iUU3) & 12010)));
        int iUU4 = C0333iU.UU();
        short s2 = (short) ((iUU4 | 22984) & ((~iUU4) | (~22984)));
        int iUU5 = C0333iU.UU();
        short s3 = (short) (((~27646) & iUU5) | ((~iUU5) & 27646));
        int[] iArr = new int["-&\u001dg\u001c*!0.)%o&9796:v3?1:|>B83A=O7KAHH".length()];
        Xr xr = new Xr("-&\u001dg\u001c*!0.)%o&9796:v3?1:|>B83A=O7KAHH");
        short s4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s4] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s2 + s4)) + s3);
            int i = 1;
            while (i != 0) {
                int i2 = s4 ^ i;
                i = (s4 & i) << 1;
                s4 = i2 == true ? 1 : 0;
            }
        }
        ContentProviderOperation.Builder builderWithValue = builderWithValueBackReference.withValue(strUU, new String(iArr, 0, s4));
        int iUU6 = Xe.UU();
        short s5 = (short) (((~(-20489)) & iUU6) | ((~iUU6) & (-20489)));
        int iUU7 = Xe.UU();
        short s6 = (short) ((iUU7 | (-25342)) & ((~iUU7) | (~(-25342))));
        int[] iArr2 = new int["R\u001eGZ".length()];
        Xr xr2 = new Xr("R\u001eGZ");
        short s7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i3 = (s7 * s6) ^ s5;
            iArr2[s7] = abstractC0283bUUU2.kj((i3 & iBj) + (i3 | iBj));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s7 ^ i4;
                i4 = (s7 & i4) << 1;
                s7 = i5 == true ? 1 : 0;
            }
        }
        String str = new String(iArr2, 0, s7);
        Integer numValueOf = Integer.valueOf(getOrgType(getJsonString(jSONObject, str)));
        int iUU8 = ZK.UU();
        short s8 = (short) ((iUU8 | 1647) & ((~iUU8) | (~1647)));
        int[] iArr3 = new int["\u0004Qr\u0004T".length()];
        Xr xr3 = new Xr("\u0004Qr\u0004T");
        short s9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s9] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (C0495yd.UU[s9 % C0495yd.UU.length] ^ ((s8 & s9) + (s8 | s9))));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s9 ^ i6;
                i6 = (s9 & i6) << 1;
                s9 = i7 == true ? 1 : 0;
            }
        }
        ContentProviderOperation.Builder builderWithValue2 = builderWithValue.withValue(new String(iArr3, 0, s9), numValueOf);
        int iUU9 = GZ.UU();
        String jsonString = getJsonString(jSONObject, ServiceConnectionC0361kT.gU("00:*:;3*27", (short) (((~12470) & iUU9) | ((~iUU9) & 12470))));
        int iUU10 = ZK.UU();
        short s10 = (short) ((iUU10 | 31996) & ((~iUU10) | (~31996)));
        int[] iArr4 = new int["nj|h;".length()];
        Xr xr4 = new Xr("nj|h;");
        short s11 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4);
            short s12 = s10;
            int i8 = s10;
            while (i8 != 0) {
                int i9 = s12 ^ i8;
                i8 = (s12 & i8) << 1;
                s12 = i9 == true ? 1 : 0;
            }
            int i10 = s12 + s11;
            iArr4[s11] = abstractC0283bUUU4.kj((i10 & iBj2) + (i10 | iBj2));
            s11 = (s11 & 1) + (s11 | 1);
        }
        ContentProviderOperation.Builder builderWithValue3 = builderWithValue2.withValue(new String(iArr4, 0, s11), jsonString);
        int iUU11 = Bf.UU();
        String jsonString2 = getJsonString(jSONObject, C0300eb.QU("\u0002s\u0003y", (short) (((~(-24391)) & iUU11) | ((~iUU11) & (-24391)))));
        int iUU12 = Bf.UU();
        short s13 = (short) ((iUU12 | (-30606)) & ((~iUU12) | (~(-30606))));
        short sUU = (short) (Bf.UU() ^ (-17360));
        int[] iArr5 = new int["OK]I\u0018".length()];
        Xr xr5 = new Xr("OK]I\u0018");
        int i11 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            short s14 = s13;
            int i12 = i11;
            while (i12 != 0) {
                int i13 = s14 ^ i12;
                i12 = (s14 & i12) << 1;
                s14 = i13 == true ? 1 : 0;
            }
            while (iBj3 != 0) {
                int i14 = s14 ^ iBj3;
                iBj3 = (s14 & iBj3) << 1;
                s14 = i14 == true ? 1 : 0;
            }
            iArr5[i11] = abstractC0283bUUU5.kj(s14 - sUU);
            i11++;
        }
        ContentProviderOperation.Builder builderWithValue4 = builderWithValue3.withValue(new String(iArr5, 0, i11), jsonString2);
        int iUU13 = Bf.UU();
        short s15 = (short) (((~(-15033)) & iUU13) | ((~iUU13) & (-15033)));
        int[] iArr6 = new int["KAMF@".length()];
        Xr xr6 = new Xr("KAMF@");
        int i15 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6);
            int i16 = s15 + s15;
            int i17 = s15;
            while (i17 != 0) {
                int i18 = i16 ^ i17;
                i17 = (i16 & i17) << 1;
                i16 = i18;
            }
            iArr6[i15] = abstractC0283bUUU6.kj(iBj4 - (i16 + i15));
            i15 = (i15 & 1) + (i15 | 1);
        }
        String jsonString3 = getJsonString(jSONObject, new String(iArr6, 0, i15));
        int iUU14 = C0478xe.UU();
        short s16 = (short) ((iUU14 | (-10393)) & ((~iUU14) | (~(-10393))));
        int iUU15 = C0478xe.UU();
        ContentProviderOperation.Builder builderWithValue5 = builderWithValue4.withValue(C0388nq.GU("]YkW)", s16, (short) ((iUU15 | (-8757)) & ((~iUU15) | (~(-8757))))), jsonString3);
        int iUU16 = C0478xe.UU();
        short s17 = (short) ((iUU16 | (-18003)) & ((~iUU16) | (~(-18003))));
        int[] iArr7 = new int["97K9\f".length()];
        Xr xr7 = new Xr("97K9\f");
        int i19 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int i20 = (s17 & s17) + (s17 | s17);
            iArr7[i19] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - ((i20 & i19) + (i20 | i19)));
            i19 = (i19 & 1) + (i19 | 1);
        }
        arrayList.add(builderWithValue5.withValue(new String(iArr7, 0, i19), getJsonString(jSONObject, str)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v66, types: [int] */
    /* JADX WARN: Type inference failed for: r0v82, types: [int] */
    private void insertPhone(ArrayList<ContentProviderOperation> arrayList, JSONObject jSONObject) throws JSONException {
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
        int iUU = qd.UU();
        short s = (short) (((~(-20958)) & iUU) | ((~iUU) & (-20958)));
        int iUU2 = qd.UU();
        short s2 = (short) ((iUU2 | (-25610)) & ((~iUU2) | (~(-25610))));
        int[] iArr = new int["iul$rB\u00165dC?y]s".length()];
        Xr xr = new Xr("iul$rB\u00165dC?y]s");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            short s5 = s;
            int i = s;
            while (i != 0) {
                int i2 = s5 ^ i;
                i = (s5 & i) << 1;
                s5 = i2 == true ? 1 : 0;
            }
            int i3 = s3 * s2;
            int i4 = (s5 & i3) + (s5 | i3);
            int i5 = (s4 | i4) & ((~s4) | (~i4));
            iArr[s3] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
            s3 = (s3 & 1) + (s3 | 1);
        }
        ContentProviderOperation.Builder builderWithValueBackReference = builderNewInsert.withValueBackReference(new String(iArr, 0, s3), 0);
        int iUU3 = C0333iU.UU();
        short s6 = (short) (((~32087) & iUU3) | ((~iUU3) & 32087));
        int[] iArr2 = new int["?:=4JND8".length()];
        Xr xr2 = new Xr("?:=4JND8");
        short s7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s7] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s6 | s7) & ((~s6) | (~s7))));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s7 ^ i6;
                i6 = (s7 & i6) << 1;
                s7 = i7 == true ? 1 : 0;
            }
        }
        String str = new String(iArr2, 0, s7);
        int iUU4 = GZ.UU();
        ContentProviderOperation.Builder builderWithValue = builderWithValueBackReference.withValue(str, LK.qU("KMM\"Mcc{uy\u0002E\u0003 '!)6l2HCF\u0012_Pakj^\u0003H", (short) (((~1777) & iUU4) | ((~iUU4) & 1777)), (short) (GZ.UU() ^ 22347)));
        short sUU = (short) (KK.UU() ^ (-31081));
        int iUU5 = KK.UU();
        short s8 = (short) (((~(-25904)) & iUU5) | ((~iUU5) & (-25904)));
        int[] iArr3 = new int["jVbl]".length()];
        Xr xr3 = new Xr("jVbl]");
        short s9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s9] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - (sUU + s9)) - s8);
            s9 = (s9 & 1) + (s9 | 1);
        }
        String jsonString = getJsonString(jSONObject, new String(iArr3, 0, s9));
        short sUU2 = (short) (C0478xe.UU() ^ (-28802));
        int[] iArr4 = new int[":6H4\u0003".length()];
        Xr xr4 = new Xr(":6H4\u0003");
        int i8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4);
            int i9 = sUU2 + sUU2 + sUU2;
            int i10 = (i9 & i8) + (i9 | i8);
            iArr4[i8] = abstractC0283bUUU4.kj((i10 & iBj2) + (i10 | iBj2));
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i8 ^ i11;
                i11 = (i8 & i11) << 1;
                i8 = i12;
            }
        }
        ContentProviderOperation.Builder builderWithValue2 = builderWithValue.withValue(new String(iArr4, 0, i8), jsonString);
        String strXU = Lq.xU("\u0010K&t", (short) (KK.UU() ^ (-2193)));
        Integer numValueOf = Integer.valueOf(getPhoneType(getJsonString(jSONObject, strXU)));
        short sUU3 = (short) (C0333iU.UU() ^ 4354);
        int iUU6 = C0333iU.UU();
        arrayList.add(builderWithValue2.withValue(LX.pU("!\r\u0015qI", sUU3, (short) ((iUU6 | 26801) & ((~iUU6) | (~26801)))), numValueOf).withValue(C0470xS.UU("YWkY,", (short) (KK.UU() ^ (-32315))), getJsonString(jSONObject, strXU)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v51, types: [int] */
    private void insertPhoto(ArrayList<ContentProviderOperation> arrayList, JSONObject jSONObject) throws IOException {
        int iUU = Xe.UU();
        short s = (short) (((~(-2290)) & iUU) | ((~iUU) & (-2290)));
        short sUU = (short) (Xe.UU() ^ (-3507));
        int[] iArr = new int["D0<F7".length()];
        Xr xr = new Xr("D0<F7");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + i)) + sUU);
            i++;
        }
        byte[] photoBytes = getPhotoBytes(getJsonString(jSONObject, new String(iArr, 0, i)));
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
        short sUU2 = (short) (qd.UU() ^ (-10912));
        int iUU2 = qd.UU();
        ContentProviderOperation.Builder builderWithValueBackReference = builderNewInsert.withValueBackReference(TL.JU("@=3\u0007j\u001a)\u000b'M}v\\\u0007", sUU2, (short) ((iUU2 | (-30327)) & ((~iUU2) | (~(-30327))))), 0);
        int iUU3 = KK.UU();
        short s2 = (short) ((iUU3 | (-12821)) & ((~iUU3) | (~(-12821))));
        int[] iArr2 = new int["M\u001f\u001dQT\u0002JXi;;X\t\u000f\f9".length()];
        Xr xr2 = new Xr("M\u001f\u001dQT\u0002JXi;;X\t\u000f\f9");
        int i2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i2] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (C0495yd.UU[i2 % C0495yd.UU.length] ^ ((s2 & i2) + (s2 | i2))));
            i2++;
        }
        ContentProviderOperation.Builder builderWithValue = builderWithValueBackReference.withValue(new String(iArr2, 0, i2), 1);
        short sUU3 = (short) (qd.UU() ^ (-26337));
        int[] iArr3 = new int["|wzq\u007f\u0004ym".length()];
        Xr xr3 = new Xr("|wzq\u007f\u0004ym");
        short s3 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj = abstractC0283bUUU3.bj(iHm3);
            int i3 = (sUU3 & s3) + (sUU3 | s3);
            iArr3[s3] = abstractC0283bUUU3.kj((i3 & iBj) + (i3 | iBj));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str = new String(iArr3, 0, s3);
        int iUU4 = ZK.UU();
        ContentProviderOperation.Builder builderWithValue2 = builderWithValue.withValue(str, C0317gZ.KU("I@5}0<1>:3-u*;7724n)3#*j+\"(,&", (short) (((~19751) & iUU4) | ((~iUU4) & 19751))));
        int iUU5 = C0333iU.UU();
        short s4 = (short) (((~12836) & iUU5) | ((~iUU5) & 12836));
        int[] iArr4 = new int["\u0011\r\u001f\u000bY\\".length()];
        Xr xr4 = new Xr("\u0011\r\u001f\u000bY\\");
        short s5 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4);
            int i4 = s4 ^ s5;
            iArr4[s5] = abstractC0283bUUU4.kj((i4 & iBj2) + (i4 | iBj2));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s5 ^ i5;
                i5 = (s5 & i5) << 1;
                s5 = i6 == true ? 1 : 0;
            }
        }
        arrayList.add(builderWithValue2.withValue(new String(iArr4, 0, s5), photoBytes).build());
    }

    private void insertWebsite(ArrayList<ContentProviderOperation> arrayList, JSONObject jSONObject) throws JSONException {
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
        int iUU = ZK.UU();
        short s = (short) ((iUU | 32034) & ((~iUU) | (~32034)));
        int iUU2 = ZK.UU();
        ContentProviderOperation.Builder builderWithValueBackReference = builderNewInsert.withValueBackReference(C0290cX.uU("kYnUXcafRScMVP", s, (short) (((~23654) & iUU2) | ((~iUU2) & 23654))), 0);
        int iUU3 = Bf.UU();
        short s2 = (short) (((~(-11587)) & iUU3) | ((~iUU3) & (-11587)));
        int[] iArr = new int["vsxq\u0002\b\u007fu".length()];
        Xr xr = new Xr("vsxq\u0002\b\u007fu");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s2;
            int i2 = s2;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            int i4 = s2;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
            int i6 = i;
            while (i6 != 0) {
                int i7 = s3 ^ i6;
                i6 = (s3 & i6) << 1;
                s3 = i7 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - s3);
            i++;
        }
        String str = new String(iArr, 0, i);
        int iUU4 = Bf.UU();
        short s4 = (short) (((~(-25741)) & iUU4) | ((~iUU4) & (-25741)));
        int iUU5 = Bf.UU();
        short s5 = (short) (((~(-5784)) & iUU5) | ((~iUU5) & (-5784)));
        int[] iArr2 = new int["'\u001e\u0013[\u000e\u001a\u000f\u001c\u0018\u0011\u000bS\b\u0019\u0015\u0015\u0010\u0012L\u0007\u0011\u0001\bH\u0010|x\t}\bw".length()];
        Xr xr2 = new Xr("'\u001e\u0013[\u000e\u001a\u000f\u001c\u0018\u0011\u000bS\b\u0019\u0015\u0015\u0010\u0012L\u0007\u0011\u0001\bH\u0010|x\t}\bw");
        int i8 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i9 = s4 + i8;
            while (iBj2 != 0) {
                int i10 = i9 ^ iBj2;
                iBj2 = (i9 & iBj2) << 1;
                i9 = i10;
            }
            iArr2[i8] = abstractC0283bUUU2.kj(i9 + s5);
            i8++;
        }
        ContentProviderOperation.Builder builderWithValue = builderWithValueBackReference.withValue(str, new String(iArr2, 0, i8));
        int iUU6 = C0333iU.UU();
        String jsonString = getJsonString(jSONObject, C0470xS.bU("'\u0013\u001f)\u001a", (short) (((~16356) & iUU6) | ((~iUU6) & 16356))));
        int iUU7 = ZK.UU();
        short s6 = (short) ((iUU7 | 1402) & ((~iUU7) | (~1402)));
        int iUU8 = ZK.UU();
        ContentProviderOperation.Builder builderWithValue2 = builderWithValue.withValue(XW.jU("\u007fG-UV", s6, (short) ((iUU8 | 11511) & ((~iUU8) | (~11511)))), jsonString);
        int iUU9 = Bf.UU();
        short s7 = (short) ((iUU9 | (-1379)) & ((~iUU9) | (~(-1379))));
        int[] iArr3 = new int["\b\u000e\u0002w".length()];
        Xr xr3 = new Xr("\b\u000e\u0002w");
        int i11 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i11] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (((~i11) & s7) | ((~s7) & i11)));
            i11++;
        }
        String str2 = new String(iArr3, 0, i11);
        Integer numValueOf = Integer.valueOf(getContactType(getJsonString(jSONObject, str2)));
        int iUU10 = Xe.UU();
        ContentProviderOperation.Builder builderWithValue3 = builderWithValue2.withValue(LK.qU("\u0012\\Zo*", (short) ((iUU10 | (-17378)) & ((~iUU10) | (~(-17378)))), (short) (Xe.UU() ^ (-25175))), numValueOf);
        int iUU11 = ZK.UU();
        arrayList.add(builderWithValue3.withValue(C0368kv.BU("\u0017\u0015)\u0017i", (short) (((~29394) & iUU11) | ((~iUU11) & 29394)), (short) (ZK.UU() ^ 27227)), getJsonString(jSONObject, str2)).build());
    }

    private static boolean isInteger(String str) throws NumberFormatException {
        try {
            Integer.parseInt(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isWildCardSearch(JSONArray jSONArray) {
        if (jSONArray.length() == 1) {
            int iUU = ZK.UU();
            short s = (short) ((iUU | 2893) & ((~iUU) | (~2893)));
            int[] iArr = new int["4".length()];
            Xr xr = new Xr("4");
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
                int i5 = (i4 & i) + (i4 | i);
                while (iBj != 0) {
                    int i6 = i5 ^ iBj;
                    iBj = (i5 & iBj) << 1;
                    i5 = i6;
                }
                iArr[i] = abstractC0283bUUU.kj(i5);
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = i ^ i7;
                    i7 = (i & i7) << 1;
                    i = i8;
                }
            }
            try {
                if (new String(iArr, 0, i).equals(jSONArray.getString(0))) {
                    return true;
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x08bf A[Catch: JSONException -> 0x0a46, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0a46, blocks: (B:194:0x08b9, B:196:0x08bf, B:203:0x091d, B:204:0x0931, B:205:0x0942, B:207:0x0954, B:209:0x095a, B:210:0x0960, B:212:0x096a, B:213:0x096f, B:214:0x0977, B:215:0x097e, B:223:0x0a3d, B:216:0x09c1, B:218:0x09cf, B:219:0x09d6, B:220:0x0a1e), top: B:533:0x08b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0aab A[Catch: JSONException -> 0x0fc5, TRY_LEAVE, TryCatch #6 {JSONException -> 0x0fc5, blocks: (B:231:0x0aa5, B:233:0x0aab, B:240:0x0afb, B:243:0x0b21, B:254:0x0b67, B:266:0x0be7, B:278:0x0c55, B:279:0x0c5d, B:288:0x0cc0, B:297:0x0d3b, B:299:0x0d6a, B:301:0x0d99, B:326:0x0fb8, B:302:0x0db7, B:304:0x0e16, B:306:0x0e34, B:308:0x0e75, B:317:0x0f02, B:323:0x0f75, B:325:0x0fa5), top: B:532:0x0aa5 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x1008  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x103d A[Catch: JSONException -> 0x12df, TryCatch #15 {JSONException -> 0x12df, blocks: (B:344:0x1037, B:346:0x103d, B:348:0x1043, B:349:0x1051, B:350:0x1057, B:356:0x10b3, B:357:0x10b6, B:359:0x10c6, B:361:0x10cc, B:362:0x10d2, B:364:0x10dc, B:365:0x10e1, B:374:0x1187, B:375:0x118e, B:381:0x11d7, B:399:0x12d9, B:382:0x11f3, B:394:0x124e, B:396:0x1295, B:398:0x12c8), top: B:544:0x1037 }] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x131a A[Catch: JSONException -> 0x1481, TryCatch #0 {JSONException -> 0x1481, blocks: (B:404:0x1314, B:406:0x131a, B:408:0x1320, B:409:0x132e, B:410:0x1334, B:412:0x1354, B:423:0x13a9, B:424:0x13b0, B:426:0x13e0, B:433:0x1475, B:427:0x13fd, B:428:0x1404, B:430:0x1423, B:432:0x1464), top: B:522:0x1314 }] */
    /* JADX WARN: Removed duplicated region for block: B:441:0x14f6  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x1550 A[Catch: JSONException -> 0x168c, TryCatch #22 {JSONException -> 0x168c, blocks: (B:443:0x154a, B:445:0x1550, B:448:0x1569, B:450:0x159f, B:451:0x15a2, B:453:0x15b2, B:455:0x15b8, B:459:0x15cd, B:466:0x1684, B:463:0x1632, B:465:0x164a), top: B:555:0x154a }] */
    /* JADX WARN: Removed duplicated region for block: B:474:0x16af  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x1744 A[Catch: JSONException -> 0x189a, TryCatch #10 {JSONException -> 0x189a, blocks: (B:476:0x173e, B:478:0x1744, B:480:0x174a, B:481:0x175e, B:483:0x1779, B:485:0x178c, B:487:0x1792, B:489:0x17aa, B:491:0x17d1, B:493:0x17f5, B:495:0x1810, B:504:0x1891, B:496:0x1825, B:498:0x183f, B:500:0x1867, B:502:0x1882), top: B:536:0x173e }] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x1899  */
    /* JADX WARN: Type inference failed for: r0v121, types: [int] */
    /* JADX WARN: Type inference failed for: r0v501, types: [int] */
    /* JADX WARN: Type inference failed for: r0v509, types: [int] */
    /* JADX WARN: Type inference failed for: r0v529, types: [int] */
    /* JADX WARN: Type inference failed for: r0v789, types: [int] */
    /* JADX WARN: Type inference failed for: r0v897, types: [int] */
    /* JADX WARN: Type inference failed for: r0v906, types: [int] */
    /* JADX WARN: Type inference failed for: r0v922, types: [int] */
    /* JADX WARN: Type inference failed for: r0v970, types: [int] */
    /* JADX WARN: Type inference failed for: r0v979, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String modifyContact(java.lang.String r38, org.json.JSONObject r39, java.lang.String r40, java.lang.String r41) throws org.json.JSONException, android.os.RemoteException, java.io.IOException, android.content.OperationApplicationException {
        /*
            Method dump skipped, instructions count: 6386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.contacts.ContactAccessorSdk5.modifyContact(java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v91, types: [int] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.json.JSONObject] */
    private JSONObject nameQuery(Cursor cursor) throws JSONException {
        String strVU = C0520zr.VU("43}e0U\u0015I8\\\\B\u0002us>", (short) (C0333iU.UU() ^ 28813));
        ?? jSONObject = new JSONObject();
        short sUU = (short) (KK.UU() ^ (-13054));
        int[] iArr = new int["\u001a\u0016(\u0014d".length()];
        Xr xr = new Xr("\u001a\u0016(\u0014d");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (sUU & s) + (sUU | s);
            iArr[s] = abstractC0283bUUU.kj((i & iBj) + (i | iBj));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
        }
        try {
            String string = cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr, 0, s)));
            short sUU2 = (short) (Xe.UU() ^ (-2396));
            int[] iArr2 = new int["fbt`0".length()];
            Xr xr2 = new Xr("fbt`0");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s2 = sUU2;
                int i5 = sUU2;
                while (i5 != 0) {
                    int i6 = s2 ^ i5;
                    i5 = (s2 & i5) << 1;
                    s2 = i6 == true ? 1 : 0;
                }
                int i7 = i4;
                while (i7 != 0) {
                    int i8 = s2 ^ i7;
                    i7 = (s2 & i7) << 1;
                    s2 = i8 == true ? 1 : 0;
                }
                iArr2[i4] = abstractC0283bUUU2.kj(s2 + iBj2);
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = i4 ^ i9;
                    i9 = (i4 & i9) << 1;
                    i4 = i10;
                }
            }
            String string2 = cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr2, 0, i4)));
            String string3 = cursor.getString(cursor.getColumnIndexOrThrow(C0300eb.QU("\u0018\u0014*\u0016l", (short) (Xe.UU() ^ (-31729)))));
            int iUU = GZ.UU();
            short s3 = (short) ((iUU | 20852) & ((~iUU) | (~20852)));
            int iUU2 = GZ.UU();
            short s4 = (short) ((iUU2 | 8610) & ((~iUU2) | (~8610)));
            int[] iArr3 = new int["qm\u007fk=".length()];
            Xr xr3 = new Xr("qm\u007fk=");
            int i11 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                short s5 = s3;
                int i12 = i11;
                while (i12 != 0) {
                    int i13 = s5 ^ i12;
                    i12 = (s5 & i12) << 1;
                    s5 = i13 == true ? 1 : 0;
                }
                while (iBj3 != 0) {
                    int i14 = s5 ^ iBj3;
                    iBj3 = (s5 & iBj3) << 1;
                    s5 = i14 == true ? 1 : 0;
                }
                iArr3[i11] = abstractC0283bUUU3.kj(s5 - s4);
                int i15 = 1;
                while (i15 != 0) {
                    int i16 = i11 ^ i15;
                    i15 = (i11 & i15) << 1;
                    i11 = i16;
                }
            }
            String string4 = cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr3, 0, i11)));
            int iUU3 = GZ.UU();
            short s6 = (short) ((iUU3 | 22687) & ((~iUU3) | (~22687)));
            int[] iArr4 = new int["RPdR(".length()];
            Xr xr4 = new Xr("RPdR(");
            int i17 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                iArr4[i17] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((s6 + s6) + s6) + i17));
                i17 = (i17 & 1) + (i17 | 1);
            }
            String string5 = cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr4, 0, i17)));
            StringBuffer stringBuffer = new StringBuffer("");
            boolean zIsEmpty = TextUtils.isEmpty(string4);
            int iUU4 = Xe.UU();
            short s7 = (short) (((~(-31156)) & iUU4) | ((~iUU4) & (-31156)));
            int iUU5 = Xe.UU();
            short s8 = (short) ((iUU5 | (-19971)) & ((~iUU5) | (~(-19971))));
            int[] iArr5 = new int["D".length()];
            Xr xr5 = new Xr("D");
            int i18 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                short s9 = s7;
                int i19 = i18;
                while (i19 != 0) {
                    int i20 = s9 ^ i19;
                    i19 = (s9 & i19) << 1;
                    s9 = i20 == true ? 1 : 0;
                }
                int i21 = s9 + iBj4;
                int i22 = s8;
                while (i22 != 0) {
                    int i23 = i21 ^ i22;
                    i22 = (i21 & i22) << 1;
                    i21 = i23;
                }
                iArr5[i18] = abstractC0283bUUU5.kj(i21);
                i18 = (i18 & 1) + (i18 | 1);
            }
            String str = new String(iArr5, 0, i18);
            if (!zIsEmpty) {
                stringBuffer.append(string4 + str);
            }
            if (!TextUtils.isEmpty(string)) {
                stringBuffer.append(string);
            }
            if (!TextUtils.isEmpty(string3)) {
                stringBuffer.append(string3);
            }
            if (!TextUtils.isEmpty(string2)) {
                stringBuffer.append(string2);
            }
            if (!TextUtils.isEmpty(string5)) {
                stringBuffer.append(str + string5);
            }
            if (TextUtils.isEmpty(stringBuffer)) {
                stringBuffer = null;
            }
            int iUU6 = ZK.UU();
            short s10 = (short) (((~32626) & iUU6) | ((~iUU6) & 32626));
            int[] iArr6 = new int["\u0007\u0003\u0010\r\u0011\u001ft\t\u0016\u000f".length()];
            Xr xr6 = new Xr("\u0007\u0003\u0010\r\u0011\u001ft\t\u0016\u000f");
            int i24 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj5 = abstractC0283bUUU6.bj(iHm6);
                int i25 = s10 + s10;
                int i26 = i24;
                while (i26 != 0) {
                    int i27 = i25 ^ i26;
                    i26 = (i25 & i26) << 1;
                    i25 = i27;
                }
                iArr6[i24] = abstractC0283bUUU6.kj(iBj5 - i25);
                int i28 = 1;
                while (i28 != 0) {
                    int i29 = i24 ^ i28;
                    i28 = (i24 & i28) << 1;
                    i24 = i29;
                }
            }
            jSONObject.put(new String(iArr6, 0, i24), string);
            short sUU3 = (short) (ZK.UU() ^ 26540);
            int iUU7 = ZK.UU();
            jSONObject.put(XW.jU("%ED+\u0011OB\u0001V", sUU3, (short) (((~379) & iUU7) | ((~iUU7) & 379))), string2);
            short sUU4 = (short) (KK.UU() ^ (-2441));
            int[] iArr7 = new int["61+*1)\u0011#.%".length()];
            Xr xr7 = new Xr("61+*1)\u0011#.%");
            short s11 = 0;
            while (xr7.zm()) {
                int iHm7 = xr7.hm();
                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                iArr7[s11] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - (sUU4 ^ s11));
                s11 = (s11 & 1) + (s11 | 1);
            }
            jSONObject.put(new String(iArr7, 0, s11), string3);
            short sUU5 = (short) (ZK.UU() ^ 6128);
            int iUU8 = ZK.UU();
            jSONObject.put(LK.qU("Dv%Qx\u001bGv\u0014,~\u001dAp/", sUU5, (short) (((~684) & iUU8) | ((~iUU8) & 684))), string4);
            int iUU9 = C0333iU.UU();
            short s12 = (short) (((~20781) & iUU9) | ((~iUU9) & 20781));
            int iUU10 = C0333iU.UU();
            short s13 = (short) ((iUU10 | 25434) & ((~iUU10) | (~25434)));
            int[] iArr8 = new int["Yaacg_]a\\Mpbcgw".length()];
            Xr xr8 = new Xr("Yaacg_]a\\Mpbcgw");
            short s14 = 0;
            while (xr8.zm()) {
                int iHm8 = xr8.hm();
                AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                iArr8[s14] = abstractC0283bUUU8.kj((abstractC0283bUUU8.bj(iHm8) - (s12 + s14)) - s13);
                s14 = (s14 & 1) + (s14 | 1);
            }
            jSONObject.put(new String(iArr8, 0, s14), string5);
            jSONObject.put(QS.PU("5=?9,>=-+", (short) (C0478xe.UU() ^ (-8161))), stringBuffer);
        } catch (IllegalArgumentException e) {
            LOG.e(strVU, e.getMessage(), e);
        } catch (JSONException e2) {
            LOG.e(strVU, e2.getMessage(), e2);
        }
        return jSONObject;
    }

    private JSONObject organizationQuery(Cursor cursor) throws JSONException {
        int iUU = GZ.UU();
        short s = (short) ((iUU | 11582) & ((~iUU) | (~11582)));
        int[] iArr = new int["8\u0017Hi&uVE>\u0010\u000e2oim\u000e".length()];
        Xr xr = new Xr("8\u0017Hi&uVE>\u0010\u000e2oim\u000e");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (s & s) + (s | s) + i;
            iArr[i] = abstractC0283bUUU.kj(((s2 | i2) & ((~s2) | (~i2))) + iBj);
            i++;
        }
        String str = new String(iArr, 0, i);
        JSONObject jSONObject = new JSONObject();
        int iUU2 = qd.UU();
        try {
            int i3 = cursor.getInt(cursor.getColumnIndexOrThrow(LX.pU("yg-5S", (short) ((iUU2 | (-25996)) & ((~iUU2) | (~(-25996)))), (short) (qd.UU() ^ (-9911)))));
            short sUU = (short) (GZ.UU() ^ 5878);
            int[] iArr2 = new int["\u001c\u001a.\u001cn".length()];
            Xr xr2 = new Xr("\u001c\u001a.\u001cn");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((sUU & i4) + (sUU | i4)));
                i4++;
            }
            String string = cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr2, 0, i4)));
            if (i3 != 0) {
                if (i3 == 0) {
                    int iUU3 = KK.UU();
                    string = C0520zr.VU("\u0010ZH#\u0003D", (short) ((iUU3 | (-232)) & ((~iUU3) | (~(-232)))));
                } else if (i3 != 1) {
                    short sUU2 = (short) (KK.UU() ^ (-24348));
                    short sUU3 = (short) (KK.UU() ^ (-6569));
                    int[] iArr3 = new int["8>31?".length()];
                    Xr xr3 = new Xr("8>31?");
                    int i5 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        short s3 = sUU2;
                        int i6 = i5;
                        while (i6 != 0) {
                            int i7 = s3 ^ i6;
                            i6 = (s3 & i6) << 1;
                            s3 = i7 == true ? 1 : 0;
                        }
                        int i8 = iBj2 - s3;
                        int i9 = sUU3;
                        while (i9 != 0) {
                            int i10 = i8 ^ i9;
                            i9 = (i8 & i9) << 1;
                            i8 = i10;
                        }
                        iArr3[i5] = abstractC0283bUUU3.kj(i8);
                        i5 = (i5 & 1) + (i5 | 1);
                    }
                    string = new String(iArr3, 0, i5);
                } else {
                    int iUU4 = Xe.UU();
                    short s4 = (short) ((iUU4 | (-21785)) & ((~iUU4) | (~(-21785))));
                    int iUU5 = Xe.UU();
                    short s5 = (short) ((iUU5 | (-10044)) & ((~iUU5) | (~(-10044))));
                    int[] iArr4 = new int["ofZP".length()];
                    Xr xr4 = new Xr("ofZP");
                    int i11 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj3 = abstractC0283bUUU4.bj(iHm4);
                        int i12 = i11 * s5;
                        iArr4[i11] = abstractC0283bUUU4.kj(((i12 | s4) & ((~i12) | (~s4))) + iBj3);
                        i11++;
                    }
                    string = new String(iArr4, 0, i11);
                }
            }
            int iUU6 = qd.UU();
            short s6 = (short) (((~(-14147)) & iUU6) | ((~iUU6) & (-14147)));
            int[] iArr5 = new int["zt".length()];
            Xr xr5 = new Xr("zt");
            int i13 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                short s7 = s6;
                int i14 = i13;
                while (i14 != 0) {
                    int i15 = s7 ^ i14;
                    i14 = (s7 & i14) << 1;
                    s7 = i15 == true ? 1 : 0;
                }
                iArr5[i13] = abstractC0283bUUU5.kj((s7 & iBj4) + (s7 | iBj4));
                i13++;
            }
            String str2 = new String(iArr5, 0, i13);
            int iUU7 = C0333iU.UU();
            jSONObject.put(str2, cursor.getString(cursor.getColumnIndexOrThrow(C0317gZ.KU(".71", (short) ((iUU7 | 3342) & ((~iUU7) | (~3342)))))));
            int iUU8 = ZK.UU();
            jSONObject.put(C0300eb.QU("!\"\u0018\u0018", (short) (((~17627) & iUU8) | ((~iUU8) & 17627))), false);
            int iUU9 = C0478xe.UU();
            short s8 = (short) (((~(-12938)) & iUU9) | ((~iUU9) & (-12938)));
            short sUU4 = (short) (C0478xe.UU() ^ (-2818));
            int[] iArr6 = new int["IMC7".length()];
            Xr xr6 = new Xr("IMC7");
            short s9 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj5 = abstractC0283bUUU6.bj(iHm6);
                int i16 = s8 + s9;
                while (iBj5 != 0) {
                    int i17 = i16 ^ iBj5;
                    iBj5 = (i16 & iBj5) << 1;
                    i16 = i17;
                }
                iArr6[s9] = abstractC0283bUUU6.kj(i16 - sUU4);
                int i18 = 1;
                while (i18 != 0) {
                    int i19 = s9 ^ i18;
                    i18 = (s9 & i18) << 1;
                    s9 = i19 == true ? 1 : 0;
                }
            }
            jSONObject.put(new String(iArr6, 0, s9), string);
            short sUU5 = (short) (GZ.UU() ^ 12948);
            int[] iArr7 = new int["\\^j\\nqkdnu".length()];
            Xr xr7 = new Xr("\\^j\\nqkdnu");
            int i20 = 0;
            while (xr7.zm()) {
                int iHm7 = xr7.hm();
                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                int iBj6 = abstractC0283bUUU7.bj(iHm7);
                short s10 = sUU5;
                int i21 = sUU5;
                while (i21 != 0) {
                    int i22 = s10 ^ i21;
                    i21 = (s10 & i21) << 1;
                    s10 = i22 == true ? 1 : 0;
                }
                iArr7[i20] = abstractC0283bUUU7.kj(iBj6 - ((s10 + sUU5) + i20));
                i20++;
            }
            String str3 = new String(iArr7, 0, i20);
            int iUU10 = Xe.UU();
            jSONObject.put(str3, cursor.getString(cursor.getColumnIndexOrThrow(C0388nq.GU("SOaM ", (short) (((~(-24391)) & iUU10) | ((~iUU10) & (-24391))), (short) (Xe.UU() ^ (-3068))))));
            int iUU11 = KK.UU();
            String strBU = C0470xS.bU("UIVO", (short) (((~(-4240)) & iUU11) | ((~iUU11) & (-4240))));
            int iUU12 = KK.UU();
            short s11 = (short) ((iUU12 | (-9175)) & ((~iUU12) | (~(-9175))));
            int iUU13 = KK.UU();
            jSONObject.put(strBU, cursor.getString(cursor.getColumnIndexOrThrow(XW.jU("e @O\u0007", s11, (short) (((~(-17729)) & iUU13) | ((~iUU13) & (-17729)))))));
            String strVU = uq.vU("7-5.$", (short) (C0333iU.UU() ^ 27242));
            int iUU14 = GZ.UU();
            jSONObject.put(strVU, cursor.getString(cursor.getColumnIndexOrThrow(LK.qU("`\u0004-P;", (short) ((iUU14 | 28280) & ((~iUU14) | (~28280))), (short) (GZ.UU() ^ 18731)))));
        } catch (IllegalArgumentException e) {
            LOG.e(str, e.getMessage(), e);
        } catch (JSONException e2) {
            LOG.e(str, e2.getMessage(), e2);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v130, types: [int] */
    /* JADX WARN: Type inference failed for: r0v278, types: [int] */
    /* JADX WARN: Type inference failed for: r0v41, types: [int] */
    /* JADX WARN: Type inference failed for: r0v69, types: [int] */
    private JSONObject phoneQuery(Cursor cursor) throws JSONException {
        int iUU = Xe.UU();
        String strBU = C0368kv.BU("3``gUXjj9\\]`opmq", (short) ((iUU | (-4878)) & ((~iUU) | (~(-4878)))), (short) (Xe.UU() ^ (-18446)));
        JSONObject jSONObject = new JSONObject();
        int iUU2 = Xe.UU();
        try {
            int i = cursor.getInt(cursor.getColumnIndexOrThrow(QS.PU("{w\nuE", (short) ((iUU2 | (-32617)) & ((~iUU2) | (~(-32617)))))));
            int iUU3 = Xe.UU();
            String string = cursor.getString(cursor.getColumnIndexOrThrow(Lq.xU("\u0003Ov|Q", (short) (((~(-32392)) & iUU3) | ((~iUU3) & (-32392))))));
            if (i != 0) {
                switch (i) {
                    case 0:
                        string = C0470xS.UU("%87954", (short) (KK.UU() ^ (-22332)));
                        break;
                    case 1:
                        int iUU4 = C0333iU.UU();
                        short s = (short) ((iUU4 | 23098) & ((~iUU4) | (~23098)));
                        int iUU5 = C0333iU.UU();
                        string = LX.pU("\u001c0(6", s, (short) (((~17568) & iUU5) | ((~iUU5) & 17568)));
                        break;
                    case 2:
                        string = Lq.xU("Q{\u001dGB\u0019", (short) (KK.UU() ^ (-968)));
                        break;
                    case 3:
                        int iUU6 = GZ.UU();
                        short s2 = (short) ((iUU6 | 12351) & ((~iUU6) | (~12351)));
                        int[] iArr = new int["xoqi".length()];
                        Xr xr = new Xr("xoqi");
                        int i2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i3 = s2 + s2;
                            int i4 = (i3 & s2) + (i3 | s2) + i2;
                            while (iBj != 0) {
                                int i5 = i4 ^ iBj;
                                iBj = (i4 & iBj) << 1;
                                i4 = i5;
                            }
                            iArr[i2] = abstractC0283bUUU.kj(i4);
                            i2++;
                        }
                        string = new String(iArr, 0, i2);
                        break;
                    case 4:
                        short sUU = (short) (ZK.UU() ^ 26326);
                        int iUU7 = ZK.UU();
                        string = C0368kv.BU("B;?9n62J", sUU, (short) ((iUU7 | 2268) & ((~iUU7) | (~2268))));
                        break;
                    case 5:
                        short sUU2 = (short) (KK.UU() ^ (-10814));
                        int iUU8 = KK.UU();
                        short s3 = (short) ((iUU8 | (-19738)) & ((~iUU8) | (~(-19738))));
                        int[] iArr2 = new int["\u0004cRr\u001e\u001e\nI".length()];
                        Xr xr2 = new Xr("\u0004cRr\u001e\u001e\nI");
                        int i6 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[i6] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i6 * s3) ^ sUU2));
                            i6++;
                        }
                        string = new String(iArr2, 0, i6);
                        break;
                    case 6:
                        int iUU9 = C0333iU.UU();
                        short s4 = (short) (((~16774) & iUU9) | ((~iUU9) & 16774));
                        int[] iArr3 = new int["I;>=O".length()];
                        Xr xr3 = new Xr("I;>=O");
                        int i7 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            iArr3[i7] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (((~i7) & s4) | ((~s4) & i7)));
                            i7 = (i7 & 1) + (i7 | 1);
                        }
                        string = new String(iArr3, 0, i7);
                        break;
                    case 7:
                    case 12:
                    default:
                        int iUU10 = Xe.UU();
                        short s5 = (short) ((iUU10 | (-9970)) & ((~iUU10) | (~(-9970))));
                        int iUU11 = Xe.UU();
                        string = LX.pU("F`Z\\l", s5, (short) ((iUU11 | (-11635)) & ((~iUU11) | (~(-11635)))));
                        break;
                    case 8:
                        int iUU12 = KK.UU();
                        short s6 = (short) ((iUU12 | (-18819)) & ((~iUU12) | (~(-18819))));
                        int iUU13 = KK.UU();
                        short s7 = (short) ((iUU13 | (-3963)) & ((~iUU13) | (~(-3963))));
                        int[] iArr4 = new int["h,n/_;\u0019/".length()];
                        Xr xr4 = new Xr("h,n/_;\u0019/");
                        int i8 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj2 = abstractC0283bUUU4.bj(iHm4);
                            short s8 = C0495yd.UU[i8 % C0495yd.UU.length];
                            short s9 = s6;
                            int i9 = s6;
                            while (i9 != 0) {
                                int i10 = s9 ^ i9;
                                i9 = (s9 & i9) << 1;
                                s9 = i10 == true ? 1 : 0;
                            }
                            int i11 = i8 * s7;
                            while (i11 != 0) {
                                int i12 = s9 ^ i11;
                                i11 = (s9 & i11) << 1;
                                s9 = i12 == true ? 1 : 0;
                            }
                            int i13 = ((~s9) & s8) | ((~s8) & s9);
                            while (iBj2 != 0) {
                                int i14 = i13 ^ iBj2;
                                iBj2 = (i13 & iBj2) << 1;
                                i13 = i14;
                            }
                            iArr4[i8] = abstractC0283bUUU4.kj(i13);
                            i8++;
                        }
                        string = new String(iArr4, 0, i8);
                        break;
                    case 9:
                        int iUU14 = Bf.UU();
                        string = C0470xS.bU("xw\n", (short) ((iUU14 | (-16971)) & ((~iUU14) | (~(-16971)))));
                        break;
                    case 10:
                        int iUU15 = Xe.UU();
                        short s10 = (short) ((iUU15 | (-589)) & ((~iUU15) | (~(-589))));
                        int iUU16 = Xe.UU();
                        short s11 = (short) ((iUU16 | (-3234)) & ((~iUU16) | (~(-3234))));
                        int[] iArr5 = new int["ozwyiu\u007f%qdko".length()];
                        Xr xr5 = new Xr("ozwyiu\u007f%qdko");
                        short s12 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj3 = s10 + s12 + abstractC0283bUUU5.bj(iHm5);
                            iArr5[s12] = abstractC0283bUUU5.kj((iBj3 & s11) + (iBj3 | s11));
                            s12 = (s12 & 1) + (s12 | 1);
                        }
                        string = new String(iArr5, 0, s12);
                        break;
                    case 11:
                        int iUU17 = C0333iU.UU();
                        short s13 = (short) ((iUU17 | 32338) & ((~iUU17) | (~32338)));
                        int[] iArr6 = new int["al^i".length()];
                        Xr xr6 = new Xr("al^i");
                        int i15 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj4 = abstractC0283bUUU6.bj(iHm6);
                            short s14 = s13;
                            int i16 = s13;
                            while (i16 != 0) {
                                int i17 = s14 ^ i16;
                                i16 = (s14 & i16) << 1;
                                s14 = i17 == true ? 1 : 0;
                            }
                            int i18 = s13;
                            while (i18 != 0) {
                                int i19 = s14 ^ i18;
                                i18 = (s14 & i18) << 1;
                                s14 = i19 == true ? 1 : 0;
                            }
                            int i20 = i15;
                            while (i20 != 0) {
                                int i21 = s14 ^ i20;
                                i20 = (s14 & i20) << 1;
                                s14 = i21 == true ? 1 : 0;
                            }
                            iArr6[i15] = abstractC0283bUUU6.kj(iBj4 - s14);
                            i15 = (i15 & 1) + (i15 | 1);
                        }
                        string = new String(iArr6, 0, i15);
                        break;
                    case 13:
                        int iUU18 = Bf.UU();
                        string = C0290cX.uU("\u0013\u0017\n\u0006\u0012>\u0004}\u0014", (short) (((~(-6066)) & iUU18) | ((~iUU18) & (-6066))), (short) (Bf.UU() ^ (-29291)));
                        break;
                    case 14:
                        int iUU19 = GZ.UU();
                        string = C0300eb.QU("|lpv}", (short) ((iUU19 | 12532) & ((~iUU19) | (~12532))));
                        break;
                    case 15:
                        int iUU20 = C0333iU.UU();
                        short s15 = (short) ((iUU20 | 13400) & ((~iUU20) | (~13400)));
                        int[] iArr7 = new int["}msk}".length()];
                        Xr xr7 = new Xr("}msk}");
                        int i22 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            int iBj5 = abstractC0283bUUU7.bj(iHm7);
                            int i23 = s15 + s15;
                            int i24 = (i23 & i22) + (i23 | i22);
                            iArr7[i22] = abstractC0283bUUU7.kj((i24 & iBj5) + (i24 | iBj5));
                            i22 = (i22 & 1) + (i22 | 1);
                        }
                        string = new String(iArr7, 0, i22);
                        break;
                    case 16:
                        int iUU21 = GZ.UU();
                        short s16 = (short) (((~24384) & iUU21) | ((~iUU21) & 24384));
                        int[] iArr8 = new int["?>Bg;*)".length()];
                        Xr xr8 = new Xr("?>Bg;*)");
                        int i25 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            int iBj6 = abstractC0283bUUU8.bj(iHm8);
                            int i26 = (s16 & i25) + (s16 | i25);
                            iArr8[i25] = abstractC0283bUUU8.kj((i26 & iBj6) + (i26 | iBj6));
                            i25++;
                        }
                        string = new String(iArr8, 0, i25);
                        break;
                    case 17:
                        int iUU22 = C0333iU.UU();
                        short s17 = (short) (((~5973) & iUU22) | ((~iUU22) & 5973));
                        int[] iArr9 = new int["r$\u0015jg\b\"\u0015Msn".length()];
                        Xr xr9 = new Xr("r$\u0015jg\b\"\u0015Msn");
                        short s18 = 0;
                        while (xr9.zm()) {
                            int iHm9 = xr9.hm();
                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                            int iBj7 = abstractC0283bUUU9.bj(iHm9);
                            short s19 = C0495yd.UU[s18 % C0495yd.UU.length];
                            int i27 = s17 + s18;
                            iArr9[s18] = abstractC0283bUUU9.kj(iBj7 - (((~i27) & s19) | ((~s19) & i27)));
                            s18 = (s18 & 1) + (s18 | 1);
                        }
                        string = new String(iArr9, 0, s18);
                        break;
                    case 18:
                        int iUU23 = GZ.UU();
                        short s20 = (short) ((iUU23 | 10049) & ((~iUU23) | (~10049)));
                        int iUU24 = GZ.UU();
                        short s21 = (short) ((iUU24 | 22177) & ((~iUU24) | (~22177)));
                        int[] iArr10 = new int["Q*i?\u0001\u0012gq4&".length()];
                        Xr xr10 = new Xr("Q*i?\u0001\u0012gq4&");
                        short s22 = 0;
                        while (xr10.zm()) {
                            int iHm10 = xr10.hm();
                            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                            int iBj8 = abstractC0283bUUU10.bj(iHm10);
                            int i28 = s22 * s21;
                            iArr10[s22] = abstractC0283bUUU10.kj(((i28 | s20) & ((~i28) | (~s20))) + iBj8);
                            int i29 = 1;
                            while (i29 != 0) {
                                int i30 = s22 ^ i29;
                                i29 = (s22 & i29) << 1;
                                s22 = i30 == true ? 1 : 0;
                            }
                        }
                        string = new String(iArr10, 0, s22);
                        break;
                    case 19:
                        short sUU3 = (short) (Bf.UU() ^ (-5472));
                        int iUU25 = Bf.UU();
                        short s23 = (short) (((~(-26079)) & iUU25) | ((~iUU25) & (-26079)));
                        int[] iArr11 = new int["ATULWYGU\\".length()];
                        Xr xr11 = new Xr("ATULWYGU\\");
                        short s24 = 0;
                        while (xr11.zm()) {
                            int iHm11 = xr11.hm();
                            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                            iArr11[s24] = abstractC0283bUUU11.kj((abstractC0283bUUU11.bj(iHm11) - (sUU3 + s24)) + s23);
                            s24 = (s24 & 1) + (s24 | 1);
                        }
                        string = new String(iArr11, 0, s24);
                        break;
                    case 20:
                        int iUU26 = Bf.UU();
                        short s25 = (short) ((iUU26 | (-31357)) & ((~iUU26) | (~(-31357))));
                        int[] iArr12 = new int["yz\u0002".length()];
                        Xr xr12 = new Xr("yz\u0002");
                        int i31 = 0;
                        while (xr12.zm()) {
                            int iHm12 = xr12.hm();
                            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                            int iBj9 = abstractC0283bUUU12.bj(iHm12);
                            short s26 = s25;
                            int i32 = i31;
                            while (i32 != 0) {
                                int i33 = s26 ^ i32;
                                i32 = (s26 & i32) << 1;
                                s26 = i33 == true ? 1 : 0;
                            }
                            iArr12[i31] = abstractC0283bUUU12.kj(iBj9 - s26);
                            int i34 = 1;
                            while (i34 != 0) {
                                int i35 = i31 ^ i34;
                                i34 = (i31 & i34) << 1;
                                i31 = i35;
                            }
                        }
                        string = new String(iArr12, 0, i31);
                        break;
                }
            }
            int iUU27 = Bf.UU();
            short s27 = (short) ((iUU27 | (-28500)) & ((~iUU27) | (~(-28500))));
            short sUU4 = (short) (Bf.UU() ^ (-17362));
            int[] iArr13 = new int["2.".length()];
            Xr xr13 = new Xr("2.");
            short s28 = 0;
            while (xr13.zm()) {
                int iHm13 = xr13.hm();
                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                int iBj10 = abstractC0283bUUU13.bj(iHm13) - ((s27 & s28) + (s27 | s28));
                iArr13[s28] = abstractC0283bUUU13.kj((iBj10 & sUU4) + (iBj10 | sUU4));
                s28 = (s28 & 1) + (s28 | 1);
            }
            String str = new String(iArr13, 0, s28);
            short sUU5 = (short) (GZ.UU() ^ 11493);
            short sUU6 = (short) (GZ.UU() ^ 18705);
            int[] iArr14 = new int["b(H".length()];
            Xr xr14 = new Xr("b(H");
            short s29 = 0;
            while (xr14.zm()) {
                int iHm14 = xr14.hm();
                AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                int iBj11 = abstractC0283bUUU14.bj(iHm14);
                int i36 = s29 * sUU6;
                iArr14[s29] = abstractC0283bUUU14.kj(((i36 | sUU5) & ((~i36) | (~sUU5))) + iBj11);
                int i37 = 1;
                while (i37 != 0) {
                    int i38 = s29 ^ i37;
                    i37 = (s29 & i37) << 1;
                    s29 = i38 == true ? 1 : 0;
                }
            }
            jSONObject.put(str, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr14, 0, s29))));
            int iUU28 = Xe.UU();
            jSONObject.put(C0520zr.VU("2\r\u0012.", (short) (((~(-21794)) & iUU28) | ((~iUU28) & (-21794)))), false);
            short sUU7 = (short) (qd.UU() ^ (-14591));
            int[] iArr15 = new int["H2<D3".length()];
            Xr xr15 = new Xr("H2<D3");
            int i39 = 0;
            while (xr15.zm()) {
                int iHm15 = xr15.hm();
                AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                int iBj12 = abstractC0283bUUU15.bj(iHm15);
                short s30 = sUU7;
                int i40 = i39;
                while (i40 != 0) {
                    int i41 = s30 ^ i40;
                    i40 = (s30 & i40) << 1;
                    s30 = i41 == true ? 1 : 0;
                }
                iArr15[i39] = abstractC0283bUUU15.kj(s30 + iBj12);
                i39 = (i39 & 1) + (i39 | 1);
            }
            String str2 = new String(iArr15, 0, i39);
            int iUU29 = ZK.UU();
            short s31 = (short) ((iUU29 | 27974) & ((~iUU29) | (~27974)));
            int[] iArr16 = new int["tp\u0003n=".length()];
            Xr xr16 = new Xr("tp\u0003n=");
            int i42 = 0;
            while (xr16.zm()) {
                int iHm16 = xr16.hm();
                AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                int iBj13 = abstractC0283bUUU16.bj(iHm16);
                int i43 = s31 + s31;
                int i44 = i42;
                while (i44 != 0) {
                    int i45 = i43 ^ i44;
                    i44 = (i43 & i44) << 1;
                    i43 = i45;
                }
                iArr16[i42] = abstractC0283bUUU16.kj(i43 + iBj13);
                i42 = (i42 & 1) + (i42 | 1);
            }
            jSONObject.put(str2, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr16, 0, i42))));
            short sUU8 = (short) (ZK.UU() ^ 32738);
            int[] iArr17 = new int["u{si".length()];
            Xr xr17 = new Xr("u{si");
            int i46 = 0;
            while (xr17.zm()) {
                int iHm17 = xr17.hm();
                AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                int iBj14 = abstractC0283bUUU17.bj(iHm17);
                int i47 = ((~i46) & sUU8) | ((~sUU8) & i46);
                iArr17[i46] = abstractC0283bUUU17.kj((i47 & iBj14) + (i47 | iBj14));
                i46 = (i46 & 1) + (i46 | 1);
            }
            jSONObject.put(new String(iArr17, 0, i46), string);
        } catch (IllegalArgumentException e) {
            LOG.e(strBU, e.getMessage(), e);
        } catch (JSONException e2) {
            LOG.e(strBU, e2.getMessage(), e2);
        } catch (Exception e3) {
            LOG.e(strBU, e3.getMessage(), e3);
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x023b A[PHI: r12
  0x023b: PHI (r12v5 android.database.Cursor) = (r12v3 android.database.Cursor), (r12v4 android.database.Cursor), (r12v6 android.database.Cursor) binds: [B:71:0x0230, B:75:0x0239, B:65:0x021f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONObject photoQuery(android.database.Cursor r20, java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.contacts.ContactAccessorSdk5.photoQuery(android.database.Cursor, java.lang.String):org.json.JSONObject");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    private JSONObject populateContact(JSONObject jSONObject, JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4, JSONArray jSONArray5, JSONArray jSONArray6, JSONArray jSONArray7) throws JSONException {
        try {
            if (jSONArray.length() > 0) {
                jSONObject.put(Lq.xU("\u0014_&\u0004\b0Q\u0010n\u0003\u0007(|", (short) (KK.UU() ^ (-19931))), jSONArray);
            }
            if (jSONArray2.length() > 0) {
                int iUU = C0478xe.UU();
                short s = (short) ((iUU | (-14831)) & ((~iUU) | (~(-14831))));
                short sUU = (short) (C0478xe.UU() ^ (-5137));
                int[] iArr = new int["yo\u0019O\u0007)$@b".length()];
                Xr xr = new Xr("yo\u0019O\u0007)$@b");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = C0495yd.UU[i % C0495yd.UU.length];
                    int i2 = i * sUU;
                    int i3 = s;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                    iArr[i] = abstractC0283bUUU.kj(iBj - (s2 ^ i2));
                    i++;
                }
                jSONObject.put(new String(iArr, 0, i), jSONArray2);
            }
            if (jSONArray3.length() > 0) {
                jSONObject.put(C0470xS.UU("E>FF>(PI?CQS", (short) (ZK.UU() ^ 12851)), jSONArray3);
            }
            if (jSONArray4.length() > 0) {
                int iUU2 = Bf.UU();
                short s3 = (short) ((iUU2 | (-15292)) & ((~iUU2) | (~(-15292))));
                int iUU3 = Bf.UU();
                jSONObject.put(ServiceConnectionC0361kT.XU("ZcXaem", s3, (short) (((~(-1983)) & iUU3) | ((~iUU3) & (-1983)))), jSONArray4);
            }
            if (jSONArray5.length() > 0) {
                int iUU4 = C0478xe.UU();
                short s4 = (short) ((iUU4 | (-27996)) & ((~iUU4) | (~(-27996))));
                int iUU5 = C0478xe.UU();
                jSONObject.put(TL.JU("\u001c\u001d\u0016", s4, (short) ((iUU5 | (-2143)) & ((~iUU5) | (~(-2143))))), jSONArray5);
            }
            if (jSONArray6.length() > 0) {
                int iUU6 = KK.UU();
                short s5 = (short) (((~(-9502)) & iUU6) | ((~iUU6) & (-9502)));
                int[] iArr2 = new int["rEMp".length()];
                Xr xr2 = new Xr("rEMp");
                int i5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s6 = C0495yd.UU[i5 % C0495yd.UU.length];
                    short s7 = s5;
                    int i6 = i5;
                    while (i6 != 0) {
                        int i7 = s7 ^ i6;
                        i6 = (s7 & i6) << 1;
                        s7 = i7 == true ? 1 : 0;
                    }
                    iArr2[i5] = abstractC0283bUUU2.kj(iBj2 - (s6 ^ s7));
                    i5++;
                }
                jSONObject.put(new String(iArr2, 0, i5), jSONArray6);
            }
            if (jSONArray7.length() > 0) {
                jSONObject.put(ServiceConnectionC0361kT.gU("\t\u007f\u0006\n\u0004\u0007", (short) (ZK.UU() ^ 18087)), jSONArray7);
            }
        } catch (JSONException e) {
            int iUU7 = GZ.UU();
            short s8 = (short) (((~26696) & iUU7) | ((~iUU7) & 26696));
            int[] iArr3 = new int["3^\\aMN^\\)JIJWVQS".length()];
            Xr xr3 = new Xr("3^\\aMN^\\)JIJWVQS");
            short s9 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                short s10 = s8;
                int i8 = s8;
                while (i8 != 0) {
                    int i9 = s10 ^ i8;
                    i8 = (s10 & i8) << 1;
                    s10 = i9 == true ? 1 : 0;
                }
                iArr3[s9] = abstractC0283bUUU3.kj(s10 + s9 + iBj3);
                s9 = (s9 & 1) + (s9 | 1);
            }
            LOG.e(new String(iArr3, 0, s9), e.getMessage(), e);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0dcd  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0f23  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x11cd  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x13b8  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x167d  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x16b1  */
    /* JADX WARN: Type inference failed for: r0v1005, types: [int] */
    /* JADX WARN: Type inference failed for: r0v1012, types: [int] */
    /* JADX WARN: Type inference failed for: r0v158, types: [int] */
    /* JADX WARN: Type inference failed for: r0v198, types: [int] */
    /* JADX WARN: Type inference failed for: r0v764, types: [int] */
    /* JADX WARN: Type inference failed for: r0v847, types: [int] */
    /* JADX WARN: Type inference failed for: r0v93, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v934, types: [int] */
    /* JADX WARN: Type inference failed for: r0v960, types: [int] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONArray populateContactArray(int r50, java.util.HashMap<java.lang.String, java.lang.Boolean> r51, android.database.Cursor r52) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 6530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.contacts.ContactAccessorSdk5.populateContactArray(int, java.util.HashMap, android.database.Cursor):org.json.JSONArray");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v103, types: [int] */
    /* JADX WARN: Type inference failed for: r0v74, types: [int] */
    /* JADX WARN: Type inference failed for: r0v90, types: [int] */
    private JSONObject websiteQuery(Cursor cursor) throws JSONException {
        int iUU = C0333iU.UU();
        short s = (short) (((~9728) & iUU) | ((~iUU) & 9728));
        int[] iArr = new int["c\u0011\u0011\u0018\u0006\t\u001b\u001bi\r\u000e\u0011 !\u001e\"".length()];
        Xr xr = new Xr("c\u0011\u0011\u0018\u0006\t\u001b\u001bi\r\u000e\u0011 !\u001e\"");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - i2);
            i++;
        }
        String str = new String(iArr, 0, i);
        JSONObject jSONObject = new JSONObject();
        int iUU2 = C0478xe.UU();
        short s2 = (short) ((iUU2 | (-7540)) & ((~iUU2) | (~(-7540))));
        int iUU3 = C0478xe.UU();
        short s3 = (short) (((~(-13348)) & iUU3) | ((~iUU3) & (-13348)));
        int[] iArr2 = new int["=\u000e\bap".length()];
        Xr xr2 = new Xr("=\u000e\bap");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
            short s6 = s2;
            int i5 = s2;
            while (i5 != 0) {
                int i6 = s6 ^ i5;
                i5 = (s6 & i5) << 1;
                s6 = i6 == true ? 1 : 0;
            }
            int i7 = s4 * s3;
            while (i7 != 0) {
                int i8 = s6 ^ i7;
                i7 = (s6 & i7) << 1;
                s6 = i8 == true ? 1 : 0;
            }
            iArr2[s4] = abstractC0283bUUU2.kj((s5 ^ s6) + iBj2);
            s4 = (s4 & 1) + (s4 | 1);
        }
        try {
            int i9 = cursor.getInt(cursor.getColumnIndexOrThrow(new String(iArr2, 0, s4)));
            int iUU4 = GZ.UU();
            String string = cursor.getString(cursor.getColumnIndexOrThrow(uq.vU("\u0010\u000e\u001e\fb", (short) (((~3689) & iUU4) | ((~iUU4) & 3689)))));
            if (i9 != 0) {
                string = getContactType(i9);
            }
            int iUU5 = C0478xe.UU();
            short s7 = (short) (((~(-6869)) & iUU5) | ((~iUU5) & (-6869)));
            int iUU6 = C0478xe.UU();
            short s8 = (short) ((iUU6 | (-32424)) & ((~iUU6) | (~(-32424))));
            int[] iArr3 = new int["]\"".length()];
            Xr xr3 = new Xr("]\"");
            short s9 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i10 = s9 * s8;
                iArr3[s9] = abstractC0283bUUU3.kj(iBj3 - (((~s7) & i10) | ((~i10) & s7)));
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = s9 ^ i11;
                    i11 = (s9 & i11) << 1;
                    s9 = i12 == true ? 1 : 0;
                }
            }
            String str2 = new String(iArr3, 0, s9);
            short sUU = (short) (GZ.UU() ^ 32560);
            int iUU7 = GZ.UU();
            short s10 = (short) (((~9408) & iUU7) | ((~iUU7) & 9408));
            int[] iArr4 = new int["0;7".length()];
            Xr xr4 = new Xr("0;7");
            short s11 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                iArr4[s11] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - (sUU + s11)) - s10);
                s11 = (s11 & 1) + (s11 | 1);
            }
            jSONObject.put(str2, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr4, 0, s11))));
            int iUU8 = Xe.UU();
            jSONObject.put(QS.PU("\u0014\u0015\u0007\u0007", (short) (((~(-30494)) & iUU8) | ((~iUU8) & (-30494)))), false);
            short sUU2 = (short) (qd.UU() ^ (-17428));
            int[] iArr5 = new int["AS\u0013=W".length()];
            Xr xr5 = new Xr("AS\u0013=W");
            int i13 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                int i14 = (sUU2 & sUU2) + (sUU2 | sUU2);
                int i15 = C0495yd.UU[i13 % C0495yd.UU.length] ^ ((i14 & i13) + (i14 | i13));
                while (iBj4 != 0) {
                    int i16 = i15 ^ iBj4;
                    iBj4 = (i15 & iBj4) << 1;
                    i15 = i16;
                }
                iArr5[i13] = abstractC0283bUUU5.kj(i15);
                int i17 = 1;
                while (i17 != 0) {
                    int i18 = i13 ^ i17;
                    i17 = (i13 & i17) << 1;
                    i13 = i18;
                }
            }
            String str3 = new String(iArr5, 0, i13);
            int iUU9 = GZ.UU();
            short s12 = (short) (((~11170) & iUU9) | ((~iUU9) & 11170));
            int iUU10 = GZ.UU();
            short s13 = (short) (((~7890) & iUU10) | ((~iUU10) & 7890));
            int[] iArr6 = new int["\u0013$EVF".length()];
            Xr xr6 = new Xr("\u0013$EVF");
            short s14 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                iArr6[s14] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - (C0495yd.UU[s14 % C0495yd.UU.length] ^ ((s14 * s13) + s12)));
                s14 = (s14 & 1) + (s14 | 1);
            }
            jSONObject.put(str3, cursor.getString(cursor.getColumnIndexOrThrow(new String(iArr6, 0, s14))));
            jSONObject.put(C0470xS.UU("KQI?", (short) (qd.UU() ^ (-20722))), string);
        } catch (IllegalArgumentException e) {
            LOG.e(str, e.getMessage(), e);
        } catch (JSONException e2) {
            LOG.e(str, e2.getMessage(), e2);
        }
        return jSONObject;
    }

    @Override // org.apache.cordova.contacts.ContactAccessor
    public JSONObject getContactById(String str) throws JSONException {
        return getContactById(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [int] */
    @Override // org.apache.cordova.contacts.ContactAccessor
    public JSONObject getContactById(String str, JSONArray jSONArray) throws JSONException {
        ContentResolver contentResolver = this.mApp.getActivity().getContentResolver();
        Uri uri = ContactsContract.Data.CONTENT_URI;
        String[] strArr = {str};
        int iUU = C0333iU.UU();
        String strXU = ServiceConnectionC0361kT.XU("^NeNS``gUXjVa]\u001a<O@", (short) ((iUU | 1606) & ((~iUU) | (~1606))), (short) (C0333iU.UU() ^ 27145));
        int iUU2 = GZ.UU();
        short s = (short) (((~10587) & iUU2) | ((~iUU2) & 10587));
        int iUU3 = GZ.UU();
        short s2 = (short) (((~590) & iUU3) | ((~iUU3) & 590));
        int[] iArr = new int["Zus\u0004\u0014H/\u0005Z\u0004\"4'm\u0015ZE\u0011Y".length()];
        Xr xr = new Xr("Zus\u0004\u0014H/\u0005Z\u0004\"4'm\u0015ZE\u0011Y");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = i * s2;
            int i3 = ((~s) & i2) | ((~i2) & s);
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(i3);
            i++;
        }
        Cursor cursorQuery = contentResolver.query(uri, null, new String(iArr, 0, i), strArr, strXU);
        JSONObject jSONObject = new JSONObject();
        int iUU4 = GZ.UU();
        short s3 = (short) ((iUU4 | 26601) & ((~iUU4) | (~26601)));
        int[] iArr2 = new int["b;We7L/\nQ\n\u0013-l".length()];
        Xr xr2 = new Xr("b;We7L/\nQ\n\u0013-l");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
            int i5 = (s3 & s4) + (s3 | s4);
            iArr2[s4] = abstractC0283bUUU2.kj(iBj2 - ((s5 | i5) & ((~s5) | (~i5))));
            s4 = (s4 & 1) + (s4 | 1);
        }
        JSONArray jSONArrayPopulateContactArray = populateContactArray(1, buildPopulationSet(jSONObject.put(new String(iArr2, 0, s4), jSONArray)), cursorQuery);
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        if (jSONArrayPopulateContactArray.length() == 1) {
            return jSONArrayPopulateContactArray.getJSONObject(0);
        }
        return null;
    }

    @Override // org.apache.cordova.contacts.ContactAccessor
    public boolean remove(String str) {
        int iDelete;
        ContentResolver contentResolver = this.mApp.getActivity().getContentResolver();
        Uri uri = ContactsContract.Contacts.CONTENT_URI;
        String[] strArr = {str};
        int iUU = GZ.UU();
        short s = (short) ((iUU | 9841) & ((~iUU) | (~9841)));
        int[] iArr = new int["KTN\t%\u0007%".length()];
        Xr xr = new Xr("KTN\t%\u0007%");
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
            iArr[i] = abstractC0283bUUU.kj((s2 & iBj) + (s2 | iBj));
            i = (i & 1) + (i | 1);
        }
        Cursor cursorQuery = contentResolver.query(uri, null, new String(iArr, 0, i), strArr, null);
        if (cursorQuery.getCount() == 1) {
            cursorQuery.moveToFirst();
            int iUU2 = Xe.UU();
            short s3 = (short) (((~(-29659)) & iUU2) | ((~iUU2) & (-29659)));
            int[] iArr2 = new int["HJIDMG".length()];
            Xr xr2 = new Xr("HJIDMG");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i5 = s3 + s3 + i4;
                iArr2[i4] = abstractC0283bUUU2.kj((i5 & iBj2) + (i5 | iBj2));
                i4++;
            }
            iDelete = this.mApp.getActivity().getContentResolver().delete(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_LOOKUP_URI, cursorQuery.getString(cursorQuery.getColumnIndex(new String(iArr2, 0, i4)))), null, null);
        } else {
            short sUU = (short) (qd.UU() ^ (-29204));
            int[] iArr3 = new int["\r:6='*88\u0003&#&12+/".length()];
            Xr xr3 = new Xr("\r:6='*88\u0003&#&12+/");
            int i6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[i6] = abstractC0283bUUU3.kj((((~i6) & sUU) | ((~sUU) & i6)) + abstractC0283bUUU3.bj(iHm3));
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = i6 ^ i7;
                    i7 = (i6 & i7) << 1;
                    i6 = i8;
                }
            }
            String str2 = new String(iArr3, 0, i6);
            int iUU3 = GZ.UU();
            short s4 = (short) ((iUU3 | 29597) & ((~iUU3) | (~29597)));
            int iUU4 = GZ.UU();
            short s5 = (short) (((~15566) & iUU4) | ((~iUU4) & 15566));
            int[] iArr4 = new int["l\u0018\u001d\u0013\nD\u0012\u0012\u0016@\u0006\b\f\u0001;}\t\u0007\fwx\t3\nz\u0005w.VP".length()];
            Xr xr4 = new Xr("l\u0018\u001d\u0013\nD\u0012\u0012\u0016@\u0006\b\f\u0001;}\t\u0007\fwx\t3\nz\u0005w.VP");
            int i9 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                int i10 = (s4 & i9) + (s4 | i9);
                while (iBj3 != 0) {
                    int i11 = i10 ^ iBj3;
                    iBj3 = (i10 & iBj3) << 1;
                    i10 = i11;
                }
                iArr4[i9] = abstractC0283bUUU4.kj(i10 - s5);
                i9++;
            }
            LOG.d(str2, new String(iArr4, 0, i9));
            iDelete = 0;
        }
        return iDelete > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v183, types: [int] */
    /* JADX WARN: Type inference failed for: r0v194, types: [int] */
    /* JADX WARN: Type inference failed for: r0v266, types: [int] */
    /* JADX WARN: Type inference failed for: r0v742, types: [int] */
    /* JADX WARN: Type inference failed for: r0v766, types: [int] */
    /* JADX WARN: Type inference failed for: r0v775, types: [int] */
    /* JADX WARN: Type inference failed for: r0v846, types: [int] */
    /* JADX WARN: Type inference failed for: r0v965, types: [int] */
    /* JADX WARN: Type inference failed for: r0v985, types: [int] */
    @Override // org.apache.cordova.contacts.ContactAccessor
    public String save(JSONObject jSONObject) throws JSONException, IOException, RemoteException, OperationApplicationException {
        String str;
        String str2;
        String str3;
        Account[] accounts = AccountManager.get(this.mApp.getActivity()).getAccounts();
        int i = 0;
        if (accounts.length == 1) {
            str = accounts[0].name;
            str2 = accounts[0].type;
        } else {
            str = null;
            if (accounts.length > 1) {
                int length = accounts.length;
                int i2 = 0;
                while (true) {
                    short sUU = (short) (GZ.UU() ^ 23135);
                    int[] iArr = new int["KI_NL~QOSQ".length()];
                    Xr xr = new Xr("KI_NL~QOSQ");
                    int i3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int i4 = sUU + sUU + sUU;
                        iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i4 & i3) + (i4 | i3)));
                        i3 = (i3 & 1) + (i3 | 1);
                    }
                    str3 = new String(iArr, 0, i3);
                    if (i2 >= length) {
                        str2 = null;
                        break;
                    }
                    Account account = accounts[i2];
                    String str4 = account.type;
                    int iUU = ZK.UU();
                    short s = (short) (((~32310) & iUU) | ((~iUU) & 32310));
                    int iUU2 = ZK.UU();
                    short s2 = (short) (((~14474) & iUU2) | ((~iUU2) & 14474));
                    int[] iArr2 = new int["RM^".length()];
                    Xr xr2 = new Xr("RM^");
                    int i5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj = abstractC0283bUUU2.bj(iHm2);
                        short s3 = s;
                        int i6 = i5;
                        while (i6 != 0) {
                            int i7 = s3 ^ i6;
                            i6 = (s3 & i6) << 1;
                            s3 = i7 == true ? 1 : 0;
                        }
                        iArr2[i5] = abstractC0283bUUU2.kj(s3 + iBj + s2);
                        i5 = (i5 & 1) + (i5 | 1);
                    }
                    if (str4.contains(new String(iArr2, 0, i5)) && account.name.matches(str3)) {
                        str = account.name;
                        str2 = account.type;
                        break;
                    }
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i2 ^ i8;
                        i8 = (i2 & i8) << 1;
                        i2 = i9;
                    }
                }
                if (str == null) {
                    int length2 = accounts.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            break;
                        }
                        Account account2 = accounts[i10];
                        if (account2.type.contains(C0470xS.bU("Zgf(bkleke", (short) (qd.UU() ^ (-5840)))) && account2.name.matches(str3)) {
                            str = account2.name;
                            str2 = account2.type;
                            break;
                        }
                        int i11 = 1;
                        while (i11 != 0) {
                            int i12 = i10 ^ i11;
                            i11 = (i10 & i11) << 1;
                            i10 = i12;
                        }
                    }
                }
                if (str == null) {
                    int length3 = accounts.length;
                    while (true) {
                        if (i >= length3) {
                            break;
                        }
                        Account account3 = accounts[i];
                        if (account3.name.matches(str3)) {
                            str = account3.name;
                            str2 = account3.type;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                str2 = null;
                str = null;
            }
        }
        String jsonString = getJsonString(jSONObject, XW.jU("\u001dG", (short) (qd.UU() ^ (-2644)), (short) (qd.UU() ^ (-21179))));
        if (jsonString != null) {
            return modifyContact(jsonString, jSONObject, str2, str);
        }
        int iUU3 = Bf.UU();
        short s4 = (short) (((~(-32399)) & iUU3) | ((~iUU3) & (-32399)));
        int[] iArr3 = new int[":gjbW\u0014_ac\u0010TS_\fNWHQQY".length()];
        Xr xr3 = new Xr(":gjbW\u0014_ac\u0010TS_\fNWHQQY");
        int i13 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i13] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s4 | i13) & ((~s4) | (~i13))));
            i13++;
        }
        String str5 = new String(iArr3, 0, i13);
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
        int iUU4 = Xe.UU();
        short s5 = (short) ((iUU4 | (-25752)) & ((~iUU4) | (~(-25752))));
        int iUU5 = Xe.UU();
        short s6 = (short) (((~(-21685)) & iUU5) | ((~iUU5) & (-21685)));
        int[] iArr4 = new int["Ng+N\b8a\bHl\u001f3".length()];
        Xr xr4 = new Xr("Ng+N\b8a\bHl\u001f3");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4);
            int i14 = s7 * s6;
            iArr4[s7] = abstractC0283bUUU4.kj(iBj2 - ((i14 | s5) & ((~i14) | (~s5))));
            int i15 = 1;
            while (i15 != 0) {
                int i16 = s7 ^ i15;
                i15 = (s7 & i15) << 1;
                s7 = i16 == true ? 1 : 0;
            }
        }
        ContentProviderOperation.Builder builderWithValue = builderNewInsert.withValue(new String(iArr4, 0, s7), str2);
        short sUU2 = (short) (qd.UU() ^ (-26264));
        short sUU3 = (short) (qd.UU() ^ (-2790));
        int[] iArr5 = new int["BEFSZT[GWKXQ".length()];
        Xr xr5 = new Xr("BEFSZT[GWKXQ");
        short s8 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[s8] = abstractC0283bUUU5.kj((abstractC0283bUUU5.bj(iHm5) - (sUU2 + s8)) - sUU3);
            s8 = (s8 & 1) + (s8 | 1);
        }
        arrayList.add(builderWithValue.withValue(new String(iArr5, 0, s8), str).build());
        int iUU6 = ZK.UU();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(QS.PU("pbmd", (short) (((~10009) & iUU6) | ((~iUU6) & 10009))));
        int iUU7 = KK.UU();
        String jsonString2 = getJsonString(jSONObject, Lq.xU("h%Qj/hh\u0006k\b\u0016", (short) (((~(-22757)) & iUU7) | ((~iUU7) & (-22757)))));
        int iUU8 = GZ.UU();
        short s9 = (short) (((~20605) & iUU8) | ((~iUU8) & 20605));
        int iUU9 = GZ.UU();
        short s10 = (short) ((iUU9 | 14034) & ((~iUU9) | (~14034)));
        int[] iArr6 = new int["\u000fd)O\u0002".length()];
        Xr xr6 = new Xr("\u000fd)O\u0002");
        short s11 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj3 = abstractC0283bUUU6.bj(iHm6);
            short s12 = C0495yd.UU[s11 % C0495yd.UU.length];
            int i17 = s11 * s10;
            int i18 = (i17 & s9) + (i17 | s9);
            iArr6[s11] = abstractC0283bUUU6.kj(iBj3 - (((~i18) & s12) | ((~s12) & i18)));
            int i19 = 1;
            while (i19 != 0) {
                int i20 = s11 ^ i19;
                i19 = (s11 & i19) << 1;
                s11 = i20 == true ? 1 : 0;
            }
        }
        String str6 = new String(iArr6, 0, s11);
        short sUU4 = (short) (C0478xe.UU() ^ (-11591));
        int[] iArr7 = new int["LJ^L\u001d".length()];
        Xr xr7 = new Xr("LJ^L\u001d");
        short s13 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            iArr7[s13] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - (sUU4 + s13));
            int i21 = 1;
            while (i21 != 0) {
                int i22 = s13 ^ i21;
                i21 = (s13 & i21) << 1;
                s13 = i22 == true ? 1 : 0;
            }
        }
        String str7 = new String(iArr7, 0, s13);
        int iUU10 = C0478xe.UU();
        short s14 = (short) ((iUU10 | (-32356)) & ((~iUU10) | (~(-32356))));
        int iUU11 = C0478xe.UU();
        String strXU = ServiceConnectionC0361kT.XU("\u0011\u000e\u0013\f\u001c\"\u001a\u0010", s14, (short) (((~(-22355)) & iUU11) | ((~iUU11) & (-22355))));
        short sUU5 = (short) (Bf.UU() ^ (-23775));
        int iUU12 = Bf.UU();
        short s15 = (short) ((iUU12 | (-7985)) & ((~iUU12) | (~(-7985))));
        int[] iArr8 = new int["\u000fjm>OD0\u001f\u0019\u0004\u0002YlT".length()];
        Xr xr8 = new Xr("\u000fjm>OD0\u001f\u0019\u0004\u0002YlT");
        short s16 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj4 = abstractC0283bUUU8.bj(iHm8);
            int i23 = (s16 * s15) ^ sUU5;
            while (iBj4 != 0) {
                int i24 = i23 ^ iBj4;
                iBj4 = (i23 & iBj4) << 1;
                i23 = i24;
            }
            iArr8[s16] = abstractC0283bUUU8.kj(i23);
            s16 = (s16 & 1) + (s16 | 1);
        }
        String str8 = new String(iArr8, 0, s16);
        int iUU13 = Xe.UU();
        short s17 = (short) (((~(-25788)) & iUU13) | ((~iUU13) & (-25788)));
        int[] iArr9 = new int["LJ\u0015\u0006\u0011Mt* 5-zYe;\u001f".length()];
        Xr xr9 = new Xr("LJ\u0015\u0006\u0011Mt* 5-zYe;\u001f");
        int i25 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj5 = abstractC0283bUUU9.bj(iHm9);
            short s18 = C0495yd.UU[i25 % C0495yd.UU.length];
            short s19 = s17;
            int i26 = i25;
            while (i26 != 0) {
                int i27 = s19 ^ i26;
                i26 = (s19 & i26) << 1;
                s19 = i27 == true ? 1 : 0;
            }
            iArr9[i25] = abstractC0283bUUU9.kj(iBj5 - (((~s19) & s18) | ((~s18) & s19)));
            i25++;
        }
        String str9 = new String(iArr9, 0, i25);
        if (jsonString2 == null && jSONObjectOptJSONObject == null) {
            LOG.d(str9, ServiceConnectionC0361kT.gU("\u001aFJ=st@2=4ol-9.hi+/84/#:\u000e +\"]Z*+''\u001b'(\u001c\u0017$O\u0010 \u0012K\u0010\u0017\u0019\u001c ", (short) (Bf.UU() ^ (-32198))));
        } else {
            ContentProviderOperation.Builder builderWithValueBackReference = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(str8, 0);
            int iUU14 = qd.UU();
            short s20 = (short) (((~(-14833)) & iUU14) | ((~iUU14) & (-14833)));
            int[] iArr10 = new int["*!\u0016^\u0011\u001d\u0012\u001f\u001b\u0014\u000eV\u000b\u001c\u0018\u0018\u0013\u0015O\n\u0014\u0004\u000bK\n{\u0007}".length()];
            Xr xr10 = new Xr("*!\u0016^\u0011\u001d\u0012\u001f\u001b\u0014\u000eV\u000b\u001c\u0018\u0018\u0013\u0015O\n\u0014\u0004\u000bK\n{\u0007}");
            int i28 = 0;
            while (xr10.zm()) {
                int iHm10 = xr10.hm();
                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                int iBj6 = abstractC0283bUUU10.bj(iHm10);
                s20 = s20;
                int i29 = (s20 & s20) + (s20 | s20);
                int i30 = i28;
                while (i30 != 0) {
                    int i31 = i29 ^ i30;
                    i30 = (i29 & i30) << 1;
                    i29 = i31;
                }
                while (iBj6 != 0) {
                    int i32 = i29 ^ iBj6;
                    iBj6 = (i29 & iBj6) << 1;
                    i29 = i32;
                }
                iArr10[i28] = abstractC0283bUUU10.kj(i29);
                i28++;
            }
            ContentProviderOperation.Builder builderWithValue2 = builderWithValueBackReference.withValue(strXU, new String(iArr10, 0, i28)).withValue(str7, jsonString2);
            short sUU6 = (short) (KK.UU() ^ (-9567));
            int[] iArr11 = new int["*&/,,:\f 92".length()];
            Xr xr11 = new Xr("*&/,,:\f 92");
            short s21 = 0;
            while (xr11.zm()) {
                int iHm11 = xr11.hm();
                AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                int iBj7 = abstractC0283bUUU11.bj(iHm11);
                int i33 = sUU6 ^ s21;
                while (iBj7 != 0) {
                    int i34 = i33 ^ iBj7;
                    iBj7 = (i33 & iBj7) << 1;
                    i33 = i34;
                }
                iArr11[s21] = abstractC0283bUUU11.kj(i33);
                s21 = (s21 & 1) + (s21 | 1);
            }
            String jsonString3 = getJsonString(jSONObjectOptJSONObject, new String(iArr11, 0, s21));
            short sUU7 = (short) (ZK.UU() ^ 4062);
            int iUU15 = ZK.UU();
            ContentProviderOperation.Builder builderWithValue3 = builderWithValue2.withValue(C0290cX.uU("pl~j;", sUU7, (short) (((~24269) & iUU15) | ((~iUU15) & 24269))), jsonString3);
            int iUU16 = ZK.UU();
            ContentProviderOperation.Builder builderWithValue4 = builderWithValue3.withValue(C0388nq.GU("IEWC\u0016", (short) (Bf.UU() ^ (-28894)), (short) (Bf.UU() ^ (-3869))), getJsonString(jSONObjectOptJSONObject, C0470xS.kU("XUQR[U?S`Y", (short) ((iUU16 | 8520) & ((~iUU16) | (~8520))))));
            short sUU8 = (short) (C0478xe.UU() ^ (-17421));
            int[] iArr12 = new int["GJXHR3GTM".length()];
            Xr xr12 = new Xr("GJXHR3GTM");
            int i35 = 0;
            while (xr12.zm()) {
                int iHm12 = xr12.hm();
                AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                int iBj8 = abstractC0283bUUU12.bj(iHm12);
                short s22 = sUU8;
                int i36 = sUU8;
                while (i36 != 0) {
                    int i37 = s22 ^ i36;
                    i36 = (s22 & i36) << 1;
                    s22 = i37 == true ? 1 : 0;
                }
                int i38 = i35;
                while (i38 != 0) {
                    int i39 = s22 ^ i38;
                    i38 = (s22 & i38) << 1;
                    s22 = i39 == true ? 1 : 0;
                }
                iArr12[i35] = abstractC0283bUUU12.kj(iBj8 - s22);
                int i40 = 1;
                while (i40 != 0) {
                    int i41 = i35 ^ i40;
                    i40 = (i35 & i40) << 1;
                    i35 = i41;
                }
            }
            ContentProviderOperation.Builder builderWithValue5 = builderWithValue4.withValue(str6, getJsonString(jSONObjectOptJSONObject, new String(iArr12, 0, i35)));
            short sUU9 = (short) (KK.UU() ^ (-17885));
            int iUU17 = KK.UU();
            String jsonString4 = getJsonString(jSONObjectOptJSONObject, XW.jU("p5sAe)H\u001eJ4jD\u0006\u0012[", sUU9, (short) (((~(-5400)) & iUU17) | ((~iUU17) & (-5400)))));
            int iUU18 = C0478xe.UU();
            ContentProviderOperation.Builder builderWithValue6 = builderWithValue5.withValue(uq.vU("iewc=", (short) ((iUU18 | (-12684)) & ((~iUU18) | (~(-12684))))), jsonString4);
            int iUU19 = Bf.UU();
            short s23 = (short) ((iUU19 | (-8388)) & ((~iUU19) | (~(-8388))));
            int iUU20 = Bf.UU();
            short s24 = (short) ((iUU20 | (-21746)) & ((~iUU20) | (~(-21746))));
            int[] iArr13 = new int["g\f0Fv#E]\u0005\u0012i\u007f\u001dE\n".length()];
            Xr xr13 = new Xr("g\f0Fv#E]\u0005\u0012i\u007f\u001dE\n");
            short s25 = 0;
            while (xr13.zm()) {
                int iHm13 = xr13.hm();
                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                int iBj9 = abstractC0283bUUU13.bj(iHm13);
                int i42 = s25 * s24;
                iArr13[s25] = abstractC0283bUUU13.kj(iBj9 - ((i42 | s23) & ((~i42) | (~s23))));
                s25 = (s25 & 1) + (s25 | 1);
            }
            String jsonString5 = getJsonString(jSONObjectOptJSONObject, new String(iArr13, 0, s25));
            int iUU21 = C0333iU.UU();
            arrayList.add(builderWithValue6.withValue(C0368kv.BU("\u0015\u0013'\u0015j", (short) ((iUU21 | 32748) & ((~iUU21) | (~32748))), (short) (C0333iU.UU() ^ 20038)), jsonString5).build());
        }
        int iUU22 = qd.UU();
        short s26 = (short) ((iUU22 | (-22104)) & ((~iUU22) | (~(-22104))));
        int[] iArr14 = new int["&\u001d#!\u0017~%\u001c\u0010\u0012\u001e\u001e".length()];
        Xr xr14 = new Xr("&\u001d#!\u0017~%\u001c\u0010\u0012\u001e\u001e");
        int i43 = 0;
        while (xr14.zm()) {
            int iHm14 = xr14.hm();
            AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
            int iBj10 = abstractC0283bUUU14.bj(iHm14);
            int i44 = (s26 & s26) + (s26 | s26);
            int i45 = (i44 & s26) + (i44 | s26);
            int i46 = i43;
            while (i46 != 0) {
                int i47 = i45 ^ i46;
                i46 = (i45 & i46) << 1;
                i45 = i47;
            }
            iArr14[i43] = abstractC0283bUUU14.kj((i45 & iBj10) + (i45 | iBj10));
            i43 = (i43 & 1) + (i43 | 1);
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(new String(iArr14, 0, i43));
            if (jSONArray != null) {
                for (int i48 = 0; i48 < jSONArray.length(); i48 = (i48 & 1) + (i48 | 1)) {
                    if (!jSONArray.isNull(i48)) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray.get(i48);
                        ContentProviderOperation.Builder builderNewInsert2 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                        int iUU23 = C0478xe.UU();
                        short s27 = (short) ((iUU23 | (-26898)) & ((~iUU23) | (~(-26898))));
                        int[] iArr15 = new int["\\\u0014}H5}\u001bKrct?w~".length()];
                        Xr xr15 = new Xr("\\\u0014}H5}\u001bKrct?w~");
                        int i49 = 0;
                        while (xr15.zm()) {
                            int iHm15 = xr15.hm();
                            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                            int iBj11 = abstractC0283bUUU15.bj(iHm15);
                            short s28 = C0495yd.UU[i49 % C0495yd.UU.length];
                            int i50 = s27 + s27;
                            int i51 = (i50 & i49) + (i50 | i49);
                            int i52 = (s28 | i51) & ((~s28) | (~i51));
                            while (iBj11 != 0) {
                                int i53 = i52 ^ iBj11;
                                iBj11 = (i52 & iBj11) << 1;
                                i52 = i53;
                            }
                            iArr15[i49] = abstractC0283bUUU15.kj(i52);
                            i49++;
                        }
                        ContentProviderOperation.Builder builderWithValueBackReference2 = builderNewInsert2.withValueBackReference(new String(iArr15, 0, i49), 0);
                        int iUU24 = qd.UU();
                        short s29 = (short) (((~(-4911)) & iUU24) | ((~iUU24) & (-4911)));
                        int iUU25 = qd.UU();
                        short s30 = (short) (((~(-24632)) & iUU25) | ((~iUU25) & (-24632)));
                        int[] iArr16 = new int["\u0001\u0002E\u0018Lf/&".length()];
                        Xr xr16 = new Xr("\u0001\u0002E\u0018Lf/&");
                        int i54 = 0;
                        while (xr16.zm()) {
                            int iHm16 = xr16.hm();
                            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                            int iBj12 = abstractC0283bUUU16.bj(iHm16);
                            short s31 = C0495yd.UU[i54 % C0495yd.UU.length];
                            int i55 = i54 * s30;
                            int i56 = s29;
                            while (i56 != 0) {
                                int i57 = i55 ^ i56;
                                i56 = (i55 & i56) << 1;
                                i55 = i57;
                            }
                            iArr16[i54] = abstractC0283bUUU16.kj(iBj12 - ((s31 | i55) & ((~s31) | (~i55))));
                            i54++;
                        }
                        String str10 = new String(iArr16, 0, i54);
                        short sUU10 = (short) (C0333iU.UU() ^ 27303);
                        int[] iArr17 = new int["}vm8lzq\u0001~yu@v\n\b\n\u0007\u000bG\u0004\u0010\u0002\u000bM\u0010\t\u0011\u0011\t\u0004\u001cX".length()];
                        Xr xr17 = new Xr("}vm8lzq\u0001~yu@v\n\b\n\u0007\u000bG\u0004\u0010\u0002\u000bM\u0010\t\u0011\u0011\t\u0004\u001cX");
                        int i58 = 0;
                        while (xr17.zm()) {
                            int iHm17 = xr17.hm();
                            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                            iArr17[i58] = abstractC0283bUUU17.kj(abstractC0283bUUU17.bj(iHm17) - (sUU10 + i58));
                            i58++;
                        }
                        ContentProviderOperation.Builder builderWithValue7 = builderWithValueBackReference2.withValue(str10, new String(iArr17, 0, i58));
                        short sUU11 = (short) (qd.UU() ^ (-22587));
                        int iUU26 = qd.UU();
                        short s32 = (short) ((iUU26 | (-18586)) & ((~iUU26) | (~(-18586))));
                        int[] iArr18 = new int["3\u001f+5&".length()];
                        Xr xr18 = new Xr("3\u001f+5&");
                        int i59 = 0;
                        while (xr18.zm()) {
                            int iHm18 = xr18.hm();
                            AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                            iArr18[i59] = abstractC0283bUUU18.kj((abstractC0283bUUU18.bj(iHm18) - ((sUU11 & i59) + (sUU11 | i59))) + s32);
                            i59++;
                        }
                        String jsonString6 = getJsonString(jSONObject2, new String(iArr18, 0, i59));
                        int iUU27 = KK.UU();
                        short s33 = (short) (((~(-1889)) & iUU27) | ((~iUU27) & (-1889)));
                        int iUU28 = KK.UU();
                        short s34 = (short) ((iUU28 | (-15993)) & ((~iUU28) | (~(-15993))));
                        int[] iArr19 = new int["6V\u000f?4".length()];
                        Xr xr19 = new Xr("6V\u000f?4");
                        int i60 = 0;
                        while (xr19.zm()) {
                            int iHm19 = xr19.hm();
                            AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
                            int iBj13 = abstractC0283bUUU19.bj(iHm19);
                            int i61 = i60 * s34;
                            iArr19[i60] = abstractC0283bUUU19.kj((((~s33) & i61) | ((~i61) & s33)) + iBj13);
                            i60++;
                        }
                        ContentProviderOperation.Builder builderWithValue8 = builderWithValue7.withValue(new String(iArr19, 0, i60), jsonString6);
                        int iUU29 = qd.UU();
                        String strVU = C0520zr.VU("(U~\u0014", (short) ((iUU29 | (-12183)) & ((~iUU29) | (~(-12183)))));
                        Integer numValueOf = Integer.valueOf(getPhoneType(getJsonString(jSONObject2, strVU)));
                        short sUU12 = (short) (Xe.UU() ^ (-18313));
                        int[] iArr20 = new int[")%7#r".length()];
                        Xr xr20 = new Xr(")%7#r");
                        int i62 = 0;
                        while (xr20.zm()) {
                            int iHm20 = xr20.hm();
                            AbstractC0283bU abstractC0283bUUU20 = AbstractC0283bU.UU(iHm20);
                            int iBj14 = abstractC0283bUUU20.bj(iHm20);
                            short s35 = sUU12;
                            int i63 = i62;
                            while (i63 != 0) {
                                int i64 = s35 ^ i63;
                                i63 = (s35 & i63) << 1;
                                s35 = i64 == true ? 1 : 0;
                            }
                            iArr20[i62] = abstractC0283bUUU20.kj(s35 + iBj14);
                            i62++;
                        }
                        ContentProviderOperation.Builder builderWithValue9 = builderWithValue8.withValue(new String(iArr20, 0, i62), numValueOf);
                        int iUU30 = C0333iU.UU();
                        short s36 = (short) ((iUU30 | 21751) & ((~iUU30) | (~21751)));
                        int[] iArr21 = new int["\u001f\u001b-\u0019i".length()];
                        Xr xr21 = new Xr("\u001f\u001b-\u0019i");
                        int i65 = 0;
                        while (xr21.zm()) {
                            int iHm21 = xr21.hm();
                            AbstractC0283bU abstractC0283bUUU21 = AbstractC0283bU.UU(iHm21);
                            int i66 = s36 + s36;
                            iArr21[i65] = abstractC0283bUUU21.kj((i66 & i65) + (i66 | i65) + abstractC0283bUUU21.bj(iHm21));
                            i65 = (i65 & 1) + (i65 | 1);
                        }
                        arrayList.add(builderWithValue9.withValue(new String(iArr21, 0, i65), getJsonString(jSONObject2, strVU)).build());
                    }
                }
            }
        } catch (JSONException unused) {
            LOG.d(str9, C0300eb.QU("a\r\u0016\f~9\u000b\u000b\u000b5\u007f|\u00071\u0005{}{u/x~ymkw{", (short) (KK.UU() ^ (-21078))));
        }
        short sUU13 = (short) (Bf.UU() ^ (-4156));
        int iUU31 = Bf.UU();
        short s37 = (short) (((~(-15610)) & iUU31) | ((~iUU31) & (-15610)));
        int[] iArr22 = new int["lsfmou".length()];
        Xr xr22 = new Xr("lsfmou");
        short s38 = 0;
        while (xr22.zm()) {
            int iHm22 = xr22.hm();
            AbstractC0283bU abstractC0283bUUU22 = AbstractC0283bU.UU(iHm22);
            iArr22[s38] = abstractC0283bUUU22.kj(((sUU13 + s38) + abstractC0283bUUU22.bj(iHm22)) - s37);
            s38 = (s38 & 1) + (s38 | 1);
        }
        try {
            JSONArray jSONArray2 = jSONObject.getJSONArray(new String(iArr22, 0, s38));
            if (jSONArray2 != null) {
                for (int i67 = 0; i67 < jSONArray2.length(); i67++) {
                    JSONObject jSONObject3 = (JSONObject) jSONArray2.get(i67);
                    ContentProviderOperation.Builder builderWithValueBackReference3 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(C0470xS.kU("UE\\EJWW^LOaMXT", (short) (Xe.UU() ^ (-5977))), 0);
                    int iUU32 = C0333iU.UU();
                    String strGU = C0388nq.GU("947.<@6*", (short) ((iUU32 | 15540) & ((~iUU32) | (~15540))), (short) (C0333iU.UU() ^ 29777));
                    short sUU14 = (short) (ZK.UU() ^ 16862);
                    int[] iArr23 = new int["\u0004|s>r\u0001w\u0007\u0005\u007f{F|\u0010\u000e\u0010\r\u0011M\n\u0016\b\u0011S\u000b\u0014\t\u0012\u0016\n\"^".length()];
                    Xr xr23 = new Xr("\u0004|s>r\u0001w\u0007\u0005\u007f{F|\u0010\u000e\u0010\r\u0011M\n\u0016\b\u0011S\u000b\u0014\t\u0012\u0016\n\"^");
                    int i68 = 0;
                    while (xr23.zm()) {
                        int iHm23 = xr23.hm();
                        AbstractC0283bU abstractC0283bUUU23 = AbstractC0283bU.UU(iHm23);
                        int iBj15 = abstractC0283bUUU23.bj(iHm23);
                        short s39 = sUU14;
                        int i69 = sUU14;
                        while (i69 != 0) {
                            int i70 = s39 ^ i69;
                            i69 = (s39 & i69) << 1;
                            s39 = i70 == true ? 1 : 0;
                        }
                        int i71 = i68;
                        while (i71 != 0) {
                            int i72 = s39 ^ i71;
                            i71 = (s39 & i71) << 1;
                            s39 = i72 == true ? 1 : 0;
                        }
                        iArr23[i68] = abstractC0283bUUU23.kj(iBj15 - s39);
                        i68++;
                    }
                    ContentProviderOperation.Builder builderWithValue10 = builderWithValueBackReference3.withValue(strGU, new String(iArr23, 0, i68));
                    String jsonString7 = getJsonString(jSONObject3, XW.jU("M%\u0001b\t", (short) (Xe.UU() ^ (-26093)), (short) (Xe.UU() ^ (-5206))));
                    int iUU33 = Bf.UU();
                    short s40 = (short) ((iUU33 | (-28275)) & ((~iUU33) | (~(-28275))));
                    int[] iArr24 = new int["><L:\u000f".length()];
                    Xr xr24 = new Xr("><L:\u000f");
                    int i73 = 0;
                    while (xr24.zm()) {
                        int iHm24 = xr24.hm();
                        AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
                        iArr24[i73] = abstractC0283bUUU24.kj(abstractC0283bUUU24.bj(iHm24) - ((s40 | i73) & ((~s40) | (~i73))));
                        i73++;
                    }
                    ContentProviderOperation.Builder builderWithValue11 = builderWithValue10.withValue(new String(iArr24, 0, i73), jsonString7);
                    int iUU34 = C0333iU.UU();
                    String strQU = LK.qU("O\u0013\f\u0003", (short) (((~22517) & iUU34) | ((~iUU34) & 22517)), (short) (C0333iU.UU() ^ 27990));
                    Integer numValueOf2 = Integer.valueOf(getContactType(getJsonString(jSONObject3, strQU)));
                    int iUU35 = GZ.UU();
                    short s41 = (short) (((~696) & iUU35) | ((~iUU35) & 696));
                    short sUU15 = (short) (GZ.UU() ^ 30399);
                    int[] iArr25 = new int["\u0019\u0017+\u0019j".length()];
                    Xr xr25 = new Xr("\u0019\u0017+\u0019j");
                    short s42 = 0;
                    while (xr25.zm()) {
                        int iHm25 = xr25.hm();
                        AbstractC0283bU abstractC0283bUUU25 = AbstractC0283bU.UU(iHm25);
                        iArr25[s42] = abstractC0283bUUU25.kj((abstractC0283bUUU25.bj(iHm25) - (s41 + s42)) - sUU15);
                        int i74 = 1;
                        while (i74 != 0) {
                            int i75 = s42 ^ i74;
                            i74 = (s42 & i74) << 1;
                            s42 = i75 == true ? 1 : 0;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue12 = builderWithValue11.withValue(new String(iArr25, 0, s42), numValueOf2);
                    int iUU36 = C0478xe.UU();
                    short s43 = (short) (((~(-4288)) & iUU36) | ((~iUU36) & (-4288)));
                    int[] iArr26 = new int["\u0016\u0012$\u0010`".length()];
                    Xr xr26 = new Xr("\u0016\u0012$\u0010`");
                    int i76 = 0;
                    while (xr26.zm()) {
                        int iHm26 = xr26.hm();
                        AbstractC0283bU abstractC0283bUUU26 = AbstractC0283bU.UU(iHm26);
                        int iBj16 = abstractC0283bUUU26.bj(iHm26);
                        int i77 = (s43 & s43) + (s43 | s43) + s43 + i76;
                        iArr26[i76] = abstractC0283bUUU26.kj((i77 & iBj16) + (i77 | iBj16));
                        i76++;
                    }
                    arrayList.add(builderWithValue12.withValue(new String(iArr26, 0, i76), getJsonString(jSONObject3, strQU)).build());
                }
            }
        } catch (JSONException unused2) {
            LOG.d(str9, str5);
        }
        int iUU37 = Xe.UU();
        short s44 = (short) ((iUU37 | (-16151)) & ((~iUU37) | (~(-16151))));
        int[] iArr27 = new int["&p@4a-?r0".length()];
        Xr xr27 = new Xr("&p@4a-?r0");
        short s45 = 0;
        while (xr27.zm()) {
            int iHm27 = xr27.hm();
            AbstractC0283bU abstractC0283bUUU27 = AbstractC0283bU.UU(iHm27);
            int iBj17 = abstractC0283bUUU27.bj(iHm27);
            short s46 = C0495yd.UU[s45 % C0495yd.UU.length];
            short s47 = s44;
            int i78 = s44;
            while (i78 != 0) {
                int i79 = s47 ^ i78;
                i78 = (s47 & i78) << 1;
                s47 = i79 == true ? 1 : 0;
            }
            int i80 = s46 ^ (s47 + s45);
            iArr27[s45] = abstractC0283bUUU27.kj((i80 & iBj17) + (i80 | iBj17));
            s45 = (s45 & 1) + (s45 | 1);
        }
        try {
            JSONArray jSONArray3 = jSONObject.getJSONArray(new String(iArr27, 0, s45));
            if (jSONArray3 != null) {
                for (int i81 = 0; i81 < jSONArray3.length(); i81 = (i81 & 1) + (i81 | 1)) {
                    JSONObject jSONObject4 = (JSONObject) jSONArray3.get(i81);
                    ContentProviderOperation.Builder builderNewInsert3 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU38 = GZ.UU();
                    short s48 = (short) ((iUU38 | 32308) & ((~iUU38) | (~32308)));
                    int iUU39 = GZ.UU();
                    short s49 = (short) ((iUU39 | 23490) & ((~iUU39) | (~23490)));
                    int[] iArr28 = new int["\u001b\t\u001a\u000fFc0fL;\u007f\u0011\u0015\u0003".length()];
                    Xr xr28 = new Xr("\u001b\t\u001a\u000fFc0fL;\u007f\u0011\u0015\u0003");
                    short s50 = 0;
                    while (xr28.zm()) {
                        int iHm28 = xr28.hm();
                        AbstractC0283bU abstractC0283bUUU28 = AbstractC0283bU.UU(iHm28);
                        int iBj18 = abstractC0283bUUU28.bj(iHm28);
                        short s51 = C0495yd.UU[s50 % C0495yd.UU.length];
                        int i82 = s50 * s49;
                        int i83 = s48;
                        while (i83 != 0) {
                            int i84 = i82 ^ i83;
                            i83 = (i82 & i83) << 1;
                            i82 = i84;
                        }
                        iArr28[s50] = abstractC0283bUUU28.kj(iBj18 - (((~i82) & s51) | ((~s51) & i82)));
                        s50 = (s50 & 1) + (s50 | 1);
                    }
                    ContentProviderOperation.Builder builderWithValueBackReference4 = builderNewInsert3.withValueBackReference(new String(iArr28, 0, s50), 0);
                    String strUU = C0470xS.UU("/,1*:@8.", (short) (Bf.UU() ^ (-31410)));
                    int iUU40 = Xe.UU();
                    ContentProviderOperation.Builder builderWithValue13 = builderWithValueBackReference4.withValue(strUU, ServiceConnectionC0361kT.XU("\u0015\u000e\u0005O\u0004\u0012\t\u0018\u0016\u0011\rW\u000e!\u001f!\u001e\"^\u001b'\u0019\"d'',.\u001c(i\u001f#$3'67$<x", (short) ((iUU40 | (-17113)) & ((~iUU40) | (~(-17113)))), (short) (Xe.UU() ^ (-26822))));
                    int iUU41 = C0478xe.UU();
                    short s52 = (short) (((~(-23736)) & iUU41) | ((~iUU41) & (-23736)));
                    int iUU42 = C0478xe.UU();
                    short s53 = (short) (((~(-21862)) & iUU42) | ((~iUU42) & (-21862)));
                    int[] iArr29 = new int["Y\u0014}\n".length()];
                    Xr xr29 = new Xr("Y\u0014}\n");
                    short s54 = 0;
                    while (xr29.zm()) {
                        int iHm29 = xr29.hm();
                        AbstractC0283bU abstractC0283bUUU29 = AbstractC0283bU.UU(iHm29);
                        int iBj19 = abstractC0283bUUU29.bj(iHm29);
                        int i85 = s54 * s53;
                        int i86 = (i85 | s52) & ((~i85) | (~s52));
                        iArr29[s54] = abstractC0283bUUU29.kj((i86 & iBj19) + (i86 | iBj19));
                        int i87 = 1;
                        while (i87 != 0) {
                            int i88 = s54 ^ i87;
                            i87 = (s54 & i87) << 1;
                            s54 = i88 == true ? 1 : 0;
                        }
                    }
                    String str11 = new String(iArr29, 0, s54);
                    Integer numValueOf3 = Integer.valueOf(getAddressType(getJsonString(jSONObject4, str11)));
                    int iUU43 = qd.UU();
                    short s55 = (short) (((~(-5277)) & iUU43) | ((~iUU43) & (-5277)));
                    int[] iArr30 = new int["l\u0019*sd".length()];
                    Xr xr30 = new Xr("l\u0019*sd");
                    int i89 = 0;
                    while (xr30.zm()) {
                        int iHm30 = xr30.hm();
                        AbstractC0283bU abstractC0283bUUU30 = AbstractC0283bU.UU(iHm30);
                        int iBj20 = abstractC0283bUUU30.bj(iHm30);
                        short s56 = C0495yd.UU[i89 % C0495yd.UU.length];
                        short s57 = s55;
                        int i90 = i89;
                        while (i90 != 0) {
                            int i91 = s57 ^ i90;
                            i90 = (s57 & i90) << 1;
                            s57 = i91 == true ? 1 : 0;
                        }
                        iArr30[i89] = abstractC0283bUUU30.kj(iBj20 - (s56 ^ s57));
                        int i92 = 1;
                        while (i92 != 0) {
                            int i93 = i89 ^ i92;
                            i92 = (i89 & i92) << 1;
                            i89 = i93;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue14 = builderWithValue13.withValue(new String(iArr30, 0, i89), numValueOf3);
                    short sUU16 = (short) (C0333iU.UU() ^ 12419);
                    int[] iArr31 = new int["hprl_qp`^".length()];
                    Xr xr31 = new Xr("hprl_qp`^");
                    short s58 = 0;
                    while (xr31.zm()) {
                        int iHm31 = xr31.hm();
                        AbstractC0283bU abstractC0283bUUU31 = AbstractC0283bU.UU(iHm31);
                        int iBj21 = abstractC0283bUUU31.bj(iHm31);
                        int i94 = sUU16 + s58;
                        iArr31[s58] = abstractC0283bUUU31.kj((i94 & iBj21) + (i94 | iBj21));
                        s58 = (s58 & 1) + (s58 | 1);
                    }
                    String jsonString8 = getJsonString(jSONObject4, new String(iArr31, 0, s58));
                    int iUU44 = C0333iU.UU();
                    short s59 = (short) (((~5046) & iUU44) | ((~iUU44) & 5046));
                    int[] iArr32 = new int["\u001e\u001a,\u0018f".length()];
                    Xr xr32 = new Xr("\u001e\u001a,\u0018f");
                    int i95 = 0;
                    while (xr32.zm()) {
                        int iHm32 = xr32.hm();
                        AbstractC0283bU abstractC0283bUUU32 = AbstractC0283bU.UU(iHm32);
                        int iBj22 = abstractC0283bUUU32.bj(iHm32);
                        short s60 = s59;
                        int i96 = s59;
                        while (i96 != 0) {
                            int i97 = s60 ^ i96;
                            i96 = (s60 & i96) << 1;
                            s60 = i97 == true ? 1 : 0;
                        }
                        int i98 = s60 + i95;
                        iArr32[i95] = abstractC0283bUUU32.kj((i98 & iBj22) + (i98 | iBj22));
                        i95++;
                    }
                    ContentProviderOperation.Builder builderWithValue15 = builderWithValue14.withValue(new String(iArr32, 0, i95), jsonString8);
                    int iUU45 = KK.UU();
                    short s61 = (short) (((~(-22341)) & iUU45) | ((~iUU45) & (-22341)));
                    int[] iArr33 = new int["\u000b\r\f\u007fx\tVzs\u0003v\u0006~".length()];
                    Xr xr33 = new Xr("\u000b\r\f\u007fx\tVzs\u0003v\u0006~");
                    int i99 = 0;
                    while (xr33.zm()) {
                        int iHm33 = xr33.hm();
                        AbstractC0283bU abstractC0283bUUU33 = AbstractC0283bU.UU(iHm33);
                        iArr33[i99] = abstractC0283bUUU33.kj((((~i99) & s61) | ((~s61) & i99)) + abstractC0283bUUU33.bj(iHm33));
                        i99 = (i99 & 1) + (i99 | 1);
                    }
                    String jsonString9 = getJsonString(jSONObject4, new String(iArr33, 0, i99));
                    short sUU17 = (short) (Bf.UU() ^ (-27399));
                    short sUU18 = (short) (Bf.UU() ^ (-6982));
                    int[] iArr34 = new int["\u0004\u007f\u0012}O".length()];
                    Xr xr34 = new Xr("\u0004\u007f\u0012}O");
                    short s62 = 0;
                    while (xr34.zm()) {
                        int iHm34 = xr34.hm();
                        AbstractC0283bU abstractC0283bUUU34 = AbstractC0283bU.UU(iHm34);
                        int iBj23 = abstractC0283bUUU34.bj(iHm34);
                        int i100 = (sUU17 & s62) + (sUU17 | s62);
                        while (iBj23 != 0) {
                            int i101 = i100 ^ iBj23;
                            iBj23 = (i100 & iBj23) << 1;
                            i100 = i101;
                        }
                        iArr34[s62] = abstractC0283bUUU34.kj(i100 - sUU18);
                        int i102 = 1;
                        while (i102 != 0) {
                            int i103 = s62 ^ i102;
                            i102 = (s62 & i102) << 1;
                            s62 = i103 == true ? 1 : 0;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue16 = builderWithValue15.withValue(new String(iArr34, 0, s62), jsonString9);
                    int iUU46 = Bf.UU();
                    short s63 = (short) (((~(-8061)) & iUU46) | ((~iUU46) & (-8061)));
                    int[] iArr35 = new int["15*)53?E".length()];
                    Xr xr35 = new Xr("15*)53?E");
                    int i104 = 0;
                    while (xr35.zm()) {
                        int iHm35 = xr35.hm();
                        AbstractC0283bU abstractC0283bUUU35 = AbstractC0283bU.UU(iHm35);
                        int iBj24 = abstractC0283bUUU35.bj(iHm35);
                        s63 = s63;
                        int i105 = (s63 & s63) + (s63 | s63);
                        int i106 = s63;
                        while (i106 != 0) {
                            int i107 = i105 ^ i106;
                            i106 = (i105 & i106) << 1;
                            i105 = i107;
                        }
                        iArr35[i104] = abstractC0283bUUU35.kj(iBj24 - (i105 + i104));
                        i104 = (i104 & 1) + (i104 | 1);
                    }
                    String jsonString10 = getJsonString(jSONObject4, new String(iArr35, 0, i104));
                    int iUU47 = Bf.UU();
                    short s64 = (short) ((iUU47 | (-31026)) & ((~iUU47) | (~(-31026))));
                    int iUU48 = Bf.UU();
                    short s65 = (short) ((iUU48 | (-2801)) & ((~iUU48) | (~(-2801))));
                    int[] iArr36 = new int["\n\u0006\u0018\u0004X".length()];
                    Xr xr36 = new Xr("\n\u0006\u0018\u0004X");
                    int i108 = 0;
                    while (xr36.zm()) {
                        int iHm36 = xr36.hm();
                        AbstractC0283bU abstractC0283bUUU36 = AbstractC0283bU.UU(iHm36);
                        int iBj25 = abstractC0283bUUU36.bj(iHm36);
                        short s66 = s64;
                        int i109 = i108;
                        while (i109 != 0) {
                            int i110 = s66 ^ i109;
                            i109 = (s66 & i109) << 1;
                            s66 = i110 == true ? 1 : 0;
                        }
                        while (iBj25 != 0) {
                            int i111 = s66 ^ iBj25;
                            iBj25 = (s66 & iBj25) << 1;
                            s66 = i111 == true ? 1 : 0;
                        }
                        iArr36[i108] = abstractC0283bUUU36.kj((s66 & s65) + (s66 | s65));
                        i108++;
                    }
                    ContentProviderOperation.Builder builderWithValue17 = builderWithValue16.withValue(new String(iArr36, 0, i108), jsonString10);
                    int iUU49 = Xe.UU();
                    short s67 = (short) (((~(-23712)) & iUU49) | ((~iUU49) & (-23712)));
                    int[] iArr37 = new int["\u001b\u000f\u0012\u0015\u001c\u001c".length()];
                    Xr xr37 = new Xr("\u001b\u000f\u0012\u0015\u001c\u001c");
                    int i112 = 0;
                    while (xr37.zm()) {
                        int iHm37 = xr37.hm();
                        AbstractC0283bU abstractC0283bUUU37 = AbstractC0283bU.UU(iHm37);
                        s67 = s67;
                        int i113 = (s67 & s67) + (s67 | s67);
                        iArr37[i112] = abstractC0283bUUU37.kj(abstractC0283bUUU37.bj(iHm37) - ((i113 & i112) + (i113 | i112)));
                        i112 = (i112 & 1) + (i112 | 1);
                    }
                    String jsonString11 = getJsonString(jSONObject4, new String(iArr37, 0, i112));
                    int iUU50 = C0478xe.UU();
                    short s68 = (short) (((~(-31021)) & iUU50) | ((~iUU50) & (-31021)));
                    int iUU51 = C0478xe.UU();
                    ContentProviderOperation.Builder builderWithValue18 = builderWithValue17.withValue(XW.jU("9+w\u0007~", s68, (short) ((iUU51 | (-30307)) & ((~iUU51) | (~(-30307))))), jsonString11);
                    int iUU52 = Xe.UU();
                    String jsonString12 = getJsonString(jSONObject4, uq.vU("FFKM3?\u0017DBD", (short) ((iUU52 | (-19899)) & ((~iUU52) | (~(-19899))))));
                    int iUU53 = C0478xe.UU();
                    short s69 = (short) (((~(-1192)) & iUU53) | ((~iUU53) & (-1192)));
                    int iUU54 = C0478xe.UU();
                    ContentProviderOperation.Builder builderWithValue19 = builderWithValue18.withValue(LK.qU("?\u0001\u0011pE", s69, (short) ((iUU54 | (-31240)) & ((~iUU54) | (~(-31240))))), jsonString12);
                    int iUU55 = Xe.UU();
                    short s70 = (short) ((iUU55 | (-31030)) & ((~iUU55) | (~(-31030))));
                    int iUU56 = Xe.UU();
                    String jsonString13 = getJsonString(jSONObject4, C0368kv.BU("\u0004\u0011\u0018\u0012\u0019\u0018 ", s70, (short) (((~(-28478)) & iUU56) | ((~iUU56) & (-28478)))));
                    int iUU57 = C0333iU.UU();
                    short s71 = (short) (((~515) & iUU57) | ((~iUU57) & 515));
                    int[] iArr38 = new int["QM_K\u001a\u0018".length()];
                    Xr xr38 = new Xr("QM_K\u001a\u0018");
                    int i114 = 0;
                    while (xr38.zm()) {
                        int iHm38 = xr38.hm();
                        AbstractC0283bU abstractC0283bUUU38 = AbstractC0283bU.UU(iHm38);
                        int i115 = (s71 & s71) + (s71 | s71);
                        int i116 = (i115 & s71) + (i115 | s71);
                        iArr38[i114] = abstractC0283bUUU38.kj((i116 & i114) + (i116 | i114) + abstractC0283bUUU38.bj(iHm38));
                        i114 = (i114 & 1) + (i114 | 1);
                    }
                    arrayList.add(builderWithValue19.withValue(new String(iArr38, 0, i114), jsonString13).withValue(Lq.xU("X|@S\u007f", (short) (KK.UU() ^ (-30504))), getJsonString(jSONObject4, str11)).build());
                }
            }
        } catch (JSONException unused3) {
            int iUU58 = C0478xe.UU();
            short s72 = (short) ((iUU58 | (-29671)) & ((~iUU58) | (~(-29671))));
            int iUU59 = C0478xe.UU();
            short s73 = (short) ((iUU59 | (-4066)) & ((~iUU59) | (~(-4066))));
            int[] iArr39 = new int["x[&;RbK\\\u0005\u0017'(m\rtVfK\u0001O;Y<".length()];
            Xr xr39 = new Xr("x[&;RbK\\\u0005\u0017'(m\rtVfK\u0001O;Y<");
            int i117 = 0;
            while (xr39.zm()) {
                int iHm39 = xr39.hm();
                AbstractC0283bU abstractC0283bUUU39 = AbstractC0283bU.UU(iHm39);
                int iBj26 = abstractC0283bUUU39.bj(iHm39);
                short s74 = C0495yd.UU[i117 % C0495yd.UU.length];
                int i118 = i117 * s73;
                int i119 = (i118 & s72) + (i118 | s72);
                iArr39[i117] = abstractC0283bUUU39.kj(iBj26 - ((s74 | i119) & ((~s74) | (~i119))));
                i117++;
            }
            LOG.d(str9, new String(iArr39, 0, i117));
        }
        int iUU60 = KK.UU();
        short s75 = (short) ((iUU60 | (-12094)) & ((~iUU60) | (~(-12094))));
        int[] iArr40 = new int["\u0001\u0005zu\u0004\u007f\u0012y\u000e\u0004\u000b\u000b\u0011".length()];
        Xr xr40 = new Xr("\u0001\u0005zu\u0004\u007f\u0012y\u000e\u0004\u000b\u000b\u0011");
        int i120 = 0;
        while (xr40.zm()) {
            int iHm40 = xr40.hm();
            AbstractC0283bU abstractC0283bUUU40 = AbstractC0283bU.UU(iHm40);
            int iBj27 = abstractC0283bUUU40.bj(iHm40);
            short s76 = s75;
            int i121 = i120;
            while (i121 != 0) {
                int i122 = s76 ^ i121;
                i121 = (s76 & i121) << 1;
                s76 = i122 == true ? 1 : 0;
            }
            iArr40[i120] = abstractC0283bUUU40.kj(iBj27 - s76);
            i120 = (i120 & 1) + (i120 | 1);
        }
        try {
            JSONArray jSONArray4 = jSONObject.getJSONArray(new String(iArr40, 0, i120));
            if (jSONArray4 != null) {
                int i123 = 0;
                while (i123 < jSONArray4.length()) {
                    JSONObject jSONObject5 = (JSONObject) jSONArray4.get(i123);
                    ContentProviderOperation.Builder builderNewInsert4 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU61 = GZ.UU();
                    short s77 = (short) ((iUU61 | 22416) & ((~iUU61) | (~22416)));
                    int iUU62 = GZ.UU();
                    short s78 = (short) ((iUU62 | 10620) & ((~iUU62) | (~10620)));
                    int[] iArr41 = new int["\u000bz\u0012z\u007f\r\r\u0014\u0002\u0005\u0017\u0003\u000e\n".length()];
                    Xr xr41 = new Xr("\u000bz\u0012z\u007f\r\r\u0014\u0002\u0005\u0017\u0003\u000e\n");
                    short s79 = 0;
                    while (xr41.zm()) {
                        int iHm41 = xr41.hm();
                        AbstractC0283bU abstractC0283bUUU41 = AbstractC0283bU.UU(iHm41);
                        int iBj28 = abstractC0283bUUU41.bj(iHm41) - ((s77 & s79) + (s77 | s79));
                        int i124 = s78;
                        while (i124 != 0) {
                            int i125 = iBj28 ^ i124;
                            i124 = (iBj28 & i124) << 1;
                            iBj28 = i125;
                        }
                        iArr41[s79] = abstractC0283bUUU41.kj(iBj28);
                        int i126 = 1;
                        while (i126 != 0) {
                            int i127 = s79 ^ i126;
                            i126 = (s79 & i126) << 1;
                            s79 = i127 == true ? 1 : 0;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValueBackReference5 = builderNewInsert4.withValueBackReference(new String(iArr41, 0, s79), 0);
                    int iUU63 = Xe.UU();
                    short s80 = (short) ((iUU63 | (-15694)) & ((~iUU63) | (~(-15694))));
                    short sUU19 = (short) (Xe.UU() ^ (-9001));
                    int[] iArr42 = new int["HG\"X\u0002%\u0013\u000b".length()];
                    Xr xr42 = new Xr("HG\"X\u0002%\u0013\u000b");
                    int i128 = 0;
                    while (xr42.zm()) {
                        int iHm42 = xr42.hm();
                        AbstractC0283bU abstractC0283bUUU42 = AbstractC0283bU.UU(iHm42);
                        int iBj29 = abstractC0283bUUU42.bj(iHm42);
                        int i129 = i128 * sUU19;
                        int i130 = (i129 | s80) & ((~i129) | (~s80));
                        while (iBj29 != 0) {
                            int i131 = i130 ^ iBj29;
                            iBj29 = (i130 & iBj29) << 1;
                            i130 = i131;
                        }
                        iArr42[i128] = abstractC0283bUUU42.kj(i130);
                        i128++;
                    }
                    String str12 = new String(iArr42, 0, i128);
                    int iUU64 = C0333iU.UU();
                    short s81 = (short) ((iUU64 | 5199) & ((~iUU64) | (~5199)));
                    int[] iArr43 = new int["a#j\u00159x\u0003Qr]V\u0006g\fdL\u001f\u007f\u0004'v4\u0016_p?\u0013g2;`l$>+_".length()];
                    Xr xr43 = new Xr("a#j\u00159x\u0003Qr]V\u0006g\fdL\u001f\u007f\u0004'v4\u0016_p?\u0013g2;`l$>+_");
                    int i132 = 0;
                    while (xr43.zm()) {
                        int iHm43 = xr43.hm();
                        AbstractC0283bU abstractC0283bUUU43 = AbstractC0283bU.UU(iHm43);
                        int iBj30 = abstractC0283bUUU43.bj(iHm43);
                        short s82 = C0495yd.UU[i132 % C0495yd.UU.length];
                        short s83 = s81;
                        int i133 = i132;
                        while (i133 != 0) {
                            int i134 = s83 ^ i133;
                            i133 = (s83 & i133) << 1;
                            s83 = i134 == true ? 1 : 0;
                        }
                        iArr43[i132] = abstractC0283bUUU43.kj(iBj30 - (((~s83) & s82) | ((~s82) & s83)));
                        i132++;
                    }
                    ContentProviderOperation.Builder builderWithValue20 = builderWithValueBackReference5.withValue(str12, new String(iArr43, 0, i132));
                    int iUU65 = qd.UU();
                    String strGU2 = ServiceConnectionC0361kT.gU("\u0015\u0019\u000f\u0003", (short) ((iUU65 | (-6384)) & ((~iUU65) | (~(-6384)))));
                    Integer numValueOf4 = Integer.valueOf(getOrgType(getJsonString(jSONObject5, strGU2)));
                    int iUU66 = GZ.UU();
                    short s84 = (short) (((~20786) & iUU66) | ((~iUU66) & 20786));
                    int[] iArr44 = new int["\u0005\u0001\u0013~N".length()];
                    Xr xr44 = new Xr("\u0005\u0001\u0013~N");
                    int i135 = 0;
                    while (xr44.zm()) {
                        int iHm44 = xr44.hm();
                        AbstractC0283bU abstractC0283bUUU44 = AbstractC0283bU.UU(iHm44);
                        int iBj31 = abstractC0283bUUU44.bj(iHm44);
                        s84 = s84;
                        int i136 = (s84 & s84) + (s84 | s84);
                        int i137 = i135;
                        while (i137 != 0) {
                            int i138 = i136 ^ i137;
                            i137 = (i136 & i137) << 1;
                            i136 = i138;
                        }
                        while (iBj31 != 0) {
                            int i139 = i136 ^ iBj31;
                            iBj31 = (i136 & iBj31) << 1;
                            i136 = i139;
                        }
                        iArr44[i135] = abstractC0283bUUU44.kj(i136);
                        i135 = (i135 & 1) + (i135 | 1);
                    }
                    ContentProviderOperation.Builder builderWithValue21 = builderWithValue20.withValue(new String(iArr44, 0, i135), numValueOf4);
                    int iUU67 = C0333iU.UU();
                    String jsonString14 = getJsonString(jSONObject5, C0300eb.QU("KKYIUVRI]b", (short) (((~24838) & iUU67) | ((~iUU67) & 24838))));
                    int iUU68 = C0333iU.UU();
                    short s85 = (short) ((iUU68 | 10204) & ((~iUU68) | (~10204)));
                    int iUU69 = C0333iU.UU();
                    ContentProviderOperation.Builder builderWithValue22 = builderWithValue21.withValue(C0290cX.uU("|x\u000bvI", s85, (short) ((iUU69 | 26152) & ((~iUU69) | (~26152)))), jsonString14);
                    int iUU70 = C0333iU.UU();
                    short s86 = (short) (((~29661) & iUU70) | ((~iUU70) & 29661));
                    int[] iArr45 = new int["\u001e\u0012\u001f\u0018".length()];
                    Xr xr45 = new Xr("\u001e\u0012\u001f\u0018");
                    int i140 = 0;
                    while (xr45.zm()) {
                        int iHm45 = xr45.hm();
                        AbstractC0283bU abstractC0283bUUU45 = AbstractC0283bU.UU(iHm45);
                        int iBj32 = abstractC0283bUUU45.bj(iHm45);
                        s86 = s86;
                        int i141 = s86 + s86;
                        int i142 = s86;
                        while (i142 != 0) {
                            int i143 = i141 ^ i142;
                            i142 = (i141 & i142) << 1;
                            i141 = i143;
                        }
                        int i144 = i140;
                        while (i144 != 0) {
                            int i145 = i141 ^ i144;
                            i144 = (i141 & i144) << 1;
                            i141 = i145;
                        }
                        iArr45[i140] = abstractC0283bUUU45.kj(iBj32 - i141);
                        i140 = (i140 & 1) + (i140 | 1);
                    }
                    String jsonString15 = getJsonString(jSONObject5, new String(iArr45, 0, i140));
                    short sUU20 = (short) (KK.UU() ^ (-18502));
                    int iUU71 = KK.UU();
                    ContentProviderOperation.Builder builderWithValue23 = builderWithValue22.withValue(C0388nq.GU("\u001f\u001b-\u0019g", sUU20, (short) ((iUU71 | (-23215)) & ((~iUU71) | (~(-23215))))), jsonString15);
                    int iUU72 = KK.UU();
                    short s87 = (short) (((~(-1501)) & iUU72) | ((~iUU72) & (-1501)));
                    int[] iArr46 = new int["ndpic".length()];
                    Xr xr46 = new Xr("ndpic");
                    short s88 = 0;
                    while (xr46.zm()) {
                        int iHm46 = xr46.hm();
                        AbstractC0283bU abstractC0283bUUU46 = AbstractC0283bU.UU(iHm46);
                        int iBj33 = abstractC0283bUUU46.bj(iHm46);
                        short s89 = s87;
                        int i146 = s87;
                        while (i146 != 0) {
                            int i147 = s89 ^ i146;
                            i146 = (s89 & i146) << 1;
                            s89 = i147 == true ? 1 : 0;
                        }
                        iArr46[s88] = abstractC0283bUUU46.kj(iBj33 - (s89 + s88));
                        int i148 = 1;
                        while (i148 != 0) {
                            int i149 = s88 ^ i148;
                            i148 = (s88 & i148) << 1;
                            s88 = i149 == true ? 1 : 0;
                        }
                    }
                    String jsonString16 = getJsonString(jSONObject5, new String(iArr46, 0, s88));
                    int iUU73 = ZK.UU();
                    short s90 = (short) ((iUU73 | 14187) & ((~iUU73) | (~14187)));
                    int iUU74 = ZK.UU();
                    short s91 = (short) (((~14315) & iUU74) | ((~iUU74) & 14315));
                    int[] iArr47 = new int["X\u001etG\b".length()];
                    Xr xr47 = new Xr("X\u001etG\b");
                    int i150 = 0;
                    while (xr47.zm()) {
                        int iHm47 = xr47.hm();
                        AbstractC0283bU abstractC0283bUUU47 = AbstractC0283bU.UU(iHm47);
                        int iBj34 = abstractC0283bUUU47.bj(iHm47);
                        short s92 = C0495yd.UU[i150 % C0495yd.UU.length];
                        short s93 = s90;
                        int i151 = s90;
                        while (i151 != 0) {
                            int i152 = s93 ^ i151;
                            i151 = (s93 & i151) << 1;
                            s93 = i152 == true ? 1 : 0;
                        }
                        int i153 = i150 * s91;
                        while (i153 != 0) {
                            int i154 = s93 ^ i153;
                            i153 = (s93 & i153) << 1;
                            s93 = i154 == true ? 1 : 0;
                        }
                        iArr47[i150] = abstractC0283bUUU47.kj((s92 ^ s93) + iBj34);
                        i150++;
                    }
                    ContentProviderOperation.Builder builderWithValue24 = builderWithValue23.withValue(new String(iArr47, 0, i150), jsonString16);
                    short sUU21 = (short) (C0333iU.UU() ^ 18829);
                    int[] iArr48 = new int["D@VB\u0017".length()];
                    Xr xr48 = new Xr("D@VB\u0017");
                    int i155 = 0;
                    while (xr48.zm()) {
                        int iHm48 = xr48.hm();
                        AbstractC0283bU abstractC0283bUUU48 = AbstractC0283bU.UU(iHm48);
                        iArr48[i155] = abstractC0283bUUU48.kj(abstractC0283bUUU48.bj(iHm48) - ((sUU21 | i155) & ((~sUU21) | (~i155))));
                        i155++;
                    }
                    arrayList.add(builderWithValue24.withValue(new String(iArr48, 0, i155), getJsonString(jSONObject5, strGU2)).build());
                    int i156 = 1;
                    while (i156 != 0) {
                        int i157 = i123 ^ i156;
                        i156 = (i123 & i156) << 1;
                        i123 = i157;
                    }
                }
            }
        } catch (JSONException unused4) {
            short sUU22 = (short) (C0333iU.UU() ^ 25930);
            int iUU75 = C0333iU.UU();
            short s94 = (short) ((iUU75 | 5167) & ((~iUU75) | (~5167)));
            int[] iArr49 = new int["\u00109@PMM-7QH\u0013k}kN\\dY,@R>fb{\u0002R".length()];
            Xr xr49 = new Xr("\u00109@PMM-7QH\u0013k}kN\\dY,@R>fb{\u0002R");
            short s95 = 0;
            while (xr49.zm()) {
                int iHm49 = xr49.hm();
                AbstractC0283bU abstractC0283bUUU49 = AbstractC0283bU.UU(iHm49);
                iArr49[s95] = abstractC0283bUUU49.kj(abstractC0283bUUU49.bj(iHm49) - ((s95 * s94) ^ sUU22));
                s95 = (s95 & 1) + (s95 | 1);
            }
            LOG.d(str9, new String(iArr49, 0, s95));
        }
        int iUU76 = C0478xe.UU();
        try {
            JSONArray jSONArray5 = jSONObject.getJSONArray(C0368kv.BU("?DK", (short) ((iUU76 | (-9073)) & ((~iUU76) | (~(-9073)))), (short) (C0478xe.UU() ^ (-18636))));
            if (jSONArray5 != null) {
                int i158 = 0;
                while (i158 < jSONArray5.length()) {
                    JSONObject jSONObject6 = (JSONObject) jSONArray5.get(i158);
                    ContentProviderOperation.Builder builderNewInsert5 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU77 = Xe.UU();
                    ContentProviderOperation.Builder builderWithValueBackReference6 = builderNewInsert5.withValueBackReference(QS.PU(",\u001a/\u0016\u0019$\"'\u0013\u0014$\u000e\u0017\u0011", (short) ((iUU77 | (-6865)) & ((~iUU77) | (~(-6865))))), 0);
                    int iUU78 = C0333iU.UU();
                    String strXU2 = Lq.xU("\b<\"u\u001cf\u0006\u0002", (short) ((iUU78 | 24751) & ((~iUU78) | (~24751))));
                    int iUU79 = C0333iU.UU();
                    short s96 = (short) (((~28962) & iUU79) | ((~iUU79) & 28962));
                    int iUU80 = C0333iU.UU();
                    ContentProviderOperation.Builder builderWithValue25 = builderWithValueBackReference6.withValue(strXU2, LX.pU("S}\u0019\u0014m\\.\u0005qJ9[UAp\u001930k\u0018\u0014YZ(v\r", s96, (short) (((~30014) & iUU80) | ((~iUU80) & 30014))));
                    int iUU81 = C0333iU.UU();
                    String jsonString17 = getJsonString(jSONObject6, C0470xS.UU("XDPZK", (short) ((iUU81 | 11713) & ((~iUU81) | (~11713)))));
                    int iUU82 = Bf.UU();
                    short s97 = (short) (((~(-7145)) & iUU82) | ((~iUU82) & (-7145)));
                    int iUU83 = Bf.UU();
                    short s98 = (short) (((~(-27374)) & iUU83) | ((~iUU83) & (-27374)));
                    int[] iArr50 = new int["=;O=\u000e".length()];
                    Xr xr50 = new Xr("=;O=\u000e");
                    short s99 = 0;
                    while (xr50.zm()) {
                        int iHm50 = xr50.hm();
                        AbstractC0283bU abstractC0283bUUU50 = AbstractC0283bU.UU(iHm50);
                        int iBj35 = abstractC0283bUUU50.bj(iHm50) - ((s97 & s99) + (s97 | s99));
                        int i159 = s98;
                        while (i159 != 0) {
                            int i160 = iBj35 ^ i159;
                            i159 = (iBj35 & i159) << 1;
                            iBj35 = i160;
                        }
                        iArr50[s99] = abstractC0283bUUU50.kj(iBj35);
                        int i161 = 1;
                        while (i161 != 0) {
                            int i162 = s99 ^ i161;
                            i161 = (s99 & i161) << 1;
                            s99 = i162 == true ? 1 : 0;
                        }
                    }
                    ContentProviderOperation.Builder builderWithValue26 = builderWithValue25.withValue(new String(iArr50, 0, s99), jsonString17);
                    int iUU84 = KK.UU();
                    short s100 = (short) ((iUU84 | (-17280)) & ((~iUU84) | (~(-17280))));
                    int iUU85 = KK.UU();
                    String strJU = TL.JU("NA9#", s100, (short) ((iUU85 | (-9748)) & ((~iUU85) | (~(-9748)))));
                    Integer numValueOf5 = Integer.valueOf(getImType(getJsonString(jSONObject6, strJU)));
                    int iUU86 = KK.UU();
                    ContentProviderOperation.Builder builderWithValue27 = builderWithValue26.withValue(C0520zr.VU("\u0014^\u0004\u0014H", (short) (((~(-12128)) & iUU86) | ((~iUU86) & (-12128)))), numValueOf5);
                    int iUU87 = KK.UU();
                    arrayList.add(builderWithValue27.withValue(ServiceConnectionC0361kT.gU("\u001e\u001a,\u0018k", (short) ((iUU87 | (-2959)) & ((~iUU87) | (~(-2959))))), getJsonString(jSONObject6, strJU)).build());
                    int i163 = 1;
                    while (i163 != 0) {
                        int i164 = i158 ^ i163;
                        i163 = (i158 & i163) << 1;
                        i158 = i164;
                    }
                }
            }
        } catch (JSONException unused5) {
            LOG.d(str9, str5);
        }
        int iUU88 = KK.UU();
        String jsonString18 = getJsonString(jSONObject, C0317gZ.KU("++/\u001f", (short) ((iUU88 | (-2726)) & ((~iUU88) | (~(-2726))))));
        if (jsonString18 != null) {
            arrayList.add(ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(str8, 0).withValue(strXU, C0300eb.QU(";2+s\".'4<53{,===$&d\u001f%\u0015 `++3#", (short) (KK.UU() ^ (-30206)))).withValue(str7, jsonString18).build());
        }
        int iUU89 = GZ.UU();
        short s101 = (short) (((~16754) & iUU89) | ((~iUU89) & 16754));
        int iUU90 = GZ.UU();
        String jsonString19 = getJsonString(jSONObject, C0290cX.uU("\u0014\u000e\u0007\u000e\u0010\u0002\r\u0004", s101, (short) (((~13694) & iUU90) | ((~iUU90) & 13694))));
        if (jsonString19 != null) {
            ContentProviderOperation.Builder builderWithValueBackReference7 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(str8, 0);
            int iUU91 = Bf.UU();
            arrayList.add(builderWithValueBackReference7.withValue(strXU, C0470xS.kU("81(r'5,;940z1DBDAE\u0002>J<E\bHD?HL@MF", (short) ((iUU91 | (-27031)) & ((~iUU91) | (~(-27031)))))).withValue(str7, jsonString19).build());
        }
        int iUU92 = Xe.UU();
        short s102 = (short) ((iUU92 | (-13255)) & ((~iUU92) | (~(-13255))));
        int iUU93 = Xe.UU();
        try {
            JSONArray jSONArray6 = jSONObject.getJSONArray(C0388nq.GU("plek", s102, (short) (((~(-13698)) & iUU93) | ((~iUU93) & (-13698)))));
            if (jSONArray6 != null) {
                int i165 = 0;
                while (i165 < jSONArray6.length()) {
                    JSONObject jSONObject7 = (JSONObject) jSONArray6.get(i165);
                    ContentProviderOperation.Builder builderNewInsert6 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU94 = C0333iU.UU();
                    ContentProviderOperation.Builder builderWithValueBackReference8 = builderNewInsert6.withValueBackReference(C0470xS.bU("`PgPUbbiWZlXc_", (short) (((~994) & iUU94) | ((~iUU94) & 994))), 0);
                    String strJU2 = XW.jU("\t~\u0002fZlDY", (short) (ZK.UU() ^ 21137), (short) (ZK.UU() ^ 18424));
                    int iUU95 = GZ.UU();
                    ContentProviderOperation.Builder builderWithValue28 = builderWithValueBackReference8.withValue(strJU2, uq.vU("<5,v+90?-($n%868EI\u0006BN@I\fE42D;G9", (short) (((~25635) & iUU95) | ((~iUU95) & 25635))));
                    int iUU96 = GZ.UU();
                    short s103 = (short) (((~25605) & iUU96) | ((~iUU96) & 25605));
                    int iUU97 = GZ.UU();
                    String jsonString20 = getJsonString(jSONObject7, LK.qU("b\u001cMf|", s103, (short) ((iUU97 | 1395) & ((~iUU97) | (~1395)))));
                    short sUU23 = (short) (Xe.UU() ^ (-14735));
                    int iUU98 = Xe.UU();
                    ContentProviderOperation.Builder builderWithValue29 = builderWithValue28.withValue(C0368kv.BU("YWkY*", sUU23, (short) ((iUU98 | (-23537)) & ((~iUU98) | (~(-23537))))), jsonString20);
                    int iUU99 = C0478xe.UU();
                    String strPU = QS.PU("\u0017\u001b\u0011\u0005", (short) (((~(-17361)) & iUU99) | ((~iUU99) & (-17361))));
                    Integer numValueOf6 = Integer.valueOf(getContactType(getJsonString(jSONObject7, strPU)));
                    int iUU100 = ZK.UU();
                    ContentProviderOperation.Builder builderWithValue30 = builderWithValue29.withValue(Lq.xU("(]T\u001c6", (short) (((~13258) & iUU100) | ((~iUU100) & 13258))), numValueOf6);
                    int iUU101 = KK.UU();
                    arrayList.add(builderWithValue30.withValue(LX.pU("V\u001bA)\u001d", (short) (((~(-24802)) & iUU101) | ((~iUU101) & (-24802))), (short) (KK.UU() ^ (-12376))), getJsonString(jSONObject7, strPU)).build());
                    int i166 = 1;
                    while (i166 != 0) {
                        int i167 = i165 ^ i166;
                        i166 = (i165 & i166) << 1;
                        i165 = i167;
                    }
                }
            }
        } catch (JSONException unused6) {
            int iUU102 = C0333iU.UU();
            LOG.d(str9, C0470xS.UU("\u0012?F>7sCEKw@?O{TCASJVHW", (short) ((iUU102 | 3130) & ((~iUU102) | (~3130)))));
        }
        Date birthday = getBirthday(jSONObject);
        if (birthday != null) {
            ContentProviderOperation.Builder builderWithValueBackReference9 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI).withValueBackReference(str8, 0);
            int iUU103 = GZ.UU();
            arrayList.add(builderWithValueBackReference9.withValue(strXU, ServiceConnectionC0361kT.XU("3,#m\"0'64/+u,?=?<@|9E7@\u00038EEL:=O;BTDNU", (short) ((iUU103 | 21626) & ((~iUU103) | (~21626))), (short) (GZ.UU() ^ 11368))).withValue(str6, 3).withValue(str7, birthday.toString()).build());
        }
        int iUU104 = C0478xe.UU();
        try {
            JSONArray jSONArray7 = jSONObject.getJSONArray(TL.JU("~7\u0018u,P", (short) (((~(-13995)) & iUU104) | ((~iUU104) & (-13995))), (short) (C0478xe.UU() ^ (-29956))));
            if (jSONArray7 != null) {
                int i168 = 0;
                while (i168 < jSONArray7.length()) {
                    JSONObject jSONObject8 = (JSONObject) jSONArray7.get(i168);
                    int iUU105 = qd.UU();
                    byte[] photoBytes = getPhotoBytes(getJsonString(jSONObject8, C0520zr.VU("L`\u001aRJ", (short) ((iUU105 | (-8152)) & ((~iUU105) | (~(-8152)))))));
                    ContentProviderOperation.Builder builderNewInsert7 = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
                    int iUU106 = GZ.UU();
                    ContentProviderOperation.Builder builderWithValueBackReference10 = builderNewInsert7.withValueBackReference(ServiceConnectionC0361kT.gU("\u0010}\u0013y|\b\u0006\u000bvw\bqzt", (short) (((~3932) & iUU106) | ((~iUU106) & 3932))), 0);
                    int iUU107 = C0333iU.UU();
                    ContentProviderOperation.Builder builderWithValue31 = builderWithValueBackReference10.withValue(C0317gZ.KU("\u0012\u001b\u0006\u0019\u001a\u0014\b\u0014\u007f\u0010\u0011\u0007\n|\r\u0013", (short) (((~22091) & iUU107) | ((~iUU107) & 22091))), 1);
                    int iUU108 = ZK.UU();
                    String strQU2 = C0300eb.QU("KHMFV\\TJ", (short) (((~22546) & iUU108) | ((~iUU108) & 22546)));
                    int iUU109 = KK.UU();
                    short s104 = (short) (((~(-3506)) & iUU109) | ((~iUU109) & (-3506)));
                    int iUU110 = KK.UU();
                    arrayList.add(builderWithValue31.withValue(strQU2, C0290cX.uU("\u0018\u000f\u0004L~\u000b\u007f\r\t\u0002{Dx\n\u0006\u0006\u0001\u0003=w\u0002qx9ypvzt", s104, (short) (((~(-28437)) & iUU110) | ((~iUU110) & (-28437))))).withValue(C0470xS.kU("lj~l=B", (short) (C0478xe.UU() ^ (-26738))), photoBytes).build());
                    int i169 = 1;
                    while (i169 != 0) {
                        int i170 = i168 ^ i169;
                        i169 = (i168 & i169) << 1;
                        i168 = i170;
                    }
                }
            }
        } catch (JSONException unused7) {
            int iUU111 = qd.UU();
            LOG.d(str9, C0388nq.GU("\u000505+\"\\**.X\u001f\u001c*T$\u001b!%\u001f\"", (short) ((iUU111 | (-24719)) & ((~iUU111) | (~(-24719)))), (short) (qd.UU() ^ (-3543))));
        }
        String lastPathSegment = null;
        try {
            ContentResolver contentResolver = this.mApp.getActivity().getContentResolver();
            int iUU112 = C0478xe.UU();
            ContentProviderResult[] contentProviderResultArrApplyBatch = contentResolver.applyBatch(C0470xS.bU("Wdc%Yg^mkfb-cppwehzz", (short) ((iUU112 | (-21734)) & ((~iUU112) | (~(-21734))))), arrayList);
            if (contentProviderResultArrApplyBatch.length < 0) {
                return null;
            }
            lastPathSegment = contentProviderResultArrApplyBatch[0].uri.getLastPathSegment();
            return lastPathSegment;
        } catch (OperationApplicationException e) {
            LOG.e(str9, e.getMessage(), e);
            return lastPathSegment;
        } catch (RemoteException e2) {
            LOG.e(str9, e2.getMessage(), e2);
            return lastPathSegment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v172, types: [int] */
    /* JADX WARN: Type inference failed for: r0v276, types: [int] */
    @Override // org.apache.cordova.contacts.ContactAccessor
    public JSONArray search(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        boolean z;
        int iUU = ZK.UU();
        short s = (short) (((~8412) & iUU) | ((~iUU) & 8412));
        int iUU2 = ZK.UU();
        short s2 = (short) ((iUU2 | 31452) & ((~iUU2) | (~31452)));
        int[] iArr = new int["!".length()];
        Xr xr = new Xr("!");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = s + s + (s3 * s2);
            int i2 = (s4 | i) & ((~s4) | (~i));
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
        String str = new String(iArr, 0, s3);
        int i6 = Integer.MAX_VALUE;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString(uq.vU("\u0018\u001c )\u0013!", (short) (Bf.UU() ^ (-13237))));
            if (strOptString.length() != 0) {
                str = str + strOptString + str;
            }
            short sUU = (short) (ZK.UU() ^ 592);
            int iUU3 = ZK.UU();
            try {
                if (!jSONObject.getBoolean(LK.qU("@<\u0017\u0013|wWD", sUU, (short) (((~2559) & iUU3) | ((~iUU3) & 2559))))) {
                    i6 = 1;
                }
            } catch (JSONException e) {
                LOG.e(C0368kv.BU("0]]dRUgg6YZ]lmjn", (short) (KK.UU() ^ (-5202)), (short) (KK.UU() ^ (-13220))), e.getMessage(), e);
            }
            short sUU2 = (short) (Xe.UU() ^ (-20673));
            int[] iArr2 = new int["+#4\u0010'-+!\t/&\u001a\u001c(".length()];
            Xr xr2 = new Xr("+#4\u0010'-+!\t/&\u001a\u001c(");
            int i7 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s5 = sUU2;
                int i8 = sUU2;
                while (i8 != 0) {
                    int i9 = s5 ^ i8;
                    i8 = (s5 & i8) << 1;
                    s5 = i9 == true ? 1 : 0;
                }
                int i10 = s5 + sUU2 + i7;
                while (iBj2 != 0) {
                    int i11 = i10 ^ iBj2;
                    iBj2 = (i10 & iBj2) << 1;
                    i10 = i11;
                }
                iArr2[i7] = abstractC0283bUUU2.kj(i10);
                i7++;
            }
            try {
                z = jSONObject.getBoolean(new String(iArr2, 0, i7));
            } catch (JSONException unused) {
            }
        } else {
            z = false;
        }
        HashMap<String, Boolean> mapBuildPopulationSet = buildPopulationSet(jSONObject);
        ContactAccessor.WhereOptions whereOptionsBuildWhereClause = buildWhereClause(jSONArray, str, z);
        ContentResolver contentResolver = this.mApp.getActivity().getContentResolver();
        Uri uri = ContactsContract.Data.CONTENT_URI;
        String[] strArr = new String[1];
        int iUU4 = C0333iU.UU();
        short s6 = (short) ((iUU4 | 19409) & ((~iUU4) | (~19409)));
        int[] iArr3 = new int["tI\\\u0005\f:\u001b\u001drM".length()];
        Xr xr3 = new Xr("tI\\\u0005\f:\u001b\u001drM");
        int i12 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int i13 = s6 + s6;
            iArr3[i12] = abstractC0283bUUU3.kj((C0495yd.UU[i12 % C0495yd.UU.length] ^ ((i13 & i12) + (i13 | i12))) + abstractC0283bUUU3.bj(iHm3));
            int i14 = 1;
            while (i14 != 0) {
                int i15 = i12 ^ i14;
                i14 = (i12 & i14) << 1;
                i12 = i15;
            }
        }
        String str2 = new String(iArr3, 0, i12);
        strArr[0] = str2;
        String where = whereOptionsBuildWhereClause.getWhere();
        String[] whereArgs = whereOptionsBuildWhereClause.getWhereArgs();
        int iUU5 = C0333iU.UU();
        short s7 = (short) (((~25744) & iUU5) | ((~iUU5) & 25744));
        short sUU3 = (short) (C0333iU.UU() ^ 8956);
        int[] iArr4 = new int["\b\u001diJ\u001e\u001alr\u0011Xok\b$".length()];
        Xr xr4 = new Xr("\b\u001diJ\u001e\u001alr\u0011Xok\b$");
        short s8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
            int i16 = (s8 * sUU3) + s7;
            iArr4[s8] = abstractC0283bUUU4.kj(iBj3 - (((~i16) & s9) | ((~s9) & i16)));
            s8 = (s8 & 1) + (s8 | 1);
        }
        Cursor cursorQuery = contentResolver.query(uri, strArr, where, whereArgs, new String(iArr4, 0, s8));
        HashSet hashSet = new HashSet();
        int columnIndex = -1;
        while (cursorQuery.moveToNext()) {
            if (columnIndex < 0) {
                columnIndex = cursorQuery.getColumnIndex(str2);
            }
            hashSet.add(cursorQuery.getString(columnIndex));
        }
        cursorQuery.close();
        ContactAccessor.WhereOptions whereOptionsBuildIdClause = buildIdClause(hashSet, str, z);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(str2);
        short sUU4 = (short) (Xe.UU() ^ (-14217));
        int[] iArr5 = new int["M=T=BOOVDGYEPL".length()];
        Xr xr5 = new Xr("M=T=BOOVDGYEPL");
        int i17 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            short s10 = sUU4;
            int i18 = i17;
            while (i18 != 0) {
                int i19 = s10 ^ i18;
                i18 = (s10 & i18) << 1;
                s10 = i19 == true ? 1 : 0;
            }
            iArr5[i17] = abstractC0283bUUU5.kj(iBj4 - s10);
            i17 = (i17 & 1) + (i17 | 1);
        }
        hashSet2.add(new String(iArr5, 0, i17));
        short sUU5 = (short) (KK.UU() ^ (-10461));
        short sUU6 = (short) (KK.UU() ^ (-31609));
        int[] iArr6 = new int["gdibrxpf".length()];
        Xr xr6 = new Xr("gdibrxpf");
        short s11 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj5 = abstractC0283bUUU6.bj(iHm6) - (sUU5 + s11);
            int i20 = sUU6;
            while (i20 != 0) {
                int i21 = iBj5 ^ i20;
                i20 = (iBj5 & i20) << 1;
                iBj5 = i21;
            }
            iArr6[s11] = abstractC0283bUUU6.kj(iBj5);
            int i22 = 1;
            while (i22 != 0) {
                int i23 = s11 ^ i22;
                i22 = (s11 & i22) << 1;
                s11 = i23 == true ? 1 : 0;
            }
        }
        hashSet2.add(new String(iArr6, 0, s11));
        int iUU6 = GZ.UU();
        short s12 = (short) ((iUU6 | 7609) & ((~iUU6) | (~7609)));
        int iUU7 = GZ.UU();
        boolean zIsRequired = isRequired(TL.JU("\u00029v\b\u0017\u001dgqw\u0014?", s12, (short) (((~18371) & iUU7) | ((~iUU7) & 18371))), mapBuildPopulationSet);
        int iUU8 = Xe.UU();
        short s13 = (short) (((~(-21310)) & iUU8) | ((~iUU8) & (-21310)));
        int[] iArr7 = new int["\u0016[@\u0012A".length()];
        Xr xr7 = new Xr("\u0016[@\u0012A");
        short s14 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj6 = abstractC0283bUUU7.bj(iHm7);
            short s15 = C0495yd.UU[s14 % C0495yd.UU.length];
            int i24 = s13 + s14;
            iArr7[s14] = abstractC0283bUUU7.kj(iBj6 - (((~i24) & s15) | ((~s15) & i24)));
            int i25 = 1;
            while (i25 != 0) {
                int i26 = s14 ^ i25;
                i25 = (s14 & i25) << 1;
                s14 = i26 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr7, 0, s14);
        if (zIsRequired) {
            hashSet2.add(str3);
        }
        short sUU7 = (short) (GZ.UU() ^ 19068);
        int[] iArr8 = new int["7)4+".length()];
        Xr xr8 = new Xr("7)4+");
        int i27 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj7 = abstractC0283bUUU8.bj(iHm8);
            short s16 = sUU7;
            int i28 = i27;
            while (i28 != 0) {
                int i29 = s16 ^ i28;
                i28 = (s16 & i28) << 1;
                s16 = i29 == true ? 1 : 0;
            }
            while (iBj7 != 0) {
                int i30 = s16 ^ iBj7;
                iBj7 = (s16 & iBj7) << 1;
                s16 = i30 == true ? 1 : 0;
            }
            iArr8[i27] = abstractC0283bUUU8.kj(s16);
            i27++;
        }
        boolean zIsRequired2 = isRequired(new String(iArr8, 0, i27), mapBuildPopulationSet);
        int iUU9 = ZK.UU();
        String strKU = C0317gZ.KU("84F2\u0005", (short) ((iUU9 | 1946) & ((~iUU9) | (~1946))));
        int iUU10 = GZ.UU();
        short s17 = (short) (((~24192) & iUU10) | ((~iUU10) & 24192));
        int[] iArr9 = new int["om\u0002o;".length()];
        Xr xr9 = new Xr("om\u0002o;");
        int i31 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj8 = abstractC0283bUUU9.bj(iHm9);
            int i32 = ((~i31) & s17) | ((~s17) & i31);
            iArr9[i31] = abstractC0283bUUU9.kj((i32 & iBj8) + (i32 | iBj8));
            int i33 = 1;
            while (i33 != 0) {
                int i34 = i31 ^ i33;
                i33 = (i31 & i33) << 1;
                i31 = i34;
            }
        }
        String str4 = new String(iArr9, 0, i31);
        short sUU8 = (short) (KK.UU() ^ (-18480));
        int iUU11 = KK.UU();
        String strUU = C0290cX.uU("zv\ttE", sUU8, (short) ((iUU11 | (-18260)) & ((~iUU11) | (~(-18260)))));
        String strKU2 = C0470xS.kU("}{\u0010}O", (short) (GZ.UU() ^ 6332));
        if (zIsRequired2) {
            hashSet2.add(strUU);
            hashSet2.add(strKU2);
            hashSet2.add(strKU);
            hashSet2.add(str4);
            int iUU12 = Xe.UU();
            short s18 = (short) (((~(-13713)) & iUU12) | ((~iUU12) & (-13713)));
            int iUU13 = Xe.UU();
            hashSet2.add(C0388nq.GU("zv\ttH", s18, (short) ((iUU13 | (-27705)) & ((~iUU13) | (~(-27705))))));
        }
        int iUU14 = KK.UU();
        short s19 = (short) (((~(-22645)) & iUU14) | ((~iUU14) & (-22645)));
        int[] iArr10 = new int["NGOOG1YRHLZ\\".length()];
        Xr xr10 = new Xr("NGOOG1YRHLZ\\");
        int i35 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            s19 = s19;
            iArr10[i35] = abstractC0283bUUU10.kj(abstractC0283bUUU10.bj(iHm10) - (((s19 & s19) + (s19 | s19)) + i35));
            i35 = (i35 & 1) + (i35 | 1);
        }
        boolean zIsRequired3 = isRequired(new String(iArr10, 0, i35), mapBuildPopulationSet);
        int iUU15 = qd.UU();
        String strJU = XW.jU("\u0001\u0013L", (short) (((~(-13195)) & iUU15) | ((~iUU15) & (-13195))), (short) (qd.UU() ^ (-6206)));
        if (zIsRequired3) {
            hashSet2.add(strJU);
            hashSet2.add(str3);
            hashSet2.add(strKU2);
            hashSet2.add(strUU);
        }
        short sUU9 = (short) (Xe.UU() ^ (-3401));
        int[] iArr11 = new int["mvgppx".length()];
        Xr xr11 = new Xr("mvgppx");
        int i36 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            iArr11[i36] = abstractC0283bUUU11.kj(abstractC0283bUUU11.bj(iHm11) - (((~i36) & sUU9) | ((~sUU9) & i36)));
            i36 = (i36 & 1) + (i36 | 1);
        }
        if (isRequired(new String(iArr11, 0, i36), mapBuildPopulationSet)) {
            hashSet2.add(strJU);
            hashSet2.add(str3);
            hashSet2.add(strKU2);
            hashSet2.add(strUU);
        }
        int iUU16 = ZK.UU();
        short s20 = (short) (((~21156) & iUU16) | ((~iUU16) & 21156));
        int iUU17 = ZK.UU();
        short s21 = (short) ((iUU17 | 7778) & ((~iUU17) | (~7778)));
        int[] iArr12 = new int["`E,\u000b[KD\u0018\u0005".length()];
        Xr xr12 = new Xr("`E,\u000b[KD\u0018\u0005");
        short s22 = 0;
        while (xr12.zm()) {
            int iHm12 = xr12.hm();
            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
            iArr12[s22] = abstractC0283bUUU12.kj(abstractC0283bUUU12.bj(iHm12) - ((s22 * s21) ^ s20));
            int i37 = 1;
            while (i37 != 0) {
                int i38 = s22 ^ i37;
                i37 = (s22 & i37) << 1;
                s22 = i38 == true ? 1 : 0;
            }
        }
        if (isRequired(new String(iArr12, 0, s22), mapBuildPopulationSet)) {
            hashSet2.add(strJU);
            hashSet2.add(strKU2);
            hashSet2.add(str3);
            hashSet2.add(str4);
            short sUU10 = (short) (C0333iU.UU() ^ 3770);
            int iUU18 = C0333iU.UU();
            hashSet2.add(C0368kv.BU("\u0001~\u0013\u0001W", sUU10, (short) (((~20719) & iUU18) | ((~iUU18) & 20719))));
            int iUU19 = KK.UU();
            short s23 = (short) (((~(-7457)) & iUU19) | ((~iUU19) & (-7457)));
            int[] iArr13 = new int["84F2\b".length()];
            Xr xr13 = new Xr("84F2\b");
            int i39 = 0;
            while (xr13.zm()) {
                int iHm13 = xr13.hm();
                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                int iBj9 = abstractC0283bUUU13.bj(iHm13);
                int i40 = (s23 & s23) + (s23 | s23);
                int i41 = (i40 & s23) + (i40 | s23) + i39;
                iArr13[i39] = abstractC0283bUUU13.kj((i41 & iBj9) + (i41 | iBj9));
                int i42 = 1;
                while (i42 != 0) {
                    int i43 = i39 ^ i42;
                    i42 = (i39 & i42) << 1;
                    i39 = i43;
                }
            }
            hashSet2.add(new String(iArr13, 0, i39));
            hashSet2.add(Lq.xU("f\u001cSYz", (short) (ZK.UU() ^ 31738)));
            int iUU20 = KK.UU();
            short s24 = (short) (((~(-6340)) & iUU20) | ((~iUU20) & (-6340)));
            short sUU11 = (short) (KK.UU() ^ (-7903));
            int[] iArr14 = new int["DA\f-R3".length()];
            Xr xr14 = new Xr("DA\f-R3");
            short s25 = 0;
            while (xr14.zm()) {
                int iHm14 = xr14.hm();
                AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                int i44 = s25 * sUU11;
                iArr14[s25] = abstractC0283bUUU14.kj(abstractC0283bUUU14.bj(iHm14) - (C0495yd.UU[s25 % C0495yd.UU.length] ^ ((i44 & s24) + (i44 | s24))));
                int i45 = 1;
                while (i45 != 0) {
                    int i46 = s25 ^ i45;
                    i45 = (s25 & i45) << 1;
                    s25 = i46 == true ? 1 : 0;
                }
            }
            hashSet2.add(new String(iArr14, 0, s25));
            hashSet2.add(strUU);
        }
        if (isRequired(C0470xS.UU("#'\u001d\u0018&\"4\u001c0&--3", (short) (Xe.UU() ^ (-9423))), mapBuildPopulationSet)) {
            hashSet2.add(strJU);
            hashSet2.add(strKU2);
            hashSet2.add(strKU);
            hashSet2.add(str3);
            hashSet2.add(str4);
            hashSet2.add(strUU);
        }
        int iUU21 = GZ.UU();
        short s26 = (short) (((~24080) & iUU21) | ((~iUU21) & 24080));
        int iUU22 = GZ.UU();
        if (isRequired(ServiceConnectionC0361kT.XU(":?F", s26, (short) (((~14342) & iUU22) | ((~iUU22) & 14342))), mapBuildPopulationSet)) {
            hashSet2.add(strJU);
            hashSet2.add(str3);
            hashSet2.add(strKU2);
        }
        short sUU12 = (short) (C0478xe.UU() ^ (-31698));
        int iUU23 = C0478xe.UU();
        if (isRequired(TL.JU(">l\f'", sUU12, (short) (((~(-1882)) & iUU23) | ((~iUU23) & (-1882)))), mapBuildPopulationSet)) {
            hashSet2.add(str3);
        }
        int iUU24 = C0478xe.UU();
        short s27 = (short) ((iUU24 | (-24077)) & ((~iUU24) | (~(-24077))));
        int[] iArr15 = new int["2U?*b0Rh".length()];
        Xr xr15 = new Xr("2U?*b0Rh");
        short s28 = 0;
        while (xr15.zm()) {
            int iHm15 = xr15.hm();
            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
            int iBj10 = abstractC0283bUUU15.bj(iHm15);
            short s29 = C0495yd.UU[s28 % C0495yd.UU.length];
            int i47 = s27 + s28;
            iArr15[s28] = abstractC0283bUUU15.kj(iBj10 - ((s29 | i47) & ((~s29) | (~i47))));
            s28 = (s28 & 1) + (s28 | 1);
        }
        if (isRequired(new String(iArr15, 0, s28), mapBuildPopulationSet)) {
            hashSet2.add(str3);
        }
        int iUU25 = qd.UU();
        if (isRequired(ServiceConnectionC0361kT.gU("\f\b\u0001\u0007", (short) ((iUU25 | (-14396)) & ((~iUU25) | (~(-14396))))), mapBuildPopulationSet)) {
            hashSet2.add(strJU);
            hashSet2.add(str3);
            hashSet2.add(strKU2);
            hashSet2.add(strUU);
        }
        int iUU26 = Xe.UU();
        if (isRequired(C0317gZ.KU("u{\u0004\u0005wrn\u0006", (short) ((iUU26 | (-14066)) & ((~iUU26) | (~(-14066))))), mapBuildPopulationSet)) {
            hashSet2.add(str3);
            hashSet2.add(strKU2);
        }
        short sUU13 = (short) (GZ.UU() ^ 19232);
        int[] iArr16 = new int["\u0003{\u0004\n}\u0003".length()];
        Xr xr16 = new Xr("\u0003{\u0004\n}\u0003");
        int i48 = 0;
        while (xr16.zm()) {
            int iHm16 = xr16.hm();
            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
            int iBj11 = abstractC0283bUUU16.bj(iHm16);
            int i49 = (sUU13 | i48) & ((~sUU13) | (~i48));
            iArr16[i48] = abstractC0283bUUU16.kj((i49 & iBj11) + (i49 | iBj11));
            i48++;
        }
        if (isRequired(new String(iArr16, 0, i48), mapBuildPopulationSet)) {
            hashSet2.add(strJU);
        }
        ContentResolver contentResolver2 = this.mApp.getActivity().getContentResolver();
        Uri uri2 = ContactsContract.Data.CONTENT_URI;
        String[] strArr2 = (String[]) hashSet2.toArray(new String[0]);
        String where2 = whereOptionsBuildIdClause.getWhere();
        String[] whereArgs2 = whereOptionsBuildIdClause.getWhereArgs();
        short sUU14 = (short) (ZK.UU() ^ 30035);
        int iUU27 = ZK.UU();
        short s30 = (short) (((~30478) & iUU27) | ((~iUU27) & 30478));
        int[] iArr17 = new int["\r\u0018\u0016\u001b\u0007\b\u0018\u0002\u000b\u0005?_p_".length()];
        Xr xr17 = new Xr("\r\u0018\u0016\u001b\u0007\b\u0018\u0002\u000b\u0005?_p_");
        short s31 = 0;
        while (xr17.zm()) {
            int iHm17 = xr17.hm();
            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
            int iBj12 = abstractC0283bUUU17.bj(iHm17);
            int i50 = (sUU14 & s31) + (sUU14 | s31);
            while (iBj12 != 0) {
                int i51 = i50 ^ iBj12;
                iBj12 = (i50 & iBj12) << 1;
                i50 = i51;
            }
            iArr17[s31] = abstractC0283bUUU17.kj(i50 - s30);
            int i52 = 1;
            while (i52 != 0) {
                int i53 = s31 ^ i52;
                i52 = (s31 & i52) << 1;
                s31 = i53 == true ? 1 : 0;
            }
        }
        Cursor cursorQuery2 = contentResolver2.query(uri2, strArr2, where2, whereArgs2, new String(iArr17, 0, s31));
        JSONArray jSONArrayPopulateContactArray = populateContactArray(i6, mapBuildPopulationSet, cursorQuery2);
        if (!cursorQuery2.isClosed()) {
            cursorQuery2.close();
        }
        return jSONArrayPopulateContactArray;
    }
}
