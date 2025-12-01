package org.apache.cordova.inappbrowser;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0234Kv;
import qe.C0288bv;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0320gv;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.DW;
import qe.GZ;
import qe.HW;
import qe.KK;
import qe.LK;
import qe.LX;
import qe.Lq;
import qe.PW;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.YV;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class PinningUtils {
    public static final String CERT_PATH;
    public static final String CONFIG_KEY_EXP_DATE;
    public static final String CONFIG_KEY_FILES;
    public static final String CONFIG_KEY_HASHES;
    public static final String CONFIG_PATH;
    public static final String EXP_DATE_PATTERN;
    public static final String LOG_TAG;
    public static final String PINNER_HASH_PREFIX_SHA256;
    private static CertificateFactory cf = null;
    public static boolean enablePinning = false;
    public static YV httpClient = null;
    public static JSONObject pinningConfig = null;
    private static HashMap<String, Long> pinningSuccessCache = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [int] */
    static {
        int iUU = C0333iU.UU();
        PINNER_HASH_PREFIX_SHA256 = Lq.xU("n-s)t\"C", (short) (((~23936) & iUU) | ((~iUU) & 23936)));
        int iUU2 = GZ.UU();
        LOG_TAG = LX.pU("`#", (short) ((iUU2 | 4758) & ((~iUU2) | (~4758))), (short) (GZ.UU() ^ 32328));
        EXP_DATE_PATTERN = C0470xS.UU("fghi ?@#YZ", (short) (GZ.UU() ^ 19668));
        int iUU3 = qd.UU();
        short s = (short) ((iUU3 | (-19298)) & ((~iUU3) | (~(-19298))));
        short sUU = (short) (qd.UU() ^ (-8423));
        int[] iArr = new int["MNO\b=@NQGEIDCWIX\u0015PIK\u0017[U[\\X^X ]gdd".length()];
        Xr xr = new Xr("MNO\b=@NQGEIDCWIX\u0015PIK\u0017[U[\\X^X ]gdd");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - (s + s2);
            iArr[s2] = abstractC0283bUUU.kj((iBj & sUU) + (iBj | sUU));
            s2 = (s2 & 1) + (s2 | 1);
        }
        CONFIG_PATH = new String(iArr, 0, s2);
        short sUU2 = (short) (GZ.UU() ^ 28271);
        int iUU4 = GZ.UU();
        CONFIG_KEY_HASHES = TL.JU("{3T6\n\u0005", sUU2, (short) ((iUU4 | 418) & ((~iUU4) | (~418))));
        int iUU5 = Xe.UU();
        CONFIG_KEY_FILES = C0520zr.VU("n- w$", (short) (((~(-15786)) & iUU5) | ((~iUU5) & (-15786))));
        int iUU6 = KK.UU();
        short s3 = (short) ((iUU6 | (-8786)) & ((~iUU6) | (~(-8786))));
        int[] iArr2 = new int["\u001e0'\u001f'\u0015'\u001b \u001er\u000f!\u0011".length()];
        Xr xr2 = new Xr("\u001e0'\u001f'\u0015'\u001b \u001er\u000f!\u0011");
        int i = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i2 = s3 + i;
            while (iBj2 != 0) {
                int i3 = i2 ^ iBj2;
                iBj2 = (i2 & iBj2) << 1;
                i2 = i3;
            }
            iArr2[i] = abstractC0283bUUU2.kj(i2);
            i++;
        }
        CONFIG_KEY_EXP_DATE = new String(iArr2, 0, i);
        int iUU7 = ZK.UU();
        CERT_PATH = C0317gZ.KU("gfe\u001cOP\\]QMOHEWGT\u000f", (short) ((iUU7 | 12927) & ((~iUU7) | (~12927))));
        pinningConfig = new JSONObject();
        cf = null;
        pinningSuccessCache = new HashMap<>();
        enablePinning = false;
    }

    private static void addHashes(HW hw, String str, JSONArray jSONArray) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            String[] strArr = new String[1];
            int iUU = C0478xe.UU();
            short s = (short) (((~(-16994)) & iUU) | ((~iUU) & (-16994)));
            int[] iArr = new int["bXN  \"\u0018".length()];
            Xr xr = new Xr("bXN  \"\u0018");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = (s | s2) & ((~s) | (~s2));
                iArr[s2] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
                int i3 = 1;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
            }
            strArr[0] = new String(iArr, 0, s2) + jSONArray.getString(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v93, types: [int] */
    public static boolean checkPinning(Uri uri) {
        boolean z = enablePinning;
        int iUU = C0333iU.UU();
        short s = (short) (((~22787) & iUU) | ((~iUU) & 22787));
        int iUU2 = C0333iU.UU();
        short s2 = (short) ((iUU2 | 26941) & ((~iUU2) | (~26941)));
        int[] iArr = new int["\u0012\u000f".length()];
        Xr xr = new Xr("\u0012\u000f");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj((s3 + iBj) - s2);
            i++;
        }
        new String(iArr, 0, i);
        if (!z) {
            C0470xS.kU("\r\u0007\r\u000e\n\u0010\nC\u0013\u0015\u001bG\u000e\u0018\f\u000e\u0019\u0013\u0013[P%\u001e\u001d%&\u001c\u001c", (short) (ZK.UU() ^ 19513));
            return true;
        }
        String string = uri.toString();
        int iUU3 = Bf.UU();
        short s4 = (short) (((~(-7806)) & iUU3) | ((~iUU3) & (-7806)));
        int iUU4 = Bf.UU();
        short s5 = (short) (((~(-16176)) & iUU4) | ((~iUU4) & (-16176)));
        int[] iArr2 = new int["ZLW\u0005YUN\u001b\u007f".length()];
        Xr xr2 = new Xr("ZLW\u0005YUN\u001b\u007f");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = (s4 & s6) + (s4 | s6) + abstractC0283bUUU2.bj(iHm2);
            int i4 = s5;
            while (i4 != 0) {
                int i5 = iBj2 ^ i4;
                i4 = (iBj2 & i4) << 1;
                iBj2 = i5;
            }
            iArr2[s6] = abstractC0283bUUU2.kj(iBj2);
            s6 = (s6 & 1) + (s6 | 1);
        }
        String str = new String(iArr2, 0, s6) + string;
        if (!isReady()) {
            int iUU5 = KK.UU();
            C0470xS.bU(":4:;7=7p@BHt?EAMC<HFXDD\r\u0002VONVWMM", (short) ((iUU5 | (-13852)) & ((~iUU5) | (~(-13852)))));
            return true;
        }
        String host = uri.getHost();
        if (!pinningConfig.has(host)) {
            int iUU6 = C0333iU.UU();
            short s7 = (short) ((iUU6 | 26264) & ((~iUU6) | (~26264)));
            int iUU7 = C0333iU.UU();
            XW.jU(">R\\-g^\u001e'%\u0018C\\Kz6@\u001bRN\u001feK<.Q!a", s7, (short) ((iUU7 | 8313) & ((~iUU7) | (~8313))));
            return true;
        }
        Long l = pinningSuccessCache.get(host);
        if (l != null && System.currentTimeMillis() - l.longValue() < 60000) {
            uq.vU("-#68d)/-\u001c%  \\y^pp?<B\u0001uJC2:;11", (short) (C0333iU.UU() ^ 11236));
            return true;
        }
        try {
            if (!((Boolean) ((PW) httpClient.mnz(44081, (C0234Kv) ((C0320gv) ((C0320gv) new C0320gv().mnz(236911, string)).mnz(221455, new Object[0])).mnz(113302, new Object[0]))).NvU().mnz(427459, new Object[0])).booleanValue()) {
                return true;
            }
            pinningSuccessCache.put(host, Long.valueOf(System.currentTimeMillis()));
            return true;
        } catch (SSLException e) {
            int iUU8 = C0478xe.UU();
            short s8 = (short) ((iUU8 | (-24536)) & ((~iUU8) | (~(-24536))));
            short sUU = (short) (C0478xe.UU() ^ (-8234));
            int[] iArr3 = new int["Ehvyomqlk\u007fq-~x~\u007f{\u0002{5|x\u0002\u0006\u0010\u000e\u0002W>".length()];
            Xr xr3 = new Xr("Ehvyomqlk\u007fq-~x~\u007f{\u0002{5|x\u0002\u0006\u0010\u000e\u0002W>");
            int i6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                short s9 = s8;
                int i7 = i6;
                while (i7 != 0) {
                    int i8 = s9 ^ i7;
                    i7 = (s9 & i7) << 1;
                    s9 = i8 == true ? 1 : 0;
                }
                iArr3[i6] = abstractC0283bUUU3.kj((iBj3 - s9) - sUU);
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = i6 ^ i9;
                    i9 = (i6 & i9) << 1;
                    i6 = i10;
                }
            }
            String str2 = new String(iArr3, 0, i6) + string;
            return false;
        } catch (Exception e2) {
            int iUU9 = Bf.UU();
            short s10 = (short) ((iUU9 | (-23324)) & ((~iUU9) | (~(-23324))));
            short sUU2 = (short) (Bf.UU() ^ (-22364));
            int[] iArr4 = new int["\u000fK(1oiB\u0001?V\u000b\\q]\u007f\u0011VXZ".length()];
            Xr xr4 = new Xr("\u000fK(1oiB\u0001?V\u000b\\q]\u007f\u0011VXZ");
            short s11 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                iArr4[s11] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((s11 * sUU2) ^ s10));
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = s11 ^ i11;
                    i11 = (s11 & i11) << 1;
                    s11 = i12 == true ? 1 : 0;
                }
            }
            String str3 = new String(iArr4, 0, s11) + string;
            return true;
        }
    }

    public static String computeHashFromCertFile(Context context, String str, String str2) throws Exception {
        int iUU = KK.UU();
        try {
            InputStream inputStream = getInputStream(context, str, QS.PU("\u000e\r\fBuv\u0003\u0004wsunk}mz5", (short) (((~(-21393)) & iUU) | ((~iUU) & (-21393)))) + str2);
            if (inputStream == null) {
                if (inputStream == null) {
                    return "";
                }
                inputStream.close();
                return "";
            }
            try {
                if (cf == null) {
                    short sUU = (short) (qd.UU() ^ (-18753));
                    int[] iArr = new int[",;0\u0007(".length()];
                    Xr xr = new Xr(",;0\u0007(");
                    int i = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s = C0495yd.UU[i % C0495yd.UU.length];
                        short s2 = sUU;
                        int i2 = sUU;
                        while (i2 != 0) {
                            int i3 = s2 ^ i2;
                            i2 = (s2 & i2) << 1;
                            s2 = i3 == true ? 1 : 0;
                        }
                        iArr[i] = abstractC0283bUUU.kj((s ^ ((s2 & i) + (s2 | i))) + iBj);
                        i++;
                    }
                    cf = CertificateFactory.getInstance(new String(iArr, 0, i));
                }
                byte[] encoded = cf.generateCertificate(inputStream).getPublicKey().getEncoded();
                int iUU2 = qd.UU();
                short s3 = (short) ((iUU2 | (-4580)) & ((~iUU2) | (~(-4580))));
                int iUU3 = qd.UU();
                String strEncodeToString = Base64.encodeToString(MessageDigest.getInstance(LX.pU("\u00191PvjI", s3, (short) (((~(-18691)) & iUU3) | ((~iUU3) & (-18691))))).digest(encoded), 2);
                if (inputStream != null) {
                    inputStream.close();
                }
                return strEncodeToString;
            } finally {
            }
        } catch (Exception e) {
            String str3 = C0470xS.UU("\u0001\u000f\u0010\u000e\u0012@\u0014\b\u0005\t\u000f\u0015\u000fH\r\u0010\u001e!\u0017\u0015\u0019\u0014\u0013'\u0019T\u001c)'&Y", (short) (GZ.UU() ^ 26443)) + str2;
            short sUU2 = (short) (qd.UU() ^ (-31037));
            short sUU3 = (short) (qd.UU() ^ (-28406));
            int[] iArr2 = new int[",+".length()];
            Xr xr2 = new Xr(",+");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = sUU2;
                int i5 = i4;
                while (i5 != 0) {
                    int i6 = s4 ^ i5;
                    i5 = (s4 & i5) << 1;
                    s4 = i6 == true ? 1 : 0;
                }
                int i7 = iBj2 - s4;
                iArr2[i4] = abstractC0283bUUU2.kj((i7 & sUU3) + (i7 | sUU3));
                int i8 = 1;
                while (i8 != 0) {
                    int i9 = i4 ^ i8;
                    i8 = (i4 & i8) << 1;
                    i4 = i9;
                }
            }
            new String(iArr2, 0, i4);
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [qe.HW] */
    private static DW createPinner() throws JSONException {
        int iUU = GZ.UU();
        String strJU = TL.JU("8\\bi\u0001|\u001e!5A%Pqo", (short) (((~15670) & iUU) | ((~iUU) & 15670)), (short) (GZ.UU() ^ 8811));
        ?? hw = new HW();
        try {
            Iterator<String> itKeys = pinningConfig.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject = pinningConfig.getJSONObject(next);
                if (jSONObject.has(strJU)) {
                    try {
                    } catch (ParseException e) {
                        short sUU = (short) (GZ.UU() ^ 10322);
                        int[] iArr = new int["1.".length()];
                        Xr xr = new Xr("1.");
                        short s = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i = (sUU & s) + (sUU | s);
                            while (iBj != 0) {
                                int i2 = i ^ iBj;
                                iBj = (i & iBj) << 1;
                                i = i2;
                            }
                            iArr[s] = abstractC0283bUUU.kj(i);
                            int i3 = 1;
                            while (i3 != 0) {
                                int i4 = s ^ i3;
                                i3 = (s & i3) << 1;
                                s = i4 == true ? 1 : 0;
                            }
                        }
                        new String(iArr, 0, s);
                        int iUU2 = ZK.UU();
                        C0317gZ.KU("q}|xz'vfvvkog\u001fculdlZl`ec8TfV", (short) ((iUU2 | 23356) & ((~iUU2) | (~23356))));
                    }
                    if (new SimpleDateFormat(C0520zr.VU("S\u000b=Y\u0010x`\u0003\u0015)", (short) (C0333iU.UU() ^ 21347))).parse(jSONObject.getString(strJU)).getTime() < System.currentTimeMillis()) {
                    }
                }
                int iUU3 = C0333iU.UU();
                short s2 = (short) ((iUU3 | 18333) & ((~iUU3) | (~18333)));
                int[] iArr2 = new int["\u0015\u000f\u001e\u0014\u000e\u001d".length()];
                Xr xr2 = new Xr("\u0015\u000f\u001e\u0014\u000e\u001d");
                short s3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i5 = s2 ^ s3;
                    while (iBj2 != 0) {
                        int i6 = i5 ^ iBj2;
                        iBj2 = (i5 & iBj2) << 1;
                        i5 = i6;
                    }
                    iArr2[s3] = abstractC0283bUUU2.kj(i5);
                    s3 = (s3 & 1) + (s3 | 1);
                }
                JSONArray jSONArray = jSONObject.getJSONArray(new String(iArr2, 0, s3));
                for (int i7 = 0; i7 < jSONArray.length(); i7 = (i7 & 1) + (i7 | 1)) {
                    String[] strArr = new String[1];
                    short sUU2 = (short) (qd.UU() ^ (-26390));
                    short sUU3 = (short) (qd.UU() ^ (-20209));
                    int[] iArr3 = new int["\u001f\u0013\u000bZ\\\\T".length()];
                    Xr xr3 = new Xr("\u001f\u0013\u000bZ\\\\T");
                    short s4 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        int i8 = sUU2 + s4;
                        while (iBj3 != 0) {
                            int i9 = i8 ^ iBj3;
                            iBj3 = (i8 & iBj3) << 1;
                            i8 = i9;
                        }
                        iArr3[s4] = abstractC0283bUUU3.kj(i8 - sUU3);
                        int i10 = 1;
                        while (i10 != 0) {
                            int i11 = s4 ^ i10;
                            i10 = (s4 & i10) << 1;
                            s4 = i11 == true ? 1 : 0;
                        }
                    }
                    strArr[0] = new String(iArr3, 0, s4) + jSONArray.getString(i7);
                }
            }
            return (DW) hw.mnz(144202, new Object[0]);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    private static YV createPinningOkHttpClient() throws JSONException {
        C0288bv c0288bv = new C0288bv();
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-3343)) & ((~iUU) | (~(-3343))));
        int[] iArr = new int["*>71;+?5<<\u00131E7".length()];
        Xr xr = new Xr("*>71;+?5<<\u00131E7");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i2 = s;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            int i4 = s;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
            int i6 = i;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - s2);
            int i8 = 1;
            while (i8 != 0) {
                int i9 = i ^ i8;
                i8 = (i & i8) << 1;
                i = i9;
            }
        }
        String str = new String(iArr, 0, i);
        HW hw = new HW();
        try {
            Iterator<String> itKeys = pinningConfig.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject = pinningConfig.getJSONObject(next);
                if (jSONObject.has(str)) {
                    String string = jSONObject.getString(str);
                    int iUU2 = GZ.UU();
                    short s3 = (short) ((iUU2 | 9848) & ((~iUU2) | (~9848)));
                    int iUU3 = GZ.UU();
                    short s4 = (short) (((~13952) & iUU3) | ((~iUU3) & 13952));
                    int[] iArr2 = new int["&%$#WtsT\t\b".length()];
                    Xr xr2 = new Xr("&%$#WtsT\t\b");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i10 = s3 + s5;
                        int i11 = (i10 & iBj2) + (i10 | iBj2);
                        int i12 = s4;
                        while (i12 != 0) {
                            int i13 = i11 ^ i12;
                            i12 = (i11 & i12) << 1;
                            i11 = i13;
                        }
                        iArr2[s5] = abstractC0283bUUU2.kj(i11);
                        int i14 = 1;
                        while (i14 != 0) {
                            int i15 = s5 ^ i14;
                            i14 = (s5 & i14) << 1;
                            s5 = i15 == true ? 1 : 0;
                        }
                    }
                    try {
                    } catch (ParseException e) {
                        int iUU4 = qd.UU();
                        C0470xS.bU("gf", (short) ((iUU4 | (-27697)) & ((~iUU4) | (~(-27697)))));
                        short sUU = (short) (C0478xe.UU() ^ (-6399));
                        int iUU5 = C0478xe.UU();
                        XW.jU("R%:MS4|M/xIm/V!7\u000f-l\u001a48\u000bkN<2S", sUU, (short) ((iUU5 | (-9016)) & ((~iUU5) | (~(-9016)))));
                    }
                    if (new SimpleDateFormat(new String(iArr2, 0, s5)).parse(string).getTime() < System.currentTimeMillis()) {
                    }
                }
                int iUU6 = C0333iU.UU();
                JSONArray jSONArray = jSONObject.getJSONArray(uq.vU("]Wf\\Ve", (short) ((iUU6 | 27986) & ((~iUU6) | (~27986)))));
                for (int i16 = 0; i16 < jSONArray.length(); i16 = (i16 & 1) + (i16 | 1)) {
                    String[] strArr = new String[1];
                    int iUU7 = ZK.UU();
                    short s6 = (short) (((~16687) & iUU7) | ((~iUU7) & 16687));
                    int iUU8 = ZK.UU();
                    short s7 = (short) ((iUU8 | 4504) & ((~iUU8) | (~4504)));
                    int[] iArr3 = new int["JB\u0002Z$/Q".length()];
                    Xr xr3 = new Xr("JB\u0002Z$/Q");
                    int i17 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i17] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((i17 * s7) ^ s6));
                        i17++;
                    }
                    strArr[0] = new String(iArr3, 0, i17) + jSONArray.getString(i16);
                }
            }
            DW dw = (DW) hw.mnz(77252, new Object[0]);
            if (dw != null) {
                c0288bv.uU = dw;
                return (YV) ((C0288bv) ((C0288bv) c0288bv.mnz(118455, 10L, TimeUnit.SECONDS)).mnz(386269, 30L, TimeUnit.SECONDS)).mnz(144203, new Object[0]);
            }
            int iUU9 = KK.UU();
            throw new NullPointerException(C0368kv.BU("\r\u0010\u001e!\u0017\u0015\u0019\u0014\u0013'\u0019\u0005\u001f%&\u001e,Zxy]-5-.", (short) (((~(-4377)) & iUU9) | ((~iUU9) & (-4377))), (short) (KK.UU() ^ (-20977))));
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void disablePinning() {
        enablePinning = false;
    }

    public static void enablePinning() {
        enablePinning = true;
    }

    public static InputStream getInputStream(Context context, String str, String str2) throws IOException {
        int iUU = qd.UU();
        boolean zContains = str.contains(QS.PU("o{p}yrlfgxwhv", (short) (((~(-32659)) & iUU) | ((~iUU) & (-32659)))));
        if (!zContains) {
            int iUU2 = ZK.UU();
            str2 = str.replace(Lq.xU("\u0012AqK\u0018aE\u0011z>|%h_", (short) ((iUU2 | 10463) & ((~iUU2) | (~10463)))), str2);
        }
        return zContains ? context.getAssets().open(str2) : new FileInputStream(new URL(str2).getPath());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v112, types: [int] */
    /* JADX WARN: Type inference failed for: r0v202, types: [int] */
    /* JADX WARN: Type inference failed for: r4v18, types: [org.json.JSONObject] */
    public static void initPinning(Context context, String str) throws Exception {
        C0288bv c0288bv;
        DW dw;
        JSONArray jSONArray;
        try {
            int iUU = GZ.UU();
            short s = (short) (((~21555) & iUU) | ((~iUU) & 21555));
            short sUU = (short) (GZ.UU() ^ 19219);
            int[] iArr = new int["l9\u000f|=rix*\u0010\u0015\u0004M'r.m\b,'%U>\u0014t(q=cJ91h".length()];
            Xr xr = new Xr("l9\u000f|=rix*\u0010\u0015\u0004M'r.m\b,'%U>\u0014t(q=cJ91h");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i % C0495yd.UU.length];
                int i2 = i * sUU;
                int i3 = s;
                while (i3 != 0) {
                    int i4 = i2 ^ i3;
                    i3 = (i2 & i3) << 1;
                    i2 = i4;
                }
                iArr[i] = abstractC0283bUUU.kj(iBj - ((s2 | i2) & ((~s2) | (~i2))));
                i++;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getInputStream(context, str, new String(iArr, 0, i))));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line).append(System.lineSeparator());
                    }
                }
                JSONObject jSONObject = new JSONObject(sb.toString());
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        ?? jSONObject2 = jSONObject.getJSONObject(itKeys.next());
                        int iUU2 = C0333iU.UU();
                        short s3 = (short) ((iUU2 | 23540) & ((~iUU2) | (~23540)));
                        int[] iArr2 = new int["ZTg][j".length()];
                        Xr xr2 = new Xr("ZTg][j");
                        short s4 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s3 & s4) + (s3 | s4)));
                            s4 = (s4 & 1) + (s4 | 1);
                        }
                        String str2 = new String(iArr2, 0, s4);
                        if (jSONObject2.has(str2)) {
                            jSONArray = jSONObject2.getJSONArray(str2);
                        } else {
                            jSONArray = new JSONArray();
                            jSONObject2.put(str2, jSONArray);
                        }
                        short sUU2 = (short) (Bf.UU() ^ (-25639));
                        short sUU3 = (short) (Bf.UU() ^ (-19543));
                        int[] iArr3 = new int["EIMGV".length()];
                        Xr xr3 = new Xr("EIMGV");
                        int i5 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                            short s5 = sUU2;
                            int i6 = i5;
                            while (i6 != 0) {
                                int i7 = s5 ^ i6;
                                i6 = (s5 & i6) << 1;
                                s5 = i7 == true ? 1 : 0;
                            }
                            int i8 = iBj2 - s5;
                            iArr3[i5] = abstractC0283bUUU3.kj((i8 & sUU3) + (i8 | sUU3));
                            i5 = (i5 & 1) + (i5 | 1);
                        }
                        String str3 = new String(iArr3, 0, i5);
                        if (jSONObject2.has(str3)) {
                            JSONArray jSONArray2 = jSONObject2.getJSONArray(str3);
                            if (jSONArray2.length() > 0) {
                                int i9 = 0;
                                while (i9 < jSONArray2.length()) {
                                    String string = jSONArray2.getString(i9);
                                    try {
                                        jSONArray.put(computeHashFromCertFile(context, str, string));
                                    } catch (Exception e) {
                                        int iUU3 = qd.UU();
                                        short s6 = (short) ((iUU3 | (-24276)) & ((~iUU3) | (~(-24276))));
                                        int iUU4 = qd.UU();
                                        String str4 = TL.JU("\u0015\b2q_SB\u0010c\u0011\\D\bblX(Tbo\u001dbE\\h", s6, (short) (((~(-7990)) & iUU4) | ((~iUU4) & (-7990)))) + string;
                                        int iUU5 = C0333iU.UU();
                                        C0520zr.VU("[\b", (short) ((iUU5 | 25138) & ((~iUU5) | (~25138))));
                                    }
                                    int i10 = 1;
                                    while (i10 != 0) {
                                        int i11 = i9 ^ i10;
                                        i10 = (i9 & i10) << 1;
                                        i9 = i11;
                                    }
                                }
                            }
                        }
                    }
                    pinningConfig = jSONObject;
                    c0288bv = new C0288bv();
                    int iUU6 = C0333iU.UU();
                    String strGU = ServiceConnectionC0361kT.gU("Rd[S[I[OTR'CUE", (short) ((iUU6 | 4772) & ((~iUU6) | (~4772))));
                    HW hw = new HW();
                    try {
                        Iterator<String> itKeys2 = pinningConfig.keys();
                        while (itKeys2.hasNext()) {
                            String next = itKeys2.next();
                            JSONObject jSONObject3 = pinningConfig.getJSONObject(next);
                            if (jSONObject3.has(strGU)) {
                                String string2 = jSONObject3.getString(strGU);
                                int iUU7 = Xe.UU();
                                short s7 = (short) (((~(-5991)) & iUU7) | ((~iUU7) & (-5991)));
                                int[] iArr4 = new int["}|{z/LK,`_".length()];
                                Xr xr4 = new Xr("}|{z/LK,`_");
                                int i12 = 0;
                                while (xr4.zm()) {
                                    int iHm4 = xr4.hm();
                                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                                    int i13 = s7 + s7;
                                    int i14 = i12;
                                    while (i14 != 0) {
                                        int i15 = i13 ^ i14;
                                        i14 = (i13 & i14) << 1;
                                        i13 = i15;
                                    }
                                    iArr4[i12] = abstractC0283bUUU4.kj(i13 + iBj3);
                                    i12++;
                                }
                                try {
                                } catch (ParseException e2) {
                                    int iUU8 = C0478xe.UU();
                                    C0300eb.QU("qp", (short) (((~(-672)) & iUU8) | ((~iUU8) & (-672))));
                                    int iUU9 = qd.UU();
                                    short s8 = (short) ((iUU9 | (-635)) & ((~iUU9) | (~(-635))));
                                    short sUU4 = (short) (qd.UU() ^ (-2560));
                                    int[] iArr5 = new int["y\u0006\u0005\u0001\u0003/~n~~swo'k}tltbthmk@\\n^".length()];
                                    Xr xr5 = new Xr("y\u0006\u0005\u0001\u0003/~n~~swo'k}tltbthmk@\\n^");
                                    int i16 = 0;
                                    while (xr5.zm()) {
                                        int iHm5 = xr5.hm();
                                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                        int iBj4 = abstractC0283bUUU5.bj(iHm5);
                                        short s9 = s8;
                                        int i17 = i16;
                                        while (i17 != 0) {
                                            int i18 = s9 ^ i17;
                                            i17 = (s9 & i17) << 1;
                                            s9 = i18 == true ? 1 : 0;
                                        }
                                        iArr5[i16] = abstractC0283bUUU5.kj(((s9 & iBj4) + (s9 | iBj4)) - sUU4);
                                        i16 = (i16 & 1) + (i16 | 1);
                                    }
                                    new String(iArr5, 0, i16);
                                }
                                if (new SimpleDateFormat(new String(iArr4, 0, i12)).parse(string2).getTime() < System.currentTimeMillis()) {
                                }
                            }
                            short sUU5 = (short) (C0333iU.UU() ^ 4159);
                            int[] iArr6 = new int["RL_USb".length()];
                            Xr xr6 = new Xr("RL_USb");
                            int i19 = 0;
                            while (xr6.zm()) {
                                int iHm6 = xr6.hm();
                                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                int iBj5 = abstractC0283bUUU6.bj(iHm6);
                                int i20 = sUU5 + sUU5;
                                int i21 = (i20 & sUU5) + (i20 | sUU5);
                                iArr6[i19] = abstractC0283bUUU6.kj(iBj5 - ((i21 & i19) + (i21 | i19)));
                                i19 = (i19 & 1) + (i19 | 1);
                            }
                            JSONArray jSONArray3 = jSONObject3.getJSONArray(new String(iArr6, 0, i19));
                            for (int i22 = 0; i22 < jSONArray3.length(); i22++) {
                                String[] strArr = new String[1];
                                int iUU10 = Xe.UU();
                                short s10 = (short) ((iUU10 | (-5854)) & ((~iUU10) | (~(-5854))));
                                short sUU6 = (short) (Xe.UU() ^ (-31115));
                                int[] iArr7 = new int["<0(wyyq".length()];
                                Xr xr7 = new Xr("<0(wyyq");
                                short s11 = 0;
                                while (xr7.zm()) {
                                    int iHm7 = xr7.hm();
                                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                    int iBj6 = abstractC0283bUUU7.bj(iHm7);
                                    int i23 = (s10 & s11) + (s10 | s11);
                                    while (iBj6 != 0) {
                                        int i24 = i23 ^ iBj6;
                                        iBj6 = (i23 & iBj6) << 1;
                                        i23 = i24;
                                    }
                                    iArr7[s11] = abstractC0283bUUU7.kj((i23 & sUU6) + (i23 | sUU6));
                                    s11 = (s11 & 1) + (s11 | 1);
                                }
                                strArr[0] = new String(iArr7, 0, s11) + jSONArray3.getString(i22);
                                hw = hw;
                            }
                        }
                        dw = (DW) hw.mnz(386252, new Object[0]);
                    } catch (Exception e3) {
                        throw new RuntimeException(e3);
                    }
                } catch (Exception e4) {
                    int iUU11 = ZK.UU();
                    short s12 = (short) (((~11373) & iUU11) | ((~iUU11) & 11373));
                    int[] iArr8 = new int["cb".length()];
                    Xr xr8 = new Xr("cb");
                    int i25 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        int i26 = s12 + s12;
                        iArr8[i25] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - ((i26 & i25) + (i26 | i25)));
                        i25++;
                    }
                    new String(iArr8, 0, i25);
                    short sUU7 = (short) (GZ.UU() ^ 28899);
                    int iUU12 = GZ.UU();
                    XW.jU("*lfRD\u0018V\u0012o')X&^l8^^+K", sUU7, (short) ((iUU12 | 26513) & ((~iUU12) | (~26513))));
                }
                if (dw == null) {
                    int iUU13 = C0478xe.UU();
                    short s13 = (short) (((~(-32674)) & iUU13) | ((~iUU13) & (-32674)));
                    int iUU14 = C0478xe.UU();
                    throw new NullPointerException(C0368kv.BU("%(69/-1,+?1\u001d7=>6Dr\u0011\u0012uEMEF", s13, (short) ((iUU14 | (-31926)) & ((~iUU14) | (~(-31926))))));
                }
                c0288bv.uU = dw;
                httpClient = (YV) ((C0288bv) ((C0288bv) c0288bv.mnz(139055, 10L, TimeUnit.SECONDS)).mnz(190569, 30L, TimeUnit.SECONDS)).mnz(190553, new Object[0]);
                bufferedReader.close();
            } finally {
            }
        } catch (Exception e5) {
            int iUU15 = Xe.UU();
            uq.vU("-,", (short) ((iUU15 | (-8819)) & ((~iUU15) | (~(-8819)))));
            int iUU16 = Xe.UU();
            short s14 = (short) (((~(-5198)) & iUU16) | ((~iUU16) & (-5198)));
            int iUU17 = Xe.UU();
            LK.qU("<Zs\u0002&dG]y\u0016$-Yg\u0012\n\u001e$CS&} 4\u0003dv\r.:Xb", s14, (short) (((~(-7840)) & iUU17) | ((~iUU17) & (-7840))));
            throw e5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [int] */
    /* JADX WARN: Type inference failed for: r0v116, types: [int] */
    /* JADX WARN: Type inference failed for: r5v5, types: [org.json.JSONObject] */
    public static void initPinningWithConfig(Context context, String str, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray;
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                ?? jSONObject2 = jSONObject.getJSONObject(itKeys.next());
                String strPU = QS.PU("mevjfs", (short) (GZ.UU() ^ 4560));
                if (jSONObject2.has(strPU)) {
                    jSONArray = jSONObject2.getJSONArray(strPU);
                } else {
                    jSONArray = new JSONArray();
                    jSONObject2.put(strPU, jSONArray);
                }
                int iUU = GZ.UU();
                String strXU = Lq.xU("V)<WF", (short) ((iUU | 15957) & ((~iUU) | (~15957))));
                if (jSONObject2.has(strXU)) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray(strXU);
                    if (jSONArray2.length() > 0) {
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            String string = jSONArray2.getString(i);
                            try {
                                jSONArray.put(computeHashFromCertFile(context, str, string));
                            } catch (Exception e) {
                                int iUU2 = Bf.UU();
                                short s = (short) ((iUU2 | (-24952)) & ((~iUU2) | (~(-24952))));
                                short sUU = (short) (Bf.UU() ^ (-29269));
                                int[] iArr = new int["6'?\u007f$\u000f%X\u0001)`\u001dT\u0003C_q\u00075\u0002:\nN6p".length()];
                                Xr xr = new Xr("6'?\u007f$\u000f%X\u0001)`\u001dT\u0003C_q\u00075\u0002:\nN6p");
                                short s2 = 0;
                                while (xr.zm()) {
                                    int iHm = xr.hm();
                                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                    int iBj = abstractC0283bUUU.bj(iHm);
                                    short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                                    int i2 = (s2 * sUU) + s;
                                    iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i2) & ((~s3) | (~i2))));
                                    int i3 = 1;
                                    while (i3 != 0) {
                                        int i4 = s2 ^ i3;
                                        i3 = (s2 & i3) << 1;
                                        s2 = i4 == true ? 1 : 0;
                                    }
                                }
                                String str2 = new String(iArr, 0, s2) + string;
                                int iUU3 = C0333iU.UU();
                                short s4 = (short) (((~18865) & iUU3) | ((~iUU3) & 18865));
                                int[] iArr2 = new int[",+".length()];
                                Xr xr2 = new Xr(",+");
                                int i5 = 0;
                                while (xr2.zm()) {
                                    int iHm2 = xr2.hm();
                                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                    iArr2[i5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s4 & i5) + (s4 | i5)));
                                    i5++;
                                }
                                new String(iArr2, 0, i5);
                            }
                        }
                    }
                }
            }
            pinningConfig = jSONObject;
            C0288bv c0288bv = new C0288bv();
            int iUU4 = C0333iU.UU();
            short s5 = (short) ((iUU4 | 2522) & ((~iUU4) | (~2522)));
            short sUU2 = (short) (C0333iU.UU() ^ 25184);
            int[] iArr3 = new int["`tmgqaukrrIg{m".length()];
            Xr xr3 = new Xr("`tmgqaukrrIg{m");
            short s6 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3) - ((s5 & s6) + (s5 | s6));
                int i6 = sUU2;
                while (i6 != 0) {
                    int i7 = iBj2 ^ i6;
                    i6 = (iBj2 & i6) << 1;
                    iBj2 = i7;
                }
                iArr3[s6] = abstractC0283bUUU3.kj(iBj2);
                s6 = (s6 & 1) + (s6 | 1);
            }
            String str3 = new String(iArr3, 0, s6);
            HW hw = new HW();
            try {
                Iterator<String> itKeys2 = pinningConfig.keys();
                while (itKeys2.hasNext()) {
                    String next = itKeys2.next();
                    JSONObject jSONObject3 = pinningConfig.getJSONObject(next);
                    if (jSONObject3.has(str3)) {
                        String string2 = jSONObject3.getString(str3);
                        short sUU3 = (short) (C0478xe.UU() ^ (-26041));
                        int iUU5 = C0478xe.UU();
                        short s7 = (short) ((iUU5 | (-28895)) & ((~iUU5) | (~(-28895))));
                        int[] iArr4 = new int["~hL@YiQ'@4".length()];
                        Xr xr4 = new Xr("~hL@YiQ'@4");
                        short s8 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj3 = abstractC0283bUUU4.bj(iHm4);
                            int i8 = (s8 * s7) ^ sUU3;
                            while (iBj3 != 0) {
                                int i9 = i8 ^ iBj3;
                                iBj3 = (i8 & iBj3) << 1;
                                i8 = i9;
                            }
                            iArr4[s8] = abstractC0283bUUU4.kj(i8);
                            s8 = (s8 & 1) + (s8 | 1);
                        }
                        try {
                        } catch (ParseException e2) {
                            C0520zr.VU("\\2", (short) (Xe.UU() ^ (-28706)));
                            int iUU6 = GZ.UU();
                            ServiceConnectionC0361kT.gU(" ,+')U%\u0015%%\u001a\u001e\u0016M\u0012$\u001b\u0013\u001b\t\u001b\u000f\u0014\u0012f\u0003\u0015\u0005", (short) (((~123) & iUU6) | ((~iUU6) & 123)));
                        }
                        if (new SimpleDateFormat(new String(iArr4, 0, s8)).parse(string2).getTime() < System.currentTimeMillis()) {
                        }
                    }
                    int iUU7 = C0333iU.UU();
                    JSONArray jSONArray3 = jSONObject3.getJSONArray(C0317gZ.KU("XPaUQ^", (short) (((~28344) & iUU7) | ((~iUU7) & 28344))));
                    for (int i10 = 0; i10 < jSONArray3.length(); i10 = (i10 & 1) + (i10 | 1)) {
                        String[] strArr = new String[1];
                        int iUU8 = Bf.UU();
                        short s9 = (short) (((~(-2858)) & iUU8) | ((~iUU8) & (-2858)));
                        int[] iArr5 = new int["}si;;=3".length()];
                        Xr xr5 = new Xr("}si;;=3");
                        short s10 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj4 = abstractC0283bUUU5.bj(iHm5);
                            int i11 = (s9 | s10) & ((~s9) | (~s10));
                            while (iBj4 != 0) {
                                int i12 = i11 ^ iBj4;
                                iBj4 = (i11 & iBj4) << 1;
                                i11 = i12;
                            }
                            iArr5[s10] = abstractC0283bUUU5.kj(i11);
                            int i13 = 1;
                            while (i13 != 0) {
                                int i14 = s10 ^ i13;
                                i13 = (s10 & i13) << 1;
                                s10 = i14 == true ? 1 : 0;
                            }
                        }
                        strArr[0] = new String(iArr5, 0, s10) + jSONArray3.getString(i10);
                        hw = hw;
                    }
                }
                DW dw = (DW) hw.mnz(247202, new Object[0]);
                if (dw != null) {
                    c0288bv.uU = dw;
                    httpClient = (YV) ((C0288bv) ((C0288bv) c0288bv.mnz(406855, 10L, TimeUnit.SECONDS)).mnz(417169, 30L, TimeUnit.SECONDS)).mnz(36053, new Object[0]);
                    return;
                }
                short sUU4 = (short) (qd.UU() ^ (-18776));
                short sUU5 = (short) (qd.UU() ^ (-32431));
                int[] iArr6 = new int["OP\\]QMOHEWG1IMLBNz\u0017\u0016wEKA@".length()];
                Xr xr6 = new Xr("OP\\]QMOHEWG1IMLBNz\u0017\u0016wEKA@");
                int i15 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj5 = abstractC0283bUUU6.bj(iHm6);
                    int i16 = sUU4 + i15;
                    while (iBj5 != 0) {
                        int i17 = i16 ^ iBj5;
                        iBj5 = (i16 & iBj5) << 1;
                        i16 = i17;
                    }
                    iArr6[i15] = abstractC0283bUUU6.kj(i16 + sUU5);
                    i15++;
                }
                throw new NullPointerException(new String(iArr6, 0, i15));
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        } catch (Exception e4) {
            int iUU9 = GZ.UU();
            short s11 = (short) ((iUU9 | 31896) & ((~iUU9) | (~31896)));
            int iUU10 = GZ.UU();
            C0290cX.uU("\u0013\u0010", s11, (short) (((~20742) & iUU10) | ((~iUU10) & 20742)));
            C0470xS.kU("iwxvz)zl~\u0001w}w1u\u0003\u0003{\u007f~", (short) (Xe.UU() ^ (-2308)));
        }
    }

    public static boolean isReady() {
        return httpClient != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [int] */
    /* JADX WARN: Type inference failed for: r0v42, types: [int] */
    /* JADX WARN: Type inference failed for: r15v0, types: [org.json.JSONObject] */
    private static void loadCertificates(Context context, String str, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray;
        int iUU = ZK.UU();
        short s = (short) (((~32645) & iUU) | ((~iUU) & 32645));
        int[] iArr = new int["\u001a\u0014'\u001d\u001b*".length()];
        Xr xr = new Xr("\u001a\u0014'\u001d\u001b*");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s + s) + i));
            i = (i & 1) + (i | 1);
        }
        String str2 = new String(iArr, 0, i);
        if (jSONObject.has(str2)) {
            jSONArray = jSONObject.getJSONArray(str2);
        } else {
            jSONArray = new JSONArray();
            jSONObject.put(str2, jSONArray);
        }
        int iUU2 = ZK.UU();
        short s2 = (short) ((iUU2 | 6697) & ((~iUU2) | (~6697)));
        int iUU3 = ZK.UU();
        String strJU = XW.jU("\u0013L\u0014\\?", s2, (short) (((~31685) & iUU3) | ((~iUU3) & 31685)));
        if (jSONObject.has(strJU)) {
            JSONArray jSONArray2 = jSONObject.getJSONArray(strJU);
            if (jSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArray2.length(); i2 = (i2 & 1) + (i2 | 1)) {
                    String string = jSONArray2.getString(i2);
                    try {
                        jSONArray.put(computeHashFromCertFile(context, str, string));
                    } catch (Exception e) {
                        short sUU = (short) (ZK.UU() ^ 12175);
                        int[] iArr2 = new int["\u0017%\" (V $\u001b\u001f!'%^\u001f\"47_'/3)~i".length()];
                        Xr xr2 = new Xr("\u0017%\" (V $\u001b\u001f!'%^\u001f\"47_'/3)~i");
                        short s3 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[s3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (sUU ^ s3));
                            s3 = (s3 & 1) + (s3 | 1);
                        }
                        String str3 = new String(iArr2, 0, s3) + string;
                        int iUU4 = C0478xe.UU();
                        short s4 = (short) ((iUU4 | (-29298)) & ((~iUU4) | (~(-29298))));
                        int iUU5 = C0478xe.UU();
                        short s5 = (short) (((~(-16835)) & iUU5) | ((~iUU5) & (-16835)));
                        int[] iArr3 = new int[JWKParameterNames.RSA_FIRST_CRT_COEFFICIENT.length()];
                        Xr xr3 = new Xr(JWKParameterNames.RSA_FIRST_CRT_COEFFICIENT);
                        short s6 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            int iBj = abstractC0283bUUU3.bj(iHm3);
                            int i3 = s6 * s5;
                            iArr3[s6] = abstractC0283bUUU3.kj(iBj - ((i3 | s4) & ((~i3) | (~s4))));
                            s6 = (s6 & 1) + (s6 | 1);
                        }
                        new String(iArr3, 0, s6);
                    }
                }
            }
        }
    }
}
