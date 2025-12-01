package com.twca.twid.cert;

import com.twca.twid.crypto.r;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class h implements b {
    public static final Logger d = LoggerFactory.getLogger((Class<?>) h.class);

    /* renamed from: a, reason: collision with root package name */
    public final r f87a;
    public final com.twca.twid.data.g b;
    public final k c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final long f88a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public com.twca.twid.data.entity.e f;
        public com.twca.twid.data.entity.c g;
        public int h;

        public a(String str, String str2, String str3, long j, String str4) {
            this.f88a = j;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
        }
    }

    @Inject
    public h(r rVar, com.twca.twid.data.g gVar, k kVar) {
        this.f87a = rVar;
        this.b = gVar;
        this.c = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0091 A[PHI: r2
  0x0091: PHI (r2v6 'e' java.lang.Exception) = (r2v5 'e' java.lang.Exception), (r2v7 'e' java.lang.Exception) binds: [B:14:0x008a, B:16:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.twca.twid.cert.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.twca.twid.cert.b.a a(java.lang.String r14, java.lang.String r15, java.lang.String r16, long r17, java.lang.String r19) {
        /*
            r13 = this;
            r0 = r13
            org.slf4j.Logger r1 = com.twca.twid.cert.h.d
            java.lang.String r0 = "execute ImportCert"
            r1.debug(r0)
            com.twca.twid.cert.b$a r5 = new com.twca.twid.cert.b$a
            r5.<init>()
            java.lang.String r0 = "new ImportCert Task"
            r1.debug(r0)
            com.twca.android.concurrent.c r4 = new com.twca.android.concurrent.c
            r4.<init>()
            com.twca.twid.cert.c r2 = new com.twca.twid.cert.c
            r2.<init>(r13)
            java.util.ArrayList r1 = r4.f38a
            com.twca.android.concurrent.c$a r0 = new com.twca.android.concurrent.c$a
            r0.<init>(r2)
            r1.add(r0)
            com.twca.twid.cert.g r2 = new com.twca.twid.cert.g
            r2.<init>()
            java.util.ArrayList r1 = r4.f38a
            com.twca.android.concurrent.c$a r0 = new com.twca.android.concurrent.c$a
            r0.<init>(r2)
            r1.add(r0)
            com.twca.twid.cert.f r2 = new com.twca.twid.cert.f
            r2.<init>(r13)
            java.util.ArrayList r1 = r4.f38a
            com.twca.android.concurrent.c$a r0 = new com.twca.android.concurrent.c$a
            r0.<init>(r2)
            r1.add(r0)
            com.twca.twid.cert.e r2 = new com.twca.twid.cert.e
            r2.<init>(r13)
            java.util.ArrayList r1 = r4.f38a
            com.twca.android.concurrent.c$a r0 = new com.twca.android.concurrent.c$a
            r0.<init>(r2)
            r1.add(r0)
            com.twca.twid.cert.d r0 = new com.twca.twid.cert.d
            r0.<init>(r5)
            r4.b = r0
            com.twca.twid.cert.h$a r6 = new com.twca.twid.cert.h$a
            r10 = r17
            r9 = r16
            r8 = r15
            r12 = r19
            r7 = r14
            r6.<init>(r7, r8, r9, r10, r12)
            boolean r0 = r4.e
            if (r0 == 0) goto L6c
        L6b:
            return r5
        L6c:
            int r0 = r4.d
            r3 = 0
            r2 = 2
            if (r0 == r2) goto L86
            int r1 = r4.c
            java.util.ArrayList r0 = r4.f38a
            int r0 = r0.size()
            if (r1 >= r0) goto L86
            r4.a(r6)     // Catch: java.lang.Exception -> L90
            int r1 = r4.d
            r0 = 3
            if (r1 != r0) goto L86
            r4.d = r2
        L86:
            int r1 = r4.d
            r2 = 0
            r0 = 1
            if (r1 != r0) goto L91
            r4.a(r0, r6, r2)
            goto L6b
        L90:
            r2 = move-exception
        L91:
            r4.a(r3, r6, r2)
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.cert.h.a(java.lang.String, java.lang.String, java.lang.String, long, java.lang.String):com.twca.twid.cert.b$a");
    }
}
