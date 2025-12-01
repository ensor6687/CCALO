package qe;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* renamed from: qe.xV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0472xV {
    public static final C0472xV gU = new C0447vL();
    public long UU;
    public long bU;
    public boolean kU;

    private Object cXz(int i, Object... objArr) throws InterruptedIOException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                this.kU = false;
                return this;
            case 2:
                this.bU = 0L;
                return this;
            case 3:
                long jLongValue = ((Long) objArr[0]).longValue();
                TimeUnit timeUnit = (TimeUnit) objArr[1];
                if (jLongValue > 0) {
                    if (timeUnit == null) {
                        throw new IllegalArgumentException(ServiceConnectionC0361kT.XU("\u007fyu\u0002.LM1\u0001\t\u0001\u0002", (short) (ZK.UU() ^ 16496), (short) (ZK.UU() ^ 18280)));
                    }
                    long jNanoTime = System.nanoTime();
                    long nanos = timeUnit.toNanos(jLongValue);
                    while (nanos != 0) {
                        long j = jNanoTime ^ nanos;
                        nanos = (jNanoTime & nanos) << 1;
                        jNanoTime = j;
                    }
                    return (C0472xV) mnz(303855, Long.valueOf(jNanoTime));
                }
                int iUU = C0478xe.UU();
                short s = (short) (((~(-32718)) & iUU) | ((~iUU) & (-32718)));
                int iUU2 = C0478xe.UU();
                short s2 = (short) ((iUU2 | (-19440)) & ((~iUU2) | (~(-19440))));
                int[] iArr = new int[" j\u000e2k*:\bf\u0019gt7f\u0013".length()];
                Xr xr = new Xr(" j\u000e2k*:\bf\u0019gt7f\u0013");
                short s3 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i2 = s3 * s2;
                    int i3 = ((~s) & i2) | ((~i2) & s);
                    while (iBj != 0) {
                        int i4 = i3 ^ iBj;
                        iBj = (i3 & iBj) << 1;
                        i3 = i4;
                    }
                    iArr[s3] = abstractC0283bUUU.kj(i3);
                    int i5 = 1;
                    while (i5 != 0) {
                        int i6 = s3 ^ i5;
                        i5 = (s3 & i5) << 1;
                        s3 = i6 == true ? 1 : 0;
                    }
                }
                throw new IllegalArgumentException(new String(iArr, 0, s3) + jLongValue);
            case 4:
                if (this.kU) {
                    return Long.valueOf(this.UU);
                }
                int iUU3 = KK.UU();
                short s4 = (short) (((~(-25830)) & iUU3) | ((~iUU3) & (-25830)));
                int[] iArr2 = new int["4\u000f+I@\u007f)F\t[R".length()];
                Xr xr2 = new Xr("4\u000f+I@\u007f)F\t[R");
                int i7 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s5 = C0495yd.UU[i7 % C0495yd.UU.length];
                    short s6 = s4;
                    int i8 = i7;
                    while (i8 != 0) {
                        int i9 = s6 ^ i8;
                        i8 = (s6 & i8) << 1;
                        s6 = i9 == true ? 1 : 0;
                    }
                    iArr2[i7] = abstractC0283bUUU2.kj(iBj2 - (((~s6) & s5) | ((~s5) & s6)));
                    i7++;
                }
                throw new IllegalStateException(new String(iArr2, 0, i7));
            case 5:
                long jLongValue2 = ((Long) objArr[0]).longValue();
                this.kU = true;
                this.UU = jLongValue2;
                return this;
            case 6:
                return Boolean.valueOf(this.kU);
            case 7:
                if (Thread.interrupted()) {
                    throw new InterruptedIOException(C0317gZ.KU("\u0011\u0004\r~y{6~\u0003\bw\u0004\u0003\u0005~\u0002qo", (short) (qd.UU() ^ (-302))));
                }
                if (!this.kU || this.UU - System.nanoTime() > 0) {
                    return null;
                }
                int iUU4 = ZK.UU();
                throw new InterruptedIOException(ServiceConnectionC0361kT.gU("@@;=D@D:sE723731", (short) ((iUU4 | 19702) & ((~iUU4) | (~19702)))));
            case 8:
                long jLongValue3 = ((Long) objArr[0]).longValue();
                TimeUnit timeUnit2 = (TimeUnit) objArr[1];
                if (jLongValue3 >= 0) {
                    if (timeUnit2 != null) {
                        this.bU = timeUnit2.toNanos(jLongValue3);
                        return this;
                    }
                    int iUU5 = Bf.UU();
                    short s7 = (short) ((iUU5 | (-13448)) & ((~iUU5) | (~(-13448))));
                    int[] iArr3 = new int["\u001b\u0015\u0011\u001dIghL\f\u0014\f\r".length()];
                    Xr xr3 = new Xr("\u001b\u0015\u0011\u001dIghL\f\u0014\f\r");
                    int i10 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        int i11 = ((~i10) & s7) | ((~s7) & i10);
                        iArr3[i10] = abstractC0283bUUU3.kj((i11 & iBj3) + (i11 | iBj3));
                        i10 = (i10 & 1) + (i10 | 1);
                    }
                    throw new IllegalArgumentException(new String(iArr3, 0, i10));
                }
                int iUU6 = Xe.UU();
                short s8 = (short) (((~(-10910)) & iUU6) | ((~iUU6) & (-10910)));
                short sUU = (short) (Xe.UU() ^ (-29205));
                int[] iArr4 = new int["MAD;DIGq\ro~\bl".length()];
                Xr xr4 = new Xr("MAD;DIGq\ro~\bl");
                int i12 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj4 = abstractC0283bUUU4.bj(iHm4);
                    short s9 = s8;
                    int i13 = i12;
                    while (i13 != 0) {
                        int i14 = s9 ^ i13;
                        i13 = (s9 & i13) << 1;
                        s9 = i14 == true ? 1 : 0;
                    }
                    iArr4[i12] = abstractC0283bUUU4.kj((s9 + iBj4) - sUU);
                    i12++;
                }
                throw new IllegalArgumentException(new String(iArr4, 0, i12) + jLongValue3);
            case 9:
                return Long.valueOf(this.bU);
            default:
                return null;
        }
    }

    public void LKU() throws IOException {
        cXz(180257, new Object[0]);
    }

    public Object mnz(int i, Object... objArr) {
        return cXz(i, objArr);
    }
}
