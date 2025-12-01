package qe;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* renamed from: qe.lX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0374lX implements HostnameVerifier {
    final /* synthetic */ C0278aX UU;

    private C0374lX(C0278aX c0278aX) {
        this.UU = c0278aX;
    }

    private Object lVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5006:
                return true;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return lVz(i, objArr);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return ((Boolean) lVz(298556, str, sSLSession)).booleanValue();
    }
}
