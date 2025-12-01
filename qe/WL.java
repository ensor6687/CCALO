package qe;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class WL implements OV {
    public static long VU = -1;
    public static byte[] gU = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public static int kU = 65533;
    public final /* synthetic */ InputStream UU;
    public final /* synthetic */ C0472xV bU;

    public WL(C0472xV c0472xV, InputStream inputStream) {
        this.bU = c0472xV;
        this.UU = inputStream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [int] */
    public static EnumC0349jf UU() {
        Object obj;
        int i = (672101462 | 735057658) & ((~672101462) | (~735057658));
        short sUU = (short) (Bf.UU() ^ (((~(-64962772)) & i) | ((~i) & (-64962772))));
        int[] iArr = new int["\u0014\tR\u0010\r".length()];
        Xr xr = new Xr("\u0014\tR\u0010\r");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(((sUU | s) & ((~sUU) | (~s))) + abstractC0283bUUU.bj(iHm));
            s = (s & 1) + (s | 1);
        }
        String str = new String(iArr, 0, s);
        int iUU = qd.UU() ^ 609673533;
        int i2 = ((2131051955 | 630870752) & ((~2131051955) | (~630870752))) ^ 1520376729;
        short sUU2 = (short) (C0333iU.UU() ^ iUU);
        int iUU2 = C0333iU.UU();
        short s2 = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int[] iArr2 = new int["J3".length()];
        Xr xr2 = new Xr("J3");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i4 = sUU2 + i3;
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(i4 - s2);
            i3++;
        }
        String str2 = new String(iArr2, 0, i3);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        return (EnumC0349jf) obj;
    }

    private Object nGz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 844:
                this.UU.close();
                return null;
            case 4252:
                return this.bU;
            case 4856:
                int iUU = C0333iU.UU();
                short s = (short) ((iUU | 128) & ((~iUU) | (~128)));
                int iUU2 = C0333iU.UU();
                StringBuilder sbAppend = new StringBuilder(C0388nq.GU("QLQM=>\u007f", s, (short) ((iUU2 | 10468) & ((~iUU2) | (~10468))))).append(this.UU);
                int iUU3 = Xe.UU();
                return sbAppend.append(C0470xS.bU(",", (short) ((iUU3 | (-30843)) & ((~iUU3) | (~(-30843)))))).toString();
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                long j = 0;
                if (jLongValue >= 0) {
                    if (jLongValue != 0) {
                        this.bU.LKU();
                        C0511zV c0511zV = (C0511zV) c0431tL.mnz(267815, 1);
                        int i2 = this.UU.read(c0511zV.vU, c0511zV.UU, (int) Math.min(jLongValue, 2048 - c0511zV.UU));
                        if (i2 == -1) {
                            j = -1;
                        } else {
                            int i3 = c0511zV.UU;
                            c0511zV.UU = (i3 & i2) + (i3 | i2);
                            j = i2;
                            c0431tL.UU += j;
                        }
                    }
                    return Long.valueOf(j);
                }
                short sUU = (short) (C0478xe.UU() ^ (-22323));
                int[] iArr = new int["Xpl^=jqkr\u001f<!2=$".length()];
                Xr xr = new Xr("Xpl^=jqkr\u001f<!2=$");
                int i4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i5 = (sUU & sUU) + (sUU | sUU);
                    int i6 = sUU;
                    while (i6 != 0) {
                        int i7 = i5 ^ i6;
                        i6 = (i5 & i6) << 1;
                        i5 = i7;
                    }
                    iArr[i4] = abstractC0283bUUU.kj(iBj - ((i5 & i4) + (i5 | i4)));
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i4 ^ i8;
                        i8 = (i4 & i8) << 1;
                        i4 = i9;
                    }
                }
                throw new IllegalArgumentException(new String(iArr, 0, i4) + jLongValue);
            default:
                return null;
        }
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        nGz(93544, new Object[0]);
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return nGz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) nGz(230852, new Object[0]);
    }

    public String toString() {
        return (String) nGz(154206, new Object[0]);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) nGz(380988, c0431tL, Long.valueOf(j))).longValue();
    }
}
