package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzjt {
    protected volatile int zzadp = -1;

    public static final <T extends zzjt> T zza(T t, byte[] bArr) throws zzjs {
        return (T) zzb(t, bArr, 0, bArr.length);
    }

    public static final void zza(zzjt zzjtVar, byte[] bArr, int i, int i2) {
        try {
            zzjl zzjlVarZzl = zzjl.zzl(bArr, 0, i2);
            zzjtVar.zza(zzjlVarZzl);
            zzjlVarZzl.zzea();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    private static final <T extends zzjt> T zzb(T t, byte[] bArr, int i, int i2) throws zzjs {
        try {
            zzjk zzjkVarZzk = zzjk.zzk(bArr, 0, i2);
            t.zza(zzjkVarZzk);
            zzjkVarZzk.zzak(0);
            return t;
        } catch (zzjs e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e2);
        }
    }

    public String toString() {
        return zzju.zzb(this);
    }

    public abstract zzjt zza(zzjk zzjkVar) throws IOException;

    public void zza(zzjl zzjlVar) throws IOException {
    }

    public final int zzeq() {
        int iZzt = zzt();
        this.zzadp = iZzt;
        return iZzt;
    }

    @Override // 
    /* renamed from: zzhr, reason: merged with bridge method [inline-methods] */
    public zzjt clone() throws CloneNotSupportedException {
        return (zzjt) super.clone();
    }

    protected int zzt() {
        return 0;
    }
}
