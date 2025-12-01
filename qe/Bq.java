package qe;

import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Bq extends AbstractC0492yX {
    public Bq(String str, Object obj, Map<String, String> map, Map<String, String> map2) {
        super(str, obj, map, map2);
    }

    public static boolean Ue(String str) {
        return str != null && str.isEmpty();
    }

    private Object ihz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                C0320gv c0320gv = this.KU;
                short sUU = (short) (KK.UU() ^ (-25078));
                int iUU2 = KK.UU();
                return (C0234Kv) ((C0320gv) c0320gv.mnz(504708, C0290cX.uU("1.<", sUU, (short) ((iUU2 | (-20105)) & ((~iUU2) | (~(-20105))))), null)).mnz(406852, new Object[0]);
            case 3:
                return null;
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.AbstractC0492yX
    public Object mnz(int i, Object... objArr) {
        return ihz(i, objArr);
    }
}
