package com.vidyo.VidyoClient.NetworkService;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class NetworkServiceCAInfo {
    public String caFileContent = "";
    public String caFilePath = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof NetworkServiceCAInfo)) {
            return false;
        }
        NetworkServiceCAInfo networkServiceCAInfo = (NetworkServiceCAInfo) obj;
        return this.caFileContent.equals(networkServiceCAInfo.caFileContent) && this.caFilePath.equals(networkServiceCAInfo.caFilePath);
    }
}
