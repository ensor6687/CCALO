package com.twca.twid.crypto;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class o implements Factory<k> {

    /* renamed from: a, reason: collision with root package name */
    public final n f173a;
    public final Provider<l> b;

    public o(n nVar, Provider<l> provider) {
        this.f173a = nVar;
        this.b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        n nVar = this.f173a;
        l lVar = this.b.get();
        nVar.getClass();
        return (k) Preconditions.checkNotNull(lVar, "Cannot return null from a non-@Nullable @Provides method");
    }
}
