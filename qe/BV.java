package qe;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class BV implements KN {
    public final /* synthetic */ EW KU;
    public InterfaceC0372lV UU;
    public InterfaceC0372lV bU;
    public final C0243Ov gU;
    public boolean kU;

    public BV(EW ew, C0243Ov c0243Ov) throws IOException {
        this.KU = ew;
        this.gU = c0243Ov;
        this.bU = c0243Ov.Yz(1);
        this.UU = new VL(this, this.bU, ew, c0243Ov);
    }

    private Object ehz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 437:
                return this.UU;
            case 2564:
                synchronized (this.KU) {
                    if (!this.kU) {
                        this.kU = true;
                        this.KU.gU++;
                        C0269Yv.IU(this.bU);
                        try {
                            this.gU.UQ();
                        } catch (IOException unused) {
                            return null;
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }

    @Override // qe.KN
    public InterfaceC0372lV ZvU() {
        return (InterfaceC0372lV) ehz(46787, new Object[0]);
    }

    @Override // qe.KN
    public Object mnz(int i, Object... objArr) {
        return ehz(i, objArr);
    }
}
