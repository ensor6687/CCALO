package com.vidyo.lmi.camera;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoCapability.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\b\u0010\u001d\u001a\u00020\u0006H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/vidyo/lmi/camera/VideoCapability;", "", "width", "", "height", "format", "", "minFrameInterval", "", "maxFrameInterval", "(IILjava/lang/String;JJ)V", "getFormat", "()Ljava/lang/String;", "getHeight", "()I", "getMaxFrameInterval", "()J", "getMinFrameInterval", "getWidth", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final /* data */ class VideoCapability {
    private final String format;
    private final int height;
    private final long maxFrameInterval;
    private final long minFrameInterval;
    private final int width;

    public static /* synthetic */ VideoCapability copy$default(VideoCapability videoCapability, int i, int i2, String str, long j, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = videoCapability.width;
        }
        if ((i3 & 2) != 0) {
            i2 = videoCapability.height;
        }
        if ((i3 & 4) != 0) {
            str = videoCapability.format;
        }
        if ((i3 & 8) != 0) {
            j = videoCapability.minFrameInterval;
        }
        if ((i3 & 16) != 0) {
            j2 = videoCapability.maxFrameInterval;
        }
        return videoCapability.copy(i, i2, str, j, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    /* renamed from: component4, reason: from getter */
    public final long getMinFrameInterval() {
        return this.minFrameInterval;
    }

    /* renamed from: component5, reason: from getter */
    public final long getMaxFrameInterval() {
        return this.maxFrameInterval;
    }

    public final VideoCapability copy(int width, int height, String format, long minFrameInterval, long maxFrameInterval) {
        Intrinsics.checkNotNullParameter(format, "format");
        return new VideoCapability(width, height, format, minFrameInterval, maxFrameInterval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoCapability)) {
            return false;
        }
        VideoCapability videoCapability = (VideoCapability) other;
        return this.width == videoCapability.width && this.height == videoCapability.height && Intrinsics.areEqual(this.format, videoCapability.format) && this.minFrameInterval == videoCapability.minFrameInterval && this.maxFrameInterval == videoCapability.maxFrameInterval;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + this.format.hashCode()) * 31) + Long.hashCode(this.minFrameInterval)) * 31) + Long.hashCode(this.maxFrameInterval);
    }

    public VideoCapability(int i, int i2, String format, long j, long j2) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.width = i;
        this.height = i2;
        this.format = format;
        this.minFrameInterval = j;
        this.maxFrameInterval = j2;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getFormat() {
        return this.format;
    }

    public final long getMinFrameInterval() {
        return this.minFrameInterval;
    }

    public final long getMaxFrameInterval() {
        return this.maxFrameInterval;
    }

    public String toString() {
        return this.format + "-" + this.width + "x" + this.height + "@[" + this.minFrameInterval + "-" + this.maxFrameInterval + "]";
    }
}
