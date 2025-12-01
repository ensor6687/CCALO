package qe;

import androidx.exifinterface.media.ExifInterface;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: qe.hx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0330hx {
    public final C0230Jx vU;
    public final Map<String, List<String>> PU = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    public final C0280ax VU = new C0280ax();
    public boolean KU = false;
    public String bU = null;
    public int UU = -1;
    public String kU = null;
    public String gU = null;

    C0330hx(C0230Jx c0230Jx) {
        this.vU = c0230Jx;
        this.PU.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v59, types: [int] */
    private Object URz(int i, Object... objArr) {
        String str;
        String str2;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str3 = (String) objArr[0];
                String str4 = (String) objArr[1];
                if (str3 == null || str3.length() == 0) {
                    return this;
                }
                List<String> arrayList = this.PU.get(str3);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.PU.put(str3, arrayList);
                }
                arrayList.add(str4);
                return this;
            case 2:
                return this.VU.bU;
            case 3:
                return this.VU.kU;
            case 4:
                return this.VU.UU;
            case 5:
                return this.vU;
            case 6:
                String str5 = (String) objArr[0];
                String str6 = (String) objArr[1];
                this.kU = str5;
                this.gU = str6;
                return this;
            case 7:
                this.bU = (String) objArr[0];
                return this;
            case 8:
                this.UU = ((Integer) objArr[0]).intValue();
                return this;
            case 9:
                this.VU.bU = (SSLContext) objArr[0];
                return this;
            case 10:
                this.VU.kU = (SSLSocketFactory) objArr[0];
                return this;
            case 11:
                this.KU = ((Boolean) objArr[0]).booleanValue();
                return this;
            case 12:
                String str7 = (String) objArr[0];
                return str7 == null ? this : (C0330hx) mnz(509863, URI.create(str7));
            case 13:
                URI uri = (URI) objArr[0];
                if (uri == null) {
                    return this;
                }
                String scheme = uri.getScheme();
                String userInfo = uri.getUserInfo();
                String host = uri.getHost();
                int port = uri.getPort();
                int iUU = GZ.UU();
                short s = (short) (((~10929) & iUU) | ((~iUU) & 10929));
                int[] iArr = new int["&g\u0016-".length()];
                Xr xr = new Xr("&g\u0016-");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
                    short s3 = s;
                    int i3 = i2;
                    while (i3 != 0) {
                        int i4 = s3 ^ i3;
                        i3 = (s3 & i3) << 1;
                        s3 = i4 == true ? 1 : 0;
                    }
                    iArr[i2] = abstractC0283bUUU.kj(iBj - ((s2 | s3) & ((~s2) | (~s3))));
                    i2 = (i2 & 1) + (i2 | 1);
                }
                if (new String(iArr, 0, i2).equalsIgnoreCase(scheme)) {
                    this.KU = false;
                } else {
                    int iUU2 = KK.UU();
                    short s4 = (short) ((iUU2 | (-9209)) & ((~iUU2) | (~(-9209))));
                    int[] iArr2 = new int["z\u0006\u0005\u007f\u0002".length()];
                    Xr xr2 = new Xr("z\u0006\u0005\u007f\u0002");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        int i5 = (s4 & s5) + (s4 | s5);
                        while (iBj2 != 0) {
                            int i6 = i5 ^ iBj2;
                            iBj2 = (i5 & iBj2) << 1;
                            i5 = i6;
                        }
                        iArr2[s5] = abstractC0283bUUU2.kj(i5);
                        s5 = (s5 & 1) + (s5 | 1);
                    }
                    if (new String(iArr2, 0, s5).equalsIgnoreCase(scheme)) {
                        this.KU = true;
                    }
                }
                URz(319317, userInfo);
                this.bU = host;
                this.UU = port;
                return this;
            case 14:
                URL url = (URL) objArr[0];
                if (url == null) {
                    return this;
                }
                try {
                    return (C0330hx) mnz(412013, url.toURI());
                } catch (URISyntaxException e) {
                    throw new IllegalArgumentException(e);
                }
            case 15:
                this.VU.UU = (SocketFactory) objArr[0];
                return this;
            case 16:
            default:
                return null;
            case 17:
                String str8 = (String) objArr[0];
                if (str8 == null) {
                    return null;
                }
                short sUU = (short) (C0478xe.UU() ^ (-7365));
                int iUU3 = C0478xe.UU();
                String[] strArrSplit = str8.split(TL.JU(ExifInterface.GPS_MEASUREMENT_2D, sUU, (short) ((iUU3 | (-7011)) & ((~iUU3) | (~(-7011))))), 2);
                int length = strArrSplit.length;
                if (length == 1) {
                    str = strArrSplit[0];
                    str2 = null;
                } else {
                    if (length != 2) {
                        return null;
                    }
                    str = strArrSplit[0];
                    str2 = strArrSplit[1];
                }
                if (str.length() == 0) {
                    return null;
                }
                this.kU = str;
                this.gU = str2;
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return URz(i, objArr);
    }
}
