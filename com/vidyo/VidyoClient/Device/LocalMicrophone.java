package com.vidyo.VidyoClient.Device;

import com.vidyo.VidyoClient.Device.Device;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LocalMicrophone {
    public String id = "";
    public String name = "";
    private long objPtr;

    public enum VoiceProcessingMode {
        VIDYO_VOICEPROCESSINGMODE_Default,
        VIDYO_VOICEPROCESSINGMODE_Vidyo,
        VIDYO_VOICEPROCESSINGMODE_Platform
    }

    private native boolean addToLocalSpeakerNative(long j, LocalSpeaker localSpeaker);

    private native boolean addToRemoteSpeakerNative(long j, RemoteSpeaker remoteSpeaker);

    private native long constructCopyNative(long j);

    private native void destructNative(long j);

    private native boolean disableDebugRecordingNative(long j);

    private native boolean enableDebugRecordingNative(long j, String str);

    private native boolean getAutoGainNative(long j);

    private native float getBoostNative(long j);

    private native boolean getEchoCancellationNative(long j);

    private native String getIdNative(long j);

    private native String getNameNative(long j);

    private native Device.DeviceAudioSignalType getSignalTypeNative(long j);

    private native String getTypeNative(long j);

    private native boolean getVoiceProcessingNative(long j);

    private native int getVolumeNative(long j);

    private native void hideDebugDialogNative(long j);

    private native boolean isDebugRecordingEnabledNative(long j);

    private native boolean isPausedNative(long j);

    private native void pauseNative(long j);

    private native void playToneNative(long j, char c);

    private native boolean removeFromLocalSpeakerNative(long j, LocalSpeaker localSpeaker);

    private native boolean removeFromRemoteSpeakerNative(long j, RemoteSpeaker remoteSpeaker);

    private native boolean restartNative(long j);

    private native void resumeNative(long j);

    private native boolean setAutoGainNative(long j, boolean z);

    private native boolean setBoostNative(long j, float f);

    private native boolean setEchoCancellationNative(long j, LocalSpeaker localSpeaker, boolean z);

    private native boolean setSignalTypeNative(long j, Device.DeviceAudioSignalType deviceAudioSignalType);

    private native boolean setVoiceProcessingNative(long j, boolean z, VoiceProcessingMode voiceProcessingMode);

    private native void setVolumeNative(long j, int i);

    private native void showDebugDialogNative(long j);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public LocalMicrophone(long j) {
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

    public boolean addToLocalSpeaker(LocalSpeaker localSpeaker) {
        return addToLocalSpeakerNative(this.objPtr, localSpeaker);
    }

    public boolean addToRemoteSpeaker(RemoteSpeaker remoteSpeaker) {
        return addToRemoteSpeakerNative(this.objPtr, remoteSpeaker);
    }

    public boolean disableDebugRecording() {
        return disableDebugRecordingNative(this.objPtr);
    }

    public boolean enableDebugRecording(String str) {
        return enableDebugRecordingNative(this.objPtr, str);
    }

    public boolean getAutoGain() {
        return getAutoGainNative(this.objPtr);
    }

    public float getBoost() {
        return getBoostNative(this.objPtr);
    }

    public boolean getEchoCancellation() {
        return getEchoCancellationNative(this.objPtr);
    }

    public String getId() {
        return getIdNative(this.objPtr);
    }

    public String getName() {
        return getNameNative(this.objPtr);
    }

    public Device.DeviceAudioSignalType getSignalType() {
        return getSignalTypeNative(this.objPtr);
    }

    public String getType() {
        return getTypeNative(this.objPtr);
    }

    public boolean getVoiceProcessing() {
        return getVoiceProcessingNative(this.objPtr);
    }

    public int getVolume() {
        return getVolumeNative(this.objPtr);
    }

    public void hideDebugDialog() {
        hideDebugDialogNative(this.objPtr);
    }

    public boolean isDebugRecordingEnabled() {
        return isDebugRecordingEnabledNative(this.objPtr);
    }

    public boolean isPaused() {
        return isPausedNative(this.objPtr);
    }

    public void pause() {
        pauseNative(this.objPtr);
    }

    public void playTone(char c) {
        playToneNative(this.objPtr, c);
    }

    public boolean removeFromLocalSpeaker(LocalSpeaker localSpeaker) {
        return removeFromLocalSpeakerNative(this.objPtr, localSpeaker);
    }

    public boolean removeFromRemoteSpeaker(RemoteSpeaker remoteSpeaker) {
        return removeFromRemoteSpeakerNative(this.objPtr, remoteSpeaker);
    }

    public boolean restart() {
        return restartNative(this.objPtr);
    }

    public void resume() {
        resumeNative(this.objPtr);
    }

    public boolean setAutoGain(boolean z) {
        return setAutoGainNative(this.objPtr, z);
    }

    public boolean setBoost(float f) {
        return setBoostNative(this.objPtr, f);
    }

    public boolean setEchoCancellation(LocalSpeaker localSpeaker, boolean z) {
        return setEchoCancellationNative(this.objPtr, localSpeaker, z);
    }

    public boolean setSignalType(Device.DeviceAudioSignalType deviceAudioSignalType) {
        return setSignalTypeNative(this.objPtr, deviceAudioSignalType);
    }

    public boolean setVoiceProcessing(boolean z, VoiceProcessingMode voiceProcessingMode) {
        return setVoiceProcessingNative(this.objPtr, z, voiceProcessingMode);
    }

    public void setVolume(int i) {
        setVolumeNative(this.objPtr, i);
    }

    public void showDebugDialog() {
        showDebugDialogNative(this.objPtr);
    }
}
