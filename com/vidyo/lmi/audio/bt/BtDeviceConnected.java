package com.vidyo.lmi.audio.bt;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.google.android.gms.common.Scopes;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.Loggable;
import com.vidyo.lmi.LoggerKt;
import com.vidyo.lmi.Scheduler;
import com.vidyo.lmi.audio.bt.BtDeviceConnected;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BtDeviceConnected.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0003\u0019\u001a\u001bB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0017\u001a\u00020\u0006J\b\u0010\u0018\u001a\u00020\u0006H\u0002R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00060\u0016R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/vidyo/lmi/audio/bt/BtDeviceConnected;", "", "context", "Landroid/content/Context;", "onChanged", "Lkotlin/Function0;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "adapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "callbackEnabled", "", "value", "connected", "getConnected", "()Z", "setConnected", "(Z)V", "manager", "Landroid/media/AudioManager;", "receiver", "Lcom/vidyo/lmi/audio/bt/BtDeviceConnected$Receiver;", "release", "update", "Callback", "Companion", "Receiver", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class BtDeviceConnected {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int profile = 1;
    private final BluetoothAdapter adapter;
    private boolean callbackEnabled;
    private boolean connected;
    private final Context context;
    private final AudioManager manager;
    private final Function0<Unit> onChanged;
    private final Receiver receiver;

    public BtDeviceConnected(Context context, Function0<Unit> onChanged) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        this.context = context;
        this.onChanged = onChanged;
        this.adapter = BluetoothAdapter.getDefaultAdapter();
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.manager = audioManager;
        Receiver receiver = new Receiver();
        this.receiver = receiver;
        this.callbackEnabled = true;
        audioManager.registerAudioDeviceCallback(new Callback(), Scheduler.INSTANCE.getHandler());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        Unit unit = Unit.INSTANCE;
        context.registerReceiver(receiver, intentFilter);
        this.callbackEnabled = false;
        update();
        this.callbackEnabled = true;
    }

    /* compiled from: BtDeviceConnected.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/vidyo/lmi/audio/bt/BtDeviceConnected$Companion;", "Lcom/vidyo/lmi/Loggable$Tag;", "()V", Scopes.PROFILE, "", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion extends Loggable.Tag {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super("BtDeviceConnected");
        }
    }

    public final boolean getConnected() {
        return this.connected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConnected(boolean z) {
        if (this.connected == z) {
            return;
        }
        this.connected = z;
        LoggerKt.printLogMessage(LogLevel.Info, INSTANCE.getLogTag() + ": " + ("connected = " + z));
        if (this.callbackEnabled) {
            this.onChanged.invoke();
        }
    }

    public final void release() {
        this.context.unregisterReceiver(this.receiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void update() {
        if (this.adapter == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 && this.context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
            LoggerKt.printLogMessage(LogLevel.Warning, INSTANCE.getLogTag() + ": update: BLUETOOTH_CONNECT is not granted");
        } else {
            setConnected(this.adapter.getProfileConnectionState(1) == 2);
        }
    }

    /* compiled from: BtDeviceConnected.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u00042\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/vidyo/lmi/audio/bt/BtDeviceConnected$Callback;", "Landroid/media/AudioDeviceCallback;", "(Lcom/vidyo/lmi/audio/bt/BtDeviceConnected;)V", "onAudioDevicesAdded", "", "addedDevices", "", "Landroid/media/AudioDeviceInfo;", "([Landroid/media/AudioDeviceInfo;)V", "onAudioDevicesRemoved", "removedDevices", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class Callback extends AudioDeviceCallback {
        public Callback() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
            Scheduler scheduler = Scheduler.INSTANCE;
            final BtDeviceConnected btDeviceConnected = BtDeviceConnected.this;
            scheduler.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.bt.BtDeviceConnected$Callback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BtDeviceConnected.Callback.onAudioDevicesAdded$lambda$0(btDeviceConnected);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAudioDevicesAdded$lambda$0(BtDeviceConnected this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.update();
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] removedDevices) {
            Scheduler scheduler = Scheduler.INSTANCE;
            final BtDeviceConnected btDeviceConnected = BtDeviceConnected.this;
            scheduler.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.bt.BtDeviceConnected$Callback$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BtDeviceConnected.Callback.onAudioDevicesRemoved$lambda$1(btDeviceConnected);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAudioDevicesRemoved$lambda$1(BtDeviceConnected this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.update();
        }
    }

    /* compiled from: BtDeviceConnected.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/vidyo/lmi/audio/bt/BtDeviceConnected$Receiver;", "Landroid/content/BroadcastReceiver;", "(Lcom/vidyo/lmi/audio/bt/BtDeviceConnected;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
                    if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                        LoggerKt.printLogMessage(LogLevel.Debug, BtDeviceConnected.INSTANCE.getLogTag() + ": " + ("onReceive: ACTION_CONNECTION_STATE_CHANGED, state = " + intExtra));
                        BtDeviceConnected.this.setConnected(intExtra == 2);
                        return;
                    }
                    return;
                }
                if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    int intExtra2 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
                    LoggerKt.printLogMessage(LogLevel.Debug, BtDeviceConnected.INSTANCE.getLogTag() + ": " + ("onReceive: ACTION_SCO_AUDIO_STATE_UPDATED, state = " + intExtra2));
                    if (intExtra2 == 0 && BtDeviceConnected.this.getConnected()) {
                        BtDeviceConnected.this.update();
                    }
                }
            }
        }
    }
}
