package qe;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class xf {
    public final int UU;
    public final int bU;
    public final long gU;
    public final long kU;

    public xf(byte[] bArr, int i, boolean z, boolean z2) throws IOException {
        LK lk = new LK(bArr, z, z2);
        this.UU = i;
        this.kU = lk.yZ();
        this.gU = lk.yZ();
        this.bU = (int) ((this.gU - this.kU) / i);
    }

    public static int[][] gU(XZ[] xzArr) {
        int[][] iArr = new int[xzArr.length][];
        for (int i = 0; i < xzArr.length; i++) {
            iArr[i] = new int[xzArr[i].UU.length];
            byte b = 0;
            for (int i2 = 1; i2 < xzArr[i].UU.length; i2++) {
                b = xzArr[i].UU[i2] == xzArr[i].UU[b] ? (byte) ((b & 1) + (b | 1)) : (byte) 0;
                iArr[i][i2] = b;
            }
        }
        return iArr;
    }
}
