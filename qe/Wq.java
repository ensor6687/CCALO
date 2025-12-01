package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Wq extends C0248Px {
    public static final Wq KU = new Wq();

    /* JADX WARN: Illegal instructions before constructor call */
    private Wq() {
        int[] iArr = new int[32];
        int i = 0;
        while (i < 32) {
            iArr[i] = 5;
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        super(iArr);
    }

    public static Object wGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5:
                return KU;
            default:
                return null;
        }
    }
}
