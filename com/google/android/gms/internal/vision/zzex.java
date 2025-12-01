package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.charset.Charset;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
class zzex extends zzew {
    protected final byte[] zzse;

    zzex(byte[] bArr) {
        bArr.getClass();
        this.zzse = bArr;
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzeo) || size() != ((zzeo) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof zzex)) {
            return obj.equals(this);
        }
        zzex zzexVar = (zzex) obj;
        int iZzdm = zzdm();
        int iZzdm2 = zzexVar.zzdm();
        if (iZzdm == 0 || iZzdm2 == 0 || iZzdm == iZzdm2) {
            return zza(zzexVar, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public int size() {
        return this.zzse.length;
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    protected final int zza(int i, int i2, int i3) {
        return zzga.zza(i, this.zzse, zzdn(), i3);
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    protected final String zza(Charset charset) {
        return new String(this.zzse, zzdn(), size(), charset);
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    final void zza(zzen zzenVar) throws IOException {
        zzenVar.zza(this.zzse, zzdn(), size());
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    protected void zza(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzse, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.vision.zzew
    final boolean zza(zzeo zzeoVar, int i, int i2) {
        if (i2 > zzeoVar.size()) {
            throw new IllegalArgumentException(new StringBuilder(40).append("Length too large: ").append(i2).append(size()).toString());
        }
        if (i2 > zzeoVar.size()) {
            throw new IllegalArgumentException(new StringBuilder(59).append("Ran off end of other: 0, ").append(i2).append(", ").append(zzeoVar.size()).toString());
        }
        if (!(zzeoVar instanceof zzex)) {
            return zzeoVar.zzc(0, i2).equals(zzc(0, i2));
        }
        zzex zzexVar = (zzex) zzeoVar;
        byte[] bArr = this.zzse;
        byte[] bArr2 = zzexVar.zzse;
        int iZzdn = zzdn() + i2;
        int iZzdn2 = zzdn();
        int iZzdn3 = zzexVar.zzdn();
        while (iZzdn2 < iZzdn) {
            if (bArr[iZzdn2] != bArr2[iZzdn3]) {
                return false;
            }
            iZzdn2++;
            iZzdn3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public byte zzai(int i) {
        return this.zzse[i];
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public final zzeo zzc(int i, int i2) {
        int iZzb = zzb(0, i2, size());
        return iZzb == 0 ? zzeo.zzrx : new zzes(this.zzse, zzdn(), iZzb);
    }

    @Override // com.google.android.gms.internal.vision.zzeo
    public final boolean zzdl() {
        int iZzdn = zzdn();
        return zziw.zzg(this.zzse, iZzdn, size() + iZzdn);
    }

    protected int zzdn() {
        return 0;
    }
}
