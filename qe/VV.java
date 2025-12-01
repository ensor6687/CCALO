package qe;

import java.io.InputStream;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class VV extends InputStream {
    public final /* synthetic */ C0431tL UU;

    public VV(C0431tL c0431tL) {
        this.UU = c0431tL;
    }

    private Object Omz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 682:
                return Integer.valueOf((int) Math.min(this.UU.UU, 2147483647L));
            case 844:
                return null;
            case 3982:
                return Integer.valueOf(this.UU.UU > 0 ? (-1) - (((-1) - this.UU.readByte()) | ((-1) - 255)) : -1);
            case 3986:
                return Integer.valueOf(this.UU.read((byte[]) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue()));
            case 4856:
                return this.UU + C0470xS.bU("o,25;;\u001b=<0-:uw", (short) (C0478xe.UU() ^ (-6247)));
            default:
                return null;
        }
    }

    public static void PU() {
        int iUU = Xe.UU();
        int i = ((~430317060) & iUU) | ((~iUU) & 430317060);
        int iUU2 = KK.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int[] iArr = new int["!\u0016_\n\u000e".length()];
        Xr xr = new Xr("!\u0016_\n\u000e");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s + s;
            int i4 = s;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            iArr[i2] = abstractC0283bUUU.kj(iBj - ((i3 & i2) + (i3 | i2)));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i2 ^ i6;
                i6 = (i2 & i6) << 1;
                i2 = i7;
            }
        }
        String str = new String(iArr, 0, i2);
        int iUU3 = qd.UU();
        int i8 = (1420759570 | 1895412929) & ((~1420759570) | (~1895412929));
        int i9 = ((~i8) & iUU3) | ((~iUU3) & i8);
        int i10 = ((~1670799999) & 1670784907) | ((~1670784907) & 1670799999);
        int iUU4 = ZK.UU();
        short s2 = (short) (((~i9) & iUU4) | ((~iUU4) & i9));
        int iUU5 = ZK.UU();
        Kq.kU(str, C0388nq.GU("xw", s2, (short) (((~i10) & iUU5) | ((~iUU5) & i10))));
    }

    @Override // java.io.InputStream
    public int available() {
        return ((Integer) Omz(417832, new Object[0])).intValue();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Omz(196544, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Omz(i, objArr);
    }

    @Override // java.io.InputStream
    public int read() {
        return ((Integer) Omz(14282, new Object[0])).intValue();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return ((Integer) Omz(91536, bArr, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public String toString() {
        return (String) Omz(380806, new Object[0]);
    }
}
