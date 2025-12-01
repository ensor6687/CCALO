package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzlg implements zzls {
    final /* synthetic */ zzll zza;

    zzlg(zzll zzllVar) {
        this.zza = zzllVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzls
    public final void zza(String str, String str2, Bundle bundle) throws IllegalStateException {
        if (!TextUtils.isEmpty(str)) {
            this.zza.zzaz().zzp(new zzlf(this, str, "_err", bundle));
            return;
        }
        zzll zzllVar = this.zza;
        if (zzllVar.zzn != null) {
            zzllVar.zzn.zzay().zzd().zzb("AppId not known when logging event", "_err");
        }
    }
}
