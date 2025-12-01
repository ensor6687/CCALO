package com.vidyo.VidyoClient.Stats;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class NetworkInterfaceStats {
    public boolean isUp;
    public String name = "";
    public String type = "";

    public boolean equals(Object obj) {
        if (!(obj instanceof NetworkInterfaceStats)) {
            return false;
        }
        NetworkInterfaceStats networkInterfaceStats = (NetworkInterfaceStats) obj;
        return this.isUp == networkInterfaceStats.isUp && this.name.equals(networkInterfaceStats.name) && this.type.equals(networkInterfaceStats.type);
    }
}
