package qe;

import androidx.constraintlayout.widget.ConstraintLayout;

/* renamed from: qe.iU, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0333iU {
    private static long bU = 5781884288615267608L;
    private static long kU = 6927750347068789437L;
    private static long GU = 2560083462617932536L;
    private static long ze = 7827463838953863115L;
    private static long Xe = 6781725909457464948L;
    private static long ue = 2208435334905543708L;

    /* renamed from: qe, reason: collision with root package name */
    private static long f256qe = 7729580426077511428L;
    private static long UZ = 1909106030755491423L;
    private static long ZZ = 7333042956685239716L;
    private static long bZ = 9034173252597196898L;
    private static long gU = 4046067273489627148L;
    private static long KU = 7184299228617906850L;
    private static long PU = 1278140398925741320L;
    private static long vU = 3800071624244725083L;
    private static long VU = 5787977214965048441L;
    private static long QU = 1141789461374924880L;
    private static long xU = 5120381037003853544L;
    private static long XU = 7564103332862735697L;
    private static long uU = 4154215215330507503L;
    private static long BU = 6417297295014261678L;
    private static long qU = 3156425596662070060L;
    private static long pU = 4139987516920998742L;
    private static long JU = 6028854502416161549L;
    private static long jU = 5675325715780154057L;
    private static long IU = 4055087109397596945L;
    private static long iU = 3539264415750968744L;
    private static long Ue = 860296276375637443L;
    private static long Ze = 1914523389897839620L;
    private static long ke = 418358623318606207L;
    private static long Ke = 4290924959010162169L;
    private static long Qe = 7748846533939945215L;
    private static long xe = 7353555667497527089L;
    private static volatile boolean dZ = false;
    private static long kZ = 32;
    private static int UU = 0;
    private static final Object rZ = new Object();

    private static int KU(int i, int i2) {
        return (i2 >>> i) ^ i2;
    }

    public static long PU() {
        if (!dZ) {
            synchronized (rZ) {
                if (!dZ) {
                    try {
                        kZ = Class.forName("4${").hashCode();
                    } catch (Exception e) {
                        for (long j = 4756; j < 4766; j = (j & 1) + (j | 1)) {
                            kZ = vU();
                        }
                        dZ = true;
                    }
                }
            }
        }
        return kZ;
    }

    public static int UU() {
        if (!dZ) {
            synchronized (rZ) {
                if (!dZ) {
                    try {
                        int iHashCode = Class.forName("%%=").hashCode();
                        kZ = (iHashCode & 1) + (iHashCode | 1);
                    } catch (Exception e) {
                        for (long j = 456; j < 466; j = (j & 1) + (j | 1)) {
                            kZ = vU();
                        }
                        dZ = true;
                    }
                }
            }
        }
        return (int) kZ;
    }

    private static void VU(int i, int i2) {
        switch (i) {
            case 0:
                bU = i2;
                break;
            case 1:
                kU = i2;
                break;
            case 2:
                GU = i2;
                break;
            case 3:
                ze = i2;
                break;
            case 4:
                Xe = i2;
                break;
            case 5:
                ue = i2;
                break;
            case 6:
                f256qe = i2;
                break;
            case 7:
                UZ = i2;
                break;
            case 8:
                ZZ = i2;
                break;
            case 9:
                bZ = i2;
                break;
            case 10:
                gU = i2;
                break;
            case 11:
                KU = i2;
                break;
            case 12:
                PU = i2;
                break;
            case 13:
                vU = i2;
                break;
            case 14:
                VU = i2;
                break;
            case 15:
                QU = i2;
                break;
            case 16:
                xU = i2;
                break;
            case 17:
                XU = i2;
                break;
            case 18:
                uU = i2;
                break;
            case 19:
                BU = i2;
                break;
            case 20:
                qU = i2;
                break;
            case 21:
                pU = i2;
                break;
            case 22:
                JU = i2;
                break;
            case 23:
                jU = i2;
                break;
            case 24:
                IU = i2;
                break;
            case 25:
                iU = i2;
                break;
            case 26:
                Ue = i2;
                break;
            case 27:
                Ze = i2;
                break;
            case 28:
                ke = i2;
                break;
            case 29:
                Ke = i2;
                break;
            case 30:
                Qe = i2;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                xe = i2;
                break;
        }
    }

    private static int bU() {
        int i = UU;
        int i2 = 31;
        while (i2 != 0) {
            int i3 = i ^ i2;
            i2 = (i & i2) << 1;
            i = i3;
        }
        int iKU = kU(i & 31);
        int iKU2 = kU(UU);
        int i4 = UU;
        int i5 = 3;
        while (i5 != 0) {
            int i6 = i4 ^ i5;
            i5 = (i4 & i5) << 1;
            i4 = i6;
        }
        int iKU3 = iKU2 ^ KU(8, kU((i4 + 31) - (i4 | 31)));
        int iGU = gU(-19, kU((-1) - (((-1) - (UU + 24)) | ((-1) - 31)))) ^ gU(-14, kU((-1) - (((-1) - (UU + 10)) | ((-1) - 31))));
        VU(UU, iKU3 ^ iGU);
        int i7 = UU;
        int i8 = 31;
        while (i8 != 0) {
            int i9 = i7 ^ i8;
            i8 = (i7 & i8) << 1;
            i7 = i9;
        }
        int iGU2 = gU(-11, iKU) ^ gU(-7, iKU3);
        int iGU3 = gU(-13, iGU);
        VU(i7 & 31, (iGU2 | iGU3) & ((~iGU2) | (~iGU3)));
        int i10 = UU;
        UU = ((i10 & 31) + (i10 | 31)) & 31;
        if (C0333iU.class.isMemberClass()) {
            VU(UU, iKU | iGU);
        }
        return kU(UU);
    }

    private static int gU(int i, int i2) {
        int i3 = i2 << (-i);
        return ((~i2) & i3) | ((~i3) & i2);
    }

    private static int kU(int i) {
        switch (i) {
            case 0:
                return (int) bU;
            case 1:
                return (int) kU;
            case 2:
                return (int) GU;
            case 3:
                return (int) ze;
            case 4:
                return (int) Xe;
            case 5:
                return (int) ue;
            case 6:
                return (int) f256qe;
            case 7:
                return (int) UZ;
            case 8:
                return (int) ZZ;
            case 9:
                return (int) bZ;
            case 10:
                return (int) gU;
            case 11:
                return (int) KU;
            case 12:
                return (int) PU;
            case 13:
                return (int) vU;
            case 14:
                return (int) VU;
            case 15:
                return (int) QU;
            case 16:
                return (int) xU;
            case 17:
                return (int) XU;
            case 18:
                return (int) uU;
            case 19:
                return (int) BU;
            case 20:
                return (int) qU;
            case 21:
                return (int) pU;
            case 22:
                return (int) JU;
            case 23:
                return (int) jU;
            case 24:
                return (int) IU;
            case 25:
                return (int) iU;
            case 26:
                return (int) Ue;
            case 27:
                return (int) Ze;
            case 28:
                return (int) ke;
            case 29:
                return (int) Ke;
            case 30:
                return (int) Qe;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                return (int) xe;
            default:
                return 0;
        }
    }

    private static long vU() {
        return (bU() << 32) | (bU() & 4294967295L);
    }
}
