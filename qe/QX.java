package qe;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class QX implements X509TrustManager {
    public X509TrustManager UU;
    public X509TrustManager bU;

    public QX(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        this.UU = (X509TrustManager) C0321gw.aRz(30903, trustManagerFactory.getTrustManagers());
        this.bU = x509TrustManager;
    }

    private Object Swz(int i, Object... objArr) throws CertificateException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 797:
                break;
            case 807:
                X509Certificate[] x509CertificateArr = (X509Certificate[]) objArr[0];
                String str = (String) objArr[1];
                try {
                    this.UU.checkServerTrusted(x509CertificateArr, str);
                    break;
                } catch (CertificateException unused) {
                    this.bU.checkServerTrusted(x509CertificateArr, str);
                    return null;
                }
            case 1425:
                break;
        }
        return null;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        Swz(510647, x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        Swz(21407, x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return (X509Certificate[]) Swz(52925, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Swz(i, objArr);
    }
}
