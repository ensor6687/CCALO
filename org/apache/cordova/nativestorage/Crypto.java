package org.apache.cordova.nativestorage;

import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LX;
import qe.Lq;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Crypto {
    private static final String CIPHER_ALGORITHM;
    private static String DELIMITER = "";
    private static int ITERATION_COUNT = 10000;
    private static int KEY_LENGTH = 256;
    public static final String PBKDF2_DERIVATION_ALGORITHM;
    private static final int PKCS5_SALT_LENGTH = 8;
    public static final String TAG;
    public static SecureRandom random = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    static {
        String str = DELIMITER;
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-19807)) & ((~iUU) | (~(-19807))));
        short sUU = (short) (Xe.UU() ^ (-32442));
        int[] iArr = new int["3Nmk\r".length()];
        Xr xr = new Xr("3Nmk\r");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s2 * sUU;
            iArr[s2] = abstractC0283bUUU.kj(iBj - (((~s) & i) | ((~i) & s)));
            s2 = (s2 & 1) + (s2 | 1);
        }
        DELIMITER = new String(iArr, 0, s2);
        int iUU2 = Xe.UU();
        short s3 = (short) (((~(-2071)) & iUU2) | ((~iUU2) & (-2071)));
        int iUU3 = Xe.UU();
        TAG = C0368kv.BU("}.6.3/", s3, (short) ((iUU3 | (-26383)) & ((~iUU3) | (~(-26383)))));
        int iUU4 = qd.UU();
        PBKDF2_DERIVATION_ALGORITHM = QS.PU(":+3+,\u0017;LVI(L?@/#\u001b\n", (short) (((~(-28730)) & iUU4) | ((~iUU4) & (-28730))));
        int iUU5 = ZK.UU();
        CIPHER_ALGORITHM = Lq.xU("\u0016`>|*e|+zTH<Hs~f\u0003gGj", (short) ((iUU5 | 24261) & ((~iUU5) | (~24261))));
        random = new SecureRandom();
    }

    public static String decrypt(byte[] bArr, SecretKey secretKey, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        int iUU = C0478xe.UU();
        short s = (short) (((~(-17559)) & iUU) | ((~iUU) & (-17559)));
        int iUU2 = C0478xe.UU();
        Cipher cipher = Cipher.getInstance(LX.pU(",3L\u0015W5lJw8a?\"L>KE\u001f:\r", s, (short) (((~(-9962)) & iUU2) | ((~iUU2) & (-9962)))));
        cipher.init(2, secretKey, new IvParameterSpec(bArr2));
        String str = TAG;
        int iUU3 = Bf.UU();
        String str2 = C0470xS.UU("<ckdbp\u001fIW<#", (short) (((~(-4286)) & iUU3) | ((~iUU3) & (-4286)))) + toHex(cipher.getIV());
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        int iUU4 = KK.UU();
        return new String(bArrDoFinal, ServiceConnectionC0361kT.XU("aaT<H", (short) ((iUU4 | (-17940)) & ((~iUU4) | (~(-17940)))), (short) (KK.UU() ^ (-6197))));
    }

    public static String decryptPbkdf2(String str, String str2) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        String[] strArrSplit = str.split(DELIMITER);
        if (strArrSplit.length != 3) {
            short sUU = (short) (qd.UU() ^ (-5846));
            int[] iArr = new int[">biS]YS\u000eRZNcY\\LJ\u0005XHZU\u007fEMOI<N".length()];
            Xr xr = new Xr(">biS]YS\u000eRZNcY\\LJ\u0005XHZU\u007fEMOI<N");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = sUU + sUU;
                int i3 = i;
                while (i3 != 0) {
                    int i4 = i2 ^ i3;
                    i3 = (i2 & i3) << 1;
                    i2 = i4;
                }
                iArr[i] = abstractC0283bUUU.kj(i2 + iBj);
                i++;
            }
            throw new IllegalArgumentException(new String(iArr, 0, i));
        }
        byte[] bArrFromBase64 = fromBase64(strArrSplit[0]);
        byte[] bArrFromBase642 = fromBase64(strArrSplit[1]);
        byte[] bArrFromBase643 = fromBase64(strArrSplit[2]);
        SecretKey secretKeyDeriveKeyPbkdf2 = deriveKeyPbkdf2(bArrFromBase64, str2);
        short sUU2 = (short) (ZK.UU() ^ 21211);
        int iUU = ZK.UU();
        Cipher cipher = Cipher.getInstance(TL.JU("U13jr>3z\u0010wbN$\u000b\u0011ocUN&", sUU2, (short) (((~28693) & iUU) | ((~iUU) & 28693))));
        cipher.init(2, secretKeyDeriveKeyPbkdf2, new IvParameterSpec(bArrFromBase642));
        String str3 = TAG;
        String str4 = C0520zr.VU("T,/\u0002\rD g1sa", (short) (KK.UU() ^ (-25738))) + toHex(cipher.getIV());
        byte[] bArrDoFinal = cipher.doFinal(bArrFromBase643);
        int iUU2 = C0478xe.UU();
        short s = (short) (((~(-30678)) & iUU2) | ((~iUU2) & (-30678)));
        int[] iArr2 = new int["\t\u0007w]g".length()];
        Xr xr2 = new Xr("\t\u0007w]g");
        int i5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i6 = s + i5;
            while (iBj2 != 0) {
                int i7 = i6 ^ iBj2;
                iBj2 = (i6 & iBj2) << 1;
                i6 = i7;
            }
            iArr2[i5] = abstractC0283bUUU2.kj(i6);
            i5++;
        }
        return new String(bArrDoFinal, new String(iArr2, 0, i5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [int] */
    public static SecretKey deriveKeyPbkdf2(byte[] bArr, String str) throws InvalidKeySpecException, NoSuchAlgorithmException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PBEKeySpec pBEKeySpec = new PBEKeySpec(str.toCharArray(), bArr, ITERATION_COUNT, KEY_LENGTH);
        short sUU = (short) (C0478xe.UU() ^ (-14774));
        int[] iArr = new int["\u0002tzt{h\u000b\u001e.#\u007f&\u001f\"\u000f\u0005bS".length()];
        Xr xr = new Xr("\u0002tzt{h\u000b\u001e.#\u007f&\u001f\"\u000f\u0005bS");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = sUU ^ s;
            while (iBj != 0) {
                int i2 = i ^ iBj;
                iBj = (i & iBj) << 1;
                i = i2;
            }
            iArr[s] = abstractC0283bUUU.kj(i);
            s = (s & 1) + (s | 1);
        }
        byte[] encoded = SecretKeyFactory.getInstance(new String(iArr, 0, s)).generateSecret(pBEKeySpec).getEncoded();
        String str2 = TAG;
        String str3 = C0290cX.uU("vo\u0003(i\u007fyiv<!", (short) (GZ.UU() ^ 27527), (short) (GZ.UU() ^ 17218)) + toHex(encoded);
        int iUU = Bf.UU();
        SecretKeySpec secretKeySpec = new SecretKeySpec(encoded, C0470xS.kU("uz\n", (short) ((iUU | (-14492)) & ((~iUU) | (~(-14492))))));
        Object[] objArr = {Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)};
        int iUU2 = qd.UU();
        short s2 = (short) (((~(-6800)) & iUU2) | ((~iUU2) & (-6800)));
        int iUU3 = qd.UU();
        String.format(C0388nq.GU("\u000e~\u0007~\u007fjW\"\u001b.S\u0017\u0017#\u0019%\u000f!\u0015\u001a\u0018H\u001c\u0016\u0015\u0010CG\u0006@z\f\u0011yI", s2, (short) (((~(-26542)) & iUU3) | ((~iUU3) & (-26542)))), objArr);
        return secretKeySpec;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v84, types: [int] */
    public static String encrypt(String str, String str2) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        byte[] bArr = new byte[8];
        random.nextBytes(bArr);
        SecretKey secretKeyDeriveKeyPbkdf2 = deriveKeyPbkdf2(bArr, str2);
        short sUU = (short) (C0333iU.UU() ^ 24367);
        int[] iArr = new int["mr\u0002^ssub\u0005\u0001y\u000bm\n\u001c !'-'".length()];
        Xr xr = new Xr("mr\u0002^ssub\u0005\u0001y\u000bm\n\u001c !'-'");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU);
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - i2);
            i = (i & 1) + (i | 1);
        }
        Cipher cipher = Cipher.getInstance(new String(iArr, 0, i));
        byte[] bArr2 = new byte[cipher.getBlockSize()];
        random.nextBytes(bArr2);
        String str3 = TAG;
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-22929)) & ((~iUU) | (~(-22929))));
        int iUU2 = C0478xe.UU();
        short s2 = (short) ((iUU2 | (-3228)) & ((~iUU2) | (~(-3228))));
        int[] iArr2 = new int["t\u0004hW".length()];
        Xr xr2 = new Xr("t\u0004hW");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            short s5 = s;
            int i5 = s;
            while (i5 != 0) {
                int i6 = s5 ^ i5;
                i5 = (s5 & i5) << 1;
                s5 = i6 == true ? 1 : 0;
            }
            int i7 = s3 * s2;
            while (i7 != 0) {
                int i8 = s5 ^ i7;
                i7 = (s5 & i7) << 1;
                s5 = i8 == true ? 1 : 0;
            }
            int i9 = (s4 | s5) & ((~s4) | (~s5));
            iArr2[s3] = abstractC0283bUUU2.kj((i9 & iBj2) + (i9 | iBj2));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str4 = new String(iArr2, 0, s3) + toHex(bArr2);
        cipher.init(1, secretKeyDeriveKeyPbkdf2, new IvParameterSpec(bArr2));
        short sUU2 = (short) (Xe.UU() ^ (-21540));
        int[] iArr3 = new int["\u0005*4+#/_\b\u0010r[".length()];
        Xr xr3 = new Xr("\u0005*4+#/_\b\u0010r[");
        int i10 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i10] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (((~i10) & sUU2) | ((~sUU2) & i10)));
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i10 ^ i11;
                i11 = (i10 & i11) << 1;
                i10 = i12;
            }
        }
        String str5 = new String(iArr3, 0, i10) + (cipher.getIV() == null ? null : toHex(cipher.getIV()));
        short sUU3 = (short) (GZ.UU() ^ 2414);
        int iUU3 = GZ.UU();
        short s6 = (short) (((~27890) & iUU3) | ((~iUU3) & 27890));
        int[] iArr4 = new int["\u0002=z`.".length()];
        Xr xr4 = new Xr("\u0002=z`.");
        int i13 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[i13] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((i13 * s6) ^ sUU3));
            i13++;
        }
        byte[] bArrDoFinal = cipher.doFinal(str.getBytes(new String(iArr4, 0, i13)));
        if (bArr == null) {
            Object[] objArr = {toBase64(bArr2), DELIMITER, toBase64(bArrDoFinal)};
            int iUU4 = ZK.UU();
            return String.format(QS.PU("Z(X&V$", (short) (((~8605) & iUU4) | ((~iUU4) & 8605))), objArr);
        }
        Object[] objArr2 = {toBase64(bArr), DELIMITER, toBase64(bArr2), DELIMITER, toBase64(bArrDoFinal)};
        short sUU4 = (short) (C0478xe.UU() ^ (-20185));
        int iUU5 = C0478xe.UU();
        short s7 = (short) ((iUU5 | (-16753)) & ((~iUU5) | (~(-16753))));
        int[] iArr5 = new int["0\u007f2\u00024\u00046\u00068\b".length()];
        Xr xr5 = new Xr("0\u007f2\u00024\u00046\u00068\b");
        int i14 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            short s8 = sUU4;
            int i15 = i14;
            while (i15 != 0) {
                int i16 = s8 ^ i15;
                i15 = (s8 & i15) << 1;
                s8 = i16 == true ? 1 : 0;
            }
            iArr5[i14] = abstractC0283bUUU5.kj((iBj3 - s8) - s7);
            i14++;
        }
        return String.format(new String(iArr5, 0, i14), objArr2);
    }

    public static byte[] fromBase64(String str) {
        return Base64.decode(str, 2);
    }

    public static byte[] generateIv(int i) {
        byte[] bArr = new byte[i];
        random.nextBytes(bArr);
        return bArr;
    }

    public static byte[] generateSalt() {
        byte[] bArr = new byte[8];
        random.nextBytes(bArr);
        return bArr;
    }

    public static String toBase64(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public static String toHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            sb.append(String.format(Lq.xU("kFJ\u0018", (short) (Xe.UU() ^ (-5446))), Byte.valueOf(bArr[i])));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        return sb.toString();
    }
}
