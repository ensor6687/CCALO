package com.vidyo.lmi.camera;

import androidx.camera.lifecycle.ProcessCameraProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoManager.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u001e\u0010\u0000\u001a\u00020\u00018\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"globalProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "getGlobalProvider", "()Landroidx/camera/lifecycle/ProcessCameraProvider;", "setGlobalProvider", "(Landroidx/camera/lifecycle/ProcessCameraProvider;)V", "showAllSupportedCameras", "", "getShowAllSupportedCameras", "()Z", "setShowAllSupportedCameras", "(Z)V", "library_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class VideoManagerKt {
    public static ProcessCameraProvider globalProvider = null;
    private static boolean showAllSupportedCameras = false;

    public static final boolean getShowAllSupportedCameras() {
        return showAllSupportedCameras;
    }

    public static final void setShowAllSupportedCameras(boolean z) {
        showAllSupportedCameras = z;
    }

    public static final ProcessCameraProvider getGlobalProvider() {
        ProcessCameraProvider processCameraProvider = globalProvider;
        if (processCameraProvider != null) {
            return processCameraProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalProvider");
        return null;
    }

    public static final void setGlobalProvider(ProcessCameraProvider processCameraProvider) {
        Intrinsics.checkNotNullParameter(processCameraProvider, "<set-?>");
        globalProvider = processCameraProvider;
    }
}
