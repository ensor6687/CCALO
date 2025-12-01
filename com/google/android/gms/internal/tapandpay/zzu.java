package com.google.android.gms.internal.tapandpay;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tapandpay.issuer.PushTokenizeRequest;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzu extends TapAndPay.zzb {
    private final /* synthetic */ Activity zza;
    private final /* synthetic */ int zzb;
    private final /* synthetic */ PushTokenizeRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzu(zzm zzmVar, GoogleApiClient googleApiClient, Activity activity, int i, PushTokenizeRequest pushTokenizeRequest) {
        super(googleApiClient);
        this.zza = activity;
        this.zzb = i;
        this.zzc = pushTokenizeRequest;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        ((zze) ((zzh) anyClient).getService()).zza(this.zzc, new zzj(this.zza, this.zzb));
        setResult((zzu) Status.RESULT_SUCCESS);
    }
}
