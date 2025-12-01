package qe;

/* renamed from: qe.zV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0511zV {
    public boolean KU;
    public boolean PU;
    public int UU;
    public int bU;
    public C0511zV gU;
    public C0511zV kU;
    public final byte[] vU;

    public C0511zV() {
        this.vU = new byte[2048];
        this.KU = true;
        this.PU = false;
    }

    public C0511zV(C0511zV c0511zV) {
        this(c0511zV.vU, c0511zV.bU, c0511zV.UU);
        c0511zV.PU = true;
    }

    public C0511zV(byte[] bArr, int i, int i2) {
        this.vU = bArr;
        this.bU = i;
        this.UU = i2;
        this.KU = false;
        this.PU = true;
    }

    private Object mxz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                C0511zV c0511zV = this.gU;
                if (c0511zV == this) {
                    throw new IllegalStateException();
                }
                if (!c0511zV.KU) {
                    return null;
                }
                int i2 = this.UU - this.bU;
                int i3 = 2048 - c0511zV.UU;
                int i4 = c0511zV.PU ? 0 : c0511zV.bU;
                if (i2 > (i3 & i4) + (i3 | i4)) {
                    return null;
                }
                mnz(103004, c0511zV, Integer.valueOf(i2));
                C0223Hw.Mdz(267804, this);
                return null;
            case 2:
                C0511zV c0511zV2 = this.kU;
                C0511zV c0511zV3 = c0511zV2 != this ? c0511zV2 : null;
                C0511zV c0511zV4 = this.gU;
                c0511zV4.kU = c0511zV2;
                this.kU.gU = c0511zV4;
                this.kU = null;
                this.gU = null;
                return c0511zV3;
            case 3:
                C0511zV c0511zV5 = (C0511zV) objArr[0];
                c0511zV5.gU = this;
                c0511zV5.kU = this.kU;
                this.kU.gU = c0511zV5;
                this.kU = c0511zV5;
                return c0511zV5;
            case 4:
                C0511zV c0511zV6 = (C0511zV) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                if (!c0511zV6.KU) {
                    throw new IllegalArgumentException();
                }
                int i5 = c0511zV6.UU;
                if (i5 + iIntValue > 2048) {
                    if (c0511zV6.PU) {
                        throw new IllegalArgumentException();
                    }
                    int i6 = c0511zV6.bU;
                    if ((i5 + iIntValue) - i6 > 2048) {
                        throw new IllegalArgumentException();
                    }
                    byte[] bArr = c0511zV6.vU;
                    System.arraycopy(bArr, i6, bArr, 0, i5 - i6);
                    c0511zV6.UU -= c0511zV6.bU;
                    c0511zV6.bU = 0;
                }
                System.arraycopy(this.vU, this.bU, c0511zV6.vU, c0511zV6.UU, iIntValue);
                c0511zV6.UU += iIntValue;
                int i7 = this.bU;
                this.bU = (i7 & iIntValue) + (i7 | iIntValue);
                return null;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return mxz(i, objArr);
    }
}
