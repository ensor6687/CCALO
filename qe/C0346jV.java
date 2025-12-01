package qe;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.List;
import kotlin.text.Typography;
import okio.ByteString;

/* renamed from: qe.jV, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0346jV extends AbstractC0246Pv {
    public static final byte[] BU;
    public static final C0409qP PU;
    public static final C0409qP QU = (C0409qP) C0409qP.gVz(355355, C0317gZ.KU("\")\u001f&\u001a \u0010 !Z\u0018\u0013!\r\u000b", (short) (C0478xe.UU() ^ (-20714))));
    public static final C0409qP VU;
    public static final byte[] XU;
    public static final byte[] uU;
    public static final C0409qP vU;
    public static final C0409qP xU;
    public final C0409qP KU;
    public long UU = -1;
    public final List<C0275Zv> bU;
    public final C0409qP gU;
    public final ByteString kU;

    static {
        int iUU = Xe.UU();
        PU = (C0409qP) C0409qP.gVz(355355, C0300eb.QU("V_S\\V^L^U\u0011@LYKURZn`nb", (short) (((~(-17900)) & iUU) | ((~iUU) & (-17900)))));
        vU = (C0409qP) C0409qP.gVz(355355, C0290cX.uU("_f\\cW]M]^\u0018LPMJWW", (short) (C0333iU.UU() ^ 24364), (short) (C0333iU.UU() ^ 15619)));
        short sUU = (short) (ZK.UU() ^ 11892);
        int[] iArr = new int["\"+#,\"*\u001c.1l/!3#/0*2".length()];
        Xr xr = new Xr("\"+#,\"*\u001c.1l/!3#/0*2");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = sUU + sUU;
            int i3 = sUU;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - ((i2 & i) + (i2 | i)));
            i = (i & 1) + (i | 1);
        }
        xU = (C0409qP) C0409qP.gVz(355355, new String(iArr, 0, i));
        int iUU2 = C0333iU.UU();
        short s = (short) (((~15024) & iUU2) | ((~iUU2) & 15024));
        int iUU3 = C0333iU.UU();
        VU = (C0409qP) C0409qP.gVz(355355, C0388nq.GU("\u000e\u0015\u000b\u0012\u0006\f{\f\rF|\u0005\u0007\u0001?uq\u0004o", s, (short) ((iUU3 | 5455) & ((~iUU3) | (~5455)))));
        XU = new byte[]{58, 32};
        uU = new byte[]{Ascii.CR, 10};
        BU = new byte[]{45, 45};
    }

    public C0346jV(ByteString byteString, C0409qP c0409qP, List<C0275Zv> list) {
        this.kU = byteString;
        this.KU = c0409qP;
        StringBuilder sbAppend = new StringBuilder().append(c0409qP);
        int iUU = Bf.UU();
        this.gU = (C0409qP) C0409qP.gVz(355355, sbAppend.append(C0470xS.bU("U;~\r\u0014\u000e\u0005\u0003\u0015\u001da", (short) ((iUU | (-28754)) & ((~iUU) | (~(-28754)))))).append(byteString.utf8()).toString());
        this.bU = C0269Yv.XU(list);
    }

    private long PU(InterfaceC0229Jw interfaceC0229Jw, boolean z) throws IOException {
        return ((Long) rTz(504713, interfaceC0229Jw, Boolean.valueOf(z))).longValue();
    }

    private Object rTz(int i, Object... objArr) throws IOException {
        C0431tL c0431tL;
        InterfaceC0229Jw interfaceC0229Jw;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                long jPU = this.UU;
                if (jPU == -1) {
                    jPU = PU(null, true);
                    this.UU = jPU;
                }
                return Long.valueOf(jPU);
            case 2:
                return this.gU;
            case 3:
                PU((InterfaceC0229Jw) objArr[0], false);
                return null;
            case 4:
                return this.kU.utf8();
            case 5:
                return this.bU.get(((Integer) objArr[0]).intValue());
            case 6:
                return this.bU;
            case 7:
                return Integer.valueOf(this.bU.size());
            case 8:
                return this.KU;
            case 9:
            case 10:
            case 11:
            case 12:
            default:
                return super.mnz(iUU, objArr);
            case 13:
                InterfaceC0229Jw interfaceC0229Jw2 = (InterfaceC0229Jw) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                if (zBooleanValue) {
                    C0431tL c0431tL2 = new C0431tL();
                    c0431tL = c0431tL2;
                    interfaceC0229Jw = c0431tL2;
                } else {
                    c0431tL = null;
                    interfaceC0229Jw = interfaceC0229Jw2;
                }
                int size = this.bU.size();
                long j = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        C0275Zv c0275Zv = this.bU.get(i2);
                        ZP zp = c0275Zv.bU;
                        AbstractC0246Pv abstractC0246Pv = c0275Zv.UU;
                        interfaceC0229Jw.HCU(BU);
                        interfaceC0229Jw.NCU(this.kU);
                        interfaceC0229Jw.HCU(uU);
                        if (zp != null) {
                            int length = zp.UU.length / 2;
                            for (int i3 = 0; i3 < length; i3++) {
                                interfaceC0229Jw.mCU(zp.UU[i3 * 2]).HCU(XU).mCU((String) zp.mnz(272956, Integer.valueOf(i3))).HCU(uU);
                            }
                        }
                        C0409qP c0409qP = (C0409qP) abstractC0246Pv.mnz(190552, new Object[0]);
                        if (c0409qP != null) {
                            int iUU2 = Bf.UU();
                            short s = (short) (((~(-14011)) & iUU2) | ((~iUU2) & (-14011)));
                            int iUU3 = Bf.UU();
                            interfaceC0229Jw.mCU(C0368kv.BU("\b55<.8?x!G?5\u000bq", s, (short) (((~(-23953)) & iUU3) | ((~iUU3) & (-23953))))).mCU(c0409qP.toString()).HCU(uU);
                        }
                        long jZl = abstractC0246Pv.Zl();
                        if (jZl != -1) {
                            short sUU = (short) (qd.UU() ^ (-25097));
                            int[] iArr = new int["\u0016A?D4<Ax\u0017/7/;.~c".length()];
                            Xr xr = new Xr("\u0016A?D4<Ax\u0017/7/;.~c");
                            int i4 = 0;
                            while (xr.zm()) {
                                int iHm = xr.hm();
                                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                                int iBj = abstractC0283bUUU.bj(iHm);
                                int i5 = (sUU & sUU) + (sUU | sUU);
                                int i6 = sUU;
                                while (i6 != 0) {
                                    int i7 = i5 ^ i6;
                                    i6 = (i5 & i6) << 1;
                                    i5 = i7;
                                }
                                int i8 = (i5 & i4) + (i5 | i4);
                                while (iBj != 0) {
                                    int i9 = i8 ^ iBj;
                                    iBj = (i8 & iBj) << 1;
                                    i8 = i9;
                                }
                                iArr[i4] = abstractC0283bUUU.kj(i8);
                                i4++;
                            }
                            interfaceC0229Jw.mCU(new String(iArr, 0, i4)).hCU(jZl).HCU(uU);
                        } else if (zBooleanValue) {
                            c0431tL.mnz(231751, new Object[0]);
                            j = -1;
                        }
                        byte[] bArr = uU;
                        interfaceC0229Jw.HCU(bArr);
                        if (zBooleanValue) {
                            while (jZl != 0) {
                                long j2 = j ^ jZl;
                                jZl = (j & jZl) << 1;
                                j = j2;
                            }
                        } else {
                            abstractC0246Pv.Kl(interfaceC0229Jw);
                        }
                        interfaceC0229Jw.HCU(bArr);
                        i2++;
                    } else {
                        byte[] bArr2 = BU;
                        interfaceC0229Jw.HCU(bArr2);
                        interfaceC0229Jw.NCU(this.kU);
                        interfaceC0229Jw.HCU(bArr2);
                        interfaceC0229Jw.HCU(uU);
                        if (zBooleanValue) {
                            j += c0431tL.UU;
                            c0431tL.mnz(164801, new Object[0]);
                        }
                    }
                }
                return Long.valueOf(j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    public static Object uTz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 12:
                StringBuilder sb = (StringBuilder) objArr[0];
                String str = (String) objArr[1];
                sb.append(Typography.quote);
                int length = str.length();
                for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == '\n') {
                        int iUU = KK.UU();
                        short s = (short) ((iUU | (-1136)) & ((~iUU) | (~(-1136))));
                        int iUU2 = KK.UU();
                        short s2 = (short) (((~(-649)) & iUU2) | ((~iUU2) & (-649)));
                        int[] iArr = new int["R%Z".length()];
                        Xr xr = new Xr("R%Z");
                        short s3 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            iArr[s3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s3 * s2) ^ s));
                            s3 = (s3 & 1) + (s3 | 1);
                        }
                        sb.append(new String(iArr, 0, s3));
                    } else if (cCharAt == '\r') {
                        int iUU3 = C0333iU.UU();
                        sb.append(uq.vU("AM^", (short) (((~23470) & iUU3) | ((~iUU3) & 23470))));
                    } else if (cCharAt != '\"') {
                        sb.append(cCharAt);
                    } else {
                        int iUU4 = C0333iU.UU();
                        short s4 = (short) (((~13055) & iUU4) | ((~iUU4) & 13055));
                        int iUU5 = C0333iU.UU();
                        short s5 = (short) ((iUU5 | 32435) & ((~iUU5) | (~32435)));
                        int[] iArr2 = new int["j?m".length()];
                        Xr xr2 = new Xr("j?m");
                        int i3 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj = abstractC0283bUUU2.bj(iHm2);
                            int i4 = (s4 & s4) + (s4 | s4);
                            int i5 = i3 * s5;
                            int i6 = C0495yd.UU[i3 % C0495yd.UU.length] ^ ((i4 & i5) + (i4 | i5));
                            while (iBj != 0) {
                                int i7 = i6 ^ iBj;
                                iBj = (i6 & iBj) << 1;
                                i6 = i7;
                            }
                            iArr2[i3] = abstractC0283bUUU2.kj(i6);
                            i3++;
                        }
                        sb.append(new String(iArr2, 0, i3));
                    }
                }
                sb.append(Typography.quote);
                return sb;
            default:
                return null;
        }
    }

    @Override // qe.AbstractC0246Pv
    public void Kl(InterfaceC0229Jw interfaceC0229Jw) throws IOException {
        rTz(401703, interfaceC0229Jw);
    }

    @Override // qe.AbstractC0246Pv
    public long Zl() throws IOException {
        return ((Long) rTz(489251, new Object[0])).longValue();
    }

    @Override // qe.AbstractC0246Pv
    public Object mnz(int i, Object... objArr) {
        return rTz(i, objArr);
    }

    public List<C0275Zv> yl() {
        return (List) rTz(252356, new Object[0]);
    }
}
