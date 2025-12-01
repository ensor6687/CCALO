package qe;

import java.io.IOException;

/* renamed from: qe.qw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0424qw implements OV {
    public final /* synthetic */ OV UU;
    public final /* synthetic */ C0403pw bU;

    public C0424qw(C0403pw c0403pw, OV ov) {
        this.bU = c0403pw;
        this.UU = ov;
    }

    public static String UU() throws ClassNotFoundException {
        int i = (((~337379540) & 65880393) | ((~65880393) & 337379540)) ^ (-401685412);
        int iUU = Bf.UU();
        try {
            Class<?> cls = Class.forName(ServiceConnectionC0361kT.gU("\u0014 \u0015\"\u001e\u0017\u0011Y\u001a\u001dVi\u001c\u000f\u0011\b", (short) (((~i) & iUU) | ((~iUU) & i))));
            short sUU = (short) (C0333iU.UU() ^ (2035586531 ^ 2035590247));
            int[] iArr = new int["cVbhXRScc_Q]".length()];
            Xr xr = new Xr("cVbhXRScc_Q]");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int i3 = (sUU & sUU) + (sUU | sUU);
                iArr[i2] = abstractC0283bUUU.kj((i3 & i2) + (i3 | i2) + abstractC0283bUUU.bj(iHm));
                i2 = (i2 & 1) + (i2 | 1);
            }
            String str = (String) cls.getField(new String(iArr, 0, i2)).get(null);
            return str.substring(0, Math.min(str.length(), 270100282 ^ 270100250));
        } catch (Exception e) {
            return null;
        }
    }

    private Object rrz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 844:
                try {
                    try {
                        this.UU.close();
                        this.bU.XKU(true);
                        return null;
                    } catch (IOException e) {
                        throw this.bU.lKU(e);
                    }
                } finally {
                }
            case 4252:
                return this.bU;
            case 4856:
                int iUU = qd.UU();
                short s = (short) ((iUU | (-22169)) & ((~iUU) | (~(-22169))));
                int[] iArr = new int["8irfVF^admvt)mlqyin0".length()];
                Xr xr = new Xr("8irfVF^admvt)mlqyin0");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s ^ s2;
                    while (iBj != 0) {
                        int i3 = i2 ^ iBj;
                        iBj = (i2 & iBj) << 1;
                        i2 = i3;
                    }
                    iArr[s2] = abstractC0283bUUU.kj(i2);
                    int i4 = 1;
                    while (i4 != 0) {
                        int i5 = s2 ^ i4;
                        i4 = (s2 & i4) << 1;
                        s2 = i5 == true ? 1 : 0;
                    }
                }
                StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s2)).append(this.UU);
                short sUU = (short) (Bf.UU() ^ (-16526));
                int iUU2 = Bf.UU();
                return sbAppend.append(C0290cX.uU("\u001d", sUU, (short) (((~(-9292)) & iUU2) | ((~iUU2) & (-9292))))).toString();
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                this.bU.mnz(169960, new Object[0]);
                try {
                    try {
                        long jWcU = this.UU.wcU(c0431tL, jLongValue);
                        this.bU.XKU(true);
                        return Long.valueOf(jWcU);
                    } catch (IOException e2) {
                        throw this.bU.lKU(e2);
                    }
                } finally {
                }
            default:
                return null;
        }
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        rrz(232594, new Object[0]);
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return rrz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) rrz(112402, new Object[0]);
    }

    public String toString() {
        return (String) rrz(432306, new Object[0]);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) rrz(133788, c0431tL, Long.valueOf(j))).longValue();
    }
}
