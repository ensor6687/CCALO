package qe;

import java.io.IOException;
import java.net.SocketTimeoutException;
import okhttp3.internal.framed.ErrorCode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class QL extends C0403pw {
    public final /* synthetic */ ZC QU;

    QL(ZC zc) {
        this.QU = zc;
    }

    private Object Mwz(int i, Object... objArr) throws IOException {
        SocketTimeoutException socketTimeoutException = null;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 14:
                IOException iOException = (IOException) objArr[0];
                int iUU2 = C0478xe.UU();
                socketTimeoutException = new SocketTimeoutException(ServiceConnectionC0361kT.XU("-#(!,33", (short) ((iUU2 | (-24831)) & ((~iUU2) | (~(-24831)))), (short) (C0478xe.UU() ^ (-15885))));
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            case 15:
            case 16:
            default:
                return super.mnz(iUU, objArr);
            case 17:
                this.QU.mnz(128753, ErrorCode.CANCEL);
                return socketTimeoutException;
            case 18:
                if (((Boolean) mnz(118463, new Object[0])).booleanValue()) {
                    throw ((IOException) mnz(458364, null));
                }
                return socketTimeoutException;
        }
    }

    public void RKU() throws IOException {
        Mwz(103018, new Object[0]);
    }

    @Override // qe.C0403pw, qe.C0472xV
    public Object mnz(int i, Object... objArr) {
        return Mwz(i, objArr);
    }
}
