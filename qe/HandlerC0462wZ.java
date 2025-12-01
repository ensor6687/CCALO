package qe;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: qe.wZ, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class HandlerC0462wZ extends Handler {
    ServiceConnection UU;
    InterfaceC0250Qs bU;

    public HandlerC0462wZ(ServiceConnection serviceConnection, InterfaceC0250Qs interfaceC0250Qs) {
        super(Looper.getMainLooper());
        int i = ((~350545374) & 1969693537) | ((~1969693537) & 350545374);
        int i2 = ((~1636020675) & i) | ((~i) & 1636020675);
        int iUU = Bf.UU() ^ 1185736772;
        short sUU = (short) (C0333iU.UU() ^ i2);
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int[] iArr = new int["\u0004i\"?\u0012".length()];
        Xr xr = new Xr("\u0004i\"?\u0012");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((i3 * s) ^ sUU));
            i3++;
        }
        String str = new String(iArr, 0, i3);
        int i4 = ((~158629056) & 158620450) | ((~158620450) & 158629056);
        int iUU3 = C0333iU.UU();
        int i5 = 971516683 ^ (-20765954);
        int i6 = ((~i5) & iUU3) | ((~iUU3) & i5);
        int iUU4 = GZ.UU();
        String strBU = C0368kv.BU("\u0018\u0019", (short) ((iUU4 | i4) & ((~iUU4) | (~i4))), (short) (GZ.UU() ^ i6));
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(strBU) : cls.getDeclaredField(strBU);
            field.setAccessible(true);
            field.set(this, serviceConnection);
        } catch (Throwable th) {
        }
        int i7 = (1830286272 ^ 711949866) ^ 1199103738;
        int iUU5 = ZK.UU();
        String strPU = QS.PU("NA\tQ3", (short) ((iUU5 | i7) & ((~iUU5) | (~i7))));
        short sUU2 = (short) (Xe.UU() ^ ((910959312 ^ 892204083) ^ (-56721948)));
        int[] iArr2 = new int["\u000f9".length()];
        Xr xr2 = new Xr("\u000f9");
        int i8 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s2 = C0495yd.UU[i8 % C0495yd.UU.length];
            int i9 = sUU2 + sUU2;
            int i10 = (i9 & i8) + (i9 | i8);
            iArr2[i8] = abstractC0283bUUU2.kj((((~i10) & s2) | ((~s2) & i10)) + iBj);
            i8++;
        }
        String str2 = new String(iArr2, 0, i8);
        try {
            Class<?> cls2 = Class.forName(strPU);
            Field field2 = 0 != 0 ? cls2.getField(str2) : cls2.getDeclaredField(str2);
            field2.setAccessible(true);
            field2.set(this, interfaceC0250Qs);
        } catch (Throwable th2) {
        }
    }

    public static void vU(InputStream inputStream, byte[] bArr, int i) {
        int i2 = 0;
        while (i2 < i) {
            try {
                int i3 = inputStream.read(bArr, i2, i - i2);
                int i4 = ((~324240946) & 598168967) | ((~598168967) & 324240946);
                if (i3 == ((i4 | (-821351350)) & ((~i4) | (~(-821351350))))) {
                    return;
                } else {
                    i2 += i3;
                }
            } catch (Throwable th) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v107, types: [int] */
    /* JADX WARN: Type inference failed for: r0v127, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.lang.Throwable] */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object obj;
        Object obj2;
        switch (message.what) {
            case 2:
                synchronized (C0218Gk.KU) {
                    C0218Gk.kU--;
                    if (C0218Gk.kU == 0) {
                        try {
                            int i = ((~1148777923) & 194888761) | ((~194888761) & 1148777923);
                            int i2 = ((~(-1340432467)) & i) | ((~i) & (-1340432467));
                            int i3 = (1641936774 | (-1641933217)) & ((~1641936774) | (~(-1641933217)));
                            int iUU = KK.UU();
                            short s = (short) (((~i2) & iUU) | ((~iUU) & i2));
                            short sUU = (short) (KK.UU() ^ i3);
                            int[] iArr = new int["I&\u001bJq".length()];
                            Xr xr = new Xr("I&\u001bJq");
                            short s2 = 0;
                            while (xr.zm()) {
                                int iHm = xr.hm();
                                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (C0495yd.UU[s2 % C0495yd.UU.length] ^ ((s2 * sUU) + s)));
                                s2 = (s2 & 1) + (s2 | 1);
                            }
                            Object[] objArr = new Object[0];
                            int i4 = 455778257 ^ 837430599;
                            int i5 = (i4 | (-717279630)) & ((~i4) | (~(-717279630)));
                            int iUU2 = Xe.UU();
                            Method declaredMethod = Class.forName(new String(iArr, 0, s2)).getDeclaredMethod(C0470xS.UU("IJ", (short) (((~i5) & iUU2) | ((~iUU2) & i5))), new Class[0]);
                            try {
                                declaredMethod.setAccessible(true);
                                Context context = (Context) declaredMethod.invoke(null, objArr);
                                int i6 = (412705480 | (-412698349)) & ((~412705480) | (~(-412698349)));
                                int i7 = (923203202 | (-923196451)) & ((~923203202) | (~(-923196451)));
                                int iUU3 = qd.UU();
                                short s3 = (short) ((iUU3 | i6) & ((~iUU3) | (~i6)));
                                int iUU4 = qd.UU();
                                String strXU = ServiceConnectionC0361kT.XU("h]'qU", s3, (short) ((iUU4 | i7) & ((~iUU4) | (~i7))));
                                int i8 = ((1056359430 | 1166735069) & ((~1056359430) | (~1166735069))) ^ 2071738090;
                                int i9 = (1218668322 | 1218643546) & ((~1218668322) | (~1218643546));
                                int iUU5 = C0333iU.UU();
                                short s4 = (short) ((iUU5 | i8) & ((~iUU5) | (~i8)));
                                int iUU6 = C0333iU.UU();
                                short s5 = (short) ((iUU6 | i9) & ((~iUU6) | (~i9)));
                                int[] iArr2 = new int["\u0010@".length()];
                                Xr xr2 = new Xr("\u0010@");
                                int i10 = 0;
                                while (xr2.zm()) {
                                    int iHm2 = xr2.hm();
                                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                                    iArr2[i10] = abstractC0283bUUU2.kj(((i10 * s5) ^ s4) + abstractC0283bUUU2.bj(iHm2));
                                    i10++;
                                }
                                String str = new String(iArr2, 0, i10);
                                try {
                                    Class<?> cls = Class.forName(strXU);
                                    Field field = 0 != 0 ? cls.getField(str) : cls.getDeclaredField(str);
                                    field.setAccessible(true);
                                    obj = field.get(this);
                                } catch (Throwable th) {
                                    obj = null;
                                }
                                ServiceConnection serviceConnection = (ServiceConnection) obj;
                                int i11 = 852607519 ^ 1117105100;
                                int i12 = ((~(-1883507028)) & i11) | ((~i11) & (-1883507028));
                                int iUU7 = Xe.UU();
                                Class<?> cls2 = Class.forName(C0520zr.VU("k(\u001a\u0003\u001eBkSE@G)JOWi)m3S\u0001fN", (short) (((~i12) & iUU7) | ((~iUU7) & i12))));
                                Class<?>[] clsArr = new Class[1];
                                int i13 = ((~34541576) & 34563204) | ((~34563204) & 34541576);
                                int iUU8 = GZ.UU();
                                short s6 = (short) ((iUU8 | i13) & ((~iUU8) | (~i13)));
                                int[] iArr3 = new int["\u001c(\u001d*&\u001f\u0019a\u0016!\u001f$\u0014\u001c!Y}\u000f\u001b\u001e\u0010\t\nf\u0012\u0010\u000f\u0005\u0002\u0012\u0006\u000b\t".length()];
                                Xr xr3 = new Xr("\u001c(\u001d*&\u001f\u0019a\u0016!\u001f$\u0014\u001c!Y}\u000f\u001b\u001e\u0010\t\nf\u0012\u0010\u000f\u0005\u0002\u0012\u0006\u000b\t");
                                short s7 = 0;
                                while (xr3.zm()) {
                                    int iHm3 = xr3.hm();
                                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                    int iBj = abstractC0283bUUU3.bj(iHm3);
                                    int i14 = s6 + s7;
                                    while (iBj != 0) {
                                        int i15 = i14 ^ iBj;
                                        iBj = (i14 & iBj) << 1;
                                        i14 = i15;
                                    }
                                    iArr3[s7] = abstractC0283bUUU3.kj(i14);
                                    int i16 = 1;
                                    while (i16 != 0) {
                                        int i17 = s7 ^ i16;
                                        i16 = (s7 & i16) << 1;
                                        s7 = i17 == true ? 1 : 0;
                                    }
                                }
                                clsArr[0] = Class.forName(new String(iArr3, 0, s7));
                                Object[] objArr2 = {serviceConnection};
                                Method method = cls2.getMethod(C0317gZ.KU("ldW]aVDUadVOP", (short) (KK.UU() ^ (((~(-235619849)) & 235602970) | ((~235602970) & (-235619849))))), clsArr);
                                try {
                                    method.setAccessible(true);
                                    method.invoke(context, objArr2);
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } catch (Throwable th2) {
                        }
                        C0218Gk.gU = null;
                    }
                }
                Bundle bundle = (Bundle) message.obj;
                int i18 = ((~2025470974) & 1699154242) | ((~1699154242) & 2025470974);
                String strQU = C0300eb.QU("}r8\u0003b", (short) (ZK.UU() ^ (((~503136976) & i18) | ((~i18) & 503136976))));
                String strUU = C0290cX.uU(". ", (short) (ZK.UU() ^ (((~950924231) & 950911159) | ((~950911159) & 950924231))), (short) (ZK.UU() ^ (((~1685244507) & 1685239238) | ((~1685239238) & 1685244507))));
                try {
                    Class<?> cls3 = Class.forName(strQU);
                    Field field2 = 0 != 0 ? cls3.getField(strUU) : cls3.getDeclaredField(strUU);
                    field2.setAccessible(true);
                    obj2 = field2.get(this);
                } catch (Throwable th3) {
                    obj2 = null;
                }
                ((InterfaceC0250Qs) obj2).ZcU(bundle);
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }
}
