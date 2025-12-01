package qe;

import android.os.Process;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.json.JSONException;

/* renamed from: qe.Qp, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0249Qp {
    public static Set<XZ> KU = null;
    public static byte[] PU = null;
    private static List<Class<?>> QU = null;
    public static int UU = 0;
    public static XZ[] VU = null;
    private static final Object XU = null;
    public static int bU = 0;
    public static Set<XZ> gU = null;
    public static Set<XZ> kU = null;
    public static int[] vU = null;
    public static final String[] xU = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v134, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v172, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v216, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v265, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v312, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v354, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v378, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v453, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v513, types: [int] */
    /* JADX WARN: Type inference failed for: r0v519, types: [int] */
    /* JADX WARN: Type inference failed for: r0v530, types: [int] */
    /* JADX WARN: Type inference failed for: r0v546, types: [int] */
    /* JADX WARN: Type inference failed for: r0v558, types: [int] */
    /* JADX WARN: Type inference failed for: r0v581, types: [int] */
    /* JADX WARN: Type inference failed for: r0v594, types: [int] */
    /* JADX WARN: Type inference failed for: r0v90, types: [java.lang.Throwable] */
    static {
        int i = (2040071861 | (-2040085389)) & ((~2040071861) | (~(-2040085389)));
        int iUU = Bf.UU();
        Object[] objArr = new Object[0];
        int iUU2 = Xe.UU() ^ (((~1383469189) & 1271933577) | ((~1271933577) & 1383469189));
        int iUU3 = Bf.UU();
        int i2 = ((~(-1351988758)) & 372835385) | ((~372835385) & (-1351988758));
        Method declaredMethod = Class.forName(C0470xS.bU("dY#Gg", (short) (((~i) & iUU) | ((~iUU) & i)))).getDeclaredMethod(XW.jU("\tQ\r", (short) (qd.UU() ^ iUU2), (short) (qd.UU() ^ (((~i2) & iUU3) | ((~iUU3) & i2)))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            HashSet hashSet = (HashSet) declaredMethod.invoke(null, objArr);
            int i3 = (1340824780 | 1340807025) & ((~1340824780) | (~1340807025));
            int iUU4 = C0333iU.UU();
            short s = (short) ((iUU4 | i3) & ((~iUU4) | (~i3)));
            int[] iArr = new int["=0{\u001e@".length()];
            Xr xr = new Xr("=0{\u001e@");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s | s2) & ((~s) | (~s2))));
                s2 = (s2 & 1) + (s2 | 1);
            }
            String str = new String(iArr, 0, s2);
            int i4 = 3075681 ^ 2120439541;
            int i5 = 1738345671 ^ (-1738355352);
            short sUU = (short) (C0478xe.UU() ^ ((i4 | (-2119025649)) & ((~i4) | (~(-2119025649)))));
            int iUU5 = C0478xe.UU();
            short s3 = (short) ((iUU5 | i5) & ((~iUU5) | (~i5)));
            int[] iArr2 = new int["m\u0015".length()];
            Xr xr2 = new Xr("m\u0015");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                int i6 = s4 * s3;
                iArr2[s4] = abstractC0283bUUU2.kj(iBj - (((~sUU) & i6) | ((~i6) & sUU)));
                int i7 = 1;
                while (i7 != 0) {
                    int i8 = s4 ^ i7;
                    i7 = (s4 & i7) << 1;
                    s4 = i8 == true ? 1 : 0;
                }
            }
            String str2 = new String(iArr2, 0, s4);
            try {
                Class<?> cls = Class.forName(str);
                Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
                field.setAccessible(true);
                field.set(null, hashSet);
            } catch (Throwable th) {
            }
            int i9 = 707684446 ^ 957125661;
            int i10 = ((~(-321040008)) & i9) | ((~i9) & (-321040008));
            int i11 = 733544814 ^ (-733546325);
            int iUU6 = KK.UU();
            short s5 = (short) (((~i10) & iUU6) | ((~iUU6) & i10));
            int iUU7 = KK.UU();
            short s6 = (short) ((iUU7 | i11) & ((~iUU7) | (~i11)));
            int[] iArr3 = new int["I>\b,L".length()];
            Xr xr3 = new Xr("I>\b,L");
            short s7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[s7] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - (s5 + s7)) - s6);
                s7 = (s7 & 1) + (s7 | 1);
            }
            Object[] objArr2 = new Object[0];
            int i12 = 1559424683 ^ 909221761;
            int i13 = ((~(-1791164581)) & i12) | ((~i12) & (-1791164581));
            int iUU8 = Bf.UU();
            Method declaredMethod2 = Class.forName(new String(iArr3, 0, s7)).getDeclaredMethod(QS.PU("\u000f?>", (short) ((iUU8 | i13) & ((~iUU8) | (~i13)))), new Class[0]);
            try {
                declaredMethod2.setAccessible(true);
                byte[] bArr = (byte[]) declaredMethod2.invoke(null, objArr2);
                int i14 = ((~1837893401) & 1837907645) | ((~1837907645) & 1837893401);
                int iUU9 = ZK.UU();
                short s8 = (short) ((iUU9 | i14) & ((~iUU9) | (~i14)));
                int[] iArr4 = new int["\u0019_yx\u0007".length()];
                Xr xr4 = new Xr("\u0019_yx\u0007");
                int i15 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj2 = abstractC0283bUUU4.bj(iHm4);
                    short s9 = C0495yd.UU[i15 % C0495yd.UU.length];
                    int i16 = s8 + s8;
                    int i17 = i15;
                    while (i17 != 0) {
                        int i18 = i16 ^ i17;
                        i17 = (i16 & i17) << 1;
                        i16 = i18;
                    }
                    iArr4[i15] = abstractC0283bUUU4.kj((s9 ^ i16) + iBj2);
                    i15 = (i15 & 1) + (i15 | 1);
                }
                String str3 = new String(iArr4, 0, i15);
                int i19 = ((~1441994542) & 2117279809) | ((~2117279809) & 1441994542);
                int i20 = (i19 | (-734013538)) & ((~i19) | (~(-734013538)));
                int i21 = 461113453 ^ 1262739430;
                int i22 = (i21 | (-1346367415)) & ((~i21) | (~(-1346367415)));
                int iUU10 = qd.UU();
                short s10 = (short) ((iUU10 | i20) & ((~iUU10) | (~i20)));
                int iUU11 = qd.UU();
                String strPU = LX.pU("[ ", s10, (short) ((iUU11 | i22) & ((~iUU11) | (~i22))));
                try {
                    Class<?> cls2 = Class.forName(str3);
                    Field field2 = 0 != 0 ? cls2.getField(strPU) : cls2.getDeclaredField(strPU);
                    field2.setAccessible(true);
                    field2.set(null, bArr);
                } catch (Throwable th2) {
                }
                int i23 = 400792154 ^ (-400815970);
                int iUU12 = qd.UU();
                Object[] objArr3 = new Object[0];
                int i24 = 2013316358 ^ 245571263;
                Method declaredMethod3 = Class.forName(C0470xS.UU("F;\u0005)I", (short) ((iUU12 | i23) & ((~iUU12) | (~i23))))).getDeclaredMethod(ServiceConnectionC0361kT.XU(")BC", (short) (C0333iU.UU() ^ (((~1990426746) & i24) | ((~i24) & 1990426746))), (short) (C0333iU.UU() ^ (2003491018 ^ 2003496935))), new Class[0]);
                try {
                    declaredMethod3.setAccessible(true);
                    XZ[] xzArr = (XZ[]) declaredMethod3.invoke(null, objArr3);
                    int i25 = (2062275959 | 2062273207) & ((~2062275959) | (~2062273207));
                    int i26 = ((~1662043475) & 1554076639) | ((~1554076639) & 1662043475);
                    int i27 = (i26 | 1068607716) & ((~i26) | (~1068607716));
                    short sUU2 = (short) (GZ.UU() ^ i25);
                    int iUU13 = GZ.UU();
                    short s11 = (short) ((iUU13 | i27) & ((~iUU13) | (~i27)));
                    int[] iArr5 = new int[":ycV\u0017".length()];
                    Xr xr5 = new Xr(":ycV\u0017");
                    short s12 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        int iBj3 = abstractC0283bUUU5.bj(iHm5);
                        int i28 = s12 * s11;
                        int i29 = ((~sUU2) & i28) | ((~i28) & sUU2);
                        while (iBj3 != 0) {
                            int i30 = i29 ^ iBj3;
                            iBj3 = (i29 & iBj3) << 1;
                            i29 = i30;
                        }
                        iArr5[s12] = abstractC0283bUUU5.kj(i29);
                        int i31 = 1;
                        while (i31 != 0) {
                            int i32 = s12 ^ i31;
                            i31 = (s12 & i31) << 1;
                            s12 = i32 == true ? 1 : 0;
                        }
                    }
                    String str4 = new String(iArr5, 0, s12);
                    int i33 = (1940955330 | 387547457) & ((~1940955330) | (~387547457));
                    short sUU3 = (short) (C0333iU.UU() ^ ((i33 | 1688797580) & ((~i33) | (~1688797580))));
                    int[] iArr6 = new int["i3".length()];
                    Xr xr6 = new Xr("i3");
                    short s13 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj4 = abstractC0283bUUU6.bj(iHm6);
                        short s14 = C0495yd.UU[s13 % C0495yd.UU.length];
                        int i34 = (sUU3 & s13) + (sUU3 | s13);
                        iArr6[s13] = abstractC0283bUUU6.kj(iBj4 - (((~i34) & s14) | ((~s14) & i34)));
                        s13 = (s13 & 1) + (s13 | 1);
                    }
                    String str5 = new String(iArr6, 0, s13);
                    try {
                        Class<?> cls3 = Class.forName(str4);
                        Field field3 = 0 != 0 ? cls3.getField(str5) : cls3.getDeclaredField(str5);
                        field3.setAccessible(true);
                        field3.set(null, xzArr);
                    } catch (Throwable th3) {
                    }
                    int i35 = (1608710530 | 1608679552) & ((~1608710530) | (~1608679552));
                    int iUU14 = GZ.UU();
                    Object[] objArr4 = new Object[0];
                    int i36 = (293006897 | (-292997870)) & ((~293006897) | (~(-292997870)));
                    int iUU15 = C0478xe.UU();
                    Method declaredMethod4 = Class.forName(ServiceConnectionC0361kT.gU("A4{\u001e<", (short) ((iUU14 | i35) & ((~iUU14) | (~i35))))).getDeclaredMethod(C0317gZ.KU("\u001487", (short) ((iUU15 | i36) & ((~iUU15) | (~i36)))), new Class[0]);
                    try {
                        declaredMethod4.setAccessible(true);
                        HashSet hashSet2 = (HashSet) declaredMethod4.invoke(null, objArr4);
                        int i37 = (386486028 | 1354447821) & ((~386486028) | (~1354447821));
                        String strQU = C0300eb.QU("\f\u0001Jn\u000f", (short) (C0478xe.UU() ^ (((~(-1202878167)) & i37) | ((~i37) & (-1202878167)))));
                        int i38 = 465853353 ^ 373916282;
                        int i39 = (i38 | (-227402074)) & ((~i38) | (~(-227402074)));
                        int i40 = 1881787506 ^ 2112978438;
                        int i41 = (i40 | (-232318560)) & ((~i40) | (~(-232318560)));
                        short sUU4 = (short) (Bf.UU() ^ i39);
                        int iUU16 = Bf.UU();
                        short s15 = (short) ((iUU16 | i41) & ((~iUU16) | (~i41)));
                        int[] iArr7 = new int["p]".length()];
                        Xr xr7 = new Xr("p]");
                        short s16 = 0;
                        while (xr7.zm()) {
                            int iHm7 = xr7.hm();
                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                            iArr7[s16] = abstractC0283bUUU7.kj(((sUU4 + s16) + abstractC0283bUUU7.bj(iHm7)) - s15);
                            s16 = (s16 & 1) + (s16 | 1);
                        }
                        String str6 = new String(iArr7, 0, s16);
                        try {
                            Class<?> cls4 = Class.forName(strQU);
                            Field field4 = 0 != 0 ? cls4.getField(str6) : cls4.getDeclaredField(str6);
                            field4.setAccessible(true);
                            field4.set(null, hashSet2);
                        } catch (Throwable th4) {
                        }
                        int i42 = (1290222481 | 1139019020) & ((~1290222481) | (~1139019020));
                        int i43 = ((~(-251866212)) & i42) | ((~i42) & (-251866212));
                        int iUU17 = C0478xe.UU();
                        short s17 = (short) ((iUU17 | i43) & ((~iUU17) | (~i43)));
                        int[] iArr8 = new int["ZO\u0019=]".length()];
                        Xr xr8 = new Xr("ZO\u0019=]");
                        int i44 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            int iBj5 = abstractC0283bUUU8.bj(iHm8);
                            short s18 = s17;
                            int i45 = s17;
                            while (i45 != 0) {
                                int i46 = s18 ^ i45;
                                i45 = (s18 & i45) << 1;
                                s18 = i46 == true ? 1 : 0;
                            }
                            int i47 = (s18 & s17) + (s18 | s17);
                            iArr8[i44] = abstractC0283bUUU8.kj(iBj5 - ((i47 & i44) + (i47 | i44)));
                            i44++;
                        }
                        Object[] objArr5 = new Object[0];
                        int i48 = 481383906 ^ 481373393;
                        int iUU18 = GZ.UU();
                        Method declaredMethod5 = Class.forName(new String(iArr8, 0, i44)).getDeclaredMethod(C0388nq.GU("<ts", (short) (((~i48) & iUU18) | ((~iUU18) & i48)), (short) (GZ.UU() ^ (436327778 ^ 436310433))), new Class[0]);
                        try {
                            declaredMethod5.setAccessible(true);
                            HashSet hashSet3 = (HashSet) declaredMethod5.invoke(null, objArr5);
                            int i49 = ((1893223656 | 158071108) & ((~1893223656) | (~158071108))) ^ 2041809900;
                            int iUU19 = C0333iU.UU();
                            String strBU = C0470xS.bU("pe/Ss", (short) (((~i49) & iUU19) | ((~iUU19) & i49)));
                            int i50 = ((~1150893803) & 1347976601) | ((~1347976601) & 1150893803);
                            int i51 = 457255763 ^ 457250251;
                            short sUU5 = (short) (GZ.UU() ^ ((i50 | 348201895) & ((~i50) | (~348201895))));
                            int iUU20 = GZ.UU();
                            short s19 = (short) ((iUU20 | i51) & ((~iUU20) | (~i51)));
                            int[] iArr9 = new int["\u0003f".length()];
                            Xr xr9 = new Xr("\u0003f");
                            short s20 = 0;
                            while (xr9.zm()) {
                                int iHm9 = xr9.hm();
                                AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                                int iBj6 = abstractC0283bUUU9.bj(iHm9);
                                short s21 = C0495yd.UU[s20 % C0495yd.UU.length];
                                short s22 = sUU5;
                                int i52 = sUU5;
                                while (i52 != 0) {
                                    int i53 = s22 ^ i52;
                                    i52 = (s22 & i52) << 1;
                                    s22 = i53 == true ? 1 : 0;
                                }
                                int i54 = s20 * s19;
                                iArr9[s20] = abstractC0283bUUU9.kj((s21 ^ ((s22 & i54) + (s22 | i54))) + iBj6);
                                s20 = (s20 & 1) + (s20 | 1);
                            }
                            String str7 = new String(iArr9, 0, s20);
                            try {
                                Class<?> cls5 = Class.forName(strBU);
                                Field field5 = 0 != 0 ? cls5.getField(str7) : cls5.getDeclaredField(str7);
                                field5.setAccessible(true);
                                field5.set(null, hashSet3);
                            } catch (Throwable th5) {
                            }
                            Class<?> cls6 = Class.forName(uq.vU("C6} >", (short) (Bf.UU() ^ ((930645630 ^ 1678522078) ^ (-1400169984)))));
                            Class<?>[] clsArr = new Class[0];
                            Object[] objArr6 = new Object[0];
                            int i55 = (643338247 | 2049324218) & ((~643338247) | (~2049324218));
                            int i56 = ((~1551810052) & i55) | ((~i55) & 1551810052);
                            int i57 = (106346456 | 106353771) & ((~106346456) | (~106353771));
                            short sUU6 = (short) (GZ.UU() ^ i56);
                            int iUU21 = GZ.UU();
                            short s23 = (short) ((iUU21 | i57) & ((~iUU21) | (~i57)));
                            int[] iArr10 = new int[".xD".length()];
                            Xr xr10 = new Xr(".xD");
                            short s24 = 0;
                            while (xr10.zm()) {
                                int iHm10 = xr10.hm();
                                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                                int iBj7 = abstractC0283bUUU10.bj(iHm10);
                                int i58 = s24 * s23;
                                iArr10[s24] = abstractC0283bUUU10.kj(iBj7 - ((i58 | sUU6) & ((~i58) | (~sUU6))));
                                s24 = (s24 & 1) + (s24 | 1);
                            }
                            Method declaredMethod6 = cls6.getDeclaredMethod(new String(iArr10, 0, s24), clsArr);
                            try {
                                declaredMethod6.setAccessible(true);
                                int iIntValue = ((Integer) declaredMethod6.invoke(null, objArr6)).intValue();
                                int i59 = ((~(-2053750901)) & 2053761394) | ((~2053761394) & (-2053750901));
                                int i60 = ((~1558907009) & 1852881785) | ((~1852881785) & 1558907009);
                                int i61 = (i60 | (-849069347)) & ((~i60) | (~(-849069347)));
                                int iUU22 = C0478xe.UU();
                                short s25 = (short) (((~i59) & iUU22) | ((~iUU22) & i59));
                                int iUU23 = C0478xe.UU();
                                short s26 = (short) ((iUU23 | i61) & ((~iUU23) | (~i61)));
                                int[] iArr11 = new int["TI\u00137W".length()];
                                Xr xr11 = new Xr("TI\u00137W");
                                short s27 = 0;
                                while (xr11.zm()) {
                                    int iHm11 = xr11.hm();
                                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                                    iArr11[s27] = abstractC0283bUUU11.kj((abstractC0283bUUU11.bj(iHm11) - (s25 + s27)) - s26);
                                    s27 = (s27 & 1) + (s27 | 1);
                                }
                                String str8 = new String(iArr11, 0, s27);
                                String strPU2 = QS.PU("\u0010\u000f", (short) (Xe.UU() ^ (((1636149380 | 1263182311) & ((~1636149380) | (~1263182311))) ^ (-718240699))));
                                Integer numValueOf = Integer.valueOf(iIntValue);
                                try {
                                    Class<?> cls7 = Class.forName(str8);
                                    Field field6 = 0 != 0 ? cls7.getField(strPU2) : cls7.getDeclaredField(strPU2);
                                    field6.setAccessible(true);
                                    field6.set(null, numValueOf);
                                } catch (Throwable th6) {
                                }
                                int i62 = (1609282267 ^ 618886604) ^ (-2064173573);
                                int iUU24 = qd.UU();
                                Class<?> cls8 = Class.forName(Lq.xU("\u001a=:v\t", (short) (((~i62) & iUU24) | ((~iUU24) & i62))));
                                Class<?>[] clsArr2 = new Class[0];
                                Object[] objArr7 = new Object[0];
                                int i63 = ((~(-2071014823)) & 2071025554) | ((~2071025554) & (-2071014823));
                                int i64 = (1612713405 | 733489193) & ((~1612713405) | (~733489193));
                                int i65 = ((~(-1268255228)) & i64) | ((~i64) & (-1268255228));
                                int iUU25 = KK.UU();
                                short s28 = (short) ((iUU25 | i63) & ((~iUU25) | (~i63)));
                                int iUU26 = KK.UU();
                                short s29 = (short) (((~i65) & iUU26) | ((~iUU26) & i65));
                                int[] iArr12 = new int["b\u0003\b".length()];
                                Xr xr12 = new Xr("b\u0003\b");
                                int i66 = 0;
                                while (xr12.zm()) {
                                    int iHm12 = xr12.hm();
                                    AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                                    int iBj8 = abstractC0283bUUU12.bj(iHm12);
                                    short s30 = C0495yd.UU[i66 % C0495yd.UU.length];
                                    int i67 = (i66 * s29) + s28;
                                    iArr12[i66] = abstractC0283bUUU12.kj(iBj8 - (((~i67) & s30) | ((~s30) & i67)));
                                    i66++;
                                }
                                Method declaredMethod7 = cls8.getDeclaredMethod(new String(iArr12, 0, i66), clsArr2);
                                try {
                                    declaredMethod7.setAccessible(true);
                                    int[] iArr13 = (int[]) declaredMethod7.invoke(null, objArr7);
                                    int i68 = ((~87035887) & 368869378) | ((~368869378) & 87035887);
                                    String strUU = C0470xS.UU("/$m\u00122", (short) (C0478xe.UU() ^ (((~(-281859695)) & i68) | ((~i68) & (-281859695)))));
                                    int i69 = ((~(-896395477)) & 896395706) | ((~896395706) & (-896395477));
                                    int i70 = 1436260969 ^ (-1436260388);
                                    int iUU27 = Bf.UU();
                                    short s31 = (short) (((~i69) & iUU27) | ((~iUU27) & i69));
                                    int iUU28 = Bf.UU();
                                    String strXU = ServiceConnectionC0361kT.XU("T4", s31, (short) (((~i70) & iUU28) | ((~iUU28) & i70)));
                                    try {
                                        Class<?> cls9 = Class.forName(strUU);
                                        Field field7 = 0 != 0 ? cls9.getField(strXU) : cls9.getDeclaredField(strXU);
                                        field7.setAccessible(true);
                                        field7.set(null, iArr13);
                                    } catch (Throwable th7) {
                                    }
                                    int i71 = ((~981976575) & 1877668175) | ((~1877668175) & 981976575);
                                    short sUU7 = (short) (Bf.UU() ^ ((i71 | (-1433227431)) & ((~i71) | (~(-1433227431)))));
                                    short sUU8 = (short) (Bf.UU() ^ (1941915796 ^ (-1941906993)));
                                    int[] iArr14 = new int["H\u001epm\u0016".length()];
                                    Xr xr13 = new Xr("H\u001epm\u0016");
                                    int i72 = 0;
                                    while (xr13.zm()) {
                                        int iHm13 = xr13.hm();
                                        AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                                        int iBj9 = abstractC0283bUUU13.bj(iHm13);
                                        int i73 = (i72 * sUU8) ^ sUU7;
                                        iArr14[i72] = abstractC0283bUUU13.kj((i73 & iBj9) + (i73 | iBj9));
                                        i72++;
                                    }
                                    Class<?> cls10 = Class.forName(new String(iArr14, 0, i72));
                                    Class<?>[] clsArr3 = new Class[0];
                                    Object[] objArr8 = new Object[0];
                                    int i74 = 1715902774 ^ (-1715922598);
                                    int iUU29 = C0478xe.UU();
                                    short s32 = (short) (((~i74) & iUU29) | ((~iUU29) & i74));
                                    int[] iArr15 = new int["n<\u000e".length()];
                                    Xr xr14 = new Xr("n<\u000e");
                                    int i75 = 0;
                                    while (xr14.zm()) {
                                        int iHm14 = xr14.hm();
                                        AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                                        int iBj10 = abstractC0283bUUU14.bj(iHm14);
                                        short s33 = C0495yd.UU[i75 % C0495yd.UU.length];
                                        short s34 = s32;
                                        int i76 = i75;
                                        while (i76 != 0) {
                                            int i77 = s34 ^ i76;
                                            i76 = (s34 & i76) << 1;
                                            s34 = i77 == true ? 1 : 0;
                                        }
                                        iArr15[i75] = abstractC0283bUUU14.kj(iBj10 - ((s33 | s34) & ((~s33) | (~s34))));
                                        i75 = (i75 & 1) + (i75 | 1);
                                    }
                                    Method declaredMethod8 = cls10.getDeclaredMethod(new String(iArr15, 0, i75), clsArr3);
                                    try {
                                        declaredMethod8.setAccessible(true);
                                        int iIntValue2 = ((Integer) declaredMethod8.invoke(null, objArr8)).intValue();
                                        String strGU = ServiceConnectionC0361kT.gU("_R\u001a<Z", (short) (qd.UU() ^ ((887283296 | (-887270149)) & ((~887283296) | (~(-887270149))))));
                                        int i78 = (1840975273 | 32269517) & ((~1840975273) | (~32269517));
                                        int i79 = (i78 | (-1817660064)) & ((~i78) | (~(-1817660064)));
                                        int iUU30 = KK.UU();
                                        short s35 = (short) ((iUU30 | i79) & ((~iUU30) | (~i79)));
                                        int[] iArr16 = new int["\r~".length()];
                                        Xr xr15 = new Xr("\r~");
                                        short s36 = 0;
                                        while (xr15.zm()) {
                                            int iHm15 = xr15.hm();
                                            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                                            int iBj11 = abstractC0283bUUU15.bj(iHm15);
                                            short s37 = s35;
                                            int i80 = s35;
                                            while (i80 != 0) {
                                                int i81 = s37 ^ i80;
                                                i80 = (s37 & i80) << 1;
                                                s37 = i81 == true ? 1 : 0;
                                            }
                                            int i82 = s37 + s36;
                                            iArr16[s36] = abstractC0283bUUU15.kj((i82 & iBj11) + (i82 | iBj11));
                                            int i83 = 1;
                                            while (i83 != 0) {
                                                int i84 = s36 ^ i83;
                                                i83 = (s36 & i83) << 1;
                                                s36 = i84 == true ? 1 : 0;
                                            }
                                        }
                                        String str9 = new String(iArr16, 0, s36);
                                        Integer numValueOf2 = Integer.valueOf(iIntValue2);
                                        try {
                                            Class<?> cls11 = Class.forName(strGU);
                                            Field field8 = 0 != 0 ? cls11.getField(str9) : cls11.getDeclaredField(str9);
                                            field8.setAccessible(true);
                                            field8.set(null, numValueOf2);
                                        } catch (Throwable th8) {
                                        }
                                        Object obj = new Object();
                                        int i85 = ((~1477090530) & 1477086419) | ((~1477086419) & 1477090530);
                                        int iUU31 = C0333iU.UU();
                                        short s38 = (short) (((~i85) & iUU31) | ((~iUU31) & i85));
                                        int[] iArr17 = new int["D9~#G".length()];
                                        Xr xr16 = new Xr("D9~#G");
                                        int i86 = 0;
                                        while (xr16.zm()) {
                                            int iHm16 = xr16.hm();
                                            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                                            int iBj12 = abstractC0283bUUU16.bj(iHm16);
                                            int i87 = (s38 | i86) & ((~s38) | (~i86));
                                            iArr17[i86] = abstractC0283bUUU16.kj((i87 & iBj12) + (i87 | iBj12));
                                            i86++;
                                        }
                                        String str10 = new String(iArr17, 0, i86);
                                        int i88 = (1831287795 ^ 230189233) ^ (-1621045205);
                                        int i89 = ((~269401381) & 1898399477) | ((~1898399477) & 269401381);
                                        int i90 = ((~(-1630138393)) & i89) | ((~i89) & (-1630138393));
                                        int iUU32 = qd.UU();
                                        short s39 = (short) (((~i88) & iUU32) | ((~iUU32) & i88));
                                        int iUU33 = qd.UU();
                                        String strUU2 = C0290cX.uU(",(", s39, (short) (((~i90) & iUU33) | ((~iUU33) & i90)));
                                        try {
                                            Class<?> cls12 = Class.forName(str10);
                                            Field field9 = 0 != 0 ? cls12.getField(strUU2) : cls12.getDeclaredField(strUU2);
                                            field9.setAccessible(true);
                                            field9.set(null, obj);
                                        } catch (Throwable th9) {
                                        }
                                        int i91 = ((1834360504 | 515716192) & ((~1834360504) | (~515716192))) ^ (-1944782332);
                                        int iUU34 = C0478xe.UU();
                                        short s40 = (short) (((~i91) & iUU34) | ((~iUU34) & i91));
                                        int[] iArr18 = new int["\u007f}|\u0011\u0010".length()];
                                        Xr xr17 = new Xr("\u007f}|\u0011\u0010");
                                        int i92 = 0;
                                        while (xr17.zm()) {
                                            int iHm17 = xr17.hm();
                                            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                                            int iBj13 = abstractC0283bUUU17.bj(iHm17);
                                            short s41 = s40;
                                            int i93 = s40;
                                            while (i93 != 0) {
                                                int i94 = s41 ^ i93;
                                                i93 = (s41 & i93) << 1;
                                                s41 = i94 == true ? 1 : 0;
                                            }
                                            int i95 = (s41 & s40) + (s41 | s40);
                                            int i96 = i92;
                                            while (i96 != 0) {
                                                int i97 = i95 ^ i96;
                                                i96 = (i95 & i96) << 1;
                                                i95 = i97;
                                            }
                                            iArr18[i92] = abstractC0283bUUU17.kj(iBj13 - i95);
                                            i92 = (i92 & 1) + (i92 | 1);
                                        }
                                        String str11 = new String(iArr18, 0, i92);
                                        int i98 = ((~659322775) & 958910121) | ((~958910121) & 659322775);
                                        int i99 = ((~510379722) & i98) | ((~i98) & 510379722);
                                        int i100 = ((~825150255) & 825143298) | ((~825143298) & 825150255);
                                        int iUU35 = GZ.UU();
                                        String strGU2 = C0388nq.GU("s\u0001w6rz3qsrr", (short) (((~i99) & iUU35) | ((~iUU35) & i99)), (short) (GZ.UU() ^ i100));
                                        int i101 = 1465305464 ^ (-1465299610);
                                        int iUU36 = qd.UU();
                                        String strBU2 = C0470xS.bU("\u001f,$ \u001e", (short) ((iUU36 | i101) & ((~iUU36) | (~i101))));
                                        int i102 = 749277468 ^ 1004888523;
                                        int i103 = ((~(-390878307)) & i102) | ((~i102) & (-390878307));
                                        int i104 = ((2078302499 | 1526695012) & ((~2078302499) | (~1526695012))) ^ (-555722314);
                                        int iUU37 = qd.UU();
                                        short s42 = (short) ((iUU37 | i103) & ((~iUU37) | (~i103)));
                                        int iUU38 = qd.UU();
                                        int i105 = 1852964516 ^ 2146429310;
                                        String[] strArr = {strBU2, XW.jU("k\\cep\u0007\u0015[", s42, (short) ((iUU38 | i104) & ((~iUU38) | (~i104)))), uq.vU("Z_V]e", (short) (C0333iU.UU() ^ ((i105 | 295571623) & ((~i105) | (~295571623))))), str11, strGU2};
                                        int i106 = (((~1136553522) & 1936045208) | ((~1936045208) & 1136553522)) ^ (-819722927);
                                        int i107 = (1413455987 ^ 122517872) ^ (-1400038478);
                                        int iUU39 = KK.UU();
                                        short s43 = (short) (((~i106) & iUU39) | ((~iUU39) & i106));
                                        int iUU40 = KK.UU();
                                        String strQU2 = LK.qU("\u0002jJ-m", s43, (short) ((iUU40 | i107) & ((~iUU40) | (~i107))));
                                        int i108 = ((~2071492466) & 644259692) | ((~644259692) & 2071492466);
                                        int i109 = ((~1562281759) & i108) | ((~i108) & 1562281759);
                                        int i110 = 1610231604 ^ 256457269;
                                        int i111 = (i110 | 1353924883) & ((~i110) | (~1353924883));
                                        int iUU41 = GZ.UU();
                                        short s44 = (short) (((~i109) & iUU41) | ((~iUU41) & i109));
                                        int iUU42 = GZ.UU();
                                        short s45 = (short) (((~i111) & iUU42) | ((~iUU42) & i111));
                                        int[] iArr19 = new int["dB".length()];
                                        Xr xr18 = new Xr("dB");
                                        int i112 = 0;
                                        while (xr18.zm()) {
                                            int iHm18 = xr18.hm();
                                            AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                                            iArr19[i112] = abstractC0283bUUU18.kj((abstractC0283bUUU18.bj(iHm18) - ((s44 & i112) + (s44 | i112))) - s45);
                                            i112++;
                                        }
                                        String str12 = new String(iArr19, 0, i112);
                                        try {
                                            Class<?> cls13 = Class.forName(strQU2);
                                            Field field10 = 0 != 0 ? cls13.getField(str12) : cls13.getDeclaredField(str12);
                                            field10.setAccessible(true);
                                            field10.set(null, strArr);
                                        } catch (Throwable th10) {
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
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
                    }
                } catch (InvocationTargetException e6) {
                    throw e6.getCause();
                }
            } catch (InvocationTargetException e7) {
                throw e7.getCause();
            }
        } catch (InvocationTargetException e8) {
            throw e8.getCause();
        }
    }

    public static HashSet Azz() {
        HashSet hashSet = new HashSet();
        byte[] bArr = new byte[qd.UU() ^ 609673181];
        // fill-array-data instruction
        bArr[0] = -65;
        bArr[1] = 68;
        bArr[2] = 97;
        bArr[3] = 2;
        bArr[4] = 10;
        bArr[5] = -110;
        bArr[6] = -62;
        bArr[7] = -39;
        bArr[8] = -75;
        bArr[9] = -8;
        bArr[10] = 118;
        bArr[11] = -102;
        bArr[12] = -72;
        bArr[13] = -45;
        bArr[14] = -61;
        bArr[15] = 85;
        bArr[16] = 126;
        bArr[17] = 125;
        bArr[18] = -19;
        bArr[19] = 9;
        bArr[20] = -8;
        bArr[21] = -96;
        bArr[22] = -89;
        bArr[23] = 79;
        bArr[24] = 67;
        bArr[25] = -80;
        bArr[26] = 90;
        bArr[27] = -72;
        bArr[28] = 16;
        bArr[29] = -102;
        bArr[30] = 78;
        bArr[31] = 41;
        hashSet.add(new XZ(bArr));
        byte[] bArr2 = new byte[((~1746873630) & 1746873662) | ((~1746873662) & 1746873630)];
        // fill-array-data instruction
        bArr2[0] = -51;
        bArr2[1] = -104;
        bArr2[2] = 80;
        bArr2[3] = -100;
        bArr2[4] = 126;
        bArr2[5] = 6;
        bArr2[6] = -23;
        bArr2[7] = 99;
        bArr2[8] = -116;
        bArr2[9] = 47;
        bArr2[10] = 15;
        bArr2[11] = -123;
        bArr2[12] = 101;
        bArr2[13] = 123;
        bArr2[14] = 114;
        bArr2[15] = -34;
        bArr2[16] = 89;
        bArr2[17] = -19;
        bArr2[18] = 56;
        bArr2[19] = 15;
        bArr2[20] = 82;
        bArr2[21] = -102;
        bArr2[22] = 20;
        bArr2[23] = -101;
        bArr2[24] = -76;
        bArr2[25] = 96;
        bArr2[26] = 126;
        bArr2[27] = 2;
        bArr2[28] = -98;
        bArr2[29] = -88;
        bArr2[30] = -61;
        bArr2[31] = -1;
        hashSet.add(new XZ(bArr2));
        byte[] bArr3 = new byte[1963759704 ^ 1963759736];
        // fill-array-data instruction
        bArr3[0] = -80;
        bArr3[1] = -119;
        bArr3[2] = 80;
        bArr3[3] = 120;
        bArr3[4] = -20;
        bArr3[5] = -25;
        bArr3[6] = -23;
        bArr3[7] = 96;
        bArr3[8] = 101;
        bArr3[9] = 3;
        bArr3[10] = -88;
        bArr3[11] = 32;
        bArr3[12] = -64;
        bArr3[13] = -33;
        bArr3[14] = 85;
        bArr3[15] = -77;
        bArr3[16] = 88;
        bArr3[17] = -128;
        bArr3[18] = 64;
        bArr3[19] = -40;
        bArr3[20] = -126;
        bArr3[21] = 101;
        bArr3[22] = 85;
        bArr3[23] = -45;
        bArr3[24] = 83;
        bArr3[25] = 99;
        bArr3[26] = 46;
        bArr3[27] = 51;
        bArr3[28] = 78;
        bArr3[29] = 53;
        bArr3[30] = -94;
        bArr3[31] = 39;
        hashSet.add(new XZ(bArr3));
        byte[] bArr4 = new byte[GZ.UU() ^ 768039499];
        // fill-array-data instruction
        bArr4[0] = -50;
        bArr4[1] = 116;
        bArr4[2] = 80;
        bArr4[3] = 81;
        bArr4[4] = 114;
        bArr4[5] = 96;
        bArr4[6] = -118;
        bArr4[7] = -27;
        bArr4[8] = 111;
        bArr4[9] = -81;
        bArr4[10] = 85;
        bArr4[11] = 86;
        bArr4[12] = 104;
        bArr4[13] = 41;
        bArr4[14] = -80;
        bArr4[15] = 126;
        bArr4[16] = -90;
        bArr4[17] = -96;
        bArr4[18] = 118;
        bArr4[19] = -83;
        bArr4[20] = -69;
        bArr4[21] = -71;
        bArr4[22] = -78;
        bArr4[23] = 9;
        bArr4[24] = 126;
        bArr4[25] = 61;
        bArr4[26] = 50;
        bArr4[27] = 10;
        bArr4[28] = 123;
        bArr4[29] = -46;
        bArr4[30] = -107;
        bArr4[31] = -58;
        hashSet.add(new XZ(bArr4));
        int iUU = C0478xe.UU();
        byte[] bArr5 = new byte[((~239396583) & iUU) | ((~iUU) & 239396583)];
        // fill-array-data instruction
        bArr5[0] = -57;
        bArr5[1] = -63;
        bArr5[2] = 84;
        bArr5[3] = 62;
        bArr5[4] = 69;
        bArr5[5] = -124;
        bArr5[6] = -95;
        bArr5[7] = -63;
        bArr5[8] = 57;
        bArr5[9] = 77;
        bArr5[10] = 7;
        bArr5[11] = 28;
        bArr5[12] = -90;
        bArr5[13] = 79;
        bArr5[14] = 10;
        bArr5[15] = 33;
        bArr5[16] = -60;
        bArr5[17] = -126;
        bArr5[18] = -41;
        bArr5[19] = 7;
        bArr5[20] = 123;
        bArr5[21] = -46;
        bArr5[22] = 31;
        bArr5[23] = 2;
        bArr5[24] = -21;
        bArr5[25] = 120;
        bArr5[26] = -63;
        bArr5[27] = 39;
        bArr5[28] = 27;
        bArr5[29] = -28;
        bArr5[30] = -93;
        bArr5[31] = 126;
        hashSet.add(new XZ(bArr5));
        int iUU2 = KK.UU();
        byte[] bArr6 = new byte[(iUU2 | 377004616) & ((~iUU2) | (~377004616))];
        // fill-array-data instruction
        bArr6[0] = -6;
        bArr6[1] = 91;
        bArr6[2] = 95;
        bArr6[3] = 92;
        bArr6[4] = 111;
        bArr6[5] = -14;
        bArr6[6] = 78;
        bArr6[7] = -33;
        bArr6[8] = 24;
        bArr6[9] = -106;
        bArr6[10] = -48;
        bArr6[11] = 12;
        bArr6[12] = -33;
        bArr6[13] = -86;
        bArr6[14] = 58;
        bArr6[15] = -125;
        bArr6[16] = -41;
        bArr6[17] = -114;
        bArr6[18] = -97;
        bArr6[19] = -11;
        bArr6[20] = -34;
        bArr6[21] = -108;
        bArr6[22] = -109;
        bArr6[23] = -95;
        bArr6[24] = -110;
        bArr6[25] = -70;
        bArr6[26] = -75;
        bArr6[27] = -36;
        bArr6[28] = -87;
        bArr6[29] = 80;
        bArr6[30] = 89;
        bArr6[31] = -92;
        hashSet.add(new XZ(bArr6));
        int iUU3 = qd.UU();
        byte[] bArr7 = new byte[(iUU3 | 609673181) & ((~iUU3) | (~609673181))];
        // fill-array-data instruction
        bArr7[0] = 71;
        bArr7[1] = -70;
        bArr7[2] = 1;
        bArr7[3] = 31;
        bArr7[4] = -37;
        bArr7[5] = -84;
        bArr7[6] = -29;
        bArr7[7] = 47;
        bArr7[8] = 35;
        bArr7[9] = 52;
        bArr7[10] = -121;
        bArr7[11] = -77;
        bArr7[12] = 110;
        bArr7[13] = 8;
        bArr7[14] = 37;
        bArr7[15] = -36;
        bArr7[16] = 58;
        bArr7[17] = 72;
        bArr7[18] = -95;
        bArr7[19] = -126;
        bArr7[20] = 20;
        bArr7[21] = 9;
        bArr7[22] = 37;
        bArr7[23] = -25;
        bArr7[24] = 47;
        bArr7[25] = 99;
        bArr7[26] = -36;
        bArr7[27] = -124;
        bArr7[28] = 26;
        bArr7[29] = 26;
        bArr7[30] = -116;
        bArr7[31] = 23;
        hashSet.add(new XZ(bArr7));
        int iUU4 = C0478xe.UU();
        int i = ((~1150807741) & 1255344218) | ((~1255344218) & 1150807741);
        byte[] bArr8 = new byte[((~i) & iUU4) | ((~iUU4) & i)];
        // fill-array-data instruction
        bArr8[0] = -54;
        bArr8[1] = 114;
        bArr8[2] = 5;
        bArr8[3] = 0;
        bArr8[4] = 123;
        bArr8[5] = 65;
        bArr8[6] = 91;
        bArr8[7] = 39;
        bArr8[8] = 115;
        bArr8[9] = 49;
        bArr8[10] = -9;
        bArr8[11] = -19;
        bArr8[12] = 91;
        bArr8[13] = -122;
        bArr8[14] = -36;
        bArr8[15] = -62;
        bArr8[16] = -114;
        bArr8[17] = 67;
        bArr8[18] = -68;
        bArr8[19] = 24;
        bArr8[20] = -115;
        bArr8[21] = -72;
        bArr8[22] = -90;
        bArr8[23] = -95;
        bArr8[24] = 50;
        bArr8[25] = 21;
        bArr8[26] = 84;
        bArr8[27] = -93;
        bArr8[28] = 110;
        bArr8[29] = 63;
        bArr8[30] = -48;
        bArr8[31] = 91;
        hashSet.add(new XZ(bArr8));
        int i2 = 1523829557 ^ 1670284937;
        byte[] bArr9 = new byte[(i2 | 962416028) & ((~i2) | (~962416028))];
        // fill-array-data instruction
        bArr9[0] = 53;
        bArr9[1] = -110;
        bArr9[2] = 30;
        bArr9[3] = -61;
        bArr9[4] = -104;
        bArr9[5] = 123;
        bArr9[6] = -66;
        bArr9[7] = -121;
        bArr9[8] = 60;
        bArr9[9] = -44;
        bArr9[10] = 97;
        bArr9[11] = 14;
        bArr9[12] = 73;
        bArr9[13] = -28;
        bArr9[14] = -119;
        bArr9[15] = 37;
        bArr9[16] = -9;
        bArr9[17] = 6;
        bArr9[18] = 11;
        bArr9[19] = 95;
        bArr9[20] = 109;
        bArr9[21] = -80;
        bArr9[22] = 82;
        bArr9[23] = -120;
        bArr9[24] = 5;
        bArr9[25] = 3;
        bArr9[26] = -98;
        bArr9[27] = -91;
        bArr9[28] = 38;
        bArr9[29] = 52;
        bArr9[30] = -28;
        bArr9[31] = 111;
        hashSet.add(new XZ(bArr9));
        int iUU5 = C0333iU.UU();
        byte[] bArr10 = new byte[(iUU5 | (-953468980)) & ((~iUU5) | (~(-953468980)))];
        // fill-array-data instruction
        bArr10[0] = 42;
        bArr10[1] = -4;
        bArr10[2] = 23;
        bArr10[3] = 93;
        bArr10[4] = 22;
        bArr10[5] = -3;
        bArr10[6] = -127;
        bArr10[7] = 115;
        bArr10[8] = -71;
        bArr10[9] = -88;
        bArr10[10] = 91;
        bArr10[11] = -82;
        bArr10[12] = 2;
        bArr10[13] = 27;
        bArr10[14] = 18;
        bArr10[15] = -115;
        bArr10[16] = -108;
        bArr10[17] = 112;
        bArr10[18] = 122;
        bArr10[19] = 31;
        bArr10[20] = -69;
        bArr10[21] = 3;
        bArr10[22] = 57;
        bArr10[23] = 22;
        bArr10[24] = 16;
        bArr10[25] = 28;
        bArr10[26] = 124;
        bArr10[27] = -81;
        bArr10[28] = -45;
        bArr10[29] = -77;
        bArr10[30] = -54;
        bArr10[31] = -115;
        hashSet.add(new XZ(bArr10));
        byte[] bArr11 = new byte[(574661309 | 574661277) & ((~574661309) | (~574661277))];
        // fill-array-data instruction
        bArr11[0] = -99;
        bArr11[1] = 13;
        bArr11[2] = 124;
        bArr11[3] = -116;
        bArr11[4] = -77;
        bArr11[5] = -39;
        bArr11[6] = 73;
        bArr11[7] = -11;
        bArr11[8] = 105;
        bArr11[9] = 40;
        bArr11[10] = -110;
        bArr11[11] = 81;
        bArr11[12] = 9;
        bArr11[13] = -55;
        bArr11[14] = -22;
        bArr11[15] = 59;
        bArr11[16] = -75;
        bArr11[17] = -84;
        bArr11[18] = 10;
        bArr11[19] = -23;
        bArr11[20] = -84;
        bArr11[21] = 4;
        bArr11[22] = 41;
        bArr11[23] = -86;
        bArr11[24] = 64;
        bArr11[25] = -40;
        bArr11[26] = -124;
        bArr11[27] = -126;
        bArr11[28] = -80;
        bArr11[29] = -47;
        bArr11[30] = 12;
        bArr11[31] = 45;
        hashSet.add(new XZ(bArr11));
        byte[] bArr12 = new byte[C0333iU.UU() ^ (-953468980)];
        // fill-array-data instruction
        bArr12[0] = -92;
        bArr12[1] = -28;
        bArr12[2] = -102;
        bArr12[3] = -41;
        bArr12[4] = 52;
        bArr12[5] = -28;
        bArr12[6] = 60;
        bArr12[7] = -93;
        bArr12[8] = -13;
        bArr12[9] = 1;
        bArr12[10] = -39;
        bArr12[11] = 123;
        bArr12[12] = 83;
        bArr12[13] = -80;
        bArr12[14] = 93;
        bArr12[15] = -39;
        bArr12[16] = 113;
        bArr12[17] = -3;
        bArr12[18] = -13;
        bArr12[19] = -70;
        bArr12[20] = -99;
        bArr12[21] = -83;
        bArr12[22] = -34;
        bArr12[23] = 35;
        bArr12[24] = -70;
        bArr12[25] = 119;
        bArr12[26] = 23;
        bArr12[27] = -84;
        bArr12[28] = -59;
        bArr12[29] = 78;
        bArr12[30] = -60;
        bArr12[31] = 14;
        hashSet.add(new XZ(bArr12));
        byte[] bArr13 = new byte[(1744816313 | 1744816281) & ((~1744816313) | (~1744816281))];
        // fill-array-data instruction
        bArr13[0] = 76;
        bArr13[1] = 60;
        bArr13[2] = 82;
        bArr13[3] = -65;
        bArr13[4] = -103;
        bArr13[5] = -39;
        bArr13[6] = 93;
        bArr13[7] = 20;
        bArr13[8] = -8;
        bArr13[9] = 10;
        bArr13[10] = -9;
        bArr13[11] = -21;
        bArr13[12] = -1;
        bArr13[13] = 0;
        bArr13[14] = -21;
        bArr13[15] = 98;
        bArr13[16] = -121;
        bArr13[17] = 45;
        bArr13[18] = -113;
        bArr13[19] = 104;
        bArr13[20] = 18;
        bArr13[21] = 76;
        bArr13[22] = -36;
        bArr13[23] = -51;
        bArr13[24] = -84;
        bArr13[25] = 65;
        bArr13[26] = 37;
        bArr13[27] = 44;
        bArr13[28] = 0;
        bArr13[29] = -29;
        bArr13[30] = 12;
        bArr13[31] = 98;
        hashSet.add(new XZ(bArr13));
        int i3 = ((~1551734841) & 1906751911) | ((~1906751911) & 1551734841);
        byte[] bArr14 = new byte[((~769335742) & i3) | ((~i3) & 769335742)];
        // fill-array-data instruction
        bArr14[0] = -107;
        bArr14[1] = 89;
        bArr14[2] = -33;
        bArr14[3] = 80;
        bArr14[4] = -113;
        bArr14[5] = 94;
        bArr14[6] = -111;
        bArr14[7] = 95;
        bArr14[8] = -104;
        bArr14[9] = 118;
        bArr14[10] = 55;
        bArr14[11] = 34;
        bArr14[12] = -35;
        bArr14[13] = -4;
        bArr14[14] = 33;
        bArr14[15] = 87;
        bArr14[16] = 89;
        bArr14[17] = 115;
        bArr14[18] = 117;
        bArr14[19] = -125;
        bArr14[20] = -122;
        bArr14[21] = -52;
        bArr14[22] = 63;
        bArr14[23] = 118;
        bArr14[24] = -109;
        bArr14[25] = -6;
        bArr14[26] = -38;
        bArr14[27] = 105;
        bArr14[28] = 20;
        bArr14[29] = 95;
        bArr14[30] = 112;
        bArr14[31] = -6;
        hashSet.add(new XZ(bArr14));
        int iUU6 = C0333iU.UU();
        byte[] bArr15 = new byte[(iUU6 | (-953468980)) & ((~iUU6) | (~(-953468980)))];
        // fill-array-data instruction
        bArr15[0] = -47;
        bArr15[1] = -34;
        bArr15[2] = 122;
        bArr15[3] = -95;
        bArr15[4] = 95;
        bArr15[5] = 86;
        bArr15[6] = -95;
        bArr15[7] = -18;
        bArr15[8] = -87;
        bArr15[9] = -71;
        bArr15[10] = 83;
        bArr15[11] = -96;
        bArr15[12] = 71;
        bArr15[13] = 77;
        bArr15[14] = 115;
        bArr15[15] = 18;
        bArr15[16] = 3;
        bArr15[17] = -28;
        bArr15[18] = -68;
        bArr15[19] = -8;
        bArr15[20] = -99;
        bArr15[21] = 65;
        bArr15[22] = -31;
        bArr15[23] = -97;
        bArr15[24] = 91;
        bArr15[25] = -5;
        bArr15[26] = 107;
        bArr15[27] = -113;
        bArr15[28] = 26;
        bArr15[29] = 96;
        bArr15[30] = 61;
        bArr15[31] = 56;
        hashSet.add(new XZ(bArr15));
        byte[] bArr16 = new byte[C0333iU.UU() ^ (-953468980)];
        // fill-array-data instruction
        bArr16[0] = -46;
        bArr16[1] = 4;
        bArr16[2] = 26;
        bArr16[3] = -69;
        bArr16[4] = 122;
        bArr16[5] = 105;
        bArr16[6] = 41;
        bArr16[7] = -74;
        bArr16[8] = -66;
        bArr16[9] = -86;
        bArr16[10] = -114;
        bArr16[11] = 110;
        bArr16[12] = -3;
        bArr16[13] = 109;
        bArr16[14] = -77;
        bArr16[15] = -70;
        bArr16[16] = 99;
        bArr16[17] = 19;
        bArr16[18] = 95;
        bArr16[19] = -19;
        bArr16[20] = 102;
        bArr16[21] = -49;
        bArr16[22] = -87;
        bArr16[23] = -43;
        bArr16[24] = 22;
        bArr16[25] = -79;
        bArr16[26] = 45;
        bArr16[27] = 44;
        bArr16[28] = 48;
        bArr16[29] = -122;
        bArr16[30] = -15;
        bArr16[31] = 94;
        hashSet.add(new XZ(bArr16));
        int iUU7 = C0478xe.UU();
        byte[] bArr17 = new byte[((~239396583) & iUU7) | ((~iUU7) & 239396583)];
        // fill-array-data instruction
        bArr17[0] = 36;
        bArr17[1] = 95;
        bArr17[2] = -10;
        bArr17[3] = -19;
        bArr17[4] = 43;
        bArr17[5] = -58;
        bArr17[6] = 24;
        bArr17[7] = -92;
        bArr17[8] = -104;
        bArr17[9] = 60;
        bArr17[10] = -94;
        bArr17[11] = 101;
        bArr17[12] = -126;
        bArr17[13] = 111;
        bArr17[14] = -122;
        bArr17[15] = -72;
        bArr17[16] = -42;
        bArr17[17] = 90;
        bArr17[18] = 42;
        bArr17[19] = -93;
        bArr17[20] = 3;
        bArr17[21] = -124;
        bArr17[22] = 61;
        bArr17[23] = -71;
        bArr17[24] = 102;
        bArr17[25] = 111;
        bArr17[26] = -80;
        bArr17[27] = -45;
        bArr17[28] = 5;
        bArr17[29] = -16;
        bArr17[30] = 30;
        bArr17[31] = -104;
        hashSet.add(new XZ(bArr17));
        int i4 = ((~1617516969) & 543498569) | ((~543498569) & 1617516969);
        byte[] bArr18 = new byte[(i4 | 1074559168) & ((~i4) | (~1074559168))];
        // fill-array-data instruction
        bArr18[0] = 8;
        bArr18[1] = -100;
        bArr18[2] = -12;
        bArr18[3] = 8;
        bArr18[4] = 47;
        bArr18[5] = 72;
        bArr18[6] = -68;
        bArr18[7] = -85;
        bArr18[8] = -84;
        bArr18[9] = 40;
        bArr18[10] = -78;
        bArr18[11] = 85;
        bArr18[12] = -114;
        bArr18[13] = -111;
        bArr18[14] = -52;
        bArr18[15] = -62;
        bArr18[16] = 14;
        bArr18[17] = 42;
        bArr18[18] = -118;
        bArr18[19] = -127;
        bArr18[20] = 126;
        bArr18[21] = -18;
        bArr18[22] = 126;
        bArr18[23] = 123;
        bArr18[24] = 16;
        bArr18[25] = 45;
        bArr18[26] = 28;
        bArr18[27] = 114;
        bArr18[28] = -9;
        bArr18[29] = -75;
        bArr18[30] = -47;
        bArr18[31] = 84;
        hashSet.add(new XZ(bArr18));
        int iUU8 = qd.UU();
        int i5 = 1950552136 ^ 1343606677;
        byte[] bArr19 = new byte[(iUU8 | i5) & ((~iUU8) | (~i5))];
        // fill-array-data instruction
        bArr19[0] = -56;
        bArr19[1] = 15;
        bArr19[2] = -88;
        bArr19[3] = 62;
        bArr19[4] = 25;
        bArr19[5] = 124;
        bArr19[6] = 88;
        bArr19[7] = -124;
        bArr19[8] = 59;
        bArr19[9] = -18;
        bArr19[10] = -56;
        bArr19[11] = -63;
        bArr19[12] = -20;
        bArr19[13] = -80;
        bArr19[14] = -127;
        bArr19[15] = 106;
        bArr19[16] = -30;
        bArr19[17] = -11;
        bArr19[18] = 50;
        bArr19[19] = 79;
        bArr19[20] = 125;
        bArr19[21] = 94;
        bArr19[22] = -11;
        bArr19[23] = 86;
        bArr19[24] = -111;
        bArr19[25] = 92;
        bArr19[26] = -93;
        bArr19[27] = -68;
        bArr19[28] = 122;
        bArr19[29] = -75;
        bArr19[30] = -54;
        bArr19[31] = -26;
        hashSet.add(new XZ(bArr19));
        int iUU9 = KK.UU();
        byte[] bArr20 = new byte[((~377004616) & iUU9) | ((~iUU9) & 377004616)];
        // fill-array-data instruction
        bArr20[0] = -97;
        bArr20[1] = 93;
        bArr20[2] = 81;
        bArr20[3] = 59;
        bArr20[4] = 2;
        bArr20[5] = 97;
        bArr20[6] = -40;
        bArr20[7] = -111;
        bArr20[8] = 99;
        bArr20[9] = 12;
        bArr20[10] = -128;
        bArr20[11] = -107;
        bArr20[12] = -36;
        bArr20[13] = -24;
        bArr20[14] = -8;
        bArr20[15] = 116;
        bArr20[16] = 91;
        bArr20[17] = 89;
        bArr20[18] = 95;
        bArr20[19] = 55;
        bArr20[20] = 36;
        bArr20[21] = -125;
        bArr20[22] = -90;
        bArr20[23] = 88;
        bArr20[24] = -61;
        bArr20[25] = 123;
        bArr20[26] = 95;
        bArr20[27] = 43;
        bArr20[28] = 5;
        bArr20[29] = 125;
        bArr20[30] = 1;
        bArr20[31] = -10;
        hashSet.add(new XZ(bArr20));
        byte[] bArr21 = new byte[4605950 ^ 4605918];
        // fill-array-data instruction
        bArr21[0] = 31;
        bArr21[1] = 127;
        bArr21[2] = 54;
        bArr21[3] = -105;
        bArr21[4] = -70;
        bArr21[5] = 12;
        bArr21[6] = -5;
        bArr21[7] = -44;
        bArr21[8] = 59;
        bArr21[9] = -72;
        bArr21[10] = -12;
        bArr21[11] = 48;
        bArr21[12] = 94;
        bArr21[13] = -102;
        bArr21[14] = 11;
        bArr21[15] = 2;
        bArr21[16] = -94;
        bArr21[17] = -35;
        bArr21[18] = -102;
        bArr21[19] = 125;
        bArr21[20] = 101;
        bArr21[21] = 25;
        bArr21[22] = -128;
        bArr21[23] = 116;
        bArr21[24] = 100;
        bArr21[25] = 97;
        bArr21[26] = 125;
        bArr21[27] = -126;
        bArr21[28] = -78;
        bArr21[29] = -115;
        bArr21[30] = -67;
        bArr21[31] = 19;
        hashSet.add(new XZ(bArr21));
        byte[] bArr22 = new byte[C0478xe.UU() ^ 239396583];
        // fill-array-data instruction
        bArr22[0] = -106;
        bArr22[1] = 115;
        bArr22[2] = -52;
        bArr22[3] = 127;
        bArr22[4] = 82;
        bArr22[5] = -76;
        bArr22[6] = -123;
        bArr22[7] = -5;
        bArr22[8] = -8;
        bArr22[9] = 80;
        bArr22[10] = 66;
        bArr22[11] = 94;
        bArr22[12] = 62;
        bArr22[13] = 59;
        bArr22[14] = -4;
        bArr22[15] = -21;
        bArr22[16] = 67;
        bArr22[17] = 96;
        bArr22[18] = 123;
        bArr22[19] = 117;
        bArr22[20] = 89;
        bArr22[21] = -82;
        bArr22[22] = -7;
        bArr22[23] = 112;
        bArr22[24] = -12;
        bArr22[25] = -90;
        bArr22[26] = 5;
        bArr22[27] = 45;
        bArr22[28] = -16;
        bArr22[29] = 55;
        bArr22[30] = 32;
        bArr22[31] = -101;
        hashSet.add(new XZ(bArr22));
        byte[] bArr23 = new byte[(278396396 | 278396364) & ((~278396396) | (~278396364))];
        // fill-array-data instruction
        bArr23[0] = -111;
        bArr23[1] = -38;
        bArr23[2] = 68;
        bArr23[3] = 56;
        bArr23[4] = -58;
        bArr23[5] = 76;
        bArr23[6] = 21;
        bArr23[7] = -18;
        bArr23[8] = 81;
        bArr23[9] = -101;
        bArr23[10] = 65;
        bArr23[11] = -17;
        bArr23[12] = -108;
        bArr23[13] = 9;
        bArr23[14] = -119;
        bArr23[15] = 6;
        bArr23[16] = -80;
        bArr23[17] = -118;
        bArr23[18] = 118;
        bArr23[19] = -97;
        bArr23[20] = -86;
        bArr23[21] = -53;
        bArr23[22] = 94;
        bArr23[23] = 74;
        bArr23[24] = -114;
        bArr23[25] = -70;
        bArr23[26] = -111;
        bArr23[27] = -45;
        bArr23[28] = -82;
        bArr23[29] = 125;
        bArr23[30] = -28;
        bArr23[31] = -84;
        hashSet.add(new XZ(bArr23));
        int iUU10 = KK.UU();
        int i6 = 609208277 ^ 842491293;
        byte[] bArr24 = new byte[((~i6) & iUU10) | ((~iUU10) & i6)];
        // fill-array-data instruction
        bArr24[0] = -98;
        bArr24[1] = 50;
        bArr24[2] = -52;
        bArr24[3] = 77;
        bArr24[4] = 119;
        bArr24[5] = -41;
        bArr24[6] = 32;
        bArr24[7] = -59;
        bArr24[8] = -3;
        bArr24[9] = -125;
        bArr24[10] = 64;
        bArr24[11] = -7;
        bArr24[12] = 85;
        bArr24[13] = 87;
        bArr24[14] = -117;
        bArr24[15] = -31;
        bArr24[16] = 91;
        bArr24[17] = 22;
        bArr24[18] = 99;
        bArr24[19] = 4;
        bArr24[20] = 74;
        bArr24[21] = 44;
        bArr24[22] = 69;
        bArr24[23] = -119;
        bArr24[24] = 43;
        bArr24[25] = 82;
        bArr24[26] = -90;
        bArr24[27] = 114;
        bArr24[28] = -117;
        bArr24[29] = 41;
        bArr24[30] = -10;
        bArr24[31] = 15;
        hashSet.add(new XZ(bArr24));
        int iUU11 = Xe.UU();
        int i7 = 709032549 ^ (-870641628);
        byte[] bArr25 = new byte[((~i7) & iUU11) | ((~iUU11) & i7)];
        // fill-array-data instruction
        bArr25[0] = -63;
        bArr25[1] = -16;
        bArr25[2] = 81;
        bArr25[3] = 51;
        bArr25[4] = -62;
        bArr25[5] = -38;
        bArr25[6] = -56;
        bArr25[7] = -70;
        bArr25[8] = -42;
        bArr25[9] = -111;
        bArr25[10] = -108;
        bArr25[11] = -48;
        bArr25[12] = -103;
        bArr25[13] = -19;
        bArr25[14] = 104;
        bArr25[15] = 23;
        bArr25[16] = -100;
        bArr25[17] = -55;
        bArr25[18] = 100;
        bArr25[19] = -118;
        bArr25[20] = 6;
        bArr25[21] = -38;
        bArr25[22] = 11;
        bArr25[23] = 75;
        bArr25[24] = 13;
        bArr25[25] = 92;
        bArr25[26] = -52;
        bArr25[27] = 5;
        bArr25[28] = -106;
        bArr25[29] = -30;
        bArr25[30] = -80;
        bArr25[31] = -14;
        hashSet.add(new XZ(bArr25));
        byte[] bArr26 = new byte[2137280504 ^ 2137280472];
        // fill-array-data instruction
        bArr26[0] = -88;
        bArr26[1] = 61;
        bArr26[2] = 11;
        bArr26[3] = -46;
        bArr26[4] = -109;
        bArr26[5] = -14;
        bArr26[6] = -4;
        bArr26[7] = 104;
        bArr26[8] = 115;
        bArr26[9] = -20;
        bArr26[10] = 94;
        bArr26[11] = 17;
        bArr26[12] = -92;
        bArr26[13] = -48;
        bArr26[14] = 10;
        bArr26[15] = 18;
        bArr26[16] = -68;
        bArr26[17] = 56;
        bArr26[18] = -120;
        bArr26[19] = -50;
        bArr26[20] = -97;
        bArr26[21] = -2;
        bArr26[22] = 97;
        bArr26[23] = -50;
        bArr26[24] = 39;
        bArr26[25] = -125;
        bArr26[26] = 22;
        bArr26[27] = 14;
        bArr26[28] = -34;
        bArr26[29] = 49;
        bArr26[30] = -88;
        bArr26[31] = -103;
        hashSet.add(new XZ(bArr26));
        int iUU12 = Xe.UU();
        byte[] bArr27 = new byte[((~(-430314943)) & iUU12) | ((~iUU12) & (-430314943))];
        // fill-array-data instruction
        bArr27[0] = 110;
        bArr27[1] = 53;
        bArr27[2] = -66;
        bArr27[3] = 61;
        bArr27[4] = -54;
        bArr27[5] = -110;
        bArr27[6] = 65;
        bArr27[7] = -50;
        bArr27[8] = 49;
        bArr27[9] = 35;
        bArr27[10] = -41;
        bArr27[11] = 105;
        bArr27[12] = 67;
        bArr27[13] = 19;
        bArr27[14] = 47;
        bArr27[15] = 69;
        bArr27[16] = 117;
        bArr27[17] = 116;
        bArr27[18] = -114;
        bArr27[19] = -51;
        bArr27[20] = 16;
        bArr27[21] = -123;
        bArr27[22] = -42;
        bArr27[23] = 82;
        bArr27[24] = 71;
        bArr27[25] = 6;
        bArr27[26] = 8;
        bArr27[27] = 71;
        bArr27[28] = -82;
        bArr27[29] = 102;
        bArr27[30] = 89;
        bArr27[31] = -75;
        hashSet.add(new XZ(bArr27));
        byte[] bArr28 = new byte[KK.UU() ^ (1657315989 ^ 1957691613)];
        // fill-array-data instruction
        bArr28[0] = 63;
        bArr28[1] = -47;
        bArr28[2] = 94;
        bArr28[3] = 37;
        bArr28[4] = 84;
        bArr28[5] = -76;
        bArr28[6] = -38;
        bArr28[7] = -109;
        bArr28[8] = -50;
        bArr28[9] = 93;
        bArr28[10] = -111;
        bArr28[11] = -121;
        bArr28[12] = -68;
        bArr28[13] = -66;
        bArr28[14] = 110;
        bArr28[15] = -45;
        bArr28[16] = -72;
        bArr28[17] = -86;
        bArr28[18] = 42;
        bArr28[19] = 5;
        bArr28[20] = 78;
        bArr28[21] = -108;
        bArr28[22] = -16;
        bArr28[23] = -122;
        bArr28[24] = 113;
        bArr28[25] = -12;
        bArr28[26] = -106;
        bArr28[27] = -18;
        bArr28[28] = 66;
        bArr28[29] = -2;
        bArr28[30] = -43;
        bArr28[31] = 40;
        hashSet.add(new XZ(bArr28));
        byte[] bArr29 = new byte[GZ.UU() ^ 768039499];
        // fill-array-data instruction
        bArr29[0] = -90;
        bArr29[1] = -108;
        bArr29[2] = -70;
        bArr29[3] = 55;
        bArr29[4] = -51;
        bArr29[5] = -3;
        bArr29[6] = 48;
        bArr29[7] = 119;
        bArr29[8] = -117;
        bArr29[9] = 105;
        bArr29[10] = -98;
        bArr29[11] = -10;
        bArr29[12] = -105;
        bArr29[13] = 96;
        bArr29[14] = -20;
        bArr29[15] = -33;
        bArr29[16] = 111;
        bArr29[17] = 49;
        bArr29[18] = -71;
        bArr29[19] = -90;
        bArr29[20] = -106;
        bArr29[21] = 9;
        bArr29[22] = -35;
        bArr29[23] = 8;
        bArr29[24] = 69;
        bArr29[25] = -34;
        bArr29[26] = -83;
        bArr29[27] = -113;
        bArr29[28] = 98;
        bArr29[29] = -64;
        bArr29[30] = 44;
        bArr29[31] = -11;
        hashSet.add(new XZ(bArr29));
        int iUU13 = ZK.UU();
        byte[] bArr30 = new byte[((~1651574989) & iUU13) | ((~iUU13) & 1651574989)];
        // fill-array-data instruction
        bArr30[0] = 121;
        bArr30[1] = -111;
        bArr30[2] = -122;
        bArr30[3] = 55;
        bArr30[4] = -71;
        bArr30[5] = -117;
        bArr30[6] = -85;
        bArr30[7] = 94;
        bArr30[8] = 48;
        bArr30[9] = 63;
        bArr30[10] = -37;
        bArr30[11] = -90;
        bArr30[12] = 47;
        bArr30[13] = 107;
        bArr30[14] = -94;
        bArr30[15] = -1;
        bArr30[16] = 94;
        bArr30[17] = -106;
        bArr30[18] = 60;
        bArr30[19] = -75;
        bArr30[20] = -34;
        bArr30[21] = 90;
        bArr30[22] = 71;
        bArr30[23] = -79;
        bArr30[24] = -30;
        bArr30[25] = -53;
        bArr30[26] = -95;
        bArr30[27] = 0;
        bArr30[28] = 29;
        bArr30[29] = -107;
        bArr30[30] = 104;
        bArr30[31] = -75;
        hashSet.add(new XZ(bArr30));
        byte[] bArr31 = new byte[((~1784185721) & 1784185689) | ((~1784185689) & 1784185721)];
        // fill-array-data instruction
        bArr31[0] = 94;
        bArr31[1] = -28;
        bArr31[2] = -36;
        bArr31[3] = 41;
        bArr31[4] = 102;
        bArr31[5] = 107;
        bArr31[6] = -74;
        bArr31[7] = 81;
        bArr31[8] = 14;
        bArr31[9] = 67;
        bArr31[10] = 52;
        bArr31[11] = 10;
        bArr31[12] = 89;
        bArr31[13] = 120;
        bArr31[14] = 49;
        bArr31[15] = 56;
        bArr31[16] = 71;
        bArr31[17] = 116;
        bArr31[18] = 117;
        bArr31[19] = -22;
        bArr31[20] = 94;
        bArr31[21] = 15;
        bArr31[22] = -25;
        bArr31[23] = -46;
        bArr31[24] = 118;
        bArr31[25] = 54;
        bArr31[26] = 125;
        bArr31[27] = -61;
        bArr31[28] = -21;
        bArr31[29] = 74;
        bArr31[30] = 77;
        bArr31[31] = 31;
        hashSet.add(new XZ(bArr31));
        byte[] bArr32 = new byte[C0333iU.UU() ^ (-953468980)];
        // fill-array-data instruction
        bArr32[0] = -42;
        bArr32[1] = -39;
        bArr32[2] = 1;
        bArr32[3] = 109;
        bArr32[4] = -123;
        bArr32[5] = -65;
        bArr32[6] = 87;
        bArr32[7] = -3;
        bArr32[8] = -54;
        bArr32[9] = 25;
        bArr32[10] = -76;
        bArr32[11] = 122;
        bArr32[12] = 67;
        bArr32[13] = 80;
        bArr32[14] = -66;
        bArr32[15] = 50;
        bArr32[16] = -65;
        bArr32[17] = 23;
        bArr32[18] = -127;
        bArr32[19] = -3;
        bArr32[20] = -72;
        bArr32[21] = -101;
        bArr32[22] = -33;
        bArr32[23] = -5;
        bArr32[24] = 31;
        bArr32[25] = -66;
        bArr32[26] = 2;
        bArr32[27] = -99;
        bArr32[28] = 110;
        bArr32[29] = 53;
        bArr32[30] = 45;
        bArr32[31] = 114;
        hashSet.add(new XZ(bArr32));
        byte[] bArr33 = new byte[641733410 ^ 641733378];
        // fill-array-data instruction
        bArr33[0] = -22;
        bArr33[1] = 68;
        bArr33[2] = -78;
        bArr33[3] = 73;
        bArr33[4] = 16;
        bArr33[5] = -19;
        bArr33[6] = 83;
        bArr33[7] = 23;
        bArr33[8] = -5;
        bArr33[9] = -128;
        bArr33[10] = -106;
        bArr33[11] = -10;
        bArr33[12] = -55;
        bArr33[13] = 15;
        bArr33[14] = -90;
        bArr33[15] = -96;
        bArr33[16] = 9;
        bArr33[17] = 74;
        bArr33[18] = 64;
        bArr33[19] = 106;
        bArr33[20] = 78;
        bArr33[21] = -7;
        bArr33[22] = 125;
        bArr33[23] = -1;
        bArr33[24] = -45;
        bArr33[25] = 18;
        bArr33[26] = 45;
        bArr33[27] = 106;
        bArr33[28] = 3;
        bArr33[29] = 42;
        bArr33[30] = -51;
        bArr33[31] = 127;
        hashSet.add(new XZ(bArr33));
        int i8 = 812398995 ^ 904322548;
        byte[] bArr34 = new byte[((~92988487) & i8) | ((~i8) & 92988487)];
        // fill-array-data instruction
        bArr34[0] = -72;
        bArr34[1] = -61;
        bArr34[2] = 110;
        bArr34[3] = -86;
        bArr34[4] = 45;
        bArr34[5] = 124;
        bArr34[6] = 80;
        bArr34[7] = -94;
        bArr34[8] = -85;
        bArr34[9] = -89;
        bArr34[10] = 51;
        bArr34[11] = -60;
        bArr34[12] = -125;
        bArr34[13] = 4;
        bArr34[14] = -84;
        bArr34[15] = -14;
        bArr34[16] = -8;
        bArr34[17] = 117;
        bArr34[18] = -76;
        bArr34[19] = 111;
        bArr34[20] = -45;
        bArr34[21] = 37;
        bArr34[22] = -90;
        bArr34[23] = -117;
        bArr34[24] = -81;
        bArr34[25] = 110;
        bArr34[26] = -95;
        bArr34[27] = -80;
        bArr34[28] = -57;
        bArr34[29] = -42;
        bArr34[30] = -45;
        bArr34[31] = -51;
        hashSet.add(new XZ(bArr34));
        int iUU14 = GZ.UU();
        byte[] bArr35 = new byte[(iUU14 | 768039499) & ((~iUU14) | (~768039499))];
        // fill-array-data instruction
        bArr35[0] = -17;
        bArr35[1] = -3;
        bArr35[2] = 120;
        bArr35[3] = 6;
        bArr35[4] = 109;
        bArr35[5] = -112;
        bArr35[6] = 31;
        bArr35[7] = 54;
        bArr35[8] = 30;
        bArr35[9] = 107;
        bArr35[10] = 23;
        bArr35[11] = -65;
        bArr35[12] = 76;
        bArr35[13] = -11;
        bArr35[14] = -34;
        bArr35[15] = 75;
        bArr35[16] = -64;
        bArr35[17] = -34;
        bArr35[18] = 111;
        bArr35[19] = 29;
        bArr35[20] = 25;
        bArr35[21] = 86;
        bArr35[22] = 105;
        bArr35[23] = 63;
        bArr35[24] = -86;
        bArr35[25] = 40;
        bArr35[26] = -81;
        bArr35[27] = -11;
        bArr35[28] = 2;
        bArr35[29] = 64;
        bArr35[30] = 13;
        bArr35[31] = -99;
        hashSet.add(new XZ(bArr35));
        byte[] bArr36 = new byte[((~325623426) & 325623458) | ((~325623458) & 325623426)];
        // fill-array-data instruction
        bArr36[0] = -66;
        bArr36[1] = 54;
        bArr36[2] = -61;
        bArr36[3] = -47;
        bArr36[4] = -17;
        bArr36[5] = -3;
        bArr36[6] = 93;
        bArr36[7] = -66;
        bArr36[8] = 26;
        bArr36[9] = -128;
        bArr36[10] = -121;
        bArr36[11] = 26;
        bArr36[12] = 91;
        bArr36[13] = -35;
        bArr36[14] = 68;
        bArr36[15] = -75;
        bArr36[16] = 95;
        bArr36[17] = -50;
        bArr36[18] = 117;
        bArr36[19] = -113;
        bArr36[20] = -93;
        bArr36[21] = 111;
        bArr36[22] = 119;
        bArr36[23] = 11;
        bArr36[24] = -60;
        bArr36[25] = 83;
        bArr36[26] = -30;
        bArr36[27] = 10;
        bArr36[28] = 14;
        bArr36[29] = 4;
        bArr36[30] = 20;
        bArr36[31] = 91;
        hashSet.add(new XZ(bArr36));
        byte[] bArr37 = new byte[373102791 ^ 373102823];
        // fill-array-data instruction
        bArr37[0] = 28;
        bArr37[1] = 43;
        bArr37[2] = 33;
        bArr37[3] = -86;
        bArr37[4] = 77;
        bArr37[5] = 104;
        bArr37[6] = -88;
        bArr37[7] = 102;
        bArr37[8] = 21;
        bArr37[9] = 79;
        bArr37[10] = 8;
        bArr37[11] = 12;
        bArr37[12] = 24;
        bArr37[13] = -66;
        bArr37[14] = -54;
        bArr37[15] = -64;
        bArr37[16] = 114;
        bArr37[17] = 44;
        bArr37[18] = -42;
        bArr37[19] = -79;
        bArr37[20] = -12;
        bArr37[21] = -80;
        bArr37[22] = 5;
        bArr37[23] = 45;
        bArr37[24] = 49;
        bArr37[25] = -93;
        bArr37[26] = -102;
        bArr37[27] = 87;
        bArr37[28] = -94;
        bArr37[29] = -46;
        bArr37[30] = 20;
        bArr37[31] = 86;
        hashSet.add(new XZ(bArr37));
        int iUU15 = Xe.UU();
        byte[] bArr38 = new byte[((~(-430314943)) & iUU15) | ((~iUU15) & (-430314943))];
        // fill-array-data instruction
        bArr38[0] = 45;
        bArr38[1] = 91;
        bArr38[2] = -61;
        bArr38[3] = -115;
        bArr38[4] = -55;
        bArr38[5] = -55;
        bArr38[6] = 9;
        bArr38[7] = -2;
        bArr38[8] = 7;
        bArr38[9] = -65;
        bArr38[10] = 52;
        bArr38[11] = 57;
        bArr38[12] = 114;
        bArr38[13] = 41;
        bArr38[14] = -58;
        bArr38[15] = 118;
        bArr38[16] = 57;
        bArr38[17] = -23;
        bArr38[18] = 121;
        bArr38[19] = 73;
        bArr38[20] = 102;
        bArr38[21] = 123;
        bArr38[22] = -1;
        bArr38[23] = 65;
        bArr38[24] = -82;
        bArr38[25] = -7;
        bArr38[26] = -50;
        bArr38[27] = -102;
        bArr38[28] = 17;
        bArr38[29] = 34;
        bArr38[30] = 70;
        bArr38[31] = 29;
        hashSet.add(new XZ(bArr38));
        int i9 = (237137845 | 1365353662) & ((~237137845) | (~1365353662));
        byte[] bArr39 = new byte[((~1598278443) & i9) | ((~i9) & 1598278443)];
        // fill-array-data instruction
        bArr39[0] = -125;
        bArr39[1] = -120;
        bArr39[2] = -6;
        bArr39[3] = -69;
        bArr39[4] = -93;
        bArr39[5] = 21;
        bArr39[6] = 33;
        bArr39[7] = 21;
        bArr39[8] = -69;
        bArr39[9] = 34;
        bArr39[10] = -122;
        bArr39[11] = -11;
        bArr39[12] = 113;
        bArr39[13] = -105;
        bArr39[14] = 117;
        bArr39[15] = -58;
        bArr39[16] = -67;
        bArr39[17] = 36;
        bArr39[18] = -98;
        bArr39[19] = 63;
        bArr39[20] = 5;
        bArr39[21] = -70;
        bArr39[22] = 43;
        bArr39[23] = -64;
        bArr39[24] = -55;
        bArr39[25] = -38;
        bArr39[26] = 97;
        bArr39[27] = 71;
        bArr39[28] = -121;
        bArr39[29] = -72;
        bArr39[30] = -96;
        bArr39[31] = 64;
        hashSet.add(new XZ(bArr39));
        byte[] bArr40 = new byte[((~267884122) & 267884154) | ((~267884154) & 267884122)];
        // fill-array-data instruction
        bArr40[0] = 2;
        bArr40[1] = -59;
        bArr40[2] = -25;
        bArr40[3] = -53;
        bArr40[4] = 25;
        bArr40[5] = 127;
        bArr40[6] = 112;
        bArr40[7] = 126;
        bArr40[8] = 76;
        bArr40[9] = -66;
        bArr40[10] = 19;
        bArr40[11] = -80;
        bArr40[12] = 2;
        bArr40[13] = -64;
        bArr40[14] = 81;
        bArr40[15] = -19;
        bArr40[16] = -85;
        bArr40[17] = -44;
        bArr40[18] = 78;
        bArr40[19] = 78;
        bArr40[20] = -46;
        bArr40[21] = -111;
        bArr40[22] = -121;
        bArr40[23] = -70;
        bArr40[24] = 43;
        bArr40[25] = 40;
        bArr40[26] = -86;
        bArr40[27] = -32;
        bArr40[28] = 41;
        bArr40[29] = 7;
        bArr40[30] = -121;
        bArr40[31] = 76;
        hashSet.add(new XZ(bArr40));
        int iUU16 = Xe.UU();
        byte[] bArr41 = new byte[((~(-430314943)) & iUU16) | ((~iUU16) & (-430314943))];
        // fill-array-data instruction
        bArr41[0] = 117;
        bArr41[1] = -37;
        bArr41[2] = 75;
        bArr41[3] = 15;
        bArr41[4] = -15;
        bArr41[5] = 19;
        bArr41[6] = -30;
        bArr41[7] = -38;
        bArr41[8] = 0;
        bArr41[9] = 13;
        bArr41[10] = 93;
        bArr41[11] = 119;
        bArr41[12] = 19;
        bArr41[13] = -98;
        bArr41[14] = -55;
        bArr41[15] = -47;
        bArr41[16] = 95;
        bArr41[17] = -128;
        bArr41[18] = -97;
        bArr41[19] = -108;
        bArr41[20] = 54;
        bArr41[21] = -67;
        bArr41[22] = -8;
        bArr41[23] = -40;
        bArr41[24] = -52;
        bArr41[25] = -54;
        bArr41[26] = -83;
        bArr41[27] = 112;
        bArr41[28] = 60;
        bArr41[29] = 33;
        bArr41[30] = -29;
        bArr41[31] = -80;
        hashSet.add(new XZ(bArr41));
        int iUU17 = Xe.UU();
        byte[] bArr42 = new byte[((~(-430314943)) & iUU17) | ((~iUU17) & (-430314943))];
        // fill-array-data instruction
        bArr42[0] = 90;
        bArr42[1] = 110;
        bArr42[2] = 28;
        bArr42[3] = 119;
        bArr42[4] = -83;
        bArr42[5] = -67;
        bArr42[6] = 25;
        bArr42[7] = 123;
        bArr42[8] = -20;
        bArr42[9] = -72;
        bArr42[10] = 53;
        bArr42[11] = 3;
        bArr42[12] = 81;
        bArr42[13] = -119;
        bArr42[14] = -120;
        bArr42[15] = -71;
        bArr42[16] = -40;
        bArr42[17] = -37;
        bArr42[18] = 97;
        bArr42[19] = -107;
        bArr42[20] = 16;
        bArr42[21] = 102;
        bArr42[22] = 86;
        bArr42[23] = 85;
        bArr42[24] = 6;
        bArr42[25] = -64;
        bArr42[26] = 13;
        bArr42[27] = 83;
        bArr42[28] = 104;
        bArr42[29] = -51;
        bArr42[30] = -7;
        bArr42[31] = -23;
        hashSet.add(new XZ(bArr42));
        int i10 = ((~1253368680) & 1923540396) | ((~1923540396) & 1253368680);
        byte[] bArr43 = new byte[(i10 | 940705508) & ((~i10) | (~940705508))];
        // fill-array-data instruction
        bArr43[0] = -18;
        bArr43[1] = 97;
        bArr43[2] = 96;
        bArr43[3] = -7;
        bArr43[4] = -45;
        bArr43[5] = -41;
        bArr43[6] = -57;
        bArr43[7] = 24;
        bArr43[8] = 41;
        bArr43[9] = -124;
        bArr43[10] = 56;
        bArr43[11] = -57;
        bArr43[12] = -26;
        bArr43[13] = -62;
        bArr43[14] = 5;
        bArr43[15] = -56;
        bArr43[16] = 21;
        bArr43[17] = 101;
        bArr43[18] = 86;
        bArr43[19] = 93;
        bArr43[20] = -45;
        bArr43[21] = 92;
        bArr43[22] = -123;
        bArr43[23] = 47;
        bArr43[24] = 85;
        bArr43[25] = 120;
        bArr43[26] = 114;
        bArr43[27] = 63;
        bArr43[28] = -108;
        bArr43[29] = -13;
        bArr43[30] = 65;
        bArr43[31] = -124;
        hashSet.add(new XZ(bArr43));
        int i11 = ((~1918102201) & 1625237039) | ((~1625237039) & 1918102201);
        byte[] bArr44 = new byte[((~311217334) & i11) | ((~i11) & 311217334)];
        // fill-array-data instruction
        bArr44[0] = -99;
        bArr44[1] = 52;
        bArr44[2] = -106;
        bArr44[3] = -4;
        bArr44[4] = -119;
        bArr44[5] = 91;
        bArr44[6] = 33;
        bArr44[7] = 39;
        bArr44[8] = 122;
        bArr44[9] = -19;
        bArr44[10] = -118;
        bArr44[11] = -57;
        bArr44[12] = -124;
        bArr44[13] = 18;
        bArr44[14] = -84;
        bArr44[15] = -85;
        bArr44[16] = 119;
        bArr44[17] = -78;
        bArr44[18] = -74;
        bArr44[19] = -71;
        bArr44[20] = -60;
        bArr44[21] = -29;
        bArr44[22] = 125;
        bArr44[23] = -108;
        bArr44[24] = -24;
        bArr44[25] = -127;
        bArr44[26] = -15;
        bArr44[27] = 78;
        bArr44[28] = -66;
        bArr44[29] = -19;
        bArr44[30] = -19;
        bArr44[31] = -103;
        hashSet.add(new XZ(bArr44));
        byte[] bArr45 = new byte[(1849893605 | 1849893573) & ((~1849893605) | (~1849893573))];
        // fill-array-data instruction
        bArr45[0] = 54;
        bArr45[1] = 104;
        bArr45[2] = 13;
        bArr45[3] = -43;
        bArr45[4] = -20;
        bArr45[5] = -112;
        bArr45[6] = -43;
        bArr45[7] = 0;
        bArr45[8] = 28;
        bArr45[9] = 99;
        bArr45[10] = 52;
        bArr45[11] = 77;
        bArr45[12] = 126;
        bArr45[13] = -63;
        bArr45[14] = 3;
        bArr45[15] = 49;
        bArr45[16] = 92;
        bArr45[17] = 75;
        bArr45[18] = 52;
        bArr45[19] = 100;
        bArr45[20] = -114;
        bArr45[21] = -35;
        bArr45[22] = 122;
        bArr45[23] = 85;
        bArr45[24] = 42;
        bArr45[25] = -11;
        bArr45[26] = -81;
        bArr45[27] = 2;
        bArr45[28] = 127;
        bArr45[29] = -121;
        bArr45[30] = -124;
        bArr45[31] = 127;
        hashSet.add(new XZ(bArr45));
        int i12 = (825899289 | 668577905) & ((~825899289) | (~668577905));
        byte[] bArr46 = new byte[((~384010568) & i12) | ((~i12) & 384010568)];
        // fill-array-data instruction
        bArr46[0] = 90;
        bArr46[1] = -116;
        bArr46[2] = 16;
        bArr46[3] = -114;
        bArr46[4] = -59;
        bArr46[5] = 95;
        bArr46[6] = 10;
        bArr46[7] = -53;
        bArr46[8] = -40;
        bArr46[9] = -59;
        bArr46[10] = 12;
        bArr46[11] = -54;
        bArr46[12] = 7;
        bArr46[13] = 74;
        bArr46[14] = -27;
        bArr46[15] = 52;
        bArr46[16] = -61;
        bArr46[17] = 109;
        bArr46[18] = 106;
        bArr46[19] = -18;
        bArr46[20] = 15;
        bArr46[21] = -8;
        bArr46[22] = -77;
        bArr46[23] = 107;
        bArr46[24] = 60;
        bArr46[25] = 29;
        bArr46[26] = 110;
        bArr46[27] = -55;
        bArr46[28] = -125;
        bArr46[29] = 32;
        bArr46[30] = 57;
        bArr46[31] = -33;
        hashSet.add(new XZ(bArr46));
        byte[] bArr47 = new byte[ZK.UU() ^ (((~1934774240) & 287524653) | ((~287524653) & 1934774240))];
        // fill-array-data instruction
        bArr47[0] = -72;
        bArr47[1] = -29;
        bArr47[2] = 17;
        bArr47[3] = -71;
        bArr47[4] = 37;
        bArr47[5] = 13;
        bArr47[6] = -22;
        bArr47[7] = 97;
        bArr47[8] = 102;
        bArr47[9] = -14;
        bArr47[10] = -65;
        bArr47[11] = 92;
        bArr47[12] = -72;
        bArr47[13] = 104;
        bArr47[14] = -46;
        bArr47[15] = 34;
        bArr47[16] = 99;
        bArr47[17] = 116;
        bArr47[18] = -122;
        bArr47[19] = -93;
        bArr47[20] = 58;
        bArr47[21] = 69;
        bArr47[22] = -15;
        bArr47[23] = 29;
        bArr47[24] = 35;
        bArr47[25] = -124;
        bArr47[26] = -18;
        bArr47[27] = -59;
        bArr47[28] = 16;
        bArr47[29] = -67;
        bArr47[30] = -96;
        bArr47[31] = -69;
        hashSet.add(new XZ(bArr47));
        int i13 = 1475898191 ^ 270954834;
        byte[] bArr48 = new byte[((~1205738045) & i13) | ((~i13) & 1205738045)];
        // fill-array-data instruction
        bArr48[0] = -6;
        bArr48[1] = -11;
        bArr48[2] = -101;
        bArr48[3] = -77;
        bArr48[4] = 75;
        bArr48[5] = 71;
        bArr48[6] = 102;
        bArr48[7] = 53;
        bArr48[8] = 105;
        bArr48[9] = -127;
        bArr48[10] = -41;
        bArr48[11] = 5;
        bArr48[12] = 47;
        bArr48[13] = -11;
        bArr48[14] = -58;
        bArr48[15] = 29;
        bArr48[16] = 20;
        bArr48[17] = -4;
        bArr48[18] = -11;
        bArr48[19] = -23;
        bArr48[20] = 81;
        bArr48[21] = -112;
        bArr48[22] = -36;
        bArr48[23] = -60;
        bArr48[24] = 75;
        bArr48[25] = -97;
        bArr48[26] = -43;
        bArr48[27] = 23;
        bArr48[28] = 124;
        bArr48[29] = -54;
        bArr48[30] = -88;
        bArr48[31] = -106;
        hashSet.add(new XZ(bArr48));
        int iUU18 = GZ.UU();
        byte[] bArr49 = new byte[(iUU18 | 768039499) & ((~iUU18) | (~768039499))];
        // fill-array-data instruction
        bArr49[0] = -28;
        bArr49[1] = 0;
        bArr49[2] = 13;
        bArr49[3] = 47;
        bArr49[4] = -17;
        bArr49[5] = 104;
        bArr49[6] = 32;
        bArr49[7] = -21;
        bArr49[8] = -125;
        bArr49[9] = 23;
        bArr49[10] = -45;
        bArr49[11] = 73;
        bArr49[12] = -120;
        bArr49[13] = -97;
        bArr49[14] = 100;
        bArr49[15] = -104;
        bArr49[16] = 45;
        bArr49[17] = -111;
        bArr49[18] = -82;
        bArr49[19] = -115;
        bArr49[20] = 47;
        bArr49[21] = 64;
        bArr49[22] = -67;
        bArr49[23] = 24;
        bArr49[24] = -110;
        bArr49[25] = 124;
        bArr49[26] = 75;
        bArr49[27] = 1;
        bArr49[28] = -117;
        bArr49[29] = -61;
        bArr49[30] = -61;
        bArr49[31] = -88;
        hashSet.add(new XZ(bArr49));
        int iUU19 = C0333iU.UU();
        byte[] bArr50 = new byte[(iUU19 | (-953468980)) & ((~iUU19) | (~(-953468980)))];
        // fill-array-data instruction
        bArr50[0] = -76;
        bArr50[1] = 107;
        bArr50[2] = -121;
        bArr50[3] = -126;
        bArr50[4] = 111;
        bArr50[5] = -15;
        bArr50[6] = -56;
        bArr50[7] = -100;
        bArr50[8] = -109;
        bArr50[9] = 17;
        bArr50[10] = -118;
        bArr50[11] = 22;
        bArr50[12] = 80;
        bArr50[13] = 105;
        bArr50[14] = 41;
        bArr50[15] = 26;
        bArr50[16] = -43;
        bArr50[17] = 56;
        bArr50[18] = 76;
        bArr50[19] = 77;
        bArr50[20] = -100;
        bArr50[21] = -60;
        bArr50[22] = 122;
        bArr50[23] = 39;
        bArr50[24] = 93;
        bArr50[25] = 85;
        bArr50[26] = -33;
        bArr50[27] = 36;
        bArr50[28] = 24;
        bArr50[29] = -31;
        bArr50[30] = 69;
        bArr50[31] = -109;
        hashSet.add(new XZ(bArr50));
        int i14 = 1843302370 ^ 64664032;
        byte[] bArr51 = new byte[(i14 | 1845771810) & ((~i14) | (~1845771810))];
        // fill-array-data instruction
        bArr51[0] = -110;
        bArr51[1] = -24;
        bArr51[2] = -3;
        bArr51[3] = 14;
        bArr51[4] = -29;
        bArr51[5] = 106;
        bArr51[6] = -21;
        bArr51[7] = -122;
        bArr51[8] = -48;
        bArr51[9] = 56;
        bArr51[10] = 46;
        bArr51[11] = 69;
        bArr51[12] = -19;
        bArr51[13] = -51;
        bArr51[14] = -107;
        bArr51[15] = -83;
        bArr51[16] = 56;
        bArr51[17] = 51;
        bArr51[18] = 57;
        bArr51[19] = -122;
        bArr51[20] = 74;
        bArr51[21] = -18;
        bArr51[22] = -70;
        bArr51[23] = -91;
        bArr51[24] = -56;
        bArr51[25] = 103;
        bArr51[26] = -110;
        bArr51[27] = -103;
        bArr51[28] = 93;
        bArr51[29] = 62;
        bArr51[30] = -126;
        bArr51[31] = -46;
        hashSet.add(new XZ(bArr51));
        int iUU20 = C0478xe.UU();
        int i15 = ((~748733454) & 585376489) | ((~585376489) & 748733454);
        byte[] bArr52 = new byte[((~i15) & iUU20) | ((~iUU20) & i15)];
        // fill-array-data instruction
        bArr52[0] = -103;
        bArr52[1] = -58;
        bArr52[2] = -77;
        bArr52[3] = 8;
        bArr52[4] = 31;
        bArr52[5] = 115;
        bArr52[6] = -113;
        bArr52[7] = 5;
        bArr52[8] = -106;
        bArr52[9] = -84;
        bArr52[10] = 114;
        bArr52[11] = -57;
        bArr52[12] = 23;
        bArr52[13] = 23;
        bArr52[14] = 39;
        bArr52[15] = -6;
        bArr52[16] = -73;
        bArr52[17] = 0;
        bArr52[18] = -98;
        bArr52[19] = -94;
        bArr52[20] = 45;
        bArr52[21] = 83;
        bArr52[22] = -35;
        bArr52[23] = 69;
        bArr52[24] = 8;
        bArr52[25] = -51;
        bArr52[26] = -6;
        bArr52[27] = -36;
        bArr52[28] = 85;
        bArr52[29] = 69;
        bArr52[30] = 64;
        bArr52[31] = 93;
        hashSet.add(new XZ(bArr52));
        byte[] bArr53 = new byte[(138756223 | 138756191) & ((~138756223) | (~138756191))];
        // fill-array-data instruction
        bArr53[0] = 11;
        bArr53[1] = -128;
        bArr53[2] = -84;
        bArr53[3] = 62;
        bArr53[4] = -18;
        bArr53[5] = 94;
        bArr53[6] = -72;
        bArr53[7] = -93;
        bArr53[8] = 45;
        bArr53[9] = 13;
        bArr53[10] = -51;
        bArr53[11] = 77;
        bArr53[12] = -122;
        bArr53[13] = 61;
        bArr53[14] = 103;
        bArr53[15] = -114;
        bArr53[16] = 126;
        bArr53[17] = -51;
        bArr53[18] = -3;
        bArr53[19] = 126;
        bArr53[20] = -34;
        bArr53[21] = 124;
        bArr53[22] = -3;
        bArr53[23] = 7;
        bArr53[24] = 55;
        bArr53[25] = -91;
        bArr53[26] = -92;
        bArr53[27] = -53;
        bArr53[28] = 30;
        bArr53[29] = -8;
        bArr53[30] = -15;
        bArr53[31] = -115;
        hashSet.add(new XZ(bArr53));
        byte[] bArr54 = new byte[Bf.UU() ^ 1185733359];
        // fill-array-data instruction
        bArr54[0] = -68;
        bArr54[1] = -36;
        bArr54[2] = -30;
        bArr54[3] = -38;
        bArr54[4] = 90;
        bArr54[5] = -73;
        bArr54[6] = 66;
        bArr54[7] = -86;
        bArr54[8] = -95;
        bArr54[9] = -114;
        bArr54[10] = 47;
        bArr54[11] = 70;
        bArr54[12] = 95;
        bArr54[13] = -64;
        bArr54[14] = -15;
        bArr54[15] = -61;
        bArr54[16] = -32;
        bArr54[17] = -125;
        bArr54[18] = -14;
        bArr54[19] = -29;
        bArr54[20] = -43;
        bArr54[21] = -39;
        bArr54[22] = -97;
        bArr54[23] = 3;
        bArr54[24] = 124;
        bArr54[25] = -123;
        bArr54[26] = -67;
        bArr54[27] = -120;
        bArr54[28] = 108;
        bArr54[29] = -107;
        bArr54[30] = -7;
        bArr54[31] = -111;
        hashSet.add(new XZ(bArr54));
        byte[] bArr55 = new byte[(558159466 | 558159434) & ((~558159466) | (~558159434))];
        // fill-array-data instruction
        bArr55[0] = 45;
        bArr55[1] = -85;
        bArr55[2] = -55;
        bArr55[3] = -107;
        bArr55[4] = 122;
        bArr55[5] = 100;
        bArr55[6] = 121;
        bArr55[7] = 23;
        bArr55[8] = -115;
        bArr55[9] = 121;
        bArr55[10] = 24;
        bArr55[11] = -61;
        bArr55[12] = -35;
        bArr55[13] = 103;
        bArr55[14] = 51;
        bArr55[15] = -27;
        bArr55[16] = -102;
        bArr55[17] = -32;
        bArr55[18] = -57;
        bArr55[19] = 59;
        bArr55[20] = -122;
        bArr55[21] = -71;
        bArr55[22] = 92;
        bArr55[23] = -104;
        bArr55[24] = -119;
        bArr55[25] = 13;
        bArr55[26] = -92;
        bArr55[27] = -101;
        bArr55[28] = 16;
        bArr55[29] = 107;
        bArr55[30] = -8;
        bArr55[31] = 115;
        hashSet.add(new XZ(bArr55));
        int iUU21 = Xe.UU();
        byte[] bArr56 = new byte[(iUU21 | (-430314943)) & ((~iUU21) | (~(-430314943)))];
        // fill-array-data instruction
        bArr56[0] = -43;
        bArr56[1] = -33;
        bArr56[2] = 110;
        bArr56[3] = -20;
        bArr56[4] = -25;
        bArr56[5] = -74;
        bArr56[6] = 121;
        bArr56[7] = 49;
        bArr56[8] = 84;
        bArr56[9] = -19;
        bArr56[10] = -28;
        bArr56[11] = -80;
        bArr56[12] = 113;
        bArr56[13] = 41;
        bArr56[14] = 98;
        bArr56[15] = -75;
        bArr56[16] = 95;
        bArr56[17] = 87;
        bArr56[18] = 63;
        bArr56[19] = 65;
        bArr56[20] = -96;
        bArr56[21] = -73;
        bArr56[22] = 74;
        bArr56[23] = -105;
        bArr56[24] = -103;
        bArr56[25] = 82;
        bArr56[26] = 0;
        bArr56[27] = -81;
        bArr56[28] = 69;
        bArr56[29] = 69;
        bArr56[30] = 56;
        bArr56[31] = -107;
        hashSet.add(new XZ(bArr56));
        int iUU22 = qd.UU();
        int i16 = (867070731 | 402173142) & ((~867070731) | (~402173142));
        byte[] bArr57 = new byte[(iUU22 | i16) & ((~iUU22) | (~i16))];
        // fill-array-data instruction
        bArr57[0] = 95;
        bArr57[1] = 31;
        bArr57[2] = 122;
        bArr57[3] = -62;
        bArr57[4] = -112;
        bArr57[5] = -117;
        bArr57[6] = -42;
        bArr57[7] = 109;
        bArr57[8] = 118;
        bArr57[9] = 69;
        bArr57[10] = 9;
        bArr57[11] = 101;
        bArr57[12] = 100;
        bArr57[13] = -64;
        bArr57[14] = 60;
        bArr57[15] = 127;
        bArr57[16] = -16;
        bArr57[17] = 53;
        bArr57[18] = -76;
        bArr57[19] = -65;
        bArr57[20] = -108;
        bArr57[21] = -62;
        bArr57[22] = -17;
        bArr57[23] = 116;
        bArr57[24] = 60;
        bArr57[25] = -65;
        bArr57[26] = -55;
        bArr57[27] = -115;
        bArr57[28] = -71;
        bArr57[29] = 26;
        bArr57[30] = -2;
        bArr57[31] = -91;
        hashSet.add(new XZ(bArr57));
        int i17 = 940194041 ^ 1385073320;
        byte[] bArr58 = new byte[((~1787081329) & i17) | ((~i17) & 1787081329)];
        // fill-array-data instruction
        bArr58[0] = 33;
        bArr58[1] = -108;
        bArr58[2] = -84;
        bArr58[3] = -24;
        bArr58[4] = -121;
        bArr58[5] = -16;
        bArr58[6] = 81;
        bArr58[7] = -65;
        bArr58[8] = 0;
        bArr58[9] = -82;
        bArr58[10] = -74;
        bArr58[11] = -90;
        bArr58[12] = -15;
        bArr58[13] = 2;
        bArr58[14] = 80;
        bArr58[15] = 45;
        bArr58[16] = -83;
        bArr58[17] = 93;
        bArr58[18] = -103;
        bArr58[19] = 123;
        bArr58[20] = 35;
        bArr58[21] = -46;
        bArr58[22] = -62;
        bArr58[23] = -55;
        bArr58[24] = 57;
        bArr58[25] = -51;
        bArr58[26] = -69;
        bArr58[27] = -53;
        bArr58[28] = 63;
        bArr58[29] = -95;
        bArr58[30] = -67;
        bArr58[31] = -56;
        hashSet.add(new XZ(bArr58));
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    public static String BU() {
        int i = ((~1790397180) & 1224174726) | ((~1224174726) & 1790397180);
        int i2 = ((~574637544) & i) | ((~i) & 574637544);
        int iUU = C0478xe.UU();
        int i3 = (397674384 | 435205437) & ((~397674384) | (~435205437));
        int i4 = ((~i3) & iUU) | ((~iUU) & i3);
        int iUU2 = GZ.UU();
        short s = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
        int iUU3 = GZ.UU();
        short s2 = (short) ((iUU3 | i4) & ((~iUU3) | (~i4)));
        int[] iArr = new int["B'".length()];
        Xr xr = new Xr("B'");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + s3)) + s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        return new String(iArr, 0, s3);
    }

    public static String GU() throws IOException {
        int iUU = GZ.UU() ^ ((734056792 | (-101160327)) & ((~734056792) | (~(-101160327))));
        int i = ((~738514106) & 508313657) | ((~508313657) & 738514106);
        int i2 = ((~(-843633427)) & i) | ((~i) & (-843633427));
        int iUU2 = Xe.UU();
        short s = (short) (((~iUU) & iUU2) | ((~iUU2) & iUU));
        int iUU3 = Xe.UU();
        short s2 = (short) (((~i2) & iUU3) | ((~iUU3) & i2));
        int[] iArr = new int["m\u0019\\kA&,0X[e<\u001f%y\r,".length()];
        Xr xr = new Xr("m\u0019\\kA&,0X[e<\u001f%y\r,");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj((((~s) & i3) | ((~i3) & s)) + iBj);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
        }
        String[] strArrQU = VL.QU(new String(iArr, 0, s3));
        if (strArrQU == null) {
            return null;
        }
        int length = strArrQU.length;
        for (int i6 = 0; i6 < length; i6 = (i6 & 1) + (i6 | 1)) {
            String str = strArrQU[i6];
            String lowerCase = str.toLowerCase();
            int iUU4 = C0478xe.UU();
            int i7 = (12252819 | (-251544258)) & ((~12252819) | (~(-251544258)));
            int i8 = ((~i7) & iUU4) | ((~iUU4) & i7);
            int iUU5 = C0478xe.UU();
            if (lowerCase.contains(C0520zr.VU("6~E1", (short) ((iUU5 | i8) & ((~iUU5) | (~i8)))))) {
                int i9 = ((~195919614) & 195894129) | ((~195894129) & 195919614);
                int iUU6 = ZK.UU();
                int iIndexOf = str.indexOf(ServiceConnectionC0361kT.gU("{", (short) (((~i9) & iUU6) | ((~iUU6) & i9))));
                return str.substring((iIndexOf & 1) + (iIndexOf | 1)).trim();
            }
        }
        return null;
    }

    public static byte[] Izz() {
        int i = (1869270546 | 47439338) & ((~1869270546) | (~47439338));
        byte[] bArr = new byte[((~1840845808) & i) | ((~i) & 1840845808)];
        // fill-array-data instruction
        bArr[0] = -6;
        bArr[1] = 127;
        bArr[2] = -42;
        bArr[3] = -45;
        bArr[4] = -1;
        bArr[5] = -5;
        bArr[6] = 78;
        bArr[7] = -33;
        return bArr;
    }

    public static void JU() throws Exception {
        Zd.gU();
        int iUU = C0333iU.UU() ^ (((~252467314) & 936942895) | ((~936942895) & 252467314));
        Object[] objArr = new Object[0];
        int iUU2 = KK.UU();
        int i = (iUU2 | 377024407) & ((~iUU2) | (~377024407));
        int iUU3 = C0478xe.UU();
        int i2 = ((~239395473) & iUU3) | ((~iUU3) & 239395473);
        int iUU4 = GZ.UU();
        short s = (short) (((~i) & iUU4) | ((~iUU4) & i));
        int iUU5 = GZ.UU();
        Method declaredMethod = Class.forName(uq.vU("sh2Vv", (short) (Xe.UU() ^ iUU))).getDeclaredMethod(LK.qU("9\u0013", s, (short) (((~i2) & iUU5) | ((~iUU5) & i2))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(null, objArr);
            int i3 = (306217509 | 1276089381) & ((~306217509) | (~1276089381));
            int i4 = (i3 | (-1582260330)) & ((~i3) | (~(-1582260330)));
            int i5 = 1146575767 ^ 1305227721;
            int i6 = (i5 | (-161156243)) & ((~i5) | (~(-161156243)));
            int iUU6 = qd.UU();
            short s2 = (short) ((iUU6 | i4) & ((~iUU6) | (~i4)));
            int iUU7 = qd.UU();
            Object[] objArr2 = new Object[0];
            Method declaredMethod2 = Class.forName(C0368kv.BU("g\\&Jj", s2, (short) ((iUU7 | i6) & ((~iUU7) | (~i6))))).getDeclaredMethod(QS.PU(">P", (short) (C0478xe.UU() ^ ((1827087179 ^ 1346404890) ^ (-1017639086)))), new Class[0]);
            try {
                declaredMethod2.setAccessible(true);
                String str2 = (String) declaredMethod2.invoke(null, objArr2);
                int i7 = 2073483566 ^ 1582686323;
                int iNextInt = new SecureRandom().nextInt((i7 | 1513932450) & ((~i7) | (~1513932450)));
                Yf yf = new Yf(iNextInt, str, str2);
                int iGU = Qf.gU(iNextInt, yf.getId());
                synchronized (Zd.UU) {
                    long id = yf.getId();
                    StringBuilder sbAppend = new StringBuilder().append("").append(iGU);
                    int i8 = (((~1538526114) & 1120484591) | ((~1120484591) & 1538526114)) ^ (-427651528);
                    int iUU8 = KK.UU();
                    short s3 = (short) ((iUU8 | i8) & ((~iUU8) | (~i8)));
                    int[] iArr = new int["\u0005".length()];
                    Xr xr = new Xr("\u0005");
                    int i9 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s4 = C0495yd.UU[i9 % C0495yd.UU.length];
                        int i10 = (s3 & s3) + (s3 | s3);
                        int i11 = i9;
                        while (i11 != 0) {
                            int i12 = i10 ^ i11;
                            i11 = (i10 & i11) << 1;
                            i10 = i12;
                        }
                        int i13 = ((~i10) & s4) | ((~s4) & i10);
                        iArr[i9] = abstractC0283bUUU.kj((i13 & iBj) + (i13 | iBj));
                        int i14 = 1;
                        while (i14 != 0) {
                            int i15 = i9 ^ i14;
                            i14 = (i9 & i14) << 1;
                            i9 = i15;
                        }
                    }
                    String str3 = new String(iArr, 0, i9);
                    StringBuilder sbAppend2 = new StringBuilder().append(sbAppend.append(str3).toString());
                    int i16 = (int) id;
                    int i17 = (712766698 ^ 2090715659) ^ (-1457928716);
                    int i18 = ((~1585108367) & 337984737) | ((~337984737) & 1585108367);
                    int i19 = ((~(-1247782156)) & i18) | ((~i18) & (-1247782156));
                    int iUU9 = Bf.UU();
                    Class<?> cls = Class.forName(LX.pU("\u0010v\u0001up", (short) ((iUU9 | i17) & ((~iUU9) | (~i17))), (short) (Bf.UU() ^ i19)));
                    Class<?>[] clsArr = {Integer.TYPE};
                    Object[] objArr3 = {Integer.valueOf(i16)};
                    int i20 = (1987981227 | 1987992884) & ((~1987981227) | (~1987992884));
                    int iUU10 = ZK.UU();
                    Method declaredMethod3 = cls.getDeclaredMethod(C0470xS.UU(">?", (short) ((iUU10 | i20) & ((~iUU10) | (~i20)))), clsArr);
                    try {
                        declaredMethod3.setAccessible(true);
                        StringBuilder sbAppend3 = new StringBuilder().append((sbAppend2.append(((Integer) declaredMethod3.invoke(null, objArr3)).intValue()).append(str3).toString() + str + str3) + str2 + str3);
                        long jLongValue = 0;
                        try {
                            int i21 = (1387591039 | 1790069450) & ((~1387591039) | (~1790069450));
                            int i22 = (i21 | 939976753) & ((~i21) | (~939976753));
                            int i23 = ((444357420 | 2139150816) & ((~444357420) | (~2139150816))) ^ 1711053227;
                            int iUU11 = C0333iU.UU();
                            Class<?> cls2 = Class.forName(ServiceConnectionC0361kT.XU("0(>*w7-;5|#JEG9B", (short) (((~i22) & iUU11) | ((~iUU11) & i22)), (short) (C0333iU.UU() ^ i23)));
                            int i24 = (((~1027955881) & 158709756) | ((~158709756) & 1027955881)) ^ (-875603006);
                            int i25 = 540187755 ^ (-540180892);
                            int iUU12 = C0478xe.UU();
                            short s5 = (short) (((~i24) & iUU12) | ((~iUU12) & i24));
                            int iUU13 = C0478xe.UU();
                            jLongValue = ((Long) cls2.getMethod(TL.JU("e7q9i2}<w\u0019p>Y\"#]m", s5, (short) ((iUU13 | i25) & ((~iUU13) | (~i25)))), new Class[0]).invoke(null, new Object[0])).longValue();
                        } catch (Exception e) {
                        }
                        Zd.UU.add(Zd.XU(sbAppend3.append(jLongValue).toString()));
                        yf.start();
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (InvocationTargetException e4) {
            throw e4.getCause();
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Throwable] */
    public static int KU(int i, yb ybVar) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        for (Map.Entry<String, String> entry : System.getenv().entrySet()) {
            int i2 = ((~903899391) & 1405183073) | ((~1405183073) & 903899391);
            int i3 = ((~1713459293) & i2) | ((~i2) & 1713459293);
            int i4 = ((~1547837745) & 212141215) | ((~212141215) & 1547837745);
            int i5 = (i4 | 1357339911) & ((~i4) | (~1357339911));
            int iUU = ZK.UU();
            String strJU = XW.jU("B6\u000e*d", (short) (((~i3) & iUU) | ((~iUU) & i3)), (short) (ZK.UU() ^ i5));
            int i6 = 1700842051 ^ 923613227;
            int i7 = (i6 | (-1382915310)) & ((~i6) | (~(-1382915310)));
            int iUU2 = Xe.UU();
            String strVU = uq.vU("\fg", (short) ((iUU2 | i7) & ((~iUU2) | (~i7))));
            try {
                Class<?> cls = Class.forName(strJU);
                Field field = 0 != 0 ? cls.getField(strVU) : cls.getDeclaredField(strVU);
                field.setAccessible(true);
                obj = field.get(null);
            } catch (Throwable th) {
                obj = null;
            }
            String[] strArr = (String[]) obj;
            int length = strArr.length;
            int i8 = 0;
            while (i8 < length) {
                String str = strArr[i8];
                if (entry.getValue() != null && Ue(entry.getValue(), str)) {
                    i |= 20;
                    short sUU = (short) (GZ.UU() ^ ((1042661421 | 1042669127) & ((~1042661421) | (~1042669127))));
                    short sUU2 = (short) (GZ.UU() ^ ((231649636 ^ 938112441) ^ 975478689));
                    int[] iArr = new int["{\u0007j)4".length()];
                    Xr xr = new Xr("{\u0007j)4");
                    int i9 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i10 = i9 * sUU2;
                        iArr[i9] = abstractC0283bUUU.kj(iBj - (((~sUU) & i10) | ((~i10) & sUU)));
                        i9++;
                    }
                    String str2 = new String(iArr, 0, i9);
                    int i11 = (699767777 | 1489012932) & ((~699767777) | (~1489012932));
                    int i12 = ((~(-1903518165)) & i11) | ((~i11) & (-1903518165));
                    int i13 = (694642847 ^ 1480958480) ^ (-1898108963);
                    int iUU3 = KK.UU();
                    short s = (short) ((iUU3 | i12) & ((~iUU3) | (~i12)));
                    int iUU4 = KK.UU();
                    String strBU = C0368kv.BU("\u000bu", s, (short) ((iUU4 | i13) & ((~iUU4) | (~i13))));
                    try {
                        Class<?> cls2 = Class.forName(str2);
                        Field field2 = 0 != 0 ? cls2.getField(strBU) : cls2.getDeclaredField(strBU);
                        field2.setAccessible(true);
                        obj2 = field2.get(null);
                    } catch (Throwable th2) {
                        obj2 = null;
                    }
                    Ud udTsU = ybVar.TsU((UU) obj2);
                    int i14 = ((~(-1038734814)) & 1038725937) | ((~1038725937) & (-1038734814));
                    int iUU5 = qd.UU();
                    String strPU = QS.PU("zm5PP", (short) ((iUU5 | i14) & ((~iUU5) | (~i14))));
                    int i15 = 1049634504 ^ 121768002;
                    int i16 = (i15 | 970070744) & ((~i15) | (~970070744));
                    int iUU6 = C0333iU.UU();
                    short s2 = (short) (((~i16) & iUU6) | ((~iUU6) & i16));
                    int[] iArr2 = new int["K ".length()];
                    Xr xr2 = new Xr("K ");
                    short s3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                        short s5 = s2;
                        int i17 = s2;
                        while (i17 != 0) {
                            int i18 = s5 ^ i17;
                            i17 = (s5 & i17) << 1;
                            s5 = i18 == true ? 1 : 0;
                        }
                        int i19 = (s5 & s3) + (s5 | s3);
                        int i20 = (s4 | i19) & ((~s4) | (~i19));
                        iArr2[s3] = abstractC0283bUUU2.kj((i20 & iBj2) + (i20 | iBj2));
                        int i21 = 1;
                        while (i21 != 0) {
                            int i22 = s3 ^ i21;
                            i21 = (s3 & i21) << 1;
                            s3 = i22 == true ? 1 : 0;
                        }
                    }
                    String str3 = new String(iArr2, 0, s3);
                    try {
                        Class<?> cls3 = Class.forName(strPU);
                        Field field3 = 0 != 0 ? cls3.getField(str3) : cls3.getDeclaredField(str3);
                        field3.setAccessible(true);
                        obj3 = field3.get(null);
                    } catch (Throwable th3) {
                        obj3 = null;
                    }
                    udTsU.LX((JK) obj3, null);
                }
                int i23 = 1;
                while (i23 != 0) {
                    int i24 = i8 ^ i23;
                    i23 = (i8 & i23) << 1;
                    i8 = i24;
                }
            }
        }
        return (-1) - (((-1) - i) & ((-1) - 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v126, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v54, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v97, types: [java.lang.Throwable] */
    public static int PU(int i, yb ybVar) throws NumberFormatException {
        Object obj;
        Object obj2;
        Object obj3;
        int iUU = ZK.UU();
        int i2 = (iUU | (-1651595676)) & ((~iUU) | (~(-1651595676)));
        int iUU2 = ZK.UU() ^ (-1651591152);
        int iUU3 = C0478xe.UU();
        short s = (short) ((iUU3 | i2) & ((~iUU3) | (~i2)));
        int iUU4 = C0478xe.UU();
        short s2 = (short) (((~iUU2) & iUU4) | ((~iUU4) & iUU2));
        int[] iArr = new int["\u000f\n\b\u00065".length()];
        Xr xr = new Xr("\u000f\n\b\u00065");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i3 = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s3 % C0495yd.UU.length] ^ ((i3 & s) + (i3 | s))));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
        }
        File[] fileArrListFiles = new File(new String(iArr, 0, s3)).listFiles();
        if (fileArrListFiles == null) {
            return (i + 2) - (i & 2);
        }
        String strUU = C0470xS.UU("I>\b,L", (short) (Bf.UU() ^ ((((~617422918) & 812672838) | ((~812672838) & 617422918)) ^ (-347931429))));
        int i6 = (2020784371 | 2020791933) & ((~2020784371) | (~2020791933));
        int i7 = 1320935846 ^ 48533328;
        int i8 = ((~1281315227) & i7) | ((~i7) & 1281315227);
        short sUU = (short) (GZ.UU() ^ i6);
        int iUU5 = GZ.UU();
        short s4 = (short) (((~i8) & iUU5) | ((~iUU5) & i8));
        int[] iArr2 = new int["vT".length()];
        Xr xr2 = new Xr("vT");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2) - (sUU + s5);
            iArr2[s5] = abstractC0283bUUU2.kj((iBj & s4) + (iBj | s4));
            s5 = (s5 & 1) + (s5 | 1);
        }
        String str = new String(iArr2, 0, s5);
        try {
            Class<?> cls = Class.forName(strUU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        XZ[] xzArr = new XZ[((String[]) obj).length];
        int i9 = 0;
        while (true) {
            String strJU = TL.JU("3\u0004)5!", (short) (qd.UU() ^ ((((~1769245672) & 1116247779) | ((~1116247779) & 1769245672)) ^ (-737954267))), (short) (qd.UU() ^ (1327145225 ^ (-1327158222))));
            short sUU2 = (short) (qd.UU() ^ (((~(-841669886)) & 841650936) | ((~841650936) & (-841669886))));
            int[] iArr3 = new int["]\f".length()];
            Xr xr3 = new Xr("]\f");
            int i10 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                short s6 = C0495yd.UU[i10 % C0495yd.UU.length];
                short s7 = sUU2;
                int i11 = i10;
                while (i11 != 0) {
                    int i12 = s7 ^ i11;
                    i11 = (s7 & i11) << 1;
                    s7 = i12 == true ? 1 : 0;
                }
                iArr3[i10] = abstractC0283bUUU3.kj(iBj2 - (s6 ^ s7));
                i10++;
            }
            String str2 = new String(iArr3, 0, i10);
            try {
                Class<?> cls2 = Class.forName(strJU);
                Field field2 = 0 != 0 ? cls2.getField(str2) : cls2.getDeclaredField(str2);
                field2.setAccessible(true);
                obj2 = field2.get(null);
            } catch (Throwable th2) {
                obj2 = null;
            }
            if (i9 >= ((String[]) obj2).length) {
                break;
            }
            int i13 = 209856678 ^ 209873065;
            int iUU6 = ZK.UU();
            String strGU = ServiceConnectionC0361kT.gU("|o7Yw", (short) ((iUU6 | i13) & ((~iUU6) | (~i13))));
            int i14 = ((~797295986) & 797297109) | ((~797297109) & 797295986);
            int iUU7 = ZK.UU();
            String strKU = C0317gZ.KU("S/", (short) (((~i14) & iUU7) | ((~iUU7) & i14)));
            try {
                Class<?> cls3 = Class.forName(strGU);
                Field field3 = 0 != 0 ? cls3.getField(strKU) : cls3.getDeclaredField(strKU);
                field3.setAccessible(true);
                obj3 = field3.get(null);
            } catch (Throwable th3) {
                obj3 = null;
            }
            xzArr[i9] = new XZ(((String[]) obj3)[i9].getBytes());
            i9++;
        }
        int[][] iArrGU = xf.gU(xzArr);
        int length = fileArrListFiles.length;
        for (int i15 = 0; i15 < length; i15 = (i15 & 1) + (i15 | 1)) {
            File file = fileArrListFiles[i15];
            if (file.isDirectory()) {
                try {
                    Integer.parseInt(file.getName());
                    int i16 = (1351714651 | 991675157) & ((~1351714651) | (~991675157));
                    int i17 = ((~(-1804209085)) & i16) | ((~i16) & (-1804209085));
                    int iUU8 = C0478xe.UU();
                    short s8 = (short) (((~i17) & iUU8) | ((~iUU8) & i17));
                    int[] iArr4 = new int["jsmtlpj".length()];
                    Xr xr4 = new Xr("jsmtlpj");
                    int i18 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj3 = abstractC0283bUUU4.bj(iHm4);
                        int i19 = ((~i18) & s8) | ((~s8) & i18);
                        while (iBj3 != 0) {
                            int i20 = i19 ^ iBj3;
                            iBj3 = (i19 & iBj3) << 1;
                            i19 = i20;
                        }
                        iArr4[i18] = abstractC0283bUUU4.kj(i19);
                        i18 = (i18 & 1) + (i18 | 1);
                    }
                    File file2 = new File(file, new String(iArr4, 0, i18));
                    if (file2.exists()) {
                        i = XU(file2, iArrGU, xzArr, i, ybVar);
                    }
                } catch (NumberFormatException e) {
                }
            }
        }
        return (-1) - (((-1) - i) & ((-1) - 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v112, types: [int] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v77, types: [java.lang.Throwable] */
    public static int UU(int i, yb ybVar) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        int i2 = ((~863632953) & 863632955) | ((~863632955) & 863632953);
        XZ[] xzArr = new XZ[i2];
        int i3 = ((~352867020) & 402977009) | ((~402977009) & 352867020);
        int i4 = (i3 | (-218940395)) & ((~i3) | (~(-218940395)));
        int iUU = qd.UU();
        int i5 = 1115842704 ^ (-1725234516);
        int i6 = (iUU | i5) & ((~iUU) | (~i5));
        int iUU2 = Bf.UU();
        short s = (short) (((~i4) & iUU2) | ((~iUU2) & i4));
        short sUU = (short) (Bf.UU() ^ i6);
        int[] iArr = new int["͞QOIN[SOMlUPTXWgs".length()];
        Xr xr = new Xr("͞QOIN[SOMlUPTXWgs");
        int i7 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s2 ^ i8;
                i8 = (s2 & i8) << 1;
                s2 = i9 == true ? 1 : 0;
            }
            int i10 = iBj - s2;
            iArr[i7] = abstractC0283bUUU.kj((i10 & sUU) + (i10 | sUU));
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i7 ^ i11;
                i11 = (i7 & i11) << 1;
                i7 = i12;
            }
        }
        xzArr[0] = new XZ(new String(iArr, 0, i7).getBytes());
        int iUU3 = Bf.UU() ^ (((~(-107792214)) & 1086337232) | ((~1086337232) & (-107792214)));
        int i13 = ((~(-35162190)) & 35172538) | ((~35172538) & (-35162190));
        int iUU4 = Xe.UU();
        xzArr[1] = new XZ(TL.JU("γ\u0004\u001e\u000fY^qK\u0019\u0001\u0014lsokS", (short) (((~iUU3) & iUU4) | ((~iUU4) & iUU3)), (short) (Xe.UU() ^ i13)).getBytes());
        int i14 = ((~991963093) & 1115884602) | ((~1115884602) & 991963093);
        int i15 = ((~(-2040748740)) & i14) | ((~i14) & (-2040748740));
        int iUU5 = qd.UU();
        String strVU = C0520zr.VU("C\b,*V", (short) (((~i15) & iUU5) | ((~iUU5) & i15)));
        int iUU6 = ZK.UU();
        int i16 = ((~155271516) & 1798311425) | ((~1798311425) & 155271516);
        String strGU = ServiceConnectionC0361kT.gU("nW", (short) (ZK.UU() ^ ((iUU6 | i16) & ((~iUU6) | (~i16)))));
        try {
            Class<?> cls = Class.forName(strVU);
            Field field = 0 != 0 ? cls.getField(strGU) : cls.getDeclaredField(strGU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        if (C0392od.bU(xzArr, (Set) obj) != (((~(-451226559)) & 451226558) | ((~451226558) & (-451226559)))) {
            i = (i + 12) - (i & 12);
            int i17 = 1005405926 ^ 754409678;
            String strKU = C0317gZ.KU("yl4ZY", (short) (GZ.UU() ^ ((i17 | 387606149) & ((~i17) | (~387606149)))));
            short sUU2 = (short) (C0478xe.UU() ^ ((((~237293327) & 1417479680) | ((~1417479680) & 237293327)) ^ (-1515832862)));
            int[] iArr2 = new int["\u0015}".length()];
            Xr xr2 = new Xr("\u0015}");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s3] = abstractC0283bUUU2.kj((sUU2 ^ s3) + abstractC0283bUUU2.bj(iHm2));
                s3 = (s3 & 1) + (s3 | 1);
            }
            String str = new String(iArr2, 0, s3);
            try {
                Class<?> cls2 = Class.forName(strKU);
                Field field2 = 0 != 0 ? cls2.getField(str) : cls2.getDeclaredField(str);
                field2.setAccessible(true);
                obj2 = field2.get(null);
            } catch (Throwable th2) {
                obj2 = null;
            }
            Ud udTsU = ybVar.TsU((UU) obj2);
            int i18 = (1348042920 | 1348071443) & ((~1348042920) | (~1348071443));
            int i19 = 1991115952 ^ 571496395;
            int i20 = (i19 | 1421742304) & ((~i19) | (~1421742304));
            int iUU7 = GZ.UU();
            short s4 = (short) (((~i18) & iUU7) | ((~iUU7) & i18));
            int iUU8 = GZ.UU();
            String strUU = C0290cX.uU("ob*EE", s4, (short) (((~i20) & iUU8) | ((~iUU8) & i20)));
            int i21 = ((1282059595 | 1057229054) & ((~1282059595) | (~1057229054))) ^ 1936652955;
            int iUU9 = ZK.UU();
            String strKU2 = C0470xS.kU("G2", (short) (((~i21) & iUU9) | ((~iUU9) & i21)));
            try {
                Class<?> cls3 = Class.forName(strUU);
                Field field3 = 0 != 0 ? cls3.getField(strKU2) : cls3.getDeclaredField(strKU2);
                field3.setAccessible(true);
                obj3 = field3.get(null);
            } catch (Throwable th3) {
                obj3 = null;
            }
            udTsU.LX((JK) obj3, null);
        }
        return (-1) - (((-1) - i) & ((-1) - i2));
    }

    public static boolean Ue(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int i = ((821875024 | 621763768) & ((~821875024) | (~621763768))) ^ (-368302748);
        int iUU = ZK.UU();
        int i2 = 162008578 ^ (-1809398009);
        int i3 = (iUU | i2) & ((~iUU) | (~i2));
        int iUU2 = Xe.UU();
        short s = (short) ((iUU2 | i) & ((~iUU2) | (~i)));
        short sUU = (short) (Xe.UU() ^ i3);
        int[] iArr = new int["YTQ\u0005\n".length()];
        Xr xr = new Xr("YTQ\u0005\n");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = (s & s2) + (s | s2);
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[s2] = abstractC0283bUUU.kj(i4 + sUU);
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
        }
        StringBuilder sbAppend = sb.append(new String(iArr, 0, s2)).append(str2);
        int iUU3 = Xe.UU() ^ (-430332756);
        int iUU4 = C0333iU.UU();
        return Pattern.matches(sbAppend.append(C0470xS.bU("\u0007\u000eU[X", (short) ((iUU4 | iUU3) & ((~iUU4) | (~iUU3))))).toString(), str);
    }

    public static HashSet Uzz() {
        HashSet hashSet = new HashSet();
        byte[] bArr = new byte[((~1413909084) & 1413909080) | ((~1413909080) & 1413909084)];
        // fill-array-data instruction
        bArr[0] = -33;
        bArr[1] = 44;
        bArr[2] = -26;
        bArr[3] = -85;
        hashSet.add(new XZ(bArr));
        int iUU = GZ.UU();
        byte[] bArr2 = new byte[((~768039535) & iUU) | ((~iUU) & 768039535)];
        // fill-array-data instruction
        bArr2[0] = 11;
        bArr2[1] = -54;
        bArr2[2] = -115;
        bArr2[3] = 100;
        hashSet.add(new XZ(bArr2));
        int i = ((~1528816163) & 243881625) | ((~243881625) & 1528816163);
        byte[] bArr3 = new byte[(i | 1435940030) & ((~i) | (~1435940030))];
        // fill-array-data instruction
        bArr3[0] = -64;
        bArr3[1] = -8;
        bArr3[2] = -27;
        bArr3[3] = -49;
        hashSet.add(new XZ(bArr3));
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v61, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v84, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v92, types: [int] */
    public static int VU(int i, yb ybVar) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        FileReader fileReader;
        ArrayList<String> arrayList = new ArrayList((1909323988 ^ 1433448858) ^ 616384698);
        int i2 = 1475471303 ^ (-1475446211);
        int iUU = KK.UU();
        try {
            fileReader = new FileReader(new File(C0520zr.VU("A2b\u007f\u0014\"J\u001dh~I*ns^", (short) (((~i2) & iUU) | ((~iUU) & i2)))));
        } catch (Throwable th) {
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.endsWith(ServiceConnectionC0361kT.gU("?\u0004~", (short) (KK.UU() ^ ((107461450 | (-107450589)) & ((~107461450) | (~(-107450589)))))))) {
                        int i3 = (1365989133 | 1365977201) & ((~1365989133) | (~1365977201));
                        int iUU2 = ZK.UU();
                        if (!line.contains(C0317gZ.KU("+nsll\\c$`\\T", (short) (((~i3) & iUU2) | ((~iUU2) & i3))))) {
                            if (!line.contains(C0300eb.QU("e\"\"\u001aa\u0014\u001e#\u001d\u0017\u0014^", (short) (KK.UU() ^ ((667306551 | (-667290675)) & ((~667306551) | (~(-667290675)))))))) {
                            }
                        }
                        arrayList.add(line);
                    }
                } finally {
                }
            }
            bufferedReader.close();
            fileReader.close();
            CRC32 crc32 = new CRC32();
            for (String str : arrayList) {
                int iLastIndexOf = str.lastIndexOf(583496995 ^ 583496972);
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = iLastIndexOf ^ i4;
                    i4 = (iLastIndexOf & i4) << 1;
                    iLastIndexOf = i5;
                }
                String strSubstring = str.substring(iLastIndexOf);
                try {
                    crc32.reset();
                    crc32.update(strSubstring.getBytes());
                    XZ xz = new XZ(C0303fH.vU((int) crc32.getValue()));
                    int i6 = (((~1033723365) & 2144875207) | ((~2144875207) & 1033723365)) ^ 1111828077;
                    int i7 = (881687854 | 881663959) & ((~881687854) | (~881663959));
                    int iUU3 = ZK.UU();
                    String strUU = C0290cX.uU("5(o\u00120", (short) ((iUU3 | i6) & ((~iUU3) | (~i6))), (short) (ZK.UU() ^ i7));
                    String strKU = C0470xS.kU("UD", (short) (C0333iU.UU() ^ ((1059396329 | 1059396360) & ((~1059396329) | (~1059396360)))));
                    try {
                        Class<?> cls = Class.forName(strUU);
                        Field field = 0 != 0 ? cls.getField(strKU) : cls.getDeclaredField(strKU);
                        field.setAccessible(true);
                        obj = field.get(null);
                    } catch (Throwable th2) {
                        obj = null;
                    }
                    if (((Set) obj).contains(xz)) {
                        C0241Nk c0241Nk = new C0241Nk(str);
                        if (c0241Nk.VU && c0241Nk.xU && c0241Nk.vU) {
                            i |= 516;
                            int i8 = (1298560463 | 1298557054) & ((~1298560463) | (~1298557054));
                            int i9 = 442432183 ^ 442401694;
                            int iUU4 = GZ.UU();
                            short s = (short) (((~i8) & iUU4) | ((~iUU4) & i8));
                            int iUU5 = GZ.UU();
                            short s2 = (short) ((iUU5 | i9) & ((~iUU5) | (~i9)));
                            int[] iArr = new int["}p8^]".length()];
                            Xr xr = new Xr("}p8^]");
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
                                int i13 = (s3 & iBj) + (s3 | iBj);
                                iArr[i10] = abstractC0283bUUU.kj((i13 & s2) + (i13 | s2));
                                int i14 = 1;
                                while (i14 != 0) {
                                    int i15 = i10 ^ i14;
                                    i14 = (i10 & i14) << 1;
                                    i10 = i15;
                                }
                            }
                            String str2 = new String(iArr, 0, i10);
                            short sUU = (short) (ZK.UU() ^ (((169334278 | 915932428) & ((~169334278) | (~915932428))) ^ 1016051010));
                            int[] iArr2 = new int["s^".length()];
                            Xr xr2 = new Xr("s^");
                            int i16 = 0;
                            while (xr2.zm()) {
                                int iHm2 = xr2.hm();
                                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                int i17 = (sUU & sUU) + (sUU | sUU);
                                iArr2[i16] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i17 & i16) + (i17 | i16)));
                                i16++;
                            }
                            String str3 = new String(iArr2, 0, i16);
                            try {
                                Class<?> cls2 = Class.forName(str2);
                                Field field2 = 0 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
                                field2.setAccessible(true);
                                obj2 = field2.get(null);
                            } catch (Throwable th3) {
                                obj2 = null;
                            }
                            Ud udTsU = ybVar.TsU((UU) obj2);
                            int i18 = 410990403 ^ 410995484;
                            int i19 = (101343670 | 101321473) & ((~101343670) | (~101321473));
                            int iUU6 = GZ.UU();
                            short s4 = (short) (((~i18) & iUU6) | ((~iUU6) & i18));
                            int iUU7 = GZ.UU();
                            short s5 = (short) ((iUU7 | i19) & ((~iUU7) | (~i19)));
                            int[] iArr3 = new int["oT\f\u000e\u0002".length()];
                            Xr xr3 = new Xr("oT\f\u000e\u0002");
                            int i20 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                                short s6 = C0495yd.UU[i20 % C0495yd.UU.length];
                                int i21 = s4 + s4;
                                int i22 = i20 * s5;
                                while (i22 != 0) {
                                    int i23 = i21 ^ i22;
                                    i22 = (i21 & i22) << 1;
                                    i21 = i23;
                                }
                                int i24 = s6 ^ i21;
                                while (iBj2 != 0) {
                                    int i25 = i24 ^ iBj2;
                                    iBj2 = (i24 & iBj2) << 1;
                                    i24 = i25;
                                }
                                iArr3[i20] = abstractC0283bUUU3.kj(i24);
                                i20++;
                            }
                            String str4 = new String(iArr3, 0, i20);
                            int i26 = (645398638 | (-645412285)) & ((~645398638) | (~(-645412285)));
                            int iUU8 = qd.UU();
                            short s7 = (short) (((~i26) & iUU8) | ((~iUU8) & i26));
                            int[] iArr4 = new int["GR".length()];
                            Xr xr4 = new Xr("GR");
                            short s8 = 0;
                            while (xr4.zm()) {
                                int iHm4 = xr4.hm();
                                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                iArr4[s8] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s7 | s8) & ((~s7) | (~s8))));
                                s8 = (s8 & 1) + (s8 | 1);
                            }
                            String str5 = new String(iArr4, 0, s8);
                            try {
                                Class<?> cls3 = Class.forName(str4);
                                Field field3 = 0 != 0 ? cls3.getField(str5) : cls3.getDeclaredField(str5);
                                field3.setAccessible(true);
                                obj3 = field3.get(null);
                            } catch (Throwable th4) {
                                obj3 = null;
                            }
                            udTsU.LX((JK) obj3, null);
                        }
                    }
                } catch (Exception e) {
                }
            }
            return i | 2;
        } finally {
        }
    }

    private static int XU(File file, int[][] iArr, XZ[] xzArr, int i, yb ybVar) {
        QZ qz;
        Object obj;
        Object obj2;
        try {
            qz = new QZ(file);
        } catch (Throwable th) {
        }
        try {
            if (!C0426rK.kU(qz, xzArr, iArr, qz.length()).isEmpty()) {
                i = (i + 69) - (i & 69);
                int i2 = ((~1368056346) & 966700527) | ((~966700527) & 1368056346);
                String strPU = QS.PU("</v\u001d\u001c", (short) (ZK.UU() ^ ((i2 | 1746143928) & ((~i2) | (~1746143928)))));
                int i3 = (((~72158800) & 1531372574) | ((~1531372574) & 72158800)) ^ (-1594607388);
                int iUU = KK.UU();
                String strXU = Lq.xU("!=", (short) ((iUU | i3) & ((~iUU) | (~i3))));
                try {
                    Class<?> cls = Class.forName(strPU);
                    Field field = 0 != 0 ? cls.getField(strXU) : cls.getDeclaredField(strXU);
                    field.setAccessible(true);
                    obj = field.get(null);
                } catch (Throwable th2) {
                    obj = null;
                }
                Ud udTsU = ybVar.TsU((UU) obj);
                int i4 = ((~917812021) & 917815590) | ((~917815590) & 917812021);
                int i5 = (1340499115 | 1340474893) & ((~1340499115) | (~1340474893));
                int iUU2 = ZK.UU();
                String strPU2 = LX.pU("gSA\u001a\u001d", (short) (((~i4) & iUU2) | ((~iUU2) & i4)), (short) (ZK.UU() ^ i5));
                int i6 = ((~1356755679) & 1468511019) | ((~1468511019) & 1356755679);
                String strUU = C0470xS.UU("\u0017\u001c", (short) (C0478xe.UU() ^ (((~(-123317138)) & i6) | ((~i6) & (-123317138)))));
                try {
                    Class<?> cls2 = Class.forName(strPU2);
                    Field field2 = 0 != 0 ? cls2.getField(strUU) : cls2.getDeclaredField(strUU);
                    field2.setAccessible(true);
                    obj2 = field2.get(null);
                } catch (Throwable th3) {
                    obj2 = null;
                }
                udTsU.LX((JK) obj2, null);
            }
            qz.close();
            return i;
        } finally {
        }
    }

    public static int Yzz() {
        int iUU = KK.UU();
        int i = (2090665712 | 1793445525) & ((~2090665712) | (~1793445525));
        return ((~i) & iUU) | ((~iUU) & i);
    }

    public static XZ[] bzz() {
        return new XZ[0];
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.lang.Throwable] */
    public static int gU(int i, yb ybVar) {
        Object obj;
        Object obj2;
        Object obj3;
        int iFk = i;
        if (C0350jg.vU()) {
            return iFk;
        }
        try {
            int i2 = 508305886 ^ 478517895;
            int i3 = (i2 | (-46762776)) & ((~i2) | (~(-46762776)));
            int iUU = C0478xe.UU();
            short s = (short) ((iUU | i3) & ((~iUU) | (~i3)));
            int[] iArr = new int["^Q\u0019;Y".length()];
            Xr xr = new Xr("^Q\u0019;Y");
            int i4 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i5 = (s & s) + (s | s);
                int i6 = i4;
                while (i6 != 0) {
                    int i7 = i5 ^ i6;
                    i6 = (i5 & i6) << 1;
                    i5 = i7;
                }
                iArr[i4] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                i4 = (i4 & 1) + (i4 | 1);
            }
            String str = new String(iArr, 0, i4);
            int i8 = (529999801 | 790587007) & ((~529999801) | (~790587007));
            int i9 = ((~(-814224619)) & i8) | ((~i8) & (-814224619));
            int iUU2 = KK.UU();
            short s2 = (short) ((iUU2 | i9) & ((~iUU2) | (~i9)));
            int[] iArr2 = new int["\u0016\n".length()];
            Xr xr2 = new Xr("\u0016\n");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i10 = s2 ^ s3;
                while (iBj2 != 0) {
                    int i11 = i10 ^ iBj2;
                    iBj2 = (i10 & iBj2) << 1;
                    i10 = i11;
                }
                iArr2[s3] = abstractC0283bUUU2.kj(i10);
                int i12 = 1;
                while (i12 != 0) {
                    int i13 = s3 ^ i12;
                    i12 = (s3 & i12) << 1;
                    s3 = i13 == true ? 1 : 0;
                }
            }
            String str2 = new String(iArr2, 0, s3);
            try {
                Class<?> cls = Class.forName(str);
                Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
                field.setAccessible(true);
                obj = field.get(null);
            } catch (Throwable th) {
                obj = null;
            }
            int iIntValue = ((Integer) obj).intValue();
            int i14 = ((~(-825799759)) & 825791632) | ((~825791632) & (-825799759));
            short sUU = (short) (Bf.UU() ^ (1937976906 ^ (-1937970989)));
            int iUU3 = Bf.UU();
            short s4 = (short) ((iUU3 | i14) & ((~iUU3) | (~i14)));
            int[] iArr3 = new int["\\O\u00179W".length()];
            Xr xr3 = new Xr("\\O\u00179W");
            int i15 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                short s5 = sUU;
                int i16 = i15;
                while (i16 != 0) {
                    int i17 = s5 ^ i16;
                    i16 = (s5 & i16) << 1;
                    s5 = i17 == true ? 1 : 0;
                }
                iArr3[i15] = abstractC0283bUUU3.kj(((s5 & iBj3) + (s5 | iBj3)) - s4);
                i15 = (i15 & 1) + (i15 | 1);
            }
            String str3 = new String(iArr3, 0, i15);
            int i18 = (1243166821 | (-1243163258)) & ((~1243166821) | (~(-1243163258)));
            int iUU4 = Xe.UU();
            String strKU = C0470xS.kU("\t\n", (short) ((iUU4 | i18) & ((~iUU4) | (~i18))));
            try {
                Class<?> cls2 = Class.forName(str3);
                Field field2 = 0 != 0 ? cls2.getField(strKU) : cls2.getDeclaredField(strKU);
                field2.setAccessible(true);
                obj2 = field2.get(null);
            } catch (Throwable th2) {
                obj2 = null;
            }
            int iIntValue2 = ((Integer) obj2).intValue();
            int i19 = ((~537438384) & 1763969256) | ((~1763969256) & 537438384);
            int i20 = ((~1227666813) & i19) | ((~i19) & 1227666813);
            int i21 = ((~943170134) & 1857440041) | ((~1857440041) & 943170134);
            int i22 = ((~1451332509) & i21) | ((~i21) & 1451332509);
            int iUU5 = ZK.UU();
            short s6 = (short) (((~i20) & iUU5) | ((~iUU5) & i20));
            short sUU2 = (short) (ZK.UU() ^ i22);
            int[] iArr4 = new int["|o7Yw".length()];
            Xr xr4 = new Xr("|o7Yw");
            int i23 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                int i24 = (s6 & i23) + (s6 | i23);
                int i25 = (i24 & iBj4) + (i24 | iBj4);
                iArr4[i23] = abstractC0283bUUU4.kj((i25 & sUU2) + (i25 | sUU2));
                i23++;
            }
            String str4 = new String(iArr4, 0, i23);
            int i26 = 1008330967 ^ (-1008334559);
            int iUU6 = C0478xe.UU();
            short s7 = (short) (((~i26) & iUU6) | ((~iUU6) & i26));
            int[] iArr5 = new int["uU".length()];
            Xr xr5 = new Xr("uU");
            int i27 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr5[i27] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((s7 + s7) + i27));
                i27 = (i27 & 1) + (i27 | 1);
            }
            String str5 = new String(iArr5, 0, i27);
            try {
                Class<?> cls3 = Class.forName(str4);
                Field field3 = 0 != 0 ? cls3.getField(str5) : cls3.getDeclaredField(str5);
                field3.setAccessible(true);
                obj3 = field3.get(null);
            } catch (Throwable th3) {
                obj3 = null;
            }
            ZZ zz = new ZZ(iFk, ybVar, iIntValue, iIntValue2, (int[]) obj3);
            zz.setPriority((2083279288 | 2083279282) & ((~2083279288) | (~2083279282)));
            zz.start();
            zz.join();
            iFk = zz.fk();
        } catch (Exception e) {
        }
        return (-1) - (((-1) - iFk) & ((-1) - 2));
    }

    public static HashSet gzz() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Throwable] */
    private static boolean iU(String str) throws IOException {
        Object obj;
        String[] strArrQU = VL.QU(str);
        if (strArrQU == null || strArrQU.length < 1) {
            return false;
        }
        int iUU = ZK.UU();
        int i = 1711230225 ^ (-126778869);
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int i3 = (((~502376612) & 680798237) | ((~680798237) & 502376612)) ^ (-895874157);
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        short sUU = (short) (qd.UU() ^ i3);
        int[] iArr = new int["9,s\u00164".length()];
        Xr xr = new Xr("9,s\u00164");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i5 = i4;
            while (i5 != 0) {
                int i6 = s2 ^ i5;
                i5 = (s2 & i5) << 1;
                s2 = i6 == true ? 1 : 0;
            }
            while (iBj != 0) {
                int i7 = s2 ^ iBj;
                iBj = (s2 & iBj) << 1;
                s2 = i7 == true ? 1 : 0;
            }
            iArr[i4] = abstractC0283bUUU.kj(s2 - sUU);
            i4 = (i4 & 1) + (i4 | 1);
        }
        String str2 = new String(iArr, 0, i4);
        int iUU3 = ZK.UU() ^ (-1651579976);
        int iUU4 = qd.UU();
        String strKU = C0470xS.kU("/\r", (short) (((~iUU3) & iUU4) | ((~iUU4) & iUU3)));
        try {
            Class<?> cls = Class.forName(str2);
            Field field = 0 != 0 ? cls.getField(strKU) : cls.getDeclaredField(strKU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        String[] strArr = (String[]) obj;
        int length = strArr.length;
        int i8 = 0;
        while (i8 < length) {
            if (Ue(strArrQU[0].toLowerCase(), strArr[i8])) {
                return true;
            }
            int i9 = 1;
            while (i9 != 0) {
                int i10 = i8 ^ i9;
                i9 = (i8 & i9) << 1;
                i8 = i10;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v106, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v117, types: [int] */
    /* JADX WARN: Type inference failed for: r0v93, types: [java.lang.Throwable] */
    public static int kU(int i, yb ybVar) throws JSONException, IOException {
        Object obj;
        Object obj2;
        String strGU = GU();
        if (strGU != null) {
            StringBuilder sb = new StringBuilder();
            int i2 = 205638282 ^ 205636299;
            int iUU = GZ.UU();
            int i3 = (iUU | 768044148) & ((~iUU) | (~768044148));
            int iUU2 = ZK.UU();
            short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
            int iUU3 = ZK.UU();
            short s2 = (short) ((iUU3 | i3) & ((~iUU3) | (~i3)));
            int[] iArr = new int["\\L7eB>".length()];
            Xr xr = new Xr("\\L7eB>");
            int i4 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i5 = i4 * s2;
                iArr[i4] = abstractC0283bUUU.kj(iBj - (((~s) & i5) | ((~i5) & s)));
                i4++;
            }
            StringBuilder sbAppend = sb.append(new String(iArr, 0, i4)).append(strGU);
            int iUU4 = qd.UU();
            int i6 = 1653104677 ^ (-1189001120);
            int i7 = ((~i6) & iUU4) | ((~iUU4) & i6);
            int i8 = ((~(-1821998443)) & 1821987672) | ((~1821987672) & (-1821998443));
            int iUU5 = qd.UU();
            short s3 = (short) (((~i7) & iUU5) | ((~iUU5) & i7));
            int iUU6 = qd.UU();
            String[] strArrQU = VL.QU(sbAppend.append(C0368kv.BU("\u0012WYG[]\\", s3, (short) (((~i8) & iUU6) | ((~iUU6) & i8)))).toString());
            if (strArrQU != null) {
                int length = strArrQU.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        break;
                    }
                    String str = strArrQU[i9];
                    String lowerCase = str.toLowerCase();
                    int iUU7 = GZ.UU();
                    int i10 = 90873839 ^ (-682485029);
                    int i11 = ((~i10) & iUU7) | ((~iUU7) & i10);
                    int iUU8 = Bf.UU();
                    if (lowerCase.contains(QS.PU("\u001d\u000f\u001a\u0011", (short) (((~i11) & iUU8) | ((~iUU8) & i11))))) {
                        int i12 = (1559654693 | (-1559644114)) & ((~1559654693) | (~(-1559644114)));
                        int iUU9 = qd.UU();
                        String strTrim = str.split(Lq.xU(JWKParameterNames.RSA_SECOND_PRIME_FACTOR, (short) ((iUU9 | i12) & ((~iUU9) | (~i12)))))[1].trim();
                        String lowerCase2 = strTrim.toLowerCase();
                        int i13 = (946501045 | 1783354294) & ((~946501045) | (~1783354294));
                        int i14 = ((~1377935994) & i13) | ((~i13) & 1377935994);
                        int i15 = (700404124 | 700399608) & ((~700404124) | (~700399608));
                        short sUU = (short) (C0333iU.UU() ^ i14);
                        short sUU2 = (short) (C0333iU.UU() ^ i15);
                        int[] iArr2 = new int["wdt\"W^".length()];
                        Xr xr2 = new Xr("wdt\"W^");
                        short s4 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
                            int i16 = s4 * sUU2;
                            int i17 = (i16 & sUU) + (i16 | sUU);
                            iArr2[s4] = abstractC0283bUUU2.kj(iBj2 - ((s5 | i17) & ((~s5) | (~i17))));
                            int i18 = 1;
                            while (i18 != 0) {
                                int i19 = s4 ^ i18;
                                i18 = (s4 & i18) << 1;
                                s4 = i19 == true ? 1 : 0;
                            }
                        }
                        if (!lowerCase2.contains(new String(iArr2, 0, s4))) {
                            String lowerCase3 = strTrim.toLowerCase();
                            short sUU3 = (short) (C0478xe.UU() ^ (Xe.UU() ^ (((~1272258284) & 1383269925) | ((~1383269925) & 1272258284))));
                            int[] iArr3 = new int["\u0006z\u0004\n".length()];
                            Xr xr3 = new Xr("\u0006z\u0004\n");
                            short s6 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                iArr3[s6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (sUU3 + s6));
                                s6 = (s6 & 1) + (s6 | 1);
                            }
                            if (!lowerCase3.contains(new String(iArr3, 0, s6))) {
                                i = (-1) - (((-1) - i) & ((-1) - 36));
                                int iUU10 = KK.UU();
                                int i20 = ((~(-662870959)) & 838485716) | ((~838485716) & (-662870959));
                                int i21 = ((~i20) & iUU10) | ((~iUU10) & i20);
                                int iUU11 = GZ.UU() ^ (1421118853 ^ (-2037643847));
                                int iUU12 = Bf.UU();
                                String strXU = ServiceConnectionC0361kT.XU(" \u0015^\u0007\b", (short) ((iUU12 | i21) & ((~iUU12) | (~i21))), (short) (Bf.UU() ^ iUU11));
                                int i22 = 1824351166 ^ (-1824335205);
                                int i23 = (499922756 | 1117034919) & ((~499922756) | (~1117034919));
                                int i24 = (i23 | (-1599650464)) & ((~i23) | (~(-1599650464)));
                                int iUU13 = qd.UU();
                                short s7 = (short) ((iUU13 | i22) & ((~iUU13) | (~i22)));
                                int iUU14 = qd.UU();
                                String strJU = TL.JU("D\t", s7, (short) ((iUU14 | i24) & ((~iUU14) | (~i24))));
                                try {
                                    Class<?> cls = Class.forName(strXU);
                                    Field field = 0 != 0 ? cls.getField(strJU) : cls.getDeclaredField(strJU);
                                    field.setAccessible(true);
                                    obj = field.get(null);
                                } catch (Throwable th) {
                                    obj = null;
                                }
                                Ud udTsU = ybVar.TsU((UU) obj);
                                int i25 = (1240382920 | (-1240394879)) & ((~1240382920) | (~(-1240394879)));
                                int iUU15 = Bf.UU();
                                String strVU = C0520zr.VU("b$\u000bC\u0015", (short) ((iUU15 | i25) & ((~iUU15) | (~i25))));
                                String strGU2 = ServiceConnectionC0361kT.gU("\u0015r", (short) (qd.UU() ^ (265306344 ^ (-265292136))));
                                try {
                                    Class<?> cls2 = Class.forName(strVU);
                                    Field field2 = 0 != 0 ? cls2.getField(strGU2) : cls2.getDeclaredField(strGU2);
                                    field2.setAccessible(true);
                                    obj2 = field2.get(null);
                                } catch (Throwable th2) {
                                    obj2 = null;
                                }
                                udTsU.LX((JK) obj2, null);
                            }
                        }
                    }
                    int i26 = 1;
                    while (i26 != 0) {
                        int i27 = i9 ^ i26;
                        i26 = (i9 & i26) << 1;
                        i9 = i27;
                    }
                }
            }
        }
        return (i + 2) - (i & 2);
    }

    public static int[] ozz() {
        return new int[0];
    }

    public static void qU() throws Throwable {
        if (C0350jg.vU()) {
            return;
        }
        yb ybVar = new yb();
        int iUU = Xe.UU();
        int i = 1668442853 ^ (-2060717899);
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = ZK.UU();
        Class<?> cls = Class.forName(C0317gZ.KU("RE\r/M", (short) (((~i2) & iUU2) | ((~iUU2) & i2))));
        int iUU3 = qd.UU();
        int i3 = 321554417 ^ 930895886;
        Class<?>[] clsArr = new Class[((~i3) & iUU3) | ((~iUU3) & i3)];
        clsArr[0] = Integer.TYPE;
        int iUU4 = qd.UU();
        int i4 = (601434926 | (-126849842)) & ((~601434926) | (~(-126849842)));
        clsArr[1] = Class.forName(C0300eb.QU("\u0019\fW\"\u0006", (short) (Bf.UU() ^ ((iUU4 | i4) & ((~iUU4) | (~i4))))));
        Object[] objArr = new Object[(1592555164 | 1592555166) & ((~1592555164) | (~1592555166))];
        objArr[0] = 0;
        objArr[1] = ybVar;
        int i5 = 911838641 ^ 1145649322;
        int i6 = (i5 | (-1913706771)) & ((~i5) | (~(-1913706771)));
        int iUU5 = ZK.UU();
        int i7 = (79714208 | (-1722908184)) & ((~79714208) | (~(-1722908184)));
        int i8 = ((~i7) & iUU5) | ((~iUU5) & i7);
        short sUU = (short) (Bf.UU() ^ i6);
        int iUU6 = Bf.UU();
        Method declaredMethod = cls.getDeclaredMethod(C0290cX.uU("\u001fz", sUU, (short) ((iUU6 | i8) & ((~iUU6) | (~i8)))), clsArr);
        try {
            declaredMethod.setAccessible(true);
            if ((((Integer) declaredMethod.invoke(null, objArr)).intValue() & 4) <= 0) {
                String strBU = C0470xS.bU("^S\u001dGK", (short) (KK.UU() ^ (((~(-2061518381)) & 2061505699) | ((~2061505699) & (-2061518381)))));
                int i9 = 978534875 ^ (-978537704);
                int i10 = 1050364378 ^ (-1050355303);
                int iUU7 = Xe.UU();
                short s = (short) (((~i9) & iUU7) | ((~iUU7) & i9));
                int iUU8 = Xe.UU();
                Kq.kU(strBU, XW.jU(".K", s, (short) (((~i10) & iUU8) | ((~iUU8) & i10))));
                return;
            }
            int i11 = ((~391175035) & 87983282) | ((~87983282) & 391175035);
            int i12 = (i11 | (-309227381)) & ((~i11) | (~(-309227381)));
            int iUU9 = C0478xe.UU();
            short s2 = (short) (((~i12) & iUU9) | ((~iUU9) & i12));
            int[] iArr = new int["mzy;qwy\u007fs\b\u0007\u000b\n\fFz\r\u0014}\fL`\u0013\u001a\u0004\u0012l\u0007\u0015\f\u0015\u000f\u001d".length()];
            Xr xr = new Xr("mzy;qwy\u007fs\b\u0007\u000b\n\fFz\r\u0014}\fL`\u0013\u001a\u0004\u0012l\u0007\u0015\f\u0015\u000f\u001d");
            int i13 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = s2;
                int i14 = s2;
                while (i14 != 0) {
                    int i15 = s3 ^ i14;
                    i14 = (s3 & i14) << 1;
                    s3 = i15 == true ? 1 : 0;
                }
                int i16 = (s3 & s2) + (s3 | s2);
                iArr[i13] = abstractC0283bUUU.kj(iBj - ((i16 & i13) + (i16 | i13)));
                i13 = (i13 & 1) + (i13 | 1);
            }
            String str = new String(iArr, 0, i13);
            int i17 = ((~(-282355800)) & 282329880) | ((~282329880) & (-282355800));
            short sUU2 = (short) (qd.UU() ^ ((603288816 ^ 2038533459) ^ (-1517594334)));
            short sUU3 = (short) (qd.UU() ^ i17);
            int[] iArr2 = new int["\u007f\u000e\rm\n\t\r|z".length()];
            Xr xr2 = new Xr("\u007f\u000e\rm\n\t\r|z");
            int i18 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i19 = (sUU2 & i18) + (sUU2 | i18);
                int i20 = (i19 & iBj2) + (i19 | iBj2);
                int i21 = sUU3;
                while (i21 != 0) {
                    int i22 = i20 ^ i21;
                    i21 = (i20 & i21) << 1;
                    i20 = i22;
                }
                iArr2[i18] = abstractC0283bUUU2.kj(i20);
                i18++;
            }
            Kq.kU(str, new String(iArr2, 0, i18));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static int tzz() {
        return (2143212977 | 2143213086) & ((~2143212977) | (~2143213086));
    }

    public static String uU() {
        return C0470xS.UU("\u0016\u000bTx\u0019", (short) (Xe.UU() ^ (462819619 ^ (-462845187))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v106, types: [int] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v87, types: [java.lang.Throwable] */
    public static int vU(int i, yb ybVar) throws JSONException {
        Object obj;
        Object obj2;
        int iMyPid = Process.myPid();
        StringBuilder sb = new StringBuilder();
        int i2 = ((1677486268 | 599349309) & ((~1677486268) | (~599349309))) ^ 1078291498;
        short sUU = (short) (ZK.UU() ^ (784904930 ^ 784908471));
        int iUU = ZK.UU();
        short s = (short) ((iUU | i2) & ((~iUU) | (~i2)));
        int[] iArr = new int["Pr\u0010=4/".length()];
        Xr xr = new Xr("Pr\u0010=4/");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i3 % C0495yd.UU.length];
            short s3 = sUU;
            int i4 = sUU;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
            int i6 = i3 * s;
            int i7 = (s3 & i6) + (s3 | i6);
            int i8 = ((~i7) & s2) | ((~s2) & i7);
            while (iBj != 0) {
                int i9 = i8 ^ iBj;
                iBj = (i8 & iBj) << 1;
                i8 = i9;
            }
            iArr[i3] = abstractC0283bUUU.kj(i8);
            i3++;
        }
        StringBuilder sbAppend = sb.append(new String(iArr, 0, i3)).append(iMyPid);
        int i10 = (1111141585 | 1745365342) & ((~1111141585) | (~1745365342));
        File[] fileArrListFiles = new File(sbAppend.append(uq.vU("_$\u0014%\u0018Z", (short) (GZ.UU() ^ (((~707979937) & i10) | ((~i10) & 707979937))))).toString()).listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                StringBuilder sbAppend2 = new StringBuilder().append(fileArrListFiles[i11].getAbsolutePath());
                int iUU2 = qd.UU();
                int i12 = 760576186 ^ 760555708;
                short sUU2 = (short) (ZK.UU() ^ ((iUU2 | 609649439) & ((~iUU2) | (~609649439))));
                int iUU3 = ZK.UU();
                if (iU(sbAppend2.append(LK.qU("gq\u001dr\ff\r", sUU2, (short) ((iUU3 | i12) & ((~iUU3) | (~i12))))).toString())) {
                    i |= 2052;
                    int iUU4 = C0478xe.UU();
                    int i13 = ((~(-239374760)) & iUU4) | ((~iUU4) & (-239374760));
                    int i14 = 1777272010 ^ 1419881485;
                    int i15 = ((~(-1028578798)) & i14) | ((~i14) & (-1028578798));
                    short sUU3 = (short) (KK.UU() ^ i13);
                    int iUU5 = KK.UU();
                    short s4 = (short) (((~i15) & iUU5) | ((~iUU5) & i15));
                    int[] iArr2 = new int["NC\r56".length()];
                    Xr xr2 = new Xr("NC\r56");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[s5] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (sUU3 + s5)) - s4);
                        s5 = (s5 & 1) + (s5 | 1);
                    }
                    String str = new String(iArr2, 0, s5);
                    int i16 = ((~(-927605872)) & 927610673) | ((~927610673) & (-927605872));
                    int iUU6 = qd.UU();
                    short s6 = (short) (((~i16) & iUU6) | ((~iUU6) & i16));
                    int[] iArr3 = new int["!\n".length()];
                    Xr xr3 = new Xr("!\n");
                    int i17 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        short s7 = s6;
                        int i18 = s6;
                        while (i18 != 0) {
                            int i19 = s7 ^ i18;
                            i18 = (s7 & i18) << 1;
                            s7 = i19 == true ? 1 : 0;
                        }
                        int i20 = s6;
                        while (i20 != 0) {
                            int i21 = s7 ^ i20;
                            i20 = (s7 & i20) << 1;
                            s7 = i21 == true ? 1 : 0;
                        }
                        int i22 = i17;
                        while (i22 != 0) {
                            int i23 = s7 ^ i22;
                            i22 = (s7 & i22) << 1;
                            s7 = i23 == true ? 1 : 0;
                        }
                        iArr3[i17] = abstractC0283bUUU3.kj((s7 & iBj2) + (s7 | iBj2));
                        i17++;
                    }
                    String str2 = new String(iArr3, 0, i17);
                    try {
                        Class<?> cls = Class.forName(str);
                        Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
                        field.setAccessible(true);
                        obj = field.get(null);
                    } catch (Throwable th) {
                        obj = null;
                    }
                    Ud udTsU = ybVar.TsU((UU) obj);
                    int i24 = 1559310094 ^ 1680573586;
                    String strXU = Lq.xU("\u000b,%cv", (short) (ZK.UU() ^ ((i24 | 953869123) & ((~i24) | (~953869123)))));
                    int i25 = ((~1902258856) & 237629073) | ((~237629073) & 1902258856);
                    int i26 = ((~(-2135654521)) & i25) | ((~i25) & (-2135654521));
                    int i27 = ((116132355 | 523944974) & ((~116132355) | (~523944974))) ^ (-433517946);
                    int iUU7 = qd.UU();
                    short s8 = (short) (((~i26) & iUU7) | ((~iUU7) & i26));
                    int iUU8 = qd.UU();
                    String strPU = LX.pU("t<", s8, (short) (((~i27) & iUU8) | ((~iUU8) & i27)));
                    try {
                        Class<?> cls2 = Class.forName(strXU);
                        Field field2 = 0 != 0 ? cls2.getField(strPU) : cls2.getDeclaredField(strPU);
                        field2.setAccessible(true);
                        obj2 = field2.get(null);
                    } catch (Throwable th2) {
                        obj2 = null;
                    }
                    udTsU.LX((JK) obj2, null);
                } else {
                    i11 = (i11 & 1) + (i11 | 1);
                }
            }
        }
        return (i + 2) - (i & 2);
    }

    public static int xU(int i, yb ybVar) throws Throwable {
        int iUU = C0333iU.UU();
        int i2 = 1248342351 ^ (-1924973773);
        int i3 = (iUU | i2) & ((~iUU) | (~i2));
        int iUU2 = ZK.UU();
        int i4 = ((~1201610505) & 636372227) | ((~636372227) & 1201610505);
        int i5 = (iUU2 | i4) & ((~iUU2) | (~i4));
        int iUU3 = C0333iU.UU();
        short s = (short) ((iUU3 | i3) & ((~iUU3) | (~i3)));
        short sUU = (short) (C0333iU.UU() ^ i5);
        int[] iArr = new int["7*q\u00142".length()];
        Xr xr = new Xr("7*q\u00142");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(((s + s2) + abstractC0283bUUU.bj(iHm)) - sUU);
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
        }
        Class<?> cls = Class.forName(new String(iArr, 0, s2));
        int iUU4 = qd.UU();
        int i8 = ((~1663060476) & 1198953987) | ((~1198953987) & 1663060476);
        Class<?>[] clsArr = new Class[(iUU4 | i8) & ((~iUU4) | (~i8))];
        clsArr[0] = Integer.TYPE;
        int i9 = (737474431 | 184114107) & ((~737474431) | (~184114107));
        int i10 = (i9 | 554539083) & ((~i9) | (~554539083));
        int iUU5 = GZ.UU();
        short s3 = (short) ((iUU5 | i10) & ((~iUU5) | (~i10)));
        int[] iArr2 = new int["<1zG1".length()];
        Xr xr2 = new Xr("<1zG1");
        int i11 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i12 = (s3 & s3) + (s3 | s3);
            int i13 = s3;
            while (i13 != 0) {
                int i14 = i12 ^ i13;
                i13 = (i12 & i13) << 1;
                i12 = i14;
            }
            iArr2[i11] = abstractC0283bUUU2.kj(iBj - ((i12 & i11) + (i12 | i11)));
            int i15 = 1;
            while (i15 != 0) {
                int i16 = i11 ^ i15;
                i15 = (i11 & i15) << 1;
                i11 = i16;
            }
        }
        clsArr[1] = Class.forName(new String(iArr2, 0, i11));
        Object[] objArr = new Object[(1524416888 | 1524416890) & ((~1524416888) | (~1524416890))];
        objArr[0] = Integer.valueOf(i);
        objArr[1] = ybVar;
        int iUU6 = C0478xe.UU();
        int i17 = (392817565 ^ 601414654) ^ 884028200;
        short sUU2 = (short) (C0333iU.UU() ^ ((iUU6 | 239392357) & ((~iUU6) | (~239392357))));
        int iUU7 = C0333iU.UU();
        short s4 = (short) ((iUU7 | i17) & ((~iUU7) | (~i17)));
        int[] iArr3 = new int["yf".length()];
        Xr xr3 = new Xr("yf");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s5] = abstractC0283bUUU3.kj(sUU2 + s5 + abstractC0283bUUU3.bj(iHm3) + s4);
            int i18 = 1;
            while (i18 != 0) {
                int i19 = s5 ^ i18;
                i18 = (s5 & i18) << 1;
                s5 = i19 == true ? 1 : 0;
            }
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr3, 0, s5), clsArr);
        try {
            declaredMethod.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod.invoke(null, objArr)).intValue();
            int i20 = 1720266292 ^ (-1720287199);
            int iUU8 = qd.UU();
            Class<?> cls2 = Class.forName(C0470xS.bU("\r\u0002Ko\u0010", (short) ((iUU8 | i20) & ((~iUU8) | (~i20)))));
            Class<?>[] clsArr2 = new Class[(1019790641 | 1019790643) & ((~1019790641) | (~1019790643))];
            clsArr2[0] = Integer.TYPE;
            int i21 = ((~225677755) & 1749308643) | ((~1749308643) & 225677755);
            int i22 = (i21 | 1698160156) & ((~i21) | (~1698160156));
            int i23 = (1575495273 | 175863018) & ((~1575495273) | (~175863018));
            int i24 = (i23 | 1469265103) & ((~i23) | (~1469265103));
            int iUU9 = C0333iU.UU();
            short s6 = (short) ((iUU9 | i22) & ((~iUU9) | (~i22)));
            int iUU10 = C0333iU.UU();
            clsArr2[1] = Class.forName(XW.jU("ml7\u001e/", s6, (short) ((iUU10 | i24) & ((~iUU10) | (~i24)))));
            int i25 = 947572644 ^ 1687540195;
            Object[] objArr2 = new Object[((~1559174725) & i25) | ((~i25) & 1559174725)];
            objArr2[0] = Integer.valueOf(iIntValue);
            objArr2[1] = ybVar;
            int i26 = 414969143 ^ (-414958956);
            int iUU11 = Bf.UU();
            short s7 = (short) (((~i26) & iUU11) | ((~iUU11) & i26));
            int[] iArr4 = new int["\\]".length()];
            Xr xr4 = new Xr("\\]");
            int i27 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                iArr4[i27] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((~i27) & s7) | ((~s7) & i27)));
                i27 = (i27 & 1) + (i27 | 1);
            }
            Method declaredMethod2 = cls2.getDeclaredMethod(new String(iArr4, 0, i27), clsArr2);
            try {
                declaredMethod2.setAccessible(true);
                int iIntValue2 = ((Integer) declaredMethod2.invoke(null, objArr2)).intValue();
                int i28 = 715828495 ^ 1419220320;
                int i29 = ((~(-2117942216)) & i28) | ((~i28) & (-2117942216));
                int i30 = ((~(-263587841)) & 263606753) | ((~263606753) & (-263587841));
                int iUU12 = Bf.UU();
                short s8 = (short) (((~i29) & iUU12) | ((~iUU12) & i29));
                short sUU3 = (short) (Bf.UU() ^ i30);
                int[] iArr5 = new int["Wd*c\u007f".length()];
                Xr xr5 = new Xr("Wd*c\u007f");
                short s9 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj2 = abstractC0283bUUU5.bj(iHm5);
                    int i31 = s9 * sUU3;
                    iArr5[s9] = abstractC0283bUUU5.kj(iBj2 - (((~s8) & i31) | ((~i31) & s8)));
                    int i32 = 1;
                    while (i32 != 0) {
                        int i33 = s9 ^ i32;
                        i32 = (s9 & i32) << 1;
                        s9 = i33 == true ? 1 : 0;
                    }
                }
                Class<?> cls3 = Class.forName(new String(iArr5, 0, s9));
                int i34 = ((~1972017551) & 1179863605) | ((~1179863605) & 1972017551);
                Class<?>[] clsArr3 = new Class[(i34 | 869913528) & ((~i34) | (~869913528))];
                clsArr3[0] = Integer.TYPE;
                int i35 = ((1502103996 | 1624925814) & ((~1502103996) | (~1624925814))) ^ (-961705420);
                int i36 = ((~(-1928902519)) & 1928910061) | ((~1928910061) & (-1928902519));
                short sUU4 = (short) (qd.UU() ^ i35);
                int iUU13 = qd.UU();
                short s10 = (short) (((~i36) & iUU13) | ((~iUU13) & i36));
                int[] iArr6 = new int["\f\u0001J\u0017\u0001".length()];
                Xr xr6 = new Xr("\f\u0001J\u0017\u0001");
                int i37 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    iArr6[i37] = abstractC0283bUUU6.kj((abstractC0283bUUU6.bj(iHm6) - ((sUU4 & i37) + (sUU4 | i37))) - s10);
                    i37++;
                }
                clsArr3[1] = Class.forName(new String(iArr6, 0, i37));
                int i38 = (936630581 | 138685831) & ((~936630581) | (~138685831));
                Object[] objArr3 = new Object[(i38 | 1066923184) & ((~i38) | (~1066923184))];
                objArr3[0] = Integer.valueOf(iIntValue2);
                objArr3[1] = ybVar;
                int i39 = 1378332203 ^ (-1378350105);
                int iUU14 = qd.UU();
                short s11 = (short) ((iUU14 | i39) & ((~iUU14) | (~i39)));
                int[] iArr7 = new int["Z^".length()];
                Xr xr7 = new Xr("Z^");
                int i40 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    int i41 = s11 + s11;
                    iArr7[i40] = abstractC0283bUUU7.kj((i41 & s11) + (i41 | s11) + i40 + abstractC0283bUUU7.bj(iHm7));
                    i40++;
                }
                Method declaredMethod3 = cls3.getDeclaredMethod(new String(iArr7, 0, i40), clsArr3);
                try {
                    declaredMethod3.setAccessible(true);
                    int iIntValue3 = ((Integer) declaredMethod3.invoke(null, objArr3)).intValue();
                    int i42 = 855564980 ^ (-855565614);
                    int iUU15 = Bf.UU();
                    short s12 = (short) ((iUU15 | i42) & ((~iUU15) | (~i42)));
                    int[] iArr8 = new int["\u0014Oku\u000f".length()];
                    Xr xr8 = new Xr("\u0014Oku\u000f");
                    int i43 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        int i44 = (s12 & s12) + (s12 | s12);
                        iArr8[i43] = abstractC0283bUUU8.kj((C0495yd.UU[i43 % C0495yd.UU.length] ^ ((i44 & i43) + (i44 | i43))) + abstractC0283bUUU8.bj(iHm8));
                        i43++;
                    }
                    Class<?> cls4 = Class.forName(new String(iArr8, 0, i43));
                    int i45 = (353734599 | 1248069102) & ((~353734599) | (~1248069102));
                    Class<?>[] clsArr4 = new Class[((~1601276459) & i45) | ((~i45) & 1601276459)];
                    clsArr4[0] = Integer.TYPE;
                    int i46 = (((~1445657072) & 1695304376) | ((~1695304376) & 1445657072)) ^ 858166971;
                    int i47 = 281862623 ^ 443140478;
                    int i48 = ((~178612289) & i47) | ((~i47) & 178612289);
                    int iUU16 = C0333iU.UU();
                    short s13 = (short) ((iUU16 | i46) & ((~iUU16) | (~i46)));
                    short sUU5 = (short) (C0333iU.UU() ^ i48);
                    int[] iArr9 = new int["5~\b/\u007f".length()];
                    Xr xr9 = new Xr("5~\b/\u007f");
                    short s14 = 0;
                    while (xr9.zm()) {
                        int iHm9 = xr9.hm();
                        AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                        int iBj3 = abstractC0283bUUU9.bj(iHm9);
                        short s15 = C0495yd.UU[s14 % C0495yd.UU.length];
                        int i49 = s14 * sUU5;
                        int i50 = (i49 & s13) + (i49 | s13);
                        iArr9[s14] = abstractC0283bUUU9.kj(iBj3 - (((~i50) & s15) | ((~s15) & i50)));
                        int i51 = 1;
                        while (i51 != 0) {
                            int i52 = s14 ^ i51;
                            i51 = (s14 & i51) << 1;
                            s14 = i52 == true ? 1 : 0;
                        }
                    }
                    clsArr4[1] = Class.forName(new String(iArr9, 0, s14));
                    Object[] objArr4 = new Object[(((~1908909728) & 1116779457) | ((~1116779457) & 1908909728)) ^ 861345123];
                    objArr4[0] = Integer.valueOf(iIntValue3);
                    objArr4[1] = ybVar;
                    Method declaredMethod4 = cls4.getDeclaredMethod(C0470xS.UU("7\"", (short) (C0333iU.UU() ^ ((1971383443 | 1971383061) & ((~1971383443) | (~1971383061))))), clsArr4);
                    try {
                        declaredMethod4.setAccessible(true);
                        int iIntValue4 = ((Integer) declaredMethod4.invoke(null, objArr4)).intValue();
                        int i53 = (1567177928 ^ 1149904321) ^ (-434320512);
                        int i54 = (511836627 | (-511853735)) & ((~511836627) | (~(-511853735)));
                        int iUU17 = qd.UU();
                        short s16 = (short) (((~i53) & iUU17) | ((~iUU17) & i53));
                        int iUU18 = qd.UU();
                        short s17 = (short) (((~i54) & iUU18) | ((~iUU18) & i54));
                        int[] iArr10 = new int["=2{ @".length()];
                        Xr xr10 = new Xr("=2{ @");
                        int i55 = 0;
                        while (xr10.zm()) {
                            int iHm10 = xr10.hm();
                            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                            iArr10[i55] = abstractC0283bUUU10.kj((abstractC0283bUUU10.bj(iHm10) - (s16 + i55)) + s17);
                            i55++;
                        }
                        Class<?> cls5 = Class.forName(new String(iArr10, 0, i55));
                        Class<?>[] clsArr5 = new Class[(465375624 | 465375626) & ((~465375624) | (~465375626))];
                        clsArr5[0] = Integer.TYPE;
                        int i56 = 2014061432 ^ 1375703895;
                        int i57 = (i56 | 703827612) & ((~i56) | (~703827612));
                        int iUU19 = GZ.UU();
                        short s18 = (short) (((~i57) & iUU19) | ((~iUU19) & i57));
                        short sUU6 = (short) (GZ.UU() ^ (977951178 ^ 977958153));
                        int[] iArr11 = new int["NP\u0011Gf".length()];
                        Xr xr11 = new Xr("NP\u0011Gf");
                        int i58 = 0;
                        while (xr11.zm()) {
                            int iHm11 = xr11.hm();
                            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                            iArr11[i58] = abstractC0283bUUU11.kj(((i58 * sUU6) ^ s18) + abstractC0283bUUU11.bj(iHm11));
                            i58++;
                        }
                        clsArr5[1] = Class.forName(new String(iArr11, 0, i58));
                        Object[] objArr5 = new Object[(((~1437943933) & 677902392) | ((~677902392) & 1437943933)) ^ 2110959687];
                        objArr5[0] = Integer.valueOf(iIntValue4);
                        objArr5[1] = ybVar;
                        int i59 = ((~1482748232) & 34462007) | ((~34462007) & 1482748232);
                        int i60 = (i59 | (-1517120718)) & ((~i59) | (~(-1517120718)));
                        int iUU20 = Bf.UU();
                        short s19 = (short) ((iUU20 | i60) & ((~iUU20) | (~i60)));
                        int[] iArr12 = new int["\u0012q".length()];
                        Xr xr12 = new Xr("\u0012q");
                        short s20 = 0;
                        while (xr12.zm()) {
                            int iHm12 = xr12.hm();
                            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                            iArr12[s20] = abstractC0283bUUU12.kj(abstractC0283bUUU12.bj(iHm12) - (C0495yd.UU[s20 % C0495yd.UU.length] ^ ((s19 & s20) + (s19 | s20))));
                            int i61 = 1;
                            while (i61 != 0) {
                                int i62 = s20 ^ i61;
                                i61 = (s20 & i61) << 1;
                                s20 = i62 == true ? 1 : 0;
                            }
                        }
                        Method declaredMethod5 = cls5.getDeclaredMethod(new String(iArr12, 0, s20), clsArr5);
                        try {
                            declaredMethod5.setAccessible(true);
                            int iIntValue5 = ((Integer) declaredMethod5.invoke(null, objArr5)).intValue();
                            int i63 = 918588873 ^ (-918613233);
                            int iUU21 = KK.UU();
                            short s21 = (short) ((iUU21 | i63) & ((~iUU21) | (~i63)));
                            int[] iArr13 = new int["I<\u0004&D".length()];
                            Xr xr13 = new Xr("I<\u0004&D");
                            short s22 = 0;
                            while (xr13.zm()) {
                                int iHm13 = xr13.hm();
                                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                                int iBj4 = abstractC0283bUUU13.bj(iHm13);
                                int i64 = (s21 & s22) + (s21 | s22);
                                iArr13[s22] = abstractC0283bUUU13.kj((i64 & iBj4) + (i64 | iBj4));
                                int i65 = 1;
                                while (i65 != 0) {
                                    int i66 = s22 ^ i65;
                                    i65 = (s22 & i65) << 1;
                                    s22 = i66 == true ? 1 : 0;
                                }
                            }
                            Class<?> cls6 = Class.forName(new String(iArr13, 0, s22));
                            Class<?>[] clsArr6 = new Class[((~310082130) & 310082128) | ((~310082128) & 310082130)];
                            clsArr6[0] = Integer.TYPE;
                            int i67 = (1624689659 | 593942205) & ((~1624689659) | (~593942205));
                            short sUU7 = (short) (C0478xe.UU() ^ (((~(-1135632919)) & i67) | ((~i67) & (-1135632919))));
                            int[] iArr14 = new int["\u0005w?\nq".length()];
                            Xr xr14 = new Xr("\u0005w?\nq");
                            int i68 = 0;
                            while (xr14.zm()) {
                                int iHm14 = xr14.hm();
                                AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                                int iBj5 = abstractC0283bUUU14.bj(iHm14);
                                int i69 = sUU7 + sUU7;
                                int i70 = (i69 & i68) + (i69 | i68);
                                while (iBj5 != 0) {
                                    int i71 = i70 ^ iBj5;
                                    iBj5 = (i70 & iBj5) << 1;
                                    i70 = i71;
                                }
                                iArr14[i68] = abstractC0283bUUU14.kj(i70);
                                i68 = (i68 & 1) + (i68 | 1);
                            }
                            clsArr6[1] = Class.forName(new String(iArr14, 0, i68));
                            Object[] objArr6 = new Object[((~435220173) & 435220175) | ((~435220175) & 435220173)];
                            objArr6[0] = Integer.valueOf(iIntValue5);
                            objArr6[1] = ybVar;
                            int i72 = 2119570912 ^ 1719687807;
                            int i73 = ((~(-416681840)) & i72) | ((~i72) & (-416681840));
                            int iUU22 = KK.UU();
                            short s23 = (short) ((iUU22 | i73) & ((~iUU22) | (~i73)));
                            int[] iArr15 = new int["44".length()];
                            Xr xr15 = new Xr("44");
                            int i74 = 0;
                            while (xr15.zm()) {
                                int iHm15 = xr15.hm();
                                AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                                iArr15[i74] = abstractC0283bUUU15.kj((((~i74) & s23) | ((~s23) & i74)) + abstractC0283bUUU15.bj(iHm15));
                                i74++;
                            }
                            Method declaredMethod6 = cls6.getDeclaredMethod(new String(iArr15, 0, i74), clsArr6);
                            try {
                                declaredMethod6.setAccessible(true);
                                int iIntValue6 = ((Integer) declaredMethod6.invoke(null, objArr6)).intValue();
                                int i75 = ((~155500551) & 155500753) | ((~155500753) & 155500551);
                                int i76 = ((1652908352 | 797361269) & ((~1652908352) | (~797361269))) ^ 1292106578;
                                int iUU23 = GZ.UU();
                                short s24 = (short) ((iUU23 | i75) & ((~iUU23) | (~i75)));
                                int iUU24 = GZ.UU();
                                short s25 = (short) (((~i76) & iUU24) | ((~iUU24) & i76));
                                int[] iArr16 = new int["\u0012\u0005Ln\r".length()];
                                Xr xr16 = new Xr("\u0012\u0005Ln\r");
                                short s26 = 0;
                                while (xr16.zm()) {
                                    int iHm16 = xr16.hm();
                                    AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                                    int iBj6 = abstractC0283bUUU16.bj(iHm16);
                                    int i77 = (s24 & s26) + (s24 | s26);
                                    while (iBj6 != 0) {
                                        int i78 = i77 ^ iBj6;
                                        iBj6 = (i77 & iBj6) << 1;
                                        i77 = i78;
                                    }
                                    iArr16[s26] = abstractC0283bUUU16.kj(i77 - s25);
                                    int i79 = 1;
                                    while (i79 != 0) {
                                        int i80 = s26 ^ i79;
                                        i79 = (s26 & i79) << 1;
                                        s26 = i80 == true ? 1 : 0;
                                    }
                                }
                                Class<?> cls7 = Class.forName(new String(iArr16, 0, s26));
                                Class<?>[] clsArr7 = new Class[((~838343431) & 838343429) | ((~838343429) & 838343431)];
                                clsArr7[0] = Integer.TYPE;
                                int i81 = (776744215 | (-776753667)) & ((~776744215) | (~(-776753667)));
                                int iUU25 = Xe.UU();
                                short s27 = (short) (((~i81) & iUU25) | ((~iUU25) & i81));
                                int[] iArr17 = new int["\u0017\fU\"\f".length()];
                                Xr xr17 = new Xr("\u0017\fU\"\f");
                                int i82 = 0;
                                while (xr17.zm()) {
                                    int iHm17 = xr17.hm();
                                    AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                                    int iBj7 = abstractC0283bUUU17.bj(iHm17);
                                    short s28 = s27;
                                    int i83 = s27;
                                    while (i83 != 0) {
                                        int i84 = s28 ^ i83;
                                        i83 = (s28 & i83) << 1;
                                        s28 = i84 == true ? 1 : 0;
                                    }
                                    int i85 = s28 + s27;
                                    iArr17[i82] = abstractC0283bUUU17.kj(iBj7 - ((i85 & i82) + (i85 | i82)));
                                    i82++;
                                }
                                clsArr7[1] = Class.forName(new String(iArr17, 0, i82));
                                Object[] objArr7 = new Object[(1359810946 | 1359810944) & ((~1359810946) | (~1359810944))];
                                objArr7[0] = Integer.valueOf(iIntValue6);
                                objArr7[1] = ybVar;
                                int i86 = (1069476541 | (-1069472352)) & ((~1069476541) | (~(-1069472352)));
                                int i87 = ((2086521286 | 1010774362) & ((~2086521286) | (~1010774362))) ^ (-1080216379);
                                int iUU26 = KK.UU();
                                short s29 = (short) ((iUU26 | i86) & ((~iUU26) | (~i86)));
                                int iUU27 = KK.UU();
                                short s30 = (short) ((iUU27 | i87) & ((~iUU27) | (~i87)));
                                int[] iArr18 = new int["\u0016s".length()];
                                Xr xr18 = new Xr("\u0016s");
                                int i88 = 0;
                                while (xr18.zm()) {
                                    int iHm18 = xr18.hm();
                                    AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                                    int iBj8 = abstractC0283bUUU18.bj(iHm18);
                                    short s31 = s29;
                                    int i89 = i88;
                                    while (i89 != 0) {
                                        int i90 = s31 ^ i89;
                                        i89 = (s31 & i89) << 1;
                                        s31 = i90 == true ? 1 : 0;
                                    }
                                    int i91 = (s31 & iBj8) + (s31 | iBj8);
                                    int i92 = s30;
                                    while (i92 != 0) {
                                        int i93 = i91 ^ i92;
                                        i92 = (i91 & i92) << 1;
                                        i91 = i93;
                                    }
                                    iArr18[i88] = abstractC0283bUUU18.kj(i91);
                                    int i94 = 1;
                                    while (i94 != 0) {
                                        int i95 = i88 ^ i94;
                                        i94 = (i88 & i94) << 1;
                                        i88 = i95;
                                    }
                                }
                                Method declaredMethod7 = cls7.getDeclaredMethod(new String(iArr18, 0, i88), clsArr7);
                                try {
                                    declaredMethod7.setAccessible(true);
                                    return ((Integer) declaredMethod7.invoke(null, objArr7)).intValue();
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
                } catch (InvocationTargetException e5) {
                    throw e5.getCause();
                }
            } catch (InvocationTargetException e6) {
                throw e6.getCause();
            }
        } catch (InvocationTargetException e7) {
            throw e7.getCause();
        }
    }
}
