package qe;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* renamed from: qe.zC, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0504zC {
    public final C0431tL UU;

    C0504zC(C0431tL c0431tL) {
        this.UU = c0431tL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v98, types: [int] */
    public static C0414qb VU(ByteBuffer byteBuffer, long j, long j2, long j3, ByteBuffer byteBuffer2, int i) throws C0291ck {
        C0522zv.QU(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        int i2 = -24;
        while (i2 != 0) {
            int i3 = iCapacity ^ i2;
            i2 = (iCapacity & i2) << 1;
            iCapacity = i3;
        }
        int iUU = Xe.UU();
        int i4 = (iUU | (-430314903)) & ((~iUU) | (~(-430314903)));
        ByteBuffer byteBufferPU = C0410qV.PU(byteBuffer, i4, iCapacity);
        int i5 = 0;
        while (byteBufferPU.hasRemaining()) {
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i5 ^ i6;
                i6 = (i5 & i6) << 1;
                i5 = i7;
            }
            if (byteBufferPU.remaining() < i4) {
                StringBuilder sb = new StringBuilder();
                int i8 = ((~(-100843243)) & 100859359) | ((~100859359) & (-100843243));
                int iUU2 = Xe.UU();
                short s = (short) (((~i8) & iUU2) | ((~iUU2) & i8));
                int[] iArr = new int["#GKLDCE>;6>Cu95GK\t\\V\u000e_QLF\u0001SH`J\u0004R Xx\u0007\t\\\u000f$\u0019\u001f\u0019\u001d\u001dTu\u001f9,3f3;@=;`b".length()];
                Xr xr = new Xr("#GKLDCE>;6>Cu95GK\t\\V\u000e_QLF\u0001SH`J\u0004R Xx\u0007\t\\\u000f$\u0019\u001f\u0019\u001d\u001dTu\u001f9,3f3;@=;`b");
                int i9 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i9] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((~i9) & s) | ((~s) & i9)));
                    i9 = (i9 & 1) + (i9 | 1);
                }
                throw new C0291ck(sb.append(new String(iArr, 0, i9)).append(i5).toString());
            }
            long j4 = byteBufferPU.getLong();
            long j5 = ((583313309306072864L | 8374255025226017442L) & ((~583313309306072864L) | (~8374255025226017442L))) ^ 8948385067350246790L;
            int i10 = ((~1554446217) & 2011046274) | ((~2011046274) & 1554446217);
            int i11 = (i10 | (-729322226)) & ((~i10) | (~(-729322226)));
            int i12 = ((34182043 | 410402833) & ((~34182043) | (~410402833))) ^ (-444579059);
            short sUU = (short) (KK.UU() ^ i11);
            int iUU3 = KK.UU();
            short s2 = (short) (((~i12) & iUU3) | ((~iUU3) & i12));
            int[] iArr2 = new int["*|q\u0002k%sxv!oe\u001eo]ia^2\u0017".length()];
            Xr xr2 = new Xr("*|q\u0002k%sxv!oe\u001eo]ia^2\u0017");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = (sUU & s3) + (sUU | s3) + abstractC0283bUUU2.bj(iHm2);
                iArr2[s3] = abstractC0283bUUU2.kj((iBj & s2) + (iBj | s2));
                int i13 = 1;
                while (i13 != 0) {
                    int i14 = s3 ^ i13;
                    i13 = (s3 & i13) << 1;
                    s3 = i14 == true ? 1 : 0;
                }
            }
            String str = new String(iArr2, 0, s3);
            int iUU4 = GZ.UU();
            int i15 = ((~768032291) & iUU4) | ((~iUU4) & 768032291);
            int iUU5 = GZ.UU();
            short s4 = (short) ((iUU5 | i15) & ((~iUU5) | (~i15)));
            int[] iArr3 = new int["\u0002\u0012\u000ec\u0018/.6282k\u000f:>3<q8BIHPw{".length()];
            Xr xr3 = new Xr("\u0002\u0012\u000ec\u0018/.6282k\u000f:>3<q8BIHPw{");
            int i16 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                int i17 = s4 + s4;
                int i18 = i16;
                while (i18 != 0) {
                    int i19 = i17 ^ i18;
                    i18 = (i17 & i18) << 1;
                    i17 = i19;
                }
                iArr3[i16] = abstractC0283bUUU3.kj(iBj2 - i17);
                i16 = (i16 & 1) + (i16 | 1);
            }
            String str2 = new String(iArr3, 0, i16);
            if (j4 < j5 || j4 > (5735373484900607196L ^ 5735373486320130851L)) {
                throw new C0291ck(str2 + i5 + str + j4);
            }
            int i20 = (int) j4;
            int iPosition = byteBufferPU.position();
            int i21 = (iPosition & i20) + (iPosition | i20);
            if (i20 > byteBufferPU.remaining()) {
                StringBuilder sbAppend = new StringBuilder().append(str2).append(i5).append(str).append(i20);
                int iUU6 = qd.UU() ^ (((~810149124) & 337590736) | ((~337590736) & 810149124));
                int iUU7 = Xe.UU();
                int i22 = (1032238452 | (-606141043)) & ((~1032238452) | (~(-606141043)));
                int i23 = (iUU7 | i22) & ((~iUU7) | (~i22));
                short sUU2 = (short) (GZ.UU() ^ iUU6);
                int iUU8 = GZ.UU();
                short s5 = (short) ((iUU8 | i23) & ((~iUU8) | (~i23)));
                int[] iArr4 = new int["@\u0017d0`1^5]EBj\u0007".length()];
                Xr xr4 = new Xr("@\u0017d0`1^5]EBj\u0007");
                short s6 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                    short s8 = sUU2;
                    int i24 = sUU2;
                    while (i24 != 0) {
                        int i25 = s8 ^ i24;
                        i24 = (s8 & i24) << 1;
                        s8 = i25 == true ? 1 : 0;
                    }
                    int i26 = s6 * s5;
                    while (i26 != 0) {
                        int i27 = s8 ^ i26;
                        i26 = (s8 & i26) << 1;
                        s8 = i27 == true ? 1 : 0;
                    }
                    int i28 = s7 ^ s8;
                    iArr4[s6] = abstractC0283bUUU4.kj((i28 & iBj3) + (i28 | iBj3));
                    s6 = (s6 & 1) + (s6 | 1);
                }
                throw new C0291ck(sbAppend.append(new String(iArr4, 0, s6)).append(byteBufferPU.remaining()).toString());
            }
            int i29 = byteBufferPU.getInt();
            if (i29 == i) {
                SZ sz = i29 == ((614500175 ^ 554052935) ^ 1957637394) ? SZ.kU : SZ.gU;
                int i30 = -4;
                while (i30 != 0) {
                    int i31 = i20 ^ i30;
                    i30 = (i20 & i30) << 1;
                    i20 = i31;
                }
                return new C0414qb(sz, Vq.KU(byteBufferPU, i20), j, j2, j3, byteBuffer2);
            }
            byteBufferPU.position(i21);
        }
        int iUU9 = Xe.UU();
        int i32 = (iUU9 | (-430332176)) & ((~iUU9) | (~(-430332176)));
        int i33 = 716701568 ^ 1949973437;
        int i34 = (i33 | 1586355088) & ((~i33) | (~1586355088));
        int iUU10 = ZK.UU();
        short s9 = (short) (((~i32) & iUU10) | ((~iUU10) & i32));
        int iUU11 = ZK.UU();
        throw new C0291ck(LK.qU("LE=,\u0015\u0002?\u0002l\t? \u0017z$eKI@!\"\u0011mP\t", s9, (short) (((~i34) & iUU11) | ((~iUU11) & i34))));
    }

    private Object sXz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                ByteString byteString = (ByteString) objArr[0];
                wWU(byteString.size(), 127, 0);
                return null;
            case 2:
                List list = (List) objArr[0];
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ByteString asciiLowercase = ((C0355kC) list.get(i2)).bU.toAsciiLowercase();
                    Integer num = (Integer) ((Map) C0466xC.Yuz(226605, new Object[0])).get(asciiLowercase);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        int i3 = 1;
                        while (i3 != 0) {
                            int i4 = iIntValue ^ i3;
                            i3 = (iIntValue & i3) << 1;
                            iIntValue = i4;
                        }
                        wWU(iIntValue, 15, 0);
                        SWU(((C0355kC) list.get(i2)).kU);
                    } else {
                        SWU(asciiLowercase);
                        SWU(((C0355kC) list.get(i2)).kU);
                    }
                }
                return null;
            case 3:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                int iIntValue3 = ((Integer) objArr[1]).intValue();
                int iIntValue4 = ((Integer) objArr[2]).intValue();
                if (iIntValue2 < iIntValue3) {
                } else {
                    int i5 = iIntValue2 - iIntValue3;
                    while (i5 >= 128) {
                        i5 >>>= 7;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public void LWU(List<C0355kC> list) throws IOException {
        sXz(72102, list);
    }

    void SWU(ByteString byteString) throws IOException {
        sXz(123601, byteString);
    }

    public Object mnz(int i, Object... objArr) {
        return sXz(i, objArr);
    }

    void wWU(int i, int i2, int i3) throws IOException {
        sXz(412003, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
