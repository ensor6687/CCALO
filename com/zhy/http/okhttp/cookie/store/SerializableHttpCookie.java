package com.zhy.http.okhttp.cookie.store;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0333iU;
import qe.C0388nq;
import qe.C0491yW;
import qe.C0495yd;
import qe.GW;
import qe.KK;
import qe.QN;
import qe.Xe;
import qe.Xr;
import qe.ZK;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class SerializableHttpCookie implements Serializable {
    private static final long serialVersionUID = 6374381323722046732L;
    public transient GW clientCookie;
    public final transient GW cookie;

    public SerializableHttpCookie(GW gw) {
        this.cookie = gw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [int] */
    private Object Acz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                GW gw = this.cookie;
                GW gw2 = this.clientCookie;
                return gw2 != null ? gw2 : gw;
            case 2:
            default:
                return null;
            case 3:
                ObjectInputStream objectInputStream = (ObjectInputStream) objArr[0];
                String str = (String) objectInputStream.readObject();
                String str2 = (String) objectInputStream.readObject();
                long j = objectInputStream.readLong();
                String str3 = (String) objectInputStream.readObject();
                String str4 = (String) objectInputStream.readObject();
                boolean z = objectInputStream.readBoolean();
                boolean z2 = objectInputStream.readBoolean();
                boolean z3 = objectInputStream.readBoolean();
                objectInputStream.readBoolean();
                C0491yW c0491yW = new C0491yW();
                if (str == null) {
                    throw new NullPointerException(C0388nq.GU("\u0017\t\u0014\u000bD`_A\u000f\u0015\u000b\n", (short) (KK.UU() ^ (-1814)), (short) (KK.UU() ^ (-18033))));
                }
                if (!str.trim().equals(str)) {
                    int iUU = Xe.UU();
                    short s = (short) (((~(-25069)) & iUU) | ((~iUU) & (-25069)));
                    int[] iArr = new int["\u0005x\u0006~:\u0005\u0010=\r\u000f\u0015A\u0017\u0016\u000e\u0013\u0014\r\r".length()];
                    Xr xr = new Xr("\u0005x\u0006~:\u0005\u0010=\r\u000f\u0015A\u0017\u0016\u000e\u0013\u0014\r\r");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int i3 = (s & s) + (s | s);
                        iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((i3 & s) + (i3 | s)) + i2));
                        int i4 = 1;
                        while (i4 != 0) {
                            int i5 = i2 ^ i4;
                            i4 = (i2 & i4) << 1;
                            i2 = i5;
                        }
                    }
                    throw new IllegalArgumentException(new String(iArr, 0, i2));
                }
                c0491yW.kU = str;
                if (str2 == null) {
                    short sUU = (short) (C0333iU.UU() ^ 17468);
                    int iUU2 = C0333iU.UU();
                    short s2 = (short) (((~22852) & iUU2) | ((~iUU2) & 22852));
                    int[] iArr2 = new int["\u0004\u0016Ah$$SzE^2K\u0012".length()];
                    Xr xr2 = new Xr("\u0004\u0016Ah$$SzE^2K\u0012");
                    short s3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj = abstractC0283bUUU2.bj(iHm2);
                        short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                        int i6 = sUU + sUU;
                        int i7 = s3 * s2;
                        int i8 = (i6 & i7) + (i6 | i7);
                        iArr2[s3] = abstractC0283bUUU2.kj((((~i8) & s4) | ((~s4) & i8)) + iBj);
                        s3 = (s3 & 1) + (s3 | 1);
                    }
                    throw new NullPointerException(new String(iArr2, 0, s3));
                }
                if (!str2.trim().equals(str2)) {
                    short sUU2 = (short) (Bf.UU() ^ (-10384));
                    int[] iArr3 = new int[",\u0018$.\u001fZ%0]-/5a76.34--".length()];
                    Xr xr3 = new Xr(",\u0018$.\u001fZ%0]-/5a76.34--");
                    int i9 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        int i10 = sUU2 + sUU2;
                        int i11 = i9;
                        while (i11 != 0) {
                            int i12 = i10 ^ i11;
                            i11 = (i10 & i11) << 1;
                            i10 = i12;
                        }
                        iArr3[i9] = abstractC0283bUUU3.kj(iBj2 - i10);
                        i9++;
                    }
                    throw new IllegalArgumentException(new String(iArr3, 0, i9));
                }
                c0491yW.KU = str2;
                if (j <= 0) {
                    j = Long.MIN_VALUE;
                }
                if (j > QN.UU) {
                    j = 253402300799999L;
                }
                c0491yW.UU = j;
                c0491yW.VU = true;
                C0491yW c0491yW2 = z3 ? (C0491yW) C0491yW.iXz(262652, c0491yW, str3, true) : (C0491yW) C0491yW.iXz(262652, c0491yW, str3, false);
                int iUU3 = ZK.UU();
                short s5 = (short) ((iUU3 | 11810) & ((~iUU3) | (~11810)));
                int[] iArr4 = new int["\u0012".length()];
                Xr xr4 = new Xr("\u0012");
                int i13 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    int i14 = ((~i13) & s5) | ((~s5) & i13);
                    iArr4[i13] = abstractC0283bUUU4.kj((i14 & iBj3) + (i14 | iBj3));
                    i13++;
                }
                if (!str4.startsWith(new String(iArr4, 0, i13))) {
                    int iUU4 = Xe.UU();
                    short s6 = (short) ((iUU4 | (-32728)) & ((~iUU4) | (~(-32728))));
                    int iUU5 = Xe.UU();
                    throw new IllegalArgumentException(C0290cX.uU("gWi\\\u0013_fcc\u000e``L\\]\b^OYL\u0003\t\u0010\u0007", s6, (short) ((iUU5 | (-21400)) & ((~iUU5) | (~(-21400))))));
                }
                c0491yW2.gU = str4;
                if (z) {
                    c0491yW2.QU = true;
                }
                if (z2) {
                    c0491yW2.vU = true;
                }
                this.clientCookie = new GW(c0491yW2, null);
                return null;
            case 4:
                ObjectOutputStream objectOutputStream = (ObjectOutputStream) objArr[0];
                objectOutputStream.writeObject(this.cookie.kU);
                objectOutputStream.writeObject(this.cookie.KU);
                objectOutputStream.writeLong(this.cookie.UU);
                objectOutputStream.writeObject(this.cookie.bU);
                objectOutputStream.writeObject(this.cookie.gU);
                objectOutputStream.writeBoolean(this.cookie.QU);
                objectOutputStream.writeBoolean(this.cookie.vU);
                objectOutputStream.writeBoolean(this.cookie.PU);
                objectOutputStream.writeBoolean(this.cookie.VU);
                return null;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        Acz(72103, objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Acz(185404, objectOutputStream);
    }

    public GW getCookie() {
        return (GW) Acz(123601, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Acz(i, objArr);
    }
}
