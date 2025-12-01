package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.net.URL;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzis implements Runnable {
    final /* synthetic */ zzit zza;
    private final URL zzb;
    private final String zzc;
    private final zzgi zzd;

    public zzis(zzit zzitVar, String str, URL url, byte[] bArr, Map map, zzgi zzgiVar, byte[] bArr2) {
        this.zza = zzitVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzgiVar);
        this.zzb = url;
        this.zzd = zzgiVar;
        this.zzc = str;
    }

    private final void zzb(final int i, final Exception exc, final byte[] bArr, final Map map) throws IllegalStateException {
        this.zza.zzs.zzaz().zzp(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzir
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(i, exc, bArr, map);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            r9 = this;
            com.google.android.gms.measurement.internal.zzit r0 = r9.zza
            r0.zzax()
            r8 = 0
            r6 = 0
            com.google.android.gms.measurement.internal.zzit r1 = r9.zza     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            java.net.URL r0 = r9.zzb     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            java.net.URLConnection r7 = r0.openConnection()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            boolean r0 = r7 instanceof java.net.HttpURLConnection     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            if (r0 == 0) goto L76
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            r7.setDefaultUseCaches(r8)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            com.google.android.gms.measurement.internal.zzgk r0 = r1.zzs     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            r0.zzf()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            r0 = 60000(0xea60, float:8.4078E-41)
            r7.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            com.google.android.gms.measurement.internal.zzgk r0 = r1.zzs     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            r0.zzf()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            r0 = 61000(0xee48, float:8.5479E-41)
            r7.setReadTimeout(r0)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            r7.setInstanceFollowRedirects(r8)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            r0 = 1
            r7.setDoInput(r0)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            int r5 = r7.getResponseCode()     // Catch: java.lang.Throwable -> L82 java.io.IOException -> L94
            java.util.Map r4 = r7.getHeaderFields()     // Catch: java.lang.Throwable -> L70 java.io.IOException -> L73
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L66
            r3.<init>()     // Catch: java.lang.Throwable -> L66
            java.io.InputStream r2 = r7.getInputStream()     // Catch: java.lang.Throwable -> L66
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r0]     // Catch: java.lang.Throwable -> L69
        L4a:
            int r0 = r2.read(r1)     // Catch: java.lang.Throwable -> L69
            if (r0 <= 0) goto L54
            r3.write(r1, r8, r0)     // Catch: java.lang.Throwable -> L69
            goto L4a
        L54:
            byte[] r0 = r3.toByteArray()     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L5d
            r2.close()     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L98
        L5d:
            if (r7 == 0) goto L62
            r7.disconnect()
        L62:
            r9.zzb(r5, r6, r0, r4)
            return
        L66:
            r0 = move-exception
            r2 = r6
            goto L6a
        L69:
            r0 = move-exception
        L6a:
            if (r2 == 0) goto L6f
            r2.close()     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L98
        L6f:
            throw r0     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L98
        L70:
            r0 = move-exception
            r4 = r6
            goto L87
        L73:
            r0 = move-exception
            r4 = r6
            goto L99
        L76:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            java.lang.String r0 = "Failed to obtain HTTP connection"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
            throw r1     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L90
        L7e:
            r0 = move-exception
            r7 = r6
            r4 = r7
            goto L84
        L82:
            r0 = move-exception
            r4 = r6
        L84:
            r5 = r8
            goto L87
        L86:
            r0 = move-exception
        L87:
            if (r7 == 0) goto L8c
            r7.disconnect()
        L8c:
            r9.zzb(r5, r6, r6, r4)
            throw r0
        L90:
            r0 = move-exception
            r7 = r6
            r4 = r7
            goto L96
        L94:
            r0 = move-exception
            r4 = r6
        L96:
            r5 = r8
            goto L99
        L98:
            r0 = move-exception
        L99:
            if (r7 == 0) goto L9e
            r7.disconnect()
        L9e:
            r9.zzb(r5, r0, r6, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzis.run():void");
    }

    final /* synthetic */ void zza(int i, Exception exc, byte[] bArr, Map map) {
        zzgi zzgiVar = this.zzd;
        zzgiVar.zza.zzC(this.zzc, i, exc, bArr, map);
    }
}
