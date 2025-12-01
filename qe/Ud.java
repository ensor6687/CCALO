package qe;

import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Ud {
    private final JSONObject UU;
    final /* synthetic */ yb bU;

    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    public Ud(yb ybVar, JSONObject jSONObject) {
        this.bU = ybVar;
        int i = ((~1079434145) & 789912333) | ((~789912333) & 1079434145);
        short sUU = (short) (Bf.UU() ^ ((i | (-1866717901)) & ((~i) | (~(-1866717901)))));
        int[] iArr = new int["A6\u007f(8".length()];
        Xr xr = new Xr("A6\u007f(8");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | s) & ((~sUU) | (~s))));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s);
        int i4 = (1191748109 | (-1191750484)) & ((~1191748109) | (~(-1191750484)));
        int i5 = 1340771538 ^ 56783247;
        int i6 = (i5 | (-1284044031)) & ((~i5) | (~(-1284044031)));
        int iUU = qd.UU();
        short s2 = (short) ((iUU | i4) & ((~iUU) | (~i4)));
        int iUU2 = qd.UU();
        short s3 = (short) (((~i6) & iUU2) | ((~iUU2) & i6));
        int[] iArr2 = new int["\u0005T".length()];
        Xr xr2 = new Xr("\u0005T");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s4 * s3) ^ s2));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s4 ^ i7;
                i7 = (s4 & i7) << 1;
                s4 = i8 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s4);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            field.set(this, jSONObject);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v45, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v58, types: [int] */
    /* JADX WARN: Type inference failed for: r0v75, types: [java.lang.Throwable] */
    public void HX(JK jk, Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        int i = 2043104716 ^ 2043097514;
        int iUU = qd.UU() ^ (872633442 ^ 274069896);
        int iUU2 = C0333iU.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int iUU3 = C0333iU.UU();
        short s2 = (short) ((iUU3 | iUU) & ((~iUU3) | (~iUU)));
        int[] iArr = new int["\u001c\u0011Z\u0003\u0013".length()];
        Xr xr = new Xr("\u001c\u0011Z\u0003\u0013");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i3 = i2;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
            iArr[i2] = abstractC0283bUUU.kj((iBj - s3) - s2);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i2 ^ i5;
                i5 = (i2 & i5) << 1;
                i2 = i6;
            }
        }
        String str = new String(iArr, 0, i2);
        short sUU = (short) (C0333iU.UU() ^ (((~794203905) & 794199137) | ((~794199137) & 794203905)));
        int[] iArr2 = new int["TS".length()];
        Xr xr2 = new Xr("TS");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = sUU;
            int i8 = sUU;
            while (i8 != 0) {
                int i9 = s4 ^ i8;
                i8 = (s4 & i8) << 1;
                s4 = i9 == true ? 1 : 0;
            }
            int i10 = (s4 & sUU) + (s4 | sUU);
            iArr2[i7] = abstractC0283bUUU2.kj((i10 & i7) + (i10 | i7) + iBj2);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i7 ^ i11;
                i11 = (i7 & i11) << 1;
                i7 = i12;
            }
        }
        String str2 = new String(iArr2, 0, i7);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj2 = field.get(this);
        } catch (Throwable th) {
            obj2 = null;
        }
        if (((JSONObject) obj2).has(jk.toString())) {
            return;
        }
        try {
            if (obj == null) {
                String strXU = Lq.xU("J\r%3S", (short) (C0478xe.UU() ^ (((~(-475065385)) & 475062714) | ((~475062714) & (-475065385)))));
                int i13 = 660378150 ^ 306843837;
                int i14 = ((~890695117) & i13) | ((~i13) & 890695117);
                int i15 = (613737744 | 613732782) & ((~613737744) | (~613732782));
                int iUU4 = ZK.UU();
                short s5 = (short) ((iUU4 | i14) & ((~iUU4) | (~i14)));
                int iUU5 = ZK.UU();
                String strPU = LX.pU("a\u0001", s5, (short) ((iUU5 | i15) & ((~iUU5) | (~i15))));
                try {
                    Class<?> cls2 = Class.forName(strXU);
                    Field field2 = 0 != 0 ? cls2.getField(strPU) : cls2.getDeclaredField(strPU);
                    field2.setAccessible(true);
                    obj4 = field2.get(this);
                } catch (Throwable th2) {
                    obj4 = null;
                }
                ((JSONObject) obj4).put(jk.toString(), new JSONObject());
            } else {
                short sUU2 = (short) (ZK.UU() ^ (((~1546616353) & 1546597212) | ((~1546597212) & 1546616353)));
                int[] iArr3 = new int["\u000e\u0003Lt\u0005".length()];
                Xr xr3 = new Xr("\u000e\u0003Lt\u0005");
                short s6 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[s6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (sUU2 + s6));
                    s6 = (s6 & 1) + (s6 | 1);
                }
                String str3 = new String(iArr3, 0, s6);
                int i16 = ((~263901856) & 200599323) | ((~200599323) & 263901856);
                int i17 = (i16 | 72251562) & ((~i16) | (~72251562));
                int i18 = (1655618471 | 1655606110) & ((~1655618471) | (~1655606110));
                int iUU6 = ZK.UU();
                short s7 = (short) (((~i17) & iUU6) | ((~iUU6) & i17));
                short sUU3 = (short) (ZK.UU() ^ i18);
                int[] iArr4 = new int["YZ".length()];
                Xr xr4 = new Xr("YZ");
                int i19 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4) - (s7 + i19);
                    int i20 = sUU3;
                    while (i20 != 0) {
                        int i21 = iBj3 ^ i20;
                        i20 = (iBj3 & i20) << 1;
                        iBj3 = i21;
                    }
                    iArr4[i19] = abstractC0283bUUU4.kj(iBj3);
                    i19++;
                }
                String str4 = new String(iArr4, 0, i19);
                try {
                    Class<?> cls3 = Class.forName(str3);
                    Field field3 = 0 != 0 ? cls3.getField(str4) : cls3.getDeclaredField(str4);
                    field3.setAccessible(true);
                    obj3 = field3.get(this);
                } catch (Throwable th3) {
                    obj3 = null;
                }
                ((JSONObject) obj3).put(jk.toString(), obj);
            }
        } catch (JSONException e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100, types: [int] */
    /* JADX WARN: Type inference failed for: r0v106, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v74, types: [java.lang.Throwable] */
    public void LX(JK jk, Object[] objArr) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        int i = (1448249785 | (-1448260508)) & ((~1448249785) | (~(-1448260508)));
        int i2 = ((~(-919632884)) & 919621586) | ((~919621586) & (-919632884));
        int iUU = Bf.UU();
        short s = (short) (((~i) & iUU) | ((~iUU) & i));
        int iUU2 = Bf.UU();
        short s2 = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
        int[] iArr = new int["!F\u0003[V".length()];
        Xr xr = new Xr("!F\u0003[V");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = (s3 * s2) ^ s;
            iArr[s3] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str = new String(iArr, 0, s3);
        int i4 = (1370673291 | (-1370659450)) & ((~1370673291) | (~(-1370659450)));
        int iUU3 = C0478xe.UU();
        short s4 = (short) (((~i4) & iUU3) | ((~iUU3) & i4));
        int[] iArr2 = new int["H\u0017".length()];
        Xr xr2 = new Xr("H\u0017");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
            int i5 = (s4 & s5) + (s4 | s5);
            iArr2[s5] = abstractC0283bUUU2.kj(iBj2 - (((~i5) & s6) | ((~s6) & i5)));
            s5 = (s5 & 1) + (s5 | 1);
        }
        String str2 = new String(iArr2, 0, s5);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        if (((JSONObject) obj).has(jk.toString())) {
            return;
        }
        try {
            if (objArr != null) {
                JSONArray jSONArray = new JSONArray();
                int length = objArr.length;
                int i6 = 0;
                while (i6 < length) {
                    jSONArray.put(objArr[i6]);
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                }
                int i9 = ((~243331233) & 2036033054) | ((~2036033054) & 243331233);
                int i10 = (i9 | 2010887112) & ((~i9) | (~2010887112));
                int iUU4 = GZ.UU();
                short s7 = (short) ((iUU4 | i10) & ((~iUU4) | (~i10)));
                int[] iArr3 = new int["UH\u00106L".length()];
                Xr xr3 = new Xr("UH\u00106L");
                short s8 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[s8] = abstractC0283bUUU3.kj(((s7 | s8) & ((~s7) | (~s8))) + abstractC0283bUUU3.bj(iHm3));
                    int i11 = 1;
                    while (i11 != 0) {
                        int i12 = s8 ^ i11;
                        i11 = (s8 & i11) << 1;
                        s8 = i12 == true ? 1 : 0;
                    }
                }
                String str3 = new String(iArr3, 0, s8);
                int i13 = 412675210 ^ 1699962563;
                int i14 = ((~(-2110516100)) & i13) | ((~i13) & (-2110516100));
                int i15 = ((~(-324221171)) & 324207813) | ((~324207813) & (-324221171));
                int iUU5 = C0478xe.UU();
                String strUU = C0290cX.uU(":9", (short) (((~i14) & iUU5) | ((~iUU5) & i14)), (short) (C0478xe.UU() ^ i15));
                try {
                    Class<?> cls2 = Class.forName(str3);
                    Field field2 = 0 != 0 ? cls2.getField(strUU) : cls2.getDeclaredField(strUU);
                    field2.setAccessible(true);
                    obj2 = field2.get(this);
                } catch (Throwable th2) {
                    obj2 = null;
                }
                ((JSONObject) obj2).put(jk.toString(), jSONArray);
                return;
            }
            int i16 = ((~(-308899558)) & 308896874) | ((~308896874) & (-308899558));
            int iUU6 = C0478xe.UU();
            short s9 = (short) (((~i16) & iUU6) | ((~iUU6) & i16));
            int[] iArr4 = new int["\u0013\u0006Ms\u0002".length()];
            Xr xr4 = new Xr("\u0013\u0006Ms\u0002");
            int i17 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                short s10 = s9;
                int i18 = i17;
                while (i18 != 0) {
                    int i19 = s10 ^ i18;
                    i18 = (s10 & i18) << 1;
                    s10 = i19 == true ? 1 : 0;
                }
                iArr4[i17] = abstractC0283bUUU4.kj(s10 + iBj3);
                int i20 = 1;
                while (i20 != 0) {
                    int i21 = i17 ^ i20;
                    i20 = (i17 & i20) << 1;
                    i17 = i21;
                }
            }
            String str4 = new String(iArr4, 0, i17);
            short sUU = (short) (GZ.UU() ^ ((462978215 | 462968330) & ((~462978215) | (~462968330))));
            int[] iArr5 = new int["\u0003\u0002".length()];
            Xr xr5 = new Xr("\u0003\u0002");
            int i22 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                int i23 = (sUU & sUU) + (sUU | sUU);
                int i24 = i22;
                while (i24 != 0) {
                    int i25 = i23 ^ i24;
                    i24 = (i23 & i24) << 1;
                    i23 = i25;
                }
                while (iBj4 != 0) {
                    int i26 = i23 ^ iBj4;
                    iBj4 = (i23 & iBj4) << 1;
                    i23 = i26;
                }
                iArr5[i22] = abstractC0283bUUU5.kj(i23);
                int i27 = 1;
                while (i27 != 0) {
                    int i28 = i22 ^ i27;
                    i27 = (i22 & i27) << 1;
                    i22 = i28;
                }
            }
            String str5 = new String(iArr5, 0, i22);
            try {
                Class<?> cls3 = Class.forName(str4);
                Field field3 = 0 != 0 ? cls3.getField(str5) : cls3.getDeclaredField(str5);
                field3.setAccessible(true);
                obj3 = field3.get(this);
            } catch (Throwable th3) {
                obj3 = null;
            }
            ((JSONObject) obj3).put(jk.toString(), new JSONArray());
        } catch (JSONException e) {
        }
    }
}
