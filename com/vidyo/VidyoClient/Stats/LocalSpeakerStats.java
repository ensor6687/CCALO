package com.vidyo.VidyoClient.Stats;

import com.vidyo.VidyoClient.Endpoint.MediaFormat;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LocalSpeakerStats {
    public int bitsPerSample;
    public MediaFormat format = MediaFormat.values()[0];
    public String id = "";
    public String name = "";
    public int numberOfChannels;
    public int sampleRateMeasured;
    public int sampleRateSet;

    public boolean equals(Object obj) {
        if (!(obj instanceof LocalSpeakerStats)) {
            return false;
        }
        LocalSpeakerStats localSpeakerStats = (LocalSpeakerStats) obj;
        return this.bitsPerSample == localSpeakerStats.bitsPerSample && this.format == localSpeakerStats.format && this.id.equals(localSpeakerStats.id) && this.name.equals(localSpeakerStats.name) && this.numberOfChannels == localSpeakerStats.numberOfChannels && this.sampleRateMeasured == localSpeakerStats.sampleRateMeasured && this.sampleRateSet == localSpeakerStats.sampleRateSet;
    }
}
