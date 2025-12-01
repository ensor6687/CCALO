package qe;

import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okio.ByteString;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class YP {
    public static int QU = 3;
    public static int VU = 2;
    public static int vU = 1;
    public C0409qP UU;
    public final List<C0275Zv> bU;
    public final ByteString kU;

    public YP() {
        this(UUID.randomUUID().toString());
    }

    public YP(String str) {
        this.UU = C0346jV.QU;
        this.bU = new ArrayList();
        this.kU = ByteString.encodeUtf8(str);
    }

    public static Object DGz(int i, Object... objArr) throws NoSuchAlgorithmException, KeyManagementException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 6:
                InputStream[] inputStreamArr = (InputStream[]) objArr[0];
                InputStream inputStream = (InputStream) objArr[1];
                String str = (String) objArr[2];
                try {
                    TrustManager[] trustManagerArr = (TrustManager[]) C0310fv.HRz(159651, inputStreamArr);
                    KeyManager[] keyManagerArr = (KeyManager[]) KV.Wpz(463503, inputStream, str);
                    int iUU = C0333iU.UU();
                    short s = (short) ((iUU | 4425) & ((~iUU) | (~4425)));
                    int iUU2 = C0333iU.UU();
                    short s2 = (short) ((iUU2 | 28929) & ((~iUU2) | (~28929)));
                    int[] iArr = new int["e\\b".length()];
                    Xr xr = new Xr("e\\b");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        iArr[i2] = abstractC0283bUUU.kj((s & i2) + (s | i2) + abstractC0283bUUU.bj(iHm) + s2);
                        i2++;
                    }
                    SSLContext sSLContext = SSLContext.getInstance(new String(iArr, 0, i2));
                    sSLContext.init(keyManagerArr, new TrustManager[]{trustManagerArr != null ? new QX((X509TrustManager) C0321gw.aRz(30903, trustManagerArr)) : new OX(null)}, new SecureRandom());
                    return sSLContext.getSocketFactory();
                } catch (KeyManagementException e) {
                    throw new AssertionError(e);
                } catch (KeyStoreException e2) {
                    throw new AssertionError(e2);
                } catch (NoSuchAlgorithmException e3) {
                    throw new AssertionError(e3);
                }
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    private Object OGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return EB((C0275Zv) C0281bH.EBz(128760, (String) objArr[0], null, C0430tK.bU(null, (String) objArr[1])));
            case 2:
                C0275Zv c0275Zv = (C0275Zv) objArr[0];
                if (c0275Zv != null) {
                    this.bU.add(c0275Zv);
                    return this;
                }
                int iUU = KK.UU();
                short s = (short) ((iUU | (-414)) & ((~iUU) | (~(-414))));
                int[] iArr = new int["4&47g\u0006\u0003f*2&'".length()];
                Xr xr = new Xr("4&47g\u0006\u0003f*2&'");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s | s2) & ((~s) | (~s2))));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                throw new NullPointerException(new String(iArr, 0, s2));
            case 3:
                return EB((C0275Zv) C0391oW.QVz(236901, null, (AbstractC0246Pv) objArr[0]));
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [int] */
    public static boolean bU() throws Throwable {
        int iUU = GZ.UU();
        int i = ((~768017402) & iUU) | ((~iUU) & 768017402);
        int iUU2 = GZ.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int[] iArr = new int["uj4Nn".length()];
        Xr xr = new Xr("uj4Nn");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i3 = s + s;
            iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i3 & i2) + (i3 | i2)));
            i2 = (i2 & 1) + (i2 | 1);
        }
        Class<?> cls = Class.forName(new String(iArr, 0, i2));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int i4 = (635920876 | 1454329206) & ((~635920876) | (~1454329206));
        int i5 = ((~1934117857) & i4) | ((~i4) & 1934117857);
        int iUU3 = Bf.UU();
        int i6 = (1866338221 | 697494689) & ((~1866338221) | (~697494689));
        int i7 = (iUU3 | i6) & ((~iUU3) | (~i6));
        int iUU4 = ZK.UU();
        short s2 = (short) (((~i5) & iUU4) | ((~iUU4) & i5));
        int iUU5 = ZK.UU();
        short s3 = (short) ((iUU5 | i7) & ((~iUU5) | (~i7)));
        int[] iArr2 = new int["\u00031f,Ox".length()];
        Xr xr2 = new Xr("\u00031f,Ox");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
            int i8 = s2 + s2 + (s4 * s3);
            iArr2[s4] = abstractC0283bUUU2.kj(((s5 | i8) & ((~s5) | (~i8))) + iBj);
            s4 = (s4 & 1) + (s4 | 1);
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr2, 0, s4), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public YP EB(C0275Zv c0275Zv) {
        return (YP) OGz(252352, c0275Zv);
    }

    public YP jF(AbstractC0246Pv abstractC0246Pv) {
        return (YP) OGz(257503, abstractC0246Pv);
    }

    public Object mnz(int i, Object... objArr) {
        return OGz(i, objArr);
    }

    public YP nF(String str, String str2) {
        return (YP) OGz(298701, str, str2);
    }
}
