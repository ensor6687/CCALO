package qe;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* renamed from: qe.bV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0284bV {
    public final InterfaceC0314gV UU;

    public C0284bV(InterfaceC0314gV interfaceC0314gV) {
        this.UU = interfaceC0314gV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [int] */
    /* JADX WARN: Type inference failed for: r13v0, types: [qe.bV] */
    private Object oBz(int i, Object... objArr) throws SSLPeerUnverifiedException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                ArrayDeque arrayDeque = new ArrayDeque((List) objArr[0]);
                ArrayList arrayList = new ArrayList();
                arrayList.add(arrayDeque.removeFirst());
                int i2 = 0;
                boolean z = false;
                while (i2 < 9) {
                    X509Certificate x509Certificate = (X509Certificate) arrayList.get(arrayList.size() - 1);
                    X509Certificate x509Certificate2 = (X509Certificate) this.UU.mnz(108085, x509Certificate);
                    if (x509Certificate2 == null) {
                        Iterator it2 = arrayDeque.iterator();
                        while (it2.hasNext()) {
                            X509Certificate x509Certificate3 = (X509Certificate) it2.next();
                            if (((Boolean) oBz(283253, x509Certificate, x509Certificate3)).booleanValue()) {
                                it2.remove();
                                arrayList.add(x509Certificate3);
                                z = z;
                            }
                        }
                        if (z) {
                            return arrayList;
                        }
                        short sUU = (short) (KK.UU() ^ (-17742));
                        short sUU2 = (short) (KK.UU() ^ (-21581));
                        int[] iArr = new int["Kelnfd\u001frl\u001cacg\\\u0017W\u0015hegddTR\rOP\\]\b[NFX\u0003UJGMCA{".length()];
                        Xr xr = new Xr("Kelnfd\u001frl\u001cacg\\\u0017W\u0015hegddTR\rOP\\]\b[NFX\u0003UJGMCA{");
                        short s = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i3 = (sUU & s) + (sUU | s);
                            int i4 = (i3 & iBj) + (i3 | iBj);
                            iArr[s] = abstractC0283bUUU.kj((i4 & sUU2) + (i4 | sUU2));
                            s = (s & 1) + (s | 1);
                        }
                        throw new SSLPeerUnverifiedException(new String(iArr, 0, s) + x509Certificate);
                    }
                    if (arrayList.size() > 1 || !x509Certificate.equals(x509Certificate2)) {
                        arrayList.add(x509Certificate2);
                    }
                    if (((Boolean) oBz(283253, x509Certificate2, x509Certificate2)).booleanValue()) {
                        return arrayList;
                    }
                    z = true;
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = i2 ^ i5;
                        i5 = (i2 & i5) << 1;
                        i2 = i6;
                    }
                }
                int iUU = Bf.UU();
                short s2 = (short) ((iUU | (-4262)) & ((~iUU) | (~(-4262))));
                int[] iArr2 = new int["Ehvyomqlk\u007fq-qwqz\u00013\t\u0005\u00067\u0005\t\t\u0003V=".length()];
                Xr xr2 = new Xr("Ehvyomqlk\u007fq-qwqz\u00013\t\u0005\u00067\u0005\t\t\u0003V=");
                int i7 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s3 = s2;
                    int i8 = s2;
                    while (i8 != 0) {
                        int i9 = s3 ^ i8;
                        i8 = (s3 & i8) << 1;
                        s3 = i9 == true ? 1 : 0;
                    }
                    iArr2[i7] = abstractC0283bUUU2.kj(iBj2 - (s3 + i7));
                    i7++;
                }
                throw new SSLPeerUnverifiedException(new String(iArr2, 0, i7) + arrayList);
            case 2:
            default:
                return null;
            case 3:
                X509Certificate x509Certificate4 = (X509Certificate) objArr[0];
                X509Certificate x509Certificate5 = (X509Certificate) objArr[1];
                boolean z2 = false;
                if (x509Certificate4.getIssuerDN().equals(x509Certificate5.getSubjectDN())) {
                    try {
                        x509Certificate4.verify(x509Certificate5.getPublicKey());
                        z2 = true;
                    } catch (GeneralSecurityException unused) {
                    }
                }
                return Boolean.valueOf(z2);
        }
    }

    public static boolean pU(float f) {
        return new Float(f).compareTo(Float.valueOf(C0332iK.UU)) > 0;
    }

    public List<Certificate> gj(List<Certificate> list) throws SSLPeerUnverifiedException {
        return (List) oBz(252351, list);
    }

    public Object mnz(int i, Object... objArr) {
        return oBz(i, objArr);
    }
}
