package com.twca.twid.client;

import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class k0 implements j0 {
    public static final Logger b = LoggerFactory.getLogger((Class<?>) k0.class);

    /* renamed from: a, reason: collision with root package name */
    public final com.twca.twid.data.g f142a;

    @Inject
    public k0(com.twca.twid.data.g gVar) {
        this.f142a = gVar;
    }

    @Override // com.twca.twid.client.j0
    public final String a(String str, String str2) {
        try {
            return this.f142a.b(str, str2);
        } catch (com.twca.twid.data.b e) {
            b.error("", (Throwable) e);
            return null;
        }
    }
}
