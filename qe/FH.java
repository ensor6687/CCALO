package qe;

import java.io.IOException;
import okhttp3.internal.framed.ErrorCode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class FH extends AbstractC0263Xc {
    FH() {
    }

    private Object vhz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                ((ZC) objArr[0]).gn(ErrorCode.REFUSED_STREAM);
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0263Xc
    public Object mnz(int i, Object... objArr) {
        return vhz(i, objArr);
    }

    @Override // qe.AbstractC0263Xc
    public void qy(ZC zc) throws IOException {
        vhz(103002, zc);
    }
}
