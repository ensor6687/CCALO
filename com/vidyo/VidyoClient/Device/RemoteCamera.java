package com.vidyo.VidyoClient.Device;

import com.vidyo.VidyoClient.Device.CameraControlCapabilities;
import com.vidyo.VidyoClient.Endpoint.Participant;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class RemoteCamera {
    private IRegisterFrameEventListener RegisterFrameEventListener;
    private IRegisterFrameSizeListener RegisterFrameSizeListener;
    private IRegisterPresetEventListener RegisterPresetEventListener;
    public String id = "";
    public String name = "";
    private long objPtr;

    public interface IRegisterFrameEventListener {
        void onRemoteCameraFrame(Participant participant, VideoFrame videoFrame);
    }

    public interface IRegisterFrameSizeListener {
        void onFrameSizeUpdate(long j, long j2);
    }

    public interface IRegisterPresetEventListener {
        void onPresetUpdated(ArrayList<CameraPreset> arrayList);
    }

    public enum RemoteCameraMode {
        VIDYO_REMOTECAMERAMODE_Dynamic,
        VIDYO_REMOTECAMERAMODE_Static
    }

    public enum RemoteCameraPosition {
        VIDYO_REMOTECAMERAPOSITION_Unknown,
        VIDYO_REMOTECAMERAPOSITION_Front,
        VIDYO_REMOTECAMERAPOSITION_Back
    }

    private native boolean activatePresetNative(long j, int i);

    private native long addToLocalRendererNative(long j, LocalRenderer localRenderer, RemoteCameraMode remoteCameraMode);

    private native long constructCopyNative(long j);

    private native boolean controlPTZNudgeNative(long j, int i, int i2, int i3);

    private native boolean controlPTZStartNative(long j, CameraControlCapabilities.CameraControlDirection cameraControlDirection, long j2);

    private native boolean controlPTZStopNative(long j);

    private native void destructNative(long j);

    private native CameraControlCapabilities getControlCapabilitiesNative(long j);

    private native String getIdNative(long j);

    private native long getLocalRenderingStreamIdNative(long j, int i);

    private native String getNameNative(long j);

    private native RemoteCameraPosition getPositionNative(long j);

    private native boolean isControllableNative(long j);

    private native boolean registerFrameEventListenerNative(long j);

    private native boolean registerFrameSizeListenerNative(long j);

    private native boolean registerPresetEventListenerNative(long j);

    private native boolean removeFromLocalRendererNative(long j, LocalRenderer localRenderer);

    private native boolean setPositionInLocalRendererNative(long j, LocalRenderer localRenderer, int i, int i2, int i3, int i4, long j2);

    private native boolean showCameraControlNative(long j, boolean z);

    private native boolean unregisterFrameEventListenerNative(long j);

    private native boolean unregisterFrameSizeListenerNative(long j);

    private native boolean unregisterPresetEventListenerNative(long j);

    private native boolean viscaControlNative(long j, String str, String str2);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public RemoteCamera(long j) {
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

    private void onFrameSizeUpdate(long j, long j2) {
        IRegisterFrameSizeListener iRegisterFrameSizeListener = this.RegisterFrameSizeListener;
        if (iRegisterFrameSizeListener != null) {
            iRegisterFrameSizeListener.onFrameSizeUpdate(j, j2);
        }
    }

    private void onPresetUpdated(ArrayList<CameraPreset> arrayList) {
        IRegisterPresetEventListener iRegisterPresetEventListener = this.RegisterPresetEventListener;
        if (iRegisterPresetEventListener != null) {
            iRegisterPresetEventListener.onPresetUpdated(arrayList);
        }
    }

    private void onRemoteCameraFrame(Participant participant, VideoFrame videoFrame) {
        IRegisterFrameEventListener iRegisterFrameEventListener = this.RegisterFrameEventListener;
        if (iRegisterFrameEventListener != null) {
            iRegisterFrameEventListener.onRemoteCameraFrame(participant, videoFrame);
        }
    }

    public boolean activatePreset(int i) {
        return activatePresetNative(this.objPtr, i);
    }

    public long addToLocalRenderer(LocalRenderer localRenderer, RemoteCameraMode remoteCameraMode) {
        return addToLocalRendererNative(this.objPtr, localRenderer, remoteCameraMode);
    }

    public boolean controlPTZNudge(int i, int i2, int i3) {
        return controlPTZNudgeNative(this.objPtr, i, i2, i3);
    }

    public boolean controlPTZStart(CameraControlCapabilities.CameraControlDirection cameraControlDirection, long j) {
        return controlPTZStartNative(this.objPtr, cameraControlDirection, j);
    }

    public boolean controlPTZStop() {
        return controlPTZStopNative(this.objPtr);
    }

    public CameraControlCapabilities getControlCapabilities() {
        return getControlCapabilitiesNative(this.objPtr);
    }

    public String getId() {
        return getIdNative(this.objPtr);
    }

    public long getLocalRenderingStreamId(int i) {
        return getLocalRenderingStreamIdNative(this.objPtr, i);
    }

    public String getName() {
        return getNameNative(this.objPtr);
    }

    public RemoteCameraPosition getPosition() {
        return getPositionNative(this.objPtr);
    }

    public boolean isControllable() {
        return isControllableNative(this.objPtr);
    }

    public boolean registerFrameEventListener(IRegisterFrameEventListener iRegisterFrameEventListener) {
        this.RegisterFrameEventListener = iRegisterFrameEventListener;
        return registerFrameEventListenerNative(this.objPtr);
    }

    public boolean registerFrameSizeListener(IRegisterFrameSizeListener iRegisterFrameSizeListener) {
        this.RegisterFrameSizeListener = iRegisterFrameSizeListener;
        return registerFrameSizeListenerNative(this.objPtr);
    }

    public boolean registerPresetEventListener(IRegisterPresetEventListener iRegisterPresetEventListener) {
        this.RegisterPresetEventListener = iRegisterPresetEventListener;
        return registerPresetEventListenerNative(this.objPtr);
    }

    public boolean removeFromLocalRenderer(LocalRenderer localRenderer) {
        return removeFromLocalRendererNative(this.objPtr, localRenderer);
    }

    public boolean setPositionInLocalRenderer(LocalRenderer localRenderer, int i, int i2, int i3, int i4, long j) {
        return setPositionInLocalRendererNative(this.objPtr, localRenderer, i, i2, i3, i4, j);
    }

    public boolean showCameraControl(boolean z) {
        return showCameraControlNative(this.objPtr, z);
    }

    public boolean unregisterFrameEventListener() {
        return unregisterFrameEventListenerNative(this.objPtr);
    }

    public boolean unregisterFrameSizeListener() {
        return unregisterFrameSizeListenerNative(this.objPtr);
    }

    public boolean unregisterPresetEventListener() {
        return unregisterPresetEventListenerNative(this.objPtr);
    }

    public boolean viscaControl(String str, String str2) {
        return viscaControlNative(this.objPtr, str, str2);
    }
}
