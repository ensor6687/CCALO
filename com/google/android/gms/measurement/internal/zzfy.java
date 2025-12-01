package com.google.android.gms.measurement.internal;

import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzfy extends LruCache {
    final /* synthetic */ zzgb zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfy(zzgb zzgbVar, int i) {
        super(20);
        this.zza = zzgbVar;
    }

    @Override // androidx.collection.LruCache
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        String str = (String) obj;
        Preconditions.checkNotEmpty(str);
        return zzgb.zzd(this.zza, str);
    }
}
