package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdj extends zzjn<zzdj> {
    private String value = null;
    private Integer zzof;
    private Integer zzog;

    public zzdj() {
        this.zzadp = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.vision.zzjt
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzdj zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                return this;
            }
            if (iZzdq == 8) {
                int position = zzjkVar.getPosition();
                try {
                    this.zzof = Integer.valueOf(zzeb.zzx(zzjkVar.zzdt()));
                } catch (IllegalArgumentException unused) {
                    zzjkVar.zzbt(position);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 16) {
                int position2 = zzjkVar.getPosition();
                try {
                    int iZzdt = zzjkVar.zzdt();
                    if (iZzdt <= 0 || iZzdt > 12) {
                        throw new IllegalArgumentException(new StringBuilder(50).append(iZzdt).append(" is not a valid enum BarcodeValueFormat").toString());
                    }
                    this.zzog = Integer.valueOf(iZzdt);
                } catch (IllegalArgumentException unused2) {
                    zzjkVar.zzbt(position2);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 26) {
                this.value = zzjkVar.readString();
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        Integer num = this.zzof;
        if (num != null) {
            zzjlVar.zze(1, num.intValue());
        }
        Integer num2 = this.zzog;
        if (num2 != null) {
            zzjlVar.zze(2, num2.intValue());
        }
        String str = this.value;
        if (str != null) {
            zzjlVar.zza(3, str);
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        Integer num = this.zzof;
        if (num != null) {
            iZzt += zzjl.zzi(1, num.intValue());
        }
        Integer num2 = this.zzog;
        if (num2 != null) {
            iZzt += zzjl.zzi(2, num2.intValue());
        }
        String str = this.value;
        return str != null ? iZzt + zzjl.zzb(3, str) : iZzt;
    }
}
