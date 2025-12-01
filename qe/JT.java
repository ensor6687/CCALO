package qe;

import android.util.Pair;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class JT {
    public final int UU;
    public final String bU;
    public transient String kU;

    public JT(String str, int i) {
        this.bU = str;
        this.UU = i;
    }

    private Object Idz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4856:
                if (this.kU == null) {
                    this.kU = String.format(C0470xS.bU("\bW\u001f\u000bK", (short) (qd.UU() ^ (-4302))), this.bU, Integer.valueOf(this.UU));
                }
                return this.kU;
            default:
                return null;
        }
    }

    public static Object gdz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                YV yv = (YV) objArr[0];
                if (C0444ux.gU == null) {
                    synchronized (PX.class) {
                        if (C0444ux.gU == null) {
                            C0444ux.gU = new PX(yv);
                        }
                    }
                }
                return C0444ux.gU;
            case 3:
                if (C0444ux.gU == null) {
                    synchronized (PX.class) {
                        if (C0444ux.gU == null) {
                            C0444ux.gU = new PX(null);
                        }
                    }
                }
                return C0444ux.gU;
            default:
                return null;
        }
    }

    public static C0414qb vU(RandomAccessFile randomAccessFile, int i) {
        Pair pairBU = C0418qk.bU(randomAccessFile);
        ByteBuffer byteBuffer = (ByteBuffer) pairBU.first;
        long jLongValue = ((Long) pairBU.second).longValue();
        if (!Qg.XU(randomAccessFile, jLongValue)) {
            long jUU = C0352jv.UU(byteBuffer, jLongValue);
            Pair pairKU = C0503yx.kU(randomAccessFile, jUU);
            return C0504zC.VU((ByteBuffer) pairKU.first, ((Long) pairKU.second).longValue(), jUU, jLongValue, byteBuffer, i);
        }
        int i2 = ((~140559728) & 772991070) | ((~772991070) & 140559728);
        int i3 = (i2 | (-645008466)) & ((~i2) | (~(-645008466)));
        int iUU = ZK.UU();
        int i4 = ((~(-1182479798)) & 604655400) | ((~604655400) & (-1182479798));
        int i5 = ((~i4) & iUU) | ((~iUU) & i4);
        int iUU2 = Xe.UU();
        short s = (short) (((~i3) & iUU2) | ((~iUU2) & i3));
        int iUU3 = Xe.UU();
        throw new C0291ck(C0388nq.GU("O=C(%\u00100>8\fYY]\bZ[UTRTUEC", s, (short) (((~i5) & iUU3) | ((~iUU3) & i5))));
    }

    public Object mnz(int i, Object... objArr) {
        return Idz(i, objArr);
    }

    public String toString() {
        return (String) Idz(118156, new Object[0]);
    }
}
