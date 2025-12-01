package qe;

import java.io.IOException;
import java.util.logging.Logger;
import okhttp3.Protocol;
import okio.ByteString;

/* renamed from: qe.ew, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0302ew implements InterfaceC0313gN {
    static final byte BU = 8;
    static final byte GU = 9;
    static final byte IU = 0;
    static final int JU = 16384;
    static final byte KU = 3;
    static final byte PU = 4;
    static final byte QU = 5;
    static final byte UU = 1;
    public static final ByteString Ue;
    static final byte VU = 4;
    static final byte XU = 7;
    static final byte bU = 1;
    static final byte gU = 2;
    public static final Logger iU = Logger.getLogger(XC.class.getName());
    static final byte jU = 0;
    static final byte kU = 1;
    static final byte pU = 32;
    static final byte qU = 32;
    static final byte uU = 8;
    static final byte vU = 4;
    static final byte xU = 6;

    static {
        int iUU = qd.UU();
        short s = (short) (((~(-2311)) & iUU) | ((~iUU) & (-2311)));
        int iUU2 = qd.UU();
        short s2 = (short) (((~(-8159)) & iUU2) | ((~iUU2) & (-8159)));
        int[] iArr = new int["JME\u001d(\u001fHUVS3747\u0015\u0013\u0017\u0015_Z\u001b\u0019\u001d\u001b".length()];
        Xr xr = new Xr("JME\u001d(\u001fHUVS3747\u0015\u0013\u0017\u0015_Z\u001b\u0019\u001d\u001b");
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
            int i4 = iBj - s3;
            int i5 = s2;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            i = (i & 1) + (i | 1);
        }
        Ue = ByteString.encodeUtf8(new String(iArr, 0, i));
    }

    public static IOException KU(String str, Object... objArr) throws IOException {
        return (IOException) VRz(247209, str, objArr);
    }

    public static /* synthetic */ IOException PU(String str, Object[] objArr) throws IOException {
        return (IOException) VRz(92705, str, objArr);
    }

    private Object TRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 393:
                return new C0215Ew((InterfaceC0229Jw) objArr[0], ((Boolean) objArr[1]).booleanValue());
            case 2941:
                return Protocol.HTTP_2;
            case 3757:
                return new YH((InterfaceC0353jw) objArr[0], 4096, ((Boolean) objArr[1]).booleanValue());
            default:
                return null;
        }
    }

    public static Object VRz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                return Ue;
            case 4:
                return iU;
            case 5:
                return KU((String) objArr[0], (Object[]) objArr[1]);
            case 6:
                InterfaceC0353jw interfaceC0353jw = (InterfaceC0353jw) objArr[0];
                int i2 = (-1) - (((-1) - (((-1) - (((-1) - interfaceC0353jw.readByte()) | ((-1) - 255))) << 16)) & ((-1) - ((interfaceC0353jw.readByte() & 255) << 8)));
                byte b = interfaceC0353jw.readByte();
                int i3 = (b + 255) - (b | 255);
                return Integer.valueOf((i3 + i2) - (i3 & i2));
            case 7:
                int iIntValue = ((Integer) objArr[0]).intValue();
                byte bByteValue = ((Byte) objArr[1]).byteValue();
                short sShortValue = ((Short) objArr[2]).shortValue();
                if ((-1) - (((-1) - bByteValue) | ((-1) - 8)) != 0) {
                    iIntValue--;
                }
                if (sShortValue <= iIntValue) {
                    return Integer.valueOf((short) (iIntValue - sShortValue));
                }
                Object[] objArr2 = {Short.valueOf(sShortValue), Integer.valueOf(iIntValue)};
                int iUU = Xe.UU();
                short s = (short) ((iUU | (-21411)) & ((~iUU) | (~(-21411))));
                int iUU2 = Xe.UU();
                short s2 = (short) ((iUU2 | (-23613)) & ((~iUU2) | (~(-23613))));
                int[] iArr = new int["\u0007\u0015)BT<Wf\u0015\u000b\u0013\u001b3F-qy\b 87?\f \u000b&`S6<<Cbs\b|\u0011YABDQu}D=#".length()];
                Xr xr = new Xr("\u0007\u0015)BT<Wf\u0015\u000b\u0013\u001b3F-qy\b 87?\f \u000b&`S6<<Cbs\b|\u0011YABDQu}D=#");
                int i4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i5 = (i4 * s2) ^ s;
                    iArr[i4] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                    i4++;
                }
                throw KU(new String(iArr, 0, i4), objArr2);
            case 8:
                throw new IllegalArgumentException(String.format((String) objArr[0], (Object[]) objArr[1]));
            case 9:
                throw new IOException(String.format((String) objArr[0], (Object[]) objArr[1]));
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0313gN
    public Object mnz(int i, Object... objArr) {
        return TRz(i, objArr);
    }
}
