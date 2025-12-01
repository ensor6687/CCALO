package qe;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.TimerTask;

/* renamed from: qe.Hx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class C0224Hx extends TimerTask {
    public static int bU = 9;
    public final /* synthetic */ AbstractC0239Lx UU;

    private C0224Hx(AbstractC0239Lx abstractC0239Lx) {
        this.UU = abstractC0239Lx;
    }

    public /* synthetic */ C0224Hx(AbstractC0239Lx abstractC0239Lx, C0262Vx c0262Vx) {
        this(abstractC0239Lx);
    }

    private Object Fdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                AbstractC0239Lx.zwz(108160, this.UU);
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v111, types: [int] */
    /* JADX WARN: Type inference failed for: r0v34, types: [int] */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v85, types: [java.lang.Throwable] */
    public static int UU(int i, int i2, int i3, yb ybVar, boolean z) throws Throwable {
        boolean zBooleanValue;
        Object obj;
        Object obj2;
        int i4 = i ^ i2;
        if (!C0370lH.KU(i4)) {
            return i3 | 2;
        }
        if (z) {
            int iUU = C0478xe.UU() ^ 239372626;
            int iUU2 = C0333iU.UU();
            short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
            short sUU = (short) (C0333iU.UU() ^ ((1773910631 ^ 1389158652) ^ 997660936));
            int[] iArr = new int["\\O\u0017W>".length()];
            Xr xr = new Xr("\\O\u0017W>");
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
                iArr[i5] = abstractC0283bUUU.kj((s2 & iBj) + (s2 | iBj) + sUU);
                i5 = (i5 & 1) + (i5 | 1);
            }
            Class<?> cls = Class.forName(new String(iArr, 0, i5));
            Class<?>[] clsArr = {Integer.TYPE};
            Object[] objArr = {Integer.valueOf(i4)};
            int iUU3 = KK.UU();
            short sUU2 = (short) (Xe.UU() ^ ((iUU3 | (-376998745)) & ((~iUU3) | (~(-376998745)))));
            int[] iArr2 = new int["G'".length()];
            Xr xr2 = new Xr("G'");
            int i8 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i8] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (((sUU2 & sUU2) + (sUU2 | sUU2)) + i8));
                i8 = (i8 & 1) + (i8 | 1);
            }
            Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, i8), clsArr);
            try {
                declaredMethod.setAccessible(true);
                zBooleanValue = ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } else {
            int iUU4 = Bf.UU() ^ (((~(-210673287)) & 1243758123) | ((~1243758123) & (-210673287)));
            int iUU5 = Bf.UU();
            int i9 = ((~(-1185710780)) & iUU5) | ((~iUU5) & (-1185710780));
            int iUU6 = KK.UU();
            Class<?> cls2 = Class.forName(XW.jU("f\u001e#\u001aM", (short) (((~iUU4) & iUU6) | ((~iUU6) & iUU4)), (short) (KK.UU() ^ i9)));
            Class<?>[] clsArr2 = {Integer.TYPE};
            Object[] objArr2 = {Integer.valueOf(i4)};
            short sUU3 = (short) (Bf.UU() ^ (C0333iU.UU() ^ 953455459));
            int[] iArr3 = new int["\u000f\u0015".length()];
            Xr xr3 = new Xr("\u000f\u0015");
            short s3 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[s3] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (sUU3 ^ s3));
                s3 = (s3 & 1) + (s3 | 1);
            }
            Method declaredMethod2 = cls2.getDeclaredMethod(new String(iArr3, 0, s3), clsArr2);
            try {
                declaredMethod2.setAccessible(true);
                zBooleanValue = ((Boolean) declaredMethod2.invoke(null, objArr2)).booleanValue();
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
        if (zBooleanValue) {
            i3 |= 133;
            int i10 = (1927419782 | (-1927418712)) & ((~1927419782) | (~(-1927418712)));
            int i11 = ((~(-177703173)) & 177712158) | ((~177712158) & (-177703173));
            int iUU7 = Xe.UU();
            short s4 = (short) (((~i10) & iUU7) | ((~iUU7) & i10));
            int iUU8 = Xe.UU();
            short s5 = (short) (((~i11) & iUU8) | ((~iUU8) & i11));
            int[] iArr4 = new int["ctW\u001c^".length()];
            Xr xr4 = new Xr("ctW\u001c^");
            short s6 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj2 = abstractC0283bUUU4.bj(iHm4);
                int i12 = s6 * s5;
                iArr4[s6] = abstractC0283bUUU4.kj(iBj2 - (((~s4) & i12) | ((~i12) & s4)));
                s6 = (s6 & 1) + (s6 | 1);
            }
            String str = new String(iArr4, 0, s6);
            int i13 = ((~(-1765053690)) & 1765055338) | ((~1765055338) & (-1765053690));
            int i14 = ((~(-1992857177)) & 1992867249) | ((~1992867249) & (-1992857177));
            short sUU4 = (short) (C0478xe.UU() ^ i13);
            short sUU5 = (short) (C0478xe.UU() ^ i14);
            int[] iArr5 = new int["{f".length()];
            Xr xr5 = new Xr("{f");
            int i15 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr5[i15] = abstractC0283bUUU5.kj((abstractC0283bUUU5.bj(iHm5) - ((sUU4 & i15) + (sUU4 | i15))) - sUU5);
                i15++;
            }
            String str2 = new String(iArr5, 0, i15);
            try {
                Class<?> cls3 = Class.forName(str);
                Field field = 0 != 0 ? cls3.getField(str2) : cls3.getDeclaredField(str2);
                field.setAccessible(true);
                obj = field.get(null);
            } catch (Throwable th) {
                obj = null;
            }
            Ud udTsU = ybVar.TsU((UU) obj);
            int i16 = ((1324927775 | 1420613159) & ((~1324927775) | (~1420613159))) ^ (-441713338);
            int iUU9 = qd.UU();
            short s7 = (short) (((~i16) & iUU9) | ((~iUU9) & i16));
            int[] iArr6 = new int["h[#>>".length()];
            Xr xr6 = new Xr("h[#>>");
            int i17 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj3 = abstractC0283bUUU6.bj(iHm6);
                int i18 = s7 + s7 + s7;
                int i19 = (i18 & i17) + (i18 | i17);
                iArr6[i17] = abstractC0283bUUU6.kj((i19 & iBj3) + (i19 | iBj3));
                int i20 = 1;
                while (i20 != 0) {
                    int i21 = i17 ^ i20;
                    i20 = (i17 & i20) << 1;
                    i17 = i21;
                }
            }
            String str3 = new String(iArr6, 0, i17);
            int i22 = (391383280 | 1566936151) & ((~391383280) | (~1566936151));
            String strXU = Lq.xU(";b", (short) (Bf.UU() ^ (((~(-1244763119)) & i22) | ((~i22) & (-1244763119)))));
            try {
                Class<?> cls4 = Class.forName(str3);
                Field field2 = 0 != 0 ? cls4.getField(strXU) : cls4.getDeclaredField(strXU);
                field2.setAccessible(true);
                obj2 = field2.get(null);
            } catch (Throwable th2) {
                obj2 = null;
            }
            udTsU.HX((JK) obj2, Integer.valueOf(i4));
        }
        return i3 | 2;
    }

    public Object mnz(int i, Object... objArr) {
        return Fdz(i, objArr);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        Fdz(179335, new Object[0]);
    }
}
