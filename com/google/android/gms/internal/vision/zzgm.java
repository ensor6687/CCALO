package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class zzgm {
    private static final zzfk zzrk = zzfk.zzek();
    private zzeo zzyh;
    private volatile zzhf zzyi;
    private volatile zzeo zzyj;

    private final zzhf zzh(zzhf zzhfVar) {
        if (this.zzyi == null) {
            synchronized (this) {
                if (this.zzyi == null) {
                    try {
                        this.zzyi = zzhfVar;
                        this.zzyj = zzeo.zzrx;
                    } catch (zzgf unused) {
                        this.zzyi = zzhfVar;
                        this.zzyj = zzeo.zzrx;
                    }
                }
            }
        }
        return this.zzyi;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgm)) {
            return false;
        }
        zzgm zzgmVar = (zzgm) obj;
        zzhf zzhfVar = this.zzyi;
        zzhf zzhfVar2 = zzgmVar.zzyi;
        return (zzhfVar == null && zzhfVar2 == null) ? zzce().equals(zzgmVar.zzce()) : (zzhfVar == null || zzhfVar2 == null) ? zzhfVar != null ? zzhfVar.equals(zzgmVar.zzh(zzhfVar.zzfb())) : zzh(zzhfVar2.zzfb()).equals(zzhfVar2) : zzhfVar.equals(zzhfVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final zzeo zzce() {
        if (this.zzyj != null) {
            return this.zzyj;
        }
        synchronized (this) {
            if (this.zzyj != null) {
                return this.zzyj;
            }
            if (this.zzyi == null) {
                this.zzyj = zzeo.zzrx;
            } else {
                this.zzyj = this.zzyi.zzce();
            }
            return this.zzyj;
        }
    }

    public final int zzeq() {
        if (this.zzyj != null) {
            return this.zzyj.size();
        }
        if (this.zzyi != null) {
            return this.zzyi.zzeq();
        }
        return 0;
    }

    public final zzhf zzi(zzhf zzhfVar) {
        zzhf zzhfVar2 = this.zzyi;
        this.zzyh = null;
        this.zzyj = null;
        this.zzyi = zzhfVar;
        return zzhfVar2;
    }
}
