package com.vidyo.lmi.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: DisplayRotationTracker.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.vidyo.lmi.utils.DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1$onDisplayChanged$1", f = "DisplayRotationTracker.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1$onDisplayChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1$onDisplayChanged$1(DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1 displayRotationTrackerKt$trackDisplayRotation$1$listener$1, Continuation<? super DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1$onDisplayChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = displayRotationTrackerKt$trackDisplayRotation$1$listener$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1$onDisplayChanged$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DisplayRotationTrackerKt$trackDisplayRotation$1$listener$1$onDisplayChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.trigger();
        return Unit.INSTANCE;
    }
}
