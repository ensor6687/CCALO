package com.twca.twid.config;

import android.content.Context;
import com.twca.twid.cert.l;
import com.twca.twid.cert.m;
import com.twca.twid.client.TwidCrypto;
import com.twca.twid.client.f0;
import com.twca.twid.client.h0;
import com.twca.twid.client.i0;
import com.twca.twid.client.j0;
import com.twca.twid.client.l0;
import com.twca.twid.client.v;
import com.twca.twid.client.x;
import com.twca.twid.client.y;
import com.twca.twid.crypto.k;
import com.twca.twid.crypto.n;
import com.twca.twid.crypto.o;
import com.twca.twid.crypto.p;
import com.twca.twid.crypto.q;
import com.twca.twid.crypto.r;
import com.twca.twid.crypto.t;
import com.twca.twid.crypto.u;
import com.twca.twid.crypto.w;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a implements f {

    /* renamed from: a, reason: collision with root package name */
    public Provider<Context> f154a;
    public Provider<g> b;
    public Provider<u> c;
    public Provider<r> d;
    public Provider<com.twca.twid.data.g> e;
    public Provider<k> f;
    public Provider<com.twca.twid.client.e> g;
    public Provider<i0> h;
    public Provider<com.twca.twid.cert.k> i;
    public Provider<j0> j;
    public Provider<com.twca.twid.cert.b> k;
    public Provider<f0> l;

    public a(b bVar, n nVar, com.twca.twid.data.c cVar, m mVar, com.twca.twid.client.u uVar) {
        a(bVar, nVar, cVar, mVar, uVar);
    }

    public final void a(b bVar, n nVar, com.twca.twid.data.c cVar, m mVar, com.twca.twid.client.u uVar) {
        Provider<Context> provider = DoubleCheck.provider(new c(bVar));
        this.f154a = provider;
        this.b = DoubleCheck.provider(new d(bVar, DoubleCheck.provider(new i(provider))));
        Provider<u> provider2 = DoubleCheck.provider(new q(nVar, DoubleCheck.provider(w.f179a)));
        this.c = provider2;
        Provider<r> provider3 = DoubleCheck.provider(new p(nVar, DoubleCheck.provider(new t(this.f154a, provider2))));
        this.d = provider3;
        this.e = DoubleCheck.provider(new com.twca.twid.data.e(cVar, DoubleCheck.provider(new com.twca.twid.data.d(cVar, this.f154a, this.c, provider3)), this.d, this.c));
        this.f = DoubleCheck.provider(new o(nVar, DoubleCheck.provider(new com.twca.twid.crypto.m(this.f154a))));
        this.g = DoubleCheck.provider(new v(uVar));
        this.h = DoubleCheck.provider(new x(uVar));
        this.i = DoubleCheck.provider(new l(this.b, this.e, this.d));
        this.j = DoubleCheck.provider(new y(uVar, DoubleCheck.provider(new l0(this.e))));
        this.k = DoubleCheck.provider(new com.twca.twid.cert.n(mVar, DoubleCheck.provider(new com.twca.twid.cert.i(this.d, this.e, this.i))));
        this.l = DoubleCheck.provider(new com.twca.twid.client.w(uVar, DoubleCheck.provider(new h0(this.f154a))));
    }

    public final TwidCrypto a() {
        TwidCrypto twidCrypto = new TwidCrypto(this.e.get());
        twidCrypto.f112a = this.g.get();
        twidCrypto.b = this.h.get();
        twidCrypto.c = this.b.get();
        twidCrypto.d = this.i.get();
        twidCrypto.e = this.j.get();
        twidCrypto.f = this.k.get();
        twidCrypto.g = this.l.get();
        twidCrypto.h = this.d.get();
        return twidCrypto;
    }
}
