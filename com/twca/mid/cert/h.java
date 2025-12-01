package com.twca.mid.cert;

import android.content.Context;
import com.twca.twid.client.TwidCrypto;
import java.util.HashMap;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class h extends p<h> {
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String[] j = {"cn", "sn", "issdn", "subdn", "nta", "ntb", "certb64", "certfinger"};

    public class a implements TwidCrypto.ResultHandler {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Map f63a;

        public a(Map map) {
            this.f63a = map;
        }

        @Override // com.twca.twid.client.TwidCrypto.ResultHandler, com.twca.android.task.b
        public final void onResult(String str, String str2, Map<String, String> map) {
            com.twca.mid.core.c cVarA;
            if (j.c(str)) {
                cVarA = com.twca.mid.core.c.a(com.twca.mid.core.c.SUCCESS);
            } else {
                com.twca.mid.core.c.a(str, str2);
                cVarA = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            }
            h hVar = h.this;
            Map map2 = this.f63a;
            hVar.getClass();
            HashMap map3 = new HashMap();
            for (String str3 : hVar.j) {
                map3.put(str3, map2.get(str3));
            }
            hVar.a(cVarA, map3);
        }
    }

    public h(String str, String str2, String str3, String str4) {
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.h$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                this.f$0.c();
            }
        });
    }

    public final void c() throws InterruptedException {
        TwidCrypto twidCrypto = p.c;
        Context context = this.b;
        String str = this.f;
        String str2 = this.g;
        twidCrypto.importCert(context, str, str2, this.h, str2, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.h$$ExternalSyntheticLambda0
            @Override // com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str3, String str4, Map map) {
                this.f$0.a(str3, str4, map);
            }
        });
    }

    public final void a(String str, String str2, Map<String, String> map) {
        if (j.c(str)) {
            p.c.changePin(map.get("issdn"), map.get("sn"), this.g, this.i, new a(map));
        } else {
            com.twca.mid.core.c.a(str, str2);
            a(com.twca.mid.core.c.SDK_COMBINED_ERRNO, (Map<String, Object>) null);
        }
    }
}
