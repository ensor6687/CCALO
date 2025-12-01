package qe;

import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Rq implements SX {
    public final HashMap<String, List<GW>> UU = new HashMap<>();

    private Object Iwz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 363:
                C0508zP c0508zP = (C0508zP) objArr[0];
                List<GW> list = this.UU.get((String) c0508zP.mnz(236908, new Object[0]));
                if (list != null) {
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                this.UU.put(c0508zP.kU, arrayList);
                return arrayList;
            case 383:
                this.UU.clear();
                return true;
            case 407:
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> it2 = this.UU.keySet().iterator();
                while (it2.hasNext()) {
                    arrayList2.addAll(this.UU.get(it2.next()));
                }
                return arrayList2;
            case 432:
                C0508zP c0508zP2 = (C0508zP) objArr[0];
                List<GW> list2 = (List) objArr[1];
                List<GW> list3 = this.UU.get((String) c0508zP2.mnz(211158, new Object[0]));
                ArrayList arrayList3 = new ArrayList();
                for (GW gw : list2) {
                    for (GW gw2 : list3) {
                        if (gw.kU.equals(gw2.kU)) {
                            arrayList3.add(gw2);
                        }
                    }
                }
                list3.removeAll(arrayList3);
                list3.addAll(list2);
                return null;
            case AuthApiStatusCodes.AUTH_API_CLIENT_ERROR /* 3002 */:
                C0508zP c0508zP3 = (C0508zP) objArr[0];
                GW gw3 = (GW) objArr[1];
                return Boolean.valueOf(gw3 != null ? this.UU.get(c0508zP3).remove(gw3) : false);
            default:
                return null;
        }
    }

    public static Object gwz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                throw new IOException(String.format((String) objArr[0], (Object[]) objArr[1]));
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v251, types: [int] */
    /* JADX WARN: Type inference failed for: r0v279, types: [int] */
    /* JADX WARN: Type inference failed for: r0v62, types: [int] */
    public static List kU(String str) {
        Object[] objArr;
        Constructor<?> constructor;
        ArrayList arrayList = new ArrayList();
        try {
            int i = 2025104119 ^ 496000625;
            short sUU = (short) (C0478xe.UU() ^ (((~(-1696891774)) & i) | ((~i) & (-1696891774))));
            int[] iArr = new int["XNbL\u0018^\\PR\u0013^LR\u000f:HN#EG?".length()];
            Xr xr = new Xr("XNbL\u0018^\\PR\u0013^LR\u000f:HN#EG?");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = (sUU & s) + (sUU | s);
                while (iBj != 0) {
                    int i3 = i2 ^ iBj;
                    iBj = (i2 & iBj) << 1;
                    i2 = i3;
                }
                iArr[s] = abstractC0283bUUU.kj(i2);
                s = (s & 1) + (s | 1);
            }
            Class<?> cls = Class.forName(new String(iArr, 0, s));
            Class<?>[] clsArr = new Class[1];
            int i4 = ((~(-1829047966)) & 1829049813) | ((~1829049813) & (-1829047966));
            int iUU = C0478xe.UU();
            short s2 = (short) (((~i4) & iUU) | ((~iUU) & i4));
            int[] iArr2 = new int["\u0001v\u000bt@}q}u;_\u007f|rvn".length()];
            Xr xr2 = new Xr("\u0001v\u000bt@}q}u;_\u007f|rvn");
            int i5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i6 = (s2 & s2) + (s2 | s2);
                int i7 = i5;
                while (i7 != 0) {
                    int i8 = i6 ^ i7;
                    i7 = (i6 & i7) << 1;
                    i6 = i8;
                }
                while (iBj2 != 0) {
                    int i9 = i6 ^ iBj2;
                    iBj2 = (i6 & iBj2) << 1;
                    i6 = i9;
                }
                iArr2[i5] = abstractC0283bUUU2.kj(i6);
                i5 = (i5 & 1) + (i5 | 1);
            }
            clsArr[0] = Class.forName(new String(iArr2, 0, i5));
            objArr = new Object[]{str};
            constructor = cls.getConstructor(clsArr);
        } catch (Throwable th) {
        }
        try {
            constructor.setAccessible(true);
            ZipFile zipFile = (ZipFile) constructor.newInstance(objArr);
            short sUU2 = (short) (Bf.UU() ^ (212456590 ^ (-212454342)));
            int[] iArr3 = new int["g>FBD".length()];
            Xr xr3 = new Xr("g>FBD");
            int i10 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i11 = ((~i10) & sUU2) | ((~sUU2) & i10);
                while (iBj3 != 0) {
                    int i12 = i11 ^ iBj3;
                    iBj3 = (i11 & iBj3) << 1;
                    i11 = i12;
                }
                iArr3[i10] = abstractC0283bUUU3.kj(i11);
                i10 = (i10 & 1) + (i10 | 1);
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance(new String(iArr3, 0, i10));
                int i13 = (401705293 | 1100161818) & ((~401705293) | (~1100161818));
                int i14 = ((~1449306145) & i13) | ((~i13) & 1449306145);
                int i15 = (((~1644635164) & 839410766) | ((~839410766) & 1644635164)) ^ 1343174805;
                int iUU2 = ZK.UU();
                short s3 = (short) ((iUU2 | i14) & ((~iUU2) | (~i14)));
                short sUU3 = (short) (ZK.UU() ^ i15);
                int[] iArr4 = new int["F<P:\u0006LJ>@\u0001L:@|(6<\u001135-".length()];
                Xr xr4 = new Xr("F<P:\u0006LJ>@\u0001L:@|(6<\u001135-");
                int i16 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i17 = s3 + i16;
                    while (iBj4 != 0) {
                        int i18 = i17 ^ iBj4;
                        iBj4 = (i17 & iBj4) << 1;
                        i17 = i18;
                    }
                    iArr4[i16] = abstractC0283bUUU4.kj(i17 - sUU3);
                    i16++;
                }
                Class<?> cls2 = Class.forName(new String(iArr4, 0, i16));
                Class<?>[] clsArr2 = new Class[0];
                Object[] objArr2 = new Object[0];
                int i19 = (((~1196783663) & 1489500574) | ((~1489500574) & 1196783663)) ^ (-529718040);
                int iUU3 = C0478xe.UU();
                Method method = cls2.getMethod(C0470xS.kU("Xbih`]l", (short) (((~i19) & iUU3) | ((~iUU3) & i19))), clsArr2);
                try {
                    method.setAccessible(true);
                    Enumeration enumeration = (Enumeration) method.invoke(zipFile, objArr2);
                    while (enumeration.hasMoreElements()) {
                        ZipEntry zipEntry = (ZipEntry) enumeration.nextElement();
                        int i20 = ((1674120119 | 1617238546) & ((~1674120119) | (~1617238546))) ^ (-61612100);
                        int i21 = ((~(-628291652)) & 628292521) | ((~628292521) & (-628291652));
                        int iUU4 = qd.UU();
                        short s4 = (short) (((~i20) & iUU4) | ((~iUU4) & i20));
                        int iUU5 = qd.UU();
                        Class<?> cls3 = Class.forName(C0388nq.GU("2(<&q86*,l8&,h\u0014\"({$)&,", s4, (short) (((~i21) & iUU5) | ((~iUU5) & i21))));
                        Class<?>[] clsArr3 = new Class[0];
                        Object[] objArr3 = new Object[0];
                        int i22 = ((460986648 | 1630127157) & ((~460986648) | (~1630127157))) ^ (-2052308567);
                        int iUU6 = Xe.UU();
                        Method method2 = cls3.getMethod(C0470xS.bU("\u0011\u0010 z\u000f\u001c\u0015", (short) ((iUU6 | i22) & ((~iUU6) | (~i22)))), clsArr3);
                        try {
                            method2.setAccessible(true);
                            String str2 = (String) method2.invoke(zipEntry, objArr3);
                            int i23 = 479984789 ^ 2120160935;
                            int i24 = ((~1657058708) & i23) | ((~i23) & 1657058708);
                            short sUU4 = (short) (C0333iU.UU() ^ (1553011004 ^ 1553006981));
                            int iUU7 = C0333iU.UU();
                            if (str2.startsWith(XW.jU("\u00058;\u001e\u001cw\u0019\b3", sUU4, (short) ((iUU7 | i24) & ((~iUU7) | (~i24)))))) {
                                int i25 = 1291715605 ^ 1184796774;
                                int i26 = (i25 | (-174123831)) & ((~i25) | (~(-174123831)));
                                int iUU8 = qd.UU();
                                short s5 = (short) (((~i26) & iUU8) | ((~iUU8) & i26));
                                int[] iArr5 = new int["5XXE".length()];
                                Xr xr5 = new Xr("5XXE");
                                int i27 = 0;
                                while (xr5.zm()) {
                                    int iHm5 = xr5.hm();
                                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                    iArr5[i27] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((s5 | i27) & ((~s5) | (~i27))));
                                    i27++;
                                }
                                if (str2.endsWith(new String(iArr5, 0, i27))) {
                                    int i28 = (1836550874 | 199681615) & ((~1836550874) | (~199681615));
                                    int i29 = (i28 | (-1720781466)) & ((~i28) | (~(-1720781466)));
                                    int i30 = ((1682451665 | 276141502) & ((~1682451665) | (~276141502))) ^ (-1950204195);
                                    int iUU9 = C0478xe.UU();
                                    short s6 = (short) (((~i29) & iUU9) | ((~iUU9) & i29));
                                    short sUU5 = (short) (C0478xe.UU() ^ i30);
                                    int[] iArr6 = new int["\u001f_S\t\f*v&\u007f\b\u0013L)!\u0018\u0006?_\\.Y".length()];
                                    Xr xr6 = new Xr("\u001f_S\t\f*v&\u007f\b\u0013L)!\u0018\u0006?_\\.Y");
                                    short s7 = 0;
                                    while (xr6.zm()) {
                                        int iHm6 = xr6.hm();
                                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                        int iBj5 = abstractC0283bUUU6.bj(iHm6);
                                        int i31 = s7 * sUU5;
                                        iArr6[s7] = abstractC0283bUUU6.kj(iBj5 - (((~s6) & i31) | ((~i31) & s6)));
                                        s7 = (s7 & 1) + (s7 | 1);
                                    }
                                    try {
                                        Class<?> cls4 = Class.forName(new String(iArr6, 0, s7));
                                        Class<?>[] clsArr4 = new Class[1];
                                        int i32 = ((~(-1647518899)) & 1647525826) | ((~1647525826) & (-1647518899));
                                        int i33 = (((~1716883038) & 1315000629) | ((~1315000629) & 1716883038)) ^ (-674539655);
                                        int iUU10 = C0478xe.UU();
                                        short s8 = (short) (((~i32) & iUU10) | ((~iUU10) & i32));
                                        short sUU6 = (short) (C0478xe.UU() ^ i33);
                                        int[] iArr7 = new int["kcye3{{qu8\u0006u}<iy\u0002W\u0002\t\b\u0010".length()];
                                        Xr xr7 = new Xr("kcye3{{qu8\u0006u}<iy\u0002W\u0002\t\b\u0010");
                                        short s9 = 0;
                                        while (xr7.zm()) {
                                            int iHm7 = xr7.hm();
                                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                            iArr7[s9] = abstractC0283bUUU7.kj((abstractC0283bUUU7.bj(iHm7) - ((s8 & s9) + (s8 | s9))) - sUU6);
                                            int i34 = 1;
                                            while (i34 != 0) {
                                                int i35 = s9 ^ i34;
                                                i34 = (s9 & i34) << 1;
                                                s9 = i35 == true ? 1 : 0;
                                            }
                                        }
                                        clsArr4[0] = Class.forName(new String(iArr7, 0, s9));
                                        Object[] objArr4 = {zipEntry};
                                        short sUU7 = (short) (C0478xe.UU() ^ ((((~2114453843) & 1930501043) | ((~1930501043) & 2114453843)) ^ (-219755606)));
                                        int[] iArr8 = new int["pm{OstxvTtqc^i".length()];
                                        Xr xr8 = new Xr("pm{OstxvTtqc^i");
                                        int i36 = 0;
                                        while (xr8.zm()) {
                                            int iHm8 = xr8.hm();
                                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                                            int iBj6 = abstractC0283bUUU8.bj(iHm8);
                                            int i37 = sUU7 + sUU7 + sUU7;
                                            int i38 = i36;
                                            while (i38 != 0) {
                                                int i39 = i37 ^ i38;
                                                i38 = (i37 & i38) << 1;
                                                i37 = i39;
                                            }
                                            while (iBj6 != 0) {
                                                int i40 = i37 ^ iBj6;
                                                iBj6 = (i37 & iBj6) << 1;
                                                i37 = i40;
                                            }
                                            iArr8[i36] = abstractC0283bUUU8.kj(i37);
                                            i36 = (i36 & 1) + (i36 | 1);
                                        }
                                        Method method3 = cls4.getMethod(new String(iArr8, 0, i36), clsArr4);
                                        try {
                                            method3.setAccessible(true);
                                            InputStream inputStream = (InputStream) method3.invoke(zipFile, objArr4);
                                            arrayList.add((X509Certificate) certificateFactory.generateCertificate(inputStream));
                                            inputStream.close();
                                        } catch (InvocationTargetException e) {
                                            throw e.getCause();
                                        }
                                    } catch (Exception e2) {
                                    }
                                }
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    }
                    int i41 = (2118822277 | (-2118833470)) & ((~2118822277) | (~(-2118833470)));
                    int iUU11 = qd.UU();
                    short s10 = (short) ((iUU11 | i41) & ((~iUU11) | (~i41)));
                    int[] iArr9 = new int["\u0001Fk|[G0\u0010I=\u000e\u0015\b;K4\tTO*Z".length()];
                    Xr xr9 = new Xr("\u0001Fk|[G0\u0010I=\u000e\u0015\b;K4\tTO*Z");
                    int i42 = 0;
                    while (xr9.zm()) {
                        int iHm9 = xr9.hm();
                        AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                        int iBj7 = abstractC0283bUUU9.bj(iHm9);
                        int i43 = s10 + s10;
                        int i44 = C0495yd.UU[i42 % C0495yd.UU.length] ^ ((i43 & i42) + (i43 | i42));
                        iArr9[i42] = abstractC0283bUUU9.kj((i44 & iBj7) + (i44 | iBj7));
                        int i45 = 1;
                        while (i45 != 0) {
                            int i46 = i42 ^ i45;
                            i45 = (i42 & i45) << 1;
                            i42 = i46;
                        }
                    }
                    Class<?> cls5 = Class.forName(new String(iArr9, 0, i42));
                    Class<?>[] clsArr5 = new Class[0];
                    Object[] objArr5 = new Object[0];
                    int i47 = (1387888381 ^ 1042394653) ^ (-1821944417);
                    int i48 = ((39111974 | 1009712716) & ((~39111974) | (~1009712716))) ^ (-1048211356);
                    int iUU12 = qd.UU();
                    short s11 = (short) ((iUU12 | i47) & ((~iUU12) | (~i47)));
                    int iUU13 = qd.UU();
                    short s12 = (short) ((iUU13 | i48) & ((~iUU13) | (~i48)));
                    int[] iArr10 = new int["\u001c;0wE".length()];
                    Xr xr10 = new Xr("\u001c;0wE");
                    int i49 = 0;
                    while (xr10.zm()) {
                        int iHm10 = xr10.hm();
                        AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                        int iBj8 = abstractC0283bUUU10.bj(iHm10);
                        short s13 = C0495yd.UU[i49 % C0495yd.UU.length];
                        int i50 = i49 * s12;
                        int i51 = s11;
                        while (i51 != 0) {
                            int i52 = i50 ^ i51;
                            i51 = (i50 & i51) << 1;
                            i50 = i52;
                        }
                        iArr10[i49] = abstractC0283bUUU10.kj(iBj8 - ((s13 | i50) & ((~s13) | (~i50))));
                        i49++;
                    }
                    Method method4 = cls5.getMethod(new String(iArr10, 0, i49), clsArr5);
                    try {
                        method4.setAccessible(true);
                        method4.invoke(zipFile, objArr5);
                        return arrayList;
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                } catch (InvocationTargetException e5) {
                    throw e5.getCause();
                }
            } catch (Throwable th2) {
                int i53 = 141671602 ^ 1482712098;
                int i54 = ((~(-1343333883)) & i53) | ((~i53) & (-1343333883));
                int iUU14 = Bf.UU();
                try {
                    Class<?> cls6 = Class.forName(C0470xS.UU("vn\u0005p>\u0007\u0007|\u0001C\u0011\u0001\tGt\u0005\rc\b\f\u0006", (short) ((iUU14 | i54) & ((~iUU14) | (~i54)))));
                    Class<?>[] clsArr6 = new Class[0];
                    Object[] objArr6 = new Object[0];
                    int i55 = (908789233 | 908807362) & ((~908789233) | (~908807362));
                    int i56 = ((670346635 | 1781226393) & ((~670346635) | (~1781226393))) ^ 1306524848;
                    int iUU15 = ZK.UU();
                    short s14 = (short) ((iUU15 | i55) & ((~iUU15) | (~i55)));
                    short sUU8 = (short) (ZK.UU() ^ i56);
                    int[] iArr11 = new int["r|\u0001\u0006x".length()];
                    Xr xr11 = new Xr("r|\u0001\u0006x");
                    short s15 = 0;
                    while (xr11.zm()) {
                        int iHm11 = xr11.hm();
                        AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                        int iBj9 = abstractC0283bUUU11.bj(iHm11) - (s14 + s15);
                        int i57 = sUU8;
                        while (i57 != 0) {
                            int i58 = iBj9 ^ i57;
                            i57 = (iBj9 & i57) << 1;
                            iBj9 = i58;
                        }
                        iArr11[s15] = abstractC0283bUUU11.kj(iBj9);
                        s15 = (s15 & 1) + (s15 | 1);
                    }
                    Method method5 = cls6.getMethod(new String(iArr11, 0, s15), clsArr6);
                    try {
                        method5.setAccessible(true);
                        method5.invoke(zipFile, objArr6);
                    } catch (InvocationTargetException e6) {
                        throw e6.getCause();
                    }
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (InvocationTargetException e7) {
            throw e7.getCause();
        }
    }

    @Override // qe.SX
    public List<GW> DvU(C0508zP c0508zP) {
        return (List) Iwz(113663, c0508zP);
    }

    @Override // qe.SX
    public List<GW> QvU() {
        return (List) Iwz(185807, new Object[0]);
    }

    @Override // qe.SX
    public void YPU(C0508zP c0508zP, List<GW> list) {
        Iwz(129182, c0508zP, list);
    }

    @Override // qe.SX
    public Object mnz(int i, Object... objArr) {
        return Iwz(i, objArr);
    }
}
