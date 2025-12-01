package com.vidyo.lmi.camera;

import android.content.Context;
import android.util.Log;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.core.CameraXConfig;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.concurrent.futures.ListenableFutureKt;
import com.google.common.util.concurrent.ListenableFuture;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.Loggable;
import com.vidyo.lmi.LoggerKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.apache.commons.io.IOUtils;

/* compiled from: VideoManager.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0014\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J!\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0082 J\u0011\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001aR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/vidyo/lmi/camera/VideoManager;", "", "context", "Landroid/content/Context;", "native", "", "(Landroid/content/Context;J)V", "detectDevicesJob", "Lkotlinx/coroutines/Job;", "<set-?>", "", "", "devices", "getDevices", "()[Ljava/lang/String;", "[Ljava/lang/String;", "provider", "Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "kotlin.jvm.PlatformType", "enumerateDevices", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nativeProcessAvailable", "cameraId", "inUse", "", "nativeProcessDeviceChange", "startDeviceDetector", "stopDeviceDetector", "Companion", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class VideoManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private Job detectDevicesJob;
    private String[] devices;
    private final long native;
    private final ListenableFuture<ProcessCameraProvider> provider;

    /* compiled from: VideoManager.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.vidyo.lmi.camera.VideoManager", f = "VideoManager.kt", i = {0}, l = {71}, m = "enumerateDevices", n = {"this"}, s = {"L$0"})
    /* renamed from: com.vidyo.lmi.camera.VideoManager$enumerateDevices$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00981(Continuation<? super C00981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoManager.this.enumerateDevices(this);
        }
    }

    private final native void nativeProcessAvailable(long j, String cameraId, boolean inUse);

    private final native void nativeProcessDeviceChange(long j);

    public VideoManager(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.native = j;
        ListenableFuture<ProcessCameraProvider> processCameraProvider = ProcessCameraProvider.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(processCameraProvider, "getInstance(context)");
        this.provider = processCameraProvider;
        this.devices = new String[0];
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* compiled from: VideoManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/vidyo/lmi/camera/VideoManager$Companion;", "Lcom/vidyo/lmi/Loggable$Tag;", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion extends Loggable.Tag {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super("VideoManager");
        }

        public final CoroutineScope getScope() {
            return VideoManager.scope;
        }
    }

    static {
        CameraXConfig cameraXConfigBuild = CameraXConfig.Builder.fromConfig(Camera2Config.defaultConfig()).setMinimumLoggingLevel(5).build();
        Intrinsics.checkNotNullExpressionValue(cameraXConfigBuild, "fromConfig(Camera2Config…\n                .build()");
        ProcessCameraProvider.configureInstance(cameraXConfigBuild);
    }

    public final String[] getDevices() {
        return this.devices;
    }

    /* compiled from: VideoManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.vidyo.lmi.camera.VideoManager$1", f = "VideoManager.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.vidyo.lmi.camera.VideoManager$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = ListenableFutureKt.await(VideoManager.this.provider, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Intrinsics.checkNotNullExpressionValue(obj, "provider.await()");
                VideoManagerKt.setGlobalProvider((ProcessCameraProvider) obj);
            } catch (Exception e) {
                Companion companion = VideoManager.INSTANCE;
                Exception exc = e;
                LoggerKt.printLogMessage(LogLevel.Error, companion.getLogTag() + ": ProcessCameraProvider.getInstance() failed\n" + exc.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(exc));
            }
            return Unit.INSTANCE;
        }
    }

    public final boolean startDeviceDetector() {
        synchronized (this) {
            if (this.detectDevicesJob == null) {
                this.detectDevicesJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new VideoManager$startDeviceDetector$1$1(this, null), 3, null);
            }
            Unit unit = Unit.INSTANCE;
        }
        return true;
    }

    public final boolean stopDeviceDetector() {
        Job job = this.detectDevicesJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object enumerateDevices(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.vidyo.lmi.camera.VideoManager.C00981
            if (r0 == 0) goto L29
            r5 = r7
            com.vidyo.lmi.camera.VideoManager$enumerateDevices$1 r5 = (com.vidyo.lmi.camera.VideoManager.C00981) r5
            int r0 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L29
            int r0 = r5.label
            int r0 = r0 - r1
            r5.label = r0
        L13:
            java.lang.Object r4 = r5.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 != r1) goto L2f
            java.lang.Object r3 = r5.L$1
            com.vidyo.lmi.camera.VideoManager r3 = (com.vidyo.lmi.camera.VideoManager) r3
            java.lang.Object r2 = r5.L$0
            com.vidyo.lmi.camera.VideoManager r2 = (com.vidyo.lmi.camera.VideoManager) r2
            goto L4c
        L29:
            com.vidyo.lmi.camera.VideoManager$enumerateDevices$1 r5 = new com.vidyo.lmi.camera.VideoManager$enumerateDevices$1
            r5.<init>(r7)
            goto L13
        L2f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L37:
            kotlin.ResultKt.throwOnFailure(r4)
            com.google.common.util.concurrent.ListenableFuture<androidx.camera.lifecycle.ProcessCameraProvider> r0 = r6.provider     // Catch: java.lang.Exception -> La1
            r5.L$0 = r6     // Catch: java.lang.Exception -> La1
            r5.L$1 = r6     // Catch: java.lang.Exception -> La1
            r5.label = r1     // Catch: java.lang.Exception -> La1
            java.lang.Object r4 = androidx.concurrent.futures.ListenableFutureKt.await(r0, r5)     // Catch: java.lang.Exception -> La1
            if (r4 != r2) goto L49
            return r2
        L49:
            r2 = r6
            r3 = r2
            goto L4f
        L4c:
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> La1
        L4f:
            androidx.camera.lifecycle.ProcessCameraProvider r4 = (androidx.camera.lifecycle.ProcessCameraProvider) r4     // Catch: java.lang.Exception -> La1
            java.util.List r1 = r4.getAvailableCameraInfos()     // Catch: java.lang.Exception -> La1
            java.lang.String r0 = "provider.await().availableCameraInfos"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> La1
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> La1
            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r1)     // Catch: java.lang.Exception -> La1
            com.vidyo.lmi.camera.VideoManager$enumerateDevices$2 r0 = new kotlin.jvm.functions.Function1<androidx.camera.core.CameraInfo, com.vidyo.lmi.camera.VideoCharacteristics>() { // from class: com.vidyo.lmi.camera.VideoManager.enumerateDevices.2
                static {
                    /*
                        com.vidyo.lmi.camera.VideoManager$enumerateDevices$2 r0 = new com.vidyo.lmi.camera.VideoManager$enumerateDevices$2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.vidyo.lmi.camera.VideoManager$enumerateDevices$2) com.vidyo.lmi.camera.VideoManager.enumerateDevices.2.INSTANCE com.vidyo.lmi.camera.VideoManager$enumerateDevices$2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass2.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass2.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                public final com.vidyo.lmi.camera.VideoCharacteristics invoke(androidx.camera.core.CameraInfo r3) {
                    /*
                        r2 = this;
                        com.vidyo.lmi.camera.VideoCharacteristics r1 = new com.vidyo.lmi.camera.VideoCharacteristics
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                        r1.<init>(r3)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass2.invoke(androidx.camera.core.CameraInfo):com.vidyo.lmi.camera.VideoCharacteristics");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ com.vidyo.lmi.camera.VideoCharacteristics invoke(androidx.camera.core.CameraInfo r2) {
                    /*
                        r1 = this;
                        androidx.camera.core.CameraInfo r2 = (androidx.camera.core.CameraInfo) r2
                        com.vidyo.lmi.camera.VideoCharacteristics r0 = r1.invoke(r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            }     // Catch: java.lang.Exception -> La1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0     // Catch: java.lang.Exception -> La1
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.map(r1, r0)     // Catch: java.lang.Exception -> La1
            com.vidyo.lmi.camera.VideoManager$enumerateDevices$3 r0 = new kotlin.jvm.functions.Function1<com.vidyo.lmi.camera.VideoCharacteristics, java.lang.Object>() { // from class: com.vidyo.lmi.camera.VideoManager.enumerateDevices.3
                static {
                    /*
                        com.vidyo.lmi.camera.VideoManager$enumerateDevices$3 r0 = new com.vidyo.lmi.camera.VideoManager$enumerateDevices$3
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.vidyo.lmi.camera.VideoManager$enumerateDevices$3) com.vidyo.lmi.camera.VideoManager.enumerateDevices.3.INSTANCE com.vidyo.lmi.camera.VideoManager$enumerateDevices$3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass3.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass3.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                public final java.lang.Object invoke(com.vidyo.lmi.camera.VideoCharacteristics r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        boolean r0 = com.vidyo.lmi.camera.VideoManagerKt.getShowAllSupportedCameras()
                        if (r0 == 0) goto Lc
                    Lb:
                        return r2
                    Lc:
                        int r0 = r2.getLensFacing()
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        goto Lb
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass3.invoke(com.vidyo.lmi.camera.VideoCharacteristics):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.Object invoke(com.vidyo.lmi.camera.VideoCharacteristics r2) {
                    /*
                        r1 = this;
                        com.vidyo.lmi.camera.VideoCharacteristics r2 = (com.vidyo.lmi.camera.VideoCharacteristics) r2
                        java.lang.Object r0 = r1.invoke(r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            }     // Catch: java.lang.Exception -> La1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0     // Catch: java.lang.Exception -> La1
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.distinctBy(r1, r0)     // Catch: java.lang.Exception -> La1
            com.vidyo.lmi.camera.VideoManager$enumerateDevices$4 r0 = new kotlin.jvm.functions.Function1<com.vidyo.lmi.camera.VideoCharacteristics, java.lang.Boolean>() { // from class: com.vidyo.lmi.camera.VideoManager.enumerateDevices.4
                static {
                    /*
                        com.vidyo.lmi.camera.VideoManager$enumerateDevices$4 r0 = new com.vidyo.lmi.camera.VideoManager$enumerateDevices$4
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.vidyo.lmi.camera.VideoManager$enumerateDevices$4) com.vidyo.lmi.camera.VideoManager.enumerateDevices.4.INSTANCE com.vidyo.lmi.camera.VideoManager$enumerateDevices$4
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass4.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass4.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                public final java.lang.Boolean invoke(com.vidyo.lmi.camera.VideoCharacteristics r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        boolean r0 = r2.getHasMonochromeCapability()
                        r0 = r0 ^ 1
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass4.invoke(com.vidyo.lmi.camera.VideoCharacteristics):java.lang.Boolean");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(com.vidyo.lmi.camera.VideoCharacteristics r2) {
                    /*
                        r1 = this;
                        com.vidyo.lmi.camera.VideoCharacteristics r2 = (com.vidyo.lmi.camera.VideoCharacteristics) r2
                        java.lang.Boolean r0 = r1.invoke(r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            }     // Catch: java.lang.Exception -> La1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0     // Catch: java.lang.Exception -> La1
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.filter(r1, r0)     // Catch: java.lang.Exception -> La1
            com.vidyo.lmi.camera.VideoManager$enumerateDevices$5 r0 = new kotlin.jvm.functions.Function1<com.vidyo.lmi.camera.VideoCharacteristics, java.lang.Boolean>() { // from class: com.vidyo.lmi.camera.VideoManager.enumerateDevices.5
                static {
                    /*
                        com.vidyo.lmi.camera.VideoManager$enumerateDevices$5 r0 = new com.vidyo.lmi.camera.VideoManager$enumerateDevices$5
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.vidyo.lmi.camera.VideoManager$enumerateDevices$5) com.vidyo.lmi.camera.VideoManager.enumerateDevices.5.INSTANCE com.vidyo.lmi.camera.VideoManager$enumerateDevices$5
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass5.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass5.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                public final java.lang.Boolean invoke(com.vidyo.lmi.camera.VideoCharacteristics r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        kotlin.sequences.Sequence r0 = r2.iterateVideoCapabilities()
                        boolean r0 = kotlin.sequences.SequencesKt.any(r0)
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass5.invoke(com.vidyo.lmi.camera.VideoCharacteristics):java.lang.Boolean");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(com.vidyo.lmi.camera.VideoCharacteristics r2) {
                    /*
                        r1 = this;
                        com.vidyo.lmi.camera.VideoCharacteristics r2 = (com.vidyo.lmi.camera.VideoCharacteristics) r2
                        java.lang.Boolean r0 = r1.invoke(r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            }     // Catch: java.lang.Exception -> La1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0     // Catch: java.lang.Exception -> La1
            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.filter(r1, r0)     // Catch: java.lang.Exception -> La1
            com.vidyo.lmi.camera.VideoManager$enumerateDevices$6 r0 = new kotlin.jvm.functions.Function1<com.vidyo.lmi.camera.VideoCharacteristics, java.lang.String>() { // from class: com.vidyo.lmi.camera.VideoManager.enumerateDevices.6
                static {
                    /*
                        com.vidyo.lmi.camera.VideoManager$enumerateDevices$6 r0 = new com.vidyo.lmi.camera.VideoManager$enumerateDevices$6
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.vidyo.lmi.camera.VideoManager$enumerateDevices$6) com.vidyo.lmi.camera.VideoManager.enumerateDevices.6.INSTANCE com.vidyo.lmi.camera.VideoManager$enumerateDevices$6
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass6.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass6.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.String invoke(com.vidyo.lmi.camera.VideoCharacteristics r2) {
                    /*
                        r1 = this;
                        com.vidyo.lmi.camera.VideoCharacteristics r2 = (com.vidyo.lmi.camera.VideoCharacteristics) r2
                        java.lang.String r0 = r1.invoke(r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass6.invoke(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function1
                public final java.lang.String invoke(com.vidyo.lmi.camera.VideoCharacteristics r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        androidx.camera.camera2.interop.Camera2CameraInfo r0 = r2.getInfo2()
                        java.lang.String r0 = r0.getCameraId()
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.AnonymousClass6.invoke(com.vidyo.lmi.camera.VideoCharacteristics):java.lang.String");
                }
            }     // Catch: java.lang.Exception -> La1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0     // Catch: java.lang.Exception -> La1
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r1, r0)     // Catch: java.lang.Exception -> La1
            java.util.List r1 = kotlin.sequences.SequencesKt.toList(r0)     // Catch: java.lang.Exception -> La1
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Exception -> La1
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]     // Catch: java.lang.Exception -> La1
            java.lang.Object[] r0 = r1.toArray(r0)     // Catch: java.lang.Exception -> La1
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.lang.Exception -> La1
            r3.devices = r0     // Catch: java.lang.Exception -> La1
            long r0 = r2.native     // Catch: java.lang.Exception -> La1
            r2.nativeProcessDeviceChange(r0)     // Catch: java.lang.Exception -> La1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La1:
            r2 = move-exception
            com.vidyo.lmi.camera.VideoManager$Companion r0 = com.vidyo.lmi.camera.VideoManager.INSTANCE
            com.vidyo.lmi.Loggable r0 = (com.vidyo.lmi.Loggable) r0
            com.vidyo.lmi.LogLevel r4 = com.vidyo.lmi.LogLevel.Error
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.String r1 = r0.getLogTag()
            java.lang.String r3 = r2.getMessage()
            java.lang.String r2 = android.util.Log.getStackTraceString(r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r0 = ": enumerateDevices failed\n"
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r1 = r0.append(r3)
            java.lang.String r0 = "\n"
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.vidyo.lmi.LoggerKt.printLogMessage(r4, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoManager.enumerateDevices(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
