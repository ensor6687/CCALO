package com.vidyo.lmi.camera;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Range;
import androidx.camera.camera2.interop.Camera2CameraInfo;
import androidx.camera.core.CameraInfo;
import androidx.exifinterface.media.ExifInterface;
import com.vidyo.lmi.utils.OrEmptyExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* compiled from: VideoCharacteristics.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+J\u001d\u0010-\u001a\u0002H.\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0/H\u0002¢\u0006\u0002\u00100J\u001f\u00101\u001a\u0004\u0018\u0001H.\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0/H\u0002¢\u0006\u0002\u00100R?\u0010\u0005\u001a.\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\u00070\u00070\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0010R\u0011\u0010(\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%¨\u00062"}, d2 = {"Lcom/vidyo/lmi/camera/VideoCharacteristics;", "", "info", "Landroidx/camera/core/CameraInfo;", "(Landroidx/camera/core/CameraInfo;)V", "autoExposureFpsRanges", "", "Landroid/util/Range;", "", "kotlin.jvm.PlatformType", "getAutoExposureFpsRanges", "()[Landroid/util/Range;", "[Landroid/util/Range;", "autoFocusModes", "", "getAutoFocusModes", "()[I", "configMap", "Landroid/hardware/camera2/params/StreamConfigurationMap;", "getConfigMap", "()Landroid/hardware/camera2/params/StreamConfigurationMap;", "digitalStabilization", "getDigitalStabilization", "flashAvailable", "", "getFlashAvailable", "()Z", "hasMonochromeCapability", "getHasMonochromeCapability", "getInfo", "()Landroidx/camera/core/CameraInfo;", "info2", "Landroidx/camera/camera2/interop/Camera2CameraInfo;", "getInfo2", "()Landroidx/camera/camera2/interop/Camera2CameraInfo;", "lensFacing", "getLensFacing", "()I", "opticalStabilization", "getOpticalStabilization", "sensorOrientation", "getSensorOrientation", "iterateVideoCapabilities", "Lkotlin/sequences/Sequence;", "Lcom/vidyo/lmi/camera/VideoCapability;", "get", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/hardware/camera2/CameraCharacteristics$Key;", "(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;", "getOrNull", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class VideoCharacteristics {
    private final Range<Integer>[] autoExposureFpsRanges;
    private final int[] autoFocusModes;
    private final StreamConfigurationMap configMap;
    private final int[] digitalStabilization;
    private final boolean flashAvailable;
    private final CameraInfo info;
    private final Camera2CameraInfo info2;
    private final int lensFacing;
    private final int[] opticalStabilization;
    private final int sensorOrientation;

    public VideoCharacteristics(CameraInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.info = info;
        Camera2CameraInfo camera2CameraInfoFrom = Camera2CameraInfo.from(info);
        Intrinsics.checkNotNullExpressionValue(camera2CameraInfoFrom, "from(info)");
        this.info2 = camera2CameraInfoFrom;
        CameraCharacteristics.Key SCALER_STREAM_CONFIGURATION_MAP = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
        Intrinsics.checkNotNullExpressionValue(SCALER_STREAM_CONFIGURATION_MAP, "SCALER_STREAM_CONFIGURATION_MAP");
        Object obj = get(SCALER_STREAM_CONFIGURATION_MAP);
        Intrinsics.checkNotNullExpressionValue(obj, "SCALER_STREAM_CONFIGURATION_MAP.get()");
        this.configMap = (StreamConfigurationMap) obj;
        CameraCharacteristics.Key LENS_FACING = CameraCharacteristics.LENS_FACING;
        Intrinsics.checkNotNullExpressionValue(LENS_FACING, "LENS_FACING");
        Integer num = (Integer) getOrNull(LENS_FACING);
        this.lensFacing = num != null ? num.intValue() : 0;
        CameraCharacteristics.Key FLASH_INFO_AVAILABLE = CameraCharacteristics.FLASH_INFO_AVAILABLE;
        Intrinsics.checkNotNullExpressionValue(FLASH_INFO_AVAILABLE, "FLASH_INFO_AVAILABLE");
        Boolean bool = (Boolean) getOrNull(FLASH_INFO_AVAILABLE);
        this.flashAvailable = bool != null ? bool.booleanValue() : false;
        CameraCharacteristics.Key SENSOR_ORIENTATION = CameraCharacteristics.SENSOR_ORIENTATION;
        Intrinsics.checkNotNullExpressionValue(SENSOR_ORIENTATION, "SENSOR_ORIENTATION");
        Integer num2 = (Integer) getOrNull(SENSOR_ORIENTATION);
        this.sensorOrientation = num2 != null ? num2.intValue() : 0;
        CameraCharacteristics.Key CONTROL_AF_AVAILABLE_MODES = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AF_AVAILABLE_MODES, "CONTROL_AF_AVAILABLE_MODES");
        this.autoFocusModes = OrEmptyExtKt.orEmpty((int[]) getOrNull(CONTROL_AF_AVAILABLE_MODES));
        CameraCharacteristics.Key CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES = CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES, "CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES");
        Object obj2 = (Object[]) getOrNull(CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        this.autoExposureFpsRanges = (Range[]) (obj2 == null ? new Range[0] : obj2);
        CameraCharacteristics.Key LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION = CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION;
        Intrinsics.checkNotNullExpressionValue(LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION, "LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION");
        this.opticalStabilization = OrEmptyExtKt.orEmpty((int[]) getOrNull(LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION));
        CameraCharacteristics.Key CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
        Intrinsics.checkNotNullExpressionValue(CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES, "CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES");
        this.digitalStabilization = OrEmptyExtKt.orEmpty((int[]) getOrNull(CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES));
    }

    public final CameraInfo getInfo() {
        return this.info;
    }

    public final Camera2CameraInfo getInfo2() {
        return this.info2;
    }

    public final StreamConfigurationMap getConfigMap() {
        return this.configMap;
    }

    public final int getLensFacing() {
        return this.lensFacing;
    }

    public final boolean getFlashAvailable() {
        return this.flashAvailable;
    }

    public final int getSensorOrientation() {
        return this.sensorOrientation;
    }

    public final int[] getAutoFocusModes() {
        return this.autoFocusModes;
    }

    public final Range<Integer>[] getAutoExposureFpsRanges() {
        return this.autoExposureFpsRanges;
    }

    public final int[] getOpticalStabilization() {
        return this.opticalStabilization;
    }

    public final int[] getDigitalStabilization() {
        return this.digitalStabilization;
    }

    public final boolean getHasMonochromeCapability() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
        return ArraysKt.contains(OrEmptyExtKt.orEmpty((int[]) get(REQUEST_AVAILABLE_CAPABILITIES)), 12);
    }

    /* compiled from: VideoCharacteristics.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lcom/vidyo/lmi/camera/VideoCapability;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.vidyo.lmi.camera.VideoCharacteristics$iterateVideoCapabilities$1", f = "VideoCharacteristics.kt", i = {0, 0, 0, 0, 0}, l = {88}, m = "invokeSuspend", n = {"$this$sequence", "formatString", "size", "format", "minDuration"}, s = {"L$0", "L$2", "L$4", "I$2", "J$0"})
    /* renamed from: com.vidyo.lmi.camera.VideoCharacteristics$iterateVideoCapabilities$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super VideoCapability>, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = VideoCharacteristics.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super VideoCapability> sequenceScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x011a, code lost:
        
            r14 = r6.length;
         */
        /* JADX WARN: Path cross not found for [B:16:0x008f, B:11:0x0085], limit reached: 44 */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00d2 -> B:6:0x003d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00d7 -> B:6:0x003d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00fe -> B:28:0x0100). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0107 -> B:28:0x0100). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x012e -> B:40:0x012f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0132 -> B:7:0x003f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 339
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.vidyo.lmi.camera.VideoCharacteristics.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Sequence<VideoCapability> iterateVideoCapabilities() {
        return SequencesKt.sequence(new AnonymousClass1(null));
    }

    private final <T> T get(CameraCharacteristics.Key<T> key) {
        T t = (T) this.info2.getCameraCharacteristic(key);
        if (t != null) {
            return t;
        }
        throw new IllegalStateException((key.getName() + " missing").toString());
    }

    private final <T> T getOrNull(CameraCharacteristics.Key<T> key) {
        return (T) this.info2.getCameraCharacteristic(key);
    }
}
