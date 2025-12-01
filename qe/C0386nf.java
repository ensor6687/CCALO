package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Proxy;

/* renamed from: qe.nf, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0386nf {
    public static boolean UU() throws Throwable {
        int iUU = ZK.UU();
        int i = (1243238342 | 678126619) & ((~1243238342) | (~678126619));
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int iUU2 = C0333iU.UU();
        Class<?> cls = Class.forName(C0470xS.UU("wl6Pp", (short) ((iUU2 | i2) & ((~iUU2) | (~i2)))));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int iUU3 = KK.UU();
        int i3 = ((~(-377011778)) & iUU3) | ((~iUU3) & (-377011778));
        int iUU4 = qd.UU();
        short s = (short) (((~i3) & iUU4) | ((~iUU4) & i3));
        short sUU = (short) (qd.UU() ^ (1102988079 ^ (-1102992280)));
        int[] iArr = new int["o\u0004aZU".length()];
        Xr xr = new Xr("o\u0004aZU");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2));
            iArr[s2] = abstractC0283bUUU.kj((iBj & sUU) + (iBj | sUU));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, s2), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static boolean kU(C0234Kv c0234Kv, Proxy.Type type) {
        return !((Boolean) c0234Kv.mnz(453203, new Object[0])).booleanValue() && type == Proxy.Type.HTTP;
    }
}
