package qe;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.zhy.http.okhttp.cookie.store.SerializableHttpCookie;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: qe.yq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0499yq implements SX {
    private static final String KU;
    private static final String gU;
    private static final String kU;
    public final SharedPreferences UU;
    public final HashMap<String, ConcurrentHashMap<String, GW>> bU;

    static {
        int iUU = GZ.UU();
        int i = (762819533 | 11596455) & ((~762819533) | (~11596455));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = ZK.UU();
        gU = TL.JU("<t$HHu\u0019M\u0001*zJt4Tsk0Ms1", (short) ((iUU2 | i2) & ((~iUU2) | (~i2))), (short) (ZK.UU() ^ ((294777498 ^ 488334363) ^ 210407017)));
        int i3 = 1781297669 ^ 1781294437;
        int iUU3 = ZK.UU();
        short s = (short) (((~i3) & iUU3) | ((~iUU3) & i3));
        int[] iArr = new int["\u0010\u0007\u0015AV\u001dk^*;B?34%".length()];
        Xr xr = new Xr("\u0010\u0007\u0015AV\u001dk^*;B?34%");
        int i4 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i4 % C0495yd.UU.length];
            short s3 = s;
            int i5 = i4;
            while (i5 != 0) {
                int i6 = s3 ^ i5;
                i5 = (s3 & i5) << 1;
                s3 = i6 == true ? 1 : 0;
            }
            iArr[i4] = abstractC0283bUUU.kj(iBj - ((s2 | s3) & ((~s2) | (~s3))));
            i4++;
        }
        kU = new String(iArr, 0, i4);
        int iUU4 = C0333iU.UU() ^ 953458867;
        int iUU5 = qd.UU();
        short s4 = (short) (((~iUU4) & iUU5) | ((~iUU5) & iUU4));
        int[] iArr2 = new int["/:941,%".length()];
        Xr xr2 = new Xr("/:941,%");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s5 = s4;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s5 ^ i8;
                i8 = (s5 & i8) << 1;
                s5 = i9 == true ? 1 : 0;
            }
            while (iBj2 != 0) {
                int i10 = s5 ^ iBj2;
                iBj2 = (s5 & iBj2) << 1;
                s5 = i10 == true ? 1 : 0;
            }
            iArr2[i7] = abstractC0283bUUU2.kj(s5);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = i7 ^ i11;
                i11 = (i7 & i11) << 1;
                i7 = i12;
            }
        }
        KU = new String(iArr2, 0, i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C0499yq(android.content.Context r20) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0499yq.<init>(android.content.Context):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r20v0, types: [qe.yq] */
    private Object fXz(int i, Object... objArr) throws IOException {
        boolean z;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                SerializableHttpCookie serializableHttpCookie = (SerializableHttpCookie) objArr[0];
                if (serializableHttpCookie == null) {
                    return null;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    new ObjectOutputStream(byteArrayOutputStream).writeObject(serializableHttpCookie);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    StringBuilder sb = new StringBuilder(byteArray.length * 2);
                    int length = byteArray.length;
                    for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
                        byte b = byteArray[i2];
                        int i3 = (b + 255) - (b | 255);
                        if (i3 < 16) {
                            sb.append('0');
                        }
                        sb.append(Integer.toHexString(i3));
                    }
                    return sb.toString().toUpperCase(Locale.US);
                } catch (IOException e) {
                    int iUU = KK.UU();
                    short s = (short) (((~(-8895)) & iUU) | ((~iUU) & (-8895)));
                    short sUU = (short) (KK.UU() ^ (-9603));
                    int[] iArr = new int["y0\u0016<,\u000b5\u001c})q\u0003\u001c\np\u0002ik\u007fhT".length()];
                    Xr xr = new Xr("y0\u0016<,\u000b5\u001c})q\u0003\u001c\np\u0002ik\u007fhT");
                    short s2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s2 * sUU) ^ s));
                        s2 = (s2 & 1) + (s2 | 1);
                    }
                    new String(iArr, 0, s2);
                    int iUU2 = KK.UU();
                    short s3 = (short) ((iUU2 | (-5382)) & ((~iUU2) | (~(-5382))));
                    int iUU3 = KK.UU();
                    short s4 = (short) (((~(-6655)) & iUU3) | ((~iUU3) & (-6655)));
                    int[] iArr2 = new int["`g^\u0013~\u0002\u000e\u0013\t\u0010\u0010B\r\u0013E\f\u0016\f\u0019\u000f\u0011o\u001d\u001e\u001b\u001a\u0017".length()];
                    Xr xr2 = new Xr("`g^\u0013~\u0002\u000e\u0013\t\u0010\u0010B\r\u0013E\f\u0016\f\u0019\u000f\u0011o\u001d\u001e\u001b\u001a\u0017");
                    int i4 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        iArr2[i4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - (s3 + i4)) - s4);
                        i4++;
                    }
                    new String(iArr2, 0, i4);
                    return null;
                }
            case 2:
                GW gw = (GW) objArr[0];
                return ((String) gw.mnz(139052, new Object[0])) + gw.bU;
            case 363:
                C0508zP c0508zP = (C0508zP) objArr[0];
                ArrayList arrayList = new ArrayList();
                if (!this.bU.containsKey((String) c0508zP.mnz(128758, new Object[0]))) {
                    return arrayList;
                }
                arrayList.addAll(this.bU.get(c0508zP.kU).values());
                return arrayList;
            case 383:
                SharedPreferences.Editor editorEdit = this.UU.edit();
                editorEdit.clear();
                editorEdit.commit();
                this.bU.clear();
                return true;
            case 407:
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> it2 = this.bU.keySet().iterator();
                while (it2.hasNext()) {
                    arrayList2.addAll(this.bU.get(it2.next()).values());
                }
                return arrayList2;
            case 432:
                C0508zP c0508zP2 = (C0508zP) objArr[0];
                for (GW gw2 : (List) objArr[1]) {
                    String str = (String) mnz(427452, gw2);
                    if (!gw2.VU) {
                        if (!this.bU.containsKey((String) c0508zP2.mnz(61808, new Object[0]))) {
                            this.bU.put(c0508zP2.kU, new ConcurrentHashMap<>());
                        }
                        this.bU.get(c0508zP2.kU).put(str, gw2);
                    } else if (this.bU.containsKey(c0508zP2.toString())) {
                        this.bU.get(c0508zP2.kU).remove(str);
                    }
                    SharedPreferences.Editor editorEdit2 = this.UU.edit();
                    String str2 = c0508zP2.kU;
                    Set<String> setKeySet = this.bU.get(c0508zP2.kU).keySet();
                    int iUU4 = ZK.UU();
                    short s5 = (short) ((iUU4 | 18556) & ((~iUU4) | (~18556)));
                    short sUU2 = (short) (ZK.UU() ^ 12588);
                    int[] iArr3 = new int["\u0006".length()];
                    Xr xr3 = new Xr("\u0006");
                    short s6 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj = abstractC0283bUUU3.bj(iHm3);
                        short s7 = C0495yd.UU[s6 % C0495yd.UU.length];
                        short s8 = s5;
                        int i5 = s5;
                        while (i5 != 0) {
                            int i6 = s8 ^ i5;
                            i5 = (s8 & i5) << 1;
                            s8 = i6 == true ? 1 : 0;
                        }
                        int i7 = s6 * sUU2;
                        while (i7 != 0) {
                            int i8 = s8 ^ i7;
                            i7 = (s8 & i7) << 1;
                            s8 = i8 == true ? 1 : 0;
                        }
                        int i9 = (s7 | s8) & ((~s7) | (~s8));
                        while (iBj != 0) {
                            int i10 = i9 ^ iBj;
                            iBj = (i9 & iBj) << 1;
                            i9 = i10;
                        }
                        iArr3[s6] = abstractC0283bUUU3.kj(i9);
                        int i11 = 1;
                        while (i11 != 0) {
                            int i12 = s6 ^ i11;
                            i11 = (s6 & i11) << 1;
                            s6 = i12 == true ? 1 : 0;
                        }
                    }
                    editorEdit2.putString(str2, TextUtils.join(new String(iArr3, 0, s6), setKeySet));
                    int iUU5 = KK.UU();
                    short s9 = (short) (((~(-2673)) & iUU5) | ((~iUU5) & (-2673)));
                    int[] iArr4 = new int["{\u0007\u0006\u0001}xq".length()];
                    Xr xr4 = new Xr("{\u0007\u0006\u0001}xq");
                    int i13 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        iArr4[i13] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((~i13) & s9) | ((~s9) & i13)));
                        int i14 = 1;
                        while (i14 != 0) {
                            int i15 = i13 ^ i14;
                            i14 = (i13 & i14) << 1;
                            i13 = i15;
                        }
                    }
                    editorEdit2.putString(new String(iArr4, 0, i13) + str, (String) mnz(360501, new SerializableHttpCookie(gw2)));
                    editorEdit2.commit();
                }
                return null;
            case AuthApiStatusCodes.AUTH_API_CLIENT_ERROR /* 3002 */:
                C0508zP c0508zP3 = (C0508zP) objArr[0];
                String str3 = (String) mnz(262652, (GW) objArr[1]);
                if (this.bU.containsKey((String) c0508zP3.mnz(417158, new Object[0])) && this.bU.get(c0508zP3.kU).containsKey(str3)) {
                    this.bU.get(c0508zP3.kU).remove(str3);
                    SharedPreferences.Editor editorEdit3 = this.UU.edit();
                    SharedPreferences sharedPreferences = this.UU;
                    String strPU = QS.PU("ITSNKF?", (short) (KK.UU() ^ (-30285)));
                    if (sharedPreferences.contains(strPU + str3)) {
                        editorEdit3.remove(strPU + str3);
                    }
                    String str4 = c0508zP3.kU;
                    Set<String> setKeySet2 = this.bU.get(c0508zP3.kU).keySet();
                    short sUU3 = (short) (Xe.UU() ^ (-14125));
                    int[] iArr5 = new int["<".length()];
                    Xr xr5 = new Xr("<");
                    int i16 = 0;
                    while (xr5.zm()) {
                        int iHm5 = xr5.hm();
                        AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                        int iBj2 = abstractC0283bUUU5.bj(iHm5);
                        short s10 = C0495yd.UU[i16 % C0495yd.UU.length];
                        short s11 = sUU3;
                        int i17 = sUU3;
                        while (i17 != 0) {
                            int i18 = s11 ^ i17;
                            i17 = (s11 & i17) << 1;
                            s11 = i18 == true ? 1 : 0;
                        }
                        int i19 = (s11 & i16) + (s11 | i16);
                        int i20 = (s10 | i19) & ((~s10) | (~i19));
                        iArr5[i16] = abstractC0283bUUU5.kj((i20 & iBj2) + (i20 | iBj2));
                        i16++;
                    }
                    editorEdit3.putString(str4, TextUtils.join(new String(iArr5, 0, i16), setKeySet2));
                    editorEdit3.commit();
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }

    @Override // qe.SX
    public List<GW> DvU(C0508zP c0508zP) {
        return (List) fXz(165163, c0508zP);
    }

    @Override // qe.SX
    public List<GW> QvU() {
        return (List) fXz(412407, new Object[0]);
    }

    @Override // qe.SX
    public void YPU(C0508zP c0508zP, List<GW> list) throws IOException {
        fXz(360932, c0508zP, list);
    }

    @Override // qe.SX
    public Object mnz(int i, Object... objArr) {
        return fXz(i, objArr);
    }
}
