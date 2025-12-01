package androidx.camera.extensions.internal;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.impl.Camera2CameraCaptureResultConverter;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.CameraCaptureResults;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.ImageProxyBundle;
import androidx.camera.extensions.impl.CaptureProcessorImpl;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class AdaptingCaptureProcessor implements CaptureProcessor, VendorProcessor {
    private volatile int mImageFormat;
    private final CaptureProcessorImpl mImpl;
    private volatile Size mResolution;
    private volatile Surface mSurface;
    private final Object mLock = new Object();
    private boolean mActive = false;
    private BlockingCloseAccessCounter mAccessCounter = new BlockingCloseAccessCounter();

    public AdaptingCaptureProcessor(CaptureProcessorImpl captureProcessorImpl) {
        this.mImpl = captureProcessorImpl;
    }

    @Override // androidx.camera.extensions.internal.VendorProcessor
    public void onInit() {
        if (this.mAccessCounter.tryIncrement()) {
            try {
                this.mImpl.onOutputSurface(this.mSurface, this.mImageFormat);
                this.mImpl.onImageFormatUpdate(this.mImageFormat);
                this.mImpl.onResolutionUpdate(this.mResolution);
                this.mAccessCounter.decrement();
                synchronized (this.mLock) {
                    this.mActive = true;
                }
            } catch (Throwable th) {
                this.mAccessCounter.decrement();
                throw th;
            }
        }
    }

    @Override // androidx.camera.extensions.internal.VendorProcessor
    public void onDeInit() {
        synchronized (this.mLock) {
            this.mActive = false;
        }
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void close() {
        this.mAccessCounter.destroyAndWaitForZeroAccess();
        this.mSurface = null;
        this.mResolution = null;
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void onOutputSurface(Surface surface, int i) {
        this.mSurface = surface;
        this.mImageFormat = i;
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void onResolutionUpdate(Size size) {
        this.mResolution = size;
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void process(ImageProxyBundle imageProxyBundle) {
        synchronized (this.mLock) {
            if (this.mActive) {
                List<Integer> captureIds = imageProxyBundle.getCaptureIds();
                HashMap map = new HashMap();
                for (Integer num : captureIds) {
                    try {
                        ImageProxy imageProxy = imageProxyBundle.getImageProxy(num.intValue()).get(5L, TimeUnit.SECONDS);
                        if (imageProxy.getImage() == null) {
                            return;
                        }
                        CameraCaptureResult cameraCaptureResultRetrieveCameraCaptureResult = CameraCaptureResults.retrieveCameraCaptureResult(imageProxy.getImageInfo());
                        if (cameraCaptureResultRetrieveCameraCaptureResult == null) {
                            return;
                        }
                        CaptureResult captureResult = Camera2CameraCaptureResultConverter.getCaptureResult(cameraCaptureResultRetrieveCameraCaptureResult);
                        if (captureResult == null) {
                            return;
                        }
                        TotalCaptureResult totalCaptureResult = (TotalCaptureResult) captureResult;
                        if (totalCaptureResult == null) {
                            return;
                        } else {
                            map.put(num, new Pair(imageProxy.getImage(), totalCaptureResult));
                        }
                    } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                        return;
                    }
                }
                if (this.mAccessCounter.tryIncrement()) {
                    try {
                        this.mImpl.process(map);
                    } finally {
                        this.mAccessCounter.decrement();
                    }
                }
            }
        }
    }
}
