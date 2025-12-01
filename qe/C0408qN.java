package qe;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: qe.qN, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0408qN {
    public List<Proxy> PU;
    public final C0352jv QU;
    public int UU;
    public final Xs VU;
    public int bU;
    public Proxy gU;
    public InetSocketAddress kU;
    public List<InetSocketAddress> KU = Collections.emptyList();
    public final List<C0328hv> vU = new ArrayList();

    public C0408qN(Xs xs, C0352jv c0352jv) {
        this.PU = Collections.emptyList();
        this.VU = xs;
        this.QU = c0352jv;
        C0508zP c0508zP = xs.XU;
        Proxy proxy = xs.UU;
        if (proxy != null) {
            this.PU = Collections.singletonList(proxy);
        } else {
            this.PU = new ArrayList();
            List<Proxy> listSelect = this.VU.bU.select((URI) c0508zP.mnz(206021, new Object[0]));
            if (listSelect != null) {
                this.PU.addAll(listSelect);
            }
            this.PU.removeAll(Collections.singleton(Proxy.NO_PROXY));
            this.PU.add(Proxy.NO_PROXY);
        }
        this.bU = 0;
    }

    public static Object YVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                C0408qN c0408qN = (C0408qN) objArr[0];
                return Boolean.valueOf(c0408qN.bU < c0408qN.PU.size());
            case 4:
                return Boolean.valueOf(!((C0408qN) objArr[0]).vU.isEmpty());
            case 5:
                C0408qN c0408qN2 = (C0408qN) objArr[0];
                return Boolean.valueOf(c0408qN2.UU < c0408qN2.KU.size());
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v130, types: [int] */
    /* JADX WARN: Type inference failed for: r0v87, types: [int] */
    private Object oVz(int i, Object... objArr) throws SocketException, UnknownHostException {
        boolean zContains;
        String strUU;
        int port;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                if (!((Boolean) YVz(303855, this)).booleanValue()) {
                    if (!((Boolean) YVz(504703, this)).booleanValue()) {
                        if (((Boolean) YVz(154504, this)).booleanValue()) {
                            return this.vU.remove(0);
                        }
                        throw new NoSuchElementException();
                    }
                    if (!((Boolean) YVz(504703, this)).booleanValue()) {
                        short sUU = (short) (Xe.UU() ^ (-14366));
                        int[] iArr = new int["\f._3188*e;7h".length()];
                        Xr xr = new Xr("\f._3188*e;7h");
                        int i2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU + sUU) + i2));
                            i2++;
                        }
                        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, i2)).append(this.VU.XU.kU);
                        int iUU = C0333iU.UU();
                        short s = (short) (((~11605) & iUU) | ((~iUU) & 11605));
                        int iUU2 = C0333iU.UU();
                        short s2 = (short) ((iUU2 | 22693) & ((~iUU2) | (~22693)));
                        int[] iArr2 = new int["]bP\"\u0019b))jt\b^uJT\u0013P\u00177RA[OV\u0018p&+ \u001dQ\u0014\f<".length()];
                        Xr xr2 = new Xr("]bP\"\u0019b))jt\b^uJT\u0013P\u00177RA[OV\u0018p&+ \u001dQ\u0014\f<");
                        short s3 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                            int i3 = (s & s) + (s | s);
                            int i4 = s3 * s2;
                            while (i4 != 0) {
                                int i5 = i3 ^ i4;
                                i4 = (i3 & i4) << 1;
                                i3 = i5;
                            }
                            int i6 = ((~i3) & s4) | ((~s4) & i3);
                            iArr2[s3] = abstractC0283bUUU2.kj((i6 & iBj) + (i6 | iBj));
                            s3 = (s3 & 1) + (s3 | 1);
                        }
                        throw new SocketException(sbAppend.append(new String(iArr2, 0, s3)).append(this.PU).toString());
                    }
                    List<Proxy> list = this.PU;
                    int i7 = this.bU;
                    int i8 = 1;
                    int i9 = i7;
                    while (i8 != 0) {
                        int i10 = i9 ^ i8;
                        i8 = (i9 & i8) << 1;
                        i9 = i10;
                    }
                    this.bU = i9;
                    Proxy proxy = list.get(i7);
                    this.KU = new ArrayList();
                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                        strUU = this.VU.XU.kU;
                        port = this.VU.XU.UU;
                    } else {
                        SocketAddress socketAddressAddress = proxy.address();
                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                            int iUU3 = Xe.UU();
                            throw new IllegalArgumentException(C0290cX.uU("f\b\u0004\f\f?qsr\u007fq~}11'ox$qqu `l\u001dEi_mKfY`Yg3UTaS`_%\n", (short) ((iUU3 | (-10314)) & ((~iUU3) | (~(-10314)))), (short) (Xe.UU() ^ (-28676))) + socketAddressAddress.getClass());
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        strUU = PZ.UU(inetSocketAddress);
                        port = inetSocketAddress.getPort();
                    }
                    if (port < 1 || port > 65535) {
                        int iUU4 = ZK.UU();
                        StringBuilder sbAppend2 = new StringBuilder(uq.vU("{\u001cK\u001d!&$\u0014E\u0019\u0013B", (short) (((~6630) & iUU4) | ((~iUU4) & 6630)))).append(strUU);
                        short sUU2 = (short) (GZ.UU() ^ 15623);
                        int iUU5 = GZ.UU();
                        short s5 = (short) (((~5067) & iUU5) | ((~iUU5) & 5067));
                        int[] iArr3 = new int["v".length()];
                        Xr xr3 = new Xr("v");
                        short s6 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            int i11 = s6 * s5;
                            iArr3[s6] = abstractC0283bUUU3.kj(iBj2 - (((~sUU2) & i11) | ((~i11) & sUU2)));
                            int i12 = 1;
                            while (i12 != 0) {
                                int i13 = s6 ^ i12;
                                i12 = (s6 & i12) << 1;
                                s6 = i13 == true ? 1 : 0;
                            }
                        }
                        StringBuilder sbAppend3 = sbAppend2.append(new String(iArr3, 0, s6)).append(port);
                        int iUU6 = KK.UU();
                        short s7 = (short) (((~(-28093)) & iUU6) | ((~iUU6) & (-28093)));
                        short sUU3 = (short) (KK.UU() ^ (-312));
                        int[] iArr4 = new int["\"\bYY]`\rWb\u0010`gg\u0014d\\\u0017jZhba".length()];
                        Xr xr4 = new Xr("\"\bYY]`\rWb\u0010`gg\u0014d\\\u0017jZhba");
                        short s8 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            iArr4[s8] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - (s7 + s8)) - sUU3);
                            s8 = (s8 & 1) + (s8 | 1);
                        }
                        throw new SocketException(sbAppend3.append(new String(iArr4, 0, s8)).toString());
                    }
                    if (proxy.type() == Proxy.Type.SOCKS) {
                        this.KU.add(InetSocketAddress.createUnresolved(strUU, port));
                    } else {
                        List<InetAddress> listIvU = this.VU.QU.IvU(strUU);
                        int size = listIvU.size();
                        for (int i14 = 0; i14 < size; i14++) {
                            this.KU.add(new InetSocketAddress(listIvU.get(i14), port));
                        }
                    }
                    this.UU = 0;
                    this.gU = proxy;
                }
                if (((Boolean) YVz(303855, this)).booleanValue()) {
                    List<InetSocketAddress> list2 = this.KU;
                    int i15 = this.UU;
                    this.UU = (i15 & 1) + (1 | i15);
                    this.kU = list2.get(i15);
                    C0328hv c0328hv = new C0328hv(this.VU, this.gU, this.kU);
                    C0352jv c0352jv = this.QU;
                    synchronized (c0352jv) {
                        zContains = c0352jv.UU.contains(c0328hv);
                    }
                    if (!zContains) {
                        return c0328hv;
                    }
                    this.vU.add(c0328hv);
                    return JZU();
                }
                int iUU7 = qd.UU();
                short s9 = (short) ((iUU7 | (-19048)) & ((~iUU7) | (~(-19048))));
                int[] iArr5 = new int["\u0001#T(&--\u001fZ0,]".length()];
                Xr xr5 = new Xr("\u0001#T(&--\u001fZ0,]");
                int i16 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj3 = abstractC0283bUUU5.bj(iHm5);
                    short s10 = s9;
                    int i17 = s9;
                    while (i17 != 0) {
                        int i18 = s10 ^ i17;
                        i17 = (s10 & i17) << 1;
                        s10 = i18 == true ? 1 : 0;
                    }
                    iArr5[i16] = abstractC0283bUUU5.kj(iBj3 - ((s10 + s9) + i16));
                    i16 = (i16 & 1) + (i16 | 1);
                }
                StringBuilder sbAppend4 = new StringBuilder(new String(iArr5, 0, i16)).append(this.VU.XU.kU);
                int iUU8 = C0478xe.UU();
                throw new SocketException(sbAppend4.append(C0388nq.GU("J.r\u0005sk~{{ki$lpft\u001fql_f_m\u0018XZYfXedUb(\r", (short) ((iUU8 | (-8961)) & ((~iUU8) | (~(-8961)))), (short) (C0478xe.UU() ^ (-14652)))).append(this.KU).toString());
            default:
                return null;
        }
    }

    public C0328hv JZU() throws IOException {
        return (C0328hv) oVz(432601, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return oVz(i, objArr);
    }
}
