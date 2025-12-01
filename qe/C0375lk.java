package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.Arrays;

/* renamed from: qe.lk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0375lk implements InterfaceC0517ze {
    private final Qg UU;
    private final int[] bU;

    public C0375lk(byte[] bArr, Qg qg) throws Throwable {
        this.UU = qg;
        Object[] objArr = {bArr};
        int i = (515793648 | 515770328) & ((~515793648) | (~515770328));
        int iUU = GZ.UU();
        Method declaredMethod = Class.forName(C0520zr.VU("/lA1f", (short) (qd.UU() ^ (735473935 ^ (-735454785))))).getDeclaredMethod(ServiceConnectionC0361kT.gU(")\u0012", (short) (((~i) & iUU) | ((~iUU) & i))), byte[].class);
        try {
            declaredMethod.setAccessible(true);
            this.bU = (int[]) declaredMethod.invoke(this, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    private int UU(int i, int i2) {
        int i3 = i << i2;
        int i4 = i >>> ((this.UU.KU * 8) - i2);
        return (i3 + i4) - (i3 & i4);
    }

    private int bU(int i, int i2) {
        int i3 = i >>> i2;
        int i4 = i << ((this.UU.KU * 8) - i2);
        return (i3 + i4) - (i3 & i4);
    }

    private int[] kU(byte[] bArr) throws Throwable {
        Qg qg = this.UU;
        int iUU = KK.UU();
        int i = ((~(-377008762)) & iUU) | ((~iUU) & (-377008762));
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | i) & ((~iUU2) | (~i)));
        int[] iArr = new int["\n|Df{".length()];
        Xr xr = new Xr("\n|Df{");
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
            int i5 = s2 + i2;
            iArr[i2] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
            i2++;
        }
        Class<?> cls = Class.forName(new String(iArr, 0, i2));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int i6 = ((~(-1788252701)) & 1788268964) | ((~1788268964) & (-1788252701));
        int iUU3 = KK.UU();
        short s3 = (short) ((iUU3 | i6) & ((~iUU3) | (~i6)));
        int[] iArr2 = new int["cv".length()];
        Xr xr2 = new Xr("cv");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i8 = ((~i7) & s3) | ((~s3) & i7);
            while (iBj2 != 0) {
                int i9 = i8 ^ iBj2;
                iBj2 = (i8 & iBj2) << 1;
                i8 = i9;
            }
            iArr2[i7] = abstractC0283bUUU2.kj(i8);
            i7++;
        }
        Method method = cls.getMethod(new String(iArr2, 0, i7), clsArr);
        try {
            method.setAccessible(true);
            int[] iArr3 = (int[]) method.invoke(qg, objArr);
            int length = iArr3.length;
            for (int i10 = 0; i10 < length; i10 = (i10 & 1) + (i10 | 1)) {
                if (bArr.length == iArr3[i10]) {
                    int i11 = this.UU.KU;
                    int length2 = bArr.length / i11;
                    int i12 = this.UU.bU;
                    int i13 = length2;
                    while (i13 != 0) {
                        int i14 = i12 ^ i13;
                        i13 = (i12 & i13) << 1;
                        i12 = i14;
                    }
                    int[] iArr4 = new int[(i12 & (-2)) + (i12 | (-2))];
                    int i15 = (length2 - 1) * i11;
                    int i16 = (1115456685 | (-1115479052)) & ((~1115456685) | (~(-1115479052)));
                    int i17 = (1167012213 | (-1167002193)) & ((~1167012213) | (~(-1167002193)));
                    int iUU4 = C0478xe.UU();
                    short s4 = (short) ((iUU4 | i16) & ((~iUU4) | (~i16)));
                    short sUU = (short) (C0478xe.UU() ^ i17);
                    int[] iArr5 = new int["1$k\f ".length()];
                    Xr xr3 = new Xr("1$k\f ");
                    int i18 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        int i19 = s4 + i18;
                        iArr5[i18] = abstractC0283bUUU3.kj(((i19 & iBj3) + (i19 | iBj3)) - sUU);
                        i18++;
                    }
                    Class<?> cls2 = Class.forName(new String(iArr5, 0, i18));
                    Class<?>[] clsArr2 = new Class[327356187 ^ 327356184];
                    clsArr2[0] = byte[].class;
                    clsArr2[1] = Integer.TYPE;
                    int i20 = 920774716 ^ 51687517;
                    clsArr2[((~905271395) & i20) | ((~i20) & 905271395)] = Integer.TYPE;
                    Object[] objArr2 = new Object[755804880 ^ 755804883];
                    objArr2[0] = bArr;
                    objArr2[1] = Integer.valueOf(i15);
                    objArr2[555351342 ^ 555351340] = Integer.valueOf(i11);
                    int i21 = ((~1353048308) & 810619772) | ((~810619772) & 1353048308);
                    Method declaredMethod = cls2.getDeclaredMethod(C0470xS.kU("`a", (short) (C0478xe.UU() ^ ((i21 | (-1626655063)) & ((~i21) | (~(-1626655063)))))), clsArr2);
                    try {
                        declaredMethod.setAccessible(true);
                        iArr4[0] = ((Integer) declaredMethod.invoke(null, objArr2)).intValue();
                        int[] iArr6 = new int[length2];
                        int i22 = 0;
                        while (i22 < (-1) + length2) {
                            int i23 = length2 - i22;
                            int i24 = ((i23 & (-2)) + (i23 | (-2))) * i11;
                            int i25 = 1711652901 ^ 1711651561;
                            int i26 = 287134479 ^ 287138075;
                            int iUU5 = GZ.UU();
                            short s5 = (short) (((~i25) & iUU5) | ((~iUU5) & i25));
                            int iUU6 = GZ.UU();
                            short s6 = (short) ((iUU6 | i26) & ((~iUU6) | (~i26)));
                            int[] iArr7 = new int["7*q\u0012&".length()];
                            Xr xr4 = new Xr("7*q\u0012&");
                            int i27 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                                int i28 = s5 + i27;
                                while (iBj4 != 0) {
                                    int i29 = i28 ^ iBj4;
                                    iBj4 = (i28 & iBj4) << 1;
                                    i28 = i29;
                                }
                                int i30 = s6;
                                while (i30 != 0) {
                                    int i31 = i28 ^ i30;
                                    i30 = (i28 & i30) << 1;
                                    i28 = i31;
                                }
                                iArr7[i27] = abstractC0283bUUU4.kj(i28);
                                i27++;
                            }
                            Class<?> cls3 = Class.forName(new String(iArr7, 0, i27));
                            Class<?>[] clsArr3 = new Class[(46205664 | 46205667) & ((~46205664) | (~46205667))];
                            clsArr3[0] = byte[].class;
                            clsArr3[1] = Integer.TYPE;
                            clsArr3[(589224042 ^ 1293108704) ^ 1846386056] = Integer.TYPE;
                            Object[] objArr3 = new Object[(348890570 | 348890569) & ((~348890570) | (~348890569))];
                            objArr3[0] = bArr;
                            objArr3[1] = Integer.valueOf(i24);
                            objArr3[((~1489230986) & 1489230984) | ((~1489230984) & 1489230986)] = Integer.valueOf(i11);
                            int i32 = (191791056 | 1442578367) & ((~191791056) | (~1442578367));
                            int i33 = (i32 | (-1586866174)) & ((~i32) | (~(-1586866174)));
                            int iUU7 = KK.UU();
                            short s7 = (short) ((iUU7 | i33) & ((~iUU7) | (~i33)));
                            int[] iArr8 = new int["KL".length()];
                            Xr xr5 = new Xr("KL");
                            int i34 = 0;
                            while (xr5.zm()) {
                                int iHm5 = xr5.hm();
                                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                int iBj5 = abstractC0283bUUU5.bj(iHm5);
                                s7 = s7;
                                int i35 = s7 + s7;
                                int i36 = i34;
                                while (i36 != 0) {
                                    int i37 = i35 ^ i36;
                                    i36 = (i35 & i36) << 1;
                                    i35 = i37;
                                }
                                iArr8[i34] = abstractC0283bUUU5.kj(iBj5 - i35);
                                i34 = (i34 & 1) + (i34 | 1);
                            }
                            Method declaredMethod2 = cls3.getDeclaredMethod(new String(iArr8, 0, i34), clsArr3);
                            try {
                                declaredMethod2.setAccessible(true);
                                iArr6[i22] = ((Integer) declaredMethod2.invoke(null, objArr3)).intValue();
                                int i38 = 1;
                                while (i38 != 0) {
                                    int i39 = i22 ^ i38;
                                    i38 = (i22 & i38) << 1;
                                    i22 = i39;
                                }
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        }
                        int i40 = 0;
                        while (true) {
                            int length3 = iArr4.length;
                            int i41 = -1;
                            while (i41 != 0) {
                                int i42 = length3 ^ i41;
                                i41 = (length3 & i41) << 1;
                                length3 = i42;
                            }
                            if (i40 >= length3) {
                                return iArr4;
                            }
                            int i43 = i40 + length2;
                            int i44 = -1;
                            while (i44 != 0) {
                                int i45 = i43 ^ i44;
                                i44 = (i43 & i44) << 1;
                                i43 = i45;
                            }
                            int i46 = i43 % length2;
                            int i47 = iArr6[i40 % length2];
                            int i48 = this.UU.UU;
                            int i49 = (((~730686542) & 292496034) | ((~292496034) & 730686542)) ^ 987897222;
                            int i50 = ((~794466497) & 1464362561) | ((~1464362561) & 794466497);
                            int i51 = (i50 | 2014488633) & ((~i50) | (~2014488633));
                            int iUU8 = ZK.UU();
                            Class<?> cls4 = Class.forName(XW.jU("\u0013\u0019\u0016Q>", (short) (((~i49) & iUU8) | ((~iUU8) & i49)), (short) (ZK.UU() ^ i51)));
                            Class<?>[] clsArr4 = new Class[(529164070 | 529164068) & ((~529164070) | (~529164068))];
                            clsArr4[0] = Integer.TYPE;
                            clsArr4[1] = Integer.TYPE;
                            Object[] objArr4 = new Object[1056096409 ^ 1056096411];
                            objArr4[0] = Integer.valueOf(i47);
                            objArr4[1] = Integer.valueOf(i48);
                            int i52 = 1180530603 ^ 1806424908;
                            int i53 = ((~(-771149137)) & i52) | ((~i52) & (-771149137));
                            int iUU9 = Bf.UU();
                            Method declaredMethod3 = cls4.getDeclaredMethod(uq.vU("se", (short) (((~i53) & iUU9) | ((~iUU9) & i53))), clsArr4);
                            try {
                                declaredMethod3.setAccessible(true);
                                int iIntValue = ((Integer) declaredMethod3.invoke(this, objArr4)).intValue();
                                int i54 = iArr4[i40];
                                while (i54 != 0) {
                                    int i55 = iIntValue ^ i54;
                                    i54 = (iIntValue & i54) << 1;
                                    iIntValue = i55;
                                }
                                iArr6[i46] = ((~i40) & iIntValue) | ((~iIntValue) & i40);
                                int i56 = 1;
                                int i57 = i40;
                                while (i56 != 0) {
                                    int i58 = i57 ^ i56;
                                    i56 = (i57 & i56) << 1;
                                    i57 = i58;
                                }
                                int i59 = iArr4[i40];
                                int i60 = this.UU.kU;
                                int i61 = 1784297934 ^ 996861031;
                                int i62 = ((~1362154911) & i61) | ((~i61) & 1362154911);
                                int i63 = ((~1545088839) & 1545092747) | ((~1545092747) & 1545088839);
                                int iUU10 = ZK.UU();
                                short s8 = (short) (((~i62) & iUU10) | ((~iUU10) & i62));
                                int iUU11 = ZK.UU();
                                short s9 = (short) (((~i63) & iUU11) | ((~iUU11) & i63));
                                int[] iArr9 = new int["N\u0014-=\u0015".length()];
                                Xr xr6 = new Xr("N\u0014-=\u0015");
                                int i64 = 0;
                                while (xr6.zm()) {
                                    int iHm6 = xr6.hm();
                                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                    iArr9[i64] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - ((i64 * s9) ^ s8));
                                    i64++;
                                }
                                Class<?> cls5 = Class.forName(new String(iArr9, 0, i64));
                                Class<?>[] clsArr5 = new Class[(1724592322 | 1724592320) & ((~1724592322) | (~1724592320))];
                                clsArr5[0] = Integer.TYPE;
                                clsArr5[1] = Integer.TYPE;
                                Object[] objArr5 = new Object[(((~324699348) & 692184972) | ((~692184972) & 324699348)) ^ 974873434];
                                objArr5[0] = Integer.valueOf(i59);
                                objArr5[1] = Integer.valueOf(i60);
                                int i65 = ((~(-689526090)) & 689531043) | ((~689531043) & (-689526090));
                                int i66 = 1173136162 ^ (-1173144693);
                                int iUU12 = qd.UU();
                                short s10 = (short) ((iUU12 | i65) & ((~iUU12) | (~i65)));
                                int iUU13 = qd.UU();
                                short s11 = (short) (((~i66) & iUU13) | ((~iUU13) & i66));
                                int[] iArr10 = new int["]^".length()];
                                Xr xr7 = new Xr("]^");
                                int i67 = 0;
                                while (xr7.zm()) {
                                    int iHm7 = xr7.hm();
                                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                    int iBj6 = abstractC0283bUUU7.bj(iHm7);
                                    short s12 = s10;
                                    int i68 = i67;
                                    while (i68 != 0) {
                                        int i69 = s12 ^ i68;
                                        i68 = (s12 & i68) << 1;
                                        s12 = i69 == true ? 1 : 0;
                                    }
                                    iArr10[i67] = abstractC0283bUUU7.kj((iBj6 - s12) - s11);
                                    i67 = (i67 & 1) + (i67 | 1);
                                }
                                Method declaredMethod4 = cls5.getDeclaredMethod(new String(iArr10, 0, i67), clsArr5);
                                try {
                                    declaredMethod4.setAccessible(true);
                                    int iIntValue2 = ((Integer) declaredMethod4.invoke(this, objArr5)).intValue();
                                    int i70 = iArr6[i46];
                                    iArr4[i57] = (iIntValue2 | i70) & ((~iIntValue2) | (~i70));
                                    i40 = (i40 & 1) + (i40 | 1);
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                }
                            } catch (InvocationTargetException e3) {
                                throw e3.getCause();
                            }
                        }
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            int i71 = (1269638759 ^ 1395593821) ^ 411198235;
            int iUU14 = ZK.UU();
            short s13 = (short) ((iUU14 | i71) & ((~iUU14) | (~i71)));
            int[] iArr11 = new int["$=PuBIFFp24m<:0i8.f".length()];
            Xr xr8 = new Xr("$=PuBIFFp24m<:0i8.f");
            int i72 = 0;
            while (xr8.zm()) {
                int iHm8 = xr8.hm();
                AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                int iBj7 = abstractC0283bUUU8.bj(iHm8);
                short s14 = s13;
                int i73 = s13;
                while (i73 != 0) {
                    int i74 = s14 ^ i73;
                    i73 = (s14 & i73) << 1;
                    s14 = i74 == true ? 1 : 0;
                }
                int i75 = s13;
                while (i75 != 0) {
                    int i76 = s14 ^ i75;
                    i75 = (s14 & i75) << 1;
                    s14 = i76 == true ? 1 : 0;
                }
                int i77 = i72;
                while (i77 != 0) {
                    int i78 = s14 ^ i77;
                    i77 = (s14 & i77) << 1;
                    s14 = i78 == true ? 1 : 0;
                }
                iArr11[i72] = abstractC0283bUUU8.kj((s14 & iBj7) + (s14 | iBj7));
                int i79 = 1;
                while (i79 != 0) {
                    int i80 = i72 ^ i79;
                    i79 = (i72 & i79) << 1;
                    i72 = i80;
                }
            }
            throw new IllegalArgumentException(sb.append(new String(iArr11, 0, i72)).append(Arrays.toString(iArr3)).append(Lq.xU("\u0012,\u0007`<n=4i[,\u0017", (short) (C0478xe.UU() ^ ((((~307420980) & 1465010852) | ((~1465010852) & 307420980)) ^ (-1157669124))))).toString());
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v289, types: [int] */
    /* JADX WARN: Type inference failed for: r1v131 */
    /* JADX WARN: Type inference failed for: r1v132 */
    @Override // qe.InterfaceC0517ze
    public int KvU(byte[] bArr, int i, byte[] bArr2, int i2) throws Throwable {
        int i3 = this.UU.KU;
        int iUU = GZ.UU();
        int i4 = ((~1047446337) & 329894696) | ((~329894696) & 1047446337);
        int i5 = ((~i4) & iUU) | ((~iUU) & i4);
        int i6 = (((~346128242) & 1600409398) | ((~1600409398) & 346128242)) ^ 1271231913;
        short sUU = (short) (C0333iU.UU() ^ i5);
        short sUU2 = (short) (C0333iU.UU() ^ i6);
        int[] iArr = new int["-Mak\\".length()];
        Xr xr = new Xr("-Mak\\");
        int i7 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i7 % C0495yd.UU.length];
            int i8 = i7 * sUU2;
            int i9 = (i8 & sUU) + (i8 | sUU);
            iArr[i7] = abstractC0283bUUU.kj(iBj - ((s | i9) & ((~s) | (~i9))));
            i7++;
        }
        Class<?> cls = Class.forName(new String(iArr, 0, i7));
        int iUU2 = Bf.UU();
        int i10 = 362709017 ^ 1395808981;
        Class<?>[] clsArr = new Class[(iUU2 | i10) & ((~iUU2) | (~i10))];
        clsArr[0] = byte[].class;
        clsArr[1] = Integer.TYPE;
        clsArr[C0333iU.UU() ^ (((~(-167501203)) & 825169283) | ((~825169283) & (-167501203)))] = Integer.TYPE;
        int iUU3 = Xe.UU();
        Object[] objArr = new Object[(iUU3 | (-430314910)) & ((~iUU3) | (~(-430314910)))];
        objArr[0] = bArr;
        objArr[1] = Integer.valueOf(i);
        int i11 = (1121891794 | 1134392517) & ((~1121891794) | (~1134392517));
        objArr[(i11 | 21217557) & ((~i11) | (~21217557))] = Integer.valueOf(i3);
        int i12 = 1519073408 ^ 960126960;
        int i13 = (i12 | 1672564441) & ((~i12) | (~1672564441));
        int iUU4 = ZK.UU();
        short s2 = (short) ((iUU4 | i13) & ((~iUU4) | (~i13)));
        int[] iArr2 = new int["i]".length()];
        Xr xr2 = new Xr("i]");
        int i14 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s3 = s2;
            int i15 = i14;
            while (i15 != 0) {
                int i16 = s3 ^ i15;
                i15 = (s3 & i15) << 1;
                s3 = i16 == true ? 1 : 0;
            }
            iArr2[i14] = abstractC0283bUUU2.kj(iBj2 - s3);
            i14++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, i14), clsArr);
        try {
            declaredMethod.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod.invoke(null, objArr)).intValue();
            int i17 = (i & i3) + (i | i3);
            int i18 = (((~1981450748) & 1278782987) | ((~1278782987) & 1981450748)) ^ 975316386;
            int i19 = (748356643 ^ 1147231822) ^ 1761238136;
            int iUU5 = GZ.UU();
            short s4 = (short) ((iUU5 | i18) & ((~iUU5) | (~i18)));
            int iUU6 = GZ.UU();
            short s5 = (short) ((iUU6 | i19) & ((~iUU6) | (~i19)));
            int[] iArr3 = new int[")\u001eg4 ".length()];
            Xr xr3 = new Xr(")\u001eg4 ");
            short s6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3) - ((s4 & s6) + (s4 | s6));
                iArr3[s6] = abstractC0283bUUU3.kj((iBj3 & s5) + (iBj3 | s5));
                int i20 = 1;
                while (i20 != 0) {
                    int i21 = s6 ^ i20;
                    i20 = (s6 & i20) << 1;
                    s6 = i21 == true ? 1 : 0;
                }
            }
            Class<?> cls2 = Class.forName(new String(iArr3, 0, s6));
            int i22 = 613272926 ^ 1142824169;
            Class<?>[] clsArr2 = new Class[((~1620300212) & i22) | ((~i22) & 1620300212)];
            clsArr2[0] = byte[].class;
            clsArr2[1] = Integer.TYPE;
            int i23 = ((~458317464) & 1366504980) | ((~1366504980) & 458317464);
            clsArr2[((~1243768974) & i23) | ((~i23) & 1243768974)] = Integer.TYPE;
            Object[] objArr2 = new Object[(1783209220 | 1783209223) & ((~1783209220) | (~1783209223))];
            objArr2[0] = bArr;
            objArr2[1] = Integer.valueOf(i17);
            int i24 = ((~171102518) & 1136214884) | ((~1136214884) & 171102518);
            objArr2[((~1233883728) & i24) | ((~i24) & 1233883728)] = Integer.valueOf(i3);
            int i25 = 366639539 ^ (-366638097);
            short sUU3 = (short) (KK.UU() ^ ((1121393163 | (-1121410885)) & ((~1121393163) | (~(-1121410885)))));
            int iUU7 = KK.UU();
            Method declaredMethod2 = cls2.getDeclaredMethod(TL.JU("XV", sUU3, (short) (((~i25) & iUU7) | ((~iUU7) & i25))), clsArr2);
            try {
                declaredMethod2.setAccessible(true);
                int iIntValue2 = ((Integer) declaredMethod2.invoke(null, objArr2)).intValue();
                int length = this.bU.length;
                int i26 = -1;
                while (i26 != 0) {
                    int i27 = length ^ i26;
                    i26 = (length & i26) << 1;
                    length = i27;
                }
                while (length >= 0) {
                    int i28 = iIntValue2 ^ iIntValue;
                    int i29 = this.UU.kU;
                    int i30 = ((~988152519) & 445653617) | ((~445653617) & 988152519);
                    int i31 = (i30 | (-544627285)) & ((~i30) | (~(-544627285)));
                    int iUU8 = Bf.UU();
                    short s7 = (short) ((iUU8 | i31) & ((~iUU8) | (~i31)));
                    int[] iArr4 = new int["\u0005'\u001e{\u001a".length()];
                    Xr xr4 = new Xr("\u0005'\u001e{\u001a");
                    int i32 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj4 = abstractC0283bUUU4.bj(iHm4);
                        short s8 = C0495yd.UU[i32 % C0495yd.UU.length];
                        int i33 = s7 + i32;
                        iArr4[i32] = abstractC0283bUUU4.kj(iBj4 - ((s8 | i33) & ((~s8) | (~i33))));
                        i32++;
                    }
                    Class<?> cls3 = Class.forName(new String(iArr4, 0, i32));
                    Class<?>[] clsArr3 = new Class[((~1495322877) & 1495322879) | ((~1495322879) & 1495322877)];
                    clsArr3[0] = Integer.TYPE;
                    clsArr3[1] = Integer.TYPE;
                    Object[] objArr3 = new Object[1288635497 ^ 1288635499];
                    objArr3[0] = Integer.valueOf(i28);
                    objArr3[1] = Integer.valueOf(i29);
                    int i34 = 666621017 ^ (-666616718);
                    int iUU9 = C0478xe.UU();
                    Method declaredMethod3 = cls3.getDeclaredMethod(ServiceConnectionC0361kT.gU("XJ", (short) ((iUU9 | i34) & ((~iUU9) | (~i34)))), clsArr3);
                    try {
                        declaredMethod3.setAccessible(true);
                        iIntValue = ((Integer) declaredMethod3.invoke(this, objArr3)).intValue();
                        int i35 = (this.bU[length] ^ iIntValue2) - iIntValue;
                        int i36 = this.UU.UU;
                        int i37 = (114655160 | (-114623699)) & ((~114655160) | (~(-114623699)));
                        int iUU10 = Xe.UU();
                        Class<?> cls4 = Class.forName(C0317gZ.KU("J=\u0005B@", (short) ((iUU10 | i37) & ((~iUU10) | (~i37)))));
                        Class<?>[] clsArr4 = new Class[((~248502834) & 248502832) | ((~248502832) & 248502834)];
                        clsArr4[0] = Integer.TYPE;
                        clsArr4[1] = Integer.TYPE;
                        int i38 = (2136093054 | 2044725372) & ((~2136093054) | (~2044725372));
                        Object[] objArr4 = new Object[((~112343296) & i38) | ((~i38) & 112343296)];
                        objArr4[0] = Integer.valueOf(i35);
                        objArr4[1] = Integer.valueOf(i36);
                        int i39 = ((~2097835760) & 1231552089) | ((~1231552089) & 2097835760);
                        int i40 = (i39 | (-879594615)) & ((~i39) | (~(-879594615)));
                        int iUU11 = KK.UU();
                        short s9 = (short) (((~i40) & iUU11) | ((~iUU11) & i40));
                        int[] iArr5 = new int["\n\t".length()];
                        Xr xr5 = new Xr("\n\t");
                        short s10 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj5 = abstractC0283bUUU5.bj(iHm5);
                            int i41 = s9 ^ s10;
                            iArr5[s10] = abstractC0283bUUU5.kj((i41 & iBj5) + (i41 | iBj5));
                            s10 = (s10 & 1) + (s10 | 1);
                        }
                        Method declaredMethod4 = cls4.getDeclaredMethod(new String(iArr5, 0, s10), clsArr4);
                        try {
                            declaredMethod4.setAccessible(true);
                            iIntValue2 = ((Integer) declaredMethod4.invoke(this, objArr4)).intValue();
                            length--;
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                }
                int i42 = (891962982 | 270352405) & ((~891962982) | (~270352405));
                int i43 = ((~(-624378905)) & i42) | ((~i42) & (-624378905));
                int i44 = 1734703099 ^ (-1734704675);
                int iUU12 = Xe.UU();
                short s11 = (short) (((~i43) & iUU12) | ((~iUU12) & i43));
                int iUU13 = Xe.UU();
                short s12 = (short) ((iUU13 | i44) & ((~iUU13) | (~i44)));
                int[] iArr6 = new int["K>\u0006OH".length()];
                Xr xr6 = new Xr("K>\u0006OH");
                int i45 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    iArr6[i45] = abstractC0283bUUU6.kj(((s11 + i45) + abstractC0283bUUU6.bj(iHm6)) - s12);
                    i45++;
                }
                Class<?> cls5 = Class.forName(new String(iArr6, 0, i45));
                int i46 = ((~1752982531) & 836694591) | ((~836694591) & 1752982531);
                Class<?>[] clsArr5 = new Class[(i46 | 1503827512) & ((~i46) | (~1503827512))];
                clsArr5[0] = Integer.TYPE;
                clsArr5[1] = byte[].class;
                int i47 = ((~1863276071) & 2135106610) | ((~2135106610) & 1863276071);
                clsArr5[(i47 | 273445399) & ((~i47) | (~273445399))] = Integer.TYPE;
                clsArr5[((~2025201300) & 2025201303) | ((~2025201303) & 2025201300)] = Integer.TYPE;
                int i48 = (345822741 | 29986279) & ((~345822741) | (~29986279));
                Object[] objArr5 = new Object[(i48 | 357915638) & ((~i48) | (~357915638))];
                objArr5[0] = Integer.valueOf(iIntValue);
                objArr5[1] = bArr2;
                int i49 = ((~126651967) & 846308432) | ((~846308432) & 126651967);
                objArr5[(i49 | 905783917) & ((~i49) | (~905783917))] = Integer.valueOf(i2);
                int i50 = (2103297838 | 249414664) & ((~2103297838) | (~249414664));
                objArr5[((~1937769253) & i50) | ((~i50) & 1937769253)] = Integer.valueOf(i3);
                int i51 = (1473353741 | 1173722229) & ((~1473353741) | (~1173722229));
                Method declaredMethod5 = cls5.getDeclaredMethod(C0470xS.kU("m\\", (short) (ZK.UU() ^ (((~304363017) & i51) | ((~i51) & 304363017)))), clsArr5);
                try {
                    declaredMethod5.setAccessible(true);
                    declaredMethod5.invoke(null, objArr5);
                    int i52 = (696812957 | 118016963) & ((~696812957) | (~118016963));
                    int i53 = (i52 | (-780161654)) & ((~i52) | (~(-780161654)));
                    int i54 = ((~16075934) & 2018975277) | ((~2018975277) & 16075934);
                    Class<?> cls6 = Class.forName(C0388nq.GU("\u0002t<\u0006~", (short) (qd.UU() ^ i53), (short) (qd.UU() ^ ((i54 | (-2023900124)) & ((~i54) | (~(-2023900124)))))));
                    Class<?>[] clsArr6 = new Class[(1391120503 ^ 1795862059) ^ 971013720];
                    clsArr6[0] = Integer.TYPE;
                    clsArr6[1] = byte[].class;
                    clsArr6[(1644034521 ^ 1753943551) ^ 158790692] = Integer.TYPE;
                    int i55 = 1539770040 ^ 253287299;
                    clsArr6[((~1423957304) & i55) | ((~i55) & 1423957304)] = Integer.TYPE;
                    int i56 = 1627030507 ^ 1249611882;
                    Object[] objArr6 = new Object[((~713102213) & i56) | ((~i56) & 713102213)];
                    objArr6[0] = Integer.valueOf(iIntValue2);
                    objArr6[1] = bArr2;
                    objArr6[((~626496723) & 626496721) | ((~626496721) & 626496723)] = Integer.valueOf(i2 + i3);
                    objArr6[(2109548838 | 2109548837) & ((~2109548838) | (~2109548837))] = Integer.valueOf(i3);
                    int i57 = ((1292243743 | 158313860) & ((~1292243743) | (~158313860))) ^ (-1147794799);
                    int iUU14 = C0478xe.UU();
                    short s13 = (short) ((iUU14 | i57) & ((~iUU14) | (~i57)));
                    int[] iArr7 = new int["O>".length()];
                    Xr xr7 = new Xr("O>");
                    int i58 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        iArr7[i58] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - ((s13 + s13) + i58));
                        i58++;
                    }
                    Method declaredMethod6 = cls6.getDeclaredMethod(new String(iArr7, 0, i58), clsArr6);
                    try {
                        declaredMethod6.setAccessible(true);
                        declaredMethod6.invoke(null, objArr6);
                        return i3 * 2;
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v208, types: [int] */
    /* JADX WARN: Type inference failed for: r0v293, types: [int] */
    /* JADX WARN: Type inference failed for: r0v298, types: [int] */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v130 */
    @Override // qe.InterfaceC0517ze
    public int cvU(byte[] bArr, int i, byte[] bArr2, int i2) throws Throwable {
        int i3 = this.UU.KU;
        int i4 = ((~213654676) & 719301166) | ((~719301166) & 213654676);
        int i5 = (i4 | 644058537) & ((~i4) | (~644058537));
        int iUU = ZK.UU();
        int i6 = (iUU | 1651587898) & ((~iUU) | (~1651587898));
        short sUU = (short) (C0333iU.UU() ^ i5);
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | i6) & ((~iUU2) | (~i6)));
        int[] iArr = new int["?>Y\u0002f".length()];
        Xr xr = new Xr("?>Y\u0002f");
        int i7 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i8 = (sUU & sUU) + (sUU | sUU);
            int i9 = i7 * s;
            int i10 = C0495yd.UU[i7 % C0495yd.UU.length] ^ ((i8 & i9) + (i8 | i9));
            iArr[i7] = abstractC0283bUUU.kj((i10 & iBj) + (i10 | iBj));
            i7++;
        }
        Class<?> cls = Class.forName(new String(iArr, 0, i7));
        int iUU3 = KK.UU();
        Class<?>[] clsArr = new Class[(iUU3 | 377004651) & ((~iUU3) | (~377004651))];
        clsArr[0] = byte[].class;
        clsArr[1] = Integer.TYPE;
        int i11 = 82471630 ^ 1664102725;
        clsArr[(i11 | 1742363529) & ((~i11) | (~1742363529))] = Integer.TYPE;
        Object[] objArr = new Object[(1261007763 | 1261007760) & ((~1261007763) | (~1261007760))];
        objArr[0] = bArr;
        objArr[1] = Integer.valueOf(i);
        objArr[(931435850 | 931435848) & ((~931435850) | (~931435848))] = Integer.valueOf(i3);
        int iUU4 = GZ.UU() ^ (((~(-1078101915)) & 1837488198) | ((~1837488198) & (-1078101915)));
        int iUU5 = Xe.UU();
        short s2 = (short) (((~iUU4) & iUU5) | ((~iUU5) & iUU4));
        int[] iArr2 = new int[",\u001e".length()];
        Xr xr2 = new Xr(",\u001e");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s2 ^ s3));
            s3 = (s3 & 1) + (s3 | 1);
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, s3), clsArr);
        try {
            declaredMethod.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod.invoke(null, objArr)).intValue();
            Class<?> cls2 = Class.forName(LK.qU("'\u0004\u0014K}", (short) (C0333iU.UU() ^ ((754787019 | 754782603) & ((~754787019) | (~754782603)))), (short) (C0333iU.UU() ^ ((1401421185 | 1401417245) & ((~1401421185) | (~1401417245))))));
            int i12 = (230567826 | 291823705) & ((~230567826) | (~291823705));
            Class<?>[] clsArr2 = new Class[(i12 | 484102088) & ((~i12) | (~484102088))];
            clsArr2[0] = byte[].class;
            clsArr2[1] = Integer.TYPE;
            clsArr2[(933270422 | 933270420) & ((~933270422) | (~933270420))] = Integer.TYPE;
            Object[] objArr2 = new Object[((~176218171) & 176218168) | ((~176218168) & 176218171)];
            objArr2[0] = bArr;
            objArr2[1] = Integer.valueOf(i + i3);
            objArr2[((~19863883) & 19863881) | ((~19863881) & 19863883)] = Integer.valueOf(i3);
            int i13 = (197679260 | (-197671243)) & ((~197679260) | (~(-197671243)));
            int i14 = ((~2105370672) & 87086612) | ((~87086612) & 2105370672);
            int i15 = ((~(-2018353481)) & i14) | ((~i14) & (-2018353481));
            int iUU6 = Xe.UU();
            short s4 = (short) ((iUU6 | i13) & ((~iUU6) | (~i13)));
            short sUU2 = (short) (Xe.UU() ^ i15);
            int[] iArr3 = new int["\u001d\u0011".length()];
            Xr xr3 = new Xr("\u001d\u0011");
            short s5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[s5] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - (s4 + s5)) - sUU2);
                s5 = (s5 & 1) + (s5 | 1);
            }
            Method declaredMethod2 = cls2.getDeclaredMethod(new String(iArr3, 0, s5), clsArr2);
            try {
                declaredMethod2.setAccessible(true);
                int iIntValue2 = ((Integer) declaredMethod2.invoke(null, objArr2)).intValue();
                int[] iArr4 = this.bU;
                int length = iArr4.length;
                for (int i16 = 0; i16 < length; i16 = (i16 & 1) + (i16 | 1)) {
                    int i17 = iArr4[i16];
                    int i18 = this.UU.UU;
                    int i19 = (419735841 | (-419741055)) & ((~419735841) | (~(-419741055)));
                    int iUU7 = qd.UU();
                    Class<?> cls3 = Class.forName(QS.PU("\u001e\u0011X\u0016\u0014", (short) ((iUU7 | i19) & ((~iUU7) | (~i19)))));
                    int i20 = ((~1834202173) & 1252770655) | ((~1252770655) & 1834202173);
                    Class<?>[] clsArr3 = new Class[((~670594912) & i20) | ((~i20) & 670594912)];
                    clsArr3[0] = Integer.TYPE;
                    clsArr3[1] = Integer.TYPE;
                    int i21 = (378069536 | 1023549573) & ((~378069536) | (~1023549573));
                    Object[] objArr3 = new Object[((~730514087) & i21) | ((~i21) & 730514087)];
                    objArr3[0] = Integer.valueOf(iIntValue2);
                    objArr3[1] = Integer.valueOf(i18);
                    int i22 = ((1472661673 | 383659870) & ((~1472661673) | (~383659870))) ^ 1092188823;
                    int iUU8 = GZ.UU();
                    Method declaredMethod3 = cls3.getDeclaredMethod(Lq.xU("0x", (short) (((~i22) & iUU8) | ((~iUU8) & i22))), clsArr3);
                    try {
                        declaredMethod3.setAccessible(true);
                        int iIntValue3 = ((Integer) declaredMethod3.invoke(this, objArr3)).intValue();
                        int i23 = iIntValue;
                        while (i23 != 0) {
                            int i24 = iIntValue3 ^ i23;
                            i23 = (iIntValue3 & i23) << 1;
                            iIntValue3 = i24;
                        }
                        iIntValue2 = (iIntValue3 | i17) & ((~iIntValue3) | (~i17));
                        int i25 = this.UU.kU;
                        int i26 = (1712701633 ^ 1408501369) ^ 903990460;
                        short sUU3 = (short) (GZ.UU() ^ (437023961 ^ 436999752));
                        int iUU9 = GZ.UU();
                        Class<?> cls4 = Class.forName(LX.pU("^=(\t\t", sUU3, (short) ((iUU9 | i26) & ((~iUU9) | (~i26)))));
                        Class<?>[] clsArr4 = new Class[1058200256 ^ 1058200258];
                        clsArr4[0] = Integer.TYPE;
                        clsArr4[1] = Integer.TYPE;
                        Object[] objArr4 = new Object[((~651020204) & 651020206) | ((~651020206) & 651020204)];
                        objArr4[0] = Integer.valueOf(iIntValue);
                        objArr4[1] = Integer.valueOf(i25);
                        short sUU4 = (short) (C0478xe.UU() ^ (517992193 ^ (-517989925)));
                        int[] iArr5 = new int["\u0013\u0014".length()];
                        Xr xr4 = new Xr("\u0013\u0014");
                        short s6 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            iArr5[s6] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (sUU4 + s6));
                            int i27 = 1;
                            while (i27 != 0) {
                                int i28 = s6 ^ i27;
                                i27 = (s6 & i27) << 1;
                                s6 = i28 == true ? 1 : 0;
                            }
                        }
                        Method declaredMethod4 = cls4.getDeclaredMethod(new String(iArr5, 0, s6), clsArr4);
                        try {
                            declaredMethod4.setAccessible(true);
                            int iIntValue4 = ((Integer) declaredMethod4.invoke(this, objArr4)).intValue();
                            iIntValue = ((~iIntValue2) & iIntValue4) | ((~iIntValue4) & iIntValue2);
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                }
                int i29 = 41745113 ^ 1731690113;
                int i30 = (i29 | 1699452605) & ((~i29) | (~1699452605));
                int i31 = (117549211 | 117544088) & ((~117549211) | (~117544088));
                int iUU10 = GZ.UU();
                short s7 = (short) (((~i30) & iUU10) | ((~iUU10) & i30));
                int iUU11 = GZ.UU();
                short s8 = (short) ((iUU11 | i31) & ((~iUU11) | (~i31)));
                int[] iArr6 = new int["[P\u001ae`".length()];
                Xr xr5 = new Xr("[P\u001ae`");
                int i32 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj2 = abstractC0283bUUU5.bj(iHm5) - (s7 + i32);
                    iArr6[i32] = abstractC0283bUUU5.kj((iBj2 & s8) + (iBj2 | s8));
                    i32++;
                }
                Class<?> cls5 = Class.forName(new String(iArr6, 0, i32));
                Class<?>[] clsArr5 = new Class[(882545330 | 882545334) & ((~882545330) | (~882545334))];
                clsArr5[0] = Integer.TYPE;
                clsArr5[1] = byte[].class;
                int i33 = ((~316942624) & 369967997) | ((~369967997) & 316942624);
                clsArr5[((~82405983) & i33) | ((~i33) & 82405983)] = Integer.TYPE;
                int i34 = (659189739 | 2129842241) & ((~659189739) | (~2129842241));
                clsArr5[(i34 | 1505279913) & ((~i34) | (~1505279913))] = Integer.TYPE;
                int i35 = ((~1677829456) & 1740771383) | ((~1740771383) & 1677829456);
                Object[] objArr5 = new Object[((~63157603) & i35) | ((~i35) & 63157603)];
                objArr5[0] = Integer.valueOf(iIntValue);
                objArr5[1] = bArr2;
                int i36 = 1430796369 ^ 1386138763;
                objArr5[(i36 | 131527896) & ((~i36) | (~131527896))] = Integer.valueOf(i2);
                objArr5[770695918 ^ 770695917] = Integer.valueOf(i3);
                int i37 = (905888253 | 1774526673) & ((~905888253) | (~1774526673));
                int i38 = (i37 | 1547421376) & ((~i37) | (~1547421376));
                int i39 = 1015841286 ^ 774187286;
                int i40 = (i39 | 313124958) & ((~i39) | (~313124958));
                short sUU5 = (short) (GZ.UU() ^ i38);
                int iUU12 = GZ.UU();
                Method declaredMethod5 = cls5.getDeclaredMethod(TL.JU("ch", sUU5, (short) ((iUU12 | i40) & ((~iUU12) | (~i40)))), clsArr5);
                try {
                    declaredMethod5.setAccessible(true);
                    declaredMethod5.invoke(null, objArr5);
                    int i41 = i2 + i3;
                    int i42 = (154192992 | (-154193131)) & ((~154192992) | (~(-154193131)));
                    int iUU13 = C0478xe.UU();
                    short s9 = (short) ((iUU13 | i42) & ((~iUU13) | (~i42)));
                    int[] iArr7 = new int["W\u0004:]N".length()];
                    Xr xr6 = new Xr("W\u0004:]N");
                    short s10 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj3 = abstractC0283bUUU6.bj(iHm6);
                        short s11 = C0495yd.UU[s10 % C0495yd.UU.length];
                        int i43 = (s9 & s10) + (s9 | s10);
                        iArr7[s10] = abstractC0283bUUU6.kj(iBj3 - (((~i43) & s11) | ((~s11) & i43)));
                        s10 = (s10 & 1) + (s10 | 1);
                    }
                    Class<?> cls6 = Class.forName(new String(iArr7, 0, s10));
                    Class<?>[] clsArr6 = new Class[((~890619194) & 890619198) | ((~890619198) & 890619194)];
                    clsArr6[0] = Integer.TYPE;
                    clsArr6[1] = byte[].class;
                    clsArr6[1131023612 ^ 1131023614] = Integer.TYPE;
                    int i44 = 234068800 ^ 1848253310;
                    clsArr6[((~1675198525) & i44) | ((~i44) & 1675198525)] = Integer.TYPE;
                    Object[] objArr6 = new Object[((1655909678 | 778506597) & ((~1655909678) | (~778506597))) ^ 1288977487];
                    objArr6[0] = Integer.valueOf(iIntValue2);
                    objArr6[1] = bArr2;
                    objArr6[((1253617126 | 1148207650) & ((~1253617126) | (~1148207650))) ^ 248049606] = Integer.valueOf(i41);
                    int i45 = 1876743030 ^ 585611718;
                    objArr6[(i45 | 1295739571) & ((~i45) | (~1295739571))] = Integer.valueOf(i3);
                    int i46 = (326293419 ^ 1997801100) ^ (-1684459334);
                    int iUU14 = KK.UU();
                    short s12 = (short) (((~i46) & iUU14) | ((~iUU14) & i46));
                    int[] iArr8 = new int["iV".length()];
                    Xr xr7 = new Xr("iV");
                    int i47 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj4 = abstractC0283bUUU7.bj(iHm7);
                        short s13 = s12;
                        int i48 = i47;
                        while (i48 != 0) {
                            int i49 = s13 ^ i48;
                            i48 = (s13 & i48) << 1;
                            s13 = i49 == true ? 1 : 0;
                        }
                        while (iBj4 != 0) {
                            int i50 = s13 ^ iBj4;
                            iBj4 = (s13 & iBj4) << 1;
                            s13 = i50 == true ? 1 : 0;
                        }
                        iArr8[i47] = abstractC0283bUUU7.kj(s13);
                        i47 = (i47 & 1) + (i47 | 1);
                    }
                    Method declaredMethod6 = cls6.getDeclaredMethod(new String(iArr8, 0, i47), clsArr6);
                    try {
                        declaredMethod6.setAccessible(true);
                        declaredMethod6.invoke(null, objArr6);
                        return i3 * 2;
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    @Override // qe.InterfaceC0517ze
    public int getBlockSize() {
        return this.UU.gU;
    }

    @Override // qe.InterfaceC0517ze
    public void reset() {
        SecureRandom secureRandom = new SecureRandom();
        for (int i = 0; i < this.bU.length; i++) {
            int[] iArr = this.bU;
            int i2 = iArr[i];
            int iNextInt = secureRandom.nextInt();
            iArr[i] = (i2 | iNextInt) & ((~i2) | (~iNextInt));
        }
    }
}
