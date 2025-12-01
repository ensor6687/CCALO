package androidx.camera.extensions.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.impl.CameraEventCallback;
import androidx.camera.camera2.impl.CameraEventCallbacks;
import androidx.camera.camera2.interop.Camera2CameraInfo;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.Logger;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CaptureBundle;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.CaptureStage;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ConfigProvider;
import androidx.camera.core.impl.ImageCaptureConfig;
import androidx.camera.extensions.impl.CaptureProcessorImpl;
import androidx.camera.extensions.impl.CaptureStageImpl;
import androidx.camera.extensions.impl.ImageCaptureExtenderImpl;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ImageCaptureConfigProvider implements ConfigProvider<ImageCaptureConfig> {
    static final Config.Option<Integer> OPTION_IMAGE_CAPTURE_CONFIG_PROVIDER_MODE = Config.Option.create("camerax.extensions.imageCaptureConfigProvider.mode", Integer.class);
    private static final String TAG = "ImageCaptureConfigProvider";
    private final Context mContext;
    private final int mEffectMode;
    private final VendorExtender mVendorExtender;

    public ImageCaptureConfigProvider(int i, VendorExtender vendorExtender, Context context) {
        this.mEffectMode = i;
        this.mVendorExtender = vendorExtender;
        this.mContext = context;
    }

    @Override // androidx.camera.core.impl.ConfigProvider
    public ImageCaptureConfig getConfig() {
        ImageCapture.Builder builder = new ImageCapture.Builder();
        updateBuilderConfig(builder, this.mEffectMode, this.mVendorExtender, this.mContext);
        return builder.getUseCaseConfig();
    }

    void updateBuilderConfig(ImageCapture.Builder builder, int i, VendorExtender vendorExtender, Context context) {
        AdaptingCaptureProcessor adaptingCaptureProcessor;
        if (vendorExtender instanceof BasicVendorExtender) {
            ImageCaptureExtenderImpl imageCaptureExtenderImpl = ((BasicVendorExtender) vendorExtender).getImageCaptureExtenderImpl();
            if (imageCaptureExtenderImpl != null) {
                CaptureProcessorImpl captureProcessor = imageCaptureExtenderImpl.getCaptureProcessor();
                if (captureProcessor != null) {
                    adaptingCaptureProcessor = new AdaptingCaptureProcessor(captureProcessor);
                    builder.setCaptureProcessor(adaptingCaptureProcessor);
                } else {
                    adaptingCaptureProcessor = null;
                }
                if (imageCaptureExtenderImpl.getMaxCaptureStage() > 0) {
                    builder.setMaxCaptureStages(imageCaptureExtenderImpl.getMaxCaptureStage());
                }
                ImageCaptureEventAdapter imageCaptureEventAdapter = new ImageCaptureEventAdapter(imageCaptureExtenderImpl, context, adaptingCaptureProcessor);
                new Camera2ImplConfig.Extender(builder).setCameraEventCallback(new CameraEventCallbacks(imageCaptureEventAdapter));
                builder.setUseCaseEventCallback((UseCase.EventCallback) imageCaptureEventAdapter);
                builder.setCaptureBundle(imageCaptureEventAdapter);
            } else {
                Logger.e(TAG, "ImageCaptureExtenderImpl is null!");
            }
        }
        builder.getMutableConfig().insertOption(OPTION_IMAGE_CAPTURE_CONFIG_PROVIDER_MODE, Integer.valueOf(i));
        builder.setSupportedResolutions(vendorExtender.getSupportedCaptureOutputResolutions());
    }

    public static class ImageCaptureEventAdapter extends CameraEventCallback implements UseCase.EventCallback, CaptureBundle {
        private volatile CameraInfo mCameraInfo;
        private final Context mContext;
        private final ImageCaptureExtenderImpl mImpl;
        private VendorProcessor mVendorCaptureProcessor;

        @Override // androidx.camera.core.UseCase.EventCallback
        public void onDetach() {
        }

        ImageCaptureEventAdapter(ImageCaptureExtenderImpl imageCaptureExtenderImpl, Context context, VendorProcessor vendorProcessor) {
            this.mImpl = imageCaptureExtenderImpl;
            this.mContext = context;
            this.mVendorCaptureProcessor = vendorProcessor;
        }

        @Override // androidx.camera.core.UseCase.EventCallback
        public void onAttach(CameraInfo cameraInfo) {
            this.mCameraInfo = cameraInfo;
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public CaptureConfig onInitSession() {
            Preconditions.checkNotNull(this.mCameraInfo, "ImageCaptureConfigProvider was not attached.");
            String cameraId = Camera2CameraInfo.from(this.mCameraInfo).getCameraId();
            CameraCharacteristics cameraCharacteristicsExtractCameraCharacteristics = Camera2CameraInfo.extractCameraCharacteristics(this.mCameraInfo);
            Logger.d(ImageCaptureConfigProvider.TAG, "ImageCapture onInit");
            this.mImpl.onInit(cameraId, cameraCharacteristicsExtractCameraCharacteristics, this.mContext);
            VendorProcessor vendorProcessor = this.mVendorCaptureProcessor;
            if (vendorProcessor != null) {
                vendorProcessor.onInit();
            }
            CaptureStageImpl captureStageImplOnPresetSession = this.mImpl.onPresetSession();
            if (captureStageImplOnPresetSession == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                return new AdaptingCaptureStage(captureStageImplOnPresetSession).getCaptureConfig();
            }
            Logger.w(ImageCaptureConfigProvider.TAG, "The CaptureRequest parameters returned from onPresetSession() will be passed to the camera device as part of the capture session via SessionConfiguration#setSessionParameters(CaptureRequest) which only supported from API level 28!");
            return null;
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public CaptureConfig onEnableSession() {
            Logger.d(ImageCaptureConfigProvider.TAG, "ImageCapture onEnableSession");
            CaptureStageImpl captureStageImplOnEnableSession = this.mImpl.onEnableSession();
            if (captureStageImplOnEnableSession != null) {
                return new AdaptingCaptureStage(captureStageImplOnEnableSession).getCaptureConfig();
            }
            return null;
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public CaptureConfig onDisableSession() {
            Logger.d(ImageCaptureConfigProvider.TAG, "ImageCapture onDisableSession");
            CaptureStageImpl captureStageImplOnDisableSession = this.mImpl.onDisableSession();
            if (captureStageImplOnDisableSession != null) {
                return new AdaptingCaptureStage(captureStageImplOnDisableSession).getCaptureConfig();
            }
            return null;
        }

        @Override // androidx.camera.core.impl.CaptureBundle
        public List<CaptureStage> getCaptureStages() {
            List captureStages = this.mImpl.getCaptureStages();
            if (captureStages == null || captureStages.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = captureStages.iterator();
            while (it2.hasNext()) {
                arrayList.add(new AdaptingCaptureStage((CaptureStageImpl) it2.next()));
            }
            return arrayList;
        }

        @Override // androidx.camera.camera2.impl.CameraEventCallback
        public void onDeInitSession() {
            VendorProcessor vendorProcessor = this.mVendorCaptureProcessor;
            if (vendorProcessor != null) {
                vendorProcessor.onDeInit();
            }
            this.mImpl.onDeInit();
        }
    }
}
