package qe;

import java.io.File;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* renamed from: qe.gZ, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0317gZ implements Enumeration {
    public Iterator<String> UU;
    public List<String> bU;

    public C0317gZ(String str) {
        this.bU = new ArrayList();
        File file = new File(str);
        if (file.exists()) {
            UU(file, false);
        }
        this.UU = this.bU.iterator();
    }

    public C0317gZ(String str, boolean z) {
        this.bU = new ArrayList();
        File file = new File(str);
        if (file.exists()) {
            UU(file, z);
        }
        this.UU = this.bU.iterator();
    }

    public C0317gZ(List<String> list) {
        this.bU = new ArrayList();
        this.bU = list;
        this.UU = list.iterator();
    }

    public static String KU(String str, short s) {
        int[] iArr = new int[str.length()];
        Xr xr = new Xr(str);
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s3 = s;
            int i = s;
            while (i != 0) {
                int i2 = s3 ^ i;
                i = (s3 & i) << 1;
                s3 = i2 == true ? 1 : 0;
            }
            int i3 = (s3 & s2) + (s3 | s2);
            iArr[s2] = abstractC0283bUUU.kj((i3 & iBj) + (i3 | iBj));
            int i4 = 1;
            while (i4 != 0) {
                int i5 = s2 ^ i4;
                i4 = (s2 & i4) << 1;
                s2 = i5 == true ? 1 : 0;
            }
        }
        return new String(iArr, 0, s2);
    }

    private void UU(File file, boolean z) {
        this.bU.add(file.getAbsolutePath());
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (!file2.isDirectory()) {
                this.bU.add(file2.getAbsolutePath());
            } else if (z) {
                UU(file2, true);
            }
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.UU.hasNext();
    }

    @Override // java.util.Enumeration
    /* renamed from: oY, reason: merged with bridge method [inline-methods] */
    public String nextElement() {
        return this.UU.next();
    }
}
