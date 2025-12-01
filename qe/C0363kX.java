package qe;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* renamed from: qe.kX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0363kX implements HostnameVerifier {
    final /* synthetic */ PX UU;

    C0363kX(PX px) {
        this.UU = px;
    }

    private Object aTz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5006:
                return true;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return aTz(i, objArr);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return ((Boolean) aTz(360356, str, sSLSession)).booleanValue();
    }
}
