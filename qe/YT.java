package qe;

import androidx.core.view.InputDeviceCompat;
import androidx.fragment.app.FragmentTransaction;
import com.ws.WebSocketClient.FormatException;
import java.nio.ByteBuffer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class YT {
    public int UU;
    public ByteBuffer bU;

    public YT(int i) {
        this.bU = ByteBuffer.allocate(i);
        this.UU = 0;
    }

    public YT(byte[] bArr) {
        this.bU = ByteBuffer.wrap(bArr);
        this.UU = bArr.length;
    }

    public static byte[] VU() {
        byte[] bArr = new byte[(808342647 ^ 425193220) ^ 695843777];
        // fill-array-data instruction
        bArr[0] = -77;
        bArr[1] = 51;
        bArr[2] = 121;
        bArr[3] = -89;
        bArr[4] = -32;
        bArr[5] = 15;
        bArr[6] = -94;
        bArr[7] = 65;
        bArr[8] = 25;
        bArr[9] = -66;
        bArr[10] = -47;
        bArr[11] = 46;
        bArr[12] = 107;
        bArr[13] = -108;
        bArr[14] = -93;
        bArr[15] = 92;
        bArr[16] = -85;
        bArr[17] = 84;
        bArr[18] = 89;
        bArr[19] = -90;
        bArr[20] = -44;
        bArr[21] = 43;
        bArr[22] = 58;
        bArr[23] = -59;
        bArr[24] = 60;
        bArr[25] = -61;
        bArr[26] = -23;
        bArr[27] = 22;
        bArr[28] = -1;
        bArr[29] = 0;
        bArr[30] = -89;
        bArr[31] = 88;
        bArr[32] = -77;
        bArr[33] = 76;
        bArr[34] = 36;
        bArr[35] = -37;
        bArr[36] = 17;
        bArr[37] = -18;
        bArr[38] = 59;
        bArr[39] = -60;
        bArr[40] = 43;
        bArr[41] = -44;
        bArr[42] = 43;
        bArr[43] = -44;
        bArr[44] = -108;
        bArr[45] = 107;
        bArr[46] = 104;
        bArr[47] = -105;
        bArr[48] = 83;
        bArr[49] = -84;
        bArr[50] = 91;
        bArr[51] = -92;
        bArr[52] = -107;
        bArr[53] = 106;
        bArr[54] = -106;
        bArr[55] = 105;
        bArr[56] = -56;
        bArr[57] = 55;
        bArr[58] = 46;
        bArr[59] = -47;
        bArr[60] = -108;
        bArr[61] = 107;
        bArr[62] = 92;
        bArr[63] = -93;
        bArr[64] = 84;
        bArr[65] = -85;
        bArr[66] = -90;
        bArr[67] = 89;
        bArr[68] = 43;
        bArr[69] = -44;
        bArr[70] = -59;
        bArr[71] = 58;
        bArr[72] = -61;
        bArr[73] = 60;
        bArr[74] = 22;
        bArr[75] = -23;
        bArr[76] = 0;
        bArr[77] = -1;
        bArr[78] = 88;
        bArr[79] = -89;
        bArr[80] = 76;
        bArr[81] = -77;
        bArr[82] = -37;
        bArr[83] = 36;
        bArr[84] = -18;
        bArr[85] = 17;
        bArr[86] = -60;
        bArr[87] = 59;
        bArr[88] = -44;
        bArr[89] = 43;
        bArr[90] = -44;
        bArr[91] = 43;
        bArr[92] = 107;
        bArr[93] = -108;
        bArr[94] = -105;
        bArr[95] = 104;
        bArr[96] = -84;
        bArr[97] = 83;
        bArr[98] = -92;
        bArr[99] = 91;
        bArr[100] = 106;
        bArr[101] = -107;
        bArr[102] = 105;
        bArr[103] = -106;
        bArr[104] = 55;
        bArr[105] = -56;
        bArr[106] = 0;
        bArr[107] = -1;
        bArr[108] = 3;
        bArr[109] = -4;
        bArr[110] = -1;
        bArr[111] = 0;
        bArr[112] = -4;
        bArr[113] = 3;
        bArr[114] = 0;
        bArr[115] = -1;
        bArr[116] = 0;
        bArr[117] = -1;
        bArr[118] = 0;
        bArr[119] = -1;
        bArr[120] = 0;
        bArr[121] = -1;
        bArr[122] = 0;
        bArr[123] = -1;
        bArr[124] = -116;
        bArr[125] = 115;
        bArr[126] = -90;
        bArr[127] = 89;
        bArr[128] = -100;
        bArr[129] = 99;
        bArr[130] = -1;
        bArr[131] = 0;
        bArr[132] = -1;
        bArr[133] = 0;
        bArr[134] = -1;
        bArr[135] = 0;
        bArr[136] = -1;
        bArr[137] = 0;
        bArr[138] = -1;
        bArr[139] = 0;
        bArr[140] = 115;
        bArr[141] = -116;
        bArr[142] = 89;
        bArr[143] = -90;
        bArr[144] = 99;
        bArr[145] = -100;
        bArr[146] = 0;
        bArr[147] = -1;
        bArr[148] = 3;
        bArr[149] = -4;
        bArr[150] = -1;
        bArr[151] = 0;
        bArr[152] = -4;
        bArr[153] = 3;
        bArr[154] = 21;
        bArr[155] = -22;
        bArr[156] = -22;
        bArr[157] = 21;
        bArr[158] = 76;
        bArr[159] = -77;
        bArr[160] = -77;
        bArr[161] = 76;
        bArr[162] = -122;
        bArr[163] = 121;
        bArr[164] = 121;
        bArr[165] = -122;
        bArr[166] = -125;
        bArr[167] = 124;
        bArr[168] = 124;
        bArr[169] = -125;
        bArr[170] = -5;
        bArr[171] = 4;
        bArr[172] = 37;
        bArr[173] = -38;
        bArr[174] = 4;
        bArr[175] = -5;
        bArr[176] = -38;
        bArr[177] = 37;
        return bArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Object oGz(int i, Object... objArr) throws FormatException {
        int iIntValue;
        int i2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 13:
                YT yt = (YT) objArr[0];
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((Integer) objArr[1]).intValue());
                int iPosition = yt.bU.position();
                yt.bU.position(0);
                byteBufferAllocate.put(yt.bU);
                byteBufferAllocate.position(iPosition);
                yt.bU = byteBufferAllocate;
                return null;
            case 14:
            default:
                return null;
            case 15:
                YT yt2 = (YT) objArr[0];
                int[] iArr = (int[]) objArr[1];
                int iJl = ((C0248Px) objArr[2]).jl(yt2, iArr);
                int i3 = 12;
                int i4 = 13;
                int i5 = 1;
                switch (iJl) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        while (i5 != 0) {
                            int i6 = iJl ^ i5;
                            i5 = (iJl & i5) << 1;
                            iJl = i6;
                        }
                        iIntValue = iJl;
                        return Integer.valueOf(iIntValue);
                    case 4:
                        i4 = 5;
                        i3 = 1;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 5:
                        i4 = 7;
                        i3 = 1;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 6:
                        i3 = 2;
                        i4 = 9;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 7:
                        i3 = 2;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 8:
                        i4 = 17;
                        i3 = 3;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 9:
                        i4 = 25;
                        i3 = 3;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 10:
                        i4 = 33;
                        i3 = 4;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 11:
                        i4 = 49;
                        i3 = 4;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 12:
                        i4 = 65;
                        i3 = 5;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 13:
                        i4 = 97;
                        i3 = 5;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 14:
                        i4 = 129;
                        i3 = 6;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 15:
                        i4 = 193;
                        i3 = 6;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 16:
                        i4 = 257;
                        i3 = 7;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 17:
                        i4 = 385;
                        i3 = 7;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 18:
                        i4 = InputDeviceCompat.SOURCE_DPAD;
                        i3 = 8;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 19:
                        i4 = 769;
                        i3 = 8;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 20:
                        i4 = InputDeviceCompat.SOURCE_GAMEPAD;
                        i3 = 9;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 21:
                        i4 = 1537;
                        i3 = 9;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 22:
                        i4 = 2049;
                        i3 = 10;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 23:
                        i4 = 3073;
                        i3 = 10;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 24:
                        i4 = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
                        i3 = 11;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 25:
                        i4 = 6145;
                        i3 = 11;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 26:
                        i4 = 8193;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 27:
                        i4 = 12289;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 28:
                        i2 = 16385;
                        i3 = 13;
                        i4 = i2;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    case 29:
                        i2 = 24577;
                        i3 = 13;
                        i4 = i2;
                        iIntValue = i4 + ((Integer) yt2.mnz(468656, iArr, Integer.valueOf(i3))).intValue();
                        return Integer.valueOf(iIntValue);
                    default:
                        Integer numValueOf = Integer.valueOf(iJl);
                        Integer numValueOf2 = Integer.valueOf(iArr[0]);
                        int iUU = C0333iU.UU();
                        short s = (short) (((~13539) & iUU) | ((~iUU) & 13539));
                        int iUU2 = C0333iU.UU();
                        short s2 = (short) ((iUU2 | 14214) & ((~iUU2) | (~14214)));
                        int[] iArr2 = new int["\u001a~F\u0003q.'6\u0002?0".length()];
                        Xr xr = new Xr("\u001a~F\u0003q.'6\u0002?0");
                        int i7 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s3 = C0495yd.UU[i7 % C0495yd.UU.length];
                            int i8 = s + s;
                            int i9 = i7 * s2;
                            while (i9 != 0) {
                                int i10 = i8 ^ i9;
                                i9 = (i8 & i9) << 1;
                                i8 = i10;
                            }
                            int i11 = ((~i8) & s3) | ((~s3) & i8);
                            iArr2[i7] = abstractC0283bUUU.kj((i11 & iBj) + (i11 | iBj));
                            i7++;
                        }
                        Object[] objArr2 = {new String(iArr2, 0, i7), numValueOf, numValueOf2};
                        int iUU3 = Xe.UU();
                        short s4 = (short) ((iUU3 | (-22)) & ((~iUU3) | (~(-22))));
                        int[] iArr3 = new int["\u0012Z(\u0011Z{\u001a\u001cN\u0012\u0016\u001f'\u0013\u001f\u0013,e(3//hnc\"c[$6`4?;t6DNxA=22Drxu4\u000e\u0014".length()];
                        Xr xr2 = new Xr("\u0012Z(\u0011Z{\u001a\u001cN\u0012\u0016\u001f'\u0013\u001f\u0013,e(3//hnc\"c[$6`4?;t6DNxA=22Drxu4\u000e\u0014");
                        int i12 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr3[i12] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (((~i12) & s4) | ((~s4) & i12)));
                            i12++;
                        }
                        throw new FormatException(String.format(new String(iArr3, 0, i12), objArr2));
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    private Object tGz(int i, Object... objArr) throws IndexOutOfBoundsException, FormatException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                int iIntValue = ((Integer) objArr[0]).intValue();
                if (iIntValue >= 0 && this.UU > iIntValue) {
                    return Byte.valueOf(this.bU.get(iIntValue));
                }
                Object[] objArr2 = {Integer.valueOf(iIntValue), Integer.valueOf(this.UU)};
                int iUU = Xe.UU();
                short s = (short) (((~(-4230)) & iUU) | ((~iUU) & (-4230)));
                short sUU = (short) (Xe.UU() ^ (-117));
                int[] iArr = new int["gt\u0012OCJZ\u001e\u001b^\u001fj]\u00161F5\u001fxB`/B\u000el\fJ\u0011r\u0005".length()];
                Xr xr = new Xr("gt\u0012OCJZ\u001e\u001b^\u001fj]\u00161F5\u001fxB`/B\u000el\fJ\u0011r\u0005");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s2 * sUU;
                    iArr[s2] = abstractC0283bUUU.kj(iBj - (((~s) & i2) | ((~i2) & s)));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                throw new IndexOutOfBoundsException(String.format(new String(iArr, 0, s2), objArr2));
            case 2:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                byte bZB = ZB(iIntValue2 / 8);
                int i3 = 1 << (iIntValue2 % 8);
                return Boolean.valueOf((i3 + bZB) - (i3 | bZB) != 0);
            case 3:
                int iIntValue3 = ((Integer) objArr[0]).intValue();
                int iCapacity = this.bU.capacity();
                int i4 = this.UU;
                int i5 = 1;
                int i6 = i4;
                while (i5 != 0) {
                    int i7 = i6 ^ i5;
                    i5 = (i6 & i5) << 1;
                    i6 = i7;
                }
                if (iCapacity < i6) {
                    oGz(303863, this, Integer.valueOf(i4 + 1024));
                }
                this.bU.put((byte) iIntValue3);
                int i8 = this.UU;
                this.UU = (i8 & 1) + (i8 | 1);
                return null;
            case 4:
                byte[] bArr = (byte[]) objArr[0];
                int iCapacity2 = this.bU.capacity();
                int i9 = this.UU;
                if (iCapacity2 < bArr.length + i9) {
                    int length = bArr.length;
                    int i10 = (i9 & length) + (i9 | length);
                    oGz(303863, this, Integer.valueOf((i10 & 1024) + (i10 | 1024)));
                }
                this.bU.put(bArr);
                int i11 = this.UU;
                int length2 = bArr.length;
                while (length2 != 0) {
                    int i12 = i11 ^ length2;
                    length2 = (i11 & length2) << 1;
                    i11 = i12;
                }
                this.UU = i11;
                return null;
            case 5:
                int[] iArr2 = (int[]) objArr[0];
                boolean zBooleanValue = ((Boolean) mnz(422302, Integer.valueOf(iArr2[0]))).booleanValue();
                int i13 = iArr2[0];
                iArr2[0] = (i13 & 1) + (i13 | 1);
                return Boolean.valueOf(zBooleanValue);
            case 6:
                int[] iArr3 = (int[]) objArr[0];
                int iIntValue4 = ((Integer) objArr[1]).intValue();
                int i14 = iArr3[0];
                int i15 = 0;
                int i16 = 1;
                int i17 = 0;
                while (i15 < iIntValue4) {
                    if (((Boolean) mnz(401702, Integer.valueOf((i14 & i15) + (i14 | i15)))).booleanValue()) {
                        i17 = (i17 & i16) + (i17 | i16);
                    }
                    int i18 = 1;
                    while (i18 != 0) {
                        int i19 = i15 ^ i18;
                        i18 = (i15 & i18) << 1;
                        i15 = i19;
                    }
                    i16 *= 2;
                }
                int i20 = iArr3[0];
                while (iIntValue4 != 0) {
                    int i21 = i20 ^ iIntValue4;
                    iIntValue4 = (i20 & iIntValue4) << 1;
                    i20 = i21;
                }
                iArr3[0] = i20;
                return Integer.valueOf(i17);
            case 7:
                int iIntValue5 = ((Integer) objArr[0]).intValue();
                if (this.bU.capacity() <= iIntValue5) {
                    return null;
                }
                int i22 = this.UU;
                byte[] bArr2 = (byte[]) mnz(484110, Integer.valueOf(i22 - iIntValue5), Integer.valueOf(i22));
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
                this.bU = byteBufferWrap;
                byteBufferWrap.position(bArr2.length);
                this.UU = bArr2.length;
                return null;
            case 8:
                return (byte[]) mnz(303859, 0);
            case 9:
                return (byte[]) mnz(489260, Integer.valueOf(((Integer) objArr[0]).intValue()), Integer.valueOf(this.UU));
            case 10:
                int iIntValue6 = ((Integer) objArr[0]).intValue();
                int iIntValue7 = ((Integer) objArr[1]).intValue();
                int i23 = iIntValue7 - iIntValue6;
                if (i23 >= 0 && iIntValue6 >= 0 && this.UU >= iIntValue7) {
                    byte[] bArr3 = new byte[i23];
                    if (i23 == 0) {
                        return bArr3;
                    }
                    System.arraycopy(this.bU.array(), iIntValue6, bArr3, 0, i23);
                    return bArr3;
                }
                Object[] objArr3 = {Integer.valueOf(iIntValue6), Integer.valueOf(iIntValue7), Integer.valueOf(this.UU)};
                int iUU2 = Xe.UU();
                short s3 = (short) ((iUU2 | (-14653)) & ((~iUU2) | (~(-14653))));
                int iUU3 = Xe.UU();
                short s4 = (short) (((~(-28168)) & iUU3) | ((~iUU3) & (-28168)));
                int[] iArr4 = new int["Ppt1\u0005t\u0003|{Q8{\u007f\u0003\u0006\fg\u000e\u0005\u0007\u001b`I\nRG\u000e\u0018\u000ft\u001b\u0012\u0014(mV\u0017_T\"\u001c& .#xa\"".length()];
                Xr xr2 = new Xr("Ppt1\u0005t\u0003|{Q8{\u007f\u0003\u0006\fg\u000e\u0005\u0007\u001b`I\nRG\u000e\u0018\u000ft\u001b\u0012\u0014(mV\u0017_T\"\u001c& .#xa\"");
                int i24 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s5 = s3;
                    int i25 = i24;
                    while (i25 != 0) {
                        int i26 = s5 ^ i25;
                        i25 = (s5 & i25) << 1;
                        s5 = i26 == true ? 1 : 0;
                    }
                    iArr4[i24] = abstractC0283bUUU2.kj((iBj2 - s5) - s4);
                    int i27 = 1;
                    while (i27 != 0) {
                        int i28 = i24 ^ i27;
                        i27 = (i24 & i27) << 1;
                        i24 = i28;
                    }
                }
                throw new IllegalArgumentException(String.format(new String(iArr4, 0, i24), objArr3));
            default:
                return null;
        }
    }

    public byte ZB(int i) throws IndexOutOfBoundsException {
        return ((Byte) tGz(437751, Integer.valueOf(i))).byteValue();
    }

    public Object mnz(int i, Object... objArr) {
        return tGz(i, objArr);
    }
}
