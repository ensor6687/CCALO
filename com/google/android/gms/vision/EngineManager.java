package com.google.android.gms.vision;

import android.content.Context;
import android.util.Pair;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class EngineManager {
    private static final ConcurrentMap<Pair<String, String>, EngineManager> zzai = new ConcurrentHashMap();
    private final String zzaj;

    private EngineManager(String str, String str2) {
        str2 = str2.startsWith("lib") ? str2.substring(3) : str2;
        this.zzaj = str2.endsWith(".so") ? str2.substring(0, str2.length() - 3) : str2;
    }

    public static EngineManager zza(String str, String str2) {
        Pair<String, String> pairCreate = Pair.create(str, str2);
        ConcurrentMap<Pair<String, String>, EngineManager> concurrentMap = zzai;
        if (concurrentMap.get(pairCreate) != null) {
            return concurrentMap.get(pairCreate);
        }
        concurrentMap.putIfAbsent(pairCreate, new EngineManager(str, str2));
        return concurrentMap.get(pairCreate);
    }

    public static File zzc(Context context) {
        return new File("assets/");
    }

    public final synchronized boolean zza(Context context) {
        System.loadLibrary(this.zzaj);
        return true;
    }

    public final synchronized void zzb(Context context) {
        throw new UnsupportedOperationException("SDK might not contain correct files, please re-download.");
    }
}
