package qe;

import android.content.Context;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Iterator;

/* renamed from: qe.Kp, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0233Kp {
    public static String[] UU = null;

    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Throwable] */
    static {
        int i = ((~(-2002856229)) & 2002861343) | ((~2002861343) & (-2002856229));
        int i2 = ((~1020961175) & 1698563733) | ((~1698563733) & 1020961175);
        int i3 = (i2 | (-1508165349)) & ((~i2) | (~(-1508165349)));
        short sUU = (short) (C0478xe.UU() ^ i);
        int iUU = C0478xe.UU();
        Object[] objArr = new Object[0];
        int iUU2 = ZK.UU();
        int i4 = (1594511191 | (-1031475060)) & ((~1594511191) | (~(-1031475060)));
        int i5 = ((~i4) & iUU2) | ((~iUU2) & i4);
        int iUU3 = Bf.UU();
        Method declaredMethod = Class.forName(ServiceConnectionC0361kT.XU("=2{\u001a@", sUU, (short) (((~i3) & iUU) | ((~iUU) & i3)))).getDeclaredMethod(TL.JU("\u0013<\u001d", (short) (((~i5) & iUU3) | ((~iUU3) & i5)), (short) (Bf.UU() ^ ((1799979722 ^ 1471199254) ^ (-1022961153)))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            String[] strArr = (String[]) declaredMethod.invoke(null, objArr);
            int i6 = (523851421 | (-523829897)) & ((~523851421) | (~(-523829897)));
            int iUU4 = KK.UU();
            String strVU = C0520zr.VU("\u0007S*_\u001d", (short) ((iUU4 | i6) & ((~iUU4) | (~i6))));
            int i7 = ((~1269463226) & 1269464248) | ((~1269464248) & 1269463226);
            int iUU5 = C0333iU.UU();
            short s = (short) (((~i7) & iUU5) | ((~iUU5) & i7));
            int[] iArr = new int["~}".length()];
            Xr xr = new Xr("~}");
            int i8 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i9 = i8;
                while (i9 != 0) {
                    int i10 = s2 ^ i9;
                    i9 = (s2 & i9) << 1;
                    s2 = i10 == true ? 1 : 0;
                }
                while (iBj != 0) {
                    int i11 = s2 ^ iBj;
                    iBj = (s2 & iBj) << 1;
                    s2 = i11 == true ? 1 : 0;
                }
                iArr[i8] = abstractC0283bUUU.kj(s2);
                i8 = (i8 & 1) + (i8 | 1);
            }
            String str = new String(iArr, 0, i8);
            try {
                Class<?> cls = Class.forName(strVU);
                Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
                field.setAccessible(true);
                field.set(null, strArr);
            } catch (Throwable th) {
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public static void KU() throws Exception {
        if (AsyncTaskC0272Zk.JU(JZ.bU) && C0407qL.jU(0)) {
            C0261Vw.VU(1);
            C0261Vw.VU(1);
            String str = C0413qZ.bU;
            int i = 1253309363 ^ (-1253292673);
            short sUU = (short) (Xe.UU() ^ (((~(-1887465088)) & 1887452058) | ((~1887452058) & (-1887465088))));
            int iUU = Xe.UU();
            short s = (short) ((iUU | i) & ((~iUU) | (~i)));
            int[] iArr = new int["tHah}\u0007\u0010y".length()];
            Xr xr = new Xr("tHah}\u0007\u0010y");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i3 = (sUU & sUU) + (sUU | sUU);
                int i4 = i2 * s;
                int i5 = C0495yd.UU[i2 % C0495yd.UU.length] ^ ((i3 & i4) + (i3 | i4));
                while (iBj != 0) {
                    int i6 = i5 ^ iBj;
                    iBj = (i5 & iBj) << 1;
                    i5 = i6;
                }
                iArr[i2] = abstractC0283bUUU.kj(i5);
                i2++;
            }
            C0261Vw.VU(str.compareTo(new String(iArr, 0, i2)));
        }
        Zd.gU();
        String str2 = C0365ke.bU;
        if (str2.isEmpty()) {
            int i7 = (156487038 | 1194987786) & ((~156487038) | (~1194987786));
            int i8 = ((~(-1315544593)) & i7) | ((~i7) & (-1315544593));
            int iUU2 = C0478xe.UU();
            short s2 = (short) (((~i8) & iUU2) | ((~iUU2) & i8));
            int[] iArr2 = new int["\u0004\u0006{\u0006Vz~x".length()];
            Xr xr2 = new Xr("\u0004\u0006{\u0006Vz~x");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s2 ^ s3));
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = s3 ^ i9;
                    i9 = (s3 & i9) << 1;
                    s3 = i10 == true ? 1 : 0;
                }
            }
            String str3 = new String(iArr2, 0, s3);
            int iUU3 = Bf.UU();
            int i11 = (721511014 | (-1840088097)) & ((~721511014) | (~(-1840088097)));
            int i12 = (iUU3 | i11) & ((~iUU3) | (~i11));
            int iUU4 = C0478xe.UU();
            str2.replaceAll(str3, LK.qU("MFzo\u0013e:.TR", (short) (Xe.UU() ^ i12), (short) (Xe.UU() ^ ((iUU4 | (-239389562)) & ((~iUU4) | (~(-239389562)))))));
            C0351jk.XU(str2);
        }
        gU();
    }

    public static boolean QU(Tg tg) throws Throwable {
        Object obj;
        int i = ((1439684514 | 195866640) & ((~1439684514) | (~195866640))) ^ 1583564070;
        int iUU = C0333iU.UU();
        Object[] objArr = new Object[0];
        int i2 = 685535126 ^ 685525495;
        int iUU2 = GZ.UU();
        Method declaredMethod = Class.forName(C0520zr.VU("\u0015C{l\b", (short) ((iUU | i) & ((~iUU) | (~i))))).getDeclaredMethod(ServiceConnectionC0361kT.gU("QP", (short) ((iUU2 | i2) & ((~iUU2) | (~i2)))), new Class[0]);
        try {
            declaredMethod.setAccessible(true);
            Context context = (Context) declaredMethod.invoke(null, objArr);
            int i3 = ((~77387501) & 77376619) | ((~77376619) & 77387501);
            int iUU3 = ZK.UU();
            short s = (short) ((iUU3 | i3) & ((~iUU3) | (~i3)));
            int[] iArr = new int[">J?LHA;\u00048CAF6>C{\u0010;9>.@;".length()];
            Xr xr = new Xr(">J?LHA;\u00048CAF6>C{\u0010;9>.@;");
            int i4 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i5 = s + s + i4;
                iArr[i4] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                i4 = (i4 & 1) + (i4 | 1);
            }
            Object[] objArr2 = new Object[0];
            Method method = Class.forName(new String(iArr, 0, i4)).getMethod(C0300eb.QU("jiuRhkpgrq[o\u0003\u007f\u0003\u0001VYASk`", (short) (qd.UU() ^ (((2126665741 | 679077326) & ((~2126665741) | (~679077326))) ^ (-1455135277)))), new Class[0]);
            try {
                method.setAccessible(true);
                Iterator it2 = LW.bU((String) method.invoke(context, objArr2)).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        return false;
                    }
                    try {
                        String strKU = kU(((X509Certificate) it2.next()).getEncoded());
                        tg.Zx(strKU);
                        int i6 = (1334739209 | 1334750416) & ((~1334739209) | (~1334750416));
                        int i7 = 2043818661 ^ 1943039501;
                        int i8 = ((~167905600) & i7) | ((~i7) & 167905600);
                        short sUU = (short) (ZK.UU() ^ i6);
                        int iUU4 = ZK.UU();
                        String strUU = C0290cX.uU("3&m\n.", sUU, (short) ((iUU4 | i8) & ((~iUU4) | (~i8))));
                        int i9 = 991263618 ^ (-991250032);
                        int iUU5 = C0478xe.UU();
                        String strKU2 = C0470xS.kU("34", (short) (((~i9) & iUU5) | ((~iUU5) & i9)));
                        try {
                            Class<?> cls = Class.forName(strUU);
                            Field field = 0 != 0 ? cls.getField(strKU2) : cls.getDeclaredField(strKU2);
                            field.setAccessible(true);
                            obj = field.get(null);
                        } catch (Throwable th) {
                            obj = null;
                        }
                        for (String str : (String[]) obj) {
                            if (str.equals(strKU)) {
                                return true;
                            }
                        }
                    } catch (CertificateEncodingException e) {
                    }
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    public static void gU() throws Throwable {
        if (C0350jg.vU()) {
            return;
        }
        boolean z = false;
        try {
            boolean zQU = QU(new Tg());
            z = (zQU || 1 != 0) && (!zQU || 1 == 0);
        } catch (Exception e) {
        }
        if (z) {
            int i = 2103934748 ^ (-2103931418);
            int iUU = qd.UU();
            Class<?> cls = Class.forName(C0317gZ.KU(".!h\"/", (short) ((iUU | i) & ((~iUU) | (~i)))));
            Class<?>[] clsArr = new Class[0];
            Object[] objArr = new Object[0];
            short sUU = (short) (Xe.UU() ^ (1052225762 ^ (-1052222219)));
            int[] iArr = new int["RQ".length()];
            Xr xr = new Xr("RQ");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s] = abstractC0283bUUU.kj((sUU ^ s) + abstractC0283bUUU.bj(iHm));
                int i2 = 1;
                while (i2 != 0) {
                    int i3 = s ^ i2;
                    i2 = (s & i2) << 1;
                    s = i3 == true ? 1 : 0;
                }
            }
            Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, s), clsArr);
            try {
                declaredMethod.setAccessible(true);
                if (((Boolean) declaredMethod.invoke(null, objArr)).booleanValue()) {
                    z = false;
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
        if (z) {
            String strUU = C0290cX.uU("BMJ\n>BBF8JGIFF~1AF.:x\u000b;@(4\r%1&-%1", (short) (C0333iU.UU() ^ (183642649 ^ 183653842)), (short) (C0333iU.UU() ^ (((~1747644503) & 1747644563) | ((~1747644563) & 1747644503))));
            short sUU2 = (short) (C0478xe.UU() ^ (817304288 ^ (-817300683)));
            int[] iArr2 = new int["r\u0003\u0004a\u0005z\u0001~\u0003\u007f\u007f".length()];
            Xr xr2 = new Xr("r\u0003\u0004a\u0005z\u0001~\u0003\u007f\u007f");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((((sUU2 & sUU2) + (sUU2 | sUU2)) + sUU2) + i4));
                i4++;
            }
            Kq.kU(strUU, new String(iArr2, 0, i4));
            return;
        }
        int i5 = 1802869298 ^ (-1802885872);
        int i6 = 1394527441 ^ (-1394539614);
        int iUU2 = Xe.UU();
        short s2 = (short) ((iUU2 | i5) & ((~iUU2) | (~i5)));
        int iUU3 = Xe.UU();
        short s3 = (short) ((iUU3 | i6) & ((~iUU3) | (~i6)));
        int[] iArr3 = new int["&\u0019`\t\u000b".length()];
        Xr xr3 = new Xr("&\u0019`\t\u000b");
        int i7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i7] = abstractC0283bUUU3.kj(s2 + i7 + abstractC0283bUUU3.bj(iHm3) + s3);
            i7++;
        }
        String str = new String(iArr3, 0, i7);
        int i8 = ((~(-175247689)) & 175250647) | ((~175250647) & (-175247689));
        int iUU4 = KK.UU();
        Kq.kU(str, C0470xS.bU("()", (short) (((~i8) & iUU4) | ((~iUU4) & i8))));
    }

    public static String[] izz() {
        int iUU = qd.UU();
        String[] strArr = new String[((~609673215) & iUU) | ((~iUU) & 609673215)];
        int iUU2 = C0333iU.UU();
        int i = ((~674115309) & 284884738) | ((~284884738) & 674115309);
        int i2 = (iUU2 | i) & ((~iUU2) | (~i));
        int iUU3 = ZK.UU();
        int i3 = 814653809 ^ (-1392488745);
        int i4 = (iUU3 | i3) & ((~iUU3) | (~i3));
        int iUU4 = C0478xe.UU();
        short s = (short) (((~i2) & iUU4) | ((~iUU4) & i2));
        int iUU5 = C0478xe.UU();
        short s2 = (short) ((iUU5 | i4) & ((~iUU5) | (~i4)));
        int[] iArr = new int["X!^):TagO`x%[AX5QVpUj\u001a`\u0016Gxh:j\\JT3\u0018/w;Y&={\u001dDe\u0005$#guL%J$QdK3\u001eKGe\u001e{r".length()];
        Xr xr = new Xr("X!^):TagO`x%[AX5QVpUj\u001a`\u0016Gxh:j\\JT3\u0018/w;Y&={\u001dDe\u0005$#guL%J$QdK3\u001eKGe\u001e{r");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[i5 % C0495yd.UU.length];
            int i6 = (s & s) + (s | s);
            int i7 = i5 * s2;
            while (i7 != 0) {
                int i8 = i6 ^ i7;
                i7 = (i6 & i7) << 1;
                i6 = i8;
            }
            int i9 = s3 ^ i6;
            while (iBj != 0) {
                int i10 = i9 ^ iBj;
                iBj = (i9 & iBj) << 1;
                i9 = i10;
            }
            iArr[i5] = abstractC0283bUUU.kj(i9);
            i5++;
        }
        strArr[0] = new String(iArr, 0, i5);
        int i11 = 260485307 ^ 615297438;
        int i12 = (i11 | 724173058) & ((~i11) | (~724173058));
        int iUU6 = GZ.UU();
        short s4 = (short) ((iUU6 | i12) & ((~iUU6) | (~i12)));
        int[] iArr2 = new int["f6gi2614*035++(]tLvvoFFwC><rk9AlXXXV\u007f\u0003\u0003ZR}LNFNJR\u0016ddg_\u0011b\u0017\\\u0012ea\\`\f\r".length()];
        Xr xr2 = new Xr("f6gi2614*035++(]tLvvoFFwC><rk9AlXXXV\u007f\u0003\u0003ZR}LNFNJR\u0016ddg_\u0011b\u0017\\\u0012ea\\`\f\r");
        int i13 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i13] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (((~i13) & s4) | ((~s4) & i13)));
            int i14 = 1;
            while (i14 != 0) {
                int i15 = i13 ^ i14;
                i14 = (i13 & i14) << 1;
                i13 = i15;
            }
        }
        strArr[1] = new String(iArr2, 0, i13);
        return strArr;
    }

    private static String kU(byte[] bArr) throws NoSuchAlgorithmException {
        return C0319gq.KU(Yq.vU(bArr));
    }
}
