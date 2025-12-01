package qe;

import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.framed.ErrorCode;
import okhttp3.internal.framed.HeadersMode;
import okio.ByteString;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class YH implements InterfaceC0231Kc {
    public final KC UU;
    public final C0331iH bU;
    public final boolean gU;
    public final InterfaceC0353jw kU;

    public YH(InterfaceC0353jw interfaceC0353jw, int i, boolean z) {
        this.kU = interfaceC0353jw;
        this.gU = z;
        C0331iH c0331iH = new C0331iH(interfaceC0353jw);
        this.bU = c0331iH;
        this.UU = new KC(i, c0331iH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v338 */
    /* JADX WARN: Type inference failed for: r0v340 */
    /* JADX WARN: Type inference failed for: r0v353, types: [int] */
    /* JADX WARN: Type inference failed for: r0v540, types: [int] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r6v11, types: [qe.kc] */
    private Object SGz(int i, Object... objArr) throws IOException {
        boolean z;
        int iIntValue;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                short sShortValue = ((Short) objArr[1]).shortValue();
                byte bByteValue = ((Byte) objArr[2]).byteValue();
                int iIntValue3 = ((Integer) objArr[3]).intValue();
                C0331iH c0331iH = this.bU;
                c0331iH.bU = iIntValue2;
                c0331iH.kU = iIntValue2;
                this.bU.KU = sShortValue;
                this.bU.UU = bByteValue;
                this.bU.gU = iIntValue3;
                KC kc = this.UU;
                while (!kc.VU.VvU()) {
                    byte b = kc.VU.readByte();
                    int i2 = b & 255;
                    if (i2 == 128) {
                        int iUU = ZK.UU();
                        short s = (short) (((~8605) & iUU) | ((~iUU) & 8605));
                        int[] iArr = new int["4:13Go\u000e\u000fr\u0004".length()];
                        Xr xr = new Xr("4:13Go\u000e\u000fr\u0004");
                        int i3 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i4 = (s & s) + (s | s);
                            int i5 = s;
                            while (i5 != 0) {
                                int i6 = i4 ^ i5;
                                i5 = (i4 & i5) << 1;
                                i4 = i6;
                            }
                            iArr[i3] = abstractC0283bUUU.kj(iBj - (i4 + i3));
                            int i7 = 1;
                            while (i7 != 0) {
                                int i8 = i3 ^ i7;
                                i7 = (i3 & i7) << 1;
                                i3 = i8;
                            }
                        }
                        throw new IOException(new String(iArr, 0, i3));
                    }
                    if ((128 & b) == 128) {
                        int iHV = kc.hV(i2, 127);
                        int i9 = -1;
                        while (i9 != 0) {
                            int i10 = iHV ^ i9;
                            i9 = (iHV & i9) << 1;
                            iHV = i10;
                        }
                        if (!((Boolean) KC.Tpz(262655, kc, Integer.valueOf(iHV))).booleanValue()) {
                            int length = iHV - ((C0355kC[]) C0466xC.Yuz(278103, new Object[0])).length;
                            int i11 = kc.kU;
                            int i12 = (i11 & 1) + (i11 | 1);
                            int i13 = (i12 & length) + (i12 | length);
                            if (i13 >= 0) {
                                C0355kC[] c0355kCArr = kc.gU;
                                if (i13 <= c0355kCArr.length - 1) {
                                    kc.vU.add(c0355kCArr[i13]);
                                }
                            }
                            int iUU2 = KK.UU();
                            short s2 = (short) ((iUU2 | (-24136)) & ((~iUU2) | (~(-24136))));
                            int iUU3 = KK.UU();
                            throw new IOException(C0388nq.GU("$@;==Iu>B77IoC=<k7+;/,e", s2, (short) (((~(-4517)) & iUU3) | ((~iUU3) & (-4517)))) + (iHV + 1));
                        }
                        kc.vU.add(((C0355kC[]) C0466xC.Yuz(278103, new Object[0]))[iHV]);
                    } else if (i2 == 64) {
                        KC.Tpz(11, kc, -1, new C0355kC(C0466xC.gU(kc.QV()), kc.QV()));
                    } else if ((b + SignedBytes.MAX_POWER_OF_TWO) - (64 | b) == 64) {
                        int iHV2 = kc.hV(i2, 63);
                        KC.Tpz(11, kc, -1, new C0355kC((ByteString) KC.Tpz(10308, kc, Integer.valueOf((iHV2 & (-1)) + (iHV2 | (-1)))), kc.QV()));
                    } else if ((-1) - (((-1) - b) | ((-1) - 32)) == 32) {
                        int iHV3 = kc.hV(i2, 31);
                        kc.PU = iHV3;
                        if (iHV3 < 0 || iHV3 > kc.KU) {
                            int iUU4 = C0478xe.UU();
                            short s3 = (short) (((~(-24772)) & iUU4) | ((~iUU4) & (-24772)));
                            short sUU = (short) (C0478xe.UU() ^ (-474));
                            int[] iArr2 = new int["k\u0010\u0017\u0001\u000b\u0007\u0001;~\u0013\u0007x\u0004~w3\u0007rr{s-\u007ft\u0005n(|viewg!".length()];
                            Xr xr2 = new Xr("k\u0010\u0017\u0001\u000b\u0007\u0001;~\u0013\u0007x\u0004~w3\u0007rr{s-\u007ft\u0005n(|viewg!");
                            short s4 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                iArr2[s4] = abstractC0283bUUU2.kj((((s3 & s4) + (s3 | s4)) + abstractC0283bUUU2.bj(iHm2)) - sUU);
                                int i14 = 1;
                                while (i14 != 0) {
                                    int i15 = s4 ^ i14;
                                    i14 = (s4 & i14) << 1;
                                    s4 = i15 == true ? 1 : 0;
                                }
                            }
                            throw new IOException(new String(iArr2, 0, s4) + kc.PU);
                        }
                        KC.Tpz(226606, kc);
                    } else if (i2 == 16 || i2 == 0) {
                        kc.vU.add(new C0355kC(C0466xC.gU(kc.QV()), kc.QV()));
                    } else {
                        int iHV4 = kc.hV(i2, 15);
                        int i16 = -1;
                        while (i16 != 0) {
                            int i17 = iHV4 ^ i16;
                            i16 = (iHV4 & i16) << 1;
                            iHV4 = i17;
                        }
                        kc.vU.add(new C0355kC((ByteString) KC.Tpz(10308, kc, Integer.valueOf(iHV4)), kc.QV()));
                    }
                }
                KC kc2 = this.UU;
                ArrayList arrayList = new ArrayList(kc2.vU);
                kc2.vU.clear();
                return arrayList;
            case 3:
                InterfaceC0364kc interfaceC0364kc = (InterfaceC0364kc) objArr[0];
                int iIntValue4 = ((Integer) objArr[1]).intValue();
                int i18 = this.kU.readInt();
                interfaceC0364kc.mnz(217080, Integer.valueOf(iIntValue4), Integer.valueOf(i18 & Integer.MAX_VALUE), Integer.valueOf((this.kU.readByte() & 255) + 1), Boolean.valueOf((-1) - (((-1) - Integer.MIN_VALUE) | ((-1) - i18)) != 0));
                return null;
            case 4:
                ?? r6 = (InterfaceC0364kc) objArr[0];
                int iIntValue5 = ((Integer) objArr[1]).intValue();
                byte bByteValue2 = ((Byte) objArr[2]).byteValue();
                if (((Integer) objArr[3]).intValue() != 0) {
                    int iUU5 = KK.UU();
                    short s5 = (short) (((~(-4325)) & iUU5) | ((~iUU5) & (-4325)));
                    int[] iArr3 = new int["'+!\u0015.!\u0012 \u001f\u0013\u0017\u000f\u001ae885'\"-\b\"\\\\wYh".length()];
                    Xr xr3 = new Xr("'+!\u0015.!\u0012 \u001f\u0013\u0017\u000f\u001ae885'\"-\b\"\\\\wYh");
                    int i19 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        int i20 = (s5 & s5) + (s5 | s5);
                        int i21 = (i20 & s5) + (i20 | s5) + i19;
                        iArr3[i19] = abstractC0283bUUU3.kj((i21 & iBj2) + (i21 | iBj2));
                        i19 = (i19 & 1) + (i19 | 1);
                    }
                    throw C0302ew.PU(new String(iArr3, 0, i19), new Object[0]);
                }
                if ((bByteValue2 + 1) - (bByteValue2 | 1) != 0) {
                    if (iIntValue5 == 0) {
                        r6.mnz(23683, new Object[0]);
                        return null;
                    }
                    int iUU6 = GZ.UU();
                    short s6 = (short) (((~6267) & iUU6) | ((~iUU6) & 6267));
                    int[] iArr4 = new int["p}mzs\u000f\u0004z\rx\u0014z\t\n\b\fZ\u001d )^&3#0)d9/7>6/k/3n5>BGMu".length()];
                    Xr xr4 = new Xr("p}mzs\u000f\u0004z\rx\u0014z\t\n\b\fZ\u001d )^&3#0)d9/7>6/k/3n5>BGMu");
                    int i22 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        iArr4[i22] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((s6 & s6) + (s6 | s6)) + i22));
                        i22 = (i22 & 1) + (i22 | 1);
                    }
                    throw C0302ew.PU(new String(iArr4, 0, i22), new Object[0]);
                }
                if (iIntValue5 % 6 != 0) {
                    Object[] objArr2 = {Integer.valueOf(iIntValue5)};
                    short sUU2 = (short) (Bf.UU() ^ (-7247));
                    short sUU3 = (short) (Bf.UU() ^ (-32176));
                    int[] iArr5 = new int["\u0018\u001e\u0016\f'\u001c\u000f\u001f \u0016\u001c\u0016#p>8B<J?w}~z\u0012|~\u001c\u007f\u0011\u001c\u0003\tX".length()];
                    Xr xr5 = new Xr("\u0018\u001e\u0016\f'\u001c\u000f\u001f \u0016\u001c\u0016#p>8B<J?w}~z\u0012|~\u001c\u007f\u0011\u001c\u0003\tX");
                    int i23 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        int iBj3 = abstractC0283bUUU5.bj(iHm5);
                        short s7 = sUU2;
                        int i24 = i23;
                        while (i24 != 0) {
                            int i25 = s7 ^ i24;
                            i24 = (s7 & i24) << 1;
                            s7 = i25 == true ? 1 : 0;
                        }
                        iArr5[i23] = abstractC0283bUUU5.kj((iBj3 - s7) - sUU3);
                        int i26 = 1;
                        while (i26 != 0) {
                            int i27 = i23 ^ i26;
                            i26 = (i23 & i26) << 1;
                            i23 = i27;
                        }
                    }
                    throw C0302ew.PU(new String(iArr5, 0, i23), objArr2);
                }
                C0305fN c0305fN = new C0305fN();
                for (int i28 = 0; i28 < iIntValue5; i28 = (i28 & 6) + (i28 | 6)) {
                    short s8 = this.kU.readShort();
                    int i29 = this.kU.readInt();
                    if (s8 == 2) {
                        if (i29 != 0 && i29 != 1) {
                            int iUU7 = GZ.UU();
                            throw C0302ew.PU(LK.qU("\u0013\"/JUWs\u0007*\u001d<P_nN\u0016\u001a5FQfm\n,\"9<Rns %<FM:Kuh\u000f\u000fl\u007fCe", (short) (((~31337) & iUU7) | ((~iUU7) & 31337)), (short) (GZ.UU() ^ 1596)), new Object[0]);
                        }
                    } else if (s8 == 3) {
                        s8 = 4;
                    } else if (s8 != 4) {
                        if (s8 == 5 && (i29 < 16384 || i29 > 16777215)) {
                            Object[] objArr3 = {Integer.valueOf(i29)};
                            int iUU8 = KK.UU();
                            short s9 = (short) ((iUU8 | (-5721)) & ((~iUU8) | (~(-5721))));
                            short sUU4 = (short) (KK.UU() ^ (-13440));
                            int[] iArr6 = new int["\u0001soS@J\"}c\f}\\-0\u001c%P4T-V$Qt:K{\u0006rJZ\u0015*Y\u0018\u000bu7\u0002vP ".length()];
                            Xr xr6 = new Xr("\u0001soS@J\"}c\f}\\-0\u001c%P4T-V$Qt:K{\u0006rJZ\u0015*Y\u0018\u000bu7\u0002vP ");
                            short s10 = 0;
                            while (xr6.zm()) {
                                int iHm6 = xr6.hm();
                                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                int iBj4 = abstractC0283bUUU6.bj(iHm6);
                                short s11 = C0495yd.UU[s10 % C0495yd.UU.length];
                                short s12 = s9;
                                int i30 = s9;
                                while (i30 != 0) {
                                    int i31 = s12 ^ i30;
                                    i30 = (s12 & i30) << 1;
                                    s12 = i31 == true ? 1 : 0;
                                }
                                int i32 = s10 * sUU4;
                                while (i32 != 0) {
                                    int i33 = s12 ^ i32;
                                    i32 = (s12 & i32) << 1;
                                    s12 = i33 == true ? 1 : 0;
                                }
                                iArr6[s10] = abstractC0283bUUU6.kj((((~s12) & s11) | ((~s11) & s12)) + iBj4);
                                int i34 = 1;
                                while (i34 != 0) {
                                    int i35 = s10 ^ i34;
                                    i34 = (s10 & i34) << 1;
                                    s10 = i35 == true ? 1 : 0;
                                }
                            }
                            throw C0302ew.PU(new String(iArr6, 0, s10), objArr3);
                        }
                    } else {
                        if (i29 < 0) {
                            short sUU5 = (short) (ZK.UU() ^ 2124);
                            int[] iArr7 = new int["rsswuhws\nn~}}\u007fP\u0003w\u0006\t|\u0005|\f\u0017\u0004\b\u0006\u0010\b~\r\u001fYJRGU\\gZScQ+L-BmEB4@6F".length()];
                            Xr xr7 = new Xr("rsswuhws\nn~}}\u007fP\u0003w\u0006\t|\u0005|\f\u0017\u0004\b\u0006\u0010\b~\r\u001fYJRGU\\gZScQ+L-BmEB4@6F");
                            int i36 = 0;
                            while (xr7.zm()) {
                                int iHm7 = xr7.hm();
                                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                iArr7[i36] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - (sUU5 ^ i36));
                                i36++;
                            }
                            throw C0302ew.PU(new String(iArr7, 0, i36), new Object[0]);
                        }
                        s8 = 7;
                    }
                }
                r6.mnz(443335, false, c0305fN);
                if (((Integer) c0305fN.mnz(386257, new Object[0])).intValue() < 0) {
                    return null;
                }
                KC kc3 = this.UU;
                int iIntValue6 = ((Integer) c0305fN.mnz(87557, new Object[0])).intValue();
                kc3.KU = iIntValue6;
                kc3.PU = iIntValue6;
                KC.Tpz(226606, kc3);
                return null;
            case 406:
                if (this.gU) {
                    return null;
                }
                ByteString byteStringZcU = this.kU.zcU(((ByteString) C0302ew.VRz(329603, new Object[0])).size());
                if (C0302ew.iU.isLoggable(Level.FINE)) {
                    Logger logger = C0302ew.iU;
                    Object[] objArr4 = {byteStringZcU.hex()};
                    int iUU9 = C0478xe.UU();
                    short s13 = (short) ((iUU9 | (-18814)) & ((~iUU9) | (~(-18814))));
                    int iUU10 = C0478xe.UU();
                    logger.fine(String.format(C0368kv.BU("56\u001b?LLMEDVLSS&,{", s13, (short) ((iUU10 | (-612)) & ((~iUU10) | (~(-612))))), objArr4));
                }
                if (C0302ew.Ue.equals(byteStringZcU)) {
                    return null;
                }
                Object[] objArr5 = {byteStringZcU.utf8()};
                short sUU6 = (short) (GZ.UU() ^ 27195);
                int[] iArr8 = new int["1cZNK[KI\u0004D\u0002DOMLB?OCHFv>:577Co1CAkB+<gk9".length()];
                Xr xr8 = new Xr("1cZNK[KI\u0004D\u0002DOMLB?OCHFv>:577Co1CAkB+<gk9");
                int i37 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int iBj5 = abstractC0283bUUU8.bj(iHm8);
                    int i38 = (sUU6 & sUU6) + (sUU6 | sUU6);
                    int i39 = sUU6;
                    while (i39 != 0) {
                        int i40 = i38 ^ i39;
                        i39 = (i38 & i39) << 1;
                        i38 = i40;
                    }
                    iArr8[i37] = abstractC0283bUUU8.kj(i38 + i37 + iBj5);
                    int i41 = 1;
                    while (i41 != 0) {
                        int i42 = i37 ^ i41;
                        i41 = (i37 & i41) << 1;
                        i37 = i42;
                    }
                }
                throw C0302ew.KU(new String(iArr8, 0, i37), objArr5);
            case 434:
                InterfaceC0364kc interfaceC0364kc2 = (InterfaceC0364kc) objArr[0];
                try {
                    this.kU.icU(9L);
                    iIntValue = ((Integer) C0302ew.VRz(154506, this.kU)).intValue();
                } catch (IOException unused) {
                    z = false;
                }
                if (iIntValue < 0 || iIntValue > 16384) {
                    Object[] objArr6 = {Integer.valueOf(iIntValue)};
                    short sUU7 = (short) (GZ.UU() ^ 20761);
                    int[] iArr9 = new int["4w\u0015=\u001e|`\u0017~i\u0006\naW\t&:*g\"".length()];
                    Xr xr9 = new Xr("4w\u0015=\u001e|`\u0017~i\u0006\naW\t&:*g\"");
                    int i43 = 0;
                    while (xr9.zm()) {
                        int iHm9 = xr9.hm();
                        AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                        int iBj6 = abstractC0283bUUU9.bj(iHm9);
                        short s14 = C0495yd.UU[i43 % C0495yd.UU.length];
                        int i44 = (sUU7 & sUU7) + (sUU7 | sUU7);
                        int i45 = i43;
                        while (i45 != 0) {
                            int i46 = i44 ^ i45;
                            i45 = (i44 & i45) << 1;
                            i44 = i46;
                        }
                        iArr9[i43] = abstractC0283bUUU9.kj(((s14 | i44) & ((~s14) | (~i44))) + iBj6);
                        int i47 = 1;
                        while (i47 != 0) {
                            int i48 = i43 ^ i47;
                            i47 = (i43 & i47) << 1;
                            i43 = i48;
                        }
                    }
                    throw C0302ew.KU(new String(iArr9, 0, i43), objArr6);
                }
                byte b2 = this.kU.readByte();
                byte b3 = (byte) ((b2 + 255) - (b2 | 255));
                byte b4 = (byte) ((-1) - (((-1) - this.kU.readByte()) | ((-1) - 255)));
                int i49 = this.kU.readInt() & Integer.MAX_VALUE;
                z = true;
                if (C0302ew.iU.isLoggable(Level.FINE)) {
                    C0302ew.iU.fine((String) XC.mGz(128754, true, Integer.valueOf(i49), Integer.valueOf(iIntValue), Byte.valueOf(b3), Byte.valueOf(b4)));
                }
                switch (b3) {
                    case 0:
                        short s15 = 0;
                        boolean z2 = (1 & b4) != 0;
                        if ((32 & b4) != 0) {
                            short sUU8 = (short) (Xe.UU() ^ (-30835));
                            int iUU11 = Xe.UU();
                            short s16 = (short) ((iUU11 | (-15531)) & ((~iUU11) | (~(-15531))));
                            int[] iArr10 = new int["\u0007oK7}\u0011C,FJ\u0003*&\f#(\u0011\u0006bC*u\\ASp\u000bG\u000b\u001cIL_82AOD&13\bv]\u001dAaXkn&JL2S\u0001D?\u000bfE\u0019".length()];
                            Xr xr10 = new Xr("\u0007oK7}\u0011C,FJ\u0003*&\f#(\u0011\u0006bC*u\\ASp\u000bG\u000b\u001cIL_82AOD&13\bv]\u001dAaXkn&JL2S\u0001D?\u000bfE\u0019");
                            short s17 = 0;
                            while (xr10.zm()) {
                                int iHm10 = xr10.hm();
                                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                                int iBj7 = abstractC0283bUUU10.bj(iHm10);
                                int i50 = (s17 * s16) ^ sUU8;
                                while (iBj7 != 0) {
                                    int i51 = i50 ^ iBj7;
                                    iBj7 = (i50 & iBj7) << 1;
                                    i50 = i51;
                                }
                                iArr10[s17] = abstractC0283bUUU10.kj(i50);
                                s17 = (s17 & 1) + (s17 | 1);
                            }
                            throw C0302ew.PU(new String(iArr10, 0, s17), new Object[0]);
                        }
                        if ((-1) - (((-1) - b4) | ((-1) - 8)) != 0) {
                            byte b5 = this.kU.readByte();
                            s15 = (short) ((b5 + 255) - (b5 | 255));
                        }
                        interfaceC0364kc2.fvU(z2, i49, this.kU, ((Integer) C0302ew.VRz(56657, Integer.valueOf(iIntValue), Byte.valueOf(b4), Short.valueOf(s15))).intValue());
                        this.kU.rCU(s15);
                        break;
                    case 1:
                        short s18 = 0;
                        if (i49 == 0) {
                            int iUU12 = C0333iU.UU();
                            throw C0302ew.PU(C0470xS.bU("\u0015\u0018\u0016\u001c\u0018\r\u001a\u0018,\u0013!\" $\rs)/'\u001d8\" \u001d!#13\u0001UWVJGT1M\n()\r\u001e", (short) ((iUU12 | 19396) & ((~iUU12) | (~19396)))), new Object[0]);
                        }
                        boolean z3 = (b4 + 1) - (1 | b4) != 0;
                        if ((-1) - (((-1) - b4) | ((-1) - 8)) != 0) {
                            byte b6 = this.kU.readByte();
                            s18 = (short) ((b6 + 255) - (b6 | 255));
                        }
                        if ((b4 + 32) - (32 | b4) != 0) {
                            bU(interfaceC0364kc2, i49);
                            int i52 = -5;
                            while (i52 != 0) {
                                int i53 = iIntValue ^ i52;
                                i52 = (iIntValue & i52) << 1;
                                iIntValue = i53;
                            }
                        }
                        interfaceC0364kc2.uvU(false, z3, i49, -1, UU(((Integer) C0302ew.VRz(56657, Integer.valueOf(iIntValue), Byte.valueOf(b4), Short.valueOf(s18))).intValue(), s18, b4, i49), HeadersMode.HTTP_20_HEADERS);
                        break;
                    case 2:
                        if (iIntValue != 5) {
                            Object[] objArr7 = {Integer.valueOf(iIntValue)};
                            int iUU13 = C0478xe.UU();
                            short s19 = (short) (((~(-19338)) & iUU13) | ((~iUU13) & (-19338)));
                            int[] iArr11 = new int[",2* ;-0(/3+7=\u0005RLVP^S&\r\u0013S\u0010\u0012/\u0013)".length()];
                            Xr xr11 = new Xr(",2* ;-0(/3+7=\u0005RLVP^S&\r\u0013S\u0010\u0012/\u0013)");
                            int i54 = 0;
                            while (xr11.zm()) {
                                int iHm11 = xr11.hm();
                                AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                                int iBj8 = abstractC0283bUUU11.bj(iHm11);
                                short s20 = s19;
                                int i55 = i54;
                                while (i55 != 0) {
                                    int i56 = s20 ^ i55;
                                    i55 = (s20 & i55) << 1;
                                    s20 = i56 == true ? 1 : 0;
                                }
                                iArr11[i54] = abstractC0283bUUU11.kj(iBj8 - s20);
                                i54 = (i54 & 1) + (i54 | 1);
                            }
                            throw C0302ew.PU(new String(iArr11, 0, i54), objArr7);
                        }
                        if (i49 == 0) {
                            Object[] objArr8 = new Object[0];
                            short sUU9 = (short) (Bf.UU() ^ (-26423));
                            int iUU14 = Bf.UU();
                            short s21 = (short) (((~(-21516)) & iUU14) | ((~iUU14) & (-21516)));
                            int[] iArr12 = new int["_T=&%107\u0005uNvj\u0016O\u001eM\u001dE\u0011J+,p4qB".length()];
                            Xr xr12 = new Xr("_T=&%107\u0005uNvj\u0016O\u001eM\u001dE\u0011J+,p4qB");
                            short s22 = 0;
                            while (xr12.zm()) {
                                int iHm12 = xr12.hm();
                                AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                                iArr12[s22] = abstractC0283bUUU12.kj(abstractC0283bUUU12.bj(iHm12) - (C0495yd.UU[s22 % C0495yd.UU.length] ^ ((s22 * s21) + sUU9)));
                                int i57 = 1;
                                while (i57 != 0) {
                                    int i58 = s22 ^ i57;
                                    i57 = (s22 & i57) << 1;
                                    s22 = i58 == true ? 1 : 0;
                                }
                            }
                            throw C0302ew.PU(new String(iArr12, 0, s22), objArr8);
                        }
                        bU(interfaceC0364kc2, i49);
                        break;
                    case 3:
                        if (iIntValue != 4) {
                            Object[] objArr9 = {Integer.valueOf(iIntValue)};
                            int iUU15 = KK.UU();
                            short s23 = (short) (((~(-15742)) & iUU15) | ((~iUU15) & (-15742)));
                            int iUU16 = KK.UU();
                            short s24 = (short) ((iUU16 | (-14370)) & ((~iUU16) | (~(-14370))));
                            int[] iArr13 = new int["$(\u001e\u0012+\u001d\u001d\u001d'\u001a\u001a\u0017\t\u0004\u000f`,$,$0#sX\\\u001bUUpRe".length()];
                            Xr xr13 = new Xr("$(\u001e\u0012+\u001d\u001d\u001d'\u001a\u001a\u0017\t\u0004\u000f`,$,$0#sX\\\u001bUUpRe");
                            short s25 = 0;
                            while (xr13.zm()) {
                                int iHm13 = xr13.hm();
                                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                                int iBj9 = abstractC0283bUUU13.bj(iHm13);
                                int i59 = s23 + s25;
                                int i60 = (i59 & iBj9) + (i59 | iBj9);
                                int i61 = s24;
                                while (i61 != 0) {
                                    int i62 = i60 ^ i61;
                                    i61 = (i60 & i61) << 1;
                                    i60 = i62;
                                }
                                iArr13[s25] = abstractC0283bUUU13.kj(i60);
                                int i63 = 1;
                                while (i63 != 0) {
                                    int i64 = s25 ^ i63;
                                    i63 = (s25 & i63) << 1;
                                    s25 = i64 == true ? 1 : 0;
                                }
                            }
                            throw C0302ew.PU(new String(iArr13, 0, s25), objArr9);
                        }
                        if (i49 == 0) {
                            Object[] objArr10 = new Object[0];
                            short sUU10 = (short) (C0333iU.UU() ^ 11408);
                            int[] iArr14 = new int["ntlb}qsu\u0002vxwkhuI\u001e \u001f\u0013\u0010\u001dy\u0016RpqUf".length()];
                            Xr xr14 = new Xr("ntlb}qsu\u0002vxwkhuI\u001e \u001f\u0013\u0010\u001dy\u0016RpqUf");
                            int i65 = 0;
                            while (xr14.zm()) {
                                int iHm14 = xr14.hm();
                                AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                                iArr14[i65] = abstractC0283bUUU14.kj(abstractC0283bUUU14.bj(iHm14) - ((((sUU10 & sUU10) + (sUU10 | sUU10)) + sUU10) + i65));
                                int i66 = 1;
                                while (i66 != 0) {
                                    int i67 = i65 ^ i66;
                                    i66 = (i65 & i66) << 1;
                                    i65 = i67;
                                }
                            }
                            throw C0302ew.PU(new String(iArr14, 0, i65), objArr10);
                        }
                        int i68 = this.kU.readInt();
                        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i68);
                        if (errorCodeFromHttp2 == null) {
                            Object[] objArr11 = {Integer.valueOf(i68)};
                            short sUU11 = (short) (qd.UU() ^ (-20030));
                            int iUU17 = qd.UU();
                            short s26 = (short) ((iUU17 | (-31104)) & ((~iUU17) | (~(-31104))));
                            int[] iArr15 = new int["hlbVoaaak^^[MHS%yqgypdaqa_\u001a^jieg\u0014VaUU)\u000e\u0012P".length()];
                            Xr xr15 = new Xr("hlbVoaaak^^[MHS%yqgypdaqa_\u001a^jieg\u0014VaUU)\u000e\u0012P");
                            int i69 = 0;
                            while (xr15.zm()) {
                                int iHm15 = xr15.hm();
                                AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                                int iBj10 = abstractC0283bUUU15.bj(iHm15);
                                short s27 = sUU11;
                                int i70 = i69;
                                while (i70 != 0) {
                                    int i71 = s27 ^ i70;
                                    i70 = (s27 & i70) << 1;
                                    s27 = i71 == true ? 1 : 0;
                                }
                                while (iBj10 != 0) {
                                    int i72 = s27 ^ iBj10;
                                    iBj10 = (s27 & iBj10) << 1;
                                    s27 = i72 == true ? 1 : 0;
                                }
                                iArr15[i69] = abstractC0283bUUU15.kj(s27 - s26);
                                i69++;
                            }
                            throw C0302ew.PU(new String(iArr15, 0, i69), objArr11);
                        }
                        interfaceC0364kc2.YcU(i49, errorCodeFromHttp2);
                        break;
                    case 4:
                        xU(interfaceC0364kc2, iIntValue, b4, i49);
                        break;
                    case 5:
                        short s28 = 0;
                        if (i49 == 0) {
                            short sUU12 = (short) (ZK.UU() ^ 8139);
                            int iUU18 = ZK.UU();
                            throw C0302ew.PU(ServiceConnectionC0361kT.XU("\u0017\u001a\u0018\u001e\u001a\u000f\u001c\u001a.\u0015#$\"&\u000fu+1)\u001f:,21'?1421.9,\b\\^]QN[8T\u0011/0\u0014%", sUU12, (short) (((~7304) & iUU18) | ((~iUU18) & 7304))), new Object[0]);
                        }
                        if ((-1) - (((-1) - b4) | ((-1) - 8)) != 0) {
                            byte b7 = this.kU.readByte();
                            s28 = (short) ((b7 + 255) - (b7 | 255));
                        }
                        int i73 = this.kU.readInt();
                        int i74 = (i73 + Integer.MAX_VALUE) - (i73 | Integer.MAX_VALUE);
                        int i75 = -4;
                        while (i75 != 0) {
                            int i76 = iIntValue ^ i75;
                            i75 = (iIntValue & i75) << 1;
                            iIntValue = i76;
                        }
                        interfaceC0364kc2.VcU(i49, i74, UU(((Integer) C0302ew.VRz(56657, Integer.valueOf(iIntValue), Byte.valueOf(b4), Short.valueOf(s28))).intValue(), s28, b4, i49));
                        break;
                    case 6:
                        if (iIntValue != 8) {
                            Object[] objArr12 = {Integer.valueOf(iIntValue)};
                            short sUU13 = (short) (KK.UU() ^ (-18741));
                            int[] iArr16 = new int["\b\f\u0002u\u000f~vzrJ\u0016\u000e\u0016\u000e\u001a\rCC^@WX=A\u000f".length()];
                            Xr xr16 = new Xr("\b\f\u0002u\u000f~vzrJ\u0016\u000e\u0016\u000e\u001a\rCC^@WX=A\u000f");
                            short s29 = 0;
                            while (xr16.zm()) {
                                int iHm16 = xr16.hm();
                                AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                                int iBj11 = abstractC0283bUUU16.bj(iHm16);
                                int i77 = sUU13 + s29;
                                iArr16[s29] = abstractC0283bUUU16.kj((i77 & iBj11) + (i77 | iBj11));
                                int i78 = 1;
                                while (i78 != 0) {
                                    int i79 = s29 ^ i78;
                                    i78 = (s29 & i78) << 1;
                                    s29 = i79 == true ? 1 : 0;
                                }
                            }
                            throw C0302ew.PU(new String(iArr16, 0, s29), objArr12);
                        }
                        if (i49 != 0) {
                            throw C0302ew.PU(C0520zr.VU(">\u000fQ=.Yd(I\u0019d-{zP=ortk@mY", (short) (GZ.UU() ^ 30798)), new Object[0]);
                        }
                        interfaceC0364kc2.vcU((b4 & 1) != 0, this.kU.readInt(), this.kU.readInt());
                        break;
                    case 7:
                        if (iIntValue < 8) {
                            Object[] objArr13 = {Integer.valueOf(iIntValue)};
                            int iUU19 = qd.UU();
                            short s30 = (short) ((iUU19 | (-18587)) & ((~iUU19) | (~(-18587))));
                            short sUU14 = (short) (qd.UU() ^ (-14010));
                            int[] iArr17 = new int["?zKH99\u000f9U\u0017IX?qCR'9IK\u0007y\u0004CPy".length()];
                            Xr xr17 = new Xr("?zKH99\u000f9U\u0017IX?qCR'9IK\u0007y\u0004CPy");
                            short s31 = 0;
                            while (xr17.zm()) {
                                int iHm17 = xr17.hm();
                                AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                                iArr17[s31] = abstractC0283bUUU17.kj(abstractC0283bUUU17.bj(iHm17) - ((s31 * sUU14) ^ s30));
                                int i80 = 1;
                                while (i80 != 0) {
                                    int i81 = s31 ^ i80;
                                    i80 = (s31 & i80) << 1;
                                    s31 = i81 == true ? 1 : 0;
                                }
                            }
                            throw C0302ew.PU(new String(iArr17, 0, s31), objArr13);
                        }
                        if (i49 != 0) {
                            throw C0302ew.PU(uq.vU("&, \u0016-\u0016\u001b\u000e1\u001c1xIKF:#0\t%]_x\\y", (short) (KK.UU() ^ (-20514))), new Object[0]);
                        }
                        int i82 = this.kU.readInt();
                        int i83 = this.kU.readInt();
                        int i84 = iIntValue - 8;
                        ErrorCode errorCodeFromHttp22 = ErrorCode.fromHttp2(i83);
                        if (errorCodeFromHttp22 == null) {
                            Object[] objArr14 = {Integer.valueOf(i83)};
                            short sUU15 = (short) (Bf.UU() ^ (-17778));
                            int iUU20 = Bf.UU();
                            short s32 = (short) ((iUU20 | (-16167)) & ((~iUU20) | (~(-16167))));
                            int[] iArr18 = new int["NY\u0018^I07z\u001b;\u0012\u0006\u0004Ad0\r%\u0005w'h!'n9<z\u0007\u0018PUf\\%H%".length()];
                            Xr xr18 = new Xr("NY\u0018^I07z\u001b;\u0012\u0006\u0004Ad0\r%\u0005w'h!'n9<z\u0007\u0018PUf\\%H%");
                            short s33 = 0;
                            while (xr18.zm()) {
                                int iHm18 = xr18.hm();
                                AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                                int iBj12 = abstractC0283bUUU18.bj(iHm18);
                                short s34 = C0495yd.UU[s33 % C0495yd.UU.length];
                                int i85 = (sUU15 & sUU15) + (sUU15 | sUU15);
                                int i86 = s33 * s32;
                                int i87 = (i85 & i86) + (i85 | i86);
                                int i88 = (s34 | i87) & ((~s34) | (~i87));
                                while (iBj12 != 0) {
                                    int i89 = i88 ^ iBj12;
                                    iBj12 = (i88 & iBj12) << 1;
                                    i88 = i89;
                                }
                                iArr18[s33] = abstractC0283bUUU18.kj(i88);
                                s33 = (s33 & 1) + (s33 | 1);
                            }
                            throw C0302ew.PU(new String(iArr18, 0, s33), objArr14);
                        }
                        ByteString byteStringZcU2 = ByteString.EMPTY;
                        if (i84 > 0) {
                            byteStringZcU2 = this.kU.zcU(i84);
                        }
                        interfaceC0364kc2.mnz(325131, Integer.valueOf(i82), errorCodeFromHttp22, byteStringZcU2);
                        break;
                    case 8:
                        if (iIntValue != 4) {
                            Object[] objArr15 = {Integer.valueOf(iIntValue)};
                            short sUU16 = (short) (KK.UU() ^ (-26110));
                            int[] iArr19 = new int["x|vj\u007fvkopz\u0006\r}wnjhX6\u0002u}y\u0006\u0005;?ZLQ:>8".length()];
                            Xr xr19 = new Xr("x|vj\u007fvkopz\u0006\r}wnjhX6\u0002u}y\u0006\u0005;?ZLQ:>8");
                            short s35 = 0;
                            while (xr19.zm()) {
                                int iHm19 = xr19.hm();
                                AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
                                iArr19[s35] = abstractC0283bUUU19.kj((sUU16 ^ s35) + abstractC0283bUUU19.bj(iHm19));
                                int i90 = 1;
                                while (i90 != 0) {
                                    int i91 = s35 ^ i90;
                                    i90 = (s35 & i90) << 1;
                                    s35 = i91 == true ? 1 : 0;
                                }
                            }
                            throw C0302ew.PU(new String(iArr19, 0, s35), objArr15);
                        }
                        long j = this.kU.readInt();
                        long j2 = (j + 2147483647L) - (j | 2147483647L);
                        if (j2 == 0) {
                            throw C0302ew.PU(C0317gZ.KU("!\u0012\u0016\u000b\u0015\u001cv\f\u001c\u0006h\r\u0001\u000f\u0001\b~\u0007\f6\ru\u00072A", (short) (qd.UU() ^ (-23854))), new Object[]{Long.valueOf(j2)});
                        }
                        interfaceC0364kc2.CCU(i49, j2);
                        break;
                    default:
                        this.kU.rCU(iIntValue);
                        break;
                }
                return Boolean.valueOf(z);
            case 844:
                this.kU.close();
                return null;
            default:
                return null;
        }
    }

    private List<C0355kC> UU(int i, short s, byte b, int i2) throws IOException {
        return (List) SGz(288402, Integer.valueOf(i), Short.valueOf(s), Byte.valueOf(b), Integer.valueOf(i2));
    }

    private void bU(InterfaceC0364kc interfaceC0364kc, int i) throws IOException {
        SGz(51503, interfaceC0364kc, Integer.valueOf(i));
    }

    private void xU(InterfaceC0364kc interfaceC0364kc, int i, byte b, int i2) throws IOException {
        SGz(226604, interfaceC0364kc, Integer.valueOf(i), Byte.valueOf(b), Integer.valueOf(i2));
    }

    @Override // qe.InterfaceC0231Kc
    public void QcU() throws IOException {
        SGz(124006, new Object[0]);
    }

    @Override // qe.InterfaceC0231Kc
    public boolean YvU(InterfaceC0364kc interfaceC0364kc) throws IOException {
        return ((Boolean) SGz(494834, interfaceC0364kc)).booleanValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        SGz(273794, new Object[0]);
    }

    @Override // qe.InterfaceC0231Kc
    public Object mnz(int i, Object... objArr) {
        return SGz(i, objArr);
    }
}
