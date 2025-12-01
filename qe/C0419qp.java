package qe;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: qe.qp, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0419qp {
    public static Map<XZ, Integer> UU = null;
    public static byte[] bU = null;

    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Throwable] */
    static {
        int iUU = C0478xe.UU();
        int i = (1399738388 | 1563081433) & ((~1399738388) | (~1563081433));
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int iUU2 = GZ.UU();
        Object[] objArr = new Object[0];
        int i3 = ((~(-205535256)) & 205549364) | ((~205549364) & (-205535256));
        int iUU3 = C0478xe.UU();
        Method declaredMethod = Class.forName(QS.PU("D7~A?", (short) ((iUU2 | i2) & ((~iUU2) | (~i2))))).getDeclaredMethod(Lq.xU("{K[", (short) ((iUU3 | i3) & ((~iUU3) | (~i3)))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            byte[] bArr = (byte[]) declaredMethod.invoke(null, objArr);
            int i4 = ((~2112613503) & 1881180639) | ((~1881180639) & 2112613503);
            int i5 = (i4 | 231427863) & ((~i4) | (~231427863));
            int i6 = (1187052206 | 1187022209) & ((~1187052206) | (~1187022209));
            int iUU4 = C0333iU.UU();
            short s = (short) ((iUU4 | i5) & ((~iUU4) | (~i5)));
            int iUU5 = C0333iU.UU();
            short s2 = (short) ((iUU5 | i6) & ((~iUU5) | (~i6)));
            int[] iArr = new int["\by\u0011\u0004O".length()];
            Xr xr = new Xr("\by\u0011\u0004O");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                int i7 = s3 * s2;
                int i8 = s;
                while (i8 != 0) {
                    int i9 = i7 ^ i8;
                    i8 = (i7 & i8) << 1;
                    i7 = i9;
                }
                iArr[s3] = abstractC0283bUUU.kj(iBj - ((s4 | i7) & ((~s4) | (~i7))));
                int i10 = 1;
                while (i10 != 0) {
                    int i11 = s3 ^ i10;
                    i10 = (s3 & i10) << 1;
                    s3 = i11 == true ? 1 : 0;
                }
            }
            String str = new String(iArr, 0, s3);
            int i12 = ((~(-1212233801)) & 1212247662) | ((~1212247662) & (-1212233801));
            int iUU6 = Bf.UU();
            short s5 = (short) (((~i12) & iUU6) | ((~iUU6) & i12));
            int[] iArr2 = new int["`T".length()];
            Xr xr2 = new Xr("`T");
            int i13 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s6 = s5;
                int i14 = i13;
                while (i14 != 0) {
                    int i15 = s6 ^ i14;
                    i14 = (s6 & i14) << 1;
                    s6 = i15 == true ? 1 : 0;
                }
                iArr2[i13] = abstractC0283bUUU2.kj(iBj2 - s6);
                i13++;
            }
            String str2 = new String(iArr2, 0, i13);
            try {
                Class<?> cls = Class.forName(str);
                Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
                field.setAccessible(true);
                field.set(null, bArr);
            } catch (Throwable th) {
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0522 A[LOOP:20: B:116:0x051c->B:118:0x0522, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0577 A[LOOP:21: B:122:0x0571->B:124:0x0577, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x062b A[Catch: all -> 0x0775, LOOP:22: B:151:0x0629->B:152:0x062b, LOOP_END, TryCatch #18 {all -> 0x0775, blocks: (B:150:0x0614, B:152:0x062b, B:153:0x0632, B:157:0x066f, B:159:0x0686, B:160:0x06a5, B:162:0x06b3), top: B:341:0x0614 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x06b3 A[Catch: all -> 0x0775, TRY_LEAVE, TryCatch #18 {all -> 0x0775, blocks: (B:150:0x0614, B:152:0x062b, B:153:0x0632, B:157:0x066f, B:159:0x0686, B:160:0x06a5, B:162:0x06b3), top: B:341:0x0614 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x087d A[LOOP:27: B:217:0x0877->B:219:0x087d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x05ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v138, types: [int] */
    /* JADX WARN: Type inference failed for: r0v173, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v204, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v241, types: [int] */
    /* JADX WARN: Type inference failed for: r0v344, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v439, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v463, types: [int] */
    /* JADX WARN: Type inference failed for: r0v487, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void gU() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3057
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0419qp.gU():void");
    }

    public static String kU(String str) {
        int iUU = KK.UU();
        int i = ((~(-966578266)) & 803485304) | ((~803485304) & (-966578266));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = C0333iU.UU();
        int i3 = (608203971 | 479502369) & ((~608203971) | (~479502369));
        int i4 = ((~i3) & iUU2) | ((~iUU2) & i3);
        int iUU3 = Bf.UU();
        String str2 = str.split(ServiceConnectionC0361kT.XU("7", (short) ((iUU3 | i2) & ((~iUU3) | (~i2))), (short) (Bf.UU() ^ i4)))[r2.length - 1];
        int iUU4 = Bf.UU();
        int i5 = (1694273776 | (-575668413)) & ((~1694273776) | (~(-575668413)));
        if (!str2.startsWith(TL.JU("\u0017fs\u0004 Z", (short) (Xe.UU() ^ ((iUU4 | i5) & ((~iUU4) | (~i5)))), (short) (Xe.UU() ^ ((1437995297 | (-1437997480)) & ((~1437995297) | (~(-1437997480)))))))) {
            return str2;
        }
        int length = str2.length();
        int i6 = -4;
        while (i6 != 0) {
            int i7 = length ^ i6;
            i6 = (length & i6) << 1;
            length = i7;
        }
        int i8 = 529476040 ^ 115656469;
        return str2.substring(((~426503899) & i8) | ((~i8) & 426503899), length);
    }

    public static byte[] lnz() {
        int iUU = qd.UU();
        byte[] bArr = new byte[(iUU | 609673205) & ((~iUU) | (~609673205))];
        // fill-array-data instruction
        bArr[0] = 123;
        bArr[1] = -81;
        bArr[2] = -1;
        bArr[3] = -35;
        bArr[4] = -118;
        bArr[5] = 63;
        bArr[6] = -70;
        bArr[7] = 125;
        return bArr;
    }
}
