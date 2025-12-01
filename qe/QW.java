package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class QW implements Runnable {
    public final /* synthetic */ C0373lW UU;

    QW(C0373lW c0373lW) {
        this.UU = c0373lW;
    }

    private Object awz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                while (true) {
                    long jLongValue = ((Long) this.UU.mnz(309001, Long.valueOf(System.nanoTime()))).longValue();
                    if (jLongValue == -1) {
                        return null;
                    }
                    if (jLongValue > 0) {
                        long j = jLongValue / 1000000;
                        long j2 = jLongValue - (1000000 * j);
                        synchronized (this.UU) {
                            try {
                                this.UU.wait(j, (int) j2);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            default:
                return null;
        }
    }

    public static boolean xU() {
        return C0366kk.UU();
    }

    public Object mnz(int i, Object... objArr) {
        return awz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        awz(411085, new Object[0]);
    }
}
