package qe;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: qe.Mk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0240Mk {
    private static final Set<String> KU = null;
    private static String UU = null;
    private static byte[] bU = null;
    private static String[] gU = null;
    private static byte[] kU = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v124, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v164, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v193, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v234, types: [int] */
    /* JADX WARN: Type inference failed for: r0v249, types: [int] */
    /* JADX WARN: Type inference failed for: r0v259, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Throwable] */
    static {
        int iUU = ZK.UU();
        int i = (iUU | (-1651593197)) & ((~iUU) | (~(-1651593197)));
        int iUU2 = qd.UU();
        Object[] objArr = new Object[0];
        Method declaredMethod = Class.forName(C0520zr.VU("D\u0002Z\u001cY", (short) ((iUU2 | i) & ((~iUU2) | (~i))))).getDeclaredMethod(ServiceConnectionC0361kT.gU("\u0019\u001e)", (short) (C0478xe.UU() ^ (Xe.UU() ^ 430318167))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(null, objArr);
            int i2 = (777368975 | 1855075782) & ((~777368975) | (~1855075782));
            int i3 = ((~(-1086844405)) & i2) | ((~i2) & (-1086844405));
            int iUU3 = KK.UU();
            String strKU = C0317gZ.KU("[N\u00164Q", (short) ((iUU3 | i3) & ((~iUU3) | (~i3))));
            int i4 = ((~83423617) & 983055933) | ((~983055933) & 83423617);
            int i5 = ((~(-1046519595)) & i4) | ((~i4) & (-1046519595));
            int iUU4 = qd.UU();
            String strQU = C0300eb.QU("^]", (short) ((iUU4 | i5) & ((~iUU4) | (~i5))));
            try {
                Class<?> cls = Class.forName(strKU);
                Field field = 0 != 0 ? cls.getField(strQU) : cls.getDeclaredField(strQU);
                field.setAccessible(true);
                field.set(null, str);
            } catch (Throwable th) {
            }
            int i6 = (1904112729 | 1760055175) & ((~1904112729) | (~1760055175));
            int i7 = (i6 | (-429291085)) & ((~i6) | (~(-429291085)));
            int i8 = 684668226 ^ 610899626;
            int i9 = ((~(-212239937)) & i8) | ((~i8) & (-212239937));
            int iUU5 = qd.UU();
            short s = (short) ((iUU5 | i7) & ((~iUU5) | (~i7)));
            short sUU = (short) (qd.UU() ^ i9);
            int[] iArr = new int[":-t\u00130".length()];
            Xr xr = new Xr(":-t\u00130");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i10 = (s & s2) + (s | s2);
                while (iBj != 0) {
                    int i11 = i10 ^ iBj;
                    iBj = (i10 & iBj) << 1;
                    i10 = i11;
                }
                iArr[s2] = abstractC0283bUUU.kj(i10 - sUU);
                s2 = (s2 & 1) + (s2 | 1);
            }
            Class<?> cls2 = Class.forName(new String(iArr, 0, s2));
            Class<?>[] clsArr = new Class[0];
            Object[] objArr2 = new Object[0];
            int i12 = 1004302013 ^ (-1004279691);
            int iUU6 = Bf.UU();
            short s3 = (short) (((~i12) & iUU6) | ((~iUU6) & i12));
            int[] iArr2 = new int["%1>".length()];
            Xr xr2 = new Xr("%1>");
            int i13 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = s3;
                int i14 = s3;
                while (i14 != 0) {
                    int i15 = s4 ^ i14;
                    i14 = (s4 & i14) << 1;
                    s4 = i15 == true ? 1 : 0;
                }
                iArr2[i13] = abstractC0283bUUU2.kj(iBj2 - ((s4 + s3) + i13));
                i13 = (i13 & 1) + (i13 | 1);
            }
            Method declaredMethod2 = cls2.getDeclaredMethod(new String(iArr2, 0, i13), clsArr);
            try {
                declaredMethod2.setAccessible(true);
                byte[] bArr = (byte[]) declaredMethod2.invoke(null, objArr2);
                int i16 = (565070411 | (-565059213)) & ((~565070411) | (~(-565059213)));
                int i17 = 501459630 ^ (-501456672);
                int iUU7 = C0478xe.UU();
                short s5 = (short) ((iUU7 | i16) & ((~iUU7) | (~i16)));
                int iUU8 = C0478xe.UU();
                short s6 = (short) ((iUU8 | i17) & ((~iUU8) | (~i17)));
                int[] iArr3 = new int["re-Kh".length()];
                Xr xr3 = new Xr("re-Kh");
                short s7 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = (s5 & s7) + (s5 | s7) + abstractC0283bUUU3.bj(iHm3);
                    iArr3[s7] = abstractC0283bUUU3.kj((iBj3 & s6) + (iBj3 | s6));
                    s7 = (s7 & 1) + (s7 | 1);
                }
                String str2 = new String(iArr3, 0, s7);
                int i18 = (1338341607 | 1338342957) & ((~1338341607) | (~1338342957));
                int iUU9 = GZ.UU();
                short s8 = (short) (((~i18) & iUU9) | ((~iUU9) & i18));
                int[] iArr4 = new int["\u001a\u000e".length()];
                Xr xr4 = new Xr("\u001a\u000e");
                int i19 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    int i20 = s8 + s8;
                    int i21 = i19;
                    while (i21 != 0) {
                        int i22 = i20 ^ i21;
                        i21 = (i20 & i21) << 1;
                        i20 = i22;
                    }
                    iArr4[i19] = abstractC0283bUUU4.kj(iBj4 - i20);
                    i19 = (i19 & 1) + (i19 | 1);
                }
                String str3 = new String(iArr4, 0, i19);
                try {
                    Class<?> cls3 = Class.forName(str2);
                    Field field2 = 0 != 0 ? cls3.getField(str3) : cls3.getDeclaredField(str3);
                    field2.setAccessible(true);
                    field2.set(null, bArr);
                } catch (Throwable th2) {
                }
                int i23 = 424823284 ^ 424825666;
                int i24 = ((795515010 | 10622261) & ((~795515010) | (~10622261))) ^ 801691124;
                int iUU10 = GZ.UU();
                short s9 = (short) ((iUU10 | i23) & ((~iUU10) | (~i23)));
                int iUU11 = GZ.UU();
                Object[] objArr3 = new Object[0];
                int i25 = ((~80268435) & 886126233) | ((~886126233) & 80268435);
                int i26 = (i25 | (-806997011)) & ((~i25) | (~(-806997011)));
                int iUU12 = Bf.UU();
                Method declaredMethod3 = Class.forName(XW.jU("2(5\u0001\u001d", s9, (short) ((iUU11 | i24) & ((~iUU11) | (~i24))))).getDeclaredMethod(uq.vU("=>K", (short) ((iUU12 | i26) & ((~iUU12) | (~i26)))), new Class[0]);
                try {
                    declaredMethod3.setAccessible(true);
                    byte[] bArr2 = (byte[]) declaredMethod3.invoke(null, objArr3);
                    int i27 = (1210942525 | 1210943827) & ((~1210942525) | (~1210943827));
                    int i28 = ((~835724226) & 835721646) | ((~835721646) & 835724226);
                    int iUU13 = C0333iU.UU();
                    short s10 = (short) ((iUU13 | i27) & ((~iUU13) | (~i27)));
                    short sUU2 = (short) (C0333iU.UU() ^ i28);
                    int[] iArr5 = new int["iVss\u0007".length()];
                    Xr xr5 = new Xr("iVss\u0007");
                    short s11 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        int iBj5 = abstractC0283bUUU5.bj(iHm5);
                        int i29 = s11 * sUU2;
                        iArr5[s11] = abstractC0283bUUU5.kj(iBj5 - ((i29 | s10) & ((~i29) | (~s10))));
                        s11 = (s11 & 1) + (s11 | 1);
                    }
                    String str4 = new String(iArr5, 0, s11);
                    int i30 = (1142533158 | (-1142535727)) & ((~1142533158) | (~(-1142535727)));
                    int i31 = 1398309516 ^ (-1398331699);
                    int iUU14 = KK.UU();
                    short s12 = (short) ((iUU14 | i30) & ((~iUU14) | (~i30)));
                    int iUU15 = KK.UU();
                    short s13 = (short) (((~i31) & iUU15) | ((~iUU15) & i31));
                    int[] iArr6 = new int["P;".length()];
                    Xr xr6 = new Xr("P;");
                    int i32 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj6 = abstractC0283bUUU6.bj(iHm6);
                        short s14 = s12;
                        int i33 = i32;
                        while (i33 != 0) {
                            int i34 = s14 ^ i33;
                            i33 = (s14 & i33) << 1;
                            s14 = i34 == true ? 1 : 0;
                        }
                        iArr6[i32] = abstractC0283bUUU6.kj((iBj6 - s14) - s13);
                        int i35 = 1;
                        while (i35 != 0) {
                            int i36 = i32 ^ i35;
                            i35 = (i32 & i35) << 1;
                            i32 = i36;
                        }
                    }
                    String str5 = new String(iArr6, 0, i32);
                    try {
                        Class<?> cls4 = Class.forName(str4);
                        Field field3 = 0 != 0 ? cls4.getField(str5) : cls4.getDeclaredField(str5);
                        field3.setAccessible(true);
                        field3.set(null, bArr2);
                    } catch (Throwable th3) {
                    }
                    int i37 = ((~(-1311872145)) & 1311867475) | ((~1311867475) & (-1311872145));
                    int iUU16 = C0478xe.UU();
                    short s15 = (short) (((~i37) & iUU16) | ((~iUU16) & i37));
                    int[] iArr7 = new int[" \u0013Zx\u0016".length()];
                    Xr xr7 = new Xr(" \u0013Zx\u0016");
                    int i38 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj7 = abstractC0283bUUU7.bj(iHm7);
                        short s16 = s15;
                        int i39 = s15;
                        while (i39 != 0) {
                            int i40 = s16 ^ i39;
                            i39 = (s16 & i39) << 1;
                            s16 = i40 == true ? 1 : 0;
                        }
                        int i41 = (s16 & s15) + (s16 | s15);
                        int i42 = (i41 & i38) + (i41 | i38);
                        while (iBj7 != 0) {
                            int i43 = i42 ^ iBj7;
                            iBj7 = (i42 & iBj7) << 1;
                            i42 = i43;
                        }
                        iArr7[i38] = abstractC0283bUUU7.kj(i42);
                        int i44 = 1;
                        while (i44 != 0) {
                            int i45 = i38 ^ i44;
                            i44 = (i38 & i44) << 1;
                            i38 = i45;
                        }
                    }
                    Object[] objArr4 = new Object[0];
                    int i46 = (763958334 | 1631590230) & ((~763958334) | (~1631590230));
                    Method declaredMethod4 = Class.forName(new String(iArr7, 0, i38)).getDeclaredMethod(Lq.xU("q0\u000e", (short) (GZ.UU() ^ (((~1288250826) & i46) | ((~i46) & 1288250826)))), new Class[0]);
                    try {
                        declaredMethod4.setAccessible(true);
                        String[] strArr = (String[]) declaredMethod4.invoke(null, objArr4);
                        int i47 = 763271806 ^ (-763267399);
                        int i48 = (((~656392619) & 1854798884) | ((~1854798884) & 656392619)) ^ (-1234319469);
                        int iUU17 = Bf.UU();
                        short s17 = (short) (((~i47) & iUU17) | ((~iUU17) & i47));
                        int iUU18 = Bf.UU();
                        String strPU = LX.pU("f\u001db\nj", s17, (short) ((iUU18 | i48) & ((~iUU18) | (~i48))));
                        short sUU3 = (short) (Xe.UU() ^ (1346232188 ^ (-1346222817)));
                        int[] iArr8 = new int["K:".length()];
                        Xr xr8 = new Xr("K:");
                        short s18 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            iArr8[s18] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - (sUU3 + s18));
                            int i49 = 1;
                            while (i49 != 0) {
                                int i50 = s18 ^ i49;
                                i49 = (s18 & i49) << 1;
                                s18 = i50 == true ? 1 : 0;
                            }
                        }
                        String str6 = new String(iArr8, 0, s18);
                        try {
                            Class<?> cls5 = Class.forName(strPU);
                            Field field4 = 0 != 0 ? cls5.getField(str6) : cls5.getDeclaredField(str6);
                            field4.setAccessible(true);
                            field4.set(null, strArr);
                        } catch (Throwable th4) {
                        }
                        HashSet hashSet = new HashSet();
                        int i51 = (482689189 | 481605968) & ((~482689189) | (~481605968));
                        int i52 = (i51 | (-7447255)) & ((~i51) | (~(-7447255)));
                        int i53 = (((~1284926818) & 1032190189) | ((~1032190189) & 1284926818)) ^ (-1897134564);
                        short sUU4 = (short) (Xe.UU() ^ i52);
                        int iUU19 = Xe.UU();
                        short s19 = (short) (((~i53) & iUU19) | ((~iUU19) & i53));
                        int[] iArr9 = new int["eZ$Dc".length()];
                        Xr xr9 = new Xr("eZ$Dc");
                        int i54 = 0;
                        while (xr9.zm()) {
                            int iHm9 = xr9.hm();
                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                            int iBj8 = abstractC0283bUUU9.bj(iHm9);
                            short s20 = sUU4;
                            int i55 = i54;
                            while (i55 != 0) {
                                int i56 = s20 ^ i55;
                                i55 = (s20 & i55) << 1;
                                s20 = i56 == true ? 1 : 0;
                            }
                            int i57 = iBj8 - s20;
                            iArr9[i54] = abstractC0283bUUU9.kj((i57 & s19) + (i57 | s19));
                            i54 = (i54 & 1) + (i54 | 1);
                        }
                        String str7 = new String(iArr9, 0, i54);
                        int i58 = (1110080164 | 143314696) & ((~1110080164) | (~143314696));
                        int i59 = (i58 | (-1252039270)) & ((~i58) | (~(-1252039270)));
                        int i60 = 1700398062 ^ (-1700404635);
                        short sUU5 = (short) (KK.UU() ^ i59);
                        int iUU20 = KK.UU();
                        short s21 = (short) ((iUU20 | i60) & ((~iUU20) | (~i60)));
                        int[] iArr10 = new int["\u00074".length()];
                        Xr xr10 = new Xr("\u00074");
                        short s22 = 0;
                        while (xr10.zm()) {
                            int iHm10 = xr10.hm();
                            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                            int iBj9 = abstractC0283bUUU10.bj(iHm10);
                            int i61 = s22 * s21;
                            iArr10[s22] = abstractC0283bUUU10.kj((((~sUU5) & i61) | ((~i61) & sUU5)) + iBj9);
                            int i62 = 1;
                            while (i62 != 0) {
                                int i63 = s22 ^ i62;
                                i62 = (s22 & i62) << 1;
                                s22 = i63 == true ? 1 : 0;
                            }
                        }
                        String str8 = new String(iArr10, 0, s22);
                        try {
                            Class<?> cls6 = Class.forName(str7);
                            Field field5 = 0 != 0 ? cls6.getField(str8) : cls6.getDeclaredField(str8);
                            field5.setAccessible(true);
                            field5.set(null, hashSet);
                        } catch (Throwable th5) {
                        }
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

    private static String UU() {
        int iUU = GZ.UU();
        int i = 952050704 ^ (-360196353);
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = Xe.UU();
        String strGU = ServiceConnectionC0361kT.gU("UUUUUUUUUUUUUUUUUUUUUUUUUU", (short) ((iUU2 | i2) & ((~iUU2) | (~i2))));
        String lowerCase = strGU.toLowerCase(Locale.getDefault());
        int iUU3 = qd.UU();
        int i3 = ((~(-609679504)) & iUU3) | ((~iUU3) & (-609679504));
        int iUU4 = C0478xe.UU();
        String str = strGU + lowerCase + C0317gZ.KU("!!!!!!!!!!", (short) ((iUU4 | i3) & ((~iUU4) | (~i3))));
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        while (true) {
            int i5 = ((~49872224) & 509101625) | ((~509101625) & 49872224);
            if (i4 >= (((~480295753) & i5) | ((~i5) & 480295753))) {
                return sb.toString();
            }
            sb.append(str.charAt(Math.abs(secureRandom.nextInt()) % str.length()));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i4 ^ i6;
                i6 = (i4 & i6) << 1;
                i4 = i7;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v160, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v195, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v213, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v290, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v307, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v328, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v363, types: [int] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v438, types: [int] */
    /* JADX WARN: Type inference failed for: r0v532, types: [int] */
    public static void bU() throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        List listBU;
        int i;
        if (AsyncTaskC0272Zk.JU(XT.UU) && C0407qL.jU(0)) {
            C0261Vw.VU(1);
            C0261Vw.VU(1);
            String str = C0377lr.bU;
            int i2 = ((~(-220780507)) & 220771980) | ((~220771980) & (-220780507));
            int iUU = KK.UU();
            C0261Vw.VU(str.compareTo(C0300eb.QU("351)/1-%", (short) (((~i2) & iUU) | ((~iUU) & i2)))));
        }
        boolean zVU = C0350jg.vU();
        RunnableC0471xT.bU(C0332iK.UU);
        C0276Zw.UU(C0332iK.UU);
        if (zVU) {
            return;
        }
        int i3 = XN.UU;
        int i4 = 0;
        while (i4 > (KK.UU() ^ ((683383659 | 1052981513) & ((~683383659) | (~1052981513))))) {
            String str2 = Qb.bU;
            C0332iK.UU -= str2.length() * 2;
            JZ.kU = str2;
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
        }
        ApplicationInfo applicationInfoUU = FV.UU();
        int iUU2 = KK.UU();
        int i7 = 1940985007 ^ 1707736996;
        int i8 = (iUU2 | i7) & ((~iUU2) | (~i7));
        int iUU3 = GZ.UU();
        int i9 = (iUU3 | 768022380) & ((~iUU3) | (~768022380));
        int iUU4 = GZ.UU();
        short s = (short) ((iUU4 | i8) & ((~iUU4) | (~i8)));
        int iUU5 = GZ.UU();
        short s2 = (short) (((~i9) & iUU5) | ((~iUU5) & i9));
        int[] iArr = new int["^Q\u00197T".length()];
        Xr xr = new Xr("^Q\u00197T");
        int i10 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i11 = i10;
            while (i11 != 0) {
                int i12 = s3 ^ i11;
                i11 = (s3 & i11) << 1;
                s3 = i12 == true ? 1 : 0;
            }
            iArr[i10] = abstractC0283bUUU.kj(((s3 & iBj) + (s3 | iBj)) - s2);
            i10 = (i10 & 1) + (i10 | 1);
        }
        String str3 = new String(iArr, 0, i10);
        int iUU6 = ZK.UU() ^ (-1651583916);
        int iUU7 = Xe.UU();
        String strKU = C0470xS.kU("\u001f*", (short) (((~iUU6) & iUU7) | ((~iUU7) & iUU6)));
        try {
            Class<?> cls = Class.forName(str3);
            Field field = 0 != 0 ? cls.getField(strKU) : cls.getDeclaredField(strKU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        synchronized (((Set) obj)) {
            String strGU = C0388nq.GU("\u001b'\u001c)%\u001e\u0018`\u0015 \u001e#\u0013\u001b X\u001a\u0016Ug\u0016\u0015\u0010\f\u0005\u0002\u0014\b\r\u000bd\t\u007f\b", (short) (GZ.UU() ^ (591692415 ^ 591706994)), (short) (GZ.UU() ^ (1608298560 ^ 1608293151)));
            int i13 = 113538287 ^ (-113526362);
            int iUU8 = qd.UU();
            String strBU = C0470xS.bU("'$+)\u001b\u001e}$.", (short) ((iUU8 | i13) & ((~iUU8) | (~i13))));
            try {
                Class<?> cls2 = Class.forName(strGU);
                Field field2 = 1 != 0 ? cls2.getField(strBU) : cls2.getDeclaredField(strBU);
                field2.setAccessible(true);
                obj2 = field2.get(applicationInfoUU);
            } catch (Throwable th2) {
                obj2 = null;
            }
            String str4 = (String) obj2;
            RunnableC0471xT.bU(C0332iK.UU + C0332iK.UU);
            RunnableC0471xT.KU(new Float(C0332iK.UU).intValue() % 34);
            int i14 = (2021244188 | (-2021239540)) & ((~2021244188) | (~(-2021239540)));
            int i15 = (1920345293 | 1252428341) & ((~1920345293) | (~1252428341));
            Class<?> cls3 = Class.forName(XW.jU("U\u0001n&H", (short) (KK.UU() ^ i14), (short) (KK.UU() ^ (((~(-953205489)) & i15) | ((~i15) & (-953205489))))));
            Class<?>[] clsArr = new Class[0];
            Object[] objArr = new Object[0];
            int i16 = (((~1485477922) & 1556585818) | ((~1556585818) & 1485477922)) ^ (-72171741);
            int iUU9 = Bf.UU();
            short s4 = (short) ((iUU9 | i16) & ((~iUU9) | (~i16)));
            int[] iArr2 = new int[",-".length()];
            Xr xr2 = new Xr(",-");
            int i17 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i17] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s4 ^ i17));
                i17++;
            }
            Method declaredMethod = cls3.getDeclaredMethod(new String(iArr2, 0, i17), clsArr);
            try {
                declaredMethod.setAccessible(true);
                Context context = (Context) declaredMethod.invoke(null, objArr);
                XN.UU = 0;
                int i18 = ((726475903 | 692690677) & ((~726475903) | (~692690677))) ^ 33854657;
                int i19 = ((~1918099837) & 1918095376) | ((~1918095376) & 1918099837);
                short sUU = (short) (ZK.UU() ^ i18);
                int iUU10 = ZK.UU();
                Class<?> cls4 = Class.forName(LK.qU("US7/\u001a\u0007\u0010CfdP`?:.Ru\u0014\u0001pNS]", sUU, (short) (((~i19) & iUU10) | ((~iUU10) & i19))));
                Class<?>[] clsArr2 = new Class[0];
                Object[] objArr2 = new Object[0];
                int i20 = ((~1701873716) & 1558551360) | ((~1558551360) & 1701873716);
                int i21 = ((~966083402) & i20) | ((~i20) & 966083402);
                int i22 = ((~28643961) & 28647502) | ((~28647502) & 28643961);
                short sUU2 = (short) (GZ.UU() ^ i21);
                int iUU11 = GZ.UU();
                short s5 = (short) ((iUU11 | i22) & ((~iUU11) | (~i22)));
                int[] iArr3 = new int["\u007f~\u000f^\t~\u0012\u0013l\u0011\u0004\b\n\u0018".length()];
                Xr xr3 = new Xr("\u007f~\u000f^\t~\u0012\u0013l\u0011\u0004\b\n\u0018");
                int i23 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    short s6 = sUU2;
                    int i24 = i23;
                    while (i24 != 0) {
                        int i25 = s6 ^ i24;
                        i24 = (s6 & i24) << 1;
                        s6 = i25 == true ? 1 : 0;
                    }
                    iArr3[i23] = abstractC0283bUUU3.kj((iBj2 - s6) - s5);
                    i23++;
                }
                Method method = cls4.getMethod(new String(iArr3, 0, i23), clsArr2);
                try {
                    method.setAccessible(true);
                    ClassLoader classLoader = (ClassLoader) method.invoke(context, objArr2);
                    boolean z = classLoader instanceof PathClassLoader;
                    if (C0433tg.Ke(C0377lr.bU)) {
                        StringBuilder sbAppend = new StringBuilder().append(C0413qZ.bU);
                        int i26 = (1767617635 | 1443476977) & ((~1767617635) | (~1443476977));
                        int i27 = ((~1062342344) & i26) | ((~i26) & 1062342344);
                        int iUU12 = C0333iU.UU();
                        short s7 = (short) ((iUU12 | i27) & ((~iUU12) | (~i27)));
                        int[] iArr4 = new int["wgxwzqsd".length()];
                        Xr xr4 = new Xr("wgxwzqsd");
                        int i28 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj3 = abstractC0283bUUU4.bj(iHm4);
                            short s8 = s7;
                            int i29 = s7;
                            while (i29 != 0) {
                                int i30 = s8 ^ i29;
                                i29 = (s8 & i29) << 1;
                                s8 = i30 == true ? 1 : 0;
                            }
                            int i31 = s8 + s7;
                            int i32 = i28;
                            while (i32 != 0) {
                                int i33 = i31 ^ i32;
                                i32 = (i31 & i32) << 1;
                                i31 = i33;
                            }
                            iArr4[i28] = abstractC0283bUUU4.kj(i31 + iBj3);
                            int i34 = 1;
                            while (i34 != 0) {
                                int i35 = i28 ^ i34;
                                i34 = (i28 & i34) << 1;
                                i28 = i35;
                            }
                        }
                        C0365ke.bU = sbAppend.append(new String(iArr4, 0, i28)).toString();
                    }
                    if (!z) {
                        return;
                    }
                    PathClassLoader pathClassLoader = (PathClassLoader) classLoader;
                    int i36 = (647820395 ^ 1483325884) ^ (-2130005485);
                    int iUU13 = C0478xe.UU();
                    String strXU = Lq.xU("d\u0010<5=", (short) ((iUU13 | i36) & ((~iUU13) | (~i36))));
                    int i37 = 188515725 ^ 188535019;
                    int iUU14 = C0333iU.UU();
                    short s9 = (short) ((iUU14 | i37) & ((~iUU14) | (~i37)));
                    short sUU3 = (short) (C0333iU.UU() ^ (541261124 ^ 541239822));
                    int[] iArr5 = new int["\u001c@".length()];
                    Xr xr5 = new Xr("\u001c@");
                    short s10 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        iArr5[s10] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (C0495yd.UU[s10 % C0495yd.UU.length] ^ ((s10 * sUU3) + s9)));
                        s10 = (s10 & 1) + (s10 | 1);
                    }
                    String str5 = new String(iArr5, 0, s10);
                    try {
                        Class<?> cls5 = Class.forName(strXU);
                        Field field3 = 0 != 0 ? cls5.getField(str5) : cls5.getDeclaredField(str5);
                        field3.setAccessible(true);
                        obj3 = field3.get(null);
                    } catch (Throwable th3) {
                        obj3 = null;
                    }
                    Set set = (Set) obj3;
                    double dCeil = Math.ceil(C0332iK.UU);
                    if (dCeil == 0.0d && C0456vv.IU(C0299eW.UU) && dCeil > C0332iK.UU) {
                        int i38 = (int) dCeil;
                        C0261Vw.VU(C0413qZ.bU.lastIndexOf((i38 & 16) + (i38 | 16)));
                    }
                    boolean zContains = set.contains(str4);
                    int i39 = ((~518775693) & 1366360828) | ((~1366360828) & 518775693);
                    int i40 = ((~(-1335552216)) & i39) | ((~i39) & (-1335552216));
                    int iUU15 = Bf.UU();
                    String strUU = C0470xS.UU("\"!%", (short) ((iUU15 | i40) & ((~iUU15) | (~i40))));
                    int i41 = Integer.parseInt(strUU);
                    while (C0407qL.jU(i41)) {
                        int i42 = i41;
                        while (true) {
                            int length = strUU.length();
                            if (i42 >= (length & (-8)) + (length | (-8))) {
                                break;
                            }
                            if (C0339iq.iU(i42) || C0339iq.iU(XT.UU)) {
                                C0332iK.UU -= C0216Fk.UU;
                            }
                            i42 = (i42 & 1) + (i42 | 1);
                        }
                        if (i41 <= strUU.length() || i41 >= 0) {
                            break;
                        }
                    }
                    if (zContains) {
                        return;
                    }
                    int i43 = (((~933087608) & 71720101) | ((~71720101) & 933087608)) ^ (-870048273);
                    int i44 = ((~(-1623640648)) & 1623633979) | ((~1623633979) & (-1623640648));
                    int iUU16 = KK.UU();
                    short s11 = (short) (((~i43) & iUU16) | ((~iUU16) & i43));
                    short sUU4 = (short) (KK.UU() ^ i44);
                    int[] iArr6 = new int["eZ$Dc".length()];
                    Xr xr6 = new Xr("eZ$Dc");
                    int i45 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj4 = abstractC0283bUUU6.bj(iHm6) - (s11 + i45);
                        int i46 = sUU4;
                        while (i46 != 0) {
                            int i47 = iBj4 ^ i46;
                            i46 = (iBj4 & i46) << 1;
                            iBj4 = i47;
                        }
                        iArr6[i45] = abstractC0283bUUU6.kj(iBj4);
                        i45++;
                    }
                    String str6 = new String(iArr6, 0, i45);
                    int i48 = ((~(-1195850379)) & 1195851294) | ((~1195851294) & (-1195850379));
                    int i49 = (233358136 | 438404148) & ((~233358136) | (~438404148));
                    int i50 = (i49 | (-399067892)) & ((~i49) | (~(-399067892)));
                    int iUU17 = qd.UU();
                    short s12 = (short) ((iUU17 | i48) & ((~iUU17) | (~i48)));
                    int iUU18 = qd.UU();
                    short s13 = (short) ((iUU18 | i50) & ((~iUU18) | (~i50)));
                    int[] iArr7 = new int["kW".length()];
                    Xr xr7 = new Xr("kW");
                    short s14 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        iArr7[s14] = abstractC0283bUUU7.kj(((s14 * s13) ^ s12) + abstractC0283bUUU7.bj(iHm7));
                        int i51 = 1;
                        while (i51 != 0) {
                            int i52 = s14 ^ i51;
                            i51 = (s14 & i51) << 1;
                            s14 = i52 == true ? 1 : 0;
                        }
                    }
                    String str7 = new String(iArr7, 0, s14);
                    try {
                        Class<?> cls6 = Class.forName(str6);
                        Field field4 = 0 != 0 ? cls6.getField(str7) : cls6.getDeclaredField(str7);
                        field4.setAccessible(true);
                        obj4 = field4.get(null);
                    } catch (Throwable th4) {
                        obj4 = null;
                    }
                    Set set2 = (Set) obj4;
                    StringBuilder sbAppend2 = new StringBuilder().append(C0327hf.bU);
                    int i53 = ((~(-953681020)) & 953689423) | ((~953689423) & (-953681020));
                    int iUU19 = C0478xe.UU();
                    sbAppend2.append(C0520zr.VU("m4Qc+xU", (short) (((~i53) & iUU19) | ((~iUU19) & i53)))).toString().length();
                    int iCeil = (int) Math.ceil(Math.abs((C0332iK.UU * 4.0d) / 3.141d));
                    if (iCeil < 0) {
                        double d = -3.140000104904175d;
                        double dSin = Math.sin(C0211Bx.UU);
                        double dCos = Math.cos(C0256Tk.bU * 1.1d);
                        double dSin2 = Math.sin(Math.random());
                        while (true) {
                            if (d <= dCos && iCeil * dSin < dSin2) {
                                break;
                            }
                            short sUU5 = (short) (Xe.UU() ^ ((449916798 | (-449915521)) & ((~449916798) | (~(-449915521)))));
                            int[] iArr8 = new int["smPpmcg_".length()];
                            Xr xr8 = new Xr("smPpmcg_");
                            int i54 = 0;
                            while (xr8.zm()) {
                                int iHm8 = xr8.hm();
                                AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                                iArr8[i54] = abstractC0283bUUU8.kj((sUU5 & i54) + (sUU5 | i54) + abstractC0283bUUU8.bj(iHm8));
                                i54++;
                            }
                            C0365ke.bU = new String(iArr8, 0, i54);
                            d -= 1.0d;
                            if (dSin > d) {
                                C0398pW.bU = XN.UU + (C0377lr.bU.length() * ((int) dSin2));
                                break;
                            }
                        }
                    }
                    set2.add(str4);
                    short sUU6 = (short) (C0333iU.UU() ^ ((487090524 | 487094453) & ((~487090524) | (~487094453))));
                    int[] iArr9 = new int[">J?LHA;\u00048CAF6>C{=9x\u000b983/(%7+0.\b,#+".length()];
                    Xr xr9 = new Xr(">J?LHA;\u00048CAF6>C{=9x\u000b983/(%7+0.\b,#+");
                    int i55 = 0;
                    while (xr9.zm()) {
                        int iHm9 = xr9.hm();
                        AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                        int i56 = sUU6 + sUU6;
                        iArr9[i55] = abstractC0283bUUU9.kj((i56 & i55) + (i56 | i55) + abstractC0283bUUU9.bj(iHm9));
                        i55 = (i55 & 1) + (i55 | 1);
                    }
                    String str8 = new String(iArr9, 0, i55);
                    int i57 = (922078179 | 542672793) & ((~922078179) | (~542672793));
                    short sUU7 = (short) (C0333iU.UU() ^ ((i57 | 380443281) & ((~i57) | (~380443281))));
                    int[] iArr10 = new int["\u001a\u0018,\u001a}$.".length()];
                    Xr xr10 = new Xr("\u001a\u0018,\u001a}$.");
                    int i58 = 0;
                    while (xr10.zm()) {
                        int iHm10 = xr10.hm();
                        AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                        int iBj5 = abstractC0283bUUU10.bj(iHm10);
                        int i59 = sUU7 ^ i58;
                        while (iBj5 != 0) {
                            int i60 = i59 ^ iBj5;
                            iBj5 = (i59 & iBj5) << 1;
                            i59 = i60;
                        }
                        iArr10[i58] = abstractC0283bUUU10.kj(i59);
                        i58++;
                    }
                    String str9 = new String(iArr10, 0, i58);
                    try {
                        Class<?> cls7 = Class.forName(str8);
                        Field field5 = 1 != 0 ? cls7.getField(str9) : cls7.getDeclaredField(str9);
                        field5.setAccessible(true);
                        obj5 = field5.get(applicationInfoUU);
                    } catch (Throwable th5) {
                        obj5 = null;
                    }
                    String str10 = (String) obj5;
                    int i61 = (248019086 | 1214824795) & ((~248019086) | (~1214824795));
                    String strUU2 = C0290cX.uU("\u000f\u0002Ig\u0005", (short) (Bf.UU() ^ (900783852 ^ (-900774634))), (short) (Bf.UU() ^ (((~(-1184937185)) & i61) | ((~i61) & (-1184937185)))));
                    short sUU8 = (short) (GZ.UU() ^ ((1876488114 | 1876472585) & ((~1876488114) | (~1876472585))));
                    int[] iArr11 = new int["no".length()];
                    Xr xr11 = new Xr("no");
                    int i62 = 0;
                    while (xr11.zm()) {
                        int iHm11 = xr11.hm();
                        AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                        int iBj6 = abstractC0283bUUU11.bj(iHm11);
                        int i63 = (sUU8 & sUU8) + (sUU8 | sUU8);
                        int i64 = sUU8;
                        while (i64 != 0) {
                            int i65 = i63 ^ i64;
                            i64 = (i63 & i64) << 1;
                            i63 = i65;
                        }
                        iArr11[i62] = abstractC0283bUUU11.kj(iBj6 - (i63 + i62));
                        i62++;
                    }
                    String str11 = new String(iArr11, 0, i62);
                    try {
                        Class<?> cls8 = Class.forName(strUU2);
                        Field field6 = 0 != 0 ? cls8.getField(str11) : cls8.getDeclaredField(str11);
                        field6.setAccessible(true);
                        obj6 = field6.get(null);
                    } catch (Throwable th6) {
                        obj6 = null;
                    }
                    String str12 = (String) obj6;
                    if (Math.random() * 100.0d < 0.0d) {
                        switch (C0299eW.UU) {
                            case 1:
                                C0332iK.UU += C0332iK.UU;
                            case 2:
                                C0332iK.UU += C0332iK.UU;
                            case 3:
                                C0332iK.UU -= C0332iK.UU * (-2.0f);
                                break;
                        }
                    }
                    File file = new File(str10, str12);
                    if (C0365ke.bU == null) {
                        int i66 = C0256Tk.bU;
                        JZ.bU = (i66 & 1) + (i66 | 1);
                    }
                    boolean zVU2 = C0350jg.VU();
                    if (C0284bV.pU(C0332iK.UU - C0332iK.UU)) {
                        RunnableC0471xT.KU(new Float(C0332iK.UU).intValue() % 13);
                    }
                    if (zVU2) {
                        TZ.kU(0.0f);
                        kU(file);
                    }
                    String str13 = BU.kU;
                    if (str13.isEmpty()) {
                        int i67 = (((~370772316) & 1641827895) | ((~1641827895) & 370772316)) ^ (-2009443740);
                        int i68 = ((~(-443338336)) & 443345952) | ((~443345952) & (-443338336));
                        int iUU20 = C0478xe.UU();
                        short s15 = (short) ((iUU20 | i67) & ((~iUU20) | (~i67)));
                        short sUU9 = (short) (C0478xe.UU() ^ i68);
                        int[] iArr12 = new int["\u007f\u007fs{Rtvn".length()];
                        Xr xr12 = new Xr("\u007f\u007fs{Rtvn");
                        short s16 = 0;
                        while (xr12.zm()) {
                            int iHm12 = xr12.hm();
                            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                            int iBj7 = abstractC0283bUUU12.bj(iHm12);
                            int i69 = s15 + s16;
                            int i70 = (i69 & iBj7) + (i69 | iBj7);
                            int i71 = sUU9;
                            while (i71 != 0) {
                                int i72 = i70 ^ i71;
                                i71 = (i70 & i71) << 1;
                                i70 = i72;
                            }
                            iArr12[s16] = abstractC0283bUUU12.kj(i70);
                            s16 = (s16 & 1) + (s16 | 1);
                        }
                        String str14 = new String(iArr12, 0, s16);
                        int i73 = 715652142 ^ 1509792089;
                        int i74 = ((~(-1935309585)) & i73) | ((~i73) & (-1935309585));
                        int iUU21 = qd.UU();
                        short s17 = (short) ((iUU21 | i74) & ((~iUU21) | (~i74)));
                        int[] iArr13 = new int[")37</\u0011593B".length()];
                        Xr xr13 = new Xr(")37</\u0011593B");
                        int i75 = 0;
                        while (xr13.zm()) {
                            int iHm13 = xr13.hm();
                            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                            int iBj8 = abstractC0283bUUU13.bj(iHm13);
                            short s18 = s17;
                            int i76 = s17;
                            while (i76 != 0) {
                                int i77 = s18 ^ i76;
                                i76 = (s18 & i76) << 1;
                                s18 = i77 == true ? 1 : 0;
                            }
                            int i78 = i75;
                            while (i78 != 0) {
                                int i79 = s18 ^ i78;
                                i78 = (s18 & i78) << 1;
                                s18 = i79 == true ? 1 : 0;
                            }
                            iArr13[i75] = abstractC0283bUUU13.kj(iBj8 - s18);
                            i75++;
                        }
                        str13.replaceAll(str14, new String(iArr13, 0, i75));
                        C0351jk.XU(str13);
                    }
                    String strUU3 = UU();
                    int i80 = ((~(-1392632115)) & 1392613860) | ((~1392613860) & (-1392632115));
                    int i81 = 1779977773 ^ (-1779984494);
                    int iUU22 = Xe.UU();
                    short s19 = (short) (((~i80) & iUU22) | ((~iUU22) & i80));
                    int iUU23 = Xe.UU();
                    short s20 = (short) ((iUU23 | i81) & ((~iUU23) | (~i81)));
                    int[] iArr14 = new int["h".length()];
                    Xr xr14 = new Xr("h");
                    short s21 = 0;
                    while (xr14.zm()) {
                        int iHm14 = xr14.hm();
                        AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                        int iBj9 = abstractC0283bUUU14.bj(iHm14);
                        short s22 = C0495yd.UU[s21 % C0495yd.UU.length];
                        int i82 = (s19 & s19) + (s19 | s19);
                        int i83 = s21 * s20;
                        int i84 = (i82 & i83) + (i82 | i83);
                        iArr14[s21] = abstractC0283bUUU14.kj(((s22 | i84) & ((~s22) | (~i84))) + iBj9);
                        int i85 = 1;
                        while (i85 != 0) {
                            int i86 = s21 ^ i85;
                            i85 = (s21 & i85) << 1;
                            s21 = i86 == true ? 1 : 0;
                        }
                    }
                    String str15 = new String(iArr14, 0, s21);
                    if (str15.length() > ((((~1502577469) & 164854666) | ((~164854666) & 1502577469)) ^ 1348270254)) {
                        C0261Vw.VU(str15.length());
                    }
                    File file2 = new File(file, strUU3);
                    try {
                        int i87 = ((564146468 | 638877675) & ((~564146468) | (~638877675))) ^ 129263617;
                        int iUU24 = C0333iU.UU();
                        short s23 = (short) (((~i87) & iUU24) | ((~iUU24) & i87));
                        int[] iArr15 = new int["6+p\u00114".length()];
                        Xr xr15 = new Xr("6+p\u00114");
                        short s24 = 0;
                        while (xr15.zm()) {
                            int iHm15 = xr15.hm();
                            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                            iArr15[s24] = abstractC0283bUUU15.kj(abstractC0283bUUU15.bj(iHm15) - (s23 ^ s24));
                            int i88 = 1;
                            while (i88 != 0) {
                                int i89 = s24 ^ i88;
                                i88 = (s24 & i88) << 1;
                                s24 = i89 == true ? 1 : 0;
                            }
                        }
                        String str16 = new String(iArr15, 0, s24);
                        int i90 = 2140330515 ^ (-2140310006);
                        int i91 = (((~1715771804) & 119946322) | ((~119946322) & 1715771804)) ^ (-1633876959);
                        int iUU25 = Xe.UU();
                        short s25 = (short) ((iUU25 | i90) & ((~iUU25) | (~i90)));
                        int iUU26 = Xe.UU();
                        short s26 = (short) ((iUU26 | i91) & ((~iUU26) | (~i91)));
                        int[] iArr16 = new int["mg".length()];
                        Xr xr16 = new Xr("mg");
                        short s27 = 0;
                        while (xr16.zm()) {
                            int iHm16 = xr16.hm();
                            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                            iArr16[s27] = abstractC0283bUUU16.kj(abstractC0283bUUU16.bj(iHm16) - ((s27 * s26) ^ s25));
                            int i92 = 1;
                            while (i92 != 0) {
                                int i93 = s27 ^ i92;
                                i92 = (s27 & i92) << 1;
                                s27 = i93 == true ? 1 : 0;
                            }
                        }
                        String str17 = new String(iArr16, 0, s27);
                        try {
                            Class<?> cls9 = Class.forName(str16);
                            Field field7 = 0 != 0 ? cls9.getField(str17) : cls9.getDeclaredField(str17);
                            field7.setAccessible(true);
                            obj7 = field7.get(null);
                        } catch (Throwable th7) {
                            obj7 = null;
                        }
                        String[] strArr = (String[]) obj7;
                        int i94 = ((~830999293) & 831003082) | ((~831003082) & 830999293);
                        int i95 = (26493346 | 26501455) & ((~26493346) | (~26501455));
                        int iUU27 = GZ.UU();
                        String strBU2 = C0368kv.BU("^S\u001d=\\", (short) (((~i94) & iUU27) | ((~iUU27) & i94)), (short) (GZ.UU() ^ i95));
                        int i96 = (34837755 | (-34853279)) & ((~34837755) | (~(-34853279)));
                        int iUU28 = Bf.UU();
                        String strPU = QS.PU("&\u000f", (short) ((iUU28 | i96) & ((~iUU28) | (~i96))));
                        try {
                            Class<?> cls10 = Class.forName(strBU2);
                            Field field8 = 0 != 0 ? cls10.getField(strPU) : cls10.getDeclaredField(strPU);
                            field8.setAccessible(true);
                            obj8 = field8.get(null);
                        } catch (Throwable th8) {
                            obj8 = null;
                        }
                        byte[] bArr = (byte[]) obj8;
                        int i97 = 1243525919 ^ 1410499053;
                        int i98 = (i97 | (-504129211)) & ((~i97) | (~(-504129211)));
                        int iUU29 = Xe.UU();
                        String strXU2 = Lq.xU("<g^\u001dc", (short) (((~i98) & iUU29) | ((~iUU29) & i98)));
                        int i99 = ((~756165424) & 389458824) | ((~389458824) & 756165424);
                        short sUU10 = (short) (Xe.UU() ^ (((~(-975492925)) & i99) | ((~i99) & (-975492925))));
                        short sUU11 = (short) (Xe.UU() ^ (366585798 ^ (-366600767)));
                        int[] iArr17 = new int["\u0002N".length()];
                        Xr xr17 = new Xr("\u0002N");
                        short s28 = 0;
                        while (xr17.zm()) {
                            int iHm17 = xr17.hm();
                            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                            int iBj10 = abstractC0283bUUU17.bj(iHm17);
                            short s29 = C0495yd.UU[s28 % C0495yd.UU.length];
                            int i100 = (s28 * sUU11) + sUU10;
                            iArr17[s28] = abstractC0283bUUU17.kj(iBj10 - ((s29 | i100) & ((~s29) | (~i100))));
                            int i101 = 1;
                            while (i101 != 0) {
                                int i102 = s28 ^ i101;
                                i101 = (s28 & i101) << 1;
                                s28 = i102 == true ? 1 : 0;
                            }
                        }
                        String str18 = new String(iArr17, 0, s28);
                        try {
                            Class<?> cls11 = Class.forName(strXU2);
                            Field field9 = 0 != 0 ? cls11.getField(str18) : cls11.getDeclaredField(str18);
                            field9.setAccessible(true);
                            obj9 = field9.get(null);
                        } catch (Throwable th9) {
                            obj9 = null;
                        }
                        byte[] bArr2 = (byte[]) obj9;
                        int i103 = (1143714647 ^ 163189278) ^ 1301389633;
                        while (i103 > 0) {
                            C0276Zw.UU(i103);
                            int i104 = -4;
                            while (i104 != 0) {
                                int i105 = i103 ^ i104;
                                i104 = (i103 & i104) << 1;
                                i103 = i105;
                            }
                        }
                        listBU = C0467xH.bU(strArr, file2, bArr, bArr2);
                        i = 0;
                    } catch (Exception e) {
                    }
                    while (true) {
                        if (i >= C0398pW.bU % 16 && i <= i + i) {
                            C0497yk.UU(pathClassLoader, file2, listBU);
                            RunnableC0471xT.bU(C0332iK.UU);
                            C0276Zw.UU(C0332iK.UU);
                            try {
                                String str19 = RK.UU;
                                if (str19.isEmpty()) {
                                    String strUU4 = C0470xS.UU("prhrKosm", (short) (C0333iU.UU() ^ (((~671712710) & 671711536) | ((~671711536) & 671712710))));
                                    int i106 = ((~894437911) & 163069629) | ((~163069629) & 894437911);
                                    int i107 = (i106 | (-1021846286)) & ((~i106) | (~(-1021846286)));
                                    int i108 = (((~1399734650) & 373977082) | ((~373977082) & 1399734650)) ^ (-1160001151);
                                    short sUU12 = (short) (qd.UU() ^ i107);
                                    int iUU30 = qd.UU();
                                    str19.replaceAll(strUU4, ServiceConnectionC0361kT.XU("\n\u0014\u0018\u001d\u0010q\u0016\u001a\u0014#", sUU12, (short) ((iUU30 | i108) & ((~iUU30) | (~i108)))));
                                    C0351jk.XU(str19);
                                }
                                gU(file2);
                                double dCeil2 = Math.ceil(C0332iK.UU);
                                if (dCeil2 == 0.0d && C0456vv.IU(C0256Tk.bU) && dCeil2 > C0332iK.UU) {
                                    String str20 = BU.kU;
                                    int i109 = (int) dCeil2;
                                    int i110 = 16;
                                    while (i110 != 0) {
                                        int i111 = i109 ^ i110;
                                        i110 = (i109 & i110) << 1;
                                        i109 = i111;
                                    }
                                    C0261Vw.VU(str20.lastIndexOf(i109));
                                }
                            } catch (Exception e2) {
                            }
                            return;
                        }
                        int i112 = 2106506876 ^ 2106500733;
                        int i113 = ((~699170594) & 463052289) | ((~463052289) & 699170594);
                        int i114 = (i113 | 842389473) & ((~i113) | (~842389473));
                        int iUU31 = C0333iU.UU();
                        short s30 = (short) ((iUU31 | i112) & ((~iUU31) | (~i112)));
                        int iUU32 = C0333iU.UU();
                        short s31 = (short) (((~i114) & iUU32) | ((~iUU32) & i114));
                        int[] iArr18 = new int["c\u000f%s".length()];
                        Xr xr18 = new Xr("c\u000f%s");
                        short s32 = 0;
                        while (xr18.zm()) {
                            int iHm18 = xr18.hm();
                            AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                            int iBj11 = abstractC0283bUUU18.bj(iHm18);
                            int i115 = s32 * s31;
                            int i116 = (i115 | s30) & ((~i115) | (~s30));
                            iArr18[s32] = abstractC0283bUUU18.kj((i116 & iBj11) + (i116 | iBj11));
                            s32 = (s32 & 1) + (s32 | 1);
                        }
                        String str21 = new String(iArr18, 0, s32);
                        float f = Float.parseFloat(str21);
                        TZ.kU(f);
                        if (f > 0.0f || f < i * 5628 || Bq.Ue(str21)) {
                            C0276Zw.UU(f);
                        }
                        int i117 = 128;
                        while (i117 != 0) {
                            int i118 = i ^ i117;
                            i117 = (i & i117) << 1;
                            i = i118;
                        }
                        i = (i & 1) + (i | 1);
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        }
    }

    public static byte[] cnz() {
        int iUU = Bf.UU();
        byte[] bArr = new byte[((~1185733343) & iUU) | ((~iUU) & 1185733343)];
        // fill-array-data instruction
        bArr[0] = -37;
        bArr[1] = 118;
        bArr[2] = 24;
        bArr[3] = 97;
        bArr[4] = 35;
        bArr[5] = -113;
        bArr[6] = 58;
        bArr[7] = -126;
        bArr[8] = 91;
        bArr[9] = 82;
        bArr[10] = -65;
        bArr[11] = -29;
        bArr[12] = -111;
        bArr[13] = 33;
        bArr[14] = 36;
        bArr[15] = -4;
        return bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    private static void gU(File file) throws Exception {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        int length = fileArrListFiles.length;
        for (int i = 0; i < length; i = (i & 1) + (i | 1)) {
            File file2 = fileArrListFiles[i];
            if (file2.isDirectory()) {
                gU(file2);
                file2.delete();
            } else {
                file2.delete();
                String strGU = C0381mZ.gU(file2);
                int i2 = (616517911 | 644110929) & ((~616517911) | (~644110929));
                int i3 = (i2 | (-47907533)) & ((~i2) | (~(-47907533)));
                int iUU = Bf.UU();
                short s = (short) (((~i3) & iUU) | ((~iUU) & i3));
                int[] iArr = new int["\u000f5*".length()];
                Xr xr = new Xr("\u000f5*");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                    int i4 = s + s2;
                    iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i4) & ((~s3) | (~i4))));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                if (strGU.equals(new String(iArr, 0, s2))) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[(1967140678 | 1967140783) & ((~1967140678) | (~1967140783))];
                        // fill-array-data instruction
                        bArr[0] = 80;
                        bArr[1] = 75;
                        bArr[2] = 3;
                        bArr[3] = 4;
                        bArr[4] = 20;
                        bArr[5] = 0;
                        bArr[6] = 8;
                        bArr[7] = 8;
                        bArr[8] = 8;
                        bArr[9] = 0;
                        bArr[10] = 0;
                        bArr[11] = 0;
                        bArr[12] = 33;
                        bArr[13] = 0;
                        bArr[14] = 0;
                        bArr[15] = 0;
                        bArr[16] = 0;
                        bArr[17] = 0;
                        bArr[18] = 0;
                        bArr[19] = 0;
                        bArr[20] = 0;
                        bArr[21] = 0;
                        bArr[22] = 0;
                        bArr[23] = 0;
                        bArr[24] = 0;
                        bArr[25] = 0;
                        bArr[26] = 11;
                        bArr[27] = 0;
                        bArr[28] = 9;
                        bArr[29] = 0;
                        bArr[30] = 99;
                        bArr[31] = 108;
                        bArr[32] = 97;
                        bArr[33] = 115;
                        bArr[34] = 115;
                        bArr[35] = 101;
                        bArr[36] = 115;
                        bArr[37] = 46;
                        bArr[38] = 100;
                        bArr[39] = 101;
                        bArr[40] = 120;
                        bArr[41] = 85;
                        bArr[42] = 84;
                        bArr[43] = 5;
                        bArr[44] = 0;
                        bArr[45] = 1;
                        bArr[46] = 50;
                        bArr[47] = -1;
                        bArr[48] = -67;
                        bArr[49] = 11;
                        bArr[50] = 75;
                        bArr[51] = 73;
                        bArr[52] = -83;
                        bArr[53] = -32;
                        bArr[54] = 50;
                        bArr[55] = 48;
                        bArr[56] = 54;
                        bArr[57] = 101;
                        bArr[58] = -40;
                        bArr[59] = -64;
                        bArr[60] = 87;
                        bArr[61] = 100;
                        bArr[62] = -13;
                        bArr[63] = -11;
                        bArr[64] = -8;
                        bArr[65] = -84;
                        bArr[66] = -45;
                        bArr[67] = -33;
                        bArr[68] = 90;
                        bArr[69] = -99;
                        bArr[70] = 92;
                        bArr[71] = -54;
                        bArr[72] = -60;
                        bArr[73] = -69;
                        bArr[74] = -77;
                        bArr[75] = -67;
                        bArr[76] = 109;
                        bArr[77] = 57;
                        bArr[78] = -39;
                        bArr[79] = -70;
                        bArr[80] = 58;
                        bArr[81] = -53;
                        bArr[82] = -94;
                        bArr[83] = -42;
                        bArr[84] = 48;
                        bArr[85] = 48;
                        bArr[86] = 48;
                        bArr[87] = 20;
                        bArr[88] = 0;
                        bArr[89] = 113;
                        bArr[90] = 69;
                        bArr[91] = -104;
                        bArr[92] = -119;
                        bArr[93] = 16;
                        bArr[94] = 3;
                        bArr[95] = 20;
                        bArr[96] = 84;
                        bArr[97] = 0;
                        bArr[98] = 49;
                        bArr[99] = 35;
                        bArr[100] = 84;
                        bArr[101] = -100;
                        bArr[102] = 88;
                        bArr[103] = 96;
                        bArr[104] = 1;
                        bArr[105] = -60;
                        bArr[106] = 37;
                        bArr[107] = 80;
                        bArr[108] = 12;
                        bArr[109] = 2;
                        bArr[110] = 44;
                        bArr[111] = 80;
                        bArr[112] = -102;
                        bArr[113] = 17;
                        bArr[114] = -119;
                        bArr[115] = -122;
                        bArr[116] = -103;
                        bArr[117] = -55;
                        bArr[118] = -92;
                        bArr[119] = 0;
                        bArr[120] = 97;
                        bArr[121] = -125;
                        bArr[122] = -43;
                        bArr[123] = 10;
                        bArr[124] = 64;
                        bArr[125] = -40;
                        bArr[126] = 32;
                        bArr[127] = 59;
                        bArr[128] = 1;
                        bArr[129] = 80;
                        bArr[130] = 75;
                        bArr[131] = 7;
                        bArr[132] = 8;
                        bArr[133] = -103;
                        bArr[134] = 23;
                        bArr[135] = 84;
                        bArr[136] = 10;
                        bArr[137] = 79;
                        bArr[138] = 0;
                        bArr[139] = 0;
                        bArr[140] = 0;
                        bArr[141] = -84;
                        bArr[142] = 0;
                        bArr[143] = 0;
                        bArr[144] = 0;
                        bArr[145] = 80;
                        bArr[146] = 75;
                        bArr[147] = 1;
                        bArr[148] = 2;
                        bArr[149] = 20;
                        bArr[150] = 0;
                        bArr[151] = 20;
                        bArr[152] = 0;
                        bArr[153] = 8;
                        bArr[154] = 8;
                        bArr[155] = 8;
                        bArr[156] = 0;
                        bArr[157] = 0;
                        bArr[158] = 0;
                        bArr[159] = 33;
                        bArr[160] = 0;
                        bArr[161] = -103;
                        bArr[162] = 23;
                        bArr[163] = 84;
                        bArr[164] = 10;
                        bArr[165] = 79;
                        bArr[166] = 0;
                        bArr[167] = 0;
                        bArr[168] = 0;
                        bArr[169] = -84;
                        bArr[170] = 0;
                        bArr[171] = 0;
                        bArr[172] = 0;
                        bArr[173] = 11;
                        bArr[174] = 0;
                        bArr[175] = 9;
                        bArr[176] = 0;
                        bArr[177] = 0;
                        bArr[178] = 0;
                        bArr[179] = 0;
                        bArr[180] = 0;
                        bArr[181] = 0;
                        bArr[182] = 0;
                        bArr[183] = 0;
                        bArr[184] = 0;
                        bArr[185] = 0;
                        bArr[186] = 0;
                        bArr[187] = 0;
                        bArr[188] = 0;
                        bArr[189] = 0;
                        bArr[190] = 0;
                        bArr[191] = 99;
                        bArr[192] = 108;
                        bArr[193] = 97;
                        bArr[194] = 115;
                        bArr[195] = 115;
                        bArr[196] = 101;
                        bArr[197] = 115;
                        bArr[198] = 46;
                        bArr[199] = 100;
                        bArr[200] = 101;
                        bArr[201] = 120;
                        bArr[202] = 85;
                        bArr[203] = 84;
                        bArr[204] = 5;
                        bArr[205] = 0;
                        bArr[206] = 1;
                        bArr[207] = 50;
                        bArr[208] = -1;
                        bArr[209] = -67;
                        bArr[210] = 11;
                        bArr[211] = 80;
                        bArr[212] = 75;
                        bArr[213] = 5;
                        bArr[214] = 6;
                        bArr[215] = 0;
                        bArr[216] = 0;
                        bArr[217] = 0;
                        bArr[218] = 0;
                        bArr[219] = 1;
                        bArr[220] = 0;
                        bArr[221] = 1;
                        bArr[222] = 0;
                        bArr[223] = 66;
                        bArr[224] = 0;
                        bArr[225] = 0;
                        bArr[226] = 0;
                        bArr[227] = -111;
                        bArr[228] = 0;
                        bArr[229] = 0;
                        bArr[230] = 0;
                        bArr[231] = 0;
                        bArr[232] = 0;
                        fileOutputStream.write(bArr);
                    } finally {
                        fileOutputStream.close();
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static String hnz() {
        int i = ((~2118043758) & 2118036532) | ((~2118036532) & 2118043758);
        int iUU = GZ.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int[] iArr = new int["\u0018O:,\u000b>j{N55\u0005PQ[Q".length()];
        Xr xr = new Xr("\u0018O:,\u000b>j{N55\u0005PQ[Q");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[i2 % C0495yd.UU.length] ^ (s + i2)));
            i2++;
        }
        return new String(iArr, 0, i2);
    }

    private static void kU(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i = (i & 1) + (i | 1)) {
                File file2 = fileArrListFiles[i];
                if (file2.isDirectory()) {
                    kU(file2);
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }

    public static byte[] nnz() {
        byte[] bArr = new byte[KK.UU() ^ ((1552997920 | 1256750168) & ((~1552997920) | (~1256750168)))];
        // fill-array-data instruction
        bArr[0] = -101;
        bArr[1] = 55;
        bArr[2] = 69;
        bArr[3] = -23;
        bArr[4] = -53;
        bArr[5] = -83;
        bArr[6] = 36;
        bArr[7] = 26;
        bArr[8] = -41;
        bArr[9] = 14;
        bArr[10] = 27;
        bArr[11] = -15;
        bArr[12] = -47;
        bArr[13] = 65;
        bArr[14] = -2;
        bArr[15] = -36;
        return bArr;
    }

    public static String[] znz() {
        int i = (1528663340 ^ 1895099523) ^ 736704019;
        int iUU = GZ.UU();
        return new String[]{ServiceConnectionC0361kT.gU("\u0002\u0005x\u0003xmyi", (short) (((~i) & iUU) | ((~iUU) & i)))};
    }
}
