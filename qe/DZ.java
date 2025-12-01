package qe;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class DZ {
    private final boolean KU;
    public final long UU;
    public final long bU;
    public final byte[] gU;
    public final long kU;

    public DZ(byte[] bArr, boolean z, boolean z2) throws IOException {
        this.KU = (-1) - (((-1) - bArr[0]) | ((-1) - 1)) != 0;
        this.gU = (byte[]) bArr.clone();
        LK lk = new LK(bArr, z, z2);
        this.UU = lk.yZ();
        this.kU = lk.yZ();
        this.bU = lk.yZ();
    }

    public String Gk() throws IOException {
        byte b;
        if (this.KU) {
            return new String(VX.UU(this.bU, (int) this.kU));
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < this.gU.length && (b = this.gU[i]) != 0; i = (i & 1) + (i | 1)) {
            sb.append((char) b);
        }
        return sb.toString();
    }

    public boolean qk() {
        return this.KU;
    }
}
