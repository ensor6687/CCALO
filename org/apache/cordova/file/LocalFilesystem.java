package org.apache.cordova.file;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import org.apache.commons.io.IOUtils;
import org.apache.cordova.CordovaResourceApi;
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
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class LocalFilesystem extends Filesystem {
    public final Context context;

    public LocalFilesystem(String str, Context context, CordovaResourceApi cordovaResourceApi, File file) {
        super(Uri.fromFile(file).buildUpon().appendEncodedPath("").build(), str, cordovaResourceApi);
        this.context = context;
    }

    private void broadcastNewFile(Uri uri) {
        this.context.sendBroadcast(new Intent(C0317gZ.KU("t\u0001u\u0003~wq:tx}muz3efvjom,JA?C:WJ96BA7COB1.:J024,", (short) (C0478xe.UU() ^ (-10113))), uri));
    }

    private void copyDirectory(Filesystem filesystem, LocalFilesystemURL localFilesystemURL, File file, boolean z) throws InvalidModificationException, FileExistsException, NoModificationAllowedException, IOException {
        String strFilesystemPathForURL;
        int iUU = ZK.UU();
        short s = (short) (((~16804) & iUU) | ((~iUU) & 16804));
        int[] iArr = new int["\b\u000e\u0014\b\u0003\u0015\r\u0011%L\u0013\u001eG\u0017\u0015\u001b3y~\u0003\u0004\n".length()];
        Xr xr = new Xr("\b\u000e\u0014\b\u0003\u0015\r\u0011%L\u0013\u001eG\u0017\u0015\u001b3y~\u0003\u0004\n");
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
        String str = new String(iArr, 0, s2);
        if (z && (strFilesystemPathForURL = filesystem.filesystemPathForURL(localFilesystemURL)) != null) {
            File file2 = new File(strFilesystemPathForURL);
            if (file.exists()) {
                if (file.list().length > 0) {
                    throw new InvalidModificationException(str);
                }
                file.delete();
            }
            if (file2.renameTo(file)) {
                return;
            }
        }
        if (file.exists()) {
            if (file.list().length > 0) {
                throw new InvalidModificationException(str);
            }
        } else if (!file.mkdir()) {
            throw new NoModificationAllowedException(C0290cX.uU("[\u0007\f\u0002x\u00029\u00060r\u0001rm\u007fo)|ok%hhuuim_qejh\u0019\\`hZWgaci", (short) (KK.UU() ^ (-13779)), (short) (KK.UU() ^ (-6967))));
        }
        for (LocalFilesystemURL localFilesystemURL2 : filesystem.listChildren(localFilesystemURL)) {
            File file3 = new File(file, new File(localFilesystemURL2.path).getName());
            if (localFilesystemURL2.isDirectory) {
                copyDirectory(filesystem, localFilesystemURL2, file3, false);
            } else {
                copyFile(filesystem, localFilesystemURL2, file3, false);
            }
        }
        if (z) {
            filesystem.recursiveRemoveFileAtLocalURL(localFilesystemURL);
        }
    }

    private void copyFile(Filesystem filesystem, LocalFilesystemURL localFilesystemURL, File file, boolean z) throws InvalidModificationException, NoModificationAllowedException, IOException {
        String strFilesystemPathForURL;
        if (z && (strFilesystemPathForURL = filesystem.filesystemPathForURL(localFilesystemURL)) != null && new File(strFilesystemPathForURL).renameTo(file)) {
            return;
        }
        CordovaResourceApi.OpenForReadResult openForReadResultOpenForRead = this.resourceApi.openForRead(filesystem.toNativeUri(localFilesystemURL));
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            InputStream inputStream = openForReadResultOpenForRead.inputStream;
            if ((inputStream instanceof FileInputStream) && (fileOutputStream instanceof FileOutputStream)) {
                FileChannel channel = ((FileInputStream) openForReadResultOpenForRead.inputStream).getChannel();
                FileChannel channel2 = fileOutputStream.getChannel();
                long j = openForReadResultOpenForRead.length;
                channel.position(openForReadResultOpenForRead.assetFd != null ? openForReadResultOpenForRead.assetFd.getStartOffset() : 0L);
                channel2.transferFrom(channel, 0L, j);
            } else {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStream.read(bArr, 0, 8192);
                    if (i <= 0) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
            }
            if (z) {
                filesystem.removeFileAtLocalURL(localFilesystemURL);
            }
        } finally {
            openForReadResultOpenForRead.inputStream.close();
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        }
    }

    private static void copyResource(CordovaResourceApi.OpenForReadResult openForReadResult, OutputStream outputStream) throws IOException {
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

    private String fullPathForFilesystemPath(String str) {
        if (str == null || !str.startsWith(this.rootUri.getPath())) {
            return null;
        }
        return str.substring(this.rootUri.getPath().length() - 1);
    }

    private boolean isPublicDirectory(String str) {
        for (File file : this.context.getExternalMediaDirs()) {
            if (file != null && str.startsWith(file.getAbsolutePath())) {
                return true;
            }
        }
        return str.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath());
    }

    @Override // org.apache.cordova.file.Filesystem
    public LocalFilesystemURL URLforFilesystemPath(String str) {
        return localUrlforFullPath(fullPathForFilesystemPath(str));
    }

    @Override // org.apache.cordova.file.Filesystem
    public boolean canRemoveFileAtLocalURL(LocalFilesystemURL localFilesystemURL) {
        return new File(filesystemPathForURL(localFilesystemURL)).exists();
    }

    @Override // org.apache.cordova.file.Filesystem
    public JSONObject copyFileToURL(LocalFilesystemURL localFilesystemURL, String str, Filesystem filesystem, LocalFilesystemURL localFilesystemURL2, boolean z) throws JSONException, InvalidModificationException, FileExistsException, NoModificationAllowedException, IOException {
        if (!new File(filesystemPathForURL(localFilesystemURL)).exists()) {
            int iUU = KK.UU();
            throw new FileNotFoundException(LK.qU("\"Ft;@I\u007f\u000e,^&\u001c7ZxRRcURDh\u0007!S", (short) (((~(-21177)) & iUU) | ((~iUU) & (-21177))), (short) (KK.UU() ^ (-6655))));
        }
        LocalFilesystemURL localFilesystemURLMakeDestinationURL = makeDestinationURL(str, localFilesystemURL2, localFilesystemURL, localFilesystemURL2.isDirectory);
        Uri nativeUri = toNativeUri(localFilesystemURLMakeDestinationURL);
        Uri nativeUri2 = filesystem.toNativeUri(localFilesystemURL2);
        if (nativeUri.equals(nativeUri2)) {
            throw new InvalidModificationException(uq.vU("Rq\u007f9\u007f,p}\b\u00129\n\u0002\t\u00056httggb", (short) (C0478xe.UU() ^ (-1133))));
        }
        if (z && !filesystem.canRemoveFileAtLocalURL(localFilesystemURL2)) {
            int iUU2 = Xe.UU();
            throw new InvalidModificationException(C0470xS.kU("\t&-+\u001d [\u0012\u0010\u000b_*5b6*'+t887Elu21?@BHtCFN>\u0003", (short) (((~(-22974)) & iUU2) | ((~iUU2) & (-22974)))));
        }
        File file = new File(nativeUri.getPath());
        if (file.exists()) {
            if (!localFilesystemURL2.isDirectory && file.isDirectory()) {
                short sUU = (short) (Bf.UU() ^ (-14157));
                short sUU2 = (short) (Bf.UU() ^ (-10463));
                int[] iArr = new int["\u00185AxEo2==Ey78>,e&c)+-%^2,[\u001c(X\u001d/\u001f((\u001c \u0018O\u0013\u0017\u001f\u0011\u000e\u001e\u0018\u001a ".length()];
                Xr xr = new Xr("\u00185AxEo2==Ey78>,e&c)+-%^2,[\u001c(X\u001d/\u001f((\u001c \u0018O\u0013\u0017\u001f\u0011\u000e\u001e\u0018\u001a ");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i] = abstractC0283bUUU.kj(sUU + i + abstractC0283bUUU.bj(iHm) + sUU2);
                    i++;
                }
                throw new InvalidModificationException(new String(iArr, 0, i));
            }
            if (localFilesystemURL2.isDirectory && file.isFile()) {
                throw new InvalidModificationException(C0470xS.bU("q\u0011\u001fX'S\u0018%'1g'*2\"] _%+5)(:6:Bi?;l/=o6J<GI?E?x@DHB", (short) (ZK.UU() ^ 14555)));
            }
        }
        if (!localFilesystemURL2.isDirectory) {
            copyFile(filesystem, localFilesystemURL2, file, z);
        } else {
            if (nativeUri.toString().startsWith(nativeUri2.toString() + IOUtils.DIR_SEPARATOR_UNIX)) {
                throw new InvalidModificationException(XW.jU("rykx(n\u0011x{_]\u0013\u001d\\$'\u0007p\"\u0016\u001f{[Bo&Y|\u001c\u0015;K", (short) (GZ.UU() ^ 29631), (short) (GZ.UU() ^ 19277)));
            }
            copyDirectory(filesystem, localFilesystemURL2, file, z);
        }
        return makeEntryForURL(localFilesystemURLMakeDestinationURL);
    }

    @Override // org.apache.cordova.file.Filesystem
    public boolean exists(LocalFilesystemURL localFilesystemURL) {
        return new File(filesystemPathForURL(localFilesystemURL)).exists();
    }

    public String filesystemPathForFullPath(String str) {
        return new File(this.rootUri.getPath(), str).toString();
    }

    @Override // org.apache.cordova.file.Filesystem
    public String filesystemPathForURL(LocalFilesystemURL localFilesystemURL) {
        return new File(this.rootUri.getPath(), localFilesystemURL.path).toString();
    }

    @Override // org.apache.cordova.file.Filesystem
    public JSONObject getFileForLocalURL(LocalFilesystemURL localFilesystemURL, String str, JSONObject jSONObject, boolean z) throws JSONException, FileExistsException, EncodingException, IOException, TypeMismatchException {
        boolean zOptBoolean;
        if (jSONObject != null) {
            short sUU = (short) (KK.UU() ^ (-9211));
            int iUU = KK.UU();
            boolean zOptBoolean2 = jSONObject.optBoolean(C0368kv.BU("VfZWk]", sUU, (short) ((iUU | (-32083)) & ((~iUU) | (~(-32083))))));
            zOptBoolean = zOptBoolean2 ? jSONObject.optBoolean(QS.PU("0B,4<9.:(", (short) (ZK.UU() ^ 7032))) : false;
            z = zOptBoolean2;
        } else {
            zOptBoolean = false;
        }
        short sUU2 = (short) (Bf.UU() ^ (-10521));
        int[] iArr = new int["9".length()];
        Xr xr = new Xr("9");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (sUU2 & sUU2) + (sUU2 | sUU2);
            int i3 = (i2 & i) + (i2 | i);
            iArr[i] = abstractC0283bUUU.kj(((s | i3) & ((~s) | (~i3))) + iBj);
            i = (i & 1) + (i | 1);
        }
        if (str.contains(new String(iArr, 0, i))) {
            throw new EncodingException(C0317gZ.KU("\u0017**3^.\u001e0#Y!\u0019*U\u0016\"R\u001b\u001f&\u0010\u001a\u0016\u0010JKbIF\u000f\u0013C\f\u0016N", (short) (qd.UU() ^ (-19714))));
        }
        int iUU2 = qd.UU();
        short s2 = (short) ((iUU2 | (-4262)) & ((~iUU2) | (~(-4262))));
        short sUU3 = (short) (qd.UU() ^ (-18310));
        int[] iArr2 = new int["8".length()];
        Xr xr2 = new Xr("8");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i4 = (s3 * sUU3) + s2;
            iArr2[s3] = abstractC0283bUUU2.kj(iBj2 - (((~i4) & s4) | ((~s4) & i4)));
            int i5 = 1;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr2, 0, s3);
        if (z && !str.endsWith(str2)) {
            str = str + str2;
        }
        LocalFilesystemURL localFilesystemURLLocalUrlforFullPath = str.startsWith(str2) ? localUrlforFullPath(normalizePath(str)) : localUrlforFullPath(normalizePath(localFilesystemURL.path + str2 + str));
        File file = new File(filesystemPathForURL(localFilesystemURLLocalUrlforFullPath));
        if (z) {
            if (zOptBoolean && file.exists()) {
                int iUU3 = Bf.UU();
                throw new FileExistsException(C0470xS.UU("[k_\\pb-dxdnxwn|l(oktx\u0001", (short) ((iUU3 | (-15116)) & ((~iUU3) | (~(-15116))))));
            }
            if (z) {
                file.mkdir();
            } else {
                file.createNewFile();
            }
            if (!file.exists()) {
                int iUU4 = C0478xe.UU();
                short s5 = (short) (((~(-20763)) & iUU4) | ((~iUU4) & (-20763)));
                int iUU5 = C0478xe.UU();
                throw new FileExistsException(ServiceConnectionC0361kT.XU("gwkh|n*qmvz\u0003", s5, (short) ((iUU5 | (-30697)) & ((~iUU5) | (~(-30697))))));
            }
        } else {
            if (!file.exists()) {
                int iUU6 = Bf.UU();
                short s6 = (short) ((iUU6 | (-11908)) & ((~iUU6) | (~(-11908))));
                int[] iArr3 = new int["&\u0016(\u001bQ\u0015\u001f\u0014!L\u001a\u001a\u001eH\r\u001f\u000f\u0018\u0018".length()];
                Xr xr3 = new Xr("&\u0016(\u001bQ\u0015\u001f\u0014!L\u001a\u001a\u001eH\r\u001f\u000f\u0018\u0018");
                int i7 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s7 = s6;
                    int i8 = i7;
                    while (i8 != 0) {
                        int i9 = s7 ^ i8;
                        i8 = (s7 & i8) << 1;
                        s7 = i9 == true ? 1 : 0;
                    }
                    iArr3[i7] = abstractC0283bUUU3.kj((s7 & iBj3) + (s7 | iBj3));
                    int i10 = 1;
                    while (i10 != 0) {
                        int i11 = i7 ^ i10;
                        i10 = (i7 & i10) << 1;
                        i7 = i11;
                    }
                }
                throw new FileNotFoundException(new String(iArr3, 0, i7));
            }
            if (z) {
                if (file.isFile()) {
                    short sUU4 = (short) (C0478xe.UU() ^ (-4246));
                    int iUU7 = C0478xe.UU();
                    throw new TypeMismatchException(TL.JU("0\u0013_%\u000eD)\u00110\u001d\u000fmJ\u0002.\u0011\r?dE:\u0019}17/,xk", sUU4, (short) ((iUU7 | (-16831)) & ((~iUU7) | (~(-16831))))));
                }
            } else if (file.isDirectory()) {
                int iUU8 = ZK.UU();
                short s8 = (short) ((iUU8 | 32623) & ((~iUU8) | (~32623)));
                int[] iArr4 = new int["c\"CWoVE<n&`P,gbuZI=%lnZh)i\rpq\u001e#~iO".length()];
                Xr xr4 = new Xr("c\"CWoVE<n&`P,gbuZI=%lnZh)i\rpq\u001e#~iO");
                int i12 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    short s9 = C0495yd.UU[i12 % C0495yd.UU.length];
                    int i13 = s8 + i12;
                    iArr4[i12] = abstractC0283bUUU4.kj(iBj4 - ((s9 | i13) & ((~s9) | (~i13))));
                    i12++;
                }
                throw new TypeMismatchException(new String(iArr4, 0, i12));
            }
        }
        return makeEntryForURL(localFilesystemURLLocalUrlforFullPath);
    }

    @Override // org.apache.cordova.file.Filesystem
    public JSONObject getFileMetadataForLocalURL(LocalFilesystemURL localFilesystemURL) throws JSONException, FileNotFoundException {
        File file = new File(filesystemPathForURL(localFilesystemURL));
        if (!file.exists()) {
            int iUU = ZK.UU();
            short s = (short) (((~29151) & iUU) | ((~iUU) & 29151));
            short sUU = (short) (ZK.UU() ^ 30274);
            int[] iArr = new int["y8e\bU\u0003\u0007J".length()];
            Xr xr = new Xr("y8e\bU\u0003\u0007J");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i % C0495yd.UU.length];
                short s3 = s;
                int i2 = s;
                while (i2 != 0) {
                    int i3 = s3 ^ i2;
                    i2 = (s3 & i2) << 1;
                    s3 = i3 == true ? 1 : 0;
                }
                int i4 = i * sUU;
                while (i4 != 0) {
                    int i5 = s3 ^ i4;
                    i4 = (s3 & i4) << 1;
                    s3 = i5 == true ? 1 : 0;
                }
                int i6 = (s2 | s3) & ((~s2) | (~s3));
                while (iBj != 0) {
                    int i7 = i6 ^ iBj;
                    iBj = (i6 & iBj) << 1;
                    i6 = i7;
                }
                iArr[i] = abstractC0283bUUU.kj(i6);
                i++;
            }
            StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, i)).append(localFilesystemURL.uri);
            int iUU2 = Xe.UU();
            throw new FileNotFoundException(sbAppend.append(uq.vU("%jvm|*y{q\u001edxjuw2", (short) ((iUU2 | (-13223)) & ((~iUU2) | (~(-13223)))))).toString());
        }
        JSONObject jSONObject = new JSONObject();
        int iUU3 = GZ.UU();
        short s4 = (short) (((~11195) & iUU3) | ((~iUU3) & 11195));
        int[] iArr2 = new int[">3C-".length()];
        Xr xr2 = new Xr(">3C-");
        int i8 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i9 = ((~i8) & s4) | ((~s4) & i8);
            while (iBj2 != 0) {
                int i10 = i9 ^ iBj2;
                iBj2 = (i9 & iBj2) << 1;
                i9 = i10;
            }
            iArr2[i8] = abstractC0283bUUU2.kj(i9);
            i8++;
        }
        try {
            jSONObject.put(new String(iArr2, 0, i8), file.isDirectory() ? 0L : file.length());
            int iUU4 = C0478xe.UU();
            short s5 = (short) ((iUU4 | (-657)) & ((~iUU4) | (~(-657))));
            int iUU5 = C0478xe.UU();
            short s6 = (short) (((~(-7939)) & iUU5) | ((~iUU5) & (-7939)));
            int[] iArr3 = new int["[_UI".length()];
            Xr xr3 = new Xr("[_UI");
            int i11 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                int i12 = (s5 & i11) + (s5 | i11);
                iArr3[i11] = abstractC0283bUUU3.kj(((i12 & iBj3) + (i12 | iBj3)) - s6);
                i11++;
            }
            jSONObject.put(new String(iArr3, 0, i11), this.resourceApi.getMimeType(Uri.fromFile(file)));
            jSONObject.put(C0470xS.kU("!\u0015\"\u001b", (short) (C0333iU.UU() ^ 29791)), file.getName());
            short sUU2 = (short) (Xe.UU() ^ (-19968));
            int iUU6 = Xe.UU();
            jSONObject.put(C0388nq.GU("#1'&\t\u0019+\u001e", sUU2, (short) (((~(-7297)) & iUU6) | ((~iUU6) & (-7297)))), localFilesystemURL.path);
            int iUU7 = KK.UU();
            jSONObject.put(C0470xS.bU("katvPsiomqnnOm\u0002s", (short) (((~(-22945)) & iUU7) | ((~iUU7) & (-22945)))), file.lastModified());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // org.apache.cordova.file.Filesystem
    public long getFreeSpaceInBytes() {
        return DirectoryManager.getFreeSpaceInBytes(this.rootUri.getPath());
    }

    @Override // org.apache.cordova.file.Filesystem
    public LocalFilesystemURL[] listChildren(LocalFilesystemURL localFilesystemURL) throws FileNotFoundException {
        File file = new File(filesystemPathForURL(localFilesystemURL));
        if (!file.exists()) {
            throw new FileNotFoundException();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        LocalFilesystemURL[] localFilesystemURLArr = new LocalFilesystemURL[fileArrListFiles.length];
        for (int i = 0; i < fileArrListFiles.length; i = (i & 1) + (i | 1)) {
            localFilesystemURLArr[i] = URLforFilesystemPath(fileArrListFiles[i].getPath());
        }
        return localFilesystemURLArr;
    }

    @Override // org.apache.cordova.file.Filesystem
    public boolean recursiveRemoveFileAtLocalURL(LocalFilesystemURL localFilesystemURL) throws FileExistsException {
        return removeDirRecursively(new File(filesystemPathForURL(localFilesystemURL)));
    }

    protected boolean removeDirRecursively(File file) throws FileExistsException {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                removeDirRecursively(file2);
            }
        }
        if (file.delete()) {
            return true;
        }
        short sUU = (short) (KK.UU() ^ (-21928));
        short sUU2 = (short) (KK.UU() ^ (-11653));
        int[] iArr = new int["$\u0005_+x\t\fb<<U\fg5\u001a_h$".length()];
        Xr xr = new Xr("$\u0005_+x\t\fb<<U\fg5\u001a_h$");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s * sUU2;
            iArr[s] = abstractC0283bUUU.kj(iBj - (((~sUU) & i) | ((~i) & sUU)));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
        }
        throw new FileExistsException(new String(iArr, 0, s) + file.getName());
    }

    @Override // org.apache.cordova.file.Filesystem
    public boolean removeFileAtLocalURL(LocalFilesystemURL localFilesystemURL) throws InvalidModificationException {
        File file = new File(filesystemPathForURL(localFilesystemURL));
        if (!file.isDirectory() || file.list().length <= 0) {
            return file.delete();
        }
        short sUU = (short) (C0333iU.UU() ^ 28175);
        int iUU = C0333iU.UU();
        short s = (short) (((~30416) & iUU) | ((~iUU) & 30416));
        int[] iArr = new int["1HOz?>L\u0006T\u0001FHPJZL\bJ\nOU_SRd`dl\u0014i^Xl\u0019cn\u001ckms fosx~4".length()];
        Xr xr = new Xr("1HOz?>L\u0006T\u0001FHPJZL\bJ\nOU_SRd`dl\u0014i^Xl\u0019cn\u001ckms fosx~4");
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
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        throw new InvalidModificationException(new String(iArr, 0, i));
    }

    @Override // org.apache.cordova.file.Filesystem
    public LocalFilesystemURL toLocalUri(Uri uri) {
        short sUU = (short) (qd.UU() ^ (-27288));
        int[] iArr = new int["dfh`".length()];
        Xr xr = new Xr("dfh`");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i2 = (sUU & sUU) + (sUU | sUU);
            iArr[i] = abstractC0283bUUU.kj((i2 & sUU) + (i2 | sUU) + i + abstractC0283bUUU.bj(iHm));
            i = (i & 1) + (i | 1);
        }
        if (!new String(iArr, 0, i).equals(uri.getScheme())) {
            return null;
        }
        File file = new File(uri.getPath());
        Uri uriFromFile = Uri.fromFile(file);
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
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 4717) & ((~iUU) | (~4717)));
        int[] iArr2 = new int["Jz\u0001NC$7".length()];
        Xr xr2 = new Xr("Jz\u0001NC$7");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s2 = C0495yd.UU[i3 % C0495yd.UU.length];
            int i4 = (s & s) + (s | s);
            int i5 = (i4 & i3) + (i4 | i3);
            int i6 = (s2 | i5) & ((~s2) | (~i5));
            while (iBj != 0) {
                int i7 = i6 ^ iBj;
                iBj = (i6 & iBj) << 1;
                i6 = i7;
            }
            iArr2[i3] = abstractC0283bUUU2.kj(i6);
            i3 = (i3 & 1) + (i3 | 1);
        }
        Uri.Builder builderPath = builder.scheme(new String(iArr2, 0, i3)).authority(LX.pU("#0.<\u0015\u001b*fd", (short) (C0478xe.UU() ^ (-13412)), (short) (C0478xe.UU() ^ (-7434)))).path(this.name);
        if (!strSubstring2.isEmpty()) {
            builderPath.appendEncodedPath(strSubstring2);
        }
        if (file.isDirectory()) {
            builderPath.appendEncodedPath("");
        }
        return LocalFilesystemURL.parse(builderPath.build());
    }

    @Override // org.apache.cordova.file.Filesystem
    public Uri toNativeUri(LocalFilesystemURL localFilesystemURL) {
        return nativeUriForFullPath(localFilesystemURL.path);
    }

    @Override // org.apache.cordova.file.Filesystem
    public long truncateFileAtURL(LocalFilesystemURL localFilesystemURL, long j) throws IOException {
        if (!new File(filesystemPathForURL(localFilesystemURL)).exists()) {
            int iUU = Bf.UU();
            short s = (short) ((iUU | (-13193)) & ((~iUU) | (~(-13193))));
            int iUU2 = Bf.UU();
            StringBuilder sbAppend = new StringBuilder(ServiceConnectionC0361kT.XU("q\u0016\u001a\u0014O\u0012&R", s, (short) (((~(-32185)) & iUU2) | ((~iUU2) & (-32185))))).append(localFilesystemURL.uri);
            int iUU3 = C0333iU.UU();
            throw new FileNotFoundException(sbAppend.append(TL.JU("e %BDy\u0001f$\u0017Q\rt\u0005?n", (short) (((~31822) & iUU3) | ((~iUU3) & 31822)), (short) (C0333iU.UU() ^ 7728))).toString());
        }
        String strFilesystemPathForURL = filesystemPathForURL(localFilesystemURL);
        int iUU4 = KK.UU();
        RandomAccessFile randomAccessFile = new RandomAccessFile(strFilesystemPathForURL, C0470xS.UU("8>", (short) (((~(-30696)) & iUU4) | ((~iUU4) & (-30696)))));
        try {
            if (randomAccessFile.length() < j) {
                return randomAccessFile.length();
            }
            randomAccessFile.getChannel().truncate(j);
            return j;
        } finally {
            randomAccessFile.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    @Override // org.apache.cordova.file.Filesystem
    public long writeToFileAtURL(LocalFilesystemURL localFilesystemURL, String str, int i, boolean z) throws NoModificationAllowedException, IOException {
        boolean z2;
        if (i > 0) {
            truncateFileAtURL(localFilesystemURL, i);
            z2 = true;
        } else {
            z2 = false;
        }
        byte[] bArrDecode = z ? Base64.decode(str, 0) : str.getBytes(Charset.defaultCharset());
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
        try {
            int length = bArrDecode.length;
            byte[] bArr = new byte[length];
            String strFilesystemPathForURL = filesystemPathForURL(localFilesystemURL);
            FileOutputStream fileOutputStream = new FileOutputStream(strFilesystemPathForURL, z2);
            try {
                byteArrayInputStream.read(bArr, 0, length);
                fileOutputStream.write(bArr, 0, bArrDecode.length);
                fileOutputStream.flush();
                fileOutputStream.close();
                if (isPublicDirectory(strFilesystemPathForURL)) {
                    Uri uriFromFile = Uri.fromFile(new File(strFilesystemPathForURL));
                    int iUU = KK.UU();
                    short s = (short) ((iUU | (-11300)) & ((~iUU) | (~(-11300))));
                    int[] iArr = new int["z5\u001d\u0004\u0011etVZ,0\u0007%5jCx\u00140~G.k_\u0018)B\u0010&GY\f4DY\u001c1EBAVd5\u001aT".length()];
                    Xr xr = new Xr("z5\u001d\u0004\u0011etVZ,0\u0007%5jCx\u00140~G.k_\u0018)B\u0010&GY\f4DY\u001c1EBAVd5\u001aT");
                    short s2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                        int i2 = (s & s2) + (s | s2);
                        iArr[s2] = abstractC0283bUUU.kj(iBj - (((~i2) & s3) | ((~s3) & i2)));
                        s2 = (s2 & 1) + (s2 | 1);
                    }
                    this.context.sendBroadcast(new Intent(new String(iArr, 0, s2), uriFromFile));
                }
                return bArrDecode.length;
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (NullPointerException e) {
            NoModificationAllowedException noModificationAllowedException = new NoModificationAllowedException(localFilesystemURL.toString());
            noModificationAllowedException.initCause(e);
            throw noModificationAllowedException;
        }
    }
}
