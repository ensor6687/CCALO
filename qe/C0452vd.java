package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

/* renamed from: qe.vd, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0452vd {
    private static final byte[] UU;

    static {
        int i = ((~1957732161) & 1500234316) | ((~1500234316) & 1957732161);
        int i2 = (i | (-769333471)) & ((~i) | (~(-769333471)));
        int i3 = ((~1326922809) & 1108800335) | ((~1108800335) & 1326922809);
        int i4 = ((~(-218220138)) & i3) | ((~i3) & (-218220138));
        int iUU = Xe.UU();
        short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
        int iUU2 = Xe.UU();
        short s2 = (short) (((~i4) & iUU2) | ((~iUU2) & i4));
        int[] iArr = new int["Y[]_acegik\u0015\u0017\u0019\u001b\u001d\u001f".length()];
        Xr xr = new Xr("Y[]_acegik\u0015\u0017\u0019\u001b\u001d\u001f");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + s3)) - s2);
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
        }
        UU = new String(iArr, 0, s3).getBytes(StandardCharsets.UTF_8);
    }

    private static int UU(char c) {
        int iUU = C0478xe.UU();
        if ((((~239396599) & iUU) | ((~iUU) & 239396599)) <= c && c <= ((((~1374594411) & 1876815837) | ((~1876815837) & 1374594411)) ^ 1043548815)) {
            return (c & 65488) + (c | 65488);
        }
        int iUU2 = ZK.UU();
        int i = (764547827 | 1340283487) & ((~764547827) | (~1340283487));
        if ((((~i) & iUU2) | ((~iUU2) & i)) <= c) {
            int iUU3 = GZ.UU();
            if (c <= ((iUU3 | 768039469) & ((~iUU3) | (~768039469)))) {
                int i2 = -65;
                while (i2 != 0) {
                    int i3 = c ^ i2;
                    i2 = (c & i2) << 1;
                    c = i3 == true ? 1 : 0;
                }
                return c + '\n';
            }
        }
        int i4 = (864048926 | 431064245) & ((~864048926) | (~431064245));
        if (((i4 | 707908554) & ((~i4) | (~707908554))) <= c) {
            int iUU4 = qd.UU();
            int i5 = 1046331370 ^ 436953201;
            if (c <= (((~i5) & iUU4) | ((~iUU4) & i5))) {
                int i6 = c - 'a';
                int i7 = 10;
                while (i7 != 0) {
                    int i8 = i6 ^ i7;
                    i7 = (i6 & i7) << 1;
                    i6 = i8;
                }
                return i6;
            }
        }
        return (1496441282 | (-1496441283)) & ((~1496441282) | (~(-1496441283)));
    }

    public static byte[] gU(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        int i = 0;
        while (i < bArr.length) {
            int i2 = bArr[i] & 255;
            bArr2[i * 2] = UU[i2 >>> 4];
            int i3 = i * 2;
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            bArr2[i3] = UU[i2 & 15];
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i ^ i6;
                i6 = (i & i6) << 1;
                i = i7;
            }
        }
        return bArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v81, types: [int] */
    public static byte[] kU(String str) throws Throwable {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            char cCharAt = str.charAt(i);
            int i2 = (924389039 | (-924395925)) & ((~924389039) | (~(-924395925)));
            int i3 = (814868944 | (-814865888)) & ((~814868944) | (~(-814865888)));
            int iUU = qd.UU();
            short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
            int iUU2 = qd.UU();
            Class<?> cls = Class.forName(LX.pU("9.>c\u000b", s, (short) ((iUU2 | i3) & ((~iUU2) | (~i3)))));
            Class<?>[] clsArr = {Character.TYPE};
            Object[] objArr = {Character.valueOf(cCharAt)};
            int i4 = (447752499 | 184240188) & ((~447752499) | (~184240188));
            int i5 = (i4 | 273365119) & ((~i4) | (~273365119));
            int iUU3 = C0333iU.UU();
            short s2 = (short) ((iUU3 | i5) & ((~iUU3) | (~i5)));
            int[] iArr = new int["PQ".length()];
            Xr xr = new Xr("PQ");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s2 + s3));
                s3 = (s3 & 1) + (s3 | 1);
            }
            Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, s3), clsArr);
            try {
                declaredMethod.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod.invoke(null, objArr)).intValue();
                char cCharAt2 = str.charAt(1 + i);
                int i6 = (369395276 ^ 115580582) ^ (-283606582);
                int i7 = ((~1471538493) & 536703108) | ((~536703108) & 1471538493);
                int i8 = ((~(-1212730217)) & i7) | ((~i7) & (-1212730217));
                int iUU4 = C0478xe.UU();
                short s4 = (short) (((~i6) & iUU4) | ((~iUU4) & i6));
                int iUU5 = C0478xe.UU();
                short s5 = (short) (((~i8) & iUU5) | ((~iUU5) & i8));
                int[] iArr2 = new int["`U\u001fhW".length()];
                Xr xr2 = new Xr("`U\u001fhW");
                int i9 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    short s6 = s4;
                    int i10 = i9;
                    while (i10 != 0) {
                        int i11 = s6 ^ i10;
                        i10 = (s6 & i10) << 1;
                        s6 = i11 == true ? 1 : 0;
                    }
                    iArr2[i9] = abstractC0283bUUU2.kj((iBj - s6) + s5);
                    int i12 = 1;
                    while (i12 != 0) {
                        int i13 = i9 ^ i12;
                        i12 = (i9 & i12) << 1;
                        i9 = i13;
                    }
                }
                Class<?> cls2 = Class.forName(new String(iArr2, 0, i9));
                Class<?>[] clsArr2 = {Character.TYPE};
                Object[] objArr2 = {Character.valueOf(cCharAt2)};
                int i14 = (((~816577985) & 1803456037) | ((~1803456037) & 816577985)) ^ (-1540710358);
                int i15 = 117277924 ^ 386497890;
                int i16 = ((~(-301259122)) & i15) | ((~i15) & (-301259122));
                short sUU = (short) (Bf.UU() ^ i14);
                int iUU6 = Bf.UU();
                Method declaredMethod2 = cls2.getDeclaredMethod(TL.JU("Bu", sUU, (short) ((iUU6 | i16) & ((~iUU6) | (~i16)))), clsArr2);
                try {
                    declaredMethod2.setAccessible(true);
                    int iIntValue2 = ((Integer) declaredMethod2.invoke(null, objArr2)).intValue();
                    int i17 = i / 2;
                    int i18 = iIntValue * 16;
                    while (iIntValue2 != 0) {
                        int i19 = i18 ^ iIntValue2;
                        iIntValue2 = (i18 & iIntValue2) << 1;
                        i18 = i19;
                    }
                    bArr[i17] = (byte) i18;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
        return bArr;
    }
}
