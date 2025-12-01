package androidx.camera.camera2.impl;

import androidx.camera.core.impl.CaptureConfig;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class CameraEventCallback {
    public void onDeInitSession() {
    }

    public CaptureConfig onDisableSession() {
        return null;
    }

    public CaptureConfig onEnableSession() {
        return null;
    }

    public CaptureConfig onInitSession() {
        return null;
    }

    public CaptureConfig onRepeating() {
        return null;
    }
}
