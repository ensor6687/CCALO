package qe;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ZN extends Inflater {
    final /* synthetic */ C0282bN UU;

    ZN(C0282bN c0282bN) {
        this.UU = c0282bN;
    }

    private Object rBz(int i, Object... objArr) throws DataFormatException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                byte[] bArr = (byte[]) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                int iIntValue2 = ((Integer) objArr[2]).intValue();
                int iInflate = super.inflate(bArr, iIntValue, iIntValue2);
                if (iInflate == 0 && needsDictionary()) {
                    setDictionary(C0247Pw.BU);
                    iInflate = super.inflate(bArr, iIntValue, iIntValue2);
                }
                return Integer.valueOf(iInflate);
            default:
                return null;
        }
    }

    @Override // java.util.zip.Inflater
    public int inflate(byte[] bArr, int i, int i2) throws DataFormatException {
        return ((Integer) rBz(355353, bArr, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public Object mnz(int i, Object... objArr) {
        return rBz(i, objArr);
    }
}
