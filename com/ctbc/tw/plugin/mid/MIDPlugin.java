package com.ctbc.tw.plugin.mid;

import androidx.core.app.NotificationCompat;
import com.twca.mid.MidProxy;
import com.twca.mid.MidReqParam;
import com.twca.mid.cert.PortalResponse;
import java.util.HashMap;
import java.util.Map;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class MIDPlugin extends CordovaPlugin {
    private MidProxy midProxy;

    @Override // org.apache.cordova.CordovaPlugin
    protected void pluginInitialize() {
        super.pluginInitialize();
        if (this.midProxy == null) {
            this.midProxy = new MidProxy();
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if ("doPaaSMID".equalsIgnoreCase(str)) {
            doPaaSMID(jSONArray, callbackContext);
            return true;
        }
        if ("doPaaSMsisdnAuth".equalsIgnoreCase(str)) {
            doPaaSMsisdnAuth(jSONArray, callbackContext);
            return true;
        }
        if (!"setSysParams".equalsIgnoreCase(str)) {
            return false;
        }
        setSysParams(jSONArray, callbackContext);
        return true;
    }

    private void setSysParams(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (jSONArray.length() != 2) {
            callbackContext.error("Expected 2 argument");
            return;
        }
        try {
            String string = jSONArray.getString(0);
            Object obj = jSONArray.get(1);
            assertNotBlank("reqSeq", string);
            assertNotBlank("clausVer", obj == null ? null : obj.toString());
            callbackContext.success(this.midProxy.setSysParams(string, obj));
        } catch (IllegalArgumentException e) {
            callbackContext.error("error handling args: " + e.getMessage());
        } catch (JSONException e2) {
            callbackContext.error("error handling args: " + e2.getMessage());
        }
    }

    private void doPaaSMsisdnAuth(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (jSONArray.length() != 5) {
            callbackContext.error("Expected 5 argument");
            return;
        }
        try {
            String string = jSONArray.getString(0);
            String string2 = jSONArray.getString(1);
            String string3 = jSONArray.getString(2);
            String string4 = jSONArray.getString(3);
            String string5 = jSONArray.getString(4);
            assertNotBlank("reqSeq", string);
            assertNotBlank("midProfile", string2);
            assertNotBlank("sessionKey", string3);
            assertNotBlank("msisdn", string4);
            assertNotBlank("clausVer", string5);
            MidReqParam midReqParam = new MidReqParam();
            midReqParam.setMsisdn(string4);
            midReqParam.setClauseVer(string5);
            this.midProxy.DoPaaSMsisdnAuth(this.f221cordova.getActivity(), string, string2, string3, midReqParam, new GenericPortalResponse(callbackContext));
        } catch (IllegalArgumentException e) {
            callbackContext.error("error handling args: " + e.getMessage());
        } catch (JSONException e2) {
            callbackContext.error("error handling args: " + e2.getMessage());
        }
    }

    private void doPaaSMID(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (jSONArray.length() != 4) {
            callbackContext.error("Expected 4 argument");
            return;
        }
        try {
            String string = jSONArray.getString(0);
            String string2 = jSONArray.getString(1);
            String string3 = jSONArray.getString(2);
            assertNotBlank("reqSeq", string);
            assertNotBlank("midProfile", string2);
            assertNotBlank("sessionKey", string3);
            this.midProxy.DoPaaSMID(this.f221cordova.getActivity(), string, string2, string3, convertToMidReqParam(jSONArray.getJSONObject(3)), new GenericPortalResponse(callbackContext));
        } catch (IllegalArgumentException e) {
            callbackContext.error("error handling args: " + e.getMessage());
        } catch (JSONException e2) {
            callbackContext.error("error handling args: " + e2.getMessage());
        }
    }

    private void assertNotBlank(String str, String str2) throws IllegalArgumentException {
        if (isBlank(str2)) {
            throw new IllegalArgumentException("missing required argument: " + str);
        }
    }

    private boolean isBlank(String str) {
        return str == null || str.trim().length() == 0;
    }

    private MidReqParam convertToMidReqParam(JSONObject jSONObject) throws JSONException, IllegalArgumentException {
        String string = jSONObject.getString("birthday");
        String string2 = jSONObject.getString("clauserVer");
        String string3 = jSONObject.getString("msisdn");
        String string4 = jSONObject.getString("rocId");
        assertNotBlank("birthday", string);
        assertNotBlank("clauserVer", string2);
        assertNotBlank("msisdn", string3);
        assertNotBlank("rocId", string4);
        MidReqParam midReqParam = new MidReqParam();
        midReqParam.setBirthday(string);
        midReqParam.setClauseVer(string2);
        midReqParam.setMsisdn(string3);
        midReqParam.setRocid(string4);
        return midReqParam;
    }

    public static class GenericPortalResponse implements PortalResponse {
        private CallbackContext callbackContext;

        public GenericPortalResponse(CallbackContext callbackContext) {
            this.callbackContext = callbackContext;
        }

        @Override // com.twca.mid.cert.PortalResponse
        public void exec(String str, String str2, String str3, Map<String, Object> map) {
            try {
                HashMap map2 = new HashMap();
                map2.put("code", str);
                map2.put(NotificationCompat.CATEGORY_MESSAGE, str2);
                map2.put("reserved", str3);
                map2.put("data", map);
                this.callbackContext.success(new JSONObject(map2));
            } catch (Exception e) {
                this.callbackContext.error("should not happened" + e.getMessage());
            }
        }
    }
}
