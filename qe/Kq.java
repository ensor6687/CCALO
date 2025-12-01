package qe;

import android.content.Context;
import com.ws.WebSocketClient.ThreadType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Kq extends ZX {
    public Kq(C0425qx c0425qx) {
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-24855)) & ((~iUU) | (~(-24855))));
        int[] iArr = new int["f\u000b\u0011\r\u0018\u000ez\u0010\u001b\u000f\f\u0010".length()];
        Xr xr = new Xr("f\u000b\u0011\r\u0018\u000ez\u0010\u001b\u000f\f\u0010");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - s2);
            i = (i & 1) + (i | 1);
        }
        super(new String(iArr, 0, i), c0425qx, ThreadType.FINISH_THREAD);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object Npz(int r6, java.lang.Object... r7) {
        /*
            r2 = 0
            r1 = -430309761(0xffffffffe659fe7f, float:-2.5736204E23)
            int r0 = qe.Xe.UU()
            r1 = r1 ^ r0
            int r6 = r6 % r1
            switch(r6) {
                case 5: goto Le;
                default: goto Ld;
            }
        Ld:
            return r2
        Le:
            r0 = 0
            r3 = r7[r0]
            qe.Hv r3 = (qe.C0222Hv) r3
            r0 = 1
            r2 = r7[r0]
            qe.Kv r2 = (qe.C0234Kv) r2
            int r1 = r3.kU
            r0 = 200(0xc8, float:2.8E-43)
            r7 = 0
            if (r1 == r0) goto La8
            r0 = 410(0x19a, float:5.75E-43)
            if (r1 == r0) goto La8
            r0 = 414(0x19e, float:5.8E-43)
            if (r1 == r0) goto La8
            r0 = 501(0x1f5, float:7.02E-43)
            if (r1 == r0) goto La8
            r0 = 203(0xcb, float:2.84E-43)
            if (r1 == r0) goto La8
            r0 = 204(0xcc, float:2.86E-43)
            if (r1 == r0) goto La8
            r0 = 307(0x133, float:4.3E-43)
            if (r1 == r0) goto L4c
            r0 = 308(0x134, float:4.32E-43)
            if (r1 == r0) goto La8
            r0 = 404(0x194, float:5.66E-43)
            if (r1 == r0) goto La8
            r0 = 405(0x195, float:5.68E-43)
            if (r1 == r0) goto La8
            switch(r1) {
                case 300: goto La8;
                case 301: goto La8;
                case 302: goto L4c;
                default: goto L46;
            }
        L46:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            goto Lcb
        L4c:
            java.lang.String r6 = "f\u001b\u0014\u000e\u0018\f\u001b"
            r5 = 13363(0x3433, float:1.8726E-41)
            r4 = 3084(0xc0c, float:4.322E-42)
            int r0 = qe.GZ.UU()
            int r1 = ~r5
            r1 = r1 & r0
            int r0 = ~r0
            r0 = r0 & r5
            r1 = r1 | r0
            short r1 = (short) r1
            int r0 = qe.GZ.UU()
            r0 = r0 ^ r4
            short r0 = (short) r0
            java.lang.String r4 = qe.ServiceConnectionC0361kT.XU(r6, r1, r0)
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r4
            r0 = 360506(0x5803a, float:5.05177E-40)
            java.lang.Object r0 = r3.mnz(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto La8
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 257502(0x3edde, float:3.60837E-40)
            java.lang.Object r0 = r3.mnz(r0, r1)
            qe.dW r0 = (qe.C0295dW) r0
            int r1 = r0.bU
            r0 = -1
            if (r1 != r0) goto La8
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 324452(0x4f364, float:4.54654E-40)
            java.lang.Object r0 = r3.mnz(r0, r1)
            qe.dW r0 = (qe.C0295dW) r0
            boolean r0 = r0.vU
            if (r0 != 0) goto La8
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 494402(0x78b42, float:6.92805E-40)
            java.lang.Object r0 = r3.mnz(r0, r1)
            qe.dW r0 = (qe.C0295dW) r0
            boolean r0 = r0.PU
            if (r0 == 0) goto L46
        La8:
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 489252(0x77724, float:6.85588E-40)
            java.lang.Object r0 = r3.mnz(r0, r1)
            qe.dW r0 = (qe.C0295dW) r0
            boolean r0 = r0.xU
            if (r0 != 0) goto Lc9
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 247201(0x3c5a1, float:3.46402E-40)
            java.lang.Object r0 = r2.mnz(r0, r1)
            qe.dW r0 = (qe.C0295dW) r0
            boolean r0 = r0.xU
            if (r0 != 0) goto Lc9
            r7 = 1
        Lc9:
            goto L46
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.Kq.Npz(int, java.lang.Object[]):java.lang.Object");
    }

    public static boolean UU(C0222Hv c0222Hv, C0234Kv c0234Kv) {
        return ((Boolean) Npz(324455, c0222Hv, c0234Kv)).booleanValue();
    }

    private Object ipz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                this.bU.mnz(386267, new Object[0]);
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.reflect.Method] */
    public static void kU(String str, String str2) throws Throwable {
        Method declaredMethod;
        try {
            Class cls = Class.forName(str);
            boolean z = false;
            try {
                cls = cls.getDeclaredMethod(str2, new Class[0]);
                declaredMethod = cls;
            } catch (NoSuchMethodException e) {
                z = true;
                int i = ((~640453510) & 1272055516) | ((~1272055516) & 640453510);
                int i2 = ((~1845427936) & i) | ((~i) & 1845427936);
                int i3 = (1049028117 | 242156517) & ((~1049028117) | (~242156517));
                int i4 = (i3 | 820622335) & ((~i3) | (~820622335));
                int iUU = GZ.UU();
                short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
                short sUU = (short) (GZ.UU() ^ i4);
                int[] iArr = new int["<mh[}\u001c\u0013@[\r\u0010\u0012\u0007\u0016@~O\u007f$/%34".length()];
                Xr xr = new Xr("<mh[}\u001c\u0013@[\r\u0010\u0012\u0007\u0016@~O\u007f$/%34");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    int i5 = s2 * sUU;
                    iArr[s2] = abstractC0283bUUU.kj(((i5 | s) & ((~i5) | (~s))) + iBj);
                    int i6 = 1;
                    while (i6 != 0) {
                        int i7 = s2 ^ i6;
                        i6 = (s2 & i6) << 1;
                        s2 = i7 == true ? 1 : 0;
                    }
                }
                declaredMethod = cls.getDeclaredMethod(str2, Class.forName(new String(iArr, 0, s2)));
            }
            if (!z) {
                declaredMethod.invoke(null, new Object[0]);
                return;
            }
            Object[] objArr = new Object[1];
            int i8 = 1970684029 ^ 1458151052;
            int i9 = (i8 | 597660158) & ((~i8) | (~597660158));
            int iUU2 = C0333iU.UU();
            short s3 = (short) (((~i9) & iUU2) | ((~iUU2) & i9));
            int[] iArr2 = new int["H\f&\u0019W".length()];
            Xr xr2 = new Xr("H\f&\u0019W");
            int i10 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = C0495yd.UU[i10 % C0495yd.UU.length];
                int i11 = (s3 & i10) + (s3 | i10);
                iArr2[i10] = abstractC0283bUUU2.kj(iBj2 - ((s4 | i11) & ((~s4) | (~i11))));
                i10++;
            }
            Class<?> cls2 = Class.forName(new String(iArr2, 0, i10));
            Class<?>[] clsArr = new Class[0];
            Object[] objArr2 = new Object[0];
            int i12 = (((~1996266295) & 1321008028) | ((~1321008028) & 1996266295)) ^ (-943749255);
            int iUU3 = qd.UU();
            Method declaredMethod2 = cls2.getDeclaredMethod(ServiceConnectionC0361kT.gU("54", (short) (((~i12) & iUU3) | ((~iUU3) & i12))), clsArr);
            try {
                declaredMethod2.setAccessible(true);
                objArr[0] = (Context) declaredMethod2.invoke(null, objArr2);
                declaredMethod.invoke(null, objArr);
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            TK.UU(e3.getTargetException());
        } catch (Exception e4) {
        }
    }

    @Override // qe.ZX
    public Object mnz(int i, Object... objArr) {
        return ipz(i, objArr);
    }
}
