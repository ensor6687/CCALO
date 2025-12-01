package qe;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Xd {
    private static final int UU = 5000;
    private static long bU = 0;
    private static List<PackageInfo> kU = new ArrayList();
    private static final Object gU = new Object();

    private Xd() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v58, types: [int] */
    /* JADX WARN: Type inference failed for: r0v65, types: [int] */
    public static List<PackageInfo> UU(Context context) {
        synchronized (gU) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = bU;
            long j2 = ((~4207956724697657632L) & 4207956724697653928L) | ((~4207956724697653928L) & 4207956724697657632L);
            if (jElapsedRealtime < (j & j2) + (j | j2)) {
                return kU;
            }
            try {
                int i = 947028971 ^ (-947045084);
                int iUU = Xe.UU();
                short s = (short) (((~i) & iUU) | ((~iUU) & i));
                int[] iArr = new int["\t\u0015\n\u0017\u0013\f\u0006N\u0003\u000e\f\u0011\u0001\t\u000eFZ\u0006\u0004\tx\u000b\u0006".length()];
                Xr xr = new Xr("\t\u0015\n\u0017\u0013\f\u0006N\u0003\u000e\f\u0011\u0001\t\u000eFZ\u0006\u0004\tx\u000b\u0006");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s + s2;
                    iArr[s2] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                Object[] objArr = new Object[0];
                Method method = Class.forName(new String(iArr, 0, s2)).getMethod(C0317gZ.KU("\u000b\b\u0016p\u0001\u0002\t}\u0003\u007ffy\u0006w|y\u0006", (short) (ZK.UU() ^ ((1314715849 | 1314690112) & ((~1314715849) | (~1314690112))))), new Class[0]);
                try {
                    method.setAccessible(true);
                    PackageManager packageManager = (PackageManager) method.invoke(context, objArr);
                    int i3 = (2085464614 | (-2085476264)) & ((~2085464614) | (~(-2085476264)));
                    int iUU2 = qd.UU();
                    short s3 = (short) (((~i3) & iUU2) | ((~iUU2) & i3));
                    int[] iArr2 = new int["\"0'6,'#m\u001c))0\u001a$+e!\u001f`\u0004\u000e\u0011\u001a\u0011\u0010\u000fw\r\u0013\u0007\u000e\r\u0013".length()];
                    Xr xr2 = new Xr("\"0'6,'#m\u001c))0\u001a$+e!\u001f`\u0004\u000e\u0011\u001a\u0011\u0010\u000fw\r\u0013\u0007\u000e\r\u0013");
                    short s4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i4 = (s3 | s4) & ((~s3) | (~s4));
                        while (iBj2 != 0) {
                            int i5 = i4 ^ iBj2;
                            iBj2 = (i4 & iBj2) << 1;
                            i4 = i5;
                        }
                        iArr2[s4] = abstractC0283bUUU2.kj(i4);
                        s4 = (s4 & 1) + (s4 | 1);
                    }
                    Class<?> cls = Class.forName(new String(iArr2, 0, s4));
                    Class<?>[] clsArr = {Integer.TYPE};
                    Object[] objArr2 = {0};
                    int i6 = (1271226474 | (-1271226762)) & ((~1271226474) | (~(-1271226762)));
                    int i7 = ((226128536 | 1128895026) & ((~226128536) | (~1128895026))) ^ (-1312003143);
                    int iUU3 = qd.UU();
                    short s5 = (short) ((iUU3 | i6) & ((~iUU3) | (~i6)));
                    int iUU4 = qd.UU();
                    Method method2 = cls.getMethod(C0290cX.uU("[Xf:^bbNXWOM8HIPEJGT", s5, (short) ((iUU4 | i7) & ((~iUU4) | (~i7)))), clsArr);
                    try {
                        method2.setAccessible(true);
                        kU = (List) method2.invoke(packageManager, objArr2);
                        bU = SystemClock.elapsedRealtime();
                        return kU;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (Exception e3) {
                return kU;
            }
        }
    }
}
