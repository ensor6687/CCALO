package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzm extends zzn {
    private final /* synthetic */ zzl zzag;

    zzm(zzl zzlVar) {
        this.zzag = zzlVar;
    }

    @Override // com.google.android.gms.internal.auth.zzn, com.google.android.gms.auth.account.zza
    public final void zza(boolean z) {
        this.zzag.setResult((zzl) new zzq(z ? Status.RESULT_SUCCESS : zzh.zzad));
    }
}
