package com.vidyo.VidyoClient.Device;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LocalSpeaker {
    public String id = "";
    public String name = "";
    private long objPtr;

    public enum LocalSpeakerStreamType {
        VIDYO_LOCALSPEAKERSTREAMTYPE_Voice,
        VIDYO_LOCALSPEAKERSTREAMTYPE_System,
        VIDYO_LOCALSPEAKERSTREAMTYPE_Ring,
        VIDYO_LOCALSPEAKERSTREAMTYPE_Media,
        VIDYO_LOCALSPEAKERSTREAMTYPE_Alarm,
        VIDYO_LOCALSPEAKERSTREAMTYPE_Notification
    }

    private native long constructCopyNative(long j);

    private native void destructNative(long j);

    private native boolean disableDebugRecordingsNative(long j);

    private native boolean enableDebugRecordingsNative(long j, String str);

    private native String getIdNative(long j);

    private native String getNameNative(long j);

    private native LocalSpeakerStreamType getStreamTypeNative(long j);

    private native String getTypeNative(long j);

    private native int getVolumeNative(long j);

    private native boolean isPausedNative(long j);

    private native void pauseNative(long j);

    private native boolean playSoundNative(long j, AudioFrame audioFrame, boolean z);

    private native void playToneNative(long j, char c);

    private native void resumeNative(long j);

    private native boolean setStreamTypeNative(long j, LocalSpeakerStreamType localSpeakerStreamType);

    private native void setVolumeNative(long j, int i);

    private native void stopSoundNative(long j);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public LocalSpeaker(long j) {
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

    public boolean disableDebugRecordings() {
        return disableDebugRecordingsNative(this.objPtr);
    }

    public boolean enableDebugRecordings(String str) {
        return enableDebugRecordingsNative(this.objPtr, str);
    }

    public String getId() {
        return getIdNative(this.objPtr);
    }

    public String getName() {
        return getNameNative(this.objPtr);
    }

    public LocalSpeakerStreamType getStreamType() {
        return getStreamTypeNative(this.objPtr);
    }

    public String getType() {
        return getTypeNative(this.objPtr);
    }

    public int getVolume() {
        return getVolumeNative(this.objPtr);
    }

    public boolean isPaused() {
        return isPausedNative(this.objPtr);
    }

    public void pause() {
        pauseNative(this.objPtr);
    }

    public boolean playSound(AudioFrame audioFrame, boolean z) {
        return playSoundNative(this.objPtr, audioFrame, z);
    }

    public void playTone(char c) {
        playToneNative(this.objPtr, c);
    }

    public void resume() {
        resumeNative(this.objPtr);
    }

    public boolean setStreamType(LocalSpeakerStreamType localSpeakerStreamType) {
        return setStreamTypeNative(this.objPtr, localSpeakerStreamType);
    }

    public void setVolume(int i) {
        setVolumeNative(this.objPtr, i);
    }

    public void stopSound() {
        stopSoundNative(this.objPtr);
    }
}
