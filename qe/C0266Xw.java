package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* renamed from: qe.Xw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0266Xw implements InterfaceC0314gV {
    public final Method UU;
    public final X509TrustManager bU;

    public C0266Xw(X509TrustManager x509TrustManager, Method method) {
        this.UU = method;
        this.bU = x509TrustManager;
    }

    private Object eGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5085:
                try {
                    TrustAnchor trustAnchor = (TrustAnchor) this.UU.invoke(this.bU, (X509Certificate) objArr[0]);
                    if (trustAnchor != null) {
                        return trustAnchor.getTrustedCert();
                    }
                    return null;
                } catch (IllegalAccessException unused) {
                    throw new AssertionError();
                } catch (InvocationTargetException unused2) {
                    return null;
                }
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0314gV
    public Object mnz(int i, Object... objArr) {
        return eGz(i, objArr);
    }
}
