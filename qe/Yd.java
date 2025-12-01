package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Yd implements QU {
    @Override // qe.QU
    public int OvU(byte[] bArr) {
        int length = bArr.length;
        int i = -1;
        while (i != 0) {
            int i2 = length ^ i;
            i = (length & i) << 1;
            length = i2;
        }
        byte b = bArr[length];
        int i3 = b & 255;
        int i4 = 1;
        while (i4 < i3) {
            int length2 = bArr.length;
            int i5 = -1;
            while (i5 != 0) {
                int i6 = length2 ^ i5;
                i5 = (length2 & i5) << 1;
                length2 = i6;
            }
            if (bArr[length2 - i4] != b) {
                throw new IllegalArgumentException();
            }
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i4 ^ i7;
                i7 = (i4 & i7) << 1;
                i4 = i8;
            }
        }
        return bArr.length - i3;
    }

    @Override // qe.QU
    public byte[] WcU(byte[] bArr, int i, int i2) throws Throwable {
        int iUU = KK.UU();
        int i3 = ((~(-377009464)) & iUU) | ((~iUU) & (-377009464));
        int iUU2 = C0478xe.UU();
        int i4 = ((~(-1811335012)) & 1706184813) | ((~1706184813) & (-1811335012));
        int i5 = ((~i4) & iUU2) | ((~iUU2) & i4);
        int iUU3 = KK.UU();
        short s = (short) (((~i3) & iUU3) | ((~iUU3) & i3));
        int iUU4 = KK.UU();
        short s2 = (short) ((iUU4 | i5) & ((~iUU4) | (~i5)));
        int[] iArr = new int["4!(\u000b/".length()];
        Xr xr = new Xr("4!(\u000b/");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i6 = s + s + (s3 * s2);
            int i7 = (s4 | i6) & ((~s4) | (~i6));
            while (iBj != 0) {
                int i8 = i7 ^ iBj;
                iBj = (i7 & iBj) << 1;
                i7 = i8;
            }
            iArr[s3] = abstractC0283bUUU.kj(i7);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s3 ^ i9;
                i9 = (s3 & i9) << 1;
                s3 = i10 == true ? 1 : 0;
            }
        }
        Class<?> cls = Class.forName(new String(iArr, 0, s3));
        Class<?>[] clsArr = {Integer.TYPE};
        Object[] objArr = {Integer.valueOf(i2)};
        int iUU5 = Bf.UU();
        int i11 = ((~1185728023) & iUU5) | ((~iUU5) & 1185728023);
        int iUU6 = ZK.UU();
        short s5 = (short) ((iUU6 | i11) & ((~iUU6) | (~i11)));
        int[] iArr2 = new int["32".length()];
        Xr xr2 = new Xr("32");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s6] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s5 | s6) & ((~s5) | (~s6))));
            int i12 = 1;
            while (i12 != 0) {
                int i13 = s6 ^ i12;
                i12 = (s6 & i12) << 1;
                s6 = i13 == true ? 1 : 0;
            }
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, s6), clsArr);
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
            int i14 = i2 - (i % i2);
            int i15 = i;
            int i16 = i14;
            while (i16 != 0) {
                int i17 = i15 ^ i16;
                i16 = (i15 & i16) << 1;
                i15 = i17;
            }
            if (bArr.length != i15) {
                bArr = Arrays.copyOf(bArr, i15);
            }
            Arrays.fill(bArr, i, bArr.length, (byte) i14);
            return bArr;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    @Override // qe.QU
    public byte[] vCU(byte[] bArr) throws Throwable {
        int i = 1261953453 ^ (-1261929341);
        int i2 = ((~1583132722) & 161212533) | ((~161212533) & 1583132722);
        int i3 = (i2 | (-1472662086)) & ((~i2) | (~(-1472662086)));
        int iUU = Bf.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int iUU2 = Bf.UU();
        Object[] objArr = {bArr};
        int i4 = 97174894 ^ (-97187218);
        int iUU3 = C0478xe.UU() ^ (((~(-497920051)) & 334054732) | ((~334054732) & (-497920051)));
        int iUU4 = qd.UU();
        Method method = Class.forName(LK.qU("c\u001b\t\u001aJ", s, (short) (((~i3) & iUU2) | ((~iUU2) & i3)))).getMethod(C0368kv.BU("\u0002*\n", (short) ((iUU4 | i4) & ((~iUU4) | (~i4))), (short) (qd.UU() ^ iUU3)), byte[].class);
        try {
            method.setAccessible(true);
            return Arrays.copyOf(bArr, ((Integer) method.invoke(this, objArr)).intValue());
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
