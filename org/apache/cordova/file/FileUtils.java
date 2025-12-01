package org.apache.cordova.file;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.PointerIconCompat;
import com.google.firebase.FirebaseError;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.commons.io.IOUtils;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaPreferences;
import org.apache.cordova.CordovaResourceApi;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.apache.cordova.PermissionHelper;
import org.apache.cordova.PluginResult;
import org.apache.cordova.file.Filesystem;
import org.apache.cordova.file.Filesystem.LimitedInputStream;
import org.apache.cordova.file.PendingRequests;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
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
public class FileUtils extends CordovaPlugin {
    public static int ABORT_ERR = 3;
    public static final int ACTION_GET_DIRECTORY = 2;
    public static final int ACTION_GET_FILE = 0;
    public static final int ACTION_WRITE = 1;
    public static int ENCODING_ERR = 5;
    public static int INVALID_MODIFICATION_ERR = 9;
    public static int INVALID_STATE_ERR = 7;
    private static final String LOG_TAG;
    public static int NOT_FOUND_ERR = 1;
    public static int NOT_READABLE_ERR = 4;
    public static int NO_MODIFICATION_ALLOWED_ERR = 6;
    public static int PATH_EXISTS_ERR = 12;
    public static int QUOTA_EXCEEDED_ERR = 10;
    public static final int READ = 4;
    public static int SECURITY_ERR = 2;
    public static int SYNTAX_ERR = 8;
    public static int TYPE_MISMATCH_ERR = 11;
    public static int UNKNOWN_ERR = 1000;
    public static final int WRITE = 3;
    private static FileUtils filePlugin = null;
    private boolean configured = false;
    public ArrayList<Filesystem> filesystems;
    public PendingRequests pendingRequests;
    private String[] permissions;

    public interface FileOp {
        void run(JSONArray jSONArray) throws Exception;
    }

