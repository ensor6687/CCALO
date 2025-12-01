package qe;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;

/* renamed from: qe.Lw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0238Lw implements FN {
    public final InterfaceC0353jw KU;
    public int UU = 0;
    public C0469xN bU;
    public final C0344jN gU;
    public final InterfaceC0229Jw kU;

    public C0238Lw(C0344jN c0344jN, InterfaceC0353jw interfaceC0353jw, InterfaceC0229Jw interfaceC0229Jw) {
        this.gU = c0344jN;
        this.KU = interfaceC0353jw;
        this.kU = interfaceC0229Jw;
    }

    private OV gU(C0222Hv c0222Hv) throws IOException {
        return (OV) gpz(128758, c0222Hv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    private Object gpz(int i, Object... objArr) throws IOException {
        JN jn;
        C0260Vv c0260Vv;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return Boolean.valueOf(this.UU == 6);
            case 2:
                long jLongValue = ((Long) objArr[0]).longValue();
                if (this.UU == 4) {
                    this.UU = 5;
                    return new C0407qL(this, jLongValue);
                }
                int iUU = Bf.UU();
                short s = (short) ((iUU | (-7370)) & ((~iUU) | (~(-7370))));
                int[] iArr = new int["OQ?SE\u001b\u0002".length()];
                Xr xr = new Xr("OQ?SE\u001b\u0002");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = s;
                    int i2 = s;
                    while (i2 != 0) {
                        int i3 = s3 ^ i2;
                        i2 = (s3 & i2) << 1;
                        s3 = i3 == true ? 1 : 0;
                    }
                    iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 & s2) + (s3 | s2)));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                throw new IllegalStateException(new String(iArr, 0, s2) + this.UU);
            case 3:
                YW yw = new YW();
                while (true) {
                    String strQcU = this.KU.qcU();
                    if (strQcU.length() == 0) {
                        return (ZP) yw.mnz(334755, new Object[0]);
                    }
                    AbstractC0217Fv.UU.mnz(319301, yw, strQcU);
                }
            case 4:
                int i4 = this.UU;
                if (i4 == 1 || i4 == 3) {
                    do {
                        try {
                            jn = (JN) LW.Kpz(97853, this.KU.qcU());
                            C0260Vv c0260Vv2 = new C0260Vv();
                            c0260Vv2.kU = jn.kU;
                            c0260Vv2.UU = jn.UU;
                            c0260Vv2.bU = jn.bU;
                            c0260Vv = (C0260Vv) c0260Vv2.mnz(195703, vD());
                        } catch (EOFException e) {
                            int iUU2 = C0333iU.UU();
                            IOException iOException = new IOException(uq.vU("\r\u0005z\r\f\u007f|\r\u0005\u0003=\u0002\u0012\u0007A\u0010m&xx}oju/}{,", (short) (((~9759) & iUU2) | ((~iUU2) & 9759))) + this.gU);
                            iOException.initCause(e);
                            throw iOException;
                        }
                    } while (jn.UU == 100);
                    this.UU = 4;
                    return c0260Vv;
                }
                short sUU = (short) (GZ.UU() ^ 18763);
                short sUU2 = (short) (GZ.UU() ^ 22299);
                int[] iArr2 = new int["f,\u0014>cuc".length()];
                Xr xr2 = new Xr("f,\u0014>cuc");
                short s4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i5 = C0495yd.UU[s4 % C0495yd.UU.length] ^ ((sUU + sUU) + (s4 * sUU2));
                    while (iBj2 != 0) {
                        int i6 = i5 ^ iBj2;
                        iBj2 = (i5 & iBj2) << 1;
                        i5 = i6;
                    }
                    iArr2[s4] = abstractC0283bUUU2.kj(i5);
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = s4 ^ i7;
                        i7 = (s4 & i7) << 1;
                        s4 = i8 == true ? 1 : 0;
                    }
                }
                throw new IllegalStateException(new String(iArr2, 0, s4) + this.UU);
            case 5:
                ZP zp = (ZP) objArr[0];
                String str = (String) objArr[1];
                if (this.UU != 0) {
                    int iUU3 = GZ.UU();
                    throw new IllegalStateException(QS.PU("jjVhX,\u0011", (short) (((~12608) & iUU3) | ((~iUU3) & 12608))) + this.UU);
                }
                InterfaceC0229Jw interfaceC0229JwMCU = this.kU.mCU(str);
                int iUU4 = KK.UU();
                String strQU = LK.qU("\u0013\u001f", (short) (((~(-19407)) & iUU4) | ((~iUU4) & (-19407))), (short) (KK.UU() ^ (-9976)));
                interfaceC0229JwMCU.mCU(strQU);
                int length = zp.UU.length / 2;
                int i9 = 0;
                while (i9 < length) {
                    InterfaceC0229Jw interfaceC0229JwMCU2 = this.kU.mCU(zp.UU[i9 * 2]);
                    int iUU5 = GZ.UU();
                    short s5 = (short) ((iUU5 | 8807) & ((~iUU5) | (~8807)));
                    int iUU6 = GZ.UU();
                    interfaceC0229JwMCU2.mCU(C0368kv.BU("I0", s5, (short) ((iUU6 | 18237) & ((~iUU6) | (~18237))))).mCU((String) zp.mnz(494406, Integer.valueOf(i9))).mCU(strQU);
                    int i10 = 1;
                    while (i10 != 0) {
                        int i11 = i9 ^ i10;
                        i10 = (i9 & i10) << 1;
                        i9 = i11;
                    }
                }
                this.kU.mCU(strQU);
                this.UU = 1;
                return null;
            case 8:
                C0222Hv c0222Hv = (C0222Hv) objArr[0];
                if (!((Boolean) C0469xN.Iuz(437768, c0222Hv)).booleanValue()) {
                    return kD(0L);
                }
                String str2 = (String) c0222Hv.mnz(489256, C0470xS.UU("\u001b:*8>22@{\u0015?5B8>D>", (short) (qd.UU() ^ (-21849))));
                int iUU7 = GZ.UU();
                short s6 = (short) (((~27761) & iUU7) | ((~iUU7) & 27761));
                int iUU8 = GZ.UU();
                short s7 = (short) ((iUU8 | 8934) & ((~iUU8) | (~8934)));
                int[] iArr3 = new int["jp~xvqq".length()];
                Xr xr3 = new Xr("jp~xvqq");
                int i12 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s8 = s6;
                    int i13 = i12;
                    while (i13 != 0) {
                        int i14 = s8 ^ i13;
                        i13 = (s8 & i13) << 1;
                        s8 = i14 == true ? 1 : 0;
                    }
                    int i15 = iBj3 - s8;
                    int i16 = s7;
                    while (i16 != 0) {
                        int i17 = i15 ^ i16;
                        i16 = (i15 & i16) << 1;
                        i15 = i17;
                    }
                    iArr3[i12] = abstractC0283bUUU3.kj(i15);
                    i12 = (i12 & 1) + (i12 | 1);
                }
                if (new String(iArr3, 0, i12).equalsIgnoreCase(str2)) {
                    C0469xN c0469xN = this.bU;
                    if (this.UU == 4) {
                        this.UU = 5;
                        return new C0487yL(this, c0469xN);
                    }
                    int iUU9 = KK.UU();
                    short s9 = (short) (((~(-32611)) & iUU9) | ((~iUU9) & (-32611)));
                    int iUU10 = KK.UU();
                    throw new IllegalStateException(TL.JU("8o8u@O\u0001", s9, (short) (((~(-3327)) & iUU10) | ((~iUU10) & (-3327)))) + this.UU);
                }
                long jLongValue2 = ((Long) BN.Phz(381105, c0222Hv)).longValue();
                if (jLongValue2 != -1) {
                    return kD(jLongValue2);
                }
                if (this.UU != 4) {
                    int iUU11 = Xe.UU();
                    throw new IllegalStateException(ServiceConnectionC0361kT.gU("\u000f\u000fz\r|P5", (short) ((iUU11 | (-19503)) & ((~iUU11) | (~(-19503))))) + this.UU);
                }
                C0344jN c0344jN = this.gU;
                if (c0344jN == null) {
                    int iUU12 = GZ.UU();
                    throw new IllegalStateException(C0520zr.VU("\"J\u0005\u0019k#du3c_y>/7M*W\u001d\u001a&~\"$", (short) ((iUU12 | 11605) & ((~iUU12) | (~11605)))));
                }
                this.UU = 5;
                c0344jN.mnz(468654, new Object[0]);
                return new JL(this);
            case 386:
                C0222Hv c0222Hv2 = (C0222Hv) objArr[0];
                return new C0379lw(c0222Hv2.QU, HV.vU(gU(c0222Hv2)));
            case 390:
                this.kU.flush();
                return null;
            case 415:
                C0244Ow c0244Ow = (C0244Ow) objArr[0];
                if (this.UU == 1) {
                    this.UU = 3;
                    c0244Ow.rQ(this.kU);
                    return null;
                }
                int iUU13 = GZ.UU();
                short s10 = (short) ((iUU13 | 7303) & ((~iUU13) | (~7303)));
                int[] iArr4 = new int["}F\u0001|\u0016\u0017!".length()];
                Xr xr4 = new Xr("}F\u0001|\u0016\u0017!");
                int i18 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    short s11 = C0495yd.UU[i18 % C0495yd.UU.length];
                    int i19 = s10 + s10;
                    int i20 = (i19 & i18) + (i19 | i18);
                    iArr4[i18] = abstractC0283bUUU4.kj((((~i20) & s11) | ((~s11) & i20)) + iBj4);
                    i18 = (i18 & 1) + (i18 | 1);
                }
                throw new IllegalStateException(new String(iArr4, 0, i18) + this.UU);
            case 419:
                this.bU = (C0469xN) objArr[0];
                return null;
            case 430:
                return WD();
            case 766:
                C0483xw c0483xw = (C0483xw) this.gU.mnz(30902, new Object[0]);
                if (c0483xw == null) {
                    return null;
                }
                c0483xw.mnz(360503, new Object[0]);
                return null;
            case 1146:
                C0234Kv c0234Kv = (C0234Kv) objArr[0];
                long jLongValue3 = ((Long) objArr[1]).longValue();
                short sUU3 = (short) (qd.UU() ^ (-10548));
                int[] iArr5 = new int["MjXdhZXd\u001e5]Q\\PTXP".length()];
                Xr xr5 = new Xr("MjXdhZXd\u001e5]Q\\PTXP");
                int i21 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj5 = abstractC0283bUUU5.bj(iHm5);
                    int i22 = (sUU3 & sUU3) + (sUU3 | sUU3);
                    int i23 = i21;
                    while (i23 != 0) {
                        int i24 = i22 ^ i23;
                        i23 = (i22 & i23) << 1;
                        i22 = i24;
                    }
                    while (iBj5 != 0) {
                        int i25 = i22 ^ iBj5;
                        iBj5 = (i22 & iBj5) << 1;
                        i22 = i25;
                    }
                    iArr5[i21] = abstractC0283bUUU5.kj(i22);
                    i21++;
                }
                if (!C0300eb.QU("Z`jdfa]", (short) (GZ.UU() ^ 14150)).equalsIgnoreCase((String) c0234Kv.mnz(375952, new String(iArr5, 0, i21)))) {
                    if (jLongValue3 == -1) {
                        int iUU14 = ZK.UU();
                        short s12 = (short) (((~11644) & iUU14) | ((~iUU14) & 11644));
                        int iUU15 = ZK.UU();
                        throw new IllegalStateException(C0290cX.uU("\u00196BAAEoBB?1,7h)f8*58'44^ , 4Y0!+\u001e$)'Q\u0014\u0018$\u001c\u0018\u0011\u000fI\u000e\u0016\n\u0015\t\r\u0011\t@\u000f\u0011=};\u0006\b\b\u000f\u00055w\u0003\u0001\u0006u}\u0003-xpxp|o'", s12, (short) (((~20430) & iUU15) | ((~iUU15) & 20430))));
                    }
                    if (this.UU == 1) {
                        this.UU = 2;
                        return new C0223Hw(this, jLongValue3);
                    }
                    short sUU4 = (short) (Bf.UU() ^ (-22904));
                    int iUU16 = Bf.UU();
                    throw new IllegalStateException(C0388nq.GU("MM9K;\u000fs", sUU4, (short) ((iUU16 | (-24002)) & ((~iUU16) | (~(-24002))))) + this.UU);
                }
                if (this.UU == 1) {
                    this.UU = 2;
                    return new C0261Vw(this);
                }
                short sUU5 = (short) (Xe.UU() ^ (-17705));
                int[] iArr6 = new int["}\u007fm\u0002sI0".length()];
                Xr xr6 = new Xr("}\u007fm\u0002sI0");
                short s13 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj6 = abstractC0283bUUU6.bj(iHm6);
                    short s14 = sUU5;
                    int i26 = sUU5;
                    while (i26 != 0) {
                        int i27 = s14 ^ i26;
                        i26 = (s14 & i26) << 1;
                        s14 = i27 == true ? 1 : 0;
                    }
                    int i28 = sUU5;
                    while (i28 != 0) {
                        int i29 = s14 ^ i28;
                        i28 = (s14 & i28) << 1;
                        s14 = i29 == true ? 1 : 0;
                    }
                    iArr6[s13] = abstractC0283bUUU6.kj(iBj6 - ((s14 & s13) + (s14 | s13)));
                    int i30 = 1;
                    while (i30 != 0) {
                        int i31 = s13 ^ i30;
                        i30 = (s13 & i30) << 1;
                        s13 = i31 == true ? 1 : 0;
                    }
                }
                throw new IllegalStateException(new String(iArr6, 0, s13) + this.UU);
            case 5086:
                C0234Kv c0234Kv2 = (C0234Kv) objArr[0];
                this.bU.mnz(77264, new Object[0]);
                Proxy.Type type = ((C0328hv) ((C0483xw) this.bU.uU.mnz(113302, new Object[0])).mnz(252742, new Object[0])).bU.type();
                StringBuilder sb = new StringBuilder();
                sb.append((String) c0234Kv2.mnz(77254, new Object[0]));
                sb.append(' ');
                if (C0386nf.kU(c0234Kv2, type)) {
                    sb.append((C0508zP) c0234Kv2.mnz(159656, new Object[0]));
                } else {
                    sb.append((String) C0405qH.EVz(242055, (C0508zP) c0234Kv2.mnz(5156, new Object[0])));
                }
                sb.append(LX.pU("V\rU\u0013\u0002W2X=", (short) (C0478xe.UU() ^ (-2093)), (short) (C0478xe.UU() ^ (-11872))));
                zD(c0234Kv2.gU, sb.toString());
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    public static Object vpz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 7:
                C0395ow c0395ow = (C0395ow) objArr[1];
                C0472xV c0472xV = (C0472xV) c0395ow.mnz(226610, new Object[0]);
                C0472xV c0472xV2 = C0472xV.gU;
                if (c0472xV2 != null) {
                    c0395ow.KU = c0472xV2;
                    return null;
                }
                short sUU = (short) (qd.UU() ^ (-3378));
                short sUU2 = (short) (qd.UU() ^ (-30998));
                int[] iArr = new int["r\u00120]\u0001Tm\u0015@J}&hSy>".length()];
                Xr xr = new Xr("r\u00120]\u0001Tm\u0015@J}&hSy>");
                short s = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int i2 = s * sUU2;
                    iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s % C0495yd.UU.length] ^ ((i2 & sUU) + (i2 | sUU))));
                    s = (s & 1) + (s | 1);
                }
                throw new IllegalArgumentException(new String(iArr, 0, s));
            default:
                return null;
        }
    }

    @Override // qe.FN
    public AbstractC0237Lv KcU(C0222Hv c0222Hv) throws IOException {
        return (AbstractC0237Lv) gpz(67336, c0222Hv);
    }

    @Override // qe.FN
    public void LvU() throws IOException {
        gpz(366040, new Object[0]);
    }

    @Override // qe.FN
    public void TCU(C0244Ow c0244Ow) throws IOException {
        gpz(154915, c0244Ow);
    }

    public C0260Vv WD() throws IOException {
        return (C0260Vv) gpz(113304, new Object[0]);
    }

    @Override // qe.FN
    public C0260Vv XcU() throws IOException {
        return (C0260Vv) gpz(201280, new Object[0]);
    }

    @Override // qe.FN
    public void cancel() throws IOException {
        gpz(41966, new Object[0]);
    }

    @Override // qe.FN
    public InterfaceC0372lV dvU(C0234Kv c0234Kv, long j) throws IOException {
        return (InterfaceC0372lV) gpz(392546, c0234Kv, Long.valueOf(j));
    }

    public OV kD(long j) throws IOException {
        return (OV) gpz(185402, Long.valueOf(j));
    }

    @Override // qe.FN
    public Object mnz(int i, Object... objArr) {
        return gpz(i, objArr);
    }

    public ZP vD() throws IOException {
        return (ZP) gpz(25753, new Object[0]);
    }

    @Override // qe.FN
    public void xCU(C0234Kv c0234Kv) throws IOException {
        gpz(61736, c0234Kv);
    }

    public void zD(ZP zp, String str) throws IOException {
        gpz(360505, zp, str);
    }
}
