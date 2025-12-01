package com.google.android.gms.internal.tapandpay;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tapandpay.TapAndPay;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzz implements TapAndPay.GetStableHardwareIdResult {
    private final Status zza;
    private final String zzb;

    public zzz(String str, Status status) {
        this.zzb = str;
        this.zza = status;
    }

    @Override // com.google.android.gms.tapandpay.TapAndPay.GetStableHardwareIdResult
    public final String getStableHardwareId() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }
}
