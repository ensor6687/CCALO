package org.apache.cordova.file;

import android.content.res.AssetManager;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.Map;
import org.apache.cordova.CordovaResourceApi;
import org.apache.cordova.LOG;
import org.json.JSONException;
import org.json.JSONObject;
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
import qe.LX;
import qe.QS;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class AssetFilesystem extends Filesystem {
    private static final String LOG_TAG;
    private static Map<String, Long> lengthCache = null;
    private static Map<String, String[]> listCache = null;
    private static boolean listCacheFromFile = false;
    private static Object listCacheLock = null;
    private final AssetManager assetManager;

    static {
        int iUU = KK.UU();
        short s = (short) (((~(-14665)) & iUU) | ((~iUU) & (-14665)));
        int iUU2 = KK.UU();
        LOG_TAG = C0388nq.GU("\u000121\"0\u0001#%\u001d*/((\u0018\u001f", s, (short) (((~(-30552)) & iUU2) | ((~iUU2) & (-30552))));
        listCacheLock = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    public AssetFilesystem(AssetManager assetManager, CordovaResourceApi cordovaResourceApi) {
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-15925)) & ((~iUU) | (~(-15925))));
        int[] iArr = new int["\u001c $\u001esijk\u001f-$31,($':;.>y".length()];
        Xr xr = new Xr("\u001c $\u001esijk\u001f-$31,($':;.>y");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i = s;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 & s2) + (s3 | s2)));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        Uri uri = Uri.parse(new String(iArr, 0, s2));
        int iUU2 = ZK.UU();
        short s4 = (short) (((~32752) & iUU2) | ((~iUU2) & 32752));
        int iUU3 = ZK.UU();
        short s5 = (short) (((~24935) & iUU3) | ((~iUU3) & 24935));
        int[] iArr2 = new int["G3=':X".length()];
        Xr xr2 = new Xr("G3=':X");
        short s6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
            int i5 = (s4 & s4) + (s4 | s4);
            int i6 = s6 * s5;
            while (i6 != 0) {
                int i7 = i5 ^ i6;
                i6 = (i5 & i6) << 1;
                i5 = i7;
            }
            int i8 = s7 ^ i5;
            iArr2[s6] = abstractC0283bUUU2.kj((i8 & iBj2) + (i8 | iBj2));
            s6 = (s6 & 1) + (s6 | 1);
        }
        super(uri, new String(iArr2, 0, s6), cordovaResourceApi);
        this.assetManager = assetManager;
    }

    private long getAssetSize(String str) throws IOException {
        short sUU = (short) (Xe.UU() ^ (-9428));
        int[] iArr = new int["q#&\u0017!q\u0018\u001a\u000e\u001b$\u001d\u0019\t\u0014".length()];
        Xr xr = new Xr("q#&\u0017!q\u0018\u001a\u000e\u001b$\u001d\u0019\t\u0014");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (sUU ^ i));
            i++;
        }
        String str2 = new String(iArr, 0, i);
        int iUU = Bf.UU();
        short s = (short) (((~(-24733)) & iUU) | ((~iUU) & (-24733)));
        int iUU2 = Bf.UU();
        String strQU = LK.qU("~:%'\nNV\u00047X\n\u0018w\u001c\u0002X", s, (short) ((iUU2 | (-10791)) & ((~iUU2) | (~(-10791)))));
        short sUU2 = (short) (Xe.UU() ^ (-16414));
        int iUU3 = Xe.UU();
        if (str.startsWith(C0368kv.BU("X", sUU2, (short) (((~(-22128)) & iUU3) | ((~iUU3) & (-22128)))))) {
            str = str.substring(1);
        }
        lazyInitCaches();
        Map<String, Long> map = lengthCache;
        if (map != null) {
            Long l = map.get(str);
            if (l != null) {
                return l.longValue();
            }
            int iUU4 = C0333iU.UU();
            throw new FileNotFoundException(QS.PU("\u000565&4^,,0Z (-%\u001anS", (short) ((iUU4 | 5031) & ((~iUU4) | (~5031)))) + str);
        }
        CordovaResourceApi.OpenForReadResult openForReadResultOpenForRead = null;
        try {
            try {
                openForReadResultOpenForRead = this.resourceApi.openForRead(nativeUriForFullPath(str));
                long jAvailable = openForReadResultOpenForRead.length;
                if (jAvailable < 0) {
                    jAvailable = openForReadResultOpenForRead.inputStream.available();
                }
                return jAvailable;
            } catch (IOException e) {
                FileNotFoundException fileNotFoundException = new FileNotFoundException(strQU + str);
                fileNotFoundException.initCause(e);
                throw fileNotFoundException;
            }
        } finally {
            if (openForReadResultOpenForRead != null) {
                try {
                    openForReadResultOpenForRead.inputStream.close();
                } catch (IOException e2) {
                    LOG.d(str2, e2.getLocalizedMessage());
                }
            }
        }
    }

    private boolean isDirectory(String str) {
        try {
            return listAssets(str).length != 0;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013a A[Catch: all -> 0x01e8, TryCatch #7 {, blocks: (B:4:0x0003, B:16:0x007d, B:42:0x0136, B:44:0x013a, B:45:0x0174, B:47:0x017a, B:49:0x0193, B:50:0x019a, B:52:0x01a9, B:63:0x01d6, B:40:0x0110, B:41:0x0133, B:30:0x00b0, B:32:0x00b6, B:33:0x00de, B:35:0x00e4, B:37:0x00fd, B:39:0x0105, B:59:0x01b7, B:62:0x01d5, B:61:0x01bc, B:23:0x008a, B:25:0x0090, B:64:0x01e6), top: B:75:0x0003, inners: #5, #8, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.ObjectInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void lazyInitCaches() {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.file.AssetFilesystem.lazyInitCaches():void");
    }

    private String[] listAssets(String str) throws IOException {
        short sUU = (short) (C0333iU.UU() ^ 1824);
        int[] iArr = new int["R".length()];
        Xr xr = new Xr("R");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((sUU & sUU) + (sUU | sUU) + i + abstractC0283bUUU.bj(iHm));
            i = (i & 1) + (i | 1);
        }
        String str2 = new String(iArr, 0, i);
        if (str.startsWith(str2)) {
            str = str.substring(1);
        }
        if (str.endsWith(str2)) {
            str = str.substring(0, str.length() - 1);
        }
        lazyInitCaches();
        String[] strArr = listCache.get(str);
        if (strArr != null) {
            return strArr;
        }
        if (listCacheFromFile) {
            return new String[0];
        }
        String[] list = this.assetManager.list(str);
        listCache.put(str, list);
        return list;
    }

    @Override // org.apache.cordova.file.Filesystem
    LocalFilesystemURL URLforFilesystemPath(String str) {
        return null;
    }

    @Override // org.apache.cordova.file.Filesystem
    public boolean canRemoveFileAtLocalURL(LocalFilesystemURL localFilesystemURL) {
        return false;
    }

    @Override // org.apache.cordova.file.Filesystem
    String filesystemPathForURL(LocalFilesystemURL localFilesystemURL) {
        return new File(this.rootUri.getPath(), localFilesystemURL.path).toString();
    }

    @Override // org.apache.cordova.file.Filesystem
    public JSONObject getFileForLocalURL(LocalFilesystemURL localFilesystemURL, String str, JSONObject jSONObject, boolean z) throws JSONException, FileExistsException, EncodingException, TypeMismatchException, IOException {
        if (jSONObject != null) {
            int iUU = Xe.UU();
            short s = (short) (((~(-5774)) & iUU) | ((~iUU) & (-5774)));
            int[] iArr = new int["JZNKWI".length()];
            Xr xr = new Xr("JZNKWI");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = s ^ i;
                iArr[i] = abstractC0283bUUU.kj((i2 & iBj) + (i2 | iBj));
                i++;
            }
            if (jSONObject.optBoolean(new String(iArr, 0, i))) {
                short sUU = (short) (C0333iU.UU() ^ 9227);
                int iUU2 = C0333iU.UU();
                throw new UnsupportedOperationException(C0290cX.uU("o! \u0011\u001f\u001dH\t\u0019\u000bD\u0016\b\u0003\u0005L\u000e\f\t\u0015", sUU, (short) (((~12894) & iUU2) | ((~iUU2) & 12894))));
            }
        }
        int iUU3 = qd.UU();
        String strKU = C0470xS.kU("\u0004", (short) ((iUU3 | (-10763)) & ((~iUU3) | (~(-10763)))));
        if (z && !str.endsWith(strKU)) {
            str = str + strKU;
        }
        LocalFilesystemURL localFilesystemURLLocalUrlforFullPath = str.startsWith(strKU) ? localUrlforFullPath(normalizePath(str)) : localUrlforFullPath(normalizePath(localFilesystemURL.path + strKU + str));
        getFileMetadataForLocalURL(localFilesystemURLLocalUrlforFullPath);
        boolean zIsDirectory = isDirectory(localFilesystemURLLocalUrlforFullPath.path);
        if (!z || zIsDirectory) {
            if (z || !zIsDirectory) {
                return makeEntryForURL(localFilesystemURLLocalUrlforFullPath);
            }
            int iUU4 = Xe.UU();
            short s2 = (short) (((~(-17663)) & iUU4) | ((~iUU4) & (-17663)));
            int[] iArr2 = new int["xj~s,q}t\u0004\u007f9\b4z\u000f\u0001\f\u000e:\u000b\u000f=\b\u0013@\u0006\f\u0016\n\t\u001b\u0017\u001b#".length()];
            Xr xr2 = new Xr("xj~s,q}t\u0004\u007f9\b4z\u000f\u0001\f\u000e:\u000b\u000f=\b\u0013@\u0006\f\u0016\n\t\u001b\u0017\u001b#");
            int i3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i4 = s2 + s2;
                int i5 = i3;
                while (i5 != 0) {
                    int i6 = i4 ^ i5;
                    i5 = (i4 & i5) << 1;
                    i4 = i6;
                }
                iArr2[i3] = abstractC0283bUUU2.kj(iBj2 - i4);
                i3 = (i3 & 1) + (i3 | 1);
            }
            throw new TypeMismatchException(new String(iArr2, 0, i3));
        }
        short sUU2 = (short) (C0478xe.UU() ^ (-20719));
        int iUU5 = C0478xe.UU();
        short s3 = (short) ((iUU5 | (-11316)) & ((~iUU5) | (~(-11316))));
        int[] iArr3 = new int["\u0010\u007f\u0012\u0005;~\t}\u000b\u0005<\t3w\ny\u0003\u0003-{}*r{'lnph".length()];
        Xr xr3 = new Xr("\u0010\u007f\u0012\u0005;~\t}\u000b\u0005<\t3w\ny\u0003\u0003-{}*r{'lnph");
        int i7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s4 = sUU2;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s4 ^ i8;
                i8 = (s4 & i8) << 1;
                s4 = i9 == true ? 1 : 0;
            }
            while (iBj3 != 0) {
                int i10 = s4 ^ iBj3;
                iBj3 = (s4 & iBj3) << 1;
                s4 = i10 == true ? 1 : 0;
            }
            iArr3[i7] = abstractC0283bUUU3.kj((s4 & s3) + (s4 | s3));
            i7++;
        }
        throw new TypeMismatchException(new String(iArr3, 0, i7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v75, types: [int] */
    @Override // org.apache.cordova.file.Filesystem
    public JSONObject getFileMetadataForLocalURL(LocalFilesystemURL localFilesystemURL) throws JSONException, ProtocolException, FileNotFoundException {
        String mimeType;
        JSONObject jSONObject = new JSONObject();
        long assetSize = localFilesystemURL.isDirectory ? 0L : getAssetSize(localFilesystemURL.path);
        int iUU = KK.UU();
        short s = (short) ((iUU | (-27739)) & ((~iUU) | (~(-27739))));
        int iUU2 = KK.UU();
        short s2 = (short) (((~(-23742)) & iUU2) | ((~iUU2) & (-23742)));
        int[] iArr = new int["\u0011\f\"x".length()];
        Xr xr = new Xr("\u0011\f\"x");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            short s5 = s;
            int i = s;
            while (i != 0) {
                int i2 = s5 ^ i;
                i = (s5 & i) << 1;
                s5 = i2 == true ? 1 : 0;
            }
            int i3 = s3 * s2;
            while (i3 != 0) {
                int i4 = s5 ^ i3;
                i3 = (s5 & i3) << 1;
                s5 = i4 == true ? 1 : 0;
            }
            iArr[s3] = abstractC0283bUUU.kj((s4 ^ s5) + iBj);
            s3 = (s3 & 1) + (s3 | 1);
        }
        try {
            jSONObject.put(new String(iArr, 0, s3), assetSize);
            int iUU3 = qd.UU();
            String strVU = uq.vU("jnh\\", (short) ((iUU3 | (-6660)) & ((~iUU3) | (~(-6660)))));
            if (localFilesystemURL.isDirectory) {
                int iUU4 = ZK.UU();
                short s6 = (short) (((~25442) & iUU4) | ((~iUU4) & 25442));
                int iUU5 = ZK.UU();
                mimeType = LK.qU("\\\u0004\u001d\u001dM\u000bu\u0013\f\u0012\u0019w\u0001_", s6, (short) (((~5712) & iUU5) | ((~iUU5) & 5712)));
            } else {
                mimeType = this.resourceApi.getMimeType(toNativeUri(localFilesystemURL));
            }
            jSONObject.put(strVU, mimeType);
            int iUU6 = ZK.UU();
            short s7 = (short) ((iUU6 | 6177) & ((~iUU6) | (~6177)));
            int iUU7 = ZK.UU();
            short s8 = (short) ((iUU7 | 351) & ((~iUU7) | (~351)));
            int[] iArr2 = new int["\"\u0016#\u001c".length()];
            Xr xr2 = new Xr("\"\u0016#\u001c");
            int i5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s9 = s7;
                int i6 = i5;
                while (i6 != 0) {
                    int i7 = s9 ^ i6;
                    i6 = (s9 & i6) << 1;
                    s9 = i7 == true ? 1 : 0;
                }
                iArr2[i5] = abstractC0283bUUU2.kj((iBj2 - s9) - s8);
                i5++;
            }
            jSONObject.put(new String(iArr2, 0, i5), new File(localFilesystemURL.path).getName());
            int iUU8 = C0478xe.UU();
            short s10 = (short) ((iUU8 | (-6557)) & ((~iUU8) | (~(-6557))));
            int[] iArr3 = new int["v\u0005zy\\l~q".length()];
            Xr xr3 = new Xr("v\u0005zy\\l~q");
            int i8 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i9 = s10 + s10 + s10 + i8;
                while (iBj3 != 0) {
                    int i10 = i9 ^ iBj3;
                    iBj3 = (i9 & iBj3) << 1;
                    i9 = i10;
                }
                iArr3[i8] = abstractC0283bUUU3.kj(i9);
                i8 = (i8 & 1) + (i8 | 1);
            }
            jSONObject.put(new String(iArr3, 0, i8), localFilesystemURL.path);
            short sUU = (short) (C0333iU.UU() ^ 15287);
            int[] iArr4 = new int["\u0005I]\u0002{C \u0015EwJ3apc;".length()];
            Xr xr4 = new Xr("\u0005I]\u0002{C \u0015EwJ3apc;");
            int i11 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                short s11 = C0495yd.UU[i11 % C0495yd.UU.length];
                int i12 = sUU + sUU;
                int i13 = (i12 & i11) + (i12 | i11);
                int i14 = ((~i13) & s11) | ((~s11) & i13);
                while (iBj4 != 0) {
                    int i15 = i14 ^ iBj4;
                    iBj4 = (i14 & iBj4) << 1;
                    i14 = i15;
                }
                iArr4[i11] = abstractC0283bUUU4.kj(i14);
                i11++;
            }
            jSONObject.put(new String(iArr4, 0, i11), 0);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // org.apache.cordova.file.Filesystem
    public LocalFilesystemURL[] listChildren(LocalFilesystemURL localFilesystemURL) throws FileNotFoundException {
        String strSubstring = localFilesystemURL.path.substring(1);
        short sUU = (short) (ZK.UU() ^ 3321);
        int iUU = ZK.UU();
        if (strSubstring.endsWith(LX.pU("K", sUU, (short) (((~22127) & iUU) | ((~iUU) & 22127))))) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        try {
            String[] strArrListAssets = listAssets(strSubstring);
            LocalFilesystemURL[] localFilesystemURLArr = new LocalFilesystemURL[strArrListAssets.length];
            for (int i = 0; i < strArrListAssets.length; i++) {
                localFilesystemURLArr[i] = localUrlforFullPath(new File(localFilesystemURL.path, strArrListAssets[i]).getPath());
            }
            return localFilesystemURLArr;
        } catch (IOException e) {
            FileNotFoundException fileNotFoundException = new FileNotFoundException();
            fileNotFoundException.initCause(e);
            throw fileNotFoundException;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.cordova.file.Filesystem
    public boolean recursiveRemoveFileAtLocalURL(LocalFilesystemURL localFilesystemURL) throws NoModificationAllowedException {
        int iUU = ZK.UU();
        throw new NoModificationAllowedException(C0470xS.UU("\u000145(88e(:.i=1.2{??>L", (short) (((~11550) & iUU) | ((~iUU) & 11550))));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    @Override // org.apache.cordova.file.Filesystem
    public boolean removeFileAtLocalURL(LocalFilesystemURL localFilesystemURL) throws InvalidModificationException, NoModificationAllowedException {
        short sUU = (short) (GZ.UU() ^ 22895);
        int iUU = GZ.UU();
        short s = (short) (((~9472) & iUU) | ((~iUU) & 9472));
        int[] iArr = new int["_\u0013\u0014\u0007\u0017\u0017D\u0007\u0019\rH\u001c\u0010\r\u0011Z\u001e\u001e\u001d+".length()];
        Xr xr = new Xr("_\u0013\u0014\u0007\u0017\u0017D\u0007\u0019\rH\u001c\u0010\r\u0011Z\u001e\u001e\u001d+");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - ((sUU & s2) + (sUU | s2));
            int i = s;
            while (i != 0) {
                int i2 = iBj ^ i;
                i = (iBj & i) << 1;
                iBj = i2;
            }
            iArr[s2] = abstractC0283bUUU.kj(iBj);
            s2 = (s2 & 1) + (s2 | 1);
        }
        throw new NoModificationAllowedException(new String(iArr, 0, s2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v52, types: [int] */
    @Override // org.apache.cordova.file.Filesystem
    public LocalFilesystemURL toLocalUri(Uri uri) {
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-4389)) & ((~iUU) | (~(-4389))));
        short sUU = (short) (Xe.UU() ^ (-6654));
        int[] iArr = new int["#~7\u000f".length()];
        Xr xr = new Xr("#~7\u000f");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (s2 * sUU) ^ s;
            while (iBj != 0) {
                int i2 = i ^ iBj;
                iBj = (i & iBj) << 1;
                i = i2;
            }
            iArr[s2] = abstractC0283bUUU.kj(i);
            s2 = (s2 & 1) + (s2 | 1);
        }
        if (!new String(iArr, 0, s2).equals(uri.getScheme())) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(new File(uri.getPath()));
        String encodedPath = this.rootUri.getEncodedPath();
        String strSubstring = encodedPath.substring(0, encodedPath.length() - 1);
        if (!uriFromFile.getEncodedPath().startsWith(strSubstring)) {
            return null;
        }
        String strSubstring2 = uriFromFile.getEncodedPath().substring(strSubstring.length());
        if (!strSubstring2.isEmpty()) {
            strSubstring2 = strSubstring2.substring(1);
        }
        Uri.Builder builder = new Uri.Builder();
        short sUU2 = (short) (ZK.UU() ^ 22181);
        int[] iArr2 = new int["i;]r#Y,".length()];
        Xr xr2 = new Xr("i;]r#Y,");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s3 = C0495yd.UU[i3 % C0495yd.UU.length];
            short s4 = sUU2;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s4 ^ i4;
                i4 = (s4 & i4) << 1;
                s4 = i5 == true ? 1 : 0;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(iBj2 - (s3 ^ s4));
            i3++;
        }
        Uri.Builder builderScheme = builder.scheme(new String(iArr2, 0, i3));
        int iUU2 = C0478xe.UU();
        short s5 = (short) (((~(-25676)) & iUU2) | ((~iUU2) & (-25676)));
        int[] iArr3 = new int["|~qnxsy||".length()];
        Xr xr3 = new Xr("|~qnxsy||");
        int i6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s6 = s5;
            int i7 = i6;
            while (i7 != 0) {
                int i8 = s6 ^ i7;
                i7 = (s6 & i7) << 1;
                s6 = i8 == true ? 1 : 0;
            }
            iArr3[i6] = abstractC0283bUUU3.kj(s6 + iBj3);
            i6++;
        }
        Uri.Builder builderPath = builderScheme.authority(new String(iArr3, 0, i6)).path(this.name);
        if (!strSubstring2.isEmpty()) {
            builderPath.appendEncodedPath(strSubstring2);
        }
        if (isDirectory(strSubstring2) || uri.getPath().endsWith(C0317gZ.KU(">", (short) (Bf.UU() ^ (-24733))))) {
            builderPath.appendEncodedPath("");
        }
        return LocalFilesystemURL.parse(builderPath.build());
    }

    @Override // org.apache.cordova.file.Filesystem
    public Uri toNativeUri(LocalFilesystemURL localFilesystemURL) {
        return nativeUriForFullPath(localFilesystemURL.path);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.cordova.file.Filesystem
    public long truncateFileAtURL(LocalFilesystemURL localFilesystemURL, long j) throws NoModificationAllowedException, IOException {
        int iUU = ZK.UU();
        short s = (short) ((iUU | 14329) & ((~iUU) | (~14329)));
        int[] iArr = new int["._^Oec\u000fOWI\u0003TNIK\u0013ljgs".length()];
        Xr xr = new Xr("._^Oec\u000fOWI\u0003TNIK\u0013ljgs");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s ^ s2;
            while (iBj != 0) {
                int i2 = i ^ iBj;
                iBj = (i & iBj) << 1;
                i = i2;
            }
            iArr[s2] = abstractC0283bUUU.kj(i);
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        throw new NoModificationAllowedException(new String(iArr, 0, s2));
    }

    @Override // org.apache.cordova.file.Filesystem
    long writeToFileAtURL(LocalFilesystemURL localFilesystemURL, String str, int i, boolean z) throws NoModificationAllowedException, IOException {
        int iUU = Xe.UU();
        short s = (short) (((~(-12202)) & iUU) | ((~iUU) & (-12202)));
        short sUU = (short) (Xe.UU() ^ (-20556));
        int[] iArr = new int["v('\u0018&$O\u0010 \u0012K\u001d\u000f\n\fS\u0015\u0013\u0010\u001c".length()];
        Xr xr = new Xr("v('\u0018&$O\u0010 \u0012K\u001d\u000f\n\fS\u0015\u0013\u0010\u001c");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s + i2;
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[i2] = abstractC0283bUUU.kj(i3 - sUU);
            i2++;
        }
        throw new NoModificationAllowedException(new String(iArr, 0, i2));
    }
}
