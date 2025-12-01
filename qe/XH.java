package qe;

import java.io.IOException;
import okhttp3.internal.framed.ErrorCode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class XH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ C0494yc KU;
    public final /* synthetic */ boolean PU;
    public final /* synthetic */ int bU;
    public final /* synthetic */ C0431tL gU;
    public final /* synthetic */ int kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XH(C0494yc c0494yc, String str, Object[] objArr, int i, C0431tL c0431tL, int i2, boolean z) {
        super(str, objArr);
        this.KU = c0494yc;
        this.kU = i;
        this.gU = c0431tL;
        this.bU = i2;
        this.PU = z;
    }

    private Object TGz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                try {
                    boolean zAvU = this.KU.ke.AvU(this.kU, this.gU, this.bU, this.PU);
                    if (zAvU) {
                        this.KU.pU.YcU(this.kU, ErrorCode.CANCEL);
                    }
                    if (zAvU || this.PU) {
                        synchronized (this.KU) {
                            this.KU.iU.remove(Integer.valueOf(this.kU));
                        }
                    }
                } catch (IOException unused) {
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return TGz(i, objArr);
    }
}
