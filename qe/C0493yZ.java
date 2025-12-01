package qe;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: qe.yZ, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0493yZ implements AutoCloseable {
    private C0520zr KU;
    private final String PU;
    private final C0514zZ QU;
    private C0421qr UU;
    private final GK VU;
    private C0421qr bU;
    private C0520zr gU;
    private C0421qr kU;
    private final List<C0446vK> vU = new ArrayList();

    public C0493yZ(String str) throws IOException {
        this.PU = str;
        this.QU = new C0514zZ(new File(this.PU));
        this.VU = new GK(this.QU);
        this.QU.seek(this.VU.PU);
        short s = 0;
        while (s < this.VU.uU) {
            this.vU.add(new C0446vK(this.QU));
            int i = 1;
            while (i != 0) {
                int i2 = s ^ i;
                i = (s & i) << 1;
                s = i2 == true ? 1 : 0;
            }
        }
        this.bU = new C0421qr(OsU(this.vU.get(this.VU.BU)));
        for (C0446vK c0446vK : this.vU) {
            switch (IZ.UU[EnumC0400pZ.UU(c0446vK.gU).ordinal()]) {
                case 1:
                    this.gU = new C0520zr(OsU(c0446vK), (int) (c0446vK.xU / c0446vK.vU), this.QU.Xb(), this.QU.xb());
                    break;
                case 2:
                    this.KU = new C0520zr(OsU(c0446vK), (int) (c0446vK.xU / c0446vK.vU), this.QU.Xb(), this.QU.xb());
                    break;
                case 3:
                    String strVbU = this.bU.vbU(c0446vK.kU);
                    if (strVbU.equals(C0317gZ.KU("M\u0012\u0012\u000f\u0010{{", (short) (ZK.UU() ^ (KK.UU() ^ ((1642755247 | 2006113667) & ((~1642755247) | (~2006113667)))))))) {
                        this.kU = new C0421qr(OsU(c0446vK));
                    }
                    int iUU = C0478xe.UU();
                    int i3 = ((~1671468082) & 1843664705) | ((~1843664705) & 1671468082);
                    if (strVbU.equals(C0300eb.QU("N\u0006\u001c\u0012\u0018\u001a\u0019", (short) (GZ.UU() ^ ((iUU | i3) & ((~iUU) | (~i3))))))) {
                        this.UU = new C0421qr(OsU(c0446vK));
                        break;
                    } else {
                        break;
                    }
            }
        }
    }

    private C0406qK UU(String str) throws IOException {
        C0406qK c0406qKBU = bU(str, this.gU, this.UU);
        return c0406qKBU != null ? c0406qKBU : bU(str, this.KU, this.kU);
    }

    private C0406qK bU(String str, C0520zr c0520zr, C0421qr c0421qr) throws IOException {
        if (c0520zr == null || c0421qr == null) {
            return null;
        }
        for (C0406qK c0406qK : c0520zr.UU) {
            String strVbU = c0421qr.vbU(c0406qK.UU);
            if (strVbU != null && strVbU.equals(str)) {
                return c0406qK;
            }
        }
        return null;
    }

    public int DsU() {
        if (!this.QU.Xb()) {
            return (1227459678 | 1227459674) & ((~1227459678) | (~1227459674));
        }
        int i = 756106381 ^ 832028837;
        return (i | 478577696) & ((~i) | (~478577696));
    }

    public byte[] OsU(C0446vK c0446vK) throws IOException {
        byte[] bArr = new byte[(int) c0446vK.xU];
        this.QU.seek(c0446vK.QU);
        if (this.QU.read(bArr) == c0446vK.xU) {
            return bArr;
        }
        int i = 1362865625 ^ 1191078797;
        int i2 = (i | (-398822905)) & ((~i) | (~(-398822905)));
        int i3 = (745984936 | (-745981606)) & ((~745984936) | (~(-745981606)));
        int iUU = C0478xe.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        int iUU2 = C0478xe.UU();
        throw new IOException(C0290cX.uU("Ysz|tr-\u0001z*yiyyj$vgdthmk\u001c_[mY", s, (short) ((iUU2 | i3) & ((~iUU2) | (~i3)))));
    }

    public boolean QsU() {
        return this.QU.Xb();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        try {
            this.QU.close();
        } catch (IOException e) {
        }
    }

    public long hsU(String str) throws IOException {
        C0406qK c0406qKUU = UU(str);
        if (c0406qKUU == null) {
            return 0L;
        }
        return c0406qKUU.bU;
    }

    public boolean lsU() {
        return this.QU.xb();
    }

    public C0446vK zsU(String str) throws IOException {
        for (C0446vK c0446vK : this.vU) {
            String strVbU = this.bU.vbU(c0446vK.kU);
            if (strVbU != null && strVbU.equals(str)) {
                return c0446vK;
            }
        }
        return null;
    }
}
