package com.google.android.gms.internal.tapandpay;

import java.util.List;

/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzap<E> extends zzan<E> {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzan zzc;

    zzap(zzan zzanVar, int i, int i2) {
        this.zzc = zzanVar;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzao
    final Object[] zzd() {
        return this.zzc.zzd();
    }

    @Override // com.google.android.gms.internal.tapandpay.zzao
    final int zze() {
        return this.zzc.zze() + this.zza;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzao
    final int zzf() {
        return this.zzc.zze() + this.zza + this.zzb;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzak.zza(i, this.zzb);
        return this.zzc.get(i + this.zza);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan
    /* renamed from: zza */
    public final zzan<E> subList(int i, int i2) {
        zzak.zza(i, i2, this.zzb);
        zzan zzanVar = this.zzc;
        int i3 = this.zza;
        return (zzan) zzanVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.tapandpay.zzan, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
