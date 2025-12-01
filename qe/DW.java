package qe;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.ByteString;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class DW {
    public static final DW kU = (DW) new HW().mnz(164802, new Object[0]);
    public final List<LW> UU;
    public final InterfaceC0314gV bU;

    private DW(HW hw) {
        this.UU = C0269Yv.XU(hw.bU);
        this.bU = hw.UU;
    }

    public /* synthetic */ DW(HW hw, VW vw) {
        this(hw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [int] */
    private Object Dhz(int i, Object... objArr) throws SSLPeerUnverifiedException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                List<Certificate> listGj = (List) objArr[1];
                List listEmptyList = Collections.emptyList();
                for (LW lw : this.UU) {
                    if (((Boolean) lw.mnz(350201, str)).booleanValue()) {
                        if (listEmptyList.isEmpty()) {
                            listEmptyList = new ArrayList();
                        }
                        listEmptyList.add(lw);
                    }
                }
                if (!listEmptyList.isEmpty()) {
                    if (this.bU != null) {
                        listGj = new C0284bV(this.bU).gj(listGj);
                    }
                    int size = listGj.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        X509Certificate x509Certificate = (X509Certificate) listGj.get(i2);
                        int size2 = listEmptyList.size();
                        ByteString byteString = null;
                        ByteString byteString2 = null;
                        for (int i3 = 0; i3 < size2; i3 = (i3 & 1) + (i3 | 1)) {
                            LW lw2 = (LW) listEmptyList.get(i3);
                            String str2 = lw2.UU;
                            int iUU = Xe.UU();
                            short s = (short) ((iUU | (-6611)) & ((~iUU) | (~(-6611))));
                            int iUU2 = Xe.UU();
                            if (str2.equals(LX.pU("XU\u000f\u007fYP\u0001", s, (short) ((iUU2 | (-9713)) & ((~iUU2) | (~(-9713))))))) {
                                if (byteString == null) {
                                    byteString = (ByteString) fhz(72108, x509Certificate);
                                }
                                if (!lw2.kU.equals(byteString)) {
                                }
                            } else {
                                String str3 = lw2.UU;
                                int iUU3 = ZK.UU();
                                if (!str3.equals(C0470xS.UU(",\"\u001clk", (short) (((~20968) & iUU3) | ((~iUU3) & 20968))))) {
                                    throw new AssertionError();
                                }
                                if (byteString2 == null) {
                                    byteString2 = (ByteString) C0269Yv.nBz(159672, ByteString.of(x509Certificate.getPublicKey().getEncoded()));
                                }
                                if (!lw2.kU.equals(byteString2)) {
                                }
                            }
                        }
                    }
                    short sUU = (short) (GZ.UU() ^ 28126);
                    int iUU4 = GZ.UU();
                    StringBuilder sb = new StringBuilder(ServiceConnectionC0361kT.XU("Or\u0001\u0004yw{vu\n{7\t\u0003\t\n\u0006\f\u0006?\u0007\u0003\f\u0010\u001a\u0018\fH2IJ{\u0012\u0013!O\u0014\u0017%(\u001e\u001c \u001b\u001a. [ & )/{", sUU, (short) (((~28485) & iUU4) | ((~iUU4) & 28485))));
                    int size3 = listGj.size();
                    int i4 = 0;
                    while (true) {
                        short sUU2 = (short) (Bf.UU() ^ (-25405));
                        int iUU5 = Bf.UU();
                        short s2 = (short) (((~(-29218)) & iUU5) | ((~iUU5) & (-29218)));
                        int[] iArr = new int["p`\u001eU\u001f".length()];
                        Xr xr = new Xr("p`\u001eU\u001f");
                        int i5 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i6 = i5 * s2;
                            iArr[i5] = abstractC0283bUUU.kj(((i6 | sUU2) & ((~i6) | (~sUU2))) + iBj);
                            i5++;
                        }
                        String str4 = new String(iArr, 0, i5);
                        if (i4 >= size3) {
                            int iUU6 = KK.UU();
                            short s3 = (short) ((iUU6 | (-11703)) & ((~iUU6) | (~(-11703))));
                            int[] iArr2 = new int["\u0007\u001c\u001bJbfe[Y\u0014VWcdXTVOL^N[\u0007LTV\u0003".length()];
                            Xr xr2 = new Xr("\u0007\u001c\u001bJbfe[Y\u0014VWcdXTVOL^N[\u0007LTV\u0003");
                            int i7 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                                short s4 = s3;
                                int i8 = i7;
                                while (i8 != 0) {
                                    int i9 = s4 ^ i8;
                                    i8 = (s4 & i8) << 1;
                                    s4 = i9 == true ? 1 : 0;
                                }
                                while (iBj2 != 0) {
                                    int i10 = s4 ^ iBj2;
                                    iBj2 = (s4 & iBj2) << 1;
                                    s4 = i10 == true ? 1 : 0;
                                }
                                iArr2[i7] = abstractC0283bUUU2.kj(s4);
                                i7 = (i7 & 1) + (i7 | 1);
                            }
                            StringBuilder sbAppend = sb.append(new String(iArr2, 0, i7)).append(str);
                            int iUU7 = KK.UU();
                            short s5 = (short) (((~(-31847)) & iUU7) | ((~iUU7) & (-31847)));
                            int[] iArr3 = new int["O".length()];
                            Xr xr3 = new Xr("O");
                            short s6 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                                short s7 = s5;
                                int i11 = s5;
                                while (i11 != 0) {
                                    int i12 = s7 ^ i11;
                                    i11 = (s7 & i11) << 1;
                                    s7 = i12 == true ? 1 : 0;
                                }
                                int i13 = s7 + s6;
                                while (iBj3 != 0) {
                                    int i14 = i13 ^ iBj3;
                                    iBj3 = (i13 & iBj3) << 1;
                                    i13 = i14;
                                }
                                iArr3[s6] = abstractC0283bUUU3.kj(i13);
                                s6 = (s6 & 1) + (s6 | 1);
                            }
                            sbAppend.append(new String(iArr3, 0, s6));
                            int size4 = listEmptyList.size();
                            for (int i15 = 0; i15 < size4; i15 = (i15 & 1) + (i15 | 1)) {
                                sb.append(str4).append((LW) listEmptyList.get(i15));
                            }
                            throw new SSLPeerUnverifiedException(sb.toString());
                        }
                        X509Certificate x509Certificate2 = (X509Certificate) listGj.get(i4);
                        StringBuilder sbAppend2 = sb.append(str4).append((String) fhz(159657, x509Certificate2));
                        int iUU8 = KK.UU();
                        sbAppend2.append(C0520zr.VU("M\\", (short) ((iUU8 | (-25347)) & ((~iUU8) | (~(-25347)))))).append(x509Certificate2.getSubjectDN().getName());
                        i4++;
                    }
                }
                return null;
            case 2:
                mk((String) objArr[0], Arrays.asList((Certificate[]) objArr[1]));
                return null;
            default:
                return null;
        }
    }

    public static Object fhz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 6:
                return ((DW) objArr[0]).UU;
            case 7:
                Certificate certificate = (Certificate) objArr[0];
                if (!(certificate instanceof X509Certificate)) {
                    int iUU = Xe.UU();
                    throw new IllegalArgumentException(Lq.xU("gQ.\u0013\u0002+T\u0001]\u000f{Zunm\u0012YN\u0012DU\u001fWas\u0013&pM\u0016\u00196ah#Y\r5\u001f4> in\u0015\u0013", (short) ((iUU | (-30131)) & ((~iUU) | (~(-30131))))));
                }
                int iUU2 = Xe.UU();
                short s = (short) ((iUU2 | (-16909)) & ((~iUU2) | (~(-16909))));
                int[] iArr = new int[", \u0018giia".length()];
                Xr xr = new Xr(", \u0018giia");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = s;
                    int i3 = s;
                    while (i3 != 0) {
                        int i4 = s2 ^ i3;
                        i3 = (s2 & i3) << 1;
                        s2 = i4 == true ? 1 : 0;
                    }
                    int i5 = (s2 & s) + (s2 | s) + i2;
                    iArr[i2] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                    int i6 = 1;
                    while (i6 != 0) {
                        int i7 = i2 ^ i6;
                        i6 = (i2 & i6) << 1;
                        i2 = i7;
                    }
                }
                return new String(iArr, 0, i2) + ((ByteString) fhz(72108, (X509Certificate) certificate)).base64();
            case 8:
                return (ByteString) C0269Yv.nBz(159673, ByteString.of(((X509Certificate) objArr[0]).getPublicKey().getEncoded()));
            default:
                return null;
        }
    }

    public void Fk(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        Dhz(61802, str, certificateArr);
    }

    public void mk(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        Dhz(283251, str, list);
    }

    public Object mnz(int i, Object... objArr) {
        return Dhz(i, objArr);
    }
}
