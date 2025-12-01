package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzaa extends zzkz {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    zzaa(zzll zzllVar) {
        super(zzllVar);
    }

    private final zzu zzd(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzu) this.zzc.get(num);
        }
        zzu zzuVar = new zzu(this, this.zza, null);
        this.zzc.put(num, zzuVar);
        return zzuVar;
    }

    private final boolean zzf(int i, int i2) {
        zzu zzuVar = (zzu) this.zzc.get(Integer.valueOf(i));
        if (zzuVar == null) {
            return false;
        }
        return zzuVar.zze.get(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x041a, code lost:
    
        r7 = r45.zzs.zzay().zzk();
        r6 = com.google.android.gms.measurement.internal.zzfa.zzn(r45.zza);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x042e, code lost:
    
        if (r9.zzj() == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0430, code lost:
    
        r1 = java.lang.Integer.valueOf(r9.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0438, code lost:
    
        r7.zzc("Invalid property filter ID. appId, id", r6, java.lang.String.valueOf(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x044d, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01be A[Catch: SQLiteException -> 0x0212, all -> 0x0ac7, TryCatch #23 {all -> 0x0ac7, blocks: (B:52:0x01b8, B:54:0x01be, B:55:0x01c3, B:56:0x01c8, B:57:0x01d2, B:58:0x01e2, B:62:0x0202, B:60:0x01eb, B:61:0x01fb, B:74:0x0216), top: B:427:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c3 A[Catch: SQLiteException -> 0x0212, all -> 0x0ac7, TryCatch #23 {all -> 0x0ac7, blocks: (B:52:0x01b8, B:54:0x01be, B:55:0x01c3, B:56:0x01c8, B:57:0x01d2, B:58:0x01e2, B:62:0x0202, B:60:0x01eb, B:61:0x01fb, B:74:0x0216), top: B:427:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02f3  */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v59, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v32, types: [com.google.android.gms.measurement.internal.zzey] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27, types: [android.database.sqlite.SQLiteException] */
    /* JADX WARN: Type inference failed for: r7v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30, types: [android.database.sqlite.SQLiteException] */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final java.util.List zza(java.lang.String r46, java.util.List r47, java.util.List r48, java.lang.Long r49, java.lang.Long r50) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2776
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzaa.zza(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long):java.util.List");
    }

    @Override // com.google.android.gms.measurement.internal.zzkz
    protected final boolean zzb() {
        return false;
    }
}
