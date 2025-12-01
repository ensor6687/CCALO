package qe;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.framed.ErrorCode;

/* renamed from: qe.Ew, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0215Ew implements InterfaceC0516zc {
    public final C0504zC KU;
    public final boolean PU;
    public int UU;
    public boolean bU;
    public final C0431tL gU;
    public final InterfaceC0229Jw kU;

    public C0215Ew(InterfaceC0229Jw interfaceC0229Jw, boolean z) {
        this.kU = interfaceC0229Jw;
        this.PU = z;
        C0431tL c0431tL = new C0431tL();
        this.gU = c0431tL;
        this.KU = new C0504zC(c0431tL);
        this.UU = 16384;
    }

    private void UU(int i, long j) throws IOException {
        Uhz(97855, Integer.valueOf(i), Long.valueOf(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v120, types: [int] */
    /* JADX WARN: Type inference failed for: r0v377, types: [int] */
    private Object Uhz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                int iIntValue = ((Integer) objArr[0]).intValue();
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                byte bByteValue = ((Byte) objArr[2]).byteValue();
                byte bByteValue2 = ((Byte) objArr[3]).byteValue();
                if (((Logger) C0302ew.VRz(458354, new Object[0])).isLoggable(Level.FINE)) {
                    C0302ew.iU.fine((String) XC.mGz(128754, false, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Byte.valueOf(bByteValue), Byte.valueOf(bByteValue2)));
                }
                int i2 = this.UU;
                if (iIntValue2 > i2) {
                    Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(iIntValue2)};
                    short sUU = (short) (C0478xe.UU() ^ (-27922));
                    int[] iArr = new int["3@,9.I:1O;R9CD>B|J@J@N?w#\u0006\bH\u001b\u0002\u0004D".length()];
                    Xr xr = new Xr("3@,9.I:1O;R9CD>B|J@J@N?w#\u0006\bH\u001b\u0002\u0004D");
                    int i3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        iArr[i3] = abstractC0283bUUU.kj((((~i3) & sUU) | ((~sUU) & i3)) + abstractC0283bUUU.bj(iHm));
                        i3 = (i3 & 1) + (i3 | 1);
                    }
                    throw ((IllegalArgumentException) C0302ew.VRz(252358, new String(iArr, 0, i3), objArr2));
                }
                if ((-1) - (((-1) - Integer.MIN_VALUE) | ((-1) - iIntValue)) != 0) {
                    Object[] objArr3 = {Integer.valueOf(iIntValue)};
                    int iUU = Bf.UU();
                    throw ((IllegalArgumentException) C0302ew.VRz(252358, C0317gZ.KU("\"\u0014!\u0012\u001e!\u000f\rG\t\u000f\u0019C\u0016\u0007\u0015Y>B\u0010", (short) (((~(-27813)) & iUU) | ((~iUU) & (-27813)))), objArr3));
                }
                InterfaceC0229Jw interfaceC0229Jw = this.kU;
                int i4 = iIntValue2 >>> 16;
                interfaceC0229Jw.DCU((i4 + 255) - (i4 | 255));
                int i5 = iIntValue2 >>> 8;
                interfaceC0229Jw.DCU((i5 + 255) - (i5 | 255));
                interfaceC0229Jw.DCU(iIntValue2 & 255);
                this.kU.DCU(bByteValue & 255);
                this.kU.DCU(bByteValue2 & 255);
                this.kU.QCU(iIntValue & Integer.MAX_VALUE);
                return null;
            case 2:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                int iIntValue3 = ((Integer) objArr[1]).intValue();
                List<C0355kC> list = (List) objArr[2];
                if (this.bU) {
                    int iUU2 = C0478xe.UU();
                    throw new IOException(C0470xS.bU("\u0015\u001f#(\u001b\u001b", (short) ((iUU2 | (-273)) & ((~iUU2) | (~(-273))))));
                }
                this.KU.LWU(list);
                long j = this.gU.UU;
                int iMin = (int) Math.min(this.UU, j);
                long j2 = iMin;
                byte b = j == j2 ? (byte) 4 : (byte) 0;
                if (zBooleanValue) {
                    b = (byte) ((-1) - (((-1) - b) & ((-1) - 1)));
                }
                Xf(iIntValue3, iMin, (byte) 1, b);
                this.kU.LCU(this.gU, j2);
                if (j <= j2) {
                    return null;
                }
                UU(iIntValue3, j - j2);
                return null;
            case 5:
                int iIntValue4 = ((Integer) objArr[0]).intValue();
                long jLongValue = ((Long) objArr[1]).longValue();
                while (jLongValue > 0) {
                    int iMin2 = (int) Math.min(this.UU, jLongValue);
                    long j3 = iMin2;
                    jLongValue -= j3;
                    Xf(iIntValue4, iMin2, (byte) 9, jLongValue == 0 ? (byte) 4 : (byte) 0);
                    this.kU.LCU(this.gU, j3);
                }
                return null;
            case 290:
                int iIntValue5 = ((Integer) objArr[0]).intValue();
                long jLongValue2 = ((Long) objArr[1]).longValue();
                synchronized (this) {
                    if (this.bU) {
                        int iUU3 = Xe.UU();
                        short s = (short) (((~(-2173)) & iUU3) | ((~iUU3) & (-2173)));
                        int[] iArr2 = new int["\u0002\f\u0010\u0015\b\b".length()];
                        Xr xr2 = new Xr("\u0002\f\u0010\u0015\b\b");
                        short s2 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[s2] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s & s2) + (s | s2)));
                            s2 = (s2 & 1) + (s2 | 1);
                        }
                        throw new IOException(new String(iArr2, 0, s2));
                    }
                    if (jLongValue2 == 0 || jLongValue2 > 2147483647L) {
                        int iUU4 = qd.UU();
                        short s3 = (short) ((iUU4 | (-5810)) & ((~iUU4) | (~(-5810))));
                        int iUU5 = qd.UU();
                        short s4 = (short) (((~(-21591)) & iUU5) | ((~iUU5) & (-21591)));
                        int[] iArr3 = new int["\u0019\u0012k9 7Zo\u000e\u00159 _s\t|`-a';MNrz/\u0015TaeB\u0014Jj\u001bK5\b*'@\u0010'||\u0003Pc5/L\u0017pHD\u0016sq|3g\u0002\u0006a\u000f".length()];
                        Xr xr3 = new Xr("\u0019\u0012k9 7Zo\u000e\u00159 _s\t|`-a';MNrz/\u0015TaeB\u0014Jj\u001bK5\b*'@\u0010'||\u0003Pc5/L\u0017pHD\u0016sq|3g\u0002\u0006a\u000f");
                        int i6 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj = abstractC0283bUUU3.bj(iHm3);
                            short s5 = C0495yd.UU[i6 % C0495yd.UU.length];
                            int i7 = i6 * s4;
                            int i8 = s3;
                            while (i8 != 0) {
                                int i9 = i7 ^ i8;
                                i8 = (i7 & i8) << 1;
                                i7 = i9;
                            }
                            iArr3[i6] = abstractC0283bUUU3.kj(iBj - (s5 ^ i7));
                            i6++;
                        }
                        throw ((IllegalArgumentException) C0302ew.VRz(252358, new String(iArr3, 0, i6), new Object[]{Long.valueOf(jLongValue2)}));
                    }
                    Xf(iIntValue5, 4, (byte) 8, (byte) 0);
                    this.kU.QCU((int) jLongValue2);
                    this.kU.flush();
                }
                return null;
            case 385:
                boolean zBooleanValue2 = ((Boolean) objArr[0]).booleanValue();
                boolean zBooleanValue3 = ((Boolean) objArr[1]).booleanValue();
                int iIntValue6 = ((Integer) objArr[2]).intValue();
                ((Integer) objArr[3]).intValue();
                List<C0355kC> list2 = (List) objArr[4];
                synchronized (this) {
                    if (zBooleanValue3) {
                        throw new UnsupportedOperationException();
                    }
                    if (this.bU) {
                        throw new IOException(Lq.xU("g)Z}'k", (short) (GZ.UU() ^ 20409)));
                    }
                    uf(zBooleanValue2, iIntValue6, list2);
                }
                return null;
            case 391:
                C0305fN c0305fN = (C0305fN) objArr[0];
                synchronized (this) {
                    if (this.bU) {
                        int iUU6 = C0478xe.UU();
                        throw new IOException(C0470xS.UU("3=AF99", (short) (((~(-9833)) & iUU6) | ((~iUU6) & (-9833)))));
                    }
                    int i10 = this.UU;
                    int i11 = c0305fN.kU;
                    if ((i11 + 32) - (i11 | 32) != 0) {
                        i10 = c0305fN.gU[5];
                    }
                    this.UU = i10;
                    Xf(0, 0, (byte) 4, (byte) 1);
                    this.kU.flush();
                }
                return null;
            case 418:
                int iIntValue7 = ((Integer) objArr[0]).intValue();
                ErrorCode errorCode = (ErrorCode) objArr[1];
                byte[] bArr = (byte[]) objArr[2];
                synchronized (this) {
                    if (this.bU) {
                        int iUU7 = KK.UU();
                        throw new IOException(C0470xS.kU("~\t\r\u0012\u0005\u0005", (short) (((~(-13348)) & iUU7) | ((~iUU7) & (-13348)))));
                    }
                    if (errorCode.httpCode == -1) {
                        short sUU2 = (short) (qd.UU() ^ (-28151));
                        int iUU8 = qd.UU();
                        short s6 = (short) ((iUU8 | (-477)) & ((~iUU8) | (~(-477))));
                        int[] iArr4 = new int["v\u0003\u0002}\u007fOznn6ozytFqee\u001f;:\u001c(+".length()];
                        Xr xr4 = new Xr("v\u0003\u0002}\u007fOznn6ozytFqee\u001f;:\u001c(+");
                        int i12 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj2 = abstractC0283bUUU4.bj(iHm4);
                            int i13 = sUU2 + i12;
                            while (iBj2 != 0) {
                                int i14 = i13 ^ iBj2;
                                iBj2 = (i13 & iBj2) << 1;
                                i13 = i14;
                            }
                            iArr4[i12] = abstractC0283bUUU4.kj(i13 - s6);
                            i12++;
                        }
                        throw ((IllegalArgumentException) C0302ew.VRz(252358, new String(iArr4, 0, i12), new Object[0]));
                    }
                    int length = bArr.length;
                    Xf(0, (length & 8) + (length | 8), (byte) 7, (byte) 0);
                    this.kU.QCU(iIntValue7);
                    this.kU.QCU(errorCode.httpCode);
                    if (bArr.length > 0) {
                        this.kU.HCU(bArr);
                    }
                    this.kU.flush();
                }
                return null;
            case TypedValues.Cycle.TYPE_WAVE_PERIOD /* 423 */:
                int iIntValue8 = ((Integer) objArr[0]).intValue();
                int iIntValue9 = ((Integer) objArr[1]).intValue();
                List<C0355kC> list3 = (List) objArr[2];
                synchronized (this) {
                    if (this.bU) {
                        int iUU9 = C0478xe.UU();
                        throw new IOException(uq.vU("-57:31", (short) (((~(-20388)) & iUU9) | ((~iUU9) & (-20388)))));
                    }
                    this.KU.LWU(list3);
                    long j4 = this.gU.UU;
                    int i15 = 4;
                    int iMin3 = (int) Math.min(this.UU - 4, j4);
                    long j5 = iMin3;
                    byte b2 = j4 == j5 ? (byte) 4 : (byte) 0;
                    while (i15 != 0) {
                        int i16 = iMin3 ^ i15;
                        i15 = (iMin3 & i15) << 1;
                        iMin3 = i16;
                    }
                    Xf(iIntValue8, iMin3, (byte) 5, b2);
                    this.kU.QCU(iIntValue9 & Integer.MAX_VALUE);
                    this.kU.LCU(this.gU, j5);
                    if (j4 > j5) {
                        UU(iIntValue8, j4 - j5);
                    }
                }
                return null;
            case 431:
                int iIntValue10 = ((Integer) objArr[0]).intValue();
                List<C0355kC> list4 = (List) objArr[1];
                synchronized (this) {
                    if (this.bU) {
                        int iUU10 = ZK.UU();
                        short s7 = (short) ((iUU10 | 12574) & ((~iUU10) | (~12574)));
                        int iUU11 = ZK.UU();
                        short s8 = (short) ((iUU11 | 4733) & ((~iUU11) | (~4733)));
                        int[] iArr5 = new int["6>@C42".length()];
                        Xr xr5 = new Xr("6>@C42");
                        int i17 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj3 = s7 + i17 + abstractC0283bUUU5.bj(iHm5);
                            int i18 = s8;
                            while (i18 != 0) {
                                int i19 = iBj3 ^ i18;
                                i18 = (iBj3 & i18) << 1;
                                iBj3 = i19;
                            }
                            iArr5[i17] = abstractC0283bUUU5.kj(iBj3);
                            i17++;
                        }
                        throw new IOException(new String(iArr5, 0, i17));
                    }
                    uf(false, iIntValue10, list4);
                }
                return null;
            case 433:
                int iIntValue11 = ((Integer) objArr[0]).intValue();
                ErrorCode errorCode2 = (ErrorCode) objArr[1];
                synchronized (this) {
                    if (this.bU) {
                        int iUU12 = C0333iU.UU();
                        short s9 = (short) (((~29713) & iUU12) | ((~iUU12) & 29713));
                        int iUU13 = C0333iU.UU();
                        throw new IOException(LK.qU("i\b\u001a56L", s9, (short) ((iUU13 | 19338) & ((~iUU13) | (~19338)))));
                    }
                    if (errorCode2.httpCode == -1) {
                        throw new IllegalArgumentException();
                    }
                    Xf(iIntValue11, 4, (byte) 3, (byte) 0);
                    this.kU.QCU(errorCode2.httpCode);
                    this.kU.flush();
                }
                return null;
            case 844:
                synchronized (this) {
                    this.bU = true;
                    this.kU.close();
                }
                return null;
            case 1151:
                C0305fN c0305fN2 = (C0305fN) objArr[0];
                synchronized (this) {
                    if (this.bU) {
                        short sUU3 = (short) (ZK.UU() ^ 7479);
                        int iUU14 = ZK.UU();
                        short s10 = (short) (((~28176) & iUU14) | ((~iUU14) & 28176));
                        int[] iArr6 = new int["6@DI<<".length()];
                        Xr xr6 = new Xr("6@DI<<");
                        int i20 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            iArr6[i20] = abstractC0283bUUU6.kj((abstractC0283bUUU6.bj(iHm6) - ((sUU3 & i20) + (sUU3 | i20))) - s10);
                            i20++;
                        }
                        throw new IOException(new String(iArr6, 0, i20));
                    }
                    int i21 = 0;
                    Xf(0, ((Integer) c0305fN2.mnz(381116, new Object[0])).intValue() * 6, (byte) 4, (byte) 0);
                    while (i21 < 10) {
                        if (((Boolean) c0305fN2.mnz(20613, Integer.valueOf(i21))).booleanValue()) {
                            this.kU.XCU(i21 == 4 ? 3 : i21 == 7 ? 4 : i21);
                            this.kU.QCU(c0305fN2.gU[i21]);
                        }
                        int i22 = 1;
                        while (i22 != 0) {
                            int i23 = i21 ^ i22;
                            i22 = (i21 & i22) << 1;
                            i21 = i23;
                        }
                    }
                    this.kU.flush();
                }
                return null;
            case 1317:
                synchronized (this) {
                    if (this.bU) {
                        short sUU4 = (short) (GZ.UU() ^ 21980);
                        int[] iArr7 = new int["\r\u0015\u0017\u001a\u000b\t".length()];
                        Xr xr7 = new Xr("\r\u0015\u0017\u001a\u000b\t");
                        int i24 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            int iBj4 = abstractC0283bUUU7.bj(iHm7);
                            int i25 = sUU4 + i24;
                            while (iBj4 != 0) {
                                int i26 = i25 ^ iBj4;
                                iBj4 = (i25 & iBj4) << 1;
                                i25 = i26;
                            }
                            iArr7[i24] = abstractC0283bUUU7.kj(i25);
                            i24++;
                        }
                        throw new IOException(new String(iArr7, 0, i24));
                    }
                    this.kU.flush();
                }
                return null;
            case 1343:
                boolean zBooleanValue4 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue12 = ((Integer) objArr[1]).intValue();
                List<C0355kC> list5 = (List) objArr[2];
                synchronized (this) {
                    if (this.bU) {
                        int iUU15 = Bf.UU();
                        throw new IOException(QS.PU("9ACF75", (short) (((~(-16757)) & iUU15) | ((~iUU15) & (-16757)))));
                    }
                    uf(zBooleanValue4, iIntValue12, list5);
                }
                return null;
            case 2470:
                boolean zBooleanValue5 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue13 = ((Integer) objArr[1]).intValue();
                C0431tL c0431tL = (C0431tL) objArr[2];
                int iIntValue14 = ((Integer) objArr[3]).intValue();
                synchronized (this) {
                    if (this.bU) {
                        int iUU16 = C0333iU.UU();
                        throw new IOException(C0520zr.VU("4\u0010^ML\u0016", (short) ((iUU16 | 26305) & ((~iUU16) | (~26305)))));
                    }
                    Xf(iIntValue13, iIntValue14, (byte) 0, zBooleanValue5 ? (byte) 1 : (byte) 0);
                    if (iIntValue14 > 0) {
                        this.kU.LCU(c0431tL, iIntValue14);
                    }
                }
                return null;
            case 4251:
                synchronized (this) {
                    if (!this.bU) {
                        if (!this.PU) {
                            return null;
                        }
                        if (((Logger) C0302ew.VRz(458354, new Object[0])).isLoggable(Level.FINE)) {
                            C0302ew.iU.fine(String.format(ServiceConnectionC0361kT.XU("'(\u000b/<<=54F<CC\u0016\u001ck", (short) (Xe.UU() ^ (-3203)), (short) (Xe.UU() ^ (-26011))), C0302ew.Ue.hex()));
                        }
                        this.kU.HCU(C0302ew.Ue.toByteArray());
                        this.kU.flush();
                        return null;
                    }
                    int iUU17 = GZ.UU();
                    short s11 = (short) ((iUU17 | 11174) & ((~iUU17) | (~11174)));
                    short sUU5 = (short) (GZ.UU() ^ 20154);
                    int[] iArr8 = new int["1\u0005N\u0015\u0017X".length()];
                    Xr xr8 = new Xr("1\u0005N\u0015\u0017X");
                    short s12 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        int iBj5 = abstractC0283bUUU8.bj(iHm8);
                        int i27 = s12 * sUU5;
                        int i28 = (i27 | s11) & ((~i27) | (~s11));
                        iArr8[s12] = abstractC0283bUUU8.kj((i28 & iBj5) + (i28 | iBj5));
                        s12 = (s12 & 1) + (s12 | 1);
                    }
                    throw new IOException(new String(iArr8, 0, s12));
                }
            case 4911:
                return Integer.valueOf(this.UU);
            case 4998:
                boolean zBooleanValue6 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue15 = ((Integer) objArr[1]).intValue();
                int iIntValue16 = ((Integer) objArr[2]).intValue();
                synchronized (this) {
                    if (this.bU) {
                        short sUU6 = (short) (C0333iU.UU() ^ 29654);
                        int iUU18 = C0333iU.UU();
                        throw new IOException(XW.jU("\\|\"Y`I", sUU6, (short) (((~17066) & iUU18) | ((~iUU18) & 17066))));
                    }
                    Xf(0, 8, (byte) 6, zBooleanValue6 ? (byte) 1 : (byte) 0);
                    this.kU.QCU(iIntValue15);
                    this.kU.QCU(iIntValue16);
                    this.kU.flush();
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object shz(int r4, java.lang.Object... r5) {
        /*
            r2 = 0
            r1 = -430309761(0xffffffffe659fe7f, float:-2.5736204E23)
            int r0 = qe.Xe.UU()
            r1 = r1 ^ r0
            int r4 = r4 % r1
            switch(r4) {
                case 4: goto Le;
                default: goto Ld;
            }
        Ld:
            return r2
        Le:
            r0 = 0
            r5 = r5[r0]
            qe.Kv r5 = (qe.C0234Kv) r5
            java.lang.String r2 = "fT)q\u0014-\u001e\u0004=]^AO]tE\u0015"
            r1 = -17347(0xffffffffffffbc3d, float:NaN)
            int r0 = qe.C0478xe.UU()
            r0 = r0 ^ r1
            short r0 = (short) r0
            java.lang.String r2 = qe.Lq.xU(r2, r0)
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r2
            r0 = 283252(0x45274, float:3.9692E-40)
            java.lang.Object r0 = r5.mnz(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L5b
            java.lang.String r4 = "T\u0004F^P/}\u0010~j.]m"
            r3 = -22962(0xffffffffffffa64e, float:NaN)
            r2 = -20864(0xffffffffffffae80, float:NaN)
            int r0 = qe.C0478xe.UU()
            int r1 = ~r3
            r1 = r1 & r0
            int r0 = ~r0
            r0 = r0 & r3
            r1 = r1 | r0
            short r1 = (short) r1
            int r0 = qe.C0478xe.UU()
            r0 = r0 ^ r2
            short r0 = (short) r0
            java.lang.String r2 = qe.LX.pU(r4, r1, r0)
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r2
            r0 = 2
            java.lang.Object r0 = r5.mnz(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L61
        L5b:
            r0 = 1
        L5c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L63
        L61:
            r0 = 0
            goto L5c
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0215Ew.shz(int, java.lang.Object[]):java.lang.Object");
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void CCU(int i, long j) throws IOException {
        Uhz(226890, Integer.valueOf(i), Long.valueOf(j));
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void KCU(boolean z, boolean z2, int i, int i2, List<C0355kC> list) throws IOException {
        Uhz(15835, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i), Integer.valueOf(i2), list);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void MPU(C0305fN c0305fN) throws IOException {
        Uhz(422691, c0305fN);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void TvU(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        Uhz(57068, Integer.valueOf(i), errorCode, bArr);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void VcU(int i, int i2, List<C0355kC> list) throws IOException {
        Uhz(82823, Integer.valueOf(i), Integer.valueOf(i2), list);
    }

    void Xf(int i, int i2, byte b, byte b2) throws IOException {
        Uhz(200851, Integer.valueOf(i), Integer.valueOf(i2), Byte.valueOf(b), Byte.valueOf(b2));
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void XvU(int i, List<C0355kC> list) throws IOException {
        Uhz(438181, Integer.valueOf(i), list);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void YcU(int i, ErrorCode errorCode) throws IOException {
        Uhz(211583, Integer.valueOf(i), errorCode);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        Uhz(253194, new Object[0]);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void eCU(C0305fN c0305fN) throws IOException {
        Uhz(212301, c0305fN);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void flush() throws IOException {
        Uhz(284567, new Object[0]);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void gCU(boolean z, int i, List<C0355kC> list) throws IOException {
        Uhz(423643, Boolean.valueOf(z), Integer.valueOf(i), list);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void gvU(boolean z, int i, C0431tL c0431tL, int i2) throws IOException {
        Uhz(491720, Boolean.valueOf(z), Integer.valueOf(i), c0431tL, Integer.valueOf(i2));
    }

    @Override // qe.InterfaceC0516zc
    public Object mnz(int i, Object... objArr) {
        return Uhz(i, objArr);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void rvU() throws IOException {
        Uhz(127851, new Object[0]);
    }

    void uf(boolean z, int i, List<C0355kC> list) throws IOException {
        Uhz(350202, Boolean.valueOf(z), Integer.valueOf(i), list);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void vcU(boolean z, int i, int i2) throws IOException {
        Uhz(293398, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }
}
