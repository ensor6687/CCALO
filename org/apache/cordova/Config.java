package org.apache.cordova;

import android.app.Activity;
import java.util.List;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0333iU;
import qe.C0495yd;
import qe.Xr;
import qe.ZK;
import qe.qd;

@Deprecated
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class Config {
    private static final String TAG;
    public static ConfigXmlParser parser = null;

    static {
        int iUU = qd.UU() ^ (1794784778 ^ 1319957952);
        int i = 1022473787 ^ 73761794;
        int i2 = ((~949232590) & i) | ((~i) & 949232590);
        int iUU2 = ZK.UU();
        short s = (short) ((iUU2 | iUU) & ((~iUU2) | (~iUU)));
        int iUU3 = ZK.UU();
        short s2 = (short) ((iUU3 | i2) & ((~iUU3) | (~i2)));
        int[] iArr = new int["\u000b88154".length()];
        Xr xr = new Xr("\u000b88154");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm) - ((s & s3) + (s | s3));
            iArr[s3] = abstractC0283bUUU.kj((iBj & s2) + (iBj | s2));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
        }
        TAG = new String(iArr, 0, s3);
    }

    private Config() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    public static String getErrorUrl() {
        CordovaPreferences preferences = parser.getPreferences();
        short sUU = (short) (C0333iU.UU() ^ 28217);
        int iUU = C0333iU.UU();
        short s = (short) ((iUU | 1122) & ((~iUU) | (~1122)));
        int[] iArr = new int["[A+fS-\u0013N".length()];
        Xr xr = new Xr("[A+fS-\u0013N");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(((s2 * s) ^ sUU) + abstractC0283bUUU.bj(iHm));
            s2 = (s2 & 1) + (s2 | 1);
        }
        return preferences.getString(new String(iArr, 0, s2), null);
    }

    public static List<PluginEntry> getPluginEntries() {
        return parser.getPluginEntries();
    }

    public static CordovaPreferences getPreferences() {
        return parser.getPreferences();
    }

    public static String getStartUrl() {
        ConfigXmlParser configXmlParser = parser;
        if (configXmlParser != null) {
            return configXmlParser.getLaunchUrl();
        }
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-28529)) & ((~iUU) | (~(-28529))));
        int[] iArr = new int["<\u0010#A$<&\fo.(R\u0005n 6{u;rCG46G1\u000b[Y\nG\u001aB68r".length()];
        Xr xr = new Xr("<\u0010#A$<&\fo.(R\u0005n 6{u;rCG46G1\u000b[Y\nG\u001aB68r");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i = (s & s2) + (s | s2);
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i) & ((~s3) | (~i))));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        return new String(iArr, 0, s2);
    }

    public static void init() {
        if (parser == null) {
            parser = new ConfigXmlParser();
        }
    }

    public static void init(Activity activity) {
        ConfigXmlParser configXmlParser = new ConfigXmlParser();
        parser = configXmlParser;
        configXmlParser.parse(activity);
        parser.getPreferences().setPreferencesBundle(activity.getIntent().getExtras());
    }

    public static boolean isInitialized() {
        return parser != null;
    }
}
