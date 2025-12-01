package com.twca.twid.cert;

import com.twca.twid.crypto.r;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class i implements Factory<h> {

    /* renamed from: a, reason: collision with root package name */
    public final Provider<r> f89a;
    public final Provider<com.twca.twid.data.g> b;
    public final Provider<k> c;

    public i(Provider<r> provider, Provider<com.twca.twid.data.g> provider2, Provider<k> provider3) {
        this.f89a = provider;
        this.b = provider2;
        this.c = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new h(this.f89a.get(), this.b.get(), this.c.get());
    }
}
