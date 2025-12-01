package qe;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import okhttp3.Protocol;
import okhttp3.internal.framed.ErrorCode;
import okio.ByteString;

/* renamed from: qe.Dw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0214Dw implements FN {
    private static final ByteString BU;
    private static final ByteString GU;
    public static final List<ByteString> KU;
    public static final List<ByteString> PU;
    private static final ByteString QU;
    public static final List<ByteString> VU;
    private static final ByteString XU;
    private static final ByteString pU;
    private static final ByteString qU;
    private static final ByteString uU;
    public static final List<ByteString> vU;
    private static final ByteString xU;
    public ZC UU;
    public C0469xN bU;
    public final C0494yc gU;
    public final C0344jN kU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v69, types: [int] */
    static {
        short sUU = (short) (GZ.UU() ^ 32430);
        int[] iArr = new int["r\u007f\u007f\u0001xw\n\u007f\u0007\u0007".length()];
        Xr xr = new Xr("r\u007f\u007f\u0001xw\n\u007f\u0007\u0007");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (sUU + s));
            int i = 1;
            while (i != 0) {
                int i2 = s ^ i;
                i = (s & i) << 1;
                s = i2 == true ? 1 : 0;
            }
        }
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(new String(iArr, 0, s));
        QU = byteStringEncodeUtf8;
        int iUU = KK.UU();
        short s2 = (short) ((iUU | (-6623)) & ((~iUU) | (~(-6623))));
        short sUU2 = (short) (KK.UU() ^ (-20630));
        int[] iArr2 = new int["\u001f',.".length()];
        Xr xr2 = new Xr("\u001f',.");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s3 = s2;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
            int i6 = iBj - s3;
            int i7 = sUU2;
            while (i7 != 0) {
                int i8 = i6 ^ i7;
                i7 = (i6 & i7) << 1;
                i6 = i8;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(i6);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = i3 ^ i9;
                i9 = (i3 & i9) << 1;
                i3 = i10;
            }
        }
        ByteString byteStringEncodeUtf82 = ByteString.encodeUtf8(new String(iArr2, 0, i3));
        XU = byteStringEncodeUtf82;
        int iUU2 = C0478xe.UU();
        ByteString byteStringEncodeUtf83 = ByteString.encodeUtf8(TL.JU("\u0017~:QR\u00039z\u0004>", (short) ((iUU2 | (-9064)) & ((~iUU2) | (~(-9064)))), (short) (C0478xe.UU() ^ (-28588))));
        uU = byteStringEncodeUtf83;
        int iUU3 = GZ.UU();
        short s4 = (short) ((iUU3 | 14963) & ((~iUU3) | (~14963)));
        int[] iArr3 = new int["J\u00041X`fvQpSN(mbnJ".length()];
        Xr xr3 = new Xr("J\u00041X`fvQpSN(mbnJ");
        int i11 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s5 = C0495yd.UU[i11 % C0495yd.UU.length];
            short s6 = s4;
            int i12 = i11;
            while (i12 != 0) {
                int i13 = s6 ^ i12;
                i12 = (s6 & i12) << 1;
                s6 = i13 == true ? 1 : 0;
            }
            iArr3[i11] = abstractC0283bUUU3.kj(iBj2 - ((s5 | s6) & ((~s5) | (~s6))));
            i11++;
        }
        ByteString byteStringEncodeUtf84 = ByteString.encodeUtf8(new String(iArr3, 0, i11));
        BU = byteStringEncodeUtf84;
        ByteString byteStringEncodeUtf85 = ByteString.encodeUtf8(ServiceConnectionC0361kT.gU(")&\u0014 $\u0016\u0014 Y\u0011\u0019\r\u0018\f\u0010\u0014\f", (short) (KK.UU() ^ (-8520))));
        qU = byteStringEncodeUtf85;
        int iUU4 = C0478xe.UU();
        ByteString byteStringEncodeUtf86 = ByteString.encodeUtf8(C0317gZ.KU("k[", (short) ((iUU4 | (-2599)) & ((~iUU4) | (~(-2599))))));
        GU = byteStringEncodeUtf86;
        short sUU3 = (short) (C0478xe.UU() ^ (-21645));
        int[] iArr4 = new int["\u0015\u001d\u0011\u001c\u0018\u001c \u0018".length()];
        Xr xr4 = new Xr("\u0015\u001d\u0011\u001c\u0018\u001c \u0018");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s7] = abstractC0283bUUU4.kj((sUU3 ^ s7) + abstractC0283bUUU4.bj(iHm4));
            int i14 = 1;
            while (i14 != 0) {
                int i15 = s7 ^ i14;
                i14 = (s7 & i14) << 1;
                s7 = i15 == true ? 1 : 0;
            }
        }
        ByteString byteStringEncodeUtf87 = ByteString.encodeUtf8(new String(iArr4, 0, s7));
        xU = byteStringEncodeUtf87;
        int iUU5 = ZK.UU();
        short s8 = (short) (((~12829) & iUU5) | ((~iUU5) & 12829));
        short sUU4 = (short) (ZK.UU() ^ 14328);
        int[] iArr5 = new int["#\u001d\u0013\u001d\u000b\r\r".length()];
        Xr xr5 = new Xr("#\u001d\u0013\u001d\u000b\r\r");
        short s9 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i16 = (s8 & s9) + (s8 | s9);
            while (iBj3 != 0) {
                int i17 = i16 ^ iBj3;
                iBj3 = (i16 & iBj3) << 1;
                i16 = i17;
            }
            iArr5[s9] = abstractC0283bUUU5.kj(i16 - sUU4);
            s9 = (s9 & 1) + (s9 | 1);
        }
        ByteString byteStringEncodeUtf88 = ByteString.encodeUtf8(new String(iArr5, 0, s9));
        pU = byteStringEncodeUtf88;
        vU = C0269Yv.uU(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf85, C0355kC.vU, C0355kC.VU, C0355kC.QU, C0355kC.KU, C0355kC.PU, C0355kC.xU);
        VU = C0269Yv.uU(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf85);
        KU = C0269Yv.uU(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf86, byteStringEncodeUtf85, byteStringEncodeUtf87, byteStringEncodeUtf88, C0355kC.vU, C0355kC.VU, C0355kC.QU, C0355kC.KU, C0355kC.PU, C0355kC.xU);
        PU = C0269Yv.uU(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf86, byteStringEncodeUtf85, byteStringEncodeUtf87, byteStringEncodeUtf88);
    }

    public C0214Dw(C0344jN c0344jN, C0494yc c0494yc) {
        this.kU = c0344jN;
        this.gU = c0494yc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v199, types: [int] */
    private Object thz(int i, Object... objArr) throws IOException {
        ArrayList arrayList;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 386:
                return new C0379lw(((C0222Hv) objArr[0]).QU, HV.vU(new C0343jL(this, this.UU.VU)));
            case 390:
                ((InterfaceC0372lV) this.UU.mnz(206008, new Object[0])).close();
                return null;
            case 415:
                ((C0244Ow) objArr[0]).rQ((InterfaceC0372lV) this.UU.mnz(283258, new Object[0]));
                return null;
            case 419:
                this.bU = (C0469xN) objArr[0];
                return null;
            case 430:
                if (this.gU.uU != Protocol.HTTP_2) {
                    List<C0355kC> listKp = this.UU.Kp();
                    YW yw = new YW();
                    int size = listKp.size();
                    String str = null;
                    int iUU = qd.UU();
                    short s = (short) ((iUU | (-24905)) & ((~iUU) | (~(-24905))));
                    int iUU2 = qd.UU();
                    String strGU = C0388nq.GU("-872\u0010\u0011\r\u000f", s, (short) (((~(-1282)) & iUU2) | ((~iUU2) & (-1282))));
                    int i2 = 0;
                    while (i2 < size) {
                        ByteString byteString = listKp.get(i2).bU;
                        String strUtf8 = listKp.get(i2).kU.utf8();
                        int i3 = 0;
                        while (i3 < strUtf8.length()) {
                            int iIndexOf = strUtf8.indexOf(0, i3);
                            if (iIndexOf == -1) {
                                iIndexOf = strUtf8.length();
                            }
                            String strSubstring = strUtf8.substring(i3, iIndexOf);
                            if (byteString.equals(C0355kC.gU)) {
                                str = strSubstring;
                            } else if (byteString.equals(C0355kC.xU)) {
                                strGU = strSubstring;
                            } else if (!VU.contains(byteString)) {
                            }
                            int i4 = 1;
                            while (i4 != 0) {
                                int i5 = iIndexOf ^ i4;
                                i4 = (iIndexOf & i4) << 1;
                                iIndexOf = i5;
                            }
                            i3 = iIndexOf;
                        }
                        int i6 = 1;
                        while (i6 != 0) {
                            int i7 = i2 ^ i6;
                            i6 = (i2 & i6) << 1;
                            i2 = i7;
                        }
                    }
                    if (str == null) {
                        int iUU3 = C0333iU.UU();
                        throw new ProtocolException(uq.vU("5gbVWg[Y\u0018\u001e4lp\\rrS\u0006\u0002IIDJJZ\u0007XX`\u000b^_5B7?H", (short) ((iUU3 | 18845) & ((~iUU3) | (~18845)))));
                    }
                    StringBuilder sbAppend = new StringBuilder().append(strGU);
                    int iUU4 = KK.UU();
                    JN jn = (JN) LW.Kpz(97853, sbAppend.append(C0470xS.bU("B", (short) (((~(-5744)) & iUU4) | ((~iUU4) & (-5744))))).append(str).toString());
                    C0260Vv c0260Vv = new C0260Vv();
                    c0260Vv.kU = Protocol.SPDY_3;
                    c0260Vv.UU = jn.UU;
                    c0260Vv.bU = jn.bU;
                    return (C0260Vv) c0260Vv.mnz(283253, (ZP) yw.mnz(417155, new Object[0]));
                }
                List<C0355kC> listKp2 = this.UU.Kp();
                YW yw2 = new YW();
                int size2 = listKp2.size();
                String str2 = null;
                for (int i8 = 0; i8 < size2; i8++) {
                    ByteString byteString2 = listKp2.get(i8).bU;
                    String strUtf82 = listKp2.get(i8).kU.utf8();
                    if (byteString2.equals(C0355kC.gU)) {
                        str2 = strUtf82;
                    } else if (!PU.contains(byteString2)) {
                    }
                }
                if (str2 == null) {
                    int iUU5 = C0478xe.UU();
                    short s2 = (short) ((iUU5 | (-23726)) & ((~iUU5) | (~(-23726))));
                    int iUU6 = C0478xe.UU();
                    throw new ProtocolException(XW.jU("\u0003[7'qcyb\u0001\u0013X\fp\u0002%=H)Qs\u0004\ru\u00032uLa@\u00022(\\\u001bRU\u0012", s2, (short) (((~(-26130)) & iUU6) | ((~iUU6) & (-26130)))));
                }
                int iUU7 = GZ.UU();
                short s3 = (short) ((iUU7 | 4836) & ((~iUU7) | (~4836)));
                int[] iArr = new int[",9:7\u0017\u001a\u0018\u001c\f".length()];
                Xr xr = new Xr(",9:7\u0017\u001a\u0018\u001c\f");
                int i9 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s4 = s3;
                    int i10 = s3;
                    while (i10 != 0) {
                        int i11 = s4 ^ i10;
                        i10 = (s4 & i10) << 1;
                        s4 = i11 == true ? 1 : 0;
                    }
                    int i12 = (s4 & s3) + (s4 | s3);
                    int i13 = i9;
                    while (i13 != 0) {
                        int i14 = i12 ^ i13;
                        i13 = (i12 & i13) << 1;
                        i12 = i14;
                    }
                    iArr[i9] = abstractC0283bUUU.kj(iBj - i12);
                    i9++;
                }
                JN jn2 = (JN) LW.Kpz(97853, new String(iArr, 0, i9) + str2);
                C0260Vv c0260Vv2 = new C0260Vv();
                c0260Vv2.kU = Protocol.HTTP_2;
                c0260Vv2.UU = jn2.UU;
                c0260Vv2.bU = jn2.bU;
                return (C0260Vv) c0260Vv2.mnz(61803, (ZP) yw2.mnz(10305, new Object[0]));
            case 766:
                ZC zc = this.UU;
                if (zc == null) {
                    return null;
                }
                zc.mnz(164803, ErrorCode.CANCEL);
                return null;
            case 1146:
                ((Long) objArr[1]).longValue();
                return (InterfaceC0372lV) this.UU.mnz(123608, new Object[0]);
            case 5086:
                C0234Kv c0234Kv = (C0234Kv) objArr[0];
                if (this.UU != null) {
                    return null;
                }
                this.bU.mnz(180264, new Object[0]);
                boolean zBooleanValue = ((Boolean) this.bU.mnz(375956, c0234Kv)).booleanValue();
                if (this.gU.uU == Protocol.HTTP_2) {
                    ZP zp = c0234Kv.gU;
                    int length = zp.UU.length / 2;
                    arrayList = new ArrayList((length & 4) + (length | 4));
                    arrayList.add(new C0355kC(C0355kC.vU, c0234Kv.bU));
                    arrayList.add(new C0355kC(C0355kC.VU, (String) C0405qH.EVz(242055, c0234Kv.KU)));
                    arrayList.add(new C0355kC(C0355kC.KU, (String) C0269Yv.nBz(231765, c0234Kv.KU, false)));
                    arrayList.add(new C0355kC(C0355kC.QU, c0234Kv.KU.KU));
                    int length2 = zp.UU.length / 2;
                    for (int i15 = 0; i15 < length2; i15++) {
                        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(zp.UU[i15 * 2].toLowerCase(Locale.US));
                        if (!KU.contains(byteStringEncodeUtf8)) {
                            arrayList.add(new C0355kC(byteStringEncodeUtf8, (String) zp.mnz(406856, Integer.valueOf(i15))));
                        }
                    }
                } else {
                    ZP zp2 = c0234Kv.gU;
                    int length3 = zp2.UU.length / 2;
                    arrayList = new ArrayList((length3 & 5) + (length3 | 5));
                    arrayList.add(new C0355kC(C0355kC.vU, c0234Kv.bU));
                    arrayList.add(new C0355kC(C0355kC.VU, (String) C0405qH.EVz(242055, c0234Kv.KU)));
                    ByteString byteString3 = C0355kC.xU;
                    int iUU8 = KK.UU();
                    short s5 = (short) (((~(-12969)) & iUU8) | ((~iUU8) & (-12969)));
                    int iUU9 = KK.UU();
                    short s6 = (short) (((~(-7854)) & iUU9) | ((~iUU9) & (-7854)));
                    int[] iArr2 = new int["g2u1SQ\u0012T".length()];
                    Xr xr2 = new Xr("g2u1SQ\u0012T");
                    short s7 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[s7] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s7 * s6) ^ s5));
                        s7 = (s7 & 1) + (s7 | 1);
                    }
                    arrayList.add(new C0355kC(byteString3, new String(iArr2, 0, s7)));
                    arrayList.add(new C0355kC(C0355kC.PU, (String) C0269Yv.nBz(231765, c0234Kv.KU, false)));
                    arrayList.add(new C0355kC(C0355kC.QU, c0234Kv.KU.KU));
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int length4 = zp2.UU.length / 2;
                    int i16 = 0;
                    while (i16 < length4) {
                        ByteString byteStringEncodeUtf82 = ByteString.encodeUtf8(zp2.UU[i16 * 2].toLowerCase(Locale.US));
                        if (!vU.contains(byteStringEncodeUtf82)) {
                            String str3 = (String) zp2.mnz(108156, Integer.valueOf(i16));
                            if (linkedHashSet.add(byteStringEncodeUtf82)) {
                                arrayList.add(new C0355kC(byteStringEncodeUtf82, str3));
                            } else {
                                int i17 = 0;
                                while (true) {
                                    if (i17 < arrayList.size()) {
                                        if (((C0355kC) arrayList.get(i17)).bU.equals(byteStringEncodeUtf82)) {
                                            arrayList.set(i17, new C0355kC(byteStringEncodeUtf82, ((C0355kC) arrayList.get(i17)).kU.utf8() + (char) 0 + str3));
                                        } else {
                                            i17 = (i17 & 1) + (i17 | 1);
                                        }
                                    }
                                }
                            }
                        }
                        int i18 = 1;
                        while (i18 != 0) {
                            int i19 = i16 ^ i18;
                            i18 = (i16 & i18) << 1;
                            i16 = i19;
                        }
                    }
                }
                ZC zcQU = C0494yc.QU(this.gU, 0, arrayList, zBooleanValue, true);
                this.UU = zcQU;
                return null;
            default:
                return null;
        }
    }

    @Override // qe.FN
    public AbstractC0237Lv KcU(C0222Hv c0222Hv) throws IOException {
        return (AbstractC0237Lv) thz(293936, c0222Hv);
    }

    @Override // qe.FN
    public void LvU() throws IOException {
        thz(396940, new Object[0]);
    }

    @Override // qe.FN
    public void TCU(C0244Ow c0244Ow) throws IOException {
        thz(216715, c0244Ow);
    }

    @Override // qe.FN
    public C0260Vv XcU() throws IOException {
        return (C0260Vv) thz(314580, new Object[0]);
    }

    @Override // qe.FN
    public void cancel() throws IOException {
        thz(119216, new Object[0]);
    }

    @Override // qe.FN
    public InterfaceC0372lV dvU(C0234Kv c0234Kv, long j) throws IOException {
        return (InterfaceC0372lV) thz(341046, c0234Kv, Long.valueOf(j));
    }

    @Override // qe.FN
    public Object mnz(int i, Object... objArr) {
        return thz(i, objArr);
    }

    @Override // qe.FN
    public void xCU(C0234Kv c0234Kv) throws IOException {
        thz(164736, c0234Kv);
    }
}
