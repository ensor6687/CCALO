package com.twca.twid.client;

import com.twca.android.task.d;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class i implements com.twca.android.task.c<Void, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TwidBrowserClient f140a;

    public i(TwidBrowserClient twidBrowserClient) {
        this.f140a = twidBrowserClient;
    }

    @Override // com.twca.android.task.c
    public final void a(Object obj, d.b.a aVar) {
        TwidBrowserClient twidBrowserClient = this.f140a;
        boolean zOnDone = twidBrowserClient.r.onDone(twidBrowserClient, twidBrowserClient.j, false);
        if (zOnDone) {
            TwidBrowserClient.u.info("terminate client after cert process done");
            this.f140a.destroy();
        }
        aVar.a(Boolean.valueOf(zOnDone));
    }
}
