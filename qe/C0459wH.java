package qe;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;

/* renamed from: qe.wH, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0459wH extends C0228Jv {
    public final Method KU;
    public final Method PU;
    public final Class<?> bU;
    public final Method gU;
    public final Class<?> kU;

    public C0459wH(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.KU = method;
        this.gU = method2;
        this.PU = method3;
        this.bU = cls;
        this.kU = cls2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v40, types: [int] */
    private Object Cuz(int i, Object... objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str = null;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                try {
                    this.PU.invoke(null, (SSLSocket) objArr[0]);
                    return str;
                } catch (IllegalAccessException | InvocationTargetException unused) {
                    throw new AssertionError();
                }
            case 2:
                SSLSocket sSLSocket = (SSLSocket) objArr[0];
                List list = (List) objArr[2];
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int i2 = 0;
                while (i2 < size) {
                    Protocol protocol = (Protocol) list.get(i2);
                    if (protocol != Protocol.HTTP_1_0) {
                        arrayList.add(protocol.toString());
                    }
                    int i3 = 1;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                }
                try {
                    this.KU.invoke(null, sSLSocket, Proxy.newProxyInstance(C0228Jv.class.getClassLoader(), new Class[]{this.bU, this.kU}, new C0402pv(arrayList)));
                    return str;
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new AssertionError(e);
                }
            case 3:
            default:
                return super.mnz(iUU, objArr);
            case 4:
                try {
                    str = null;
                    C0402pv c0402pv = (C0402pv) Proxy.getInvocationHandler(this.gU.invoke(null, (SSLSocket) objArr[0]));
                    if (!c0402pv.bU && c0402pv.UU == null) {
                        Logger logger = AbstractC0217Fv.bU;
                        Level level = Level.INFO;
                        int iUU2 = Bf.UU();
                        short s = (short) ((iUU2 | (-12340)) & ((~iUU2) | (~(-12340))));
                        int iUU3 = Bf.UU();
                        short s2 = (short) (((~(-23417)) & iUU3) | ((~iUU3) & (-23417)));
                        int[] iArr = new int["no:\u000f#\u001daC\u000eJ@\u0005c^Y2uM\u0010z@l\u001d\u0017J\u0001ly2\nFXC\u0006L\u001fH\u0012u}a\u001b\f\u001bfG{o@\u0010Yi\u0012\u0002~q)~I\u001e#\u000b^5\u0005v=\u0003\u0007\"L\u0010\u0015.\u0002s?AK\u001fJ#uh0gE\u0010-".length()];
                        Xr xr = new Xr("no:\u000f#\u001daC\u000eJ@\u0005c^Y2uM\u0010z@l\u001d\u0017J\u0001ly2\nFXC\u0006L\u001fH\u0012u}a\u001b\f\u001bfG{o@\u0010Yi\u0012\u0002~q)~I\u001e#\u000b^5\u0005v=\u0003\u0007\"L\u0010\u0015.\u0002s?AK\u001fJ#uh0gE\u0010-");
                        short s3 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            int i5 = s3 * s2;
                            iArr[s3] = abstractC0283bUUU.kj(iBj - (((~s) & i5) | ((~i5) & s)));
                            s3 = (s3 & 1) + (s3 | 1);
                        }
                        logger.log(level, new String(iArr, 0, s3));
                    } else if (!c0402pv.bU) {
                        str = c0402pv.UU;
                    }
                    return str;
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    throw new AssertionError();
                }
        }
    }

    @Override // qe.C0228Jv
    public void ZC(SSLSocket sSLSocket, String str, List<Protocol> list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Cuz(87552, sSLSocket, str, list);
    }

    @Override // qe.C0228Jv
    public Object mnz(int i, Object... objArr) {
        return Cuz(i, objArr);
    }
}
