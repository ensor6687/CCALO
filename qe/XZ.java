package qe;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class XZ implements Comparable {
    public final byte[] UU;

    public XZ(byte[] bArr) {
        this.UU = bArr;
    }

    public static InputStream UU(InputStream inputStream, byte[] bArr, byte[] bArr2) throws Throwable {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            int i = (753451580 | 703285088) & ((~753451580) | (~703285088));
            int i2 = ((~84140379) & i) | ((~i) & 84140379);
            int i3 = 733248961 ^ 733244261;
            short sUU = (short) (ZK.UU() ^ i2);
            int iUU = ZK.UU();
            short s = (short) ((iUU | i3) & ((~iUU) | (~i3)));
            int[] iArr = new int["6\u0006$".length()];
            Xr xr = new Xr("6\u0006$");
            int i4 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i4 % C0495yd.UU.length];
                short s3 = sUU;
                int i5 = sUU;
                while (i5 != 0) {
                    int i6 = s3 ^ i5;
                    i5 = (s3 & i5) << 1;
                    s3 = i6 == true ? 1 : 0;
                }
                int i7 = i4 * s;
                while (i7 != 0) {
                    int i8 = s3 ^ i7;
                    i7 = (s3 & i7) << 1;
                    s3 = i8 == true ? 1 : 0;
                }
                int i9 = s2 ^ s3;
                while (iBj != 0) {
                    int i10 = i9 ^ iBj;
                    iBj = (i9 & iBj) << 1;
                    i9 = i10;
                }
                iArr[i4] = abstractC0283bUUU.kj(i9);
                i4++;
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, new String(iArr, 0, i4));
            int i11 = 688553521 ^ 1417176849;
            int i12 = (i11 | 2104639338) & ((~i11) | (~2104639338));
            int iUU2 = C0333iU.UU();
            Cipher cipher = Cipher.getInstance(uq.vU("\u000b\u0010\u001bw\t\t\u0007s\"\u001e\u0013$\u0003\u001f-1>DF@", (short) (((~i12) & iUU2) | ((~iUU2) & i12))));
            cipher.init((179332791 | 179332789) & ((~179332791) | (~179332789)), secretKeySpec, ivParameterSpec);
            int i13 = ((873122465 | 1407641458) & ((~873122465) | (~1407641458))) ^ 1743521420;
            int i14 = ((~1384236002) & 1384231094) | ((~1384231094) & 1384236002);
            short sUU2 = (short) (C0333iU.UU() ^ i13);
            int iUU3 = C0333iU.UU();
            Class<?> cls = Class.forName(LK.qU("^\"\u001f\u0016_", sUU2, (short) (((~i14) & iUU3) | ((~iUU3) & i14))));
            Class<?>[] clsArr = new Class[((~684026030) & 684026028) | ((~684026028) & 684026030)];
            int i15 = (765223291 | 67686397) & ((~765223291) | (~67686397));
            int i16 = (i15 | 697620865) & ((~i15) | (~697620865));
            int i17 = (192901385 | 1138573340) & ((~192901385) | (~1138573340));
            int i18 = (i17 | 1218606863) & ((~i17) | (~1218606863));
            short sUU3 = (short) (GZ.UU() ^ i16);
            int iUU4 = GZ.UU();
            clsArr[0] = Class.forName(C0368kv.BU("\\TjV$`g'CilrrRtsgdq", sUU3, (short) (((~i18) & iUU4) | ((~iUU4) & i18))));
            short sUU4 = (short) (KK.UU() ^ (((~(-1537716902)) & 1537735504) | ((~1537735504) & (-1537716902))));
            int[] iArr2 = new int["I?S=S\b<JPFIC\u0001\u0015:@73?".length()];
            Xr xr2 = new Xr("I?S=S\b<JPFIC\u0001\u0015:@73?");
            int i19 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i20 = (sUU4 & sUU4) + (sUU4 | sUU4);
                int i21 = sUU4;
                while (i21 != 0) {
                    int i22 = i20 ^ i21;
                    i21 = (i20 & i21) << 1;
                    i20 = i22;
                }
                int i23 = (i20 & i19) + (i20 | i19);
                while (iBj2 != 0) {
                    int i24 = i23 ^ iBj2;
                    iBj2 = (i23 & iBj2) << 1;
                    i23 = i24;
                }
                iArr2[i19] = abstractC0283bUUU2.kj(i23);
                i19++;
            }
            clsArr[1] = Class.forName(new String(iArr2, 0, i19));
            Object[] objArr = new Object[94038496 ^ 94038498];
            objArr[0] = inputStream;
            objArr[1] = cipher;
            Constructor<?> constructor = cls.getConstructor(clsArr);
            try {
                constructor.setAccessible(true);
                return (C0254Rk) constructor.newInstance(objArr);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (Exception e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public boolean equals(Object obj) {
        return Arrays.equals(this.UU, ((XZ) obj).UU);
    }

    public int hashCode() {
        return Arrays.hashCode(this.UU);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.UU.length * 2);
        for (byte b : this.UU) {
            Object[] objArr = {Byte.valueOf(b)};
            int i = (((~1187573254) & 973692106) | ((~973692106) & 1187573254)) ^ (-2093080167);
            int iUU = KK.UU();
            short s = (short) ((iUU | i) & ((~iUU) | (~i)));
            int[] iArr = new int["d@V7".length()];
            Xr xr = new Xr("d@V7");
            int i2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
                short s3 = s;
                int i3 = s;
                while (i3 != 0) {
                    int i4 = s3 ^ i3;
                    i3 = (s3 & i3) << 1;
                    s3 = i4 == true ? 1 : 0;
                }
                int i5 = i2;
                while (i5 != 0) {
                    int i6 = s3 ^ i5;
                    i5 = (s3 & i5) << 1;
                    s3 = i6 == true ? 1 : 0;
                }
                iArr[i2] = abstractC0283bUUU.kj((((~s3) & s2) | ((~s2) & s3)) + iBj);
                i2++;
            }
            sb.append(String.format(new String(iArr, 0, i2), objArr));
        }
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: xy, reason: merged with bridge method [inline-methods] */
    public int compareTo(XZ xz) {
        int length = this.UU.length - xz.UU.length;
        if (length != 0) {
            return length;
        }
        int i = 0;
        while (i < this.UU.length) {
            int i2 = this.UU[i] - xz.UU[i];
            if (i2 != 0) {
                return i2;
            }
            int i3 = 1;
            while (i3 != 0) {
                int i4 = i ^ i3;
                i3 = (i & i3) << 1;
                i = i4;
            }
        }
        return 0;
    }
}
