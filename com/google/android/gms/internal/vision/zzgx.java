package com.google.android.gms.internal.vision;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzgx<K, V> {
    static <K, V> int zza(zzgy<K, V> zzgyVar, K k, V v) {
        return zzfp.zza(zzgyVar.zzyv, 1, k) + zzfp.zza(zzgyVar.zzyx, 2, v);
    }

    static <K, V> void zza(zzfe zzfeVar, zzgy<K, V> zzgyVar, K k, V v) throws IOException {
        zzfp.zza(zzfeVar, zzgyVar.zzyv, 1, k);
        zzfp.zza(zzfeVar, zzgyVar.zzyx, 2, v);
    }
}
