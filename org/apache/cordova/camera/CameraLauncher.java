package org.apache.cordova.camera;

import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import org.apache.cordova.BuildHelper;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.apache.cordova.PermissionHelper;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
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
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CameraLauncher extends CordovaPlugin implements MediaScannerConnection.MediaScannerConnectionClient {
    private static final int ALLMEDIA = 2;
    private static final int CAMERA = 1;
    private static final int CROP_CAMERA = 100;
    private static final int DATA_URL = 0;
    private static final int FILE_URI = 1;
    private static final String GET_All;
    private static final String GET_PICTURE;
    private static final String GET_VIDEO;
    private static final int JPEG = 0;
    private static final String LOG_TAG;
    private static final int NATIVE_URI = 2;
    public static final int PERMISSION_DENIED_ERROR = 20;
    private static final int PHOTOLIBRARY = 0;
    private static final int PICTURE = 0;
    private static final int PNG = 1;
    private static final int SAVEDPHOTOALBUM = 2;
    public static final int SAVE_TO_ALBUM_SEC = 1;
    public static final int TAKE_PIC_SEC = 0;
    private static final int VIDEO = 1;
    private boolean allowEdit;
    private String applicationId;
    public CallbackContext callbackContext;
    public MediaScannerConnection conn;
    public boolean correctOrientation;
    public Uri croppedUri;
    private int destType;
    public int encodingType;
    public ExifHelper exifData;
    private CordovaUri imageUri;
    public int mQuality;
    private int mediaType;
    private int numPics;
    public boolean orientationCorrected;
    public boolean saveToPhotoAlbum;
    public Uri scanMe;
    private int srcType;
    public int targetHeight;
    public int targetWidth;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [int] */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    static {
        int iUU = C0333iU.UU() ^ (((~1375668194) & 1764462810) | ((~1764462810) & 1375668194));
        int iUU2 = qd.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int[] iArr = new int["\u001a9B;E5\u001d3TN@F@N".length()];
        Xr xr = new Xr("\u001a9B;E5\u001d3TN@F@N");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (s | s2) & ((~s) | (~s2));
            iArr[s2] = abstractC0283bUUU.kj((i & iBj) + (i | iBj));
            s2 = (s2 & 1) + (s2 | 1);
        }
        LOG_TAG = new String(iArr, 0, s2);
        int iUU3 = KK.UU();
        int i2 = (iUU3 | 376999992) & ((~iUU3) | (~376999992));
        int i3 = (1492255411 | 2067479771) & ((~1492255411) | (~2067479771));
        int i4 = ((~600393585) & i3) | ((~i3) & 600393585);
        int iUU4 = GZ.UU();
        short s3 = (short) ((iUU4 | i2) & ((~iUU4) | (~i2)));
        int iUU5 = GZ.UU();
        GET_VIDEO = C0290cX.uU("s\u0011\u001fI~\u0011\u000b\u000b\u0014", s3, (short) (((~i4) & iUU5) | ((~iUU5) & i4)));
        int i5 = ((~(-2091707591)) & 2091693618) | ((~2091693618) & (-2091707591));
        int iUU6 = KK.UU();
        GET_PICTURE = C0470xS.kU("\u001d<Lx*D?QSQE", (short) (((~i5) & iUU6) | ((~iUU6) & i5)));
        int iUU7 = qd.UU() ^ 609650734;
        int i6 = ((~556818448) & 1228703155) | ((~1228703155) & 556818448);
        int i7 = ((~1745658985) & i6) | ((~i6) & 1745658985);
        short sUU = (short) (ZK.UU() ^ iUU7);
        int iUU8 = ZK.UU();
        short s4 = (short) (((~i7) & iUU8) | ((~iUU8) & i7));
        int[] iArr2 = new int["\u000f,:d\u0005/.".length()];
        Xr xr2 = new Xr("\u000f,:d\u0005/.");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i8 = sUU + s5;
            while (iBj2 != 0) {
                int i9 = i8 ^ iBj2;
                iBj2 = (i8 & iBj2) << 1;
                i8 = i9;
            }
            iArr2[s5] = abstractC0283bUUU2.kj(i8 + s4);
            s5 = (s5 & 1) + (s5 | 1);
        }
        GET_All = new String(iArr2, 0, s5);
    }

    public static int calculateSampleSize(int i, int i2, int i3, int i4) {
        return ((float) i) / ((float) i2) > ((float) i3) / ((float) i4) ? i / i3 : i2 / i4;
    }

    private void checkForDuplicateImage(int i) {
        Uri uriWhichContentStore = whichContentStore();
        Cursor cursorQueryImgDB = queryImgDB(uriWhichContentStore);
        int count = cursorQueryImgDB.getCount();
        int i2 = 1;
        if (i == 1 && this.saveToPhotoAlbum) {
            i2 = 2;
        }
        if (count - this.numPics == i2) {
            cursorQueryImgDB.moveToLast();
            short sUU = (short) (C0333iU.UU() ^ 14734);
            int[] iArr = new int["]hd".length()];
            Xr xr = new Xr("]hd");
            int i3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int i4 = sUU + sUU;
                iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i4 & i3) + (i4 | i3)));
                int i5 = 1;
                while (i5 != 0) {
                    int i6 = i3 ^ i5;
                    i5 = (i3 & i5) << 1;
                    i3 = i6;
                }
            }
            int iIntValue = Integer.valueOf(cursorQueryImgDB.getString(cursorQueryImgDB.getColumnIndex(new String(iArr, 0, i3)))).intValue();
            if (i2 == 2) {
                iIntValue--;
            }
            StringBuilder sbAppend = new StringBuilder().append(uriWhichContentStore);
            short sUU2 = (short) (KK.UU() ^ (-9505));
            int iUU = KK.UU();
            short s = (short) (((~(-32698)) & iUU) | ((~iUU) & (-32698)));
            int[] iArr2 = new int["Z".length()];
            Xr xr2 = new Xr("Z");
            int i7 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                short s2 = C0495yd.UU[i7 % C0495yd.UU.length];
                short s3 = sUU2;
                int i8 = sUU2;
                while (i8 != 0) {
                    int i9 = s3 ^ i8;
                    i8 = (s3 & i8) << 1;
                    s3 = i9 == true ? 1 : 0;
                }
                int i10 = i7 * s;
                int i11 = (s3 & i10) + (s3 | i10);
                int i12 = ((~i11) & s2) | ((~s2) & i11);
                iArr2[i7] = abstractC0283bUUU2.kj((i12 & iBj) + (i12 | iBj));
                i7++;
            }
            try {
                this.f221cordova.getActivity().getContentResolver().delete(Uri.parse(sbAppend.append(new String(iArr2, 0, i7)).append(iIntValue).toString()), null, null);
            } catch (Exception e) {
                int iUU2 = KK.UU();
                LOG.d(uq.vU("On{tzjVl\n\u0004y\u007fu\u0004", (short) ((iUU2 | (-22116)) & ((~iUU2) | (~(-22116))))), e.getMessage(), e);
            }
            cursorQueryImgDB.close();
        }
    }

    private void cleanup(int i, Uri uri, Uri uri2, Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.recycle();
        }
        new File(FileHelper.stripFileProtocol(uri.toString())).delete();
        checkForDuplicateImage(i);
        if (this.saveToPhotoAlbum && uri2 != null) {
            this.scanMe = uri2;
            MediaScannerConnection mediaScannerConnection = this.conn;
            if (mediaScannerConnection != null) {
                mediaScannerConnection.disconnect();
            }
            MediaScannerConnection mediaScannerConnection2 = new MediaScannerConnection(this.f221cordova.getActivity().getApplicationContext(), this);
            this.conn = mediaScannerConnection2;
            mediaScannerConnection2.connect();
        }
        System.gc();
    }

    private File createCaptureFile(int i) {
        return createCaptureFile(i, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [int] */
    private File createCaptureFile(int i, String str) {
        String string;
        if (str.isEmpty()) {
            str = LK.qU("`\\\rh", (short) (KK.UU() ^ (-2963)), (short) (KK.UU() ^ (-29722)));
        }
        if (i == 0) {
            StringBuilder sbAppend = new StringBuilder().append(str);
            short sUU = (short) (GZ.UU() ^ 10579);
            short sUU2 = (short) (GZ.UU() ^ 30332);
            int[] iArr = new int[">{\u0003z".length()];
            Xr xr = new Xr(">{\u0003z");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (sUU + s)) - sUU2);
                s = (s & 1) + (s | 1);
            }
            string = sbAppend.append(new String(iArr, 0, s)).toString();
        } else {
            if (i != 1) {
                short sUU3 = (short) (C0333iU.UU() ^ 22688);
                int[] iArr2 = new int["pg=\u0004\u007f*M05m\\\u000fORC]c\u0002nQ\u0006\u001e2".length()];
                Xr xr2 = new Xr("pg=\u0004\u007f*M05m\\\u000fORC]c\u0002nQ\u0006\u001e2");
                int i2 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    int i3 = C0495yd.UU[i2 % C0495yd.UU.length] ^ (((sUU3 & sUU3) + (sUU3 | sUU3)) + i2);
                    while (iBj != 0) {
                        int i4 = i3 ^ iBj;
                        iBj = (i3 & iBj) << 1;
                        i3 = i4;
                    }
                    iArr2[i2] = abstractC0283bUUU2.kj(i3);
                    i2++;
                }
                throw new IllegalArgumentException(new String(iArr2, 0, i2) + i);
            }
            StringBuilder sbAppend2 = new StringBuilder().append(str);
            int iUU = Bf.UU();
            string = sbAppend2.append(QS.PU("f(%\u001d", (short) ((iUU | (-18904)) & ((~iUU) | (~(-18904)))))).toString();
        }
        return new File(getTempDirectoryPath(), string);
    }

    private int exifToDegrees(int i) {
        if (i == 6) {
            return 90;
        }
        if (i == 3) {
            return 180;
        }
        return i == 8 ? 270 : 0;
    }

    private String getFileNameFromUri(Uri uri) {
        String string = uri.toString();
        int iUU = KK.UU();
        short s = (short) ((iUU | (-8192)) & ((~iUU) | (~(-8192))));
        int iUU2 = KK.UU();
        return Environment.getExternalStorageDirectory().getAbsolutePath() + string.split(LX.pU("S\u0016l;xI4\u0016\\\u0017\u0013J\u0010@", s, (short) (((~(-6271)) & iUU2) | ((~iUU2) & (-6271)))))[1];
    }

    private String getMimetypeForFormat(int i) {
        if (i == 1) {
            int iUU = Xe.UU();
            short s = (short) ((iUU | (-6125)) & ((~iUU) | (~(-6125))));
            int[] iArr = new int["`eZa`+mlf".length()];
            Xr xr = new Xr("`eZa`+mlf");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s & i2) + (s | i2)));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
        if (i != 0) {
            return "";
        }
        short sUU = (short) (Xe.UU() ^ (-24906));
        int iUU2 = Xe.UU();
        short s2 = (short) (((~(-11847)) & iUU2) | ((~iUU2) & (-11847)));
        int[] iArr2 = new int["[`U\\[&bi_b".length()];
        Xr xr2 = new Xr("[`U\\[&bi_b");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s3] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((sUU & s3) + (sUU | s3))) + s2);
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
        }
        return new String(iArr2, 0, s3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v57, types: [int] */
    private String getPicturesPath() {
        String str;
        int iUU = C0478xe.UU();
        short s = (short) (((~(-32430)) & iUU) | ((~iUU) & (-32430)));
        int iUU2 = C0478xe.UU();
        String str2 = new SimpleDateFormat(TL.JU("\u0014PsN50\u000b\u0006\u0013vyZMnQ", s, (short) ((iUU2 | (-25155)) & ((~iUU2) | (~(-25155)))))).format(new Date());
        short sUU = (short) (C0333iU.UU() ^ 3337);
        int[] iArr = new int["%r:F".length()];
        Xr xr = new Xr("%r:F");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i = sUU + s2;
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i) & ((~s3) | (~i))));
            s2 = (s2 & 1) + (s2 | 1);
        }
        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s2)).append(str2);
        if (this.encodingType == 0) {
            int iUU3 = ZK.UU();
            short s4 = (short) (((~7897) & iUU3) | ((~iUU3) & 7897));
            int[] iArr2 = new int["M\t\u000e\u0004".length()];
            Xr xr2 = new Xr("M\t\u000e\u0004");
            int i2 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s5 = s4;
                int i3 = i2;
                while (i3 != 0) {
                    int i4 = s5 ^ i3;
                    i3 = (s5 & i3) << 1;
                    s5 = i4 == true ? 1 : 0;
                }
                iArr2[i2] = abstractC0283bUUU2.kj(s5 + iBj2);
                i2 = (i2 & 1) + (i2 | 1);
            }
            str = new String(iArr2, 0, i2);
        } else {
            short sUU2 = (short) (qd.UU() ^ (-30689));
            int[] iArr3 = new int["\bIF>".length()];
            Xr xr3 = new Xr("\bIF>");
            int i5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i6 = sUU2 + sUU2;
                int i7 = (i6 & i5) + (i6 | i5);
                iArr3[i5] = abstractC0283bUUU3.kj((i7 & iBj3) + (i7 | iBj3));
                i5++;
            }
            str = new String(iArr3, 0, i5);
        }
        String string = sbAppend.append(str).toString();
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        externalStoragePublicDirectory.mkdirs();
        StringBuilder sbAppend2 = new StringBuilder().append(externalStoragePublicDirectory.getAbsolutePath());
        int iUU4 = C0333iU.UU();
        return sbAppend2.append(C0300eb.QU(";", (short) ((iUU4 | 19857) & ((~iUU4) | (~19857))))).append(string).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0400 A[Catch: all -> 0x04f5, TryCatch #10 {all -> 0x04f5, blocks: (B:99:0x03bc, B:103:0x03d3, B:105:0x03de, B:107:0x03e2, B:110:0x03e8, B:112:0x03ec, B:114:0x03f0, B:120:0x040b, B:121:0x0415, B:141:0x0451, B:144:0x0477, B:152:0x048d, B:157:0x0499, B:158:0x049b, B:160:0x04a1, B:161:0x04a4, B:164:0x04aa, B:165:0x04b3, B:167:0x04c6, B:156:0x0495, B:153:0x0490, B:145:0x047b, B:173:0x04d1, B:175:0x04dc, B:174:0x04d5, B:127:0x0426, B:131:0x0432, B:133:0x043a, B:140:0x044e, B:138:0x0449, B:119:0x0400, B:104:0x03d7, B:184:0x04e9, B:186:0x04f4, B:185:0x04ed, B:142:0x0467), top: B:218:0x03bc, inners: #0, #1, #3, #6, #7, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x043a A[Catch: all -> 0x04f5, TryCatch #10 {all -> 0x04f5, blocks: (B:99:0x03bc, B:103:0x03d3, B:105:0x03de, B:107:0x03e2, B:110:0x03e8, B:112:0x03ec, B:114:0x03f0, B:120:0x040b, B:121:0x0415, B:141:0x0451, B:144:0x0477, B:152:0x048d, B:157:0x0499, B:158:0x049b, B:160:0x04a1, B:161:0x04a4, B:164:0x04aa, B:165:0x04b3, B:167:0x04c6, B:156:0x0495, B:153:0x0490, B:145:0x047b, B:173:0x04d1, B:175:0x04dc, B:174:0x04d5, B:127:0x0426, B:131:0x0432, B:133:0x043a, B:140:0x044e, B:138:0x0449, B:119:0x0400, B:104:0x03d7, B:184:0x04e9, B:186:0x04f4, B:185:0x04ed, B:142:0x0467), top: B:218:0x03bc, inners: #0, #1, #3, #6, #7, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0484 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0477 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v174, types: [int] */
    /* JADX WARN: Type inference failed for: r0v196, types: [int] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Bitmap getScaledAndRotatedBitmap(java.lang.String r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.camera.CameraLauncher.getScaledAndRotatedBitmap(java.lang.String):android.graphics.Bitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    private String getTempDirectoryPath() {
        String externalStorageState = Environment.getExternalStorageState();
        int iUU = Bf.UU();
        short s = (short) (((~(-1428)) & iUU) | ((~iUU) & (-1428)));
        int[] iArr = new int["RU\\V]OO".length()];
        Xr xr = new Xr("RU\\V]OO");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s + s2));
            s2 = (s2 & 1) + (s2 | 1);
        }
        File externalCacheDir = externalStorageState.equals(new String(iArr, 0, s2)) ? this.f221cordova.getActivity().getExternalCacheDir() : this.f221cordova.getActivity().getCacheDir();
        externalCacheDir.mkdirs();
        return externalCacheDir.getAbsolutePath();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [int] */
    private Uri getUriFromMediaStore() {
        ContentValues contentValues = new ContentValues();
        int iUU = ZK.UU();
        String strXU = ServiceConnectionC0361kT.XU("tqvoj\u0001\u0007~t", (short) (((~14242) & iUU) | ((~iUU) & 14242)), (short) (ZK.UU() ^ 7799));
        int iUU2 = Bf.UU();
        short s = (short) ((iUU2 | (-15659)) & ((~iUU2) | (~(-15659))));
        int iUU3 = Bf.UU();
        short s2 = (short) ((iUU3 | (-23733)) & ((~iUU3) | (~(-23733))));
        int[] iArr = new int["\u001f\u000bubW\t[Hs\\".length()];
        Xr xr = new Xr("\u001f\u000bubW\t[Hs\\");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(((i * s2) ^ s) + abstractC0283bUUU.bj(iHm));
            i++;
        }
        contentValues.put(strXU, new String(iArr, 0, i));
        try {
            return this.f221cordova.getActivity().getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        } catch (RuntimeException unused) {
            int iUU4 = Bf.UU();
            short s3 = (short) ((iUU4 | (-29141)) & ((~iUU4) | (~(-29141))));
            int[] iArr2 = new int["R?\u001e2\u001f\u0006m @K:V`ea\rsm&G\r[@o\u0017N/\u007fL\u001b\u0005*Kjq,J9".length()];
            Xr xr2 = new Xr("R?\u001e2\u001f\u0006m @K:V`ea\rsm&G\r[@o\u0017N/\u007fL\u001b\u0005*Kjq,J9");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (C0495yd.UU[s4 % C0495yd.UU.length] ^ (s3 + s4)));
                s4 = (s4 & 1) + (s4 | 1);
            }
            String str = new String(iArr2, 0, s4);
            String strGU = ServiceConnectionC0361kT.gU("l\n\u0015\f\u0018\u0006o\u0004\u0017\u000f\u0003\u0007\u0003\u000f", (short) (ZK.UU() ^ 17751));
            LOG.d(strGU, str);
            try {
                return this.f221cordova.getActivity().getContentResolver().insert(MediaStore.Images.Media.INTERNAL_CONTENT_URI, contentValues);
            } catch (RuntimeException unused2) {
                int iUU5 = GZ.UU();
                short s5 = (short) ((iUU5 | 13806) & ((~iUU5) | (~13806)));
                int[] iArr3 = new int["w\u0015!X%O& \u0016 \u0010I\u001d\u0017F\u000f\u0013\u0018\b\u0014\u000f\u0001\u000b=\n\u0001~\u0003y7\n\n\u0004\u0006sxu=".length()];
                Xr xr3 = new Xr("w\u0015!X%O& \u0016 \u0010I\u001d\u0017F\u000f\u0013\u0018\b\u0014\u000f\u0001\u000b=\n\u0001~\u0003y7\n\n\u0004\u0006sxu=");
                int i2 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj = abstractC0283bUUU3.bj(iHm3);
                    int i3 = (s5 & s5) + (s5 | s5) + i2;
                    while (iBj != 0) {
                        int i4 = i3 ^ iBj;
                        iBj = (i3 & iBj) << 1;
                        i3 = i4;
                    }
                    iArr3[i2] = abstractC0283bUUU3.kj(i3);
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = i2 ^ i5;
                        i5 = (i2 & i5) << 1;
                        i2 = i6;
                    }
                }
                LOG.d(strGU, new String(iArr3, 0, i2));
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    private String outputModifiedBitmap(Bitmap bitmap, Uri uri) throws IOException {
        String str;
        String strConcat;
        String realPath = FileHelper.getRealPath(uri, this.f221cordova);
        if (realPath != null) {
            int iLastIndexOf = realPath.lastIndexOf(47);
            int i = 1;
            while (i != 0) {
                int i2 = iLastIndexOf ^ i;
                i = (iLastIndexOf & i) << 1;
                iLastIndexOf = i2;
            }
            strConcat = realPath.substring(iLastIndexOf);
        } else {
            if (this.encodingType == 0) {
                int iUU = C0478xe.UU();
                short s = (short) (((~(-29657)) & iUU) | ((~iUU) & (-29657)));
                int[] iArr = new int["38.".length()];
                Xr xr = new Xr("38.");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = (s | s2) & ((~s) | (~s2));
                    iArr[s2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                    s2 = (s2 & 1) + (s2 | 1);
                }
                str = new String(iArr, 0, s2);
            } else {
                short sUU = (short) (Xe.UU() ^ (-21577));
                short sUU2 = (short) (Xe.UU() ^ (-26337));
                int[] iArr2 = new int["|yq".length()];
                Xr xr2 = new Xr("|yq");
                int i4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s3 = sUU;
                    int i5 = i4;
                    while (i5 != 0) {
                        int i6 = s3 ^ i5;
                        i5 = (s3 & i5) << 1;
                        s3 = i6 == true ? 1 : 0;
                    }
                    iArr2[i4] = abstractC0283bUUU2.kj((s3 + iBj2) - sUU2);
                    i4++;
                }
                str = new String(iArr2, 0, i4);
            }
            int iUU2 = ZK.UU();
            strConcat = C0470xS.kU(".1'-+/,,v", (short) (((~15853) & iUU2) | ((~iUU2) & 15853))).concat(str);
        }
        int iUU3 = C0333iU.UU();
        short s4 = (short) (((~9179) & iUU3) | ((~iUU3) & 9179));
        short sUU3 = (short) (C0333iU.UU() ^ 22229);
        int[] iArr3 = new int["\u001d\u001c\u001b\u001alk\u0002\u0001zba\u0006\u0005\n\t".length()];
        Xr xr3 = new Xr("\u001d\u001c\u001b\u001alk\u0002\u0001zba\u0006\u0005\n\t");
        int i7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s5 = s4;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s5 ^ i8;
                i8 = (s5 & i8) << 1;
                s5 = i9 == true ? 1 : 0;
            }
            int i10 = s5 + iBj3;
            int i11 = sUU3;
            while (i11 != 0) {
                int i12 = i10 ^ i11;
                i11 = (i10 & i11) << 1;
                i10 = i12;
            }
            iArr3[i7] = abstractC0283bUUU3.kj(i10);
            i7++;
        }
        new SimpleDateFormat(new String(iArr3, 0, i7)).format(new Date());
        StringBuilder sbAppend = new StringBuilder().append(getTempDirectoryPath());
        int iUU4 = qd.UU();
        String string = sbAppend.append(C0470xS.bU(":", (short) ((iUU4 | (-18423)) & ((~iUU4) | (~(-18423)))))).append(strConcat).toString();
        FileOutputStream fileOutputStream = new FileOutputStream(string);
        bitmap.compress(this.encodingType == 0 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, this.mQuality, fileOutputStream);
        fileOutputStream.close();
        ExifHelper exifHelper = this.exifData;
        if (exifHelper != null && this.encodingType == 0) {
            try {
                if (this.correctOrientation && this.orientationCorrected) {
                    exifHelper.resetOrientation();
                }
                this.exifData.createOutFile(string);
                this.exifData.writeExifData();
                this.exifData = null;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v98, types: [int] */
    private void performCrop(Uri uri, int i, Intent intent) throws NumberFormatException {
        int i2;
        try {
            int iUU = Bf.UU();
            short s = (short) ((iUU | (-29168)) & ((~iUU) | (~(-29168))));
            int iUU2 = Bf.UU();
            Intent intent2 = new Intent(XW.jU("OAzX43 rd\u001dwA\u0002)z\u0001Z[\u000f\u0016\u001eA\u007fw\u001e8M.\u001e\u0002", s, (short) (((~(-20444)) & iUU2) | ((~iUU2) & (-20444)))));
            short sUU = (short) (Bf.UU() ^ (-11054));
            int[] iArr = new int["#&\u001d\"\u001bca".length()];
            Xr xr = new Xr("#&\u001d\"\u001bca");
            int i3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | i3) & ((~sUU) | (~i3))));
                i3++;
            }
            intent2.setDataAndType(uri, new String(iArr, 0, i3));
            int iUU3 = KK.UU();
            short s2 = (short) (((~(-1221)) & iUU3) | ((~iUU3) & (-1221)));
            int iUU4 = KK.UU();
            intent2.putExtra(LK.qU("j`d\u0015", s2, (short) ((iUU4 | (-1327)) & ((~iUU4) | (~(-1327))))), C0368kv.BU("\t\b\f|", (short) (Xe.UU() ^ (-24660)), (short) (Xe.UU() ^ (-21334))));
            int i4 = this.targetWidth;
            if (i4 > 0) {
                int iUU5 = Xe.UU();
                intent2.putExtra(QS.PU("[`^Y][>", (short) (((~(-32065)) & iUU5) | ((~iUU5) & (-32065)))), i4);
            }
            int i5 = this.targetHeight;
            if (i5 > 0) {
                int iUU6 = ZK.UU();
                short s3 = (short) (((~16552) & iUU6) | ((~iUU6) & 16552));
                int[] iArr2 = new int["Bo`@]*\u001f".length()];
                Xr xr2 = new Xr("Bo`@]*\u001f");
                short s4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
                    short s6 = s3;
                    int i6 = s3;
                    while (i6 != 0) {
                        int i7 = s6 ^ i6;
                        i6 = (s6 & i6) << 1;
                        s6 = i7 == true ? 1 : 0;
                    }
                    iArr2[s4] = abstractC0283bUUU2.kj((s5 ^ (s6 + s4)) + iBj);
                    s4 = (s4 & 1) + (s4 | 1);
                }
                intent2.putExtra(new String(iArr2, 0, s4), i5);
            }
            int i8 = this.targetHeight;
            if (i8 > 0 && (i2 = this.targetWidth) > 0 && i2 == i8) {
                int iUU7 = Bf.UU();
                short s7 = (short) ((iUU7 | (-6873)) & ((~iUU7) | (~(-6873))));
                int iUU8 = Bf.UU();
                intent2.putExtra(LX.pU("JIF'%1\u0012", s7, (short) ((iUU8 | (-14656)) & ((~iUU8) | (~(-14656))))), 1);
                int iUU9 = Bf.UU();
                short s8 = (short) ((iUU9 | (-25129)) & ((~iUU9) | (~(-25129))));
                int[] iArr3 = new int["\t\u001c\u001a\u0010\u000f!\u0007".length()];
                Xr xr3 = new Xr("\t\u001c\u001a\u0010\u000f!\u0007");
                short s9 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    iArr3[s9] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s8 & s9) + (s8 | s9)));
                    int i9 = 1;
                    while (i9 != 0) {
                        int i10 = s9 ^ i9;
                        i9 = (s9 & i9) << 1;
                        s9 = i10 == true ? 1 : 0;
                    }
                }
                intent2.putExtra(new String(iArr3, 0, s9), 1);
            }
            this.croppedUri = Uri.fromFile(createCaptureFile(this.encodingType, System.currentTimeMillis() + ""));
            intent2.addFlags(1);
            intent2.addFlags(2);
            int iUU10 = C0478xe.UU();
            short s10 = (short) (((~(-5947)) & iUU10) | ((~iUU10) & (-5947)));
            short sUU2 = (short) (C0478xe.UU() ^ (-3220));
            int[] iArr4 = new int["7>>;AA".length()];
            Xr xr4 = new Xr("7>>;AA");
            int i11 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj2 = abstractC0283bUUU4.bj(iHm4);
                short s11 = s10;
                int i12 = i11;
                while (i12 != 0) {
                    int i13 = s11 ^ i12;
                    i12 = (s11 & i12) << 1;
                    s11 = i13 == true ? 1 : 0;
                }
                iArr4[i11] = abstractC0283bUUU4.kj((iBj2 - s11) + sUU2);
                i11 = (i11 & 1) + (i11 | 1);
            }
            intent2.putExtra(new String(iArr4, 0, i11), this.croppedUri);
            if (this.f221cordova != null) {
                this.f221cordova.startActivityForResult(this, intent2, 100 + i);
            }
        } catch (ActivityNotFoundException unused) {
            int iUU11 = KK.UU();
            short s12 = (short) (((~(-7332)) & iUU11) | ((~iUU11) & (-7332)));
            int iUU12 = KK.UU();
            short s13 = (short) (((~(-29584)) & iUU12) | ((~iUU12) & (-29584)));
            int[] iArr5 = new int["\ff1ZUR\u001c>\u0016.\u000f2\u0002.(\"o\u001e\u0015\u0015`\tOwGr/Z_Z&\u0001&E\u0010F>,y4q\u0019d".length()];
            Xr xr5 = new Xr("\ff1ZUR\u001c>\u0016.\u000f2\u0002.(\"o\u001e\u0015\u0015`\tOwGr/Z_Z&\u0001&E\u0010F>,y4q\u0019d");
            short s14 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj3 = abstractC0283bUUU5.bj(iHm5);
                int i14 = (s14 * s13) ^ s12;
                while (iBj3 != 0) {
                    int i15 = i14 ^ iBj3;
                    iBj3 = (i14 & iBj3) << 1;
                    i14 = i15;
                }
                iArr5[s14] = abstractC0283bUUU5.kj(i14);
                int i16 = 1;
                while (i16 != 0) {
                    int i17 = s14 ^ i16;
                    i16 = (s14 & i16) << 1;
                    s14 = i17 == true ? 1 : 0;
                }
            }
            String str = new String(iArr5, 0, s14);
            int iUU13 = C0478xe.UU();
            String strVU = C0520zr.VU("\u000evP=a\u000b\u0006[\u0018\u0006t?\r(", (short) (((~(-2974)) & iUU13) | ((~iUU13) & (-2974))));
            LOG.e(strVU, str);
            try {
                processResultFromCamera(i, intent);
            } catch (IOException e) {
                e.printStackTrace();
                LOG.e(strVU, ServiceConnectionC0361kT.gU("_wiirj$wq!wqgqa\u001bnh\u0018]_aY", (short) (C0333iU.UU() ^ 16489)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v142, types: [int] */
    /* JADX WARN: Type inference failed for: r0v216, types: [int] */
    /* JADX WARN: Type inference failed for: r0v292, types: [int] */
    /* JADX WARN: Type inference failed for: r0v348, types: [int] */
    private void processResultFromCamera(int i, Intent intent) throws IOException, NumberFormatException {
        int orientation;
        Uri uriFromFile;
        String str;
        Uri uri;
        Uri uri2;
        ExifHelper exifHelper = new ExifHelper();
        CameraLauncher cameraLauncher = this;
        String strStripFileProtocol = (!cameraLauncher.allowEdit || (uri2 = cameraLauncher.croppedUri) == null) ? cameraLauncher.imageUri.fileName : FileHelper.stripFileProtocol(uri2.toString());
        if (cameraLauncher.encodingType == 0) {
            try {
                exifHelper.createInFile(strStripFileProtocol);
                ExifInterface exifInterface = exifHelper.inFile;
                int iUU = KK.UU();
                short s = (short) ((iUU | (-31690)) & ((~iUU) | (~(-31690))));
                int[] iArr = new int["ov\u001d\u0014\b\n\u0016".length()];
                Xr xr = new Xr("ov\u001d\u0014\b\n\u0016");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i3 = s + s + i2;
                    iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                    i2 = (i2 & 1) + (i2 | 1);
                }
                exifHelper.aperture = exifInterface.getAttribute(new String(iArr, 0, i2));
                ExifInterface exifInterface2 = exifHelper.inFile;
                int iUU2 = KK.UU();
                exifHelper.datetime = exifInterface2.getAttribute(C0300eb.QU("\u00197G9%;<5", (short) ((iUU2 | (-7487)) & ((~iUU2) | (~(-7487))))));
                ExifInterface exifInterface3 = exifHelper.inFile;
                int iUU3 = C0333iU.UU();
                short s2 = (short) ((iUU3 | 21518) & ((~iUU3) | (~21518)));
                int iUU4 = C0333iU.UU();
                exifHelper.exposureTime = exifInterface3.getAttribute(C0290cX.uU("\u0017I@>AB>0\u001e25,", s2, (short) (((~24519) & iUU4) | ((~iUU4) & 24519))));
                exifHelper.flash = exifHelper.inFile.getAttribute(C0470xS.kU("h\u0010\u0006\u0019\u000f", (short) (C0333iU.UU() ^ 286)));
                ExifInterface exifInterface4 = exifHelper.inFile;
                int iUU5 = Xe.UU();
                short s3 = (short) ((iUU5 | (-32431)) & ((~iUU5) | (~(-32431))));
                short sUU = (short) (Xe.UU() ^ (-12214));
                int[] iArr2 = new int["\u001eF96@\u001f7?7C6".length()];
                Xr xr2 = new Xr("\u001eF96@\u001f7?7C6");
                short s4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = (s3 & s4) + (s3 | s4) + abstractC0283bUUU2.bj(iHm2);
                    int i4 = sUU;
                    while (i4 != 0) {
                        int i5 = iBj2 ^ i4;
                        i4 = (iBj2 & i4) << 1;
                        iBj2 = i5;
                    }
                    iArr2[s4] = abstractC0283bUUU2.kj(iBj2);
                    s4 = (s4 & 1) + (s4 | 1);
                }
                exifHelper.focalLength = exifInterface4.getAttribute(new String(iArr2, 0, s4));
                exifHelper.gpsAltitude = exifHelper.inFile.getAttribute(C0470xS.bU("NX\\Kw\u0001v\u0003\u0005tv", (short) (C0478xe.UU() ^ (-25589))));
                ExifInterface exifInterface5 = exifHelper.inFile;
                int iUU6 = qd.UU();
                short s5 = (short) ((iUU6 | (-11967)) & ((~iUU6) | (~(-11967))));
                int iUU7 = qd.UU();
                short s6 = (short) (((~(-1015)) & iUU7) | ((~iUU7) & (-1015)));
                int[] iArr3 = new int["\u0014\u000f}YQ;T\u0012|\u0011Nek\u001d".length()];
                Xr xr3 = new Xr("\u0014\u000f}YQ;T\u0012|\u0011Nek\u001d");
                int i6 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s7 = C0495yd.UU[i6 % C0495yd.UU.length];
                    short s8 = s5;
                    int i7 = s5;
                    while (i7 != 0) {
                        int i8 = s8 ^ i7;
                        i7 = (s8 & i7) << 1;
                        s8 = i8 == true ? 1 : 0;
                    }
                    int i9 = i6 * s6;
                    while (i9 != 0) {
                        int i10 = s8 ^ i9;
                        i9 = (s8 & i9) << 1;
                        s8 = i10 == true ? 1 : 0;
                    }
                    int i11 = s7 ^ s8;
                    iArr3[i6] = abstractC0283bUUU3.kj((i11 & iBj3) + (i11 | iBj3));
                    i6++;
                }
                exifHelper.gpsAltitudeRef = exifInterface5.getAttribute(new String(iArr3, 0, i6));
                ExifInterface exifInterface6 = exifHelper.inFile;
                int iUU8 = KK.UU();
                exifHelper.gpsDateStamp = exifInterface6.getAttribute(uq.vU("t~\u0003t\u0013'\u0019\b*\u0018%)", (short) ((iUU8 | (-17384)) & ((~iUU8) | (~(-17384))))));
                ExifInterface exifInterface7 = exifHelper.inFile;
                int iUU9 = C0478xe.UU();
                short s9 = (short) (((~(-30527)) & iUU9) | ((~iUU9) & (-30527)));
                int iUU10 = C0478xe.UU();
                short s10 = (short) ((iUU10 | (-18164)) & ((~iUU10) | (~(-18164))));
                int[] iArr4 = new int["+\u0002\n\u001c2NXl~v\u0005".length()];
                Xr xr4 = new Xr("+\u0002\n\u001c2NXl~v\u0005");
                int i12 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    iArr4[i12] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - ((i12 * s10) ^ s9));
                    i12++;
                }
                exifHelper.gpsLatitude = exifInterface7.getAttribute(new String(iArr4, 0, i12));
                ExifInterface exifInterface8 = exifHelper.inFile;
                int iUU11 = Bf.UU();
                short s11 = (short) (((~(-17460)) & iUU11) | ((~iUU11) & (-17460)));
                int iUU12 = Bf.UU();
                short s12 = (short) (((~(-20542)) & iUU12) | ((~iUU12) & (-20542)));
                int[] iArr5 = new int["\u0007\u0011\u0015\u000f%9/;=-/\u001d13".length()];
                Xr xr5 = new Xr("\u0007\u0011\u0015\u000f%9/;=-/\u001d13");
                short s13 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    iArr5[s13] = abstractC0283bUUU5.kj((abstractC0283bUUU5.bj(iHm5) - ((s11 & s13) + (s11 | s13))) - s12);
                    int i13 = 1;
                    while (i13 != 0) {
                        int i14 = s13 ^ i13;
                        i13 = (s13 & i13) << 1;
                        s13 = i14 == true ? 1 : 0;
                    }
                }
                exifHelper.gpsLatitudeRef = exifInterface8.getAttribute(new String(iArr5, 0, s13));
                ExifInterface exifInterface9 = exifHelper.inFile;
                int iUU13 = Bf.UU();
                short s14 = (short) (((~(-12182)) & iUU13) | ((~iUU13) & (-12182)));
                int[] iArr6 = new int["\u0018 \"\u001a<:23==++".length()];
                Xr xr6 = new Xr("\u0018 \"\u001a<:23==++");
                int i15 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj4 = abstractC0283bUUU6.bj(iHm6);
                    short s15 = s14;
                    int i16 = s14;
                    while (i16 != 0) {
                        int i17 = s15 ^ i16;
                        i16 = (s15 & i16) << 1;
                        s15 = i17 == true ? 1 : 0;
                    }
                    int i18 = s15 + s14;
                    int i19 = i15;
                    while (i19 != 0) {
                        int i20 = i18 ^ i19;
                        i19 = (i18 & i19) << 1;
                        i18 = i20;
                    }
                    while (iBj4 != 0) {
                        int i21 = i18 ^ iBj4;
                        iBj4 = (i18 & iBj4) << 1;
                        i18 = i21;
                    }
                    iArr6[i15] = abstractC0283bUUU6.kj(i18);
                    i15 = (i15 & 1) + (i15 | 1);
                }
                exifHelper.gpsLongitude = exifInterface9.getAttribute(new String(iArr6, 0, i15));
                ExifInterface exifInterface10 = exifHelper.inFile;
                int iUU14 = C0333iU.UU();
                short s16 = (short) ((iUU14 | 26444) & ((~iUU14) | (~26444)));
                int[] iArr7 = new int["BqdD0\f\u0017;\u0015hS4k\u000fy".length()];
                Xr xr7 = new Xr("BqdD0\f\u0017;\u0015hS4k\u000fy");
                int i22 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    int iBj5 = abstractC0283bUUU7.bj(iHm7);
                    short s17 = C0495yd.UU[i22 % C0495yd.UU.length];
                    int i23 = s16 + s16 + i22;
                    int i24 = (s17 | i23) & ((~s17) | (~i23));
                    iArr7[i22] = abstractC0283bUUU7.kj((i24 & iBj5) + (i24 | iBj5));
                    int i25 = 1;
                    while (i25 != 0) {
                        int i26 = i22 ^ i25;
                        i25 = (i22 & i25) << 1;
                        i22 = i26;
                    }
                }
                exifHelper.gpsLongitudeRef = exifInterface10.getAttribute(new String(iArr7, 0, i22));
                ExifInterface exifInterface11 = exifHelper.inFile;
                int iUU15 = C0333iU.UU();
                short s18 = (short) (((~27461) & iUU15) | ((~iUU15) & 27461));
                int iUU16 = C0333iU.UU();
                short s19 = (short) (((~25466) & iUU16) | ((~iUU16) & 25466));
                int[] iArr8 = new int["+%\u001bxUb\u001f\u0007,V37 ,79hX(".length()];
                Xr xr8 = new Xr("+%\u001bxUb\u001f\u0007,V37 ,79hX(");
                short s20 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int i27 = s20 * s19;
                    iArr8[s20] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - (C0495yd.UU[s20 % C0495yd.UU.length] ^ ((i27 & s18) + (i27 | s18))));
                    int i28 = 1;
                    while (i28 != 0) {
                        int i29 = s20 ^ i28;
                        i28 = (s20 & i28) << 1;
                        s20 = i29 == true ? 1 : 0;
                    }
                }
                exifHelper.gpsProcessingMethod = exifInterface11.getAttribute(new String(iArr8, 0, s20));
                ExifInterface exifInterface12 = exifHelper.inFile;
                short sUU2 = (short) (Bf.UU() ^ (-29015));
                int[] iArr9 = new int["Waeg}\u0003{j\rz\b\f".length()];
                Xr xr9 = new Xr("Waeg}\u0003{j\rz\b\f");
                short s21 = 0;
                while (xr9.zm()) {
                    int iHm9 = xr9.hm();
                    AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                    iArr9[s21] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - ((sUU2 & s21) + (sUU2 | s21)));
                    int i30 = 1;
                    while (i30 != 0) {
                        int i31 = s21 ^ i30;
                        i30 = (s21 & i30) << 1;
                        s21 = i31 == true ? 1 : 0;
                    }
                }
                exifHelper.gpsTimestamp = exifInterface12.getAttribute(new String(iArr9, 0, s21));
                ExifInterface exifInterface13 = exifHelper.inFile;
                int iUU17 = Xe.UU();
                short s22 = (short) ((iUU17 | (-28021)) & ((~iUU17) | (~(-28021))));
                short sUU3 = (short) (Xe.UU() ^ (-12214));
                int[] iArr10 = new int["\u0007\u0012\u000f\u00142())\u0018(<282?".length()];
                Xr xr10 = new Xr("\u0007\u0012\u000f\u00142())\u0018(<282?");
                int i32 = 0;
                while (xr10.zm()) {
                    int iHm10 = xr10.hm();
                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                    iArr10[i32] = abstractC0283bUUU10.kj((abstractC0283bUUU10.bj(iHm10) - ((s22 & i32) + (s22 | i32))) + sUU3);
                    i32++;
                }
                exifHelper.iso = exifInterface13.getAttribute(new String(iArr10, 0, i32));
                ExifInterface exifInterface14 = exifHelper.inFile;
                int iUU18 = qd.UU();
                short s23 = (short) ((iUU18 | (-23655)) & ((~iUU18) | (~(-23655))));
                int iUU19 = qd.UU();
                short s24 = (short) (((~(-2102)) & iUU19) | ((~iUU19) & (-2102)));
                int[] iArr11 = new int["nd\t\u001b".length()];
                Xr xr11 = new Xr("nd\t\u001b");
                short s25 = 0;
                while (xr11.zm()) {
                    int iHm11 = xr11.hm();
                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                    iArr11[s25] = abstractC0283bUUU11.kj(((s25 * s24) ^ s23) + abstractC0283bUUU11.bj(iHm11));
                    int i33 = 1;
                    while (i33 != 0) {
                        int i34 = s25 ^ i33;
                        i33 = (s25 & i33) << 1;
                        s25 = i34 == true ? 1 : 0;
                    }
                }
                exifHelper.make = exifInterface14.getAttribute(new String(iArr11, 0, s25));
                ExifInterface exifInterface15 = exifHelper.inFile;
                int iUU20 = KK.UU();
                short s26 = (short) ((iUU20 | (-17381)) & ((~iUU20) | (~(-17381))));
                int[] iArr12 = new int["}L1\u0018{".length()];
                Xr xr12 = new Xr("}L1\u0018{");
                int i35 = 0;
                while (xr12.zm()) {
                    int iHm12 = xr12.hm();
                    AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                    int iBj6 = abstractC0283bUUU12.bj(iHm12);
                    short s27 = C0495yd.UU[i35 % C0495yd.UU.length];
                    short s28 = s26;
                    int i36 = i35;
                    while (i36 != 0) {
                        int i37 = s28 ^ i36;
                        i36 = (s28 & i36) << 1;
                        s28 = i37 == true ? 1 : 0;
                    }
                    iArr12[i35] = abstractC0283bUUU12.kj(iBj6 - ((s27 | s28) & ((~s27) | (~s28))));
                    i35 = (i35 & 1) + (i35 | 1);
                }
                exifHelper.model = exifInterface15.getAttribute(new String(iArr12, 0, i35));
                ExifInterface exifInterface16 = exifHelper.inFile;
                short sUU4 = (short) (Xe.UU() ^ (-350));
                int[] iArr13 = new int["b\u0005zu}\u0003n\u0001tyw".length()];
                Xr xr13 = new Xr("b\u0005zu}\u0003n\u0001tyw");
                short s29 = 0;
                while (xr13.zm()) {
                    int iHm13 = xr13.hm();
                    AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                    iArr13[s29] = abstractC0283bUUU13.kj(sUU4 + s29 + abstractC0283bUUU13.bj(iHm13));
                    s29 = (s29 & 1) + (s29 | 1);
                }
                exifHelper.orientation = exifInterface16.getAttribute(new String(iArr13, 0, s29));
                exifHelper.whiteBalance = exifHelper.inFile.getAttribute(C0317gZ.KU("y\n\n\u0014\u0004_}\b{\b{|", (short) (C0478xe.UU() ^ (-10058))));
                orientation = exifHelper.getOrientation();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            orientation = 0;
        }
        Bitmap scaledAndRotatedBitmap = null;
        if (cameraLauncher.saveToPhotoAlbum) {
            int iUU21 = C0478xe.UU();
            String str2 = new SimpleDateFormat(C0300eb.QU("NOPQ\u001e\u001f78,\u0016\u0017=6=>", (short) ((iUU21 | (-11004)) & ((~iUU21) | (~(-11004)))))).format(new Date());
            int iUU22 = Xe.UU();
            short s30 = (short) ((iUU22 | (-12644)) & ((~iUU22) | (~(-12644))));
            int iUU23 = Xe.UU();
            StringBuilder sbAppend = new StringBuilder(C0290cX.uU(";>7N", s30, (short) (((~(-27304)) & iUU23) | ((~iUU23) & (-27304))))).append(str2);
            if (cameraLauncher.encodingType == 0) {
                int iUU24 = GZ.UU();
                str = C0470xS.kU("Y\u0017\u001e\u0016", (short) ((iUU24 | 25113) & ((~iUU24) | (~25113))));
            } else {
                short sUU5 = (short) (Bf.UU() ^ (-30891));
                int iUU25 = Bf.UU();
                short s31 = (short) (((~(-26922)) & iUU25) | ((~iUU25) & (-26922)));
                int[] iArr14 = new int["%fc[".length()];
                Xr xr14 = new Xr("%fc[");
                short s32 = 0;
                while (xr14.zm()) {
                    int iHm14 = xr14.hm();
                    AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                    int iBj7 = abstractC0283bUUU14.bj(iHm14);
                    int i38 = sUU5 + s32;
                    while (iBj7 != 0) {
                        int i39 = i38 ^ iBj7;
                        iBj7 = (i38 & iBj7) << 1;
                        i38 = i39;
                    }
                    int i40 = s31;
                    while (i40 != 0) {
                        int i41 = i38 ^ i40;
                        i40 = (i38 & i40) << 1;
                        i38 = i41;
                    }
                    iArr14[s32] = abstractC0283bUUU14.kj(i38);
                    s32 = (s32 & 1) + (s32 | 1);
                }
                str = new String(iArr14, 0, s32);
            }
            String string = sbAppend.append(str).toString();
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            externalStoragePublicDirectory.mkdirs();
            StringBuilder sbAppend2 = new StringBuilder().append(externalStoragePublicDirectory.getAbsolutePath());
            short sUU6 = (short) (qd.UU() ^ (-14424));
            int[] iArr15 = new int[";".length()];
            Xr xr15 = new Xr(";");
            int i42 = 0;
            while (xr15.zm()) {
                int iHm15 = xr15.hm();
                AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                int iBj8 = abstractC0283bUUU15.bj(iHm15);
                int i43 = sUU6 + sUU6;
                int i44 = i42;
                while (i44 != 0) {
                    int i45 = i43 ^ i44;
                    i44 = (i43 & i44) << 1;
                    i43 = i45;
                }
                iArr15[i42] = abstractC0283bUUU15.kj(iBj8 - i43);
                int i46 = 1;
                while (i46 != 0) {
                    int i47 = i42 ^ i46;
                    i46 = (i42 & i46) << 1;
                    i42 = i47;
                }
            }
            uriFromFile = Uri.fromFile(new File(sbAppend2.append(new String(iArr15, 0, i42)).append(string).toString()));
            if (!cameraLauncher.allowEdit || (uri = cameraLauncher.croppedUri) == null) {
                cameraLauncher.writeUncompressedImage(cameraLauncher.imageUri.getFileUri(), uriFromFile);
            } else {
                cameraLauncher.writeUncompressedImage(uri, uriFromFile);
            }
            cameraLauncher = cameraLauncher;
            int iUU26 = Xe.UU();
            short s33 = (short) (((~(-29582)) & iUU26) | ((~iUU26) & (-29582)));
            int iUU27 = Xe.UU();
            Intent intent2 = new Intent(XW.jU(" 2mR\buD\u0015K\"Z\u0006tpS^<\u000boF2l\u0015Un3\u0010#\u000b5Cf.{Vp~\u001c~?\u001417u>", s33, (short) (((~(-27221)) & iUU27) | ((~iUU27) & (-27221)))));
            intent2.setData(uriFromFile);
            cameraLauncher.f221cordova.getActivity().sendBroadcast(intent2);
        } else {
            uriFromFile = null;
        }
        int iUU28 = C0478xe.UU();
        String strVU = uq.vU("{\u0016\u0006\b\u000f\t@\u0016\u001eO\u0010 \u0010\r\u001d\u000f6y}\n\u007ft\u00012", (short) (((~(-28175)) & iUU28) | ((~iUU28) & (-28175))));
        int iUU29 = Bf.UU();
        short s34 = (short) (((~(-24223)) & iUU29) | ((~iUU29) & (-24223)));
        short sUU7 = (short) (Bf.UU() ^ (-32192));
        int[] iArr16 = new int["p\b.V>W5b\u0001lB{K'I\u001cK\u0013)\u000e]\fA\u0016<\u001ft*;#4P@\u0004\u0012wk\u001bt\ny".length()];
        Xr xr16 = new Xr("p\b.V>W5b\u0001lB{K'I\u001cK\u0013)\u000e]\fA\u0016<\u001ft*;#4P@\u0004\u0012wk\u001bt\ny");
        int i48 = 0;
        while (xr16.zm()) {
            int iHm16 = xr16.hm();
            AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
            int iBj9 = abstractC0283bUUU16.bj(iHm16);
            int i49 = i48 * sUU7;
            iArr16[i48] = abstractC0283bUUU16.kj(iBj9 - (((~s34) & i49) | ((~i49) & s34)));
            i48++;
        }
        String str3 = new String(iArr16, 0, i48);
        short sUU8 = (short) (KK.UU() ^ (-8465));
        short sUU9 = (short) (KK.UU() ^ (-11326));
        int[] iArr17 = new int["Ts\u0001y\bwcy\u000f\t~\u0005\u0003\u0011".length()];
        Xr xr17 = new Xr("Ts\u0001y\bwcy\u000f\t~\u0005\u0003\u0011");
        int i50 = 0;
        while (xr17.zm()) {
            int iHm17 = xr17.hm();
            AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
            int iBj10 = abstractC0283bUUU17.bj(iHm17);
            short s35 = sUU8;
            int i51 = i50;
            while (i51 != 0) {
                int i52 = s35 ^ i51;
                i51 = (s35 & i51) << 1;
                s35 = i52 == true ? 1 : 0;
            }
            iArr17[i50] = abstractC0283bUUU17.kj((iBj10 - s35) - sUU9);
            i50++;
        }
        String str4 = new String(iArr17, 0, i50);
        if (i == 0) {
            scaledAndRotatedBitmap = cameraLauncher.getScaledAndRotatedBitmap(strStripFileProtocol);
            if (scaledAndRotatedBitmap == null) {
                Bundle extras = intent.getExtras();
                int iUU30 = qd.UU();
                scaledAndRotatedBitmap = (Bitmap) extras.get(QS.PU("vr\u0005p", (short) (((~(-24063)) & iUU30) | ((~iUU30) & (-24063)))));
            }
            if (scaledAndRotatedBitmap == null) {
                LOG.d(str4, str3);
                cameraLauncher.failPicture(strVU);
                return;
            } else {
                cameraLauncher.processPicture(scaledAndRotatedBitmap, cameraLauncher.encodingType);
                if (!cameraLauncher.saveToPhotoAlbum) {
                    cameraLauncher.checkForDuplicateImage(0);
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException();
            }
            if (cameraLauncher.targetHeight != -1 || cameraLauncher.targetWidth != -1 || cameraLauncher.mQuality != 100 || cameraLauncher.correctOrientation) {
                Uri uriFromFile2 = Uri.fromFile(cameraLauncher.createCaptureFile(cameraLauncher.encodingType, System.currentTimeMillis() + ""));
                scaledAndRotatedBitmap = cameraLauncher.getScaledAndRotatedBitmap(strStripFileProtocol);
                if (scaledAndRotatedBitmap == null) {
                    LOG.d(str4, str3);
                    cameraLauncher.failPicture(strVU);
                    return;
                }
                OutputStream outputStreamOpenOutputStream = cameraLauncher.f221cordova.getActivity().getContentResolver().openOutputStream(uriFromFile2);
                scaledAndRotatedBitmap.compress(cameraLauncher.encodingType == 0 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, cameraLauncher.mQuality, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
                if (cameraLauncher.encodingType == 0) {
                    String path = uriFromFile2.getPath();
                    if (orientation != 1) {
                        exifHelper.resetOrientation();
                    }
                    exifHelper.createOutFile(path);
                    exifHelper.writeExifData();
                }
                cameraLauncher.callbackContext.success(uriFromFile2.toString());
            } else if (cameraLauncher.saveToPhotoAlbum) {
                cameraLauncher.callbackContext.success(uriFromFile.toString());
            } else {
                Uri uriFromFile3 = Uri.fromFile(cameraLauncher.createCaptureFile(cameraLauncher.encodingType, System.currentTimeMillis() + ""));
                if (!cameraLauncher.allowEdit || cameraLauncher.croppedUri == null) {
                    cameraLauncher.writeUncompressedImage(cameraLauncher.imageUri.getFileUri(), uriFromFile3);
                } else {
                    String string2 = cameraLauncher.croppedUri.toString();
                    short sUU10 = (short) (qd.UU() ^ (-19988));
                    int[] iArr18 = new int["\bBr\u0005\rf7\fZ^a\u0005Mg".length()];
                    Xr xr18 = new Xr("\bBr\u0005\rf7\fZ^a\u0005Mg");
                    short s36 = 0;
                    while (xr18.zm()) {
                        int iHm18 = xr18.hm();
                        AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                        int iBj11 = abstractC0283bUUU18.bj(iHm18);
                        short s37 = C0495yd.UU[s36 % C0495yd.UU.length];
                        short s38 = sUU10;
                        int i53 = sUU10;
                        while (i53 != 0) {
                            int i54 = s38 ^ i53;
                            i53 = (s38 & i53) << 1;
                            s38 = i54 == true ? 1 : 0;
                        }
                        int i55 = s37 ^ (s38 + s36);
                        while (iBj11 != 0) {
                            int i56 = i55 ^ iBj11;
                            iBj11 = (i55 & iBj11) << 1;
                            i55 = i56;
                        }
                        iArr18[s36] = abstractC0283bUUU18.kj(i55);
                        s36 = (s36 & 1) + (s36 | 1);
                    }
                    cameraLauncher.writeUncompressedImage(Uri.fromFile(new File(Environment.getExternalStorageDirectory().getAbsolutePath() + string2.split(new String(iArr18, 0, s36))[1])), uriFromFile3);
                }
                cameraLauncher.callbackContext.success(uriFromFile3.toString());
            }
        }
        Uri fileUri = cameraLauncher.imageUri.getFileUri();
        CameraLauncher cameraLauncher2 = cameraLauncher;
        if (scaledAndRotatedBitmap != null) {
            scaledAndRotatedBitmap.recycle();
        }
        new File(FileHelper.stripFileProtocol(fileUri.toString())).delete();
        cameraLauncher2.checkForDuplicateImage(1);
        if (cameraLauncher2.saveToPhotoAlbum && uriFromFile != null) {
            cameraLauncher2.scanMe = uriFromFile;
            MediaScannerConnection mediaScannerConnection = cameraLauncher2.conn;
            if (mediaScannerConnection != null) {
                mediaScannerConnection.disconnect();
            }
            MediaScannerConnection mediaScannerConnection2 = new MediaScannerConnection(cameraLauncher2.f221cordova.getActivity().getApplicationContext(), cameraLauncher2);
            cameraLauncher2.conn = mediaScannerConnection2;
            mediaScannerConnection2.connect();
        }
        System.gc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v147, types: [int] */
    /* JADX WARN: Type inference failed for: r0v208, types: [int] */
    /* JADX WARN: Type inference failed for: r0v59, types: [int] */
    public void processResultFromGallery(int i, Intent intent) throws IOException {
        Bitmap scaledAndRotatedBitmap;
        String str;
        String strConcat;
        short sUU = (short) (KK.UU() ^ (-25011));
        int iUU = KK.UU();
        String strPU = LX.pU("\u0005)Wk\u000bhm", sUU, (short) (((~(-12929)) & iUU) | ((~iUU) & (-12929))));
        Uri data = intent.getData();
        if (data == null && (data = this.croppedUri) == null) {
            failPicture(C0470xS.UU("\u0004\f\u0004\u00059~|\u0011~>\u0006\u0013\u0011\u0010C\u0015\u000e\u0016\u001c\u0018I\u0017\u0015\u000f \u0010\"*", (short) (Xe.UU() ^ (-1390))));
            return;
        }
        String realPath = FileHelper.getRealPath(data, this.f221cordova);
        int iUU2 = qd.UU();
        short s = (short) (((~(-21155)) & iUU2) | ((~iUU2) & (-21155)));
        int iUU3 = qd.UU();
        short s2 = (short) ((iUU3 | (-19513)) & ((~iUU3) | (~(-19513))));
        int[] iArr = new int["9]a[\u0017dh]\\pll\u001fit<#".length()];
        Xr xr = new Xr("9]a[\u0017dh]\\pll\u001fit<#");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i3 = i2;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
            int i5 = iBj - s3;
            iArr[i2] = abstractC0283bUUU.kj((i5 & s2) + (i5 | s2));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i2 ^ i6;
                i6 = (i2 & i6) << 1;
                i2 = i7;
            }
        }
        String str2 = new String(iArr, 0, i2) + realPath;
        int iUU4 = GZ.UU();
        short s4 = (short) ((iUU4 | 1241) & ((~iUU4) | (~1241)));
        int iUU5 = GZ.UU();
        short s5 = (short) ((iUU5 | 6688) & ((~iUU5) | (~6688)));
        int[] iArr2 = new int["R*\nS\u0010X\u0016bH\u001dC\u0018g.".length()];
        Xr xr2 = new Xr("R*\nS\u0010X\u0016bH\u001dC\u0018g.");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i8 = (s6 * s5) ^ s4;
            iArr2[s6] = abstractC0283bUUU2.kj((i8 & iBj2) + (i8 | iBj2));
            s6 = (s6 & 1) + (s6 | 1);
        }
        String str3 = new String(iArr2, 0, s6);
        LOG.d(str3, str2);
        if (this.mediaType != 0) {
            this.callbackContext.success(realPath);
            return;
        }
        String string = data.toString();
        String mimeType = FileHelper.getMimeType(string, this.f221cordova);
        if (this.targetHeight == -1 && this.targetWidth == -1 && ((i == 1 || i == 2) && !this.correctOrientation && mimeType.equalsIgnoreCase(getMimetypeForFormat(this.encodingType)))) {
            this.callbackContext.success(string);
            return;
        }
        int iUU6 = Xe.UU();
        short s7 = (short) (((~(-29795)) & iUU6) | ((~iUU6) & (-29795)));
        int[] iArr3 = new int["+\\B \\Pmb\u00104".length()];
        Xr xr3 = new Xr("+\\B \\Pmb\u00104");
        int i9 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s8 = C0495yd.UU[i9 % C0495yd.UU.length];
            int i10 = (s7 & i9) + (s7 | i9);
            iArr3[i9] = abstractC0283bUUU3.kj(iBj3 - (((~i10) & s8) | ((~s8) & i10)));
            i9++;
        }
        boolean zEqualsIgnoreCase = new String(iArr3, 0, i9).equalsIgnoreCase(mimeType);
        short sUU2 = (short) (Xe.UU() ^ (-12807));
        int[] iArr4 = new int["a7{~\t{w\u00040wo\u0004q+k)v|rq$lobgd\u001em]ob\u0019gi\u0016W]g_R`".length()];
        Xr xr4 = new Xr("a7{~\t{w\u00040wo\u0004q+k)v|rq$lobgd\u001em]ob\u0019gi\u0016W]g_R`");
        int i11 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[i11] = abstractC0283bUUU4.kj(sUU2 + i11 + abstractC0283bUUU4.bj(iHm4));
            i11++;
        }
        String str4 = new String(iArr4, 0, i11);
        if (!zEqualsIgnoreCase) {
            int iUU7 = ZK.UU();
            short s9 = (short) ((iUU7 | 10915) & ((~iUU7) | (~10915)));
            int[] iArr5 = new int["CF9>;\u0004DA9".length()];
            Xr xr5 = new Xr("CF9>;\u0004DA9");
            int i12 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                int i13 = (s9 & s9) + (s9 | s9);
                int i14 = (i13 & i12) + (i13 | i12);
                iArr5[i12] = abstractC0283bUUU5.kj((i14 & iBj4) + (i14 | iBj4));
                int i15 = 1;
                while (i15 != 0) {
                    int i16 = i12 ^ i15;
                    i15 = (i12 & i15) << 1;
                    i12 = i16;
                }
            }
            if (!new String(iArr5, 0, i12).equalsIgnoreCase(mimeType)) {
                LOG.d(str3, str4);
                failPicture(C0300eb.QU("\u0003\u001d\u0011\u0013\u001e\u0018S)%V*\u001e.-%\"\u0014\u0004?\u0011\u0003\u0017\fD\u001a\u0016G\u0019\u0013\u000e \"@4p", (short) (KK.UU() ^ (-27897))));
                return;
            }
        }
        try {
            scaledAndRotatedBitmap = getScaledAndRotatedBitmap(string);
        } catch (IOException e) {
            e.printStackTrace();
            scaledAndRotatedBitmap = null;
        }
        if (scaledAndRotatedBitmap == null) {
            LOG.d(str3, str4);
            int iUU8 = Bf.UU();
            short s10 = (short) ((iUU8 | (-11351)) & ((~iUU8) | (~(-11351))));
            short sUU3 = (short) (Bf.UU() ^ (-125));
            int[] iArr6 = new int["s\f}}\u0007~8\f\u00065w\u0006wr\u0005t.ou\u007fwjx(".length()];
            Xr xr6 = new Xr("s\f}}\u0007~8\f\u00065w\u0006wr\u0005t.ou\u007fwjx(");
            int i17 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj5 = abstractC0283bUUU6.bj(iHm6);
                short s11 = s10;
                int i18 = i17;
                while (i18 != 0) {
                    int i19 = s11 ^ i18;
                    i18 = (s11 & i18) << 1;
                    s11 = i19 == true ? 1 : 0;
                }
                while (iBj5 != 0) {
                    int i20 = s11 ^ iBj5;
                    iBj5 = (s11 & iBj5) << 1;
                    s11 = i20 == true ? 1 : 0;
                }
                iArr6[i17] = abstractC0283bUUU6.kj(s11 - sUU3);
                i17++;
            }
            failPicture(new String(iArr6, 0, i17));
            return;
        }
        if (i == 0) {
            processPicture(scaledAndRotatedBitmap, this.encodingType);
        } else if (i == 1 || i == 2) {
            if ((this.targetHeight <= 0 || this.targetWidth <= 0) && (!(this.correctOrientation && this.orientationCorrected) && mimeType.equalsIgnoreCase(getMimetypeForFormat(this.encodingType)))) {
                this.callbackContext.success(realPath);
            } else {
                try {
                    String realPath2 = FileHelper.getRealPath(data, this.f221cordova);
                    if (realPath2 != null) {
                        strConcat = realPath2.substring(realPath2.lastIndexOf(47) + 1);
                    } else {
                        if (this.encodingType == 0) {
                            int iUU9 = C0333iU.UU();
                            short s12 = (short) (((~28822) & iUU9) | ((~iUU9) & 28822));
                            int[] iArr7 = new int["\t\u0010\b".length()];
                            Xr xr7 = new Xr("\t\u0010\b");
                            int i21 = 0;
                            while (xr7.zm()) {
                                int iHm7 = xr7.hm();
                                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                int iBj6 = abstractC0283bUUU7.bj(iHm7);
                                short s13 = s12;
                                int i22 = s12;
                                while (i22 != 0) {
                                    int i23 = s13 ^ i22;
                                    i22 = (s13 & i22) << 1;
                                    s13 = i23 == true ? 1 : 0;
                                }
                                int i24 = (s13 & s12) + (s13 | s12);
                                int i25 = i21;
                                while (i25 != 0) {
                                    int i26 = i24 ^ i25;
                                    i25 = (i24 & i25) << 1;
                                    i24 = i26;
                                }
                                iArr7[i21] = abstractC0283bUUU7.kj(iBj6 - i24);
                                int i27 = 1;
                                while (i27 != 0) {
                                    int i28 = i21 ^ i27;
                                    i27 = (i21 & i27) << 1;
                                    i21 = i28;
                                }
                            }
                            str = new String(iArr7, 0, i21);
                        } else {
                            int iUU10 = C0478xe.UU();
                            short s14 = (short) (((~(-30006)) & iUU10) | ((~iUU10) & (-30006)));
                            short sUU4 = (short) (C0478xe.UU() ^ (-5282));
                            int[] iArr8 = new int["URJ".length()];
                            Xr xr8 = new Xr("URJ");
                            int i29 = 0;
                            while (xr8.zm()) {
                                int iHm8 = xr8.hm();
                                AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                                int iBj7 = abstractC0283bUUU8.bj(iHm8);
                                short s15 = s14;
                                int i30 = i29;
                                while (i30 != 0) {
                                    int i31 = s15 ^ i30;
                                    i30 = (s15 & i30) << 1;
                                    s15 = i31 == true ? 1 : 0;
                                }
                                int i32 = s15 + iBj7;
                                int i33 = sUU4;
                                while (i33 != 0) {
                                    int i34 = i32 ^ i33;
                                    i33 = (i32 & i33) << 1;
                                    i32 = i34;
                                }
                                iArr8[i29] = abstractC0283bUUU8.kj(i32);
                                i29++;
                            }
                            str = new String(iArr8, 0, i29);
                        }
                        int iUU11 = Bf.UU();
                        short s16 = (short) (((~(-3470)) & iUU11) | ((~iUU11) & (-3470)));
                        int[] iArr9 = new int["\f\u000f\u0005\u000b\t\r\n\nT".length()];
                        Xr xr9 = new Xr("\f\u000f\u0005\u000b\t\r\n\nT");
                        int i35 = 0;
                        while (xr9.zm()) {
                            int iHm9 = xr9.hm();
                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                            int iBj8 = abstractC0283bUUU9.bj(iHm9);
                            int i36 = s16 + s16;
                            int i37 = i35;
                            while (i37 != 0) {
                                int i38 = i36 ^ i37;
                                i37 = (i36 & i37) << 1;
                                i36 = i38;
                            }
                            iArr9[i35] = abstractC0283bUUU9.kj(iBj8 - i36);
                            i35++;
                        }
                        strConcat = new String(iArr9, 0, i35).concat(str);
                    }
                    short sUU5 = (short) (qd.UU() ^ (-27063));
                    int iUU12 = qd.UU();
                    short s17 = (short) ((iUU12 | (-9811)) & ((~iUU12) | (~(-9811))));
                    int[] iArr10 = new int["hRCH\u000f\u000fN*h1OBQ!v".length()];
                    Xr xr10 = new Xr("hRCH\u000f\u000fN*h1OBQ!v");
                    short s18 = 0;
                    while (xr10.zm()) {
                        int iHm10 = xr10.hm();
                        AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                        int iBj9 = abstractC0283bUUU10.bj(iHm10);
                        short s19 = C0495yd.UU[s18 % C0495yd.UU.length];
                        int i39 = sUU5 + sUU5;
                        int i40 = s18 * s17;
                        while (i40 != 0) {
                            int i41 = i39 ^ i40;
                            i40 = (i39 & i40) << 1;
                            i39 = i41;
                        }
                        iArr10[s18] = abstractC0283bUUU10.kj((s19 ^ i39) + iBj9);
                        s18 = (s18 & 1) + (s18 | 1);
                    }
                    new SimpleDateFormat(new String(iArr10, 0, s18)).format(new Date());
                    StringBuilder sbAppend = new StringBuilder().append(getTempDirectoryPath());
                    int iUU13 = Xe.UU();
                    short s20 = (short) (((~(-13624)) & iUU13) | ((~iUU13) & (-13624)));
                    int[] iArr11 = new int["\u001a".length()];
                    Xr xr11 = new Xr("\u001a");
                    int i42 = 0;
                    while (xr11.zm()) {
                        int iHm11 = xr11.hm();
                        AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                        iArr11[i42] = abstractC0283bUUU11.kj(abstractC0283bUUU11.bj(iHm11) - (((~i42) & s20) | ((~s20) & i42)));
                        i42 = (i42 & 1) + (i42 | 1);
                    }
                    String string2 = sbAppend.append(new String(iArr11, 0, i42)).append(strConcat).toString();
                    FileOutputStream fileOutputStream = new FileOutputStream(string2);
                    scaledAndRotatedBitmap.compress(this.encodingType == 0 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, this.mQuality, fileOutputStream);
                    fileOutputStream.close();
                    ExifHelper exifHelper = this.exifData;
                    if (exifHelper != null && this.encodingType == 0) {
                        try {
                            if (this.correctOrientation && this.orientationCorrected) {
                                exifHelper.resetOrientation();
                            }
                            this.exifData.createOutFile(string2);
                            this.exifData.writeExifData();
                            this.exifData = null;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    CallbackContext callbackContext = this.callbackContext;
                    StringBuilder sbAppend2 = new StringBuilder(strPU).append(string2);
                    int iUU14 = Xe.UU();
                    callbackContext.success(sbAppend2.append(LK.qU(JWKParameterNames.OCT_KEY_VALUE, (short) (((~(-5301)) & iUU14) | ((~iUU14) & (-5301))), (short) (Xe.UU() ^ (-24872)))).append(System.currentTimeMillis()).toString());
                } catch (Exception e3) {
                    e3.printStackTrace();
                    int iUU15 = C0333iU.UU();
                    short s21 = (short) ((iUU15 | 523) & ((~iUU15) | (~523)));
                    short sUU6 = (short) (C0333iU.UU() ^ 23914);
                    int[] iArr12 = new int["u$%#'U)\u001d-,$!3'-'`+0%,+t".length()];
                    Xr xr12 = new Xr("u$%#'U)\u001d-,$!3'-'`+0%,+t");
                    short s22 = 0;
                    while (xr12.zm()) {
                        int iHm12 = xr12.hm();
                        AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                        iArr12[s22] = abstractC0283bUUU12.kj((abstractC0283bUUU12.bj(iHm12) - ((s21 & s22) + (s21 | s22))) - sUU6);
                        s22 = (s22 & 1) + (s22 | 1);
                    }
                    failPicture(new String(iArr12, 0, s22));
                }
            }
        }
        if (scaledAndRotatedBitmap != null) {
            scaledAndRotatedBitmap.recycle();
        }
        System.gc();
    }

    private Cursor queryImgDB(Uri uri) {
        ContentResolver contentResolver = this.f221cordova.getActivity().getContentResolver();
        String[] strArr = new String[1];
        int iUU = Bf.UU();
        short s = (short) (((~(-31606)) & iUU) | ((~iUU) & (-31606)));
        int[] iArr = new int["V_Y".length()];
        Xr xr = new Xr("V_Y");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s;
            int i3 = s;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            int i5 = (i2 & i) + (i2 | i);
            iArr[i] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i ^ i6;
                i6 = (i & i6) << 1;
                i = i7;
            }
        }
        strArr[0] = new String(iArr, 0, i);
        return contentResolver.query(uri, strArr, null, null, null);
    }

    private void refreshGallery(Uri uri) {
        int iUU = C0333iU.UU();
        Intent intent = new Intent(Lq.xU("fIOz3\u0002\u0017rtLV\u001fr\u0001\u001c,\u000b\bG3\traWM,\u0005K3sK3\u001dp'p\u0013\u001d$!,=\u0013yc", (short) (((~14450) & iUU) | ((~iUU) & 14450))));
        intent.setData(uri);
        this.f221cordova.getActivity().sendBroadcast(intent);
    }

    private void scanForGallery(Uri uri) {
        this.scanMe = uri;
        MediaScannerConnection mediaScannerConnection = this.conn;
        if (mediaScannerConnection != null) {
            mediaScannerConnection.disconnect();
        }
        MediaScannerConnection mediaScannerConnection2 = new MediaScannerConnection(this.f221cordova.getActivity().getApplicationContext(), this);
        this.conn = mediaScannerConnection2;
        mediaScannerConnection2.connect();
    }

    private Uri whichContentStore() {
        String externalStorageState = Environment.getExternalStorageState();
        int iUU = GZ.UU();
        short s = (short) ((iUU | 25050) & ((~iUU) | (~25050)));
        int iUU2 = GZ.UU();
        return externalStorageState.equals(LX.pU("\u0017;!vC\u0002\u000b", s, (short) ((iUU2 | 15437) & ((~iUU2) | (~15437))))) ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.INTERNAL_CONTENT_URI;
    }

    private void writeUncompressedImage(Uri uri, Uri uri2) throws IOException {
        writeUncompressedImage(new FileInputStream(FileHelper.stripFileProtocol(uri.toString())), uri2);
    }

    private void writeUncompressedImage(InputStream inputStream, Uri uri) throws IOException {
        int iUU = Bf.UU();
        short s = (short) (((~(-15189)) & iUU) | ((~iUU) & (-15189)));
        int[] iArr = new int["f\u001b\u0007\n\u0016\u001b\u0011\u0018\u0018J#\u0015\u0017\u001b\u0015P\u0015\u001f#(\u001f%\u001fX $(\"](.177c8:9-*7x".length()];
        Xr xr = new Xr("f\u001b\u0007\n\u0016\u001b\u0011\u0018\u0018J#\u0015\u0017\u001b\u0015P\u0015\u001f#(\u001f%\u001fX $(\"](.177c8:9-*7x");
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
            iArr[i] = abstractC0283bUUU.kj(iBj - s2);
            i = (i & 1) + (i | 1);
        }
        String str = new String(iArr, 0, i);
        int iUU2 = C0333iU.UU();
        short s3 = (short) (((~26986) & iUU2) | ((~iUU2) & 26986));
        int iUU3 = C0333iU.UU();
        short s4 = (short) (((~4317) & iUU3) | ((~iUU3) & 4317));
        int[] iArr2 = new int["\n>*-9>4;;mF8:>8s8BFKBHB{LSSPVV\u0003WYXLIV\u0018".length()];
        Xr xr2 = new Xr("\n>*-9>4;;mF8:>8s8BFKBHB{LSSPVV\u0003WYXLIV\u0018");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (s3 + i4)) + s4);
            i4++;
        }
        String str2 = new String(iArr2, 0, i4);
        int iUU4 = Bf.UU();
        String strJU = TL.JU("bW\\-v<\u0018\u0006W'\u0015F$(", (short) (((~(-19645)) & iUU4) | ((~iUU4) & (-19645))), (short) (Bf.UU() ^ (-338)));
        OutputStream outputStreamOpenOutputStream = null;
        try {
            outputStreamOpenOutputStream = this.f221cordova.getActivity().getContentResolver().openOutputStream(uri);
            byte[] bArr = new byte[4096];
            while (true) {
                int i5 = inputStream.read(bArr);
                if (i5 == -1) {
                    break;
                } else {
                    outputStreamOpenOutputStream.write(bArr, 0, i5);
                }
            }
            outputStreamOpenOutputStream.flush();
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (IOException unused) {
                    LOG.d(strJU, str2);
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    LOG.d(strJU, str);
                }
            }
        } finally {
        }
    }

    public int[] calculateAspectRatio(int i, int i2) {
        int i3 = this.targetWidth;
        int i4 = this.targetHeight;
        if (i3 > 0 || i4 > 0) {
            if (i3 <= 0 || i4 > 0) {
                if (i3 > 0 || i4 <= 0) {
                    double d = i3 / i4;
                    double d2 = i / i2;
                    if (d2 > d) {
                        i2 = (i2 * i3) / i;
                    } else {
                        i = d2 < d ? (i * i4) / i2 : i3;
                    }
                } else {
                    i = (int) ((i4 / i2) * i);
                }
                i2 = i4;
            } else {
                i2 = (int) ((i3 / i) * i2);
            }
            i = i3;
        }
        return new int[]{i, i2};
    }

    public void callTakePicture(int i, int i2) {
        boolean z;
        boolean z2;
        String[] strArr;
        int iUU = Bf.UU();
        short s = (short) (((~(-410)) & iUU) | ((~iUU) & (-410)));
        int[] iArr = new int["T;~i?k~h{ET-y\nY:\u0007\u0004\u001c\u0005C,uZn".length()];
        Xr xr = new Xr("T;~i?k~h{ET-y\nY:\u0007\u0004\u001c\u0005C,uZn");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s2 % C0495yd.UU.length] ^ ((s & s2) + (s | s2))));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s2);
        boolean zHasPermission = PermissionHelper.hasPermission(this, str);
        int i5 = Build.VERSION.SDK_INT;
        String strGU = ServiceConnectionC0361kT.gU("EQFSOHB\u000bL@LFAJI>CA\u007f(\"\u0018\"\u0012+\u0010\"\u001d\r\u0019\u0014\u0006\u0010\"\u0015\u0015\u000f\u0011~\u0004\u0001", (short) (qd.UU() ^ (-18636)));
        boolean zHasPermission2 = i5 <= 28 ? PermissionHelper.hasPermission(this, strGU) : true;
        try {
            strArr = this.f221cordova.getActivity().getPackageManager().getPackageInfo(this.f221cordova.getActivity().getPackageName(), 4096).requestedPermissions;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (strArr != null) {
            int length = strArr.length;
            int i6 = 0;
            z = false;
            z2 = false;
            while (i6 < length) {
                try {
                    String str2 = strArr[i6];
                    if (str2.equals(str)) {
                        z = true;
                    } else if (str2.equals(strGU)) {
                        z2 = true;
                    }
                    i6 = (i6 & 1) + (i6 | 1);
                    z2 = z2;
                    z = z;
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
        } else {
            z = false;
            z2 = false;
        }
        ArrayList arrayList = new ArrayList();
        if (z && !zHasPermission) {
            arrayList.add(str);
        }
        if (this.saveToPhotoAlbum && !zHasPermission2) {
            if (!z2) {
                int iUU2 = C0478xe.UU();
                throw new IllegalStateException(C0317gZ.KU("\u0015\u000f\u0005\u000f~\u0018|\u000f\ny\u0006\u0001r|\u000f\u0002\u0002{}kpmG\u0017\u000b\u0017\u0011\f\u0015\u0014\t\u000e\f<\n\n\u000e8{{x\u0001t\u0005vt/w{,LxmzvoiQdpjfdqq", (short) ((iUU2 | (-18395)) & ((~iUU2) | (~(-18395))))));
            }
            arrayList.add(strGU);
        }
        if (arrayList.isEmpty()) {
            takePicture(i, i2);
        } else {
            PermissionHelper.requestPermissions(this, 0, (String[]) arrayList.toArray(new String[0]));
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        boolean z;
        boolean z2;
        String[] strArr;
        this.callbackContext = callbackContext;
        AppCompatActivity activity = this.f221cordova.getActivity();
        int iUU = qd.UU();
        short s = (short) ((iUU | (-19176)) & ((~iUU) | (~(-19176))));
        int[] iArr = new int["\u0005\u0015\u0012\u000f\u0011\f\u0007\u001b\u0005\f\b\u001a\t\u0005".length()];
        Xr xr = new Xr("\u0005\u0015\u0012\u000f\u0011\f\u0007\u001b\u0005\f\b\u001a\t\u0005");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s ^ s2;
            iArr[s2] = abstractC0283bUUU.kj((i & iBj) + (i | iBj));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        String str2 = (String) BuildHelper.getBuildConfigValue(activity, new String(iArr, 0, s2));
        this.applicationId = str2;
        if (str2 == null) {
            this.applicationId = this.f221cordova.getContext().getPackageName();
        }
        this.applicationId = this.preferences.getString(C0290cX.uU("`nmhd]Zl`ec=W", (short) (qd.UU() ^ (-30559)), (short) (qd.UU() ^ (-30431))), this.applicationId);
        int iUU2 = Bf.UU();
        if (!str.equals(C0470xS.kU("\u001b\t\u0014\u000fz\u0015\u0010\"$\"\u0016", (short) (((~(-21497)) & iUU2) | ((~iUU2) & (-21497)))))) {
            return false;
        }
        this.srcType = 1;
        this.destType = 1;
        this.saveToPhotoAlbum = false;
        this.targetHeight = 0;
        this.targetWidth = 0;
        this.encodingType = 0;
        this.mediaType = 0;
        this.mQuality = 50;
        this.destType = jSONArray.getInt(1);
        this.srcType = jSONArray.getInt(2);
        this.mQuality = jSONArray.getInt(0);
        this.targetWidth = jSONArray.getInt(3);
        this.targetHeight = jSONArray.getInt(4);
        this.encodingType = jSONArray.getInt(5);
        this.mediaType = jSONArray.getInt(6);
        this.allowEdit = jSONArray.getBoolean(7);
        this.correctOrientation = jSONArray.getBoolean(8);
        this.saveToPhotoAlbum = jSONArray.getBoolean(9);
        if (this.targetWidth < 1) {
            this.targetWidth = -1;
        }
        if (this.targetHeight < 1) {
            this.targetHeight = -1;
        }
        if (this.targetHeight == -1 && this.targetWidth == -1 && this.mQuality == 100 && !this.correctOrientation && this.encodingType == 1 && this.srcType == 1) {
            this.encodingType = 0;
        }
        try {
            int i4 = this.srcType;
            if (i4 == 1) {
                int i5 = this.destType;
                int i6 = this.encodingType;
                int iUU3 = Xe.UU();
                short s3 = (short) ((iUU3 | (-21578)) & ((~iUU3) | (~(-21578))));
                short sUU = (short) (Xe.UU() ^ (-10005));
                int[] iArr2 = new int["\u0016\"\u0017$ \u0019\u0013[\u001d\u0011\u001d\u0017\u0012\u001b\u001a\u000f\u0014\u0012Pdalco]".length()];
                Xr xr2 = new Xr("\u0016\"\u0017$ \u0019\u0013[\u001d\u0011\u001d\u0017\u0012\u001b\u001a\u000f\u0014\u0012Pdalco]");
                int i7 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s4 = s3;
                    int i8 = i7;
                    while (i8 != 0) {
                        int i9 = s4 ^ i8;
                        i8 = (s4 & i8) << 1;
                        s4 = i9 == true ? 1 : 0;
                    }
                    while (iBj2 != 0) {
                        int i10 = s4 ^ iBj2;
                        iBj2 = (s4 & iBj2) << 1;
                        s4 = i10 == true ? 1 : 0;
                    }
                    iArr2[i7] = abstractC0283bUUU2.kj(s4 + sUU);
                    i7 = (i7 & 1) + (i7 | 1);
                }
                String str3 = new String(iArr2, 0, i7);
                boolean zHasPermission = PermissionHelper.hasPermission(this, str3);
                int i11 = Build.VERSION.SDK_INT;
                String strBU = C0470xS.bU("m{r\u0002\u007fzvA\u0005z\t\u0005\u0002\r\u000e\u0005\f\fLvrjvh\u0004j~{m{xlx\r\u0002\u0004\u007f\u0004szy", (short) (qd.UU() ^ (-32581)));
                boolean zHasPermission2 = i11 <= 28 ? PermissionHelper.hasPermission(this, strBU) : true;
                try {
                    strArr = this.f221cordova.getActivity().getPackageManager().getPackageInfo(this.f221cordova.getActivity().getPackageName(), 4096).requestedPermissions;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (strArr != null) {
                    int length = strArr.length;
                    int i12 = 0;
                    z = false;
                    z2 = false;
                    while (i12 < length) {
                        try {
                            String str4 = strArr[i12];
                            if (str4.equals(str3)) {
                                z = true;
                            } else if (str4.equals(strBU)) {
                                z2 = true;
                            }
                            i12 = (i12 & 1) + (i12 | 1);
                            z2 = z2;
                            z = z;
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                } else {
                    z = false;
                    z2 = false;
                }
                ArrayList arrayList = new ArrayList();
                if (z && !zHasPermission) {
                    arrayList.add(str3);
                }
                if (this.saveToPhotoAlbum && !zHasPermission2) {
                    if (!z2) {
                        int iUU4 = Xe.UU();
                        throw new IllegalStateException(XW.jU("7\u0003Y0t'\nr\u0005>O@GF\u0007 u\u0012\u0004\tzC+0[K<<SaXn-6iz7\u00184\u0013j\u001c\u0002.K+\u001bS\u001c\u0015|\u001f\u0018\u0018Ke|Z\u0006D:!\u00103{", (short) (((~(-24295)) & iUU4) | ((~iUU4) & (-24295))), (short) (Xe.UU() ^ (-11207))));
                    }
                    arrayList.add(strBU);
                }
                if (arrayList.isEmpty()) {
                    takePicture(i5, i6);
                } else {
                    PermissionHelper.requestPermissions(this, 0, (String[]) arrayList.toArray(new String[0]));
                }
            } else if (i4 == 0 || i4 == 2) {
                getImage(i4, this.destType, this.encodingType);
            }
            PluginResult pluginResult = new PluginResult(PluginResult.Status.NO_RESULT);
            pluginResult.setKeepCallback(true);
            callbackContext.sendPluginResult(pluginResult);
            return true;
        } catch (IllegalArgumentException unused3) {
            callbackContext.error(uq.vU("8Z]UZSa\u0014(XP]XO[`~#YCHRYMFD", (short) (C0478xe.UU() ^ (-9026))));
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR));
            return true;
        }
    }

    public void failPicture(String str) {
        this.callbackContext.error(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v51, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Intent] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getImage(int r14, int r15, int r16) {
        /*
            Method dump skipped, instructions count: 1093
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.camera.CameraLauncher.getImage(int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v167, types: [int] */
    /* JADX WARN: Type inference failed for: r0v212, types: [int] */
    /* JADX WARN: Type inference failed for: r0v226, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, final Intent intent) throws NumberFormatException {
        int i3;
        int i4 = (i / 16) - 1;
        final int i5 = (i % 16) - 1;
        int iUU = qd.UU();
        short s = (short) (((~(-13815)) & iUU) | ((~iUU) & (-13815)));
        int iUU2 = qd.UU();
        short s2 = (short) (((~(-30334)) & iUU2) | ((~iUU2) & (-30334)));
        int[] iArr = new int["\u0003*4!\u0017\u0011T\u0018\u0007s 3\u0019R\u0005p2".length()];
        Xr xr = new Xr("\u0003*4!\u0017\u0011T\u0018\u0007s 3\u0019R\u0005p2");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i6 = (s & s) + (s | s);
            int i7 = s3 * s2;
            int i8 = (i6 & i7) + (i6 | i7);
            int i9 = ((~i8) & s4) | ((~s4) & i8);
            iArr[s3] = abstractC0283bUUU.kj((i9 & iBj) + (i9 | iBj));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str = new String(iArr, 0, s3);
        int iUU3 = C0478xe.UU();
        short s5 = (short) ((iUU3 | (-17175)) & ((~iUU3) | (~(-17175))));
        int[] iArr2 = new int["(NF\u0003NPR~?LGKD>J<\u0015".length()];
        Xr xr2 = new Xr("(NF\u0003NPR~?LGKD>J<\u0015");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s6] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s5 ^ s6));
            s6 = (s6 & 1) + (s6 | 1);
        }
        String str2 = new String(iArr2, 0, s6);
        if (i >= 100) {
            if (i2 != -1) {
                if (i2 == 0) {
                    failPicture(str);
                    return;
                } else {
                    failPicture(str2);
                    return;
                }
            }
            try {
                processResultFromCamera(i - 100, intent);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                short sUU = (short) (Bf.UU() ^ (-752));
                int iUU4 = Bf.UU();
                String strQU = LK.qU("rF(U8\\\u001dgP~ID\u0017Y", sUU, (short) (((~(-24948)) & iUU4) | ((~iUU4) & (-24948))));
                short sUU2 = (short) (Xe.UU() ^ (-27793));
                int iUU5 = Xe.UU();
                LOG.e(strQU, C0368kv.BU("\u0010*\u001e +%`62c<80<.i?;l48<6", sUU2, (short) (((~(-6148)) & iUU5) | ((~iUU5) & (-6148)))));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 0 || i4 == 2) {
                if (i2 == -1 && intent != null) {
                    this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.camera.CameraLauncher.1
                        @Override // java.lang.Runnable
                        public void run() throws IOException {
                            CameraLauncher.this.processResultFromGallery(i5, intent);
                        }
                    });
                    return;
                }
                if (i2 != 0) {
                    short sUU3 = (short) (qd.UU() ^ (-2966));
                    int[] iArr3 = new int["BSYQN^RWe\u0016Y]W\u0012__S}@KHJE=[K\u0006".length()];
                    Xr xr3 = new Xr("BSYQN^RWe\u0016Y]W\u0012__S}@KHJE=[K\u0006");
                    int i10 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        iArr3[i10] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (((~i10) & sUU3) | ((~sUU3) & i10)));
                        i10 = (i10 & 1) + (i10 | 1);
                    }
                    failPicture(new String(iArr3, 0, i10));
                    return;
                }
                int iUU6 = ZK.UU();
                short s7 = (short) (((~13960) & iUU6) | ((~iUU6) & 13960));
                short sUU4 = (short) (ZK.UU() ^ 19782);
                int[] iArr4 = new int["\u000eA\f|7\\\u0019vk\rN;BA\r4\\xU\u001d".length()];
                Xr xr4 = new Xr("\u000eA\f|7\\\u0019vk\rN;BA\r4\\xU\u001d");
                short s8 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj2 = abstractC0283bUUU4.bj(iHm4);
                    short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                    int i11 = (s7 & s7) + (s7 | s7);
                    int i12 = s8 * sUU4;
                    int i13 = (i11 & i12) + (i11 | i12);
                    int i14 = ((~i13) & s9) | ((~s9) & i13);
                    while (iBj2 != 0) {
                        int i15 = i14 ^ iBj2;
                        iBj2 = (i14 & iBj2) << 1;
                        i14 = i15;
                    }
                    iArr4[s8] = abstractC0283bUUU4.kj(i14);
                    int i16 = 1;
                    while (i16 != 0) {
                        int i17 = s8 ^ i16;
                        i16 = (s8 & i16) << 1;
                        s8 = i17 == true ? 1 : 0;
                    }
                }
                failPicture(new String(iArr4, 0, s8));
                return;
            }
            return;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                failPicture(str);
                return;
            } else {
                failPicture(str2);
                return;
            }
        }
        try {
            if (!this.allowEdit) {
                processResultFromCamera(i5, intent);
                return;
            }
            AppCompatActivity activity = this.f221cordova.getActivity();
            StringBuilder sbAppend = new StringBuilder().append(this.applicationId);
            short sUU5 = (short) (GZ.UU() ^ 11144);
            int[] iArr5 = new int["T\u0016\u0017\u0013\u0019\u000b\u0005\u0005\u0011".length()];
            Xr xr5 = new Xr("T\u0016\u0017\u0013\u0019\u000b\u0005\u0005\u0011");
            int i18 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr5[i18] = abstractC0283bUUU5.kj(sUU5 + sUU5 + sUU5 + i18 + abstractC0283bUUU5.bj(iHm5));
                i18++;
            }
            Uri uriForFile = FileProvider.getUriForFile(activity, sbAppend.append(new String(iArr5, 0, i18)).toString(), createCaptureFile(this.encodingType));
            try {
                Intent intent2 = new Intent(Lq.xU("z1aI\u0004n@\u0016n{t\\ai}\u0013ENR\u001e[(;Eo[\u0012N\u0006\u0018", (short) (GZ.UU() ^ 10938)));
                int iUU7 = C0478xe.UU();
                short s10 = (short) (((~(-11658)) & iUU7) | ((~iUU7) & (-11658)));
                int iUU8 = C0478xe.UU();
                intent2.setDataAndType(uriForFile, LX.pU("\u0005k\u00049BQm", s10, (short) (((~(-11032)) & iUU8) | ((~iUU8) & (-11032)))));
                short sUU6 = (short) (C0478xe.UU() ^ (-19951));
                int[] iArr6 = new int["dtrt".length()];
                Xr xr6 = new Xr("dtrt");
                int i19 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj3 = abstractC0283bUUU6.bj(iHm6);
                    short s11 = sUU6;
                    int i20 = i19;
                    while (i20 != 0) {
                        int i21 = s11 ^ i20;
                        i20 = (s11 & i20) << 1;
                        s11 = i21 == true ? 1 : 0;
                    }
                    iArr6[i19] = abstractC0283bUUU6.kj(iBj3 - s11);
                    i19 = (i19 & 1) + (i19 | 1);
                }
                intent2.putExtra(new String(iArr6, 0, i19), ServiceConnectionC0361kT.XU("}|\u0001q", (short) (C0333iU.UU() ^ 27158), (short) (C0333iU.UU() ^ 6968)));
                int i22 = this.targetWidth;
                if (i22 > 0) {
                    short sUU7 = (short) (C0478xe.UU() ^ (-21205));
                    int iUU9 = C0478xe.UU();
                    short s12 = (short) (((~(-28623)) & iUU9) | ((~iUU9) & (-28623)));
                    int[] iArr7 = new int["j`&\u007f\u001b\u0018\"".length()];
                    Xr xr7 = new Xr("j`&\u007f\u001b\u0018\"");
                    short s13 = 0;
                    while (xr7.zm()) {
                        int iHm7 = xr7.hm();
                        AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                        int iBj4 = abstractC0283bUUU7.bj(iHm7);
                        int i23 = s13 * s12;
                        iArr7[s13] = abstractC0283bUUU7.kj(((i23 | sUU7) & ((~i23) | (~sUU7))) + iBj4);
                        int i24 = 1;
                        while (i24 != 0) {
                            int i25 = s13 ^ i24;
                            i24 = (s13 & i24) << 1;
                            s13 = i25 == true ? 1 : 0;
                        }
                    }
                    intent2.putExtra(new String(iArr7, 0, s13), i22);
                }
                int i26 = this.targetHeight;
                if (i26 > 0) {
                    short sUU8 = (short) (Bf.UU() ^ (-31263));
                    int[] iArr8 = new int["],\u0007e?\t\u001c".length()];
                    Xr xr8 = new Xr("],\u0007e?\t\u001c");
                    short s14 = 0;
                    while (xr8.zm()) {
                        int iHm8 = xr8.hm();
                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                        int iBj5 = abstractC0283bUUU8.bj(iHm8);
                        short s15 = C0495yd.UU[s14 % C0495yd.UU.length];
                        int i27 = sUU8 + s14;
                        iArr8[s14] = abstractC0283bUUU8.kj(iBj5 - ((s15 | i27) & ((~s15) | (~i27))));
                        s14 = (s14 & 1) + (s14 | 1);
                    }
                    intent2.putExtra(new String(iArr8, 0, s14), i26);
                }
                int i28 = this.targetHeight;
                if (i28 > 0 && (i3 = this.targetWidth) > 0 && i3 == i28) {
                    int iUU10 = C0478xe.UU();
                    intent2.putExtra(ServiceConnectionC0361kT.gU("z\f\b{x\tk", (short) (((~(-32304)) & iUU10) | ((~iUU10) & (-32304)))), 1);
                    short sUU9 = (short) (GZ.UU() ^ 11351);
                    int[] iArr9 = new int["\r\u001e\u001a\u000e\u000b\u001b~".length()];
                    Xr xr9 = new Xr("\r\u001e\u001a\u000e\u000b\u001b~");
                    int i29 = 0;
                    while (xr9.zm()) {
                        int iHm9 = xr9.hm();
                        AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                        int iBj6 = abstractC0283bUUU9.bj(iHm9);
                        short s16 = sUU9;
                        int i30 = sUU9;
                        while (i30 != 0) {
                            int i31 = s16 ^ i30;
                            i30 = (s16 & i30) << 1;
                            s16 = i31 == true ? 1 : 0;
                        }
                        int i32 = (s16 & i29) + (s16 | i29);
                        iArr9[i29] = abstractC0283bUUU9.kj((i32 & iBj6) + (i32 | iBj6));
                        i29++;
                    }
                    intent2.putExtra(new String(iArr9, 0, i29), 1);
                }
                this.croppedUri = Uri.fromFile(createCaptureFile(this.encodingType, System.currentTimeMillis() + ""));
                intent2.addFlags(1);
                intent2.addFlags(2);
                short sUU10 = (short) (KK.UU() ^ (-27159));
                int[] iArr10 = new int["~\u0006\u0002~\u0001\u0001".length()];
                Xr xr10 = new Xr("~\u0006\u0002~\u0001\u0001");
                short s17 = 0;
                while (xr10.zm()) {
                    int iHm10 = xr10.hm();
                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                    int iBj7 = abstractC0283bUUU10.bj(iHm10);
                    int i33 = sUU10 ^ s17;
                    while (iBj7 != 0) {
                        int i34 = i33 ^ iBj7;
                        iBj7 = (i33 & iBj7) << 1;
                        i33 = i34;
                    }
                    iArr10[s17] = abstractC0283bUUU10.kj(i33);
                    int i35 = 1;
                    while (i35 != 0) {
                        int i36 = s17 ^ i35;
                        i35 = (s17 & i35) << 1;
                        s17 = i36 == true ? 1 : 0;
                    }
                }
                intent2.putExtra(new String(iArr10, 0, s17), this.croppedUri);
                if (this.f221cordova != null) {
                    CordovaInterface cordovaInterface = this.f221cordova;
                    int i37 = 100;
                    int i38 = i5;
                    while (i37 != 0) {
                        int i39 = i38 ^ i37;
                        i37 = (i38 & i37) << 1;
                        i38 = i39;
                    }
                    cordovaInterface.startActivityForResult(this, intent2, i38);
                }
            } catch (ActivityNotFoundException unused) {
                short sUU11 = (short) (qd.UU() ^ (-5803));
                int iUU11 = qd.UU();
                short s18 = (short) ((iUU11 | (-4013)) & ((~iUU11) | (~(-4013))));
                int[] iArr11 = new int[";iee\u0014bbVbPbV[Y\nWW[\u0006XYSRPRSCA{JHxL??Hs77G923".length()];
                Xr xr11 = new Xr(";iee\u0014bbVbPbV[Y\nWW[\u0006XYSRPRSCA{JHxL??Hs77G923");
                int i40 = 0;
                while (xr11.zm()) {
                    int iHm11 = xr11.hm();
                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                    int iBj8 = abstractC0283bUUU11.bj(iHm11);
                    int i41 = (sUU11 & i40) + (sUU11 | i40);
                    iArr11[i40] = abstractC0283bUUU11.kj(((i41 & iBj8) + (i41 | iBj8)) - s18);
                    i40++;
                }
                String str3 = new String(iArr11, 0, i40);
                int iUU12 = qd.UU();
                String strKU = C0470xS.kU("a\u0001\u000e\u0007\u0015\u0005p\u0007\u001c\u0016\f\u0012\u0010\u001e", (short) ((iUU12 | (-2993)) & ((~iUU12) | (~(-2993)))));
                LOG.e(strKU, str3);
                try {
                    processResultFromCamera(i5, intent);
                } catch (IOException e2) {
                    e2.printStackTrace();
                    int iUU13 = Xe.UU();
                    short s19 = (short) ((iUU13 | (-15327)) & ((~iUU13) | (~(-15327))));
                    short sUU12 = (short) (Xe.UU() ^ (-16190));
                    int[] iArr12 = new int["?WIIRJ\u0004WQ\u0001WQGQAzNHw=?A9".length()];
                    Xr xr12 = new Xr("?WIIRJ\u0004WQ\u0001WQGQAzNHw=?A9");
                    int i42 = 0;
                    while (xr12.zm()) {
                        int iHm12 = xr12.hm();
                        AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                        int iBj9 = s19 + i42 + abstractC0283bUUU12.bj(iHm12);
                        int i43 = sUU12;
                        while (i43 != 0) {
                            int i44 = iBj9 ^ i43;
                            i43 = (iBj9 & i43) << 1;
                            iBj9 = i44;
                        }
                        iArr12[i42] = abstractC0283bUUU12.kj(iBj9);
                        i42++;
                    }
                    LOG.e(strKU, new String(iArr12, 0, i42));
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            failPicture(C0470xS.bU("\b6759g,+;@B@8>8q<A6=<\u0006", (short) (GZ.UU() ^ 22243)));
        }
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        try {
            MediaScannerConnection mediaScannerConnection = this.conn;
            String string = this.scanMe.toString();
            int iUU = qd.UU();
            mediaScannerConnection.scanFile(string, LK.qU("\u0012{H\t\u001b?r", (short) (((~(-26773)) & iUU) | ((~iUU) & (-26773))), (short) (qd.UU() ^ (-31486))));
        } catch (IllegalStateException unused) {
            int iUU2 = C0478xe.UU();
            short s = (short) (((~(-18814)) & iUU2) | ((~iUU2) & (-18814)));
            short sUU = (short) (C0478xe.UU() ^ (-14242));
            int[] iArr = new int["!@MFTD0F[UKQO]".length()];
            Xr xr = new Xr("!@MFTD0F[UKQO]");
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
                iArr[i] = abstractC0283bUUU.kj((iBj - s2) - sUU);
                i = (i & 1) + (i | 1);
            }
            String str = new String(iArr, 0, i);
            int iUU3 = C0478xe.UU();
            short s3 = (short) ((iUU3 | (-4784)) & ((~iUU3) | (~(-4784))));
            int[] iArr2 = new int["8Ua\u0019e\u0010bQNZ\u000bPRTL\u0006NR\u0003/FDH?0?<HG=Iu6:G7CoC/8591h80)995'".length()];
            Xr xr2 = new Xr("8Ua\u0019e\u0010bQNZ\u000bPRTL\u0006NR\u0003/FDH?0?<HG=Iu6:G7CoC/8591h80)995'");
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
                int i7 = s4 + s3;
                int i8 = i4;
                while (i8 != 0) {
                    int i9 = i7 ^ i8;
                    i8 = (i7 & i8) << 1;
                    i7 = i9;
                }
                iArr2[i4] = abstractC0283bUUU2.kj(i7 + iBj2);
                i4 = (i4 & 1) + (i4 | 1);
            }
            LOG.e(str, new String(iArr2, 0, i4));
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (iArr[i2] == -1) {
                this.callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, 20));
                return;
            }
            int i3 = 1;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
        }
        if (i == 0) {
            takePicture(this.destType, this.encodingType);
        } else {
            if (i != 1) {
                return;
            }
            getImage(this.srcType, this.destType, this.encodingType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v91, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public void onRestoreStateForActivityResult(Bundle bundle, CallbackContext callbackContext) {
        int iUU = KK.UU();
        short s = (short) (((~(-28612)) & iUU) | ((~iUU) & (-28612)));
        int[] iArr = new int["q\u001dY}\u0005wV\u001b".length()];
        Xr xr = new Xr("q\u001dY}\u0005wV\u001b");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            short s4 = s;
            int i = s;
            while (i != 0) {
                int i2 = s4 ^ i;
                i = (s4 & i) << 1;
                s4 = i2 == true ? 1 : 0;
            }
            int i3 = (s4 & s2) + (s4 | s2);
            int i4 = (s3 | i3) & ((~s3) | (~i3));
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[s2] = abstractC0283bUUU.kj(i4);
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s2 ^ i6;
                i6 = (s2 & i6) << 1;
                s2 = i7 == true ? 1 : 0;
            }
        }
        this.destType = bundle.getInt(new String(iArr, 0, s2));
        this.srcType = bundle.getInt(LX.pU("Dj9\u0012\u0013p\u0011", (short) (ZK.UU() ^ 25886), (short) (ZK.UU() ^ 21167)));
        int iUU2 = C0333iU.UU();
        short s5 = (short) ((iUU2 | 2389) & ((~iUU2) | (~2389)));
        int[] iArr2 = new int["%\n/\u001c(&28".length()];
        Xr xr2 = new Xr("%\n/\u001c(&28");
        int i8 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s6 = s5;
            int i9 = i8;
            while (i9 != 0) {
                int i10 = s6 ^ i9;
                i9 = (s6 & i9) << 1;
                s6 = i10 == true ? 1 : 0;
            }
            iArr2[i8] = abstractC0283bUUU2.kj(iBj2 - s6);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i8 ^ i11;
                i11 = (i8 & i11) << 1;
                i8 = i12;
            }
        }
        this.mQuality = bundle.getInt(new String(iArr2, 0, i8));
        int iUU3 = ZK.UU();
        this.targetWidth = bundle.getInt(ServiceConnectionC0361kT.XU("WEWML\\@SO`U", (short) ((iUU3 | 27617) & ((~iUU3) | (~27617))), (short) (ZK.UU() ^ 29466)));
        int iUU4 = Bf.UU();
        short s7 = (short) ((iUU4 | (-1563)) & ((~iUU4) | (~(-1563))));
        int iUU5 = Bf.UU();
        this.targetHeight = bundle.getInt(TL.JU("\u0004j\f~d}A\r\u0019\u0011\u0002{", s7, (short) ((iUU5 | (-1526)) & ((~iUU5) | (~(-1526))))));
        int iUU6 = C0333iU.UU();
        this.encodingType = bundle.getInt(C0520zr.VU("c$Gk)pY+\\\u001e\u0017.", (short) (((~638) & iUU6) | ((~iUU6) & 638))));
        int iUU7 = GZ.UU();
        this.mediaType = bundle.getInt(ServiceConnectionC0361kT.gU("5,*.%\u0017;1%", (short) ((iUU7 | 16256) & ((~iUU7) | (~16256)))));
        this.numPics = bundle.getInt(C0317gZ.KU("/5,\u000e&\u001f.", (short) (C0333iU.UU() ^ 24417)));
        this.allowEdit = bundle.getBoolean(C0300eb.QU("NX[]`-OSi", (short) (GZ.UU() ^ 433)));
        int iUU8 = GZ.UU();
        short s8 = (short) ((iUU8 | 32082) & ((~iUU8) | (~32082)));
        int iUU9 = GZ.UU();
        this.correctOrientation = bundle.getBoolean(C0290cX.uU("eprqc`pJlb]ejVh\\a_", s8, (short) (((~8569) & iUU9) | ((~iUU9) & 8569))));
        int iUU10 = qd.UU();
        this.saveToPhotoAlbum = bundle.getBoolean(C0470xS.kU("H7M=-I+DLRN!MDXQ", (short) (((~(-1614)) & iUU10) | ((~iUU10) & (-1614)))));
        int iUU11 = C0478xe.UU();
        short s9 = (short) ((iUU11 | (-9323)) & ((~iUU11) | (~(-9323))));
        short sUU = (short) (C0478xe.UU() ^ (-31156));
        int[] iArr3 = new int["HVRRQEC3OE".length()];
        Xr xr3 = new Xr("HVRRQEC3OE");
        short s10 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = (s9 & s10) + (s9 | s10) + abstractC0283bUUU3.bj(iHm3);
            iArr3[s10] = abstractC0283bUUU3.kj((iBj3 & sUU) + (iBj3 | sUU));
            s10 = (s10 & 1) + (s10 | 1);
        }
        String str = new String(iArr3, 0, s10);
        if (bundle.containsKey(str)) {
            this.croppedUri = Uri.parse(bundle.getString(str));
        }
        String strBU = C0470xS.bU("\u0019\u001e\u0013\u001a\u0019\n( ", (short) (ZK.UU() ^ 6878));
        if (bundle.containsKey(strBU)) {
            this.imageUri = new CordovaUri(Uri.parse(bundle.getString(strBU)));
        }
        this.callbackContext = callbackContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v104, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public Bundle onSaveInstanceState() {
        Bundle bundle = new Bundle();
        int iUU = ZK.UU();
        short s = (short) (((~4898) & iUU) | ((~iUU) & 4898));
        int iUU2 = ZK.UU();
        short s2 = (short) ((iUU2 | 29328) & ((~iUU2) | (~29328)));
        int[] iArr = new int["V3\u0012\u000ec@L=".length()];
        Xr xr = new Xr("V3\u0012\u000ec@L=");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = s + s + (i * s2);
            int i3 = ((~i2) & s3) | ((~s3) & i2);
            iArr[i] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            i++;
        }
        bundle.putInt(new String(iArr, 0, i), this.destType);
        int iUU3 = C0478xe.UU();
        bundle.putInt(uq.vU("{ym]\u0006{s", (short) ((iUU3 | (-31738)) & ((~iUU3) | (~(-31738))))), this.srcType);
        int iUU4 = ZK.UU();
        short s4 = (short) (((~408) & iUU4) | ((~iUU4) & 408));
        int iUU5 = ZK.UU();
        bundle.putInt(LK.qU("ur K;\u007f\f\u001a", s4, (short) (((~28248) & iUU5) | ((~iUU5) & 28248))), this.mQuality);
        int iUU6 = ZK.UU();
        short s5 = (short) (((~25111) & iUU6) | ((~iUU6) & 25111));
        int iUU7 = ZK.UU();
        bundle.putInt(C0368kv.BU("\u001e\f\u001e\u0014\u0013#\u0007\u001a\u0016'\u001c", s5, (short) ((iUU7 | 18135) & ((~iUU7) | (~18135)))), this.targetWidth);
        short sUU = (short) (C0478xe.UU() ^ (-20939));
        int[] iArr2 = new int["eQaUR`3OROOZ".length()];
        Xr xr2 = new Xr("eQaUR`3OROOZ");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i5 = sUU + sUU + sUU;
            int i6 = i4;
            while (i6 != 0) {
                int i7 = i5 ^ i6;
                i6 = (i5 & i6) << 1;
                i5 = i7;
            }
            iArr2[i4] = abstractC0283bUUU2.kj((i5 & iBj2) + (i5 | iBj2));
            int i8 = 1;
            while (i8 != 0) {
                int i9 = i4 ^ i8;
                i8 = (i4 & i8) << 1;
                i4 = i9;
            }
        }
        bundle.putInt(new String(iArr2, 0, i4), this.targetHeight);
        bundle.putInt(Lq.xU("}N\u0017\n\tJi\r4LC\u0014", (short) (KK.UU() ^ (-14655))), this.encodingType);
        short sUU2 = (short) (GZ.UU() ^ 3958);
        int iUU8 = GZ.UU();
        bundle.putInt(LX.pU("6j\u0019>KfS`\u001c", sUU2, (short) ((iUU8 | 20016) & ((~iUU8) | (~20016)))), this.mediaType);
        int iUU9 = GZ.UU();
        bundle.putInt(C0470xS.UU("\u001c$\u001d\u0001\u001b\u0016'", (short) ((iUU9 | 10671) & ((~iUU9) | (~10671)))), this.numPics);
        short sUU3 = (short) (ZK.UU() ^ 32088);
        int iUU10 = ZK.UU();
        short s6 = (short) ((iUU10 | 27015) & ((~iUU10) | (~27015)));
        int[] iArr3 = new int["Uabfo>^dp".length()];
        Xr xr3 = new Xr("Uabfo>^dp");
        short s7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3) - (sUU3 + s7);
            iArr3[s7] = abstractC0283bUUU3.kj((iBj3 & s6) + (iBj3 | s6));
            s7 = (s7 & 1) + (s7 | 1);
        }
        bundle.putBoolean(new String(iArr3, 0, s7), this.allowEdit);
        int iUU11 = qd.UU();
        short s8 = (short) (((~(-9754)) & iUU11) | ((~iUU11) & (-9754)));
        int iUU12 = qd.UU();
        bundle.putBoolean(TL.JU("<b/\u0001U\u0015o4!Y7\u0012a(\u0005K34", s8, (short) (((~(-17757)) & iUU12) | ((~iUU12) & (-17757)))), this.correctOrientation);
        int iUU13 = Bf.UU();
        short s9 = (short) (((~(-7037)) & iUU13) | ((~iUU13) & (-7037)));
        int[] iArr4 = new int["=t\u001a.C*lR3I@67%6Q".length()];
        Xr xr4 = new Xr("=t\u001a.C*lR3I@67%6Q");
        int i10 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj4 = abstractC0283bUUU4.bj(iHm4);
            short s10 = C0495yd.UU[i10 % C0495yd.UU.length];
            short s11 = s9;
            int i11 = i10;
            while (i11 != 0) {
                int i12 = s11 ^ i11;
                i11 = (s11 & i11) << 1;
                s11 = i12 == true ? 1 : 0;
            }
            iArr4[i10] = abstractC0283bUUU4.kj(iBj4 - ((s10 | s11) & ((~s10) | (~s11))));
            int i13 = 1;
            while (i13 != 0) {
                int i14 = i10 ^ i13;
                i13 = (i10 & i13) << 1;
                i10 = i14;
            }
        }
        bundle.putBoolean(new String(iArr4, 0, i10), this.saveToPhotoAlbum);
        Uri uri = this.croppedUri;
        if (uri != null) {
            int iUU14 = ZK.UU();
            bundle.putString(ServiceConnectionC0361kT.gU("<JFFE97'C9", (short) ((iUU14 | 19405) & ((~iUU14) | (~19405)))), uri.toString());
        }
        CordovaUri cordovaUri = this.imageUri;
        if (cordovaUri != null) {
            String string = cordovaUri.getFileUri().toString();
            int iUU15 = KK.UU();
            short s12 = (short) ((iUU15 | (-14328)) & ((~iUU15) | (~(-14328))));
            int[] iArr5 = new int["|\u007frwtc\u007fu".length()];
            Xr xr5 = new Xr("|\u007frwtc\u007fu");
            int i15 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj5 = abstractC0283bUUU5.bj(iHm5);
                int i16 = (s12 & s12) + (s12 | s12);
                int i17 = i15;
                while (i17 != 0) {
                    int i18 = i16 ^ i17;
                    i17 = (i16 & i17) << 1;
                    i16 = i18;
                }
                iArr5[i15] = abstractC0283bUUU5.kj((i16 & iBj5) + (i16 | iBj5));
                int i19 = 1;
                while (i19 != 0) {
                    int i20 = i15 ^ i19;
                    i19 = (i15 & i19) << 1;
                    i15 = i20;
                }
            }
            bundle.putString(new String(iArr5, 0, i15), string);
        }
        return bundle;
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.conn.disconnect();
    }

    public void processPicture(Bitmap bitmap, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (bitmap.compress(i == 0 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, this.mQuality, byteArrayOutputStream)) {
                this.callbackContext.success(new String(Base64.encode(byteArrayOutputStream.toByteArray(), 2)));
            }
        } catch (Exception unused) {
            int iUU = C0333iU.UU();
            short s = (short) (((~15446) & iUU) | ((~iUU) & 15446));
            int[] iArr = new int["s #\u001f\u001dI\u0010\u001b$&+\u001d&%\u001e\"&]*-\u001c!\"i".length()];
            Xr xr = new Xr("s #\u001f\u001dI\u0010\u001b$&+\u001d&%\u001e\"&]*-\u001c!\"i");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i3 = ((~i2) & s) | ((~s) & i2);
                iArr[i2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                i2 = (i2 & 1) + (i2 | 1);
            }
            failPicture(new String(iArr, 0, i2));
        }
    }

    public void takePicture(int i, int i2) {
        this.numPics = queryImgDB(whichContentStore()).getCount();
        int iUU = ZK.UU();
        Intent intent = new Intent(C0290cX.uU("Q]R_[TN\u0017ULJNE\u0011CDTHMK\n$'\u001a\u001f\u001c5\u0018\u0015#&&\"\u0014", (short) ((iUU | 15558) & ((~iUU) | (~15558))), (short) (ZK.UU() ^ 15217)));
        File fileCreateCaptureFile = createCaptureFile(i2);
        AppCompatActivity activity = this.f221cordova.getActivity();
        StringBuilder sbAppend = new StringBuilder().append(this.applicationId);
        int iUU2 = Xe.UU();
        CordovaUri cordovaUri = new CordovaUri(FileProvider.getUriForFile(activity, sbAppend.append(C0470xS.kU("t8;9A513A", (short) ((iUU2 | (-31751)) & ((~iUU2) | (~(-31751)))))).toString(), fileCreateCaptureFile));
        this.imageUri = cordovaUri;
        short sUU = (short) (ZK.UU() ^ 28240);
        int iUU3 = ZK.UU();
        intent.putExtra(C0388nq.GU("_db]a_", sUU, (short) (((~21024) & iUU3) | ((~iUU3) & 21024))), cordovaUri.androidUri);
        intent.addFlags(2);
        if (this.f221cordova != null) {
            if (intent.resolveActivity(this.f221cordova.getActivity().getPackageManager()) != null) {
                this.f221cordova.startActivityForResult(this, intent, (i & 33) + (i | 33));
            } else {
                int iUU4 = ZK.UU();
                LOG.d(C0470xS.bU("\\{\t\u0002\u0010\u007fk\u0002\u0017\u0011\u0007\r\u000b\u0019", (short) ((iUU4 | 10858) & ((~iUU4) | (~10858)))), XW.jU("mvWEE<uq.\n`0zWw\u0001\u0014\u00055\u007fQ:b\u0016\u0016\u000bx\u0012\u001e\u001e;\u0014\f4\u0017Pe_\u0016hw\u0002j[%FD|\byp;aDy|0v\u0012\u001bH\u0011\u0019MG\u001e:\u0015\t&\u00147#I24sg", (short) (ZK.UU() ^ 5469), (short) (ZK.UU() ^ 21595)));
            }
        }
    }
}
