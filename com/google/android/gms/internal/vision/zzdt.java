package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class zzdt extends zzjn<zzdt> {
    private static volatile zzdt[] zzpx = null;
    public zzdk zzpy = null;
    public Integer zzpz = null;
    public zzdo zzqa = null;
    private zzdj zzqb = null;

    public zzdt() {
        this.zzadp = -1;
    }

    public static zzdt[] zzcd() {
        if (zzpx == null) {
            synchronized (zzjr.zzado) {
                if (zzpx == null) {
                    zzpx = new zzdt[0];
                }
            }
        }
        return zzpx;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final /* synthetic */ zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                return this;
            }
            if (iZzdq == 10) {
                if (this.zzpy == null) {
                    this.zzpy = new zzdk();
                }
                zzjkVar.zza(this.zzpy);
            } else if (iZzdq == 16) {
                this.zzpz = Integer.valueOf(zzjkVar.zzdt());
            } else if (iZzdq == 130) {
                if (this.zzqa == null) {
                    this.zzqa = new zzdo();
                }
                zzjkVar.zza(this.zzqa);
            } else if (iZzdq == 138) {
                if (this.zzqb == null) {
                    this.zzqb = new zzdj();
                }
                zzjkVar.zza(this.zzqb);
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        zzdk zzdkVar = this.zzpy;
        if (zzdkVar != null) {
            zzjlVar.zza(1, zzdkVar);
        }
        Integer num = this.zzpz;
        if (num != null) {
            zzjlVar.zze(2, num.intValue());
        }
        zzdo zzdoVar = this.zzqa;
        if (zzdoVar != null) {
            zzjlVar.zza(16, zzdoVar);
        }
        zzdj zzdjVar = this.zzqb;
        if (zzdjVar != null) {
            zzjlVar.zza(17, zzdjVar);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        zzdk zzdkVar = this.zzpy;
        if (zzdkVar != null) {
            iZzt += zzjl.zzb(1, zzdkVar);
        }
        Integer num = this.zzpz;
        if (num != null) {
            iZzt += zzjl.zzi(2, num.intValue());
        }
        zzdo zzdoVar = this.zzqa;
        if (zzdoVar != null) {
            iZzt += zzjl.zzb(16, zzdoVar);
        }
        zzdj zzdjVar = this.zzqb;
        return zzdjVar != null ? iZzt + zzjl.zzb(17, zzdjVar) : iZzt;
    }
}
