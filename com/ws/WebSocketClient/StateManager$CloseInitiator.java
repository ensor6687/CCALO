package com.ws.WebSocketClient;

import qe.Bf;
import qe.C0470xS;
import qe.GZ;
import qe.LX;
import qe.ServiceConnectionC0361kT;
import qe.Xe;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class StateManager$CloseInitiator {
    public static final /* synthetic */ StateManager$CloseInitiator[] $VALUES;
    public static final StateManager$CloseInitiator CLIENT;
    public static final StateManager$CloseInitiator NONE;
    public static final StateManager$CloseInitiator SERVER;

    private static /* synthetic */ StateManager$CloseInitiator[] $values() {
        return (StateManager$CloseInitiator[]) fcz(128751, new Object[0]);
    }

    static {
        int iUU = GZ.UU();
        NONE = new StateManager$CloseInitiator(LX.pU("[~K/", (short) (((~20894) & iUU) | ((~iUU) & 20894)), (short) (GZ.UU() ^ 9894)), 0);
        int iUU2 = GZ.UU();
        SERVER = new StateManager$CloseInitiator(C0470xS.UU("\u0003u\u0004\tx\u0007", (short) (((~9435) & iUU2) | ((~iUU2) & 9435))), 1);
        CLIENT = new StateManager$CloseInitiator(ServiceConnectionC0361kT.XU("\",*'18", (short) (Bf.UU() ^ (-24742)), (short) (Bf.UU() ^ (-31669))), 2);
        $VALUES = $values();
    }

    private StateManager$CloseInitiator(String str, int i) {
    }

    public static Object fcz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                return new StateManager$CloseInitiator[]{NONE, SERVER, CLIENT};
            case 2:
            case 3:
            default:
                return null;
            case 4:
                return (StateManager$CloseInitiator) Enum.valueOf(StateManager$CloseInitiator.class, (String) objArr[0]);
            case 5:
                return (StateManager$CloseInitiator[]) $VALUES.clone();
        }
    }

    public static StateManager$CloseInitiator valueOf(String str) {
        return (StateManager$CloseInitiator) fcz(242054, str);
    }

    public static StateManager$CloseInitiator[] values() {
        return (StateManager$CloseInitiator[]) fcz(72105, new Object[0]);
    }
}
