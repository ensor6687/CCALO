package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzfy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class zzfk {
    private static volatile boolean zztf = false;
    private static volatile zzfk zzth = null;
    private final Map<zza, zzfy.zzf<?, ?>> zztj;
    private static final Class<?> zztg = zzei();
    static final zzfk zzti = new zzfk(true);

    public static final class zza {
        private final int number;
        private final Object object;

        zza(Object obj, int i) {
            this.object = obj;
            this.number = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.object == zzaVar.object && this.number == zzaVar.number;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.object) * 65535) + this.number;
        }
    }

    zzfk() {
        this.zztj = new HashMap();
    }

    private zzfk(boolean z) {
        this.zztj = Collections.emptyMap();
    }

    static zzfk zzeh() {
        return zzfw.zza(zzfk.class);
    }

    private static Class<?> zzei() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzfk zzej() {
        return zzfj.zzef();
    }

    public static zzfk zzek() {
        return zzfj.zzeg();
    }

    public static zzfk zzel() {
        zzfk zzfkVarZzeh = zzth;
        if (zzfkVarZzeh == null) {
            synchronized (zzfk.class) {
                zzfkVarZzeh = zzth;
                if (zzfkVarZzeh == null) {
                    zzfkVarZzeh = zzfj.zzeh();
                    zzth = zzfkVarZzeh;
                }
            }
        }
        return zzfkVarZzeh;
    }

    public final <ContainingType extends zzhf> zzfy.zzf<ContainingType, ?> zza(ContainingType containingtype, int i) {
        return (zzfy.zzf) this.zztj.get(new zza(containingtype, i));
    }

    public final void zza(zzfy.zzf<?, ?> zzfVar) {
        this.zztj.put(new zza(zzfVar.zzwu, zzfVar.zzww.number), zzfVar);
    }
}
