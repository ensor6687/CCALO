package com.twca.twid.client;

import com.twca.twid.client.TwidBrowserClient;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f138a;
    public final /* synthetic */ TwidBrowserClient b;

    public h(TwidBrowserClient twidBrowserClient, String str) {
        this.b = twidBrowserClient;
        this.f138a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TwidBrowserClient twidBrowserClient = this.b;
        TwidBrowserClient.OnExitWebviewListener onExitWebviewListener = twidBrowserClient.q;
        if (onExitWebviewListener instanceof TwidBrowserClient.OnExitWebviewListener2) {
            ((TwidBrowserClient.OnExitWebviewListener2) onExitWebviewListener).onExitWebview(twidBrowserClient, twidBrowserClient.j, this.f138a);
        } else {
            onExitWebviewListener.onExitWebview(twidBrowserClient, twidBrowserClient.j);
        }
    }
}
