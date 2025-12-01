package qe;

import java.io.IOException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class OX implements X509TrustManager {
    private OX() {
    }

    public /* synthetic */ OX(C0513zX c0513zX) {
        this();
    }

    private Object Bwz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 797:
                break;
            case 807:
                break;
            case 1425:
                break;
        }
        return null;
    }

    public static int UU(long j, XZ[] xzArr, int[][] iArr, long j2) throws Throwable {
        int[] iArr2 = new int[xzArr.length];
        int i = (int) j2;
        int iUU = Xe.UU() ^ (((~922957531) & 782574405) | ((~782574405) & 922957531));
        try {
            byte[] bArrUU = VX.UU(j, i);
            int length = bArrUU.length;
            for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
                byte b = bArrUU[i2];
                int i3 = 0;
                while (i3 < xzArr.length) {
                    if (b == xzArr[i3].UU[iArr2[i3]]) {
                        iArr2[i3] = iArr2[i3] + 1;
                        if (iArr2[i3] == xzArr[i3].UU.length) {
                            return i3;
                        }
                    } else if (iArr2[i3] != 0) {
                        int[] iArr3 = iArr[i3];
                        int i4 = iArr2[i3];
                        int i5 = -1;
                        while (i5 != 0) {
                            int i6 = i4 ^ i5;
                            i5 = (i4 & i5) << 1;
                            i4 = i6;
                        }
                        iArr2[i3] = iArr3[i4];
                        i3--;
                    }
                    i3++;
                }
            }
            return iUU;
        } catch (IOException e) {
            return iUU;
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        Bwz(474597, x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        Bwz(5957, x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return (X509Certificate[]) Bwz(459775, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Bwz(i, objArr);
    }
}
