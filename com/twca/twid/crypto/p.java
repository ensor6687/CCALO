package com.twca.twid.crypto;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class p implements Factory<r> {

    /* renamed from: a, reason: collision with root package name */
    public final n f174a;
    public final Provider<s> b;

    public p(n nVar, Provider<s> provider) {
        this.f174a = nVar;
        this.b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        n nVar = this.f174a;
        s sVar = this.b.get();
        nVar.getClass();
        return (r) Preconditions.checkNotNull(sVar, "Cannot return null from a non-@Nullable @Provides method");
    }
}
