package qe;

import com.ws.WebSocketClient.ThreadType;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class ZX extends Thread {
    public final ThreadType UU;
    public final C0425qx bU;

    ZX(String str, C0425qx c0425qx, ThreadType threadType) {
        super(str);
        this.bU = c0425qx;
        this.UU = threadType;
    }

    private Object WBz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                C0458vx c0458vx = this.bU.ue;
                if (c0458vx != null) {
                    c0458vx.mnz(25756, this.UU, this);
                }
                return null;
            case 4235:
                C0458vx c0458vx2 = this.bU.ue;
                if (c0458vx2 != null) {
                    ThreadType threadType = this.UU;
                    for (Yx yx : C0458vx.UU(c0458vx2)) {
                        try {
                            yx.onThreadStarted(c0458vx2.gU, threadType, this);
                        } catch (Throwable th) {
                            try {
                                yx.handleCallbackError(c0458vx2.gU, th);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                mnz(2, new Object[0]);
                if (c0458vx2 != null) {
                    ThreadType threadType2 = this.UU;
                    for (Yx yx2 : C0458vx.UU(c0458vx2)) {
                        try {
                            yx2.onThreadStopping(c0458vx2.gU, threadType2, this);
                        } catch (Throwable th2) {
                            try {
                                yx2.handleCallbackError(c0458vx2.gU, th2);
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return WBz(i, objArr);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        WBz(81485, new Object[0]);
    }
}
