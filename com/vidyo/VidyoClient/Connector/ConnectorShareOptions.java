package com.vidyo.VidyoClient.Connector;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorShareOptions {
    public boolean enableAudio;
    public boolean enableHighFramerate;

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectorShareOptions)) {
            return false;
        }
        ConnectorShareOptions connectorShareOptions = (ConnectorShareOptions) obj;
        return this.enableAudio == connectorShareOptions.enableAudio && this.enableHighFramerate == connectorShareOptions.enableHighFramerate;
    }
}
