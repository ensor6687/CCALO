package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdi extends zzjn<zzdi> {
    private int[] zzoe = zzjw.zzzb;

    public zzdi() {
        this.zzadp = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.vision.zzjt
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzdi zza(zzjk zzjkVar) throws IOException {
        while (true) {
            int iZzdq = zzjkVar.zzdq();
            if (iZzdq == 0) {
                return this;
            }
            if (iZzdq == 8) {
                int iZzb = zzjw.zzb(zzjkVar, 8);
                int[] iArr = new int[iZzb];
                int i = 0;
                for (int i2 = 0; i2 < iZzb; i2++) {
                    if (i2 != 0) {
                        zzjkVar.zzdq();
                    }
                    int position = zzjkVar.getPosition();
                    try {
                        iArr[i] = zzeb.zzx(zzjkVar.zzdt());
                        i++;
                    } catch (IllegalArgumentException unused) {
                        zzjkVar.zzbt(position);
                        zza(zzjkVar, iZzdq);
                    }
                }
                if (i != 0) {
                    int[] iArr2 = this.zzoe;
                    int length = iArr2 == null ? 0 : iArr2.length;
                    if (length == 0 && i == iZzb) {
                        this.zzoe = iArr;
                    } else {
                        int[] iArr3 = new int[length + i];
                        if (length != 0) {
                            System.arraycopy(iArr2, 0, iArr3, 0, length);
                        }
                        System.arraycopy(iArr, 0, iArr3, length, i);
                        this.zzoe = iArr3;
                    }
                }
            } else if (iZzdq == 10) {
                int iZzan = zzjkVar.zzan(zzjkVar.zzdt());
                int position2 = zzjkVar.getPosition();
                int i3 = 0;
                while (zzjkVar.zzhq() > 0) {
                    try {
                        zzeb.zzx(zzjkVar.zzdt());
                        i3++;
                    } catch (IllegalArgumentException unused2) {
                    }
                }
                if (i3 != 0) {
                    zzjkVar.zzbt(position2);
                    int[] iArr4 = this.zzoe;
                    int length2 = iArr4 == null ? 0 : iArr4.length;
                    int[] iArr5 = new int[i3 + length2];
                    if (length2 != 0) {
                        System.arraycopy(iArr4, 0, iArr5, 0, length2);
                    }
                    while (zzjkVar.zzhq() > 0) {
                        int position3 = zzjkVar.getPosition();
                        try {
                            iArr5[length2] = zzeb.zzx(zzjkVar.zzdt());
                            length2++;
                        } catch (IllegalArgumentException unused3) {
                            zzjkVar.zzbt(position3);
                            zza(zzjkVar, 8);
                        }
                    }
                    this.zzoe = iArr5;
                }
                zzjkVar.zzao(iZzan);
            } else if (!super.zza(zzjkVar, iZzdq)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    public final void zza(zzjl zzjlVar) throws IOException {
        int[] iArr = this.zzoe;
        if (iArr != null && iArr.length > 0) {
            int i = 0;
            while (true) {
                int[] iArr2 = this.zzoe;
                if (i >= iArr2.length) {
                    break;
                }
                zzjlVar.zze(1, iArr2[i]);
                i++;
            }
        }
        super.zza(zzjlVar);
    }

    @Override // com.google.android.gms.internal.vision.zzjn, com.google.android.gms.internal.vision.zzjt
    protected final int zzt() {
        int iZzt = super.zzt();
        int[] iArr = this.zzoe;
        if (iArr == null || iArr.length <= 0) {
            return iZzt;
        }
        int i = 0;
        int iZzaw = 0;
        while (true) {
            int[] iArr2 = this.zzoe;
            if (i >= iArr2.length) {
                return iZzt + iZzaw + iArr2.length;
            }
            iZzaw += zzjl.zzaw(iArr2[i]);
            i++;
        }
    }
}
