package qe;

import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import okhttp3.Protocol;
import okhttp3.internal.framed.ErrorCode;
import okhttp3.internal.framed.HeadersMode;
import okio.ByteString;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class JH extends AbstractRunnableC0219Gv implements InterfaceC0364kc {
    public final InterfaceC0231Kc bU;
    public final /* synthetic */ C0494yc kU;

    /* JADX WARN: Illegal instructions before constructor call */
    private JH(C0494yc c0494yc, InterfaceC0231Kc interfaceC0231Kc) {
        this.kU = c0494yc;
        Object[] objArr = {c0494yc.jU};
        int iUU = GZ.UU();
        super(C0388nq.GU("=X4_^Y\b\fY", (short) ((iUU | 4530) & ((~iUU) | (~4530))), (short) (GZ.UU() ^ 21349)), objArr);
        this.bU = interfaceC0231Kc;
    }

    /* synthetic */ JH(C0494yc c0494yc, InterfaceC0231Kc interfaceC0231Kc, LH lh) {
        this(c0494yc, interfaceC0231Kc);
    }

    private Object Adz(int i, Object... objArr) throws InterruptedException, IOException {
        ErrorCode errorCode;
        C0494yc c0494yc;
        ZC[] zcArr;
        long j;
        ZC[] zcArr2;
        Object obj;
        boolean zBooleanValue;
        C0359kN c0359kNRemove;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
                ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
                try {
                    try {
                        if (!this.kU.JU) {
                            this.bU.QcU();
                        }
                        while (this.bU.YvU(this)) {
                        }
                        errorCode2 = ErrorCode.NO_ERROR;
                        errorCode = ErrorCode.CANCEL;
                        c0494yc = this.kU;
                    } catch (IOException unused) {
                        errorCode2 = ErrorCode.PROTOCOL_ERROR;
                        errorCode = ErrorCode.PROTOCOL_ERROR;
                        c0494yc = this.kU;
                    }
                    C0494yc.JU(c0494yc, errorCode2, errorCode);
                    C0269Yv.IU(this.bU);
                    return null;
                } catch (Throwable th) {
                    try {
                        C0494yc.JU(this.kU, errorCode2, errorCode3);
                    } catch (IOException unused2) {
                    }
                    C0269Yv.IU(this.bU);
                    throw th;
                }
            case 5:
                C0305fN c0305fN = (C0305fN) objArr[0];
                ExecutorService executorService = (ExecutorService) C0494yc.aXz(87574, new Object[0]);
                Object[] objArr2 = {this.kU.jU};
                int iUU2 = ZK.UU();
                short s = (short) ((iUU2 | 10646) & ((~iUU2) | (~10646)));
                int[] iArr = new int["LiGtur#)x&HKT*^q\u0002\u0003x~x\u0006".length()];
                Xr xr = new Xr("LiGtur#)x&HKT*^q\u0002\u0003x~x\u0006");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = s;
                    int i3 = s;
                    while (i3 != 0) {
                        int i4 = s2 ^ i3;
                        i3 = (s2 & i3) << 1;
                        s2 = i4 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(iBj - ((s2 & i2) + (s2 | i2)));
                    i2++;
                }
                executorService.execute(new C0405qH(this, new String(iArr, 0, i2), objArr2, c0305fN));
                return null;
            case 290:
                int iIntValue = ((Integer) objArr[0]).intValue();
                long jLongValue = ((Long) objArr[1]).longValue();
                if (iIntValue == 0) {
                    synchronized (this.kU) {
                        this.kU.UU += jLongValue;
                        this.kU.notifyAll();
                    }
                } else {
                    ZC zc = (ZC) this.kU.mnz(339903, Integer.valueOf(iIntValue));
                    if (zc != null) {
                        synchronized (zc) {
                            zc.mnz(406851, Long.valueOf(jLongValue));
                        }
                    }
                }
                return null;
            case 366:
                ((Integer) objArr[0]).intValue();
                ((Integer) objArr[4]).intValue();
                ((Long) objArr[5]).longValue();
                return null;
            case TypedValues.Cycle.TYPE_WAVE_PERIOD /* 423 */:
                ((Integer) objArr[0]).intValue();
                C0494yc.BU(this.kU, ((Integer) objArr[1]).intValue(), (List) objArr[2]);
                return null;
            case 433:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                ErrorCode errorCode4 = (ErrorCode) objArr[1];
                if (((Boolean) C0494yc.aXz(427473, this.kU, Integer.valueOf(iIntValue2))).booleanValue()) {
                    C0494yc c0494yc2 = this.kU;
                    ExecutorService executorService2 = c0494yc2.Ue;
                    Object[] objArr3 = {c0494yc2.jU, Integer.valueOf(iIntValue2)};
                    int iUU3 = qd.UU();
                    short s3 = (short) ((iUU3 | (-27720)) & ((~iUU3) | (~(-27720))));
                    int[] iArr2 = new int["\u0012U$4l6u2,X\u0007\u000e;*Yi2Voz\u001d\u001e~l".length()];
                    Xr xr2 = new Xr("\u0012U$4l6u2,X\u0007\u000e;*Yi2Voz\u001d\u001e~l");
                    int i5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s4 = C0495yd.UU[i5 % C0495yd.UU.length];
                        int i6 = s3 + s3;
                        int i7 = (i6 & i5) + (i6 | i5);
                        int i8 = (s4 | i7) & ((~s4) | (~i7));
                        iArr2[i5] = abstractC0283bUUU2.kj((i8 & iBj2) + (i8 | iBj2));
                        i5++;
                    }
                    executorService2.execute(new C0485yH(c0494yc2, new String(iArr2, 0, i5), objArr3, iIntValue2, errorCode4));
                } else {
                    ZC zc2 = (ZC) this.kU.mnz(113309, Integer.valueOf(iIntValue2));
                    if (zc2 != null) {
                        zc2.mnz(41212, errorCode4);
                    }
                }
                return null;
            case 435:
                boolean zBooleanValue2 = ((Boolean) objArr[0]).booleanValue();
                C0305fN c0305fN2 = (C0305fN) objArr[1];
                synchronized (this.kU) {
                    int iIntValue3 = ((Integer) this.kU.GU.mnz(211158, 65536)).intValue();
                    if (zBooleanValue2) {
                        C0305fN c0305fN3 = this.kU.GU;
                        c0305fN3.bU = 0;
                        c0305fN3.UU = 0;
                        c0305fN3.kU = 0;
                        Arrays.fill(c0305fN3.gU, 0);
                    }
                    this.kU.GU.mnz(252364, c0305fN2);
                    if (this.kU.uU == Protocol.HTTP_2) {
                        ExecutorService executorService3 = (ExecutorService) C0494yc.aXz(87574, new Object[0]);
                        Object[] objArr4 = {this.kU.jU};
                        int iUU4 = Xe.UU();
                        executorService3.execute(new C0405qH(this, LX.pU("t_\u000b\r%pkv\u000fI\f%YR\u0013p\u000eW<Ak\r", (short) (((~(-23822)) & iUU4) | ((~iUU4) & (-23822))), (short) (Xe.UU() ^ (-17995))), objArr4, c0305fN2));
                    }
                    int iIntValue4 = ((Integer) this.kU.GU.mnz(401708, 65536)).intValue();
                    zcArr = null;
                    if (iIntValue4 == -1 || iIntValue4 == iIntValue3) {
                        j = 0;
                    } else {
                        j = iIntValue4 - iIntValue3;
                        if (!this.kU.QU) {
                            C0494yc c0494yc3 = this.kU;
                            c0494yc3.UU += j;
                            if (j > 0) {
                                c0494yc3.notifyAll();
                            }
                            this.kU.QU = true;
                        }
                        if (!this.kU.IU.isEmpty()) {
                            zcArr = (ZC[]) this.kU.IU.values().toArray(new ZC[this.kU.IU.size()]);
                        }
                    }
                    ExecutorService executorService4 = C0494yc.ze;
                    int iUU5 = qd.UU();
                    executorService4.execute(new GH(this, C0470xS.UU("|\u001aw%&#SY)V+\u001e./%+%2", (short) ((iUU5 | (-28429)) & ((~iUU5) | (~(-28429))))), this.kU.jU));
                }
                if (zcArr != null && j != 0) {
                    int length = zcArr.length;
                    int i9 = 0;
                    while (i9 < length) {
                        ZC zc3 = zcArr[i9];
                        synchronized (zc3) {
                            zc3.mnz(324451, Long.valueOf(j));
                        }
                        int i10 = 1;
                        while (i10 != 0) {
                            int i11 = i9 ^ i10;
                            i10 = (i9 & i10) << 1;
                            i9 = i11;
                        }
                    }
                }
                return null;
            case 681:
                int iIntValue5 = ((Integer) objArr[0]).intValue();
                ((ByteString) objArr[2]).size();
                synchronized (this.kU) {
                    zcArr2 = (ZC[]) this.kU.IU.values().toArray(new ZC[this.kU.IU.size()]);
                    this.kU.xU = true;
                }
                for (ZC zc4 : zcArr2) {
                    if (zc4.PU > iIntValue5 && ((Boolean) zc4.mnz(144209, new Object[0])).booleanValue()) {
                        zc4.mnz(272962, ErrorCode.REFUSED_STREAM);
                    }
                }
                return null;
            case 780:
                ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).intValue();
                ((Integer) objArr[2]).intValue();
                ((Boolean) objArr[3]).booleanValue();
                return null;
            case 1339:
                boolean zBooleanValue3 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue6 = ((Integer) objArr[1]).intValue();
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) objArr[2];
                int iIntValue7 = ((Integer) objArr[3]).intValue();
                if (((Boolean) C0494yc.aXz(427473, this.kU, Integer.valueOf(iIntValue6))).booleanValue()) {
                    C0494yc c0494yc4 = this.kU;
                    C0431tL c0431tL = new C0431tL();
                    long j2 = iIntValue7;
                    interfaceC0353jw.icU(j2);
                    interfaceC0353jw.wcU(c0431tL, j2);
                    if (c0431tL.UU != j2) {
                        throw new IOException(c0431tL.UU + uq.vU("pr\u0010s", (short) (KK.UU() ^ (-24008))) + iIntValue7);
                    }
                    ExecutorService executorService5 = c0494yc4.Ue;
                    Object[] objArr5 = {c0494yc4.jU, Integer.valueOf(iIntValue6)};
                    int iUU6 = qd.UU();
                    short s5 = (short) ((iUU6 | (-32090)) & ((~iUU6) | (~(-32090))));
                    int iUU7 = qd.UU();
                    executorService5.execute(new XH(c0494yc4, XW.jU("!%_S\u0019'N1\u000f`_1N\b\u0010gM!bB/q\u007f", s5, (short) (((~(-31766)) & iUU7) | ((~iUU7) & (-31766)))), objArr5, iIntValue6, c0431tL, iIntValue7, zBooleanValue3));
                } else {
                    ZC zc5 = (ZC) this.kU.mnz(360503, Integer.valueOf(iIntValue6));
                    if (zc5 == null) {
                        this.kU.mnz(437764, Integer.valueOf(iIntValue6), ErrorCode.INVALID_STREAM);
                        interfaceC0353jw.rCU(iIntValue7);
                    } else {
                        zc5.VU.YW(interfaceC0353jw, iIntValue7);
                        if (zBooleanValue3) {
                            zc5.mnz(10311, new Object[0]);
                        }
                    }
                }
                return null;
            case 3083:
                return null;
            case 4981:
                boolean zBooleanValue4 = ((Boolean) objArr[0]).booleanValue();
                boolean zBooleanValue5 = ((Boolean) objArr[1]).booleanValue();
                int iIntValue8 = ((Integer) objArr[2]).intValue();
                ((Integer) objArr[3]).intValue();
                List<C0355kC> list = (List) objArr[4];
                HeadersMode headersMode = (HeadersMode) objArr[5];
                if (((Boolean) C0494yc.aXz(427473, this.kU, Integer.valueOf(iIntValue8))).booleanValue()) {
                    C0494yc c0494yc5 = this.kU;
                    ExecutorService executorService6 = c0494yc5.Ue;
                    Object[] objArr6 = {c0494yc5.jU, Integer.valueOf(iIntValue8)};
                    int iUU8 = KK.UU();
                    short s6 = (short) (((~(-22896)) & iUU8) | ((~iUU8) & (-22896)));
                    int iUU9 = KK.UU();
                    short s7 = (short) (((~(-21837)) & iUU9) | ((~iUU9) & (-21837)));
                    int[] iArr3 = new int["Q'A\u001bX\u0002^\u001d\u0019\u0003\u0001S\u000fA\"wB{<zE\u007f\u0015\u001c\b/".length()];
                    Xr xr3 = new Xr("Q'A\u001bX\u0002^\u001d\u0019\u0003\u0001S\u000fA\"wB{<zE\u007f\u0015\u001c\b/");
                    int i12 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i12] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((i12 * s7) ^ s6));
                        i12++;
                    }
                    executorService6.execute(new C0467xH(c0494yc5, new String(iArr3, 0, i12), objArr6, iIntValue8, list, zBooleanValue5));
                } else {
                    synchronized (this.kU) {
                        if (!this.kU.xU) {
                            ZC zc6 = (ZC) this.kU.mnz(401703, Integer.valueOf(iIntValue8));
                            if (zc6 == null) {
                                if (headersMode.failIfStreamAbsent()) {
                                    this.kU.mnz(458364, Integer.valueOf(iIntValue8), ErrorCode.INVALID_STREAM);
                                } else if (iIntValue8 > this.kU.gU) {
                                    if (iIntValue8 % 2 != this.kU.PU % 2) {
                                        ZC zc7 = new ZC(iIntValue8, this.kU, zBooleanValue4, zBooleanValue5, list);
                                        this.kU.gU = iIntValue8;
                                        this.kU.IU.put(Integer.valueOf(iIntValue8), zc7);
                                        C0494yc.ze.execute(new BH(this, C0368kv.BU(";X6cda\u0012\u0018g\u0015ikj^[h\u001c\"b", (short) (qd.UU() ^ (-19748)), (short) (qd.UU() ^ (-25065))), new Object[]{this.kU.jU, Integer.valueOf(iIntValue8)}, zc7));
                                    }
                                }
                            } else if (headersMode.failIfStreamPresent()) {
                                zc6.mnz(195703, ErrorCode.PROTOCOL_ERROR);
                            } else {
                                synchronized (zc6) {
                                    obj = null;
                                    zBooleanValue = true;
                                    if (zc6.kU == null) {
                                        if (headersMode.failIfHeadersAbsent()) {
                                            obj = ErrorCode.PROTOCOL_ERROR;
                                        } else {
                                            zc6.kU = list;
                                            zBooleanValue = ((Boolean) zc6.mnz(458360, new Object[0])).booleanValue();
                                            zc6.notifyAll();
                                        }
                                    } else if (headersMode.failIfHeadersPresent()) {
                                        obj = ErrorCode.STREAM_IN_USE;
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.addAll(zc6.kU);
                                        arrayList.addAll(list);
                                        zc6.kU = arrayList;
                                    }
                                }
                                if (obj != null) {
                                    zc6.mnz(473803, obj);
                                } else if (!zBooleanValue) {
                                }
                                if (zBooleanValue5) {
                                    zc6.mnz(41211, new Object[0]);
                                }
                            }
                        }
                    }
                }
                return null;
            case 4998:
                boolean zBooleanValue6 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue9 = ((Integer) objArr[1]).intValue();
                int iIntValue10 = ((Integer) objArr[2]).intValue();
                if (zBooleanValue6) {
                    C0494yc c0494yc6 = this.kU;
                    synchronized (c0494yc6) {
                        Map<Integer, C0359kN> map = c0494yc6.VU;
                        c0359kNRemove = map != null ? map.remove(Integer.valueOf(iIntValue9)) : null;
                    }
                    if (c0359kNRemove != null) {
                        if (c0359kNRemove.UU != -1 || c0359kNRemove.bU == -1) {
                            throw new IllegalStateException();
                        }
                        c0359kNRemove.UU = System.nanoTime();
                        c0359kNRemove.kU.countDown();
                    }
                } else {
                    C0494yc c0494yc7 = this.kU;
                    ExecutorService executorService7 = C0494yc.ze;
                    Object[] objArr7 = {c0494yc7.jU, Integer.valueOf(iIntValue9), Integer.valueOf(iIntValue10)};
                    int iUU10 = C0333iU.UU();
                    executorService7.execute(new QH(c0494yc7, QS.PU("\"=\u0019DC>lp>i915-dhry9dnu5", (short) (((~1478) & iUU10) | ((~iUU10) & 1478))), objArr7, true, iIntValue9, iIntValue10, null));
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public static Object Kdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                View view = (View) objArr[0];
                C0399pX c0399pX = new C0399pX();
                c0399pX.bU = ((Integer) C0253Qx.Uwz(365652, view)).intValue();
                c0399pX.UU = Ib.UU(view);
                return c0399pX;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0364kc
    public void CCU(int i, long j) throws InterruptedException, IOException {
        Adz(448340, Integer.valueOf(i), Long.valueOf(j));
    }

    @Override // qe.InterfaceC0364kc
    public void VcU(int i, int i2, List<C0355kC> list) throws InterruptedException, IOException {
        Adz(149773, Integer.valueOf(i), Integer.valueOf(i2), list);
    }

    @Override // qe.InterfaceC0364kc
    public void YcU(int i, ErrorCode errorCode) throws InterruptedException, IOException {
        Adz(494833, Integer.valueOf(i), errorCode);
    }

    @Override // qe.InterfaceC0364kc
    public void fvU(boolean z, int i, InterfaceC0353jw interfaceC0353jw, int i2) throws InterruptedException, IOException {
        Adz(104339, Boolean.valueOf(z), Integer.valueOf(i), interfaceC0353jw, Integer.valueOf(i2));
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return Adz(i, objArr);
    }

    @Override // qe.InterfaceC0364kc
    public void uvU(boolean z, boolean z2, int i, int i2, List<C0355kC> list, HeadersMode headersMode) throws InterruptedException, IOException {
        Adz(504531, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i), Integer.valueOf(i2), list, headersMode);
    }

    @Override // qe.InterfaceC0364kc
    public void vcU(boolean z, int i, int i2) throws InterruptedException, IOException {
        Adz(241898, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }
}
