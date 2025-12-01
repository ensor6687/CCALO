package org.apache.cordova;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0300eb;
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
import qe.LX;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Zip extends CordovaPlugin {
    private static final String CLEAR_ALL_ERROR;
    private static final String COULD_NOT_CREATE_OUTPUT_DIRECTORY;
    private static final String LOG_TAG;
    private static final String UNZIP_ERROR;
    private static final String UNZIP_UNEXPACTED_ERROR;
    private static final String ZIP_FILE_DOES_NOT_EXIST;

    /* renamed from: org.apache.cordova.Zip$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ CordovaArgs val$args;
        final /* synthetic */ CallbackContext val$callbackContext;

        public AnonymousClass1(CordovaArgs cordovaArgs, CallbackContext callbackContext) {
            this.val$args = cordovaArgs;
            this.val$callbackContext = callbackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            Zip.this.unzipSync(this.val$args, this.val$callbackContext);
        }
    }

    public static class ProgressEvent {
        public long loaded;
        public long total;

        private ProgressEvent() {
        }

        public void addLoaded(long j) {
            this.loaded += j;
        }

        public long getLoaded() {
            return this.loaded;
        }

        public long getTotal() {
            return this.total;
        }

        public void setLoaded(long j) {
            this.loaded = j;
        }

        public void setTotal(long j) {
            this.total = j;
        }

        public JSONObject toJSONObject() throws JSONException {
            int iUU = GZ.UU();
            StringBuilder sbAppend = new StringBuilder(uq.vU("#\u0015\u0015\b\u0010\u0012\u000ed", (short) (((~6217) & iUU) | ((~iUU) & 6217)))).append(this.loaded);
            int iUU2 = qd.UU();
            short s = (short) ((iUU2 | (-4496)) & ((~iUU2) | (~(-4496))));
            int iUU3 = qd.UU();
            StringBuilder sbAppend2 = sbAppend.append(LK.qU("\u001dP`VH\u0004f", s, (short) ((iUU3 | (-25468)) & ((~iUU3) | (~(-25468)))))).append(this.total);
            int iUU4 = Bf.UU();
            short s2 = (short) (((~(-8894)) & iUU4) | ((~iUU4) & (-8894)));
            int iUU5 = Bf.UU();
            return new JSONObject(sbAppend2.append(C0368kv.BU("u", s2, (short) ((iUU5 | (-5959)) & ((~iUU5) | (~(-5959)))))).toString());
        }
    }

    static {
        int i = (((~1081346589) & 118918210) | ((~118918210) & 1081346589)) ^ (-1197641198);
        int i2 = ((~560190180) & 1397469432) | ((~1397469432) & 560190180);
        int i3 = ((~(-1915248252)) & i2) | ((~i2) & (-1915248252));
        int iUU = qd.UU();
        short s = (short) (((~i) & iUU) | ((~iUU) & i));
        int iUU2 = qd.UU();
        ZIP_FILE_DOES_NOT_EXIST = ServiceConnectionC0361kT.XU("DT\\\rTX\\V\u0012WcZi\u0017fhn\u001baugrt/", s, (short) (((~i3) & iUU2) | ((~iUU2) & i3)));
        int iUU3 = Xe.UU();
        int i4 = (iUU3 | (-430310735)) & ((~iUU3) | (~(-430310735)));
        int iUU4 = Bf.UU() ^ 1185725491;
        int iUU5 = GZ.UU();
        short s2 = (short) ((iUU5 | i4) & ((~iUU5) | (~i4)));
        int iUU6 = GZ.UU();
        UNZIP_UNEXPACTED_ERROR = TL.JU("oT#t\u0013O\u0001\n{\u000e`roP*t\u0012\t-\u0016\u0002\u0013\u0010@~\u0018\u0003#p\u000e\u001c!Ao<3%Y\f-.0U\bo", s2, (short) (((~iUU4) & iUU6) | ((~iUU6) & iUU4)));
        short sUU = (short) (C0478xe.UU() ^ (((~(-573786764)) & 573782331) | ((~573782331) & (-573786764))));
        int[] iArr = new int[" \u001b^HV\t]YG\u0017\u0011+\u0012\u0011\u0015&w\u0019I}?\u000f\u001aXngVo\\/\u007fa:g".length()];
        Xr xr = new Xr(" \u001b^HV\t]YG\u0017\u0011+\u0012\u0011\u0015&w\u0019I}?\u000f\u001aXngVo\\/\u007fa:g");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[i5 % C0495yd.UU.length];
            int i6 = sUU + i5;
            iArr[i5] = abstractC0283bUUU.kj(iBj - (((~i6) & s3) | ((~s3) & i6)));
            i5++;
        }
        UNZIP_ERROR = new String(iArr, 0, i5);
        short sUU2 = (short) (Bf.UU() ^ (qd.UU() ^ (827367319 ^ (-352727571))));
        int[] iArr2 = new int["bpv".length()];
        Xr xr2 = new Xr("bpv");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i7 = (sUU2 & s4) + (sUU2 | s4);
            while (iBj2 != 0) {
                int i8 = i7 ^ iBj2;
                iBj2 = (i7 & iBj2) << 1;
                i7 = i8;
            }
            iArr2[s4] = abstractC0283bUUU2.kj(i7);
            int i9 = 1;
            while (i9 != 0) {
                int i10 = s4 ^ i9;
                i9 = (s4 & i9) << 1;
                s4 = i10 == true ? 1 : 0;
            }
        }
        LOG_TAG = new String(iArr2, 0, s4);
        int i11 = (1712115821 | 1985144669) & ((~1712115821) | (~1985144669));
        COULD_NOT_CREATE_OUTPUT_DIRECTORY = C0317gZ.KU("\u000b6;1(b004^!/!\u001c.\u001eW&+)$(&P\u0014\u0018 \u0012\u000f\u001f\u0019\u001b!T", (short) (C0333iU.UU() ^ (((~274603905) & i11) | ((~i11) & 274603905))));
        CLEAR_ALL_ERROR = C0300eb.QU("\u001bI{BHIGK\u0002RGHSQRFN\u000bcUOSM\tU_YV`\u000fQ]f)", (short) (GZ.UU() ^ ((1219173206 | 1219195910) & ((~1219173206) | (~1219195910)))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v66, types: [int] */
    private void deleteDirectory(File file) {
        boolean zExists = file.exists();
        int iUU = GZ.UU();
        short s = (short) (((~29640) & iUU) | ((~iUU) & 29640));
        int iUU2 = GZ.UU();
        short s2 = (short) (((~19307) & iUU2) | ((~iUU2) & 19307));
        int[] iArr = new int["\u0006\u0014\u001a".length()];
        Xr xr = new Xr("\u0006\u0014\u001a");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj((((s & s3) + (s | s3)) + abstractC0283bUUU.bj(iHm)) - s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        new String(iArr, 0, s3);
        if (!zExists || !file.isDirectory()) {
            int iUU3 = KK.UU();
            String str = uq.vU("0V\\PSe]a]\u0005FRM\\\u0006Ukq\u001a`xjqs\u0014dd\u0013al\u0016e;Ai,o57A)(62:B\u007ff", (short) (((~(-7678)) & iUU3) | ((~iUU3) & (-7678)))) + file.getAbsolutePath();
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteDirectory(file2);
                } else if (file2.delete()) {
                    int iUU4 = ZK.UU();
                    String str2 = C0470xS.kU("Su}w\byy6}\u0002\u0006\u007fU<", (short) ((iUU4 | 1546) & ((~iUU4) | (~1546)))) + file2.getAbsolutePath();
                } else {
                    int iUU5 = C0478xe.UU();
                    String str3 = C0388nq.GU("\u000510,.Z\u001e\u001e$\u001c*\u001e\"\u001aQ\u0017\u0019\u001b\u0013fK", (short) ((iUU5 | (-6502)) & ((~iUU5) | (~(-6502)))), (short) (C0478xe.UU() ^ (-11979))) + file2.getAbsolutePath();
                }
            }
        }
        if (!file.delete()) {
            int iUU6 = C0478xe.UU();
            short s4 = (short) (((~(-14343)) & iUU6) | ((~iUU6) & (-14343)));
            int iUU7 = C0478xe.UU();
            String str4 = XW.jU("C\u0003=\u0018K\u000e\nv\u0006+m\u001eHFK'1V\u0003n\tRvWx}", s4, (short) ((iUU7 | (-23556)) & ((~iUU7) | (~(-23556))))) + file.getAbsolutePath();
            return;
        }
        int iUU8 = C0478xe.UU();
        short s5 = (short) ((iUU8 | (-31561)) & ((~iUU8) | (~(-31561))));
        int[] iArr2 = new int["1S[UeWW\u0014Y_i]\\njnv8\u001f".length()];
        Xr xr2 = new Xr("1S[UeWW\u0014Y_i]\\njnv8\u001f");
        int i = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int i2 = s5 + s5;
            iArr2[i] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i2 & i) + (i2 | i)));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = i ^ i3;
                i3 = (i & i3) << 1;
                i = i4;
            }
        }
        String str5 = new String(iArr2, 0, i) + file.getAbsolutePath();
    }

    private Uri getUriForArg(String str) {
        CordovaResourceApi resourceApi = this.webView.getResourceApi();
        Uri uriFromFile = Uri.parse(str);
        if (uriFromFile.getScheme() == null) {
            uriFromFile = Uri.fromFile(new File(str));
        }
        return resourceApi.remapUri(uriFromFile);
    }

    private static int readInt(InputStream inputStream) throws IOException {
        return (inputStream.read() << 24) | ((-1) - (((-1) - inputStream.read()) & ((-1) - (inputStream.read() << 8)))) | (inputStream.read() << 16);
    }

    private void unzip(CordovaArgs cordovaArgs, CallbackContext callbackContext) {
        this.f221cordova.getThreadPool().execute(new AnonymousClass1(cordovaArgs, callbackContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v90, types: [int] */
    public void unzipSync(CordovaArgs cordovaArgs, CallbackContext callbackContext) throws InterruptedException {
        int iUU = qd.UU();
        short s = (short) (((~(-27870)) & iUU) | ((~iUU) & (-27870)));
        int iUU2 = qd.UU();
        short s2 = (short) ((iUU2 | (-25051)) & ((~iUU2) | (~(-25051))));
        int[] iArr = new int["=\u0011\u0007X@\u0017T-!([E(K=\u001a3.T>\u0016F$;^\u000f\u0004\u0012\u007f,\u0016tj6".length()];
        Xr xr = new Xr("=\u0011\u0007X@\u0017T-!([E(K=\u001a3.T>\u0016F$;^\u000f\u0004\u0012\u007f,\u0016tj6");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s3 * s2) ^ s));
            int i = 1;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s3);
        short sUU = (short) (GZ.UU() ^ 4676);
        short sUU2 = (short) (GZ.UU() ^ 26059);
        int[] iArr2 = new int["\"P\u0003IWXVZ\tYNOb`aUU\u0012j\\^b\\\u0018\\f`]o\u001e`lm0".length()];
        Xr xr2 = new Xr("\"P\u0003IWXVZ\tYNOb`aUU\u0012j\\^b\\\u0018\\f`]o\u001e`lm0");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (sUU + s4)) - sUU2);
            s4 = (s4 & 1) + (s4 | 1);
        }
        String str2 = new String(iArr2, 0, s4);
        int iUU3 = Bf.UU();
        short s5 = (short) ((iUU3 | (-8656)) & ((~iUU3) | (~(-8656))));
        int[] iArr3 = new int["?MS\u0002GIKC|@J?LwEEIs8J:CC{".length()];
        Xr xr3 = new Xr("?MS\u0002GIKC|@J?LwEEIs8J:CC{");
        int i3 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj = abstractC0283bUUU3.bj(iHm3);
            short s6 = s5;
            int i4 = s5;
            while (i4 != 0) {
                int i5 = s6 ^ i4;
                i4 = (s6 & i4) << 1;
                s6 = i5 == true ? 1 : 0;
            }
            int i6 = s6 + s5;
            int i7 = i3;
            while (i7 != 0) {
                int i8 = i6 ^ i7;
                i7 = (i6 & i7) << 1;
                i6 = i8;
            }
            iArr3[i3] = abstractC0283bUUU3.kj(i6 + iBj);
            i3 = (i3 & 1) + (i3 | 1);
        }
        String str3 = new String(iArr3, 0, i3);
        int iUU4 = qd.UU();
        short s7 = (short) ((iUU4 | (-9152)) & ((~iUU4) | (~(-9152))));
        int[] iArr4 = new int["83x\\<h1C<_Q/\u0011\b\u0010`5b\u0002z7\u0006L\u0003TA/C<\u000ebG(P".length()];
        Xr xr4 = new Xr("83x\\<h1C<_Q/\u0011\b\u0010`5b\u0002z7\u0006L\u0003TA/C<\u000ebG(P");
        int i9 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj2 = abstractC0283bUUU4.bj(iHm4);
            short s8 = C0495yd.UU[i9 % C0495yd.UU.length];
            int i10 = s7 + s7;
            int i11 = i9;
            while (i11 != 0) {
                int i12 = i10 ^ i11;
                i11 = (i10 & i11) << 1;
                i10 = i12;
            }
            int i13 = s8 ^ i10;
            iArr4[i9] = abstractC0283bUUU4.kj((i13 & iBj2) + (i13 | iBj2));
            i9++;
        }
        String str4 = new String(iArr4, 0, i9);
        short sUU3 = (short) (GZ.UU() ^ 30113);
        int iUU5 = GZ.UU();
        LX.pU("\u0005!0", sUU3, (short) ((iUU5 | 18685) & ((~iUU5) | (~18685))));
        try {
            String string = cordovaArgs.getString(0);
            String string2 = cordovaArgs.getString(1);
            String string3 = !cordovaArgs.isNull(2) ? cordovaArgs.getString(2) : null;
            String string4 = cordovaArgs.isNull(3) ? null : cordovaArgs.getString(3);
            Uri uriForArg = getUriForArg(string);
            Uri uriForArg2 = getUriForArg(string2);
            CordovaResourceApi resourceApi = this.webView.getResourceApi();
            File fileMapUriToFile = resourceApi.mapUriToFile(uriForArg);
            if (fileMapUriToFile == null || !fileMapUriToFile.exists()) {
                callbackContext.error(str3);
                return;
            }
            File fileMapUriToFile2 = resourceApi.mapUriToFile(uriForArg2);
            if (string4 != null) {
                int iUU6 = GZ.UU();
                if (string4.equals(C0470xS.UU("`jdasCop", (short) ((iUU6 | 173) & ((~iUU6) | (~173)))))) {
                    try {
                        deleteDirectory(fileMapUriToFile2);
                    } catch (Exception e) {
                        callbackContext.error(str2);
                        return;
                    }
                }
            }
            String absolutePath = fileMapUriToFile2.getAbsolutePath();
            String str5 = absolutePath + (absolutePath.endsWith(File.separator) ? "" : File.separator);
            if (fileMapUriToFile2 != null && (fileMapUriToFile2.exists() || fileMapUriToFile2.mkdirs())) {
                try {
                    ZipFile zipFile = new ZipFile(fileMapUriToFile);
                    if (zipFile.isEncrypted() || string3 != null) {
                        zipFile.setPassword(string3.toCharArray());
                    }
                    zipFile.setRunInThread(true);
                    ProgressMonitor progressMonitor = zipFile.getProgressMonitor();
                    zipFile.extractAll(str5);
                    while (progressMonitor.getState() == ProgressMonitor.State.BUSY) {
                        Thread.sleep(1000L);
                    }
                    if (progressMonitor.getResult() == ProgressMonitor.Result.SUCCESS) {
                        callbackContext.success();
                        return;
                    } else {
                        deleteDirectory(fileMapUriToFile2);
                        callbackContext.error(str4);
                        return;
                    }
                } catch (ZipException e2) {
                    deleteDirectory(fileMapUriToFile2);
                    callbackContext.error(str4);
                    return;
                }
            }
            callbackContext.error(str);
        } catch (Exception e3) {
            int iUU7 = Bf.UU();
            short s9 = (short) (((~(-16364)) & iUU7) | ((~iUU7) & (-16364)));
            short sUU4 = (short) (Bf.UU() ^ (-30840));
            int[] iArr5 = new int["O}0\u0007\u0001x\r\u0006wz\r~~;\u0002\u0010\u0011\u000f\u0013A\u0012\u0007\b\u001b\u0019\u001a\u000e\u000eJ#\u0015\u0017\u001b\u0015P'!.\u001e&'!'!h".length()];
            Xr xr5 = new Xr("O}0\u0007\u0001x\r\u0006wz\r~~;\u0002\u0010\u0011\u000f\u0013A\u0012\u0007\b\u001b\u0019\u001a\u000e\u000eJ#\u0015\u0017\u001b\u0015P'!.\u001e&'!'!h");
            int i14 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr5[i14] = abstractC0283bUUU5.kj((abstractC0283bUUU5.bj(iHm5) - (s9 + i14)) + sUU4);
                i14++;
            }
            callbackContext.error(new String(iArr5, 0, i14));
        }
    }

    private void updateProgress(CallbackContext callbackContext, ProgressEvent progressEvent) throws JSONException {
        PluginResult.Status status = PluginResult.Status.OK;
        short sUU = (short) (qd.UU() ^ (-30253));
        int iUU = qd.UU();
        short s = (short) (((~(-19380)) & iUU) | ((~iUU) & (-19380)));
        int[] iArr = new int[" Q\u001fu\u0001h1f".length()];
        Xr xr = new Xr(" Q\u001fu\u0001h1f");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s2 * s;
            int i2 = ((~sUU) & i) | ((~i) & sUU);
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[s2] = abstractC0283bUUU.kj(i2);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
        }
        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s2)).append(progressEvent.loaded);
        int iUU2 = GZ.UU();
        short s3 = (short) (((~29444) & iUU2) | ((~iUU2) & 29444));
        int[] iArr2 = new int["nr]<W.*".length()];
        Xr xr2 = new Xr("nr]<W.*");
        int i6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[i6 % C0495yd.UU.length];
            int i7 = s3 + i6;
            iArr2[i6] = abstractC0283bUUU2.kj(iBj2 - ((s4 | i7) & ((~s4) | (~i7))));
            i6++;
        }
        StringBuilder sbAppend2 = sbAppend.append(new String(iArr2, 0, i6)).append(progressEvent.total);
        int iUU3 = qd.UU();
        PluginResult pluginResult = new PluginResult(status, new JSONObject(sbAppend2.append(ServiceConnectionC0361kT.gU("-", (short) (((~(-8147)) & iUU3) | ((~iUU3) & (-8147))))).toString()));
        pluginResult.setKeepCallback(true);
        callbackContext.sendPluginResult(pluginResult);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, CordovaArgs cordovaArgs, CallbackContext callbackContext) throws JSONException {
        short sUU = (short) (KK.UU() ^ (-12906));
        int[] iArr = new int["6.9'-".length()];
        Xr xr = new Xr("6.9'-");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i = sUU;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
            int i3 = (s2 & s) + (s2 | s);
            iArr[s] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            s = (s & 1) + (s | 1);
        }
        if (!new String(iArr, 0, s).equals(str)) {
            return false;
        }
        this.f221cordova.getThreadPool().execute(new AnonymousClass1(cordovaArgs, callbackContext));
        return true;
    }
}
