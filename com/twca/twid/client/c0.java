package com.twca.twid.client;

import com.twca.android.task.d;
import com.twca.twid.client.TwidCrypto;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c0 implements com.twca.android.task.c<List<com.twca.twid.data.entity.h>, Integer> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TwidCrypto.z f132a;

    public c0(TwidCrypto.z zVar) {
        this.f132a = zVar;
    }

    @Override // com.twca.android.task.c
    public final void a(Object obj, d.b.a aVar) {
        this.f132a.a((List) obj, aVar);
    }
}
