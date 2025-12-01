package qe;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Qf implements InterfaceC0296dZ {
    private final JSONObject UU;

    public Qf() {
        JSONObject jSONObject = new JSONObject();
        int iUU = C0333iU.UU() ^ (-953467572);
        int iUU2 = C0333iU.UU();
        int i = (1710404188 | (-1562778537)) & ((~1710404188) | (~(-1562778537)));
        int i2 = ((~i) & iUU2) | ((~iUU2) & i);
        short sUU = (short) (GZ.UU() ^ iUU);
        int iUU3 = GZ.UU();
        String strBU = C0368kv.BU("cX\"F\\", sUU, (short) (((~i2) & iUU3) | ((~iUU3) & i2)));
        int i3 = (1790686035 | 1790694001) & ((~1790686035) | (~1790694001));
        int iUU4 = C0333iU.UU();
        String strPU = QS.PU("^]", (short) (((~i3) & iUU4) | ((~iUU4) & i3)));
        try {
            Class<?> cls = Class.forName(strBU);
            Field field = 0 != 0 ? cls.getField(strPU) : cls.getDeclaredField(strPU);
            field.setAccessible(true);
            field.set(this, jSONObject);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [int] */
    public Qf(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            jSONObject = new JSONObject();
        }
        short sUU = (short) (Bf.UU() ^ ((((~1605790863) & 2084485215) | ((~2084485215) & 1605790863)) ^ (-596172820)));
        int[] iArr = new int["CoZ\u001eZ".length()];
        Xr xr = new Xr("CoZ\u001eZ");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (sUU & sUU) + (sUU | sUU);
            int i3 = (i2 & i) + (i2 | i);
            iArr[i] = abstractC0283bUUU.kj((((~i3) & s) | ((~s) & i3)) + iBj);
            i++;
        }
        String str2 = new String(iArr, 0, i);
        int i4 = 2042430264 ^ 498839796;
        int i5 = (i4 | 1678159656) & ((~i4) | (~1678159656));
        int i6 = 1605573391 ^ 2096107175;
        int i7 = (i6 | 591598621) & ((~i6) | (~591598621));
        short sUU2 = (short) (GZ.UU() ^ i5);
        int iUU = GZ.UU();
        short s2 = (short) ((iUU | i7) & ((~iUU) | (~i7)));
        int[] iArr2 = new int["rR".length()];
        Xr xr2 = new Xr("rR");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i8 = s3 * s2;
            int i9 = sUU2;
            while (i9 != 0) {
                int i10 = i8 ^ i9;
                i9 = (i8 & i9) << 1;
                i8 = i10;
            }
            iArr2[s3] = abstractC0283bUUU2.kj(iBj2 - (s4 ^ i8));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str3 = new String(iArr2, 0, s3);
        try {
            Class<?> cls = Class.forName(str2);
            Field field = 0 != 0 ? cls.getField(str3) : cls.getDeclaredField(str3);
            field.setAccessible(true);
            field.set(this, jSONObject);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    public static boolean QU() throws ClassNotFoundException {
        boolean zBooleanValue = true;
        short sUU = (short) (Bf.UU() ^ ((1546467511 ^ 1990762009) ^ (-713413479)));
        int[] iArr = new int["|\u000b\u0002\u0011\u000f\n\u0006P\u0013\u0018Sj\r\u000b\u001f\u0012".length()];
        Xr xr = new Xr("|\u000b\u0002\u0011\u000f\n\u0006P\u0013\u0018Sj\r\u000b\u001f\u0012");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = sUU;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - s);
            i++;
        }
        try {
            Class<?> cls = Class.forName(new String(iArr, 0, i));
            int i4 = 1128649704 ^ 635831982;
            int i5 = ((~1722013834) & i4) | ((~i4) & 1722013834);
            int i6 = (1427425702 ^ 156936628) ^ 1548632502;
            int iUU = GZ.UU();
            short s2 = (short) ((iUU | i5) & ((~iUU) | (~i5)));
            int iUU2 = GZ.UU();
            short s3 = (short) ((iUU2 | i6) & ((~iUU2) | (~i6)));
            int[] iArr2 = new int["x\u0004Uwu\n|}|\u000b\\\n\n\u000b\u0003\u0002\u0014\u0006\u0006".length()];
            Xr xr2 = new Xr("x\u0004Uwu\n|}|\u000b\\\n\n\u000b\u0003\u0002\u0014\u0006\u0006");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2) - ((s2 & s4) + (s2 | s4));
                iArr2[s4] = abstractC0283bUUU2.kj((iBj2 & s3) + (iBj2 | s3));
                s4 = (s4 & 1) + (s4 | 1);
            }
            zBooleanValue = ((Boolean) cls.getDeclaredMethod(new String(iArr2, 0, s4), new Class[0]).invoke(null, new Object[0])).booleanValue();
            return zBooleanValue;
        } catch (Exception e) {
            return zBooleanValue;
        }
    }

    public static void UU(String str) {
        if (C0267Yc.UU) {
            int iUU = Bf.UU();
            short s = (short) ((iUU | (-4500)) & ((~iUU) | (~(-4500))));
            int iUU2 = Bf.UU();
            TL.JU("B\u0010]9$Q", s, (short) (((~(-15634)) & iUU2) | ((~iUU2) & (-15634))));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v107, types: [int] */
    public static int gU(int i, long j) throws Throwable {
        int iUU = KK.UU() ^ (((~111579419) & 288922681) | ((~288922681) & 111579419));
        int i2 = (((~iUU) & i) | ((~i) & iUU)) << 7;
        int i3 = (i2 | 65) & ((~i2) | (~65));
        int iBU = (int) ((C0478xe.bU() ^ 5144850257926219320L) & j);
        String strVU = C0520zr.VU("!i\u0019(\b", (short) (Bf.UU() ^ ((1073328624 | (-1073322000)) & ((~1073328624) | (~(-1073322000))))));
        int i4 = (1972383842 | 1972383858) & ((~1972383842) | (~1972383858));
        int i5 = Integer.parseInt(strVU, i4);
        int i6 = ((~iBU) & i5) | ((~i5) & iBU);
        int iUU2 = C0478xe.UU() ^ 239389583;
        int iUU3 = GZ.UU();
        int i7 = Integer.parseInt(ServiceConnectionC0361kT.gU("\u001f$.", (short) (((~iUU2) & iUU3) | ((~iUU3) & iUU2))), i4);
        int i8 = i6 << ((i7 & (-650)) + (i7 | (-650)));
        int i9 = i6;
        while (i9 != 0) {
            int i10 = i8 ^ i9;
            i9 = (i8 & i9) << 1;
            i8 = i10;
        }
        int i11 = i8 * ((i6 << 2) + i6);
        int i12 = (i6 & i11) + (i6 | i11);
        int iUU4 = C0333iU.UU();
        int i13 = ((~821556649) & 136519603) | ((~136519603) & 821556649);
        int i14 = ((~i13) & iUU4) | ((~iUU4) & i13);
        int iUU5 = KK.UU();
        Class<?> cls = Class.forName(C0317gZ.KU("3&m\u0019\"", (short) ((iUU5 | i14) & ((~iUU5) | (~i14)))));
        Class<?>[] clsArr = {Integer.TYPE};
        Object[] objArr = {Integer.valueOf(i12)};
        Method declaredMethod = cls.getDeclaredMethod(C0300eb.QU("KJ", (short) (ZK.UU() ^ ((817680074 | 817683433) & ((~817680074) | (~817683433))))), clsArr);
        try {
            declaredMethod.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod.invoke(null, objArr)).intValue();
            int i15 = ((~iIntValue) & i3) | ((~i3) & iIntValue);
            byte b = (byte) ((-1) - (((-1) - (4907263695535831736L ^ 4907263695535831735L)) | ((-1) - j)));
            int i16 = ((528573291 | 2112959623) & ((~528573291) | (~2112959623))) ^ (-1651508851);
            int i17 = ((~(-2100346712)) & 2100346638) | ((~2100346638) & (-2100346712));
            int iUU6 = Bf.UU();
            short s = (short) (((~i16) & iUU6) | ((~iUU6) & i16));
            short sUU = (short) (Bf.UU() ^ i17);
            int[] iArr = new int["SR".length()];
            Xr xr = new Xr("SR");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s2] = abstractC0283bUUU.kj((((s & s2) + (s | s2)) + abstractC0283bUUU.bj(iHm)) - sUU);
                int i18 = 1;
                while (i18 != 0) {
                    int i19 = s2 ^ i18;
                    i18 = (s2 & i18) << 1;
                    s2 = i19 == true ? 1 : 0;
                }
            }
            int i20 = Integer.parseInt(new String(iArr, 0, s2), i4);
            int i21 = 20;
            while (i21 != 0) {
                int i22 = i20 ^ i21;
                i21 = (i20 & i21) << 1;
                i20 = i22;
            }
            int i23 = (448499877 | 1756097883) & ((~448499877) | (~1756097883));
            Class<?> cls2 = Class.forName(C0470xS.kU("&\u001bd\u0012\u001d", (short) (ZK.UU() ^ (((~1913679951) & i23) | ((~i23) & 1913679951)))));
            Class<?>[] clsArr2 = {Integer.TYPE};
            Object[] objArr2 = {Integer.valueOf(i15 ^ (i20 << b))};
            int i24 = (((~628203802) & 1018177652) | ((~1018177652) & 628203802)) ^ 432127406;
            int i25 = ((973599780 | 1517442448) & ((~973599780) | (~1517442448))) ^ 1618321708;
            int iUU7 = C0333iU.UU();
            short s3 = (short) ((iUU7 | i24) & ((~iUU7) | (~i24)));
            int iUU8 = C0333iU.UU();
            short s4 = (short) ((iUU8 | i25) & ((~iUU8) | (~i25)));
            int[] iArr2 = new int["?>".length()];
            Xr xr2 = new Xr("?>");
            short s5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = s3 + s5 + abstractC0283bUUU2.bj(iHm2);
                int i26 = s4;
                while (i26 != 0) {
                    int i27 = iBj ^ i26;
                    i26 = (iBj & i26) << 1;
                    iBj = i27;
                }
                iArr2[s5] = abstractC0283bUUU2.kj(iBj);
                s5 = (s5 & 1) + (s5 | 1);
            }
            Method declaredMethod2 = cls2.getDeclaredMethod(new String(iArr2, 0, s5), clsArr2);
            try {
                declaredMethod2.setAccessible(true);
                return ((Integer) declaredMethod2.invoke(null, objArr2)).intValue();
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    public static int kU(int i, long j) throws Throwable {
        long jBU = KK.bU();
        int i2 = i ^ (((397876298 | 397876438) & ((~397876298) | (~397876438))) << ((byte) ((-1) - (((-1) - ((jBU | (-7262525668339441049L)) & ((~jBU) | (~(-7262525668339441049L))))) | ((-1) - j)))));
        int i3 = 811815491 ^ (-811815494);
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | i3) & ((~iUU) | (~i3)));
        int[] iArr = new int["SH\u0012?J".length()];
        Xr xr = new Xr("SH\u0012?J");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i5 = (s & s) + (s | s);
            iArr[i4] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i5 & i4) + (i5 | i4)));
            i4 = (i4 & 1) + (i4 | 1);
        }
        Class<?> cls = Class.forName(new String(iArr, 0, i4));
        Class<?>[] clsArr = {Integer.TYPE};
        Object[] objArr = {Integer.valueOf(i2)};
        int i6 = (((~1434170671) & 2017412737) | ((~2017412737) & 1434170671)) ^ 759470862;
        int iUU2 = GZ.UU();
        int i7 = 777622360 ^ 60726505;
        int i8 = ((~i7) & iUU2) | ((~iUU2) & i7);
        short sUU = (short) (GZ.UU() ^ i6);
        int iUU3 = GZ.UU();
        Method declaredMethod = cls.getDeclaredMethod(XW.jU("rS", sUU, (short) ((iUU3 | i8) & ((~iUU3) | (~i8)))), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return ((Integer) declaredMethod.invoke(null, objArr)).intValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v59, types: [int] */
    public C0480xr Ua(XU xu) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        int i = (868261207 | 82126688) & ((~868261207) | (~82126688));
        String strVU = uq.vU("+\u001ee\b$", (short) (C0333iU.UU() ^ (((~925224808) & i) | ((~i) & 925224808))));
        int iUU = C0478xe.UU();
        int i2 = 2035637083 ^ (-1997664619);
        int i3 = ((~i2) & iUU) | ((~iUU) & i2);
        int iUU2 = ZK.UU() ^ ((250755043 | (-1820549244)) & ((~250755043) | (~(-1820549244))));
        short sUU = (short) (qd.UU() ^ i3);
        int iUU3 = qd.UU();
        String strQU = LK.qU("%\u007f", sUU, (short) ((iUU3 | iUU2) & ((~iUU3) | (~iUU2))));
        try {
            Class<?> cls = Class.forName(strVU);
            Field field = 0 != 0 ? cls.getField(strQU) : cls.getDeclaredField(strQU);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        if (!((JSONObject) obj).has(xu.toString())) {
            JSONObject jSONObject = new JSONObject();
            int i4 = (561706939 | 561679765) & ((~561706939) | (~561679765));
            int i5 = (1144681118 ^ 1532000016) ^ 527047194;
            int iUU4 = C0333iU.UU();
            short s = (short) ((iUU4 | i4) & ((~iUU4) | (~i4)));
            int iUU5 = C0333iU.UU();
            String strBU = C0368kv.BU("\u001a\u000fX|\u0013", s, (short) ((iUU5 | i5) & ((~iUU5) | (~i5))));
            int i6 = (656714844 | 322023154) & ((~656714844) | (~322023154));
            int i7 = (i6 | (-873800133)) & ((~i6) | (~(-873800133)));
            int iUU6 = Xe.UU();
            short s2 = (short) (((~i7) & iUU6) | ((~iUU6) & i7));
            int[] iArr = new int["-,".length()];
            Xr xr = new Xr("-,");
            int i8 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int i9 = s2 + s2 + s2;
                iArr[i8] = abstractC0283bUUU.kj((i9 & i8) + (i9 | i8) + abstractC0283bUUU.bj(iHm));
                i8++;
            }
            String str = new String(iArr, 0, i8);
            try {
                Class<?> cls2 = Class.forName(strBU);
                Field field2 = 0 != 0 ? cls2.getField(str) : cls2.getDeclaredField(str);
                field2.setAccessible(true);
                obj3 = field2.get(this);
            } catch (Throwable th2) {
                obj3 = null;
            }
            try {
                ((JSONObject) obj3).put(xu.toString(), jSONObject);
            } catch (JSONException e) {
            }
        }
        try {
            int i10 = 548414863 ^ 1952203554;
            int i11 = (i10 | (-1424783314)) & ((~i10) | (~(-1424783314)));
            int iUU7 = Xe.UU();
            short s3 = (short) (((~i11) & iUU7) | ((~iUU7) & i11));
            int[] iArr2 = new int["\u001a=s\u007f\u0005".length()];
            Xr xr2 = new Xr("\u001a=s\u007f\u0005");
            int i12 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                short s4 = C0495yd.UU[i12 % C0495yd.UU.length];
                int i13 = s3 + s3;
                int i14 = i12;
                while (i14 != 0) {
                    int i15 = i13 ^ i14;
                    i14 = (i13 & i14) << 1;
                    i13 = i15;
                }
                iArr2[i12] = abstractC0283bUUU2.kj(((s4 | i13) & ((~s4) | (~i13))) + iBj);
                i12 = (i12 & 1) + (i12 | 1);
            }
            String str2 = new String(iArr2, 0, i12);
            int i16 = 830996797 ^ 2003425938;
            int i17 = ((~(-1189193757)) & i16) | ((~i16) & (-1189193757));
            int i18 = (1064236342 ^ 679701300) ^ (-401471883);
            int iUU8 = Bf.UU();
            short s5 = (short) (((~i17) & iUU8) | ((~iUU8) & i17));
            int iUU9 = Bf.UU();
            short s6 = (short) ((iUU9 | i18) & ((~iUU9) | (~i18)));
            int[] iArr3 = new int["\u0007~".length()];
            Xr xr3 = new Xr("\u0007~");
            short s7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                short s8 = C0495yd.UU[s7 % C0495yd.UU.length];
                int i19 = (s7 * s6) + s5;
                iArr3[s7] = abstractC0283bUUU3.kj(iBj2 - ((s8 | i19) & ((~s8) | (~i19))));
                s7 = (s7 & 1) + (s7 | 1);
            }
            String str3 = new String(iArr3, 0, s7);
            try {
                Class<?> cls3 = Class.forName(str2);
                Field field3 = 0 != 0 ? cls3.getField(str3) : cls3.getDeclaredField(str3);
                field3.setAccessible(true);
                obj2 = field3.get(this);
            } catch (Throwable th3) {
                obj2 = null;
            }
            return new C0480xr(this, (JSONObject) ((JSONObject) obj2).get(xu.toString()));
        } catch (JSONException e2) {
            return null;
        }
    }

    public String toString() {
        Object obj;
        int iUU = Xe.UU() ^ 430312904;
        int iUU2 = Xe.UU();
        String strUU = C0470xS.UU("UJ\u00148N", (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU))));
        int i = 1855978198 ^ 304964625;
        int i2 = (i | 2092089522) & ((~i) | (~2092089522));
        int iUU3 = GZ.UU() ^ 768041884;
        int iUU4 = GZ.UU();
        String strXU = ServiceConnectionC0361kT.XU("\u0017\u0018", (short) ((iUU4 | i2) & ((~iUU4) | (~i2))), (short) (GZ.UU() ^ iUU3));
        try {
            Class<?> cls = Class.forName(strUU);
            Field field = 0 != 0 ? cls.getField(strXU) : cls.getDeclaredField(strXU);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        return ((JSONObject) obj).toString();
    }
}
