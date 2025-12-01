package qe;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* renamed from: qe.Cx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class C0213Cx implements HostnameVerifier {
    private static final int UU = 2;
    private static final int bU = 7;
    public static final Pattern gU;
    public static final C0213Cx kU = new C0213Cx();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    static {
        short sUU = (short) (C0478xe.UU() ^ (-31318));
        int[] iArr = new int["]Zzi<0\"h\u001dJ[^|\t\u0014H\r|z_QTn\b(0\u0002|\u001e\u0004S'Dn \u0002s\u0016".length()];
        Xr xr = new Xr("]Zzi<0\"h\u001dJ[^|\t\u0014H\r|z_QTn\b(0\u0002|\u001e\u0004S'Dn \u0002s\u0016");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s % C0495yd.UU.length] ^ (sUU + s)));
            s = (s & 1) + (s | 1);
        }
        gU = Pattern.compile(new String(iArr, 0, s));
    }

    private C0213Cx() {
    }

    public static Object Shz(int i, Object... objArr) throws CertificateParsingException {
        Integer num;
        String str;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                X509Certificate x509Certificate = (X509Certificate) objArr[0];
                List<String> listBU = bU(x509Certificate, 7);
                List<String> listBU2 = bU(x509Certificate, 2);
                ArrayList arrayList = new ArrayList(listBU.size() + listBU2.size());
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

    public static List<String> UU(X509Certificate x509Certificate) {
        return (List) Shz(41203, x509Certificate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x015e  */
    /* JADX WARN: Type inference failed for: r0v51, types: [int] */
    /* JADX WARN: Type inference failed for: r0v77, types: [int] */
    /* JADX WARN: Type inference failed for: r13v0, types: [qe.Cx] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object ahz(int r14, java.lang.Object... r15) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0213Cx.ahz(int, java.lang.Object[]):java.lang.Object");
    }

    private static List<String> bU(X509Certificate x509Certificate, int i) {
        return (List) Shz(236904, x509Certificate, Integer.valueOf(i));
    }

    public Object mnz(int i, Object... objArr) {
        return ahz(i, objArr);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return ((Boolean) ahz(272806, str, sSLSession)).booleanValue();
    }
}
