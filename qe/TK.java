package qe;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class TK implements Enumeration {
    public HashSet<String> UU;
    public Iterator<String> bU;

    public TK() {
        int iUU = Bf.UU();
        int i = ((~(-1185741787)) & iUU) | ((~iUU) & (-1185741787));
        int iUU2 = KK.UU();
        short s = (short) ((iUU2 | i) & ((~iUU2) | (~i)));
        int[] iArr = new int["mEP`tV-5\u0014\u001b\u0016/n".length()];
        Xr xr = new Xr("mEP`tV-5\u0014\u001b\u0016/n");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = C0495yd.UU[i2 % C0495yd.UU.length];
            short s3 = s;
            int i3 = i2;
            while (i3 != 0) {
                int i4 = s3 ^ i3;
                i3 = (s3 & i3) << 1;
                s3 = i4 == true ? 1 : 0;
            }
            iArr[i2] = abstractC0283bUUU.kj(iBj - ((s2 | s3) & ((~s2) | (~s3))));
            i2 = (i2 & 1) + (i2 | 1);
        }
        KT(new String(iArr, 0, i2));
    }

    public TK(String str) {
        KT(str);
    }

    public static void UU(Throwable th) throws Throwable {
        throw th;
    }

    public void KT(String str) {
        this.UU = new HashSet<>();
        try {
            FileReader fileReader = new FileReader(new File(str));
            try {
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        int i = ((~(-1016941351)) & 1016941318) | ((~1016941318) & (-1016941351));
                        int iUU = Bf.UU();
                        String[] strArrSplit = line.split(ServiceConnectionC0361kT.gU("\u0002\u0018N", (short) (((~i) & iUU) | ((~iUU) & i))));
                        if (strArrSplit.length >= (928004495 ^ 928004487)) {
                            int i2 = ((~1051109398) & 1051109393) | ((~1051109393) & 1051109398);
                            String str2 = strArrSplit[i2];
                            int i3 = (1158560975 | 155101367) & ((~1158560975) | (~155101367));
                            if (str2.startsWith(C0317gZ.KU("u", (short) (qd.UU() ^ ((i3 | (-1278267426)) & ((~i3) | (~(-1278267426)))))))) {
                                this.UU.add(strArrSplit[i2].substring(1));
                            }
                        }
                    } finally {
                    }
                }
                bufferedReader.close();
                fileReader.close();
            } finally {
            }
        } catch (Throwable th) {
        }
        this.bU = this.UU.iterator();
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.bU.hasNext();
    }

    @Override // java.util.Enumeration
    /* renamed from: kT, reason: merged with bridge method [inline-methods] */
    public String nextElement() {
        return this.bU.next();
    }
}
