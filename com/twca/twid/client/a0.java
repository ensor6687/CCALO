package com.twca.twid.client;

import android.content.Context;
import com.twca.android.task.d;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a0 implements com.twca.android.task.c<Void, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f126a;
    public final /* synthetic */ TwidCrypto b;

    public a0(TwidCrypto twidCrypto, Context context) {
        this.b = twidCrypto;
        this.f126a = context;
    }

    @Override // com.twca.android.task.c
    public final void a(Object obj, d.b.a aVar) {
        this.b.n.onRequestPermission("android.permission.READ_PHONE_STATE", new z(this, aVar));
    }
}
