package com.vidyo.lmi.camera;

import android.util.Log;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.LoggerKt;
import com.vidyo.lmi.camera.VideoRecorder;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;

/* compiled from: VideoRecorder.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.vidyo.lmi.camera.VideoRecorder$start$2$job$1", f = "VideoRecorder.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class VideoRecorder$start$2$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VideoRecorder.StartArgs $args;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoRecorder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VideoRecorder$start$2$job$1(VideoRecorder videoRecorder, VideoRecorder.StartArgs startArgs, Continuation<? super VideoRecorder$start$2$job$1> continuation) {
        super(2, continuation);
        this.this$0 = videoRecorder;
        this.$args = startArgs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoRecorder$start$2$job$1 videoRecorder$start$2$job$1 = new VideoRecorder$start$2$job$1(this.this$0, this.$args, continuation);
        videoRecorder$start$2$job$1.L$0 = obj;
        return videoRecorder$start$2$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoRecorder$start$2$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                LoggerKt.printLogMessage(LogLevel.Debug, VideoRecorder.INSTANCE.getLogTag() + ": worker started");
                this.label = 1;
                if (this.this$0.worker(coroutineScope, this.$args, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (CancellationException unused) {
            LoggerKt.printLogMessage(LogLevel.Debug, VideoRecorder.INSTANCE.getLogTag() + ": worker finished");
        } catch (Exception e) {
            VideoRecorder.Companion companion = VideoRecorder.INSTANCE;
            Exception exc = e;
            LoggerKt.printLogMessage(LogLevel.Error, companion.getLogTag() + ": worker crashed\n" + exc.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(exc));
            VideoRecorder videoRecorder = this.this$0;
            long j = videoRecorder.native;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            videoRecorder.nativeNotifyError(j, message);
        }
        return Unit.INSTANCE;
    }
}
