package com.twca.twid.cert;

import com.twca.twid.crypto.r;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class l implements Factory<k> {

    /* renamed from: a, reason: collision with root package name */
    public final Provider<com.twca.twid.config.g> f92a;
    public final Provider<com.twca.twid.data.g> b;
    public final Provider<r> c;

    public l(Provider<com.twca.twid.config.g> provider, Provider<com.twca.twid.data.g> provider2, Provider<r> provider3) {
        this.f92a = provider;
        this.b = provider2;
        this.c = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new k(this.f92a.get(), this.b.get(), this.c.get());
    }
}
