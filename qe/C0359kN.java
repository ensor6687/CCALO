package qe;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: qe.kN, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0359kN {
    public final CountDownLatch kU = new CountDownLatch(1);
    public long bU = -1;
    public long UU = -1;

    public static Object FTz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                C0354jx c0354jx = new C0354jx();
                c0354jx.bU = true;
                c0354jx.UU = 10;
                return c0354jx;
            default:
                return null;
        }
    }

    private Object MTz(int i, Object... objArr) throws InterruptedException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                this.kU.await();
                return Long.valueOf(this.UU - this.bU);
            case 2:
                return Long.valueOf(this.kU.await(((Long) objArr[0]).longValue(), (TimeUnit) objArr[1]) ? this.UU - this.bU : -2L);
            default:
                return null;
        }
    }

    public static C0354jx PU() {
        return (C0354jx) FTz(247204, new Object[0]);
    }

    public long ieU(long j, TimeUnit timeUnit) throws InterruptedException {
        return ((Long) MTz(386252, Long.valueOf(j), timeUnit)).longValue();
    }

    public Object mnz(int i, Object... objArr) {
        return MTz(i, objArr);
    }

    public long teU() throws InterruptedException {
        return ((Long) MTz(360501, new Object[0])).longValue();
    }
}
