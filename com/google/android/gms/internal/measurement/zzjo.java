package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzjo {
    static final zzjo zza = new zzjo(true);
    private static volatile boolean zzb = false;
    private static volatile zzjo zzc = null;
    private static volatile zzjo zzd = null;
    private final Map zze;

    zzjo() {
        this.zze = new HashMap();
    }

    public static zzjo zza() {
        zzjo zzjoVar = zzc;
        if (zzjoVar == null) {
            synchronized (zzjo.class) {
                zzjoVar = zzc;
                if (zzjoVar == null) {
                    zzjoVar = zza;
                    zzc = zzjoVar;
                }
            }
        }
        return zzjoVar;
    }

    public final zzka zzc(zzlj zzljVar, int i) {
        return (zzka) this.zze.get(new zzjn(zzljVar, i));
    }

    zzjo(boolean z) {
        this.zze = Collections.emptyMap();
    }

    public static zzjo zzb() {
        zzjo zzjoVar = zzd;
        if (zzjoVar != null) {
            return zzjoVar;
        }
        synchronized (zzjo.class) {
            zzjo zzjoVar2 = zzd;
            if (zzjoVar2 != null) {
                return zzjoVar2;
            }
            zzjo zzjoVarZzb = zzjw.zzb(zzjo.class);
            zzd = zzjoVarZzb;
            return zzjoVarZzb;
        }
    }
}
