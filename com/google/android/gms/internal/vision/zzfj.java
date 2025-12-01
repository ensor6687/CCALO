package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzfj {
    private static final Class<?> zzte = zzee();

    private static Class<?> zzee() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzfk zzef() {
        if (zzte != null) {
            try {
                return zzp("newInstance");
            } catch (Exception unused) {
            }
        }
        return new zzfk();
    }

    public static zzfk zzeg() {
        if (zzte != null) {
            try {
                return zzp("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return zzfk.zzti;
    }

    static zzfk zzeh() {
        zzfk zzfkVarZzp;
        if (zzte != null) {
            try {
                zzfkVarZzp = zzp("loadGeneratedRegistry");
            } catch (Exception unused) {
            }
        } else {
            zzfkVarZzp = null;
        }
        if (zzfkVarZzp == null) {
            zzfkVarZzp = zzfk.zzeh();
        }
        return zzfkVarZzp == null ? zzeg() : zzfkVarZzp;
    }

    private static final zzfk zzp(String str) throws Exception {
        return (zzfk) zzte.getDeclaredMethod(str, new Class[0]).invoke(null, new Object[0]);
    }
}
