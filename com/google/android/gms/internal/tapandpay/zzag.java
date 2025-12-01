package com.google.android.gms.internal.tapandpay;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tapandpay.issuer.TokenStatus;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzag extends zzk {
    private final BaseImplementation.ResultHolder<TapAndPay.GetTokenStatusResult> zza;

    public zzag(BaseImplementation.ResultHolder<TapAndPay.GetTokenStatusResult> resultHolder) {
        this.zza = resultHolder;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzk, com.google.android.gms.internal.tapandpay.zzf
    public final void zza(Status status, TokenStatus tokenStatus) throws RemoteException {
        this.zza.setResult(new zzac(status, tokenStatus));
    }
}
