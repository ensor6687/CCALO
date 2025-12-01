package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzev {
    private final byte[] buffer;
    private final zzfe zzsd;

    private zzev(int i) {
        byte[] bArr = new byte[i];
        this.buffer = bArr;
        this.zzsd = zzfe.zzg(bArr);
    }

    /* synthetic */ zzev(int i, zzep zzepVar) {
        this(i);
    }

    public final zzeo zzdo() {
        this.zzsd.zzea();
        return new zzex(this.buffer);
    }

    public final zzfe zzdp() {
        return this.zzsd;
    }
}
