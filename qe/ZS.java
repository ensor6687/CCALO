package qe;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import okio.ByteString;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class ZS implements InterfaceC0229Jw {
    public boolean UU;
    public final InterfaceC0372lV bU;
    public final C0431tL kU;

    public ZS(InterfaceC0372lV interfaceC0372lV) {
        this(interfaceC0372lV, new C0431tL());
    }

    public ZS(InterfaceC0372lV interfaceC0372lV, C0431tL c0431tL) {
        if (interfaceC0372lV == null) {
            throw new IllegalArgumentException(C0470xS.kU("*!'%Zxy]-5-.", (short) (Xe.UU() ^ (-4763))));
        }
        this.kU = c0431tL;
        this.bU = interfaceC0372lV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v377, types: [int] */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    private Object QBz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 286:
                int iIntValue = ((Integer) objArr[0]).intValue();
                if (!this.UU) {
                    return vvU();
                }
                int iUU = Bf.UU();
                short s = (short) (((~(-10905)) & iUU) | ((~iUU) & (-10905)));
                int[] iArr = new int["\u001c$&)\u001a\u0018".length()];
                Xr xr = new Xr("\u001c$&)\u001a\u0018");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s + s2;
                    iArr[s2] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
                    int i3 = 1;
                    while (i3 != 0) {
                        int i4 = s2 ^ i3;
                        i3 = (s2 & i3) << 1;
                        s2 = i4 == true ? 1 : 0;
                    }
                }
                throw new IllegalStateException(new String(iArr, 0, s2));
            case 360:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                if (!this.UU) {
                    return vvU();
                }
                int iUU2 = C0478xe.UU();
                short s3 = (short) (((~(-27807)) & iUU2) | ((~iUU2) & (-27807)));
                int iUU3 = C0478xe.UU();
                short s4 = (short) (((~(-9445)) & iUU3) | ((~iUU3) & (-9445)));
                int[] iArr2 = new int["w\u007f\u0002\u0005us".length()];
                Xr xr2 = new Xr("w\u007f\u0002\u0005us");
                short s5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i5 = s3 + s5;
                    int i6 = (i5 & iBj2) + (i5 | iBj2);
                    int i7 = s4;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                    iArr2[s5] = abstractC0283bUUU2.kj(i6);
                    s5 = (s5 & 1) + (s5 | 1);
                }
                throw new IllegalStateException(new String(iArr2, 0, s5));
            case 367:
                String str = (String) objArr[0];
                int iIntValue3 = ((Integer) objArr[1]).intValue();
                int iIntValue4 = ((Integer) objArr[2]).intValue();
                if (!this.UU) {
                    return vvU();
                }
                int iUU4 = qd.UU();
                short s6 = (short) ((iUU4 | (-17411)) & ((~iUU4) | (~(-17411))));
                int[] iArr3 = new int["-\u000e!C\\}".length()];
                Xr xr3 = new Xr("-\u000e!C\\}");
                int i9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s7 = C0495yd.UU[i9 % C0495yd.UU.length];
                    int i10 = (s6 & i9) + (s6 | i9);
                    iArr3[i9] = abstractC0283bUUU3.kj(iBj3 - (((~i10) & s7) | ((~s7) & i10)));
                    i9++;
                }
                throw new IllegalStateException(new String(iArr3, 0, i9));
            case 376:
                byte[] bArr = (byte[]) objArr[0];
                if (this.UU) {
                    int iUU5 = Bf.UU();
                    throw new IllegalStateException(C0317gZ.KU("\u001b#%(\u0019\u0017", (short) ((iUU5 | (-21382)) & ((~iUU5) | (~(-21382))))));
                }
                return vvU();
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                if (!this.UU) {
                    this.kU.LCU(c0431tL, jLongValue);
                    vvU();
                    return null;
                }
                int iUU6 = C0333iU.UU();
                short s8 = (short) (((~17426) & iUU6) | ((~iUU6) & 17426));
                int iUU7 = C0333iU.UU();
                short s9 = (short) ((iUU7 | 6334) & ((~iUU7) | (~6334)));
                int[] iArr4 = new int["-57:+)".length()];
                Xr xr4 = new Xr("-57:+)");
                short s10 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i11 = (s8 & s10) + (s8 | s10);
                    while (iBj4 != 0) {
                        int i12 = i11 ^ iBj4;
                        iBj4 = (i11 & iBj4) << 1;
                        i11 = i12;
                    }
                    iArr4[s10] = abstractC0283bUUU4.kj(i11 - s9);
                    int i13 = 1;
                    while (i13 != 0) {
                        int i14 = s10 ^ i13;
                        i13 = (s10 & i13) << 1;
                        s10 = i14 == true ? 1 : 0;
                    }
                }
                throw new IllegalStateException(new String(iArr4, 0, s10));
            case 394:
                ByteString byteString = (ByteString) objArr[0];
                if (this.UU) {
                    throw new IllegalStateException(ServiceConnectionC0361kT.gU("/79<-+", (short) (C0333iU.UU() ^ 24809)));
                }
                return vvU();
            case 397:
                long jLongValue2 = ((Long) objArr[0]).longValue();
                if (!this.UU) {
                    return vvU();
                }
                short sUU = (short) (C0333iU.UU() ^ 30823);
                short sUU2 = (short) (C0333iU.UU() ^ 26105);
                int[] iArr5 = new int["ISW\\OO".length()];
                Xr xr5 = new Xr("ISW\\OO");
                int i15 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj5 = abstractC0283bUUU5.bj(iHm5);
                    short s11 = sUU;
                    int i16 = i15;
                    while (i16 != 0) {
                        int i17 = s11 ^ i16;
                        i16 = (s11 & i16) << 1;
                        s11 = i17 == true ? 1 : 0;
                    }
                    iArr5[i15] = abstractC0283bUUU5.kj((iBj5 - s11) - sUU2);
                    int i18 = 1;
                    while (i18 != 0) {
                        int i19 = i15 ^ i18;
                        i18 = (i15 & i18) << 1;
                        i15 = i19;
                    }
                }
                throw new IllegalStateException(new String(iArr5, 0, i15));
            case TypedValues.Cycle.TYPE_ALPHA /* 403 */:
                if (this.UU) {
                    int iUU8 = KK.UU();
                    throw new IllegalStateException(LX.pU("ii3\u007fw\u001d", (short) (((~(-14248)) & iUU8) | ((~iUU8) & (-14248))), (short) (KK.UU() ^ (-4483))));
                }
                long j = this.kU.UU;
                if (j <= 0) {
                    return this;
                }
                this.bU.LCU(this.kU, j);
                return this;
            case 404:
                int iIntValue5 = ((Integer) objArr[0]).intValue();
                if (this.UU) {
                    throw new IllegalStateException(uq.vU("eootcc", (short) (C0478xe.UU() ^ (-9407))));
                }
                return vvU();
            case 408:
                String str2 = (String) objArr[0];
                int iIntValue6 = ((Integer) objArr[1]).intValue();
                int iIntValue7 = ((Integer) objArr[2]).intValue();
                Charset charset = (Charset) objArr[3];
                if (this.UU) {
                    int iUU9 = C0478xe.UU();
                    throw new IllegalStateException(C0470xS.UU("&049,,", (short) (((~(-13650)) & iUU9) | ((~iUU9) & (-13650)))));
                }
                return vvU();
            case 412:
                OV ov = (OV) objArr[0];
                if (ov == null) {
                    int iUU10 = ZK.UU();
                    short s12 = (short) ((iUU10 | 2430) & ((~iUU10) | (~2430)));
                    int[] iArr6 = new int["63:8*-h\u0007\bk;C;<".length()];
                    Xr xr6 = new Xr("63:8*-h\u0007\bk;C;<");
                    int i20 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj6 = abstractC0283bUUU6.bj(iHm6);
                        short s13 = s12;
                        int i21 = s12;
                        while (i21 != 0) {
                            int i22 = s13 ^ i21;
                            i21 = (s13 & i21) << 1;
                            s13 = i22 == true ? 1 : 0;
                        }
                        int i23 = s13 + s12;
                        iArr6[i20] = abstractC0283bUUU6.kj(iBj6 - ((i23 & i20) + (i23 | i20)));
                        i20++;
                    }
                    throw new IllegalArgumentException(new String(iArr6, 0, i20));
                }
                long j2 = 0;
                while (true) {
                    long jWcU = ov.wcU(this.kU, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH);
                    if (jWcU == -1) {
                        return Long.valueOf(j2);
                    }
                    j2 += jWcU;
                    vvU();
                }
            case TypedValues.Cycle.TYPE_CUSTOM_WAVE_SHAPE /* 422 */:
                OV ov2 = (OV) objArr[0];
                long jLongValue3 = ((Long) objArr[1]).longValue();
                while (jLongValue3 > 0) {
                    long jWcU2 = ov2.wcU(this.kU, jLongValue3);
                    if (jWcU2 == -1) {
                        throw new EOFException();
                    }
                    jLongValue3 -= jWcU2;
                    vvU();
                }
                return this;
            case 428:
                int iIntValue8 = ((Integer) objArr[0]).intValue();
                if (this.UU) {
                    throw new IllegalStateException(Lq.xU("~Z_\u000b\f`", (short) (C0333iU.UU() ^ 18211)));
                }
                return vvU();
            case 466:
                long jLongValue4 = ((Long) objArr[0]).longValue();
                if (this.UU) {
                    throw new IllegalStateException(QS.PU("hprufd", (short) (C0478xe.UU() ^ (-17826))));
                }
                return vvU();
            case 734:
                return this.kU;
            case 844:
                if (this.UU) {
                    return null;
                }
                try {
                    if (this.kU.UU > 0) {
                        InterfaceC0372lV interfaceC0372lV = this.bU;
                        C0431tL c0431tL2 = this.kU;
                        interfaceC0372lV.LCU(c0431tL2, c0431tL2.UU);
                    }
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    this.bU.close();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                this.UU = true;
                if (th == null) {
                    return null;
                }
                XV.XGz(303858, th);
                return null;
            case 1317:
                if (!this.UU) {
                    if (this.kU.UU > 0) {
                        InterfaceC0372lV interfaceC0372lV2 = this.bU;
                        C0431tL c0431tL3 = this.kU;
                        interfaceC0372lV2.LCU(c0431tL3, c0431tL3.UU);
                    }
                    this.bU.flush();
                    return null;
                }
                short sUU3 = (short) (qd.UU() ^ (-3411));
                int iUU11 = qd.UU();
                short s14 = (short) ((iUU11 | (-16524)) & ((~iUU11) | (~(-16524))));
                int[] iArr7 = new int["CMQVII".length()];
                Xr xr7 = new Xr("CMQVII");
                int i24 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    int iBj7 = abstractC0283bUUU7.bj(iHm7) - ((sUU3 & i24) + (sUU3 | i24));
                    iArr7[i24] = abstractC0283bUUU7.kj((iBj7 & s14) + (iBj7 | s14));
                    i24++;
                }
                throw new IllegalStateException(new String(iArr7, 0, i24));
            case 2472:
                long jLongValue5 = ((Long) objArr[0]).longValue();
                if (!this.UU) {
                    return vvU();
                }
                int iUU12 = C0333iU.UU();
                short s15 = (short) (((~22350) & iUU12) | ((~iUU12) & 22350));
                int[] iArr8 = new int["-7;@33".length()];
                Xr xr8 = new Xr("-7;@33");
                int i25 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int iBj8 = abstractC0283bUUU8.bj(iHm8);
                    short s16 = s15;
                    int i26 = s15;
                    while (i26 != 0) {
                        int i27 = s16 ^ i26;
                        i26 = (s16 & i26) << 1;
                        s16 = i27 == true ? 1 : 0;
                    }
                    iArr8[i25] = abstractC0283bUUU8.kj(iBj8 - (s16 + i25));
                    i25++;
                }
                throw new IllegalStateException(new String(iArr8, 0, i25));
            case 2897:
                int iIntValue9 = ((Integer) objArr[0]).intValue();
                if (!this.UU) {
                    return vvU();
                }
                int iUU13 = ZK.UU();
                short s17 = (short) (((~14101) & iUU13) | ((~iUU13) & 14101));
                int iUU14 = ZK.UU();
                short s18 = (short) (((~15952) & iUU14) | ((~iUU14) & 15952));
                int[] iArr9 = new int["\\D\u0018|?\u000f".length()];
                Xr xr9 = new Xr("\\D\u0018|?\u000f");
                int i28 = 0;
                while (xr9.zm()) {
                    int iHm9 = xr9.hm();
                    AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                    iArr9[i28] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - ((i28 * s18) ^ s17));
                    i28++;
                }
                throw new IllegalStateException(new String(iArr9, 0, i28));
            case 2942:
                String str3 = (String) objArr[0];
                if (!this.UU) {
                    return vvU();
                }
                int iUU15 = C0333iU.UU();
                short s19 = (short) ((iUU15 | 25971) & ((~iUU15) | (~25971)));
                short sUU4 = (short) (C0333iU.UU() ^ 16385);
                int[] iArr10 = new int["\u001e/-,\u001a\u0014".length()];
                Xr xr10 = new Xr("\u001e/-,\u001a\u0014");
                short s20 = 0;
                while (xr10.zm()) {
                    int iHm10 = xr10.hm();
                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                    int iBj9 = abstractC0283bUUU10.bj(iHm10);
                    int i29 = s20 * sUU4;
                    int i30 = ((~s19) & i29) | ((~i29) & s19);
                    iArr10[s20] = abstractC0283bUUU10.kj((i30 & iBj9) + (i30 | iBj9));
                    int i31 = 1;
                    while (i31 != 0) {
                        int i32 = s20 ^ i31;
                        i31 = (s20 & i31) << 1;
                        s20 = i32 == true ? 1 : 0;
                    }
                }
                throw new IllegalStateException(new String(iArr10, 0, s20));
            case 4252:
                return this.bU.sCU();
            case 4259:
                return new LV(this);
            case 4856:
                int iUU16 = GZ.UU();
                short s21 = (short) (((~3102) & iUU16) | ((~iUU16) & 3102));
                int iUU17 = GZ.UU();
                return TL.JU("?\u001a1x'}W", s21, (short) (((~29378) & iUU17) | ((~iUU17) & 29378))) + this.bU + C0520zr.VU("\b", (short) (KK.UU() ^ (-23367)));
            case 4912:
                int iIntValue10 = ((Integer) objArr[0]).intValue();
                if (this.UU) {
                    int iUU18 = ZK.UU();
                    throw new IllegalStateException(LX.pU("0\n2==;", (short) ((iUU18 | 10342) & ((~iUU18) | (~10342))), (short) (ZK.UU() ^ 18406)));
                }
                return vvU();
            case 5021:
                if (!this.UU) {
                    long jLongValue6 = ((Long) this.kU.mnz(278103, new Object[0])).longValue();
                    if (jLongValue6 <= 0) {
                        return this;
                    }
                    this.bU.LCU(this.kU, jLongValue6);
                    return this;
                }
                int iUU19 = C0333iU.UU();
                short s22 = (short) (((~12242) & iUU19) | ((~iUU19) & 12242));
                int[] iArr11 = new int["R\\`eXX".length()];
                Xr xr11 = new Xr("R\\`eXX");
                int i33 = 0;
                while (xr11.zm()) {
                    int iHm11 = xr11.hm();
                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                    int iBj10 = abstractC0283bUUU11.bj(iHm11);
                    short s23 = s22;
                    int i34 = i33;
                    while (i34 != 0) {
                        int i35 = s23 ^ i34;
                        i34 = (s23 & i34) << 1;
                        s23 = i35 == true ? 1 : 0;
                    }
                    iArr11[i33] = abstractC0283bUUU11.kj(iBj10 - s23);
                    i33++;
                }
                throw new IllegalStateException(new String(iArr11, 0, i33));
            case 5024:
                byte[] bArr2 = (byte[]) objArr[0];
                int iIntValue11 = ((Integer) objArr[1]).intValue();
                int iIntValue12 = ((Integer) objArr[2]).intValue();
                if (!this.UU) {
                    return vvU();
                }
                short sUU5 = (short) (Xe.UU() ^ (-20536));
                int[] iArr12 = new int[".88=,,".length()];
                Xr xr12 = new Xr(".88=,,");
                short s24 = 0;
                while (xr12.zm()) {
                    int iHm12 = xr12.hm();
                    AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                    int iBj11 = abstractC0283bUUU12.bj(iHm12);
                    int i36 = (sUU5 | s24) & ((~sUU5) | (~s24));
                    iArr12[s24] = abstractC0283bUUU12.kj((i36 & iBj11) + (i36 | iBj11));
                    s24 = (s24 & 1) + (s24 | 1);
                }
                throw new IllegalStateException(new String(iArr12, 0, s24));
            case 5090:
                String str4 = (String) objArr[0];
                Charset charset2 = (Charset) objArr[1];
                if (!this.UU) {
                    return vvU();
                }
                int iUU20 = KK.UU();
                short s25 = (short) (((~(-24820)) & iUU20) | ((~iUU20) & (-24820)));
                int iUU21 = KK.UU();
                throw new IllegalStateException(ServiceConnectionC0361kT.XU("3=AF99", s25, (short) (((~(-32479)) & iUU21) | ((~iUU21) & (-32479)))));
            case 5096:
                long jLongValue7 = ((Long) objArr[0]).longValue();
                if (this.UU) {
                    throw new IllegalStateException(XW.jU("G3X\u0004r\u000e", (short) (C0478xe.UU() ^ (-13709)), (short) (C0478xe.UU() ^ (-2292))));
                }
                return vvU();
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw BCU(int i) throws IOException {
        return (InterfaceC0229Jw) QBz(458636, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw DCU(int i) throws IOException {
        return (InterfaceC0229Jw) QBz(123960, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw FCU(String str, int i, int i2) throws IOException {
        return (InterfaceC0229Jw) QBz(196067, str, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw HCU(byte[] bArr) throws IOException {
        return (InterfaceC0229Jw) QBz(154876, bArr);
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        QBz(474188, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw NCU(ByteString byteString) throws IOException {
        return (InterfaceC0229Jw) QBz(206394, byteString);
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw OCU(long j) throws IOException {
        return (InterfaceC0229Jw) QBz(175497, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw PvU() throws IOException {
        return (InterfaceC0229Jw) QBz(340303, new Object[0]);
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw QCU(int i) throws IOException {
        return (InterfaceC0229Jw) QBz(283654, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw RCU(String str, int i, int i2, Charset charset) throws IOException {
        return (InterfaceC0229Jw) QBz(46758, str, Integer.valueOf(i), Integer.valueOf(i2), charset);
    }

    @Override // qe.InterfaceC0229Jw
    public long SCU(OV ov) throws IOException {
        return ((Long) QBz(118862, ov)).longValue();
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw VCU(OV ov, long j) throws IOException {
        return (InterfaceC0229Jw) QBz(443322, ov, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw XCU(int i) throws IOException {
        return (InterfaceC0229Jw) QBz(427878, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw aCU(long j) throws IOException {
        return (InterfaceC0229Jw) QBz(41666, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        QBz(273794, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        QBz(104317, new Object[0]);
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw hCU(long j) throws IOException {
        return (InterfaceC0229Jw) QBz(12772, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw lCU(int i) throws IOException {
        return (InterfaceC0229Jw) QBz(420047, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw mCU(String str) throws IOException {
        return (InterfaceC0229Jw) QBz(275892, str);
    }

    @Override // qe.InterfaceC0229Jw, qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return QBz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) QBz(199952, new Object[0]);
    }

    public String toString() {
        return (String) QBz(159356, new Object[0]);
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw uCU(int i) throws IOException {
        return (InterfaceC0229Jw) QBz(174862, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw vvU() throws IOException {
        return (InterfaceC0229Jw) QBz(174971, new Object[0]);
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw wCU(byte[] bArr, int i, int i2) throws IOException {
        return (InterfaceC0229Jw) QBz(257374, bArr, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw yCU(String str, Charset charset) throws IOException {
        return (InterfaceC0229Jw) QBz(102940, str, charset);
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw zCU(long j) throws IOException {
        return (InterfaceC0229Jw) QBz(267746, Long.valueOf(j));
    }
}
