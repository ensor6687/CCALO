package qe;

import java.io.IOException;
import java.nio.ByteBuffer;
import okio.ByteString;

/* renamed from: qe.fH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0303fH extends AbstractC0246Pv {
    public final /* synthetic */ ByteString UU;
    public final /* synthetic */ C0409qP bU;

    public C0303fH(C0409qP c0409qP, ByteString byteString) {
        this.bU = c0409qP;
        this.UU = byteString;
    }

    private Object XRz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                return Long.valueOf(this.UU.size());
            case 2:
                return this.bU;
            case 3:
                ((InterfaceC0229Jw) objArr[0]).NCU(this.UU);
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    public static byte[] vU(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((208105582 ^ 753671677) ^ 546008471);
        byteBufferAllocate.putInt(i);
        return byteBufferAllocate.array();
    }

    @Override // qe.AbstractC0246Pv
    public void Kl(InterfaceC0229Jw interfaceC0229Jw) throws IOException {
        XRz(92703, interfaceC0229Jw);
    }

    @Override // qe.AbstractC0246Pv
    public long Zl() throws IOException {
        return ((Long) XRz(494401, new Object[0])).longValue();
    }

    @Override // qe.AbstractC0246Pv
    public Object mnz(int i, Object... objArr) {
        return XRz(i, objArr);
    }
}
