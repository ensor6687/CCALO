package com.twca.mid.cert;

import android.support.v4.media.session.PlaybackStateCompat;
import com.twca.twid.client.TwidCrypto;
import java.util.HashMap;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class l extends p<l> {
    public final String f;
    public final String g;
    public final String h;
    public final long i;
    public final String[] j = {"cn", "sn", "issdn", "subdn", "nta", "ntb", "certb64", "certfinger"};

    public l(String str, String str2, long j, String str3) {
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11) throws java.lang.InterruptedException {
        /*
            r8 = this;
            boolean r0 = com.twca.mid.cert.j.c(r9)
            if (r0 == 0) goto L24
            com.twca.mid.core.c r0 = com.twca.mid.core.c.SUCCESS
            com.twca.mid.core.c r7 = com.twca.mid.core.c.a(r0)
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String[] r5 = r8.j
            int r4 = r5.length
            r3 = 0
            r2 = r3
        L16:
            if (r2 >= r4) goto L6e
            r1 = r5[r2]
            java.lang.Object r0 = r11.get(r1)
            r6.put(r1, r0)
            int r2 = r2 + 1
            goto L16
        L24:
            java.lang.String r0 = com.twca.mid.cert.b.f62a
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L3f
            com.twca.twid.client.TwidCrypto r0 = com.twca.mid.cert.p.c
            java.lang.String r1 = r8.f
            java.lang.String r2 = r8.h
            com.twca.mid.cert.l$$ExternalSyntheticLambda0 r7 = new com.twca.mid.cert.l$$ExternalSyntheticLambda0
            r7.<init>()
            r3 = 4108(0x100c, double:2.0296E-320)
            r5 = 0
            r0.getCert(r1, r2, r3, r5, r7)
            goto L88
        L3f:
            java.lang.String r0 = com.twca.mid.cert.b.c
            boolean r0 = r9.equals(r0)
            r3 = 0
            if (r0 != 0) goto L56
            com.twca.twid.client.e0 r0 = com.twca.twid.client.e0.OK
            r0 = 5073(0x13d1, float:7.109E-42)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L68
        L56:
            com.twca.twid.client.TwidCrypto r2 = com.twca.mid.cert.p.c
            java.lang.String r1 = com.twca.mid.cert.j.d
            java.lang.String r0 = r8.f
            r2.deleteCert(r1, r0, r3)
            com.twca.mid.core.c.a(r9, r10)
            com.twca.mid.core.c r0 = com.twca.mid.core.c.SDK_COMBINED_ERRNO
        L64:
            r8.a(r0, r3)
            goto L88
        L68:
            com.twca.mid.core.c.a(r9, r10)
            com.twca.mid.core.c r0 = com.twca.mid.core.c.SDK_COMBINED_ERRNO
            goto L64
        L6e:
            java.lang.String r2 = "errTry"
            boolean r0 = r11.containsKey(r2)
            java.lang.String r1 = "errorCount"
            if (r0 == 0) goto L89
            java.lang.Object r0 = r11.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L82:
            r6.put(r1, r0)
            r8.a(r7, r6)
        L88:
            return
        L89:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.mid.cert.l.a(java.lang.String, java.lang.String, java.util.Map):void");
    }

    public final void b(String str, String str2, Map<String, String> map) {
        if (!j.c(str)) {
            com.twca.mid.core.c.a(str, str2);
            a(com.twca.mid.core.c.SDK_COMBINED_ERRNO, (Map<String, Object>) null);
            return;
        }
        com.twca.mid.core.c.a(b.f62a, "密碼錯誤");
        com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
        HashMap map2 = new HashMap();
        if (map.containsKey("errTry")) {
            map2.put("errorCount", Integer.valueOf(map.get("errTry")));
        }
        a(cVar, map2);
    }

    public final void c() {
        String str;
        String str2 = this.f;
        if (str2 == null || (str = this.g) == null) {
            a(com.twca.mid.core.c.PORTAL_INVALID_PARAM, (Map<String, Object>) null);
            return;
        }
        long j = this.i;
        if ((j & PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) == PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            p.c.getCert(str2, this.h, j, 0L, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.l$$ExternalSyntheticLambda1
                @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                public final void onResult(String str3, String str4, Map map) throws InterruptedException {
                    this.f$0.a(str3, str4, map);
                }
            });
        } else {
            p.c.selectSignerEx(this.b, str2, str, this.h, j, 0L, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.l$$ExternalSyntheticLambda1
                @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                public final void onResult(String str3, String str4, Map map) throws InterruptedException {
                    this.f$0.a(str3, str4, map);
                }
            });
        }
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.l$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }
}
