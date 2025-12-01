package com.twca.mid.cert;

import android.content.Context;
import com.twca.twid.client.TwidCrypto;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class p<T> implements o {
    public static TwidCrypto c = null;
    public static com.twca.android.task.d<com.twca.mid.core.c> d = null;
    public static final AtomicBoolean e = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    public com.twca.mid.core.d<com.twca.mid.core.f<Map<String, Object>>, Void> f66a = new com.twca.mid.core.d() { // from class: com.twca.mid.cert.p$$ExternalSyntheticLambda0
        @Override // com.twca.mid.core.d
        public final Object apply(Object obj) {
            return p.a((com.twca.mid.core.f) obj);
        }
    };
    public Context b = null;

    public static /* synthetic */ Void a(com.twca.mid.core.f fVar) {
        return null;
    }

    public static void a(com.twca.android.task.d<com.twca.mid.core.c> dVar) {
        d = dVar;
    }

    public abstract void a();

    public final void a(com.twca.mid.core.c cVar, Map<String, Object> map) {
        e.set(false);
        d.a((com.twca.android.task.b<com.twca.mid.core.c>) this, (p<T>) cVar, (com.twca.mid.core.c) map);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[PHI: r2 r3
  0x0039: PHI (r2v2 org.json.JSONObject) = (r2v1 org.json.JSONObject), (r2v3 org.json.JSONObject) binds: [B:21:0x0064, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v3 java.lang.String) binds: [B:21:0x0064, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    @Override // com.twca.mid.core.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Void apply(com.twca.mid.core.f<java.util.Map<java.lang.String, java.lang.Object>> r9) {
        /*
            r8 = this;
            com.twca.mid.core.f r9 = (com.twca.mid.core.f) r9
            java.lang.String r3 = r9.f71a
            java.lang.String r7 = com.twca.mid.plugin.a.c
            boolean r0 = r3.contains(r7)
            r4 = 3
            r5 = 7
            r6 = 1
            if (r0 == 0) goto L75
            java.lang.String r2 = r3.substring(r6)
            org.json.JSONObject r1 = com.twca.mid.plugin.a.f78a
            java.lang.String r0 = com.twca.mid.plugin.a.b
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L9b
            boolean r0 = r0.has(r2)
        L21:
            if (r0 == 0) goto L3f
            java.lang.String r3 = r9.f71a
            boolean r0 = r3.contains(r7)
            if (r0 == 0) goto L48
            java.lang.String r3 = r3.substring(r6)
            org.json.JSONObject r1 = com.twca.mid.plugin.a.f78a
            java.lang.String r0 = com.twca.mid.plugin.a.b
            org.json.JSONObject r2 = r1.optJSONObject(r0)
            if (r2 == 0) goto L72
        L39:
            java.lang.String r0 = r2.optString(r3)
        L3d:
            r9.b = r0
        L3f:
            com.twca.mid.core.d<com.twca.mid.core.f<java.util.Map<java.lang.String, java.lang.Object>>, java.lang.Void> r0 = r8.f66a
            java.lang.Object r0 = r0.apply(r9)
            java.lang.Void r0 = (java.lang.Void) r0
            return r0
        L48:
            java.lang.String r0 = r3.trim()
            int r0 = r0.length()
            if (r0 != r5) goto L72
            org.json.JSONObject r1 = com.twca.mid.plugin.a.f78a
            java.lang.String r0 = com.twca.mid.plugin.a.b
            org.json.JSONObject r2 = r1.optJSONObject(r0)
            if (r2 == 0) goto L72
            java.lang.String r1 = r3.substring(r4)
            boolean r0 = r2.has(r3)
            if (r0 == 0) goto L67
            goto L39
        L67:
            boolean r0 = r2.has(r1)
            if (r0 == 0) goto L72
            java.lang.String r0 = r2.optString(r1)
            goto L3d
        L72:
            java.lang.String r0 = ""
            goto L3d
        L75:
            java.lang.String r0 = r3.trim()
            int r0 = r0.length()
            if (r0 != r5) goto L9b
            org.json.JSONObject r1 = com.twca.mid.plugin.a.f78a
            java.lang.String r0 = com.twca.mid.plugin.a.b
            org.json.JSONObject r2 = r1.optJSONObject(r0)
            if (r2 == 0) goto L9b
            java.lang.String r1 = r3.substring(r4)
            boolean r0 = r2.has(r3)
            if (r0 != 0) goto L99
            boolean r0 = r2.has(r1)
            if (r0 == 0) goto L9b
        L99:
            r0 = r6
            goto L21
        L9b:
            r0 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.mid.cert.p.apply(java.lang.Object):java.lang.Object");
    }

    public final void b() {
        if (e.getAndSet(true)) {
            return;
        }
        a();
    }
}
