package com.twca.twid.cert;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class n implements Factory<b> {

    /* renamed from: a, reason: collision with root package name */
    public final m f93a;
    public final Provider<h> b;

    public n(m mVar, Provider<h> provider) {
        this.f93a = mVar;
        this.b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        m mVar = this.f93a;
        h hVar = this.b.get();
        mVar.getClass();
        return (b) Preconditions.checkNotNull(hVar, "Cannot return null from a non-@Nullable @Provides method");
    }
}
