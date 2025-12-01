package com.vidyo.lmi.camera;

import androidx.camera.core.Camera;
import androidx.camera.core.ImageAnalysis;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VideoRecorder.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/camera/core/Camera;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.vidyo.lmi.camera.VideoRecorder$worker$camera$1", f = "VideoRecorder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class VideoRecorder$worker$camera$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Camera>, Object> {
    final /* synthetic */ ImageAnalysis $imageAnalysis;
    int label;
    final /* synthetic */ VideoRecorder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VideoRecorder$worker$camera$1(VideoRecorder videoRecorder, ImageAnalysis imageAnalysis, Continuation<? super VideoRecorder$worker$camera$1> continuation) {
        super(2, continuation);
        this.this$0 = videoRecorder;
        this.$imageAnalysis = imageAnalysis;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoRecorder$worker$camera$1(this.this$0, this.$imageAnalysis, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Camera> continuation) {
        return ((VideoRecorder$worker$camera$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.provider.bindToLifecycle(this.this$0.lifecycle, this.this$0.characteristics.getInfo().getCameraSelector(), this.$imageAnalysis);
    }
}
