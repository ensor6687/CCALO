package com.vidyo.VidyoClient.Stats;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class LocalRendererStreamStats {
    public long activeSpatialLayers;
    public int bufferDropped;
    public int bufferSize;
    public long height;
    public long maxSpatialLayers;
    public long width;
    public String id = "";
    public String name = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof LocalRendererStreamStats)) {
            return false;
        }
        LocalRendererStreamStats localRendererStreamStats = (LocalRendererStreamStats) obj;
        return this.activeSpatialLayers == localRendererStreamStats.activeSpatialLayers && this.bufferDropped == localRendererStreamStats.bufferDropped && this.bufferSize == localRendererStreamStats.bufferSize && this.height == localRendererStreamStats.height && this.id.equals(localRendererStreamStats.id) && this.maxSpatialLayers == localRendererStreamStats.maxSpatialLayers && this.name.equals(localRendererStreamStats.name) && this.width == localRendererStreamStats.width;
    }
}
