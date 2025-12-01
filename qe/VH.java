package qe;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class VH extends C0228Jv {
    private static final int vU = 4000;
    public final C0423qv<Socket> KU;
    public final C0423qv<Socket> PU;
    public final Class<?> bU;
    public final C0423qv<Socket> gU;
    public final C0423qv<Socket> kU;

    public VH(Class<?> cls, C0423qv<Socket> c0423qv, C0423qv<Socket> c0423qv2, C0423qv<Socket> c0423qv3, C0423qv<Socket> c0423qv4) {
        this.bU = cls;
        this.PU = c0423qv;
        this.KU = c0423qv2;
        this.kU = c0423qv3;
        this.gU = c0423qv4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v113, types: [int] */
    /* JADX WARN: Type inference failed for: r0v95, types: [int] */
    /* JADX WARN: Type inference failed for: r13v0, types: [qe.Jv, qe.VH] */
    private Object Pmz(int i, Object... objArr) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException {
        byte[] bArr;
        int iMin;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                SSLSocket sSLSocket = (SSLSocket) objArr[0];
                String str = (String) objArr[1];
                List list = (List) objArr[2];
                if (str != null) {
                    this.PU.HbU(sSLSocket, true);
                    this.KU.HbU(sSLSocket, str);
                }
                C0423qv<Socket> c0423qv = this.gU;
                if (c0423qv == null || !c0423qv.LbU(sSLSocket)) {
                    return null;
                }
                C0431tL c0431tL = new C0431tL();
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Protocol protocol = (Protocol) list.get(i2);
                    if (protocol != Protocol.HTTP_1_0) {
                    }
                }
                this.gU.wbU(sSLSocket, c0431tL.ScU());
                return null;
            case 3:
                try {
                    ((Socket) objArr[0]).connect((InetSocketAddress) objArr[1], ((Integer) objArr[2]).intValue());
                    return null;
                } catch (AssertionError e) {
                    if (((Boolean) C0269Yv.nBz(365670, e)).booleanValue()) {
                        throw new IOException(e);
                    }
                    throw e;
                } catch (SecurityException e2) {
                    short sUU = (short) (C0478xe.UU() ^ (-21466));
                    int iUU2 = C0478xe.UU();
                    short s = (short) (((~(-5082)) & iUU2) | ((~iUU2) & (-5082)));
                    int[] iArr = new int["Dv`aknbge\u0016^b\u0013U`^]SP`".length()];
                    Xr xr = new Xr("Dv`aknbge\u0016^b\u0013U`^]SP`");
                    int i3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = sUU;
                        int i4 = i3;
                        while (i4 != 0) {
                            int i5 = s2 ^ i4;
                            i4 = (s2 & i4) << 1;
                            s2 = i5 == true ? 1 : 0;
                        }
                        iArr[i3] = abstractC0283bUUU.kj((s2 + iBj) - s);
                        int i6 = 1;
                        while (i6 != 0) {
                            int i7 = i3 ^ i6;
                            i6 = (i3 & i6) << 1;
                            i3 = i7;
                        }
                    }
                    IOException iOException = new IOException(new String(iArr, 0, i3));
                    iOException.initCause(e2);
                    throw iOException;
                }
            case 4:
                SSLSocket sSLSocket2 = (SSLSocket) objArr[0];
                C0423qv<Socket> c0423qv2 = this.kU;
                if (c0423qv2 == null || !c0423qv2.LbU(sSLSocket2) || (bArr = (byte[]) this.kU.wbU(sSLSocket2, new Object[0])) == null) {
                    return null;
                }
                return new String(bArr, C0269Yv.UU);
            case 5:
                String str2 = (String) objArr[0];
                int length = str2.length();
                int i8 = 0;
                while (i8 < length) {
                    int iIndexOf = str2.indexOf(10, i8);
                    if (iIndexOf == -1) {
                        iIndexOf = length;
                    }
                    while (true) {
                        int i9 = vU;
                        int i10 = i8;
                        while (i9 != 0) {
                            int i11 = i10 ^ i9;
                            i9 = (i10 & i9) << 1;
                            i10 = i11;
                        }
                        iMin = Math.min(iIndexOf, i10);
                        int iUU3 = ZK.UU();
                        C0470xS.kU("B_=jkh", (short) ((iUU3 | 10765) & ((~iUU3) | (~10765))));
                        str2.substring(i8, iMin);
                        if (iMin >= iIndexOf) {
                            break;
                        }
                        i8 = iMin;
                    }
                    i8 = (iMin & 1) + (iMin | 1);
                }
                return null;
            case 6:
                SSLSocketFactory sSLSocketFactory = (SSLSocketFactory) objArr[0];
                Class<?> cls = this.bU;
                int iUU4 = C0333iU.UU();
                short s3 = (short) ((iUU4 | 27660) & ((~iUU4) | (~27660)));
                int iUU5 = C0333iU.UU();
                String strGU = C0388nq.GU("{zrUeucnescoo", s3, (short) ((iUU5 | 14419) & ((~iUU5) | (~14419))));
                Object objUU = C0228Jv.UU(sSLSocketFactory, cls, strGU);
                if (objUU == null) {
                    int iUU6 = Bf.UU();
                    short s4 = (short) ((iUU6 | (-30605)) & ((~iUU6) | (~(-30605))));
                    int[] iArr2 = new int[")65v1:;4:4}2@7FD?;\u0006@GN\nLPF\u000eDQQWHX`X]\u0018>?9>PbR_XhZhjAfjg".length()];
                    Xr xr2 = new Xr(")65v1:;4:4}2@7FD?;\u0006@GN\nLPF\u000eDQQWHX`X]\u0018>?9>PbR_XhZhjAfjg");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s6 = s4;
                        int i12 = s4;
                        while (i12 != 0) {
                            int i13 = s6 ^ i12;
                            i12 = (s6 & i12) << 1;
                            s6 = i13 == true ? 1 : 0;
                        }
                        iArr2[s5] = abstractC0283bUUU2.kj(iBj2 - ((s6 & s5) + (s6 | s5)));
                        s5 = (s5 & 1) + (s5 | 1);
                    }
                    try {
                        objUU = C0228Jv.UU(sSLSocketFactory, Class.forName(new String(iArr2, 0, s5), false, sSLSocketFactory.getClass().getClassLoader()), strGU);
                    } catch (ClassNotFoundException unused) {
                        return (X509TrustManager) super.mnz(442906, sSLSocketFactory);
                    }
                }
                int iUU7 = C0333iU.UU();
                short s7 = (short) (((~232) & iUU7) | ((~iUU7) & 232));
                int iUU8 = C0333iU.UU();
                short s8 = (short) ((iUU8 | 13171) & ((~iUU8) | (~13171)));
                int[] iArr3 = new int["\u0013b$b\u00127z6*_jN\u0003Id\u0015".length()];
                Xr xr3 = new Xr("\u0013b$b\u00127z6*_jN\u0003Id\u0015");
                short s9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s10 = C0495yd.UU[s9 % C0495yd.UU.length];
                    short s11 = s7;
                    int i14 = s7;
                    while (i14 != 0) {
                        int i15 = s11 ^ i14;
                        i14 = (s11 & i14) << 1;
                        s11 = i15 == true ? 1 : 0;
                    }
                    iArr3[s9] = abstractC0283bUUU3.kj((s10 ^ (s11 + (s9 * s8))) + iBj3);
                    s9 = (s9 & 1) + (s9 | 1);
                }
                X509TrustManager x509TrustManager = (X509TrustManager) C0228Jv.UU(objUU, X509TrustManager.class, new String(iArr3, 0, s9));
                if (x509TrustManager != null) {
                    return x509TrustManager;
                }
                int iUU9 = qd.UU();
                short s12 = (short) ((iUU9 | (-6687)) & ((~iUU9) | (~(-6687))));
                int[] iArr4 = new int["\u0006\u0005\t\b\u0002[p~jqp~".length()];
                Xr xr4 = new Xr("\u0006\u0005\t\b\u0002[p~jqp~");
                int i16 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    iArr4[i16] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s12 | i16) & ((~s12) | (~i16))));
                    i16++;
                }
                return (X509TrustManager) C0228Jv.UU(objUU, X509TrustManager.class, new String(iArr4, 0, i16));
            case 7:
                X509TrustManager x509TrustManager2 = (X509TrustManager) objArr[0];
                InterfaceC0314gV interfaceC0314gVUU = C0446vK.UU(x509TrustManager2);
                return interfaceC0314gVUU != null ? interfaceC0314gVUU : (InterfaceC0314gV) super.mnz(324457, x509TrustManager2);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.C0228Jv
    public void ZC(SSLSocket sSLSocket, String str, List<Protocol> list) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException {
        Pmz(468652, sSLSocket, str, list);
    }

    @Override // qe.C0228Jv
    public Object mnz(int i, Object... objArr) {
        return Pmz(i, objArr);
    }

    @Override // qe.C0228Jv
    public void yc(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException {
        Pmz(448053, socket, inetSocketAddress, Integer.valueOf(i));
    }
}
