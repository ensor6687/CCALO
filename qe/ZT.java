package qe;

import com.pbakondy.SpeechRecognition;
import com.ws.WebSocketClient.WebSocketException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class ZT implements Runnable {
    public final /* synthetic */ SpeechRecognition UU;

    public ZT(SpeechRecognition speechRecognition) {
        this.UU = speechRecognition;
    }

    private Object HBz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                try {
                    SpeechRecognition.m368$$Nest$fgetrecognizer(this.UU).stopListening();
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    break;
                }
        }
        return null;
        return null;
    }

    public static Object kBz(int i, Object... objArr) {
        byte[] bArr;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 2:
                C0354jx c0354jx = (C0354jx) objArr[0];
                AbstractC0454vq abstractC0454vq = (AbstractC0454vq) objArr[1];
                if (abstractC0454vq != null && ((((Boolean) c0354jx.mnz(154513, new Object[0])).booleanValue() || ((Boolean) c0354jx.mnz(247206, new Object[0])).booleanValue()) && c0354jx.bU && !c0354jx.gU && (bArr = c0354jx.vU) != null && bArr.length != 0)) {
                    byte[] bArrUZU = bArr;
                    try {
                        bArrUZU = abstractC0454vq.uZU(bArrUZU);
                    } catch (WebSocketException unused) {
                    }
                    if (bArr.length > bArrUZU.length) {
                        c0354jx.gU = true;
                    }
                }
                return c0354jx;
            default:
                return null;
        }
    }

    public Object mnz(int i, Object... objArr) {
        return HBz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        HBz(359585, new Object[0]);
    }
}
