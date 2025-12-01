package com.vidyo.VidyoClient.Stats;

import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class UserStats {
    public int port;
    public String host = "";
    public String id = "";
    public LatencyTestStats latencyTestStats = new LatencyTestStats();
    public ArrayList<RoomStats> roomStats = new ArrayList<>();
    public String serviceType = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof UserStats)) {
            return false;
        }
        UserStats userStats = (UserStats) obj;
        return this.host.equals(userStats.host) && this.id.equals(userStats.id) && this.latencyTestStats.equals(userStats.latencyTestStats) && this.port == userStats.port && this.roomStats.equals(userStats.roomStats) && this.serviceType.equals(userStats.serviceType);
    }
}
