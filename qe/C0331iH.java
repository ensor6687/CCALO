package qe;

import java.io.IOException;
import java.util.logging.Level;

/* renamed from: qe.iH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0331iH implements OV {
    public short KU;
    public final InterfaceC0353jw PU;
    public byte UU;
    public int bU;
    public int gU;
    public int kU;

    public C0331iH(InterfaceC0353jw interfaceC0353jw) {
        this.PU = interfaceC0353jw;
    }

    private Object IRz(int i, Object... objArr) throws IOException {
        int i2;
        int i3;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 844:
                return null;
            case 4252:
                return this.PU.sCU();
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                do {
                    int i4 = this.bU;
                    long j = -1;
                    if (i4 == 0) {
                        this.PU.rCU(this.KU);
                        this.KU = (short) 0;
                        if ((-1) - (((-1) - this.UU) | ((-1) - 4)) == 0) {
                            i2 = this.gU;
                            int iIntValue = ((Integer) C0302ew.VRz(154506, this.PU)).intValue();
                            this.bU = iIntValue;
                            this.kU = iIntValue;
                            byte b = (byte) ((-1) - (((-1) - this.PU.readByte()) | ((-1) - 255)));
                            this.UU = (byte) ((-1) - (((-1) - this.PU.readByte()) | ((-1) - 255)));
                            if (C0302ew.iU.isLoggable(Level.FINE)) {
                                C0302ew.iU.fine((String) XC.mGz(128754, true, Integer.valueOf(this.gU), Integer.valueOf(this.kU), Byte.valueOf(b), Byte.valueOf(this.UU)));
                            }
                            i3 = this.PU.readInt() & Integer.MAX_VALUE;
                            this.gU = i3;
                            if (b != 9) {
                                Object[] objArr2 = {Byte.valueOf(b)};
                                int iUU = ZK.UU();
                                throw C0302ew.KU(C0300eb.QU("+z(*?#X^ND_DIIPFDL9M;BB", (short) (((~16910) & iUU) | ((~iUU) & 16910))), objArr2);
                            }
                        }
                    } else {
                        long jWcU = this.PU.wcU(c0431tL, Math.min(jLongValue, i4));
                        if (jWcU != -1) {
                            this.bU = (int) (this.bU - jWcU);
                            j = jWcU;
                        }
                    }
                    return Long.valueOf(j);
                } while (i3 == i2);
                Object[] objArr3 = new Object[0];
                int iUU2 = ZK.UU();
                short s = (short) ((iUU2 | 15318) & ((~iUU2) | (~15318)));
                int[] iArr = new int["\u0010\u0014\n}\u0017y\u0005\u0003\b{\u007f\u0006p\u0003v{yJ\u001d\u001d\u001a\f\u0007\u0012l\u0007A\u0004\b\u007f\f\u0004\u0001~".length()];
                Xr xr = new Xr("\u0010\u0014\n}\u0017y\u0005\u0003\b{\u007f\u0006p\u0003v{yJ\u001d\u001d\u001a\f\u0007\u0012l\u0007A\u0004\b\u007f\f\u0004\u0001~");
                int i5 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = s;
                    int i6 = s;
                    while (i6 != 0) {
                        int i7 = s2 ^ i6;
                        i6 = (s2 & i6) << 1;
                        s2 = i7 == true ? 1 : 0;
                    }
                    int i8 = s2 + i5;
                    iArr[i5] = abstractC0283bUUU.kj((i8 & iBj) + (i8 | iBj));
                    i5++;
                }
                throw C0302ew.KU(new String(iArr, 0, i5), objArr3);
            default:
                return null;
        }
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IRz(206844, new Object[0]);
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return IRz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) IRz(179352, new Object[0]);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) IRz(344938, c0431tL, Long.valueOf(j))).longValue();
    }
}
