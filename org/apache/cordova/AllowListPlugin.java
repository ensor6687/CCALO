package org.apache.cordova;

import android.content.Context;
import org.xmlpull.v1.XmlPullParser;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0368kv;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.LX;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class AllowListPlugin extends CordovaPlugin {
    protected static final String LOG_TAG;
    public static final String PLUGIN_NAME;
    public AllowList allowedIntents;
    private AllowList allowedNavigations;
    private AllowList allowedRequests;

    public class CustomConfigXmlParser extends ConfigXmlParser {
        private CordovaPreferences prefs;

        private CustomConfigXmlParser() {
            this.prefs = new CordovaPreferences();
        }

        @Override // org.apache.cordova.ConfigXmlParser
        public void handleEndTag(XmlPullParser xmlPullParser) {
        }

        @Override // org.apache.cordova.ConfigXmlParser
        public void handleStartTag(XmlPullParser xmlPullParser) {
            String attributeValue;
            String name = xmlPullParser.getName();
            short sUU = (short) (C0333iU.UU() ^ 20048);
            int iUU = C0333iU.UU();
            short s = (short) (((~6710) & iUU) | ((~iUU) & 6710));
            int[] iArr = new int["\u0015\u007f;\u000bZ)o".length()];
            Xr xr = new Xr("\u0015\u007f;\u000bZ)o");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                int i2 = i * s;
                iArr[i] = abstractC0283bUUU.kj(iBj - ((i2 | sUU) & ((~i2) | (~sUU))));
                i++;
            }
            boolean zEquals = name.equals(new String(iArr, 0, i));
            boolean z = false;
            if (zEquals) {
                int iUU2 = Bf.UU();
                short s2 = (short) ((iUU2 | (-19893)) & ((~iUU2) | (~(-19893))));
                int iUU3 = Bf.UU();
                AllowListPlugin.this.allowedNavigations.addAllowListEntry(xmlPullParser.getAttributeValue(null, C0368kv.BU("ddV", s2, (short) (((~(-636)) & iUU3) | ((~iUU3) & (-636))))), false);
                CordovaPreferences cordovaPreferences = this.prefs;
                int iUU4 = KK.UU();
                short s3 = (short) (((~(-7783)) & iUU4) | ((~iUU4) & (-7783)));
                int[] iArr2 = new int["S\u007ft\u0002}vpTx|mj{wiIkmeLmaa@hZZc[Y".length()];
                Xr xr2 = new Xr("S\u007ft\u0002}vpTx|mj{wiIkmeLmaa@hZZc[Y");
                int i3 = 0;
                while (xr2.zm()) {
                    int iHm2 = xr2.hm();
                    AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                    int iBj2 = abstractC0283bUUU2.bj(iHm2);
                    int i4 = (s3 & s3) + (s3 | s3) + s3 + i3;
                    while (iBj2 != 0) {
                        int i5 = i4 ^ iBj2;
                        iBj2 = (i4 & iBj2) << 1;
                        i4 = i5;
                    }
                    iArr2[i3] = abstractC0283bUUU2.kj(i4);
                    i3++;
                }
                if (cordovaPreferences.getBoolean(new String(iArr2, 0, i3), false)) {
                    return;
                }
                AllowList allowList = AllowListPlugin.this.allowedNavigations;
                short sUU2 = (short) (C0333iU.UU() ^ 8680);
                int[] iArr3 = new int["\b:*\b\u0014(CT".length()];
                Xr xr3 = new Xr("\b:*\b\u0014(CT");
                int i6 = 0;
                while (xr3.zm()) {
                    int iHm3 = xr3.hm();
                    AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                    int iBj3 = abstractC0283bUUU3.bj(iHm3);
                    short s4 = C0495yd.UU[i6 % C0495yd.UU.length];
                    int i7 = sUU2 + sUU2;
                    int i8 = (i7 & i6) + (i7 | i6);
                    int i9 = (s4 | i8) & ((~s4) | (~i8));
                    while (iBj3 != 0) {
                        int i10 = i9 ^ iBj3;
                        iBj3 = (i9 & iBj3) << 1;
                        i9 = i10;
                    }
                    iArr3[i6] = abstractC0283bUUU3.kj(i9);
                    int i11 = 1;
                    while (i11 != 0) {
                        int i12 = i6 ^ i11;
                        i11 = (i6 & i11) << 1;
                        i6 = i12;
                    }
                }
                StringBuilder sb = new StringBuilder(new String(iArr3, 0, i6));
                CordovaPreferences cordovaPreferences2 = this.prefs;
                int iUU5 = qd.UU();
                short s5 = (short) (((~(-15127)) & iUU5) | ((~iUU5) & (-15127)));
                int iUU6 = qd.UU();
                String strPU = LX.pU("3x=l2Mer", s5, (short) (((~(-13543)) & iUU6) | ((~iUU6) & (-13543))));
                int iUU7 = Bf.UU();
                allowList.addAllowListEntry(sb.append(cordovaPreferences2.getString(strPU, C0470xS.UU("\u007f\u0004xw\u0004\u0001\t\u000e\u0010", (short) ((iUU7 | (-26696)) & ((~iUU7) | (~(-26696))))))).toString(), false);
                return;
            }
            int iUU8 = ZK.UU();
            short s6 = (short) ((iUU8 | 26055) & ((~iUU8) | (~26055)));
            short sUU3 = (short) (ZK.UU() ^ 4849);
            int[] iArr4 = new int["\u0017#$(1g*\u001e4('\"6,33".length()];
            Xr xr4 = new Xr("\u0017#$(1g*\u001e4('\"6,33");
            int i13 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                iArr4[i13] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - ((s6 & i13) + (s6 | i13))) + sUU3);
                i13++;
            }
            boolean zEquals2 = name.equals(new String(iArr4, 0, i13));
            int iUU9 = C0333iU.UU();
            short s7 = (short) (((~4180) & iUU9) | ((~iUU9) & 4180));
            short sUU4 = (short) (C0333iU.UU() ^ 9006);
            int[] iArr5 = new int["`\u0013\u001c>XFCH|\b*".length()];
            Xr xr5 = new Xr("`\u0013\u001c>XFCH|\b*");
            int i14 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                int i15 = i14 * sUU4;
                iArr5[i14] = abstractC0283bUUU5.kj((((~s7) & i15) | ((~i15) & s7)) + iBj4);
                i14++;
            }
            String str = new String(iArr5, 0, i14);
            int iUU10 = Bf.UU();
            short s8 = (short) ((iUU10 | (-1308)) & ((~iUU10) | (~(-1308))));
            int[] iArr6 = new int["T4\u0004^\u000fFhiC\u0005".length()];
            Xr xr6 = new Xr("T4\u0004^\u000fFhiC\u0005");
            int i16 = 0;
            while (xr6.zm()) {
                int iHm6 = xr6.hm();
                AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                int iBj5 = abstractC0283bUUU6.bj(iHm6);
                short s9 = C0495yd.UU[i16 % C0495yd.UU.length];
                short s10 = s8;
                int i17 = i16;
                while (i17 != 0) {
                    int i18 = s10 ^ i17;
                    i17 = (s10 & i17) << 1;
                    s10 = i18 == true ? 1 : 0;
                }
                iArr6[i16] = abstractC0283bUUU6.kj(iBj5 - (((~s10) & s9) | ((~s9) & s10)));
                i16 = (i16 & 1) + (i16 | 1);
            }
            String str2 = new String(iArr6, 0, i16);
            int iUU11 = Xe.UU();
            short s11 = (short) ((iUU11 | (-2686)) & ((~iUU11) | (~(-2686))));
            int[] iArr7 = new int["\u0007".length()];
            Xr xr7 = new Xr("\u0007");
            short s12 = 0;
            while (xr7.zm()) {
                int iHm7 = xr7.hm();
                AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                int iBj6 = abstractC0283bUUU7.bj(iHm7);
                int i19 = (s11 & s12) + (s11 | s12);
                while (iBj6 != 0) {
                    int i20 = i19 ^ iBj6;
                    iBj6 = (i19 & iBj6) << 1;
                    i19 = i20;
                }
                iArr7[s12] = abstractC0283bUUU7.kj(i19);
                int i21 = 1;
                while (i21 != 0) {
                    int i22 = s12 ^ i21;
                    i21 = (s12 & i21) << 1;
                    s12 = i22 == true ? 1 : 0;
                }
            }
            String str3 = new String(iArr7, 0, s12);
            int iUU12 = ZK.UU();
            String strKU = C0317gZ.KU("w\u0001rr", (short) ((iUU12 | 15038) & ((~iUU12) | (~15038))));
            if (zEquals2) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, strKU);
                if (!str3.equals(attributeValue2)) {
                    AllowListPlugin.this.allowedNavigations.addAllowListEntry(attributeValue2, false);
                    return;
                }
                AllowListPlugin.this.allowedNavigations.addAllowListEntry(str2, false);
                AllowListPlugin.this.allowedNavigations.addAllowListEntry(str, false);
                AllowListPlugin.this.allowedNavigations.addAllowListEntry(C0300eb.QU("31E3\u0005u", (short) (C0333iU.UU() ^ 2399)), false);
                return;
            }
            short sUU5 = (short) (KK.UU() ^ (-7894));
            short sUU6 = (short) (KK.UU() ^ (-27126));
            int[] iArr8 = new int["cmlnu*ein^fk".length()];
            Xr xr8 = new Xr("cmlnu*ein^fk");
            int i23 = 0;
            while (xr8.zm()) {
                int iHm8 = xr8.hm();
                AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                int iBj7 = abstractC0283bUUU8.bj(iHm8);
                short s13 = sUU5;
                int i24 = i23;
                while (i24 != 0) {
                    int i25 = s13 ^ i24;
                    i24 = (s13 & i24) << 1;
                    s13 = i25 == true ? 1 : 0;
                }
                iArr8[i23] = abstractC0283bUUU8.kj(((s13 & iBj7) + (s13 | iBj7)) - sUU6);
                int i26 = 1;
                while (i26 != 0) {
                    int i27 = i23 ^ i26;
                    i26 = (i23 & i26) << 1;
                    i23 = i27;
                }
            }
            if (name.equals(new String(iArr8, 0, i23))) {
                AllowListPlugin.this.allowedIntents.addAllowListEntry(xmlPullParser.getAttributeValue(null, strKU), false);
                return;
            }
            short sUU7 = (short) (KK.UU() ^ (-21420));
            int[] iArr9 = new int["knor\u0002\u0003".length()];
            Xr xr9 = new Xr("knor\u0002\u0003");
            int i28 = 0;
            while (xr9.zm()) {
                int iHm9 = xr9.hm();
                AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                int iBj8 = abstractC0283bUUU9.bj(iHm9);
                short s14 = sUU7;
                int i29 = sUU7;
                while (i29 != 0) {
                    int i30 = s14 ^ i29;
                    i29 = (s14 & i29) << 1;
                    s14 = i30 == true ? 1 : 0;
                }
                int i31 = (s14 & sUU7) + (s14 | sUU7);
                iArr9[i28] = abstractC0283bUUU9.kj(iBj8 - ((i31 & i28) + (i31 | i28)));
                i28 = (i28 & 1) + (i28 | 1);
            }
            if (!name.equals(new String(iArr9, 0, i28)) || (attributeValue = xmlPullParser.getAttributeValue(null, C0388nq.GU("eg]Z[_", (short) (C0478xe.UU() ^ (-25438)), (short) (C0478xe.UU() ^ (-10880))))) == null) {
                return;
            }
            if (str3.equals(attributeValue)) {
                AllowListPlugin.this.allowedRequests.addAllowListEntry(str2, false);
                AllowListPlugin.this.allowedRequests.addAllowListEntry(str, false);
                return;
            }
            short sUU8 = (short) (KK.UU() ^ (-25789));
            int[] iArr10 = new int["03!$0/$-39".length()];
            Xr xr10 = new Xr("03!$0/$-39");
            int i32 = 0;
            while (xr10.zm()) {
                int iHm10 = xr10.hm();
                AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                int iBj9 = abstractC0283bUUU10.bj(iHm10);
                int i33 = (sUU8 & sUU8) + (sUU8 | sUU8);
                int i34 = i32;
                while (i34 != 0) {
                    int i35 = i33 ^ i34;
                    i34 = (i33 & i34) << 1;
                    i33 = i35;
                }
                iArr10[i32] = abstractC0283bUUU10.kj(iBj9 - i33);
                i32 = (i32 & 1) + (i32 | 1);
            }
            String attributeValue3 = xmlPullParser.getAttributeValue(null, new String(iArr10, 0, i32));
            AllowList allowList2 = AllowListPlugin.this.allowedRequests;
            if (attributeValue3 != null) {
                int iUU13 = qd.UU();
                short s15 = (short) ((iUU13 | (-21217)) & ((~iUU13) | (~(-21217))));
                short sUU9 = (short) (qd.UU() ^ (-1655));
                int[] iArr11 = new int["abD\b".length()];
                Xr xr11 = new Xr("abD\b");
                short s16 = 0;
                while (xr11.zm()) {
                    int iHm11 = xr11.hm();
                    AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                    int iBj10 = abstractC0283bUUU11.bj(iHm11);
                    int i36 = C0495yd.UU[s16 % C0495yd.UU.length] ^ ((s15 + s15) + (s16 * sUU9));
                    while (iBj10 != 0) {
                        int i37 = i36 ^ iBj10;
                        iBj10 = (i36 & iBj10) << 1;
                        i36 = i37;
                    }
                    iArr11[s16] = abstractC0283bUUU11.kj(i36);
                    int i38 = 1;
                    while (i38 != 0) {
                        int i39 = s16 ^ i38;
                        i38 = (s16 & i38) << 1;
                        s16 = i39 == true ? 1 : 0;
                    }
                }
                if (attributeValue3.compareToIgnoreCase(new String(iArr11, 0, s16)) == 0) {
                    z = true;
                }
            }
            allowList2.addAllowListEntry(attributeValue, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [int] */
    static {
        int iUU = KK.UU();
        int i = ((~(-377006292)) & iUU) | ((~iUU) & (-377006292));
        int iUU2 = C0478xe.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int[] iArr = new int["m\u0019\u001b\f\u001e$\u000el\u001f\u001e '\u0003\u001f((\u000b&.\u001f(,".length()];
        Xr xr = new Xr("m\u0019\u001b\f\u001e$\u000el\u001f\u001e '\u0003\u001f((\u000b&.\u001f(,");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s ^ s2));
            s2 = (s2 & 1) + (s2 | 1);
        }
        PLUGIN_NAME = new String(iArr, 0, s2);
        int i2 = (1041909415 | (-1041894223)) & ((~1041909415) | (~(-1041894223)));
        int iUU3 = Bf.UU();
        int i3 = (948118420 | (-2117051333)) & ((~948118420) | (~(-2117051333)));
        int i4 = (iUU3 | i3) & ((~iUU3) | (~i3));
        int iUU4 = qd.UU();
        short s3 = (short) (((~i2) & iUU4) | ((~iUU4) & i2));
        int iUU5 = qd.UU();
        short s4 = (short) (((~i4) & iUU5) | ((~iUU5) & i4));
        int[] iArr2 = new int["\f\u0015w)$\u000b\u0016]p0\u001b3@=?o3'`B4h".length()];
        Xr xr2 = new Xr("\f\u0015w)$\u000b\u0016]p0\u001b3@=?o3'`B4h");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i5 = s5 * s4;
            iArr2[s5] = abstractC0283bUUU2.kj(iBj - (((~s3) & i5) | ((~i5) & s3)));
            int i6 = 1;
            while (i6 != 0) {
                int i7 = s5 ^ i6;
                i6 = (s5 & i6) << 1;
                s5 = i7 == true ? 1 : 0;
            }
        }
        LOG_TAG = new String(iArr2, 0, s5);
    }

    public AllowListPlugin() {
    }

    public AllowListPlugin(Context context) {
        this(new AllowList(), new AllowList(), null);
        new CustomConfigXmlParser().parse(context);
    }

    public AllowListPlugin(AllowList allowList, AllowList allowList2, AllowList allowList3) {
        if (allowList3 == null) {
            allowList3 = new AllowList();
            int iUU = GZ.UU();
            short s = (short) (((~5844) & iUU) | ((~iUU) & 5844));
            int iUU2 = GZ.UU();
            allowList3.addAllowListEntry(C0368kv.BU("JNRL\"\u0018\u0019\u001a\u0016", s, (short) (((~28766) & iUU2) | ((~iUU2) & 28766))), false);
            int iUU3 = Xe.UU();
            short s2 = (short) (((~(-27995)) & iUU3) | ((~iUU3) & (-27995)));
            int[] iArr = new int[">:L8\u0010~".length()];
            Xr xr = new Xr(">:L8\u0010~");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s3 = s2;
                int i2 = s2;
                while (i2 != 0) {
                    int i3 = s3 ^ i2;
                    i2 = (s3 & i2) << 1;
                    s3 = i3 == true ? 1 : 0;
                }
                int i4 = s3 + s2;
                int i5 = i;
                while (i5 != 0) {
                    int i6 = i4 ^ i5;
                    i5 = (i4 & i5) << 1;
                    i4 = i6;
                }
                iArr[i] = abstractC0283bUUU.kj((i4 & iBj) + (i4 | iBj));
                i = (i & 1) + (i | 1);
            }
            allowList3.addAllowListEntry(new String(iArr, 0, i), false);
        }
        this.allowedNavigations = allowList;
        this.allowedIntents = allowList2;
        this.allowedRequests = allowList3;
    }

    public AllowListPlugin(XmlPullParser xmlPullParser) {
        this(new AllowList(), new AllowList(), null);
        new CustomConfigXmlParser().parse(xmlPullParser);
    }

    public AllowList getAllowedIntents() {
        return this.allowedIntents;
    }

    public AllowList getAllowedNavigations() {
        return this.allowedNavigations;
    }

    public AllowList getAllowedRequests() {
        return this.allowedRequests;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void pluginInitialize() {
        if (this.allowedNavigations == null) {
            this.allowedNavigations = new AllowList();
            this.allowedIntents = new AllowList();
            this.allowedRequests = new AllowList();
            new CustomConfigXmlParser().parse(this.webView.getContext());
        }
    }

    public void setAllowedIntents(AllowList allowList) {
        this.allowedIntents = allowList;
    }

    public void setAllowedNavigations(AllowList allowList) {
        this.allowedNavigations = allowList;
    }

    public void setAllowedRequests(AllowList allowList) {
        this.allowedRequests = allowList;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public Boolean shouldAllowNavigation(String str) {
        return this.allowedNavigations.isUrlAllowListed(str) ? true : null;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public Boolean shouldAllowRequest(String str) {
        return (shouldAllowNavigation(str).booleanValue() || this.allowedRequests.isUrlAllowListed(str)) ? true : null;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public Boolean shouldOpenExternalUrl(String str) {
        return this.allowedIntents.isUrlAllowListed(str) ? true : null;
    }
}
