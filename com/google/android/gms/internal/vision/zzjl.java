package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzjl {
    private zzfe zzade;
    private int zzadf;
    private final ByteBuffer zzsw;

    private zzjl(ByteBuffer byteBuffer) {
        this.zzsw = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    private zzjl(byte[] bArr, int i, int i2) {
        this(ByteBuffer.wrap(bArr, i, i2));
    }

    private static int zza(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt < 2048) {
                i3 += (127 - cCharAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char cCharAt2 = charSequence.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i += (127 - cCharAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                throw new IllegalArgumentException(new StringBuilder(39).append("Unpaired surrogate at index ").append(i2).toString());
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        throw new IllegalArgumentException(new StringBuilder(54).append("UTF-8 length does not fit in int: ").append(i3 + 4294967296L).toString());
    }

    public static int zzav(int i) {
        return zzbd(i << 3);
    }

    public static int zzaw(int i) {
        if (i >= 0) {
            return zzbd(i);
        }
        return 10;
    }

    public static int zzb(int i, zzjt zzjtVar) {
        int iZzav = zzav(i);
        int iZzeq = zzjtVar.zzeq();
        return iZzav + zzbd(iZzeq) + iZzeq;
    }

    public static int zzb(int i, String str) {
        return zzav(i) + zzn(str);
    }

    public static int zzbd(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    private final void zzbu(int i) throws IOException {
        byte b = (byte) i;
        if (!this.zzsw.hasRemaining()) {
            throw new zzjm(this.zzsw.position(), this.zzsw.limit());
        }
        this.zzsw.put(b);
    }

    public static int zzd(int i, long j) {
        return zzav(i) + (((-128) & j) == 0 ? 1 : ((-16384) & j) == 0 ? 2 : ((-2097152) & j) == 0 ? 3 : ((-268435456) & j) == 0 ? 4 : ((-34359738368L) & j) == 0 ? 5 : ((-4398046511104L) & j) == 0 ? 6 : ((-562949953421312L) & j) == 0 ? 7 : ((-72057594037927936L) & j) == 0 ? 8 : (j & Long.MIN_VALUE) == 0 ? 9 : 10);
    }

    private final void zzd(int i, int i2) throws IOException {
        zzbv((i << 3) | i2);
    }

    private static void zzd(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        char cCharAt;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        char c = 57343;
        int i2 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i2 < length) {
                char cCharAt2 = charSequence.charAt(i2);
                if (cCharAt2 < 128) {
                    byteBuffer.put((byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    byteBuffer.put((byte) ((cCharAt2 >>> 6) | 960));
                    byteBuffer.put((byte) ((cCharAt2 & '?') | 128));
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i3 = i2 + 1;
                        if (i3 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i3);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                byteBuffer.put((byte) ((codePoint & 63) | 128));
                                i2 = i3;
                            } else {
                                i2 = i3;
                            }
                        }
                        throw new IllegalArgumentException(new StringBuilder(39).append("Unpaired surrogate at index ").append(i2 - 1).toString());
                    }
                    byteBuffer.put((byte) ((cCharAt2 >>> '\f') | 480));
                    byteBuffer.put((byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put((byte) ((cCharAt2 & '?') | 128));
                    i2++;
                }
                i2++;
            }
            return;
        }
        try {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i4 = iRemaining + iArrayOffset;
            while (i2 < length2) {
                int i5 = i2 + iArrayOffset;
                if (i5 >= i4 || (cCharAt = charSequence.charAt(i2)) >= 128) {
                    break;
                }
                bArrArray[i5] = (byte) cCharAt;
                i2++;
            }
            if (i2 == length2) {
                i = iArrayOffset + length2;
            } else {
                i = iArrayOffset + i2;
                while (i2 < length2) {
                    char cCharAt4 = charSequence.charAt(i2);
                    if (cCharAt4 < 128 && i < i4) {
                        int i6 = i + 1;
                        bArrArray[i] = (byte) cCharAt4;
                        i = i6;
                    } else if (cCharAt4 < 2048 && i <= i4 - 2) {
                        int i7 = i + 1;
                        bArrArray[i] = (byte) ((cCharAt4 >>> 6) | 960);
                        i += 2;
                        bArrArray[i7] = (byte) ((cCharAt4 & '?') | 128);
                    } else {
                        if ((cCharAt4 >= 55296 && c >= cCharAt4) || i > i4 - 3) {
                            if (i > i4 - 4) {
                                throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(cCharAt4).append(" at index ").append(i).toString());
                            }
                            int i8 = i2 + 1;
                            if (i8 != charSequence.length()) {
                                char cCharAt5 = charSequence.charAt(i8);
                                if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                    int codePoint2 = Character.toCodePoint(cCharAt4, cCharAt5);
                                    bArrArray[i] = (byte) ((codePoint2 >>> 18) | 240);
                                    bArrArray[i + 1] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                    int i9 = i + 3;
                                    bArrArray[i + 2] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                    i += 4;
                                    bArrArray[i9] = (byte) ((codePoint2 & 63) | 128);
                                    i2 = i8;
                                } else {
                                    i2 = i8;
                                }
                            }
                            throw new IllegalArgumentException(new StringBuilder(39).append("Unpaired surrogate at index ").append(i2 - 1).toString());
                        }
                        bArrArray[i] = (byte) ((cCharAt4 >>> '\f') | 480);
                        int i10 = i + 2;
                        bArrArray[i + 1] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                        i += 3;
                        bArrArray[i10] = (byte) ((cCharAt4 & '?') | 128);
                    }
                    i2++;
                    c = 57343;
                }
            }
            byteBuffer.position(i - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    public static int zzi(int i, int i2) {
        return zzav(i) + zzaw(i2);
    }

    public static zzjl zzk(byte[] bArr) {
        return zzl(bArr, 0, bArr.length);
    }

    public static zzjl zzl(byte[] bArr, int i, int i2) {
        return new zzjl(bArr, 0, i2);
    }

    public static int zzn(String str) {
        int iZza = zza(str);
        return zzbd(iZza) + iZza;
    }

    private final void zzq(long j) throws IOException {
        while (((-128) & j) != 0) {
            zzbu((((int) j) & 127) | 128);
            j >>>= 7;
        }
        zzbu((int) j);
    }

    public final void zza(int i, float f) throws IOException {
        zzd(i, 5);
        int iFloatToIntBits = Float.floatToIntBits(f);
        if (this.zzsw.remaining() < 4) {
            throw new zzjm(this.zzsw.position(), this.zzsw.limit());
        }
        this.zzsw.putInt(iFloatToIntBits);
    }

    public final void zza(int i, zzjt zzjtVar) throws IOException {
        zzd(i, 2);
        if (zzjtVar.zzadp < 0) {
            zzjtVar.zzeq();
        }
        zzbv(zzjtVar.zzadp);
        zzjtVar.zza(this);
    }

    public final void zza(int i, String str) throws IOException {
        zzd(i, 2);
        try {
            int iZzbd = zzbd(str.length());
            if (iZzbd != zzbd(str.length() * 3)) {
                zzbv(zza(str));
                zzd(str, this.zzsw);
                return;
            }
            int iPosition = this.zzsw.position();
            if (this.zzsw.remaining() < iZzbd) {
                throw new zzjm(iPosition + iZzbd, this.zzsw.limit());
            }
            this.zzsw.position(iPosition + iZzbd);
            zzd(str, this.zzsw);
            int iPosition2 = this.zzsw.position();
            this.zzsw.position(iPosition);
            zzbv((iPosition2 - iPosition) - iZzbd);
            this.zzsw.position(iPosition2);
        } catch (BufferOverflowException e) {
            zzjm zzjmVar = new zzjm(this.zzsw.position(), this.zzsw.limit());
            zzjmVar.initCause(e);
            throw zzjmVar;
        }
    }

    public final void zzb(int i, boolean z) throws IOException {
        zzd(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        if (!this.zzsw.hasRemaining()) {
            throw new zzjm(this.zzsw.position(), this.zzsw.limit());
        }
        this.zzsw.put(b);
    }

    public final void zzbv(int i) throws IOException {
        while ((i & (-128)) != 0) {
            zzbu((i & 127) | 128);
            i >>>= 7;
        }
        zzbu(i);
    }

    public final void zze(int i, int i2) throws IOException {
        zzd(i, 0);
        if (i2 >= 0) {
            zzbv(i2);
        } else {
            zzq(i2);
        }
    }

    public final void zze(int i, zzhf zzhfVar) throws IOException {
        if (this.zzade == null) {
            this.zzade = zzfe.zza(this.zzsw);
            this.zzadf = this.zzsw.position();
        } else if (this.zzadf != this.zzsw.position()) {
            this.zzade.write(this.zzsw.array(), this.zzadf, this.zzsw.position() - this.zzadf);
            this.zzadf = this.zzsw.position();
        }
        zzfe zzfeVar = this.zzade;
        zzfeVar.zza(2, zzhfVar);
        zzfeVar.flush();
        this.zzadf = this.zzsw.position();
    }

    public final void zzea() {
        if (this.zzsw.remaining() != 0) {
            throw new IllegalStateException(String.format("Did not write as much data as expected, %s bytes remaining.", Integer.valueOf(this.zzsw.remaining())));
        }
    }

    public final void zzi(int i, long j) throws IOException {
        zzd(i, 0);
        zzq(j);
    }

    public final void zzl(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.zzsw.remaining() < length) {
            throw new zzjm(this.zzsw.position(), this.zzsw.limit());
        }
        this.zzsw.put(bArr, 0, length);
    }
}
