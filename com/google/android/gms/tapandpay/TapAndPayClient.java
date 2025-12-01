package com.google.android.gms.tapandpay;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.tapandpay.zzm;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tapandpay.issuer.PushTokenizeRequest;
import com.google.android.gms.tapandpay.issuer.TokenStatus;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class TapAndPayClient extends GoogleApi<Api.ApiOptions.NotRequiredOptions> {
    public static final String DATA_CHANGED_LISTENER_KEY = "tapAndPayDataChangedListener";
    private final TapAndPay zza;

    private TapAndPayClient(Activity activity) {
        super(activity, (Api<Api.ApiOptions>) TapAndPay.TAP_AND_PAY_API, (Api.ApiOptions) null, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zza = new zzm();
    }

    private TapAndPayClient(Context context) {
        super(context, TapAndPay.TAP_AND_PAY_API, (Api.ApiOptions) null, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zza = new zzm();
    }

    public static TapAndPayClient getClient(Activity activity) {
        return new TapAndPayClient(activity);
    }

    public static TapAndPayClient getClient(Context context) {
        return new TapAndPayClient(context);
    }

    public void tokenize(Activity activity, String str, int i, String str2, int i2, int i3) {
        this.zza.tokenize(asGoogleApiClient(), activity, str, i, str2, i2, i3);
    }

    public Task<TokenStatus> getTokenStatus(int i, String str) {
        return PendingResultUtil.toTask(this.zza.getTokenStatus(asGoogleApiClient(), i, str), zzd.zza);
    }

    public Task<String> getActiveWalletId() {
        return PendingResultUtil.toTask(this.zza.getActiveWalletId(asGoogleApiClient()), zzc.zza);
    }

    public void requestDeleteToken(Activity activity, String str, int i, int i2) {
        this.zza.requestDeleteToken(asGoogleApiClient(), activity, str, i, i2);
    }

    public void requestSelectToken(Activity activity, String str, int i, int i2) {
        this.zza.requestSelectToken(asGoogleApiClient(), activity, str, i, i2);
    }

    public void pushTokenize(Activity activity, PushTokenizeRequest pushTokenizeRequest, int i) {
        this.zza.pushTokenize(asGoogleApiClient(), activity, pushTokenizeRequest, i);
    }

    public Task<String> getStableHardwareId() {
        return PendingResultUtil.toTask(this.zza.getStableHardwareId(asGoogleApiClient()), zzf.zza);
    }

    public Task<String> getEnvironment() {
        return PendingResultUtil.toTask(this.zza.getEnvironment(asGoogleApiClient()), zze.zza);
    }

    public Task<String> getLinkingToken(final String str) {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this, str) { // from class: com.google.android.gms.tapandpay.zzh
            private final TapAndPayClient zza;
            private final String zzb;

            {
                this.zza = this;
                this.zzb = str;
            }

            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                TapAndPayClient tapAndPayClient = this.zza;
                ((com.google.android.gms.internal.tapandpay.zze) ((com.google.android.gms.internal.tapandpay.zzh) obj).getService()).zza(this.zzb, new zzg(tapAndPayClient, (TaskCompletionSource) obj2));
            }
        }).setFeatures(zza.zza).build());
    }

    public Task<Void> registerDataChangedListener(TapAndPay.DataChangedListener dataChangedListener) {
        ListenerHolder<L> listenerHolderRegisterListener = registerListener(dataChangedListener, DATA_CHANGED_LISTENER_KEY);
        return doRegisterEventListener(new zzj(this, listenerHolderRegisterListener, listenerHolderRegisterListener), new zzi(this, (ListenerHolder.ListenerKey) Preconditions.checkNotNull(listenerHolderRegisterListener.getListenerKey(), "Key must not be null")));
    }

    public Task<Void> removeDataChangedListener(TapAndPay.DataChangedListener dataChangedListener) {
        return TaskUtil.toVoidTaskThatFailsOnFalse(doUnregisterEventListener(ListenerHolders.createListenerKey(dataChangedListener, DATA_CHANGED_LISTENER_KEY)));
    }

    public void createWallet(Activity activity, int i) {
        this.zza.createWallet(asGoogleApiClient(), activity, i);
    }
}
