package qe;

/* renamed from: qe.sX, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0427sX {
    public static final String UU;
    public static final String bU;
    public static final String gU;
    public static final String kU;

    static {
        int i = (133672840 | 1476699182) & ((~133672840) | (~1476699182));
        int i2 = ((~(-1609764127)) & i) | ((~i) & (-1609764127));
        int iUU = KK.UU();
        gU = C0470xS.kU("\u0005\u000b\u000b", (short) (((~i2) & iUU) | ((~iUU) & i2)));
        int iUU2 = Xe.UU();
        int i3 = 1801191696 ^ 1928990833;
        int i4 = (iUU2 | i3) & ((~iUU2) | (~i3));
        int i5 = (2114619213 ^ 856419931) ^ (-1291915571);
        short sUU = (short) (Xe.UU() ^ i4);
        int iUU3 = Xe.UU();
        short s = (short) ((iUU3 | i5) & ((~iUU3) | (~i5)));
        int[] iArr = new int["5%7%)".length()];
        Xr xr = new Xr("5%7%)");
        int i6 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i7 = i6;
            while (i7 != 0) {
                int i8 = s2 ^ i7;
                i7 = (s2 & i7) << 1;
                s2 = i8 == true ? 1 : 0;
            }
            iArr[i6] = abstractC0283bUUU.kj(s2 + iBj + s);
            i6 = (i6 & 1) + (i6 | 1);
        }
        kU = new String(iArr, 0, i6);
        int i9 = 2056101670 ^ 1056598042;
        int i10 = (i9 | (-1148709435)) & ((~i9) | (~(-1148709435)));
        int iUU4 = KK.UU();
        short s3 = (short) ((iUU4 | i10) & ((~iUU4) | (~i10)));
        int[] iArr2 = new int["nlim".length()];
        Xr xr2 = new Xr("nlim");
        int i11 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int i12 = (s3 & s3) + (s3 | s3);
            iArr2[i11] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i12 & i11) + (i12 | i11)));
            i11++;
        }
        bU = new String(iArr2, 0, i11);
        int iUU5 = ZK.UU() ^ (((~(-374694354)) & 1948544876) | ((~1948544876) & (-374694354)));
        int iUU6 = ZK.UU();
        int i13 = (406673074 | (-2051833605)) & ((~406673074) | (~(-2051833605)));
        int i14 = (iUU6 | i13) & ((~iUU6) | (~i13));
        int iUU7 = Xe.UU();
        short s4 = (short) ((iUU7 | iUU5) & ((~iUU7) | (~iUU5)));
        short sUU2 = (short) (Xe.UU() ^ i14);
        int[] iArr3 = new int["XRaN;\r".length()];
        Xr xr3 = new Xr("XRaN;\r");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
            int i15 = (s4 & s4) + (s4 | s4);
            int i16 = s5 * sUU2;
            while (i16 != 0) {
                int i17 = i15 ^ i16;
                i16 = (i15 & i16) << 1;
                i15 = i17;
            }
            int i18 = ((~i15) & s6) | ((~s6) & i15);
            iArr3[s5] = abstractC0283bUUU3.kj((i18 & iBj2) + (i18 | iBj2));
            int i19 = 1;
            while (i19 != 0) {
                int i20 = s5 ^ i19;
                i19 = (s5 & i19) << 1;
                s5 = i20 == true ? 1 : 0;
            }
        }
        UU = new String(iArr3, 0, s5);
    }
}
