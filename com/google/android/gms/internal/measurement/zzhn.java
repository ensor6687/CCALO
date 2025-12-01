package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzhn {
    static volatile zzid zza = zzid.zzc();
    private static final Object zzb = new Object();

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #1 {, blocks: (B:12:0x0035, B:14:0x003d, B:15:0x0049, B:17:0x004b, B:19:0x0057, B:20:0x005b, B:21:0x0061, B:32:0x0089, B:33:0x0093, B:24:0x0069, B:28:0x0079, B:30:0x007f), top: B:42:0x0035 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean zza(android.content.Context r6, android.net.Uri r7) {
        /*
            java.lang.String r1 = r7.getAuthority()
            java.lang.String r0 = "com.google.android.gms.phenotype"
            boolean r0 = r0.equals(r1)
            r4 = 0
            if (r0 != 0) goto L1d
            java.lang.String r2 = "PhenotypeClientHelper"
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."
            java.lang.String r0 = r1.concat(r0)
            android.util.Log.e(r2, r0)
            return r4
        L1d:
            com.google.android.gms.internal.measurement.zzid r0 = com.google.android.gms.internal.measurement.zzhn.zza
            boolean r0 = r0.zzb()
            if (r0 == 0) goto L32
            com.google.android.gms.internal.measurement.zzid r0 = com.google.android.gms.internal.measurement.zzhn.zza
            java.lang.Object r0 = r0.zza()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L32:
            java.lang.Object r5 = com.google.android.gms.internal.measurement.zzhn.zzb
            monitor-enter(r5)
            com.google.android.gms.internal.measurement.zzid r0 = com.google.android.gms.internal.measurement.zzhn.zza     // Catch: java.lang.Throwable -> La1
            boolean r0 = r0.zzb()     // Catch: java.lang.Throwable -> La1
            if (r0 == 0) goto L4b
            com.google.android.gms.internal.measurement.zzid r0 = com.google.android.gms.internal.measurement.zzhn.zza     // Catch: java.lang.Throwable -> La1
            java.lang.Object r0 = r0.zza()     // Catch: java.lang.Throwable -> La1
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> La1
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> La1
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La1
            return r0
        L4b:
            java.lang.String r1 = "com.google.android.gms"
            java.lang.String r0 = r6.getPackageName()     // Catch: java.lang.Throwable -> La1
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> La1
            if (r0 == 0) goto L69
        L57:
            android.content.pm.PackageManager r1 = r6.getPackageManager()     // Catch: java.lang.Throwable -> La1
            java.lang.String r0 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r0 = r1.getApplicationInfo(r0, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L89 java.lang.Throwable -> La1
            int r0 = r0.flags     // Catch: java.lang.Throwable -> La1
            r0 = r0 & 129(0x81, float:1.81E-43)
            if (r0 == 0) goto L89
            r4 = 1
            goto L89
        L69:
            android.content.pm.PackageManager r3 = r6.getPackageManager()     // Catch: java.lang.Throwable -> La1
            java.lang.String r2 = "com.google.android.gms.phenotype"
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> La1
            r0 = 29
            if (r1 >= r0) goto L77
            r0 = r4
            goto L79
        L77:
            r0 = 268435456(0x10000000, float:2.524355E-29)
        L79:
            android.content.pm.ProviderInfo r0 = r3.resolveContentProvider(r2, r0)     // Catch: java.lang.Throwable -> La1
            if (r0 == 0) goto L89
            java.lang.String r1 = "com.google.android.gms"
            java.lang.String r0 = r0.packageName     // Catch: java.lang.Throwable -> La1
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> La1
            if (r0 != 0) goto L57
        L89:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> La1
            com.google.android.gms.internal.measurement.zzid r0 = com.google.android.gms.internal.measurement.zzid.zzd(r0)     // Catch: java.lang.Throwable -> La1
            com.google.android.gms.internal.measurement.zzhn.zza = r0     // Catch: java.lang.Throwable -> La1
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La1
            com.google.android.gms.internal.measurement.zzid r0 = com.google.android.gms.internal.measurement.zzhn.zza
            java.lang.Object r0 = r0.zza()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        La1:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La1
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhn.zza(android.content.Context, android.net.Uri):boolean");
    }
}
