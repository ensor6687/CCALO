package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.Arrays;

/* renamed from: qe.od, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0392od implements InterfaceC0517ze {
    private final InterfaceC0517ze UU;
    private final byte[] bU;

    public C0392od(byte[] bArr, InterfaceC0517ze interfaceC0517ze) throws Throwable {
        this.UU = interfaceC0517ze;
        int iUU = KK.UU() ^ (-376999355);
        int iUU2 = C0478xe.UU();
        Class<?> cls = Class.forName(C0470xS.kU("{p:\bs", (short) (((~iUU) & iUU2) | ((~iUU2) & iUU))));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int iUU3 = GZ.UU() ^ (603701911 ^ (-238863268));
        int i = ((976298270 | 873133666) & ((~976298270) | (~873133666))) ^ (-238786331);
        int iUU4 = Xe.UU();
        short s = (short) ((iUU4 | iUU3) & ((~iUU4) | (~iUU3)));
        int iUU5 = Xe.UU();
        short s2 = (short) ((iUU5 | i) & ((~iUU5) | (~i)));
        int[] iArr = new int["b_m:ceX_F[kU".length()];
        Xr xr = new Xr("b_m:ceX_F[kU");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = s + i2 + abstractC0283bUUU.bj(iHm);
            iArr[i2] = abstractC0283bUUU.kj((iBj & s2) + (iBj | s2));
            i2++;
        }
        Method method = cls.getMethod(new String(iArr, 0, i2), clsArr);
        try {
            method.setAccessible(true);
            this.bU = Arrays.copyOf(bArr, ((Integer) method.invoke(interfaceC0517ze, objArr)).intValue());
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x05cf, code lost:
    
        r7 = java.lang.Class.forName(qe.XW.jU("\u001c\u0013\u0003=;!6=I6\u001eH;h1J-Ie=E", (short) (qe.qd.UU() ^ (((290562565 | 2076971258) & ((~290562565) | (~2076971258))) ^ (-1788713072))), (short) (qe.qd.UU() ^ ((900855063 ^ 857299792) ^ (-111736074)))));
        r6 = new java.lang.Class[0];
        r5 = new java.lang.Object[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x05d9, code lost:
    
        r4 = ((1359545287 | 1207772634) & ((~1359545287) | (~1207772634))) ^ (-385109713);
        r0 = qe.C0478xe.UU();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x05fa, code lost:
    
        r2 = r7.getMethod(qe.uq.vU(">FLO<", (short) ((r0 | r4) & ((~r0) | (~r4)))), r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x05ff, code lost:
    
        r2.setAccessible(true);
        r2.invoke(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x060a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x060f, code lost:
    
        throw r0.getCause();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v325, types: [int] */
    /* JADX WARN: Type inference failed for: r0v330, types: [int] */
    /* JADX WARN: Type inference failed for: r0v358, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int bU(qe.XZ[] r20, java.util.Set r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1759
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0392od.bU(qe.XZ[], java.util.Set):int");
    }

    @Override // qe.InterfaceC0517ze
    public int KvU(byte[] bArr, int i, byte[] bArr2, int i2) throws Throwable {
        short sUU = (short) (Xe.UU() ^ (1838385483 ^ (-1838384359)));
        int[] iArr = new int["F9\u0001A5".length()];
        Xr xr = new Xr("F9\u0001A5");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = sUU + sUU;
            int i5 = sUU;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            int i7 = i3;
            while (i7 != 0) {
                int i8 = i4 ^ i7;
                i7 = (i4 & i7) << 1;
                i4 = i8;
            }
            iArr[i3] = abstractC0283bUUU.kj(i4 + iBj);
            i3++;
        }
        Class<?> cls = Class.forName(new String(iArr, 0, i3));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int i9 = 1885228095 ^ 845634947;
        short sUU2 = (short) (Bf.UU() ^ (((~(-1111057061)) & i9) | ((~i9) & (-1111057061))));
        int[] iArr2 = new int["<\u0001_\u0010S\u0013\u001dg}r\u007fN".length()];
        Xr xr2 = new Xr("<\u0001_\u0010S\u0013\u001dg}r\u007fN");
        int i10 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s = C0495yd.UU[i10 % C0495yd.UU.length];
            int i11 = (sUU2 & sUU2) + (sUU2 | sUU2);
            int i12 = (i11 & i10) + (i11 | i10);
            int i13 = ((~i12) & s) | ((~s) & i12);
            while (iBj2 != 0) {
                int i14 = i13 ^ iBj2;
                iBj2 = (i13 & iBj2) << 1;
                i13 = i14;
            }
            iArr2[i10] = abstractC0283bUUU2.kj(i13);
            i10++;
        }
        Method method = cls.getMethod(new String(iArr2, 0, i10), clsArr);
        try {
            method.setAccessible(true);
            int iIntValue = ((Integer) method.invoke(this, objArr)).intValue();
            InterfaceC0517ze interfaceC0517ze = this.UU;
            int i15 = ((1851177125 | 897413847) & ((~1851177125) | (~897413847))) ^ 1529608100;
            int i16 = (1387418459 | 5043553) & ((~1387418459) | (~5043553));
            int i17 = ((~1392443260) & i16) | ((~i16) & 1392443260);
            int iUU = ZK.UU();
            short s2 = (short) (((~i15) & iUU) | ((~iUU) & i15));
            int iUU2 = ZK.UU();
            Class<?> cls2 = Class.forName(LX.pU("\u0018%\\\u0013O", s2, (short) (((~i17) & iUU2) | ((~iUU2) & i17))));
            Class<?>[] clsArr2 = new Class[((725374990 | 1691522323) & ((~725374990) | (~1691522323))) ^ 1341050137];
            clsArr2[0] = byte[].class;
            clsArr2[1] = Integer.TYPE;
            clsArr2[((~1933418560) & 1933418562) | ((~1933418562) & 1933418560)] = byte[].class;
            clsArr2[(1305269275 ^ 1876622383) ^ 571877431] = Integer.TYPE;
            Object[] objArr2 = new Object[(1100130696 | 1100130700) & ((~1100130696) | (~1100130700))];
            objArr2[0] = bArr;
            objArr2[1] = Integer.valueOf(i);
            objArr2[(((~1100359400) & 6687482) | ((~6687482) & 1100359400)) ^ 1106258960] = bArr2;
            objArr2[(((~1044929489) & 1857437441) | ((~1857437441) & 1044929489)) ^ 1358849235] = Integer.valueOf(i2);
            int i18 = ((~(-838242720)) & 838245500) | ((~838245500) & (-838242720));
            int iUU3 = C0478xe.UU();
            Method method2 = cls2.getMethod(C0470xS.UU("P|\\", (short) (((~i18) & iUU3) | ((~iUU3) & i18))), clsArr2);
            try {
                method2.setAccessible(true);
                method2.invoke(interfaceC0517ze, objArr2);
                byte[] bArr3 = this.bU;
                int i19 = (285634140 | 1851103855) & ((~285634140) | (~1851103855));
                int i20 = (i19 | (-2136203591)) & ((~i19) | (~(-2136203591)));
                int i21 = (1362159615 | (-1362154833)) & ((~1362159615) | (~(-1362154833)));
                short sUU3 = (short) (C0478xe.UU() ^ i20);
                int iUU4 = C0478xe.UU();
                Class<?> cls3 = Class.forName(ServiceConnectionC0361kT.XU("h]'Ps", sUU3, (short) ((iUU4 | i21) & ((~iUU4) | (~i21)))));
                Class<?>[] clsArr3 = new Class[1609293427 ^ 1609293430];
                clsArr3[0] = byte[].class;
                clsArr3[1] = Integer.TYPE;
                clsArr3[(729155968 ^ 1663650184) ^ 1214201866] = byte[].class;
                clsArr3[((~1173043391) & 1173043388) | ((~1173043388) & 1173043391)] = Integer.TYPE;
                clsArr3[242331262 ^ 242331258] = Integer.TYPE;
                Object[] objArr3 = new Object[1030529920 ^ 1030529925];
                objArr3[0] = bArr2;
                objArr3[1] = Integer.valueOf(i2);
                objArr3[1597068108 ^ 1597068110] = bArr3;
                objArr3[(1244100629 | 1244100630) & ((~1244100629) | (~1244100630))] = 0;
                objArr3[((2085121258 | 1625735548) & ((~2085121258) | (~1625735548))) ^ 481209746] = Integer.valueOf(iIntValue);
                int i22 = ((~(-1571581142)) & 1571579214) | ((~1571579214) & (-1571581142));
                short sUU4 = (short) (Xe.UU() ^ (690222744 ^ (-690195872)));
                int iUU5 = Xe.UU();
                short s3 = (short) (((~i22) & iUU5) | ((~iUU5) & i22));
                int[] iArr3 = new int["XR".length()];
                Xr xr3 = new Xr("XR");
                int i23 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    int i24 = i23 * s3;
                    int i25 = ((~sUU4) & i24) | ((~i24) & sUU4);
                    iArr3[i23] = abstractC0283bUUU3.kj((i25 & iBj3) + (i25 | iBj3));
                    i23++;
                }
                Method declaredMethod = cls3.getDeclaredMethod(new String(iArr3, 0, i23), clsArr3);
                try {
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(null, objArr3);
                    System.arraycopy(bArr, i, this.bU, 0, iIntValue);
                    return iIntValue;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    @Override // qe.InterfaceC0517ze
    public int cvU(byte[] bArr, int i, byte[] bArr2, int i2) throws Throwable {
        int i3 = 415310852 ^ 883869213;
        int i4 = (i3 | (-745521066)) & ((~i3) | (~(-745521066)));
        Object[] objArr = new Object[0];
        int i5 = 190626254 ^ 1689550799;
        Method method = Class.forName(C0520zr.VU("1u\u001a:\\", (short) (Xe.UU() ^ i4))).getMethod(ServiceConnectionC0361kT.gU("-*8\u0005.0#*\u0011&6 ", (short) (Bf.UU() ^ ((i5 | (-1877516420)) & ((~i5) | (~(-1877516420)))))), new Class[0]);
        try {
            method.setAccessible(true);
            int iIntValue = ((Integer) method.invoke(this, objArr)).intValue();
            byte[] bArr3 = this.bU;
            int i6 = (1324810348 | 451158753) & ((~1324810348) | (~451158753));
            int i7 = (i6 | 1410545555) & ((~i6) | (~1410545555));
            int iUU = ZK.UU();
            short s = (short) (((~i7) & iUU) | ((~iUU) & i7));
            int[] iArr = new int["\u0013\u0006Mt\u0016".length()];
            Xr xr = new Xr("\u0013\u0006Mt\u0016");
            int i8 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i9 = (s & s) + (s | s);
                int i10 = (i9 & i8) + (i9 | i8);
                iArr[i8] = abstractC0283bUUU.kj((i10 & iBj) + (i10 | iBj));
                i8 = (i8 & 1) + (i8 | 1);
            }
            Class<?> cls = Class.forName(new String(iArr, 0, i8));
            int i11 = (1381075067 | 1660436109) & ((~1381075067) | (~1660436109));
            Class<?>[] clsArr = new Class[(i11 | 816428787) & ((~i11) | (~816428787))];
            clsArr[0] = byte[].class;
            clsArr[1] = Integer.TYPE;
            clsArr[(1657223605 | 1657223607) & ((~1657223605) | (~1657223607))] = byte[].class;
            int i12 = ((~517093687) & 1901745963) | ((~1901745963) & 517093687);
            clsArr[((~1871212063) & i12) | ((~i12) & 1871212063)] = Integer.TYPE;
            clsArr[((~1158690998) & 1158690994) | ((~1158690994) & 1158690998)] = Integer.TYPE;
            Object[] objArr2 = new Object[(1538471745 | 1538471748) & ((~1538471745) | (~1538471748))];
            objArr2[0] = bArr3;
            objArr2[1] = 0;
            objArr2[1277705361 ^ 1277705363] = bArr;
            int i13 = 1300064284 ^ 633505222;
            objArr2[(i13 | 1757408729) & ((~i13) | (~1757408729))] = Integer.valueOf(i);
            objArr2[(((~1348789195) & 1698129315) | ((~1698129315) & 1348789195)) ^ 894666348] = Integer.valueOf(iIntValue);
            Method declaredMethod = cls.getDeclaredMethod(C0300eb.QU("OS", (short) (GZ.UU() ^ ((254189507 ^ 497705504) ^ 311210718))), clsArr);
            try {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, objArr2);
                InterfaceC0517ze interfaceC0517ze = this.UU;
                byte[] bArr4 = this.bU;
                byte[] bArr5 = this.bU;
                int i14 = (((~541371627) & 1953141538) | ((~1953141538) & 541371627)) ^ (-1412315747);
                int i15 = ((1949489894 | 1474654639) & ((~1949489894) | (~1474654639))) ^ (-601347471);
                short sUU = (short) (C0478xe.UU() ^ i14);
                int iUU2 = C0478xe.UU();
                Class<?> cls2 = Class.forName(C0290cX.uU("uh0{e", sUU, (short) (((~i15) & iUU2) | ((~iUU2) & i15))));
                Class<?>[] clsArr2 = new Class[(((~599690112) & 1413860543) | ((~1413860543) & 599690112)) ^ 2012956475];
                clsArr2[0] = byte[].class;
                clsArr2[1] = Integer.TYPE;
                int i16 = ((~1638760648) & 1514991973) | ((~1514991973) & 1638760648);
                clsArr2[((~1004630447) & i16) | ((~i16) & 1004630447)] = byte[].class;
                int i17 = 295910467 ^ 657462099;
                clsArr2[((~915615507) & i17) | ((~i17) & 915615507)] = Integer.TYPE;
                int i18 = (411570510 | 208076445) & ((~411570510) | (~208076445));
                Object[] objArr3 = new Object[((~351203287) & i18) | ((~i18) & 351203287)];
                objArr3[0] = bArr4;
                objArr3[1] = 0;
                objArr3[((~1415358996) & 1415358998) | ((~1415358998) & 1415358996)] = bArr5;
                objArr3[1033110328 ^ 1033110331] = 0;
                int i19 = (1565818762 | 1361507597) & ((~1565818762) | (~1361507597));
                int i20 = ((~208833931) & i19) | ((~i19) & 208833931);
                int iUU3 = ZK.UU();
                short s2 = (short) (((~i20) & iUU3) | ((~iUU3) & i20));
                int[] iArr2 = new int["fzZ".length()];
                Xr xr2 = new Xr("fzZ");
                int i21 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int i22 = s2 + s2 + s2;
                    iArr2[i21] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i22 & i21) + (i22 | i21)));
                    i21++;
                }
                Method method2 = cls2.getMethod(new String(iArr2, 0, i21), clsArr2);
                try {
                    method2.setAccessible(true);
                    method2.invoke(interfaceC0517ze, objArr3);
                    System.arraycopy(this.bU, 0, bArr2, i2, iIntValue);
                    return iIntValue;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    @Override // qe.InterfaceC0517ze
    public int getBlockSize() {
        return this.bU.length;
    }

    @Override // qe.InterfaceC0517ze
    public void reset() throws Throwable {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[this.bU.length];
        secureRandom.nextBytes(bArr);
        for (int i = 0; i < this.bU.length; i++) {
            byte[] bArr2 = this.bU;
            byte b = bArr2[i];
            byte b2 = bArr[i];
            bArr2[i] = (byte) ((b | b2) & ((~b) | (~b2)));
        }
        InterfaceC0517ze interfaceC0517ze = this.UU;
        int i2 = ((973129119 | 1757510998) & ((~973129119) | (~1757510998))) ^ 1388427510;
        int i3 = ((~1106483136) & 492467055) | ((~492467055) & 1106483136);
        int i4 = ((~1554620282) & i3) | ((~i3) & 1554620282);
        int iUU = ZK.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        short sUU = (short) (ZK.UU() ^ i4);
        int[] iArr = new int["m`(s]".length()];
        Xr xr = new Xr("m`(s]");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i6 = i5;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
            iArr[i5] = abstractC0283bUUU.kj(s2 + iBj + sUU);
            int i8 = 1;
            while (i8 != 0) {
                int i9 = i5 ^ i8;
                i8 = (i5 & i8) << 1;
                i5 = i9;
            }
        }
        Object[] objArr = new Object[0];
        int iUU2 = Xe.UU();
        int i10 = (870710495 | 709066782) & ((~870710495) | (~709066782));
        int i11 = (iUU2 | i10) & ((~iUU2) | (~i10));
        int iUU3 = qd.UU();
        Method method = Class.forName(new String(iArr, 0, i5)).getMethod(C0470xS.bU("THWJZ", (short) ((iUU3 | i11) & ((~iUU3) | (~i11)))), new Class[0]);
        try {
            method.setAccessible(true);
            method.invoke(interfaceC0517ze, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
