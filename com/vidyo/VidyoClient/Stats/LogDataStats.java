package com.vidyo.VidyoClient.Stats;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LogDataStats {
    public String name = "";
    public int occurances;

    public boolean equals(Object obj) {
        if (!(obj instanceof LogDataStats)) {
            return false;
        }
        LogDataStats logDataStats = (LogDataStats) obj;
        return this.name.equals(logDataStats.name) && this.occurances == logDataStats.occurances;
    }
}
