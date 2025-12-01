package com.twca.android.concurrent;

import com.twca.twid.cert.h;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c<THolder> {
    public d<THolder> b;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f38a = new ArrayList();
    public int c = 0;
    public int d = 1;
    public boolean e = false;

    public static class a<THolder> {

        /* renamed from: a, reason: collision with root package name */
        public final com.twca.android.concurrent.a<THolder> f39a;
        public final boolean b = false;

        public a(com.twca.android.concurrent.a aVar) {
            this.f39a = aVar;
        }
    }

    public final void a(h.a aVar) {
        if (this.e || this.d == 2) {
            throw new IllegalStateException("Unable to continue task after error");
        }
        while (this.c < this.f38a.size()) {
            a aVar2 = (a) this.f38a.get(this.c);
            int iA = aVar2.f39a.a(aVar);
            this.d = iA;
            if (iA != 1) {
                if (!aVar2.b) {
                    return;
                } else {
                    this.d = 1;
                }
            }
            this.c++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r4, com.twca.twid.cert.h.a r5, java.lang.Exception r6) {
        /*
            r3 = this;
            r0 = 1
            r3.e = r0
            com.twca.android.concurrent.d<THolder> r2 = r3.b
            if (r2 == 0) goto L13
            com.twca.twid.cert.d r2 = (com.twca.twid.cert.d) r2
            if (r4 == 0) goto L14
            com.twca.twid.cert.b$a r1 = r2.f84a
            r1.f82a = r0
            com.twca.twid.data.entity.c r0 = r5.g
            r1.b = r0
        L13:
            return
        L14:
            if (r6 == 0) goto L28
            org.slf4j.Logger r1 = com.twca.twid.cert.h.d
            java.lang.String r0 = "ImportCert error: "
            r1.error(r0, r6)
            boolean r0 = r6 instanceof java.lang.SecurityException
            if (r0 == 0) goto L28
            com.twca.twid.cert.b$a r1 = r2.f84a
            r0 = 8
        L25:
            r1.f82a = r0
            goto L13
        L28:
            com.twca.twid.cert.b$a r1 = r2.f84a
            int r0 = r5.h
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.android.concurrent.c.a(boolean, com.twca.twid.cert.h$a, java.lang.Exception):void");
    }
}
