package com.twca.twid.crypto;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class q implements Factory<u> {

    /* renamed from: a, reason: collision with root package name */
    public final n f175a;
    public final Provider<v> b;

    public q(n nVar, Provider<v> provider) {
        this.f175a = nVar;
        this.b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        n nVar = this.f175a;
        v vVar = this.b.get();
        nVar.getClass();
        return (u) Preconditions.checkNotNull(vVar, "Cannot return null from a non-@Nullable @Provides method");
    }
}
