package qe;

import java.io.IOException;

/* renamed from: qe.Qv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class RunnableC0251Qv implements Runnable {
    public final /* synthetic */ C0501yv UU;

    RunnableC0251Qv(C0501yv c0501yv) {
        this.UU = c0501yv;
    }

    private Object Awz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                synchronized (this.UU) {
                    if (!((!this.UU.VU) | this.UU.PU)) {
                        try {
                            C0501yv.BU(this.UU);
                        } catch (IOException unused) {
                            this.UU.QU = true;
                        }
                        try {
                            if (((Boolean) C0501yv.tXz(339913, this.UU)).booleanValue()) {
                                C0501yv.qU(this.UU);
                                this.UU.UU = 0;
                            }
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return Awz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        Awz(452285, new Object[0]);
    }
}
