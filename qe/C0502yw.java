package qe;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.security.auth.x500.X500Principal;

/* renamed from: qe.yw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0502yw implements InterfaceC0314gV {
    public final Map<X500Principal, List<X509Certificate>> UU = new LinkedHashMap();

    public C0502yw(X509Certificate... x509CertificateArr) {
        int length = x509CertificateArr.length;
        int i = 0;
        while (i < length) {
            X509Certificate x509Certificate = x509CertificateArr[i];
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            List<X509Certificate> arrayList = this.UU.get(subjectX500Principal);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.UU.put(subjectX500Principal, arrayList);
            }
            arrayList.add(x509Certificate);
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
    }

    public static Object YXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                C0354jx c0354jx = (C0354jx) objArr[0];
                return Boolean.valueOf(((Boolean) c0354jx.mnz(15461, new Object[0])).booleanValue() || ((Boolean) c0354jx.mnz(437762, new Object[0])).booleanValue());
            default:
                return null;
        }
    }

    private Object oXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5085:
                X509Certificate x509Certificate = (X509Certificate) objArr[0];
                List<X509Certificate> list = this.UU.get(x509Certificate.getIssuerX500Principal());
                X509Certificate x509Certificate2 = null;
                if (list != null) {
                    for (X509Certificate x509Certificate3 : list) {
                        try {
                            x509Certificate.verify(x509Certificate3.getPublicKey());
                            x509Certificate2 = x509Certificate3;
                        } catch (Exception unused) {
                        }
                    }
                }
                return x509Certificate2;
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0314gV
    public Object mnz(int i, Object... objArr) {
        return oXz(i, objArr);
    }
}
