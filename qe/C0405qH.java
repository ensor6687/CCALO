package qe;

import java.io.File;
import java.io.IOException;

/* renamed from: qe.qH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0405qH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ JH bU;
    public final /* synthetic */ C0305fN kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0405qH(JH jh, String str, Object[] objArr, C0305fN c0305fN) {
        super(str, objArr);
        this.bU = jh;
        this.kU = c0305fN;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object EVz(int r9, java.lang.Object... r10) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0405qH.EVz(int, java.lang.Object[]):java.lang.Object");
    }

    public static void KU(File file) {
        C0467xH.gU(file.getParentFile());
        C0467xH.gU(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (i < length) {
            File file2 = fileArrListFiles[i];
            if (file2.isFile()) {
                file2.delete();
            }
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
    }

    public static boolean UU(String str) {
        return ((Boolean) EVz(422304, str)).booleanValue();
    }

    private Object fVz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                try {
                    this.bU.kU.pU.MPU(this.kU);
                } catch (IOException unused) {
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return fVz(i, objArr);
    }
}
