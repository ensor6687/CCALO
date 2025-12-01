package org.apache.cordova.camera;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import androidx.exifinterface.media.ExifInterface;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.LOG;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class FileHelper {
    private static final String LOG_TAG;
    private static final String _DATA;

    static {
        int iUU = GZ.UU();
        int i = (441045821 | 932111586) & ((~441045821) | (~932111586));
        int i2 = ((~i) & iUU) | ((~iUU) & i);
        int iUU2 = ZK.UU();
        short s = (short) ((iUU2 | i2) & ((~iUU2) | (~i2)));
        int[] iArr = new int[":>:L8".length()];
        Xr xr = new Xr(":>:L8");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i3 = s + s2;
            iArr[s2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
        }
        _DATA = new String(iArr, 0, s2);
        int iUU3 = KK.UU();
        int i6 = (1737938334 | (-1911440740)) & ((~1737938334) | (~(-1911440740)));
        int i7 = (iUU3 | i6) & ((~iUU3) | (~i6));
        int iUU4 = Bf.UU();
        LOG_TAG = C0317gZ.KU("\u001d?A9(F:<B", (short) ((iUU4 | i7) & ((~iUU4) | (~i7))));
    }

    public static String getDataColumn(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        Cursor cursorQuery;
        String[] strArr2 = new String[1];
        short sUU = (short) (ZK.UU() ^ 19826);
        int[] iArr = new int["4:8L:".length()];
        Xr xr = new Xr("4:8L:");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i] = abstractC0283bUUU.kj((((~i) & sUU) | ((~sUU) & i)) + abstractC0283bUUU.bj(iHm));
            i = (i & 1) + (i | 1);
        }
        String str2 = new String(iArr, 0, i);
        strArr2[0] = str2;
        Cursor cursor = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, strArr2, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(str2));
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return string;
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Exception unused2) {
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static InputStream getInputStreamFromUriString(String str, CordovaInterface cordovaInterface) throws IOException {
        InputStream inputStreamOpenInputStream;
        int iUU = GZ.UU();
        short s = (short) (((~32369) & iUU) | ((~iUU) & 32369));
        int iUU2 = GZ.UU();
        if (str.startsWith(C0290cX.uU("4?=B2:?", s, (short) ((iUU2 | 11439) & ((~iUU2) | (~11439)))))) {
            return cordovaInterface.getActivity().getContentResolver().openInputStream(Uri.parse(str));
        }
        if (!str.startsWith(C0470xS.kU("oswqG=>", (short) (C0333iU.UU() ^ 19050)))) {
            return new FileInputStream(str);
        }
        short sUU = (short) (qd.UU() ^ (-2426));
        int iUU3 = qd.UU();
        int iIndexOf = str.indexOf(C0388nq.GU("Z", sUU, (short) ((iUU3 | (-5037)) & ((~iUU3) | (~(-5037))))));
        if (iIndexOf > -1) {
            str = str.substring(0, iIndexOf);
        }
        if (str.startsWith(C0470xS.bU("IMQK!\u0017\u0018\u0019LZQ`^YUQTgh[k'", (short) (Bf.UU() ^ (-30525))))) {
            return cordovaInterface.getActivity().getAssets().open(Uri.parse(str).getPath().substring(15));
        }
        try {
            inputStreamOpenInputStream = cordovaInterface.getActivity().getContentResolver().openInputStream(Uri.parse(str));
        } catch (Exception unused) {
            inputStreamOpenInputStream = null;
        }
        return inputStreamOpenInputStream == null ? new FileInputStream(getRealPath(Uri.parse(str), cordovaInterface)) : inputStreamOpenInputStream;
    }

    public static String getMimeType(String str, CordovaInterface cordovaInterface) {
        Uri uri = Uri.parse(str);
        int iUU = KK.UU();
        short s = (short) (((~(-11020)) & iUU) | ((~iUU) & (-11020)));
        int iUU2 = KK.UU();
        short s2 = (short) ((iUU2 | (-28485)) & ((~iUU2) | (~(-28485))));
        int[] iArr = new int["MG\u000f.\u000f\u000fI\u000fjR".length()];
        Xr xr = new Xr("MG\u000f.\u000f\u000fI\u000fjR");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[i % C0495yd.UU.length];
            short s4 = s;
            int i2 = s;
            while (i2 != 0) {
                int i3 = s4 ^ i2;
                i2 = (s4 & i2) << 1;
                s4 = i3 == true ? 1 : 0;
            }
            int i4 = i * s2;
            while (i4 != 0) {
                int i5 = s4 ^ i4;
                i4 = (s4 & i4) << 1;
                s4 = i5 == true ? 1 : 0;
            }
            int i6 = ((~s4) & s3) | ((~s3) & s4);
            iArr[i] = abstractC0283bUUU.kj((i6 & iBj) + (i6 | iBj));
            i++;
        }
        return str.startsWith(new String(iArr, 0, i)) ? cordovaInterface.getActivity().getContentResolver().getType(uri) : getMimeTypeForExtension(uri.getPath());
    }

    public static String getMimeTypeForExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            int i = 1;
            while (i != 0) {
                int i2 = iLastIndexOf ^ i;
                i = (iLastIndexOf & i) << 1;
                iLastIndexOf = i2;
            }
            str = str.substring(iLastIndexOf);
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        short sUU = (short) (KK.UU() ^ (-8457));
        int[] iArr = new int["M\u0001y".length()];
        Xr xr = new Xr("M\u0001y");
        int i3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i3] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((sUU | i3) & ((~sUU) | (~i3))));
            i3++;
        }
        if (!lowerCase.equals(new String(iArr, 0, i3))) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        }
        int iUU = C0478xe.UU();
        return LK.qU("+\u001bv\u0007y&t\u0016\n\u0017", (short) (((~(-8938)) & iUU) | ((~iUU) & (-8938))), (short) (C0478xe.UU() ^ (-32387)));
    }

    public static String getRealPath(Uri uri, CordovaInterface cordovaInterface) {
        return getRealPathFromURI_API11_And_Above(cordovaInterface.getActivity(), uri);
    }

    public static String getRealPath(String str, CordovaInterface cordovaInterface) {
        return getRealPath(Uri.parse(str), cordovaInterface);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v157, types: [int] */
    /* JADX WARN: Type inference failed for: r0v87, types: [int] */
    public static String getRealPathFromURI_API11_And_Above(Context context, Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            short sUU = (short) (Xe.UU() ^ (-4082));
            int iUU = Xe.UU();
            short s = (short) (((~(-6876)) & iUU) | ((~iUU) & (-6876)));
            int[] iArr = new int["kxw9m{r\u0002\u007fzvAy\u000e\u000b|\u000b\b{\b\u0010\u0012\u000e\u0012\u0002\t\bQ\t\u0015\n\u001d\u0016\u000f\u0019  ".length()];
            Xr xr = new Xr("kxw9m{r\u0002\u007fzvAy\u000e\u000b|\u000b\b{\b\u0010\u0012\u000e\u0012\u0002\t\bQ\t\u0015\n\u001d\u0016\u000f\u0019  ");
            short s2 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[s2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (sUU + s2)) - s);
                int i = 1;
                while (i != 0) {
                    int i2 = s2 ^ i;
                    i = (s2 & i) << 1;
                    s2 = i2 == true ? 1 : 0;
                }
            }
            boolean zEquals = new String(iArr, 0, s2).equals(uri.getAuthority());
            String strPU = QS.PU(ExifInterface.LATITUDE_SOUTH, (short) (ZK.UU() ^ 3450));
            if (zEquals) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(strPU);
                String str = strArrSplit[0];
                short sUU2 = (short) (qd.UU() ^ (-16280));
                int[] iArr2 = new int["Gw#DJ)y".length()];
                Xr xr2 = new Xr("Gw#DJ)y");
                int i3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj = abstractC0283bUUU2.bj(iHm2);
                    short s3 = C0495yd.UU[i3 % C0495yd.UU.length];
                    short s4 = sUU2;
                    int i4 = sUU2;
                    while (i4 != 0) {
                        int i5 = s4 ^ i4;
                        i4 = (s4 & i4) << 1;
                        s4 = i5 == true ? 1 : 0;
                    }
                    int i6 = i3;
                    while (i6 != 0) {
                        int i7 = s4 ^ i6;
                        i6 = (s4 & i6) << 1;
                        s4 = i7 == true ? 1 : 0;
                    }
                    iArr2[i3] = abstractC0283bUUU2.kj((s3 ^ s4) + iBj);
                    int i8 = 1;
                    while (i8 != 0) {
                        int i9 = i3 ^ i8;
                        i8 = (i3 & i8) << 1;
                        i3 = i9;
                    }
                }
                if (new String(iArr2, 0, i3).equalsIgnoreCase(str)) {
                    StringBuilder sbAppend = new StringBuilder().append(Environment.getExternalStorageDirectory());
                    short sUU3 = (short) (GZ.UU() ^ 6253);
                    int iUU2 = GZ.UU();
                    short s5 = (short) (((~14380) & iUU2) | ((~iUU2) & 14380));
                    int[] iArr3 = new int[":".length()];
                    Xr xr3 = new Xr(":");
                    int i10 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj2 = abstractC0283bUUU3.bj(iHm3);
                        short s6 = C0495yd.UU[i10 % C0495yd.UU.length];
                        int i11 = i10 * s5;
                        int i12 = sUU3;
                        while (i12 != 0) {
                            int i13 = i11 ^ i12;
                            i12 = (i11 & i12) << 1;
                            i11 = i13;
                        }
                        iArr3[i10] = abstractC0283bUUU3.kj(iBj2 - ((s6 | i11) & ((~s6) | (~i11))));
                        i10++;
                    }
                    return sbAppend.append(new String(iArr3, 0, i10)).append(strArrSplit[1]).toString();
                }
            } else {
                int iUU3 = C0333iU.UU();
                short s7 = (short) (((~19969) & iUU3) | ((~iUU3) & 19969));
                int[] iArr4 = new int["FSR\u0014HVM\\ZUQ\u001c_b`h\\XZhj&]irjim`dt0gsh{tmw~~".length()];
                Xr xr4 = new Xr("FSR\u0014HVM\\ZUQ\u001c_b`h\\XZhj&]irjim`dt0gsh{tmw~~");
                int i14 = 0;
                while (xr4.zm()) {
                    int iHm4 = xr4.hm();
                    AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                    int iBj3 = abstractC0283bUUU4.bj(iHm4);
                    short s8 = s7;
                    int i15 = i14;
                    while (i15 != 0) {
                        int i16 = s8 ^ i15;
                        i15 = (s8 & i15) << 1;
                        s8 = i16 == true ? 1 : 0;
                    }
                    iArr4[i14] = abstractC0283bUUU4.kj(iBj3 - s8);
                    i14++;
                }
                if (new String(iArr4, 0, i14).equals(uri.getAuthority())) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    if (documentId != null && documentId.length() > 0) {
                        short sUU4 = (short) (GZ.UU() ^ 16527);
                        int iUU4 = GZ.UU();
                        short s9 = (short) ((iUU4 | 23744) & ((~iUU4) | (~23744)));
                        int[] iArr5 = new int["TD[\u001f".length()];
                        Xr xr5 = new Xr("TD[\u001f");
                        int i17 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj4 = abstractC0283bUUU5.bj(iHm5) - (sUU4 + i17);
                            int i18 = s9;
                            while (i18 != 0) {
                                int i19 = iBj4 ^ i18;
                                i18 = (iBj4 & i18) << 1;
                                iBj4 = i19;
                            }
                            iArr5[i17] = abstractC0283bUUU5.kj(iBj4);
                            i17++;
                        }
                        String str2 = new String(iArr5, 0, i17);
                        if (documentId.startsWith(str2)) {
                            return documentId.replaceFirst(str2, "");
                        }
                        short sUU5 = (short) (KK.UU() ^ (-13137));
                        short sUU6 = (short) (KK.UU() ^ (-9007));
                        int[] iArr6 = new int["GT\b$".length()];
                        Xr xr6 = new Xr("GT\b$");
                        int i20 = 0;
                        while (xr6.zm()) {
                            int iHm6 = xr6.hm();
                            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                            int iBj5 = abstractC0283bUUU6.bj(iHm6);
                            int i21 = i20 * sUU6;
                            int i22 = ((~sUU5) & i21) | ((~i21) & sUU5);
                            iArr6[i20] = abstractC0283bUUU6.kj((i22 & iBj5) + (i22 | iBj5));
                            i20++;
                        }
                        String str3 = new String(iArr6, 0, i20);
                        String strReplaceFirst = documentId.startsWith(str3) ? documentId.replaceFirst(str3, "") : null;
                        if (strReplaceFirst != null) {
                            try {
                                if (strReplaceFirst.length() > 0) {
                                    documentId = strReplaceFirst;
                                }
                            } catch (NumberFormatException unused) {
                                int iUU5 = ZK.UU();
                                short s10 = (short) ((iUU5 | 32217) & ((~iUU5) | (~32217)));
                                int[] iArr7 = new int["&HJB1OCEK".length()];
                                Xr xr7 = new Xr("&HJB1OCEK");
                                short s11 = 0;
                                while (xr7.zm()) {
                                    int iHm7 = xr7.hm();
                                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                    iArr7[s11] = abstractC0283bUUU7.kj(s10 + s11 + abstractC0283bUUU7.bj(iHm7));
                                    s11 = (s11 & 1) + (s11 | 1);
                                }
                                String str4 = new String(iArr7, 0, s11);
                                int iUU6 = GZ.UU();
                                short s12 = (short) ((iUU6 | 5919) & ((~iUU6) | (~5919)));
                                int[] iArr8 = new int["#@L\u0004Pz@HJD7Is7A4E<3;@j3-u".length()];
                                Xr xr8 = new Xr("#@L\u0004Pz@HJD7Is7A4E<3;@j3-u");
                                int i23 = 0;
                                while (xr8.zm()) {
                                    int iHm8 = xr8.hm();
                                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                                    int iBj6 = abstractC0283bUUU8.bj(iHm8);
                                    short s13 = s12;
                                    int i24 = s12;
                                    while (i24 != 0) {
                                        int i25 = s13 ^ i24;
                                        i24 = (s13 & i24) << 1;
                                        s13 = i25 == true ? 1 : 0;
                                    }
                                    int i26 = (s13 & i23) + (s13 | i23);
                                    while (iBj6 != 0) {
                                        int i27 = i26 ^ iBj6;
                                        iBj6 = (i26 & iBj6) << 1;
                                        i26 = i27;
                                    }
                                    iArr8[i23] = abstractC0283bUUU8.kj(i26);
                                    i23++;
                                }
                                LOG.d(str4, new String(iArr8, 0, i23));
                            }
                        }
                        int iUU7 = C0333iU.UU();
                        short s14 = (short) ((iUU7 | 31725) & ((~iUU7) | (~31725)));
                        int[] iArr9 = new int["}do\u0014\u000b6&Zo6k\u0017O:Ze.1\u0007wyYjj{ <\f/g\t/\u0014fa)".length()];
                        Xr xr9 = new Xr("}do\u0014\u000b6&Zo6k\u0017O:Ze.1\u0007wyYjj{ <\f/g\t/\u0014fa)");
                        short s15 = 0;
                        while (xr9.zm()) {
                            int iHm9 = xr9.hm();
                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                            int iBj7 = abstractC0283bUUU9.bj(iHm9);
                            short s16 = C0495yd.UU[s15 % C0495yd.UU.length];
                            int i28 = s14 + s15;
                            iArr9[s15] = abstractC0283bUUU9.kj(iBj7 - ((s16 | i28) & ((~s16) | (~i28))));
                            int i29 = 1;
                            while (i29 != 0) {
                                int i30 = s15 ^ i29;
                                i29 = (s15 & i29) << 1;
                                s15 = i30 == true ? 1 : 0;
                            }
                        }
                        return getDataColumn(context, ContentUris.withAppendedId(Uri.parse(new String(iArr9, 0, s15)), Long.valueOf(documentId).longValue()), null, null);
                    }
                    return null;
                }
                int iUU8 = KK.UU();
                short s17 = (short) (((~(-22713)) & iUU8) | ((~iUU8) & (-22713)));
                int[] iArr10 = new int["*76w,:1@>95\u007fCFDL \u001c\u001e,.i*##)\"o'3(;TMW^^".length()];
                Xr xr10 = new Xr("*76w,:1@>95\u007fCFDL \u001c\u001e,.i*##)\"o'3(;TMW^^");
                int i31 = 0;
                while (xr10.zm()) {
                    int iHm10 = xr10.hm();
                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                    int iBj8 = abstractC0283bUUU10.bj(iHm10);
                    int i32 = s17 ^ i31;
                    iArr10[i31] = abstractC0283bUUU10.kj((i32 & iBj8) + (i32 | iBj8));
                    i31++;
                }
                if (new String(iArr10, 0, i31).equals(uri.getAuthority())) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(strPU);
                    String str5 = strArrSplit2[0];
                    int iUU9 = Xe.UU();
                    short s18 = (short) (((~(-10358)) & iUU9) | ((~iUU9) & (-10358)));
                    int iUU10 = Xe.UU();
                    short s19 = (short) (((~(-25776)) & iUU10) | ((~iUU10) & (-25776)));
                    int[] iArr11 = new int["\u0017\u001a\r\u0012\u000f".length()];
                    Xr xr11 = new Xr("\u0017\u001a\r\u0012\u000f");
                    int i33 = 0;
                    while (xr11.zm()) {
                        int iHm11 = xr11.hm();
                        AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                        int iBj9 = abstractC0283bUUU11.bj(iHm11);
                        short s20 = s18;
                        int i34 = i33;
                        while (i34 != 0) {
                            int i35 = s20 ^ i34;
                            i34 = (s20 & i34) << 1;
                            s20 = i35 == true ? 1 : 0;
                        }
                        while (iBj9 != 0) {
                            int i36 = s20 ^ iBj9;
                            iBj9 = (s20 & iBj9) << 1;
                            s20 = i36 == true ? 1 : 0;
                        }
                        iArr11[i33] = abstractC0283bUUU11.kj(s20 - s19);
                        i33++;
                    }
                    if (new String(iArr11, 0, i33).equals(str5)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else {
                        int iUU11 = Bf.UU();
                        short s21 = (short) (((~(-686)) & iUU11) | ((~iUU11) & (-686)));
                        int[] iArr12 = new int["=1-/:".length()];
                        Xr xr12 = new Xr("=1-/:");
                        int i37 = 0;
                        while (xr12.zm()) {
                            int iHm12 = xr12.hm();
                            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                            int iBj10 = abstractC0283bUUU12.bj(iHm12);
                            short s22 = s21;
                            int i38 = s21;
                            while (i38 != 0) {
                                int i39 = s22 ^ i38;
                                i38 = (s22 & i38) << 1;
                                s22 = i39 == true ? 1 : 0;
                            }
                            iArr12[i37] = abstractC0283bUUU12.kj(iBj10 - (((s22 & s21) + (s22 | s21)) + i37));
                            i37++;
                        }
                        if (new String(iArr12, 0, i37).equals(str5)) {
                            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        } else {
                            short sUU7 = (short) (ZK.UU() ^ 11511);
                            int iUU12 = ZK.UU();
                            short s23 = (short) (((~4782) & iUU12) | ((~iUU12) & 4782));
                            int[] iArr13 = new int["\u0007\u001a\b\f\u0011".length()];
                            Xr xr13 = new Xr("\u0007\u001a\b\f\u0011");
                            short s24 = 0;
                            while (xr13.zm()) {
                                int iHm13 = xr13.hm();
                                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                                int iBj11 = abstractC0283bUUU13.bj(iHm13);
                                int i40 = (sUU7 & s24) + (sUU7 | s24);
                                while (iBj11 != 0) {
                                    int i41 = i40 ^ iBj11;
                                    iBj11 = (i40 & iBj11) << 1;
                                    i40 = i41;
                                }
                                iArr13[s24] = abstractC0283bUUU13.kj((i40 & s23) + (i40 | s23));
                                s24 = (s24 & 1) + (s24 | 1);
                            }
                            if (new String(iArr13, 0, s24).equals(str5)) {
                                uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                            }
                        }
                    }
                    String[] strArr = {strArrSplit2[1]};
                    int iUU13 = Xe.UU();
                    short s25 = (short) (((~(-7048)) & iUU13) | ((~iUU13) & (-7048)));
                    int[] iArr14 = new int["JUQ+.".length()];
                    Xr xr14 = new Xr("JUQ+.");
                    int i42 = 0;
                    while (xr14.zm()) {
                        int iHm14 = xr14.hm();
                        AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                        int iBj12 = abstractC0283bUUU14.bj(iHm14);
                        short s26 = s25;
                        int i43 = s25;
                        while (i43 != 0) {
                            int i44 = s26 ^ i43;
                            i43 = (s26 & i43) << 1;
                            s26 = i44 == true ? 1 : 0;
                        }
                        int i45 = i42;
                        while (i45 != 0) {
                            int i46 = s26 ^ i45;
                            i45 = (s26 & i45) << 1;
                            s26 = i46 == true ? 1 : 0;
                        }
                        iArr14[i42] = abstractC0283bUUU14.kj(iBj12 - s26);
                        i42++;
                    }
                    return getDataColumn(context, uri2, new String(iArr14, 0, i42), strArr);
                }
            }
        } else {
            int iUU14 = GZ.UU();
            if (XW.jU("0\u001b0L\u001f\u001b2", (short) (((~28421) & iUU14) | ((~iUU14) & 28421)), (short) (GZ.UU() ^ 17784)).equalsIgnoreCase(uri.getScheme())) {
                return uq.vU("\u0004\u0011\fM\f\u0015\u0012\u000b\u0015\u000fT\t\u001b\u0012\u001d\u001b\u001a\u0016\\\u0011%&&a)\"&,,1h\u001foordry", (short) (GZ.UU() ^ 1033)).equals(uri.getAuthority()) ? uri.getLastPathSegment() : getDataColumn(context, uri, null, null);
            }
            int iUU15 = GZ.UU();
            short s27 = (short) (((~8946) & iUU15) | ((~iUU15) & 8946));
            int iUU16 = GZ.UU();
            if (LK.qU("r/K\u0002", s27, (short) (((~30313) & iUU16) | ((~iUU16) & 30313))).equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    public static String getRealPathFromURI_BelowAPI11(Context context, Uri uri) throws IllegalArgumentException {
        String[] strArr = new String[1];
        short sUU = (short) (GZ.UU() ^ 7945);
        int iUU = GZ.UU();
        short s = (short) ((iUU | 3643) & ((~iUU) | (~3643)));
        int[] iArr = new int["GMK_M".length()];
        Xr xr = new Xr("GMK_M");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = sUU;
            int i2 = i;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj((iBj - s2) - s);
            int i4 = 1;
            while (i4 != 0) {
                int i5 = i ^ i4;
                i4 = (i & i4) << 1;
                i = i5;
            }
        }
        String str = new String(iArr, 0, i);
        strArr[0] = str;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(str);
            cursorQuery.moveToFirst();
            return cursorQuery.getString(columnIndexOrThrow);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isDownloadsDocument(Uri uri) {
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 31639) & ((~iUU) | (~31639)));
        int[] iArr = new int["$/,k\u001e*\u001f,(!\u001bc%&\"(\u001a\u0014\u0014  Y\u000f\u0019 \u0016\u0013\u0015\u0006\b\u0016O\u0005\u000f\u0002\u0013\n\u0001\t\u000e\f".length()];
        Xr xr = new Xr("$/,k\u001e*\u001f,(!\u001bc%&\"(\u001a\u0014\u0014  Y\u000f\u0019 \u0016\u0013\u0015\u0006\b\u0016O\u0005\u000f\u0002\u0013\n\u0001\t\u000e\f");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + s;
            int i3 = (i2 & s) + (i2 | s);
            int i4 = (i3 & i) + (i3 | i);
            while (iBj != 0) {
                int i5 = i4 ^ iBj;
                iBj = (i4 & iBj) << 1;
                i4 = i5;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            int i6 = 1;
            while (i6 != 0) {
                int i7 = i ^ i6;
                i6 = (i & i6) << 1;
                i = i7;
            }
        }
        return new String(iArr, 0, i).equals(uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        int iUU = qd.UU();
        short s = (short) ((iUU | (-12480)) & ((~iUU) | (~(-12480))));
        int[] iArr = new int["&x\u000bq^\u0018Y~G%\u001eELYM\u001c~t/2tQ\u001a!\fmMCsP \u0012qS\u000fR5".length()];
        Xr xr = new Xr("&x\u000bq^\u0018Y~G%\u001eELYM\u001c~t/2tQ\u001a!\fmMCsP \u0012qS\u000fR5");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (s & s) + (s | s);
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            int i5 = (s2 | i2) & ((~s2) | (~i2));
            iArr[i] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
            i++;
        }
        return new String(iArr, 0, i).equals(uri.getAuthority());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    public static boolean isGooglePhotosUri(Uri uri) {
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-28749)) & ((~iUU) | (~(-28749))));
        int iUU2 = Xe.UU();
        short s2 = (short) (((~(-7619)) & iUU2) | ((~iUU2) & (-7619)));
        int[] iArr = new int["\u0003DD\u000eTMv\u0005t\u001a/M\u0017NzD\u000b\u0019\u001cl\u0010O~\f$B]\rk p0VI,m.k".length()];
        Xr xr = new Xr("\u0003DD\u000eTMv\u0005t\u001a/M\u0017NzD\u000b\u0019\u001cl\u0010O~\f$B]\rk p0VI,m.k");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
            int i = (s3 * s2) + s;
            iArr[s3] = abstractC0283bUUU.kj(iBj - ((s4 | i) & ((~s4) | (~i))));
            s3 = (s3 & 1) + (s3 | 1);
        }
        return new String(iArr, 0, s3).equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        int iUU = qd.UU();
        return C0470xS.UU("HUT\u0016JXO^\\WS\u001eadbj^Z\\jl(haag`.eqfyrku||", (short) ((iUU | (-8545)) & ((~iUU) | (~(-8545))))).equals(uri.getAuthority());
    }

    public static String stripFileProtocol(String str) {
        short sUU = (short) (GZ.UU() ^ 12438);
        int iUU = GZ.UU();
        return str.startsWith(ServiceConnectionC0361kT.XU("|\u0001\u0005~TJK", sUU, (short) ((iUU | 20222) & ((~iUU) | (~20222))))) ? str.substring(7) : str;
    }
}
