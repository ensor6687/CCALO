package com.vidyo.VidyoClient.Device;

import com.vidyo.VidyoClient.Endpoint.Participant;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class RemoteWindowShare {
    private IRegisterFrameEventListener RegisterFrameEventListener;
    public String id = "";
    public String name = "";
    private long objPtr;

    public interface IRegisterFrameEventListener {
        void onRemoteWindowShareFrame(Participant participant, VideoFrame videoFrame);
    }

    private native long addToLocalRendererNative(long j, LocalRenderer localRenderer);

    private native long constructCopyNative(long j);

    private native void destructNative(long j);

    private native String getIdNative(long j);

    private native String getNameNative(long j);

    private native boolean registerFrameEventListenerNative(long j);

    private native boolean removeFromLocalRendererNative(long j, LocalRenderer localRenderer);

    private native boolean setPositionInLocalRendererNative(long j, LocalRenderer localRenderer, int i, int i2, int i3, int i4, long j2);

    private native boolean unregisterFrameEventListenerNative(long j);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public RemoteWindowShare(long j) {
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

    private void onRemoteWindowShareFrame(Participant participant, VideoFrame videoFrame) {
        IRegisterFrameEventListener iRegisterFrameEventListener = this.RegisterFrameEventListener;
        if (iRegisterFrameEventListener != null) {
            iRegisterFrameEventListener.onRemoteWindowShareFrame(participant, videoFrame);
        }
    }

    public long addToLocalRenderer(LocalRenderer localRenderer) {
        return addToLocalRendererNative(this.objPtr, localRenderer);
    }

    public String getId() {
        return getIdNative(this.objPtr);
    }

    public String getName() {
        return getNameNative(this.objPtr);
    }

    public boolean registerFrameEventListener(IRegisterFrameEventListener iRegisterFrameEventListener) {
        this.RegisterFrameEventListener = iRegisterFrameEventListener;
        return registerFrameEventListenerNative(this.objPtr);
    }

    public boolean removeFromLocalRenderer(LocalRenderer localRenderer) {
        return removeFromLocalRendererNative(this.objPtr, localRenderer);
    }

    public boolean setPositionInLocalRenderer(LocalRenderer localRenderer, int i, int i2, int i3, int i4, long j) {
        return setPositionInLocalRendererNative(this.objPtr, localRenderer, i, i2, i3, i4, j);
    }

    public boolean unregisterFrameEventListener() {
        return unregisterFrameEventListenerNative(this.objPtr);
    }
}
