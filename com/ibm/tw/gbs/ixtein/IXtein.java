package com.ibm.tw.gbs.ixtein;

import android.app.Activity;
import android.os.Build;
import com.ibm.tw.gbs.ixtein.plugin.m;
import com.ibm.tw.gbs.ixtein.plugin.o;
import com.ibm.tw.gbs.ixtein.plugin.z;
import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class IXtein {
    public static IXtein d = null;

    /* renamed from: a, reason: collision with root package name */
    public final z f15a;
    public final Activity b;
    public final MainPlugin c;

    public IXtein(Activity activity, MainPlugin mainPlugin, z zVar) {
        this.b = activity;
        this.c = mainPlugin;
        this.f15a = zVar;
    }

    public static IXtein getInstance() {
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addActionReceiver(com.ibm.tw.gbs.ixtein.IXActionReceiver r7) {
        /*
            r6 = this;
            com.ibm.tw.gbs.ixtein.plugin.o r0 = com.ibm.tw.gbs.ixtein.plugin.o.e
            if (r0 != 0) goto Lb
            com.ibm.tw.gbs.ixtein.plugin.o r0 = new com.ibm.tw.gbs.ixtein.plugin.o
            r0.<init>()
            com.ibm.tw.gbs.ixtein.plugin.o.e = r0
        Lb:
            com.ibm.tw.gbs.ixtein.plugin.o r5 = com.ibm.tw.gbs.ixtein.plugin.o.e
            monitor-enter(r5)
            com.ibm.tw.gbs.ixtein.plugin.m r4 = new com.ibm.tw.gbs.ixtein.plugin.m     // Catch: java.lang.Throwable -> L51
            r0 = 0
            r4.<init>(r7, r0)     // Catch: java.lang.Throwable -> L51
            java.util.ArrayList r0 = r5.b     // Catch: java.lang.Throwable -> L51
            r0.add(r4)     // Catch: java.lang.Throwable -> L51
            java.util.ArrayList r0 = r5.d     // Catch: java.lang.Throwable -> L51
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L51
        L1f:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L4f
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L51
            com.ibm.tw.gbs.ixtein.plugin.l r2 = (com.ibm.tw.gbs.ixtein.plugin.l) r2     // Catch: java.lang.Throwable -> L51
            com.ibm.tw.gbs.ixtein.IXActionReceiver r0 = r4.f25a     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L31
            if (r2 != 0) goto L35
        L31:
            r0 = 0
        L32:
            if (r0 == 0) goto L1f
            goto L46
        L35:
            java.lang.String r1 = r4.b     // Catch: java.lang.Throwable -> L51
            java.lang.String r0 = r2.c     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L3f
            if (r0 != 0) goto L3f
            r0 = 1
            goto L32
        L3f:
            if (r1 == 0) goto L31
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L51
            goto L32
        L46:
            r3.remove()     // Catch: java.lang.Throwable -> L51
            com.ibm.tw.gbs.ixtein.IXActionReceiver r0 = r4.f25a     // Catch: java.lang.Throwable -> L51
            com.ibm.tw.gbs.ixtein.plugin.o.b(r0, r2)     // Catch: java.lang.Throwable -> L51
            goto L1f
        L4f:
            monitor-exit(r5)
            return
        L51:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibm.tw.gbs.ixtein.IXtein.addActionReceiver(com.ibm.tw.gbs.ixtein.IXActionReceiver):void");
    }

    public String getMainPageUrl() {
        return this.c.getMainPageUrl();
    }

    public void removeActionReceiver(IXActionReceiver iXActionReceiver) {
        if (o.e == null) {
            o.e = new o();
        }
        o oVar = o.e;
        synchronized (oVar) {
            Iterator it2 = oVar.b.iterator();
            while (it2.hasNext()) {
                if (((m) it2.next()).f25a == iXActionReceiver) {
                    it2.remove();
                }
            }
        }
    }

    public void startListenScreenshot() {
        if (Build.VERSION.SDK_INT < 29) {
            this.f15a.a(this.b);
        }
    }

    public void stopListenScreenshot() {
        if (Build.VERSION.SDK_INT < 29) {
            this.f15a.c();
        }
    }
}
