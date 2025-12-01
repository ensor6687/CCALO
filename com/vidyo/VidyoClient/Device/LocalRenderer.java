package com.vidyo.VidyoClient.Device;

import com.vidyo.VidyoClient.Endpoint.Participant;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LocalRenderer {
    private IRegisterPipEventListener RegisterPipEventListener;
    public String id = "";
    public String name = "";
    private long objPtr;

    public interface IRegisterPipEventListener {
        void onPipLocationChanged(int i, int i2, int i3, int i4, boolean z);
    }

    public enum LocalRendererBorderStyle {
        VIDYO_LOCALRENDERERBORDERSTYLE_None,
        VIDYO_LOCALRENDERERBORDERSTYLE_Same,
        VIDYO_LOCALRENDERERBORDERSTYLE_Highlight,
        VIDYO_LOCALRENDERERBORDERSTYLE_Flash
    }

    public enum LocalRendererPipPosition {
        VIDYO_LOCALRENDERERPIPPOSITION_MIN,
        VIDYO_LOCALRENDERERPIPPOSITION_CENTER,
        VIDYO_LOCALRENDERERPIPPOSITION_MAX,
        VIDYO_LOCALRENDERERPIPPOSITION_INVALID
    }

    public enum LocalRendererViewStyle {
        VIDYO_LOCALRENDERERVIEWSTYLE_Default,
        VIDYO_LOCALRENDERERVIEWSTYLE_Tiles,
        VIDYO_LOCALRENDERERVIEWSTYLE_TilesWithRemoteCameraControlV2
    }

    private native long constructCopyNative(long j);

    private native void destructNative(long j);

    private native boolean disableNative(long j);

    private native boolean enableExpandedCameraControlNative(long j, boolean z);

    private native boolean enableFECCIconCustomLayoutNative(long j, boolean z);

    private native boolean enablePreviewMirroringNative(long j, boolean z);

    private native void enableSelfViewCustomLayoutNative(long j, boolean z);

    private native boolean enableShowAudioTilesNative(long j, boolean z);

    private native boolean enableTouchInputDeviceNative(long j, boolean z);

    private native boolean enableVerticalVideoCenteringNative(long j, boolean z);

    private native String getIdNative(long j);

    private native String getNameNative(long j);

    private native float getPixelDensityNative(long j);

    private native float getViewingDistanceNative(long j);

    private native boolean isExpandedCameraControlEnabledNative(long j);

    private native boolean isFECCIconCustomLayoutEnabledNative(long j);

    private native boolean isPausedNative(long j);

    private native boolean isPreviewMirroringEnabledNative(long j);

    private native boolean isSelectedTileControllingRemoteCameraNative(long j);

    private native boolean isShowAudioTilesEnabledNative(long j);

    private native boolean isTouchInputDeviceEnabledNative(long j);

    private native boolean isVerticalVideoCenteringEnabledNative(long j);

    private native void pauseNative(long j);

    private native boolean pinParticipantNative(long j, Participant participant, boolean z);

    private native boolean registerPipEventListenerNative(long j);

    private native void resumeNative(long j);

    private native boolean setAllowContentMultiScreenNative(long j, boolean z, int i);

    private native boolean setAllowPreviewMultiScreenNative(long j, boolean z, int i);

    private native boolean setAnimationSpeedNative(long j, int i);

    private native boolean setBackgroundColorNative(long j, byte b, byte b2, byte b3);

    private native void setBorderStyleNative(long j, LocalRendererBorderStyle localRendererBorderStyle);

    private native boolean setCroppedNative(long j, boolean z);

    private native boolean setMaxCroppingNative(long j, int i);

    private native boolean setMaxStreamsMultiScreenNative(long j, int i, int i2);

    private native boolean setMaxStreamsNative(long j, int i);

    private native boolean setNumPreferredNative(long j, int i);

    private native boolean setParametersForHighDPIDeviceNative(long j, float f, float f2, boolean z);

    private native boolean setPipPositionNative(long j, LocalRendererPipPosition localRendererPipPosition, LocalRendererPipPosition localRendererPipPosition2, boolean z);

    private native boolean setPixelDensityNative(long j, float f);

    private native boolean setPositionNative(long j, int i, int i2, int i3, int i4);

    private native boolean setPriorityMultiScreenNative(long j, int i, int i2);

    private native boolean setRemoteWindowSharePinModeNative(long j, boolean z);

    private native boolean setTilesBackgroundColorNative(long j, byte b, byte b2, byte b3);

    private native boolean setViewingDistanceNative(long j, float f);

    private native boolean showAudioMetersNative(long j, boolean z);

    private native boolean showDebugStatsNative(long j, boolean z);

    private native boolean showLabelNative(long j, boolean z);

    private native boolean unregisterPipEventListenerNative(long j);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public LocalRenderer(long j) {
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

    private void onPipLocationChanged(int i, int i2, int i3, int i4, boolean z) {
        IRegisterPipEventListener iRegisterPipEventListener = this.RegisterPipEventListener;
        if (iRegisterPipEventListener != null) {
            iRegisterPipEventListener.onPipLocationChanged(i, i2, i3, i4, z);
        }
    }

    public boolean disable() {
        return disableNative(this.objPtr);
    }

    public boolean enableExpandedCameraControl(boolean z) {
        return enableExpandedCameraControlNative(this.objPtr, z);
    }

    public boolean enableFECCIconCustomLayout(boolean z) {
        return enableFECCIconCustomLayoutNative(this.objPtr, z);
    }

    public boolean enablePreviewMirroring(boolean z) {
        return enablePreviewMirroringNative(this.objPtr, z);
    }

    public void enableSelfViewCustomLayout(boolean z) {
        enableSelfViewCustomLayoutNative(this.objPtr, z);
    }

    public boolean enableShowAudioTiles(boolean z) {
        return enableShowAudioTilesNative(this.objPtr, z);
    }

    public boolean enableTouchInputDevice(boolean z) {
        return enableTouchInputDeviceNative(this.objPtr, z);
    }

    public boolean enableVerticalVideoCentering(boolean z) {
        return enableVerticalVideoCenteringNative(this.objPtr, z);
    }

    public String getId() {
        return getIdNative(this.objPtr);
    }

    public String getName() {
        return getNameNative(this.objPtr);
    }

    public float getPixelDensity() {
        return getPixelDensityNative(this.objPtr);
    }

    public float getViewingDistance() {
        return getViewingDistanceNative(this.objPtr);
    }

    public boolean isExpandedCameraControlEnabled() {
        return isExpandedCameraControlEnabledNative(this.objPtr);
    }

    public boolean isFECCIconCustomLayoutEnabled() {
        return isFECCIconCustomLayoutEnabledNative(this.objPtr);
    }

    public boolean isPaused() {
        return isPausedNative(this.objPtr);
    }

    public boolean isPreviewMirroringEnabled() {
        return isPreviewMirroringEnabledNative(this.objPtr);
    }

    public boolean isSelectedTileControllingRemoteCamera() {
        return isSelectedTileControllingRemoteCameraNative(this.objPtr);
    }

    public boolean isShowAudioTilesEnabled() {
        return isShowAudioTilesEnabledNative(this.objPtr);
    }

    public boolean isTouchInputDeviceEnabled() {
        return isTouchInputDeviceEnabledNative(this.objPtr);
    }

    public boolean isVerticalVideoCenteringEnabled() {
        return isVerticalVideoCenteringEnabledNative(this.objPtr);
    }

    public void pause() {
        pauseNative(this.objPtr);
    }

    public boolean pinParticipant(Participant participant, boolean z) {
        return pinParticipantNative(this.objPtr, participant, z);
    }

    public boolean registerPipEventListener(IRegisterPipEventListener iRegisterPipEventListener) {
        this.RegisterPipEventListener = iRegisterPipEventListener;
        return registerPipEventListenerNative(this.objPtr);
    }

    public void resume() {
        resumeNative(this.objPtr);
    }

    public boolean setAllowContentMultiScreen(boolean z, int i) {
        return setAllowContentMultiScreenNative(this.objPtr, z, i);
    }

    public boolean setAllowPreviewMultiScreen(boolean z, int i) {
        return setAllowPreviewMultiScreenNative(this.objPtr, z, i);
    }

    public boolean setAnimationSpeed(int i) {
        return setAnimationSpeedNative(this.objPtr, i);
    }

    public boolean setBackgroundColor(byte b, byte b2, byte b3) {
        return setBackgroundColorNative(this.objPtr, b, b2, b3);
    }

    public void setBorderStyle(LocalRendererBorderStyle localRendererBorderStyle) {
        setBorderStyleNative(this.objPtr, localRendererBorderStyle);
    }

    public boolean setCropped(boolean z) {
        return setCroppedNative(this.objPtr, z);
    }

    public boolean setMaxCropping(int i) {
        return setMaxCroppingNative(this.objPtr, i);
    }

    public boolean setMaxStreams(int i) {
        return setMaxStreamsNative(this.objPtr, i);
    }

    public boolean setMaxStreamsMultiScreen(int i, int i2) {
        return setMaxStreamsMultiScreenNative(this.objPtr, i, i2);
    }

    public boolean setNumPreferred(int i) {
        return setNumPreferredNative(this.objPtr, i);
    }

    public boolean setParametersForHighDPIDevice(float f, float f2, boolean z) {
        return setParametersForHighDPIDeviceNative(this.objPtr, f, f2, z);
    }

    public boolean setPipPosition(LocalRendererPipPosition localRendererPipPosition, LocalRendererPipPosition localRendererPipPosition2, boolean z) {
        return setPipPositionNative(this.objPtr, localRendererPipPosition, localRendererPipPosition2, z);
    }

    public boolean setPixelDensity(float f) {
        return setPixelDensityNative(this.objPtr, f);
    }

    public boolean setPosition(int i, int i2, int i3, int i4) {
        return setPositionNative(this.objPtr, i, i2, i3, i4);
    }

    public boolean setPriorityMultiScreen(int i, int i2) {
        return setPriorityMultiScreenNative(this.objPtr, i, i2);
    }

    public boolean setRemoteWindowSharePinMode(boolean z) {
        return setRemoteWindowSharePinModeNative(this.objPtr, z);
    }

    public boolean setTilesBackgroundColor(byte b, byte b2, byte b3) {
        return setTilesBackgroundColorNative(this.objPtr, b, b2, b3);
    }

    public boolean setViewingDistance(float f) {
        return setViewingDistanceNative(this.objPtr, f);
    }

    public boolean showAudioMeters(boolean z) {
        return showAudioMetersNative(this.objPtr, z);
    }

    public boolean showDebugStats(boolean z) {
        return showDebugStatsNative(this.objPtr, z);
    }

    public boolean showLabel(boolean z) {
        return showLabelNative(this.objPtr, z);
    }

    public boolean unregisterPipEventListener() {
        return unregisterPipEventListenerNative(this.objPtr);
    }
}
