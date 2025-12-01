package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Kd implements Runnable {
    private final int UU;
    private final int bU;
    final /* synthetic */ MK kU;

    public Kd(MK mk, int i, int i2) {
        this.kU = mk;
        this.UU = i;
        this.bU = i2;
    }

    public static String bU(String str) {
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 23768) & ((~iUU) | (~23768)));
        short sUU = (short) (C0333iU.UU() ^ 31662);
        int[] iArr = new int[";".length()];
        Xr xr = new Xr(";");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s2 * sUU) ^ s));
            int i = 1;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s2);
        return (str == null || str.length() == 0) ? str2 : str.startsWith(str2) ? str : str2 + str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jBU = ZK.bU();
        long j = ((~(-4961360849282318069L)) & 7690181482682141198L) | ((~7690181482682141198L) & (-4961360849282318069L));
        long j2 = (jBU | j) & ((~jBU) | (~j));
        try {
            Thread.sleep(this.kU.UU(this.UU) * j2);
        } catch (Throwable th) {
        }
        do {
            this.kU.YD();
            try {
                Thread.sleep(this.kU.UU(this.bU) * j2);
            } catch (Throwable th2) {
            }
        } while (!this.kU.bU.get());
    }
}
