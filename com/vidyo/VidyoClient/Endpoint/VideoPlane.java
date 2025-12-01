package com.vidyo.VidyoClient.Endpoint;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class VideoPlane {
    public byte[] buffer = new byte[0];
    public long height;
    public long offset;
    public long pitch;
    public long size;
    public long width;

    public boolean equals(Object obj) {
        if (!(obj instanceof VideoPlane)) {
            return false;
        }
        VideoPlane videoPlane = (VideoPlane) obj;
        return this.height == videoPlane.height && this.offset == videoPlane.offset && this.pitch == videoPlane.pitch && this.size == videoPlane.size && this.width == videoPlane.width;
    }
}
