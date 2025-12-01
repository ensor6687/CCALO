package com.twca.mid;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class MidReqParam {
    private String birthday;
    private String clauseVer;
    private String msisdn;
    private String rocid;

    public MidReqParam() {
    }

    public MidReqParam(String str, String str2, String str3, String str4) {
        this.birthday = str == null ? "" : str;
        this.clauseVer = str2 == null ? "" : str2;
        this.msisdn = str3 == null ? "" : str3;
        this.rocid = str4 == null ? "" : str4;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public String getClauseVer() {
        return this.clauseVer;
    }

    public String getMsisdn() {
        return this.msisdn;
    }

    public String getRocid() {
        return this.rocid;
    }

    public void setBirthday(String str) {
        if (str == null) {
            str = "";
        }
        this.birthday = str;
    }

    public void setClauseVer(String str) {
        if (str == null) {
            str = "";
        }
        this.clauseVer = str;
    }

    public void setMsisdn(String str) {
        if (str == null) {
            str = "";
        }
        this.msisdn = str;
    }

    public void setRocid(String str) {
        if (str == null) {
            str = "";
        }
        this.rocid = str;
    }

    public String showInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("birthday", this.birthday);
            jSONObject.put("clauseVer", this.clauseVer);
            jSONObject.put("msisdn", this.msisdn);
            jSONObject.put("rocid", this.rocid);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
