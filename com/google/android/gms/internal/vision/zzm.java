package com.google.android.gms.internal.vision;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzm<T> {
    private static String PREFIX = "com.google.android.gms.vision.dynamite";
    private final String tag;
    private final String zzdh;
    private final String zzdi;
    private T zzdk;
    private final Context zze;
    private final Object lock = new Object();
    private boolean zzdj = false;

    public zzm(Context context, String str, String str2) {
        this.zze = context;
        this.tag = str;
        String str3 = PREFIX;
        this.zzdh = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length()).append(str3).append(".").append(str2).toString();
        this.zzdi = PREFIX;
    }

    public final boolean isOperational() {
        return zzq() != null;
    }

    protected abstract T zza(DynamiteModule dynamiteModule, Context context) throws RemoteException, DynamiteModule.LoadingException;

    protected abstract void zzm() throws RemoteException;

    public final void zzp() {
        synchronized (this.lock) {
            if (this.zzdk == null) {
                return;
            }
            try {
                zzm();
            } catch (RemoteException e) {
                Log.e(this.tag, "Could not finalize native handle", e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final T zzq() {
        /*
            r4 = this;
            java.lang.Object r2 = r4.lock
            monitor-enter(r2)
            T r0 = r4.zzdk     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L9
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            return r0
        L9:
            android.content.Context r3 = r4.zze     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L14 android.os.RemoteException -> L3a java.lang.Throwable -> L69
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy r1 = com.google.android.gms.dynamite.DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L14 android.os.RemoteException -> L3a java.lang.Throwable -> L69
            java.lang.String r0 = r4.zzdh     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L14 android.os.RemoteException -> L3a java.lang.Throwable -> L69
            com.google.android.gms.dynamite.DynamiteModule r1 = com.google.android.gms.dynamite.DynamiteModule.load(r3, r1, r0)     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L14 android.os.RemoteException -> L3a java.lang.Throwable -> L69
            goto L2f
        L14:
            java.lang.String r1 = r4.tag     // Catch: android.os.RemoteException -> L3a com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L3c java.lang.Throwable -> L69
            java.lang.String r0 = "Cannot load feature, fall back to load whole module."
            android.util.Log.d(r1, r0)     // Catch: android.os.RemoteException -> L3a com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L3c java.lang.Throwable -> L69
            android.content.Context r3 = r4.zze     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L26 android.os.RemoteException -> L3a java.lang.Throwable -> L69
            com.google.android.gms.dynamite.DynamiteModule$VersionPolicy r1 = com.google.android.gms.dynamite.DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L26 android.os.RemoteException -> L3a java.lang.Throwable -> L69
            java.lang.String r0 = r4.zzdi     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L26 android.os.RemoteException -> L3a java.lang.Throwable -> L69
            com.google.android.gms.dynamite.DynamiteModule r1 = com.google.android.gms.dynamite.DynamiteModule.load(r3, r1, r0)     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L26 android.os.RemoteException -> L3a java.lang.Throwable -> L69
            goto L2f
        L26:
            r3 = move-exception
            java.lang.String r1 = r4.tag     // Catch: android.os.RemoteException -> L3a com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L3c java.lang.Throwable -> L69
            java.lang.String r0 = "Error Loading module"
            android.util.Log.e(r1, r0, r3)     // Catch: android.os.RemoteException -> L3a com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L3c java.lang.Throwable -> L69
            r1 = 0
        L2f:
            if (r1 == 0) goto L44
            android.content.Context r0 = r4.zze     // Catch: android.os.RemoteException -> L3a com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L3c java.lang.Throwable -> L69
            java.lang.Object r0 = r4.zza(r1, r0)     // Catch: android.os.RemoteException -> L3a com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L3c java.lang.Throwable -> L69
            r4.zzdk = r0     // Catch: android.os.RemoteException -> L3a com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L3c java.lang.Throwable -> L69
            goto L44
        L3a:
            r3 = move-exception
            goto L3d
        L3c:
            r3 = move-exception
        L3d:
            java.lang.String r1 = r4.tag     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = "Error creating remote native handle"
            android.util.Log.e(r1, r0, r3)     // Catch: java.lang.Throwable -> L69
        L44:
            boolean r1 = r4.zzdj     // Catch: java.lang.Throwable -> L69
            if (r1 != 0) goto L5a
            T r0 = r4.zzdk     // Catch: java.lang.Throwable -> L69
            if (r0 != 0) goto L5a
            java.lang.String r1 = r4.tag     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = "Native handle not yet available. Reverting to no-op handle."
            android.util.Log.w(r1, r0)     // Catch: java.lang.Throwable -> L69
            r0 = 1
            r4.zzdj = r0     // Catch: java.lang.Throwable -> L69
        L56:
            T r0 = r4.zzdk     // Catch: java.lang.Throwable -> L69
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            goto L68
        L5a:
            if (r1 == 0) goto L56
            T r0 = r4.zzdk     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L56
            java.lang.String r1 = r4.tag     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = "Native handle is now available."
            android.util.Log.w(r1, r0)     // Catch: java.lang.Throwable -> L69
            goto L56
        L68:
            return r0
        L69:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L69
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzm.zzq():java.lang.Object");
    }
}
