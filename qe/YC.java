package qe;

import androidx.core.view.PointerIconCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.common.base.Ascii;
import com.nimbusds.jose.jwk.gen.OctetSequenceKeyGenerator;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.math.ec.rfc8032.Ed448;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class YC {
    public final C0484yC UU = new C0484yC();
    public static final int[] gU = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, 4090, 8185, 21, 248, 2042, PointerIconCompat.TYPE_ZOOM_IN, PointerIconCompat.TYPE_ZOOM_OUT, 249, 2043, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, PointerIconCompat.TYPE_GRAB, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, OctetSequenceKeyGenerator.MIN_KEY_SIZE_BITS, 113, Ed448.SIGNATURE_SIZE, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
    public static final byte[] kU = {Ascii.CR, Ascii.ETB, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.CAN, Ascii.RS, Ascii.FS, Ascii.FS, Ascii.RS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.RS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, Ascii.FS, 6, 10, 10, Ascii.FF, Ascii.CR, 6, 8, Ascii.VT, 10, 10, 8, Ascii.VT, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, Ascii.SI, 6, Ascii.FF, 10, Ascii.CR, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, Ascii.CR, 19, Ascii.CR, Ascii.SO, 6, Ascii.SI, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, Ascii.SI, Ascii.VT, Ascii.SO, Ascii.CR, Ascii.FS, Ascii.DC4, 22, Ascii.DC4, Ascii.DC4, 22, 22, 22, Ascii.ETB, 22, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.CAN, Ascii.ETB, Ascii.CAN, Ascii.CAN, 22, Ascii.ETB, Ascii.CAN, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.NAK, 22, Ascii.ETB, 22, Ascii.ETB, Ascii.ETB, Ascii.CAN, 22, Ascii.NAK, Ascii.DC4, 22, 22, Ascii.ETB, Ascii.ETB, Ascii.NAK, Ascii.ETB, 22, 22, Ascii.CAN, Ascii.NAK, 22, Ascii.ETB, Ascii.ETB, Ascii.NAK, Ascii.NAK, 22, Ascii.NAK, Ascii.ETB, 22, Ascii.ETB, Ascii.ETB, Ascii.DC4, 22, 22, 22, Ascii.ETB, 22, 22, Ascii.ETB, Ascii.SUB, Ascii.SUB, Ascii.DC4, 19, 22, Ascii.ETB, 22, Ascii.EM, Ascii.SUB, Ascii.SUB, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.SUB, Ascii.CAN, Ascii.EM, 19, Ascii.NAK, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.SUB, Ascii.ESC, Ascii.CAN, Ascii.NAK, Ascii.NAK, Ascii.SUB, Ascii.SUB, Ascii.FS, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.DC4, Ascii.CAN, Ascii.DC4, Ascii.NAK, 22, Ascii.NAK, Ascii.NAK, Ascii.ETB, 22, 22, Ascii.EM, Ascii.EM, Ascii.CAN, Ascii.CAN, Ascii.SUB, Ascii.ETB, Ascii.SUB, Ascii.ESC, Ascii.SUB, Ascii.SUB, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.FS, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.ESC, Ascii.SUB};
    public static final YC bU = new YC();

    private YC() {
        int i = 0;
        while (true) {
            byte[] bArr = kU;
            if (i >= bArr.length) {
                return;
            }
            int i2 = gU[i];
            byte b = bArr[i];
            C0484yC c0484yC = new C0484yC(i, b);
            C0484yC c0484yC2 = this.UU;
            while (b > 8) {
                int i3 = -8;
                while (i3 != 0) {
                    int i4 = b ^ i3;
                    i3 = (b & i3) << 1;
                    b = i4 == true ? 1 : 0;
                }
                b = b;
                int i5 = (-1) - (((-1) - (i2 >>> b)) | ((-1) - 255));
                if (c0484yC2.kU == null) {
                    int iUU = C0478xe.UU();
                    short s = (short) (((~(-20796)) & iUU) | ((~iUU) & (-20796)));
                    int iUU2 = C0478xe.UU();
                    short s2 = (short) (((~(-8962)) & iUU2) | ((~iUU2) & (-8962)));
                    int[] iArr = new int["ApE'\b\u0006\u001f<x|$N(`ppv\u001c`\u001eJ2\u0019\u0002hF|pyLk1\u0017\u0013@=6".length()];
                    Xr xr = new Xr("ApE'\b\u0006\u001f<x|$N(`ppv\u001c`\u001eJ2\u0019\u0002hF|pyLk1\u0017\u0013@=6");
                    int i6 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s3 = C0495yd.UU[i6 % C0495yd.UU.length];
                        int i7 = s + s;
                        int i8 = i6 * s2;
                        while (i8 != 0) {
                            int i9 = i7 ^ i8;
                            i8 = (i7 & i8) << 1;
                            i7 = i9;
                        }
                        iArr[i6] = abstractC0283bUUU.kj((s3 ^ i7) + iBj);
                        i6++;
                    }
                    throw new IllegalStateException(new String(iArr, 0, i6));
                }
                if (c0484yC2.kU[i5] == null) {
                    c0484yC2.kU[i5] = new C0484yC();
                }
                c0484yC2 = c0484yC2.kU[i5];
            }
            int i10 = 8 - b;
            int i11 = (i2 << i10) & 255;
            int i12 = 1 << i10;
            int i13 = i11;
            while (true) {
                int i14 = i11;
                int i15 = i12;
                while (i15 != 0) {
                    int i16 = i14 ^ i15;
                    i15 = (i14 & i15) << 1;
                    i14 = i16;
                }
                if (i13 < i14) {
                    c0484yC2.kU[i13] = c0484yC;
                    i13++;
                }
            }
            i = (i & 1) + (i | 1);
        }
    }

    private Object LGz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                byte[] bArr = (byte[]) objArr[0];
                OutputStream outputStream = (OutputStream) objArr[1];
                long j = 0;
                int i2 = 0;
                for (byte b : bArr) {
                    int i3 = (-1) - (((-1) - b) | ((-1) - 255));
                    int i4 = gU[i3];
                    int i5 = kU[i3];
                    long j2 = j << i5;
                    long j3 = i4;
                    j = (j2 + j3) - (j2 & j3);
                    while (i5 != 0) {
                        int i6 = i2 ^ i5;
                        i5 = (i2 & i5) << 1;
                        i2 = i6;
                    }
                    while (i2 >= 8) {
                        i2 -= 8;
                        outputStream.write((int) (j >> i2));
                    }
                }
                if (i2 > 0) {
                    outputStream.write((int) ((j << (8 - i2)) | (255 >>> i2)));
                    break;
                }
                break;
            case 2:
                long j4 = 0;
                for (byte b2 : (byte[]) objArr[0]) {
                    j4 += kU[(b2 + 255) - (b2 | 255)];
                }
                break;
        }
        return null;
    }

    public static Object iGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5:
                return bU;
            default:
                return null;
        }
    }

    void HF(byte[] bArr, OutputStream outputStream) throws IOException {
        LGz(257501, bArr, outputStream);
    }

    public Object mnz(int i, Object... objArr) {
        return LGz(i, objArr);
    }
}
