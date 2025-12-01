package org.altbeacon.beacon.service.scanner;

import android.bluetooth.le.ScanFilter;
import java.util.ArrayList;
import java.util.List;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.Identifier;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ScanFilterUtils {
    public static final String TAG = "ScanFilterUtils";

    public class ScanFilterData {
        public byte[] filter;
        public int manufacturer;
        public byte[] mask;
        public Long serviceUuid = null;
        public byte[] serviceUuid128Bit = new byte[0];

        ScanFilterData() {
        }
    }

    public List<ScanFilter> createWildcardScanFilters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ScanFilter.Builder().build());
        return arrayList;
    }

    public List<ScanFilterData> createScanFilterDataForBeaconParser(BeaconParser beaconParser, List<Identifier> list) {
        ArrayList arrayList = new ArrayList();
        long jLongValue = beaconParser.getMatchingBeaconTypeCode().longValue();
        int matchingBeaconTypeCodeStartOffset = beaconParser.getMatchingBeaconTypeCodeStartOffset();
        int matchingBeaconTypeCodeEndOffset = beaconParser.getMatchingBeaconTypeCodeEndOffset();
        byte[] bArrLongToByteArray = BeaconParser.longToByteArray(jLongValue, (matchingBeaconTypeCodeEndOffset - matchingBeaconTypeCodeStartOffset) + 1);
        if (list != null && list.size() > 0 && list.get(0) != null && beaconParser.getMatchingBeaconTypeCode().longValue() == 533) {
            int[] hardwareAssistManufacturers = beaconParser.getHardwareAssistManufacturers();
            if (hardwareAssistManufacturers.length > 0) {
                int i = hardwareAssistManufacturers[0];
                ScanFilterData scanFilterData = new ScanFilterData();
                scanFilterData.manufacturer = i;
                int i2 = list.size() == 2 ? 20 : 18;
                if (list.size() == 3) {
                    i2 = 22;
                }
                scanFilterData.filter = new byte[i2];
                scanFilterData.filter[0] = bArrLongToByteArray[0];
                scanFilterData.filter[1] = bArrLongToByteArray[1];
                byte[] byteArray = list.get(0).toByteArray();
                for (int i3 = 0; i3 < byteArray.length; i3++) {
                    scanFilterData.filter[i3 + 2] = byteArray[i3];
                }
                if (list.size() > 1 && list.get(1) != null) {
                    byte[] byteArray2 = list.get(1).toByteArray();
                    for (int i4 = 0; i4 < byteArray2.length; i4++) {
                        scanFilterData.filter[i4 + 18] = byteArray2[i4];
                    }
                }
                if (list.size() > 2 && list.get(2) != null) {
                    byte[] byteArray3 = list.get(2).toByteArray();
                    for (int i5 = 0; i5 < byteArray3.length; i5++) {
                        scanFilterData.filter[i5 + 20] = byteArray3[i5];
                    }
                }
                scanFilterData.mask = new byte[i2];
                for (int i6 = 0; i6 < i2; i6++) {
                    scanFilterData.mask[i6] = -1;
                }
                scanFilterData.serviceUuid = null;
                scanFilterData.serviceUuid128Bit = new byte[0];
                arrayList.add(scanFilterData);
                return arrayList;
            }
        }
        for (int i7 : beaconParser.getHardwareAssistManufacturers()) {
            ScanFilterData scanFilterData2 = new ScanFilterData();
            Long serviceUuid = beaconParser.getServiceUuid();
            int i8 = matchingBeaconTypeCodeEndOffset - 1;
            byte[] bArr = new byte[0];
            byte[] bArr2 = new byte[0];
            if (i8 > 0) {
                bArr = new byte[i8];
                bArr2 = new byte[i8];
                for (int i9 = 2; i9 <= matchingBeaconTypeCodeEndOffset; i9++) {
                    int i10 = i9 - 2;
                    if (i9 < matchingBeaconTypeCodeStartOffset) {
                        bArr[i10] = 0;
                        bArr2[i10] = 0;
                    } else {
                        bArr[i10] = bArrLongToByteArray[i9 - matchingBeaconTypeCodeStartOffset];
                        bArr2[i10] = -1;
                    }
                }
            }
            scanFilterData2.manufacturer = i7;
            scanFilterData2.filter = bArr;
            scanFilterData2.mask = bArr2;
            scanFilterData2.serviceUuid = serviceUuid;
            scanFilterData2.serviceUuid128Bit = beaconParser.getServiceUuid128Bit();
            arrayList.add(scanFilterData2);
        }
        return arrayList;
    }

    public List<ScanFilter> createScanFiltersForBeaconParsers(List<BeaconParser> list) {
        return createScanFiltersForBeaconParsers(list, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<android.bluetooth.le.ScanFilter> createScanFiltersForBeaconParsers(java.util.List<org.altbeacon.beacon.BeaconParser> r18, java.util.List<org.altbeacon.beacon.Region> r19) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.beacon.service.scanner.ScanFilterUtils.createScanFiltersForBeaconParsers(java.util.List, java.util.List):java.util.List");
    }
}
