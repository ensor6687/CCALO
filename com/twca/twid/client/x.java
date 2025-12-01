package com.twca.twid.client;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class x implements Factory<i0> {

    /* renamed from: a, reason: collision with root package name */
    public final u f151a;

    public x(u uVar) {
        this.f151a = uVar;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f151a.getClass();
        return (i0) Preconditions.checkNotNull(new s(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
