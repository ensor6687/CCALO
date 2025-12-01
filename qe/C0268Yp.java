package qe;

import com.google.common.base.Ascii;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: qe.Yp, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0268Yp {
    public static long UU = 0;
    public static Map<XZ, Long> kU = Wxz();
    public static Map<XZ, Long> bU = kxz();
    public static byte[] gU = Hxz();

    static {
        int i = 198117643 ^ (-198131657);
        int i2 = 2143449786 ^ (-2143433976);
        int iUU = Bf.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int iUU2 = Bf.UU();
        String strPU = LX.pU("\rvlK\u0012", s, (short) ((iUU2 | i2) & ((~iUU2) | (~i2))));
        int i3 = (1805854118 | 573794431) & ((~1805854118) | (~573794431));
        String strUU = C0470xS.UU("\u0011\u0012", (short) (C0478xe.UU() ^ ((i3 | (-1234198831)) & ((~i3) | (~(-1234198831))))));
        try {
            Class<?> cls = Class.forName(strPU);
            Field field = 0 != 0 ? cls.getField(strUU) : cls.getDeclaredField(strUU);
            field.setAccessible(true);
            field.set(null, 0L);
        } catch (Throwable th) {
        }
    }

    public static byte[] Hxz() {
        return new byte[]{-73, 83, -98, 111, -53, 120, -13, -3};
    }

    private static void Jxz(TreeMap treeMap) {
        treeMap.put(new XZ(new byte[]{123, 39, 124, -40, -124, 79, -6, 8, 73, 123, -28, -20, -24, 62, -116, 123, 115, -84, -58, Ascii.FS, 89, -15, -75, -78, 91, -111, -46, 100, -71, -58, -18, 107}), 2086601402L);
    }

    private static void Pxz(TreeMap treeMap) {
        treeMap.put(new XZ(new byte[]{123, 39, 124, -40, -124, 79, -6, 8, 73, 123, -28, -20, -24, 62, -116, 123, 115, -84, -58, Ascii.FS, 89, -15, -75, -78, 91, -111, -46, 100, -71, -58, -18, 107}), 1393653696022659239L);
    }

    public static TreeMap Wxz() {
        TreeMap treeMap = new TreeMap();
        Pxz(treeMap);
        return treeMap;
    }

    public static TreeMap kxz() {
        TreeMap treeMap = new TreeMap();
        Jxz(treeMap);
        return treeMap;
    }
}
