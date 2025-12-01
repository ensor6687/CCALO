package com.twca.mid.cert;

import com.twca.twid.client.TwidCrypto;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class i extends p<i> {
    public final String f;
    public final String g;
    public final String h;
    public final long i;
    public final List<String> j;
    public final HashMap k = new HashMap();

    public i(String str, String str2, String str3, long j, List<String> list) {
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = j;
        this.j = list;
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.i$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11) throws java.lang.InterruptedException {
        /*
            r8 = this;
            boolean r0 = com.twca.mid.cert.j.c(r9)
            if (r0 == 0) goto L1e
            java.util.HashMap r2 = r8.k
            java.lang.String r1 = "certb64"
            java.lang.Object r0 = r11.get(r1)
            r2.put(r1, r0)
            com.twca.twid.client.TwidCrypto r2 = com.twca.mid.cert.p.c
            java.util.List<java.lang.String> r1 = r8.j
            com.twca.mid.cert.i$$ExternalSyntheticLambda0 r0 = new com.twca.mid.cert.i$$ExternalSyntheticLambda0
            r0.<init>()
            r2.signPkcs1FromHashBatch(r1, r0)
        L1d:
            return
        L1e:
            java.lang.String r0 = com.twca.mid.cert.b.f62a
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L39
            com.twca.twid.client.TwidCrypto r0 = com.twca.mid.cert.p.c
            java.lang.String r1 = r8.f
            java.lang.String r2 = r8.h
            com.twca.mid.cert.i$$ExternalSyntheticLambda1 r7 = new com.twca.mid.cert.i$$ExternalSyntheticLambda1
            r7.<init>()
            r3 = 4108(0x100c, double:2.0296E-320)
            r5 = 0
            r0.getCert(r1, r2, r3, r5, r7)
            goto L1d
        L39:
            java.lang.String r0 = com.twca.mid.cert.b.c
            boolean r0 = r9.equals(r0)
            r3 = 0
            if (r0 != 0) goto L50
            com.twca.twid.client.e0 r0 = com.twca.twid.client.e0.OK
            r0 = 5073(0x13d1, float:7.109E-42)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L62
        L50:
            com.twca.twid.client.TwidCrypto r2 = com.twca.mid.cert.p.c
            java.lang.String r1 = com.twca.mid.cert.j.d
            java.lang.String r0 = r8.f
            r2.deleteCert(r1, r0, r3)
            com.twca.mid.core.c.a(r9, r10)
            com.twca.mid.core.c r0 = com.twca.mid.core.c.SDK_COMBINED_ERRNO
        L5e:
            r8.a(r0, r3)
            goto L1d
        L62:
            com.twca.mid.core.c.a(r9, r10)
            com.twca.mid.core.c r0 = com.twca.mid.core.c.SDK_COMBINED_ERRNO
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.mid.cert.i.b(java.lang.String, java.lang.String, java.util.Map):void");
    }

    public final void c() {
        p.c.selectSignerEx(this.b, this.f, this.g, this.h, this.i, 0L, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.i$$ExternalSyntheticLambda2
            @Override // com.twca.twid.client.TwidCrypto.ResultHandler
            public final void onResult(String str, String str2, Map map) throws InterruptedException {
                this.f$0.b(str, str2, map);
            }
        });
    }

    public final void a(String str, String str2, Map<String, String> map) {
        if (j.c(str)) {
            com.twca.mid.core.c.a(b.f62a, "密碼錯誤");
            com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            HashMap map2 = new HashMap();
            if (map.containsKey("errTry")) {
                map2.put("errorCount", Integer.valueOf(map.get("errTry")));
            }
            a(cVar, map2);
            return;
        }
        com.twca.mid.core.c.a(str, str2);
        a(com.twca.mid.core.c.SDK_COMBINED_ERRNO, (Map<String, Object>) null);
    }

    public final void c(String str, String str2, Map<String, String> map) {
        com.twca.mid.core.c cVar = com.twca.mid.core.c.SUCCESS;
        if (j.c(str)) {
            this.k.put("certb64", map.get("certb64"));
            this.k.put("signature", map.get("signature"));
            a(com.twca.mid.core.c.a(cVar), this.k);
        } else {
            com.twca.mid.core.c.a(str, str2);
            a(com.twca.mid.core.c.SDK_COMBINED_ERRNO, (Map<String, Object>) null);
        }
    }
}
