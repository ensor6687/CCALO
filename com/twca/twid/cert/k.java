package com.twca.twid.cert;

import android.database.Cursor;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import com.twca.twid.cert.a;
import com.twca.twid.crypto.r;
import com.twca.twid.util.c;
import java.security.Signature;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class k {
    public static final Logger e = LoggerFactory.getLogger((Class<?>) k.class);

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f91a = new HashMap();
    public final com.twca.twid.config.g b;
    public final com.twca.twid.data.g c;
    public final r d;

    @Inject
    public k(com.twca.twid.config.g gVar, com.twca.twid.data.g gVar2, r rVar) {
        this.b = gVar;
        this.c = gVar2;
        this.d = rVar;
        com.twca.twid.util.m.a(this);
    }

    public final boolean a(long j, String str, String str2) {
        int i;
        int i2;
        Logger logger = e;
        logger.debug("changeKeyPwd: certId= {}", Long.valueOf(j));
        com.twca.twid.data.entity.c cVarA = this.c.a(j, true);
        if (!b(cVarA, str)) {
            logger.debug("changeKeyPwd: invalid pwd");
            return false;
        }
        int iA = com.twca.twid.data.type.c.a(cVarA.v);
        if (cVarA.K == null) {
            throw new IllegalArgumentException("changeKeyPwd: missing cert kpp");
        }
        String strA = str2 != null ? cVarA.a() ? this.d.a(str2, 2) : this.d.a(str2) : cVarA.a() ? this.d.a(2) : this.d.b();
        try {
            String str3 = cVarA.y;
            String str4 = cVarA.K;
            com.twca.twid.crypto.k kVar = com.twca.twid.crypto.f.e;
            if (kVar == null) {
                throw new IllegalStateException("缺少TWCA行動安控元件");
            }
            cVarA.y = kVar.a(str3, str4, strA);
            long j2 = cVarA.f185a;
            if (j2 > 0) {
                this.f91a.put(Long.valueOf(j2), null);
            }
            if (str2 == null) {
                cVarA.w = false;
                cVarA.x = null;
                if (iA == 0) {
                    i2 = 0;
                } else {
                    if (iA == 0) {
                        throw null;
                    }
                    i2 = iA - 1;
                }
                cVarA.v = i2;
                cVarA.K = strA;
            } else {
                cVarA.w = true;
                if (iA == 0) {
                    i = 0;
                } else {
                    if (iA == 0) {
                        throw null;
                    }
                    i = iA - 1;
                }
                cVarA.v = i;
                cVarA.K = strA;
                if (cVarA.a()) {
                    cVarA.E = 2;
                }
                if (com.twca.twid.data.type.c.a(cVarA.v) == 2) {
                    cVarA.x = str2;
                } else {
                    if (com.twca.twid.data.type.c.a(cVarA.v) == 3) {
                        long j3 = cVarA.f185a;
                        if (j3 > 0) {
                            this.f91a.put(Long.valueOf(j3), strA);
                        }
                    }
                    cVarA.x = null;
                }
            }
            try {
                cVarA.F = null;
                boolean zC = this.c.c(cVarA);
                logger.debug("changeKeyPwd result: {}", Boolean.valueOf(zC));
                if (zC) {
                    com.twca.twid.util.m.f204a.post(new a.c());
                }
                return zC;
            } catch (com.twca.twid.data.b e2) {
                e.error("changeKeyPwd updateCert error: ", (Throwable) e2);
                return false;
            }
        } catch (com.twca.android.crypto.a e3) {
            Logger logger2 = e;
            logger2.error("changeKeyPwd changePin error: ", (Throwable) e3);
            logger2.debug("changeKeyPwd: failed change pwd");
            return false;
        }
    }

    public final boolean a(com.twca.twid.data.entity.c cVar, String str) {
        boolean zB = b(cVar, str);
        e.debug("checkKeyPwd result: {}", Boolean.valueOf(zB));
        return zB;
    }

    public final boolean a(String str, String str2, String str3, long j, String str4) {
        Logger logger = e;
        logger.debug("checkTempKeyPwd: sn={}, ubn={}, userId={}, keyHash={}", Long.valueOf(j), str, str2, str3);
        boolean zA = a(this.c.a(j, str, str2, str3, true), str4);
        logger.debug("checkKeyPwd result: {}", Boolean.valueOf(zA));
        return zA;
    }

    public final boolean b(com.twca.twid.data.entity.c cVar, String str) {
        String strA;
        int i = cVar.c;
        boolean z = false;
        if (i != 9 && i != 10) {
            Logger logger = e;
            logger.debug("validKeyPwd: {}", cVar);
            if (cVar.w) {
                if (str != null) {
                    strA = cVar.a() ? this.d.a(str, cVar.E) : this.d.a(str);
                    try {
                        String str2 = cVar.y;
                        com.twca.twid.crypto.k kVar = com.twca.twid.crypto.f.e;
                        if (kVar == null) {
                            throw new IllegalStateException("缺少TWCA行動安控元件");
                        }
                        if (kVar.a(str2, strA)) {
                            if (cVar.f185a > 0 && com.twca.twid.data.type.c.a(cVar.v) == 3) {
                                this.f91a.put(Long.valueOf(cVar.f185a), strA);
                            }
                        }
                    } catch (com.twca.android.crypto.a e2) {
                        e.error("checkKeyPwd checkPin error: ", (Throwable) e2);
                    }
                }
                int i2 = cVar.c;
                if (this.c.a(cVar, z) && i2 != cVar.c) {
                    com.twca.twid.util.m.f204a.post(new a.e());
                }
            } else {
                logger.trace("password is not set");
                strA = cVar.a() ? this.d.a(cVar.E) : this.d.b();
            }
            cVar.K = strA;
            z = true;
            int i22 = cVar.c;
            if (this.c.a(cVar, z)) {
                com.twca.twid.util.m.f204a.post(new a.e());
            }
        }
        return z;
    }

    public final ArrayList c(String str, String str2) {
        com.twca.twid.data.g gVar = this.c;
        com.twca.twid.data.type.d[] dVarArr = {com.twca.twid.data.type.d.NOCERT, com.twca.twid.data.type.d.DELETED};
        gVar.getClass();
        com.twca.twid.data.g.f.debug("getMyWebCertId: {}, {}", str, str2);
        Cursor cursorQuery = gVar.d.query("certs_with_app", new String[]{"_id"}, "type=1 and (cn like ? or userid=?) and comno=? and state not in " + com.twca.twid.data.g.a(Arrays.asList(dVarArr)), new String[]{str2 + "%", com.twca.twid.data.g.b(str2), str}, null, null, "ntb desc");
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(Long.valueOf(cursorQuery.getLong(0)));
        }
        cursorQuery.close();
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    arrayList2.add(this.c.a(((Long) it2.next()).longValue(), false));
                } catch (com.twca.twid.data.b e2) {
                    e.error("", (Throwable) e2);
                    throw new AssertionError(e2);
                }
            }
        }
        return arrayList2;
    }

    public final boolean d(com.twca.twid.data.entity.c cVar, String str) {
        int i = cVar.c;
        if (i == 9 || i == 10) {
            return false;
        }
        boolean zC = c(cVar, str);
        int i2 = cVar.c;
        if (this.c.a(cVar, zC) && i2 != cVar.c) {
            com.twca.twid.util.m.f204a.post(new a.e());
        }
        return zC;
    }

    public void onEventMainThread(c.a aVar) {
        e.debug("onAppClosed: clear cached pwd");
        this.f91a.clear();
    }

    public final boolean c(com.twca.twid.data.entity.c cVar, String str) {
        String strA;
        Logger logger = e;
        logger.debug("validKeyPwd: {}", cVar);
        if (!cVar.w) {
            strA = cVar.a() ? this.d.a(cVar.E) : this.d.b();
        } else if (com.twca.twid.data.type.c.a(cVar.v) == 2) {
            strA = cVar.K;
        } else {
            strA = com.twca.twid.data.type.c.a(cVar.v) == 3 ? (String) this.f91a.get(Long.valueOf(cVar.f185a)) : null;
        }
        if (strA == null) {
            logger.trace("require input password");
            if (str == null) {
                return false;
            }
            strA = cVar.a() ? this.d.a(str, cVar.E) : this.d.a(str);
            try {
                String str2 = cVar.y;
                com.twca.twid.crypto.k kVar = com.twca.twid.crypto.f.e;
                if (kVar == null) {
                    throw new IllegalStateException("缺少TWCA行動安控元件");
                }
                if (!kVar.a(str2, strA)) {
                    return false;
                }
                if (cVar.f185a > 0 && com.twca.twid.data.type.c.a(cVar.v) == 3) {
                    this.f91a.put(Long.valueOf(cVar.f185a), strA);
                }
            } catch (com.twca.android.crypto.a e2) {
                e.error("checkKeyPwd checkPin error: ", (Throwable) e2);
                return false;
            }
        }
        cVar.K = strA;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c1 A[Catch: all -> 0x00e3, TRY_LEAVE, TryCatch #0 {all -> 0x00e3, blocks: (B:7:0x002a, B:8:0x005c, B:10:0x0062, B:11:0x006c, B:13:0x007c, B:15:0x00c1), top: B:26:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(java.lang.String r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.cert.k.b(java.lang.String, java.lang.String):boolean");
    }

    public final Long a(String str, String str2) throws com.twca.twid.data.b {
        String[] strArr;
        String str3;
        String strB = com.twca.twid.crypto.f.b(str);
        com.twca.twid.data.g gVar = this.c;
        gVar.getClass();
        com.twca.twid.data.g.f.debug("get cert id by issdn: {}, serial: {}", strB, str2);
        String[] strArr2 = {"_id"};
        if (strB != null) {
            strArr = new String[3];
            strArr[0] = strB;
            String[] strArrSplit = strB.split("(?<!\\\\),");
            StringBuilder sb = new StringBuilder(strB.length());
            for (int length = strArrSplit.length - 1; length >= 0; length--) {
                if (length != strArrSplit.length - 1) {
                    sb.append(',');
                }
                sb.append(strArrSplit[length]);
            }
            strArr[1] = sb.toString();
            strArr[2] = str2;
            str3 = "(issdn=? or issdn=?) and sn=?";
        } else {
            strArr = new String[]{str2};
            str3 = "sn=?";
        }
        Cursor cursorQuery = gVar.d.query("certs", strArr2, str3, strArr, null, null, null);
        if (!cursorQuery.moveToNext()) {
            cursorQuery.close();
            throw new com.twca.twid.data.b("cert not exist");
        }
        long j = cursorQuery.getLong(0);
        cursorQuery.close();
        return Long.valueOf(j);
    }

    public final com.twca.twid.data.type.d a(long j) {
        Logger logger = e;
        logger.debug("getCertState: certId= {}", Long.valueOf(j));
        com.twca.twid.data.entity.c cVarA = this.c.a(j, false);
        logger.trace("cert state: {}", Integer.valueOf(cVarA.c));
        int i = cVarA.c;
        if (i > 0) {
            com.twca.twid.data.type.d[] dVarArr = com.twca.twid.data.type.d.i;
            if (i < 12) {
                return dVarArr[i];
            }
        }
        return null;
    }

    public final boolean a(com.twca.twid.data.entity.j jVar, long j) throws com.twca.twid.data.b {
        boolean zC;
        Logger logger = e;
        logger.debug("checkKeyRequirePwd: certId= {}, appInfo= {}", Long.valueOf(j), jVar);
        com.twca.twid.data.g gVar = this.c;
        gVar.getClass();
        com.twca.twid.data.g.f.debug("getCertInfo, id: {}", Long.valueOf(j));
        Cursor cursorQuery = gVar.d.query("certs_with_app", null, "_id=" + j, null, null, null, null);
        if (cursorQuery.moveToFirst()) {
            com.twca.twid.data.entity.b bVarA = gVar.a(cursorQuery);
            cursorQuery.close();
            if (bVarA.i) {
                zC = true;
                if (!(bVarA instanceof com.twca.twid.data.entity.g) && (jVar == null || jVar.b.equals(((com.twca.twid.data.entity.d) bVarA).n))) {
                    zC = true ^ c(this.c.a(j, true), (String) null);
                }
            } else {
                zC = false;
            }
            logger.debug("requireKeyPwd result: {}", Boolean.valueOf(zC));
            return zC;
        }
        cursorQuery.close();
        throw new com.twca.twid.data.b("cert not exist");
    }

    public static String a(Signature signature, byte[] bArr, long j) {
        long jElapsedRealtime;
        Logger logger = e;
        if (logger.isDebugEnabled()) {
            logger.debug("signPkcs1Hw, flags: {}", Long.toHexString(j));
        }
        boolean z = (j & 1024) == 1024;
        boolean z2 = !((j & 256) == 256);
        try {
            Logger logger2 = com.twca.twid.crypto.f.f166a;
            if (logger2.isDebugEnabled()) {
                logger2.debug("start signHW");
                jElapsedRealtime = SystemClock.elapsedRealtime();
            } else {
                jElapsedRealtime = 0;
            }
            try {
                signature.update(bArr);
                byte[] bArrSign = signature.sign();
                logger2.info("signHW: {}", com.twca.android.util.b.b(bArrSign));
                if (logger2.isDebugEnabled()) {
                    logger2.debug("end signHW: {} ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                }
                logger.debug("signPkcs1Hw: signPkcs1Hw ok");
                if (!z && !z2) {
                    return com.twca.android.util.b.a(bArrSign);
                }
                logger.info("littleEndian: {}, outputHex: {}", Boolean.valueOf(z), Boolean.valueOf(z2));
                if (z) {
                    bArrSign = org.spongycastle.util.Arrays.reverse(bArrSign);
                }
                return z2 ? com.twca.android.util.b.b(bArrSign) : com.twca.android.util.b.a(bArrSign);
            } catch (SignatureException e2) {
                throw new com.twca.android.crypto.a("signHW error", e2);
            }
        } catch (com.twca.android.crypto.a e3) {
            e.error("signPkcs1Hw: ", (Throwable) e3);
            throw e3;
        }
    }

    public static String a(Signature signature, com.twca.twid.data.entity.c cVar, byte[] bArr, long j) {
        Logger logger = e;
        if (logger.isDebugEnabled()) {
            logger.debug("signPkcs7HW, cert: {}, flags: {}", cVar, Long.toHexString(j));
        }
        com.twca.twid.crypto.a aVar = new com.twca.twid.crypto.a();
        if ((j & 1024) == 1024) {
            aVar.f161a = true;
        }
        if ((j & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
            aVar.b = 1;
        } else {
            aVar.b = 0;
        }
        try {
            byte[] bArrA = com.twca.twid.crypto.f.a(signature, cVar.z, bArr, aVar);
            logger.debug("signPkcs7HW: signPkcs7 ok");
            return com.twca.android.util.b.a(bArrA);
        } catch (com.twca.android.crypto.a e2) {
            e.error("signPkcs7HW: ", (Throwable) e2);
            return null;
        }
    }

    public final boolean a(com.twca.twid.data.entity.e eVar, String str) {
        Logger logger = e;
        logger.debug("validKeyPwd: {}", eVar);
        if (!eVar.e) {
            logger.trace("password is not set");
            eVar.p = eVar.a() ? this.d.a(eVar.l) : this.d.b();
            return true;
        }
        if (str == null) {
            return false;
        }
        eVar.p = eVar.a() ? this.d.a(str, eVar.l) : this.d.a(str);
        return true;
    }
}
