package qe;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: qe.lv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0378lv implements Iterator<C0265Xv> {
    public C0265Xv UU;
    public C0265Xv bU;
    public final /* synthetic */ C0501yv gU;
    public final Iterator<C0482xv> kU;

    public C0378lv(C0501yv c0501yv) {
        this.gU = c0501yv;
        this.kU = new ArrayList(c0501yv.JU.values()).iterator();
    }

    public static boolean bU() {
        return RunnableC0510zT.kU();
    }

    private Object hVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2516:
                boolean z = true;
                if (this.UU == null) {
                    synchronized (this.gU) {
                        if (this.gU.PU) {
                            z = false;
                        } else {
                            while (true) {
                                if (this.kU.hasNext()) {
                                    C0265Xv c0265Xv = (C0265Xv) this.kU.next().mnz(185401, new Object[0]);
                                    if (c0265Xv != null) {
                                        this.UU = c0265Xv;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3035:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                C0265Xv c0265Xv2 = this.UU;
                this.bU = c0265Xv2;
                this.UU = null;
                return c0265Xv2;
            case 4079:
                C0265Xv c0265Xv3 = this.bU;
                if (c0265Xv3 == null) {
                    throw new IllegalStateException(Lq.xU("W\u001dvTKg:\u000bM\u001f C\u001c\u0019sKoT/\u0017\u0006N", (short) (qd.UU() ^ (-24400))));
                }
                try {
                    this.gU.CWU(c0265Xv3.bU);
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.bU = null;
                    throw th;
                }
                this.bU = null;
                return null;
            default:
                return null;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return ((Boolean) hVz(388766, new Object[0])).booleanValue();
    }

    public Object mnz(int i, Object... objArr) {
        return hVz(i, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, qe.Xv] */
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ C0265Xv next() {
        return hVz(430485, new Object[0]);
    }

    @Override // java.util.Iterator
    public void remove() {
        hVz(436679, new Object[0]);
    }
}
