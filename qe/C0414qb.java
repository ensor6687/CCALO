package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* renamed from: qe.qb, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0414qb {
    public final ByteBuffer KU;
    public final SZ PU;
    public final long UU;
    public final long bU;
    public final ByteBuffer gU;
    public final long kU;

    public C0414qb(SZ sz, ByteBuffer byteBuffer, long j, long j2, long j3, ByteBuffer byteBuffer2) {
        this.PU = sz;
        this.KU = byteBuffer;
        this.UU = j;
        this.bU = j2;
        this.kU = j3;
        this.gU = byteBuffer2;
    }

    public static int UU(byte[] bArr, int i) {
        int i2 = i / 8;
        if (bArr.length <= i2) {
            return -1;
        }
        byte b = bArr.length - 1 == i2 ? (byte) 0 : bArr[(i2 & 1) + (1 | i2)];
        int i3 = (i % 24) / 6;
        if (i3 == 0) {
            return (-1) - (((-1) - (bArr[i2] >> 2)) | ((-1) - 63));
        }
        if (i3 == 1) {
            return (-1) - (((-1) - ((bArr[i2] << 4) & 48)) & ((-1) - ((b >> 4) & 15)));
        }
        if (i3 != 2) {
            if (i3 != 3) {
                return 0;
            }
            byte b2 = bArr[i2];
            return (b2 + 63) - (b2 | 63);
        }
        int i4 = (-1) - (((-1) - (bArr[i2] << 2)) | ((-1) - 60));
        int i5 = b >> 6;
        int i6 = (i5 + 3) - (i5 | 3);
        return (i4 + i6) - (i4 & i6);
    }

    public static void gU() throws Throwable {
        int i = (((~1444263690) & 149027853) | ((~149027853) & 1444263690)) ^ (-1593052086);
        int iUU = Bf.UU();
        int i2 = ((~(-1185737261)) & iUU) | ((~iUU) & (-1185737261));
        int iUU2 = KK.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int iUU3 = KK.UU();
        Object[] objArr = new Object[0];
        int i3 = (60283928 | 145795620) & ((~60283928) | (~145795620));
        int i4 = (i3 | 187108738) & ((~i3) | (~187108738));
        int iUU4 = C0333iU.UU();
        Method declaredMethod = Class.forName(C0388nq.GU("A4{\u00142", s, (short) (((~i2) & iUU3) | ((~iUU3) & i2)))).getDeclaredMethod(C0470xS.bU("(1$'R", (short) ((iUU4 | i4) & ((~iUU4) | (~i4)))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [int] */
    public static void kU() throws Throwable {
        int iUU = C0333iU.UU();
        int i = ((~452266795) & 572630311) | ((~572630311) & 452266795);
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int i3 = (1959817862 | 962678682) & ((~1959817862) | (~962678682));
        int i4 = (i3 | (-1303471311)) & ((~i3) | (~(-1303471311)));
        int iUU2 = C0478xe.UU();
        short s = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
        short sUU = (short) (C0478xe.UU() ^ i4);
        int[] iArr = new int["#w]4\u0013".length()];
        Xr xr = new Xr("#w]4\u0013");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i5 = s + s;
            int i6 = s2 * sUU;
            int i7 = C0495yd.UU[s2 % C0495yd.UU.length] ^ ((i5 & i6) + (i5 | i6));
            while (iBj != 0) {
                int i8 = i7 ^ iBj;
                iBj = (i7 & iBj) << 1;
                i7 = i8;
            }
            iArr[s2] = abstractC0283bUUU.kj(i7);
            s2 = (s2 & 1) + (s2 | 1);
        }
        Class<?> cls = Class.forName(new String(iArr, 0, s2));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int iUU3 = C0333iU.UU();
        int i9 = (iUU3 | 953482412) & ((~iUU3) | (~953482412));
        int iUU4 = C0478xe.UU();
        short s3 = (short) (((~i9) & iUU4) | ((~iUU4) & i9));
        int[] iArr2 = new int["N;J".length()];
        Xr xr2 = new Xr("N;J");
        int i10 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i10] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s3 ^ i10));
            i10++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, i10), clsArr);
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
