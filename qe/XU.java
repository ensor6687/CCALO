package qe;

import java.lang.reflect.Field;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class XU {
    public static final XU KU = null;
    public static final XU PU = null;
    public static final XU VU = null;
    private static final /* synthetic */ XU[] bU;
    public static final XU gU = null;
    public static final XU kU = null;
    public static final XU vU = null;
    private int UU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v137, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v174, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v204, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v215, types: [int] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v267, types: [int] */
    /* JADX WARN: Type inference failed for: r0v280, types: [int] */
    /* JADX WARN: Type inference failed for: r0v290, types: [int] */
    /* JADX WARN: Type inference failed for: r0v58, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v98, types: [java.lang.Throwable] */
    static {
        int iUU = C0478xe.UU() ^ (686092207 ^ 648052572);
        int iUU2 = GZ.UU();
        short s = (short) (((~iUU) & iUU2) | ((~iUU2) & iUU));
        int[] iArr = new int["\u0002zz\u007frr".length()];
        Xr xr = new Xr("\u0002zz\u007frr");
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
            iArr[i] = abstractC0283bUUU.kj(iBj - (((s2 & s) + (s2 | s)) + i));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        XU xu = new XU(new String(iArr, 0, i), 0, 0);
        int iUU3 = ZK.UU();
        int i6 = ((~1651601946) & iUU3) | ((~iUU3) & 1651601946);
        int iUU4 = C0478xe.UU();
        int i7 = (iUU4 | 239387936) & ((~iUU4) | (~239387936));
        int iUU5 = ZK.UU();
        short s3 = (short) ((iUU5 | i6) & ((~iUU5) | (~i6)));
        short sUU = (short) (ZK.UU() ^ i7);
        int[] iArr2 = new int["\u0011\u0004Ktp".length()];
        Xr xr2 = new Xr("\u0011\u0004Ktp");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i8 = (s3 & s4) + (s3 | s4);
            iArr2[s4] = abstractC0283bUUU2.kj((i8 & iBj2) + (i8 | iBj2) + sUU);
            s4 = (s4 & 1) + (s4 | 1);
        }
        String str = new String(iArr2, 0, s4);
        String strBU = C0470xS.bU("-\r", (short) (KK.UU() ^ (((1988665397 | 403287428) & ((~1988665397) | (~403287428))) ^ (-1853957644))));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strBU) : cls.getDeclaredField(strBU);
            field.setAccessible(true);
            field.set(null, xu);
        } catch (Throwable th) {
        }
        int i9 = (2045853128 | 2045853122) & ((~2045853128) | (~2045853122));
        int i10 = (1159738820 | (-1159734021)) & ((~1159738820) | (~(-1159734021)));
        int i11 = (1616748303 | (-1616751985)) & ((~1616748303) | (~(-1616751985)));
        short sUU2 = (short) (Bf.UU() ^ i10);
        int iUU6 = Bf.UU();
        short s5 = (short) (((~i11) & iUU6) | ((~iUU6) & i11));
        int[] iArr3 = new int["(K\u0003!#".length()];
        Xr xr3 = new Xr("(K\u0003!#");
        short s6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
            int i12 = (sUU2 & sUU2) + (sUU2 | sUU2) + (s6 * s5);
            iArr3[s6] = abstractC0283bUUU3.kj(((s7 | i12) & ((~s7) | (~i12))) + iBj3);
            s6 = (s6 & 1) + (s6 | 1);
        }
        XU xu2 = new XU(new String(iArr3, 0, s6), 1, i9);
        int i13 = (953795845 | 953789701) & ((~953795845) | (~953789701));
        int iUU7 = C0333iU.UU();
        String strVU = uq.vU("\u001f\u0014]\t~", (short) (((~i13) & iUU7) | ((~iUU7) & i13)));
        int i14 = (1148173853 | 1148164874) & ((~1148173853) | (~1148164874));
        int i15 = 633138879 ^ 553831563;
        int i16 = (i15 | 79564620) & ((~i15) | (~79564620));
        short sUU3 = (short) (C0333iU.UU() ^ i14);
        int iUU8 = C0333iU.UU();
        String strQU = LK.qU("wU", sUU3, (short) (((~i16) & iUU8) | ((~iUU8) & i16)));
        try {
            Class<?> cls2 = Class.forName(strVU);
            Field field2 = 0 != 0 ? cls2.getField(strQU) : cls2.getDeclaredField(strQU);
            field2.setAccessible(true);
            field2.set(null, xu2);
        } catch (Throwable th2) {
        }
        int i17 = ((~1504249413) & 1504249415) | ((~1504249415) & 1504249413);
        int i18 = 879316980 ^ 879316985;
        int i19 = ((~1550612250) & 653629256) | ((~653629256) & 1550612250);
        int i20 = ((~2056906920) & i19) | ((~i19) & 2056906920);
        int i21 = 992671834 ^ 164168613;
        int i22 = (i21 | 853801843) & ((~i21) | (~853801843));
        short sUU4 = (short) (ZK.UU() ^ i20);
        int iUU9 = ZK.UU();
        short s8 = (short) ((iUU9 | i22) & ((~iUU9) | (~i22)));
        int[] iArr4 = new int["P_L^QmX^eWZf^jpw\\ihlomlitgg".length()];
        Xr xr4 = new Xr("P_L^QmX^eWZf^jpw\\ihlomlitgg");
        short s9 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s9] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - (sUU4 + s9)) - s8);
            s9 = (s9 & 1) + (s9 | 1);
        }
        XU xu3 = new XU(new String(iArr4, 0, s9), i17, i18);
        int i23 = ((~1335018858) & 1434526754) | ((~1434526754) & 1335018858);
        int i24 = ((~(-437511957)) & i23) | ((~i23) & (-437511957));
        int iUU10 = C0478xe.UU();
        short s10 = (short) (((~i24) & iUU10) | ((~iUU10) & i24));
        int[] iArr5 = new int["\bzBkg".length()];
        Xr xr5 = new Xr("\bzBkg");
        int i25 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            int i26 = s10 + s10;
            int i27 = (i26 & s10) + (i26 | s10) + i25;
            while (iBj4 != 0) {
                int i28 = i27 ^ iBj4;
                iBj4 = (i27 & iBj4) << 1;
                i27 = i28;
            }
            iArr5[i25] = abstractC0283bUUU5.kj(i27);
            i25 = (i25 & 1) + (i25 | 1);
        }
        String str2 = new String(iArr5, 0, i25);
        int i29 = 214429421 ^ 1326755456;
        int i30 = ((~(-1137916788)) & i29) | ((~i29) & (-1137916788));
        int iUU11 = KK.UU();
        short s11 = (short) (((~i30) & iUU11) | ((~iUU11) & i30));
        int[] iArr6 = new int[">o".length()];
        Xr xr6 = new Xr(">o");
        int i31 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[i31] = abstractC0283bUUU6.kj((C0495yd.UU[i31 % C0495yd.UU.length] ^ (((s11 & s11) + (s11 | s11)) + i31)) + abstractC0283bUUU6.bj(iHm6));
            i31++;
        }
        String str3 = new String(iArr6, 0, i31);
        try {
            Class<?> cls3 = Class.forName(str2);
            Field field3 = 0 != 0 ? cls3.getField(str3) : cls3.getDeclaredField(str3);
            field3.setAccessible(true);
            field3.set(null, xu3);
        } catch (Throwable th3) {
        }
        int i32 = ((~(-1107027032)) & 1107003189) | ((~1107003189) & (-1107027032));
        int i33 = ((~491140600) & 394101802) | ((~394101802) & 491140600);
        XU xu4 = new XU(LX.pU("@\u001f\brT", (short) (qd.UU() ^ i32), (short) (qd.UU() ^ (((~(-171701403)) & i33) | ((~i33) & (-171701403))))), ((1023861256 | 1061173495) & ((~1023861256) | (~1061173495))) ^ 38198012, 1607039050 ^ 1607039044);
        int i34 = ((~345528371) & 42924603) | ((~42924603) & 345528371);
        short sUU5 = (short) (ZK.UU() ^ ((i34 | 370597540) & ((~i34) | (~370597540))));
        int[] iArr7 = new int["\u001d\u0012[\u0007\u0005".length()];
        Xr xr7 = new Xr("\u001d\u0012[\u0007\u0005");
        int i35 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            short s12 = sUU5;
            int i36 = i35;
            while (i36 != 0) {
                int i37 = s12 ^ i36;
                i36 = (s12 & i36) << 1;
                s12 = i37 == true ? 1 : 0;
            }
            iArr7[i35] = abstractC0283bUUU7.kj(iBj5 - s12);
            int i38 = 1;
            while (i38 != 0) {
                int i39 = i35 ^ i38;
                i38 = (i35 & i38) << 1;
                i35 = i39;
            }
        }
        String str4 = new String(iArr7, 0, i35);
        int i40 = (1143060682 | (-1143064550)) & ((~1143060682) | (~(-1143064550)));
        int i41 = ((~(-1029028226)) & 1029042086) | ((~1029042086) & (-1029028226));
        short sUU6 = (short) (Xe.UU() ^ i40);
        int iUU12 = Xe.UU();
        String strXU = ServiceConnectionC0361kT.XU("\u0017\u001d", sUU6, (short) ((iUU12 | i41) & ((~iUU12) | (~i41))));
        try {
            Class<?> cls4 = Class.forName(str4);
            Field field4 = 0 != 0 ? cls4.getField(strXU) : cls4.getDeclaredField(strXU);
            field4.setAccessible(true);
            field4.set(null, xu4);
        } catch (Throwable th4) {
        }
        int i42 = (1167663420 | 1921231321) & ((~1167663420) | (~1921231321));
        int i43 = (i42 | 924485857) & ((~i42) | (~924485857));
        int i44 = (521275828 | 1527582422) & ((~521275828) | (~1527582422));
        int i45 = ((~1142884210) & i44) | ((~i44) & 1142884210);
        int i46 = (1755150584 | (-1755150261)) & ((~1755150584) | (~(-1755150261)));
        int i47 = ((~747642032) & 1698211643) | ((~1698211643) & 747642032);
        int i48 = (i47 | (-1235793645)) & ((~i47) | (~(-1235793645)));
        int iUU13 = qd.UU();
        short s13 = (short) ((iUU13 | i46) & ((~iUU13) | (~i46)));
        int iUU14 = qd.UU();
        short s14 = (short) (((~i48) & iUU14) | ((~iUU14) & i48));
        int[] iArr8 = new int["%\u001aa#".length()];
        Xr xr8 = new Xr("%\u001aa#");
        short s15 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj6 = abstractC0283bUUU8.bj(iHm8);
            int i49 = s15 * s14;
            int i50 = ((~s13) & i49) | ((~i49) & s13);
            while (iBj6 != 0) {
                int i51 = i50 ^ iBj6;
                iBj6 = (i50 & iBj6) << 1;
                i50 = i51;
            }
            iArr8[s15] = abstractC0283bUUU8.kj(i50);
            int i52 = 1;
            while (i52 != 0) {
                int i53 = s15 ^ i52;
                i52 = (s15 & i52) << 1;
                s15 = i53 == true ? 1 : 0;
            }
        }
        XU xu5 = new XU(new String(iArr8, 0, s15), i43, i45);
        int i54 = 1313424715 ^ 1313415103;
        int iUU15 = ZK.UU();
        short s16 = (short) ((iUU15 | i54) & ((~iUU15) | (~i54)));
        int[] iArr9 = new int["0VK\u001cV".length()];
        Xr xr9 = new Xr("0VK\u001cV");
        int i55 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj7 = abstractC0283bUUU9.bj(iHm9);
            short s17 = C0495yd.UU[i55 % C0495yd.UU.length];
            int i56 = s16 + i55;
            iArr9[i55] = abstractC0283bUUU9.kj(iBj7 - ((s17 | i56) & ((~s17) | (~i56))));
            i55++;
        }
        String str5 = new String(iArr9, 0, i55);
        int i57 = (1991384263 ^ 1329958352) ^ 972543186;
        int iUU16 = C0333iU.UU();
        short s18 = (short) ((iUU16 | i57) & ((~iUU16) | (~i57)));
        int[] iArr10 = new int["<E".length()];
        Xr xr10 = new Xr("<E");
        short s19 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            iArr10[s19] = abstractC0283bUUU10.kj(s18 + s19 + abstractC0283bUUU10.bj(iHm10));
            int i58 = 1;
            while (i58 != 0) {
                int i59 = s19 ^ i58;
                i58 = (s19 & i58) << 1;
                s19 = i59 == true ? 1 : 0;
            }
        }
        String str6 = new String(iArr10, 0, s19);
        try {
            Class<?> cls5 = Class.forName(str5);
            Field field5 = 0 != 0 ? cls5.getField(str6) : cls5.getDeclaredField(str6);
            field5.setAccessible(true);
            field5.set(null, xu5);
        } catch (Throwable th5) {
        }
        int i60 = 1347473203 ^ 1306492151;
        int i61 = 1195908856 ^ (-1195931625);
        int iUU17 = C0478xe.UU();
        XU xu6 = new XU(C0317gZ.KU("8>:8;,*", (short) (((~i61) & iUU17) | ((~iUU17) & i61))), ((~495956929) & i60) | ((~i60) & 495956929), 873468501 ^ 873468487);
        int i62 = ((1283191825 | 92970589) & ((~1283191825) | (~92970589))) ^ 1240545979;
        int iUU18 = ZK.UU();
        short s20 = (short) ((iUU18 | i62) & ((~iUU18) | (~i62)));
        int[] iArr11 = new int["&\u0019d\u000e\u0006".length()];
        Xr xr11 = new Xr("&\u0019d\u000e\u0006");
        short s21 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int iBj8 = abstractC0283bUUU11.bj(iHm11);
            int i63 = s20 ^ s21;
            while (iBj8 != 0) {
                int i64 = i63 ^ iBj8;
                iBj8 = (i63 & iBj8) << 1;
                i63 = i64;
            }
            iArr11[s21] = abstractC0283bUUU11.kj(i63);
            s21 = (s21 & 1) + (s21 | 1);
        }
        String str7 = new String(iArr11, 0, s21);
        int i65 = ((~(-970774335)) & 970770812) | ((~970770812) & (-970774335));
        short sUU7 = (short) (Xe.UU() ^ (1719051536 ^ (-1719063636)));
        int iUU19 = Xe.UU();
        short s22 = (short) ((iUU19 | i65) & ((~iUU19) | (~i65)));
        int[] iArr12 = new int["3 ".length()];
        Xr xr12 = new Xr("3 ");
        int i66 = 0;
        while (xr12.zm()) {
            int iHm12 = xr12.hm();
            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
            iArr12[i66] = abstractC0283bUUU12.kj((((sUU7 & i66) + (sUU7 | i66)) + abstractC0283bUUU12.bj(iHm12)) - s22);
            i66++;
        }
        String str8 = new String(iArr12, 0, i66);
        try {
            Class<?> cls6 = Class.forName(str7);
            Field field6 = 0 != 0 ? cls6.getField(str8) : cls6.getDeclaredField(str8);
            field6.setAccessible(true);
            field6.set(null, xu6);
        } catch (Throwable th6) {
        }
        bU = kU();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    private XU(String str, int i, int i2) {
        String strKU = C0470xS.kU("?4})'", (short) (ZK.UU() ^ (C0478xe.UU() ^ 239377139)));
        int iUU = C0333iU.UU();
        int i3 = ((~953460890) & iUU) | ((~iUU) & 953460890);
        int iUU2 = C0333iU.UU();
        int i4 = (iUU2 | 953470095) & ((~iUU2) | (~953470095));
        int iUU3 = KK.UU();
        short s = (short) ((iUU3 | i3) & ((~iUU3) | (~i3)));
        short sUU = (short) (KK.UU() ^ i4);
        int[] iArr = new int["}|".length()];
        Xr xr = new Xr("}|");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i6 = i5;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
            while (iBj != 0) {
                int i8 = s2 ^ iBj;
                iBj = (s2 & iBj) << 1;
                s2 = i8 == true ? 1 : 0;
            }
            int i9 = sUU;
            while (i9 != 0) {
                int i10 = s2 ^ i9;
                i9 = (s2 & i9) << 1;
                s2 = i10 == true ? 1 : 0;
            }
            iArr[i5] = abstractC0283bUUU.kj(s2);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i5 ^ i11;
                i11 = (i5 & i11) << 1;
                i5 = i12;
            }
        }
        String str2 = new String(iArr, 0, i5);
        Integer numValueOf = Integer.valueOf(i2);
        try {
            Class<?> cls = Class.forName(strKU);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            field.set(this, numValueOf);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v124, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v136, types: [int] */
    /* JADX WARN: Type inference failed for: r0v140, types: [int] */
    /* JADX WARN: Type inference failed for: r0v147, types: [int] */
    /* JADX WARN: Type inference failed for: r0v176, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v86, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81 */
    private static /* synthetic */ XU[] kU() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int iUU = ZK.UU();
        int i = ((~949059170) & 1524659849) | ((~1524659849) & 949059170);
        XU[] xuArr = new XU[(iUU | i) & ((~iUU) | (~i))];
        int iUU2 = C0478xe.UU();
        int i2 = (iUU2 | (-239390253)) & ((~iUU2) | (~(-239390253)));
        int i3 = ((~(-319619111)) & 319621657) | ((~319621657) & (-319619111));
        short sUU = (short) (C0478xe.UU() ^ i2);
        int iUU3 = C0478xe.UU();
        String strBU = C0368kv.BU("VK\u0015@>", sUU, (short) (((~i3) & iUU3) | ((~iUU3) & i3)));
        int iUU4 = GZ.UU();
        short sUU2 = (short) (KK.UU() ^ (((~(-768017798)) & iUU4) | ((~iUU4) & (-768017798))));
        int[] iArr = new int["|Z".length()];
        Xr xr = new Xr("|Z");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i5 = sUU2 + sUU2;
            int i6 = (i5 & sUU2) + (i5 | sUU2);
            int i7 = i4;
            while (i7 != 0) {
                int i8 = i6 ^ i7;
                i7 = (i6 & i7) << 1;
                i6 = i8;
            }
            iArr[i4] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            i4++;
        }
        String str = new String(iArr, 0, i4);
        try {
            Class<?> cls = Class.forName(strBU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        xuArr[0] = (XU) obj;
        String strXU = Lq.xU("W$:A5", (short) (Bf.UU() ^ ((1818758529 ^ 931242757) ^ (-1542036191))));
        int i9 = (1027939864 ^ 187011666) ^ (-912304101);
        int i10 = (((~474279575) & 971458428) | ((~971458428) & 474279575)) ^ (-631500770);
        int iUU5 = KK.UU();
        short s = (short) (((~i9) & iUU5) | ((~iUU5) & i9));
        int iUU6 = KK.UU();
        short s2 = (short) ((iUU6 | i10) & ((~iUU6) | (~i10)));
        int[] iArr2 = new int["}\u0003".length()];
        Xr xr2 = new Xr("}\u0003");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i11 = (s3 * s2) + s;
            iArr2[s3] = abstractC0283bUUU2.kj(iBj2 - (((~i11) & s4) | ((~s4) & i11)));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str2 = new String(iArr2, 0, s3);
        try {
            Class<?> cls2 = Class.forName(strXU);
            Field field2 = 0 != 0 ? cls2.getField(str2) : cls2.getDeclaredField(str2);
            field2.setAccessible(true);
            obj2 = field2.get(null);
        } catch (Throwable th2) {
            obj2 = null;
        }
        xuArr[1] = (XU) obj2;
        short sUU3 = (short) (qd.UU() ^ (607152850 ^ (-607146120)));
        int[] iArr3 = new int["}r<ge".length()];
        Xr xr3 = new Xr("}r<ge");
        int i12 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i12] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU3 & i12) + (sUU3 | i12)));
            i12++;
        }
        String str3 = new String(iArr3, 0, i12);
        int i13 = 794874129 ^ (-794870293);
        int i14 = 438352678 ^ 20328380;
        int i15 = ((~(-454491758)) & i14) | ((~i14) & (-454491758));
        int iUU7 = qd.UU();
        String strXU2 = ServiceConnectionC0361kT.XU("M8", (short) (((~i13) & iUU7) | ((~iUU7) & i13)), (short) (qd.UU() ^ i15));
        try {
            Class<?> cls3 = Class.forName(str3);
            Field field3 = 0 != 0 ? cls3.getField(strXU2) : cls3.getDeclaredField(strXU2);
            field3.setAccessible(true);
            obj3 = field3.get(null);
        } catch (Throwable th3) {
            obj3 = null;
        }
        int i16 = 235811686 ^ 578069381;
        xuArr[(i16 | 746229985) & ((~i16) | (~746229985))] = (XU) obj3;
        int i17 = (1833716333 ^ 655048775) ^ (-1246197068);
        int i18 = ((~1562376353) & 674786201) | ((~674786201) & 1562376353);
        int i19 = (i18 | (-1965540562)) & ((~i18) | (~(-1965540562)));
        int iUU8 = Xe.UU();
        String strJU = TL.JU("\u001b\f=`f", (short) ((iUU8 | i17) & ((~iUU8) | (~i17))), (short) (Xe.UU() ^ i19));
        int i20 = (820650678 | (-820666219)) & ((~820650678) | (~(-820666219)));
        int iUU9 = Bf.UU();
        short s5 = (short) (((~i20) & iUU9) | ((~iUU9) & i20));
        int[] iArr4 = new int["oC".length()];
        Xr xr4 = new Xr("oC");
        short s6 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
            int i21 = s5 + s6;
            iArr4[s6] = abstractC0283bUUU4.kj(iBj3 - ((s7 | i21) & ((~s7) | (~i21))));
            int i22 = 1;
            while (i22 != 0) {
                int i23 = s6 ^ i22;
                i22 = (s6 & i22) << 1;
                s6 = i23 == true ? 1 : 0;
            }
        }
        String str4 = new String(iArr4, 0, s6);
        try {
            Class<?> cls4 = Class.forName(strJU);
            Field field4 = 0 != 0 ? cls4.getField(str4) : cls4.getDeclaredField(str4);
            field4.setAccessible(true);
            obj4 = field4.get(null);
        } catch (Throwable th4) {
            obj4 = null;
        }
        xuArr[1732473813 ^ 1732473814] = (XU) obj4;
        String strGU = ServiceConnectionC0361kT.gU("H;\u0003,(", (short) (qd.UU() ^ (((~(-1108514480)) & 1108532065) | ((~1108532065) & (-1108514480)))));
        int i24 = 370367044 ^ (-370361948);
        int iUU10 = C0478xe.UU();
        short s8 = (short) ((iUU10 | i24) & ((~iUU10) | (~i24)));
        int[] iArr5 = new int["hq".length()];
        Xr xr5 = new Xr("hq");
        short s9 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            short s10 = s8;
            int i25 = s8;
            while (i25 != 0) {
                int i26 = s10 ^ i25;
                i25 = (s10 & i25) << 1;
                s10 = i26 == true ? 1 : 0;
            }
            iArr5[s9] = abstractC0283bUUU5.kj(s10 + s9 + iBj4);
            s9 = (s9 & 1) + (s9 | 1);
        }
        String str5 = new String(iArr5, 0, s9);
        try {
            Class<?> cls5 = Class.forName(strGU);
            Field field5 = 0 != 0 ? cls5.getField(str5) : cls5.getDeclaredField(str5);
            field5.setAccessible(true);
            obj5 = field5.get(null);
        } catch (Throwable th5) {
            obj5 = null;
        }
        xuArr[(1777596196 | 1777596192) & ((~1777596196) | (~1777596192))] = (XU) obj5;
        int i27 = 415269745 ^ 1830798638;
        short sUU4 = (short) (Xe.UU() ^ (((~(-1977564075)) & i27) | ((~i27) & (-1977564075))));
        int[] iArr6 = new int["4)r\u001e\u0014".length()];
        Xr xr6 = new Xr("4)r\u001e\u0014");
        short s11 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj5 = abstractC0283bUUU6.bj(iHm6);
            int i28 = sUU4 ^ s11;
            while (iBj5 != 0) {
                int i29 = i28 ^ iBj5;
                iBj5 = (i28 & iBj5) << 1;
                i28 = i29;
            }
            iArr6[s11] = abstractC0283bUUU6.kj(i28);
            s11 = (s11 & 1) + (s11 | 1);
        }
        String str6 = new String(iArr6, 0, s11);
        int i30 = (1159136049 | (-1159141268)) & ((~1159136049) | (~(-1159141268)));
        int i31 = 602842303 ^ 1966240051;
        int i32 = ((~(-1457292770)) & i31) | ((~i31) & (-1457292770));
        int iUU11 = C0478xe.UU();
        short s12 = (short) (((~i30) & iUU11) | ((~iUU11) & i30));
        short sUU5 = (short) (C0478xe.UU() ^ i32);
        int[] iArr7 = new int["\u001b\b".length()];
        Xr xr7 = new Xr("\u001b\b");
        short s13 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj6 = abstractC0283bUUU7.bj(iHm7);
            int i33 = (s12 & s13) + (s12 | s13);
            iArr7[s13] = abstractC0283bUUU7.kj(((i33 & iBj6) + (i33 | iBj6)) - sUU5);
            s13 = (s13 & 1) + (s13 | 1);
        }
        String str7 = new String(iArr7, 0, s13);
        try {
            Class<?> cls6 = Class.forName(str6);
            Field field6 = 0 != 0 ? cls6.getField(str7) : cls6.getDeclaredField(str7);
            field6.setAccessible(true);
            obj6 = field6.get(null);
        } catch (Throwable th6) {
            obj6 = null;
        }
        xuArr[(1566187564 ^ 1569664723) ^ 13963002] = (XU) obj6;
        return xuArr;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
    @Override // java.lang.Enum
    public String toString() {
        Object obj;
        int iUU = Xe.UU() ^ 430339310;
        int iUU2 = C0478xe.UU();
        String strBU = C0470xS.bU("f[%PN", (short) (((~iUU) & iUU2) | ((~iUU2) & iUU)));
        int i = (1723685876 | 1723679883) & ((~1723685876) | (~1723679883));
        int iUU3 = C0478xe.UU();
        int i2 = (iUU3 | 239396822) & ((~iUU3) | (~239396822));
        short sUU = (short) (C0333iU.UU() ^ i);
        int iUU4 = C0333iU.UU();
        short s = (short) (((~i2) & iUU4) | ((~iUU4) & i2));
        int[] iArr = new int["\fF".length()];
        Xr xr = new Xr("\fF");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i3 = sUU + sUU + (s2 * s);
            int i4 = ((~i3) & s3) | ((~s3) & i3);
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[s2] = abstractC0283bUUU.kj(i4);
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s2);
        try {
            Class<?> cls = Class.forName(strBU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        return Integer.toString(((Integer) obj).intValue());
    }
}
