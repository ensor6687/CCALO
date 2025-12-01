package qe;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import okhttp3.Protocol;

/* renamed from: qe.Vv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0260Vv {
    public C0222Hv KU;
    public C0222Hv PU;
    public YW QU;
    public int UU;
    public AbstractC0237Lv VU;
    public String bU;
    public C0222Hv gU;
    public Protocol kU;
    public C0234Kv vU;
    public C0334iW xU;

    public C0260Vv() {
        this.UU = -1;
        this.QU = new YW();
    }

    private C0260Vv(C0222Hv c0222Hv) {
        this.UU = -1;
        this.vU = c0222Hv.vU;
        this.kU = c0222Hv.KU;
        this.UU = c0222Hv.kU;
        this.bU = c0222Hv.gU;
        this.xU = c0222Hv.xU;
        this.QU = (YW) c0222Hv.QU.mnz(159654, new Object[0]);
        this.VU = c0222Hv.VU;
        this.KU = c0222Hv.bU;
        this.gU = c0222Hv.UU;
        this.PU = c0222Hv.PU;
    }

    public /* synthetic */ C0260Vv(C0222Hv c0222Hv, C0456vv c0456vv) {
        this(c0222Hv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, qe.Vv] */
    private Object bmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                if (this.vU == null) {
                    throw new IllegalStateException(ServiceConnectionC0361kT.gU("\u0001r}\u0001o||'CB$qwml", (short) (Bf.UU() ^ (-11237))));
                }
                if (this.kU == null) {
                    throw new IllegalStateException(C0520zr.VU("|'b\u000b\u001dlP%&R|55Ja;", (short) (Xe.UU() ^ (-3913))));
                }
                if (this.UU >= 0) {
                    return new C0222Hv(this, null);
                }
                int iUU = ZK.UU();
                short s = (short) ((iUU | TypedValues.Attributes.TYPE_EASING) & ((~iUU) | (~TypedValues.Attributes.TYPE_EASING)));
                int iUU2 = ZK.UU();
                short s2 = (short) (((~16839) & iUU2) | ((~iUU2) & 16839));
                int[] iArr = new int["\u007fr'\u000fHln\u001e04".length()];
                Xr xr = new Xr("\u007fr'\u000fHln\u001e04");
                short s3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s3 * s2;
                    int i3 = ((~s) & i2) | ((~i2) & s);
                    iArr[s3] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                    s3 = (s3 & 1) + (s3 | 1);
                }
                throw new IllegalStateException(new String(iArr, 0, s3) + this.UU);
            case 2:
                C0222Hv c0222Hv = (C0222Hv) objArr[0];
                if (c0222Hv != null) {
                    int iUU3 = Bf.UU();
                    short s4 = (short) ((iUU3 | (-25340)) & ((~iUU3) | (~(-25340))));
                    int[] iArr2 = new int[",)*.*\u0016(51/-1\"".length()];
                    Xr xr2 = new Xr(",)*.*\u0016(51/-1\"");
                    int i4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s5 = s4;
                        int i5 = s4;
                        while (i5 != 0) {
                            int i6 = s5 ^ i5;
                            i5 = (s5 & i5) << 1;
                            s5 = i6 == true ? 1 : 0;
                        }
                        int i7 = i4;
                        while (i7 != 0) {
                            int i8 = s5 ^ i7;
                            i7 = (s5 & i7) << 1;
                            s5 = i8 == true ? 1 : 0;
                        }
                        while (iBj2 != 0) {
                            int i9 = s5 ^ iBj2;
                            iBj2 = (s5 & iBj2) << 1;
                            s5 = i9 == true ? 1 : 0;
                        }
                        iArr2[i4] = abstractC0283bUUU2.kj(s5);
                        int i10 = 1;
                        while (i10 != 0) {
                            int i11 = i4 ^ i10;
                            i10 = (i4 & i10) << 1;
                            i4 = i11;
                        }
                    }
                    bmz(51510, new String(iArr2, 0, i4), c0222Hv);
                }
                this.gU = c0222Hv;
                return this;
            case 3:
                this.QU = (YW) ((ZP) objArr[0]).mnz(206004, new Object[0]);
                return this;
            case 4:
                C0222Hv c0222Hv2 = (C0222Hv) objArr[0];
                if (c0222Hv2 != null) {
                    bmz(51510, C0300eb.QU("\u0015\r\u001d!\u001a\u001e\u0018\u007f\u0004\u0013\u0011\u0011\u0011\u0017\n", (short) (C0478xe.UU() ^ (-10704))), c0222Hv2);
                }
                this.KU = c0222Hv2;
                return this;
            case 5:
                C0222Hv c0222Hv3 = (C0222Hv) objArr[0];
                if (c0222Hv3 == null || c0222Hv3.VU == null) {
                    this.PU = c0222Hv3;
                    return this;
                }
                int iUU4 = ZK.UU();
                short s6 = (short) ((iUU4 | 6219) & ((~iUU4) | (~6219)));
                int iUU5 = ZK.UU();
                short s7 = (short) (((~31619) & iUU5) | ((~iUU5) & 31619));
                int[] iArr3 = new int["\u007f\u0001v{}\\n{wuswh0cocw\u001d\u001d8\u001agmcb".length()];
                Xr xr3 = new Xr("\u007f\u0001v{}\\n{wuswh0cocw\u001d\u001d8\u001agmcb");
                int i12 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[i12] = abstractC0283bUUU3.kj(((s6 + i12) + abstractC0283bUUU3.bj(iHm3)) - s7);
                    i12++;
                }
                throw new IllegalArgumentException(new String(iArr3, 0, i12));
            case 6:
                return this;
            case 7:
            case 8:
            case 9:
            default:
                return null;
            case 10:
                String str = (String) objArr[0];
                C0222Hv c0222Hv4 = (C0222Hv) objArr[1];
                if (c0222Hv4.VU != null) {
                    throw new IllegalArgumentException(str + ServiceConnectionC0361kT.XU("'\\j`v\u001e =!pxpq", (short) (KK.UU() ^ (-15128)), (short) (KK.UU() ^ (-14059))));
                }
                if (c0222Hv4.bU == null) {
                    if (c0222Hv4.UU == null) {
                        if (c0222Hv4.PU == null) {
                            return null;
                        }
                        throw new IllegalArgumentException(str + Lq.xU("\u0004\u0010_:X\t\u0011SA]V{L<Rt^3Il#v", (short) (KK.UU() ^ (-31196))));
                    }
                    StringBuilder sbAppend = new StringBuilder().append(str);
                    int iUU6 = Bf.UU();
                    throw new IllegalArgumentException(sbAppend.append(LX.pU("6\r'0qaX6 VI\rl\u0004H\u0015'KfN@p", (short) (((~(-20354)) & iUU6) | ((~iUU6) & (-20354))), (short) (Bf.UU() ^ (-9305)))).toString());
                }
                StringBuilder sbAppend2 = new StringBuilder().append(str);
                short sUU = (short) (KK.UU() ^ (-17135));
                int[] iArr4 = new int["f( 04-1+\u0013'6444:-hj\bk;C;<".length()];
                Xr xr4 = new Xr("f( 04-1+\u0013'6444:-hj\bk;C;<");
                int i13 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    iArr4[i13] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (sUU + i13));
                    i13++;
                }
                throw new IllegalArgumentException(sbAppend2.append(new String(iArr4, 0, i13)).toString());
        }
    }

    public Object mnz(int i, Object... objArr) {
        return bmz(i, objArr);
    }
}
