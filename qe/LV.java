package qe;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class LV extends OutputStream {
    public final /* synthetic */ ZS UU;

    public LV(ZS zs) {
        this.UU = zs;
    }

    public static Object Ypz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                YT yt = (YT) objArr[0];
                int[] iArr = (int[]) objArr[1];
                C0248Px[] c0248PxArr = (C0248Px[]) objArr[2];
                int iIntValue = ((Integer) yt.mnz(41206, iArr, 5)).intValue() + 257;
                int iIntValue2 = ((Integer) yt.mnz(236906, iArr, 5)).intValue();
                int i2 = 1;
                while (i2 != 0) {
                    int i3 = iIntValue2 ^ i2;
                    i2 = (iIntValue2 & i2) << 1;
                    iIntValue2 = i3;
                }
                int i4 = 4;
                int iIntValue3 = ((Integer) yt.mnz(20606, iArr, 4)).intValue();
                while (i4 != 0) {
                    int i5 = iIntValue3 ^ i4;
                    i4 = (iIntValue3 & i4) << 1;
                    iIntValue3 = i5;
                }
                int[] iArr2 = new int[19];
                for (int i6 = 0; i6 < iIntValue3; i6 = (i6 & 1) + (i6 | 1)) {
                    iArr2[C0468xK.UU[i6]] = (byte) ((Integer) yt.mnz(56656, iArr, 3)).intValue();
                }
                C0248Px c0248Px = new C0248Px(iArr2);
                int[] iArr3 = new int[iIntValue];
                C0225Ik.gU(yt, iArr, iArr3, c0248Px);
                C0248Px c0248Px2 = new C0248Px(iArr3);
                int[] iArr4 = new int[iIntValue2];
                C0225Ik.gU(yt, iArr, iArr4, c0248Px);
                C0248Px c0248Px3 = new C0248Px(iArr4);
                c0248PxArr[0] = c0248Px2;
                c0248PxArr[1] = c0248Px3;
                break;
        }
        return null;
    }

    public static int kU(byte[] bArr) {
        byte[] bArrVU = YT.VU();
        int iUU = KK.UU();
        int iUU2 = oa.UU(bArrVU[((~377004790) & iUU) | ((~iUU) & 377004790)]);
        int i = (1792080183 | 2097197140) & ((~1792080183) | (~2097197140));
        byte b = bArr[((~399526246) & i) | ((~i) & 399526246)];
        byte b2 = bArr[GZ.UU() ^ (((~1209112565) & 1708576152) | ((~1708576152) & 1209112565))];
        int i2 = ((~b2) & b) | ((~b) & b2);
        int i3 = (1178963751 | 1809259774) & ((~1178963751) | (~1809259774));
        int i4 = i2 ^ bArr[((~764580830) & i3) | ((~i3) & 764580830)];
        int i5 = ((~509760336) & 101001818) | ((~101001818) & 509760336);
        int i6 = i4 ^ bArr[(i5 | 409434370) & ((~i5) | (~409434370))];
        int i7 = (1939487169 | 522553401) & ((~1939487169) | (~522553401));
        byte b3 = bArr[((~1824502257) & i7) | ((~i7) & 1824502257)];
        return iUU2 & (i6 | b3) & ((~i6) | (~b3));
    }

    private Object opz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 844:
                this.UU.close();
                return null;
            case 1317:
                if (this.UU.UU) {
                    return null;
                }
                this.UU.flush();
                return null;
            case 4856:
                StringBuilder sbAppend = new StringBuilder().append(this.UU);
                int iUU = C0478xe.UU();
                short s = (short) ((iUU | (-22968)) & ((~iUU) | (~(-22968))));
                int[] iArr = new int["P\u0013\u001a\u001a\u0017\u001d\u001d|\u001f\u001e\u0012\u000f\u001cWY".length()];
                Xr xr = new Xr("P\u0013\u001a\u001a\u0017\u001d\u001d|\u001f\u001e\u0012\u000f\u001cWY");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = (s & s) + (s | s);
                    int i4 = i2;
                    while (i4 != 0) {
                        int i5 = i3 ^ i4;
                        i4 = (i3 & i4) << 1;
                        i3 = i5;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(iBj - i3);
                    i2 = (i2 & 1) + (i2 | 1);
                }
                return sbAppend.append(new String(iArr, 0, i2)).toString();
            case 5063:
                int iIntValue = ((Integer) objArr[0]).intValue();
                if (this.UU.UU) {
                    throw new IOException(XW.jU("fXT).B", (short) (C0333iU.UU() ^ 445), (short) (C0333iU.UU() ^ 2346)));
                }
                this.UU.vvU();
                return null;
            case 5067:
                byte[] bArr = (byte[]) objArr[0];
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                int iIntValue3 = ((Integer) objArr[2]).intValue();
                if (this.UU.UU) {
                    int iUU2 = C0478xe.UU();
                    throw new IOException(uq.vU("\u0012\u001c %\u0010\u0010", (short) ((iUU2 | (-6165)) & ((~iUU2) | (~(-6165))))));
                }
                this.UU.vvU();
                return null;
            default:
                return null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        opz(351044, new Object[0]);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        opz(88867, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return opz(i, objArr);
    }

    public String toString() {
        return (String) opz(30606, new Object[0]);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        opz(149263, Integer.valueOf(i));
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        opz(236817, bArr, Integer.valueOf(i), Integer.valueOf(i2));
    }
}
