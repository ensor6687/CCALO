package org.apache.cordova.filetransfer;

import android.net.Uri;
import android.webkit.CookieManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.zxing.pdf417.PDF417Common;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import org.apache.cordova.AllowList;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaResourceApi;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginManager;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.LX;
import qe.Lq;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class FileTransfer extends CordovaPlugin {
    public static int ABORTED_ERR = 4;
    private static final String BOUNDARY;
    public static int CONNECTION_ERR = 3;
    public static int FILE_NOT_FOUND_ERR = 1;
    public static int INVALID_URL_ERR = 2;
    private static final String LINE_END;
    private static final String LINE_START;
    private static final String LOG_TAG;
    private static final int MAX_BUFFER_SIZE = 16384;
    public static int NOT_MODIFIED_ERR = 5;
    public static HashMap<String, RequestContext> activeRequests = null;

    /* renamed from: org.apache.cordova.filetransfer.FileTransfer$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ RequestContext val$context;

        public AnonymousClass3(RequestContext requestContext) {
            this.val$context = requestContext;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v28, types: [int] */
        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.val$context) {
                File file = this.val$context.targetFile;
                if (file != null) {
                    file.delete();
                }
                this.val$context.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, FileTransfer.createFileTransferError(FileTransfer.ABORTED_ERR, this.val$context.source, this.val$context.target, null, -1, null)));
                this.val$context.aborted = true;
                if (this.val$context.connection != null) {
                    try {
                        this.val$context.connection.disconnect();
                    } catch (Exception e) {
                        int iUU = GZ.UU();
                        short s = (short) ((iUU | 2747) & ((~iUU) | (~2747)));
                        int iUU2 = GZ.UU();
                        short s2 = (short) ((iUU2 | 9743) & ((~iUU2) | (~9743)));
                        int[] iArr = new int["9l\bo2%]Q>RV[".length()];
                        Xr xr = new Xr("9l\bo2%]Q>RV[");
                        short s3 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                            int i = s3 * s2;
                            int i2 = s;
                            while (i2 != 0) {
                                int i3 = i ^ i2;
                                i2 = (i & i2) << 1;
                                i = i3;
                            }
                            iArr[s3] = abstractC0283bUUU.kj(iBj - (s4 ^ i));
                            s3 = (s3 & 1) + (s3 | 1);
                        }
                        String str = new String(iArr, 0, s3);
                        int iUU3 = qd.UU();
                        LOG.e(str, C0470xS.UU("\u007f\u007fkwttsc\b';+1iB;?90B@GA8t<FJx@<P>J~EYEHTYOVV", (short) (((~(-8886)) & iUU3) | ((~iUU3) & (-8886)))), e);
                    }
                }
            }
        }
    }

    public static class ExposedGZIPInputStream extends GZIPInputStream {
        public ExposedGZIPInputStream(InputStream inputStream) throws IOException {
            super(inputStream);
        }

        public Inflater getInflater() {
            return this.inf;
        }
    }

    public static final class RequestContext {
        boolean aborted;
        CallbackContext callbackContext;
        HttpURLConnection connection;
        String source;
        String target;
        File targetFile;

        RequestContext(String str, String str2, CallbackContext callbackContext) {
            this.source = str;
            this.target = str2;
            this.callbackContext = callbackContext;
        }

        void sendPluginResult(PluginResult pluginResult) {
            synchronized (this) {
                if (!this.aborted) {
                    this.callbackContext.sendPluginResult(pluginResult);
                }
            }
        }
    }

    public static class SimpleTrackingInputStream extends TrackingInputStream {
        private long bytesRead;

        public SimpleTrackingInputStream(InputStream inputStream) {
            super(inputStream);
            this.bytesRead = 0L;
        }

        private int updateBytesRead(int i) {
            if (i != -1) {
                long j = this.bytesRead;
                long j2 = i;
                while (j2 != 0) {
                    long j3 = j ^ j2;
                    j2 = (j & j2) << 1;
                    j = j3;
                }
                this.bytesRead = j;
            }
            return i;
        }

        @Override // org.apache.cordova.filetransfer.FileTransfer.TrackingInputStream
        public long getTotalRawBytesRead() {
            return this.bytesRead;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            return updateBytesRead(super.read());
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            return updateBytesRead(super.read(bArr, i, i2));
        }
    }

    public static class TrackingGZIPInputStream extends TrackingInputStream {
        private ExposedGZIPInputStream gzin;

        public TrackingGZIPInputStream(ExposedGZIPInputStream exposedGZIPInputStream) throws IOException {
            super(exposedGZIPInputStream);
            this.gzin = exposedGZIPInputStream;
        }

        @Override // org.apache.cordova.filetransfer.FileTransfer.TrackingInputStream
        public long getTotalRawBytesRead() {
            return this.gzin.getInflater().getBytesRead();
        }
    }

    public static abstract class TrackingInputStream extends FilterInputStream {
        public TrackingInputStream(InputStream inputStream) {
            super(inputStream);
        }

        public abstract long getTotalRawBytesRead();
    }

    /* renamed from: -$$Nest$mgetCookies, reason: not valid java name */
    static /* bridge */ /* synthetic */ String m2083$$Nest$mgetCookies(FileTransfer fileTransfer, String str) throws NoSuchMethodException, SecurityException {
        String str2;
        Class<?> cls = fileTransfer.webView.getClass();
        boolean z = false;
        int iUU = qd.UU();
        short s = (short) ((iUU | (-18406)) & ((~iUU) | (~(-18406))));
        int[] iArr = new int["/,:\b32-*%\f\u001f+\u001d\"\u001f+".length()];
        Xr xr = new Xr("/,:\b32-*%\f\u001f+\u001d\"\u001f+");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(s2 + iBj);
            i++;
        }
        try {
            Method method = cls.getMethod(new String(iArr, 0, i), new Class[0]);
            Class<?> returnType = method.getReturnType();
            int iUU2 = Bf.UU();
            short s3 = (short) (((~(-7309)) & iUU2) | ((~iUU2) & (-7309)));
            int[] iArr2 = new int["\u0007\u0004\u0012_\u000b\n\u0005\u0002|".length()];
            Xr xr2 = new Xr("\u0007\u0004\u0012_\u000b\n\u0005\u0002|");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = s3;
                int i5 = s3;
                while (i5 != 0) {
                    int i6 = s4 ^ i5;
                    i5 = (s4 & i5) << 1;
                    s4 = i6 == true ? 1 : 0;
                }
                int i7 = (s4 & i4) + (s4 | i4);
                iArr2[i4] = abstractC0283bUUU2.kj((i7 & iBj2) + (i7 | iBj2));
                i4++;
            }
            str2 = (String) returnType.getMethod(new String(iArr2, 0, i4), String.class).invoke(returnType.cast(method.invoke(fileTransfer.webView, new Object[0])), str);
            z = true;
        } catch (ClassCastException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            str2 = null;
        }
        return (z || CookieManager.getInstance() == null) ? str2 : CookieManager.getInstance().getCookie(str);
    }

    /* renamed from: -$$Nest$sfgetactiveRequests, reason: not valid java name */
    static /* bridge */ /* synthetic */ HashMap m2084$$Nest$sfgetactiveRequests() {
        return activeRequests;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v53, types: [int] */
    /* JADX WARN: Type inference failed for: r0v61, types: [int] */
    /* renamed from: -$$Nest$smaddHeadersToRequest, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2085$$Nest$smaddHeadersToRequest(URLConnection uRLConnection, JSONObject jSONObject) {
        String strQU = C0300eb.QU(":<9T\u0015\u0012\u000e<_\u001d*A\u0016", (short) (KK.UU() ^ (-32716)));
        int iUU = C0333iU.UU();
        short s = (short) (((~PDF417Common.MAX_CODEWORDS_IN_BARCODE) & iUU) | ((~iUU) & PDF417Common.MAX_CODEWORDS_IN_BARCODE));
        int iUU2 = C0333iU.UU();
        short s2 = (short) ((iUU2 | 32316) & ((~iUU2) | (~32316)));
        int[] iArr = new int["\f\"X".length()];
        Xr xr = new Xr("\f\"X");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s + s3;
            iArr[s3] = abstractC0283bUUU.kj(((i & iBj) + (i | iBj)) - s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str = new String(iArr, 0, s3);
        int iUU3 = GZ.UU();
        String strKU = C0470xS.kU(".A", (short) (((~15398) & iUU3) | ((~iUU3) & 15398)));
        int iUU4 = Bf.UU();
        short s4 = (short) (((~(-21210)) & iUU4) | ((~iUU4) & (-21210)));
        short sUU = (short) (Bf.UU() ^ (-32420));
        int[] iArr2 = new int[JWKParameterNames.ELLIPTIC_CURVE_Y_COORDINATE.length()];
        Xr xr2 = new Xr(JWKParameterNames.ELLIPTIC_CURVE_Y_COORDINATE);
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i2 = s4 + s5;
            int i3 = (i2 & iBj2) + (i2 | iBj2);
            int i4 = sUU;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            iArr2[s5] = abstractC0283bUUU2.kj(i3);
            s5 = (s5 & 1) + (s5 | 1);
        }
        String str2 = new String(iArr2, 0, s5);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                String strReplaceAll = string.replaceAll(strKU, "").replaceAll(str, "");
                short sUU2 = (short) (C0478xe.UU() ^ (-6577));
                int[] iArr3 = new int["L".length()];
                Xr xr3 = new Xr("L");
                int i6 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[i6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU2 + sUU2) + i6));
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = i6 ^ i7;
                        i7 = (i6 & i7) << 1;
                        i6 = i8;
                    }
                }
                String strReplaceAll2 = strReplaceAll.replaceAll(new String(iArr3, 0, i6), "").replaceAll(strQU, "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(string);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                    jSONArrayOptJSONArray.put(jSONObject.getString(string).replaceAll(str, str2).replaceAll(strKU, str2).replaceAll(strQU, str2));
                }
                uRLConnection.setRequestProperty(strReplaceAll2, jSONArrayOptJSONArray.getString(0));
                for (int i9 = 1; i9 < jSONArrayOptJSONArray.length(); i9 = (i9 & 1) + (i9 | 1)) {
                    uRLConnection.addRequestProperty(string, jSONArrayOptJSONArray.getString(i9));
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Throwable] */
    /* renamed from: -$$Nest$smcreateFileTransferError, reason: not valid java name */
    static /* bridge */ /* synthetic */ JSONObject m2087$$Nest$smcreateFileTransferError(int i, String str, String str2, URLConnection uRLConnection, Throwable th) {
        StringBuilder sb = new StringBuilder();
        int responseCode = 0;
        String string = null;
        if (uRLConnection != null) {
            try {
                if (uRLConnection instanceof HttpURLConnection) {
                    responseCode = ((HttpURLConnection) uRLConnection).getResponseCode();
                    InputStream errorStream = ((HttpURLConnection) uRLConnection).getErrorStream();
                    if (errorStream != null) {
                        short sUU = (short) (qd.UU() ^ (-22004));
                        int iUU = qd.UU();
                        short s = (short) (((~(-16617)) & iUU) | ((~iUU) & (-16617)));
                        int[] iArr = new int["\u0018\u001a\u000f]\\".length()];
                        Xr xr = new Xr("\u0018\u001a\u000f]\\");
                        short s2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                            short s4 = sUU;
                            int i2 = sUU;
                            while (i2 != 0) {
                                int i3 = s4 ^ i2;
                                i2 = (s4 & i2) << 1;
                                s4 = i3 == true ? 1 : 0;
                            }
                            int i4 = s4 + (s2 * s);
                            iArr[s2] = abstractC0283bUUU.kj(((s3 | i4) & ((~s3) | (~i4))) + iBj);
                            int i5 = 1;
                            while (i5 != 0) {
                                int i6 = s2 ^ i5;
                                i5 = (s2 & i5) << 1;
                                s2 = i6 == true ? 1 : 0;
                            }
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, new String(iArr, 0, s2)));
                        try {
                            String line = bufferedReader.readLine();
                            while (line != null) {
                                sb.append(line);
                                line = bufferedReader.readLine();
                                if (line != null) {
                                    sb.append('\n');
                                }
                            }
                            string = sb.toString();
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                short sUU2 = (short) (qd.UU() ^ (-8278));
                                int[] iArr2 = new int["\u001e@B:(E3?SECO".length()];
                                Xr xr2 = new Xr("\u001e@B:(E3?SECO");
                                short s5 = 0;
                                while (xr2.zm()) {
                                    int iHm2 = xr2.hm();
                                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                    iArr2[s5] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((sUU2 | s5) & ((~sUU2) | (~s5))));
                                    int i7 = 1;
                                    while (i7 != 0) {
                                        int i8 = s5 ^ i7;
                                        i7 = (s5 & i7) << 1;
                                        s5 = i8 == true ? 1 : 0;
                                    }
                                }
                                new String(iArr2, 0, s5);
                                int iUU2 = Bf.UU();
                                LK.qU("\u0001\u001fn\u007fR\u0014+=\u001c0t\u000eV#\u001b;\u000b\u001b:\u0002RS6K\u0019Yl\rQfpK'8\u0006L__.B\t\u001b{\u0005Zm|", (short) ((iUU2 | (-17115)) & ((~iUU2) | (~(-17115)))), (short) (Bf.UU() ^ (-6817)));
                                int i9 = LOG.LOGLEVEL;
                                return createFileTransferError(i, str, str2, string, Integer.valueOf(responseCode), th);
                            }
                        } catch (Throwable th3) {
                            bufferedReader.close();
                            throw th3;
                        }
                    }
                }
            } catch (Throwable th4) {
            }
        }
        return createFileTransferError(i, str, str2, string, Integer.valueOf(responseCode), th);
    }

    /* renamed from: -$$Nest$smgetInputStream, reason: not valid java name */
    static /* bridge */ /* synthetic */ TrackingInputStream m2088$$Nest$smgetInputStream(URLConnection uRLConnection) {
        return getInputStream(uRLConnection);
    }

    /* renamed from: -$$Nest$smsafeClose, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2089$$Nest$smsafeClose(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    static {
        int iUU = Bf.UU();
        short s = (short) (((~(-27290)) & iUU) | ((~iUU) & (-27290)));
        int iUU2 = Bf.UU();
        LOG_TAG = C0368kv.BU("/SWQA`P^dXXf", s, (short) (((~(-28094)) & iUU2) | ((~iUU2) & (-28094))));
        int iUU3 = qd.UU();
        LINE_START = QS.PU("\u0019\u0018", (short) (((~(-19292)) & iUU3) | ((~iUU3) & (-19292))));
        int iUU4 = C0333iU.UU();
        LINE_END = Lq.xU("0]", (short) (((~27423) & iUU4) | ((~iUU4) & 27423)));
        short sUU = (short) (C0333iU.UU() ^ 2490);
        int iUU5 = C0333iU.UU();
        short s2 = (short) ((iUU5 | 437) & ((~iUU5) | (~437)));
        int[] iArr = new int["~\u0012oT\u0003".length()];
        Xr xr = new Xr("~\u0012oT\u0003");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s3 % C0495yd.UU.length] ^ ((s3 * s2) + sUU)));
            int i = 1;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
        }
        BOUNDARY = new String(iArr, 0, s3);
        activeRequests = new HashMap<>();
    }

    private void abort(String str) {
        RequestContext requestContextRemove;
        synchronized (activeRequests) {
            requestContextRemove = activeRequests.remove(str);
        }
        if (requestContextRemove != null) {
            this.f221cordova.getThreadPool().execute(new AnonymousClass3(requestContextRemove));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    private static void addHeadersToRequest(URLConnection uRLConnection, JSONObject jSONObject) {
        int iUU = Bf.UU();
        String strUU = C0470xS.UU("6:9V\u0011\u0010\u000e>[\u001b*C\u0012", (short) (((~(-28704)) & iUU) | ((~iUU) & (-28704))));
        short sUU = (short) (C0478xe.UU() ^ (-3822));
        int iUU2 = C0478xe.UU();
        short s = (short) ((iUU2 | (-2715)) & ((~iUU2) | (~(-2715))));
        int[] iArr = new int["\u00180h".length()];
        Xr xr = new Xr("\u00180h");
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
            int i4 = iBj - s2;
            int i5 = s;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i ^ i7;
                i7 = (i & i7) << 1;
                i = i8;
            }
        }
        String str = new String(iArr, 0, i);
        int iUU3 = GZ.UU();
        short s3 = (short) (((~29231) & iUU3) | ((~iUU3) & 29231));
        short sUU2 = (short) (GZ.UU() ^ 20177);
        int[] iArr2 = new int["Gu".length()];
        Xr xr2 = new Xr("Gu");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i9 = (s4 * sUU2) ^ s3;
            while (iBj2 != 0) {
                int i10 = i9 ^ iBj2;
                iBj2 = (i9 & iBj2) << 1;
                i9 = i10;
            }
            iArr2[s4] = abstractC0283bUUU2.kj(i9);
            s4 = (s4 & 1) + (s4 | 1);
        }
        String str2 = new String(iArr2, 0, s4);
        int iUU4 = C0478xe.UU();
        short s5 = (short) (((~(-29844)) & iUU4) | ((~iUU4) & (-29844)));
        int[] iArr3 = new int["(".length()];
        Xr xr3 = new Xr("(");
        int i11 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s6 = C0495yd.UU[i11 % C0495yd.UU.length];
            short s7 = s5;
            int i12 = i11;
            while (i12 != 0) {
                int i13 = s7 ^ i12;
                i12 = (s7 & i12) << 1;
                s7 = i13 == true ? 1 : 0;
            }
            iArr3[i11] = abstractC0283bUUU3.kj(iBj3 - ((s6 | s7) & ((~s6) | (~s7))));
            i11 = (i11 & 1) + (i11 | 1);
        }
        String str3 = new String(iArr3, 0, i11);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                String strReplaceAll = string.replaceAll(str2, "").replaceAll(str, "");
                int iUU5 = ZK.UU();
                String strReplaceAll2 = strReplaceAll.replaceAll(ServiceConnectionC0361kT.gU("&", (short) ((iUU5 | 22556) & ((~iUU5) | (~22556)))), "").replaceAll(strUU, "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(string);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                    jSONArrayOptJSONArray.put(jSONObject.getString(string).replaceAll(str, str3).replaceAll(str2, str3).replaceAll(strUU, str3));
                }
                uRLConnection.setRequestProperty(strReplaceAll2, jSONArrayOptJSONArray.getString(0));
                for (int i14 = 1; i14 < jSONArrayOptJSONArray.length(); i14++) {
                    uRLConnection.addRequestProperty(string, jSONArrayOptJSONArray.getString(i14));
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    public static JSONObject createFileTransferError(int i, String str, String str2, String str3, Integer num, Throwable th) throws JSONException {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            short sUU = (short) (Xe.UU() ^ (-9152));
            int[] iArr = new int["GRFF".length()];
            Xr xr = new Xr("GRFF");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i3 = (sUU & sUU) + (sUU | sUU);
                int i4 = i2;
                while (i4 != 0) {
                    int i5 = i3 ^ i4;
                    i4 = (i3 & i4) << 1;
                    i3 = i5;
                }
                iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                i2 = (i2 & 1) + (i2 | 1);
            }
            try {
                jSONObject2.put(new String(iArr, 0, i2), i);
                int iUU = Xe.UU();
                short s = (short) ((iUU | (-26482)) & ((~iUU) | (~(-26482))));
                int[] iArr2 = new int["\u001d\u001a!\u001f\u0011\u0014".length()];
                Xr xr2 = new Xr("\u001d\u001a!\u001f\u0011\u0014");
                int i6 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[i6] = abstractC0283bUUU2.kj((((~i6) & s) | ((~s) & i6)) + abstractC0283bUUU2.bj(iHm2));
                    i6 = (i6 & 1) + (i6 | 1);
                }
                jSONObject2.put(new String(iArr2, 0, i6), str);
                jSONObject2.put(C0290cX.uU("G3C74B", (short) (GZ.UU() ^ 14755), (short) (GZ.UU() ^ 27240)), str2);
                if (str3 != null) {
                    int iUU2 = Bf.UU();
                    short s2 = (short) ((iUU2 | (-31518)) & ((~iUU2) | (~(-31518))));
                    int[] iArr3 = new int["#1'=".length()];
                    Xr xr3 = new Xr("#1'=");
                    int i7 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int i8 = (s2 & s2) + (s2 | s2);
                        iArr3[i7] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (((i8 & s2) + (i8 | s2)) + i7));
                        int i9 = 1;
                        while (i9 != 0) {
                            int i10 = i7 ^ i9;
                            i9 = (i7 & i9) << 1;
                            i7 = i10;
                        }
                    }
                    jSONObject2.put(new String(iArr3, 0, i7), str3);
                }
                if (num != null) {
                    short sUU2 = (short) (GZ.UU() ^ 18612);
                    int iUU3 = GZ.UU();
                    jSONObject2.put(C0388nq.GU("]hgbPccOaa^", sUU2, (short) (((~21901) & iUU3) | ((~iUU3) & 21901))), num);
                }
                if (th == null) {
                    return jSONObject2;
                }
                String message = th.getMessage();
                if (message == null || "".equals(message)) {
                    message = th.toString();
                }
                short sUU3 = (short) (Xe.UU() ^ (-26699));
                int[] iArr4 = new int["\t\u001d\t\f\u0018\u001d\u0013\u001a\u001a".length()];
                Xr xr4 = new Xr("\t\u001d\t\f\u0018\u001d\u0013\u001a\u001a");
                short s3 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj2 = abstractC0283bUUU4.bj(iHm4);
                    short s4 = sUU3;
                    int i11 = sUU3;
                    while (i11 != 0) {
                        int i12 = s4 ^ i11;
                        i11 = (s4 & i11) << 1;
                        s4 = i12 == true ? 1 : 0;
                    }
                    iArr4[s3] = abstractC0283bUUU4.kj(iBj2 - (s4 + s3));
                    int i13 = 1;
                    while (i13 != 0) {
                        int i14 = s3 ^ i13;
                        i13 = (s3 & i13) << 1;
                        s3 = i14 == true ? 1 : 0;
                    }
                }
                jSONObject2.put(new String(iArr4, 0, s3), message);
                return jSONObject2;
            } catch (JSONException e) {
                e = e;
                jSONObject = jSONObject2;
                int iUU4 = qd.UU();
                short s5 = (short) (((~(-24464)) & iUU4) | ((~iUU4) & (-24464)));
                int iUU5 = qd.UU();
                short s6 = (short) (((~(-22189)) & iUU5) | ((~iUU5) & (-22189)));
                int[] iArr5 = new int["*Yxt\u0014 znk\u0002+s".length()];
                Xr xr5 = new Xr("*Yxt\u0014 znk\u0002+s");
                short s7 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj3 = abstractC0283bUUU5.bj(iHm5);
                    short s8 = C0495yd.UU[s7 % C0495yd.UU.length];
                    short s9 = s5;
                    int i15 = s5;
                    while (i15 != 0) {
                        int i16 = s9 ^ i15;
                        i15 = (s9 & i15) << 1;
                        s9 = i16 == true ? 1 : 0;
                    }
                    int i17 = s7 * s6;
                    while (i17 != 0) {
                        int i18 = s9 ^ i17;
                        i17 = (s9 & i17) << 1;
                        s9 = i18 == true ? 1 : 0;
                    }
                    iArr5[s7] = abstractC0283bUUU5.kj(((s8 | s9) & ((~s8) | (~s9))) + iBj3);
                    s7 = (s7 & 1) + (s7 | 1);
                }
                LOG.e(new String(iArr5, 0, s7), e.getMessage(), e);
                return jSONObject;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    private static JSONObject createFileTransferError(int i, String str, String str2, URLConnection uRLConnection, Throwable th) {
        StringBuilder sb = new StringBuilder();
        int responseCode = 0;
        String string = null;
        if (uRLConnection != null) {
            try {
                if (uRLConnection instanceof HttpURLConnection) {
                    responseCode = ((HttpURLConnection) uRLConnection).getResponseCode();
                    InputStream errorStream = ((HttpURLConnection) uRLConnection).getErrorStream();
                    if (errorStream != null) {
                        short sUU = (short) (GZ.UU() ^ 8426);
                        int[] iArr = new int["MK@&4".length()];
                        Xr xr = new Xr("MK@&4");
                        short s = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[s] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | s) & ((~sUU) | (~s))));
                            s = (s & 1) + (s | 1);
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, new String(iArr, 0, s)));
                        try {
                            String line = bufferedReader.readLine();
                            while (line != null) {
                                sb.append(line);
                                line = bufferedReader.readLine();
                                if (line != null) {
                                    sb.append('\n');
                                }
                            }
                            string = sb.toString();
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                int iUU = Xe.UU();
                                short s2 = (short) (((~(-4089)) & iUU) | ((~iUU) & (-4089)));
                                int iUU2 = Xe.UU();
                                LK.qU("a\u0014\u000bMO5\u001a\u0006\u000f+-\u0014", s2, (short) ((iUU2 | (-24626)) & ((~iUU2) | (~(-24626)))));
                                int iUU3 = C0478xe.UU();
                                C0368kv.BU("},-+/]&%56,2,e\u000f\u001c\u001d\u001aj?A/CEDq6C9;v>KIH{@MMNFEWMTT\u0015", (short) (((~(-11558)) & iUU3) | ((~iUU3) & (-11558))), (short) (C0478xe.UU() ^ (-16698)));
                                int i2 = LOG.LOGLEVEL;
                                return createFileTransferError(i, str, str2, string, Integer.valueOf(responseCode), th);
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th3) {
            }
        }
        return createFileTransferError(i, str, str2, string, Integer.valueOf(responseCode), th);
    }

    private void download(final String str, final String str2, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        short sUU = (short) (C0478xe.UU() ^ (-27934));
        int[] iArr = new int["\u0019;=5#@.:>0.:".length()];
        Xr xr = new Xr("\u0019;=5#@.:>0.:");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU) + sUU + i;
            iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            i++;
        }
        String str3 = new String(iArr, 0, i);
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 26272) & ((~iUU) | (~26272)));
        int[] iArr2 = new int["\u0005`6\t\u00066Pz\u0016".length()];
        Xr xr2 = new Xr("\u0005`6\t\u00066Pz\u0016");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s2 = C0495yd.UU[i3 % C0495yd.UU.length];
            int i4 = (s & s) + (s | s);
            int i5 = i3;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            int i7 = s2 ^ i4;
            while (iBj2 != 0) {
                int i8 = i7 ^ iBj2;
                iBj2 = (i7 & iBj2) << 1;
                i7 = i8;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(i7);
            i3++;
        }
        StringBuilder sbAppend = new StringBuilder(new String(iArr2, 0, i3)).append(str);
        int iUU2 = GZ.UU();
        short s3 = (short) (((~26426) & iUU2) | ((~iUU2) & 26426));
        int iUU3 = GZ.UU();
        short s4 = (short) (((~14393) & iUU3) | ((~iUU3) & 14393));
        int[] iArr3 = new int["l)\u000f/".length()];
        Xr xr3 = new Xr("l)\u000f/");
        int i9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s5 = C0495yd.UU[i9 % C0495yd.UU.length];
            int i10 = (i9 * s4) + s3;
            iArr3[i9] = abstractC0283bUUU3.kj(iBj3 - (((~i10) & s5) | ((~s5) & i10)));
            i9++;
        }
        LOG.d(str3, sbAppend.append(new String(iArr3, 0, i9)).append(str2).toString());
        final CordovaResourceApi resourceApi = this.webView.getResourceApi();
        final String string = jSONArray.getString(3);
        final JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(4);
        final Uri uriRemapUri = resourceApi.remapUri(Uri.parse(str));
        int uriType = CordovaResourceApi.getUriType(uriRemapUri);
        final boolean z = (uriType == 6 || uriType == 5) ? false : true;
        if (uriType == -1) {
            JSONObject jSONObjectCreateFileTransferError = createFileTransferError(INVALID_URL_ERR, str, str2, null, 0, null);
            short sUU2 = (short) (C0478xe.UU() ^ (-14531));
            int[] iArr4 = new int["\u0005)-'\u00176&4:..<".length()];
            Xr xr4 = new Xr("\u0005)-'\u00176&4:..<");
            int i11 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                short s6 = sUU2;
                int i12 = i11;
                while (i12 != 0) {
                    int i13 = s6 ^ i12;
                    i12 = (s6 & i12) << 1;
                    s6 = i13 == true ? 1 : 0;
                }
                iArr4[i11] = abstractC0283bUUU4.kj(iBj4 - s6);
                int i14 = 1;
                while (i14 != 0) {
                    int i15 = i11 ^ i14;
                    i14 = (i11 & i14) << 1;
                    i11 = i15;
                }
            }
            String str4 = new String(iArr4, 0, i11);
            int iUU4 = GZ.UU();
            short s7 = (short) (((~260) & iUU4) | ((~iUU4) & 260));
            int iUU5 = GZ.UU();
            LOG.e(str4, ServiceConnectionC0361kT.XU("\u000e(.1-..25''c\u001a\u0018\u0010\u0002h", s7, (short) ((iUU5 | 20787) & ((~iUU5) | (~20787)))) + uriRemapUri);
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, jSONObjectCreateFileTransferError));
            return;
        }
        Boolean boolValueOf = z ? true : null;
        if (boolValueOf == null) {
            try {
                Class<?> cls = this.webView.getClass();
                int iUU6 = ZK.UU();
                short s8 = (short) (((~30941) & iUU6) | ((~iUU6) & 30941));
                int iUU7 = ZK.UU();
                boolValueOf = Boolean.valueOf(((AllowList) cls.getMethod(TL.JU("U!Ye i\u001e<l2e\u0010", s8, (short) (((~25809) & iUU7) | ((~iUU7) & 25809))), new Class[0]).invoke(this.webView, new Object[0])).isUrlAllowListed(str));
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        if (boolValueOf == null) {
            try {
                Class<?> cls2 = this.webView.getClass();
                int iUU8 = C0478xe.UU();
                PluginManager pluginManager = (PluginManager) cls2.getMethod(C0520zr.VU("8\nd*T)AH'GSL\u0011\u0013zg", (short) (((~(-10326)) & iUU8) | ((~iUU8) & (-10326)))), new Class[0]).invoke(this.webView, new Object[0]);
                Class<?> cls3 = pluginManager.getClass();
                int iUU9 = C0478xe.UU();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }
        if (Boolean.TRUE.equals(true)) {
            final RequestContext requestContext = new RequestContext(str, str2, callbackContext);
            synchronized (activeRequests) {
                activeRequests.put(string, requestContext);
            }
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.filetransfer.FileTransfer.2
                /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
                    	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
                    	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
                    	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
                    	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
                    	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
                    	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
                    */
                /* JADX WARN: Not initialized variable reg: 9, insn: 0x0914: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) != (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:341:0x0927 A[TRY_LEAVE], block:B:339:0x0914 */
                @Override // java.lang.Runnable
                public void run() {
                    /*
                        Method dump skipped, instructions count: 2371
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.filetransfer.FileTransfer.AnonymousClass2.run():void");
                }
            });
            return;
        }
        int iUU10 = Xe.UU();
        short s9 = (short) (((~(-26412)) & iUU10) | ((~iUU10) & (-26412)));
        int[] iArr5 = new int["\u000e02*\u00185#/3%#/".length()];
        Xr xr5 = new Xr("\u000e02*\u00185#/3%#/");
        int i16 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj5 = abstractC0283bUUU5.bj(iHm5);
            short s10 = s9;
            int i17 = s9;
            while (i17 != 0) {
                int i18 = s10 ^ i17;
                i17 = (s10 & i17) << 1;
                s10 = i18 == true ? 1 : 0;
            }
            int i19 = i16;
            while (i19 != 0) {
                int i20 = s10 ^ i19;
                i19 = (s10 & i19) << 1;
                s10 = i20 == true ? 1 : 0;
            }
            iArr5[i16] = abstractC0283bUUU5.kj((s10 & iBj5) + (s10 | iBj5));
            i16++;
        }
        String str5 = new String(iArr5, 0, i16);
        int iUU11 = Bf.UU();
        StringBuilder sbAppend2 = new StringBuilder(C0300eb.QU("\u000f*3/\u001b\u001cY\u000e\u0006~U\u001e#N   J\u0017\u001bG\u001e\u0012\u0012\u0018\bE\u0011\t\u0012\u0016Z{\u0002", (short) ((iUU11 | (-5587)) & ((~iUU11) | (~(-5587)))))).append(str);
        int iUU12 = GZ.UU();
        LOG.w(str5, sbAppend2.append(C0290cX.uU(")", (short) (((~10964) & iUU12) | ((~iUU12) & 10964)), (short) (GZ.UU() ^ 13220))).toString());
        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, createFileTransferError(CONNECTION_ERR, str, str2, null, Integer.valueOf(TypedValues.Cycle.TYPE_CURVE_FIT), null)));
    }

    private static String getArgument(JSONArray jSONArray, int i, String str) {
        String strOptString;
        if (jSONArray.length() <= i || (strOptString = jSONArray.optString(i)) == null) {
            return str;
        }
        int iUU = Xe.UU();
        return C0470xS.kU("\u0002\n\u0002\u0003", (short) ((iUU | (-21332)) & ((~iUU) | (~(-21332))))).equals(strOptString) ? str : strOptString;
    }

    private String getCookies(String str) throws NoSuchMethodException, SecurityException {
        String str2;
        Class<?> cls = this.webView.getClass();
        boolean z = false;
        short sUU = (short) (KK.UU() ^ (-27869));
        short sUU2 = (short) (KK.UU() ^ (-17067));
        int[] iArr = new int["=:H\u0016A@;83\u001a-9+0-9".length()];
        Xr xr = new Xr("=:H\u0016A@;83\u001a-9+0-9");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(sUU + i + abstractC0283bUUU.bj(iHm) + sUU2);
            i++;
        }
        try {
            Method method = cls.getMethod(new String(iArr, 0, i), new Class[0]);
            Class<?> returnType = method.getReturnType();
            str2 = (String) returnType.getMethod(C0470xS.bU("|{\f[\t\n\u0007\u0006\u0003", (short) (Xe.UU() ^ (-24109))), String.class).invoke(returnType.cast(method.invoke(this.webView, new Object[0])), str);
            z = true;
        } catch (ClassCastException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            str2 = null;
        }
        return (z || CookieManager.getInstance() == null) ? str2 : CookieManager.getInstance().getCookie(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TrackingInputStream getInputStream(URLConnection uRLConnection) throws IOException {
        String contentEncoding = uRLConnection.getContentEncoding();
        if (contentEncoding != null) {
            int iUU = KK.UU();
            short s = (short) (((~(-2787)) & iUU) | ((~iUU) & (-2787)));
            int iUU2 = KK.UU();
            short s2 = (short) ((iUU2 | (-22950)) & ((~iUU2) | (~(-22950))));
            int[] iArr = new int["\u001dKRq".length()];
            Xr xr = new Xr("\u001dKRq");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i = (s & s) + (s | s);
                int i2 = s3 * s2;
                int i3 = C0495yd.UU[s3 % C0495yd.UU.length] ^ ((i & i2) + (i | i2));
                while (iBj != 0) {
                    int i4 = i3 ^ iBj;
                    iBj = (i3 & iBj) << 1;
                    i3 = i4;
                }
                iArr[s3] = abstractC0283bUUU.kj(i3);
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = s3 ^ i5;
                    i5 = (s3 & i5) << 1;
                    s3 = i6 == true ? 1 : 0;
                }
            }
            if (contentEncoding.equalsIgnoreCase(new String(iArr, 0, s3))) {
                return new TrackingGZIPInputStream(new ExposedGZIPInputStream(uRLConnection.getInputStream()));
            }
        }
        return new SimpleTrackingInputStream(uRLConnection.getInputStream());
    }

    private static void safeClose(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v200, types: [int] */
    /* JADX WARN: Type inference failed for: r0v212, types: [int] */
    /* JADX WARN: Type inference failed for: r0v237, types: [int] */
    /* JADX WARN: Type inference failed for: r0v255, types: [int] */
    private void upload(final String str, final String str2, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        int i;
        final boolean z;
        int iUU = C0478xe.UU();
        String strVU = uq.vU("[\u007f\u007fye\u0005p~\u0001tp~", (short) (((~(-8743)) & iUU) | ((~iUU) & (-8743))));
        short sUU = (short) (qd.UU() ^ (-4217));
        int iUU2 = qd.UU();
        LOG.d(strVU, LK.qU("QK4:!\u0013M", sUU, (short) ((iUU2 | (-20784)) & ((~iUU2) | (~(-20784))))) + str + C0368kv.BU("pFBs", (short) (GZ.UU() ^ 8370), (short) (GZ.UU() ^ 10095)) + str2);
        int iUU3 = qd.UU();
        final String argument = getArgument(jSONArray, 2, QS.PU("]_aY", (short) (((~(-573)) & iUU3) | ((~iUU3) & (-573)))));
        int iUU4 = GZ.UU();
        short s = (short) (((~10362) & iUU4) | ((~iUU4) & 10362));
        int[] iArr = new int["{(Pw\u000f5O\u001fq".length()];
        Xr xr = new Xr("{(Pw\u000f5O\u001fq");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
            int i3 = s + s;
            int i4 = i2;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            iArr[i2] = abstractC0283bUUU.kj((s2 ^ i3) + iBj);
            i2++;
        }
        final String argument2 = getArgument(jSONArray, 3, new String(iArr, 0, i2));
        short sUU2 = (short) (GZ.UU() ^ 3023);
        int iUU5 = GZ.UU();
        final String argument3 = getArgument(jSONArray, 4, LX.pU("2*P\nBq+\u0001\\\u000f", sUU2, (short) (((~30342) & iUU5) | ((~iUU5) & 30342))));
        JSONObject jSONObject = jSONArray.optJSONObject(5) == null ? new JSONObject() : jSONArray.optJSONObject(5);
        boolean z2 = jSONArray.optBoolean(7) || jSONArray.isNull(7);
        if (jSONArray.optJSONObject(8) == null) {
            short sUU3 = (short) (GZ.UU() ^ 15258);
            int[] iArr2 = new int["\u001f\u001d\u001a\u001e .0".length()];
            Xr xr2 = new Xr("\u001f\u001d\u001a\u001e .0");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (sUU3 + s3));
                int i6 = 1;
                while (i6 != 0) {
                    int i7 = s3 ^ i6;
                    i6 = (s3 & i6) << 1;
                    s3 = i7 == true ? 1 : 0;
                }
            }
            jSONObjectOptJSONObject = jSONObject.optJSONObject(new String(iArr2, 0, s3));
        } else {
            jSONObjectOptJSONObject = jSONArray.optJSONObject(8);
        }
        final String string = jSONArray.getString(9);
        short sUU4 = (short) (C0478xe.UU() ^ (-10193));
        int iUU6 = C0478xe.UU();
        short s4 = (short) ((iUU6 | (-17129)) & ((~iUU6) | (~(-17129))));
        int[] iArr3 = new int["..35".length()];
        Xr xr3 = new Xr("..35");
        int i8 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s5 = sUU4;
            int i9 = i8;
            while (i9 != 0) {
                int i10 = s5 ^ i9;
                i9 = (s5 & i9) << 1;
                s5 = i10 == true ? 1 : 0;
            }
            int i11 = iBj2 - s5;
            iArr3[i8] = abstractC0283bUUU3.kj((i11 & s4) + (i11 | s4));
            i8++;
        }
        final String argument4 = getArgument(jSONArray, 10, new String(iArr3, 0, i8));
        final CordovaResourceApi resourceApi = this.webView.getResourceApi();
        int iUU7 = C0478xe.UU();
        short s6 = (short) ((iUU7 | (-6147)) & ((~iUU7) | (~(-6147))));
        short sUU5 = (short) (C0478xe.UU() ^ (-14229));
        int[] iArr4 = new int["\nsP\u000bP8xL+_5\f".length()];
        Xr xr4 = new Xr("\nsP\u000bP8xL+_5\f");
        short s7 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            int i12 = s7 * sUU5;
            iArr4[s7] = abstractC0283bUUU4.kj((((~s6) & i12) | ((~i12) & s6)) + iBj3);
            s7 = (s7 & 1) + (s7 | 1);
        }
        String str3 = new String(iArr4, 0, s7);
        int iUU8 = C0478xe.UU();
        LOG.d(str3, C0520zr.VU("V.|_\u0013h\u0013\t\u0018", (short) (((~(-7262)) & iUU8) | ((~iUU8) & (-7262)))) + argument);
        int iUU9 = C0478xe.UU();
        String strGU = ServiceConnectionC0361kT.gU("v\u0019\u001b\u0013\u0001\u001e\f\u0018\u001c\u000e\f\u0018", (short) (((~(-26359)) & iUU9) | ((~iUU9) & (-26359))));
        short sUU6 = (short) (C0333iU.UU() ^ 16341);
        int[] iArr5 = new int["SUWO7ITK\u001f\u0004".length()];
        Xr xr5 = new Xr("SUWO7ITK\u001f\u0004");
        int i13 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            int i14 = sUU6 + sUU6;
            int i15 = i13;
            while (i15 != 0) {
                int i16 = i14 ^ i15;
                i15 = (i14 & i15) << 1;
                i14 = i16;
            }
            while (iBj4 != 0) {
                int i17 = i14 ^ iBj4;
                iBj4 = (i14 & iBj4) << 1;
                i14 = i17;
            }
            iArr5[i13] = abstractC0283bUUU5.kj(i14);
            i13++;
        }
        LOG.d(strGU, new String(iArr5, 0, i13) + argument2);
        int iUU10 = Bf.UU();
        String strQU = C0300eb.QU("\b*,$\u0012/\u001d)=/-9", (short) (((~(-18249)) & iUU10) | ((~iUU10) & (-18249))));
        short sUU7 = (short) (ZK.UU() ^ 21696);
        int iUU11 = ZK.UU();
        short s8 = (short) (((~26881) & iUU11) | ((~iUU11) & 26881));
        int[] iArr6 = new int["836-\u001b?5)|a".length()];
        Xr xr6 = new Xr("836-\u001b?5)|a");
        short s9 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            iArr6[s9] = abstractC0283bUUU6.kj((((sUU7 & s9) + (sUU7 | s9)) + abstractC0283bUUU6.bj(iHm6)) - s8);
            s9 = (s9 & 1) + (s9 | 1);
        }
        LOG.d(strQU, new String(iArr6, 0, s9) + argument3);
        short sUU8 = (short) (C0333iU.UU() ^ 28799);
        int[] iArr7 = new int["0TXRBaQ_eYYg".length()];
        Xr xr7 = new Xr("0TXRBaQ_eYYg");
        int i18 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            sUU8 = sUU8;
            int i19 = sUU8 + sUU8 + sUU8;
            int i20 = i18;
            while (i20 != 0) {
                int i21 = i19 ^ i20;
                i20 = (i19 & i20) << 1;
                i19 = i21;
            }
            iArr7[i18] = abstractC0283bUUU7.kj(iBj5 - i19);
            i18++;
        }
        String str4 = new String(iArr7, 0, i18);
        int iUU12 = KK.UU();
        short s10 = (short) ((iUU12 | (-25599)) & ((~iUU12) | (~(-25599))));
        short sUU9 = (short) (KK.UU() ^ (-2921));
        int[] iArr8 = new int["[K[ITY\u001f\u0004".length()];
        Xr xr8 = new Xr("[K[ITY\u001f\u0004");
        int i22 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj6 = abstractC0283bUUU8.bj(iHm8);
            short s11 = s10;
            int i23 = i22;
            while (i23 != 0) {
                int i24 = s11 ^ i23;
                i23 = (s11 & i23) << 1;
                s11 = i24 == true ? 1 : 0;
            }
            int i25 = (s11 & iBj6) + (s11 | iBj6);
            int i26 = sUU9;
            while (i26 != 0) {
                int i27 = i25 ^ i26;
                i26 = (i25 & i26) << 1;
                i25 = i27;
            }
            iArr8[i22] = abstractC0283bUUU8.kj(i25);
            i22 = (i22 & 1) + (i22 | 1);
        }
        LOG.d(str4, new String(iArr8, 0, i22) + jSONObject);
        short sUU10 = (short) (ZK.UU() ^ 21454);
        int[] iArr9 = new int["{ $\u001e\u000e-\u001d+1%%3".length()];
        Xr xr9 = new Xr("{ $\u001e\u000e-\u001d+1%%3");
        int i28 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            iArr9[i28] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - (((sUU10 & sUU10) + (sUU10 | sUU10)) + i28));
            int i29 = 1;
            while (i29 != 0) {
                int i30 = i28 ^ i29;
                i29 = (i28 & i29) << 1;
                i28 = i30;
            }
        }
        String str5 = new String(iArr9, 0, i28);
        short sUU11 = (short) (GZ.UU() ^ 7267);
        int iUU13 = GZ.UU();
        short s12 = (short) ((iUU13 | 31428) & ((~iUU13) | (~31428)));
        int[] iArr10 = new int["9\u001fKr\f#\"A,\u001f\u0017x\u0016".length()];
        Xr xr10 = new Xr("9\u001fKr\f#\"A,\u001f\u0017x\u0016");
        short s13 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            int iBj7 = abstractC0283bUUU10.bj(iHm10);
            short s14 = C0495yd.UU[s13 % C0495yd.UU.length];
            int i31 = (sUU11 & sUU11) + (sUU11 | sUU11);
            int i32 = s13 * s12;
            int i33 = (i31 & i32) + (i31 | i32);
            int i34 = (s14 | i33) & ((~s14) | (~i33));
            while (iBj7 != 0) {
                int i35 = i34 ^ iBj7;
                iBj7 = (i34 & iBj7) << 1;
                i34 = i35;
            }
            iArr10[s13] = abstractC0283bUUU10.kj(i34);
            s13 = (s13 & 1) + (s13 | 1);
        }
        LOG.d(str5, new String(iArr10, 0, s13) + z2);
        int iUU14 = ZK.UU();
        String strVU2 = uq.vU("\u001155/\u001b:&46*&4", (short) (((~21859) & iUU14) | ((~iUU14) & 21859)));
        short sUU12 = (short) (Bf.UU() ^ (-2219));
        short sUU13 = (short) (Bf.UU() ^ (-10314));
        int[] iArr11 = new int["^\u000b9a\u0015\u0019<x\u007f".length()];
        Xr xr11 = new Xr("^\u000b9a\u0015\u0019<x\u007f");
        short s15 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int iBj8 = abstractC0283bUUU11.bj(iHm11);
            int i36 = s15 * sUU13;
            iArr11[s15] = abstractC0283bUUU11.kj(iBj8 - ((i36 | sUU12) & ((~i36) | (~sUU12))));
            s15 = (s15 & 1) + (s15 | 1);
        }
        LOG.d(strVU2, new String(iArr11, 0, s15) + jSONObjectOptJSONObject);
        short sUU14 = (short) (Xe.UU() ^ (-2627));
        int iUU15 = Xe.UU();
        String strBU = C0368kv.BU("p\u0015\u0019\u0013\u0003\"\u0012 &\u001a\u001a(", sUU14, (short) ((iUU15 | (-10507)) & ((~iUU15) | (~(-10507)))));
        int iUU16 = C0478xe.UU();
        LOG.d(strBU, QS.PU("YKRLIY-G\u001c\u0001", (short) ((iUU16 | (-3210)) & ((~iUU16) | (~(-3210))))) + string);
        int iUU17 = C0478xe.UU();
        short s16 = (short) ((iUU17 | (-8899)) & ((~iUU17) | (~(-8899))));
        int[] iArr12 = new int["`^o\t\u007fB\u001d\u000bF]^\u0006".length()];
        Xr xr12 = new Xr("`^o\t\u007fB\u001d\u000bF]^\u0006");
        int i37 = 0;
        while (xr12.zm()) {
            int iHm12 = xr12.hm();
            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
            int iBj9 = abstractC0283bUUU12.bj(iHm12);
            short s17 = C0495yd.UU[i37 % C0495yd.UU.length];
            int i38 = (s16 & s16) + (s16 | s16);
            int i39 = (i38 & i37) + (i38 | i37);
            iArr12[i37] = abstractC0283bUUU12.kj((((~i39) & s17) | ((~s17) & i39)) + iBj9);
            int i40 = 1;
            while (i40 != 0) {
                int i41 = i37 ^ i40;
                i40 = (i37 & i40) << 1;
                i37 = i41;
            }
        }
        String str6 = new String(iArr12, 0, i37);
        short sUU15 = (short) (C0478xe.UU() ^ (-24798));
        int iUU18 = C0478xe.UU();
        LOG.d(str6, LX.pU("C[\u0017hq\u001cB\u0001{\u001fJd", sUU15, (short) ((iUU18 | (-4645)) & ((~iUU18) | (~(-4645))))) + argument4);
        final Uri uriRemapUri = resourceApi.remapUri(Uri.parse(str2));
        int uriType = CordovaResourceApi.getUriType(uriRemapUri);
        if (uriType == 6) {
            i = 5;
            z = true;
        } else {
            i = 5;
            z = false;
        }
        if (uriType == i || z) {
            final RequestContext requestContext = new RequestContext(str, str2, callbackContext);
            synchronized (activeRequests) {
                activeRequests.put(string, requestContext);
            }
            final JSONObject jSONObject2 = jSONObjectOptJSONObject;
            final JSONObject jSONObject3 = jSONObject;
            final boolean z3 = z2;
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.filetransfer.FileTransfer.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
                /* JADX WARN: Removed duplicated region for block: B:483:0x1044 A[Catch: all -> 0x11d6, TryCatch #30 {all -> 0x11d6, blocks: (B:480:0x101e, B:481:0x103e, B:483:0x1044, B:485:0x1054, B:486:0x105b, B:487:0x1064, B:488:0x1099, B:490:0x109f, B:491:0x10bf, B:449:0x0f64, B:450:0x0f88, B:452:0x0f8e, B:454:0x0fa1, B:455:0x0fa8, B:457:0x0fb1, B:459:0x0fb9, B:502:0x1141, B:503:0x116e, B:505:0x1174, B:507:0x11a2, B:509:0x11aa, B:469:0x0fe7, B:9:0x002a, B:10:0x003d, B:13:0x005d, B:19:0x0096, B:20:0x0099, B:27:0x00f6, B:28:0x00f9, B:30:0x00fd, B:31:0x0100, B:78:0x030d, B:84:0x035d, B:90:0x03b7, B:92:0x03c8, B:101:0x041f, B:110:0x046c, B:119:0x04d2, B:125:0x051e, B:137:0x0585, B:139:0x059c, B:141:0x05bd, B:154:0x065a, B:156:0x0671, B:158:0x0676, B:159:0x0677, B:162:0x069f, B:171:0x06f8, B:175:0x0711, B:185:0x0793, B:196:0x080b, B:408:0x0f1e, B:433:0x0f49, B:434:0x0f51, B:239:0x09e0, B:240:0x09ea, B:251:0x0a37, B:257:0x0a8f, B:269:0x0aec, B:278:0x0b59, B:280:0x0b70, B:286:0x0be4, B:288:0x0bf7, B:295:0x0c18, B:296:0x0c1a, B:299:0x0c21, B:310:0x0c39, B:326:0x0caf, B:327:0x0cb1, B:330:0x0cb8, B:332:0x0ce8, B:341:0x0d3d, B:350:0x0dc7, B:356:0x0e15, B:368:0x0e83, B:370:0x0eb2, B:372:0x0ed5, B:383:0x0efc, B:391:0x0f04, B:392:0x0f06, B:395:0x0f0d, B:396:0x0f10, B:399:0x0f13, B:402:0x0f16, B:186:0x0797, B:195:0x0808, B:76:0x02e6), top: B:576:0x002a, inners: #22 }] */
                /* JADX WARN: Removed duplicated region for block: B:490:0x109f A[Catch: all -> 0x11d6, LOOP:55: B:488:0x1099->B:490:0x109f, LOOP_END, TryCatch #30 {all -> 0x11d6, blocks: (B:480:0x101e, B:481:0x103e, B:483:0x1044, B:485:0x1054, B:486:0x105b, B:487:0x1064, B:488:0x1099, B:490:0x109f, B:491:0x10bf, B:449:0x0f64, B:450:0x0f88, B:452:0x0f8e, B:454:0x0fa1, B:455:0x0fa8, B:457:0x0fb1, B:459:0x0fb9, B:502:0x1141, B:503:0x116e, B:505:0x1174, B:507:0x11a2, B:509:0x11aa, B:469:0x0fe7, B:9:0x002a, B:10:0x003d, B:13:0x005d, B:19:0x0096, B:20:0x0099, B:27:0x00f6, B:28:0x00f9, B:30:0x00fd, B:31:0x0100, B:78:0x030d, B:84:0x035d, B:90:0x03b7, B:92:0x03c8, B:101:0x041f, B:110:0x046c, B:119:0x04d2, B:125:0x051e, B:137:0x0585, B:139:0x059c, B:141:0x05bd, B:154:0x065a, B:156:0x0671, B:158:0x0676, B:159:0x0677, B:162:0x069f, B:171:0x06f8, B:175:0x0711, B:185:0x0793, B:196:0x080b, B:408:0x0f1e, B:433:0x0f49, B:434:0x0f51, B:239:0x09e0, B:240:0x09ea, B:251:0x0a37, B:257:0x0a8f, B:269:0x0aec, B:278:0x0b59, B:280:0x0b70, B:286:0x0be4, B:288:0x0bf7, B:295:0x0c18, B:296:0x0c1a, B:299:0x0c21, B:310:0x0c39, B:326:0x0caf, B:327:0x0cb1, B:330:0x0cb8, B:332:0x0ce8, B:341:0x0d3d, B:350:0x0dc7, B:356:0x0e15, B:368:0x0e83, B:370:0x0eb2, B:372:0x0ed5, B:383:0x0efc, B:391:0x0f04, B:392:0x0f06, B:395:0x0f0d, B:396:0x0f10, B:399:0x0f13, B:402:0x0f16, B:186:0x0797, B:195:0x0808, B:76:0x02e6), top: B:576:0x002a, inners: #22 }] */
                /* JADX WARN: Removed duplicated region for block: B:545:0x1130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r0v219, types: [int] */
                /* JADX WARN: Type inference failed for: r0v388, types: [int] */
                /* JADX WARN: Type inference failed for: r0v426, types: [int] */
                /* JADX WARN: Type inference failed for: r0v444, types: [int] */
                /* JADX WARN: Type inference failed for: r0v448, types: [int] */
                /* JADX WARN: Type inference failed for: r0v505, types: [int] */
                /* JADX WARN: Type inference failed for: r0v608, types: [int] */
                /* JADX WARN: Type inference failed for: r0v668, types: [int] */
                /* JADX WARN: Type inference failed for: r0v704, types: [int] */
                /* JADX WARN: Type inference failed for: r0v95, types: [int] */
                /* JADX WARN: Type inference failed for: r18v0 */
                /* JADX WARN: Type inference failed for: r18v1 */
                /* JADX WARN: Type inference failed for: r18v3 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 4586
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.filetransfer.FileTransfer.AnonymousClass1.run():void");
                }
            });
            return;
        }
        JSONObject jSONObjectCreateFileTransferError = createFileTransferError(INVALID_URL_ERR, str, str2, null, 0, null);
        int iUU19 = qd.UU();
        short s18 = (short) ((iUU19 | (-19951)) & ((~iUU19) | (~(-19951))));
        int[] iArr13 = new int["\u0010482\"A1?E99G".length()];
        Xr xr13 = new Xr("\u0010482\"A1?E99G");
        int i42 = 0;
        while (xr13.zm()) {
            int iHm13 = xr13.hm();
            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
            iArr13[i42] = abstractC0283bUUU13.kj(abstractC0283bUUU13.bj(iHm13) - (s18 + i42));
            i42++;
        }
        String str7 = new String(iArr13, 0, i42);
        short sUU16 = (short) (C0333iU.UU() ^ 6643);
        int iUU20 = C0333iU.UU();
        LOG.e(str7, ServiceConnectionC0361kT.XU(":TZ]YZZ^aSS\u0010FD<.\u0015", sUU16, (short) ((iUU20 | 32367) & ((~iUU20) | (~32367)))) + uriRemapUri);
        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, jSONObjectCreateFileTransferError));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [int] */
    /* JADX WARN: Type inference failed for: r0v51, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        RequestContext requestContextRemove;
        short sUU = (short) (GZ.UU() ^ 6506);
        int iUU = GZ.UU();
        short s = (short) (((~29391) & iUU) | ((~iUU) & 29391));
        int[] iArr = new int["mr~\f\n\u001d".length()];
        Xr xr = new Xr("mr~\f\n\u001d");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s2 * s;
            int i2 = ((~sUU) & i) | ((~i) & sUU);
            iArr[s2] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
            s2 = (s2 & 1) + (s2 | 1);
        }
        String str2 = new String(iArr, 0, s2);
        if (!str.equals(str2)) {
            int iUU2 = C0478xe.UU();
            short s3 = (short) (((~(-18977)) & iUU2) | ((~iUU2) & (-18977)));
            int[] iArr2 = new int["$_\u00181lB\u0012k".length()];
            Xr xr2 = new Xr("$_\u00181lB\u0012k");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
                int i3 = (s3 & s4) + (s3 | s4);
                iArr2[s4] = abstractC0283bUUU2.kj(iBj2 - ((s5 | i3) & ((~s5) | (~i3))));
                s4 = (s4 & 1) + (s4 | 1);
            }
            if (!str.equals(new String(iArr2, 0, s4))) {
                int iUU3 = C0478xe.UU();
                short s6 = (short) ((iUU3 | (-14753)) & ((~iUU3) | (~(-14753))));
                int[] iArr3 = new int["\b\b\u0014\u0016\u0017".length()];
                Xr xr3 = new Xr("\b\b\u0014\u0016\u0017");
                int i4 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s7 = s6;
                    int i5 = i4;
                    while (i5 != 0) {
                        int i6 = s7 ^ i5;
                        i5 = (s7 & i5) << 1;
                        s7 = i6 == true ? 1 : 0;
                    }
                    iArr3[i4] = abstractC0283bUUU3.kj((s7 & iBj3) + (s7 | iBj3));
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = i4 ^ i7;
                        i7 = (i4 & i7) << 1;
                        i4 = i8;
                    }
                }
                if (!str.equals(new String(iArr3, 0, i4))) {
                    return false;
                }
                String string = jSONArray.getString(0);
                synchronized (activeRequests) {
                    requestContextRemove = activeRequests.remove(string);
                }
                if (requestContextRemove != null) {
                    this.f221cordova.getThreadPool().execute(new AnonymousClass3(requestContextRemove));
                }
                callbackContext.success();
                return true;
            }
        }
        String string2 = jSONArray.getString(0);
        String string3 = jSONArray.getString(1);
        if (str.equals(str2)) {
            upload(string2, string3, jSONArray, callbackContext);
        } else {
            download(string2, string3, jSONArray, callbackContext);
        }
        return true;
    }
}
