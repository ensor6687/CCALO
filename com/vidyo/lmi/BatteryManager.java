package com.vidyo.lmi;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BatteryManager.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/vidyo/lmi/BatteryManager;", "", "context", "Landroid/content/Context;", "nativePtr", "", "(Landroid/content/Context;J)V", "batteryStatus", "Landroid/content/Intent;", "getLevel", "", "getState", "", "isMonitoringEnabled", "", "Companion", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class BatteryManager {
    private static final int LMI_BATTERYSTATE_Active = 1;
    private static final int LMI_BATTERYSTATE_Inactive = 0;
    private static final int LMI_BATTERYSTATE_Unknown = 2;
    private static final String TAG = "BatteryManager";
    private final Intent batteryStatus;
    private final long nativePtr;

    public BatteryManager(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.nativePtr = j;
        this.batteryStatus = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    public final boolean isMonitoringEnabled() {
        Log.d(TAG, "isMonitoringEnabled");
        return this.batteryStatus != null;
    }

    public final int getState() {
        Log.d(TAG, "getState");
        Intent intent = this.batteryStatus;
        if (intent == null) {
            return 2;
        }
        return intent.getIntExtra("plugged", -1) == 0 ? 1 : 0;
    }

    public final double getLevel() {
        Log.d(TAG, "getLevel");
        if (this.batteryStatus == null) {
            return -1.0d;
        }
        return r1.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1) / this.batteryStatus.getIntExtra("scale", -1);
    }
}
