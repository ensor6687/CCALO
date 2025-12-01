package com.twca.twid.client;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class h0 implements Factory<g0> {

    /* renamed from: a, reason: collision with root package name */
    public final Provider<Context> f139a;

    public h0(Provider<Context> provider) {
        this.f139a = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new g0(this.f139a.get());
    }
}
