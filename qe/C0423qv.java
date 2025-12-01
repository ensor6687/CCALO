package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: qe.qv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0423qv<T> {
    private final Class<?> UU;
    public final String bU;
    private final Class[] kU;

    public C0423qv(Class<?> cls, String str, Class... clsArr) {
        this.UU = cls;
        this.bU = str;
        this.kU = clsArr;
    }

    private Method UU(Class<?> cls) throws NoSuchMethodException, SecurityException {
        Class<?> cls2;
        String str = this.bU;
        if (str == null) {
            return null;
        }
        Method method = null;
        try {
            Method method2 = cls.getMethod(str, this.kU);
            if ((method2.getModifiers() & 1) != 0) {
                method = method2;
            }
        } catch (NoSuchMethodException unused) {
        }
        if (method == null || (cls2 = this.UU) == null || cls2.isAssignableFrom(method.getReturnType())) {
            return method;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object Vrz(int i, Object... objArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                Object obj = objArr[0];
                Object[] objArr2 = (Object[]) objArr[1];
                Method methodUU = UU(obj.getClass());
                Object objInvoke = null;
                if (methodUU == null) {
                    return null;
                }
                try {
                    objInvoke = methodUU.invoke(obj, objArr2);
                    return objInvoke;
                } catch (IllegalAccessException unused) {
                    return objInvoke;
                }
            case 2:
                try {
                    return VbU(objArr[0], (Object[]) objArr[1]);
                } catch (InvocationTargetException e) {
                    Throwable targetException = e.getTargetException();
                    if (targetException instanceof RuntimeException) {
                        throw ((RuntimeException) targetException);
                    }
                    int iUU = qd.UU();
                    short s = (short) (((~(-3902)) & iUU) | ((~iUU) & (-3902)));
                    int iUU2 = qd.UU();
                    short s2 = (short) ((iUU2 | (-21123)) & ((~iUU2) | (~(-21123))));
                    int[] iArr = new int["\u0019\u001cE\u0010su9\u0018#*H :\t\u0011\u0019=\u0013%|".length()];
                    Xr xr = new Xr("\u0019\u001cE\u0010su9\u0018#*H :\t\u0011\u0019=\u0013%|");
                    short s3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                        short s5 = s;
                        int i2 = s;
                        while (i2 != 0) {
                            int i3 = s5 ^ i2;
                            i2 = (s5 & i2) << 1;
                            s5 = i3 == true ? 1 : 0;
                        }
                        int i4 = s5 + (s3 * s2);
                        iArr[s3] = abstractC0283bUUU.kj((((~i4) & s4) | ((~s4) & i4)) + iBj);
                        int i5 = 1;
                        while (i5 != 0) {
                            int i6 = s3 ^ i5;
                            i5 = (s3 & i5) << 1;
                            s3 = i6 == true ? 1 : 0;
                        }
                    }
                    AssertionError assertionError = new AssertionError(new String(iArr, 0, s3));
                    assertionError.initCause(targetException);
                    throw assertionError;
                }
            case 3:
                Object obj2 = objArr[0];
                Object[] objArr3 = (Object[]) objArr[1];
                try {
                    Method methodUU2 = UU(obj2.getClass());
                    if (methodUU2 != null) {
                        try {
                            return methodUU2.invoke(obj2, objArr3);
                        } catch (IllegalAccessException e2) {
                            short sUU = (short) (Xe.UU() ^ (-31730));
                            int iUU3 = Xe.UU();
                            short s6 = (short) ((iUU3 | (-16330)) & ((~iUU3) | (~(-16330))));
                            int[] iArr2 = new int["#0\u001d\u00065@k\u0014;o\u000fRF\u0001#\u001f-ZD*`{^wc&{?>".length()];
                            Xr xr2 = new Xr("#0\u001d\u00065@k\u0014;o\u000fRF\u0001#\u001f-ZD*`{^wc&{?>");
                            int i7 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                iArr2[i7] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i7 * s6) ^ sUU));
                                i7++;
                            }
                            AssertionError assertionError2 = new AssertionError(new String(iArr2, 0, i7) + methodUU2);
                            assertionError2.initCause(e2);
                            throw assertionError2;
                        }
                    }
                    int iUU4 = KK.UU();
                    short s7 = (short) ((iUU4 | (-5633)) & ((~iUU4) | (~(-5633))));
                    int iUU5 = KK.UU();
                    short s8 = (short) ((iUU5 | (-25699)) & ((~iUU5) | (~(-25699))));
                    int[] iArr3 = new int["f\u007f\u0010\u0005\r\u0003?".length()];
                    Xr xr3 = new Xr("f\u007f\u0010\u0005\r\u0003?");
                    int i8 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        short s9 = s7;
                        int i9 = i8;
                        while (i9 != 0) {
                            int i10 = s9 ^ i9;
                            i9 = (s9 & i9) << 1;
                            s9 = i10 == true ? 1 : 0;
                        }
                        iArr3[i8] = abstractC0283bUUU3.kj((iBj2 - s9) - s8);
                        i8 = (i8 & 1) + (i8 | 1);
                    }
                    throw new AssertionError(new String(iArr3, 0, i8) + this.bU + QS.PU("4\u0002\u0002\u00060\u0003\u0004}|z|}mk&ksu\"pbic`p\u001b", (short) (C0478xe.UU() ^ (-23537))) + obj2);
                } catch (InvocationTargetException e3) {
                    Throwable targetException2 = e3.getTargetException();
                    if (targetException2 instanceof RuntimeException) {
                        throw ((RuntimeException) targetException2);
                    }
                    int iUU6 = Bf.UU();
                    short s10 = (short) (((~(-8603)) & iUU6) | ((~iUU6) & (-8603)));
                    int[] iArr4 = new int["\t#\u0017+(\u001e\u0019+\u0011\u0011I\u0010(\u0014\u0013\u001f8.11".length()];
                    Xr xr4 = new Xr("\t#\u0017+(\u001e\u0019+\u0011\u0011I\u0010(\u0014\u0013\u001f8.11");
                    int i11 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        iArr4[i11] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((~i11) & s10) | ((~s10) & i11)));
                        int i12 = 1;
                        while (i12 != 0) {
                            int i13 = i11 ^ i12;
                            i12 = (i11 & i12) << 1;
                            i11 = i13;
                        }
                    }
                    AssertionError assertionError3 = new AssertionError(new String(iArr4, 0, i11));
                    assertionError3.initCause(targetException2);
                    throw assertionError3;
                }
            case 4:
                return Boolean.valueOf(UU(objArr[0].getClass()) != null);
            default:
                return null;
        }
    }

    public Object HbU(T t, Object... objArr) {
        return Vrz(128752, t, objArr);
    }

    public boolean LbU(T t) {
        return ((Boolean) Vrz(4, t)).booleanValue();
    }

    public Object VbU(T t, Object... objArr) throws InvocationTargetException {
        return Vrz(56651, t, objArr);
    }

    public Object mnz(int i, Object... objArr) {
        return Vrz(i, objArr);
    }

    public Object wbU(T t, Object... objArr) {
        return Vrz(252353, t, objArr);
    }
}
