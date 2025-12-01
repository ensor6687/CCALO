package qe;

import android.util.Pair;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class GH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ JH bU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GH(JH jh, String str, Object... objArr) {
        super(str, objArr);
        this.bU = jh;
    }

    public static long KU(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getInt(i) & (GZ.bU() ^ (2288548503881984882L ^ 738516632470261478L));
    }

    public static int bU(ByteBuffer byteBuffer, int i) {
        short s = byteBuffer.getShort(i);
        int i2 = (1945334185 | 293823514) & ((~1945334185) | (~293823514));
        return s & (((~1651567180) & i2) | ((~i2) & 1651567180));
    }

    private Object mdz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                this.bU.kU.Ze.mnz(56651, this.bU.kU);
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    public static Pair vU(RandomAccessFile randomAccessFile, int i) {
        if (i < 0 || i > ((1965009354 | 1964987957) & ((~1965009354) | (~1964987957)))) {
            StringBuilder sb = new StringBuilder();
            int i2 = 376069712 ^ 150465838;
            int i3 = (i2 | (-513648679)) & ((~i2) | (~(-513648679)));
            int iUU = C0478xe.UU();
            short s = (short) (((~i3) & iUU) | ((~iUU) & i3));
            int[] iArr = new int["R\u0019\u007f0Jk\u00163meH:\u0001[F\b".length()];
            Xr xr = new Xr("R\u0019\u007f0Jk\u00163meH:\u0001[F\b");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                int i4 = (s & s2) + (s | s2);
                iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i4) & ((~s3) | (~i4))));
                s2 = (s2 & 1) + (s2 | 1);
            }
            throw new IllegalArgumentException(sb.append(new String(iArr, 0, s2)).append(i).toString());
        }
        long length = randomAccessFile.length();
        long jBU = C0478xe.bU() ^ (((~8974601178969686877L) & 4317296401593574796L) | ((~4317296401593574796L) & 8974601178969686877L));
        if (length < jBU) {
            return null;
        }
        int iMin = (int) Math.min(i, length - jBU);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((iMin & 22) + (iMin | 22));
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - byteBufferAllocate.capacity();
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        int iUU2 = C0379lw.UU(byteBufferAllocate);
        if (iUU2 == (ZK.UU() ^ (((~(-404275624)) & 2053753162) | ((~2053753162) & (-404275624))))) {
            return null;
        }
        byteBufferAllocate.position(iUU2);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(iUU2 + jCapacity));
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return mdz(i, objArr);
    }
}
