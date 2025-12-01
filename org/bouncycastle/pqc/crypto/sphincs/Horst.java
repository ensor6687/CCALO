package org.bouncycastle.pqc.crypto.sphincs;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import org.bouncycastle.crypto.DataLengthException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
class Horst {
    static final int HORST_K = 32;
    static final int HORST_LOGT = 16;
    static final int HORST_SIGBYTES = 13312;
    static final int HORST_SKBYTES = 32;
    static final int HORST_T = 65536;
    static final int N_MASKS = 32;

    Horst() {
    }

    static void expand_seed(byte[] bArr, byte[] bArr2) throws DataLengthException, IllegalArgumentException {
        Seed.prg(bArr, 0, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE, bArr2, 0);
    }

    static int horst_sign(HashFunctions hashFunctions, byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) throws DataLengthException, IllegalArgumentException {
        byte[] bArr6 = new byte[2097152];
        byte[] bArr7 = new byte[4194272];
        expand_seed(bArr6, bArr3);
        int i2 = 0;
        while (true) {
            hashFunctions = hashFunctions;
            if (i2 >= 65536) {
                break;
            }
            hashFunctions.hash_n_n(bArr7, (65535 + i2) * 32, bArr6, i2 * 32);
            i2++;
        }
        for (int i3 = 0; i3 < 16; i3++) {
            long j = (1 << (16 - i3)) - 1;
            int i4 = 1 << (15 - i3);
            long j2 = i4 - 1;
            for (int i5 = 0; i5 < i4; i5++) {
                hashFunctions.hash_2n_n_mask(bArr7, (int) ((i5 + j2) * 32), bArr7, (int) (((i5 * 2) + j) * 32), bArr4, i3 * 64);
            }
        }
        int i6 = 2016;
        while (i6 < 4064) {
            bArr[i] = bArr7[i6];
            i6++;
            i++;
        }
        for (int i7 = 0; i7 < 32; i7++) {
            int i8 = i7 * 2;
            int i9 = (bArr5[i8] & 255) + ((bArr5[i8 + 1] & 255) << 8);
            int i10 = 0;
            while (i10 < 32) {
                bArr[i] = bArr6[(i9 * 32) + i10];
                i10++;
                i++;
            }
            int i11 = i9 + 65535;
            for (int i12 = 0; i12 < 10; i12++) {
                int i13 = (i11 & 1) != 0 ? i11 + 1 : i11 - 1;
                int i14 = 0;
                while (i14 < 32) {
                    bArr[i] = bArr7[(i13 * 32) + i14];
                    i14++;
                    i++;
                }
                i11 = (i13 - 1) / 2;
            }
        }
        for (int i15 = 0; i15 < 32; i15++) {
            bArr2[i15] = bArr7[i15];
        }
        return HORST_SIGBYTES;
    }

    static int horst_verify(HashFunctions hashFunctions, byte[] bArr, byte[] bArr2, int i, byte[] bArr3, byte[] bArr4) {
        byte[] bArr5 = new byte[1024];
        int i2 = i + 2048;
        int i3 = 0;
        while (true) {
            byte[] bArr6 = bArr3;
            HashFunctions hashFunctions2 = hashFunctions;
            if (i3 >= 32) {
                for (int i4 = 0; i4 < 32; i4++) {
                    bArr5 = bArr5;
                    bArr6 = bArr6;
                    hashFunctions2.hash_2n_n_mask(bArr5, i4 * 32, bArr2, i + (i4 * 64), bArr6, 640);
                }
                for (int i5 = 0; i5 < 16; i5++) {
                    bArr5 = bArr5;
                    hashFunctions2 = hashFunctions2;
                    hashFunctions2.hash_2n_n_mask(bArr5, i5 * 32, bArr5, i5 * 64, bArr6, TypedValues.Transition.TYPE_AUTO_TRANSITION);
                }
                for (int i6 = 0; i6 < 8; i6++) {
                    bArr5 = bArr5;
                    hashFunctions2 = hashFunctions2;
                    hashFunctions2.hash_2n_n_mask(bArr5, i6 * 32, bArr5, i6 * 64, bArr6, 768);
                }
                for (int i7 = 0; i7 < 4; i7++) {
                    bArr5 = bArr5;
                    hashFunctions2 = hashFunctions2;
                    hashFunctions2.hash_2n_n_mask(bArr5, i7 * 32, bArr5, i7 * 64, bArr6, 832);
                }
                for (int i8 = 0; i8 < 2; i8++) {
                    bArr5 = bArr5;
                    hashFunctions2 = hashFunctions2;
                    hashFunctions2.hash_2n_n_mask(bArr5, i8 * 32, bArr5, i8 * 64, bArr6, 896);
                }
                hashFunctions2.hash_2n_n_mask(bArr, 0, bArr5, 0, bArr6, 960);
                return 0;
            }
            int i9 = i3 * 2;
            int i10 = (bArr4[i9] & 255) + ((bArr4[i9 + 1] & 255) << 8);
            if ((i10 & 1) == 0) {
                hashFunctions2.hash_n_n(bArr5, 0, bArr2, i2);
                for (int i11 = 0; i11 < 32; i11++) {
                    bArr5[i11 + 32] = bArr2[i2 + 32 + i11];
                }
            } else {
                hashFunctions2.hash_n_n(bArr5, 32, bArr2, i2);
                for (int i12 = 0; i12 < 32; i12++) {
                    bArr5[i12] = bArr2[i2 + 32 + i12];
                }
            }
            i2 += 64;
            for (int i13 = 1; i13 < 10; i13++) {
                i10 >>>= 1;
                if ((i10 & 1) == 0) {
                    hashFunctions2.hash_2n_n_mask(bArr5, 0, bArr5, 0, bArr6, (i13 - 1) * 64);
                    for (int i14 = 0; i14 < 32; i14++) {
                        bArr5[i14 + 32] = bArr2[i2 + i14];
                    }
                } else {
                    hashFunctions2.hash_2n_n_mask(bArr5, 32, bArr5, 0, bArr6, (i13 - 1) * 64);
                    for (int i15 = 0; i15 < 32; i15++) {
                        bArr5[i15] = bArr2[i2 + i15];
                    }
                }
                i2 += 32;
            }
            int i16 = i10 >>> 1;
            hashFunctions2.hash_2n_n_mask(bArr5, 0, bArr5, 0, bArr6, 576);
            for (int i17 = 0; i17 < 32; i17++) {
                if (bArr2[(i16 * 32) + i + i17] != bArr5[i17]) {
                    for (int i18 = 0; i18 < 32; i18++) {
                        bArr[i18] = 0;
                    }
                    return -1;
                }
            }
            i3++;
        }
    }
}
