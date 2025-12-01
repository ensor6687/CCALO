package com.twca.twid.client;

import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class l0 implements Factory<k0> {

    /* renamed from: a, reason: collision with root package name */
    public final Provider<com.twca.twid.data.g> f143a;

    public l0(Provider<com.twca.twid.data.g> provider) {
        this.f143a = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new k0(this.f143a.get());
    }
}
