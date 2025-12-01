package qe;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

/* renamed from: qe.fv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class C0310fv {
    public static Object HRz(int i, Object... objArr) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                InputStream[] inputStreamArr = (InputStream[]) objArr[0];
                TrustManager[] trustManagers = null;
                if (inputStreamArr != null && inputStreamArr.length > 0) {
                    short sUU = (short) (Bf.UU() ^ (-28025));
                    int iUU = Bf.UU();
                    try {
                        CertificateFactory certificateFactory = CertificateFactory.getInstance(C0388nq.GU("C\u0018\u001e\u0018 ", sUU, (short) ((iUU | (-19802)) & ((~iUU) | (~(-19802))))));
                        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                        keyStore.load(null);
                        int length = inputStreamArr.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < length) {
                            InputStream inputStream = inputStreamArr[i2];
                            int i4 = (i3 & 1) + (1 | i3);
                            keyStore.setCertificateEntry(Integer.toString(i3), certificateFactory.generateCertificate(inputStream));
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            i2++;
                            i3 = i4;
                        }
                        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                        trustManagerFactory.init(keyStore);
                        trustManagers = trustManagerFactory.getTrustManagers();
                        break;
                    } catch (KeyStoreException e) {
                        e.printStackTrace();
                        return trustManagers;
                    } catch (NoSuchAlgorithmException e2) {
                        e2.printStackTrace();
                        return trustManagers;
                    } catch (CertificateException e3) {
                        e3.printStackTrace();
                        return trustManagers;
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        return trustManagers;
                    }
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    public static boolean UU() throws Throwable {
        int i = (1637408608 | 1843894125) & ((~1637408608) | (~1843894125));
        int i2 = (i | 209675053) & ((~i) | (~209675053));
        int iUU = ZK.UU();
        Class<?> cls = Class.forName(C0470xS.bU("\u001c\u0011Zt\u0015", (short) (((~i2) & iUU) | ((~iUU) & i2))));
        Class<?>[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        int i3 = (390105047 | 390105159) & ((~390105047) | (~390105159));
        int iUU2 = Bf.UU();
        int i4 = ((~1185718383) & iUU2) | ((~iUU2) & 1185718383);
        short sUU = (short) (GZ.UU() ^ i3);
        int iUU3 = GZ.UU();
        short s = (short) ((iUU3 | i4) & ((~iUU3) | (~i4)));
        int[] iArr = new int["s$\f`\u0016".length()];
        Xr xr = new Xr("s$\f`\u0016");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            short s4 = sUU;
            int i5 = sUU;
            while (i5 != 0) {
                int i6 = s4 ^ i5;
                i5 = (s4 & i5) << 1;
                s4 = i6 == true ? 1 : 0;
            }
            int i7 = s2 * s;
            int i8 = (s4 & i7) + (s4 | i7);
            int i9 = (s3 | i8) & ((~s3) | (~i8));
            iArr[s2] = abstractC0283bUUU.kj((i9 & iBj) + (i9 | iBj));
            s2 = (s2 & 1) + (s2 | 1);
        }
        Method declaredMethod = cls.getDeclaredMethod(new String(iArr, 0, s2), clsArr);
        try {
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, objArr)).booleanValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
