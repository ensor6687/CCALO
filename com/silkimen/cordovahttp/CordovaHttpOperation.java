package com.silkimen.cordovahttp;

import com.silkimen.http.TLSConfiguration;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class CordovaHttpOperation extends CordovaHttpBase {
    public CordovaHttpOperation(String str, String str2, String str3, Object obj, JSONObject jSONObject, int i, int i2, boolean z, String str4, TLSConfiguration tLSConfiguration, CordovaObservableCallbackContext cordovaObservableCallbackContext) {
        super(str, str2, str3, obj, jSONObject, i, i2, z, str4, tLSConfiguration, cordovaObservableCallbackContext);
    }

    public CordovaHttpOperation(String str, String str2, JSONObject jSONObject, int i, int i2, boolean z, String str3, TLSConfiguration tLSConfiguration, CordovaObservableCallbackContext cordovaObservableCallbackContext) {
        super(str, str2, jSONObject, i, i2, z, str3, tLSConfiguration, cordovaObservableCallbackContext);
    }
}
