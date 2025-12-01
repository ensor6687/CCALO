package com.vidyo.VidyoClient.Connector;

import com.vidyo.VidyoClient.Connector.Connector;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorInCallEvent {
    public Connector.ConnectorInCallEventCode code = Connector.ConnectorInCallEventCode.values()[0];
    public String details = "";
    public Connector.ConnectorInCallEventClass type = Connector.ConnectorInCallEventClass.values()[0];

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectorInCallEvent)) {
            return false;
        }
        ConnectorInCallEvent connectorInCallEvent = (ConnectorInCallEvent) obj;
        return this.code == connectorInCallEvent.code && this.details.equals(connectorInCallEvent.details) && this.type == connectorInCallEvent.type;
    }
}
