package qe;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: qe.mZ, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0381mZ {
    public static String gU(File file) {
        String name;
        int iLastIndexOf;
        return (file == null || (iLastIndexOf = (name = file.getName()).lastIndexOf((2014294162 ^ 1461005041) ^ 790272589)) == ((474452220 ^ 833145014) ^ (-770660427))) ? "" : name.substring(iLastIndexOf + 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v151, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v210, types: [int] */
    /* JADX WARN: Type inference failed for: r0v218, types: [int] */
    /* JADX WARN: Type inference failed for: r0v223, types: [int] */
    /* JADX WARN: Type inference failed for: r0v243, types: [int] */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.lang.Throwable] */
    public static File kU() throws Throwable {
        Object obj;
        Object obj2;
        int i = Build.VERSION.SDK_INT;
        int iUU = KK.UU();
        int i2 = 977014422 ^ (-742712630);
        short sUU = (short) (C0478xe.UU() ^ (((~i2) & iUU) | ((~iUU) & i2)));
        int[] iArr = new int["4)r\u000b2".length()];
        Xr xr = new Xr("4)r\u000b2");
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
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i3 ^ i7;
                i7 = (i3 & i7) << 1;
                i3 = i8;
            }
        }
        Class<?> cls = Class.forName(new String(iArr, 0, i3));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int iUU2 = GZ.UU() ^ (-768046735);
        int i9 = (325347050 | (-325344156)) & ((~325347050) | (~(-325344156)));
        short sUU2 = (short) (Bf.UU() ^ iUU2);
        short sUU3 = (short) (Bf.UU() ^ i9);
        int[] iArr2 = new int["zy".length()];
        Xr xr2 = new Xr("zy");
        int i10 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i11 = (sUU2 & i10) + (sUU2 | i10);
            while (iBj2 != 0) {
                int i12 = i11 ^ iBj2;
                iBj2 = (i11 & iBj2) << 1;
                i11 = i12;
            }
            int i13 = sUU3;
            while (i13 != 0) {
                int i14 = i11 ^ i13;
                i13 = (i11 & i13) << 1;
                i11 = i14;
            }
            iArr2[i10] = abstractC0283bUUU2.kj(i11);
            i10++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, i10), clsArr);
        try {
            declaredMethod.setAccessible(true);
            Context context = (Context) declaredMethod.invoke(null, objArr);
            int i15 = (978428666 | 978421905) & ((~978428666) | (~978421905));
            int iUU3 = ZK.UU();
            short s = (short) (((~i15) & iUU3) | ((~iUU3) & i15));
            int[] iArr3 = new int["x\u0007}\r\u000b\u0006\u0002L\u0003\u0010\u0010\u0017\t\u0013\u001aTj\u0018\u0018\u001f\u0011%\"".length()];
            Xr xr3 = new Xr("x\u0007}\r\u000b\u0006\u0002L\u0003\u0010\u0010\u0017\t\u0013\u001aTj\u0018\u0018\u001f\u0011%\"");
            int i16 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[i16] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s + s) + i16));
                i16++;
            }
            Object[] objArr2 = new Object[0];
            int i17 = ((~(-2137138700)) & 2137155990) | ((~2137155990) & (-2137138700));
            int i18 = (1691493459 | 1390417840) & ((~1691493459) | (~1390417840));
            int i19 = ((~(-909265754)) & i18) | ((~i18) & (-909265754));
            short sUU4 = (short) (C0478xe.UU() ^ i17);
            int iUU4 = C0478xe.UU();
            Method method = Class.forName(new String(iArr3, 0, i16)).getMethod(XW.jU("@.bCeZ3\u0017\u0016=\u0011<I\u001c-)Bs", sUU4, (short) (((~i19) & iUU4) | ((~iUU4) & i19))), new Class[0]);
            try {
                method.setAccessible(true);
                ApplicationInfo applicationInfo = (ApplicationInfo) method.invoke(context, objArr2);
                String strVU = uq.vU("\u001f+ -1*$l\u0019$\"'\u001f',d>:y\fBA<8)&8,97\u00115DL", (short) (Xe.UU() ^ (2060249823 ^ (-2060232651))));
                int i20 = 60518573 ^ 957762877;
                int i21 = ((~(-982343316)) & i20) | ((~i20) & (-982343316));
                int i22 = ((~(-741706800)) & 741708372) | ((~741708372) & (-741706800));
                int iUU5 = C0478xe.UU();
                short s2 = (short) ((iUU5 | i21) & ((~iUU5) | (~i21)));
                int iUU6 = C0478xe.UU();
                String strQU = LK.qU(" V\u001d=}\u0018\u001aj\u0007Jl9si:v", s2, (short) ((iUU6 | i22) & ((~iUU6) | (~i22))));
                try {
                    Class<?> cls2 = Class.forName(strVU);
                    Field field = 1 != 0 ? cls2.getField(strQU) : cls2.getDeclaredField(strQU);
                    field.setAccessible(true);
                    obj = field.get(applicationInfo);
                } catch (Throwable th) {
                    obj = null;
                }
                File file = new File((String) obj);
                if (!file.isDirectory() || file.listFiles().length != 0) {
                    return file;
                }
                int i23 = (1158046489 ^ 1748311872) ^ 758331653;
                int i24 = ((~880490180) & 880505057) | ((~880505057) & 880490180);
                int iUU7 = C0333iU.UU();
                short s3 = (short) ((iUU7 | i23) & ((~iUU7) | (~i23)));
                int iUU8 = C0333iU.UU();
                short s4 = (short) ((iUU8 | i24) & ((~iUU8) | (~i24)));
                int[] iArr4 = new int["7,u\u000e5".length()];
                Xr xr4 = new Xr("7,u\u000e5");
                int i25 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    short s5 = s3;
                    int i26 = i25;
                    while (i26 != 0) {
                        int i27 = s5 ^ i26;
                        i26 = (s5 & i26) << 1;
                        s5 = i27 == true ? 1 : 0;
                    }
                    iArr4[i25] = abstractC0283bUUU4.kj((iBj3 - s5) - s4);
                    i25 = (i25 & 1) + (i25 | 1);
                }
                Class<?> cls3 = Class.forName(new String(iArr4, 0, i25));
                Class<?>[] clsArr2 = new Class[0];
                Object[] objArr3 = new Object[0];
                int i28 = ((~1984650478) & 1984639730) | ((~1984639730) & 1984650478);
                int iUU9 = GZ.UU();
                short s6 = (short) (((~i28) & iUU9) | ((~iUU9) & i28));
                int[] iArr5 = new int["32".length()];
                Xr xr5 = new Xr("32");
                int i29 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int i30 = (s6 & s6) + (s6 | s6);
                    iArr5[i29] = abstractC0283bUUU5.kj((i30 & s6) + (i30 | s6) + i29 + abstractC0283bUUU5.bj(iHm5));
                    i29 = (i29 & 1) + (i29 | 1);
                }
                Method declaredMethod2 = cls3.getDeclaredMethod(new String(iArr5, 0, i29), clsArr2);
                try {
                    declaredMethod2.setAccessible(true);
                    Context context2 = (Context) declaredMethod2.invoke(null, objArr3);
                    int i31 = (51300366 | (-51286420)) & ((~51300366) | (~(-51286420)));
                    int iUU10 = Bf.UU();
                    short s7 = (short) (((~i31) & iUU10) | ((~iUU10) & i31));
                    int[] iArr6 = new int["\u0011f0%{\"'KKyx\u001bZ_;\u0015~#lHsem".length()];
                    Xr xr6 = new Xr("\u0011f0%{\"'KKyx\u001bZ_;\u0015~#lHsem");
                    short s8 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj4 = abstractC0283bUUU6.bj(iHm6);
                        short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                        short s10 = s7;
                        int i32 = s7;
                        while (i32 != 0) {
                            int i33 = s10 ^ i32;
                            i32 = (s10 & i32) << 1;
                            s10 = i33 == true ? 1 : 0;
                        }
                        int i34 = (s10 & s8) + (s10 | s8);
                        int i35 = ((~i34) & s9) | ((~s9) & i34);
                        while (iBj4 != 0) {
                            int i36 = i35 ^ iBj4;
                            iBj4 = (i35 & iBj4) << 1;
                            i35 = i36;
                        }
                        iArr6[s8] = abstractC0283bUUU6.kj(i35);
                        s8 = (s8 & 1) + (s8 | 1);
                    }
                    Class<?> cls4 = Class.forName(new String(iArr6, 0, s8));
                    Class<?>[] clsArr3 = new Class[0];
                    Object[] objArr4 = new Object[0];
                    int i37 = ((~1727980988) & 498404850) | ((~498404850) & 1727980988);
                    int i38 = ((~(-2068573124)) & i37) | ((~i37) & (-2068573124));
                    int i39 = ((~1280648189) & 2053371798) | ((~2053371798) & 1280648189);
                    int i40 = ((~(-909565995)) & i39) | ((~i39) & (-909565995));
                    int iUU11 = KK.UU();
                    short s11 = (short) ((iUU11 | i38) & ((~iUU11) | (~i38)));
                    int iUU12 = KK.UU();
                    short s12 = (short) ((iUU12 | i40) & ((~iUU12) | (~i40)));
                    int[] iArr7 = new int["?\u0018\u0003\u00197I\u001b68\u0003[\u001f\u001e'G\u0007WI".length()];
                    Xr xr7 = new Xr("?\u0018\u0003\u00197I\u001b68\u0003[\u001f\u001e'G\u0007WI");
                    short s13 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj5 = abstractC0283bUUU7.bj(iHm7);
                        short s14 = C0495yd.UU[s13 % C0495yd.UU.length];
                        int i41 = s13 * s12;
                        int i42 = s11;
                        while (i42 != 0) {
                            int i43 = i41 ^ i42;
                            i42 = (i41 & i42) << 1;
                            i41 = i43;
                        }
                        iArr7[s13] = abstractC0283bUUU7.kj(iBj5 - ((s14 | i41) & ((~s14) | (~i41))));
                        int i44 = 1;
                        while (i44 != 0) {
                            int i45 = s13 ^ i44;
                            i44 = (s13 & i44) << 1;
                            s13 = i45 == true ? 1 : 0;
                        }
                    }
                    Method method2 = cls4.getMethod(new String(iArr7, 0, s13), clsArr3);
                    try {
                        method2.setAccessible(true);
                        ApplicationInfo applicationInfo2 = (ApplicationInfo) method2.invoke(context2, objArr4);
                        int i46 = (1914187637 | (-1914196394)) & ((~1914187637) | (~(-1914196394)));
                        int iUU13 = Bf.UU();
                        short s15 = (short) ((iUU13 | i46) & ((~iUU13) | (~i46)));
                        int[] iArr8 = new int["\u0007\u0015\f\u001b\u0019\u0014\u0010Z\u0011\u001e\u001e%\u0017!(b&$ey*+(&! 4*11\r3,6".length()];
                        Xr xr8 = new Xr("\u0007\u0015\f\u001b\u0019\u0014\u0010Z\u0011\u001e\u001e%\u0017!(b&$ey*+(&! 4*11\r3,6");
                        short s16 = 0;
                        while (xr8.zm()) {
                            int iHm8 = xr8.hm();
                            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                            iArr8[s16] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - ((s15 & s16) + (s15 | s16)));
                            s16 = (s16 & 1) + (s16 | 1);
                        }
                        String str = new String(iArr8, 0, s16);
                        int i47 = 1201426773 ^ 2074246076;
                        int i48 = (i47 | (-1010700923)) & ((~i47) | (~(-1010700923)));
                        int i49 = (1166879750 ^ 2082669037) ^ (-967713887);
                        int iUU14 = Xe.UU();
                        short s17 = (short) (((~i48) & iUU14) | ((~iUU14) & i48));
                        int iUU15 = Xe.UU();
                        short s18 = (short) (((~i49) & iUU15) | ((~iUU15) & i49));
                        int[] iArr9 = new int["rfzp~nVtn\u007fo\u0002\nU{\u0006".length()];
                        Xr xr9 = new Xr("rfzp~nVtn\u007fo\u0002\nU{\u0006");
                        short s19 = 0;
                        while (xr9.zm()) {
                            int iHm9 = xr9.hm();
                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                            iArr9[s19] = abstractC0283bUUU9.kj((abstractC0283bUUU9.bj(iHm9) - ((s17 & s19) + (s17 | s19))) + s18);
                            s19 = (s19 & 1) + (s19 | 1);
                        }
                        String str2 = new String(iArr9, 0, s19);
                        try {
                            Class<?> cls5 = Class.forName(str);
                            Field field2 = 1 != 0 ? cls5.getField(str2) : cls5.getDeclaredField(str2);
                            field2.setAccessible(true);
                            obj2 = field2.get(applicationInfo2);
                        } catch (Throwable th2) {
                            obj2 = null;
                        }
                        File parentFile = new File((String) obj2).getParentFile().getParentFile();
                        for (String str3 : Build.SUPPORTED_ABIS) {
                            StringBuilder sb = new StringBuilder();
                            int i50 = (1233631156 | (-1233635062)) & ((~1233631156) | (~(-1233635062)));
                            short sUU5 = (short) (Xe.UU() ^ (1105442087 ^ (-1105432183)));
                            int iUU16 = Xe.UU();
                            short s20 = (short) (((~i50) & iUU16) | ((~iUU16) & i50));
                            int[] iArr10 = new int["FK)\u0013?\u0017|4\u001bu$\u00057".length()];
                            Xr xr10 = new Xr("FK)\u0013?\u0017|4\u001bu$\u00057");
                            short s21 = 0;
                            while (xr10.zm()) {
                                int iHm10 = xr10.hm();
                                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                                int iBj6 = abstractC0283bUUU10.bj(iHm10);
                                int i51 = s21 * s20;
                                iArr10[s21] = abstractC0283bUUU10.kj((((~sUU5) & i51) | ((~i51) & sUU5)) + iBj6);
                                s21 = (s21 & 1) + (s21 | 1);
                            }
                            StringBuilder sbAppend = sb.append(new String(iArr10, 0, s21));
                            int i52 = (2132175490 ^ 1311602121) ^ 825951946;
                            int iUU17 = ZK.UU();
                            String strVU2 = C0520zr.VU("<", (short) ((iUU17 | i52) & ((~iUU17) | (~i52))));
                            short sUU6 = (short) (Bf.UU() ^ (((~(-1439865615)) & 1439871049) | ((~1439871049) & (-1439865615))));
                            int[] iArr11 = new int["K".length()];
                            Xr xr11 = new Xr("K");
                            int i53 = 0;
                            while (xr11.zm()) {
                                int iHm11 = xr11.hm();
                                AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                                int iBj7 = abstractC0283bUUU11.bj(iHm11);
                                short s22 = sUU6;
                                int i54 = i53;
                                while (i54 != 0) {
                                    int i55 = s22 ^ i54;
                                    i54 = (s22 & i54) << 1;
                                    s22 = i55 == true ? 1 : 0;
                                }
                                iArr11[i53] = abstractC0283bUUU11.kj(s22 + iBj7);
                                i53++;
                            }
                            StringBuilder sbAppend2 = sbAppend.append(str3.replace(strVU2, new String(iArr11, 0, i53)));
                            int i56 = (1035602213 | 1648604228) & ((~1035602213) | (~1648604228));
                            int i57 = (i56 | 1610188805) & ((~i56) | (~1610188805));
                            int iUU18 = ZK.UU();
                            short s23 = (short) ((iUU18 | i57) & ((~iUU18) | (~i57)));
                            int[] iArr12 = new int["$Vd^".length()];
                            Xr xr12 = new Xr("$Vd^");
                            int i58 = 0;
                            while (xr12.zm()) {
                                int iHm12 = xr12.hm();
                                AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                                int iBj8 = abstractC0283bUUU12.bj(iHm12);
                                short s24 = s23;
                                int i59 = s23;
                                while (i59 != 0) {
                                    int i60 = s24 ^ i59;
                                    i59 = (s24 & i59) << 1;
                                    s24 = i60 == true ? 1 : 0;
                                }
                                int i61 = i58;
                                while (i61 != 0) {
                                    int i62 = s24 ^ i61;
                                    i61 = (s24 & i61) << 1;
                                    s24 = i62 == true ? 1 : 0;
                                }
                                iArr12[i58] = abstractC0283bUUU12.kj(s24 + iBj8);
                                i58 = (i58 & 1) + (i58 | 1);
                            }
                            File file2 = new File(parentFile, sbAppend2.append(new String(iArr12, 0, i58)).toString());
                            if (file2.exists()) {
                                return file2;
                            }
                        }
                        return file;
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
}
