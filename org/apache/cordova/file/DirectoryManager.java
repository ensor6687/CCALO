package org.apache.cordova.file;

import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.QS;
import qe.XW;
import qe.Xr;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class DirectoryManager {
    private static final String LOG_TAG;

    static {
        int iUU = KK.UU();
        int i = 1607008492 ^ (-1236376308);
        int i2 = (iUU | i) & ((~iUU) | (~i));
        int i3 = (2056806844 | (-2056811501)) & ((~2056806844) | (~(-2056811501)));
        int iUU2 = qd.UU();
        LOG_TAG = XW.jU("w=VoMd\u000eqaQ,`LT:\b", (short) (((~i2) & iUU2) | ((~iUU2) & i2)), (short) (qd.UU() ^ i3));
    }

    private static File constructFilePaths(String str, String str2) {
        return str2.startsWith(str) ? new File(str2) : new File(str + uq.vU("\u0013", (short) (GZ.UU() ^ 11423)) + str2);
    }

    public static long getFreeExternalStorageSpace() {
        String externalStorageState = Environment.getExternalStorageState();
        int iUU = GZ.UU();
        short s = (short) ((iUU | 11121) & ((~iUU) | (~11121)));
        int iUU2 = GZ.UU();
        if (externalStorageState.equals(LK.qU("k#\u0017MMo(", s, (short) (((~26842) & iUU2) | ((~iUU2) & 26842))))) {
            return getFreeSpaceInBytes(Environment.getExternalStorageDirectory().getPath()) / 1024;
        }
        return -1L;
    }

    public static long getFreeSpaceInBytes(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (IllegalArgumentException unused) {
            return 0L;
        }
    }

    public static boolean testFileExists(String str) {
        File file;
        if (!testSaveLocationExists() || str.equals("")) {
            return false;
        }
        String string = Environment.getExternalStorageDirectory().toString();
        if (str.startsWith(string)) {
            file = new File(str);
        } else {
            StringBuilder sbAppend = new StringBuilder().append(string);
            short sUU = (short) (GZ.UU() ^ 6267);
            int iUU = GZ.UU();
            short s = (short) ((iUU | 7950) & ((~iUU) | (~7950)));
            int[] iArr = new int["5".length()];
            Xr xr = new Xr("5");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((sUU & i) + (sUU | i))) - s);
                i++;
            }
            file = new File(sbAppend.append(new String(iArr, 0, i)).append(str).toString());
        }
        return file.exists();
    }

    public static boolean testSaveLocationExists() {
        String externalStorageState = Environment.getExternalStorageState();
        int iUU = Bf.UU();
        return externalStorageState.equals(QS.PU("\u0011\u0012\u0017\u000f\u0014\u0004\u0002", (short) (((~(-10272)) & iUU) | ((~iUU) & (-10272)))));
    }
}
