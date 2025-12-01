package qe;

import java.util.concurrent.TimeUnit;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class ZW {
    public boolean KU;
    public boolean PU;
    public boolean gU;
    public boolean vU;
    public int UU = -1;
    public int bU = -1;
    public int kU = -1;

    private Object JBz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return new C0295dW(this, null);
            case 2:
                int iIntValue = ((Integer) objArr[0]).intValue();
                TimeUnit timeUnit = (TimeUnit) objArr[1];
                if (iIntValue >= 0) {
                    long seconds = timeUnit.toSeconds(iIntValue);
                    this.UU = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                    return this;
                }
                int iUU = ZK.UU();
                short s = (short) ((iUU | 13264) & ((~iUU) | (~13264)));
                int iUU2 = ZK.UU();
                short s2 = (short) ((iUU2 | 4311) & ((~iUU2) | (~4311)));
                int[] iArr = new int["NAW\u001fDAz\u0016x\b\u0011u".length()];
                Xr xr = new Xr("NAW\u001fDAz\u0016x\b\u0011u");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = s;
                    int i3 = i2;
                    while (i3 != 0) {
                        int i4 = s3 ^ i3;
                        i3 = (s3 & i3) << 1;
                        s3 = i4 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(s3 + iBj + s2);
                    i2 = (i2 & 1) + (i2 | 1);
                }
                throw new IllegalArgumentException(new String(iArr, 0, i2) + iIntValue);
            case 3:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                TimeUnit timeUnit2 = (TimeUnit) objArr[1];
                if (iIntValue2 < 0) {
                    int iUU3 = C0333iU.UU();
                    throw new IllegalArgumentException(C0470xS.bU("ROU.[O^T\r*\u000f +\u0012", (short) ((iUU3 | 5376) & ((~iUU3) | (~5376)))) + iIntValue2);
                }
                long seconds2 = timeUnit2.toSeconds(iIntValue2);
                this.kU = seconds2 > 2147483647L ? Integer.MAX_VALUE : (int) seconds2;
                return this;
            case 4:
                this.KU = true;
                return this;
            case 5:
                this.PU = true;
                return this;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return JBz(i, objArr);
    }
}
