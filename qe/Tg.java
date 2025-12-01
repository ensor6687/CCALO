package qe;

import java.lang.reflect.Field;
import okhttp3.Protocol;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Tg implements InterfaceC0296dZ {
    private String UU;

    public static JN bU(C0222Hv c0222Hv) {
        return new JN((Protocol) c0222Hv.mnz(252364, new Object[0]), ((Integer) c0222Hv.mnz(82405, new Object[0])).intValue(), (String) c0222Hv.mnz(128760, new Object[0]));
    }

    public static byte[] gU(String str) {
        int i;
        char cCharAt;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt((-1) + length)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            int i2 = -1;
            while (i2 != 0) {
                int i3 = length ^ i2;
                i2 = (length & i2) << 1;
                length = i3;
            }
        }
        int i4 = (int) ((length * 6) / 8);
        byte[] bArr = new byte[i4];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                i = cCharAt2 - 'A';
            } else if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                i = (cCharAt2 & 65465) + (cCharAt2 | 65465);
            } else if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i = (cCharAt2 & 4) + (cCharAt2 | 4);
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else if (cCharAt2 == '/' || cCharAt2 == '_') {
                i = 63;
            } else {
                if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                    return null;
                }
            }
            int i9 = i6 << 6;
            byte b = (byte) i;
            i6 = (i9 + b) - (i9 & b);
            i5 = (i5 & 1) + (i5 | 1);
            if (i5 % 4 == 0) {
                int i10 = 1;
                int i11 = i7;
                while (i10 != 0) {
                    int i12 = i11 ^ i10;
                    i10 = (i11 & i10) << 1;
                    i11 = i12;
                }
                bArr[i7] = (byte) (i6 >> 16);
                int i13 = i7 + 2;
                bArr[i11] = (byte) (i6 >> 8);
                int i14 = 3;
                while (i14 != 0) {
                    int i15 = i7 ^ i14;
                    i14 = (i7 & i14) << 1;
                    i7 = i15;
                }
                bArr[i13] = (byte) i6;
            }
        }
        int i16 = i5 % 4;
        if (i16 == 1) {
            return null;
        }
        if (i16 == 2) {
            bArr[i7] = (byte) ((i6 << 12) >> 16);
            i7++;
        } else if (i16 == 3) {
            int i17 = i6 << 6;
            int i18 = (i7 & 1) + (1 | i7);
            bArr[i7] = (byte) (i17 >> 16);
            i7 = (i7 & 2) + (i7 | 2);
            bArr[i18] = (byte) (i17 >> 8);
        }
        if (i7 == i4) {
            return bArr;
        }
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, 0, bArr2, 0, i7);
        return bArr2;
    }

    public static void vU(byte[] bArr, byte[] bArr2, String str) {
        byte[] bArrQU = C0467xH.QU(C0467xH.UU(str));
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            byte b2 = bArrQU[i % 4];
            bArr[i] = (byte) (((~b2) & b) | ((~b) & b2));
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            byte b3 = bArr2[i2];
            byte b4 = bArrQU[i2 % 4];
            bArr2[i2] = (byte) (((~b4) & b3) | ((~b3) & b4));
        }
    }

    public void Zx(String str) {
        int iUU = Xe.UU();
        int i = ((~(-565404626)) & 940910574) | ((~940910574) & (-565404626));
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int i3 = (863807509 ^ 1092507802) ^ 1919079566;
        int iUU2 = GZ.UU();
        short s = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
        int iUU3 = GZ.UU();
        String strPU = LX.pU("S[Bx.", s, (short) ((iUU3 | i3) & ((~iUU3) | (~i3))));
        int iUU4 = GZ.UU();
        int i4 = 1157483334 ^ (-1765456157);
        int i5 = ((~i4) & iUU4) | ((~iUU4) & i4);
        int iUU5 = Xe.UU();
        String strUU = C0470xS.UU("\u0001\u0002", (short) (((~i5) & iUU5) | ((~iUU5) & i5)));
        try {
            Class<?> cls = Class.forName(strPU);
            Field field = 0 != 0 ? cls.getField(strUU) : cls.getDeclaredField(strUU);
            field.setAccessible(true);
            field.set(this, str);
        } catch (Throwable th) {
        }
    }
}
