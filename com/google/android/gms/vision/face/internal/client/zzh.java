package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.vision.zzn;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzh extends com.google.android.gms.internal.vision.zzb implements zzg {
    public zzh() {
        super("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
    }

    @Override // com.google.android.gms.internal.vision.zzb
    protected final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            FaceParcel[] faceParcelArrZzc = zzc(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzn) com.google.android.gms.internal.vision.zzc.zza(parcel, zzn.CREATOR));
            parcel2.writeNoException();
            parcel2.writeTypedArray(faceParcelArrZzc, 1);
        } else if (i == 2) {
            boolean zZzd = zzd(parcel.readInt());
            parcel2.writeNoException();
            com.google.android.gms.internal.vision.zzc.writeBoolean(parcel2, zZzd);
        } else {
            if (i != 3) {
                return false;
            }
            zzn();
            parcel2.writeNoException();
        }
        return true;
    }
}
