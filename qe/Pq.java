package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Pq extends C0248Px {
    public static final Pq KU = new Pq();

    /* JADX WARN: Illegal instructions before constructor call */
    private Pq() {
        int[] iArr = new int[288];
        int i = 0;
        while (i < 144) {
            iArr[i] = 8;
            i = (i & 1) + (i | 1);
        }
        while (i < 256) {
            iArr[i] = 9;
            i++;
        }
        while (i < 280) {
            iArr[i] = 7;
            i++;
        }
        while (i < 288) {
            iArr[i] = 8;
            i = (i & 1) + (i | 1);
        }
        super(iArr);
    }

    public static Object qwz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 5:
                return KU;
            default:
                return null;
        }
    }
}
