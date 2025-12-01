package org.apache.cordova.file;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.cordova.CordovaResourceApi;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0333iU;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0520zr;
import qe.GZ;
import qe.LX;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ContentFilesystem extends Filesystem {
    private final Context context;

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentFilesystem(Context context, CordovaResourceApi cordovaResourceApi) {
        int iUU = C0333iU.UU();
        Uri uri = Uri.parse(C0470xS.kU("fsszlv}D:;", (short) (((~9648) & iUU) | ((~iUU) & 9648))));
        int iUU2 = ZK.UU();
        super(uri, C0388nq.GU("7B@E5=B", (short) (((~5573) & iUU2) | ((~iUU2) & 5573)), (short) (ZK.UU() ^ 26853)), cordovaResourceApi);
        this.context = context;
    }

    private Long resourceSizeForCursor(Cursor cursor) {
        String string;
        short sUU = (short) (C0478xe.UU() ^ (-2831));
        int[] iArr = new int["\u0015*!3\u001f".length()];
        Xr xr = new Xr("\u0015*!3\u001f");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i2 & i) + (i2 | i)));
            i = (i & 1) + (i | 1);
        }
        int columnIndex = cursor.getColumnIndex(new String(iArr, 0, i));
        if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null) {
            return null;
        }
        return Long.valueOf(Long.parseLong(string));
    }

    @Override // org.apache.cordova.file.Filesystem
    public LocalFilesystemURL URLforFilesystemPath(String str) {
        return null;
    }

    @Override // org.apache.cordova.file.Filesystem
    public boolean canRemoveFileAtLocalURL(LocalFilesystemURL localFilesystemURL) {
        return true;
    }

    @Override // org.apache.cordova.file.Filesystem
    public String filesystemPathForURL(LocalFilesystemURL localFilesystemURL) {
        File fileMapUriToFile = this.resourceApi.mapUriToFile(toNativeUri(localFilesystemURL));
        if (fileMapUriToFile == null) {
            return null;
        }
        return fileMapUriToFile.getAbsolutePath();
    }

    @Override // org.apache.cordova.file.Filesystem
    public JSONObject getFileForLocalURL(LocalFilesystemURL localFilesystemURL, String str, JSONObject jSONObject, boolean z) throws JSONException, IOException, TypeMismatchException {
        short sUU = (short) (C0478xe.UU() ^ (-21379));
        int iUU = C0478xe.UU();
        throw new UnsupportedOperationException(XW.jU("F\bk\u0012[\u0015!/mS;wC{Tv#ROIi,sYJ\u0015|dn\u000fP@~pKLr{4k<.]m%\u0015c@o3\u0004\u001f)\u000e55u(<Ux\f_$WOa\u0003\u0013^s>\u0016D\u007fA", sUU, (short) (((~(-14240)) & iUU) | ((~iUU) & (-14240)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[Catch: IOException -> 0x00fb, all -> 0x0105, TryCatch #2 {IOException -> 0x00fb, blocks: (B:4:0x0012, B:6:0x0018, B:8:0x001e, B:9:0x0022, B:11:0x0028, B:13:0x0030), top: B:43:0x0012, outer: #0 }] */
    @Override // org.apache.cordova.file.Filesystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject getFileMetadataForLocalURL(org.apache.cordova.file.LocalFilesystemURL r14) throws java.net.ProtocolException, org.json.JSONException, java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.file.ContentFilesystem.getFileMetadataForLocalURL(org.apache.cordova.file.LocalFilesystemURL):org.json.JSONObject");
    }

    protected Long lastModifiedDateForCursor(Cursor cursor) {
        String string;
        int iUU = GZ.UU();
        short s = (short) ((iUU | 7066) & ((~iUU) | (~7066)));
        int iUU2 = GZ.UU();
        int columnIndex = cursor.getColumnIndex(LX.pU("Z3v\u0019Z!\u00124gU\u0017ck", s, (short) ((iUU2 | 27231) & ((~iUU2) | (~27231)))));
        if (columnIndex == -1) {
            short sUU = (short) (C0478xe.UU() ^ (-964));
            int[] iArr = new int["\u001e\u0014')\u0015$'\u001d#!%\"\"".length()];
            Xr xr = new Xr("\u001e\u0014')\u0015$'\u001d#!%\"\"");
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
                iArr[i] = abstractC0283bUUU.kj(iBj - s2);
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = i ^ i4;
                    i4 = (i & i4) << 1;
                    i = i5;
                }
            }
            columnIndex = cursor.getColumnIndex(new String(iArr, 0, i));
        }
        if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null) {
            return null;
        }
        return Long.valueOf(Long.parseLong(string));
    }

    @Override // org.apache.cordova.file.Filesystem
    public LocalFilesystemURL[] listChildren(LocalFilesystemURL localFilesystemURL) throws FileNotFoundException {
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-15383)) & ((~iUU) | (~(-15383))));
        int iUU2 = C0478xe.UU();
        throw new UnsupportedOperationException(ServiceConnectionC0361kT.XU("THEI+U\\[SP_.b;_TS_IGB\u001f!\u0019hjp\u001dqtpqquxjj'nx|+o||\u0004u\u007f\u0007MB5k\u000b}9\r\u0001\u0010\r\u000b\u0016\u0006m\u0012\u0007\u0006\u0012l\u0011\u0015\u000f}% \"\u0014\u001d\u0006\u0004~S\u001e$*,\u001e\u001b\u001fi", s, (short) (((~(-3923)) & iUU2) | ((~iUU2) & (-3923)))));
    }

    protected Cursor openCursorForURL(Uri uri) {
        try {
            return this.context.getContentResolver().query(uri, null, null, null, null);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // org.apache.cordova.file.Filesystem
    public boolean recursiveRemoveFileAtLocalURL(LocalFilesystemURL localFilesystemURL) throws NoModificationAllowedException {
        int iUU = qd.UU();
        short s = (short) ((iUU | (-25264)) & ((~iUU) | (~(-25264))));
        int iUU2 = qd.UU();
        throw new NoModificationAllowedException(TL.JU("\u0010r\"\u00136\u0015d\"='C7HlR=d)\b5\u001ae!L+", s, (short) (((~(-25806)) & iUU2) | ((~iUU2) & (-25806)))));
    }

    @Override // org.apache.cordova.file.Filesystem
    public boolean removeFileAtLocalURL(LocalFilesystemURL localFilesystemURL) throws NoModificationAllowedException {
        Uri nativeUri = toNativeUri(localFilesystemURL);
        try {
            this.context.getContentResolver().delete(nativeUri, null, null);
            return true;
        } catch (UnsupportedOperationException e) {
            int iUU = Bf.UU();
            NoModificationAllowedException noModificationAllowedException = new NoModificationAllowedException(C0520zr.VU("~J?-sCXqr\u0016\u0011[8\u001a\u00140gl\u0017-W\u0002W\u001edo>M_\u0010&8m\u0019\f#5L\u0018o", (short) ((iUU | (-10118)) & ((~iUU) | (~(-10118))))) + nativeUri);
            noModificationAllowedException.initCause(e);
            throw noModificationAllowedException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [int] */
    @Override // org.apache.cordova.file.Filesystem
    public LocalFilesystemURL toLocalUri(Uri uri) {
        int iUU = C0333iU.UU();
        short s = (short) (((~3068) & iUU) | ((~iUU) & 3068));
        int[] iArr = new int["ZechX`e".length()];
        Xr xr = new Xr("ZechX`e");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(s + s2 + abstractC0283bUUU.bj(iHm));
            s2 = (s2 & 1) + (s2 | 1);
        }
        if (!new String(iArr, 0, s2).equals(uri.getScheme())) {
            return null;
        }
        String encodedPath = uri.getEncodedPath();
        if (encodedPath.length() > 0) {
            encodedPath = encodedPath.substring(1);
        }
        Uri.Builder builder = new Uri.Builder();
        short sUU = (short) (C0333iU.UU() ^ 6876);
        int[] iArr2 = new int["MM^MOQI".length()];
        Xr xr2 = new Xr("MM^MOQI");
        int i = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s3 = sUU;
            int i2 = sUU;
            while (i2 != 0) {
                int i3 = s3 ^ i2;
                i2 = (s3 & i2) << 1;
                s3 = i3 == true ? 1 : 0;
            }
            int i4 = (s3 & i) + (s3 | i);
            iArr2[i] = abstractC0283bUUU2.kj((i4 & iBj) + (i4 | iBj));
            i++;
        }
        Uri.Builder builderScheme = builder.scheme(new String(iArr2, 0, i));
        short sUU2 = (short) (ZK.UU() ^ 8008);
        int[] iArr3 = new int["\u0018\u001c\r\f\u001c\u0019\u001d\"\u0018".length()];
        Xr xr3 = new Xr("\u0018\u001c\r\f\u001c\u0019\u001d\"\u0018");
        int i5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i5] = abstractC0283bUUU3.kj((((~i5) & sUU2) | ((~sUU2) & i5)) + abstractC0283bUUU3.bj(iHm3));
            i5 = (i5 & 1) + (i5 | 1);
        }
        Uri.Builder builderAppendPath = builderScheme.authority(new String(iArr3, 0, i5)).path(this.name).appendPath(uri.getAuthority());
        if (encodedPath.length() > 0) {
            builderAppendPath.appendEncodedPath(encodedPath);
        }
        return LocalFilesystemURL.parse(builderAppendPath.encodedQuery(uri.getEncodedQuery()).encodedFragment(uri.getEncodedFragment()).build());
    }

    @Override // org.apache.cordova.file.Filesystem
    public Uri toNativeUri(LocalFilesystemURL localFilesystemURL) {
        String encodedPath = localFilesystemURL.uri.getEncodedPath();
        int length = this.name.length();
        String strSubstring = encodedPath.substring((length & 2) + (length | 2));
        if (strSubstring.length() < 2) {
            return null;
        }
        int iUU = qd.UU();
        String str = C0290cX.uU("ozx}muz?32", (short) (((~(-14806)) & iUU) | ((~iUU) & (-14806))), (short) (qd.UU() ^ (-5038))) + strSubstring;
        String encodedQuery = localFilesystemURL.uri.getEncodedQuery();
        if (encodedQuery != null) {
            str = str + '?' + encodedQuery;
        }
        String encodedFragment = localFilesystemURL.uri.getEncodedFragment();
        if (encodedFragment != null) {
            str = str + '#' + encodedFragment;
        }
        return Uri.parse(str);
    }

    @Override // org.apache.cordova.file.Filesystem
    public long truncateFileAtURL(LocalFilesystemURL localFilesystemURL, long j) throws NoModificationAllowedException {
        int iUU = qd.UU();
        throw new NoModificationAllowedException(C0470xS.kU("Fszrkv0~+\u0001\u007f\u0004}sr\u0007x4{\u007f\u0004}9\u0002\u0005\u0013\u0003\r?\n\u0016\u0016C\b\u0015\u0015\u001c\u000e\u0018\u001fK\u0002\u007fw", (short) ((iUU | (-5655)) & ((~iUU) | (~(-5655))))));
    }

    @Override // org.apache.cordova.file.Filesystem
    public long writeToFileAtURL(LocalFilesystemURL localFilesystemURL, String str, int i, boolean z) throws NoModificationAllowedException {
        short sUU = (short) (Xe.UU() ^ (-18487));
        int iUU = Xe.UU();
        throw new NoModificationAllowedException(C0388nq.GU("'RWMDM\u0005Q{RLBL<uICr8:<4m45A/7g0:8c&1/4$,1[\u0010\f\u0002", sUU, (short) ((iUU | (-25560)) & ((~iUU) | (~(-25560))))));
    }
}
