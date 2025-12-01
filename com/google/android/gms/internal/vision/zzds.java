package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzds extends zzjn<zzds> {
    private static volatile zzds[] zzpu = null;
    public Integer zzpv = null;
    public Integer zzpw = null;

    public zzds() {
        this.zzadp = -1;
    }

    public static zzds[] zzcc() {
        if (zzpu == null) {
            synchronized (zzjr.zzado) {
                if (zzpu == null) {
                    zzpu = new zzds[0];
                }
            }
        }
        return zzpu;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final /* synthetic */ zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                return this;
            }
            if (iZzdq == 8) {
                this.zzpv = Integer.valueOf(zzjkVar.zzdt());
            } else if (iZzdq == 16) {
                this.zzpw = Integer.valueOf(zzjkVar.zzdt());
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        Integer num = this.zzpv;
        if (num != null) {
            zzjlVar.zze(1, num.intValue());
        }
        Integer num2 = this.zzpw;
        if (num2 != null) {
            zzjlVar.zze(2, num2.intValue());
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        Integer num = this.zzpv;
        if (num != null) {
            iZzt += zzjl.zzi(1, num.intValue());
        }
        Integer num2 = this.zzpw;
        return num2 != null ? iZzt + zzjl.zzi(2, num2.intValue()) : iZzt;
    }
}
