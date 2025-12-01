package com.google.android.gms.internal.vision;

import java.util.Comparator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzeq implements Comparator<zzeo> {
    zzeq() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzeo zzeoVar, zzeo zzeoVar2) {
        zzeo zzeoVar3 = zzeoVar;
        zzeo zzeoVar4 = zzeoVar2;
        zzeu zzeuVar = (zzeu) zzeoVar3.iterator();
        zzeu zzeuVar2 = (zzeu) zzeoVar4.iterator();
        while (zzeuVar.hasNext() && zzeuVar2.hasNext()) {
            int iCompare = Integer.compare(zzeo.zza(zzeuVar.nextByte()), zzeo.zza(zzeuVar2.nextByte()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzeoVar3.size(), zzeoVar4.size());
    }
}
