package qe;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class SZ {
    private static final /* synthetic */ SZ[] bU;
    public static final SZ gU;
    public static final SZ kU;
    private final int UU;

    static {
        int iUU = ZK.UU();
        int i = 490400356 ^ 2135679627;
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = Bf.UU();
        int i3 = ((~(-201903868)) & 1252283271) | ((~1252283271) & (-201903868));
        int i4 = (iUU2 | i3) & ((~iUU2) | (~i3));
        int iUU3 = C0478xe.UU();
        kU = new SZ(C0470xS.kU("3\u0010", (short) ((iUU3 | i4) & ((~iUU3) | (~i4)))), 0, i2);
        int iUU4 = GZ.UU();
        int i5 = (1670334306 | 1313348874) & ((~1670334306) | (~1313348874));
        int i6 = ((~i5) & iUU4) | ((~iUU4) & i5);
        int iUU5 = Bf.UU();
        int i7 = (iUU5 | (-1185735735)) & ((~iUU5) | (~(-1185735735)));
        int iUU6 = C0478xe.UU();
        int i8 = (iUU6 | (-239399308)) & ((~iUU6) | (~(-239399308)));
        int iUU7 = C0478xe.UU();
        short s = (short) ((iUU7 | i7) & ((~iUU7) | (~i7)));
        int iUU8 = C0478xe.UU();
        gU = new SZ(C0388nq.GU("4\u0010", s, (short) ((iUU8 | i8) & ((~iUU8) | (~i8)))), 1, i6);
        bU = kU();
    }

    private SZ(String str, int i, int i2) {
        this.UU = i2;
    }

    private static /* synthetic */ SZ[] kU() {
        SZ[] szArr = new SZ[(1782849000 | 1782849002) & ((~1782849000) | (~1782849002))];
        szArr[0] = kU;
        szArr[1] = gU;
        return szArr;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.UU);
    }
}
