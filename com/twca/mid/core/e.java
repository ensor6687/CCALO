package com.twca.mid.core;

import android.util.Base64;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e implements X509TrustManager {

    /* renamed from: a, reason: collision with root package name */
    public final JSONArray f70a;

    public e(JSONArray jSONArray) {
        this.f70a = jSONArray;
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        if (x509CertificateArr == null) {
            throw new IllegalArgumentException("checkServerTrusted: X509Certificate array is null");
        }
        if (x509CertificateArr.length <= 0) {
            throw new IllegalArgumentException("checkServerTrusted: X509Certificate is empty");
        }
        for (X509Certificate x509Certificate : x509CertificateArr) {
            for (int i = 0; i < this.f70a.length(); i++) {
                try {
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                if (this.f70a.getString(i).equalsIgnoreCase(Base64.encodeToString(x509Certificate.getEncoded(), 0).replaceAll("(\r\n|\n)", ""))) {
                    return;
                }
            }
        }
        throw new CertificateException("Not trusted");
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        return null;
    }
}
