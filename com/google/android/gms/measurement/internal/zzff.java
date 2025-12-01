package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.net.URL;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzff implements Runnable {
    final /* synthetic */ zzfg zza;
    private final URL zzb;
    private final byte[] zzc;
    private final zzfc zzd;
    private final String zze;
    private final Map zzf;

    public zzff(zzfg zzfgVar, String str, URL url, byte[] bArr, Map map, zzfc zzfcVar) {
        this.zza = zzfgVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(zzfcVar);
        this.zzb = url;
        this.zzc = bArr;
        this.zzd = zzfcVar;
        this.zze = str;
        this.zzf = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc A[Catch: all -> 0x00ce, LOOP:1: B:20:0x00b6->B:22:0x00bc, LOOP_END, TryCatch #4 {all -> 0x00ce, blocks: (B:19:0x00b4, B:20:0x00b6, B:22:0x00bc, B:23:0x00c0), top: B:76:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c6 A[Catch: all -> 0x00d5, IOException -> 0x00d7, TRY_ENTER, TRY_LEAVE, TryCatch #14 {IOException -> 0x00d7, all -> 0x00d5, blocks: (B:25:0x00c6, B:30:0x00d1, B:31:0x00d4), top: B:82:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c0 A[EDGE_INSN: B:90:0x00c0->B:23:0x00c0 BREAK  A[LOOP:1: B:20:0x00b6->B:22:0x00bc], SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzff.run():void");
    }
}
