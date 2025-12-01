package qe;

import java.io.IOException;
import java.nio.charset.Charset;
import okio.ByteString;

/* renamed from: qe.jw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public interface InterfaceC0353jw extends OV {
    int BcU() throws IOException;

    long BvU(ByteString byteString) throws IOException;

    byte[] DcU(long j) throws IOException;

    String FcU(long j) throws IOException;

    long FvU(ByteString byteString, long j) throws IOException;

    String GcU() throws IOException;

    long GvU(ByteString byteString, long j) throws IOException;

    long LcU(InterfaceC0372lV interfaceC0372lV) throws IOException;

    void OcU(C0431tL c0431tL, long j) throws IOException;

    String RcU(long j, Charset charset) throws IOException;

    long RvU(byte b) throws IOException;

    byte[] ScU() throws IOException;

    int TcU() throws IOException;

    boolean VvU() throws IOException;

    long acU() throws IOException;

    ByteString hcU() throws IOException;

    void icU(long j) throws IOException;

    long lcU() throws IOException;

    String mcU() throws IOException;

    @Override // qe.OV
    Object mnz(int i, Object... objArr);

    long mvU(ByteString byteString) throws IOException;

    String qcU() throws IOException;

    void rCU(long j) throws IOException;

    int read(byte[] bArr) throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean tcU(long j) throws IOException;

    short ucU() throws IOException;

    long xcU() throws IOException;

    String ycU(Charset charset) throws IOException;

    long yvU(byte b, long j) throws IOException;

    ByteString zcU(long j) throws IOException;
}
