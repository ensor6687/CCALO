package com.twca.twid.data.entity;

import java.util.Date;
import java.util.Locale;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public abstract class b implements h {

    /* renamed from: a, reason: collision with root package name */
    public long f184a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public Date g;
    public Date h;
    public boolean i;
    public String j;
    public long k;
    public String l;

    @Override // com.twca.twid.data.entity.h
    public final String b() {
        return this.l;
    }

    @Override // com.twca.twid.data.entity.h
    public final String d() {
        return this.j;
    }

    @Override // com.twca.twid.data.entity.h
    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f184a == ((b) obj).f184a;
    }

    @Override // com.twca.twid.data.entity.h
    public final Date f() {
        return this.h;
    }

    @Override // com.twca.twid.data.entity.h
    public final Date g() {
        return this.g;
    }

    @Override // com.twca.twid.data.entity.h
    public final long getId() {
        return this.f184a;
    }

    public final int hashCode() {
        long j = this.f184a;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        Locale locale = Locale.TAIWAN;
        Long lValueOf = Long.valueOf(this.f184a);
        Long lValueOf2 = Long.valueOf(this.k);
        String str = this.b;
        Integer numValueOf = Integer.valueOf(this.c);
        String str2 = this.d;
        Date date = this.g;
        Long lValueOf3 = date != null ? Long.valueOf(date.getTime()) : null;
        Date date2 = this.h;
        return String.format(locale, "Cert[id=%d, keyUsage=%s, userid=%s, state=%d, cn=%s, ntb=%s, nta=%s, issuer=%s, subject=%s]", lValueOf, lValueOf2, str, numValueOf, str2, lValueOf3, date2 != null ? Long.valueOf(date2.getTime()) : null, this.e, this.f);
    }
}
