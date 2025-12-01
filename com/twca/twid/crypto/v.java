package com.twca.twid.crypto;

import com.twca.TWCANamingMembers;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class v implements u {

    /* renamed from: a, reason: collision with root package name */
    public final TWCANamingMembers f178a;

    @Inject
    public v() {
        TWCANamingMembers tWCANamingMembers = new TWCANamingMembers();
        this.f178a = tWCANamingMembers;
        tWCANamingMembers.a();
    }

    @Override // com.twca.twid.crypto.u
    public final String a() {
        TWCANamingMembers tWCANamingMembers = this.f178a;
        if (tWCANamingMembers != null) {
            return tWCANamingMembers.getM2();
        }
        throw new IllegalStateException("lib 未初始化");
    }

    @Override // com.twca.twid.crypto.u
    public final byte[] a(byte[] bArr) {
        TWCANamingMembers tWCANamingMembers = this.f178a;
        if (tWCANamingMembers != null) {
            return tWCANamingMembers.doC1(bArr);
        }
        throw new IllegalStateException("lib 未初始化");
    }

    @Override // com.twca.twid.crypto.u
    public final String b() {
        TWCANamingMembers tWCANamingMembers = this.f178a;
        if (tWCANamingMembers != null) {
            return tWCANamingMembers.getM4();
        }
        throw new IllegalStateException("lib 未初始化");
    }

    @Override // com.twca.twid.crypto.u
    public final byte[] b(byte[] bArr) {
        TWCANamingMembers tWCANamingMembers = this.f178a;
        if (tWCANamingMembers != null) {
            return tWCANamingMembers.doC2(bArr);
        }
        throw new IllegalStateException("lib 未初始化");
    }

    @Override // com.twca.twid.crypto.u
    public final byte[] c() {
        TWCANamingMembers tWCANamingMembers = this.f178a;
        if (tWCANamingMembers != null) {
            return tWCANamingMembers.getM6(8);
        }
        throw new IllegalStateException("lib 未初始化");
    }

    @Override // com.twca.twid.crypto.u
    public final String d() {
        TWCANamingMembers tWCANamingMembers = this.f178a;
        if (tWCANamingMembers != null) {
            return tWCANamingMembers.getM3();
        }
        throw new IllegalStateException("lib 未初始化");
    }
}
