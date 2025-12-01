package qe;

import java.lang.reflect.Field;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: qe.zN, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0507zN extends ThreadLocal<DateFormat> {
    C0507zN() {
    }

    public static Field UU(Object obj, String str) throws NoSuchFieldException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = 1799100587 ^ 1351638600;
        short sUU = (short) (qd.UU() ^ ((i | (-1001157194)) & ((~i) | (~(-1001157194)))));
        int[] iArr = new int["t\u0017\u0012\u0018\u000fI".length()];
        Xr xr = new Xr("t\u0017\u0012\u0018\u000fI");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & s) + (sUU | s);
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[s] = abstractC0283bUUU.kj(i2);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s ^ i4;
                i4 = (s & i4) << 1;
                s = i5 == true ? 1 : 0;
            }
        }
        throw new NoSuchFieldException(sb.append(new String(iArr, 0, s)).append(str).append(C0317gZ.KU("3\u0001\u0001\u0005/t|\u0002yn)qu&", (short) (C0478xe.UU() ^ (((550056378 | 549095974) & ((~550056378) | (~549095974))) ^ (-7587408))))).append(obj.getClass()).toString());
    }

    private Object zxz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C0300eb.QU("@?>$\u0017ZY\u0014@?>\u0010hgfe\u000b21\"TS\u001fWV\u0002\b',2\u0004", (short) (Bf.UU() ^ (-5905))), Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(C0269Yv.bU);
                return simpleDateFormat;
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.text.DateFormat] */
    @Override // java.lang.ThreadLocal
    protected /* bridge */ /* synthetic */ DateFormat initialValue() {
        return zxz(211153, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return zxz(i, objArr);
    }
}
