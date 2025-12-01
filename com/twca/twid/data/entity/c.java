package com.twca.twid.data.entity;

import java.util.Date;
import java.util.Locale;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c {
    public int A;
    public boolean C;
    public Date D;
    public byte[] F;
    public String G;
    public long H;
    public int I;
    public String J;
    public String K;
    public String b;
    public String d;
    public String e;
    public String f;
    public String g;
    public boolean j;
    public String k;
    public String o;
    public String p;
    public Date q;
    public Date r;
    public String s;
    public String t;
    public String u;
    public boolean w;
    public String x;
    public String y;
    public byte[] z;

    /* renamed from: a, reason: collision with root package name */
    public long f185a = -1;
    public int c = -1;
    public int h = -1;
    public long i = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int v = -1;
    public int B = -1;
    public int E = 0;

    public final boolean a() {
        return this.E > 0;
    }

    public final String toString() {
        Locale locale = Locale.TAIWAN;
        Long lValueOf = Long.valueOf(this.f185a);
        Long lValueOf2 = Long.valueOf(this.H);
        String str = this.b;
        Integer numValueOf = Integer.valueOf(this.c);
        String str2 = this.d;
        String str3 = this.e;
        Date date = this.q;
        Long lValueOf3 = date != null ? Long.valueOf(date.getTime()) : null;
        Date date2 = this.r;
        return String.format(locale, "Cert[id=%d, keyUsage=%s, userid=%s, state=%d, cn=%s, sn=%s, ntb=%s, nta=%s, certKeyUsage=%s, deviceBound=%s, keyStore=%s, keyLabel=%s]", lValueOf, lValueOf2, str, numValueOf, str2, str3, lValueOf3, date2 != null ? Long.valueOf(date2.getTime()) : null, Long.valueOf(this.H), Integer.valueOf(this.E), Integer.valueOf(this.I), this.J);
    }
}
