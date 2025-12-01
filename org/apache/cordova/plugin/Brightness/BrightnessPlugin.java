package org.apache.cordova.plugin.Brightness;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import java.io.PrintStream;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.KK;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BrightnessPlugin extends CordovaPlugin {

    /* renamed from: org.apache.cordova.plugin.Brightness.BrightnessPlugin$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$cordova$plugin$Brightness$BrightnessPlugin$Action;

        static {
            int[] iArr = new int[Action.values().length];
            $SwitchMap$org$apache$cordova$plugin$Brightness$BrightnessPlugin$Action = iArr;
            try {
                iArr[Action.setBrightness.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$cordova$plugin$Brightness$BrightnessPlugin$Action[Action.getBrightness.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$cordova$plugin$Brightness$BrightnessPlugin$Action[Action.setKeepScreenOn.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Action {
        private static final /* synthetic */ Action[] $VALUES;
        public static final Action getBrightness;
        public static final Action setBrightness;
        public static final Action setKeepScreenOn;

        private static /* synthetic */ Action[] $values() {
            return new Action[]{setBrightness, getBrightness, setKeepScreenOn};
        }

        static {
            int iUU = C0333iU.UU();
            setBrightness = new Action(C0317gZ.KU("vguBqgddoh^kj", (short) ((iUU | 9339) & ((~iUU) | (~9339)))), 0);
            int iUU2 = C0333iU.UU();
            short s = (short) ((iUU2 | 32568) & ((~iUU2) | (~32568)));
            int[] iArr = new int["\u0001}\fX\u0010\u0006\u0003\u0003\u0006~t\u0002\t".length()];
            Xr xr = new Xr("\u0001}\fX\u0010\u0006\u0003\u0003\u0006~t\u0002\t");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(((s | i) & ((~s) | (~i))) + abstractC0283bUUU.bj(iHm));
                i++;
            }
            getBrightness = new Action(new String(iArr, 0, i), 1);
            int iUU3 = KK.UU();
            short s2 = (short) (((~(-17111)) & iUU3) | ((~iUU3) & (-17111)));
            int iUU4 = KK.UU();
            short s3 = (short) ((iUU4 | (-520)) & ((~iUU4) | (~(-520))));
            int[] iArr2 = new int["D5C\u001921;\u001d,:,+3\u00131".length()];
            Xr xr2 = new Xr("D5C\u001921;\u001d,:,+3\u00131");
            int i2 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                int i3 = s2 + i2;
                while (iBj != 0) {
                    int i4 = i3 ^ iBj;
                    iBj = (i3 & iBj) << 1;
                    i3 = i4;
                }
                iArr2[i2] = abstractC0283bUUU2.kj(i3 - s3);
                i2++;
            }
            setKeepScreenOn = new Action(new String(iArr2, 0, i2), 2);
            $VALUES = $values();
        }

        private Action(String str, int i) {
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }
    }

    public class KeepOnTask implements Runnable {
        public boolean state;
        public Window win;

        private KeepOnTask() {
            this.win = null;
            this.state = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.state) {
                this.win.addFlags(128);
            } else {
                this.win.clearFlags(128);
            }
        }

        public void setParams(Window window, boolean z) {
            this.win = window;
            this.state = z;
        }
    }

    public class SetTask implements Runnable {
        public WindowManager.LayoutParams lp;
        public Activity target;

        private SetTask() {
            this.target = null;
            this.lp = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.target.getWindow().setAttributes(this.lp);
        }

        public void setParams(Activity activity, WindowManager.LayoutParams layoutParams) {
            this.target = activity;
            this.lp = layoutParams;
        }
    }

    private boolean getBrightness(JSONArray jSONArray, CallbackContext callbackContext) {
        try {
            callbackContext.success(Double.valueOf(this.f221cordova.getActivity().getWindow().getAttributes().screenBrightness).toString());
            PrintStream printStream = System.out;
            int iUU = qd.UU();
            printStream.println(C0470xS.UU("\u000512f?.8?k37=5~", (short) ((iUU | (-19183)) & ((~iUU) | (~(-19183))))));
            return true;
        } catch (NullPointerException e) {
            PrintStream printStream2 = System.out;
            int iUU2 = qd.UU();
            short s = (short) ((iUU2 | (-25356)) & ((~iUU2) | (~(-25356))));
            int iUU3 = qd.UU();
            printStream2.println(ServiceConnectionC0361kT.XU("Bjbc\u0018iidjqcq fzfiuzpww", s, (short) ((iUU3 | (-22061)) & ((~iUU3) | (~(-22061))))));
            System.out.println(e.getMessage());
            callbackContext.error(e.getMessage());
            return false;
        }
    }

    private boolean setBrightness(JSONArray jSONArray, CallbackContext callbackContext) {
        try {
            AppCompatActivity activity = this.f221cordova.getActivity();
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.screenBrightness = (float) Double.parseDouble(jSONArray.getString(0));
            SetTask setTask = new SetTask();
            setTask.target = activity;
            setTask.lp = attributes;
            activity.runOnUiThread(setTask);
            int iUU = C0478xe.UU();
            short s = (short) ((iUU | (-27757)) & ((~iUU) | (~(-27757))));
            int iUU2 = C0478xe.UU();
            callbackContext.success(TL.JU("\u000f\u000f", s, (short) ((iUU2 | (-27459)) & ((~iUU2) | (~(-27459))))));
            PrintStream printStream = System.out;
            int iUU3 = GZ.UU();
            short s2 = (short) (((~26921) & iUU3) | ((~iUU3) & 26921));
            int[] iArr = new int["jgsH\u000f \u000f\u0013cWZ\u0004,h".length()];
            Xr xr = new Xr("jgsH\u000f \u000f\u0013cWZ\u0004,h");
            short s3 = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s4 = C0495yd.UU[s3 % C0495yd.UU.length];
                int i = (s2 & s3) + (s2 | s3);
                iArr[s3] = abstractC0283bUUU.kj(iBj - ((s4 | i) & ((~s4) | (~i))));
                int i2 = 1;
                while (i2 != 0) {
                    int i3 = s3 ^ i2;
                    i2 = (s3 & i2) << 1;
                    s3 = i3 == true ? 1 : 0;
                }
            }
            printStream.println(new String(iArr, 0, s3));
            return true;
        } catch (NullPointerException e) {
            PrintStream printStream2 = System.out;
            int iUU4 = ZK.UU();
            printStream2.println(C0317gZ.KU("\u00128.-_/-&*/\u001f+W\u001c.\u0018\u0019#&\u001a\u001f\u001d", (short) (((~13774) & iUU4) | ((~iUU4) & 13774))));
            System.out.println(e.getMessage());
            callbackContext.error(e.getMessage());
            return false;
        } catch (JSONException e2) {
            PrintStream printStream3 = System.out;
            int iUU5 = Xe.UU();
            printStream3.println(ServiceConnectionC0361kT.gU("9A<:0bLMWZNSQ\u0002FXBCMPDIG", (short) (((~(-32424)) & iUU5) | ((~iUU5) & (-32424)))));
            System.out.println(e2.getMessage());
            callbackContext.error(e2.getMessage());
            return false;
        }
    }

    private boolean setKeepScreenOn(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        try {
            boolean z = jSONArray.getBoolean(0);
            AppCompatActivity activity = this.f221cordova.getActivity();
            KeepOnTask keepOnTask = new KeepOnTask();
            keepOnTask.win = activity.getWindow();
            keepOnTask.state = z;
            activity.runOnUiThread(keepOnTask);
            int iUU = C0478xe.UU();
            callbackContext.success(C0300eb.QU("C@", (short) (((~(-23360)) & iUU) | ((~iUU) & (-23360)))));
            PrintStream printStream = System.out;
            int iUU2 = Bf.UU();
            short s = (short) (((~(-1696)) & iUU2) | ((~iUU2) & (-1696)));
            short sUU = (short) (Bf.UU() ^ (-25809));
            int[] iArr = new int["/YX\u000baNV[\u0006KMQG\u000f".length()];
            Xr xr = new Xr("/YX\u000baNV[\u0006KMQG\u000f");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s2 = s;
                int i2 = i;
                while (i2 != 0) {
                    int i3 = s2 ^ i2;
                    i2 = (s2 & i2) << 1;
                    s2 = i3 == true ? 1 : 0;
                }
                iArr[i] = abstractC0283bUUU.kj(((s2 & iBj) + (s2 | iBj)) - sUU);
                i = (i & 1) + (i | 1);
            }
            printStream.println(new String(iArr, 0, i));
            return true;
        } catch (NullPointerException e) {
            System.out.println(C0388nq.GU("y \u0016\u0015G\u0017\u0015\u000e\u0012\u0017\u0007\u0013?\u0004\u0016\u007f\u0001\u000b\u000e\u0002\u0007\u0005", (short) (GZ.UU() ^ 9986), (short) (GZ.UU() ^ 6073)));
            System.out.println(e.getMessage());
            callbackContext.error(e.getMessage());
            return false;
        } catch (JSONException e2) {
            System.out.println(C0470xS.kU("`jgg_\u0014\u007f\u0003\u000f\u0014\n\u0011\u0011", (short) (ZK.UU() ^ 14486)));
            System.out.println(e2.getMessage());
            callbackContext.error(e2.getMessage());
            return false;
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        PrintStream printStream = System.out;
        short sUU = (short) (KK.UU() ^ (-1925));
        int[] iArr = new int["\u0002~\t{~\u00057\u0001z\u000e;~\u0003\u0004\u000e@\u0015\u0017\u0005\u0017\u001a\f\f".length()];
        Xr xr = new Xr("\u0002~\t{~\u00057\u0001z\u000e;~\u0003\u0004\u000e@\u0015\u0017\u0005\u0017\u001a\f\f");
        int i = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s = sUU;
            int i2 = sUU;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
            int i4 = i;
            while (i4 != 0) {
                int i5 = s ^ i4;
                i4 = (s & i4) << 1;
                s = i5 == true ? 1 : 0;
            }
            iArr[i] = abstractC0283bUUU.kj(iBj - s);
            i++;
        }
        printStream.println(new String(iArr, 0, i));
        int i6 = AnonymousClass1.$SwitchMap$org$apache$cordova$plugin$Brightness$BrightnessPlugin$Action[Action.valueOf(str).ordinal()];
        if (i6 == 1) {
            setBrightness(jSONArray, callbackContext);
            return true;
        }
        if (i6 == 2) {
            getBrightness(jSONArray, callbackContext);
            return true;
        }
        if (i6 != 3) {
            return false;
        }
        setKeepScreenOn(jSONArray, callbackContext);
        return true;
    }
}
