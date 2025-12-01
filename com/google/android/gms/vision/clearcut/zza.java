package com.google.android.gms.vision.clearcut;

import com.google.android.gms.internal.vision.zzdu;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zza implements Runnable {
    private final /* synthetic */ int zzbr;
    private final /* synthetic */ zzdu zzbs;
    private final /* synthetic */ DynamiteClearcutLogger zzbt;

    zza(DynamiteClearcutLogger dynamiteClearcutLogger, int i, zzdu zzduVar) {
        this.zzbt = dynamiteClearcutLogger;
        this.zzbr = i;
        this.zzbs = zzduVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzbt.zzbq.zzb(this.zzbr, this.zzbs);
    }
}
