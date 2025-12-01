package qe;

import android.os.Build;
import java.lang.reflect.Field;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class dnz {
    public static double UU = 0.0d;

    public static void UU() {
        int i = Build.VERSION.SDK_INT;
        int iUU = C0478xe.UU();
        if (i >= (((~239396570) & iUU) | ((~iUU) & 239396570))) {
            boolean zBU = C0378lv.bU();
            int iUU2 = qd.UU();
            int i2 = (1820016191 | 1210963767) & ((~1820016191) | (~1210963767));
            int i3 = ((~i2) & iUU2) | ((~iUU2) & i2);
            int i4 = ((~2071743096) & 2071740117) | ((~2071740117) & 2071743096);
            short sUU = (short) (GZ.UU() ^ i3);
            int iUU3 = GZ.UU();
            String strXU = ServiceConnectionC0361kT.XU("F;\u0005\u001e$", sUU, (short) ((iUU3 | i4) & ((~iUU3) | (~i4))));
            int iUU4 = C0333iU.UU();
            int i5 = 1433062754 ^ (-1841190291);
            String strJU = TL.JU("\u0016r", (short) (ZK.UU() ^ ((iUU4 | i5) & ((~iUU4) | (~i5)))), (short) (ZK.UU() ^ (GZ.UU() ^ (1239171287 ^ 1679518462))));
            Boolean boolValueOf = Boolean.valueOf(zBU);
            try {
                Class<?> cls = Class.forName(strXU);
                Field field = 0 != 0 ? cls.getField(strJU) : cls.getDeclaredField(strJU);
                field.setAccessible(true);
                field.set(null, boolValueOf);
            } catch (Throwable th) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [int] */
    public static Object hRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                Map map = (Map) objArr[0];
                if (map == null) {
                    int iUU = qd.UU();
                    throw new IllegalArgumentException(C0300eb.QU("H|ukbtff+yn~'\u007fr~[\u0014][PTVd\u001bj^k\\k\u0019[\u0012\tE\u001d\u0001\r\u0017\b\u001f", (short) ((iUU | (-10474)) & ((~iUU) | (~(-10474))))));
                }
                String[] strArr = new String[map.size() * 2];
                int i2 = 0;
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getKey() == null || entry.getValue() == null) {
                        int iUU2 = Bf.UU();
                        throw new IllegalArgumentException(C0317gZ.KU("[wrtt\u0001\u0001,nkwvvz%fh\"oukj", (short) ((iUU2 | (-8856)) & ((~iUU2) | (~(-8856))))));
                    }
                    String strTrim = ((String) entry.getKey()).trim();
                    String strTrim2 = ((String) entry.getValue()).trim();
                    if (strTrim.length() == 0 || strTrim.indexOf(0) != -1 || strTrim2.indexOf(0) != -1) {
                        short sUU = (short) (Xe.UU() ^ (-8198));
                        int[] iArr = new int["\\'P{,Ce\u001fD4m\u001cECB*];Y".length()];
                        Xr xr = new Xr("\\'P{,Ce\u001fD4m\u001cECB*];Y");
                        short s = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s % C0495yd.UU.length] ^ (sUU + s)));
                            s = (s & 1) + (s | 1);
                        }
                        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s)).append(strTrim);
                        int iUU3 = KK.UU();
                        short s2 = (short) (((~(-9075)) & iUU3) | ((~iUU3) & (-9075)));
                        int[] iArr2 = new int["U:".length()];
                        Xr xr2 = new Xr("U:");
                        int i3 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            short s3 = s2;
                            int i4 = i3;
                            while (i4 != 0) {
                                int i5 = s3 ^ i4;
                                i4 = (s3 & i4) << 1;
                                s3 = i5 == true ? 1 : 0;
                            }
                            iArr2[i3] = abstractC0283bUUU2.kj((s3 & iBj) + (s3 | iBj));
                            int i6 = 1;
                            while (i6 != 0) {
                                int i7 = i3 ^ i6;
                                i6 = (i3 & i6) << 1;
                                i3 = i7;
                            }
                        }
                        throw new IllegalArgumentException(sbAppend.append(new String(iArr2, 0, i3)).append(strTrim2).toString());
                    }
                    strArr[i2] = strTrim;
                    int i8 = 1;
                    int i9 = i2;
                    while (i8 != 0) {
                        int i10 = i9 ^ i8;
                        i8 = (i9 & i8) << 1;
                        i9 = i10;
                    }
                    strArr[i9] = strTrim2;
                    i2 += 2;
                }
                return new ZP(strArr);
            default:
                return null;
        }
    }
}
