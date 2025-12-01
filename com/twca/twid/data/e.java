package com.twca.twid.data;

import com.twca.twid.crypto.r;
import com.twca.twid.crypto.u;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e implements Factory<g> {

    /* renamed from: a, reason: collision with root package name */
    public final c f182a;
    public final Provider<f> b;
    public final Provider<r> c;
    public final Provider<u> d;

    public e(c cVar, Provider<f> provider, Provider<r> provider2, Provider<u> provider3) {
        this.f182a = cVar;
        this.b = provider;
        this.c = provider2;
        this.d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        c cVar = this.f182a;
        f fVar = this.b.get();
        r rVar = this.c.get();
        u uVar = this.d.get();
        cVar.getClass();
        return (g) Preconditions.checkNotNull(new g(fVar, rVar, uVar), "Cannot return null from a non-@Nullable @Provides method");
    }
}
