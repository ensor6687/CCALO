package com.vidyo.VidyoClient.Connector;

import com.vidyo.VidyoClient.Connector.Connector;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ConnectorCameraEffectInfo {
    public int blurIntensity;
    public Connector.ConnectorCameraEffectType effectType = Connector.ConnectorCameraEffectType.values()[0];
    public String pathToEffect = "";
    public String pathToResources = "";
    public String token = "";
    public String virtualBackgroundPicture = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectorCameraEffectInfo)) {
            return false;
        }
        ConnectorCameraEffectInfo connectorCameraEffectInfo = (ConnectorCameraEffectInfo) obj;
        return this.blurIntensity == connectorCameraEffectInfo.blurIntensity && this.effectType == connectorCameraEffectInfo.effectType && this.pathToEffect.equals(connectorCameraEffectInfo.pathToEffect) && this.pathToResources.equals(connectorCameraEffectInfo.pathToResources) && this.token.equals(connectorCameraEffectInfo.token) && this.virtualBackgroundPicture.equals(connectorCameraEffectInfo.virtualBackgroundPicture);
    }
}
