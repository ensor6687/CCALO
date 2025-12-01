package com.twca.android.task;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.twca.android.task.e;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d<E extends e> {
    public static final Logger i = LoggerFactory.getLogger((Class<?>) d.class);
    public static final AtomicInteger j = new AtomicInteger(1);

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f42a;
    public volatile boolean b;
    public int c;
    public c d;
    public final HandlerC0045d e;
    public final E f;
    public final E g;
    public final E h;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.twca.android.task.b f43a;
        public final /* synthetic */ e b;
        public final /* synthetic */ Object c;

        public a(com.twca.android.task.b bVar, e eVar, Object obj) {
            this.f43a = bVar;
            this.b = eVar;
            this.c = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f43a.onResult(this.b.a(), this.b.b(), this.c);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.twca.android.task.c f44a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ g c;
        public final /* synthetic */ CountDownLatch d;

        /* JADX INFO: Add missing generic type declarations: [R] */
        public class a<R> implements f<R> {
            public a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void a(R r) {
                if (r != 0) {
                    b.this.c.b = r;
                } else {
                    b bVar = b.this;
                    bVar.c.f48a = d.this.h;
                }
                b.this.d.countDown();
            }
        }

        public b(com.twca.android.task.c cVar, Object obj, g gVar, CountDownLatch countDownLatch) {
            this.f44a = cVar;
            this.b = obj;
            this.c = gVar;
            this.d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f44a.a(this.b, new a());
            } catch (Throwable th) {
                d.i.error("invoke error", th);
                this.c.f48a = d.this.g;
                this.d.countDown();
            }
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f46a;
        public final Handler b;
        public final CountDownLatch c;

        public c(Runnable runnable, Looper looper) {
            this.f46a = runnable;
            if (looper != null) {
                this.b = new Handler(looper);
            } else {
                this.c = new CountDownLatch(1);
            }
        }
    }

    /* renamed from: com.twca.android.task.d$d, reason: collision with other inner class name */
    public class HandlerC0045d extends Handler {
        public HandlerC0045d(Looper looper) {
            super(looper);
        }

        public /* synthetic */ HandlerC0045d(d dVar, Looper looper, int i) {
            this(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            d dVar = d.this;
            c cVar = (c) message.obj;
            dVar.d = cVar;
            if (cVar.b == null) {
                CountDownLatch countDownLatch = cVar.c;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            }
            try {
                cVar.f46a.run();
            } catch (Exception e) {
                d.i.error("task execution error: ", (Throwable) e);
            }
        }
    }

    public d(E e, E e2, E e3) {
        this.f = e;
        this.g = e2;
        this.h = e3;
        HandlerThread handlerThread = new HandlerThread("Thread-queue-" + j.getAndIncrement(), 5);
        this.f42a = handlerThread;
        handlerThread.start();
        this.b = false;
        this.e = new HandlerC0045d(this, handlerThread.getLooper(), 0);
    }

    public final <P, R> g<R, E> a(P p, com.twca.android.task.c<P, R> cVar, int i2) throws InterruptedException {
        if (com.twca.android.util.d.a()) {
            throw new IllegalThreadStateException("caller should not be running on main thread");
        }
        g<R, E> gVar = new g<>();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        com.twca.android.util.d.a(new b(cVar, p, gVar, countDownLatch));
        if (i2 <= 0) {
            countDownLatch.await();
        } else if (!countDownLatch.await(i2, TimeUnit.SECONDS)) {
            return new g<>((e) this.h);
        }
        return gVar;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        this.f42a.quit();
        this.b = true;
    }

    public final void a(Runnable runnable) throws InterruptedException {
        if (this.b) {
            return;
        }
        if (Thread.currentThread() == this.f42a) {
            this.c++;
            runnable.run();
            int i2 = this.c;
            if (i2 > 0) {
                this.c = i2 - 1;
                return;
            }
            return;
        }
        c cVar = new c(runnable, Looper.myLooper());
        if (this.e.sendMessage(this.e.obtainMessage(0, cVar)) && cVar.b == null) {
            try {
                CountDownLatch countDownLatch = cVar.c;
                if (countDownLatch != null) {
                    countDownLatch.await();
                }
                runnable.run();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final <V> void a(com.twca.android.task.b<V> bVar, E e, V v) {
        if (this.c > 0) {
            if (!(bVar instanceof h)) {
                if (bVar != null) {
                    bVar.onResult(e.a(), e.b(), v);
                    return;
                }
                return;
            }
            this.c = 0;
        }
        if (bVar != null) {
            Handler handler = this.d.b;
            if (handler == null) {
                bVar.onResult(e.a(), e.b(), v);
            } else {
                handler.post(new a(bVar, e, v));
            }
        }
    }
}
