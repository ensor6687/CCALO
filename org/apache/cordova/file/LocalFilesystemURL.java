package org.apache.cordova.file;

import android.net.Uri;
import qe.AbstractC0283bU;
import qe.C0478xe;
import qe.C0495yd;
import qe.Xr;
import qe.ZK;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class LocalFilesystemURL {
    public static final String FILESYSTEM_PROTOCOL;
    public final String fsName;
    public final boolean isDirectory;
    public final String path;
    public final Uri uri;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    static {
        int iUU = ZK.UU() ^ (-1651590348);
        int iUU2 = C0478xe.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int[] iArr = new int["P(JS@\u0018/".length()];
        Xr xr = new Xr("P(JS@\u0018/");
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
            int i4 = ((~i3) & s3) | ((~s3) & i3);
            iArr[s2] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
            s2 = (s2 & 1) + (s2 | 1);
        }
        FILESYSTEM_PROTOCOL = new String(iArr, 0, s2);
    }

    private LocalFilesystemURL(Uri uri, String str, String str2, boolean z) {
        this.uri = uri;
        this.fsName = str;
        this.path = str2;
        this.isDirectory = z;
    }

    public static LocalFilesystemURL parse(Uri uri) {
        int iIndexOf;
        int iUU = ZK.UU();
        short s = (short) ((iUU | 14344) & ((~iUU) | (~14344)));
        short sUU = (short) (ZK.UU() ^ 6948);
        int[] iArr = new int["+l<\t\u001e~k".length()];
        Xr xr = new Xr("+l<\t\u001e~k");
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
        if (!new String(iArr, 0, s2).equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        if (path.length() < 1 || (iIndexOf = path.indexOf(47, 1)) < 0) {
            return null;
        }
        String strSubstring = path.substring(1, iIndexOf);
        String strSubstring2 = path.substring(iIndexOf);
        return new LocalFilesystemURL(uri, strSubstring, strSubstring2, strSubstring2.charAt(strSubstring2.length() - 1) == '/');
    }

    public static LocalFilesystemURL parse(String str) {
        return parse(Uri.parse(str));
    }

    public String toString() {
        return this.uri.toString();
    }
}
