package com.google.android.gms.internal.clearcut;

import android.content.Context;
import android.os.UserManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class zzaa {
    private static volatile UserManager zzdc = null;
    private static volatile boolean zzdd = !zzf();

    private zzaa() {
    }

    public static boolean zze(Context context) {
        return zzf() && !zzf(context);
    }

    private static boolean zzf() {
        return true;
    }

    private static boolean zzf(Context context) {
        boolean zIsUserUnlocked = zzdd;
        if (!zIsUserUnlocked) {
            UserManager userManager = zzdc;
            if (userManager == null) {
                synchronized (zzaa.class) {
                    userManager = zzdc;
                    if (userManager == null) {
                        userManager = (UserManager) context.getSystemService(UserManager.class);
                        zzdc = userManager;
                        if (userManager == null) {
                            zzdd = true;
                            return true;
                        }
                    }
                }
            }
            zIsUserUnlocked = userManager.isUserUnlocked();
            zzdd = zIsUserUnlocked;
            if (zIsUserUnlocked) {
                zzdc = null;
            }
        }
        return zIsUserUnlocked;
    }
}
