package qe;

import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* renamed from: qe.kH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0356kH implements PW {
    public volatile boolean KU;
    public C0234Kv UU;
    public C0469xN bU;
    public final YV gU;
    public boolean kU;

    public C0356kH(YV yv, C0234Kv c0234Kv) {
        this.gU = yv;
        this.UU = c0234Kv;
    }

    public static Object CTz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                C0356kH c0356kH = (C0356kH) objArr[0];
                return new ZH(c0356kH, 0, c0356kH.UU, ((Boolean) objArr[1]).booleanValue()).CcU(c0356kH.UU);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v61, types: [int] */
    private Object PTz(int i, Object... objArr) {
        boolean z;
        FN fn;
        C0483xw c0483xw;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                InterfaceC0450vW interfaceC0450vW = (InterfaceC0450vW) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                synchronized (this) {
                    if (this.kU) {
                        int iUU = C0333iU.UU();
                        short s = (short) (((~32377) & iUU) | ((~iUU) & 32377));
                        int[] iArr = new int["j\u0017\u001e\u0012\u000f\u0013)Pv+\u0019\u0018++\u001d\u001d".length()];
                        Xr xr = new Xr("j\u0017\u001e\u0012\u000f\u0013)Pv+\u0019\u0018++\u001d\u001d");
                        short s2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2)));
                            int i2 = 1;
                            while (i2 != 0) {
                                int i3 = s2 ^ i2;
                                i2 = (s2 & i2) << 1;
                                s2 = i3 == true ? 1 : 0;
                            }
                        }
                        throw new IllegalStateException(new String(iArr, 0, s2));
                    }
                    this.kU = true;
                }
                JW jw = this.gU.pU;
                C0281bH c0281bH = new C0281bH(this, interfaceC0450vW, zBooleanValue, null);
                synchronized (jw) {
                    if (jw.KU.size() >= jw.UU || ((Integer) JW.zpz(473813, jw, c0281bH)).intValue() >= jw.bU) {
                        jw.gU.add(c0281bH);
                    } else {
                        jw.KU.add(c0281bH);
                        ((ExecutorService) jw.mnz(72102, new Object[0])).execute(c0281bH);
                    }
                }
                return null;
            case 2:
                return this.UU.UU;
            case 359:
                mnz(262651, (InterfaceC0450vW) objArr[0], false);
                return null;
            case 380:
                return this.UU;
            case 384:
                synchronized (this) {
                    z = this.kU;
                }
                return Boolean.valueOf(z);
            case 396:
                synchronized (this) {
                    if (this.kU) {
                        int iUU2 = C0478xe.UU();
                        short s3 = (short) ((iUU2 | (-6636)) & ((~iUU2) | (~(-6636))));
                        int iUU3 = C0478xe.UU();
                        short s4 = (short) (((~(-26737)) & iUU3) | ((~iUU3) & (-26737)));
                        int[] iArr2 = new int["llg/[3=8\u000f\u0017xG\u000eaG\u0017".length()];
                        Xr xr2 = new Xr("llg/[3=8\u000f\u0017xG\u000eaG\u0017");
                        short s5 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            int i4 = s5 * s4;
                            int i5 = (i4 | s3) & ((~i4) | (~s3));
                            while (iBj != 0) {
                                int i6 = i5 ^ iBj;
                                iBj = (i5 & iBj) << 1;
                                i5 = i6;
                            }
                            iArr2[s5] = abstractC0283bUUU2.kj(i5);
                            s5 = (s5 & 1) + (s5 | 1);
                        }
                        throw new IllegalStateException(new String(iArr2, 0, s5));
                    }
                    this.kU = true;
                }
                try {
                    JW jw2 = this.gU.pU;
                    synchronized (jw2) {
                        jw2.PU.add(this);
                    }
                    C0222Hv c0222HvGU = gU(this, false);
                    if (c0222HvGU != null) {
                        this.gU.pU.mnz(51503, this);
                        return c0222HvGU;
                    }
                    short sUU = (short) (C0333iU.UU() ^ 9719);
                    int iUU4 = C0333iU.UU();
                    throw new IOException(ServiceConnectionC0361kT.XU("e\u0005\u0013\t\f\u0014\u000e\u000e", sUU, (short) ((iUU4 | 1750) & ((~iUU4) | (~1750)))));
                } catch (Throwable th) {
                    this.gU.pU.mnz(72103, this);
                    throw th;
                }
            case 766:
                this.KU = true;
                C0469xN c0469xN = this.bU;
                if (c0469xN == null) {
                    return null;
                }
                C0344jN c0344jN = c0469xN.uU;
                synchronized (c0344jN.VU) {
                    c0344jN.KU = true;
                    fn = c0344jN.UU;
                    c0483xw = c0344jN.gU;
                }
                if (fn != null) {
                    fn.cancel();
                    return null;
                }
                if (c0483xw == null) {
                    return null;
                }
                c0483xw.mnz(370803, new Object[0]);
                return null;
            case 3082:
                return Boolean.valueOf(this.KU);
            default:
                return null;
        }
    }

    public static C0222Hv gU(C0356kH c0356kH, boolean z) throws IOException {
        return (C0222Hv) CTz(417154, c0356kH, Boolean.valueOf(z));
    }

    @Override // qe.PW
    public C0234Kv IcU() {
        return (C0234Kv) PTz(82780, new Object[0]);
    }

    @Override // qe.PW
    public C0222Hv NvU() throws IOException {
        return (C0222Hv) PTz(247596, new Object[0]);
    }

    @Override // qe.PW
    public void cancel() {
        PTz(119216, new Object[0]);
    }

    @Override // qe.PW
    public Object mnz(int i, Object... objArr) {
        return PTz(i, objArr);
    }
}
