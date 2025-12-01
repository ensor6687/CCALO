package qe;

import java.lang.reflect.Field;
import kotlinx.coroutines.DebugKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: qe.xr, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0480xr {
    private final JSONObject UU;
    final /* synthetic */ Qf bU;

    public C0480xr(Qf qf, JSONObject jSONObject) {
        this.bU = qf;
        int i = (579884287 ^ 1685665737) ^ (-1189697192);
        int iUU = qd.UU() ^ (((~(-1139510944)) & 1740467501) | ((~1740467501) & (-1139510944)));
        int iUU2 = Xe.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int iUU3 = Xe.UU();
        String strBU = C0368kv.BU("f[%pk", s, (short) (((~iUU) & iUU3) | ((~iUU3) & iUU)));
        int i2 = 6616277 ^ (-6605638);
        int iUU4 = KK.UU();
        String strPU = QS.PU(DebugKt.DEBUG_PROPERTY_VALUE_ON, (short) ((iUU4 | i2) & ((~iUU4) | (~i2))));
        try {
            Class<?> cls = Class.forName(strBU);
            Field field = 0 != 0 ? cls.getField(strPU) : cls.getDeclaredField(strPU);
            field.setAccessible(true);
            field.set(this, jSONObject);
        } catch (Throwable th) {
        }
    }

    public static void gU(int i, byte[] bArr, int i2, int i3) {
        while (true) {
            int i4 = i3 - 1;
            if (i3 <= 0) {
                return;
            }
            bArr[i2] = (byte) i;
            i >>= 8;
            i2++;
            i3 = i4;
        }
    }

    public static C0354jx uU(String str) {
        return (C0354jx) ((C0354jx) ((C0354jx) new C0354jx().mnz(113315, true)).mnz(97866, 1)).mnz(448067, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v60, types: [int] */
    /* JADX WARN: Type inference failed for: r0v66, types: [int] */
    /* JADX WARN: Type inference failed for: r0v86, types: [java.lang.Throwable] */
    public C0300eb UsU(EnumC0496yf enumC0496yf) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        int i = ((~1626060560) & 858044248) | ((~858044248) & 1626060560);
        short sUU = (short) (Xe.UU() ^ (((~(-1406081119)) & i) | ((~i) & (-1406081119))));
        int[] iArr = new int["+l\u0005-y".length()];
        Xr xr = new Xr("+l\u0005-y");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i2 % C0495yd.UU.length];
            int i3 = (sUU & sUU) + (sUU | sUU);
            int i4 = (i3 & i2) + (i3 | i2);
            int i5 = ((~i4) & s) | ((~s) & i4);
            while (iBj != 0) {
                int i6 = i5 ^ iBj;
                iBj = (i5 & iBj) << 1;
                i5 = i6;
            }
            iArr[i2] = abstractC0283bUUU.kj(i5);
            i2 = (i2 & 1) + (i2 | 1);
        }
        String str = new String(iArr, 0, i2);
        int iUU = Bf.UU();
        int i7 = 904825830 ^ (-1933713573);
        int i8 = (iUU | i7) & ((~iUU) | (~i7));
        int iUU2 = KK.UU();
        int i9 = (190644386 | (-489027367)) & ((~190644386) | (~(-489027367)));
        int i10 = (iUU2 | i9) & ((~iUU2) | (~i9));
        int iUU3 = Bf.UU();
        String strPU = LX.pU("=2", (short) (((~i8) & iUU3) | ((~iUU3) & i8)), (short) (Bf.UU() ^ i10));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strPU) : cls.getDeclaredField(strPU);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        if (!((JSONObject) obj).has(enumC0496yf.toString())) {
            JSONObject jSONObject = new JSONObject();
            short sUU2 = (short) (GZ.UU() ^ (((~11503688) & 11520508) | ((~11520508) & 11503688)));
            int[] iArr2 = new int["\t}G\u0013\u000e".length()];
            Xr xr2 = new Xr("\t}G\u0013\u000e");
            short s2 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s2] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((sUU2 & s2) + (sUU2 | s2)));
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = s2 ^ i11;
                    i11 = (s2 & i11) << 1;
                    s2 = i12 == true ? 1 : 0;
                }
            }
            String str2 = new String(iArr2, 0, s2);
            String strXU = ServiceConnectionC0361kT.XU("\u0003\u0004", (short) (KK.UU() ^ ((1541213851 | (-1541215656)) & ((~1541213851) | (~(-1541215656))))), (short) (KK.UU() ^ (((~(-1307252976)) & 1307268764) | ((~1307268764) & (-1307252976)))));
            try {
                Class<?> cls2 = Class.forName(str2);
                Field field2 = 0 != 0 ? cls2.getField(strXU) : cls2.getDeclaredField(strXU);
                field2.setAccessible(true);
                obj3 = field2.get(this);
            } catch (Throwable th2) {
                obj3 = null;
            }
            try {
                ((JSONObject) obj3).put(enumC0496yf.toString(), jSONObject);
            } catch (JSONException e) {
            }
        }
        JSONObject jSONObject2 = null;
        int i13 = 383363673 ^ (-383384469);
        int i14 = 356712333 ^ 344866974;
        int i15 = (i14 | (-30204151)) & ((~i14) | (~(-30204151)));
        int iUU4 = Bf.UU();
        short s3 = (short) ((iUU4 | i13) & ((~iUU4) | (~i13)));
        int iUU5 = Bf.UU();
        short s4 = (short) (((~i15) & iUU5) | ((~iUU5) & i15));
        int[] iArr3 = new int["\t!Ri\u0004".length()];
        Xr xr3 = new Xr("\t!Ri\u0004");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i16 = s5 * s4;
            int i17 = (i16 | s3) & ((~i16) | (~s3));
            while (iBj2 != 0) {
                int i18 = i17 ^ iBj2;
                iBj2 = (i17 & iBj2) << 1;
                i17 = i18;
            }
            iArr3[s5] = abstractC0283bUUU3.kj(i17);
            s5 = (s5 & 1) + (s5 | 1);
        }
        String str3 = new String(iArr3, 0, s5);
        int i19 = ((1727213114 | 1743000378) & ((~1727213114) | (~1743000378))) ^ (-18294633);
        int iUU6 = KK.UU();
        short s6 = (short) ((iUU6 | i19) & ((~iUU6) | (~i19)));
        int[] iArr4 = new int["e@".length()];
        Xr xr4 = new Xr("e@");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            short s8 = C0495yd.UU[s7 % C0495yd.UU.length];
            int i20 = (s6 & s7) + (s6 | s7);
            iArr4[s7] = abstractC0283bUUU4.kj(iBj3 - ((s8 | i20) & ((~s8) | (~i20))));
            s7 = (s7 & 1) + (s7 | 1);
        }
        String str4 = new String(iArr4, 0, s7);
        try {
            Class<?> cls3 = Class.forName(str3);
            Field field3 = 0 != 0 ? cls3.getField(str4) : cls3.getDeclaredField(str4);
            field3.setAccessible(true);
            obj2 = field3.get(this);
        } catch (Throwable th3) {
            obj2 = null;
        }
        try {
            jSONObject2 = (JSONObject) ((JSONObject) obj2).get(enumC0496yf.toString());
        } catch (JSONException e2) {
        }
        return new C0300eb(this, jSONObject2);
    }
}
