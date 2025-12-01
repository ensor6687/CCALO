package org.apache.cordova.contacts;

import java.util.HashMap;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.LOG;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0520zr;
import qe.GZ;
import qe.TL;
import qe.Xr;
import qe.ZK;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public abstract class ContactAccessor {
    protected final String LOG_TAG;
    public CordovaInterface mApp;

    public class WhereOptions {
        private String where;
        private String[] whereArgs;

        WhereOptions() {
        }

        public String getWhere() {
            return this.where;
        }

        public String[] getWhereArgs() {
            return this.whereArgs;
        }

        public void setWhere(String str) {
            this.where = str;
        }

        public void setWhereArgs(String[] strArr) {
            this.whereArgs = strArr;
        }
    }

    public ContactAccessor() {
        short sUU = (short) (GZ.UU() ^ 16346);
        int iUU = GZ.UU();
        this.LOG_TAG = TL.JU("E&}<\u0002\u001d\u0010Jp,\u0006X\u001f[\u0012m", sUU, (short) (((~12791) & iUU) | ((~iUU) & 12791)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* JADX WARN: Type inference failed for: r0v164, types: [int] */
    /* JADX WARN: Type inference failed for: r0v178, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.util.HashMap<java.lang.String, java.lang.Boolean> buildPopulationSet(org.json.JSONObject r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1143
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.cordova.contacts.ContactAccessor.buildPopulationSet(org.json.JSONObject):java.util.HashMap");
    }

    public abstract JSONObject getContactById(String str) throws JSONException;

    public abstract JSONObject getContactById(String str, JSONArray jSONArray) throws JSONException;

    public String getJsonString(JSONObject jSONObject, String str) throws JSONException {
        int iUU = C0333iU.UU();
        String strUU = C0470xS.UU("[\t\t\u0010}\u0001\u0013\u0013a\u0005\u0006\t\u0018\u0019\u0016\u001a", (short) (((~12897) & iUU) | ((~iUU) & 12897)));
        String str2 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            int iUU2 = ZK.UU();
            short s = (short) (((~5637) & iUU2) | ((~iUU2) & 5637));
            short sUU = (short) (ZK.UU() ^ 11073);
            int[] iArr = new int["!)!\"".length()];
            Xr xr = new Xr("!)!\"");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i2 = i;
                while (i2 != 0) {
                    int i3 = s2 ^ i2;
                    i2 = (s2 & i2) << 1;
                    s2 = i3 == true ? 1 : 0;
                }
                iArr[i] = abstractC0283bUUU.kj((iBj - s2) + sUU);
                i = (i & 1) + (i | 1);
            }
            try {
                if (!string.equals(new String(iArr, 0, i))) {
                    return string;
                }
                StringBuilder sbAppend = new StringBuilder().append(str);
                short sUU2 = (short) (GZ.UU() ^ 15060);
                int iUU3 = GZ.UU();
                short s3 = (short) ((iUU3 | 8712) & ((~iUU3) | (~8712)));
                int[] iArr2 = new int["\u001e[Wr8)\u0015~qZ\u00056'\u001f\u0010zh\u0019\u0011F@%\u0016A".length()];
                Xr xr2 = new Xr("\u001e[Wr8)\u0015~qZ\u00056'\u001f\u0010zh\u0019\u0011F@%\u0016A");
                short s4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i4 = s4 * s3;
                    int i5 = (i4 | sUU2) & ((~i4) | (~sUU2));
                    iArr2[s4] = abstractC0283bUUU2.kj((i5 & iBj2) + (i5 | iBj2));
                    int i6 = 1;
                    while (i6 != 0) {
                        int i7 = s4 ^ i6;
                        i6 = (s4 & i6) << 1;
                        s4 = i7 == true ? 1 : 0;
                    }
                }
                LOG.d(strUU, sbAppend.append(new String(iArr2, 0, s4)).toString());
                return null;
            } catch (JSONException e) {
                e = e;
                str2 = string;
                LOG.d(strUU, C0520zr.VU("eI?\u0015\u0003\u0001yxNL\u0018qUp$c", (short) (GZ.UU() ^ 8795)) + e.getMessage());
                return str2;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    protected boolean isRequired(String str, HashMap<String, Boolean> map) {
        Boolean bool = map.get(str);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public abstract boolean remove(String str);

    public abstract String save(JSONObject jSONObject);

    public abstract JSONArray search(JSONArray jSONArray, JSONObject jSONObject);
}
