package qe;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class PZ {
    private final String UU;
    private final String bU;
    final /* synthetic */ IK kU;

    public PZ(IK ik, String str, String str2) {
        this.kU = ik;
        int i = ((1657033253 | 1638191280) & ((~1657033253) | (~1638191280))) ^ 56661529;
        short sUU = (short) (GZ.UU() ^ (1240450959 ^ 1240460511));
        int iUU = GZ.UU();
        String strPU = LX.pU("\u0011d<\u0005u", sUU, (short) ((iUU | i) & ((~iUU) | (~i))));
        int iUU2 = C0478xe.UU();
        int i2 = ((~239401479) & iUU2) | ((~iUU2) & 239401479);
        int iUU3 = GZ.UU();
        String strUU = C0470xS.UU("\u000f\u0010", (short) (((~i2) & iUU3) | ((~iUU3) & i2)));
        try {
            Class<?> cls = Class.forName(strPU);
            Field field = 0 != 0 ? cls.getField(strUU) : cls.getDeclaredField(strUU);
            field.setAccessible(true);
            field.set(this, str);
        } catch (Throwable th) {
        }
        int i3 = (1214075202 | 1214075769) & ((~1214075202) | (~1214075769));
        int i4 = ((1114509022 | 364932209) & ((~1114509022) | (~364932209))) ^ 1471031422;
        int iUU4 = C0333iU.UU();
        short s = (short) (((~i3) & iUU4) | ((~iUU4) & i3));
        int iUU5 = C0333iU.UU();
        short s2 = (short) (((~i4) & iUU5) | ((~iUU5) & i4));
        int[] iArr = new int["{p:]h".length()];
        Xr xr = new Xr("{p:]h");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i5] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + i5)) + s2);
            i5++;
        }
        String str3 = new String(iArr, 0, i5);
        int i6 = (1612077442 | (-1612078888)) & ((~1612077442) | (~(-1612078888)));
        int i7 = ((~(-395992899)) & 395968969) | ((~395968969) & (-395992899));
        short sUU2 = (short) (Bf.UU() ^ i6);
        int iUU6 = Bf.UU();
        String strJU = TL.JU("\u0006u", sUU2, (short) ((iUU6 | i7) & ((~iUU6) | (~i7))));
        try {
            Class<?> cls2 = Class.forName(str3);
            Field field2 = 0 != 0 ? cls2.getField(strJU) : cls2.getDeclaredField(strJU);
            field2.setAccessible(true);
            field2.set(this, str2);
        } catch (Throwable th2) {
        }
    }

    public static String UU(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    public static boolean VU(File file) {
        try {
            int i = (358002869 ^ 1400246206) ^ 1176557328;
            int iUU = ZK.UU();
            Class<?> cls = Class.forName(C0520zr.VU("$H[\"/Rim>OCN\u0006O}%fD\u001e+`", (short) ((iUU | i) & ((~iUU) | (~i)))));
            Class<?>[] clsArr = new Class[1];
            clsArr[0] = Class.forName(ServiceConnectionC0361kT.gU("qg{e1kp.Egia", (short) (C0333iU.UU() ^ (424605854 ^ 424587659))));
            Object[] objArr = {file};
            Constructor<?> constructor = cls.getConstructor(clsArr);
            try {
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(objArr);
                int i2 = (((~1138724492) & 2016716423) | ((~2016716423) & 1138724492)) ^ (-1005287820);
                int iUU2 = Bf.UU();
                short s = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
                int[] iArr = new int["4*>(s:8,.n:(.j\u0016$*~!#\u001b".length()];
                Xr xr = new Xr("4*>(s:8,.n:(.j\u0016$*~!#\u001b");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = s;
                    int i3 = s;
                    while (i3 != 0) {
                        int i4 = s3 ^ i3;
                        i3 = (s3 & i3) << 1;
                        s3 = i4 == true ? 1 : 0;
                    }
                    int i5 = (s3 & s2) + (s3 | s2);
                    while (iBj != 0) {
                        int i6 = i5 ^ iBj;
                        iBj = (i5 & iBj) << 1;
                        i5 = i6;
                    }
                    iArr[s2] = abstractC0283bUUU.kj(i5);
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = s2 ^ i7;
                        i7 = (s2 & i7) << 1;
                        s2 = i8 == true ? 1 : 0;
                    }
                }
                Class<?> cls2 = Class.forName(new String(iArr, 0, s2));
                Class<?>[] clsArr2 = new Class[0];
                Object[] objArr2 = new Object[0];
                short sUU = (short) (Bf.UU() ^ (1889226097 ^ (-1889220287)));
                int[] iArr2 = new int["%/38+".length()];
                Xr xr2 = new Xr("%/38+");
                int i9 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[i9] = abstractC0283bUUU2.kj(((sUU | i9) & ((~sUU) | (~i9))) + abstractC0283bUUU2.bj(iHm2));
                    i9++;
                }
                Method method = cls2.getMethod(new String(iArr2, 0, i9), clsArr2);
                try {
                    method.setAccessible(true);
                    method.invoke(objNewInstance, objArr2);
                    return true;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (Exception e3) {
            return false;
        }
    }

    public String AQ() {
        Object obj;
        int iUU = ZK.UU() ^ (-1651602736);
        int i = 103341142 ^ (-103318863);
        int iUU2 = C0478xe.UU();
        short s = (short) (((~iUU) & iUU2) | ((~iUU2) & iUU));
        int iUU3 = C0478xe.UU();
        String strGU = C0388nq.GU("\u000b}Efo", s, (short) (((~i) & iUU3) | ((~iUU3) & i)));
        int i2 = (1053346004 | 156343092) & ((~1053346004) | (~156343092));
        String strBU = C0470xS.bU("K?", (short) (KK.UU() ^ (((~(-932777927)) & i2) | ((~i2) & (-932777927)))));
        try {
            Class<?> cls = Class.forName(strGU);
            Field field = 0 != 0 ? cls.getField(strBU) : cls.getDeclaredField(strBU);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        return (String) obj;
    }

    public String YQ() {
        Object obj;
        int i = (1836551792 | 1673644207) & ((~1836551792) | (~1673644207));
        int i2 = (i | 246838944) & ((~i) | (~246838944));
        int iUU = Bf.UU();
        int i3 = 2099595342 ^ 998880768;
        int i4 = (iUU | i3) & ((~iUU) | (~i3));
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int iUU3 = C0333iU.UU();
        short s2 = (short) ((iUU3 | i4) & ((~iUU3) | (~i4)));
        int[] iArr = new int["cV\u001e?H".length()];
        Xr xr = new Xr("cV\u001e?H");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i6 = s + i5;
            while (iBj != 0) {
                int i7 = i6 ^ iBj;
                iBj = (i6 & iBj) << 1;
                i6 = i7;
            }
            iArr[i5] = abstractC0283bUUU.kj(i6 - s2);
            i5++;
        }
        String str = new String(iArr, 0, i5);
        int iUU4 = Bf.UU();
        int i8 = ((~(-18886222)) & 1200395083) | ((~1200395083) & (-18886222));
        String strKU = C0470xS.kU("hi", (short) (qd.UU() ^ ((iUU4 | i8) & ((~iUU4) | (~i8)))));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strKU) : cls.getDeclaredField(strKU);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        return (String) obj;
    }
}
