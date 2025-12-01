package qe;

import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.CipherSuite;
import okhttp3.Protocol;
import okhttp3.TlsVersion;
import okio.ByteString;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class Ys {
    public final Protocol KU;
    public final ZP PU;
    public final int UU;
    public final C0334iW VU;
    public final String bU;
    public final String gU;
    public final String kU;
    public final ZP vU;

    public Ys(C0222Hv c0222Hv) {
        this.gU = c0222Hv.vU.KU.toString();
        this.vU = (ZP) BN.Phz(51512, c0222Hv);
        this.kU = c0222Hv.vU.bU;
        this.KU = c0222Hv.KU;
        this.UU = c0222Hv.kU;
        this.bU = c0222Hv.gU;
        this.PU = c0222Hv.QU;
        this.VU = c0222Hv.xU;
    }

    public Ys(OV ov) throws IOException {
        try {
            InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) HV.Jdz(303856, ov);
            this.gU = interfaceC0353jw.qcU();
            this.kU = interfaceC0353jw.qcU();
            YW yw = new YW();
            int iIntValue = ((Integer) EW.Khz(360517, interfaceC0353jw)).intValue();
            int i = 0;
            for (int i2 = 0; i2 < iIntValue; i2 = (i2 & 1) + (i2 | 1)) {
            }
            this.vU = (ZP) yw.mnz(499555, new Object[0]);
            JN jn = (JN) LW.Kpz(97853, interfaceC0353jw.qcU());
            this.KU = jn.kU;
            this.UU = jn.UU;
            this.bU = jn.bU;
            YW yw2 = new YW();
            int iIntValue2 = ((Integer) EW.Khz(360517, interfaceC0353jw)).intValue();
            while (i < iIntValue2) {
                int i3 = 1;
                while (i3 != 0) {
                    int i4 = i ^ i3;
                    i3 = (i & i3) << 1;
                    i = i4;
                }
            }
            this.PU = (ZP) yw2.mnz(417155, new Object[0]);
            if (((Boolean) zBz(25754, new Object[0])).booleanValue()) {
                String strQcU = interfaceC0353jw.qcU();
                if (strQcU.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    int iUU = GZ.UU();
                    StringBuilder sbAppend = sb.append(QS.PU("(:1%\"2\" Z[ZW\u0019+)S*\u0013$OP", (short) ((iUU | 3796) & ((~iUU) | (~3796))))).append(strQcU);
                    int iUU2 = Bf.UU();
                    short s = (short) ((iUU2 | (-30635)) & ((~iUU2) | (~(-30635))));
                    int[] iArr = new int["!".length()];
                    Xr xr = new Xr("!");
                    int i5 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i6 = C0495yd.UU[i5 % C0495yd.UU.length] ^ ((s + s) + i5);
                        while (iBj != 0) {
                            int i7 = i6 ^ iBj;
                            iBj = (i6 & iBj) << 1;
                            i6 = i7;
                        }
                        iArr[i5] = abstractC0283bUUU.kj(i6);
                        i5++;
                    }
                    throw new IOException(sbAppend.append(new String(iArr, 0, i5)).toString());
                }
                CipherSuite cipherSuiteForJavaName = CipherSuite.forJavaName(interfaceC0353jw.qcU());
                List<Certificate> listUU = UU(interfaceC0353jw);
                List<Certificate> listUU2 = UU(interfaceC0353jw);
                TlsVersion tlsVersionForJavaName = interfaceC0353jw.VvU() ? null : TlsVersion.forJavaName(interfaceC0353jw.qcU());
                if (cipherSuiteForJavaName == null) {
                    throw new IllegalArgumentException(LX.pU("\u0013UH'f-}g3/F\u0007[\u007f-K\u0014!X", (short) (Xe.UU() ^ (-17555)), (short) (Xe.UU() ^ (-11796))));
                }
                this.VU = new C0334iW(tlsVersionForJavaName, cipherSuiteForJavaName, C0269Yv.XU(listUU), C0269Yv.XU(listUU2));
            } else {
                this.VU = null;
            }
        } finally {
            ov.close();
        }
    }

    private List<Certificate> UU(InterfaceC0353jw interfaceC0353jw) throws IOException {
        return (List) zBz(272955, interfaceC0353jw);
    }

    private void bU(InterfaceC0229Jw interfaceC0229Jw, List<Certificate> list) throws IOException, CertificateException {
        zBz(133906, interfaceC0229Jw, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100, types: [int] */
    private Object zBz(int i, Object... objArr) throws IOException, CertificateException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                int i2 = 0;
                InterfaceC0229Jw interfaceC0229Jw = (InterfaceC0229Jw) HV.Jdz(288405, ((C0243Ov) objArr[0]).Yz(0));
                interfaceC0229Jw.mCU(this.gU);
                interfaceC0229Jw.DCU(10);
                interfaceC0229Jw.mCU(this.kU);
                interfaceC0229Jw.DCU(10);
                interfaceC0229Jw.hCU(this.vU.UU.length / 2);
                interfaceC0229Jw.DCU(10);
                int length = this.vU.UU.length / 2;
                int i3 = 0;
                while (true) {
                    int iUU = Bf.UU();
                    short s = (short) ((iUU | (-8559)) & ((~iUU) | (~(-8559))));
                    int iUU2 = Bf.UU();
                    String strJU = TL.JU("S\u007f", s, (short) ((iUU2 | (-28691)) & ((~iUU2) | (~(-28691)))));
                    if (i3 >= length) {
                        interfaceC0229Jw.mCU(new JN(this.KU, this.UU, this.bU).toString());
                        interfaceC0229Jw.DCU(10);
                        interfaceC0229Jw.hCU(this.PU.UU.length / 2);
                        interfaceC0229Jw.DCU(10);
                        int length2 = this.PU.UU.length / 2;
                        while (i2 < length2) {
                            interfaceC0229Jw.mCU(this.PU.UU[i2 * 2]);
                            interfaceC0229Jw.mCU(strJU);
                            interfaceC0229Jw.mCU((String) this.PU.mnz(401706, Integer.valueOf(i2)));
                            interfaceC0229Jw.DCU(10);
                            int i4 = 1;
                            while (i4 != 0) {
                                int i5 = i2 ^ i4;
                                i4 = (i2 & i4) << 1;
                                i2 = i5;
                            }
                        }
                        if (((Boolean) zBz(25754, new Object[0])).booleanValue()) {
                            interfaceC0229Jw.DCU(10);
                            interfaceC0229Jw.mCU(this.VU.kU.javaName());
                            interfaceC0229Jw.DCU(10);
                            bU(interfaceC0229Jw, this.VU.bU);
                            bU(interfaceC0229Jw, this.VU.UU);
                            if (this.VU.gU != null) {
                                interfaceC0229Jw.mCU(this.VU.gU.javaName());
                                interfaceC0229Jw.DCU(10);
                            }
                        }
                        interfaceC0229Jw.close();
                        return null;
                    }
                    interfaceC0229Jw.mCU(this.vU.UU[i3 * 2]);
                    interfaceC0229Jw.mCU(strJU);
                    interfaceC0229Jw.mCU((String) this.vU.mnz(468656, Integer.valueOf(i3)));
                    interfaceC0229Jw.DCU(10);
                    i3++;
                }
            case 2:
            case 3:
            default:
                return null;
            case 4:
                String str = this.gU;
                int iUU3 = Xe.UU();
                return Boolean.valueOf(str.startsWith(C0470xS.UU("\u0003\u0010\u0011\u000e\u0012YOP", (short) ((iUU3 | (-20497)) & ((~iUU3) | (~(-20497)))))));
            case 5:
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) objArr[0];
                int iIntValue = ((Integer) EW.Khz(360517, interfaceC0353jw)).intValue();
                if (iIntValue == -1) {
                    return Collections.emptyList();
                }
                int iUU4 = C0478xe.UU();
                short s2 = (short) ((iUU4 | (-32420)) & ((~iUU4) | (~(-32420))));
                int iUU5 = C0478xe.UU();
                short s3 = (short) (((~(-30374)) & iUU5) | ((~iUU5) & (-30374)));
                int[] iArr = new int["F\u001d%!+".length()];
                Xr xr = new Xr("F\u001d%!+");
                short s4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm) - ((s2 & s4) + (s2 | s4));
                    int i6 = s3;
                    while (i6 != 0) {
                        int i7 = iBj ^ i6;
                        i6 = (iBj & i6) << 1;
                        iBj = i7;
                    }
                    iArr[s4] = abstractC0283bUUU.kj(iBj);
                    s4 = (s4 & 1) + (s4 | 1);
                }
                try {
                    CertificateFactory certificateFactory = CertificateFactory.getInstance(new String(iArr, 0, s4));
                    ArrayList arrayList = new ArrayList(iIntValue);
                    int i8 = 0;
                    while (i8 < iIntValue) {
                        String strQcU = interfaceC0353jw.qcU();
                        C0431tL c0431tL = new C0431tL();
                        arrayList.add(certificateFactory.generateCertificate((InputStream) c0431tL.mnz(436571, new Object[0])));
                        int i9 = 1;
                        while (i9 != 0) {
                            int i10 = i8 ^ i9;
                            i9 = (i8 & i9) << 1;
                            i8 = i10;
                        }
                    }
                    return arrayList;
                } catch (CertificateException e) {
                    throw new IOException(e.getMessage());
                }
            case 6:
                InterfaceC0229Jw interfaceC0229Jw2 = (InterfaceC0229Jw) objArr[0];
                List list = (List) objArr[1];
                try {
                    interfaceC0229Jw2.hCU(list.size());
                    interfaceC0229Jw2.DCU(10);
                    int size = list.size();
                    for (int i11 = 0; i11 < size; i11 = (i11 & 1) + (i11 | 1)) {
                        interfaceC0229Jw2.mCU(ByteString.of(((Certificate) list.get(i11)).getEncoded()).base64());
                        interfaceC0229Jw2.DCU(10);
                    }
                    return null;
                } catch (CertificateEncodingException e2) {
                    throw new IOException(e2.getMessage());
                }
        }
    }

    public void jq(C0243Ov c0243Ov) throws IOException {
        zBz(154501, c0243Ov);
    }

    public Object mnz(int i, Object... objArr) {
        return zBz(i, objArr);
    }
}
