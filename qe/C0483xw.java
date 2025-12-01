package qe;

import androidx.core.view.PointerIconCompat;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Protocol;
import okhttp3.internal.framed.ErrorCode;

/* renamed from: qe.xw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0483xw extends AbstractC0263Xc implements InterfaceC0512zW {
    public final C0328hv BU;
    public volatile C0494yc GU;
    public Socket KU;
    public InterfaceC0229Jw PU;
    public Socket QU;
    public boolean VU;
    public C0334iW XU;
    public int bU;
    public int kU;
    public InterfaceC0353jw vU;
    public Protocol xU;
    public final List<Reference<C0344jN>> uU = new ArrayList();
    public long gU = Long.MAX_VALUE;

    public C0483xw(C0328hv c0328hv) {
        this.BU = c0328hv;
    }

    private Object xXz(int i, Object... objArr) throws IOException {
        Object str;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                this.bU = ((Integer) ((C0494yc) objArr[0]).mnz(113305, new Object[0])).intValue();
                return null;
            case 2:
                ((ZC) objArr[0]).gn(ErrorCode.REFUSED_STREAM);
                return null;
            case 3:
                C0269Yv.nBz(381107, this.QU);
                return null;
            case 4:
                return Boolean.valueOf(this.xU != null);
            case 5:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                boolean z = false;
                if (!this.KU.isClosed() && !this.KU.isInputShutdown() && !this.KU.isOutputShutdown()) {
                    if (this.GU == null && zBooleanValue) {
                        try {
                            int soTimeout = this.KU.getSoTimeout();
                            try {
                                this.KU.setSoTimeout(1);
                                if (this.vU.VvU()) {
                                    this.KU.setSoTimeout(soTimeout);
                                } else {
                                    this.KU.setSoTimeout(soTimeout);
                                    z = true;
                                }
                            } catch (Throwable th) {
                                this.KU.setSoTimeout(soTimeout);
                                throw th;
                            }
                        } catch (SocketTimeoutException unused) {
                        } catch (IOException unused2) {
                        }
                    } else {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                return Boolean.valueOf(this.GU != null);
            case 392:
                return this.BU;
            case 395:
                if (this.GU != null) {
                    return this.GU.uU;
                }
                Protocol protocol = this.xU;
                return protocol != null ? protocol : Protocol.HTTP_1_1;
            case PointerIconCompat.TYPE_TEXT /* 1008 */:
                return this.KU;
            case 4856:
                int iUU2 = GZ.UU();
                short s = (short) (((~7794) & iUU2) | ((~iUU2) & 7794));
                int iUU3 = GZ.UU();
                StringBuilder sbAppend = new StringBuilder(LK.qU("e\f\u0007QHp}/C\u000b\u0006", s, (short) ((iUU3 | 31780) & ((~iUU3) | (~31780))))).append(this.BU.kU.XU.kU);
                int iUU4 = KK.UU();
                short s2 = (short) (((~(-7377)) & iUU4) | ((~iUU4) & (-7377)));
                int iUU5 = KK.UU();
                short s3 = (short) ((iUU5 | (-14118)) & ((~iUU5) | (~(-14118))));
                int[] iArr = new int["\u000e".length()];
                Xr xr = new Xr("\u000e");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s4 = s2;
                    int i3 = i2;
                    while (i3 != 0) {
                        int i4 = s4 ^ i3;
                        i3 = (s4 & i3) << 1;
                        s4 = i4 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj((iBj - s4) - s3);
                    i2++;
                }
                StringBuilder sbAppend2 = sbAppend.append(new String(iArr, 0, i2)).append(this.BU.kU.XU.UU);
                int iUU6 = GZ.UU();
                StringBuilder sbAppend3 = sbAppend2.append(QS.PU("\u0014\u0007VWS[[\u001e", (short) ((iUU6 | 2186) & ((~iUU6) | (~2186))))).append(this.BU.bU);
                int iUU7 = Xe.UU();
                short s5 = (short) (((~(-11683)) & iUU7) | ((~iUU7) & (-11683)));
                int[] iArr2 = new int["EVm\u0014\u000f\b\u0011\u0004oBJ0E".length()];
                Xr xr2 = new Xr("EVm\u0014\u000f\b\u0011\u0004oBJ0E");
                int i5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s6 = C0495yd.UU[i5 % C0495yd.UU.length];
                    int i6 = s5 + s5;
                    int i7 = i5;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                    iArr2[i5] = abstractC0283bUUU2.kj(((s6 | i6) & ((~s6) | (~i6))) + iBj2);
                    int i9 = 1;
                    while (i9 != 0) {
                        int i10 = i5 ^ i9;
                        i9 = (i5 & i9) << 1;
                        i5 = i10;
                    }
                }
                StringBuilder sbAppend4 = sbAppend3.append(new String(iArr2, 0, i5)).append(this.BU.UU);
                short sUU = (short) (KK.UU() ^ (-6638));
                int iUU8 = KK.UU();
                StringBuilder sbAppend5 = sbAppend4.append(LX.pU("$O\bA\"\u000bARg\u001c%YB", sUU, (short) ((iUU8 | (-29430)) & ((~iUU8) | (~(-29430))))));
                C0334iW c0334iW = this.XU;
                if (c0334iW != null) {
                    str = c0334iW.kU;
                } else {
                    int iUU9 = Xe.UU();
                    short s7 = (short) (((~(-21666)) & iUU9) | ((~iUU9) & (-21666)));
                    int[] iArr3 = new int["133+".length()];
                    Xr xr3 = new Xr("133+");
                    int i11 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i11] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s7 & i11) + (s7 | i11)));
                        i11++;
                    }
                    str = new String(iArr3, 0, i11);
                }
                StringBuilder sbAppend6 = sbAppend5.append(str);
                int iUU10 = ZK.UU();
                short s8 = (short) ((iUU10 | 16258) & ((~iUU10) | (~16258)));
                int iUU11 = ZK.UU();
                short s9 = (short) (((~8044) & iUU11) | ((~iUU11) & 8044));
                int[] iArr4 = new int["N #!'#\u0018%#t".length()];
                Xr xr4 = new Xr("N #!'#\u0018%#t");
                short s10 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4) - (s8 + s10);
                    int i12 = s9;
                    while (i12 != 0) {
                        int i13 = iBj3 ^ i12;
                        i12 = (iBj3 & i12) << 1;
                        iBj3 = i13;
                    }
                    iArr4[s10] = abstractC0283bUUU4.kj(iBj3);
                    int i14 = 1;
                    while (i14 != 0) {
                        int i15 = s10 ^ i14;
                        i14 = (s10 & i14) << 1;
                        s10 = i15 == true ? 1 : 0;
                    }
                }
                return sbAppend6.append(new String(iArr4, 0, s10)).append(this.xU).append('}').toString();
            case 5089:
                return this.XU;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0263Xc
    public Object mnz(int i, Object... objArr) {
        return xXz(i, objArr);
    }

    @Override // qe.AbstractC0263Xc
    public void qy(ZC zc) throws IOException {
        xXz(453202, zc);
    }

    public String toString() {
        return (String) xXz(20306, new Object[0]);
    }
}
