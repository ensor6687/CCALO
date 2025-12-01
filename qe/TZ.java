package qe;

import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class TZ {
    public static Method bU(Object obj, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException e) {
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = (2051784551 | 881298905) & ((~2051784551) | (~881298905));
        int i2 = (i | 1322008289) & ((~i) | (~1322008289));
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | i2) & ((~iUU) | (~i2)));
        int[] iArr = new int["Ohxmuk(".length()];
        Xr xr = new Xr("Ohxmuk(");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = s + s;
            int i5 = (i4 & s) + (i4 | s);
            iArr[i3] = abstractC0283bUUU.kj(iBj - ((i5 & i3) + (i5 | i3)));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i3 ^ i6;
                i6 = (i3 & i6) << 1;
                i3 = i7;
            }
        }
        StringBuilder sbAppend = sb.append(new String(iArr, 0, i3)).append(str);
        int i8 = ((~(-1877029935)) & 1877043343) | ((~1877043343) & (-1877029935));
        int i9 = ((284893188 | 615759285) & ((~284893188) | (~615759285))) ^ (-877196840);
        int iUU2 = C0478xe.UU();
        short s2 = (short) ((iUU2 | i8) & ((~iUU2) | (~i8)));
        short sUU = (short) (C0478xe.UU() ^ i9);
        int[] iArr2 = new int["e<-7*`0 0\u001e) .\u001e**U".length()];
        Xr xr2 = new Xr("e<-7*`0 0\u001e) .\u001e**U");
        int i10 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i11 = (s2 & i10) + (s2 | i10);
            iArr2[i10] = abstractC0283bUUU2.kj((i11 & iBj2) + (i11 | iBj2) + sUU);
            i10++;
        }
        StringBuilder sbAppend2 = sbAppend.append(new String(iArr2, 0, i10)).append(Arrays.asList(clsArr));
        int i12 = ((1551422215 | 715308212) & ((~1551422215) | (~715308212))) ^ 1994007289;
        int iUU3 = ZK.UU();
        short s3 = (short) (((~i12) & iUU3) | ((~iUU3) & i12));
        int[] iArr3 = new int["\u0007VX^\u000bR\\c]T\u0011[a\u0014".length()];
        Xr xr3 = new Xr("\u0007VX^\u000bR\\c]T\u0011[a\u0014");
        int i13 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int i14 = (s3 & s3) + (s3 | s3);
            iArr3[i13] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((i14 & i13) + (i14 | i13)));
            i13 = (i13 & 1) + (i13 | 1);
        }
        throw new NoSuchMethodException(sbAppend2.append(new String(iArr3, 0, i13)).append(obj.getClass()).toString());
    }

    public static void kU(float f) {
        if (f < 0.0f) {
            int i = 1392906111 ^ 1571280940;
            C0332iK.UU = (C0332iK.UU + f) % Float.intBitsToFloat(((~1302452051) & i) | ((~i) & 1302452051));
        }
    }
}
