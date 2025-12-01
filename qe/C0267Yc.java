package qe;

/* renamed from: qe.Yc, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public /* synthetic */ class C0267Yc {
    public static boolean UU = false;

    public static short PU(short s) {
        int i = s >>> 8;
        return (short) ((s << 8) | ((i + 255) - (i | 255)));
    }

    public static int UU(int i) {
        return (PU((short) i) << 16) | (PU((short) (i >>> 16)) & (KK.UU() ^ 376987031));
    }

    public static long kU(long j) {
        long jUU = UU((int) j);
        int i = 587866284 ^ 1136174363;
        int i2 = (i | 1622312343) & ((~i) | (~1622312343));
        long j2 = jUU << i2;
        long jUU2 = UU((int) (j >>> i2));
        long jBU = KK.bU() ^ (1079901530391516616L ^ (-7653084875248613281L));
        return j2 | ((jUU2 + jBU) - (jUU2 | jBU));
    }
}
