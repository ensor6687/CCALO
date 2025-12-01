package qe;

import java.io.IOException;

/* renamed from: qe.zH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0505zH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ int bU;
    public final /* synthetic */ C0494yc gU;
    public final /* synthetic */ long kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0505zH(C0494yc c0494yc, String str, Object[] objArr, int i, long j) {
        super(str, objArr);
        this.gU = c0494yc;
        this.bU = i;
        this.kU = j;
    }

    private Object gXz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                try {
                    this.gU.pU.CCU(this.bU, this.kU);
                } catch (IOException unused) {
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return gXz(i, objArr);
    }
}
