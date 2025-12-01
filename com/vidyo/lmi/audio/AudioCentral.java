package com.vidyo.lmi.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.SystemClock;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.Loggable;
import com.vidyo.lmi.LoggerKt;
import com.vidyo.lmi.Scheduler;
import com.vidyo.lmi.audio.bt.BtDeviceConnected;
import com.vidyo.lmi.audio.bt.BtDeviceName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.altbeacon.beacon.service.RangedBeacon;

/* compiled from: AudioCentral.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u0000 I2\u00020\u0001:\u0003HIJB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u000205H\u0002J\u001b\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u00010\u0010H\u0082 J\u0011\u00109\u001a\u00020\u00112\u0006\u00107\u001a\u00020*H\u0082 J$\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u00012\u0014\u0010<\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000fJ\u000e\u0010=\u001a\u00020\u00112\u0006\u00107\u001a\u00020*J\u000e\u0010>\u001a\u00020\u00112\u0006\u00107\u001a\u00020*J\u0006\u0010?\u001a\u00020\u0011J\u0010\u0010@\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010\u0010J\u000e\u0010B\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0001J\u000e\u0010C\u001a\u00020\u00112\u0006\u00107\u001a\u00020*J\u000e\u0010D\u001a\u00020\u00112\u0006\u00107\u001a\u00020*J\b\u0010E\u001a\u00020\u0011H\u0002J\b\u0010F\u001a\u00020\u0011H\u0002J\b\u0010G\u001a\u00020\u0011H\u0002R\u0012\u0010\u0005\u001a\u00060\u0006R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000RF\u0010\r\u001a:\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000f0\u000ej\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000f`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0019\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010#\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u0010@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010.\u001a\u00060/R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/vidyo/lmi/audio/AudioCentral;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "audioDeviceListener", "Lcom/vidyo/lmi/audio/AudioCentral$AudioDeviceListener;", "audioFocus", "Lcom/vidyo/lmi/audio/AudioFocus;", "getAudioFocus", "()Lcom/vidyo/lmi/audio/AudioFocus;", "audioManagerModeSet", "", "audioRouteListeners", "Ljava/util/HashMap;", "Lkotlin/Function1;", "Lcom/vidyo/lmi/audio/AudioRoute;", "", "Lkotlin/collections/HashMap;", "<set-?>", "", "availableAudioRoutes", "getAvailableAudioRoutes", "()[Lcom/vidyo/lmi/audio/AudioRoute;", "[Lcom/vidyo/lmi/audio/AudioRoute;", "bluetoothScoConnected", "bluetoothScoReconnectionCount", "", "bluetoothScoRequestedRoute", "bluetoothScoWasConnecting", "btDeviceConnected", "Lcom/vidyo/lmi/audio/bt/BtDeviceConnected;", "btDeviceName", "Lcom/vidyo/lmi/audio/bt/BtDeviceName;", "value", "currentAudioRoute", "getCurrentAudioRoute", "()Lcom/vidyo/lmi/audio/AudioRoute;", "setCurrentAudioRoute", "(Lcom/vidyo/lmi/audio/AudioRoute;)V", "devicesChangedListeners", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "manager", "Landroid/media/AudioManager;", "receiver", "Lcom/vidyo/lmi/audio/AudioCentral$Receiver;", "requestedAudioRoute", "scoLastConnectedTimestamp", "buildAudioDevice", "Lcom/vidyo/lmi/audio/AudioDevice;", "type", "Lcom/vidyo/lmi/audio/AudioDeviceType;", "onAudioRouteChanged", "userData", "audioRoute", "onDevicesChanged", "registerAudioRouteListener", "token", "block", "registerAudioRouteListenerNative", "registerDevicesChangedListenerNative", "release", "selectAudioRoute", "route", "unregisterAudioRouteListener", "unregisterAudioRouteListenerNative", "unregisterDevicesChangedListenerNative", "updateAudioManagerMode", "updateAudioRoute", "updateAvailableAudioRoutes", "AudioDeviceListener", "Companion", "Receiver", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class AudioCentral {
    private static final String BLUETOOTH_CONNECT = "android.permission.BLUETOOTH_CONNECT";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int SCO_CONNECTED_RETRY_RESET_THRESHOLD = 5000;
    private static final int SCO_RETRIES_COUNT = 3;
    private final AudioDeviceListener audioDeviceListener;
    private final AudioFocus audioFocus;
    private boolean audioManagerModeSet;
    private final HashMap<Object, Function1<AudioRoute, Unit>> audioRouteListeners;
    private AudioRoute[] availableAudioRoutes;
    private boolean bluetoothScoConnected;
    private int bluetoothScoReconnectionCount;
    private AudioRoute bluetoothScoRequestedRoute;
    private boolean bluetoothScoWasConnecting;
    private final BtDeviceConnected btDeviceConnected;
    private final BtDeviceName btDeviceName;
    private final Context context;
    private AudioRoute currentAudioRoute;
    private final ArrayList<Long> devicesChangedListeners;
    private final AudioManager manager;
    private final Receiver receiver;
    private AudioRoute requestedAudioRoute;
    private long scoLastConnectedTimestamp;

    /* JADX INFO: Access modifiers changed from: private */
    public final native void onAudioRouteChanged(long userData, AudioRoute audioRoute);

    private final native void onDevicesChanged(long userData);

    public AudioCentral(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Receiver receiver = new Receiver();
        this.receiver = receiver;
        AudioDeviceListener audioDeviceListener = new AudioDeviceListener();
        this.audioDeviceListener = audioDeviceListener;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.manager = audioManager;
        this.devicesChangedListeners = new ArrayList<>();
        this.audioRouteListeners = new HashMap<>();
        this.btDeviceName = new BtDeviceName(context, new Function0<Unit>() { // from class: com.vidyo.lmi.audio.AudioCentral$btDeviceName$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.updateAvailableAudioRoutes();
            }
        });
        this.btDeviceConnected = new BtDeviceConnected(context, new Function0<Unit>() { // from class: com.vidyo.lmi.audio.AudioCentral$btDeviceConnected$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.updateAvailableAudioRoutes();
            }
        });
        this.audioFocus = new AudioFocus(audioManager, new Function1<Boolean, Unit>() { // from class: com.vidyo.lmi.audio.AudioCentral$audioFocus$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                this.this$0.updateAudioRoute();
            }
        });
        this.availableAudioRoutes = new AudioRoute[0];
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": created");
        audioManager.registerAudioDeviceCallback(audioDeviceListener, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        Unit unit = Unit.INSTANCE;
        context.registerReceiver(receiver, intentFilter);
    }

    /* compiled from: AudioCentral.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/vidyo/lmi/audio/AudioCentral$Companion;", "Lcom/vidyo/lmi/Loggable$Tag;", "()V", "BLUETOOTH_CONNECT", "", "SCO_CONNECTED_RETRY_RESET_THRESHOLD", "", "SCO_RETRIES_COUNT", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion extends Loggable.Tag {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super("AudioCentral");
        }
    }

    public final AudioFocus getAudioFocus() {
        return this.audioFocus;
    }

    public final AudioRoute[] getAvailableAudioRoutes() {
        return this.availableAudioRoutes;
    }

    public final AudioRoute getCurrentAudioRoute() {
        return this.currentAudioRoute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentAudioRoute(final AudioRoute audioRoute) {
        Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.AudioCentral$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AudioCentral._set_currentAudioRoute_$lambda$1(this.f$0, audioRoute);
            }
        });
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("currentAudioRoute = " + audioRoute));
        this.currentAudioRoute = audioRoute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_currentAudioRoute_$lambda$1(AudioCentral this$0, AudioRoute audioRoute) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Collection<Function1<AudioRoute, Unit>> collectionValues = this$0.audioRouteListeners.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "audioRouteListeners.values");
        Iterator it2 = CollectionsKt.toList(collectionValues).iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(audioRoute);
        }
    }

    public final void release() {
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": released");
        this.context.unregisterReceiver(this.receiver);
        if (this.audioManagerModeSet) {
            this.audioManagerModeSet = false;
            this.manager.setMode(0);
        }
        this.btDeviceConnected.release();
        this.manager.unregisterAudioDeviceCallback(this.audioDeviceListener);
    }

    public final void registerDevicesChangedListenerNative(long userData) {
        this.devicesChangedListeners.add(Long.valueOf(userData));
    }

    public final void unregisterDevicesChangedListenerNative(long userData) {
        this.devicesChangedListeners.remove(Long.valueOf(userData));
    }

    public final void registerAudioRouteListenerNative(final long userData) {
        registerAudioRouteListener(Long.valueOf(userData), new Function1<AudioRoute, Unit>() { // from class: com.vidyo.lmi.audio.AudioCentral.registerAudioRouteListenerNative.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AudioRoute audioRoute) {
                invoke2(audioRoute);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AudioRoute audioRoute) {
                AudioCentral.this.onAudioRouteChanged(userData, audioRoute);
            }
        });
    }

    public final void unregisterAudioRouteListenerNative(long userData) {
        unregisterAudioRouteListener(Long.valueOf(userData));
    }

    public final void registerAudioRouteListener(Object token, Function1<? super AudioRoute, Unit> block) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(block, "block");
        this.audioRouteListeners.put(token, block);
    }

    public final void unregisterAudioRouteListener(Object token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.audioRouteListeners.remove(token);
    }

    public final void selectAudioRoute(final AudioRoute route) {
        Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.AudioCentral$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AudioCentral.selectAudioRoute$lambda$7(route, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectAudioRoute$lambda$7(AudioRoute audioRoute, AudioCentral this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("selectAudioRoute = " + audioRoute));
        if (audioRoute == null || audioRoute.getType() == AudioRouteType.BluetoothSco) {
            this$0.bluetoothScoReconnectionCount = 0;
            this$0.scoLastConnectedTimestamp = 0L;
        }
        this$0.requestedAudioRoute = audioRoute;
        this$0.updateAudioRoute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAudioRoute() {
        AudioRoute audioRoute;
        AudioRoute[] audioRouteArr = this.availableAudioRoutes;
        int length = audioRouteArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                audioRoute = null;
                break;
            }
            audioRoute = audioRouteArr[i];
            if (Intrinsics.areEqual(audioRoute, this.requestedAudioRoute)) {
                break;
            } else {
                i++;
            }
        }
        if (audioRoute == null) {
            audioRoute = (AudioRoute) ArraysKt.lastOrNull(this.availableAudioRoutes);
        }
        boolean z = (audioRoute != null ? audioRoute.getType() : null) == AudioRouteType.BluetoothSco;
        if (z && this.bluetoothScoReconnectionCount > 3) {
            LoggerKt.printLogMessage(LogLevel.Warning, INSTANCE.getLogTag() + ": updateAudioRoute: sco retries limit reached");
            AudioRoute[] audioRouteArr2 = this.availableAudioRoutes;
            int length2 = audioRouteArr2.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    audioRoute = audioRouteArr2[length2];
                    if (audioRoute.getType() != AudioRouteType.BluetoothSco) {
                        break;
                    } else if (i2 < 0) {
                        break;
                    } else {
                        length2 = i2;
                    }
                }
                z = false;
            } else {
                audioRoute = null;
                z = false;
            }
        }
        updateAudioManagerMode();
        if (!z || !this.audioFocus.getRequested()) {
            Companion companion = INSTANCE;
            LoggerKt.printLogMessage(LogLevel.Debug, companion.getLogTag() + ": " + ("updateAudioRoute: regular route, audioFocusActive = " + this.audioFocus.getRequested()));
            if (this.bluetoothScoRequestedRoute != null || (this.bluetoothScoConnected && this.audioFocus.getRequested())) {
                LoggerKt.printLogMessage(LogLevel.Debug, companion.getLogTag() + ": updateAudioRoute: regular route, stop sco");
                this.bluetoothScoConnected = false;
                this.bluetoothScoRequestedRoute = null;
                this.manager.stopBluetoothSco();
            }
            if (this.audioFocus.getRequested()) {
                this.manager.setBluetoothScoOn(false);
                this.manager.setSpeakerphoneOn((audioRoute != null ? audioRoute.getType() : null) == AudioRouteType.Speaker);
            }
            setCurrentAudioRoute(audioRoute);
            return;
        }
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("updateAudioRoute: sco route, scoConnected = " + this.bluetoothScoConnected));
        this.manager.setSpeakerphoneOn(false);
        if (this.bluetoothScoConnected) {
            this.manager.setBluetoothScoOn(true);
            setCurrentAudioRoute(audioRoute);
        } else {
            this.manager.startBluetoothSco();
        }
        this.bluetoothScoRequestedRoute = audioRoute;
    }

    private final void updateAudioManagerMode() {
        if (this.audioFocus.getRequested() && this.audioFocus.getHasFocus()) {
            LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": updateAudioManagerMode: mode = communication");
            this.audioManagerModeSet = true;
            this.manager.setMode(3);
            return;
        }
        if (this.audioFocus.getRequested() || !this.audioManagerModeSet) {
            return;
        }
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": updateAudioManagerMode: mode = normal");
        this.audioManagerModeSet = false;
        this.manager.setMode(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAvailableAudioRoutes() {
        AudioDevice audioDeviceBuildAudioDevice;
        AudioDevice audioDeviceBuildAudioDevice2 = buildAudioDevice(AudioDeviceType.BuiltInMicrophone);
        AudioDevice audioDeviceCopy$default = null;
        AudioDevice audioDeviceCopy$default2 = audioDeviceBuildAudioDevice2 != null ? AudioDevice.copy$default(audioDeviceBuildAudioDevice2, 0, null, null, null, 7, null) : null;
        AudioDevice audioDeviceBuildAudioDevice3 = buildAudioDevice(AudioDeviceType.BuiltInEarpiece);
        AudioDevice audioDeviceBuildAudioDevice4 = buildAudioDevice(AudioDeviceType.BuiltInSpeaker);
        AudioDevice audioDeviceBuildAudioDevice5 = buildAudioDevice(AudioDeviceType.WiredHeadset);
        AudioDevice audioDeviceBuildAudioDevice6 = buildAudioDevice(AudioDeviceType.WiredHeadphones);
        AudioDevice audioDeviceBuildAudioDevice7 = buildAudioDevice(AudioDeviceType.UsbHeadset);
        if (this.btDeviceConnected.getConnected() && (audioDeviceBuildAudioDevice = buildAudioDevice(AudioDeviceType.BluetoothSco)) != null) {
            audioDeviceCopy$default = AudioDevice.copy$default(audioDeviceBuildAudioDevice, 0, null, this.btDeviceName.getName(), null, 11, null);
        }
        ArrayList arrayList = new ArrayList();
        if (audioDeviceBuildAudioDevice3 != null && audioDeviceBuildAudioDevice5 == null && audioDeviceBuildAudioDevice6 == null && audioDeviceBuildAudioDevice7 == null) {
            arrayList.add(new AudioRoute(AudioRouteType.Earpiece, audioDeviceCopy$default2, audioDeviceBuildAudioDevice3));
        }
        if (audioDeviceBuildAudioDevice4 != null) {
            arrayList.add(new AudioRoute(AudioRouteType.Speaker, audioDeviceCopy$default2, audioDeviceBuildAudioDevice4));
        }
        if (audioDeviceBuildAudioDevice6 != null) {
            arrayList.add(new AudioRoute(AudioRouteType.WiredHeadphones, audioDeviceCopy$default2, audioDeviceBuildAudioDevice6));
        }
        if (audioDeviceBuildAudioDevice5 != null) {
            arrayList.add(new AudioRoute(AudioRouteType.WiredHeadset, audioDeviceBuildAudioDevice5, audioDeviceBuildAudioDevice5));
        }
        if (audioDeviceBuildAudioDevice7 != null) {
            arrayList.add(new AudioRoute(AudioRouteType.UsbHeadset, audioDeviceBuildAudioDevice7, audioDeviceBuildAudioDevice7));
        }
        if (audioDeviceCopy$default != null) {
            arrayList.add(new AudioRoute(AudioRouteType.BluetoothSco, audioDeviceCopy$default, audioDeviceCopy$default));
        }
        LoggerKt.printLogMessage(LogLevel.Debug, INSTANCE.getLogTag() + ": " + ("updateAvailableAudioRoutes:" + CollectionsKt.joinToString$default(arrayList, "\n\t", "\n\t", null, 0, null, null, 60, null)));
        this.availableAudioRoutes = (AudioRoute[]) arrayList.toArray(new AudioRoute[0]);
        Iterator it2 = CollectionsKt.toList(this.devicesChangedListeners).iterator();
        while (it2.hasNext()) {
            onDevicesChanged(((Number) it2.next()).longValue());
        }
        updateAudioRoute();
    }

    private final AudioDevice buildAudioDevice(AudioDeviceType type) {
        AudioDeviceInfo audioDeviceInfo;
        AudioDeviceInfo[] devices = this.audioDeviceListener.getDevices();
        int length = devices.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                audioDeviceInfo = null;
                break;
            }
            audioDeviceInfo = devices[i];
            if (audioDeviceInfo.getType() == type.getAndroidValue()) {
                break;
            }
            i++;
        }
        if (audioDeviceInfo == null) {
            return null;
        }
        return new AudioDevice(audioDeviceInfo.getId(), type, audioDeviceInfo.getProductName().toString(), audioDeviceInfo);
    }

    /* compiled from: AudioCentral.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/vidyo/lmi/audio/AudioCentral$Receiver;", "Landroid/content/BroadcastReceiver;", "(Lcom/vidyo/lmi/audio/AudioCentral;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class Receiver extends BroadcastReceiver {
        public Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -1692127708) {
                    if (iHashCode != -1435586571) {
                        if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                            LoggerKt.printLogMessage(LogLevel.Debug, AudioCentral.INSTANCE.getLogTag() + ": onReceive: ACTION_CONNECTION_STATE_CHANGED");
                            AudioCentral.this.updateAvailableAudioRoutes();
                            return;
                        }
                        return;
                    }
                    if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                        int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        LoggerKt.printLogMessage(LogLevel.Debug, AudioCentral.INSTANCE.getLogTag() + ": " + ("a2dpAudioStateChanged = " + intExtra));
                        if (intExtra == 10) {
                            AudioCentral.this.updateAvailableAudioRoutes();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    boolean z = false;
                    int intExtra2 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
                    LoggerKt.printLogMessage(LogLevel.Debug, AudioCentral.INSTANCE.getLogTag() + ": " + ("scoAudioStateChanged, state = " + intExtra2));
                    AudioCentral audioCentral = AudioCentral.this;
                    if (intExtra2 == 0) {
                        audioCentral.bluetoothScoWasConnecting = false;
                        AudioCentral.this.bluetoothScoReconnectionCount++;
                    } else if (intExtra2 != 1) {
                        if (intExtra2 != 2) {
                            return;
                        }
                        audioCentral.bluetoothScoWasConnecting = true;
                        return;
                    } else {
                        audioCentral.btDeviceName.update();
                        AudioCentral.this.bluetoothScoWasConnecting = false;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - AudioCentral.this.scoLastConnectedTimestamp > RangedBeacon.DEFAULT_MAX_TRACKING_AGE) {
                            AudioCentral.this.bluetoothScoReconnectionCount = 0;
                        }
                        AudioCentral.this.scoLastConnectedTimestamp = jElapsedRealtime;
                        z = true;
                    }
                    audioCentral.bluetoothScoConnected = z;
                    LoggerKt.printLogMessage(LogLevel.Debug, AudioCentral.INSTANCE.getLogTag() + ": " + ("bluetoothScoConnected = " + AudioCentral.this.bluetoothScoConnected));
                    if (AudioCentral.this.bluetoothScoRequestedRoute != null) {
                        if (AudioCentral.this.bluetoothScoConnected) {
                            AudioCentral.this.manager.setBluetoothScoOn(true);
                            AudioCentral audioCentral2 = AudioCentral.this;
                            audioCentral2.setCurrentAudioRoute(audioCentral2.bluetoothScoRequestedRoute);
                        }
                    } else if (!AudioCentral.this.bluetoothScoConnected) {
                        AudioCentral audioCentral3 = AudioCentral.this;
                        AudioRoute audioRoute = audioCentral3.requestedAudioRoute;
                        if (audioRoute == null) {
                            audioRoute = (AudioRoute) ArraysKt.lastOrNull(AudioCentral.this.getAvailableAudioRoutes());
                        }
                        audioCentral3.setCurrentAudioRoute(audioRoute);
                    }
                    AudioCentral.this.updateAvailableAudioRoutes();
                }
            }
        }
    }

    /* compiled from: AudioCentral.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0002\u0010\tJ\u001d\u0010\u0014\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0002\u0010\tJ\b\u0010\u0016\u001a\u00020\u0012H\u0002R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/vidyo/lmi/audio/AudioCentral$AudioDeviceListener;", "Landroid/media/AudioDeviceCallback;", "(Lcom/vidyo/lmi/audio/AudioCentral;)V", "devices", "", "Landroid/media/AudioDeviceInfo;", "getDevices", "()[Landroid/media/AudioDeviceInfo;", "setDevices", "([Landroid/media/AudioDeviceInfo;)V", "[Landroid/media/AudioDeviceInfo;", "devicesReady", "", "getDevicesReady", "()Z", "setDevicesReady", "(Z)V", "onAudioDevicesAdded", "", "addedDevices", "onAudioDevicesRemoved", "removedDevices", "updateDevicesList", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class AudioDeviceListener extends AudioDeviceCallback {
        private AudioDeviceInfo[] devices = new AudioDeviceInfo[0];
        private boolean devicesReady;

        public AudioDeviceListener() {
        }

        public final AudioDeviceInfo[] getDevices() {
            return this.devices;
        }

        public final void setDevices(AudioDeviceInfo[] audioDeviceInfoArr) {
            Intrinsics.checkNotNullParameter(audioDeviceInfoArr, "<set-?>");
            this.devices = audioDeviceInfoArr;
        }

        public final boolean getDevicesReady() {
            return this.devicesReady;
        }

        public final void setDevicesReady(boolean z) {
            this.devicesReady = z;
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
            Intrinsics.checkNotNullParameter(addedDevices, "addedDevices");
            Companion companion = AudioCentral.INSTANCE;
            LogLevel logLevel = LogLevel.Debug;
            ArrayList arrayList = new ArrayList(addedDevices.length);
            for (AudioDeviceInfo audioDeviceInfo : addedDevices) {
                arrayList.add(Integer.valueOf(audioDeviceInfo.getType()));
            }
            LoggerKt.printLogMessage(logLevel, companion.getLogTag() + ": " + ("onAudioDevicesAdded: devices = " + arrayList));
            updateDevicesList();
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] removedDevices) {
            Intrinsics.checkNotNullParameter(removedDevices, "removedDevices");
            Companion companion = AudioCentral.INSTANCE;
            LogLevel logLevel = LogLevel.Debug;
            ArrayList arrayList = new ArrayList(removedDevices.length);
            for (AudioDeviceInfo audioDeviceInfo : removedDevices) {
                arrayList.add(Integer.valueOf(audioDeviceInfo.getType()));
            }
            LoggerKt.printLogMessage(logLevel, companion.getLogTag() + ": " + ("onAudioDevicesRemoved: devices = " + arrayList));
            updateDevicesList();
        }

        private final void updateDevicesList() {
            this.devicesReady = true;
            AudioDeviceInfo[] devices = AudioCentral.this.manager.getDevices(3);
            Intrinsics.checkNotNullExpressionValue(devices, "manager.getDevices(Audio…nager.GET_DEVICES_INPUTS)");
            this.devices = devices;
            AudioCentral.this.updateAvailableAudioRoutes();
        }
    }
}
