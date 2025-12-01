package com.twca.twid.data;

import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import com.adobe.phonegap.push.PushConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.silkimen.http.HttpRequest;
import com.twca.twid.crypto.r;
import com.twca.twid.crypto.u;
import com.twca.twid.data.entity.i;
import com.twca.twid.data.entity.j;
import com.twca.twid.util.c;
import com.twca.twid.util.m;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class g {
    public static final Logger f = LoggerFactory.getLogger((Class<?>) g.class);

    /* renamed from: a, reason: collision with root package name */
    public final r f190a;
    public final u b;
    public final f c;
    public SQLiteDatabase d;
    public final HashMap<String, String> e = new HashMap<>();

    public g(f fVar, r rVar, u uVar) {
        this.f190a = rVar;
        this.b = uVar;
        this.c = fVar;
        rVar.d();
        this.d = fVar.getWritableDatabase();
    }

    public static String a(long[] jArr) {
        String string;
        StringBuilder sb = new StringBuilder("(");
        if (jArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jArr[0]);
            for (int i = 1; i < jArr.length; i++) {
                sb2.append(",").append(jArr[i]);
            }
            string = sb2.toString();
        }
        sb.append(string).append(")");
        return sb.toString();
    }

    public static String b(String str) throws com.twca.android.crypto.a, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        try {
            Provider provider = com.twca.android.crypto.b.f40a;
            try {
                try {
                    return com.twca.android.util.b.b(MessageDigest.getInstance("SHA256").digest(str.getBytes(HttpRequest.CHARSET_UTF8)));
                } catch (Exception e) {
                    throw new com.twca.android.crypto.a("doSha256 error", e);
                }
            } catch (Exception e2) {
                throw new com.twca.android.crypto.a("doSha256 error", e2);
            }
        } catch (com.twca.android.crypto.a e3) {
            throw new AssertionError(e3);
        }
    }

    public final void a(String str, String str2) {
        Logger logger = f;
        logger.debug("delete temp keys by comNo: {}, uid: {}", str, str2);
        logger.trace("delete key result: {}", Integer.valueOf(this.d.delete("temp_keys", "ubn=? and csrcn=?", new String[]{str, b(str2)})));
    }

    public final boolean a(com.twca.twid.data.entity.c cVar, com.twca.twid.data.entity.e eVar) {
        f.debug("import cert with temp key: {}", eVar);
        this.d.beginTransaction();
        try {
            if (!a(eVar)) {
                this.d.endTransaction();
                return false;
            }
            a(cVar);
            this.d.setTransactionSuccessful();
            this.d.endTransaction();
            return true;
        } catch (Throwable th) {
            this.d.endTransaction();
            throw th;
        }
    }

    public final boolean a(ArrayList arrayList) {
        f.debug("update webs, count: {}, is delta: {}", Integer.valueOf(arrayList.size()), Boolean.FALSE);
        this.d.delete("webs", (String) null, (String[]) null);
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i iVar = (i) it2.next();
            f.trace("insert web: {}", iVar);
            long jReplace = this.d.replace("webs", null, a(iVar));
            if (jReplace >= 0 || jReplace == -999) {
                i++;
            }
        }
        return i == arrayList.size();
    }

    public final String b(String str, String str2) {
        f.debug("getComUserDeviceId, comNo: {}, uid: {}", str, str2);
        String[] strArr = {str, b(str2)};
        this.d.beginTransaction();
        Cursor cursorQuery = this.d.query("com_users", new String[]{"deviceId"}, "comno=? and uid=?", strArr, null, null, null);
        try {
            String string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("deviceId")) : c(str, str2);
            this.d.setTransactionSuccessful();
            return string;
        } finally {
            this.d.endTransaction();
            cursorQuery.close();
        }
    }

    public final boolean b(List list) {
        f.debug("update apps, count: {}, is delta: {}", Integer.valueOf(list.size()), Boolean.FALSE);
        this.d.delete("apps", (String) null, (String[]) null);
        Iterator it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            com.twca.twid.data.entity.a aVar = (com.twca.twid.data.entity.a) it2.next();
            f.trace("insert app: {}", aVar);
            if (this.d.replace("apps", null, a(aVar)) >= 0) {
                i++;
            }
        }
        return i == list.size();
    }

    public final String c(String str, String str2) {
        f.debug("resetComUserDeviceId, comNo: {}, uid: {}", str, str2);
        String strReplaceAll = UUID.randomUUID().toString().toUpperCase().replaceAll("-", "");
        ContentValues contentValues = new ContentValues();
        contentValues.put("comno", str);
        contentValues.put("uid", b(str2));
        contentValues.put("deviceId", strReplaceAll);
        try {
            this.d.beginTransaction();
            c(str2);
            if (this.d.replace("com_users", null, contentValues) < 0) {
                throw new b("replace device id error");
            }
            this.d.setTransactionSuccessful();
            return strReplaceAll;
        } finally {
            this.d.endTransaction();
        }
    }

    public void onEventMainThread(c.b bVar) {
        f.info("onUserKppLoaded: open database");
        this.d = this.c.getWritableDatabase();
        m.f204a.unregister(this);
    }

    public static String a(List list) {
        String string;
        StringBuilder sb = new StringBuilder("(");
        if (list.size() == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            Iterator it2 = list.iterator();
            sb2.append(((com.twca.twid.data.type.a) it2.next()).value());
            while (it2.hasNext()) {
                sb2.append(",").append(((com.twca.twid.data.type.a) it2.next()).value());
            }
            string = sb2.toString();
        }
        return sb.append(string).append(")").toString();
    }

    public final void c(String str) throws com.twca.android.crypto.a, b, UnsupportedEncodingException {
        f.trace("setUserAttrUserId, userId: {}", str);
        if (str == null) {
            throw new b("cannot insert null user attr");
        }
        String strB = b(str);
        if (!this.e.containsKey(strB)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("userid", strB);
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, "uid");
            try {
                contentValues.put("value", com.twca.android.util.b.a(this.b.a(com.twca.android.util.b.d(str))));
                contentValues.put("authed", (Integer) 0);
                if (this.d.replace("user_attrs", null, contentValues) < 0) {
                    throw new b("insert user attr error");
                }
                this.e.put(strB, str);
            } catch (Exception e) {
                throw new b("encrypt user attribute error", e);
            }
        }
    }

    public final boolean a(com.twca.twid.data.entity.e eVar) {
        Logger logger = f;
        logger.debug("delete temp key: {}", eVar);
        int iDelete = this.d.delete("temp_keys", "tempkeysn=" + eVar.f186a + " and ubn=? and csrcn=? and keyhash=?", new String[]{eVar.b, b(eVar.c), eVar.g});
        logger.trace("delete key result: {}", Integer.valueOf(iDelete));
        return iDelete > 0;
    }

    public final void b(com.twca.twid.data.entity.e eVar) throws b {
        f.debug("insert temp key: {}", eVar);
        ContentValues contentValues = new ContentValues();
        contentValues.put("tempkeysn", Long.valueOf(eVar.f186a));
        contentValues.put("ubn", eVar.b);
        contentValues.put("csrcn", b(eVar.c));
        contentValues.put("keyhash", eVar.g);
        contentValues.put("errlimit", Integer.valueOf(eVar.j));
        contentValues.put("iserasekey", Integer.valueOf(eVar.k ? 1 : 0));
        contentValues.put("isdevicebinding", Integer.valueOf(eVar.l));
        contentValues.put("pwdcached", Integer.valueOf(eVar.d));
        if (eVar.f == null && com.twca.twid.data.type.c.a(eVar.d) == 2) {
            eVar.e = false;
        }
        contentValues.put("pwdset", Integer.valueOf(eVar.e ? 1 : 0));
        if (eVar.e && com.twca.twid.data.type.c.a(eVar.d) == 2) {
            try {
                byte[] bArrC = eVar.a() ? this.f190a.c(eVar.l) : this.f190a.a();
                String str = eVar.f;
                Provider provider = com.twca.android.crypto.b.f40a;
                try {
                    contentValues.put("pwd", com.twca.android.crypto.b.b(bArrC, str.getBytes(HttpRequest.CHARSET_UTF8)));
                } catch (UnsupportedEncodingException e) {
                    throw new AssertionError(e);
                }
            } catch (com.twca.android.crypto.a e2) {
                throw new b("encrypt temp key pwd error: ", e2);
            }
        }
        contentValues.put("key", eVar.h);
        contentValues.put("csr", eVar.i);
        contentValues.put("certname", eVar.m);
        contentValues.put("keystore", Integer.valueOf(eVar.n));
        contentValues.put("keylabel", eVar.o);
        try {
            this.d.beginTransaction();
            String str2 = eVar.c;
            if (str2 != null) {
                c(str2);
            }
            if (this.d.replace("temp_keys", null, contentValues) < 0) {
                throw new b("insert temp key error");
            }
            this.d.setTransactionSuccessful();
        } finally {
            this.d.endTransaction();
        }
    }

    public final boolean c(com.twca.twid.data.entity.c cVar) throws b {
        f.debug("update cert: {}", cVar);
        if (cVar.f185a < 0) {
            throw new b("not existing cert");
        }
        ContentValues contentValuesB = b(cVar);
        String str = "_id=" + cVar.f185a;
        try {
            this.d.beginTransaction();
            String str2 = cVar.b;
            if (str2 != null) {
                c(str2);
            }
            boolean z = this.d.update("certs", contentValuesB, str, null) > 0;
            if (z) {
                this.d.setTransactionSuccessful();
            }
            return z;
        } catch (Exception e) {
            f.error("update cert error: ", (Throwable) e);
            return false;
        } finally {
            this.d.endTransaction();
        }
    }

    public final com.twca.twid.data.entity.c a(long j, boolean z) {
        f.debug("getCert, id: {}, loadKey: {}", Long.valueOf(j), Boolean.valueOf(z));
        Cursor cursorQuery = this.d.query("certs", null, "_id=" + j, null, null, null, null);
        if (cursorQuery.moveToFirst()) {
            com.twca.twid.data.entity.c cVar = new com.twca.twid.data.entity.c();
            cVar.f185a = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
            cVar.b = a(cursorQuery.getString(cursorQuery.getColumnIndex("userid")));
            cVar.c = cursorQuery.getInt(cursorQuery.getColumnIndex(PushConstants.CHANNEL_STATE));
            cVar.d = cursorQuery.getString(cursorQuery.getColumnIndex("cn"));
            cVar.e = cursorQuery.getString(cursorQuery.getColumnIndex("sn"));
            cVar.f = cursorQuery.getString(cursorQuery.getColumnIndex("issdn"));
            cVar.g = cursorQuery.getString(cursorQuery.getColumnIndex("subdn"));
            cVar.h = cursorQuery.getInt(cursorQuery.getColumnIndex("type"));
            if (!cursorQuery.isNull(cursorQuery.getColumnIndex("appwebsn"))) {
                cVar.i = cursorQuery.getLong(cursorQuery.getColumnIndex("appwebsn"));
            }
            cVar.j = cursorQuery.getInt(cursorQuery.getColumnIndex("registered")) > 0;
            cVar.k = cursorQuery.getString(cursorQuery.getColumnIndex("combinedn"));
            if (!cursorQuery.isNull(cursorQuery.getColumnIndex("certlevel"))) {
                cVar.l = cursorQuery.getInt(cursorQuery.getColumnIndex("certlevel"));
            }
            if (!cursorQuery.isNull(cursorQuery.getColumnIndex("authlevel"))) {
                cVar.m = cursorQuery.getInt(cursorQuery.getColumnIndex("authlevel"));
            }
            if (!cursorQuery.isNull(cursorQuery.getColumnIndex("businesscode"))) {
                cVar.n = cursorQuery.getInt(cursorQuery.getColumnIndex("businesscode"));
            }
            cVar.o = cursorQuery.getString(cursorQuery.getColumnIndex("comno"));
            cVar.p = cursorQuery.getString(cursorQuery.getColumnIndex("raname"));
            cVar.q = new Date(cursorQuery.getLong(cursorQuery.getColumnIndex("ntb")));
            cVar.r = new Date(cursorQuery.getLong(cursorQuery.getColumnIndex("nta")));
            cVar.s = cursorQuery.getString(cursorQuery.getColumnIndex("chn"));
            cVar.t = cursorQuery.getString(cursorQuery.getColumnIndex("preauth"));
            cVar.u = cursorQuery.getString(cursorQuery.getColumnIndex("certname"));
            cVar.A = cursorQuery.getInt(cursorQuery.getColumnIndex("errtry"));
            if (!cursorQuery.isNull(cursorQuery.getColumnIndex("errlimit"))) {
                cVar.B = cursorQuery.getInt(cursorQuery.getColumnIndex("errlimit"));
            }
            if (!cursorQuery.isNull(cursorQuery.getColumnIndex("errtime"))) {
                cVar.D = new Date(cursorQuery.getLong(cursorQuery.getColumnIndex("errtime")));
            }
            cVar.C = cursorQuery.getInt(cursorQuery.getColumnIndex("iserasekey")) > 0;
            cVar.E = cursorQuery.getInt(cursorQuery.getColumnIndex("isdevicebinding"));
            cVar.v = cursorQuery.getInt(cursorQuery.getColumnIndex("pwdcached"));
            boolean z2 = cursorQuery.getInt(cursorQuery.getColumnIndex("pwdset")) > 0;
            cVar.w = z2;
            if (z) {
                if (z2 && com.twca.twid.data.type.c.a(cVar.v) == 2) {
                    try {
                        String strA = com.twca.android.crypto.b.a(cVar.a() ? this.f190a.c(cVar.E) : this.f190a.a(), cursorQuery.getBlob(cursorQuery.getColumnIndex("pwd")));
                        cVar.x = strA;
                        cVar.K = cVar.a() ? this.f190a.a(strA, cVar.E) : this.f190a.a(strA);
                    } catch (com.twca.android.crypto.a e) {
                        throw new b("decrypt cert pwd error: ", e);
                    }
                } else if (!cVar.w) {
                    cVar.K = cVar.a() ? this.f190a.a(cVar.E) : this.f190a.b();
                }
                cVar.y = cursorQuery.getString(cursorQuery.getColumnIndex("key"));
            }
            cVar.z = cursorQuery.getBlob(cursorQuery.getColumnIndex("cert"));
            cVar.F = cursorQuery.getBlob(cursorQuery.getColumnIndex("patternpwd"));
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("certclass"));
            cVar.G = string;
            if (string == null) {
                cVar.G = "0";
            }
            cVar.H = cursorQuery.getLong(cursorQuery.getColumnIndex("certkeyusage"));
            cVar.I = cursorQuery.getInt(cursorQuery.getColumnIndex("keystore"));
            cVar.J = cursorQuery.getString(cursorQuery.getColumnIndex("keylabel"));
            cursorQuery.close();
            return cVar;
        }
        cursorQuery.close();
        throw new b("cert not exist");
    }

    public final ContentValues b(com.twca.twid.data.entity.c cVar) throws b {
        ContentValues contentValues = new ContentValues();
        contentValues.put("userid", b(cVar.b));
        contentValues.put(PushConstants.CHANNEL_STATE, Integer.valueOf(cVar.c));
        contentValues.put("cn", cVar.d);
        contentValues.put("sn", cVar.e);
        contentValues.put("issdn", cVar.f);
        contentValues.put("subdn", cVar.g);
        contentValues.put("type", Integer.valueOf(cVar.h));
        long j = cVar.i;
        contentValues.put("appwebsn", j >= 0 ? Long.valueOf(j) : null);
        contentValues.put("registered", Integer.valueOf(cVar.j ? 1 : 0));
        contentValues.put("combinedn", cVar.k);
        int i = cVar.l;
        contentValues.put("certlevel", i >= 0 ? Integer.valueOf(i) : null);
        int i2 = cVar.m;
        contentValues.put("authlevel", i2 >= 0 ? Integer.valueOf(i2) : null);
        int i3 = cVar.n;
        contentValues.put("businesscode", i3 >= 0 ? Integer.valueOf(i3) : null);
        contentValues.put("comno", cVar.o);
        contentValues.put("raname", cVar.p);
        Date date = cVar.q;
        contentValues.put("ntb", date != null ? Long.valueOf(date.getTime()) : null);
        Date date2 = cVar.r;
        contentValues.put("nta", date2 != null ? Long.valueOf(date2.getTime()) : null);
        contentValues.put("chn", cVar.s);
        contentValues.put("preauth", cVar.t);
        contentValues.put("certname", cVar.u);
        contentValues.put("errtry", Integer.valueOf(cVar.A));
        contentValues.put("errlimit", Integer.valueOf(cVar.B));
        contentValues.put("iserasekey", Integer.valueOf(cVar.C ? 1 : 0));
        Date date3 = cVar.D;
        contentValues.put("errtime", date3 != null ? Long.valueOf(date3.getTime()) : null);
        contentValues.put("isdevicebinding", Integer.valueOf(cVar.E));
        contentValues.put("pwdcached", Integer.valueOf(cVar.v));
        if (cVar.x == null && com.twca.twid.data.type.c.a(cVar.v) == 2) {
            cVar.w = false;
        }
        contentValues.put("pwdset", Integer.valueOf(cVar.w ? 1 : 0));
        if (cVar.w && com.twca.twid.data.type.c.a(cVar.v) == 2) {
            try {
                byte[] bArrC = cVar.a() ? this.f190a.c(cVar.E) : this.f190a.a();
                String str = cVar.x;
                Provider provider = com.twca.android.crypto.b.f40a;
                try {
                    contentValues.put("pwd", com.twca.android.crypto.b.b(bArrC, str.getBytes(HttpRequest.CHARSET_UTF8)));
                } catch (UnsupportedEncodingException e) {
                    throw new AssertionError(e);
                }
            } catch (com.twca.android.crypto.a e2) {
                throw new b("encrypt cert pwd error: ", e2);
            }
        } else {
            contentValues.put("pwd", (byte[]) null);
        }
        String str2 = cVar.y;
        if (str2 != null) {
            contentValues.put("key", str2);
        }
        byte[] bArr = cVar.z;
        if (bArr != null) {
            contentValues.put("cert", bArr);
        }
        contentValues.put("patternpwd", cVar.F);
        contentValues.put("certclass", cVar.G);
        contentValues.put("certkeyusage", Long.valueOf(cVar.H));
        contentValues.put("keystore", Integer.valueOf(cVar.I));
        contentValues.put("keylabel", cVar.J);
        return contentValues;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x02df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList a(java.util.ArrayList r28, boolean r29, java.util.Date r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 935
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.data.g.a(java.util.ArrayList, boolean, java.util.Date, boolean):java.util.ArrayList");
    }

    public final com.twca.twid.data.entity.e a(long j, String str, String str2, String str3, boolean z) {
        String[] strArr;
        Logger logger = f;
        logger.debug("getTempKey, sn: {}, comNo: {}, userId: {}, keyHash: {}", Long.valueOf(j), str, str2, str3);
        String str4 = "tempkeysn=" + j + " and ubn=? and csrcn=?";
        if (str3 != null) {
            str4 = str4 + " and keyhash=?";
            strArr = new String[]{str, b(str2), str3};
        } else {
            strArr = new String[]{str, b(str2)};
        }
        Cursor cursorQuery = this.d.query("temp_keys", null, str4, strArr, null, null, null);
        if (cursorQuery.moveToFirst()) {
            com.twca.twid.data.entity.e eVar = new com.twca.twid.data.entity.e();
            eVar.f186a = cursorQuery.getLong(cursorQuery.getColumnIndex("tempkeysn"));
            eVar.b = cursorQuery.getString(cursorQuery.getColumnIndex("ubn"));
            eVar.c = a(cursorQuery.getString(cursorQuery.getColumnIndex("csrcn")));
            eVar.g = cursorQuery.getString(cursorQuery.getColumnIndex("keyhash"));
            if (!cursorQuery.isNull(cursorQuery.getColumnIndex("errlimit"))) {
                eVar.j = cursorQuery.getInt(cursorQuery.getColumnIndex("errlimit"));
            }
            eVar.k = cursorQuery.getInt(cursorQuery.getColumnIndex("iserasekey")) > 0;
            eVar.l = cursorQuery.getInt(cursorQuery.getColumnIndex("isdevicebinding"));
            eVar.d = cursorQuery.getInt(cursorQuery.getColumnIndex("pwdcached"));
            boolean z2 = cursorQuery.getInt(cursorQuery.getColumnIndex("pwdset")) > 0;
            eVar.e = z2;
            if (z) {
                if (z2 && com.twca.twid.data.type.c.a(eVar.d) == 2) {
                    try {
                        String strA = com.twca.android.crypto.b.a(eVar.a() ? this.f190a.c(eVar.l) : this.f190a.a(), cursorQuery.getBlob(cursorQuery.getColumnIndex("pwd")));
                        eVar.f = strA;
                        eVar.p = eVar.a() ? this.f190a.a(strA, eVar.l) : this.f190a.a(strA);
                    } catch (com.twca.android.crypto.a e) {
                        throw new b("decrypt temp key pwd error: ", e);
                    }
                } else if (!eVar.e) {
                    eVar.p = eVar.a() ? this.f190a.a(eVar.l) : this.f190a.b();
                }
                eVar.h = cursorQuery.getString(cursorQuery.getColumnIndex("key"));
            }
            eVar.i = cursorQuery.getString(cursorQuery.getColumnIndex("csr"));
            eVar.m = cursorQuery.getString(cursorQuery.getColumnIndex("certname"));
            eVar.n = cursorQuery.getInt(cursorQuery.getColumnIndex("keystore"));
            eVar.o = cursorQuery.getString(cursorQuery.getColumnIndex("keylabel"));
            cursorQuery.close();
            logger.trace("gotTempKey: {}", eVar);
            return eVar;
        }
        cursorQuery.close();
        return null;
    }

    public final String a(String str) throws b {
        f.trace("getUserAttrUserId, userId: {}", str);
        if (str == null) {
            return null;
        }
        if (this.e.containsKey(str)) {
            return this.e.get(str);
        }
        Cursor cursorQuery = this.d.query("user_attrs", new String[]{"value"}, "userid=? and name=?", new String[]{str, "uid"}, null, null, null);
        try {
            if (cursorQuery.moveToFirst()) {
                try {
                    try {
                        String str2 = new String(this.b.b(com.twca.android.util.b.a(cursorQuery.getString(0))), HttpRequest.CHARSET_UTF8);
                        this.e.put(str, str2);
                        return str2;
                    } catch (UnsupportedEncodingException e) {
                        throw new AssertionError(e);
                    }
                } catch (Exception e2) {
                    throw new b("decrypt user attribute error", e2);
                }
            }
            throw new b("invalid userId hash");
        } finally {
            cursorQuery.close();
        }
    }

    public final j a(long j) throws b {
        boolean z;
        f.trace("getWebInfo by sn: {}", Long.valueOf(j));
        Cursor cursorQuery = this.d.query("webs", new String[]{"sn", ImagesContract.URL, "desc", "com", "comno", PushConstants.CHANNEL_STATE, "kind", "certlevel", "authlevel", "businesscode", "twidrule", "outerrule", PushConstants.ICON, "iswebview", "allowwebsn", "authiv", "autoapplycert", "isloading", "isdevicebound", "isneedpwd", "isshowpartnerlist"}, "sn=" + j, null, null, null, null);
        if (cursorQuery.moveToNext()) {
            j jVar = new j();
            jVar.f187a = cursorQuery.getLong(cursorQuery.getColumnIndex("sn"));
            jVar.d = cursorQuery.getString(cursorQuery.getColumnIndex(ImagesContract.URL));
            jVar.e = cursorQuery.getString(cursorQuery.getColumnIndex("desc"));
            cursorQuery.getString(cursorQuery.getColumnIndex("com"));
            jVar.b = cursorQuery.getString(cursorQuery.getColumnIndex("comno"));
            int i = cursorQuery.getInt(cursorQuery.getColumnIndex(PushConstants.CHANNEL_STATE));
            int[] iArrB = com.twca.android.concurrent.b.b(3);
            int length = iArrB.length;
            for (int i2 = 0; i2 < length && com.twca.android.concurrent.b.a(iArrB[i2]) != i; i2++) {
            }
            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("kind"));
            int[] iArrB2 = com.twca.android.concurrent.b.b(2);
            int length2 = iArrB2.length;
            for (int i4 = 0; i4 < length2 && com.twca.android.concurrent.b.a(iArrB2[i4]) != i3; i4++) {
            }
            com.twca.twid.data.type.b.a(cursorQuery.getString(cursorQuery.getColumnIndex("certlevel")));
            com.twca.twid.data.type.b.a(cursorQuery.getString(cursorQuery.getColumnIndex("authlevel")));
            cursorQuery.getString(cursorQuery.getColumnIndex("businesscode"));
            cursorQuery.getString(cursorQuery.getColumnIndex("twidrule"));
            cursorQuery.getString(cursorQuery.getColumnIndex("outerrule"));
            byte[] blob = cursorQuery.getBlob(cursorQuery.getColumnIndex(PushConstants.ICON));
            if (blob == null || blob.length <= 0) {
                z = false;
            } else {
                z = false;
                new BitmapDrawable(BitmapFactory.decodeByteArray(blob, 0, blob.length)).setGravity(119);
            }
            if (cursorQuery.getInt(cursorQuery.getColumnIndex("iswebview")) != 0) {
                z = true;
            }
            jVar.f = z;
            jVar.g = cursorQuery.getString(cursorQuery.getColumnIndex("allowwebsn"));
            jVar.c = cursorQuery.getString(cursorQuery.getColumnIndex("authiv"));
            cursorQuery.getInt(cursorQuery.getColumnIndex("autoapplycert"));
            cursorQuery.getInt(cursorQuery.getColumnIndex("isloading"));
            cursorQuery.getInt(cursorQuery.getColumnIndex("isdevicebound"));
            cursorQuery.getInt(cursorQuery.getColumnIndex("isneedpwd"));
            cursorQuery.getInt(cursorQuery.getColumnIndex("isshowpartnerlist"));
            cursorQuery.close();
            return jVar;
        }
        cursorQuery.close();
        throw new b("web info not exist for sn " + j);
    }

    public final void a(com.twca.twid.data.entity.c cVar) throws b {
        f.debug("insert cert: {}", cVar);
        ContentValues contentValuesB = b(cVar);
        try {
            this.d.beginTransaction();
            String str = cVar.b;
            if (str != null) {
                c(str);
            }
            long jInsert = this.d.insert("certs", (String) null, contentValuesB);
            if (jInsert < 0) {
                throw new b("insert cert error");
            }
            this.d.setTransactionSuccessful();
            cVar.f185a = jInsert;
        } finally {
            this.d.endTransaction();
        }
    }

    public final void a() {
        f.debug("invalidate certs with deviceBinding={} to irreversible.", (Object) 2);
        Cursor cursorQuery = this.d.query("certs", new String[]{"_id"}, "isdevicebinding=2 and state=3", null, null, null, null);
        int count = cursorQuery.getCount();
        long[] jArr = new long[count];
        int i = 0;
        while (cursorQuery.moveToNext()) {
            jArr[i] = cursorQuery.getLong(0);
            i++;
        }
        cursorQuery.close();
        if (count <= 0) {
            f.debug("no certs with deviceBinding=2.");
            return;
        }
        for (int i2 = 0; i2 < count; i2++) {
            Logger logger = f;
            logger.debug("invalidate cert[{}] to irreversible.", Long.valueOf(jArr[i2]));
            long j = jArr[i2];
            com.twca.twid.data.type.d dVar = com.twca.twid.data.type.d.IRREVERSIBLE;
            ContentValues contentValues = new ContentValues();
            contentValues.put(PushConstants.CHANNEL_STATE, (Integer) 11);
            logger.debug("update cert state to {} by id: {}", dVar, Long.valueOf(j));
            this.d.update("certs", contentValues, "_id=" + j, null);
        }
    }

    public final com.twca.twid.data.entity.b a(Cursor cursor) {
        if (cursor.getInt(cursor.getColumnIndex("type")) == 0) {
            com.twca.twid.data.entity.g gVar = new com.twca.twid.data.entity.g();
            gVar.f184a = cursor.getLong(cursor.getColumnIndex("_id"));
            String string = cursor.getString(cursor.getColumnIndex("userid"));
            f.trace("hashed userid: {}", string);
            gVar.b = a(string);
            gVar.c = cursor.getInt(cursor.getColumnIndex(PushConstants.CHANNEL_STATE));
            gVar.d = cursor.getString(cursor.getColumnIndex("cn"));
            cursor.getString(cursor.getColumnIndex("sn"));
            gVar.e = cursor.getString(cursor.getColumnIndex("issdn"));
            gVar.f = cursor.getString(cursor.getColumnIndex("subdn"));
            gVar.g = new Date(cursor.getLong(cursor.getColumnIndex("ntb")));
            gVar.h = new Date(cursor.getLong(cursor.getColumnIndex("nta")));
            cursor.getString(cursor.getColumnIndex("chn"));
            cursor.getString(cursor.getColumnIndex("preauth"));
            cursor.getString(cursor.getColumnIndex("certname"));
            cursor.getInt(cursor.getColumnIndex("pwdcached"));
            gVar.i = cursor.getInt(cursor.getColumnIndex("pwdset")) > 0;
            cursor.getInt(cursor.getColumnIndex("isdevicebinding"));
            cursor.getInt(cursor.getColumnIndex("app_pattern_enabled"));
            String string2 = cursor.getString(cursor.getColumnIndex("certclass"));
            gVar.j = string2;
            if (string2 == null) {
                gVar.j = "0";
            }
            gVar.k = cursor.getLong(cursor.getColumnIndex("certkeyusage"));
            return gVar;
        }
        com.twca.twid.data.entity.d dVar = new com.twca.twid.data.entity.d();
        dVar.f184a = cursor.getLong(cursor.getColumnIndex("_id"));
        String string3 = cursor.getString(cursor.getColumnIndex("userid"));
        f.trace("hashed userid: {}", string3);
        dVar.b = a(string3);
        dVar.c = cursor.getInt(cursor.getColumnIndex(PushConstants.CHANNEL_STATE));
        dVar.d = cursor.getString(cursor.getColumnIndex("cn"));
        cursor.getString(cursor.getColumnIndex("sn"));
        dVar.e = cursor.getString(cursor.getColumnIndex("issdn"));
        dVar.f = cursor.getString(cursor.getColumnIndex("subdn"));
        dVar.g = new Date(cursor.getLong(cursor.getColumnIndex("ntb")));
        dVar.h = new Date(cursor.getLong(cursor.getColumnIndex("nta")));
        cursor.getString(cursor.getColumnIndex("chn"));
        cursor.getString(cursor.getColumnIndex("preauth"));
        cursor.getString(cursor.getColumnIndex("certname"));
        cursor.getInt(cursor.getColumnIndex("pwdcached"));
        dVar.i = cursor.getInt(cursor.getColumnIndex("pwdset")) > 0;
        cursor.getInt(cursor.getColumnIndex("isdevicebinding"));
        cursor.getInt(cursor.getColumnIndex("app_pattern_enabled"));
        String string4 = cursor.getString(cursor.getColumnIndex("certclass"));
        dVar.j = string4;
        if (string4 == null) {
            dVar.j = "0";
        }
        dVar.k = cursor.getLong(cursor.getColumnIndex("certkeyusage"));
        dVar.m = cursor.getString(cursor.getColumnIndex("app_com"));
        dVar.n = cursor.getString(cursor.getColumnIndex("app_comno"));
        return dVar;
    }

    public static ContentValues a(com.twca.twid.data.entity.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sn", Long.valueOf(aVar.f183a));
        contentValues.put("appname", (String) null);
        contentValues.put("appid", (String) null);
        contentValues.put("appcom", (String) null);
        contentValues.put("appcomno", (String) null);
        contentValues.put("desc", (String) null);
        contentValues.put(PushConstants.CHANNEL_STATE, Integer.valueOf(aVar.b));
        contentValues.put("kind", Integer.valueOf(aVar.c));
        contentValues.put("certlevel", (String) null);
        contentValues.put("authlevel", (String) null);
        contentValues.put("businesscode", (String) null);
        contentValues.put("twidrule", (String) null);
        contentValues.put("outerrule", (String) null);
        contentValues.put("urlscheme", (String) null);
        contentValues.put("authiv", (String) null);
        return contentValues;
    }

    public static ContentValues a(i iVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sn", Long.valueOf(iVar.f188a));
        contentValues.put(ImagesContract.URL, iVar.b);
        contentValues.put("desc", iVar.c);
        contentValues.put("com", iVar.d);
        contentValues.put("comno", iVar.e);
        contentValues.put(PushConstants.CHANNEL_STATE, Integer.valueOf(iVar.f));
        contentValues.put("kind", Integer.valueOf(iVar.g));
        com.twca.twid.data.type.b bVar = iVar.h;
        contentValues.put("certlevel", bVar != null ? bVar.toString() : null);
        com.twca.twid.data.type.b bVar2 = iVar.i;
        contentValues.put("authlevel", bVar2 != null ? bVar2.toString() : null);
        contentValues.put("businesscode", iVar.j);
        contentValues.put("twidrule", iVar.k);
        contentValues.put("outerrule", iVar.l);
        contentValues.put(PushConstants.ICON, (byte[]) null);
        contentValues.put("iswebview", Integer.valueOf(iVar.m));
        contentValues.put("allowwebsn", iVar.n);
        contentValues.put("authiv", (String) null);
        contentValues.put("autoapplycert", Integer.valueOf(iVar.o));
        contentValues.put("isloading", Integer.valueOf(iVar.p));
        contentValues.put("isdevicebound", Integer.valueOf(iVar.q));
        contentValues.put("isneedpwd", Integer.valueOf(iVar.r));
        contentValues.put("isshowpartnerlist", Integer.valueOf(iVar.s));
        return contentValues;
    }

    public final boolean a(com.twca.twid.data.entity.c cVar, boolean z) {
        String str = "_id=" + cVar.f185a;
        if (z) {
            if (cVar.A <= 0) {
                f.debug("no need to update cert error try");
                return false;
            }
            cVar.A = 0;
            ContentValues contentValues = new ContentValues();
            contentValues.put("errtry", (Integer) 0);
            f.debug("update cert reset error try by id: {}", Long.valueOf(cVar.f185a));
            return this.d.update("certs", contentValues, str, null) > 0;
        }
        cVar.A++;
        cVar.D = new Date();
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("errtry", Integer.valueOf(cVar.A));
        contentValues2.put("errtime", Long.valueOf(cVar.D.getTime()));
        int i = cVar.B;
        if (i >= 0 && cVar.A >= i) {
            if (cVar.C) {
                cVar.c = 10;
                cVar.y = "";
                contentValues2.put(PushConstants.CHANNEL_STATE, (Integer) 10);
                contentValues2.put("key", "");
            } else {
                cVar.c = 9;
                contentValues2.put(PushConstants.CHANNEL_STATE, (Integer) 9);
            }
        }
        f.debug("update cert error try: {}, state: {} by id: {}", Integer.valueOf(cVar.A), Integer.valueOf(cVar.c), Long.valueOf(cVar.f185a));
        return this.d.update("certs", contentValues2, str, null) > 0;
    }
}
