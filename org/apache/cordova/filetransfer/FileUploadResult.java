package org.apache.cordova.filetransfer;

import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0478xe;
import qe.C0520zr;
import qe.GZ;
import qe.ServiceConnectionC0361kT;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class FileUploadResult {
    public long bytesSent = 0;
    public int responseCode = -1;
    public String response = null;
    public String objectId = null;

    public long getBytesSent() {
        return this.bytesSent;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getResponse() {
        return this.response;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public void setBytesSent(long j) {
        this.bytesSent = j;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setResponse(String str) {
        this.response = str;
    }

    public void setResponseCode(int i) {
        this.responseCode = i;
    }

    public JSONObject toJSONObject() throws JSONException {
        int iUU = C0478xe.UU();
        short s = (short) ((iUU | (-18042)) & ((~iUU) | (~(-18042))));
        int iUU2 = C0478xe.UU();
        StringBuilder sbAppend = new StringBuilder(ServiceConnectionC0361kT.XU("S;SOAP1DNU\u001c", s, (short) (((~(-17097)) & iUU2) | ((~iUU2) & (-17097))))).append(this.bytesSent);
        short sUU = (short) (C0333iU.UU() ^ 31866);
        int iUU3 = C0333iU.UU();
        short s2 = (short) (((~20338) & iUU3) | ((~iUU3) & 20338));
        int[] iArr = new int["}\u0004C^(F\u0012\u0014R-&(u9".length()];
        Xr xr = new Xr("}\u0004C^(F\u0012\u0014R-&(u9");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = i * s2;
            iArr[i] = abstractC0283bUUU.kj((((~sUU) & i2) | ((~i2) & sUU)) + iBj);
            i++;
        }
        StringBuilder sbAppend2 = sbAppend.append(new String(iArr, 0, i)).append(this.responseCode).append(C0520zr.VU("-F\u0005t/a~)l\u0003", (short) (GZ.UU() ^ 4354))).append(JSONObject.quote(this.response));
        short sUU2 = (short) (qd.UU() ^ (-30189));
        int[] iArr2 = new int["\u0011SELFCS'A\u0016".length()];
        Xr xr2 = new Xr("\u0011SELFCS'A\u0016");
        short s3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i3 = (sUU2 & s3) + (sUU2 | s3);
            iArr2[s3] = abstractC0283bUUU2.kj((i3 & iBj2) + (i3 | iBj2));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s3 ^ i4;
                i4 = (s3 & i4) << 1;
                s3 = i5 == true ? 1 : 0;
            }
        }
        StringBuilder sbAppend3 = sbAppend2.append(new String(iArr2, 0, s3)).append(JSONObject.quote(this.objectId));
        int iUU4 = ZK.UU();
        return new JSONObject(sbAppend3.append(C0317gZ.KU("F", (short) (((~19901) & iUU4) | ((~iUU4) & 19901)))).toString());
    }
}
