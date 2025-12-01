package qe;

import java.io.IOException;

/* renamed from: qe.iw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class AbstractC0340iw implements OV {
    public final OV UU;

    public AbstractC0340iw(OV ov) {
        if (ov != null) {
            this.UU = ov;
            return;
        }
        int iUU = ZK.UU();
        short s = (short) ((iUU | 10617) & ((~iUU) | (~10617)));
        short sUU = (short) (ZK.UU() ^ 16525);
        int[] iArr = new int["<]\u0004\u0012\u0014dt2WX#=r\nit".length()];
        Xr xr = new Xr("<]\u0004\u0012\u0014dt2WX#=r\nit");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i = (s2 * sUU) + s;
            iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i) & s3) | ((~s3) & i)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        throw new IllegalArgumentException(new String(iArr, 0, s2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [int] */
    private Object cTz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this.UU;
            case 844:
                this.UU.close();
                return null;
            case 4252:
                return this.UU.sCU();
            case 4856:
                StringBuilder sbAppend = new StringBuilder().append(getClass().getSimpleName());
                int iUU = qd.UU();
                short s = (short) (((~(-32624)) & iUU) | ((~iUU) & (-32624)));
                int[] iArr = new int["U".length()];
                Xr xr = new Xr("U");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + i2));
                    i2++;
                }
                StringBuilder sbAppend2 = sbAppend.append(new String(iArr, 0, i2)).append(this.UU.toString());
                short sUU = (short) (qd.UU() ^ (-11033));
                int iUU2 = qd.UU();
                short s2 = (short) (((~(-28019)) & iUU2) | ((~iUU2) & (-28019)));
                int[] iArr2 = new int["M".length()];
                Xr xr2 = new Xr("M");
                short s3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2) - ((sUU & s3) + (sUU | s3));
                    iArr2[s3] = abstractC0283bUUU2.kj((iBj & s2) + (iBj | s2));
                    s3 = (s3 & 1) + (s3 | 1);
                }
                return sbAppend2.append(new String(iArr2, 0, s3)).toString();
            case 5038:
                return Long.valueOf(this.UU.wcU((C0431tL) objArr[0], ((Long) objArr[1]).longValue()));
            default:
                return null;
        }
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        cTz(196544, new Object[0]);
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return cTz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) cTz(472902, new Object[0]);
    }

    public String toString() {
        return (String) cTz(360206, new Object[0]);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) cTz(283138, c0431tL, Long.valueOf(j))).longValue();
    }
}
