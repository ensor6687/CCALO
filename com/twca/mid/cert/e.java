package com.twca.mid.cert;

import com.twca.mid.MidReqParam;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e extends p<e> {
    public final com.twca.mid.e f;
    public final d g;
    public final HashMap h = new HashMap();
    public final String i;

    public e(String str, String str2, String str3, String str4, MidReqParam midReqParam, String str5, String str6) {
        this.i = str6;
        this.f = new com.twca.mid.e(midReqParam, str4, str2, str3, false);
        this.g = new d(str, midReqParam.getRocid(), str5, str6);
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        com.twca.mid.e eVar = this.f;
        eVar.f66a = new com.twca.mid.core.d() { // from class: com.twca.mid.cert.e$$ExternalSyntheticLambda1
            @Override // com.twca.mid.core.d
            public final Object apply(Object obj) {
                return this.f$0.c((com.twca.mid.core.f) obj);
            }
        };
        eVar.a();
    }

    public final Void b(com.twca.mid.core.f<Map<String, Object>> fVar) throws JSONException {
        if (j.b(fVar.f71a)) {
            this.h.putAll(fVar.c);
            a(com.twca.mid.core.c.a(com.twca.mid.core.c.SUCCESS), this.h);
        } else {
            com.twca.mid.f.b(fVar.a(), "MIDSDK.DoMidCert", this.i);
            a(fVar.a(), (Map<String, Object>) null);
        }
        return null;
    }

    public final Void c(com.twca.mid.core.f<Map<String, Object>> fVar) throws InterruptedException {
        if (j.b(fVar.f71a)) {
            this.h.putAll(fVar.c);
            d dVar = this.g;
            dVar.f66a = new com.twca.mid.core.d() { // from class: com.twca.mid.cert.e$$ExternalSyntheticLambda0
                @Override // com.twca.mid.core.d
                public final Object apply(Object obj) {
                    return this.f$0.b((com.twca.mid.core.f) obj);
                }
            };
            dVar.a();
        } else {
            a(fVar.a(), (Map<String, Object>) null);
        }
        return null;
    }
}
