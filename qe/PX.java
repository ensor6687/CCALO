package qe;

import android.os.Handler;
import android.os.Looper;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class PX {
    public Handler UU;
    public YV bU;

    public PX(YV yv) {
        if (yv == null) {
            C0288bv c0288bv = new C0288bv();
            uq uqVar = new uq(new Rq());
            if (uqVar == null) {
                int iUU = KK.UU();
                throw new NullPointerException(uq.vU(")63030\u0012*0^xya15-\"", (short) (((~(-6318)) & iUU) | ((~iUU) & (-6318)))));
            }
            c0288bv.jU = uqVar;
            this.bU = (YV) c0288bv.mnz(169953, new Object[0]);
        } else {
            this.bU = yv;
        }
        this.UU = new Handler(Looper.getMainLooper());
    }

    private Object Zwz(int i, Object... objArr) {
        List<PW> listUnmodifiableList;
        List<PW> listUnmodifiableList2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                Object obj = objArr[0];
                JW jw = this.bU.pU;
                synchronized (jw) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<C0281bH> it2 = jw.gU.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next().gU);
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                }
                for (PW pw : listUnmodifiableList) {
                    if (obj.equals(pw.IcU().UU)) {
                        pw.cancel();
                    }
                }
                JW jw2 = this.bU.pU;
                synchronized (jw2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(jw2.PU);
                    Iterator<C0281bH> it3 = jw2.KU.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(it3.next().gU);
                    }
                    listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
                }
                for (PW pw2 : listUnmodifiableList2) {
                    if (obj.equals(pw2.IcU().UU)) {
                        pw2.cancel();
                    }
                }
                return null;
            case 2:
                String str = (String) objArr[0];
                C0288bv c0288bv = (C0288bv) this.bU.mnz(221453, new Object[0]);
                c0288bv.Ke.add(new C0383mq(str, false));
                this.bU = (YV) c0288bv.mnz(303853, new Object[0]);
                return this;
            case 3:
                String str2 = (String) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                C0288bv c0288bv2 = (C0288bv) this.bU.mnz(396553, new Object[0]);
                c0288bv2.Ke.add(new C0383mq(str2, zBooleanValue));
                this.bU = (YV) c0288bv2.mnz(329603, new Object[0]);
                return this;
            case 4:
                GX gx = (GX) objArr[0];
                HX hx = (HX) objArr[1];
                if (hx == null) {
                    hx = HX.bU;
                }
                gx.KU.mnz(154859, new Lq(this, hx));
                return null;
            case 5:
                InterfaceC0411qW interfaceC0411qW = this.bU.iU;
                if (interfaceC0411qW == null) {
                    Object[] objArr2 = new Object[0];
                    short sUU = (short) (qd.UU() ^ (-30635));
                    int iUU = qd.UU();
                    short s = (short) ((iUU | (-1910)) & ((~iUU) | (~(-1910))));
                    int[] iArr = new int["R2n1\u007f\fKkZYoqMP\"u\bQDlb\u0018zUI#g\u001d/2r7C\u0002=LGl^/4:\u000fI\u001c\u0019JT!l\u001bF<EO\u001a$W1*&iD8\rSp\u001e(~".length()];
                    Xr xr = new Xr("R2n1\u007f\fKkZYoqMP\"u\bQDlb\u0018zUI#g\u001d/2r7C\u0002=LGl^/4:\u000fI\u001c\u0019JT!l\u001bF<EO\u001a$W1*&iD8\rSp\u001e(~");
                    short s2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        int i2 = s2 * s;
                        iArr[s2] = abstractC0283bUUU.kj(iBj - ((i2 | sUU) & ((~i2) | (~sUU))));
                        int i3 = 1;
                        while (i3 != 0) {
                            int i4 = s2 ^ i3;
                            i3 = (s2 & i3) << 1;
                            s2 = i4 == true ? 1 : 0;
                        }
                    }
                    RunnableC0316gX.eRz(324452, new String(iArr, 0, s2), objArr2);
                }
                if (interfaceC0411qW instanceof InterfaceC0326hX) {
                    return (SX) ((InterfaceC0326hX) interfaceC0411qW).mnz(288399, new Object[0]);
                }
                return null;
            case 6:
                PW pw3 = (PW) objArr[0];
                Exception exc = (Exception) objArr[1];
                HX hx2 = (HX) objArr[2];
                if (hx2 == null) {
                    return null;
                }
                this.UU.post(new RunnableC0316gX(this, hx2, pw3, exc));
                return null;
            case 7:
                PW pw4 = (PW) objArr[0];
                Object obj2 = objArr[1];
                HX hx3 = (HX) objArr[2];
                if (hx3 == null) {
                    return null;
                }
                this.UU.post(new KX(this, hx3, pw4, obj2));
                return null;
            case 8:
                this.bU = (YV) ((C0288bv) ((C0288bv) this.bU.mnz(242053, new Object[0])).mnz(473822, (SSLSocketFactory) YP.DGz(458356, (InputStream[]) objArr[0], null, null))).mnz(453203, new Object[0]);
                return null;
            case 9:
                this.bU = (YV) ((C0288bv) ((C0288bv) this.bU.mnz(314153, new Object[0])).mnz(412022, (SSLSocketFactory) YP.DGz(458356, (InputStream[]) objArr[0], (InputStream) objArr[1], (String) objArr[2]))).mnz(365653, new Object[0]);
                return null;
            case 10:
                this.bU = (YV) ((C0288bv) ((C0288bv) this.bU.mnz(144203, new Object[0])).mnz(56655, Long.valueOf(((Integer) objArr[0]).intValue()), (TimeUnit) objArr[1])).mnz(473803, new Object[0]);
                return null;
            case 11:
                this.bU = (YV) ((C0288bv) ((C0288bv) this.bU.mnz(448053, new Object[0])).mnz(432612, (HostnameVerifier) objArr[0])).mnz(200853, new Object[0]);
                return null;
            case 12:
                this.bU = (YV) ((C0288bv) ((C0288bv) this.bU.mnz(144203, new Object[0])).mnz(386269, Long.valueOf(((Integer) objArr[0]).intValue()), (TimeUnit) objArr[1])).mnz(329603, new Object[0]);
                return null;
            case 13:
                this.bU = (YV) ((C0288bv) ((C0288bv) this.bU.mnz(200853, new Object[0])).mnz(391423, Long.valueOf(((Integer) objArr[0]).intValue()), (TimeUnit) objArr[1])).mnz(169953, new Object[0]);
                return null;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return Zwz(i, objArr);
    }
}
