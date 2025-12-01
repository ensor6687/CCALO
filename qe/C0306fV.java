package qe;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* renamed from: qe.fV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0306fV implements HostnameVerifier {
    private static final int UU = 2;
    private static final int bU = 7;
    public static final C0306fV kU = new C0306fV();

    private C0306fV() {
    }

    public static List<String> UU(X509Certificate x509Certificate) {
        return (List) qRz(350203, x509Certificate);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object ZRz(int r15, java.lang.Object... r16) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0306fV.ZRz(int, java.lang.Object[]):java.lang.Object");
    }

    private static List<String> bU(X509Certificate x509Certificate, int i) {
        return (List) qRz(190554, x509Certificate, Integer.valueOf(i));
    }

    public static Object qRz(int i, Object... objArr) throws CertificateParsingException {
        Integer num;
        String str;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                X509Certificate x509Certificate = (X509Certificate) objArr[0];
                List<String> listBU = bU(x509Certificate, 7);
                List<String> listBU2 = bU(x509Certificate, 2);
                int size = listBU.size();
                int size2 = listBU2.size();
                ArrayList arrayList = new ArrayList((size & size2) + (size | size2));
                arrayList.addAll(listBU);
                arrayList.addAll(listBU2);
                return arrayList;
            case 4:
                X509Certificate x509Certificate2 = (X509Certificate) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                ArrayList arrayList2 = new ArrayList();
                try {
                    Collection<List<?>> subjectAlternativeNames = x509Certificate2.getSubjectAlternativeNames();
                    if (subjectAlternativeNames == null) {
                        return Collections.emptyList();
                    }
                    for (List<?> list : subjectAlternativeNames) {
                        if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == iIntValue && (str = (String) list.get(1)) != null) {
                            arrayList2.add(str);
                        }
                    }
                    return arrayList2;
                } catch (CertificateParsingException unused) {
                    return Collections.emptyList();
                }
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return ZRz(i, objArr);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return ((Boolean) ZRz(66806, str, sSLSession)).booleanValue();
    }
}
