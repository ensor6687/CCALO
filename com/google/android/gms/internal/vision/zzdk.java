package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdk extends zzjn<zzdk> {
    public zzds[] zzoh = zzds.zzcc();

    public zzdk() {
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
                int iZzb = zzjw.zzb(zzjkVar, 10);
                zzds[] zzdsVarArr = this.zzoh;
                int length = zzdsVarArr == null ? 0 : zzdsVarArr.length;
                int i = iZzb + length;
                zzds[] zzdsVarArr2 = new zzds[i];
                if (length != 0) {
                    System.arraycopy(zzdsVarArr, 0, zzdsVarArr2, 0, length);
                }
                while (length < i - 1) {
                    zzds zzdsVar = new zzds();
                    zzdsVarArr2[length] = zzdsVar;
                    zzjkVar.zza(zzdsVar);
                    zzjkVar.zzdq();
                    length++;
                }
                zzds zzdsVar2 = new zzds();
                zzdsVarArr2[length] = zzdsVar2;
                zzjkVar.zza(zzdsVar2);
                this.zzoh = zzdsVarArr2;
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        zzds[] zzdsVarArr = this.zzoh;
        if (zzdsVarArr != null && zzdsVarArr.length > 0) {
            int i = 0;
            while (true) {
                zzds[] zzdsVarArr2 = this.zzoh;
                if (i >= zzdsVarArr2.length) {
                    break;
                }
                zzds zzdsVar = zzdsVarArr2[i];
                if (zzdsVar != null) {
                    zzjlVar.zza(1, zzdsVar);
                }
                i++;
            }
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        zzds[] zzdsVarArr = this.zzoh;
        if (zzdsVarArr != null && zzdsVarArr.length > 0) {
            int i = 0;
            while (true) {
                zzds[] zzdsVarArr2 = this.zzoh;
                if (i >= zzdsVarArr2.length) {
                    break;
                }
                zzds zzdsVar = zzdsVarArr2[i];
                if (zzdsVar != null) {
                    iZzt += zzjl.zzb(1, zzdsVar);
                }
                i++;
            }
        }
        return iZzt;
    }
}
