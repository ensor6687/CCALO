package qe;

import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class VK {
    public final InterfaceC0250Qs UU;
    public final XK bU;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v56, types: [int] */
    public VK(InterfaceC0250Qs interfaceC0250Qs, XK xk) {
        int i = 366329876 ^ 1306047554;
        int i2 = ((~(-1477276303)) & i) | ((~i) & (-1477276303));
        int iUU = GZ.UU();
        int i3 = 264438657 ^ (-570702210);
        int i4 = ((~i3) & iUU) | ((~iUU) & i3);
        short sUU = (short) (Xe.UU() ^ i2);
        short sUU2 = (short) (Xe.UU() ^ i4);
        int[] iArr = new int["\u0018QvOg".length()];
        Xr xr = new Xr("\u0018QvOg");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[s % C0495yd.UU.length];
            short s3 = sUU;
            int i5 = sUU;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
            int i7 = s * sUU2;
            int i8 = (s3 & i7) + (s3 | i7);
            int i9 = ((~i8) & s2) | ((~s2) & i8);
            iArr[s] = abstractC0283bUUU.kj((i9 & iBj) + (i9 | iBj));
            s = (s & 1) + (s | 1);
        }
        String str = new String(iArr, 0, s);
        int i10 = (1211394152 | 981428431) & ((~1211394152) | (~981428431));
        int i11 = ((~(-1917528571)) & i10) | ((~i10) & (-1917528571));
        int iUU2 = Bf.UU();
        String strVU = uq.vU("[Z", (short) ((iUU2 | i11) & ((~iUU2) | (~i11))));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 1 != 0 ? cls.getField(strVU) : cls.getDeclaredField(strVU);
            field.setAccessible(true);
            field.set(this, interfaceC0250Qs);
        } catch (Throwable th) {
        }
        String strQU = LK.qU("<3\u00020'", (short) (Bf.UU() ^ (((~(-398600365)) & 398616673) | ((~398616673) & (-398600365)))), (short) (Bf.UU() ^ (((1242444253 | 454407984) & ((~1242444253) | (~454407984))) ^ (-1360788466))));
        int i12 = (148917729 | 148928228) & ((~148917729) | (~148928228));
        short sUU3 = (short) (GZ.UU() ^ (1274581190 ^ 1274597916));
        int iUU3 = GZ.UU();
        String strBU = C0368kv.BU("wk", sUU3, (short) ((iUU3 | i12) & ((~iUU3) | (~i12))));
        try {
            Class<?> cls2 = Class.forName(strQU);
            Field field2 = 1 != 0 ? cls2.getField(strBU) : cls2.getDeclaredField(strBU);
            field2.setAccessible(true);
            field2.set(this, xk);
        } catch (Throwable th2) {
        }
    }

    public static void PU(int i) {
        int i2 = C0256Tk.bU;
        int i3 = ((i2 & i) + (i2 | i)) % 8;
        for (int i4 = 0; i4 < i3; i4 = (i4 & 4) + (i4 | 4)) {
            RunnableC0471xT.KU(i);
        }
    }

    public static ArrayList bU(String str) {
        long jBU = ZK.bU();
        long j = (8530263312353376909L | (-6341874758808784504L)) & ((~8530263312353376909L) | (~(-6341874758808784504L)));
        return C0261Vw.gU(new String[]{str}, (jBU | j) & ((~jBU) | (~j)));
    }
}
