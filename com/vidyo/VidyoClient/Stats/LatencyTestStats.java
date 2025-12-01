package com.vidyo.VidyoClient.Stats;

import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LatencyTestStats {
    public ArrayList<LatencyTestDataStats> latencyTestDataStats = new ArrayList<>();

    public boolean equals(Object obj) {
        if (obj instanceof LatencyTestStats) {
            return this.latencyTestDataStats.equals(((LatencyTestStats) obj).latencyTestDataStats);
        }
        return false;
    }
}
