package com.twca.twid.config;

import android.content.Context;
import android.content.pm.PackageManager;
import com.twca.twid.core.R;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class h implements g {
    public static final Logger f = LoggerFactory.getLogger((Class<?>) h.class);

    /* renamed from: a, reason: collision with root package name */
    public String f159a;
    public String b;
    public String c;
    public String d;
    public int e;

    @Inject
    public h(Context context) {
        a(context);
    }

    @Override // com.twca.twid.config.g
    public final String a() {
        return this.b;
    }

    public final void a(Context context) {
        try {
            this.f159a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            this.b = "3.6.3.0";
            this.c = context.getString(R.string.twid_app_vendor_code);
            this.d = context.getString(R.string.twid_app_server_auth_code);
            this.e = context.getResources().getInteger(R.integer.twid_setting_cert_pw_length_min);
            Logger logger = f;
            logger.info("System Info: ");
            logger.info("\tVERSION NAME: {}", this.f159a);
            logger.info("\tWEBVIEW VERSION NAME: {}", this.b);
            logger.info("\tVENDOR CODE: {}", this.c);
            logger.info("\tCERT PW LENGTH MIN: {}", Integer.valueOf(this.e));
        } catch (PackageManager.NameNotFoundException e) {
            throw new AssertionError("Could not getV1 package name: " + e);
        }
    }

    @Override // com.twca.twid.config.g
    public final void a(String str) {
        this.d = str;
    }

    @Override // com.twca.twid.config.g
    public final String b() {
        return this.d;
    }

    @Override // com.twca.twid.config.g
    public final void b(String str) {
        this.c = str;
        f.info("change VENDOR CODE: {}", str);
    }

    @Override // com.twca.twid.config.g
    public final String c() {
        return this.c;
    }

    @Override // com.twca.twid.config.g
    public final void d() {
    }

    @Override // com.twca.twid.config.g
    public final int e() {
        return this.e;
    }

    @Override // com.twca.twid.config.g
    public final void f() {
    }

    @Override // com.twca.twid.config.g
    public final void g() {
    }
}
