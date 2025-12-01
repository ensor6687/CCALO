package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zziq extends zzio<zzip, zzip> {
    zziq() {
    }

    private static void zza(Object obj, zzip zzipVar) {
        ((zzfy) obj).zzwj = zzipVar;
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zza(zzip zzipVar, int i, long j) {
        zzipVar.zzb(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zza(zzip zzipVar, int i, zzeo zzeoVar) {
        zzipVar.zzb((i << 3) | 2, zzeoVar);
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zza(zzip zzipVar, int i, zzip zzipVar2) {
        zzipVar.zzb((i << 3) | 3, zzipVar2);
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zza(zzip zzipVar, zzjj zzjjVar) throws IOException {
        zzipVar.zzb(zzjjVar);
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final boolean zza(zzhv zzhvVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zzb(zzip zzipVar, int i, long j) {
        zzipVar.zzb((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zzc(zzip zzipVar, int i, int i2) {
        zzipVar.zzb((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zzc(zzip zzipVar, zzjj zzjjVar) throws IOException {
        zzipVar.zza(zzjjVar);
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final void zze(Object obj) {
        ((zzfy) obj).zzwj.zzci();
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zze(Object obj, zzip zzipVar) {
        zza(obj, zzipVar);
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ void zzf(Object obj, zzip zzipVar) {
        zza(obj, zzipVar);
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ zzip zzg(zzip zzipVar, zzip zzipVar2) {
        zzip zzipVar3 = zzipVar;
        zzip zzipVar4 = zzipVar2;
        return zzipVar4.equals(zzip.zzhe()) ? zzipVar3 : zzip.zza(zzipVar3, zzipVar4);
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ zzip zzhd() {
        return zzip.zzhf();
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ zzip zzm(zzip zzipVar) {
        zzip zzipVar2 = zzipVar;
        zzipVar2.zzci();
        return zzipVar2;
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ int zzp(zzip zzipVar) {
        return zzipVar.zzeq();
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ zzip zzt(Object obj) {
        return ((zzfy) obj).zzwj;
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ zzip zzu(Object obj) {
        zzip zzipVar = ((zzfy) obj).zzwj;
        if (zzipVar != zzip.zzhe()) {
            return zzipVar;
        }
        zzip zzipVarZzhf = zzip.zzhf();
        zza(obj, zzipVarZzhf);
        return zzipVarZzhf;
    }

    @Override // com.google.android.gms.internal.vision.zzio
    final /* synthetic */ int zzv(zzip zzipVar) {
        return zzipVar.zzhg();
    }
}
