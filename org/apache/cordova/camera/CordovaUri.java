package org.apache.cordova.camera;

import android.net.Uri;
import android.os.Environment;
import qe.AbstractC0283bU;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0495yd;
import qe.GZ;
import qe.QS;
import qe.Xe;
import qe.Xr;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class CordovaUri {
    public Uri androidUri;
    public String fileName;
    private Uri fileUri;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    CordovaUri(Uri uri) {
        if (!uri.getScheme().equals(QS.PU("|\b\u0006\u000bz\u0003\b", (short) (C0333iU.UU() ^ 25492)))) {
            this.fileUri = uri;
            this.fileName = FileHelper.stripFileProtocol(uri.toString());
            return;
        }
        this.androidUri = uri;
        String string = uri.toString();
        short sUU = (short) (GZ.UU() ^ 9322);
        int[] iArr = new int["g#\u0013e,\u0006\u0017+y>A$l\u0007".length()];
        Xr xr = new Xr("g#\u0013e,\u0006\u0017+y>A$l\u0007");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            short s2 = sUU;
            int i2 = sUU;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            int i4 = i;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
            int i6 = (s | s2) & ((~s) | (~s2));
            iArr[i] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            i++;
        }
        this.fileName = Environment.getExternalStorageDirectory().getAbsolutePath() + string.split(new String(iArr, 0, i))[1];
        int iUU = Xe.UU();
        short s3 = (short) (((~(-14735)) & iUU) | ((~iUU) & (-14735)));
        short sUU2 = (short) (Xe.UU() ^ (-6387));
        int[] iArr2 = new int["O\f\u0006ds\u001b\u0007".length()];
        Xr xr2 = new Xr("O\f\u0006ds\u001b\u0007");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s5 = C0495yd.UU[s4 % C0495yd.UU.length];
            int i7 = (s4 * sUU2) + s3;
            iArr2[s4] = abstractC0283bUUU2.kj(iBj2 - (((~i7) & s5) | ((~s5) & i7)));
            s4 = (s4 & 1) + (s4 | 1);
        }
        this.fileUri = Uri.parse(new String(iArr2, 0, s4) + this.fileName);
    }

    private String getFileNameFromUri(Uri uri) {
        String string = uri.toString();
        int iUU = C0333iU.UU();
        return Environment.getExternalStorageDirectory().getAbsolutePath() + string.split(C0470xS.UU("(<9+96*6*26:4C", (short) ((iUU | 6795) & ((~iUU) | (~6795)))))[1];
    }

    public Uri getCorrectUri() {
        return this.androidUri;
    }

    public String getFilePath() {
        return this.fileName;
    }

    public Uri getFileUri() {
        return this.fileUri;
    }
}
