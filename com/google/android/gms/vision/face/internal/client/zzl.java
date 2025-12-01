package com.google.android.gms.vision.face.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzl extends com.google.android.gms.internal.vision.zza implements zzj {
    zzl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
    }

    @Override // com.google.android.gms.vision.face.internal.client.zzj
    public final zzg newFaceDetector(IObjectWrapper iObjectWrapper, zze zzeVar) throws RemoteException {
        zzg zziVar;
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        com.google.android.gms.internal.vision.zzc.zza(parcelObtainAndWriteInterfaceToken, iObjectWrapper);
        com.google.android.gms.internal.vision.zzc.zza(parcelObtainAndWriteInterfaceToken, zzeVar);
        Parcel parcelZza = zza(1, parcelObtainAndWriteInterfaceToken);
        IBinder strongBinder = parcelZza.readStrongBinder();
        if (strongBinder == null) {
            zziVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
            zziVar = iInterfaceQueryLocalInterface instanceof zzg ? (zzg) iInterfaceQueryLocalInterface : new zzi(strongBinder);
        }
        parcelZza.recycle();
        return zziVar;
    }
}
