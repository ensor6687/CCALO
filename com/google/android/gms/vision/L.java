package com.google.android.gms.vision;

import android.util.Log;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class L {
    public static boolean isLoggable(int i) {
        return 4 <= i;
    }

    public static int zza(String str, Object... objArr) {
        if (isLoggable(2)) {
            return Log.v("Vision", String.format(str, objArr));
        }
        return 0;
    }

    public static int zza(Throwable th, String str, Object... objArr) {
        if (!isLoggable(6)) {
            return 0;
        }
        if (isLoggable(3)) {
            return Log.e("Vision", String.format(str, objArr), th);
        }
        String str2 = String.format(str, objArr);
        String strValueOf = String.valueOf(th);
        return Log.e("Vision", new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(strValueOf).length()).append(str2).append(": ").append(strValueOf).toString());
    }

    public static int zzb(String str, Object... objArr) {
        if (isLoggable(3)) {
            return Log.d("Vision", String.format(str, objArr));
        }
        return 0;
    }

    public static int zzc(String str, Object... objArr) {
        if (isLoggable(6)) {
            return Log.e("Vision", String.format(str, objArr));
        }
        return 0;
    }
}
