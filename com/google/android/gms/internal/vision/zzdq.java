package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzcz;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdq extends zzjn<zzdq> {
    private zzcz.zzf.zzb zzpl;
    public Long zzpm = null;
    public Long zzpn = null;
    public Long zzpo = null;
    public Long zzpp = null;

    public zzdq() {
        this.zzadp = -1;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final /* synthetic */ zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                return this;
            }
            if (iZzdq == 8) {
                int position = zzjkVar.getPosition();
                int iZzdt = zzjkVar.zzdt();
                if (iZzdt == 0 || iZzdt == 1 || iZzdt == 2 || iZzdt == 3) {
                    this.zzpl = zzcz.zzf.zzb.zzu(iZzdt);
                } else {
                    zzjkVar.zzbt(position);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 16) {
                this.zzpm = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 24) {
                this.zzpn = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 32) {
                this.zzpp = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 40) {
                this.zzpo = Long.valueOf(zzjkVar.zzdu());
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        zzcz.zzf.zzb zzbVar = this.zzpl;
        if (zzbVar != null && zzbVar != null) {
            zzjlVar.zze(1, zzbVar.zzr());
        }
        Long l = this.zzpm;
        if (l != null) {
            zzjlVar.zzi(2, l.longValue());
        }
        Long l2 = this.zzpn;
        if (l2 != null) {
            zzjlVar.zzi(3, l2.longValue());
        }
        Long l3 = this.zzpp;
        if (l3 != null) {
            zzjlVar.zzi(4, l3.longValue());
        }
        Long l4 = this.zzpo;
        if (l4 != null) {
            zzjlVar.zzi(5, l4.longValue());
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        zzcz.zzf.zzb zzbVar = this.zzpl;
        if (zzbVar != null && zzbVar != null) {
            iZzt += zzjl.zzi(1, zzbVar.zzr());
        }
        Long l = this.zzpm;
        if (l != null) {
            iZzt += zzjl.zzd(2, l.longValue());
        }
        Long l2 = this.zzpn;
        if (l2 != null) {
            iZzt += zzjl.zzd(3, l2.longValue());
        }
        Long l3 = this.zzpp;
        if (l3 != null) {
            iZzt += zzjl.zzd(4, l3.longValue());
        }
        Long l4 = this.zzpo;
        return l4 != null ? iZzt + zzjl.zzd(5, l4.longValue()) : iZzt;
    }
}
