package com.google.android.gms.internal.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzab extends zza implements zzaa {
    zzab(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
    }

    @Override // com.google.android.gms.internal.vision.zzaa
    public final zzae[] zza(IObjectWrapper iObjectWrapper, zzn zznVar, zzag zzagVar) throws RemoteException {
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, iObjectWrapper);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zznVar);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzagVar);
        Parcel parcelZza = zza(3, parcelObtainAndWriteInterfaceToken);
        zzae[] zzaeVarArr = (zzae[]) parcelZza.createTypedArray(zzae.CREATOR);
        parcelZza.recycle();
        return zzaeVarArr;
    }

    @Override // com.google.android.gms.internal.vision.zzaa
    public final void zzs() throws RemoteException {
        zzb(2, obtainAndWriteInterfaceToken());
    }
}
