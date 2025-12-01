package com.google.android.gms.internal.vision;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.vision.barcode.Barcode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public interface zzh extends IInterface {
    Barcode[] zza(IObjectWrapper iObjectWrapper, zzn zznVar) throws RemoteException;

    Barcode[] zzb(IObjectWrapper iObjectWrapper, zzn zznVar) throws RemoteException;

    void zzn() throws RemoteException;
}
