package com.vidyo.lmi.audio;

import android.media.AudioDeviceInfo;
import com.adobe.phonegap.push.PushConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioDevice.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/vidyo/lmi/audio/AudioDevice;", "", PushConstants.CHANNEL_ID, "", "type", "Lcom/vidyo/lmi/audio/AudioDeviceType;", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "handle", "Landroid/media/AudioDeviceInfo;", "(ILcom/vidyo/lmi/audio/AudioDeviceType;Ljava/lang/String;Landroid/media/AudioDeviceInfo;)V", "getHandle", "()Landroid/media/AudioDeviceInfo;", "getId", "()I", "getName", "()Ljava/lang/String;", "getType", "()Lcom/vidyo/lmi/audio/AudioDeviceType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final /* data */ class AudioDevice {
    private final AudioDeviceInfo handle;
    private final int id;
    private final String name;
    private final AudioDeviceType type;

    public static /* synthetic */ AudioDevice copy$default(AudioDevice audioDevice, int i, AudioDeviceType audioDeviceType, String str, AudioDeviceInfo audioDeviceInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = audioDevice.id;
        }
        if ((i2 & 2) != 0) {
            audioDeviceType = audioDevice.type;
        }
        if ((i2 & 4) != 0) {
            str = audioDevice.name;
        }
        if ((i2 & 8) != 0) {
            audioDeviceInfo = audioDevice.handle;
        }
        return audioDevice.copy(i, audioDeviceType, str, audioDeviceInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final AudioDeviceType getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final AudioDeviceInfo getHandle() {
        return this.handle;
    }

    public final AudioDevice copy(int id, AudioDeviceType type, String name, AudioDeviceInfo handle) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        return new AudioDevice(id, type, name, handle);
    }

    public AudioDevice(int i, AudioDeviceType type, String name, AudioDeviceInfo audioDeviceInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.type = type;
        this.name = name;
        this.handle = audioDeviceInfo;
    }

    public final int getId() {
        return this.id;
    }

    public final AudioDeviceType getType() {
        return this.type;
    }

    public final String getName() {
        return this.name;
    }

    public final AudioDeviceInfo getHandle() {
        return this.handle;
    }

    public int hashCode() {
        return this.id;
    }

    public boolean equals(Object other) {
        return (other instanceof AudioDevice) && ((AudioDevice) other).id == this.id;
    }

    public String toString() {
        return "AudioDevice(id=" + this.id + ", type=" + this.type + ", name='" + this.name + "')";
    }
}
