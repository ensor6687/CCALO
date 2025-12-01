package qe;

import java.util.regex.Pattern;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Nf {
    public final long UU;
    public final long bU;
    public final long kU;

    public Nf(long j, long j2, long j3) {
        this.UU = j;
        this.bU = j2;
        this.kU = j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    public Nf(String str) throws NumberFormatException {
        int iUU = C0333iU.UU() ^ ((1960335602 | (-1275919142)) & ((~1960335602) | (~(-1275919142))));
        int iUU2 = GZ.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int[] iArr = new int["\u001b".length()];
        Xr xr = new Xr("\u001b");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj((s & s2) + (s | s2) + abstractC0283bUUU.bj(iHm));
            s2 = (s2 & 1) + (s2 | 1);
        }
        String[] strArrSplit = str.split(Pattern.quote(new String(iArr, 0, s2)));
        long j = 0;
        if (strArrSplit.length >= 1) {
            try {
                j = Long.parseLong(strArrSplit[0]);
            } catch (NumberFormatException e) {
            }
        }
        long j2 = 0;
        int length = strArrSplit.length;
        int i = 312904616 ^ 202245011;
        int i2 = ((~514361401) & i) | ((~i) & 514361401);
        if (length >= i2) {
            try {
                j2 = Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException e2) {
            }
        }
        long j3 = 0;
        if (strArrSplit.length >= (1851355961 ^ 1851355962)) {
            try {
                j3 = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException e3) {
            }
        }
        this.UU = j;
        this.bU = j2;
        this.kU = j3;
    }

    public String toString() {
        StringBuilder sbAppend = new StringBuilder().append(this.UU);
        int iUU = Xe.UU();
        int i = ((~430310092) & iUU) | ((~iUU) & 430310092);
        int iUU2 = Xe.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int[] iArr = new int["Q".length()];
        Xr xr = new Xr("Q");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int i3 = (s & s) + (s | s);
            iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i3 & i2) + (i3 | i2)));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i2 ^ i4;
                i4 = (i2 & i4) << 1;
                i2 = i5;
            }
        }
        String str = new String(iArr, 0, i2);
        return sbAppend.append(str).append(this.bU).append(str).append(this.kU).toString();
    }
}
