package com.google.android.gms.internal.vision;

import java.nio.ByteBuffer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class zzjb extends zziy {
    zzjb() {
    }

    private static int zza(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return zziw.zzbr(i);
        }
        if (i2 == 1) {
            return zziw.zzt(i, zziu.zza(bArr, j));
        }
        if (i2 == 2) {
            return zziw.zzc(i, zziu.zza(bArr, j), zziu.zza(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
    
        return -1;
     */
    @Override // com.google.android.gms.internal.vision.zziy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int zzb(int r17, byte[] r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzjb.zzb(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.vision.zziy
    final int zzb(CharSequence charSequence, byte[] bArr, int i, int i2) {
        long j;
        int i3;
        char cCharAt;
        long j2 = i;
        long j3 = i2 + j2;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(length - 1)).append(" at index ").append(i + i2).toString());
        }
        int i4 = 0;
        while (true) {
            j = 1;
            if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            zziu.zza(bArr, j2, (byte) cCharAt);
            i4++;
            j2 = 1 + j2;
        }
        if (i4 == length) {
            return (int) j2;
        }
        while (i4 < length) {
            char cCharAt2 = charSequence.charAt(i4);
            if (cCharAt2 >= 128 || j2 >= j3) {
                if (cCharAt2 < 2048 && j2 <= j3 - 2) {
                    long j4 = j2 + j;
                    zziu.zza(bArr, j2, (byte) ((cCharAt2 >>> 6) | 960));
                    j2 += 2;
                    zziu.zza(bArr, j4, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j2 > j3 - 3) {
                        if (j2 > j3 - 4) {
                            if (55296 > cCharAt2 || cCharAt2 > 57343 || ((i3 = i4 + 1) != length && Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                throw new ArrayIndexOutOfBoundsException(new StringBuilder(46).append("Failed writing ").append(cCharAt2).append(" at index ").append(j2).toString());
                            }
                            throw new zzja(i4, length);
                        }
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt3 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                j = 1;
                                zziu.zza(bArr, j2, (byte) ((codePoint >>> 18) | 240));
                                zziu.zza(bArr, j2 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j5 = j2 + 3;
                                zziu.zza(bArr, j2 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j2 += 4;
                                zziu.zza(bArr, j5, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new zzja(i4 - 1, length);
                    }
                    zziu.zza(bArr, j2, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j6 = j2 + 2;
                    zziu.zza(bArr, j2 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j2 += 3;
                    zziu.zza(bArr, j6, (byte) ((cCharAt2 & '?') | 128));
                }
                j = 1;
            } else {
                zziu.zza(bArr, j2, (byte) cCharAt2);
                j2 += j;
            }
            i4++;
        }
        return (int) j2;
    }

    @Override // com.google.android.gms.internal.vision.zziy
    final void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        long j;
        char c;
        int i;
        int i2;
        char cCharAt;
        long jZzb = zziu.zzb(byteBuffer);
        long jPosition = byteBuffer.position() + jZzb;
        long jLimit = byteBuffer.limit() + jZzb;
        int length = charSequence.length();
        if (length > jLimit - jPosition) {
            throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(length - 1)).append(" at index ").append(byteBuffer.limit()).toString());
        }
        int i3 = 0;
        while (true) {
            j = 1;
            c = 128;
            if (i3 >= length || (cCharAt = charSequence.charAt(i3)) >= 128) {
                break;
            }
            zziu.zza(jPosition, (byte) cCharAt);
            i3++;
            jPosition = 1 + jPosition;
        }
        if (i3 == length) {
            byteBuffer.position((int) (jPosition - jZzb));
            return;
        }
        while (i3 < length) {
            char cCharAt2 = charSequence.charAt(i3);
            if (cCharAt2 >= c || jPosition >= jLimit) {
                if (cCharAt2 < 2048 && jPosition <= jLimit - 2) {
                    long j2 = jPosition + j;
                    zziu.zza(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                    jPosition += 2;
                    zziu.zza(j2, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                        if (jPosition > jLimit - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i = i3 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i)))) {
                                throw new zzja(i3, length);
                            }
                            throw new ArrayIndexOutOfBoundsException(new StringBuilder(46).append("Failed writing ").append(cCharAt2).append(" at index ").append(jPosition).toString());
                        }
                        i2 = i3 + 1;
                        if (i2 != length) {
                            char cCharAt3 = charSequence.charAt(i2);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                zziu.zza(jPosition, (byte) ((codePoint >>> 18) | 240));
                                c = 128;
                                zziu.zza(jPosition + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j3 = jPosition + 3;
                                zziu.zza(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                jPosition += 4;
                                zziu.zza(j3, (byte) ((codePoint & 63) | 128));
                            } else {
                                i3 = i2;
                            }
                        }
                        throw new zzja(i3 - 1, length);
                    }
                    zziu.zza(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j4 = jPosition + 2;
                    zziu.zza(jPosition + j, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    jPosition += 3;
                    zziu.zza(j4, (byte) ((cCharAt2 & '?') | 128));
                }
                i2 = i3;
                c = 128;
            } else {
                zziu.zza(jPosition, (byte) cCharAt2);
                i2 = i3;
                jPosition += j;
            }
            i3 = i2 + 1;
            j = 1;
        }
        byteBuffer.position((int) (jPosition - jZzb));
    }

    @Override // com.google.android.gms.internal.vision.zziy
    final String zzi(byte[] bArr, int i, int i2) throws zzgf {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bZza = zziu.zza(bArr, i);
            if (!zzix.zzd(bZza)) {
                break;
            }
            i++;
            zzix.zza(bZza, cArr, i4);
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte bZza2 = zziu.zza(bArr, i);
            if (zzix.zzd(bZza2)) {
                int i6 = i4 + 1;
                zzix.zza(bZza2, cArr, i4);
                while (i5 < i3) {
                    byte bZza3 = zziu.zza(bArr, i5);
                    if (!zzix.zzd(bZza3)) {
                        break;
                    }
                    i5++;
                    zzix.zza(bZza3, cArr, i6);
                    i6++;
                }
                i4 = i6;
                i = i5;
            } else if (zzix.zze(bZza2)) {
                if (i5 >= i3) {
                    throw zzgf.zzfp();
                }
                i += 2;
                zzix.zza(bZza2, zziu.zza(bArr, i5), cArr, i4);
                i4++;
            } else if (zzix.zzf(bZza2)) {
                if (i5 >= i3 - 1) {
                    throw zzgf.zzfp();
                }
                int i7 = i + 2;
                i += 3;
                zzix.zza(bZza2, zziu.zza(bArr, i5), zziu.zza(bArr, i7), cArr, i4);
                i4++;
            } else {
                if (i5 >= i3 - 2) {
                    throw zzgf.zzfp();
                }
                byte bZza4 = zziu.zza(bArr, i5);
                int i8 = i + 3;
                byte bZza5 = zziu.zza(bArr, i + 2);
                i += 4;
                zzix.zza(bZza2, bZza4, bZza5, zziu.zza(bArr, i8), cArr, i4);
                i4 += 2;
            }
        }
        return new String(cArr, 0, i4);
    }
}
