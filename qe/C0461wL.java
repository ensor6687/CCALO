package qe;

import java.io.IOException;

/* renamed from: qe.wL, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0461wL extends AbstractC0340iw {
    final /* synthetic */ GV bU;
    public final /* synthetic */ C0265Xv kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0461wL(GV gv, OV ov, C0265Xv c0265Xv) {
        super(ov);
        this.bU = gv;
        this.kU = c0265Xv;
    }

    private Object euz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 844:
                this.kU.close();
                super.close();
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0340iw, qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        euz(330444, new Object[0]);
    }

    @Override // qe.AbstractC0340iw, qe.OV
    public Object mnz(int i, Object... objArr) {
        return euz(i, objArr);
    }
}
