package com.vidyo.lmi.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.Loggable;
import com.vidyo.lmi.LoggerKt;
import com.vidyo.lmi.Scheduler;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;

/* compiled from: AudioOutputStream.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0006\u0010\u0014\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/vidyo/lmi/audio/AudioOutputStream;", "", "context", "Landroid/content/Context;", "sampleRate", "", "stereo", "", "(Landroid/content/Context;IZ)V", "central", "Lcom/vidyo/lmi/audio/AudioCentral;", "handle", "Landroid/media/AudioTrack;", "released", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", "onAudioRouteChanged", "", "route", "Lcom/vidyo/lmi/audio/AudioRoute;", "release", "start", "write", "buffer", "Ljava/nio/ByteBuffer;", "Companion", "RoutingListener", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class AudioOutputStream {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AudioCentral central;
    private final AudioTrack handle;
    private final AtomicBoolean released;
    private final AtomicBoolean started;

    public AudioOutputStream(Context context, int i, boolean z) throws UnsupportedOperationException {
        Intrinsics.checkNotNullParameter(context, "context");
        this.started = new AtomicBoolean(false);
        this.released = new AtomicBoolean(false);
        AudioCentral audioCentralObtain = AudioCentralManager.INSTANCE.obtain(context, this);
        this.central = audioCentralObtain;
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(4).setSampleRate(i).setChannelMask(z ? 12 : 4).build();
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        if (Build.VERSION.SDK_INT <= 33) {
            builder.setFlags(1);
        }
        AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(builder.setUsage(2).setContentType(1).build()).setTransferMode(1).setAudioFormat(audioFormatBuild).setBufferSizeInBytes(AudioTrack.getMinBufferSize(audioFormatBuild.getSampleRate(), audioFormatBuild.getChannelMask(), audioFormatBuild.getEncoding())).build();
        Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "Builder()\n            .s…ize)\n            .build()");
        this.handle = audioTrackBuild;
        audioTrackBuild.addOnRoutingChangedListener((AudioTrack.OnRoutingChangedListener) new RoutingListener(), (Handler) null);
        audioCentralObtain.getAudioFocus().lock(this, new Function1<Boolean, Unit>() { // from class: com.vidyo.lmi.audio.AudioOutputStream.1
            public final void invoke(boolean z2) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }
        });
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": created");
    }

    /* compiled from: AudioOutputStream.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/vidyo/lmi/audio/AudioOutputStream$Companion;", "Lcom/vidyo/lmi/Loggable$Tag;", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion extends Loggable.Tag {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super("AudioOutputStream");
        }
    }

    public final void release() {
        if (this.released.compareAndSet(false, true)) {
            LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": release");
            this.handle.release();
            this.central.getAudioFocus().unlock(this);
            this.central.unregisterAudioRouteListener(this);
            AudioCentralManager.INSTANCE.release(this);
        }
    }

    public final void start() throws IllegalStateException {
        if (this.started.compareAndSet(false, true)) {
            LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": start");
            this.handle.play();
            this.central.registerAudioRouteListener(this, new AnonymousClass2(this));
            Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.AudioOutputStream$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AudioOutputStream.start$lambda$3(this.f$0);
                }
            });
        }
    }

    /* compiled from: AudioOutputStream.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.vidyo.lmi.audio.AudioOutputStream$start$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<AudioRoute, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, AudioOutputStream.class, "onAudioRouteChanged", "onAudioRouteChanged(Lcom/vidyo/lmi/audio/AudioRoute;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AudioRoute audioRoute) {
            invoke2(audioRoute);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(AudioRoute audioRoute) {
            ((AudioOutputStream) this.receiver).onAudioRouteChanged(audioRoute);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$3(AudioOutputStream this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onAudioRouteChanged(this$0.central.getCurrentAudioRoute());
    }

    public final void write(ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        try {
            if (this.started.get() && !this.released.get()) {
                int iWrite = this.handle.write(buffer, buffer.capacity(), 0);
                if (iWrite < 0) {
                    LoggerKt.printLogMessage(LogLevel.Error, INSTANCE.getLogTag() + ": " + ("write: state = " + this.handle.getState() + ", result = " + iWrite));
                }
            } else {
                LoggerKt.printLogMessage(LogLevel.Warning, INSTANCE.getLogTag() + ": read: invalid state");
            }
        } catch (Throwable th) {
            Companion companion = INSTANCE;
            LoggerKt.printLogMessage(LogLevel.Error, companion.getLogTag() + ": write: unexpected exception\n" + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAudioRouteChanged(AudioRoute route) {
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("onAudioRouteChanged: route = " + route));
        this.handle.setPreferredDevice(null);
    }

    /* compiled from: AudioOutputStream.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/vidyo/lmi/audio/AudioOutputStream$RoutingListener;", "Landroid/media/AudioTrack$OnRoutingChangedListener;", "(Lcom/vidyo/lmi/audio/AudioOutputStream;)V", "onRoutingChanged", "", "audioTrack", "Landroid/media/AudioTrack;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class RoutingListener implements AudioTrack.OnRoutingChangedListener {
        public RoutingListener() {
        }

        @Override // android.media.AudioTrack.OnRoutingChangedListener
        public void onRoutingChanged(AudioTrack audioTrack) {
            AudioDeviceInfo routedDevice = AudioOutputStream.this.handle.getRoutedDevice();
            LoggerKt.printLogMessage(LogLevel.Debug, AudioOutputStream.INSTANCE.getLogTag() + ": " + ("onRoutingChanged: device = " + (routedDevice != null ? Integer.valueOf(routedDevice.getId()) : null)));
        }
    }
}
