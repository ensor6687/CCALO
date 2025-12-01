package org.apache.cordova;

import android.util.Base64;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0290cX;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.C0520zr;
import qe.GZ;
import qe.KK;
import qe.LK;
import qe.LX;
import qe.QS;
import qe.ServiceConnectionC0361kT;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class PluginResult {
    public static final int MESSAGE_TYPE_ARRAYBUFFER = 6;
    public static final int MESSAGE_TYPE_BINARYSTRING = 7;
    public static final int MESSAGE_TYPE_BOOLEAN = 4;
    public static final int MESSAGE_TYPE_JSON = 2;
    public static final int MESSAGE_TYPE_MULTIPART = 8;
    public static final int MESSAGE_TYPE_NULL = 5;
    public static final int MESSAGE_TYPE_NUMBER = 3;
    public static final int MESSAGE_TYPE_STRING = 1;
    public static String[] StatusMessages = null;
    private String encodedMessage;
    private boolean keepCallback;
    private final int messageType;
    private List<PluginResult> multipartMessages;
    private final int status;
    private String strMessage;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Status {
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status CLASS_NOT_FOUND_EXCEPTION;
        public static final Status ERROR;
        public static final Status ILLEGAL_ACCESS_EXCEPTION;
        public static final Status INSTANTIATION_EXCEPTION;
        public static final Status INVALID_ACTION;
        public static final Status IO_EXCEPTION;
        public static final Status JSON_EXCEPTION;
        public static final Status MALFORMED_URL_EXCEPTION;
        public static final Status NO_RESULT;
        public static final Status OK;

        private static /* synthetic */ Status[] $values() {
            return new Status[]{NO_RESULT, OK, CLASS_NOT_FOUND_EXCEPTION, ILLEGAL_ACCESS_EXCEPTION, INSTANTIATION_EXCEPTION, MALFORMED_URL_EXCEPTION, IO_EXCEPTION, INVALID_ACTION, JSON_EXCEPTION, ERROR};
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v73, types: [int] */
        /* JADX WARN: Type inference failed for: r0v80, types: [int] */
        static {
            int iUU = GZ.UU();
            short s = (short) (((~15368) & iUU) | ((~iUU) & 15368));
            int[] iArr = new int["\u007f\u007f\u000f\u0001z\b\t~\u000e".length()];
            Xr xr = new Xr("\u007f\u007f\u000f\u0001z\b\t~\u000e");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                iArr[i] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - (s ^ i));
                i++;
            }
            NO_RESULT = new Status(new String(iArr, 0, i), 0);
            short sUU = (short) (Xe.UU() ^ (-11912));
            int iUU2 = Xe.UU();
            OK = new Status(LK.qU("_\u000e", sUU, (short) (((~(-6613)) & iUU2) | ((~iUU2) & (-6613)))), 1);
            int iUU3 = Xe.UU();
            short s2 = (short) ((iUU3 | (-13262)) & ((~iUU3) | (~(-13262))));
            int iUU4 = Xe.UU();
            short s3 = (short) (((~(-16899)) & iUU4) | ((~iUU4) & (-16899)));
            int[] iArr2 = new int["0:0CDQACIU=GNH?[BVBEQVLSS".length()];
            Xr xr2 = new Xr("0:0CDQACIU=GNH?[BVBEQVLSS");
            int i2 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj = abstractC0283bUUU2.bj(iHm2);
                short s4 = s2;
                int i3 = i2;
                while (i3 != 0) {
                    int i4 = s4 ^ i3;
                    i3 = (s4 & i3) << 1;
                    s4 = i4 == true ? 1 : 0;
                }
                iArr2[i2] = abstractC0283bUUU2.kj((iBj - s4) - s3);
                i2 = (i2 & 1) + (i2 | 1);
            }
            CLASS_NOT_FOUND_EXCEPTION = new Status(new String(iArr2, 0, i2), 2);
            int iUU5 = qd.UU();
            ILLEGAL_ACCESS_EXCEPTION = new Status(QS.PU("\u0001\u0003\u0002yzs}\u0010pqpq~}\tm\u007fijtwkpn", (short) (((~(-21299)) & iUU5) | ((~iUU5) & (-21299)))), 3);
            int iUU6 = GZ.UU();
            short s5 = (short) ((iUU6 | 7875) & ((~iUU6) | (~7875)));
            int[] iArr3 = new int["d/\u0004kb,D{\"(\u0019~(I\u0019\u0011\u0018\u000es\u000eA\"9".length()];
            Xr xr3 = new Xr("d/\u0004kb,D{\"(\u0019~(I\u0019\u0011\u0018\u000es\u000eA\"9");
            int i5 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                short s6 = C0495yd.UU[i5 % C0495yd.UU.length];
                int i6 = s5 + s5;
                int i7 = i5;
                while (i7 != 0) {
                    int i8 = i6 ^ i7;
                    i7 = (i6 & i7) << 1;
                    i6 = i8;
                }
                int i9 = ((~i6) & s6) | ((~s6) & i6);
                while (iBj2 != 0) {
                    int i10 = i9 ^ iBj2;
                    iBj2 = (i9 & iBj2) << 1;
                    i9 = i10;
                }
                iArr3[i5] = abstractC0283bUUU3.kj(i9);
                int i11 = 1;
                while (i11 != 0) {
                    int i12 = i5 ^ i11;
                    i11 = (i5 & i11) << 1;
                    i5 = i12;
                }
            }
            INSTANTIATION_EXCEPTION = new Status(new String(iArr3, 0, i5), 4);
            short sUU2 = (short) (Bf.UU() ^ (-11883));
            int iUU7 = Bf.UU();
            MALFORMED_URL_EXCEPTION = new Status(LX.pU(">15'de^|R\\yS(y57DHp^\u0002\u007f>", sUU2, (short) (((~(-27919)) & iUU7) | ((~iUU7) & (-27919)))), 5);
            int iUU8 = GZ.UU();
            IO_EXCEPTION = new Status(C0470xS.UU("\u0013\u001a+\u0012&\u0012\u0015!&\u001c##", (short) ((iUU8 | 32491) & ((~iUU8) | (~32491)))), 6);
            int iUU9 = KK.UU();
            short s7 = (short) ((iUU9 | (-9640)) & ((~iUU9) | (~(-9640))));
            int iUU10 = KK.UU();
            short s8 = (short) (((~(-23477)) & iUU10) | ((~iUU10) & (-23477)));
            int[] iArr4 = new int["<BK7CA=Y<?QGNN".length()];
            Xr xr4 = new Xr("<BK7CA=Y<?QGNN");
            short s9 = 0;
            while (xr4.zm()) {
                int iHm4 = xr4.hm();
                AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                int iBj3 = abstractC0283bUUU4.bj(iHm4) - (s7 + s9);
                iArr4[s9] = abstractC0283bUUU4.kj((iBj3 & s8) + (iBj3 | s8));
                s9 = (s9 & 1) + (s9 | 1);
            }
            INVALID_ACTION = new Status(new String(iArr4, 0, s9), 7);
            int iUU11 = Bf.UU();
            short s10 = (short) (((~(-19957)) & iUU11) | ((~iUU11) & (-19957)));
            short sUU3 = (short) (Bf.UU() ^ (-22040));
            int[] iArr5 = new int["38&58\u0007jCUZS\u0019\u0011\u0018".length()];
            Xr xr5 = new Xr("38&58\u0007jCUZS\u0019\u0011\u0018");
            short s11 = 0;
            while (xr5.zm()) {
                int iHm5 = xr5.hm();
                AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
                int iBj4 = abstractC0283bUUU5.bj(iHm5);
                int i13 = s11 * sUU3;
                iArr5[s11] = abstractC0283bUUU5.kj(((i13 | s10) & ((~i13) | (~s10))) + iBj4);
                s11 = (s11 & 1) + (s11 | 1);
            }
            JSON_EXCEPTION = new Status(new String(iArr5, 0, s11), 8);
            ERROR = new Status(C0520zr.VU("/\rZ?\"", (short) (Xe.UU() ^ (-21628))), 9);
            $VALUES = $values();
        }

        private Status(String str, int i) {
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v66, types: [int] */
    static {
        String[] strArr = new String[10];
        int iUU = GZ.UU();
        short s = (short) ((iUU | 7087) & ((~iUU) | (~7087)));
        int[] iArr = new int["\u0006&U'\u0019&'\u001d$".length()];
        Xr xr = new Xr("\u0006&U'\u0019&'\u001d$");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s2] = abstractC0283bUUU.kj(s + s2 + abstractC0283bUUU.bj(iHm));
            int i = 1;
            while (i != 0) {
                int i2 = s2 ^ i;
                i = (s2 & i) << 1;
                s2 = i2 == true ? 1 : 0;
            }
        }
        strArr[0] = new String(iArr, 0, s2);
        strArr[1] = C0317gZ.KU("ID", (short) (C0478xe.UU() ^ (-19302)));
        int iUU2 = GZ.UU();
        strArr[2] = C0300eb.QU("\u001dE9JQ|JJFp6>KC8", (short) (((~4863) & iUU2) | ((~iUU2) & 4863)));
        short sUU = (short) (Xe.UU() ^ (-9658));
        int iUU3 = Xe.UU();
        strArr[3] = C0290cX.uU("Lnmef_i\u001c\\]\\]ji", sUU, (short) (((~(-3916)) & iUU3) | ((~iUU3) & (-3916))));
        strArr[4] = C0470xS.kU("3Y_aO]dZSg]dd\u0017]kljn", (short) (C0333iU.UU() ^ 26348));
        int iUU4 = qd.UU();
        short s3 = (short) ((iUU4 | (-2321)) & ((~iUU4) | (~(-2321))));
        short sUU2 = (short) (qd.UU() ^ (-16728));
        int[] iArr2 = new int["Oblemoi`^\u0019mib".length()];
        Xr xr2 = new Xr("Oblemoi`^\u0019mib");
        short s4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            int i3 = s3 + s4;
            while (iBj != 0) {
                int i4 = i3 ^ iBj;
                iBj = (i3 & iBj) << 1;
                i3 = i4;
            }
            int i5 = sUU2;
            while (i5 != 0) {
                int i6 = i3 ^ i5;
                i5 = (i3 & i5) << 1;
                i3 = i6;
            }
            iArr2[s4] = abstractC0283bUUU2.kj(i3);
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s4 ^ i7;
                i7 = (s4 & i7) << 1;
                s4 = i8 == true ? 1 : 0;
            }
        }
        strArr[5] = new String(iArr2, 0, s4);
        int iUU5 = Xe.UU();
        strArr[6] = C0470xS.bU("'.\u007fFTUSW", (short) (((~(-31749)) & iUU5) | ((~iUU5) & (-31749))));
        int iUU6 = ZK.UU();
        short s5 = (short) (((~24207) & iUU6) | ((~iUU6) & 24207));
        short sUU3 = (short) (ZK.UU() ^ 5509);
        int[] iArr3 = new int[")a6VM7\u001ab%ETD5]".length()];
        Xr xr3 = new Xr(")a6VM7\u001ab%ETD5]");
        short s6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            int iBj2 = abstractC0283bUUU3.bj(iHm3);
            int i9 = C0495yd.UU[s6 % C0495yd.UU.length] ^ ((s5 + s5) + (s6 * sUU3));
            while (iBj2 != 0) {
                int i10 = i9 ^ iBj2;
                iBj2 = (i9 & iBj2) << 1;
                i9 = i10;
            }
            iArr3[s6] = abstractC0283bUUU3.kj(i9);
            s6 = (s6 & 1) + (s6 | 1);
        }
        strArr[7] = new String(iArr3, 0, s6);
        int iUU7 = KK.UU();
        strArr[8] = uq.vU("\u001f)\"\"x?IJLP", (short) ((iUU7 | (-15622)) & ((~iUU7) | (~(-15622)))));
        int iUU8 = C0478xe.UU();
        short s7 = (short) (((~(-2141)) & iUU8) | ((~iUU8) & (-2141)));
        int iUU9 = C0478xe.UU();
        strArr[9] = LK.qU("LdN}k", s7, (short) (((~(-28708)) & iUU9) | ((~iUU9) & (-28708))));
        StatusMessages = strArr;
    }

    public PluginResult(Status status) {
        this(status, StatusMessages[status.ordinal()]);
    }

    public PluginResult(Status status, float f) {
        this.keepCallback = false;
        this.status = status.ordinal();
        this.messageType = 3;
        this.encodedMessage = "" + f;
    }

    public PluginResult(Status status, int i) {
        this.keepCallback = false;
        this.status = status.ordinal();
        this.messageType = 3;
        this.encodedMessage = "" + i;
    }

    public PluginResult(Status status, String str) {
        this.keepCallback = false;
        this.status = status.ordinal();
        this.messageType = str == null ? 5 : 1;
        this.strMessage = str;
    }

    public PluginResult(Status status, List<PluginResult> list) {
        this.keepCallback = false;
        this.status = status.ordinal();
        this.messageType = 8;
        this.multipartMessages = list;
    }

    public PluginResult(Status status, JSONArray jSONArray) {
        this.keepCallback = false;
        this.status = status.ordinal();
        this.messageType = 2;
        this.encodedMessage = jSONArray.toString();
    }

    public PluginResult(Status status, JSONObject jSONObject) {
        this.keepCallback = false;
        this.status = status.ordinal();
        this.messageType = 2;
        this.encodedMessage = jSONObject.toString();
    }

    public PluginResult(Status status, boolean z) {
        this.keepCallback = false;
        this.status = status.ordinal();
        this.messageType = 4;
        this.encodedMessage = Boolean.toString(z);
    }

    public PluginResult(Status status, byte[] bArr) {
        this(status, bArr, false);
    }

    public PluginResult(Status status, byte[] bArr, boolean z) {
        this.keepCallback = false;
        this.status = status.ordinal();
        this.messageType = z ? 7 : 6;
        this.encodedMessage = Base64.encodeToString(bArr, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    @Deprecated
    public String getJSONString() {
        int iUU = Xe.UU();
        short s = (short) ((iUU | (-30518)) & ((~iUU) | (~(-30518))));
        int iUU2 = Xe.UU();
        short s2 = (short) ((iUU2 | (-7662)) & ((~iUU2) | (~(-7662))));
        int[] iArr = new int["q\u0019km[oqp 9".length()];
        Xr xr = new Xr("q\u0019km[oqp 9");
        short s3 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[s3] = abstractC0283bUUU.kj((abstractC0283bUUU.bj(iHm) - (s + s3)) - s2);
            s3 = (s3 & 1) + (s3 | 1);
        }
        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s3)).append(this.status);
        int iUU3 = qd.UU();
        StringBuilder sbAppend2 = sbAppend.append(QS.PU("C8\u0003y\u0007\u0006rwt0G", (short) (((~(-7255)) & iUU3) | ((~iUU3) & (-7255))))).append(getMessage());
        int iUU4 = C0478xe.UU();
        short s4 = (short) (((~(-19842)) & iUU4) | ((~iUU4) & (-19842)));
        int[] iArr2 = new int["d!~\u001fh0\\e+]Sn\u001f3pf".length()];
        Xr xr2 = new Xr("d!~\u001fh0\\e+]Sn\u001f3pf");
        short s5 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            int iBj = abstractC0283bUUU2.bj(iHm2);
            short s6 = C0495yd.UU[s5 % C0495yd.UU.length];
            short s7 = s4;
            int i = s4;
            while (i != 0) {
                int i2 = s7 ^ i;
                i = (s7 & i) << 1;
                s7 = i2 == true ? 1 : 0;
            }
            int i3 = s6 ^ ((s7 & s5) + (s7 | s5));
            iArr2[s5] = abstractC0283bUUU2.kj((i3 & iBj) + (i3 | iBj));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s5 ^ i4;
                i4 = (s5 & i4) << 1;
                s5 = i5 == true ? 1 : 0;
            }
        }
        StringBuilder sbAppend3 = sbAppend2.append(new String(iArr2, 0, s5)).append(this.keepCallback);
        int iUU5 = C0478xe.UU();
        short s8 = (short) (((~(-9270)) & iUU5) | ((~iUU5) & (-9270)));
        short sUU = (short) (C0478xe.UU() ^ (-5440));
        int[] iArr3 = new int["\u0006".length()];
        Xr xr3 = new Xr("\u0006");
        int i6 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i6] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - (C0495yd.UU[i6 % C0495yd.UU.length] ^ ((i6 * sUU) + s8)));
            i6++;
        }
        return sbAppend3.append(new String(iArr3, 0, i6)).toString();
    }

    public boolean getKeepCallback() {
        return this.keepCallback;
    }

    public String getMessage() {
        if (this.encodedMessage == null) {
            this.encodedMessage = JSONObject.quote(this.strMessage);
        }
        return this.encodedMessage;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public PluginResult getMultipartMessage(int i) {
        return this.multipartMessages.get(i);
    }

    public int getMultipartMessagesSize() {
        return this.multipartMessages.size();
    }

    public int getStatus() {
        return this.status;
    }

    public String getStrMessage() {
        return this.strMessage;
    }

    public void setKeepCallback(boolean z) {
        this.keepCallback = z;
    }

    @Deprecated
    public String toCallbackString(String str) {
        if (this.status == Status.NO_RESULT.ordinal() && this.keepCallback) {
            return null;
        }
        if (this.status == Status.OK.ordinal() || this.status == Status.NO_RESULT.ordinal()) {
            short sUU = (short) (ZK.UU() ^ 2281);
            int[] iArr = new int["gFYi#d!dBry\u001eHO/[\u0016(\\B\re\u00020G".length()];
            Xr xr = new Xr("gFYi#d!dBry\u001eHO/[\u0016(\\B\re\u00020G");
            int i = 0;
            while (xr.zm()) {
                int iHm = xr.hm();
                AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                int iBj = abstractC0283bUUU.bj(iHm);
                short s = C0495yd.UU[i % C0495yd.UU.length];
                int i2 = (sUU & i) + (sUU | i);
                iArr[i] = abstractC0283bUUU.kj(iBj - ((s | i2) & ((~s) | (~i2))));
                i++;
            }
            StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, i)).append(str);
            int iUU = KK.UU();
            StringBuilder sbAppend2 = sbAppend.append(ServiceConnectionC0361kT.gU("Z^", (short) (((~(-16391)) & iUU) | ((~iUU) & (-16391))))).append(getJSONString());
            int iUU2 = KK.UU();
            short s2 = (short) (((~(-9442)) & iUU2) | ((~iUU2) & (-9442)));
            int[] iArr2 = new int["Sd".length()];
            Xr xr2 = new Xr("Sd");
            int i3 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                int iBj2 = abstractC0283bUUU2.bj(iHm2);
                int i4 = (s2 & s2) + (s2 | s2);
                int i5 = i3;
                while (i5 != 0) {
                    int i6 = i4 ^ i5;
                    i5 = (i4 & i5) << 1;
                    i4 = i6;
                }
                iArr2[i3] = abstractC0283bUUU2.kj((i4 & iBj2) + (i4 | iBj2));
                i3 = (i3 & 1) + (i3 | 1);
            }
            return sbAppend2.append(new String(iArr2, 0, i3)).toString();
        }
        short sUU2 = (short) (ZK.UU() ^ 27972);
        int[] iArr3 = new int["Yfj]iq]+a`lmddgpKyzx|33".length()];
        Xr xr3 = new Xr("Yfj]iq]+a`lmddgpKyzx|33");
        short s3 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[s3] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((sUU2 & s3) + (sUU2 | s3)));
            int i7 = 1;
            while (i7 != 0) {
                int i8 = s3 ^ i7;
                i7 = (s3 & i7) << 1;
                s3 = i8 == true ? 1 : 0;
            }
        }
        StringBuilder sbAppend3 = new StringBuilder(new String(iArr3, 0, s3)).append(str);
        short sUU3 = (short) (ZK.UU() ^ 5363);
        short sUU4 = (short) (ZK.UU() ^ 26913);
        int[] iArr4 = new int["lrg".length()];
        Xr xr4 = new Xr("lrg");
        int i9 = 0;
        while (xr4.zm()) {
            int iHm4 = xr4.hm();
            AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
            iArr4[i9] = abstractC0283bUUU4.kj((abstractC0283bUUU4.bj(iHm4) - (sUU3 + i9)) + sUU4);
            i9++;
        }
        StringBuilder sbAppend4 = sbAppend3.append(new String(iArr4, 0, i9)).append(getJSONString());
        int iUU3 = Bf.UU();
        short s4 = (short) ((iUU3 | (-4409)) & ((~iUU3) | (~(-4409))));
        int iUU4 = Bf.UU();
        short s5 = (short) (((~(-22936)) & iUU4) | ((~iUU4) & (-22936)));
        int[] iArr5 = new int["8y".length()];
        Xr xr5 = new Xr("8y");
        short s6 = 0;
        while (xr5.zm()) {
            int iHm5 = xr5.hm();
            AbstractC0283bU abstractC0283bUUU5 = AbstractC0283bU.UU(iHm5);
            int iBj3 = abstractC0283bUUU5.bj(iHm5);
            int i10 = s6 * s5;
            iArr5[s6] = abstractC0283bUUU5.kj(((i10 | s4) & ((~i10) | (~s4))) + iBj3);
            int i11 = 1;
            while (i11 != 0) {
                int i12 = s6 ^ i11;
                i11 = (s6 & i11) << 1;
                s6 = i12 == true ? 1 : 0;
            }
        }
        return sbAppend4.append(new String(iArr5, 0, s6)).toString();
    }

    @Deprecated
    public String toErrorCallbackString(String str) {
        short sUU = (short) (C0478xe.UU() ^ (-24880));
        int[] iArr = new int["Zgk^jr^,RQ]^UUXaLz{y}44".length()];
        Xr xr = new Xr("Zgk^jr^,RQ]^UUXaLz{y}44");
        short s = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = sUU ^ s;
            iArr[s] = abstractC0283bUUU.kj((i & iBj) + (i | iBj));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s ^ i2;
                i2 = (s & i2) << 1;
                s = i3 == true ? 1 : 0;
            }
        }
        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s)).append(str);
        short sUU2 = (short) (KK.UU() ^ (-29709));
        int iUU = KK.UU();
        short s2 = (short) (((~(-4231)) & iUU) | ((~iUU) & (-4231)));
        int[] iArr2 = new int["dh[".length()];
        Xr xr2 = new Xr("dh[");
        int i4 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i4] = abstractC0283bUUU2.kj((((sUU2 & i4) + (sUU2 | i4)) + abstractC0283bUUU2.bj(iHm2)) - s2);
            i4++;
        }
        StringBuilder sbAppend2 = sbAppend.append(new String(iArr2, 0, i4)).append(getJSONString());
        int iUU2 = C0333iU.UU();
        short s3 = (short) (((~29814) & iUU2) | ((~iUU2) & 29814));
        int[] iArr3 = new int["\u0010#".length()];
        Xr xr3 = new Xr("\u0010#");
        int i5 = 0;
        while (xr3.zm()) {
            int iHm3 = xr3.hm();
            AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
            iArr3[i5] = abstractC0283bUUU3.kj(abstractC0283bUUU3.bj(iHm3) - ((((s3 & s3) + (s3 | s3)) + s3) + i5));
            i5 = (i5 & 1) + (i5 | 1);
        }
        return sbAppend2.append(new String(iArr3, 0, i5)).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [int] */
    @Deprecated
    public String toSuccessCallbackString(String str) {
        int iUU = qd.UU();
        short s = (short) (((~(-6334)) & iUU) | ((~iUU) & (-6334)));
        short sUU = (short) (qd.UU() ^ (-14703));
        int[] iArr = new int["\u0013\u001e \u0011\u001b!\u000bV\u000b\b\u0012\u0011\u0006\u0004\u0005\fr\u0014\u0001\u007f\u0001\u000e\r@>".length()];
        Xr xr = new Xr("\u0013\u001e \u0011\u001b!\u000bV\u000b\b\u0012\u0011\u0006\u0004\u0005\fr\u0014\u0001\u007f\u0001\u000e\r@>");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = (s & s2) + (s | s2);
            iArr[s2] = abstractC0283bUUU.kj((i & iBj) + (i | iBj) + sUU);
            s2 = (s2 & 1) + (s2 | 1);
        }
        StringBuilder sbAppend = new StringBuilder(new String(iArr, 0, s2)).append(str);
        int iUU2 = KK.UU();
        short s3 = (short) (((~(-10107)) & iUU2) | ((~iUU2) & (-10107)));
        int[] iArr2 = new int["pv".length()];
        Xr xr2 = new Xr("pv");
        int i2 = 0;
        while (xr2.zm()) {
            int iHm2 = xr2.hm();
            AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
            iArr2[i2] = abstractC0283bUUU2.kj(abstractC0283bUUU2.bj(iHm2) - (((s3 & s3) + (s3 | s3)) + i2));
            i2++;
        }
        StringBuilder sbAppend2 = sbAppend.append(new String(iArr2, 0, i2)).append(getJSONString());
        int iUU3 = Bf.UU();
        short s4 = (short) ((iUU3 | (-14927)) & ((~iUU3) | (~(-14927))));
        int iUU4 = Bf.UU();
        return sbAppend2.append(XW.jU(".\u000b", s4, (short) ((iUU4 | (-28664)) & ((~iUU4) | (~(-28664)))))).toString();
    }
}
