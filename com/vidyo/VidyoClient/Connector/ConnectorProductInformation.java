package com.vidyo.VidyoClient.Connector;

import com.vidyo.VidyoClient.Connector.Connector;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorProductInformation {
    public Connector.ConnectorProperty propertyName = Connector.ConnectorProperty.values()[0];
    public String value = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectorProductInformation)) {
            return false;
        }
        ConnectorProductInformation connectorProductInformation = (ConnectorProductInformation) obj;
        return this.propertyName == connectorProductInformation.propertyName && this.value.equals(connectorProductInformation.value);
    }
}
