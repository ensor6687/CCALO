package qe;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.speech.SpeechRecognizer;
import com.pbakondy.SpeechRecognition;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class qa implements Runnable {
    public final /* synthetic */ SpeechRecognition UU;

    public qa(SpeechRecognition speechRecognition) {
        this.UU = speechRecognition;
    }

    private Object drz(int i, Object... objArr) {
        String string;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                if (Build.VERSION.SDK_INT >= 33) {
                    Activity activityM366$$Nest$fgetactivity = SpeechRecognition.m366$$Nest$fgetactivity(this.UU);
                    PackageManager packageManager = activityM366$$Nest$fgetactivity.getPackageManager();
                    int iUU = qd.UU();
                    short s = (short) ((iUU | (-31760)) & ((~iUU) | (~(-31760))));
                    int[] iArr = new int["(6-<:51{B@676<\u0003(<;HAIEQGNN4GUZNIL".length()];
                    Xr xr = new Xr("(6-<:51{B@676<\u0003(<;HAIEQGNN4GUZNIL");
                    int i2 = 0;
                    while (xr.zm()) {
                        int iHm = xr.hm();
                        AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                        int iBj = abstractC0283bUUU.bj(iHm);
                        short s2 = s;
                        int i3 = i2;
                        while (i3 != 0) {
                            int i4 = s2 ^ i3;
                            i3 = (s2 & i3) << 1;
                            s2 = i4 == true ? 1 : 0;
                        }
                        iArr[i2] = abstractC0283bUUU.kj(iBj - s2);
                        int i5 = 1;
                        while (i5 != 0) {
                            int i6 = i2 ^ i5;
                            i5 = (i2 & i5) << 1;
                            i2 = i6;
                        }
                    }
                    String str = new String(iArr, 0, i2);
                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(new Intent(str), PackageManager.ResolveInfoFlags.of(0L));
                    PrintStream printStream = System.out;
                    int iUU2 = Bf.UU();
                    short s3 = (short) ((iUU2 | (-31393)) & ((~iUU2) | (~(-31393))));
                    int iUU3 = Bf.UU();
                    short s4 = (short) ((iUU3 | (-12284)) & ((~iUU3) | (~(-12284))));
                    int[] iArr2 = new int["cVdi]X[j&lcua\u001d;\u001f".length()];
                    Xr xr2 = new Xr("cVdi]X[j&lcua\u001d;\u001f");
                    int i7 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2) - (s3 + i7);
                        iArr2[i7] = abstractC0283bUUU2.kj((iBj2 & s4) + (iBj2 | s4));
                        i7++;
                    }
                    printStream.println(new String(iArr2, 0, i7) + listQueryIntentServices.size());
                    Iterator<ResolveInfo> it2 = listQueryIntentServices.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            ResolveInfo next = it2.next();
                            String str2 = next.serviceInfo.packageName;
                            String str3 = next.serviceInfo.name;
                            StringBuilder sbAppend = new StringBuilder().append(str2);
                            int iUU4 = ZK.UU();
                            short s5 = (short) ((iUU4 | 12591) & ((~iUU4) | (~12591)));
                            int iUU5 = ZK.UU();
                            short s6 = (short) (((~24333) & iUU5) | ((~iUU5) & 24333));
                            int[] iArr3 = new int["x".length()];
                            Xr xr3 = new Xr("x");
                            int i8 = 0;
                            while (xr3.zm()) {
                                int iHm3 = xr3.hm();
                                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                int iBj3 = abstractC0283bUUU3.bj(iHm3);
                                int i9 = i8 * s6;
                                int i10 = ((~s5) & i9) | ((~i9) & s5);
                                iArr3[i8] = abstractC0283bUUU3.kj((i10 & iBj3) + (i10 | iBj3));
                                i8++;
                            }
                            string = sbAppend.append(new String(iArr3, 0, i8)).append(str3).toString();
                            ServiceConnectionC0361kT serviceConnectionC0361kT = new ServiceConnectionC0361kT();
                            Intent intent = new Intent(str);
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(string);
                            if (componentNameUnflattenFromString != null) {
                                intent.setComponent(componentNameUnflattenFromString);
                                try {
                                    if (activityM366$$Nest$fgetactivity.bindService(intent, serviceConnectionC0361kT, 1)) {
                                        activityM366$$Nest$fgetactivity.unbindService(serviceConnectionC0361kT);
                                    } else {
                                        continue;
                                    }
                                } catch (SecurityException e) {
                                    C0520zr.VU("4\u0001qO;\u001c @\fy\u001b8c|a\u0002;", (short) (ZK.UU() ^ 31899));
                                    e.getLocalizedMessage();
                                }
                            }
                        } else {
                            string = null;
                        }
                    }
                    String str4 = ServiceConnectionC0361kT.gU("*\u001c\u0019$\u001b!\u001b%\u0019\u001e\u001c\u007f\u0011\u001d \u0012\u000b\fs\u0006\u0011\bA]?", (short) (qd.UU() ^ (-32524))) + string;
                    int iUU6 = Xe.UU();
                    C0317gZ.KU("D`TSPT=OLWNTNXLQO", (short) ((iUU6 | (-6578)) & ((~iUU6) | (~(-6578)))));
                    if (string != null) {
                        SpeechRecognition speechRecognition = this.UU;
                        SpeechRecognition.acz(51539, speechRecognition, SpeechRecognizer.createSpeechRecognizer(SpeechRecognition.m366$$Nest$fgetactivity(speechRecognition), ComponentName.unflattenFromString(string)));
                    }
                } else {
                    SpeechRecognition speechRecognition2 = this.UU;
                    SpeechRecognition.acz(51539, speechRecognition2, SpeechRecognizer.createSpeechRecognizer(SpeechRecognition.m366$$Nest$fgetactivity(speechRecognition2)));
                }
                if (SpeechRecognition.m368$$Nest$fgetrecognizer(this.UU) != null) {
                    SpeechRecognition.m368$$Nest$fgetrecognizer(this.UU).setRecognitionListener(new C0489yT(this.UU, null));
                    break;
                }
                break;
        }
        return null;
    }

    public static C0354jx kU() {
        return (C0354jx) prz(36053, new Object[0]);
    }

    public static Object prz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                C0354jx c0354jx = new C0354jx();
                c0354jx.bU = true;
                c0354jx.UU = 8;
                return c0354jx;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return drz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        drz(86635, new Object[0]);
    }
}
