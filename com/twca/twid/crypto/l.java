package com.twca.twid.crypto;

import android.content.Context;
import com.twca.crypto2.twcalib;
import com.twca.twid.TwidRuntimeException;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class l implements k {
    public static final Logger b = LoggerFactory.getLogger((Class<?>) l.class);

    /* renamed from: a, reason: collision with root package name */
    public final twcalib f171a;

    @Inject
    public l(Context context) {
        twcalib twcalibVar = new twcalib();
        this.f171a = twcalibVar;
        int iLoad = twcalibVar.Load(context);
        if (iLoad != 0) {
            throw new TwidRuntimeException("twca lib Load 失敗: " + iLoad);
        }
        int hashType = twcalibVar.setHashType(1);
        if (hashType != 0) {
            throw new TwidRuntimeException("twca lib default setHashType 失敗" + hashType);
        }
        b.info("default hash type: {}", Integer.valueOf(twcalibVar.getHashType()));
    }

    @Override // com.twca.twid.crypto.k
    public final i a(int i, String str, String str2) throws Exception {
        twcalib twcalibVar = this.f171a;
        if (twcalibVar == null) {
            throw new IllegalStateException("twca lib 未初始化");
        }
        int hashType = twcalibVar.setHashType(1);
        if (hashType != 0) {
            throw new com.twca.android.crypto.a("twca lib setHashType 失敗", hashType);
        }
        int iMakeCSR = this.f171a.MakeCSR(i, "CN=" + str, str2);
        if (iMakeCSR != 0) {
            int hashType2 = this.f171a.setHashType(1);
            if (hashType2 == 0) {
                throw new com.twca.android.crypto.a("twca lib MakeCSR 失敗", iMakeCSR);
            }
            throw new com.twca.android.crypto.a("twca lib setHashType 失敗", hashType2);
        }
        i iVar = new i();
        iVar.f169a = this.f171a.getCSR();
        iVar.b = this.f171a.getKeySet();
        int hashType3 = this.f171a.setHashType(1);
        if (hashType3 == 0) {
            return iVar;
        }
        throw new com.twca.android.crypto.a("twca lib setHashType 失敗", hashType3);
    }

    @Override // com.twca.twid.crypto.k
    public final String a(String str, String str2, String str3) throws com.twca.android.crypto.a {
        twcalib twcalibVar = this.f171a;
        if (twcalibVar == null) {
            throw new IllegalStateException("twca lib 未初始化");
        }
        int iChangePIN = twcalibVar.ChangePIN(str, str2, str3);
        if (iChangePIN == 0) {
            return this.f171a.getKeySet();
        }
        if (iChangePIN == 28687) {
            return str;
        }
        throw new com.twca.android.crypto.a("twca lib ChangePIN 失敗", iChangePIN);
    }

    @Override // com.twca.twid.crypto.k
    public final String a(byte[] bArr, String str, String str2) throws com.twca.android.crypto.a {
        twcalib twcalibVar = this.f171a;
        if (twcalibVar == null) {
            throw new IllegalStateException("twca lib 未初始化");
        }
        int iLoadRSAKey = twcalibVar.LoadRSAKey(str, str2);
        if (iLoadRSAKey != 0) {
            throw new com.twca.android.crypto.a("twca lib LoadRSAKey 失敗", iLoadRSAKey);
        }
        int iPKCS1SignFromHash = this.f171a.PKCS1SignFromHash(bArr);
        if (iPKCS1SignFromHash != 0) {
            throw new com.twca.android.crypto.a("twca lib PKCS1SignFromHash 失敗", iPKCS1SignFromHash);
        }
        String signature = this.f171a.getSignature();
        this.f171a.ResetKey();
        return signature;
    }

    @Override // com.twca.twid.crypto.k
    public final boolean a(String str, String str2) {
        twcalib twcalibVar = this.f171a;
        if (twcalibVar == null) {
            throw new IllegalStateException("twca lib 未初始化");
        }
        if (twcalibVar.LoadRSAKey(str, str2) != 0) {
            return false;
        }
        this.f171a.ResetKey();
        return true;
    }

    @Override // com.twca.twid.crypto.k
    public final String b(String str, String str2, String str3) throws com.twca.android.crypto.a {
        twcalib twcalibVar = this.f171a;
        if (twcalibVar == null) {
            throw new IllegalStateException("twca lib 未初始化");
        }
        int iImportCert = twcalibVar.ImportCert(str, str3, str2, 4096);
        if (iImportCert == 0) {
            return this.f171a.getKeySet();
        }
        throw new com.twca.android.crypto.a("twca lib ImportCert 失敗", iImportCert);
    }

    @Override // com.twca.twid.crypto.k
    public final boolean a(a aVar, String str, String str2, byte[] bArr) throws com.twca.android.crypto.a {
        twcalib twcalibVar = this.f171a;
        if (twcalibVar == null) {
            throw new IllegalStateException("twca lib 未初始化");
        }
        int hashType = twcalibVar.setHashType(aVar.b);
        if (hashType != 0) {
            throw new com.twca.android.crypto.a("twca lib setHashType 失敗", hashType);
        }
        if (this.f171a.PKCS1Verify(bArr, str2, str) == 0) {
            this.f171a.ResetKey();
            int hashType2 = this.f171a.setHashType(1);
            if (hashType2 == 0) {
                return true;
            }
            throw new com.twca.android.crypto.a("twca lib setHashType 失敗", hashType2);
        }
        int hashType3 = this.f171a.setHashType(1);
        if (hashType3 == 0) {
            return false;
        }
        throw new com.twca.android.crypto.a("twca lib setHashType 失敗", hashType3);
    }
}
