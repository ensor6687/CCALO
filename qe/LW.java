package qe;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.io.encoding.Base64;
import okhttp3.Protocol;
import okio.ByteString;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class LW {
    public final String UU;
    public final String bU;
    public final ByteString kU;

    public LW(String str, String str2) {
        this.bU = str;
        short sUU = (short) (C0478xe.UU() ^ (-10281));
        int[] iArr = new int["\u000e\u0002yHE".length()];
        Xr xr = new Xr("\u000e\u0002yHE");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i = sUU;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
            int i3 = (s2 & s) + (s2 | s);
            iArr[s] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s ^ i4;
                i4 = (s & i4) << 1;
                s = i5 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr, 0, s);
        if (str2.startsWith(str3)) {
            this.UU = str3;
            this.kU = ByteString.decodeBase64(str2.substring(5));
        } else {
            short sUU2 = (short) (Xe.UU() ^ (-2339));
            int[] iArr2 = new int["}qi9CC;".length()];
            Xr xr2 = new Xr("}qi9CC;");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i6 = sUU2 ^ s3;
                iArr2[s3] = abstractC0283bUUU2.kj((i6 & iBj2) + (i6 | iBj2));
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = s3 ^ i7;
                    i7 = (s3 & i7) << 1;
                    s3 = i8 == true ? 1 : 0;
                }
            }
            String str4 = new String(iArr2, 0, s3);
            if (!str2.startsWith(str4)) {
                short sUU3 = (short) (Xe.UU() ^ (-24831));
                int[] iArr3 = new int["VPV\\\nXa`b\u000fceSeh\u0015m`la\u001a\"oe_1571*$tx'/|rl=<5I0".length()];
                Xr xr3 = new Xr("VPV\\\nXa`b\u000fceSeh\u0015m`la\u001a\"oe_1571*$tx'/|rl=<5I0");
                int i9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    int i10 = sUU3 + sUU3;
                    int i11 = (i10 & sUU3) + (i10 | sUU3);
                    iArr3[i9] = abstractC0283bUUU3.kj(iBj3 - ((i11 & i9) + (i11 | i9)));
                    i9 = (i9 & 1) + (i9 | 1);
                }
                throw new IllegalArgumentException(new String(iArr3, 0, i9) + str2);
            }
            this.UU = str4;
            this.kU = ByteString.decodeBase64(str2.substring(7));
        }
        if (this.kU != null) {
            return;
        }
        short sUU4 = (short) (KK.UU() ^ (-30692));
        int iUU = KK.UU();
        short s4 = (short) ((iUU | (-29655)) & ((~iUU) | (~(-29655))));
        int[] iArr4 = new int["E=AEp=DAAk-/h*(9*yv{`".length()];
        Xr xr4 = new Xr("E=AEp=DAAk-/h*(9*yv{`");
        short s5 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s5] = abstractC0283bUUU4.kj((((sUU4 & s5) + (sUU4 | s5)) + abstractC0283bUUU4.bj(iHm4)) - s4);
            int i12 = 1;
            while (i12 != 0) {
                int i13 = s5 ^ i12;
                i12 = (s5 & i12) << 1;
                s5 = i13 == true ? 1 : 0;
            }
        }
        throw new IllegalArgumentException(new String(iArr4, 0, s5) + str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object Apz(int r19, java.lang.Object... r20) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.LW.Apz(int, java.lang.Object[]):java.lang.Object");
    }

    public static Object Kpz(int i, Object... objArr) {
        Protocol protocol;
        int i2;
        String strSubstring;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                String str = (String) objArr[0];
                short sUU = (short) (Bf.UU() ^ (-27376));
                int iUU = Bf.UU();
                boolean zStartsWith = str.startsWith(C0388nq.GU("ITSN,-)", sUU, (short) ((iUU | (-27474)) & ((~iUU) | (~(-27474))))));
                int i3 = 4;
                int iUU2 = ZK.UU();
                short s = (short) (((~15485) & iUU2) | ((~iUU2) & 15485));
                int[] iArr = new int["Ic[oh^]oaa\u001ertbvxw%rpvnD+".length()];
                Xr xr = new Xr("Ic[oh^]oaa\u001ertbvxw%rpvnD+");
                int i4 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i5 = s + s;
                    int i6 = i4;
                    while (i6 != 0) {
                        int i7 = i5 ^ i6;
                        i6 = (i5 & i6) << 1;
                        i5 = i7;
                    }
                    iArr[i4] = abstractC0283bUUU.kj(iBj - i5);
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i4 ^ i8;
                        i8 = (i4 & i8) << 1;
                        i4 = i9;
                    }
                }
                String str2 = new String(iArr, 0, i4);
                if (zStartsWith) {
                    i2 = 9;
                    if (str.length() < 9 || str.charAt(8) != ' ') {
                        throw new ProtocolException(str2 + str);
                    }
                    char cCharAt = str.charAt(7);
                    int i10 = -48;
                    while (i10 != 0) {
                        int i11 = cCharAt ^ i10;
                        i10 = (cCharAt & i10) << 1;
                        cCharAt = i11 == true ? 1 : 0;
                    }
                    if (cCharAt == 0) {
                        protocol = Protocol.HTTP_1_0;
                    } else {
                        if (cCharAt != 1) {
                            throw new ProtocolException(str2 + str);
                        }
                        protocol = Protocol.HTTP_1_1;
                    }
                } else {
                    short sUU2 = (short) (C0478xe.UU() ^ (-7119));
                    int iUU3 = C0478xe.UU();
                    short s2 = (short) ((iUU3 | (-28940)) & ((~iUU3) | (~(-28940))));
                    int[] iArr2 = new int["Q x\u001a".length()];
                    Xr xr2 = new Xr("Q x\u001a");
                    short s3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                        short s5 = sUU2;
                        int i12 = sUU2;
                        while (i12 != 0) {
                            int i13 = s5 ^ i12;
                            i12 = (s5 & i12) << 1;
                            s5 = i13 == true ? 1 : 0;
                        }
                        int i14 = s3 * s2;
                        while (i14 != 0) {
                            int i15 = s5 ^ i14;
                            i14 = (s5 & i14) << 1;
                            s5 = i15 == true ? 1 : 0;
                        }
                        int i16 = ((~s5) & s4) | ((~s4) & s5);
                        while (iBj2 != 0) {
                            int i17 = i16 ^ iBj2;
                            iBj2 = (i16 & iBj2) << 1;
                            i16 = i17;
                        }
                        iArr2[s3] = abstractC0283bUUU2.kj(i16);
                        int i18 = 1;
                        while (i18 != 0) {
                            int i19 = s3 ^ i18;
                            i18 = (s3 & i18) << 1;
                            s3 = i19 == true ? 1 : 0;
                        }
                    }
                    if (!str.startsWith(new String(iArr2, 0, s3))) {
                        throw new ProtocolException(str2 + str);
                    }
                    protocol = Protocol.HTTP_1_0;
                    i2 = 4;
                }
                int i20 = (i2 & 3) + (3 | i2);
                if (str.length() < i20) {
                    throw new ProtocolException(str2 + str);
                }
                try {
                    int i21 = Integer.parseInt(str.substring(i2, i20));
                    if (str.length() <= i20) {
                        strSubstring = "";
                    } else {
                        if (str.charAt(i20) != ' ') {
                            throw new ProtocolException(str2 + str);
                        }
                        while (i3 != 0) {
                            int i22 = i2 ^ i3;
                            i3 = (i2 & i3) << 1;
                            i2 = i22;
                        }
                        strSubstring = str.substring(i2);
                    }
                    return new JN(protocol, i21, strSubstring);
                } catch (NumberFormatException unused) {
                    throw new ProtocolException(str2 + str);
                }
            case 4:
            default:
                return null;
            case 5:
                byte[] bArr = (byte[]) objArr[0];
                byte[] bArr2 = (byte[]) objArr[1];
                int length = bArr.length;
                byte[] bArr3 = new byte[(((length & 2) + (length | 2)) * 4) / 3];
                int length2 = bArr.length - (bArr.length % 3);
                int i23 = 0;
                for (int i24 = 0; i24 < length2; i24 = (i24 & 3) + (i24 | 3)) {
                    int i25 = 1;
                    int i26 = i23;
                    while (i25 != 0) {
                        int i27 = i26 ^ i25;
                        i25 = (i26 & i25) << 1;
                        i26 = i27;
                    }
                    bArr3[i23] = bArr2[((-1) - (((-1) - bArr[i24]) | ((-1) - 255))) >> 2];
                    int i28 = 2;
                    int i29 = i23;
                    while (i28 != 0) {
                        int i30 = i29 ^ i28;
                        i28 = (i29 & i28) << 1;
                        i29 = i30;
                    }
                    int i31 = (bArr[i24] & 3) << 4;
                    int i32 = 1;
                    int i33 = i24;
                    while (i32 != 0) {
                        int i34 = i33 ^ i32;
                        i32 = (i33 & i32) << 1;
                        i33 = i34;
                    }
                    byte b = bArr[i33];
                    int i35 = ((b + 255) - (b | 255)) >> 4;
                    bArr3[i26] = bArr2[(i31 + i35) - (i31 & i35)];
                    int i36 = i23 + 3;
                    byte b2 = bArr[i33];
                    int i37 = ((b2 + Ascii.SI) - (b2 | Ascii.SI)) << 2;
                    int i38 = (i24 & 2) + (2 | i24);
                    int i39 = ((-1) - (((-1) - bArr[i38]) | ((-1) - 255))) >> 6;
                    bArr3[i29] = bArr2[(i37 + i39) - (i37 & i39)];
                    i23 = (i23 & 4) + (i23 | 4);
                    byte b3 = bArr[i38];
                    bArr3[i36] = bArr2[(b3 + 63) - (b3 | 63)];
                }
                int length3 = bArr.length % 3;
                if (length3 == 1) {
                    int i40 = (i23 & 1) + (1 | i23);
                    byte b4 = bArr[length2];
                    bArr3[i23] = bArr2[((b4 + 255) - (b4 | 255)) >> 2];
                    int i41 = 2;
                    int i42 = i23;
                    while (i41 != 0) {
                        int i43 = i42 ^ i41;
                        i41 = (i42 & i41) << 1;
                        i42 = i43;
                    }
                    bArr3[i40] = bArr2[((-1) - (((-1) - bArr[length2]) | ((-1) - 3))) << 4];
                    int i44 = i23 + 3;
                    bArr3[i42] = Base64.padSymbol;
                    i23 = (i23 & 4) + (i23 | 4);
                    bArr3[i44] = Base64.padSymbol;
                } else if (length3 == 2) {
                    int i45 = i23 + 1;
                    byte b5 = bArr[length2];
                    bArr3[i23] = bArr2[((b5 + 255) - (b5 | 255)) >> 2];
                    int i46 = 2;
                    int i47 = i23;
                    while (i46 != 0) {
                        int i48 = i47 ^ i46;
                        i46 = (i47 & i46) << 1;
                        i47 = i48;
                    }
                    byte b6 = bArr[length2];
                    int i49 = ((b6 + 3) - (b6 | 3)) << 4;
                    int i50 = (length2 & 1) + (length2 | 1);
                    int i51 = ((-1) - (((-1) - bArr[i50]) | ((-1) - 255))) >> 4;
                    bArr3[i45] = bArr2[(i51 + i49) - (i51 & i49)];
                    int i52 = i23 + 3;
                    byte b7 = bArr[i50];
                    bArr3[i47] = bArr2[((b7 + Ascii.SI) - (b7 | Ascii.SI)) << 2];
                    i23 = (i23 & 4) + (i23 | 4);
                    bArr3[i52] = Base64.padSymbol;
                }
                try {
                    int iUU4 = Bf.UU();
                    short s6 = (short) (((~(-25870)) & iUU4) | ((~iUU4) & (-25870)));
                    int iUU5 = Bf.UU();
                    short s7 = (short) ((iUU5 | (-16848)) & ((~iUU5) | (~(-16848))));
                    int[] iArr3 = new int["\u0014_\u0006dC\u0002T\u001d".length()];
                    Xr xr3 = new Xr("\u0014_\u0006dC\u0002T\u001d");
                    short s8 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        int i53 = s8 * s7;
                        iArr3[s8] = abstractC0283bUUU3.kj(iBj3 - (((~s6) & i53) | ((~i53) & s6)));
                        int i54 = 1;
                        while (i54 != 0) {
                            int i55 = s8 ^ i54;
                            i54 = (s8 & i54) << 1;
                            s8 = i55 == true ? 1 : 0;
                        }
                    }
                    return new String(bArr3, 0, i23, new String(iArr3, 0, s8));
                } catch (UnsupportedEncodingException e) {
                    throw new AssertionError(e);
                }
        }
    }

    public static List bU(String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        try {
            int i = ((~59811097) & 497743200) | ((~497743200) & 59811097);
            int i2 = ((~507135879) & i) | ((~i) & 507135879);
            int iUU = ZK.UU();
            short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
            int[] iArr = new int["D".length()];
            Xr xr = new Xr("D");
            int i3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((~i3) & s) | ((~s) & i3)));
                i3 = (i3 & 1) + (i3 | 1);
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, new String(iArr, 0, i3));
            try {
                Iterator it2 = C0223Hw.UU(randomAccessFile).iterator();
                while (it2.hasNext()) {
                    arrayList.addAll(Arrays.asList((X509Certificate[]) it2.next()));
                }
                randomAccessFile.close();
            } finally {
            }
        } catch (C0291ck e) {
        } catch (Exception e2) {
        }
        arrayList.addAll(Rq.kU(str));
        return arrayList;
    }

    public boolean equals(Object obj) {
        return ((Boolean) Apz(469873, obj)).booleanValue();
    }

    public int hashCode() {
        return ((Integer) Apz(471186, new Object[0])).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return Apz(i, objArr);
    }

    public String toString() {
        return (String) Apz(128456, new Object[0]);
    }
}
