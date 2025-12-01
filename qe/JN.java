package qe;

import okhttp3.Protocol;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class JN {
    public final int UU;
    public final String bU;
    public final Protocol kU;

    public JN(Protocol protocol, int i, String str) {
        this.kU = protocol;
        this.UU = i;
        this.bU = str;
    }

    private Object sdz(int i, Object... objArr) {
        String str;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4856:
                StringBuilder sb = new StringBuilder();
                if (this.kU == Protocol.HTTP_1_0) {
                    short sUU = (short) (GZ.UU() ^ 11201);
                    int[] iArr = new int["\u001b&% }~z{".length()];
                    Xr xr = new Xr("\u001b&% }~z{");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i3 = (sUU & sUU) + (sUU | sUU);
                        int i4 = (i3 & sUU) + (i3 | sUU) + i2;
                        iArr[i2] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
                        int i5 = 1;
                        while (i5 != 0) {
                            int i6 = i2 ^ i5;
                            i5 = (i2 & i5) << 1;
                            i2 = i6;
                        }
                    }
                    str = new String(iArr, 0, i2);
                } else {
                    short sUU2 = (short) (C0478xe.UU() ^ (-9265));
                    int[] iArr2 = new int["B\u001fnDt4G\u0004".length()];
                    Xr xr2 = new Xr("B\u001fnDt4G\u0004");
                    short s = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s2 = C0495yd.UU[s % C0495yd.UU.length];
                        short s3 = sUU2;
                        int i7 = sUU2;
                        while (i7 != 0) {
                            int i8 = s3 ^ i7;
                            i7 = (s3 & i7) << 1;
                            s3 = i8 == true ? 1 : 0;
                        }
                        int i9 = (s3 & s) + (s3 | s);
                        int i10 = (s2 | i9) & ((~s2) | (~i9));
                        iArr2[s] = abstractC0283bUUU2.kj((i10 & iBj2) + (i10 | iBj2));
                        int i11 = 1;
                        while (i11 != 0) {
                            int i12 = s ^ i11;
                            i11 = (s & i11) << 1;
                            s = i12 == true ? 1 : 0;
                        }
                    }
                    str = new String(iArr2, 0, s);
                }
                sb.append(str);
                sb.append(' ').append(this.UU);
                if (this.bU != null) {
                    sb.append(' ').append(this.bU);
                }
                return sb.toString();
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return sdz(i, objArr);
    }

    public String toString() {
        return (String) sdz(468356, new Object[0]);
    }
}
