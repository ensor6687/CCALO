package okhttp3;

import qe.AbstractC0283bU;
import qe.C0300eb;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class TlsVersion {
    public static final /* synthetic */ TlsVersion[] $VALUES;
    public static final TlsVersion SSL_3_0;
    public static final TlsVersion TLS_1_0;
    public static final TlsVersion TLS_1_1;
    public static final TlsVersion TLS_1_2;
    public final String javaName;

    static {
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 11282) & ((~iUU) | (~11282)));
        int iUU2 = C0333iU.UU();
        short s2 = (short) (((~10046) & iUU2) | ((~iUU2) & 10046));
        int[] iArr = new int["\u0017\u0010\u0018<wuz".length()];
        Xr xr = new Xr("\u0017\u0010\u0018<wuz");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj((iBj - s3) + s2);
            i++;
        }
        String str = new String(iArr, 0, i);
        int iUU3 = C0333iU.UU();
        short s4 = (short) (((~19122) & iUU3) | ((~iUU3) & 19122));
        int iUU4 = C0333iU.UU();
        TlsVersion tlsVersion = new TlsVersion(TL.JU("y47\u000e\\S ", s4, (short) (((~3644) & iUU4) | ((~iUU4) & 3644))), 0, str);
        TLS_1_2 = tlsVersion;
        int iUU5 = KK.UU();
        short s5 = (short) ((iUU5 | (-10571)) & ((~iUU5) | (~(-10571))));
        int[] iArr2 = new int["\u001dDyH#Kn".length()];
        Xr xr2 = new Xr("\u001dDyH#Kn");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s6 = C0495yd.UU[i4 % C0495yd.UU.length];
            short s7 = s5;
            int i5 = i4;
            while (i5 != 0) {
                int i6 = s7 ^ i5;
                i5 = (s7 & i5) << 1;
                s7 = i6 == true ? 1 : 0;
            }
            iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - (s6 ^ s7));
            i4 = (i4 & 1) + (i4 | 1);
        }
        String str2 = new String(iArr2, 0, i4);
        int iUU6 = ZK.UU();
        TlsVersion tlsVersion2 = new TlsVersion(ServiceConnectionC0361kT.gU("\u0001w}\tY\u0007W", (short) (((~24815) & iUU6) | ((~iUU6) & 24815))), 1, str2);
        TLS_1_1 = tlsVersion2;
        int iUU7 = C0478xe.UU();
        short s8 = (short) (((~(-10304)) & iUU7) | ((~iUU7) & (-10304)));
        int[] iArr3 = new int["\u0001w} Y".length()];
        Xr xr3 = new Xr("\u0001w} Y");
        int i7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i7] = abstractC0283bUUU3.kj(s8 + s8 + i7 + abstractC0283bUUU3.bj(iHm3));
            int i8 = 1;
            while (i8 != 0) {
                int i9 = i7 ^ i8;
                i8 = (i7 & i8) << 1;
                i7 = i9;
            }
        }
        String str3 = new String(iArr3, 0, i7);
        int iUU8 = C0478xe.UU();
        TlsVersion tlsVersion3 = new TlsVersion(C0300eb.QU("\u0017\u0010\u0018%w'x", (short) (((~(-28536)) & iUU8) | ((~iUU8) & (-28536)))), 2, str3);
        TLS_1_0 = tlsVersion3;
        int iUU9 = C0333iU.UU();
        short s9 = (short) (((~28932) & iUU9) | ((~iUU9) & 28932));
        short sUU = (short) (C0333iU.UU() ^ 19716);
        int[] iArr4 = new int["<;3\\\u0018".length()];
        Xr xr4 = new Xr("<;3\\\u0018");
        int i10 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s10 = s9;
            int i11 = i10;
            while (i11 != 0) {
                int i12 = s10 ^ i11;
                i11 = (s10 & i11) << 1;
                s10 = i12 == true ? 1 : 0;
            }
            iArr4[i10] = abstractC0283bUUU4.kj(((s10 & iBj3) + (s10 | iBj3)) - sUU);
            i10 = (i10 & 1) + (i10 | 1);
        }
        TlsVersion tlsVersion4 = new TlsVersion(C0470xS.kU("VWQe:g9", (short) (GZ.UU() ^ 1838)), 3, new String(iArr4, 0, i10));
        SSL_3_0 = tlsVersion4;
        $VALUES = new TlsVersion[]{tlsVersion, tlsVersion2, tlsVersion3, tlsVersion4};
    }

    private TlsVersion(String str, int i, String str2) {
        this.javaName = str2;
    }

    private Object Rhz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this.javaName;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v60, types: [int] */
    public static Object Thz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4:
                String str = (String) objArr[0];
                str.hashCode();
                char c = 65535;
                switch (str.hashCode()) {
                    case -503070503:
                        int iUU = ZK.UU();
                        if (str.equals(uq.vU("\u0014\u000b\u00157lhn", (short) ((iUU | 11288) & ((~iUU) | (~11288)))))) {
                            c = 0;
                            break;
                        }
                        break;
                    case -503070502:
                        int iUU2 = GZ.UU();
                        short s = (short) ((iUU2 | 6536) & ((~iUU2) | (~6536)));
                        int iUU3 = GZ.UU();
                        if (str.equals(XW.jU("|G,#\u000b#a", s, (short) ((iUU3 | 1777) & ((~iUU3) | (~1777)))))) {
                            c = 1;
                            break;
                        }
                        break;
                    case 79201641:
                        int iUU4 = qd.UU();
                        short s2 = (short) (((~(-29830)) & iUU4) | ((~iUU4) & (-29830)));
                        int[] iArr = new int["671\\\u001a".length()];
                        Xr xr = new Xr("671\\\u001a");
                        int i2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s3 = s2;
                            int i3 = s2;
                            while (i3 != 0) {
                                int i4 = s3 ^ i3;
                                i3 = (s3 & i3) << 1;
                                s3 = i4 == true ? 1 : 0;
                            }
                            iArr[i2] = abstractC0283bUUU.kj(iBj - ((s3 & i2) + (s3 | i2)));
                            i2++;
                        }
                        if (str.equals(new String(iArr, 0, i2))) {
                            c = 2;
                            break;
                        }
                        break;
                    case 79923350:
                        int iUU5 = ZK.UU();
                        short s4 = (short) ((iUU5 | 12747) & ((~iUU5) | (~12747)));
                        short sUU = (short) (ZK.UU() ^ 2461);
                        int[] iArr2 = new int["H?Eg!".length()];
                        Xr xr2 = new Xr("H?Eg!");
                        short s5 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[s5] = abstractC0283bUUU2.kj(s4 + s5 + abstractC0283bUUU2.bj(iHm2) + sUU);
                            int i5 = 1;
                            while (i5 != 0) {
                                int i6 = s5 ^ i5;
                                i5 = (s5 & i5) << 1;
                                s5 = i6 == true ? 1 : 0;
                            }
                        }
                        if (str.equals(new String(iArr2, 0, s5))) {
                            c = 3;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        return TLS_1_1;
                    case 1:
                        return TLS_1_2;
                    case 2:
                        return SSL_3_0;
                    case 3:
                        return TLS_1_0;
                    default:
                        int iUU6 = ZK.UU();
                        short s6 = (short) ((iUU6 | 26911) & ((~iUU6) | (~26911)));
                        int iUU7 = ZK.UU();
                        short s7 = (short) ((iUU7 | 13952) & ((~iUU7) | (~13952)));
                        int[] iArr3 = new int["\rNHfiq\u0013/+5{[^p@*$\\`iz\u0006te".length()];
                        Xr xr3 = new Xr("\rNHfiq\u0013/+5{[^p@*$\\`iz\u0006te");
                        short s8 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            int i7 = s8 * s7;
                            iArr3[s8] = abstractC0283bUUU3.kj(iBj2 - ((i7 | s6) & ((~i7) | (~s6))));
                            s8 = (s8 & 1) + (s8 | 1);
                        }
                        throw new IllegalArgumentException(new String(iArr3, 0, s8) + str);
                }
            case 5:
                return (TlsVersion) Enum.valueOf(TlsVersion.class, (String) objArr[0]);
            case 6:
                return (TlsVersion[]) $VALUES.clone();
            default:
                return null;
        }
    }

    public static TlsVersion forJavaName(String str) {
        return (TlsVersion) Thz(113304, str);
    }

    public static TlsVersion valueOf(String str) {
        return (TlsVersion) Thz(293555, str);
    }

    public static TlsVersion[] values() {
        return (TlsVersion[]) Thz(355356, new Object[0]);
    }

    public String javaName() {
        return (String) Rhz(190551, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return Rhz(i, objArr);
    }
}
