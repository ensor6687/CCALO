package qe;

/* renamed from: qe.yd, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0495yd {
    public static short[] UU = null;

    static {
        int iUU = ZK.UU();
        int i = ((~1823556179) & 247483024) | ((~247483024) & 1823556179);
        short[] sArr = new short[(iUU | i) & ((~iUU) | (~i))];
        // fill-array-data instruction
        sArr[0] = 0;
        sArr[1] = 25237;
        sArr[2] = 25127;
        sArr[3] = 25031;
        sArr[4] = 24443;
        sArr[5] = 24359;
        sArr[6] = 24203;
        sArr[7] = 23671;
        sArr[8] = 23593;
        sArr[9] = 22993;
        sArr[10] = 22871;
        sArr[11] = 22769;
        sArr[12] = 22691;
        sArr[13] = 22573;
        sArr[14] = 21683;
        sArr[15] = 21589;
        sArr[16] = 21517;
        sArr[17] = 21407;
        sArr[18] = 21319;
        sArr[19] = 20183;
        sArr[20] = 20113;
        sArr[21] = 19267;
        sArr[22] = 19181;
        sArr[23] = 18541;
        sArr[24] = 18451;
        sArr[25] = 18367;
        sArr[26] = 18269;
        sArr[27] = 17419;
        sArr[28] = 17341;
        sArr[29] = 17231;
        sArr[30] = 17123;
        sArr[31] = 17029;
        sArr[32] = 16937;
        sArr[33] = 16843;
        sArr[34] = 15803;
        sArr[35] = 15733;
        sArr[36] = 15643;
        sArr[37] = 15551;
        sArr[38] = 14249;
        sArr[39] = 14143;
        sArr[40] = 14011;
        sArr[41] = 13907;
        sArr[42] = 13829;
        sArr[43] = 13723;
        sArr[44] = 13669;
        sArr[45] = 13553;
        UU = sArr;
    }

    public static int bU(byte[] bArr, int i, int i2) {
        if ((i & i2) + (i | i2) > bArr.length || i2 > (1517816413 ^ 1517816409)) {
            throw new IllegalArgumentException();
        }
        int i3 = 0;
        int i4 = (i & i2) + (i | i2);
        int i5 = -1;
        while (i5 != 0) {
            int i6 = i4 ^ i5;
            i5 = (i4 & i5) << 1;
            i4 = i6;
        }
        while (i4 >= i) {
            int i7 = i3 << 8;
            int i8 = bArr[i4] & 255;
            i3 = (i7 + i8) - (i7 & i8);
            i4--;
        }
        return i3;
    }

    public static C0354jx qU(byte[] bArr) {
        return (C0354jx) ((C0354jx) VW.Dmz(401702, new Object[0])).mnz(412018, bArr);
    }
}
