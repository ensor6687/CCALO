package okhttp3.internal.framed;

import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LX;
import qe.Lq;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class ErrorCode {
    public static final /* synthetic */ ErrorCode[] $VALUES;
    public static final ErrorCode CANCEL;
    public static final ErrorCode COMPRESSION_ERROR;
    public static final ErrorCode CONNECT_ERROR;
    public static final ErrorCode ENHANCE_YOUR_CALM;
    public static final ErrorCode FLOW_CONTROL_ERROR;
    public static final ErrorCode FRAME_TOO_LARGE;
    public static final ErrorCode HTTP_1_1_REQUIRED;
    public static final ErrorCode INADEQUATE_SECURITY;
    public static final ErrorCode INTERNAL_ERROR;
    public static final ErrorCode INVALID_CREDENTIALS;
    public static final ErrorCode INVALID_STREAM;
    public static final ErrorCode NO_ERROR;
    public static final ErrorCode PROTOCOL_ERROR;
    public static final ErrorCode REFUSED_STREAM;
    public static final ErrorCode STREAM_ALREADY_CLOSED;
    public static final ErrorCode STREAM_CLOSED;
    public static final ErrorCode STREAM_IN_USE;
    public static final ErrorCode UNSUPPORTED_VERSION;
    public final int httpCode;
    public final int spdyGoAwayCode;
    public final int spdyRstCode;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v140, types: [int] */
    /* JADX WARN: Type inference failed for: r1v64, types: [int] */
    static {
        short sUU = (short) (Xe.UU() ^ (-3558));
        int[] iArr = new int["\"$5\u001c\"#!%".length()];
        Xr xr = new Xr("\"$5\u001c\"#!%");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = ((~i) & sUU) | ((~sUU) & i);
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[i] = abstractC0283bUUU.kj(i2);
            i = (i & 1) + (i | 1);
        }
        ErrorCode errorCode = new ErrorCode(new String(iArr, 0, i), 0, 0, -1, 0);
        NO_ERROR = errorCode;
        short sUU2 = (short) (ZK.UU() ^ 6379);
        int iUU = ZK.UU();
        ErrorCode errorCode2 = new ErrorCode(C0290cX.uU("OPLPJ=HDV;GFBD", sUU2, (short) ((iUU | 17510) & ((~iUU) | (~17510)))), 1, 1, 1, 1);
        PROTOCOL_ERROR = errorCode2;
        ErrorCode errorCode3 = new ErrorCode(C0470xS.kU(">DM9EC?[PRQEBO", (short) (Xe.UU() ^ (-24828))), 2, 1, 2, -1);
        INVALID_STREAM = errorCode3;
        int iUU2 = qd.UU();
        short s = (short) (((~(-18100)) & iUU2) | ((~iUU2) & (-18100)));
        int iUU3 = qd.UU();
        short s2 = (short) (((~(-7376)) & iUU3) | ((~iUU3) & (-7376)));
        int[] iArr2 = new int["\u000e\u0006\n\u000b\u0005\u0004\u0002\u0004\u0005tr\r\u0003p||qvt".length()];
        Xr xr2 = new Xr("\u000e\u0006\n\u000b\u0005\u0004\u0002\u0004\u0005tr\r\u0003p||qvt");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s3 = s;
            int i5 = i4;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
            int i7 = s3 + iBj2;
            iArr2[i4] = abstractC0283bUUU2.kj((i7 & s2) + (i7 | s2));
            i4++;
        }
        ErrorCode errorCode4 = new ErrorCode(new String(iArr2, 0, i4), 3, 1, 4, -1);
        UNSUPPORTED_VERSION = errorCode4;
        short sUU3 = (short) (C0478xe.UU() ^ (-20776));
        int[] iArr3 = new int["465)&3F17I@?2".length()];
        Xr xr3 = new Xr("465)&3F17I@?2");
        int i8 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i8] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU3 + sUU3) + i8));
            i8 = (i8 & 1) + (i8 | 1);
        }
        ErrorCode errorCode5 = new ErrorCode(new String(iArr3, 0, i8), 4, 1, 8, -1);
        STREAM_IN_USE = errorCode5;
        ErrorCode errorCode6 = new ErrorCode(XW.jU("cGu\u0012lf;(6\u0017\u001e=/z3\u0013>olw\u0003", (short) (C0478xe.UU() ^ (-1030)), (short) (C0478xe.UU() ^ (-25856))), 5, 1, 9, -1);
        STREAM_ALREADY_CLOSED = errorCode6;
        int iUU4 = Bf.UU();
        short s4 = (short) ((iUU4 | (-9492)) & ((~iUU4) | (~(-9492))));
        int[] iArr4 = new int["lpueytfp\u000bo{z~\u0001".length()];
        Xr xr4 = new Xr("lpueytfp\u000bo{z~\u0001");
        short s5 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s5] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s4 | s5) & ((~s4) | (~s5))));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s5 ^ i9;
                i9 = (s5 & i9) << 1;
                s5 = i10 == true ? 1 : 0;
            }
        }
        ErrorCode errorCode7 = new ErrorCode(new String(iArr4, 0, s5), 6, 2, 6, 2);
        INTERNAL_ERROR = errorCode7;
        int iUU5 = KK.UU();
        short s6 = (short) ((iUU5 | (-3483)) & ((~iUU5) | (~(-3483))));
        short sUU4 = (short) (KK.UU() ^ (-7943));
        int[] iArr5 = new int["t\u000e,GbY\u0001Rk|\u0015%K\u0005-@p\u0007".length()];
        Xr xr5 = new Xr("t\u000e,GbY\u0001Rk|\u0015%K\u0005-@p\u0007");
        short s7 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i11 = s7 * sUU4;
            iArr5[s7] = abstractC0283bUUU5.kj(iBj3 - (((~s6) & i11) | ((~i11) & s6)));
            s7 = (s7 & 1) + (s7 | 1);
        }
        ErrorCode errorCode8 = new ErrorCode(new String(iArr5, 0, s7), 7, 3, 7, -1);
        FLOW_CONTROL_ERROR = errorCode8;
        short sUU5 = (short) (Xe.UU() ^ (-30967));
        short sUU6 = (short) (Xe.UU() ^ (-25665));
        int[] iArr6 = new int["[]\\PMZmR\\`eXX".length()];
        Xr xr6 = new Xr("[]\\PMZmR\\`eXX");
        int i12 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6);
            short s8 = sUU5;
            int i13 = i12;
            while (i13 != 0) {
                int i14 = s8 ^ i13;
                i13 = (s8 & i13) << 1;
                s8 = i14 == true ? 1 : 0;
            }
            iArr6[i12] = abstractC0283bUUU6.kj((iBj4 - s8) - sUU6);
            i12 = (i12 & 1) + (i12 | 1);
        }
        ErrorCode errorCode9 = new ErrorCode(new String(iArr6, 0, i12), 8, 5, -1, -1);
        STREAM_CLOSED = errorCode9;
        short sUU7 = (short) (qd.UU() ^ (-31752));
        int[] iArr7 = new int["\u000b\u0016\u0004\u000f\u0006\u001f\u0013\r\f\u001b\u0007z\u000b~{".length()];
        Xr xr7 = new Xr("\u000b\u0016\u0004\u000f\u0006\u001f\u0013\r\f\u001b\u0007z\u000b~{");
        int i15 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            int i16 = sUU7 + sUU7;
            int i17 = (i16 & sUU7) + (i16 | sUU7) + i15;
            while (iBj5 != 0) {
                int i18 = i17 ^ iBj5;
                iBj5 = (i17 & iBj5) << 1;
                i17 = i18;
            }
            iArr7[i15] = abstractC0283bUUU7.kj(i17);
            i15++;
        }
        ErrorCode errorCode10 = new ErrorCode(new String(iArr7, 0, i15), 9, 6, 11, -1);
        FRAME_TOO_LARGE = errorCode10;
        int iUU6 = C0333iU.UU();
        ErrorCode errorCode11 = new ErrorCode(Lq.xU("F^SD\u001c[h=\\[Y,W_", (short) (((~30697) & iUU6) | ((~iUU6) & 30697))), 10, 7, 3, -1);
        REFUSED_STREAM = errorCode11;
        int iUU7 = GZ.UU();
        ErrorCode errorCode12 = new ErrorCode(LX.pU("p^P8~G", (short) ((iUU7 | 16009) & ((~iUU7) | (~16009))), (short) (GZ.UU() ^ 26356)), 11, 8, 5, -1);
        CANCEL = errorCode12;
        int iUU8 = KK.UU();
        short s9 = (short) (((~(-8675)) & iUU8) | ((~iUU8) & (-8675)));
        int[] iArr8 = new int["3@?CF:IJAHHZAOPNR".length()];
        Xr xr8 = new Xr("3@?CF:IJAHHZAOPNR");
        int i19 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            iArr8[i19] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - (s9 + i19));
            i19++;
        }
        ErrorCode errorCode13 = new ErrorCode(new String(iArr8, 0, i19), 12, 9, -1, -1);
        COMPRESSION_ERROR = errorCode13;
        short sUU8 = (short) (Bf.UU() ^ (-3015));
        short sUU9 = (short) (Bf.UU() ^ (-668));
        int[] iArr9 = new int["\u001d**+#\"4@'5648".length()];
        Xr xr9 = new Xr("\u001d**+#\"4@'5648");
        short s10 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj6 = abstractC0283bUUU9.bj(iHm9) - (sUU8 + s10);
            int i20 = sUU9;
            while (i20 != 0) {
                int i21 = iBj6 ^ i20;
                i20 = (iBj6 & i20) << 1;
                iBj6 = i21;
            }
            iArr9[s10] = abstractC0283bUUU9.kj(iBj6);
            int i22 = 1;
            while (i22 != 0) {
                int i23 = s10 ^ i22;
                i22 = (s10 & i22) << 1;
                s10 = i23 == true ? 1 : 0;
            }
        }
        ErrorCode errorCode14 = new ErrorCode(new String(iArr9, 0, s10), 13, 10, -1, -1);
        CONNECT_ERROR = errorCode14;
        int iUU9 = GZ.UU();
        ErrorCode errorCode15 = new ErrorCode(TL.JU("[\u0004yZbwEv|RSxADN1=", (short) ((iUU9 | 23985) & ((~iUU9) | (~23985))), (short) (GZ.UU() ^ 13888)), 14, 11, -1, -1);
        ENHANCE_YOUR_CALM = errorCode15;
        int iUU10 = C0333iU.UU();
        ErrorCode errorCode16 = new ErrorCode(C0520zr.VU("\u0017Et\u00190\u0018y;\u001c\u001a\\,OY\u000eb\u0015 Z", (short) ((iUU10 | 3258) & ((~iUU10) | (~3258)))), 15, 12, -1, -1);
        INADEQUATE_SECURITY = errorCode16;
        short sUU10 = (short) (ZK.UU() ^ 16441);
        int[] iArr10 = new int["alkftErCpbT_bU]OM".length()];
        Xr xr10 = new Xr("alkftErCpbT_bU]OM");
        int i24 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            int iBj7 = abstractC0283bUUU10.bj(iHm10);
            short s11 = sUU10;
            int i25 = i24;
            while (i25 != 0) {
                int i26 = s11 ^ i25;
                i25 = (s11 & i25) << 1;
                s11 = i26 == true ? 1 : 0;
            }
            iArr10[i24] = abstractC0283bUUU10.kj(s11 + iBj7);
            int i27 = 1;
            while (i27 != 0) {
                int i28 = i24 ^ i27;
                i27 = (i24 & i27) << 1;
                i24 = i28;
            }
        }
        ErrorCode errorCode17 = new ErrorCode(new String(iArr10, 0, i24), 16, 13, -1, -1);
        HTTP_1_1_REQUIRED = errorCode17;
        short sUU11 = (short) (Xe.UU() ^ (-25923));
        int[] iArr11 = new int["JNU?IE?Y<J<::BG;2<B".length()];
        Xr xr11 = new Xr("JNU?IE?Y<J<::BG;2<B");
        short s12 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int iBj8 = abstractC0283bUUU11.bj(iHm11);
            short s13 = sUU11;
            int i29 = sUU11;
            while (i29 != 0) {
                int i30 = s13 ^ i29;
                i29 = (s13 & i29) << 1;
                s13 = i30 == true ? 1 : 0;
            }
            int i31 = s13 + s12;
            iArr11[s12] = abstractC0283bUUU11.kj((i31 & iBj8) + (i31 | iBj8));
            s12 = (s12 & 1) + (s12 | 1);
        }
        ErrorCode errorCode18 = new ErrorCode(new String(iArr11, 0, s12), 17, -1, 10, -1);
        INVALID_CREDENTIALS = errorCode18;
        $VALUES = new ErrorCode[]{errorCode, errorCode2, errorCode3, errorCode4, errorCode5, errorCode6, errorCode7, errorCode8, errorCode9, errorCode10, errorCode11, errorCode12, errorCode13, errorCode14, errorCode15, errorCode16, errorCode17, errorCode18};
    }

    private ErrorCode(String str, int i, int i2, int i3, int i4) {
        this.httpCode = i2;
        this.spdyRstCode = i3;
        this.spdyGoAwayCode = i4;
    }

    public static Object Vhz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                int iIntValue = ((Integer) objArr[0]).intValue();
                for (ErrorCode errorCode : values()) {
                    if (errorCode.httpCode == iIntValue) {
                        return errorCode;
                    }
                }
                return null;
            case 4:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                ErrorCode[] errorCodeArrValues = values();
                int length = errorCodeArrValues.length;
                for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
                    ErrorCode errorCode2 = errorCodeArrValues[i2];
                    if (errorCode2.spdyRstCode == iIntValue2) {
                        return errorCode2;
                    }
                }
                return null;
            case 5:
                int iIntValue3 = ((Integer) objArr[0]).intValue();
                for (ErrorCode errorCode3 : values()) {
                    if (errorCode3.spdyGoAwayCode == iIntValue3) {
                        return errorCode3;
                    }
                }
                return null;
            case 6:
                return (ErrorCode) Enum.valueOf(ErrorCode.class, (String) objArr[0]);
            case 7:
                return (ErrorCode[]) $VALUES.clone();
            default:
                return null;
        }
    }

    public static ErrorCode fromHttp2(int i) {
        return (ErrorCode) Vhz(489253, Integer.valueOf(i));
    }

    public static ErrorCode fromSpdy3Rst(int i) {
        return (ErrorCode) Vhz(370804, Integer.valueOf(i));
    }

    public static ErrorCode fromSpdyGoAway(int i) {
        return (ErrorCode) Vhz(288405, Integer.valueOf(i));
    }

    public static ErrorCode valueOf(String str) {
        return (ErrorCode) Vhz(499556, str);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) Vhz(334757, new Object[0]);
    }
}
