package com.twca.twid;

import android.content.Context;
import android.database.SQLException;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.twca.twid.client.TwidBrowserClient;
import com.twca.twid.client.TwidCrypto;
import com.twca.twid.config.a;
import com.twca.twid.config.e;
import com.twca.twid.config.f;
import com.twca.twid.core.R;
import com.twca.twid.data.entity.i;
import com.twca.twid.data.entity.j;
import com.twca.twid.data.g;
import com.twca.twid.data.type.b;
import com.twca.twid.util.c;
import com.twca.twid.util.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class TwidWebCrypto {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f80a = LoggerFactory.getLogger((Class<?>) TwidWebCrypto.class);
    public static j b = null;

    public static f a() {
        f fVar;
        synchronized (e.class) {
            fVar = e.b;
        }
        return fVar;
    }

    public static void clearPwdCache() {
        m.f204a.post(new c.a());
    }

    public static synchronized void initDeviceBound(Context context) {
        try {
            g gVar = ((a) a()).e.get();
            if (gVar.f190a.b(2)) {
                gVar.a();
            }
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                gVar.f190a.b(1);
            }
        } catch (Exception e) {
            f80a.error("", (Throwable) e);
        }
    }

    public static synchronized void initWeb(Context context, long j, String str, String str2, String str3) {
        a(context, j, str, str2, str3, null);
    }

    public static synchronized void initWeb(Context context, String str, String str2, String str3) {
        a(context, context.getResources().getInteger(R.integer.twid_setting_webview_default_web_sn), str, str2, str3, null);
    }

    public static synchronized void initWeb(Context context, String str, String str2, String str3, String str4) {
        a(context, context.getResources().getInteger(R.integer.twid_setting_webview_default_web_sn), str, str2, str3, str4);
    }

    public static synchronized void initWebData(Context context, long j, String str, String str2) {
        Logger logger = f80a;
        logger.info("insert webview default web data. webSn: {}", Long.valueOf(j));
        g gVar = ((a) a()).e.get();
        List listEmptyList = Collections.emptyList();
        ArrayList arrayList = new ArrayList();
        i iVar = new i();
        iVar.f188a = j;
        iVar.b = "";
        iVar.c = str2;
        iVar.d = str2;
        iVar.e = str;
        boolean z = true;
        iVar.f = 1;
        iVar.g = 1;
        iVar.h = b.a("");
        iVar.i = b.a("");
        iVar.j = "";
        iVar.k = "";
        iVar.l = "*";
        iVar.m = 1;
        iVar.n = "";
        boolean z2 = false;
        iVar.o = 0;
        iVar.p = 1;
        iVar.q = 0;
        iVar.r = 0;
        iVar.s = 1;
        arrayList.add(iVar);
        if (j == 1) {
            try {
                logger.info("web to add: {}", iVar);
                gVar.getClass();
                Logger logger2 = g.f;
                logger2.debug("updateAppLists (transaction)");
                gVar.d.beginTransaction();
                try {
                    try {
                        if (gVar.b(listEmptyList) && gVar.a(arrayList)) {
                            logger2.debug("updateAppLists succeeded, commit");
                            gVar.d.setTransactionSuccessful();
                            b = gVar.a(j);
                            z2 = z;
                        } else {
                            gVar.d.endTransaction();
                            z = false;
                            b = gVar.a(j);
                            z2 = z;
                        }
                    } finally {
                        gVar.d.endTransaction();
                    }
                } catch (SQLException e) {
                    throw new com.twca.twid.data.b("updateAppLists error", e);
                }
            } catch (com.twca.twid.data.b e2) {
                f80a.error("", (Throwable) e2);
            }
        } else {
            b = gVar.a(j);
            z2 = z;
        }
        if (!z2) {
            throw new TwidRuntimeException("failed to insert webview default web data");
        }
    }

    public static synchronized boolean isInitialized() {
        return a() != null;
    }

    public static synchronized TwidBrowserClient newTwidBrowserClient() {
        TwidBrowserClient twidBrowserClient;
        if (a() == null) {
            throw new IllegalStateException("not initialized");
        }
        a aVar = (a) a();
        aVar.getClass();
        twidBrowserClient = new TwidBrowserClient();
        twidBrowserClient.f94a = aVar.g.get();
        twidBrowserClient.b = aVar.h.get();
        twidBrowserClient.c = aVar.b.get();
        twidBrowserClient.d = aVar.i.get();
        twidBrowserClient.e = aVar.j.get();
        twidBrowserClient.f = aVar.k.get();
        twidBrowserClient.g = aVar.l.get();
        twidBrowserClient.h = aVar.a();
        twidBrowserClient.setWebInfo(b);
        return twidBrowserClient;
    }

    public static synchronized TwidCrypto newTwidCrypto() {
        if (a() == null) {
            throw new IllegalStateException("not initialized");
        }
        return ((a) a()).a();
    }

    public static synchronized void a(Context context, long j, String str, String str2, String str3, String str4) {
        if (context == null) {
            throw new IllegalArgumentException("context is required");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("comNo is required");
        }
        if (str2 == null) {
            str2 = "";
        }
        e.a(context);
        initWebData(context, j, str, str2);
        if (!TextUtils.isEmpty(str3)) {
            ((a) a()).b.get().b(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            ((a) a()).b.get().a(str4);
        }
        initDeviceBound(context);
    }
}
