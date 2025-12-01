package qe;

import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Ib implements Printer {
    private String UU;

    public Ib() {
        int iUU = qd.UU();
        int i = (iUU | (-609650873)) & ((~iUU) | (~(-609650873)));
        int iUU2 = Bf.UU();
        String strPU = QS.PU("^Q\u00193K", (short) ((iUU2 | i) & ((~iUU2) | (~i))));
        int i2 = ((~(-556192737)) & 556173725) | ((~556173725) & (-556192737));
        int iUU3 = Xe.UU();
        String strXU = Lq.xU("M\u0005", (short) (((~i2) & iUU3) | ((~iUU3) & i2)));
        try {
            Class<?> cls = Class.forName(strPU);
            Field field = 0 != 0 ? cls.getField(strXU) : cls.getDeclaredField(strXU);
            field.setAccessible(true);
            field.set(this, null);
        } catch (Throwable th) {
        }
    }

    public static int UU(View view) {
        int iIntValue = 0;
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.height != -2) {
            iIntValue = view.getWidth();
        }
        if (iIntValue <= 0 && layoutParams != null) {
            iIntValue = layoutParams.height;
        }
        if (iIntValue <= 0) {
            int iUU = Xe.UU();
            short s = (short) ((iUU | (-18977)) & ((~iUU) | (~(-18977))));
            int iUU2 = Xe.UU();
            iIntValue = ((Integer) C0385nX.rVz(10303, view, LX.pU("llxj+-\u0017w/B", s, (short) (((~(-27240)) & iUU2) | ((~iUU2) & (-27240)))))).intValue();
        }
        return iIntValue <= 0 ? view.getContext().getResources().getDisplayMetrics().heightPixels : iIntValue;
    }

    public static byte[] bU(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        int iUU = Bf.UU();
        int i = (488607686 | (-1538486891)) & ((~488607686) | (~(-1538486891)));
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int iUU2 = C0478xe.UU();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C0470xS.UU("\u001a\u001f.", (short) ((iUU2 | i2) & ((~iUU2) | (~i2)))));
        int i3 = ((~(-1985055679)) & 1985070201) | ((~1985070201) & (-1985055679));
        int iUU3 = Xe.UU();
        int i4 = ((~430325762) & iUU3) | ((~iUU3) & 430325762);
        int iUU4 = KK.UU();
        Cipher cipher = Cipher.getInstance(ServiceConnectionC0361kT.XU("\u001b /\f!!#\u00102.'8\u001b7IMNTZT", (short) ((iUU4 | i3) & ((~iUU4) | (~i3))), (short) (KK.UU() ^ i4)));
        int iUU5 = Bf.UU();
        cipher.init(((~1185733325) & iUU5) | ((~iUU5) & 1185733325), secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }

    public String kP() {
        Object obj;
        int i = 1239689575 ^ 919911335;
        int i2 = ((~(-2133890865)) & i) | ((~i) & (-2133890865));
        int i3 = ((1625182611 | 68150376) & ((~1625182611) | (~68150376))) ^ (-1691460706);
        int iUU = qd.UU();
        short s = (short) ((iUU | i2) & ((~iUU) | (~i2)));
        int iUU2 = qd.UU();
        String strJU = TL.JU("3R]*\u0006", s, (short) (((~i3) & iUU2) | ((~iUU2) & i3)));
        int i4 = ((~652126125) & 489854602) | ((~489854602) & 652126125);
        int i5 = ((~(-1005337305)) & i4) | ((~i4) & (-1005337305));
        int iUU3 = C0478xe.UU();
        String strVU = C0520zr.VU("B\u0015", (short) ((iUU3 | i5) & ((~iUU3) | (~i5))));
        try {
            Class<?> cls = Class.forName(strJU);
            Field field = 0 != 0 ? cls.getField(strVU) : cls.getDeclaredField(strVU);
            field.setAccessible(true);
            obj = field.get(this);
        } catch (Throwable th) {
            obj = null;
        }
        return (String) obj;
    }

    @Override // android.util.Printer
    public void println(String str) {
        int i = (611375815 | 611381047) & ((~611375815) | (~611381047));
        int iUU = C0333iU.UU();
        if (str.startsWith(ServiceConnectionC0361kT.gU("SDGKBJ\u0017", (short) ((iUU | i) & ((~iUU) | (~i)))))) {
            int i2 = (2080391129 | (-2080403435)) & ((~2080391129) | (~(-2080403435)));
            int iUU2 = Xe.UU();
            short s = (short) (((~i2) & iUU2) | ((~iUU2) & i2));
            int[] iArr = new int["~q9Sk".length()];
            Xr xr = new Xr("~q9Sk");
            int i3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i4 = (s & s) + (s | s);
                int i5 = i3;
                while (i5 != 0) {
                    int i6 = i4 ^ i5;
                    i5 = (i4 & i5) << 1;
                    i4 = i6;
                }
                while (iBj != 0) {
                    int i7 = i4 ^ iBj;
                    iBj = (i4 & iBj) << 1;
                    i4 = i7;
                }
                iArr[i3] = abstractC0283bUUU.kj(i4);
                i3 = (i3 & 1) + (i3 | 1);
            }
            String str2 = new String(iArr, 0, i3);
            int iUU3 = C0333iU.UU();
            int i8 = 157347211 ^ (-833905797);
            int i9 = (iUU3 | i8) & ((~iUU3) | (~i8));
            int iUU4 = ZK.UU();
            String strQU = C0300eb.QU("OP", (short) ((iUU4 | i9) & ((~iUU4) | (~i9))));
            try {
                Class<?> cls = Class.forName(str2);
                Field field = 0 != 0 ? cls.getField(strQU) : cls.getDeclaredField(strQU);
                field.setAccessible(true);
                field.set(this, str);
            } catch (Throwable th) {
            }
        }
    }
}
