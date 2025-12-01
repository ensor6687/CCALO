package com.twca.twid.cert;

import com.twca.twid.cert.h;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class g implements com.twca.android.concurrent.a<h.a> {
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean] */
    @Override // com.twca.android.concurrent.a
    public final int a(h.a aVar) {
        int i;
        aVar.h = 5;
        aVar.g = new com.twca.twid.data.entity.c();
        try {
            byte[] bArrA = com.twca.android.util.b.a(aVar.d);
            com.twca.twid.data.entity.e eVar = aVar.f;
            if (eVar.n == 1) {
                com.twca.twid.data.entity.c cVar = aVar.g;
                cVar.z = bArrA;
                cVar.y = eVar.o;
            } else {
                String str = eVar.h;
                String str2 = aVar.d;
                String str3 = eVar.p;
                com.twca.twid.crypto.k kVar = com.twca.twid.crypto.f.e;
                if (kVar == null) {
                    throw new IllegalStateException("缺少TWCA行動安控元件");
                }
                String strB = kVar.b(str, str2, str3);
                com.twca.twid.data.entity.c cVar2 = aVar.g;
                cVar2.z = bArrA;
                cVar2.y = strB;
            }
            com.twca.twid.data.entity.c cVar3 = aVar.g;
            cVar3.b = aVar.c;
            com.twca.twid.data.entity.e eVar2 = aVar.f;
            cVar3.i = eVar2.f186a;
            cVar3.B = eVar2.j;
            cVar3.C = eVar2.k > 0;
            cVar3.E = eVar2.l;
            cVar3.u = eVar2.m;
            int iA = com.twca.twid.data.type.c.a(eVar2.d);
            if (iA == 0) {
                i = 0;
            } else {
                if (iA == 0) {
                    throw null;
                }
                i = iA - 1;
            }
            cVar3.v = i;
            com.twca.twid.data.entity.c cVar4 = aVar.g;
            ?? r0 = aVar.f.e;
            cVar4.getClass();
            cVar4.w = r0 > 0;
            com.twca.twid.data.entity.c cVar5 = aVar.g;
            com.twca.twid.data.entity.e eVar3 = aVar.f;
            cVar5.x = eVar3.f;
            cVar5.K = eVar3.p;
            cVar5.I = eVar3.n;
            cVar5.J = eVar3.o;
            cVar5.c = 3;
            cVar5.h = 1;
            cVar5.o = aVar.b;
            cVar5.j = false;
            h.d.debug("ImportCertStep: ok");
            return 1;
        } catch (com.twca.android.crypto.a e) {
            h.d.error("PrepareResultStep importCert error: ", (Throwable) e);
            return 2;
        }
    }
}
