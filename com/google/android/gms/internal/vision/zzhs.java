package com.google.android.gms.internal.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzhs {
    private static final zzhs zzzw = new zzhs();
    private final zzhx zzzx;
    private final ConcurrentMap<Class<?>, zzhw<?>> zzzy = new ConcurrentHashMap();

    private zzhs() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        zzhx zzhxVarZzr = null;
        for (int i = 0; i <= 0; i++) {
            zzhxVarZzr = zzr(strArr[0]);
            if (zzhxVarZzr != null) {
                break;
            }
        }
        this.zzzx = zzhxVarZzr == null ? new zzgu() : zzhxVarZzr;
    }

    public static zzhs zzgl() {
        return zzzw;
    }

    private static zzhx zzr(String str) {
        try {
            return (zzhx) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final <T> zzhw<T> zzf(Class<T> cls) {
        zzga.zza(cls, "messageType");
        zzhw<T> zzhwVar = (zzhw) this.zzzy.get(cls);
        if (zzhwVar != null) {
            return zzhwVar;
        }
        zzhw<T> zzhwVarZze = this.zzzx.zze(cls);
        zzga.zza(cls, "messageType");
        zzga.zza(zzhwVarZze, "schema");
        zzhw<T> zzhwVar2 = (zzhw) this.zzzy.putIfAbsent(cls, zzhwVarZze);
        return zzhwVar2 != null ? zzhwVar2 : zzhwVarZze;
    }

    public final <T> zzhw<T> zzs(T t) {
        return zzf(t.getClass());
    }
}
