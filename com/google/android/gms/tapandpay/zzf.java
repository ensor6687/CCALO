package com.google.android.gms.tapandpay;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.tapandpay.TapAndPay;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final /* synthetic */ class zzf implements PendingResultUtil.ResultConverter {
    static final PendingResultUtil.ResultConverter zza = new zzf();

    private zzf() {
    }

    @Override // com.google.android.gms.common.internal.PendingResultUtil.ResultConverter
    public final Object convert(Result result) {
        return ((TapAndPay.GetStableHardwareIdResult) result).getStableHardwareId();
    }
}
