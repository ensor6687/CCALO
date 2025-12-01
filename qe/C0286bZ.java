package qe;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;

/* renamed from: qe.bZ, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0286bZ implements Enumeration {
    private final Iterator<PackageInfo> UU;

    public C0286bZ(Context context) {
        this.UU = Xd.UU(context).iterator();
    }

    public static ArrayList kU(String[] strArr) {
        long jGU = qd.gU();
        long j = ((~(-8623048331918727666L)) & 1288404567463262747L) | ((~1288404567463262747L) & (-8623048331918727666L));
        return C0261Vw.gU(strArr, ((~j) & jGU) | ((~jGU) & j));
    }

    @Override // java.util.Enumeration
    /* renamed from: Kj, reason: merged with bridge method [inline-methods] */
    public String nextElement() {
        return this.UU.next().packageName;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.UU.hasNext();
    }
}
