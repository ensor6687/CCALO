package com.ibm.tw.gbs.ixtein.plugin;

import com.ibm.tw.gbs.ixtein.IXActionReceiver;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class o {
    public static o e = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f27a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    public static void b(final IXActionReceiver iXActionReceiver, final l lVar) {
        new Thread(new Runnable() { // from class: com.ibm.tw.gbs.ixtein.plugin.o$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                o.a(iXActionReceiver, lVar);
            }
        }).start();
    }

    public final synchronized ArrayList a() {
        return new ArrayList(this.b);
    }

    public static void a(IXActionReceiver iXActionReceiver, l lVar) {
        iXActionReceiver.onActionReceived(lVar.f24a, lVar.b);
    }
}
