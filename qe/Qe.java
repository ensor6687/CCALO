package qe;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Qe {
    private RandomAccessFile UU;
    private boolean bU;
    private boolean kU;

    private long KU(long j) {
        long jBU = bU((int) j);
        int iUU = Xe.UU();
        int i = ((~(-430314943)) & iUU) | ((~iUU) & (-430314943));
        long j2 = jBU << i;
        long jBU2 = bU((int) (j >>> i));
        long jBU3 = C0478xe.bU();
        long j3 = jBU2 & (((~(-5144850257926219464L)) & jBU3) | ((~jBU3) & (-5144850257926219464L)));
        return (j2 + j3) - (j2 & j3);
    }

    private short PU() throws IOException {
        short s = this.UU.readShort();
        return !this.kU ? vU(s) : s;
    }

    private byte[] QU(int i) throws IOException {
        byte[] bArr = new byte[i];
        this.UU.read(bArr);
        return bArr;
    }

    private int UU() throws IOException {
        int i = this.UU.readInt();
        return !this.kU ? bU(i) : i;
    }

    private boolean VU() throws IOException {
        int i = (672515296 | 672515300) & ((~672515296) | (~672515300));
        byte[] bArr = new byte[i];
        if (this.UU.read(bArr) != i) {
            return false;
        }
        byte b = bArr[0];
        int iUU = ZK.UU();
        if (b != (((~1651574930) & iUU) | ((~iUU) & 1651574930))) {
            return false;
        }
        byte b2 = bArr[1];
        int iUU2 = KK.UU();
        return b2 == ((iUU2 | 377004589) & ((~iUU2) | (~377004589))) && bArr[(1421088459 | 1421088457) & ((~1421088459) | (~1421088457))] == ((1180969464 | 1180969396) & ((~1180969464) | (~1180969396))) && bArr[((1673264923 | 128775402) & ((~1673264923) | (~128775402))) ^ 1679231986] == (qd.UU() ^ 609673147);
    }

    private int bU(int i) {
        int iVU = vU((short) i) << 16;
        short sVU = vU((short) (i >>> 16));
        int iUU = ZK.UU() ^ ((315622598 | 1889661908) & ((~315622598) | (~1889661908)));
        return (-1) - (((-1) - iVU) & ((-1) - ((sVU + iUU) - (sVU | iUU))));
    }

    private long gU() throws IOException {
        return this.bU ? kU() : UU();
    }

    private long kU() throws IOException {
        long j = this.UU.readLong();
        return !this.kU ? KU(j) : j;
    }

    private short vU(short s) {
        int i = s >>> 8;
        return (short) ((-1) - (((-1) - (s << 8)) & ((-1) - ((i + 255) - (i | 255)))));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    public int AO(File file, XZ[] xzArr) {
        QZ qz;
        try {
            try {
                qz = new QZ(file);
                try {
                    this.UU = qz;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
            }
        } catch (Throwable th3) {
        }
        if (!VU()) {
            qz.close();
            this.UU = null;
            return -1;
        }
        int i = this.UU.read();
        int i2 = ((~448102344) & 1281377037) | ((~1281377037) & 448102344);
        int i3 = ((~1456815303) & i2) | ((~i2) & 1456815303);
        this.bU = i == i3;
        this.kU = this.UU.read() == i3;
        if (this.UU.read() != 1) {
            qz.close();
            this.UU = null;
            return -1;
        }
        this.UU.read();
        QU(1369547433 ^ 1369547425);
        PU();
        PU();
        QU((((~268682734) & 523692725) | ((~523692725) & 268682734)) ^ 255143775);
        gU();
        gU();
        long jGU = gU();
        UU();
        PU();
        PU();
        PU();
        PU();
        short sPU = PU();
        short sPU2 = PU();
        this.UU.seek(jGU);
        TreeMap treeMap = new TreeMap();
        short s = 0;
        while (s < sPU) {
            UU();
            int iUU = UU();
            gU();
            gU();
            long jGU2 = gU();
            long jGU3 = gU();
            UU();
            UU();
            gU();
            gU();
            if (iUU == ((663875405 | 663875406) & ((~663875405) | (~663875406))) && s != sPU2) {
                treeMap.put(Long.valueOf(jGU2), Long.valueOf(jGU3));
            }
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s ^ i4;
                i4 = (s & i4) << 1;
                s = i5 == true ? 1 : 0;
            }
        }
        int[][] iArrGU = xf.gU(xzArr);
        for (Map.Entry entry : treeMap.entrySet()) {
            long filePointer = this.UU.getFilePointer();
            this.UU.seek(((Long) entry.getKey()).longValue());
            try {
                int iBU = C0426rK.bU(this.UU, xzArr, iArrGU, ((Long) entry.getValue()).longValue());
                if (iBU != ((1486259832 | (-1486259833)) & ((~1486259832) | (~(-1486259833))))) {
                    qz.close();
                    this.UU = null;
                    return iBU;
                }
                this.UU.seek(filePointer);
            } catch (Throwable th4) {
                th = th4;
                try {
                    qz.close();
                } catch (Throwable th5) {
                    th.addSuppressed(th5);
                }
                throw th;
            }
        }
        qz.close();
        this.UU = null;
        return (60724895 | (-60724896)) & ((~60724895) | (~(-60724896)));
    }
}
