package qe;

import android.content.Intent;
import com.pbakondy.SpeechRecognition;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class oa implements Runnable {
    public final /* synthetic */ Intent UU;
    public final /* synthetic */ SpeechRecognition bU;

    public oa(SpeechRecognition speechRecognition, Intent intent) {
        this.bU = speechRecognition;
        this.UU = intent;
    }

    private Object HVz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                SpeechRecognition.m368$$Nest$fgetrecognizer(this.bU).startListening(this.UU);
                break;
        }
        return null;
    }

    public static int UU(byte b) {
        return (-1) - (((-1) - b) | ((-1) - 255));
    }

    public static int bU(byte b) {
        long jPU = C0333iU.PU();
        return (int) ((-1) - (((-1) - b) | ((-1) - (((~(-6455604024599431405L)) & jPU) | ((~jPU) & (-6455604024599431405L))))));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072 A[LOOP:0: B:6:0x0034->B:32:0x0072, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object kVz(int r10, java.lang.Object... r11) {
        /*
            r2 = 0
            r1 = -430309761(0xffffffffe659fe7f, float:-2.5736204E23)
            int r0 = qe.Xe.UU()
            r1 = r1 ^ r0
            int r10 = r10 % r1
            switch(r10) {
                case 4: goto Le;
                default: goto Ld;
            }
        Ld:
            return r2
        Le:
            r0 = 0
            r7 = r11[r0]
            java.lang.String r7 = (java.lang.String) r7
            r0 = 1
            r0 = r11[r0]
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r10 = r0.intValue()
            r0 = 2
            r0 = r11[r0]
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r6 = r0.intValue()
            r0 = 3
            r5 = r11[r0]
            byte[] r5 = (byte[]) r5
            r0 = 4
            r0 = r11[r0]
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r4 = r0.intValue()
            r3 = r4
        L34:
            r11 = 0
            if (r10 >= r6) goto L7d
            int r0 = r5.length
            if (r3 != r0) goto L3f
        L3a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            goto L84
        L3f:
            if (r3 == r4) goto L4c
            char r1 = r7.charAt(r10)
            r0 = 46
            if (r1 == r0) goto L4a
            goto L3a
        L4a:
            r0 = 1
            int r10 = r10 + r0
        L4c:
            r8 = r10
            r2 = r11
        L4e:
            if (r8 >= r6) goto L5c
            char r9 = r7.charAt(r8)
            r1 = 48
            if (r9 < r1) goto L5c
            r0 = 57
            if (r9 <= r0) goto L61
        L5c:
            int r0 = r8 - r10
            if (r0 != 0) goto L72
            goto L3a
        L61:
            if (r2 != 0) goto L66
            if (r10 == r8) goto L66
            goto L3a
        L66:
            int r2 = r2 * 10
            int r2 = r2 + r9
            int r2 = r2 - r1
            r0 = 255(0xff, float:3.57E-43)
            if (r2 <= r0) goto L6f
            goto L3a
        L6f:
            r0 = 1
            int r8 = r8 + r0
            goto L4e
        L72:
            r0 = 1
            r1 = r3 & r0
            r0 = r0 | r3
            int r1 = r1 + r0
            byte r0 = (byte) r2
            r5[r3] = r0
            r3 = r1
            r10 = r8
            goto L34
        L7d:
            r0 = 4
            int r4 = r4 + r0
            if (r3 == r4) goto L82
            goto L3a
        L82:
            r11 = 1
            goto L3a
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.oa.kVz(int, java.lang.Object[]):java.lang.Object");
    }

    public Object mnz(int i, Object... objArr) {
        return HVz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        HVz(210235, new Object[0]);
    }
}
