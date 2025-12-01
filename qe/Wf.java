package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class Wf extends AbstractC0283bU {
    private static final int KU = 127;
    private static final int PU = 128;
    private static final int gU = 1;

    @Override // qe.AbstractC0283bU
    public int Zj() {
        int iUU = C0333iU.UU();
        int i = ((~(-1220988365)) & 1880229280) | ((~1880229280) & (-1220988365));
        return (iUU | i) & ((~iUU) | (~i));
    }

    @Override // qe.AbstractC0283bU
    public int bj(int i) {
        return (i & (-1)) + (i | (-1));
    }

    @Override // qe.AbstractC0283bU
    public boolean fj(int i) {
        if (i >= 1) {
            int iUU = ZK.UU();
            if (i < (((~1651574893) & iUU) | ((~iUU) & 1651574893))) {
                return true;
            }
        }
        return false;
    }

    @Override // qe.AbstractC0283bU
    public int kj(int i) {
        int i2 = i % 127;
        int i3 = i2 < 0 ? (i2 & 127) + (i2 | 127) : i2;
        int i4 = 1;
        while (i4 != 0) {
            int i5 = i3 ^ i4;
            i4 = (i3 & i4) << 1;
            i3 = i5;
        }
        return i3;
    }
}
