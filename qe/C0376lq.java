package qe;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* renamed from: qe.lq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0376lq extends NX implements CX {
    public List<VX> KU = new ArrayList();

    private Object cVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                if (this.kU == null) {
                    this.kU = new LinkedHashMap();
                }
                this.kU.put(str, str2);
                return this;
            case 2:
                return (GX) new C0388nq(this.bU, this.UU, this.gU, this.kU, this.KU).mnz(257501, new Object[0]);
            case 3:
                this.kU = (Map) objArr[0];
                return this;
            case 4:
                this.UU = objArr[0];
                return this;
            case 5:
                this.bU = (String) objArr[0];
                return this;
            case 6:
                this.KU.add(new VX((String) objArr[0], (String) objArr[1], (File) objArr[2]));
                return this;
            case 7:
                String str3 = (String) objArr[0];
                Map map = (Map) objArr[1];
                for (String str4 : map.keySet()) {
                    this.KU.add(new VX(str3, str4, (File) map.get(str4)));
                }
                return this;
            case 283:
                String str5 = (String) objArr[0];
                String str6 = (String) objArr[1];
                if (this.gU == null) {
                    this.gU = new LinkedHashMap();
                }
                this.gU.put(str5, str6);
                return this;
            case TypedValues.Cycle.TYPE_VISIBILITY /* 402 */:
                this.gU = (Map) objArr[0];
                return this;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v285, types: [int] */
    /* JADX WARN: Type inference failed for: r0v295, types: [int] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.Throwable] */
    public static void kU() throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        Object[] objArr;
        Constructor<?> constructor;
        Object[] objArr2;
        Method method;
        if (C0350jg.vU()) {
            return;
        }
        List<String> listBU = C0281bH.bU();
        boolean z = false;
        String strVU = C0520zr.VU("\u0018Si\u0006\u0005", (short) (GZ.UU() ^ ((523380294 | 523372416) & ((~523380294) | (~523372416)))));
        int iUU = Xe.UU();
        int i = (1986584942 | (-1875805406)) & ((~1986584942) | (~(-1875805406)));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = ZK.UU();
        String strGU = ServiceConnectionC0361kT.gU("/!", (short) (((~i2) & iUU2) | ((~iUU2) & i2)));
        try {
            Class<?> cls = Class.forName(strVU);
            Field field = 0 != 0 ? cls.getField(strGU) : cls.getDeclaredField(strGU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        TreeMap treeMap = new TreeMap((Map) obj);
        String strKU = C0317gZ.KU(";.u 6", (short) (ZK.UU() ^ (((1967495789 | 1565868456) & ((~1967495789) | (~1565868456))) ^ 672173171)));
        int i3 = 1079544679 ^ (-1079565890);
        int iUU3 = Xe.UU();
        String strQU = C0300eb.QU("\u001b\u001a", (short) ((iUU3 | i3) & ((~iUU3) | (~i3))));
        try {
            Class<?> cls2 = Class.forName(strKU);
            Field field2 = 0 != 0 ? cls2.getField(strQU) : cls2.getDeclaredField(strQU);
            field2.setAccessible(true);
            obj2 = field2.get(null);
        } catch (Throwable th2) {
            obj2 = null;
        }
        long jLongValue = ((Long) obj2).longValue();
        long size = treeMap.size();
        long j = (jLongValue & size) + (jLongValue | size);
        int i4 = ((~1105633208) & 1417221153) | ((~1417221153) & 1105633208);
        int i5 = ((~(-362785960)) & i4) | ((~i4) & (-362785960));
        short sUU = (short) (Bf.UU() ^ (1448272646 ^ (-1448277152)));
        int iUU4 = Bf.UU();
        String strUU = C0290cX.uU("tg/Yo", sUU, (short) (((~i5) & iUU4) | ((~iUU4) & i5)));
        int i6 = 1710549773 ^ 1953029746;
        String strKU2 = C0470xS.kU("^_", (short) (Bf.UU() ^ (((~(-295437463)) & i6) | ((~i6) & (-295437463)))));
        Long lValueOf = Long.valueOf(j);
        try {
            Class<?> cls3 = Class.forName(strUU);
            Field field3 = 0 != 0 ? cls3.getField(strKU2) : cls3.getDeclaredField(strKU2);
            field3.setAccessible(true);
            field3.set(null, lValueOf);
        } catch (Throwable th3) {
        }
        for (String str : listBU) {
            try {
                int i7 = 751371994 ^ 1134374866;
                int i8 = (i7 | (-1867785809)) & ((~i7) | (~(-1867785809)));
                int i9 = 1140133388 ^ 666067402;
                Class<?> cls4 = Class.forName(C0388nq.GU("5+?)t;9-/o;)/k\u0017%+\u007f\"$\u001c", (short) (qd.UU() ^ i8), (short) (qd.UU() ^ ((i9 | (-1682321012)) & ((~i9) | (~(-1682321012)))))));
                Class<?>[] clsArr = new Class[1];
                short sUU2 = (short) (ZK.UU() ^ (1035748979 ^ 1035731072));
                int[] iArr = new int["aYo[)h^lf.Tvumsm".length()];
                Xr xr = new Xr("aYo[)h^lf.Tvumsm");
                int i10 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i11 = (sUU2 & sUU2) + (sUU2 | sUU2);
                    int i12 = i10;
                    while (i12 != 0) {
                        int i13 = i11 ^ i12;
                        i12 = (i11 & i12) << 1;
                        i11 = i13;
                    }
                    iArr[i10] = abstractC0283bUUU.kj(iBj - i11);
                    i10 = (i10 & 1) + (i10 | 1);
                }
                clsArr[0] = Class.forName(new String(iArr, 0, i10));
                objArr = new Object[]{str};
                constructor = cls4.getConstructor(clsArr);
            } catch (ZipException e) {
                z = true;
            } catch (IOException e2) {
                z = true;
            } catch (Exception e3) {
            }
            try {
                constructor.setAccessible(true);
                ZipFile zipFile = (ZipFile) constructor.newInstance(objArr);
                int i14 = 1965477108 ^ 1586478343;
                int i15 = (i14 | (-732524551)) & ((~i14) | (~(-732524551)));
                int i16 = (1828286346 | 927723586) & ((~1828286346) | (~927723586));
                int i17 = (i16 | (-1538432442)) & ((~i16) | (~(-1538432442)));
                short sUU3 = (short) (qd.UU() ^ i15);
                int iUU5 = qd.UU();
                short s = (short) ((iUU5 | i17) & ((~iUU5) | (~i17)));
                int[] iArr2 = new int["sc*IE\u000b,-\"A.g\u0005\u0005`)VpT\tj".length()];
                Xr xr2 = new Xr("sc*IE\u000b,-\"A.g\u0005\u0005`)VpT\tj");
                short s2 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i18 = sUU3 + sUU3;
                    int i19 = s2 * s;
                    int i20 = C0495yd.UU[s2 % C0495yd.UU.length] ^ ((i18 & i19) + (i18 | i19));
                    while (iBj2 != 0) {
                        int i21 = i20 ^ iBj2;
                        iBj2 = (i20 & iBj2) << 1;
                        i20 = i21;
                    }
                    iArr2[s2] = abstractC0283bUUU2.kj(i20);
                    s2 = (s2 & 1) + (s2 | 1);
                }
                try {
                    Class<?> cls5 = Class.forName(new String(iArr2, 0, s2));
                    Class<?>[] clsArr2 = new Class[0];
                    Object[] objArr3 = new Object[0];
                    int i22 = 1136116788 ^ 1136110810;
                    int iUU6 = ZK.UU();
                    short s3 = (short) ((iUU6 | i22) & ((~iUU6) | (~i22)));
                    int[] iArr3 = new int[",)7\u0010*5,".length()];
                    Xr xr3 = new Xr(",)7\u0010*5,");
                    short s4 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[s4] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s3 | s4) & ((~s3) | (~s4))));
                        s4 = (s4 & 1) + (s4 | 1);
                    }
                    Method method2 = cls5.getMethod(new String(iArr3, 0, s4), clsArr2);
                    try {
                        method2.setAccessible(true);
                        if (((String) method2.invoke(zipFile, objArr3)).equals(str)) {
                            int i23 = (1045301550 | 1149026321) & ((~1045301550) | (~1149026321));
                            int i24 = (i23 | (-2050137458)) & ((~i23) | (~(-2050137458)));
                            int i25 = (((~1663266724) & 1964612536) | ((~1964612536) & 1663266724)) ^ (-372961017);
                            int iUU7 = C0478xe.UU();
                            Class<?> cls6 = Class.forName(LK.qU("|*[R9m\t\n+YB;^\tQf\nJ\b\u0017,", (short) ((iUU7 | i24) & ((~iUU7) | (~i24))), (short) (C0478xe.UU() ^ i25)));
                            Class<?>[] clsArr3 = new Class[0];
                            Object[] objArr4 = new Object[0];
                            int i26 = (2029882665 | 2029882988) & ((~2029882665) | (~2029882988));
                            int i27 = ((~362733629) & 1207087329) | ((~1207087329) & 362733629);
                            int i28 = (i27 | 1382842150) & ((~i27) | (~1382842150));
                            int iUU8 = GZ.UU();
                            short s5 = (short) ((iUU8 | i26) & ((~iUU8) | (~i26)));
                            short sUU4 = (short) (GZ.UU() ^ i28);
                            int[] iArr4 = new int["EOVUMJY".length()];
                            Xr xr4 = new Xr("EOVUMJY");
                            int i29 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                iArr4[i29] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - (s5 + i29)) - sUU4);
                                i29++;
                            }
                            Method method3 = cls6.getMethod(new String(iArr4, 0, i29), clsArr3);
                            try {
                                method3.setAccessible(true);
                                Enumeration enumeration = (Enumeration) method3.invoke(zipFile, objArr4);
                                while (enumeration.hasMoreElements()) {
                                    if (!Fq.VU((ZipEntry) enumeration.nextElement(), treeMap)) {
                                        z = true;
                                    }
                                }
                            } catch (InvocationTargetException e4) {
                                throw e4.getCause();
                            }
                        } else {
                            z = true;
                        }
                        int i30 = (1290710192 | 1290712087) & ((~1290710192) | (~1290712087));
                        int iUU9 = C0333iU.UU();
                        Class<?> cls7 = Class.forName(QS.PU("kau_+qoce&q_e\"M[a6XZR", (short) ((iUU9 | i30) & ((~iUU9) | (~i30)))));
                        Class<?>[] clsArr4 = new Class[0];
                        Object[] objArr5 = new Object[0];
                        short sUU5 = (short) (Bf.UU() ^ ((((~2056247921) & 1484729876) | ((~1484729876) & 2056247921)) ^ (-586217675)));
                        int[] iArr5 = new int["}^%\b\u0014".length()];
                        Xr xr5 = new Xr("}^%\b\u0014");
                        int i31 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj3 = abstractC0283bUUU5.bj(iHm5);
                            short s6 = C0495yd.UU[i31 % C0495yd.UU.length];
                            int i32 = (sUU5 & sUU5) + (sUU5 | sUU5) + i31;
                            int i33 = (s6 | i32) & ((~s6) | (~i32));
                            iArr5[i31] = abstractC0283bUUU5.kj((i33 & iBj3) + (i33 | iBj3));
                            i31 = (i31 & 1) + (i31 | 1);
                        }
                        Method method4 = cls7.getMethod(new String(iArr5, 0, i31), clsArr4);
                        try {
                            method4.setAccessible(true);
                            method4.invoke(zipFile, objArr5);
                        } catch (InvocationTargetException e5) {
                            throw e5.getCause();
                        }
                    } catch (InvocationTargetException e6) {
                        throw e6.getCause();
                    }
                } catch (Throwable th4) {
                    int i34 = (((~626444904) & 2068800955) | ((~2068800955) & 626444904)) ^ 1578738668;
                    short sUU6 = (short) (ZK.UU() ^ (233840987 ^ 233834471));
                    int iUU10 = ZK.UU();
                    try {
                        Class<?> cls8 = Class.forName(LX.pU("\u0019<u\u001dNtVzF\u0011\\\b\\n$yLMk.\u0011", sUU6, (short) (((~i34) & iUU10) | ((~iUU10) & i34))));
                        Class<?>[] clsArr5 = new Class[0];
                        objArr2 = new Object[0];
                        int i35 = (261340837 | 147685071) & ((~261340837) | (~147685071));
                        int i36 = (i35 | 123659788) & ((~i35) | (~123659788));
                        int iUU11 = C0333iU.UU();
                        method = cls8.getMethod(C0470xS.UU("\u0011\u001b\u001f$\u0017", (short) (((~i36) & iUU11) | ((~iUU11) & i36))), clsArr5);
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    try {
                        method.setAccessible(true);
                        method.invoke(zipFile, objArr2);
                        throw th4;
                    } catch (InvocationTargetException e7) {
                        throw e7.getCause();
                    }
                }
            } catch (InvocationTargetException e8) {
                throw e8.getCause();
            }
        }
        TreeMap treeMap2 = new TreeMap((Map) treeMap);
        Iterator it2 = treeMap2.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            int i37 = (1153150373 ^ 1436383467) ^ 287757954;
            short sUU7 = (short) (C0333iU.UU() ^ (((~1695746604) & 1695749485) | ((~1695749485) & 1695746604)));
            int iUU12 = C0333iU.UU();
            String strXU = ServiceConnectionC0361kT.XU("g\\&Rj", sUU7, (short) (((~i37) & iUU12) | ((~iUU12) & i37)));
            int i38 = 212312943 ^ 1148746887;
            int i39 = ((~1222622300) & i38) | ((~i38) & 1222622300);
            int i40 = ((~1816896382) & 1816919338) | ((~1816919338) & 1816896382);
            int iUU13 = GZ.UU();
            short s7 = (short) ((iUU13 | i39) & ((~iUU13) | (~i39)));
            short sUU8 = (short) (GZ.UU() ^ i40);
            int[] iArr6 = new int["\u0018x".length()];
            Xr xr6 = new Xr("\u0018x");
            short s8 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj4 = abstractC0283bUUU6.bj(iHm6);
                int i41 = (s8 * sUU8) ^ s7;
                while (iBj4 != 0) {
                    int i42 = i41 ^ iBj4;
                    iBj4 = (i41 & iBj4) << 1;
                    i41 = i42;
                }
                iArr6[s8] = abstractC0283bUUU6.kj(i41);
                int i43 = 1;
                while (i43 != 0) {
                    int i44 = s8 ^ i43;
                    i43 = (s8 & i43) << 1;
                    s8 = i44 == true ? 1 : 0;
                }
            }
            String str2 = new String(iArr6, 0, s8);
            try {
                Class<?> cls9 = Class.forName(strXU);
                Field field4 = 0 != 0 ? cls9.getField(str2) : cls9.getDeclaredField(str2);
                field4.setAccessible(true);
                obj3 = field4.get(null);
            } catch (Throwable th6) {
                obj3 = null;
            }
            Long l = (Long) ((Map) obj3).get(entry.getKey());
            if (l == null) {
                z = true;
                break;
            }
            long jLongValue2 = l.longValue();
            long j2 = ((1048984957462296749L | 5515559321705281516L) & ((~1048984957462296749L) | (~5515559321705281516L))) ^ (-4757364406297112767L);
            long j3 = (j2 + jLongValue2) - (j2 | jLongValue2);
            int i45 = (827179262 | 810965421) & ((~827179262) | (~810965421));
            long j4 = jLongValue2 << (((~18585971) & i45) | ((~i45) & 18585971));
            if ((((~j4) & j3) | ((~j3) & j4)) != 0) {
                treeMap.remove(entry.getKey());
            }
        }
        treeMap2.clear();
        if (treeMap.size() != 0) {
            z = true;
        }
        if (z) {
            int i46 = 1965815571 ^ (-1965786805);
            int iUU14 = qd.UU();
            Object[] objArr6 = new Object[0];
            int i47 = 1947261659 ^ 1538264034;
            Method declaredMethod = Class.forName(C0520zr.VU(";\u007f\u00169f", (short) ((iUU14 | i46) & ((~iUU14) | (~i46))))).getDeclaredMethod(ServiceConnectionC0361kT.gU("WV", (short) (C0478xe.UU() ^ ((i47 | (-799073825)) & ((~i47) | (~(-799073825)))))), new Class[0]);
            try {
                declaredMethod.setAccessible(true);
                if (((Boolean) declaredMethod.invoke(null, objArr6)).booleanValue()) {
                    z = false;
                }
            } catch (InvocationTargetException e9) {
                throw e9.getCause();
            }
        }
        if (z) {
            C0432tW.vU();
        } else {
            Qq.PU();
        }
    }

    @Override // qe.CX
    public /* bridge */ /* synthetic */ NX PcU(Map map) {
        return (NX) cVz(31302, map);
    }

    public C0376lq Tz(String str, Map<String, File> map) {
        return (C0376lq) cVz(509857, str, map);
    }

    @Override // qe.NX
    public /* bridge */ /* synthetic */ NX jh(Map map) {
        return (NX) cVz(298703, map);
    }

    @Override // qe.NX, qe.CX
    public Object mnz(int i, Object... objArr) {
        return cVz(i, objArr);
    }
}
