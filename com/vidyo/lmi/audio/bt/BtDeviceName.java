package com.vidyo.lmi.audio.bt;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Build;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.vidyo.lmi.LogLevel;
import com.vidyo.lmi.Loggable;
import com.vidyo.lmi.LoggerKt;
import com.vidyo.lmi.Scheduler;
import com.vidyo.lmi.audio.bt.BtDeviceName;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BtDeviceName.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0017\u001a\u00020\u0006R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/vidyo/lmi/audio/bt/BtDeviceName;", "", "context", "Landroid/content/Context;", "onChanged", "Lkotlin/Function0;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "adapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "callbackEnabled", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/vidyo/lmi/audio/bt/BtDeviceName$ServiceListener;", "value", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "updateScheduled", "update", "Companion", "ServiceListener", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class BtDeviceName {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String defaultName = "Bluetooth SCO";
    private static final int profile = 1;
    private final BluetoothAdapter adapter;
    private boolean callbackEnabled;
    private final Context context;
    private final ServiceListener listener;
    private String name;
    private final Function0<Unit> onChanged;
    private boolean updateScheduled;

    public BtDeviceName(Context context, Function0<Unit> onChanged) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        this.context = context;
        this.onChanged = onChanged;
        this.listener = new ServiceListener();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.adapter = defaultAdapter;
        this.callbackEnabled = true;
        this.name = defaultName;
        if (defaultAdapter == null) {
            LoggerKt.printLogMessage(LogLevel.Warning, INSTANCE.getLogTag() + ": init: adapter is not available");
        }
        this.callbackEnabled = false;
        update();
        this.callbackEnabled = true;
    }

    /* compiled from: BtDeviceName.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/vidyo/lmi/audio/bt/BtDeviceName$Companion;", "Lcom/vidyo/lmi/Loggable$Tag;", "()V", "defaultName", "", Scopes.PROFILE, "", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion extends Loggable.Tag {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super("BtDeviceName");
        }
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setName(String str) {
        if (Intrinsics.areEqual(this.name, str)) {
            return;
        }
        this.name = str;
        LoggerKt.printLogMessage(LogLevel.Info, INSTANCE.getLogTag() + ": " + ("name = " + str));
        if (this.callbackEnabled) {
            this.onChanged.invoke();
        }
    }

    public final void update() {
        if (this.adapter == null) {
            setName(defaultName);
            return;
        }
        if (this.updateScheduled) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 && this.context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
            setName(defaultName);
            LoggerKt.printLogMessage(LogLevel.Warning, INSTANCE.getLogTag() + ": update: BLUETOOTH_CONNECT is not granted");
            return;
        }
        Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.bt.BtDeviceName$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BtDeviceName.update$lambda$5(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void update$lambda$5(BtDeviceName this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Companion companion = INSTANCE;
        LoggerKt.printLogMessage(LogLevel.Debug, companion.getLogTag() + ": update: profile = 1");
        if (this$0.adapter.getProfileProxy(this$0.context, this$0.listener, 1)) {
            this$0.updateScheduled = true;
            return;
        }
        this$0.setName(defaultName);
        LoggerKt.printLogMessage(LogLevel.Warning, companion.getLogTag() + ": update: getProfileProxy failed");
    }

    /* compiled from: BtDeviceName.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"Lcom/vidyo/lmi/audio/bt/BtDeviceName$ServiceListener;", "Landroid/bluetooth/BluetoothProfile$ServiceListener;", "(Lcom/vidyo/lmi/audio/bt/BtDeviceName;)V", "onServiceConnected", "", Scopes.PROFILE, "", "proxy", "Landroid/bluetooth/BluetoothProfile;", "onServiceDisconnected", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ServiceListener implements BluetoothProfile.ServiceListener {
        public ServiceListener() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(final int profile, final BluetoothProfile proxy) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            Scheduler scheduler = Scheduler.INSTANCE;
            final BtDeviceName btDeviceName = BtDeviceName.this;
            scheduler.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.bt.BtDeviceName$ServiceListener$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BtDeviceName.ServiceListener.onServiceConnected$lambda$2(proxy, btDeviceName, profile);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onServiceConnected$lambda$2(BluetoothProfile proxy, BtDeviceName this$0, int i) {
            Object next;
            Intrinsics.checkNotNullParameter(proxy, "$proxy");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            List<BluetoothDevice> connectedDevices = proxy.getConnectedDevices();
            LoggerKt.printLogMessage(LogLevel.Debug, BtDeviceName.INSTANCE.getLogTag() + ": " + ("onServiceConnected: profile = " + i + ", devices = " + connectedDevices.size()));
            boolean z = proxy instanceof BluetoothHeadset;
            String str = BtDeviceName.defaultName;
            if (!z) {
                this$0.setName(BtDeviceName.defaultName);
            } else {
                Intrinsics.checkNotNullExpressionValue(connectedDevices, "connectedDevices");
                BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) proxy;
                Iterator<T> it2 = connectedDevices.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        if (bluetoothHeadset.isAudioConnected((BluetoothDevice) next)) {
                            break;
                        }
                    }
                }
                BluetoothDevice bluetoothDevice = (BluetoothDevice) next;
                if (bluetoothDevice == null) {
                    bluetoothDevice = (BluetoothDevice) CollectionsKt.firstOrNull((List) connectedDevices);
                }
                if (bluetoothDevice != null) {
                    String name = bluetoothDevice.getName();
                    if (name.length() != 0) {
                        str = name;
                    }
                    this$0.setName(str);
                }
            }
            this$0.adapter.closeProfileProxy(i, proxy);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(final int profile) {
            Scheduler.INSTANCE.runOnMainThread(new Runnable() { // from class: com.vidyo.lmi.audio.bt.BtDeviceName$ServiceListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BtDeviceName.ServiceListener.onServiceDisconnected$lambda$4(profile);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onServiceDisconnected$lambda$4(int i) {
            LoggerKt.printLogMessage(LogLevel.Debug, BtDeviceName.INSTANCE.getLogTag() + ": " + ("onServiceDisconnected: profile = " + i));
        }
    }
}
