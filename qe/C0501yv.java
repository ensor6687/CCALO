package qe;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: qe.yv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0501yv implements Closeable, Flushable {
    private static final String Ke;
    static final String Qe;
    public static final InterfaceC0372lV UZ;
    static final String Ue = ServiceConnectionC0361kT.gU(">", (short) (ZK.UU() ^ 15845));
    static final String Xe;
    static final /* synthetic */ boolean ZZ = false;
    private static final String Ze;
    static final long iU = -1;
    private static final String ke;

    /* renamed from: qe, reason: collision with root package name */
    public static final Pattern f257qe;
    static final String ue;
    static final String xe;
    private static final String ze;
    public final File BU;
    public final File GU;
    public final ZV IU;
    public InterfaceC0229Jw KU;
    public boolean PU;
    public boolean QU;
    public int UU;
    public boolean VU;
    public final int XU;
    public long bU;
    public final Executor jU;
    public final File qU;
    public final File uU;
    public boolean vU;
    public final int xU;
    public long gU = 0;
    public final LinkedHashMap<String, C0482xv> JU = new LinkedHashMap<>(0, 0.75f, true);
    public long kU = 0;
    public final Runnable pU = new RunnableC0251Qv(this);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v80, types: [int] */
    static {
        int iUU = Xe.UU();
        short s = (short) (((~(-29714)) & iUU) | ((~iUU) & (-29714)));
        int[] iArr = new int["+\u001d$%+\u0019".length()];
        Xr xr = new Xr("+\u001d$%+\u0019");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (s & s) + (s | s) + i;
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            i = (i & 1) + (i | 1);
        }
        ze = new String(iArr, 0, i);
        int iUU2 = Xe.UU();
        short s2 = (short) ((iUU2 | (-30861)) & ((~iUU2) | (~(-30861))));
        int[] iArr2 = new int["dVUW".length()];
        Xr xr2 = new Xr("dVUW");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i4 = ((~i3) & s2) | ((~s2) & i3);
            while (iBj2 != 0) {
                int i5 = i4 ^ iBj2;
                iBj2 = (i4 & iBj2) << 1;
                i4 = i5;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(i4);
            i3 = (i3 & 1) + (i3 | 1);
        }
        Ke = new String(iArr2, 0, i3);
        short sUU = (short) (ZK.UU() ^ 29882);
        int iUU3 = ZK.UU();
        short s3 = (short) ((iUU3 | 14999) & ((~iUU3) | (~14999)));
        int[] iArr3 = new int["zvnny{m5ot2GktkKpr?\\]a]".length()];
        Xr xr3 = new Xr("zvnny{m5ot2GktkKpr?\\]a]");
        short s4 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s4] = abstractC0283bUUU3.kj(((sUU + s4) + abstractC0283bUUU3.bj(iHm3)) - s3);
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s4 ^ i6;
                i6 = (s4 & i6) << 1;
                s4 = i7 == true ? 1 : 0;
            }
        }
        ue = new String(iArr3, 0, s4);
        int iUU4 = GZ.UU();
        short s5 = (short) ((iUU4 | 10535) & ((~iUU4) | (~10535)));
        int[] iArr4 = new int["\b\u000e\u0015\u0013\u0010\u0004\u0010R\u001a\u0014\u0018".length()];
        Xr xr4 = new Xr("\b\u000e\u0015\u0013\u0010\u0004\u0010R\u001a\u0014\u0018");
        int i8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int i9 = s5 + s5 + s5;
            iArr4[i8] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((i9 & i8) + (i9 | i8)));
            int i10 = 1;
            while (i10 != 0) {
                int i11 = i8 ^ i10;
                i10 = (i8 & i10) << 1;
                i8 = i11;
            }
        }
        Xe = new String(iArr4, 0, i8);
        int iUU5 = Xe.UU();
        short s6 = (short) ((iUU5 | (-18497)) & ((~iUU5) | (~(-18497))));
        int iUU6 = Xe.UU();
        xe = C0388nq.GU("AEJFA3=}19=", s6, (short) ((iUU6 | (-2254)) & ((~iUU6) | (~(-2254)))));
        int iUU7 = GZ.UU();
        short s7 = (short) (((~25377) & iUU7) | ((~iUU7) & 25377));
        int[] iArr5 = new int["ekrpmam".length()];
        Xr xr5 = new Xr("ekrpmam");
        short s8 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            short s9 = s7;
            int i12 = s7;
            while (i12 != 0) {
                int i13 = s9 ^ i12;
                i12 = (s9 & i12) << 1;
                s9 = i13 == true ? 1 : 0;
            }
            iArr5[s8] = abstractC0283bUUU5.kj(iBj3 - (s9 + s8));
            s8 = (s8 & 1) + (s8 | 1);
        }
        Qe = new String(iArr5, 0, s8);
        short sUU2 = (short) (Bf.UU() ^ (-7334));
        int iUU8 = Bf.UU();
        short s10 = (short) ((iUU8 | (-24926)) & ((~iUU8) | (~(-24926))));
        int[] iArr6 = new int["2\u001apVu".length()];
        Xr xr6 = new Xr("2\u001apVu");
        int i14 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6);
            short s11 = C0495yd.UU[i14 % C0495yd.UU.length];
            int i15 = (sUU2 & sUU2) + (sUU2 | sUU2) + (i14 * s10);
            int i16 = ((~i15) & s11) | ((~s11) & i15);
            iArr6[i14] = abstractC0283bUUU6.kj((i16 & iBj4) + (i16 | iBj4));
            i14++;
        }
        ke = new String(iArr6, 0, i14);
        short sUU3 = (short) (Bf.UU() ^ (-3457));
        int[] iArr7 = new int["EOIFT".length()];
        Xr xr7 = new Xr("EOIFT");
        int i17 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            iArr7[i17] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - ((sUU3 | i17) & ((~sUU3) | (~i17))));
            i17++;
        }
        Ze = new String(iArr7, 0, i17);
        int iUU9 = C0333iU.UU();
        f257qe = Pattern.compile(LK.qU("(\tFI\u007f*(14N2\u0018H'\u001bN\u000e", (short) (((~25551) & iUU9) | ((~iUU9) & 25551)), (short) (C0333iU.UU() ^ 303)));
        UZ = new C0445vH();
    }

    C0501yv(ZV zv, File file, int i, int i2, long j, Executor executor) {
        this.IU = zv;
        this.uU = file;
        this.xU = i;
        short sUU = (short) (Bf.UU() ^ (-19464));
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-32672)) & ((~iUU) | (~(-32672))));
        int[] iArr = new int["[ahfcWc".length()];
        Xr xr = new Xr("[ahfcWc");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
            iArr[i3] = abstractC0283bUUU.kj((iBj - s2) - s);
            i3 = (i3 & 1) + (i3 | 1);
        }
        this.BU = new File(file, new String(iArr, 0, i3));
        int iUU2 = C0333iU.UU();
        short s3 = (short) (((~20272) & iUU2) | ((~iUU2) & 20272));
        int[] iArr2 = new int["{\u007f\u0005\u0001{mw8}uw".length()];
        Xr xr2 = new Xr("{\u007f\u0005\u0001{mw8}uw");
        int i6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i7 = s3 + s3;
            int i8 = (i7 & s3) + (i7 | s3);
            int i9 = i6;
            while (i9 != 0) {
                int i10 = i8 ^ i9;
                i9 = (i8 & i9) << 1;
                i8 = i10;
            }
            while (iBj2 != 0) {
                int i11 = i8 ^ iBj2;
                iBj2 = (i8 & iBj2) << 1;
                i8 = i11;
            }
            iArr2[i6] = abstractC0283bUUU2.kj(i8);
            i6 = (i6 & 1) + (i6 | 1);
        }
        this.qU = new File(file, new String(iArr2, 0, i6));
        this.GU = new File(file, Lq.xU("oG\u001b\u007f+sZso\f\u0013", (short) (qd.UU() ^ (-22221))));
        this.XU = i2;
        this.bU = j;
        this.jU = executor;
    }

    public static void BU(C0501yv c0501yv) throws IOException {
        tXz(154510, c0501yv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v176, types: [int] */
    /* JADX WARN: Type inference failed for: r0v311, types: [int] */
    private Object EXz(int i, Object... objArr) throws IOException {
        boolean z;
        boolean zKe;
        C0378lv c0378lv;
        String strSubstring;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                close();
                this.IU.WvU(this.uU);
                return null;
            case 2:
                String str = (String) objArr[0];
                synchronized (this) {
                    PWU();
                    EXz(133911, new Object[0]);
                    EXz(303869, str);
                    C0482xv c0482xv = this.JU.get(str);
                    if (c0482xv != null && c0482xv.kU) {
                        C0265Xv c0265Xv = (C0265Xv) c0482xv.mnz(242051, new Object[0]);
                        if (c0265Xv == null) {
                            return null;
                        }
                        int i2 = this.UU;
                        this.UU = (i2 & 1) + (i2 | 1);
                        InterfaceC0229Jw interfaceC0229Jw = this.KU;
                        short sUU = (short) (ZK.UU() ^ 24589);
                        short sUU2 = (short) (ZK.UU() ^ 19256);
                        int[] iArr = new int["\u001f9\u0015[".length()];
                        Xr xr = new Xr("\u001f9\u0015[");
                        short s = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i3 = s * sUU2;
                            int i4 = (i3 | sUU) & ((~i3) | (~sUU));
                            while (iBj != 0) {
                                int i5 = i4 ^ iBj;
                                iBj = (i4 & iBj) << 1;
                                i4 = i5;
                            }
                            iArr[s] = abstractC0283bUUU.kj(i4);
                            int i6 = 1;
                            while (i6 != 0) {
                                int i7 = s ^ i6;
                                i6 = (s & i6) << 1;
                                s = i7 == true ? 1 : 0;
                            }
                        }
                        interfaceC0229Jw.mCU(new String(iArr, 0, s)).DCU(32).mCU(str).DCU(10);
                        if (((Boolean) tXz(339913, this)).booleanValue()) {
                            this.jU.execute(this.pU);
                        }
                        return c0265Xv;
                    }
                    return null;
                }
            case 3:
                String strVU = C0520zr.VU("lAI\u001d^0[H$\u0016%wc", (short) (C0333iU.UU() ^ 4914));
                synchronized (this) {
                    if (this.VU) {
                        return null;
                    }
                    if (((Boolean) this.IU.mnz(378, this.GU)).booleanValue()) {
                        if (((Boolean) this.IU.mnz(510228, this.BU)).booleanValue()) {
                            this.IU.svU(this.GU);
                        } else {
                            this.IU.jcU(this.GU, this.BU);
                        }
                    }
                    if (((Boolean) this.IU.mnz(149728, this.BU)).booleanValue()) {
                        try {
                            String strGU = ServiceConnectionC0361kT.gU("6)", (short) (ZK.UU() ^ 6463));
                            int iUU = Xe.UU();
                            short s2 = (short) ((iUU | (-3360)) & ((~iUU) | (~(-3360))));
                            int[] iArr2 = new int["\u0011\t~\u0011\b{x\txv1z~\u0004\u007fzlv)plgiiu<![".length()];
                            Xr xr2 = new Xr("\u0011\t~\u0011\b{x\txv1z~\u0004\u007fzlv)plgiiu<![");
                            short s3 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                                short s4 = s2;
                                int i8 = s2;
                                while (i8 != 0) {
                                    int i9 = s4 ^ i8;
                                    i8 = (s4 & i8) << 1;
                                    s4 = i9 == true ? 1 : 0;
                                }
                                iArr2[s3] = abstractC0283bUUU2.kj(s4 + s3 + iBj2);
                                s3 = (s3 & 1) + (s3 | 1);
                            }
                            String str2 = new String(iArr2, 0, s3);
                            InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) HV.Jdz(303856, this.IU.fCU(this.BU));
                            try {
                                String strQcU = interfaceC0353jw.qcU();
                                String strQcU2 = interfaceC0353jw.qcU();
                                String strQcU3 = interfaceC0353jw.qcU();
                                String strQcU4 = interfaceC0353jw.qcU();
                                String strQcU5 = interfaceC0353jw.qcU();
                                int iUU2 = Bf.UU();
                                if (C0300eb.QU("YUMMXZL\u0014^c!6ZcZ:oq>[\\`\\", (short) ((iUU2 | (-2057)) & ((~iUU2) | (~(-2057))))).equals(strQcU)) {
                                    short sUU3 = (short) (C0478xe.UU() ^ (-20784));
                                    int iUU3 = C0478xe.UU();
                                    short s5 = (short) ((iUU3 | (-1300)) & ((~iUU3) | (~(-1300))));
                                    int[] iArr3 = new int["l".length()];
                                    Xr xr3 = new Xr("l");
                                    int i10 = 0;
                                    while (xr3.zm()) {
                                        int iHm3 = xr3.hm();
                                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                                        short s6 = sUU3;
                                        int i11 = i10;
                                        while (i11 != 0) {
                                            int i12 = s6 ^ i11;
                                            i11 = (s6 & i11) << 1;
                                            s6 = i12 == true ? 1 : 0;
                                        }
                                        iArr3[i10] = abstractC0283bUUU3.kj(((s6 & iBj3) + (s6 | iBj3)) - s5);
                                        i10 = (i10 & 1) + (i10 | 1);
                                    }
                                    if (new String(iArr3, 0, i10).equals(strQcU2) && Integer.toString(this.xU).equals(strQcU3) && Integer.toString(this.XU).equals(strQcU4) && "".equals(strQcU5)) {
                                        int i13 = 0;
                                        while (true) {
                                            try {
                                                pU(interfaceC0353jw.qcU());
                                                int i14 = 1;
                                                while (i14 != 0) {
                                                    int i15 = i13 ^ i14;
                                                    i14 = (i13 & i14) << 1;
                                                    i13 = i15;
                                                }
                                            } catch (EOFException unused) {
                                                this.UU = i13 - this.JU.size();
                                                if (interfaceC0353jw.VvU()) {
                                                    this.KU = KU();
                                                } else {
                                                    qU(this);
                                                }
                                                C0269Yv.nBz(36055, interfaceC0353jw);
                                                this.IU.svU(this.qU);
                                                Iterator<C0482xv> it2 = this.JU.values().iterator();
                                                while (it2.hasNext()) {
                                                    C0482xv next = it2.next();
                                                    int i16 = 0;
                                                    if (next.bU == null) {
                                                        while (i16 < this.XU) {
                                                            long j = this.gU;
                                                            long j2 = next.KU[i16];
                                                            this.gU = (j & j2) + (j | j2);
                                                            i16 = (i16 & 1) + (i16 | 1);
                                                        }
                                                    } else {
                                                        next.bU = null;
                                                        while (i16 < this.XU) {
                                                            this.IU.svU(next.PU[i16]);
                                                            this.IU.svU(next.vU[i16]);
                                                            i16++;
                                                        }
                                                        it2.remove();
                                                    }
                                                }
                                                this.VU = true;
                                                return null;
                                            }
                                        }
                                    }
                                }
                                StringBuilder sbAppend = new StringBuilder(str2).append(strQcU).append(strGU).append(strQcU2).append(strGU).append(strQcU4).append(strGU).append(strQcU5);
                                int iUU4 = Bf.UU();
                                throw new IOException(sbAppend.append(C0470xS.bU("7", (short) ((iUU4 | (-29198)) & ((~iUU4) | (~(-29198)))))).toString());
                            } catch (Throwable th) {
                                C0269Yv.nBz(36055, interfaceC0353jw);
                                throw th;
                            }
                        } catch (IOException e) {
                            StringBuilder sbAppend2 = new StringBuilder(strVU).append(this.uU);
                            int iUU5 = Bf.UU();
                            short s7 = (short) (((~(-24917)) & iUU5) | ((~iUU5) & (-24917)));
                            int[] iArr4 = new int["i4?l1>BCGCH\u000fu".length()];
                            Xr xr4 = new Xr("i4?l1>BCGCH\u000fu");
                            int i17 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                                short s8 = s7;
                                int i18 = s7;
                                while (i18 != 0) {
                                    int i19 = s8 ^ i18;
                                    i18 = (s8 & i18) << 1;
                                    s8 = i19 == true ? 1 : 0;
                                }
                                int i20 = (s8 & s7) + (s8 | s7);
                                int i21 = i17;
                                while (i21 != 0) {
                                    int i22 = i20 ^ i21;
                                    i21 = (i20 & i21) << 1;
                                    i20 = i22;
                                }
                                iArr4[i17] = abstractC0283bUUU4.kj(iBj4 - i20);
                                i17 = (i17 & 1) + (i17 | 1);
                            }
                            StringBuilder sbAppend3 = sbAppend2.append(new String(iArr4, 0, i17)).append(e.getMessage());
                            int iUU6 = C0333iU.UU();
                            short s9 = (short) (((~2565) & iUU6) | ((~iUU6) & 2565));
                            int iUU7 = C0333iU.UU();
                            System.out.println(sbAppend3.append(C0388nq.GU("\u0005wI;BCI;?7", s9, (short) ((iUU7 | 14543) & ((~iUU7) | (~14543))))).toString());
                            sWU();
                            this.PU = false;
                        }
                    }
                    qU(this);
                    this.VU = true;
                    return null;
                }
            case 4:
                synchronized (this) {
                    z = this.PU;
                }
                return Boolean.valueOf(z);
            case 5:
                String str3 = (String) objArr[0];
                synchronized (this) {
                    PWU();
                    EXz(133911, new Object[0]);
                    EXz(303869, str3);
                    C0482xv c0482xv2 = this.JU.get(str3);
                    if (c0482xv2 == null) {
                        zKe = false;
                    } else {
                        zKe = ke(this, c0482xv2);
                        if (zKe && this.gU <= this.bU) {
                            this.QU = false;
                        }
                    }
                }
                return Boolean.valueOf(zKe);
            case 6:
                long jLongValue = ((Long) objArr[0]).longValue();
                synchronized (this) {
                    this.bU = jLongValue;
                    if (this.VU) {
                        this.jU.execute(this.pU);
                    }
                }
                return null;
            case 7:
                synchronized (this) {
                    PWU();
                    c0378lv = new C0378lv(this);
                }
                return c0378lv;
            case 11:
                synchronized (this) {
                    if (((Boolean) mnz(20604, new Object[0])).booleanValue()) {
                        short sUU4 = (short) (GZ.UU() ^ 21100);
                        int iUU8 = GZ.UU();
                        throw new IllegalStateException(LX.pU("zLYu'&W[=0:m;Q.", sUU4, (short) (((~1578) & iUU8) | ((~iUU8) & 1578))));
                    }
                }
                return null;
            case 16:
                return (InterfaceC0229Jw) HV.Jdz(288405, new QS(this, this.IU.UvU(this.BU)));
            case 18:
                String str4 = (String) objArr[0];
                int iIndexOf = str4.indexOf(32);
                int iUU9 = GZ.UU();
                String strKU = C0470xS.kU("_YQe^TSeWW\u0014_eljg[g\u001cigme;\"", (short) ((iUU9 | 15922) & ((~iUU9) | (~15922))));
                if (iIndexOf == -1) {
                    throw new IOException(strKU + str4);
                }
                int i23 = 1 + iIndexOf;
                int iIndexOf2 = str4.indexOf(32, i23);
                if (iIndexOf2 == -1) {
                    strSubstring = str4.substring(i23);
                    if (iIndexOf == 6) {
                        int iUU10 = KK.UU();
                        short s10 = (short) (((~(-648)) & iUU10) | ((~iUU10) & (-648)));
                        short sUU5 = (short) (KK.UU() ^ (-22796));
                        int[] iArr5 = new int["]OVW]K".length()];
                        Xr xr5 = new Xr("]OVW]K");
                        short s11 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj5 = abstractC0283bUUU5.bj(iHm5);
                            int i24 = (s10 & s11) + (s10 | s11);
                            int i25 = (i24 & iBj5) + (i24 | iBj5);
                            iArr5[s11] = abstractC0283bUUU5.kj((i25 & sUU5) + (i25 | sUU5));
                            s11 = (s11 & 1) + (s11 | 1);
                        }
                        if (str4.startsWith(new String(iArr5, 0, s11))) {
                            this.JU.remove(strSubstring);
                            return null;
                        }
                    }
                } else {
                    strSubstring = str4.substring(i23, iIndexOf2);
                }
                C0482xv c0482xv3 = this.JU.get(strSubstring);
                RunnableC0251Qv runnableC0251Qv = null;
                if (c0482xv3 == null) {
                    c0482xv3 = new C0482xv(this, strSubstring, runnableC0251Qv);
                    this.JU.put(strSubstring, c0482xv3);
                }
                if (iIndexOf2 != -1 && iIndexOf == 5) {
                    short sUU6 = (short) (Bf.UU() ^ (-9909));
                    int[] iArr6 = new int["Yc]Zh".length()];
                    Xr xr6 = new Xr("Yc]Zh");
                    int i26 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj6 = abstractC0283bUUU6.bj(iHm6);
                        int i27 = sUU6 + sUU6;
                        int i28 = i26;
                        while (i28 != 0) {
                            int i29 = i27 ^ i28;
                            i28 = (i27 & i28) << 1;
                            i27 = i29;
                        }
                        iArr6[i26] = abstractC0283bUUU6.kj(iBj6 - i27);
                        int i30 = 1;
                        while (i30 != 0) {
                            int i31 = i26 ^ i30;
                            i30 = (i26 & i30) << 1;
                            i26 = i31;
                        }
                    }
                    if (str4.startsWith(new String(iArr6, 0, i26))) {
                        int i32 = 1;
                        while (i32 != 0) {
                            int i33 = iIndexOf2 ^ i32;
                            i32 = (iIndexOf2 & i32) << 1;
                            iIndexOf2 = i33;
                        }
                        String strSubstring2 = str4.substring(iIndexOf2);
                        int iUU11 = C0478xe.UU();
                        short s12 = (short) (((~(-13060)) & iUU11) | ((~iUU11) & (-13060)));
                        int iUU12 = C0478xe.UU();
                        short s13 = (short) ((iUU12 | (-17279)) & ((~iUU12) | (~(-17279))));
                        int[] iArr7 = new int["\u007f".length()];
                        Xr xr7 = new Xr("\u007f");
                        int i34 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            iArr7[i34] = abstractC0283bUUU7.kj((C0495yd.UU[i34 % C0495yd.UU.length] ^ ((s12 + s12) + (i34 * s13))) + abstractC0283bUUU7.bj(iHm7));
                            i34++;
                        }
                        String[] strArrSplit = strSubstring2.split(new String(iArr7, 0, i34));
                        c0482xv3.kU = true;
                        c0482xv3.bU = null;
                        if (strArrSplit.length != c0482xv3.VU.XU) {
                            throw C0482xv.kU(c0482xv3, strArrSplit);
                        }
                        for (int i35 = 0; i35 < strArrSplit.length; i35 = (i35 & 1) + (i35 | 1)) {
                            try {
                                c0482xv3.KU[i35] = Long.parseLong(strArrSplit[i35]);
                            } catch (NumberFormatException unused2) {
                                throw C0482xv.kU(c0482xv3, strArrSplit);
                            }
                        }
                        return null;
                    }
                }
                if (iIndexOf2 == -1 && iIndexOf == 5) {
                    int iUU13 = Xe.UU();
                    if (str4.startsWith(uq.vU("\u0016\u001c\"%/", (short) (((~(-23213)) & iUU13) | ((~iUU13) & (-23213)))))) {
                        c0482xv3.bU = new C0243Ov(this, c0482xv3, runnableC0251Qv);
                        return null;
                    }
                }
                if (iIndexOf2 == -1 && iIndexOf == 4) {
                    short sUU7 = (short) (GZ.UU() ^ 2);
                    int iUU14 = GZ.UU();
                    if (str4.startsWith(LK.qU("q*]\u0006", sUU7, (short) ((iUU14 | 7464) & ((~iUU14) | (~7464)))))) {
                        return null;
                    }
                }
                throw new IOException(strKU + str4);
            case 19:
                String str5 = (String) objArr[0];
                if (f257qe.matcher(str5).matches()) {
                    return null;
                }
                int iUU15 = C0478xe.UU();
                short s14 = (short) (((~(-20328)) & iUU15) | ((~iUU15) & (-20328)));
                int iUU16 = C0478xe.UU();
                StringBuilder sbAppend4 = new StringBuilder(C0368kv.BU("-(=8e4=<>j9.B28pD8;:Nv3:\u0007U\f\n\u0017>\r>]\u0014\u0010\u0016\u0018\u0017e#\n\r", s14, (short) ((iUU16 | (-29936)) & ((~iUU16) | (~(-29936)))))).append(str5);
                int iUU17 = KK.UU();
                short s15 = (short) ((iUU17 | (-2932)) & ((~iUU17) | (~(-2932))));
                int[] iArr8 = new int["h".length()];
                Xr xr8 = new Xr("h");
                int i36 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int i37 = (s15 & s15) + (s15 | s15) + s15;
                    iArr8[i36] = abstractC0283bUUU8.kj((i37 & i36) + (i37 | i36) + abstractC0283bUUU8.bj(iHm8));
                    i36++;
                }
                throw new IllegalArgumentException(sbAppend4.append(new String(iArr8, 0, i36)).toString());
            case 844:
                synchronized (this) {
                    if (!this.VU || this.PU) {
                        this.PU = true;
                        return null;
                    }
                    C0482xv[] c0482xvArr = (C0482xv[]) this.JU.values().toArray(new C0482xv[this.JU.size()]);
                    int length = c0482xvArr.length;
                    for (int i38 = 0; i38 < length; i38 = (i38 & 1) + (i38 | 1)) {
                        C0482xv c0482xv4 = c0482xvArr[i38];
                        if (c0482xv4.bU != null) {
                            c0482xv4.bU.UQ();
                        }
                    }
                    BU(this);
                    this.KU.close();
                    this.KU = null;
                    this.PU = true;
                    return null;
                }
            case 1317:
                synchronized (this) {
                    if (!this.VU) {
                        return null;
                    }
                    EXz(133911, new Object[0]);
                    BU(this);
                    this.KU.flush();
                    return null;
                }
            default:
                return null;
        }
    }

    private InterfaceC0229Jw KU() throws FileNotFoundException {
        return (InterfaceC0229Jw) EXz(15466, new Object[0]);
    }

    public static synchronized C0243Ov PU(C0501yv c0501yv, String str, long j) throws IOException {
        return (C0243Ov) tXz(324462, c0501yv, str, Long.valueOf(j));
    }

    public static synchronized void jU(C0501yv c0501yv, C0243Ov c0243Ov, boolean z) throws IOException {
        tXz(293564, c0501yv, c0243Ov, Boolean.valueOf(z));
    }

    public static boolean ke(C0501yv c0501yv, C0482xv c0482xv) throws IOException {
        return ((Boolean) tXz(17, c0501yv, c0482xv)).booleanValue();
    }

    private void pU(String str) throws IOException {
        EXz(185418, str);
    }

    public static synchronized void qU(C0501yv c0501yv) throws IOException {
        tXz(345070, c0501yv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v157, types: [int] */
    /* JADX WARN: Type inference failed for: r0v249, types: [int] */
    /* JADX WARN: Type inference failed for: r0v39, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [qe.yv] */
    public static Object tXz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 10:
                C0501yv c0501yv = (C0501yv) objArr[0];
                while (c0501yv.gU > c0501yv.bU) {
                    ke(c0501yv, c0501yv.JU.values().iterator().next());
                }
                c0501yv.QU = false;
                return null;
            case 11:
            case 16:
            case 18:
            case 19:
            default:
                return null;
            case 12:
                ?? r2 = (C0501yv) objArr[0];
                String str = (String) objArr[1];
                long jLongValue = ((Long) objArr[2]).longValue();
                synchronized (r2) {
                    r2.PWU();
                    r2.EXz(133911, new Object[0]);
                    r2.EXz(303869, str);
                    C0482xv c0482xv = r2.JU.get(str);
                    RunnableC0251Qv runnableC0251Qv = null;
                    if (jLongValue == -1 || (c0482xv != null && c0482xv.UU == jLongValue)) {
                        if (c0482xv != null && c0482xv.bU != null) {
                            return null;
                        }
                        if (r2.QU) {
                            r2.jU.execute(r2.pU);
                            return null;
                        }
                        InterfaceC0229Jw interfaceC0229Jw = r2.KU;
                        int iUU = GZ.UU();
                        short s = (short) ((iUU | 25652) & ((~iUU) | (~25652)));
                        int[] iArr = new int["!'14:".length()];
                        Xr xr = new Xr("!'14:");
                        short s2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + s2));
                            s2 = (s2 & 1) + (s2 | 1);
                        }
                        interfaceC0229Jw.mCU(new String(iArr, 0, s2)).DCU(32).mCU(str).DCU(10);
                        r2.KU.flush();
                        if (r2.vU) {
                            return null;
                        }
                        if (c0482xv == null) {
                            c0482xv = new C0482xv(r2, str, runnableC0251Qv);
                            r2.JU.put(str, c0482xv);
                        }
                        C0243Ov c0243Ov = new C0243Ov(r2, c0482xv, runnableC0251Qv);
                        c0482xv.bU = c0243Ov;
                        return c0243Ov;
                    }
                    return null;
                }
            case 13:
                C0501yv c0501yv2 = (C0501yv) objArr[0];
                int i2 = c0501yv2.UU;
                return Boolean.valueOf(i2 >= 2000 && i2 >= c0501yv2.JU.size());
            case 14:
                C0501yv c0501yv3 = (C0501yv) objArr[0];
                C0243Ov c0243Ov2 = (C0243Ov) objArr[1];
                boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                synchronized (c0501yv3) {
                    C0482xv c0482xv2 = c0243Ov2.kU;
                    if (c0482xv2.bU != c0243Ov2) {
                        throw new IllegalStateException();
                    }
                    int i3 = 0;
                    if (zBooleanValue && !c0482xv2.kU) {
                        for (int i4 = 0; i4 < c0501yv3.XU; i4 = (i4 & 1) + (i4 | 1)) {
                            if (!c0243Ov2.gU[i4]) {
                                c0243Ov2.UQ();
                                throw new IllegalStateException(ServiceConnectionC0361kT.XU(")ATJX\u007fDTHEYKK\bNX_^f\u000eSYU`\u001ah\u0015Yi]Zn`\u001cs_kuf\"isw&pvmo\u0004,", (short) (C0333iU.UU() ^ 27843), (short) (C0333iU.UU() ^ 19325)) + i4);
                            }
                            if (!((Boolean) c0501yv3.IU.mnz(489628, c0482xv2.vU[i4])).booleanValue()) {
                                c0243Ov2.UQ();
                                return null;
                            }
                        }
                    }
                    while (i3 < c0501yv3.XU) {
                        File file = c0482xv2.vU[i3];
                        if (!zBooleanValue) {
                            c0501yv3.IU.svU(file);
                        } else if (((Boolean) c0501yv3.IU.mnz(257878, file)).booleanValue()) {
                            File file2 = c0482xv2.PU[i3];
                            c0501yv3.IU.jcU(file, file2);
                            long j = c0482xv2.KU[i3];
                            long jLongValue2 = ((Long) c0501yv3.IU.mnz(111038, file2)).longValue();
                            c0482xv2.KU[i3] = jLongValue2;
                            long j2 = c0501yv3.gU - j;
                            c0501yv3.gU = (j2 & jLongValue2) + (j2 | jLongValue2);
                        }
                        int i5 = 1;
                        while (i5 != 0) {
                            int i6 = i3 ^ i5;
                            i5 = (i3 & i5) << 1;
                            i3 = i6;
                        }
                    }
                    int i7 = c0501yv3.UU;
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i7 ^ i8;
                        i8 = (i7 & i8) << 1;
                        i7 = i9;
                    }
                    c0501yv3.UU = i7;
                    c0482xv2.bU = null;
                    boolean z = true;
                    if ((-1) - (((-1) - (c0482xv2.kU ? 1 : 0)) & ((-1) - (zBooleanValue ? 1 : 0))) != 1) {
                        z = false;
                    }
                    if (z) {
                        c0482xv2.kU = true;
                        InterfaceC0229Jw interfaceC0229Jw2 = c0501yv3.KU;
                        int iUU2 = GZ.UU();
                        short s3 = (short) ((iUU2 | 4802) & ((~iUU2) | (~4802)));
                        int iUU3 = GZ.UU();
                        short s4 = (short) ((iUU3 | 16170) & ((~iUU3) | (~16170)));
                        int[] iArr2 = new int["\b\b\u0014\u0003^".length()];
                        Xr xr2 = new Xr("\b\b\u0014\u0003^");
                        int i10 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            int i11 = i10 * s4;
                            int i12 = (i11 | s3) & ((~i11) | (~s3));
                            while (iBj != 0) {
                                int i13 = i12 ^ iBj;
                                iBj = (i12 & iBj) << 1;
                                i12 = i13;
                            }
                            iArr2[i10] = abstractC0283bUUU2.kj(i12);
                            i10++;
                        }
                        interfaceC0229Jw2.mCU(new String(iArr2, 0, i10)).DCU(32);
                        c0501yv3.KU.mCU(c0482xv2.gU);
                        c0482xv2.ZsU(c0501yv3.KU);
                        c0501yv3.KU.DCU(10);
                        if (zBooleanValue) {
                            long j3 = c0501yv3.kU;
                            c0501yv3.kU = 1 + j3;
                            c0482xv2.UU = j3;
                        }
                    } else {
                        c0501yv3.JU.remove(c0482xv2.gU);
                        InterfaceC0229Jw interfaceC0229Jw3 = c0501yv3.KU;
                        int iUU4 = qd.UU();
                        interfaceC0229Jw3.mCU(C0520zr.VU("7QG=,v", (short) ((iUU4 | (-22264)) & ((~iUU4) | (~(-22264)))))).DCU(32);
                        c0501yv3.KU.mCU(c0482xv2.gU);
                        c0501yv3.KU.DCU(10);
                    }
                    c0501yv3.KU.flush();
                    if (c0501yv3.gU > c0501yv3.bU || ((Boolean) tXz(339913, c0501yv3)).booleanValue()) {
                        c0501yv3.jU.execute(c0501yv3.pU);
                    }
                    return null;
                }
            case 15:
                ZV zv = (ZV) objArr[0];
                File file3 = (File) objArr[1];
                int iIntValue = ((Integer) objArr[2]).intValue();
                int iIntValue2 = ((Integer) objArr[3]).intValue();
                long jLongValue3 = ((Long) objArr[4]).longValue();
                if (jLongValue3 > 0) {
                    if (iIntValue2 <= 0) {
                        int iUU5 = GZ.UU();
                        throw new IllegalArgumentException(C0317gZ.KU("`JT\\K(SXPU\u007f\u001b\u001b|\f", (short) ((iUU5 | 13382) & ((~iUU5) | (~13382)))));
                    }
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                    int iUU6 = KK.UU();
                    return new C0501yv(zv, file3, iIntValue, iIntValue2, jLongValue3, new ThreadPoolExecutor(0, 1, 60L, timeUnit, linkedBlockingQueue, (ThreadFactory) C0269Yv.nBz(463528, ServiceConnectionC0361kT.gU("^yU\u0001\u007fz)LpypPuwDabfb", (short) ((iUU6 | (-7157)) & ((~iUU6) | (~(-7157))))), true)));
                }
                int iUU7 = GZ.UU();
                short s5 = (short) ((iUU7 | 16852) & ((~iUU7) | (~16852)));
                int[] iArr3 = new int["vk\u0004_v\tt0MO3D".length()];
                Xr xr3 = new Xr("vk\u0004_v\tt0MO3D");
                short s6 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    int i14 = (s5 | s6) & ((~s5) | (~s6));
                    while (iBj2 != 0) {
                        int i15 = i14 ^ iBj2;
                        iBj2 = (i14 & iBj2) << 1;
                        i14 = i15;
                    }
                    iArr3[s6] = abstractC0283bUUU3.kj(i14);
                    s6 = (s6 & 1) + (s6 | 1);
                }
                throw new IllegalArgumentException(new String(iArr3, 0, s6));
            case 17:
                C0501yv c0501yv4 = (C0501yv) objArr[0];
                C0482xv c0482xv3 = (C0482xv) objArr[1];
                if (c0482xv3.bU != null) {
                    c0482xv3.bU.bU = true;
                }
                for (int i16 = 0; i16 < c0501yv4.XU; i16 = (i16 & 1) + (i16 | 1)) {
                    c0501yv4.IU.svU(c0482xv3.PU[i16]);
                    c0501yv4.gU -= c0482xv3.KU[i16];
                    c0482xv3.KU[i16] = 0;
                }
                int i17 = c0501yv4.UU;
                int i18 = 1;
                while (i18 != 0) {
                    int i19 = i17 ^ i18;
                    i18 = (i17 & i18) << 1;
                    i17 = i19;
                }
                c0501yv4.UU = i17;
                InterfaceC0229Jw interfaceC0229Jw4 = c0501yv4.KU;
                int iUU8 = GZ.UU();
                interfaceC0229Jw4.mCU(C0290cX.uU("D6=>D2", (short) (((~17855) & iUU8) | ((~iUU8) & 17855)), (short) (GZ.UU() ^ 21772))).DCU(32).mCU(c0482xv3.gU).DCU(10);
                c0501yv4.JU.remove(c0482xv3.gU);
                if (((Boolean) tXz(339913, c0501yv4)).booleanValue()) {
                    c0501yv4.jU.execute(c0501yv4.pU);
                }
                return true;
            case 20:
                C0501yv c0501yv5 = (C0501yv) objArr[0];
                synchronized (c0501yv5) {
                    InterfaceC0229Jw interfaceC0229Jw5 = c0501yv5.KU;
                    if (interfaceC0229Jw5 != null) {
                        interfaceC0229Jw5.close();
                    }
                    InterfaceC0229Jw interfaceC0229Jw6 = (InterfaceC0229Jw) HV.Jdz(288405, c0501yv5.IU.bCU(c0501yv5.qU));
                    try {
                        int iUU9 = Xe.UU();
                        interfaceC0229Jw6.mCU(Lq.xU("@\u0005\u000e1X\b`\u001c5\u001bSO@H\u001c^RG\\V\u0018p[", (short) (((~(-31139)) & iUU9) | ((~iUU9) & (-31139))))).DCU(10);
                        int iUU10 = C0478xe.UU();
                        short s7 = (short) (((~(-19909)) & iUU10) | ((~iUU10) & (-19909)));
                        short sUU = (short) (C0478xe.UU() ^ (-18764));
                        int[] iArr4 = new int["X".length()];
                        Xr xr4 = new Xr("X");
                        int i20 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj3 = abstractC0283bUUU4.bj(iHm4);
                            short s8 = C0495yd.UU[i20 % C0495yd.UU.length];
                            int i21 = i20 * sUU;
                            int i22 = s7;
                            while (i22 != 0) {
                                int i23 = i21 ^ i22;
                                i22 = (i21 & i22) << 1;
                                i21 = i23;
                            }
                            iArr4[i20] = abstractC0283bUUU4.kj(iBj3 - (s8 ^ i21));
                            i20++;
                        }
                        interfaceC0229Jw6.mCU(new String(iArr4, 0, i20)).DCU(10);
                        interfaceC0229Jw6.hCU(c0501yv5.xU).DCU(10);
                        interfaceC0229Jw6.hCU(c0501yv5.XU).DCU(10);
                        interfaceC0229Jw6.DCU(10);
                        for (C0482xv c0482xv4 : c0501yv5.JU.values()) {
                            if (c0482xv4.bU != null) {
                                int iUU11 = GZ.UU();
                                short s9 = (short) ((iUU11 | 21919) & ((~iUU11) | (~21919)));
                                int[] iArr5 = new int["X^hkq".length()];
                                Xr xr5 = new Xr("X^hkq");
                                short s10 = 0;
                                while (xr5.zm()) {
                                    int iHm5 = xr5.hm();
                                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                    iArr5[s10] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((s9 & s10) + (s9 | s10)));
                                    s10 = (s10 & 1) + (s10 | 1);
                                }
                                interfaceC0229Jw6.mCU(new String(iArr5, 0, s10)).DCU(32);
                                interfaceC0229Jw6.mCU(c0482xv4.gU);
                                interfaceC0229Jw6.DCU(10);
                            } else {
                                int iUU12 = GZ.UU();
                                short s11 = (short) ((iUU12 | 12424) & ((~iUU12) | (~12424)));
                                int iUU13 = GZ.UU();
                                interfaceC0229Jw6.mCU(ServiceConnectionC0361kT.XU("\u0015\u001f\u0019\u0016$", s11, (short) ((iUU13 | 24244) & ((~iUU13) | (~24244))))).DCU(32);
                                interfaceC0229Jw6.mCU(c0482xv4.gU);
                                c0482xv4.ZsU(interfaceC0229Jw6);
                                interfaceC0229Jw6.DCU(10);
                            }
                        }
                        interfaceC0229Jw6.close();
                        if (((Boolean) c0501yv5.IU.mnz(324828, c0501yv5.BU)).booleanValue()) {
                            c0501yv5.IU.jcU(c0501yv5.BU, c0501yv5.GU);
                        }
                        c0501yv5.IU.jcU(c0501yv5.qU, c0501yv5.BU);
                        c0501yv5.IU.svU(c0501yv5.GU);
                        c0501yv5.KU = c0501yv5.KU();
                        c0501yv5.vU = false;
                    } catch (Throwable th) {
                        interfaceC0229Jw6.close();
                        throw th;
                    }
                }
                return null;
        }
    }

    public synchronized boolean CWU(String str) throws IOException {
        return ((Boolean) EXz(324455, str)).booleanValue();
    }

    public synchronized C0265Xv KWU(String str) throws IOException {
        return (C0265Xv) EXz(46352, str);
    }

    public synchronized void PWU() throws IOException {
        EXz(494403, new Object[0]);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        EXz(31744, new Object[0]);
    }

    public synchronized Iterator<C0265Xv> fWU() throws IOException {
        return (Iterator) EXz(51507, new Object[0]);
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        EXz(78567, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return EXz(i, objArr);
    }

    public void sWU() throws IOException {
        EXz(406851, new Object[0]);
    }
}
