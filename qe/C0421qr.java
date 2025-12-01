package qe;

import android.app.Application;
import android.content.Context;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: qe.qr, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0421qr {
    private byte[] UU;

    public C0421qr(byte[] bArr) {
        this.UU = bArr;
    }

    public static void UU() throws Throwable {
        int i = 575011870 ^ 1927608;
        int i2 = ((~576253021) & i) | ((~i) & 576253021);
        int iUU = GZ.UU();
        Object[] objArr = new Object[0];
        int i3 = ((~(-1502783454)) & 1502786622) | ((~1502786622) & (-1502783454));
        int iUU2 = C0478xe.UU();
        Method declaredMethod = Class.forName(ServiceConnectionC0361kT.gU("\u001a\rTr\u0010", (short) ((iUU | i2) & ((~iUU) | (~i2))))).getDeclaredMethod(C0317gZ.KU("\u0001r", (short) ((iUU2 | i3) & ((~iUU2) | (~i3)))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v68, types: [int] */
    public static void bU(Context context) throws Throwable {
        int i = 835675199 ^ 656965926;
        int i2 = ((~(-384275903)) & i) | ((~i) & (-384275903));
        int iUU = C0478xe.UU();
        try {
            Class<?> cls = Class.forName(C0300eb.QU("m{r\u0002\u007fzvAw\u0005\u0005\f}\b\u000fI_\r\r\u0014\u0006\u001a\u0017z\u0017\u0007\u0017\u0018\u000e\u001c", (short) (((~i2) & iUU) | ((~iUU) & i2))));
            int i3 = (1412965065 | 1205284368) & ((~1412965065) | (~1205284368));
            int i4 = (i3 | (-334442239)) & ((~i3) | (~(-334442239)));
            int i5 = (2003350738 ^ 2145234382) ^ (-146108111);
            short sUU = (short) (Bf.UU() ^ i4);
            int iUU2 = Bf.UU();
            short s = (short) (((~i5) & iUU2) | ((~iUU2) & i5));
            int[] iArr = new int["KHV\"POJF?<NBGE\u0019DBG7ID".length()];
            Xr xr = new Xr("KHV\"POJF?<NBGE\u0019DBG7ID");
            int i6 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = sUU;
                int i7 = i6;
                while (i7 != 0) {
                    int i8 = s2 ^ i7;
                    i7 = (s2 & i7) << 1;
                    s2 = i8 == true ? 1 : 0;
                }
                while (iBj != 0) {
                    int i9 = s2 ^ iBj;
                    iBj = (s2 & iBj) << 1;
                    s2 = i9 == true ? 1 : 0;
                }
                iArr[i6] = abstractC0283bUUU.kj(s2 - s);
                i6++;
            }
            Application application = (Application) cls.getMethod(new String(iArr, 0, i6), new Class[0]).invoke(context, new Object[0]);
            Wd wd = new Wd();
            int i10 = 144923125 ^ (-144932021);
            int iUU3 = Bf.UU();
            short s3 = (short) ((iUU3 | i10) & ((~iUU3) | (~i10)));
            int[] iArr2 = new int["7E<KID@\u000b?OP\u000f#STQOJI]SZZ".length()];
            Xr xr2 = new Xr("7E<KID@\u000b?OP\u000f#STQOJI]SZZ");
            int i11 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i12 = s3 + s3;
                int i13 = (i12 & s3) + (i12 | s3);
                int i14 = i11;
                while (i14 != 0) {
                    int i15 = i13 ^ i14;
                    i14 = (i13 & i14) << 1;
                    i13 = i15;
                }
                iArr2[i11] = abstractC0283bUUU2.kj(iBj2 - i13);
                i11 = (i11 & 1) + (i11 | 1);
            }
            Class<?> cls2 = Class.forName(new String(iArr2, 0, i11));
            Class<?>[] clsArr = new Class[1];
            int i16 = ((~(-1117557419)) & 1117555907) | ((~1117555907) & (-1117557419));
            short sUU2 = (short) (Xe.UU() ^ (1967780645 ^ (-1967755700)));
            short sUU3 = (short) (Xe.UU() ^ i16);
            int[] iArr3 = new int["Zf[hd]W R`_\u001c.\\[VRKHZNSQ\u0006\"CSGSEOS%A=;8M6>6\u00130:9.,-4;".length()];
            Xr xr3 = new Xr("Zf[hd]W R`_\u001c.\\[VRKHZNSQ\u0006\"CSGSEOS%A=;8M6>6\u00130:9.,-4;");
            short s4 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = sUU2 + s4 + abstractC0283bUUU3.bj(iHm3);
                iArr3[s4] = abstractC0283bUUU3.kj((iBj3 & sUU3) + (iBj3 | sUU3));
                s4 = (s4 & 1) + (s4 | 1);
            }
            clsArr[0] = Class.forName(new String(iArr3, 0, s4));
            Object[] objArr = {wd};
            int i17 = 1435272802 ^ (-1435277984);
            int iUU4 = C0478xe.UU();
            short s5 = (short) ((iUU4 | i17) & ((~iUU4) | (~i17)));
            int[] iArr4 = new int["\u0014\b\u000b\u000e\u0019\u001b\r\u001bj\u000e \u0016$\u0018$*}\u001c\u001a\u001a\u00190\u001b%\u001f}\u001d)*!!$-6".length()];
            Xr xr4 = new Xr("\u0014\b\u000b\u000e\u0019\u001b\r\u001bj\u000e \u0016$\u0018$*}\u001c\u001a\u001a\u00190\u001b%\u001f}\u001d)*!!$-6");
            short s6 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                short s7 = s5;
                int i18 = s5;
                while (i18 != 0) {
                    int i19 = s7 ^ i18;
                    i18 = (s7 & i18) << 1;
                    s7 = i19 == true ? 1 : 0;
                }
                iArr4[s6] = abstractC0283bUUU4.kj(iBj4 - ((s7 & s6) + (s7 | s6)));
                int i20 = 1;
                while (i20 != 0) {
                    int i21 = s6 ^ i20;
                    i20 = (s6 & i20) << 1;
                    s6 = i21 == true ? 1 : 0;
                }
            }
            Method method = cls2.getMethod(new String(iArr4, 0, s6), clsArr);
            try {
                method.setAccessible(true);
                method.invoke(application, objArr);
                C0244Ow.kU(application);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (Exception e2) {
        }
    }

    public String vbU(int i) throws IOException {
        if (i >= this.UU.length) {
            return null;
        }
        int length = this.UU.length;
        int i2 = i + 1;
        while (true) {
            if (i2 >= this.UU.length) {
                break;
            }
            if (this.UU[i2] == 0) {
                length = i2;
                break;
            }
            int i3 = 1;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
        }
        return new String(Arrays.copyOfRange(this.UU, i, length));
    }
}
