package com.twca.mid.core;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.adobe.phonegap.push.PushConstants;
import com.google.common.net.HttpHeaders;
import com.silkimen.http.HttpRequest;
import com.twca.mid.cert.j;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import org.json.JSONArray;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a {
    public static final String d = com.twca.mid.parser.b.class.getName();

    /* renamed from: a, reason: collision with root package name */
    public String f67a;
    public final boolean b;
    public HttpURLConnection c;

    public a(com.twca.mid.a aVar, String str) {
        String strA;
        this.f67a = "";
        this.b = false;
        if (aVar.c() != 1 || aVar.a() == null) {
            strA = a(aVar.b());
            this.c = a((!HttpRequest.METHOD_GET.equals(str) || TextUtils.isEmpty(strA)) ? aVar.d() : aVar.d() + "?" + strA, 10000);
        } else {
            Log.d(d, "use cht new");
            String str2 = (String) ((HashMap) aVar.a()).get("chturl");
            HashMap map = new HashMap();
            map.put("platform_id", ((HashMap) aVar.a()).get("platform_id") == null ? "70759028" : (String) ((HashMap) aVar.a()).get("platform_id"));
            strA = a(map);
            this.c = a(str2, 10000);
        }
        a(str);
        b(strA);
    }

    public a(String str, Boolean bool) {
        this(str, "MID");
        if (bool != null) {
            this.b = bool.booleanValue();
        }
    }

    public a(String str, String str2) {
        this.f67a = "";
        this.b = false;
        this.c = a(str, str2.equals("MID") ? 10000 : j.j);
    }

    public static String a(Map map) {
        StringBuilder sb = new StringBuilder();
        try {
        } catch (Exception e) {
            String str = "convert map failed: " + e.toString();
            if (6 >= b.c) {
                if (b.f68a) {
                    Log.e("b", str);
                }
                b.c("[WTF]", str);
            }
        }
        if (map.isEmpty()) {
            return "";
        }
        for (String str2 : map.keySet()) {
            sb.append(URLEncoder.encode(str2, HttpRequest.CHARSET_UTF8)).append("=").append(URLEncoder.encode((String) map.get(str2), HttpRequest.CHARSET_UTF8)).append("&");
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public static HttpURLConnection a(String str, int i) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception e) {
            e = e;
        }
        try {
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Cache-Control", PushConstants.NO_CACHE);
            if (!str.contains("ClientSideSDKErrorReport")) {
                return httpURLConnection;
            }
            httpURLConnection.setRequestProperty("Content-Type", "application/json; utf-8");
            return httpURLConnection;
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            b.b("create connect object failed: " + e.toString());
            return httpURLConnection2;
        }
    }

    public static KeyStore a(KeyStore keyStore, String[] strArr) throws IOException, CertificateException, KeyStoreException {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            for (int i = 0; i < strArr.length; i++) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(Base64.decode(strArr[i], 0)));
                try {
                    Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(bufferedInputStream);
                    bufferedInputStream.close();
                    keyStore.setCertificateEntry("ca" + i, certificateGenerateCertificate);
                } finally {
                }
            }
        } catch (Exception e) {
            b.b("generate keystore failed: " + e.toString());
        }
        return keyStore;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[Catch: ProtocolException -> 0x0020, TryCatch #0 {ProtocolException -> 0x0020, blocks: (B:2:0x0000, B:16:0x0043, B:17:0x0049, B:18:0x004f, B:5:0x0016), top: B:21:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.twca.mid.core.a a(java.lang.String r5) {
        /*
            r4 = this;
            java.net.HttpURLConnection r0 = r4.c     // Catch: java.net.ProtocolException -> L20
            r0.setRequestMethod(r5)     // Catch: java.net.ProtocolException -> L20
            java.net.HttpURLConnection r0 = r4.c     // Catch: java.net.ProtocolException -> L20
            java.lang.String r3 = r0.getRequestMethod()     // Catch: java.net.ProtocolException -> L20
            int r2 = r3.hashCode()     // Catch: java.net.ProtocolException -> L20
            r0 = 70454(0x11336, float:9.8727E-41)
            r1 = 1
            if (r2 == r0) goto L16
            goto L38
        L16:
            java.lang.String r0 = "GET"
            boolean r0 = r3.equals(r0)     // Catch: java.net.ProtocolException -> L20
            if (r0 == 0) goto L3d
            r0 = 0
            goto L3e
        L20:
            r2 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "set method failed: "
            r1.<init>(r0)
            java.lang.String r0 = r2.toString()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            com.twca.mid.core.b.b(r0)
            goto L42
        L38:
            r0 = 2461856(0x2590a0, float:3.449795E-39)
            if (r2 == r0) goto L4f
        L3d:
            r0 = -1
        L3e:
            if (r0 == 0) goto L49
            if (r0 == r1) goto L43
        L42:
            return r4
        L43:
            java.net.HttpURLConnection r0 = r4.c     // Catch: java.net.ProtocolException -> L20
            r0.setDoOutput(r1)     // Catch: java.net.ProtocolException -> L20
            goto L42
        L49:
            java.net.HttpURLConnection r0 = r4.c     // Catch: java.net.ProtocolException -> L20
            r0.setDoInput(r1)     // Catch: java.net.ProtocolException -> L20
            goto L42
        L4f:
            java.lang.String r0 = "POST"
            boolean r0 = r3.equals(r0)     // Catch: java.net.ProtocolException -> L20
            if (r0 == 0) goto L3d
            r0 = r1
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.mid.core.a.a(java.lang.String):com.twca.mid.core.a");
    }

    public final c a() {
        try {
            this.c.connect();
            b.a(HttpHeaders.CONNECTION, this.c.getRequestMethod() + " " + this.c.getURL());
            b.a(HttpHeaders.CONNECTION, "param:" + this.f67a);
            if (HttpRequest.METHOD_POST.equals(this.c.getRequestMethod()) && !TextUtils.isEmpty(this.f67a)) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.c.getOutputStream());
                bufferedOutputStream.write(this.f67a.getBytes());
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            }
            int responseCode = this.c.getResponseCode();
            b.a(HttpHeaders.CONNECTION, "http state code:" + responseCode);
            if (responseCode == 200) {
                return c.SUCCESS;
            }
            Scanner scanner = new Scanner(this.c.getErrorStream());
            try {
                scanner.useDelimiter("\\Z");
                String next = scanner.next();
                scanner.close();
                throw new Exception("server response: " + responseCode + next);
            } finally {
            }
        } catch (SocketTimeoutException unused) {
            b.a(HttpHeaders.CONNECTION, "timeout");
            return c.MID_PORTAL_TIMEOUT;
        } catch (Exception e) {
            Log.e("TAG", "connect Exception: " + e.toString());
            b.b("connect Exception: " + e.toString());
            return this.b ? c.ENV_GEN_CONNECTION_ERR : c.a(c.ENV_GEN_CONNECTION_ERR);
        }
    }

    public final c a(String[] strArr) {
        try {
            if (strArr == null) {
                b.b("cert is empty");
                throw new Exception("b64Cert is null");
            }
            if (j.h) {
                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null, null);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(a(keyStore, strArr));
                sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
                ((HttpsURLConnection) this.c).setSSLSocketFactory(sSLContext.getSocketFactory());
            } else {
                ((HttpsURLConnection) this.c).setSSLSocketFactory(new g(new JSONArray((Collection) Arrays.asList(strArr))));
            }
            return c.SUCCESS;
        } catch (Exception e) {
            Log.e(HttpHeaders.CONNECTION, "setCert Exception: " + e.toString());
            return c.a(c.ENV_SET_TLS_ERR);
        }
    }

    public final void b() {
        HttpURLConnection httpURLConnection = this.c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.c = null;
    }

    public final void b(String str) {
        this.f67a = str;
    }

    public final String c() throws IOException {
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.c.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Exception e) {
            b.b("get content failed: " + e.toString());
            return "";
        }
    }
}
