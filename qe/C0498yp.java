package qe;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.zip.CRC32;

/* renamed from: qe.yp, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0498yp {
    public static String UU = null;
    public static int[] bU = null;
    public static final String[] gU = null;
    public static String[] kU = null;

    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v91, types: [java.lang.Throwable] */
    static {
        int i = (235707646 | (-235724647)) & ((~235707646) | (~(-235724647)));
        int iUU = qd.UU();
        Object[] objArr = new Object[0];
        int i2 = ((~526557222) & 526554477) | ((~526554477) & 526557222);
        int i3 = 1442272693 ^ 1442274399;
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int iUU3 = C0333iU.UU();
        Method declaredMethod = Class.forName(uq.vU("TI\u000f[W", (short) ((iUU | i) & ((~iUU) | (~i))))).getDeclaredMethod(LK.qU("#\u0016%", s, (short) ((iUU3 | i3) & ((~iUU3) | (~i3)))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(null, objArr);
            int i4 = ((301595752 | 1909314994) & ((~301595752) | (~1909314994))) ^ 1614021398;
            int i5 = 1168330479 ^ 1451958490;
            int i6 = (i5 | 321391937) & ((~i5) | (~321391937));
            int iUU4 = GZ.UU();
            String strBU = C0368kv.BU("\u000e\u0003L\u0019\u0011", (short) ((iUU4 | i4) & ((~iUU4) | (~i4))), (short) (GZ.UU() ^ i6));
            String strPU = QS.PU("ts", (short) (Bf.UU() ^ ((((~1869947873) & 2100424827) | ((~2100424827) & 1869947873)) ^ (-306495013))));
            try {
                Class<?> cls = Class.forName(strBU);
                Field field = 0 != 0 ? cls.getField(strPU) : cls.getDeclaredField(strPU);
                field.setAccessible(true);
                field.set(null, str);
            } catch (Throwable th) {
            }
            String strXU = Lq.xU("\fGsW{@ \u00148qt\u000ew1d}.9cN\\.?xX=.\u0003>;UCZ=x\\N-!<\u0018\u0014YXsz", (short) (qd.UU() ^ (514857121 ^ (-514880246))));
            int i7 = ((~1756388128) & 2028063422) | ((~2028063422) & 1756388128);
            int i8 = ((~273779453) & i7) | ((~i7) & 273779453);
            int i9 = 1433164903 ^ 1433163682;
            short sUU = (short) (GZ.UU() ^ i8);
            int iUU5 = GZ.UU();
            String strPU2 = LX.pU("nv?8UL|silU(mc\u001c2|\nah\u000b\u0019y\u001a\u0012G\u001b*\u001e\u0004\u0007jYh\u000bv0|;e\u0014\u001cN\u0010", sUU, (short) (((~i9) & iUU5) | ((~iUU5) & i9)));
            int i10 = ((~(-1707440196)) & 1707437384) | ((~1707437384) & (-1707440196));
            int iUU6 = C0478xe.UU();
            String[] strArr = {C0470xS.UU("/<;|1AB?=HJF\u0006:JK?IMMES\u0010KSTQPVP\u00183[\\YX^X", (short) ((iUU6 | i10) & ((~iUU6) | (~i10)))), strXU, strPU2};
            int i11 = (442886899 | 1138509677) & ((~442886899) | (~1138509677));
            int i12 = ((~(-1505329343)) & i11) | ((~i11) & (-1505329343));
            int i13 = (1463348489 | (-1463322006)) & ((~1463348489) | (~(-1463322006)));
            int iUU7 = C0478xe.UU();
            short s2 = (short) ((iUU7 | i12) & ((~iUU7) | (~i12)));
            int iUU8 = C0478xe.UU();
            short s3 = (short) (((~i13) & iUU8) | ((~iUU8) & i13));
            int[] iArr = new int["i^(tl".length()];
            Xr xr = new Xr("i^(tl");
            int i14 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s4 = s2;
                int i15 = i14;
                while (i15 != 0) {
                    int i16 = s4 ^ i15;
                    i15 = (s4 & i15) << 1;
                    s4 = i16 == true ? 1 : 0;
                }
                int i17 = iBj - s4;
                iArr[i14] = abstractC0283bUUU.kj((i17 & s3) + (i17 | s3));
                i14 = (i14 & 1) + (i14 | 1);
            }
            String str2 = new String(iArr, 0, i14);
            int i18 = (156469815 | 156486160) & ((~156469815) | (~156486160));
            int i19 = (((~1531410569) & 695406074) | ((~695406074) & 1531410569)) ^ 1916030380;
            int iUU9 = C0333iU.UU();
            short s5 = (short) ((iUU9 | i18) & ((~iUU9) | (~i18)));
            int iUU10 = C0333iU.UU();
            short s6 = (short) (((~i19) & iUU10) | ((~iUU10) & i19));
            int[] iArr2 = new int["+i".length()];
            Xr xr2 = new Xr("+i");
            int i20 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i20] = abstractC0283bUUU2.kj(((i20 * s6) ^ s5) + abstractC0283bUUU2.bj(iHm2));
                i20++;
            }
            String str3 = new String(iArr2, 0, i20);
            try {
                Class<?> cls2 = Class.forName(str2);
                Field field2 = 0 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
                field2.setAccessible(true);
                field2.set(null, strArr);
            } catch (Throwable th2) {
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX WARN: Type inference failed for: r0v132, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v153, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v170, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.Throwable] */
    public static boolean QU(zg zgVar) throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        ApplicationInfo applicationInfoUU = FV.UU();
        if (applicationInfoUU == null) {
            return false;
        }
        int iUU = C0333iU.UU();
        int i = (2068982294 | 1132906799) & ((~2068982294) | (~1132906799));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int i3 = 67009584 ^ 1252012962;
        int i4 = ((~(-1230900106)) & i3) | ((~i3) & (-1230900106));
        short sUU = (short) (Bf.UU() ^ i2);
        short sUU2 = (short) (Bf.UU() ^ i4);
        int[] iArr = new int["\u0018\u007fLmA\u0016\u0018<@_=\u000e\u0016y\u0007clD\u001cy\b\u001be=>\u0017\u0001\t&\u007faahD".length()];
        Xr xr = new Xr("\u0018\u007fLmA\u0016\u0018<@_=\u000e\u0016y\u0007clD\u001cy\b\u001be=>\u0017\u0001\t&\u007faahD");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s * sUU2) ^ sUU));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s ^ i5;
                i5 = (s & i5) << 1;
                s = i6 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s);
        int iUU2 = C0478xe.UU();
        int i7 = (1221860877 | (-1183893996)) & ((~1221860877) | (~(-1183893996)));
        int i8 = (iUU2 | i7) & ((~iUU2) | (~i7));
        int i9 = ((~(-1294514833)) & 1294499895) | ((~1294499895) & (-1294514833));
        int iUU3 = Bf.UU();
        short s2 = (short) (((~i8) & iUU3) | ((~iUU3) & i8));
        short sUU3 = (short) (Bf.UU() ^ i9);
        int[] iArr2 = new int["tr\u0007tX~\t".length()];
        Xr xr2 = new Xr("tr\u0007tX~\t");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s3] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (s2 + s3)) - sUU3);
            int i10 = 1;
            while (i10 != 0) {
                int i11 = s3 ^ i10;
                i10 = (s3 & i10) << 1;
                s3 = i11 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s3);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 1 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(applicationInfoUU);
        } catch (Throwable th) {
            obj = null;
        }
        int i12 = ((1397598078 | 2130239949) & ((~1397598078) | (~2130239949))) ^ (-766860239);
        int iUU4 = KK.UU();
        short s4 = (short) (((~i12) & iUU4) | ((~iUU4) & i12));
        int[] iArr3 = new int["\u001b'\u001c)%\u001e\u0018`\u0015 \u001e#\u0013\u001b X\u001a\u0016Ug\u0016\u0015\u0010\f\u0005\u0002\u0014\b\r\u000bd\t\u007f\b".length()];
        Xr xr3 = new Xr("\u001b'\u001c)%\u001e\u0018`\u0015 \u001e#\u0013\u001b X\u001a\u0016Ug\u0016\u0015\u0010\f\u0005\u0002\u0014\b\r\u000bd\t\u007f\b");
        int i13 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj = abstractC0283bUUU3.bj(iHm3);
            int i14 = (s4 & s4) + (s4 | s4);
            int i15 = (i14 & s4) + (i14 | s4) + i13;
            while (iBj != 0) {
                int i16 = i15 ^ iBj;
                iBj = (i15 & iBj) << 1;
                i15 = i16;
            }
            iArr3[i13] = abstractC0283bUUU3.kj(i15);
            i13++;
        }
        String str3 = new String(iArr3, 0, i13);
        int i17 = ((~665445999) & 665441292) | ((~665441292) & 665445999);
        int iUU5 = ZK.UU();
        short s5 = (short) (((~i17) & iUU5) | ((~iUU5) & i17));
        int[] iArr4 = new int["\\*\r_\u0014\u000fq".length()];
        Xr xr4 = new Xr("\\*\r_\u0014\u000fq");
        int i18 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4);
            short s6 = C0495yd.UU[i18 % C0495yd.UU.length];
            int i19 = (s5 & s5) + (s5 | s5);
            int i20 = (i19 & i18) + (i19 | i18);
            int i21 = ((~i20) & s6) | ((~s6) & i20);
            iArr4[i18] = abstractC0283bUUU4.kj((i21 & iBj2) + (i21 | iBj2));
            int i22 = 1;
            while (i22 != 0) {
                int i23 = i18 ^ i22;
                i22 = (i18 & i22) << 1;
                i18 = i23;
            }
        }
        String str4 = new String(iArr4, 0, i18);
        try {
            Class<?> cls2 = Class.forName(str3);
            Field field2 = 1 != 0 ? cls2.getField(str4) : cls2.getDeclaredField(str4);
            field2.setAccessible(true);
            obj2 = field2.get(applicationInfoUU);
        } catch (Throwable th2) {
            obj2 = null;
        }
        try {
            String name = new File((String) obj2).getParentFile().getParentFile().getParentFile().getParentFile().getParentFile().getName();
            Class<?> cls3 = Class.forName(LX.pU("i)PK\u001e", (short) (C0333iU.UU() ^ (1741399098 ^ 1741404407)), (short) (C0333iU.UU() ^ ((660076791 | 660070271) & ((~660076791) | (~660070271))))));
            Class<?>[] clsArr = new Class[0];
            Object[] objArr = new Object[0];
            int i24 = 605872017 ^ (-605865541);
            int iUU6 = KK.UU();
            short s7 = (short) ((iUU6 | i24) & ((~iUU6) | (~i24)));
            int[] iArr5 = new int["!\"".length()];
            Xr xr5 = new Xr("!\"");
            int i25 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj3 = abstractC0283bUUU5.bj(iHm5);
                short s8 = s7;
                int i26 = i25;
                while (i26 != 0) {
                    int i27 = s8 ^ i26;
                    i26 = (s8 & i26) << 1;
                    s8 = i27 == true ? 1 : 0;
                }
                iArr5[i25] = abstractC0283bUUU5.kj(iBj3 - s8);
                i25 = (i25 & 1) + (i25 | 1);
            }
            Method declaredMethod = cls3.getDeclaredMethod(new String(iArr5, 0, i25), clsArr);
            try {
                declaredMethod.setAccessible(true);
                Context context = (Context) declaredMethod.invoke(null, objArr);
                int i28 = (108875653 | 108878604) & ((~108875653) | (~108878604));
                int i29 = (988578184 | 580258566) & ((~988578184) | (~580258566));
                int i30 = (i29 | 410689028) & ((~i29) | (~410689028));
                int iUU7 = C0333iU.UU();
                Class<?> cls4 = Class.forName(ServiceConnectionC0361kT.XU("`netrmi4jww~pz\u0002<R\u007f\u007f\u0007x\r\n", (short) (((~i28) & iUU7) | ((~iUU7) & i28)), (short) (C0333iU.UU() ^ i30)));
                Class<?>[] clsArr2 = new Class[0];
                Object[] objArr2 = new Object[0];
                int i31 = 509701582 ^ 1329882912;
                int i32 = ((~1361383079) & i31) | ((~i31) & 1361383079);
                int i33 = 1035629378 ^ 1862202974;
                int i34 = ((~1397018879) & i33) | ((~i33) & 1397018879);
                short sUU4 = (short) (ZK.UU() ^ i32);
                int iUU8 = ZK.UU();
                short s9 = (short) (((~i34) & iUU8) | ((~iUU8) & i34));
                int[] iArr6 = new int["*\u0017L\u0007N>-\u0002>j;-0V".length()];
                Xr xr6 = new Xr("*\u0017L\u0007N>-\u0002>j;-0V");
                short s10 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj4 = abstractC0283bUUU6.bj(iHm6);
                    int i35 = (s10 * s9) ^ sUU4;
                    iArr6[s10] = abstractC0283bUUU6.kj((i35 & iBj4) + (i35 | iBj4));
                    int i36 = 1;
                    while (i36 != 0) {
                        int i37 = s10 ^ i36;
                        i36 = (s10 & i36) << 1;
                        s10 = i37 == true ? 1 : 0;
                    }
                }
                Method method = cls4.getMethod(new String(iArr6, 0, s10), clsArr2);
                try {
                    method.setAccessible(true);
                    if (name.equals((String) method.invoke(context, objArr2))) {
                        return false;
                    }
                    HashMap map = new HashMap();
                    int i38 = (65501443 ^ 758721457) ^ (-786324459);
                    int iUU9 = KK.UU();
                    short s11 = (short) (((~i38) & iUU9) | ((~iUU9) & i38));
                    int[] iArr7 = new int["k\u0018\u0013J+".length()];
                    Xr xr7 = new Xr("k\u0018\u0013J+");
                    short s12 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj5 = abstractC0283bUUU7.bj(iHm7);
                        short s13 = C0495yd.UU[s12 % C0495yd.UU.length];
                        int i39 = s11 + s12;
                        iArr7[s12] = abstractC0283bUUU7.kj(iBj5 - ((s13 | i39) & ((~s13) | (~i39))));
                        int i40 = 1;
                        while (i40 != 0) {
                            int i41 = s12 ^ i40;
                            i40 = (s12 & i40) << 1;
                            s12 = i41 == true ? 1 : 0;
                        }
                    }
                    String str5 = new String(iArr7, 0, s12);
                    String strGU = ServiceConnectionC0361kT.gU("\u001f\f", (short) (GZ.UU() ^ (((~1379492800) & 1379493538) | ((~1379493538) & 1379492800))));
                    try {
                        Class<?> cls5 = Class.forName(str5);
                        Field field3 = 0 != 0 ? cls5.getField(strGU) : cls5.getDeclaredField(strGU);
                        field3.setAccessible(true);
                        obj3 = field3.get(null);
                    } catch (Throwable th3) {
                        obj3 = null;
                    }
                    map.put(((EnumC0227Jk) obj3).toString(), name);
                    int i42 = ((~116648875) & 1091251081) | ((~1091251081) & 116648875);
                    String strKU = C0317gZ.KU(";.u\u0014 ", (short) (C0333iU.UU() ^ (((~1207478421) & i42) | ((~i42) & 1207478421))));
                    int i43 = (1589730939 | (-1589732143)) & ((~1589730939) | (~(-1589732143)));
                    int iUU10 = KK.UU();
                    short s14 = (short) (((~i43) & iUU10) | ((~iUU10) & i43));
                    int[] iArr8 = new int["bO".length()];
                    Xr xr8 = new Xr("bO");
                    int i44 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        int iBj6 = abstractC0283bUUU8.bj(iHm8);
                        int i45 = s14 ^ i44;
                        while (iBj6 != 0) {
                            int i46 = i45 ^ iBj6;
                            iBj6 = (i45 & iBj6) << 1;
                            i45 = i46;
                        }
                        iArr8[i44] = abstractC0283bUUU8.kj(i45);
                        i44++;
                    }
                    String str6 = new String(iArr8, 0, i44);
                    try {
                        Class<?> cls6 = Class.forName(strKU);
                        Field field4 = 0 != 0 ? cls6.getField(str6) : cls6.getDeclaredField(str6);
                        field4.setAccessible(true);
                        obj4 = field4.get(null);
                    } catch (Throwable th4) {
                        obj4 = null;
                    }
                    MZ mz = (MZ) obj4;
                    int i47 = 455660163 ^ (-455643561);
                    short sUU5 = (short) (qd.UU() ^ (((819667248 | 1885567917) & ((~819667248) | (~1885567917))) ^ (-1085830364)));
                    int iUU11 = qd.UU();
                    short s15 = (short) ((iUU11 | i47) & ((~iUU11) | (~i47)));
                    int[] iArr9 = new int["\u0002t<cw".length()];
                    Xr xr9 = new Xr("\u0002t<cw");
                    int i48 = 0;
                    while (xr9.zm()) {
                        int iHm9 = xr9.hm();
                        AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                        int iBj7 = abstractC0283bUUU9.bj(iHm9);
                        int i49 = (sUU5 & i48) + (sUU5 | i48);
                        while (iBj7 != 0) {
                            int i50 = i49 ^ iBj7;
                            iBj7 = (i49 & iBj7) << 1;
                            i49 = i50;
                        }
                        iArr9[i48] = abstractC0283bUUU9.kj(i49 - s15);
                        i48++;
                    }
                    String str7 = new String(iArr9, 0, i48);
                    int i51 = (1181467522 | (-1181480805)) & ((~1181467522) | (~(-1181480805)));
                    int iUU12 = qd.UU();
                    String strKU2 = C0470xS.kU("\u0001\u0001", (short) ((iUU12 | i51) & ((~iUU12) | (~i51))));
                    try {
                        Class<?> cls7 = Class.forName(str7);
                        Field field5 = 0 != 0 ? cls7.getField(strKU2) : cls7.getDeclaredField(strKU2);
                        field5.setAccessible(true);
                        obj5 = field5.get(null);
                    } catch (Throwable th5) {
                        obj5 = null;
                    }
                    zgVar.kPU(mz, (EnumC0259Vk) obj5, map);
                    return true;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (NullPointerException e3) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v126, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v144, types: [int] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v233, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v259, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v281, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v307, types: [int] */
    /* JADX WARN: Type inference failed for: r0v346, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v363, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v83, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v0, types: [qe.zg] */
    public static boolean VU(zg zgVar) throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Bundle bundle = FV.UU().metaData;
        if (bundle != null) {
            int i = (1512061712 | (-1512075311)) & ((~1512061712) | (~(-1512075311)));
            int iUU = qd.UU();
            short s = (short) ((iUU | i) & ((~iUU) | (~i)));
            int[] iArr = new int["w+\u0019<\u0006@&\u0010Fmj\u000e\u0002-j\u000e$1iRrE1t\u0001.K%&Hy\u0001*Yy".length()];
            Xr xr = new Xr("w+\u0019<\u0006@&\u0010Fmj\u000e\u0002-j\u000e$1iRrE1t\u0001.K%&Hy\u0001*Yy");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
                int i3 = (s & i2) + (s | i2);
                iArr[i2] = abstractC0283bUUU.kj(iBj - (((~i3) & s2) | ((~s2) & i3)));
                i2++;
            }
            String string = bundle.getString(new String(iArr, 0, i2));
            String string2 = bundle.getString(ServiceConnectionC0361kT.gU("t\u007f|<n|{vr{{u3esrdlnlbn)ika^_cU_EZW]Oaa]O\\", (short) (qd.UU() ^ (((~(-2082105489)) & 2082084797) | ((~2082084797) & (-2082105489))))));
            if ((string != null && !string.isEmpty()) || (string2 != null && !string2.isEmpty())) {
                int i4 = (1017247040 | 2137728958) & ((~1017247040) | (~2137728958));
                int i5 = (i4 | (-1137370363)) & ((~i4) | (~(-1137370363)));
                int iUU2 = Xe.UU();
                String strKU = C0317gZ.KU(".!h\u0007\u0013", (short) (((~i5) & iUU2) | ((~iUU2) & i5)));
                int i6 = ((823008460 | 1925383501) & ((~823008460) | (~1925383501))) ^ (-1137538424);
                int iUU3 = Bf.UU();
                String strQU = C0300eb.QU("\u0011y", (short) (((~i6) & iUU3) | ((~iUU3) & i6)));
                try {
                    Class<?> cls = Class.forName(strKU);
                    Field field = 0 != 0 ? cls.getField(strQU) : cls.getDeclaredField(strQU);
                    field.setAccessible(true);
                    obj8 = field.get(null);
                } catch (Throwable th) {
                    obj8 = null;
                }
                MZ mz = (MZ) obj8;
                String strUU = C0290cX.uU("H;\u0003*>", (short) (Xe.UU() ^ ((967843882 | (-967840301)) & ((~967843882) | (~(-967840301))))), (short) (Xe.UU() ^ ((1046296415 ^ 1585856365) ^ (-1624980317))));
                short sUU = (short) (ZK.UU() ^ ((2038526942 | 2038523381) & ((~2038526942) | (~2038523381))));
                int[] iArr2 = new int["sb".length()];
                Xr xr2 = new Xr("sb");
                int i7 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i8 = sUU + sUU;
                    int i9 = sUU;
                    while (i9 != 0) {
                        int i10 = i8 ^ i9;
                        i9 = (i8 & i9) << 1;
                        i8 = i10;
                    }
                    iArr2[i7] = abstractC0283bUUU2.kj(iBj2 - (i8 + i7));
                    i7++;
                }
                String str = new String(iArr2, 0, i7);
                try {
                    Class<?> cls2 = Class.forName(strUU);
                    Field field2 = 0 != 0 ? cls2.getField(str) : cls2.getDeclaredField(str);
                    field2.setAccessible(true);
                    obj9 = field2.get(null);
                } catch (Throwable th2) {
                    obj9 = null;
                }
                zgVar.ZPU(mz, (EnumC0259Vk) obj9);
                return true;
            }
        }
        CRC32 crc32 = new CRC32();
        int iUU4 = qd.UU();
        int i11 = 1388335591 ^ 1989586458;
        int i12 = (iUU4 | i11) & ((~iUU4) | (~i11));
        int i13 = 126896948 ^ 126884222;
        short sUU2 = (short) (ZK.UU() ^ i12);
        int iUU5 = ZK.UU();
        String strGU = C0388nq.GU("TG\u000fYO", sUU2, (short) (((~i13) & iUU5) | ((~iUU5) & i13)));
        int i14 = ((~(-1422870494)) & 1422853655) | ((~1422853655) & (-1422870494));
        int iUU6 = KK.UU();
        short s3 = (short) ((iUU6 | i14) & ((~iUU6) | (~i14)));
        int[] iArr3 = new int["\u0014\u0003".length()];
        Xr xr3 = new Xr("\u0014\u0003");
        int i15 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int i16 = s3 + s3;
            iArr3[i15] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((i16 & i15) + (i16 | i15)));
            int i17 = 1;
            while (i17 != 0) {
                int i18 = i15 ^ i17;
                i17 = (i15 & i17) << 1;
                i15 = i18;
            }
        }
        String str2 = new String(iArr3, 0, i15);
        try {
            Class<?> cls3 = Class.forName(strGU);
            Field field3 = 0 != 0 ? cls3.getField(str2) : cls3.getDeclaredField(str2);
            field3.setAccessible(true);
            obj = field3.get(null);
        } catch (Throwable th3) {
            obj = null;
        }
        String[] strArr = (String[]) obj;
        int length = strArr.length;
        for (int i19 = 0; i19 < length; i19 = (i19 & 1) + (i19 | 1)) {
            String str3 = strArr[i19];
            int i20 = ((~(-1672851461)) & 1672855823) | ((~1672855823) & (-1672851461));
            int i21 = (1944650683 | 183823591) & ((~1944650683) | (~183823591));
            int i22 = (i21 | (-2032008836)) & ((~i21) | (~(-2032008836)));
            int iUU7 = Bf.UU();
            short s4 = (short) ((iUU7 | i20) & ((~iUU7) | (~i20)));
            int iUU8 = Bf.UU();
            try {
                Class<?> cls4 = Class.forName(XW.jU("(rToW", s4, (short) (((~i22) & iUU8) | ((~iUU8) & i22))));
                Class<?>[] clsArr = new Class[0];
                Object[] objArr = new Object[0];
                int i23 = 1595588262 ^ 1027953951;
                int i24 = (i23 | (-1650428181)) & ((~i23) | (~(-1650428181)));
                int iUU9 = Bf.UU();
                Method declaredMethod = cls4.getDeclaredMethod(uq.vU("\u0003\u0002", (short) (((~i24) & iUU9) | ((~iUU9) & i24))), clsArr);
                try {
                    declaredMethod.setAccessible(true);
                    Context context = (Context) declaredMethod.invoke(null, objArr);
                    int i25 = (1329942089 | 1717274938) & ((~1329942089) | (~1717274938));
                    int i26 = (i25 | (-689883696)) & ((~i25) | (~(-689883696)));
                    int i27 = (((~72491749) & 630113959) | ((~630113959) & 72491749)) ^ (-568102317);
                    short sUU3 = (short) (C0478xe.UU() ^ i26);
                    int iUU10 = C0478xe.UU();
                    short s5 = (short) (((~i27) & iUU10) | ((~iUU10) & i27));
                    int[] iArr4 = new int["nk\u001cka|2{k)1x$\u001d]H\u00164m3n4g".length()];
                    Xr xr4 = new Xr("nk\u001cka|2{k)1x$\u001d]H\u00164m3n4g");
                    short s6 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        iArr4[s6] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s6 * s5) ^ sUU3));
                        s6 = (s6 & 1) + (s6 | 1);
                    }
                    Class<?> cls5 = Class.forName(new String(iArr4, 0, s6));
                    Object[] objArr2 = new Object[0];
                    Method method = cls5.getMethod(C0368kv.BU("CBR\"LBUV0TGKM[", (short) (ZK.UU() ^ (((~1358726893) & 1358727250) | ((~1358727250) & 1358726893))), (short) (ZK.UU() ^ (((~1218220300) & 1218227701) | ((~1218227701) & 1218220300)))), new Class[0]);
                    try {
                        method.setAccessible(true);
                        Class.forName(str3, false, (ClassLoader) method.invoke(context, objArr2));
                        crc32.update(str3.getBytes());
                        long value = crc32.getValue();
                        crc32.reset();
                        HashMap map = new HashMap();
                        int i28 = 260863232 ^ (-260836918);
                        int iUU11 = qd.UU();
                        String strPU = QS.PU("%\u0018_z\u001b", (short) ((iUU11 | i28) & ((~iUU11) | (~i28))));
                        int i29 = 2070226563 ^ 1432540713;
                        String strXU = Lq.xU("5H", (short) (C0333iU.UU() ^ (((~772252439) & i29) | ((~i29) & 772252439))));
                        try {
                            Class<?> cls6 = Class.forName(strPU);
                            Field field4 = 0 != 0 ? cls6.getField(strXU) : cls6.getDeclaredField(strXU);
                            field4.setAccessible(true);
                            obj5 = field4.get(null);
                        } catch (Throwable th4) {
                            obj5 = null;
                        }
                        map.put(((EnumC0227Jk) obj5).toString(), Long.toHexString(value));
                        int i30 = ((~1527867971) & 1578007791) | ((~1578007791) & 1527867971);
                        int i31 = ((~85939958) & i30) | ((~i30) & 85939958);
                        int i32 = ((~512506737) & 512515531) | ((~512515531) & 512506737);
                        int iUU12 = GZ.UU();
                        short s7 = (short) (((~i31) & iUU12) | ((~iUU12) & i31));
                        int iUU13 = GZ.UU();
                        short s8 = (short) (((~i32) & iUU13) | ((~iUU13) & i32));
                        int[] iArr5 = new int["Wh\n\u0016\u0012".length()];
                        Xr xr5 = new Xr("Wh\n\u0016\u0012");
                        int i33 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj3 = abstractC0283bUUU5.bj(iHm5);
                            short s9 = C0495yd.UU[i33 % C0495yd.UU.length];
                            int i34 = i33 * s8;
                            int i35 = (i34 & s7) + (i34 | s7);
                            iArr5[i33] = abstractC0283bUUU5.kj(iBj3 - (((~i35) & s9) | ((~s9) & i35)));
                            i33++;
                        }
                        String str4 = new String(iArr5, 0, i33);
                        String strUU2 = C0470xS.UU("\u0003m", (short) (KK.UU() ^ (95190338 ^ (-95190542))));
                        try {
                            Class<?> cls7 = Class.forName(str4);
                            Field field5 = 0 != 0 ? cls7.getField(strUU2) : cls7.getDeclaredField(strUU2);
                            field5.setAccessible(true);
                            obj6 = field5.get(null);
                        } catch (Throwable th5) {
                            obj6 = null;
                        }
                        MZ mz2 = (MZ) obj6;
                        int i36 = (1227801835 | (-1227802784)) & ((~1227801835) | (~(-1227802784)));
                        int i37 = ((~1680348631) & 678806901) | ((~678806901) & 1680348631);
                        int i38 = (i37 | (-1281200399)) & ((~i37) | (~(-1281200399)));
                        int iUU14 = KK.UU();
                        String strXU2 = ServiceConnectionC0361kT.XU("\u0006zDm\u0004", (short) ((iUU14 | i36) & ((~iUU14) | (~i36))), (short) (KK.UU() ^ i38));
                        int i39 = 1699351477 ^ 1285911012;
                        int i40 = 937450696 ^ (-937440122);
                        short sUU4 = (short) (KK.UU() ^ ((i39 | (-703543945)) & ((~i39) | (~(-703543945)))));
                        int iUU15 = KK.UU();
                        String strJU = TL.JU("b\u000e", sUU4, (short) ((iUU15 | i40) & ((~iUU15) | (~i40))));
                        try {
                            Class<?> cls8 = Class.forName(strXU2);
                            Field field6 = 0 != 0 ? cls8.getField(strJU) : cls8.getDeclaredField(strJU);
                            field6.setAccessible(true);
                            obj7 = field6.get(null);
                        } catch (Throwable th6) {
                            obj7 = null;
                        }
                        zgVar.kPU(mz2, (EnumC0259Vk) obj7, map);
                        return true;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (ClassNotFoundException e3) {
            }
        }
        int i41 = (1514036333 | 1514044290) & ((~1514036333) | (~1514044290));
        int iUU16 = ZK.UU();
        Object[] objArr3 = new Object[0];
        int i42 = ((~1060411905) & 512485390) | ((~512485390) & 1060411905);
        Method declaredMethod2 = Class.forName(C0520zr.VU("R\u0018l&K", (short) (((~i41) & iUU16) | ((~iUU16) & i41)))).getDeclaredMethod(ServiceConnectionC0361kT.gU("zy", (short) (ZK.UU() ^ (((~566172782) & i42) | ((~i42) & 566172782)))), new Class[0]);
        try {
            declaredMethod2.setAccessible(true);
            Context context2 = (Context) declaredMethod2.invoke(null, objArr3);
            short sUU5 = (short) (qd.UU() ^ (((~(-1041445408)) & 1041458855) | ((~1041458855) & (-1041445408))));
            int[] iArr6 = new int["\u0017#\u0018%!\u001a\u0014\\\u0011\u001c\u001a\u001f\u000f\u0017\u001cTh\u0014\u0012\u0017\u0007\u0019\u0014".length()];
            Xr xr6 = new Xr("\u0017#\u0018%!\u001a\u0014\\\u0011\u001c\u001a\u001f\u000f\u0017\u001cTh\u0014\u0012\u0017\u0007\u0019\u0014");
            int i43 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj4 = abstractC0283bUUU6.bj(iHm6);
                short s10 = sUU5;
                int i44 = sUU5;
                while (i44 != 0) {
                    int i45 = s10 ^ i44;
                    i44 = (s10 & i44) << 1;
                    s10 = i45 == true ? 1 : 0;
                }
                int i46 = i43;
                while (i46 != 0) {
                    int i47 = s10 ^ i46;
                    i46 = (s10 & i46) << 1;
                    s10 = i47 == true ? 1 : 0;
                }
                iArr6[i43] = abstractC0283bUUU6.kj((s10 & iBj4) + (s10 | iBj4));
                i43 = (i43 & 1) + (i43 | 1);
            }
            Object[] objArr4 = new Object[0];
            int i48 = ((847391812 | 1570410688) & ((~847391812) | (~1570410688))) ^ (-1863881639);
            int iUU17 = KK.UU();
            Method method2 = Class.forName(new String(iArr6, 0, i43)).getMethod(C0300eb.QU("KJV3ILQHCB(<MF", (short) (((~i48) & iUU17) | ((~iUU17) & i48))), new Class[0]);
            try {
                method2.setAccessible(true);
                String str5 = (String) method2.invoke(context2, objArr4);
                int i49 = (586504841 | 1959327662) & ((~586504841) | (~1959327662));
                int i50 = (i49 | (-1446878632)) & ((~i49) | (~(-1446878632)));
                int i51 = ((~1716944296) & 561403379) | ((~561403379) & 1716944296);
                int i52 = ((~(-1193280983)) & i51) | ((~i51) & (-1193280983));
                short sUU6 = (short) (KK.UU() ^ i50);
                int iUU18 = KK.UU();
                String strUU3 = C0290cX.uU("zm5\u007fu", sUU6, (short) (((~i52) & iUU18) | ((~iUU18) & i52)));
                int i53 = (1526447187 | 1101483907) & ((~1526447187) | (~1101483907));
                int i54 = ((~459049813) & i53) | ((~i53) & 459049813);
                int iUU19 = C0333iU.UU();
                String strKU2 = C0470xS.kU("pq", (short) ((iUU19 | i54) & ((~iUU19) | (~i54))));
                try {
                    Class<?> cls9 = Class.forName(strUU3);
                    Field field7 = 0 != 0 ? cls9.getField(strKU2) : cls9.getDeclaredField(strKU2);
                    field7.setAccessible(true);
                    obj2 = field7.get(null);
                } catch (Throwable th7) {
                    obj2 = null;
                }
                if (((String) obj2).equals(str5)) {
                    return false;
                }
                int i55 = 1620903226 ^ 1707212441;
                int i56 = (i55 | (-89975001)) & ((~i55) | (~(-89975001)));
                int iUU20 = KK.UU();
                short s11 = (short) (((~i56) & iUU20) | ((~iUU20) & i56));
                short sUU7 = (short) (KK.UU() ^ (670224755 ^ (-670212540)));
                int[] iArr7 = new int[",\u001ff\u0005\u0011".length()];
                Xr xr7 = new Xr(",\u001ff\u0005\u0011");
                short s12 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    int iBj5 = (s11 & s12) + (s11 | s12) + abstractC0283bUUU7.bj(iHm7);
                    int i57 = sUU7;
                    while (i57 != 0) {
                        int i58 = iBj5 ^ i57;
                        i57 = (iBj5 & i57) << 1;
                        iBj5 = i58;
                    }
                    iArr7[s12] = abstractC0283bUUU7.kj(iBj5);
                    s12 = (s12 & 1) + (s12 | 1);
                }
                String str6 = new String(iArr7, 0, s12);
                int i59 = ((1240315237 | 1107050406) & ((~1240315237) | (~1107050406))) ^ 135368759;
                int iUU21 = C0333iU.UU();
                short s13 = (short) (((~i59) & iUU21) | ((~iUU21) & i59));
                int[] iArr8 = new int["Q<".length()];
                Xr xr8 = new Xr("Q<");
                int i60 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int iBj6 = abstractC0283bUUU8.bj(iHm8);
                    short s14 = s13;
                    int i61 = s13;
                    while (i61 != 0) {
                        int i62 = s14 ^ i61;
                        i61 = (s14 & i61) << 1;
                        s14 = i62 == true ? 1 : 0;
                    }
                    int i63 = i60;
                    while (i63 != 0) {
                        int i64 = s14 ^ i63;
                        i63 = (s14 & i63) << 1;
                        s14 = i64 == true ? 1 : 0;
                    }
                    iArr8[i60] = abstractC0283bUUU8.kj(iBj6 - s14);
                    i60++;
                }
                String str7 = new String(iArr8, 0, i60);
                try {
                    Class<?> cls10 = Class.forName(str6);
                    Field field8 = 0 != 0 ? cls10.getField(str7) : cls10.getDeclaredField(str7);
                    field8.setAccessible(true);
                    obj3 = field8.get(null);
                } catch (Throwable th8) {
                    obj3 = null;
                }
                MZ mz3 = (MZ) obj3;
                int i65 = 1093923659 ^ 1093910393;
                int i66 = ((~1374251287) & 1374248464) | ((~1374248464) & 1374251287);
                int iUU22 = GZ.UU();
                short s15 = (short) ((iUU22 | i65) & ((~iUU22) | (~i65)));
                int iUU23 = GZ.UU();
                String strJU2 = XW.jU("ee0vQ", s15, (short) ((iUU23 | i66) & ((~iUU23) | (~i66))));
                int i67 = (1202431934 | 1779863291) & ((~1202431934) | (~1779863291));
                String strVU = uq.vU("\u0017 ", (short) (Bf.UU() ^ ((i67 | (-767391527)) & ((~i67) | (~(-767391527))))));
                try {
                    Class<?> cls11 = Class.forName(strJU2);
                    Field field9 = 0 != 0 ? cls11.getField(strVU) : cls11.getDeclaredField(strVU);
                    field9.setAccessible(true);
                    obj4 = field9.get(null);
                } catch (Throwable th9) {
                    obj4 = null;
                }
                zgVar.ZPU(mz3, (EnumC0259Vk) obj4);
                return true;
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v121, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v132, types: [int] */
    /* JADX WARN: Type inference failed for: r0v163, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Throwable] */
    public static boolean XU(zg zgVar) throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        ApplicationInfo applicationInfoUU = FV.UU();
        int iUU = Xe.UU();
        int i = 1274080056 ^ 1381415412;
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int i3 = (1814245991 | 796571778) & ((~1814245991) | (~796571778));
        int i4 = ((~(-1129955059)) & i3) | ((~i3) & (-1129955059));
        int iUU2 = Bf.UU();
        short s = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
        short sUU = (short) (Bf.UU() ^ i4);
        int[] iArr = new int["@NETRMI\u0014JWW^PZa\u001c_]\u001f3cda_ZYmcjjFleo".length()];
        Xr xr = new Xr("@NETRMI\u0014JWW^PZa\u001c_]\u001f3cda_ZYmcjjFleo");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i5] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & i5) + (s | i5))) + sUU);
            i5++;
        }
        String str = new String(iArr, 0, i5);
        int iUU3 = C0333iU.UU() ^ 953464759;
        int i6 = (2048395539 | (-2048398682)) & ((~2048395539) | (~(-2048398682)));
        int iUU4 = qd.UU();
        short s2 = (short) (((~iUU3) & iUU4) | ((~iUU4) & iUU3));
        short sUU2 = (short) (qd.UU() ^ i6);
        int[] iArr2 = new int["\u007f5\\\u000f\u000e".length()];
        Xr xr2 = new Xr("\u007f5\\\u000f\u000e");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i7 = (s3 * sUU2) ^ s2;
            iArr2[s3] = abstractC0283bUUU2.kj((i7 & iBj) + (i7 | iBj));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str2 = new String(iArr2, 0, s3);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 1 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(applicationInfoUU);
        } catch (Throwable th) {
            obj = null;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i8 = ((~342681045) & 693741771) | ((~693741771) & 342681045);
        int i9 = ((~1035291934) & i8) | ((~i8) & 1035291934);
        if ((iIntValue & i9) == i9) {
            int i10 = ((1076416221 | 1367336189) & ((~1076416221) | (~1367336189))) ^ 293022240;
            if ((iIntValue & i10) != i10) {
                return false;
            }
            int i11 = 1099862198 ^ 1099867671;
            int i12 = (1273724079 | 1273720915) & ((~1273724079) | (~1273720915));
            int iUU5 = C0333iU.UU();
            short s4 = (short) ((iUU5 | i11) & ((~iUU5) | (~i11)));
            int iUU6 = C0333iU.UU();
            String strUU = C0290cX.uU(")\u001cc\u0002\u000e", s4, (short) ((iUU6 | i12) & ((~iUU6) | (~i12))));
            int i13 = 590256788 ^ 1860138714;
            int i14 = (i13 | (-1307705211)) & ((~i13) | (~(-1307705211)));
            int iUU7 = Bf.UU();
            String strKU = C0470xS.kU(":)", (short) ((iUU7 | i14) & ((~iUU7) | (~i14))));
            try {
                Class<?> cls2 = Class.forName(strUU);
                Field field2 = 0 != 0 ? cls2.getField(strKU) : cls2.getDeclaredField(strKU);
                field2.setAccessible(true);
                obj2 = field2.get(null);
            } catch (Throwable th2) {
                obj2 = null;
            }
            MZ mz = (MZ) obj2;
            int i15 = ((~1493196245) & 1670611971) | ((~1670611971) & 1493196245);
            int i16 = ((~(-982761843)) & i15) | ((~i15) & (-982761843));
            int i17 = (((~1695976115) & 172765187) | ((~172765187) & 1695976115)) ^ (-1868227537);
            int iUU8 = C0478xe.UU();
            short s5 = (short) (((~i16) & iUU8) | ((~iUU8) & i16));
            int iUU9 = C0478xe.UU();
            short s6 = (short) ((iUU9 | i17) & ((~iUU9) | (~i17)));
            int[] iArr3 = new int["xk3Zn".length()];
            Xr xr3 = new Xr("xk3Zn");
            int i18 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[i18] = abstractC0283bUUU3.kj((s5 & i18) + (s5 | i18) + abstractC0283bUUU3.bj(iHm3) + s6);
                i18++;
            }
            String str3 = new String(iArr3, 0, i18);
            String strBU = C0470xS.bU("Q1", (short) (C0478xe.UU() ^ ((535477863 | (-535465861)) & ((~535477863) | (~(-535465861))))));
            try {
                Class<?> cls3 = Class.forName(str3);
                Field field3 = 0 != 0 ? cls3.getField(strBU) : cls3.getDeclaredField(strBU);
                field3.setAccessible(true);
                obj3 = field3.get(null);
            } catch (Throwable th3) {
                obj3 = null;
            }
            zgVar.ZPU(mz, (EnumC0259Vk) obj3);
            return true;
        }
        int i19 = ((~(-1561854621)) & 1561882672) | ((~1561882672) & (-1561854621));
        int iUU10 = Bf.UU();
        short s7 = (short) (((~i19) & iUU10) | ((~iUU10) & i19));
        int[] iArr4 = new int[">XS\u0013G".length()];
        Xr xr4 = new Xr(">XS\u0013G");
        short s8 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s8] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (C0495yd.UU[s8 % C0495yd.UU.length] ^ ((s7 & s8) + (s7 | s8))));
            int i20 = 1;
            while (i20 != 0) {
                int i21 = s8 ^ i20;
                i20 = (s8 & i20) << 1;
                s8 = i21 == true ? 1 : 0;
            }
        }
        String str4 = new String(iArr4, 0, s8);
        short sUU3 = (short) (qd.UU() ^ ((2105455160 ^ 1569642128) ^ (-552603680)));
        int[] iArr5 = new int["\bt".length()];
        Xr xr5 = new Xr("\bt");
        short s9 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            iArr5[s9] = abstractC0283bUUU5.kj(sUU3 + s9 + abstractC0283bUUU5.bj(iHm5));
            int i22 = 1;
            while (i22 != 0) {
                int i23 = s9 ^ i22;
                i22 = (s9 & i22) << 1;
                s9 = i23 == true ? 1 : 0;
            }
        }
        String str5 = new String(iArr5, 0, s9);
        try {
            Class<?> cls4 = Class.forName(str4);
            Field field4 = 0 != 0 ? cls4.getField(str5) : cls4.getDeclaredField(str5);
            field4.setAccessible(true);
            obj4 = field4.get(null);
        } catch (Throwable th4) {
            obj4 = null;
        }
        MZ mz2 = (MZ) obj4;
        short sUU4 = (short) (qd.UU() ^ ((((~2021701639) & 1191141033) | ((~1191141033) & 2021701639)) ^ (-1048569429)));
        int[] iArr6 = new int["|o7^r".length()];
        Xr xr6 = new Xr("|o7^r");
        int i24 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj2 = abstractC0283bUUU6.bj(iHm6);
            int i25 = sUU4 + sUU4;
            int i26 = i24;
            while (i26 != 0) {
                int i27 = i25 ^ i26;
                i26 = (i25 & i26) << 1;
                i25 = i27;
            }
            iArr6[i24] = abstractC0283bUUU6.kj((i25 & iBj2) + (i25 | iBj2));
            i24 = (i24 & 1) + (i24 | 1);
        }
        String str6 = new String(iArr6, 0, i24);
        int i28 = 1697695403 ^ (-1697702051);
        int iUU11 = qd.UU();
        short s10 = (short) ((iUU11 | i28) & ((~iUU11) | (~i28)));
        int[] iArr7 = new int["9?".length()];
        Xr xr7 = new Xr("9?");
        short s11 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            iArr7[s11] = abstractC0283bUUU7.kj(((s10 | s11) & ((~s10) | (~s11))) + abstractC0283bUUU7.bj(iHm7));
            s11 = (s11 & 1) + (s11 | 1);
        }
        String str7 = new String(iArr7, 0, s11);
        try {
            Class<?> cls5 = Class.forName(str6);
            Field field5 = 0 != 0 ? cls5.getField(str7) : cls5.getDeclaredField(str7);
            field5.setAccessible(true);
            obj5 = field5.get(null);
        } catch (Throwable th5) {
            obj5 = null;
        }
        zgVar.ZPU(mz2, (EnumC0259Vk) obj5);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v201, types: [int] */
    /* JADX WARN: Type inference failed for: r0v207, types: [int] */
    public static void kU() throws Throwable {
        if (C0350jg.vU()) {
            return;
        }
        zg zgVar = new zg();
        int i = (807969741 ^ 118505206) ^ (-926480375);
        short sUU = (short) (Xe.UU() ^ (((~(-1594697827)) & 1594703530) | ((~1594703530) & (-1594697827))));
        int iUU = Xe.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int[] iArr = new int["Nd\u001e,\u000f".length()];
        Xr xr = new Xr("Nd\u001e,\u000f");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s2 * s;
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((i2 | sUU) & ((~i2) | (~sUU))));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        Class<?> cls = Class.forName(new String(iArr, 0, s2));
        int iUU2 = C0478xe.UU();
        int i5 = ((~(-1792610758)) & 1688051689) | ((~1688051689) & (-1792610758));
        int i6 = (iUU2 | i5) & ((~iUU2) | (~i5));
        int i7 = (1367702507 | 21911728) & ((~1367702507) | (~21911728));
        int i8 = ((~(-1355501156)) & i7) | ((~i7) & (-1355501156));
        int iUU3 = C0478xe.UU();
        short s3 = (short) (((~i6) & iUU3) | ((~iUU3) & i6));
        int iUU4 = C0478xe.UU();
        Class<?>[] clsArr = {Class.forName(C0368kv.BU("\u0014\tR \u000e", s3, (short) (((~i8) & iUU4) | ((~iUU4) & i8))))};
        Object[] objArr = {zgVar};
        int i9 = (808224654 | (-808246220)) & ((~808224654) | (~(-808246220)));
        int iUU5 = C0478xe.UU();
        short s4 = (short) ((iUU5 | i9) & ((~iUU5) | (~i9)));
        int[] iArr2 = new int["=9".length()];
        Xr xr2 = new Xr("=9");
        int i10 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i11 = (s4 & s4) + (s4 | s4);
            int i12 = (i11 & s4) + (i11 | s4);
            int i13 = i10;
            while (i13 != 0) {
                int i14 = i12 ^ i13;
                i13 = (i12 & i13) << 1;
                i12 = i14;
            }
            iArr2[i10] = abstractC0283bUUU2.kj(i12 + iBj2);
            i10++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, i10), clsArr);
        try {
            declaredMethod.setAccessible(true);
            boolean zBooleanValue = false | ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
            int i15 = 1650806280 ^ (-1650811214);
            int iUU6 = C0478xe.UU();
            Class<?> cls2 = Class.forName(Lq.xU("\u001cZ5%\u0004", (short) (((~i15) & iUU6) | ((~iUU6) & i15))));
            Class<?>[] clsArr2 = new Class[1];
            int i16 = (332531902 | 332534826) & ((~332531902) | (~332534826));
            int i17 = (((~701923926) & 1585453647) | ((~1585453647) & 701923926)) ^ 2002185169;
            int iUU7 = C0333iU.UU();
            short s5 = (short) ((iUU7 | i16) & ((~iUU7) | (~i16)));
            int iUU8 = C0333iU.UU();
            short s6 = (short) (((~i17) & iUU8) | ((~iUU8) & i17));
            int[] iArr3 = new int["A\t<L'".length()];
            Xr xr3 = new Xr("A\t<L'");
            short s7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                short s8 = C0495yd.UU[s7 % C0495yd.UU.length];
                int i18 = s7 * s6;
                int i19 = (i18 & s5) + (i18 | s5);
                iArr3[s7] = abstractC0283bUUU3.kj(iBj3 - ((s8 | i19) & ((~s8) | (~i19))));
                int i20 = 1;
                while (i20 != 0) {
                    int i21 = s7 ^ i20;
                    i20 = (s7 & i20) << 1;
                    s7 = i21 == true ? 1 : 0;
                }
            }
            clsArr2[0] = Class.forName(new String(iArr3, 0, s7));
            Object[] objArr2 = {zgVar};
            int i22 = (460548896 | 800366837) & ((~460548896) | (~800366837));
            int i23 = ((~(-885495604)) & i22) | ((~i22) & (-885495604));
            int iUU9 = qd.UU();
            short s9 = (short) (((~i23) & iUU9) | ((~iUU9) & i23));
            int[] iArr4 = new int["U6".length()];
            Xr xr4 = new Xr("U6");
            int i24 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                short s10 = s9;
                int i25 = i24;
                while (i25 != 0) {
                    int i26 = s10 ^ i25;
                    i25 = (s10 & i25) << 1;
                    s10 = i26 == true ? 1 : 0;
                }
                iArr4[i24] = abstractC0283bUUU4.kj(iBj4 - s10);
                i24 = (i24 & 1) + (i24 | 1);
            }
            Method declaredMethod2 = cls2.getDeclaredMethod(new String(iArr4, 0, i24), clsArr2);
            try {
                declaredMethod2.setAccessible(true);
                boolean zBooleanValue2 = zBooleanValue | ((Boolean) declaredMethod2.invoke(null, objArr2)).booleanValue();
                int i27 = (682246122 | 682249350) & ((~682246122) | (~682249350));
                int i28 = (653417228 | 653408185) & ((~653417228) | (~653408185));
                int iUU10 = C0333iU.UU();
                short s11 = (short) (((~i27) & iUU10) | ((~iUU10) & i27));
                int iUU11 = C0333iU.UU();
                short s12 = (short) ((iUU11 | i28) & ((~iUU11) | (~i28)));
                int[] iArr5 = new int["j_)um".length()];
                Xr xr5 = new Xr("j_)um");
                short s13 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj5 = abstractC0283bUUU5.bj(iHm5) - ((s11 & s13) + (s11 | s13));
                    int i29 = s12;
                    while (i29 != 0) {
                        int i30 = iBj5 ^ i29;
                        i29 = (iBj5 & i29) << 1;
                        iBj5 = i30;
                    }
                    iArr5[s13] = abstractC0283bUUU5.kj(iBj5);
                    s13 = (s13 & 1) + (s13 | 1);
                }
                Class<?> cls3 = Class.forName(new String(iArr5, 0, s13));
                Class<?>[] clsArr3 = new Class[1];
                int i31 = (1525350356 | 444166902) & ((~1525350356) | (~444166902));
                int i32 = ((~1083436418) & i31) | ((~i31) & 1083436418);
                int i33 = (((~1049008615) & 1677032772) | ((~1677032772) & 1049008615)) ^ 1567881646;
                int iUU12 = C0333iU.UU();
                short s14 = (short) ((iUU12 | i32) & ((~iUU12) | (~i32)));
                int iUU13 = C0333iU.UU();
                short s15 = (short) ((iUU13 | i33) & ((~iUU13) | (~i33)));
                int[] iArr6 = new int["u;\u001bX\"".length()];
                Xr xr6 = new Xr("u;\u001bX\"");
                short s16 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj6 = abstractC0283bUUU6.bj(iHm6);
                    int i34 = (s16 * s15) ^ s14;
                    while (iBj6 != 0) {
                        int i35 = i34 ^ iBj6;
                        iBj6 = (i34 & iBj6) << 1;
                        i34 = i35;
                    }
                    iArr6[s16] = abstractC0283bUUU6.kj(i34);
                    s16 = (s16 & 1) + (s16 | 1);
                }
                clsArr3[0] = Class.forName(new String(iArr6, 0, s16));
                Object[] objArr3 = {zgVar};
                int i36 = (1984206225 | (-1984218912)) & ((~1984206225) | (~(-1984218912)));
                int iUU14 = KK.UU();
                Method declaredMethod3 = cls3.getDeclaredMethod(C0520zr.VU("\tA", (short) (((~i36) & iUU14) | ((~iUU14) & i36))), clsArr3);
                try {
                    declaredMethod3.setAccessible(true);
                    boolean zBooleanValue3 = zBooleanValue2 | ((Boolean) declaredMethod3.invoke(null, objArr3)).booleanValue();
                    int i37 = ((~1585045833) & 1468947767) | ((~1468947767) & 1585045833);
                    int i38 = ((~(-167229509)) & i37) | ((~i37) & (-167229509));
                    int iUU15 = C0478xe.UU();
                    Class<?> cls4 = Class.forName(ServiceConnectionC0361kT.gU("5(o:0", (short) (((~i38) & iUU15) | ((~iUU15) & i38))));
                    int i39 = 1413587278 ^ 1413590996;
                    int iUU16 = GZ.UU();
                    Class<?>[] clsArr4 = {Class.forName(C0317gZ.KU("9,s?+", (short) (((~i39) & iUU16) | ((~iUU16) & i39))))};
                    Object[] objArr4 = {zgVar};
                    int i40 = 2108915109 ^ (-2108906272);
                    int iUU17 = Xe.UU();
                    Method declaredMethod4 = cls4.getDeclaredMethod(C0300eb.QU("KI", (short) (((~i40) & iUU17) | ((~iUU17) & i40))), clsArr4);
                    try {
                        declaredMethod4.setAccessible(true);
                        if (zBooleanValue3 || ((Boolean) declaredMethod4.invoke(null, objArr4)).booleanValue()) {
                            int i41 = 1997894892 ^ 1082801660;
                            int i42 = ((~933179336) & i41) | ((~i41) & 933179336);
                            int i43 = ((2104880599 | 1681846703) & ((~2104880599) | (~1681846703))) ^ 424376875;
                            int iUU18 = ZK.UU();
                            String strUU = C0290cX.uU("mxu5immqcurtqq*\\lqYe$6fkS_8P\\QXP\\", (short) (((~i42) & iUU18) | ((~iUU18) & i42)), (short) (ZK.UU() ^ i43));
                            int i44 = 1718352975 ^ (-1718347626);
                            int iUU19 = qd.UU();
                            Kq.kU(strUU, C0470xS.kU("E4B98FP\u001d?OA@RDD", (short) (((~i44) & iUU19) | ((~iUU19) & i44))));
                            return;
                        }
                        int i45 = ((~(-925900770)) & 925907381) | ((~925907381) & (-925900770));
                        int i46 = 1539728708 ^ (-1539725669);
                        int iUU20 = Bf.UU();
                        short s17 = (short) (((~i45) & iUU20) | ((~iUU20) & i45));
                        int iUU21 = Bf.UU();
                        String strGU = C0388nq.GU("D7~')", s17, (short) ((iUU21 | i46) & ((~iUU21) | (~i46))));
                        int i47 = 749502255 ^ 152108556;
                        int i48 = (i47 | 633142198) & ((~i47) | (~633142198));
                        int iUU22 = ZK.UU();
                        Kq.kU(strGU, C0470xS.bU("\u0013\u0014", (short) (((~i48) & iUU22) | ((~iUU22) & i48))));
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (InvocationTargetException e4) {
            throw e4.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109, types: [int] */
    /* JADX WARN: Type inference failed for: r0v130, types: [int] */
    /* JADX WARN: Type inference failed for: r0v73, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v93, types: [java.lang.Throwable] */
    public static boolean uU(zg zgVar) throws Throwable {
        Object obj;
        Object obj2;
        ApplicationInfo applicationInfoUU = FV.UU();
        Ib ib = new Ib();
        int i = (1196617384 | 1844308187) & ((~1196617384) | (~1844308187));
        int i2 = (i | 717169889) & ((~i) | (~717169889));
        int iUU = GZ.UU() ^ 768031525;
        int iUU2 = GZ.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        short sUU = (short) (GZ.UU() ^ iUU);
        int[] iArr = new int["\bH1@hGlyw4~'j\f%Z-I:\u0010U!j\u0015f\u0017\u0007$;\u0016:1a/".length()];
        Xr xr = new Xr("\bH1@hGlyw4~'j\f%Z-I:\u0010U!j\u0015f\u0017\u0007$;\u0016:1a/");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            short s4 = s;
            int i3 = s;
            while (i3 != 0) {
                int i4 = s4 ^ i3;
                i3 = (s4 & i3) << 1;
                s4 = i4 == true ? 1 : 0;
            }
            int i5 = s2 * sUU;
            int i6 = (s4 & i5) + (s4 | i5);
            int i7 = (s3 | i6) & ((~s3) | (~i6));
            while (iBj != 0) {
                int i8 = i7 ^ iBj;
                iBj = (i7 & iBj) << 1;
                i7 = i8;
            }
            iArr[s2] = abstractC0283bUUU.kj(i7);
            s2 = (s2 & 1) + (s2 | 1);
        }
        Class<?> cls = Class.forName(new String(iArr, 0, s2));
        int iUU3 = Bf.UU();
        int i9 = (1085995171 | 102113902) & ((~1085995171) | (~102113902));
        Class<?>[] clsArr = new Class[((~i9) & iUU3) | ((~iUU3) & i9)];
        int iUU4 = C0333iU.UU() ^ 953483205;
        int iUU5 = Bf.UU();
        clsArr[0] = Class.forName(uq.vU("m{n}wrj5\n\n{\u007f>a\u0001x\u000b\u0012\u007f\u000e", (short) ((iUU5 | iUU4) & ((~iUU5) | (~iUU4)))));
        int i10 = (29564439 | (-29562885)) & ((~29564439) | (~(-29562885)));
        int iUU6 = Xe.UU();
        int i11 = ((~430339350) & iUU6) | ((~iUU6) & 430339350);
        short sUU2 = (short) (Xe.UU() ^ i10);
        int iUU7 = Xe.UU();
        clsArr[1] = Class.forName(LK.qU("\u001fK\u000fO\u001a\u000fOR*&91jW+i", sUU2, (short) (((~i11) & iUU7) | ((~iUU7) & i11))));
        Object[] objArr = new Object[1991840174 ^ 1991840172];
        objArr[0] = ib;
        objArr[1] = "";
        int i12 = (((~1241872803) & 1023444039) | ((~1023444039) & 1241872803)) ^ (-1996853356);
        int i13 = (1943882222 | 1277026271) & ((~1943882222) | (~1277026271));
        int i14 = ((~(-1069607887)) & i13) | ((~i13) & (-1069607887));
        short sUU3 = (short) (Bf.UU() ^ i12);
        int iUU8 = Bf.UU();
        Method method = cls.getMethod(C0368kv.BU("8JCG", sUU3, (short) (((~i14) & iUU8) | ((~iUU8) & i14))), clsArr);
        try {
            method.setAccessible(true);
            method.invoke(applicationInfoUU, objArr);
            if (ib.kP() != null) {
                return false;
            }
            int i15 = (349213774 | 1916707378) & ((~349213774) | (~1916707378));
            int i16 = ((~1726893085) & i15) | ((~i15) & 1726893085);
            int iUU9 = C0333iU.UU();
            short s5 = (short) (((~i16) & iUU9) | ((~iUU9) & i16));
            int[] iArr2 = new int["uh0NZ".length()];
            Xr xr2 = new Xr("uh0NZ");
            int i17 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i18 = s5 + s5;
                int i19 = (i18 & s5) + (i18 | s5);
                int i20 = i17;
                while (i20 != 0) {
                    int i21 = i19 ^ i20;
                    i20 = (i19 & i20) << 1;
                    i19 = i21;
                }
                iArr2[i17] = abstractC0283bUUU2.kj((i19 & iBj2) + (i19 | iBj2));
                i17++;
            }
            String str = new String(iArr2, 0, i17);
            int i22 = 933116117 ^ 933120650;
            int iUU10 = C0333iU.UU();
            String strXU = Lq.xU("h\f", (short) ((iUU10 | i22) & ((~iUU10) | (~i22))));
            try {
                Class<?> cls2 = Class.forName(str);
                Field field = 0 != 0 ? cls2.getField(strXU) : cls2.getDeclaredField(strXU);
                field.setAccessible(true);
                obj = field.get(null);
            } catch (Throwable th) {
                obj = null;
            }
            MZ mz = (MZ) obj;
            int i23 = ((1188997270 | 891926525) & ((~1188997270) | (~891926525))) ^ (-1945582458);
            int i24 = ((~(-848087319)) & 848096921) | ((~848096921) & (-848087319));
            short sUU4 = (short) (qd.UU() ^ i23);
            short sUU5 = (short) (qd.UU() ^ i24);
            int[] iArr3 = new int["\nA\u001f?'".length()];
            Xr xr3 = new Xr("\nA\u001f?'");
            short s6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[s6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (C0495yd.UU[s6 % C0495yd.UU.length] ^ ((s6 * sUU5) + sUU4)));
                s6 = (s6 & 1) + (s6 | 1);
            }
            String str2 = new String(iArr3, 0, s6);
            int i25 = (1107627174 | 1107645070) & ((~1107627174) | (~1107645070));
            int iUU11 = C0333iU.UU();
            String strUU = C0470xS.UU("\u0012o", (short) (((~i25) & iUU11) | ((~iUU11) & i25)));
            try {
                Class<?> cls3 = Class.forName(str2);
                Field field2 = 0 != 0 ? cls3.getField(strUU) : cls3.getDeclaredField(strUU);
                field2.setAccessible(true);
                obj2 = field2.get(null);
            } catch (Throwable th2) {
                obj2 = null;
            }
            zgVar.ZPU(mz, (EnumC0259Vk) obj2);
            return true;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static String vzz() {
        int iUU = C0478xe.UU();
        int i = ((~(-239395956)) & iUU) | ((~iUU) & (-239395956));
        int iUU2 = C0333iU.UU();
        int i2 = ((~1584877914) & 1722008503) | ((~1722008503) & 1584877914);
        int i3 = ((~i2) & iUU2) | ((~iUU2) & i2);
        int iUU3 = KK.UU();
        short s = (short) ((iUU3 | i) & ((~iUU3) | (~i)));
        int iUU4 = KK.UU();
        short s2 = (short) (((~i3) & iUU4) | ((~iUU4) & i3));
        int[] iArr = new int[">KJ\fBHJPDXW[Z\\\u0017WZNVZTRR`^".length()];
        Xr xr = new Xr(">KJ\fBHJPDXW[Z\\\u0017WZNVZTRR`^");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i5 = i4;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
            iArr[i4] = abstractC0283bUUU.kj((iBj - s3) - s2);
            i4 = (i4 & 1) + (i4 | 1);
        }
        return new String(iArr, 0, i4);
    }
}
