package qe;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class YV implements Cloneable, InterfaceC0315gW {
    public final InterfaceC0210Bv BU;
    public final DW GU;
    public final C0373lW IU;
    final InterfaceC0314gV JU;
    public final ProxySelector KU;
    public final boolean Ke;
    public final List<C0473xW> PU;
    public final List<Protocol> QU;
    public final int UU;
    public final InterfaceC0500ys Ue;
    public final List<InterfaceC0488yP> VU;
    public final HostnameVerifier XU;
    public final InterfaceC0500ys Ze;
    public final int bU;
    public final Proxy gU;
    public final InterfaceC0411qW iU;
    public final InterfaceC0347jW jU;
    public final int kU;
    public final boolean ke;
    public final JW pU;
    public final EW qU;
    public final SSLSocketFactory uU;
    public final List<InterfaceC0488yP> vU;
    public final SocketFactory xU;
    public final boolean ze;
    public static final List<Protocol> xe = C0269Yv.uU(Protocol.HTTP_2, Protocol.SPDY_3, Protocol.HTTP_1_1);
    public static final List<C0473xW> Qe = C0269Yv.uU(C0473xW.vU, C0473xW.PU, C0473xW.KU);

    static {
        AbstractC0217Fv.UU = new C0390oV();
    }

    public YV() {
        this(new C0288bv());
    }

    private YV(C0288bv c0288bv) throws NoSuchAlgorithmException, KeyManagementException {
        boolean z;
        this.pU = c0288bv.GU;
        this.gU = c0288bv.gU;
        this.QU = c0288bv.vU;
        List<C0473xW> list = c0288bv.PU;
        this.PU = list;
        this.vU = C0269Yv.XU(c0288bv.Ke);
        this.VU = C0269Yv.XU(c0288bv.ze);
        this.KU = c0288bv.KU;
        this.iU = c0288bv.jU;
        this.qU = c0288bv.BU;
        this.BU = c0288bv.XU;
        this.xU = c0288bv.VU;
        Iterator<C0473xW> it2 = list.iterator();
        loop0: while (true) {
            z = false;
            while (it2.hasNext()) {
                z = (z || it2.next().bU) ? true : z;
            }
        }
        if (c0288bv.xU == null && z) {
            int iUU = qd.UU();
            try {
                SSLContext sSLContext = SSLContext.getInstance(Lq.xU("\b6!", (short) ((iUU | (-28930)) & ((~iUU) | (~(-28930))))));
                sSLContext.init(null, null, null);
                this.uU = sSLContext.getSocketFactory();
            } catch (GeneralSecurityException unused) {
                throw new AssertionError();
            }
        } else {
            this.uU = c0288bv.xU;
        }
        if (this.uU == null || c0288bv.qU != null) {
            this.JU = c0288bv.qU;
            this.GU = c0288bv.uU;
        } else {
            X509TrustManager x509TrustManager = (X509TrustManager) ((C0228Jv) C0228Jv.wpz(46361, new Object[0])).mnz(283256, this.uU);
            if (x509TrustManager == null) {
                int iUU2 = GZ.UU();
                short s = (short) ((iUU2 | 2209) & ((~iUU2) | (~2209)));
                int iUU3 = GZ.UU();
                throw new IllegalStateException(LX.pU("F\u0013sO@g(_zX!u?\u0007\u00199\nn_,iUs\u001f~\u000fS\u001a\b+ j\u0017:\u0012\b5\u000fH", s, (short) (((~13255) & iUU3) | ((~iUU3) & 13255))) + C0228Jv.UU + C0470xS.UU("\u0005yNOI1NCLGW*FI[W[c\u000bU`\u000e", (short) (GZ.UU() ^ 6716)) + this.uU.getClass());
            }
            InterfaceC0314gV interfaceC0314gV = (InterfaceC0314gV) C0228Jv.UU.mnz(149357, x509TrustManager);
            this.JU = interfaceC0314gV;
            HW hw = new HW(c0288bv.uU);
            hw.UU = interfaceC0314gV;
            this.GU = (DW) hw.mnz(41202, new Object[0]);
        }
        this.XU = c0288bv.QU;
        this.Ze = c0288bv.iU;
        this.Ue = c0288bv.IU;
        this.IU = c0288bv.JU;
        this.jU = c0288bv.pU;
        this.Ke = c0288bv.Ze;
        this.ke = c0288bv.Ue;
        this.ze = c0288bv.ke;
        this.UU = c0288bv.UU;
        this.bU = c0288bv.bU;
        this.kU = c0288bv.kU;
    }

    public /* synthetic */ YV(C0288bv c0288bv, C0390oV c0390oV) {
        this(c0288bv);
    }

    public static Object AGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 9:
                return xe;
            default:
                return null;
        }
    }

    private Object YGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this.qU;
            case 2:
                EW ew = this.qU;
                return ew != null ? ew.PU : this.BU;
            case 3:
                return new C0288bv(this);
            case 4:
                return this.uU;
            case 2881:
                return new C0356kH(this, (C0234Kv) objArr[0]);
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0315gW
    public Object mnz(int i, Object... objArr) {
        return YGz(i, objArr);
    }
}
