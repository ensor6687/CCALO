package com.twca.twid.client;

import com.twca.android.task.d;
import java.util.Date;
import org.slf4j.Logger;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class t implements e {
    @Override // com.twca.twid.client.e
    public final void a(q qVar) {
        new Date();
        Logger logger = TwidBrowserClient.u;
        logger.info("SelectSignerEx: onTimeSyncCompleted");
        logger.info("SelectSignerEx: verifyToken");
        TwidBrowserClient twidBrowserClient = TwidBrowserClient.this;
        i0 i0Var = twidBrowserClient.b;
        long j = twidBrowserClient.k.f187a;
        twidBrowserClient.j.getUrl();
        i0Var.a();
        ((d.b.a) qVar.f146a).a(e0.OK);
    }
}
