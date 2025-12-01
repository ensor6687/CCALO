package com.vidyo.lmi.camera;

import android.content.Context;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.interop.Camera2Interop;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.motion.widget.Key;
import com.adobe.phonegap.push.PushConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.Loggable;
import com.vidyo.lmi.LoggerKt;
import com.vidyo.lmi.utils.CustomLifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;

/* compiled from: VideoRecorder.kt */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 J2\u00020\u0001:\u0003JKLB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0002J\u0018\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0011H\u0002J\u0019\u00107\u001a\u0002032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00108\u001a\u000209H\u0082 J\u0011\u0010:\u001a\u0002032\u0006\u0010\u0006\u001a\u00020\u0007H\u0082 J\u0019\u0010;\u001a\u0002032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u0005H\u0082 J\u0016\u0010=\u001a\u0002032\f\u0010>\u001a\b\u0012\u0004\u0012\u0002050?H\u0002J&\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u0007J\u0006\u0010E\u001a\u000203J!\u0010F\u001a\u0002032\u0006\u0010G\u001a\u00020H2\u0006\u00100\u001a\u000201H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R$\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010)R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8F¢\u0006\u0006\u001a\u0004\b+\u0010\u001dR\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006M"}, d2 = {"Lcom/vidyo/lmi/camera/VideoRecorder;", "", "context", "Landroid/content/Context;", "deviceId", "", "native", "", "(Landroid/content/Context;Ljava/lang/String;J)V", "cameraPosition", "Lcom/vidyo/lmi/camera/CameraPosition;", "cameraTorchMode", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/vidyo/lmi/camera/CameraTorchMode;", "characteristics", "Lcom/vidyo/lmi/camera/VideoCharacteristics;", "facing", "", "getFacing", "()I", "lifecycle", "Lcom/vidyo/lmi/utils/CustomLifecycleOwner;", AppMeasurementSdk.ConditionalUserProperty.NAME, "getName", "()Ljava/lang/String;", "pictureCapabilities", "", "Lcom/vidyo/lmi/camera/VideoCapability;", "getPictureCapabilities", "()[Lcom/vidyo/lmi/camera/VideoCapability;", "[Lcom/vidyo/lmi/camera/VideoCapability;", "provider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "torchAvailable", "", "getTorchAvailable", "()Z", "value", "torchMode", "getTorchMode", "setTorchMode", "(I)V", "videoCapabilities", "getVideoCapabilities", "videoState", "Lcom/vidyo/lmi/camera/VideoRecorder$VideoState;", "createImageAnalysis", "Landroidx/camera/core/ImageAnalysis;", "args", "Lcom/vidyo/lmi/camera/VideoRecorder$StartArgs;", "handleImageReceived", "", PushConstants.IMAGE, "Landroidx/camera/core/ImageProxy;", "displayRotation", "nativeFrameReceived", TypedValues.Attributes.S_FRAME, "Lcom/vidyo/lmi/camera/VideoFrame;", "nativeNotifyDisconnected", "nativeNotifyError", "desc", "releasePendingImages", "imageChannel", "Lkotlinx/coroutines/channels/Channel;", "start", "format", "width", "height", "frameInterval", "stop", "worker", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/vidyo/lmi/camera/VideoRecorder$StartArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "StartArgs", "VideoState", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class VideoRecorder {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CameraPosition cameraPosition;
    private final MutableStateFlow<CameraTorchMode> cameraTorchMode;
    private final VideoCharacteristics characteristics;
    private final Context context;
    private final String deviceId;
    private final int facing;
    private final CustomLifecycleOwner lifecycle;
    private final String name;
    private final long native;
    private final VideoCapability[] pictureCapabilities;
    private final ProcessCameraProvider provider;
    private final boolean torchAvailable;
    private VideoState videoState;

    /* compiled from: VideoRecorder.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.vidyo.lmi.camera.VideoRecorder", f = "VideoRecorder.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {148, 149, 157}, m = "worker", n = {"this", "scope", "imageAnalysis", "imageChannel", "this", "scope", "imageAnalysis", "imageChannel", Key.ROTATION, "this", "imageAnalysis", "imageChannel", Key.ROTATION}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    /* renamed from: com.vidyo.lmi.camera.VideoRecorder$worker$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoRecorder.this.worker(null, null, this);
        }
    }

    private final native void nativeFrameReceived(long j, VideoFrame frame);

    private final native void nativeNotifyDisconnected(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeNotifyError(long j, String desc);

    public VideoRecorder(Context context, String deviceId, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.context = context;
        this.deviceId = deviceId;
        this.native = j;
        ProcessCameraProvider globalProvider = VideoManagerKt.getGlobalProvider();
        this.provider = globalProvider;
        this.lifecycle = new CustomLifecycleOwner();
        this.cameraTorchMode = StateFlowKt.MutableStateFlow(CameraTorchMode.Off);
        int i = 0;
        this.pictureCapabilities = new VideoCapability[0];
        LoggerKt.printLogMessage(LogLevel.Info, INSTANCE.getLogTag() + ": " + ("init: deviceId = " + deviceId));
        List<CameraInfo> availableCameraInfos = globalProvider.getAvailableCameraInfos();
        Intrinsics.checkNotNullExpressionValue(availableCameraInfos, "provider.availableCameraInfos");
        List<CameraInfo> list = availableCameraInfos;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CameraInfo it2 : list) {
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            arrayList.add(new VideoCharacteristics(it2));
        }
        ArrayList arrayList2 = arrayList;
        Iterator it3 = arrayList2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(((VideoCharacteristics) it3.next()).getInfo2().getCameraId(), this.deviceId)) {
                break;
            } else {
                i++;
            }
        }
        Object orNull = CollectionsKt.getOrNull(arrayList2, i);
        if (orNull == null) {
            throw new IllegalArgumentException(("init: camera not found, deviceId = " + this.deviceId).toString());
        }
        VideoCharacteristics videoCharacteristics = (VideoCharacteristics) orNull;
        this.characteristics = videoCharacteristics;
        List list2 = SequencesKt.toList(SequencesKt.distinctBy(SequencesKt.filter(CollectionsKt.asSequence(arrayList2), new Function1<VideoCharacteristics, Boolean>() { // from class: com.vidyo.lmi.camera.VideoRecorder$lensFacingCameras$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(VideoCharacteristics it4) {
                Intrinsics.checkNotNullParameter(it4, "it");
                return Boolean.valueOf(it4.getLensFacing() == this.this$0.characteristics.getLensFacing());
            }
        }), new Function1<VideoCharacteristics, Object>() { // from class: com.vidyo.lmi.camera.VideoRecorder$lensFacingCameras$2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(VideoCharacteristics it4) {
                Intrinsics.checkNotNullParameter(it4, "it");
                return VideoManagerKt.getShowAllSupportedCameras() ? it4 : Integer.valueOf(it4.getLensFacing());
            }
        }));
        int iCount = SequencesKt.count(SequencesKt.takeWhile(CollectionsKt.asSequence(list2), new Function1<VideoCharacteristics, Boolean>() { // from class: com.vidyo.lmi.camera.VideoRecorder$lensFacingIndex$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(VideoCharacteristics it4) {
                Intrinsics.checkNotNullParameter(it4, "it");
                return Boolean.valueOf(!Intrinsics.areEqual(it4.getInfo2().getCameraId(), this.this$0.deviceId));
            }
        }));
        CameraPosition cameraPositionFromAndroid = CameraPosition.INSTANCE.fromAndroid(Integer.valueOf(videoCharacteristics.getLensFacing()));
        this.cameraPosition = cameraPositionFromAndroid;
        this.facing = cameraPositionFromAndroid.getJniValue();
        this.torchAvailable = videoCharacteristics.getInfo().hasFlashUnit();
        this.name = list2.size() <= 1 ? String.valueOf(cameraPositionFromAndroid) : cameraPositionFromAndroid + " " + (iCount + 1);
    }

    /* compiled from: VideoRecorder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/vidyo/lmi/camera/VideoRecorder$Companion;", "Lcom/vidyo/lmi/Loggable$Tag;", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion extends Loggable.Tag {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super("VideoRecorder");
        }
    }

    /* compiled from: VideoRecorder.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/vidyo/lmi/camera/VideoRecorder$StartArgs;", "", "format", "", "width", "", "height", "frameInterval", "", "(Ljava/lang/String;IIJ)V", "getFormat", "()Ljava/lang/String;", "getFrameInterval", "()J", "getHeight", "()I", "getWidth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class StartArgs {
        private final String format;
        private final long frameInterval;
        private final int height;
        private final int width;

        public static /* synthetic */ StartArgs copy$default(StartArgs startArgs, String str, int i, int i2, long j, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = startArgs.format;
            }
            if ((i3 & 2) != 0) {
                i = startArgs.width;
            }
            if ((i3 & 4) != 0) {
                i2 = startArgs.height;
            }
            if ((i3 & 8) != 0) {
                j = startArgs.frameInterval;
            }
            return startArgs.copy(str, i, i2, j);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        /* renamed from: component2, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* renamed from: component3, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* renamed from: component4, reason: from getter */
        public final long getFrameInterval() {
            return this.frameInterval;
        }

        public final StartArgs copy(String format, int width, int height, long frameInterval) {
            Intrinsics.checkNotNullParameter(format, "format");
            return new StartArgs(format, width, height, frameInterval);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartArgs)) {
                return false;
            }
            StartArgs startArgs = (StartArgs) other;
            return Intrinsics.areEqual(this.format, startArgs.format) && this.width == startArgs.width && this.height == startArgs.height && this.frameInterval == startArgs.frameInterval;
        }

        public int hashCode() {
            return (((((this.format.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Long.hashCode(this.frameInterval);
        }

        public String toString() {
            return "StartArgs(format=" + this.format + ", width=" + this.width + ", height=" + this.height + ", frameInterval=" + this.frameInterval + ")";
        }

        public StartArgs(String format, int i, int i2, long j) {
            Intrinsics.checkNotNullParameter(format, "format");
            this.format = format;
            this.width = i;
            this.height = i2;
            this.frameInterval = j;
        }

        public final String getFormat() {
            return this.format;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final long getFrameInterval() {
            return this.frameInterval;
        }
    }

    /* compiled from: VideoRecorder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/vidyo/lmi/camera/VideoRecorder$VideoState;", "", "job", "Lkotlinx/coroutines/Job;", "args", "Lcom/vidyo/lmi/camera/VideoRecorder$StartArgs;", "(Lkotlinx/coroutines/Job;Lcom/vidyo/lmi/camera/VideoRecorder$StartArgs;)V", "getArgs", "()Lcom/vidyo/lmi/camera/VideoRecorder$StartArgs;", "getJob", "()Lkotlinx/coroutines/Job;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class VideoState {
        private final StartArgs args;
        private final Job job;

        public VideoState(Job job, StartArgs args) {
            Intrinsics.checkNotNullParameter(job, "job");
            Intrinsics.checkNotNullParameter(args, "args");
            this.job = job;
            this.args = args;
        }

        public final Job getJob() {
            return this.job;
        }

        public final StartArgs getArgs() {
            return this.args;
        }
    }

    public final String getName() {
        return this.name;
    }

    public final int getFacing() {
        return this.facing;
    }

    public final boolean getTorchAvailable() {
        return this.torchAvailable;
    }

    public final VideoCapability[] getPictureCapabilities() {
        return this.pictureCapabilities;
    }

    public final VideoCapability[] getVideoCapabilities() {
        return (VideoCapability[]) SequencesKt.toList(this.characteristics.iterateVideoCapabilities()).toArray(new VideoCapability[0]);
    }

    public final int getTorchMode() {
        return CameraTorchMode.INSTANCE.fromAndroidValue(this.characteristics.getInfo().getTorchState().getValue()).getJniValue();
    }

    public final void setTorchMode(int i) {
        this.cameraTorchMode.setValue(CameraTorchMode.INSTANCE.fromJniValue(Integer.valueOf(i)));
    }

    public final boolean start(String format, int width, int height, long frameInterval) {
        Job job;
        Intrinsics.checkNotNullParameter(format, "format");
        LoggerKt.printLogMessage(LogLevel.Info, INSTANCE.getLogTag() + ": " + ("start: format = " + format + ", width = " + width + ", height = " + height + ", frameInterval = " + frameInterval));
        StartArgs startArgs = new StartArgs(format, width, height, frameInterval);
        synchronized (this) {
            VideoState videoState = this.videoState;
            if (videoState != null) {
                if (Intrinsics.areEqual(videoState.getArgs(), startArgs)) {
                    return true;
                }
                VideoState videoState2 = this.videoState;
                if (videoState2 != null && (job = videoState2.getJob()) != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
            this.videoState = new VideoState(BuildersKt__Builders_commonKt.launch$default(VideoManager.INSTANCE.getScope(), null, null, new VideoRecorder$start$2$job$1(this, startArgs, null), 3, null), startArgs);
            Unit unit = Unit.INSTANCE;
            return true;
        }
    }

    public final void stop() {
        Job job;
        LoggerKt.printLogMessage(LogLevel.Info, INSTANCE.getLogTag() + ": stop");
        synchronized (this) {
            VideoState videoState = this.videoState;
            if (videoState != null && (job = videoState.getJob()) != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.videoState = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb A[Catch: all -> 0x0136, TryCatch #3 {all -> 0x0136, blocks: (B:32:0x00f0, B:33:0x00f3, B:35:0x00fb, B:36:0x010e, B:30:0x00d3, B:31:0x00d6), top: B:54:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0121  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.vidyo.lmi.camera.VideoRecorder] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x011e -> B:33:0x00f3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object worker(kotlinx.coroutines.CoroutineScope r12, com.vidyo.lmi.camera.VideoRecorder.StartArgs r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoRecorder.worker(kotlinx.coroutines.CoroutineScope, com.vidyo.lmi.camera.VideoRecorder$StartArgs, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void worker$lambda$10(Channel imageChannel, VideoRecorder this$0, ImageProxy it2) {
        Intrinsics.checkNotNullParameter(imageChannel, "$imageChannel");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it2, "it");
        if (ChannelResult.m2003isSuccessimpl(imageChannel.mo1988trySendJP2dKIU(it2))) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            it2.close();
            Result.m483constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m483constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void worker$lambda$12(VideoRecorder this$0, ImageAnalysis imageAnalysis) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(imageAnalysis, "$imageAnalysis");
        try {
            this$0.provider.unbind(imageAnalysis);
        } catch (Exception e) {
            Companion companion = INSTANCE;
            Exception exc = e;
            LoggerKt.printLogMessage(LogLevel.Error, companion.getLogTag() + ": unbind failed\n" + exc.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(exc));
        }
    }

    private final ImageAnalysis createImageAnalysis(StartArgs args) {
        Object next;
        ImageAnalysis.Builder targetResolution = new ImageAnalysis.Builder().setImageQueueDepth(6).setBackpressureStrategy(1).setOutputImageFormat(1).setTargetResolution(this.characteristics.getInfo().getSensorRotationDegrees() % 180 == 0 ? new Size(args.getWidth(), args.getHeight()) : new Size(args.getHeight(), args.getWidth()));
        Intrinsics.checkNotNullExpressionValue(targetResolution, "Builder()\n            .s…getResolution(outputSize)");
        Camera2Interop.Extender captureRequestOption = new Camera2Interop.Extender(targetResolution).setCaptureRequestOption(CaptureRequest.CONTROL_MODE, 1).setCaptureRequestOption(CaptureRequest.CONTROL_AE_MODE, 1).setCaptureRequestOption(CaptureRequest.CONTROL_AWB_MODE, 1);
        Intrinsics.checkNotNullExpressionValue(captureRequestOption, "Extender(builder)\n      …st.CONTROL_AWB_MODE_AUTO)");
        Size size = new Size(args.getWidth(), args.getHeight());
        int nanos = (int) (TimeUnit.SECONDS.toNanos(1L) / args.getFrameInterval());
        long outputMinFrameDuration = this.characteristics.getConfigMap().getOutputMinFrameDuration(PixelFormatKt.pixelFormatFromString(args.getFormat()), size);
        long jCoerceAtLeast = RangesKt.coerceAtLeast(args.getFrameInterval(), outputMinFrameDuration);
        Range<Integer>[] autoExposureFpsRanges = this.characteristics.getAutoExposureFpsRanges();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Range<Integer> range : autoExposureFpsRanges) {
            Integer numValueOf = Integer.valueOf(Math.abs(((Number) range.getUpper()).intValue() - nanos));
            Object obj = linkedHashMap.get(numValueOf);
            if (obj == null) {
                obj = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj);
            }
            ((List) obj).add(range);
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        Object next2 = null;
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) next).getKey()).intValue();
                do {
                    Object next3 = it2.next();
                    int iIntValue2 = ((Number) ((Map.Entry) next3).getKey()).intValue();
                    if (iIntValue > iIntValue2) {
                        next = next3;
                        iIntValue = iIntValue2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        List listEmptyList = entry != null ? (List) entry.getValue() : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator it3 = listEmptyList.iterator();
        if (it3.hasNext()) {
            next2 = it3.next();
            if (it3.hasNext()) {
                Integer num = (Integer) ((Range) next2).getLower();
                do {
                    Object next4 = it3.next();
                    Integer num2 = (Integer) ((Range) next4).getLower();
                    if (num.compareTo(num2) > 0) {
                        next2 = next4;
                        num = num2;
                    }
                } while (it3.hasNext());
            }
        }
        Range range2 = (Range) next2;
        if (range2 != null) {
            captureRequestOption.setCaptureRequestOption(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
        } else if (outputMinFrameDuration != 0) {
            captureRequestOption.setCaptureRequestOption(CaptureRequest.SENSOR_FRAME_DURATION, Long.valueOf(jCoerceAtLeast));
        }
        if (ArraysKt.contains(this.characteristics.getAutoFocusModes(), 3)) {
            captureRequestOption.setCaptureRequestOption(CaptureRequest.CONTROL_AF_MODE, 3);
        } else if (ArraysKt.contains(this.characteristics.getAutoFocusModes(), 1)) {
            captureRequestOption.setCaptureRequestOption(CaptureRequest.CONTROL_AF_MODE, 1);
        }
        if (ArraysKt.contains(this.characteristics.getOpticalStabilization(), 1)) {
            captureRequestOption.setCaptureRequestOption(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
            captureRequestOption.setCaptureRequestOption(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (ArraysKt.contains(this.characteristics.getDigitalStabilization(), 1)) {
            captureRequestOption.setCaptureRequestOption(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
        ImageAnalysis imageAnalysisBuild = targetResolution.build();
        Intrinsics.checkNotNullExpressionValue(imageAnalysisBuild, "builder.build()");
        return imageAnalysisBuild;
    }

    private final void handleImageReceived(ImageProxy image, int displayRotation) {
        int i;
        int sensorRotationDegrees = this.characteristics.getInfo().getSensorRotationDegrees();
        if (this.cameraPosition == CameraPosition.Front) {
            i = ((720 - sensorRotationDegrees) - displayRotation) % 360;
        } else {
            i = ((displayRotation - sensorRotationDegrees) + 360) % 360;
        }
        nativeFrameReceived(this.native, new VideoFrame(image, i, i));
    }

    private final void releasePendingImages(Channel<ImageProxy> imageChannel) {
        SendChannel.DefaultImpls.close$default(imageChannel, null, 1, null);
        while (true) {
            ImageProxy imageProxy = (ImageProxy) ChannelResult.m1998getOrNullimpl(imageChannel.mo1987tryReceivePtdJZtk());
            if (imageProxy == null) {
                return;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                VideoRecorder videoRecorder = this;
                imageProxy.close();
                Result.m483constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m483constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
