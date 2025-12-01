package qe;

import java.io.IOException;

/* renamed from: qe.vL, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0447vL extends C0472xV {
    C0447vL() {
    }

    private Object Guz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 5:
                ((Long) objArr[0]).longValue();
                return this;
            case 6:
            default:
                return super.mnz(iUU, objArr);
            case 7:
                return null;
            case 8:
                ((Long) objArr[0]).longValue();
                return this;
        }
    }

    @Override // qe.C0472xV
    public void LKU() throws IOException {
        Guz(432607, new Object[0]);
    }

    @Override // qe.C0472xV
    public Object mnz(int i, Object... objArr) {
        return Guz(i, objArr);
    }
}
