package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzdu<T> implements zzef<T> {
    private final zzdo zzmn;
    private final boolean zzmo;
    private final zzex<?, ?> zzmx;
    private final zzbu<?> zzmy;

    private zzdu(zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdo zzdoVar) {
        this.zzmx = zzexVar;
        this.zzmo = zzbuVar.zze(zzdoVar);
        this.zzmy = zzbuVar;
        this.zzmn = zzdoVar;
    }

    static <T> zzdu<T> zza(zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdo zzdoVar) {
        return new zzdu<>(zzexVar, zzbuVar, zzdoVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final boolean equals(T t, T t2) {
        if (!this.zzmx.zzq(t).equals(this.zzmx.zzq(t2))) {
            return false;
        }
        if (this.zzmo) {
            return this.zzmy.zza(t).equals(this.zzmy.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final int hashCode(T t) {
        int iHashCode = this.zzmx.zzq(t).hashCode();
        return this.zzmo ? (iHashCode * 53) + this.zzmy.zza(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final T newInstance() {
        return (T) this.zzmn.zzbd().zzbi();
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zza(T t, zzfr zzfrVar) throws IOException {
        Iterator it2 = this.zzmy.zza(t).iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            zzca zzcaVar = (zzca) entry.getKey();
            if (zzcaVar.zzav() != zzfq.MESSAGE || zzcaVar.zzaw() || zzcaVar.zzax()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzfrVar.zza(zzcaVar.zzc(), entry instanceof zzct ? ((zzct) entry).zzbs().zzr() : entry.getValue());
        }
        zzex<?, ?> zzexVar = this.zzmx;
        zzexVar.zzc(zzexVar.zzq(t), zzfrVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0062 A[EDGE_INSN: B:45:0x0062->B:26:0x0062 BREAK  A[LOOP:1: B:14:0x0034->B:54:0x0034], SYNTHETIC] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r14, byte[] r15, int r16, int r17, com.google.android.gms.internal.clearcut.zzay r18) throws java.io.IOException {
        /*
            r13 = this;
            r9 = r16
            com.google.android.gms.internal.clearcut.zzcg r14 = (com.google.android.gms.internal.clearcut.zzcg) r14
            com.google.android.gms.internal.clearcut.zzey r11 = r14.zzjp
            com.google.android.gms.internal.clearcut.zzey r0 = com.google.android.gms.internal.clearcut.zzey.zzea()
            if (r11 != r0) goto L12
            com.google.android.gms.internal.clearcut.zzey r11 = com.google.android.gms.internal.clearcut.zzey.zzeb()
            r14.zzjp = r11
        L12:
            r10 = r17
            if (r9 >= r10) goto L6b
            r8 = r15
            r12 = r18
            int r9 = com.google.android.gms.internal.clearcut.zzax.zza(r8, r9, r12)
            int r7 = r12.zzfd
            r0 = 11
            r6 = 2
            if (r7 == r0) goto L32
            r0 = r7 & 7
            if (r0 != r6) goto L2d
            int r9 = com.google.android.gms.internal.clearcut.zzax.zza(r7, r8, r9, r10, r11, r12)
            goto L12
        L2d:
            int r9 = com.google.android.gms.internal.clearcut.zzax.zza(r7, r8, r9, r10, r12)
            goto L12
        L32:
            r5 = 0
            r1 = 0
        L34:
            if (r9 >= r10) goto L62
            int r9 = com.google.android.gms.internal.clearcut.zzax.zza(r8, r9, r12)
            int r4 = r12.zzfd
            int r3 = r4 >>> 3
            r2 = r4 & 7
            if (r3 == r6) goto L59
            r0 = 3
            if (r3 == r0) goto L4e
        L45:
            r0 = 12
            if (r4 == r0) goto L62
            int r9 = com.google.android.gms.internal.clearcut.zzax.zza(r4, r8, r9, r10, r12)
            goto L34
        L4e:
            if (r2 != r6) goto L45
            int r9 = com.google.android.gms.internal.clearcut.zzax.zze(r8, r9, r12)
            java.lang.Object r1 = r12.zzff
            com.google.android.gms.internal.clearcut.zzbb r1 = (com.google.android.gms.internal.clearcut.zzbb) r1
            goto L34
        L59:
            if (r2 != 0) goto L45
            int r9 = com.google.android.gms.internal.clearcut.zzax.zza(r8, r9, r12)
            int r5 = r12.zzfd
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
            com.google.android.gms.internal.clearcut.zzco r0 = com.google.android.gms.internal.clearcut.zzco.zzbo()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzdu.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.clearcut.zzay):void");
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zzc(T t) {
        this.zzmx.zzc(t);
        this.zzmy.zzc(t);
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zzc(T t, T t2) {
        zzeh.zza(this.zzmx, t, t2);
        if (this.zzmo) {
            zzeh.zza(this.zzmy, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final int zzm(T t) {
        zzex<?, ?> zzexVar = this.zzmx;
        int iZzr = zzexVar.zzr(zzexVar.zzq(t));
        return this.zzmo ? iZzr + this.zzmy.zza(t).zzat() : iZzr;
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final boolean zzo(T t) {
        return this.zzmy.zza(t).isInitialized();
    }
}
