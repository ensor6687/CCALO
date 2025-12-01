package okhttp3;

import java.io.IOException;
import qe.AbstractC0283bU;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.ServiceConnectionC0361kT;
import qe.Xe;
import qe.Xr;
import qe.qd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class Protocol {
    public static final /* synthetic */ Protocol[] $VALUES;
    public static final Protocol HTTP_1_0;
    public static final Protocol HTTP_1_1;
    public static final Protocol HTTP_2;
    public static final Protocol SPDY_3;
    public final String protocol;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v78, types: [int] */
    static {
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 24919) & ((~iUU) | (~24919)));
        int[] iArr = new int["R_`]\u001d \u001e!".length()];
        Xr xr = new Xr("R_`]\u001d \u001e!");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + s2));
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str = new String(iArr, 0, s2);
        short sUU = (short) (qd.UU() ^ (-22));
        int iUU2 = qd.UU();
        short s3 = (short) ((iUU2 | (-2802)) & ((~iUU2) | (~(-2802))));
        int[] iArr2 = new int["VcdaqDsE".length()];
        Xr xr2 = new Xr("VcdaqDsE");
        int i = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2) - (sUU + i);
            int i2 = s3;
            while (i2 != 0) {
                int i3 = iBj ^ i2;
                i2 = (iBj & i2) << 1;
                iBj = i3;
            }
            iArr2[i] = abstractC0283bUUU2.kj(iBj);
            i++;
        }
        Protocol protocol = new Protocol(new String(iArr2, 0, i), 0, str);
        HTTP_1_0 = protocol;
        int iUU3 = GZ.UU();
        short s4 = (short) ((iUU3 | 13080) & ((~iUU3) | (~13080)));
        int iUU4 = GZ.UU();
        short s5 = (short) ((iUU4 | 5467) & ((~iUU4) | (~5467)));
        int[] iArr3 = new int["!do\u0002Kao~".length()];
        Xr xr3 = new Xr("!do\u0002Kao~");
        short s6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i4 = s6 * s5;
            int i5 = ((~s4) & i4) | ((~i4) & s4);
            iArr3[s6] = abstractC0283bUUU3.kj((i5 & iBj2) + (i5 | iBj2));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s6 ^ i6;
                i6 = (s6 & i6) << 1;
                s6 = i7 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr3, 0, s6);
        int iUU5 = Xe.UU();
        Protocol protocol2 = new Protocol(C0520zr.VU("D)7N%*0a", (short) (((~(-19800)) & iUU5) | ((~iUU5) & (-19800)))), 1, str2);
        HTTP_1_1 = protocol2;
        String strGU = ServiceConnectionC0361kT.gU("D@3G{~xz", (short) (KK.UU() ^ (-3998)));
        int iUU6 = KK.UU();
        Protocol protocol3 = new Protocol(C0317gZ.KU("uqdx}P", (short) (((~(-12294)) & iUU6) | ((~iUU6) & (-12294)))), 2, strGU);
        SPDY_3 = protocol3;
        short sUU2 = (short) (KK.UU() ^ (-15446));
        int[] iArr4 = new int["a*".length()];
        Xr xr4 = new Xr("a*");
        int i8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            int i9 = ((~i8) & sUU2) | ((~sUU2) & i8);
            while (iBj3 != 0) {
                int i10 = i9 ^ iBj3;
                iBj3 = (i9 & iBj3) << 1;
                i9 = i10;
            }
            iArr4[i8] = abstractC0283bUUU4.kj(i9);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i8 ^ i11;
                i11 = (i8 & i11) << 1;
                i8 = i12;
            }
        }
        String str3 = new String(iArr4, 0, i8);
        int iUU7 = GZ.UU();
        short s7 = (short) (((~10005) & iUU7) | ((~iUU7) & 10005));
        int iUU8 = GZ.UU();
        short s8 = (short) (((~26978) & iUU8) | ((~iUU8) & 26978));
        int[] iArr5 = new int["=HGBP\"".length()];
        Xr xr5 = new Xr("=HGBP\"");
        int i13 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            short s9 = s7;
            int i14 = i13;
            while (i14 != 0) {
                int i15 = s9 ^ i14;
                i14 = (s9 & i14) << 1;
                s9 = i15 == true ? 1 : 0;
            }
            iArr5[i13] = abstractC0283bUUU5.kj(((s9 & iBj4) + (s9 | iBj4)) - s8);
            i13 = (i13 & 1) + (i13 | 1);
        }
        Protocol protocol4 = new Protocol(new String(iArr5, 0, i13), 3, str3);
        HTTP_2 = protocol4;
        $VALUES = new Protocol[]{protocol, protocol2, protocol3, protocol4};
    }

    private Protocol(String str, int i, String str2) {
        this.protocol = str2;
    }

    public static Object Bhz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                String str = (String) objArr[0];
                Protocol protocol = HTTP_1_0;
                if (str.equals(protocol.protocol)) {
                    return protocol;
                }
                Protocol protocol2 = HTTP_1_1;
                if (str.equals(protocol2.protocol)) {
                    return protocol2;
                }
                Protocol protocol3 = HTTP_2;
                if (str.equals(protocol3.protocol)) {
                    return protocol3;
                }
                Protocol protocol4 = SPDY_3;
                if (str.equals(protocol4.protocol)) {
                    return protocol4;
                }
                int iUU = KK.UU();
                throw new IOException(C0470xS.kU("\u0001\u001b\u0013' \u0016\u0015'\u0019\u0019U'*(.*\u001f,*x_", (short) ((iUU | (-19234)) & ((~iUU) | (~(-19234))))) + str);
            case 4:
                return (Protocol) Enum.valueOf(Protocol.class, (String) objArr[0]);
            case 5:
                return (Protocol[]) $VALUES.clone();
            default:
                return null;
        }
    }

    public static Protocol get(String str) throws IOException {
        return (Protocol) Bhz(226603, str);
    }

    public static Protocol valueOf(String str) {
        return (Protocol) Bhz(4, str);
    }

    public static Protocol[] values() {
        return (Protocol[]) Bhz(211155, new Object[0]);
    }

    private Object whz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4856:
                return this.protocol;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return whz(i, objArr);
    }

    @Override // java.lang.Enum
    public String toString() {
        return (String) whz(241756, new Object[0]);
    }
}
