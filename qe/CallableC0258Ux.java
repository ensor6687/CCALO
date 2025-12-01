package qe;

import java.util.concurrent.Callable;

/* renamed from: qe.Ux, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class CallableC0258Ux implements Callable<C0425qx> {
    public final C0425qx UU;

    public CallableC0258Ux(C0425qx c0425qx) {
        this.UU = c0425qx;
    }

    private Object kmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 751:
                return this.UU.jbU();
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, qe.qx] */
    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ C0425qx call() throws Exception {
        return kmz(114051, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return kmz(i, objArr);
    }
}
