package qe;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.List;
import okhttp3.internal.framed.ErrorCode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class ZC {
    static final /* synthetic */ boolean uU = false;
    public final C0341jH KU;
    public final int PU;
    public long UU;
    public final IH VU;
    public final C0494yc XU;
    public List<C0355kC> kU;
    public final List<C0355kC> vU;
    public long bU = 0;
    public final QL QU = new QL(this);
    public final QL xU = new QL(this);
    public ErrorCode gU = null;

    public ZC(int i, C0494yc c0494yc, boolean z, boolean z2, List<C0355kC> list) {
        C0267Yc c0267Yc = null;
        if (c0494yc == null) {
            int iUU = C0333iU.UU();
            short s = (short) (((~20952) & iUU) | ((~iUU) & 20952));
            short sUU = (short) (C0333iU.UU() ^ 1326);
            int[] iArr = new int["\n\u0015\u0013\u0012\b\u0005\u0015\t\u000e\f<XW9\u0007\r\u0003\u0002".length()];
            Xr xr = new Xr("\n\u0015\u0013\u0012\b\u0005\u0015\t\u000e\f<XW9\u0007\r\u0003\u0002");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i3 = i2;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
                iArr[i2] = abstractC0283bUUU.kj(((s2 & iBj) + (s2 | iBj)) - sUU);
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = i2 ^ i5;
                    i5 = (i2 & i5) << 1;
                    i2 = i6;
                }
            }
            throw new NullPointerException(new String(iArr, 0, i2));
        }
        if (list != null) {
            this.PU = i;
            this.XU = c0494yc;
            this.UU = ((Integer) c0494yc.GU.mnz(190558, 65536)).intValue();
            IH ih = new IH(this, ((Integer) c0494yc.kU.mnz(288408, 65536)).intValue(), c0267Yc);
            this.VU = ih;
            C0341jH c0341jH = new C0341jH(this);
            this.KU = c0341jH;
            ih.bU = z2;
            c0341jH.bU = z;
            this.vU = list;
            return;
        }
        short sUU2 = (short) (Xe.UU() ^ (-15413));
        int[] iArr2 = new int["tfuxcptGojppxx(D/\u0011bhZY".length()];
        Xr xr2 = new Xr("tfuxcptGojppxx(D/\u0011bhZY");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i8 = ((~i7) & sUU2) | ((~sUU2) & i7);
            while (iBj2 != 0) {
                int i9 = i8 ^ iBj2;
                iBj2 = (i8 & iBj2) << 1;
                i8 = i9;
            }
            iArr2[i7] = abstractC0283bUUU2.kj(i8);
            i7++;
        }
        throw new NullPointerException(new String(iArr2, 0, i7));
    }

    public static void VU(ZC zc) throws InterruptedException, IOException {
        mBz(180267, zc);
    }

    public static Object mBz(int i, Object... objArr) throws InterruptedException, IOException {
        boolean z;
        boolean zBooleanValue;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 16:
                ZC zc = (ZC) objArr[0];
                synchronized (zc) {
                    z = !zc.VU.bU && zc.VU.UU && (zc.KU.bU || zc.KU.UU);
                    zBooleanValue = ((Boolean) zc.mnz(211160, new Object[0])).booleanValue();
                }
                if (z) {
                    zc.gn(ErrorCode.CANCEL);
                } else if (!zBooleanValue) {
                }
                return null;
            case 17:
                try {
                    ((ZC) objArr[0]).wait();
                    return null;
                } catch (InterruptedException unused) {
                    throw new InterruptedIOException();
                }
            case 18:
                ZC zc2 = (ZC) objArr[0];
                if (zc2.KU.UU) {
                    int iUU = ZK.UU();
                    short s = (short) ((iUU | 22506) & ((~iUU) | (~22506)));
                    int[] iArr = new int["\u0001\u0003\u0002ur\u007f3w\u0002\u0006\u000b}}".length()];
                    Xr xr = new Xr("\u0001\u0003\u0002ur\u007f3w\u0002\u0006\u000b}}");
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
                        int i5 = i2;
                        while (i5 != 0) {
                            int i6 = s2 ^ i5;
                            i5 = (s2 & i5) << 1;
                            s2 = i6 == true ? 1 : 0;
                        }
                        iArr[i2] = abstractC0283bUUU.kj(iBj - s2);
                        i2 = (i2 & 1) + (i2 | 1);
                    }
                    throw new IOException(new String(iArr, 0, i2));
                }
                if (!zc2.KU.bU) {
                    if (zc2.gU != null) {
                        int iUU2 = qd.UU();
                        short s3 = (short) (((~(-11809)) & iUU2) | ((~iUU2) & (-11809)));
                        int[] iArr2 = new int["/10$!.a:%8e9-</?\u0006l".length()];
                        Xr xr2 = new Xr("/10$!.a:%8e9-</?\u0006l");
                        int i7 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[i7] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((((s3 & s3) + (s3 | s3)) + s3) + i7));
                            int i8 = 1;
                            while (i8 != 0) {
                                int i9 = i7 ^ i8;
                                i8 = (i7 & i8) << 1;
                                i7 = i9;
                            }
                        }
                        throw new IOException(new String(iArr2, 0, i7) + zc2.gU);
                    }
                    return null;
                }
                int iUU3 = C0333iU.UU();
                short s4 = (short) (((~11357) & iUU3) | ((~iUU3) & 11357));
                short sUU = (short) (C0333iU.UU() ^ 23053);
                int[] iArr3 = new int["LLI;6Ar8:>8A51/".length()];
                Xr xr3 = new Xr("LLI;6Ar8:>8A51/");
                short s5 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    int i10 = s4 + s5;
                    iArr3[s5] = abstractC0283bUUU3.kj((i10 & iBj2) + (i10 | iBj2) + sUU);
                    int i11 = 1;
                    while (i11 != 0) {
                        int i12 = s5 ^ i11;
                        i11 = (s5 & i11) << 1;
                        s5 = i12 == true ? 1 : 0;
                    }
                }
                throw new IOException(new String(iArr3, 0, s5));
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016c A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r0v53, types: [int] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, qe.ZC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object wBz(int r14, java.lang.Object... r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.ZC.wBz(int, java.lang.Object[]):java.lang.Object");
    }

    public synchronized List<C0355kC> Kp() throws IOException {
        return (List) wBz(386257, new Object[0]);
    }

    public void fn(List<C0355kC> list, boolean z) throws IOException {
        wBz(360513, list, Boolean.valueOf(z));
    }

    public void gn(ErrorCode errorCode) throws IOException {
        wBz(72102, errorCode);
    }

    public List<C0355kC> kp() {
        return (List) wBz(298706, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return wBz(i, objArr);
    }
}
