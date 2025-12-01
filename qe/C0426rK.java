package qe;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Set;
import okio.ByteString;

/* renamed from: qe.rK, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0426rK {
    public static String KU(C0234Kv c0234Kv) {
        return (String) C0269Yv.nBz(473821, ((C0508zP) c0234Kv.mnz(489256, new Object[0])).toString());
    }

    public static String UU(String str, String str2) {
        short sUU = (short) (C0333iU.UU() ^ 21249);
        short sUU2 = (short) (C0333iU.UU() ^ 4295);
        int[] iArr = new int["z0\u0005x\u0019+".length()];
        Xr xr = new Xr("z0\u0005x\u0019+");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s * sUU2;
            iArr[s] = abstractC0283bUUU.kj(iBj - ((i | sUU) & ((~i) | (~sUU))));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr, 0, s);
        try {
            StringBuilder sbAppend = new StringBuilder().append(str);
            int iUU = Bf.UU();
            short s2 = (short) (((~(-23921)) & iUU) | ((~iUU) & (-23921)));
            int iUU2 = Bf.UU();
            short s3 = (short) ((iUU2 | (-7091)) & ((~iUU2) | (~(-7091))));
            int[] iArr2 = new int["l".length()];
            Xr xr2 = new Xr("l");
            int i4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (s2 + i4)) - s3);
                i4++;
            }
            String string = sbAppend.append(new String(iArr2, 0, i4)).append(str2).toString();
            int iUU3 = C0333iU.UU();
            return str3 + ByteString.of(string.getBytes(QS.PU("-61\u000e\u0018\u0017\u0013\u0016\t\f", (short) (((~16290) & iUU3) | ((~iUU3) & 16290))))).base64();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int bU(java.io.RandomAccessFile r9, qe.XZ[] r10, int[][] r11, long r12) {
        /*
            int r0 = r10.length
            int[] r5 = new int[r0]
            r7 = 0
        L5:
            r0 = 1125799059(0x431a5493, float:154.33037)
            r2 = 308318253(0x1260902d, float:7.0859647E-28)
            int r1 = ~r2
            r1 = r1 & r0
            int r0 = ~r0
            r0 = r0 & r2
            r1 = r1 | r0
            r0 = -1367000255(0xffffffffae853b41, float:-6.0586654E-11)
            r2 = r1 | r0
            int r1 = ~r1
            int r0 = ~r0
            r1 = r1 | r0
            r2 = r2 & r1
            int r0 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r0 >= 0) goto L23
            int r6 = r9.read()
            if (r6 != r2) goto L24
        L23:
            return r2
        L24:
            r4 = 0
        L25:
            int r0 = r10.length
            if (r4 >= r0) goto L5f
            r0 = r10[r4]
            byte[] r1 = r0.UU
            r0 = r5[r4]
            r0 = r1[r0]
            if (r6 != r0) goto L45
            r2 = r5[r4]
            r1 = 1
            r0 = r2 & r1
            r2 = r2 | r1
            int r0 = r0 + r2
            r5[r4] = r0
            r1 = r5[r4]
            r0 = r10[r4]
            byte[] r0 = r0.UU
            int r0 = r0.length
            if (r1 != r0) goto L5c
            return r4
        L45:
            r0 = r5[r4]
            if (r0 == 0) goto L5c
            r3 = r11[r4]
            r2 = r5[r4]
            r1 = -1
            r0 = r2 & r1
            r2 = r2 | r1
            int r0 = r0 + r2
            r0 = r3[r0]
            r5[r4] = r0
            r1 = -1
            r0 = r4 & r1
            r4 = r4 | r1
            int r0 = r0 + r4
            r4 = r0
        L5c:
            r0 = 1
            int r4 = r4 + r0
            goto L25
        L5f:
            r3 = 1
        L61:
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L6f
            long r1 = r7 ^ r3
            long r7 = r7 & r3
            r0 = 1
            long r3 = r7 << r0
            r7 = r1
            goto L61
        L6f:
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0426rK.bU(java.io.RandomAccessFile, qe.XZ[], int[][], long):int");
    }

    public static Set kU(RandomAccessFile randomAccessFile, XZ[] xzArr, int[][] iArr, long j) throws IOException {
        HashSet hashSet = new HashSet();
        int[] iArr2 = new int[xzArr.length];
        for (long j2 = 0; j2 < j; j2 = (j2 & 1) + (j2 | 1)) {
            int i = randomAccessFile.read();
            int i2 = 0;
            while (i2 < xzArr.length) {
                if (i == xzArr[i2].UU[iArr2[i2]]) {
                    iArr2[i2] = iArr2[i2] + 1;
                    if (iArr2[i2] == xzArr[i2].UU.length) {
                        hashSet.add(Integer.valueOf(i2));
                        iArr2[i2] = 0;
                    }
                } else if (iArr2[i2] != 0) {
                    iArr2[i2] = iArr[i2][iArr2[i2] - 1];
                    int i3 = -1;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                }
                i2 = (i2 & 1) + (i2 | 1);
            }
        }
        return hashSet;
    }
}
