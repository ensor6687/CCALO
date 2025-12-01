package qe;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Protocol;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class Xs {
    public final SocketFactory KU;
    public final HostnameVerifier PU;
    public final InterfaceC0347jW QU;
    public final Proxy UU;
    public final DW VU;
    public final C0508zP XU;
    public final ProxySelector bU;
    public final List<Protocol> gU;
    public final List<C0473xW> kU;
    public final SSLSocketFactory vU;
    public final InterfaceC0500ys xU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v117, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    public Xs(String str, int i, InterfaceC0347jW interfaceC0347jW, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, DW dw, InterfaceC0500ys interfaceC0500ys, Proxy proxy, List<Protocol> list, List<C0473xW> list2, ProxySelector proxySelector) {
        String str2;
        KP kp = new KP();
        if (sSLSocketFactory != null) {
            short sUU = (short) (Bf.UU() ^ (-29910));
            int iUU = Bf.UU();
            str2 = LX.pU("r%>]Q", sUU, (short) (((~(-13670)) & iUU) | ((~iUU) & (-13670))));
        } else {
            int iUU2 = Bf.UU();
            short s = (short) (((~(-3535)) & iUU2) | ((~iUU2) & (-3535)));
            int[] iArr = new int["9FGD".length()];
            Xr xr = new Xr("9FGD");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i3 = i2;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
                iArr[i2] = abstractC0283bUUU.kj(iBj - s2);
                i2++;
            }
            str2 = new String(iArr, 0, i2);
        }
        if (str2 == null) {
            short sUU2 = (short) (C0333iU.UU() ^ 28435);
            int iUU3 = C0333iU.UU();
            short s3 = (short) (((~25171) & iUU3) | ((~iUU3) & 25171));
            int[] iArr2 = new int["&>T`\u0011\u001ac\r:,\u0007?AM".length()];
            Xr xr2 = new Xr("&>T`\u0011\u001ac\r:,\u0007?AM");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s4 * s3) ^ sUU2));
                s4 = (s4 & 1) + (s4 | 1);
            }
            throw new IllegalArgumentException(new String(iArr2, 0, s4));
        }
        int iUU4 = KK.UU();
        String strXU = ServiceConnectionC0361kT.XU(")674", (short) (((~(-14108)) & iUU4) | ((~iUU4) & (-14108))), (short) (KK.UU() ^ (-9640)));
        if (str2.equalsIgnoreCase(strXU)) {
            kp.PU = strXU;
        } else {
            short sUU3 = (short) (KK.UU() ^ (-13206));
            int iUU5 = KK.UU();
            short s5 = (short) (((~(-31835)) & iUU5) | ((~iUU5) & (-31835)));
            int[] iArr3 = new int["\t\u0005\u0001tg".length()];
            Xr xr3 = new Xr("\t\u0005\u0001tg");
            int i5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                int i6 = i5 * s5;
                iArr3[i5] = abstractC0283bUUU3.kj(((i6 | sUU3) & ((~i6) | (~sUU3))) + iBj2);
                i5++;
            }
            String str3 = new String(iArr3, 0, i5);
            if (!str2.equalsIgnoreCase(str3)) {
                throw new IllegalArgumentException(uq.vU("xpfxoc`ppn){jnjqxL1", (short) (Bf.UU() ^ (-18456))) + str2);
            }
            kp.PU = str3;
        }
        if (str == null) {
            int iUU6 = C0478xe.UU();
            short s6 = (short) ((iUU6 | (-13287)) & ((~iUU6) | (~(-13287))));
            int iUU7 = C0478xe.UU();
            throw new IllegalArgumentException(XW.jU("\u007fI?G\fj&XzjkX", s6, (short) (((~(-21955)) & iUU7) | ((~iUU7) & (-21955)))));
        }
        String str4 = (String) C0243Ov.rwz(72108, str, 0, Integer.valueOf(str.length()));
        if (str4 == null) {
            short sUU4 = (short) (Bf.UU() ^ (-16468));
            int[] iArr4 = new int["TNFZSIHZLL\tRZ_a(\u000f".length()];
            Xr xr4 = new Xr("TNFZSIHZLL\tRZ_a(\u000f");
            int i7 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                short s7 = sUU4;
                int i8 = sUU4;
                while (i8 != 0) {
                    int i9 = s7 ^ i8;
                    i8 = (s7 & i8) << 1;
                    s7 = i9 == true ? 1 : 0;
                }
                iArr4[i7] = abstractC0283bUUU4.kj(iBj3 - (s7 + i7));
                i7++;
            }
            throw new IllegalArgumentException(new String(iArr4, 0, i7) + str);
        }
        kp.KU = str4;
        if (i <= 0 || i > 65535) {
            short sUU5 = (short) (C0478xe.UU() ^ (-22520));
            int iUU8 = C0478xe.UU();
            short s8 = (short) ((iUU8 | (-13216)) & ((~iUU8) | (~(-13216))));
            int[] iArr5 = new int["\u000b\u0003x\u000b\u0002ur\u0003rp+zxz{@%".length()];
            Xr xr5 = new Xr("\u000b\u0003x\u000b\u0002ur\u0003rp+zxz{@%");
            short s9 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = sUU5 + s9 + abstractC0283bUUU5.bj(iHm5);
                int i10 = s8;
                while (i10 != 0) {
                    int i11 = iBj4 ^ i10;
                    i10 = (iBj4 & i10) << 1;
                    iBj4 = i11;
                }
                iArr5[s9] = abstractC0283bUUU5.kj(iBj4);
                int i12 = 1;
                while (i12 != 0) {
                    int i13 = s9 ^ i12;
                    i12 = (s9 & i12) << 1;
                    s9 = i13 == true ? 1 : 0;
                }
            }
            throw new IllegalArgumentException(new String(iArr5, 0, s9) + i);
        }
        kp.UU = i;
        this.XU = (C0508zP) kp.mnz(278105, new Object[0]);
        if (interfaceC0347jW == null) {
            throw new IllegalArgumentException(C0470xS.kU("Vag\u001534\u0018gogh", (short) (KK.UU() ^ (-4513))));
        }
        this.QU = interfaceC0347jW;
        if (socketFactory == null) {
            int iUU9 = GZ.UU();
            throw new IllegalArgumentException(C0290cX.uU("\u0005\u007fryr\u0001Qkl|vx~$@?!ntji", (short) ((iUU9 | 3282) & ((~iUU9) | (~3282))), (short) (GZ.UU() ^ 26003)));
        }
        this.KU = socketFactory;
        if (interfaceC0500ys != null) {
            this.xU = interfaceC0500ys;
            if (list == null) {
                throw new IllegalArgumentException(C0317gZ.KU("oplpj]hdj\u001621\u0013`f\\[", (short) (C0478xe.UU() ^ (-6659))));
            }
            this.gU = C0269Yv.XU(list);
            if (list2 == null) {
                int iUU10 = KK.UU();
                throw new IllegalArgumentException(ServiceConnectionC0361kT.gU(" +)(\u001e\u001b+\u001f$\"\u0006\"\u0016\u0013\"MihJ\u0018\u001e\u0014\u0013", (short) ((iUU10 | (-4542)) & ((~iUU10) | (~(-4542))))));
            }
            this.kU = C0269Yv.XU(list2);
            if (proxySelector == null) {
                int iUU11 = Bf.UU();
                throw new IllegalArgumentException(C0520zr.VU(";\u0015cHin)O\u0006w\u000fc\u0014;\\:D-{\u0007D", (short) ((iUU11 | (-20976)) & ((~iUU11) | (~(-20976))))));
            }
            this.bU = proxySelector;
            this.UU = proxy;
            this.vU = sSLSocketFactory;
            this.PU = hostnameVerifier;
            this.VU = dw;
            return;
        }
        int iUU12 = ZK.UU();
        short s10 = (short) (((~2530) & iUU12) | ((~iUU12) & 2530));
        int[] iArr6 = new int["_b`jl5jj_]gnd_^rNR\u0001\u001f \u0004S[ST".length()];
        Xr xr6 = new Xr("_b`jl5jj_]gnd_^rNR\u0001\u001f \u0004S[ST");
        short s11 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj5 = abstractC0283bUUU6.bj(iHm6);
            int i14 = s10 ^ s11;
            while (iBj5 != 0) {
                int i15 = i14 ^ iBj5;
                iBj5 = (i14 & iBj5) << 1;
                i14 = i15;
            }
            iArr6[s11] = abstractC0283bUUU6.kj(i14);
            s11 = (s11 & 1) + (s11 | 1);
        }
        throw new IllegalArgumentException(new String(iArr6, 0, s11));
    }

    public static Object PGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                int iIntValue = ((Integer) objArr[0]).intValue();
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                YT yt = (YT) objArr[2];
                int i2 = yt.UU;
                byte[] bArr = new byte[iIntValue];
                int i3 = i2 - iIntValue2;
                int i4 = 0;
                int i5 = i3;
                while (i4 < iIntValue) {
                    if (i2 <= i5) {
                        i5 = i3;
                    }
                    bArr[i4] = yt.ZB(i5);
                    int i6 = 1;
                    while (i6 != 0) {
                        int i7 = i4 ^ i6;
                        i6 = (i4 & i6) << 1;
                        i4 = i7;
                    }
                    i5 = (i5 & 1) + (i5 | 1);
                }
                yt.mnz(499554, bArr);
                break;
        }
        return null;
    }

    private Object WGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1223:
                Object obj = objArr[0];
                boolean z = false;
                if (obj instanceof Xs) {
                    Xs xs = (Xs) obj;
                    if (this.XU.equals(xs.XU) && this.QU.equals(xs.QU) && this.xU.equals(xs.xU) && this.gU.equals(xs.gU) && this.kU.equals(xs.kU) && this.bU.equals(xs.bU) && ((Boolean) C0269Yv.nBz(247214, this.UU, xs.UU)).booleanValue() && ((Boolean) C0269Yv.nBz(247214, this.vU, xs.vU)).booleanValue() && ((Boolean) C0269Yv.nBz(247214, this.PU, xs.PU)).booleanValue() && ((Boolean) C0269Yv.nBz(247214, this.VU, xs.VU)).booleanValue()) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 2536:
                int iHashCode = this.XU.hashCode();
                int i2 = 527;
                while (iHashCode != 0) {
                    int i3 = i2 ^ iHashCode;
                    iHashCode = (i2 & iHashCode) << 1;
                    i2 = i3;
                }
                int iHashCode2 = ((i2 * 31) + this.QU.hashCode()) * 31;
                int iHashCode3 = this.xU.hashCode();
                while (iHashCode3 != 0) {
                    int i4 = iHashCode2 ^ iHashCode3;
                    iHashCode3 = (iHashCode2 & iHashCode3) << 1;
                    iHashCode2 = i4;
                }
                int i5 = iHashCode2 * 31;
                int iHashCode4 = this.gU.hashCode();
                int i6 = ((i5 & iHashCode4) + (i5 | iHashCode4)) * 31;
                int iHashCode5 = this.kU.hashCode();
                int i7 = ((i6 & iHashCode5) + (i6 | iHashCode5)) * 31;
                int iHashCode6 = this.bU.hashCode();
                int i8 = ((i7 & iHashCode6) + (i7 | iHashCode6)) * 31;
                Proxy proxy = this.UU;
                int iHashCode7 = (i8 + (proxy != null ? proxy.hashCode() : 0)) * 31;
                SSLSocketFactory sSLSocketFactory = this.vU;
                int iHashCode8 = (iHashCode7 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
                HostnameVerifier hostnameVerifier = this.PU;
                int iHashCode9 = hostnameVerifier != null ? hostnameVerifier.hashCode() : 0;
                while (iHashCode9 != 0) {
                    int i9 = iHashCode8 ^ iHashCode9;
                    iHashCode9 = (iHashCode8 & iHashCode9) << 1;
                    iHashCode8 = i9;
                }
                int i10 = iHashCode8 * 31;
                DW dw = this.VU;
                int iHashCode10 = dw != null ? dw.hashCode() : 0;
                while (iHashCode10 != 0) {
                    int i11 = i10 ^ iHashCode10;
                    iHashCode10 = (i10 & iHashCode10) << 1;
                    i10 = i11;
                }
                return Integer.valueOf(i10);
            default:
                return null;
        }
    }

    public boolean equals(Object obj) {
        return ((Boolean) WGz(263873, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) WGz(347586, new Object[0])).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return WGz(i, objArr);
    }
}
