package qe;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.ByteString;
import okio.SegmentedByteString;

/* renamed from: qe.tL, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0431tL implements InterfaceC0353jw, InterfaceC0229Jw, Cloneable {
    public long UU;
    public C0511zV bU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0779 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0997 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v487, types: [int] */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.lang.Object, qe.tL] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Object Nrz(int r21, java.lang.Object... r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 4556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0431tL.Nrz(int, java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v397, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, qe.tL] */
    /* JADX WARN: Type inference failed for: r1v99 */
    private Object Srz(int i, Object... objArr) throws NoSuchAlgorithmException, IOException {
        boolean z;
        int i2;
        int i3;
        int i4;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 11:
                long jLongValue = ((Long) objArr[0]).longValue();
                if (jLongValue > 0) {
                    long j = jLongValue - 1;
                    if (((Byte) mnz(25757, Long.valueOf(j))).byteValue() == 13) {
                        String strFcU = FcU(j);
                        rCU(2L);
                        return strFcU;
                    }
                }
                String strFcU2 = FcU(jLongValue);
                rCU(1L);
                return strFcU2;
            case 12:
                if (this.bU == null) {
                    return Collections.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(this.bU.UU - this.bU.bU));
                C0511zV c0511zV = this.bU;
                while (true) {
                    c0511zV = c0511zV.kU;
                    if (c0511zV == this.bU) {
                        return arrayList;
                    }
                    arrayList.add(Integer.valueOf(c0511zV.UU - c0511zV.bU));
                }
            case 13:
                long j2 = this.UU;
                if (j2 <= 2147483647L) {
                    return (ByteString) mnz(123614, Integer.valueOf((int) j2));
                }
                short sUU = (short) (KK.UU() ^ (-23387));
                int iUU2 = KK.UU();
                short s = (short) ((iUU2 | (-19776)) & ((~iUU2) | (~(-19776))));
                int[] iArr = new int["\u0018\u000f!\rHgJt\u001b\"\u0014\u0017\u0016$`\u0001u\u000e\u0016\u000ey\u0006\u0010\u0001v]".length()];
                Xr xr = new Xr("\u0018\u000f!\rHgJt\u001b\"\u0014\u0017\u0016$`\u0001u\u000e\u0016\u000ey\u0006\u0010\u0001v]");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (sUU + s2)) - s);
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = s2 ^ i5;
                        i5 = (s2 & i5) << 1;
                        s2 = i6 == true ? 1 : 0;
                    }
                }
                throw new IllegalArgumentException(new String(iArr, 0, s2) + this.UU);
            case 14:
                int iIntValue = ((Integer) objArr[0]).intValue();
                return iIntValue == 0 ? ByteString.EMPTY : new SegmentedByteString(this, iIntValue);
            case 15:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                if (iIntValue2 < 1 || iIntValue2 > 2048) {
                    throw new IllegalArgumentException();
                }
                C0511zV c0511zV2 = this.bU;
                if (c0511zV2 != null) {
                    C0511zV c0511zV3 = c0511zV2.gU;
                    int i7 = c0511zV3.UU;
                    return ((i7 & iIntValue2) + (i7 | iIntValue2) > 2048 || !c0511zV3.KU) ? (C0511zV) c0511zV3.mnz(92703, QK.UU()) : c0511zV3;
                }
                C0511zV c0511zVUU = QK.UU();
                this.bU = c0511zVUU;
                c0511zVUU.gU = c0511zVUU;
                c0511zVUU.kU = c0511zVUU;
                return c0511zVUU;
            case 16:
                ByteString byteString = (ByteString) objArr[0];
                if (byteString != null) {
                    byteString.write((C0431tL) this);
                    return this;
                }
                int iUU3 = GZ.UU();
                short s3 = (short) ((iUU3 | 25859) & ((~iUU3) | (~25859)));
                int iUU4 = GZ.UU();
                throw new IllegalArgumentException(ServiceConnectionC0361kT.XU("@XTF5WVNTN\b&'\u000bZbZ[", s3, (short) (((~8956) & iUU4) | ((~iUU4) & 8956))));
            case 17:
                byte[] bArr = (byte[]) objArr[0];
                if (bArr != null) {
                    return (C0431tL) mnz(231768, bArr, 0, Integer.valueOf(bArr.length));
                }
                throw new IllegalArgumentException(TL.JU("TI@6XS~UF\"\"\"\nA", (short) (GZ.UU() ^ 17417), (short) (GZ.UU() ^ 6753)));
            case 18:
                byte[] bArr2 = (byte[]) objArr[0];
                int iIntValue3 = ((Integer) objArr[1]).intValue();
                int iIntValue4 = ((Integer) objArr[2]).intValue();
                if (bArr2 == null) {
                    int iUU5 = qd.UU();
                    short s4 = (short) ((iUU5 | (-5861)) & ((~iUU5) | (~(-5861))));
                    int[] iArr2 = new int["H\foPI\u0007Y.[>vS\u001c*".length()];
                    Xr xr2 = new Xr("H\foPI\u0007Y.[>vS\u001c*");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj = abstractC0283bUUU2.bj(iHm2);
                        short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
                        int i8 = (s4 & s5) + (s4 | s5);
                        iArr2[s5] = abstractC0283bUUU2.kj(iBj - (((~i8) & s6) | ((~s6) & i8)));
                        int i9 = 1;
                        while (i9 != 0) {
                            int i10 = s5 ^ i9;
                            i9 = (s5 & i9) << 1;
                            s5 = i10 == true ? 1 : 0;
                        }
                    }
                    throw new IllegalArgumentException(new String(iArr2, 0, s5));
                }
                long j3 = iIntValue4;
                XV.XGz(108154, Long.valueOf(bArr2.length), Long.valueOf(iIntValue3), Long.valueOf(j3));
                int i11 = iIntValue4 + iIntValue3;
                while (iIntValue3 < i11) {
                    C0511zV c0511zV4 = (C0511zV) mnz(396565, 1);
                    int iMin = Math.min(i11 - iIntValue3, 2048 - c0511zV4.UU);
                    System.arraycopy(bArr2, iIntValue3, c0511zV4.vU, c0511zV4.UU, iMin);
                    int i12 = iMin;
                    while (i12 != 0) {
                        int i13 = iIntValue3 ^ i12;
                        i12 = (iIntValue3 & i12) << 1;
                        iIntValue3 = i13;
                    }
                    int i14 = c0511zV4.UU;
                    while (iMin != 0) {
                        int i15 = i14 ^ iMin;
                        iMin = (i14 & iMin) << 1;
                        i14 = i15;
                    }
                    c0511zV4.UU = i14;
                }
                long j4 = this.UU;
                while (j3 != 0) {
                    long j5 = j4 ^ j3;
                    j3 = (j4 & j3) << 1;
                    j4 = j5;
                }
                this.UU = j4;
                return this;
            case 19:
                int iIntValue5 = ((Integer) objArr[0]).intValue();
                C0511zV c0511zV5 = (C0511zV) mnz(350215, 1);
                byte[] bArr3 = c0511zV5.vU;
                int i16 = c0511zV5.UU;
                c0511zV5.UU = (i16 & 1) + (1 | i16);
                bArr3[i16] = (byte) iIntValue5;
                long j6 = this.UU;
                long j7 = 1;
                while (j7 != 0) {
                    long j8 = j6 ^ j7;
                    j7 = (j6 & j7) << 1;
                    j6 = j8;
                }
                this.UU = j6;
                return this;
            case 20:
                long jLongValue2 = ((Long) objArr[0]).longValue();
                if (jLongValue2 == 0) {
                    return (C0431tL) mnz(473819, 48);
                }
                int i17 = 1;
                if (jLongValue2 < 0) {
                    jLongValue2 = -jLongValue2;
                    if (jLongValue2 < 0) {
                        short sUU2 = (short) (C0478xe.UU() ^ (-10049));
                        short sUU3 = (short) (C0478xe.UU() ^ (-21796));
                        int[] iArr3 = new int["kvnmmloifhjkgegfce\\c".length()];
                        Xr xr3 = new Xr("kvnmmloifhjkgegfce\\c");
                        short s7 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            int i18 = (sUU2 & s7) + (sUU2 | s7);
                            iArr3[s7] = abstractC0283bUUU3.kj(((i18 & iBj2) + (i18 | iBj2)) - sUU3);
                            int i19 = 1;
                            while (i19 != 0) {
                                int i20 = s7 ^ i19;
                                i19 = (s7 & i19) << 1;
                                s7 = i20 == true ? 1 : 0;
                            }
                        }
                        return (C0431tL) mnz(427481, new String(iArr3, 0, s7));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (jLongValue2 >= 100000000) {
                    i17 = jLongValue2 < 1000000000000L ? jLongValue2 < 10000000000L ? jLongValue2 < 1000000000 ? 9 : 10 : jLongValue2 < 100000000000L ? 11 : 12 : jLongValue2 < 1000000000000000L ? jLongValue2 < 10000000000000L ? 13 : jLongValue2 < 100000000000000L ? 14 : 15 : jLongValue2 < 100000000000000000L ? jLongValue2 < 10000000000000000L ? 16 : 17 : jLongValue2 < 1000000000000000000L ? 18 : 19;
                } else if (jLongValue2 >= 10000) {
                    i17 = jLongValue2 < 1000000 ? jLongValue2 < 100000 ? 5 : 6 : jLongValue2 < 10000000 ? 7 : 8;
                } else if (jLongValue2 >= 100) {
                    i17 = jLongValue2 < 1000 ? 3 : 4;
                } else if (jLongValue2 >= 10) {
                    i17 = 2;
                }
                if (z) {
                    i17++;
                }
                C0511zV c0511zV6 = (C0511zV) mnz(267815, Integer.valueOf(i17));
                byte[] bArr4 = c0511zV6.vU;
                int i21 = c0511zV6.UU + i17;
                while (jLongValue2 != 0) {
                    i21--;
                    bArr4[i21] = WL.gU[(int) (jLongValue2 % 10)];
                    jLongValue2 /= 10;
                }
                if (z) {
                    bArr4[i21 - 1] = 45;
                }
                int i22 = c0511zV6.UU;
                c0511zV6.UU = (i22 & i17) + (i22 | i17);
                this.UU += i17;
                return this;
            case 288:
                if (this.UU == 0) {
                    throw new EOFException();
                }
                byte bByteValue = ((Byte) mnz(334757, 0L)).byteValue();
                int i23 = 1;
                int i24 = 65533;
                if ((bByteValue + 128) - (128 | bByteValue) == 0) {
                    i2 = bByteValue & 127;
                    i4 = 0;
                    i3 = 1;
                } else if ((bByteValue & 224) == 192) {
                    i2 = (-1) - (((-1) - bByteValue) | ((-1) - 31));
                    i3 = 2;
                    i4 = 128;
                } else if ((-1) - (((-1) - bByteValue) | ((-1) - 240)) == 224) {
                    i2 = (bByteValue + Ascii.SI) - (15 | bByteValue);
                    i3 = 3;
                    i4 = 2048;
                } else {
                    if ((bByteValue + 248) - (248 | bByteValue) != 240) {
                        rCU(1L);
                        return Integer.valueOf(i24);
                    }
                    i2 = (-1) - (((-1) - bByteValue) | ((-1) - 7));
                    i3 = 4;
                    i4 = 65536;
                }
                long j9 = i3;
                if (this.UU >= j9) {
                    while (true) {
                        if (i23 < i3) {
                            long j10 = i23;
                            byte bByteValue2 = ((Byte) mnz(448057, Long.valueOf(j10))).byteValue();
                            if ((192 & bByteValue2) == 128) {
                                int i25 = i2 << 6;
                                int i26 = (-1) - (((-1) - bByteValue2) | ((-1) - 63));
                                i2 = (i25 + i26) - (i25 & i26);
                                i23 = (i23 & 1) + (i23 | 1);
                            } else {
                                rCU(j10);
                            }
                        } else {
                            rCU(j9);
                            if (i2 <= 1114111 && ((i2 < 55296 || i2 > 57343) && i2 >= i4)) {
                                i24 = i2;
                            }
                        }
                    }
                    return Integer.valueOf(i24);
                }
                StringBuilder sbAppend = new StringBuilder(C0290cX.uU("ncs]\u00172\u0015", (short) (ZK.UU() ^ 31844), (short) (ZK.UU() ^ 5954))).append(i3);
                int iUU6 = ZK.UU();
                short s8 = (short) (((~19905) & iUU6) | ((~iUU6) & 19905));
                int[] iArr4 = new int["`G".length()];
                Xr xr4 = new Xr("`G");
                int i27 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    iArr4[i27] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((s8 + s8) + s8) + i27));
                    int i28 = 1;
                    while (i28 != 0) {
                        int i29 = i27 ^ i28;
                        i28 = (i27 & i28) << 1;
                        i27 = i29;
                    }
                }
                StringBuilder sbAppend2 = sbAppend.append(new String(iArr4, 0, i27)).append(this.UU);
                int iUU7 = qd.UU();
                StringBuilder sbAppend3 = sbAppend2.append(C0388nq.GU("ryE?n@2-/i,7++d42+/4^./!!#1\u001d\u001bUd,", (short) ((iUU7 | (-17804)) & ((~iUU7) | (~(-17804)))), (short) (qd.UU() ^ (-30888)))).append(Integer.toHexString(bByteValue));
                short sUU4 = (short) (C0478xe.UU() ^ (-19016));
                int[] iArr5 = new int["w".length()];
                Xr xr5 = new Xr("w");
                int i30 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj3 = abstractC0283bUUU5.bj(iHm5);
                    int i31 = sUU4 + sUU4;
                    int i32 = i30;
                    while (i32 != 0) {
                        int i33 = i31 ^ i32;
                        i32 = (i31 & i32) << 1;
                        i31 = i33;
                    }
                    iArr5[i30] = abstractC0283bUUU5.kj(iBj3 - i31);
                    i30 = (i30 & 1) + (i30 | 1);
                }
                throw new EOFException(sbAppend3.append(new String(iArr5, 0, i30)).toString());
            case 360:
                return (C0431tL) mnz(36069, Integer.valueOf(((Integer) objArr[0]).intValue()));
            case 372:
                long jRvU = RvU((byte) 10);
                if (jRvU != -1) {
                    return kdU(jRvU);
                }
                long j11 = this.UU;
                if (j11 != 0) {
                    return FcU(j11);
                }
                return null;
            case 376:
                return (C0431tL) mnz(324467, (byte[]) objArr[0]);
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue3 = ((Long) objArr[1]).longValue();
                if (c0431tL == null) {
                    throw new IllegalArgumentException(C0317gZ.KU("6162\"#\\xwY'-#\"", (short) (Xe.UU() ^ (-22343))));
                }
                if (c0431tL == this) {
                    throw new IllegalArgumentException(ServiceConnectionC0361kT.gU("_Z_[KL\u0006\"!\u0003VIIR", (short) (Bf.UU() ^ (-28761))));
                }
                XV.XGz(108154, Long.valueOf(c0431tL.UU), 0L, Long.valueOf(jLongValue3));
                while (jLongValue3 > 0) {
                    if (jLongValue3 < c0431tL.bU.UU - c0431tL.bU.bU) {
                        C0511zV c0511zV7 = this.bU;
                        C0511zV c0511zV8 = c0511zV7 != null ? c0511zV7.gU : null;
                        if (c0511zV8 != null && c0511zV8.KU) {
                            if ((c0511zV8.UU + jLongValue3) - (c0511zV8.PU ? 0 : c0511zV8.bU) <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                                c0431tL.bU.mnz(252354, c0511zV8, Integer.valueOf((int) jLongValue3));
                                c0431tL.UU -= jLongValue3;
                                long j12 = this.UU;
                                this.UU = (j12 & jLongValue3) + (j12 | jLongValue3);
                                return null;
                            }
                        }
                        C0511zV c0511zV9 = c0431tL.bU;
                        int i34 = (int) jLongValue3;
                        if (i34 <= 0 || i34 > c0511zV9.UU - c0511zV9.bU) {
                            throw new IllegalArgumentException();
                        }
                        C0511zV c0511zV10 = new C0511zV(c0511zV9);
                        int i35 = c0511zV10.bU;
                        int i36 = i34;
                        while (i36 != 0) {
                            int i37 = i35 ^ i36;
                            i36 = (i35 & i36) << 1;
                            i35 = i37;
                        }
                        c0511zV10.UU = i35;
                        c0511zV9.bU += i34;
                        c0431tL.bU = c0511zV10;
                    }
                    C0511zV c0511zV11 = c0431tL.bU;
                    long j13 = c0511zV11.UU - c0511zV11.bU;
                    c0431tL.bU = (C0511zV) c0511zV11.mnz(46352, new Object[0]);
                    C0511zV c0511zV12 = this.bU;
                    if (c0511zV12 == null) {
                        this.bU = c0511zV11;
                        c0511zV11.gU = c0511zV11;
                        c0511zV11.kU = c0511zV11;
                    } else {
                        ((C0511zV) c0511zV12.gU.mnz(180253, c0511zV11)).mnz(293551, new Object[0]);
                    }
                    c0431tL.UU -= j13;
                    long j14 = this.UU;
                    this.UU = (j14 & j13) + (j14 | j13);
                    jLongValue3 -= j13;
                }
                return null;
            case 394:
                return (C0431tL) mnz(453216, (ByteString) objArr[0]);
            case 412:
                OV ov = (OV) objArr[0];
                if (ov == null) {
                    int iUU8 = qd.UU();
                    throw new IllegalArgumentException(C0300eb.QU("`]dbTW\u00131\"\u0006U]UV", (short) (((~(-25990)) & iUU8) | ((~iUU8) & (-25990)))));
                }
                long j15 = 0;
                while (true) {
                    long jWcU = ov.wcU(this, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH);
                    if (jWcU == -1) {
                        return Long.valueOf(j15);
                    }
                    j15 += jWcU;
                }
            case TypedValues.Cycle.TYPE_CUSTOM_WAVE_SHAPE /* 422 */:
                OV ov2 = (OV) objArr[0];
                long jLongValue4 = ((Long) objArr[1]).longValue();
                while (jLongValue4 > 0) {
                    long jWcU2 = ov2.wcU(this, jLongValue4);
                    if (jWcU2 == -1) {
                        throw new EOFException();
                    }
                    jLongValue4 -= jWcU2;
                }
                return this;
            case 2565:
                if (this.UU >= ((Long) objArr[0]).longValue()) {
                    return null;
                }
                throw new EOFException();
            case 3962:
                long jRvU2 = RvU((byte) 10);
                if (jRvU2 != -1) {
                    return kdU(jRvU2);
                }
                C0431tL c0431tL2 = new C0431tL();
                int iUU9 = GZ.UU();
                short s9 = (short) ((iUU9 | 2426) & ((~iUU9) | (~2426)));
                int iUU10 = GZ.UU();
                short s10 = (short) (((~28674) & iUU10) | ((~iUU10) & 28674));
                int[] iArr6 = new int["ki\u0019F\r\u001e\u0011C[uLG\n\u0011OS}\f\u0005".length()];
                Xr xr6 = new Xr("ki\u0019F\r\u001e\u0011C[uLG\n\u0011OS}\f\u0005");
                int i38 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj4 = abstractC0283bUUU6.bj(iHm6);
                    short s11 = C0495yd.UU[i38 % C0495yd.UU.length];
                    int i39 = s9 + s9;
                    int i40 = i38 * s10;
                    int i41 = (i39 & i40) + (i39 | i40);
                    int i42 = (s11 | i41) & ((~s11) | (~i41));
                    iArr6[i38] = abstractC0283bUUU6.kj((i42 & iBj4) + (i42 | iBj4));
                    i38++;
                }
                StringBuilder sbAppend4 = new StringBuilder(new String(iArr6, 0, i38)).append(this.UU);
                int iUU11 = C0478xe.UU();
                StringBuilder sbAppend5 = sbAppend4.append(uq.vU("h+64A19>}", (short) (((~(-1972)) & iUU11) | ((~iUU11) & (-1972))))).append(c0431tL2.hcU().hex());
                short sUU5 = (short) (C0333iU.UU() ^ 26120);
                short sUU6 = (short) (C0333iU.UU() ^ 32332);
                int[] iArr7 = new int["7#Z".length()];
                Xr xr7 = new Xr("7#Z");
                short s12 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    int iBj5 = abstractC0283bUUU7.bj(iHm7);
                    int i43 = s12 * sUU6;
                    iArr7[s12] = abstractC0283bUUU7.kj(iBj5 - (((~sUU5) & i43) | ((~i43) & sUU5)));
                    s12 = (s12 & 1) + (s12 | 1);
                }
                throw new EOFException(sbAppend5.append(new String(iArr7, 0, s12)).toString());
            case 3972:
                long jLongValue5 = ((Long) objArr[0]).longValue();
                while (jLongValue5 > 0) {
                    if (this.bU == null) {
                        throw new EOFException();
                    }
                    int iMin2 = (int) Math.min(jLongValue5, r0.UU - this.bU.bU);
                    long j16 = iMin2;
                    this.UU -= j16;
                    jLongValue5 -= j16;
                    C0511zV c0511zV13 = this.bU;
                    int i44 = c0511zV13.bU;
                    c0511zV13.bU = (i44 & iMin2) + (i44 | iMin2);
                    if (this.bU.bU == this.bU.UU) {
                        C0511zV c0511zV14 = this.bU;
                        this.bU = (C0511zV) c0511zV14.mnz(406852, new Object[0]);
                        C0223Hw.Mdz(267804, c0511zV14);
                    }
                }
                return null;
            case 4252:
                return C0472xV.gU;
            case 4799:
                return Boolean.valueOf(this.UU >= ((Long) objArr[0]).longValue());
            case 4856:
                long j17 = this.UU;
                if (j17 == 0) {
                    int iUU12 = C0333iU.UU();
                    short s13 = (short) (((~3996) & iUU12) | ((~iUU12) & 3996));
                    int[] iArr8 = new int["\u001dO?><H0G<L6\r~+".length()];
                    Xr xr8 = new Xr("\u001dO?><H0G<L6\r~+");
                    int i45 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        iArr8[i45] = abstractC0283bUUU8.kj(s13 + s13 + s13 + i45 + abstractC0283bUUU8.bj(iHm8));
                        i45 = (i45 & 1) + (i45 | 1);
                    }
                    return new String(iArr8, 0, i45);
                }
                if (j17 <= 16) {
                    Object[] objArr2 = {Long.valueOf(this.UU), ((C0431tL) mnz(334752, new Object[0])).hcU().hex()};
                    int iUU13 = GZ.UU();
                    return String.format(Lq.xU("\u0012\u000e\u00138Q\f>p1%\u0010CyDFk=H\u007f1S\u00016", (short) ((iUU13 | 9974) & ((~iUU13) | (~9974)))), objArr2);
                }
                short sUU7 = (short) (Xe.UU() ^ (-20525));
                int iUU14 = Xe.UU();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(LX.pU("\f[<", sUU7, (short) ((iUU14 | (-9299)) & ((~iUU14) | (~(-9299))))));
                    messageDigest.update(this.bU.vU, this.bU.bU, this.bU.UU - this.bU.bU);
                    C0511zV c0511zV15 = this.bU;
                    while (true) {
                        c0511zV15 = c0511zV15.kU;
                        if (c0511zV15 == this.bU) {
                            int iUU15 = C0333iU.UU();
                            return String.format(C0470xS.UU("H|noo}g\u0001w\nuN7\u00074\u0003zLU>\u000ex", (short) ((iUU15 | 25141) & ((~iUU15) | (~25141)))), Long.valueOf(this.UU), ByteString.of(messageDigest.digest()).hex());
                        }
                        messageDigest.update(c0511zV15.vU, c0511zV15.bU, c0511zV15.UU - c0511zV15.bU);
                    }
                } catch (NoSuchAlgorithmException unused) {
                    throw new AssertionError();
                }
            case 5024:
                return (C0431tL) mnz(381118, (byte[]) objArr[0], Integer.valueOf(((Integer) objArr[1]).intValue()), Integer.valueOf(((Integer) objArr[2]).intValue()));
            default:
                return arz(iUU, objArr);
        }
    }

    private void UU(InputStream inputStream, long j, boolean z) throws IOException {
        yrz(504735, inputStream, Long.valueOf(j), Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, qe.tL] */
    /* JADX WARN: Type inference failed for: r1v342, types: [int] */
    private Object arz(int i, Object... objArr) throws IOException {
        Object objMnz;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 21:
                long jLongValue = ((Long) objArr[0]).longValue();
                if (jLongValue == 0) {
                    return (C0431tL) mnz(46369, 48);
                }
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(Long.highestOneBit(jLongValue)) / 4;
                int i2 = (iNumberOfTrailingZeros & 1) + (iNumberOfTrailingZeros | 1);
                C0511zV c0511zV = (C0511zV) mnz(30915, Integer.valueOf(i2));
                byte[] bArr = c0511zV.vU;
                int i3 = c0511zV.UU;
                int i4 = ((i3 & i2) + (i3 | i2)) - 1;
                int i5 = c0511zV.UU;
                while (i4 >= i5) {
                    bArr[i4] = WL.gU[(int) ((15 + jLongValue) - (15 | jLongValue))];
                    jLongValue >>>= 4;
                    int i6 = -1;
                    while (i6 != 0) {
                        int i7 = i4 ^ i6;
                        i6 = (i4 & i6) << 1;
                        i4 = i7;
                    }
                }
                int i8 = c0511zV.UU;
                int i9 = i2;
                while (i9 != 0) {
                    int i10 = i8 ^ i9;
                    i9 = (i8 & i9) << 1;
                    i8 = i10;
                }
                c0511zV.UU = i8;
                long j = this.UU;
                long j2 = i2;
                while (j2 != 0) {
                    long j3 = j ^ j2;
                    j2 = (j & j2) << 1;
                    j = j3;
                }
                this.UU = j;
                return this;
            case 22:
                int iIntValue = ((Integer) objArr[0]).intValue();
                int i11 = 4;
                C0511zV c0511zV2 = (C0511zV) mnz(396565, 4);
                byte[] bArr2 = c0511zV2.vU;
                int i12 = c0511zV2.UU;
                bArr2[i12] = (byte) ((iIntValue >>> 24) & 255);
                int i13 = iIntValue >>> 16;
                bArr2[i12 + 1] = (byte) ((i13 + 255) - (i13 | 255));
                int i14 = (i12 & 3) + (3 | i12);
                bArr2[i12 + 2] = (byte) ((-1) - (((-1) - (iIntValue >>> 8)) | ((-1) - 255)));
                while (i11 != 0) {
                    int i15 = i12 ^ i11;
                    i11 = (i12 & i11) << 1;
                    i12 = i15;
                }
                bArr2[i14] = (byte) (iIntValue & 255);
                c0511zV2.UU = i12;
                long j4 = this.UU;
                this.UU = (j4 & 4) + (j4 | 4);
                return this;
            case 23:
                return (C0431tL) mnz(288422, Integer.valueOf(((Integer) XV.XGz(128755, Integer.valueOf(((Integer) objArr[0]).intValue()))).intValue()));
            case 24:
                long jLongValue2 = ((Long) objArr[0]).longValue();
                int i16 = 8;
                C0511zV c0511zV3 = (C0511zV) mnz(350215, 8);
                byte[] bArr3 = c0511zV3.vU;
                int i17 = c0511zV3.UU;
                int i18 = (i17 & 1) + (1 | i17);
                long j5 = jLongValue2 >>> 56;
                bArr3[i17] = (byte) ((j5 + 255) - (j5 | 255));
                int i19 = 2;
                int i20 = i17;
                while (i19 != 0) {
                    int i21 = i20 ^ i19;
                    i19 = (i20 & i19) << 1;
                    i20 = i21;
                }
                bArr3[i18] = (byte) ((jLongValue2 >>> 48) & 255);
                bArr3[i20] = (byte) ((-1) - (((-1) - (jLongValue2 >>> 40)) | ((-1) - 255)));
                int i22 = (i17 & 4) + (4 | i17);
                bArr3[(i17 & 3) + (3 | i17)] = (byte) ((-1) - (((-1) - (jLongValue2 >>> 32)) | ((-1) - 255)));
                int i23 = 5;
                int i24 = i17;
                while (i23 != 0) {
                    int i25 = i24 ^ i23;
                    i23 = (i24 & i23) << 1;
                    i24 = i25;
                }
                bArr3[i22] = (byte) ((jLongValue2 >>> 24) & 255);
                bArr3[i24] = (byte) ((-1) - (((-1) - (jLongValue2 >>> 16)) | ((-1) - 255)));
                int i26 = (i17 & 7) + (7 | i17);
                bArr3[(i17 & 6) + (6 | i17)] = (byte) ((-1) - (((-1) - (jLongValue2 >>> 8)) | ((-1) - 255)));
                while (i16 != 0) {
                    int i27 = i17 ^ i16;
                    i16 = (i17 & i16) << 1;
                    i17 = i27;
                }
                bArr3[i26] = (byte) ((-1) - (((-1) - jLongValue2) | ((-1) - 255)));
                c0511zV3.UU = i17;
                long j6 = this.UU;
                this.UU = (j6 & 8) + (j6 | 8);
                return this;
            case 25:
                return (C0431tL) mnz(164824, Long.valueOf(((Long) XV.XGz(386256, Long.valueOf(((Long) objArr[0]).longValue()))).longValue()));
            case 26:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                C0511zV c0511zV4 = (C0511zV) mnz(113315, 2);
                byte[] bArr4 = c0511zV4.vU;
                int i28 = c0511zV4.UU;
                bArr4[i28] = (byte) ((iIntValue2 >>> 8) & 255);
                bArr4[i28 + 1] = (byte) (iIntValue2 & 255);
                c0511zV4.UU = i28 + 2;
                long j7 = this.UU;
                long j8 = 2;
                while (j8 != 0) {
                    long j9 = j7 ^ j8;
                    j8 = (j7 & j8) << 1;
                    j7 = j9;
                }
                this.UU = j7;
                return this;
            case 27:
                return (C0431tL) mnz(200876, Integer.valueOf(((Short) XV.XGz(396557, Short.valueOf((short) ((Integer) objArr[0]).intValue()))).shortValue()));
            case 28:
                String str = (String) objArr[0];
                int iIntValue3 = ((Integer) objArr[1]).intValue();
                int iIntValue4 = ((Integer) objArr[2]).intValue();
                Charset charset = (Charset) objArr[3];
                if (str == null) {
                    int iUU2 = ZK.UU();
                    throw new IllegalArgumentException(C0368kv.BU("JLKCIC|\u001b\u001c\u007fOWOP", (short) (((~22429) & iUU2) | ((~iUU2) & 22429)), (short) (ZK.UU() ^ 28341)));
                }
                if (iIntValue3 < 0) {
                    throw new IllegalAccessError(LK.qU("X/A!>ri3T=zl(\u00140o", (short) (ZK.UU() ^ 14719), (short) (ZK.UU() ^ 14908)) + iIntValue3);
                }
                if (iIntValue4 < iIntValue3) {
                    int iUU3 = KK.UU();
                    StringBuilder sbAppend = new StringBuilder(XW.jU("`dg]SAwH~=WHo>\t\u0011D]DU|\u0003&", (short) (((~(-5543)) & iUU3) | ((~iUU3) & (-5543))), (short) (KK.UU() ^ (-9423)))).append(iIntValue4);
                    int iUU4 = GZ.UU();
                    throw new IllegalArgumentException(sbAppend.append(uq.vU("WtY", (short) ((iUU4 | 1687) & ((~iUU4) | (~1687))))).append(iIntValue3).toString());
                }
                if (iIntValue4 > str.length()) {
                    int iUU5 = C0333iU.UU();
                    StringBuilder sbAppend2 = new StringBuilder(C0388nq.GU("hpeImbbt\u001b8\u0019kkh^bZ ]U]UaT%\n", (short) (((~7965) & iUU5) | ((~iUU5) & 7965)), (short) (C0333iU.UU() ^ 12261))).append(iIntValue4);
                    int iUU6 = Bf.UU();
                    throw new IllegalArgumentException(sbAppend2.append(C0470xS.bU("\u00176\u0019", (short) ((iUU6 | (-6669)) & ((~iUU6) | (~(-6669)))))).append(str.length()).toString());
                }
                if (charset == null) {
                    int iUU7 = Xe.UU();
                    throw new IllegalArgumentException(C0470xS.kU("?E?QSFV\u0003!\"\u0006U]UV", (short) (((~(-9360)) & iUU7) | ((~iUU7) & (-9360)))));
                }
                if (charset.equals(XV.UU)) {
                    return (C0431tL) mnz(406881, str);
                }
                byte[] bytes = str.substring(iIntValue3, iIntValue4).getBytes(charset);
                return (C0431tL) mnz(489268, bytes, 0, Integer.valueOf(bytes.length));
            case 29:
                String str2 = (String) objArr[0];
                return (C0431tL) mnz(355378, str2, 0, Integer.valueOf(str2.length()), (Charset) objArr[1]);
            case 30:
                OutputStream outputStream = (OutputStream) objArr[0];
                long j10 = this.UU;
                if (outputStream == null) {
                    int iUU8 = C0478xe.UU();
                    throw new IllegalArgumentException(QS.PU("mrp\u001b76\u0018eka`", (short) (((~(-29153)) & iUU8) | ((~iUU8) & (-29153)))));
                }
                XV.XGz(108154, Long.valueOf(this.UU), 0L, Long.valueOf(j10));
                C0511zV c0511zV5 = this.bU;
                while (j10 > 0) {
                    int iMin = (int) Math.min(j10, c0511zV5.UU - c0511zV5.bU);
                    outputStream.write(c0511zV5.vU, c0511zV5.bU, iMin);
                    int i29 = c0511zV5.bU;
                    int i30 = iMin;
                    while (i30 != 0) {
                        int i31 = i29 ^ i30;
                        i30 = (i29 & i30) << 1;
                        i29 = i31;
                    }
                    c0511zV5.bU = i29;
                    long j11 = iMin;
                    this.UU -= j11;
                    j10 -= j11;
                    if (c0511zV5.bU == c0511zV5.UU) {
                        C0511zV c0511zV6 = (C0511zV) c0511zV5.mnz(252352, new Object[0]);
                        this.bU = c0511zV6;
                        C0223Hw.Mdz(267804, c0511zV5);
                        c0511zV5 = c0511zV6;
                    }
                }
                return this;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                String str3 = (String) objArr[0];
                return (C0431tL) mnz(20632, str3, 0, Integer.valueOf(str3.length()));
            case 32:
                String str4 = (String) objArr[0];
                int iIntValue5 = ((Integer) objArr[1]).intValue();
                int iIntValue6 = ((Integer) objArr[2]).intValue();
                if (str4 == null) {
                    throw new IllegalArgumentException(C0520zr.VU("a3\u0003U:~W{UwD-ys", (short) (Bf.UU() ^ (-9693))));
                }
                if (iIntValue5 < 0) {
                    int iUU9 = Bf.UU();
                    short s = (short) ((iUU9 | (-19944)) & ((~iUU9) | (~(-19944))));
                    short sUU = (short) (Bf.UU() ^ (-10878));
                    int[] iArr = new int["8z,.^*n\u0011\u0001Pc \u0013\u0013X/".length()];
                    Xr xr = new Xr("8z,.^*n\u0011\u0001Pc \u0013\u0013X/");
                    short s2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i32 = s2 * sUU;
                        int i33 = ((~s) & i32) | ((~i32) & s);
                        while (iBj != 0) {
                            int i34 = i33 ^ iBj;
                            iBj = (i33 & iBj) << 1;
                            i33 = i34;
                        }
                        iArr[s2] = abstractC0283bUUU.kj(i33);
                        int i35 = 1;
                        while (i35 != 0) {
                            int i36 = s2 ^ i35;
                            i35 = (s2 & i35) << 1;
                            s2 = i36 == true ? 1 : 0;
                        }
                    }
                    throw new IllegalAccessError(new String(iArr, 0, s2) + iIntValue5);
                }
                if (iIntValue6 < iIntValue5) {
                    int iUU10 = C0333iU.UU();
                    StringBuilder sbAppend3 = new StringBuilder(C0470xS.UU("isjPvmo\u0004,I.qux{\u0002]\u0004z|\u0011S:", (short) ((iUU10 | 5079) & ((~iUU10) | (~5079))))).append(iIntValue6);
                    int iUU11 = C0478xe.UU();
                    short s3 = (short) (((~(-26812)) & iUU11) | ((~iUU11) & (-26812)));
                    int iUU12 = C0478xe.UU();
                    throw new IllegalArgumentException(sbAppend3.append(ServiceConnectionC0361kT.XU("4Q6", s3, (short) (((~(-5249)) & iUU12) | ((~iUU12) & (-5249))))).append(iIntValue5).toString());
                }
                if (iIntValue6 > str4.length()) {
                    int iUU13 = GZ.UU();
                    StringBuilder sbAppend4 = new StringBuilder(Lq.xU("S\rv:@\u0003\u000eS%F(W\u0007\u0001\u000es!\bp\u007fCz\u0014\u0006qy", (short) (((~27598) & iUU13) | ((~iUU13) & 27598)))).append(iIntValue6);
                    int iUU14 = Xe.UU();
                    short s4 = (short) ((iUU14 | (-22763)) & ((~iUU14) | (~(-22763))));
                    int iUU15 = Xe.UU();
                    short s5 = (short) ((iUU15 | (-17166)) & ((~iUU15) | (~(-17166))));
                    int[] iArr2 = new int["0`\u0011".length()];
                    Xr xr2 = new Xr("0`\u0011");
                    short s6 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                        int i37 = s6 * s5;
                        int i38 = s4;
                        while (i38 != 0) {
                            int i39 = i37 ^ i38;
                            i38 = (i37 & i38) << 1;
                            i37 = i39;
                        }
                        iArr2[s6] = abstractC0283bUUU2.kj(iBj2 - ((s7 | i37) & ((~s7) | (~i37))));
                        int i40 = 1;
                        while (i40 != 0) {
                            int i41 = s6 ^ i40;
                            i40 = (s6 & i40) << 1;
                            s6 = i41 == true ? 1 : 0;
                        }
                    }
                    throw new IllegalArgumentException(sbAppend4.append(new String(iArr2, 0, s6)).append(str4.length()).toString());
                }
                while (iIntValue5 < iIntValue6) {
                    char cCharAt = str4.charAt(iIntValue5);
                    if (cCharAt < 128) {
                        C0511zV c0511zV7 = (C0511zV) mnz(103015, 1);
                        byte[] bArr5 = c0511zV7.vU;
                        int i42 = c0511zV7.UU - iIntValue5;
                        int iMin2 = Math.min(iIntValue6, 2048 - i42);
                        int i43 = (iIntValue5 & 1) + (1 | iIntValue5);
                        bArr5[(iIntValue5 & i42) + (iIntValue5 | i42)] = (byte) cCharAt;
                        while (i43 < iMin2) {
                            char cCharAt2 = str4.charAt(i43);
                            if (cCharAt2 >= 128) {
                                int i44 = ((i42 & i43) + (i42 | i43)) - c0511zV7.UU;
                                int i45 = c0511zV7.UU;
                                c0511zV7.UU = (i45 & i44) + (i45 | i44);
                                this.UU += i44;
                                iIntValue5 = i43;
                            } else {
                                int i46 = 1;
                                int i47 = i43;
                                while (i46 != 0) {
                                    int i48 = i47 ^ i46;
                                    i46 = (i47 & i46) << 1;
                                    i47 = i48;
                                }
                                bArr5[i43 + i42] = (byte) cCharAt2;
                                i43 = i47;
                            }
                        }
                        int i442 = ((i42 & i43) + (i42 | i43)) - c0511zV7.UU;
                        int i452 = c0511zV7.UU;
                        c0511zV7.UU = (i452 & i442) + (i452 | i442);
                        this.UU += i442;
                        iIntValue5 = i43;
                    } else {
                        if (cCharAt < 2048) {
                            objMnz = mnz(51519, Integer.valueOf((cCharAt & '?') | 128));
                        } else if (cCharAt < 55296 || cCharAt > 57343) {
                            int i49 = cCharAt >> '\f';
                            int i50 = cCharAt >> 6;
                            objMnz = mnz(386269, Integer.valueOf(((-1) - ((65535 - cCharAt) | ((-1) - 63))) | 128));
                        } else {
                            int i51 = (iIntValue5 & 1) + (1 | iIntValue5);
                            char cCharAt3 = i51 < iIntValue6 ? str4.charAt(i51) : (char) 0;
                            if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                                iIntValue5 = i51;
                            } else {
                                int i52 = ((((cCharAt - 55297) - (cCharAt | 10239)) << 10) | ((9215 + cCharAt3) - (9215 | cCharAt3))) + 65536;
                                int i53 = i52 >> 18;
                                int i54 = i52 >> 12;
                                int i55 = i52 >> 6;
                                int i56 = 2;
                                while (i56 != 0) {
                                    int i57 = iIntValue5 ^ i56;
                                    i56 = (iIntValue5 & i56) << 1;
                                    iIntValue5 = i57;
                                }
                            }
                        }
                        iIntValue5 = (iIntValue5 & 1) + (iIntValue5 | 1);
                    }
                }
                return this;
            case 33:
                int iIntValue7 = ((Integer) objArr[0]).intValue();
                if (iIntValue7 < 128) {
                    return this;
                }
                if (iIntValue7 < 2048) {
                    return this;
                }
                int iUU16 = qd.UU();
                short s8 = (short) ((iUU16 | (-2663)) & ((~iUU16) | (~(-2663))));
                int[] iArr3 = new int["\u001c4*<3'$4$\"\\\u001f*\u001e\u001eW'%\u001e\"'kP".length()];
                Xr xr3 = new Xr("\u001c4*<3'$4$\"\\\u001f*\u001e\u001eW'%\u001e\"'kP");
                short s9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    int i58 = s8 + s9;
                    iArr3[s9] = abstractC0283bUUU3.kj((i58 & iBj3) + (i58 | iBj3));
                    s9 = (s9 & 1) + (s9 | 1);
                }
                String str5 = new String(iArr3, 0, s9);
                if (iIntValue7 < 65536) {
                    if (iIntValue7 >= 55296 && iIntValue7 <= 57343) {
                        throw new IllegalArgumentException(str5 + Integer.toHexString(iIntValue7));
                    }
                    return this;
                }
                if (iIntValue7 > 1114111) {
                    throw new IllegalArgumentException(str5 + Integer.toHexString(iIntValue7));
                }
                int i59 = (-1) - (((-1) - (iIntValue7 >> 12)) | ((-1) - 63));
                return this;
            case 367:
                return (C0431tL) mnz(66982, (String) objArr[0], Integer.valueOf(((Integer) objArr[1]).intValue()), Integer.valueOf(((Integer) objArr[2]).intValue()));
            case 397:
                return (C0431tL) mnz(437774, Long.valueOf(((Long) objArr[0]).longValue()));
            case 404:
                return (C0431tL) mnz(509872, Integer.valueOf(((Integer) objArr[0]).intValue()));
            case 408:
                return (C0431tL) mnz(77278, (String) objArr[0], Integer.valueOf(((Integer) objArr[1]).intValue()), Integer.valueOf(((Integer) objArr[2]).intValue()), (Charset) objArr[3]);
            case 428:
                return (C0431tL) mnz(484126, Integer.valueOf(((Integer) objArr[0]).intValue()));
            case 466:
                return (C0431tL) mnz(36075, Long.valueOf(((Long) objArr[0]).longValue()));
            case 2472:
                return (C0431tL) mnz(216320, Long.valueOf(((Long) objArr[0]).longValue()));
            case 2897:
                return (C0431tL) mnz(10323, Integer.valueOf(((Integer) objArr[0]).intValue()));
            case 2942:
                return (C0431tL) mnz(422331, (String) objArr[0]);
            case 4912:
                return (C0431tL) mnz(427477, Integer.valueOf(((Integer) objArr[0]).intValue()));
            case 5090:
                return (C0431tL) mnz(108179, (String) objArr[0], (Charset) objArr[1]);
            case 5096:
                return (C0431tL) mnz(417171, Long.valueOf(((Long) objArr[0]).longValue()));
            default:
                return Nrz(iUU, objArr);
        }
    }

    public static String bU() throws ClassNotFoundException {
        int i = ((1798858044 | 959226081) & ((~1798858044) | (~959226081))) ^ (-1377082324);
        int i2 = (((~364368597) & 307378115) | ((~307378115) & 364368597)) ^ (-132496298);
        int iUU = KK.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        short sUU = (short) (KK.UU() ^ i2);
        int[] iArr = new int["A<\u0010{\u0018\u007fX\u0002`Bl^/\u0003cI".length()];
        Xr xr = new Xr("A<\u0010{\u0018\u007fX\u0002`Bl^/\u0003cI");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = (s2 * sUU) ^ s;
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[s2] = abstractC0283bUUU.kj(i3);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s2 ^ i5;
                i5 = (s2 & i5) << 1;
                s2 = i6 == true ? 1 : 0;
            }
        }
        try {
            Class<?> cls = Class.forName(new String(iArr, 0, s2));
            int i7 = ((~568247598) & 1995849726) | ((~1995849726) & 568247598);
            short sUU2 = (short) (qd.UU() ^ ((i7 | (-1462283983)) & ((~i7) | (~(-1462283983)))));
            int[] iArr2 = new int["S\u0005*I~".length()];
            Xr xr2 = new Xr("S\u0005*I~");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                int i8 = sUU2 + s3;
                iArr2[s3] = abstractC0283bUUU2.kj(iBj2 - ((s4 | i8) & ((~s4) | (~i8))));
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = s3 ^ i9;
                    i9 = (s3 & i9) << 1;
                    s3 = i10 == true ? 1 : 0;
                }
            }
            String str = (String) cls.getField(new String(iArr2, 0, s3)).get(null);
            return str.substring(0, Math.min(str.length(), ((~300801939) & 300801971) | ((~300801971) & 300801939)));
        } catch (Exception e) {
            return null;
        }
    }

    private Object yrz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 35:
                InputStream inputStream = (InputStream) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                if (inputStream == null) {
                    int iUU2 = GZ.UU();
                    short s = (short) ((iUU2 | 16303) & ((~iUU2) | (~16303)));
                    short sUU = (short) (GZ.UU() ^ 4980);
                    int[] iArr = new int["HN\u0001\u001f \u0004S[ST".length()];
                    Xr xr = new Xr("HN\u0001\u001f \u0004S[ST");
                    short s2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2))) + sUU);
                        int i2 = 1;
                        while (i2 != 0) {
                            int i3 = s2 ^ i2;
                            i2 = (s2 & i2) << 1;
                            s2 = i3 == true ? 1 : 0;
                        }
                    }
                    throw new IllegalArgumentException(new String(iArr, 0, s2));
                }
                while (true) {
                    if (jLongValue <= 0 && !zBooleanValue) {
                        return null;
                    }
                    C0511zV c0511zV = (C0511zV) mnz(478965, 1);
                    int i4 = inputStream.read(c0511zV.vU, c0511zV.UU, (int) Math.min(jLongValue, 2048 - c0511zV.UU));
                    if (i4 == -1) {
                        if (zBooleanValue) {
                            return null;
                        }
                        throw new EOFException();
                    }
                    int i5 = c0511zV.UU;
                    int i6 = i4;
                    while (i6 != 0) {
                        int i7 = i5 ^ i6;
                        i6 = (i5 & i6) << 1;
                        i5 = i7;
                    }
                    c0511zV.UU = i5;
                    long j = i4;
                    this.UU += j;
                    jLongValue -= j;
                }
            case 286:
                return (C0431tL) mnz(484133, Integer.valueOf(((Integer) objArr[0]).intValue()));
            default:
                return Srz(iUU, objArr);
        }
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw BCU(int i) throws IOException {
        return (InterfaceC0229Jw) yrz(10586, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0353jw
    public int BcU() throws EOFException {
        return ((Integer) yrz(211438, new Object[0])).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public long BvU(ByteString byteString) {
        return ((Long) yrz(15739, byteString)).longValue();
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw DCU(int i) throws IOException {
        return (InterfaceC0229Jw) yrz(376310, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0353jw
    public byte[] DcU(long j) throws EOFException {
        return (byte[]) yrz(211512, Long.valueOf(j));
    }

    public C0431tL DdU(OutputStream outputStream) throws IOException {
        return (C0431tL) yrz(180254, outputStream);
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw FCU(String str, int i, int i2) throws IOException {
        return (InterfaceC0229Jw) yrz(427817, str, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // qe.InterfaceC0353jw
    public String FcU(long j) throws EOFException {
        return (String) yrz(226969, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public long FvU(ByteString byteString, long j) throws IOException {
        return ((Long) yrz(469020, byteString, Long.valueOf(j))).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public String GcU() throws EOFException {
        return (String) yrz(15822, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public long GvU(ByteString byteString, long j) {
        return ((Long) yrz(180625, byteString, Long.valueOf(j))).longValue();
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw HCU(byte[] bArr) throws IOException {
        return (InterfaceC0229Jw) yrz(402076, bArr);
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        yrz(10688, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public long LcU(InterfaceC0372lV interfaceC0372lV) throws IOException {
        return ((Long) yrz(211539, interfaceC0372lV)).longValue();
    }

    public C0431tL LdU(InputStream inputStream) throws IOException {
        return (C0431tL) yrz(252359, inputStream);
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw NCU(ByteString byteString) throws IOException {
        return (InterfaceC0229Jw) yrz(36444, byteString);
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw OCU(long j) throws IOException {
        return (InterfaceC0229Jw) yrz(371197, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public void OcU(C0431tL c0431tL, long j) throws IOException {
        yrz(108549, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw PvU() {
        return (InterfaceC0229Jw) yrz(237303, new Object[0]);
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw QCU(int i) throws IOException {
        return (InterfaceC0229Jw) yrz(5554, Integer.valueOf(i));
    }

    public C0431tL QdU(OutputStream outputStream, long j, long j2) throws IOException {
        return (C0431tL) yrz(272955, outputStream, Long.valueOf(j), Long.valueOf(j2));
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw RCU(String str, int i, int i2, Charset charset) throws IOException {
        return (InterfaceC0229Jw) yrz(314558, str, Integer.valueOf(i), Integer.valueOf(i2), charset);
    }

    @Override // qe.InterfaceC0353jw
    public String RcU(long j, Charset charset) throws EOFException {
        return (String) yrz(144610, Long.valueOf(j), charset);
    }

    @Override // qe.InterfaceC0353jw
    public long RvU(byte b) {
        return ((Long) yrz(98261, Byte.valueOf(b))).longValue();
    }

    @Override // qe.InterfaceC0229Jw
    public long SCU(OV ov) throws IOException {
        return ((Long) yrz(489662, ov)).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public byte[] ScU() {
        return (byte[]) yrz(185813, new Object[0]);
    }

    public C0431tL SdU(InputStream inputStream, long j) throws IOException {
        return (C0431tL) yrz(370810, inputStream, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public int TcU() {
        return ((Integer) yrz(211567, new Object[0])).intValue();
    }

    @Override // qe.InterfaceC0229Jw
    public InterfaceC0229Jw VCU(OV ov, long j) throws IOException {
        return (InterfaceC0229Jw) yrz(TypedValues.Cycle.TYPE_CUSTOM_WAVE_SHAPE, ov, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public boolean VvU() {
        return ((Boolean) yrz(46774, new Object[0])).booleanValue();
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw XCU(int i) throws IOException {
        return (InterfaceC0229Jw) yrz(160078, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw aCU(long j) throws IOException {
        return (InterfaceC0229Jw) yrz(221916, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public long acU() {
        return ((Long) yrz(330071, new Object[0])).longValue();
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return yrz(145042, new Object[0]);
    }

    @Override // qe.OV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        yrz(284094, new Object[0]);
    }

    public boolean equals(Object obj) {
        return ((Boolean) yrz(207223, obj)).booleanValue();
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        yrz(176417, new Object[0]);
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw hCU(long j) throws IOException {
        return (InterfaceC0229Jw) yrz(491722, Long.valueOf(j));
    }

    public int hashCode() {
        return ((Integer) yrz(100386, new Object[0])).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public ByteString hcU() {
        return (ByteString) yrz(182793, new Object[0]);
    }

    public C0431tL hdU(OutputStream outputStream) throws IOException {
        return (C0431tL) yrz(427480, outputStream);
    }

    @Override // qe.InterfaceC0353jw
    public void icU(long j) throws IOException {
        yrz(476365, Long.valueOf(j));
    }

    public String kdU(long j) throws EOFException {
        return (String) yrz(231761, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw lCU(int i) throws IOException {
        return (InterfaceC0229Jw) yrz(13197, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0353jw
    public long lcU() {
        return ((Long) yrz(414907, new Object[0])).longValue();
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw mCU(String str) throws IOException {
        return (InterfaceC0229Jw) yrz(214092, str);
    }

    @Override // qe.InterfaceC0353jw
    public String mcU() {
        return (String) yrz(64757, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw, qe.OV
    public Object mnz(int i, Object... objArr) {
        return yrz(i, objArr);
    }

    @Override // qe.InterfaceC0353jw
    public long mvU(ByteString byteString) throws IOException {
        return ((Long) yrz(440747, byteString)).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public String qcU() throws EOFException {
        return (String) yrz(65762, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public void rCU(long j) throws IOException {
        yrz(60622, Long.valueOf(j));
    }

    List<Integer> rdU() {
        return (List) yrz(25762, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public int read(byte[] bArr) {
        return ((Integer) yrz(318135, bArr)).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public int read(byte[] bArr, int i, int i2) {
        return ((Integer) yrz(34886, bArr, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public byte readByte() {
        return ((Byte) yrz(14294, new Object[0])).byteValue();
    }

    @Override // qe.InterfaceC0353jw
    public void readFully(byte[] bArr) throws IOException {
        yrz(86399, bArr);
    }

    @Override // qe.InterfaceC0353jw
    public int readInt() {
        return ((Integer) yrz(307851, new Object[0])).intValue();
    }

    @Override // qe.InterfaceC0353jw
    public long readLong() {
        return ((Long) yrz(225456, new Object[0])).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public short readShort() {
        return ((Short) yrz(436613, new Object[0])).shortValue();
    }

    @Override // qe.OV
    public C0472xV sCU() {
        return (C0472xV) yrz(14552, new Object[0]);
    }

    @Override // qe.InterfaceC0353jw
    public boolean tcU(long j) {
        return ((Boolean) yrz(102649, Long.valueOf(j))).booleanValue();
    }

    public String toString() {
        return (String) yrz(391106, new Object[0]);
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw uCU(int i) throws IOException {
        return (InterfaceC0229Jw) yrz(51262, Integer.valueOf(i));
    }

    @Override // qe.InterfaceC0353jw
    public short ucU() {
        return ((Short) yrz(483864, new Object[0])).shortValue();
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw vvU() throws IOException {
        return (InterfaceC0229Jw) yrz(185271, new Object[0]);
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw wCU(byte[] bArr, int i, int i2) throws IOException {
        return (InterfaceC0229Jw) yrz(195574, bArr, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // qe.OV
    public long wcU(C0431tL c0431tL, long j) {
        return ((Long) yrz(344938, c0431tL, Long.valueOf(j))).longValue();
    }

    @Override // qe.InterfaceC0353jw
    public long xcU() {
        return ((Long) yrz(61738, new Object[0])).longValue();
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw yCU(String str, Charset charset) throws IOException {
        return (InterfaceC0229Jw) yrz(283190, str, charset);
    }

    @Override // qe.InterfaceC0353jw
    public String ycU(Charset charset) {
        return (String) yrz(293492, charset);
    }

    @Override // qe.InterfaceC0353jw
    public long yvU(byte b, long j) {
        return ((Long) yrz(195645, Byte.valueOf(b), Long.valueOf(j))).longValue();
    }

    @Override // qe.InterfaceC0229Jw
    public /* bridge */ /* synthetic */ InterfaceC0229Jw zCU(long j) throws IOException {
        return (InterfaceC0229Jw) yrz(298646, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0353jw
    public ByteString zcU(long j) throws EOFException {
        return (ByteString) yrz(242046, Long.valueOf(j));
    }
}
