package com.twca.twid.client;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class y implements Factory<j0> {

    /* renamed from: a, reason: collision with root package name */
    public final u f152a;
    public final Provider<k0> b;

    public y(u uVar, Provider<k0> provider) {
        this.f152a = uVar;
        this.b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        u uVar = this.f152a;
        k0 k0Var = this.b.get();
        uVar.getClass();
        return (j0) Preconditions.checkNotNull(k0Var, "Cannot return null from a non-@Nullable @Provides method");
    }
}
