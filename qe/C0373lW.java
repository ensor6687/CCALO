package qe;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* renamed from: qe.lW, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0373lW {
    static final /* synthetic */ boolean VU = false;
    public static final Executor vU;
    public final Runnable KU;
    public final Deque<C0483xw> PU;
    public boolean UU;
    public final C0352jv bU;
    public final long gU;
    public final int kU;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 23802) & ((~iUU) | (~23802)));
        int[] iArr = new int["=Z4a^[\b,eebZUgY`L/KLF".length()];
        Xr xr = new Xr("=Z4a^[\b,eebZUgY`L/KLF");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s | i) & ((~s) | (~i))));
            i++;
        }
        vU = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, (ThreadFactory) C0269Yv.nBz(463528, new String(iArr, 0, i), true));
    }

    public C0373lW() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public C0373lW(int i, long j, TimeUnit timeUnit) {
        this.KU = new QW(this);
        this.PU = new ArrayDeque();
        this.bU = new C0352jv();
        this.kU = i;
        this.gU = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-22284)) & ((~iUU) | (~(-22284))));
        int iUU2 = Bf.UU();
        throw new IllegalArgumentException(LK.qU("\rkYN|\u000e4\u001f\u007fL[B^K&\u001az\u001agN\u000f\tx@", s, (short) (((~(-6032)) & iUU2) | ((~iUU2) & (-6032)))) + j);
    }

    private Object vTz(int i, Object... objArr) {
        long j;
        boolean z;
        int size;
        int i2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                long jLongValue = ((Long) objArr[0]).longValue();
                synchronized (this) {
                    C0483xw c0483xw = null;
                    long j2 = Long.MIN_VALUE;
                    int i3 = 0;
                    int i4 = 0;
                    for (C0483xw c0483xw2 : this.PU) {
                        if (((Integer) vTz(272961, c0483xw2, Long.valueOf(jLongValue))).intValue() > 0) {
                            i4++;
                        } else {
                            int i5 = 1;
                            while (i5 != 0) {
                                int i6 = i3 ^ i5;
                                i5 = (i3 & i5) << 1;
                                i3 = i6;
                            }
                            long j3 = jLongValue - c0483xw2.gU;
                            if (j3 > j2) {
                                c0483xw = c0483xw2;
                                j2 = j3;
                            }
                        }
                    }
                    j = this.gU;
                    if (j2 >= j || i3 > this.kU) {
                        this.PU.remove(c0483xw);
                        C0269Yv.nBz(381107, (Socket) c0483xw.mnz(335758, new Object[0]));
                        j = 0;
                    } else if (i3 > 0) {
                        j -= j2;
                    } else if (i4 <= 0) {
                        this.UU = false;
                        j = -1;
                    }
                }
                return Long.valueOf(j);
            case 2:
                C0483xw c0483xw3 = (C0483xw) objArr[0];
                if (c0483xw3.VU || this.kU == 0) {
                    this.PU.remove(c0483xw3);
                    z = true;
                } else {
                    notifyAll();
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                synchronized (this) {
                    size = this.PU.size();
                }
                return Integer.valueOf(size);
            case 4:
                ArrayList arrayList = new ArrayList();
                synchronized (this) {
                    Iterator<C0483xw> it2 = this.PU.iterator();
                    while (it2.hasNext()) {
                        C0483xw next = it2.next();
                        if (next.uU.isEmpty()) {
                            next.VU = true;
                            arrayList.add(next);
                            it2.remove();
                        }
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    C0269Yv.nBz(381107, (Socket) ((C0483xw) it3.next()).mnz(170958, new Object[0]));
                }
                return null;
            case 5:
                Xs xs = (Xs) objArr[0];
                C0344jN c0344jN = (C0344jN) objArr[1];
                for (C0483xw c0483xw4 : this.PU) {
                    if (c0483xw4.uU.size() < c0483xw4.bU && xs.equals(((C0328hv) c0483xw4.mnz(469042, new Object[0])).kU) && !c0483xw4.VU) {
                        c0344jN.mnz(20601, c0483xw4);
                        return c0483xw4;
                    }
                }
                return null;
            case 6:
                synchronized (this) {
                    Iterator<C0483xw> it4 = this.PU.iterator();
                    i2 = 0;
                    while (it4.hasNext()) {
                        if (it4.next().uU.isEmpty()) {
                            i2 = (i2 & 1) + (i2 | 1);
                        }
                    }
                }
                return Integer.valueOf(i2);
            case 7:
                C0483xw c0483xw5 = (C0483xw) objArr[0];
                if (!this.UU) {
                    this.UU = true;
                    vU.execute(this.KU);
                }
                this.PU.add(c0483xw5);
                return null;
            case 8:
            case 9:
            case 10:
            default:
                return null;
            case 11:
                C0483xw c0483xw6 = (C0483xw) objArr[0];
                long jLongValue2 = ((Long) objArr[1]).longValue();
                List<Reference<C0344jN>> list = c0483xw6.uU;
                int size2 = 0;
                int i7 = 0;
                while (true) {
                    if (i7 >= list.size()) {
                        size2 = list.size();
                    } else if (list.get(i7).get() != null) {
                        int i8 = 1;
                        while (i8 != 0) {
                            int i9 = i7 ^ i8;
                            i8 = (i7 & i8) << 1;
                            i7 = i9;
                        }
                    } else {
                        Logger logger = AbstractC0217Fv.bU;
                        short sUU = (short) (Bf.UU() ^ (-1644));
                        int iUU = Bf.UU();
                        short s = (short) ((iUU | (-17899)) & ((~iUU) | (~(-17899))));
                        int[] iArr = new int["\u0001`%223+*<299kA=n".length()];
                        Xr xr = new Xr("\u0001`%223+*<299kA=n");
                        int i10 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s2 = sUU;
                            int i11 = i10;
                            while (i11 != 0) {
                                int i12 = s2 ^ i11;
                                i11 = (s2 & i11) << 1;
                                s2 = i12 == true ? 1 : 0;
                            }
                            iArr[i10] = abstractC0283bUUU.kj((iBj - s2) - s);
                            i10 = (i10 & 1) + (i10 | 1);
                        }
                        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, i10)).append(((C0328hv) c0483xw6.mnz(129142, new Object[0])).kU.XU);
                        int iUU2 = GZ.UU();
                        short s3 = (short) (((~26111) & iUU2) | ((~iUU2) & 26111));
                        int[] iArr2 = new int["c:#4_+#\u001e' \u001efWz\u001f\u0019S,!&O\u0015\u001d\u001f\u0013\u0010\u001eH\u001c\u0016E\b\u0010\u0012\u0015\u0006?\u007f=\u000f\u0001\u000e\n\b\u0006\nz4u\u0002u\nN".length()];
                        Xr xr2 = new Xr("c:#4_+#\u001e' \u001efWz\u001f\u0019S,!&O\u0015\u001d\u001f\u0013\u0010\u001eH\u001c\u0016E\b\u0010\u0012\u0015\u0006?\u007f=\u000f\u0001\u000e\n\b\u0006\nz4u\u0002u\nN");
                        int i13 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            short s4 = s3;
                            int i14 = s3;
                            while (i14 != 0) {
                                int i15 = s4 ^ i14;
                                i14 = (s4 & i14) << 1;
                                s4 = i15 == true ? 1 : 0;
                            }
                            int i16 = s4 + s3;
                            int i17 = (i16 & i13) + (i16 | i13);
                            while (iBj2 != 0) {
                                int i18 = i17 ^ iBj2;
                                iBj2 = (i17 & iBj2) << 1;
                                i17 = i18;
                            }
                            iArr2[i13] = abstractC0283bUUU2.kj(i17);
                            i13 = (i13 & 1) + (i13 | 1);
                        }
                        logger.warning(sbAppend.append(new String(iArr2, 0, i13)).toString());
                        list.remove(i7);
                        c0483xw6.VU = true;
                        if (list.isEmpty()) {
                            c0483xw6.gU = jLongValue2 - this.gU;
                        }
                    }
                }
                return Integer.valueOf(size2);
        }
    }

    public Object mnz(int i, Object... objArr) {
        return vTz(i, objArr);
    }
}
