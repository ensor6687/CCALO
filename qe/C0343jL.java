package qe;

import java.io.IOException;

/* renamed from: qe.jL, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0343jL extends AbstractC0340iw {
    public final /* synthetic */ C0214Dw bU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0343jL(C0214Dw c0214Dw, OV ov) {
        super(ov);
        this.bU = c0214Dw;
    }

    private Object GTz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 844:
                this.bU.kU.mnz(66958, false, this.bU);
                super.close();
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0340iw, qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        GTz(392244, new Object[0]);
    }

    @Override // qe.AbstractC0340iw, qe.OV
    public Object mnz(int i, Object... objArr) {
        return GTz(i, objArr);
    }
}
