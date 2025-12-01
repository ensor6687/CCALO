package qe;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlinx.coroutines.DebugKt;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class VX {
    public File UU;
    public String bU;
    public String kU;

    public VX(String str, String str2, File file) {
        this.kU = str;
        this.bU = str2;
        this.UU = file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [int] */
    public static byte[] UU(long j, int i) throws Throwable {
        int i2 = ((1948532433 | 1609505460) & ((~1948532433) | (~1609505460))) ^ 734750883;
        int i3 = ((~1372857097) & 574868756) | ((~574868756) & 1372857097);
        int i4 = (i3 | 1939325860) & ((~i3) | (~1939325860));
        int iUU = GZ.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        int iUU2 = GZ.UU();
        short s2 = (short) (((~i4) & iUU2) | ((~iUU2) & i4));
        int[] iArr = new int["\u0010\u0005Nr\u001a".length()];
        Xr xr = new Xr("\u0010\u0005Nr\u001a");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + s3)) - s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        Class<?> cls = Class.forName(new String(iArr, 0, s3));
        int i5 = 1659300739 ^ 1032617650;
        Class<?>[] clsArr = new Class[((~1600820531) & i5) | ((~i5) & 1600820531)];
        clsArr[0] = Long.TYPE;
        clsArr[1] = Integer.TYPE;
        Object[] objArr = new Object[GZ.UU() ^ 768039529];
        objArr[0] = Long.valueOf(j);
        objArr[1] = Integer.valueOf(i);
        int i6 = ((~(-1348450387)) & 1348459324) | ((~1348459324) & (-1348450387));
        int iUU3 = C0478xe.UU();
        Method declaredMethod = cls.getDeclaredMethod(QS.PU(DebugKt.DEBUG_PROPERTY_VALUE_ON, (short) (((~i6) & iUU3) | ((~iUU3) & i6))), clsArr);
        try {
            declaredMethod.setAccessible(true);
            byte[] bArr = (byte[]) declaredMethod.invoke(null, objArr);
            if (bArr != null) {
                return bArr;
            }
            throw new IOException();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    private Object fmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4856:
                int iUU = C0333iU.UU();
                short s = (short) ((iUU | 143) & ((~iUU) | (~143)));
                int[] iArr = new int["\u0019\bZ57\u0010(j\u000f\u0018\u0004e'z2".length()];
                Xr xr = new Xr("\u0019\bZ57\u0010(j\u000f\u0018\u0004e'z2");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[i2 % C0495yd.UU.length] ^ ((s & i2) + (s | i2))));
                    i2++;
                }
                StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, i2)).append(this.kU);
                int iUU2 = Xe.UU();
                short s2 = (short) (((~(-4031)) & iUU2) | ((~iUU2) & (-4031)));
                int[] iArr2 = new int["RVI\u000f\u0011\u0013\u000b\u0013\u0005\u0010\u0007]F".length()];
                Xr xr2 = new Xr("RVI\u000f\u0011\u0013\u000b\u0013\u0005\u0010\u0007]F");
                short s3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    int i3 = (s2 & s3) + (s2 | s3);
                    while (iBj != 0) {
                        int i4 = i3 ^ iBj;
                        iBj = (i3 & iBj) << 1;
                        i3 = i4;
                    }
                    iArr2[s3] = abstractC0283bUUU2.kj(i3);
                    s3 = (s3 & 1) + (s3 | 1);
                }
                return sbAppend.append(new String(iArr2, 0, s3)).append(this.bU).append(C0317gZ.KU("\u001a\u001e\u0011VXZR)", (short) (ZK.UU() ^ 17346))).append(this.UU).append('}').toString();
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return fmz(i, objArr);
    }

    public String toString() {
        return (String) fmz(391106, new Object[0]);
    }
}
