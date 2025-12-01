package com.vidyo.lmi.audio;

import android.media.AudioManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vidyo.lmi.audio.AudioFocusApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioFocus.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/vidyo/lmi/audio/AudioFocusAlwaysDisabled;", "Lcom/vidyo/lmi/audio/AudioFocusApi;", "()V", "lock", "Lcom/vidyo/lmi/audio/AudioFocusApi$RequestLock;", "getLock", "()Lcom/vidyo/lmi/audio/AudioFocusApi$RequestLock;", "request", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
final class AudioFocusAlwaysDisabled implements AudioFocusApi {
    public static final AudioFocusAlwaysDisabled INSTANCE = new AudioFocusAlwaysDisabled();
    private static final AudioFocusApi.RequestLock lock = new AudioFocusApi.RequestLock() { // from class: com.vidyo.lmi.audio.AudioFocusAlwaysDisabled$lock$1
        private final int result;

        @Override // com.vidyo.lmi.audio.AudioFocusApi.RequestLock
        public int abandon() {
            return 0;
        }

        @Override // com.vidyo.lmi.audio.AudioFocusApi.RequestLock
        public int getResult() {
            return this.result;
        }
    };

    private AudioFocusAlwaysDisabled() {
    }

    public final AudioFocusApi.RequestLock getLock() {
        return lock;
    }

    @Override // com.vidyo.lmi.audio.AudioFocusApi
    public AudioFocusApi.RequestLock request(AudioManager.OnAudioFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return lock;
    }
}
