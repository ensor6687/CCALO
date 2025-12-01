package qe;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class TL extends AbstractC0340iw {
    public final /* synthetic */ C0282bN bU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TL(C0282bN c0282bN, OV ov) {
        super(ov);
        this.bU = c0282bN;
    }

    public static String JU(String str, short s, short s2) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj((((~s) & i) | ((~i) & s)) + iBj);
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
        }
        return new String(iArr, 0, s3);
    }

    private Object nmz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 5038:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                long j = -1;
                if (this.bU.UU != 0) {
                    long jWcU = super.wcU(c0431tL, Math.min(jLongValue, this.bU.UU));
                    if (jWcU != -1) {
                        this.bU.UU = (int) (r3.UU - jWcU);
                        j = jWcU;
                    }
                }
                return Long.valueOf(j);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0340iw, qe.OV
    public Object mnz(int i, Object... objArr) {
        return nmz(i, objArr);
    }

    @Override // qe.AbstractC0340iw, qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) nmz(499438, c0431tL, Long.valueOf(j))).longValue();
    }
}
