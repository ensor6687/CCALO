package qe;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: qe.Tw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0257Tw implements ZV {
    C0257Tw() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object, qe.lV] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, qe.lV] */
    private Object Gmz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 378:
                return Boolean.valueOf(((File) objArr[0]).exists());
            case TypedValues.Cycle.TYPE_WAVE_SHAPE /* 421 */:
                File fileVU = (File) objArr[0];
                try {
                    fileVU = HV.VU(fileVU);
                    return fileVU;
                } catch (FileNotFoundException unused) {
                    fileVU.getParentFile().mkdirs();
                    return HV.VU(fileVU);
                }
            case 427:
                File file = (File) objArr[0];
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    int length = fileArrListFiles.length;
                    int i2 = 0;
                    while (i2 < length) {
                        File file2 = fileArrListFiles[i2];
                        if (file2.isDirectory()) {
                            WvU(file2);
                        }
                        if (!file2.delete()) {
                            int iUU = C0478xe.UU();
                            short s = (short) ((iUU | (-22855)) & ((~iUU) | (~(-22855))));
                            int iUU2 = C0478xe.UU();
                            throw new IOException(C0388nq.GU("^X_aYW\u0012e_\u000fRRXP^N\b", s, (short) (((~(-18652)) & iUU2) | ((~iUU2) & (-18652)))) + file2);
                        }
                        int i3 = 1;
                        while (i3 != 0) {
                            int i4 = i2 ^ i3;
                            i3 = (i2 & i3) << 1;
                            i2 = i4;
                        }
                    }
                    return null;
                }
                short sUU = (short) (KK.UU() ^ (-15565));
                int[] iArr = new int["-/5a$c7+(,*,71l28B65GCGO\u0011w".length()];
                Xr xr = new Xr("-/5a$c7+(,*,71l28B65GCGO\u0011w");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = sUU;
                    int i5 = sUU;
                    while (i5 != 0) {
                        int i6 = s3 ^ i5;
                        i5 = (s3 & i5) << 1;
                        s3 = i6 == true ? 1 : 0;
                    }
                    iArr[s2] = abstractC0283bUUU.kj(iBj - (s3 + s2));
                    int i7 = 1;
                    while (i7 != 0) {
                        int i8 = s2 ^ i7;
                        i7 = (s2 & i7) << 1;
                        s2 = i8 == true ? 1 : 0;
                    }
                }
                throw new IOException(new String(iArr, 0, s2) + file);
            case TypedValues.Transition.TYPE_FROM /* 701 */:
                File fileQU = (File) objArr[0];
                try {
                    fileQU = HV.QU(fileQU);
                    return fileQU;
                } catch (FileNotFoundException unused2) {
                    fileQU.getParentFile().mkdirs();
                    return HV.QU(fileQU);
                }
            case 1280:
                return HV.kU((File) objArr[0]);
            case 2883:
                File file3 = (File) objArr[0];
                File file4 = (File) objArr[1];
                svU(file4);
                if (file3.renameTo(file4)) {
                    return null;
                }
                int iUU3 = ZK.UU();
                short s4 = (short) ((iUU3 | 14388) & ((~iUU3) | (~14388)));
                int iUU4 = ZK.UU();
                StringBuilder sbAppend = new StringBuilder(XW.jU("onF\u0011DO67:d).=\b[}K", s4, (short) ((iUU4 | 20179) & ((~iUU4) | (~20179))))).append(file3);
                int iUU5 = C0478xe.UU();
                short s5 = (short) ((iUU5 | (-31278)) & ((~iUU5) | (~(-31278))));
                int[] iArr2 = new int["|PN}".length()];
                Xr xr2 = new Xr("|PN}");
                short s6 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    iArr2[s6] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((s5 | s6) & ((~s5) | (~s6))));
                    int i9 = 1;
                    while (i9 != 0) {
                        int i10 = s6 ^ i9;
                        i9 = (s6 & i9) << 1;
                        s6 = i10 == true ? 1 : 0;
                    }
                }
                throw new IOException(sbAppend.append(new String(iArr2, 0, s6)).append(file4).toString());
            case 2888:
                return Long.valueOf(((File) objArr[0]).length());
            case 4783:
                File file5 = (File) objArr[0];
                if (file5.delete() || !file5.exists()) {
                    return null;
                }
                throw new IOException(C0470xS.kU("'#,0**f<8i/193C5p", (short) (ZK.UU() ^ 25209)) + file5);
            default:
                return null;
        }
    }

    @Override // qe.ZV
    public InterfaceC0372lV UvU(File file) throws FileNotFoundException {
        return (InterfaceC0372lV) Gmz(402121, file);
    }

    @Override // qe.ZV
    public void WvU(File file) throws IOException {
        Gmz(227027, file);
    }

    @Override // qe.ZV
    public InterfaceC0372lV bCU(File file) throws FileNotFoundException {
        return (InterfaceC0372lV) Gmz(5851, file);
    }

    @Override // qe.ZV
    public OV fCU(File file) throws FileNotFoundException {
        return (OV) Gmz(186680, file);
    }

    @Override // qe.ZV
    public void jcU(File file, File file2) throws IOException {
        Gmz(399433, file, file2);
    }

    @Override // qe.ZV
    public Object mnz(int i, Object... objArr) {
        return Gmz(i, objArr);
    }

    @Override // qe.ZV
    public void svU(File file) throws IOException {
        Gmz(71733, file);
    }
}
