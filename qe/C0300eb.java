package qe;

import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: qe.eb, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0300eb {
    private final JSONObject UU;
    final /* synthetic */ C0480xr bU;

    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
    public C0300eb(C0480xr c0480xr, JSONObject jSONObject) {
        this.bU = c0480xr;
        int i = 1601737781 ^ 2141731721;
        int i2 = (i | 550560927) & ((~i) | (~550560927));
        int iUU = ZK.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        int[] iArr = new int["H\u0003i@E".length()];
        Xr xr = new Xr("H\u0003i@E");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i3 % C0495yd.UU.length];
            short s3 = s;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
            iArr[i3] = abstractC0283bUUU.kj(iBj - (((~s3) & s2) | ((~s2) & s3)));
            i3 = (i3 & 1) + (i3 | 1);
        }
        String str = new String(iArr, 0, i3);
        String strGU = ServiceConnectionC0361kT.gU(".-", (short) (C0333iU.UU() ^ (C0478xe.UU() ^ 239394592)));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strGU) : cls.getDeclaredField(strGU);
            field.setAccessible(true);
            field.set(this, jSONObject);
        } catch (Throwable th) {
        }
    }

    public static String QU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s ^ s2;
            while (iBj != 0) {
                int i2 = i ^ iBj;
                iBj = (i & iBj) << 1;
                i = i2;
            }
            iArr[s2] = abstractC0283bUUU.kj(i);
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        return new String(iArr, 0, s2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v83, types: [int] */
    public void uo(EnumC0463wd enumC0463wd, Object[] objArr) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        int i = (613235161 | (-613241306)) & ((~613235161) | (~(-613241306)));
        int iUU = Bf.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int[] iArr = new int["ZM\u0015KG".length()];
        Xr xr = new Xr("ZM\u0015KG");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = (s & s) + (s | s);
            int i4 = (i3 & i2) + (i3 | i2);
            iArr[i2] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i2 ^ i5;
                i5 = (i2 & i5) << 1;
                i2 = i6;
            }
        }
        String str = new String(iArr, 0, i2);
        short sUU = (short) (C0333iU.UU() ^ ((((~1609728708) & 614925306) | ((~614925306) & 1609728708)) ^ 2069213027));
        int[] iArr2 = new int["pq".length()];
        Xr xr2 = new Xr("pq");
        short s2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s2] = abstractC0283bUUU2.kj((sUU ^ s2) + abstractC0283bUUU2.bj(iHm2));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s2 ^ i7;
                i7 = (s2 & i7) << 1;
                s2 = i8 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s2);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        if (!((JSONObject) obj).has(enumC0463wd.toString())) {
            JSONArray jSONArray = new JSONArray();
            int i9 = (1705480313 ^ 1395213867) ^ (-915337267);
            int i10 = (83266263 | (-83271611)) & ((~83266263) | (~(-83271611)));
            int iUU2 = Bf.UU();
            short s3 = (short) ((iUU2 | i9) & ((~iUU2) | (~i9)));
            int iUU3 = Bf.UU();
            short s4 = (short) (((~i10) & iUU3) | ((~iUU3) & i10));
            int[] iArr3 = new int["YL\u0014JF".length()];
            Xr xr3 = new Xr("YL\u0014JF");
            short s5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                int i11 = (s3 & s5) + (s3 | s5);
                iArr3[s5] = abstractC0283bUUU3.kj(((i11 & iBj2) + (i11 | iBj2)) - s4);
                s5 = (s5 & 1) + (s5 | 1);
            }
            String str3 = new String(iArr3, 0, s5);
            int i12 = ((~(-1648594804)) & 1648610544) | ((~1648610544) & (-1648594804));
            int iUU4 = qd.UU();
            String strKU = C0470xS.kU("23", (short) ((iUU4 | i12) & ((~iUU4) | (~i12))));
            try {
                Class<?> cls2 = Class.forName(str3);
                Field field2 = 0 != 0 ? cls2.getField(strKU) : cls2.getDeclaredField(strKU);
                field2.setAccessible(true);
                obj3 = field2.get(this);
            } catch (Throwable th2) {
                obj3 = null;
            }
            try {
                ((JSONObject) obj3).put(enumC0463wd.toString(), jSONArray);
            } catch (JSONException e) {
            }
        }
        if (objArr != null) {
            JSONArray jSONArray2 = null;
            int i13 = ((~(-547978911)) & 547978879) | ((~547978879) & (-547978911));
            int i14 = 1130407786 ^ (-1130424001);
            int iUU5 = Bf.UU();
            short s6 = (short) (((~i13) & iUU5) | ((~iUU5) & i13));
            int iUU6 = Bf.UU();
            String strGU = C0388nq.GU("ob*`\\", s6, (short) (((~i14) & iUU6) | ((~iUU6) & i14)));
            int i15 = (((~1604964680) & 1028915513) | ((~1028915513) & 1604964680)) ^ (-1660807196);
            int iUU7 = C0478xe.UU();
            short s7 = (short) ((iUU7 | i15) & ((~iUU7) | (~i15)));
            int[] iArr4 = new int["\u007f\u0001".length()];
            Xr xr4 = new Xr("\u007f\u0001");
            int i16 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                int i17 = s7 + s7;
                int i18 = i16;
                while (i18 != 0) {
                    int i19 = i17 ^ i18;
                    i18 = (i17 & i18) << 1;
                    i17 = i19;
                }
                iArr4[i16] = abstractC0283bUUU4.kj(iBj3 - i17);
                i16++;
            }
            String str4 = new String(iArr4, 0, i16);
            try {
                Class<?> cls3 = Class.forName(strGU);
                Field field3 = 0 != 0 ? cls3.getField(str4) : cls3.getDeclaredField(str4);
                field3.setAccessible(true);
                obj2 = field3.get(this);
            } catch (Throwable th3) {
                obj2 = null;
            }
            try {
                jSONArray2 = (JSONArray) ((JSONObject) obj2).get(enumC0463wd.toString());
            } catch (JSONException e2) {
            }
            int length = objArr.length;
            int i20 = 0;
            while (i20 < length) {
                jSONArray2.put(objArr[i20]);
                int i21 = 1;
                while (i21 != 0) {
                    int i22 = i20 ^ i21;
                    i21 = (i20 & i21) << 1;
                    i20 = i22;
                }
            }
        }
    }
}
