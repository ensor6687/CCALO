package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdh extends zzjn<zzdh> {
    public String zzod = null;
    public String version = null;

    public zzdh() {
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
                this.zzod = zzjkVar.readString();
            } else if (iZzdq == 18) {
                this.version = zzjkVar.readString();
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        String str = this.zzod;
        if (str != null) {
            zzjlVar.zza(1, str);
        }
        String str2 = this.version;
        if (str2 != null) {
            zzjlVar.zza(2, str2);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        String str = this.zzod;
        if (str != null) {
            iZzt += zzjl.zzb(1, str);
        }
        String str2 = this.version;
        return str2 != null ? iZzt + zzjl.zzb(2, str2) : iZzt;
    }
}
