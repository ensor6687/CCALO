package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;
import com.nimbusds.jose.jwk.gen.OctetSequenceKeyGenerator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class Encoder {
    public static final int DEFAULT_AZTEC_LAYERS = 0;
    public static final int DEFAULT_EC_PERCENT = 33;
    private static final int MAX_NB_BITS = 32;
    private static final int MAX_NB_BITS_COMPACT = 4;
    private static final int[] WORD_SIZE = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int totalBitsInLayer(int i, boolean z) {
        return ((z ? 88 : OctetSequenceKeyGenerator.MIN_KEY_SIZE_BITS) + (i * 16)) * i;
    }

    private Encoder() {
    }

    public static AztecCode encode(byte[] bArr) {
        return encode(bArr, 33, 0);
    }

    public static AztecCode encode(byte[] bArr, int i, int i2) {
        BitArray bitArrayStuffBits;
        boolean z;
        int iAbs;
        int i3;
        int i4;
        int i5;
        BitArray bitArrayEncode = new HighLevelEncoder(bArr).encode();
        int size = ((bitArrayEncode.getSize() * i) / 100) + 11;
        int size2 = bitArrayEncode.getSize() + size;
        int i6 = 4;
        if (i2 != 0) {
            z = i2 < 0;
            iAbs = Math.abs(i2);
            if (iAbs > (z ? 4 : 32)) {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i2)));
            }
            i3 = totalBitsInLayer(iAbs, z);
            i4 = WORD_SIZE[iAbs];
            int i7 = i3 - (i3 % i4);
            bitArrayStuffBits = stuffBits(bitArrayEncode, i4);
            if (bitArrayStuffBits.getSize() + size > i7) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z && bitArrayStuffBits.getSize() > i4 * 64) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
        } else {
            bitArrayStuffBits = null;
            int i8 = 0;
            int i9 = 0;
            while (i8 <= 32) {
                z = i8 <= 3;
                iAbs = z ? i8 + 1 : i8;
                i3 = totalBitsInLayer(iAbs, z);
                if (size2 > i3) {
                    i4 = i9;
                } else {
                    i4 = WORD_SIZE[iAbs];
                    if (i9 != i4) {
                        bitArrayStuffBits = stuffBits(bitArrayEncode, i4);
                    } else {
                        i4 = i9;
                    }
                    int i10 = i3 - (i3 % i4);
                    if ((!z || bitArrayStuffBits.getSize() <= i4 * 64) && bitArrayStuffBits.getSize() + size <= i10) {
                    }
                }
                i8++;
                i9 = i4;
                i6 = 4;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        BitArray bitArrayGenerateCheckWords = generateCheckWords(bitArrayStuffBits, i3, i4);
        int size3 = bitArrayStuffBits.getSize() / i4;
        BitArray bitArrayGenerateModeMessage = generateModeMessage(z, iAbs, size3);
        int i11 = iAbs * 4;
        int i12 = z ? i11 + 11 : i11 + 14;
        int[] iArr = new int[i12];
        int i13 = 2;
        if (z) {
            for (int i14 = 0; i14 < i12; i14++) {
                iArr[i14] = i14;
            }
            i5 = i12;
        } else {
            int i15 = i12 / 2;
            i5 = i12 + 1 + (((i15 - 1) / 15) * 2);
            int i16 = i5 / 2;
            for (int i17 = 0; i17 < i15; i17++) {
                iArr[(i15 - i17) - 1] = (i16 - r13) - 1;
                iArr[i15 + i17] = (i17 / 15) + i17 + i16 + 1;
            }
        }
        BitMatrix bitMatrix = new BitMatrix(i5);
        int i18 = 0;
        int i19 = 0;
        while (i18 < iAbs) {
            int i20 = (iAbs - i18) * i6;
            int i21 = z ? i20 + 9 : i20 + 12;
            int i22 = 0;
            while (i22 < i21) {
                int i23 = i22 * 2;
                int i24 = 0;
                while (i24 < i13) {
                    if (bitArrayGenerateCheckWords.get(i19 + i23 + i24)) {
                        int i25 = i18 * 2;
                        bitMatrix.set(iArr[i25 + i24], iArr[i25 + i22]);
                    }
                    if (bitArrayGenerateCheckWords.get((i21 * 2) + i19 + i23 + i24)) {
                        int i26 = i18 * 2;
                        bitMatrix.set(iArr[i26 + i22], iArr[((i12 - 1) - i26) - i24]);
                    }
                    if (bitArrayGenerateCheckWords.get((i21 * 4) + i19 + i23 + i24)) {
                        int i27 = (i12 - 1) - (i18 * 2);
                        bitMatrix.set(iArr[i27 - i24], iArr[i27 - i22]);
                    }
                    if (bitArrayGenerateCheckWords.get((i21 * 6) + i19 + i23 + i24)) {
                        int i28 = i18 * 2;
                        bitMatrix.set(iArr[((i12 - 1) - i28) - i22], iArr[i28 + i24]);
                    }
                    i24++;
                    i13 = 2;
                }
                i22++;
                i13 = 2;
            }
            i19 += i21 * 8;
            i18++;
            i6 = 4;
            i13 = 2;
        }
        drawModeMessage(bitMatrix, z, i5, bitArrayGenerateModeMessage);
        if (z) {
            drawBullsEye(bitMatrix, i5 / 2, 5);
        } else {
            int i29 = i5 / 2;
            drawBullsEye(bitMatrix, i29, 7);
            int i30 = 0;
            int i31 = 0;
            while (i31 < (i12 / 2) - 1) {
                for (int i32 = i29 & 1; i32 < i5; i32 += 2) {
                    int i33 = i29 - i30;
                    bitMatrix.set(i33, i32);
                    int i34 = i29 + i30;
                    bitMatrix.set(i34, i32);
                    bitMatrix.set(i32, i33);
                    bitMatrix.set(i32, i34);
                }
                i31 += 15;
                i30 += 16;
            }
        }
        AztecCode aztecCode = new AztecCode();
        aztecCode.setCompact(z);
        aztecCode.setSize(i5);
        aztecCode.setLayers(iAbs);
        aztecCode.setCodeWords(size3);
        aztecCode.setMatrix(bitMatrix);
        return aztecCode;
    }

    private static void drawBullsEye(BitMatrix bitMatrix, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bitMatrix.set(i5, i4);
                    bitMatrix.set(i5, i6);
                    bitMatrix.set(i4, i5);
                    bitMatrix.set(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bitMatrix.set(i7, i7);
        int i8 = i7 + 1;
        bitMatrix.set(i8, i7);
        bitMatrix.set(i7, i8);
        int i9 = i + i2;
        bitMatrix.set(i9, i7);
        bitMatrix.set(i9, i8);
        bitMatrix.set(i9, i9 - 1);
    }

    static BitArray generateModeMessage(boolean z, int i, int i2) {
        BitArray bitArray = new BitArray();
        if (z) {
            bitArray.appendBits(i - 1, 2);
            bitArray.appendBits(i2 - 1, 6);
            return generateCheckWords(bitArray, 28, 4);
        }
        bitArray.appendBits(i - 1, 5);
        bitArray.appendBits(i2 - 1, 11);
        return generateCheckWords(bitArray, 40, 4);
    }

    private static void drawModeMessage(BitMatrix bitMatrix, boolean z, int i, BitArray bitArray) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (bitArray.get(i3)) {
                    bitMatrix.set(i4, i2 - 5);
                }
                if (bitArray.get(i3 + 7)) {
                    bitMatrix.set(i2 + 5, i4);
                }
                if (bitArray.get(20 - i3)) {
                    bitMatrix.set(i4, i2 + 5);
                }
                if (bitArray.get(27 - i3)) {
                    bitMatrix.set(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (bitArray.get(i3)) {
                bitMatrix.set(i5, i2 - 7);
            }
            if (bitArray.get(i3 + 10)) {
                bitMatrix.set(i2 + 7, i5);
            }
            if (bitArray.get(29 - i3)) {
                bitMatrix.set(i5, i2 + 7);
            }
            if (bitArray.get(39 - i3)) {
                bitMatrix.set(i2 - 7, i5);
            }
            i3++;
        }
    }

    private static BitArray generateCheckWords(BitArray bitArray, int i, int i2) {
        int size = bitArray.getSize() / i2;
        ReedSolomonEncoder reedSolomonEncoder = new ReedSolomonEncoder(getGF(i2));
        int i3 = i / i2;
        int[] iArrBitsToWords = bitsToWords(bitArray, i2, i3);
        reedSolomonEncoder.encode(iArrBitsToWords, i3 - size);
        BitArray bitArray2 = new BitArray();
        bitArray2.appendBits(0, i % i2);
        for (int i4 : iArrBitsToWords) {
            bitArray2.appendBits(i4, i2);
        }
        return bitArray2;
    }

    private static int[] bitsToWords(BitArray bitArray, int i, int i2) {
        int[] iArr = new int[i2];
        int size = bitArray.getSize() / i;
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i4 |= bitArray.get((i3 * i) + i5) ? 1 << ((i - i5) - 1) : 0;
            }
            iArr[i3] = i4;
        }
        return iArr;
    }

    private static GenericGF getGF(int i) {
        if (i == 4) {
            return GenericGF.AZTEC_PARAM;
        }
        if (i == 6) {
            return GenericGF.AZTEC_DATA_6;
        }
        if (i == 8) {
            return GenericGF.AZTEC_DATA_8;
        }
        if (i == 10) {
            return GenericGF.AZTEC_DATA_10;
        }
        if (i == 12) {
            return GenericGF.AZTEC_DATA_12;
        }
        throw new IllegalArgumentException("Unsupported word size " + i);
    }

    static BitArray stuffBits(BitArray bitArray, int i) {
        BitArray bitArray2 = new BitArray();
        int size = bitArray.getSize();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < size) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= size || bitArray.get(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                bitArray2.appendBits(i7, i);
            } else if (i7 == 0) {
                bitArray2.appendBits(i4 | 1, i);
            } else {
                bitArray2.appendBits(i4, i);
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return bitArray2;
    }
}
