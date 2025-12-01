package qe;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: qe.xq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class AbstractC0479xq extends HX<File> {
    public String gU;
    public String kU;

    public AbstractC0479xq(String str, String str2) {
        this.kU = str;
        this.gU = str2;
    }

    private Object rXz(int i, Object... objArr) throws Throwable {
        FileOutputStream fileOutputStream;
        File file;
        FileOutputStream fileOutputStream2;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 4:
                C0222Hv c0222Hv = (C0222Hv) objArr[0];
                byte[] bArr = new byte[2048];
                InputStream inputStream = null;
                try {
                    InputStream inputStream2 = (InputStream) c0222Hv.VU.mnz(468651, new Object[0]);
                    try {
                        long jLongValue = ((Long) c0222Hv.VU.mnz(226603, new Object[0])).longValue();
                        File file2 = new File(this.kU);
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        file = new File(file2, this.gU);
                        fileOutputStream = new FileOutputStream(file);
                        long j = 0;
                        while (true) {
                            try {
                                int i2 = inputStream2.read(bArr);
                                if (i2 == -1) {
                                    fileOutputStream.flush();
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException unused2) {
                                    }
                                    return file;
                                }
                                j += i2;
                                fileOutputStream.write(bArr, 0, i2);
                                ((PX) JT.gdz(406853, new Object[0])).UU.post(new LX(this, j, jLongValue));
                            } catch (Throwable th) {
                                th = th;
                                inputStream = inputStream2;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                if (fileOutputStream == null) {
                                    throw th;
                                }
                                try {
                                    fileOutputStream.close();
                                    throw th;
                                } catch (IOException unused4) {
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            case 5:
            case 6:
            default:
                return super.mnz(iUU, objArr);
            case 7:
                C0222Hv c0222Hv2 = (C0222Hv) objArr[0];
                byte[] bArr2 = new byte[2048];
                InputStream inputStream3 = null;
                try {
                    InputStream inputStream4 = (InputStream) c0222Hv2.VU.mnz(206001, new Object[0]);
                    try {
                        long jLongValue2 = ((Long) c0222Hv2.VU.mnz(185403, new Object[0])).longValue();
                        File file3 = new File(this.kU);
                        if (!file3.exists()) {
                            file3.mkdirs();
                        }
                        file = new File(file3, this.gU);
                        fileOutputStream2 = new FileOutputStream(file);
                        long j2 = 0;
                        while (true) {
                            try {
                                int i3 = inputStream4.read(bArr2);
                                if (i3 == -1) {
                                    fileOutputStream2.flush();
                                    if (inputStream4 != null) {
                                        try {
                                            inputStream4.close();
                                        } catch (IOException unused5) {
                                        }
                                    }
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException unused6) {
                                    }
                                    return file;
                                }
                                long j3 = i3;
                                while (j3 != 0) {
                                    long j4 = j2 ^ j3;
                                    j3 = (j2 & j3) << 1;
                                    j2 = j4;
                                }
                                fileOutputStream2.write(bArr2, 0, i3);
                                ((PX) JT.gdz(406853, new Object[0])).UU.post(new LX(this, j2, jLongValue2));
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream3 = inputStream4;
                                if (inputStream3 != null) {
                                    try {
                                        inputStream3.close();
                                    } catch (IOException unused7) {
                                    }
                                }
                                if (fileOutputStream2 == null) {
                                    throw th;
                                }
                                try {
                                    fileOutputStream2.close();
                                    throw th;
                                } catch (IOException unused8) {
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream2 = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream2 = null;
                }
        }
    }

    public File HW(C0222Hv c0222Hv) throws IOException {
        return (File) rXz(365657, c0222Hv);
    }

    @Override // qe.HX
    public Object mnz(int i, Object... objArr) {
        return rXz(i, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.File, java.lang.Object] */
    @Override // qe.HX
    public /* bridge */ /* synthetic */ File ys(C0222Hv c0222Hv) throws Exception {
        return rXz(422304, c0222Hv);
    }
}
