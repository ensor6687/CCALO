package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteDatabase;
import java.io.File;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzan {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075 A[Catch: SQLiteException -> 0x00d3, TryCatch #2 {SQLiteException -> 0x00d3, blocks: (B:18:0x0045, B:20:0x0066, B:22:0x0075, B:24:0x007d, B:25:0x0080, B:26:0x009e, B:29:0x00a3, B:31:0x00a6, B:33:0x00ae, B:34:0x00b5, B:35:0x00b8, B:37:0x00be, B:40:0x00cf, B:41:0x00d2, B:19:0x005f), top: B:53:0x0045, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3 A[Catch: SQLiteException -> 0x00d3, LOOP:1: B:29:0x00a3->B:34:0x00b5, LOOP_START, PHI: r1
  0x00a3: PHI (r1v4 int) = (r1v1 int), (r1v5 int) binds: [B:28:0x00a1, B:34:0x00b5] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {SQLiteException -> 0x00d3, blocks: (B:18:0x0045, B:20:0x0066, B:22:0x0075, B:24:0x007d, B:25:0x0080, B:26:0x009e, B:29:0x00a3, B:31:0x00a6, B:33:0x00ae, B:34:0x00b5, B:35:0x00b8, B:37:0x00be, B:40:0x00cf, B:41:0x00d2, B:19:0x005f), top: B:53:0x0045, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be A[Catch: SQLiteException -> 0x00d3, TryCatch #2 {SQLiteException -> 0x00d3, blocks: (B:18:0x0045, B:20:0x0066, B:22:0x0075, B:24:0x007d, B:25:0x0080, B:26:0x009e, B:29:0x00a3, B:31:0x00a6, B:33:0x00ae, B:34:0x00b5, B:35:0x00b8, B:37:0x00be, B:40:0x00cf, B:41:0x00d2, B:19:0x005f), top: B:53:0x0045, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void zza(com.google.android.gms.measurement.internal.zzfa r16, android.database.sqlite.SQLiteDatabase r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String[] r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzan.zza(com.google.android.gms.measurement.internal.zzfa, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    static void zzb(zzfa zzfaVar, SQLiteDatabase sQLiteDatabase) {
        if (zzfaVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            zzfaVar.zzk().zza("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            zzfaVar.zzk().zza("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            zzfaVar.zzk().zza("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        zzfaVar.zzk().zza("Failed to turn on database write permission for owner");
    }
}
