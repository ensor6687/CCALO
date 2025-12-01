package com.vidyo.VidyoClient.Connector;

import com.vidyo.VidyoClient.Connector.Connector;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorGoogleAnalyticsEventTable {
    public boolean enable;
    public Connector.ConnectorGoogleAnalyticsEventAction eventAction = Connector.ConnectorGoogleAnalyticsEventAction.values()[0];
    public Connector.ConnectorGoogleAnalyticsEventCategory eventCategory = Connector.ConnectorGoogleAnalyticsEventCategory.values()[0];

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectorGoogleAnalyticsEventTable)) {
            return false;
        }
        ConnectorGoogleAnalyticsEventTable connectorGoogleAnalyticsEventTable = (ConnectorGoogleAnalyticsEventTable) obj;
        return this.enable == connectorGoogleAnalyticsEventTable.enable && this.eventAction == connectorGoogleAnalyticsEventTable.eventAction && this.eventCategory == connectorGoogleAnalyticsEventTable.eventCategory;
    }
}
