package qe;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import okio.ByteString;

/* renamed from: qe.xC, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0466xC {
    public static final Map<ByteString, Integer> KU;
    public static final C0355kC[] PU;
    private static final int UU = 15;
    private static final int bU = 31;
    private static final int gU = 127;
    private static final int kU = 63;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v446, types: [int] */
    /* JADX WARN: Type inference failed for: r0v482, types: [int] */
    /* JADX WARN: Type inference failed for: r0v491, types: [int] */
    /* JADX WARN: Type inference failed for: r0v507, types: [int] */
    /* JADX WARN: Type inference failed for: r0v533, types: [int] */
    static {
        C0355kC[] c0355kCArr = new C0355kC[61];
        c0355kCArr[0] = new C0355kC(C0355kC.KU, "");
        ByteString byteString = C0355kC.vU;
        int iUU = GZ.UU();
        short s = (short) ((iUU | 3983) & ((~iUU) | (~3983)));
        int iUU2 = GZ.UU();
        c0355kCArr[1] = new C0355kC(byteString, C0368kv.BU("\n\t\u0019", s, (short) (((~17173) & iUU2) | ((~iUU2) & 17173))));
        ByteString byteString2 = C0355kC.vU;
        int iUU3 = Bf.UU();
        c0355kCArr[2] = new C0355kC(byteString2, QS.PU("VTWW", (short) ((iUU3 | (-30962)) & ((~iUU3) | (~(-30962))))));
        ByteString byteString3 = C0355kC.VU;
        int iUU4 = ZK.UU();
        short s2 = (short) (((~25145) & iUU4) | ((~iUU4) & 25145));
        int[] iArr = new int["X".length()];
        Xr xr = new Xr("X");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[i % C0495yd.UU.length];
            short s4 = s2;
            int i2 = s2;
            while (i2 != 0) {
                int i3 = s4 ^ i2;
                i2 = (s4 & i2) << 1;
                s4 = i3 == true ? 1 : 0;
            }
            int i4 = i;
            while (i4 != 0) {
                int i5 = s4 ^ i4;
                i4 = (s4 & i4) << 1;
                s4 = i5 == true ? 1 : 0;
            }
            int i6 = (s3 | s4) & ((~s3) | (~s4));
            iArr[i] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i ^ i7;
                i7 = (i & i7) << 1;
                i = i8;
            }
        }
        c0355kCArr[3] = new C0355kC(byteString3, new String(iArr, 0, i));
        ByteString byteString4 = C0355kC.VU;
        int iUU5 = ZK.UU();
        short s5 = (short) ((iUU5 | 29255) & ((~iUU5) | (~29255)));
        int iUU6 = ZK.UU();
        c0355kCArr[4] = new C0355kC(byteString4, LX.pU("PA\nSXRo\u0006~qB", s5, (short) ((iUU6 | 16560) & ((~iUU6) | (~16560)))));
        ByteString byteString5 = C0355kC.QU;
        short sUU = (short) (qd.UU() ^ (-28996));
        int[] iArr2 = new int["MZ[X".length()];
        Xr xr2 = new Xr("MZ[X");
        int i9 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s6 = sUU;
            int i10 = i9;
            while (i10 != 0) {
                int i11 = s6 ^ i10;
                i10 = (s6 & i10) << 1;
                s6 = i11 == true ? 1 : 0;
            }
            iArr2[i9] = abstractC0283bUUU2.kj(iBj2 - s6);
            i9++;
        }
        c0355kCArr[5] = new C0355kC(byteString5, new String(iArr2, 0, i9));
        ByteString byteString6 = C0355kC.QU;
        int iUU7 = qd.UU();
        short s7 = (short) ((iUU7 | (-18318)) & ((~iUU7) | (~(-18318))));
        int iUU8 = qd.UU();
        short s8 = (short) ((iUU8 | (-31496)) & ((~iUU8) | (~(-31496))));
        int[] iArr3 = new int["\f\u0019\u001a\u0017\u001b".length()];
        Xr xr3 = new Xr("\f\u0019\u001a\u0017\u001b");
        short s9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s9] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - ((s7 & s9) + (s7 | s9))) + s8);
            int i12 = 1;
            while (i12 != 0) {
                int i13 = s9 ^ i12;
                i12 = (s9 & i12) << 1;
                s9 = i13 == true ? 1 : 0;
            }
        }
        c0355kCArr[6] = new C0355kC(byteString6, new String(iArr3, 0, s9));
        ByteString byteString7 = C0355kC.gU;
        int iUU9 = C0478xe.UU();
        short s10 = (short) ((iUU9 | (-24430)) & ((~iUU9) | (~(-24430))));
        int iUU10 = C0478xe.UU();
        c0355kCArr[7] = new C0355kC(byteString7, TL.JU("O5|", s10, (short) ((iUU10 | (-10593)) & ((~iUU10) | (~(-10593))))));
        ByteString byteString8 = C0355kC.gU;
        int iUU11 = C0333iU.UU();
        short s11 = (short) ((iUU11 | 30870) & ((~iUU11) | (~30870)));
        int[] iArr4 = new int["Lzj".length()];
        Xr xr4 = new Xr("Lzj");
        int i14 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s12 = C0495yd.UU[i14 % C0495yd.UU.length];
            short s13 = s11;
            int i15 = i14;
            while (i15 != 0) {
                int i16 = s13 ^ i15;
                i15 = (s13 & i15) << 1;
                s13 = i16 == true ? 1 : 0;
            }
            iArr4[i14] = abstractC0283bUUU4.kj(iBj3 - (((~s13) & s12) | ((~s12) & s13)));
            int i17 = 1;
            while (i17 != 0) {
                int i18 = i14 ^ i17;
                i17 = (i14 & i17) << 1;
                i14 = i18;
            }
        }
        c0355kCArr[8] = new C0355kC(byteString8, new String(iArr4, 0, i14));
        c0355kCArr[9] = new C0355kC(C0355kC.gU, ServiceConnectionC0361kT.gU("\u000f\f\u0011", (short) (Xe.UU() ^ (-29890))));
        ByteString byteString9 = C0355kC.gU;
        int iUU12 = C0478xe.UU();
        c0355kCArr[10] = new C0355kC(byteString9, C0317gZ.KU("|x{", (short) (((~(-23212)) & iUU12) | ((~iUU12) & (-23212)))));
        c0355kCArr[11] = new C0355kC(C0355kC.gU, C0300eb.QU("vqt", (short) (Xe.UU() ^ (-21169))));
        ByteString byteString10 = C0355kC.gU;
        int iUU13 = KK.UU();
        c0355kCArr[12] = new C0355kC(byteString10, C0290cX.uU("rmp", (short) ((iUU13 | (-11042)) & ((~iUU13) | (~(-11042)))), (short) (KK.UU() ^ (-18861))));
        c0355kCArr[13] = new C0355kC(C0355kC.gU, C0470xS.kU("yuv", (short) (Xe.UU() ^ (-31488))));
        short sUU2 = (short) (qd.UU() ^ (-13344));
        int iUU14 = qd.UU();
        c0355kCArr[14] = new C0355kC(C0388nq.GU("XYXYcf\u001eSWO__P^", sUU2, (short) (((~(-9659)) & iUU14) | ((~iUU14) & (-9659)))), "");
        int iUU15 = Bf.UU();
        short s14 = (short) ((iUU15 | (-14472)) & ((~iUU15) | (~(-14472))));
        int[] iArr5 = new int["GJKNZ_\u0019R\\R_U[a[".length()];
        Xr xr5 = new Xr("GJKNZ_\u0019R\\R_U[a[");
        int i19 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[i19] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((s14 + s14) + i19));
            int i20 = 1;
            while (i20 != 0) {
                int i21 = i19 ^ i20;
                i20 = (i19 & i20) << 1;
                i19 = i21;
            }
        }
        String str = new String(iArr5, 0, i19);
        int iUU16 = ZK.UU();
        c0355kCArr[15] = new C0355kC(str, XW.jU(".PMO%\\DD+<8B\u0002", (short) ((iUU16 | 20932) & ((~iUU16) | (~20932))), (short) (ZK.UU() ^ 16739)));
        int iUU17 = Xe.UU();
        short s15 = (short) (((~(-4342)) & iUU17) | ((~iUU17) & (-4342)));
        int[] iArr6 = new int["WXWXjm%cO[S`SXU".length()];
        Xr xr6 = new Xr("WXWXjm%cO[S`SXU");
        int i22 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[i22] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - (((~i22) & s15) | ((~s15) & i22)));
            i22++;
        }
        c0355kCArr[16] = new C0355kC(new String(iArr6, 0, i22), "");
        short sUU3 = (short) (qd.UU() ^ (-30314));
        int iUU18 = qd.UU();
        short s16 = (short) (((~(-16727)) & iUU18) | ((~iUU18) & (-16727)));
        int[] iArr7 = new int["z\u0012RmY,k$s\u0016O`U".length()];
        Xr xr7 = new Xr("z\u0012RmY,k$s\u0016O`U");
        short s17 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj4 = abstractC0283bUUU7.bj(iHm7);
            int i23 = s17 * s16;
            iArr7[s17] = abstractC0283bUUU7.kj(iBj4 - ((i23 | sUU3) & ((~i23) | (~sUU3))));
            int i24 = 1;
            while (i24 != 0) {
                int i25 = s17 ^ i24;
                i24 = (s17 & i24) << 1;
                s17 = i25 == true ? 1 : 0;
            }
        }
        c0355kCArr[17] = new C0355kC(new String(iArr7, 0, s17), "");
        int iUU19 = KK.UU();
        short s18 = (short) ((iUU19 | (-23451)) & ((~iUU19) | (~(-23451))));
        int iUU20 = KK.UU();
        c0355kCArr[18] = new C0355kC(C0368kv.BU("HKLO[`", s18, (short) (((~(-3635)) & iUU20) | ((~iUU20) & (-3635)))), "");
        int iUU21 = KK.UU();
        short s19 = (short) ((iUU21 | (-12219)) & ((~iUU21) | (~(-12219))));
        int[] iArr8 = new int["()()65m#.,1.*&e\u0019#\"$+_!#\u0019\u0016\u0017\u001b".length()];
        Xr xr8 = new Xr("()()65m#.,1.*&e\u0019#\"$+_!#\u0019\u0016\u0017\u001b");
        int i26 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj5 = abstractC0283bUUU8.bj(iHm8);
            short s20 = s19;
            int i27 = s19;
            while (i27 != 0) {
                int i28 = s20 ^ i27;
                i27 = (s20 & i27) << 1;
                s20 = i28 == true ? 1 : 0;
            }
            int i29 = (s20 & s19) + (s20 | s19);
            int i30 = i26;
            while (i30 != 0) {
                int i31 = i29 ^ i30;
                i30 = (i29 & i30) << 1;
                i29 = i31;
            }
            iArr8[i26] = abstractC0283bUUU8.kj(i29 + iBj5);
            i26 = (i26 & 1) + (i26 | 1);
        }
        c0355kCArr[19] = new C0355kC(new String(iArr8, 0, i26), "");
        c0355kCArr[20] = new C0355kC(Lq.xU("M\u001c(", (short) (Xe.UU() ^ (-19911))), "");
        int iUU22 = GZ.UU();
        short s21 = (short) (((~30293) & iUU22) | ((~iUU22) & 30293));
        short sUU4 = (short) (GZ.UU() ^ 2155);
        int[] iArr9 = new int["xQlu\u0018".length()];
        Xr xr9 = new Xr("xQlu\u0018");
        int i32 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int i33 = i32 * sUU4;
            iArr9[i32] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - (C0495yd.UU[i32 % C0495yd.UU.length] ^ ((i33 & s21) + (i33 | s21))));
            i32++;
        }
        c0355kCArr[21] = new C0355kC(new String(iArr9, 0, i32), "");
        c0355kCArr[22] = new C0355kC(C0470xS.UU("dyynvzr\u0005l\u0001v}}", (short) (C0333iU.UU() ^ 25654)), "");
        c0355kCArr[23] = new C0355kC(ServiceConnectionC0361kT.XU("sru{yBy\u0007\u0007\u000e\r\u000b\t", (short) (Bf.UU() ^ (-19328)), (short) (Bf.UU() ^ (-19085))), "");
        int iUU23 = KK.UU();
        c0355kCArr[24] = new C0355kC(TL.JU("[\u0004\r0,O`4v\u0018-CNnn\u0016\u00155@", (short) ((iUU23 | (-32209)) & ((~iUU23) | (~(-32209)))), (short) (KK.UU() ^ (-20932))), "");
        int iUU24 = C0333iU.UU();
        c0355kCArr[25] = new C0355kC(C0520zr.VU("\rf7\u0015v;UE'\u001c\u000f\u0001+:\u001by", (short) (((~22024) & iUU24) | ((~iUU24) & 22024))), "");
        int iUU25 = qd.UU();
        short s22 = (short) ((iUU25 | (-4029)) & ((~iUU25) | (~(-4029))));
        int[] iArr10 = new int["EPNSCKP\bF:F>K6;8".length()];
        Xr xr10 = new Xr("EPNSCKP\bF:F>K6;8");
        int i34 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            int iBj6 = abstractC0283bUUU10.bj(iHm10);
            short s23 = s22;
            int i35 = i34;
            while (i35 != 0) {
                int i36 = s23 ^ i35;
                i35 = (s23 & i35) << 1;
                s23 = i36 == true ? 1 : 0;
            }
            iArr10[i34] = abstractC0283bUUU10.kj(s23 + iBj6);
            i34++;
        }
        c0355kCArr[26] = new C0355kC(new String(iArr10, 0, i34), "");
        c0355kCArr[27] = new C0355kC(C0317gZ.KU("_jhm]ej\"`X`XdW", (short) (C0478xe.UU() ^ (-32525))), "");
        int iUU26 = ZK.UU();
        short s24 = (short) ((iUU26 | 16167) & ((~iUU26) | (~16167)));
        int[] iArr11 = new int[")46;'/8o:<30>2;9".length()];
        Xr xr11 = new Xr(")46;'/8o:<30>2;9");
        int i37 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            iArr11[i37] = abstractC0283bUUU11.kj((((~i37) & s24) | ((~s24) & i37)) + abstractC0283bUUU11.bj(iHm11));
            int i38 = 1;
            while (i38 != 0) {
                int i39 = i37 ^ i38;
                i38 = (i37 & i38) << 1;
                i37 = i39;
            }
        }
        c0355kCArr[28] = new C0355kC(new String(iArr11, 0, i37), "");
        short sUU5 = (short) (Xe.UU() ^ (-2181));
        int iUU27 = Xe.UU();
        c0355kCArr[29] = new C0355kC(C0290cX.uU("\u0015 \u001e#\u0013\u001b W\u001c\n\u0016\u000e\u000b", sUU5, (short) ((iUU27 | (-6261)) & ((~iUU27) | (~(-6261))))), "");
        int iUU28 = ZK.UU();
        short s25 = (short) ((iUU28 | 9527) & ((~iUU28) | (~9527)));
        int[] iArr12 = new int["\u0007\u0014\u0014\u001b\r\u0017\u001eW &\u001e\u0014".length()];
        Xr xr12 = new Xr("\u0007\u0014\u0014\u001b\r\u0017\u001eW &\u001e\u0014");
        int i40 = 0;
        while (xr12.zm()) {
            int iHm12 = xr12.hm();
            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
            int iBj7 = abstractC0283bUUU12.bj(iHm12);
            int i41 = (s25 & s25) + (s25 | s25) + s25;
            int i42 = i40;
            while (i42 != 0) {
                int i43 = i41 ^ i42;
                i42 = (i41 & i42) << 1;
                i41 = i43;
            }
            iArr12[i40] = abstractC0283bUUU12.kj(iBj7 - i41);
            i40++;
        }
        c0355kCArr[30] = new C0355kC(new String(iArr12, 0, i40), "");
        int iUU29 = C0333iU.UU();
        c0355kCArr[31] = new C0355kC(C0388nq.GU("kvupmh", (short) ((iUU29 | 31277) & ((~iUU29) | (~31277))), (short) (C0333iU.UU() ^ 20170)), "");
        c0355kCArr[32] = new C0355kC(C0470xS.bU("86J<", (short) (Bf.UU() ^ (-5176))), "");
        int iUU30 = C0478xe.UU();
        c0355kCArr[33] = new C0355kC(XW.jU("9\u0013\u0006\u000b", (short) ((iUU30 | (-13574)) & ((~iUU30) | (~(-13574)))), (short) (C0478xe.UU() ^ (-21112))), "");
        int iUU31 = Xe.UU();
        c0355kCArr[34] = new C0355kC(uq.vU("g{tjas", (short) (((~(-843)) & iUU31) | ((~iUU31) & (-843)))), "");
        int iUU32 = GZ.UU();
        short s26 = (short) (((~8689) & iUU32) | ((~iUU32) & 8689));
        int iUU33 = GZ.UU();
        c0355kCArr[35] = new C0355kC(LK.qU("x]|{,3j", s26, (short) (((~26149) & iUU33) | ((~iUU33) & 26149))), "");
        int iUU34 = GZ.UU();
        short s27 = (short) ((iUU34 | 23089) & ((~iUU34) | (~23089)));
        short sUU6 = (short) (GZ.UU() ^ 31740);
        int[] iArr13 = new int["\u001c)'&".length()];
        Xr xr13 = new Xr("\u001c)'&");
        short s28 = 0;
        while (xr13.zm()) {
            int iHm13 = xr13.hm();
            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
            iArr13[s28] = abstractC0283bUUU13.kj((abstractC0283bUUU13.bj(iHm13) - ((s27 & s28) + (s27 | s28))) - sUU6);
            s28 = (s28 & 1) + (s28 | 1);
        }
        c0355kCArr[36] = new C0355kC(new String(iArr13, 0, s28), "");
        short sUU7 = (short) (KK.UU() ^ (-26652));
        int[] iArr14 = new int["\u0001\u0007\n\n".length()];
        Xr xr14 = new Xr("\u0001\u0007\n\n");
        short s29 = 0;
        while (xr14.zm()) {
            int iHm14 = xr14.hm();
            AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
            int iBj8 = abstractC0283bUUU14.bj(iHm14);
            short s30 = sUU7;
            int i44 = sUU7;
            while (i44 != 0) {
                int i45 = s30 ^ i44;
                i44 = (s30 & i44) << 1;
                s30 = i45 == true ? 1 : 0;
            }
            int i46 = sUU7;
            while (i46 != 0) {
                int i47 = s30 ^ i46;
                i46 = (s30 & i46) << 1;
                s30 = i47 == true ? 1 : 0;
            }
            int i48 = s30 + s29;
            iArr14[s29] = abstractC0283bUUU14.kj((i48 & iBj8) + (i48 | iBj8));
            int i49 = 1;
            while (i49 != 0) {
                int i50 = s29 ^ i49;
                i49 = (s29 & i49) << 1;
                s29 = i50 == true ? 1 : 0;
            }
        }
        c0355kCArr[37] = new C0355kC(new String(iArr14, 0, s29), "");
        int iUU35 = C0333iU.UU();
        short s31 = (short) ((iUU35 | 7417) & ((~iUU35) | (~7417)));
        int[] iArr15 = new int["\u0012>9\u0013yZ\u0017\u000e".length()];
        Xr xr15 = new Xr("\u0012>9\u0013yZ\u0017\u000e");
        int i51 = 0;
        while (xr15.zm()) {
            int iHm15 = xr15.hm();
            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
            int iBj9 = abstractC0283bUUU15.bj(iHm15);
            short s32 = C0495yd.UU[i51 % C0495yd.UU.length];
            int i52 = s31 + s31;
            int i53 = (i52 & i51) + (i52 | i51);
            int i54 = ((~i53) & s32) | ((~s32) & i53);
            iArr15[i51] = abstractC0283bUUU15.kj((i54 & iBj9) + (i54 | iBj9));
            i51 = (i51 & 1) + (i51 | 1);
        }
        c0355kCArr[38] = new C0355kC(new String(iArr15, 0, i51), "");
        int iUU36 = C0478xe.UU();
        short s33 = (short) (((~(-31861)) & iUU36) | ((~iUU36) & (-31861)));
        int iUU37 = C0478xe.UU();
        short s34 = (short) (((~(-5843)) & iUU37) | ((~iUU37) & (-5843)));
        int[] iArr16 = new int["\u00029\u0006(y9c?\u0013\u001aKvZJ??;".length()];
        Xr xr16 = new Xr("\u00029\u0006(y9c?\u0013\u001aKvZJ??;");
        short s35 = 0;
        while (xr16.zm()) {
            int iHm16 = xr16.hm();
            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
            int i55 = s35 * s34;
            iArr16[s35] = abstractC0283bUUU16.kj(abstractC0283bUUU16.bj(iHm16) - (C0495yd.UU[s35 % C0495yd.UU.length] ^ ((i55 & s33) + (i55 | s33))));
            s35 = (s35 & 1) + (s35 | 1);
        }
        c0355kCArr[39] = new C0355kC(new String(iArr16, 0, s35), "");
        int iUU38 = C0333iU.UU();
        c0355kCArr[40] = new C0355kC(C0470xS.UU("db*lnnf/peyio", (short) ((iUU38 | 16262) & ((~iUU38) | (~16262)))), "");
        int iUU39 = ZK.UU();
        short s36 = (short) ((iUU39 | 9228) & ((~iUU39) | (~9228)));
        short sUU8 = (short) (ZK.UU() ^ 19158);
        int[] iArr17 = new int["db*p`nhg".length()];
        Xr xr17 = new Xr("db*p`nhg");
        int i56 = 0;
        while (xr17.zm()) {
            int iHm17 = xr17.hm();
            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
            int iBj10 = abstractC0283bUUU17.bj(iHm17);
            short s37 = s36;
            int i57 = i56;
            while (i57 != 0) {
                int i58 = s37 ^ i57;
                i57 = (s37 & i57) << 1;
                s37 = i58 == true ? 1 : 0;
            }
            int i59 = iBj10 - s37;
            iArr17[i56] = abstractC0283bUUU17.kj((i59 & sUU8) + (i59 | sUU8));
            i56 = (i56 & 1) + (i56 | 1);
        }
        c0355kCArr[41] = new C0355kC(new String(iArr17, 0, i56), "");
        int iUU40 = qd.UU();
        short s38 = (short) ((iUU40 | (-7706)) & ((~iUU40) | (~(-7706))));
        int iUU41 = qd.UU();
        c0355kCArr[42] = new C0355kC(TL.JU("Q\u001eL,\rc\rW\u0004X;N5UA\u000f;\bq", s38, (short) ((iUU41 | (-27087)) & ((~iUU41) | (~(-27087))))), "");
        int iUU42 = qd.UU();
        short s39 = (short) (((~(-6514)) & iUU42) | ((~iUU42) & (-6514)));
        int[] iArr18 = new int["S{}X\u0007\u001b3=\bVU9\u0006".length()];
        Xr xr18 = new Xr("S{}X\u0007\u001b3=\bVU9\u0006");
        short s40 = 0;
        while (xr18.zm()) {
            int iHm18 = xr18.hm();
            AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
            int iBj11 = abstractC0283bUUU18.bj(iHm18);
            short s41 = C0495yd.UU[s40 % C0495yd.UU.length];
            int i60 = s39 + s40;
            iArr18[s40] = abstractC0283bUUU18.kj(iBj11 - ((s41 | i60) & ((~s41) | (~i60))));
            s40 = (s40 & 1) + (s40 | 1);
        }
        c0355kCArr[43] = new C0355kC(new String(iArr18, 0, s40), "");
        int iUU43 = GZ.UU();
        c0355kCArr[44] = new C0355kC(ServiceConnectionC0361kT.gU("IEIE", (short) ((iUU43 | 3997) & ((~iUU43) | (~3997)))), "");
        c0355kCArr[45] = new C0355kC(C0317gZ.KU("MOB?QEJH", (short) (C0333iU.UU() ^ 3760)), "");
        int iUU44 = Xe.UU();
        c0355kCArr[46] = new C0355kC(C0300eb.QU("+\u001e8k(06:\u0017'\u001c*", (short) (((~(-26841)) & iUU44) | ((~iUU44) & (-26841)))), "");
        int iUU45 = Xe.UU();
        short s42 = (short) ((iUU45 | (-26496)) & ((~iUU45) | (~(-26496))));
        short sUU9 = (short) (Xe.UU() ^ (-14412));
        int[] iArr19 = new int["YZV^^\u0011DWUHDLQE>;M=".length()];
        Xr xr19 = new Xr("YZV^^\u0011DWUHDLQE>;M=");
        short s43 = 0;
        while (xr19.zm()) {
            int iHm19 = xr19.hm();
            AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
            int iBj12 = abstractC0283bUUU19.bj(iHm19);
            int i61 = (s42 & s43) + (s42 | s43);
            iArr19[s43] = abstractC0283bUUU19.kj(((i61 & iBj12) + (i61 | iBj12)) - sUU9);
            s43 = (s43 & 1) + (s43 | 1);
        }
        c0355kCArr[47] = new C0355kC(new String(iArr19, 0, s43), "");
        int iUU46 = ZK.UU();
        short s44 = (short) ((iUU46 | 6105) & ((~iUU46) | (~6105)));
        int[] iArr20 = new int["ILJTV\u000b@UUJRVN`H\\RYY".length()];
        Xr xr20 = new Xr("ILJTV\u000b@UUJRVN`H\\RYY");
        int i62 = 0;
        while (xr20.zm()) {
            int iHm20 = xr20.hm();
            AbstractC0283bU abstractC0283bUUU20 = AbstractC0283bU.UU(iHm20);
            int iBj13 = abstractC0283bUUU20.bj(iHm20);
            short s45 = s44;
            int i63 = s44;
            while (i63 != 0) {
                int i64 = s45 ^ i63;
                i63 = (s45 & i63) << 1;
                s45 = i64 == true ? 1 : 0;
            }
            int i65 = (s45 & s44) + (s45 | s44);
            int i66 = i62;
            while (i66 != 0) {
                int i67 = i65 ^ i66;
                i66 = (i65 & i66) << 1;
                i65 = i67;
            }
            iArr20[i62] = abstractC0283bUUU20.kj(iBj13 - i65);
            i62 = (i62 & 1) + (i62 | 1);
        }
        c0355kCArr[48] = new C0355kC(new String(iArr20, 0, i62), "");
        short sUU10 = (short) (Bf.UU() ^ (-11364));
        int iUU47 = Bf.UU();
        short s46 = (short) ((iUU47 | (-550)) & ((~iUU47) | (~(-550))));
        int[] iArr21 = new int[")\u0017#\u001b\u0018".length()];
        Xr xr21 = new Xr(")\u0017#\u001b\u0018");
        int i68 = 0;
        while (xr21.zm()) {
            int iHm21 = xr21.hm();
            AbstractC0283bU abstractC0283bUUU21 = AbstractC0283bU.UU(iHm21);
            int iBj14 = abstractC0283bUUU21.bj(iHm21);
            short s47 = sUU10;
            int i69 = i68;
            while (i69 != 0) {
                int i70 = s47 ^ i69;
                i69 = (s47 & i69) << 1;
                s47 = i70 == true ? 1 : 0;
            }
            int i71 = (s47 & iBj14) + (s47 | iBj14);
            int i72 = s46;
            while (i72 != 0) {
                int i73 = i71 ^ i72;
                i72 = (i71 & i72) << 1;
                i71 = i73;
            }
            iArr21[i68] = abstractC0283bUUU21.kj(i71);
            int i74 = 1;
            while (i74 != 0) {
                int i75 = i68 ^ i74;
                i74 = (i68 & i74) << 1;
                i68 = i75;
            }
        }
        c0355kCArr[49] = new C0355kC(new String(iArr21, 0, i68), "");
        int iUU48 = qd.UU();
        short s48 = (short) ((iUU48 | (-6640)) & ((~iUU48) | (~(-6640))));
        int[] iArr22 = new int["6*,,:.<".length()];
        Xr xr22 = new Xr("6*,,:.<");
        int i76 = 0;
        while (xr22.zm()) {
            int iHm22 = xr22.hm();
            AbstractC0283bU abstractC0283bUUU22 = AbstractC0283bU.UU(iHm22);
            iArr22[i76] = abstractC0283bUUU22.kj(abstractC0283bUUU22.bj(iHm22) - ((s48 + s48) + i76));
            i76 = (i76 & 1) + (i76 | 1);
        }
        c0355kCArr[50] = new C0355kC(new String(iArr22, 0, i76), "");
        short sUU11 = (short) (qd.UU() ^ (-9679));
        short sUU12 = (short) (qd.UU() ^ (-17015));
        int[] iArr23 = new int["C3W\u00147 {".length()];
        Xr xr23 = new Xr("C3W\u00147 {");
        short s49 = 0;
        while (xr23.zm()) {
            int iHm23 = xr23.hm();
            AbstractC0283bU abstractC0283bUUU23 = AbstractC0283bU.UU(iHm23);
            int iBj15 = abstractC0283bUUU23.bj(iHm23);
            short s50 = C0495yd.UU[s49 % C0495yd.UU.length];
            int i77 = sUU11 + sUU11;
            int i78 = s49 * sUU12;
            while (i78 != 0) {
                int i79 = i77 ^ i78;
                i78 = (i77 & i78) << 1;
                i77 = i79;
            }
            int i80 = s50 ^ i77;
            iArr23[s49] = abstractC0283bUUU23.kj((i80 & iBj15) + (i80 | iBj15));
            int i81 = 1;
            while (i81 != 0) {
                int i82 = s49 ^ i81;
                i81 = (s49 & i81) << 1;
                s49 = i82 == true ? 1 : 0;
            }
        }
        c0355kCArr[51] = new C0355kC(new String(iArr23, 0, s49), "");
        short sUU13 = (short) (GZ.UU() ^ 14038);
        int[] iArr24 = new int["\u000b|\u000f\f\u000e@w{\u0005t\u0005".length()];
        Xr xr24 = new Xr("\u000b|\u000f\f\u000e@w{\u0005t\u0005");
        short s51 = 0;
        while (xr24.zm()) {
            int iHm24 = xr24.hm();
            AbstractC0283bU abstractC0283bUUU24 = AbstractC0283bU.UU(iHm24);
            iArr24[s51] = abstractC0283bUUU24.kj(abstractC0283bUUU24.bj(iHm24) - ((sUU13 | s51) & ((~sUU13) | (~s51))));
            s51 = (s51 & 1) + (s51 | 1);
        }
        c0355kCArr[52] = new C0355kC(new String(iArr24, 0, s51), "");
        int iUU49 = C0333iU.UU();
        short s52 = (short) ((iUU49 | 5798) & ((~iUU49) | (~5798)));
        int iUU50 = C0333iU.UU();
        c0355kCArr[53] = new C0355kC(LK.qU("\u0001O'\u000etR", s52, (short) (((~8793) & iUU50) | ((~iUU50) & 8793))), "");
        short sUU14 = (short) (KK.UU() ^ (-5126));
        int iUU51 = KK.UU();
        c0355kCArr[54] = new C0355kC(C0368kv.BU("bUe\u001fVcda`]", sUU14, (short) (((~(-24795)) & iUU51) | ((~iUU51) & (-24795)))), "");
        int iUU52 = Bf.UU();
        c0355kCArr[55] = new C0355kC(QS.PU(",,)\u001f\u0018(_&#\u0011\u001d!\u001d\u001b\u001d\u001eU\u001b\f\t\u001a\u0016\f\u0016\u001a", (short) (((~(-20059)) & iUU52) | ((~iUU52) & (-20059)))), "");
        int iUU53 = Xe.UU();
        short s53 = (short) ((iUU53 | (-17766)) & ((~iUU53) | (~(-17766))));
        int[] iArr25 = new int["8\u0007w-q\tkiVC\u001dyU>A.l".length()];
        Xr xr25 = new Xr("8\u0007w-q\tkiVC\u001dyU>A.l");
        int i83 = 0;
        while (xr25.zm()) {
            int iHm25 = xr25.hm();
            AbstractC0283bU abstractC0283bUUU25 = AbstractC0283bU.UU(iHm25);
            int iBj16 = abstractC0283bUUU25.bj(iHm25);
            short s54 = C0495yd.UU[i83 % C0495yd.UU.length];
            int i84 = s53 + s53;
            int i85 = i83;
            while (i85 != 0) {
                int i86 = i84 ^ i85;
                i85 = (i84 & i85) << 1;
                i84 = i86;
            }
            int i87 = (s54 | i84) & ((~s54) | (~i84));
            while (iBj16 != 0) {
                int i88 = i87 ^ iBj16;
                iBj16 = (i87 & iBj16) << 1;
                i87 = i88;
            }
            iArr25[i83] = abstractC0283bUUU25.kj(i87);
            i83++;
        }
        c0355kCArr[56] = new C0355kC(new String(iArr25, 0, i83), "");
        int iUU54 = KK.UU();
        short s55 = (short) (((~(-4333)) & iUU54) | ((~iUU54) & (-4333)));
        int iUU55 = KK.UU();
        c0355kCArr[57] = new C0355kC(LX.pU("\rv\u000e6wLj\u0007\u007fB", s55, (short) ((iUU55 | (-15855)) & ((~iUU55) | (~(-15855))))), "");
        int iUU56 = C0333iU.UU();
        c0355kCArr[58] = new C0355kC(C0470xS.UU("\u001c\b\u001a\"", (short) ((iUU56 | 23463) & ((~iUU56) | (~23463)))), "");
        int iUU57 = qd.UU();
        short s56 = (short) ((iUU57 | (-12358)) & ((~iUU57) | (~(-12358))));
        int iUU58 = qd.UU();
        short s57 = (short) (((~(-14234)) & iUU58) | ((~iUU58) & (-14234)));
        int[] iArr26 = new int["\u0014\b\u0001".length()];
        Xr xr26 = new Xr("\u0014\b\u0001");
        int i89 = 0;
        while (xr26.zm()) {
            int iHm26 = xr26.hm();
            AbstractC0283bU abstractC0283bUUU26 = AbstractC0283bU.UU(iHm26);
            int iBj17 = abstractC0283bUUU26.bj(iHm26);
            short s58 = s56;
            int i90 = i89;
            while (i90 != 0) {
                int i91 = s58 ^ i90;
                i90 = (s58 & i90) << 1;
                s58 = i91 == true ? 1 : 0;
            }
            int i92 = iBj17 - s58;
            iArr26[i89] = abstractC0283bUUU26.kj((i92 & s57) + (i92 | s57));
            i89++;
        }
        c0355kCArr[59] = new C0355kC(new String(iArr26, 0, i89), "");
        short sUU15 = (short) (GZ.UU() ^ 23866);
        int iUU59 = GZ.UU();
        short s59 = (short) (((~14303) & iUU59) | ((~iUU59) & 14303));
        int[] iArr27 = new int["\u0018;\u0003>vPV.\u0011\"m\u0006g+b\u0019".length()];
        Xr xr27 = new Xr("\u0018;\u0003>vPV.\u0011\"m\u0006g+b\u0019");
        short s60 = 0;
        while (xr27.zm()) {
            int iHm27 = xr27.hm();
            AbstractC0283bU abstractC0283bUUU27 = AbstractC0283bU.UU(iHm27);
            int iBj18 = abstractC0283bUUU27.bj(iHm27);
            int i93 = (s60 * s59) ^ sUU15;
            while (iBj18 != 0) {
                int i94 = i93 ^ iBj18;
                iBj18 = (i93 & iBj18) << 1;
                i93 = i94;
            }
            iArr27[s60] = abstractC0283bUUU27.kj(i93);
            int i95 = 1;
            while (i95 != 0) {
                int i96 = s60 ^ i95;
                i95 = (s60 & i95) << 1;
                s60 = i96 == true ? 1 : 0;
            }
        }
        c0355kCArr[60] = new C0355kC(new String(iArr27, 0, s60), "");
        PU = c0355kCArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(PU.length);
        int i97 = 0;
        while (true) {
            C0355kC[] c0355kCArr2 = PU;
            if (i97 >= c0355kCArr2.length) {
                KU = Collections.unmodifiableMap(linkedHashMap);
                return;
            }
            if (!linkedHashMap.containsKey(c0355kCArr2[i97].bU)) {
                linkedHashMap.put(c0355kCArr2[i97].bU, Integer.valueOf(i97));
            }
            int i98 = 1;
            while (i98 != 0) {
                int i99 = i97 ^ i98;
                i98 = (i97 & i98) << 1;
                i97 = i99;
            }
        }
    }

    private C0466xC() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    public static Object Yuz(int i, Object... objArr) throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                return PU;
            case 4:
                ByteString byteString = (ByteString) objArr[0];
                int size = byteString.size();
                for (int i2 = 0; i2 < size; i2 = (i2 & 1) + (i2 | 1)) {
                    byte b = byteString.getByte(i2);
                    if (b >= 65 && b <= 90) {
                        int iUU = Xe.UU();
                        short s = (short) (((~(-16758)) & iUU) | ((~iUU) & (-16758)));
                        int[] iArr = new int["f9\bhz2^bK\u0005\u0010q<Aj#]e:M\u0012s\u0012J8Bi\u0016Wf\b$5+);O|dW\u0011r9C\u001aN3`\u0019+5m".length()];
                        Xr xr = new Xr("f9\bhz2^bK\u0005\u0010q<Aj#]e:M\u0012s\u0012J8Bi\u0016Wf\b$5+);O|dW\u0011r9C\u001aN3`\u0019+5m");
                        short s2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                            int i3 = (s & s2) + (s | s2);
                            iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i3) & s3) | ((~s3) & i3)));
                            s2 = (s2 & 1) + (s2 | 1);
                        }
                        throw new IOException(new String(iArr, 0, s2) + byteString.utf8());
                    }
                }
                return byteString;
            case 5:
                return KU;
            default:
                return null;
        }
    }

    public static /* synthetic */ ByteString gU(ByteString byteString) throws IOException {
        return (ByteString) Yuz(113304, byteString);
    }
}
