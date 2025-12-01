package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzdg<K, V> {
    static <K, V> int zza(zzdh<K, V> zzdhVar, K k, V v) {
        return zzby.zza(zzdhVar.zzmb, 1, k) + zzby.zza(zzdhVar.zzmd, 2, v);
    }

    static <K, V> void zza(zzbn zzbnVar, zzdh<K, V> zzdhVar, K k, V v) throws IOException {
        zzby.zza(zzbnVar, zzdhVar.zzmb, 1, k);
        zzby.zza(zzbnVar, zzdhVar.zzmd, 2, v);
    }
}
