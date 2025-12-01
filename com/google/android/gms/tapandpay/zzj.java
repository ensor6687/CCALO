package com.google.android.gms.tapandpay;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RegisterListenerMethod;
import com.google.android.gms.internal.tapandpay.zzv;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzj extends RegisterListenerMethod<com.google.android.gms.internal.tapandpay.zzh, TapAndPay.DataChangedListener> {
    private final /* synthetic */ ListenerHolder zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzj(TapAndPayClient tapAndPayClient, ListenerHolder listenerHolder, ListenerHolder listenerHolder2) {
        super(listenerHolder);
        this.zza = listenerHolder2;
    }

    @Override // com.google.android.gms.common.api.internal.RegisterListenerMethod
    protected final /* synthetic */ void registerListener(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource) throws RemoteException {
        ((com.google.android.gms.internal.tapandpay.zze) ((com.google.android.gms.internal.tapandpay.zzh) anyClient).getService()).zza(new zzv(null, this.zza));
        taskCompletionSource.setResult(null);
    }
}
