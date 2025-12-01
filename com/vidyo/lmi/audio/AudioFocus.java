package com.vidyo.lmi.audio;

import android.media.AudioManager;
import com.nimbusds.jose.HeaderParameterNames;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.Loggable;
import com.vidyo.lmi.LoggerKt;
import com.vidyo.lmi.Scheduler;
import com.vidyo.lmi.audio.AudioFocusApi;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AudioFocus.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\"\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005J\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0001R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\u000b\u001a6\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\fj\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005`\rX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/vidyo/lmi/audio/AudioFocus;", "", "manager", "Landroid/media/AudioManager;", "onFocusChanged", "Lkotlin/Function1;", "", "", "(Landroid/media/AudioManager;Lkotlin/jvm/functions/Function1;)V", "api", "Lcom/vidyo/lmi/audio/AudioFocusApi;", "callbacks", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "value", "hasFocus", "getHasFocus", "()Z", "setHasFocus", "(Z)V", "lock", "Lcom/vidyo/lmi/audio/AudioFocusApi$RequestLock;", "requested", "getRequested", "setRequested", HeaderParameterNames.AUTHENTICATION_TAG, "block", "unlock", "Companion", "OnAudioFocusChangeListener", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class AudioFocus {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AudioFocusApi api;
    private final HashMap<Object, Function1<Boolean, Unit>> callbacks;
    private boolean hasFocus;
    private AudioFocusApi.RequestLock lock;
    private final Function1<Boolean, Unit> onFocusChanged;
    private boolean requested;

    /* compiled from: AudioFocus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/vidyo/lmi/audio/AudioFocus$Companion;", "Lcom/vidyo/lmi/Loggable$Tag;", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion extends Loggable.Tag {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super("AudioFocus");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioFocus(AudioManager manager, Function1<? super Boolean, Unit> onFocusChanged) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(onFocusChanged, "onFocusChanged");
        this.onFocusChanged = onFocusChanged;
        this.lock = AudioFocusAlwaysDisabled.INSTANCE.getLock();
        this.callbacks = new HashMap<>();
        this.api = new AudioFocusApi26(manager);
    }

    public final boolean getRequested() {
        return this.requested;
    }

    private final void setRequested(boolean z) {
        if (this.requested == z) {
            return;
        }
        this.requested = z;
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("requested = " + z));
    }

    public final boolean getHasFocus() {
        return this.hasFocus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHasFocus(final boolean z) {
        if (this.hasFocus == z) {
            return;
        }
        this.hasFocus = z;
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("hasFocus = " + z));
        Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.AudioFocus$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AudioFocus._set_hasFocus_$lambda$3(this.f$0, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_hasFocus_$lambda$3(AudioFocus this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onFocusChanged.invoke(Boolean.valueOf(z));
        Collection<Function1<Boolean, Unit>> collectionValues = this$0.callbacks.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "callbacks.values");
        Iterator it2 = CollectionsKt.toList(collectionValues).iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(Boolean.valueOf(z));
        }
    }

    public final void lock(Object tag, Function1<? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this.callbacks) {
            if (this.callbacks.isEmpty()) {
                this.lock = this.api.request(new OnAudioFocusChangeListener());
                LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("request: result = " + this.lock.getResult()));
                setRequested(true);
                int result = this.lock.getResult();
                setHasFocus(result != 0 && result == 1);
            }
            this.callbacks.put(tag, block);
            block.invoke(Boolean.valueOf(this.hasFocus));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void unlock(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        synchronized (this.callbacks) {
            if (this.callbacks.remove(tag) != null && this.callbacks.isEmpty()) {
                int iAbandon = this.lock.abandon();
                LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("abandon: result = " + iAbandon));
                this.lock = AudioFocusAlwaysDisabled.INSTANCE.getLock();
                setRequested(false);
                setHasFocus(false);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* compiled from: AudioFocus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/vidyo/lmi/audio/AudioFocus$OnAudioFocusChangeListener;", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "(Lcom/vidyo/lmi/audio/AudioFocus;)V", "onAudioFocusChange", "", "focusChange", "", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class OnAudioFocusChangeListener implements AudioManager.OnAudioFocusChangeListener {
        public OnAudioFocusChangeListener() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            LoggerKt.printLogMessage(LogLevel.Debug, AudioFocus.INSTANCE.getLogTag() + ": " + ("onAudioFocusChange: focusChange = " + focusChange));
            AudioFocus audioFocus = AudioFocus.this;
            boolean z = false;
            if (focusChange != -3 && focusChange != -2 && focusChange != -1 && focusChange == 1) {
                z = true;
            }
            audioFocus.setHasFocus(z);
        }
    }
}
