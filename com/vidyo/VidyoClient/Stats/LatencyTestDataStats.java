package com.vidyo.VidyoClient.Stats;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LatencyTestDataStats {
    public int latencyMs;
    public double latitude;
    public double longitude;
    public boolean responseReceived;
    public String address = "";
    public String name = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof LatencyTestDataStats)) {
            return false;
        }
        LatencyTestDataStats latencyTestDataStats = (LatencyTestDataStats) obj;
        return this.address.equals(latencyTestDataStats.address) && this.latencyMs == latencyTestDataStats.latencyMs && this.latitude == latencyTestDataStats.latitude && this.longitude == latencyTestDataStats.longitude && this.name.equals(latencyTestDataStats.name) && this.responseReceived == latencyTestDataStats.responseReceived;
    }
}
