package qe;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import okio.ByteString;

/* renamed from: qe.kC, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0355kC {
    public static final ByteString KU;
    public static final ByteString PU;
    public static final ByteString QU;
    public static final ByteString VU;
    public static final ByteString gU;
    public static final ByteString vU;
    public static final ByteString xU;
    public final int UU;
    public final ByteString bU;
    public final ByteString kU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v63, types: [int] */
    static {
        int iUU = C0333iU.UU();
        short s = (short) (((~16856) & iUU) | ((~iUU) & 16856));
        int[] iArr = new int["S\f\fw\n\n\u0007".length()];
        Xr xr = new Xr("S\f\fw\n\n\u0007");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (s & s) + (s | s);
            int i3 = (i2 & s) + (i2 | s);
            int i4 = (i3 & i) + (i3 | i);
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            i++;
        }
        gU = ByteString.encodeUtf8(new String(iArr, 0, i));
        int iUU2 = Bf.UU();
        short s2 = (short) ((iUU2 | (-6033)) & ((~iUU2) | (~(-6033))));
        int[] iArr2 = new int[".\nqg4\u0018\u001f".length()];
        Xr xr2 = new Xr(".\nqg4\u0018\u001f");
        int i6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s3 = C0495yd.UU[i6 % C0495yd.UU.length];
            int i7 = s2 + s2 + i6;
            int i8 = ((~i7) & s3) | ((~s3) & i7);
            while (iBj2 != 0) {
                int i9 = i8 ^ iBj2;
                iBj2 = (i8 & iBj2) << 1;
                i8 = i9;
            }
            iArr2[i6] = abstractC0283bUUU2.kj(i8);
            int i10 = 1;
            while (i10 != 0) {
                int i11 = i6 ^ i10;
                i10 = (i6 & i10) << 1;
                i6 = i11;
            }
        }
        vU = ByteString.encodeUtf8(new String(iArr2, 0, i6));
        int iUU3 = ZK.UU();
        short s4 = (short) (((~22013) & iUU3) | ((~iUU3) & 22013));
        int iUU4 = ZK.UU();
        VU = ByteString.encodeUtf8(LX.pU("\u0006 p\u0003\n", s4, (short) (((~1947) & iUU4) | ((~iUU4) & 1947))));
        short sUU = (short) (GZ.UU() ^ 17118);
        int[] iArr3 = new int["![LRPYR".length()];
        Xr xr3 = new Xr("![LRPYR");
        int i12 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i12] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU & i12) + (sUU | i12)));
            i12++;
        }
        QU = ByteString.encodeUtf8(new String(iArr3, 0, i12));
        short sUU2 = (short) (C0478xe.UU() ^ (-1007));
        short sUU3 = (short) (C0478xe.UU() ^ (-1717));
        int[] iArr4 = new int["z#88-591=C".length()];
        Xr xr4 = new Xr("z#88-591=C");
        int i13 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s5 = sUU2;
            int i14 = i13;
            while (i14 != 0) {
                int i15 = s5 ^ i14;
                i14 = (s5 & i14) << 1;
                s5 = i15 == true ? 1 : 0;
            }
            int i16 = iBj3 - s5;
            iArr4[i13] = abstractC0283bUUU4.kj((i16 & sUU3) + (i16 | sUU3));
            i13 = (i13 & 1) + (i13 | 1);
        }
        KU = ByteString.encodeUtf8(new String(iArr4, 0, i13));
        int iUU5 = C0478xe.UU();
        short s6 = (short) (((~(-26326)) & iUU5) | ((~iUU5) & (-26326)));
        short sUU4 = (short) (C0478xe.UU() ^ (-16535));
        int[] iArr5 = new int["KX\"!h".length()];
        Xr xr5 = new Xr("KX\"!h");
        short s7 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            int i17 = (s7 * sUU4) ^ s6;
            iArr5[s7] = abstractC0283bUUU5.kj((i17 & iBj4) + (i17 | iBj4));
            s7 = (s7 & 1) + (s7 | 1);
        }
        PU = ByteString.encodeUtf8(new String(iArr5, 0, s7));
        int iUU6 = qd.UU();
        short s8 = (short) ((iUU6 | (-7129)) & ((~iUU6) | (~(-7129))));
        int[] iArr6 = new int["\rx\u0016Bc-'U".length()];
        Xr xr6 = new Xr("\rx\u0016Bc-'U");
        short s9 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[s9] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - (C0495yd.UU[s9 % C0495yd.UU.length] ^ (s8 + s9)));
            int i18 = 1;
            while (i18 != 0) {
                int i19 = s9 ^ i18;
                i18 = (s9 & i18) << 1;
                s9 = i19 == true ? 1 : 0;
            }
        }
        xU = ByteString.encodeUtf8(new String(iArr6, 0, s9));
    }

    public C0355kC(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public C0355kC(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public C0355kC(ByteString byteString, ByteString byteString2) {
        this.bU = byteString;
        this.kU = byteString2;
        int size = byteString.size();
        int i = (size & 32) + (size | 32);
        int size2 = byteString2.size();
        this.UU = (i & size2) + (i | size2);
    }

    private Object JTz(int i, Object... objArr) throws IllegalAccessException, NoSuchFieldException, NoSuchAlgorithmException, IOException, IllegalArgumentException, CloneNotSupportedException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1223:
                Object obj = objArr[0];
                boolean z = false;
                if (obj instanceof C0355kC) {
                    C0355kC c0355kC = (C0355kC) obj;
                    if (this.bU.equals(c0355kC.bU) && this.kU.equals(c0355kC.kU)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 2536:
                int iHashCode = this.bU.hashCode();
                int i2 = 527;
                while (iHashCode != 0) {
                    int i3 = i2 ^ iHashCode;
                    iHashCode = (i2 & iHashCode) << 1;
                    i2 = i3;
                }
                return Integer.valueOf((i2 * 31) + this.kU.hashCode());
            case 4856:
                Object[] objArr2 = {this.bU.utf8(), this.kU.utf8()};
                int iUU = GZ.UU();
                short s = (short) ((iUU | 10439) & ((~iUU) | (~10439)));
                int[] iArr = new int["\u0012_%\n\u000e[".length()];
                Xr xr = new Xr("\u0012_%\n\u000e[");
                int i4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = s;
                    int i5 = i4;
                    while (i5 != 0) {
                        int i6 = s2 ^ i5;
                        i5 = (s2 & i5) << 1;
                        s2 = i6 == true ? 1 : 0;
                    }
                    while (iBj != 0) {
                        int i7 = s2 ^ iBj;
                        iBj = (s2 & iBj) << 1;
                        s2 = i7 == true ? 1 : 0;
                    }
                    iArr[i4] = abstractC0283bUUU.kj(s2);
                    i4 = (i4 & 1) + (i4 | 1);
                }
                return String.format(new String(iArr, 0, i4), objArr2);
            default:
                return null;
        }
    }

    public boolean equals(Object obj) {
        return ((Boolean) JTz(186623, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) JTz(203386, new Object[0])).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return JTz(i, objArr);
    }

    public String toString() {
        return (String) JTz(478656, new Object[0]);
    }
}
