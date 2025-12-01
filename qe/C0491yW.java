package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: qe.yW, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0491yW {
    public String KU;
    public boolean PU;
    public boolean QU;
    public long UU = QN.UU;
    public boolean VU;
    public String bU;
    public String gU;
    public String kU;
    public boolean vU;

    public C0491yW() {
        short sUU = (short) (C0478xe.UU() ^ (-30031));
        int iUU = C0478xe.UU();
        this.gU = LX.pU("\u007f", sUU, (short) (((~(-31248)) & iUU) | ((~iUU) & (-31248))));
    }

    public static boolean gU(long j) throws Throwable {
        int iUU = GZ.UU();
        int i = ((~(-768027753)) & iUU) | ((~iUU) & (-768027753));
        int i2 = ((~(-1633751844)) & 1633752668) | ((~1633752668) & (-1633751844));
        int iUU2 = qd.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        short sUU = (short) (qd.UU() ^ i2);
        int[] iArr = new int["C\u0001x\u0004f".length()];
        Xr xr = new Xr("C\u0001x\u0004f");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s2 * sUU;
            int i4 = ((~s) & i3) | ((~i3) & s);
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
        Class<?> cls = Class.forName(new String(iArr, 0, s2));
        Class<?>[] clsArr = {Long.TYPE};
        Object[] objArr = {Long.valueOf(j)};
        int iUU3 = GZ.UU();
        short sUU2 = (short) (C0333iU.UU() ^ ((iUU3 | 768045496) & ((~iUU3) | (~768045496))));
        int[] iArr2 = new int["n;8{\u000e".length()];
        Xr xr2 = new Xr("n;8{\u000e");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i8 = sUU2 + s3;
            iArr2[s3] = abstractC0283bUUU2.kj(iBj2 - (((~i8) & s4) | ((~s4) & i8)));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s3 ^ i9;
                i9 = (s3 & i9) << 1;
                s3 = i10 == true ? 1 : 0;
            }
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, s3), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static Object iXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                C0491yW c0491yW = (C0491yW) objArr[0];
                String str = (String) objArr[1];
                boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                if (str == null) {
                    short sUU = (short) (qd.UU() ^ (-21675));
                    short sUU2 = (short) (qd.UU() ^ (-13161));
                    int[] iArr = new int["frqfou(FG+z\u0003z{".length()];
                    Xr xr = new Xr("frqfou(FG+z\u0003z{");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s = sUU;
                        int i3 = i2;
                        while (i3 != 0) {
                            int i4 = s ^ i3;
                            i3 = (s & i3) << 1;
                            s = i4 == true ? 1 : 0;
                        }
                        iArr[i2] = abstractC0283bUUU.kj((iBj - s) + sUU2);
                        i2 = (i2 & 1) + (i2 | 1);
                    }
                    throw new IllegalArgumentException(new String(iArr, 0, i2));
                }
                String str2 = (String) C0269Yv.nBz(278113, str);
                if (str2 != null) {
                    c0491yW.bU = str2;
                    c0491yW.PU = zBooleanValue;
                    return c0491yW;
                }
                int iUU = C0333iU.UU();
                short s2 = (short) ((iUU | 16017) & ((~iUU) | (~16017)));
                int[] iArr2 = new int["\u0006\u007fw\f\u0005zy\f}}:\u007f\f\u000b\u007f\t\u000f[B".length()];
                Xr xr2 = new Xr("\u0006\u007fw\f\u0005zy\f}}:\u007f\f\u000b\u007f\t\u000f[B");
                short s3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[s3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s2 + s3));
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = s3 ^ i5;
                        i5 = (s3 & i5) << 1;
                        s3 = i6 == true ? 1 : 0;
                    }
                }
                throw new IllegalArgumentException(new String(iArr2, 0, s3) + str);
            default:
                return null;
        }
    }
}
