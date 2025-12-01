package qe;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.CipherSuite;
import okhttp3.TlsVersion;

/* renamed from: qe.xW, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0473xW {
    public static final C0473xW KU;
    public static final C0473xW PU;
    private static final CipherSuite[] VU;
    public static final C0473xW vU;
    public final boolean UU;
    public final boolean bU;
    public final String[] gU;
    public final String[] kU;

    static {
        CipherSuite[] cipherSuiteArr = {CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_DHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_DHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        VU = cipherSuiteArr;
        TW tw = new TW(true);
        if (tw.bU) {
            String[] strArr = new String[cipherSuiteArr.length];
            for (int i = 0; i < cipherSuiteArr.length; i = (i & 1) + (i | 1)) {
                strArr[i] = cipherSuiteArr[i].javaName;
            }
            C0473xW c0473xW = (C0473xW) ((TW) ((TW) ((TW) tw.mnz(46354, strArr)).mnz(499557, new TlsVersion[]{TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0})).mnz(36055, true)).mnz(247203, new Object[0]);
            vU = c0473xW;
            PU = (C0473xW) ((TW) ((TW) new TW(c0473xW).mnz(499557, new TlsVersion[]{TlsVersion.TLS_1_0})).mnz(422305, true)).mnz(92703, new Object[0]);
            KU = (C0473xW) new TW(false).mnz(72103, new Object[0]);
            return;
        }
        int iUU = Xe.UU();
        short s = (short) (((~(-1780)) & iUU) | ((~iUU) & (-1780)));
        int iUU2 = Xe.UU();
        short s2 = (short) ((iUU2 | (-7961)) & ((~iUU2) | (~(-7961))));
        int[] iArr = new int["??n16<3/;g:;.8(5`&.0\\\u001f'\u001f\u001a*+\u001b-(R\u0015 \u001e\u001d\u0013\u0010 \u0014\u0019\u0017\u001b".length()];
        Xr xr = new Xr("??n16<3/;g:;.8(5`&.0\\\u001f'\u001f\u001a*+\u001b-(R\u0015 \u001e\u001d\u0013\u0010 \u0014\u0019\u0017\u001b");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = (s & s3) + (s | s3) + abstractC0283bUUU.bj(iHm);
            iArr[s3] = abstractC0283bUUU.kj((iBj & s2) + (iBj | s2));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
        }
        throw new IllegalStateException(new String(iArr, 0, s3));
    }

    private C0473xW(TW tw) {
        this.bU = tw.bU;
        this.kU = tw.kU;
        this.gU = tw.gU;
        this.UU = tw.UU;
    }

    public /* synthetic */ C0473xW(TW tw, OW ow) {
        this(tw);
    }

    public static Object dXz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 8:
                return Boolean.valueOf(((C0473xW) objArr[0]).bU);
            case 9:
                String[] strArr = (String[]) objArr[0];
                String[] strArr2 = (String[]) objArr[1];
                boolean z = false;
                if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
                    int length = strArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (((Boolean) C0269Yv.nBz(375958, strArr2, strArr[i2])).booleanValue()) {
                                z = true;
                            } else {
                                int i3 = 1;
                                while (i3 != 0) {
                                    int i4 = i2 ^ i3;
                                    i3 = (i2 & i3) << 1;
                                    i2 = i4;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v111, types: [int] */
    private Object hXz(int i, Object... objArr) {
        String[] strArr;
        String[] strArr2;
        int i2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                SSLSocket sSLSocket = (SSLSocket) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                String[] strArr3 = this.kU;
                String[] enabledCipherSuites = strArr3 != null ? (String[]) C0269Yv.qe(String.class, strArr3, sSLSocket.getEnabledCipherSuites()) : sSLSocket.getEnabledCipherSuites();
                String[] strArr4 = this.gU;
                String[] enabledProtocols = strArr4 != null ? (String[]) C0269Yv.qe(String.class, strArr4, sSLSocket.getEnabledProtocols()) : sSLSocket.getEnabledProtocols();
                if (zBooleanValue) {
                    String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
                    int iUU = C0478xe.UU();
                    short s = (short) (((~(-12475)) & iUU) | ((~iUU) & (-12475)));
                    int[] iArr = new int["\u007fx\u0001\u000euq}~uux\u0002\u0017\f|\u000e\u0012".length()];
                    Xr xr = new Xr("\u007fx\u0001\u000euq}~uux\u0002\u0017\f|\u000e\u0012");
                    int i3 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = s;
                        int i4 = s;
                        while (i4 != 0) {
                            int i5 = s2 ^ i4;
                            i4 = (s2 & i4) << 1;
                            s2 = i5 == true ? 1 : 0;
                        }
                        int i6 = i3;
                        while (i6 != 0) {
                            int i7 = s2 ^ i6;
                            i6 = (s2 & i6) << 1;
                            s2 = i7 == true ? 1 : 0;
                        }
                        iArr[i3] = abstractC0283bUUU.kj(iBj - s2);
                        int i8 = 1;
                        while (i8 != 0) {
                            int i9 = i3 ^ i8;
                            i8 = (i3 & i8) << 1;
                            i3 = i9;
                        }
                    }
                    String str = new String(iArr, 0, i3);
                    if (((Boolean) C0269Yv.nBz(375958, supportedCipherSuites, str)).booleanValue()) {
                        int length = enabledCipherSuites.length;
                        int i10 = 1;
                        int i11 = length;
                        while (i10 != 0) {
                            int i12 = i11 ^ i10;
                            i10 = (i11 & i10) << 1;
                            i11 = i12;
                        }
                        String[] strArr5 = new String[i11];
                        System.arraycopy(enabledCipherSuites, 0, strArr5, 0, enabledCipherSuites.length);
                        strArr5[length] = str;
                        enabledCipherSuites = strArr5;
                    }
                }
                C0473xW c0473xW = (C0473xW) ((TW) ((TW) new TW(this).mnz(499554, enabledCipherSuites)).mnz(30906, enabledProtocols)).mnz(339903, new Object[0]);
                String[] strArr6 = c0473xW.gU;
                if (strArr6 != null) {
                    sSLSocket.setEnabledProtocols(strArr6);
                }
                String[] strArr7 = c0473xW.kU;
                if (strArr7 != null) {
                    sSLSocket.setEnabledCipherSuites(strArr7);
                    break;
                }
                break;
            case 2:
                String[] strArr8 = this.kU;
                if (strArr8 != null) {
                    CipherSuite[] cipherSuiteArr = new CipherSuite[strArr8.length];
                    int i13 = 0;
                    while (true) {
                        String[] strArr9 = this.kU;
                        if (i13 >= strArr9.length) {
                            break;
                        } else {
                            cipherSuiteArr[i13] = CipherSuite.forJavaName(strArr9[i13]);
                            i13 = (i13 & 1) + (i13 | 1);
                        }
                    }
                }
                break;
            case 3:
                SSLSocket sSLSocket2 = (SSLSocket) objArr[0];
                boolean z = false;
                if (this.bU && (((strArr = this.gU) == null || ((Boolean) dXz(396559, strArr, sSLSocket2.getEnabledProtocols())).booleanValue()) && ((strArr2 = this.kU) == null || ((Boolean) dXz(396559, strArr2, sSLSocket2.getEnabledCipherSuites())).booleanValue()))) {
                    z = true;
                }
                break;
            case 4:
                String[] strArr10 = this.gU;
                if (strArr10 != null) {
                    TlsVersion[] tlsVersionArr = new TlsVersion[strArr10.length];
                    int i14 = 0;
                    while (true) {
                        String[] strArr11 = this.gU;
                        if (i14 >= strArr11.length) {
                            break;
                        } else {
                            tlsVersionArr[i14] = TlsVersion.forJavaName(strArr11[i14]);
                            i14 = (i14 & 1) + (i14 | 1);
                        }
                    }
                }
                break;
            case 1223:
                Object obj = objArr[0];
                boolean z2 = false;
                if (obj instanceof C0473xW) {
                    if (obj == this) {
                        z2 = true;
                    } else {
                        C0473xW c0473xW2 = (C0473xW) obj;
                        boolean z3 = this.bU;
                        if (z3 == c0473xW2.bU && (!z3 || (Arrays.equals(this.kU, c0473xW2.kU) && Arrays.equals(this.gU, c0473xW2.gU) && this.UU == c0473xW2.UU))) {
                            z2 = true;
                        }
                    }
                }
                break;
            case 2536:
                if (this.bU) {
                    int iHashCode = Arrays.hashCode(this.kU);
                    int i15 = 527;
                    while (iHashCode != 0) {
                        int i16 = i15 ^ iHashCode;
                        iHashCode = (i15 & iHashCode) << 1;
                        i15 = i16;
                    }
                    int i17 = i15 * 31;
                    int iHashCode2 = Arrays.hashCode(this.gU);
                    while (iHashCode2 != 0) {
                        int i18 = i17 ^ iHashCode2;
                        iHashCode2 = (i17 & iHashCode2) << 1;
                        i17 = i18;
                    }
                    i2 = i17 * 31;
                    int i19 = !this.UU ? 1 : 0;
                    while (i19 != 0) {
                        int i20 = i2 ^ i19;
                        i19 = (i2 & i19) << 1;
                        i2 = i20;
                    }
                } else {
                    i2 = 17;
                }
                break;
            case 4856:
                if (!this.bU) {
                    int iUU2 = KK.UU();
                    short s3 = (short) ((iUU2 | (-12732)) & ((~iUU2) | (~(-12732))));
                    int iUU3 = KK.UU();
                    break;
                } else {
                    String[] strArr12 = this.kU;
                    int iUU4 = C0478xe.UU();
                    String strVU = uq.vU("\t\u0010\u0018\u0019Q\u0018\u001e\u0012\b\u0013\t\t\u0007", (short) ((iUU4 | (-2227)) & ((~iUU4) | (~(-2227)))));
                    String string = strArr12 != null ? yKU().toString() : strVU;
                    if (this.gU != null) {
                        strVU = mKU().toString();
                    }
                    short sUU = (short) (GZ.UU() ^ 809);
                    short sUU2 = (short) (GZ.UU() ^ 30110);
                    int[] iArr2 = new int["9\u0016$<L^\u0004\r,C7ly\fc3Rqy\u000f5*_g\u000f\u00185\u0017".length()];
                    Xr xr2 = new Xr("9\u0016$<L^\u0004\r,C7ly\fc3Rqy\u000f5*_g\u000f\u00185\u0017");
                    short s4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i21 = s4 * sUU2;
                        iArr2[s4] = abstractC0283bUUU2.kj(iBj2 - ((i21 | sUU) & ((~i21) | (~sUU))));
                        s4 = (s4 & 1) + (s4 | 1);
                    }
                    StringBuilder sbAppend = new StringBuilder(new String(iArr2, 0, s4)).append(string);
                    int iUU5 = C0478xe.UU();
                    short s5 = (short) ((iUU5 | (-30955)) & ((~iUU5) | (~(-30955))));
                    short sUU3 = (short) (C0478xe.UU() ^ (-7898));
                    int[] iArr3 = new int["4)~w\u007fcs\u0002\u0004z\u0002\u0002\bR".length()];
                    Xr xr3 = new Xr("4)~w\u007fcs\u0002\u0004z\u0002\u0002\bR");
                    int i22 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i22] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - ((s5 & i22) + (s5 | i22))) - sUU3);
                        i22++;
                    }
                    StringBuilder sbAppend2 = sbAppend.append(new String(iArr3, 0, i22)).append(strVU);
                    short sUU4 = (short) (C0333iU.UU() ^ 29572);
                    int[] iArr4 = new int["VI\u001c\u001d\u0017\u0016\u0014\u0016\u0017\u0015t\f\u0012b\u0015\u0010\u007f\b\f\u0001\u0006\u0004\bP".length()];
                    Xr xr4 = new Xr("VI\u001c\u001d\u0017\u0016\u0014\u0016\u0017\u0015t\f\u0012b\u0015\u0010\u007f\b\f\u0001\u0006\u0004\bP");
                    int i23 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj3 = abstractC0283bUUU4.bj(iHm4);
                        int i24 = (sUU4 & sUU4) + (sUU4 | sUU4);
                        int i25 = (i24 & sUU4) + (i24 | sUU4);
                        int i26 = i23;
                        while (i26 != 0) {
                            int i27 = i25 ^ i26;
                            i26 = (i25 & i26) << 1;
                            i25 = i27;
                        }
                        iArr4[i23] = abstractC0283bUUU4.kj((i25 & iBj3) + (i25 | iBj3));
                        i23 = (i23 & 1) + (i23 | 1);
                    }
                    StringBuilder sbAppend3 = sbAppend2.append(new String(iArr4, 0, i23)).append(this.UU);
                    int iUU6 = C0333iU.UU();
                    break;
                }
        }
        return null;
    }

    public boolean equals(Object obj) {
        return ((Boolean) hXz(150573, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) hXz(414536, new Object[0])).intValue();
    }

    public List<TlsVersion> mKU() {
        return (List) hXz(200854, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return hXz(i, objArr);
    }

    public String toString() {
        return (String) hXz(257206, new Object[0]);
    }

    public List<CipherSuite> yKU() {
        return (List) hXz(401702, new Object[0]);
    }
}
