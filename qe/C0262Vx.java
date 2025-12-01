package qe;

/* renamed from: qe.Vx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final /* synthetic */ class C0262Vx {
    public static int UU = 0;

    public static void PU(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4 = (i4 & 1) + (i4 | 1)) {
            int i5 = (i & i4) + (i | i4);
            byte b = bArr[i5];
            byte b2 = bArr2[i2 + i4];
            bArr[i5] = (byte) ((b | b2) & ((~b) | (~b2)));
        }
    }
}
