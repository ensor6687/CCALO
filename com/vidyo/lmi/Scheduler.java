package com.vidyo.lmi;

import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Scheduler.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0082 J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eJ\u001f\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0012¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/vidyo/lmi/Scheduler;", "", "()V", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "onThreadCallback", "", "function", "", "userData", "runOnMainThread", "runnable", "Ljava/lang/Runnable;", "runOnMainThreadBlocking", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runOnThreadBlockingNative", "threadType", "", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class Scheduler {
    public static final Scheduler INSTANCE = new Scheduler();
    private static final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    public final native void onThreadCallback(long function, long userData);

    private Scheduler() {
    }

    public final Handler getHandler() {
        return handler;
    }

    public final void runOnMainThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Handler handler2 = handler;
        if (handler2.getLooper().isCurrentThread()) {
            runnable.run();
        } else {
            handler2.post(runnable);
        }
    }

    public final <T> T runOnMainThreadBlocking(final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Handler handler2 = handler;
        if (handler2.getLooper().isCurrentThread()) {
            return block.invoke();
        }
        FutureTask futureTask = new FutureTask(new Callable() { // from class: com.vidyo.lmi.Scheduler$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Scheduler.runOnMainThreadBlocking$lambda$0(block);
            }
        });
        handler2.post(futureTask);
        return (T) futureTask.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object runOnMainThreadBlocking$lambda$0(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return tmp0.invoke();
    }

    private final void runOnThreadBlockingNative(int threadType, final long function, final long userData) throws InterruptedException {
        if (threadType == 0) {
            runOnMainThreadBlocking(new Function0<Unit>() { // from class: com.vidyo.lmi.Scheduler.runOnThreadBlockingNative.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Scheduler.INSTANCE.onThreadCallback(function, userData);
                }
            });
        } else {
            if (threadType != 1) {
                return;
            }
            ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>() { // from class: com.vidyo.lmi.Scheduler.runOnThreadBlockingNative.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Scheduler.INSTANCE.onThreadCallback(function, userData);
                }
            }, 31, null).join();
        }
    }
}
