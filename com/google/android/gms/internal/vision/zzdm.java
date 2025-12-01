package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzcz;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdm extends zzjn<zzdm> {
    private static volatile zzdm[] zzoo = null;
    private zzcz.zzd.zzb zzor;
    public String name = null;
    private String zzop = null;
    private String[] zzoq = zzjw.zzady;
    public String zzos = null;
    public Long zzot = null;
    public Long zzou = null;
    public zzdt[] zzov = zzdt.zzcd();

    public zzdm() {
        this.zzadp = -1;
    }

    public static zzdm[] zzcb() {
        if (zzoo == null) {
            synchronized (zzjr.zzado) {
                if (zzoo == null) {
                    zzoo = new zzdm[0];
                }
            }
        }
        return zzoo;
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
            } else if (iZzdq == 18) {
                this.zzop = zzjkVar.readString();
            } else if (iZzdq == 26) {
                int iZzb = zzjw.zzb(zzjkVar, 26);
                String[] strArr = this.zzoq;
                int length = strArr == null ? 0 : strArr.length;
                int i = iZzb + length;
                String[] strArr2 = new String[i];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i - 1) {
                    strArr2[length] = zzjkVar.readString();
                    zzjkVar.zzdq();
                    length++;
                }
                strArr2[length] = zzjkVar.readString();
                this.zzoq = strArr2;
            } else if (iZzdq == 32) {
                int position = zzjkVar.getPosition();
                int iZzdt = zzjkVar.zzdt();
                if (iZzdt == 0 || iZzdt == 1 || iZzdt == 2 || iZzdt == 3) {
                    this.zzor = zzcz.zzd.zzb.zzt(iZzdt);
                } else {
                    zzjkVar.zzbt(position);
                    zza(zzjkVar, iZzdq);
                }
            } else if (iZzdq == 42) {
                this.zzos = zzjkVar.readString();
            } else if (iZzdq == 48) {
                this.zzot = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 56) {
                this.zzou = Long.valueOf(zzjkVar.zzdu());
            } else if (iZzdq == 66) {
                int iZzb2 = zzjw.zzb(zzjkVar, 66);
                zzdt[] zzdtVarArr = this.zzov;
                int length2 = zzdtVarArr == null ? 0 : zzdtVarArr.length;
                int i2 = iZzb2 + length2;
                zzdt[] zzdtVarArr2 = new zzdt[i2];
                if (length2 != 0) {
                    System.arraycopy(zzdtVarArr, 0, zzdtVarArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    zzdt zzdtVar = new zzdt();
                    zzdtVarArr2[length2] = zzdtVar;
                    zzjkVar.zza(zzdtVar);
                    zzjkVar.zzdq();
                    length2++;
                }
                zzdt zzdtVar2 = new zzdt();
                zzdtVarArr2[length2] = zzdtVar2;
                zzjkVar.zza(zzdtVar2);
                this.zzov = zzdtVarArr2;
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
        String str2 = this.zzop;
        if (str2 != null) {
            zzjlVar.zza(2, str2);
        }
        String[] strArr = this.zzoq;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.zzoq;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str3 = strArr2[i2];
                if (str3 != null) {
                    zzjlVar.zza(3, str3);
                }
                i2++;
            }
        }
        zzcz.zzd.zzb zzbVar = this.zzor;
        if (zzbVar != null && zzbVar != null) {
            zzjlVar.zze(4, zzbVar.zzr());
        }
        String str4 = this.zzos;
        if (str4 != null) {
            zzjlVar.zza(5, str4);
        }
        Long l = this.zzot;
        if (l != null) {
            zzjlVar.zzi(6, l.longValue());
        }
        Long l2 = this.zzou;
        if (l2 != null) {
            zzjlVar.zzi(7, l2.longValue());
        }
        zzdt[] zzdtVarArr = this.zzov;
        if (zzdtVarArr != null && zzdtVarArr.length > 0) {
            while (true) {
                zzdt[] zzdtVarArr2 = this.zzov;
                if (i >= zzdtVarArr2.length) {
                    break;
                }
                zzdt zzdtVar = zzdtVarArr2[i];
                if (zzdtVar != null) {
                    zzjlVar.zza(8, zzdtVar);
                }
                i++;
            }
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
        String str2 = this.zzop;
        if (str2 != null) {
            iZzt += zzjl.zzb(2, str2);
        }
        String[] strArr = this.zzoq;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            int iZzn = 0;
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.zzoq;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str3 = strArr2[i2];
                if (str3 != null) {
                    i3++;
                    iZzn += zzjl.zzn(str3);
                }
                i2++;
            }
            iZzt = iZzt + iZzn + i3;
        }
        zzcz.zzd.zzb zzbVar = this.zzor;
        if (zzbVar != null && zzbVar != null) {
            iZzt += zzjl.zzi(4, zzbVar.zzr());
        }
        String str4 = this.zzos;
        if (str4 != null) {
            iZzt += zzjl.zzb(5, str4);
        }
        Long l = this.zzot;
        if (l != null) {
            iZzt += zzjl.zzd(6, l.longValue());
        }
        Long l2 = this.zzou;
        if (l2 != null) {
            iZzt += zzjl.zzd(7, l2.longValue());
        }
        zzdt[] zzdtVarArr = this.zzov;
        if (zzdtVarArr != null && zzdtVarArr.length > 0) {
            while (true) {
                zzdt[] zzdtVarArr2 = this.zzov;
                if (i >= zzdtVarArr2.length) {
                    break;
                }
                zzdt zzdtVar = zzdtVarArr2[i];
                if (zzdtVar != null) {
                    iZzt += zzjl.zzb(8, zzdtVar);
                }
                i++;
            }
        }
        return iZzt;
    }
}
