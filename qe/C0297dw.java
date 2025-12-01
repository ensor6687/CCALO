package qe;

import androidx.core.view.ViewCompat;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.internal.framed.ErrorCode;
import okhttp3.internal.framed.HeadersMode;
import okio.ByteString;

/* renamed from: qe.dw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0297dw implements InterfaceC0231Kc {
    public final C0282bN UU;
    public final InterfaceC0353jw bU;
    public final boolean kU;

    public C0297dw(InterfaceC0353jw interfaceC0353jw, boolean z) {
        this.bU = interfaceC0353jw;
        this.UU = new C0282bN(interfaceC0353jw);
        this.kU = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object pRz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 406:
                return null;
            case 434:
                InterfaceC0364kc interfaceC0364kc = (InterfaceC0364kc) objArr[0];
                try {
                    int i2 = this.bU.readInt();
                    int i3 = this.bU.readInt();
                    byte b = (Integer.MIN_VALUE + i2) - (Integer.MIN_VALUE | i2) != 0;
                    int i4 = ((ViewCompat.MEASURED_STATE_MASK + i3) - ((-16777216) | i3)) >>> 24;
                    int i5 = i3 & ViewCompat.MEASURED_SIZE_MASK;
                    if (b == true) {
                        int i6 = ((2147418112 + i2) - (2147418112 | i2)) >>> 16;
                        int i7 = (i2 + 65535) - (i2 | 65535);
                        if (i6 != 3) {
                            int iUU = KK.UU();
                            throw new ProtocolException(C0520zr.VU("\u000bQj\t\u0016? Gm;\u001eQ\nc", (short) ((iUU | (-13782)) & ((~iUU) | (~(-13782))))) + i6);
                        }
                        switch (i7) {
                            case 1:
                                int i8 = this.bU.readInt() & Integer.MAX_VALUE;
                                int i9 = this.bU.readInt() & Integer.MAX_VALUE;
                                this.bU.readShort();
                                interfaceC0364kc.uvU((-1) - (((-1) - i4) | ((-1) - 2)) != 0, (1 & i4) != 0, i8, i9, this.UU.Uj(i5 - 10), HeadersMode.SPDY_SYN_STREAM);
                                z = true;
                                break;
                            case 2:
                                interfaceC0364kc.uvU(false, (i4 & 1) != 0, (-1) - (((-1) - this.bU.readInt()) | ((-1) - Integer.MAX_VALUE)), -1, this.UU.Uj(i5 - 4), HeadersMode.SPDY_REPLY);
                                z = true;
                                break;
                            case 3:
                                if (i5 != 8) {
                                    Object[] objArr2 = {Integer.valueOf(i5)};
                                    int iUU2 = ZK.UU();
                                    throw ((IOException) Rq.gwz(211152, C0300eb.QU("\r\u0013\u0007|\u001c\u0010\u000e\u0010 \u0015\u0013\u0012\n\u0007\u0010c5/5/A6\u0005ku6np\u0012u\u000b", (short) ((iUU2 | 27792) & ((~iUU2) | (~27792)))), objArr2));
                                }
                                int i10 = this.bU.readInt() & Integer.MAX_VALUE;
                                int i11 = this.bU.readInt();
                                ErrorCode errorCodeFromSpdy3Rst = ErrorCode.fromSpdy3Rst(i11);
                                if (errorCodeFromSpdy3Rst == null) {
                                    Object[] objArr3 = {Integer.valueOf(i11)};
                                    int iUU3 = Bf.UU();
                                    short s = (short) (((~(-31989)) & iUU3) | ((~iUU3) & (-31989)));
                                    int[] iArr = new int["bf\\Pi[[[eXXUGBM\u001fskasj^[k[Y\u0014Xdc_a\u000eP[OO#\b\fJ".length()];
                                    Xr xr = new Xr("bf\\Pi[[[eXXUGBM\u001fskasj^[k[Y\u0014Xdc_a\u000eP[OO#\b\fJ");
                                    int i12 = 0;
                                    while (xr.zm()) {
                                        int iHm = xr.hm();
                                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                        int iBj = abstractC0283bUUU.bj(iHm);
                                        int i13 = s + s;
                                        int i14 = i12;
                                        while (i14 != 0) {
                                            int i15 = i13 ^ i14;
                                            i14 = (i13 & i14) << 1;
                                            i13 = i15;
                                        }
                                        iArr[i12] = abstractC0283bUUU.kj((i13 & iBj) + (i13 | iBj));
                                        int i16 = 1;
                                        while (i16 != 0) {
                                            int i17 = i12 ^ i16;
                                            i16 = (i12 & i16) << 1;
                                            i12 = i17;
                                        }
                                    }
                                    throw ((IOException) Rq.gwz(211152, new String(iArr, 0, i12), objArr3));
                                }
                                interfaceC0364kc.YcU(i10, errorCodeFromSpdy3Rst);
                                z = true;
                                break;
                            case 4:
                                int i18 = this.bU.readInt();
                                int i19 = i18 * 8;
                                if (i5 != (i19 & 4) + (i19 | 4)) {
                                    Object[] objArr4 = {Integer.valueOf(i5), Integer.valueOf(i18)};
                                    int iUU4 = Xe.UU();
                                    short s2 = (short) ((iUU4 | (-14356)) & ((~iUU4) | (~(-14356))));
                                    int iUU5 = Xe.UU();
                                    throw ((IOException) Rq.gwz(211152, XW.jU("\u0003c0vGnfLMO3}BC\u0001sL\u000ehi\f\u0006P\r\u000e3I.#FJH5iAPB}", s2, (short) (((~(-5714)) & iUU5) | ((~iUU5) & (-5714)))), objArr4));
                                }
                                C0305fN c0305fN = new C0305fN();
                                for (int i20 = 0; i20 < i18; i20++) {
                                    int i21 = this.bU.readInt();
                                }
                                interfaceC0364kc.mnz(201285, Boolean.valueOf((i4 & 1) != 0), c0305fN);
                                z = true;
                                break;
                            case 5:
                            default:
                                this.bU.rCU(i5);
                                z = true;
                                break;
                            case 6:
                                if (i5 != 4) {
                                    Object[] objArr5 = {Integer.valueOf(i5)};
                                    int iUU6 = C0333iU.UU();
                                    short s3 = (short) ((iUU6 | 17100) & ((~iUU6) | (~17100)));
                                    int[] iArr2 = new int["HLB6O?7;3\u000bVNVNZM\u001e\u0003\u0007E\u007f\u007f\u001b|\u0010".length()];
                                    Xr xr2 = new Xr("HLB6O?7;3\u000bVNVNZM\u001e\u0003\u0007E\u007f\u007f\u001b|\u0010");
                                    int i22 = 0;
                                    while (xr2.zm()) {
                                        int iHm2 = xr2.hm();
                                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                                        short s4 = s3;
                                        int i23 = i22;
                                        while (i23 != 0) {
                                            int i24 = s4 ^ i23;
                                            i23 = (s4 & i23) << 1;
                                            s4 = i24 == true ? 1 : 0;
                                        }
                                        iArr2[i22] = abstractC0283bUUU2.kj((s4 & iBj2) + (s4 | iBj2));
                                        i22 = (i22 & 1) + (i22 | 1);
                                    }
                                    throw ((IOException) Rq.gwz(211152, new String(iArr2, 0, i22), objArr5));
                                }
                                int i25 = this.bU.readInt();
                                interfaceC0364kc.vcU(this.kU == ((-1) - (((-1) - i25) | ((-1) - 1)) == 1), i25, 0);
                                z = true;
                                break;
                            case 7:
                                if (i5 != 8) {
                                    Object[] objArr6 = {Integer.valueOf(i5)};
                                    int iUU7 = GZ.UU();
                                    short s5 = (short) (((~9984) & iUU7) | ((~iUU7) & 9984));
                                    int[] iArr3 = new int["\f\u0012\n\u007f\u001b\u0004\r\u007f\u0017\u0002\u001bb0*4.<1\u0004jp1mo\rp\n".length()];
                                    Xr xr3 = new Xr("\f\u0012\n\u007f\u001b\u0004\r\u007f\u0017\u0002\u001bb0*4.<1\u0004jp1mo\rp\n");
                                    short s6 = 0;
                                    while (xr3.zm()) {
                                        int iHm3 = xr3.hm();
                                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                                        short s7 = s5;
                                        int i26 = s5;
                                        while (i26 != 0) {
                                            int i27 = s7 ^ i26;
                                            i26 = (s7 & i26) << 1;
                                            s7 = i27 == true ? 1 : 0;
                                        }
                                        int i28 = s5;
                                        while (i28 != 0) {
                                            int i29 = s7 ^ i28;
                                            i28 = (s7 & i28) << 1;
                                            s7 = i29 == true ? 1 : 0;
                                        }
                                        iArr3[s6] = abstractC0283bUUU3.kj(iBj3 - ((s7 & s6) + (s7 | s6)));
                                        int i30 = 1;
                                        while (i30 != 0) {
                                            int i31 = s6 ^ i30;
                                            i30 = (s6 & i30) << 1;
                                            s6 = i31 == true ? 1 : 0;
                                        }
                                    }
                                    throw ((IOException) Rq.gwz(211152, new String(iArr3, 0, s6), objArr6));
                                }
                                int i32 = this.bU.readInt();
                                int i33 = (i32 + Integer.MAX_VALUE) - (i32 | Integer.MAX_VALUE);
                                int i34 = this.bU.readInt();
                                Object objFromSpdyGoAway = ErrorCode.fromSpdyGoAway(i34);
                                if (objFromSpdyGoAway == null) {
                                    throw ((IOException) Rq.gwz(211152, C0290cX.uU("\u0018\u001c\u0012\u0006\u001f\u0006\r}\u0013{\u0013X-%\u001b-$\u0018\u0015%\u0015\u0013M\u0012\u001e\u001d\u0019\u001bG\n\u0015\t\t\\AE\u0004", (short) (KK.UU() ^ (-27363)), (short) (KK.UU() ^ (-17889))), new Object[]{Integer.valueOf(i34)}));
                                }
                                interfaceC0364kc.mnz(62481, Integer.valueOf(i33), objFromSpdyGoAway, ByteString.EMPTY);
                                z = true;
                                break;
                            case 8:
                                interfaceC0364kc.uvU(false, false, (-1) - (((-1) - this.bU.readInt()) | ((-1) - Integer.MAX_VALUE)), -1, this.UU.Uj((i5 & (-4)) + (i5 | (-4))), HeadersMode.SPDY_HEADERS);
                                z = true;
                                break;
                            case 9:
                                if (i5 != 8) {
                                    Object[] objArr7 = {Integer.valueOf(i5)};
                                    int iUU8 = Xe.UU();
                                    throw ((IOException) Rq.gwz(211152, C0470xS.bU("y\u007fwm\t\u0002tzq}\u0007\u0010\u0007\u0003wu\n{W%\u001f)#1&x_e&bd\u0002e~", (short) (((~(-12568)) & iUU8) | ((~iUU8) & (-12568)))), objArr7));
                                }
                                int i35 = this.bU.readInt();
                                int i36 = this.bU.readInt();
                                int i37 = (i35 + Integer.MAX_VALUE) - (i35 | Integer.MAX_VALUE);
                                long j = (i36 + Integer.MAX_VALUE) - (i36 | Integer.MAX_VALUE);
                                if (j == 0) {
                                    Object[] objArr8 = {Long.valueOf(j)};
                                    int iUU9 = Bf.UU();
                                    short s8 = (short) (((~(-10473)) & iUU9) | ((~iUU9) & (-10473)));
                                    short sUU = (short) (Bf.UU() ^ (-14983));
                                    int[] iArr4 = new int["\u000e~\u0003w\u0002\tcx\trUym{mtksx#ybs\u001f.".length()];
                                    Xr xr4 = new Xr("\u000e~\u0003w\u0002\tcx\trUym{mtksx#ybs\u001f.");
                                    int i38 = 0;
                                    while (xr4.zm()) {
                                        int iHm4 = xr4.hm();
                                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                        int iBj4 = abstractC0283bUUU4.bj(iHm4);
                                        short s9 = s8;
                                        int i39 = i38;
                                        while (i39 != 0) {
                                            int i40 = s9 ^ i39;
                                            i39 = (s9 & i39) << 1;
                                            s9 = i40 == true ? 1 : 0;
                                        }
                                        int i41 = (s9 & iBj4) + (s9 | iBj4);
                                        int i42 = sUU;
                                        while (i42 != 0) {
                                            int i43 = i41 ^ i42;
                                            i42 = (i41 & i42) << 1;
                                            i41 = i43;
                                        }
                                        iArr4[i38] = abstractC0283bUUU4.kj(i41);
                                        int i44 = 1;
                                        while (i44 != 0) {
                                            int i45 = i38 ^ i44;
                                            i44 = (i38 & i44) << 1;
                                            i38 = i45;
                                        }
                                    }
                                    throw ((IOException) Rq.gwz(211152, new String(iArr4, 0, i38), objArr8));
                                }
                                interfaceC0364kc.CCU(i37, j);
                                z = true;
                                break;
                        }
                    } else {
                        interfaceC0364kc.fvU((i4 & 1) != 0, (-1) - (((-1) - i2) | ((-1) - Integer.MAX_VALUE)), this.bU, i5);
                        z = true;
                    }
                } catch (IOException unused) {
                }
                return Boolean.valueOf(z);
            case 844:
                this.UU.bU.close();
                return null;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0231Kc
    public void QcU() throws IOException {
        pRz(304256, new Object[0]);
    }

    @Override // qe.InterfaceC0231Kc
    public boolean YvU(InterfaceC0364kc interfaceC0364kc) throws IOException {
        return ((Boolean) pRz(87984, interfaceC0364kc)).booleanValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        pRz(448894, new Object[0]);
    }

    @Override // qe.InterfaceC0231Kc
    public Object mnz(int i, Object... objArr) {
        return pRz(i, objArr);
    }
}
