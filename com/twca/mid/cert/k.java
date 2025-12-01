package com.twca.mid.cert;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.twca.twid.client.TwidCrypto;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class k extends p<k> {
    public final String f;
    public final String g;
    public final String h;
    public String i;
    public String j;
    public String k;
    public HashMap l;

    public k(String str, String str2, String str3) {
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final HashMap a(String str) {
        HashMap map;
        Boolean bool;
        map = new HashMap();
        map.put("userID", this.f);
        str.getClass();
        str.hashCode();
        switch (str) {
            case "NoCert":
                map.put("isCertExist", Boolean.FALSE);
                bool = Boolean.TRUE;
                map.put("isReadyCert", bool);
                map.put("suggestAction", "Apply");
                return map;
            case "None":
                map.put("isCertExist", Boolean.TRUE);
                map.put("isReadyCert", Boolean.FALSE);
                map.put("suggestAction", "None");
                return map;
            case "Apply":
                bool = Boolean.TRUE;
                map.put("isCertExist", bool);
                map.put("isReadyCert", bool);
                map.put("suggestAction", "Apply");
                return map;
            case "Renew":
                Boolean bool2 = Boolean.TRUE;
                map.put("isCertExist", bool2);
                map.put("isReadyCert", bool2);
                map.put("suggestAction", "Renew");
                return map;
            default:
                return map;
        }
    }

    public final void a(String str, String str2, Map<String, String> map) throws JSONException {
        com.twca.mid.core.c cVarA;
        if (!j.c(str)) {
            com.twca.mid.core.c.a(str, str2);
            com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
            com.twca.mid.f.b(cVar, "MIDSDK.queryCert", this.g);
            com.twca.mid.core.c.a(str, str2);
            a(cVar, (Map<String, Object>) null);
            return;
        }
        this.i = map.get("deviceId");
        String str3 = this.j;
        String str4 = this.k;
        if (TextUtils.isEmpty(this.g)) {
            this.l = a("None");
            j.f64a = "None";
            cVarA = com.twca.mid.core.c.SUCCESS;
        } else {
            JSONObject[] jSONObjectArr = {null};
            String str5 = this.g + "/QuerySCertState";
            HashMap map2 = new HashMap();
            map2.put("Idno", this.f);
            map2.put("DeviceType", "HG");
            map2.put("DeviceId", this.i);
            map2.put("VenderId", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
            map2.put("HexSerial", str3);
            map2.put("CN", str4);
            map2.put("IdentifyNo", j.a(this.f + "HG" + this.i + ExifInterface.GPS_MEASUREMENT_IN_PROGRESS + str3));
            cVarA = j.a(str5, new String[]{"ResultCode", "ReturnCode", "CN", "SN", "SuggestAction"}, map2, jSONObjectArr);
            if (j.b(cVarA.f69a)) {
                String strOptString = jSONObjectArr[0].optString("SuggestAction");
                j.f64a = strOptString;
                this.l = a(strOptString);
            }
        }
        a(com.twca.mid.core.c.a(cVarA), this.l);
    }

    public final void b(String str, String str2, Map<String, String> map) throws JSONException, InterruptedException {
        if (j.c(str)) {
            this.j = map.get("sn");
            this.k = map.get("cn");
            p.c.queryDeviceID(this.b, j.d, this.f, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.k$$ExternalSyntheticLambda1
                @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                public final void onResult(String str3, String str4, Map map2) throws JSONException {
                    this.f$0.a(str3, str4, map2);
                }
            });
            return;
        }
        this.l = a("NoCert");
        j.f64a = "Apply";
        if (str.equals(b.b)) {
            a(com.twca.mid.core.c.a(com.twca.mid.core.c.SUCCESS), this.l);
            return;
        }
        com.twca.mid.core.c.a(str, str2);
        com.twca.mid.core.c cVar = com.twca.mid.core.c.SDK_COMBINED_ERRNO;
        com.twca.mid.f.b(cVar, "MIDSDK.queryCert", this.g);
        com.twca.mid.core.c.a(str, str2);
        a(cVar, (Map<String, Object>) null);
    }

    public final void c() throws JSONException {
        com.twca.mid.core.c cVarA;
        String str;
        String str2 = this.f;
        if (str2 == null || (str = this.h) == null) {
            cVarA = com.twca.mid.core.c.PORTAL_INVALID_PARAM;
        } else if (str.contains(str2)) {
            p.c.getCert(this.h, "", 4108L, 0L, new TwidCrypto.ResultHandler() { // from class: com.twca.mid.cert.k$$ExternalSyntheticLambda2
                @Override // com.twca.twid.client.TwidCrypto.ResultHandler
                public final void onResult(String str3, String str4, Map map) throws JSONException, InterruptedException {
                    this.f$0.b(str3, str4, map);
                }
            });
            return;
        } else {
            com.twca.mid.core.c cVar = com.twca.mid.core.c.PORTAL_INVALID_PARAM;
            com.twca.mid.f.b(com.twca.mid.core.c.a(cVar), "MIDSDK.queryCert", this.g);
            cVarA = com.twca.mid.core.c.a(cVar);
        }
        a(cVarA, (Map<String, Object>) null);
    }

    @Override // com.twca.mid.cert.p
    public final void a() throws InterruptedException {
        p.d.a(new Runnable() { // from class: com.twca.mid.cert.k$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f$0.c();
            }
        });
    }
}
