package com.twca.mid.cert;

import android.content.Context;
import com.twca.twid.client.TwidCrypto;
import java.util.HashMap;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class g extends p<g> {
    public final String f;
    public final String g;
    public final String h;
    public final HashMap i = new HashMap();

    public g(String str, String str2, String str3) {
        this.f = str2;
        this.g = str3;
        this.h = str;
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.g$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    public final void b(String str, String str2, Map<String, String> map) {
        com.twca.mid.core.c cVar = com.twca.mid.core.c.IDPAAS_NO_CERT_GEN_GERTTX;
        if (j.c(str)) {
            this.i.put("CSR", map.get("csr"));
            a(com.twca.mid.core.c.a(cVar), this.i);
        } else {
            com.twca.mid.core.c.a(str, str2);
            a(com.twca.mid.core.c.SDK_COMBINED_ERRNO, (Map<String, Object>) null);
        }
    }

    public final void c() {
        com.twca.mid.core.c cVarA;
        String str;
        String str2 = this.f;
        if (str2 == null || (str = this.g) == null) {
            cVarA = com.twca.mid.core.c.PORTAL_INVALID_PARAM;
        } else {
            if (str.contains(str2)) {
                p.c.getCert(this.g, "", 4108L, 0L, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.g$$ExternalSyntheticLambda2
                    @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                    public final void onResult(String str3, String str4, Map map) throws InterruptedException {
                        this.f$0.a(str3, str4, map);
                    }
                });
                return;
            }
            cVarA = com.twca.mid.core.c.a(com.twca.mid.core.c.PORTAL_INVALID_PARAM);
        }
        a(cVarA, (Map<String, Object>) null);
    }

    public final void a(String str, String str2, Map<String, String> map) throws InterruptedException {
        com.twca.mid.core.c cVar = com.twca.mid.core.c.SUCCESS;
        if (j.c(str)) {
            this.i.put("sn", map.get("sn"));
            this.i.put("cn", map.get("cn"));
            this.i.put("certb64", map.get("certb64"));
            this.i.put("subdn", map.get("subdn"));
            a(com.twca.mid.core.c.a(cVar), this.i);
            return;
        }
        p.c.queryDeviceID(this.b, this.h, this.f, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.g$$ExternalSyntheticLambda1
            @Override // com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str3, String str4, Map map2) throws InterruptedException {
                this.f$0.c(str3, str4, map2);
            }
        });
    }

    public final void c(String str, String str2, Map<String, String> map) throws InterruptedException {
        if (j.c(str)) {
            this.i.put("DeviceType", map.get("deviceType"));
            this.i.put("DeviceId", map.get("deviceId"));
            this.i.put("VenderId", map.get("vendor"));
            TwidCrypto twidCrypto = p.c;
            Context context = this.b;
            String str3 = this.h;
            String str4 = this.f;
            twidCrypto.makeCSREx(context, 2048, str3, str4, str4, 0, j.c.toString(), new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.g$$ExternalSyntheticLambda0
                @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                public final void onResult(String str5, String str6, Map map2) {
                    this.f$0.b(str5, str6, map2);
                }
            });
            return;
        }
        com.twca.mid.core.c.a(str, str2);
        a(com.twca.mid.core.c.SDK_COMBINED_ERRNO, (Map<String, Object>) null);
    }
}
