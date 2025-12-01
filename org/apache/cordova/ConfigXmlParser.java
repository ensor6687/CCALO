package org.apache.cordova;

import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.LX;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ConfigXmlParser {
    private static String DEFAULT_HOSTNAME = "";
    private static String SCHEME_HTTP = "";
    private static String SCHEME_HTTPS = "";
    private static String TAG = "";
    private String contentSrc;
    public String launchUrl;
    private CordovaPreferences prefs = new CordovaPreferences();
    private ArrayList<PluginEntry> pluginEntries = new ArrayList<>(20);
    boolean insideFeature = false;
    String service = "";
    String pluginClass = "";
    String paramType = "";
    boolean onload = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [int] */
    static {
        String str = TAG;
        short sUU = (short) (Xe.UU() ^ (-7783));
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-18694)) & ((~iUU) | (~(-18694))));
        int[] iArr = new int["#%\u0005C\u0011\u001d|\u000f?\u0011Od\\I\n".length()];
        Xr xr = new Xr("#%\u0005C\u0011\u001d|\u000f?\u0011Od\\I\n");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = (sUU & sUU) + (sUU | sUU) + (i * s);
            iArr[i] = abstractC0283bUUU.kj((((~i2) & s2) | ((~s2) & i2)) + iBj);
            i++;
        }
        TAG = new String(iArr, 0, i);
        String str2 = SCHEME_HTTPS;
        int iUU2 = C0478xe.UU();
        short s3 = (short) (((~(-22357)) & iUU2) | ((~iUU2) & (-22357)));
        int[] iArr2 = new int["|\n\u000b\b\f".length()];
        Xr xr2 = new Xr("|\n\u000b\b\f");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int i4 = s3 + s3;
            iArr2[i3] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - ((i4 & i3) + (i4 | i3)));
            i3++;
        }
        SCHEME_HTTPS = new String(iArr2, 0, i3);
        String str3 = SCHEME_HTTP;
        int iUU3 = qd.UU();
        short s4 = (short) ((iUU3 | (-32582)) & ((~iUU3) | (~(-32582))));
        int iUU4 = qd.UU();
        SCHEME_HTTP = C0388nq.GU("z\u0006\u0005\u007f", s4, (short) (((~(-2958)) & iUU4) | ((~iUU4) & (-2958))));
        String str4 = DEFAULT_HOSTNAME;
        int iUU5 = GZ.UU();
        short s5 = (short) (((~5085) & iUU5) | ((~iUU5) & 5085));
        int[] iArr3 = new int["LPEDPMUZ\\".length()];
        Xr xr3 = new Xr("LPEDPMUZ\\");
        short s6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            short s7 = s5;
            int i5 = s5;
            while (i5 != 0) {
                int i6 = s7 ^ i5;
                i5 = (s7 & i5) << 1;
                s7 = i6 == true ? 1 : 0;
            }
            int i7 = s5;
            while (i7 != 0) {
                int i8 = s7 ^ i7;
                i7 = (s7 & i7) << 1;
                s7 = i8 == true ? 1 : 0;
            }
            iArr3[s6] = abstractC0283bUUU3.kj(iBj2 - (s7 + s6));
            s6 = (s6 & 1) + (s6 | 1);
        }
        DEFAULT_HOSTNAME = new String(iArr3, 0, s6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v113, types: [int] */
    /* JADX WARN: Type inference failed for: r0v43, types: [int] */
    private String getLaunchUrlPrefix() {
        CordovaPreferences cordovaPreferences = this.prefs;
        int iUU = Xe.UU();
        short s = (short) (((~(-31867)) & iUU) | ((~iUU) & (-31867)));
        int[] iArr = new int["\b4)62+%\t-1\"\u001f0,\u001e} \"\u001a\u0001\"\u0016\u0016t\u001d\u000f\u000f\u0018\u0010\u000e".length()];
        Xr xr = new Xr("\b4)62+%\t-1\"\u001f0,\u001e} \"\u001a\u0001\"\u0016\u0016t\u001d\u000f\u000f\u0018\u0010\u000e");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i2 = s + i;
            while (iBj != 0) {
                int i3 = i2 ^ iBj;
                iBj = (i2 & iBj) << 1;
                i2 = i3;
            }
            iArr[i] = abstractC0283bUUU.kj(i2);
            i++;
        }
        if (cordovaPreferences.getBoolean(new String(iArr, 0, i), false)) {
            int iUU2 = ZK.UU();
            short s2 = (short) ((iUU2 | 27827) & ((~iUU2) | (~27827)));
            int[] iArr2 = new int["\u0016\u0018\u001a\u0012eYXW\t\u0015\n\u0017\u0013\f\u0006\u007f\u0001\u0012\u0011\u0002\u0010I\u0011\u0010\u000fE".length()];
            Xr xr2 = new Xr("\u0016\u0018\u001a\u0012eYXW\t\u0015\n\u0017\u0013\f\u0006\u007f\u0001\u0012\u0011\u0002\u0010I\u0011\u0010\u000fE");
            short s3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                short s4 = s2;
                int i4 = s2;
                while (i4 != 0) {
                    int i5 = s4 ^ i4;
                    i4 = (s4 & i4) << 1;
                    s4 = i5 == true ? 1 : 0;
                }
                int i6 = s4 + s3;
                iArr2[s3] = abstractC0283bUUU2.kj((i6 & iBj2) + (i6 | iBj2));
                s3 = (s3 & 1) + (s3 | 1);
            }
            return new String(iArr2, 0, s3);
        }
        CordovaPreferences cordovaPreferences2 = this.prefs;
        int iUU3 = Bf.UU();
        String lowerCase = cordovaPreferences2.getString(C0300eb.QU("G6>:E<", (short) (((~(-30647)) & iUU3) | ((~iUU3) & (-30647)))), SCHEME_HTTPS).toLowerCase();
        CordovaPreferences cordovaPreferences3 = this.prefs;
        int iUU4 = GZ.UU();
        short s5 = (short) (((~21343) & iUU4) | ((~iUU4) & 21343));
        int iUU5 = GZ.UU();
        short s6 = (short) ((iUU5 | 31474) & ((~iUU5) | (~31474)));
        int[] iArr3 = new int["|\u0003\u0006\u0006~p{r".length()];
        Xr xr3 = new Xr("|\u0003\u0006\u0006~p{r");
        int i7 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj3 = abstractC0283bUUU3.bj(iHm3);
            short s7 = s5;
            int i8 = i7;
            while (i8 != 0) {
                int i9 = s7 ^ i8;
                i8 = (s7 & i8) << 1;
                s7 = i9 == true ? 1 : 0;
            }
            while (iBj3 != 0) {
                int i10 = s7 ^ iBj3;
                iBj3 = (s7 & iBj3) << 1;
                s7 = i10 == true ? 1 : 0;
            }
            iArr3[i7] = abstractC0283bUUU3.kj(s7 - s6);
            i7++;
        }
        String string = cordovaPreferences3.getString(new String(iArr3, 0, i7), DEFAULT_HOSTNAME);
        if (!lowerCase.contentEquals(SCHEME_HTTP) && !lowerCase.contentEquals(SCHEME_HTTPS)) {
            String str = TAG;
            short sUU = (short) (C0478xe.UU() ^ (-5570));
            int[] iArr4 = new int["\u000e#!\\.1/7+'))e:+1/81lo".length()];
            Xr xr4 = new Xr("\u000e#!\\.1/7+'))e:+1/81lo");
            int i11 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj4 = abstractC0283bUUU4.bj(iHm4);
                short s8 = sUU;
                int i12 = sUU;
                while (i12 != 0) {
                    int i13 = s8 ^ i12;
                    i12 = (s8 & i12) << 1;
                    s8 = i13 == true ? 1 : 0;
                }
                int i14 = sUU;
                while (i14 != 0) {
                    int i15 = s8 ^ i14;
                    i14 = (s8 & i14) << 1;
                    s8 = i15 == true ? 1 : 0;
                }
                int i16 = i11;
                while (i16 != 0) {
                    int i17 = s8 ^ i16;
                    i16 = (s8 & i16) << 1;
                    s8 = i17 == true ? 1 : 0;
                }
                iArr4[i11] = abstractC0283bUUU4.kj(iBj4 - s8);
                i11 = (i11 & 1) + (i11 | 1);
            }
            StringBuilder sbAppend = new StringBuilder(new String(iArr4, 0, i11)).append(lowerCase).append(C0388nq.GU("[X!*U##'Q'\u0011\u001b\u0017\u0011YJm\u000e\u000e\b\u001b\u0011\u0018\f\u0010\b?\u0013\r<=", (short) (KK.UU() ^ (-10748)), (short) (KK.UU() ^ (-13825)))).append(SCHEME_HTTPS);
            int iUU6 = Bf.UU();
            short s9 = (short) (((~(-24821)) & iUU6) | ((~iUU6) & (-24821)));
            int[] iArr5 = new int["CPCL{\b\u0014\u0012\u000eJz\u001d\"\u0018\u001f\u001f%o".length()];
            Xr xr5 = new Xr("CPCL{\b\u0014\u0012\u000eJz\u001d\"\u0018\u001f\u001f%o");
            int i18 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int i19 = s9 + s9;
                iArr5[i18] = abstractC0283bUUU5.kj(abstractC0283bUUU5.bj(iHm5) - ((i19 & i18) + (i19 | i18)));
                i18++;
            }
            StringBuilder sbAppend2 = sbAppend.append(new String(iArr5, 0, i18)).append(SCHEME_HTTP);
            short sUU2 = (short) (Bf.UU() ^ (-8519));
            int iUU7 = Bf.UU();
            StringBuilder sbAppend3 = sbAppend2.append(XW.jU(".", sUU2, (short) (((~(-2133)) & iUU7) | ((~iUU7) & (-2133))))).append(SCHEME_HTTPS);
            int iUU8 = C0333iU.UU();
            short s10 = (short) (((~24671) & iUU8) | ((~iUU8) & 24671));
            int[] iArr6 = new int["\r".length()];
            Xr xr6 = new Xr("\r");
            short s11 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                iArr6[s11] = abstractC0283bUUU6.kj(abstractC0283bUUU6.bj(iHm6) - (s10 ^ s11));
                int i20 = 1;
                while (i20 != 0) {
                    int i21 = s11 ^ i20;
                    i20 = (s11 & i20) << 1;
                    s11 = i21 == true ? 1 : 0;
                }
            }
            LOG.d(str, sbAppend3.append(new String(iArr6, 0, s11)).toString());
            lowerCase = SCHEME_HTTPS;
        }
        StringBuilder sbAppend4 = new StringBuilder().append(lowerCase);
        short sUU3 = (short) (GZ.UU() ^ 13069);
        short sUU4 = (short) (GZ.UU() ^ 31021);
        int[] iArr7 = new int["tdy".length()];
        Xr xr7 = new Xr("tdy");
        short s12 = 0;
        while (xr7.zm()) {
            int iHm7 = xr7.hm();
            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
            int iBj5 = abstractC0283bUUU7.bj(iHm7);
            int i22 = s12 * sUU4;
            iArr7[s12] = abstractC0283bUUU7.kj(iBj5 - (((~sUU3) & i22) | ((~i22) & sUU3)));
            s12 = (s12 & 1) + (s12 | 1);
        }
        return sbAppend4.append(new String(iArr7, 0, s12)).append(string).append(IOUtils.DIR_SEPARATOR_UNIX).toString();
    }

    private void setStartUrl(String str) {
        int iUU = Bf.UU();
        if (Pattern.compile(C0368kv.BU("\u0017\u0015\u001ch7j\u001cjzpq", (short) (((~(-2346)) & iUU) | ((~iUU) & (-2346))), (short) (Bf.UU() ^ (-21095)))).matcher(str).find()) {
            this.launchUrl = str;
            return;
        }
        String launchUrlPrefix = getLaunchUrlPrefix();
        if (str.charAt(0) == '/') {
            str = str.substring(1);
        }
        this.launchUrl = launchUrlPrefix + str;
    }

    public String getLaunchUrl() {
        if (this.launchUrl == null) {
            String strSubstring = this.contentSrc;
            int iUU = qd.UU();
            short s = (short) ((iUU | (-161)) & ((~iUU) | (~(-161))));
            int[] iArr = new int["3/4~K|,x\u0007zy".length()];
            Xr xr = new Xr("3/4~K|,x\u0007zy");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i2 = s;
                while (i2 != 0) {
                    int i3 = s2 ^ i2;
                    i2 = (s2 & i2) << 1;
                    s2 = i3 == true ? 1 : 0;
                }
                int i4 = (s2 & s) + (s2 | s) + i;
                iArr[i] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
                i = (i & 1) + (i | 1);
            }
            if (Pattern.compile(new String(iArr, 0, i)).matcher(strSubstring).find()) {
                this.launchUrl = strSubstring;
            } else {
                String launchUrlPrefix = getLaunchUrlPrefix();
                if (strSubstring.charAt(0) == '/') {
                    strSubstring = strSubstring.substring(1);
                }
                this.launchUrl = launchUrlPrefix + strSubstring;
            }
        }
        return this.launchUrl;
    }

    public ArrayList<PluginEntry> getPluginEntries() {
        return this.pluginEntries;
    }

    public CordovaPreferences getPreferences() {
        return this.prefs;
    }

    public void handleEndTag(XmlPullParser xmlPullParser) {
        String name = xmlPullParser.getName();
        short sUU = (short) (Xe.UU() ^ (-3461));
        int[] iArr = new int["Q\u001f+_RtU".length()];
        Xr xr = new Xr("Q\u001f+_RtU");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = C0495yd.UU[i % C0495yd.UU.length];
            int i2 = sUU + sUU;
            int i3 = i;
            while (i3 != 0) {
                int i4 = i2 ^ i3;
                i3 = (i2 & i3) << 1;
                i2 = i4;
            }
            int i5 = (s | i2) & ((~s) | (~i2));
            while (iBj != 0) {
                int i6 = i5 ^ iBj;
                iBj = (i5 & iBj) << 1;
                i5 = i6;
            }
            iArr[i] = abstractC0283bUUU.kj(i5);
            i = (i & 1) + (i | 1);
        }
        if (name.equals(new String(iArr, 0, i))) {
            this.pluginEntries.add(new PluginEntry(this.service, this.pluginClass, this.onload));
            this.service = "";
            this.pluginClass = "";
            this.insideFeature = false;
            this.onload = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v65, types: [int] */
    public void handleStartTag(XmlPullParser xmlPullParser) {
        String name = xmlPullParser.getName();
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-5764)) & ((~iUU) | (~(-5764))));
        int iUU2 = Bf.UU();
        boolean zEquals = name.equals(LX.pU("\u0002\u0019=\r_]K", s, (short) (((~(-24555)) & iUU2) | ((~iUU2) & (-24555)))));
        int iUU3 = qd.UU();
        String strUU = C0470xS.UU("\u0002u\u0003{", (short) ((iUU3 | (-26498)) & ((~iUU3) | (~(-26498)))));
        if (zEquals) {
            this.insideFeature = true;
            this.service = xmlPullParser.getAttributeValue(null, strUU);
            return;
        }
        boolean z = this.insideFeature;
        int iUU4 = Bf.UU();
        String strXU = ServiceConnectionC0361kT.XU("C/;E6", (short) ((iUU4 | (-21009)) & ((~iUU4) | (~(-21009)))), (short) (Bf.UU() ^ (-1998)));
        if (z) {
            short sUU = (short) (C0333iU.UU() ^ 18860);
            int iUU5 = C0333iU.UU();
            short s2 = (short) (((~27093) & iUU5) | ((~iUU5) & 27093));
            int[] iArr = new int["2'9'8".length()];
            Xr xr = new Xr("2'9'8");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = i * s2;
                int i3 = ((~sUU) & i2) | ((~i2) & sUU);
                iArr[i] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
                i++;
            }
            if (name.equals(new String(iArr, 0, i))) {
                String attributeValue = xmlPullParser.getAttributeValue(null, strUU);
                this.paramType = attributeValue;
                int iUU6 = qd.UU();
                short s3 = (short) (((~(-19022)) & iUU6) | ((~iUU6) & (-19022)));
                int[] iArr2 = new int["\u0019<y#|B.".length()];
                Xr xr2 = new Xr("\u0019<y#|B.");
                int i4 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    short s4 = C0495yd.UU[i4 % C0495yd.UU.length];
                    int i5 = (s3 & i4) + (s3 | i4);
                    iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - ((s4 | i5) & ((~s4) | (~i5))));
                    i4++;
                }
                if (attributeValue.equals(new String(iArr2, 0, i4))) {
                    this.service = xmlPullParser.getAttributeValue(null, strXU);
                    return;
                }
                String str = this.paramType;
                int iUU7 = KK.UU();
                if (!str.equals(ServiceConnectionC0361kT.gU("\u000bz{\u0003w|y", (short) ((iUU7 | (-23670)) & ((~iUU7) | (~(-23670))))))) {
                    String str2 = this.paramType;
                    short sUU2 = (short) (qd.UU() ^ (-1088));
                    int[] iArr3 = new int["UaVc_XR\u001a\\LMTINK".length()];
                    Xr xr3 = new Xr("UaVc_XR\u001a\\LMTINK");
                    int i6 = 0;
                    while (xr3.zm()) {
                        int iHm3 = xr3.hm();
                        AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                        int iBj3 = abstractC0283bUUU3.bj(iHm3);
                        int i7 = sUU2 + sUU2;
                        int i8 = i6;
                        while (i8 != 0) {
                            int i9 = i7 ^ i8;
                            i8 = (i7 & i8) << 1;
                            i7 = i9;
                        }
                        while (iBj3 != 0) {
                            int i10 = i7 ^ iBj3;
                            iBj3 = (i7 & iBj3) << 1;
                            i7 = i10;
                        }
                        iArr3[i6] = abstractC0283bUUU3.kj(i7);
                        i6 = (i6 & 1) + (i6 | 1);
                    }
                    if (!str2.equals(new String(iArr3, 0, i6))) {
                        String str3 = this.paramType;
                        short sUU3 = (short) (qd.UU() ^ (-1159));
                        int[] iArr4 = new int["\" \u001d\u001f\u0018\u001a".length()];
                        Xr xr4 = new Xr("\" \u001d\u001f\u0018\u001a");
                        int i11 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            int iBj4 = abstractC0283bUUU4.bj(iHm4);
                            int i12 = ((~i11) & sUU3) | ((~sUU3) & i11);
                            iArr4[i11] = abstractC0283bUUU4.kj((i12 & iBj4) + (i12 | iBj4));
                            int i13 = 1;
                            while (i13 != 0) {
                                int i14 = i11 ^ i13;
                                i13 = (i11 & i13) << 1;
                                i11 = i14;
                            }
                        }
                        if (str3.equals(new String(iArr4, 0, i11))) {
                            int iUU8 = Xe.UU();
                            short s5 = (short) ((iUU8 | (-5585)) & ((~iUU8) | (~(-5585))));
                            int iUU9 = Xe.UU();
                            this.onload = C0290cX.uU("_\\^M", s5, (short) ((iUU9 | (-22532)) & ((~iUU9) | (~(-22532))))).equals(xmlPullParser.getAttributeValue(null, strXU));
                            return;
                        }
                        return;
                    }
                }
                this.pluginClass = xmlPullParser.getAttributeValue(null, strXU);
                return;
            }
        }
        short sUU4 = (short) (C0333iU.UU() ^ 10142);
        int[] iArr5 = new int["*-!##1%/%(".length()];
        Xr xr5 = new Xr("*-!##1%/%(");
        int i15 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj5 = abstractC0283bUUU5.bj(iHm5);
            short s6 = sUU4;
            int i16 = sUU4;
            while (i16 != 0) {
                int i17 = s6 ^ i16;
                i16 = (s6 & i16) << 1;
                s6 = i17 == true ? 1 : 0;
            }
            int i18 = s6 + sUU4;
            iArr5[i15] = abstractC0283bUUU5.kj(iBj5 - ((i18 & i15) + (i18 | i15)));
            i15++;
        }
        if (name.equals(new String(iArr5, 0, i15))) {
            this.prefs.set(xmlPullParser.getAttributeValue(null, strUU).toLowerCase(Locale.ENGLISH), xmlPullParser.getAttributeValue(null, strXU));
            return;
        }
        int iUU10 = C0478xe.UU();
        short s7 = (short) ((iUU10 | (-21596)) & ((~iUU10) | (~(-21596))));
        short sUU5 = (short) (C0478xe.UU() ^ (-9093));
        int[] iArr6 = new int["2=;@08=".length()];
        Xr xr6 = new Xr("2=;@08=");
        short s8 = 0;
        while (xr6.zm()) {
            int iHm6 = xr6.hm();
            AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
            int iBj6 = abstractC0283bUUU6.bj(iHm6);
            int i19 = s7 + s8;
            while (iBj6 != 0) {
                int i20 = i19 ^ iBj6;
                iBj6 = (i19 & iBj6) << 1;
                i19 = i20;
            }
            iArr6[s8] = abstractC0283bUUU6.kj((i19 & sUU5) + (i19 | sUU5));
            s8 = (s8 & 1) + (s8 | 1);
        }
        if (name.equals(new String(iArr6, 0, s8))) {
            int iUU11 = C0333iU.UU();
            short s9 = (short) (((~6532) & iUU11) | ((~iUU11) & 6532));
            int[] iArr7 = new int["~~p".length()];
            Xr xr7 = new Xr("~~p");
            int i21 = 0;
            while (xr7.zm()) {
                int iHm7 = xr7.hm();
                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                int iBj7 = abstractC0283bUUU7.bj(iHm7);
                short s10 = s9;
                int i22 = s9;
                while (i22 != 0) {
                    int i23 = s10 ^ i22;
                    i22 = (s10 & i22) << 1;
                    s10 = i23 == true ? 1 : 0;
                }
                iArr7[i21] = abstractC0283bUUU7.kj(iBj7 - ((s10 & i21) + (s10 | i21)));
                i21++;
            }
            String attributeValue2 = xmlPullParser.getAttributeValue(null, new String(iArr7, 0, i21));
            if (attributeValue2 != null) {
                this.contentSrc = attributeValue2;
                return;
            }
            int iUU12 = Xe.UU();
            short s11 = (short) (((~(-26912)) & iUU12) | ((~iUU12) & (-26912)));
            short sUU6 = (short) (Xe.UU() ^ (-21223));
            int[] iArr8 = new int["q5<TC&\rJ#)".length()];
            Xr xr8 = new Xr("q5<TC&\rJ#)");
            int i24 = 0;
            while (xr8.zm()) {
                int iHm8 = xr8.hm();
                AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                int iBj8 = abstractC0283bUUU8.bj(iHm8);
                short s12 = C0495yd.UU[i24 % C0495yd.UU.length];
                int i25 = s11 + s11 + (i24 * sUU6);
                iArr8[i24] = abstractC0283bUUU8.kj((((~i25) & s12) | ((~s12) & i25)) + iBj8);
                i24++;
            }
            this.contentSrc = new String(iArr8, 0, i24);
        }
    }

    public void parse(Context context) {
        Resources resources = context.getResources();
        String name = context.getClass().getPackage().getName();
        int iUU = GZ.UU();
        String strVU = uq.vU("$11*&%", (short) (((~18551) & iUU) | ((~iUU) & 18551)));
        int iUU2 = C0333iU.UU();
        short s = (short) ((iUU2 | 15068) & ((~iUU2) | (~15068)));
        int iUU3 = C0333iU.UU();
        String strQU = LK.qU("C5\u0002", s, (short) (((~1428) & iUU3) | ((~iUU3) & 1428)));
        int identifier = resources.getIdentifier(strVU, strQU, name);
        if (identifier != 0 || (identifier = context.getResources().getIdentifier(strVU, strQU, context.getPackageName())) != 0) {
            ArrayList<PluginEntry> arrayList = this.pluginEntries;
            String strPU = QS.PU("wym3escdhd,`km^hnX$6`_ah<Xaa<W_PQU", (short) (C0478xe.UU() ^ (-19730)));
            int iUU4 = C0478xe.UU();
            short s2 = (short) (((~(-23790)) & iUU4) | ((~iUU4) & (-23790)));
            int[] iArr = new int["\u007f[\u0011\"mBxH\u001fbc\n\u000e%'EV\u0015Eo-m".length()];
            Xr xr = new Xr("\u007f[\u0011\"mBxH\u001fbc\n\u000e%'EV\u0015Eo-m");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = C0495yd.UU[i % C0495yd.UU.length];
                int i2 = (s2 & s2) + (s2 | s2) + i;
                iArr[i] = abstractC0283bUUU.kj(((s3 | i2) & ((~s3) | (~i2))) + iBj);
                i = (i & 1) + (i | 1);
            }
            arrayList.add(new PluginEntry(new String(iArr, 0, i), strPU, true));
            parse(context.getResources().getXml(identifier));
            return;
        }
        String str = TAG;
        int iUU5 = GZ.UU();
        short s4 = (short) (((~30824) & iUU5) | ((~iUU5) & 30824));
        int iUU6 = GZ.UU();
        short s5 = (short) ((iUU6 | 5142) & ((~iUU6) | (~5142)));
        int[] iArr2 = new int["UIX\u0015_UU\u0019N[[TXW\u001fj``\u0015_j\u0018fcnoflf!".length()];
        Xr xr2 = new Xr("UIX\u0015_UU\u0019N[[TXW\u001fj``\u0015_j\u0018fcnoflf!");
        int i3 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj2 = abstractC0283bUUU2.bj(iHm2);
            short s6 = s4;
            int i4 = i3;
            while (i4 != 0) {
                int i5 = s6 ^ i4;
                i4 = (s6 & i4) << 1;
                s6 = i5 == true ? 1 : 0;
            }
            iArr2[i3] = abstractC0283bUUU2.kj((iBj2 - s6) - s5);
            i3++;
        }
        LOG.e(str, new String(iArr2, 0, i3));
    }

    public void parse(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = -1;
        while (next != 1) {
            if (next == 2) {
                handleStartTag(xmlPullParser);
            } else if (next == 3) {
                handleEndTag(xmlPullParser);
            }
            try {
                next = xmlPullParser.next();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (XmlPullParserException e2) {
                e2.printStackTrace();
            }
        }
    }
}
