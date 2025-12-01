package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdn extends zzjn<zzdn> {
    public Integer zzow;
    public Integer zzox;
    public Integer zzoy;
    public Boolean zzoz = null;
    public Boolean zzpa = null;
    public Float zzpb = null;

    public zzdn() {
        this.zzadp = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.vision.zzjt
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final zzdn zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                return this;
            }
            if (iZzdq == 8) {
                int position = zzjkVar.getPosition();
                try {
                    int iZzdt = zzjkVar.zzdt();
                    if (iZzdt < 0 || iZzdt > 3) {
                        throw new IllegalArgumentException(new StringBuilder(36).append(iZzdt).append(" is not a valid enum Mode").toString());
                    }
                    this.zzow = Integer.valueOf(iZzdt);
                } catch (IllegalArgumentException unused) {
                    zzjkVar.zzbt(position);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 16) {
                int position2 = zzjkVar.getPosition();
                try {
                    int iZzdt2 = zzjkVar.zzdt();
                    if (iZzdt2 < 0 || iZzdt2 > 3) {
                        throw new IllegalArgumentException(new StringBuilder(40).append(iZzdt2).append(" is not a valid enum Landmark").toString());
                    }
                    this.zzox = Integer.valueOf(iZzdt2);
                } catch (IllegalArgumentException unused2) {
                    zzjkVar.zzbt(position2);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 24) {
                int position3 = zzjkVar.getPosition();
                try {
                    int iZzdt3 = zzjkVar.zzdt();
                    if (iZzdt3 < 0 || iZzdt3 > 2) {
                        throw new IllegalArgumentException(new StringBuilder(46).append(iZzdt3).append(" is not a valid enum Classification").toString());
                    }
                    this.zzoy = Integer.valueOf(iZzdt3);
                } catch (IllegalArgumentException unused3) {
                    zzjkVar.zzbt(position3);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 32) {
                this.zzoz = Boolean.valueOf(zzjkVar.zzcu());
            } else if (iZzdq == 40) {
                this.zzpa = Boolean.valueOf(zzjkVar.zzcu());
            } else if (iZzdq == 53) {
                this.zzpb = Float.valueOf(Float.intBitsToFloat(zzjkVar.zzdv()));
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        Integer num = this.zzow;
        if (num != null) {
            zzjlVar.zze(1, num.intValue());
        }
        Integer num2 = this.zzox;
        if (num2 != null) {
            zzjlVar.zze(2, num2.intValue());
        }
        Integer num3 = this.zzoy;
        if (num3 != null) {
            zzjlVar.zze(3, num3.intValue());
        }
        Boolean bool = this.zzoz;
        if (bool != null) {
            zzjlVar.zzb(4, bool.booleanValue());
        }
        Boolean bool2 = this.zzpa;
        if (bool2 != null) {
            zzjlVar.zzb(5, bool2.booleanValue());
        }
        Float f = this.zzpb;
        if (f != null) {
            zzjlVar.zza(6, f.floatValue());
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        Integer num = this.zzow;
        if (num != null) {
            iZzt += zzjl.zzi(1, num.intValue());
        }
        Integer num2 = this.zzox;
        if (num2 != null) {
            iZzt += zzjl.zzi(2, num2.intValue());
        }
        Integer num3 = this.zzoy;
        if (num3 != null) {
            iZzt += zzjl.zzi(3, num3.intValue());
        }
        Boolean bool = this.zzoz;
        if (bool != null) {
            bool.booleanValue();
            iZzt += zzjl.zzav(4) + 1;
        }
        Boolean bool2 = this.zzpa;
        if (bool2 != null) {
            bool2.booleanValue();
            iZzt += zzjl.zzav(5) + 1;
        }
        Float f = this.zzpb;
        if (f == null) {
            return iZzt;
        }
        f.floatValue();
        return iZzt + zzjl.zzav(6) + 4;
    }
}
