package com.google.android.gms.internal.tapandpay;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tapandpay.issuer.PushTokenizeRequest;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzg extends zzb implements zze {
    zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tapandpay.internal.ITapAndPayService");
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zza(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzd.zza(parcelZza, zzfVar);
        zza(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zzb(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzd.zza(parcelZza, zzfVar);
        zza(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zza(int i, String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        zzd.zza(parcelZza, zzfVar);
        zza(22, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zza(int i, String str, String str2, int i2, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeInt(i2);
        zzd.zza(parcelZza, zzfVar);
        zza(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zzb(int i, String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        zzd.zza(parcelZza, zzfVar);
        zza(24, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zzc(int i, String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        zzd.zza(parcelZza, zzfVar);
        zza(25, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zza(PushTokenizeRequest pushTokenizeRequest, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzd.zza(parcelZza, pushTokenizeRequest);
        zzd.zza(parcelZza, zzfVar);
        zza(28, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zzc(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzd.zza(parcelZza, zzfVar);
        zza(29, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zzd(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzd.zza(parcelZza, zzfVar);
        zza(30, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zze(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzd.zza(parcelZza, zzfVar);
        zza(31, parcelZza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zze
    public final void zza(String str, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzd.zza(parcelZza, zzfVar);
        zza(61, parcelZza);
    }
}
