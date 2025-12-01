package com.google.android.gms.phenotype;

import java.util.Comparator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzj implements Comparator<zzi> {
    zzj() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzi zziVar, zzi zziVar2) {
        zzi zziVar3 = zziVar;
        zzi zziVar4 = zziVar2;
        return zziVar3.zzah == zziVar4.zzah ? zziVar3.name.compareTo(zziVar4.name) : zziVar3.zzah - zziVar4.zzah;
    }
}
