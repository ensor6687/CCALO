package org.altbeacon.beacon.utils;

import com.google.common.base.Ascii;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class UrlBeaconUrlCompressor {
    private static final byte EDDYSTONE_URL_BIZ = 12;
    private static final byte EDDYSTONE_URL_BIZ_SLASH = 5;
    private static final byte EDDYSTONE_URL_COM = 7;
    private static final byte EDDYSTONE_URL_COM_SLASH = 0;
    private static final byte EDDYSTONE_URL_EDU = 9;
    private static final byte EDDYSTONE_URL_EDU_SLASH = 2;
    private static final int EDDYSTONE_URL_FQDN_GROUP = 3;
    private static final byte EDDYSTONE_URL_GOV = 13;
    private static final byte EDDYSTONE_URL_GOV_SLASH = 6;
    private static final byte EDDYSTONE_URL_INFO = 11;
    private static final byte EDDYSTONE_URL_INFO_SLASH = 4;
    private static final byte EDDYSTONE_URL_NET = 10;
    private static final byte EDDYSTONE_URL_NET_SLASH = 3;
    private static final byte EDDYSTONE_URL_ORG = 8;
    private static final byte EDDYSTONE_URL_ORG_SLASH = 1;
    private static final int EDDYSTONE_URL_PATH_GROUP = 5;
    private static final int EDDYSTONE_URL_PROTOCOL_GROUP = 1;
    private static final byte EDDYSTONE_URL_PROTOCOL_HTTP = 2;
    private static final byte EDDYSTONE_URL_PROTOCOL_HTTPS = 3;
    private static final byte EDDYSTONE_URL_PROTOCOL_HTTPS_WWW = 1;
    private static final byte EDDYSTONE_URL_PROTOCOL_HTTP_WWW = 0;
    private static final String EDDYSTONE_URL_REGEX = "^((?i)http|https):\\/\\/((?i)www\\.)?((?:[0-9a-zA-Z_-]+\\.?)+)(/?)([./0-9a-zA-Z_-]*)";
    private static final int EDDYSTONE_URL_SLASH_GROUP = 4;
    private static final int EDDYSTONE_URL_WWW_GROUP = 2;
    private static final byte TLD_NOT_ENCODABLE = -1;
    private static final String URL_HOST_WWW = "www.";
    private static final String URL_PROTOCOL_HTTP = "http";
    private static final String URL_PROTOCOL_HTTPS_COLON_SLASH_SLASH = "https://";
    private static final String URL_PROTOCOL_HTTPS_WWW_DOT = "https://www.";
    private static final String URL_PROTOCOL_HTTP_COLON_SLASH_SLASH = "http://";
    private static final String URL_PROTOCOL_HTTP_WWW_DOT = "http://www.";
    private static final String URL_TLD_DOT_BIZ = ".biz";
    private static final String URL_TLD_DOT_BIZ_SLASH = ".biz/";
    private static final String URL_TLD_DOT_COM = ".com";
    private static final String URL_TLD_DOT_COM_SLASH = ".com/";
    private static final String URL_TLD_DOT_EDU = ".edu";
    private static final String URL_TLD_DOT_EDU_SLASH = ".edu/";
    private static final String URL_TLD_DOT_GOV = ".gov";
    private static final String URL_TLD_DOT_GOV_SLASH = ".gov/";
    private static final String URL_TLD_DOT_INFO = ".info";
    private static final String URL_TLD_DOT_INFO_SLASH = ".info/";
    private static final String URL_TLD_DOT_NET = ".net";
    private static final String URL_TLD_DOT_NET_SLASH = ".net/";
    private static final String URL_TLD_DOT_ORG = ".org";
    private static final String URL_TLD_DOT_ORG_SLASH = ".org/";
    private static List<TLDMapEntry> tldMap = null;

    public static class TLDMapEntry {
        public final byte encodedByte;
        public final String tld;

        public TLDMapEntry(String str, byte b) {
            this.tld = str;
            this.encodedByte = b;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        tldMap = arrayList;
        arrayList.add(new TLDMapEntry(URL_TLD_DOT_COM_SLASH, (byte) 0));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_ORG_SLASH, (byte) 1));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_EDU_SLASH, (byte) 2));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_NET_SLASH, (byte) 3));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_INFO_SLASH, (byte) 4));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_BIZ_SLASH, (byte) 5));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_GOV_SLASH, (byte) 6));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_COM, (byte) 7));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_ORG, (byte) 8));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_EDU, (byte) 9));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_NET, (byte) 10));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_INFO, (byte) 11));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_BIZ, (byte) 12));
        tldMap.add(new TLDMapEntry(URL_TLD_DOT_GOV, (byte) 13));
    }

    private static byte encodedByteForTopLevelDomain(String str) {
        Iterator<TLDMapEntry> it2 = tldMap.iterator();
        byte b = -1;
        boolean zEqualsIgnoreCase = false;
        while (!zEqualsIgnoreCase && it2.hasNext()) {
            TLDMapEntry next = it2.next();
            zEqualsIgnoreCase = next.tld.equalsIgnoreCase(str);
            if (zEqualsIgnoreCase) {
                b = next.encodedByte;
            }
        }
        return b;
    }

    private static String topLevelDomainForByte(Byte b) {
        Iterator<TLDMapEntry> it2 = tldMap.iterator();
        String str = null;
        boolean z = false;
        while (!z && it2.hasNext()) {
            TLDMapEntry next = it2.next();
            z = next.encodedByte == b.byteValue();
            if (z) {
                str = next.tld;
            }
        }
        return str;
    }

    public static byte[] compress(String str) throws MalformedURLException {
        int i;
        String strGroup;
        if (str != null) {
            byte[] bArr = new byte[str.length()];
            Arrays.fill(bArr, (byte) 0);
            Matcher matcher = Pattern.compile(EDDYSTONE_URL_REGEX).matcher(str);
            if (matcher.matches()) {
                int i2 = 1;
                boolean z = matcher.group(2) != null;
                if (matcher.group(1).toLowerCase().equalsIgnoreCase("http")) {
                    bArr[0] = z ? (byte) 0 : (byte) 2;
                } else {
                    bArr[0] = z ? (byte) 1 : (byte) 3;
                }
                String[] strArrSplit = new String(matcher.group(3).getBytes()).toLowerCase().split(Pattern.quote("."));
                if (strArrSplit != null) {
                    byte[] bArr2 = {46};
                    int length = strArrSplit.length == 1 ? 1 : strArrSplit.length - 1;
                    int i3 = 1;
                    for (int i4 = 0; i4 < length; i4++) {
                        if (i4 > 0) {
                            System.arraycopy(bArr2, 0, bArr, i3, 1);
                            i3++;
                        }
                        byte[] bytes = strArrSplit[i4].getBytes();
                        int length2 = bytes.length;
                        System.arraycopy(bytes, 0, bArr, i3, length2);
                        i3 += length2;
                    }
                    if (strArrSplit.length > 1) {
                        String str2 = "." + strArrSplit[strArrSplit.length - 1];
                        String strGroup2 = matcher.group(4);
                        byte bEncodedByteForTopLevelDomain = encodedByteForTopLevelDomain(strGroup2 == null ? str2 : str2 + strGroup2);
                        if (bEncodedByteForTopLevelDomain != -1) {
                            i = i3 + 1;
                            bArr[i3] = bEncodedByteForTopLevelDomain;
                            if (strGroup2 == null) {
                                i2 = 0;
                            }
                        } else {
                            byte[] bytes2 = str2.getBytes();
                            int length3 = bytes2.length;
                            System.arraycopy(bytes2, 0, bArr, i3, length3);
                            i2 = i3 + length3;
                            i = i2;
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                        i = i3;
                    }
                } else {
                    i = i2;
                    i2 = 0;
                }
                if (i2 == 0 && (strGroup = matcher.group(4)) != null) {
                    int length4 = strGroup.length();
                    System.arraycopy(strGroup.getBytes(), 0, bArr, i, length4);
                    i += length4;
                }
                String strGroup3 = matcher.group(5);
                if (strGroup3 != null) {
                    int length5 = strGroup3.length();
                    System.arraycopy(strGroup3.getBytes(), 0, bArr, i, length5);
                    i += length5;
                }
                byte[] bArr3 = new byte[i];
                System.arraycopy(bArr, 0, bArr3, 0, i);
                return bArr3;
            }
            throw new MalformedURLException();
        }
        throw new MalformedURLException();
    }

    public static String uncompress(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int i = bArr[0] & Ascii.SI;
        int i2 = 1;
        if (i == 0) {
            stringBuffer.append(URL_PROTOCOL_HTTP_WWW_DOT);
        } else if (i == 1) {
            stringBuffer.append(URL_PROTOCOL_HTTPS_WWW_DOT);
        } else if (i == 2) {
            stringBuffer.append(URL_PROTOCOL_HTTP_COLON_SLASH_SLASH);
        } else if (i == 3) {
            stringBuffer.append(URL_PROTOCOL_HTTPS_COLON_SLASH_SLASH);
        }
        byte b = -1;
        while (i2 < bArr.length) {
            byte b2 = bArr[i2];
            if (b == 0 && b2 == 0) {
                break;
            }
            String str = topLevelDomainForByte(Byte.valueOf(b2));
            if (str != null) {
                stringBuffer.append(str);
            } else {
                stringBuffer.append((char) b2);
            }
            i2++;
            b = b2;
        }
        return stringBuffer.toString();
    }
}
