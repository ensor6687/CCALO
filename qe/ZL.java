package qe;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class ZL implements OV {
    public final C0358kL KU;
    public int UU = 0;
    public final CRC32 bU = new CRC32();
    public final InterfaceC0353jw gU;
    public final Inflater kU;

    public ZL(OV ov) {
        if (ov == null) {
            int iUU = qd.UU();
            throw new IllegalArgumentException(C0300eb.QU("5095)*g\u0004vX*0*)", (short) ((iUU | (-21333)) & ((~iUU) | (~(-21333))))));
        }
        Inflater inflater = new Inflater(true);
        this.kU = inflater;
        InterfaceC0353jw interfaceC0353jwVU = HV.vU(ov);
        this.gU = interfaceC0353jwVU;
        this.KU = new C0358kL(interfaceC0353jwVU, inflater);
    }

    public static void PU(InputStream inputStream, File file) throws IOException {
        if (!file.exists()) {
            file.createNewFile();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        int iUU = Bf.UU();
        try {
            byte[] bArr = new byte[(iUU | 1185741519) & ((~iUU) | (~1185741519))];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == ((1670293670 ^ 865910580) ^ (-1343362963))) {
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object VBz(int r26, java.lang.Object... r27) throws java.util.zip.DataFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1150
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.ZL.VBz(int, java.lang.Object[]):java.lang.Object");
    }

    private void kU(String str, int i, int i2) throws IOException {
        VBz(36053, str, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws DataFormatException, IOException {
        VBz(139894, new Object[0]);
    }

    @Override // qe.OV
    public Object mnz(int i, Object... objArr) {
        return VBz(i, objArr);
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) VBz(184502, new Object[0]);
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) throws IOException {
        return ((Long) VBz(262538, c0431tL, Long.valueOf(j))).longValue();
    }
}
