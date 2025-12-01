package qe;

import java.util.concurrent.TimeUnit;

/* renamed from: qe.dW, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0295dW {
    public static final C0295dW BU;
    public static final C0295dW GU;
    public final int KU;
    public final boolean PU;
    public final boolean QU;
    public String UU;
    public final boolean VU;
    public final boolean XU;
    public final int bU;
    public final int gU;
    public final int kU;
    public final boolean uU;
    public final boolean vU;
    public final boolean xU;

    static {
        ZW zw = new ZW();
        zw.gU = true;
        GU = (C0295dW) zw.mnz(97851, new Object[0]);
        ZW zw2 = new ZW();
        zw2.vU = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (2147483647 >= 0) {
            long seconds = timeUnit.toSeconds(Integer.MAX_VALUE);
            zw2.bU = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            BU = (C0295dW) zw2.mnz(442901, new Object[0]);
            return;
        }
        int iUU = Xe.UU();
        short s = (short) (((~(-11285)) & iUU) | ((~iUU) & (-11285)));
        int iUU2 = Xe.UU();
        short s2 = (short) ((iUU2 | (-31029)) & ((~iUU2) | (~(-31029))));
        int[] iArr = new int["q9HE.z\u0004\u001c<\u0013KzL\u000f".length()];
        Xr xr = new Xr("q9HE.z\u0004\u001c<\u0013KzL\u000f");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (s & s) + (s | s);
            int i2 = s3 * s2;
            int i3 = C0495yd.UU[s3 % C0495yd.UU.length] ^ ((i & i2) + (i | i2));
            iArr[s3] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
        }
        throw new IllegalArgumentException(new String(iArr, 0, s3) + Integer.MAX_VALUE);
    }

    private C0295dW(ZW zw) {
        this.QU = zw.gU;
        this.xU = zw.KU;
        this.bU = zw.UU;
        this.KU = -1;
        this.PU = false;
        this.vU = false;
        this.VU = false;
        this.kU = zw.bU;
        this.gU = zw.kU;
        this.uU = zw.vU;
        this.XU = zw.PU;
    }

    public /* synthetic */ C0295dW(ZW zw, C0299eW c0299eW) {
        this(zw);
    }

    private C0295dW(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, String str) {
        this.QU = z;
        this.xU = z2;
        this.bU = i;
        this.KU = i2;
        this.PU = z3;
        this.vU = z4;
        this.VU = z5;
        this.kU = i3;
        this.gU = i4;
        this.uU = z6;
        this.XU = z7;
        this.UU = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a3  */
    /* JADX WARN: Type inference failed for: r0v120, types: [int] */
    /* JADX WARN: Type inference failed for: r0v135, types: [int] */
    /* JADX WARN: Type inference failed for: r0v153, types: [int] */
    /* JADX WARN: Type inference failed for: r0v180, types: [int] */
    /* JADX WARN: Type inference failed for: r0v248, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object cRz(int r29, java.lang.Object... r30) {
        /*
            Method dump skipped, instructions count: 1422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0295dW.cRz(int, java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v141, types: [int] */
    private Object nRz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return Boolean.valueOf(this.XU);
            case 2:
                return Integer.valueOf(this.KU);
            case 7:
                StringBuilder sb = new StringBuilder();
                if (this.QU) {
                    int iUU = C0333iU.UU();
                    sb.append(uq.vU("{}8oruwuA6", (short) (((~6878) & iUU) | ((~iUU) & 6878))));
                }
                if (this.xU) {
                    short sUU = (short) (ZK.UU() ^ 19081);
                    int iUU2 = ZK.UU();
                    short s = (short) (((~28974) & iUU2) | ((~iUU2) & 28974));
                    int[] iArr = new int["X\u000fu\u0004.h%OOz".length()];
                    Xr xr = new Xr("X\u000fu\u0004.h%OOz");
                    short s2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i2 = s2 * s;
                        iArr[s2] = abstractC0283bUUU.kj(iBj - (((~sUU) & i2) | ((~i2) & sUU)));
                        s2 = (s2 & 1) + (s2 | 1);
                    }
                    sb.append(new String(iArr, 0, s2));
                }
                int i3 = this.bU;
                int iUU3 = GZ.UU();
                String strBU = C0368kv.BU("MB", (short) (((~2357) & iUU3) | ((~iUU3) & 2357)), (short) (GZ.UU() ^ 2078));
                if (i3 != -1) {
                    int iUU4 = C0478xe.UU();
                    short s3 = (short) (((~(-16392)) & iUU4) | ((~iUU4) & (-16392)));
                    int[] iArr2 = new int["\u0015\b\u001eQ\u0005\n\u0007]".length()];
                    Xr xr2 = new Xr("\u0015\b\u001eQ\u0005\n\u0007]");
                    int i4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i5 = s3 + s3;
                        int i6 = (i5 & s3) + (i5 | s3);
                        int i7 = i4;
                        while (i7 != 0) {
                            int i8 = i6 ^ i7;
                            i7 = (i6 & i7) << 1;
                            i6 = i8;
                        }
                        iArr2[i4] = abstractC0283bUUU2.kj((i6 & iBj2) + (i6 | iBj2));
                        i4 = (i4 & 1) + (i4 | 1);
                    }
                    sb.append(new String(iArr2, 0, i4)).append(this.bU).append(strBU);
                }
                if (this.KU != -1) {
                    sb.append(Lq.xU("EG\u001c1bxLd\u0007", (short) (KK.UU() ^ (-8587)))).append(this.KU).append(strBU);
                }
                if (this.PU) {
                    int iUU5 = KK.UU();
                    short s4 = (short) (((~(-21333)) & iUU5) | ((~iUU5) & (-21333)));
                    int iUU6 = KK.UU();
                    sb.append(LX.pU("Q\u0006\u0002w\u0013GmJW", s4, (short) (((~(-5732)) & iUU6) | ((~iUU6) & (-5732)))));
                }
                if (this.vU) {
                    int iUU7 = GZ.UU();
                    sb.append(C0470xS.UU("IO=HFA\u000b\u007f", (short) ((iUU7 | 9096) & ((~iUU7) | (~9096)))));
                }
                if (this.VU) {
                    int iUU8 = qd.UU();
                    short s5 = (short) (((~(-12086)) & iUU8) | ((~iUU8) & (-12086)));
                    int iUU9 = qd.UU();
                    short s6 = (short) (((~(-21097)) & iUU9) | ((~iUU9) & (-21097)));
                    int[] iArr3 = new int["r{z|6|p\u0003nzxtr\u0007x@5".length()];
                    Xr xr3 = new Xr("r{z|6|p\u0003nzxtr\u0007x@5");
                    int i9 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3) - (s5 + i9);
                        iArr3[i9] = abstractC0283bUUU3.kj((iBj3 & s6) + (iBj3 | s6));
                        i9++;
                    }
                    sb.append(new String(iArr3, 0, i9));
                }
                if (this.kU != -1) {
                    short sUU2 = (short) (qd.UU() ^ (-12918));
                    int iUU10 = qd.UU();
                    short s7 = (short) ((iUU10 | (-29866)) & ((~iUU10) | (~(-29866))));
                    int[] iArr4 = new int["Qv^Z\u0012c\b\u0004=l".length()];
                    Xr xr4 = new Xr("Qv^Z\u0012c\b\u0004=l");
                    int i10 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj4 = abstractC0283bUUU4.bj(iHm4);
                        int i11 = i10 * s7;
                        int i12 = (i11 | sUU2) & ((~i11) | (~sUU2));
                        while (iBj4 != 0) {
                            int i13 = i12 ^ iBj4;
                            iBj4 = (i12 & iBj4) << 1;
                            i12 = i13;
                        }
                        iArr4[i10] = abstractC0283bUUU4.kj(i12);
                        i10++;
                    }
                    sb.append(new String(iArr4, 0, i10)).append(this.kU).append(strBU);
                }
                if (this.gU != -1) {
                    int iUU11 = C0333iU.UU();
                    short s8 = (short) (((~30910) & iUU11) | ((~iUU11) & 30910));
                    int[] iArr5 = new int["_\f=\u001d4\u0004\\H\u0003t".length()];
                    Xr xr5 = new Xr("_\f=\u001d4\u0004\\H\u0003t");
                    short s9 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        int iBj5 = abstractC0283bUUU5.bj(iHm5);
                        short s10 = C0495yd.UU[s9 % C0495yd.UU.length];
                        int i14 = s8 + s9;
                        iArr5[s9] = abstractC0283bUUU5.kj(iBj5 - (((~i14) & s10) | ((~s10) & i14)));
                        int i15 = 1;
                        while (i15 != 0) {
                            int i16 = s9 ^ i15;
                            i15 = (s9 & i15) << 1;
                            s9 = i16 == true ? 1 : 0;
                        }
                    }
                    sb.append(new String(iArr5, 0, s9)).append(this.gU).append(strBU);
                }
                if (this.uU) {
                    int iUU12 = C0333iU.UU();
                    short s11 = (short) (((~2115) & iUU12) | ((~iUU12) & 2115));
                    int[] iArr6 = new int["@>;Gy51v,)*.*(na".length()];
                    Xr xr6 = new Xr("@>;Gy51v,)*.*(na");
                    short s12 = 0;
                    while (xr6.zm()) {
                        int iHm6 = xr6.hm();
                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                        int iBj6 = abstractC0283bUUU6.bj(iHm6);
                        int i17 = (s11 & s12) + (s11 | s12);
                        iArr6[s12] = abstractC0283bUUU6.kj((i17 & iBj6) + (i17 | iBj6));
                        int i18 = 1;
                        while (i18 != 0) {
                            int i19 = s12 ^ i18;
                            i18 = (s12 & i18) << 1;
                            s12 = i19 == true ? 1 : 0;
                        }
                    }
                    sb.append(new String(iArr6, 0, s12));
                }
                if (this.XU) {
                    int iUU13 = GZ.UU();
                    sb.append(C0317gZ.KU("\u0012\u0012N\u0015\u0012\u007f\f\u0010\u0002\n\f\u0006C6", (short) ((iUU13 | 24052) & ((~iUU13) | (~24052)))));
                }
                if (sb.length() == 0) {
                    return "";
                }
                sb.delete(sb.length() - 2, sb.length());
                return sb.toString();
            case 4856:
                String str = this.UU;
                if (str != null) {
                    return str;
                }
                String str2 = (String) nRz(293557, new Object[0]);
                this.UU = str2;
                return str2;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return nRz(i, objArr);
    }

    public String toString() {
        return (String) nRz(25456, new Object[0]);
    }
}
