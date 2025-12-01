package com.vidyo.VidyoClient;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class NetworkInterface {
    private long objPtr;
    public String address = "";
    public NetworkInterfaceFamily family = NetworkInterfaceFamily.values()[0];
    public String name = "";
    public NetworkInterfaceState state = NetworkInterfaceState.values()[0];
    public NetworkInterfaceType type = NetworkInterfaceType.values()[0];

    public enum NetworkInterfaceFamily {
        VIDYO_NETWORKINTERFACEFAMILY_Unspecified,
        VIDYO_NETWORKINTERFACEFAMILY_IPV4,
        VIDYO_NETWORKINTERFACEFAMILY_IPV6
    }

    public enum NetworkInterfaceState {
        VIDYO_NETWORKINTERFACESTATE_Unknown,
        VIDYO_NETWORKINTERFACESTATE_Up,
        VIDYO_NETWORKINTERFACESTATE_Down
    }

    public enum NetworkInterfaceTransportType {
        VIDYO_NETWORKINTERFACETRANSPORTTYPE_Signaling,
        VIDYO_NETWORKINTERFACETRANSPORTTYPE_Media,
        VIDYO_NETWORKINTERFACETRANSPORTTYPE_Data
    }

    public enum NetworkInterfaceType {
        VIDYO_NETWORKINTERFACETYPE_Other,
        VIDYO_NETWORKINTERFACETYPE_Wired,
        VIDYO_NETWORKINTERFACETYPE_WiFi,
        VIDYO_NETWORKINTERFACETYPE_Wwan,
        VIDYO_NETWORKINTERFACETYPE_Loopback,
        VIDYO_NETWORKINTERFACETYPE_Tunneled,
        VIDYO_NETWORKINTERFACETYPE_NotApplicable
    }

    private native long constructCopyNative(long j);

    private native void destructNative(long j);

    private native String getAddressNative(long j);

    private native NetworkInterfaceFamily getFamilyNative(long j);

    private native String getNameNative(long j);

    private native NetworkInterfaceState getStateNative(long j);

    private native NetworkInterfaceType getTypeNative(long j);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public NetworkInterface(long j) {
        this.objPtr = constructCopyNative(j);
    }

    protected void dispose() {
        long j = this.objPtr;
        if (j != 0) {
            destructNative(j);
        }
        this.objPtr = 0L;
    }

    protected void finalize() throws Throwable {
        try {
            dispose();
        } finally {
            super.finalize();
        }
    }

    public String getAddress() {
        return getAddressNative(this.objPtr);
    }

    public NetworkInterfaceFamily getFamily() {
        return getFamilyNative(this.objPtr);
    }

    public String getName() {
        return getNameNative(this.objPtr);
    }

    public NetworkInterfaceState getState() {
        return getStateNative(this.objPtr);
    }

    public NetworkInterfaceType getType() {
        return getTypeNative(this.objPtr);
    }
}
