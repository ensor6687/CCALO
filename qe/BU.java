package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class BU {
    public static int bU = 0;
    public static double UU = 0.0d;
    public static String kU = "";

    public static C0354jx VU(int i, String str) {
        return (C0354jx) ((C0354jx) qa.prz(36053, new Object[0])).mnz(262664, Integer.valueOf(i), str);
    }

    public static boolean vU() throws Throwable {
        int iUU = C0333iU.UU() ^ ((1708915536 | 1561289716) & ((~1708915536) | (~1561289716)));
        int iUU2 = KK.UU() ^ (((~(-944975861)) & 774607572) | ((~774607572) & (-944975861)));
        int iUU3 = C0478xe.UU();
        short s = (short) (((~iUU) & iUU3) | ((~iUU3) & iUU));
        int iUU4 = C0478xe.UU();
        Object[] objArr = new Object[0];
        int i = 1540506344 ^ 905350543;
        int i2 = (i | 1847897161) & ((~i) | (~1847897161));
        int iUU5 = C0333iU.UU();
        Method declaredMethod = Class.forName(TL.JU("NE31u", s, (short) (((~iUU2) & iUU4) | ((~iUU4) & iUU2)))).getDeclaredMethod(C0520zr.VU("Z\u00194U", (short) (((~i2) & iUU5) | ((~iUU5) & i2))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
