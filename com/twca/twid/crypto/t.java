package com.twca.twid.crypto;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class t implements Factory<s> {

    /* renamed from: a, reason: collision with root package name */
    public final Provider<Context> f177a;
    public final Provider<u> b;

    public t(Provider<Context> provider, Provider<u> provider2) {
        this.f177a = provider;
        this.b = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new s(this.f177a.get(), this.b.get());
    }
}
