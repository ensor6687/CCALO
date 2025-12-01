package com.twca.twid.cert;

import com.twca.twid.cert.h;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.cert.X509Certificate;
import org.spongycastle.asn1.ASN1Primitive;
import org.spongycastle.asn1.x509.SubjectPublicKeyInfo;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c implements com.twca.android.concurrent.a<h.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f83a;

    public c(h hVar) {
        this.f83a = hVar;
    }

    @Override // com.twca.android.concurrent.a
    public final int a(h.a aVar) throws com.twca.android.crypto.a {
        aVar.h = 4;
        try {
            X509Certificate x509CertificateA = com.twca.twid.crypto.f.a(com.twca.android.util.b.a(aVar.d));
            if (x509CertificateA == null) {
                throw new com.twca.android.crypto.a("certificate unavailable");
            }
            try {
                try {
                    byte[] encoded = SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray(x509CertificateA.getPublicKey().getEncoded())).getEncoded("DER");
                    Provider provider = com.twca.android.crypto.b.f40a;
                    try {
                        try {
                            com.twca.twid.data.entity.e eVarA = this.f83a.b.a(aVar.f88a, aVar.b, aVar.c, com.twca.android.util.b.a(MessageDigest.getInstance("SHA256").digest(encoded)), true);
                            aVar.f = eVarA;
                            if (this.f83a.c.a(eVarA, aVar.e)) {
                                return 1;
                            }
                            h.d.debug("ImportCert.LoadKeyStep pin error");
                            return 2;
                        } catch (com.twca.twid.data.b e) {
                            h.d.error("ImportCert.LoadKeyStep load key error: ", (Throwable) e);
                            return 2;
                        }
                    } catch (Exception e2) {
                        throw new com.twca.android.crypto.a("doSha256 error", e2);
                    }
                } catch (IOException e3) {
                    throw new com.twca.android.crypto.a(e3);
                }
            } catch (IOException e4) {
                throw new com.twca.android.crypto.a(e4);
            }
        } catch (com.twca.android.crypto.a e5) {
            h.d.error("ImportCert.LoadKeyStep invalid cert: ", (Throwable) e5);
            return 2;
        }
    }
}
