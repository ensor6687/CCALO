package qe;

import java.lang.reflect.Field;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class MZ {
    public static final MZ KU = null;
    private static final /* synthetic */ MZ[] bU;
    public static final MZ gU = null;
    public static final MZ kU = null;
    private int UU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v120, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v58, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v92, types: [java.lang.Throwable] */
    static {
        int iUU = ZK.UU();
        int i = (iUU | (-1651581699)) & ((~iUU) | (~(-1651581699)));
        short sUU = (short) (Bf.UU() ^ (1292225329 ^ (-1292222864)));
        int iUU2 = Bf.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int[] iArr = new int["z<\u0017}c\u0001\u001eN\u0007\"wO\u0005\u0016".length()];
        Xr xr = new Xr("z<\u0017}c\u0001\u001eN\u0007\"wO\u0005\u0016");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
            int i3 = (sUU & sUU) + (sUU | sUU);
            int i4 = i2 * s;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            int i6 = ((~i3) & s2) | ((~s2) & i3);
            iArr[i2] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            i2++;
        }
        MZ mz = new MZ(new String(iArr, 0, i2), 0, 0);
        short sUU2 = (short) (C0333iU.UU() ^ ((437788760 | 437800336) & ((~437788760) | (~437800336))));
        int[] iArr2 = new int["K@\n*0".length()];
        Xr xr2 = new Xr("K@\n*0");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (sUU2 ^ s3));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s3 ^ i7;
                i7 = (s3 & i7) << 1;
                s3 = i8 == true ? 1 : 0;
            }
        }
        String str = new String(iArr2, 0, s3);
        int i9 = (465895103 ^ 40886143) ^ 430639040;
        int iUU3 = GZ.UU();
        short s4 = (short) (((~i9) & iUU3) | ((~iUU3) & i9));
        short sUU3 = (short) (GZ.UU() ^ ((1741808619 ^ 1641901453) ^ 101489026));
        int[] iArr3 = new int["M\u001e".length()];
        Xr xr3 = new Xr("M\u001e");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i10 = s5 * sUU3;
            iArr3[s5] = abstractC0283bUUU3.kj(iBj2 - (((~s4) & i10) | ((~i10) & s4)));
            s5 = (s5 & 1) + (s5 | 1);
        }
        String str2 = new String(iArr3, 0, s5);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            field.set(null, mz);
        } catch (Throwable th) {
        }
        int i11 = 1791382326 ^ 427512813;
        int i12 = ((~(-1941780688)) & i11) | ((~i11) & (-1941780688));
        int i13 = (((~340854830) & 2038039301) | ((~2038039301) & 340854830)) ^ (-1831551075);
        short sUU4 = (short) (KK.UU() ^ i12);
        int iUU4 = KK.UU();
        short s6 = (short) (((~i13) & iUU4) | ((~iUU4) & i13));
        int[] iArr4 = new int["3,0*?142*.2,".length()];
        Xr xr4 = new Xr("3,0*?142*.2,");
        int i14 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s7 = sUU4;
            int i15 = i14;
            while (i15 != 0) {
                int i16 = s7 ^ i15;
                i15 = (s7 & i15) << 1;
                s7 = i16 == true ? 1 : 0;
            }
            iArr4[i14] = abstractC0283bUUU4.kj((iBj3 - s7) - s6);
            i14 = (i14 & 1) + (i14 | 1);
        }
        MZ mz2 = new MZ(new String(iArr4, 0, i14), 1, 1);
        int i17 = 474579952 ^ 1389892680;
        String strPU = QS.PU("</v\u0015!", (short) (C0478xe.UU() ^ (((~(-1318176166)) & i17) | ((~i17) & (-1318176166)))));
        int i18 = 1926954374 ^ 1926941561;
        int iUU5 = ZK.UU();
        String strXU = Lq.xU("-g", (short) ((iUU5 | i18) & ((~iUU5) | (~i18))));
        try {
            Class<?> cls2 = Class.forName(strPU);
            Field field2 = 0 != 0 ? cls2.getField(strXU) : cls2.getDeclaredField(strXU);
            field2.setAccessible(true);
            field2.set(null, mz2);
        } catch (Throwable th2) {
        }
        int i19 = 1030501396 ^ (-1030499430);
        int i20 = 1714334900 ^ (-1714349757);
        int iUU6 = KK.UU();
        short s8 = (short) ((iUU6 | i19) & ((~iUU6) | (~i19)));
        int iUU7 = KK.UU();
        String strPU2 = LX.pU("4_\u0002AV<\u0017\b\u007f\u000b", s8, (short) (((~i20) & iUU7) | ((~iUU7) & i20)));
        int i21 = 2131280124 ^ 608312712;
        int i22 = (i21 | 1531633014) & ((~i21) | (~1531633014));
        MZ mz3 = new MZ(strPU2, i22, i22);
        int i23 = 1542198281 ^ 1106879164;
        short sUU5 = (short) (C0478xe.UU() ^ ((i23 | (-437629751)) & ((~i23) | (~(-437629751)))));
        int[] iArr5 = new int["f[%ES".length()];
        Xr xr5 = new Xr("f[%ES");
        short s9 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[s9] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (sUU5 + s9));
            int i24 = 1;
            while (i24 != 0) {
                int i25 = s9 ^ i24;
                i24 = (s9 & i24) << 1;
                s9 = i25 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr5, 0, s9);
        int i26 = 1813363085 ^ 246333554;
        int i27 = (i26 | (-1656430134)) & ((~i26) | (~(-1656430134)));
        int i28 = 257457122 ^ 867963490;
        int i29 = ((~(-1021590136)) & i28) | ((~i28) & (-1021590136));
        int iUU8 = Bf.UU();
        short s10 = (short) (((~i27) & iUU8) | ((~iUU8) & i27));
        short sUU6 = (short) (Bf.UU() ^ i29);
        int[] iArr6 = new int["6!".length()];
        Xr xr6 = new Xr("6!");
        short s11 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6) - ((s10 & s11) + (s10 | s11));
            int i30 = sUU6;
            while (i30 != 0) {
                int i31 = iBj4 ^ i30;
                i30 = (iBj4 & i30) << 1;
                iBj4 = i31;
            }
            iArr6[s11] = abstractC0283bUUU6.kj(iBj4);
            int i32 = 1;
            while (i32 != 0) {
                int i33 = s11 ^ i32;
                i32 = (s11 & i32) << 1;
                s11 = i33 == true ? 1 : 0;
            }
        }
        String str4 = new String(iArr6, 0, s11);
        try {
            Class<?> cls3 = Class.forName(str3);
            Field field3 = 0 != 0 ? cls3.getField(str4) : cls3.getDeclaredField(str4);
            field3.setAccessible(true);
            field3.set(null, mz3);
        } catch (Throwable th3) {
        }
        bU = kU();
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Throwable] */
    private MZ(String str, int i, int i2) {
        int iUU = Xe.UU();
        int i3 = (iUU | 430316216) & ((~iUU) | (~430316216));
        int i4 = (2070385005 | 1023002326) & ((~2070385005) | (~1023002326));
        int i5 = (i4 | (-1201547512)) & ((~i4) | (~(-1201547512)));
        short sUU = (short) (C0478xe.UU() ^ i3);
        int iUU2 = C0478xe.UU();
        short s = (short) ((iUU2 | i5) & ((~iUU2) | (~i5)));
        int[] iArr = new int["'\u0019~<f".length()];
        Xr xr = new Xr("'\u0019~<f");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i6 = s2 * s;
            iArr[s2] = abstractC0283bUUU.kj((((~sUU) & i6) | ((~i6) & sUU)) + iBj);
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s2 ^ i7;
                i7 = (s2 & i7) << 1;
                s2 = i8 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s2);
        int i9 = (1285300485 ^ 995595840) ^ 2009839492;
        int iUU3 = ZK.UU();
        String strVU = C0520zr.VU("\u0012d", (short) (((~i9) & iUU3) | ((~iUU3) & i9)));
        Integer numValueOf = Integer.valueOf(i2);
        try {
            Class<?> cls = Class.forName(str2);
            Field field = 0 != 0 ? cls.getField(strVU) : cls.getDeclaredField(strVU);
            field.setAccessible(true);
            field.set(this, numValueOf);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v64, types: [java.lang.Throwable] */
    private static /* synthetic */ MZ[] kU() {
        Object obj;
        Object obj2;
        Object obj3;
        int iUU = qd.UU();
        int i = 212996894 ^ 686083296;
        MZ[] mzArr = new MZ[((~i) & iUU) | ((~iUU) & i)];
        int iUU2 = GZ.UU();
        int i2 = ((~(-9100843)) & 760062167) | ((~760062167) & (-9100843));
        String strKU = C0317gZ.KU("\bzB`l", (short) (KK.UU() ^ (((~i2) & iUU2) | ((~iUU2) & i2))));
        short sUU = (short) (qd.UU() ^ (951424716 ^ (-951433345)));
        int[] iArr = new int["|i".length()];
        Xr xr = new Xr("|i");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj((sUU ^ s) + abstractC0283bUUU.bj(iHm));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s ^ i3;
                i3 = (s & i3) << 1;
                s = i4 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s);
        try {
            Class<?> cls = Class.forName(strKU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        mzArr[0] = (MZ) obj;
        int i5 = (((~1131022566) & 798361550) | ((~798361550) & 1131022566)) ^ 1828481207;
        int i6 = 26339565 ^ 304752814;
        int i7 = ((~331061108) & i6) | ((~i6) & 331061108);
        int iUU3 = ZK.UU();
        short s2 = (short) ((iUU3 | i5) & ((~iUU3) | (~i5)));
        int iUU4 = ZK.UU();
        short s3 = (short) (((~i7) & iUU4) | ((~iUU4) & i7));
        int[] iArr2 = new int[":-t\u0013\u001f".length()];
        Xr xr2 = new Xr(":-t\u0013\u001f");
        int i8 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s4 = s2;
            int i9 = i8;
            while (i9 != 0) {
                int i10 = s4 ^ i9;
                i9 = (s4 & i9) << 1;
                s4 = i10 == true ? 1 : 0;
            }
            iArr2[i8] = abstractC0283bUUU2.kj((s4 + iBj) - s3);
            i8 = (i8 & 1) + (i8 | 1);
        }
        String str2 = new String(iArr2, 0, i8);
        int i11 = ((~(-1751495256)) & 1751492048) | ((~1751492048) & (-1751495256));
        int iUU5 = Xe.UU();
        short s5 = (short) (((~i11) & iUU5) | ((~iUU5) & i11));
        int[] iArr3 = new int["#.".length()];
        Xr xr3 = new Xr("#.");
        int i12 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i13 = s5 + s5 + s5;
            int i14 = i12;
            while (i14 != 0) {
                int i15 = i13 ^ i14;
                i14 = (i13 & i14) << 1;
                i13 = i15;
            }
            iArr3[i12] = abstractC0283bUUU3.kj(iBj2 - i13);
            i12 = (i12 & 1) + (i12 | 1);
        }
        String str3 = new String(iArr3, 0, i12);
        try {
            Class<?> cls2 = Class.forName(str2);
            Field field2 = 0 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
            field2.setAccessible(true);
            obj2 = field2.get(null);
        } catch (Throwable th2) {
            obj2 = null;
        }
        mzArr[1] = (MZ) obj2;
        int i16 = (353077372 ^ 1945803165) ^ (-1727101787);
        int i17 = (((~2123078935) & 730394605) | ((~730394605) & 2123078935)) ^ (-1426280441);
        int iUU6 = Bf.UU();
        short s6 = (short) (((~i16) & iUU6) | ((~iUU6) & i16));
        short sUU2 = (short) (Bf.UU() ^ i17);
        int[] iArr4 = new int["cV\u001e<H".length()];
        Xr xr4 = new Xr("cV\u001e<H");
        int i18 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            int i19 = s6 + i18;
            while (iBj3 != 0) {
                int i20 = i19 ^ iBj3;
                iBj3 = (i19 & iBj3) << 1;
                i19 = i20;
            }
            iArr4[i18] = abstractC0283bUUU4.kj(i19 + sUU2);
            i18++;
        }
        String str4 = new String(iArr4, 0, i18);
        String strBU = C0470xS.bU("1\u001c", (short) (qd.UU() ^ ((735243320 | (-735232510)) & ((~735243320) | (~(-735232510))))));
        try {
            Class<?> cls3 = Class.forName(str4);
            Field field3 = 0 != 0 ? cls3.getField(strBU) : cls3.getDeclaredField(strBU);
            field3.setAccessible(true);
            obj3 = field3.get(null);
        } catch (Throwable th3) {
            obj3 = null;
        }
        mzArr[((~2099778510) & 2099778508) | ((~2099778508) & 2099778510)] = (MZ) obj3;
        return mzArr;
    }

    @Override // java.lang.Enum
    public String toString() {
        Object obj;
        int iUU = C0478xe.UU();
        int i = 1483979395 ^ 1446467638;
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int iUU2 = GZ.UU();
        String strGU = ServiceConnectionC0361kT.gU("\u001b\u000eUs\u007f", (short) (((~i2) & iUU2) | ((~iUU2) & i2)));
        int iUU3 = KK.UU();
        int i3 = ((~768438100) & 1001763419) | ((~1001763419) & 768438100);
        short sUU = (short) (C0333iU.UU() ^ ((iUU3 | i3) & ((~iUU3) | (~i3))));
        int[] iArr = new int["\u001b\u001a".length()];
        Xr xr = new Xr("\u001b\u001a");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i5 = (sUU & sUU) + (sUU | sUU);
            int i6 = (i5 & i4) + (i5 | i4);
            while (iBj != 0) {
                int i7 = i6 ^ iBj;
                iBj = (i6 & iBj) << 1;
                i6 = i7;
            }
            iArr[i4] = abstractC0283bUUU.kj(i6);
            int i8 = 1;
            while (i8 != 0) {
                int i9 = i4 ^ i8;
                i8 = (i4 & i8) << 1;
                i4 = i9;
            }
        }
        String str = new String(iArr, 0, i4);
        try {
            Class<?> cls = Class.forName(strGU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        return String.valueOf(((Integer) obj).intValue());
    }
}
