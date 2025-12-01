package org.apache.cordova.filetransfer;

import org.json.JSONException;
import org.json.JSONObject;
import qe.Bf;
import qe.C0317gZ;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0520zr;
import qe.KK;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.ZK;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class FileProgressResult {
    private boolean lengthComputable = false;
    private long loaded = 0;
    private long total = 0;

    public boolean getLengthComputable() {
        return this.lengthComputable;
    }

    public long getLoaded() {
        return this.loaded;
    }

    public long getTotal() {
        return this.total;
    }

    public void setLengthComputable(boolean z) {
        this.lengthComputable = z;
    }

    public void setLoaded(long j) {
        this.loaded = j;
    }

    public void setTotal(long j) {
        this.total = j;
    }

    public JSONObject toJSONObject() throws JSONException {
        String strGU;
        int iUU = Bf.UU();
        StringBuilder sbAppend = new StringBuilder(C0470xS.UU("\u0013\u0005\t{\u007f\u0002\u0002X", (short) ((iUU | (-18175)) & ((~iUU) | (~(-18175)))))).append(this.loaded).append(ServiceConnectionC0361kT.XU("K\u0015\u0011\u0017\u0005\u0011_", (short) (KK.UU() ^ (-20316)), (short) (KK.UU() ^ (-31253)))).append(this.total);
        int iUU2 = KK.UU();
        StringBuilder sbAppend2 = sbAppend.append(TL.JU("m(\\!\u0016\\\fa\nC\u007f@;#_#\u0018(", (short) ((iUU2 | (-21001)) & ((~iUU2) | (~(-21001)))), (short) (KK.UU() ^ (-13939))));
        if (this.lengthComputable) {
            int iUU3 = C0478xe.UU();
            strGU = C0520zr.VU("\u0003Sbx", (short) (((~(-6963)) & iUU3) | ((~iUU3) & (-6963))));
        } else {
            int iUU4 = KK.UU();
            strGU = ServiceConnectionC0361kT.gU("\u0012\f\u0016\u001c\r", (short) ((iUU4 | (-29665)) & ((~iUU4) | (~(-29665)))));
        }
        return new JSONObject(sbAppend2.append(strGU).append(C0317gZ.KU(":", (short) (ZK.UU() ^ 22479))).toString());
    }
}
