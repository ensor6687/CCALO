package qe;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.Collection;
import java.util.List;
import org.apache.cordova.CallbackContext;
import org.json.JSONArray;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ua extends BroadcastReceiver {
    private static final String gU;
    public String UU;
    public List<String> bU;
    public CallbackContext kU;

    static {
        int iUU = C0478xe.UU();
        int i = (908295801 | (-946314125)) & ((~908295801) | (~(-946314125)));
        gU = uq.vU("\u001dJQI:vFHFr;:Bn<:]_\f\\L\u0007TJPJYFEDS", (short) (Xe.UU() ^ (((~i) & iUU) | ((~iUU) & i))));
    }

    public ua(CallbackContext callbackContext) {
        this.kU = callbackContext;
    }

    private Object luz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return this.UU;
            case 2:
            case 3:
            default:
                return null;
            case 4:
                Bundle resultExtras = getResultExtras(true);
                short sUU = (short) (C0478xe.UU() ^ (-23947));
                int iUU = C0478xe.UU();
                String strQU = LK.qU("\u001er\u001a\u0002;zKLj1Y/k8O@\u0012C\u0007NTL\u0005F\u001db\u0010p*\u001aP\r9sG\u001aJ+P\u001c", sUU, (short) ((iUU | (-12842)) & ((~iUU) | (~(-12842)))));
                if (resultExtras.containsKey(strQU)) {
                    this.UU = resultExtras.getString(strQU);
                }
                int iUU2 = Xe.UU();
                short s = (short) (((~(-18210)) & iUU2) | ((~iUU2) & (-18210)));
                int iUU3 = Xe.UU();
                String strBU = C0368kv.BU("\u0012 \u0017&$\u001f\u001be,* ! &l%965%r\u0019\u001c\u0018\u0019\u0019\u001d \u0012\u0012.\u001c\u0012 \u001a)\u0016\u001d\u001c+", s, (short) (((~(-23976)) & iUU3) | ((~iUU3) & (-23976))));
                if (resultExtras.containsKey(strBU)) {
                    this.bU = resultExtras.getStringArrayList(strBU);
                    this.kU.success(new JSONArray((Collection) this.bU));
                    return null;
                }
                CallbackContext callbackContext = this.kU;
                int iUU4 = ZK.UU();
                callbackContext.error(QS.PU("8ch^U\u0010]]a\fRO]\bSOXX\u0003QG\u007fK?KCP;@=J", (short) (((~21018) & iUU4) | ((~iUU4) & 21018))));
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return luz(i, objArr);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        luz(242054, context, intent);
    }
}
