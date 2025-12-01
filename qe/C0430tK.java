package qe;

import java.nio.charset.Charset;

/* renamed from: qe.tK, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class C0430tK {
    public static int UU(int i) {
        int i2 = 882613455 ^ 43584752;
        int iRotateRight = Integer.rotateRight(i, ((~906137661) & i2) | ((~i2) & 906137661)) ^ Integer.rotateRight(i, GZ.UU() ^ 768039526);
        int iRotateRight2 = Integer.rotateRight(i, C0478xe.UU() ^ (1961947590 ^ 2058622743));
        return ((~iRotateRight2) & iRotateRight) | ((~iRotateRight) & iRotateRight2);
    }

    public static AbstractC0246Pv bU(C0409qP c0409qP, String str) {
        Charset charset = C0269Yv.UU;
        if (c0409qP != null && (charset = (Charset) c0409qP.mnz(319301, new Object[0])) == null) {
            charset = C0269Yv.UU;
            c0409qP = (C0409qP) C0409qP.gVz(355355, c0409qP + C0470xS.UU("\fq6<6HJ=M\u0017PPC\u000b\u0017", (short) (Bf.UU() ^ (-15915))));
        }
        return (AbstractC0246Pv) C0299eW.RRz(118453, c0409qP, str.getBytes(charset));
    }
}
