package com.citronium.zbarcdvplugin.core;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.io.IOException;
import kotlinx.coroutines.DebugKt;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class BarcodeScannerView extends FrameLayout implements Camera.PreviewCallback {
    private int height;
    private Camera mCamera;
    private Rect mFramingRectInPreview;
    protected CameraPreview mPreview;
    protected ViewFinderView mViewFinderView;
    protected String scanMode;
    private int width;
    private int x;
    private int y;

    public void setupLayout() {
    }

    public BarcodeScannerView(Context context, int i, int i2, int i3, int i4, String str) {
        super(context);
        this.x = i;
        this.y = i2;
        this.width = i3;
        this.height = i4;
        this.scanMode = str;
        setupLayout();
    }

    public BarcodeScannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupLayout();
    }

    public void startCamera() throws IOException {
        Camera cameraInstance = CameraUtils.getCameraInstance();
        this.mCamera = cameraInstance;
        if (cameraInstance != null) {
            this.mViewFinderView.setupViewFinder();
            this.mPreview.setCamera(this.mCamera, this);
            this.mPreview.initCameraPreview();
        }
    }

    public void stopCamera() {
        if (this.mCamera != null) {
            this.mPreview.stopCameraPreview();
            this.mPreview.setCamera(null, null);
            this.mCamera.release();
            this.mCamera = null;
        }
    }

    public synchronized Rect getFramingRectInPreview(int i, int i2) {
        if (this.mFramingRectInPreview == null) {
            Rect framingRect = this.mViewFinderView.getFramingRect();
            if (framingRect == null) {
                return null;
            }
            Rect rect = new Rect(framingRect);
            Point point = new Point();
            if (getFrameWidth() > getFrameHeight()) {
                point.set(getFrameWidth(), getFrameWidth());
            } else {
                point.set(getFrameWidth(), getFrameHeight());
            }
            Point point2 = new Point(i, i2);
            rect.left = (rect.left * point2.x) / point.x;
            rect.right = (rect.right * point2.x) / point.x;
            rect.top = (rect.top * point2.y) / point.y;
            rect.bottom = (rect.bottom * point2.y) / point.y;
            this.mFramingRectInPreview = rect;
        }
        return this.mFramingRectInPreview;
    }

    public void setFlash(boolean z) {
        Camera camera;
        if (!CameraUtils.isFlashSupported(getContext()) || (camera = this.mCamera) == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        if (z) {
            if (parameters.getFlashMode().equals("torch")) {
                return;
            } else {
                parameters.setFlashMode("torch");
            }
        } else if (parameters.getFlashMode().equals(DebugKt.DEBUG_PROPERTY_VALUE_OFF)) {
            return;
        } else {
            parameters.setFlashMode(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
        }
        this.mCamera.setParameters(parameters);
    }

    public boolean getFlash() {
        Camera camera;
        return CameraUtils.isFlashSupported(getContext()) && (camera = this.mCamera) != null && camera.getParameters().getFlashMode().equals("torch");
    }

    public void toggleFlash() {
        Camera camera;
        if (!CameraUtils.isFlashSupported(getContext()) || (camera = this.mCamera) == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.getFlashMode().equals("torch")) {
            parameters.setFlashMode(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
        } else {
            parameters.setFlashMode("torch");
        }
        this.mCamera.setParameters(parameters);
    }

    public boolean checkFlash() {
        return CameraUtils.isFlashSupported(getContext()) && this.mCamera != null;
    }

    public void setAutoFocus(boolean z) {
        CameraPreview cameraPreview = this.mPreview;
        if (cameraPreview != null) {
            cameraPreview.setAutoFocus(z);
        }
    }

    public void setFrameWidth(int i) {
        this.width = i;
    }

    public int getFrameWidth() {
        return this.width;
    }

    public void setFrameHeight(int i) {
        this.height = i;
    }

    public int getFrameHeight() {
        return this.height;
    }

    public void setFrameX(int i) {
        this.x = i;
    }

    public int getFrameX() {
        return this.x;
    }

    public void setFrameY(int i) {
        this.y = i;
    }

    public int getFrameY() {
        return this.y;
    }
}
