package qe;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: qe.cx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0293cx {
    public static final SecureRandom UU = new SecureRandom();

    private C0293cx() {
    }

    public static String VU(Collection<?> collection, String str) {
        return (String) vBz(298707, collection, str);
    }

    public static String gU(InputStream inputStream, String str) throws IOException {
        return (String) vBz(401711, inputStream, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v128, types: [int] */
    /* JADX WARN: Type inference failed for: r0v44, types: [int] */
    public static Object vBz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                URI uri = (URI) objArr[0];
                String host = uri.getHost();
                if (host != null) {
                    return host;
                }
                String str = (String) vBz(345054, uri.getRawAuthority());
                return str != null ? str : (String) vBz(66955, uri.toString());
            case 4:
                String str2 = (String) objArr[0];
                if (str2 == null) {
                    return null;
                }
                int iUU = ZK.UU();
                short s = (short) ((iUU | 12703) & ((~iUU) | (~12703)));
                int[] iArr = new int["\u0010Za^u_v`\u0015\u0019u\u001ahggz\u001e'nm\u0005j".length()];
                Xr xr = new Xr("\u0010Za^u_v`\u0015\u0019u\u001ahggz\u001e'nm\u0005j");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int i3 = s + s + s;
                    iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i3 & i2) + (i3 | i2)));
                    int i4 = 1;
                    while (i4 != 0) {
                        int i5 = i2 ^ i4;
                        i4 = (i2 & i4) << 1;
                        i2 = i5;
                    }
                }
                Matcher matcher = Pattern.compile(new String(iArr, 0, i2)).matcher(str2);
                if (matcher == null || !matcher.matches()) {
                    return null;
                }
                return matcher.group(2);
            case 5:
                String str3 = (String) objArr[0];
                if (str3 == null) {
                    return null;
                }
                int iUU2 = ZK.UU();
                Matcher matcher2 = Pattern.compile(C0388nq.GU("\u007f|\u0017IWKJBtvWEr>S;P8jlG;h520Abi/,A)/-(&;\u001f", (short) ((iUU2 | 3954) & ((~iUU2) | (~3954))), (short) (ZK.UU() ^ 17658))).matcher(str3);
                if (matcher2 == null || !matcher2.matches()) {
                    return null;
                }
                return matcher2.group(2);
            case 6:
                String str4 = (String) objArr[0];
                byte[] bytes = null;
                if (str4 == null) {
                    return null;
                }
                short sUU = (short) (KK.UU() ^ (-8621));
                int[] iArr2 = new int["@@3\u001b'".length()];
                Xr xr2 = new Xr("@@3\u001b'");
                short s2 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    short s3 = sUU;
                    int i6 = sUU;
                    while (i6 != 0) {
                        int i7 = s3 ^ i6;
                        i6 = (s3 & i6) << 1;
                        s3 = i7 == true ? 1 : 0;
                    }
                    iArr2[s2] = abstractC0283bUUU2.kj(iBj - ((s3 & s2) + (s3 | s2)));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                try {
                    bytes = str4.getBytes(new String(iArr2, 0, s2));
                    return bytes;
                } catch (UnsupportedEncodingException unused) {
                    return bytes;
                }
            case 7:
                Collection collection = (Collection) objArr[0];
                String str5 = (String) objArr[1];
                StringBuilder sb = new StringBuilder();
                boolean z = true;
                for (Object obj : collection) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(str5);
                    }
                    sb.append(obj.toString());
                }
                return sb.toString();
            case 8:
                int i8 = Integer.MAX_VALUE;
                for (int i9 : (int[]) objArr[0]) {
                    if (i9 < i8) {
                        i8 = i9;
                    }
                }
                return Integer.valueOf(i8);
            case 9:
                byte[] bArr = new byte[((Integer) objArr[0]).intValue()];
                UU.nextBytes(bArr);
                return bArr;
            case 10:
                byte[] bArr2 = (byte[]) objArr[0];
                UU.nextBytes(bArr2);
                return bArr2;
            case 11:
                InputStream inputStream = (InputStream) objArr[0];
                String str6 = (String) objArr[1];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i10 = inputStream.read();
                    if (i10 == -1) {
                        if (byteArrayOutputStream.size() == 0) {
                            return null;
                        }
                    } else if (i10 != 10) {
                        if (i10 != 13) {
                            byteArrayOutputStream.write(i10);
                        } else {
                            int i11 = inputStream.read();
                            if (i11 == -1) {
                                byteArrayOutputStream.write(i10);
                            } else if (i11 != 10) {
                                byteArrayOutputStream.write(i10);
                                byteArrayOutputStream.write(i11);
                            }
                        }
                    }
                }
                return byteArrayOutputStream.toString(str6);
            case 12:
                int iIntValue = ((Integer) objArr[0]).intValue();
                if (iIntValue == 0) {
                    int iUU3 = qd.UU();
                    short s4 = (short) ((iUU3 | (-22602)) & ((~iUU3) | (~(-22602))));
                    int iUU4 = qd.UU();
                    return ServiceConnectionC0361kT.XU("x\u0006\u0006\r\u0003\t\u0011}\u0012\b\u000f\u000f", s4, (short) ((iUU4 | (-26364)) & ((~iUU4) | (~(-26364)))));
                }
                if (iIntValue == 1) {
                    int iUU5 = GZ.UU();
                    return C0470xS.UU("\u0010\u0002\u0016\u0013", (short) ((iUU5 | 21185) & ((~iUU5) | (~21185))));
                }
                if (iIntValue == 2) {
                    int iUU6 = ZK.UU();
                    short s5 = (short) (((~28700) & iUU6) | ((~iUU6) & 28700));
                    int iUU7 = ZK.UU();
                    return LX.pU("'\u0011z`i=", s5, (short) (((~29681) & iUU7) | ((~iUU7) & 29681)));
                }
                switch (iIntValue) {
                    case 8:
                        int iUU8 = C0478xe.UU();
                        short s6 = (short) ((iUU8 | (-17757)) & ((~iUU8) | (~(-17757))));
                        int[] iArr3 = new int["\u00078)\u0012;".length()];
                        Xr xr3 = new Xr("\u00078)\u0012;");
                        int i12 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            short s7 = C0495yd.UU[i12 % C0495yd.UU.length];
                            short s8 = s6;
                            int i13 = s6;
                            while (i13 != 0) {
                                int i14 = s8 ^ i13;
                                i13 = (s8 & i13) << 1;
                                s8 = i14 == true ? 1 : 0;
                            }
                            int i15 = (s8 & i12) + (s8 | i12);
                            iArr3[i12] = abstractC0283bUUU3.kj((((~i15) & s7) | ((~s7) & i15)) + iBj2);
                            i12++;
                        }
                        return new String(iArr3, 0, i12);
                    case 9:
                        int iUU9 = Bf.UU();
                        return QS.PU("\u0013\u000b\u000f\u0007", (short) ((iUU9 | (-4529)) & ((~iUU9) | (~(-4529)))));
                    case 10:
                        int iUU10 = C0478xe.UU();
                        short s9 = (short) ((iUU10 | (-5167)) & ((~iUU10) | (~(-5167))));
                        int iUU11 = C0478xe.UU();
                        short s10 = (short) ((iUU11 | (-30598)) & ((~iUU11) | (~(-30598))));
                        int[] iArr4 = new int["\u001d\u001d\u001d\u0017".length()];
                        Xr xr4 = new Xr("\u001d\u001d\u001d\u0017");
                        int i16 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            iArr4[i16] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - ((s9 & i16) + (s9 | i16))) - s10);
                            i16++;
                        }
                        return new String(iArr4, 0, i16);
                    default:
                        if (1 <= iIntValue && iIntValue <= 7) {
                            Object[] objArr2 = {Integer.valueOf(iIntValue)};
                            int iUU12 = GZ.UU();
                            short s11 = (short) (((~7100) & iUU12) | ((~iUU12) & 7100));
                            int iUU13 = GZ.UU();
                            short s12 = (short) ((iUU13 | 15916) & ((~iUU13) | (~15916)));
                            int[] iArr5 = new int["\rTXSV%\u0014t\u0006s".length()];
                            Xr xr5 = new Xr("\rTXSV%\u0014t\u0006s");
                            int i17 = 0;
                            while (xr5.zm()) {
                                int iHm5 = xr5.hm();
                                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                int iBj3 = abstractC0283bUUU5.bj(iHm5);
                                short s13 = C0495yd.UU[i17 % C0495yd.UU.length];
                                int i18 = s11 + s11;
                                int i19 = i17 * s12;
                                while (i19 != 0) {
                                    int i20 = i18 ^ i19;
                                    i19 = (i18 & i19) << 1;
                                    i18 = i20;
                                }
                                iArr5[i17] = abstractC0283bUUU5.kj((s13 ^ i18) + iBj3);
                                i17++;
                            }
                            return String.format(new String(iArr5, 0, i17), objArr2);
                        }
                        if (8 <= iIntValue && iIntValue <= 15) {
                            Object[] objArr3 = {Integer.valueOf(iIntValue)};
                            int iUU14 = ZK.UU();
                            short s14 = (short) (((~17716) & iUU14) | ((~iUU14) & 17716));
                            int[] iArr6 = new int["9DFKLHH#\u001ee\u0015G\u001b".length()];
                            Xr xr6 = new Xr("9DFKLHH#\u001ee\u0015G\u001b");
                            int i21 = 0;
                            while (xr6.zm()) {
                                int iHm6 = xr6.hm();
                                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                iArr6[i21] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - (((~i21) & s14) | ((~s14) & i21)));
                                i21++;
                            }
                            return String.format(new String(iArr6, 0, i21), objArr3);
                        }
                        Object[] objArr4 = {Integer.valueOf(iIntValue)};
                        short sUU2 = (short) (qd.UU() ^ (-1923));
                        int iUU15 = qd.UU();
                        short s15 = (short) ((iUU15 | (-12935)) & ((~iUU15) | (~(-12935))));
                        int[] iArr7 = new int["\u007fg2\u0005".length()];
                        Xr xr7 = new Xr("\u007fg2\u0005");
                        short s16 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            int iBj4 = abstractC0283bUUU7.bj(iHm7);
                            int i22 = s16 * s15;
                            iArr7[s16] = abstractC0283bUUU7.kj(iBj4 - ((i22 | sUU2) & ((~i22) | (~sUU2))));
                            s16 = (s16 & 1) + (s16 | 1);
                        }
                        return String.format(new String(iArr7, 0, s16), objArr4);
                }
            case 13:
                byte[] bArr3 = (byte[]) objArr[0];
                if (bArr3 == null) {
                    return null;
                }
                return (String) vBz(257514, bArr3, 0, Integer.valueOf(bArr3.length));
            case 14:
                byte[] bArr4 = (byte[]) objArr[0];
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                int iIntValue3 = ((Integer) objArr[2]).intValue();
                String str7 = null;
                if (bArr4 == null) {
                    return null;
                }
                try {
                    int iUU16 = Xe.UU();
                    short s17 = (short) (((~(-5471)) & iUU16) | ((~iUU16) & (-5471)));
                    short sUU3 = (short) (Xe.UU() ^ (-5441));
                    int[] iArr8 = new int["\u00146GNx".length()];
                    Xr xr8 = new Xr("\u00146GNx");
                    int i23 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        int iBj5 = abstractC0283bUUU8.bj(iHm8);
                        int i24 = i23 * sUU3;
                        int i25 = (i24 | s17) & ((~i24) | (~s17));
                        iArr8[i23] = abstractC0283bUUU8.kj((i25 & iBj5) + (i25 | iBj5));
                        i23++;
                    }
                    str7 = new String(bArr4, iIntValue2, iIntValue3, new String(iArr8, 0, i23));
                    return str7;
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused2) {
                    return str7;
                }
            default:
                return null;
        }
    }
}
