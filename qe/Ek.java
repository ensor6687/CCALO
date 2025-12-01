package qe;

import android.content.Context;
import java.lang.reflect.Field;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Ek {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [int] */
    public static Context UU() {
        Object obj;
        int i = (1164727371 | 1252089944) & ((~1164727371) | (~1252089944));
        int i2 = (i | (-265093963)) & ((~i) | (~(-265093963)));
        int iUU = Xe.UU();
        String strQU = C0300eb.QU("dY#db", (short) ((iUU | i2) & ((~iUU) | (~i2))));
        int iUU2 = Bf.UU();
        int i3 = (2007690532 | (-822493133)) & ((~2007690532) | (~(-822493133)));
        int i4 = ((~i3) & iUU2) | ((~iUU2) & i3);
        int iUU3 = GZ.UU();
        int i5 = ((~(-768037565)) & iUU3) | ((~iUU3) & (-768037565));
        short sUU = (short) (KK.UU() ^ i4);
        int iUU4 = KK.UU();
        short s = (short) (((~i5) & iUU4) | ((~iUU4) & i5));
        int[] iArr = new int["dc".length()];
        Xr xr = new Xr("dc");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(((sUU + s2) + abstractC0283bUUU.bj(iHm)) - s);
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str = new String(iArr, 0, s2);
        try {
            Class<?> cls = Class.forName(strQU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        return (Context) obj;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] qe.Yg.class) */
    public static synchronized void bU(Object obj) {
        Object obj2;
        synchronized (Yg.class) {
            int i = (1251971870 | (-1251997041)) & ((~1251971870) | (~(-1251997041)));
            int iUU = KK.UU();
            String strKU = C0470xS.kU("G<\u0006GE", (short) (((~i) & iUU) | ((~iUU) & i)));
            int i2 = (1243759865 | 750634311) & ((~1243759865) | (~750634311));
            int i3 = (i2 | (-1721740830)) & ((~i2) | (~(-1721740830)));
            int i4 = (860220904 | (-860203185)) & ((~860220904) | (~(-860203185)));
            int iUU2 = KK.UU();
            short s = (short) (((~i3) & iUU2) | ((~iUU2) & i3));
            int iUU3 = KK.UU();
            String strGU = C0388nq.GU(":9", s, (short) ((iUU3 | i4) & ((~iUU3) | (~i4))));
            try {
                Class<?> cls = Class.forName(strKU);
                Field field = 0 != 0 ? cls.getField(strGU) : cls.getDeclaredField(strGU);
                field.setAccessible(true);
                obj2 = field.get(null);
            } catch (Throwable th) {
                obj2 = null;
            }
            if (((Context) obj2) == null) {
                Context context = (Context) obj;
                int i5 = 678400721 ^ 1480735240;
                short sUU = (short) (GZ.UU() ^ (((~1882039945) & i5) | ((~i5) & 1882039945)));
                int[] iArr = new int[";0y;9".length()];
                Xr xr = new Xr(";0y;9");
                int i6 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i7 = (sUU & sUU) + (sUU | sUU);
                    int i8 = i6;
                    while (i8 != 0) {
                        int i9 = i7 ^ i8;
                        i8 = (i7 & i8) << 1;
                        i7 = i9;
                    }
                    iArr[i6] = abstractC0283bUUU.kj(iBj - i7);
                    int i10 = 1;
                    while (i10 != 0) {
                        int i11 = i6 ^ i10;
                        i10 = (i6 & i10) << 1;
                        i6 = i11;
                    }
                }
                String str = new String(iArr, 0, i6);
                int i12 = 1891590008 ^ 1761501275;
                int i13 = (i12 | (-406915677)) & ((~i12) | (~(-406915677)));
                int i14 = 77071697 ^ 1220267741;
                int i15 = (i14 | (-1277406479)) & ((~i14) | (~(-1277406479)));
                short sUU2 = (short) (C0478xe.UU() ^ i13);
                int iUU4 = C0478xe.UU();
                String strJU = XW.jU("\u0015\u007f", sUU2, (short) (((~i15) & iUU4) | ((~iUU4) & i15)));
                try {
                    Class<?> cls2 = Class.forName(str);
                    Field field2 = 0 != 0 ? cls2.getField(strJU) : cls2.getDeclaredField(strJU);
                    field2.setAccessible(true);
                    field2.set(null, context);
                } catch (Throwable th2) {
                }
            }
        }
    }
}
