package qe;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import okhttp3.CipherSuite;
import okhttp3.TlsVersion;

/* renamed from: qe.iW, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0334iW {
    public final List<Certificate> UU;
    public final List<Certificate> bU;
    public final TlsVersion gU;
    public final CipherSuite kU;

    public C0334iW(TlsVersion tlsVersion, CipherSuite cipherSuite, List<Certificate> list, List<Certificate> list2) {
        this.gU = tlsVersion;
        this.kU = cipherSuite;
        this.bU = list;
        this.UU = list2;
    }

    private Object vRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                if (this.UU.isEmpty()) {
                    return null;
                }
                return ((X509Certificate) this.UU.get(0)).getSubjectX500Principal();
            case 2:
                if (this.bU.isEmpty()) {
                    return null;
                }
                return ((X509Certificate) this.bU.get(0)).getSubjectX500Principal();
            case 1223:
                Object obj = objArr[0];
                boolean z = false;
                if (obj instanceof C0334iW) {
                    C0334iW c0334iW = (C0334iW) obj;
                    if (((Boolean) C0269Yv.nBz(247214, this.kU, c0334iW.kU)).booleanValue() && this.kU.equals(c0334iW.kU) && this.bU.equals(c0334iW.bU) && this.UU.equals(c0334iW.UU)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 2536:
                TlsVersion tlsVersion = this.gU;
                int iHashCode = (((527 + (tlsVersion != null ? tlsVersion.hashCode() : 0)) * 31) + this.kU.hashCode()) * 31;
                int iHashCode2 = this.bU.hashCode();
                int i2 = ((iHashCode & iHashCode2) + (iHashCode | iHashCode2)) * 31;
                int iHashCode3 = this.UU.hashCode();
                return Integer.valueOf((i2 & iHashCode3) + (i2 | iHashCode3));
            default:
                return null;
        }
    }

    public boolean equals(Object obj) {
        return ((Boolean) vRz(83623, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) vRz(141586, new Object[0])).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return vRz(i, objArr);
    }
}
