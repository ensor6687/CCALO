package qe;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: qe.Yv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0269Yv {
    public static final Pattern KU;
    public static final Charset UU;
    public static final TimeZone bU;
    public static final byte[] kU = new byte[0];
    public static final String[] gU = new String[0];

    static {
        short sUU = (short) (Xe.UU() ^ (-8824));
        int[] iArr = new int["\t\t{co".length()];
        Xr xr = new Xr("\t\t{co");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (((sUU & sUU) + (sUU | sUU)) + i));
            i = (i & 1) + (i | 1);
        }
        UU = Charset.forName(new String(iArr, 0, i));
        short sUU2 = (short) (C0333iU.UU() ^ 31543);
        int iUU = C0333iU.UU();
        bU = TimeZone.getTimeZone(XW.jU("[|d", sUU2, (short) (((~1887) & iUU) | ((~iUU) & 1887))));
        KU = Pattern.compile(uq.vU("\u00057\u000b\u0007\u001aA\fD&\u0011)?\u0013\"B\u0016y\u0005,v7\u0011{\u0014\u000f\u00020{\u0002T~1\u0019 h\u0017kh", (short) (ZK.UU() ^ 31518)));
    }

    private C0269Yv() {
    }

    public static <K, V> Map<K, V> GU(Map<K, V> map) {
        return (Map) nBz(247218, map);
    }

    public static void IU(Closeable closeable) {
        nBz(36055, closeable);
    }

    public static <T> List<T> XU(List<T> list) {
        return (List) nBz(298716, list);
    }

    public static boolean Xe(OV ov, int i, TimeUnit timeUnit) throws IOException {
        return ((Boolean) nBz(329625, ov, Integer.valueOf(i), timeUnit)).booleanValue();
    }

    public static void iU(Closeable closeable, Closeable closeable2) throws IOException {
        nBz(324454, closeable, closeable2);
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x04fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object nBz(int r13, java.lang.Object... r14) {
        /*
            Method dump skipped, instructions count: 2280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0269Yv.nBz(int, java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T[] qe(Class<T> cls, T[] tArr, T[] tArr2) {
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i = 0;
        while (i < length) {
            Object[] objArr = tArr[i];
            int length2 = tArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                T t = tArr2[i2];
                if (objArr.equals(t)) {
                    arrayList.add(t);
                    break;
                }
                i2++;
            }
            int i3 = 1;
            while (i3 != 0) {
                int i4 = i ^ i3;
                i3 = (i & i3) << 1;
                i = i4;
            }
        }
        return (T[]) arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, arrayList.size()));
    }

    public static <T> List<T> uU(T... tArr) {
        return (List) nBz(293567, tArr);
    }
}
