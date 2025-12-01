package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzcz;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdp extends zzjn<zzdp> {
    private zzcz.zzg zzpj;
    public zzdq zzpi = null;
    public zzdm[] zzpk = zzdm.zzcb();

    public zzdp() {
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
                if (this.zzpi == null) {
                    this.zzpi = new zzdq();
                }
                zzjkVar.zza(this.zzpi);
            } else if (iZzdq == 18) {
                this.zzpj = (zzcz.zzg) zzjkVar.zza(zzcz.zzg.zzbx());
            } else if (iZzdq == 26) {
                int iZzb = zzjw.zzb(zzjkVar, 26);
                zzdm[] zzdmVarArr = this.zzpk;
                int length = zzdmVarArr == null ? 0 : zzdmVarArr.length;
                int i = iZzb + length;
                zzdm[] zzdmVarArr2 = new zzdm[i];
                if (length != 0) {
                    System.arraycopy(zzdmVarArr, 0, zzdmVarArr2, 0, length);
                }
                while (length < i - 1) {
                    zzdm zzdmVar = new zzdm();
                    zzdmVarArr2[length] = zzdmVar;
                    zzjkVar.zza(zzdmVar);
                    zzjkVar.zzdq();
                    length++;
                }
                zzdm zzdmVar2 = new zzdm();
                zzdmVarArr2[length] = zzdmVar2;
                zzjkVar.zza(zzdmVar2);
                this.zzpk = zzdmVarArr2;
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        zzdq zzdqVar = this.zzpi;
        if (zzdqVar != null) {
            zzjlVar.zza(1, zzdqVar);
        }
        zzcz.zzg zzgVar = this.zzpj;
        if (zzgVar != null) {
            zzjlVar.zze(2, zzgVar);
        }
        zzdm[] zzdmVarArr = this.zzpk;
        if (zzdmVarArr != null && zzdmVarArr.length > 0) {
            int i = 0;
            while (true) {
                zzdm[] zzdmVarArr2 = this.zzpk;
                if (i >= zzdmVarArr2.length) {
                    break;
                }
                zzdm zzdmVar = zzdmVarArr2[i];
                if (zzdmVar != null) {
                    zzjlVar.zza(3, zzdmVar);
                }
                i++;
            }
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        zzdq zzdqVar = this.zzpi;
        if (zzdqVar != null) {
            iZzt += zzjl.zzb(1, zzdqVar);
        }
        zzcz.zzg zzgVar = this.zzpj;
        if (zzgVar != null) {
            iZzt += zzfe.zzc(2, zzgVar);
        }
        zzdm[] zzdmVarArr = this.zzpk;
        if (zzdmVarArr != null && zzdmVarArr.length > 0) {
            int i = 0;
            while (true) {
                zzdm[] zzdmVarArr2 = this.zzpk;
                if (i >= zzdmVarArr2.length) {
                    break;
                }
                zzdm zzdmVar = zzdmVarArr2[i];
                if (zzdmVar != null) {
                    iZzt += zzjl.zzb(3, zzdmVar);
                }
                i++;
            }
        }
        return iZzt;
    }
}
