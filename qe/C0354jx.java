package qe;

import com.nimbusds.jose.jwk.JWKParameterNames;

/* renamed from: qe.jx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0354jx {
    public boolean KU;
    public boolean PU;
    public int UU;
    public boolean bU;
    public boolean gU;
    public boolean kU;
    public byte[] vU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, qe.jx] */
    /* JADX WARN: Type inference failed for: r1v104, types: [int] */
    private Object qTz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                byte[] bArr = this.vU;
                return Integer.valueOf((bArr == null || bArr.length < 2) ? 1005 : ((-1) - (((-1) - bArr[1]) | ((-1) - 255))) | ((bArr[0] & 255) << 8));
            case 2:
                byte[] bArr2 = this.vU;
                if (bArr2 == null || bArr2.length < 3) {
                    return null;
                }
                return (String) C0293cx.vBz(257514, bArr2, 2, Integer.valueOf(bArr2.length - 2));
            case 3:
                byte[] bArr3 = this.vU;
                return Integer.valueOf(bArr3 == null ? 0 : bArr3.length);
            case 4:
                byte[] bArr4 = this.vU;
                if (bArr4 == null) {
                    return null;
                }
                return (String) C0293cx.vBz(97863, bArr4);
            case 5:
                return Boolean.valueOf(this.vU != null);
            case 6:
                return Boolean.valueOf(this.UU == 2);
            case 7:
                return Boolean.valueOf(this.UU == 8);
            case 8:
                return Boolean.valueOf(this.UU == 0);
            case 9:
                int i2 = this.UU;
                return Boolean.valueOf(8 <= i2 && i2 <= 15);
            case 10:
                int i3 = this.UU;
                return Boolean.valueOf(1 <= i3 && i3 <= 7);
            case 11:
                return Boolean.valueOf(this.UU == 9);
            case 12:
                return Boolean.valueOf(this.UU == 10);
            case 13:
                return Boolean.valueOf(this.UU == 1);
            case 14:
                int iIntValue = ((Integer) objArr[0]).intValue();
                String str = (String) objArr[1];
                int i4 = iIntValue >> 8;
                byte[] bArr5 = {(byte) ((i4 + 255) - (i4 | 255)), (byte) ((-1) - (((-1) - iIntValue) | ((-1) - 255)))};
                if (str == null || str.length() == 0) {
                    return (C0354jx) mnz(139068, bArr5);
                }
                byte[] bArr6 = (byte[]) C0293cx.vBz(468656, str);
                int length = bArr6.length;
                byte[] bArr7 = new byte[(length & 2) + (length | 2)];
                System.arraycopy(bArr5, 0, bArr7, 0, 2);
                System.arraycopy(bArr6, 0, bArr7, 2, bArr6.length);
                return (C0354jx) mnz(437768, bArr7);
            case 15:
                this.bU = ((Boolean) objArr[0]).booleanValue();
                return this;
            case 16:
                this.UU = ((Integer) objArr[0]).intValue();
                return this;
            case 17:
                String str2 = (String) objArr[0];
                if (str2 != null && str2.length() != 0) {
                    return (C0354jx) mnz(386268, (byte[]) C0293cx.vBz(468656, str2));
                }
                return (C0354jx) mnz(97868, null);
            case 18:
                byte[] bArr8 = (byte[]) objArr[0];
                if (bArr8 != null && bArr8.length == 0) {
                    bArr8 = null;
                }
                this.vU = bArr8;
                return this;
            case 20:
                StringBuilder sb = (StringBuilder) objArr[0];
                if (((Boolean) qTz(396571, sb)).booleanValue()) {
                    return null;
                }
                int i5 = 0;
                while (true) {
                    byte[] bArr9 = this.vU;
                    if (i5 >= bArr9.length) {
                        if (bArr9.length == 0) {
                            return null;
                        }
                        int length2 = sb.length();
                        sb.setLength((length2 & (-1)) + (length2 | (-1)));
                        return null;
                    }
                    byte b = bArr9[i5];
                    Object[] objArr2 = {Integer.valueOf((b + 255) - (b | 255))};
                    short sUU = (short) (ZK.UU() ^ 9801);
                    int[] iArr = new int["!+,Q\u0018".length()];
                    Xr xr = new Xr("!+,Q\u0018");
                    int i6 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s = sUU;
                        int i7 = sUU;
                        while (i7 != 0) {
                            int i8 = s ^ i7;
                            i7 = (s & i7) << 1;
                            s = i8 == true ? 1 : 0;
                        }
                        int i9 = i6;
                        while (i9 != 0) {
                            int i10 = s ^ i9;
                            i9 = (s & i9) << 1;
                            s = i10 == true ? 1 : 0;
                        }
                        iArr[i6] = abstractC0283bUUU.kj((s & iBj) + (s | iBj));
                        i6++;
                    }
                    sb.append(String.format(new String(iArr, 0, i6), objArr2));
                    int i11 = 1;
                    while (i11 != 0) {
                        int i12 = i5 ^ i11;
                        i11 = (i5 & i11) << 1;
                        i5 = i12;
                    }
                }
            case 21:
                StringBuilder sb2 = (StringBuilder) objArr[0];
                int iUU = qd.UU();
                sb2.append(C0300eb.QU("z\u001e2I79.0\u0014", (short) ((iUU | (-31481)) & ((~iUU) | (~(-31481))))));
                boolean z = true;
                if (this.vU == null) {
                    int iUU2 = Xe.UU();
                    short s2 = (short) ((iUU2 | (-16231)) & ((~iUU2) | (~(-16231))));
                    int iUU3 = Xe.UU();
                    short s3 = (short) (((~(-23530)) & iUU3) | ((~iUU3) & (-23530)));
                    int[] iArr2 = new int["5;10".length()];
                    Xr xr2 = new Xr("5;10");
                    short s4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i13 = (s2 & s4) + (s2 | s4);
                        while (iBj2 != 0) {
                            int i14 = i13 ^ iBj2;
                            iBj2 = (i13 & iBj2) << 1;
                            i13 = i14;
                        }
                        iArr2[s4] = abstractC0283bUUU2.kj(i13 - s3);
                        int i15 = 1;
                        while (i15 != 0) {
                            int i16 = s4 ^ i15;
                            i15 = (s4 & i15) << 1;
                            s4 = i16 == true ? 1 : 0;
                        }
                    }
                    sb2.append(new String(iArr2, 0, s4));
                } else if (this.gU) {
                    int iUU4 = GZ.UU();
                    sb2.append(C0470xS.kU("$1047+:;..", (short) (((~20541) & iUU4) | ((~iUU4) & 20541))));
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 22:
                StringBuilder sb3 = (StringBuilder) objArr[0];
                if (((Boolean) qTz(396571, sb3)).booleanValue()) {
                    return null;
                }
                int iUU5 = Xe.UU();
                short s5 = (short) ((iUU5 | (-433)) & ((~iUU5) | (~(-433))));
                int iUU6 = Xe.UU();
                short s6 = (short) (((~(-29076)) & iUU6) | ((~iUU6) & (-29076)));
                int[] iArr3 = new int[JWKParameterNames.RSA_OTHER_PRIMES__FACTOR_CRT_COEFFICIENT.length()];
                Xr xr3 = new Xr(JWKParameterNames.RSA_OTHER_PRIMES__FACTOR_CRT_COEFFICIENT);
                short s7 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    int i17 = (s5 & s7) + (s5 | s7);
                    int i18 = (i17 & iBj3) + (i17 | iBj3);
                    iArr3[s7] = abstractC0283bUUU3.kj((i18 & s6) + (i18 | s6));
                    s7 = (s7 & 1) + (s7 | 1);
                }
                String str3 = new String(iArr3, 0, s7);
                sb3.append(str3);
                sb3.append((String) mnz(123604, new Object[0]));
                sb3.append(str3);
                return null;
            case 4856:
                StringBuilder sb4 = new StringBuilder();
                int iUU7 = qd.UU();
                short s8 = (short) (((~(-4911)) & iUU7) | ((~iUU7) & (-4911)));
                int[] iArr4 = new int["}\r\u000b|\u001a\u000f\u0018\u0013#u#\u0013 \u0019\\{\u007f\u0006u".length()];
                Xr xr4 = new Xr("}\r\u000b|\u001a\u000f\u0018\u0013#u#\u0013 \u0019\\{\u007f\u0006u");
                int i19 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    short s9 = s8;
                    int i20 = s8;
                    while (i20 != 0) {
                        int i21 = s9 ^ i20;
                        i20 = (s9 & i20) << 1;
                        s9 = i21 == true ? 1 : 0;
                    }
                    int i22 = i19;
                    while (i22 != 0) {
                        int i23 = s9 ^ i22;
                        i22 = (s9 & i22) << 1;
                        s9 = i23 == true ? 1 : 0;
                    }
                    iArr4[i19] = abstractC0283bUUU4.kj(iBj4 - s9);
                    i19 = (i19 & 1) + (i19 | 1);
                }
                StringBuilder sbAppend = sb4.append(new String(iArr4, 0, i19));
                boolean z2 = this.bU;
                String strJU = XW.jU("D", (short) (GZ.UU() ^ 14468), (short) (GZ.UU() ^ 29925));
                short sUU2 = (short) (C0333iU.UU() ^ 17086);
                int[] iArr5 = new int[JWKParameterNames.RSA_MODULUS.length()];
                Xr xr5 = new Xr(JWKParameterNames.RSA_MODULUS);
                short s10 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    iArr5[s10] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((sUU2 | s10) & ((~sUU2) | (~s10))));
                    int i24 = 1;
                    while (i24 != 0) {
                        int i25 = s10 ^ i24;
                        i24 = (s10 & i24) << 1;
                        s10 = i25 == true ? 1 : 0;
                    }
                }
                String str4 = new String(iArr5, 0, s10);
                StringBuilder sbAppend2 = sbAppend.append(z2 ? strJU : str4);
                short sUU3 = (short) (ZK.UU() ^ 28808);
                short sUU4 = (short) (ZK.UU() ^ 9101);
                int[] iArr6 = new int["\u0004~V\u0014E\u0006".length()];
                Xr xr6 = new Xr("\u0004~V\u0014E\u0006");
                int i26 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj5 = abstractC0283bUUU6.bj(iHm6);
                    int i27 = i26 * sUU4;
                    iArr6[i26] = abstractC0283bUUU6.kj(iBj5 - ((i27 | sUU3) & ((~i27) | (~sUU3))));
                    i26++;
                }
                StringBuilder sbAppend3 = sbAppend2.append(new String(iArr6, 0, i26)).append(this.gU ? strJU : str4);
                short sUU5 = (short) (Bf.UU() ^ (-5714));
                int iUU8 = Bf.UU();
                StringBuilder sbAppend4 = sbAppend3.append(C0368kv.BU("\u007f')-\n\u0016", sUU5, (short) (((~(-21655)) & iUU8) | ((~iUU8) & (-21655))))).append(this.KU ? strJU : str4);
                int iUU9 = C0333iU.UU();
                StringBuilder sbAppend5 = sbAppend4.append(QS.PU("(MMO+4", (short) ((iUU9 | 7404) & ((~iUU9) | (~7404)))));
                if (!this.PU) {
                    strJU = str4;
                }
                StringBuilder sbAppend6 = sbAppend5.append(strJU).append(Lq.xU("hR\u0004\u0019n\u0010vA", (short) (ZK.UU() ^ 23249))).append((String) C0293cx.vBz(108162, Integer.valueOf(this.UU))).append(LX.pU("G\u007f+?\u0006cE4", (short) (qd.UU() ^ (-31844)), (short) (qd.UU() ^ (-29882)))).append(((Integer) mnz(478953, new Object[0])).intValue());
                int i28 = this.UU;
                if (i28 == 1) {
                    qTz(432622, sbAppend6);
                } else if (i28 == 2) {
                    qTz(314170, sbAppend6);
                } else if (i28 == 8) {
                    short sUU6 = (short) (KK.UU() ^ (-13521));
                    int[] iArr7 = new int["G_\n\u000e\u0013\u0006d\u0012\b\nb".length()];
                    Xr xr7 = new Xr("G_\n\u000e\u0013\u0006d\u0012\b\nb");
                    short s11 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        iArr7[s11] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - ((sUU6 & s11) + (sUU6 | s11)));
                        int i29 = 1;
                        while (i29 != 0) {
                            int i30 = s11 ^ i29;
                            i29 = (s11 & i29) << 1;
                            s11 = i30 == true ? 1 : 0;
                        }
                    }
                    StringBuilder sbAppend7 = sbAppend6.append(new String(iArr7, 0, s11)).append(((Integer) mnz(360501, new Object[0])).intValue());
                    int iUU10 = C0333iU.UU();
                    short s12 = (short) ((iUU10 | 651) & ((~iUU10) | (~651)));
                    int iUU11 = C0333iU.UU();
                    sbAppend7.append(ServiceConnectionC0361kT.XU("4[ol\u007f||L", s12, (short) (((~9545) & iUU11) | ((~iUU11) & 9545))));
                    String str5 = (String) mnz(329602, new Object[0]);
                    if (str5 == null) {
                        int iUU12 = Bf.UU();
                        short s13 = (short) ((iUU12 | (-19415)) & ((~iUU12) | (~(-19415))));
                        int iUU13 = Bf.UU();
                        short s14 = (short) ((iUU13 | (-8593)) & ((~iUU13) | (~(-8593))));
                        int[] iArr8 = new int[")Yu\u001f".length()];
                        Xr xr8 = new Xr(")Yu\u001f");
                        short s15 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            int iBj6 = abstractC0283bUUU8.bj(iHm8);
                            int i31 = s15 * s14;
                            int i32 = ((~s13) & i31) | ((~i31) & s13);
                            while (iBj6 != 0) {
                                int i33 = i32 ^ iBj6;
                                iBj6 = (i32 & iBj6) << 1;
                                i32 = i33;
                            }
                            iArr8[s15] = abstractC0283bUUU8.kj(i32);
                            int i34 = 1;
                            while (i34 != 0) {
                                int i35 = s15 ^ i34;
                                i34 = (s15 & i34) << 1;
                                s15 = i35 == true ? 1 : 0;
                            }
                        }
                        sbAppend6.append(new String(iArr8, 0, s15));
                    } else {
                        int iUU14 = C0333iU.UU();
                        short s16 = (short) (((~5889) & iUU14) | ((~iUU14) & 5889));
                        int[] iArr9 = new int["Q".length()];
                        Xr xr9 = new Xr("Q");
                        short s17 = 0;
                        while (xr9.zm()) {
                            int iHm9 = xr9.hm();
                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                            iArr9[s17] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - (C0495yd.UU[s17 % C0495yd.UU.length] ^ ((s16 & s17) + (s16 | s17))));
                            int i36 = 1;
                            while (i36 != 0) {
                                int i37 = s17 ^ i36;
                                i36 = (s17 & i36) << 1;
                                s17 = i37 == true ? 1 : 0;
                            }
                        }
                        String str6 = new String(iArr9, 0, s17);
                        sbAppend6.append(str6).append(str5).append(str6);
                    }
                }
                int iUU15 = ZK.UU();
                short s18 = (short) ((iUU15 | 27159) & ((~iUU15) | (~27159)));
                int[] iArr10 = new int["g".length()];
                Xr xr10 = new Xr("g");
                short s19 = 0;
                while (xr10.zm()) {
                    int iHm10 = xr10.hm();
                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                    int iBj7 = abstractC0283bUUU10.bj(iHm10);
                    int i38 = s18 + s19;
                    while (iBj7 != 0) {
                        int i39 = i38 ^ iBj7;
                        iBj7 = (i38 & iBj7) << 1;
                        i38 = i39;
                    }
                    iArr10[s19] = abstractC0283bUUU10.kj(i38);
                    int i40 = 1;
                    while (i40 != 0) {
                        int i41 = s19 ^ i40;
                        i40 = (s19 & i40) << 1;
                        s19 = i41 == true ? 1 : 0;
                    }
                }
                return sbAppend6.append(new String(iArr10, 0, s19)).toString();
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return qTz(i, objArr);
    }

    public String toString() {
        return (String) qTz(226306, new Object[0]);
    }
}
