package qe;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.internal.framed.ErrorCode;

/* renamed from: qe.yc, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0494yc implements Closeable {
    private static final int Ke = 16777216;
    static final /* synthetic */ boolean Qe = false;
    public static final ExecutorService ze;
    final JH BU;
    public final C0305fN GU;
    public final Map<Integer, ZC> IU;
    public final boolean JU;
    public int KU;
    public int PU;
    public boolean QU;
    public long UU;
    public final ExecutorService Ue;
    public Map<Integer, C0359kN> VU;
    public final Socket XU;
    public final AbstractC0263Xc Ze;
    public long bU;
    public int gU;
    public final Set<Integer> iU;
    public final String jU;
    public C0305fN kU;
    public final InterfaceC0294dN ke;
    public final InterfaceC0516zc pU;
    final InterfaceC0313gN qU;
    public final Protocol uU;
    public long vU;
    public boolean xU;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        int iUU = ZK.UU();
        short s = (short) (((~19929) & iUU) | ((~iUU) & 19929));
        int iUU2 = ZK.UU();
        ze = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, (ThreadFactory) C0269Yv.nBz(463528, C0290cX.uU("f\u0002]\t\b\u00031V\u0002ozqoMxvukhxlqo", s, (short) (((~19235) & iUU2) | ((~iUU2) & 19235))), true));
    }

    private C0494yc(C0476xc c0476xc) throws IOException {
        this.IU = new HashMap();
        this.vU = System.nanoTime();
        this.bU = 0L;
        this.kU = new C0305fN();
        C0305fN c0305fN = new C0305fN();
        this.GU = c0305fN;
        this.QU = false;
        this.iU = new LinkedHashSet();
        Protocol protocol = c0476xc.kU;
        this.uU = protocol;
        this.ke = c0476xc.PU;
        boolean z = c0476xc.VU;
        this.JU = z;
        this.Ze = c0476xc.KU;
        this.PU = c0476xc.VU ? 1 : 2;
        if (c0476xc.VU && protocol == Protocol.HTTP_2) {
            this.PU += 2;
        }
        this.KU = c0476xc.VU ? 1 : 2;
        if (c0476xc.VU) {
        }
        String str = c0476xc.UU;
        this.jU = str;
        LH lh = null;
        if (protocol == Protocol.HTTP_2) {
            this.qU = new C0302ew();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            int iUU = C0333iU.UU();
            this.Ue = new ThreadPoolExecutor(0, 1, 60L, timeUnit, linkedBlockingQueue, (ThreadFactory) C0269Yv.nBz(463528, String.format(C0470xS.kU("\u0005\"\u007f-.+[a1^\u001065+c\u0014(:-;@0>", (short) (((~29405) & iUU) | ((~iUU) & 29405))), str), true));
        } else {
            if (protocol != Protocol.SPDY_3) {
                throw new AssertionError(protocol);
            }
            this.qU = new C0247Pw();
            this.Ue = null;
        }
        this.UU = ((Integer) c0305fN.mnz(303858, 65536)).intValue();
        this.XU = c0476xc.bU;
        this.pU = (InterfaceC0516zc) this.qU.mnz(366043, c0476xc.gU, Boolean.valueOf(z));
        JH jh = new JH(this, (InterfaceC0231Kc) this.qU.mnz(256107, c0476xc.vU, Boolean.valueOf(z)), lh);
        this.BU = jh;
        new Thread(jh).start();
    }

    public /* synthetic */ C0494yc(C0476xc c0476xc, LH lh) throws IOException {
        this(c0476xc);
    }

    public static void BU(C0494yc c0494yc, int i, List list) throws IOException {
        aXz(484119, c0494yc, Integer.valueOf(i), list);
    }

    private void GU(int i, List<C0355kC> list, boolean z) throws IOException {
        jXz(504726, Integer.valueOf(i), list, Boolean.valueOf(z));
    }

    public static void JU(C0494yc c0494yc, ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        aXz(293570, c0494yc, errorCode, errorCode2);
    }

    public static ZC QU(C0494yc c0494yc, int i, List list, boolean z, boolean z2) throws IOException {
        return (ZC) aXz(10321, c0494yc, Integer.valueOf(i), list, Boolean.valueOf(z), Boolean.valueOf(z2));
    }

    public static void Qe(C0494yc c0494yc, boolean z, int i, int i2, C0359kN c0359kN) throws IOException {
        aXz(329622, c0494yc, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), c0359kN);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object aXz(int r17, java.lang.Object... r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 684
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0494yc.aXz(int, java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v114, types: [int] */
    private Object jXz(int i, Object... objArr) throws IOException {
        long j;
        ZC zc;
        boolean z;
        int i2;
        int size;
        int i3;
        ZC zcRemove;
        int iMin;
        long j2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                this.pU.flush();
                return null;
            case 2:
                synchronized (this) {
                    j = this.vU;
                }
                return Long.valueOf(j);
            case 3:
                int iIntValue = ((Integer) objArr[0]).intValue();
                synchronized (this) {
                    zc = this.IU.get(Integer.valueOf(iIntValue));
                }
                return zc;
            case 4:
                synchronized (this) {
                    z = this.vU != Long.MAX_VALUE;
                }
                return Boolean.valueOf(z);
            case 5:
                synchronized (this) {
                    C0305fN c0305fN = this.GU;
                    int i4 = c0305fN.kU;
                    i2 = (i4 + 16) - (i4 | 16) != 0 ? c0305fN.gU[4] : Integer.MAX_VALUE;
                }
                return Integer.valueOf(i2);
            case 6:
                synchronized (this) {
                    size = this.IU.size();
                }
                return Integer.valueOf(size);
            case 7:
                C0359kN c0359kN = new C0359kN();
                synchronized (this) {
                    if (this.xU) {
                        short sUU = (short) (C0478xe.UU() ^ (-6933));
                        int iUU = C0478xe.UU();
                        short s = (short) (((~(-13550)) & iUU) | ((~iUU) & (-13550)));
                        int[] iArr = new int["$#g91U58".length()];
                        Xr xr = new Xr("$#g91U58");
                        short s2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                            int i5 = (s2 * s) + sUU;
                            iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i5) & s3) | ((~s3) & i5)));
                            int i6 = 1;
                            while (i6 != 0) {
                                int i7 = s2 ^ i6;
                                i6 = (s2 & i6) << 1;
                                s2 = i7 == true ? 1 : 0;
                            }
                        }
                        throw new IOException(new String(iArr, 0, s2));
                    }
                    i3 = this.KU;
                    this.KU = 2 + i3;
                    if (this.VU == null) {
                        this.VU = new HashMap();
                    }
                    this.VU.put(Integer.valueOf(i3), c0359kN);
                }
                Qe(this, false, i3, 1330343787, c0359kN);
                return c0359kN;
            case 8:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                List list = (List) objArr[1];
                boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.JU) {
                    int iUU2 = GZ.UU();
                    throw new IllegalStateException(ServiceConnectionC0361kT.XU("W\u0002\u007f|\u0007\u000e:~}\f\r\u000f\u0015A\u0013\u0019\u0018\u000eF\u001a\u000e\u001b \u0011 \"\"]", (short) (((~24841) & iUU2) | ((~iUU2) & 24841)), (short) (GZ.UU() ^ 18272)));
                }
                if (this.uU == Protocol.HTTP_2) {
                    return QU(this, iIntValue2, list, zBooleanValue, false);
                }
                int iUU3 = qd.UU();
                short s4 = (short) (((~(-12735)) & iUU3) | ((~iUU3) & (-12735)));
                int[] iArr2 = new int["PSQWSHUS\b\n'\u000b4AB?O#".length()];
                Xr xr2 = new Xr("PSQWSHUS\b\n'\u000b4AB?O#");
                short s5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[s5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s4 & s5) + (s4 | s5)));
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = s5 ^ i8;
                        i8 = (s5 & i8) << 1;
                        s5 = i9 == true ? 1 : 0;
                    }
                }
                throw new IllegalStateException(new String(iArr2, 0, s5));
            case 9:
                int iIntValue3 = ((Integer) objArr[0]).intValue();
                synchronized (this) {
                    zcRemove = this.IU.remove(Integer.valueOf(iIntValue3));
                    if (zcRemove != null && this.IU.isEmpty()) {
                        jXz(334778, true);
                    }
                    notifyAll();
                }
                return zcRemove;
            case 10:
                C0305fN c0305fN2 = (C0305fN) objArr[0];
                synchronized (this.pU) {
                    synchronized (this) {
                        if (this.xU) {
                            short sUU2 = (short) (qd.UU() ^ (-30400));
                            int iUU4 = qd.UU();
                            short s6 = (short) (((~(-16600)) & iUU4) | ((~iUU4) & (-16600)));
                            int[] iArr3 = new int["\b\u0013.CHo\b\u000e".length()];
                            Xr xr3 = new Xr("\b\u0013.CHo\b\u000e");
                            short s7 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                                int i10 = (s7 * s6) ^ sUU2;
                                while (iBj2 != 0) {
                                    int i11 = i10 ^ iBj2;
                                    iBj2 = (i10 & iBj2) << 1;
                                    i10 = i11;
                                }
                                iArr3[s7] = abstractC0283bUUU3.kj(i10);
                                int i12 = 1;
                                while (i12 != 0) {
                                    int i13 = s7 ^ i12;
                                    i12 = (s7 & i12) << 1;
                                    s7 = i13 == true ? 1 : 0;
                                }
                            }
                            throw new IOException(new String(iArr3, 0, s7));
                        }
                        this.kU.mnz(159664, c0305fN2);
                        this.pU.eCU(c0305fN2);
                    }
                }
                return null;
            case 11:
                ErrorCode errorCode = (ErrorCode) objArr[0];
                synchronized (this.pU) {
                    synchronized (this) {
                        if (!this.xU) {
                            this.xU = true;
                            this.pU.TvU(this.gU, errorCode, C0269Yv.kU);
                        }
                    }
                }
                return null;
            case 12:
                int iIntValue4 = ((Integer) objArr[0]).intValue();
                boolean zBooleanValue2 = ((Boolean) objArr[1]).booleanValue();
                C0431tL c0431tL = (C0431tL) objArr[2];
                long jLongValue = ((Long) objArr[3]).longValue();
                if (jLongValue == 0) {
                    this.pU.gvU(zBooleanValue2, iIntValue4, c0431tL, 0);
                    return null;
                }
                while (jLongValue > 0) {
                    synchronized (this) {
                        while (true) {
                            try {
                                long j3 = this.UU;
                                if (j3 > 0) {
                                    iMin = Math.min((int) Math.min(jLongValue, j3), ((Integer) this.pU.mnz(61561, new Object[0])).intValue());
                                    j2 = iMin;
                                    this.UU -= j2;
                                } else {
                                    if (!this.IU.containsKey(Integer.valueOf(iIntValue4))) {
                                        int iUU5 = qd.UU();
                                        short s8 = (short) (((~(-21504)) & iUU5) | ((~iUU5) & (-21504)));
                                        int[] iArr4 = new int["Z\u0003nX3i}(i#\u001f9h".length()];
                                        Xr xr4 = new Xr("Z\u0003nX3i}(i#\u001f9h");
                                        short s9 = 0;
                                        while (xr4.zm()) {
                                            int iHm4 = xr4.hm();
                                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                            int iBj3 = abstractC0283bUUU4.bj(iHm4);
                                            short s10 = C0495yd.UU[s9 % C0495yd.UU.length];
                                            int i14 = s8 + s9;
                                            iArr4[s9] = abstractC0283bUUU4.kj(iBj3 - ((s10 | i14) & ((~s10) | (~i14))));
                                            s9 = (s9 & 1) + (s9 | 1);
                                        }
                                        throw new IOException(new String(iArr4, 0, s9));
                                    }
                                    wait();
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                    }
                    jLongValue -= j2;
                    this.pU.gvU(zBooleanValue2 && jLongValue == 0, iIntValue4, c0431tL, iMin);
                }
                return null;
            case 13:
                this.pU.YcU(((Integer) objArr[0]).intValue(), (ErrorCode) objArr[1]);
                return null;
            case 14:
                int iIntValue5 = ((Integer) objArr[0]).intValue();
                ErrorCode errorCode2 = (ErrorCode) objArr[1];
                ExecutorService executorService = ze;
                Object[] objArr2 = {this.jU, Integer.valueOf(iIntValue5)};
                int iUU6 = Bf.UU();
                short s11 = (short) ((iUU6 | (-24669)) & ((~iUU6) | (~(-24669))));
                int[] iArr5 = new int["WrNyxs\"&s\u001fqqn`[f\u0018\u001cZ".length()];
                Xr xr5 = new Xr("WrNyxs\"&s\u001fqqn`[f\u0018\u001cZ");
                short s12 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj4 = abstractC0283bUUU5.bj(iHm5);
                    int i15 = (s11 & s12) + (s11 | s12);
                    iArr5[s12] = abstractC0283bUUU5.kj((i15 & iBj4) + (i15 | iBj4));
                    int i16 = 1;
                    while (i16 != 0) {
                        int i17 = s12 ^ i16;
                        i16 = (s12 & i16) << 1;
                        s12 = i17 == true ? 1 : 0;
                    }
                }
                executorService.submit(new LH(this, new String(iArr5, 0, s12), objArr2, iIntValue5, errorCode2));
                return null;
            case 15:
                int iIntValue6 = ((Integer) objArr[0]).intValue();
                long jLongValue2 = ((Long) objArr[1]).longValue();
                ExecutorService executorService2 = ze;
                Object[] objArr3 = {this.jU, Integer.valueOf(iIntValue6)};
                int iUU7 = ZK.UU();
                executorService2.execute(new C0505zH(this, C0317gZ.KU("\u00161\r872`\u0017(,!+2Y\u000e(\u001b\u0017)\u0019RV$O\"\"\u001f\u0011\f\u0017HL\u000b", (short) (((~18130) & iUU7) | ((~iUU7) & 18130))), objArr3, iIntValue6, jLongValue2));
                return null;
            case 25:
                int iIntValue7 = ((Integer) objArr[0]).intValue();
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) objArr[1];
                int iIntValue8 = ((Integer) objArr[2]).intValue();
                boolean zBooleanValue3 = ((Boolean) objArr[3]).booleanValue();
                C0431tL c0431tL2 = new C0431tL();
                long j4 = iIntValue8;
                interfaceC0353jw.icU(j4);
                interfaceC0353jw.wcU(c0431tL2, j4);
                if (c0431tL2.UU == j4) {
                    ExecutorService executorService3 = this.Ue;
                    Object[] objArr4 = {this.jU, Integer.valueOf(iIntValue7)};
                    short sUU3 = (short) (KK.UU() ^ (-1639));
                    int[] iArr6 = new int["y\u0015t #\u001ePT&Q\u0005)*\u001eX{{\u000e}vC\u0011}".length()];
                    Xr xr6 = new Xr("y\u0015t #\u001ePT&Q\u0005)*\u001eX{{\u000e}vC\u0011}");
                    int i18 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        iArr6[i18] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - (((~i18) & sUU3) | ((~sUU3) & i18)));
                        i18 = (i18 & 1) + (i18 | 1);
                    }
                    executorService3.execute(new XH(this, new String(iArr6, 0, i18), objArr4, iIntValue7, c0431tL2, iIntValue8, zBooleanValue3));
                    return null;
                }
                StringBuilder sbAppend = new StringBuilder().append(c0431tL2.UU);
                int iUU8 = ZK.UU();
                short s13 = (short) ((iUU8 | 27891) & ((~iUU8) | (~27891)));
                short sUU4 = (short) (ZK.UU() ^ 19791);
                int[] iArr7 = new int["\b!y\u0005".length()];
                Xr xr7 = new Xr("\b!y\u0005");
                short s14 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    iArr7[s14] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - ((s14 * sUU4) ^ s13));
                    int i19 = 1;
                    while (i19 != 0) {
                        int i20 = s14 ^ i19;
                        i19 = (s14 & i19) << 1;
                        s14 = i20 == true ? 1 : 0;
                    }
                }
                throw new IOException(sbAppend.append(new String(iArr7, 0, s14)).append(iIntValue8).toString());
            case 26:
                int iIntValue9 = ((Integer) objArr[0]).intValue();
                List list2 = (List) objArr[1];
                boolean zBooleanValue4 = ((Boolean) objArr[2]).booleanValue();
                ExecutorService executorService4 = this.Ue;
                Object[] objArr5 = {this.jU, Integer.valueOf(iIntValue9)};
                int iUU9 = Bf.UU();
                short s15 = (short) ((iUU9 | (-19975)) & ((~iUU9) | (~(-19975))));
                int iUU10 = Bf.UU();
                executorService4.execute(new C0467xH(this, C0368kv.BU("B_=jkh\u0019\u001fn\u001cMsrh!Jheiky{d/~i", s15, (short) (((~(-13966)) & iUU10) | ((~iUU10) & (-13966)))), objArr5, iIntValue9, list2, zBooleanValue4));
                return null;
            case 27:
                int iIntValue10 = ((Integer) objArr[0]).intValue();
                ErrorCode errorCode3 = (ErrorCode) objArr[1];
                ExecutorService executorService5 = this.Ue;
                Object[] objArr6 = {this.jU, Integer.valueOf(iIntValue10)};
                int iUU11 = ZK.UU();
                short s16 = (short) (((~19883) & iUU11) | ((~iUU11) & 19883));
                int[] iArr8 = new int["ZuQ|{v%)v\"Qurf\u001dN`m^lR\u001bhQ".length()];
                Xr xr8 = new Xr("ZuQ|{v%)v\"Qurf\u001dN`m^lR\u001bhQ");
                int i21 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int iBj5 = abstractC0283bUUU8.bj(iHm8);
                    int i22 = (s16 & s16) + (s16 | s16);
                    int i23 = s16;
                    while (i23 != 0) {
                        int i24 = i22 ^ i23;
                        i23 = (i22 & i23) << 1;
                        i22 = i24;
                    }
                    int i25 = i22 + i21;
                    while (iBj5 != 0) {
                        int i26 = i25 ^ iBj5;
                        iBj5 = (i25 & iBj5) << 1;
                        i25 = i26;
                    }
                    iArr8[i21] = abstractC0283bUUU8.kj(i25);
                    i21++;
                }
                executorService5.execute(new C0485yH(this, new String(iArr8, 0, i21), objArr6, iIntValue10, errorCode3));
                return null;
            case 28:
                boolean zBooleanValue5 = ((Boolean) objArr[0]).booleanValue();
                synchronized (this) {
                    this.vU = zBooleanValue5 ? System.nanoTime() : Long.MAX_VALUE;
                }
                return null;
            case 29:
                boolean zBooleanValue6 = ((Boolean) objArr[0]).booleanValue();
                int iIntValue11 = ((Integer) objArr[1]).intValue();
                int iIntValue12 = ((Integer) objArr[2]).intValue();
                C0359kN c0359kN2 = (C0359kN) objArr[3];
                ExecutorService executorService6 = ze;
                Object[] objArr7 = {this.jU, Integer.valueOf(iIntValue11), Integer.valueOf(iIntValue12)};
                int iUU12 = Xe.UU();
                executorService6.execute(new QH(this, Lq.xU("+l}OY3<\u000b5rCX-2p\u0015Ee_\"h.\u000b", (short) (((~(-5392)) & iUU12) | ((~iUU12) & (-5392)))), objArr7, zBooleanValue6, iIntValue11, iIntValue12, c0359kN2));
                return null;
            case 844:
                JU(this, ErrorCode.NO_ERROR, ErrorCode.CANCEL);
                return null;
            default:
                return null;
        }
    }

    private void pU(int i, InterfaceC0353jw interfaceC0353jw, int i2, boolean z) throws IOException {
        jXz(504725, Integer.valueOf(i), interfaceC0353jw, Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public ZC FsU(int i, List<C0355kC> list, boolean z) throws IOException {
        return (ZC) jXz(180258, Integer.valueOf(i), list, Boolean.valueOf(z));
    }

    public C0359kN GsU() throws IOException {
        return (C0359kN) jXz(494407, new Object[0]);
    }

    public void JsU(int i, ErrorCode errorCode) throws IOException {
        jXz(494413, Integer.valueOf(i), errorCode);
    }

    public void MsU(C0305fN c0305fN) throws IOException {
        jXz(200860, c0305fN);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        jXz(381944, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return jXz(i, objArr);
    }

    public void osU(ErrorCode errorCode) throws IOException {
        jXz(200861, errorCode);
    }

    public void qsU() throws IOException {
        jXz(386251, new Object[0]);
    }

    public void tsU(int i, boolean z, C0431tL c0431tL, long j) throws IOException {
        jXz(272962, Integer.valueOf(i), Boolean.valueOf(z), c0431tL, Long.valueOf(j));
    }
}
