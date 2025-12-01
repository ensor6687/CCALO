package qe;

import java.io.IOException;
import java.lang.reflect.Field;

/* renamed from: qe.zL, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0506zL extends AbstractC0436tw {
    public boolean bU;

    public C0506zL(InterfaceC0372lV interfaceC0372lV) {
        super(interfaceC0372lV);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] qe.ek.class) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v126, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v68, types: [int] */
    /* JADX WARN: Type inference failed for: r0v90, types: [java.lang.Throwable] */
    public static synchronized ServiceConnectionC0301ek UU() {
        Object obj;
        Object obj2;
        ServiceConnectionC0301ek serviceConnectionC0301ek;
        synchronized (ServiceConnectionC0301ek.class) {
            int i = (12337018 | (-12351085)) & ((~12337018) | (~(-12351085)));
            short sUU = (short) (KK.UU() ^ (1731201765 ^ (-1731211212)));
            int iUU = KK.UU();
            short s = (short) (((~i) & iUU) | ((~iUU) & i));
            int[] iArr = new int["\u001ew\u000e7^".length()];
            Xr xr = new Xr("\u001ew\u000e7^");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = s2 * s;
                iArr[s2] = abstractC0283bUUU.kj(iBj - ((i2 | sUU) & ((~i2) | (~sUU))));
                s2 = (s2 & 1) + (s2 | 1);
            }
            String str = new String(iArr, 0, s2);
            int i3 = (688693567 | (-688715428)) & ((~688693567) | (~(-688715428)));
            int i4 = 417913523 ^ (-417894909);
            int iUU2 = KK.UU();
            short s3 = (short) (((~i3) & iUU2) | ((~iUU2) & i3));
            int iUU3 = KK.UU();
            short s4 = (short) (((~i4) & iUU3) | ((~iUU3) & i4));
            int[] iArr2 = new int["\u0011{".length()];
            Xr xr2 = new Xr("\u0011{");
            int i5 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s5 = s3;
                int i6 = i5;
                while (i6 != 0) {
                    int i7 = s5 ^ i6;
                    i6 = (s5 & i6) << 1;
                    s5 = i7 == true ? 1 : 0;
                }
                iArr2[i5] = abstractC0283bUUU2.kj((iBj2 - s5) - s4);
                i5 = (i5 & 1) + (i5 | 1);
            }
            String str2 = new String(iArr2, 0, i5);
            try {
                Class<?> cls = Class.forName(str);
                Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
                field.setAccessible(true);
                obj = field.get(null);
            } catch (Throwable th) {
                obj = null;
            }
            if (((ServiceConnectionC0301ek) obj) == null) {
                ServiceConnectionC0301ek serviceConnectionC0301ek2 = new ServiceConnectionC0301ek();
                int i8 = (1120262230 | 2026799706) & ((~1120262230) | (~2026799706));
                int i9 = (i8 | (-973823608)) & ((~i8) | (~(-973823608)));
                int iUU4 = Xe.UU();
                short s6 = (short) (((~i9) & iUU4) | ((~iUU4) & i9));
                int[] iArr3 = new int["VI\u0011S,".length()];
                Xr xr3 = new Xr("VI\u0011S,");
                int i10 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int i11 = (s6 & s6) + (s6 | s6);
                    iArr3[i10] = abstractC0283bUUU3.kj((i11 & s6) + (i11 | s6) + i10 + abstractC0283bUUU3.bj(iHm3));
                    i10 = (i10 & 1) + (i10 | 1);
                }
                String str3 = new String(iArr3, 0, i10);
                int i12 = ((~1107364214) & 2055326870) | ((~2055326870) & 1107364214);
                int i13 = ((~947958344) & i12) | ((~i12) & 947958344);
                int iUU5 = GZ.UU();
                short s7 = (short) (((~i13) & iUU5) | ((~iUU5) & i13));
                int[] iArr4 = new int["-P".length()];
                Xr xr4 = new Xr("-P");
                int i14 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    int i15 = C0495yd.UU[i14 % C0495yd.UU.length] ^ ((s7 + s7) + i14);
                    while (iBj3 != 0) {
                        int i16 = i15 ^ iBj3;
                        iBj3 = (i15 & iBj3) << 1;
                        i15 = i16;
                    }
                    iArr4[i14] = abstractC0283bUUU4.kj(i15);
                    i14++;
                }
                String str4 = new String(iArr4, 0, i14);
                try {
                    Class<?> cls2 = Class.forName(str3);
                    Field field2 = 0 != 0 ? cls2.getField(str4) : cls2.getDeclaredField(str4);
                    field2.setAccessible(true);
                    field2.set(null, serviceConnectionC0301ek2);
                } catch (Throwable th2) {
                }
            }
            int i17 = (637657469 | 637659839) & ((~637657469) | (~637659839));
            int i18 = 828536980 ^ 186380489;
            int i19 = ((~981053058) & i18) | ((~i18) & 981053058);
            short sUU2 = (short) (GZ.UU() ^ i17);
            int iUU6 = GZ.UU();
            short s8 = (short) (((~i19) & iUU6) | ((~iUU6) & i19));
            int[] iArr5 = new int["?\n;F\f".length()];
            Xr xr5 = new Xr("?\n;F\f");
            short s9 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                short s10 = C0495yd.UU[s9 % C0495yd.UU.length];
                int i20 = (s9 * s8) + sUU2;
                iArr5[s9] = abstractC0283bUUU5.kj(iBj4 - ((s10 | i20) & ((~s10) | (~i20))));
                s9 = (s9 & 1) + (s9 | 1);
            }
            String str5 = new String(iArr5, 0, s9);
            int i21 = 1181286741 ^ (-1181297075);
            int iUU7 = Xe.UU();
            short s11 = (short) (((~i21) & iUU7) | ((~iUU7) & i21));
            int[] iArr6 = new int["`K".length()];
            Xr xr6 = new Xr("`K");
            int i22 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                iArr6[i22] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - (s11 + i22));
                i22++;
            }
            String str6 = new String(iArr6, 0, i22);
            try {
                Class<?> cls3 = Class.forName(str5);
                Field field3 = 0 != 0 ? cls3.getField(str6) : cls3.getDeclaredField(str6);
                field3.setAccessible(true);
                obj2 = field3.get(null);
            } catch (Throwable th3) {
                obj2 = null;
            }
            serviceConnectionC0301ek = (ServiceConnectionC0301ek) obj2;
        }
        return serviceConnectionC0301ek;
    }

    private Object lxz(int i, Object... objArr) throws IOException {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                return null;
            case 388:
                C0431tL c0431tL = (C0431tL) objArr[0];
                long jLongValue = ((Long) objArr[1]).longValue();
                if (this.bU) {
                    c0431tL.rCU(jLongValue);
                } else {
                    try {
                        super.LCU(c0431tL, jLongValue);
                    } catch (IOException e) {
                        this.bU = true;
                        mnz(334752, e);
                    }
                }
                return null;
            case 844:
                if (!this.bU) {
                    try {
                        super.close();
                    } catch (IOException e2) {
                        this.bU = true;
                        mnz(82402, e2);
                    }
                }
                return null;
            case 1317:
                if (!this.bU) {
                    try {
                        super.flush();
                    } catch (IOException e3) {
                        this.bU = true;
                        mnz(442902, e3);
                    }
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0436tw, qe.InterfaceC0372lV
    public void LCU(C0431tL c0431tL, long j) throws IOException {
        lxz(93088, c0431tL, Long.valueOf(j));
    }

    @Override // qe.AbstractC0436tw, qe.InterfaceC0372lV, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        lxz(253194, new Object[0]);
    }

    @Override // qe.AbstractC0436tw, qe.InterfaceC0372lV, java.io.Flushable
    public void flush() throws IOException {
        lxz(341217, new Object[0]);
    }

    @Override // qe.AbstractC0436tw, qe.InterfaceC0372lV
    public Object mnz(int i, Object... objArr) {
        return lxz(i, objArr);
    }
}
