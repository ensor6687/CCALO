package qe;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: qe.ow, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0395ow extends C0472xV {
    public C0472xV KU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    public C0395ow(C0472xV c0472xV) {
        if (c0472xV != null) {
            this.KU = c0472xV;
            return;
        }
        int iUU = ZK.UU();
        short s = (short) ((iUU | 8037) & ((~iUU) | (~8037)));
        int iUU2 = ZK.UU();
        short s2 = (short) ((iUU2 | 17305) & ((~iUU2) | (~17305)));
        int[] iArr = new int["-.\b\"\u00162\u0017*V5gJ*s\u001c\u001e".length()];
        Xr xr = new Xr("-.\b\"\u00162\u0017*V5gJ*s\u001c\u001e");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s3 * s2;
            int i2 = ((~s) & i) | ((~i) & s);
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[s3] = abstractC0283bUUU.kj(i2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        throw new IllegalArgumentException(new String(iArr, 0, s3));
    }

    private Object PVz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                return (C0472xV) this.KU.mnz(231751, new Object[0]);
            case 2:
                return (C0472xV) this.KU.mnz(200852, new Object[0]);
            case 3:
            default:
                return super.mnz(iUU, objArr);
            case 4:
                return Long.valueOf(((Long) this.KU.mnz(149354, new Object[0])).longValue());
            case 5:
                return (C0472xV) this.KU.mnz(386255, Long.valueOf(((Long) objArr[0]).longValue()));
            case 6:
                return Boolean.valueOf(((Boolean) this.KU.mnz(484106, new Object[0])).booleanValue());
            case 7:
                this.KU.LKU();
                return null;
            case 8:
                long jLongValue = ((Long) objArr[0]).longValue();
                return (C0472xV) this.KU.mnz(463508, Long.valueOf(jLongValue), (TimeUnit) objArr[1]);
            case 9:
                return Long.valueOf(((Long) this.KU.mnz(458359, new Object[0])).longValue());
            case 10:
                return this.KU;
        }
    }

    @Override // qe.C0472xV
    public void LKU() throws IOException {
        PVz(365657, new Object[0]);
    }

    @Override // qe.C0472xV
    public Object mnz(int i, Object... objArr) {
        return PVz(i, objArr);
    }
}
