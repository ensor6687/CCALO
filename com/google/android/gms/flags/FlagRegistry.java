package com.google.android.gms.flags;

import android.content.Context;
import com.google.android.gms.flags.Flag;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class FlagRegistry {
    private final Collection<Flag> zzg = new ArrayList();
    private final Collection<Flag.StringFlag> zzh = new ArrayList();
    private final Collection<Flag.StringFlag> zzi = new ArrayList();

    public static void initialize(Context context) {
        Singletons.zzd().initialize(context);
    }

    public final void zza(Flag flag) {
        this.zzg.add(flag);
    }
}
