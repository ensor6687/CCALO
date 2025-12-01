package com.vidyo.lmi.camera;

import androidx.camera.core.ImageProxy;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoFrame.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010#\u001a\u00020$R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010\u000e¨\u0006%"}, d2 = {"Lcom/vidyo/lmi/camera/VideoFrame;", "", "imageProxy", "Landroidx/camera/core/ImageProxy;", "orientation", "", "orientationRelativeToInterface", "(Landroidx/camera/core/ImageProxy;II)V", "format", "", "getFormat", "()Ljava/lang/String;", "height", "getHeight", "()I", "getImageProxy", "()Landroidx/camera/core/ImageProxy;", "mirrored", "", "getMirrored", "()Z", "getOrientation", "getOrientationRelativeToInterface", "planes", "", "Lcom/vidyo/lmi/camera/VideoFramePlane;", "getPlanes", "()[Lcom/vidyo/lmi/camera/VideoFramePlane;", "[Lcom/vidyo/lmi/camera/VideoFramePlane;", "timestamp", "", "getTimestamp", "()J", "width", "getWidth", "release", "", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class VideoFrame {
    private final String format;
    private final ImageProxy imageProxy;
    private final boolean mirrored;
    private final int orientation;
    private final int orientationRelativeToInterface;
    private final VideoFramePlane[] planes;

    public VideoFrame(ImageProxy imageProxy, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        this.imageProxy = imageProxy;
        this.orientation = i;
        this.orientationRelativeToInterface = i2;
        this.format = PixelFormatKt.pixelFormatToString(imageProxy.getFormat());
        ImageProxy.PlaneProxy[] planes = imageProxy.getPlanes();
        Intrinsics.checkNotNullExpressionValue(planes, "imageProxy.planes");
        ImageProxy.PlaneProxy[] planeProxyArr = planes;
        ArrayList arrayList = new ArrayList(planeProxyArr.length);
        for (ImageProxy.PlaneProxy planeProxy : planeProxyArr) {
            arrayList.add(new VideoFramePlane(planeProxy));
        }
        this.planes = (VideoFramePlane[]) arrayList.toArray(new VideoFramePlane[0]);
    }

    public final ImageProxy getImageProxy() {
        return this.imageProxy;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int getOrientationRelativeToInterface() {
        return this.orientationRelativeToInterface;
    }

    public final boolean getMirrored() {
        return this.mirrored;
    }

    public final String getFormat() {
        return this.format;
    }

    public final VideoFramePlane[] getPlanes() {
        return this.planes;
    }

    public final int getWidth() {
        return this.imageProxy.getWidth();
    }

    public final int getHeight() {
        return this.imageProxy.getHeight();
    }

    public final long getTimestamp() {
        return this.imageProxy.getImageInfo().getTimestamp();
    }

    public final void release() {
        try {
            Result.Companion companion = Result.INSTANCE;
            VideoFrame videoFrame = this;
            this.imageProxy.close();
            Result.m483constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m483constructorimpl(ResultKt.createFailure(th));
        }
    }
}
