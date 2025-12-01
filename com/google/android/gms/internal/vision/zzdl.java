package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzcz;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdl extends zzjn<zzdl> {
    private zzcz.zzc.zzb zzoj;
    private String url = null;
    private Boolean zzoi = null;
    private Long zzok = null;
    private Long zzol = null;
    private Long zzom = null;
    private String zzon = null;

    public zzdl() {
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
                this.url = zzjkVar.readString();
            } else if (iZzdq == 16) {
                this.zzoi = Boolean.valueOf(zzjkVar.zzcu());
            } else if (iZzdq == 24) {
                int position = zzjkVar.getPosition();
                int iZzdt = zzjkVar.zzdt();
                if (iZzdt == 0 || iZzdt == 1 || iZzdt == 2 || iZzdt == 3) {
                    this.zzoj = zzcz.zzc.zzb.zzs(iZzdt);
                } else {
                    zzjkVar.zzbt(position);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 32) {
                this.zzok = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 40) {
                this.zzol = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 48) {
                this.zzom = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 58) {
                this.zzon = zzjkVar.readString();
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        String str = this.url;
        if (str != null) {
            zzjlVar.zza(1, str);
        }
        Boolean bool = this.zzoi;
        if (bool != null) {
            zzjlVar.zzb(2, bool.booleanValue());
        }
        zzcz.zzc.zzb zzbVar = this.zzoj;
        if (zzbVar != null && zzbVar != null) {
            zzjlVar.zze(3, zzbVar.zzr());
        }
        Long l = this.zzok;
        if (l != null) {
            zzjlVar.zzi(4, l.longValue());
        }
        Long l2 = this.zzol;
        if (l2 != null) {
            zzjlVar.zzi(5, l2.longValue());
        }
        Long l3 = this.zzom;
        if (l3 != null) {
            zzjlVar.zzi(6, l3.longValue());
        }
        String str2 = this.zzon;
        if (str2 != null) {
            zzjlVar.zza(7, str2);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        String str = this.url;
        if (str != null) {
            iZzt += zzjl.zzb(1, str);
        }
        Boolean bool = this.zzoi;
        if (bool != null) {
            bool.booleanValue();
            iZzt += zzjl.zzav(2) + 1;
        }
        zzcz.zzc.zzb zzbVar = this.zzoj;
        if (zzbVar != null && zzbVar != null) {
            iZzt += zzjl.zzi(3, zzbVar.zzr());
        }
        Long l = this.zzok;
        if (l != null) {
            iZzt += zzjl.zzd(4, l.longValue());
        }
        Long l2 = this.zzol;
        if (l2 != null) {
            iZzt += zzjl.zzd(5, l2.longValue());
        }
        Long l3 = this.zzom;
        if (l3 != null) {
            iZzt += zzjl.zzd(6, l3.longValue());
        }
        String str2 = this.zzon;
        return str2 != null ? iZzt + zzjl.zzb(7, str2) : iZzt;
    }
}
