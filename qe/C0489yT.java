package qe;

import android.os.Bundle;
import android.speech.RecognitionListener;
import com.pbakondy.SpeechRecognition;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;

/* renamed from: qe.yT, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0489yT implements RecognitionListener {
    public final /* synthetic */ SpeechRecognition UU;

    private C0489yT(SpeechRecognition speechRecognition) {
        this.UU = speechRecognition;
    }

    public /* synthetic */ C0489yT(SpeechRecognition speechRecognition, XT xt) {
        this(speechRecognition);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0238  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object FXz(int r8, java.lang.Object... r9) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.C0489yT.FXz(int, java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v144, types: [int] */
    /* JADX WARN: Type inference failed for: r0v80, types: [int] */
    private Object MXz(int i, Object... objArr) {
        String strJU;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3181:
                SpeechRecognition.m366$$Nest$fgetactivity(this.UU).runOnUiThread(new KT(this));
                return null;
            case 3186:
                return null;
            case 3330:
                SpeechRecognition.m366$$Nest$fgetactivity(this.UU).runOnUiThread(new RunnableC0510zT(this));
                return null;
            case 3332:
                switch (((Integer) objArr[0]).intValue()) {
                    case 1:
                        short sUU = (short) (ZK.UU() ^ 748);
                        int iUU = ZK.UU();
                        short s = (short) ((iUU | 2338) & ((~iUU) | (~2338)));
                        int[] iArr = new int["\u0011)9=6:4i?5:3>EE".length()];
                        Xr xr = new Xr("\u0011)9=6:4i?5:3>EE");
                        short s2 = 0;
                        while (xr.zm()) {
                            int iHm = xr.hm();
                            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                            int iBj = abstractC0283bUUU.bj(iHm) - ((sUU & s2) + (sUU | s2));
                            int i2 = s;
                            while (i2 != 0) {
                                int i3 = iBj ^ i2;
                                i2 = (iBj & i2) << 1;
                                iBj = i3;
                            }
                            iArr[s2] = abstractC0283bUUU.kj(iBj);
                            s2 = (s2 & 1) + (s2 | 1);
                        }
                        strJU = new String(iArr, 0, s2);
                        break;
                    case 2:
                        int iUU2 = C0333iU.UU();
                        short s3 = (short) (((~5727) & iUU2) | ((~iUU2) & 5727));
                        int[] iArr2 = new int["E]mqjnh\u001edrsqu".length()];
                        Xr xr2 = new Xr("E]mqjnh\u001edrsqu");
                        int i4 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            int iBj2 = abstractC0283bUUU2.bj(iHm2);
                            short s4 = s3;
                            int i5 = i4;
                            while (i5 != 0) {
                                int i6 = s4 ^ i5;
                                i5 = (s4 & i5) << 1;
                                s4 = i6 == true ? 1 : 0;
                            }
                            iArr2[i4] = abstractC0283bUUU2.kj(iBj2 - s4);
                            i4++;
                        }
                        strJU = new String(iArr2, 0, i4);
                        break;
                    case 3:
                        int iUU3 = C0333iU.UU();
                        strJU = LX.pU("\u001a\\X}r8'1GP,@S\u001dU7\n1~6\n", (short) ((iUU3 | 13631) & ((~iUU3) | (~13631))), (short) (C0333iU.UU() ^ 21657));
                        break;
                    case 4:
                        strJU = Lq.xU("\u001buy\u001c\u0002\u0005\u001d\u000bKZ\u0005|>OQgJ", (short) (C0333iU.UU() ^ 32099));
                        break;
                    case 5:
                        strJU = QS.PU("\t1-(05_2'!!Z\u001f+*&(", (short) (C0333iU.UU() ^ 13583));
                        break;
                    case 6:
                        int iUU4 = C0333iU.UU();
                        short s5 = (short) ((iUU4 | 23217) & ((~iUU4) | (~23217)));
                        int iUU5 = C0333iU.UU();
                        short s6 = (short) (((~30878) & iUU5) | ((~iUU5) & 30878));
                        int[] iArr3 = new int["\u001a<mB@676<t?EHNN".length()];
                        Xr xr3 = new Xr("\u001a<mB@676<t?EHNN");
                        short s7 = 0;
                        while (xr3.zm()) {
                            int iHm3 = xr3.hm();
                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                            iArr3[s7] = abstractC0283bUUU3.kj((abstractC0283bUUU3.bj(iHm3) - (s5 + s7)) - s6);
                            int i7 = 1;
                            while (i7 != 0) {
                                int i8 = s7 ^ i7;
                                i7 = (s7 & i7) << 1;
                                s7 = i8 == true ? 1 : 0;
                            }
                        }
                        strJU = new String(iArr3, 0, s7);
                        break;
                    case 7:
                        int iUU6 = Xe.UU();
                        short s8 = (short) (((~(-24235)) & iUU6) | ((~iUU6) & (-24235)));
                        int iUU7 = Xe.UU();
                        strJU = LK.qU("\u001af\u001b)\u0010k^$", s8, (short) ((iUU7 | (-21362)) & ((~iUU7) | (~(-21362)))));
                        break;
                    case 8:
                        int iUU8 = C0333iU.UU();
                        short s9 = (short) (((~11070) & iUU8) | ((~iUU8) & 11070));
                        int[] iArr4 = new int["^rmzw\u007fw\u0004}\u0005\u0001f}\f\r\u0001_b\u001a]utw".length()];
                        Xr xr4 = new Xr("^rmzw\u007fw\u0004}\u0005\u0001f}\f\r\u0001_b\u001a]utw");
                        int i9 = 0;
                        while (xr4.zm()) {
                            int iHm4 = xr4.hm();
                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                            iArr4[i9] = abstractC0283bUUU4.kj(abstractC0283bUUU4.bj(iHm4) - (((~i9) & s9) | ((~s9) & i9)));
                            i9 = (i9 & 1) + (i9 | 1);
                        }
                        strJU = new String(iArr4, 0, i9);
                        break;
                    case 9:
                        short sUU2 = (short) (ZK.UU() ^ 19332);
                        int iUU9 = ZK.UU();
                        strJU = XW.jU("g,Wm:\u001f O>Qr\"\u0010f\u00036Ty\nO\u0005.<_", sUU2, (short) (((~923) & iUU9) | ((~iUU9) & 923)));
                        break;
                    default:
                        int iUU10 = Bf.UU();
                        short s10 = (short) (((~(-22174)) & iUU10) | ((~iUU10) & (-22174)));
                        int[] iArr5 = new int["p\u0017\u0013\u001eW&R)#\u001a\u001c*,.\u001c*!i^0-'$7*e;:Bi,3.7=}".length()];
                        Xr xr5 = new Xr("p\u0017\u0013\u001eW&R)#\u001a\u001c*,.\u001c*!i^0-'$7*e;:Bi,3.7=}");
                        int i10 = 0;
                        while (xr5.zm()) {
                            int iHm5 = xr5.hm();
                            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                            int iBj3 = abstractC0283bUUU5.bj(iHm5);
                            int i11 = s10 + s10;
                            int i12 = i10;
                            while (i12 != 0) {
                                int i13 = i11 ^ i12;
                                i12 = (i11 & i12) << 1;
                                i11 = i13;
                            }
                            iArr5[i10] = abstractC0283bUUU5.kj(iBj3 - i11);
                            i10 = (i10 & 1) + (i10 | 1);
                        }
                        strJU = new String(iArr5, 0, i10);
                        break;
                }
                int iUU11 = KK.UU();
                short s11 = (short) ((iUU11 | (-10854)) & ((~iUU11) | (~(-10854))));
                int iUU12 = KK.UU();
                short s12 = (short) (((~(-23794)) & iUU12) | ((~iUU12) & (-23794)));
                int[] iArr6 = new int["aoHF\"J\t".length()];
                Xr xr6 = new Xr("aoHF\"J\t");
                int i14 = 0;
                while (xr6.zm()) {
                    int iHm6 = xr6.hm();
                    AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                    int iBj4 = abstractC0283bUUU6.bj(iHm6);
                    int i15 = i14 * s12;
                    int i16 = (i15 | s11) & ((~i15) | (~s11));
                    while (iBj4 != 0) {
                        int i17 = i16 ^ iBj4;
                        iBj4 = (i16 & iBj4) << 1;
                        i16 = i17;
                    }
                    iArr6[i14] = abstractC0283bUUU6.kj(i16);
                    i14++;
                }
                String str = new String(iArr6, 0, i14) + strJU;
                int iUU13 = Xe.UU();
                C0520zr.VU("\u0018\\\u0004#a\n\u0018Z\u000eyo\\\u0005\u0012\u0013~%", (short) ((iUU13 | (-26182)) & ((~iUU13) | (~(-26182)))));
                SpeechRecognition.m367$$Nest$fgetcallbackContext(this.UU).error(strJU);
                return null;
            case 3340:
                ((Integer) objArr[0]).intValue();
                return null;
            case 3508:
                return null;
            case 3556:
                int iUU14 = qd.UU();
                short s13 = (short) (((~(-16296)) & iUU14) | ((~iUU14) & (-16296)));
                int[] iArr7 = new int["n\u000b~}z~gyv\u0002x~x\u0003v{y".length()];
                Xr xr7 = new Xr("n\u000b~}z~gyv\u0002x~x\u0003v{y");
                short s14 = 0;
                while (xr7.zm()) {
                    int iHm7 = xr7.hm();
                    AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                    int iBj5 = abstractC0283bUUU7.bj(iHm7);
                    int i18 = s13 + s14;
                    iArr7[s14] = abstractC0283bUUU7.kj((i18 & iBj5) + (i18 | iBj5));
                    s14 = (s14 & 1) + (s14 | 1);
                }
                new String(iArr7, 0, s14);
                int iUU15 = C0478xe.UU();
                C0317gZ.KU("\u0019\u0017y\f\u0007\t\u001dh\u0011\u0013r\u000f\u0003\u0002~\u0003", (short) (((~(-6162)) & iUU15) | ((~iUU15) & (-6162))));
                return null;
            case 3588:
                Bundle bundle = (Bundle) objArr[0];
                int iUU16 = KK.UU();
                short s15 = (short) ((iUU16 | (-1608)) & ((~iUU16) | (~(-1608))));
                int[] iArr8 = new int["i[hi_fdOaSP[RXR\\pus".length()];
                Xr xr8 = new Xr("i[hi_fdOaSP[RXR\\pus");
                short s16 = 0;
                while (xr8.zm()) {
                    int iHm8 = xr8.hm();
                    AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                    int iBj6 = abstractC0283bUUU8.bj(iHm8);
                    int i19 = s15 ^ s16;
                    while (iBj6 != 0) {
                        int i20 = i19 ^ iBj6;
                        iBj6 = (i19 & iBj6) << 1;
                        i19 = i20;
                    }
                    iArr8[s16] = abstractC0283bUUU8.kj(i19);
                    int i21 = 1;
                    while (i21 != 0) {
                        int i22 = s16 ^ i21;
                        i21 = (s16 & i21) << 1;
                        s16 = i22 == true ? 1 : 0;
                    }
                }
                ArrayList<String> stringArrayList = bundle.getStringArrayList(new String(iArr8, 0, s16));
                int iUU17 = Xe.UU();
                String str2 = C0290cX.uU("=YMLIM6HEPGMGQEJH%AJJ:B8DpB4AB8?=\u0003g", (short) (((~(-1409)) & iUU17) | ((~iUU17) & (-1409))), (short) (Xe.UU() ^ (-16334))) + stringArrayList;
                C0470xS.kU("f\u0005z{z\u0001k\u007f~\f\u0005\r\t\u0015\u000b\u0012\u0012", (short) (ZK.UU() ^ 20548));
                try {
                    SpeechRecognition.m367$$Nest$fgetcallbackContext(this.UU).success(new JSONArray((Collection) stringArrayList));
                } catch (Exception e) {
                    e.printStackTrace();
                    SpeechRecognition.m367$$Nest$fgetcallbackContext(this.UU).error(e.getMessage());
                }
                return null;
            case 3592:
                SpeechRecognition.m366$$Nest$fgetactivity(this.UU).runOnUiThread(new RunnableC0471xT(this, ((Float) objArr[0]).floatValue()));
                return null;
            default:
                return null;
        }
    }

    public static void kU(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
            }
        }
    }

    public Object mnz(int i, Object... objArr) {
        return MXz(i, objArr);
    }

    @Override // android.speech.RecognitionListener
    public void onBeginningOfSpeech() {
        MXz(281281, new Object[0]);
    }

    @Override // android.speech.RecognitionListener
    public void onBufferReceived(byte[] bArr) {
        MXz(147386, bArr);
    }

    @Override // android.speech.RecognitionListener
    public void onEndOfSpeech() {
        MXz(271130, new Object[0]);
    }

    @Override // android.speech.RecognitionListener
    public void onError(int i) {
        MXz(39382, Integer.valueOf(i));
    }

    @Override // android.speech.RecognitionListener
    public void onEvent(int i, Bundle bundle) {
        MXz(358690, Integer.valueOf(i), bundle);
    }

    @Override // android.speech.RecognitionListener
    public void onPartialResults(Bundle bundle) {
        MXz(302208, bundle);
    }

    @Override // android.speech.RecognitionListener
    public void onReadyForSpeech(Bundle bundle) {
        MXz(431006, bundle);
    }

    @Override // android.speech.RecognitionListener
    public void onResults(Bundle bundle) {
        MXz(477388, bundle);
    }

    @Override // android.speech.RecognitionListener
    public void onRmsChanged(float f) {
        MXz(13892, Float.valueOf(f));
    }
}
