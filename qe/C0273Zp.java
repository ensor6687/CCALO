package qe;

import android.os.Bundle;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: qe.Zp, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0273Zp implements InterfaceC0250Qs {
    Qf UU;
    int[] bU;

    public static void UU() throws Throwable {
        int i = (743366739 | 743353803) & ((~743366739) | (~743353803));
        int iUU = GZ.UU();
        Object[] objArr = new Object[0];
        int iUU2 = C0478xe.UU();
        int i2 = (339136311 | (-443704694)) & ((~339136311) | (~(-443704694)));
        int i3 = (iUU2 | i2) & ((~iUU2) | (~i2));
        int iUU3 = C0478xe.UU();
        int i4 = (1837778241 | (-1674490912)) & ((~1837778241) | (~(-1674490912)));
        int i5 = ((~i4) & iUU3) | ((~iUU3) & i4);
        int iUU4 = Bf.UU();
        short s = (short) (((~i3) & iUU4) | ((~iUU4) & i3));
        int iUU5 = Bf.UU();
        Method declaredMethod = Class.forName(C0470xS.bU("8-v\u00111", (short) ((iUU | i) & ((~iUU) | (~i))))).getDeclaredMethod(XW.jU("E\u001f\u001c\u0013", s, (short) (((~i5) & iUU5) | ((~iUU5) & i5))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static String bU(String str) {
        if (str == null) {
            return null;
        }
        return C0446vK.kU((byte[]) C0293cx.vBz(468656, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v119, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v153, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v184, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v53, types: [int] */
    /* JADX WARN: Type inference failed for: r0v77, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v93, types: [java.lang.Throwable] */
    @Override // qe.InterfaceC0250Qs
    public void ZcU(Bundle bundle) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int iUU = C0333iU.UU();
        int i = ((~1431359273) & 1837371794) | ((~1837371794) & 1431359273);
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = Xe.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int[] iArr = new int["/#.1%.".length()];
        Xr xr = new Xr("/#.1%.");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s | i3) & ((~s) | (~i3))));
            i3++;
        }
        C0367kp c0367kp = (C0367kp) bundle.getSerializable(new String(iArr, 0, i3));
        if (c0367kp != null) {
            int iUU3 = Bf.UU() ^ (-1185724266);
            int i4 = (444819998 | (-444825049)) & ((~444819998) | (~(-444825049)));
            int iUU4 = Xe.UU();
            short s2 = (short) (((~iUU3) & iUU4) | ((~iUU4) & iUU3));
            int iUU5 = Xe.UU();
            short s3 = (short) ((iUU5 | i4) & ((~iUU5) | (~i4)));
            int[] iArr2 = new int["\u001c<1\u001c-".length()];
            Xr xr2 = new Xr("\u001c<1\u001c-");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s4 * s3) ^ s2));
                s4 = (s4 & 1) + (s4 | 1);
            }
            String str = new String(iArr2, 0, s4);
            int i5 = ((1773918366 | 495145516) & ((~1773918366) | (~495145516))) ^ 1949886826;
            int iUU6 = C0333iU.UU();
            int i6 = ((~(-1020108084)) & 68747583) | ((~68747583) & (-1020108084));
            int i7 = (iUU6 | i6) & ((~iUU6) | (~i6));
            short sUU = (short) (ZK.UU() ^ i5);
            int iUU7 = ZK.UU();
            String strBU = C0368kv.BU("\u001d\u0011", sUU, (short) ((iUU7 | i7) & ((~iUU7) | (~i7))));
            try {
                Class<?> cls = Class.forName(str);
                Field field = 1 != 0 ? cls.getField(strBU) : cls.getDeclaredField(strBU);
                field.setAccessible(true);
                obj3 = field.get(c0367kp);
            } catch (Throwable th) {
                obj3 = null;
            }
            int[] iArr3 = (int[]) obj3;
            int i8 = 2071374090 ^ 525602884;
            int i9 = ((~1680000873) & i8) | ((~i8) & 1680000873);
            int iUU8 = ZK.UU();
            String strPU = QS.PU("E8\u007f+@", (short) ((iUU8 | i9) & ((~iUU8) | (~i9))));
            int i10 = ((~842864440) & 95541987) | ((~95541987) & 842864440);
            int i11 = ((~(-931975421)) & i10) | ((~i10) & (-931975421));
            int iUU9 = KK.UU();
            String strXU = Lq.xU("}\u0016", (short) (((~i11) & iUU9) | ((~iUU9) & i11)));
            try {
                Class<?> cls2 = Class.forName(strPU);
                Field field2 = 0 != 0 ? cls2.getField(strXU) : cls2.getDeclaredField(strXU);
                field2.setAccessible(true);
                field2.set(this, iArr3);
            } catch (Throwable th2) {
            }
            int i12 = ((~73005689) & 1462273693) | ((~1462273693) & 73005689);
            int i13 = ((~1399927373) & i12) | ((~i12) & 1399927373);
            int i14 = (1644165009 | 1880771256) & ((~1644165009) | (~1880771256));
            int i15 = ((~300257525) & i14) | ((~i14) & 300257525);
            int iUU10 = C0333iU.UU();
            String strPU2 = LX.pU("+-RLl", (short) (((~i13) & iUU10) | ((~iUU10) & i13)), (short) (C0333iU.UU() ^ i15));
            int i16 = ((~767235628) & 1454087191) | ((~1454087191) & 767235628);
            short sUU2 = (short) (GZ.UU() ^ (((~2064705308) & i16) | ((~i16) & 2064705308)));
            int[] iArr4 = new int["\u0011\u0012".length()];
            Xr xr3 = new Xr("\u0011\u0012");
            int i17 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj = abstractC0283bUUU3.bj(iHm3);
                short s5 = sUU2;
                int i18 = i17;
                while (i18 != 0) {
                    int i19 = s5 ^ i18;
                    i18 = (s5 & i18) << 1;
                    s5 = i19 == true ? 1 : 0;
                }
                iArr4[i17] = abstractC0283bUUU3.kj(iBj - s5);
                i17 = (i17 & 1) + (i17 | 1);
            }
            String str2 = new String(iArr4, 0, i17);
            try {
                Class<?> cls3 = Class.forName(strPU2);
                Field field3 = 1 != 0 ? cls3.getField(str2) : cls3.getDeclaredField(str2);
                field3.setAccessible(true);
                obj4 = field3.get(c0367kp);
            } catch (Throwable th3) {
                obj4 = null;
            }
            Qf qf = new Qf((String) obj4);
            int i20 = ((~(-204643166)) & 204645011) | ((~204645011) & (-204643166));
            int i21 = (1344451187 ^ 1091798184) ^ (-288440718);
            int iUU11 = C0478xe.UU();
            short s6 = (short) (((~i20) & iUU11) | ((~iUU11) & i20));
            int iUU12 = C0478xe.UU();
            short s7 = (short) ((iUU12 | i21) & ((~iUU12) | (~i21)));
            int[] iArr5 = new int["]R\u001cI`".length()];
            Xr xr4 = new Xr("]R\u001cI`");
            int i22 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj2 = abstractC0283bUUU4.bj(iHm4);
                short s8 = s6;
                int i23 = i22;
                while (i23 != 0) {
                    int i24 = s8 ^ i23;
                    i23 = (s8 & i23) << 1;
                    s8 = i24 == true ? 1 : 0;
                }
                iArr5[i22] = abstractC0283bUUU4.kj((iBj2 - s8) + s7);
                i22 = (i22 & 1) + (i22 | 1);
            }
            String str3 = new String(iArr5, 0, i22);
            int i25 = (803932979 | 1958819409) & ((~803932979) | (~1958819409));
            int i26 = (i25 | (-1529484333)) & ((~i25) | (~(-1529484333)));
            int i27 = (1648909711 | 2100506964) & ((~1648909711) | (~2100506964));
            int i28 = ((~(-528163961)) & i27) | ((~i27) & (-528163961));
            int iUU13 = KK.UU();
            short s9 = (short) (((~i26) & iUU13) | ((~iUU13) & i26));
            int iUU14 = KK.UU();
            short s10 = (short) (((~i28) & iUU14) | ((~iUU14) & i28));
            int[] iArr6 = new int["\u0011#".length()];
            Xr xr5 = new Xr("\u0011#");
            int i29 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr6[i29] = abstractC0283bUUU5.kj(((i29 * s10) ^ s9) + abstractC0283bUUU5.bj(iHm5));
                i29++;
            }
            String str4 = new String(iArr6, 0, i29);
            try {
                Class<?> cls4 = Class.forName(str3);
                Field field4 = 0 != 0 ? cls4.getField(str4) : cls4.getDeclaredField(str4);
                field4.setAccessible(true);
                field4.set(this, qf);
            } catch (Throwable th4) {
            }
        }
        int i30 = 1926194702 ^ 1926194944;
        int iUU15 = C0333iU.UU();
        short s11 = (short) (((~i30) & iUU15) | ((~iUU15) & i30));
        int[] iArr7 = new int["B\u0006\u001c,b".length()];
        Xr xr6 = new Xr("B\u0006\u001c,b");
        short s12 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj3 = abstractC0283bUUU6.bj(iHm6);
            short s13 = C0495yd.UU[s12 % C0495yd.UU.length];
            int i31 = s11 + s12;
            iArr7[s12] = abstractC0283bUUU6.kj(iBj3 - (((~i31) & s13) | ((~s13) & i31)));
            s12 = (s12 & 1) + (s12 | 1);
        }
        String str5 = new String(iArr7, 0, s12);
        int i32 = 2031469426 ^ (-2031462878);
        int iUU16 = Xe.UU();
        String strGU = ServiceConnectionC0361kT.gU("1#", (short) (((~i32) & iUU16) | ((~iUU16) & i32)));
        try {
            Class<?> cls5 = Class.forName(str5);
            Field field5 = 0 != 0 ? cls5.getField(strGU) : cls5.getDeclaredField(strGU);
            field5.setAccessible(true);
            obj = field5.get(this);
        } catch (Throwable th5) {
            obj = null;
        }
        int[] iArr8 = (int[]) obj;
        int i33 = 1174393094 ^ 1174393968;
        int iUU17 = GZ.UU();
        String strKU = C0317gZ.KU("8+r\u001e3", (short) (((~i33) & iUU17) | ((~iUU17) & i33)));
        int i34 = 1085853340 ^ 868058388;
        int i35 = ((~1929716345) & i34) | ((~i34) & 1929716345);
        int iUU18 = C0333iU.UU();
        String strQU = C0300eb.QU("z{", (short) (((~i35) & iUU18) | ((~iUU18) & i35)));
        try {
            Class<?> cls6 = Class.forName(strKU);
            Field field6 = 0 != 0 ? cls6.getField(strQU) : cls6.getDeclaredField(strQU);
            field6.setAccessible(true);
            obj2 = field6.get(this);
        } catch (Throwable th6) {
            obj2 = null;
        }
        Aq.ze(iArr8, (Qf) obj2);
    }
}
