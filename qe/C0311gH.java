package qe;

import java.io.IOException;

/* renamed from: qe.gH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0311gH extends AbstractC0246Pv {
    public final /* synthetic */ int UU;
    public final /* synthetic */ int bU;
    public final /* synthetic */ byte[] gU;
    public final /* synthetic */ C0409qP kU;

    public C0311gH(C0409qP c0409qP, int i, byte[] bArr, int i2) {
        this.kU = c0409qP;
        this.UU = i;
        this.gU = bArr;
        this.bU = i2;
    }

    private Object JRz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                return Long.valueOf(this.UU);
            case 2:
                return this.kU;
            case 3:
                ((InterfaceC0229Jw) objArr[0]).wCU(this.gU, this.bU, this.UU);
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0246Pv
    public void Kl(InterfaceC0229Jw interfaceC0229Jw) throws IOException {
        JRz(381103, interfaceC0229Jw);
    }

    @Override // qe.AbstractC0246Pv
    public long Zl() {
        return ((Long) JRz(10301, new Object[0])).longValue();
    }

    @Override // qe.AbstractC0246Pv
    public Object mnz(int i, Object... objArr) {
        return JRz(i, objArr);
    }
}
