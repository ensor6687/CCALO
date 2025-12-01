package com.vidyo.lmi.audio;

import com.adobe.phonegap.push.PushConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioRoute.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J)\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\b\u0010\u001f\u001a\u00020\u000fH\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000b¨\u0006 "}, d2 = {"Lcom/vidyo/lmi/audio/AudioRoute;", "", "type", "Lcom/vidyo/lmi/audio/AudioRouteType;", "inputDevice", "Lcom/vidyo/lmi/audio/AudioDevice;", "outputDevice", "(Lcom/vidyo/lmi/audio/AudioRouteType;Lcom/vidyo/lmi/audio/AudioDevice;Lcom/vidyo/lmi/audio/AudioDevice;)V", PushConstants.CHANNEL_ID, "", "getId", "()I", "getInputDevice", "()Lcom/vidyo/lmi/audio/AudioDevice;", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "getName", "()Ljava/lang/String;", "getOutputDevice", "getType", "()Lcom/vidyo/lmi/audio/AudioRouteType;", "typeJniValue", "getTypeJniValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final /* data */ class AudioRoute {
    private final int id;
    private final AudioDevice inputDevice;
    private final String name;
    private final AudioDevice outputDevice;
    private final AudioRouteType type;
    private final int typeJniValue;

    public static /* synthetic */ AudioRoute copy$default(AudioRoute audioRoute, AudioRouteType audioRouteType, AudioDevice audioDevice, AudioDevice audioDevice2, int i, Object obj) {
        if ((i & 1) != 0) {
            audioRouteType = audioRoute.type;
        }
        if ((i & 2) != 0) {
            audioDevice = audioRoute.inputDevice;
        }
        if ((i & 4) != 0) {
            audioDevice2 = audioRoute.outputDevice;
        }
        return audioRoute.copy(audioRouteType, audioDevice, audioDevice2);
    }

    /* renamed from: component1, reason: from getter */
    public final AudioRouteType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final AudioDevice getInputDevice() {
        return this.inputDevice;
    }

    /* renamed from: component3, reason: from getter */
    public final AudioDevice getOutputDevice() {
        return this.outputDevice;
    }

    public final AudioRoute copy(AudioRouteType type, AudioDevice inputDevice, AudioDevice outputDevice) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(outputDevice, "outputDevice");
        return new AudioRoute(type, inputDevice, outputDevice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioRoute)) {
            return false;
        }
        AudioRoute audioRoute = (AudioRoute) other;
        return this.type == audioRoute.type && Intrinsics.areEqual(this.inputDevice, audioRoute.inputDevice) && Intrinsics.areEqual(this.outputDevice, audioRoute.outputDevice);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        AudioDevice audioDevice = this.inputDevice;
        return ((iHashCode + (audioDevice == null ? 0 : audioDevice.hashCode())) * 31) + this.outputDevice.hashCode();
    }

    public AudioRoute(AudioRouteType type, AudioDevice audioDevice, AudioDevice outputDevice) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(outputDevice, "outputDevice");
        this.type = type;
        this.inputDevice = audioDevice;
        this.outputDevice = outputDevice;
        this.id = outputDevice.getId();
        this.name = outputDevice.getName();
        this.typeJniValue = type.getJniValue();
    }

    public final AudioRouteType getType() {
        return this.type;
    }

    public final AudioDevice getInputDevice() {
        return this.inputDevice;
    }

    public final AudioDevice getOutputDevice() {
        return this.outputDevice;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getTypeJniValue() {
        return this.typeJniValue;
    }

    public String toString() {
        return "AudioRoute(id=" + this.id + ", type=" + this.type + ", name='" + this.name + "')";
    }
}
