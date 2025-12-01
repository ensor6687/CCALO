package qe;

import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: qe.Qx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final /* synthetic */ class C0253Qx {
    public static Object Uwz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                InputStream inputStream = (InputStream) objArr[0];
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStream, null, options);
                return new C0399pX(options.outWidth, options.outHeight);
            case 2:
                View view = (View) objArr[0];
                int iIntValue = 0;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null && layoutParams.width != -2) {
                        iIntValue = view.getWidth();
                    }
                    if (iIntValue <= 0 && layoutParams != null) {
                        iIntValue = layoutParams.width;
                    }
                    if (iIntValue <= 0) {
                        short sUU = (short) (GZ.UU() ^ 1045);
                        int[] iArr = new int["tSf|Zketg".length()];
                        Xr xr = new Xr("tSf|Zketg");
                        int i2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i3 = sUU + sUU;
                            int i4 = i2;
                            while (i4 != 0) {
                                int i5 = i3 ^ i4;
                                i4 = (i3 & i4) << 1;
                                i3 = i5;
                            }
                            while (iBj != 0) {
                                int i6 = i3 ^ iBj;
                                iBj = (i3 & iBj) << 1;
                                i3 = i6;
                            }
                            iArr[i2] = abstractC0283bUUU.kj(i3);
                            int i7 = 1;
                            while (i7 != 0) {
                                int i8 = i2 ^ i7;
                                i7 = (i2 & i7) << 1;
                                i2 = i8;
                            }
                        }
                        iIntValue = ((Integer) C0385nX.rVz(10303, view, new String(iArr, 0, i2))).intValue();
                    }
                    if (iIntValue <= 0) {
                        iIntValue = view.getContext().getResources().getDisplayMetrics().widthPixels;
                    }
                }
                return Integer.valueOf(iIntValue);
            default:
                return null;
        }
    }

    public static byte[] kU(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        int iUU = Xe.UU();
        int i = (iUU | 430321826) & ((~iUU) | (~430321826));
        int iUU2 = Bf.UU();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C0300eb.QU("58E", (short) ((iUU2 | i) & ((~iUU2) | (~i)))));
        int iUU3 = C0333iU.UU() ^ (-953463504);
        int i2 = ((1679726294 | 1947306381) & ((~1679726294) | (~1947306381))) ^ 269449144;
        int iUU4 = GZ.UU();
        short s = (short) (((~iUU3) & iUU4) | ((~iUU4) & iUU3));
        short sUU = (short) (GZ.UU() ^ i2);
        int[] iArr = new int["69F!422\u001d=7.=\u001e8HJIMQI".length()];
        Xr xr = new Xr("69F!422\u001d=7.=\u001e8HJIMQI");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
            iArr[i3] = abstractC0283bUUU.kj(((s2 & iBj) + (s2 | iBj)) - sUU);
            i3 = (i3 & 1) + (i3 | 1);
        }
        Cipher cipher = Cipher.getInstance(new String(iArr, 0, i3));
        cipher.init(1, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }
}
