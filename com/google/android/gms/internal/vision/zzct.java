package com.google.android.gms.internal.vision;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class zzct {
    private static final zzcu zzlq;
    private static final int zzlr;

    /* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
    public static final class zza extends zzcu {
        zza() {
        }

        @Override // com.google.android.gms.internal.vision.zzcu
        public final void zza(Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015 A[Catch: all -> 0x002d, TryCatch #1 {all -> 0x002d, blocks: (B:5:0x0007, B:7:0x000f, B:8:0x0015, B:10:0x001e, B:11:0x0024), top: B:24:0x0007 }] */
    static {
        /*
            r6 = 1
            java.lang.Integer r5 = zzbq()     // Catch: java.lang.Throwable -> L2a
            if (r5 == 0) goto L15
            int r1 = r5.intValue()     // Catch: java.lang.Throwable -> L2d
            r0 = 19
            if (r1 < r0) goto L15
            com.google.android.gms.internal.vision.zzcy r0 = new com.google.android.gms.internal.vision.zzcy     // Catch: java.lang.Throwable -> L2d
            r0.<init>()     // Catch: java.lang.Throwable -> L2d
            goto L66
        L15:
            java.lang.String r0 = "com.google.devtools.build.android.desugar.runtime.twr_disable_mimic"
            boolean r0 = java.lang.Boolean.getBoolean(r0)     // Catch: java.lang.Throwable -> L2d
            r0 = r0 ^ r6
            if (r0 == 0) goto L24
            com.google.android.gms.internal.vision.zzcx r0 = new com.google.android.gms.internal.vision.zzcx     // Catch: java.lang.Throwable -> L2d
            r0.<init>()     // Catch: java.lang.Throwable -> L2d
            goto L66
        L24:
            com.google.android.gms.internal.vision.zzct$zza r0 = new com.google.android.gms.internal.vision.zzct$zza     // Catch: java.lang.Throwable -> L2d
            r0.<init>()     // Catch: java.lang.Throwable -> L2d
            goto L66
        L2a:
            r4 = move-exception
            r5 = 0
            goto L2e
        L2d:
            r4 = move-exception
        L2e:
            java.io.PrintStream r3 = java.lang.System.err
            java.lang.Class<com.google.android.gms.internal.vision.zzct$zza> r0 = com.google.android.gms.internal.vision.zzct.zza.class
            java.lang.String r2 = r0.getName()
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r0 = r0.length()
            int r0 = r0 + 132
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "An error has occured when initializing the try-with-resources desuguring strategy. The default strategy "
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r1 = r0.append(r2)
            java.lang.String r0 = "will be used. The error is: "
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r3.println(r0)
            java.io.PrintStream r0 = java.lang.System.err
            r4.printStackTrace(r0)
            com.google.android.gms.internal.vision.zzct$zza r0 = new com.google.android.gms.internal.vision.zzct$zza
            r0.<init>()
        L66:
            com.google.android.gms.internal.vision.zzct.zzlq = r0
            if (r5 != 0) goto L6d
        L6a:
            com.google.android.gms.internal.vision.zzct.zzlr = r6
            return
        L6d:
            int r6 = r5.intValue()
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzct.<clinit>():void");
    }

    public static void zza(Throwable th) {
        zzlq.zza(th);
    }

    private static Integer zzbq() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e) {
            System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(System.err);
            return null;
        }
    }
}
