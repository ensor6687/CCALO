package com.twca.twid.client;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class w implements Factory<f0> {

    /* renamed from: a, reason: collision with root package name */
    public final u f150a;
    public final Provider<g0> b;

    public w(u uVar, Provider<g0> provider) {
        this.f150a = uVar;
        this.b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        u uVar = this.f150a;
        g0 g0Var = this.b.get();
        uVar.getClass();
        return (f0) Preconditions.checkNotNull(g0Var, "Cannot return null from a non-@Nullable @Provides method");
    }
}
