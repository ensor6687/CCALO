package com.google.android.gms.internal.tapandpay;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tapandpay.issuer.TokenStatus;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzac implements TapAndPay.GetTokenStatusResult {
    private final Status zza;
    private final TokenStatus zzb;

    public zzac(Status status, TokenStatus tokenStatus) {
        this.zza = status;
        this.zzb = tokenStatus;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }

    @Override // com.google.android.gms.tapandpay.TapAndPay.GetTokenStatusResult
    public final TokenStatus getTokenStatus() {
        return this.zzb;
    }
}
