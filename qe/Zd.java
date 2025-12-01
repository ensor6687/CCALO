package qe;

import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.StringTokenizer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Zd {
    public static final ArrayList<byte[]> UU = new ArrayList<>();

    public static void PU(long j) {
        synchronized (UU) {
            Iterator<byte[]> it2 = UU.iterator();
            while (it2.hasNext()) {
                byte[] next = it2.next();
                String strKU = kU(next);
                int i = (1749901305 | (-1749894611)) & ((~1749901305) | (~(-1749894611)));
                int iUU = C0478xe.UU();
                if (Long.parseLong(new StringTokenizer(strKU, uq.vU(ExifInterface.LONGITUDE_EAST, (short) (((~i) & iUU) | ((~iUU) & i)))).nextToken()) == j) {
                    UU.remove(next);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v57, types: [int] */
    /* JADX WARN: Type inference failed for: r0v61, types: [int] */
    public static byte[] QU() throws Throwable {
        int i = ((~(-507679895)) & 507706098) | ((~507706098) & (-507679895));
        int i2 = (1142096657 | 352222087) & ((~1142096657) | (~352222087));
        int i3 = ((~(-1357731820)) & i2) | ((~i2) & (-1357731820));
        int iUU = qd.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        short sUU = (short) (qd.UU() ^ i3);
        int[] iArr = new int["a\u0019(Uc\u0011rO-\u0016&\u00054\f\"KW\u0013sU]\fs~S\u0014p\u0004Z\u0007iy".length()];
        Xr xr = new Xr("a\u0019(Uc\u0011rO-\u0016&\u00054\f\"KW\u0013sU]\fs~S\u0014p\u0004Z\u0007iy");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = (s2 * sUU) ^ s;
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[s2] = abstractC0283bUUU.kj(i4);
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str = new String(iArr, 0, s2);
        int iUU2 = qd.UU() ^ (1365478852 ^ (-1966408578));
        int iUU3 = Bf.UU();
        Class<?> cls = Class.forName(C0520zr.VU("d.\tm4", (short) (((~iUU2) & iUU3) | ((~iUU3) & iUU2))));
        Class<?>[] clsArr = new Class[1];
        int iUU4 = qd.UU();
        short sUU2 = (short) (KK.UU() ^ ((iUU4 | (-609664453)) & ((~iUU4) | (~(-609664453)))));
        int[] iArr2 = new int["<2F0{9-91v\u001b;8.2*".length()];
        Xr xr2 = new Xr("<2F0{9-91v\u001b;8.2*");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i6 = sUU2 + s3;
            iArr2[s3] = abstractC0283bUUU2.kj((i6 & iBj2) + (i6 | iBj2));
            s3 = (s3 & 1) + (s3 | 1);
        }
        clsArr[0] = Class.forName(new String(iArr2, 0, s3));
        Object[] objArr = {str};
        int iUU5 = C0333iU.UU();
        int i7 = ((~(-953465137)) & iUU5) | ((~iUU5) & (-953465137));
        int iUU6 = GZ.UU();
        short s4 = (short) (((~i7) & iUU6) | ((~iUU6) & i7));
        int[] iArr3 = new int["-\u0016".length()];
        Xr xr3 = new Xr("-\u0016");
        int i8 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            int i9 = (s4 & s4) + (s4 | s4);
            int i10 = (i9 & i8) + (i9 | i8);
            iArr3[i8] = abstractC0283bUUU3.kj((i10 & iBj3) + (i10 | iBj3));
            i8++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr3, 0, i8), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return (byte[]) declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static int UU(int i) {
        int iUU = GZ.UU();
        return (i | iUU) & ((~i) | (~iUU));
    }

    public static byte[] XU(String str) throws Throwable {
        try {
            byte[] bytes = str.getBytes();
            int i = ((~1180917772) & 1180897988) | ((~1180897988) & 1180917772);
            int i2 = ((~726220719) & 726211540) | ((~726211540) & 726220719);
            int iUU = ZK.UU();
            short s = (short) (((~i) & iUU) | ((~iUU) & i));
            int iUU2 = ZK.UU();
            Class<?> cls = Class.forName(C0368kv.BU("|q;hs", s, (short) ((iUU2 | i2) & ((~iUU2) | (~i2)))));
            Object[] objArr = new Object[0];
            Method declaredMethod = cls.getDeclaredMethod(QS.PU("X4", (short) (ZK.UU() ^ (2120126876 ^ 2120143189))), new Class[0]);
            try {
                declaredMethod.setAccessible(true);
                byte[] bArr = (byte[]) declaredMethod.invoke(null, objArr);
                int i3 = 1221201439 ^ 1319487307;
                Class<?> cls2 = Class.forName(Lq.xU("\u000b0'o\n", (short) (C0333iU.UU() ^ (((~107995080) & i3) | ((~i3) & 107995080)))));
                Class<?>[] clsArr = new Class[0];
                Object[] objArr2 = new Object[0];
                int i4 = (626862770 ^ 1091198373) ^ 1683437107;
                int i5 = (1985854859 | 1985845649) & ((~1985854859) | (~1985845649));
                int iUU3 = ZK.UU();
                short s2 = (short) ((iUU3 | i4) & ((~iUU3) | (~i4)));
                int iUU4 = ZK.UU();
                Method declaredMethod2 = cls2.getDeclaredMethod(LX.pU("/S", s2, (short) ((iUU4 | i5) & ((~iUU4) | (~i5)))), clsArr);
                try {
                    declaredMethod2.setAccessible(true);
                    byte[] bArr2 = (byte[]) declaredMethod2.invoke(null, objArr2);
                    int i6 = ((~2075561767) & 1517072745) | ((~1517072745) & 2075561767);
                    int i7 = (i6 | (-567937913)) & ((~i6) | (~(-567937913)));
                    int iUU5 = C0478xe.UU();
                    Class<?> cls3 = Class.forName(C0470xS.UU("XM\u0017;c", (short) ((iUU5 | i7) & ((~iUU5) | (~i7)))));
                    Class<?>[] clsArr2 = new Class[((~308014554) & 308014553) | ((~308014553) & 308014554)];
                    clsArr2[0] = byte[].class;
                    clsArr2[1] = byte[].class;
                    clsArr2[((~1747899018) & 1747899016) | ((~1747899016) & 1747899018)] = byte[].class;
                    Object[] objArr3 = new Object[(1360753677 | 1360753678) & ((~1360753677) | (~1360753678))];
                    objArr3[0] = bytes;
                    objArr3[1] = bArr;
                    objArr3[(1638684873 | 1638684875) & ((~1638684873) | (~1638684875))] = bArr2;
                    int i8 = (((~1726522456) & 1690205009) | ((~1690205009) & 1726522456)) ^ 39240349;
                    int i9 = (1233330312 | 1805027880) & ((~1233330312) | (~1805027880));
                    int i10 = (i9 | 571847940) & ((~i9) | (~571847940));
                    int iUU6 = C0333iU.UU();
                    short s3 = (short) (((~i8) & iUU6) | ((~iUU6) & i8));
                    int iUU7 = C0333iU.UU();
                    Method declaredMethod3 = cls3.getDeclaredMethod(ServiceConnectionC0361kT.XU(" \u000b", s3, (short) (((~i10) & iUU7) | ((~iUU7) & i10))), clsArr2);
                    try {
                        declaredMethod3.setAccessible(true);
                        return (byte[]) declaredMethod3.invoke(null, objArr3);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (Exception e4) {
            return new byte[0];
        }
    }

    public static void gU() throws Exception {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jLongValue = 0;
        int i = ((~720914245) & 720898712) | ((~720898712) & 720914245);
        int i2 = ((~1690219715) & 1690207157) | ((~1690207157) & 1690219715);
        int iUU = GZ.UU();
        short s = (short) (((~i) & iUU) | ((~iUU) & i));
        int iUU2 = GZ.UU();
        short s2 = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int[] iArr = new int["P\u0004!i>\t6PRs\"d\b\u0016]r".length()];
        Xr xr = new Xr("P\u0004!i>\t6PRs\"d\b\u0016]r");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj(iBj - ((i3 | s) & ((~i3) | (~s))));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
        }
        try {
            Class<?> cls = Class.forName(new String(iArr, 0, s3));
            int i6 = ((~2129744100) & 65600138) | ((~65600138) & 2129744100);
            int i7 = ((~(-2098835706)) & i6) | ((~i6) & (-2098835706));
            int i8 = (1073392549 ^ 121230295) ^ (-952316889);
            int iUU3 = C0478xe.UU();
            short s4 = (short) ((iUU3 | i7) & ((~iUU3) | (~i7)));
            int iUU4 = C0478xe.UU();
            jLongValue = ((Long) cls.getMethod(C0368kv.BU("RecdXbiJ`e^Gdhigr", s4, (short) (((~i8) & iUU4) | ((~iUU4) & i8))), new Class[0]).invoke(null, new Object[0])).longValue();
        } catch (Exception e) {
        }
        synchronized (UU) {
            try {
                Iterator<byte[]> it2 = UU.iterator();
                while (it2.hasNext()) {
                    byte[] next = it2.next();
                    String strKU = kU(next);
                    int i9 = 1901349363 ^ (-1901332072);
                    int iUU5 = C0478xe.UU();
                    short s5 = (short) (((~i9) & iUU5) | ((~iUU5) & i9));
                    int[] iArr2 = new int["\u001c".length()];
                    Xr xr2 = new Xr("\u001c");
                    int i10 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i11 = s5 + s5;
                        int i12 = (i11 & s5) + (i11 | s5);
                        int i13 = i10;
                        while (i13 != 0) {
                            int i14 = i12 ^ i13;
                            i13 = (i12 & i13) << 1;
                            i12 = i14;
                        }
                        iArr2[i10] = abstractC0283bUUU2.kj(i12 + iBj2);
                        i10 = (i10 & 1) + (i10 | 1);
                    }
                    StringTokenizer stringTokenizer = new StringTokenizer(strKU, new String(iArr2, 0, i10));
                    stringTokenizer.nextToken();
                    String strNextToken = stringTokenizer.nextToken();
                    String strNextToken2 = stringTokenizer.nextToken();
                    String strNextToken3 = stringTokenizer.nextToken();
                    if (jLongValue - Long.parseLong(stringTokenizer.nextToken()) > (415973810 ^ 415973816) * 1000) {
                        try {
                            arrayList2.add(next);
                            StringBuilder sbAppend = new StringBuilder().append(strNextToken2);
                            int i15 = ((~(-1936526461)) & 1936548336) | ((~1936548336) & (-1936526461));
                            int iUU6 = Xe.UU();
                            short s6 = (short) ((iUU6 | i15) & ((~iUU6) | (~i15)));
                            int[] iArr3 = new int["$".length()];
                            Xr xr3 = new Xr("$");
                            int i16 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                iArr3[i16] = abstractC0283bUUU3.kj((C0495yd.UU[i16 % C0495yd.UU.length] ^ ((s6 + s6) + i16)) + abstractC0283bUUU3.bj(iHm3));
                                int i17 = 1;
                                while (i17 != 0) {
                                    int i18 = i16 ^ i17;
                                    i17 = (i16 & i17) << 1;
                                    i16 = i18;
                                }
                            }
                            arrayList.add(sbAppend.append(new String(iArr3, 0, i16)).append(strNextToken3).toString());
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } else {
                        int i19 = Integer.parseInt(strNextToken);
                        int i20 = 62184215 ^ 62180060;
                        int i21 = (569665331 | 569654306) & ((~569665331) | (~569654306));
                        int iUU7 = GZ.UU();
                        short s7 = (short) ((iUU7 | i20) & ((~iUU7) | (~i20)));
                        short sUU = (short) (GZ.UU() ^ i21);
                        int[] iArr4 = new int["*T;\bu".length()];
                        Xr xr4 = new Xr("*T;\bu");
                        int i22 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj3 = abstractC0283bUUU4.bj(iHm4);
                            short s8 = C0495yd.UU[i22 % C0495yd.UU.length];
                            int i23 = i22 * sUU;
                            int i24 = s7;
                            while (i24 != 0) {
                                int i25 = i23 ^ i24;
                                i24 = (i23 & i24) << 1;
                                i23 = i25;
                            }
                            iArr4[i22] = abstractC0283bUUU4.kj(iBj3 - (s8 ^ i23));
                            i22++;
                        }
                        Class<?> cls2 = Class.forName(new String(iArr4, 0, i22));
                        Class<?>[] clsArr = {Integer.TYPE};
                        Object[] objArr = {Integer.valueOf(i19)};
                        short sUU2 = (short) (qd.UU() ^ ((383646763 | (-383643765)) & ((~383646763) | (~(-383643765)))));
                        int[] iArr5 = new int["\f\r".length()];
                        Xr xr5 = new Xr("\f\r");
                        int i26 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj4 = abstractC0283bUUU5.bj(iHm5);
                            short s9 = sUU2;
                            int i27 = i26;
                            while (i27 != 0) {
                                int i28 = s9 ^ i27;
                                i27 = (s9 & i27) << 1;
                                s9 = i28 == true ? 1 : 0;
                            }
                            iArr5[i26] = abstractC0283bUUU5.kj(iBj4 - s9);
                            int i29 = 1;
                            while (i29 != 0) {
                                int i30 = i26 ^ i29;
                                i29 = (i26 & i29) << 1;
                                i26 = i30;
                            }
                        }
                        Method declaredMethod = cls2.getDeclaredMethod(new String(iArr5, 0, i26), clsArr);
                        try {
                            declaredMethod.setAccessible(true);
                            int iIntValue = ((Integer) declaredMethod.invoke(null, objArr)).intValue();
                            boolean z = false;
                            for (ThreadGroup threadGroup = Thread.currentThread().getThreadGroup(); threadGroup != null; threadGroup = threadGroup.getParent()) {
                                Thread[] threadArr = new Thread[threadGroup.activeCount()];
                                threadGroup.enumerate(threadArr, true);
                                int length = threadArr.length;
                                int i31 = 0;
                                while (true) {
                                    if (i31 >= length) {
                                        break;
                                    }
                                    if (threadArr[i31].getId() == iIntValue) {
                                        z = true;
                                        break;
                                    }
                                    i31++;
                                }
                            }
                            if (!z) {
                                arrayList2.add(next);
                                StringBuilder sbAppend2 = new StringBuilder().append(strNextToken2);
                                int i32 = ((882024701 | 1594454346) & ((~882024701) | (~1594454346))) ^ 1805380693;
                                int i33 = 1651041297 ^ 1651044541;
                                int iUU8 = GZ.UU();
                                short s10 = (short) ((iUU8 | i32) & ((~iUU8) | (~i32)));
                                int iUU9 = GZ.UU();
                                short s11 = (short) (((~i33) & iUU9) | ((~iUU9) & i33));
                                int[] iArr6 = new int[" ".length()];
                                Xr xr6 = new Xr(" ");
                                int i34 = 0;
                                while (xr6.zm()) {
                                    int iHm6 = xr6.hm();
                                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                    int iBj5 = abstractC0283bUUU6.bj(iHm6);
                                    short s12 = s10;
                                    int i35 = i34;
                                    while (i35 != 0) {
                                        int i36 = s12 ^ i35;
                                        i35 = (s12 & i35) << 1;
                                        s12 = i36 == true ? 1 : 0;
                                    }
                                    int i37 = iBj5 - s12;
                                    iArr6[i34] = abstractC0283bUUU6.kj((i37 & s11) + (i37 | s11));
                                    int i38 = 1;
                                    while (i38 != 0) {
                                        int i39 = i34 ^ i38;
                                        i38 = (i34 & i38) << 1;
                                        i34 = i39;
                                    }
                                }
                                arrayList.add(sbAppend2.append(new String(iArr6, 0, i34)).append(strNextToken3).toString());
                            }
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                }
                UU.removeAll(arrayList2);
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    int i40 = 1523088876 ^ 795081328;
                    int i41 = ((~(-1974197764)) & i40) | ((~i40) & (-1974197764));
                    int i42 = ((~(-343947819)) & 343955391) | ((~343955391) & (-343947819));
                    int iUU10 = Bf.UU();
                    StringTokenizer stringTokenizer2 = new StringTokenizer(str, TL.JU("\u0002", (short) (((~i41) & iUU10) | ((~iUU10) & i41)), (short) (Bf.UU() ^ i42)));
                    try {
                        Class.forName(stringTokenizer2.nextToken()).getMethod(stringTokenizer2.nextToken(), new Class[0]).invoke(null, new Object[0]);
                    } catch (Exception e3) {
                        throw e3;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static String kU(byte[] bArr) throws Throwable {
        try {
            int i = 379939737 ^ 379917194;
            int iUU = GZ.UU();
            Class<?> cls = Class.forName(C0470xS.kU("*\u001fh\u0016!", (short) ((iUU | i) & ((~iUU) | (~i)))));
            Class<?>[] clsArr = new Class[0];
            Object[] objArr = new Object[0];
            int i2 = (414944672 | 414970554) & ((~414944672) | (~414970554));
            int i3 = (1621156339 | 1621148540) & ((~1621156339) | (~1621148540));
            short sUU = (short) (GZ.UU() ^ i2);
            short sUU2 = (short) (GZ.UU() ^ i3);
            int[] iArr = new int["d@".length()];
            Xr xr = new Xr("d@");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = (sUU & s) + (sUU | s) + abstractC0283bUUU.bj(iHm);
                int i4 = sUU2;
                while (i4 != 0) {
                    int i5 = iBj ^ i4;
                    i4 = (iBj & i4) << 1;
                    iBj = i5;
                }
                iArr[s] = abstractC0283bUUU.kj(iBj);
                int i6 = 1;
                while (i6 != 0) {
                    int i7 = s ^ i6;
                    i6 = (s & i6) << 1;
                    s = i7 == true ? 1 : 0;
                }
            }
            Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, s), clsArr);
            try {
                declaredMethod.setAccessible(true);
                byte[] bArr2 = (byte[]) declaredMethod.invoke(null, objArr);
                int i8 = (1961071500 | 1509789862) & ((~1961071500) | (~1509789862));
                Class<?> cls2 = Class.forName(C0470xS.bU("]R\u001cIT", (short) (GZ.UU() ^ (((~756952014) & i8) | ((~i8) & 756952014)))));
                Class<?>[] clsArr2 = new Class[0];
                Object[] objArr2 = new Object[0];
                int i9 = (228964867 | 1896827299) & ((~228964867) | (~1896827299));
                int i10 = ((~2091552024) & i9) | ((~i9) & 2091552024);
                int i11 = ((~1094598992) & 377558378) | ((~377558378) & 1094598992);
                int i12 = (i11 | 1472151247) & ((~i11) | (~1472151247));
                int iUU2 = C0333iU.UU();
                short s2 = (short) ((iUU2 | i10) & ((~iUU2) | (~i10)));
                int iUU3 = C0333iU.UU();
                Method declaredMethod2 = cls2.getDeclaredMethod(XW.jU("\u0002d", s2, (short) ((iUU3 | i12) & ((~iUU3) | (~i12)))), clsArr2);
                try {
                    declaredMethod2.setAccessible(true);
                    byte[] bArr3 = (byte[]) declaredMethod2.invoke(null, objArr2);
                    int i13 = 705566523 ^ (-705583307);
                    int iUU4 = Xe.UU();
                    short s3 = (short) ((iUU4 | i13) & ((~iUU4) | (~i13)));
                    int[] iArr2 = new int["\u0017\nQk\u0004".length()];
                    Xr xr2 = new Xr("\u0017\nQk\u0004");
                    short s4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s3 ^ s4));
                        int i14 = 1;
                        while (i14 != 0) {
                            int i15 = s4 ^ i14;
                            i14 = (s4 & i14) << 1;
                            s4 = i15 == true ? 1 : 0;
                        }
                    }
                    Class<?> cls3 = Class.forName(new String(iArr2, 0, s4));
                    Class<?>[] clsArr3 = new Class[((~1265324997) & 1265324998) | ((~1265324998) & 1265324997)];
                    clsArr3[0] = byte[].class;
                    clsArr3[1] = byte[].class;
                    clsArr3[(141061824 | 141061826) & ((~141061824) | (~141061826))] = byte[].class;
                    int i16 = (1690390794 | 363846390) & ((~1690390794) | (~363846390));
                    Object[] objArr3 = new Object[((~1903070207) & i16) | ((~i16) & 1903070207)];
                    objArr3[0] = bArr;
                    objArr3[1] = bArr2;
                    objArr3[((~737145995) & 737145993) | ((~737145993) & 737145995)] = bArr3;
                    int i17 = (740348926 | 740359330) & ((~740348926) | (~740359330));
                    int i18 = ((~68262398) & 68282162) | ((~68282162) & 68262398);
                    int iUU5 = C0333iU.UU();
                    short s5 = (short) (((~i17) & iUU5) | ((~iUU5) & i17));
                    int iUU6 = C0333iU.UU();
                    Method declaredMethod3 = cls3.getDeclaredMethod(LK.qU("D\n", s5, (short) (((~i18) & iUU6) | ((~iUU6) & i18))), clsArr3);
                    try {
                        declaredMethod3.setAccessible(true);
                        return new String((byte[]) declaredMethod3.invoke(null, objArr3));
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (Exception e4) {
            return "";
        }
    }

    public static void vU(String str, String str2) throws Exception {
        int i = 1373452108 ^ 1103869685;
        int iNextInt = new SecureRandom().nextInt(((~1877573190) & i) | ((~i) & 1877573190));
        Yf yf = new Yf(iNextInt, str, str2);
        int iGU = Qf.gU(iNextInt, yf.getId());
        synchronized (UU) {
            long id = yf.getId();
            StringBuilder sbAppend = new StringBuilder().append("").append(iGU);
            int i2 = (695786423 | 695789710) & ((~695786423) | (~695789710));
            int iUU = ZK.UU();
            short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
            int[] iArr = new int["x".length()];
            Xr xr = new Xr("x");
            int i3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[i3 % C0495yd.UU.length] ^ ((s & i3) + (s | i3))));
                i3++;
            }
            String str3 = new String(iArr, 0, i3);
            StringBuilder sbAppend2 = new StringBuilder().append(sbAppend.append(str3).toString());
            int i4 = (int) id;
            int i5 = ((~1664753580) & 943947444) | ((~943947444) & 1664753580);
            int i6 = ((~(-1534658904)) & i5) | ((~i5) & (-1534658904));
            int iUU2 = Bf.UU();
            Class<?> cls = Class.forName(ServiceConnectionC0361kT.gU("VI\u0011<E", (short) (((~i6) & iUU2) | ((~iUU2) & i6))));
            Class<?>[] clsArr = {Integer.TYPE};
            Object[] objArr = {Integer.valueOf(i4)};
            int i7 = ((~302268204) & 1650336561) | ((~1650336561) & 302268204);
            int i8 = ((~1884956300) & i7) | ((~i7) & 1884956300);
            int iUU3 = C0333iU.UU();
            short s2 = (short) ((iUU3 | i8) & ((~iUU3) | (~i8)));
            int[] iArr2 = new int["%$".length()];
            Xr xr2 = new Xr("%$");
            int i9 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                int i10 = s2 + s2;
                int i11 = (i10 & i9) + (i10 | i9);
                iArr2[i9] = abstractC0283bUUU2.kj((i11 & iBj) + (i11 | iBj));
                int i12 = 1;
                while (i12 != 0) {
                    int i13 = i9 ^ i12;
                    i12 = (i9 & i12) << 1;
                    i9 = i13;
                }
            }
            Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, i9), clsArr);
            try {
                declaredMethod.setAccessible(true);
                StringBuilder sbAppend3 = new StringBuilder().append((sbAppend2.append(((Integer) declaredMethod.invoke(null, objArr)).intValue()).append(str3).toString() + str + str3) + str2 + str3);
                long jLongValue = 0;
                try {
                    int i14 = ((~(-1150468516)) & 1150452377) | ((~1150452377) & (-1150468516));
                    int iUU4 = C0478xe.UU();
                    short s3 = (short) (((~i14) & iUU4) | ((~iUU4) & i14));
                    int[] iArr3 = new int["3)A+r0(4(m\u0016;00$+".length()];
                    Xr xr3 = new Xr("3)A+r0(4(m\u0016;00$+");
                    int i15 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        int i16 = ((~i15) & s3) | ((~s3) & i15);
                        iArr3[i15] = abstractC0283bUUU3.kj((i16 & iBj2) + (i16 | iBj2));
                        int i17 = 1;
                        while (i17 != 0) {
                            int i18 = i15 ^ i17;
                            i17 = (i15 & i17) << 1;
                            i15 = i18;
                        }
                    }
                    jLongValue = ((Long) Class.forName(new String(iArr3, 0, i15)).getMethod(C0290cX.uU("GXTSEMR1EH?&ACB>G", (short) (C0333iU.UU() ^ (1661739464 ^ 1661749607)), (short) (C0333iU.UU() ^ (2049078145 ^ 2049077264))), new Class[0]).invoke(null, new Object[0])).longValue();
                } catch (Exception e) {
                }
                UU.add(XU(sbAppend3.append(jLongValue).toString()));
                yf.start();
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
    }

    public static byte[] xU() throws Throwable {
        int i = ((~(-844310475)) & 844326661) | ((~844326661) & (-844310475));
        int iUU = KK.UU();
        short s = (short) (((~i) & iUU) | ((~iUU) & i));
        int[] iArr = new int["PQM\u001e\"\u001aHL&-W('&'#451],*-Xk8d2d4e1".length()];
        Xr xr = new Xr("PQM\u001e\"\u001aHL&-W('&'#451],*-Xk8d2d4e1");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = (s | i2) & ((~s) | (~i2));
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[i2] = abstractC0283bUUU.kj(i3);
            i2++;
        }
        String str = new String(iArr, 0, i2);
        int i5 = ((~(-814562969)) & 814573003) | ((~814573003) & (-814562969));
        int i6 = (2025733053 | (-2025719931)) & ((~2025733053) | (~(-2025719931)));
        int iUU2 = Bf.UU();
        short s2 = (short) (((~i5) & iUU2) | ((~iUU2) & i5));
        short sUU = (short) (Bf.UU() ^ i6);
        int[] iArr2 = new int["5(o7$".length()];
        Xr xr2 = new Xr("5(o7$");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i8 = s2 + i7;
            iArr2[i7] = abstractC0283bUUU2.kj(((i8 & iBj2) + (i8 | iBj2)) - sUU);
            i7++;
        }
        Class<?> cls = Class.forName(new String(iArr2, 0, i7));
        Class<?>[] clsArr = new Class[1];
        short sUU2 = (short) (C0478xe.UU() ^ (ZK.UU() ^ (-1651604407)));
        int[] iArr3 = new int["\u0017\u000f%\u0011^\u001e\u0014\"\u001cc\n,+#)#".length()];
        Xr xr3 = new Xr("\u0017\u000f%\u0011^\u001e\u0014\"\u001cc\n,+#)#");
        int i9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            int i10 = sUU2 + sUU2;
            int i11 = (i10 & sUU2) + (i10 | sUU2);
            int i12 = i9;
            while (i12 != 0) {
                int i13 = i11 ^ i12;
                i12 = (i11 & i12) << 1;
                i11 = i13;
            }
            iArr3[i9] = abstractC0283bUUU3.kj(iBj3 - i11);
            i9++;
        }
        clsArr[0] = Class.forName(new String(iArr3, 0, i9));
        Object[] objArr = {str};
        int iUU3 = KK.UU();
        int i14 = ((~1403728278) & 1171496778) | ((~1171496778) & 1403728278);
        int i15 = (iUU3 | i14) & ((~iUU3) | (~i14));
        int i16 = (703226925 | 703206316) & ((~703226925) | (~703206316));
        int iUU4 = GZ.UU();
        short s3 = (short) (((~i15) & iUU4) | ((~iUU4) & i15));
        int iUU5 = GZ.UU();
        short s4 = (short) ((iUU5 | i16) & ((~iUU5) | (~i16)));
        int[] iArr4 = new int["\u0017\u007f".length()];
        Xr xr4 = new Xr("\u0017\u007f");
        int i17 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj4 = abstractC0283bUUU4.bj(iHm4);
            short s5 = s3;
            int i18 = i17;
            while (i18 != 0) {
                int i19 = s5 ^ i18;
                i18 = (s5 & i18) << 1;
                s5 = i19 == true ? 1 : 0;
            }
            iArr4[i17] = abstractC0283bUUU4.kj((s5 & iBj4) + (s5 | iBj4) + s4);
            i17++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr4, 0, i17), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return (byte[]) declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
