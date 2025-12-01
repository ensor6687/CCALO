package qe;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class QN {
    public static final long UU = 253402300799999L;
    public static final ThreadLocal<DateFormat> bU = new C0507zN();
    public static final DateFormat[] gU;
    public static final String[] kU;

    static {
        String[] strArr = new String[15];
        int iUU = GZ.UU();
        short s = (short) ((iUU | 13151) & ((~iUU) | (~13151)));
        int iUU2 = GZ.UU();
        short s2 = (short) (((~6780) & iUU2) | ((~iUU2) & 6780));
        int[] iArr = new int["UTS9,on)UTS%}|{z GF7ih4lk\u0017pon".length()];
        Xr xr = new Xr("UTS9,on)UTS%}|{z GF7ih4lk\u0017pon");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(((s + i) + abstractC0283bUUU.bj(iHm)) - s2);
            i++;
        }
        strArr[0] = new String(iArr, 0, i);
        int iUU3 = KK.UU();
        strArr[1] = C0470xS.kU("HIJK3(mn8YZ[<\n\u000b2[\\O\u0004\u0005R\r\u000e;\u0017\u0018\u0019", (short) ((iUU3 | (-18396)) & ((~iUU3) | (~(-18396)))));
        short sUU = (short) (Bf.UU() ^ (-7346));
        int iUU4 = Bf.UU();
        short s3 = (short) (((~(-32175)) & iUU4) | ((~iUU4) & (-32175)));
        int[] iArr2 = new int["\u007f~}W\u0004\u0003\u0002S\u0017Qxwh\u001b\u001ae\u001e\u001dH! \u001f\u001e".length()];
        Xr xr2 = new Xr("\u007f~}W\u0004\u0003\u0002S\u0017Qxwh\u001b\u001ae\u001e\u001dH! \u001f\u001e");
        int i2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i3 = sUU + i2;
            int i4 = (i3 & iBj) + (i3 | iBj);
            int i5 = s3;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr2[i2] = abstractC0283bUUU2.kj(i4);
            i2++;
        }
        strArr[2] = new String(iArr2, 0, i2);
        int iUU5 = C0478xe.UU();
        strArr[3] = C0470xS.bU("IJK3(mn8YZ[<\n\u000b\f\r4]^Q\u0006\u0007T\u000f\u0010=\u0019", (short) (((~(-16503)) & iUU5) | ((~iUU5) & (-16503))));
        int iUU6 = KK.UU();
        short s4 = (short) ((iUU6 | (-3178)) & ((~iUU6) | (~(-3178))));
        int iUU7 = KK.UU();
        strArr[4] = XW.jU("~*\u0013s?~\u00156,\u0006WW((fLF:Z:&B\u001f\u0019Y\f\f", s4, (short) ((iUU7 | (-30797)) & ((~iUU7) | (~(-30797)))));
        strArr[5] = uq.vU("\u0015\u0016\u0013zk1.j%&#vMNq\u001b\bz+,u0-ZB", (short) (C0333iU.UU() ^ 7066));
        int iUU8 = Bf.UU();
        strArr[6] = LK.qU(" k?[sAM?\u0003P\u0004P$q5-\u0019f,!t\rI\u001d\u000b1", (short) (((~(-6764)) & iUU8) | ((~iUU8) & (-6764))), (short) (Bf.UU() ^ (-23796)));
        int iUU9 = KK.UU();
        strArr[7] = C0368kv.BU("\r\u000e\u000fj01m\u001c\u001d\u001eqLMNOv !\u0014HI\u0017QR\u007f[", (short) ((iUU9 | (-7791)) & ((~iUU9) | (~(-7791)))), (short) (KK.UU() ^ (-25925)));
        short sUU2 = (short) (qd.UU() ^ (-26162));
        int[] iArr3 = new int["\u0004\u0003\u0002[\u001f\u001ee\u0005\u0004\u0003a-,+*OvuY\u0019\u0018V\u001c\u001bF ".length()];
        Xr xr3 = new Xr("\u0004\u0003\u0002[\u001f\u001ee\u0005\u0004\u0003a-,+*OvuY\u0019\u0018V\u001c\u001bF ");
        int i7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i8 = (sUU2 & sUU2) + (sUU2 | sUU2) + sUU2 + i7;
            iArr3[i7] = abstractC0283bUUU3.kj((i8 & iBj2) + (i8 | iBj2));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = i7 ^ i9;
                i9 = (i7 & i9) << 1;
                i7 = i10;
            }
        }
        strArr[8] = new String(iArr3, 0, i7);
        int iUU10 = ZK.UU();
        strArr[9] = Lq.xU("7pR\r9~k\u0013f:0b\u0012*rXoElQN\n\u001cr", (short) ((iUU10 | 10542) & ((~iUU10) | (~10542))));
        int iUU11 = C0478xe.UU();
        short s5 = (short) ((iUU11 | (-26887)) & ((~iUU11) | (~(-26887))));
        int iUU12 = C0478xe.UU();
        strArr[10] = LX.pU("etL\u0010nXr\u0014\u001a>z5*\u0015QnOx\u0010@}q\u0003\u001e", s5, (short) ((iUU12 | (-1600)) & ((~iUU12) | (~(-1600)))));
        int iUU13 = GZ.UU();
        short s6 = (short) ((iUU13 | 14022) & ((~iUU13) | (~14022)));
        int[] iArr4 = new int["MNO7pq;\\]^?\r\u000e5^_R\u0007\bU\u0010\u0011>\u001a".length()];
        Xr xr4 = new Xr("MNO7pq;\\]^?\r\u000e5^_R\u0007\bU\u0010\u0011>\u001a");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s7] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s6 & s7) + (s6 | s7)));
            int i11 = 1;
            while (i11 != 0) {
                int i12 = s7 ^ i11;
                i11 = (s7 & i11) << 1;
                s7 = i12 == true ? 1 : 0;
            }
        }
        strArr[11] = new String(iArr4, 0, s7);
        int iUU14 = C0333iU.UU();
        short s8 = (short) ((iUU14 | 6836) & ((~iUU14) | (~6836)));
        short sUU3 = (short) (C0333iU.UU() ^ 31566);
        int[] iArr5 = new int["<=>&_`*KLM.{|}~&OPCwxF\u0001\u0002/\u000b".length()];
        Xr xr5 = new Xr("<=>&_`*KLM.{|}~&OPCwxF\u0001\u0002/\u000b");
        int i13 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            short s9 = s8;
            int i14 = i13;
            while (i14 != 0) {
                int i15 = s9 ^ i14;
                i14 = (s9 & i14) << 1;
                s9 = i15 == true ? 1 : 0;
            }
            int i16 = iBj3 - s9;
            int i17 = sUU3;
            while (i17 != 0) {
                int i18 = i16 ^ i17;
                i17 = (i16 & i17) << 1;
                i16 = i18;
            }
            iArr5[i13] = abstractC0283bUUU5.kj(i16);
            int i19 = 1;
            while (i19 != 0) {
                int i20 = i13 ^ i19;
                i19 = (i13 & i19) << 1;
                i13 = i20;
            }
        }
        strArr[12] = new String(iArr5, 0, i13);
        int iUU15 = Xe.UU();
        strArr[13] = TL.JU("[\u007f,79m\u000eh5Y\u0007s$5Sm\"Df:\b\t^rM\b", (short) ((iUU15 | (-23128)) & ((~iUU15) | (~(-23128)))), (short) (Xe.UU() ^ (-18140)));
        strArr[14] = C0520zr.VU("[\u000f?3wK!IS u\u001ek;_k#\u001du\u007f\u0012tPzG", (short) (C0333iU.UU() ^ 5823));
        kU = strArr;
        gU = new DateFormat[strArr.length];
    }

    private QN() {
    }

    public static Object Fwz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                return bU.get().format((Date) objArr[0]);
            case 4:
                String str = (String) objArr[0];
                if (str.length() == 0) {
                    return null;
                }
                ParsePosition parsePosition = new ParsePosition(0);
                Date date = bU.get().parse(str, parsePosition);
                if (parsePosition.getIndex() == str.length()) {
                    return date;
                }
                String[] strArr = kU;
                synchronized (strArr) {
                    int length = strArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        DateFormat[] dateFormatArr = gU;
                        DateFormat simpleDateFormat = dateFormatArr[i2];
                        if (simpleDateFormat == null) {
                            simpleDateFormat = new SimpleDateFormat(kU[i2], Locale.US);
                            simpleDateFormat.setTimeZone(C0269Yv.bU);
                            dateFormatArr[i2] = simpleDateFormat;
                        }
                        parsePosition.setIndex(0);
                        Date date2 = simpleDateFormat.parse(str, parsePosition);
                        if (parsePosition.getIndex() != 0) {
                            return date2;
                        }
                        int i3 = 1;
                        while (i3 != 0) {
                            int i4 = i2 ^ i3;
                            i3 = (i2 & i3) << 1;
                            i2 = i4;
                        }
                    }
                    return null;
                }
            default:
                return null;
        }
    }
}
