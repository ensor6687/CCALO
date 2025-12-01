package qe;

import java.lang.reflect.Field;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Hg {
    protected static final long UU = 50;
    protected static final ReentrantLock bU = null;

    static {
        ReentrantLock reentrantLock = new ReentrantLock(true);
        int i = 728748848 ^ 573698397;
        int i2 = (i | 157163523) & ((~i) | (~157163523));
        short sUU = (short) (C0333iU.UU() ^ (1185870795 ^ 1185868717));
        int iUU = C0333iU.UU();
        String strBU = C0368kv.BU("I>\b#C", sUU, (short) ((iUU | i2) & ((~iUU) | (~i2))));
        int i3 = (((~1674286276) & 583156252) | ((~583156252) & 1674286276)) ^ (-1091170319);
        int iUU2 = C0478xe.UU();
        String strPU = QS.PU("\u0016\b", (short) ((iUU2 | i3) & ((~iUU2) | (~i3))));
        try {
            Class<?> cls = Class.forName(strBU);
            Field field = 0 != 0 ? cls.getField(strPU) : cls.getDeclaredField(strPU);
            field.setAccessible(true);
            field.set(null, reentrantLock);
        } catch (Throwable th) {
        }
    }
}
