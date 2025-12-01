package androidx.camera.extensions.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.impl.CameraEventCallback;
import androidx.camera.camera2.impl.CameraEventCallbacks;
import androidx.camera.camera2.interop.Camera2CameraInfo;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.Logger;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ConfigProvider;
import androidx.camera.core.impl.PreviewConfig;
import androidx.camera.extensions.impl.CaptureStageImpl;
import androidx.camera.extensions.impl.PreviewExtenderImpl;
import androidx.core.util.Preconditions;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class PreviewConfigProvider implements ConfigProvider<PreviewConfig> {
    static final Config.Option<Integer> OPTION_PREVIEW_CONFIG_PROVIDER_MODE = Config.Option.create("camerax.extensions.previewConfigProvider.mode", Integer.class);
    private static final String TAG = "PreviewConfigProvider";
    private final Context mContext;
    private final int mEffectMode;
    private final VendorExtender mVendorExtender;

    public PreviewConfigProvider(int i, VendorExtender vendorExtender, Context context) {
        this.mEffectMode = i;
        this.mVendorExtender = vendorExtender;
        this.mContext = context;
    }

    @Override // androidx.camera.core.impl.ConfigProvider
    public PreviewConfig getConfig() {
        Preview.Builder builder = new Preview.Builder();
        updateBuilderConfig(builder, this.mEffectMode, this.mVendorExtender, this.mContext);
        return builder.getUseCaseConfig();
    }

    void updateBuilderConfig(Preview.Builder builder, int i, VendorExtender vendorExtender, Context context) {
        UseCase.EventCallback previewEventAdapter;
        if (vendorExtender instanceof BasicVendorExtender) {
            PreviewExtenderImpl previewExtenderImpl = ((BasicVendorExtender) vendorExtender).getPreviewExtenderImpl();
            if (previewExtenderImpl != null) {
                int i2 = AnonymousClass1.$SwitchMap$androidx$camera$extensions$impl$PreviewExtenderImpl$ProcessorType[previewExtenderImpl.getProcessorType().ordinal()];
                if (i2 == 1) {
                    AdaptingRequestUpdateProcessor adaptingRequestUpdateProcessor = new AdaptingRequestUpdateProcessor(previewExtenderImpl);
                    builder.setImageInfoProcessor(adaptingRequestUpdateProcessor);
                    previewEventAdapter = new PreviewEventAdapter(previewExtenderImpl, context, adaptingRequestUpdateProcessor);
                } else if (i2 == 2) {
                    AdaptingPreviewProcessor adaptingPreviewProcessor = new AdaptingPreviewProcessor(previewExtenderImpl.getProcessor());
                    builder.setCaptureProcessor(adaptingPreviewProcessor);
                    builder.setIsRgba8888SurfaceRequired(true);
                    previewEventAdapter = new PreviewEventAdapter(previewExtenderImpl, context, adaptingPreviewProcessor);
                } else {
                    previewEventAdapter = new PreviewEventAdapter(previewExtenderImpl, context, null);
                }
                new Camera2ImplConfig.Extender(builder).setCameraEventCallback(new CameraEventCallbacks(previewEventAdapter));
                builder.setUseCaseEventCallback(previewEventAdapter);
            } else {
                Logger.e(TAG, "PreviewExtenderImpl is null!");
            }
        } else {
            builder.setIsRgba8888SurfaceRequired(true);
        }
        builder.getMutableConfig().insertOption(OPTION_PREVIEW_CONFIG_PROVIDER_MODE, Integer.valueOf(i));
        builder.setSupportedResolutions(vendorExtender.getSupportedPreviewOutputResolutions());
    }

    /* renamed from: androidx.camera.extensions.internal.PreviewConfigProvider$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$extensions$impl$PreviewExtenderImpl$ProcessorType;

        static {
            int[] iArr = new int[PreviewExtenderImpl.ProcessorType.values().length];
            $SwitchMap$androidx$camera$extensions$impl$PreviewExtenderImpl$ProcessorType = iArr;
            try {
                iArr[PreviewExtenderImpl.ProcessorType.PROCESSOR_TYPE_REQUEST_UPDATE_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$camera$extensions$impl$PreviewExtenderImpl$ProcessorType[PreviewExtenderImpl.ProcessorType.PROCESSOR_TYPE_IMAGE_PROCESSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class PreviewEventAdapter extends CameraEventCallback implements UseCase.EventCallback {
        CameraInfo mCameraInfo;
        private final Context mContext;
        final PreviewExtenderImpl mImpl;
        final Object mLock = new Object();
        private final VendorProcessor mPreviewProcessor;

        PreviewEventAdapter(PreviewExtenderImpl previewExtenderImpl, Context context, VendorProcessor vendorProcessor) {
            this.mImpl = previewExtenderImpl;
            this.mContext = context;
            this.mPreviewProcessor = vendorProcessor;
        }

        @Override // androidx.camera.core.UseCase.EventCallback
        public void onAttach(CameraInfo cameraInfo) {
            synchronized (this.mLock) {
                this.mCameraInfo = cameraInfo;
            }
        }

        @Override // androidx.camera.core.UseCase.EventCallback
        public void onDetach() {
            synchronized (this.mLock) {
                VendorProcessor vendorProcessor = this.mPreviewProcessor;
                if (vendorProcessor != null) {
                    vendorProcessor.close();
                }
            }
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public CaptureConfig onInitSession() {
            synchronized (this.mLock) {
                Preconditions.checkNotNull(this.mCameraInfo, "PreviewConfigProvider was not attached.");
                String cameraId = Camera2CameraInfo.from(this.mCameraInfo).getCameraId();
                CameraCharacteristics cameraCharacteristicsExtractCameraCharacteristics = Camera2CameraInfo.extractCameraCharacteristics(this.mCameraInfo);
                Logger.d(PreviewConfigProvider.TAG, "Preview onInit");
                this.mImpl.onInit(cameraId, cameraCharacteristicsExtractCameraCharacteristics, this.mContext);
                VendorProcessor vendorProcessor = this.mPreviewProcessor;
                if (vendorProcessor != null) {
                    vendorProcessor.onInit();
                }
                CaptureStageImpl captureStageImplOnPresetSession = this.mImpl.onPresetSession();
                if (captureStageImplOnPresetSession != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        return new AdaptingCaptureStage(captureStageImplOnPresetSession).getCaptureConfig();
                    }
                    Logger.w(PreviewConfigProvider.TAG, "The CaptureRequest parameters returned from onPresetSession() will be passed to the camera device as part of the capture session via SessionConfiguration#setSessionParameters(CaptureRequest) which only supported from API level 28!");
                }
                return null;
            }
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public CaptureConfig onEnableSession() {
            synchronized (this.mLock) {
                Logger.d(PreviewConfigProvider.TAG, "Preview onEnableSession");
                CaptureStageImpl captureStageImplOnEnableSession = this.mImpl.onEnableSession();
                if (captureStageImplOnEnableSession == null) {
                    return null;
                }
                return new AdaptingCaptureStage(captureStageImplOnEnableSession).getCaptureConfig();
            }
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public CaptureConfig onDisableSession() {
            synchronized (this.mLock) {
                Logger.d(PreviewConfigProvider.TAG, "Preview onDisableSession");
                CaptureStageImpl captureStageImplOnDisableSession = this.mImpl.onDisableSession();
                if (captureStageImplOnDisableSession == null) {
                    return null;
                }
                return new AdaptingCaptureStage(captureStageImplOnDisableSession).getCaptureConfig();
            }
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public CaptureConfig onRepeating() {
            synchronized (this.mLock) {
                CaptureStageImpl captureStage = this.mImpl.getCaptureStage();
                if (captureStage == null) {
                    return null;
                }
                return new AdaptingCaptureStage(captureStage).getCaptureConfig();
            }
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public void onDeInitSession() {
            synchronized (this.mLock) {
                Logger.d(PreviewConfigProvider.TAG, "Preview onDeInit");
                VendorProcessor vendorProcessor = this.mPreviewProcessor;
                if (vendorProcessor != null) {
                    vendorProcessor.onDeInit();
                }
                this.mImpl.onDeInit();
            }
        }
    }
}
