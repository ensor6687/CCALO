package qe;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class JL extends AbstractC0457vw {
    public final /* synthetic */ C0238Lw KU;
    public boolean gU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JL(C0238Lw c0238Lw) {
        super(c0238Lw);
        this.KU = c0238Lw;
    }

    private Object Udz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 844:
                if (this.UU) {
                    return null;
                }
                if (!this.gU) {
                    zfU(false);
                }
                this.UU = true;
                return null;
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                if (jLongValue >= 0) {
                    if (this.UU) {
                        short sUU = (short) (C0478xe.UU() ^ (-6998));
                        int iUU2 = C0478xe.UU();
                        throw new IllegalStateException(LX.pU("UcbE\n\u007f", sUU, (short) ((iUU2 | (-14295)) & ((~iUU2) | (~(-14295))))));
                    }
                    long j = -1;
                    if (!this.gU) {
                        long jWcU = this.KU.KU.wcU(c0431tL, jLongValue);
                        if (jWcU == -1) {
                            this.gU = true;
                            zfU(true);
                        } else {
                            j = jWcU;
                        }
                    }
                    return Long.valueOf(j);
                }
                short sUU2 = (short) (KK.UU() ^ (-20649));
                int[] iArr = new int["<TPB!NUOV\u0003 \u0005\u0016!\b".length()];
                Xr xr = new Xr("<TPB!NUOV\u0003 \u0005\u0016!\b");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s = sUU2;
                    int i3 = i2;
                    while (i3 != 0) {
                        int i4 = s ^ i3;
                        i3 = (s & i3) << 1;
                        s = i4 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(iBj - s);
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = i2 ^ i5;
                        i5 = (i2 & i5) << 1;
                        i2 = i6;
                    }
                }
                throw new IllegalArgumentException(new String(iArr, 0, i2) + jLongValue);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public static void VU(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            return;
        }
        int i = (1413069105 | 1025817489) & ((~1413069105) | (~1025817489));
        int i2 = (i | (-1763539835)) & ((~i) | (~(-1763539835)));
        int iUU = KK.UU();
        short s = (short) ((iUU | i2) & ((~iUU) | (~i2)));
        int[] iArr = new int["\u0016\u0017c8-\u000e\u000ff1]\tmTI\u0012i\u000f\bA^',\f\u0018QJ\u0017\u000bD\u0010|\u0019Lqy0\u000e{\u0005dqR.".length()];
        Xr xr = new Xr("\u0016\u0017c8-\u000e\u000ff1]\tmTI\u0012i\u000f\bA^',\f\u0018QJ\u0017\u000bD\u0010|\u0019Lqy0\u000e{\u0005dqR.");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i3 % C0495yd.UU.length];
            int i4 = (s & s) + (s | s);
            int i5 = i3;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i3] = abstractC0283bUUU.kj(((s2 | i4) & ((~s2) | (~i4))) + iBj);
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i3 ^ i7;
                i7 = (i3 & i7) << 1;
                i3 = i8;
            }
        }
        throw new IllegalArgumentException(new String(iArr, 0, i3));
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Udz(186244, new Object[0]);
    }

    @Override // qe.AbstractC0457vw, qe.OV
    public Object mnz(int i, Object... objArr) {
        return Udz(i, objArr);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) Udz(483988, c0431tL, Long.valueOf(j))).longValue();
    }
}
