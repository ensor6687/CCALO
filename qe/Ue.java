package qe;

import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Ue {
    private final JSONObject UU;
    final /* synthetic */ C0384nK bU;

    public Ue(C0384nK c0384nK, JSONObject jSONObject) {
        this.bU = c0384nK;
        String strGU = ServiceConnectionC0361kT.gU("fY!GV", (short) (Xe.UU() ^ (((~(-1844536295)) & 1844527460) | ((~1844527460) & (-1844536295)))));
        int iUU = C0333iU.UU();
        int i = ((~1925740746) & 1243390875) | ((~1243390875) & 1925740746);
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int iUU2 = C0478xe.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int[] iArr = new int["76".length()];
        Xr xr = new Xr("76");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i4 = (s & s) + (s | s);
            int i5 = i3;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i3] = abstractC0283bUUU.kj(i4 + iBj);
            i3 = (i3 & 1) + (i3 | 1);
        }
        String str = new String(iArr, 0, i3);
        try {
            Class<?> cls = Class.forName(strGU);
            Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
            field.setAccessible(true);
            field.set(this, jSONObject);
        } catch (Throwable th) {
        }
    }

    public static int UU(int i, int i2) {
        return i ^ i2;
    }

    public static int bU(int i, int i2) {
        return (i | i2) & ((~i) | (~i2));
    }

    public void SX(String str) throws JSONException {
        Object obj;
        Object obj2;
        int iUU = ZK.UU();
        String strQU = C0300eb.QU("\u0011\u0006Ow\t", (short) (Bf.UU() ^ (((~(-1651578291)) & iUU) | ((~iUU) & (-1651578291)))));
        int i = ((~(-1294532967)) & 1294549057) | ((~1294549057) & (-1294532967));
        int iUU2 = qd.UU();
        int i2 = ((~(-591613983)) & 118872484) | ((~118872484) & (-591613983));
        int i3 = (iUU2 | i2) & ((~iUU2) | (~i2));
        int iUU3 = Xe.UU();
        short s = (short) (((~i) & iUU3) | ((~iUU3) & i));
        int iUU4 = Xe.UU();
        String strUU = C0290cX.uU("SR", s, (short) ((iUU4 | i3) & ((~iUU4) | (~i3))));
        try {
            Class<?> cls = Class.forName(strQU);
            Field field = 0 != 0 ? cls.getField(strUU) : cls.getDeclaredField(strUU);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        if (((JSONObject) obj).has(str)) {
            return;
        }
        int i4 = ((~1835626422) & 1759620392) | ((~1759620392) & 1835626422);
        int i5 = ((~(-92847456)) & i4) | ((~i4) & (-92847456));
        int iUU5 = KK.UU();
        String strKU = C0470xS.kU("C8\u0002*;", (short) (((~i5) & iUU5) | ((~iUU5) & i5)));
        int i6 = ((~(-1168109527)) & 1168101190) | ((~1168101190) & (-1168109527));
        int i7 = (183567936 | (-183585214)) & ((~183567936) | (~(-183585214)));
        short sUU = (short) (qd.UU() ^ i6);
        int iUU6 = qd.UU();
        String strGU = C0388nq.GU("a`", sUU, (short) (((~i7) & iUU6) | ((~iUU6) & i7)));
        try {
            Class<?> cls2 = Class.forName(strKU);
            Field field2 = 0 != 0 ? cls2.getField(strGU) : cls2.getDeclaredField(strGU);
            field2.setAccessible(true);
            obj2 = field2.get(this);
        } catch (Throwable th2) {
            obj2 = null;
        }
        try {
            ((JSONObject) obj2).put(str, new JSONObject());
        } catch (JSONException e) {
        }
    }
}
