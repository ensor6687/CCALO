package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzfc implements zzhv {
    private int tag;
    private int zzru;
    private final zzez zzsp;
    private int zzsq = 0;

    private zzfc(zzez zzezVar) {
        zzez zzezVar2 = (zzez) zzga.zza(zzezVar, "input");
        this.zzsp = zzezVar2;
        zzezVar2.zzsi = this;
    }

    public static zzfc zza(zzez zzezVar) {
        return zzezVar.zzsi != null ? zzezVar.zzsi : new zzfc(zzezVar);
    }

    private final Object zza(zzjd zzjdVar, Class<?> cls, zzfk zzfkVar) throws IOException {
        switch (zzfd.zzrr[zzjdVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(zzcu());
            case 2:
                return zzcw();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(zzcy());
            case 5:
                return Integer.valueOf(zzct());
            case 6:
                return Long.valueOf(zzcs());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(zzcr());
            case 9:
                return Long.valueOf(zzcq());
            case 10:
                return zza(cls, zzfkVar);
            case 11:
                return Integer.valueOf(zzcz());
            case 12:
                return Long.valueOf(zzda());
            case 13:
                return Integer.valueOf(zzdb());
            case 14:
                return Long.valueOf(zzdc());
            case 15:
                return zzcv();
            case 16:
                return Integer.valueOf(zzcx());
            case 17:
                return Long.valueOf(zzcp());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final void zza(List<String> list, boolean z) throws IOException {
        int iZzdq;
        int iZzdq2;
        if ((this.tag & 7) != 2) {
            throw zzgf.zzfm();
        }
        if (!(list instanceof zzgo) || z) {
            do {
                list.add(z ? zzcv() : readString());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq = this.zzsp.zzdq();
                }
            } while (iZzdq == this.tag);
            this.zzsq = iZzdq;
            return;
        }
        zzgo zzgoVar = (zzgo) list;
        do {
            zzgoVar.zzc(zzcw());
            if (this.zzsp.zzcm()) {
                return;
            } else {
                iZzdq2 = this.zzsp.zzdq();
            }
        } while (iZzdq2 == this.tag);
        this.zzsq = iZzdq2;
    }

    private final void zzab(int i) throws IOException {
        if ((this.tag & 7) != i) {
            throw zzgf.zzfm();
        }
    }

    private static void zzac(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzgf.zzfo();
        }
    }

    private static void zzad(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzgf.zzfo();
        }
    }

    private final void zzae(int i) throws IOException {
        if (this.zzsp.zzds() != i) {
            throw zzgf.zzfh();
        }
    }

    private final <T> T zzb(zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        int iZzcx = this.zzsp.zzcx();
        if (this.zzsp.zzsf >= this.zzsp.zzsg) {
            throw zzgf.zzfn();
        }
        int iZzan = this.zzsp.zzan(iZzcx);
        T tNewInstance = zzhwVar.newInstance();
        this.zzsp.zzsf++;
        zzhwVar.zza(tNewInstance, this, zzfkVar);
        zzhwVar.zze(tNewInstance);
        this.zzsp.zzak(0);
        zzez zzezVar = this.zzsp;
        zzezVar.zzsf--;
        this.zzsp.zzao(iZzan);
        return tNewInstance;
    }

    private final <T> T zzd(zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        int i = this.zzru;
        this.zzru = ((this.tag >>> 3) << 3) | 4;
        try {
            T tNewInstance = zzhwVar.newInstance();
            zzhwVar.zza(tNewInstance, this, zzfkVar);
            zzhwVar.zze(tNewInstance);
            if (this.tag == this.zzru) {
                return tNewInstance;
            }
            throw zzgf.zzfo();
        } finally {
            this.zzru = i;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int getTag() {
        return this.tag;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final double readDouble() throws IOException {
        zzab(1);
        return this.zzsp.readDouble();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final float readFloat() throws IOException {
        zzab(5);
        return this.zzsp.readFloat();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final String readString() throws IOException {
        zzab(2);
        return this.zzsp.readString();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void readStringList(List<String> list) throws IOException {
        zza(list, false);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> T zza(zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        zzab(2);
        return (T) zzb(zzhwVar, zzfkVar);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> T zza(Class<T> cls, zzfk zzfkVar) throws IOException {
        zzab(2);
        return (T) zzb(zzhs.zzgl().zzf(cls), zzfkVar);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zza(List<Double> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzfh)) {
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(this.zzsp.readDouble()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzcx = this.zzsp.zzcx();
            zzac(iZzcx);
            int iZzds = this.zzsp.zzds() + iZzcx;
            do {
                list.add(Double.valueOf(this.zzsp.readDouble()));
            } while (this.zzsp.zzds() < iZzds);
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        int i2 = this.tag & 7;
        if (i2 == 1) {
            do {
                zzfhVar.zzc(this.zzsp.readDouble());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzcx2 = this.zzsp.zzcx();
        zzac(iZzcx2);
        int iZzds2 = this.zzsp.zzds() + iZzcx2;
        do {
            zzfhVar.zzc(this.zzsp.readDouble());
        } while (this.zzsp.zzds() < iZzds2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> void zza(List<T> list, zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        int iZzdq;
        int i = this.tag;
        if ((i & 7) != 2) {
            throw zzgf.zzfm();
        }
        do {
            list.add(zzb(zzhwVar, zzfkVar));
            if (this.zzsp.zzcm() || this.zzsq != 0) {
                return;
            } else {
                iZzdq = this.zzsp.zzdq();
            }
        } while (iZzdq == i);
        this.zzsq = iZzdq;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        r8.put(r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzhv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <K, V> void zza(java.util.Map<K, V> r8, com.google.android.gms.internal.vision.zzgy<K, V> r9, com.google.android.gms.internal.vision.zzfk r10) throws java.io.IOException {
        /*
            r7 = this;
            r6 = 2
            r7.zzab(r6)
            com.google.android.gms.internal.vision.zzez r0 = r7.zzsp
            int r1 = r0.zzcx()
            com.google.android.gms.internal.vision.zzez r0 = r7.zzsp
            int r2 = r0.zzan(r1)
            K r5 = r9.zzyw
            V r4 = r9.zzgq
        L14:
            int r1 = r7.zzcn()     // Catch: java.lang.Throwable -> L64
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r0) goto L5b
            com.google.android.gms.internal.vision.zzez r0 = r7.zzsp     // Catch: java.lang.Throwable -> L64
            boolean r0 = r0.zzcm()     // Catch: java.lang.Throwable -> L64
            if (r0 != 0) goto L5b
            r0 = 1
            java.lang.String r3 = "Unable to parse map entry."
            if (r1 == r0) goto L46
            if (r1 == r6) goto L39
            boolean r0 = r7.zzco()     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            if (r0 == 0) goto L33
            goto L14
        L33:
            com.google.android.gms.internal.vision.zzgf r0 = new com.google.android.gms.internal.vision.zzgf     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            r0.<init>(r3)     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            throw r0     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
        L39:
            com.google.android.gms.internal.vision.zzjd r1 = r9.zzyx     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            V r0 = r9.zzgq     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            java.lang.Class r0 = r0.getClass()     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            java.lang.Object r4 = r7.zza(r1, r0, r10)     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            goto L14
        L46:
            com.google.android.gms.internal.vision.zzjd r1 = r9.zzyv     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            r0 = 0
            java.lang.Object r5 = r7.zza(r1, r0, r0)     // Catch: com.google.android.gms.internal.vision.zzgg -> L4e java.lang.Throwable -> L64
            goto L14
        L4e:
            boolean r0 = r7.zzco()     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L55
            goto L14
        L55:
            com.google.android.gms.internal.vision.zzgf r0 = new com.google.android.gms.internal.vision.zzgf     // Catch: java.lang.Throwable -> L64
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L64
            throw r0     // Catch: java.lang.Throwable -> L64
        L5b:
            r8.put(r5, r4)     // Catch: java.lang.Throwable -> L64
            com.google.android.gms.internal.vision.zzez r0 = r7.zzsp
            r0.zzao(r2)
            return
        L64:
            r1 = move-exception
            com.google.android.gms.internal.vision.zzez r0 = r7.zzsp
            r0.zzao(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzfc.zza(java.util.Map, com.google.android.gms.internal.vision.zzgy, com.google.android.gms.internal.vision.zzfk):void");
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> T zzb(Class<T> cls, zzfk zzfkVar) throws IOException {
        zzab(3);
        return (T) zzd(zzhs.zzgl().zzf(cls), zzfkVar);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzb(List<Float> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzfv)) {
            int i = this.tag & 7;
            if (i == 2) {
                int iZzcx = this.zzsp.zzcx();
                zzad(iZzcx);
                int iZzds = this.zzsp.zzds() + iZzcx;
                do {
                    list.add(Float.valueOf(this.zzsp.readFloat()));
                } while (this.zzsp.zzds() < iZzds);
                return;
            }
            if (i != 5) {
                throw zzgf.zzfm();
            }
            do {
                list.add(Float.valueOf(this.zzsp.readFloat()));
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq = this.zzsp.zzdq();
                }
            } while (iZzdq == this.tag);
            this.zzsq = iZzdq;
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        int i2 = this.tag & 7;
        if (i2 == 2) {
            int iZzcx2 = this.zzsp.zzcx();
            zzad(iZzcx2);
            int iZzds2 = this.zzsp.zzds() + iZzcx2;
            do {
                zzfvVar.zzh(this.zzsp.readFloat());
            } while (this.zzsp.zzds() < iZzds2);
            return;
        }
        if (i2 != 5) {
            throw zzgf.zzfm();
        }
        do {
            zzfvVar.zzh(this.zzsp.readFloat());
            if (this.zzsp.zzcm()) {
                return;
            } else {
                iZzdq2 = this.zzsp.zzdq();
            }
        } while (iZzdq2 == this.tag);
        this.zzsq = iZzdq2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> void zzb(List<T> list, zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        int iZzdq;
        int i = this.tag;
        if ((i & 7) != 3) {
            throw zzgf.zzfm();
        }
        do {
            list.add(zzd(zzhwVar, zzfkVar));
            if (this.zzsp.zzcm() || this.zzsq != 0) {
                return;
            } else {
                iZzdq = this.zzsp.zzdq();
            }
        } while (iZzdq == i);
        this.zzsq = iZzdq;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> T zzc(zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        zzab(3);
        return (T) zzd(zzhwVar, zzfkVar);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzc(List<Long> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzgt)) {
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zzsp.zzcp()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzds = this.zzsp.zzds() + this.zzsp.zzcx();
            do {
                list.add(Long.valueOf(this.zzsp.zzcp()));
            } while (this.zzsp.zzds() < iZzds);
            zzae(iZzds);
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                zzgtVar.zzp(this.zzsp.zzcp());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzds2 = this.zzsp.zzds() + this.zzsp.zzcx();
        do {
            zzgtVar.zzp(this.zzsp.zzcp());
        } while (this.zzsp.zzds() < iZzds2);
        zzae(iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcn() throws IOException {
        int i = this.zzsq;
        if (i != 0) {
            this.tag = i;
            this.zzsq = 0;
        } else {
            this.tag = this.zzsp.zzdq();
        }
        int i2 = this.tag;
        if (i2 == 0 || i2 == this.zzru) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final boolean zzco() throws IOException {
        int i;
        if (this.zzsp.zzcm() || (i = this.tag) == this.zzru) {
            return false;
        }
        return this.zzsp.zzal(i);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzcp() throws IOException {
        zzab(0);
        return this.zzsp.zzcp();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzcq() throws IOException {
        zzab(0);
        return this.zzsp.zzcq();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcr() throws IOException {
        zzab(0);
        return this.zzsp.zzcr();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzcs() throws IOException {
        zzab(1);
        return this.zzsp.zzcs();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzct() throws IOException {
        zzab(5);
        return this.zzsp.zzct();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final boolean zzcu() throws IOException {
        zzab(0);
        return this.zzsp.zzcu();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final String zzcv() throws IOException {
        zzab(2);
        return this.zzsp.zzcv();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final zzeo zzcw() throws IOException {
        zzab(2);
        return this.zzsp.zzcw();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcx() throws IOException {
        zzab(0);
        return this.zzsp.zzcx();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcy() throws IOException {
        zzab(0);
        return this.zzsp.zzcy();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcz() throws IOException {
        zzab(5);
        return this.zzsp.zzcz();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzd(List<Long> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzgt)) {
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zzsp.zzcq()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzds = this.zzsp.zzds() + this.zzsp.zzcx();
            do {
                list.add(Long.valueOf(this.zzsp.zzcq()));
            } while (this.zzsp.zzds() < iZzds);
            zzae(iZzds);
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                zzgtVar.zzp(this.zzsp.zzcq());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzds2 = this.zzsp.zzds() + this.zzsp.zzcx();
        do {
            zzgtVar.zzp(this.zzsp.zzcq());
        } while (this.zzsp.zzds() < iZzds2);
        zzae(iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzda() throws IOException {
        zzab(1);
        return this.zzsp.zzda();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzdb() throws IOException {
        zzab(0);
        return this.zzsp.zzdb();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzdc() throws IOException {
        zzab(0);
        return this.zzsp.zzdc();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zze(List<Integer> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzfz)) {
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zzsp.zzcr()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzds = this.zzsp.zzds() + this.zzsp.zzcx();
            do {
                list.add(Integer.valueOf(this.zzsp.zzcr()));
            } while (this.zzsp.zzds() < iZzds);
            zzae(iZzds);
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                zzfzVar.zzbg(this.zzsp.zzcr());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzds2 = this.zzsp.zzds() + this.zzsp.zzcx();
        do {
            zzfzVar.zzbg(this.zzsp.zzcr());
        } while (this.zzsp.zzds() < iZzds2);
        zzae(iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzf(List<Long> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzgt)) {
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.zzsp.zzcs()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzcx = this.zzsp.zzcx();
            zzac(iZzcx);
            int iZzds = this.zzsp.zzds() + iZzcx;
            do {
                list.add(Long.valueOf(this.zzsp.zzcs()));
            } while (this.zzsp.zzds() < iZzds);
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i2 = this.tag & 7;
        if (i2 == 1) {
            do {
                zzgtVar.zzp(this.zzsp.zzcs());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzcx2 = this.zzsp.zzcx();
        zzac(iZzcx2);
        int iZzds2 = this.zzsp.zzds() + iZzcx2;
        do {
            zzgtVar.zzp(this.zzsp.zzcs());
        } while (this.zzsp.zzds() < iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzg(List<Integer> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzfz)) {
            int i = this.tag & 7;
            if (i == 2) {
                int iZzcx = this.zzsp.zzcx();
                zzad(iZzcx);
                int iZzds = this.zzsp.zzds() + iZzcx;
                do {
                    list.add(Integer.valueOf(this.zzsp.zzct()));
                } while (this.zzsp.zzds() < iZzds);
                return;
            }
            if (i != 5) {
                throw zzgf.zzfm();
            }
            do {
                list.add(Integer.valueOf(this.zzsp.zzct()));
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq = this.zzsp.zzdq();
                }
            } while (iZzdq == this.tag);
            this.zzsq = iZzdq;
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i2 = this.tag & 7;
        if (i2 == 2) {
            int iZzcx2 = this.zzsp.zzcx();
            zzad(iZzcx2);
            int iZzds2 = this.zzsp.zzds() + iZzcx2;
            do {
                zzfzVar.zzbg(this.zzsp.zzct());
            } while (this.zzsp.zzds() < iZzds2);
            return;
        }
        if (i2 != 5) {
            throw zzgf.zzfm();
        }
        do {
            zzfzVar.zzbg(this.zzsp.zzct());
            if (this.zzsp.zzcm()) {
                return;
            } else {
                iZzdq2 = this.zzsp.zzdq();
            }
        } while (iZzdq2 == this.tag);
        this.zzsq = iZzdq2;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzh(List<Boolean> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzem)) {
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(this.zzsp.zzcu()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzds = this.zzsp.zzds() + this.zzsp.zzcx();
            do {
                list.add(Boolean.valueOf(this.zzsp.zzcu()));
            } while (this.zzsp.zzds() < iZzds);
            zzae(iZzds);
            return;
        }
        zzem zzemVar = (zzem) list;
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                zzemVar.addBoolean(this.zzsp.zzcu());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzds2 = this.zzsp.zzds() + this.zzsp.zzcx();
        do {
            zzemVar.addBoolean(this.zzsp.zzcu());
        } while (this.zzsp.zzds() < iZzds2);
        zzae(iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzi(List<String> list) throws IOException {
        zza(list, true);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzj(List<zzeo> list) throws IOException {
        int iZzdq;
        if ((this.tag & 7) != 2) {
            throw zzgf.zzfm();
        }
        do {
            list.add(zzcw());
            if (this.zzsp.zzcm()) {
                return;
            } else {
                iZzdq = this.zzsp.zzdq();
            }
        } while (iZzdq == this.tag);
        this.zzsq = iZzdq;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzk(List<Integer> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzfz)) {
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zzsp.zzcx()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzds = this.zzsp.zzds() + this.zzsp.zzcx();
            do {
                list.add(Integer.valueOf(this.zzsp.zzcx()));
            } while (this.zzsp.zzds() < iZzds);
            zzae(iZzds);
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                zzfzVar.zzbg(this.zzsp.zzcx());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzds2 = this.zzsp.zzds() + this.zzsp.zzcx();
        do {
            zzfzVar.zzbg(this.zzsp.zzcx());
        } while (this.zzsp.zzds() < iZzds2);
        zzae(iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzl(List<Integer> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzfz)) {
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zzsp.zzcy()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzds = this.zzsp.zzds() + this.zzsp.zzcx();
            do {
                list.add(Integer.valueOf(this.zzsp.zzcy()));
            } while (this.zzsp.zzds() < iZzds);
            zzae(iZzds);
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                zzfzVar.zzbg(this.zzsp.zzcy());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzds2 = this.zzsp.zzds() + this.zzsp.zzcx();
        do {
            zzfzVar.zzbg(this.zzsp.zzcy());
        } while (this.zzsp.zzds() < iZzds2);
        zzae(iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzm(List<Integer> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzfz)) {
            int i = this.tag & 7;
            if (i == 2) {
                int iZzcx = this.zzsp.zzcx();
                zzad(iZzcx);
                int iZzds = this.zzsp.zzds() + iZzcx;
                do {
                    list.add(Integer.valueOf(this.zzsp.zzcz()));
                } while (this.zzsp.zzds() < iZzds);
                return;
            }
            if (i != 5) {
                throw zzgf.zzfm();
            }
            do {
                list.add(Integer.valueOf(this.zzsp.zzcz()));
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq = this.zzsp.zzdq();
                }
            } while (iZzdq == this.tag);
            this.zzsq = iZzdq;
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i2 = this.tag & 7;
        if (i2 == 2) {
            int iZzcx2 = this.zzsp.zzcx();
            zzad(iZzcx2);
            int iZzds2 = this.zzsp.zzds() + iZzcx2;
            do {
                zzfzVar.zzbg(this.zzsp.zzcz());
            } while (this.zzsp.zzds() < iZzds2);
            return;
        }
        if (i2 != 5) {
            throw zzgf.zzfm();
        }
        do {
            zzfzVar.zzbg(this.zzsp.zzcz());
            if (this.zzsp.zzcm()) {
                return;
            } else {
                iZzdq2 = this.zzsp.zzdq();
            }
        } while (iZzdq2 == this.tag);
        this.zzsq = iZzdq2;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzn(List<Long> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzgt)) {
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.zzsp.zzda()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzcx = this.zzsp.zzcx();
            zzac(iZzcx);
            int iZzds = this.zzsp.zzds() + iZzcx;
            do {
                list.add(Long.valueOf(this.zzsp.zzda()));
            } while (this.zzsp.zzds() < iZzds);
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i2 = this.tag & 7;
        if (i2 == 1) {
            do {
                zzgtVar.zzp(this.zzsp.zzda());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzcx2 = this.zzsp.zzcx();
        zzac(iZzcx2);
        int iZzds2 = this.zzsp.zzds() + iZzcx2;
        do {
            zzgtVar.zzp(this.zzsp.zzda());
        } while (this.zzsp.zzds() < iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzo(List<Integer> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzfz)) {
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zzsp.zzdb()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzds = this.zzsp.zzds() + this.zzsp.zzcx();
            do {
                list.add(Integer.valueOf(this.zzsp.zzdb()));
            } while (this.zzsp.zzds() < iZzds);
            zzae(iZzds);
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                zzfzVar.zzbg(this.zzsp.zzdb());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzds2 = this.zzsp.zzds() + this.zzsp.zzcx();
        do {
            zzfzVar.zzbg(this.zzsp.zzdb());
        } while (this.zzsp.zzds() < iZzds2);
        zzae(iZzds2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzp(List<Long> list) throws IOException {
        int iZzdq;
        int iZzdq2;
        if (!(list instanceof zzgt)) {
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zzsp.zzdc()));
                    if (this.zzsp.zzcm()) {
                        return;
                    } else {
                        iZzdq = this.zzsp.zzdq();
                    }
                } while (iZzdq == this.tag);
                this.zzsq = iZzdq;
                return;
            }
            if (i != 2) {
                throw zzgf.zzfm();
            }
            int iZzds = this.zzsp.zzds() + this.zzsp.zzcx();
            do {
                list.add(Long.valueOf(this.zzsp.zzdc()));
            } while (this.zzsp.zzds() < iZzds);
            zzae(iZzds);
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                zzgtVar.zzp(this.zzsp.zzdc());
                if (this.zzsp.zzcm()) {
                    return;
                } else {
                    iZzdq2 = this.zzsp.zzdq();
                }
            } while (iZzdq2 == this.tag);
            this.zzsq = iZzdq2;
            return;
        }
        if (i2 != 2) {
            throw zzgf.zzfm();
        }
        int iZzds2 = this.zzsp.zzds() + this.zzsp.zzcx();
        do {
            zzgtVar.zzp(this.zzsp.zzdc());
        } while (this.zzsp.zzds() < iZzds2);
        zzae(iZzds2);
    }
}
