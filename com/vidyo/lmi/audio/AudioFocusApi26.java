package com.vidyo.lmi.audio;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vidyo.lmi.audio.AudioFocusApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioFocus.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/vidyo/lmi/audio/AudioFocusApi26;", "Lcom/vidyo/lmi/audio/AudioFocusApi;", "manager", "Landroid/media/AudioManager;", "(Landroid/media/AudioManager;)V", "request", "Lcom/vidyo/lmi/audio/AudioFocusApi$RequestLock;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
final class AudioFocusApi26 implements AudioFocusApi {
    private final AudioManager manager;

    public AudioFocusApi26(AudioManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
    }

    @Override // com.vidyo.lmi.audio.AudioFocusApi
    public AudioFocusApi.RequestLock request(AudioManager.OnAudioFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new AudioFocusApi.RequestLock(new AudioFocusRequest.Builder(1).setAcceptsDelayedFocusGain(true).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setOnAudioFocusChangeListener(listener).build()) { // from class: com.vidyo.lmi.audio.AudioFocusApi26.request.1
            final /* synthetic */ AudioFocusRequest $request;
            private final int result;

            {
                this.$request = audioFocusRequest;
                this.result = AudioFocusApi26.this.manager.requestAudioFocus(audioFocusRequest);
            }

            @Override // com.vidyo.lmi.audio.AudioFocusApi.RequestLock
            public int getResult() {
                return this.result;
            }

            @Override // com.vidyo.lmi.audio.AudioFocusApi.RequestLock
            public int abandon() {
                return AudioFocusApi26.this.manager.abandonAudioFocusRequest(this.$request);
            }
        };
    }
}
