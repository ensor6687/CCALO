package qe;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import java.io.IOException;
import java.util.List;
import java.util.zip.Deflater;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.framed.ErrorCode;
import okio.ByteString;

/* renamed from: qe.gw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0321gw implements InterfaceC0516zc {
    public final boolean KU;
    public boolean UU;
    public final InterfaceC0229Jw bU;
    public final C0431tL gU;
    public final InterfaceC0229Jw kU;

    public C0321gw(InterfaceC0229Jw interfaceC0229Jw, boolean z) {
        this.kU = interfaceC0229Jw;
        this.KU = z;
        Deflater deflater = new Deflater();
        deflater.setDictionary(C0247Pw.BU);
        C0431tL c0431tL = new C0431tL();
        this.gU = c0431tL;
        this.bU = HV.bU(new C0226Iw((InterfaceC0372lV) c0431tL, deflater));
    }

    private void UU(List<C0355kC> list) throws IOException {
        jRz(484102, list);
    }

    public static Object aRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                TrustManager[] trustManagerArr = (TrustManager[]) objArr[0];
                int length = trustManagerArr.length;
                for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
                    TrustManager trustManager = trustManagerArr[i2];
                    if (trustManager instanceof X509TrustManager) {
                        return (X509TrustManager) trustManager;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v301, types: [int] */
    /* JADX WARN: Type inference failed for: r0v315, types: [int] */
    private Object jRz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                List list = (List) objArr[0];
                this.bU.QCU(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2 = (i2 & 1) + (i2 | 1)) {
                    ByteString byteString = ((C0355kC) list.get(i2)).bU;
                    this.bU.QCU(byteString.size());
                    this.bU.NCU(byteString);
                    ByteString byteString2 = ((C0355kC) list.get(i2)).kU;
                    this.bU.QCU(byteString2.size());
                    this.bU.NCU(byteString2);
                }
                this.bU.flush();
                return null;
            case 290:
                int iIntValue = ((Integer) objArr[0]).intValue();
                long jLongValue = ((Long) objArr[1]).longValue();
                short sUU = (short) (GZ.UU() ^ 22860);
                int[] iArr = new int["J=C:FO,CE1\u0016<2B6?(29e4=<>Z\u001e\"]!%59XYc\u0016(\u0018ZhO\f\u001df&VWXIJKL!\b".length()];
                Xr xr = new Xr("J=C:FO,CE1\u0016<2B6?(29e4=<>Z\u001e\"]!%59XYc\u0016(\u0018ZhO\f\u001df&VWXIJKL!\b");
                short s = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s] = abstractC0283bUUU.kj(((sUU | s) & ((~sUU) | (~s))) + abstractC0283bUUU.bj(iHm));
                    int i3 = 1;
                    while (i3 != 0) {
                        int i4 = s ^ i3;
                        i3 = (s & i3) << 1;
                        s = i4 == true ? 1 : 0;
                    }
                }
                String str = new String(iArr, 0, s);
                synchronized (this) {
                    if (this.UU) {
                        short sUU2 = (short) (Xe.UU() ^ (-29622));
                        short sUU3 = (short) (Xe.UU() ^ (-14477));
                        int[] iArr2 = new int["W_adUS".length()];
                        Xr xr2 = new Xr("W_adUS");
                        int i5 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            short s2 = sUU2;
                            int i6 = i5;
                            while (i6 != 0) {
                                int i7 = s2 ^ i6;
                                i6 = (s2 & i6) << 1;
                                s2 = i7 == true ? 1 : 0;
                            }
                            iArr2[i5] = abstractC0283bUUU2.kj((s2 + iBj) - sUU3);
                            i5++;
                        }
                        throw new IOException(new String(iArr2, 0, i5));
                    }
                    if (jLongValue == 0 || jLongValue > 2147483647L) {
                        throw new IllegalArgumentException(str + jLongValue);
                    }
                    this.kU.QCU(-2147287031);
                    this.kU.QCU(8);
                    this.kU.QCU(iIntValue);
                    this.kU.QCU((int) jLongValue);
                    this.kU.flush();
                }
                return null;
            case 385:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                boolean zBooleanValue2 = ((Boolean) objArr[1]).booleanValue();
                int iIntValue2 = ((Integer) objArr[2]).intValue();
                int iIntValue3 = ((Integer) objArr[3]).intValue();
                List<C0355kC> list2 = (List) objArr[4];
                synchronized (this) {
                    if (this.UU) {
                        int iUU = qd.UU();
                        short s3 = (short) (((~(-27380)) & iUU) | ((~iUU) & (-27380)));
                        int[] iArr3 = new int["S[]`QO".length()];
                        Xr xr3 = new Xr("S[]`QO");
                        int i8 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            int i9 = s3 + s3;
                            int i10 = i8;
                            while (i10 != 0) {
                                int i11 = i9 ^ i10;
                                i10 = (i9 & i10) << 1;
                                i9 = i11;
                            }
                            iArr3[i8] = abstractC0283bUUU3.kj(i9 + iBj2);
                            i8++;
                        }
                        throw new IOException(new String(iArr3, 0, i8));
                    }
                    UU(list2);
                    long j = this.gU.UU;
                    int i12 = (int) ((j & 10) + (j | 10));
                    int i13 = (-1) - (((-1) - (zBooleanValue ? 1 : 0)) & ((-1) - (zBooleanValue2 ? 2 : 0)));
                    this.kU.QCU(-2147287039);
                    this.kU.QCU((-1) - (((-1) - (((-1) - (((-1) - i13) | ((-1) - 255))) << 24)) & ((-1) - (i12 & ViewCompat.MEASURED_SIZE_MASK))));
                    this.kU.QCU((iIntValue2 + Integer.MAX_VALUE) - (iIntValue2 | Integer.MAX_VALUE));
                    this.kU.QCU((-1) - (((-1) - Integer.MAX_VALUE) | ((-1) - iIntValue3)));
                    this.kU.XCU(0);
                    this.kU.SCU(this.gU);
                    this.kU.flush();
                }
                return null;
            case 391:
                return null;
            case 418:
                int iIntValue4 = ((Integer) objArr[0]).intValue();
                ErrorCode errorCode = (ErrorCode) objArr[1];
                synchronized (this) {
                    if (this.UU) {
                        int iUU2 = KK.UU();
                        short s4 = (short) ((iUU2 | (-4692)) & ((~iUU2) | (~(-4692))));
                        int[] iArr4 = new int["\u001aRC'i6".length()];
                        Xr xr4 = new Xr("\u001aRC'i6");
                        int i14 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj3 = abstractC0283bUUU4.bj(iHm4);
                            short s5 = C0495yd.UU[i14 % C0495yd.UU.length];
                            short s6 = s4;
                            int i15 = s4;
                            while (i15 != 0) {
                                int i16 = s6 ^ i15;
                                i15 = (s6 & i15) << 1;
                                s6 = i16 == true ? 1 : 0;
                            }
                            int i17 = i14;
                            while (i17 != 0) {
                                int i18 = s6 ^ i17;
                                i17 = (s6 & i17) << 1;
                                s6 = i18 == true ? 1 : 0;
                            }
                            iArr4[i14] = abstractC0283bUUU4.kj((s5 ^ s6) + iBj3);
                            int i19 = 1;
                            while (i19 != 0) {
                                int i20 = i14 ^ i19;
                                i19 = (i14 & i19) << 1;
                                i14 = i20;
                            }
                        }
                        throw new IOException(new String(iArr4, 0, i14));
                    }
                    if (errorCode.spdyGoAwayCode == -1) {
                        int iUU3 = GZ.UU();
                        throw new IllegalArgumentException(QS.PU("s\u007f~z|Lwkk3wsfzGn?t]t=h\\\\\u001621\u0013\u001f\"", (short) ((iUU3 | 1789) & ((~iUU3) | (~1789)))));
                    }
                    this.kU.QCU(-2147287033);
                    this.kU.QCU(8);
                    this.kU.QCU(iIntValue4);
                    this.kU.QCU(errorCode.spdyGoAwayCode);
                    this.kU.flush();
                }
                return null;
            case TypedValues.Cycle.TYPE_WAVE_PERIOD /* 423 */:
                ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).intValue();
                return null;
            case 431:
                int iIntValue5 = ((Integer) objArr[0]).intValue();
                List<C0355kC> list3 = (List) objArr[1];
                synchronized (this) {
                    if (this.UU) {
                        int iUU4 = GZ.UU();
                        throw new IOException(LX.pU("jCc\u0019\u0010G", (short) ((iUU4 | 13273) & ((~iUU4) | (~13273))), (short) (GZ.UU() ^ 9209)));
                    }
                    UU(list3);
                    long j2 = this.gU.UU;
                    int i21 = (int) ((j2 & 4) + (j2 | 4));
                    this.kU.QCU(-2147287032);
                    this.kU.QCU((i21 + ViewCompat.MEASURED_SIZE_MASK) - (i21 | ViewCompat.MEASURED_SIZE_MASK));
                    this.kU.QCU((iIntValue5 + Integer.MAX_VALUE) - (iIntValue5 | Integer.MAX_VALUE));
                    this.kU.SCU(this.gU);
                }
                return null;
            case 433:
                int iIntValue6 = ((Integer) objArr[0]).intValue();
                ErrorCode errorCode2 = (ErrorCode) objArr[1];
                synchronized (this) {
                    if (this.UU) {
                        short sUU4 = (short) (C0333iU.UU() ^ 32312);
                        int iUU5 = C0333iU.UU();
                        throw new IOException(TL.JU("z\rcoEM", sUU4, (short) ((iUU5 | 1502) & ((~iUU5) | (~1502)))));
                    }
                    if (errorCode2.spdyRstCode == -1) {
                        throw new IllegalArgumentException();
                    }
                    this.kU.QCU(-2147287037);
                    this.kU.QCU(8);
                    this.kU.QCU((iIntValue6 + Integer.MAX_VALUE) - (iIntValue6 | Integer.MAX_VALUE));
                    this.kU.QCU(errorCode2.spdyRstCode);
                    this.kU.flush();
                }
                return null;
            case 844:
                synchronized (this) {
                    this.UU = true;
                    C0269Yv.iU(this.kU, this.bU);
                }
                return null;
            case 1151:
                C0305fN c0305fN = (C0305fN) objArr[0];
                synchronized (this) {
                    if (this.UU) {
                        int iUU6 = GZ.UU();
                        short s7 = (short) ((iUU6 | 11118) & ((~iUU6) | (~11118)));
                        int[] iArr5 = new int["L'6d5n".length()];
                        Xr xr5 = new Xr("L'6d5n");
                        int i22 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            iArr5[i22] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (C0495yd.UU[i22 % C0495yd.UU.length] ^ ((s7 & i22) + (s7 | i22))));
                            i22++;
                        }
                        throw new IOException(new String(iArr5, 0, i22));
                    }
                    int iIntValue7 = ((Integer) c0305fN.mnz(339916, new Object[0])).intValue();
                    int i23 = iIntValue7 * 8;
                    int i24 = 4;
                    while (i24 != 0) {
                        int i25 = i23 ^ i24;
                        i24 = (i23 & i24) << 1;
                        i23 = i25;
                    }
                    this.kU.QCU(-2147287036);
                    this.kU.QCU((-1) - (((-1) - i23) | ((-1) - ViewCompat.MEASURED_SIZE_MASK)));
                    this.kU.QCU(iIntValue7);
                    int i26 = 0;
                    while (i26 <= 10) {
                        if (((Boolean) c0305fN.mnz(56663, Integer.valueOf(i26))).booleanValue()) {
                            this.kU.QCU((-1) - (((-1) - (((-1) - (((-1) - ((Integer) c0305fN.mnz(417151, Integer.valueOf(i26))).intValue()) | ((-1) - 255))) << 24)) & ((-1) - (i26 & ViewCompat.MEASURED_SIZE_MASK))));
                            this.kU.QCU(c0305fN.gU[i26]);
                        }
                        int i27 = 1;
                        while (i27 != 0) {
                            int i28 = i26 ^ i27;
                            i27 = (i26 & i27) << 1;
                            i26 = i28;
                        }
                    }
                    this.kU.flush();
                }
                return null;
            case 1317:
                synchronized (this) {
                    if (this.UU) {
                        short sUU5 = (short) (GZ.UU() ^ 4664);
                        short sUU6 = (short) (GZ.UU() ^ 24408);
                        int[] iArr6 = new int["\u0006\u0010\u0014\u0019\f\f".length()];
                        Xr xr6 = new Xr("\u0006\u0010\u0014\u0019\f\f");
                        int i29 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj4 = abstractC0283bUUU6.bj(iHm6);
                            short s8 = sUU5;
                            int i30 = i29;
                            while (i30 != 0) {
                                int i31 = s8 ^ i30;
                                i30 = (s8 & i30) << 1;
                                s8 = i31 == true ? 1 : 0;
                            }
                            iArr6[i29] = abstractC0283bUUU6.kj((iBj4 - s8) - sUU6);
                            i29 = (i29 & 1) + (i29 | 1);
                        }
                        throw new IOException(new String(iArr6, 0, i29));
                    }
                    this.kU.flush();
                }
                return null;
            case 1343:
                boolean zBooleanValue3 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue8 = ((Integer) objArr[1]).intValue();
                List<C0355kC> list4 = (List) objArr[2];
                synchronized (this) {
                    if (this.UU) {
                        int iUU7 = KK.UU();
                        throw new IOException(ServiceConnectionC0361kT.gU("\u0010\u0018\u001a\u001d\u000e\f", (short) ((iUU7 | (-27007)) & ((~iUU7) | (~(-27007))))));
                    }
                    UU(list4);
                    long j3 = this.gU.UU;
                    int i32 = (int) ((j3 & 4) + (j3 | 4));
                    this.kU.QCU(-2147287038);
                    this.kU.QCU((-1) - (((-1) - (((-1) - (((-1) - (zBooleanValue3 ? 1 : 0)) | ((-1) - 255))) << 24)) & ((-1) - ((i32 + ViewCompat.MEASURED_SIZE_MASK) - (i32 | ViewCompat.MEASURED_SIZE_MASK)))));
                    this.kU.QCU((iIntValue8 + Integer.MAX_VALUE) - (iIntValue8 | Integer.MAX_VALUE));
                    this.kU.SCU(this.gU);
                    this.kU.flush();
                }
                return null;
            case 2470:
                boolean zBooleanValue4 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue9 = ((Integer) objArr[1]).intValue();
                C0431tL c0431tL = (C0431tL) objArr[2];
                int iIntValue10 = ((Integer) objArr[3]).intValue();
                synchronized (this) {
                    if (this.UU) {
                        int iUU8 = qd.UU();
                        short s9 = (short) ((iUU8 | (-15920)) & ((~iUU8) | (~(-15920))));
                        int iUU9 = qd.UU();
                        short s10 = (short) (((~(-10528)) & iUU9) | ((~iUU9) & (-10528)));
                        int[] iArr7 = new int["MK\u001fx4\t".length()];
                        Xr xr7 = new Xr("MK\u001fx4\t");
                        short s11 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            int iBj5 = abstractC0283bUUU7.bj(iHm7);
                            int i33 = s11 * s10;
                            iArr7[s11] = abstractC0283bUUU7.kj(iBj5 - ((i33 | s9) & ((~i33) | (~s9))));
                            s11 = (s11 & 1) + (s11 | 1);
                        }
                        throw new IOException(new String(iArr7, 0, s11));
                    }
                    long j4 = iIntValue10;
                    if (j4 > 16777215) {
                        int iUU10 = C0333iU.UU();
                        short s12 = (short) (((~21767) & iUU10) | ((~iUU10) & 21767));
                        int[] iArr8 = new int["x\u0004q|{\u0015\t\u0003y\tth\u0001tqK0#9_:/?)Z#,Wos\n%tK0".length()];
                        Xr xr8 = new Xr("x\u0004q|{\u0015\t\u0003y\tth\u0001tqK0#9_:/?)Z#,Wos\n%tK0");
                        short s13 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            iArr8[s13] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - (s12 ^ s13));
                            s13 = (s13 & 1) + (s13 | 1);
                        }
                        throw new IllegalArgumentException(new String(iArr8, 0, s13) + iIntValue10);
                    }
                    this.kU.QCU(iIntValue9 & Integer.MAX_VALUE);
                    InterfaceC0229Jw interfaceC0229Jw = this.kU;
                    int i34 = (((zBooleanValue4 ? 1 : 0) + 255) - ((zBooleanValue4 ? 1 : 0) | 255)) << 24;
                    int i35 = (ViewCompat.MEASURED_SIZE_MASK + iIntValue10) - (16777215 | iIntValue10);
                    interfaceC0229Jw.QCU((i34 + i35) - (i34 & i35));
                    if (iIntValue10 > 0) {
                        this.kU.LCU(c0431tL, j4);
                    }
                }
                return null;
            case 4251:
                synchronized (this) {
                }
                return null;
            case 4911:
                return 16383;
            case 4998:
                boolean zBooleanValue5 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue11 = ((Integer) objArr[1]).intValue();
                ((Integer) objArr[2]).intValue();
                synchronized (this) {
                    if (this.UU) {
                        int iUU11 = Xe.UU();
                        short s14 = (short) (((~(-8404)) & iUU11) | ((~iUU11) & (-8404)));
                        int iUU12 = Xe.UU();
                        short s15 = (short) (((~(-4501)) & iUU12) | ((~iUU12) & (-4501)));
                        int[] iArr9 = new int["\n\u0014\u0018\u001d\u0010\u0010".length()];
                        Xr xr9 = new Xr("\n\u0014\u0018\u001d\u0010\u0010");
                        int i36 = 0;
                        while (xr9.zm()) {
                            int iHm9 = xr9.hm();
                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                            int iBj6 = abstractC0283bUUU9.bj(iHm9);
                            short s16 = s14;
                            int i37 = i36;
                            while (i37 != 0) {
                                int i38 = s16 ^ i37;
                                i37 = (s16 & i37) << 1;
                                s16 = i38 == true ? 1 : 0;
                            }
                            int i39 = iBj6 - s16;
                            int i40 = s15;
                            while (i40 != 0) {
                                int i41 = i39 ^ i40;
                                i40 = (i39 & i40) << 1;
                                i39 = i41;
                            }
                            iArr9[i36] = abstractC0283bUUU9.kj(i39);
                            i36++;
                        }
                        throw new IOException(new String(iArr9, 0, i36));
                    }
                    if (zBooleanValue5 != (this.KU != ((-1) - (((-1) - iIntValue11) | ((-1) - 1)) == 1))) {
                        int iUU13 = Xe.UU();
                        throw new IllegalArgumentException(C0470xS.UU("\by\u0013\u0007\u000b}\u0002>@]A\u0015\t\u0015\u0012 ", (short) (((~(-28479)) & iUU13) | ((~iUU13) & (-28479)))));
                    }
                    this.kU.QCU(-2147287034);
                    this.kU.QCU(4);
                    this.kU.QCU(iIntValue11);
                    this.kU.flush();
                }
                return null;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void CCU(int i, long j) throws IOException {
        jRz(386540, Integer.valueOf(i), Long.valueOf(j));
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void KCU(boolean z, boolean z2, int i, int i2, List<C0355kC> list) throws IOException {
        jRz(118835, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i), Integer.valueOf(i2), list);
    }

    @Override // qe.InterfaceC0516zc
    public void MPU(C0305fN c0305fN) throws IOException {
        jRz(386641, c0305fN);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void TvU(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        jRz(412418, Integer.valueOf(i), errorCode, bArr);
    }

    @Override // qe.InterfaceC0516zc
    public void VcU(int i, int i2, List<C0355kC> list) throws IOException {
        jRz(448473, Integer.valueOf(i), Integer.valueOf(i2), list);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void XvU(int i, List<C0355kC> list) throws IOException {
        jRz(196131, Integer.valueOf(i), list);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void YcU(int i, ErrorCode errorCode) throws IOException {
        jRz(293983, Integer.valueOf(i), errorCode);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        jRz(490094, new Object[0]);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void eCU(C0305fN c0305fN) throws IOException {
        jRz(243201, c0305fN);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void flush() throws IOException {
        jRz(186717, new Object[0]);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void gCU(boolean z, int i, List<C0355kC> list) throws IOException {
        jRz(392743, Boolean.valueOf(z), Integer.valueOf(i), list);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void gvU(boolean z, int i, C0431tL c0431tL, int i2) throws IOException {
        jRz(177570, Boolean.valueOf(z), Integer.valueOf(i), c0431tL, Integer.valueOf(i2));
    }

    @Override // qe.InterfaceC0516zc
    public Object mnz(int i, Object... objArr) {
        return jRz(i, objArr);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void rvU() throws IOException {
        jRz(138151, new Object[0]);
    }

    @Override // qe.InterfaceC0516zc
    public synchronized void vcU(boolean z, int i, int i2) throws IOException {
        jRz(247048, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }
}
