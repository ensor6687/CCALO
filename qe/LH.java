package qe;

import com.ws.WebSocketClient.FormatException;
import java.io.IOException;
import okhttp3.internal.framed.ErrorCode;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class LH extends AbstractRunnableC0219Gv {
    public final /* synthetic */ int bU;
    public final /* synthetic */ C0494yc gU;
    public final /* synthetic */ ErrorCode kU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LH(C0494yc c0494yc, String str, Object[] objArr, int i, ErrorCode errorCode) {
        super(str, objArr);
        this.gU = c0494yc;
        this.bU = i;
        this.kU = errorCode;
    }

    private Object Dpz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 1:
                try {
                    this.gU.JsU(this.bU, this.kU);
                } catch (IOException unused) {
                }
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [qe.YT] */
    public static Object fpz(int i, Object... objArr) throws FormatException {
        int i2;
        int i3;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                ?? r7 = (YT) objArr[0];
                int[] iArr = (int[]) objArr[1];
                int iIntValue = ((Integer) objArr[2]).intValue();
                int i4 = 5;
                switch (iIntValue) {
                    case 257:
                    case 258:
                    case 259:
                    case 260:
                    case 261:
                    case 262:
                    case 263:
                    case 264:
                        i2 = iIntValue - 254;
                        return Integer.valueOf(i2);
                    case 265:
                        i3 = 11;
                        i4 = 1;
                        int iIntValue2 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue2) + (i3 | iIntValue2);
                        return Integer.valueOf(i2);
                    case 266:
                        i3 = 13;
                        i4 = 1;
                        int iIntValue22 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue22) + (i3 | iIntValue22);
                        return Integer.valueOf(i2);
                    case 267:
                        i3 = 15;
                        i4 = 1;
                        int iIntValue222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue222) + (i3 | iIntValue222);
                        return Integer.valueOf(i2);
                    case 268:
                        i3 = 17;
                        i4 = 1;
                        int iIntValue2222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue2222) + (i3 | iIntValue2222);
                        return Integer.valueOf(i2);
                    case 269:
                        i3 = 19;
                        i4 = 2;
                        int iIntValue22222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue22222) + (i3 | iIntValue22222);
                        return Integer.valueOf(i2);
                    case 270:
                        i3 = 23;
                        i4 = 2;
                        int iIntValue222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue222222) + (i3 | iIntValue222222);
                        return Integer.valueOf(i2);
                    case 271:
                        i3 = 27;
                        i4 = 2;
                        int iIntValue2222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue2222222) + (i3 | iIntValue2222222);
                        return Integer.valueOf(i2);
                    case 272:
                        i3 = 31;
                        i4 = 2;
                        int iIntValue22222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue22222222) + (i3 | iIntValue22222222);
                        return Integer.valueOf(i2);
                    case 273:
                        i3 = 35;
                        i4 = 3;
                        int iIntValue222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue222222222) + (i3 | iIntValue222222222);
                        return Integer.valueOf(i2);
                    case 274:
                        i3 = 43;
                        i4 = 3;
                        int iIntValue2222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue2222222222) + (i3 | iIntValue2222222222);
                        return Integer.valueOf(i2);
                    case 275:
                        i3 = 51;
                        i4 = 3;
                        int iIntValue22222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue22222222222) + (i3 | iIntValue22222222222);
                        return Integer.valueOf(i2);
                    case 276:
                        i3 = 59;
                        i4 = 3;
                        int iIntValue222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue222222222222) + (i3 | iIntValue222222222222);
                        return Integer.valueOf(i2);
                    case 277:
                        i3 = 67;
                        i4 = 4;
                        int iIntValue2222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue2222222222222) + (i3 | iIntValue2222222222222);
                        return Integer.valueOf(i2);
                    case 278:
                        i3 = 83;
                        i4 = 4;
                        int iIntValue22222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue22222222222222) + (i3 | iIntValue22222222222222);
                        return Integer.valueOf(i2);
                    case 279:
                        i3 = 99;
                        i4 = 4;
                        int iIntValue222222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue222222222222222) + (i3 | iIntValue222222222222222);
                        return Integer.valueOf(i2);
                    case 280:
                        i3 = 115;
                        i4 = 4;
                        int iIntValue2222222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue2222222222222222) + (i3 | iIntValue2222222222222222);
                        return Integer.valueOf(i2);
                    case 281:
                        i3 = 131;
                        int iIntValue22222222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue22222222222222222) + (i3 | iIntValue22222222222222222);
                        return Integer.valueOf(i2);
                    case 282:
                        i3 = 163;
                        int iIntValue222222222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue222222222222222222) + (i3 | iIntValue222222222222222222);
                        return Integer.valueOf(i2);
                    case 283:
                        i3 = 195;
                        int iIntValue2222222222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue2222222222222222222) + (i3 | iIntValue2222222222222222222);
                        return Integer.valueOf(i2);
                    case 284:
                        i3 = 227;
                        int iIntValue22222222222222222222 = ((Integer) r7.mnz(314156, iArr, Integer.valueOf(i4))).intValue();
                        i2 = (i3 & iIntValue22222222222222222222) + (i3 | iIntValue22222222222222222222);
                        return Integer.valueOf(i2);
                    case 285:
                        i2 = 258;
                        return Integer.valueOf(i2);
                    default:
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        Integer numValueOf2 = Integer.valueOf(iArr[0]);
                        int iUU = GZ.UU();
                        short s = (short) (((~13195) & iUU) | ((~iUU) & 13195));
                        int iUU2 = GZ.UU();
                        Object[] objArr2 = {C0368kv.BU("\u0001#%,\"6(\u00199/3", s, (short) ((iUU2 | 10959) & ((~iUU2) | (~10959)))), numValueOf, numValueOf2};
                        int iUU3 = C0333iU.UU();
                        short s2 = (short) (((~25561) & iUU3) | ((~iUU3) & 25561));
                        int[] iArr2 = new int["?\bU>\u007f!?A{GCM=I7A\u0003?7?7C6l/:..gmj)jb#5_3&\"[\u001d#-W $\u0019\u0019+QWT\u0013TZ".length()];
                        Xr xr = new Xr("?\bU>\u007f!?A{GCM=I7A\u0003?7?7C6l/:..gmj)jb#5_3&\"[\u001d#-W $\u0019\u0019+QWT\u0013TZ");
                        short s3 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm);
                            short s4 = s2;
                            int i5 = s2;
                            while (i5 != 0) {
                                int i6 = s4 ^ i5;
                                i5 = (s4 & i5) << 1;
                                s4 = i6 == true ? 1 : 0;
                            }
                            int i7 = s2;
                            while (i7 != 0) {
                                int i8 = s4 ^ i7;
                                i7 = (s4 & i7) << 1;
                                s4 = i8 == true ? 1 : 0;
                            }
                            int i9 = s4 + s3;
                            iArr2[s3] = abstractC0283bUUU.kj((i9 & iBj) + (i9 | iBj));
                            s3 = (s3 & 1) + (s3 | 1);
                        }
                        throw new FormatException(String.format(new String(iArr2, 0, s3), objArr2));
                }
            default:
                return null;
        }
    }

    public static int gU(byte[] bArr) {
        int iUU = oa.UU(YT.VU()[(66851232 | 66851130) & ((~66851232) | (~66851130))]);
        byte b = bArr[0];
        byte b2 = bArr[1];
        int i = (b | b2) & ((~b) | (~b2));
        byte b3 = bArr[GZ.UU() ^ (((~927404447) & 444615670) | ((~444615670) & 927404447))];
        int i2 = (i | b3) & ((~i) | (~b3));
        int iUU2 = ZK.UU();
        byte b4 = bArr[(iUU2 | 1651575022) & ((~iUU2) | (~1651575022))];
        int i3 = ((~b4) & i2) | ((~i2) & b4);
        int iUU3 = Xe.UU();
        int i4 = i3 ^ bArr[((~(-430314907)) & iUU3) | ((~iUU3) & (-430314907))];
        return (iUU + i4) - (iUU | i4);
    }

    @Override // qe.AbstractRunnableC0219Gv
    public Object mnz(int i, Object... objArr) {
        return Dpz(i, objArr);
    }
}
