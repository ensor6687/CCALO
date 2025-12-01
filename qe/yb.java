package qe;

import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class yb implements InterfaceC0296dZ {
    private final JSONObject UU;

    public yb() {
        JSONObject jSONObject = new JSONObject();
        int i = 360154227 ^ (-360170274);
        int i2 = ((1656101553 | 1992894296) & ((~1656101553) | (~1992894296))) ^ (-343896247);
        int iUU = KK.UU();
        short s = (short) (((~i) & iUU) | ((~iUU) & i));
        int iUU2 = KK.UU();
        short s2 = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
        int[] iArr = new int["\u0003wA\u000ew".length()];
        Xr xr = new Xr("\u0003wA\u000ew");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i3] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & i3) + (s | i3))) + s2);
            i3++;
        }
        String str = new String(iArr, 0, i3);
        int i4 = ((~467599371) & 278462208) | ((~278462208) & 467599371);
        int i5 = ((~189236463) & i4) | ((~i4) & 189236463);
        int iUU3 = qd.UU();
        int i6 = (559930254 | 84500313) & ((~559930254) | (~84500313));
        int i7 = ((~i6) & iUU3) | ((~iUU3) & i6);
        int iUU4 = GZ.UU();
        short s3 = (short) (((~i5) & iUU4) | ((~iUU4) & i5));
        int iUU5 = GZ.UU();
        String strJU = TL.JU("\u0003E", s3, (short) (((~i7) & iUU5) | ((~iUU5) & i7)));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strJU) : cls.getDeclaredField(strJU);
            field.setAccessible(true);
            field.set(this, jSONObject);
        } catch (Throwable th) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v81, types: [int] */
    public Ud TsU(UU uu) {
        Object obj;
        Object obj2;
        Object obj3;
        short sUU = (short) (C0478xe.UU() ^ (1219223573 ^ (-1219231672)));
        int[] iArr = new int["\u0019=4$|".length()];
        Xr xr = new Xr("\u0019=4$|");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[s % C0495yd.UU.length];
            int i = sUU + s;
            iArr[s] = abstractC0283bUUU.kj(iBj - ((s2 | i) & ((~s2) | (~i))));
            s = (s & 1) + (s | 1);
        }
        String str = new String(iArr, 0, s);
        short sUU2 = (short) (GZ.UU() ^ ((1700243822 | 1700234736) & ((~1700243822) | (~1700234736))));
        int[] iArr2 = new int["po".length()];
        Xr xr2 = new Xr("po");
        int i2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i3 = sUU2 + i2;
            iArr2[i2] = abstractC0283bUUU2.kj((i3 & iBj2) + (i3 | iBj2));
            i2++;
        }
        String str2 = new String(iArr2, 0, i2);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        if (!((JSONObject) obj).has(uu.toString())) {
            JSONObject jSONObject = new JSONObject();
            int i4 = ((~1992987858) & 770642531) | ((~770642531) & 1992987858);
            int i5 = ((~(-1529204695)) & i4) | ((~i4) & (-1529204695));
            int iUU = C0478xe.UU();
            String strKU = C0317gZ.KU("ob*t\\", (short) ((iUU | i5) & ((~iUU) | (~i5))));
            int i6 = ((~1554399763) & 1748518699) | ((~1748518699) & 1554399763);
            int i7 = (i6 | 882797474) & ((~i6) | (~882797474));
            int iUU2 = ZK.UU();
            String strQU = C0300eb.QU("\u0010\u0011", (short) ((iUU2 | i7) & ((~iUU2) | (~i7))));
            try {
                Class<?> cls2 = Class.forName(strKU);
                Field field2 = 0 != 0 ? cls2.getField(strQU) : cls2.getDeclaredField(strQU);
                field2.setAccessible(true);
                obj3 = field2.get(this);
            } catch (Throwable th2) {
                obj3 = null;
            }
            try {
                ((JSONObject) obj3).put(uu.toString(), jSONObject);
            } catch (JSONException e) {
            }
        }
        try {
            String strUU = C0290cX.uU("5(o:\"", (short) (Xe.UU() ^ (718049632 ^ (-718054447))), (short) (Xe.UU() ^ (((887336443 | 2144632113) & ((~887336443) | (~2144632113))) ^ (-1261940049))));
            short sUU3 = (short) (ZK.UU() ^ (1413786556 ^ 1413786243));
            int[] iArr3 = new int["\u0007\b".length()];
            Xr xr3 = new Xr("\u0007\b");
            int i8 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[i8] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((((sUU3 & sUU3) + (sUU3 | sUU3)) + sUU3) + i8));
                i8 = (i8 & 1) + (i8 | 1);
            }
            String str3 = new String(iArr3, 0, i8);
            try {
                Class<?> cls3 = Class.forName(strUU);
                Field field3 = 0 != 0 ? cls3.getField(str3) : cls3.getDeclaredField(str3);
                field3.setAccessible(true);
                obj2 = field3.get(this);
            } catch (Throwable th3) {
                obj2 = null;
            }
            return new Ud(this, (JSONObject) ((JSONObject) obj2).get(uu.toString()));
        } catch (JSONException e2) {
            return null;
        }
    }
}
