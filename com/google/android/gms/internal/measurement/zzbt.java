package com.google.android.gms.internal.measurement;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.os.UserHandle;
import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzbt {
    private static final Method zza;
    private static final Method zzb;

    static {
        Method declaredMethod;
        Method declaredMethod2 = null;
        try {
            declaredMethod = JobScheduler.class.getDeclaredMethod("scheduleAsPackage", JobInfo.class, String.class, Integer.TYPE, String.class);
        } catch (NoSuchMethodException unused) {
            if (Log.isLoggable("JobSchedulerCompat", 6)) {
                Log.e("JobSchedulerCompat", "No scheduleAsPackage method available, falling back to schedule");
            }
            declaredMethod = null;
        }
        zza = declaredMethod;
        try {
            declaredMethod2 = UserHandle.class.getDeclaredMethod("myUserId", new Class[0]);
        } catch (NoSuchMethodException unused2) {
            if (Log.isLoggable("JobSchedulerCompat", 6)) {
                Log.e("JobSchedulerCompat", "No myUserId method available");
            }
        }
        zzb = declaredMethod2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int zza(android.content.Context r5, android.app.job.JobInfo r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "jobscheduler"
            java.lang.Object r4 = r5.getSystemService(r0)
            android.app.job.JobScheduler r4 = (android.app.job.JobScheduler) r4
            r4.getClass()
            java.lang.reflect.Method r0 = com.google.android.gms.internal.measurement.zzbt.zza
            if (r0 == 0) goto L17
            java.lang.String r0 = "android.permission.UPDATE_DEVICE_STATS"
            int r0 = r5.checkSelfPermission(r0)
            if (r0 == 0) goto L1c
        L17:
            int r0 = r4.schedule(r6)
            return r0
        L1c:
            java.lang.reflect.Method r2 = com.google.android.gms.internal.measurement.zzbt.zzb
            r5 = 0
            if (r2 == 0) goto L43
            java.lang.Class<android.os.UserHandle> r1 = android.os.UserHandle.class
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.IllegalAccessException -> L32 java.lang.reflect.InvocationTargetException -> L34
            java.lang.Object r0 = r2.invoke(r1, r0)     // Catch: java.lang.IllegalAccessException -> L32 java.lang.reflect.InvocationTargetException -> L34
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.IllegalAccessException -> L32 java.lang.reflect.InvocationTargetException -> L34
            if (r0 == 0) goto L43
            int r0 = r0.intValue()     // Catch: java.lang.IllegalAccessException -> L32 java.lang.reflect.InvocationTargetException -> L34
            goto L44
        L32:
            r2 = move-exception
            goto L35
        L34:
            r2 = move-exception
        L35:
            r0 = 6
            java.lang.String r1 = "JobSchedulerCompat"
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto L43
            java.lang.String r0 = "myUserId invocation illegal"
            android.util.Log.e(r1, r0, r2)
        L43:
            r0 = r5
        L44:
            java.lang.reflect.Method r3 = com.google.android.gms.internal.measurement.zzbt.zza
            java.lang.String r1 = "com.google.android.gms"
            java.lang.String r2 = "UploadAlarm"
            if (r3 == 0) goto L69
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.IllegalAccessException -> L61 java.lang.reflect.InvocationTargetException -> L63
            java.lang.Object[] r0 = new java.lang.Object[]{r6, r1, r0, r2}     // Catch: java.lang.IllegalAccessException -> L61 java.lang.reflect.InvocationTargetException -> L63
            java.lang.Object r0 = r3.invoke(r4, r0)     // Catch: java.lang.IllegalAccessException -> L61 java.lang.reflect.InvocationTargetException -> L63
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.IllegalAccessException -> L61 java.lang.reflect.InvocationTargetException -> L63
            if (r0 == 0) goto L6d
            int r5 = r0.intValue()     // Catch: java.lang.IllegalAccessException -> L61 java.lang.reflect.InvocationTargetException -> L63
            goto L6d
        L61:
            r1 = move-exception
            goto L64
        L63:
            r1 = move-exception
        L64:
            java.lang.String r0 = "error calling scheduleAsPackage"
            android.util.Log.e(r2, r0, r1)
        L69:
            int r5 = r4.schedule(r6)
        L6d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzbt.zza(android.content.Context, android.app.job.JobInfo, java.lang.String, java.lang.String):int");
    }
}
