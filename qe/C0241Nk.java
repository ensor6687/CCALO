package qe;

import com.nimbusds.jose.jwk.JWKParameterNames;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: qe.Nk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0241Nk {
    public final String KU;
    public final String PU;
    public final boolean QU;
    public final long UU;
    public final boolean VU;
    public final long bU;
    public final long gU;
    public final long kU;
    public final boolean vU;
    public final boolean xU;

    public C0241Nk(String str) {
        int i = (((~933606265) & 519478286) | ((~519478286) & 933606265)) ^ 693337108;
        short sUU = (short) (C0333iU.UU() ^ (9718421 ^ 9719817));
        short sUU2 = (short) (C0333iU.UU() ^ i);
        int[] iArr = new int[JWKParameterNames.OCT_KEY_VALUE.length()];
        Xr xr = new Xr(JWKParameterNames.OCT_KEY_VALUE);
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s * sUU2;
            iArr[s] = abstractC0283bUUU.kj(iBj - (((~sUU) & i2) | ((~i2) & sUU)));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s ^ i3;
                i3 = (s & i3) << 1;
                s = i4 == true ? 1 : 0;
            }
        }
        String str2 = new String(iArr, 0, s);
        ArrayList arrayList = new ArrayList(Arrays.asList(str.split(str2)));
        arrayList.removeAll(Collections.singleton(""));
        String str3 = (String) arrayList.get(0);
        int i5 = (1014616975 | (-1014606876)) & ((~1014616975) | (~(-1014606876)));
        int i6 = (982081614 | (-982089468)) & ((~982081614) | (~(-982089468)));
        int iUU = qd.UU();
        short s2 = (short) ((iUU | i5) & ((~iUU) | (~i5)));
        int iUU2 = qd.UU();
        short s3 = (short) ((iUU2 | i6) & ((~iUU2) | (~i6)));
        int[] iArr2 = new int["9".length()];
        Xr xr2 = new Xr("9");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i7] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (s2 + i7)) - s3);
            i7++;
        }
        String[] strArrSplit = str3.split(new String(iArr2, 0, i7));
        int i8 = 1075995981 ^ 86544687;
        this.bU = new BigInteger(strArrSplit[0], ((~1158345842) & i8) | ((~i8) & 1158345842)).longValue();
        this.UU = new BigInteger(strArrSplit[1], C0333iU.UU() ^ (((~(-680133848)) & 274648276) | ((~274648276) & (-680133848)))).longValue();
        String str4 = (String) arrayList.get(1);
        this.VU = str4.charAt(0) == (((~49482689) & 49482675) | ((~49482675) & 49482689));
        char cCharAt = str4.charAt(1);
        int iUU3 = C0478xe.UU();
        this.xU = cCharAt == (((~239396528) & iUU3) | ((~iUU3) & 239396528));
        int i9 = (904314112 | 904314114) & ((~904314112) | (~904314114));
        char cCharAt2 = str4.charAt(i9);
        int i10 = ((~2000578840) & 1735063094) | ((~1735063094) & 2000578840);
        this.vU = cCharAt2 == (((~273981270) & i10) | ((~i10) & 273981270));
        int iUU4 = C0478xe.UU() ^ (560695986 ^ 791637110);
        this.QU = str4.charAt(iUU4) != (((2028838283 | 2053482149) & ((~2028838283) | (~2053482149))) ^ 42482526);
        this.gU = new BigInteger((String) arrayList.get(i9), Xe.UU() ^ (-430314895)).longValue();
        this.KU = (String) arrayList.get(iUU4);
        int iUU5 = C0333iU.UU();
        int i11 = (2112388675 | (-1161606741)) & ((~2112388675) | (~(-1161606741)));
        this.kU = Long.parseLong((String) arrayList.get((iUU5 | i11) & ((~iUU5) | (~i11))));
        int size = arrayList.size();
        int iUU6 = C0333iU.UU();
        int i12 = 1126728582 ^ (-2080131985);
        int i13 = ((~i12) & iUU6) | ((~iUU6) & i12);
        StringBuilder sb = new StringBuilder(size > i13 ? (String) arrayList.get(i13) : "");
        if (arrayList.size() > (((~1868583918) & 1868583912) | ((~1868583912) & 1868583918))) {
            int i14 = ((~1479143741) & 1479143739) | ((~1479143739) & 1479143741);
            while (i14 < arrayList.size()) {
                sb.append(str2).append((String) arrayList.get(i14));
                int i15 = 1;
                while (i15 != 0) {
                    int i16 = i14 ^ i15;
                    i15 = (i14 & i15) << 1;
                    i14 = i16;
                }
            }
        }
        this.PU = sb.toString();
    }

    public static void QU(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        XT.UU = str.length();
    }
}
