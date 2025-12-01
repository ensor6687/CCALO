package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class KX implements Runnable {
    public static int KU = 8;
    public static int PU = 16;
    public final /* synthetic */ Object UU;
    public final /* synthetic */ HX bU;
    final /* synthetic */ PX gU;
    public final /* synthetic */ PW kU;

    public KX(PX px, HX hx, PW pw, Object obj) {
        this.gU = px;
        this.bU = hx;
        this.kU = pw;
        this.UU = obj;
    }

    private Object Ppz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 4235:
                this.bU.gW(this.kU, this.UU);
                HX hx = this.bU;
                break;
        }
        return null;
    }

    public Object mnz(int i, Object... objArr) {
        return Ppz(i, objArr);
    }

    @Override // java.lang.Runnable
    public void run() {
        Ppz(282335, new Object[0]);
    }
}
