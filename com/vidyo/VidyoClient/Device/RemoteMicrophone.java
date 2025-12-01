package com.vidyo.VidyoClient.Device;

import com.vidyo.VidyoClient.Device.Device;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class RemoteMicrophone {
    private long objPtr;
    public String id = "";
    public String name = "";
    public Device.DeviceAudioSignalType signalType = Device.DeviceAudioSignalType.values()[0];

    public enum RemoteMicrophoneMode {
        VIDYO_REMOTEMICROPHONEMODE_Dynamic,
        VIDYO_REMOTEMICROPHONEMODE_Static
    }

    private native boolean addToLocalSpeakerNative(long j, LocalSpeaker localSpeaker, RemoteMicrophoneMode remoteMicrophoneMode);

    private native long constructCopyNative(long j);

    private native void destructNative(long j);

    private native String getIdNative(long j);

    private native String getNameNative(long j);

    private native Device.DeviceAudioSignalType getSignalTypeNative(long j);

    private native boolean removeFromLocalSpeakerNative(long j, LocalSpeaker localSpeaker);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public RemoteMicrophone(long j) {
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

    public boolean addToLocalSpeaker(LocalSpeaker localSpeaker, RemoteMicrophoneMode remoteMicrophoneMode) {
        return addToLocalSpeakerNative(this.objPtr, localSpeaker, remoteMicrophoneMode);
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

    public boolean removeFromLocalSpeaker(LocalSpeaker localSpeaker) {
        return removeFromLocalSpeakerNative(this.objPtr, localSpeaker);
    }
}
