package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class Vd extends AbstractC0283bU {
    private static final int KU = 1921;
    private static final int PU = 2048;
    private static final int gU = 127;

    @Override // qe.AbstractC0283bU
    public int Zj() {
        return KK.UU() ^ (((~745377993) & 974468384) | ((~974468384) & 745377993));
    }

    @Override // qe.AbstractC0283bU
    public int bj(int i) {
        if (i == 0) {
            return 0;
        }
        return i - 127;
    }

    @Override // qe.AbstractC0283bU
    public boolean fj(int i) {
        return i >= 0 && (i <= 0 || i >= ((279867629 | 279867501) & ((~279867629) | (~279867501)))) && i < (qd.UU() ^ 609671165);
    }

    @Override // qe.AbstractC0283bU
    public int kj(int i) {
        int i2 = i % KU;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            int i3 = KU;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
        }
        return i2 + 127;
    }
}
