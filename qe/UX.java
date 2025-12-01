package qe;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class UX extends FilterOutputStream {
    public static int bU = 0;
    public static double UU = 0.0d;

    public UX(OutputStream outputStream) {
        super(outputStream);
    }

    public static void gU(UX ux, C0354jx c0354jx, byte[] bArr) throws IOException {
        xmz(221454, ux, c0354jx, bArr);
    }

    public static void kU(UX ux, C0354jx c0354jx) throws IOException {
        xmz(103005, ux, c0354jx);
    }

    public static Object xmz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                UX ux = (UX) objArr[0];
                C0354jx c0354jx = (C0354jx) objArr[1];
                byte[] bArr = (byte[]) objArr[2];
                byte[] bArr2 = c0354jx.vU;
                if (bArr2 != null) {
                    for (int i2 = 0; i2 < bArr2.length; i2++) {
                        ux.write((-1) - (((-1) - (bArr2[i2] ^ bArr[i2 % 4])) | ((-1) - 255)));
                    }
                }
                return null;
            case 5:
                UX ux2 = (UX) objArr[0];
                int iIntValue = ((Integer) ((C0354jx) objArr[1]).mnz(381103, new Object[0])).intValue();
                if (iIntValue > 125) {
                    if (iIntValue <= 65535) {
                        int i3 = iIntValue >> 8;
                        ux2.write((i3 + 255) - (i3 | 255));
                        ux2.write(iIntValue & 255);
                    } else {
                        ux2.write(0);
                        ux2.write(0);
                        ux2.write(0);
                        ux2.write(0);
                        ux2.write((-1) - (((-1) - (iIntValue >> 24)) | ((-1) - 255)));
                        ux2.write((iIntValue >> 16) & 255);
                        ux2.write((-1) - (((-1) - (iIntValue >> 8)) | ((-1) - 255)));
                        ux2.write((-1) - (((-1) - iIntValue) | ((-1) - 255)));
                    }
                }
                return null;
            default:
                return null;
        }
    }
}
