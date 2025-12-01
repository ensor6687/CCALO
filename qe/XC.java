package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class XC {
    public static final String[] UU;
    public static final String[] bU;
    public static final String[] kU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v133, types: [int] */
    /* JADX WARN: Type inference failed for: r0v185, types: [int] */
    static {
        String[] strArr = new String[10];
        short sUU = (short) (C0478xe.UU() ^ (-13159));
        int[] iArr = new int["\u0011\r\u001f\u000b".length()];
        Xr xr = new Xr("\u0011\r\u001f\u000b");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = sUU + s;
            while (iBj != 0) {
                int i2 = i ^ iBj;
                iBj = (i & iBj) << 1;
                i = i2;
            }
            iArr[s] = abstractC0283bUUU.kj(i);
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s ^ i3;
                i3 = (s & i3) << 1;
                s = i4 == true ? 1 : 0;
            }
        }
        int i5 = 0;
        strArr[0] = new String(iArr, 0, s);
        int iUU = C0333iU.UU();
        strArr[1] = C0317gZ.KU("95022>>", (short) ((iUU | 15960) & ((~iUU) | (~15960))));
        int iUU2 = KK.UU();
        short s2 = (short) ((iUU2 | (-27875)) & ((~iUU2) | (~(-27875))));
        int[] iArr2 = new int["wznu}u}\u0004".length()];
        Xr xr2 = new Xr("wznu}u}\u0004");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i6 = (s2 | s3) & ((~s2) | (~s3));
            while (iBj2 != 0) {
                int i7 = i6 ^ iBj2;
                iBj2 = (i6 & iBj2) << 1;
                i6 = i7;
            }
            iArr2[s3] = abstractC0283bUUU2.kj(i6);
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str = new String(iArr2, 0, s3);
        strArr[2] = str;
        int iUU3 = GZ.UU();
        short s4 = (short) (((~6555) & iUU3) | ((~iUU3) & 6555));
        int iUU4 = GZ.UU();
        short s5 = (short) (((~16893) & iUU4) | ((~iUU4) & 16893));
        int[] iArr3 = new int["'''1$$!\u0013\u000e\u0019".length()];
        Xr xr3 = new Xr("'''1$$!\u0013\u000e\u0019");
        int i8 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s6 = s4;
            int i9 = i8;
            while (i9 != 0) {
                int i10 = s6 ^ i9;
                i9 = (s6 & i9) << 1;
                s6 = i10 == true ? 1 : 0;
            }
            while (iBj3 != 0) {
                int i11 = s6 ^ iBj3;
                iBj3 = (s6 & iBj3) << 1;
                s6 = i11 == true ? 1 : 0;
            }
            iArr3[i8] = abstractC0283bUUU3.kj(s6 - s5);
            int i12 = 1;
            while (i12 != 0) {
                int i13 = i8 ^ i12;
                i12 = (i8 & i12) << 1;
                i8 = i13;
            }
        }
        strArr[3] = new String(iArr3, 0, i8);
        short sUU2 = (short) (KK.UU() ^ (-17619));
        int[] iArr4 = new int[";.>?5;5B".length()];
        Xr xr4 = new Xr(";.>?5;5B");
        int i14 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj4 = abstractC0283bUUU4.bj(iHm4);
            short s7 = sUU2;
            int i15 = sUU2;
            while (i15 != 0) {
                int i16 = s7 ^ i15;
                i15 = (s7 & i15) << 1;
                s7 = i16 == true ? 1 : 0;
            }
            int i17 = (s7 & sUU2) + (s7 | sUU2);
            int i18 = i14;
            while (i18 != 0) {
                int i19 = i17 ^ i18;
                i18 = (i17 & i18) << 1;
                i17 = i19;
            }
            iArr4[i14] = abstractC0283bUUU4.kj(iBj4 - i17);
            i14++;
        }
        strArr[4] = new String(iArr4, 0, i14);
        int iUU5 = KK.UU();
        short s8 = (short) (((~(-12935)) & iUU5) | ((~iUU5) & (-12935)));
        int iUU6 = KK.UU();
        strArr[5] = C0388nq.GU("swth~nokhcl]", s8, (short) (((~(-1327)) & iUU6) | ((~iUU6) & (-1327))));
        int iUU7 = ZK.UU();
        short s9 = (short) (((~28055) & iUU7) | ((~iUU7) & 28055));
        int[] iArr5 = new int["]W]W".length()];
        Xr xr5 = new Xr("]W]W");
        int i20 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj5 = abstractC0283bUUU5.bj(iHm5);
            short s10 = s9;
            int i21 = s9;
            while (i21 != 0) {
                int i22 = s10 ^ i21;
                i21 = (s10 & i21) << 1;
                s10 = i22 == true ? 1 : 0;
            }
            int i23 = i20;
            while (i23 != 0) {
                int i24 = s10 ^ i23;
                i23 = (s10 & i23) << 1;
                s10 = i24 == true ? 1 : 0;
            }
            iArr5[i20] = abstractC0283bUUU5.kj(iBj5 - s10);
            i20++;
        }
        strArr[6] = new String(iArr5, 0, i20);
        short sUU3 = (short) (Bf.UU() ^ (-10986));
        int iUU8 = Bf.UU();
        strArr[7] = XW.jU("U\u0003HK6[", sUU3, (short) (((~(-12980)) & iUU8) | ((~iUU8) & (-12980))));
        strArr[8] = uq.vU("YLNEMV[RZOI]K", (short) (C0478xe.UU() ^ (-29727)));
        int iUU9 = Bf.UU();
        short s11 = (short) (((~(-10388)) & iUU9) | ((~iUU9) & (-10388)));
        short sUU4 = (short) (Bf.UU() ^ (-8804));
        int[] iArr6 = new int["\u0002UY_Z]s&~+v<".length()];
        Xr xr6 = new Xr("\u0002UY_Z]s&~+v<");
        int i25 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[i25] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - ((i25 * sUU4) ^ s11));
            i25++;
        }
        strArr[9] = new String(iArr6, 0, i25);
        kU = strArr;
        bU = new String[64];
        UU = new String[256];
        int i26 = 0;
        while (true) {
            String[] strArr2 = UU;
            if (i26 >= strArr2.length) {
                break;
            }
            Object[] objArr = {Integer.toBinaryString(i26)};
            int iUU10 = Xe.UU();
            short s12 = (short) ((iUU10 | (-13708)) & ((~iUU10) | (~(-13708))));
            short sUU5 = (short) (Xe.UU() ^ (-7850));
            int[] iArr7 = new int["H\\\u0019".length()];
            Xr xr7 = new Xr("H\\\u0019");
            int i27 = 0;
            while (xr7.zm()) {
                int iHm7 = xr7.hm();
                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                iArr7[i27] = abstractC0283bUUU7.kj((abstractC0283bUUU7.bj(iHm7) - ((s12 & i27) + (s12 | i27))) - sUU5);
                i27++;
            }
            strArr2[i26] = String.format(new String(iArr7, 0, i27), objArr).replace(' ', '0');
            i26 = (i26 & 1) + (i26 | 1);
        }
        String[] strArr3 = bU;
        strArr3[0] = "";
        int iUU11 = C0478xe.UU();
        strArr3[1] = QS.PU("|\u0005y\u0014\u0007\u0007\u0004up{", (short) ((iUU11 | (-10381)) & ((~iUU11) | (~(-10381)))));
        int[] iArr8 = {1};
        int iUU12 = C0478xe.UU();
        short s13 = (short) ((iUU12 | (-1283)) & ((~iUU12) | (~(-1283))));
        int[] iArr9 = new int["j*=_r\u0016".length()];
        Xr xr8 = new Xr("j*=_r\u0016");
        int i28 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj6 = abstractC0283bUUU8.bj(iHm8);
            short s14 = C0495yd.UU[i28 % C0495yd.UU.length];
            short s15 = s13;
            int i29 = s13;
            while (i29 != 0) {
                int i30 = s15 ^ i29;
                i29 = (s15 & i29) << 1;
                s15 = i30 == true ? 1 : 0;
            }
            int i31 = (s15 & i28) + (s15 | i28);
            int i32 = ((~i31) & s14) | ((~s14) & i31);
            iArr9[i28] = abstractC0283bUUU8.kj((i32 & iBj6) + (i32 | iBj6));
            i28++;
        }
        strArr3[8] = new String(iArr9, 0, i28);
        int i33 = iArr8[0];
        int i34 = (i33 + 8) - (8 & i33);
        StringBuilder sbAppend = new StringBuilder().append(strArr3[i33]);
        short sUU6 = (short) (C0333iU.UU() ^ 1156);
        int iUU13 = C0333iU.UU();
        short s16 = (short) ((iUU13 | 32424) & ((~iUU13) | (~32424)));
        int[] iArr10 = new int["LFj\u001bYeA".length()];
        Xr xr9 = new Xr("LFj\u001bYeA");
        short s17 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj7 = abstractC0283bUUU9.bj(iHm9);
            short s18 = C0495yd.UU[s17 % C0495yd.UU.length];
            int i35 = (s17 * s16) + sUU6;
            iArr10[s17] = abstractC0283bUUU9.kj(iBj7 - ((s18 | i35) & ((~s18) | (~i35))));
            s17 = (s17 & 1) + (s17 | 1);
        }
        String str2 = new String(iArr10, 0, s17);
        strArr3[i34] = sbAppend.append(str2).toString();
        int iUU14 = Bf.UU();
        short s19 = (short) (((~(-22587)) & iUU14) | ((~iUU14) & (-22587)));
        int[] iArr11 = new int["KULhRPMQSac".length()];
        Xr xr10 = new Xr("KULhRPMQSac");
        int i36 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            iArr11[i36] = abstractC0283bUUU10.kj(abstractC0283bUUU10.bj(iHm10) - ((s19 & i36) + (s19 | i36)));
            i36++;
        }
        strArr3[4] = new String(iArr11, 0, i36);
        strArr3[32] = str;
        short sUU7 = (short) (qd.UU() ^ (-17725));
        int iUU15 = qd.UU();
        strArr3[36] = ServiceConnectionC0361kT.XU("\u0013\u001d\u00140\u001a\u0018\u0015\u0019\u001b)+U*-%,0(4:", sUU7, (short) (((~(-21077)) & iUU15) | ((~iUU15) & (-21077))));
        int[] iArr12 = {4, 32, 36};
        int i37 = 0;
        while (i37 < 3) {
            int i38 = iArr12[i37];
            int i39 = iArr8[0];
            String[] strArr4 = bU;
            int i40 = i39 | i38;
            strArr4[i40] = strArr4[i39] + '|' + strArr4[i38];
            strArr4[i40 | 8] = strArr4[i39] + '|' + strArr4[i38] + str2;
            int i41 = 1;
            while (i41 != 0) {
                int i42 = i37 ^ i41;
                i41 = (i37 & i41) << 1;
                i37 = i42;
            }
        }
        while (true) {
            String[] strArr5 = bU;
            if (i5 >= strArr5.length) {
                return;
            }
            if (strArr5[i5] == null) {
                strArr5[i5] = UU[i5];
            }
            i5 = (i5 & 1) + (i5 | 1);
        }
    }

    XC() {
    }

    public static Object mGz(int i, Object... objArr) {
        String str;
        String strGU;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                byte bByteValue = ((Byte) objArr[0]).byteValue();
                byte bByteValue2 = ((Byte) objArr[1]).byteValue();
                if (bByteValue2 == 0) {
                    return "";
                }
                if (bByteValue != 2 && bByteValue != 3) {
                    if (bByteValue == 4 || bByteValue == 6) {
                        if (bByteValue2 != 1) {
                            return UU[bByteValue2];
                        }
                        int iUU = Bf.UU();
                        return C0300eb.QU("\u0017\u001a#", (short) (((~(-27688)) & iUU) | ((~iUU) & (-27688))));
                    }
                    if (bByteValue != 7 && bByteValue != 8) {
                        String[] strArr = bU;
                        String str2 = bByteValue2 < strArr.length ? strArr[bByteValue2] : UU[bByteValue2];
                        if (bByteValue == 5 && (bByteValue2 + 4) - (4 | bByteValue2) != 0) {
                            int iUU2 = GZ.UU();
                            short s = (short) (((~9622) & iUU2) | ((~iUU2) & 9622));
                            int iUU3 = GZ.UU();
                            String strJU = TL.JU("I?84246", s, (short) (((~5769) & iUU3) | ((~iUU3) & 5769)));
                            short sUU = (short) (GZ.UU() ^ 23516);
                            int[] iArr = new int["\u000bJ:\b^*HU \f\u001c,".length()];
                            Xr xr = new Xr("\u000bJ:\b^*HU \f\u001c,");
                            int i2 = 0;
                            while (xr.zm()) {
                                int iHm = xr.hm();
                                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                int iBj = abstractC0283bUUU.bj(iHm);
                                short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
                                int i3 = (sUU & i2) + (sUU | i2);
                                iArr[i2] = abstractC0283bUUU.kj(iBj - (((~i3) & s2) | ((~s2) & i3)));
                                i2++;
                            }
                            return str2.replace(strJU, new String(iArr, 0, i2));
                        }
                        if (bByteValue != 0 || (bByteValue2 + 32) - (bByteValue2 | 32) == 0) {
                            return str2;
                        }
                        int iUU4 = C0478xe.UU();
                        short s3 = (short) ((iUU4 | (-22860)) & ((~iUU4) | (~(-22860))));
                        int[] iArr2 = new int["[\\RWYOY]".length()];
                        Xr xr2 = new Xr("[\\RWYOY]");
                        int i4 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            short s4 = s3;
                            int i5 = i4;
                            while (i5 != 0) {
                                int i6 = s4 ^ i5;
                                i5 = (s4 & i5) << 1;
                                s4 = i6 == true ? 1 : 0;
                            }
                            iArr2[i4] = abstractC0283bUUU2.kj((s4 & iBj2) + (s4 | iBj2));
                            int i7 = 1;
                            while (i7 != 0) {
                                int i8 = i4 ^ i7;
                                i7 = (i4 & i7) << 1;
                                i4 = i8;
                            }
                        }
                        String str3 = new String(iArr2, 0, i4);
                        short sUU2 = (short) (Xe.UU() ^ (-27312));
                        int[] iArr3 = new int["`khjk]jiZX".length()];
                        Xr xr3 = new Xr("`khjk]jiZX");
                        int i9 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj3 = abstractC0283bUUU3.bj(iHm3);
                            int i10 = sUU2 + sUU2;
                            int i11 = i9;
                            while (i11 != 0) {
                                int i12 = i10 ^ i11;
                                i11 = (i10 & i11) << 1;
                                i10 = i12;
                            }
                            while (iBj3 != 0) {
                                int i13 = i10 ^ iBj3;
                                iBj3 = (i10 & iBj3) << 1;
                                i10 = i13;
                            }
                            iArr3[i9] = abstractC0283bUUU3.kj(i10);
                            i9 = (i9 & 1) + (i9 | 1);
                        }
                        return str2.replace(str3, new String(iArr3, 0, i9));
                    }
                }
                return UU[bByteValue2];
            case 4:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                int iIntValue = ((Integer) objArr[1]).intValue();
                int iIntValue2 = ((Integer) objArr[2]).intValue();
                byte bByteValue3 = ((Byte) objArr[3]).byteValue();
                byte bByteValue4 = ((Byte) objArr[4]).byteValue();
                String[] strArr2 = kU;
                if (bByteValue3 < strArr2.length) {
                    str = strArr2[bByteValue3];
                } else {
                    Object[] objArr2 = {Byte.valueOf(bByteValue3)};
                    int iUU5 = Xe.UU();
                    short s5 = (short) (((~(-20599)) & iUU5) | ((~iUU5) & (-20599)));
                    int iUU6 = Xe.UU();
                    short s6 = (short) (((~(-20250)) & iUU6) | ((~iUU6) & (-20250)));
                    int[] iArr4 = new int["x@kuv<".length()];
                    Xr xr4 = new Xr("x@kuv<");
                    short s7 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj4 = abstractC0283bUUU4.bj(iHm4);
                        int i14 = (s5 & s7) + (s5 | s7);
                        iArr4[s7] = abstractC0283bUUU4.kj(((i14 & iBj4) + (i14 | iBj4)) - s6);
                        int i15 = 1;
                        while (i15 != 0) {
                            int i16 = s7 ^ i15;
                            i15 = (s7 & i15) << 1;
                            s7 = i16 == true ? 1 : 0;
                        }
                    }
                    str = String.format(new String(iArr4, 0, s7), objArr2);
                }
                String str4 = (String) mGz(499553, Byte.valueOf(bByteValue3), Byte.valueOf(bByteValue4));
                if (zBooleanValue) {
                    int iUU7 = KK.UU();
                    short s8 = (short) ((iUU7 | (-32749)) & ((~iUU7) | (~(-32749))));
                    int[] iArr5 = new int["}~".length()];
                    Xr xr5 = new Xr("}~");
                    int i17 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        int i18 = (s8 & s8) + (s8 | s8);
                        iArr5[i17] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (((i18 & s8) + (i18 | s8)) + i17));
                        i17 = (i17 & 1) + (i17 | 1);
                    }
                    strGU = new String(iArr5, 0, i17);
                } else {
                    int iUU8 = ZK.UU();
                    short s9 = (short) ((iUU8 | 19318) & ((~iUU8) | (~19318)));
                    int iUU9 = ZK.UU();
                    strGU = C0388nq.GU("FE", s9, (short) (((~16010) & iUU9) | ((~iUU9) & 16010)));
                }
                Object[] objArr3 = {strGU, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), str, str4};
                int iUU10 = C0478xe.UU();
                return String.format(C0470xS.bU("H\u0018EV MYb$LRc\u0014PV_dg)V\\,", (short) (((~(-26345)) & iUU10) | ((~iUU10) & (-26345)))), objArr3);
            default:
                return null;
        }
    }
}
