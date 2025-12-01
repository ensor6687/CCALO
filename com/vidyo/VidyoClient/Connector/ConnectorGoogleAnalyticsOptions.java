package com.vidyo.VidyoClient.Connector;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorGoogleAnalyticsOptions {
    public String id = "";
    public String key = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectorGoogleAnalyticsOptions)) {
            return false;
        }
        ConnectorGoogleAnalyticsOptions connectorGoogleAnalyticsOptions = (ConnectorGoogleAnalyticsOptions) obj;
        return this.id.equals(connectorGoogleAnalyticsOptions.id) && this.key.equals(connectorGoogleAnalyticsOptions.key);
    }
}
