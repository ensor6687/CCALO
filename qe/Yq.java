package qe;

import android.os.Bundle;
import java.lang.reflect.Field;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Yq implements InterfaceC0250Qs {
    C0384nK UU;

    public Yq(C0384nK c0384nK) {
        int iUU = ZK.UU();
        int i = (iUU | (-1651577505)) & ((~iUU) | (~(-1651577505)));
        int iUU2 = Bf.UU();
        String strGU = ServiceConnectionC0361kT.gU("tg/Yp", (short) ((iUU2 | i) & ((~iUU2) | (~i))));
        int iUU3 = qd.UU();
        int i2 = ((~(-253982443)) & 729145044) | ((~729145044) & (-253982443));
        int i3 = ((~i2) & iUU3) | ((~iUU3) & i2);
        int iUU4 = Xe.UU();
        String strKU = C0317gZ.KU("\u000f\u000e", (short) (((~i3) & iUU4) | ((~iUU4) & i3)));
        try {
            Class<?> cls = Class.forName(strGU);
            Field field = 0 != 0 ? cls.getField(strKU) : cls.getDeclaredField(strKU);
            field.setAccessible(true);
            field.set(this, c0384nK);
        } catch (Throwable th) {
        }
    }

    public static AbstractC0246Pv KU(C0409qP c0409qP, byte[] bArr, int i, int i2) {
        if (bArr != null) {
            C0269Yv.nBz(149353, Long.valueOf(bArr.length), Long.valueOf(i), Long.valueOf(i2));
            return new C0311gH(c0409qP, i2, bArr, i);
        }
        int iUU = Xe.UU();
        short s = (short) (((~(-7753)) & iUU) | ((~iUU) & (-7753)));
        int[] iArr = new int["u\u0001\u0003\b{\u0004\r7GF,y\u0004y|".length()];
        Xr xr = new Xr("u\u0001\u0003\b{\u0004\r7GF,y\u0004y|");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = s ^ i3;
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[i3] = abstractC0283bUUU.kj(i4);
            i3++;
        }
        throw new NullPointerException(new String(iArr, 0, i3));
    }

    public static byte[] vU(byte[] bArr) {
        int[] iArr = new int[1582950665 ^ 1582950729];
        int i = ((~1019904640) & 1079615808) | ((~1079615808) & 1019904640);
        int i2 = (i | 2090017736) & ((~i) | (~2090017736));
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        // fill-array-data instruction
        iArr3[0] = 1779033703;
        iArr3[1] = -1150833019;
        iArr3[2] = 1013904242;
        iArr3[3] = -1521486534;
        iArr3[4] = 1359893119;
        iArr3[5] = -1694144372;
        iArr3[6] = 528734635;
        iArr3[7] = 1541459225;
        int[] iArrQU = C0422qs.QU(bArr);
        int length = iArrQU.length;
        int i3 = (1419090006 | 1419089990) & ((~1419090006) | (~1419089990));
        int i4 = length / i3;
        int i5 = 0;
        while (i5 < i4) {
            System.arraycopy(iArrQU, i5 * 16, iArr, 0, i3);
            for (int iUU = C0478xe.UU() ^ 239396567; iUU < iArr.length; iUU = (iUU & 1) + (iUU | 1)) {
                int iGU = C0401pq.gU(iArr[(-2) + iUU]) + iArr[(iUU & (-7)) + ((-7) | iUU)];
                int i6 = -15;
                int i7 = iUU;
                while (i6 != 0) {
                    int i8 = i7 ^ i6;
                    i6 = (i7 & i6) << 1;
                    i7 = i8;
                }
                int iKU = iGU + zg.kU(iArr[i7]);
                int i9 = iArr[(-16) + iUU];
                while (i9 != 0) {
                    int i10 = iKU ^ i9;
                    i9 = (iKU & i9) << 1;
                    iKU = i10;
                }
                iArr[iUU] = iKU;
            }
            System.arraycopy(iArr3, 0, iArr2, 0, iArr3.length);
            for (int i11 = 0; i11 < iArr.length; i11 = (i11 & 1) + (i11 | 1)) {
                int iUU2 = ZK.UU();
                int i12 = iArr2[(iUU2 | 1651575018) & ((~iUU2) | (~1651575018))];
                int iUU3 = Xe.UU();
                int i13 = ((~(-430314907)) & iUU3) | ((~iUU3) & (-430314907));
                int iBU = ThreadFactoryC0394ov.bU(iArr2[i13]);
                while (iBU != 0) {
                    int i14 = i12 ^ iBU;
                    iBU = (i12 & iBU) << 1;
                    i12 = i14;
                }
                int i15 = iArr2[i13];
                int iUU4 = qd.UU();
                int i16 = 262263792 ^ 210802100;
                int iKU2 = C0299eW.KU(i15, iArr2[((~609673208) & iUU4) | ((~iUU4) & 609673208)], iArr2[((~53560898) & i16) | ((~i16) & 53560898)]);
                while (iKU2 != 0) {
                    int i17 = i12 ^ iKU2;
                    iKU2 = (i12 & iKU2) << 1;
                    i12 = i17;
                }
                int i18 = C0264Xk.gU[i11];
                while (i18 != 0) {
                    int i19 = i12 ^ i18;
                    i18 = (i12 & i18) << 1;
                    i12 = i19;
                }
                int i20 = iArr[i11];
                int i21 = (i12 & i20) + (i12 | i20);
                int iUU5 = C0430tK.UU(iArr2[0]);
                int iPU = C0312gK.PU(iArr2[0], iArr2[1], iArr2[2028472499 ^ 2028472497]);
                while (iPU != 0) {
                    int i22 = iUU5 ^ iPU;
                    iPU = (iUU5 & iPU) << 1;
                    iUU5 = i22;
                }
                System.arraycopy(iArr2, 0, iArr2, 1, iArr2.length - 1);
                iArr2[i13] = iArr2[i13] + i21;
                while (iUU5 != 0) {
                    int i23 = i21 ^ iUU5;
                    iUU5 = (i21 & iUU5) << 1;
                    i21 = i23;
                }
                iArr2[0] = i21;
            }
            for (int i24 = 0; i24 < iArr3.length; i24++) {
                iArr3[i24] = iArr3[i24] + iArr2[i24];
            }
            int i25 = 1;
            while (i25 != 0) {
                int i26 = i5 ^ i25;
                i25 = (i5 & i25) << 1;
                i5 = i26;
            }
        }
        return RunnableC0371lK.VU(iArr3);
    }

    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.lang.Throwable] */
    @Override // qe.InterfaceC0250Qs
    public void ZcU(Bundle bundle) {
        Object obj;
        Object obj2;
        int iUU = C0478xe.UU();
        int i = ((~(-33376996)) & 263830251) | ((~263830251) & (-33376996));
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int iUU2 = GZ.UU() ^ (-768022707);
        int iUU3 = Bf.UU();
        short s = (short) ((iUU3 | i2) & ((~iUU3) | (~i2)));
        int iUU4 = Bf.UU();
        if (!bundle.getBoolean(C0290cX.uU("E7DE;B", s, (short) ((iUU4 | iUU2) & ((~iUU4) | (~iUU2)))))) {
            Mq.XU();
            return;
        }
        short sUU = (short) (qd.UU() ^ (Xe.UU() ^ (((~1476025796) & 1314681950) | ((~1314681950) & 1476025796))));
        int[] iArr = new int["j*\u001f&)4-".length()];
        Xr xr = new Xr("j*\u001f&)4-");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = (sUU & sUU) + (sUU | sUU) + sUU;
            int i5 = i3;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i3] = abstractC0283bUUU.kj(iBj - i4);
            i3++;
        }
        String str = new String(iArr, 0, i3);
        int iUU5 = Xe.UU();
        int i7 = ((~432549634) & 7224636) | ((~7224636) & 432549634);
        int i8 = (iUU5 | i7) & ((~iUU5) | (~i7));
        int iUU6 = ZK.UU();
        int i9 = ((~(-1651583318)) & iUU6) | ((~iUU6) & (-1651583318));
        short sUU2 = (short) (KK.UU() ^ i8);
        int iUU7 = KK.UU();
        String strGU = C0388nq.GU("[N\u0016@W", sUU2, (short) (((~i9) & iUU7) | ((~iUU7) & i9)));
        short sUU3 = (short) (GZ.UU() ^ (Bf.UU() ^ (((~1252016082) & 202163939) | ((~202163939) & 1252016082))));
        int[] iArr2 = new int["ij".length()];
        Xr xr2 = new Xr("ij");
        int i10 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int i11 = sUU3 + sUU3;
            iArr2[i10] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i11 & i10) + (i11 | i10)));
            int i12 = 1;
            while (i12 != 0) {
                int i13 = i10 ^ i12;
                i12 = (i10 & i12) << 1;
                i10 = i13;
            }
        }
        String str2 = new String(iArr2, 0, i10);
        try {
            Class<?> cls = Class.forName(strGU);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        ((C0384nK) obj).QZU(str);
        int i14 = ((~802073906) & 1372156400) | ((~1372156400) & 802073906);
        int i15 = (i14 | 2114422958) & ((~i14) | (~2114422958));
        int i16 = (63005855 | 1060147724) & ((~63005855) | (~1060147724));
        int i17 = (i16 | 1022488930) & ((~i16) | (~1022488930));
        int iUU8 = C0333iU.UU();
        short s2 = (short) (((~i15) & iUU8) | ((~iUU8) & i15));
        short sUU4 = (short) (C0333iU.UU() ^ i17);
        int[] iArr3 = new int["`0\u0002W+".length()];
        Xr xr3 = new Xr("`0\u0002W+");
        short s3 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            short s5 = s2;
            int i18 = s2;
            while (i18 != 0) {
                int i19 = s5 ^ i18;
                i18 = (s5 & i18) << 1;
                s5 = i19 == true ? 1 : 0;
            }
            int i20 = s3 * sUU4;
            int i21 = (s5 & i20) + (s5 | i20);
            iArr3[s3] = abstractC0283bUUU3.kj((((~i21) & s4) | ((~s4) & i21)) + iBj2);
            int i22 = 1;
            while (i22 != 0) {
                int i23 = s3 ^ i22;
                i22 = (s3 & i22) << 1;
                s3 = i23 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr3, 0, s3);
        int i24 = ((~1219823221) & 1564107716) | ((~1564107716) & 1219823221);
        int i25 = ((~361706412) & i24) | ((~i24) & 361706412);
        int iUU9 = C0333iU.UU();
        String strVU = uq.vU("\f\u000b", (short) (((~i25) & iUU9) | ((~iUU9) & i25)));
        try {
            Class<?> cls2 = Class.forName(str3);
            Field field2 = 0 != 0 ? cls2.getField(strVU) : cls2.getDeclaredField(strVU);
            field2.setAccessible(true);
            obj2 = field2.get(this);
        } catch (Throwable th2) {
            obj2 = null;
        }
        Mq.BU((C0384nK) obj2);
    }
}
