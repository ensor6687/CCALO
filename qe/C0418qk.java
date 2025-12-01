package qe;

import android.util.Pair;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* renamed from: qe.qk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0418qk {
    public static Qq KU() {
        return new Qq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    public static Pair bU(RandomAccessFile randomAccessFile) throws C0291ck {
        Pair pairPU = C0288bv.PU(randomAccessFile);
        if (pairPU != null) {
            return pairPU;
        }
        int i = ((~(-1972163186)) & 1972173883) | ((~1972173883) & (-1972163186));
        int iUU = qd.UU() ^ ((1972994855 | (-1372530912)) & ((~1972994855) | (~(-1372530912))));
        int iUU2 = KK.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        short sUU = (short) (KK.UU() ^ iUU);
        int[] iArr = new int["\u0015mg\u0019O<N\nS`\u0005\u000e\u0005r6qOB#R\u007f\u0017\u001d[q,>\u001f7w=\u0014\u0007x\b\u001e?]}\"\u001dRI>\u0004#\u00044Y*J&G\u001b^{\u0007\u0018tn\f\u001f".length()];
        Xr xr = new Xr("\u0015mg\u0019O<N\nS`\u0005\u000e\u0005r6qOB#R\u007f\u0017\u001d[q,>\u001f7w=\u0014\u0007x\b\u001e?]}\"\u001dRI>\u0004#\u00044Y*J&G\u001b^{\u0007\u0018tn\f\u001f");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s2 % C0495yd.UU.length] ^ ((s2 * sUU) + s)));
            s2 = (s2 & 1) + (s2 | 1);
        }
        throw new C0291ck(new String(iArr, 0, s2));
    }

    public static ByteBuffer gU(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() < (((~1907197476) & 1907197472) | ((~1907197472) & 1907197476))) {
            StringBuilder sb = new StringBuilder();
            short sUU = (short) (KK.UU() ^ ((774684422 | (-774679470)) & ((~774684422) | (~(-774679470)))));
            int[] iArr = new int["\"e],Q\u0002bM\u007fU\u0014Oum\u001bK\u001c|-\u0017p\n/0<|GkjJ4ez\u001c2}Tk7@O\u001eX`'\u0005dv\u000fa0\\ \u0019346\r_f\u007fL\u0017:V#d-X\u001e4+\\\u00171Gp\f)8[\u0004".length()];
            Xr xr = new Xr("\"e],Q\u0002bM\u007fU\u0014Oum\u001bK\u001c|-\u0017p\n/0<|GkjJ4ez\u001c2}Tk7@O\u001eX`'\u0005dv\u000fa0\\ \u0019346\r_f\u007fL\u0017:V#d-X\u001e4+\\\u00171Gp\f)8[\u0004");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s = C0495yd.UU[i % C0495yd.UU.length];
                short s2 = sUU;
                int i2 = i;
                while (i2 != 0) {
                    int i3 = s2 ^ i2;
                    i2 = (s2 & i2) << 1;
                    s2 = i3 == true ? 1 : 0;
                }
                iArr[i] = abstractC0283bUUU.kj(iBj - (((~s2) & s) | ((~s) & s2)));
                i++;
            }
            throw new IOException(sb.append(new String(iArr, 0, i)).append(byteBuffer.remaining()).toString());
        }
        int i4 = byteBuffer.getInt();
        if (i4 < 0) {
            int iUU = C0478xe.UU();
            int i5 = 1795795273 ^ (-1699559917);
            int i6 = (iUU | i5) & ((~iUU) | (~i5));
            int iUU2 = qd.UU();
            throw new IllegalArgumentException(TL.JU("@<c\t?_QeI9?-O\u007f\u001b", (short) (((~i6) & iUU2) | ((~iUU2) & i6)), (short) (qd.UU() ^ (1679075853 ^ (-1679076054)))));
        }
        if (i4 <= byteBuffer.remaining()) {
            return Vq.KU(byteBuffer, i4);
        }
        StringBuilder sb2 = new StringBuilder();
        int i7 = ((~(-541422138)) & 541422082) | ((~541422082) & (-541422138));
        int iUU3 = Bf.UU();
        short s3 = (short) (((~i7) & iUU3) | ((~iUU3) & i7));
        int[] iArr2 = new int["\"<F@NC\tMPDFJZHH\u0005LPMUN\u000bX\\\\VUc\u0012g\\Vd\u0017j^g\\ekgmg!dxjkky6)Ptqyr/|v\u0001z\t}P7".length()];
        Xr xr2 = new Xr("\"<F@NC\tMPDFJZHH\u0005LPMUN\u000bX\\\\VUc\u0012g\\Vd\u0017j^g\\ekgmg!dxjkky6)Ptqyr/|v\u0001z\t}P7");
        int i8 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i8] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (s3 + i8));
            i8++;
        }
        StringBuilder sbAppend = sb2.append(new String(iArr2, 0, i8)).append(i4);
        int i9 = (1927373587 ^ 1432666598) ^ 663063533;
        int iUU4 = KK.UU() ^ (2109686072 ^ 1808268153);
        int iUU5 = GZ.UU();
        throw new IOException(sbAppend.append(ServiceConnectionC0361kT.XU("@5\t|\u0006z\u0004\n\u0006\f\u0006Y@", (short) ((iUU5 | i9) & ((~iUU5) | (~i9))), (short) (GZ.UU() ^ iUU4))).append(byteBuffer.remaining()).toString());
    }
}
