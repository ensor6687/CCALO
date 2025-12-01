package org.apache.cordova.camera;

import android.media.ExifInterface;
import java.io.IOException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.LX;
import qe.Lq;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ExifHelper {
    public String aperture = null;
    public String datetime = null;
    public String exposureTime = null;
    public String flash = null;
    public String focalLength = null;
    public String gpsAltitude = null;
    public String gpsAltitudeRef = null;
    public String gpsDateStamp = null;
    public String gpsLatitude = null;
    public String gpsLatitudeRef = null;
    public String gpsLongitude = null;
    public String gpsLongitudeRef = null;
    public String gpsProcessingMethod = null;
    public String gpsTimestamp = null;
    public String iso = null;
    public String make = null;
    public String model = null;
    public String orientation = null;
    public String whiteBalance = null;
    public ExifInterface inFile = null;
    private ExifInterface outFile = null;

    public void createInFile(String str) throws IOException {
        this.inFile = new ExifInterface(str);
    }

    public void createOutFile(String str) throws IOException {
        this.outFile = new ExifInterface(str);
    }

    public int getOrientation() throws NumberFormatException {
        int i = Integer.parseInt(this.orientation);
        if (i == 1) {
            return 0;
        }
        if (i == 6) {
            return 90;
        }
        if (i == 3) {
            return 180;
        }
        return i == 8 ? 270 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v192, types: [int] */
    public void readExifData() {
        ExifInterface exifInterface = this.inFile;
        short sUU = (short) (Xe.UU() ^ (-11929));
        int iUU = Xe.UU();
        short s = (short) (((~(-18155)) & iUU) | ((~iUU) & (-18155)));
        int[] iArr = new int["'0XQGKY".length()];
        Xr xr = new Xr("'0XQGKY");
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
            int i4 = iBj - s2;
            int i5 = s;
            while (i5 != 0) {
                int i6 = i4 ^ i5;
                i5 = (i4 & i5) << 1;
                i4 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i4);
            int i7 = 1;
            while (i7 != 0) {
                int i8 = i ^ i7;
                i7 = (i & i7) << 1;
                i = i8;
            }
        }
        this.aperture = exifInterface.getAttribute(new String(iArr, 0, i));
        ExifInterface exifInterface2 = this.inFile;
        int iUU2 = Bf.UU();
        short s3 = (short) ((iUU2 | (-18996)) & ((~iUU2) | (~(-18996))));
        short sUU2 = (short) (Bf.UU() ^ (-5021));
        int[] iArr2 = new int["a}\u0015E3\b\u0010\u0007".length()];
        Xr xr2 = new Xr("a}\u0015E3\b\u0010\u0007");
        int i9 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            int i10 = i9 * sUU2;
            iArr2[i9] = abstractC0283bUUU2.kj((((~s3) & i10) | ((~i10) & s3)) + iBj2);
            i9++;
        }
        this.datetime = exifInterface2.getAttribute(new String(iArr2, 0, i9));
        this.exposureTime = this.inFile.getAttribute(C0520zr.VU("[Cg\f\u001drI\u0002\"-1\t", (short) (Xe.UU() ^ (-3016))));
        ExifInterface exifInterface3 = this.inFile;
        int iUU3 = ZK.UU();
        short s4 = (short) (((~8510) & iUU3) | ((~iUU3) & 8510));
        int[] iArr3 = new int["\u001fD8I=".length()];
        Xr xr3 = new Xr("\u001fD8I=");
        short s5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s5] = abstractC0283bUUU3.kj(s4 + s5 + abstractC0283bUUU3.bj(iHm3));
            s5 = (s5 & 1) + (s5 | 1);
        }
        this.flash = exifInterface3.getAttribute(new String(iArr3, 0, s5));
        ExifInterface exifInterface4 = this.inFile;
        int iUU4 = Bf.UU();
        this.focalLength = exifInterface4.getAttribute(C0317gZ.KU("X\u0001spzYqyq}p", (short) ((iUU4 | (-12921)) & ((~iUU4) | (~(-12921))))));
        ExifInterface exifInterface5 = this.inFile;
        int iUU5 = Bf.UU();
        short s6 = (short) (((~(-928)) & iUU5) | ((~iUU5) & (-928)));
        int[] iArr4 = new int["JTXGs|r~\u0001pr".length()];
        Xr xr4 = new Xr("JTXGs|r~\u0001pr");
        int i11 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            int iBj3 = abstractC0283bUUU4.bj(iHm4);
            int i12 = (s6 | i11) & ((~s6) | (~i11));
            iArr4[i11] = abstractC0283bUUU4.kj((i12 & iBj3) + (i12 | iBj3));
            i11++;
        }
        this.gpsAltitude = exifInterface5.getAttribute(new String(iArr4, 0, i11));
        ExifInterface exifInterface6 = this.inFile;
        int iUU6 = qd.UU();
        short s7 = (short) (((~(-28040)) & iUU6) | ((~iUU6) & (-28040)));
        int iUU7 = qd.UU();
        this.gpsAltitudeRef = exifInterface6.getAttribute(C0290cX.uU("\u000f\u0017\u0019\u000607+55##\u000f!!", s7, (short) (((~(-26329)) & iUU7) | ((~iUU7) & (-26329)))));
        ExifInterface exifInterface7 = this.inFile;
        int iUU8 = GZ.UU();
        short s8 = (short) (((~9108) & iUU8) | ((~iUU8) & 9108));
        int[] iArr5 = new int["&04&DXJ9[IVZ".length()];
        Xr xr5 = new Xr("&04&DXJ9[IVZ");
        int i13 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj4 = abstractC0283bUUU5.bj(iHm5);
            short s9 = s8;
            int i14 = s8;
            while (i14 != 0) {
                int i15 = s9 ^ i14;
                i14 = (s9 & i14) << 1;
                s9 = i15 == true ? 1 : 0;
            }
            int i16 = s9 + s8;
            int i17 = i13;
            while (i17 != 0) {
                int i18 = i16 ^ i17;
                i17 = (i16 & i17) << 1;
                i16 = i18;
            }
            iArr5[i13] = abstractC0283bUUU5.kj(iBj4 - i16);
            i13++;
        }
        this.gpsDateStamp = exifInterface7.getAttribute(new String(iArr5, 0, i13));
        ExifInterface exifInterface8 = this.inFile;
        int iUU9 = KK.UU();
        this.gpsLatitude = exifInterface8.getAttribute(C0388nq.GU("&.0(<NBLL::", (short) (((~(-26939)) & iUU9) | ((~iUU9) & (-26939))), (short) (KK.UU() ^ (-23277))));
        ExifInterface exifInterface9 = this.inFile;
        int iUU10 = C0333iU.UU();
        short s10 = (short) ((iUU10 | 25823) & ((~iUU10) | (~25823)));
        int[] iArr6 = new int["|\u0007\u000b\u0005\u001b/%13#%\u0013')".length()];
        Xr xr6 = new Xr("|\u0007\u000b\u0005\u001b/%13#%\u0013')");
        int i19 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int i20 = (s10 & s10) + (s10 | s10);
            iArr6[i19] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - ((i20 & i19) + (i20 | i19)));
            int i21 = 1;
            while (i21 != 0) {
                int i22 = i19 ^ i21;
                i21 = (i19 & i21) << 1;
                i19 = i22;
            }
        }
        this.gpsLatitudeRef = exifInterface9.getAttribute(new String(iArr6, 0, i19));
        ExifInterface exifInterface10 = this.inFile;
        int iUU11 = C0478xe.UU();
        short s11 = (short) (((~(-6081)) & iUU11) | ((~iUU11) & (-6081)));
        int iUU12 = C0478xe.UU();
        short s12 = (short) (((~(-32072)) & iUU12) | ((~iUU12) & (-32072)));
        int[] iArr7 = new int["\u001b\u0011~Ho\u00031?k0zQ".length()];
        Xr xr7 = new Xr("\u001b\u0011~Ho\u00031?k0zQ");
        int i23 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            int i24 = s11 + s11;
            int i25 = i23 * s12;
            int i26 = C0495yd.UU[i23 % C0495yd.UU.length] ^ ((i24 & i25) + (i24 | i25));
            iArr7[i23] = abstractC0283bUUU7.kj((i26 & iBj5) + (i26 | iBj5));
            i23++;
        }
        this.gpsLongitude = exifInterface10.getAttribute(new String(iArr7, 0, i23));
        ExifInterface exifInterface11 = this.inFile;
        short sUU3 = (short) (Bf.UU() ^ (-23750));
        int[] iArr8 = new int["2:@8VTPQggYYASW".length()];
        Xr xr8 = new Xr("2:@8VTPQggYYASW");
        int i27 = 0;
        while (xr8.zm()) {
            int iHm8 = xr8.hm();
            AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
            iArr8[i27] = abstractC0283bUUU8.kj(abstractC0283bUUU8.bj(iHm8) - (((~i27) & sUU3) | ((~sUU3) & i27)));
            int i28 = 1;
            while (i28 != 0) {
                int i29 = i27 ^ i28;
                i28 = (i27 & i28) << 1;
                i27 = i29;
            }
        }
        this.gpsLongitudeRef = exifInterface11.getAttribute(new String(iArr8, 0, i27));
        ExifInterface exifInterface12 = this.inFile;
        int iUU13 = Bf.UU();
        short s13 = (short) ((iUU13 | (-10123)) & ((~iUU13) | (~(-10123))));
        int iUU14 = Bf.UU();
        this.gpsProcessingMethod = exifInterface12.getAttribute(LK.qU("\u0007]\u001cVH\nC\rX$j%a\u001du@\u0002P\u000b", s13, (short) (((~(-27775)) & iUU14) | ((~iUU14) & (-27775)))));
        ExifInterface exifInterface13 = this.inFile;
        int iUU15 = GZ.UU();
        short s14 = (short) (((~13103) & iUU15) | ((~iUU15) & 13103));
        short sUU4 = (short) (GZ.UU() ^ 1210);
        int[] iArr9 = new int["oy}\u007f\u0016\u001b\u0014\u0003%\u0013 $".length()];
        Xr xr9 = new Xr("oy}\u007f\u0016\u001b\u0014\u0003%\u0013 $");
        int i30 = 0;
        while (xr9.zm()) {
            int iHm9 = xr9.hm();
            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
            int iBj6 = abstractC0283bUUU9.bj(iHm9);
            short s15 = s14;
            int i31 = i30;
            while (i31 != 0) {
                int i32 = s15 ^ i31;
                i31 = (s15 & i31) << 1;
                s15 = i32 == true ? 1 : 0;
            }
            iArr9[i30] = abstractC0283bUUU9.kj((iBj6 - s15) - sUU4);
            int i33 = 1;
            while (i33 != 0) {
                int i34 = i30 ^ i33;
                i33 = (i30 & i33) << 1;
                i30 = i34;
            }
        }
        this.gpsTimestamp = exifInterface13.getAttribute(new String(iArr9, 0, i30));
        ExifInterface exifInterface14 = this.inFile;
        short sUU5 = (short) (C0478xe.UU() ^ (-23353));
        int[] iArr10 = new int[":C>A]QPN;I[OSKV".length()];
        Xr xr10 = new Xr(":C>A]QPN;I[OSKV");
        int i35 = 0;
        while (xr10.zm()) {
            int iHm10 = xr10.hm();
            AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
            int iBj7 = abstractC0283bUUU10.bj(iHm10);
            int i36 = sUU5 + sUU5;
            int i37 = sUU5;
            while (i37 != 0) {
                int i38 = i36 ^ i37;
                i37 = (i36 & i37) << 1;
                i36 = i38;
            }
            int i39 = i35;
            while (i39 != 0) {
                int i40 = i36 ^ i39;
                i39 = (i36 & i39) << 1;
                i36 = i40;
            }
            while (iBj7 != 0) {
                int i41 = i36 ^ iBj7;
                iBj7 = (i36 & iBj7) << 1;
                i36 = i41;
            }
            iArr10[i35] = abstractC0283bUUU10.kj(i36);
            int i42 = 1;
            while (i42 != 0) {
                int i43 = i35 ^ i42;
                i42 = (i35 & i42) << 1;
                i35 = i43;
            }
        }
        this.iso = exifInterface14.getAttribute(new String(iArr10, 0, i35));
        this.make = this.inFile.getAttribute(Lq.xU("p:(\u0001", (short) (GZ.UU() ^ 24520)));
        ExifInterface exifInterface15 = this.inFile;
        short sUU6 = (short) (C0333iU.UU() ^ 32730);
        int iUU16 = C0333iU.UU();
        this.model = exifInterface15.getAttribute(LX.pU("\u001577/\u001d", sUU6, (short) ((iUU16 | 24900) & ((~iUU16) | (~24900)))));
        this.orientation = this.inFile.getAttribute(C0470xS.UU("6ZROY`NbX__", (short) (GZ.UU() ^ 9614)));
        ExifInterface exifInterface16 = this.inFile;
        int iUU17 = qd.UU();
        short s16 = (short) (((~(-7445)) & iUU17) | ((~iUU17) & (-7445)));
        int iUU18 = qd.UU();
        short s17 = (short) ((iUU18 | (-6840)) & ((~iUU18) | (~(-6840))));
        int[] iArr11 = new int["=OQ]O-MYO]SV".length()];
        Xr xr11 = new Xr("=OQ]O-MYO]SV");
        short s18 = 0;
        while (xr11.zm()) {
            int iHm11 = xr11.hm();
            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
            int iBj8 = abstractC0283bUUU11.bj(iHm11) - (s16 + s18);
            iArr11[s18] = abstractC0283bUUU11.kj((iBj8 & s17) + (iBj8 | s17));
            int i44 = 1;
            while (i44 != 0) {
                int i45 = s18 ^ i44;
                i44 = (s18 & i44) << 1;
                s18 = i45 == true ? 1 : 0;
            }
        }
        this.whiteBalance = exifInterface16.getAttribute(new String(iArr11, 0, s18));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    public void resetOrientation() {
        int iUU = C0478xe.UU();
        short s = (short) (((~(-30904)) & iUU) | ((~iUU) & (-30904)));
        int iUU2 = C0478xe.UU();
        short s2 = (short) ((iUU2 | (-31418)) & ((~iUU2) | (~(-31418))));
        int[] iArr = new int["]".length()];
        Xr xr = new Xr("]");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj(((s3 * s2) ^ s) + abstractC0283bUUU.bj(iHm));
            s3 = (s3 & 1) + (s3 | 1);
        }
        this.orientation = new String(iArr, 0, s3);
    }

    public void writeExifData() throws IOException {
        ExifInterface exifInterface = this.outFile;
        if (exifInterface == null) {
            return;
        }
        String str = this.aperture;
        if (str != null) {
            int iUU = C0478xe.UU();
            short s = (short) (((~(-21710)) & iUU) | ((~iUU) & (-21710)));
            int[] iArr = new int["X\u0011&\u0006\nh\n".length()];
            Xr xr = new Xr("X\u0011&\u0006\nh\n");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = C0495yd.UU[i % C0495yd.UU.length];
                short s3 = s;
                int i2 = i;
                while (i2 != 0) {
                    int i3 = s3 ^ i2;
                    i2 = (s3 & i2) << 1;
                    s3 = i3 == true ? 1 : 0;
                }
                iArr[i] = abstractC0283bUUU.kj(iBj - (s2 ^ s3));
                int i4 = 1;
                while (i4 != 0) {
                    int i5 = i ^ i4;
                    i4 = (i & i4) << 1;
                    i = i5;
                }
            }
            exifInterface.setAttribute(new String(iArr, 0, i), str);
        }
        String str2 = this.datetime;
        if (str2 != null) {
            this.outFile.setAttribute(ServiceConnectionC0361kT.gU("%ASC1EH?", (short) (C0478xe.UU() ^ (-85))), str2);
        }
        String str3 = this.exposureTime;
        if (str3 != null) {
            ExifInterface exifInterface2 = this.outFile;
            int iUU2 = Bf.UU();
            exifInterface2.setAttribute(C0317gZ.KU("2d[Y\\]YK9MPG", (short) ((iUU2 | (-2369)) & ((~iUU2) | (~(-2369))))), str3);
        }
        String str4 = this.flash;
        if (str4 != null) {
            this.outFile.setAttribute(C0300eb.QU("V}s\u0007|", (short) (C0333iU.UU() ^ 14211)), str4);
        }
        String str5 = this.focalLength;
        if (str5 != null) {
            this.outFile.setAttribute(C0290cX.uU("=eXU_>V^VbU", (short) (GZ.UU() ^ 468), (short) (GZ.UU() ^ 17860)), str5);
        }
        String str6 = this.gpsAltitude;
        if (str6 != null) {
            ExifInterface exifInterface3 = this.outFile;
            short sUU = (short) (qd.UU() ^ (-2129));
            int[] iArr2 = new int["1;?.ZcYegWY".length()];
            Xr xr2 = new Xr("1;?.ZcYegWY");
            int i6 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[i6] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (((sUU + sUU) + sUU) + i6));
                i6 = (i6 & 1) + (i6 | 1);
            }
            exifInterface3.setAttribute(new String(iArr2, 0, i6), str6);
        }
        String str7 = this.gpsAltitudeRef;
        if (str7 != null) {
            ExifInterface exifInterface4 = this.outFile;
            int iUU3 = ZK.UU();
            short s4 = (short) (((~30775) & iUU3) | ((~iUU3) & 30775));
            int iUU4 = ZK.UU();
            exifInterface4.setAttribute(C0388nq.GU("HPR?ipdnn\\\\HZZ", s4, (short) ((iUU4 | 29604) & ((~iUU4) | (~29604)))), str7);
        }
        String str8 = this.gpsDateStamp;
        if (str8 != null) {
            this.outFile.setAttribute(C0470xS.bU("gqug\u0006\u001a\fz\u001d\u000b\u0018\u001c", (short) (Bf.UU() ^ (-27983))), str8);
        }
        String str9 = this.gpsLatitude;
        if (str9 != null) {
            this.outFile.setAttribute(XW.jU("x\u0019\u001d1f\b\u0005>1\u0002\"", (short) (C0333iU.UU() ^ 31077), (short) (C0333iU.UU() ^ 27113)), str9);
        }
        String str10 = this.gpsLatitudeRef;
        if (str10 != null) {
            ExifInterface exifInterface5 = this.outFile;
            int iUU5 = Bf.UU();
            exifInterface5.setAttribute(uq.vU("2:@8HZR\\hVZFTT", (short) ((iUU5 | (-14326)) & ((~iUU5) | (~(-14326))))), str10);
        }
        String str11 = this.gpsLongitude;
        if (str11 != null) {
            ExifInterface exifInterface6 = this.outFile;
            int iUU6 = GZ.UU();
            exifInterface6.setAttribute(LK.qU("`;\u0001\u000fuIE\f,o08", (short) (((~14037) & iUU6) | ((~iUU6) & 14037)), (short) (GZ.UU() ^ 3105)), str11);
        }
        String str12 = this.gpsLongitudeRef;
        if (str12 != null) {
            ExifInterface exifInterface7 = this.outFile;
            int iUU7 = KK.UU();
            short s5 = (short) ((iUU7 | (-29496)) & ((~iUU7) | (~(-29496))));
            int iUU8 = KK.UU();
            exifInterface7.setAttribute(C0368kv.BU("LVZTxxru\u0002\u0004sucwy", s5, (short) ((iUU8 | (-14247)) & ((~iUU8) | (~(-14247))))), str12);
        }
        String str13 = this.gpsProcessingMethod;
        if (str13 != null) {
            ExifInterface exifInterface8 = this.outFile;
            int iUU9 = C0333iU.UU();
            exifInterface8.setAttribute(QS.PU("+351RNABONCG?$;I<B6", (short) (((~12323) & iUU9) | ((~iUU9) & 12323))), str13);
        }
        String str14 = this.gpsTimestamp;
        if (str14 != null) {
            ExifInterface exifInterface9 = this.outFile;
            int iUU10 = Bf.UU();
            exifInterface9.setAttribute(Lq.xU("5\u000f&@7xN\u001ez\u0005\u00114", (short) ((iUU10 | (-21034)) & ((~iUU10) | (~(-21034))))), str14);
        }
        String str15 = this.iso;
        if (str15 != null) {
            ExifInterface exifInterface10 = this.outFile;
            int iUU11 = Bf.UU();
            short s6 = (short) ((iUU11 | (-17234)) & ((~iUU11) | (~(-17234))));
            int iUU12 = Bf.UU();
            exifInterface10.setAttribute(LX.pU("x8sIbDO\u001cnZS|=m}", s6, (short) (((~(-31388)) & iUU12) | ((~iUU12) & (-31388)))), str15);
        }
        String str16 = this.make;
        if (str16 != null) {
            this.outFile.setAttribute(C0470xS.UU("\u0006\u001b&!", (short) (C0478xe.UU() ^ (-15180))), str16);
        }
        String str17 = this.model;
        if (str17 != null) {
            ExifInterface exifInterface11 = this.outFile;
            int iUU13 = Xe.UU();
            short s7 = (short) ((iUU13 | (-12975)) & ((~iUU13) | (~(-12975))));
            short sUU2 = (short) (Xe.UU() ^ (-1710));
            int[] iArr3 = new int["r\u0016\f\u000e\u0016".length()];
            Xr xr3 = new Xr("r\u0016\f\u000e\u0016");
            int i7 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3) - ((s7 & i7) + (s7 | i7));
                iArr3[i7] = abstractC0283bUUU3.kj((iBj2 & sUU2) + (iBj2 | sUU2));
                i7++;
            }
            exifInterface11.setAttribute(new String(iArr3, 0, i7), str17);
        }
        String str18 = this.orientation;
        if (str18 != null) {
            ExifInterface exifInterface12 = this.outFile;
            short sUU3 = (short) (KK.UU() ^ (-6581));
            int iUU14 = KK.UU();
            short s8 = (short) ((iUU14 | (-17341)) & ((~iUU14) | (~(-17341))));
            int[] iArr4 = new int["#5\u0002\u0006eWZ6\u00013\t".length()];
            Xr xr4 = new Xr("#5\u0002\u0006eWZ6\u00013\t");
            short s9 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4);
                int i8 = s9 * s8;
                iArr4[s9] = abstractC0283bUUU4.kj(((i8 | sUU3) & ((~i8) | (~sUU3))) + iBj3);
                int i9 = 1;
                while (i9 != 0) {
                    int i10 = s9 ^ i9;
                    i9 = (s9 & i9) << 1;
                    s9 = i10 == true ? 1 : 0;
                }
            }
            exifInterface12.setAttribute(new String(iArr4, 0, s9), str18);
        }
        String str19 = this.whiteBalance;
        if (str19 != null) {
            ExifInterface exifInterface13 = this.outFile;
            int iUU15 = Xe.UU();
            short s10 = (short) (((~(-24189)) & iUU15) | ((~iUU15) & (-24189)));
            int[] iArr5 = new int["R2\u0001k,,o:TMD(".length()];
            Xr xr5 = new Xr("R2\u0001k,,o:TMD(");
            int i11 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                iArr5[i11] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - (C0495yd.UU[i11 % C0495yd.UU.length] ^ (s10 + i11)));
                i11++;
            }
            exifInterface13.setAttribute(new String(iArr5, 0, i11), str19);
        }
        this.outFile.saveAttributes();
    }
}
