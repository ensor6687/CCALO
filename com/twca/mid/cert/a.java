package com.twca.mid.cert;

import com.twca.twid.client.TwidCrypto;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a extends p<a> {
    public com.twca.mid.core.c f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;

    /* renamed from: com.twca.mid.cert.a$a, reason: collision with other inner class name */
    public class C0046a implements TwidCrypto.ResultHandler {
        public C0046a() {
        }

        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) {
            a aVar;
            com.twca.mid.core.c cVarA;
            if (j.c(str)) {
                aVar = a.this;
                cVarA = com.twca.mid.core.c.a(com.twca.mid.core.c.SUCCESS);
            } else {
                aVar = a.this;
                com.twca.mid.core.c.a(str, str2);
                cVarA = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            }
            aVar.f = cVarA;
            a aVar2 = a.this;
            aVar2.a(aVar2.f, (Map<String, Object>) null);
        }
    }

    public a(String str, String str2, String str3, String str4) {
        this.g = str == null ? "" : str;
        this.h = str2 == null ? "" : str2;
        this.i = str3 == null ? "" : str3;
        this.j = str4 == null ? "" : str4;
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    public final void c() {
        p.c.changePin(this.g, this.h, this.i, this.j, new C0046a());
    }
}
