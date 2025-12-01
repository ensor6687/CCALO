package com.vidyo.VidyoClient.Endpoint;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class EndpointShareOptions {
    public boolean enableAudio;
    public boolean enableHighFramerate;

    public boolean equals(Object obj) {
        if (!(obj instanceof EndpointShareOptions)) {
            return false;
        }
        EndpointShareOptions endpointShareOptions = (EndpointShareOptions) obj;
        return this.enableAudio == endpointShareOptions.enableAudio && this.enableHighFramerate == endpointShareOptions.enableHighFramerate;
    }
}
