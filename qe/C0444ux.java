package qe;

import com.ws.WebSocketClient.StateManager$CloseInitiator;
import com.ws.WebSocketClient.WebSocketState;
import java.lang.reflect.Field;

/* renamed from: qe.ux, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0444ux {
    public static PX gU = null;
    public static long kU = 10000;
    public StateManager$CloseInitiator UU = StateManager$CloseInitiator.NONE;
    public WebSocketState bU = WebSocketState.CREATED;

    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Throwable] */
    public static EnumC0349jf UU() {
        Object obj;
        int i = (1025545947 ^ 1754680064) ^ 1438035999;
        short sUU = (short) (ZK.UU() ^ ((((~279655333) & 1760039512) | ((~1760039512) & 279655333)) ^ 2017688965));
        int iUU = ZK.UU();
        short s = (short) ((iUU | i) & ((~iUU) | (~i)));
        int[] iArr = new int["2E'~.".length()];
        Xr xr = new Xr("2E'~.");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s2 * s;
            iArr[s2] = abstractC0283bUUU.kj((((~sUU) & i2) | ((~i2) & sUU)) + iBj);
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        String str = new String(iArr, 0, s2);
        int i5 = (547252743 | 1949328212) & ((~547252743) | (~1949328212));
        int i6 = (i5 | (-1420689906)) & ((~i5) | (~(-1420689906)));
        int iUU2 = KK.UU();
        short s3 = (short) ((iUU2 | i6) & ((~iUU2) | (~i6)));
        int[] iArr2 = new int["Hh".length()];
        Xr xr2 = new Xr("Hh");
        int i7 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s4 = C0495yd.UU[i7 % C0495yd.UU.length];
            short s5 = s3;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s5 ^ i8;
                i8 = (s5 & i8) << 1;
                s5 = i9 == true ? 1 : 0;
            }
            iArr2[i7] = abstractC0283bUUU2.kj(iBj2 - (((~s5) & s4) | ((~s4) & s5)));
            int i10 = 1;
            while (i10 != 0) {
                int i11 = i7 ^ i10;
                i10 = (i7 & i10) << 1;
                i7 = i11;
            }
        }
        String str2 = new String(iArr2, 0, i7);
        try {
            Class<?> cls = Class.forName(str);
            Field field = 0 != 0 ? cls.getField(str2) : cls.getDeclaredField(str2);
            field.setAccessible(true);
            obj = field.get(null);
        } catch (Throwable th) {
            obj = null;
        }
        return (EnumC0349jf) obj;
    }

    private Object duz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                StateManager$CloseInitiator stateManager$CloseInitiator = (StateManager$CloseInitiator) objArr[0];
                this.bU = WebSocketState.CLOSING;
                if (this.UU == StateManager$CloseInitiator.NONE) {
                    this.UU = stateManager$CloseInitiator;
                    break;
                }
                break;
        }
        return null;
    }

    public Object mnz(int i, Object... objArr) {
        return duz(i, objArr);
    }
}
