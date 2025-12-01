package com.twca.twid.crypto;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class m implements Factory<l> {

    /* renamed from: a, reason: collision with root package name */
    public final Provider<Context> f172a;

    public m(Provider<Context> provider) {
        this.f172a = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new l(this.f172a.get());
    }
}
