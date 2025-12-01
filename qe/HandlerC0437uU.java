package qe;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;

/* renamed from: qe.uU, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class HandlerC0437uU extends Handler {
    final /* synthetic */ ServiceC0442uf UU;

    HandlerC0437uU(ServiceC0442uf serviceC0442uf) {
        this.UU = serviceC0442uf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v68, types: [int] */
    /* JADX WARN: Type inference failed for: r0v74, types: [int] */
    public static List gU(C0414qb c0414qb) throws CertificateException {
        int i = 0;
        ArrayList arrayList = new ArrayList();
        int i2 = (881888624 | 1192684963) & ((~881888624) | (~1192684963));
        int i3 = (i2 | (-1938190606)) & ((~i2) | (~(-1938190606)));
        int iUU = qd.UU();
        short s = (short) (((~i3) & iUU) | ((~iUU) & i3));
        int[] iArr = new int["\u0019owsu".length()];
        Xr xr = new Xr("\u0019owsu");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i4] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s ^ i4));
            i4++;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(new String(iArr, 0, i4));
            try {
                ByteBuffer byteBufferGU = C0418qk.gU(c0414qb.KU);
                while (byteBufferGU.hasRemaining()) {
                    try {
                        arrayList.add(QK.KU(C0418qk.gU(byteBufferGU), certificateFactory, c0414qb.PU));
                        int i5 = 1;
                        while (i5 != 0) {
                            int i6 = i ^ i5;
                            i5 = (i & i5) << 1;
                            i = i6;
                        }
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        StringBuilder sb = new StringBuilder();
                        int i7 = 1189015788 ^ 134333256;
                        short sUU = (short) (C0478xe.UU() ^ (((~(-1323241047)) & i7) | ((~i7) & (-1323241047))));
                        short sUU2 = (short) (C0478xe.UU() ^ (541320997 ^ (-541298288)));
                        int[] iArr2 = new int["ZD#y9\u000b\u001dE'\u0019A\u0002],y\u0004B\u0006nF\u0004bf>".length()];
                        Xr xr2 = new Xr("ZD#y9\u000b\u001dE'\u0019A\u0002],y\u0004B\u0006nF\u0004bf>");
                        short s2 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            int i8 = s2 * sUU2;
                            iArr2[s2] = abstractC0283bUUU2.kj(iBj - ((i8 | sUU) & ((~i8) | (~sUU))));
                            s2 = (s2 & 1) + (s2 | 1);
                        }
                        StringBuilder sbAppend = sb.append(new String(iArr2, 0, s2)).append(i);
                        int i9 = (1353555054 | 956292047) & ((~1353555054) | (~956292047));
                        int i10 = (i9 | 1750232371) & ((~i9) | (~1750232371));
                        int i11 = ((~1961159738) & 1961156289) | ((~1961156289) & 1961159738);
                        int iUU2 = ZK.UU();
                        short s3 = (short) (((~i10) & iUU2) | ((~iUU2) & i10));
                        int iUU3 = ZK.UU();
                        short s4 = (short) (((~i11) & iUU3) | ((~iUU3) & i11));
                        int[] iArr3 = new int["o3>B7@".length()];
                        Xr xr3 = new Xr("o3>B7@");
                        short s5 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            iArr3[s5] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - ((s3 & s5) + (s3 | s5))) - s4);
                            s5 = (s5 & 1) + (s5 | 1);
                        }
                        throw new SecurityException(sbAppend.append(new String(iArr3, 0, s5)).toString(), e);
                    }
                }
                return arrayList;
            } catch (IOException e2) {
                short sUU3 = (short) (KK.UU() ^ (((1329593773 | 435668426) & ((~1329593773) | (~435668426))) ^ (-1455963013)));
                int[] iArr4 = new int["/IPRJH\u0003VP\u007fQC>@zFBKKuD:rE:7=3??".length()];
                Xr xr4 = new Xr("/IPRJH\u0003VP\u007fQC>@zFBKKuD:rE:7=3??");
                int i12 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj2 = abstractC0283bUUU4.bj(iHm4);
                    int i13 = (sUU3 & sUU3) + (sUU3 | sUU3);
                    int i14 = (i13 & sUU3) + (i13 | sUU3);
                    int i15 = i12;
                    while (i15 != 0) {
                        int i16 = i14 ^ i15;
                        i15 = (i14 & i15) << 1;
                        i14 = i16;
                    }
                    while (iBj2 != 0) {
                        int i17 = i14 ^ iBj2;
                        iBj2 = (i14 & iBj2) << 1;
                        i14 = i17;
                    }
                    iArr4[i12] = abstractC0283bUUU4.kj(i14);
                    int i18 = 1;
                    while (i18 != 0) {
                        int i19 = i12 ^ i18;
                        i18 = (i12 & i18) << 1;
                        i12 = i19;
                    }
                }
                throw new SecurityException(new String(iArr4, 0, i12), e2);
            }
        } catch (CertificateException e3) {
            int i20 = ((1154881348 | 1406953261) & ((~1154881348) | (~1406953261))) ^ (-386539236);
            int iUU4 = Bf.UU();
            throw new RuntimeException(Lq.xU("!\u0012*KOr\u0018O\u0001S'20\u0013/\u000e\r3`/a2z\u001a\u0004\u001d|;\u000e^D\u001e\tWB'\tuy\u000b\u000e", (short) ((iUU4 | i20) & ((~iUU4) | (~i20)))), e3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.lang.Throwable] */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object obj;
        switch (message.what) {
            case 1:
                int iUU = C0333iU.UU();
                try {
                    Message messageObtain = Message.obtain((Handler) null, ((~(-953468946)) & iUU) | ((~iUU) & (-953468946)));
                    Bundle bundle = (Bundle) message.obj;
                    int i = ((~1408197654) & 1376053982) | ((~1376053982) & 1408197654);
                    int i2 = (i | (-32217355)) & ((~i) | (~(-32217355)));
                    int i3 = ((~(-521542774)) & 521549970) | ((~521549970) & (-521542774));
                    int iUU2 = Xe.UU();
                    messageObtain.obj = ((XK) bundle.getSerializable(LX.pU("UEk]", (short) ((iUU2 | i2) & ((~iUU2) | (~i2))), (short) (Xe.UU() ^ i3)))).AcU();
                    ServiceC0442uf serviceC0442uf = this.UU;
                    int i4 = ((~2039166058) & 2039160150) | ((~2039160150) & 2039166058);
                    int iUU3 = C0333iU.UU();
                    short s = (short) (((~i4) & iUU3) | ((~iUU3) & i4));
                    int[] iArr = new int["\u007ft>\u0007x".length()];
                    Xr xr = new Xr("\u007ft>\u0007x");
                    int i5 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = s;
                        int i6 = i5;
                        while (i6 != 0) {
                            int i7 = s2 ^ i6;
                            i6 = (s2 & i6) << 1;
                            s2 = i7 == true ? 1 : 0;
                        }
                        iArr[i5] = abstractC0283bUUU.kj(iBj - s2);
                        int i8 = 1;
                        while (i8 != 0) {
                            int i9 = i5 ^ i8;
                            i8 = (i5 & i8) << 1;
                            i5 = i9;
                        }
                    }
                    String str = new String(iArr, 0, i5);
                    int i10 = ((~38539084) & 38542614) | ((~38542614) & 38539084);
                    int iUU4 = GZ.UU();
                    short s3 = (short) (((~i10) & iUU4) | ((~iUU4) & i10));
                    short sUU = (short) (GZ.UU() ^ ((427000075 ^ 303523764) ^ 191142728));
                    int[] iArr2 = new int[",-".length()];
                    Xr xr2 = new Xr(",-");
                    int i11 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[i11] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (s3 + i11)) + sUU);
                        i11++;
                    }
                    String str2 = new String(iArr2, 0, i11);
                    try {
                        Class<?> cls = Class.forName(str);
                        Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
                        field.setAccessible(true);
                        obj = field.get(serviceC0442uf);
                    } catch (Throwable th) {
                        obj = null;
                    }
                    messageObtain.replyTo = (Messenger) obj;
                    message.replyTo.send(messageObtain);
                    break;
                } catch (Throwable th2) {
                    return;
                }
            default:
                super.handleMessage(message);
                break;
        }
    }
}
