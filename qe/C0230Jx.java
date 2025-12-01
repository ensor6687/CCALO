package qe;

import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: qe.Jx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0230Jx {
    public int UU;
    public final C0280ax bU = new C0280ax();
    public final C0330hx kU = new C0330hx(this);

    private C0245Ox KU(String str, int i, boolean z, int i2) throws IOException {
        return (C0245Ox) mpz(448065, str, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [int] */
    private Object mpz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return dN((String) objArr[0], this.UU);
            case 2:
                String str = (String) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                if (str == null) {
                    int iUU = qd.UU();
                    short s = (short) ((iUU | (-19841)) & ((~iUU) | (~(-19841))));
                    int iUU2 = qd.UU();
                    throw new IllegalArgumentException(LK.qU("3zh_ QOz|\u001b\u0004u-xklY\u001d\r70.", s, (short) (((~(-22760)) & iUU2) | ((~iUU2) & (-22760)))));
                }
                if (iIntValue >= 0) {
                    return gN(URI.create(str), iIntValue);
                }
                int iUU3 = Bf.UU();
                short s2 = (short) (((~(-4510)) & iUU3) | ((~iUU3) & (-4510)));
                int[] iArr = new int["k~~8z{\fy}.\u0006yxo|\u0002\u001cF \n\u0010\u0018\u000bD\t\u0012A\u000f\u0001\u0002~\u0011`l^&".length()];
                Xr xr = new Xr("k~~8z{\fy}.\u0006yxo|\u0002\u001cF \n\u0010\u0018\u000bD\t\u0012A\u000f\u0001\u0002~\u0011`l^&");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((~i2) & s2) | ((~s2) & i2)));
                    int i3 = 1;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                }
                throw new IllegalArgumentException(new String(iArr, 0, i2));
            case 3:
                return gN((URI) objArr[0], this.UU);
            case 4:
                URI uri = (URI) objArr[0];
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                if (uri == null) {
                    short sUU = (short) (C0478xe.UU() ^ (-3221));
                    short sUU2 = (short) (C0478xe.UU() ^ (-19570));
                    int[] iArr2 = new int[",YEN\u0003l\u00018\u001f3\u001bn1al0bx'\u000f]u".length()];
                    Xr xr2 = new Xr(",YEN\u0003l\u00018\u001f3\u001bn1al0bx'\u000f]u");
                    short s3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj = abstractC0283bUUU2.bj(iHm2);
                        short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                        int i5 = s3 * sUU2;
                        int i6 = sUU;
                        while (i6 != 0) {
                            int i7 = i5 ^ i6;
                            i6 = (i5 & i6) << 1;
                            i5 = i7;
                        }
                        iArr2[s3] = abstractC0283bUUU2.kj(iBj - ((s4 | i5) & ((~s4) | (~i5))));
                        s3 = (s3 & 1) + (s3 | 1);
                    }
                    throw new IllegalArgumentException(new String(iArr2, 0, s3));
                }
                if (iIntValue2 < 0) {
                    int iUU4 = KK.UU();
                    throw new IllegalArgumentException(Lq.xU("P<;\u00122XM%`2_8\fw\u0010}B]}n=\u0014g -AQM,\u0002]X\u001f\fLL", (short) ((iUU4 | (-24301)) & ((~iUU4) | (~(-24301))))));
                }
                String scheme = uri.getScheme();
                String userInfo = uri.getUserInfo();
                String str2 = (String) C0293cx.vBz(118453, uri);
                int port = uri.getPort();
                String rawPath = uri.getRawPath();
                String rawQuery = uri.getRawQuery();
                boolean zBooleanValue = ((Boolean) C0380lx.wVz(370804, scheme)).booleanValue();
                if (str2 == null || str2.length() == 0) {
                    int iUU5 = Xe.UU();
                    short s5 = (short) ((iUU5 | (-25120)) & ((~iUU5) | (~(-25120))));
                    int[] iArr3 = new int["F[Y\u0015^fkm\u001ak]or\u001fit\"hquz\u00016".length()];
                    Xr xr3 = new Xr("F[Y\u0015^fkm\u001ak]or\u001fit\"hquz\u00016");
                    int i8 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i8] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (s5 + i8));
                        i8++;
                    }
                    throw new IllegalArgumentException(new String(iArr3, 0, i8));
                }
                String strBU = Kd.bU(rawPath);
                C0245Ox c0245OxKU = KU(str2, port, zBooleanValue, iIntValue2);
                if (port >= 0) {
                    str2 = str2 + C0368kv.BU("7", (short) (Bf.UU() ^ (-22120)), (short) (Bf.UU() ^ (-11419))) + port;
                }
                if (rawQuery != null) {
                    StringBuilder sbAppend = new StringBuilder().append(strBU);
                    int iUU6 = C0333iU.UU();
                    short s6 = (short) ((iUU6 | 7401) & ((~iUU6) | (~7401)));
                    int[] iArr4 = new int[",".length()];
                    Xr xr4 = new Xr(",");
                    int i9 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj2 = abstractC0283bUUU4.bj(iHm4);
                        int i10 = s6 + s6;
                        int i11 = (i10 & s6) + (i10 | s6);
                        int i12 = i9;
                        while (i12 != 0) {
                            int i13 = i11 ^ i12;
                            i12 = (i11 & i12) << 1;
                            i11 = i13;
                        }
                        iArr4[i9] = abstractC0283bUUU4.kj(i11 + iBj2);
                        i9++;
                    }
                    strBU = sbAppend.append(new String(iArr4, 0, i9)).append(rawQuery).toString();
                }
                return new C0425qx(this, zBooleanValue, userInfo, str2, strBU, c0245OxKU);
            case 5:
                URL url = (URL) objArr[0];
                int i14 = this.UU;
                if (url == null) {
                    int iUU7 = KK.UU();
                    throw new IllegalArgumentException(C0520zr.VU("\u001ec\rh^$\u0017c2p&G\u0013Z\u001e\bo>j\fQ4", (short) ((iUU7 | (-26310)) & ((~iUU7) | (~(-26310))))));
                }
                if (i14 < 0) {
                    short sUU3 = (short) (ZK.UU() ^ 10383);
                    int iUU8 = ZK.UU();
                    short s7 = (short) (((~23537) & iUU8) | ((~iUU8) & 23537));
                    int[] iArr5 = new int["1\u0002|4wt\u007fjp_/ \"\u0017\u001b\u001e\u001b\u0002U<DI7l2x#m__VeV \u000bP".length()];
                    Xr xr5 = new Xr("1\u0002|4wt\u007fjp_/ \"\u0017\u001b\u001e\u001b\u0002U<DI7l2x#m__VeV \u000bP");
                    int i15 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        int iBj3 = abstractC0283bUUU5.bj(iHm5);
                        int i16 = i15 * s7;
                        iArr5[i15] = abstractC0283bUUU5.kj((((~sUU3) & i16) | ((~i16) & sUU3)) + iBj3);
                        i15++;
                    }
                    throw new IllegalArgumentException(new String(iArr5, 0, i15));
                }
                try {
                    return gN(url.toURI(), i14);
                } catch (URISyntaxException unused) {
                    int iUU9 = GZ.UU();
                    short s8 = (short) ((iUU9 | 11048) & ((~iUU9) | (~11048)));
                    int iUU10 = GZ.UU();
                    short s9 = (short) ((iUU10 | 7418) & ((~iUU10) | (~7418)));
                    int[] iArr6 = new int["Njswqq.\u0004\u007f1u\u0003\u0003\f{\n\r9\u000f\u0004\u0002=\u0006\t\u0017\u0007\u0011CywrG\u0012\u0018\u001f\u001bL\u000fN\u0005\u0003z`".length()];
                    Xr xr6 = new Xr("Njswqq.\u0004\u007f1u\u0003\u0003\f{\n\r9\u000f\u0004\u0002=\u0006\t\u0017\u0007\u0011CywrG\u0012\u0018\u001f\u001bL\u000fN\u0005\u0003z`");
                    int i17 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj4 = abstractC0283bUUU6.bj(iHm6);
                        short s10 = s8;
                        int i18 = i17;
                        while (i18 != 0) {
                            int i19 = s10 ^ i18;
                            i18 = (s10 & i18) << 1;
                            s10 = i19 == true ? 1 : 0;
                        }
                        int i20 = iBj4 - s10;
                        iArr6[i17] = abstractC0283bUUU6.kj((i20 & s9) + (i20 | s9));
                        i17++;
                    }
                    throw new IllegalArgumentException(new String(iArr6, 0, i17));
                }
            case 6:
                return this.kU;
            case 7:
                return this.bU.bU;
            case 8:
                return this.bU.kU;
            case 9:
                return this.bU.UU;
            case 10:
                int iIntValue3 = ((Integer) objArr[0]).intValue();
                if (iIntValue3 >= 0) {
                    this.UU = iIntValue3;
                    return this;
                }
                int iUU11 = ZK.UU();
                throw new IllegalArgumentException(ServiceConnectionC0361kT.gU("2&) ).,V,\u0016 (\u0017P\u0013\u0010\u001c\u001b\u001b\u001fI\u000b\rF\u0014\n\u000b\u0004\u0016\n\u0016\u0004K", (short) ((iUU11 | 5351) & ((~iUU11) | (~5351)))));
            case 11:
                this.bU.bU = (SSLContext) objArr[0];
                return this;
            case 12:
                this.bU.kU = (SSLSocketFactory) objArr[0];
                return this;
            case 13:
                this.bU.UU = (SocketFactory) objArr[0];
                return this;
            case 14:
            default:
                return null;
            case 15:
                String str3 = (String) objArr[0];
                int iIntValue4 = ((Integer) objArr[1]).intValue();
                boolean zBooleanValue2 = ((Boolean) objArr[2]).booleanValue();
                int iIntValue5 = ((Integer) objArr[3]).intValue();
                int iIntValue6 = ((Integer) C0380lx.wVz(406853, Integer.valueOf(iIntValue4), Boolean.valueOf(zBooleanValue2))).intValue();
                if (this.kU.bU == null) {
                    return new C0245Ox(((SocketFactory) this.bU.mnz(339901, Boolean.valueOf(zBooleanValue2))).createSocket(), new JT(str3, iIntValue6), iIntValue5);
                }
                int iIntValue7 = ((Integer) C0380lx.wVz(406853, Integer.valueOf(this.kU.UU), Boolean.valueOf(this.kU.KU))).intValue();
                C0330hx c0330hx = this.kU;
                Socket socketCreateSocket = ((SocketFactory) c0330hx.VU.mnz(448051, Boolean.valueOf(c0330hx.KU))).createSocket();
                return new C0245Ox(socketCreateSocket, new JT(this.kU.bU, iIntValue7), iIntValue5, new C0255Sx(socketCreateSocket, str3, iIntValue6, this.kU), zBooleanValue2 ? (SSLSocketFactory) ((SocketFactory) this.bU.mnz(36051, Boolean.valueOf(zBooleanValue2))) : null, str3, iIntValue6);
        }
    }

    public C0425qx KN(URL url) throws IOException {
        return (C0425qx) mpz(339905, url);
    }

    public C0425qx dN(String str, int i) throws IOException {
        return (C0425qx) mpz(66952, str, Integer.valueOf(i));
    }

    public C0425qx fN(URI uri) throws IOException {
        return (C0425qx) mpz(221453, uri);
    }

    public C0425qx gN(URI uri, int i) throws IOException {
        return (C0425qx) mpz(257504, uri, Integer.valueOf(i));
    }

    public C0425qx kN(String str) throws IOException {
        return (C0425qx) mpz(484101, str);
    }

    public Object mnz(int i, Object... objArr) {
        return mpz(i, objArr);
    }
}
