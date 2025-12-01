package com.twca.twid.cert;

import com.twca.twid.cert.h;
import java.util.Arrays;
import org.slf4j.Logger;
import org.spongycastle.asn1.x500.RDN;
import org.spongycastle.asn1.x500.X500Name;
import org.spongycastle.asn1.x500.X500NameBuilder;
import org.spongycastle.asn1.x500.style.BCStyle;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f implements com.twca.android.concurrent.a<h.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f86a;

    public f(h hVar) {
        this.f86a = hVar;
    }

    @Override // com.twca.android.concurrent.a
    public final int a(h.a aVar) {
        aVar.h = 6;
        try {
            com.twca.twid.data.entity.c cVar = aVar.g;
            if (cVar.I != 1) {
                k kVar = this.f86a.c;
                String str = aVar.d;
                String str2 = cVar.y;
                String str3 = cVar.K;
                kVar.getClass();
                byte[] bArrD = com.twca.android.util.b.d("testCertificate");
                com.twca.twid.crypto.a aVar2 = new com.twca.twid.crypto.a();
                aVar2.b = 1;
                Logger logger = com.twca.twid.crypto.f.f166a;
                String strA = com.twca.android.util.b.a((byte[]) com.twca.twid.crypto.f.a(str2, str3, Arrays.asList(bArrD), aVar2).get(0));
                com.twca.twid.crypto.k kVar2 = com.twca.twid.crypto.f.e;
                if (kVar2 == null) {
                    throw new IllegalStateException("缺少TWCA行動安控元件");
                }
                if (!kVar2.a(aVar2, str, strA, bArrD)) {
                    h.d.info("ParseCertStep: cert invalid");
                    return 2;
                }
            }
            com.twca.twid.crypto.h hVarA = com.twca.twid.crypto.f.a(aVar.d);
            aVar.g.e = hVarA.b.toUpperCase();
            com.twca.twid.data.entity.c cVar2 = aVar.g;
            cVar2.d = hVarA.f168a;
            String str4 = hVarA.e;
            cVar2.f = str4;
            String str5 = hVarA.f;
            cVar2.g = str5;
            cVar2.r = hVarA.d;
            cVar2.q = hVarA.c;
            cVar2.G = hVarA.g;
            StringBuilder sbAppend = new StringBuilder().append(str4).append("^");
            X500Name x500Name = new X500Name(str5);
            RDN[] rDNs = x500Name.getRDNs(BCStyle.C);
            RDN[] rDNs2 = x500Name.getRDNs(BCStyle.O);
            RDN[] rDNs3 = x500Name.getRDNs(BCStyle.OU);
            X500NameBuilder x500NameBuilder = new X500NameBuilder();
            for (RDN rdn : rDNs) {
                x500NameBuilder.addRDN(rdn.getFirst());
            }
            for (RDN rdn2 : rDNs2) {
                x500NameBuilder.addRDN(rdn2.getFirst());
            }
            for (RDN rdn3 : rDNs3) {
                x500NameBuilder.addRDN(rdn3.getFirst());
            }
            cVar2.k = sbAppend.append(x500NameBuilder.build().toString()).toString();
            try {
                aVar.g.H = com.twca.twid.crypto.f.b(com.twca.android.util.b.a(aVar.d)).longValue();
            } catch (Exception e) {
                Logger logger2 = h.d;
                logger2.error("setCertKeyUsage fail.", (Throwable) e);
                logger2.error("b64Cert = " + aVar.d);
            }
            h.d.debug("ParseCertStep: ok");
            return 1;
        } catch (com.twca.android.crypto.a e2) {
            h.d.error("ParseCertStep error: ", (Throwable) e2);
            return 2;
        }
    }
}