    /* renamed from: -$$Nest$mgetFile, reason: not valid java name */
    static /* bridge */ /* synthetic */ JSONObject m2065$$Nest$mgetFile(FileUtils fileUtils, String str, String str2, JSONObject jSONObject, boolean z) throws MalformedURLException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                return filesystemFilesystemForURL.getFileForLocalURL(localFilesystemURL, str2, jSONObject, z);
            }
            int iUU = Xe.UU();
            throw new MalformedURLException(C0520zr.VU("\u0011x;)e5\u0016S77.O_\"'Z\u0013\u0001RcM&VcOt,R1\u000e\u001a4\ti", (short) ((iUU | (-20243)) & ((~iUU) | (~(-20243))))));
        } catch (IllegalArgumentException e) {
            int iUU2 = Bf.UU();
            MalformedURLException malformedURLException = new MalformedURLException(ServiceConnectionC0361kT.gU("^vykhsjpjzdb\u001dbdf^kpiiY`\u0012FB;", (short) (((~(-7479)) & iUU2) | ((~iUU2) & (-7479)))));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* renamed from: -$$Nest$mgetFileMetadata, reason: not valid java name */
    static /* bridge */ /* synthetic */ JSONObject m2066$$Nest$mgetFileMetadata(FileUtils fileUtils, String str) throws MalformedURLException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                return filesystemFilesystemForURL.getFileMetadataForLocalURL(localFilesystemURL);
            }
            throw new MalformedURLException(C0317gZ.KU("\"Bq:>BB.87/-g/'3(/'33^$,.Z.!!*U\n\u0006~", (short) (KK.UU() ^ (-12089))));
        } catch (IllegalArgumentException e) {
            int iUU = ZK.UU();
            MalformedURLException malformedURLException = new MalformedURLException(C0300eb.QU("\u0004\u001e\u001f\u0013\u0016#\u0018  2\u001a\u001aZ\"\"&\u0004\u0013\u0016\u0011\u0017\t\u000eA{yp", (short) (((~14592) & iUU) | ((~iUU) & 14592))));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [int] */
    /* renamed from: -$$Nest$mgetParent, reason: not valid java name */
    static /* bridge */ /* synthetic */ JSONObject m2067$$Nest$mgetParent(FileUtils fileUtils, String str) throws MalformedURLException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                Uri uriBuild = localFilesystemURL.uri;
                String parent = new File(localFilesystemURL.uri.getPath()).getParent();
                short sUU = (short) (Xe.UU() ^ (-28083));
                short sUU2 = (short) (Xe.UU() ^ (-10244));
                int[] iArr = new int["*".length()];
                Xr xr = new Xr("*");
                short s = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s] = abstractC0283bUUU.kj(((sUU + s) + abstractC0283bUUU.bj(iHm)) - sUU2);
                    s = (s & 1) + (s | 1);
                }
                if (!new String(iArr, 0, s).equals(parent)) {
                    uriBuild = localFilesystemURL.uri.buildUpon().path(parent + IOUtils.DIR_SEPARATOR_UNIX).build();
                }
                return filesystemFilesystemForURL.getEntryForLocalURL(LocalFilesystemURL.parse(uriBuild));
            }
            int iUU = C0333iU.UU();
            short s2 = (short) (((~14499) & iUU) | ((~iUU) & 14499));
            int[] iArr2 = new int["\u0018:k6<BD2>?99u?9G>GAOQ~FPT\u0003XMOZ\b><7".length()];
            Xr xr2 = new Xr("\u0018:k6<BD2>?99u?9G>GAOQ~FPT\u0003XMOZ\b><7");
            int i = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                int i2 = (s2 & s2) + (s2 | s2);
                int i3 = s2;
                while (i3 != 0) {
                    int i4 = i2 ^ i3;
                    i3 = (i2 & i3) << 1;
                    i2 = i4;
                }
                iArr2[i] = abstractC0283bUUU2.kj(iBj - (i2 + i));
                i++;
            }
            throw new MalformedURLException(new String(iArr2, 0, i));
        } catch (IllegalArgumentException e) {
            int iUU2 = ZK.UU();
            short s3 = (short) (((~921) & iUU2) | ((~iUU2) & 921));
            int iUU3 = ZK.UU();
            MalformedURLException malformedURLException = new MalformedURLException(C0388nq.GU("\b #\u0015\u0012\u001d\u0014\u001a\u0014$\u000e\fF\f\u000e\u0010\b\u0015\u001a\u0013\u0013\u0003\n;okd", s3, (short) ((iUU3 | 27281) & ((~iUU3) | (~27281)))));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* renamed from: -$$Nest$mgetReadPermission, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2068$$Nest$mgetReadPermission(FileUtils fileUtils, String str, int i, CallbackContext callbackContext) {
        PermissionHelper.requestPermission(fileUtils, fileUtils.pendingRequests.createRequest(str, i, callbackContext), C0470xS.bU("'5,;940z>4B>;FG>EE\u0006+\u001f\u001c <#74&41%1E:<8<,32", (short) (ZK.UU() ^ 28408)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* renamed from: -$$Nest$mgetWritePermission, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2069$$Nest$mgetWritePermission(FileUtils fileUtils, String str, int i, CallbackContext callbackContext) {
        int iCreateRequest = fileUtils.pendingRequests.createRequest(str, i, callbackContext);
        int iUU = KK.UU();
        short s = (short) (((~(-21181)) & iUU) | ((~iUU) & (-21181)));
        short sUU = (short) (KK.UU() ^ (-18896));
        int[] iArr = new int["N\u0012xc@\u0007f\u007ft\u000b}.y\ry\u0004 a&j,p\u0015v40c(Ijy\u000eju+g\b-<9\u0015".length()];
        Xr xr = new Xr("N\u0012xc@\u0007f\u007ft\u000b}.y\ry\u0004 a&j,p\u0015v40c(Ijy\u000eju+g\b-<9\u0015");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            short s4 = s;
            int i2 = s;
            while (i2 != 0) {
                int i3 = s4 ^ i2;
                i2 = (s4 & i2) << 1;
                s4 = i3 == true ? 1 : 0;
            }
            int i4 = s2 * sUU;
            while (i4 != 0) {
                int i5 = s4 ^ i4;
                i4 = (s4 & i4) << 1;
                s4 = i5 == true ? 1 : 0;
            }
            int i6 = ((~s4) & s3) | ((~s3) & s4);
            iArr[s2] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            s2 = (s2 & 1) + (s2 | 1);
        }
        PermissionHelper.requestPermission(fileUtils, iCreateRequest, new String(iArr, 0, s2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* renamed from: -$$Nest$mreadEntries, reason: not valid java name */
    static /* bridge */ /* synthetic */ JSONArray m2071$$Nest$mreadEntries(FileUtils fileUtils, String str) throws MalformedURLException, FileNotFoundException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL == null) {
                int iUU = C0333iU.UU();
                throw new MalformedURLException(uq.vU("\r/`+)/1\u001f34..b,&4\u0013\u001c\u0016$\u001eK\u0013\u001d)W-\"\u001c'T\u000b1,", (short) (((~17336) & iUU) | ((~iUU) & 17336))));
            }
            LocalFilesystemURL[] localFilesystemURLArrListChildren = filesystemFilesystemForURL.listChildren(localFilesystemURL);
            JSONArray jSONArray = new JSONArray();
            if (localFilesystemURLArrListChildren != null) {
                int length = localFilesystemURLArrListChildren.length;
                int i = 0;
                while (i < length) {
                    jSONArray.put(filesystemFilesystemForURL.makeEntryForURL(localFilesystemURLArrListChildren[i]));
                    int i2 = 1;
                    while (i2 != 0) {
                        int i3 = i ^ i2;
                        i2 = (i & i2) << 1;
                        i = i3;
                    }
                }
            }
            return jSONArray;
        } catch (IllegalArgumentException e) {
            int iUU2 = Xe.UU();
            short s = (short) (((~(-10609)) & iUU2) | ((~iUU2) & (-10609)));
            int iUU3 = Xe.UU();
            short s2 = (short) (((~(-22016)) & iUU3) | ((~iUU3) & (-22016)));
            int[] iArr = new int[">x\u001a2Mz\u0014<X\u000b\u0013'\u007fg\f0j\u001a=\\z\r&yPn\u0006".length()];
            Xr xr = new Xr(">x\u001a2Mz\u0014<X\u000b\u0013'\u007fg\f0j\u001a=\\z\r&yPn\u0006");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i4 = s3 * s2;
                iArr[s3] = abstractC0283bUUU.kj(iBj - ((i4 | s) & ((~i4) | (~s))));
                s3 = (s3 & 1) + (s3 | 1);
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr, 0, s3));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* renamed from: -$$Nest$mremove, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m2072$$Nest$mremove(FileUtils fileUtils, String str) throws MalformedURLException, NoModificationAllowedException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            if (!"".equals(localFilesystemURL.path)) {
                int iUU = Xe.UU();
                if (!C0368kv.BU("-", (short) ((iUU | (-6320)) & ((~iUU) | (~(-6320)))), (short) (Xe.UU() ^ (-25309))).equals(localFilesystemURL.path)) {
                    Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localFilesystemURL);
                    if (filesystemFilesystemForURL != null) {
                        return filesystemFilesystemForURL.removeFileAtLocalURL(localFilesystemURL);
                    }
                    throw new MalformedURLException(QS.PU("'Gv?CGG3=<42l4,8-4,88c)13_3&&/Z\u000f\u000b\u0004", (short) (C0333iU.UU() ^ 1226)));
                }
            }
            throw new NoModificationAllowedException(Lq.xU("\u000eLFRn:UG@i.\u000fE:_0 \t&=3?LRr4\u001cr\u00106R\u0003(N&", (short) (ZK.UU() ^ 14568)));
        } catch (IllegalArgumentException e) {
            short sUU = (short) (C0478xe.UU() ^ (-16056));
            short sUU2 = (short) (C0478xe.UU() ^ (-15851));
            int[] iArr = new int["4A-\u001b^\u0001\u0013\u0019Hu\u001e\u0019^@+4Q1sLzL')7\u001e`".length()];
            Xr xr = new Xr("4A-\u001b^\u0001\u0013\u0019Hu\u001e\u0019^@+4Q1sLzL')7\u001e`");
            short s = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[s % C0495yd.UU.length];
                int i = (s * sUU2) + sUU;
                iArr[s] = abstractC0283bUUU.kj(iBj - ((s2 | i) & ((~s2) | (~i))));
                s = (s & 1) + (s | 1);
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr, 0, s));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* renamed from: -$$Nest$mremoveRecursively, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m2073$$Nest$mremoveRecursively(FileUtils fileUtils, String str) throws MalformedURLException, NoModificationAllowedException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            if (!"".equals(localFilesystemURL.path)) {
                int iUU = Bf.UU();
                if (!C0470xS.UU("\u001f", (short) ((iUU | (-10850)) & ((~iUU) | (~(-10850))))).equals(localFilesystemURL.path)) {
                    Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localFilesystemURL);
                    if (filesystemFilesystemForURL != null) {
                        return filesystemFilesystemForURL.recursiveRemoveFileAtLocalURL(localFilesystemURL);
                    }
                    int iUU2 = C0333iU.UU();
                    short s = (short) (((~8986) & iUU2) | ((~iUU2) & 8986));
                    int iUU3 = C0333iU.UU();
                    short s2 = (short) (((~15061) & iUU3) | ((~iUU3) & 15061));
                    int[] iArr = new int["\u001b=n9?EG5AB<<xB<JAJDRT\u0002ISW\u0006[PR]\u000bA?:".length()];
                    Xr xr = new Xr("\u001b=n9?EG5AB<<xB<JAJDRT\u0002ISW\u0006[PR]\u000bA?:");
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
                        iArr[i] = abstractC0283bUUU.kj((iBj - s3) + s2);
                        int i4 = 1;
                        while (i4 != 0) {
                            int i5 = i ^ i4;
                            i4 = (i & i4) << 1;
                            i = i5;
                        }
                    }
                    throw new MalformedURLException(new String(iArr, 0, i));
                }
            }
            short sUU = (short) (KK.UU() ^ (-14587));
            int iUU4 = KK.UU();
            throw new NoModificationAllowedException(TL.JU(" 7<{:!\rZ#O\u0003);-+!F\u001c\u000f}7\u0013/\u001e$Z$\b\u0002oz\u000b\u0017\u0015!", sUU, (short) ((iUU4 | (-31829)) & ((~iUU4) | (~(-31829))))));
        } catch (IllegalArgumentException e) {
            int iUU5 = KK.UU();
            short s4 = (short) (((~(-30479)) & iUU5) | ((~iUU5) & (-30479)));
            int[] iArr2 = new int["D\u000fAX7\u0016e5`VC \fX{i\t\u001d[9z\u0018qD>;\u0018".length()];
            Xr xr2 = new Xr("D\u000fAX7\u0016e5`VC \fX{i\t\u001d[9z\u0018qD>;\u0018");
            int i6 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s5 = C0495yd.UU[i6 % C0495yd.UU.length];
                short s6 = s4;
                int i7 = i6;
                while (i7 != 0) {
                    int i8 = s6 ^ i7;
                    i7 = (s6 & i7) << 1;
                    s6 = i8 == true ? 1 : 0;
                }
                iArr2[i6] = abstractC0283bUUU2.kj(iBj2 - (s5 ^ s6));
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = i6 ^ i9;
                    i9 = (i6 & i9) << 1;
                    i6 = i10;
                }
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr2, 0, i6));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* renamed from: -$$Nest$mrequestAllFileSystems, reason: not valid java name */
    static /* bridge */ /* synthetic */ JSONArray m2074$$Nest$mrequestAllFileSystems(FileUtils fileUtils) {
        JSONArray jSONArray = new JSONArray();
        Iterator<Filesystem> it2 = fileUtils.filesystems.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().getRootEntry());
        }
        return jSONArray;
    }

    /* renamed from: -$$Nest$mrequestFileSystem, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m2076$$Nest$mrequestFileSystem(FileUtils fileUtils, int i, long j, CallbackContext callbackContext) throws JSONException {
        Filesystem filesystem;
        try {
            filesystem = fileUtils.filesystems.get(i);
        } catch (ArrayIndexOutOfBoundsException unused) {
            filesystem = null;
        }
        if (filesystem == null) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, NOT_FOUND_ERR));
            return;
        }
        if ((j > 0 ? filesystem.getFreeSpaceInBytes() : 0L) < j) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, QUOTA_EXCEEDED_ERR));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ServiceConnectionC0361kT.gU(";-8/", (short) (Xe.UU() ^ (-14926))), filesystem.name);
        int iUU = KK.UU();
        short s = (short) (((~(-14746)) & iUU) | ((~iUU) & (-14746)));
        int[] iArr = new int["C?>B".length()];
        Xr xr = new Xr("C?>B");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s + s;
            int i4 = i2;
            while (i4 != 0) {
                int i5 = i3 ^ i4;
                i4 = (i3 & i4) << 1;
                i3 = i5;
            }
            while (iBj != 0) {
                int i6 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i6;
            }
            iArr[i2] = abstractC0283bUUU.kj(i3);
            i2 = (i2 & 1) + (i2 | 1);
        }
        jSONObject.put(new String(iArr, 0, i2), filesystem.getRootEntry());
        callbackContext.success(jSONObject);
    }

    /* renamed from: -$$Nest$mresolveLocalFileSystemURI, reason: not valid java name */
    static /* bridge */ /* synthetic */ JSONObject m2077$$Nest$mresolveLocalFileSystemURI(FileUtils fileUtils, String str) throws MalformedURLException, FileNotFoundException {
        boolean z;
        int iUU = KK.UU();
        String strQU = C0300eb.QU("\u000b%&\u001a\u0015\"\u0017\u001f\u0017)\u0011\u0011I\u0011\u0011\u0015+:=86(-`\u0013\u0011\b", (short) (((~(-4519)) & iUU) | ((~iUU) & (-4519))));
        if (str == null) {
            throw new MalformedURLException(strQU);
        }
        Uri uri = Uri.parse(str);
        LocalFilesystemURL localUri = LocalFilesystemURL.parse(uri);
        if (localUri == null) {
            Iterator<Filesystem> it2 = fileUtils.filesystems.iterator();
            localUri = null;
            while (it2.hasNext()) {
                LocalFilesystemURL localUri2 = it2.next().toLocalUri(uri);
                if (localUri2 != null && (localUri == null || localUri2.uri.toString().length() < localUri.toString().length())) {
                    localUri = localUri2;
                }
            }
            z = true;
        } else {
            z = false;
        }
        try {
            Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localUri);
            if (filesystemFilesystemForURL == null) {
                int iUU2 = KK.UU();
                short s = (short) (((~(-11942)) & iUU2) | ((~iUU2) & (-11942)));
                int iUU3 = KK.UU();
                throw new MalformedURLException(C0290cX.uU(",L{DHLL8BA97q91=291==h.68d8++4_\u0014\u0010\t", s, (short) (((~(-14778)) & iUU3) | ((~iUU3) & (-14778)))));
            }
            if (!filesystemFilesystemForURL.exists(localUri)) {
                throw new FileNotFoundException();
            }
            if (!z) {
                localUri = filesystemFilesystemForURL.toLocalUri(filesystemFilesystemForURL.toNativeUri(localUri));
            }
            return filesystemFilesystemForURL.getEntryForLocalURL(localUri);
        } catch (IllegalArgumentException e) {
            MalformedURLException malformedURLException = new MalformedURLException(strQU);
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* renamed from: -$$Nest$mtransferTo, reason: not valid java name */
    static /* bridge */ /* synthetic */ JSONObject m2078$$Nest$mtransferTo(FileUtils fileUtils, String str, String str2, String str3, boolean z) throws EncodingException, FileNotFoundException {
        if (str == null || str2 == null) {
            throw new FileNotFoundException();
        }
        LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
        LocalFilesystemURL localFilesystemURL2 = LocalFilesystemURL.parse(str2);
        Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localFilesystemURL);
        Filesystem filesystemFilesystemForURL2 = fileUtils.filesystemForURL(localFilesystemURL2);
        if (str3 != null) {
            short sUU = (short) (C0333iU.UU() ^ 12424);
            int[] iArr = new int["\u0013".length()];
            Xr xr = new Xr("\u0013");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s = sUU;
                int i2 = sUU;
                while (i2 != 0) {
                    int i3 = s ^ i2;
                    i2 = (s & i2) << 1;
                    s = i3 == true ? 1 : 0;
                }
                iArr[i] = abstractC0283bUUU.kj(iBj - (((s & sUU) + (s | sUU)) + i));
                i++;
            }
            if (str3.contains(new String(iArr, 0, i))) {
                throw new EncodingException(C0388nq.GU("+IK\u0006KMOG\u0001N@KB", (short) (qd.UU() ^ (-6244)), (short) (qd.UU() ^ (-22232))));
            }
        }
        return filesystemFilesystemForURL2.copyFileToURL(localFilesystemURL2, str3, filesystemFilesystemForURL, localFilesystemURL, z);
    }

    /* renamed from: -$$Nest$mtruncateFile, reason: not valid java name */
    static /* bridge */ /* synthetic */ long m2079$$Nest$mtruncateFile(FileUtils fileUtils, String str, long j) throws MalformedURLException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = fileUtils.filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                return filesystemFilesystemForURL.truncateFileAtURL(localFilesystemURL, j);
            }
            int iUU = Xe.UU();
            throw new MalformedURLException(C0470xS.bU("v\u0019J\u0015\u001b!#\u0011\u001d\u001e\u0018\u0018T\u001e\u0018&\u001d& .0]%/3a7,.9f\u001d\u001b\u0016", (short) (((~(-8095)) & iUU) | ((~iUU) & (-8095)))));
        } catch (IllegalArgumentException e) {
            int iUU2 = ZK.UU();
            short s = (short) (((~31951) & iUU2) | ((~iUU2) & 31951));
            int iUU3 = ZK.UU();
            short s2 = (short) (((~23063) & iUU3) | ((~iUU3) & 23063));
            int[] iArr = new int["=\u000bsh,3)\u0011dwu\u001d\bhGu['a\u0015 E\u0019~;\u0012\r".length()];
            Xr xr = new Xr("=\u000bsh,3)\u0011dwu\u001d\bhGu['a\u0015 E\u0019~;\u0012\r");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[i % C0495yd.UU.length];
                short s4 = s;
                int i2 = s;
                while (i2 != 0) {
                    int i3 = s4 ^ i2;
                    i2 = (s4 & i2) << 1;
                    s4 = i3 == true ? 1 : 0;
                }
                int i4 = i * s2;
                while (i4 != 0) {
                    int i5 = s4 ^ i4;
                    i4 = (s4 & i4) << 1;
                    s4 = i5 == true ? 1 : 0;
                }
                int i6 = (s3 | s4) & ((~s3) | (~s4));
                iArr[i] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
                i++;
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr, 0, i));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    static {
        short sUU = (short) (ZK.UU() ^ 17601);
        int[] iArr = new int["\f04.\u00177-11".length()];
        Xr xr = new Xr("\f04.\u00177-11");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (sUU ^ i));
            i++;
        }
        LOG_TAG = new String(iArr, 0, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    public FileUtils() {
        String[] strArr = new String[2];
        int iUU = qd.UU();
        strArr[0] = LK.qU("Gc-J )wPQU6@\u0015.\u0002\u0007g>\t\u0002\b[i?8#*o\u0010cac25\u0007\u0011om*7", (short) ((iUU | (-26961)) & ((~iUU) | (~(-26961)))), (short) (qd.UU() ^ (-12564)));
        int iUU2 = C0478xe.UU();
        short s = (short) (((~(-15928)) & iUU2) | ((~iUU2) & (-15928)));
        short sUU = (short) (C0478xe.UU() ^ (-29235));
        int[] iArr = new int["!/&53.*t8.<85@A8??\u007f*&\u001e*\u001c7\u001e2/!/, ,@5737'.-".length()];
        Xr xr = new Xr("!/&53.*t8.<85@A8??\u007f*&\u001e*\u001c7\u001e2/!/, ,@5737'.-");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2))) - sUU);
            s2 = (s2 & 1) + (s2 | 1);
        }
        strArr[1] = new String(iArr, 0, s2);
        this.permissions = strArr;
    }

    private Filesystem filesystemForName(String str) {
        Iterator<Filesystem> it2 = this.filesystems.iterator();
        while (it2.hasNext()) {
            Filesystem next = it2.next();
            if (next != null && next.name != null && next.name.equals(str)) {
                return next;
            }
        }
        return null;
    }

    private Filesystem filesystemForURL(LocalFilesystemURL localFilesystemURL) {
        if (localFilesystemURL == null) {
            return null;
        }
        return filesystemForName(localFilesystemURL.fsName);
    }

    @Deprecated
    public static JSONObject getEntry(File file) throws JSONException {
        if (getFilePlugin() != null) {
            return getFilePlugin().getEntryForFile(file);
        }
        return null;
    }

    private JSONObject getFile(String str, String str2, JSONObject jSONObject, boolean z) throws JSONException, FileExistsException, EncodingException, IOException, TypeMismatchException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                return filesystemFilesystemForURL.getFileForLocalURL(localFilesystemURL, str2, jSONObject, z);
            }
            short sUU = (short) (C0478xe.UU() ^ (-9018));
            int[] iArr = new int["l\r<\u0005\t\r\rx\u0003\u0002yw2yq}ryq}})nvx%xkkt TPI".length()];
            Xr xr = new Xr("l\r<\u0005\t\r\rx\u0003\u0002yw2yq}ryq}})nvx%xkkt TPI");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = sUU + sUU + sUU;
                int i3 = i;
                while (i3 != 0) {
                    int i4 = i2 ^ i3;
                    i3 = (i2 & i3) << 1;
                    i2 = i4;
                }
                iArr[i] = abstractC0283bUUU.kj(i2 + iBj);
                i = (i & 1) + (i | 1);
            }
            throw new MalformedURLException(new String(iArr, 0, i));
        } catch (IllegalArgumentException e) {
            int iUU = C0478xe.UU();
            short s = (short) ((iUU | (-4324)) & ((~iUU) | (~(-4324))));
            int[] iArr2 = new int["whn\u0001\b9\u0015\u00042v8\u001d'_bL\n\u001ah\u001a]+\u0019G?8\u0015".length()];
            Xr xr2 = new Xr("whn\u0001\b9\u0015\u00042v8\u001d'_bL\n\u001ah\u001a]+\u0019G?8\u0015");
            int i5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s2 = C0495yd.UU[i5 % C0495yd.UU.length];
                int i6 = s + s + i5;
                iArr2[i5] = abstractC0283bUUU2.kj((((~i6) & s2) | ((~s2) & i6)) + iBj2);
                i5++;
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr2, 0, i5));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    private JSONObject getFileMetadata(String str) throws JSONException, MalformedURLException, FileNotFoundException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                return filesystemFilesystemForURL.getFileMetadataForLocalURL(localFilesystemURL);
            }
            int iUU = qd.UU();
            short s = (short) ((iUU | (-13811)) & ((~iUU) | (~(-13811))));
            short sUU = (short) (qd.UU() ^ (-23836));
            int[] iArr = new int["jr\u000fGQyC\u0015QAxIMim:w\u0002cS:.F\u0015-Dh<?;\u0012xB`".length()];
            Xr xr = new Xr("jr\u000fGQyC\u0015QAxIMim:w\u0002cS:.F\u0015-Dh<?;\u0012xB`");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                int i = s2 * sUU;
                int i2 = (i & s) + (i | s);
                iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i2) & s3) | ((~s3) & i2)));
                int i3 = 1;
                while (i3 != 0) {
                    int i4 = s2 ^ i3;
                    i3 = (s2 & i3) << 1;
                    s2 = i4 == true ? 1 : 0;
                }
            }
            throw new MalformedURLException(new String(iArr, 0, s2));
        } catch (IllegalArgumentException e) {
            int iUU2 = C0478xe.UU();
            MalformedURLException malformedURLException = new MalformedURLException(C0470xS.UU("\u0014.3'&3,40B..j26:4CJEG9Bu,*%", (short) (((~(-6042)) & iUU2) | ((~iUU2) & (-6042)))));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    public static FileUtils getFilePlugin() {
        return filePlugin;
    }

    private JSONObject getParent(String str) throws JSONException, IOException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                Uri uriBuild = localFilesystemURL.uri;
                String parent = new File(localFilesystemURL.uri.getPath()).getParent();
                int iUU = C0478xe.UU();
                if (!ServiceConnectionC0361kT.XU("\u0004", (short) ((iUU | (-14856)) & ((~iUU) | (~(-14856)))), (short) (C0478xe.UU() ^ (-30441))).equals(parent)) {
                    uriBuild = localFilesystemURL.uri.buildUpon().path(parent + IOUtils.DIR_SEPARATOR_UNIX).build();
                }
                return filesystemFilesystemForURL.getEntryForLocalURL(LocalFilesystemURL.parse(uriBuild));
            }
            int iUU2 = C0333iU.UU();
            short s = (short) ((iUU2 | 9542) & ((~iUU2) | (~9542)));
            short sUU = (short) (C0333iU.UU() ^ 9867);
            int[] iArr = new int["~\u001bZ|\t>=\u000e%\u0019=?\u001ar\u0014\u0018|\u007fu.+A\u0018x\u00041c[\b\u0017.f\u0003|".length()];
            Xr xr = new Xr("~\u001bZ|\t>=\u000e%\u0019=?\u001ar\u0014\u0018|\u007fu.+A\u0018x\u00041c[\b\u0017.f\u0003|");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = i * sUU;
                int i3 = (i2 | s) & ((~i2) | (~s));
                while (iBj != 0) {
                    int i4 = i3 ^ iBj;
                    iBj = (i3 & iBj) << 1;
                    i3 = i4;
                }
                iArr[i] = abstractC0283bUUU.kj(i3);
                i++;
            }
            throw new MalformedURLException(new String(iArr, 0, i));
        } catch (IllegalArgumentException e) {
            MalformedURLException malformedURLException = new MalformedURLException(C0520zr.VU("b-!z\u000fe\b\u0015lTC\u001e&dmM\rOzJ\t7_\u0018v\u001e3", (short) (KK.UU() ^ (-13241))));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    private void getReadPermission(String str, int i, CallbackContext callbackContext) {
        int iCreateRequest = this.pendingRequests.createRequest(str, i, callbackContext);
        int iUU = qd.UU();
        short s = (short) ((iUU | (-19673)) & ((~iUU) | (~(-19673))));
        int[] iArr = new int[",8-:6/)q3'3-(10%*(f\n{vx\u0013w\n\u0005t\u0001{mw\n||vxfkh".length()];
        Xr xr = new Xr(",8-:6/)q3'3-(10%*(f\n{vx\u0013w\n\u0005t\u0001{mw\n||vxfkh");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s2;
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[s2] = abstractC0283bUUU.kj(i2);
            s2 = (s2 & 1) + (s2 | 1);
        }
        PermissionHelper.requestPermission(this, iCreateRequest, new String(iArr, 0, s2));
    }

    private void getWritePermission(String str, int i, CallbackContext callbackContext) {
        int iCreateRequest = this.pendingRequests.createRequest(str, i, callbackContext);
        int iUU = Xe.UU();
        PermissionHelper.requestPermission(this, iCreateRequest, C0317gZ.KU("\u0013\u001f\u0014!\u001d\u0016\u0010X\u001a\u000e\u001a\u0014\u000f\u0018\u0017\f\u0011\u000fMuoeo_x]ojZfaS]obb\\^LQN", (short) ((iUU | (-32591)) & ((~iUU) | (~(-32591))))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    private boolean hasReadPermission() {
        int iUU = KK.UU();
        short s = (short) ((iUU | (-1118)) & ((~iUU) | (~(-1118))));
        int[] iArr = new int["bngtlec,ym}wnwzo`^!D2-3M>PO?GB8B@371/\u001d&#".length()];
        Xr xr = new Xr("bngtlec,ym}wnwzo`^!D2-3M>PO?GB8B@371/\u001d&#");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj((s ^ s2) + abstractC0283bUUU.bj(iHm));
            s2 = (s2 & 1) + (s2 | 1);
        }
        return PermissionHelper.hasPermission(this, new String(iArr, 0, s2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    private boolean hasWritePermission() {
        short sUU = (short) (ZK.UU() ^ 19559);
        short sUU2 = (short) (ZK.UU() ^ 16862);
        int[] iArr = new int["\u0014 \u0015\"\u001e\u0017\u0011Y\u001b\u000f\u001b\u0015\u0010\u0019\u0018\r\u0012\u0010Nvpfp`y^pk[gbT^pcc]_MRO".length()];
        Xr xr = new Xr("\u0014 \u0015\"\u001e\u0017\u0011Y\u001b\u000f\u001b\u0015\u0010\u0019\u0018\r\u0012\u0010Nvpfp`y^pk[gbT^pcc]_MRO");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (sUU & s) + (sUU | s);
            iArr[s] = abstractC0283bUUU.kj(((i & iBj) + (i | iBj)) - sUU2);
            s = (s & 1) + (s | 1);
        }
        return PermissionHelper.hasPermission(this, new String(iArr, 0, s));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [int] */
    public boolean needPermission(String str, int i) throws JSONException {
        JSONObject jSONObjectRequestAllPaths = requestAllPaths();
        ArrayList arrayList = new ArrayList();
        int iUU = C0478xe.UU();
        arrayList.add(jSONObjectRequestAllPaths.getString(C0470xS.kU("HXYVTONbX__6\\fZYkgks", (short) (((~(-5312)) & iUU) | ((~iUU) & (-5312))))));
        int iUU2 = GZ.UU();
        short s = (short) (((~14306) & iUU2) | ((~iUU2) & 14306));
        int iUU3 = GZ.UU();
        arrayList.add(jSONObjectRequestAllPaths.getString(C0388nq.GU("hvuplebthmkOoikY^[9]eWTd^`f", s, (short) (((~24418) & iUU3) | ((~iUU3) & 24418)))));
        int iUU4 = KK.UU();
        short s2 = (short) ((iUU4 | (-20141)) & ((~iUU4) | (~(-20141))));
        int[] iArr = new int[")=:,:7+7\r=>;943G=DD*LHL<CB\"HRFEWSW_".length()];
        Xr xr = new Xr(")=:,:7+7\r=>;943G=DD*LHL<CB\"HRFEWSW_");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s2;
            int i3 = s2;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
            iArr[i2] = abstractC0283bUUU.kj(iBj - ((s3 & i2) + (s3 | i2)));
            i2++;
        }
        String str2 = new String(iArr, 0, i2);
        if (jSONObjectRequestAllPaths.has(str2)) {
            arrayList.add(jSONObjectRequestAllPaths.getString(str2));
        }
        if (i == 4) {
            int iUU5 = qd.UU();
            short s4 = (short) (((~(-29593)) & iUU5) | ((~iUU5) & (-29593)));
            int iUU6 = qd.UU();
            short s5 = (short) ((iUU6 | (-13249)) & ((~iUU6) | (~(-13249))));
            int[] iArr2 = new int["\\Wi,S]\u000eWL\tc:Yh*d!\u0016R[tA\t<0\u000f4'O\u00149u:b\r#74L{".length()];
            Xr xr2 = new Xr("\\Wi,S]\u000eWL\tc:Yh*d!\u0016R[tA\t<0\u000f4'O\u00149u:b\r#74L{");
            short s6 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                int i5 = s4 + s4 + (s6 * s5);
                iArr2[s6] = abstractC0283bUUU2.kj(((s7 | i5) & ((~s7) | (~i5))) + iBj2);
                int i6 = 1;
                while (i6 != 0) {
                    int i7 = s6 ^ i6;
                    i6 = (s6 & i6) << 1;
                    s6 = i7 == true ? 1 : 0;
                }
            }
            if (PermissionHelper.hasPermission(this, new String(iArr2, 0, s6))) {
                return false;
            }
        }
        if (i == 3) {
            int iUU7 = ZK.UU();
            short s8 = (short) (((~24261) & iUU7) | ((~iUU7) & 24261));
            int[] iArr3 = new int["7E<KID@\u000b>4B>;FG>UU\u0016@<4@2=$85'52&\u0002\u0016\u000b\r\t\r|\u0004r".length()];
            Xr xr3 = new Xr("7E<KID@\u000b>4B>;FG>UU\u0016@<4@2=$85'52&\u0002\u0016\u000b\r\t\r|\u0004r");
            short s9 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[s9] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s8 | s9) & ((~s8) | (~s9))));
                s9 = (s9 & 1) + (s9 | 1);
            }
            if (PermissionHelper.hasPermission(this, new String(iArr3, 0, s9))) {
                return false;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (str.startsWith((String) it2.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    private JSONArray readEntries(String str) throws JSONException, MalformedURLException, FileNotFoundException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                LocalFilesystemURL[] localFilesystemURLArrListChildren = filesystemFilesystemForURL.listChildren(localFilesystemURL);
                JSONArray jSONArray = new JSONArray();
                if (localFilesystemURLArrListChildren != null) {
                    int length = localFilesystemURLArrListChildren.length;
                    int i = 0;
                    while (i < length) {
                        jSONArray.put(filesystemFilesystemForURL.makeEntryForURL(localFilesystemURLArrListChildren[i]));
                        int i2 = 1;
                        while (i2 != 0) {
                            int i3 = i ^ i2;
                            i2 = (i & i2) << 1;
                            i = i3;
                        }
                    }
                }
                return jSONArray;
            }
            int iUU = C0333iU.UU();
            short s = (short) (((~1814) & iUU) | ((~iUU) & 1814));
            int iUU2 = C0333iU.UU();
            short s2 = (short) ((iUU2 | 11524) & ((~iUU2) | (~11524)));
            int[] iArr = new int["+VTm\u0001U$\u001fyGP\u0019$zA\u001e\"y@[,&xO\"\u001d\u007fC\u0012,&+6y".length()];
            Xr xr = new Xr("+VTm\u0001U$\u001fyGP\u0019$zA\u001e\"y@[,&xO\"\u001d\u007fC\u0012,&+6y");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i4 = s3 * s2;
                iArr[s3] = abstractC0283bUUU.kj(iBj - (((~s) & i4) | ((~i4) & s)));
                s3 = (s3 & 1) + (s3 | 1);
            }
            throw new MalformedURLException(new String(iArr, 0, s3));
        } catch (IllegalArgumentException e) {
            short sUU = (short) (KK.UU() ^ (-28509));
            short sUU2 = (short) (KK.UU() ^ (-12608));
            int[] iArr2 = new int["\n$)\u001d\u001c)\"*&8$$`(,0*9@;=/8k\" \u001b".length()];
            Xr xr2 = new Xr("\n$)\u001d\u001c)\"*&8$$`(,0*9@;=/8k\" \u001b");
            int i5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = sUU;
                int i6 = i5;
                while (i6 != 0) {
                    int i7 = s4 ^ i6;
                    i6 = (s4 & i6) << 1;
                    s4 = i7 == true ? 1 : 0;
                }
                iArr2[i5] = abstractC0283bUUU2.kj((iBj2 - s4) - sUU2);
                i5 = (i5 & 1) + (i5 | 1);
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr2, 0, i5));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    private boolean remove(String str) throws InvalidModificationException, MalformedURLException, NoModificationAllowedException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            if (!"".equals(localFilesystemURL.path)) {
                int iUU = qd.UU();
                short s = (short) (((~(-12866)) & iUU) | ((~iUU) & (-12866)));
                int[] iArr = new int["w".length()];
                Xr xr = new Xr("w");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = (s & s) + (s | s);
                    int i3 = s;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                    int i5 = i2 + i;
                    iArr[i] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                    i = (i & 1) + (i | 1);
                }
                if (!new String(iArr, 0, i).equals(localFilesystemURL.path)) {
                    Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
                    if (filesystemFilesystemForURL != null) {
                        return filesystemFilesystemForURL.removeFileAtLocalURL(localFilesystemURL);
                    }
                    int iUU2 = Xe.UU();
                    short s2 = (short) ((iUU2 | (-29533)) & ((~iUU2) | (~(-29533))));
                    int[] iArr2 = new int[",~\u001dNS\u001eK?\"e`9@~\fr\u0016$T*b6^kVg\u001a?.e>\u000f$C".length()];
                    Xr xr2 = new Xr(",~\u001dNS\u001eK?\"e`9@~\fr\u0016$T*b6^kVg\u001a?.e>\u000f$C");
                    int i6 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s3 = C0495yd.UU[i6 % C0495yd.UU.length];
                        int i7 = s2 + s2;
                        int i8 = i6;
                        while (i8 != 0) {
                            int i9 = i7 ^ i8;
                            i8 = (i7 & i8) << 1;
                            i7 = i9;
                        }
                        iArr2[i6] = abstractC0283bUUU2.kj((((~i7) & s3) | ((~s3) & i7)) + iBj2);
                        int i10 = 1;
                        while (i10 != 0) {
                            int i11 = i6 ^ i10;
                            i10 = (i6 & i10) << 1;
                            i6 = i11;
                        }
                    }
                    throw new MalformedURLException(new String(iArr2, 0, i6));
                }
            }
            int iUU3 = Bf.UU();
            throw new NoModificationAllowedException(LX.pU("{\u00019\u0013\n6K\bP\tkJzW\u0017biz9b}.3vRT\\\u001fX\u001cS\u001aM\u001d.", (short) (((~(-11964)) & iUU3) | ((~iUU3) & (-11964))), (short) (Bf.UU() ^ (-9645))));
        } catch (IllegalArgumentException e) {
            int iUU4 = ZK.UU();
            short s4 = (short) (((~25015) & iUU4) | ((~iUU4) & 25015));
            int[] iArr3 = new int["\u0004\u001e#\u0017\u0016#\u001c$ 2\u001e\u001eZ\"&*$3:57)2e\u001c\u001a\u0015".length()];
            Xr xr3 = new Xr("\u0004\u001e#\u0017\u0016#\u001c$ 2\u001e\u001eZ\"&*$3:57)2e\u001c\u001a\u0015");
            int i12 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                iArr3[i12] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((s4 & i12) + (s4 | i12)));
                i12++;
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr3, 0, i12));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    private boolean removeRecursively(String str) throws MalformedURLException, FileExistsException, NoModificationAllowedException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            if (!"".equals(localFilesystemURL.path)) {
                int iUU = GZ.UU();
                short s = (short) ((iUU | 32759) & ((~iUU) | (~32759)));
                short sUU = (short) (GZ.UU() ^ 27177);
                int[] iArr = new int["s".length()];
                Xr xr = new Xr("s");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm) - (s + i);
                    iArr[i] = abstractC0283bUUU.kj((iBj & sUU) + (iBj | sUU));
                    i++;
                }
                if (!new String(iArr, 0, i).equals(localFilesystemURL.path)) {
                    Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
                    if (filesystemFilesystemForURL != null) {
                        return filesystemFilesystemForURL.recursiveRemoveFileAtLocalURL(localFilesystemURL);
                    }
                    short sUU2 = (short) (C0333iU.UU() ^ 13540);
                    int iUU2 = C0333iU.UU();
                    short s2 = (short) ((iUU2 | 3380) & ((~iUU2) | (~3380)));
                    int[] iArr2 = new int["@+x\u007f2t\u0013Iq/E\u0012jl\u0013]p6\\'A;\u001fe\u0006\u0001n N\u0016_R|0".length()];
                    Xr xr2 = new Xr("@+x\u007f2t\u0013Iq/E\u0012jl\u0013]p6\\'A;\u001fe\u0006\u0001n N\u0016_R|0");
                    short s3 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i2 = s3 * s2;
                        iArr2[s3] = abstractC0283bUUU2.kj((((~sUU2) & i2) | ((~i2) & sUU2)) + iBj2);
                        int i3 = 1;
                        while (i3 != 0) {
                            int i4 = s3 ^ i3;
                            i3 = (s3 & i3) << 1;
                            s3 = i4 == true ? 1 : 0;
                        }
                    }
                    throw new MalformedURLException(new String(iArr2, 0, s3));
                }
            }
            throw new NoModificationAllowedException(C0520zr.VU("B#9\t2{jp\u0018T\u0015:\u0017\b\u0015)'s=o\u0014 \t\u000by\u000f3kd'\u0007}N97", (short) (GZ.UU() ^ 21543)));
        } catch (IllegalArgumentException e) {
            int iUU3 = GZ.UU();
            MalformedURLException malformedURLException = new MalformedURLException(ServiceConnectionC0361kT.gU("\u001f7:,)4+1+;%#]#%'\u001f,1**\u001a!R\u0007\u0003{", (short) ((iUU3 | 15629) & ((~iUU3) | (~15629)))));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    private JSONArray requestAllFileSystems() throws JSONException, IOException {
        JSONArray jSONArray = new JSONArray();
        Iterator<Filesystem> it2 = this.filesystems.iterator();
        while (it2.hasNext()) {
            jSONArray.put(it2.next().getRootEntry());
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v65, types: [int] */
    public JSONObject requestAllPaths() throws JSONException {
        AppCompatActivity activity = this.f221cordova.getActivity();
        JSONObject jSONObject = new JSONObject();
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-19053)) & ((~iUU) | (~(-19053))));
        int[] iArr = new int["hvuplebthmk@dl^[kegm".length()];
        Xr xr = new Xr("hvuplebthmk@dl^[kegm");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s + i;
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[i] = abstractC0283bUUU.kj(i2);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        jSONObject.put(new String(iArr, 0, i), C0300eb.QU("\\^`X, \u001f\u001e_k`mib\\VGXWHV\u0010", (short) (KK.UU() ^ (-23712))));
        String dirUrl = toDirUrl(activity.getFilesDir().getParentFile());
        int iUU2 = C0478xe.UU();
        short s2 = (short) (((~(-6327)) & iUU2) | ((~iUU2) & (-6327)));
        int iUU3 = C0478xe.UU();
        short s3 = (short) ((iUU3 | (-20446)) & ((~iUU3) | (~(-20446))));
        int[] iArr2 = new int["drqlha^pdigKkegUZW5YaSP`Z\\b".length()];
        Xr xr2 = new Xr("drqlha^pdigKkegUZW5YaSP`Z\\b");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i6 = (s2 & s4) + (s2 | s4);
            while (iBj2 != 0) {
                int i7 = i6 ^ iBj2;
                iBj2 = (i6 & iBj2) << 1;
                i6 = i7;
            }
            iArr2[s4] = abstractC0283bUUU2.kj(i6 - s3);
            int i8 = 1;
            while (i8 != 0) {
                int i9 = s4 ^ i8;
                i8 = (s4 & i8) << 1;
                s4 = i9 == true ? 1 : 0;
            }
        }
        jSONObject.put(new String(iArr2, 0, s4), dirUrl);
        String dirUrl2 = toDirUrl(activity.getFilesDir());
        int iUU4 = C0333iU.UU();
        short s5 = (short) (((~622) & iUU4) | ((~iUU4) & 622));
        int[] iArr3 = new int[".,@.\u00128B65GCGO".length()];
        Xr xr3 = new Xr(".,@.\u00128B65GCGO");
        int i10 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int i11 = (s5 & s5) + (s5 | s5);
            int i12 = (i11 & s5) + (i11 | s5);
            iArr3[i10] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((i12 & i10) + (i12 | i10)));
            i10++;
        }
        jSONObject.put(new String(iArr3, 0, i10), dirUrl2);
        String dirUrl3 = toDirUrl(activity.getCacheDir());
        short sUU = (short) (KK.UU() ^ (-20024));
        short sUU2 = (short) (KK.UU() ^ (-15270));
        int[] iArr4 = new int["\u001c\u0019\u001a\u001e\u001aw\u001c$\u0016\u0013#\u001d\u001f%".length()];
        Xr xr4 = new Xr("\u001c\u0019\u001a\u001e\u001aw\u001c$\u0016\u0013#\u001d\u001f%");
        short s6 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[s6] = abstractC0283bUUU4.kj(sUU + s6 + abstractC0283bUUU4.bj(iHm4) + sUU2);
            int i13 = 1;
            while (i13 != 0) {
                int i14 = s6 ^ i13;
                i13 = (s6 & i13) << 1;
                s6 = i14 == true ? 1 : 0;
            }
        }
        jSONObject.put(new String(iArr4, 0, s6), dirUrl3);
        String externalStorageState = Environment.getExternalStorageState();
        int iUU5 = GZ.UU();
        if (externalStorageState.equals(C0470xS.bU("%(/)0\"\"", (short) ((iUU5 | 5584) & ((~iUU5) | (~5584)))))) {
            int iUU6 = Bf.UU();
            try {
                jSONObject.put(XW.jU("4o\u001e<}dgw5Y9l\u0010\u00012aet!$$1Hv%DI'\u0012y9\b(w\u0005", (short) (((~(-30595)) & iUU6) | ((~iUU6) & (-30595))), (short) (Bf.UU() ^ (-15814))), toDirUrl(activity.getExternalFilesDir(null).getParentFile()));
                int iUU7 = GZ.UU();
                short s7 = (short) ((iUU7 | 22660) & ((~iUU7) | (~22660)));
                int[] iArr5 = new int["ZlgWc^PZ1M_K-QYKhxrtz".length()];
                Xr xr5 = new Xr("ZlgWc^PZ1M_K-QYKhxrtz");
                int i15 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    iArr5[i15] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (s7 ^ i15));
                    i15++;
                }
                jSONObject.put(new String(iArr5, 0, i15), toDirUrl(activity.getExternalFilesDir(null)));
                int iUU8 = ZK.UU();
                short s8 = (short) (((~3486) & iUU8) | ((~iUU8) & 3486));
                int iUU9 = ZK.UU();
                short s9 = (short) ((iUU9 | 29499) & ((~iUU9) | (~29499)));
                int[] iArr6 = new int["c\u001d=Jy2)rM(Lm\u000f$M\u0013\bBw\u00118{".length()];
                Xr xr6 = new Xr("c\u001d=Jy2)rM(Lm\u000f$M\u0013\bBw\u00118{");
                short s10 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj3 = abstractC0283bUUU6.bj(iHm6);
                    int i16 = s10 * s9;
                    iArr6[s10] = abstractC0283bUUU6.kj(iBj3 - (((~s8) & i16) | ((~i16) & s8)));
                    int i17 = 1;
                    while (i17 != 0) {
                        int i18 = s10 ^ i17;
                        i17 = (s10 & i17) << 1;
                        s10 = i18 == true ? 1 : 0;
                    }
                }
                jSONObject.put(new String(iArr6, 0, s10), toDirUrl(activity.getExternalCacheDir()));
                int iUU10 = Bf.UU();
                short s11 = (short) ((iUU10 | (-25916)) & ((~iUU10) | (~(-25916))));
                int iUU11 = Bf.UU();
                short s12 = (short) (((~(-22658)) & iUU11) | ((~iUU11) & (-22658)));
                int[] iArr7 = new int[" 41#1.\".\u001534:\u000b1;/.@<@H".length()];
                Xr xr7 = new Xr(" 41#1.\".\u001534:\u000b1;/.@<@H");
                int i19 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    iArr7[i19] = abstractC0283bUUU7.kj((abstractC0283bUUU7.bj(iHm7) - ((s11 & i19) + (s11 | i19))) - s12);
                    i19++;
                }
                jSONObject.put(new String(iArr7, 0, i19), toDirUrl(Environment.getExternalStorageDirectory()));
            } catch (NullPointerException unused) {
                int iUU12 = C0333iU.UU();
                short s13 = (short) (((~31459) & iUU12) | ((~iUU12) & 31459));
                int[] iArr8 = new int["GikcRpdfl".length()];
                Xr xr8 = new Xr("GikcRpdfl");
                int i20 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int iBj4 = abstractC0283bUUU8.bj(iHm8);
                    int i21 = (s13 & s13) + (s13 | s13) + s13;
                    int i22 = (i21 & i20) + (i21 | i20);
                    iArr8[i20] = abstractC0283bUUU8.kj((i22 & iBj4) + (i22 | iBj4));
                    i20 = (i20 & 1) + (i20 | 1);
                }
                String str = new String(iArr8, 0, i20);
                int iUU13 = ZK.UU();
                short s14 = (short) ((iUU13 | 23991) & ((~iUU13) | (~23991)));
                int[] iArr9 = new int["I;<X:X\u00037iI\r-\u0018\u0010\u0002\\U$p\nN\u00155\u00029$vNh+hE!|\u0002\u0019tV<CJ0\t_/\u0017ej\u0018dI$r\u0011?PIn,<\"".length()];
                Xr xr9 = new Xr("I;<X:X\u00037iI\r-\u0018\u0010\u0002\\U$p\nN\u00155\u00029$vNh+hE!|\u0002\u0019tV<CJ0\t_/\u0017ej\u0018dI$r\u0011?PIn,<\"");
                short s15 = 0;
                while (xr9.zm()) {
                    int iHm9 = xr9.hm();
                    AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                    int iBj5 = abstractC0283bUUU9.bj(iHm9);
                    short s16 = C0495yd.UU[s15 % C0495yd.UU.length];
                    short s17 = s14;
                    int i23 = s14;
                    while (i23 != 0) {
                        int i24 = s17 ^ i23;
                        i23 = (s17 & i23) << 1;
                        s17 = i24 == true ? 1 : 0;
                    }
                    int i25 = (s17 & s15) + (s17 | s15);
                    iArr9[s15] = abstractC0283bUUU9.kj((((~i25) & s16) | ((~s16) & i25)) + iBj5);
                    s15 = (s15 & 1) + (s15 | 1);
                }
                LOG.d(str, new String(iArr9, 0, s15));
            }
        }
        return jSONObject;
    }

    private void requestFileSystem(int i, long j, CallbackContext callbackContext) throws JSONException {
        Filesystem filesystem;
        try {
            filesystem = this.filesystems.get(i);
        } catch (ArrayIndexOutOfBoundsException unused) {
            filesystem = null;
        }
        if (filesystem == null) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, NOT_FOUND_ERR));
            return;
        }
        if ((j > 0 ? filesystem.getFreeSpaceInBytes() : 0L) < j) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, QUOTA_EXCEEDED_ERR));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        int iUU = ZK.UU();
        short s = (short) ((iUU | 12231) & ((~iUU) | (~12231)));
        int iUU2 = ZK.UU();
        short s2 = (short) (((~18190) & iUU2) | ((~iUU2) & 18190));
        int[] iArr = new int["g%\u0011m".length()];
        Xr xr = new Xr("g%\u0011m");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[i2 % C0495yd.UU.length];
            int i3 = (i2 * s2) + s;
            iArr[i2] = abstractC0283bUUU.kj(iBj - (((~i3) & s3) | ((~s3) & i3)));
            i2++;
        }
        jSONObject.put(new String(iArr, 0, i2), filesystem.name);
        int iUU3 = C0333iU.UU();
        jSONObject.put(C0470xS.UU("\u001e\u001c\u001d#", (short) ((iUU3 | 6304) & ((~iUU3) | (~6304)))), filesystem.getRootEntry());
        callbackContext.success(jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    private JSONObject resolveLocalFileSystemURI(String str) throws JSONException, IOException {
        boolean z;
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-32215)) & ((~iUU) | (~(-32215))));
        short sUU = (short) (C0478xe.UU() ^ (-15425));
        int[] iArr = new int["Kej^]jckgyee\"imqkz\u0002|~py-ca\\".length()];
        Xr xr = new Xr("Kej^]jckgyee\"imqkz\u0002|~py-ca\\");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - ((s & s2) + (s | s2));
            iArr[s2] = abstractC0283bUUU.kj((iBj & sUU) + (iBj | sUU));
            int i = 1;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s2);
        if (str == null) {
            throw new MalformedURLException(str2);
        }
        Uri uri = Uri.parse(str);
        LocalFilesystemURL localUri = LocalFilesystemURL.parse(uri);
        if (localUri == null) {
            Iterator<Filesystem> it2 = this.filesystems.iterator();
            localUri = null;
            while (it2.hasNext()) {
                LocalFilesystemURL localUri2 = it2.next().toLocalUri(uri);
                if (localUri2 != null && (localUri == null || localUri2.uri.toString().length() < localUri.toString().length())) {
                    localUri = localUri2;
                }
            }
            z = true;
        } else {
            z = false;
        }
        try {
            Filesystem filesystemFilesystemForURL = filesystemForURL(localUri);
            if (filesystemFilesystemForURL != null) {
                if (!filesystemFilesystemForURL.exists(localUri)) {
                    throw new FileNotFoundException();
                }
                if (!z) {
                    localUri = filesystemFilesystemForURL.toLocalUri(filesystemFilesystemForURL.toNativeUri(localUri));
                }
                return filesystemFilesystemForURL.getEntryForLocalURL(localUri);
            }
            short sUU2 = (short) (Bf.UU() ^ (-25558));
            int iUU2 = Bf.UU();
            short s3 = (short) ((iUU2 | (-21723)) & ((~iUU2) | (~(-21723))));
            int[] iArr2 = new int["Zq\"c\u0019st\u001a\u0015l(\u001fN/&+Q1*1bf-l[\u0001uaT\u0017#P{m".length()];
            Xr xr2 = new Xr("Zq\"c\u0019st\u001a\u0015l(\u001fN/&+Q1*1bf-l[\u0001uaT\u0017#P{m");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i3 = s4 * s3;
                int i4 = (i3 | sUU2) & ((~i3) | (~sUU2));
                while (iBj2 != 0) {
                    int i5 = i4 ^ iBj2;
                    iBj2 = (i4 & iBj2) << 1;
                    i4 = i5;
                }
                iArr2[s4] = abstractC0283bUUU2.kj(i4);
                s4 = (s4 & 1) + (s4 | 1);
            }
            throw new MalformedURLException(new String(iArr2, 0, s4));
        } catch (IllegalArgumentException e) {
            MalformedURLException malformedURLException = new MalformedURLException(str2);
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    private void threadhelper(final FileOp fileOp, final String str, final CallbackContext callbackContext) {
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.file.FileUtils.25
            @Override // java.lang.Runnable
            public void run() {
                try {
                    fileOp.run(new JSONArray(str));
                } catch (Exception e) {
                    boolean z = e instanceof EncodingException;
                    if (z) {
                        callbackContext.error(FileUtils.ENCODING_ERR);
                        return;
                    }
                    if (e instanceof FileNotFoundException) {
                        callbackContext.error(FileUtils.NOT_FOUND_ERR);
                        return;
                    }
                    if (e instanceof FileExistsException) {
                        callbackContext.error(FileUtils.PATH_EXISTS_ERR);
                        return;
                    }
                    if (e instanceof NoModificationAllowedException) {
                        callbackContext.error(FileUtils.NO_MODIFICATION_ALLOWED_ERR);
                        return;
                    }
                    if (e instanceof InvalidModificationException) {
                        callbackContext.error(FileUtils.INVALID_MODIFICATION_ERR);
                        return;
                    }
                    if (e instanceof MalformedURLException) {
                        callbackContext.error(FileUtils.ENCODING_ERR);
                        return;
                    }
                    if (e instanceof IOException) {
                        callbackContext.error(FileUtils.INVALID_MODIFICATION_ERR);
                        return;
                    }
                    if (z) {
                        callbackContext.error(FileUtils.ENCODING_ERR);
                        return;
                    }
                    if (e instanceof TypeMismatchException) {
                        callbackContext.error(FileUtils.TYPE_MISMATCH_ERR);
                        return;
                    }
                    if (e instanceof JSONException) {
                        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.JSON_EXCEPTION));
                    } else if (e instanceof SecurityException) {
                        callbackContext.error(FileUtils.SECURITY_ERR);
                    } else {
                        e.printStackTrace();
                        callbackContext.error(FileUtils.UNKNOWN_ERR);
                    }
                }
            }
        });
    }

    private static String toDirUrl(File file) {
        return Uri.fromFile(file).toString() + IOUtils.DIR_SEPARATOR_UNIX;
    }

    private JSONObject transferTo(String str, String str2, String str3, boolean z) throws JSONException, InvalidModificationException, FileExistsException, EncodingException, NoModificationAllowedException, IOException {
        if (str == null || str2 == null) {
            throw new FileNotFoundException();
        }
        LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
        LocalFilesystemURL localFilesystemURL2 = LocalFilesystemURL.parse(str2);
        Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
        Filesystem filesystemFilesystemForURL2 = filesystemForURL(localFilesystemURL2);
        if (str3 != null) {
            int iUU = qd.UU();
            short s = (short) ((iUU | (-3736)) & ((~iUU) | (~(-3736))));
            int[] iArr = new int["-".length()];
            Xr xr = new Xr("-");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                int i = (s & s2) + (s | s2);
                iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i) & ((~s3) | (~i))));
                int i2 = 1;
                while (i2 != 0) {
                    int i3 = s2 ^ i2;
                    i2 = (s2 & i2) << 1;
                    s2 = i3 == true ? 1 : 0;
                }
            }
            if (str3.contains(new String(iArr, 0, s2))) {
                throw new EncodingException(ServiceConnectionC0361kT.gU("\u001202l246.g5'2)", (short) (Bf.UU() ^ (-15823))));
            }
        }
        return filesystemFilesystemForURL2.copyFileToURL(localFilesystemURL2, str3, filesystemFilesystemForURL, localFilesystemURL, z);
    }

    private long truncateFile(String str, long j) throws NoModificationAllowedException, IOException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                return filesystemFilesystemForURL.truncateFileAtURL(localFilesystemURL, j);
            }
            short sUU = (short) (qd.UU() ^ (-32416));
            int[] iArr = new int["\u00177f/377#-,$\"\\$\u001c(\u001d$\u001c((S\u0019!#O#\u0016\u0016\u001fJ~zs".length()];
            Xr xr = new Xr("\u00177f/377#-,$\"\\$\u001c(\u001d$\u001c((S\u0019!#O#\u0016\u0016\u001fJ~zs");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = (sUU & sUU) + (sUU | sUU) + i;
                while (iBj != 0) {
                    int i3 = i2 ^ iBj;
                    iBj = (i2 & iBj) << 1;
                    i2 = i3;
                }
                iArr[i] = abstractC0283bUUU.kj(i2);
                i++;
            }
            throw new MalformedURLException(new String(iArr, 0, i));
        } catch (IllegalArgumentException e) {
            int iUU = ZK.UU();
            short s = (short) (((~8647) & iUU) | ((~iUU) & 8647));
            int[] iArr2 = new int["Xpwibmhnt\u0005rp'lrtXengcS^\u0010PLI".length()];
            Xr xr2 = new Xr("Xpwibmhnt\u0005rp'lrtXengcS^\u0010PLI");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i5 = ((~i4) & s) | ((~s) & i4);
                iArr2[i4] = abstractC0283bUUU2.kj((i5 & iBj2) + (i5 | iBj2));
                i4++;
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr2, 0, i4));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v181, types: [int] */
    /* JADX WARN: Type inference failed for: r0v219, types: [int] */
    /* JADX WARN: Type inference failed for: r0v244, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, final String str2, final CallbackContext callbackContext) {
        if (!this.configured) {
            PluginResult.Status status = PluginResult.Status.ERROR;
            short sUU = (short) (qd.UU() ^ (-32426));
            int iUU = qd.UU();
            short s = (short) (((~(-12970)) & iUU) | ((~iUU) & (-12970)));
            int[] iArr = new int["-OQI\u0003RMUFGK{DMxFFJt7B@796C?1/wh\u00183+&7(a4%$]1$ Y\u000b|wy\u0002x`\u001f\u0015O\u0015\u0017\u0019\u0011J\u0010\u0018\u001aF\n\n\u0018\u0004\u000b\r\u0013>\r\u000b;\u0003\t\u00107\u000b\u00054\t\u0003uq\u0004s-ozxoqn4}qo".length()];
            Xr xr = new Xr("-OQI\u0003RMUFGK{DMxFFJt7B@796C?1/wh\u00183+&7(a4%$]1$ Y\u000b|wy\u0002x`\u001f\u0015O\u0015\u0017\u0019\u0011J\u0010\u0018\u001aF\n\n\u0018\u0004\u000b\r\u0013>\r\u000b;\u0003\t\u00107\u000b\u00054\t\u0003uq\u0004s-ozxoqn4}qo");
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
                iArr[i] = abstractC0283bUUU.kj((s2 + iBj) - s);
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = i ^ i4;
                    i4 = (i & i4) << 1;
                    i = i5;
                }
            }
            callbackContext.sendPluginResult(new PluginResult(status, new String(iArr, 0, i)));
            return true;
        }
        int iUU2 = qd.UU();
        short s3 = (short) ((iUU2 | (-6678)) & ((~iUU2) | (~(-6678))));
        int[] iArr2 = new int["\u0019\u000b\u001a\u001c{\u000b!\u0011x\u001d\u0012\u0011%\u001b\"\"y. +--".length()];
        Xr xr2 = new Xr("\u0019\u000b\u001a\u001c{\u000b!\u0011x\u001d\u0012\u0011%\u001b\"\"y. +--");
        int i6 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i7 = s3 + s3;
            int i8 = (i7 & s3) + (i7 | s3);
            iArr2[i6] = abstractC0283bUUU2.kj(iBj2 - ((i8 & i6) + (i8 | i6)));
            i6++;
        }
        if (str.equals(new String(iArr2, 0, i6))) {
            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.1
                @Override // org.apache.cordova.file.FileUtils.FileOp
                public void run(JSONArray jSONArray) {
                    callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, DirectoryManager.testSaveLocationExists()));
                }
            }, str2, callbackContext);
        } else {
            int iUU3 = qd.UU();
            short s4 = (short) (((~(-17104)) & iUU3) | ((~iUU3) & (-17104)));
            short sUU2 = (short) (qd.UU() ^ (-1302));
            int[] iArr3 = new int["qn|MxjiGktkRn^_`".length()];
            Xr xr3 = new Xr("qn|MxjiGktkRn^_`");
            short s5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = s4 + s5 + abstractC0283bUUU3.bj(iHm3);
                iArr3[s5] = abstractC0283bUUU3.kj((iBj3 & sUU2) + (iBj3 | sUU2));
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = s5 ^ i9;
                    i9 = (s5 & i9) << 1;
                    s5 = i10 == true ? 1 : 0;
                }
            }
            if (str.equals(new String(iArr3, 0, s5))) {
                threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.2
                    @Override // org.apache.cordova.file.FileUtils.FileOp
                    public void run(JSONArray jSONArray) {
                        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, DirectoryManager.getFreeExternalStorageSpace()));
                    }
                }, str2, callbackContext);
            } else {
                int iUU4 = ZK.UU();
                if (str.equals(C0470xS.bU("l^moBfjdEykvxx", (short) ((iUU4 | 20647) & ((~iUU4) | (~20647)))))) {
                    threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.3
                        @Override // org.apache.cordova.file.FileUtils.FileOp
                        public void run(JSONArray jSONArray) throws JSONException {
                            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, DirectoryManager.testFileExists(jSONArray.getString(0))));
                        }
                    }, str2, callbackContext);
                } else {
                    int iUU5 = C0478xe.UU();
                    short s6 = (short) ((iUU5 | (-18877)) & ((~iUU5) | (~(-18877))));
                    int iUU6 = C0478xe.UU();
                    short s7 = (short) ((iUU6 | (-20813)) & ((~iUU6) | (~(-20813))));
                    int[] iArr4 = new int["(bo\u0016_L\u0005\u0017f0B OF\u000b? v\u0010".length()];
                    Xr xr4 = new Xr("(bo\u0016_L\u0005\u0017f0B OF\u000b? v\u0010");
                    short s8 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj4 = abstractC0283bUUU4.bj(iHm4);
                        short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                        int i11 = (s6 & s6) + (s6 | s6) + (s8 * s7);
                        int i12 = (s9 | i11) & ((~s9) | (~i11));
                        iArr4[s8] = abstractC0283bUUU4.kj((i12 & iBj4) + (i12 | iBj4));
                        int i13 = 1;
                        while (i13 != 0) {
                            int i14 = s8 ^ i13;
                            i13 = (s8 & i13) << 1;
                            s8 = i14 == true ? 1 : 0;
                        }
                    }
                    if (str.equals(new String(iArr4, 0, s8))) {
                        threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.4
                            @Override // org.apache.cordova.file.FileUtils.FileOp
                            public void run(JSONArray jSONArray) throws JSONException {
                                callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, DirectoryManager.testFileExists(jSONArray.getString(0))));
                            }
                        }, str2, callbackContext);
                    } else {
                        int iUU7 = C0333iU.UU();
                        short s10 = (short) (((~7541) & iUU7) | ((~iUU7) & 7541));
                        int[] iArr5 = new int["aSRT4eIY_Z".length()];
                        Xr xr5 = new Xr("aSRT4eIY_Z");
                        int i15 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            iArr5[i15] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (((~i15) & s10) | ((~s10) & i15)));
                            i15++;
                        }
                        if (str.equals(new String(iArr5, 0, i15))) {
                            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.5
                                @Override // org.apache.cordova.file.FileUtils.FileOp
                                public void run(JSONArray jSONArray) throws JSONException, IOException {
                                    String string = jSONArray.getString(1);
                                    int i16 = jSONArray.getInt(2);
                                    int i17 = jSONArray.getInt(3);
                                    FileUtils.this.readFileAs(jSONArray.getString(0), i16, i17, callbackContext, string, 1);
                                }
                            }, str2, callbackContext);
                        } else {
                            int iUU8 = KK.UU();
                            if (str.equals(LK.qU("7WK~0\u001fcYazbob", (short) (((~(-11075)) & iUU8) | ((~iUU8) & (-11075))), (short) (KK.UU() ^ (-4153))))) {
                                threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.6
                                    @Override // org.apache.cordova.file.FileUtils.FileOp
                                    public void run(JSONArray jSONArray) throws JSONException, IOException {
                                        int i16 = jSONArray.getInt(1);
                                        int i17 = jSONArray.getInt(2);
                                        FileUtils.this.readFileAs(jSONArray.getString(0), i16, i17, callbackContext, null, -1);
                                    }
                                }, str2, callbackContext);
                            } else {
                                int iUU9 = Bf.UU();
                                short s11 = (short) ((iUU9 | (-15662)) & ((~iUU9) | (~(-15662))));
                                int iUU10 = Bf.UU();
                                if (str.equals(C0368kv.BU("\u001d\u0011\u000e\u0012o#q$%\u0015.w,\u001e\u001f\u001f-", s11, (short) ((iUU10 | (-17835)) & ((~iUU10) | (~(-17835))))))) {
                                    threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.7
                                        @Override // org.apache.cordova.file.FileUtils.FileOp
                                        public void run(JSONArray jSONArray) throws JSONException, IOException {
                                            int i16 = jSONArray.getInt(1);
                                            int i17 = jSONArray.getInt(2);
                                            FileUtils.this.readFileAs(jSONArray.getString(0), i16, i17, callbackContext, null, 6);
                                        }
                                    }, str2, callbackContext);
                                } else {
                                    short sUU3 = (short) (ZK.UU() ^ 10232);
                                    int[] iArr6 = new int["\u0017\t\u0004\u0006a\u0013`\u0007\u000b|\r\u0013k\f\t~\u0003z".length()];
                                    Xr xr6 = new Xr("\u0017\t\u0004\u0006a\u0013`\u0007\u000b|\r\u0013k\f\t~\u0003z");
                                    int i16 = 0;
                                    while (xr6.zm()) {
                                        int iHm6 = xr6.hm();
                                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                        int iBj5 = abstractC0283bUUU6.bj(iHm6);
                                        int i17 = (sUU3 & sUU3) + (sUU3 | sUU3) + sUU3;
                                        int i18 = (i17 & i16) + (i17 | i16);
                                        iArr6[i16] = abstractC0283bUUU6.kj((i18 & iBj5) + (i18 | iBj5));
                                        i16++;
                                    }
                                    if (str.equals(new String(iArr6, 0, i16))) {
                                        threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.8
                                            @Override // org.apache.cordova.file.FileUtils.FileOp
                                            public void run(JSONArray jSONArray) throws JSONException, IOException {
                                                int i19 = jSONArray.getInt(1);
                                                int i20 = jSONArray.getInt(2);
                                                FileUtils.this.readFileAs(jSONArray.getString(0), i19, i20, callbackContext, null, 7);
                                            }
                                        }, str2, callbackContext);
                                    } else {
                                        int iUU11 = C0333iU.UU();
                                        if (str.equals(Lq.xU("\u0018C\u001e\u000b\r", (short) ((iUU11 | PointerIconCompat.TYPE_HELP) & ((~iUU11) | (~PointerIconCompat.TYPE_HELP)))))) {
                                            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.9
                                                @Override // org.apache.cordova.file.FileUtils.FileOp
                                                public void run(JSONArray jSONArray) throws JSONException, NoModificationAllowedException, IOException {
                                                    JSONObject jSONObjectM2077$$Nest$mresolveLocalFileSystemURI = FileUtils.m2077$$Nest$mresolveLocalFileSystemURI(FileUtils.this, jSONArray.getString(0));
                                                    short sUU4 = (short) (Bf.UU() ^ (-19398));
                                                    int iUU12 = Bf.UU();
                                                    String string = jSONObjectM2077$$Nest$mresolveLocalFileSystemURI.getString(TL.JU("\u001aA\r*k\u0013K@^", sUU4, (short) ((iUU12 | (-1860)) & ((~iUU12) | (~(-1860))))));
                                                    String string2 = jSONArray.getString(1);
                                                    int i19 = jSONArray.getInt(2);
                                                    Boolean boolValueOf = Boolean.valueOf(jSONArray.getBoolean(3));
                                                    if (FileUtils.this.needPermission(string, 3)) {
                                                        FileUtils.m2069$$Nest$mgetWritePermission(FileUtils.this, str2, 1, callbackContext);
                                                    } else {
                                                        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, FileUtils.this.write(r7, string2, i19, boolValueOf.booleanValue())));
                                                    }
                                                }
                                            }, str2, callbackContext);
                                        } else {
                                            int iUU12 = C0333iU.UU();
                                            short s12 = (short) ((iUU12 | 5363) & ((~iUU12) | (~5363)));
                                            int iUU13 = C0333iU.UU();
                                            short s13 = (short) (((~6955) & iUU13) | ((~iUU13) & 6955));
                                            int[] iArr7 = new int["ZA=68D\u001fR".length()];
                                            Xr xr7 = new Xr("ZA=68D\u001fR");
                                            int i19 = 0;
                                            while (xr7.zm()) {
                                                int iHm7 = xr7.hm();
                                                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                                int iBj6 = abstractC0283bUUU7.bj(iHm7);
                                                short s14 = C0495yd.UU[i19 % C0495yd.UU.length];
                                                int i20 = (i19 * s13) + s12;
                                                iArr7[i19] = abstractC0283bUUU7.kj(iBj6 - (((~i20) & s14) | ((~s14) & i20)));
                                                i19++;
                                            }
                                            if (str.equals(new String(iArr7, 0, i19))) {
                                                threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.10
                                                    @Override // org.apache.cordova.file.FileUtils.FileOp
                                                    public void run(JSONArray jSONArray) throws JSONException, NoModificationAllowedException, IOException {
                                                        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, FileUtils.m2079$$Nest$mtruncateFile(FileUtils.this, jSONArray.getString(0), jSONArray.getInt(1))));
                                                    }
                                                }, str2, callbackContext);
                                            } else {
                                                int iUU14 = KK.UU();
                                                short s15 = (short) (((~(-8072)) & iUU14) | ((~iUU14) & (-8072)));
                                                int[] iArr8 = new int["\b{\t\u000e~\u000e\u0010]\n\u000be\n\u000e\bv\u001e\u0019\u001b\r\u0016\u001d".length()];
                                                Xr xr8 = new Xr("\b{\t\u000e~\u000e\u0010]\n\u000be\n\u000e\bv\u001e\u0019\u001b\r\u0016\u001d");
                                                int i21 = 0;
                                                while (xr8.zm()) {
                                                    int iHm8 = xr8.hm();
                                                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                                                    iArr8[i21] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - ((s15 & i21) + (s15 | i21)));
                                                    i21++;
                                                }
                                                if (str.equals(new String(iArr8, 0, i21))) {
                                                    threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.11
                                                        @Override // org.apache.cordova.file.FileUtils.FileOp
                                                        public void run(JSONArray jSONArray) throws JSONException, IOException {
                                                            CallbackContext callbackContext2 = callbackContext;
                                                            FileUtils fileUtils = FileUtils.this;
                                                            JSONArray jSONArray2 = new JSONArray();
                                                            Iterator<Filesystem> it2 = fileUtils.filesystems.iterator();
                                                            while (it2.hasNext()) {
                                                                jSONArray2.put(it2.next().getRootEntry());
                                                            }
                                                            callbackContext2.success(jSONArray2);
                                                        }
                                                    }, str2, callbackContext);
                                                } else {
                                                    int iUU15 = Xe.UU();
                                                    short s16 = (short) (((~(-6260)) & iUU15) | ((~iUU15) & (-6260)));
                                                    int iUU16 = Xe.UU();
                                                    if (str.equals(ServiceConnectionC0361kT.XU("pdqvgvxFrsXj~s\u007f", s16, (short) (((~(-4194)) & iUU16) | ((~iUU16) & (-4194)))))) {
                                                        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.file.FileUtils.12
                                                            @Override // java.lang.Runnable
                                                            public void run() {
                                                                try {
                                                                    callbackContext.success(FileUtils.this.requestAllPaths());
                                                                } catch (JSONException e) {
                                                                    e.printStackTrace();
                                                                }
                                                            }
                                                        });
                                                    } else if (str.equals(TL.JU("i\u0013,dq\u0015C*j\"(L\u0011 NSw", (short) (qd.UU() ^ (-1472)), (short) (qd.UU() ^ (-5391))))) {
                                                        threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.13
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            /* JADX WARN: Type inference failed for: r0v29, types: [int] */
                                                            @Override // org.apache.cordova.file.FileUtils.FileOp
                                                            public void run(JSONArray jSONArray) throws JSONException {
                                                                Filesystem filesystem;
                                                                int i22 = jSONArray.getInt(0);
                                                                long jOptLong = jSONArray.optLong(1);
                                                                FileUtils fileUtils = FileUtils.this;
                                                                CallbackContext callbackContext2 = callbackContext;
                                                                try {
                                                                    filesystem = fileUtils.filesystems.get(i22);
                                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                                    filesystem = null;
                                                                }
                                                                if (filesystem == null) {
                                                                    callbackContext2.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, FileUtils.NOT_FOUND_ERR));
                                                                    return;
                                                                }
                                                                if ((jOptLong > 0 ? filesystem.getFreeSpaceInBytes() : 0L) < jOptLong) {
                                                                    callbackContext2.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, FileUtils.QUOTA_EXCEEDED_ERR));
                                                                    return;
                                                                }
                                                                JSONObject jSONObject = new JSONObject();
                                                                int iUU17 = ZK.UU();
                                                                short s17 = (short) (((~1665) & iUU17) | ((~iUU17) & 1665));
                                                                int[] iArr9 = new int["\u0001t\u0002z".length()];
                                                                Xr xr9 = new Xr("\u0001t\u0002z");
                                                                int i23 = 0;
                                                                while (xr9.zm()) {
                                                                    int iHm9 = xr9.hm();
                                                                    AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                                                                    int iBj7 = abstractC0283bUUU9.bj(iHm9);
                                                                    int i24 = s17 + s17;
                                                                    int i25 = i23;
                                                                    while (i25 != 0) {
                                                                        int i26 = i24 ^ i25;
                                                                        i25 = (i24 & i25) << 1;
                                                                        i24 = i26;
                                                                    }
                                                                    iArr9[i23] = abstractC0283bUUU9.kj(iBj7 - i24);
                                                                    i23 = (i23 & 1) + (i23 | 1);
                                                                }
                                                                jSONObject.put(new String(iArr9, 0, i23), filesystem.name);
                                                                int iUU18 = qd.UU();
                                                                short s18 = (short) (((~(-19180)) & iUU18) | ((~iUU18) & (-19180)));
                                                                int iUU19 = qd.UU();
                                                                short s19 = (short) (((~(-16943)) & iUU19) | ((~iUU19) & (-16943)));
                                                                int[] iArr10 = new int["qTj\"".length()];
                                                                Xr xr10 = new Xr("qTj\"");
                                                                short s20 = 0;
                                                                while (xr10.zm()) {
                                                                    int iHm10 = xr10.hm();
                                                                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                                                                    int iBj8 = abstractC0283bUUU10.bj(iHm10);
                                                                    short s21 = C0495yd.UU[s20 % C0495yd.UU.length];
                                                                    short s22 = s18;
                                                                    int i27 = s18;
                                                                    while (i27 != 0) {
                                                                        int i28 = s22 ^ i27;
                                                                        i27 = (s22 & i27) << 1;
                                                                        s22 = i28 == true ? 1 : 0;
                                                                    }
                                                                    int i29 = s21 ^ (s22 + (s20 * s19));
                                                                    while (iBj8 != 0) {
                                                                        int i30 = i29 ^ iBj8;
                                                                        iBj8 = (i29 & iBj8) << 1;
                                                                        i29 = i30;
                                                                    }
                                                                    iArr10[s20] = abstractC0283bUUU10.kj(i29);
                                                                    s20 = (s20 & 1) + (s20 | 1);
                                                                }
                                                                jSONObject.put(new String(iArr10, 0, s20), filesystem.getRootEntry());
                                                                callbackContext2.success(jSONObject);
                                                            }
                                                        }, str2, callbackContext);
                                                    } else {
                                                        int iUU17 = Xe.UU();
                                                        short s17 = (short) (((~(-26319)) & iUU17) | ((~iUU17) & (-26319)));
                                                        int[] iArr9 = new int["+M\f)tB\u001fK@ACn\u001e1*>\u0010:Y%W\u0005TS<".length()];
                                                        Xr xr9 = new Xr("+M\f)tB\u001fK@ACn\u001e1*>\u0010:Y%W\u0005TS<");
                                                        short s18 = 0;
                                                        while (xr9.zm()) {
                                                            int iHm9 = xr9.hm();
                                                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                                                            int iBj7 = abstractC0283bUUU9.bj(iHm9);
                                                            short s19 = C0495yd.UU[s18 % C0495yd.UU.length];
                                                            int i22 = s17 + s18;
                                                            iArr9[s18] = abstractC0283bUUU9.kj(iBj7 - ((s19 | i22) & ((~s19) | (~i22))));
                                                            s18 = (s18 & 1) + (s18 | 1);
                                                        }
                                                        if (str.equals(new String(iArr9, 0, s18))) {
                                                            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.14
                                                                @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                public void run(JSONArray jSONArray) throws JSONException, IOException {
                                                                    callbackContext.success(FileUtils.m2077$$Nest$mresolveLocalFileSystemURI(FileUtils.this, jSONArray.getString(0)));
                                                                }
                                                            }, str2, callbackContext);
                                                        } else {
                                                            int iUU18 = Xe.UU();
                                                            short s20 = (short) ((iUU18 | (-20445)) & ((~iUU18) | (~(-20445))));
                                                            int[] iArr10 = new int["olzKmogNes_a]o[".length()];
                                                            Xr xr10 = new Xr("olzKmogNes_a]o[");
                                                            int i23 = 0;
                                                            while (xr10.zm()) {
                                                                int iHm10 = xr10.hm();
                                                                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                                                                int iBj8 = abstractC0283bUUU10.bj(iHm10);
                                                                short s21 = s20;
                                                                int i24 = i23;
                                                                while (i24 != 0) {
                                                                    int i25 = s21 ^ i24;
                                                                    i24 = (s21 & i24) << 1;
                                                                    s21 = i25 == true ? 1 : 0;
                                                                }
                                                                while (iBj8 != 0) {
                                                                    int i26 = s21 ^ iBj8;
                                                                    iBj8 = (s21 & iBj8) << 1;
                                                                    s21 = i26 == true ? 1 : 0;
                                                                }
                                                                iArr10[i23] = abstractC0283bUUU10.kj(s21);
                                                                int i27 = 1;
                                                                while (i27 != 0) {
                                                                    int i28 = i23 ^ i27;
                                                                    i27 = (i23 & i27) << 1;
                                                                    i23 = i28;
                                                                }
                                                            }
                                                            if (str.equals(new String(iArr10, 0, i23))) {
                                                                threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.15
                                                                    @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                    public void run(JSONArray jSONArray) throws JSONException, MalformedURLException, FileNotFoundException {
                                                                        callbackContext.success(FileUtils.m2066$$Nest$mgetFileMetadata(FileUtils.this, jSONArray.getString(0)));
                                                                    }
                                                                }, str2, callbackContext);
                                                            } else {
                                                                int iUU19 = C0478xe.UU();
                                                                short s22 = (short) (((~(-5492)) & iUU19) | ((~iUU19) & (-5492)));
                                                                int[] iArr11 = new int[" \u001d+\u0006\u0016&\u0018 %".length()];
                                                                Xr xr11 = new Xr(" \u001d+\u0006\u0016&\u0018 %");
                                                                int i29 = 0;
                                                                while (xr11.zm()) {
                                                                    int iHm11 = xr11.hm();
                                                                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                                                                    int iBj9 = abstractC0283bUUU11.bj(iHm11);
                                                                    int i30 = (s22 & s22) + (s22 | s22) + i29;
                                                                    iArr11[i29] = abstractC0283bUUU11.kj((i30 & iBj9) + (i30 | iBj9));
                                                                    i29 = (i29 & 1) + (i29 | 1);
                                                                }
                                                                if (str.equals(new String(iArr11, 0, i29))) {
                                                                    threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.16
                                                                        @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                        public void run(JSONArray jSONArray) throws JSONException, IOException {
                                                                            callbackContext.success(FileUtils.m2067$$Nest$mgetParent(FileUtils.this, jSONArray.getString(0)));
                                                                        }
                                                                    }, str2, callbackContext);
                                                                } else {
                                                                    int iUU20 = C0333iU.UU();
                                                                    short s23 = (short) (((~26869) & iUU20) | ((~iUU20) & 26869));
                                                                    int[] iArr12 = new int["\u000f\u000e\u001aj\r\u0017\u0007\u0006$  (".length()];
                                                                    Xr xr12 = new Xr("\u000f\u000e\u001aj\r\u0017\u0007\u0006$  (");
                                                                    short s24 = 0;
                                                                    while (xr12.zm()) {
                                                                        int iHm12 = xr12.hm();
                                                                        AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                                                                        int iBj10 = abstractC0283bUUU12.bj(iHm12);
                                                                        int i31 = (s23 | s24) & ((~s23) | (~s24));
                                                                        iArr12[s24] = abstractC0283bUUU12.kj((i31 & iBj10) + (i31 | iBj10));
                                                                        s24 = (s24 & 1) + (s24 | 1);
                                                                    }
                                                                    if (str.equals(new String(iArr12, 0, s24))) {
                                                                        threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.17
                                                                            @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                            public void run(JSONArray jSONArray) throws JSONException, FileExistsException, EncodingException, IOException, TypeMismatchException {
                                                                                boolean zOptBoolean = false;
                                                                                String string = jSONArray.getString(0);
                                                                                String string2 = jSONArray.getString(1);
                                                                                String string3 = FileUtils.m2077$$Nest$mresolveLocalFileSystemURI(FileUtils.this, string).getString(uq.vU("\u001a\f\"\u0016&\u0014\u0007\u0003\u007f", (short) (C0478xe.UU() ^ (-28026))));
                                                                                if (!jSONArray.isNull(2)) {
                                                                                    JSONObject jSONObject = jSONArray.getJSONObject(2);
                                                                                    int iUU21 = C0333iU.UU();
                                                                                    short s25 = (short) ((iUU21 | 22625) & ((~iUU21) | (~22625)));
                                                                                    int iUU22 = C0333iU.UU();
                                                                                    zOptBoolean = jSONObject.optBoolean(LK.qU("Q<A7[f", s25, (short) (((~15898) & iUU22) | ((~iUU22) & 15898))), false);
                                                                                }
                                                                                if (zOptBoolean && FileUtils.this.needPermission(string3, 3)) {
                                                                                    FileUtils.m2069$$Nest$mgetWritePermission(FileUtils.this, str2, 2, callbackContext);
                                                                                } else if (!zOptBoolean && FileUtils.this.needPermission(string3, 4)) {
                                                                                    FileUtils.m2068$$Nest$mgetReadPermission(FileUtils.this, str2, 2, callbackContext);
                                                                                } else {
                                                                                    callbackContext.success(FileUtils.m2065$$Nest$mgetFile(FileUtils.this, string, string2, jSONArray.optJSONObject(2), true));
                                                                                }
                                                                            }
                                                                        }, str2, callbackContext);
                                                                    } else {
                                                                        int iUU21 = C0333iU.UU();
                                                                        short s25 = (short) ((iUU21 | 15084) & ((~iUU21) | (~15084)));
                                                                        short sUU4 = (short) (C0333iU.UU() ^ 15386);
                                                                        int[] iArr13 = new int["[Xf7Y[S".length()];
                                                                        Xr xr13 = new Xr("[Xf7Y[S");
                                                                        short s26 = 0;
                                                                        while (xr13.zm()) {
                                                                            int iHm13 = xr13.hm();
                                                                            AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                                                                            int iBj11 = abstractC0283bUUU13.bj(iHm13);
                                                                            int i32 = (s25 & s26) + (s25 | s26);
                                                                            iArr13[s26] = abstractC0283bUUU13.kj(((i32 & iBj11) + (i32 | iBj11)) - sUU4);
                                                                            int i33 = 1;
                                                                            while (i33 != 0) {
                                                                                int i34 = s26 ^ i33;
                                                                                i33 = (s26 & i33) << 1;
                                                                                s26 = i34 == true ? 1 : 0;
                                                                            }
                                                                        }
                                                                        if (str.equals(new String(iArr13, 0, s26))) {
                                                                            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.18
                                                                                @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                                public void run(JSONArray jSONArray) throws JSONException, FileExistsException, EncodingException, IOException, TypeMismatchException {
                                                                                    boolean zOptBoolean;
                                                                                    String string = jSONArray.getString(0);
                                                                                    String string2 = jSONArray.getString(1);
                                                                                    JSONObject jSONObjectM2077$$Nest$mresolveLocalFileSystemURI = FileUtils.m2077$$Nest$mresolveLocalFileSystemURI(FileUtils.this, string);
                                                                                    int iUU22 = qd.UU();
                                                                                    short s27 = (short) (((~(-29418)) & iUU22) | ((~iUU22) & (-29418)));
                                                                                    int iUU23 = qd.UU();
                                                                                    short s28 = (short) (((~(-15604)) & iUU23) | ((~iUU23) & (-15604)));
                                                                                    int[] iArr14 = new int[", 4*8(\u0019\u0017\u0012".length()];
                                                                                    Xr xr14 = new Xr(", 4*8(\u0019\u0017\u0012");
                                                                                    short s29 = 0;
                                                                                    while (xr14.zm()) {
                                                                                        int iHm14 = xr14.hm();
                                                                                        AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                                                                                        iArr14[s29] = abstractC0283bUUU14.kj((abstractC0283bUUU14.bj(iHm14) - ((s27 & s29) + (s27 | s29))) - s28);
                                                                                        int i35 = 1;
                                                                                        while (i35 != 0) {
                                                                                            int i36 = s29 ^ i35;
                                                                                            i35 = (s29 & i35) << 1;
                                                                                            s29 = i36 == true ? 1 : 0;
                                                                                        }
                                                                                    }
                                                                                    String string3 = jSONObjectM2077$$Nest$mresolveLocalFileSystemURI.getString(new String(iArr14, 0, s29));
                                                                                    if (jSONArray.isNull(2)) {
                                                                                        zOptBoolean = false;
                                                                                    } else {
                                                                                        JSONObject jSONObject = jSONArray.getJSONObject(2);
                                                                                        short sUU5 = (short) (C0333iU.UU() ^ 23208);
                                                                                        int[] iArr15 = new int["\u0003\u0011\u0003}\u0010\u007f".length()];
                                                                                        Xr xr15 = new Xr("\u0003\u0011\u0003}\u0010\u007f");
                                                                                        int i37 = 0;
                                                                                        while (xr15.zm()) {
                                                                                            int iHm15 = xr15.hm();
                                                                                            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                                                                                            int iBj12 = abstractC0283bUUU15.bj(iHm15);
                                                                                            int i38 = sUU5 + sUU5;
                                                                                            int i39 = (i38 & sUU5) + (i38 | sUU5) + i37;
                                                                                            iArr15[i37] = abstractC0283bUUU15.kj((i39 & iBj12) + (i39 | iBj12));
                                                                                            i37 = (i37 & 1) + (i37 | 1);
                                                                                        }
                                                                                        zOptBoolean = jSONObject.optBoolean(new String(iArr15, 0, i37), false);
                                                                                    }
                                                                                    if (zOptBoolean && FileUtils.this.needPermission(string3, 3)) {
                                                                                        FileUtils.m2069$$Nest$mgetWritePermission(FileUtils.this, str2, 0, callbackContext);
                                                                                    } else if (!zOptBoolean && FileUtils.this.needPermission(string3, 4)) {
                                                                                        FileUtils.m2068$$Nest$mgetReadPermission(FileUtils.this, str2, 0, callbackContext);
                                                                                    } else {
                                                                                        callbackContext.success(FileUtils.m2065$$Nest$mgetFile(FileUtils.this, string, string2, jSONArray.optJSONObject(2), false));
                                                                                    }
                                                                                }
                                                                            }, str2, callbackContext);
                                                                        } else {
                                                                            int iUU22 = C0478xe.UU();
                                                                            if (str.equals(C0470xS.kU("pdmpxh", (short) (((~(-1825)) & iUU22) | ((~iUU22) & (-1825)))))) {
                                                                                threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.19
                                                                                    @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                                    public void run(JSONArray jSONArray) throws JSONException, InvalidModificationException, MalformedURLException, NoModificationAllowedException {
                                                                                        if (FileUtils.m2072$$Nest$mremove(FileUtils.this, jSONArray.getString(0))) {
                                                                                            callbackContext.success();
                                                                                        } else {
                                                                                            callbackContext.error(FileUtils.NO_MODIFICATION_ALLOWED_ERR);
                                                                                        }
                                                                                    }
                                                                                }, str2, callbackContext);
                                                                            } else {
                                                                                short sUU5 = (short) (qd.UU() ^ (-32630));
                                                                                int iUU23 = qd.UU();
                                                                                if (str.equals(C0388nq.GU("\u0012\u0004\u000b\f\u0012\u007fk}z\f\b\b|\tv|\t", sUU5, (short) ((iUU23 | (-9252)) & ((~iUU23) | (~(-9252))))))) {
                                                                                    threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.20
                                                                                        @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                                        public void run(JSONArray jSONArray) throws JSONException, FileExistsException, MalformedURLException, NoModificationAllowedException {
                                                                                            if (FileUtils.m2073$$Nest$mremoveRecursively(FileUtils.this, jSONArray.getString(0))) {
                                                                                                callbackContext.success();
                                                                                            } else {
                                                                                                callbackContext.error(FileUtils.NO_MODIFICATION_ALLOWED_ERR);
                                                                                            }
                                                                                        }
                                                                                    }, str2, callbackContext);
                                                                                } else {
                                                                                    int iUU24 = Xe.UU();
                                                                                    short s27 = (short) (((~(-30095)) & iUU24) | ((~iUU24) & (-30095)));
                                                                                    int[] iArr14 = new int["\u0011\u0014\u001c\f{\u0018".length()];
                                                                                    Xr xr14 = new Xr("\u0011\u0014\u001c\f{\u0018");
                                                                                    int i35 = 0;
                                                                                    while (xr14.zm()) {
                                                                                        int iHm14 = xr14.hm();
                                                                                        AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                                                                                        int i36 = (s27 & s27) + (s27 | s27);
                                                                                        iArr14[i35] = abstractC0283bUUU14.kj(abstractC0283bUUU14.bj(iHm14) - ((i36 & i35) + (i36 | i35)));
                                                                                        i35++;
                                                                                    }
                                                                                    if (str.equals(new String(iArr14, 0, i35))) {
                                                                                        threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.21
                                                                                            @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                                            public void run(JSONArray jSONArray) throws JSONException, InvalidModificationException, FileExistsException, EncodingException, NoModificationAllowedException, IOException {
                                                                                                callbackContext.success(FileUtils.m2078$$Nest$mtransferTo(FileUtils.this, jSONArray.getString(0), jSONArray.getString(1), jSONArray.getString(2), true));
                                                                                            }
                                                                                        }, str2, callbackContext);
                                                                                    } else {
                                                                                        int iUU25 = Xe.UU();
                                                                                        short s28 = (short) (((~(-28568)) & iUU25) | ((~iUU25) & (-28568)));
                                                                                        int iUU26 = Xe.UU();
                                                                                        short s29 = (short) (((~(-3980)) & iUU26) | ((~iUU26) & (-3980)));
                                                                                        int[] iArr15 = new int["e^<\u0018-<".length()];
                                                                                        Xr xr15 = new Xr("e^<\u0018-<");
                                                                                        short s30 = 0;
                                                                                        while (xr15.zm()) {
                                                                                            int iHm15 = xr15.hm();
                                                                                            AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                                                                                            int iBj12 = abstractC0283bUUU15.bj(iHm15);
                                                                                            short s31 = C0495yd.UU[s30 % C0495yd.UU.length];
                                                                                            int i37 = s28 + s28 + (s30 * s29);
                                                                                            int i38 = (s31 | i37) & ((~s31) | (~i37));
                                                                                            iArr15[s30] = abstractC0283bUUU15.kj((i38 & iBj12) + (i38 | iBj12));
                                                                                            int i39 = 1;
                                                                                            while (i39 != 0) {
                                                                                                int i40 = s30 ^ i39;
                                                                                                i39 = (s30 & i39) << 1;
                                                                                                s30 = i40 == true ? 1 : 0;
                                                                                            }
                                                                                        }
                                                                                        if (str.equals(new String(iArr15, 0, s30))) {
                                                                                            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.22
                                                                                                @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                                                public void run(JSONArray jSONArray) throws JSONException, InvalidModificationException, FileExistsException, EncodingException, NoModificationAllowedException, IOException {
                                                                                                    callbackContext.success(FileUtils.m2078$$Nest$mtransferTo(FileUtils.this, jSONArray.getString(0), jSONArray.getString(1), jSONArray.getString(2), false));
                                                                                                }
                                                                                            }, str2, callbackContext);
                                                                                        } else {
                                                                                            int iUU27 = GZ.UU();
                                                                                            short s32 = (short) ((iUU27 | 8635) & ((~iUU27) | (~8635)));
                                                                                            int[] iArr16 = new int["<0-1\u0013=DC;8G".length()];
                                                                                            Xr xr16 = new Xr("<0-1\u0013=DC;8G");
                                                                                            short s33 = 0;
                                                                                            while (xr16.zm()) {
                                                                                                int iHm16 = xr16.hm();
                                                                                                AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                                                                                                iArr16[s33] = abstractC0283bUUU16.kj(abstractC0283bUUU16.bj(iHm16) - ((s32 | s33) & ((~s32) | (~s33))));
                                                                                                s33 = (s33 & 1) + (s33 | 1);
                                                                                            }
                                                                                            if (str.equals(new String(iArr16, 0, s33))) {
                                                                                                threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.23
                                                                                                    @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                                                    public void run(JSONArray jSONArray) throws JSONException, MalformedURLException, FileNotFoundException {
                                                                                                        callbackContext.success(FileUtils.m2071$$Nest$mreadEntries(FileUtils.this, jSONArray.getString(0)));
                                                                                                    }
                                                                                                }, str2, callbackContext);
                                                                                            } else {
                                                                                                int iUU28 = C0333iU.UU();
                                                                                                short s34 = (short) (((~12552) & iUU28) | ((~iUU28) & 12552));
                                                                                                int iUU29 = C0333iU.UU();
                                                                                                if (!str.equals(LK.qU("Q>5\t9a\u001ep\u0005#\u001f'XgZ\r\u0013d)\u0015zNO", s34, (short) (((~615) & iUU29) | ((~iUU29) & 615))))) {
                                                                                                    return false;
                                                                                                }
                                                                                                threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.24
                                                                                                    @Override // org.apache.cordova.file.FileUtils.FileOp
                                                                                                    public void run(JSONArray jSONArray) throws JSONException, MalformedURLException, FileNotFoundException {
                                                                                                        callbackContext.success(FileUtils.this.filesystemPathForURL(jSONArray.getString(0)));
                                                                                                    }
                                                                                                }, str2, callbackContext);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public String filesystemPathForURL(String str) throws MalformedURLException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null) {
                return filesystemFilesystemForURL.filesystemPathForURL(localFilesystemURL);
            }
            int iUU = C0333iU.UU();
            short s = (short) (((~11493) & iUU) | ((~iUU) & 11493));
            short sUU = (short) (C0333iU.UU() ^ 16116);
            int[] iArr = new int["8Z\fV\\bdR^_YY\u0016_Yg^gaoq\u001ffpt#xmoz(^\\W".length()];
            Xr xr = new Xr("8Z\fV\\bdR^_YY\u0016_Yg^gaoq\u001ffpt#xmoz(^\\W");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + i)) - sUU);
                i++;
            }
            throw new MalformedURLException(new String(iArr, 0, i));
        } catch (IllegalArgumentException e) {
            int iUU2 = GZ.UU();
            MalformedURLException malformedURLException = new MalformedURLException(QS.PU("C[^PMXOUO_IG\u0002GIKCPUNN>Ev+' ", (short) ((iUU2 | 7582) & ((~iUU2) | (~7582)))));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    public LocalFilesystemURL filesystemURLforLocalPath(String str) {
        Iterator<Filesystem> it2 = this.filesystems.iterator();
        LocalFilesystemURL localFilesystemURL = null;
        int length = 0;
        while (it2.hasNext()) {
            LocalFilesystemURL localFilesystemURLURLforFilesystemPath = it2.next().URLforFilesystemPath(str);
            if (localFilesystemURLURLforFilesystemPath != null && (localFilesystemURL == null || localFilesystemURLURLforFilesystemPath.path.length() < length)) {
                length = localFilesystemURLURLforFilesystemPath.path.length();
                localFilesystemURL = localFilesystemURLURLforFilesystemPath;
            }
        }
        return localFilesystemURL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v97, types: [int] */
    protected HashMap<String, String> getAvailableFileSystems(Activity activity) {
        Context applicationContext = activity.getApplicationContext();
        HashMap<String, String> map = new HashMap<>();
        String absolutePath = applicationContext.getFilesDir().getAbsolutePath();
        int iUU = C0333iU.UU();
        short s = (short) (((~12281) & iUU) | ((~iUU) & 12281));
        int[] iArr = new int["[\u0005<V>".length()];
        Xr xr = new Xr("[\u0005<V>");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((C0495yd.UU[i % C0495yd.UU.length] ^ ((s + s) + i)) + abstractC0283bUUU.bj(iHm));
            i++;
        }
        map.put(new String(iArr, 0, i), absolutePath);
        File filesDir = applicationContext.getFilesDir();
        int iUU2 = Xe.UU();
        String absolutePath2 = new File(filesDir, LX.pU("\u000fq\u001fPLyR9p", (short) (((~(-26365)) & iUU2) | ((~iUU2) & (-26365))), (short) (Xe.UU() ^ (-16579)))).getAbsolutePath();
        int iUU3 = GZ.UU();
        map.put(C0470xS.UU("\u001d)\u001e1*#-44", (short) ((iUU3 | 21454) & ((~iUU3) | (~21454)))), absolutePath2);
        map.put(ServiceConnectionC0361kT.XU("PORXV", (short) (ZK.UU() ^ 3854), (short) (ZK.UU() ^ 21181)), applicationContext.getCacheDir().getAbsolutePath());
        int iUU4 = KK.UU();
        short s2 = (short) ((iUU4 | (-17153)) & ((~iUU4) | (~(-17153))));
        int iUU5 = KK.UU();
        short s3 = (short) (((~(-24162)) & iUU5) | ((~iUU5) & (-24162)));
        int[] iArr2 = new int["\u001eSAT".length()];
        Xr xr2 = new Xr("\u001eSAT");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i2 = s4 * s3;
            int i3 = (i2 | s2) & ((~i2) | (~s2));
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr2[s4] = abstractC0283bUUU2.kj(i3);
            s4 = (s4 & 1) + (s4 | 1);
        }
        String str = new String(iArr2, 0, s4);
        int iUU6 = ZK.UU();
        map.put(str, C0520zr.VU("z", (short) ((iUU6 | 17369) & ((~iUU6) | (~17369)))));
        if (Environment.getExternalStorageState().equals(ServiceConnectionC0361kT.gU("78=5:*(", (short) (KK.UU() ^ (-23589))))) {
            int iUU7 = ZK.UU();
            try {
                map.put(C0317gZ.KU("\u0002\u0004\u0006}\u000bCz\r\bw\u0004~pz", (short) ((iUU7 | 30302) & ((~iUU7) | (~30302)))), applicationContext.getExternalFilesDir(null).getAbsolutePath());
                int iUU8 = KK.UU();
                map.put(C0300eb.QU("\u0004sqn\u0007w", (short) ((iUU8 | (-22644)) & ((~iUU8) | (~(-22644))))), Environment.getExternalStorageDirectory().getAbsolutePath());
                int iUU9 = KK.UU();
                short s5 = (short) ((iUU9 | (-26219)) & ((~iUU9) | (~(-26219))));
                short sUU = (short) (KK.UU() ^ (-24926));
                int[] iArr3 = new int["2/040v.@;+72$.".length()];
                Xr xr3 = new Xr("2/040v.@;+72$.");
                int i5 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj2 = abstractC0283bUUU3.bj(iHm3);
                    int i6 = (s5 & i5) + (s5 | i5);
                    iArr3[i5] = abstractC0283bUUU3.kj(((i6 & iBj2) + (i6 | iBj2)) - sUU);
                    i5++;
                }
                map.put(new String(iArr3, 0, i5), applicationContext.getExternalCacheDir().getAbsolutePath());
            } catch (NullPointerException unused) {
                short sUU2 = (short) (qd.UU() ^ (-20641));
                int[] iArr4 = new int["Uy}wh\t~\u0003\u000b".length()];
                Xr xr4 = new Xr("Uy}wh\t~\u0003\u000b");
                int i7 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    short s6 = sUU2;
                    int i8 = sUU2;
                    while (i8 != 0) {
                        int i9 = s6 ^ i8;
                        i8 = (s6 & i8) << 1;
                        s6 = i9 == true ? 1 : 0;
                    }
                    int i10 = s6 + sUU2;
                    int i11 = i7;
                    while (i11 != 0) {
                        int i12 = i10 ^ i11;
                        i11 = (i10 & i11) << 1;
                        i10 = i12;
                    }
                    iArr4[i7] = abstractC0283bUUU4.kj(iBj3 - i10);
                    i7++;
                }
                String str2 = new String(iArr4, 0, i7);
                int iUU10 = qd.UU();
                short s7 = (short) (((~(-20251)) & iUU10) | ((~iUU10) & (-20251)));
                short sUU3 = (short) (qd.UU() ^ (-26337));
                int[] iArr5 = new int["\\\u000f\ny\u0006\u0001r|/\u0002\u0002{}kpm'{seycjl``ia'\u001a\\`\\Y`\u0014ga\u0011cTS\rUQ\n>;)\u00062EVU\u00013SMO=B?x%F::s<Ep?=".length()];
                Xr xr5 = new Xr("\\\u000f\ny\u0006\u0001r|/\u0002\u0002{}kpm'{seycjl``ia'\u001a\\`\\Y`\u0014ga\u0011cTS\rUQ\n>;)\u00062EVU\u00013SMO=B?x%F::s<Ep?=");
                int i13 = 0;
                while (xr5.zm()) {
                    int iHm5 = xr5.hm();
                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                    int iBj4 = abstractC0283bUUU5.bj(iHm5);
                    int i14 = s7 + i13;
                    while (iBj4 != 0) {
                        int i15 = i14 ^ iBj4;
                        iBj4 = (i14 & iBj4) << 1;
                        i14 = i15;
                    }
                    int i16 = sUU3;
                    while (i16 != 0) {
                        int i17 = i14 ^ i16;
                        i16 = (i14 & i16) << 1;
                        i14 = i17;
                    }
                    iArr5[i13] = abstractC0283bUUU5.kj(i14);
                    i13++;
                }
                LOG.d(str2, new String(iArr5, 0, i13));
            }
        }
        return map;
    }

    public JSONObject getEntryForFile(File file) throws JSONException {
        Iterator<Filesystem> it2 = this.filesystems.iterator();
        while (it2.hasNext()) {
            JSONObject jSONObjectMakeEntryForNativeUri = it2.next().makeEntryForNativeUri(Uri.fromFile(file));
            if (jSONObjectMakeEntryForNativeUri != null) {
                return jSONObjectMakeEntryForNativeUri;
            }
        }
        return null;
    }

    protected String[] getExtraFileSystemsPreference(Activity activity) {
        CordovaPreferences cordovaPreferences = this.preferences;
        short sUU = (short) (Bf.UU() ^ (-26274));
        int[] iArr = new int["\u0014\"\u0019(&!\u001d\u001f30/\u001f%)-'6=8:,5<".length()];
        Xr xr = new Xr("\u0014\"\u0019(&!\u001d\u001f30/\u001f%)-'6=8:,5<");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = sUU + sUU;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - i2);
            i++;
        }
        String str = new String(iArr, 0, i);
        int iUU = qd.UU();
        short s = (short) ((iUU | (-21297)) & ((~iUU) | (~(-21297))));
        int iUU2 = qd.UU();
        short s2 = (short) ((iUU2 | (-15806)) & ((~iUU2) | (~(-15806))));
        int[] iArr2 = new int["2`\u001b=P'}\"`=0P:S_8bpdnmSC>\u0016\u0018f@$\u000f6\\+\f\fU$;hWPj+\u0011\u0001\u001b\u0017q\np+o?\u000blnfx\rL#Q{\u0001e\\]apZ".length()];
        Xr xr2 = new Xr("2`\u001b=P'}\"`=0P:S_8bpdnmSC>\u0016\u0018f@$\u000f6\\+\f\fU$;hWPj+\u0011\u0001\u001b\u0017q\np+o?\u000blnfx\rL#Q{\u0001e\\]apZ");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s3] = abstractC0283bUUU2.kj((C0495yd.UU[s3 % C0495yd.UU.length] ^ (((s & s) + (s | s)) + (s3 * s2))) + abstractC0283bUUU2.bj(iHm2));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
        }
        String string = cordovaPreferences.getString(str, new String(iArr2, 0, s3));
        int iUU3 = C0333iU.UU();
        return string.split(uq.vU("v", (short) (((~780) & iUU3) | ((~iUU3) & 780))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v211, types: [int] */
    /* JADX WARN: Type inference failed for: r0v303, types: [int] */
    /* JADX WARN: Type inference failed for: r0v78, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        String absolutePath;
        super.initialize(cordovaInterface, cordovaWebView);
        this.filesystems = new ArrayList<>();
        this.pendingRequests = new PendingRequests();
        AppCompatActivity activity = cordovaInterface.getActivity();
        String packageName = activity.getPackageName();
        CordovaPreferences cordovaPreferences = this.preferences;
        short sUU = (short) (C0478xe.UU() ^ (-353));
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-2111)) & ((~iUU) | (~(-2111))));
        int[] iArr = new int["j_.\u0014iK_Cpe?L/\u0018aBA\u001cvR#\u0013/{1-y\u0019o".length()];
        Xr xr = new Xr("j_.\u0014iK_Cpe?L/\u0018aBA\u001cvR#\u0013/{1-y\u0019o");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s2 * s;
            iArr[s2] = abstractC0283bUUU.kj(iBj - (((~sUU) & i) | ((~i) & sUU)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s2);
        short sUU2 = (short) (qd.UU() ^ (-4051));
        int iUU2 = qd.UU();
        short s3 = (short) (((~(-30940)) & iUU2) | ((~iUU2) & (-30940)));
        int[] iArr2 = new int["&,3%30$0".length()];
        Xr xr2 = new Xr("&,3%30$0");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[s4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((sUU2 & s4) + (sUU2 | s4))) - s3);
            s4 = (s4 & 1) + (s4 | 1);
        }
        String str2 = new String(iArr2, 0, s4);
        String string = cordovaPreferences.getString(str, str2);
        String absolutePath2 = activity.getCacheDir().getAbsolutePath();
        if (str2.equalsIgnoreCase(string)) {
            StringBuilder sbAppend = new StringBuilder().append(activity.getFilesDir().getAbsolutePath());
            int iUU3 = ZK.UU();
            absolutePath = sbAppend.append(QS.PU("]\u0014\u0016\u0018\u0010\u001dW", (short) ((iUU3 | FirebaseError.ERROR_INVALID_CUSTOM_TOKEN) & ((~iUU3) | (~FirebaseError.ERROR_INVALID_CUSTOM_TOKEN))))).toString();
            this.configured = true;
        } else {
            int iUU4 = C0478xe.UU();
            if (Lq.xU("\u001bWw\u001foG$mGZm#V", (short) ((iUU4 | (-332)) & ((~iUU4) | (~(-332))))).equalsIgnoreCase(string)) {
                String externalStorageState = Environment.getExternalStorageState();
                int iUU5 = GZ.UU();
                if (externalStorageState.equals(LX.pU(")Z]dfCs", (short) ((iUU5 | 23749) & ((~iUU5) | (~23749))), (short) (GZ.UU() ^ 29309)))) {
                    absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
                    StringBuilder sbAppend2 = new StringBuilder().append(Environment.getExternalStorageDirectory().getAbsolutePath());
                    int iUU6 = Xe.UU();
                    StringBuilder sbAppend3 = sbAppend2.append(C0470xS.UU("\u000f\"PGVTOK\u0017MK_M\u001c", (short) ((iUU6 | (-19264)) & ((~iUU6) | (~(-19264)))))).append(packageName);
                    int iUU7 = KK.UU();
                    short s5 = (short) (((~(-22103)) & iUU7) | ((~iUU7) & (-22103)));
                    int iUU8 = KK.UU();
                    absolutePath2 = sbAppend3.append(ServiceConnectionC0361kT.XU("&[Z]ca,", s5, (short) ((iUU8 | (-26493)) & ((~iUU8) | (~(-26493)))))).toString();
                } else {
                    int iUU9 = KK.UU();
                    short s6 = (short) ((iUU9 | (-4352)) & ((~iUU9) | (~(-4352))));
                    int iUU10 = KK.UU();
                    short s7 = (short) ((iUU10 | (-2203)) & ((~iUU10) | (~(-2203))));
                    int[] iArr3 = new int["+N\u001d>N6Qi\u001fYx".length()];
                    Xr xr3 = new Xr("+N\u001d>N6Qi\u001fYx");
                    short s8 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        int i4 = s8 * s7;
                        int i5 = (i4 | s6) & ((~i4) | (~s6));
                        while (iBj2 != 0) {
                            int i6 = i5 ^ iBj2;
                            iBj2 = (i5 & iBj2) << 1;
                            i5 = i6;
                        }
                        iArr3[s8] = abstractC0283bUUU3.kj(i5);
                        int i7 = 1;
                        while (i7 != 0) {
                            int i8 = s8 ^ i7;
                            i7 = (s8 & i7) << 1;
                            s8 = i8 == true ? 1 : 0;
                        }
                    }
                    absolutePath = new String(iArr3, 0, s8) + packageName;
                }
                this.configured = true;
            } else {
                absolutePath = null;
            }
        }
        if (!this.configured) {
            short sUU3 = (short) (qd.UU() ^ (-19077));
            int[] iArr4 = new int["i\f\u0012\n|\u001b\u0013\u0015\u000f".length()];
            Xr xr4 = new Xr("i\f\u0012\n|\u001b\u0013\u0015\u000f");
            int i9 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                int i10 = ((~i9) & sUU3) | ((~sUU3) & i9);
                iArr4[i9] = abstractC0283bUUU4.kj((i10 & iBj3) + (i10 | iBj3));
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = i9 ^ i11;
                    i11 = (i9 & i11) << 1;
                    i9 = i12;
                }
            }
            String str3 = new String(iArr4, 0, i9);
            int iUU11 = GZ.UU();
            short s9 = (short) (((~4661) & iUU11) | ((~iUU11) & 4661));
            short sUU4 = (short) (GZ.UU() ^ 14748);
            int[] iArr5 = new int["\u00179;3l<7?015e(31(*'40\u001e0$)'W\u001c('#%kP\u007f\u001b\u0013\u000e\u001f\u0010I\u001c\r\u001bEe\u0012\u0007\u0014\u0010\t\u0003m\u0002\u000e\u000e\u0003\f\f{\u0004\tY{}u[}pm\u007fsxv'os$fqofhe+thf\u0019lf\u0016dbX\u0012`V\u000f\u0010VZ_O[VHR\u0007\u0004\u000bHPR~LBSz;IHC?85G;@>Bvl;=ij+635%7+#)+'15\\Y`\u001e&(T\u0017\"\u001f!\u0011#\u0017\u000f\u0015\u0017\u0013\u001d!F\u001d\u000e\u0018\u000bA\u0011\u0012\u0004\u0014\u0006\u000b\u0010\r8\u000e{\b\b|\u0002\u007f\u00048".length()];
            Xr xr5 = new Xr("\u00179;3l<7?015e(31(*'40\u001e0$)'W\u001c('#%kP\u007f\u001b\u0013\u000e\u001f\u0010I\u001c\r\u001bEe\u0012\u0007\u0014\u0010\t\u0003m\u0002\u000e\u000e\u0003\f\f{\u0004\tY{}u[}pm\u007fsxv'os$fqofhe+thf\u0019lf\u0016dbX\u0012`V\u000f\u0010VZ_O[VHR\u0007\u0004\u000bHPR~LBSz;IHC?85G;@>Bvl;=ij+635%7+#)+'15\\Y`\u001e&(T\u0017\"\u001f!\u0011#\u0017\u000f\u0015\u0017\u0013\u001d!F\u001d\u000e\u0018\u000bA\u0011\u0012\u0004\u0014\u0006\u000b\u0010\r8\u000e{\b\b|\u0002\u007f\u00048");
            short s10 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                int i13 = s9 + s10;
                while (iBj4 != 0) {
                    int i14 = i13 ^ iBj4;
                    iBj4 = (i13 & iBj4) << 1;
                    i13 = i14;
                }
                iArr5[s10] = abstractC0283bUUU5.kj(i13 - sUU4);
                s10 = (s10 & 1) + (s10 | 1);
            }
            LOG.e(str3, new String(iArr5, 0, s10));
            activity.finish();
            return;
        }
        File file = new File(absolutePath2);
        File file2 = new File(absolutePath);
        file.mkdirs();
        file2.mkdirs();
        registerFilesystem(new LocalFilesystem(C0520zr.VU("d\u0005=b@\u0016bJq", (short) (KK.UU() ^ (-13968))), cordovaWebView.getContext(), cordovaWebView.getResourceApi(), file));
        Context context = cordovaWebView.getContext();
        CordovaResourceApi resourceApi = cordovaWebView.getResourceApi();
        int iUU12 = C0333iU.UU();
        registerFilesystem(new LocalFilesystem(ServiceConnectionC0361kT.gU("]Q]]R[[KSX", (short) ((iUU12 | 16238) & ((~iUU12) | (~16238)))), context, resourceApi, file2));
        registerFilesystem(new ContentFilesystem(cordovaWebView.getContext(), cordovaWebView.getResourceApi()));
        registerFilesystem(new AssetFilesystem(cordovaWebView.getContext().getAssets(), cordovaWebView.getResourceApi()));
        CordovaPreferences cordovaPreferences2 = this.preferences;
        int iUU13 = ZK.UU();
        short s11 = (short) (((~3021) & iUU13) | ((~iUU13) & 3021));
        int[] iArr6 = new int["\u0015!\u0016#\u001f\u0018\u0012\u0012$\u001f\u001c\n\u000e\u0010\u0012\n\u0017\u001c\u0015\u0015\u0005\f\u0011".length()];
        Xr xr6 = new Xr("\u0015!\u0016#\u001f\u0018\u0012\u0012$\u001f\u001c\n\u000e\u0010\u0012\n\u0017\u001c\u0015\u0015\u0005\f\u0011");
        int i15 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int i16 = s11 + s11;
            iArr6[i15] = abstractC0283bUUU6.kj((i16 & i15) + (i16 | i15) + abstractC0283bUUU6.bj(iHm6));
            i15 = (i15 & 1) + (i15 | 1);
        }
        String str4 = new String(iArr6, 0, i15);
        int iUU14 = ZK.UU();
        String string2 = cordovaPreferences2.getString(str4, C0300eb.QU("\u0005\u0007\r\u0005\u0016M\u000b\r\u0003z\fD\u007f\u0012\u0011\u0001\u0001{q{>u\u0004v{rmu~|8~#!\"2'm(%\u001a\u001e\u001ec\u001e\u001b $\u0014Z\u0016('\u0017'\"\b\u0012T\t\u001e\u001d\u0012 R\nSORV", (short) (((~29707) & iUU14) | ((~iUU14) & 29707))));
        short sUU5 = (short) (qd.UU() ^ (-22934));
        int iUU15 = qd.UU();
        short s12 = (short) ((iUU15 | (-18374)) & ((~iUU15) | (~(-18374))));
        int[] iArr7 = new int["8".length()];
        Xr xr7 = new Xr("8");
        int i17 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            short s13 = sUU5;
            int i18 = i17;
            while (i18 != 0) {
                int i19 = s13 ^ i18;
                i18 = (s13 & i18) << 1;
                s13 = i19 == true ? 1 : 0;
            }
            iArr7[i17] = abstractC0283bUUU7.kj((s13 + iBj5) - s12);
            int i20 = 1;
            while (i20 != 0) {
                int i21 = i17 ^ i20;
                i20 = (i17 & i20) << 1;
                i17 = i21;
            }
        }
        String[] strArrSplit = string2.split(new String(iArr7, 0, i17));
        Context applicationContext = activity.getApplicationContext();
        HashMap map = new HashMap();
        String absolutePath3 = applicationContext.getFilesDir().getAbsolutePath();
        int iUU16 = Xe.UU();
        map.put(C0470xS.kU("QUYSb", (short) ((iUU16 | (-19237)) & ((~iUU16) | (~(-19237))))), absolutePath3);
        File filesDir = applicationContext.getFilesDir();
        int iUU17 = ZK.UU();
        short s14 = (short) ((iUU17 | 15290) & ((~iUU17) | (~15290)));
        int iUU18 = ZK.UU();
        String absolutePath4 = new File(filesDir, C0388nq.GU("X\u0003u\u0007}t|\u0002\u007f", s14, (short) ((iUU18 | 27663) & ((~iUU18) | (~27663))))).getAbsolutePath();
        int iUU19 = C0333iU.UU();
        short s15 = (short) (((~1395) & iUU19) | ((~iUU19) & 1395));
        int[] iArr8 = new int["nzo\u0003{t~\u0006\u0006".length()];
        Xr xr8 = new Xr("nzo\u0003{t~\u0006\u0006");
        short s16 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            int iBj6 = abstractC0283bUUU8.bj(iHm8);
            short s17 = s15;
            int i22 = s15;
            while (i22 != 0) {
                int i23 = s17 ^ i22;
                i22 = (s17 & i22) << 1;
                s17 = i23 == true ? 1 : 0;
            }
            iArr8[s16] = abstractC0283bUUU8.kj(iBj6 - (s17 + s16));
            int i24 = 1;
            while (i24 != 0) {
                int i25 = s16 ^ i24;
                i24 = (s16 & i24) << 1;
                s16 = i25 == true ? 1 : 0;
            }
        }
        map.put(new String(iArr8, 0, s16), absolutePath4);
        String absolutePath5 = applicationContext.getCacheDir().getAbsolutePath();
        int iUU20 = Bf.UU();
        short s18 = (short) ((iUU20 | (-7131)) & ((~iUU20) | (~(-7131))));
        int iUU21 = Bf.UU();
        map.put(XW.jU("\u0012qx0A", s18, (short) ((iUU21 | (-21307)) & ((~iUU21) | (~(-21307))))), absolutePath5);
        int iUU22 = Xe.UU();
        short s19 = (short) ((iUU22 | (-1863)) & ((~iUU22) | (~(-1863))));
        int[] iArr9 = new int["pnou".length()];
        Xr xr9 = new Xr("pnou");
        int i26 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            iArr9[i26] = abstractC0283bUUU9.kj(abstractC0283bUUU9.bj(iHm9) - ((s19 | i26) & ((~s19) | (~i26))));
            i26++;
        }
        String str5 = new String(iArr9, 0, i26);
        int iUU23 = qd.UU();
        short s20 = (short) (((~(-3930)) & iUU23) | ((~iUU23) & (-3930)));
        int iUU24 = qd.UU();
        map.put(str5, LK.qU("i", s20, (short) (((~(-23301)) & iUU24) | ((~iUU24) & (-23301)))));
        String externalStorageState2 = Environment.getExternalStorageState();
        short sUU6 = (short) (GZ.UU() ^ 20454);
        int iUU25 = GZ.UU();
        if (externalStorageState2.equals(C0368kv.BU("qt{u|nn", sUU6, (short) ((iUU25 | 31894) & ((~iUU25) | (~31894)))))) {
            try {
                map.put(QS.PU("GIKCP\t@RM=ID6@", (short) (C0333iU.UU() ^ 30892)), applicationContext.getExternalFilesDir(null).getAbsolutePath());
                int iUU26 = KK.UU();
                short s21 = (short) (((~(-26453)) & iUU26) | ((~iUU26) & (-26453)));
                int[] iArr10 = new int["\u0001$\u0005j+b".length()];
                Xr xr10 = new Xr("\u0001$\u0005j+b");
                int i27 = 0;
                while (xr10.zm()) {
                    int iHm10 = xr10.hm();
                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                    int iBj7 = abstractC0283bUUU10.bj(iHm10);
                    short s22 = C0495yd.UU[i27 % C0495yd.UU.length];
                    int i28 = (s21 & s21) + (s21 | s21);
                    int i29 = (i28 & i27) + (i28 | i27);
                    int i30 = ((~i29) & s22) | ((~s22) & i29);
                    while (iBj7 != 0) {
                        int i31 = i30 ^ iBj7;
                        iBj7 = (i30 & iBj7) << 1;
                        i30 = i31;
                    }
                    iArr10[i27] = abstractC0283bUUU10.kj(i30);
                    int i32 = 1;
                    while (i32 != 0) {
                        int i33 = i27 ^ i32;
                        i32 = (i27 & i32) << 1;
                        i27 = i33;
                    }
                }
                map.put(new String(iArr10, 0, i27), Environment.getExternalStorageDirectory().getAbsolutePath());
                short sUU7 = (short) (Bf.UU() ^ (-8504));
                short sUU8 = (short) (Bf.UU() ^ (-9074));
                int[] iArr11 = new int["r\u0012xe[\u0013[\u001bp3p2A\u0001".length()];
                Xr xr11 = new Xr("r\u0012xe[\u0013[\u001bp3p2A\u0001");
                short s23 = 0;
                while (xr11.zm()) {
                    int iHm11 = xr11.hm();
                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                    int iBj8 = abstractC0283bUUU11.bj(iHm11);
                    short s24 = C0495yd.UU[s23 % C0495yd.UU.length];
                    int i34 = (s23 * sUU8) + sUU7;
                    iArr11[s23] = abstractC0283bUUU11.kj(iBj8 - ((s24 | i34) & ((~s24) | (~i34))));
                    int i35 = 1;
                    while (i35 != 0) {
                        int i36 = s23 ^ i35;
                        i35 = (s23 & i35) << 1;
                        s23 = i36 == true ? 1 : 0;
                    }
                }
                map.put(new String(iArr11, 0, s23), applicationContext.getExternalCacheDir().getAbsolutePath());
            } catch (NullPointerException unused) {
                int iUU27 = C0478xe.UU();
                String strUU = C0470xS.UU("Quysd\u0005z~\u0007", (short) (((~(-1653)) & iUU27) | ((~iUU27) & (-1653))));
                short sUU9 = (short) (C0478xe.UU() ^ (-13463));
                int iUU28 = C0478xe.UU();
                short s25 = (short) ((iUU28 | (-4476)) & ((~iUU28) | (~(-4476))));
                int[] iArr12 = new int["{0-\u001f-*\u001e*^3515%,+f=7+A-6:02=7~s8><;DyOK|QDE\u0001KI\u0004:9)\b6K^_\rAc_cSZY\u0015Cf\\^\u001ado\u001dmm".length()];
                Xr xr12 = new Xr("{0-\u001f-*\u001e*^3515%,+f=7+A-6:02=7~s8><;DyOK|QDE\u0001KI\u0004:9)\b6K^_\rAc_cSZY\u0015Cf\\^\u001ado\u001dmm");
                short s26 = 0;
                while (xr12.zm()) {
                    int iHm12 = xr12.hm();
                    AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                    int iBj9 = abstractC0283bUUU12.bj(iHm12) - (sUU9 + s26);
                    iArr12[s26] = abstractC0283bUUU12.kj((iBj9 & s25) + (iBj9 | s25));
                    int i37 = 1;
                    while (i37 != 0) {
                        int i38 = s26 ^ i37;
                        i37 = (s26 & i37) << 1;
                        s26 = i38 == true ? 1 : 0;
                    }
                }
                LOG.d(strUU, new String(iArr12, 0, s26));
            }
        }
        HashSet hashSet = new HashSet();
        for (String str6 : strArrSplit) {
            if (!hashSet.contains(str6)) {
                String str7 = (String) map.get(str6);
                int iUU29 = KK.UU();
                short s27 = (short) (((~(-19871)) & iUU29) | ((~iUU29) & (-19871)));
                int iUU30 = KK.UU();
                short s28 = (short) (((~(-12409)) & iUU30) | ((~iUU30) & (-12409)));
                int[] iArr13 = new int["\u001d\u0006zhJ^E=u".length()];
                Xr xr13 = new Xr("\u001d\u0006zhJ^E=u");
                short s29 = 0;
                while (xr13.zm()) {
                    int iHm13 = xr13.hm();
                    AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                    int iBj10 = abstractC0283bUUU13.bj(iHm13);
                    int i39 = s29 * s28;
                    iArr13[s29] = abstractC0283bUUU13.kj(((i39 | s27) & ((~i39) | (~s27))) + iBj10);
                    s29 = (s29 & 1) + (s29 | 1);
                }
                String str8 = new String(iArr13, 0, s29);
                if (str7 != null) {
                    File file3 = new File(str7);
                    if (file3.mkdirs() || file3.isDirectory()) {
                        registerFilesystem(new LocalFilesystem(str6, this.webView.getContext(), this.webView.getResourceApi(), file3));
                        hashSet.add(str6);
                    } else {
                        short sUU10 = (short) (Xe.UU() ^ (-23323));
                        int[] iArr14 = new int["wW\\\u0002\u00047A\u0017:+l\u001eEKJan7|0}\u0006dm\u000fT=\u0019**@(\u0013rx5\u0010p\\v)\u0014".length()];
                        Xr xr14 = new Xr("wW\\\u0002\u00047A\u0017:+l\u001eEKJan7|0}\u0006dm\u000fT=\u0019**@(\u0013rx5\u0010p\\v)\u0014");
                        int i40 = 0;
                        while (xr14.zm()) {
                            int iHm14 = xr14.hm();
                            AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                            int iBj11 = abstractC0283bUUU14.bj(iHm14);
                            short s30 = C0495yd.UU[i40 % C0495yd.UU.length];
                            short s31 = sUU10;
                            int i41 = i40;
                            while (i41 != 0) {
                                int i42 = s31 ^ i41;
                                i41 = (s31 & i41) << 1;
                                s31 = i42 == true ? 1 : 0;
                            }
                            iArr14[i40] = abstractC0283bUUU14.kj(iBj11 - (s30 ^ s31));
                            i40 = (i40 & 1) + (i40 | 1);
                        }
                        StringBuilder sbAppend4 = new StringBuilder(new String(iArr14, 0, i40)).append(str6);
                        int iUU31 = C0333iU.UU();
                        LOG.d(str8, sbAppend4.append(ServiceConnectionC0361kT.gU("BK>\u0011\b\u0005\u000b\n\u0002\u0006}", (short) (((~26739) & iUU31) | ((~iUU31) & 26739)))).toString());
                    }
                } else {
                    LOG.d(str8, C0317gZ.KU("6NQC@KBHBR<:t9KFC1n4680=B;;+2c,&&.3'#% ,rW", (short) (Bf.UU() ^ (-14108))) + str6);
                }
            }
        }
        if (filePlugin == null) {
            filePlugin = this;
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
        final PendingRequests.Request request;
        PendingRequests pendingRequests = this.pendingRequests;
        synchronized (pendingRequests) {
            request = pendingRequests.requests.get(i);
            pendingRequests.requests.remove(i);
        }
        if (request == null) {
            int iUU = C0478xe.UU();
            String strKU = C0470xS.kU("^\u0003\u0007\u0001q\u0012\b\f\u0014", (short) ((iUU | (-20065)) & ((~iUU) | (~(-20065)))));
            int iUU2 = Xe.UU();
            short s = (short) ((iUU2 | (-16343)) & ((~iUU2) | (~(-16343))));
            int iUU3 = Xe.UU();
            LOG.d(strKU, C0388nq.GU("Oa^_bn\\Z\u0015dXd^YbaV[Y\nLISRGEFM\u0001FNP|QIEGGNDtF8CF5BBl/:..", s, (short) ((iUU3 | (-25757)) & ((~iUU3) | (~(-25757))))));
            return;
        }
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (iArr[i2] == -1) {
                request.getCallbackContext().sendPluginResult(new PluginResult(PluginResult.Status.ERROR, SECURITY_ERR));
                return;
            }
            int i3 = 1;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
        }
        int i5 = request.action;
        if (i5 == 0) {
            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.27
                @Override // org.apache.cordova.file.FileUtils.FileOp
                public void run(JSONArray jSONArray) throws JSONException, FileExistsException, EncodingException, IOException, TypeMismatchException {
                    request.getCallbackContext().success(FileUtils.m2065$$Nest$mgetFile(FileUtils.this, jSONArray.getString(0), jSONArray.getString(1), jSONArray.optJSONObject(2), false));
                }
            }, request.getRawArgs(), request.getCallbackContext());
        } else if (i5 == 1) {
            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.29
                @Override // org.apache.cordova.file.FileUtils.FileOp
                public void run(JSONArray jSONArray) throws JSONException, NoModificationAllowedException, IOException {
                    request.getCallbackContext().sendPluginResult(new PluginResult(PluginResult.Status.OK, FileUtils.this.write(jSONArray.getString(0), jSONArray.getString(1), jSONArray.getInt(2), Boolean.valueOf(jSONArray.getBoolean(3)).booleanValue())));
                }
            }, request.getRawArgs(), request.getCallbackContext());
        } else {
            if (i5 != 2) {
                return;
            }
            threadhelper(new FileOp() { // from class: org.apache.cordova.file.FileUtils.28
                @Override // org.apache.cordova.file.FileUtils.FileOp
                public void run(JSONArray jSONArray) throws JSONException, FileExistsException, EncodingException, IOException, TypeMismatchException {
                    request.getCallbackContext().success(FileUtils.m2065$$Nest$mgetFile(FileUtils.this, jSONArray.getString(0), jSONArray.getString(1), jSONArray.optJSONObject(2), true));
                }
            }, request.getRawArgs(), request.getCallbackContext());
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00d8: INVOKE (r3 I:org.apache.cordova.CallbackContext), (r2 I:org.apache.cordova.PluginResult) VIRTUAL call: org.apache.cordova.CallbackContext.sendPluginResult(org.apache.cordova.PluginResult):void A[MD:(org.apache.cordova.PluginResult):void (m)], block:B:30:0x00cf */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00f2: INVOKE (r3 I:org.apache.cordova.CallbackContext), (r2 I:org.apache.cordova.PluginResult) VIRTUAL call: org.apache.cordova.CallbackContext.sendPluginResult(org.apache.cordova.PluginResult):void A[MD:(org.apache.cordova.PluginResult):void (m)], block:B:31:0x00dc */
    public void readFileAs(String str, int i, int i2, final CallbackContext callbackContext, final String str2, final int i3) throws IOException {
        CallbackContext callbackContextSendPluginResult;
        CallbackContext callbackContextSendPluginResult2;
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL == null) {
                int iUU = C0478xe.UU();
                throw new MalformedURLException(C0470xS.bU("\u001a<m8>DF4@A;;wA;I@ICQS\u0001HRV\u0005ZOQ\\\n@>9", (short) (((~(-4855)) & iUU) | ((~iUU) & (-4855)))));
            }
            long j = i;
            long j2 = i2;
            Filesystem.ReadFileCallback readFileCallback = new Filesystem.ReadFileCallback() { // from class: org.apache.cordova.file.FileUtils.26
                @Override // org.apache.cordova.file.Filesystem.ReadFileCallback
                public void handleData(InputStream inputStream, String str3) throws IOException {
                    PluginResult pluginResult;
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i4 = inputStream.read(bArr, 0, 8192);
                            if (i4 <= 0) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i4);
                            }
                        }
                        int i5 = i3;
                        if (i5 == 1) {
                            pluginResult = new PluginResult(PluginResult.Status.OK, byteArrayOutputStream.toString(str2));
                        } else if (i5 == 6) {
                            pluginResult = new PluginResult(PluginResult.Status.OK, byteArrayOutputStream.toByteArray());
                        } else if (i5 != 7) {
                            byte[] bArrEncode = Base64.encode(byteArrayOutputStream.toByteArray(), 2);
                            StringBuilder sb = new StringBuilder();
                            int iUU2 = ZK.UU();
                            StringBuilder sbAppend = sb.append(Lq.xU("\u0019@\u0002\u0013C", (short) ((iUU2 | 12441) & ((~iUU2) | (~12441))))).append(str3);
                            int iUU3 = C0478xe.UU();
                            short s = (short) ((iUU3 | (-24529)) & ((~iUU3) | (~(-24529))));
                            short sUU = (short) (C0478xe.UU() ^ (-20794));
                            int[] iArr = new int["2;\u001b$tkp\u0013".length()];
                            Xr xr = new Xr("2;\u001b$tkp\u0013");
                            short s2 = 0;
                            while (xr.zm()) {
                                int iHm = xr.hm();
                                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                int iBj = abstractC0283bUUU.bj(iHm);
                                short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                                int i6 = (s2 * sUU) + s;
                                iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i6) & s3) | ((~s3) & i6)));
                                int i7 = 1;
                                while (i7 != 0) {
                                    int i8 = s2 ^ i7;
                                    i7 = (s2 & i7) << 1;
                                    s2 = i8 == true ? 1 : 0;
                                }
                            }
                            pluginResult = new PluginResult(PluginResult.Status.OK, sbAppend.append(new String(iArr, 0, s2)).append(new String(bArrEncode, C0470xS.UU("mlG\\o`gh", (short) (C0478xe.UU() ^ (-28320))))).toString());
                        } else {
                            pluginResult = new PluginResult(PluginResult.Status.OK, byteArrayOutputStream.toByteArray(), true);
                        }
                        callbackContext.sendPluginResult(pluginResult);
                    } catch (IOException e) {
                        int iUU4 = qd.UU();
                        short s4 = (short) ((iUU4 | (-17841)) & ((~iUU4) | (~(-17841))));
                        int iUU5 = qd.UU();
                        short s5 = (short) (((~(-22518)) & iUU5) | ((~iUU5) & (-22518)));
                        int[] iArr2 = new int["\\\u0001\u0005~o\u0010\u0006\n\u0012".length()];
                        Xr xr2 = new Xr("\\\u0001\u0005~o\u0010\u0006\n\u0012");
                        int i9 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[i9] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (s4 + i9)) + s5);
                            i9++;
                        }
                        LOG.d(new String(iArr2, 0, i9), e.getLocalizedMessage());
                        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, FileUtils.NOT_READABLE_ERR));
                    }
                }
            };
            CordovaResourceApi.OpenForReadResult openForReadResultOpenForRead = filesystemFilesystemForURL.resourceApi.openForRead(filesystemFilesystemForURL.toNativeUri(localFilesystemURL));
            if (j2 < 0) {
                j2 = openForReadResultOpenForRead.length;
            }
            long j3 = j2 - j;
            if (j > 0) {
                try {
                    openForReadResultOpenForRead.inputStream.skip(j);
                } catch (Throwable th) {
                    openForReadResultOpenForRead.inputStream.close();
                    throw th;
                }
            }
            InputStream limitedInputStream = openForReadResultOpenForRead.inputStream;
            if (j2 < openForReadResultOpenForRead.length) {
                limitedInputStream = filesystemFilesystemForURL.new LimitedInputStream(limitedInputStream, j3);
            }
            readFileCallback.handleData(limitedInputStream, openForReadResultOpenForRead.mimeType);
            openForReadResultOpenForRead.inputStream.close();
        } catch (FileNotFoundException unused) {
            callbackContextSendPluginResult2.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, NOT_FOUND_ERR));
        } catch (IOException e) {
            int iUU2 = qd.UU();
            short s = (short) ((iUU2 | (-8491)) & ((~iUU2) | (~(-8491))));
            int iUU3 = qd.UU();
            short s2 = (short) ((iUU3 | (-17573)) & ((~iUU3) | (~(-17573))));
            int[] iArr = new int["q}[8$w!wE".length()];
            Xr xr = new Xr("q}[8$w!wE");
            int i4 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[i4 % C0495yd.UU.length];
                short s4 = s;
                int i5 = s;
                while (i5 != 0) {
                    int i6 = s4 ^ i5;
                    i5 = (s4 & i5) << 1;
                    s4 = i6 == true ? 1 : 0;
                }
                int i7 = s3 ^ (s4 + (i4 * s2));
                iArr[i4] = abstractC0283bUUU.kj((i7 & iBj) + (i7 | iBj));
                i4++;
            }
            LOG.d(new String(iArr, 0, i4), e.getLocalizedMessage());
            callbackContextSendPluginResult.sendPluginResult(new PluginResult(PluginResult.Status.IO_EXCEPTION, NOT_READABLE_ERR));
        } catch (IllegalArgumentException e2) {
            MalformedURLException malformedURLException = new MalformedURLException(uq.vU("n\t\n}\u0001\u000e\u0003\u000bz\rtt5||\u0001\u000f\u001e!\u001c\"\u0014\u0019Lvtk", (short) (KK.UU() ^ (-19198))));
            malformedURLException.initCause(e2);
            throw malformedURLException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v57, types: [int] */
    protected void registerExtraFileSystems(String[] strArr, HashMap<String, String> map) {
        HashSet hashSet = new HashSet();
        int length = strArr.length;
        for (int i = 0; i < length; i = (i & 1) + (i | 1)) {
            String str = strArr[i];
            if (!hashSet.contains(str)) {
                String str2 = map.get(str);
                int iUU = KK.UU();
                short s = (short) (((~(-4235)) & iUU) | ((~iUU) & (-4235)));
                int iUU2 = KK.UU();
                short s2 = (short) (((~(-28416)) & iUU2) | ((~iUU2) & (-28416)));
                int[] iArr = new int["~]\u0012<\u0016'O\f\u0005".length()];
                Xr xr = new Xr("~]\u0012<\u0016'O\f\u0005");
                short s3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s3 * s2;
                    iArr[s3] = abstractC0283bUUU.kj(iBj - (((~s) & i2) | ((~i2) & s)));
                    s3 = (s3 & 1) + (s3 | 1);
                }
                String str3 = new String(iArr, 0, s3);
                if (str2 != null) {
                    File file = new File(str2);
                    if (file.mkdirs() || file.isDirectory()) {
                        registerFilesystem(new LocalFilesystem(str, this.webView.getContext(), this.webView.getResourceApi(), file));
                        hashSet.add(str);
                    } else {
                        int iUU3 = C0333iU.UU();
                        short s4 = (short) (((~19700) & iUU3) | ((~iUU3) & 19700));
                        int iUU4 = C0333iU.UU();
                        short s5 = (short) ((iUU4 | 21066) & ((~iUU4) | (~21066)));
                        int[] iArr2 = new int["Xrfhsm)~z,p\u0001tq\u0006w3\u0007\u0005\u0006\f8}\u0004\u000e<\u0004\u000e\u0012@\b\f\u0010\n\u0019 \u001b\u001d\u000f\u0018KN".length()];
                        Xr xr2 = new Xr("Xrfhsm)~z,p\u0001tq\u0006w3\u0007\u0005\u0006\f8}\u0004\u000e<\u0004\u000e\u0012@\b\f\u0010\n\u0019 \u001b\u001d\u000f\u0018KN");
                        int i3 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            short s6 = s4;
                            int i4 = i3;
                            while (i4 != 0) {
                                int i5 = s6 ^ i4;
                                i4 = (s6 & i4) << 1;
                                s6 = i5 == true ? 1 : 0;
                            }
                            iArr2[i3] = abstractC0283bUUU2.kj((iBj2 - s6) - s5);
                            i3++;
                        }
                        StringBuilder sbAppend = new StringBuilder(new String(iArr2, 0, i3)).append(str);
                        int iUU5 = Xe.UU();
                        LOG.d(str3, sbAppend.append(QS.PU("PYL\u001f\u0016\u0013\u0019\u0018\u0010\u0014\f", (short) (((~(-17896)) & iUU5) | ((~iUU5) & (-17896))))).toString());
                    }
                } else {
                    int iUU6 = C0333iU.UU();
                    short s7 = (short) ((iUU6 | 22590) & ((~iUU6) | (~22590)));
                    int[] iArr3 = new int["nAs\u0006\r^B\t[o\\u|8_t \u001d\u0013a\u001cFak\u0019?]w5V\fa:\"/nJ).)l+".length()];
                    Xr xr3 = new Xr("nAs\u0006\r^B\t[o\\u|8_t \u001d\u0013a\u001cFak\u0019?]w5V\fa:\"/nJ).)l+");
                    short s8 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                        short s10 = s7;
                        int i6 = s7;
                        while (i6 != 0) {
                            int i7 = s10 ^ i6;
                            i6 = (s10 & i6) << 1;
                            s10 = i7 == true ? 1 : 0;
                        }
                        iArr3[s8] = abstractC0283bUUU3.kj((s9 ^ (s10 + s8)) + iBj3);
                        int i8 = 1;
                        while (i8 != 0) {
                            int i9 = s8 ^ i8;
                            i8 = (s8 & i8) << 1;
                            s8 = i9 == true ? 1 : 0;
                        }
                    }
                    LOG.d(str3, new String(iArr3, 0, s8) + str);
                }
            }
        }
    }

    public void registerFilesystem(Filesystem filesystem) {
        if (filesystem == null || filesystemForName(filesystem.name) != null) {
            return;
        }
        this.filesystems.add(filesystem);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public Uri remapUri(Uri uri) {
        int iUU = ZK.UU();
        short s = (short) ((iUU | 14588) & ((~iUU) | (~14588)));
        int iUU2 = ZK.UU();
        short s2 = (short) ((iUU2 | 10887) & ((~iUU2) | (~10887)));
        int[] iArr = new int["X:\\^M;w".length()];
        Xr xr = new Xr("X:\\^M;w");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = i * s2;
            int i3 = (i2 & s) + (i2 | s);
            iArr[i] = abstractC0283bUUU.kj(iBj - (((~i3) & s3) | ((~s3) & i3)));
            i++;
        }
        String str = new String(iArr, 0, i);
        int iUU3 = C0333iU.UU();
        if (!C0470xS.UU("BDWHLPJ", (short) ((iUU3 | 17054) & ((~iUU3) | (~17054)))).equals(uri.getScheme())) {
            return null;
        }
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(uri);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL != null && filesystemFilesystemForURL.filesystemPathForURL(localFilesystemURL) != null) {
                return Uri.parse(str + filesystemFilesystemForURL.filesystemPathForURL(localFilesystemURL));
            }
        } catch (IllegalArgumentException unused) {
        }
        return null;
    }

    public LocalFilesystemURL resolveNativeUri(Uri uri) {
        Iterator<Filesystem> it2 = this.filesystems.iterator();
        LocalFilesystemURL localFilesystemURL = null;
        while (it2.hasNext()) {
            LocalFilesystemURL localUri = it2.next().toLocalUri(uri);
            if (localUri != null && (localFilesystemURL == null || localUri.uri.toString().length() < localFilesystemURL.toString().length())) {
                localFilesystemURL = localUri;
            }
        }
        return localFilesystemURL;
    }

    public long write(String str, String str2, int i, boolean z) throws NoModificationAllowedException, IOException {
        try {
            LocalFilesystemURL localFilesystemURL = LocalFilesystemURL.parse(str);
            Filesystem filesystemFilesystemForURL = filesystemForURL(localFilesystemURL);
            if (filesystemFilesystemForURL == null) {
                int iUU = KK.UU();
                throw new MalformedURLException(C0520zr.VU("L=\u007fe3j;!P\u0015\f-\u0015oT\bTV\u0018\u0019^kHQd:-o\u000bc_yZ7", (short) (((~(-8469)) & iUU) | ((~iUU) & (-8469)))));
            }
            long jWriteToFileAtURL = filesystemFilesystemForURL.writeToFileAtURL(localFilesystemURL, str2, i, z);
            int iUU2 = C0333iU.UU();
            short s = (short) (((~18762) & iUU2) | ((~iUU2) & 18762));
            int iUU3 = C0333iU.UU();
            short s2 = (short) ((iUU3 | 1647) & ((~iUU3) | (~1647)));
            int[] iArr = new int["\u0013\u0005\u0014\u0016".length()];
            Xr xr = new Xr("\u0013\u0005\u0014\u0016");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & i2) + (s | i2))) + s2);
                i2++;
            }
            String str3 = new String(iArr, 0, i2);
            StringBuilder sbAppend = new StringBuilder().append(str);
            int iUU4 = C0478xe.UU();
            short s3 = (short) ((iUU4 | (-12522)) & ((~iUU4) | (~(-12522))));
            int iUU5 = C0478xe.UU();
            LOG.d(str3, sbAppend.append(TL.JU("\u0015g", s3, (short) (((~(-28054)) & iUU5) | ((~iUU5) & (-28054))))).append(jWriteToFileAtURL).toString());
            return jWriteToFileAtURL;
        } catch (IllegalArgumentException e) {
            int iUU6 = C0333iU.UU();
            short s4 = (short) (((~12248) & iUU6) | ((~iUU6) & 12248));
            int[] iArr2 = new int["p\t\f}z\u0006|\u0003|\rvt/tvxp}\u0003{{kr$XTM".length()];
            Xr xr2 = new Xr("p\t\f}z\u0006|\u0003|\rvt/tvxp}\u0003{{kr$XTM");
            int i3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i3] = abstractC0283bUUU2.kj((s4 & i3) + (s4 | i3) + abstractC0283bUUU2.bj(iHm2));
                i3++;
            }
            MalformedURLException malformedURLException = new MalformedURLException(new String(iArr2, 0, i3));
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }
}
