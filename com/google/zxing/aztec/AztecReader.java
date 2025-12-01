package com.google.zxing.aztec;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class AztecReader implements Reader {
    @Override // com.google.zxing.Reader
    public void reset() {
    }

    @Override // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap) throws NotFoundException, FormatException {
        return decode(binaryBitmap, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a A[LOOP:0: B:29:0x0058->B:30:0x005a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    @Override // com.google.zxing.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.Result decode(com.google.zxing.BinaryBitmap r9, java.util.Map<com.google.zxing.DecodeHintType, ?> r10) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r8 = this;
            com.google.zxing.aztec.detector.Detector r7 = new com.google.zxing.aztec.detector.Detector
            com.google.zxing.common.BitMatrix r0 = r9.getBlackMatrix()
            r7.<init>(r0)
            r6 = 0
            r5 = 0
            com.google.zxing.aztec.AztecDetectorResult r1 = r7.detect(r6)     // Catch: com.google.zxing.FormatException -> L1d com.google.zxing.NotFoundException -> L23
            com.google.zxing.ResultPoint[] r4 = r1.getPoints()     // Catch: com.google.zxing.FormatException -> L1d com.google.zxing.NotFoundException -> L23
            com.google.zxing.aztec.decoder.Decoder r0 = new com.google.zxing.aztec.decoder.Decoder     // Catch: com.google.zxing.FormatException -> L20 com.google.zxing.NotFoundException -> L26
            r0.<init>()     // Catch: com.google.zxing.FormatException -> L20 com.google.zxing.NotFoundException -> L26
            com.google.zxing.common.DecoderResult r0 = r0.decode(r1)     // Catch: com.google.zxing.FormatException -> L20 com.google.zxing.NotFoundException -> L26
            goto L29
        L1d:
            r2 = move-exception
            r4 = r5
            goto L21
        L20:
            r2 = move-exception
        L21:
            r3 = r5
            goto L2c
        L23:
            r3 = move-exception
            r4 = r5
            goto L27
        L26:
            r3 = move-exception
        L27:
            r2 = r5
            goto L2c
        L29:
            r2 = r5
            r5 = r0
            r3 = r2
        L2c:
            if (r5 != 0) goto L4b
            r0 = 1
            com.google.zxing.aztec.AztecDetectorResult r1 = r7.detect(r0)     // Catch: com.google.zxing.NotFoundException -> L41 com.google.zxing.FormatException -> L43
            com.google.zxing.ResultPoint[] r4 = r1.getPoints()     // Catch: com.google.zxing.NotFoundException -> L41 com.google.zxing.FormatException -> L43
            com.google.zxing.aztec.decoder.Decoder r0 = new com.google.zxing.aztec.decoder.Decoder     // Catch: com.google.zxing.NotFoundException -> L41 com.google.zxing.FormatException -> L43
            r0.<init>()     // Catch: com.google.zxing.NotFoundException -> L41 com.google.zxing.FormatException -> L43
            com.google.zxing.common.DecoderResult r5 = r0.decode(r1)     // Catch: com.google.zxing.NotFoundException -> L41 com.google.zxing.FormatException -> L43
            goto L4b
        L41:
            r0 = move-exception
            goto L44
        L43:
            r0 = move-exception
        L44:
            if (r3 != 0) goto L4a
            if (r2 == 0) goto L49
            throw r2
        L49:
            throw r0
        L4a:
            throw r3
        L4b:
            if (r10 == 0) goto L62
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            java.lang.Object r2 = r10.get(r0)
            com.google.zxing.ResultPointCallback r2 = (com.google.zxing.ResultPointCallback) r2
            if (r2 == 0) goto L62
            int r1 = r4.length
        L58:
            if (r6 >= r1) goto L62
            r0 = r4[r6]
            r2.foundPossibleResultPoint(r0)
            int r6 = r6 + 1
            goto L58
        L62:
            com.google.zxing.Result r3 = new com.google.zxing.Result
            java.lang.String r2 = r5.getText()
            byte[] r1 = r5.getRawBytes()
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.AZTEC
            r3.<init>(r2, r1, r4, r0)
            java.util.List r1 = r5.getByteSegments()
            if (r1 == 0) goto L7c
            com.google.zxing.ResultMetadataType r0 = com.google.zxing.ResultMetadataType.BYTE_SEGMENTS
            r3.putMetadata(r0, r1)
        L7c:
            java.lang.String r1 = r5.getECLevel()
            if (r1 == 0) goto L87
            com.google.zxing.ResultMetadataType r0 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL
            r3.putMetadata(r0, r1)
        L87:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecReader.decode(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result");
    }
}
