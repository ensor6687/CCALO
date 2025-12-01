package com.vidyo.VidyoClient.Stats;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ParticipantGenerationStats {
    public boolean enabled;
    public long frameInterval;
    public long height;
    public long pixelRate;
    public long width;
    public String cameraId = "";
    public String cameraName = "";
    public String id = "";
    public String name = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof ParticipantGenerationStats)) {
            return false;
        }
        ParticipantGenerationStats participantGenerationStats = (ParticipantGenerationStats) obj;
        return this.cameraId.equals(participantGenerationStats.cameraId) && this.cameraName.equals(participantGenerationStats.cameraName) && this.enabled == participantGenerationStats.enabled && this.frameInterval == participantGenerationStats.frameInterval && this.height == participantGenerationStats.height && this.id.equals(participantGenerationStats.id) && this.name.equals(participantGenerationStats.name) && this.pixelRate == participantGenerationStats.pixelRate && this.width == participantGenerationStats.width;
    }
}
