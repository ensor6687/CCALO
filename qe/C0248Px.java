package qe;

import com.ws.WebSocketClient.FormatException;

/* renamed from: qe.Px, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0248Px {
    public final int UU;
    public final int bU;
    public final int[] gU;
    public final int[] kU;

    public C0248Px(int[] iArr) {
        this.bU = Math.max(((Integer) C0293cx.vBz(298708, iArr)).intValue(), 1);
        int i = Integer.MIN_VALUE;
        for (int i2 = 0; i2 < iArr.length; i2 = (i2 & 1) + (i2 | 1)) {
            int i3 = iArr[i2];
            if (i < i3) {
                i = i3;
            }
        }
        this.UU = i;
        int[] iArrBU = C0406qK.bU(iArr, i);
        Object[] objArr = new Object[2];
        int i4 = (i & 1) + (i | 1);
        int[] iArrUU = C0406qK.UU(i4, -1);
        iArrBU[0] = 0;
        int[] iArr2 = new int[i4];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iArrBU.length; i7 = (i7 & 1) + (i7 | 1)) {
            int i8 = -1;
            int i9 = i7;
            while (i8 != 0) {
                int i10 = i9 ^ i8;
                i8 = (i9 & i8) << 1;
                i9 = i10;
            }
            int i11 = iArrBU[i9];
            while (i11 != 0) {
                int i12 = i6 ^ i11;
                i11 = (i6 & i11) << 1;
                i6 = i12;
            }
            i6 <<= 1;
            iArr2[i7] = i6;
            int i13 = iArrBU[i7];
            i5 = ((i13 & i6) + (i13 | i6)) - 1;
            iArrUU[i7] = i5;
        }
        objArr[0] = iArr2;
        objArr[1] = Integer.valueOf(i5);
        this.kU = iArrUU;
        int[] iArr3 = (int[]) objArr[0];
        int iIntValue = ((Integer) objArr[1]).intValue();
        int i14 = 1;
        while (i14 != 0) {
            int i15 = iIntValue ^ i14;
            i14 = (iIntValue & i14) << 1;
            iIntValue = i15;
        }
        int[] iArr4 = new int[iIntValue];
        for (int i16 = 0; i16 < iArr.length; i16++) {
            int i17 = iArr[i16];
            if (i17 != 0) {
                int i18 = iArr3[i17];
                int i19 = 1;
                int i20 = i18;
                while (i19 != 0) {
                    int i21 = i20 ^ i19;
                    i19 = (i20 & i19) << 1;
                    i20 = i21;
                }
                iArr3[i17] = i20;
                iArr4[i18] = i16;
            }
        }
        this.gU = iArr4;
    }

    private Object kwz(int i, Object... objArr) throws FormatException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                YT yt = (YT) objArr[0];
                int[] iArr = (int[]) objArr[1];
                for (int i2 = this.bU; i2 <= this.UU; i2 = (i2 & 1) + (i2 | 1)) {
                    int i3 = this.kU[i2];
                    if (i3 >= 0) {
                        int i4 = iArr[0];
                        int i5 = 1;
                        int i6 = i2 - 1;
                        int i7 = 0;
                        while (i6 >= 0) {
                            if (((Boolean) yt.mnz(298702, Integer.valueOf((i4 & i6) + (i4 | i6)))).booleanValue()) {
                                i7 += i5;
                            }
                            int i8 = -1;
                            while (i8 != 0) {
                                int i9 = i6 ^ i8;
                                i8 = (i6 & i8) << 1;
                                i6 = i9;
                            }
                            i5 *= 2;
                        }
                        if (i3 >= i7) {
                            int i10 = this.gU[i7];
                            int i11 = iArr[0];
                            iArr[0] = (i11 & i2) + (i11 | i2);
                            return Integer.valueOf(i10);
                        }
                    }
                }
                Object[] objArr2 = {getClass().getSimpleName(), Integer.valueOf(iArr[0])};
                int iUU = qd.UU();
                short s = (short) (((~(-25170)) & iUU) | ((~iUU) & (-25170)));
                short sUU = (short) (qd.UU() ^ (-3165));
                int[] iArr2 = new int[":\u0003P9z\u001c:<v9D88q2DnB51j,2<f/3((:`fc\"ci".length()];
                Xr xr = new Xr(":\u0003P9z\u001c:<v9D88q2DnB51j,2<f/3((:`fc\"ci");
                int i12 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i13 = s + i12;
                    iArr2[i12] = abstractC0283bUUU.kj(((i13 & iBj) + (i13 | iBj)) - sUU);
                    i12++;
                }
                throw new FormatException(String.format(new String(iArr2, 0, i12), objArr2));
            default:
                return null;
        }
    }

    public int jl(YT yt, int[] iArr) throws FormatException {
        return ((Integer) kwz(72101, yt, iArr)).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return kwz(i, objArr);
    }
}
