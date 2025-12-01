package com.twca.twid.cert;

import com.twca.twid.cert.a;
import com.twca.twid.cert.h;
import org.slf4j.Logger;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e implements com.twca.android.concurrent.a<h.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f85a;

    public e(h hVar) {
        this.f85a = hVar;
    }

    @Override // com.twca.android.concurrent.a
    public final int a(h.a aVar) {
        aVar.h = 7;
        try {
            boolean zA = this.f85a.b.a(aVar.g, aVar.f);
            Logger logger = h.d;
            logger.debug("StoreCertStep: {}", Boolean.valueOf(zA));
            if (!zA) {
                return 2;
            }
            logger.debug("StoreCertStep: ok");
            com.twca.twid.util.m.f204a.post(new a.C0047a());
            return 1;
        } catch (com.twca.twid.data.b e) {
            h.d.error("", (Throwable) e);
            return 2;
        }
    }
}
