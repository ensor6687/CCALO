package qe;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.ByteString;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class KC {
    public int KU;
    public int PU;
    public final InterfaceC0353jw VU;
    public int kU;
    public final List<C0355kC> vU = new ArrayList();
    public C0355kC[] gU = new C0355kC[8];
    public int bU = 0;
    public int UU = 0;

    KC(int i, OV ov) {
        this.kU = r0.length - 1;
        this.KU = i;
        this.PU = i;
        this.VU = (InterfaceC0353jw) HV.Jdz(303856, ov);
    }

    private Object Rpz(int i, Object... objArr) throws IOException {
        int i2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return Integer.valueOf(this.PU);
            case 2:
                int iUU = UU();
                boolean z = (iUU & 128) == 128;
                int iHV = hV(iUU, 127);
                if (!z) {
                    return this.VU.zcU(iHV);
                }
                YC yc = (YC) YC.iGz(30905, new Object[0]);
                byte[] bArrDcU = this.VU.DcU(iHV);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C0484yC c0484yC = yc.UU;
                int i3 = 0;
                int i4 = 0;
                for (byte b : bArrDcU) {
                    int i5 = (b + 255) - (b | 255);
                    int i6 = i3 << 8;
                    i3 = (i6 + i5) - (i6 & i5);
                    i4 = (i4 & 8) + (i4 | 8);
                    while (i4 >= 8) {
                        int i7 = -8;
                        int i8 = i4;
                        while (i7 != 0) {
                            int i9 = i8 ^ i7;
                            i7 = (i8 & i7) << 1;
                            i8 = i9;
                        }
                        int i10 = i3 >>> i8;
                        c0484yC = c0484yC.kU[(i10 + 255) - (i10 | 255)];
                        if (c0484yC.kU == null) {
                            byteArrayOutputStream.write(c0484yC.UU);
                            i4 -= c0484yC.bU;
                            c0484yC = yc.UU;
                        } else {
                            i4 = (i4 & (-8)) + (i4 | (-8));
                        }
                    }
                }
                while (i4 > 0) {
                    int i11 = i3 << (8 - i4);
                    C0484yC c0484yC2 = c0484yC.kU[(i11 + 255) - (i11 | 255)];
                    if (c0484yC2.kU != null || c0484yC2.bU > i4) {
                        return ByteString.of(byteArrayOutputStream.toByteArray());
                    }
                    byteArrayOutputStream.write(c0484yC2.UU);
                    i4 -= c0484yC2.bU;
                    c0484yC = yc.UU;
                }
                return ByteString.of(byteArrayOutputStream.toByteArray());
            case 3:
                int iIntValue = ((Integer) objArr[0]).intValue();
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                int i12 = (iIntValue + iIntValue2) - (iIntValue | iIntValue2);
                if (i12 >= iIntValue2) {
                    int i13 = 0;
                    while (true) {
                        int iUU2 = UU();
                        if ((-1) - (((-1) - iUU2) | ((-1) - 128)) != 0) {
                            int i14 = ((-1) - (((-1) - iUU2) | ((-1) - 127))) << i13;
                            while (i14 != 0) {
                                int i15 = iIntValue2 ^ i14;
                                i14 = (iIntValue2 & i14) << 1;
                                iIntValue2 = i15;
                            }
                            i13 = (i13 & 7) + (i13 | 7);
                        } else {
                            int i16 = iUU2 << i13;
                            i12 = (iIntValue2 & i16) + (iIntValue2 | i16);
                        }
                    }
                }
                return Integer.valueOf(i12);
            case 4:
            case 5:
            case 6:
            case 8:
            default:
                return null;
            case 7:
                this.vU.clear();
                Arrays.fill(this.gU, (Object) null);
                int length = this.gU.length;
                int i17 = -1;
                while (i17 != 0) {
                    int i18 = length ^ i17;
                    i17 = (length & i17) << 1;
                    length = i18;
                }
                this.kU = length;
                this.bU = 0;
                this.UU = 0;
                return null;
            case 9:
                int iIntValue3 = ((Integer) objArr[0]).intValue();
                int i19 = 0;
                if (iIntValue3 > 0) {
                    int length2 = this.gU.length;
                    int i20 = -1;
                    while (i20 != 0) {
                        int i21 = length2 ^ i20;
                        i20 = (length2 & i20) << 1;
                        length2 = i21;
                    }
                    while (true) {
                        i2 = this.kU;
                        if (length2 >= i2 && iIntValue3 > 0) {
                            iIntValue3 -= this.gU[length2].UU;
                            this.UU -= this.gU[length2].UU;
                            this.bU--;
                            int i22 = 1;
                            while (i22 != 0) {
                                int i23 = i19 ^ i22;
                                i22 = (i19 & i22) << 1;
                                i19 = i23;
                            }
                            length2--;
                        }
                    }
                    C0355kC[] c0355kCArr = this.gU;
                    int i24 = i2 + 1;
                    int i25 = 1;
                    while (i25 != 0) {
                        int i26 = i2 ^ i25;
                        i25 = (i2 & i25) << 1;
                        i2 = i26;
                    }
                    int i27 = i19;
                    while (i27 != 0) {
                        int i28 = i2 ^ i27;
                        i27 = (i2 & i27) << 1;
                        i2 = i28;
                    }
                    System.arraycopy(c0355kCArr, i24, c0355kCArr, i2, this.bU);
                    int i29 = this.kU;
                    this.kU = (i29 & i19) + (i29 | i19);
                }
                return Integer.valueOf(i19);
            case 10:
                byte b2 = this.VU.readByte();
                return Integer.valueOf((b2 + 255) - (b2 | 255));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object Tpz(int r8, java.lang.Object... r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.KC.Tpz(int, java.lang.Object[]):java.lang.Object");
    }

    private int UU() throws IOException {
        return ((Integer) Rpz(118460, new Object[0])).intValue();
    }

    public ByteString QV() throws IOException {
        return (ByteString) Rpz(123602, new Object[0]);
    }

    public int hV(int i, int i2) throws IOException {
        return ((Integer) Rpz(288403, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return Rpz(i, objArr);
    }
}
