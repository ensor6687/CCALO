package com.vidyo.VidyoClient.Connector;

import com.vidyo.VidyoClient.Connector.Connector;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorConnectionProperties {
    public boolean hasModeratorPin;
    public boolean hasRoomPin;
    public boolean isRoomLocked;
    public boolean isVp9Enabled;
    public int maxReceiveBandWidth;
    public int maxSendBandWidth;
    public int maximumRoomPinLength;
    public int minimumRoomPinLength;
    public Connector.ConnectorRecordingState recordingState = Connector.ConnectorRecordingState.values()[0];
    public String roomName = "";
    public Connector.ConnectorWebcastingState webcastingState = Connector.ConnectorWebcastingState.values()[0];

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectorConnectionProperties)) {
            return false;
        }
        ConnectorConnectionProperties connectorConnectionProperties = (ConnectorConnectionProperties) obj;
        return this.hasModeratorPin == connectorConnectionProperties.hasModeratorPin && this.hasRoomPin == connectorConnectionProperties.hasRoomPin && this.isRoomLocked == connectorConnectionProperties.isRoomLocked && this.isVp9Enabled == connectorConnectionProperties.isVp9Enabled && this.maxReceiveBandWidth == connectorConnectionProperties.maxReceiveBandWidth && this.maxSendBandWidth == connectorConnectionProperties.maxSendBandWidth && this.maximumRoomPinLength == connectorConnectionProperties.maximumRoomPinLength && this.minimumRoomPinLength == connectorConnectionProperties.minimumRoomPinLength && this.recordingState == connectorConnectionProperties.recordingState && this.roomName.equals(connectorConnectionProperties.roomName) && this.webcastingState == connectorConnectionProperties.webcastingState;
    }
}
