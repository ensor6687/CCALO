package qe;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class QK {
    public static X509Certificate[] KU(ByteBuffer byteBuffer, CertificateFactory certificateFactory, SZ sz) throws IOException {
        ByteBuffer byteBufferGU = C0418qk.gU(byteBuffer);
        if (sz == SZ.gU) {
            byteBuffer.getInt();
            byteBuffer.getInt();
        }
        C0418qk.gU(byteBuffer);
        C0418qk.gU(byteBufferGU);
        ByteBuffer byteBufferGU2 = C0418qk.gU(byteBufferGU);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (byteBufferGU2.hasRemaining()) {
            int i2 = 1;
            while (i2 != 0) {
                int i3 = i ^ i2;
                i2 = (i & i2) << 1;
                i = i3;
            }
            byte[] bArrXU = OW.xU(byteBufferGU2);
            try {
                arrayList.add(new C0443ug((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrXU)), bArrXU));
            } catch (CertificateException e) {
                StringBuilder sb = new StringBuilder();
                int i4 = 149812825 ^ (-149799393);
                int i5 = ((~(-1286961799)) & 1286930787) | ((~1286930787) & (-1286961799));
                int iUU = qd.UU();
                short s = (short) (((~i4) & iUU) | ((~iUU) & i4));
                int iUU2 = qd.UU();
                throw new SecurityException(sb.append(TL.JU("[k1RHldVP\u0016\u001850b\u00153jC\u0004.-F\u0001!\u001a-|\u000bBk", s, (short) ((iUU2 | i5) & ((~iUU2) | (~i5))))).append(i).toString(), e);
            }
        }
        return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
    }

    public static C0511zV UU() {
        synchronized (QV.class) {
            C0511zV c0511zV = C0477xd.kU;
            if (c0511zV == null) {
                return new C0511zV();
            }
            C0477xd.kU = c0511zV.kU;
            c0511zV.kU = null;
            C0477xd.bU -= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
            return c0511zV;
        }
    }
}
