package qe;

import java.io.File;
import java.util.Enumeration;
import java.util.StringTokenizer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Od implements Enumeration {
    public StringTokenizer UU;

    public Od() throws IllegalArgumentException {
        int iUU = qd.UU();
        int i = ((~(-609660964)) & iUU) | ((~iUU) & (-609660964));
        int iUU2 = qd.UU();
        iz(System.getProperty(C0520zr.VU("g\u0005LVjKx\u001dhT\r5[hx", (short) ((iUU2 | i) & ((~iUU2) | (~i))))));
    }

    public Od(String str) throws IllegalArgumentException {
        iz(str);
    }

    public static C0354jx QU(String str) {
        return (C0354jx) ((C0354jx) VW.Dmz(401702, new Object[0])).mnz(473817, str);
    }

    public static int UU(byte[] bArr, int i, int i2) {
        if ((i & i2) + (i | i2) > bArr.length) {
            throw new IllegalArgumentException();
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 << 8) | (bArr[(i & i4) + (i | i4)] & 255);
        }
        return i3;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.UU.hasMoreElements();
    }

    public void iz(String str) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        this.UU = new StringTokenizer(str, File.pathSeparator);
    }

    @Override // java.util.Enumeration
    /* renamed from: tz, reason: merged with bridge method [inline-methods] */
    public String nextElement() {
        return this.UU.nextToken();
    }
}
