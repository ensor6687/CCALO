package com.twca.twid.client;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class v implements Factory<e> {

    /* renamed from: a, reason: collision with root package name */
    public final u f149a;

    public v(u uVar) {
        this.f149a = uVar;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f149a.getClass();
        return (e) Preconditions.checkNotNull(new t(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
