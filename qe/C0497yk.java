package qe;

import android.app.Application;
import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: qe.yk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0497yk {
    private static String UU = null;

    static {
        int i = (529567721 | 9929930) & ((~529567721) | (~9929930));
        String strQU = LK.qU("\"\u0018%&\b1';%a/jZci", (short) (KK.UU() ^ ((i | (-520584791)) & ((~i) | (~(-520584791))))), (short) (KK.UU() ^ (((1668185481 | 284145623) & ((~1668185481) | (~284145623))) ^ (-1937895098))));
        int i2 = 82027953 ^ (-82025955);
        short sUU = (short) (C0478xe.UU() ^ (170115747 ^ (-170128911)));
        int iUU = C0478xe.UU();
        String strBU = C0368kv.BU("\u0011\u0006O\u001c\u000f", sUU, (short) (((~i2) & iUU) | ((~iUU) & i2)));
        int iUU2 = qd.UU();
        short sUU2 = (short) (KK.UU() ^ (((~(-609673303)) & iUU2) | ((~iUU2) & (-609673303))));
        int[] iArr = new int["ON".length()];
        Xr xr = new Xr("ON");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = (sUU2 & sUU2) + (sUU2 | sUU2);
            int i5 = (i4 & sUU2) + (i4 | sUU2);
            int i6 = (i5 & i3) + (i5 | i3);
            iArr[i3] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i3 ^ i7;
                i7 = (i3 & i7) << 1;
                i3 = i8;
            }
        }
        String str = new String(iArr, 0, i3);
        try {
            Class<?> cls = Class.forName(strBU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            field.set(null, strQU);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v82, types: [java.lang.Throwable] */
    private static Object[] KU(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
        Object obj2;
        Object obj3;
        Method methodBU;
        Object obj4;
        int iUU = ZK.UU();
        int i = (iUU | (-1651590737)) & ((~iUU) | (~(-1651590737)));
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | i) & ((~iUU2) | (~i)));
        int[] iArr = new int["5(o:+".length()];
        Xr xr = new Xr("5(o:+");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = (s & s) + (s | s);
            int i4 = (i3 & i2) + (i3 | i2);
            iArr[i2] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i2 ^ i5;
                i5 = (i2 & i5) << 1;
                i2 = i6;
            }
        }
        String str = new String(iArr, 0, i2);
        int i7 = (((~274412376) & 623478218) | ((~623478218) & 274412376)) ^ (-896699248);
        int iUU3 = Xe.UU();
        short s2 = (short) ((iUU3 | i7) & ((~iUU3) | (~i7)));
        int[] iArr2 = new int["!\"".length()];
        Xr xr2 = new Xr("!\"");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i8 = s2 ^ s3;
            iArr2[s3] = abstractC0283bUUU2.kj((i8 & iBj2) + (i8 | iBj2));
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s3 ^ i9;
                i9 = (s3 & i9) << 1;
                s3 = i10 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s3);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj2 = field.get(null);
        } catch (Throwable th) {
            obj2 = null;
        }
        String str3 = (String) obj2;
        int i11 = 1683922541 ^ 1383917087;
        int i12 = ((~(-908198701)) & i11) | ((~i11) & (-908198701));
        int i13 = 1196524154 ^ 1554681241;
        int i14 = (i13 | (-469441919)) & ((~i13) | (~(-469441919)));
        short sUU = (short) (qd.UU() ^ i12);
        short sUU2 = (short) (qd.UU() ^ i14);
        int[] iArr3 = new int["^QZS=M_R.TLSJRWU".length()];
        Xr xr3 = new Xr("^QZS=M_R.TLSJRWU");
        short s4 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s4] = abstractC0283bUUU3.kj((((sUU & s4) + (sUU | s4)) + abstractC0283bUUU3.bj(iHm3)) - sUU2);
            int i15 = 1;
            while (i15 != 0) {
                int i16 = s4 ^ i15;
                i15 = (s4 & i15) << 1;
                s4 = i16 == true ? 1 : 0;
            }
        }
        int i17 = 1199932284 ^ 1199932286;
        int i18 = 554507187 ^ 554507184;
        if (str3.contains(new String(iArr3, 0, s4))) {
            int i19 = ((~478176204) & 1109849316) | ((~1109849316) & 478176204);
            int i20 = ((~(-1587986099)) & i19) | ((~i19) & (-1587986099));
            int iUU4 = qd.UU();
            String strKU = C0470xS.kU("sh2~q", (short) (((~i20) & iUU4) | ((~iUU4) & i20)));
            int i21 = 55881597 ^ (-55890615);
            int i22 = ((~1413440956) & 1006968003) | ((~1006968003) & 1413440956);
            int i23 = (i22 | (-1748654760)) & ((~i22) | (~(-1748654760)));
            int iUU5 = qd.UU();
            short s5 = (short) (((~i21) & iUU5) | ((~iUU5) & i21));
            int iUU6 = qd.UU();
            short s6 = (short) (((~i23) & iUU6) | ((~iUU6) & i23));
            int[] iArr4 = new int["ml".length()];
            Xr xr4 = new Xr("ml");
            int i24 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                iArr4[i24] = abstractC0283bUUU4.kj((s5 & i24) + (s5 | i24) + abstractC0283bUUU4.bj(iHm4) + s6);
                i24++;
            }
            String str4 = new String(iArr4, 0, i24);
            try {
                Class<?> cls2 = Class.forName(strKU);
                Field field2 = 0 != 0 ? cls2.getField(str4) : cls2.getDeclaredField(str4);
                field2.setAccessible(true);
                obj4 = field2.get(null);
            } catch (Throwable th2) {
                obj4 = null;
            }
            Class[] clsArr = new Class[i18];
            clsArr[0] = List.class;
            clsArr[1] = File.class;
            clsArr[i17] = List.class;
            methodBU = TZ.bU(obj, (String) obj4, clsArr);
        } else {
            int i25 = (473996172 | 1063132029) & ((~473996172) | (~1063132029));
            int i26 = ((~(-589216238)) & i25) | ((~i25) & (-589216238));
            int iUU7 = Xe.UU();
            String strBU = C0470xS.bU(")\u001eg4'", (short) (((~i26) & iUU7) | ((~iUU7) & i26)));
            int i27 = (305591585 ^ 1478183121) ^ (-1244505998);
            int i28 = 1446454019 ^ 1236094673;
            int i29 = (i28 | (-530208970)) & ((~i28) | (~(-530208970)));
            int iUU8 = KK.UU();
            short s7 = (short) (((~i27) & iUU8) | ((~iUU8) & i27));
            int iUU9 = KK.UU();
            String strJU = XW.jU("_(", s7, (short) ((iUU9 | i29) & ((~iUU9) | (~i29))));
            try {
                Class<?> cls3 = Class.forName(strBU);
                Field field3 = 0 != 0 ? cls3.getField(strJU) : cls3.getDeclaredField(strJU);
                field3.setAccessible(true);
                obj3 = field3.get(null);
            } catch (Throwable th3) {
                obj3 = null;
            }
            Class[] clsArr2 = new Class[i18];
            clsArr2[0] = ArrayList.class;
            clsArr2[1] = File.class;
            clsArr2[i17] = ArrayList.class;
            methodBU = TZ.bU(obj, (String) obj3, clsArr2);
        }
        Object[] objArr = new Object[i18];
        objArr[0] = arrayList;
        objArr[1] = file;
        objArr[i17] = arrayList2;
        return (Object[]) methodBU.invoke(obj, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0081  */
    /* JADX WARN: Type inference failed for: r0v45, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void UU(dalvik.system.PathClassLoader r10, java.io.File r11, java.util.List<java.io.File> r12) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0497yk.UU(dalvik.system.PathClassLoader, java.io.File, java.util.List):void");
    }

    private static void bU(ClassLoader classLoader) throws Exception {
        Class<?> cls = Class.forName(uq.vU("#\u0018]u!", (short) (Bf.UU() ^ ((375890503 | (-375886070)) & ((~375890503) | (~(-375886070)))))));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int iUU = Xe.UU() ^ 430335779;
        int iUU2 = C0478xe.UU();
        int i = 1904193184 ^ (-2134589155);
        int i2 = ((~i) & iUU2) | ((~iUU2) & i);
        short sUU = (short) (C0478xe.UU() ^ iUU);
        int iUU3 = C0478xe.UU();
        short s = (short) (((~i2) & iUU3) | ((~iUU3) & i2));
        int[] iArr = new int["3\u0016".length()];
        Xr xr = new Xr("3\u0016");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = i3 * s;
            iArr[i3] = abstractC0283bUUU.kj(iBj - (((~sUU) & i4) | ((~i4) & sUU)));
            i3++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, i3), clsArr);
        try {
            declaredMethod.setAccessible(true);
            Context context = (Context) declaredMethod.invoke(null, objArr);
            int i5 = (973043484 | 325911190) & ((~973043484) | (~325911190));
            int i6 = ((~714213783) & i5) | ((~i5) & 714213783);
            int i7 = (((~1433879455) & 132582275) | ((~132582275) & 1433879455)) ^ 1385197323;
            short sUU2 = (short) (ZK.UU() ^ i6);
            int iUU4 = ZK.UU();
            Object[] objArr2 = new Object[0];
            int i8 = 2101806415 ^ (-2101810579);
            int iUU5 = Bf.UU();
            Method method = Class.forName(C0368kv.BU("\u0018&\u001d,*%!k\"//6(29s\n77>0DA", sUU2, (short) (((~i7) & iUU4) | ((~iUU4) & i7)))).getMethod(QS.PU("ZWe1_^YUNK]QVT(SQVFXS", (short) (((~i8) & iUU5) | ((~iUU5) & i8))), new Class[0]);
            try {
                method.setAccessible(true);
                Application application = (Application) ((Context) method.invoke(context, objArr2));
                short sUU3 = (short) (Xe.UU() ^ (((~(-1478967690)) & 1478954184) | ((~1478954184) & (-1478967690))));
                int[] iArr2 = new int["InOJK".length()];
                Xr xr2 = new Xr("InOJK");
                int i9 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s2 = C0495yd.UU[i9 % C0495yd.UU.length];
                    short s3 = sUU3;
                    int i10 = sUU3;
                    while (i10 != 0) {
                        int i11 = s3 ^ i10;
                        i10 = (s3 & i10) << 1;
                        s3 = i11 == true ? 1 : 0;
                    }
                    int i12 = i9;
                    while (i12 != 0) {
                        int i13 = s3 ^ i12;
                        i12 = (s3 & i12) << 1;
                        s3 = i13 == true ? 1 : 0;
                    }
                    int i14 = ((~s3) & s2) | ((~s2) & s3);
                    while (iBj2 != 0) {
                        int i15 = i14 ^ iBj2;
                        iBj2 = (i14 & iBj2) << 1;
                        i14 = i15;
                    }
                    iArr2[i9] = abstractC0283bUUU2.kj(i14);
                    i9++;
                }
                Context context2 = (Context) C0507zN.UU(application, new String(iArr2, 0, i9)).get(application);
                int i16 = ((~1796222945) & 1796237509) | ((~1796237509) & 1796222945);
                int iUU6 = GZ.UU();
                short s4 = (short) ((iUU6 | i16) & ((~iUU6) | (~i16)));
                short sUU4 = (short) (GZ.UU() ^ (1355998816 ^ 1355983873));
                int[] iArr3 = new int["w=eg{m.n\u0006S\u0018h".length()];
                Xr xr3 = new Xr("w=eg{m.n\u0006S\u0018h");
                short s5 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
                    int i17 = s5 * sUU4;
                    int i18 = s4;
                    while (i18 != 0) {
                        int i19 = i17 ^ i18;
                        i18 = (i17 & i18) << 1;
                        i17 = i19;
                    }
                    iArr3[s5] = abstractC0283bUUU3.kj(iBj3 - (s6 ^ i17));
                    int i20 = 1;
                    while (i20 != 0) {
                        int i21 = s5 ^ i20;
                        i20 = (s5 & i20) << 1;
                        s5 = i21 == true ? 1 : 0;
                    }
                }
                Object obj = C0507zN.UU(context2, new String(iArr3, 0, s5)).get(context2);
                short sUU5 = (short) (GZ.UU() ^ (((1545270778 | 429361003) & ((~1545270778) | (~429361003))) ^ 1166900808));
                int[] iArr4 = new int["N%OEXY3WJNP^".length()];
                Xr xr4 = new Xr("N%OEXY3WJNP^");
                int i22 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    short s7 = sUU5;
                    int i23 = i22;
                    while (i23 != 0) {
                        int i24 = s7 ^ i23;
                        i23 = (s7 & i23) << 1;
                        s7 = i24 == true ? 1 : 0;
                    }
                    iArr4[i22] = abstractC0283bUUU4.kj(iBj4 - s7);
                    int i25 = 1;
                    while (i25 != 0) {
                        int i26 = i22 ^ i25;
                        i25 = (i22 & i25) << 1;
                        i22 = i26;
                    }
                }
                Field fieldUU = C0507zN.UU(obj, new String(iArr4, 0, i22));
                Thread.currentThread().setContextClassLoader(classLoader);
                fieldUU.set(obj, classLoader);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    private static void gU(Object obj, String str, Object[] objArr) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Field fieldUU = C0507zN.UU(obj, str);
        Object[] objArr2 = (Object[]) fieldUU.get(obj);
        Class<?> componentType = objArr2.getClass().getComponentType();
        int length = objArr2.length;
        int length2 = objArr.length;
        Object[] objArr3 = (Object[]) Array.newInstance(componentType, (length & length2) + (length | length2));
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        fieldUU.set(obj, objArr3);
    }

    private static void kU(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IOException[] iOExceptionArr;
        int iUU = KK.UU();
        int i = ((~377008059) & iUU) | ((~iUU) & 377008059);
        int iUU2 = C0333iU.UU();
        Object obj = C0507zN.UU(classLoader, Lq.xU("\bI wzm\u00100", (short) ((iUU2 | i) & ((~iUU2) | (~i))))).get(classLoader);
        ArrayList arrayList = new ArrayList();
        Object[] objArrKU = KU(obj, new ArrayList(list), file, arrayList);
        int i2 = 594720794 ^ (-594726952);
        int iUU3 = KK.UU();
        int i3 = ((~(-376996686)) & iUU3) | ((~iUU3) & (-376996686));
        int iUU4 = KK.UU();
        short s = (short) ((iUU4 | i2) & ((~iUU4) | (~i2)));
        int iUU5 = KK.UU();
        short s2 = (short) ((iUU5 | i3) & ((~iUU5) | (~i3)));
        int[] iArr = new int["zSAgmhWy!am".length()];
        Xr xr = new Xr("zSAgmhWy!am");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i4 = s3 * s2;
            int i5 = (i4 & s) + (i4 | s);
            iArr[s3] = abstractC0283bUUU.kj(iBj - ((s4 | i5) & ((~s4) | (~i5))));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s3 ^ i6;
                i6 = (s3 & i6) << 1;
                s3 = i7 == true ? 1 : 0;
            }
        }
        gU(obj, new String(iArr, 0, s3), objArrKU);
        if (arrayList.size() > 0) {
            int iUU6 = Xe.UU();
            int i8 = (847955071 | 724353433) & ((~847955071) | (~724353433));
            int i9 = ((~i8) & iUU6) | ((~iUU6) & i8);
            int iUU7 = KK.UU();
            Field fieldUU = C0507zN.UU(classLoader, C0470xS.UU("pr\u0007T|v\u007fx\u0003\n\nj\u000e\n\u000b\u000e\u0002\u0011\u0012\u0005\u0005f\u001b\u0007\n\u0016\u001b\u0011\u0018\u0018\u001e", (short) ((iUU7 | i9) & ((~iUU7) | (~i9)))));
            IOException[] iOExceptionArr2 = (IOException[]) fieldUU.get(classLoader);
            if (iOExceptionArr2 == null) {
                iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[0]);
            } else {
                int size = arrayList.size();
                int length = iOExceptionArr2.length;
                while (length != 0) {
                    int i10 = size ^ length;
                    length = (size & length) << 1;
                    size = i10;
                }
                iOExceptionArr = new IOException[size];
                arrayList.toArray(iOExceptionArr);
                System.arraycopy(iOExceptionArr2, 0, iOExceptionArr, arrayList.size(), iOExceptionArr2.length);
            }
            fieldUU.set(classLoader, iOExceptionArr);
        }
    }
}
