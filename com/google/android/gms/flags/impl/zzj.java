package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzj {
    private static SharedPreferences zzw = null;

    public static SharedPreferences zza(Context context) throws Exception {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            if (zzw == null) {
                zzw = (SharedPreferences) com.google.android.gms.internal.flags.zze.zza(new zzk(context));
            }
            sharedPreferences = zzw;
        }
        return sharedPreferences;
    }
}
