package qe;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetAddress;
import java.util.Set;

/* renamed from: qe.fN, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0305fN {
    public int UU;
    public int bU;
    public final int[] gU = new int[10];
    public int kU;

    public static void gU(Set set, String str, int i) throws Throwable {
        int i2;
        int i3 = ((~975185546) & 477933108) | ((~477933108) & 975185546);
        short sUU = (short) (C0478xe.UU() ^ (((~(-643598825)) & i3) | ((~i3) & (-643598825))));
        int[] iArr = new int["{".length()];
        Xr xr = new Xr("{");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i4 % C0495yd.UU.length];
            int i5 = (sUU & sUU) + (sUU | sUU);
            int i6 = i4;
            while (i6 != 0) {
                int i7 = i5 ^ i6;
                i6 = (i5 & i6) << 1;
                i5 = i7;
            }
            int i8 = ((~i5) & s) | ((~s) & i5);
            iArr[i4] = abstractC0283bUUU.kj((i8 & iBj) + (i8 | iBj));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = i4 ^ i9;
                i9 = (i4 & i9) << 1;
                i4 = i10;
            }
        }
        String str2 = new String(iArr, 0, i4);
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            return;
                        }
                        String strTrim = line.trim();
                        int i11 = 769649174 ^ 1180776387;
                        int i12 = (i11 | (-1807654444)) & ((~i11) | (~(-1807654444)));
                        int i13 = (1394367295 | 1001438884) & ((~1394367295) | (~1001438884));
                        int i14 = (i13 | (-1756154960)) & ((~i13) | (~(-1756154960)));
                        int iUU = C0478xe.UU();
                        if (!strTrim.startsWith(LX.pU("pi", (short) (((~i12) & iUU) | ((~iUU) & i12)), (short) (C0478xe.UU() ^ i14))) && line.trim().length() != 0) {
                            String strTrim2 = line.trim();
                            int i15 = ((~(-730973154)) & 730987959) | ((~730987959) & (-730973154));
                            int iUU2 = qd.UU();
                            short s2 = (short) ((iUU2 | i15) & ((~iUU2) | (~i15)));
                            int[] iArr2 = new int["m\u0006>".length()];
                            Xr xr2 = new Xr("m\u0006>");
                            short s3 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                iArr2[s3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s2 + s3));
                                int i16 = 1;
                                while (i16 != 0) {
                                    int i17 = s3 ^ i16;
                                    i16 = (s3 & i16) << 1;
                                    s3 = i17 == true ? 1 : 0;
                                }
                            }
                            String[] strArrSplit = strTrim2.split(new String(iArr2, 0, s3));
                            if (strArrSplit.length > 1) {
                                String[] strArrSplit2 = strArrSplit[1].split(str2);
                                int length = strArrSplit2.length;
                                int i18 = ((~1776229505) & 1776229507) | ((~1776229507) & 1776229505);
                                if (length == i18) {
                                    String[] strArrSplit3 = strArrSplit[i18].split(str2);
                                    try {
                                        int i19 = 1663737923 ^ 1663737939;
                                        if (Integer.parseInt(strArrSplit3[0], i19) == 0 && Integer.parseInt(strArrSplit3[1], i19) == 0) {
                                            String str3 = strArrSplit2[0];
                                            byte[] bArr = new byte[str3.length() / i18];
                                            int i20 = 0;
                                            while (true) {
                                                int length2 = str3.length();
                                                int i21 = (959306517 | 164234758) & ((~959306517) | (~164234758));
                                                i2 = ((~820501783) & i21) | ((~i21) & 820501783);
                                                if (i20 >= length2) {
                                                    break;
                                                }
                                                int iDigit = Character.digit(str3.charAt(i20), i19) << i2;
                                                int iDigit2 = Character.digit(str3.charAt(1 + i20), i19);
                                                bArr[i20 / 2] = (byte) ((iDigit & iDigit2) + (iDigit | iDigit2));
                                                int i22 = 2;
                                                while (i22 != 0) {
                                                    int i23 = i20 ^ i22;
                                                    i22 = (i20 & i22) << 1;
                                                    i20 = i23;
                                                }
                                            }
                                            if (bArr.length == i2) {
                                                for (int i24 = 0; i24 < bArr.length / i18; i24++) {
                                                    byte b = bArr[i24];
                                                    bArr[i24] = bArr[(bArr.length - i24) - 1];
                                                    bArr[(bArr.length - i24) - 1] = b;
                                                }
                                            }
                                            if (InetAddress.getByAddress(bArr).isAnyLocalAddress()) {
                                                int i25 = Integer.parseInt(strArrSplit2[1], i19);
                                                try {
                                                    set.add(Integer.valueOf(((~i) & i25) | ((~i25) & i)));
                                                } catch (NumberFormatException e) {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                    } catch (NumberFormatException e2) {
                                    }
                                }
                            }
                        }
                    } catch (IOException e3) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (IOException e4) {
        }
    }

    private Object xRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                int iIntValue = ((Integer) objArr[0]).intValue();
                int i2 = ((1 << iIntValue) & this.bU) != 0 ? 2 : 0;
                if ((-1) - (((-1) - (1 << iIntValue)) | ((-1) - this.UU)) != 0) {
                    i2 = (-1) - (((-1) - i2) & ((-1) - 1));
                }
                return Integer.valueOf(i2);
            case 2:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                if ((-1) - (((-1) - this.kU) | ((-1) - 256)) != 0) {
                    iIntValue2 = this.gU[8];
                }
                return Integer.valueOf(iIntValue2);
            case 3:
                int iIntValue3 = ((Integer) objArr[0]).intValue();
                if ((this.kU & 32) != 0) {
                    iIntValue3 = this.gU[5];
                }
                return Integer.valueOf(iIntValue3);
            case 4:
                int iIntValue4 = ((Integer) objArr[0]).intValue();
                int i3 = this.kU;
                if ((i3 + 4) - (i3 | 4) != 0) {
                    iIntValue4 = this.gU[2];
                }
                return Integer.valueOf(iIntValue4);
            case 5:
                int iIntValue5 = ((Integer) objArr[0]).intValue();
                int i4 = this.kU;
                if ((i4 + 64) - (i4 | 64) != 0) {
                    iIntValue5 = this.gU[6];
                }
                return Integer.valueOf(iIntValue5);
            case 6:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                int i5 = this.kU;
                return Boolean.valueOf(((i5 + 4) - (i5 | 4) != 0 ? this.gU[2] : zBooleanValue ? 1 : 0) == 1);
            case 7:
                return Integer.valueOf((this.kU & 2) != 0 ? this.gU[1] : -1);
            case 8:
                int iIntValue6 = ((Integer) objArr[0]).intValue();
                if ((-1) - (((-1) - this.kU) | ((-1) - 128)) != 0) {
                    iIntValue6 = this.gU[7];
                }
                return Integer.valueOf(iIntValue6);
            case 9:
                int iIntValue7 = ((Integer) objArr[0]).intValue();
                if ((-1) - (((-1) - this.kU) | ((-1) - 64)) != 0) {
                    iIntValue7 = this.gU[6];
                }
                return Integer.valueOf(iIntValue7);
            case 10:
                int iIntValue8 = ((Integer) objArr[0]).intValue();
                int i6 = this.kU;
                if ((i6 + 8) - (i6 | 8) != 0) {
                    iIntValue8 = this.gU[3];
                }
                return Integer.valueOf(iIntValue8);
            case 11:
                int iIntValue9 = ((Integer) objArr[0]).intValue();
                if ((-1) - (((-1) - this.kU) | ((-1) - 2)) != 0) {
                    iIntValue9 = this.gU[1];
                }
                return Integer.valueOf(iIntValue9);
            case 12:
                int i7 = (-1) - (((-1) - this.kU) | ((-1) - 1024)) != 0 ? this.gU[10] : 0;
                return Boolean.valueOf((i7 + 1) - (i7 | 1) != 0);
            case 13:
                return Boolean.valueOf((-1) - (((-1) - (1 << ((Integer) objArr[0]).intValue())) | ((-1) - this.kU)) != 0);
            case 14:
                C0305fN c0305fN = (C0305fN) objArr[0];
                for (int i8 = 0; i8 < 10; i8++) {
                    if (((Boolean) c0305fN.mnz(329613, Integer.valueOf(i8))).booleanValue()) {
                    }
                }
                return null;
            case 15:
                int iIntValue10 = ((Integer) objArr[0]).intValue();
                int iIntValue11 = ((Integer) objArr[1]).intValue();
                int iIntValue12 = ((Integer) objArr[2]).intValue();
                int[] iArr = this.gU;
                if (iIntValue10 >= iArr.length) {
                    return this;
                }
                int i9 = 1 << iIntValue10;
                this.kU = (-1) - (((-1) - this.kU) & ((-1) - i9));
                if ((1 & iIntValue11) != 0) {
                    this.UU = (-1) - (((-1) - this.UU) & ((-1) - i9));
                } else {
                    this.UU &= ~i9;
                }
                if ((-1) - (((-1) - iIntValue11) | ((-1) - 2)) != 0) {
                    this.bU |= i9;
                } else {
                    this.bU = (-1) - (((-1) - this.bU) | ((-1) - (~i9)));
                }
                iArr[iIntValue10] = iIntValue12;
                return this;
            case 16:
                return Integer.valueOf(Integer.bitCount(this.kU));
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return xRz(i, objArr);
    }
}
