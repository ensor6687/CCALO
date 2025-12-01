package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdr extends zzjn<zzdr> {
    public String name = null;
    public Long zzpq = null;
    public zzdh zzpr = null;
    public String zzon = null;
    public zzdn zzps = null;
    private zzdi zzpt = null;

    public zzdr() {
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
                this.name = zzjkVar.readString();
            } else if (iZzdq == 16) {
                this.zzpq = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 26) {
                if (this.zzpr == null) {
                    this.zzpr = new zzdh();
                }
                zzjkVar.zza(this.zzpr);
            } else if (iZzdq == 50) {
                this.zzon = zzjkVar.readString();
            } else if (iZzdq == 130) {
                if (this.zzps == null) {
                    this.zzps = new zzdn();
                }
                zzjkVar.zza(this.zzps);
            } else if (iZzdq == 138) {
                if (this.zzpt == null) {
                    this.zzpt = new zzdi();
                }
                zzjkVar.zza(this.zzpt);
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        String str = this.name;
        if (str != null) {
            zzjlVar.zza(1, str);
        }
        Long l = this.zzpq;
        if (l != null) {
            zzjlVar.zzi(2, l.longValue());
        }
        zzdh zzdhVar = this.zzpr;
        if (zzdhVar != null) {
            zzjlVar.zza(3, zzdhVar);
        }
        String str2 = this.zzon;
        if (str2 != null) {
            zzjlVar.zza(6, str2);
        }
        zzdn zzdnVar = this.zzps;
        if (zzdnVar != null) {
            zzjlVar.zza(16, zzdnVar);
        }
        zzdi zzdiVar = this.zzpt;
        if (zzdiVar != null) {
            zzjlVar.zza(17, zzdiVar);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        String str = this.name;
        if (str != null) {
            iZzt += zzjl.zzb(1, str);
        }
        Long l = this.zzpq;
        if (l != null) {
            iZzt += zzjl.zzd(2, l.longValue());
        }
        zzdh zzdhVar = this.zzpr;
        if (zzdhVar != null) {
            iZzt += zzjl.zzb(3, zzdhVar);
        }
        String str2 = this.zzon;
        if (str2 != null) {
            iZzt += zzjl.zzb(6, str2);
        }
        zzdn zzdnVar = this.zzps;
        if (zzdnVar != null) {
            iZzt += zzjl.zzb(16, zzdnVar);
        }
        zzdi zzdiVar = this.zzpt;
        return zzdiVar != null ? iZzt + zzjl.zzb(17, zzdiVar) : iZzt;
    }
}
