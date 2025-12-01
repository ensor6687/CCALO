package qe;

/* renamed from: qe.Gv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class AbstractRunnableC0219Gv implements Runnable {
    public final String UU;

    public AbstractRunnableC0219Gv(String str, Object... objArr) {
        this.UU = String.format(str, objArr);
    }

    private Object Xdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                String name = Thread.currentThread().getName();
                Thread.currentThread().setName(this.UU);
                try {
                    mnz(185401, new Object[0]);
                    return null;
                } finally {
                    Thread.currentThread().setName(name);
                }
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return Xdz(i, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Xdz(112385, new Object[0]);
    }
}
