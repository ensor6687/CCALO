package org.apache.cordova;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import org.slf4j.Marker;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CordovaResourceApi {
    private static final String[] LOCAL_FILE_PROJECTION;
    private static final String LOG_TAG;
    public static final String PLUGIN_URI_SCHEME;
    public static final int URI_TYPE_ASSET = 1;
    public static final int URI_TYPE_CONTENT = 2;
    public static final int URI_TYPE_DATA = 4;
    public static final int URI_TYPE_FILE = 0;
    public static final int URI_TYPE_HTTP = 5;
    public static final int URI_TYPE_HTTPS = 6;
    public static final int URI_TYPE_PLUGIN = 7;
    public static final int URI_TYPE_RESOURCE = 3;
    public static final int URI_TYPE_UNKNOWN = -1;
    public static Thread jsThread = null;
    private final AssetManager assetManager;
    private final ContentResolver contentResolver;
    private final PluginManager pluginManager;
    private boolean threadCheckingEnabled = true;

    public static final class OpenForReadResult {
        public final AssetFileDescriptor assetFd;
        public final InputStream inputStream;
        public final long length;
        public final String mimeType;
        public final Uri uri;

        public OpenForReadResult(Uri uri, InputStream inputStream, String str, long j, AssetFileDescriptor assetFileDescriptor) {
            this.uri = uri;
            this.inputStream = inputStream;
            this.mimeType = str;
            this.length = j;
            this.assetFd = assetFileDescriptor;
        }
    }

    static {
        int iUU = GZ.UU();
        short s = (short) (((~9268) & iUU) | ((~iUU) & 9268));
        int[] iArr = new int["|~\u0012\r\n\u0014\u0007\n\u0010".length()];
        Xr xr = new Xr("|~\u0012\r\n\u0014\u0007\n\u0010");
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
            iArr[i] = abstractC0283bUUU.kj(iBj - ((s2 + s) + i));
            i = (i & 1) + (i | 1);
        }
        PLUGIN_URI_SCHEME = new String(iArr, 0, i);
        int iUU2 = C0333iU.UU();
        short s3 = (short) (((~5701) & iUU2) | ((~iUU2) & 5701));
        int iUU3 = C0333iU.UU();
        LOG_TAG = C0388nq.GU("f\u0012\u0014\u0005\u000f\u0015~n\u0001\u000e\t\u000e\nyzU\u0004{", s3, (short) (((~25514) & iUU3) | ((~iUU3) & 25514)));
        String[] strArr = new String[1];
        short sUU = (short) (ZK.UU() ^ 3727);
        int[] iArr2 = new int["=CAUC".length()];
        Xr xr2 = new Xr("=CAUC");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = sUU;
            int i5 = sUU;
            while (i5 != 0) {
                int i6 = s4 ^ i5;
                i5 = (s4 & i5) << 1;
                s4 = i6 == true ? 1 : 0;
            }
            int i7 = i4;
            while (i7 != 0) {
                int i8 = s4 ^ i7;
                i7 = (s4 & i7) << 1;
                s4 = i8 == true ? 1 : 0;
            }
            iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - s4);
            i4++;
        }
        strArr[0] = new String(iArr2, 0, i4);
        LOCAL_FILE_PROJECTION = strArr;
    }

    public CordovaResourceApi(Context context, PluginManager pluginManager) {
        this.contentResolver = context.getContentResolver();
        this.assetManager = context.getAssets();
        this.pluginManager = pluginManager;
    }

    private void assertBackgroundThread() {
        if (this.threadCheckingEnabled) {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread == Looper.getMainLooper().getThread()) {
                throw new IllegalStateException(uq.vU("Is'tx|+zr~u}\u0004}3[D\u0014ff^j\\nfkmq!oq\"YLL\u0006>1\u000b^U^TOU\u001e\u0013GH9v\u0019HJ?IS=(LUEUH'(-t1.@\u001f6?506!CB\"\\`V#'//#\u001e$l", (short) (ZK.UU() ^ 25052)));
            }
            if (threadCurrentThread != jsThread) {
                return;
            }
            int iUU = C0333iU.UU();
            short s = (short) ((iUU | 9432) & ((~iUU) | (~9432)));
            int iUU2 = C0333iU.UU();
            throw new IllegalStateException(XW.jU("\u001fbQ:KH>>!axD\r[bcV@pG1ziMqv\u00037\"\u0010:W/\u0017H8n6Iq+}m{hA^H\u000eb\u0001+yX}]mx\u0017R\u0001YM\u0010\rMa\u0007\u0005YRqAe\u0010;\u001exZV[5NX;CIujAU4Gau\"7s] \u000b", s, (short) ((iUU2 | 18038) & ((~iUU2) | (~18038)))));
        }
    }

    private static void assertNonRelative(Uri uri) {
        if (uri.isAbsolute()) {
            return;
        }
        int iUU = qd.UU();
        short s = (short) (((~(-10943)) & iUU) | ((~iUU) & (-10943)));
        int iUU2 = qd.UU();
        short s2 = (short) ((iUU2 | (-11975)) & ((~iUU2) | (~(-11975))));
        int[] iArr = new int["$fO \u0005Y@#7L\u001bmyUpe3?mHAFyM$\u00064\u0011vA\u0010;".length()];
        Xr xr = new Xr("$fO \u0005Y@#7L\u001bmyUpe3?mHAFyM$\u00064\u0011vA\u0010;");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s3 * s2;
            iArr[s3] = abstractC0283bUUU.kj(iBj - ((i | s) & ((~i) | (~s))));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
        }
        throw new IllegalArgumentException(new String(iArr, 0, s3));
    }

    private String getDataUriMimeType(Uri uri) {
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int iIndexOf = schemeSpecificPart.indexOf(44);
        if (iIndexOf == -1) {
            return null;
        }
        String strSubstring = schemeSpecificPart.substring(0, iIndexOf);
        short sUU = (short) (C0333iU.UU() ^ 2592);
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 8848) & ((~iUU) | (~8848)));
        int[] iArr = new int[Marker.ANY_NON_NULL_MARKER.length()];
        Xr xr = new Xr(Marker.ANY_NON_NULL_MARKER);
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj((iBj - s2) - s);
            i++;
        }
        String[] strArrSplit = strSubstring.split(new String(iArr, 0, i));
        if (strArrSplit.length > 0) {
            return strArrSplit[0];
        }
        return null;
    }

    private String getMimeTypeFromPath(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            int i = 1;
            while (i != 0) {
                int i2 = iLastIndexOf ^ i;
                i = (iLastIndexOf & i) << 1;
                iLastIndexOf = i2;
            }
            str = str.substring(iLastIndexOf);
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        int iUU = Bf.UU();
        if (!lowerCase.equals(QS.PU("4g`", (short) (((~(-13496)) & iUU) | ((~iUU) & (-13496)))))) {
            int iUU2 = C0478xe.UU();
            short s = (short) (((~(-21870)) & iUU2) | ((~iUU2) & (-21870)));
            short sUU = (short) (C0478xe.UU() ^ (-28095));
            int[] iArr = new int["Y\t".length()];
            Xr xr = new Xr("Y\t");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int i3 = s2 * sUU;
                iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s2 % C0495yd.UU.length] ^ ((i3 & s) + (i3 | s))));
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = s2 ^ i4;
                    i4 = (s2 & i4) << 1;
                    s2 = i5 == true ? 1 : 0;
                }
            }
            if (!lowerCase.equals(new String(iArr, 0, s2))) {
                return MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
            }
            int iUU3 = Xe.UU();
            return C0470xS.UU("}o\u0004\u0001<xp\u0007r\u0006v\u0007~\u0007\f", (short) (((~(-17660)) & iUU3) | ((~iUU3) & (-17660))));
        }
        int iUU4 = qd.UU();
        short s3 = (short) (((~(-23099)) & iUU4) | ((~iUU4) & (-23099)));
        int[] iArr2 = new int["\u0005a`\b\b\u0004]\u0015Lj".length()];
        Xr xr2 = new Xr("\u0005a`\b\b\u0004]\u0015Lj");
        int i6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[i6 % C0495yd.UU.length];
            int i7 = (s3 & s3) + (s3 | s3) + i6;
            int i8 = ((~i7) & s4) | ((~s4) & i7);
            while (iBj != 0) {
                int i9 = i8 ^ iBj;
                iBj = (i8 & iBj) << 1;
                i8 = i9;
            }
            iArr2[i6] = abstractC0283bUUU2.kj(i8);
            int i10 = 1;
            while (i10 != 0) {
                int i11 = i6 ^ i10;
                i10 = (i6 & i10) << 1;
                i6 = i11;
            }
        }
        return new String(iArr2, 0, i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v87, types: [int] */
    /* JADX WARN: Type inference failed for: r0v97, types: [int] */
    public static int getUriType(Uri uri) {
        assertNonRelative(uri);
        String scheme = uri.getScheme();
        int iUU = GZ.UU();
        short s = (short) (((~4759) & iUU) | ((~iUU) & 4759));
        int iUU2 = GZ.UU();
        if (ServiceConnectionC0361kT.XU("Zggn`jq", s, (short) ((iUU2 | 14167) & ((~iUU2) | (~14167)))).equalsIgnoreCase(scheme)) {
            return 2;
        }
        int iUU3 = GZ.UU();
        if (TL.JU("FP|At%VVa\u000bO\u0002>q\u0019Q", (short) ((iUU3 | 19219) & ((~iUU3) | (~19219))), (short) (GZ.UU() ^ 17810)).equalsIgnoreCase(scheme)) {
            return 3;
        }
        int iUU4 = KK.UU();
        short s2 = (short) (((~(-26565)) & iUU4) | ((~iUU4) & (-26565)));
        int[] iArr = new int["/]\u0011/".length()];
        Xr xr = new Xr("/]\u0011/");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = s2 + s3;
            iArr[s3] = abstractC0283bUUU.kj(iBj - (((~i) & s4) | ((~s4) & i)));
            s3 = (s3 & 1) + (s3 | 1);
        }
        if (new String(iArr, 0, s3).equalsIgnoreCase(scheme)) {
            String path = uri.getPath();
            short sUU = (short) (Bf.UU() ^ (-30361));
            int[] iArr2 = new int["^\u0010\u001c\u0011\u001e\u001a\u0013\r\u0007\b\u0019\u0018\t\u0017P".length()];
            Xr xr2 = new Xr("^\u0010\u001c\u0011\u001e\u001a\u0013\r\u0007\b\u0019\u0018\t\u0017P");
            short s5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i2 = (sUU & s5) + (sUU | s5);
                iArr2[s5] = abstractC0283bUUU2.kj((i2 & iBj2) + (i2 | iBj2));
                s5 = (s5 & 1) + (s5 | 1);
            }
            return path.startsWith(new String(iArr2, 0, s5)) ? 1 : 0;
        }
        short sUU2 = (short) (Bf.UU() ^ (-14958));
        int[] iArr3 = new int[",(:&".length()];
        Xr xr3 = new Xr(",(:&");
        int i3 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            int i4 = sUU2 + sUU2;
            int i5 = (i4 & i3) + (i4 | i3);
            while (iBj3 != 0) {
                int i6 = i5 ^ iBj3;
                iBj3 = (i5 & iBj3) << 1;
                i5 = i6;
            }
            iArr3[i3] = abstractC0283bUUU3.kj(i5);
            i3 = (i3 & 1) + (i3 | 1);
        }
        if (new String(iArr3, 0, i3).equalsIgnoreCase(scheme)) {
            return 4;
        }
        int iUU5 = C0478xe.UU();
        short s6 = (short) (((~(-9470)) & iUU5) | ((~iUU5) & (-9470)));
        int[] iArr4 = new int["'41.".length()];
        Xr xr4 = new Xr("'41.");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj4 = abstractC0283bUUU4.bj(iHm4);
            int i7 = (s6 | s7) & ((~s6) | (~s7));
            while (iBj4 != 0) {
                int i8 = i7 ^ iBj4;
                iBj4 = (i7 & iBj4) << 1;
                i7 = i8;
            }
            iArr4[s7] = abstractC0283bUUU4.kj(i7);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s7 ^ i9;
                i9 = (s7 & i9) << 1;
                s7 = i10 == true ? 1 : 0;
            }
        }
        if (new String(iArr4, 0, s7).equalsIgnoreCase(scheme)) {
            return 5;
        }
        short sUU3 = (short) (GZ.UU() ^ 32085);
        int iUU6 = GZ.UU();
        short s8 = (short) (((~6420) & iUU6) | ((~iUU6) & 6420));
        int[] iArr5 = new int["bmlgi".length()];
        Xr xr5 = new Xr("bmlgi");
        int i11 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj5 = abstractC0283bUUU5.bj(iHm5);
            short s9 = sUU3;
            int i12 = i11;
            while (i12 != 0) {
                int i13 = s9 ^ i12;
                i12 = (s9 & i12) << 1;
                s9 = i13 == true ? 1 : 0;
            }
            while (iBj5 != 0) {
                int i14 = s9 ^ iBj5;
                iBj5 = (s9 & iBj5) << 1;
                s9 = i14 == true ? 1 : 0;
            }
            iArr5[i11] = abstractC0283bUUU5.kj(s9 - s8);
            int i15 = 1;
            while (i15 != 0) {
                int i16 = i11 ^ i15;
                i15 = (i11 & i15) << 1;
                i11 = i16;
            }
        }
        if (new String(iArr5, 0, i11).equalsIgnoreCase(scheme)) {
            return 6;
        }
        int iUU7 = Xe.UU();
        return C0470xS.kU("\u0012\u0014'\"\u001f)\u001c\u001f%", (short) (((~(-3245)) & iUU7) | ((~iUU7) & (-3245)))).equalsIgnoreCase(scheme) ? 7 : -1;
    }

    private OpenForReadResult readDataUri(Uri uri) throws UnsupportedEncodingException {
        byte[] bytes;
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int iIndexOf = schemeSpecificPart.indexOf(44);
        if (iIndexOf == -1) {
            return null;
        }
        String strSubstring = schemeSpecificPart.substring(0, iIndexOf);
        short sUU = (short) (C0333iU.UU() ^ 21032);
        int iUU = C0333iU.UU();
        short s = (short) (((~30268) & iUU) | ((~iUU) & 30268));
        int[] iArr = new int["U".length()];
        Xr xr = new Xr("U");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & i) + (sUU | i);
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj) + s);
            i++;
        }
        String[] strArrSplit = strSubstring.split(new String(iArr, 0, i));
        String str = strArrSplit.length > 0 ? strArrSplit[0] : null;
        int i3 = 1;
        boolean z = false;
        int i4 = 1;
        while (i4 < strArrSplit.length) {
            int iUU2 = C0478xe.UU();
            if (C0470xS.bU("||\u0010\u0003TS", (short) ((iUU2 | (-10025)) & ((~iUU2) | (~(-10025))))).equalsIgnoreCase(strArrSplit[i4])) {
                z = true;
            }
            i4 = (i4 & 1) + (i4 | 1);
            z = z;
        }
        while (i3 != 0) {
            int i5 = iIndexOf ^ i3;
            i3 = (iIndexOf & i3) << 1;
            iIndexOf = i5;
        }
        String strSubstring2 = schemeSpecificPart.substring(iIndexOf);
        if (z) {
            bytes = Base64.decode(strSubstring2, 0);
        } else {
            short sUU2 = (short) (C0478xe.UU() ^ (-779));
            short sUU3 = (short) (C0478xe.UU() ^ (-26635));
            int[] iArr2 = new int["\b@g\u001c\u000e".length()];
            Xr xr2 = new Xr("\b@g\u001c\u000e");
            short s2 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                short s4 = sUU2;
                int i6 = sUU2;
                while (i6 != 0) {
                    int i7 = s4 ^ i6;
                    i6 = (s4 & i6) << 1;
                    s4 = i7 == true ? 1 : 0;
                }
                int i8 = s2 * sUU3;
                int i9 = (s4 & i8) + (s4 | i8);
                iArr2[s2] = abstractC0283bUUU2.kj((((~i9) & s3) | ((~s3) & i9)) + iBj2);
                int i10 = 1;
                while (i10 != 0) {
                    int i11 = s2 ^ i10;
                    i10 = (s2 & i10) << 1;
                    s2 = i11 == true ? 1 : 0;
                }
            }
            try {
                bytes = strSubstring2.getBytes(new String(iArr2, 0, s2));
            } catch (UnsupportedEncodingException unused) {
                bytes = strSubstring2.getBytes();
            }
        }
        return new OpenForReadResult(uri, new ByteArrayInputStream(bytes), str, bytes.length, null);
    }

    public void copyResource(Uri uri, Uri uri2) throws IOException {
        copyResource(openForRead(uri), openOutputStream(uri2));
    }

    public void copyResource(Uri uri, OutputStream outputStream) throws IOException {
        copyResource(openForRead(uri), outputStream);
    }

    public void copyResource(OpenForReadResult openForReadResult, OutputStream outputStream) throws IOException {
        assertBackgroundThread();
        try {
            InputStream inputStream = openForReadResult.inputStream;
            if ((inputStream instanceof FileInputStream) && (outputStream instanceof FileOutputStream)) {
                FileChannel channel = ((FileInputStream) openForReadResult.inputStream).getChannel();
                FileChannel channel2 = ((FileOutputStream) outputStream).getChannel();
                long j = openForReadResult.length;
                channel.position(openForReadResult.assetFd != null ? openForReadResult.assetFd.getStartOffset() : 0L);
                channel2.transferFrom(channel, 0L, j);
            } else {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStream.read(bArr, 0, 8192);
                    if (i <= 0) {
                        break;
                    } else {
                        outputStream.write(bArr, 0, i);
                    }
                }
            }
        } finally {
            openForReadResult.inputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
        }
    }

    public HttpURLConnection createHttpConnection(Uri uri) throws IOException {
        assertBackgroundThread();
        return (HttpURLConnection) new URL(uri.toString()).openConnection();
    }

    public String getMimeType(Uri uri) throws ProtocolException {
        switch (getUriType(uri)) {
            case 0:
            case 1:
                return getMimeTypeFromPath(uri.getPath());
            case 2:
            case 3:
                return this.contentResolver.getType(uri);
            case 4:
                return getDataUriMimeType(uri);
            case 5:
            case 6:
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
                    httpURLConnection.setDoInput(false);
                    short sUU = (short) (Xe.UU() ^ (-24146));
                    int[] iArr = new int["0,')".length()];
                    Xr xr = new Xr("0,')");
                    short s = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | s) & ((~sUU) | (~s))));
                        int i = 1;
                        while (i != 0) {
                            int i2 = s ^ i;
                            i = (s & i) << 1;
                            s = i2 == true ? 1 : 0;
                        }
                    }
                    httpURLConnection.setRequestMethod(new String(iArr, 0, s));
                    int iUU = Bf.UU();
                    String headerField = httpURLConnection.getHeaderField(LK.qU("J\u0015b\u0019T}2;\rr\u0018;", (short) (((~(-25160)) & iUU) | ((~iUU) & (-25160))), (short) (Bf.UU() ^ (-7031))));
                    if (headerField == null) {
                        return headerField;
                    }
                    int iUU2 = ZK.UU();
                    short s2 = (short) (((~29093) & iUU2) | ((~iUU2) & 29093));
                    int iUU3 = ZK.UU();
                    return headerField.split(C0368kv.BU("?", s2, (short) ((iUU3 | 7799) & ((~iUU3) | (~7799)))))[0];
                } catch (IOException unused) {
                    return null;
                }
            default:
                return null;
        }
    }

    public boolean isThreadCheckingEnabled() {
        return this.threadCheckingEnabled;
    }

    public File mapUriToFile(Uri uri) {
        assertBackgroundThread();
        int uriType = getUriType(uri);
        if (uriType == 0) {
            return new File(uri.getPath());
        }
        if (uriType != 2) {
            return null;
        }
        ContentResolver contentResolver = this.contentResolver;
        String[] strArr = LOCAL_FILE_PROJECTION;
        Cursor cursorQuery = contentResolver.query(uri, strArr, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            int columnIndex = cursorQuery.getColumnIndex(strArr[0]);
            if (columnIndex != -1 && cursorQuery.getCount() > 0) {
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(columnIndex);
                if (string != null) {
                    return new File(string);
                }
            }
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    public OpenForReadResult openForRead(Uri uri) throws IOException {
        return openForRead(uri, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v82, types: [int] */
    public OpenForReadResult openForRead(Uri uri, boolean z) throws IOException {
        InputStream inputStreamOpen;
        long jAvailable;
        if (!z) {
            assertBackgroundThread();
        }
        switch (getUriType(uri)) {
            case 0:
                FileInputStream fileInputStream = new FileInputStream(uri.getPath());
                return new OpenForReadResult(uri, fileInputStream, getMimeTypeFromPath(uri.getPath()), fileInputStream.getChannel().size(), null);
            case 1:
                String strSubstring = uri.getPath().substring(15);
                AssetFileDescriptor assetFileDescriptorOpenFd = null;
                try {
                    assetFileDescriptorOpenFd = this.assetManager.openFd(strSubstring);
                    inputStreamOpen = assetFileDescriptorOpenFd.createInputStream();
                    jAvailable = assetFileDescriptorOpenFd.getLength();
                } catch (FileNotFoundException unused) {
                    inputStreamOpen = this.assetManager.open(strSubstring);
                    jAvailable = inputStreamOpen.available();
                }
                return new OpenForReadResult(uri, inputStreamOpen, getMimeTypeFromPath(strSubstring), jAvailable, assetFileDescriptorOpenFd);
            case 2:
            case 3:
                String type = this.contentResolver.getType(uri);
                ContentResolver contentResolver = this.contentResolver;
                short sUU = (short) (ZK.UU() ^ 20625);
                int[] iArr = new int["!".length()];
                Xr xr = new Xr("!");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s = C0495yd.UU[i % C0495yd.UU.length];
                    short s2 = sUU;
                    int i2 = i;
                    while (i2 != 0) {
                        int i3 = s2 ^ i2;
                        i2 = (s2 & i2) << 1;
                        s2 = i3 == true ? 1 : 0;
                    }
                    iArr[i] = abstractC0283bUUU.kj(iBj - (s ^ s2));
                    i++;
                }
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, new String(iArr, 0, i));
                return new OpenForReadResult(uri, assetFileDescriptorOpenAssetFileDescriptor.createInputStream(), type, assetFileDescriptorOpenAssetFileDescriptor.getLength(), assetFileDescriptorOpenAssetFileDescriptor);
            case 4:
                OpenForReadResult dataUri = readDataUri(uri);
                if (dataUri != null) {
                    return dataUri;
                }
                break;
            case 5:
            case 6:
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
                int iUU = Xe.UU();
                short s3 = (short) (((~(-27315)) & iUU) | ((~iUU) & (-27315)));
                int iUU2 = Xe.UU();
                short s4 = (short) (((~(-14939)) & iUU2) | ((~iUU2) & (-14939)));
                int[] iArr2 = new int["mdr\n\u007f\u0003\nn\u001d\u0018\u0006\u0002>nj".length()];
                Xr xr2 = new Xr("mdr\n\u007f\u0003\nn\u001d\u0018\u0006\u0002>nj");
                short s5 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
                    int i4 = s5 * s4;
                    int i5 = s3;
                    while (i5 != 0) {
                        int i6 = i4 ^ i5;
                        i5 = (i4 & i5) << 1;
                        i4 = i6;
                    }
                    iArr2[s5] = abstractC0283bUUU2.kj(iBj2 - (((~i4) & s6) | ((~s6) & i4)));
                    s5 = (s5 & 1) + (s5 | 1);
                }
                String str = new String(iArr2, 0, s5);
                String strUU = C0470xS.UU("eyiq", (short) (qd.UU() ^ (-15940)));
                httpURLConnection.setRequestProperty(str, strUU);
                httpURLConnection.setDoInput(true);
                int iUU3 = qd.UU();
                String headerField = httpURLConnection.getHeaderField(ServiceConnectionC0361kT.XU("j\u0018\u0018\u001f\u0011\u001b\"[\u0004*\"\u0018", (short) ((iUU3 | (-23991)) & ((~iUU3) | (~(-23991)))), (short) (qd.UU() ^ (-20015))));
                if (headerField != null) {
                    int iUU4 = GZ.UU();
                    short s7 = (short) ((iUU4 | 23015) & ((~iUU4) | (~23015)));
                    int iUU5 = GZ.UU();
                    short s8 = (short) ((iUU5 | 16438) & ((~iUU5) | (~16438)));
                    int[] iArr3 = new int["(".length()];
                    Xr xr3 = new Xr("(");
                    short s9 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[s9] = abstractC0283bUUU3.kj(((s9 * s8) ^ s7) + abstractC0283bUUU3.bj(iHm3));
                        int i7 = 1;
                        while (i7 != 0) {
                            int i8 = s9 ^ i7;
                            i7 = (s9 & i7) << 1;
                            s9 = i8 == true ? 1 : 0;
                        }
                    }
                    headerField = headerField.split(new String(iArr3, 0, s9))[0];
                }
                return new OpenForReadResult(uri, strUU.equals(httpURLConnection.getContentEncoding()) ? new GZIPInputStream(httpURLConnection.getInputStream()) : httpURLConnection.getInputStream(), headerField, httpURLConnection.getContentLength(), null);
            case 7:
                if (this.pluginManager.getPlugin(uri.getHost()) != null) {
                    short sUU2 = (short) (qd.UU() ^ (-13529));
                    int[] iArr4 = new int["D_gXY]\u000ePMY\u0011]\bOGSHOG\u0001UQG\u0017{".length()];
                    Xr xr4 = new Xr("D_gXY]\u000ePMY\u0011]\bOGSHOG\u0001UQG\u0017{");
                    int i9 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj3 = abstractC0283bUUU4.bj(iHm4);
                        int i10 = sUU2 + sUU2;
                        int i11 = (i10 & sUU2) + (i10 | sUU2) + i9;
                        while (iBj3 != 0) {
                            int i12 = i11 ^ iBj3;
                            iBj3 = (i11 & iBj3) << 1;
                            i11 = i12;
                        }
                        iArr4[i9] = abstractC0283bUUU4.kj(i11);
                        i9++;
                    }
                    throw new FileNotFoundException(new String(iArr4, 0, i9) + uri);
                }
                int iUU6 = Bf.UU();
                short s10 = (short) ((iUU6 | (-3181)) & ((~iUU6) | (~(-3181))));
                int[] iArr5 = new int["jaw}\n4\u0017:iFI!mp\u001e*qGY\u001a\n\u0014~qA\u0007".length()];
                Xr xr5 = new Xr("jaw}\n4\u0017:iFI!mp\u001e*qGY\u001a\n\u0014~qA\u0007");
                int i13 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj4 = abstractC0283bUUU5.bj(iHm5);
                    short s11 = C0495yd.UU[i13 % C0495yd.UU.length];
                    int i14 = (s10 & s10) + (s10 | s10);
                    int i15 = i13;
                    while (i15 != 0) {
                        int i16 = i14 ^ i15;
                        i15 = (i14 & i15) << 1;
                        i14 = i16;
                    }
                    int i17 = ((~i14) & s11) | ((~s11) & i14);
                    iArr5[i13] = abstractC0283bUUU5.kj((i17 & iBj4) + (i17 | iBj4));
                    i13++;
                }
                throw new FileNotFoundException(new String(iArr5, 0, i13) + uri);
        }
        int iUU7 = Bf.UU();
        throw new FileNotFoundException(ServiceConnectionC0361kT.gU("^ZP&ssw\"tuonlno_]\u0018Yo\u00157bdU_eO?Q^Y^ZJK&TL\u001c\u0001", (short) ((iUU7 | (-14179)) & ((~iUU7) | (~(-14179))))) + uri);
    }

    public OutputStream openOutputStream(Uri uri) throws IOException {
        return openOutputStream(uri, false);
    }

    public OutputStream openOutputStream(Uri uri, boolean z) throws IOException {
        String strUU;
        assertBackgroundThread();
        int uriType = getUriType(uri);
        if (uriType == 0) {
            File file = new File(uri.getPath());
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            return new FileOutputStream(file, z);
        }
        if (uriType != 2 && uriType != 3) {
            int iUU = qd.UU();
            throw new FileNotFoundException(C0317gZ.KU("'#\u0019n<<@j=>87578(&`\"8]\u007f+-\u001e(.\u0018\b\u001a'\"'#\u0013\u0014n\u001d\u0015dI", (short) (((~(-5423)) & iUU) | ((~iUU) & (-5423)))) + uri);
        }
        ContentResolver contentResolver = this.contentResolver;
        if (z) {
            short sUU = (short) (ZK.UU() ^ 18484);
            int[] iArr = new int["\u001c\u0007".length()];
            Xr xr = new Xr("\u001c\u0007");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = (sUU | i) & ((~sUU) | (~i));
                iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
                i++;
            }
            strUU = new String(iArr, 0, i);
        } else {
            strUU = C0290cX.uU("\t", (short) (ZK.UU() ^ 11911), (short) (ZK.UU() ^ 14601));
        }
        return contentResolver.openAssetFileDescriptor(uri, strUU).createOutputStream();
    }

    public String remapPath(String str) {
        return remapUri(Uri.fromFile(new File(str))).getPath();
    }

    public Uri remapUri(Uri uri) {
        assertNonRelative(uri);
        Uri uriRemapUri = this.pluginManager.remapUri(uri);
        return uriRemapUri != null ? uriRemapUri : uri;
    }

    public void setThreadCheckingEnabled(boolean z) {
        this.threadCheckingEnabled = z;
    }
}
