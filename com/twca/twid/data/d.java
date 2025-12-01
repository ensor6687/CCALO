package com.twca.twid.data;

import android.content.Context;
import com.twca.twid.crypto.r;
import com.twca.twid.crypto.u;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d implements Factory<f> {

    /* renamed from: a, reason: collision with root package name */
    public final c f181a;
    public final Provider<Context> b;
    public final Provider<u> c;
    public final Provider<r> d;

    public d(c cVar, Provider<Context> provider, Provider<u> provider2, Provider<r> provider3) {
        this.f181a = cVar;
        this.b = provider;
        this.c = provider2;
        this.d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        c cVar = this.f181a;
        Context context = this.b.get();
        u uVar = this.c.get();
        r rVar = this.d.get();
        cVar.getClass();
        System.loadLibrary("sqlcipher");
        return (f) Preconditions.checkNotNull(new f(context, uVar, rVar), "Cannot return null from a non-@Nullable @Provides method");
    }
}
