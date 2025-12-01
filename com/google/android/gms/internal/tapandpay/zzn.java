package com.google.android.gms.internal.tapandpay;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tapandpay.TapAndPay;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzn extends TapAndPay.zzb {
    private final /* synthetic */ Activity zza;
    private final /* synthetic */ int zzb;
    private final /* synthetic */ int zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ String zze;
    private final /* synthetic */ int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzn(zzm zzmVar, GoogleApiClient googleApiClient, Activity activity, int i, int i2, String str, String str2, int i3) {
        super(googleApiClient);
        this.zza = activity;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = str;
        this.zze = str2;
        this.zzf = i3;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        ((zze) ((zzh) anyClient).getService()).zza(this.zzc, this.zzd, this.zze, this.zzf, new zzj(this.zza, this.zzb));
        setResult((zzn) Status.RESULT_SUCCESS);
    }
}
