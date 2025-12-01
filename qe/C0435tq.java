package qe;

import java.util.Map;

/* renamed from: qe.tq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0435tq extends Dq {
    private Object trz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 2:
                String str = this.bU;
                Object obj = this.UU;
                Map<String, String> map = this.gU;
                Map<String, String> map2 = this.kU;
                int iUU2 = qd.UU();
                return (GX) new Gq(null, null, C0520zr.VU("h4Be", (short) (((~(-28547)) & iUU2) | ((~iUU2) & (-28547)))), str, obj, map, map2).mnz(329601, new Object[0]);
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.Dq, qe.NX, qe.CX
    public Object mnz(int i, Object... objArr) {
        return trz(i, objArr);
    }
}
