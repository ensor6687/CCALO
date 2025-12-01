package com.silkimen.cordovahttp;

import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class CordovaHttpResponse {
    private String body;
    private String error;
    private JSONObject fileEntry;
    private boolean hasFailed;
    private Map<String, List<String>> headers;
    private boolean isFileOperation;
    private boolean isRawResponse;
    private byte[] rawData;
    private int status;
    private String url;

    CordovaHttpResponse() {
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setHeaders(Map<String, List<String>> map) {
        this.headers = map;
    }

    public void setBody(String str) {
        this.body = str;
    }

    public void setData(byte[] bArr) {
        this.isRawResponse = true;
        this.rawData = bArr;
    }

    public void setFileEntry(JSONObject jSONObject) {
        this.isFileOperation = true;
        this.fileEntry = jSONObject;
    }

    public void setErrorMessage(String str) {
        this.hasFailed = true;
        this.error = str;
    }

    public boolean hasFailed() {
        return this.hasFailed;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(NotificationCompat.CATEGORY_STATUS, this.status);
        jSONObject.put(ImagesContract.URL, this.url);
        Map<String, List<String>> map = this.headers;
        if (map != null && !map.isEmpty()) {
            jSONObject.put("headers", new JSONObject(getFilteredHeaders()));
        }
        if (this.hasFailed) {
            jSONObject.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, this.error);
        } else if (this.isFileOperation) {
            jSONObject.put("file", this.fileEntry);
        } else if (this.isRawResponse) {
            jSONObject.put("data", Base64.encodeToString(this.rawData, 0));
        } else {
            jSONObject.put("data", this.body);
        }
        return jSONObject;
    }

    private Map<String, String> getFilteredHeaders() throws JSONException {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<String>> entry : this.headers.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (key != null && !value.isEmpty()) {
                map.put(key.toLowerCase(), TextUtils.join(", ", value));
            }
        }
        return map;
    }
}
