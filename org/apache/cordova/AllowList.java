package org.apache.cordova;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;
import qe.AbstractC0283bU;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.Lq;
import qe.QS;
import qe.Xe;
import qe.Xr;
import qe.ZK;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class AllowList {
    public static final String TAG;
    private ArrayList<URLPattern> allowList = new ArrayList<>();

    public static class URLPattern {
        public Pattern host;
        public Pattern path;
        public Integer port;
        public Pattern scheme;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x00b6 A[Catch: NumberFormatException -> 0x01c1, TryCatch #0 {NumberFormatException -> 0x01c1, blocks: (B:12:0x00b0, B:18:0x00c2, B:15:0x00b8, B:17:0x00be, B:33:0x0146, B:36:0x014f, B:44:0x01ac, B:47:0x01b5, B:46:0x01b2, B:35:0x014c, B:27:0x0116, B:29:0x011c, B:30:0x0138, B:14:0x00b6), top: B:61:0x00b0 }] */
        /* JADX WARN: Type inference failed for: r0v80, types: [int] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public URLPattern(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17) throws java.net.MalformedURLException {
            /*
                Method dump skipped, instructions count: 544
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.AllowList.URLPattern.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
        }

        private String regexFromPattern(String str, boolean z) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i = (i & 1) + (i | 1)) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '*' && z) {
                    int iUU = Xe.UU();
                    sb.append(QS.PU("h", (short) ((iUU | (-18033)) & ((~iUU) | (~(-18033))))));
                } else if (Lq.xU("\t\n+\f\fj/2BJe-M", (short) (ZK.UU() ^ 27468)).indexOf(cCharAt) > -1) {
                    sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                }
                sb.append(cCharAt);
            }
            return sb.toString();
        }

        public boolean matches(Uri uri) {
            try {
                Pattern pattern = this.scheme;
                if (pattern != null && !pattern.matcher(uri.getScheme()).matches()) {
                    return false;
                }
                Pattern pattern2 = this.host;
                if (pattern2 != null && !pattern2.matcher(uri.getHost()).matches()) {
                    return false;
                }
                Integer num = this.port;
                if (num != null && !num.equals(Integer.valueOf(uri.getPort()))) {
                    return false;
                }
                Pattern pattern3 = this.path;
                if (pattern3 != null) {
                    if (!pattern3.matcher(uri.getPath()).matches()) {
                        return false;
                    }
                }
                return true;
            } catch (Exception e) {
                short sUU = (short) (Xe.UU() ^ (-19359));
                int iUU = Xe.UU();
                short s = (short) (((~(-23351)) & iUU) | ((~iUU) & (-23351)));
                int[] iArr = new int["\u0001L\u001fxa]=m~$\u0017 K(\no".length()];
                Xr xr = new Xr("\u0001L\u001fxa]=m~$\u0017 K(\no");
                int i = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = C0495yd.UU[i % C0495yd.UU.length];
                    int i2 = i * s;
                    int i3 = sUU;
                    while (i3 != 0) {
                        int i4 = i2 ^ i3;
                        i3 = (i2 & i3) << 1;
                        i2 = i4;
                    }
                    iArr[i] = abstractC0283bUUU.kj(iBj - (s2 ^ i2));
                    i++;
                }
                LOG.d(new String(iArr, 0, i), e.toString());
                return false;
            }
        }
    }

    static {
        int i = ((~1430745062) & 1743625000) | ((~1743625000) & 1430745062);
        int i2 = ((~(-850035064)) & i) | ((~i) & (-850035064));
        int iUU = C0478xe.UU();
        TAG = C0470xS.UU("\u001fLPCOWC$PQU^4R]_", (short) (((~i2) & iUU) | ((~iUU) & i2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0151  */
    /* JADX WARN: Type inference failed for: r0v55, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addAllowListEntry(java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.AllowList.addAllowListEntry(java.lang.String, boolean):void");
    }

    public boolean isUrlAllowListed(String str) {
        if (this.allowList == null) {
            return true;
        }
        Uri uri = Uri.parse(str);
        Iterator<URLPattern> it2 = this.allowList.iterator();
        while (it2.hasNext()) {
            if (it2.next().matches(uri)) {
                return true;
            }
        }
        return false;
    }
}
