package com.google.android.gms.internal.vision;

import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzcx extends zzcu {
    private final zzcv zzlw = new zzcv();

    zzcx() {
    }

    @Override // com.google.android.gms.internal.vision.zzcu
    public final void zza(Throwable th) {
        th.printStackTrace();
        List<Throwable> listZza = this.zzlw.zza(th, false);
        if (listZza == null) {
            return;
        }
        synchronized (listZza) {
            for (Throwable th2 : listZza) {
                System.err.print("Suppressed: ");
                th2.printStackTrace();
            }
        }
    }
}
