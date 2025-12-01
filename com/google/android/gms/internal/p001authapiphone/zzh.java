package com.google.android.gms.internal.p001authapiphone;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.phone.IncomingCallRetrieverRequest;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzh extends zza implements IInterface {
    zzh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.IMissedCallRetrieverService");
    }

    public final void zzc(zzg zzgVar, IncomingCallRetrieverRequest incomingCallRetrieverRequest) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzc(parcelZza, zzgVar);
        if (incomingCallRetrieverRequest == null) {
            parcelZza.writeInt(0);
        } else {
            parcelZza.writeInt(1);
            incomingCallRetrieverRequest.writeToParcel(parcelZza, 0);
        }
        zzb(1, parcelZza);
    }
}
