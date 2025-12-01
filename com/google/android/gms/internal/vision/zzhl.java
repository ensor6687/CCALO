package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzhl<T> implements zzhw<T> {
    private final zzhf zzzh;
    private final boolean zzzi;
    private final zzio<?, ?> zzzr;
    private final zzfl<?> zzzs;

    private zzhl(zzio<?, ?> zzioVar, zzfl<?> zzflVar, zzhf zzhfVar) {
        this.zzzr = zzioVar;
        this.zzzi = zzflVar.zze(zzhfVar);
        this.zzzs = zzflVar;
        this.zzzh = zzhfVar;
    }

    static <T> zzhl<T> zza(zzio<?, ?> zzioVar, zzfl<?> zzflVar, zzhf zzhfVar) {
        return new zzhl<>(zzioVar, zzflVar, zzhfVar);
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final boolean equals(T t, T t2) {
        if (!this.zzzr.zzt(t).equals(this.zzzr.zzt(t2))) {
            return false;
        }
        if (this.zzzi) {
            return this.zzzs.zzc(t).equals(this.zzzs.zzc(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final int hashCode(T t) {
        int iHashCode = this.zzzr.zzt(t).hashCode();
        return this.zzzi ? (iHashCode * 53) + this.zzzs.zzc(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final T newInstance() {
        return (T) this.zzzh.zzfa().zzff();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[LOOP:0: B:44:0x000c->B:52:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.vision.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r11, com.google.android.gms.internal.vision.zzhv r12, com.google.android.gms.internal.vision.zzfk r13) throws java.io.IOException {
        /*
            r10 = this;
            com.google.android.gms.internal.vision.zzio<?, ?> r5 = r10.zzzr
            com.google.android.gms.internal.vision.zzfl<?> r7 = r10.zzzs
            java.lang.Object r4 = r5.zzu(r11)
            com.google.android.gms.internal.vision.zzfp r6 = r7.zzd(r11)
        Lc:
            int r0 = r12.zzcn()     // Catch: java.lang.Throwable -> L8e
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r1) goto L19
            r5.zzf(r11, r4)
            return
        L19:
            int r2 = r12.getTag()     // Catch: java.lang.Throwable -> L8e
            r0 = 11
            if (r2 == r0) goto L3e
            r1 = r2 & 7
            r0 = 2
            if (r1 != r0) goto L39
            com.google.android.gms.internal.vision.zzhf r1 = r10.zzzh     // Catch: java.lang.Throwable -> L8e
            int r0 = r2 >>> 3
            java.lang.Object r0 = r7.zza(r13, r1, r0)     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L34
            r7.zza(r12, r0, r13, r6)     // Catch: java.lang.Throwable -> L8e
            goto L82
        L34:
            boolean r0 = r5.zza(r4, r12)     // Catch: java.lang.Throwable -> L8e
            goto L83
        L39:
            boolean r0 = r12.zzco()     // Catch: java.lang.Throwable -> L8e
            goto L83
        L3e:
            r8 = 0
            r3 = 0
            r2 = r8
        L41:
            int r0 = r12.zzcn()     // Catch: java.lang.Throwable -> L8e
            if (r0 == r1) goto L6f
            int r9 = r12.getTag()     // Catch: java.lang.Throwable -> L8e
            r0 = 16
            if (r9 != r0) goto L5a
            int r3 = r12.zzcx()     // Catch: java.lang.Throwable -> L8e
            com.google.android.gms.internal.vision.zzhf r0 = r10.zzzh     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r8 = r7.zza(r13, r0, r3)     // Catch: java.lang.Throwable -> L8e
            goto L41
        L5a:
            r0 = 26
            if (r9 != r0) goto L69
            if (r8 == 0) goto L64
            r7.zza(r12, r8, r13, r6)     // Catch: java.lang.Throwable -> L8e
            goto L41
        L64:
            com.google.android.gms.internal.vision.zzeo r2 = r12.zzcw()     // Catch: java.lang.Throwable -> L8e
            goto L41
        L69:
            boolean r0 = r12.zzco()     // Catch: java.lang.Throwable -> L8e
            if (r0 != 0) goto L41
        L6f:
            int r1 = r12.getTag()     // Catch: java.lang.Throwable -> L8e
            r0 = 12
            if (r1 != r0) goto L89
            if (r2 == 0) goto L82
            if (r8 == 0) goto L7f
            r7.zza(r2, r8, r13, r6)     // Catch: java.lang.Throwable -> L8e
            goto L82
        L7f:
            r5.zza(r4, r3, r2)     // Catch: java.lang.Throwable -> L8e
        L82:
            r0 = 1
        L83:
            if (r0 != 0) goto Lc
            r5.zzf(r11, r4)
            return
        L89:
            com.google.android.gms.internal.vision.zzgf r0 = com.google.android.gms.internal.vision.zzgf.zzfl()     // Catch: java.lang.Throwable -> L8e
            throw r0     // Catch: java.lang.Throwable -> L8e
        L8e:
            r0 = move-exception
            r5.zzf(r11, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhl.zza(java.lang.Object, com.google.android.gms.internal.vision.zzhv, com.google.android.gms.internal.vision.zzfk):void");
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final void zza(T t, zzjj zzjjVar) throws IOException {
        Iterator it2 = this.zzzs.zzc(t).iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            zzfr zzfrVar = (zzfr) entry.getKey();
            if (zzfrVar.zzet() != zzji.MESSAGE || zzfrVar.zzeu() || zzfrVar.zzev()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzgk) {
                zzjjVar.zza(zzfrVar.zzr(), (Object) ((zzgk) entry).zzfs().zzce());
            } else {
                zzjjVar.zza(zzfrVar.zzr(), entry.getValue());
            }
        }
        zzio<?, ?> zzioVar = this.zzzr;
        zzioVar.zzc(zzioVar.zzt(t), zzjjVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0062 A[EDGE_INSN: B:45:0x0062->B:26:0x0062 BREAK  A[LOOP:1: B:14:0x0034->B:54:0x0034], SYNTHETIC] */
    @Override // com.google.android.gms.internal.vision.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r14, byte[] r15, int r16, int r17, com.google.android.gms.internal.vision.zzei r18) throws java.io.IOException {
        /*
            r13 = this;
            r9 = r16
            com.google.android.gms.internal.vision.zzfy r14 = (com.google.android.gms.internal.vision.zzfy) r14
            com.google.android.gms.internal.vision.zzip r11 = r14.zzwj
            com.google.android.gms.internal.vision.zzip r0 = com.google.android.gms.internal.vision.zzip.zzhe()
            if (r11 != r0) goto L12
            com.google.android.gms.internal.vision.zzip r11 = com.google.android.gms.internal.vision.zzip.zzhf()
            r14.zzwj = r11
        L12:
            r10 = r17
            if (r9 >= r10) goto L6b
            r8 = r15
            r12 = r18
            int r9 = com.google.android.gms.internal.vision.zzeh.zza(r8, r9, r12)
            int r7 = r12.zzro
            r0 = 11
            r6 = 2
            if (r7 == r0) goto L32
            r0 = r7 & 7
            if (r0 != r6) goto L2d
            int r9 = com.google.android.gms.internal.vision.zzeh.zza(r7, r8, r9, r10, r11, r12)
            goto L12
        L2d:
            int r9 = com.google.android.gms.internal.vision.zzeh.zza(r7, r8, r9, r10, r12)
            goto L12
        L32:
            r5 = 0
            r1 = 0
        L34:
            if (r9 >= r10) goto L62
            int r9 = com.google.android.gms.internal.vision.zzeh.zza(r8, r9, r12)
            int r4 = r12.zzro
            int r3 = r4 >>> 3
            r2 = r4 & 7
            if (r3 == r6) goto L59
            r0 = 3
            if (r3 == r0) goto L4e
        L45:
            r0 = 12
            if (r4 == r0) goto L62
            int r9 = com.google.android.gms.internal.vision.zzeh.zza(r4, r8, r9, r10, r12)
            goto L34
        L4e:
            if (r2 != r6) goto L45
            int r9 = com.google.android.gms.internal.vision.zzeh.zze(r8, r9, r12)
            java.lang.Object r1 = r12.zzrq
            com.google.android.gms.internal.vision.zzeo r1 = (com.google.android.gms.internal.vision.zzeo) r1
            goto L34
        L59:
            if (r2 != 0) goto L45
            int r9 = com.google.android.gms.internal.vision.zzeh.zza(r8, r9, r12)
            int r5 = r12.zzro
            goto L34
        L62:
            if (r1 == 0) goto L6a
            int r0 = r5 << 3
            r0 = r0 | r6
            r11.zzb(r0, r1)
        L6a:
            goto L12
        L6b:
            if (r9 != r10) goto L6e
            return
        L6e:
            com.google.android.gms.internal.vision.zzgf r0 = com.google.android.gms.internal.vision.zzgf.zzfo()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzhl.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.vision.zzei):void");
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final void zzc(T t, T t2) {
        zzhy.zza(this.zzzr, t, t2);
        if (this.zzzi) {
            zzhy.zza(this.zzzs, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final void zze(T t) {
        this.zzzr.zze(t);
        this.zzzs.zze(t);
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final int zzp(T t) {
        zzio<?, ?> zzioVar = this.zzzr;
        int iZzv = zzioVar.zzv(zzioVar.zzt(t));
        return this.zzzi ? iZzv + this.zzzs.zzc(t).zzer() : iZzv;
    }

    @Override // com.google.android.gms.internal.vision.zzhw
    public final boolean zzr(T t) {
        return this.zzzs.zzc(t).isInitialized();
    }
}
