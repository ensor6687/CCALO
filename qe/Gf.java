package qe;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class Gf {
    private static String UU = null;
    private static boolean bU = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109, types: [int] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.Throwable] */
    static {
        int i = (1683823304 ^ 1638025743) ^ (-100602242);
        int iUU = C0333iU.UU();
        int i2 = ((~953482883) & iUU) | ((~iUU) & 953482883);
        int iUU2 = Xe.UU();
        Class<?> cls = Class.forName(C0388nq.GU("\u001a\rTl\u000b", (short) ((iUU2 | i) & ((~iUU2) | (~i))), (short) (Xe.UU() ^ i2)));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        short sUU = (short) (KK.UU() ^ (((~(-974741904)) & 974733825) | ((~974733825) & (-974741904))));
        int[] iArr = new int[")t".length()];
        Xr xr = new Xr(")t");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = sUU;
            int i4 = sUU;
            while (i4 != 0) {
                int i5 = s ^ i4;
                i4 = (s & i4) << 1;
                s = i5 == true ? 1 : 0;
            }
            int i6 = i3;
            while (i6 != 0) {
                int i7 = s ^ i6;
                i6 = (s & i6) << 1;
                s = i7 == true ? 1 : 0;
            }
            iArr[i3] = abstractC0283bUUU.kj(iBj - s);
            i3 = (i3 & 1) + (i3 | 1);
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, i3), clsArr);
        try {
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(null, objArr);
            int i8 = 2100434738 ^ 2103100642;
            int i9 = 1048490379 ^ 1048487434;
            short sUU2 = (short) (GZ.UU() ^ ((i8 | 6854184) & ((~i8) | (~6854184))));
            int iUU3 = GZ.UU();
            short s2 = (short) (((~i9) & iUU3) | ((~iUU3) & i9));
            int[] iArr2 = new int["L}\\\rY".length()];
            Xr xr2 = new Xr("L}\\\rY");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                int i10 = (sUU2 & sUU2) + (sUU2 | sUU2);
                int i11 = s3 * s2;
                int i12 = (i10 & i11) + (i10 | i11);
                int i13 = ((~i12) & s4) | ((~s4) & i12);
                while (iBj2 != 0) {
                    int i14 = i13 ^ iBj2;
                    iBj2 = (i13 & iBj2) << 1;
                    i13 = i14;
                }
                iArr2[s3] = abstractC0283bUUU2.kj(i13);
                s3 = (s3 & 1) + (s3 | 1);
            }
            String str2 = new String(iArr2, 0, s3);
            int i15 = 807572294 ^ (-807580957);
            int iUU4 = Xe.UU();
            short s5 = (short) (((~i15) & iUU4) | ((~iUU4) & i15));
            int[] iArr3 = new int["\u0002\u0003".length()];
            Xr xr3 = new Xr("\u0002\u0003");
            int i16 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[i16] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (((~i16) & s5) | ((~s5) & i16)));
                i16++;
            }
            String str3 = new String(iArr3, 0, i16);
            try {
                Class<?> cls2 = Class.forName(str2);
                Field field = 0 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
                field.setAccessible(true);
                field.set(null, str);
            } catch (Throwable th) {
            }
            int i17 = ((~(-899144325)) & 899137707) | ((~899137707) & (-899144325));
            short sUU3 = (short) (KK.UU() ^ (1646515654 ^ (-1646515992)));
            int iUU5 = KK.UU();
            short s6 = (short) (((~i17) & iUU5) | ((~iUU5) & i17));
            int[] iArr4 = new int["w\u0016\bH\u0015".length()];
            Xr xr4 = new Xr("w\u0016\bH\u0015");
            short s7 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                int i18 = s7 * s6;
                iArr4[s7] = abstractC0283bUUU4.kj(iBj3 - ((i18 | sUU3) & ((~i18) | (~sUU3))));
                int i19 = 1;
                while (i19 != 0) {
                    int i20 = s7 ^ i19;
                    i19 = (s7 & i19) << 1;
                    s7 = i20 == true ? 1 : 0;
                }
            }
            String str4 = new String(iArr4, 0, s7);
            int i21 = 1978680722 ^ (-1978683736);
            int i22 = (225041962 | (-225037027)) & ((~225041962) | (~(-225037027)));
            int iUU6 = Bf.UU();
            short s8 = (short) (((~i21) & iUU6) | ((~iUU6) & i21));
            int iUU7 = Bf.UU();
            String strBU = C0368kv.BU("\u0019\r", s8, (short) ((iUU7 | i22) & ((~iUU7) | (~i22))));
            try {
                Class<?> cls3 = Class.forName(str4);
                Field field2 = 0 != 0 ? cls3.getField(strBU) : cls3.getDeclaredField(strBU);
                field2.setAccessible(true);
                field2.set(null, false);
            } catch (Throwable th2) {
            }
            int i23 = 726058870 ^ (-726062782);
            int iUU8 = Bf.UU();
            Object[] objArr2 = new Object[0];
            int i24 = (1579731270 ^ 239235338) ^ (-1349161248);
            int iUU9 = Bf.UU();
            Method declaredMethod2 = Class.forName(QS.PU("@3z\u00131", (short) ((iUU8 | i23) & ((~iUU8) | (~i23))))).getDeclaredMethod(Lq.xU("]\r", (short) (((~i24) & iUU9) | ((~iUU9) & i24))), new Class[0]);
            try {
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(null, objArr2);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    private Gf() {
    }

    public static native long CJxQ(long j);

    public static native boolean DWXUU();

    public static native long Dfef(long j);

    public static native byte[] JgqqC(long j, int i);

    public static native long MBDAQO();

    public static native void PXJLv();

    public static native void QjTtciy();

    public static native boolean Qjjxsl();

    public static native long SpmKzmf(Method method);

    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v91, types: [java.lang.Throwable] */
    private static synchronized void UU() {
        Object obj;
        Object obj2;
        int i = (((~936529487) & 887797603) | ((~887797603) & 936529487)) ^ (-54064828);
        short sUU = (short) (KK.UU() ^ (1030375094 ^ (-1030385535)));
        int iUU = KK.UU();
        String strPU = LX.pU(";{!zX", sUU, (short) ((iUU | i) & ((~iUU) | (~i))));
        int i2 = 124368014 ^ 1103688785;
        short sUU2 = (short) (Xe.UU() ^ ((i2 | (-1184963301)) & ((~i2) | (~(-1184963301)))));
        int[] iArr = new int["(\u001c".length()];
        Xr xr = new Xr("(\u001c");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU2 & s) + (sUU2 | s)));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s ^ i3;
                i3 = (s & i3) << 1;
                s = i4 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s);
        try {
            Class<?> cls = Class.forName(strPU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        if (!((Boolean) obj).booleanValue()) {
            int i5 = 1870783228 ^ (-1870765761);
            short sUU3 = (short) (Bf.UU() ^ ((814323743 | (-814333420)) & ((~814323743) | (~(-814333420)))));
            int iUU2 = Bf.UU();
            String strXU = ServiceConnectionC0361kT.XU("wl6Pp", sUU3, (short) (((~i5) & iUU2) | ((~iUU2) & i5)));
            int i6 = (63342841 | 63372188) & ((~63342841) | (~63372188));
            int i7 = (1517346640 | 1517326609) & ((~1517346640) | (~1517326609));
            int iUU3 = ZK.UU();
            short s2 = (short) ((iUU3 | i6) & ((~iUU3) | (~i6)));
            int iUU4 = ZK.UU();
            String strJU = TL.JU("T6", s2, (short) ((iUU4 | i7) & ((~iUU4) | (~i7))));
            try {
                Class<?> cls2 = Class.forName(strXU);
                Field field2 = 0 != 0 ? cls2.getField(strJU) : cls2.getDeclaredField(strJU);
                field2.setAccessible(true);
                obj2 = field2.get(null);
            } catch (Throwable th2) {
                obj2 = null;
            }
            String str2 = (String) obj2;
            int i8 = 1141767151 ^ 1729280696;
            Class<?> cls3 = Class.forName(C0520zr.VU("W\u001fwf+", (short) (ZK.UU() ^ (((~589265733) & i8) | ((~i8) & 589265733)))));
            Class<?>[] clsArr = new Class[1];
            int i9 = ((~(-406912919)) & 406889307) | ((~406889307) & (-406912919));
            int iUU5 = Xe.UU();
            short s3 = (short) ((iUU5 | i9) & ((~iUU5) | (~i9)));
            int[] iArr2 = new int["\u0004y\u000ewC\u0001t\u0001x>b\u0003\u007fuyq".length()];
            Xr xr2 = new Xr("\u0004y\u000ewC\u0001t\u0001x>b\u0003\u007fuyq");
            int i10 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i10] = abstractC0283bUUU2.kj(s3 + i10 + abstractC0283bUUU2.bj(iHm2));
                i10++;
            }
            clsArr[0] = Class.forName(new String(iArr2, 0, i10));
            Object[] objArr = {str2};
            int i11 = 354310060 ^ 1744066176;
            int i12 = ((~(-1927965815)) & i11) | ((~i11) & (-1927965815));
            int iUU6 = Bf.UU();
            Method declaredMethod = cls3.getDeclaredMethod(C0317gZ.KU("]\\", (short) (((~i12) & iUU6) | ((~iUU6) & i12))), clsArr);
            try {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, objArr);
                int i13 = (1832572292 | 1832575744) & ((~1832572292) | (~1832575744));
                int iUU7 = GZ.UU();
                String strQU = C0300eb.QU("'\u001ce\u007f ", (short) (((~i13) & iUU7) | ((~iUU7) & i13)));
                int i14 = 1914666274 ^ 509139636;
                short sUU4 = (short) (C0333iU.UU() ^ ((i14 | 1816636036) & ((~i14) | (~1816636036))));
                short sUU5 = (short) (C0333iU.UU() ^ (1389910119 ^ 1389893171));
                int[] iArr3 = new int["\u001b\r".length()];
                Xr xr3 = new Xr("\u001b\r");
                int i15 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj = abstractC0283bUUU3.bj(iHm3);
                    short s4 = sUU4;
                    int i16 = i15;
                    while (i16 != 0) {
                        int i17 = s4 ^ i16;
                        i16 = (s4 & i16) << 1;
                        s4 = i17 == true ? 1 : 0;
                    }
                    iArr3[i15] = abstractC0283bUUU3.kj((s4 + iBj) - sUU5);
                    i15 = (i15 & 1) + (i15 | 1);
                }
                String str3 = new String(iArr3, 0, i15);
                try {
                    Class<?> cls4 = Class.forName(strQU);
                    Field field3 = 0 != 0 ? cls4.getField(str3) : cls4.getDeclaredField(str3);
                    field3.setAccessible(true);
                    field3.set(null, true);
                } catch (Throwable th3) {
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    public static native boolean XrMnfF();

    public static native void YsqN();

    public static native boolean gzWOI();

    public static native Set iybGSaVS(byte[] bArr);

    public static native void kVFSQT();

    public static native void kYi();

    public static native boolean mUbh();

    public static native boolean pkaHoH();

    public static native long twrp(long j, long j2, long j3);

    public static native boolean vfSyN(long j);

    public static String zE() {
        int iUU = KK.UU() ^ (-377026868);
        int iUU2 = Xe.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int[] iArr = new int["$%\u0013\u0012\u001d(\u001b\u0019,\u001d&".length()];
        Xr xr = new Xr("$%\u0013\u0012\u001d(\u001b\u0019,\u001d&");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i2 = s + s + s;
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i2 & i) + (i2 | i)));
            i++;
        }
        return new String(iArr, 0, i);
    }
}
