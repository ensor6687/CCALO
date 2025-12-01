package com.google.android.gms.internal.vision;

import java.nio.ByteBuffer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
abstract class zziy {
    zziy() {
    }

    static void zzc(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        int length = charSequence.length();
        int iPosition = byteBuffer.position();
        int i2 = 0;
        while (i2 < length) {
            try {
                char cCharAt = charSequence.charAt(i2);
                if (cCharAt >= 128) {
                    break;
                }
                byteBuffer.put(iPosition + i2, (byte) cCharAt);
                i2++;
            } catch (IndexOutOfBoundsException unused) {
                throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(i2)).append(" at index ").append(byteBuffer.position() + Math.max(i2, (iPosition - byteBuffer.position()) + 1)).toString());
            }
        }
        if (i2 == length) {
            byteBuffer.position(iPosition + i2);
            return;
        }
        iPosition += i2;
        while (i2 < length) {
            char cCharAt2 = charSequence.charAt(i2);
            if (cCharAt2 < 128) {
                byteBuffer.put(iPosition, (byte) cCharAt2);
            } else if (cCharAt2 < 2048) {
                i = iPosition + 1;
                try {
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                    byteBuffer.put(i, (byte) ((cCharAt2 & '?') | 128));
                    iPosition = i;
                } catch (IndexOutOfBoundsException unused2) {
                    iPosition = i;
                    throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(i2)).append(" at index ").append(byteBuffer.position() + Math.max(i2, (iPosition - byteBuffer.position()) + 1)).toString());
                }
            } else {
                if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                    i = i2 + 1;
                    if (i != length) {
                        try {
                            char cCharAt3 = charSequence.charAt(i);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                int i3 = iPosition + 1;
                                try {
                                    byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | 240));
                                    int i4 = iPosition + 2;
                                    try {
                                        byteBuffer.put(i3, (byte) (((codePoint >>> 12) & 63) | 128));
                                        iPosition += 3;
                                        byteBuffer.put(i4, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                        i2 = i;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        i2 = i;
                                        iPosition = i4;
                                        throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(i2)).append(" at index ").append(byteBuffer.position() + Math.max(i2, (iPosition - byteBuffer.position()) + 1)).toString());
                                    }
                                } catch (IndexOutOfBoundsException unused4) {
                                    iPosition = i3;
                                    i2 = i;
                                    throw new ArrayIndexOutOfBoundsException(new StringBuilder(37).append("Failed writing ").append(charSequence.charAt(i2)).append(" at index ").append(byteBuffer.position() + Math.max(i2, (iPosition - byteBuffer.position()) + 1)).toString());
                                }
                            } else {
                                i2 = i;
                            }
                        } catch (IndexOutOfBoundsException unused5) {
                        }
                    }
                    throw new zzja(i2, length);
                }
                i = iPosition + 1;
                byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                iPosition += 2;
                byteBuffer.put(i, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
            }
            i2++;
            iPosition++;
        }
        byteBuffer.position(iPosition);
    }

    abstract int zzb(int i, byte[] bArr, int i2, int i3);

    abstract int zzb(CharSequence charSequence, byte[] bArr, int i, int i2);

    abstract void zzb(CharSequence charSequence, ByteBuffer byteBuffer);

    final boolean zzg(byte[] bArr, int i, int i2) {
        return zzb(0, bArr, i, i2) == 0;
    }

    abstract String zzi(byte[] bArr, int i, int i2) throws zzgf;
}
