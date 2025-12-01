package com.twca.twid.data.entity;

import java.util.Locale;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public long f186a;
    public String b;
    public String c;
    public int d;
    public boolean e;
    public String f;
    public String g;
    public String h;
    public String i;
    public int j = -1;
    public boolean k;
    public int l;
    public String m;
    public int n;
    public String o;
    public String p;

    public final boolean a() {
        return this.l > 0;
    }

    public final String toString() {
        return String.format(Locale.TAIWAN, "TempKey[sn=%s, ubn=%s, userId=%s, keyHash=%s, keyStore=%s, keyLabel=%s, pwdSet=%s]", Long.valueOf(this.f186a), this.b, this.c, this.g, Integer.valueOf(this.n), this.o, Boolean.valueOf(this.e));
    }
}
