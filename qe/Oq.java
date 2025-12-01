package qe;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Oq extends NX {
    public String KU;
    public C0409qP PU;

    private Object Twz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                if (this.kU == null) {
                    this.kU = new LinkedHashMap();
                }
                this.kU.put(str, str2);
                return this;
            case 2:
                return (GX) new Jq(this.bU, this.UU, this.gU, this.kU, this.KU, this.PU).mnz(489251, new Object[0]);
            case 3:
                this.kU = (Map) objArr[0];
                return this;
            case 4:
                this.UU = objArr[0];
                return this;
            case 5:
                this.bU = (String) objArr[0];
                return this;
            case 6:
                this.KU = (String) objArr[0];
                return this;
            case 7:
                this.PU = (C0409qP) objArr[0];
                return this;
            default:
                return null;
        }
    }

    @Override // qe.NX
    public /* bridge */ /* synthetic */ NX jh(Map map) {
        return (NX) Twz(30903, map);
    }

    @Override // qe.NX, qe.CX
    public Object mnz(int i, Object... objArr) {
        return Twz(i, objArr);
    }
}
