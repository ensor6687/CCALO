package qe;

import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class MK {
    private static final SecureRandom kU = new SecureRandom();
    private Thread UU;
    private final AtomicBoolean bU = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public int UU(int i) {
        int iNextInt = kU.nextInt(1999074945 ^ 1999074985);
        return (int) ((((iNextInt & 80) + (iNextInt | 80)) * i) / Float.intBitsToFloat(((~718501739) & 1746630507) | ((~1746630507) & 718501739)));
    }

    protected abstract void YD();

    public synchronized void Zh() {
        this.bU.set(true);
        this.UU = null;
    }

    public synchronized void bh(int i, int i2) {
        if (this.UU != null) {
            return;
        }
        this.bU.set(false);
        this.UU = new Thread(new Kd(this, i, i2));
        this.UU.start();
    }
}
