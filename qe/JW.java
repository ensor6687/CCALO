package qe;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class JW {
    public ExecutorService kU;
    public int UU = 64;
    public int bU = 5;
    public final Deque<C0281bH> gU = new ArrayDeque();
    public final Deque<C0281bH> KU = new ArrayDeque();
    public final Deque<C0356kH> PU = new ArrayDeque();

    public JW() {
    }

    public JW(ExecutorService executorService) {
        this.kU = executorService;
    }

    private Object lpz(int i, Object... objArr) {
        ExecutorService executorService;
        int i2;
        int i3;
        int size;
        int i4;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                synchronized (this) {
                    Iterator<C0281bH> it2 = this.gU.iterator();
                    while (it2.hasNext()) {
                        it2.next().mnz(334752, new Object[0]);
                    }
                    Iterator<C0281bH> it3 = this.KU.iterator();
                    while (it3.hasNext()) {
                        it3.next().mnz(154502, new Object[0]);
                    }
                    Iterator<C0356kH> it4 = this.PU.iterator();
                    while (it4.hasNext()) {
                        it4.next().cancel();
                    }
                }
                return null;
            case 2:
                synchronized (this) {
                    if (this.kU == null) {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        SynchronousQueue synchronousQueue = new SynchronousQueue();
                        int iUU = C0478xe.UU();
                        short s = (short) (((~(-5577)) & iUU) | ((~iUU) & (-5577)));
                        int iUU2 = C0478xe.UU();
                        this.kU = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, (ThreadFactory) C0269Yv.nBz(463528, XW.jU(";\u0002w4mF2_2.a\u0006{[b\u0010)", s, (short) (((~(-26423)) & iUU2) | ((~iUU2) & (-26423)))), false));
                    }
                    executorService = this.kU;
                }
                return executorService;
            case 3:
                PW pw = (PW) objArr[0];
                synchronized (this) {
                    if (!this.PU.remove(pw)) {
                        int iUU3 = Xe.UU();
                        throw new AssertionError(uq.vU("}\u001b%$V-\u0016'!X%O\u0018\u001cY\u00127300;f", (short) (((~(-4146)) & iUU3) | ((~iUU3) & (-4146)))));
                    }
                }
                return null;
            case 4:
                C0281bH c0281bH = (C0281bH) objArr[0];
                synchronized (this) {
                    if (!this.KU.remove(c0281bH)) {
                        int iUU4 = qd.UU();
                        short s2 = (short) ((iUU4 | (-995)) & ((~iUU4) | (~(-995))));
                        int iUU5 = qd.UU();
                        short s3 = (short) ((iUU5 | (-22741)) & ((~iUU5) | (~(-22741))));
                        int[] iArr = new int["iamh$\u001b?\u0011\u0017O}m\u0006G\u0007j\u001c5=<\u0013\u0014\u001f_/".length()];
                        Xr xr = new Xr("iamh$\u001b?\u0011\u0017O}m\u0006G\u0007j\u001c5=<\u0013\u0014\u001f_/");
                        int i5 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i6 = i5 * s3;
                            iArr[i5] = abstractC0283bUUU.kj(iBj - ((i6 | s2) & ((~i6) | (~s2))));
                            i5++;
                        }
                        throw new AssertionError(new String(iArr, 0, i5));
                    }
                    lpz(144214, new Object[0]);
                }
                return null;
            case 5:
                synchronized (this) {
                    i2 = this.UU;
                }
                return Integer.valueOf(i2);
            case 6:
                synchronized (this) {
                    i3 = this.bU;
                }
                return Integer.valueOf(i3);
            case 7:
                synchronized (this) {
                    size = this.gU.size();
                }
                return Integer.valueOf(size);
            case 8:
                synchronized (this) {
                    int size2 = this.KU.size();
                    int size3 = this.PU.size();
                    i4 = (size2 & size3) + (size2 | size3);
                }
                return Integer.valueOf(i4);
            case 9:
                int iIntValue = ((Integer) objArr[0]).intValue();
                int iUU6 = C0333iU.UU();
                short s4 = (short) (((~7333) & iUU6) | ((~iUU6) & 7333));
                short sUU = (short) (C0333iU.UU() ^ 11565);
                int[] iArr2 = new int["\u0005y\u0012:W<NX?".length()];
                Xr xr2 = new Xr("\u0005y\u0012:W<NX?");
                short s5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[s5] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((s4 & s5) + (s4 | s5))) - sUU);
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = s5 ^ i7;
                        i7 = (s5 & i7) << 1;
                        s5 = i8 == true ? 1 : 0;
                    }
                }
                String str = new String(iArr2, 0, s5);
                synchronized (this) {
                    if (iIntValue < 1) {
                        throw new IllegalArgumentException(str + iIntValue);
                    }
                    this.UU = iIntValue;
                    lpz(144214, new Object[0]);
                }
                return null;
            case 10:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                short sUU2 = (short) (Xe.UU() ^ (-3504));
                int[] iArr3 = new int["H;Qw\u0013u\u0006\u000er".length()];
                Xr xr3 = new Xr("H;Qw\u0013u\u0006\u000er");
                int i9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    short s6 = sUU2;
                    int i10 = sUU2;
                    while (i10 != 0) {
                        int i11 = s6 ^ i10;
                        i10 = (s6 & i10) << 1;
                        s6 = i11 == true ? 1 : 0;
                    }
                    int i12 = (s6 & sUU2) + (s6 | sUU2);
                    int i13 = (i12 & i9) + (i12 | i9);
                    iArr3[i9] = abstractC0283bUUU3.kj((i13 & iBj2) + (i13 | iBj2));
                    i9++;
                }
                String str2 = new String(iArr3, 0, i9);
                synchronized (this) {
                    if (iIntValue2 < 1) {
                        throw new IllegalArgumentException(str2 + iIntValue2);
                    }
                    this.bU = iIntValue2;
                    lpz(144214, new Object[0]);
                }
                return null;
            case 11:
            case 12:
            case 13:
            default:
                return null;
            case 14:
                if (this.KU.size() >= this.UU || this.gU.isEmpty()) {
                    return null;
                }
                Iterator<C0281bH> it5 = this.gU.iterator();
                while (it5.hasNext()) {
                    C0281bH next = it5.next();
                    if (((Integer) zpz(473813, this, next)).intValue() < this.bU) {
                        it5.remove();
                        this.KU.add(next);
                        ((ExecutorService) mnz(206002, new Object[0])).execute(next);
                    }
                    if (this.KU.size() >= this.UU) {
                        return null;
                    }
                }
                return null;
        }
    }

    public static Object zpz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 13:
                JW jw = (JW) objArr[0];
                C0281bH c0281bH = (C0281bH) objArr[1];
                Iterator<C0281bH> it2 = jw.KU.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    if (((String) it2.next().mnz(15453, new Object[0])).equals((String) c0281bH.mnz(309003, new Object[0]))) {
                        i2++;
                    }
                }
                return Integer.valueOf(i2);
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return lpz(i, objArr);
    }
}
