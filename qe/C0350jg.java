package qe;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: qe.jg, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0350jg {
    private static long[] bU = null;
    private static String[] kU = Qxz();
    private static Map<Integer, Boolean> UU = new HashMap();
    private static final Object gU = new Object();

    public static boolean KU() {
        Boolean bool;
        int iMyPid = Process.myPid();
        synchronized (gU) {
            bool = UU.get(Integer.valueOf(iMyPid));
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!vU()) {
            synchronized (gU) {
                UU.put(Integer.valueOf(iMyPid), false);
            }
            return false;
        }
        String strUU = UU();
        for (String str : kU) {
            if (strUU.startsWith(str)) {
                synchronized (gU) {
                    UU.put(Integer.valueOf(iMyPid), true);
                }
                return true;
            }
        }
        synchronized (gU) {
            UU.put(Integer.valueOf(iMyPid), false);
        }
        return false;
    }

    public static boolean PU() {
        return Process.myUid() >= (C0333iU.UU() ^ (((~(-851853601)) & 169072291) | ((~169072291) & (-851853601))));
    }

    private static boolean QU(long j, long j2) {
        if (bU == null) {
            return false;
        }
        long[] jArr = bU;
        int length = jArr.length;
        for (int i = 0; i < length; i = (i & 1) + (i | 1)) {
            long j3 = jArr[i];
            if (j3 != 0 && j3 >= j && j3 <= j2) {
                return true;
            }
        }
        return false;
    }

    public static String[] Qxz() {
        return new String[]{"com.chinatrust.mobilebank:zexeuekezcxcyckceoqovozoxouoaowoghqhvhzhxhlhyhkhjhihwhfhbhgqcqoqqqpqvqmqnq"};
    }

    public static String UU() {
        if (Build.VERSION.SDK_INT >= ((2022519558 | 2022519578) & ((~2022519558) | (~2022519578)))) {
            return Application.getProcessName();
        }
        int i = (((~1225346086) & 992315947) | ((~992315947) & 1225346086)) ^ (-1915519509);
        int iUU = C0478xe.UU();
        try {
            Class<?> cls = Class.forName(QS.PU("KWLYUNH\u0011CQP\r\u001f@PDPBLP*=F835", (short) ((iUU | i) & ((~iUU) | (~i)))));
            short sUU = (short) (C0478xe.UU() ^ (((~(-687452855)) & 687458596) | ((~687458596) & (-687452855))));
            int[] iArr = new int["\u0002c0\u0017\f9ioH( yrjW\u0007_;".length()];
            Xr xr = new Xr("\u0002c0\u0017\f9ioH( yrjW\u0007_;");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s = C0495yd.UU[i2 % C0495yd.UU.length];
                int i3 = (sUU & sUU) + (sUU | sUU) + i2;
                int i4 = ((~i3) & s) | ((~s) & i3);
                iArr[i2] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = i2 ^ i5;
                    i5 = (i2 & i5) << 1;
                    i2 = i6;
                }
            }
            return (String) cls.getDeclaredMethod(new String(iArr, 0, i2), new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable th) {
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v80, types: [int] */
    public static boolean VU() throws Throwable {
        int iUU = KK.UU() ^ 377013258;
        int iUU2 = ZK.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int[] iArr = new int["_T\u001e6]".length()];
        Xr xr = new Xr("_T\u001e6]");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2)));
            s2 = (s2 & 1) + (s2 | 1);
        }
        Class<?> cls = Class.forName(new String(iArr, 0, s2));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int i = ((~1637615960) & 18817289) | ((~18817289) & 1637615960);
        int i2 = (i | 1619215383) & ((~i) | (~1619215383));
        int i3 = (879846515 | 879848250) & ((~879846515) | (~879848250));
        int iUU3 = ZK.UU();
        short s3 = (short) (((~i2) & iUU3) | ((~iUU3) & i2));
        int iUU4 = ZK.UU();
        short s4 = (short) ((iUU4 | i3) & ((~iUU4) | (~i3)));
        int[] iArr2 = new int["\u0018\u0019".length()];
        Xr xr2 = new Xr("\u0018\u0019");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2) - (s3 + i4);
            iArr2[i4] = abstractC0283bUUU2.kj((iBj & s4) + (iBj | s4));
            i4++;
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, i4), clsArr);
        try {
            declaredMethod.setAccessible(true);
            Context context = (Context) declaredMethod.invoke(null, objArr);
            int i5 = (1444667059 | 1594901059) & ((~1444667059) | (~1594901059));
            int i6 = ((~151771760) & i5) | ((~i5) & 151771760);
            int i7 = (2115179582 | 2115175679) & ((~2115179582) | (~2115175679));
            int iUU5 = ZK.UU();
            short s5 = (short) ((iUU5 | i6) & ((~iUU5) | (~i6)));
            int iUU6 = ZK.UU();
            short s6 = (short) ((iUU6 | i7) & ((~iUU6) | (~i7)));
            int[] iArr3 = new int["V\u007f1{4J=\u00036\\\u0017W\n/3fu>v;g\u0015\u000b".length()];
            Xr xr3 = new Xr("V\u007f1{4J=\u00036\\\u0017W\n/3fu>v;g\u0015\u000b");
            int i8 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                int i9 = i8 * s6;
                iArr3[i8] = abstractC0283bUUU3.kj(((i9 | s5) & ((~i9) | (~s5))) + iBj2);
                i8++;
            }
            Class<?> cls2 = Class.forName(new String(iArr3, 0, i8));
            Class<?>[] clsArr2 = new Class[0];
            Object[] objArr2 = new Object[0];
            int i10 = 2026316908 ^ 1973493427;
            int i11 = ((~224819929) & i10) | ((~i10) & 224819929);
            int iUU7 = GZ.UU();
            short s7 = (short) ((iUU7 | i11) & ((~iUU7) | (~i11)));
            int[] iArr4 = new int["\nT/\u0001vDnqQ\u0015upNB".length()];
            Xr xr4 = new Xr("\nT/\u0001vDnqQ\u0015upNB");
            short s8 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                int i12 = s7 + s8;
                iArr4[s8] = abstractC0283bUUU4.kj(iBj3 - ((s9 | i12) & ((~s9) | (~i12))));
                int i13 = 1;
                while (i13 != 0) {
                    int i14 = s8 ^ i13;
                    i13 = (s8 & i13) << 1;
                    s8 = i14 == true ? 1 : 0;
                }
            }
            Method method = cls2.getMethod(new String(iArr4, 0, s8), clsArr2);
            try {
                method.setAccessible(true);
                return !vU() && ((String) method.invoke(context, objArr2)).equals(UU());
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    public static List<Integer> bU() {
        ArrayList arrayList = new ArrayList();
        int iUU = C0478xe.UU() ^ (1393491191 ^ (-1565143496));
        int i = (1312024203 | 1557364006) & ((~1312024203) | (~1557364006));
        int i2 = ((~(-316726845)) & i) | ((~i) & (-316726845));
        int iUU2 = Xe.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int iUU3 = Xe.UU();
        File[] fileArrListFiles = new File(LX.pU("\u0016;\u000fd\nk", s, (short) ((iUU3 | i2) & ((~iUU3) | (~i2))))).listFiles();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        for (File file : fileArrListFiles) {
            try {
                arrayList.add(Integer.valueOf(Integer.decode(file.getName()).intValue()));
            } catch (Exception e) {
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [int] */
    public static boolean gU() {
        Object obj;
        int iUU = GZ.UU();
        int i = (921254439 | (-456028035)) & ((~921254439) | (~(-456028035)));
        String strVU = uq.vU("spve", (short) (KK.UU() ^ ((iUU | i) & ((~iUU) | (~i)))));
        int iUU2 = C0478xe.UU();
        int i2 = ((~(-785092447)) & 546270399) | ((~546270399) & (-785092447));
        int i3 = ((~i2) & iUU2) | ((~iUU2) & i2);
        int iUU3 = C0333iU.UU();
        int i4 = (iUU3 | 953468236) & ((~iUU3) | (~953468236));
        short sUU = (short) (C0478xe.UU() ^ i3);
        short sUU2 = (short) (C0478xe.UU() ^ i4);
        int[] iArr = new int["Hoh\\\n".length()];
        Xr xr = new Xr("Hoh\\\n");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s * sUU2) ^ sUU));
            s = (s & 1) + (s | 1);
        }
        String str = new String(iArr, 0, s);
        int i5 = (358493704 | 62019072) & ((~358493704) | (~62019072));
        int i6 = ((~384589184) & i5) | ((~i5) & 384589184);
        int iUU4 = GZ.UU();
        int i7 = 321951670 ^ 1056428742;
        String strBU = C0368kv.BU("C7", (short) (GZ.UU() ^ i6), (short) (GZ.UU() ^ ((iUU4 | i7) & ((~iUU4) | (~i7)))));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strBU) : cls.getDeclaredField(strBU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        return strVU.equals(obj);
    }

    public static List<C0241Nk> kU() throws IOException {
        int iUU = C0333iU.UU() ^ 953460987;
        int iUU2 = Xe.UU();
        File file = new File(ServiceConnectionC0361kT.gU("L\r\u000e\n|G\u000b{\u0002zB\u007fr\u0001\u0003", (short) (((~iUU) & iUU2) | ((~iUU2) & iUU))));
        ArrayList arrayList = new ArrayList();
        FileReader fileReader = new FileReader(file);
        try {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        fileReader.close();
                        return arrayList;
                    }
                    C0241Nk c0241Nk = new C0241Nk(line);
                    if (!QU(c0241Nk.bU, c0241Nk.UU)) {
                        arrayList.add(c0241Nk);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            try {
                fileReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean vU() {
        return PU() && !gU();
    }
}
