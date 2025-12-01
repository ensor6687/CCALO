package com.vidyo.VidyoClient.Device;

import com.vidyo.VidyoClient.Endpoint.MediaFormat;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class VideoFrame {
    private long objPtr;

    private native long constructCopyNative(long j);

    private native long constructFromKnownFormatWithExternalBufferNative(MediaFormat mediaFormat, byte[] bArr, int i, int i2, int i3);

    private native void destructNative(long j);

    private native byte[] getDataCbNative(long j);

    private native byte[] getDataCrNative(long j);

    private native byte[] getDataNative(long j);

    private native byte[] getDataYNative(long j);

    private native long getElapsedTimeNative(long j);

    private native String getFormatNative(long j);

    private native int getHeightCbNative(long j);

    private native int getHeightCrNative(long j);

    private native int getHeightNative(long j);

    private native int getHeightYNative(long j);

    private native int getOffsetCbNative(long j);

    private native int getOffsetCrNative(long j);

    private native int getOffsetYNative(long j);

    private native int getPitchCbNative(long j);

    private native int getPitchCrNative(long j);

    private native int getPitchYNative(long j);

    private native int getSizeCbNative(long j);

    private native int getSizeCrNative(long j);

    private native int getSizeNative(long j);

    private native int getSizeYNative(long j);

    private native long getTimestampNative(long j);

    private native int getWidthCbNative(long j);

    private native int getWidthCrNative(long j);

    private native int getWidthNative(long j);

    private native int getWidthYNative(long j);

    private native boolean setTimePropertiesNative(long j, long j2, long j3);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public VideoFrame(MediaFormat mediaFormat, byte[] bArr, int i, int i2, int i3) {
        this.objPtr = constructFromKnownFormatWithExternalBufferNative(mediaFormat, bArr, i, i2, i3);
    }

    public VideoFrame(long j) {
        this.objPtr = constructCopyNative(j);
    }

    protected void dispose() {
        long j = this.objPtr;
        if (j != 0) {
            destructNative(j);
        }
        this.objPtr = 0L;
    }

    protected void finalize() throws Throwable {
        try {
            dispose();
        } finally {
            super.finalize();
        }
    }

    public byte[] getData() {
        return getDataNative(this.objPtr);
    }

    public byte[] getDataCb() {
        return getDataCbNative(this.objPtr);
    }

    public byte[] getDataCr() {
        return getDataCrNative(this.objPtr);
    }

    public byte[] getDataY() {
        return getDataYNative(this.objPtr);
    }

    public long getElapsedTime() {
        return getElapsedTimeNative(this.objPtr);
    }

    public String getFormat() {
        return getFormatNative(this.objPtr);
    }

    public int getHeight() {
        return getHeightNative(this.objPtr);
    }

    public int getHeightCb() {
        return getHeightCbNative(this.objPtr);
    }

    public int getHeightCr() {
        return getHeightCrNative(this.objPtr);
    }

    public int getHeightY() {
        return getHeightYNative(this.objPtr);
    }

    public int getOffsetCb() {
        return getOffsetCbNative(this.objPtr);
    }

    public int getOffsetCr() {
        return getOffsetCrNative(this.objPtr);
    }

    public int getOffsetY() {
        return getOffsetYNative(this.objPtr);
    }

    public int getPitchCb() {
        return getPitchCbNative(this.objPtr);
    }

    public int getPitchCr() {
        return getPitchCrNative(this.objPtr);
    }

    public int getPitchY() {
        return getPitchYNative(this.objPtr);
    }

    public int getSize() {
        return getSizeNative(this.objPtr);
    }

    public int getSizeCb() {
        return getSizeCbNative(this.objPtr);
    }

    public int getSizeCr() {
        return getSizeCrNative(this.objPtr);
    }

    public int getSizeY() {
        return getSizeYNative(this.objPtr);
    }

    public long getTimestamp() {
        return getTimestampNative(this.objPtr);
    }

    public int getWidth() {
        return getWidthNative(this.objPtr);
    }

    public int getWidthCb() {
        return getWidthCbNative(this.objPtr);
    }

    public int getWidthCr() {
        return getWidthCrNative(this.objPtr);
    }

    public int getWidthY() {
        return getWidthYNative(this.objPtr);
    }

    public boolean setTimeProperties(long j, long j2) {
        return setTimePropertiesNative(this.objPtr, j, j2);
    }
}
