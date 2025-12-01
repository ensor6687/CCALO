package qe;

import java.io.RandomAccessFile;

/* renamed from: qe.kk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0366kk extends Hg {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0196  */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v128, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v75, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean UU() {
        /*
            Method dump skipped, instructions count: 792
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0366kk.UU():boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    private static boolean bU() {
        try {
            int i = (117619464 ^ 2025225270) ^ 2142548568;
            int iUU = ZK.UU();
            String strVU = uq.vU("7wxto:}nle-pxdvv\f", (short) (((~i) & iUU) | ((~iUU) & i)));
            int i2 = (((~1180383575) & 938446189) | ((~938446189) & 1180383575)) ^ (-1907665881);
            int i3 = ((~(-751338481)) & 751353533) | ((~751353533) & (-751338481));
            short sUU = (short) (KK.UU() ^ i2);
            short sUU2 = (short) (KK.UU() ^ i3);
            int[] iArr = new int["m".length()];
            Xr xr = new Xr("m");
            int i4 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i5 = i4 * sUU2;
                iArr[i4] = abstractC0283bUUU.kj(iBj - ((i5 | sUU) & ((~i5) | (~sUU))));
                i4++;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(strVU, new String(iArr, 0, i4));
            while (true) {
                try {
                    String line = randomAccessFile.readLine();
                    if (line == null) {
                        randomAccessFile.close();
                        return false;
                    }
                    int i6 = ((~321383250) & 321375529) | ((~321375529) & 321383250);
                    int i7 = (509866778 | 509862978) & ((~509866778) | (~509862978));
                    int iUU2 = C0333iU.UU();
                    short s = (short) ((iUU2 | i6) & ((~iUU2) | (~i6)));
                    int iUU3 = C0333iU.UU();
                    if (line.startsWith(C0368kv.BU("\u0005$\u0014\u0017\u001a(\u0007!\u001d", s, (short) (((~i7) & iUU3) | ((~iUU3) & i7))))) {
                        String[] strArrSplit = line.split(QS.PU("\u0010", (short) (qd.UU() ^ (((1826521948 | 510934706) & ((~1826521948) | (~510934706))) ^ (-1923799282)))));
                        int i8 = 1085892796 ^ 1027140153;
                        if (strArrSplit.length != ((i8 | 2105639559) & ((~i8) | (~2105639559)))) {
                            randomAccessFile.close();
                            return false;
                        }
                        String str = strArrSplit[1];
                        int i9 = (65387819 ^ 2087240053) ^ (-2139971507);
                        int iUU4 = qd.UU();
                        short s2 = (short) ((iUU4 | i9) & ((~iUU4) | (~i9)));
                        int[] iArr2 = new int["D".length()];
                        Xr xr2 = new Xr("D");
                        int i10 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            short s3 = C0495yd.UU[i10 % C0495yd.UU.length];
                            int i11 = (s2 & s2) + (s2 | s2);
                            int i12 = (i11 & i10) + (i11 | i10);
                            int i13 = ((~i12) & s3) | ((~s3) & i12);
                            while (iBj2 != 0) {
                                int i14 = i13 ^ iBj2;
                                iBj2 = (i13 & iBj2) << 1;
                                i13 = i14;
                            }
                            iArr2[i10] = abstractC0283bUUU2.kj(i13);
                            int i15 = 1;
                            while (i15 != 0) {
                                int i16 = i10 ^ i15;
                                i15 = (i10 & i15) << 1;
                                i10 = i16;
                            }
                        }
                        boolean zEquals = str.equals(new String(iArr2, 0, i10));
                        if ((((~1) & (zEquals ? 1 : 0)) | ((~(zEquals ? 1 : 0)) & 1)) != 0) {
                            randomAccessFile.close();
                            return true;
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            return false;
        }
    }
}
