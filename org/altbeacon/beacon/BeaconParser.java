package org.altbeacon.beacon;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.altbeacon.beacon.logging.LogManager;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BeaconParser implements Serializable {
    public static final String ALTBEACON_LAYOUT = "m:2-3=beac,i:4-19,i:20-21,i:22-23,p:24-24,d:25-25";
    public static final String EDDYSTONE_TLM_LAYOUT = "x,s:0-1=feaa,m:2-2=20,d:3-3,d:4-5,d:6-7,d:8-11,d:12-15";
    public static final String EDDYSTONE_UID_LAYOUT = "s:0-1=feaa,m:2-2=00,p:3-3:-41,i:4-13,i:14-19";
    public static final String EDDYSTONE_URL_LAYOUT = "s:0-1=feaa,m:2-2=10,p:3-3:-41,i:4-21v";
    private static final String LITTLE_ENDIAN_SUFFIX = "l";
    private static final String TAG = "BeaconParser";
    public static final String URI_BEACON_LAYOUT = "s:0-1=fed8,m:2-2=00,p:3-3:-41,i:4-21v";
    private static final String VARIABLE_LENGTH_SUFFIX = "v";
    protected List<BeaconParser> extraParsers;
    protected Boolean mAllowPduOverflow;
    protected String mBeaconLayout;
    protected Integer mDBmCorrection;
    protected final List<Integer> mDataEndOffsets;
    protected final List<Boolean> mDataLittleEndianFlags;
    protected final List<Integer> mDataStartOffsets;
    protected Boolean mExtraFrame;
    protected int[] mHardwareAssistManufacturers;
    protected String mIdentifier;
    protected final List<Integer> mIdentifierEndOffsets;
    protected final List<Boolean> mIdentifierLittleEndianFlags;
    protected final List<Integer> mIdentifierStartOffsets;
    protected final List<Boolean> mIdentifierVariableLengthFlags;
    protected Integer mLayoutSize;
    private Long mMatchingBeaconTypeCode;
    protected Integer mMatchingBeaconTypeCodeEndOffset;
    protected Integer mMatchingBeaconTypeCodeStartOffset;
    protected Integer mPowerEndOffset;
    protected Integer mPowerStartOffset;
    protected Long mServiceUuid;
    protected byte[] mServiceUuid128Bit;
    protected Integer mServiceUuidEndOffset;
    protected Integer mServiceUuidStartOffset;
    private static final Pattern I_PATTERN = Pattern.compile("i\\:(\\d+)\\-(\\d+)([blv]*)?");
    private static final Pattern M_PATTERN = Pattern.compile("m\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f]+)");
    private static final Pattern S_PATTERN = Pattern.compile("s\\:(\\d+)-(\\d+)\\=([0-9A-Fa-f\\-]+)");
    private static final Pattern D_PATTERN = Pattern.compile("d\\:(\\d+)\\-(\\d+)([bl]*)?");
    private static final Pattern P_PATTERN = Pattern.compile("p\\:(\\d+)?\\-(\\d+)?\\:?([\\-\\d]+)?");
    private static final Pattern X_PATTERN = Pattern.compile("x");
    private static final char[] HEX_ARRAY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public BeaconParser() {
        this.mIdentifierStartOffsets = new ArrayList();
        this.mIdentifierEndOffsets = new ArrayList();
        this.mIdentifierLittleEndianFlags = new ArrayList();
        this.mDataStartOffsets = new ArrayList();
        this.mDataEndOffsets = new ArrayList();
        this.mDataLittleEndianFlags = new ArrayList();
        this.mIdentifierVariableLengthFlags = new ArrayList();
        this.mServiceUuid128Bit = new byte[0];
        this.mAllowPduOverflow = true;
        this.mHardwareAssistManufacturers = new int[]{76};
        this.extraParsers = new ArrayList();
    }

    public BeaconParser(String str) {
        this.mIdentifierStartOffsets = new ArrayList();
        this.mIdentifierEndOffsets = new ArrayList();
        this.mIdentifierLittleEndianFlags = new ArrayList();
        this.mDataStartOffsets = new ArrayList();
        this.mDataEndOffsets = new ArrayList();
        this.mDataLittleEndianFlags = new ArrayList();
        this.mIdentifierVariableLengthFlags = new ArrayList();
        this.mServiceUuid128Bit = new byte[0];
        this.mAllowPduOverflow = true;
        this.mHardwareAssistManufacturers = new int[]{76};
        this.extraParsers = new ArrayList();
        this.mIdentifier = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public BeaconParser setBeaconLayout(String str) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        String str2 = null;
        LogManager.d(TAG, "API setBeaconLayout " + str, new Object[0]);
        this.mBeaconLayout = str;
        Log.d(TAG, "Parsing beacon layout: " + str);
        String[] strArrSplit = str.split(",");
        this.mExtraFrame = false;
        int length = strArrSplit.length;
        int i4 = 0;
        while (i4 < length) {
            String str3 = strArrSplit[i4];
            Matcher matcher = I_PATTERN.matcher(str3);
            while (true) {
                i = 3;
                i2 = 2;
                i3 = 1;
                if (!matcher.find()) {
                    break;
                }
                try {
                    int i5 = Integer.parseInt(matcher.group(1));
                    int i6 = Integer.parseInt(matcher.group(2));
                    this.mIdentifierLittleEndianFlags.add(Boolean.valueOf(matcher.group(3).contains(LITTLE_ENDIAN_SUFFIX)));
                    this.mIdentifierVariableLengthFlags.add(Boolean.valueOf(matcher.group(3).contains(VARIABLE_LENGTH_SUFFIX)));
                    this.mIdentifierStartOffsets.add(Integer.valueOf(i5));
                    this.mIdentifierEndOffsets.add(Integer.valueOf(i6));
                    str2 = 1;
                } catch (NumberFormatException unused) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str3);
                }
            }
            Matcher matcher2 = D_PATTERN.matcher(str3);
            while (matcher2.find()) {
                try {
                    int i7 = Integer.parseInt(matcher2.group(1));
                    int i8 = Integer.parseInt(matcher2.group(2));
                    this.mDataLittleEndianFlags.add(Boolean.valueOf(matcher2.group(3).contains(LITTLE_ENDIAN_SUFFIX)));
                    this.mDataStartOffsets.add(Integer.valueOf(i7));
                    this.mDataEndOffsets.add(Integer.valueOf(i8));
                    str2 = 1;
                } catch (NumberFormatException unused2) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str3);
                }
            }
            Matcher matcher3 = P_PATTERN.matcher(str3);
            String strGroup = str2;
            while (matcher3.find()) {
                try {
                    if (matcher3.group(1) != null && matcher3.group(2) != null) {
                        int i9 = Integer.parseInt(matcher3.group(1));
                        int i10 = Integer.parseInt(matcher3.group(2));
                        this.mPowerStartOffset = Integer.valueOf(i9);
                        this.mPowerEndOffset = Integer.valueOf(i10);
                    }
                    this.mDBmCorrection = Integer.valueOf(matcher3.group(3) != null ? Integer.parseInt(matcher3.group(3)) : 0);
                    strGroup = 1;
                } catch (NumberFormatException unused3) {
                    throw new BeaconLayoutException("Cannot parse integer power byte offset (none) in term: " + str3);
                }
            }
            Matcher matcher4 = M_PATTERN.matcher(str3);
            while (matcher4.find()) {
                try {
                    int i11 = Integer.parseInt(matcher4.group(1));
                    int i12 = Integer.parseInt(matcher4.group(2));
                    this.mMatchingBeaconTypeCodeStartOffset = Integer.valueOf(i11);
                    this.mMatchingBeaconTypeCodeEndOffset = Integer.valueOf(i12);
                    strGroup = matcher4.group(3);
                    try {
                        this.mMatchingBeaconTypeCode = Long.decode("0x" + strGroup);
                        strGroup = 1;
                    } catch (NumberFormatException unused4) {
                        throw new BeaconLayoutException("Cannot parse beacon type code: " + strGroup + " in term: " + str3);
                    }
                } catch (NumberFormatException unused5) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str3);
                }
            }
            Matcher matcher5 = S_PATTERN.matcher(str3);
            ?? r5 = strGroup;
            while (matcher5.find()) {
                try {
                    int i13 = Integer.parseInt(matcher5.group(i3));
                    int i14 = Integer.parseInt(matcher5.group(i2));
                    this.mServiceUuidStartOffset = Integer.valueOf(i13);
                    this.mServiceUuidEndOffset = Integer.valueOf(i14);
                    String strGroup2 = matcher5.group(i);
                    if ((this.mServiceUuidEndOffset.intValue() - this.mServiceUuidStartOffset.intValue()) + i3 == i2) {
                        try {
                            this.mServiceUuid = Long.decode("0x" + strGroup2);
                        } catch (NumberFormatException unused6) {
                            throw new BeaconLayoutException("Cannot parse serviceUuid: " + strGroup2 + " in term: " + str3);
                        }
                    } else if ((this.mServiceUuidEndOffset.intValue() - this.mServiceUuidStartOffset.intValue()) + i3 == 16) {
                        String strReplace = strGroup2.replace("-", "");
                        if (strReplace.length() != 32) {
                            throw new BeaconLayoutException("128-bit ServiceUuid must be 16 bytes long: " + strGroup2 + " in term: " + str3);
                        }
                        this.mServiceUuid128Bit = new byte[16];
                        for (int i15 = 0; i15 < 16; i15++) {
                            int i16 = i15 * 2;
                            String strSubstring = strReplace.substring(i16, i16 + 2);
                            try {
                                this.mServiceUuid128Bit[15 - i15] = (byte) Integer.parseInt(strSubstring, 16);
                            } catch (NumberFormatException unused7) {
                                throw new BeaconLayoutException("Cannot parse serviceUuid byte " + strSubstring + " in term: " + str3);
                            }
                        }
                    } else {
                        throw new BeaconLayoutException("Cannot parse serviceUuid -- it must be 2 bytes or 16 bytes long: " + strGroup2 + " in term: " + str3);
                    }
                    r5 = 1;
                    i = 3;
                    i2 = 2;
                    i3 = 1;
                } catch (NumberFormatException unused8) {
                    throw new BeaconLayoutException("Cannot parse integer byte offset in term: " + str3);
                }
            }
            Matcher matcher6 = X_PATTERN.matcher(str3);
            boolean z = r5;
            while (matcher6.find()) {
                z = true;
                this.mExtraFrame = true;
            }
            if (!z) {
                LogManager.d(TAG, "cannot parse term %s", str3);
                throw new BeaconLayoutException("Cannot parse beacon layout term: " + str3);
            }
            i4++;
            str2 = null;
        }
        this.mLayoutSize = Integer.valueOf(calculateLayoutSize());
        return this;
    }

    public boolean addExtraDataParser(BeaconParser beaconParser) {
        return beaconParser != null && beaconParser.mExtraFrame.booleanValue() && this.extraParsers.add(beaconParser);
    }

    public List<BeaconParser> getExtraDataParsers() {
        return new ArrayList(this.extraParsers);
    }

    public String getIdentifier() {
        return this.mIdentifier;
    }

    public int[] getHardwareAssistManufacturers() {
        return this.mHardwareAssistManufacturers;
    }

    public void setHardwareAssistManufacturerCodes(int[] iArr) {
        this.mHardwareAssistManufacturers = iArr;
    }

    public void setAllowPduOverflow(Boolean bool) {
        this.mAllowPduOverflow = bool;
    }

    public Long getMatchingBeaconTypeCode() {
        Long l = this.mMatchingBeaconTypeCode;
        if (l == null) {
            return -1L;
        }
        return l;
    }

    public int getMatchingBeaconTypeCodeStartOffset() {
        Integer num = this.mMatchingBeaconTypeCodeStartOffset;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public int getMatchingBeaconTypeCodeEndOffset() {
        Integer num = this.mMatchingBeaconTypeCodeEndOffset;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Long getServiceUuid() {
        return this.mServiceUuid;
    }

    public byte[] getServiceUuid128Bit() {
        return this.mServiceUuid128Bit;
    }

    public int getMServiceUuidStartOffset() {
        return this.mServiceUuidStartOffset.intValue();
    }

    public int getServiceUuidEndOffset() {
        return this.mServiceUuidEndOffset.intValue();
    }

    public Beacon fromScanData(byte[] bArr, int i, BluetoothDevice bluetoothDevice, long j) {
        return fromScanData(bArr, i, bluetoothDevice, j, new Beacon());
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0155, code lost:
    
        if (byteArraysMatch(r3, r16.mMatchingBeaconTypeCodeStartOffset.intValue() + r4, r6) != false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected org.altbeacon.beacon.Beacon fromScanData(byte[] r17, int r18, android.bluetooth.BluetoothDevice r19, long r20, org.altbeacon.beacon.Beacon r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.beacon.BeaconParser.fromScanData(byte[], int, android.bluetooth.BluetoothDevice, long, org.altbeacon.beacon.Beacon):org.altbeacon.beacon.Beacon");
    }

    public byte[] getBeaconAdvertisementData(Beacon beacon) {
        if (beacon.getIdentifiers().size() != getIdentifierCount()) {
            throw new IllegalArgumentException("Beacon has " + beacon.getIdentifiers().size() + " identifiers but format requires " + getIdentifierCount());
        }
        Integer num = this.mMatchingBeaconTypeCodeEndOffset;
        int iIntValue = (num == null || num.intValue() <= -1) ? -1 : this.mMatchingBeaconTypeCodeEndOffset.intValue();
        Integer num2 = this.mPowerEndOffset;
        if (num2 != null && num2.intValue() > iIntValue) {
            iIntValue = this.mPowerEndOffset.intValue();
        }
        for (int i = 0; i < this.mIdentifierEndOffsets.size(); i++) {
            if (this.mIdentifierEndOffsets.get(i) != null && this.mIdentifierEndOffsets.get(i).intValue() > iIntValue) {
                iIntValue = this.mIdentifierEndOffsets.get(i).intValue();
            }
        }
        for (int i2 = 0; i2 < this.mDataEndOffsets.size(); i2++) {
            if (this.mDataEndOffsets.get(i2) != null && this.mDataEndOffsets.get(i2).intValue() > iIntValue) {
                iIntValue = this.mDataEndOffsets.get(i2).intValue();
            }
        }
        int byteCount = 0;
        for (int i3 = 0; i3 < this.mIdentifierStartOffsets.size(); i3++) {
            if (this.mIdentifierVariableLengthFlags.get(i3).booleanValue()) {
                byteCount = (byteCount + beacon.getIdentifier(i3).getByteCount()) - ((this.mIdentifierEndOffsets.get(i3).intValue() - this.mIdentifierStartOffsets.get(i3).intValue()) + 1);
            }
        }
        byte[] bArr = new byte[(iIntValue + byteCount) - 1];
        if (this.mMatchingBeaconTypeCodeEndOffset != null) {
            getMatchingBeaconTypeCode().longValue();
            for (int iIntValue2 = this.mMatchingBeaconTypeCodeStartOffset.intValue(); iIntValue2 <= this.mMatchingBeaconTypeCodeEndOffset.intValue(); iIntValue2++) {
                bArr[iIntValue2 - 2] = (byte) ((getMatchingBeaconTypeCode().longValue() >> ((this.mMatchingBeaconTypeCodeEndOffset.intValue() - iIntValue2) * 8)) & 255);
            }
        }
        for (int i4 = 0; i4 < this.mIdentifierStartOffsets.size(); i4++) {
            byte[] byteArrayOfSpecifiedEndianness = beacon.getIdentifier(i4).toByteArrayOfSpecifiedEndianness(!this.mIdentifierLittleEndianFlags.get(i4).booleanValue());
            if (byteArrayOfSpecifiedEndianness.length < getIdentifierByteCount(i4)) {
                if (!this.mIdentifierVariableLengthFlags.get(i4).booleanValue()) {
                    if (this.mIdentifierLittleEndianFlags.get(i4).booleanValue()) {
                        byteArrayOfSpecifiedEndianness = Arrays.copyOf(byteArrayOfSpecifiedEndianness, getIdentifierByteCount(i4));
                    } else {
                        byte[] bArr2 = new byte[getIdentifierByteCount(i4)];
                        System.arraycopy(byteArrayOfSpecifiedEndianness, 0, bArr2, getIdentifierByteCount(i4) - byteArrayOfSpecifiedEndianness.length, byteArrayOfSpecifiedEndianness.length);
                        byteArrayOfSpecifiedEndianness = bArr2;
                    }
                }
                LogManager.d(TAG, "Expanded identifier because it is too short.  It is now: " + byteArrayToString(byteArrayOfSpecifiedEndianness), new Object[0]);
            } else if (byteArrayOfSpecifiedEndianness.length > getIdentifierByteCount(i4)) {
                if (this.mIdentifierLittleEndianFlags.get(i4).booleanValue()) {
                    byteArrayOfSpecifiedEndianness = Arrays.copyOfRange(byteArrayOfSpecifiedEndianness, getIdentifierByteCount(i4) - byteArrayOfSpecifiedEndianness.length, getIdentifierByteCount(i4));
                } else {
                    byteArrayOfSpecifiedEndianness = Arrays.copyOf(byteArrayOfSpecifiedEndianness, getIdentifierByteCount(i4));
                }
                LogManager.d(TAG, "Truncated identifier because it is too long.  It is now: " + byteArrayToString(byteArrayOfSpecifiedEndianness), new Object[0]);
            } else {
                LogManager.d(TAG, "Identifier size is just right: " + byteArrayToString(byteArrayOfSpecifiedEndianness), new Object[0]);
            }
            for (int iIntValue3 = this.mIdentifierStartOffsets.get(i4).intValue(); iIntValue3 <= (this.mIdentifierStartOffsets.get(i4).intValue() + byteArrayOfSpecifiedEndianness.length) - 1; iIntValue3++) {
                bArr[iIntValue3 - 2] = byteArrayOfSpecifiedEndianness[iIntValue3 - this.mIdentifierStartOffsets.get(i4).intValue()];
            }
        }
        Integer num3 = this.mPowerStartOffset;
        if (num3 != null && this.mPowerEndOffset != null && num3.intValue() >= 2) {
            for (int iIntValue4 = this.mPowerStartOffset.intValue(); iIntValue4 <= this.mPowerEndOffset.intValue(); iIntValue4++) {
                bArr[iIntValue4 - 2] = (byte) ((beacon.getTxPower() >> ((iIntValue4 - this.mPowerStartOffset.intValue()) * 8)) & 255);
            }
        }
        for (int i5 = 0; i5 < this.mDataStartOffsets.size(); i5++) {
            long jLongValue = beacon.getDataFields().get(i5).longValue();
            int iIntValue5 = this.mDataEndOffsets.get(i5).intValue() - this.mDataStartOffsets.get(i5).intValue();
            for (int i6 = 0; i6 <= iIntValue5; i6++) {
                bArr[(this.mDataStartOffsets.get(i5).intValue() - 2) + (!this.mDataLittleEndianFlags.get(i5).booleanValue() ? iIntValue5 - i6 : i6)] = (byte) ((jLongValue >> (i6 * 8)) & 255);
            }
        }
        return bArr;
    }

    public BeaconParser setMatchingBeaconTypeCode(Long l) {
        this.mMatchingBeaconTypeCode = l;
        return this;
    }

    public int getIdentifierByteCount(int i) {
        return (this.mIdentifierEndOffsets.get(i).intValue() - this.mIdentifierStartOffsets.get(i).intValue()) + 1;
    }

    public int getIdentifierCount() {
        return this.mIdentifierStartOffsets.size();
    }

    public int getDataFieldCount() {
        return this.mDataStartOffsets.size();
    }

    public String getLayout() {
        return this.mBeaconLayout;
    }

    public int getPowerCorrection() {
        return this.mDBmCorrection.intValue();
    }

    protected static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = HEX_ARRAY;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & Ascii.SI];
        }
        return new String(cArr);
    }

    public static class BeaconLayoutException extends RuntimeException {
        public BeaconLayoutException(String str) {
            super(str);
        }
    }

    public static byte[] longToByteArray(long j, int i) {
        return longToByteArray(j, i, true);
    }

    public static byte[] longToByteArray(long j, int i, boolean z) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = ((i - (z ? i2 : (i - i2) - 1)) - 1) * 8;
            bArr[i2] = (byte) ((j & (255 << i3)) >> i3);
        }
        return bArr;
    }

    private int calculateLayoutSize() {
        List<Integer> list = this.mIdentifierEndOffsets;
        int iIntValue = 0;
        if (list != null) {
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = it2.next().intValue();
                if (iIntValue2 > iIntValue) {
                    iIntValue = iIntValue2;
                }
            }
        }
        List<Integer> list2 = this.mDataEndOffsets;
        if (list2 != null) {
            Iterator<Integer> it3 = list2.iterator();
            while (it3.hasNext()) {
                int iIntValue3 = it3.next().intValue();
                if (iIntValue3 > iIntValue) {
                    iIntValue = iIntValue3;
                }
            }
        }
        Integer num = this.mPowerEndOffset;
        if (num != null && num.intValue() > iIntValue) {
            iIntValue = this.mPowerEndOffset.intValue();
        }
        Integer num2 = this.mServiceUuidEndOffset;
        if (num2 != null && num2.intValue() > iIntValue) {
            iIntValue = this.mServiceUuidEndOffset.intValue();
        }
        return iIntValue + 1;
    }

    private boolean byteArraysMatch(byte[] bArr, int i, byte[] bArr2) {
        int length = bArr2.length;
        if (bArr.length - i < length) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private String byteArrayToString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private String byteArrayToFormattedString(byte[] bArr, int i, int i2, boolean z) {
        int i3 = i2 - i;
        int i4 = i3 + 1;
        byte[] bArr2 = new byte[i4];
        if (z) {
            for (int i5 = 0; i5 <= i3; i5++) {
                bArr2[i5] = bArr[((i + i4) - 1) - i5];
            }
        } else {
            for (int i6 = 0; i6 <= i3; i6++) {
                bArr2[i6] = bArr[i + i6];
            }
        }
        if (i4 < 5) {
            long jPow = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                jPow += (bArr2[(i4 - i7) - 1] & 255) * ((long) Math.pow(256.0d, i7 * 1.0d));
            }
            return Long.toString(jPow);
        }
        String strBytesToHex = bytesToHex(bArr2);
        if (i4 == 16) {
            return strBytesToHex.substring(0, 8) + "-" + strBytesToHex.substring(8, 12) + "-" + strBytesToHex.substring(12, 16) + "-" + strBytesToHex.substring(16, 20) + "-" + strBytesToHex.substring(20, 32);
        }
        return "0x" + strBytesToHex;
    }

    private byte[] ensureMaxSize(byte[] bArr, int i) {
        return bArr.length >= i ? bArr : Arrays.copyOf(bArr, i);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.mMatchingBeaconTypeCode, this.mIdentifierStartOffsets, this.mIdentifierEndOffsets, this.mIdentifierLittleEndianFlags, this.mDataStartOffsets, this.mDataEndOffsets, this.mDataLittleEndianFlags, this.mIdentifierVariableLengthFlags, this.mMatchingBeaconTypeCodeStartOffset, this.mMatchingBeaconTypeCodeEndOffset, this.mServiceUuidStartOffset, this.mServiceUuidEndOffset, this.mServiceUuid, this.mServiceUuid128Bit, this.mExtraFrame, this.mPowerStartOffset, this.mPowerEndOffset, this.mDBmCorrection, this.mLayoutSize, this.mAllowPduOverflow, this.mIdentifier, this.mHardwareAssistManufacturers, this.extraParsers});
    }

    public boolean equals(Object obj) {
        String str;
        try {
            BeaconParser beaconParser = (BeaconParser) obj;
            String str2 = beaconParser.mBeaconLayout;
            if (str2 == null || !str2.equals(this.mBeaconLayout) || (str = beaconParser.mIdentifier) == null) {
                return false;
            }
            return str.equals(this.mIdentifier);
        } catch (ClassCastException unused) {
            return false;
        }
    }
}
