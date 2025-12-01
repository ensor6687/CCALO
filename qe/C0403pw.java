package qe;

import java.io.IOException;
import java.io.InterruptedIOException;

/* renamed from: qe.pw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0403pw extends C0472xV {
    public static C0403pw VU = null;
    public long KU;
    public C0403pw PU;
    public boolean vU;

    public static Object aVz(int i, Object... objArr) {
        C0403pw c0403pw;
        boolean z;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 22:
                return kU();
            case 23:
                synchronized (C0403pw.class) {
                    C0403pw c0403pw2 = VU.PU;
                    c0403pw = null;
                    if (c0403pw2 == null) {
                        C0403pw.class.wait();
                    } else {
                        long jNanoTime = c0403pw2.KU - System.nanoTime();
                        if (jNanoTime > 0) {
                            long j = jNanoTime / 1000000;
                            C0403pw.class.wait(j, (int) (jNanoTime - (1000000 * j)));
                        } else {
                            VU.PU = c0403pw2.PU;
                            c0403pw2.PU = null;
                            c0403pw = c0403pw2;
                        }
                    }
                }
                return c0403pw;
            case 24:
                C0403pw c0403pw3 = (C0403pw) objArr[0];
                synchronized (C0403pw.class) {
                    C0403pw c0403pw4 = VU;
                    while (true) {
                        if (c0403pw4 == null) {
                            z = true;
                        } else {
                            C0403pw c0403pw5 = c0403pw4.PU;
                            if (c0403pw5 == c0403pw3) {
                                c0403pw4.PU = c0403pw3.PU;
                                c0403pw3.PU = null;
                                z = false;
                            } else {
                                c0403pw4 = c0403pw5;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }

    public static /* synthetic */ C0403pw bU() throws InterruptedException {
        return (C0403pw) aVz(309022, new Object[0]);
    }

    private Object jVz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 10:
                if (this.vU) {
                    int iUU2 = Bf.UU();
                    throw new IllegalStateException(C0470xS.kU("\u0004\u001e\u0013\u0013\u001f\u0015#\u0019\u001c\u001cX\u001f)0\"0m%9+7", (short) (((~(-2742)) & iUU2) | ((~iUU2) & (-2742)))));
                }
                long jLongValue = ((Long) mnz(432609, new Object[0])).longValue();
                boolean zBooleanValue = ((Boolean) mnz(221456, new Object[0])).booleanValue();
                if (jLongValue == 0 && !zBooleanValue) {
                    return null;
                }
                this.vU = true;
                synchronized (C0403pw.class) {
                    if (VU == null) {
                        VU = new C0403pw();
                        new KV().start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (jLongValue != 0 && zBooleanValue) {
                        long jMin = Math.min(jLongValue, ((Long) mnz(118454, new Object[0])).longValue() - jNanoTime);
                        long j = jNanoTime;
                        while (j != 0) {
                            long j2 = jMin ^ j;
                            j = (jMin & j) << 1;
                            jMin = j2;
                        }
                        this.KU = jMin;
                    } else if (jLongValue != 0) {
                        this.KU = (jLongValue & jNanoTime) + (jLongValue | jNanoTime);
                    } else {
                        if (!zBooleanValue) {
                            throw new AssertionError();
                        }
                        this.KU = ((Long) mnz(319304, new Object[0])).longValue();
                    }
                    long j3 = this.KU - jNanoTime;
                    C0403pw c0403pw = VU;
                    while (true) {
                        C0403pw c0403pw2 = c0403pw.PU;
                        if (c0403pw2 != null && j3 >= c0403pw2.KU - jNanoTime) {
                            c0403pw = c0403pw.PU;
                        }
                    }
                    this.PU = c0403pw.PU;
                    c0403pw.PU = this;
                    if (c0403pw == VU) {
                        C0403pw.class.notify();
                    }
                }
                return null;
            case 11:
                IOException iOException = (IOException) objArr[0];
                return !((Boolean) mnz(283263, new Object[0])).booleanValue() ? iOException : (IOException) mnz(473814, iOException);
            case 12:
                boolean zBooleanValue2 = ((Boolean) objArr[0]).booleanValue();
                if (((Boolean) mnz(242063, new Object[0])).booleanValue() && zBooleanValue2) {
                    throw ((IOException) mnz(484114, null));
                }
                return null;
            case 13:
                boolean zBooleanValue3 = false;
                if (this.vU) {
                    this.vU = false;
                    zBooleanValue3 = ((Boolean) aVz(92724, this)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue3);
            case 14:
                IOException iOException2 = (IOException) objArr[0];
                int iUU3 = C0478xe.UU();
                short s = (short) (((~(-15808)) & iUU3) | ((~iUU3) & (-15808)));
                int iUU4 = C0478xe.UU();
                InterruptedIOException interruptedIOException = new InterruptedIOException(C0388nq.GU("\b{~u~\u0004\u0002", s, (short) ((iUU4 | (-22820)) & ((~iUU4) | (~(-22820))))));
                if (iOException2 == null) {
                    return interruptedIOException;
                }
                interruptedIOException.initCause(iOException2);
                return interruptedIOException;
            case 15:
                return new C0220Gw(this, (InterfaceC0372lV) objArr[0]);
            case 16:
                return new C0424qw(this, (OV) objArr[0]);
            case 17:
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    private static synchronized C0403pw kU() throws InterruptedException {
        return (C0403pw) aVz(154523, new Object[0]);
    }

    public final void XKU(boolean z) throws IOException {
        jVz(25762, Boolean.valueOf(z));
    }

    public final IOException lKU(IOException iOException) throws IOException {
        return (IOException) jVz(56661, iOException);
    }

    @Override // qe.C0472xV
    public Object mnz(int i, Object... objArr) {
        return jVz(i, objArr);
    }
}
