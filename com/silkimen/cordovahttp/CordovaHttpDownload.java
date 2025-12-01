package com.silkimen.cordovahttp;

import com.silkimen.http.HttpRequest;
import com.silkimen.http.TLSConfiguration;
import java.io.File;
import java.net.URI;
import org.apache.cordova.file.FileUtils;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class CordovaHttpDownload extends CordovaHttpBase {
    private String filePath;

    public CordovaHttpDownload(String str, JSONObject jSONObject, String str2, int i, int i2, boolean z, TLSConfiguration tLSConfiguration, CordovaObservableCallbackContext cordovaObservableCallbackContext) {
        super(HttpRequest.METHOD_GET, str, jSONObject, i, i2, z, "text", tLSConfiguration, cordovaObservableCallbackContext);
        this.filePath = str2;
    }

    @Override // com.silkimen.cordovahttp.CordovaHttpBase
    protected void processResponse(HttpRequest httpRequest, CordovaHttpResponse cordovaHttpResponse) throws Exception {
        cordovaHttpResponse.setStatus(httpRequest.code());
        cordovaHttpResponse.setUrl(httpRequest.url().toString());
        cordovaHttpResponse.setHeaders(httpRequest.headers());
        if (httpRequest.code() >= 200 && httpRequest.code() < 300) {
            File file = new File(new URI(this.filePath));
            JSONObject entryForFile = FileUtils.getFilePlugin().getEntryForFile(file);
            httpRequest.receive(file);
            cordovaHttpResponse.setFileEntry(entryForFile);
            return;
        }
        cordovaHttpResponse.setErrorMessage("There was an error downloading the file");
    }
}
