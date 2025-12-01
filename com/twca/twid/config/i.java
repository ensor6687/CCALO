package com.twca.twid.config;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class i implements Factory<h> {

    /* renamed from: a, reason: collision with root package name */
    public final Provider<Context> f160a;

    public i(Provider<Context> provider) {
        this.f160a = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new h(this.f160a.get());
    }
}
