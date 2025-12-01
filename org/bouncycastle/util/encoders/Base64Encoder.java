package org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Base64Encoder implements Encoder {
    protected final byte[] encodingTable = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    protected byte padding = kotlin.io.encoding.Base64.padSymbol;
    protected final byte[] decodingTable = new byte[128];

    public Base64Encoder() {
        initialiseDecodingTable();
    }

    private int decodeLastBlock(OutputStream outputStream, char c, char c2, char c3, char c4) throws IOException {
        char c5 = this.padding;
        if (c3 == c5) {
            if (c4 != c5) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            byte[] bArr = this.decodingTable;
            byte b = bArr[c];
            byte b2 = bArr[c2];
            if ((b | b2) < 0) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            outputStream.write((b << 2) | (b2 >> 4));
            return 1;
        }
        if (c4 == c5) {
            byte[] bArr2 = this.decodingTable;
            byte b3 = bArr2[c];
            byte b4 = bArr2[c2];
            byte b5 = bArr2[c3];
            if ((b3 | b4 | b5) < 0) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            outputStream.write((b3 << 2) | (b4 >> 4));
            outputStream.write((b4 << 4) | (b5 >> 2));
            return 2;
        }
        byte[] bArr3 = this.decodingTable;
        byte b6 = bArr3[c];
        byte b7 = bArr3[c2];
        byte b8 = bArr3[c3];
        byte b9 = bArr3[c4];
        if ((b6 | b7 | b8 | b9) < 0) {
            throw new IOException("invalid characters encountered at end of base64 data");
        }
        outputStream.write((b6 << 2) | (b7 >> 4));
        outputStream.write((b7 << 4) | (b8 >> 2));
        outputStream.write((b8 << 6) | b9);
        return 3;
    }

    private boolean ignore(char c) {
        return c == '\n' || c == '\r' || c == '\t' || c == ' ';
    }

    private int nextI(String str, int i, int i2) {
        while (i < i2 && ignore(str.charAt(i))) {
            i++;
        }
        return i;
    }

    private int nextI(byte[] bArr, int i, int i2) {
        while (i < i2 && ignore((char) bArr[i])) {
            i++;
        }
        return i;
    }

    @Override // org.bouncycastle.util.encoders.Encoder
    public int decode(String str, OutputStream outputStream) throws IOException {
        int length = str.length();
        while (length > 0 && ignore(str.charAt(length - 1))) {
            length--;
        }
        int i = 0;
        if (length == 0) {
            return 0;
        }
        int i2 = length;
        int i3 = 0;
        while (i2 > 0 && i3 != 4) {
            if (!ignore(str.charAt(i2 - 1))) {
                i3++;
            }
            i2--;
        }
        int iNextI = nextI(str, 0, i2);
        while (iNextI < i2) {
            byte b = this.decodingTable[str.charAt(iNextI)];
            int iNextI2 = nextI(str, iNextI + 1, i2);
            byte b2 = this.decodingTable[str.charAt(iNextI2)];
            int iNextI3 = nextI(str, iNextI2 + 1, i2);
            byte b3 = this.decodingTable[str.charAt(iNextI3)];
            int iNextI4 = nextI(str, iNextI3 + 1, i2);
            int i4 = iNextI4 + 1;
            byte b4 = this.decodingTable[str.charAt(iNextI4)];
            if ((b | b2 | b3 | b4) < 0) {
                throw new IOException("invalid characters encountered in base64 data");
            }
            outputStream.write((b << 2) | (b2 >> 4));
            outputStream.write((b2 << 4) | (b3 >> 2));
            outputStream.write((b3 << 6) | b4);
            i += 3;
            iNextI = nextI(str, i4, i2);
        }
        int iNextI5 = nextI(str, iNextI, length);
        int iNextI6 = nextI(str, iNextI5 + 1, length);
        int iNextI7 = nextI(str, iNextI6 + 1, length);
        return i + decodeLastBlock(outputStream, str.charAt(iNextI5), str.charAt(iNextI6), str.charAt(iNextI7), str.charAt(nextI(str, iNextI7 + 1, length)));
    }

    @Override // org.bouncycastle.util.encoders.Encoder
    public int decode(byte[] bArr, int i, int i2, OutputStream outputStream) throws IOException {
        int i3 = i2 + i;
        while (i3 > i && ignore((char) bArr[i3 - 1])) {
            i3--;
        }
        int i4 = 0;
        if (i3 == 0) {
            return 0;
        }
        int i5 = i3;
        int i6 = 0;
        while (i5 > i && i6 != 4) {
            if (!ignore((char) bArr[i5 - 1])) {
                i6++;
            }
            i5--;
        }
        int iNextI = nextI(bArr, i, i5);
        while (iNextI < i5) {
            byte b = this.decodingTable[bArr[iNextI]];
            int iNextI2 = nextI(bArr, iNextI + 1, i5);
            byte b2 = this.decodingTable[bArr[iNextI2]];
            int iNextI3 = nextI(bArr, iNextI2 + 1, i5);
            byte b3 = this.decodingTable[bArr[iNextI3]];
            int iNextI4 = nextI(bArr, iNextI3 + 1, i5);
            int i7 = iNextI4 + 1;
            byte b4 = this.decodingTable[bArr[iNextI4]];
            if ((b | b2 | b3 | b4) < 0) {
                throw new IOException("invalid characters encountered in base64 data");
            }
            outputStream.write((b << 2) | (b2 >> 4));
            outputStream.write((b2 << 4) | (b3 >> 2));
            outputStream.write((b3 << 6) | b4);
            i4 += 3;
            iNextI = nextI(bArr, i7, i5);
        }
        int iNextI5 = nextI(bArr, iNextI, i3);
        int iNextI6 = nextI(bArr, iNextI5 + 1, i3);
        int iNextI7 = nextI(bArr, iNextI6 + 1, i3);
        return i4 + decodeLastBlock(outputStream, (char) bArr[iNextI5], (char) bArr[iNextI6], (char) bArr[iNextI7], (char) bArr[nextI(bArr, iNextI7 + 1, i3)]);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    @Override // org.bouncycastle.util.encoders.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int encode(byte[] r10, int r11, int r12, java.io.OutputStream r13) throws java.io.IOException {
        /*
            r9 = this;
            int r3 = r12 % 3
            int r12 = r12 - r3
            r4 = r11
        L4:
            int r6 = r11 + r12
            r8 = 4
            r5 = 2
            if (r4 >= r6) goto L4c
            r0 = r10[r4]
            r2 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r4 + 1
            r0 = r10[r0]
            r7 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r4 + 2
            r5 = r10[r0]
            r6 = r5 & 255(0xff, float:3.57E-43)
            byte[] r1 = r9.encodingTable
            int r0 = r2 >>> 2
            r0 = r0 & 63
            r0 = r1[r0]
            r13.write(r0)
            byte[] r1 = r9.encodingTable
            int r2 = r2 << r8
            int r0 = r7 >>> 4
            r2 = r2 | r0
            r0 = r2 & 63
            r0 = r1[r0]
            r13.write(r0)
            byte[] r2 = r9.encodingTable
            int r1 = r7 << 2
            int r0 = r6 >>> 6
            r1 = r1 | r0
            r0 = r1 & 63
            r0 = r2[r0]
            r13.write(r0)
            byte[] r1 = r9.encodingTable
            r0 = r5 & 63
            r0 = r1[r0]
            r13.write(r0)
            int r4 = r4 + 3
            goto L4
        L4c:
            r1 = 1
            if (r3 == r1) goto L59
            if (r3 == r5) goto L75
        L51:
            int r0 = r12 / 3
            int r0 = r0 * r8
            if (r3 != 0) goto L57
            r8 = 0
        L57:
            int r0 = r0 + r8
            return r0
        L59:
            r0 = r10[r6]
            r1 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r1 >>> 2
            r2 = r0 & 63
            int r1 = r1 << r8
            r1 = r1 & 63
            byte[] r0 = r9.encodingTable
            r0 = r0[r2]
            r13.write(r0)
            byte[] r0 = r9.encodingTable
            r0 = r0[r1]
            r13.write(r0)
            byte r0 = r9.padding
            goto L9d
        L75:
            r0 = r10[r6]
            r2 = r0 & 255(0xff, float:3.57E-43)
            int r6 = r6 + r1
            r0 = r10[r6]
            r1 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r2 >>> 2
            r4 = r0 & 63
            int r2 = r2 << r8
            int r0 = r1 >>> 4
            r2 = r2 | r0
            r2 = r2 & 63
            int r1 = r1 << r5
            r1 = r1 & 63
            byte[] r0 = r9.encodingTable
            r0 = r0[r4]
            r13.write(r0)
            byte[] r0 = r9.encodingTable
            r0 = r0[r2]
            r13.write(r0)
            byte[] r0 = r9.encodingTable
            r0 = r0[r1]
        L9d:
            r13.write(r0)
            byte r0 = r9.padding
            r13.write(r0)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.encoders.Base64Encoder.encode(byte[], int, int, java.io.OutputStream):int");
    }

    protected void initialiseDecodingTable() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.decodingTable;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = -1;
            i2++;
        }
        while (true) {
            byte[] bArr2 = this.encodingTable;
            if (i >= bArr2.length) {
                return;
            }
            this.decodingTable[bArr2[i]] = (byte) i;
            i++;
        }
    }
}
