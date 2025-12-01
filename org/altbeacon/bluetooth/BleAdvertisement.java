package org.altbeacon.bluetooth;

import java.util.ArrayList;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BleAdvertisement {
    private static final String TAG = "BleAdvertisement";
    private byte[] mBytes;
    private List<Pdu> mPdus;

    public BleAdvertisement(byte[] bArr) {
        this.mBytes = bArr;
        ArrayList<Pdu> arrayList = new ArrayList<>();
        parsePdus(0, bArr.length < 31 ? bArr.length : 31, arrayList);
        if (bArr.length > 31) {
            parsePdus(31, bArr.length, arrayList);
        }
        this.mPdus = arrayList;
    }

    private void parsePdus(int i, int i2, ArrayList<Pdu> arrayList) {
        do {
            Pdu pdu = Pdu.parse(this.mBytes, i);
            if (pdu != null) {
                i = i + pdu.getDeclaredLength() + 1;
                arrayList.add(pdu);
            }
            if (pdu == null) {
                return;
            }
        } while (i < i2);
    }

    public List<Pdu> getPdus() {
        return this.mPdus;
    }
}
