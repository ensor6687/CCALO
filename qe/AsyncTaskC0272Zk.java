package qe;

import android.os.AsyncTask;
import android.widget.EditText;

/* renamed from: qe.Zk, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class AsyncTaskC0272Zk extends AsyncTask {
    public static boolean JU(int i) {
        return i >= 0 && C0332iK.UU < ((float) i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: BU, reason: merged with bridge method [inline-methods] */
    public String doInBackground(String... strArr) {
        EditText editText = VW.kU;
        int iUU = C0333iU.UU();
        int i = (iUU | 953481178) & ((~iUU) | (~953481178));
        int iUU2 = Xe.UU();
        short s = (short) (((~i) & iUU2) | ((~iUU2) & i));
        int[] iArr = new int["{+".length()];
        Xr xr = new Xr("{+");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
            int i2 = (s & s2) + (s | s2);
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i2) & ((~s3) | (~i2))));
            int i3 = 1;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
        }
        editText.setText(new String(iArr, 0, s2));
        return VW.kU.getText().toString();
    }
}
