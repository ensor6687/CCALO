package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdo extends zzjn<zzdo> {
    public Float zzpc = null;
    public Float zzpd = null;
    public Float zzpe = null;
    public Float zzpf = null;
    public Float zzpg = null;
    public Float zzph = null;

    public zzdo() {
        this.zzadp = -1;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public final /* synthetic */ zzjt zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                return this;
            }
            if (iZzdq == 13) {
                this.zzpc = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 21) {
                this.zzpd = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 29) {
                this.zzpe = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 37) {
                this.zzpf = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 45) {
                this.zzpg = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (iZzdq == 53) {
                this.zzph = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        Float f = this.zzpc;
        if (f != null) {
            zzjlVar.zza(1, f.floatValue());
        }
        Float f2 = this.zzpd;
        if (f2 != null) {
            zzjlVar.zza(2, f2.floatValue());
        }
        Float f3 = this.zzpe;
        if (f3 != null) {
            zzjlVar.zza(3, f3.floatValue());
        }
        Float f4 = this.zzpf;
        if (f4 != null) {
            zzjlVar.zza(4, f4.floatValue());
        }
        Float f5 = this.zzpg;
        if (f5 != null) {
            zzjlVar.zza(5, f5.floatValue());
        }
        Float f6 = this.zzph;
        if (f6 != null) {
            zzjlVar.zza(6, f6.floatValue());
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        Float f = this.zzpc;
        if (f != null) {
            f.floatValue();
            iZzt += zzjl.zzav(1) + 4;
        }
        Float f2 = this.zzpd;
        if (f2 != null) {
            f2.floatValue();
            iZzt += zzjl.zzav(2) + 4;
        }
        Float f3 = this.zzpe;
        if (f3 != null) {
            f3.floatValue();
            iZzt += zzjl.zzav(3) + 4;
        }
        Float f4 = this.zzpf;
        if (f4 != null) {
            f4.floatValue();
            iZzt += zzjl.zzav(4) + 4;
        }
        Float f5 = this.zzpg;
        if (f5 != null) {
            f5.floatValue();
            iZzt += zzjl.zzav(5) + 4;
        }
        Float f6 = this.zzph;
        if (f6 == null) {
            return iZzt;
        }
        f6.floatValue();
        return iZzt + zzjl.zzav(6) + 4;
    }
}
