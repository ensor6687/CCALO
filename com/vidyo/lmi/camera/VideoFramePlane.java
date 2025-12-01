package com.vidyo.lmi.camera;

import androidx.camera.core.ImageProxy;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoFrame.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/vidyo/lmi/camera/VideoFramePlane;", "", "plane", "Landroidx/camera/core/ImageProxy$PlaneProxy;", "(Landroidx/camera/core/ImageProxy$PlaneProxy;)V", "buffer", "Ljava/nio/ByteBuffer;", "getBuffer", "()Ljava/nio/ByteBuffer;", "pixelStride", "", "getPixelStride", "()I", "rowStride", "getRowStride", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class VideoFramePlane {
    private final ByteBuffer buffer;
    private final int pixelStride;
    private final int rowStride;

    public VideoFramePlane(ImageProxy.PlaneProxy plane) {
        Intrinsics.checkNotNullParameter(plane, "plane");
        ByteBuffer buffer = plane.getBuffer();
        Intrinsics.checkNotNullExpressionValue(buffer, "plane.buffer");
        this.buffer = buffer;
        this.rowStride = plane.getRowStride();
        this.pixelStride = plane.getPixelStride();
    }

    public final ByteBuffer getBuffer() {
        return this.buffer;
    }

    public final int getRowStride() {
        return this.rowStride;
    }

    public final int getPixelStride() {
        return this.pixelStride;
    }
}
