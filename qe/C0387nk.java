package qe;

import android.content.Context;
import java.lang.reflect.Field;

/* renamed from: qe.nk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0387nk {
    public static Context UU = null;
    public static Object bU = null;
    public static String kU = null;

    static {
        int i = ((~(-1689980934)) & 1689996208) | ((~1689996208) & (-1689980934));
        int iUU = C0478xe.UU();
        String strKU = C0317gZ.KU("K>\u0006EA", (short) (((~i) & iUU) | ((~iUU) & i)));
        int iUU2 = qd.UU();
        int i2 = ((~(-1246871769)) & 1845956313) | ((~1845956313) & (-1246871769));
        int i3 = ((~i2) & iUU2) | ((~iUU2) & i2);
        int iUU3 = C0478xe.UU();
        String strQU = C0300eb.QU("\u007f~", (short) ((iUU3 | i3) & ((~iUU3) | (~i3))));
        try {
            Class<?> cls = Class.forName(strKU);
            Field field = 0 != 0 ? cls.getField(strQU) : cls.getDeclaredField(strQU);
            field.setAccessible(true);
            field.set(null, null);
        } catch (Throwable th) {
        }
    }
}
