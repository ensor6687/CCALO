package qe;

import java.security.cert.X509Certificate;
import java.util.Arrays;

/* renamed from: qe.ug, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0443ug extends C0455vr {
    private int bU;
    private final byte[] kU;

    public C0443ug(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.bU = -1;
        this.kU = bArr;
    }

    @Override // java.security.cert.Certificate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0443ug) {
            return Arrays.equals(getEncoded(), ((C0443ug) obj).getEncoded());
        }
        return false;
    }

    @Override // qe.C0455vr, java.security.cert.Certificate
    public byte[] getEncoded() {
        return this.kU;
    }

    @Override // java.security.cert.Certificate
    public int hashCode() {
        int i = this.bU;
        int iUU = qd.UU();
        if (i == ((iUU | (-609673214)) & ((~iUU) | (~(-609673214))))) {
            this.bU = Arrays.hashCode(getEncoded());
        }
        return this.bU;
    }
}
