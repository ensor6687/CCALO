package qe;

import java.lang.reflect.Field;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class FK {
    public static boolean UU = false;

    static {
        int iUU = Xe.UU() ^ (((~(-454847470)) & 45752728) | ((~45752728) & (-454847470)));
        int iUU2 = Bf.UU();
        String strUU = C0290cX.uU(")\u001ccz~", (short) (C0333iU.UU() ^ iUU), (short) (C0333iU.UU() ^ (((~1185728409) & iUU2) | ((~iUU2) & 1185728409))));
        String strKU = C0470xS.kU("+,", (short) (KK.UU() ^ (((~(-352077747)) & 352073998) | ((~352073998) & (-352077747)))));
        try {
            Class<?> cls = Class.forName(strUU);
            Field field = 0 != 0 ? cls.getField(strKU) : cls.getDeclaredField(strKU);
            field.setAccessible(true);
            field.set(null, false);
        } catch (Throwable th) {
        }
    }
}
