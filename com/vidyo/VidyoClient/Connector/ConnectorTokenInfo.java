package com.vidyo.VidyoClient.Connector;

import com.vidyo.VidyoClient.Connector.Connector;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorTokenInfo {
    public String token = "";
    public Connector.ConnectorTokenType tokenType = Connector.ConnectorTokenType.values()[0];

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectorTokenInfo)) {
            return false;
        }
        ConnectorTokenInfo connectorTokenInfo = (ConnectorTokenInfo) obj;
        return this.token.equals(connectorTokenInfo.token) && this.tokenType == connectorTokenInfo.tokenType;
    }
}
