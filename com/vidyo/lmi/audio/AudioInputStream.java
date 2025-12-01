package com.vidyo.lmi.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.Loggable;
import com.vidyo.lmi.LoggerKt;
import com.vidyo.lmi.Scheduler;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* compiled from: AudioInputStream.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 #2\u00020\u0001:\u0002#$B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001aJ\u0006\u0010!\u001a\u00020\u001aJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0003R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/vidyo/lmi/audio/AudioInputStream;", "", "context", "Landroid/content/Context;", "sampleRate", "", "stereo", "", "enableAEC", "enableAGC", "enableNS", "(Landroid/content/Context;IZZZZ)V", "acousticEchoCanceler", "Landroid/media/audiofx/AcousticEchoCanceler;", "automaticGainControl", "Landroid/media/audiofx/AutomaticGainControl;", "central", "Lcom/vidyo/lmi/audio/AudioCentral;", "handle", "Landroid/media/AudioRecord;", "noiseSuppressor", "Landroid/media/audiofx/NoiseSuppressor;", "released", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", "onAudioRouteChanged", "", "route", "Lcom/vidyo/lmi/audio/AudioRoute;", "read", "buffer", "Ljava/nio/ByteBuffer;", "release", "start", "tryCreate", "Companion", "RoutingListener", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class AudioInputStream {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AcousticEchoCanceler acousticEchoCanceler;
    private AutomaticGainControl automaticGainControl;
    private final AudioCentral central;
    private final boolean enableAEC;
    private final boolean enableAGC;
    private final boolean enableNS;
    private final AudioRecord handle;
    private NoiseSuppressor noiseSuppressor;
    private final AtomicBoolean released;
    private final int sampleRate;
    private final AtomicBoolean started;
    private final boolean stereo;

    public AudioInputStream(Context context, int i, boolean z, boolean z2, boolean z3, boolean z4) throws Exception {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        this.stereo = z;
        this.enableAEC = z2;
        this.enableAGC = z3;
        this.enableNS = z4;
        this.started = new AtomicBoolean(false);
        this.released = new AtomicBoolean(false);
        this.central = AudioCentralManager.INSTANCE.obtain(context, this);
        List listMutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(i), 32000, 16000, 48000, 44100, 24000, 8000);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (StringsKt.startsWith$default(MODEL, "SM-T865", false, 2, (Object) null)) {
            CollectionsKt.removeAll(listMutableListOf, (Function1) new Function1<Integer, Boolean>() { // from class: com.vidyo.lmi.audio.AudioInputStream.1
                public final Boolean invoke(int i2) {
                    return Boolean.valueOf(i2 == 32000);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                    return invoke(num.intValue());
                }
            });
        }
        if (context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            LoggerKt.printLogMessage(LogLevel.Error, INSTANCE.getLogTag() + ": init: RECORD_AUDIO is not granted");
            throw new Exception("RECORD_AUDIO is not granted");
        }
        Iterator it2 = SequencesKt.map(CollectionsKt.asSequence(listMutableListOf), new Function1<Integer, Pair<? extends AudioRecord, ? extends Integer>>() { // from class: com.vidyo.lmi.audio.AudioInputStream$result$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends AudioRecord, ? extends Integer> invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Pair<AudioRecord, Integer> invoke(int i2) {
                Object objM483constructorimpl;
                AudioInputStream audioInputStream = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM483constructorimpl = Result.m483constructorimpl(audioInputStream.tryCreate(i2));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM483constructorimpl = Result.m483constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m489isFailureimpl(objM483constructorimpl)) {
                    objM483constructorimpl = null;
                }
                return TuplesKt.to(objM483constructorimpl, Integer.valueOf(i2));
            }
        }).iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((Pair) next).getFirst() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair pair = (Pair) next;
        AudioRecord audioRecord = pair != null ? (AudioRecord) pair.getFirst() : null;
        Integer num = pair != null ? (Integer) pair.getSecond() : null;
        if (audioRecord == null || num == null) {
            throw new Exception("failed to crate input stream");
        }
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": created");
        this.handle = audioRecord;
        this.sampleRate = num.intValue();
    }

    /* compiled from: AudioInputStream.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/vidyo/lmi/audio/AudioInputStream$Companion;", "Lcom/vidyo/lmi/Loggable$Tag;", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion extends Loggable.Tag {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super("AudioInputStream");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioRecord tryCreate(int sampleRate) throws UnsupportedOperationException {
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(4).setSampleRate(sampleRate).setChannelMask(this.stereo ? 12 : 16).build();
        AudioRecord audioRecordBuild = new AudioRecord.Builder().setAudioFormat(audioFormatBuild).setAudioSource(7).setBufferSizeInBytes(AudioRecord.getMinBufferSize(audioFormatBuild.getSampleRate(), audioFormatBuild.getChannelMask(), audioFormatBuild.getEncoding())).build();
        if (this.enableNS && NoiseSuppressor.isAvailable()) {
            this.noiseSuppressor = NoiseSuppressor.create(audioRecordBuild.getAudioSessionId());
        }
        if (this.enableAEC && AcousticEchoCanceler.isAvailable()) {
            this.acousticEchoCanceler = AcousticEchoCanceler.create(audioRecordBuild.getAudioSessionId());
        }
        if (this.enableAGC && AutomaticGainControl.isAvailable()) {
            this.automaticGainControl = AutomaticGainControl.create(audioRecordBuild.getAudioSessionId());
        }
        audioRecordBuild.addOnRoutingChangedListener((AudioRecord.OnRoutingChangedListener) new RoutingListener(), (Handler) null);
        this.central.getAudioFocus().lock(this, new Function1<Boolean, Unit>() { // from class: com.vidyo.lmi.audio.AudioInputStream.tryCreate.1
            public final void invoke(boolean z) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }
        });
        return audioRecordBuild;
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
            this.handle.startRecording();
            this.central.registerAudioRouteListener(this, new AnonymousClass2(this));
            Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.AudioInputStream$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AudioInputStream.start$lambda$5(this.f$0);
                }
            });
        }
    }

    /* compiled from: AudioInputStream.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.vidyo.lmi.audio.AudioInputStream$start$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<AudioRoute, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, AudioInputStream.class, "onAudioRouteChanged", "onAudioRouteChanged(Lcom/vidyo/lmi/audio/AudioRoute;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AudioRoute audioRoute) {
            invoke2(audioRoute);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(AudioRoute audioRoute) {
            ((AudioInputStream) this.receiver).onAudioRouteChanged(audioRoute);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$5(AudioInputStream this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onAudioRouteChanged(this$0.central.getCurrentAudioRoute());
    }

    public final int read(ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i = -1;
        try {
            if (this.started.get() && !this.released.get()) {
                buffer.position(0);
                i = this.handle.read(buffer, buffer.capacity(), 0);
                if (i <= 0) {
                    LoggerKt.printLogMessage(LogLevel.Error, INSTANCE.getLogTag() + ": " + ("read: state = " + this.handle.getState() + ", result = " + i));
                }
            } else {
                LoggerKt.printLogMessage(LogLevel.Warning, INSTANCE.getLogTag() + ": read: invalid state");
            }
        } catch (Throwable th) {
            Companion companion = INSTANCE;
            LoggerKt.printLogMessage(LogLevel.Error, companion.getLogTag() + ": read: unexpected exception\n" + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th));
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAudioRouteChanged(AudioRoute route) {
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("onAudioRouteChanged: route = " + route));
        this.handle.setPreferredDevice(null);
    }

    /* compiled from: AudioInputStream.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/vidyo/lmi/audio/AudioInputStream$RoutingListener;", "Landroid/media/AudioRecord$OnRoutingChangedListener;", "(Lcom/vidyo/lmi/audio/AudioInputStream;)V", "onRoutingChanged", "", "audioRecord", "Landroid/media/AudioRecord;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class RoutingListener implements AudioRecord.OnRoutingChangedListener {
        public RoutingListener() {
        }

        @Override // android.media.AudioRecord.OnRoutingChangedListener
        public void onRoutingChanged(AudioRecord audioRecord) {
            AudioDeviceInfo routedDevice = AudioInputStream.this.handle.getRoutedDevice();
            LoggerKt.printLogMessage(LogLevel.Debug, AudioInputStream.INSTANCE.getLogTag() + ": " + ("onRoutingChanged: device = " + (routedDevice != null ? Integer.valueOf(routedDevice.getId()) : null)));
        }
    }
}
