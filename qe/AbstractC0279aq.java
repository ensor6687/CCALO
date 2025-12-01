package qe;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.InputStream;

/* renamed from: qe.aq, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class AbstractC0279aq extends HX<Bitmap> {
    private Object SBz(int i, Object... objArr) {
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 4:
                return BitmapFactory.decodeStream((InputStream) ((C0222Hv) objArr[0]).VU.mnz(41201, new Object[0]));
            default:
                return super.mnz(iUU, objArr);
        }
    }

    @Override // qe.HX
    public Object mnz(int i, Object... objArr) {
        return SBz(i, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.graphics.Bitmap, java.lang.Object] */
    @Override // qe.HX
    public /* bridge */ /* synthetic */ Bitmap ys(C0222Hv c0222Hv) throws Exception {
        return SBz(206004, c0222Hv);
    }
}
