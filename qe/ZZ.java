package qe;

import java.lang.reflect.Field;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ZZ extends Thread {
    int[] KU;
    int UU;
    int bU;
    yb gU;
    int kU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v134, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v81, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v99, types: [java.lang.Throwable] */
    public ZZ(int i, yb ybVar, int i2, int i3, int[] iArr) {
        String strQU = LK.qU("m6TU#", (short) (ZK.UU() ^ ((347687041 | 347693008) & ((~347687041) | (~347693008)))), (short) (ZK.UU() ^ ((671900734 | 671907546) & ((~671900734) | (~671907546)))));
        int i4 = 214135251 ^ (-214109302);
        int iUU = C0333iU.UU() ^ 953463249;
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | i4) & ((~iUU2) | (~i4)));
        int iUU3 = qd.UU();
        String strBU = C0368kv.BU("+,", s, (short) ((iUU3 | iUU) & ((~iUU3) | (~iUU))));
        Integer numValueOf = Integer.valueOf(i);
        try {
            Class<?> cls = Class.forName(strQU);
            Field field = 0 != 0 ? cls.getField(strBU) : cls.getDeclaredField(strBU);
            field.setAccessible(true);
            field.set(this, numValueOf);
        } catch (Throwable th) {
        }
        short sUU = (short) (Xe.UU() ^ (((~(-466570775)) & 466569658) | ((~466569658) & (-466570775))));
        int[] iArr2 = new int["m`(SR".length()];
        Xr xr = new Xr("m`(SR");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i6 = (sUU & sUU) + (sUU | sUU) + sUU;
            int i7 = i5;
            while (i7 != 0) {
                int i8 = i6 ^ i7;
                i7 = (i6 & i7) << 1;
                i6 = i8;
            }
            while (iBj != 0) {
                int i9 = i6 ^ iBj;
                iBj = (i6 & iBj) << 1;
                i6 = i9;
            }
            iArr2[i5] = abstractC0283bUUU.kj(i6);
            i5++;
        }
        String str = new String(iArr2, 0, i5);
        int i10 = (2103621381 | 917537085) & ((~2103621381) | (~917537085));
        int i11 = (i10 | 1272060233) & ((~i10) | (~1272060233));
        int iUU4 = GZ.UU();
        short s2 = (short) (((~i11) & iUU4) | ((~iUU4) & i11));
        int[] iArr3 = new int["[\"".length()];
        Xr xr2 = new Xr("[\"");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            short s5 = s2;
            int i12 = s2;
            while (i12 != 0) {
                int i13 = s5 ^ i12;
                i12 = (s5 & i12) << 1;
                s5 = i13 == true ? 1 : 0;
            }
            int i14 = (s5 & s3) + (s5 | s3);
            iArr3[s3] = abstractC0283bUUU2.kj(((s4 | i14) & ((~s4) | (~i14))) + iBj2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str2 = new String(iArr3, 0, s3);
        try {
            Class<?> cls2 = Class.forName(str);
            Field field2 = 0 != 0 ? cls2.getField(str2) : cls2.getDeclaredField(str2);
            field2.setAccessible(true);
            field2.set(this, ybVar);
        } catch (Throwable th2) {
        }
        int i15 = (360210737 ^ 622046436) ^ (-812375489);
        int i16 = (1055698380 | 333643345) & ((~1055698380) | (~333643345));
        int i17 = (i16 | (-755919716)) & ((~i16) | (~(-755919716)));
        int iUU5 = C0478xe.UU();
        short s6 = (short) (((~i15) & iUU5) | ((~iUU5) & i15));
        int iUU6 = C0478xe.UU();
        short s7 = (short) (((~i17) & iUU6) | ((~iUU6) & i17));
        int[] iArr4 = new int["1]*2:".length()];
        Xr xr3 = new Xr("1]*2:");
        int i18 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr4[i18] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (C0495yd.UU[i18 % C0495yd.UU.length] ^ ((i18 * s7) + s6)));
            i18++;
        }
        String str3 = new String(iArr4, 0, i18);
        short sUU2 = (short) (Xe.UU() ^ (595951212 ^ (-595930456)));
        int[] iArr5 = new int["\u001f\n".length()];
        Xr xr4 = new Xr("\u001f\n");
        short s8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr5[s8] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((sUU2 & s8) + (sUU2 | s8)));
            int i19 = 1;
            while (i19 != 0) {
                int i20 = s8 ^ i19;
                i19 = (s8 & i19) << 1;
                s8 = i20 == true ? 1 : 0;
            }
        }
        String str4 = new String(iArr5, 0, s8);
        Integer numValueOf2 = Integer.valueOf(i2);
        try {
            Class<?> cls3 = Class.forName(str3);
            Field field3 = 0 != 0 ? cls3.getField(str4) : cls3.getDeclaredField(str4);
            field3.setAccessible(true);
            field3.set(this, numValueOf2);
        } catch (Throwable th3) {
        }
        int i21 = ((~752404287) & 752387529) | ((~752387529) & 752404287);
        int i22 = ((~1705258037) & 758374284) | ((~758374284) & 1705258037);
        int i23 = ((~1217897600) & i22) | ((~i22) & 1217897600);
        int iUU7 = C0333iU.UU();
        short s9 = (short) ((iUU7 | i21) & ((~iUU7) | (~i21)));
        int iUU8 = C0333iU.UU();
        String strXU = ServiceConnectionC0361kT.XU("_T\u001eKL", s9, (short) ((iUU8 | i23) & ((~iUU8) | (~i23))));
        int i24 = 541360026 ^ 541358004;
        int i25 = (955049904 | 1610762944) & ((~955049904) | (~1610762944));
        int i26 = ((~1492034677) & i25) | ((~i25) & 1492034677);
        int iUU9 = GZ.UU();
        String strJU = TL.JU("w(", (short) ((iUU9 | i24) & ((~iUU9) | (~i24))), (short) (GZ.UU() ^ i26));
        Integer numValueOf3 = Integer.valueOf(i3);
        try {
            Class<?> cls4 = Class.forName(strXU);
            Field field4 = 0 != 0 ? cls4.getField(strJU) : cls4.getDeclaredField(strJU);
            field4.setAccessible(true);
            field4.set(this, numValueOf3);
        } catch (Throwable th4) {
        }
        int i27 = ((~1408826989) & 389518556) | ((~389518556) & 1408826989);
        int i28 = ((~(-1154423612)) & i27) | ((~i27) & (-1154423612));
        int iUU10 = C0478xe.UU();
        String strVU = C0520zr.VU("v V_\u0018", (short) (((~i28) & iUU10) | ((~iUU10) & i28)));
        int i29 = (1791373067 | (-1791381711)) & ((~1791373067) | (~(-1791381711)));
        int iUU11 = Bf.UU();
        short s10 = (short) (((~i29) & iUU11) | ((~iUU11) & i29));
        int[] iArr6 = new int["\u001f(".length()];
        Xr xr5 = new Xr("\u001f(");
        short s11 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i30 = s10 + s11;
            while (iBj3 != 0) {
                int i31 = i30 ^ iBj3;
                iBj3 = (i30 & iBj3) << 1;
                i30 = i31;
            }
            iArr6[s11] = abstractC0283bUUU5.kj(i30);
            int i32 = 1;
            while (i32 != 0) {
                int i33 = s11 ^ i32;
                i32 = (s11 & i32) << 1;
                s11 = i33 == true ? 1 : 0;
            }
        }
        String str5 = new String(iArr6, 0, s11);
        try {
            Class<?> cls5 = Class.forName(strVU);
            Field field5 = 0 != 0 ? cls5.getField(str5) : cls5.getDeclaredField(str5);
            field5.setAccessible(true);
            field5.set(this, iArr);
        } catch (Throwable th5) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    public int fk() {
        Object obj;
        int iUU = Xe.UU();
        int i = (158576684 | 282459769) & ((~158576684) | (~282459769));
        short sUU = (short) (Bf.UU() ^ (((~i) & iUU) | ((~iUU) & i)));
        int[] iArr = new int["{n6a`".length()];
        Xr xr = new Xr("{n6a`");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = sUU + sUU;
            int i4 = i2;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            i2++;
        }
        String str = new String(iArr, 0, i2);
        int iUU2 = ZK.UU();
        int i6 = ((~(-1651601238)) & iUU2) | ((~iUU2) & (-1651601238));
        int iUU3 = C0478xe.UU();
        short s = (short) (((~i6) & iUU3) | ((~iUU3) & i6));
        int[] iArr2 = new int["VU".length()];
        Xr xr2 = new Xr("VU");
        short s2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s2] = abstractC0283bUUU2.kj(((s | s2) & ((~s) | (~s2))) + abstractC0283bUUU2.bj(iHm2));
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str2 = new String(iArr2, 0, s2);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        return ((Integer) obj).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v142, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v176, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.lang.Throwable] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int iUU = ZK.UU();
        int i = (361225773 | (-2012655903)) & ((~361225773) | (~(-2012655903)));
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int iUU2 = C0478xe.UU();
        int i3 = 1583898288 ^ (-1345120824);
        int i4 = (iUU2 | i3) & ((~iUU2) | (~i3));
        short sUU = (short) (Bf.UU() ^ i2);
        int iUU3 = Bf.UU();
        short s = (short) (((~i4) & iUU3) | ((~iUU3) & i4));
        int[] iArr = new int["]P\u0018CB".length()];
        Xr xr = new Xr("]P\u0018CB");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i6 = i5;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
            iArr[i5] = abstractC0283bUUU.kj((s2 + iBj) - s);
            i5 = (i5 & 1) + (i5 | 1);
        }
        String str = new String(iArr, 0, i5);
        int iUU4 = Bf.UU() ^ (1394746222 ^ (-361684031));
        int iUU5 = KK.UU();
        short s3 = (short) (((~iUU4) & iUU5) | ((~iUU5) & iUU4));
        int[] iArr2 = new int["CD".length()];
        Xr xr2 = new Xr("CD");
        int i8 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i9 = (s3 & s3) + (s3 | s3);
            int i10 = (i9 & s3) + (i9 | s3);
            int i11 = i8;
            while (i11 != 0) {
                int i12 = i10 ^ i11;
                i11 = (i10 & i11) << 1;
                i10 = i12;
            }
            iArr2[i8] = abstractC0283bUUU2.kj(iBj2 - i10);
            i8 = (i8 & 1) + (i8 | 1);
        }
        String str2 = new String(iArr2, 0, i8);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i13 = (65570165 | 65600155) & ((~65570165) | (~65600155));
        int i14 = ((~1760805318) & 1422683355) | ((~1422683355) & 1760805318);
        int i15 = ((~1010821814) & i14) | ((~i14) & 1010821814);
        int iUU6 = ZK.UU();
        short s4 = (short) (((~i13) & iUU6) | ((~iUU6) & i13));
        short sUU2 = (short) (ZK.UU() ^ i15);
        int[] iArr3 = new int["\u0019\fS~}".length()];
        Xr xr3 = new Xr("\u0019\fS~}");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s5] = abstractC0283bUUU3.kj((s4 & s5) + (s4 | s5) + abstractC0283bUUU3.bj(iHm3) + sUU2);
            int i16 = 1;
            while (i16 != 0) {
                int i17 = s5 ^ i16;
                i16 = (s5 & i16) << 1;
                s5 = i17 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr3, 0, s5);
        short sUU3 = (short) (ZK.UU() ^ (((957850335 | 291797107) & ((~957850335) | (~291797107))) ^ 678686550));
        int[] iArr4 = new int["\fz".length()];
        Xr xr4 = new Xr("\fz");
        int i18 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int i19 = (sUU3 & sUU3) + (sUU3 | sUU3);
            iArr4[i18] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((i19 & i18) + (i19 | i18)));
            i18 = (i18 & 1) + (i18 | 1);
        }
        String str4 = new String(iArr4, 0, i18);
        try {
            Class<?> cls2 = Class.forName(str3);
            Field field2 = 0 != 0 ? cls2.getField(str4) : cls2.getDeclaredField(str4);
            field2.setAccessible(true);
            obj2 = field2.get(this);
        } catch (Throwable th2) {
            obj2 = null;
        }
        yb ybVar = (yb) obj2;
        int i20 = ((~1172550550) & 618931855) | ((~618931855) & 1172550550);
        int i21 = (i20 | (-1627884450)) & ((~i20) | (~(-1627884450)));
        int i22 = 1645008458 ^ 1235192586;
        int i23 = (i22 | (-731085871)) & ((~i22) | (~(-731085871)));
        int iUU7 = KK.UU();
        short s6 = (short) (((~i21) & iUU7) | ((~iUU7) & i21));
        int iUU8 = KK.UU();
        String strJU = XW.jU("\u0005Zj\rN", s6, (short) ((iUU8 | i23) & ((~iUU8) | (~i23))));
        int i24 = ((~(-983391168)) & 983390784) | ((~983390784) & (-983391168));
        int iUU9 = Xe.UU();
        short s7 = (short) (((~i24) & iUU9) | ((~iUU9) & i24));
        int[] iArr5 = new int["u^".length()];
        Xr xr5 = new Xr("u^");
        short s8 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[s8] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (s7 ^ s8));
            s8 = (s8 & 1) + (s8 | 1);
        }
        String str5 = new String(iArr5, 0, s8);
        try {
            Class<?> cls3 = Class.forName(strJU);
            Field field3 = 0 != 0 ? cls3.getField(str5) : cls3.getDeclaredField(str5);
            field3.setAccessible(true);
            obj3 = field3.get(this);
        } catch (Throwable th3) {
            obj3 = null;
        }
        int iIntValue2 = ((Integer) obj3).intValue();
        int i25 = 1031189189 ^ 934731427;
        int i26 = (i25 | 180380858) & ((~i25) | (~180380858));
        int i27 = ((~329169932) & 329183470) | ((~329183470) & 329169932);
        int iUU10 = ZK.UU();
        short s9 = (short) (((~i26) & iUU10) | ((~iUU10) & i26));
        int iUU11 = ZK.UU();
        short s10 = (short) (((~i27) & iUU11) | ((~iUU11) & i27));
        int[] iArr6 = new int["#-o\u0012\f".length()];
        Xr xr6 = new Xr("#-o\u0012\f");
        int i28 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[i28] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - ((i28 * s10) ^ s9));
            i28++;
        }
        String str6 = new String(iArr6, 0, i28);
        int i29 = (1949740125 | 293519590) & ((~1949740125) | (~293519590));
        int i30 = (i29 | (-1699242294)) & ((~i29) | (~(-1699242294)));
        int i31 = 884956986 ^ (-884940559);
        int iUU12 = Xe.UU();
        short s11 = (short) ((iUU12 | i30) & ((~iUU12) | (~i30)));
        int iUU13 = Xe.UU();
        short s12 = (short) ((iUU13 | i31) & ((~iUU13) | (~i31)));
        int[] iArr7 = new int["ym".length()];
        Xr xr7 = new Xr("ym");
        int i32 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj3 = abstractC0283bUUU7.bj(iHm7);
            short s13 = s11;
            int i33 = i32;
            while (i33 != 0) {
                int i34 = s13 ^ i33;
                i33 = (s13 & i33) << 1;
                s13 = i34 == true ? 1 : 0;
            }
            iArr7[i32] = abstractC0283bUUU7.kj((iBj3 - s13) - s12);
            int i35 = 1;
            while (i35 != 0) {
                int i36 = i32 ^ i35;
                i35 = (i32 & i35) << 1;
                i32 = i36;
            }
        }
        String str7 = new String(iArr7, 0, i32);
        try {
            Class<?> cls4 = Class.forName(str6);
            Field field4 = 0 != 0 ? cls4.getField(str7) : cls4.getDeclaredField(str7);
            field4.setAccessible(true);
            obj4 = field4.get(this);
        } catch (Throwable th4) {
            obj4 = null;
        }
        int iIntValue3 = ((Integer) obj4).intValue();
        int i37 = ((~(-443958204)) & 443970304) | ((~443970304) & (-443958204));
        int iUU14 = qd.UU();
        short s14 = (short) (((~i37) & iUU14) | ((~iUU14) & i37));
        int[] iArr8 = new int["aT\u001cGF".length()];
        Xr xr8 = new Xr("aT\u001cGF");
        int i38 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int i39 = s14 + s14;
            iArr8[i38] = abstractC0283bUUU8.kj((i39 & s14) + (i39 | s14) + i38 + abstractC0283bUUU8.bj(iHm8));
            i38 = (i38 & 1) + (i38 | 1);
        }
        String str8 = new String(iArr8, 0, i38);
        int i40 = 1999931166 ^ (-1999942025);
        int iUU15 = C0478xe.UU();
        String strXU = Lq.xU("/\u0011", (short) (((~i40) & iUU15) | ((~iUU15) & i40)));
        try {
            Class<?> cls5 = Class.forName(str8);
            Field field5 = 0 != 0 ? cls5.getField(strXU) : cls5.getDeclaredField(strXU);
            field5.setAccessible(true);
            obj5 = field5.get(this);
        } catch (Throwable th5) {
            obj5 = null;
        }
        int iBU = vf.bU(iIntValue, ybVar, iIntValue2, iIntValue3, (int[]) obj5);
        int i41 = ((~(-503379313)) & 503359632) | ((~503359632) & (-503379313));
        int iUU16 = Bf.UU();
        String strPU = LX.pU("5\u000bmX\u0016", (short) ((iUU16 | i41) & ((~iUU16) | (~i41))), (short) (Bf.UU() ^ ((765740569 ^ 2071523768) ^ (-1457302416))));
        int i42 = ((~1955103397) & 1895104480) | ((~1895104480) & 1955103397);
        int i43 = ((~75254964) & i42) | ((~i42) & 75254964);
        int iUU17 = C0333iU.UU();
        String strUU = C0470xS.UU("~\u007f", (short) ((iUU17 | i43) & ((~iUU17) | (~i43))));
        Integer numValueOf = Integer.valueOf(iBU);
        try {
            Class<?> cls6 = Class.forName(strPU);
            Field field6 = 0 != 0 ? cls6.getField(strUU) : cls6.getDeclaredField(strUU);
            field6.setAccessible(true);
            field6.set(this, numValueOf);
        } catch (Throwable th6) {
        }
    }
}
