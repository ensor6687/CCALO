package qe;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* renamed from: qe.qL, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0407qL extends AbstractC0457vw {
    public final /* synthetic */ C0238Lw KU;
    public long gU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0407qL(C0238Lw c0238Lw, long j) throws IOException {
        super(c0238Lw);
        this.KU = c0238Lw;
        this.gU = j;
        if (j == 0) {
            zfU(true);
        }
    }

    public static boolean jU(int i) {
        return false;
    }

    private Object tVz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 844:
                if (this.UU) {
                    return null;
                }
                if (this.gU != 0 && !((Boolean) C0269Yv.nBz(139062, this, 100, TimeUnit.MILLISECONDS)).booleanValue()) {
                    zfU(false);
                }
                this.UU = true;
                return null;
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                if (jLongValue < 0) {
                    int iUU2 = C0333iU.UU();
                    throw new IllegalArgumentException(QS.PU("<RL<\u0019DIAFp\fn}\u0007k", (short) ((iUU2 | 32206) & ((~iUU2) | (~32206)))) + jLongValue);
                }
                if (this.UU) {
                    int iUU3 = qd.UU();
                    short s = (short) ((iUU3 | (-1726)) & ((~iUU3) | (~(-1726))));
                    int iUU4 = qd.UU();
                    throw new IllegalStateException(C0368kv.BU("%/38++", s, (short) (((~(-1257)) & iUU4) | ((~iUU4) & (-1257)))));
                }
                long j = -1;
                if (this.gU != 0) {
                    long jWcU = this.KU.KU.wcU(c0431tL, Math.min(this.gU, jLongValue));
                    if (jWcU == -1) {
                        zfU(false);
                        int iUU5 = Xe.UU();
                        short s2 = (short) (((~(-6583)) & iUU5) | ((~iUU5) & (-6583)));
                        int iUU6 = Xe.UU();
                        short s3 = (short) ((iUU6 | (-8556)) & ((~iUU6) | (~(-8556))));
                        int[] iArr = new int["6>t\u00180Ta\u0013CB\u001e3;AL\u001cr,~OmP\u001cH".length()];
                        Xr xr = new Xr("6>t\u00180Ta\u0013CB\u001e3;AL\u001cr,~OmP\u001cH");
                        int i2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i2 * s3) ^ s2));
                            i2++;
                        }
                        throw new ProtocolException(new String(iArr, 0, i2));
                    }
                    long j2 = this.gU - jWcU;
                    this.gU = j2;
                    if (j2 == 0) {
                        zfU(true);
                    }
                    j = jWcU;
                }
                return Long.valueOf(j);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        tVz(26594, new Object[0]);
    }

    @Override // qe.AbstractC0457vw, qe.OV
    public Object mnz(int i, Object... objArr) {
        return tVz(i, objArr);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) tVz(437638, c0431tL, Long.valueOf(j))).longValue();
    }
}
