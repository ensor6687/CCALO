package qe;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: qe.Ck, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0212Ck extends ContentProvider {
    public static double UU = 0.0d;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v173, types: [int] */
    /* JADX WARN: Type inference failed for: r0v192, types: [int] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    @Override // android.content.ContentProvider
    public boolean onCreate() throws Throwable {
        int i = (257286486 | (-257273398)) & ((~257286486) | (~(-257273398)));
        int i2 = (498626770 | 1911813271) & ((~498626770) | (~1911813271));
        int i3 = ((~(-1816912561)) & i2) | ((~i2) & (-1816912561));
        int iUU = Bf.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int iUU2 = Bf.UU();
        String strXU = ServiceConnectionC0361kT.XU("POSD", s, (short) ((iUU2 | i3) & ((~iUU2) | (~i3))));
        int iUU3 = qd.UU() ^ ((311962531 | (-919530195)) & ((~311962531) | (~(-919530195))));
        int i4 = (928859672 | 1196854577) & ((~928859672) | (~1196854577));
        int i5 = ((~(-1879827316)) & i4) | ((~i4) & (-1879827316));
        short sUU = (short) (C0478xe.UU() ^ iUU3);
        int iUU4 = C0478xe.UU();
        short s2 = (short) ((iUU4 | i5) & ((~iUU4) | (~i5)));
        int[] iArr = new int[".!q3(".length()];
        Xr xr = new Xr(".!q3(");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i6 = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj((((~sUU) & i6) | ((~i6) & sUU)) + iBj);
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str = new String(iArr, 0, s3);
        int iUU5 = KK.UU();
        short sUU2 = (short) (C0478xe.UU() ^ (((~(-376998326)) & iUU5) | ((~iUU5) & (-376998326))));
        int[] iArr2 = new int[".j".length()];
        Xr xr2 = new Xr(".j");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[i7 % C0495yd.UU.length];
            short s5 = sUU2;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s5 ^ i8;
                i8 = (s5 & i8) << 1;
                s5 = i9 == true ? 1 : 0;
            }
            iArr2[i7] = abstractC0283bUUU2.kj(iBj2 - (((~s5) & s4) | ((~s4) & s5)));
            i7 = (i7 & 1) + (i7 | 1);
        }
        String str2 = new String(iArr2, 0, i7);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            field.set(null, strXU);
        } catch (Throwable th) {
        }
        int i10 = (651611367 ^ 2075250113) ^ (-1567054963);
        int iUU6 = C0478xe.UU();
        short s6 = (short) (((~i10) & iUU6) | ((~iUU6) & i10));
        int[] iArr3 = new int["kwlyunh1epnsckp)=hfk[chCd`fXRR^".length()];
        Xr xr3 = new Xr("kwlyunh1epnsckp)=hfk[chCd`fXRR^");
        short s7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s7] = abstractC0283bUUU3.kj((s6 & s7) + (s6 | s7) + abstractC0283bUUU3.bj(iHm3));
            s7 = (s7 & 1) + (s7 | 1);
        }
        try {
            Class<?> cls2 = Class.forName(new String(iArr3, 0, s7));
            int i11 = (770694364 | (-770694253)) & ((~770694364) | (~(-770694253)));
            int iUU7 = C0478xe.UU();
            short s8 = (short) ((iUU7 | i11) & ((~iUU7) | (~i11)));
            int[] iArr4 = new int["pm{Itrwgyt".length()];
            Xr xr4 = new Xr("pm{Itrwgyt");
            int i12 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int i13 = (s8 & s8) + (s8 | s8);
                iArr4[i12] = abstractC0283bUUU4.kj((i13 & i12) + (i13 | i12) + abstractC0283bUUU4.bj(iHm4));
                i12 = (i12 & 1) + (i12 | 1);
            }
            Object objInvoke = cls2.getMethod(new String(iArr4, 0, i12), new Class[0]).invoke(this, new Object[0]);
            int i14 = ((~(-440011779)) & 440027941) | ((~440027941) & (-440011779));
            int iUU8 = C0478xe.UU();
            short s9 = (short) (((~i14) & iUU8) | ((~iUU8) & i14));
            int[] iArr5 = new int["\u0015\nSk\u0013".length()];
            Xr xr5 = new Xr("\u0015\nSk\u0013");
            int i15 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr5[i15] = abstractC0283bUUU5.kj((s9 ^ i15) + abstractC0283bUUU5.bj(iHm5));
                i15++;
            }
            Class<?> cls3 = Class.forName(new String(iArr5, 0, i15));
            Class<?>[] clsArr = new Class[1];
            int i16 = (1800557471 | (-1800538324)) & ((~1800557471) | (~(-1800538324)));
            int i17 = (((~359102305) & 1003022484) | ((~1003022484) & 359102305)) ^ (-783273346);
            short sUU3 = (short) (KK.UU() ^ i16);
            short sUU4 = (short) (KK.UU() ^ i17);
            int[] iArr6 = new int["\u0005z\u000fxD\u0002u\u0002y?_qxro\u007f".length()];
            Xr xr6 = new Xr("\u0005z\u000fxD\u0002u\u0002y?_qxro\u007f");
            short s10 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj3 = abstractC0283bUUU6.bj(iHm6);
                int i18 = sUU3 + s10;
                iArr6[s10] = abstractC0283bUUU6.kj(((i18 & iBj3) + (i18 | iBj3)) - sUU4);
                int i19 = 1;
                while (i19 != 0) {
                    int i20 = s10 ^ i19;
                    i19 = (s10 & i19) << 1;
                    s10 = i20 == true ? 1 : 0;
                }
            }
            clsArr[0] = Class.forName(new String(iArr6, 0, s10));
            Object[] objArr = {objInvoke};
            int i21 = ((~156343295) & 588967103) | ((~588967103) & 156343295);
            int i22 = (i21 | (-709571625)) & ((~i21) | (~(-709571625)));
            int iUU9 = KK.UU();
            Method declaredMethod = cls3.getDeclaredMethod(C0470xS.kU("\u001b\u000f", (short) ((iUU9 | i22) & ((~iUU9) | (~i22)))), clsArr);
            try {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, objArr);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (Exception e2) {
        }
        int i23 = (769176100 | 769183980) & ((~769176100) | (~769183980));
        int i24 = ((488916629 | 603925193) & ((~488916629) | (~603925193))) ^ 1054546726;
        short sUU5 = (short) (ZK.UU() ^ i23);
        int iUU10 = ZK.UU();
        String strGU = C0388nq.GU("^Q\u0019XT", sUU5, (short) (((~i24) & iUU10) | ((~iUU10) & i24)));
        int i25 = 431873021 ^ (-431851436);
        int iUU11 = qd.UU();
        String strBU = C0470xS.bU("\ts", (short) ((iUU11 | i25) & ((~iUU11) | (~i25))));
        try {
            Class<?> cls4 = Class.forName(strGU);
            Field field2 = 0 != 0 ? cls4.getField(strBU) : cls4.getDeclaredField(strBU);
            field2.setAccessible(true);
            field2.set(null, strXU);
        } catch (Throwable th2) {
        }
        int i26 = (1264220277 | (-1264217317)) & ((~1264220277) | (~(-1264217317)));
        short sUU6 = (short) (KK.UU() ^ (1753082770 ^ (-1753066782)));
        int iUU12 = KK.UU();
        short s11 = (short) (((~i26) & iUU12) | ((~iUU12) & i26));
        int[] iArr7 = new int["T\u0007<_\u0013".length()];
        Xr xr7 = new Xr("T\u0007<_\u0013");
        short s12 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj4 = abstractC0283bUUU7.bj(iHm7);
            short s13 = C0495yd.UU[s12 % C0495yd.UU.length];
            short s14 = sUU6;
            int i27 = sUU6;
            while (i27 != 0) {
                int i28 = s14 ^ i27;
                i27 = (s14 & i27) << 1;
                s14 = i28 == true ? 1 : 0;
            }
            int i29 = s12 * s11;
            while (i29 != 0) {
                int i30 = s14 ^ i29;
                i29 = (s14 & i29) << 1;
                s14 = i30 == true ? 1 : 0;
            }
            int i31 = (s13 | s14) & ((~s13) | (~s14));
            iArr7[s12] = abstractC0283bUUU7.kj((i31 & iBj4) + (i31 | iBj4));
            s12 = (s12 & 1) + (s12 | 1);
        }
        Class<?> cls5 = Class.forName(new String(iArr7, 0, s12));
        Class<?>[] clsArr2 = new Class[0];
        Object[] objArr2 = new Object[0];
        int i32 = (1177490350 | (-1177511037)) & ((~1177490350) | (~(-1177511037)));
        int iUU13 = Bf.UU();
        short s15 = (short) ((iUU13 | i32) & ((~iUU13) | (~i32)));
        int[] iArr8 = new int["^_".length()];
        Xr xr8 = new Xr("^_");
        int i33 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            iArr8[i33] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - ((s15 | i33) & ((~s15) | (~i33))));
            i33++;
        }
        Method declaredMethod2 = cls5.getDeclaredMethod(new String(iArr8, 0, i33), clsArr2);
        try {
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(null, objArr2);
            return true;
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
