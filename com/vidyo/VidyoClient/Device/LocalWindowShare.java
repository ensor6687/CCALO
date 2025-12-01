package com.vidyo.VidyoClient.Device;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LocalWindowShare {
    private IGetApplicationIconFrameDataUriAsync GetApplicationIconFrameDataUriAsync;
    private IGetCapabilities GetCapabilities;
    private IGetPreviewFrameDataUriAsync GetPreviewFrameDataUriAsync;
    public String applicationName = "";
    public String id = "";
    public String name = "";
    private long objPtr;

    public interface IGetApplicationIconFrameDataUriAsync {
        void onApplicationIconDataUriComplete(String str);
    }

    public interface IGetCapabilities {
        void onGetCapabilities(int i, int i2, long j);
    }

    public interface IGetPreviewFrameDataUriAsync {
        void onPreviewDataUriComplete(String str, LocalWindowShareState localWindowShareState);
    }

    public enum LocalWindowShareState {
        VIDYO_LOCALWINDOWSHARESTATE_Ok,
        VIDYO_LOCALWINDOWSHARESTATE_NotVisible,
        VIDYO_LOCALWINDOWSHARESTATE_Minimized,
        VIDYO_LOCALWINDOWSHARESTATE_Closed,
        VIDYO_LOCALWINDOWSHARESTATE_MiscError
    }

    private native long addToLocalRendererNative(long j, LocalRenderer localRenderer);

    private native boolean addToRemoteRendererNative(long j, RemoteRenderer remoteRenderer);

    private native boolean clearConstraintsNative(long j);

    private native long constructCopyNative(long j);

    private native void destructNative(long j);

    private native boolean getApplicationIconFrameDataUriAsyncNative(long j, long j2, long j3);

    private native String getApplicationNameNative(long j);

    private native boolean getCapabilitiesNative(long j);

    private native String getIdNative(long j);

    private native String getNameNative(long j);

    private native boolean getPreviewFrameDataUriAsyncNative(long j, long j2, long j3);

    private native String getPreviewLabelNative(long j);

    private native int getProcessIdNative(long j);

    private native String getProcessNameNative(long j);

    private native String getUpdatedNameNative(long j);

    private native LocalWindowShareState getWindowStateNative(long j);

    private native boolean isApplicationNameSetNative(long j);

    private native boolean isNameSetNative(long j);

    private native boolean removeFromLocalRendererNative(long j, LocalRenderer localRenderer);

    private native boolean removeFromRemoteRendererNative(long j, RemoteRenderer remoteRenderer);

    private native boolean setBoundsConstraintsNative(long j, long j2, long j3, int i, int i2, int i3, int i4);

    private native boolean setCapabilityNative(long j, long j2, boolean z, boolean z2);

    private native boolean setCaptureIntervalNative(long j, long j2);

    private native boolean setCursorVisibilityNative(long j, boolean z);

    private native boolean setDiscreteConstraintsNative(long j, long j2, long j3, int i, int i2, float f);

    private native boolean setFrameIntervalNative(long j, long j2);

    private native boolean setLowLatencyProfileNative(long j, boolean z);

    private native boolean setMaxConstraintsNative(long j, int i, int i2, long j2);

    private native boolean setMinFrameIntervalNative(long j, long j2);

    private native boolean setPositionInLocalRendererNative(long j, LocalRenderer localRenderer, int i, int i2, int i3, int i4, long j2);

    private native boolean setPreviewLabelNative(long j, String str);

    private native boolean setRedactOccludedAreasNative(long j, boolean z);

    private native boolean setScaleFactorNative(long j, float f);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public LocalWindowShare(long j) {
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

    private void onApplicationIconDataUriComplete(String str) {
        IGetApplicationIconFrameDataUriAsync iGetApplicationIconFrameDataUriAsync = this.GetApplicationIconFrameDataUriAsync;
        if (iGetApplicationIconFrameDataUriAsync != null) {
            iGetApplicationIconFrameDataUriAsync.onApplicationIconDataUriComplete(str);
        }
    }

    private void onGetCapabilities(int i, int i2, long j) {
        IGetCapabilities iGetCapabilities = this.GetCapabilities;
        if (iGetCapabilities != null) {
            iGetCapabilities.onGetCapabilities(i, i2, j);
        }
    }

    private void onPreviewDataUriComplete(String str, LocalWindowShareState localWindowShareState) {
        IGetPreviewFrameDataUriAsync iGetPreviewFrameDataUriAsync = this.GetPreviewFrameDataUriAsync;
        if (iGetPreviewFrameDataUriAsync != null) {
            iGetPreviewFrameDataUriAsync.onPreviewDataUriComplete(str, localWindowShareState);
        }
    }

    public long addToLocalRenderer(LocalRenderer localRenderer) {
        return addToLocalRendererNative(this.objPtr, localRenderer);
    }

    public boolean addToRemoteRenderer(RemoteRenderer remoteRenderer) {
        return addToRemoteRendererNative(this.objPtr, remoteRenderer);
    }

    public boolean clearConstraints() {
        return clearConstraintsNative(this.objPtr);
    }

    public boolean getApplicationIconFrameDataUriAsync(long j, long j2, IGetApplicationIconFrameDataUriAsync iGetApplicationIconFrameDataUriAsync) {
        this.GetApplicationIconFrameDataUriAsync = iGetApplicationIconFrameDataUriAsync;
        return getApplicationIconFrameDataUriAsyncNative(this.objPtr, j, j2);
    }

    public String getApplicationName() {
        return getApplicationNameNative(this.objPtr);
    }

    public boolean getCapabilities(IGetCapabilities iGetCapabilities) {
        this.GetCapabilities = iGetCapabilities;
        return getCapabilitiesNative(this.objPtr);
    }

    public String getId() {
        return getIdNative(this.objPtr);
    }

    public String getName() {
        return getNameNative(this.objPtr);
    }

    public boolean getPreviewFrameDataUriAsync(long j, long j2, IGetPreviewFrameDataUriAsync iGetPreviewFrameDataUriAsync) {
        this.GetPreviewFrameDataUriAsync = iGetPreviewFrameDataUriAsync;
        return getPreviewFrameDataUriAsyncNative(this.objPtr, j, j2);
    }

    public String getPreviewLabel() {
        return getPreviewLabelNative(this.objPtr);
    }

    public int getProcessId() {
        return getProcessIdNative(this.objPtr);
    }

    public String getProcessName() {
        return getProcessNameNative(this.objPtr);
    }

    public String getUpdatedName() {
        return getUpdatedNameNative(this.objPtr);
    }

    public LocalWindowShareState getWindowState() {
        return getWindowStateNative(this.objPtr);
    }

    public boolean isApplicationNameSet() {
        return isApplicationNameSetNative(this.objPtr);
    }

    public boolean isNameSet() {
        return isNameSetNative(this.objPtr);
    }

    public boolean removeFromLocalRenderer(LocalRenderer localRenderer) {
        return removeFromLocalRendererNative(this.objPtr, localRenderer);
    }

    public boolean removeFromRemoteRenderer(RemoteRenderer remoteRenderer) {
        return removeFromRemoteRendererNative(this.objPtr, remoteRenderer);
    }

    public boolean setBoundsConstraints(long j, long j2, int i, int i2, int i3, int i4) {
        return setBoundsConstraintsNative(this.objPtr, j, j2, i, i2, i3, i4);
    }

    public boolean setCapability(long j, boolean z, boolean z2) {
        return setCapabilityNative(this.objPtr, j, z, z2);
    }

    public boolean setCaptureInterval(long j) {
        return setCaptureIntervalNative(this.objPtr, j);
    }

    public boolean setCursorVisibility(boolean z) {
        return setCursorVisibilityNative(this.objPtr, z);
    }

    public boolean setDiscreteConstraints(long j, long j2, int i, int i2, float f) {
        return setDiscreteConstraintsNative(this.objPtr, j, j2, i, i2, f);
    }

    public boolean setFrameInterval(long j) {
        return setFrameIntervalNative(this.objPtr, j);
    }

    public boolean setLowLatencyProfile(boolean z) {
        return setLowLatencyProfileNative(this.objPtr, z);
    }

    public boolean setMaxConstraints(int i, int i2, long j) {
        return setMaxConstraintsNative(this.objPtr, i, i2, j);
    }

    public boolean setMinFrameInterval(long j) {
        return setMinFrameIntervalNative(this.objPtr, j);
    }

    public boolean setPositionInLocalRenderer(LocalRenderer localRenderer, int i, int i2, int i3, int i4, long j) {
        return setPositionInLocalRendererNative(this.objPtr, localRenderer, i, i2, i3, i4, j);
    }

    public boolean setPreviewLabel(String str) {
        return setPreviewLabelNative(this.objPtr, str);
    }

    public boolean setRedactOccludedAreas(boolean z) {
        return setRedactOccludedAreasNative(this.objPtr, z);
    }

    public boolean setScaleFactor(float f) {
        return setScaleFactorNative(this.objPtr, f);
    }
}
