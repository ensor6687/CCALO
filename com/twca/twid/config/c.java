package com.twca.twid.config;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c implements Factory<Context> {

    /* renamed from: a, reason: collision with root package name */
    public final b f156a;

    public c(b bVar) {
        this.f156a = bVar;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return (Context) Preconditions.checkNotNull(this.f156a.f155a, "Cannot return null from a non-@Nullable @Provides method");
    }
}
