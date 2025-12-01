package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzjn;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzjn<M extends zzjn<M>> extends zzjt {
    protected zzjp zzadg;

    @Override // com.google.android.gms.internal.vision.zzjt
    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzjn zzjnVar = (zzjn) super.clone();
        zzjr.zza(this, zzjnVar);
        return zzjnVar;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    public void zza(zzjl zzjlVar) throws IOException {
        if (this.zzadg == null) {
            return;
        }
        for (int i = 0; i < this.zzadg.size(); i++) {
            this.zzadg.zzbx(i).zza(zzjlVar);
        }
    }

    protected final boolean zza(zzjk zzjkVar, int i) throws IOException {
        zzjq zzjqVarZzbw;
        int position = zzjkVar.getPosition();
        if (!zzjkVar.zzal(i)) {
            return false;
        }
        int i2 = i >>> 3;
        zzjv zzjvVar = new zzjv(i, zzjkVar.zzv(position, zzjkVar.getPosition() - position));
        zzjp zzjpVar = this.zzadg;
        if (zzjpVar == null) {
            this.zzadg = new zzjp();
            zzjqVarZzbw = null;
        } else {
            zzjqVarZzbw = zzjpVar.zzbw(i2);
        }
        if (zzjqVarZzbw == null) {
            zzjqVarZzbw = new zzjq();
            this.zzadg.zza(i2, zzjqVarZzbw);
        }
        zzjqVarZzbw.zza(zzjvVar);
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    /* renamed from: zzhr */
    public final /* synthetic */ zzjt clone() throws CloneNotSupportedException {
        return (zzjn) clone();
    }

    @Override // com.google.android.gms.internal.vision.zzjt
    protected int zzt() {
        if (this.zzadg == null) {
            return 0;
        }
        int iZzt = 0;
        for (int i = 0; i < this.zzadg.size(); i++) {
            iZzt += this.zzadg.zzbx(i).zzt();
        }
        return iZzt;
    }
}
