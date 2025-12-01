package qe;

import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class GK {
    public final short BU;
    public final short GU;
    public final byte[] JU;
    public final long KU;
    public final long PU;
    public final short QU;
    public final byte UU;
    public final short VU;
    public final short XU;
    public final int bU;
    public final long gU;
    public final int kU;
    public final boolean pU;
    public final boolean qU;
    public final short uU;
    public final short vU;
    public final short xU;

    public GK(C0514zZ c0514zZ) throws IOException {
        if (!Ke.UU(c0514zZ)) {
            short sUU = (short) (C0478xe.UU() ^ (731614243 ^ (-731626311)));
            int[] iArr = new int["Cek\u0018Zh\u001baid\u001ffjnh".length()];
            Xr xr = new Xr("Cek\u0018Zh\u001baid\u001ffjnh");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = sUU + sUU;
                int i3 = i;
                while (i3 != 0) {
                    int i4 = i2 ^ i3;
                    i3 = (i2 & i3) << 1;
                    i2 = i4;
                }
                iArr[i] = abstractC0283bUUU.kj(iBj - i2);
                i = (i & 1) + (i | 1);
            }
            throw new IOException(new String(iArr, 0, i));
        }
        byte bYZ = c0514zZ.YZ();
        int iUU = Xe.UU() ^ (-430314909);
        this.qU = bYZ == iUU;
        c0514zZ.Qb(this.qU);
        this.pU = c0514zZ.YZ() == iUU;
        c0514zZ.zb(this.pU);
        if (c0514zZ.YZ() != 1) {
            int i5 = ((155948872 | 851294092) & ((~155948872) | (~851294092))) ^ (-1005978423);
            int iUU2 = C0478xe.UU();
            int i6 = ((~(-1068383290)) & 837469886) | ((~837469886) & (-1068383290));
            throw new IOException(C0388nq.GU("\":>?98689)'a&,%]3!--\"'%", (short) (qd.UU() ^ i5), (short) (qd.UU() ^ (((~i6) & iUU2) | ((~iUU2) & i6)))));
        }
        this.UU = c0514zZ.YZ();
        int iUU3 = GZ.UU();
        this.JU = c0514zZ.ub((iUU3 | 768039523) & ((~iUU3) | (~768039523)));
        this.GU = c0514zZ.fb();
        this.VU = c0514zZ.fb();
        this.kU = c0514zZ.Eb();
        this.gU = c0514zZ.Ub();
        this.KU = c0514zZ.Ub();
        this.PU = c0514zZ.Ub();
        this.bU = c0514zZ.Eb();
        this.vU = c0514zZ.fb();
        this.QU = c0514zZ.fb();
        this.xU = c0514zZ.fb();
        this.XU = c0514zZ.fb();
        this.uU = c0514zZ.fb();
        this.BU = c0514zZ.fb();
    }
}
