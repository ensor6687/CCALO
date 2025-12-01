package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zf extends AbstractC0283bU {
    private static final int KU = 63488;
    private static final int PU = 65536;
    private static final int gU = 2048;

    private static int bU(int i, int i2) {
        int i3 = i % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    @Override // qe.AbstractC0283bU
    public int Zj() {
        int i = (339227865 | 1371909193) & ((~339227865) | (~1371909193));
        return (i | 1174233232) & ((~i) | (~1174233232));
    }

    @Override // qe.AbstractC0283bU
    public int bj(int i) {
        int i2 = -2048;
        while (i2 != 0) {
            int i3 = i ^ i2;
            i2 = (i & i2) << 1;
            i = i3;
        }
        return i;
    }

    @Override // qe.AbstractC0283bU
    public boolean fj(int i) {
        if (i < ((((~1153558348) & 1027616736) | ((~1027616736) & 1153558348)) ^ 2038546604)) {
            return false;
        }
        int iUU = GZ.UU();
        return i < ((iUU | 767973995) & ((~iUU) | (~767973995)));
    }

    @Override // qe.AbstractC0283bU
    public int kj(int i) {
        int iBU = bU(i, ((~1871217340) & 1871215292) | ((~1871215292) & 1871217340));
        int i2 = 2048;
        while (i2 != 0) {
            int i3 = iBU ^ i2;
            i2 = (iBU & i2) << 1;
            iBU = i3;
        }
        return iBU;
    }
}
