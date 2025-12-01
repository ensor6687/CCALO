package qe;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.zip.ZipEntry;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Fq extends AbstractC0246Pv {
    public AbstractC0246Pv UU;
    public C0339iq bU;
    public InterfaceC0438uX kU;

    public Fq(AbstractC0246Pv abstractC0246Pv, InterfaceC0438uX interfaceC0438uX) {
        this.UU = abstractC0246Pv;
        this.kU = interfaceC0438uX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v122, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v313, types: [int] */
    /* JADX WARN: Type inference failed for: r0v324, types: [int] */
    /* JADX WARN: Type inference failed for: r0v330, types: [int] */
    /* JADX WARN: Type inference failed for: r0v358, types: [int] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.Map] */
    public static boolean VU(ZipEntry zipEntry, Map map) throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        int iUU = C0478xe.UU();
        int i = ((~(-239391547)) & iUU) | ((~iUU) & (-239391547));
        int iUU2 = C0478xe.UU();
        int i2 = (iUU2 | (-239376538)) & ((~iUU2) | (~(-239376538)));
        short sUU = (short) (qd.UU() ^ i);
        int iUU3 = qd.UU();
        String strXU = ServiceConnectionC0361kT.XU("\u0003wAm\u0006", sUU, (short) (((~i2) & iUU3) | ((~iUU3) & i2)));
        int iUU4 = KK.UU();
        int i3 = ((~377009549) & iUU4) | ((~iUU4) & 377009549);
        int iUU5 = ZK.UU();
        String strJU = TL.JU("!z", (short) ((iUU5 | i3) & ((~iUU5) | (~i3))), (short) (ZK.UU() ^ (773856832 ^ 773879420)));
        try {
            Class<?> cls = Class.forName(strXU);
            Field field = 0 != 0 ? cls.getField(strJU) : cls.getDeclaredField(strJU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        byte[] bArr = (byte[]) obj;
        int i4 = 1186625821 ^ (-1186600540);
        int iUU6 = Xe.UU();
        Class<?> cls2 = Class.forName(C0520zr.VU(":^&4!<\u0013_\u0004%w@|<\ry4\u000fo\u001aY\f", (short) (((~i4) & iUU6) | ((~iUU6) & i4))));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int i5 = (609566573 | (-609564287)) & ((~609566573) | (~(-609564287)));
        int iUU7 = qd.UU();
        short s = (short) (((~i5) & iUU7) | ((~iUU7) & i5));
        int[] iArr = new int["\u0004\u0001\u000fgy\u0005{".length()];
        Xr xr = new Xr("\u0004\u0001\u000fgy\u0005{");
        int i6 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i7 = s + i6;
            iArr[i6] = abstractC0283bUUU.kj((i7 & iBj) + (i7 | iBj));
            i6++;
        }
        Method method = cls2.getMethod(new String(iArr, 0, i6), clsArr);
        try {
            method.setAccessible(true);
            XZ xz = new XZ(Yq.vU(C0329hw.QU(bArr, ((String) method.invoke(zipEntry, objArr)).getBytes(StandardCharsets.UTF_8))));
            String strKU = C0317gZ.KU("k^&Pf", (short) (C0478xe.UU() ^ ((1840232890 | (-1840227327)) & ((~1840232890) | (~(-1840227327))))));
            String strQU = C0300eb.QU("jk", (short) (Xe.UU() ^ (296936365 ^ (-296914991))));
            try {
                Class<?> cls3 = Class.forName(strKU);
                Field field2 = 0 != 0 ? cls3.getField(strQU) : cls3.getDeclaredField(strQU);
                field2.setAccessible(true);
                obj2 = field2.get(null);
            } catch (Throwable th2) {
                obj2 = null;
            }
            long jLongValue = ((Long) obj2).longValue();
            long j = xz.UU[0];
            while (j != 0) {
                long j2 = jLongValue ^ j;
                j = (jLongValue & j) << 1;
                jLongValue = j2;
            }
            int i8 = (554167787 ^ 778959765) ^ (-258621687);
            int i9 = (686758019 | (-686762688)) & ((~686758019) | (~(-686762688)));
            int iUU8 = qd.UU();
            String strUU = C0290cX.uU("[N\u0016@V", (short) (((~i8) & iUU8) | ((~iUU8) & i8)), (short) (qd.UU() ^ i9));
            int i10 = 1535980194 ^ 1535972499;
            int iUU9 = GZ.UU();
            short s2 = (short) ((iUU9 | i10) & ((~iUU9) | (~i10)));
            int[] iArr2 = new int["ST".length()];
            Xr xr2 = new Xr("ST");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = s2;
                int i11 = s2;
                while (i11 != 0) {
                    int i12 = s4 ^ i11;
                    i11 = (s4 & i11) << 1;
                    s4 = i12 == true ? 1 : 0;
                }
                int i13 = s2;
                while (i13 != 0) {
                    int i14 = s4 ^ i13;
                    i13 = (s4 & i13) << 1;
                    s4 = i14 == true ? 1 : 0;
                }
                iArr2[s3] = abstractC0283bUUU2.kj(iBj2 - ((s4 & s3) + (s4 | s3)));
                int i15 = 1;
                while (i15 != 0) {
                    int i16 = s3 ^ i15;
                    i15 = (s3 & i15) << 1;
                    s3 = i16 == true ? 1 : 0;
                }
            }
            String str = new String(iArr2, 0, s3);
            Long lValueOf = Long.valueOf(jLongValue);
            try {
                Class<?> cls4 = Class.forName(strUU);
                Field field3 = 0 != 0 ? cls4.getField(str) : cls4.getDeclaredField(str);
                field3.setAccessible(true);
                field3.set(null, lValueOf);
            } catch (Throwable th3) {
            }
            Long l = (Long) map.remove(xz);
            if (l == null) {
                return true;
            }
            long jLongValue2 = l.longValue();
            int i17 = 1914731469 ^ (-1914725476);
            int i18 = (1408798491 | (-1408822627)) & ((~1408798491) | (~(-1408822627)));
            int iUU10 = KK.UU();
            Object[] objArr2 = new Object[0];
            int i19 = (295550312 | (-295557939)) & ((~295550312) | (~(-295557939)));
            int iUU11 = qd.UU();
            Method method2 = Class.forName(C0388nq.GU("=3G1|CA57wC17s\u001f-3\u0007/417", (short) (((~i17) & iUU10) | ((~iUU10) & i17)), (short) (KK.UU() ^ i18))).getMethod(C0470xS.bU("32B\u0012B4", (short) ((iUU11 | i19) & ((~iUU11) | (~i19)))), new Class[0]);
            try {
                method2.setAccessible(true);
                if (jLongValue2 != ((Long) method2.invoke(zipEntry, objArr2)).longValue()) {
                    return false;
                }
                int size = map.size();
                int i20 = 1524503941 ^ 1070956672;
                int i21 = (i20 | 1695265596) & ((~i20) | (~1695265596));
                int i22 = 56841867 ^ 866883976;
                int i23 = (i22 | 818462909) & ((~i22) | (~818462909));
                int iUU12 = GZ.UU();
                short s5 = (short) (((~i21) & iUU12) | ((~iUU12) & i21));
                short sUU2 = (short) (GZ.UU() ^ i23);
                int[] iArr3 = new int["X\u001b17D".length()];
                Xr xr3 = new Xr("X\u001b17D");
                short s6 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                    short s8 = s5;
                    int i24 = s5;
                    while (i24 != 0) {
                        int i25 = s8 ^ i24;
                        i24 = (s8 & i24) << 1;
                        s8 = i25 == true ? 1 : 0;
                    }
                    int i26 = s6 * sUU2;
                    int i27 = (s8 & i26) + (s8 | i26);
                    iArr3[s6] = abstractC0283bUUU3.kj((((~i27) & s7) | ((~s7) & i27)) + iBj3);
                    int i28 = 1;
                    while (i28 != 0) {
                        int i29 = s6 ^ i28;
                        i28 = (s6 & i28) << 1;
                        s6 = i29 == true ? 1 : 0;
                    }
                }
                String str2 = new String(iArr3, 0, s6);
                String strVU = uq.vU("gh", (short) (C0333iU.UU() ^ (((~984247092) & 984221062) | ((~984221062) & 984247092))));
                try {
                    Class<?> cls5 = Class.forName(str2);
                    Field field4 = 0 != 0 ? cls5.getField(strVU) : cls5.getDeclaredField(strVU);
                    field4.setAccessible(true);
                    obj3 = field4.get(null);
                } catch (Throwable th4) {
                    obj3 = null;
                }
                if ((((Long) obj3).longValue() & 1) != 1) {
                    return true;
                }
                int i30 = ((~872391001) & 1650232430) | ((~1650232430) & 872391001);
                int i31 = ((~(-1369667795)) & i30) | ((~i30) & (-1369667795));
                int i32 = 85085661 ^ (-85081753);
                int iUU13 = Bf.UU();
                short s9 = (short) (((~i31) & iUU13) | ((~iUU13) & i31));
                int iUU14 = Bf.UU();
                short s10 = (short) (((~i32) & iUU14) | ((~iUU14) & i32));
                int[] iArr4 = new int["#OqX\u0006\u001aV4{ynZ'\t6M9\u0007A<b2".length()];
                Xr xr4 = new Xr("#OqX\u0006\u001aV4{ynZ'\t6M9\u0007A<b2");
                short s11 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i33 = s11 * s10;
                    iArr4[s11] = abstractC0283bUUU4.kj(iBj4 - ((i33 | s9) & ((~i33) | (~s9))));
                    s11 = (s11 & 1) + (s11 | 1);
                }
                Class<?> cls6 = Class.forName(new String(iArr4, 0, s11));
                Class<?>[] clsArr2 = new Class[1];
                int i34 = ((~1013890765) & 1155234333) | ((~1155234333) & 1013890765);
                int i35 = 1033872761 ^ (-1033884160);
                short sUU3 = (short) (C0478xe.UU() ^ ((i34 | (-2025181292)) & ((~i34) | (~(-2025181292)))));
                int iUU15 = C0478xe.UU();
                short s12 = (short) (((~i35) & iUU15) | ((~iUU15) & i35));
                int[] iArr5 = new int["$\u001c2\u001ek44*.p>.6t\"2:\u0010:A@H".length()];
                Xr xr5 = new Xr("$\u001c2\u001ek44*.p>.6t\"2:\u0010:A@H");
                short s13 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    iArr5[s13] = abstractC0283bUUU5.kj((abstractC0283bUUU5.bj(iHm5) - (sUU3 + s13)) - s12);
                    int i36 = 1;
                    while (i36 != 0) {
                        int i37 = s13 ^ i36;
                        i36 = (s13 & i36) << 1;
                        s13 = i37 == true ? 1 : 0;
                    }
                }
                clsArr2[0] = Class.forName(new String(iArr5, 0, s13));
                Object[] objArr3 = {zipEntry};
                Constructor<?> constructor = cls6.getConstructor(clsArr2);
                try {
                    constructor.setAccessible(true);
                    ZipEntry zipEntry2 = (ZipEntry) constructor.newInstance(objArr3);
                    long j3 = (size ^ jLongValue2) & (((~7682244073225394567L) & 7682244075156465272L) | ((~7682244075156465272L) & 7682244073225394567L));
                    int i38 = 1489358578 ^ 898256946;
                    int i39 = (i38 | 1833949116) & ((~i38) | (~1833949116));
                    int iUU16 = C0333iU.UU();
                    Class<?> cls7 = Class.forName(QS.PU("=3G1|CA57wC17s\u001f-3\u0007/417", (short) (((~i39) & iUU16) | ((~iUU16) & i39))));
                    Class<?>[] clsArr3 = {Long.TYPE};
                    Object[] objArr4 = {Long.valueOf(j3)};
                    int i40 = (133484855 | 133485067) & ((~133484855) | (~133485067));
                    int iUU17 = ZK.UU();
                    short s14 = (short) (((~i40) & iUU17) | ((~iUU17) & i40));
                    int[] iArr6 = new int["\"C\u0005r\u0003Q".length()];
                    Xr xr6 = new Xr("\"C\u0005r\u0003Q");
                    int i41 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj5 = abstractC0283bUUU6.bj(iHm6);
                        short s15 = C0495yd.UU[i41 % C0495yd.UU.length];
                        short s16 = s14;
                        int i42 = s14;
                        while (i42 != 0) {
                            int i43 = s16 ^ i42;
                            i42 = (s16 & i42) << 1;
                            s16 = i43 == true ? 1 : 0;
                        }
                        int i44 = i41;
                        while (i44 != 0) {
                            int i45 = s16 ^ i44;
                            i44 = (s16 & i44) << 1;
                            s16 = i45 == true ? 1 : 0;
                        }
                        iArr6[i41] = abstractC0283bUUU6.kj((((~s16) & s15) | ((~s15) & s16)) + iBj5);
                        i41 = (i41 & 1) + (i41 | 1);
                    }
                    Method method3 = cls7.getMethod(new String(iArr6, 0, i41), clsArr3);
                    try {
                        method3.setAccessible(true);
                        method3.invoke(zipEntry, objArr4);
                        int i46 = (1661913279 | 1661896707) & ((~1661913279) | (~1661896707));
                        int i47 = (824587024 | 824585342) & ((~824587024) | (~824585342));
                        int iUU18 = GZ.UU();
                        short s17 = (short) (((~i46) & iUU18) | ((~iUU18) & i46));
                        int iUU19 = GZ.UU();
                        short s18 = (short) ((iUU19 | i47) & ((~iUU19) | (~i47)));
                        int[] iArr7 = new int["w&M\u0015'+G@\t2\f\fLz\u0003W*SDU\u00151".length()];
                        Xr xr7 = new Xr("w&M\u0015'+G@\t2\f\fLz\u0003W*SDU\u00151");
                        short s19 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            int iBj6 = abstractC0283bUUU7.bj(iHm7);
                            short s20 = C0495yd.UU[s19 % C0495yd.UU.length];
                            int i48 = s19 * s18;
                            int i49 = s17;
                            while (i49 != 0) {
                                int i50 = i48 ^ i49;
                                i49 = (i48 & i49) << 1;
                                i48 = i50;
                            }
                            iArr7[s19] = abstractC0283bUUU7.kj(iBj6 - ((s20 | i48) & ((~s20) | (~i48))));
                            int i51 = 1;
                            while (i51 != 0) {
                                int i52 = s19 ^ i51;
                                i51 = (s19 & i51) << 1;
                                s19 = i52 == true ? 1 : 0;
                            }
                        }
                        Class<?> cls8 = Class.forName(new String(iArr7, 0, s19));
                        Class<?>[] clsArr4 = new Class[0];
                        Object[] objArr5 = new Object[0];
                        short sUU4 = (short) (C0333iU.UU() ^ ((1112707815 | 1112708950) & ((~1112707815) | (~1112708950))));
                        int[] iArr8 = new int["*)9\t9+".length()];
                        Xr xr8 = new Xr("*)9\t9+");
                        short s21 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            iArr8[s21] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - (sUU4 + s21));
                            s21 = (s21 & 1) + (s21 | 1);
                        }
                        Method method4 = cls8.getMethod(new String(iArr8, 0, s21), clsArr4);
                        try {
                            method4.setAccessible(true);
                            long jLongValue3 = ((Long) method4.invoke(zipEntry, objArr5)).longValue();
                            long j4 = ~jLongValue2;
                            long j5 = size;
                            long j6 = (j4 + j5) - (j4 | j5);
                            long j7 = ~size;
                            long j8 = (j7 + jLongValue2) - (j7 | jLongValue2);
                            long j9 = (j6 + j8) - (j6 & j8);
                            long j10 = 7486855356321594392L ^ 9050408584807287224L;
                            if (jLongValue3 != (-1) - (((-1) - j9) | ((-1) - ((j10 | 1909286476800920159L) & ((~j10) | (~1909286476800920159L)))))) {
                                return false;
                            }
                            int i53 = 1455961374 ^ 889607417;
                            int i54 = (i53 | 1674468539) & ((~i53) | (~1674468539));
                            int iUU20 = ZK.UU();
                            short s22 = (short) (((~i54) & iUU20) | ((~iUU20) & i54));
                            int iUU21 = ZK.UU();
                            Object[] objArr6 = new Object[0];
                            int i55 = 607108142 ^ (-607105237);
                            int i56 = (1194803805 | 2062053285) & ((~1194803805) | (~2062053285));
                            int i57 = (i56 | (-1038047198)) & ((~i56) | (~(-1038047198)));
                            int iUU22 = C0478xe.UU();
                            Method method5 = Class.forName(ServiceConnectionC0361kT.XU("#\u001b1\u001dj33)-o=-5s!19\u000f9@?G", s22, (short) (iUU21 ^ (1237882929 ^ 1237891405)))).getMethod(TL.JU("y\u0017Q0\u0003\u0014", (short) (((~i55) & iUU22) | ((~iUU22) & i55)), (short) (C0478xe.UU() ^ i57)), new Class[0]);
                            try {
                                method5.setAccessible(true);
                                if (((Long) method5.invoke(zipEntry2, objArr6)).longValue() != jLongValue2) {
                                    return false;
                                }
                                long j11 = ~jLongValue2;
                                long j12 = ((~4839600693044287555L) & 4284760265576347084L) | ((~4284760265576347084L) & 4839600693044287555L);
                                long j13 = ((~8673706323147133552L) & j12) | ((~j12) & 8673706323147133552L);
                                long j14 = (j11 + j13) - (j11 | j13);
                                int i58 = ((~634315277) & 634294428) | ((~634294428) & 634315277);
                                int iUU23 = GZ.UU();
                                short s23 = (short) (((~i58) & iUU23) | ((~iUU23) & i58));
                                int[] iArr9 = new int["7eh/$?pL\u0004c0Cz<\u0013BsP0 b\f".length()];
                                Xr xr9 = new Xr("7eh/$?pL\u0004c0Cz<\u0013BsP0 b\f");
                                short s24 = 0;
                                while (xr9.zm()) {
                                    int iHm9 = xr9.hm();
                                    AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                                    int iBj7 = abstractC0283bUUU9.bj(iHm9);
                                    short s25 = C0495yd.UU[s24 % C0495yd.UU.length];
                                    int i59 = s23 + s24;
                                    iArr9[s24] = abstractC0283bUUU9.kj(iBj7 - (((~i59) & s25) | ((~s25) & i59)));
                                    s24 = (s24 & 1) + (s24 | 1);
                                }
                                Class<?> cls9 = Class.forName(new String(iArr9, 0, s24));
                                Class<?>[] clsArr5 = {Long.TYPE};
                                Object[] objArr7 = {Long.valueOf(j14)};
                                int i60 = 1400366426 ^ 1400368169;
                                int iUU24 = C0333iU.UU();
                                Method method6 = cls9.getMethod(ServiceConnectionC0361kT.gU("VGU#QA", (short) (((~i60) & iUU24) | ((~iUU24) & i60))), clsArr5);
                                try {
                                    method6.setAccessible(true);
                                    method6.invoke(zipEntry2, objArr7);
                                    short sUU5 = (short) (ZK.UU() ^ (((~148988347) & 148978413) | ((~148978413) & 148988347)));
                                    int[] iArr10 = new int["#\u0019-\u0017b)'\u001b\u001d])\u0017\u001dY\u0005\u0013\u0019l\u0015\u001a\u0017\u001d".length()];
                                    Xr xr10 = new Xr("#\u0019-\u0017b)'\u001b\u001d])\u0017\u001dY\u0005\u0013\u0019l\u0015\u001a\u0017\u001d");
                                    short s26 = 0;
                                    while (xr10.zm()) {
                                        int iHm10 = xr10.hm();
                                        AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                                        int iBj8 = abstractC0283bUUU10.bj(iHm10);
                                        short s27 = sUU5;
                                        int i61 = sUU5;
                                        while (i61 != 0) {
                                            int i62 = s27 ^ i61;
                                            i61 = (s27 & i61) << 1;
                                            s27 = i62 == true ? 1 : 0;
                                        }
                                        iArr10[s26] = abstractC0283bUUU10.kj(s27 + s26 + iBj8);
                                        s26 = (s26 & 1) + (s26 | 1);
                                    }
                                    Object[] objArr8 = new Object[0];
                                    int i63 = (1103649706 | (-1103651511)) & ((~1103649706) | (~(-1103651511)));
                                    int iUU25 = Bf.UU();
                                    Method method7 = Class.forName(new String(iArr10, 0, s26)).getMethod(C0300eb.QU("\u0003\u007f\u000e[\u0012\u0002", (short) (((~i63) & iUU25) | ((~iUU25) & i63))), new Class[0]);
                                    try {
                                        method7.setAccessible(true);
                                        return ((Long) method7.invoke(zipEntry2, objArr8)).longValue() == (j13 & (~jLongValue2));
                                    } catch (InvocationTargetException e) {
                                        throw e.getCause();
                                    }
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                }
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
            } catch (InvocationTargetException e7) {
                throw e7.getCause();
            }
        } catch (InvocationTargetException e8) {
            throw e8.getCause();
        }
    }

    private Object hdz(int i, Object... objArr) throws IOException {
        long jZl;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                try {
                    jZl = this.UU.Zl();
                } catch (IOException e) {
                    e.printStackTrace();
                    jZl = -1;
                }
                return Long.valueOf(jZl);
            case 2:
                return (C0409qP) this.UU.mnz(169952, new Object[0]);
            case 3:
                C0339iq c0339iq = new C0339iq(this, (InterfaceC0229Jw) objArr[0]);
                this.bU = c0339iq;
                InterfaceC0229Jw interfaceC0229JwBU = HV.bU(c0339iq);
                this.UU.Kl(interfaceC0229JwBU);
                interfaceC0229JwBU.flush();
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0246Pv
    public void Kl(InterfaceC0229Jw interfaceC0229Jw) throws IOException {
        hdz(494403, interfaceC0229Jw);
    }

    @Override // qe.AbstractC0246Pv
    public long Zl() {
        return ((Long) hdz(298701, new Object[0])).longValue();
    }

    @Override // qe.AbstractC0246Pv
    public Object mnz(int i, Object... objArr) {
        return hdz(i, objArr);
    }
}
