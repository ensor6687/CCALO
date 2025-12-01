package org.apache.cordova.file;

import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.commons.io.IOUtils;
import org.apache.cordova.CordovaResourceApi;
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
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class Filesystem {
    public final String name;
    public final CordovaResourceApi resourceApi;
    private JSONObject rootEntry;
    public final Uri rootUri;

    public class LimitedInputStream extends FilterInputStream {
        long numBytesToRead;

        public LimitedInputStream(InputStream inputStream, long j) {
            super(inputStream);
            this.numBytesToRead = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            long j = this.numBytesToRead;
            if (j <= 0) {
                return -1;
            }
            this.numBytesToRead = j - 1;
            return this.in.read();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            long j = this.numBytesToRead;
            if (j <= 0) {
                return -1;
            }
            if (i2 > j) {
                i2 = (int) j;
            }
            int i3 = this.in.read(bArr, i, i2);
            this.numBytesToRead -= i3;
            return i3;
        }
    }

    public interface ReadFileCallback {
        void handleData(InputStream inputStream, String str) throws IOException;
    }

    public Filesystem(Uri uri, String str, CordovaResourceApi cordovaResourceApi) {
        this.rootUri = uri;
        this.name = str;
        this.resourceApi = cordovaResourceApi;
    }

    public static JSONObject makeEntryForURL(LocalFilesystemURL localFilesystemURL, Uri uri) throws JSONException {
        int iUU = GZ.UU();
        short s = (short) ((iUU | 17510) & ((~iUU) | (~17510)));
        int[] iArr = new int["\u001c".length()];
        Xr xr = new Xr("\u001c");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (s & s) + (s | s) + i;
            int i3 = ((~i2) & s2) | ((~s2) & i2);
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(i3);
            i++;
        }
        String str = new String(iArr, 0, i);
        try {
            String str2 = localFilesystemURL.path;
            String strSubstring = str2.substring(0, str2.length() - (str2.endsWith(str) ? 1 : 0));
            int iUU2 = C0478xe.UU();
            short s3 = (short) (((~(-16118)) & iUU2) | ((~iUU2) & (-16118)));
            int iUU3 = C0478xe.UU();
            short s4 = (short) ((iUU3 | (-31543)) & ((~iUU3) | (~(-31543))));
            int[] iArr2 = new int["LS".length()];
            Xr xr2 = new Xr("LS");
            short s5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
                int i5 = (s5 * s4) + s3;
                iArr2[s5] = abstractC0283bUUU2.kj(iBj2 - ((s6 | i5) & ((~s6) | (~i5))));
                int i6 = 1;
                while (i6 != 0) {
                    int i7 = s5 ^ i6;
                    i6 = (s5 & i6) << 1;
                    s5 = i7 == true ? 1 : 0;
                }
            }
            String[] strArrSplit = strSubstring.split(new String(iArr2, 0, s5));
            int length = strArrSplit.length;
            int i8 = -1;
            while (i8 != 0) {
                int i9 = length ^ i8;
                i8 = (length & i8) << 1;
                length = i9;
            }
            String str3 = strArrSplit[length];
            JSONObject jSONObject = new JSONObject();
            short sUU = (short) (C0333iU.UU() ^ 12213);
            int[] iArr3 = new int["s~Rvzt".length()];
            Xr xr3 = new Xr("s~Rvzt");
            int i10 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                short s7 = sUU;
                int i11 = i10;
                while (i11 != 0) {
                    int i12 = s7 ^ i11;
                    i11 = (s7 & i11) << 1;
                    s7 = i12 == true ? 1 : 0;
                }
                iArr3[i10] = abstractC0283bUUU3.kj(iBj3 - s7);
                int i13 = 1;
                while (i13 != 0) {
                    int i14 = i10 ^ i13;
                    i13 = (i10 & i13) << 1;
                    i10 = i14;
                }
            }
            jSONObject.put(new String(iArr3, 0, i10), !localFilesystemURL.isDirectory);
            short sUU2 = (short) (C0478xe.UU() ^ (-22650));
            int iUU4 = C0478xe.UU();
            jSONObject.put(ServiceConnectionC0361kT.XU(".9\u000b1;/.@<@H", sUU2, (short) (((~(-15632)) & iUU4) | ((~iUU4) & (-15632)))), localFilesystemURL.isDirectory);
            int iUU5 = C0333iU.UU();
            short s8 = (short) ((iUU5 | 27424) & ((~iUU5) | (~27424)));
            int iUU6 = C0333iU.UU();
            jSONObject.put(TL.JU("g&\bX", s8, (short) ((iUU6 | 19532) & ((~iUU6) | (~19532)))), str3);
            int iUU7 = Bf.UU();
            short s9 = (short) (((~(-27331)) & iUU7) | ((~iUU7) & (-27331)));
            int[] iArr4 = new int["y7\u001c{~S\u000b\u001e".length()];
            Xr xr4 = new Xr("y7\u001c{~S\u000b\u001e");
            int i15 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                iArr4[i15] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (C0495yd.UU[i15 % C0495yd.UU.length] ^ ((s9 & i15) + (s9 | i15))));
                i15++;
            }
            jSONObject.put(new String(iArr4, 0, i15), str2);
            int iUU8 = GZ.UU();
            jSONObject.put(ServiceConnectionC0361kT.gU("|~\u0001x\u0006\u000b\u0004\u0004szZlwn", (short) ((iUU8 | 20542) & ((~iUU8) | (~20542)))), localFilesystemURL.fsName);
            jSONObject.put(C0317gZ.KU("%')!.3,,\u001c#", (short) (ZK.UU() ^ 8929)), !C0300eb.QU("YIPRXZHXV", (short) (KK.UU() ^ (-5780))).equals(localFilesystemURL.fsName) ? 1 : 0);
            String string = uri.toString();
            if (localFilesystemURL.isDirectory && !string.endsWith(str)) {
                string = string + str;
            }
            short sUU3 = (short) (C0333iU.UU() ^ 16146);
            int iUU9 = C0333iU.UU();
            jSONObject.put(C0290cX.uU("6(:.:(\u0017\u0013\f", sUU3, (short) ((iUU9 | 24901) & ((~iUU9) | (~24901)))), string);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [int] */
    protected static String normalizePath(String str) {
        int iUU = qd.UU();
        short s = (short) (((~(-6102)) & iUU) | ((~iUU) & (-6102)));
        int[] iArr = new int["\u0006".length()];
        Xr xr = new Xr("\u0006");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i2 = (s & s) + (s | s);
            int i3 = (i2 & s) + (i2 | s);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i3 & i) + (i3 | i)));
            i++;
        }
        String str2 = new String(iArr, 0, i);
        boolean zStartsWith = str.startsWith(str2);
        short sUU = (short) (Bf.UU() ^ (-2037));
        int iUU2 = Bf.UU();
        short s2 = (short) (((~(-1929)) & iUU2) | ((~iUU2) & (-1929)));
        int[] iArr2 = new int["'\"".length()];
        Xr xr2 = new Xr("'\"");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i4 = (sUU & s3) + (sUU | s3);
            int i5 = (i4 & iBj) + (i4 | iBj);
            iArr2[s3] = abstractC0283bUUU2.kj((i5 & s2) + (i5 | s2));
            s3 = (s3 & 1) + (s3 | 1);
        }
        String str3 = new String(iArr2, 0, s3);
        if (zStartsWith) {
            str = str.replaceFirst(str3, "");
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(str.split(str3)));
        int i6 = 0;
        while (i6 < arrayList.size()) {
            String str4 = (String) arrayList.get(i6);
            int iUU3 = ZK.UU();
            short s4 = (short) ((iUU3 | 10252) & ((~iUU3) | (~10252)));
            int[] iArr3 = new int["tu".length()];
            Xr xr3 = new Xr("tu");
            int i7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                int i8 = s4 + s4;
                int i9 = i7;
                while (i9 != 0) {
                    int i10 = i8 ^ i9;
                    i9 = (i8 & i9) << 1;
                    i8 = i10;
                }
                iArr3[i7] = abstractC0283bUUU3.kj(iBj2 - i8);
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = i7 ^ i11;
                    i11 = (i7 & i11) << 1;
                    i7 = i12;
                }
            }
            if (str4.equals(new String(iArr3, 0, i7))) {
                arrayList.remove(i6);
                if (i6 > 0) {
                    arrayList.remove((i6 & (-1)) + ((-1) | i6));
                    int i13 = -1;
                    while (i13 != 0) {
                        int i14 = i6 ^ i13;
                        i13 = (i6 & i13) << 1;
                        i6 = i14;
                    }
                }
            }
            i6++;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str5 = (String) it2.next();
            sb.append(str2);
            sb.append(str5);
        }
        return zStartsWith ? sb.toString() : sb.toString().substring(1);
    }

    abstract LocalFilesystemURL URLforFilesystemPath(String str);

    abstract boolean canRemoveFileAtLocalURL(LocalFilesystemURL localFilesystemURL);

    public JSONObject copyFileToURL(LocalFilesystemURL localFilesystemURL, String str, Filesystem filesystem, LocalFilesystemURL localFilesystemURL2, boolean z) throws JSONException, InvalidModificationException, FileExistsException, NoModificationAllowedException, IOException {
        if (z && !filesystem.canRemoveFileAtLocalURL(localFilesystemURL2)) {
            throw new NoModificationAllowedException(XW.jU("5\u0001.eV]/C'C&\u001eMf-<?0BZV|vmB\u00124\"|\u000f", (short) (ZK.UU() ^ 155), (short) (ZK.UU() ^ 639)));
        }
        LocalFilesystemURL localFilesystemURLMakeDestinationURL = makeDestinationURL(str, localFilesystemURL2, localFilesystemURL, localFilesystemURL2.isDirectory);
        CordovaResourceApi.OpenForReadResult openForReadResultOpenForRead = this.resourceApi.openForRead(filesystem.toNativeUri(localFilesystemURL2));
        try {
            this.resourceApi.copyResource(openForReadResultOpenForRead, this.resourceApi.openOutputStream(toNativeUri(localFilesystemURLMakeDestinationURL)));
            if (z) {
                filesystem.removeFileAtLocalURL(localFilesystemURL2);
            }
            return getEntryForLocalURL(localFilesystemURLMakeDestinationURL);
        } catch (IOException e) {
            openForReadResultOpenForRead.inputStream.close();
            throw e;
        }
    }

    public boolean exists(LocalFilesystemURL localFilesystemURL) {
        try {
            getFileMetadataForLocalURL(localFilesystemURL);
            return true;
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    abstract String filesystemPathForURL(LocalFilesystemURL localFilesystemURL);

    public JSONObject getEntryForLocalURL(LocalFilesystemURL localFilesystemURL) throws IOException {
        return makeEntryForURL(localFilesystemURL);
    }

    public abstract JSONObject getFileForLocalURL(LocalFilesystemURL localFilesystemURL, String str, JSONObject jSONObject, boolean z) throws JSONException, FileExistsException, EncodingException, IOException, TypeMismatchException;

    public abstract JSONObject getFileMetadataForLocalURL(LocalFilesystemURL localFilesystemURL) throws FileNotFoundException;

    public long getFreeSpaceInBytes() {
        return 0L;
    }

    public OutputStream getOutputStreamForURL(LocalFilesystemURL localFilesystemURL) throws IOException {
        return this.resourceApi.openOutputStream(toNativeUri(localFilesystemURL));
    }

    public JSONObject getParentForLocalURL(LocalFilesystemURL localFilesystemURL) throws IOException {
        Uri uriBuild = localFilesystemURL.uri;
        String parent = new File(localFilesystemURL.uri.getPath()).getParent();
        int iUU = qd.UU();
        if (!uq.vU("!", (short) ((iUU | (-25199)) & ((~iUU) | (~(-25199))))).equals(parent)) {
            uriBuild = localFilesystemURL.uri.buildUpon().path(parent + IOUtils.DIR_SEPARATOR_UNIX).build();
        }
        return getEntryForLocalURL(LocalFilesystemURL.parse(uriBuild));
    }

    public JSONObject getRootEntry() {
        if (this.rootEntry == null) {
            this.rootEntry = makeEntryForNativeUri(this.rootUri);
        }
        return this.rootEntry;
    }

    public Uri getRootUri() {
        return this.rootUri;
    }

    public abstract LocalFilesystemURL[] listChildren(LocalFilesystemURL localFilesystemURL) throws FileNotFoundException;

    public LocalFilesystemURL localUrlforFullPath(String str) {
        Uri uriNativeUriForFullPath = nativeUriForFullPath(str);
        if (uriNativeUriForFullPath != null) {
            return toLocalUri(uriNativeUriForFullPath);
        }
        return null;
    }

    protected LocalFilesystemURL makeDestinationURL(String str, LocalFilesystemURL localFilesystemURL, LocalFilesystemURL localFilesystemURL2, boolean z) {
        int iUU = GZ.UU();
        short s = (short) (((~2040) & iUU) | ((~iUU) & 2040));
        int iUU2 = GZ.UU();
        short s2 = (short) (((~18460) & iUU2) | ((~iUU2) & 18460));
        int[] iArr = new int[">z^:".length()];
        Xr xr = new Xr(">z^:");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i * s2) ^ s));
            i++;
        }
        if (new String(iArr, 0, i).equals(str) || "".equals(str)) {
            str = localFilesystemURL.uri.getLastPathSegment();
        }
        String string = localFilesystemURL2.uri.toString();
        int iUU3 = C0478xe.UU();
        short s3 = (short) (((~(-21218)) & iUU3) | ((~iUU3) & (-21218)));
        int iUU4 = C0478xe.UU();
        String strBU = C0368kv.BU("\u0018", s3, (short) (((~(-21862)) & iUU4) | ((~iUU4) & (-21862))));
        String str2 = string.endsWith(strBU) ? string + str : string + strBU + str;
        if (z) {
            str2 = str2 + IOUtils.DIR_SEPARATOR_UNIX;
        }
        return LocalFilesystemURL.parse(str2);
    }

    public JSONObject makeEntryForFile(File file) {
        return makeEntryForNativeUri(Uri.fromFile(file));
    }

    public JSONObject makeEntryForNativeUri(Uri uri) {
        LocalFilesystemURL localUri = toLocalUri(uri);
        if (localUri == null) {
            return null;
        }
        return makeEntryForURL(localUri, uri);
    }

    public JSONObject makeEntryForURL(LocalFilesystemURL localFilesystemURL) {
        Uri nativeUri = toNativeUri(localFilesystemURL);
        if (nativeUri == null) {
            return null;
        }
        return makeEntryForURL(localFilesystemURL, nativeUri);
    }

    public Uri nativeUriForFullPath(String str) {
        if (str == null) {
            return null;
        }
        String encodedPath = Uri.fromFile(new File(str)).getEncodedPath();
        short sUU = (short) (qd.UU() ^ (-21808));
        int[] iArr = new int["c".length()];
        Xr xr = new Xr("c");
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
            int i3 = sUU;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
            int i5 = (s2 & s) + (s2 | s);
            while (iBj != 0) {
                int i6 = i5 ^ iBj;
                iBj = (i5 & iBj) << 1;
                i5 = i6;
            }
            iArr[s] = abstractC0283bUUU.kj(i5);
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s ^ i7;
                i7 = (s & i7) << 1;
                s = i8 == true ? 1 : 0;
            }
        }
        if (encodedPath.startsWith(new String(iArr, 0, s))) {
            encodedPath = encodedPath.substring(1);
        }
        return this.rootUri.buildUpon().appendEncodedPath(encodedPath).build();
    }

    public final JSONArray readEntriesAtLocalURL(LocalFilesystemURL localFilesystemURL) throws FileNotFoundException {
        LocalFilesystemURL[] localFilesystemURLArrListChildren = listChildren(localFilesystemURL);
        JSONArray jSONArray = new JSONArray();
        if (localFilesystemURLArrListChildren != null) {
            int length = localFilesystemURLArrListChildren.length;
            for (int i = 0; i < length; i = (i & 1) + (i | 1)) {
                jSONArray.put(makeEntryForURL(localFilesystemURLArrListChildren[i]));
            }
        }
        return jSONArray;
    }

    public void readFileAtURL(LocalFilesystemURL localFilesystemURL, long j, long j2, ReadFileCallback readFileCallback) throws IOException {
        CordovaResourceApi.OpenForReadResult openForReadResultOpenForRead = this.resourceApi.openForRead(toNativeUri(localFilesystemURL));
        if (j2 < 0) {
            j2 = openForReadResultOpenForRead.length;
        }
        long j3 = j2 - j;
        if (j > 0) {
            try {
                openForReadResultOpenForRead.inputStream.skip(j);
            } finally {
                openForReadResultOpenForRead.inputStream.close();
            }
        }
        InputStream limitedInputStream = openForReadResultOpenForRead.inputStream;
        if (j2 < openForReadResultOpenForRead.length) {
            limitedInputStream = new LimitedInputStream(limitedInputStream, j3);
        }
        readFileCallback.handleData(limitedInputStream, openForReadResultOpenForRead.mimeType);
    }

    public abstract boolean recursiveRemoveFileAtLocalURL(LocalFilesystemURL localFilesystemURL) throws FileExistsException, NoModificationAllowedException;

    public abstract boolean removeFileAtLocalURL(LocalFilesystemURL localFilesystemURL) throws InvalidModificationException, NoModificationAllowedException;

    public abstract LocalFilesystemURL toLocalUri(Uri uri);

    public abstract Uri toNativeUri(LocalFilesystemURL localFilesystemURL);

    public abstract long truncateFileAtURL(LocalFilesystemURL localFilesystemURL, long j) throws NoModificationAllowedException, IOException;

    abstract long writeToFileAtURL(LocalFilesystemURL localFilesystemURL, String str, int i, boolean z) throws NoModificationAllowedException, IOException;
}
