package qe;

import java.io.File;
import java.util.concurrent.ThreadFactory;
import okio.ByteString;

/* renamed from: qe.ov, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ThreadFactoryC0394ov implements ThreadFactory {
    public final /* synthetic */ String UU;
    public final /* synthetic */ boolean bU;

    public ThreadFactoryC0394ov(String str, boolean z) {
        this.UU = str;
        this.bU = z;
    }

    private Object JVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3029:
                Thread thread = new Thread((Runnable) objArr[0], this.UU);
                thread.setDaemon(this.bU);
                return thread;
            default:
                return null;
        }
    }

    public static Object WVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                C0409qP c0409qP = (C0409qP) objArr[0];
                File file = (File) objArr[1];
                if (file != null) {
                    return new KH(c0409qP, file);
                }
                int iUU = qd.UU();
                short s = (short) (((~(-30258)) & iUU) | ((~iUU) & (-30258)));
                int iUU2 = qd.UU();
                short s2 = (short) ((iUU2 | (-26323)) & ((~iUU2) | (~(-26323))));
                int[] iArr = new int["$/-2\"*/YutV$* \u001f".length()];
                Xr xr = new Xr("$/-2\"*/YutV$* \u001f");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = s;
                    int i3 = i2;
                    while (i3 != 0) {
                        int i4 = s3 ^ i3;
                        i3 = (s3 & i3) << 1;
                        s3 = i4 == true ? 1 : 0;
                    }
                    int i5 = (s3 & iBj) + (s3 | iBj);
                    int i6 = s2;
                    while (i6 != 0) {
                        int i7 = i5 ^ i6;
                        i6 = (i5 & i6) << 1;
                        i5 = i7;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(i5);
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i2 ^ i8;
                        i8 = (i2 & i8) << 1;
                        i2 = i9;
                    }
                }
                throw new NullPointerException(new String(iArr, 0, i2));
            case 3:
            default:
                return null;
            case 4:
                return new C0303fH((C0409qP) objArr[0], (ByteString) objArr[1]);
        }
    }

    public static int bU(int i) {
        int iRotateRight = Integer.rotateRight(i, (1733767745 ^ 679006052) ^ 1328545059);
        int iRotateRight2 = Integer.rotateRight(i, C0478xe.UU() ^ ((214259757 | 42057441) & ((~214259757) | (~42057441))));
        return ((iRotateRight | iRotateRight2) & ((~iRotateRight) | (~iRotateRight2))) ^ Integer.rotateRight(i, 1361986681 ^ 1361986656);
    }

    public Object mnz(int i, Object... objArr) {
        return JVz(i, objArr);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return (Thread) JVz(245079, runnable);
    }
}
