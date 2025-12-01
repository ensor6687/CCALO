package com.google.android.gms.internal.vision;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzad extends zza implements zzac {
    zzad(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
    }

    @Override // com.google.android.gms.internal.vision.zzac
    public final zzaa zza(IObjectWrapper iObjectWrapper, zzal zzalVar) throws RemoteException {
        zzaa zzabVar;
        Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
        zzc.zza(parcelObtainAndWriteInterfaceToken, iObjectWrapper);
        zzc.zza(parcelObtainAndWriteInterfaceToken, zzalVar);
        Parcel parcelZza = zza(1, parcelObtainAndWriteInterfaceToken);
        IBinder strongBinder = parcelZza.readStrongBinder();
        if (strongBinder == null) {
            zzabVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
            zzabVar = iInterfaceQueryLocalInterface instanceof zzaa ? (zzaa) iInterfaceQueryLocalInterface : new zzab(strongBinder);
        }
        parcelZza.recycle();
        return zzabVar;
    }
}
