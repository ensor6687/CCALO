package qe;

import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: qe.vH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0445vH implements InterfaceC0372lV {
    C0445vH() {
    }

    public static long kU(ByteBuffer byteBuffer) {
        JL.VU(byteBuffer);
        int iPosition = byteBuffer.position();
        int i = 16;
        while (i != 0) {
            int i2 = iPosition ^ i;
            i = (iPosition & i) << 1;
            iPosition = i2;
        }
        return GH.KU(byteBuffer, iPosition);
    }

    private Object muz(int i, Object... objArr) throws IOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 388:
                ((C0431tL) objArr[0]).rCU(((Long) objArr[1]).longValue());
                break;
            case 844:
                break;
            case 1317:
                break;
            case 4252:
                break;
        }
        return null;
    }

    @Override // qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        muz(252738, c0431tL, Long.valueOf(j));
    }

    @Override // qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        muz(412844, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        muz(217617, new Object[0]);
    }

    @Override // qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return muz(i, objArr);
    }

    @Override // qe.InterfaceC0372lV
    public C0472xV sCU() {
        return (C0472xV) muz(323552, new Object[0]);
    }
}
