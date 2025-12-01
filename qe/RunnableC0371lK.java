package qe;

import java.nio.ByteBuffer;

/* renamed from: qe.lK, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class RunnableC0371lK implements Runnable {
    public static byte[] VU(int[] iArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iArr.length * 4);
        int length = iArr.length;
        int i = 0;
        while (i < length) {
            byteBufferAllocate.putInt(iArr[i]);
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
        }
        return byteBufferAllocate.array();
    }

    @Override // java.lang.Runnable
    public void run() {
        VW.gU = VW.KU.toUpperCase();
    }
}
