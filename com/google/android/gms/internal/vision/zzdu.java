package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdu extends zzjn<zzdu> {
    private zzdl zzqc = null;
    public zzdr zzqd = null;
    public zzdp zzqe = null;
    private Integer zzqf = null;

    public zzdu() {
        this.zzadp = -1;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final /* synthetic */ zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                return this;
            }
            if (iZzdq == 10) {
                if (this.zzqc == null) {
                    this.zzqc = new zzdl();
                }
                zzjkVar.zza(this.zzqc);
            } else if (iZzdq == 18) {
                if (this.zzqd == null) {
                    this.zzqd = new zzdr();
                }
                zzjkVar.zza(this.zzqd);
            } else if (iZzdq == 26) {
                if (this.zzqe == null) {
                    this.zzqe = new zzdp();
                }
                zzjkVar.zza(this.zzqe);
            } else if (iZzdq == 32) {
                this.zzqf = Integer.valueOf(zzjkVar.zzdt());
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        zzdl zzdlVar = this.zzqc;
        if (zzdlVar != null) {
            zzjlVar.zza(1, zzdlVar);
        }
        zzdr zzdrVar = this.zzqd;
        if (zzdrVar != null) {
            zzjlVar.zza(2, zzdrVar);
        }
        zzdp zzdpVar = this.zzqe;
        if (zzdpVar != null) {
            zzjlVar.zza(3, zzdpVar);
        }
        Integer num = this.zzqf;
        if (num != null) {
            zzjlVar.zze(4, num.intValue());
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        zzdl zzdlVar = this.zzqc;
        if (zzdlVar != null) {
            iZzt += zzjl.zzb(1, zzdlVar);
        }
        zzdr zzdrVar = this.zzqd;
        if (zzdrVar != null) {
            iZzt += zzjl.zzb(2, zzdrVar);
        }
        zzdp zzdpVar = this.zzqe;
        if (zzdpVar != null) {
            iZzt += zzjl.zzb(3, zzdpVar);
        }
        Integer num = this.zzqf;
        return num != null ? iZzt + zzjl.zzi(4, num.intValue()) : iZzt;
    }
}
