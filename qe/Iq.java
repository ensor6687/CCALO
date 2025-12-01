package qe;

import com.ws.WebSocketClient.FormatException;
import com.ws.WebSocketClient.WebSocketError;
import com.ws.WebSocketClient.WebSocketException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Iq extends AbstractC0454vq {
    private static final int BU = 1024;
    private static final int GU = 32768;
    public static final byte[] IU;
    private static final String JU;
    private static final int XU = 15;
    private static final String jU;
    private static final String pU;
    private static final String qU;
    private static final int uU = 256;
    private static final int xU = 8;
    public int KU;
    public int PU;
    public boolean QU;
    public boolean VU;
    public int gU;
    public YT vU;

    static {
        short sUU = (short) (GZ.UU() ^ 23823);
        int[] iArr = new int["\u000e/*\u000b\ncx\u0010O0. IMJ@h]\u001bT\u001d;36c\u0001".length()];
        Xr xr = new Xr("\u000e/*\u000b\ncx\u0010O0. IMJ@h]\u001bT\u001d;36c\u0001");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = sUU + sUU;
            int i3 = (i2 & i) + (i2 | i);
            int i4 = ((~i3) & s) | ((~s) & i3);
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i ^ i6;
                i6 = (i & i6) << 1;
                i = i7;
            }
        }
        jU = new String(iArr, 0, i);
        int iUU = Bf.UU();
        short s2 = (short) ((iUU | (-29229)) & ((~iUU) | (~(-29229))));
        int iUU2 = Bf.UU();
        short s3 = (short) (((~(-19363)) & iUU2) | ((~iUU2) & (-19363)));
        int[] iArr2 = new int["?q\f\u0019*\u000eMi$A]?\u0013\n\u0018\u0015mKG<\u00152".length()];
        Xr xr2 = new Xr("?q\f\u0019*\u000eMi$A]?\u0013\n\u0018\u0015mKG<\u00152");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
            int i8 = s4 * s3;
            int i9 = (i8 & s2) + (i8 | s2);
            iArr2[s4] = abstractC0283bUUU2.kj(iBj2 - (((~i9) & s5) | ((~s5) & i9)));
            int i10 = 1;
            while (i10 != 0) {
                int i11 = s4 ^ i10;
                i10 = (s4 & i10) << 1;
                s4 = i11 == true ? 1 : 0;
            }
        }
        JU = new String(iArr2, 0, s4);
        int iUU3 = KK.UU();
        short s6 = (short) (((~(-28327)) & iUU3) | ((~iUU3) & (-28327)));
        int[] iArr3 = new int["{\u0006\u0004\u0001\u000b\u0012}\u000e\u0010\u0001\u0006\u0013\u0013\u001a\f \u001d\t\u001f\r\u0018\u0013\u001e&\u0016$".length()];
        Xr xr3 = new Xr("{\u0006\u0004\u0001\u000b\u0012}\u000e\u0010\u0001\u0006\u0013\u0013\u001a\f \u001d\t\u001f\r\u0018\u0013\u001e&\u0016$");
        short s7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s7] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s6 & s7) + (s6 | s7)));
            int i12 = 1;
            while (i12 != 0) {
                int i13 = s7 ^ i12;
                i12 = (s7 & i12) << 1;
                s7 = i13 == true ? 1 : 0;
            }
        }
        pU = new String(iArr3, 0, s7);
        int iUU4 = KK.UU();
        short s8 = (short) ((iUU4 | (-23337)) & ((~iUU4) | (~(-23337))));
        int iUU5 = KK.UU();
        short s9 = (short) ((iUU5 | (-11473)) & ((~iUU5) | (~(-11473))));
        int[] iArr4 = new int["\u0005\u000f\r\n\u0014\u001b\u0007\u0016\u000b#\u000b$\u0017\u001d\u0014 )\u0012\u0016\u001e**".length()];
        Xr xr4 = new Xr("\u0005\u000f\r\n\u0014\u001b\u0007\u0016\u000b#\u000b$\u0017\u001d\u0014 )\u0012\u0016\u001e**");
        int i14 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s10 = s8;
            int i15 = i14;
            while (i15 != 0) {
                int i16 = s10 ^ i15;
                i15 = (s10 & i15) << 1;
                s10 = i16 == true ? 1 : 0;
            }
            iArr4[i14] = abstractC0283bUUU4.kj((iBj3 - s10) + s9);
            i14++;
        }
        qU = new String(iArr4, 0, i14);
        IU = new byte[]{0, 0, -1, -1};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Iq() {
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-3536)) & ((~iUU) | (~(-3536))));
        int iUU2 = C0478xe.UU();
        super(TL.JU("Ov6_y6h\u0005M\n\u0004m\r@t\u001cm\u0011", s, (short) (((~(-14667)) & iUU2) | ((~iUU2) & (-14667)))));
        this.PU = 32768;
        this.gU = 32768;
    }

    public Iq(String str) {
        super(str);
        this.PU = 32768;
        this.gU = 32768;
    }

    private static byte[] BU(byte[] bArr) throws FormatException {
        return (byte[]) ydz(314171, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v108, types: [int] */
    /* JADX WARN: Type inference failed for: r0v77, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0, types: [qe.Iq, qe.nx, qe.vq] */
    private Object Sdz(int i, Object... objArr) throws WebSocketException, FormatException, NumberFormatException, IOException {
        boolean zBooleanValue;
        int i2;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 3:
                for (Map.Entry<String, String> entry : this.bU.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    int iUU2 = Xe.UU();
                    short s = (short) (((~(-26392)) & iUU2) | ((~iUU2) & (-26392)));
                    int[] iArr = new int["SFTYIWEUWHMZZaSgdPfT_Zem]k".length()];
                    Xr xr = new Xr("SFTYIWEUWHMZZaSgdPfT_Zem]k");
                    int i3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int i4 = s + s;
                        iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i4 & i3) + (i4 | i3)));
                        i3 = (i3 & 1) + (i3 | 1);
                    }
                    if (new String(iArr, 0, i3).equals(key)) {
                        this.QU = true;
                    } else {
                        int iUU3 = ZK.UU();
                        short s2 = (short) (((~21284) & iUU3) | ((~iUU3) & 21284));
                        int iUU4 = ZK.UU();
                        if (XW.jU("_l\t{613\u0015\taO\u0014b\u0015*.f('\u001e;AK\u0019\r=", s2, (short) (((~11579) & iUU4) | ((~iUU4) & 11579))).equals(key)) {
                            this.VU = true;
                        } else {
                            int iUU5 = Xe.UU();
                            if (uq.vU("B3CF0<,9(>(?,0)36\u001d#)/-", (short) (((~(-11716)) & iUU5) | ((~iUU5) & (-11716)))).equals(key)) {
                                this.PU = kU(key, value);
                            } else {
                                if (!LK.qU("oTME\"$\u000bt\\o2F,\r~\u0006aED'&!", (short) (KK.UU() ^ (-23148)), (short) (KK.UU() ^ (-12539))).equals(key)) {
                                    WebSocketError webSocketError = WebSocketError.PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER;
                                    int iUU6 = C0478xe.UU();
                                    short s3 = (short) (((~(-14402)) & iUU6) | ((~iUU6) & (-14402)));
                                    int iUU7 = C0478xe.UU();
                                    short s4 = (short) ((iUU7 | (-3371)) & ((~iUU7) | (~(-3371))));
                                    int[] iArr2 = new int["g]kg`op_fe.fhjqg{m)o\u0004\u0001r|\u0003y\u0001\u00013w\u0005\u0005\fy\u0003\t\u000f<~\r?\u0016\u0010\u0016\u0019\u0015\u0016\u0016\u001a\u001d\u000f\u000fK\u001d\u000f!\u0011\u001e\u0017'\u0019'oV".length()];
                                    Xr xr2 = new Xr("g]kg`op_fe.fhjqg{m)o\u0004\u0001r|\u0003y\u0001\u00013w\u0005\u0005\fy\u0003\t\u000f<~\r?\u0016\u0010\u0016\u0019\u0015\u0016\u0016\u001a\u001d\u000f\u000fK\u001d\u000f!\u0011\u001e\u0017'\u0019'oV");
                                    int i5 = 0;
                                    while (xr2.zm()) {
                                        int iHm2 = xr2.hm();
                                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                        int iBj = abstractC0283bUUU2.bj(iHm2);
                                        short s5 = s3;
                                        int i6 = i5;
                                        while (i6 != 0) {
                                            int i7 = s5 ^ i6;
                                            i6 = (s5 & i6) << 1;
                                            s5 = i7 == true ? 1 : 0;
                                        }
                                        iArr2[i5] = abstractC0283bUUU2.kj((iBj - s5) - s4);
                                        i5++;
                                    }
                                    throw new WebSocketException(webSocketError, new String(iArr2, 0, i5) + key);
                                }
                                this.gU = kU(key, value);
                            }
                        }
                    }
                }
                this.KU = this.PU + 1024;
                return null;
            case 4:
                byte[] bArr = (byte[]) objArr[0];
                if (!((Boolean) Sdz(298722, bArr)).booleanValue()) {
                    return bArr;
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Deflater deflater = new Deflater(-1, true);
                    DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                    deflaterOutputStream.write(bArr, 0, bArr.length);
                    deflaterOutputStream.close();
                    deflater.end();
                    return BU(byteArrayOutputStream.toByteArray());
                } catch (Exception e) {
                    WebSocketError webSocketError2 = WebSocketError.COMPRESSION_ERROR;
                    Object[] objArr2 = {e.getMessage()};
                    int iUU8 = ZK.UU();
                    short s6 = (short) ((iUU8 | 14904) & ((~iUU8) | (~14904)));
                    int[] iArr3 = new int["\u000b',0..f<,]\u001e+.21%HIrHA?vE2A>-87\toI\u0019".length()];
                    Xr xr3 = new Xr("\u000b',0..f<,]\u001e+.21%HIrHA?vE2A>-87\toI\u0019");
                    short s7 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[s7] = abstractC0283bUUU3.kj(((s6 | s7) & ((~s6) | (~s7))) + abstractC0283bUUU3.bj(iHm3));
                        s7 = (s7 & 1) + (s7 | 1);
                    }
                    throw new WebSocketException(webSocketError2, String.format(new String(iArr3, 0, s7), objArr2), e);
                }
            case 5:
                byte[] bArr2 = (byte[]) objArr[0];
                int length = bArr2.length;
                byte[] bArr3 = IU;
                int length2 = bArr3.length;
                YT yt = new YT((length & length2) + (length | length2));
                yt.mnz(303854, bArr2);
                yt.mnz(185404, bArr3);
                if (this.vU == null) {
                    this.vU = new YT(this.KU);
                }
                int i8 = this.vU.UU;
                try {
                    YT yt2 = this.vU;
                    int[] iArr4 = {0 * 8};
                    do {
                        YT yt3 = yt;
                        zBooleanValue = ((Boolean) yt3.mnz(257505, iArr4)).booleanValue();
                        int iIntValue = ((Integer) yt3.mnz(391406, iArr4, 2)).intValue();
                        if (iIntValue == 0) {
                            yt = yt3;
                            iArr4 = iArr4;
                            yt2 = yt2;
                            int i9 = ((iArr4[0] + 7) & (-8)) / 8;
                            int iZB = ((-1) - (((-1) - yt.ZB(i9)) | ((-1) - 255))) + ((yt.ZB(1 + i9) & 255) * 256);
                            byte[] bArrArray = yt.bU.array();
                            int i10 = i9 + 4;
                            int i11 = iZB;
                            int iCapacity = yt2.bU.capacity();
                            int i12 = yt2.UU;
                            if (iCapacity < i12 + i11) {
                                int i13 = i11;
                                while (i13 != 0) {
                                    int i14 = i12 ^ i13;
                                    i13 = (i12 & i13) << 1;
                                    i12 = i14;
                                }
                                int i15 = 1024;
                                while (i15 != 0) {
                                    int i16 = i12 ^ i15;
                                    i15 = (i12 & i15) << 1;
                                    i12 = i16;
                                }
                                YT.oGz(303863, yt2, Integer.valueOf(i12));
                            }
                            yt2.bU.put(bArrArray, i10, i11);
                            int i17 = yt2.UU;
                            yt2.UU = (i17 & i11) + (i17 | i11);
                            while (i11 != 0) {
                                int i18 = i10 ^ i11;
                                i11 = (i10 & i11) << 1;
                                i10 = i18;
                            }
                            iArr4[0] = i10 * 8;
                        } else if (iIntValue == 1) {
                            yt = yt3;
                            yt2 = yt2;
                            C0464wf.vU(yt, iArr4, yt2, (Pq) Pq.qwz(164805, new Object[0]), (Wq) Wq.wGz(262655, new Object[0]));
                        } else {
                            if (iIntValue != 2) {
                                Integer numValueOf = Integer.valueOf(iArr4[0]);
                                int iUU9 = KK.UU();
                                short s8 = (short) (((~(-4806)) & iUU9) | ((~iUU9) & (-4806)));
                                int iUU10 = KK.UU();
                                Object[] objArr3 = {C0290cX.uU("Tttym\u007foMmjurtugtsnp", s8, (short) (((~(-15657)) & iUU10) | ((~iUU10) & (-15657)))), numValueOf};
                                int iUU11 = ZK.UU();
                                throw new FormatException(String.format(C0470xS.kU("q<\fv:]}\u0002>\u0003\u0010\u000f\u0013\u0016\n\u0019\u001a\u0011\u0018\u0018J &\u001e\u0014OWbcZT\u0017+W-\" [\u001f'3_*0')=eml-px", (short) (((~1070) & iUU11) | ((~iUU11) & 1070))), objArr3));
                            }
                            yt = yt3;
                            int[] iArr5 = iArr4;
                            yt2 = yt2;
                            C0248Px[] c0248PxArr = new C0248Px[2];
                            LV.Ypz(139052, yt, iArr5, c0248PxArr);
                            C0464wf.vU(yt, iArr5, yt2, c0248PxArr[0], c0248PxArr[1]);
                        }
                        if (yt.UU <= iArr4[0] / 8) {
                            zBooleanValue = true;
                        }
                    } while ((zBooleanValue || 1 != 0) && (!zBooleanValue || 1 == 0));
                    byte[] bArr4 = (byte[]) this.vU.mnz(221459, Integer.valueOf(i8));
                    this.vU.mnz(509857, Integer.valueOf(this.KU));
                    if (!this.QU) {
                        return bArr4;
                    }
                    YT yt4 = this.vU;
                    yt4.bU.clear();
                    yt4.bU.position(0);
                    yt4.UU = 0;
                    return bArr4;
                } catch (Exception e2) {
                    WebSocketError webSocketError3 = WebSocketError.DECOMPRESSION_ERROR;
                    Object[] objArr4 = {e2.getMessage()};
                    int iUU12 = C0333iU.UU();
                    short s9 = (short) (((~9118) & iUU12) | ((~iUU12) & 9118));
                    short sUU = (short) (C0333iU.UU() ^ 2415);
                    int[] iArr6 = new int["*DKMEC}QKz>>;FCEF8EDoC62k8/<;(-*}bf4".length()];
                    Xr xr4 = new Xr("*DKMEC}QKz>>;FCEF8EDoC62k8/<;(-*}bf4");
                    short s10 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj2 = s9 + s10 + abstractC0283bUUU4.bj(iHm4);
                        iArr6[s10] = abstractC0283bUUU4.kj((iBj2 & sUU) + (iBj2 | sUU));
                        s10 = (s10 & 1) + (s10 | 1);
                    }
                    throw new WebSocketException(webSocketError3, String.format(new String(iArr6, 0, s10), objArr4), e2);
                }
            case 6:
                return Integer.valueOf(this.gU);
            case 7:
                return Integer.valueOf(this.PU);
            case 8:
                return Boolean.valueOf(this.VU);
            case 9:
                return Boolean.valueOf(this.QU);
            case 22:
                byte[] bArr5 = (byte[]) objArr[0];
                int i19 = this.gU;
                boolean z = true;
                if (i19 != 32768 && bArr5.length >= i19) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 23:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                int iIntValue2 = ((Integer) Sdz(303874, str2)).intValue();
                if (iIntValue2 >= 0) {
                    int i20 = 256;
                    int i21 = 8;
                    while (i21 < iIntValue2) {
                        i20 *= 2;
                        int i22 = 1;
                        while (i22 != 0) {
                            int i23 = i21 ^ i22;
                            i22 = (i21 & i22) << 1;
                            i21 = i23;
                        }
                    }
                    return Integer.valueOf(i20);
                }
                short sUU2 = (short) (C0333iU.UU() ^ 12302);
                int[] iArr7 = new int["p\u0004\u007f9\u000fx\u0003\u000by3\u0002w04\u0002-|l|julzjv#qg ocoi`mlY^[\"XXX]QcS\rQc^NVZOTR\u0003KT\u007fHLS=GC=\u0012vzH".length()];
                Xr xr5 = new Xr("p\u0004\u007f9\u000fx\u0003\u000by3\u0002w04\u0002-|l|julzjv#qg ocoi`mlY^[\"XXX]QcS\rQc^NVZOTR\u0003KT\u007fHLS=GC=\u0012vzH");
                int i24 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj3 = abstractC0283bUUU5.bj(iHm5);
                    int i25 = (sUU2 & sUU2) + (sUU2 | sUU2);
                    int i26 = i24;
                    while (i26 != 0) {
                        int i27 = i25 ^ i26;
                        i26 = (i25 & i26) << 1;
                        i25 = i27;
                    }
                    iArr7[i24] = abstractC0283bUUU5.kj(i25 + iBj3);
                    int i28 = 1;
                    while (i28 != 0) {
                        int i29 = i24 ^ i28;
                        i28 = (i24 & i28) << 1;
                        i24 = i29;
                    }
                }
                throw new WebSocketException(WebSocketError.PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS, String.format(new String(iArr7, 0, i24), str, str2));
            case 24:
                String str3 = (String) objArr[0];
                int i30 = -1;
                if (str3 != null) {
                    try {
                        i2 = Integer.parseInt(str3);
                    } catch (NumberFormatException unused) {
                    }
                    if (i2 >= 8 && 15 >= i2) {
                        i30 = i2;
                    }
                }
                return Integer.valueOf(i30);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    private int kU(String str, String str2) throws WebSocketException {
        return ((Integer) Sdz(319323, str, str2)).intValue();
    }

    private static void xU(YT yt, int[] iArr, C0248Px c0248Px, C0248Px c0248Px2) throws IndexOutOfBoundsException, FormatException {
        ydz(278125, yt, iArr, c0248Px, c0248Px2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object ydz(int r12, java.lang.Object... r13) throws java.lang.IndexOutOfBoundsException, com.ws.WebSocketClient.FormatException {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.Iq.ydz(int, java.lang.Object[]):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // qe.AbstractC0454vq
    public byte[] RZU(byte[] bArr) throws WebSocketException {
        return (byte[]) Sdz(468655, bArr);
    }

    @Override // qe.AbstractC0454vq, qe.C0389nx
    public Object mnz(int i, Object... objArr) {
        return Sdz(i, objArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // qe.AbstractC0454vq
    public byte[] uZU(byte[] bArr) throws WebSocketException {
        return (byte[]) Sdz(15454, bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // qe.C0389nx
    public void xZU() throws WebSocketException, FormatException, NumberFormatException, IOException {
        Sdz(30903, new Object[0]);
    }
}
