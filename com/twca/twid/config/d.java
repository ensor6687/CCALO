package com.twca.twid.config;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d implements Factory<g> {

    /* renamed from: a, reason: collision with root package name */
    public final b f157a;
    public final Provider<h> b;

    public d(b bVar, Provider<h> provider) {
        this.f157a = bVar;
        this.b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        b bVar = this.f157a;
        h hVar = this.b.get();
        bVar.getClass();
        return (g) Preconditions.checkNotNull(hVar, "Cannot return null from a non-@Nullable @Provides method");
    }
}
