package qe;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.ws.WebSocketClient.OpeningHandshakeException;
import com.ws.WebSocketClient.StateManager$CloseInitiator;
import com.ws.WebSocketClient.ThreadType;
import com.ws.WebSocketClient.WebSocketError;
import com.ws.WebSocketClient.WebSocketException;
import com.ws.WebSocketClient.WebSocketState;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import javax.net.ssl.SSLSocket;

/* renamed from: qe.qx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0425qx {
    public AbstractC0454vq BU;
    public C0465wq GU;
    public boolean IU;
    public List<C0389nx> KU;
    public Map<String, List<String>> PU;
    public UX QU;
    public final C0245Ox Qe;
    public int UU;
    public boolean Ue;
    public Nq VU;
    public C0354jx XU;
    public boolean Ze;
    public int bU;
    public String gU;
    public boolean iU;
    public boolean jU;
    public boolean pU;
    public C0396ox uU;
    public C0235Kx vU;
    public C0354jx xU;
    public final C0230Jx ze;
    public final Object ke = new Object();
    public boolean qU = true;
    public boolean JU = true;
    public Object kU = new Object();
    public final C0444ux Xe = new C0444ux();
    public final C0458vx ue = new C0458vx(this);
    public final C0292cq xe = new C0292cq(this, new C0319gq());
    public final Cq Ke = new Cq(this, new C0319gq());

    public C0425qx(C0230Jx c0230Jx, boolean z, String str, String str2, String str3, C0245Ox c0245Ox) {
        this.ze = c0230Jx;
        this.Qe = c0245Ox;
        this.vU = new C0235Kx(z, str, str2, str3);
    }

    private Object Xrz(int i, Object... objArr) {
        boolean z;
        int iUU = i % ((-430309761) ^ Xe.UU());
        switch (iUU) {
            case 50:
                String str = (String) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                C0354jx c0354jxUU = C0480xr.uU(str);
                c0354jxUU.bU = zBooleanValue;
                return (C0425qx) mnz(25794, c0354jxUU);
            case 51:
                this.pU = ((Boolean) objArr[0]).booleanValue();
                return this;
            case 52:
                int iIntValue = ((Integer) objArr[0]).intValue();
                if (iIntValue >= 0) {
                    this.UU = iIntValue;
                    return this;
                }
                int iUU2 = KK.UU();
                short s = (short) ((iUU2 | (-15916)) & ((~iUU2) | (~(-15916))));
                int iUU3 = KK.UU();
                short s2 = (short) (((~(-16975)) & iUU3) | ((~iUU3) & (-16975)));
                int[] iArr = new int["_VhT\u0010^gfh\u0015dfl\u0019\\`\u001ckcfaukyi3".length()];
                Xr xr = new Xr("_VhT\u0010^gfh\u0015dfl\u0019\\`\u001ckcfaukyi3");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[i2] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - ((s & i2) + (s | i2))) + s2);
                    i2++;
                }
                throw new IllegalArgumentException(new String(iArr, 0, i2));
            case 53:
                int iIntValue2 = ((Integer) objArr[0]).intValue();
                if (iIntValue2 >= 0) {
                    this.bU = iIntValue2;
                    return this;
                }
                int iUU4 = C0333iU.UU();
                throw new IllegalArgumentException(TL.JU("8MM\u0016@|bN~G\u0006&XuW\br DdM\u000e#\u001f{\u001e", (short) (((~1716) & iUU4) | ((~iUU4) & 1716)), (short) (C0333iU.UU() ^ 8697)));
            case 54:
                this.JU = ((Boolean) objArr[0]).booleanValue();
                return this;
            case 55:
                this.xe.mnz(319304, Long.valueOf(((Long) objArr[0]).longValue()));
                return this;
            case 56:
                this.vU.mnz(61810, (String) objArr[0]);
                return this;
            case 57:
                String str2 = (String) objArr[0];
                String str3 = (String) objArr[1];
                C0235Kx c0235Kx = this.vU;
                if (str2 == null) {
                    str2 = "";
                }
                if (str3 == null) {
                    str3 = "";
                }
                int iUU5 = C0333iU.UU();
                c0235Kx.mnz(92710, String.format(C0520zr.VU(">6/>\u001d", (short) (((~2423) & iUU5) | ((~iUU5) & 2423))), str2, str3));
                return this;
            case 58:
            case 59:
            case 60:
            default:
                return urz(iUU, objArr);
            case 61:
                List<C0389nx> list = this.KU;
                if (list == null) {
                    return null;
                }
                for (C0389nx c0389nx : list) {
                    if (c0389nx instanceof AbstractC0454vq) {
                        return (AbstractC0454vq) c0389nx;
                    }
                }
                return null;
            case 62:
                WebSocketState webSocketState = (WebSocketState) objArr[0];
                synchronized (this.Xe) {
                    z = this.Xe.bU == webSocketState;
                }
                return Boolean.valueOf(z);
        }
    }

    private boolean pU(WebSocketState webSocketState) {
        return ((Boolean) Xrz(473862, webSocketState)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v248, types: [int] */
    /* JADX WARN: Type inference failed for: r0v517, types: [int] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.lang.Object, qe.qx] */
    private Object urz(int i, Object... objArr) throws Throwable {
        String str;
        Nq nq;
        C0465wq c0465wq;
        WebSocketState webSocketState;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                this.vU.mnz(324451, (C0389nx) objArr[0]);
                return this;
            case 2:
                this.vU.mnz(108151, (C0389nx) C0389nx.xVz(133915, (String) objArr[0]));
                return this;
            case 3:
                this.vU.mnz(226602, (String) objArr[0], (String) objArr[1]);
                return this;
            case 4:
                String str2 = (String) objArr[0];
                C0235Kx c0235Kx = this.vU;
                if (((Boolean) C0235Kx.ypz(236917, str2)).booleanValue()) {
                    synchronized (c0235Kx) {
                        if (c0235Kx.KU == null) {
                            c0235Kx.KU = new LinkedHashSet();
                        }
                        c0235Kx.KU.add(str2);
                    }
                    return this;
                }
                int iUU = C0333iU.UU();
                short s = (short) (((~2031) & iUU) | ((~iUU) & 2031));
                int[] iArr = new int["{DEAE?2=9rj7>;;e')b#`..,i!(*-1V))&\u001c \u0018O&\u0017!\u0014J\r\u0011\t\u0019\u0007\b\u0018\b\u0014\u0014?\b\f<\u0010\u0003~8\nw\u0004{x2f;?>?=+~x(\\154:G!nnr\u001dei]em[_c[\u0013eV`P`N`Z\\\tKOGWEFVFRR\f".length()];
                Xr xr = new Xr("{DEAE?2=9rj7>;;e')b#`..,i!(*-1V))&\u001c \u0018O&\u0017!\u0014J\r\u0011\t\u0019\u0007\b\u0018\b\u0014\u0014?\b\f<\u0010\u0003~8\nw\u0004{x2f;?>?=+~x(\\154:G!nnr\u001dei]em[_c[\u0013eV`P`N`Z\\\tKOGWEFVFRR\f");
                int i2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s2 = s;
                    int i3 = s;
                    while (i3 != 0) {
                        int i4 = s2 ^ i3;
                        i3 = (s2 & i3) << 1;
                        s2 = i4 == true ? 1 : 0;
                    }
                    int i5 = s2 + s + i2;
                    iArr[i2] = abstractC0283bUUU.kj((i5 & iBj) + (i5 | iBj));
                    int i6 = 1;
                    while (i6 != 0) {
                        int i7 = i2 ^ i6;
                        i6 = (i2 & i6) << 1;
                        i2 = i7;
                    }
                }
                throw new IllegalArgumentException(new String(iArr, 0, i2));
            case 5:
                C0235Kx c0235Kx2 = this.vU;
                synchronized (c0235Kx2) {
                    c0235Kx2.kU = null;
                }
                return this;
            case 6:
                C0235Kx c0235Kx3 = this.vU;
                synchronized (c0235Kx3) {
                    c0235Kx3.gU = null;
                }
                return this;
            case 7:
                this.ue.mnz(211158, new Object[0]);
                return this;
            case 8:
                C0235Kx c0235Kx4 = this.vU;
                synchronized (c0235Kx4) {
                    c0235Kx4.KU = null;
                }
                return this;
            case 9:
                C0235Kx c0235Kx5 = this.vU;
                synchronized (c0235Kx5) {
                    c0235Kx5.bU = null;
                }
                return this;
            case 10:
                C0425qx c0425qx = this;
                synchronized (c0425qx.Xe) {
                    if (c0425qx.Xe.bU != WebSocketState.CREATED) {
                        WebSocketError webSocketError = WebSocketError.NOT_IN_CREATED_STATE;
                        int iUU2 = Bf.UU();
                        short s3 = (short) (((~(-22824)) & iUU2) | ((~iUU2) & (-22824)));
                        int[] iArr2 = new int["e3`9\u000bwN\u001d\\,6==FI9`7=J@S\u0017\u0012E^I\raj8\u001d\u0001d&<\u0017%\u001b\b\u000fH\u001d@~\t\u0014Vax".length()];
                        Xr xr2 = new Xr("e3`9\u000bwN\u001d\\,6==FI9`7=J@S\u0017\u0012E^I\raj8\u001d\u0001d&<\u0017%\u001b\b\u000fH\u001d@~\t\u0014Vax");
                        short s4 = 0;
                        while (xr2.zm()) {
                            int iHm2 = xr2.hm();
                            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                            iArr2[s4] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (C0495yd.UU[s4 % C0495yd.UU.length] ^ (s3 + s4)));
                            int i8 = 1;
                            while (i8 != 0) {
                                int i9 = s4 ^ i8;
                                i8 = (s4 & i8) << 1;
                                s4 = i9 == true ? 1 : 0;
                            }
                        }
                        throw new WebSocketException(webSocketError, new String(iArr2, 0, s4));
                    }
                    c0425qx.Xe.bU = WebSocketState.CONNECTING;
                }
                c0425qx.ue.mnz(432605, WebSocketState.CONNECTING);
                try {
                    C0245Ox c0245Ox = c0425qx.Qe;
                    try {
                        boolean z = c0245Ox.vU != null;
                        try {
                            Socket socket = c0245Ox.UU;
                            JT jt = c0245Ox.PU;
                            socket.connect(new InetSocketAddress(jt.bU, jt.UU), c0245Ox.bU);
                            Socket socket2 = c0245Ox.UU;
                            if (socket2 instanceof SSLSocket) {
                                C0245Ox.kU(c0245Ox, (SSLSocket) socket2, c0245Ox.PU.bU);
                            }
                            if (z) {
                                C0245Ox.bU(c0245Ox);
                            }
                            Socket socket3 = c0425qx.Qe.UU;
                            try {
                                C0396ox c0396ox = new C0396ox(new BufferedInputStream(socket3.getInputStream()));
                                try {
                                    UX ux = new UX(new BufferedOutputStream(socket3.getOutputStream()));
                                    byte[] bArr = new byte[16];
                                    String strKU = C0446vK.kU(bArr);
                                    c0425qx = c0425qx;
                                    c0425qx.vU.UU = strKU;
                                    Object[] objArr2 = {c0425qx.vU.VU};
                                    int iUU3 = Bf.UU();
                                    String str3 = String.format(Lq.xU("h\u001fR8GZl_>L`g\u0018\t\n", (short) (((~(-22532)) & iUU3) | ((~iUU3) & (-22532)))), objArr2);
                                    C0235Kx c0235Kx6 = c0425qx.vU;
                                    ArrayList<String[]> arrayList = new ArrayList();
                                    String[] strArr = new String[2];
                                    strArr[0] = LX.pU("\u0006R\u001fu", (short) (Bf.UU() ^ (-15420)), (short) (Bf.UU() ^ (-14879)));
                                    strArr[1] = c0235Kx6.vU;
                                    arrayList.add(strArr);
                                    arrayList.add(C0235Kx.XU);
                                    arrayList.add(C0235Kx.uU);
                                    arrayList.add(C0235Kx.BU);
                                    String[] strArr2 = new String[2];
                                    int iUU4 = Xe.UU();
                                    strArr2[0] = C0470xS.UU("\u0017*)s\u001f.,\u001e;094D}\u001d8M", (short) (((~(-26842)) & iUU4) | ((~iUU4) & (-26842))));
                                    strArr2[1] = c0235Kx6.UU;
                                    arrayList.add(strArr2);
                                    Set<String> set = c0235Kx6.KU;
                                    int iUU5 = Xe.UU();
                                    String strXU = ServiceConnectionC0361kT.XU("LA", (short) (((~(-2873)) & iUU5) | ((~iUU5) & (-2873))), (short) (Xe.UU() ^ (-26310)));
                                    if (set != null && set.size() != 0) {
                                        String[] strArr3 = new String[2];
                                        short sUU = (short) (C0333iU.UU() ^ 2311);
                                        int iUU6 = C0333iU.UU();
                                        short s5 = (short) (((~13852) & iUU6) | ((~iUU6) & 13852));
                                        int[] iArr3 = new int["iK]z9\u001b,p!h\u0005Ru\u00029/@\u001d,s\u0014d".length()];
                                        Xr xr3 = new Xr("iK]z9\u001b,p!h\u0005Ru\u00029/@\u001d,s\u0014d");
                                        short s6 = 0;
                                        while (xr3.zm()) {
                                            int iHm3 = xr3.hm();
                                            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                                            int iBj2 = abstractC0283bUUU3.bj(iHm3);
                                            int i10 = s6 * s5;
                                            int i11 = (i10 | sUU) & ((~i10) | (~sUU));
                                            iArr3[s6] = abstractC0283bUUU3.kj((i11 & iBj2) + (i11 | iBj2));
                                            int i12 = 1;
                                            while (i12 != 0) {
                                                int i13 = s6 ^ i12;
                                                i12 = (s6 & i12) << 1;
                                                s6 = i13 == true ? 1 : 0;
                                            }
                                        }
                                        strArr3[0] = new String(iArr3, 0, s6);
                                        strArr3[1] = C0293cx.VU(c0235Kx6.KU, strXU);
                                        arrayList.add(strArr3);
                                    }
                                    List<C0389nx> list = c0235Kx6.kU;
                                    if (list != null && list.size() != 0) {
                                        String[] strArr4 = new String[2];
                                        int iUU7 = Bf.UU();
                                        strArr4[0] = C0520zr.VU("x=+RiSbhN\u0014\u0018u\u0019[\u0010i\u0018\u0017Hq0b{|", (short) (((~(-15685)) & iUU7) | ((~iUU7) & (-15685))));
                                        strArr4[1] = C0293cx.VU(c0235Kx6.kU, strXU);
                                        arrayList.add(strArr4);
                                    }
                                    String str4 = c0235Kx6.bU;
                                    if (str4 != null && str4.length() != 0) {
                                        String[] strArr5 = new String[2];
                                        int iUU8 = C0478xe.UU();
                                        short s7 = (short) (((~(-15113)) & iUU8) | ((~iUU8) & (-15113)));
                                        int[] iArr4 = new int["L\u007f}pvxn~dvjom".length()];
                                        Xr xr4 = new Xr("L\u007f}pvxn~dvjom");
                                        short s8 = 0;
                                        while (xr4.zm()) {
                                            int iHm4 = xr4.hm();
                                            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                                            iArr4[s8] = abstractC0283bUUU4.kj(s7 + s8 + abstractC0283bUUU4.bj(iHm4));
                                            s8 = (s8 & 1) + (s8 | 1);
                                        }
                                        strArr5[0] = new String(iArr4, 0, s8);
                                        int iUU9 = Xe.UU();
                                        strArr5[1] = C0317gZ.KU("d\u0003\u0014\t\u0002=", (short) (((~(-5617)) & iUU9) | ((~iUU9) & (-5617)))) + C0273Zp.bU(c0235Kx6.bU);
                                        arrayList.add(strArr5);
                                    }
                                    List<String[]> list2 = c0235Kx6.gU;
                                    if (list2 != null && list2.size() != 0) {
                                        arrayList.addAll(c0235Kx6.gU);
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    StringBuilder sbAppend = sb.append(str3);
                                    int iUU10 = C0478xe.UU();
                                    String strQU = C0300eb.QU("PL", (short) ((iUU10 | (-24689)) & ((~iUU10) | (~(-24689)))));
                                    sbAppend.append(strQU);
                                    for (String[] strArr6 : arrayList) {
                                        StringBuilder sbAppend2 = sb.append(strArr6[0]);
                                        int iUU11 = Bf.UU();
                                        sbAppend2.append(C0290cX.uU("~c", (short) ((iUU11 | (-13424)) & ((~iUU11) | (~(-13424)))), (short) (Bf.UU() ^ (-11035)))).append(strArr6[1]).append(strQU);
                                    }
                                    sb.append(strQU);
                                    String string = sb.toString();
                                    C0458vx c0458vx = c0425qx.ue;
                                    for (Yx yx : C0458vx.UU(c0458vx)) {
                                        try {
                                            yx.onSendingHandshake(c0458vx.gU, str3, arrayList);
                                        } catch (Throwable th) {
                                            try {
                                                yx.handleCallbackError(c0458vx.gU, th);
                                            } catch (Throwable unused) {
                                            }
                                        }
                                    }
                                    try {
                                        ux.write((byte[]) C0293cx.vBz(468656, string));
                                        ux.flush();
                                        C0429sx c0429sx = new C0429sx(c0425qx);
                                        try {
                                            String strJZ = c0396ox.JZ();
                                            if (strJZ == null || strJZ.length() == 0) {
                                                WebSocketError webSocketError2 = WebSocketError.STATUS_LINE_EMPTY;
                                                int iUU12 = KK.UU();
                                                short s9 = (short) (((~(-5772)) & iUU12) | ((~iUU12) & (-5772)));
                                                int[] iArr5 = new int[":MI\u0003UUASSP{GCG=vE;sG:6o>>2:480g/'3(6*\"+$]/!.*(&*\u001bT\u001d&Q\u0016\u001d\u001f\"&Y".length()];
                                                Xr xr5 = new Xr(":MI\u0003UUASSP{GCG=vE;sG:6o>>2:480g/'3(6*\"+$]/!.*(&*\u001bT\u001d&Q\u0016\u001d\u001f\"&Y");
                                                int i14 = 0;
                                                while (xr5.zm()) {
                                                    int iHm5 = xr5.hm();
                                                    AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                                                    int i15 = (s9 & s9) + (s9 | s9);
                                                    int i16 = (i15 & s9) + (i15 | s9);
                                                    iArr5[i14] = abstractC0283bUUU5.kj((i16 & i14) + (i16 | i14) + abstractC0283bUUU5.bj(iHm5));
                                                    i14 = (i14 & 1) + (i14 | 1);
                                                }
                                                throw new WebSocketException(webSocketError2, new String(iArr5, 0, i14));
                                            }
                                            try {
                                                C0503yx c0503yx = new C0503yx(strJZ);
                                                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                                                StringBuilder sb2 = null;
                                                while (true) {
                                                    try {
                                                        String strJZ2 = c0396ox.JZ();
                                                        if (strJZ2 != null && strJZ2.length() != 0) {
                                                            char cCharAt = strJZ2.charAt(0);
                                                            if (cCharAt != ' ' && cCharAt != '\t') {
                                                                if (sb2 != null) {
                                                                    C0429sx.gU(c0429sx, treeMap, sb2.toString());
                                                                }
                                                                sb2 = new StringBuilder(strJZ2);
                                                            } else if (sb2 != null) {
                                                                int iUU13 = C0333iU.UU();
                                                                String strKU2 = C0470xS.kU("\u000e\fQ;\u0011_", (short) (((~4610) & iUU13) | ((~iUU13) & 4610)));
                                                                short sUU2 = (short) (Bf.UU() ^ (-7085));
                                                                int iUU14 = Bf.UU();
                                                                sb2.append(strJZ2.replaceAll(strKU2, C0388nq.GU("\u001f", sUU2, (short) (((~(-5681)) & iUU14) | ((~iUU14) & (-5681))))));
                                                            }
                                                        }
                                                    } catch (IOException e) {
                                                        throw new WebSocketException(WebSocketError.HTTP_HEADER_FAILURE, LX.pU("!*lHEy*0\u0018Y89\u0001GD,rlK{;i;m!+d6u\u001aFb\u00149aA);79Lr\fu\u007fm;\u001d\u0013D\u001b=xP3\u001cT\u0004\u0011\r", (short) (KK.UU() ^ (-11874)), (short) (KK.UU() ^ (-28989))) + e.getMessage(), e);
                                                    }
                                                }
                                                if (sb2 != null) {
                                                    C0429sx.gU(c0429sx, treeMap, sb2.toString());
                                                }
                                                if (c0503yx.UU != 101) {
                                                    byte[] bArrUU = C0429sx.uU(c0429sx, treeMap, c0396ox);
                                                    WebSocketError webSocketError3 = WebSocketError.NOT_SWITCHING_PROTOCOLS;
                                                    int iUU15 = C0478xe.UU();
                                                    throw new OpeningHandshakeException(webSocketError3, C0388nq.GU("\u0019,(a44 22/Z\u001d(\u001c\u001cU$\u001aR&\u0019\u0015N\u001d\u001d\u0011\u0019\u0013\u0017\u000fF\u000e\u0006\u0012\u0007\u0015\t\u0001\n\u0003<\u000e\u007f\r\t\u0007\u0005\ty3{\u00050}}\u0002,2;99'Y|mweiime\u001dLmimgZeag\u001a \u0011DWS\r__K]]Z\u0006QMQG\u0001IR\u0018|", (short) (((~(-27710)) & iUU15) | ((~iUU15) & (-27710))), (short) (C0478xe.UU() ^ (-11368))) + c0503yx, c0503yx, treeMap, bArrUU);
                                                }
                                                List<String> list3 = (List) treeMap.get(C0470xS.bU("*F>J:>@", (short) (Bf.UU() ^ (-29386))));
                                                if (list3 == null || list3.size() == 0) {
                                                    WebSocketError webSocketError4 = WebSocketError.NO_UPGRADE_HEADER;
                                                    short sUU3 = (short) (Xe.UU() ^ (-12037));
                                                    int iUU16 = Xe.UU();
                                                    throw new OpeningHandshakeException(webSocketError4, XW.jU("4\u0015\u001fTCo.g\t<R\u000e\u007fD9^\u001b\u00154B\u001dJl~%w\u001b\u0011A\u007f\"d3ag\"ns~R\u0014d+*= =6O\u0006FaQB\u0003?%\u001an/\u000b3cLz", sUU3, (short) ((iUU16 | (-29325)) & ((~iUU16) | (~(-29325))))), c0503yx, treeMap);
                                                }
                                                for (String str5 : list3) {
                                                    short sUU4 = (short) (Bf.UU() ^ (-30974));
                                                    short sUU5 = (short) (Bf.UU() ^ (-12783));
                                                    int[] iArr6 = new int["H\u001e(~M\u001d\u0013".length()];
                                                    Xr xr6 = new Xr("H\u001e(~M\u001d\u0013");
                                                    int i17 = 0;
                                                    while (xr6.zm()) {
                                                        int iHm6 = xr6.hm();
                                                        AbstractC0283bU abstractC0283bUUU6 = AbstractC0283bU.UU(iHm6);
                                                        int iBj3 = abstractC0283bUUU6.bj(iHm6);
                                                        short s10 = C0495yd.UU[i17 % C0495yd.UU.length];
                                                        sUU4 = sUU4;
                                                        int i18 = (sUU4 & sUU4) + (sUU4 | sUU4) + (i17 * sUU5);
                                                        int i19 = ((~i18) & s10) | ((~s10) & i18);
                                                        iArr6[i17] = abstractC0283bUUU6.kj((i19 & iBj3) + (i19 | iBj3));
                                                        i17++;
                                                    }
                                                    String[] strArrSplit = str5.split(new String(iArr6, 0, i17));
                                                    for (String str6 : strArrSplit) {
                                                        short sUU6 = (short) (Xe.UU() ^ (-19865));
                                                        int[] iArr7 = new int["/\u001e\u0018*#\u0018\u001d\u00184".length()];
                                                        Xr xr7 = new Xr("/\u001e\u0018*#\u0018\u001d\u00184");
                                                        short s11 = 0;
                                                        while (xr7.zm()) {
                                                            int iHm7 = xr7.hm();
                                                            AbstractC0283bU abstractC0283bUUU7 = AbstractC0283bU.UU(iHm7);
                                                            iArr7[s11] = abstractC0283bUUU7.kj(abstractC0283bUUU7.bj(iHm7) - (sUU6 ^ s11));
                                                            int i20 = 1;
                                                            while (i20 != 0) {
                                                                int i21 = s11 ^ i20;
                                                                i20 = (s11 & i20) << 1;
                                                                s11 = i21 == true ? 1 : 0;
                                                            }
                                                        }
                                                        if (new String(iArr7, 0, s11).equalsIgnoreCase(str6)) {
                                                            short sUU7 = (short) (C0478xe.UU() ^ (-11128));
                                                            int iUU17 = C0478xe.UU();
                                                            List list4 = (List) treeMap.get(LK.qU("w}X2;\u0013\u007fNxS", sUU7, (short) ((iUU17 | (-32169)) & ((~iUU17) | (~(-32169))))));
                                                            if (list4 == null || list4.size() == 0) {
                                                                WebSocketError webSocketError5 = WebSocketError.NO_CONNECTION_HEADER;
                                                                int iUU18 = qd.UU();
                                                                throw new OpeningHandshakeException(webSocketError5, LK.qU("M5e\u0018\u0013_p)(H\u0015\"\u0016\u001bC\t<LYz@#PS\u0005Ap\u0007\u00181+\u001cJ\u0001>\"\u001dEJ%,Tb@X(Q\u000e9tl\u0004\u000f.\u0010l\u0006\u000b6\nN;;c\n\nC}", (short) (((~(-18728)) & iUU18) | ((~iUU18) & (-18728))), (short) (qd.UU() ^ (-21312))), c0503yx, treeMap);
                                                            }
                                                            Iterator it2 = list4.iterator();
                                                            while (it2.hasNext()) {
                                                                String[] strArrSplit2 = ((String) it2.next()).split(C0368kv.BU("\b WZ\f$[", (short) (qd.UU() ^ (-32238)), (short) (qd.UU() ^ (-7812))));
                                                                int length = strArrSplit2.length;
                                                                for (int i22 = 0; i22 < length; i22 = (i22 & 1) + (i22 | 1)) {
                                                                    String str7 = strArrSplit2[i22];
                                                                    short sUU8 = (short) (Xe.UU() ^ (-16032));
                                                                    int[] iArr8 = new int["Nh^hVXX".length()];
                                                                    Xr xr8 = new Xr("Nh^hVXX");
                                                                    int i23 = 0;
                                                                    while (xr8.zm()) {
                                                                        int iHm8 = xr8.hm();
                                                                        AbstractC0283bU abstractC0283bUUU8 = AbstractC0283bU.UU(iHm8);
                                                                        int iBj4 = abstractC0283bUUU8.bj(iHm8);
                                                                        int i24 = sUU8 + sUU8 + sUU8 + i23;
                                                                        while (iBj4 != 0) {
                                                                            int i25 = i24 ^ iBj4;
                                                                            iBj4 = (i24 & iBj4) << 1;
                                                                            i24 = i25;
                                                                        }
                                                                        iArr8[i23] = abstractC0283bUUU8.kj(i24);
                                                                        i23++;
                                                                    }
                                                                    if (new String(iArr8, 0, i23).equalsIgnoreCase(str7)) {
                                                                        C0429sx.QU(c0429sx, c0503yx, treeMap, strKU);
                                                                        short sUU9 = (short) (ZK.UU() ^ 24847);
                                                                        int[] iArr9 = new int["d0\u001cF\t[\u0005uh1;\u000fh\u0017Sa\n\u0019Z7c\"\u0003\u0004".length()];
                                                                        Xr xr9 = new Xr("d0\u001cF\t[\u0005uh1;\u000fh\u0017Sa\n\u0019Z7c\"\u0003\u0004");
                                                                        int i26 = 0;
                                                                        while (xr9.zm()) {
                                                                            int iHm9 = xr9.hm();
                                                                            AbstractC0283bU abstractC0283bUUU9 = AbstractC0283bU.UU(iHm9);
                                                                            int iBj5 = abstractC0283bUUU9.bj(iHm9);
                                                                            short s12 = C0495yd.UU[i26 % C0495yd.UU.length];
                                                                            short s13 = sUU9;
                                                                            int i27 = sUU9;
                                                                            while (i27 != 0) {
                                                                                int i28 = s13 ^ i27;
                                                                                i27 = (s13 & i27) << 1;
                                                                                s13 = i28 == true ? 1 : 0;
                                                                            }
                                                                            int i29 = s13 + i26;
                                                                            int i30 = (s12 | i29) & ((~s12) | (~i29));
                                                                            iArr9[i26] = abstractC0283bUUU9.kj((i30 & iBj5) + (i30 | iBj5));
                                                                            i26++;
                                                                        }
                                                                        List<String> list5 = (List) treeMap.get(new String(iArr9, 0, i26));
                                                                        if (list5 != null && list5.size() != 0) {
                                                                            ArrayList<C0389nx> arrayList2 = new ArrayList();
                                                                            for (String str8 : list5) {
                                                                                int iUU19 = GZ.UU();
                                                                                short s14 = (short) (((~20036) & iUU19) | ((~iUU19) & 20036));
                                                                                int iUU20 = GZ.UU();
                                                                                short s15 = (short) ((iUU20 | 21248) & ((~iUU20) | (~21248)));
                                                                                int[] iArr10 = new int["4\u0003W\bK\u000e\t".length()];
                                                                                Xr xr10 = new Xr("4\u0003W\bK\u000e\t");
                                                                                int i31 = 0;
                                                                                while (xr10.zm()) {
                                                                                    int iHm10 = xr10.hm();
                                                                                    AbstractC0283bU abstractC0283bUUU10 = AbstractC0283bU.UU(iHm10);
                                                                                    iArr10[i31] = abstractC0283bUUU10.kj(abstractC0283bUUU10.bj(iHm10) - (C0495yd.UU[i31 % C0495yd.UU.length] ^ ((i31 * s15) + s14)));
                                                                                    i31++;
                                                                                }
                                                                                String[] strArrSplit3 = str8.split(new String(iArr10, 0, i31));
                                                                                for (String str9 : strArrSplit3) {
                                                                                    C0389nx c0389nx = (C0389nx) C0389nx.xVz(133915, str9);
                                                                                    if (c0389nx == null) {
                                                                                        WebSocketError webSocketError6 = WebSocketError.EXTENSION_PARSE_ERROR;
                                                                                        short sUU10 = (short) (C0333iU.UU() ^ 18431);
                                                                                        int iUU21 = C0333iU.UU();
                                                                                        throw new OpeningHandshakeException(webSocketError6, ServiceConnectionC0361kT.XU("\u0003\u0018\u0016Q)\u0015!+\u001cW\"(Zb\u0010#\"l\u0018'%\u00174)2-=v\u0010DA3=C:AAG{u=9BF@@|RN\u007fCG\u0003TFXZMM$\u000b", sUU10, (short) (((~6533) & iUU21) | ((~iUU21) & 6533))) + str9, c0503yx, treeMap);
                                                                                    }
                                                                                    String str10 = c0389nx.UU;
                                                                                    if (!((Boolean) c0429sx.UU.vU.mnz(401704, str10)).booleanValue()) {
                                                                                        WebSocketError webSocketError7 = WebSocketError.UNSUPPORTED_EXTENSION;
                                                                                        short sUU11 = (short) (GZ.UU() ^ 15552);
                                                                                        int[] iArr11 = new int["Nca\u001dcwtfpvmtt'kxx\u007fmv|tt1{\u00024\n~|8l\u007f~It\u0004\u0002s\u0011\u0006\u000f\n\u001aSl!\u001e\u0010\u001a \u0017\u001e\u001e$Q\u001b\u0019\u0016\u001a\u001c*X#.[+-3_473448;--\u0004j".length()];
                                                                                        Xr xr11 = new Xr("Nca\u001dcwtfpvmtt'kxx\u007fmv|tt1{\u00024\n~|8l\u007f~It\u0004\u0002s\u0011\u0006\u000f\n\u001aSl!\u001e\u0010\u001a \u0017\u001e\u001e$Q\u001b\u0019\u0016\u001a\u001c*X#.[+-3_473448;--\u0004j");
                                                                                        int i32 = 0;
                                                                                        while (xr11.zm()) {
                                                                                            int iHm11 = xr11.hm();
                                                                                            AbstractC0283bU abstractC0283bUUU11 = AbstractC0283bU.UU(iHm11);
                                                                                            int iBj6 = abstractC0283bUUU11.bj(iHm11);
                                                                                            short s16 = sUU11;
                                                                                            int i33 = i32;
                                                                                            while (i33 != 0) {
                                                                                                int i34 = s16 ^ i33;
                                                                                                i33 = (s16 & i33) << 1;
                                                                                                s16 = i34 == true ? 1 : 0;
                                                                                            }
                                                                                            iArr11[i32] = abstractC0283bUUU11.kj(iBj6 - s16);
                                                                                            int i35 = 1;
                                                                                            while (i35 != 0) {
                                                                                                int i36 = i32 ^ i35;
                                                                                                i35 = (i32 & i35) << 1;
                                                                                                i32 = i36;
                                                                                            }
                                                                                        }
                                                                                        throw new OpeningHandshakeException(webSocketError7, new String(iArr11, 0, i32) + str10, c0503yx, treeMap);
                                                                                    }
                                                                                    c0389nx.xZU();
                                                                                    arrayList2.add(c0389nx);
                                                                                }
                                                                            }
                                                                            c0503yx = c0503yx;
                                                                            treeMap = treeMap;
                                                                            C0389nx c0389nx2 = null;
                                                                            for (C0389nx c0389nx3 : arrayList2) {
                                                                                if (c0389nx3 instanceof AbstractC0454vq) {
                                                                                    if (c0389nx2 != null) {
                                                                                        Object[] objArr3 = {c0389nx2.UU, c0389nx3.UU};
                                                                                        int iUU22 = C0478xe.UU();
                                                                                        short s17 = (short) ((iUU22 | (-12086)) & ((~iUU22) | (~(-12086))));
                                                                                        int iUU23 = C0478xe.UU();
                                                                                        short s18 = (short) (((~(-27968)) & iUU23) | ((~iUU23) & (-27968)));
                                                                                        int[] iArr12 = new int["-\u001615;I+wug\u0019\u0002t\\:lfGO'2IK\u0015gc\foeSulXt\u0005am.\u0003PWQ)sRFf\u000fA(vL\u0011)|AKA)".length()];
                                                                                        Xr xr12 = new Xr("-\u001615;I+wug\u0019\u0002t\\:lfGO'2IK\u0015gc\foeSulXt\u0005am.\u0003PWQ)sRFf\u000fA(vL\u0011)|AKA)");
                                                                                        short s19 = 0;
                                                                                        while (xr12.zm()) {
                                                                                            int iHm12 = xr12.hm();
                                                                                            AbstractC0283bU abstractC0283bUUU12 = AbstractC0283bU.UU(iHm12);
                                                                                            int iBj7 = abstractC0283bUUU12.bj(iHm12);
                                                                                            int i37 = s19 * s18;
                                                                                            iArr12[s19] = abstractC0283bUUU12.kj(((i37 | s17) & ((~i37) | (~s17))) + iBj7);
                                                                                            int i38 = 1;
                                                                                            while (i38 != 0) {
                                                                                                int i39 = s19 ^ i38;
                                                                                                i38 = (s19 & i38) << 1;
                                                                                                s19 = i39 == true ? 1 : 0;
                                                                                            }
                                                                                        }
                                                                                        throw new OpeningHandshakeException(WebSocketError.EXTENSIONS_CONFLICT, String.format(new String(iArr12, 0, s19), objArr3), c0503yx, treeMap);
                                                                                    }
                                                                                    c0389nx2 = c0389nx3;
                                                                                }
                                                                            }
                                                                            c0429sx.UU.KU = arrayList2;
                                                                        }
                                                                        C0429sx.vU(c0429sx, c0503yx, treeMap);
                                                                        c0425qx.uU = c0396ox;
                                                                        c0425qx.QU = ux;
                                                                        c0425qx.PU = treeMap;
                                                                        c0425qx.BU = (AbstractC0454vq) c0425qx.Xrz(61, new Object[0]);
                                                                        c0425qx.Xe.bU = WebSocketState.OPEN;
                                                                        c0425qx.ue.mnz(221455, WebSocketState.OPEN);
                                                                        Nq nq2 = new Nq(c0425qx);
                                                                        C0465wq c0465wq2 = new C0465wq(c0425qx);
                                                                        synchronized (c0425qx.ke) {
                                                                            c0425qx.VU = nq2;
                                                                            c0425qx.GU = c0465wq2;
                                                                        }
                                                                        nq2.mnz(345051, new Object[0]);
                                                                        c0465wq2.mnz(82401, new Object[0]);
                                                                        nq2.start();
                                                                        c0465wq2.start();
                                                                        return c0425qx;
                                                                    }
                                                                }
                                                            }
                                                            WebSocketError webSocketError8 = WebSocketError.NO_UPGRADE_IN_CONNECTION_HEADER;
                                                            int iUU24 = C0333iU.UU();
                                                            short s20 = (short) ((iUU24 | 24394) & ((~iUU24) | (~24394)));
                                                            int[] iArr13 = new int[" Og_gWWY(\"vap\u001eik}*mwztg$z\u0001/7P}yz>=KADDysIG@DBP\t".length()];
                                                            Xr xr13 = new Xr(" Og_gWWY(\"vap\u001eik}*mwztg$z\u0001/7P}yz>=KADDysIG@DBP\t");
                                                            int i40 = 0;
                                                            while (xr13.zm()) {
                                                                int iHm13 = xr13.hm();
                                                                AbstractC0283bU abstractC0283bUUU13 = AbstractC0283bU.UU(iHm13);
                                                                iArr13[i40] = abstractC0283bUUU13.kj(abstractC0283bUUU13.bj(iHm13) - (((~i40) & s20) | ((~s20) & i40)));
                                                                int i41 = 1;
                                                                while (i41 != 0) {
                                                                    int i42 = i40 ^ i41;
                                                                    i41 = (i40 & i41) << 1;
                                                                    i40 = i42;
                                                                }
                                                            }
                                                            throw new OpeningHandshakeException(webSocketError8, new String(iArr13, 0, i40), c0503yx, treeMap);
                                                        }
                                                    }
                                                }
                                                throw new OpeningHandshakeException(WebSocketError.NO_WEBSOCKET_IN_UPGRADE_HEADER, C0470xS.bU("\tZIGYVKTO_\u0013\rePc\u0011`bh\u0015\\fmg^\u001bek\u001e&Uqiueik.(qolpr\u0001=", (short) (C0478xe.UU() ^ (-28095))), c0503yx, treeMap);
                                            } catch (Exception unused2) {
                                                WebSocketError webSocketError9 = WebSocketError.STATUS_LINE_BAD_FORMAT;
                                                int iUU25 = C0333iU.UU();
                                                short s21 = (short) (((~15831) & iUU25) | ((~iUU25) & 15831));
                                                int iUU26 = C0333iU.UU();
                                                short s22 = (short) ((iUU26 | 24920) & ((~iUU26) | (~24920)));
                                                int[] iArr14 = new int["\u0007\u001c\u001aU*,\u001a.0/\\*(.&a2*d:/-h9;1;7=7p:4B9I?9D?zNBQOOOUH\u0004NY\u0007JJNWe\rT^b^SghZZ%\u0018Mb`\u001cpr`tvu#pntl(r}E,".length()];
                                                Xr xr14 = new Xr("\u0007\u001c\u001aU*,\u001a.0/\\*(.&a2*d:/-h9;1;7=7p:4B9I?9D?zNBQOOOUH\u0004NY\u0007JJNWe\rT^b^SghZZ%\u0018Mb`\u001cpr`tvu#pntl(r}E,");
                                                short s23 = 0;
                                                while (xr14.zm()) {
                                                    int iHm14 = xr14.hm();
                                                    AbstractC0283bU abstractC0283bUUU14 = AbstractC0283bU.UU(iHm14);
                                                    iArr14[s23] = abstractC0283bUUU14.kj((abstractC0283bUUU14.bj(iHm14) - ((s21 & s23) + (s21 | s23))) - s22);
                                                    s23 = (s23 & 1) + (s23 | 1);
                                                }
                                                throw new WebSocketException(webSocketError9, new String(iArr14, 0, s23) + strJZ);
                                            }
                                        } catch (IOException e2) {
                                            WebSocketError webSocketError10 = WebSocketError.OPENING_HANDSHAKE_RESPONSE_FAILURE;
                                            int iUU27 = Bf.UU();
                                            short s24 = (short) ((iUU27 | (-535)) & ((~iUU27) | (~(-535))));
                                            int[] iArr15 = new int["\\/'\u0005\u0018K%,MlC\u00128C\u0001\u001fh\"\u001cgrBQTc2\u001b`}$Q`\u0004&'\u001e\u001f0#0-V\u000e\u007f\u000bgZ'9\u0006Mm:\u0004#doU\u0014\u001bJ\u000e".length()];
                                            Xr xr15 = new Xr("\\/'\u0005\u0018K%,MlC\u00128C\u0001\u001fh\"\u001cgrBQTc2\u001b`}$Q`\u0004&'\u001e\u001f0#0-V\u000e\u007f\u000bgZ'9\u0006Mm:\u0004#doU\u0014\u001bJ\u000e");
                                            short s25 = 0;
                                            while (xr15.zm()) {
                                                int iHm15 = xr15.hm();
                                                AbstractC0283bU abstractC0283bUUU15 = AbstractC0283bU.UU(iHm15);
                                                int iBj8 = abstractC0283bUUU15.bj(iHm15);
                                                short s26 = C0495yd.UU[s25 % C0495yd.UU.length];
                                                short s27 = s24;
                                                int i43 = s24;
                                                while (i43 != 0) {
                                                    int i44 = s27 ^ i43;
                                                    i43 = (s27 & i43) << 1;
                                                    s27 = i44 == true ? 1 : 0;
                                                }
                                                int i45 = s27 + s25;
                                                int i46 = ((~i45) & s26) | ((~s26) & i45);
                                                iArr15[s25] = abstractC0283bUUU15.kj((i46 & iBj8) + (i46 | iBj8));
                                                int i47 = 1;
                                                while (i47 != 0) {
                                                    int i48 = s25 ^ i47;
                                                    i47 = (s25 & i47) << 1;
                                                    s25 = i48 == true ? 1 : 0;
                                                }
                                            }
                                            throw new WebSocketException(webSocketError10, new String(iArr15, 0, s25) + e2.getMessage(), e2);
                                        }
                                    } catch (IOException e3) {
                                        throw new WebSocketException(WebSocketError.OPENING_HAHDSHAKE_REQUEST_FAILURE, C0470xS.kU("Uqz~xx5\u000b\u00078\r\u007f\n\u0001=\u007f\u000e@\u0011\u0013\t\u0013\u000f\u0015\u000fH\u0012\f\u001a\u0011!\u0017\u0011\u001c\u0017R&\u001a',\u001d,.Z0,]3(&a6)7<,:\u0003i", (short) (Bf.UU() ^ (-10458))) + e3.getMessage(), e3);
                                    }
                                } catch (IOException e4) {
                                    WebSocketError webSocketError11 = WebSocketError.SOCKET_OUTPUT_STREAM_FAILURE;
                                    int iUU28 = C0478xe.UU();
                                    throw new WebSocketException(webSocketError11, C0290cX.uU("Rlsumk&ys#ift\u001frea\u001binlgki\u0014ffcUP[\rR]YV\b[NJ\u0004UCX\u007fRM@G@N\u0013w", (short) (((~(-30374)) & iUU28) | ((~iUU28) & (-30374))), (short) (C0478xe.UU() ^ (-8133))) + e4.getMessage(), e4);
                                }
                            } catch (IOException e5) {
                                WebSocketError webSocketError12 = WebSocketError.SOCKET_INPUT_STREAM_FAILURE;
                                int iUU29 = Xe.UU();
                                short s28 = (short) ((iUU29 | (-29413)) & ((~iUU29) | (~(-29413))));
                                int[] iArr16 = new int["{\u0016!#\u0017\u0015S'-\\'$.X0#+d15268bAAB4+6k:<tL?7pF4U|SN=DAO \u0005".length()];
                                Xr xr16 = new Xr("{\u0016!#\u0017\u0015S'-\\'$.X0#+d15268bAAB4+6k:<tL?7pF4U|SN=DAO \u0005");
                                short s29 = 0;
                                while (xr16.zm()) {
                                    int iHm16 = xr16.hm();
                                    AbstractC0283bU abstractC0283bUUU16 = AbstractC0283bU.UU(iHm16);
                                    int iBj9 = abstractC0283bUUU16.bj(iHm16);
                                    int i49 = (s28 | s29) & ((~s28) | (~s29));
                                    while (iBj9 != 0) {
                                        int i50 = i49 ^ iBj9;
                                        iBj9 = (i49 & iBj9) << 1;
                                        i49 = i50;
                                    }
                                    iArr16[s29] = abstractC0283bUUU16.kj(i49);
                                    int i51 = 1;
                                    while (i51 != 0) {
                                        int i52 = s29 ^ i51;
                                        i51 = (s29 & i51) << 1;
                                        s29 = i52 == true ? 1 : 0;
                                    }
                                }
                                throw new WebSocketException(webSocketError12, new String(iArr16, 0, s29) + e5.getMessage(), e5);
                            }
                        } catch (IOException e6) {
                            if (z) {
                                int iUU30 = ZK.UU();
                                short s30 = (short) ((iUU30 | 25869) & ((~iUU30) | (~25869)));
                                int[] iArr17 = new int["7*&_/0,44Y".length()];
                                Xr xr17 = new Xr("7*&_/0,44Y");
                                short s31 = 0;
                                while (xr17.zm()) {
                                    int iHm17 = xr17.hm();
                                    AbstractC0283bU abstractC0283bUUU17 = AbstractC0283bU.UU(iHm17);
                                    int iBj10 = abstractC0283bUUU17.bj(iHm17);
                                    int i53 = s30 + s31;
                                    iArr17[s31] = abstractC0283bUUU17.kj((i53 & iBj10) + (i53 | iBj10));
                                    int i54 = 1;
                                    while (i54 != 0) {
                                        int i55 = s31 ^ i54;
                                        i54 = (s31 & i54) << 1;
                                        s31 = i55 == true ? 1 : 0;
                                    }
                                }
                                str = new String(iArr17, 0, s31);
                            } else {
                                str = "";
                            }
                            Object[] objArr4 = {str, c0245Ox.PU, e6.getMessage()};
                            int iUU31 = qd.UU();
                            short s32 = (short) ((iUU31 | (-26525)) & ((~iUU31) | (~(-26525))));
                            int[] iArr18 = new int["i\u0004\u000b\r\u0005\u0003=\u0011\u000b:|\b\u0006\u0005zw\b2\u0006\u007f/3\u000130}0B'+x".length()];
                            Xr xr18 = new Xr("i\u0004\u000b\r\u0005\u0003=\u0011\u000b:|\b\u0006\u0005zw\b2\u0006\u007f/3\u000130}0B'+x");
                            short s33 = 0;
                            while (xr18.zm()) {
                                int iHm18 = xr18.hm();
                                AbstractC0283bU abstractC0283bUUU18 = AbstractC0283bU.UU(iHm18);
                                int iBj11 = abstractC0283bUUU18.bj(iHm18);
                                short s34 = s32;
                                int i56 = s32;
                                while (i56 != 0) {
                                    int i57 = s34 ^ i56;
                                    i56 = (s34 & i56) << 1;
                                    s34 = i57 == true ? 1 : 0;
                                }
                                int i58 = (s34 & s33) + (s34 | s33);
                                while (iBj11 != 0) {
                                    int i59 = i58 ^ iBj11;
                                    iBj11 = (i58 & iBj11) << 1;
                                    i58 = i59;
                                }
                                iArr18[s33] = abstractC0283bUUU18.kj(i58);
                                int i60 = 1;
                                while (i60 != 0) {
                                    int i61 = s33 ^ i60;
                                    i60 = (s33 & i60) << 1;
                                    s33 = i61 == true ? 1 : 0;
                                }
                            }
                            throw new WebSocketException(WebSocketError.SOCKET_CONNECT_ERROR, String.format(new String(iArr18, 0, s33), objArr4), e6);
                        }
                    } catch (WebSocketException e7) {
                        try {
                            c0245Ox.UU.close();
                        } catch (IOException unused3) {
                        }
                        throw e7;
                    }
                } catch (WebSocketException e8) {
                    try {
                        c0425qx.Qe.UU.close();
                    } catch (Throwable unused4) {
                    }
                    c0425qx.Xe.bU = WebSocketState.CLOSED;
                    c0425qx.ue.mnz(329605, WebSocketState.CLOSED);
                    throw e8;
                }
            case 11:
                return ((ExecutorService) objArr[0]).submit(new CallableC0258Ux(this));
            case 12:
                C0309fq c0309fq = new C0309fq(this);
                C0458vx c0458vx2 = this.ue;
                if (c0458vx2 != null) {
                    c0458vx2.mnz(221456, ThreadType.CONNECT_THREAD, c0309fq);
                }
                c0309fq.start();
                return this;
            case 13:
                return (C0425qx) mnz(417164, Integer.valueOf(((Integer) objArr[0]).intValue()), null);
            case 14:
                return (C0425qx) mnz(216315, Integer.valueOf(((Integer) objArr[0]).intValue()), (String) objArr[1], 10000L);
            case 15:
                int iIntValue = ((Integer) objArr[0]).intValue();
                String str11 = (String) objArr[1];
                long jLongValue = ((Long) objArr[2]).longValue();
                synchronized (this.Xe) {
                    int i62 = C0221Gx.UU[this.Xe.bU.ordinal()];
                    if (i62 == 1) {
                        Kq kq = new Kq(this);
                        kq.mnz(175101, new Object[0]);
                        kq.start();
                    } else if (i62 == 2) {
                        this.Xe.mnz(350201, StateManager$CloseInitiator.CLIENT);
                        this.ue.mnz(499555, WebSocketState.CLOSING);
                        if (jLongValue < 0) {
                            jLongValue = 10000;
                        }
                        synchronized (this.ke) {
                            nq = this.VU;
                            c0465wq = this.GU;
                            this.VU = null;
                            this.GU = null;
                        }
                        if (nq != null) {
                            nq.mnz(252353, Long.valueOf(jLongValue));
                        }
                        if (c0465wq != null) {
                            synchronized (c0465wq) {
                                c0465wq.KU = true;
                                c0465wq.notifyAll();
                            }
                        }
                    }
                }
                return this;
            case 16:
                return (C0425qx) mnz(144214, 1000, (String) objArr[0]);
            case 17:
                this.xe.mnz(324457, new Object[0]);
                this.Ke.mnz(185407, new Object[0]);
                try {
                    this.Qe.UU.close();
                } catch (Throwable unused5) {
                }
                synchronized (this.Xe) {
                    this.Xe.bU = WebSocketState.CLOSED;
                }
                this.ue.mnz(252355, WebSocketState.CLOSED);
                C0458vx c0458vx3 = this.ue;
                C0354jx c0354jx = this.XU;
                C0354jx c0354jx2 = this.xU;
                boolean z2 = this.Xe.UU == StateManager$CloseInitiator.SERVER;
                for (Yx yx2 : C0458vx.UU(c0458vx3)) {
                    try {
                        yx2.onDisconnected(c0458vx3.gU, c0354jx, c0354jx2, z2);
                    } catch (Throwable th2) {
                        try {
                            yx2.handleCallbackError(c0458vx3.gU, th2);
                        } catch (Throwable unused6) {
                        }
                    }
                }
                return null;
            case 18:
                synchronized (this.Xe) {
                    WebSocketState webSocketState2 = this.Xe.bU;
                    if (webSocketState2 == WebSocketState.OPEN || webSocketState2 == WebSocketState.CLOSING) {
                        C0465wq c0465wq3 = this.GU;
                        if (c0465wq3 != null) {
                            synchronized (c0465wq3) {
                                c0465wq3.gU = true;
                                c0465wq3.notifyAll();
                            }
                        }
                    }
                }
                return this;
            case 19:
                return this.KU;
            case 20:
                return this.gU;
            case 21:
                return Integer.valueOf(this.bU);
            case 22:
                synchronized (this.Xe) {
                    webSocketState = this.Xe.bU;
                }
                return webSocketState;
            case 23:
                return Boolean.valueOf(((Boolean) Xrz(473862, WebSocketState.OPEN)).booleanValue());
            case 24:
                C0354jx c0354jx3 = (C0354jx) objArr[0];
                synchronized (this.ke) {
                    this.IU = true;
                    this.XU = c0354jx3;
                    if (this.Ue) {
                        mnz(66967, new Object[0]);
                    }
                }
                return null;
            case 25:
                C0354jx c0354jx4 = (C0354jx) objArr[0];
                synchronized (this.ke) {
                    this.Ue = true;
                    this.xU = c0354jx4;
                    if (this.IU) {
                        mnz(417167, new Object[0]);
                    }
                }
                return null;
            case 26:
                int i63 = this.Qe.bU;
                if (i63 < 0) {
                    int iUU32 = GZ.UU();
                    short s35 = (short) ((iUU32 | 18990) & ((~iUU32) | (~18990)));
                    int[] iArr19 = new int[":OM\tQTbR\\\u000fdZ_Xcjj\u0017nZfpa\u001dgr ogjeyo}m7".length()];
                    Xr xr19 = new Xr(":OM\tQTbR\\\u000fdZ_Xcjj\u0017nZfpa\u001dgr ogjeyo}m7");
                    int i64 = 0;
                    while (xr19.zm()) {
                        int iHm19 = xr19.hm();
                        AbstractC0283bU abstractC0283bUUU19 = AbstractC0283bU.UU(iHm19);
                        iArr19[i64] = abstractC0283bUUU19.kj(abstractC0283bUUU19.bj(iHm19) - ((s35 & i64) + (s35 | i64)));
                        i64++;
                    }
                    throw new IllegalArgumentException(new String(iArr19, 0, i64));
                }
                C0425qx c0425qxGN = this.ze.gN(this.vU.QU, i63);
                c0425qxGN.vU = new C0235Kx(this.vU);
                c0425qxGN.Ke.mnz(329604, Long.valueOf(((Long) this.Ke.mnz(113302, new Object[0])).longValue()));
                c0425qxGN.xe.mnz(278105, (InterfaceC0242Nx) this.xe.mnz(206003, new Object[0]));
                c0425qxGN.Ke.mnz(154505, (InterfaceC0242Nx) this.Ke.mnz(159653, new Object[0]));
                c0425qxGN.pU = this.pU;
                c0425qxGN.qU = this.qU;
                c0425qxGN.JU = this.JU;
                c0425qxGN.UU = this.UU;
                List<Yx> list6 = this.ue.kU;
                synchronized (list6) {
                    c0425qxGN.ue.nfU(list6);
                }
                return c0425qxGN;
            case 27:
                this.vU.mnz(453206, (C0389nx) objArr[0]);
                return this;
            case 28:
                this.vU.mnz(61807, (String) objArr[0]);
                return this;
            case 29:
                this.vU.mnz(46358, (String) objArr[0]);
                return this;
            case 30:
                this.ue.mnz(195709, (Yx) objArr[0]);
                return this;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                this.ue.JfU((List) objArr[0]);
                return this;
            case 32:
                this.vU.mnz(123609, (String) objArr[0]);
                return this;
            case 33:
                return (C0425qx) mnz(15494, Zr.GU((byte[]) objArr[0]));
            case 34:
                byte[] bArr2 = (byte[]) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                C0354jx c0354jxGU = Zr.GU(bArr2);
                c0354jxGU.bU = zBooleanValue;
                return (C0425qx) mnz(458394, c0354jxGU);
            case 35:
                return (C0425qx) mnz(484144, qa.kU());
            case 36:
                return (C0425qx) mnz(267844, (C0354jx) qa.kU().mnz(221464, Integer.valueOf(((Integer) objArr[0]).intValue()), null));
            case 37:
                return (C0425qx) mnz(44, BU.VU(((Integer) objArr[0]).intValue(), (String) objArr[1]));
            case 38:
                return (C0425qx) mnz(350244, VW.gU());
            case 39:
                return (C0425qx) mnz(103044, Od.QU((String) objArr[0]));
            case 40:
                String str12 = (String) objArr[0];
                boolean zBooleanValue2 = ((Boolean) objArr[1]).booleanValue();
                C0354jx c0354jxQU = Od.QU(str12);
                c0354jxQU.bU = zBooleanValue2;
                return (C0425qx) mnz(61844, c0354jxQU);
            case 41:
                boolean zBooleanValue3 = ((Boolean) objArr[0]).booleanValue();
                C0354jx c0354jxGU2 = VW.gU();
                c0354jxGU2.bU = zBooleanValue3;
                return (C0425qx) mnz(350244, c0354jxGU2);
            case 42:
                return (C0425qx) mnz(56694, C0495yd.qU((byte[]) objArr[0]));
            case 43:
                byte[] bArr3 = (byte[]) objArr[0];
                boolean zBooleanValue4 = ((Boolean) objArr[1]).booleanValue();
                C0354jx c0354jxQU2 = C0495yd.qU(bArr3);
                c0354jxQU2.bU = zBooleanValue4;
                return (C0425qx) mnz(15494, c0354jxQU2);
            case 44:
                C0354jx c0354jx5 = (C0354jx) objArr[0];
                if (c0354jx5 == null) {
                    return this;
                }
                synchronized (this.Xe) {
                    WebSocketState webSocketState3 = this.Xe.bU;
                    if (webSocketState3 == WebSocketState.OPEN || webSocketState3 == WebSocketState.CLOSING) {
                        C0465wq c0465wq4 = this.GU;
                        if (c0465wq4 != null) {
                            List listBU = KT.bU(c0354jx5, this.bU, this.BU);
                            if (listBU == null) {
                                ((Boolean) c0465wq4.mnz(272953, c0354jx5)).booleanValue();
                            } else {
                                Iterator it3 = listBU.iterator();
                                while (it3.hasNext()) {
                                    ((Boolean) c0465wq4.mnz(103003, (C0354jx) it3.next())).booleanValue();
                                }
                            }
                        }
                    }
                }
                return this;
            case 45:
                return (C0425qx) mnz(355394, (C0354jx) YK.KU().mnz(272967, (String) objArr[0]));
            case 46:
                return (C0425qx) mnz(458394, Lr.pU((byte[]) objArr[0]));
            case 47:
                return (C0425qx) mnz(87594, C0359kN.PU());
            case 48:
                return (C0425qx) mnz(432644, (C0354jx) C0359kN.PU().mnz(427467, (String) objArr[0]));
            case 49:
                return (C0425qx) mnz(267844, TW.JU((byte[]) objArr[0]));
            case 1293:
                if (pU(WebSocketState.CREATED)) {
                    mnz(87567, new Object[0]);
                }
                super.finalize();
                return null;
            default:
                return null;
        }
    }

    public static Object xrz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 59:
                C0425qx c0425qx = (C0425qx) objArr[0];
                synchronized (c0425qx.kU) {
                    if (!c0425qx.jU) {
                        c0425qx.jU = true;
                        C0458vx c0458vx = c0425qx.ue;
                        Map<String, List<String>> map = c0425qx.PU;
                        for (Yx yx : C0458vx.UU(c0458vx)) {
                            try {
                                yx.onConnected(c0458vx.gU, map);
                            } catch (Throwable th) {
                                try {
                                    yx.handleCallbackError(c0458vx.gU, th);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                }
                return null;
            case 60:
                C0425qx c0425qx2 = (C0425qx) objArr[0];
                c0425qx2.xe.mnz(159656, new Object[0]);
                c0425qx2.Ke.mnz(288406, new Object[0]);
                return null;
            default:
                return null;
        }
    }

    public C0425qx TkU(List<Yx> list) {
        return (C0425qx) Xrz(453231, list);
    }

    protected void finalize() throws Throwable {
        Xrz(392693, new Object[0]);
    }

    public C0425qx jbU() throws WebSocketException {
        return (C0425qx) Xrz(154510, new Object[0]);
    }

    public C0425qx kkU(int i) throws IllegalArgumentException {
        return (C0425qx) Xrz(267852, Integer.valueOf(i));
    }

    public Object mnz(int i, Object... objArr) {
        return Xrz(i, objArr);
    }

    public C0425qx obU() throws IOException {
        return (C0425qx) Xrz(391426, new Object[0]);
    }

    public C0425qx rkU(int i) throws IllegalArgumentException {
        return (C0425qx) Xrz(36103, Integer.valueOf(i));
    }

    public Future<C0425qx> ubU(ExecutorService executorService) {
        return (Future) Xrz(427461, executorService);
    }

    public List<C0389nx> xbU() {
        return (List) Xrz(56669, new Object[0]);
    }
}
