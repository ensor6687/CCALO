package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LX implements Runnable {
    public final /* synthetic */ long UU;
    public final /* synthetic */ long bU;
    public final /* synthetic */ AbstractC0479xq kU;

    public LX(AbstractC0479xq abstractC0479xq, long j, long j2) {
        this.kU = abstractC0479xq;
        this.UU = j;
        this.bU = j2;
    }

    private Object Upz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                long j = this.bU;
                this.kU.mnz(66956, Float.valueOf((this.UU * 1.0f) / j), Long.valueOf(j));
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    public static String pU(String str, short s, short s2) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = (s3 * s2) + s;
            iArr[s3] = abstractC0283bUUU.kj(iBj - ((s4 | i) & ((~s4) | (~i))));
            s3 = (s3 & 1) + (s3 | 1);
        }
        return new String(iArr, 0, s3);
    }

    public Object mnz(int i, Object... objArr) {
        return Upz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        Upz(369885, new Object[0]);
    }
}
