package qe;

import java.io.Closeable;

/* renamed from: qe.Xv, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0265Xv implements Closeable {
    public static int PU = 8192;
    public final /* synthetic */ C0501yv KU;
    public final long UU;
    public final String bU;
    public final OV[] gU;
    public final long[] kU;

    private C0265Xv(C0501yv c0501yv, String str, long j, OV[] ovArr, long[] jArr) {
        this.KU = c0501yv;
        this.bU = str;
        this.UU = j;
        this.gU = ovArr;
        this.kU = jArr;
    }

    public /* synthetic */ C0265Xv(C0501yv c0501yv, String str, long j, OV[] ovArr, long[] jArr, RunnableC0251Qv runnableC0251Qv) {
        this(c0501yv, str, j, ovArr, jArr);
    }

    private Object CGz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return Long.valueOf(this.kU[((Integer) objArr[0]).intValue()]);
            case 2:
                return this.bU;
            case 844:
                OV[] ovArr = this.gU;
                int length = ovArr.length;
                for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
                    C0269Yv.nBz(36055, ovArr[i2]);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        CGz(356194, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return CGz(i, objArr);
    }
}
