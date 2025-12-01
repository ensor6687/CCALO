package com.twca.android.task;

import com.twca.android.task.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class a<V, E extends e> implements Runnable {
    public static final Logger c = LoggerFactory.getLogger((Class<?>) a.class);

    /* renamed from: a, reason: collision with root package name */
    public final b<V> f41a;
    public final d<E> b;

    public a(d<E> dVar, b<V> bVar) {
        this.b = dVar;
        this.f41a = bVar;
    }

    public final void a() {
        d<E> dVar = this.b;
        dVar.a((b<E>) this.f41a, (b<V>) dVar.f, (E) null);
    }

    public final void a(E e) {
        this.b.a((b<E>) this.f41a, (b<V>) e, (E) null);
    }

    public abstract void b();

    public void c() {
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            c();
        } catch (Exception e) {
            c.error("error: ", (Throwable) e);
            a(this.b.g);
        }
    }
}
