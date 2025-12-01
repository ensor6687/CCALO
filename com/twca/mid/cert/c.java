package com.twca.mid.cert;

import com.twca.twid.client.TwidCrypto;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c extends p<c> {
    public final String f;
    public com.twca.mid.core.c g = com.twca.mid.core.c.SUCCESS;

    public c(String str) {
        this.f = str;
    }

    public final void a(String str, String str2, Map<String, String> map) {
        if (!j.c(str)) {
            com.twca.mid.core.c.a(str, str2);
            this.g = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
        }
        com.twca.mid.core.c cVarA = com.twca.mid.core.c.a(this.g);
        this.g = cVarA;
        a(cVarA, (Map<String, Object>) null);
    }

    public final void c() throws InterruptedException {
        p.c.deleteCert(j.d, this.f, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.c$$ExternalSyntheticLambda1
            @Override // com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str, String str2, Map map) {
                this.f$0.a(str, str2, map);
            }
        });
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                this.f$0.c();
            }
        });
    }
}
