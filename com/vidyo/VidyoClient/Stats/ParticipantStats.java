package com.vidyo.VidyoClient.Stats;

import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ParticipantStats {
    public String id = "";
    public String name = "";
    public ArrayList<RemoteVideoSourceStats> remoteCameraStats = new ArrayList<>();
    public ArrayList<RemoteMicrophoneStats> remoteMicrophoneStats = new ArrayList<>();
    public ArrayList<RemoteVideoSourceStats> remoteWindowShareStats = new ArrayList<>();
    public String userId = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof ParticipantStats)) {
            return false;
        }
        ParticipantStats participantStats = (ParticipantStats) obj;
        return this.id.equals(participantStats.id) && this.name.equals(participantStats.name) && this.remoteCameraStats.equals(participantStats.remoteCameraStats) && this.remoteMicrophoneStats.equals(participantStats.remoteMicrophoneStats) && this.remoteWindowShareStats.equals(participantStats.remoteWindowShareStats) && this.userId.equals(participantStats.userId);
    }
}
