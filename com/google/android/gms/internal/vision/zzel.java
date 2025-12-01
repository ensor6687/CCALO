package com.google.android.gms.internal.vision;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzel extends zzej {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private int tag;
    private final boolean zzrs;
    private final int zzrt;
    private int zzru;

    public zzel(ByteBuffer byteBuffer, boolean z) {
        super(null);
        this.zzrs = true;
        this.buffer = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        this.pos = iArrayOffset;
        this.zzrt = iArrayOffset;
        this.limit = byteBuffer.arrayOffset() + byteBuffer.limit();
    }

    private final byte readByte() throws IOException {
        int i = this.pos;
        if (i == this.limit) {
            throw zzgf.zzfh();
        }
        byte[] bArr = this.buffer;
        this.pos = i + 1;
        return bArr[i];
    }

    private final Object zza(zzjd zzjdVar, Class<?> cls, zzfk zzfkVar) throws IOException {
        switch (zzek.zzrr[zzjdVar.ordinal()]) {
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
                return zzg(true);
            case 16:
                return Integer.valueOf(zzcx());
            case 17:
                return Long.valueOf(zzcp());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final void zza(List<String> list, boolean z) throws IOException {
        int i;
        int i2;
        if ((this.tag & 7) != 2) {
            throw zzgf.zzfm();
        }
        if (!(list instanceof zzgo) || z) {
            do {
                list.add(zzg(z));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzgo zzgoVar = (zzgo) list;
        do {
            zzgoVar.zzc(zzcw());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }

    private final void zzaa(int i) throws IOException {
        if (i < 0 || i > this.limit - this.pos) {
            throw zzgf.zzfh();
        }
    }

    private final void zzab(int i) throws IOException {
        if ((this.tag & 7) != i) {
            throw zzgf.zzfm();
        }
    }

    private final void zzac(int i) throws IOException {
        zzaa(i);
        if ((i & 7) != 0) {
            throw zzgf.zzfo();
        }
    }

    private final void zzad(int i) throws IOException {
        zzaa(i);
        if ((i & 3) != 0) {
            throw zzgf.zzfo();
        }
    }

    private final void zzae(int i) throws IOException {
        if (this.pos != i) {
            throw zzgf.zzfh();
        }
    }

    private final <T> T zzb(zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        int iZzdd = zzdd();
        zzaa(iZzdd);
        int i = this.limit;
        int i2 = this.pos + iZzdd;
        this.limit = i2;
        try {
            T tNewInstance = zzhwVar.newInstance();
            zzhwVar.zza(tNewInstance, this, zzfkVar);
            zzhwVar.zze(tNewInstance);
            if (this.pos == i2) {
                return tNewInstance;
            }
            throw zzgf.zzfo();
        } finally {
            this.limit = i;
        }
    }

    private final boolean zzcm() {
        return this.pos == this.limit;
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

    /* JADX WARN: Removed duplicated region for block: B:38:0x0072 A[PHI: r1
  0x0072: PHI (r1v6 int) = (r1v5 int), (r1v7 int) binds: [B:28:0x0056, B:32:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zzdd() throws java.io.IOException {
        /*
            r7 = this;
            int r5 = r7.pos
            int r1 = r7.limit
            if (r1 == r5) goto L7b
            byte[] r4 = r7.buffer
            int r3 = r5 + 1
            r2 = r4[r5]
            if (r2 < 0) goto L11
            r7.pos = r3
            return r2
        L11:
            int r1 = r1 - r3
            r0 = 9
            if (r1 >= r0) goto L1c
            long r1 = r7.zzdf()
            int r0 = (int) r1
            return r0
        L1c:
            int r1 = r5 + 2
            r0 = r4[r3]
            int r6 = r0 << 7
            r6 = r6 ^ r2
            if (r6 >= 0) goto L2a
            r0 = r6 ^ (-128(0xffffffffffffff80, float:NaN))
        L27:
            r7.pos = r1
            return r0
        L2a:
            int r3 = r5 + 3
            r0 = r4[r1]
            int r2 = r0 << 14
            r2 = r2 ^ r6
            if (r2 < 0) goto L37
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L35:
            r1 = r3
            goto L27
        L37:
            int r1 = r5 + 4
            r0 = r4[r3]
            int r0 = r0 << 21
            r2 = r2 ^ r0
            if (r2 >= 0) goto L45
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
        L44:
            goto L27
        L45:
            int r3 = r5 + 5
            r1 = r4[r1]
            int r0 = r1 << 28
            r2 = r2 ^ r0
            r0 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r0
            if (r1 >= 0) goto L74
            int r1 = r5 + 6
            r0 = r4[r3]
            if (r0 >= 0) goto L72
            int r3 = r5 + 7
            r0 = r4[r1]
            if (r0 >= 0) goto L74
            int r1 = r5 + 8
            r0 = r4[r3]
            if (r0 >= 0) goto L72
            int r3 = r5 + 9
            r0 = r4[r1]
            if (r0 >= 0) goto L74
            int r1 = r5 + 10
            r0 = r4[r3]
            if (r0 < 0) goto L76
            r0 = r2
            goto L27
        L72:
            r0 = r2
            goto L44
        L74:
            r0 = r2
            goto L35
        L76:
            com.google.android.gms.internal.vision.zzgf r0 = com.google.android.gms.internal.vision.zzgf.zzfj()
            throw r0
        L7b:
            com.google.android.gms.internal.vision.zzgf r0 = com.google.android.gms.internal.vision.zzgf.zzfh()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzel.zzdd():int");
    }

    private final long zzde() throws IOException {
        long j;
        long j2;
        long j3;
        int i = this.pos;
        int i2 = this.limit;
        if (i2 == i) {
            throw zzgf.zzfh();
        }
        byte[] bArr = this.buffer;
        int i3 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            this.pos = i3;
            return b;
        }
        if (i2 - i3 < 9) {
            return zzdf();
        }
        int i4 = i + 2;
        int i5 = (bArr[i3] << 7) ^ b;
        if (i5 < 0) {
            j = i5 ^ (-128);
        } else {
            int i6 = i + 3;
            int i7 = (bArr[i4] << Ascii.SO) ^ i5;
            if (i7 >= 0) {
                j = i7 ^ 16256;
                i4 = i6;
            } else {
                int i8 = i + 4;
                int i9 = i7 ^ (bArr[i6] << Ascii.NAK);
                if (i9 < 0) {
                    j = (-2080896) ^ i9;
                    i4 = i8;
                } else {
                    i4 = i + 5;
                    long j4 = i9 ^ (bArr[i8] << 28);
                    if (j4 >= 0) {
                        j3 = 266354560;
                    } else {
                        int i10 = i + 6;
                        long j5 = j4 ^ (bArr[i4] << 35);
                        if (j5 < 0) {
                            j2 = -34093383808L;
                        } else {
                            i4 = i + 7;
                            j4 = j5 ^ (bArr[i10] << 42);
                            if (j4 >= 0) {
                                j3 = 4363953127296L;
                            } else {
                                i10 = i + 8;
                                j5 = j4 ^ (bArr[i4] << 49);
                                if (j5 < 0) {
                                    j2 = -558586000294016L;
                                } else {
                                    i4 = i + 9;
                                    j = (j5 ^ (bArr[i10] << 56)) ^ 71499008037633920L;
                                    if (j < 0) {
                                        int i11 = i + 10;
                                        if (bArr[i4] < 0) {
                                            throw zzgf.zzfj();
                                        }
                                        i4 = i11;
                                    }
                                }
                            }
                        }
                        j = j5 ^ j2;
                        i4 = i10;
                    }
                    j = j4 ^ j3;
                }
            }
        }
        this.pos = i4;
        return j;
    }

    private final long zzdf() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r2 & 127) << i;
            if ((readByte() & 128) == 0) {
                return j;
            }
        }
        throw zzgf.zzfj();
    }

    private final int zzdg() throws IOException {
        zzaa(4);
        return zzdi();
    }

    private final long zzdh() throws IOException {
        zzaa(8);
        return zzdj();
    }

    private final int zzdi() {
        int i = this.pos;
        byte[] bArr = this.buffer;
        this.pos = i + 4;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private final long zzdj() {
        int i = this.pos;
        byte[] bArr = this.buffer;
        this.pos = i + 8;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    private final String zzg(boolean z) throws IOException {
        zzab(2);
        int iZzdd = zzdd();
        if (iZzdd == 0) {
            return "";
        }
        zzaa(iZzdd);
        if (z) {
            byte[] bArr = this.buffer;
            int i = this.pos;
            if (!zziw.zzg(bArr, i, i + iZzdd)) {
                throw zzgf.zzfp();
            }
        }
        String str = new String(this.buffer, this.pos, iZzdd, zzga.UTF_8);
        this.pos += iZzdd;
        return str;
    }

    private final void zzz(int i) throws IOException {
        zzaa(i);
        this.pos += i;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int getTag() {
        return this.tag;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final double readDouble() throws IOException {
        zzab(1);
        return Double.longBitsToDouble(zzdh());
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final float readFloat() throws IOException {
        zzab(5);
        return Float.intBitsToFloat(zzdg());
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final String readString() throws IOException {
        return zzg(false);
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
        int i;
        int i2;
        if (!(list instanceof zzfh)) {
            int i3 = this.tag & 7;
            if (i3 == 1) {
                do {
                    list.add(Double.valueOf(readDouble()));
                    if (zzcm()) {
                        return;
                    } else {
                        i = this.pos;
                    }
                } while (zzdd() == this.tag);
                this.pos = i;
                return;
            }
            if (i3 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd = zzdd();
            zzac(iZzdd);
            int i4 = this.pos + iZzdd;
            while (this.pos < i4) {
                list.add(Double.valueOf(Double.longBitsToDouble(zzdj())));
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        int i5 = this.tag & 7;
        if (i5 == 1) {
            do {
                zzfhVar.zzc(readDouble());
                if (zzcm()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i2;
            return;
        }
        if (i5 != 2) {
            throw zzgf.zzfm();
        }
        int iZzdd2 = zzdd();
        zzac(iZzdd2);
        int i6 = this.pos + iZzdd2;
        while (this.pos < i6) {
            zzfhVar.zzc(Double.longBitsToDouble(zzdj()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> void zza(List<T> list, zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        int i;
        int i2 = this.tag;
        if ((i2 & 7) != 2) {
            throw zzgf.zzfm();
        }
        do {
            list.add(zzb(zzhwVar, zzfkVar));
            if (zzcm()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzdd() == i2);
        this.pos = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzhv
    public final <K, V> void zza(Map<K, V> map, zzgy<K, V> zzgyVar, zzfk zzfkVar) throws IOException {
        zzab(2);
        int iZzdd = zzdd();
        zzaa(iZzdd);
        int i = this.limit;
        this.limit = this.pos + iZzdd;
        try {
            Object objZza = zzgyVar.zzyw;
            Object objZza2 = zzgyVar.zzgq;
            while (true) {
                int iZzcn = zzcn();
                if (iZzcn == Integer.MAX_VALUE) {
                    map.put(objZza, objZza2);
                    return;
                }
                if (iZzcn == 1) {
                    objZza = zza(zzgyVar.zzyv, (Class<?>) null, (zzfk) null);
                } else if (iZzcn != 2) {
                    try {
                        if (!zzco()) {
                            throw new zzgf("Unable to parse map entry.");
                        }
                    } catch (zzgg unused) {
                        if (!zzco()) {
                            throw new zzgf("Unable to parse map entry.");
                        }
                    }
                } else {
                    objZza2 = zza(zzgyVar.zzyx, zzgyVar.zzgq.getClass(), zzfkVar);
                }
            }
        } finally {
            this.limit = i;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> T zzb(Class<T> cls, zzfk zzfkVar) throws IOException {
        zzab(3);
        return (T) zzd(zzhs.zzgl().zzf(cls), zzfkVar);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzb(List<Float> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzfv)) {
            int i3 = this.tag & 7;
            if (i3 == 2) {
                int iZzdd = zzdd();
                zzad(iZzdd);
                int i4 = this.pos + iZzdd;
                while (this.pos < i4) {
                    list.add(Float.valueOf(Float.intBitsToFloat(zzdi())));
                }
                return;
            }
            if (i3 != 5) {
                throw zzgf.zzfm();
            }
            do {
                list.add(Float.valueOf(readFloat()));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        int i5 = this.tag & 7;
        if (i5 == 2) {
            int iZzdd2 = zzdd();
            zzad(iZzdd2);
            int i6 = this.pos + iZzdd2;
            while (this.pos < i6) {
                zzfvVar.zzh(Float.intBitsToFloat(zzdi()));
            }
            return;
        }
        if (i5 != 5) {
            throw zzgf.zzfm();
        }
        do {
            zzfvVar.zzh(readFloat());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> void zzb(List<T> list, zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        int i;
        int i2 = this.tag;
        if ((i2 & 7) != 3) {
            throw zzgf.zzfm();
        }
        do {
            list.add(zzd(zzhwVar, zzfkVar));
            if (zzcm()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzdd() == i2);
        this.pos = i;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final <T> T zzc(zzhw<T> zzhwVar, zzfk zzfkVar) throws IOException {
        zzab(3);
        return (T) zzd(zzhwVar, zzfkVar);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzc(List<Long> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzgt)) {
            int i3 = this.tag & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(zzcp()));
                    if (zzcm()) {
                        return;
                    } else {
                        i = this.pos;
                    }
                } while (zzdd() == this.tag);
                this.pos = i;
                return;
            }
            if (i3 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd = this.pos + zzdd();
            while (this.pos < iZzdd) {
                list.add(Long.valueOf(zzde()));
            }
            zzae(iZzdd);
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i4 = this.tag & 7;
        if (i4 == 0) {
            do {
                zzgtVar.zzp(zzcp());
                if (zzcm()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i2;
            return;
        }
        if (i4 != 2) {
            throw zzgf.zzfm();
        }
        int iZzdd2 = this.pos + zzdd();
        while (this.pos < iZzdd2) {
            zzgtVar.zzp(zzde());
        }
        zzae(iZzdd2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcn() throws IOException {
        if (zzcm()) {
            return Integer.MAX_VALUE;
        }
        int iZzdd = zzdd();
        this.tag = iZzdd;
        if (iZzdd == this.zzru) {
            return Integer.MAX_VALUE;
        }
        return iZzdd >>> 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    @Override // com.google.android.gms.internal.vision.zzhv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzco() throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r7.zzcm()
            r6 = 0
            if (r0 != 0) goto Ld
            int r4 = r7.tag
            int r3 = r7.zzru
            if (r4 != r3) goto Le
        Ld:
            return r6
        Le:
            r2 = r4 & 7
            r5 = 1
            if (r2 == 0) goto L58
            if (r2 == r5) goto L52
            r0 = 2
            if (r2 == r0) goto L4a
            r1 = 4
            r0 = 3
            if (r2 == r0) goto L28
            r0 = 5
            if (r2 != r0) goto L23
            r7.zzz(r1)
            return r5
        L23:
            com.google.android.gms.internal.vision.zzgg r0 = com.google.android.gms.internal.vision.zzgf.zzfm()
            throw r0
        L28:
            int r4 = r4 >>> r0
            int r4 = r4 << r0
            r4 = r4 | r1
            r7.zzru = r4
        L2d:
            int r1 = r7.zzcn()
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r0) goto L3c
            boolean r0 = r7.zzco()
            if (r0 != 0) goto L2d
        L3c:
            int r1 = r7.tag
            int r0 = r7.zzru
            if (r1 != r0) goto L45
            r7.zzru = r3
            return r5
        L45:
            com.google.android.gms.internal.vision.zzgf r0 = com.google.android.gms.internal.vision.zzgf.zzfo()
            throw r0
        L4a:
            int r0 = r7.zzdd()
            r7.zzz(r0)
            return r5
        L52:
            r0 = 8
            r7.zzz(r0)
            return r5
        L58:
            int r1 = r7.limit
            int r0 = r7.pos
            int r1 = r1 - r0
            r4 = 10
            if (r1 < r4) goto L73
            byte[] r3 = r7.buffer
            r2 = r6
        L64:
            if (r2 >= r4) goto L73
            int r1 = r0 + 1
            r0 = r3[r0]
            if (r0 < 0) goto L6f
            r7.pos = r1
        L6e:
            return r5
        L6f:
            int r2 = r2 + 1
            r0 = r1
            goto L64
        L73:
            if (r6 >= r4) goto L7e
            byte r0 = r7.readByte()
            if (r0 >= 0) goto L6e
            int r6 = r6 + 1
            goto L73
        L7e:
            com.google.android.gms.internal.vision.zzgf r0 = com.google.android.gms.internal.vision.zzgf.zzfj()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzel.zzco():boolean");
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzcp() throws IOException {
        zzab(0);
        return zzde();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzcq() throws IOException {
        zzab(0);
        return zzde();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcr() throws IOException {
        zzab(0);
        return zzdd();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzcs() throws IOException {
        zzab(1);
        return zzdh();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzct() throws IOException {
        zzab(5);
        return zzdg();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final boolean zzcu() throws IOException {
        zzab(0);
        return zzdd() != 0;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final String zzcv() throws IOException {
        return zzg(true);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final zzeo zzcw() throws IOException {
        zzab(2);
        int iZzdd = zzdd();
        if (iZzdd == 0) {
            return zzeo.zzrx;
        }
        zzaa(iZzdd);
        zzeo zzeoVarZzc = this.zzrs ? zzeo.zzc(this.buffer, this.pos, iZzdd) : zzeo.zzb(this.buffer, this.pos, iZzdd);
        this.pos += iZzdd;
        return zzeoVarZzc;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcx() throws IOException {
        zzab(0);
        return zzdd();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcy() throws IOException {
        zzab(0);
        return zzdd();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzcz() throws IOException {
        zzab(5);
        return zzdg();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzd(List<Long> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzgt)) {
            int i3 = this.tag & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(zzcq()));
                    if (zzcm()) {
                        return;
                    } else {
                        i = this.pos;
                    }
                } while (zzdd() == this.tag);
                this.pos = i;
                return;
            }
            if (i3 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd = this.pos + zzdd();
            while (this.pos < iZzdd) {
                list.add(Long.valueOf(zzde()));
            }
            zzae(iZzdd);
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i4 = this.tag & 7;
        if (i4 == 0) {
            do {
                zzgtVar.zzp(zzcq());
                if (zzcm()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i2;
            return;
        }
        if (i4 != 2) {
            throw zzgf.zzfm();
        }
        int iZzdd2 = this.pos + zzdd();
        while (this.pos < iZzdd2) {
            zzgtVar.zzp(zzde());
        }
        zzae(iZzdd2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzda() throws IOException {
        zzab(1);
        return zzdh();
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final int zzdb() throws IOException {
        zzab(0);
        return zzez.zzaq(zzdd());
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final long zzdc() throws IOException {
        zzab(0);
        return zzez.zzd(zzde());
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zze(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzfz)) {
            int i3 = this.tag & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(zzcr()));
                    if (zzcm()) {
                        return;
                    } else {
                        i = this.pos;
                    }
                } while (zzdd() == this.tag);
                this.pos = i;
                return;
            }
            if (i3 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd = this.pos + zzdd();
            while (this.pos < iZzdd) {
                list.add(Integer.valueOf(zzdd()));
            }
            zzae(iZzdd);
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i4 = this.tag & 7;
        if (i4 == 0) {
            do {
                zzfzVar.zzbg(zzcr());
                if (zzcm()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i2;
            return;
        }
        if (i4 != 2) {
            throw zzgf.zzfm();
        }
        int iZzdd2 = this.pos + zzdd();
        while (this.pos < iZzdd2) {
            zzfzVar.zzbg(zzdd());
        }
        zzae(iZzdd2);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzf(List<Long> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzgt)) {
            int i3 = this.tag & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(zzcs()));
                    if (zzcm()) {
                        return;
                    } else {
                        i = this.pos;
                    }
                } while (zzdd() == this.tag);
                this.pos = i;
                return;
            }
            if (i3 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd = zzdd();
            zzac(iZzdd);
            int i4 = this.pos + iZzdd;
            while (this.pos < i4) {
                list.add(Long.valueOf(zzdj()));
            }
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i5 = this.tag & 7;
        if (i5 == 1) {
            do {
                zzgtVar.zzp(zzcs());
                if (zzcm()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i2;
            return;
        }
        if (i5 != 2) {
            throw zzgf.zzfm();
        }
        int iZzdd2 = zzdd();
        zzac(iZzdd2);
        int i6 = this.pos + iZzdd2;
        while (this.pos < i6) {
            zzgtVar.zzp(zzdj());
        }
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzg(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzfz)) {
            int i3 = this.tag & 7;
            if (i3 == 2) {
                int iZzdd = zzdd();
                zzad(iZzdd);
                int i4 = this.pos + iZzdd;
                while (this.pos < i4) {
                    list.add(Integer.valueOf(zzdi()));
                }
                return;
            }
            if (i3 != 5) {
                throw zzgf.zzfm();
            }
            do {
                list.add(Integer.valueOf(zzct()));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i5 = this.tag & 7;
        if (i5 == 2) {
            int iZzdd2 = zzdd();
            zzad(iZzdd2);
            int i6 = this.pos + iZzdd2;
            while (this.pos < i6) {
                zzfzVar.zzbg(zzdi());
            }
            return;
        }
        if (i5 != 5) {
            throw zzgf.zzfm();
        }
        do {
            zzfzVar.zzbg(zzct());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzh(List<Boolean> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzem)) {
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzgf.zzfm();
                }
                int iZzdd = this.pos + zzdd();
                while (this.pos < iZzdd) {
                    list.add(Boolean.valueOf(zzdd() != 0));
                }
                zzae(iZzdd);
                return;
            }
            do {
                list.add(Boolean.valueOf(zzcu()));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzem zzemVar = (zzem) list;
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd2 = this.pos + zzdd();
            while (this.pos < iZzdd2) {
                zzemVar.addBoolean(zzdd() != 0);
            }
            zzae(iZzdd2);
            return;
        }
        do {
            zzemVar.addBoolean(zzcu());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzi(List<String> list) throws IOException {
        zza(list, true);
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzj(List<zzeo> list) throws IOException {
        int i;
        if ((this.tag & 7) != 2) {
            throw zzgf.zzfm();
        }
        do {
            list.add(zzcw());
            if (zzcm()) {
                return;
            } else {
                i = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzk(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzfz)) {
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzgf.zzfm();
                }
                int iZzdd = this.pos + zzdd();
                while (this.pos < iZzdd) {
                    list.add(Integer.valueOf(zzdd()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzcx()));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd2 = this.pos + zzdd();
            while (this.pos < iZzdd2) {
                zzfzVar.zzbg(zzdd());
            }
            return;
        }
        do {
            zzfzVar.zzbg(zzcx());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzl(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzfz)) {
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzgf.zzfm();
                }
                int iZzdd = this.pos + zzdd();
                while (this.pos < iZzdd) {
                    list.add(Integer.valueOf(zzdd()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzcy()));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd2 = this.pos + zzdd();
            while (this.pos < iZzdd2) {
                zzfzVar.zzbg(zzdd());
            }
            return;
        }
        do {
            zzfzVar.zzbg(zzcy());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzm(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzfz)) {
            int i3 = this.tag & 7;
            if (i3 == 2) {
                int iZzdd = zzdd();
                zzad(iZzdd);
                int i4 = this.pos + iZzdd;
                while (this.pos < i4) {
                    list.add(Integer.valueOf(zzdi()));
                }
                return;
            }
            if (i3 != 5) {
                throw zzgf.zzfm();
            }
            do {
                list.add(Integer.valueOf(zzcz()));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i5 = this.tag & 7;
        if (i5 == 2) {
            int iZzdd2 = zzdd();
            zzad(iZzdd2);
            int i6 = this.pos + iZzdd2;
            while (this.pos < i6) {
                zzfzVar.zzbg(zzdi());
            }
            return;
        }
        if (i5 != 5) {
            throw zzgf.zzfm();
        }
        do {
            zzfzVar.zzbg(zzcz());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzn(List<Long> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzgt)) {
            int i3 = this.tag & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(zzda()));
                    if (zzcm()) {
                        return;
                    } else {
                        i = this.pos;
                    }
                } while (zzdd() == this.tag);
                this.pos = i;
                return;
            }
            if (i3 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd = zzdd();
            zzac(iZzdd);
            int i4 = this.pos + iZzdd;
            while (this.pos < i4) {
                list.add(Long.valueOf(zzdj()));
            }
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i5 = this.tag & 7;
        if (i5 == 1) {
            do {
                zzgtVar.zzp(zzda());
                if (zzcm()) {
                    return;
                } else {
                    i2 = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i2;
            return;
        }
        if (i5 != 2) {
            throw zzgf.zzfm();
        }
        int iZzdd2 = zzdd();
        zzac(iZzdd2);
        int i6 = this.pos + iZzdd2;
        while (this.pos < i6) {
            zzgtVar.zzp(zzdj());
        }
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzo(List<Integer> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzfz)) {
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzgf.zzfm();
                }
                int iZzdd = this.pos + zzdd();
                while (this.pos < iZzdd) {
                    list.add(Integer.valueOf(zzez.zzaq(zzdd())));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzdb()));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzfz zzfzVar = (zzfz) list;
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd2 = this.pos + zzdd();
            while (this.pos < iZzdd2) {
                zzfzVar.zzbg(zzez.zzaq(zzdd()));
            }
            return;
        }
        do {
            zzfzVar.zzbg(zzdb());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }

    @Override // com.google.android.gms.internal.vision.zzhv
    public final void zzp(List<Long> list) throws IOException {
        int i;
        int i2;
        if (!(list instanceof zzgt)) {
            int i3 = this.tag & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw zzgf.zzfm();
                }
                int iZzdd = this.pos + zzdd();
                while (this.pos < iZzdd) {
                    list.add(Long.valueOf(zzez.zzd(zzde())));
                }
                return;
            }
            do {
                list.add(Long.valueOf(zzdc()));
                if (zzcm()) {
                    return;
                } else {
                    i = this.pos;
                }
            } while (zzdd() == this.tag);
            this.pos = i;
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        int i4 = this.tag & 7;
        if (i4 != 0) {
            if (i4 != 2) {
                throw zzgf.zzfm();
            }
            int iZzdd2 = this.pos + zzdd();
            while (this.pos < iZzdd2) {
                zzgtVar.zzp(zzez.zzd(zzde()));
            }
            return;
        }
        do {
            zzgtVar.zzp(zzdc());
            if (zzcm()) {
                return;
            } else {
                i2 = this.pos;
            }
        } while (zzdd() == this.tag);
        this.pos = i2;
    }
}
