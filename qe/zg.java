package qe;

import java.lang.reflect.Field;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class zg implements InterfaceC0296dZ {
    public static int BU = 3;
    public static int GU = 4;
    public static int IU = 7;
    public static int JU = 6;
    public static int KU = 1;
    public static int PU = 1;
    public static int QU = 1;
    public static int Ue = 10;
    public static int VU = 1;
    public static int XU = 2;
    public static int Ze = 10;
    public static int iU = 8;
    public static int jU = 6;
    public static int ke = 65536;
    public static int pU = 5;
    public static int qU = 5;
    public static int uU = 2;
    public static int vU = 1;
    public static int xU = 2;
    private final JSONObject UU;
    private final JSONObject bU;
    private final JSONObject gU;
    private final JSONObject kU;

    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v64, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.lang.Throwable] */
    public zg() {
        JSONObject jSONObject = new JSONObject();
        int i = ((~(-2105092997)) & 2105106925) | ((~2105106925) & (-2105092997));
        int iUU = Xe.UU();
        short s = (short) (((~i) & iUU) | ((~iUU) & i));
        int[] iArr = new int["*\u001fh6$".length()];
        Xr xr = new Xr("*\u001fh6$");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + s2));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s2);
        int i4 = ((~(-1466926739)) & 1466956279) | ((~1466956279) & (-1466926739));
        int i5 = ((~(-386828320)) & 386854913) | ((~386854913) & (-386828320));
        int iUU2 = KK.UU();
        short s3 = (short) ((iUU2 | i4) & ((~iUU2) | (~i4)));
        int iUU3 = KK.UU();
        short s4 = (short) (((~i5) & iUU3) | ((~iUU3) & i5));
        int[] iArr2 = new int["F:".length()];
        Xr xr2 = new Xr("F:");
        int i6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s5 = s3;
            int i7 = i6;
            while (i7 != 0) {
                int i8 = s5 ^ i7;
                i7 = (s5 & i7) << 1;
                s5 = i8 == true ? 1 : 0;
            }
            int i9 = iBj - s5;
            int i10 = s4;
            while (i10 != 0) {
                int i11 = i9 ^ i10;
                i10 = (i9 & i10) << 1;
                i9 = i11;
            }
            iArr2[i6] = abstractC0283bUUU2.kj(i9);
            i6++;
        }
        String str2 = new String(iArr2, 0, i6);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            field.set(this, jSONObject);
        } catch (Throwable th) {
        }
        JSONObject jSONObject2 = new JSONObject();
        int i12 = ((~1610101354) & 1610094220) | ((~1610094220) & 1610101354);
        int i13 = ((~1937610081) & 995601470) | ((~995601470) & 1937610081);
        int i14 = ((~1210736793) & i13) | ((~i13) & 1210736793);
        int iUU4 = C0333iU.UU();
        short s6 = (short) ((iUU4 | i12) & ((~iUU4) | (~i12)));
        int iUU5 = C0333iU.UU();
        String strJU = TL.JU("AI.Ng", s6, (short) (((~i14) & iUU5) | ((~iUU5) & i14)));
        int i15 = ((~1984508684) & 1417768216) | ((~1417768216) & 1984508684);
        int i16 = ((~583540572) & i15) | ((~i15) & 583540572);
        int iUU6 = C0333iU.UU();
        short s7 = (short) (((~i16) & iUU6) | ((~iUU6) & i16));
        int[] iArr3 = new int["~.".length()];
        Xr xr3 = new Xr("~.");
        int i17 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s8 = C0495yd.UU[i17 % C0495yd.UU.length];
            short s9 = s7;
            int i18 = i17;
            while (i18 != 0) {
                int i19 = s9 ^ i18;
                i18 = (s9 & i18) << 1;
                s9 = i19 == true ? 1 : 0;
            }
            iArr3[i17] = abstractC0283bUUU3.kj(iBj2 - (((~s9) & s8) | ((~s8) & s9)));
            i17++;
        }
        String str3 = new String(iArr3, 0, i17);
        try {
            Class<?> cls2 = Class.forName(strJU);
            Field field2 = 0 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
            field2.setAccessible(true);
            field2.set(this, jSONObject2);
        } catch (Throwable th2) {
        }
        JSONObject jSONObject3 = new JSONObject();
        int i20 = 1697033598 ^ 41392469;
        int i21 = (i20 | (-1733373863)) & ((~i20) | (~(-1733373863)));
        int iUU7 = qd.UU();
        String strGU = ServiceConnectionC0361kT.gU("j]%p\\", (short) (((~i21) & iUU7) | ((~iUU7) & i21)));
        short sUU = (short) (Bf.UU() ^ ((843968752 | (-843945907)) & ((~843968752) | (~(-843945907)))));
        int[] iArr4 = new int["wd".length()];
        Xr xr4 = new Xr("wd");
        int i22 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            int i23 = (sUU & sUU) + (sUU | sUU);
            int i24 = i22;
            while (i24 != 0) {
                int i25 = i23 ^ i24;
                i24 = (i23 & i24) << 1;
                i23 = i25;
            }
            while (iBj3 != 0) {
                int i26 = i23 ^ iBj3;
                iBj3 = (i23 & iBj3) << 1;
                i23 = i26;
            }
            iArr4[i22] = abstractC0283bUUU4.kj(i23);
            int i27 = 1;
            while (i27 != 0) {
                int i28 = i22 ^ i27;
                i27 = (i22 & i27) << 1;
                i22 = i28;
            }
        }
        String str4 = new String(iArr4, 0, i22);
        try {
            Class<?> cls3 = Class.forName(strGU);
            Field field3 = 0 != 0 ? cls3.getField(str4) : cls3.getDeclaredField(str4);
            field3.setAccessible(true);
            field3.set(this, jSONObject3);
        } catch (Throwable th3) {
        }
        JSONObject jSONObject4 = new JSONObject();
        int i29 = (((~1126177977) & 305966095) | ((~305966095) & 1126177977)) ^ (-1360826406);
        int iUU8 = Xe.UU();
        short s10 = (short) ((iUU8 | i29) & ((~iUU8) | (~i29)));
        int[] iArr5 = new int["yn4\u0002s".length()];
        Xr xr5 = new Xr("yn4\u0002s");
        int i30 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            int i31 = ((~i30) & s10) | ((~s10) & i30);
            iArr5[i30] = abstractC0283bUUU5.kj((i31 & iBj4) + (i31 | iBj4));
            i30++;
        }
        String str5 = new String(iArr5, 0, i30);
        int i32 = (1442383199 | 64916599) & ((~1442383199) | (~64916599));
        int i33 = ((~(-1445442503)) & i32) | ((~i32) & (-1445442503));
        int i34 = (1388682772 | 2095661072) & ((~1388682772) | (~2095661072));
        int i35 = (i34 | (-774697848)) & ((~i34) | (~(-774697848)));
        int iUU9 = Xe.UU();
        short s11 = (short) ((iUU9 | i33) & ((~iUU9) | (~i33)));
        int iUU10 = Xe.UU();
        short s12 = (short) ((iUU10 | i35) & ((~iUU10) | (~i35)));
        int[] iArr6 = new int["ed".length()];
        Xr xr6 = new Xr("ed");
        int i36 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj5 = abstractC0283bUUU6.bj(iHm6);
            short s13 = s11;
            int i37 = i36;
            while (i37 != 0) {
                int i38 = s13 ^ i37;
                i37 = (s13 & i37) << 1;
                s13 = i38 == true ? 1 : 0;
            }
            iArr6[i36] = abstractC0283bUUU6.kj((s13 + iBj5) - s12);
            int i39 = 1;
            while (i39 != 0) {
                int i40 = i36 ^ i39;
                i39 = (i36 & i39) << 1;
                i36 = i40;
            }
        }
        String str6 = new String(iArr6, 0, i36);
        try {
            Class<?> cls4 = Class.forName(str5);
            Field field4 = 0 != 0 ? cls4.getField(str6) : cls4.getDeclaredField(str6);
            field4.setAccessible(true);
            field4.set(this, jSONObject4);
        } catch (Throwable th4) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105, types: [int] */
    /* JADX WARN: Type inference failed for: r0v110, types: [int] */
    /* JADX WARN: Type inference failed for: r0v139, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v181, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v69, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v94, types: [java.lang.Throwable] */
    private JSONObject UU(MZ mz) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int i = ((209940801 | 1507637841) & ((~209940801) | (~1507637841))) ^ 1432324530;
        int iUU = ZK.UU();
        short s = (short) (((~i) & iUU) | ((~iUU) & i));
        int[] iArr = new int[" \u0015^~\r".length()];
        Xr xr = new Xr(" \u0015^~\r");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i3 = s;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
            int i5 = s;
            while (i5 != 0) {
                int i6 = s2 ^ i5;
                i5 = (s2 & i5) << 1;
                s2 = i6 == true ? 1 : 0;
            }
            int i7 = i2;
            while (i7 != 0) {
                int i8 = s2 ^ i7;
                i7 = (s2 & i7) << 1;
                s2 = i8 == true ? 1 : 0;
            }
            iArr[i2] = abstractC0283bUUU.kj(iBj - s2);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = i2 ^ i9;
                i9 = (i2 & i9) << 1;
                i2 = i10;
            }
        }
        String str = new String(iArr, 0, i2);
        int iUU2 = Bf.UU();
        int i11 = 686832565 ^ (-686842603);
        short sUU = (short) (KK.UU() ^ (((~(-1185733341)) & iUU2) | ((~iUU2) & (-1185733341))));
        int iUU3 = KK.UU();
        String strGU = C0388nq.GU("UB", sUU, (short) ((iUU3 | i11) & ((~iUU3) | (~i11))));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strGU) : cls.getDeclaredField(strGU);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        if (mz == ((MZ) obj)) {
            int i12 = (756061989 | 756074449) & ((~756061989) | (~756074449));
            int iUU4 = ZK.UU();
            short s3 = (short) ((iUU4 | i12) & ((~iUU4) | (~i12)));
            int[] iArr2 = new int["\u0007{E\u0013\u0001".length()];
            Xr xr2 = new Xr("\u0007{E\u0013\u0001");
            int i13 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i13] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s3 + s3) + i13));
                i13++;
            }
            String str2 = new String(iArr2, 0, i13);
            int i14 = ((~(-1277327685)) & 1277309363) | ((~1277309363) & (-1277327685));
            int i15 = 1678694777 ^ 2016734453;
            int i16 = (i15 | (-473584793)) & ((~i15) | (~(-473584793)));
            int iUU5 = C0478xe.UU();
            short s4 = (short) (((~i14) & iUU5) | ((~iUU5) & i14));
            int iUU6 = C0478xe.UU();
            short s5 = (short) (((~i16) & iUU6) | ((~iUU6) & i16));
            int[] iArr3 = new int["\u0004}".length()];
            Xr xr3 = new Xr("\u0004}");
            short s6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                short s8 = s4;
                int i17 = s4;
                while (i17 != 0) {
                    int i18 = s8 ^ i17;
                    i17 = (s8 & i17) << 1;
                    s8 = i18 == true ? 1 : 0;
                }
                int i19 = s7 ^ (s8 + (s6 * s5));
                iArr3[s6] = abstractC0283bUUU3.kj((i19 & iBj2) + (i19 | iBj2));
                int i20 = 1;
                while (i20 != 0) {
                    int i21 = s6 ^ i20;
                    i20 = (s6 & i20) << 1;
                    s6 = i21 == true ? 1 : 0;
                }
            }
            String str3 = new String(iArr3, 0, s6);
            try {
                Class<?> cls2 = Class.forName(str2);
                Field field2 = 0 != 0 ? cls2.getField(str3) : cls2.getDeclaredField(str3);
                field2.setAccessible(true);
                obj6 = field2.get(this);
            } catch (Throwable th2) {
                obj6 = null;
            }
            return (JSONObject) obj6;
        }
        int i22 = (((~212689516) & 371543425) | ((~371543425) & 212689516)) ^ (-445143009);
        int iUU7 = qd.UU();
        short s9 = (short) (((~i22) & iUU7) | ((~iUU7) & i22));
        int[] iArr4 = new int["2%l\u000b\u0017".length()];
        Xr xr4 = new Xr("2%l\u000b\u0017");
        int i23 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[i23] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((~i23) & s9) | ((~s9) & i23)));
            i23++;
        }
        String str4 = new String(iArr4, 0, i23);
        int i24 = (1179449743 | (-1179424274)) & ((~1179449743) | (~(-1179424274)));
        int i25 = 1727300456 ^ 2077361198;
        int i26 = ((~(-489078547)) & i25) | ((~i25) & (-489078547));
        int iUU8 = C0478xe.UU();
        short s10 = (short) ((iUU8 | i24) & ((~iUU8) | (~i24)));
        int iUU9 = C0478xe.UU();
        short s11 = (short) ((iUU9 | i26) & ((~iUU9) | (~i26)));
        int[] iArr5 = new int["`P".length()];
        Xr xr5 = new Xr("`P");
        short s12 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i27 = s12 * s11;
            iArr5[s12] = abstractC0283bUUU5.kj(iBj3 - ((i27 | s10) & ((~i27) | (~s10))));
            int i28 = 1;
            while (i28 != 0) {
                int i29 = s12 ^ i28;
                i28 = (s12 & i28) << 1;
                s12 = i29 == true ? 1 : 0;
            }
        }
        String str5 = new String(iArr5, 0, s12);
        try {
            Class<?> cls3 = Class.forName(str4);
            Field field3 = 0 != 0 ? cls3.getField(str5) : cls3.getDeclaredField(str5);
            field3.setAccessible(true);
            obj2 = field3.get(null);
        } catch (Throwable th3) {
            obj2 = null;
        }
        if (mz == ((MZ) obj2)) {
            int i30 = (2053423704 | (-2053423504)) & ((~2053423704) | (~(-2053423504)));
            int i31 = ((2065270388 | 1620715879) & ((~2065270388) | (~1620715879))) ^ (-461614342);
            int iUU10 = qd.UU();
            String strBU = C0368kv.BU("g\\&sa", (short) ((iUU10 | i30) & ((~iUU10) | (~i30))), (short) (qd.UU() ^ i31));
            String strPU = QS.PU("\"\u000f", (short) (qd.UU() ^ (873011959 ^ (-873026098))));
            try {
                Class<?> cls4 = Class.forName(strBU);
                Field field4 = 0 != 0 ? cls4.getField(strPU) : cls4.getDeclaredField(strPU);
                field4.setAccessible(true);
                obj5 = field4.get(this);
            } catch (Throwable th4) {
                obj5 = null;
            }
            return (JSONObject) obj5;
        }
        int i32 = (1368440523 | 1368453391) & ((~1368440523) | (~1368453391));
        int iUU11 = ZK.UU();
        short s13 = (short) (((~i32) & iUU11) | ((~iUU11) & i32));
        int[] iArr6 = new int["\u0001B^X\b".length()];
        Xr xr6 = new Xr("\u0001B^X\b");
        int i33 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj4 = abstractC0283bUUU6.bj(iHm6);
            int i34 = (s13 & s13) + (s13 | s13);
            int i35 = C0495yd.UU[i33 % C0495yd.UU.length] ^ ((i34 & i33) + (i34 | i33));
            while (iBj4 != 0) {
                int i36 = i35 ^ iBj4;
                iBj4 = (i35 & iBj4) << 1;
                i35 = i36;
            }
            iArr6[i33] = abstractC0283bUUU6.kj(i35);
            int i37 = 1;
            while (i37 != 0) {
                int i38 = i33 ^ i37;
                i37 = (i33 & i37) << 1;
                i33 = i38;
            }
        }
        String str6 = new String(iArr6, 0, i33);
        int i39 = ((~(-1718887863)) & 1718903706) | ((~1718903706) & (-1718887863));
        int i40 = 107413089 ^ 812221941;
        int i41 = ((~(-906981602)) & i40) | ((~i40) & (-906981602));
        int iUU12 = qd.UU();
        short s14 = (short) (((~i39) & iUU12) | ((~iUU12) & i39));
        int iUU13 = qd.UU();
        String strPU2 = LX.pU("go", s14, (short) (((~i41) & iUU13) | ((~iUU13) & i41)));
        try {
            Class<?> cls5 = Class.forName(str6);
            Field field5 = 0 != 0 ? cls5.getField(strPU2) : cls5.getDeclaredField(strPU2);
            field5.setAccessible(true);
            obj3 = field5.get(null);
        } catch (Throwable th5) {
            obj3 = null;
        }
        if (mz != ((MZ) obj3)) {
            return null;
        }
        int i42 = 1066915806 ^ 1476124669;
        int i43 = (i42 | (-1751934690)) & ((~i42) | (~(-1751934690)));
        int iUU14 = Xe.UU();
        short s15 = (short) ((iUU14 | i43) & ((~iUU14) | (~i43)));
        int[] iArr7 = new int["F;\u0005R@".length()];
        Xr xr7 = new Xr("F;\u0005R@");
        short s16 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            iArr7[s16] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - (s15 + s16));
            s16 = (s16 & 1) + (s16 | 1);
        }
        String str7 = new String(iArr7, 0, s16);
        int i44 = (1367216692 | 1367231733) & ((~1367216692) | (~1367231733));
        int i45 = (1746539057 | 1746537919) & ((~1746539057) | (~1746537919));
        int iUU15 = C0333iU.UU();
        short s17 = (short) (((~i44) & iUU15) | ((~iUU15) & i44));
        int iUU16 = C0333iU.UU();
        short s18 = (short) ((iUU16 | i45) & ((~iUU16) | (~i45)));
        int[] iArr8 = new int["#$".length()];
        Xr xr8 = new Xr("#$");
        short s19 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            iArr8[s19] = abstractC0283bUUU8.kj((abstractC0283bUUU8.bj(iHm8) - (s17 + s19)) + s18);
            s19 = (s19 & 1) + (s19 | 1);
        }
        String str8 = new String(iArr8, 0, s19);
        try {
            Class<?> cls6 = Class.forName(str7);
            Field field6 = 0 != 0 ? cls6.getField(str8) : cls6.getDeclaredField(str8);
            field6.setAccessible(true);
            obj4 = field6.get(this);
        } catch (Throwable th6) {
            obj4 = null;
        }
        return (JSONObject) obj4;
    }

    public static AbstractC0237Lv gU(C0409qP c0409qP, byte[] bArr) {
        return C0312gK.bU(c0409qP, bArr.length, (C0431tL) new C0431tL().mnz(41217, bArr));
    }

    public static int kU(int i) {
        int iRotateRight = Integer.rotateRight(i, ((~531716846) & 531716841) | ((~531716841) & 531716846));
        int i2 = (1786067368 | 581134679) & ((~1786067368) | (~581134679));
        int iRotateRight2 = Integer.rotateRight(i, (i2 | 1222004973) & ((~i2) | (~1222004973)));
        int i3 = (iRotateRight | iRotateRight2) & ((~iRotateRight) | (~iRotateRight2));
        int i4 = i >>> 3;
        return ((~i4) & i3) | ((~i3) & i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v137, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v207, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v229, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v242, types: [int] */
    /* JADX WARN: Type inference failed for: r0v275, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v297, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v319, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v351, types: [int] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v74, types: [java.lang.Throwable] */
    public void ZPU(MZ mz, EnumC0259Vk enumC0259Vk) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        try {
            JSONObject jSONObject = new JSONObject();
            int i = (814195361 | (-814190994)) & ((~814195361) | (~(-814190994)));
            int i2 = (251953743 | (-251964044)) & ((~251953743) | (~(-251964044)));
            short sUU = (short) (Bf.UU() ^ i);
            short sUU2 = (short) (Bf.UU() ^ i2);
            int[] iArr = new int["E9*pF".length()];
            Xr xr = new Xr("E9*pF");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i3 = (s * sUU2) ^ sUU;
                iArr[s] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                s = (s & 1) + (s | 1);
            }
            String str = new String(iArr, 0, s);
            int i4 = ((~1474169207) & 242738539) | ((~242738539) & 1474169207);
            int i5 = ((~1504312812) & i4) | ((~i4) & 1504312812);
            int iUU = GZ.UU();
            short s2 = (short) ((iUU | i5) & ((~iUU) | (~i5)));
            int[] iArr2 = new int["\u001b1".length()];
            Xr xr2 = new Xr("\u001b1");
            int i6 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s3 = C0495yd.UU[i6 % C0495yd.UU.length];
                short s4 = s2;
                int i7 = i6;
                while (i7 != 0) {
                    int i8 = s4 ^ i7;
                    i7 = (s4 & i7) << 1;
                    s4 = i8 == true ? 1 : 0;
                }
                iArr2[i6] = abstractC0283bUUU2.kj(iBj2 - (((~s4) & s3) | ((~s3) & s4)));
                i6 = (i6 & 1) + (i6 | 1);
            }
            String str2 = new String(iArr2, 0, i6);
            try {
                Class<?> cls = Class.forName(str);
                Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
                field.setAccessible(true);
                obj = field.get(null);
            } catch (Throwable th) {
                obj = null;
            }
            if (mz == ((MZ) obj)) {
                int i9 = 529276512 ^ (-529297934);
                int iUU2 = qd.UU();
                String strGU = ServiceConnectionC0361kT.gU("h[#nZ", (short) ((iUU2 | i9) & ((~iUU2) | (~i9))));
                int i10 = 1482028149 ^ 67607761;
                int i11 = (i10 | 1548887237) & ((~i10) | (~1548887237));
                int iUU3 = C0333iU.UU();
                String strKU = C0317gZ.KU("VH", (short) ((iUU3 | i11) & ((~iUU3) | (~i11))));
                try {
                    Class<?> cls2 = Class.forName(strGU);
                    Field field2 = 0 != 0 ? cls2.getField(strKU) : cls2.getDeclaredField(strKU);
                    field2.setAccessible(true);
                    obj10 = field2.get(this);
                } catch (Throwable th2) {
                    obj10 = null;
                }
                JSONObject jSONObject2 = (JSONObject) obj10;
                String string = mz.toString();
                int i12 = ((~(-622160682)) & 622139578) | ((~622139578) & (-622160682));
                int iUU4 = KK.UU();
                short s5 = (short) (((~i12) & iUU4) | ((~iUU4) & i12));
                int[] iArr3 = new int["\u0011\u0004K\u0017\u000b".length()];
                Xr xr3 = new Xr("\u0011\u0004K\u0017\u000b");
                short s6 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[s6] = abstractC0283bUUU3.kj((s5 ^ s6) + abstractC0283bUUU3.bj(iHm3));
                    int i13 = 1;
                    while (i13 != 0) {
                        int i14 = s6 ^ i13;
                        i13 = (s6 & i13) << 1;
                        s6 = i14 == true ? 1 : 0;
                    }
                }
                String str3 = new String(iArr3, 0, s6);
                int i15 = (2030646616 | 2030646816) & ((~2030646616) | (~2030646816));
                int i16 = (74303867 | 2112864141) & ((~74303867) | (~2112864141));
                int i17 = ((~2038586676) & i16) | ((~i16) & 2038586676);
                int iUU5 = GZ.UU();
                short s7 = (short) (((~i15) & iUU5) | ((~iUU5) & i15));
                int iUU6 = GZ.UU();
                String strUU = C0290cX.uU("3\u001c", s7, (short) ((iUU6 | i17) & ((~iUU6) | (~i17))));
                try {
                    Class<?> cls3 = Class.forName(str3);
                    Field field3 = 0 != 0 ? cls3.getField(strUU) : cls3.getDeclaredField(strUU);
                    field3.setAccessible(true);
                    obj11 = field3.get(this);
                } catch (Throwable th3) {
                    obj11 = null;
                }
                jSONObject2.put(string, (JSONObject) obj11);
                int i18 = 661563275 ^ 53072057;
                int i19 = ((~608646440) & i18) | ((~i18) & 608646440);
                int iUU7 = ZK.UU();
                String strKU2 = C0470xS.kU("\u001c\u0011Z(\u0016", (short) (((~i19) & iUU7) | ((~iUU7) & i19)));
                int i20 = 1385176006 ^ 1293588753;
                int i21 = ((~529189970) & i20) | ((~i20) & 529189970);
                int i22 = ((~1377347294) & 1377348113) | ((~1377348113) & 1377347294);
                int iUU8 = C0333iU.UU();
                String strGU2 = C0388nq.GU("s\\", (short) ((iUU8 | i21) & ((~iUU8) | (~i21))), (short) (C0333iU.UU() ^ i22));
                try {
                    Class<?> cls4 = Class.forName(strKU2);
                    Field field4 = 0 != 0 ? cls4.getField(strGU2) : cls4.getDeclaredField(strGU2);
                    field4.setAccessible(true);
                    obj12 = field4.get(this);
                } catch (Throwable th4) {
                    obj12 = null;
                }
                ((JSONObject) obj12).put(enumC0259Vk.toString(), jSONObject);
            } else {
                int i23 = (1440600567 | (-1440589000)) & ((~1440600567) | (~(-1440589000)));
                int iUU9 = Bf.UU();
                short s8 = (short) (((~i23) & iUU9) | ((~iUU9) & i23));
                int[] iArr4 = new int["4)r\u0013!".length()];
                Xr xr4 = new Xr("4)r\u0013!");
                int i24 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    short s9 = s8;
                    int i25 = s8;
                    while (i25 != 0) {
                        int i26 = s9 ^ i25;
                        i25 = (s9 & i25) << 1;
                        s9 = i26 == true ? 1 : 0;
                    }
                    iArr4[i24] = abstractC0283bUUU4.kj(iBj3 - ((s9 & i24) + (s9 | i24)));
                    i24++;
                }
                String str4 = new String(iArr4, 0, i24);
                int i27 = (1681151112 | 557996127) & ((~1681151112) | (~557996127));
                int i28 = ((~(-1165382226)) & i27) | ((~i27) & (-1165382226));
                int i29 = ((179620420 | 742099045) & ((~179620420) | (~742099045))) ^ (-646924558);
                int iUU10 = Xe.UU();
                short s10 = (short) ((iUU10 | i28) & ((~iUU10) | (~i28)));
                int iUU11 = Xe.UU();
                String strJU = XW.jU("l.", s10, (short) (((~i29) & iUU11) | ((~iUU11) & i29)));
                try {
                    Class<?> cls5 = Class.forName(str4);
                    Field field5 = 0 != 0 ? cls5.getField(strJU) : cls5.getDeclaredField(strJU);
                    field5.setAccessible(true);
                    obj2 = field5.get(null);
                } catch (Throwable th5) {
                    obj2 = null;
                }
                if (mz == ((MZ) obj2)) {
                    short sUU3 = (short) (Xe.UU() ^ (((~(-17276149)) & 17300953) | ((~17300953) & (-17276149))));
                    int[] iArr5 = new int["\u0010\u0003J\u0016\n".length()];
                    Xr xr5 = new Xr("\u0010\u0003J\u0016\n");
                    short s11 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        iArr5[s11] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((sUU3 | s11) & ((~sUU3) | (~s11))));
                        int i30 = 1;
                        while (i30 != 0) {
                            int i31 = s11 ^ i30;
                            i30 = (s11 & i30) << 1;
                            s11 = i31 == true ? 1 : 0;
                        }
                    }
                    String str5 = new String(iArr5, 0, s11);
                    int i32 = (1631959167 | (-1631959611)) & ((~1631959167) | (~(-1631959611)));
                    int i33 = (536329166 | 705402962) & ((~536329166) | (~705402962));
                    int i34 = ((~(-905738829)) & i33) | ((~i33) & (-905738829));
                    int iUU12 = Xe.UU();
                    short s12 = (short) ((iUU12 | i32) & ((~iUU12) | (~i32)));
                    int iUU13 = Xe.UU();
                    String strQU = LK.qU("m#", s12, (short) ((iUU13 | i34) & ((~iUU13) | (~i34))));
                    try {
                        Class<?> cls6 = Class.forName(str5);
                        Field field6 = 0 != 0 ? cls6.getField(strQU) : cls6.getDeclaredField(strQU);
                        field6.setAccessible(true);
                        obj7 = field6.get(this);
                    } catch (Throwable th6) {
                        obj7 = null;
                    }
                    JSONObject jSONObject3 = (JSONObject) obj7;
                    String string2 = mz.toString();
                    int i35 = ((~(-766200259)) & 766200571) | ((~766200571) & (-766200259));
                    int i36 = (2109005408 | 196323826) & ((~2109005408) | (~196323826));
                    int i37 = ((~(-1980191547)) & i36) | ((~i36) & (-1980191547));
                    short sUU4 = (short) (C0478xe.UU() ^ i35);
                    int iUU14 = C0478xe.UU();
                    short s13 = (short) ((iUU14 | i37) & ((~iUU14) | (~i37)));
                    int[] iArr6 = new int["3(q?-".length()];
                    Xr xr6 = new Xr("3(q?-");
                    int i38 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj4 = abstractC0283bUUU6.bj(iHm6);
                        short s14 = sUU4;
                        int i39 = i38;
                        while (i39 != 0) {
                            int i40 = s14 ^ i39;
                            i39 = (s14 & i39) << 1;
                            s14 = i40 == true ? 1 : 0;
                        }
                        iArr6[i38] = abstractC0283bUUU6.kj((iBj4 - s14) - s13);
                        i38++;
                    }
                    String str6 = new String(iArr6, 0, i38);
                    int i41 = (960047869 | 1791185592) & ((~960047869) | (~1791185592));
                    int i42 = ((~(-1408919013)) & i41) | ((~i41) & (-1408919013));
                    int iUU15 = Bf.UU();
                    String strPU = QS.PU("^K", (short) ((iUU15 | i42) & ((~iUU15) | (~i42))));
                    try {
                        Class<?> cls7 = Class.forName(str6);
                        Field field7 = 0 != 0 ? cls7.getField(strPU) : cls7.getDeclaredField(strPU);
                        field7.setAccessible(true);
                        obj8 = field7.get(this);
                    } catch (Throwable th7) {
                        obj8 = null;
                    }
                    jSONObject3.put(string2, (JSONObject) obj8);
                    String strXU = Lq.xU("^$._=", (short) (C0333iU.UU() ^ ((179093314 ^ 1396090359) ^ 1503281970)));
                    int i43 = ((~(-432627086)) & 432623237) | ((~432623237) & (-432627086));
                    int i44 = (1383592006 | (-1383589261)) & ((~1383592006) | (~(-1383589261)));
                    int iUU16 = qd.UU();
                    short s15 = (short) (((~i43) & iUU16) | ((~iUU16) & i43));
                    short sUU5 = (short) (qd.UU() ^ i44);
                    int[] iArr7 = new int["X1".length()];
                    Xr xr7 = new Xr("X1");
                    short s16 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj5 = abstractC0283bUUU7.bj(iHm7);
                        short s17 = C0495yd.UU[s16 % C0495yd.UU.length];
                        int i45 = (s16 * sUU5) + s15;
                        iArr7[s16] = abstractC0283bUUU7.kj(iBj5 - ((s17 | i45) & ((~s17) | (~i45))));
                        s16 = (s16 & 1) + (s16 | 1);
                    }
                    String str7 = new String(iArr7, 0, s16);
                    try {
                        Class<?> cls8 = Class.forName(strXU);
                        Field field8 = 0 != 0 ? cls8.getField(str7) : cls8.getDeclaredField(str7);
                        field8.setAccessible(true);
                        obj9 = field8.get(this);
                    } catch (Throwable th8) {
                        obj9 = null;
                    }
                    ((JSONObject) obj9).put(enumC0259Vk.toString(), jSONObject);
                } else {
                    int i46 = ((~907111268) & 627921041) | ((~627921041) & 907111268);
                    int i47 = ((~326911061) & i46) | ((~i46) & 326911061);
                    int iUU17 = ZK.UU();
                    String strUU2 = C0470xS.UU("/$m\u000e\u001c", (short) (((~i47) & iUU17) | ((~iUU17) & i47)));
                    int i48 = 1657725214 ^ 175295828;
                    int i49 = (i48 | (-1757181992)) & ((~i48) | (~(-1757181992)));
                    int i50 = (511446635 | (-511457543)) & ((~511446635) | (~(-511457543)));
                    int iUU18 = Xe.UU();
                    short s18 = (short) (((~i49) & iUU18) | ((~iUU18) & i49));
                    int iUU19 = Xe.UU();
                    short s19 = (short) (((~i50) & iUU19) | ((~iUU19) & i50));
                    int[] iArr8 = new int["*\u0015".length()];
                    Xr xr8 = new Xr("*\u0015");
                    short s20 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        iArr8[s20] = abstractC0283bUUU8.kj((abstractC0283bUUU8.bj(iHm8) - (s18 + s20)) + s19);
                        int i51 = 1;
                        while (i51 != 0) {
                            int i52 = s20 ^ i51;
                            i51 = (s20 & i51) << 1;
                            s20 = i52 == true ? 1 : 0;
                        }
                    }
                    String str8 = new String(iArr8, 0, s20);
                    try {
                        Class<?> cls9 = Class.forName(strUU2);
                        Field field9 = 0 != 0 ? cls9.getField(str8) : cls9.getDeclaredField(str8);
                        field9.setAccessible(true);
                        obj3 = field9.get(null);
                    } catch (Throwable th9) {
                        obj3 = null;
                    }
                    if (mz == ((MZ) obj3)) {
                        int i53 = (1857761961 | 1887871294) & ((~1857761961) | (~1887871294));
                        int i54 = ((~(-507355787)) & i53) | ((~i53) & (-507355787));
                        int i55 = ((~1801963538) & 1184236257) | ((~1184236257) & 1801963538);
                        int i56 = (i55 | (-770826709)) & ((~i55) | (~(-770826709)));
                        short sUU6 = (short) (KK.UU() ^ i54);
                        int iUU20 = KK.UU();
                        String strJU2 = TL.JU("\rv>K*", sUU6, (short) ((iUU20 | i56) & ((~iUU20) | (~i56))));
                        int i57 = (1832676248 | 400143392) & ((~1832676248) | (~400143392));
                        short sUU7 = (short) (Xe.UU() ^ ((i57 | (-2061861914)) & ((~i57) | (~(-2061861914)))));
                        int[] iArr9 = new int["?\u0005".length()];
                        Xr xr9 = new Xr("?\u0005");
                        short s21 = 0;
                        while (xr9.zm()) {
                            int iHm9 = xr9.hm();
                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                            int iBj6 = abstractC0283bUUU9.bj(iHm9);
                            short s22 = C0495yd.UU[s21 % C0495yd.UU.length];
                            int i58 = (sUU7 & s21) + (sUU7 | s21);
                            iArr9[s21] = abstractC0283bUUU9.kj(iBj6 - (((~i58) & s22) | ((~s22) & i58)));
                            int i59 = 1;
                            while (i59 != 0) {
                                int i60 = s21 ^ i59;
                                i59 = (s21 & i59) << 1;
                                s21 = i60 == true ? 1 : 0;
                            }
                        }
                        String str9 = new String(iArr9, 0, s21);
                        try {
                            Class<?> cls10 = Class.forName(strJU2);
                            Field field10 = 0 != 0 ? cls10.getField(str9) : cls10.getDeclaredField(str9);
                            field10.setAccessible(true);
                            obj4 = field10.get(this);
                        } catch (Throwable th10) {
                            obj4 = null;
                        }
                        JSONObject jSONObject4 = (JSONObject) obj4;
                        String string3 = mz.toString();
                        int i61 = ((~2019198286) & 2019206661) | ((~2019206661) & 2019198286);
                        int iUU21 = C0333iU.UU();
                        String strGU3 = ServiceConnectionC0361kT.gU("!\u0014['\u0013", (short) ((iUU21 | i61) & ((~iUU21) | (~i61))));
                        String strKU3 = C0317gZ.KU("76", (short) (KK.UU() ^ ((((~1237867695) & 1531082251) | ((~1531082251) & 1237867695)) ^ (-311060733))));
                        try {
                            Class<?> cls11 = Class.forName(strGU3);
                            Field field11 = 0 != 0 ? cls11.getField(strKU3) : cls11.getDeclaredField(strKU3);
                            field11.setAccessible(true);
                            obj5 = field11.get(this);
                        } catch (Throwable th11) {
                            obj5 = null;
                        }
                        jSONObject4.put(string3, (JSONObject) obj5);
                        int i62 = (325121726 | 491819491) & ((~325121726) | (~491819491));
                        short sUU8 = (short) (qd.UU() ^ (((~(-238048425)) & i62) | ((~i62) & (-238048425))));
                        int[] iArr10 = new int["RG\u0011^L".length()];
                        Xr xr10 = new Xr("RG\u0011^L");
                        short s23 = 0;
                        while (xr10.zm()) {
                            int iHm10 = xr10.hm();
                            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                            iArr10[s23] = abstractC0283bUUU10.kj(((sUU8 | s23) & ((~sUU8) | (~s23))) + abstractC0283bUUU10.bj(iHm10));
                            int i63 = 1;
                            while (i63 != 0) {
                                int i64 = s23 ^ i63;
                                i63 = (s23 & i63) << 1;
                                s23 = i64 == true ? 1 : 0;
                            }
                        }
                        String str10 = new String(iArr10, 0, s23);
                        int i65 = 264085938 ^ 314548532;
                        String strUU3 = C0290cX.uU("\u0003\u0002", (short) (ZK.UU() ^ ((i65 | 486701247) & ((~i65) | (~486701247)))), (short) (ZK.UU() ^ (1839823154 ^ 1839809702)));
                        try {
                            Class<?> cls12 = Class.forName(str10);
                            Field field12 = 0 != 0 ? cls12.getField(strUU3) : cls12.getDeclaredField(strUU3);
                            field12.setAccessible(true);
                            obj6 = field12.get(this);
                        } catch (Throwable th12) {
                            obj6 = null;
                        }
                        ((JSONObject) obj6).put(enumC0259Vk.toString(), jSONObject);
                    }
                }
            }
        } catch (JSONException e) {
        }
    }

    public void kPU(MZ mz, EnumC0259Vk enumC0259Vk, Map<String, String> map) throws JSONException {
        try {
            ZPU(mz, enumC0259Vk);
            JSONObject jSONObjectUU = UU(mz);
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                jSONObject.put(str, map.get(str));
            }
            jSONObjectUU.put(enumC0259Vk.toString(), jSONObject);
        } catch (JSONException e) {
        }
    }
}
