package com.twca.twid.data.entity;

import java.util.Date;
import java.util.Locale;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class d extends b {
    public String m;
    public String n;

    @Override // com.twca.twid.data.entity.h
    public final int a() {
        return 2;
    }

    @Override // com.twca.twid.data.entity.h
    public final String c() {
        return this.m;
    }

    @Override // com.twca.twid.data.entity.h
    public final String h() {
        return this.m;
    }

    @Override // com.twca.twid.data.entity.b
    public final String toString() {
        Locale locale = Locale.TAIWAN;
        Long lValueOf = Long.valueOf(this.f184a);
        Long lValueOf2 = Long.valueOf(this.k);
        Integer numValueOf = Integer.valueOf(this.c);
        String str = this.d;
        String str2 = this.n;
        Date date = this.g;
        Long lValueOf3 = date != null ? Long.valueOf(date.getTime()) : null;
        Date date2 = this.h;
        return String.format(locale, "MyWebCert[id=%d, keyUsage=%s, state=%d, cn=%s, comNo=%s, ntb=%s, nta=%s]", lValueOf, lValueOf2, numValueOf, str, str2, lValueOf3, date2 != null ? Long.valueOf(date2.getTime()) : null);
    }
}
