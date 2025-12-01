package com.twca.twid.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import com.adobe.phonegap.push.PushConstants;
import com.twca.twid.crypto.r;
import com.twca.twid.crypto.u;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.sqlcipher.SQLiteConnection;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import net.zetetic.database.sqlcipher.SQLiteDatabaseHook;
import net.zetetic.database.sqlcipher.SQLiteOpenHelper;
import net.zetetic.database.sqlcipher.SQLiteStatement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class f extends SQLiteOpenHelper {
    public static final Logger d = LoggerFactory.getLogger((Class<?>) f.class);

    /* renamed from: a, reason: collision with root package name */
    public final Context f189a;
    public final u b;
    public final r c;

    public class a implements SQLiteDatabaseHook {
        @Override // net.zetetic.database.sqlcipher.SQLiteDatabaseHook
        public final void postKey(SQLiteConnection sQLiteConnection) {
            try {
                Logger logger = f.d;
                logger.debug("SqlcipherUpdateHook start");
                sQLiteConnection.executeRaw("PRAGMA cipher_migrate", null, null);
                logger.debug("SqlcipherUpdateHook done");
            } catch (Exception e) {
                f.d.error("SqlcipherUpdateHook error.", (Throwable) e);
            }
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteDatabaseHook
        public final void preKey(SQLiteConnection sQLiteConnection) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, u uVar, r rVar) {
        super(context, "twidcert2.db", null, 17);
        rVar.c();
        this.f189a = context;
        this.b = uVar;
        this.c = rVar;
        Logger logger = d;
        rVar.c();
        logger.info("user kpp enabled: {}", Boolean.FALSE);
    }

    public static void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        Cursor cursorQuery = sQLiteDatabase.query("certs", new String[]{"_id", "cert"}, null, null, null, null, null);
        HashMap map = new HashMap();
        while (cursorQuery.moveToNext()) {
            try {
                String strA = com.twca.twid.crypto.f.a(com.twca.twid.crypto.f.a(cursorQuery.getBlob(cursorQuery.getColumnIndex("cert"))));
                map.put(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("_id"))), strA);
                d.debug("cert class: {}", strA);
            } catch (com.twca.android.crypto.a e) {
                d.error("get cert class error", (Throwable) e);
            }
        }
        cursorQuery.close();
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("UPDATE certs SET certclass=? WHERE _id=?");
        for (Map.Entry entry : map.entrySet()) {
            sQLiteStatementCompileStatement.clearBindings();
            sQLiteStatementCompileStatement.bindString(1, (String) entry.getValue());
            sQLiteStatementCompileStatement.bindLong(2, ((Long) entry.getKey()).longValue());
            sQLiteStatementCompileStatement.execute();
        }
        sQLiteStatementCompileStatement.close();
    }

    public static void a(SQLiteDatabase sQLiteDatabase, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        sQLiteDatabase.getClass().getMethod("execSQL", String.class).invoke(sQLiteDatabase, str);
    }

    public static void a(SQLiteDatabase sQLiteDatabase, String str, String str2, HashMap map) {
        Cursor cursorQuery = sQLiteDatabase.query(true, str, new String[]{str2}, null, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            String string = cursorQuery.getString(0);
            if (string != null && !map.containsKey(string)) {
                map.put(string, g.b(string));
            }
        }
        cursorQuery.close();
    }

    public static void b(SQLiteDatabase sQLiteDatabase) throws Exception {
        Long lB;
        Cursor cursorQuery = sQLiteDatabase.query("certs", new String[]{"_id", "cert"}, null, null, null, null, null);
        HashMap map = new HashMap();
        while (cursorQuery.moveToNext()) {
            try {
                lB = com.twca.twid.crypto.f.b(cursorQuery.getBlob(cursorQuery.getColumnIndex("cert")));
            } catch (Exception e) {
                d.error("get cert keyusage error", (Throwable) e);
            }
            if (lB == null) {
                throw new Exception("parse cert keyusage fail.");
            }
            map.put(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("_id"))), lB);
            d.debug("cert keyusage: {}", lB);
        }
        cursorQuery.close();
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("UPDATE certs SET certkeyusage=? WHERE _id=?");
        for (Map.Entry entry : map.entrySet()) {
            sQLiteStatementCompileStatement.clearBindings();
            sQLiteStatementCompileStatement.bindLong(1, ((Long) entry.getValue()).longValue());
            sQLiteStatementCompileStatement.bindLong(2, ((Long) entry.getKey()).longValue());
            sQLiteStatementCompileStatement.execute();
        }
        sQLiteStatementCompileStatement.close();
    }

    public static void b(SQLiteDatabase sQLiteDatabase, String str, String str2, HashMap map) throws SQLException {
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("UPDATE " + str + " SET " + str2 + "=? WHERE " + str2 + "=?");
        for (Map.Entry entry : map.entrySet()) {
            sQLiteStatementCompileStatement.clearBindings();
            sQLiteStatementCompileStatement.bindString(1, (String) entry.getValue());
            sQLiteStatementCompileStatement.bindString(2, (String) entry.getKey());
            sQLiteStatementCompileStatement.execute();
        }
        sQLiteStatementCompileStatement.close();
    }

    public static void c(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", "");
        sQLiteDatabase.update("certs", contentValues, "state=8", null);
    }

    public static void d(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(PushConstants.CHANNEL_STATE, (Integer) 8);
        sQLiteDatabase.update("certs", contentValues, "state=6", null);
    }

    public final void e(SQLiteDatabase sQLiteDatabase) throws SQLException {
        HashMap map = new HashMap();
        a(sQLiteDatabase, "certs", "userid", map);
        a(sQLiteDatabase, "users", "_id", map);
        a(sQLiteDatabase, "com_users", "uid", map);
        a(sQLiteDatabase, "temp_keys", "csrcn", map);
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("INSERT INTO user_attrs VALUES(?,?,?,0)");
        for (Map.Entry entry : map.entrySet()) {
            sQLiteStatementCompileStatement.clearBindings();
            sQLiteStatementCompileStatement.bindString(1, (String) entry.getValue());
            sQLiteStatementCompileStatement.bindString(2, "uid");
            String str = (String) entry.getKey();
            u uVar = this.b;
            if (uVar == null) {
                throw new AssertionError("native crypto lib is required for user attr access");
            }
            try {
                sQLiteStatementCompileStatement.bindString(3, com.twca.android.util.b.a(uVar.a(com.twca.android.util.b.d(str))));
                sQLiteStatementCompileStatement.execute();
            } catch (Exception e) {
                throw new AssertionError(e);
            }
        }
        b(sQLiteDatabase, "certs", "userid", map);
        b(sQLiteDatabase, "users", "_id", map);
        b(sQLiteDatabase, "com_users", "uid", map);
        b(sQLiteDatabase, "temp_keys", "csrcn", map);
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper, androidx.sqlite.db.SupportSQLiteOpenHelper
    public final synchronized SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        d.info("getWritableDatabase called");
        Context context = this.f189a;
        this.c.c();
        File databasePath = context.getDatabasePath("twidcert2.db");
        this.c.c();
        sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(databasePath, this.b.a(), (SQLiteDatabase.CursorFactory) null, (DatabaseErrorHandler) null, new a());
        if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.getVersion() != 17) {
            int version = sQLiteDatabaseOpenOrCreateDatabase.getVersion();
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                if (version == 0) {
                    onCreate(sQLiteDatabaseOpenOrCreateDatabase);
                } else {
                    onUpgrade(sQLiteDatabaseOpenOrCreateDatabase, version, 17);
                }
                sQLiteDatabaseOpenOrCreateDatabase.setVersion(17);
                sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
            } catch (Throwable th) {
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                throw th;
            }
        }
        return sQLiteDatabaseOpenOrCreateDatabase;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        Logger logger = d;
        logger.debug("onCreate db {}, ver {}", (Object) "twidcert3.db", (Object) 17);
        sQLiteDatabase.beginTransaction();
        try {
            try {
                a(sQLiteDatabase, "CREATE TABLE certs (_id INTEGER PRIMARY KEY AUTOINCREMENT,userid TEXT,state INTEGER NOT NULL,cn TEXT NOT NULL,sn TEXT NOT NULL,issdn TEXT NOT NULL,subdn TEXT NOT NULL,type INTEGER NOT NULL,appwebsn INTEGER,registered INTEGER NOT NULL,combinedn TEXT,certlevel INTEGER,authlevel INTEGER,businesscode INTEGER,comno TEXT,raname TEXT,ntb INTEGER NOT NULL,nta INTEGER NOT NULL,chn TEXT,preauth TEXT,certname TEXT,pwdcached INTEGER NOT NULL,pwdset INTEGER NOT NULL,pwd BLOB,key TEXT NOT NULL,cert BLOB,errtry INTEGER NOT NULL,errlimit INTEGER,iserasekey INTEGER NOT NULL,errtime INTEGER,isdevicebinding INTEGER NOT NULL,patternpwd BLOB,certclass TEXT,certkeyusage INTEGER NOT NULL,keystore INTEGER NOT NULL,keylabel TEXT)");
                a(sQLiteDatabase, "CREATE TABLE apps (sn INTEGER,appname TEXT NOT NULL,appid TEXT NOT NULL,appcom TEXT NOT NULL,appcomno TEXT NOT NULL,desc TEXT,state INTEGER NOT NULL,kind INTEGER NOT NULL,certlevel TEXT NOT NULL,authlevel TEXT NOT NULL,businesscode TEXT NOT NULL,twidrule TEXT NOT NULL,outerrule TEXT NOT NULL,urlscheme TEXT NOT NULL,authiv TEXT,PRIMARY KEY(sn) ON CONFLICT REPLACE)");
                a(sQLiteDatabase, "CREATE TABLE users (_id TEXT,PRIMARY KEY(_id) ON CONFLICT REPLACE)");
                a(sQLiteDatabase, "CREATE TABLE user_attrs (userid TEXT,name TEXT NOT NULL,value TEXT,authed INTEGER NOT NULL,PRIMARY KEY(userid,name) ON CONFLICT REPLACE)");
                a(sQLiteDatabase, "CREATE TABLE webs (sn INTEGER,url TEXT NOT NULL,desc TEXT NOT NULL,com TEXT NOT NULL,comno TEXT NOT NULL,state INTEGER NOT NULL,kind INTEGER NOT NULL,certlevel TEXT NOT NULL,authlevel TEXT NOT NULL,businesscode TEXT NOT NULL,twidrule TEXT NOT NULL,outerrule TEXT NOT NULL,icon BLOB,iswebview INTEGER DEFAULT 1 NOT NULL,allowwebsn TEXT NOT NULL,authiv TEXT,autoapplycert INTEGER DEFAULT 0,isloading INTEGER DEFAULT 1,isdevicebound INTEGER DEFAULT 0,isneedpwd INTEGER DEFAULT 0,isshowpartnerlist INTEGER DEFAULT 1,PRIMARY KEY(sn) ON CONFLICT REPLACE)");
                a(sQLiteDatabase, "CREATE TABLE user_webs (userid TEXT NOT NULL,websn INTEGER NOT NULL,priority INTEGER NOT NULL)");
                a(sQLiteDatabase, "CREATE TABLE com_users (comno TEXT NOT NULL,uid TEXT NOT NULL,deviceId TEXT NOT NULL,PRIMARY KEY(comno,uid) ON CONFLICT REPLACE)");
                a(sQLiteDatabase, "CREATE TABLE conf (key TEXT NOT NULL,value TEXT NOT NULL,PRIMARY KEY(key) ON CONFLICT REPLACE)");
                a(sQLiteDatabase, "CREATE VIEW certs_with_app AS SELECT c._id,c.userid,c.state,c.cn,c.sn,c.issdn,c.subdn,c.type,c.ntb,c.nta,c.chn,c.preauth,c.certname,c.pwdcached,c.pwdset,c.isdevicebinding,c.patternpwd NOTNULL AS app_pattern_enabled,c.certclass,c.certkeyusage,c.comno AS comno,b.com AS app_com,b.comno AS app_comno FROM certs AS c LEFT JOIN (SELECT w.sn,w.com,w.comno FROM webs AS w UNION ALL SELECT a.sn,a.appcom,a.appcomno FROM apps AS a) AS b ON c.appwebsn=b.sn");
                a(sQLiteDatabase, "CREATE VIEW certs_with_rule AS SELECT c._id,c.userid,c.state,c.cn,c.sn,c.issdn,c.type,c.combinedn,c.certlevel,c.authlevel,c.businesscode,c.comno,c.ntb,c.nta,b.com AS rule_com,b.comno AS rule_comno FROM certs AS c LEFT JOIN (SELECT w.sn,w.com,w.comno FROM webs AS w UNION ALL SELECT a.sn,a.appcom,a.appcomno FROM apps AS a) AS b ON c.appwebsn=b.sn");
                a(sQLiteDatabase, "CREATE TABLE temp_keys (tempkeysn INTEGER,ubn TEXT,csrcn TEXT,keyhash TEXT NOT NULL,pwdcached INTEGER NOT NULL,pwdset INTEGER NOT NULL,pwd BLOB,key TEXT NOT NULL,csr TEXT,errlimit INTEGER,iserasekey INTEGER NOT NULL,isdevicebinding INTEGER NOT NULL,certname TEXT,keystore INTEGER NOT NULL,keylabel TEXT,PRIMARY KEY(tempkeysn,ubn,csrcn,keyhash) ON CONFLICT REPLACE)");
                sQLiteDatabase.setTransactionSuccessful();
                logger.debug("onCreate db done.");
            } catch (Exception e) {
                d.error("create db schema fail.", (Throwable) e);
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i != i2) {
            Logger logger = d;
            logger.debug("onUpgrade db old ver {}, new ver {}", Integer.valueOf(i), Integer.valueOf(i2));
            sQLiteDatabase.beginTransaction();
            try {
                if (i <= 1 && i2 >= 2) {
                    try {
                        a(sQLiteDatabase, "DROP TABLE user_attrs");
                        a(sQLiteDatabase, "CREATE TABLE user_attrs (userid TEXT,name TEXT NOT NULL,value TEXT,authed INTEGER NOT NULL,PRIMARY KEY(userid,name) ON CONFLICT REPLACE)");
                    } catch (Exception e) {
                        d.error("upgrade db schema fail.", (Throwable) e);
                    }
                }
                if (i <= 2 && i2 >= 3) {
                    a(sQLiteDatabase, "CREATE TABLE com_users (comno TEXT NOT NULL,uid TEXT NOT NULL,deviceId TEXT NOT NULL,PRIMARY KEY(comno,uid) ON CONFLICT REPLACE)");
                    d(sQLiteDatabase);
                }
                if (i <= 3 && i2 >= 4) {
                    a(sQLiteDatabase, "ALTER TABLE user_webs ADD priority INTEGER DEFAULT 0 NOT NULL");
                    a(sQLiteDatabase, "UPDATE user_webs SET priority= ROWID");
                }
                if (i <= 4 && i2 >= 5) {
                    a(sQLiteDatabase, "ALTER TABLE temp_keys ADD csr TEXT");
                }
                if (i <= 5 && i2 >= 6) {
                    a(sQLiteDatabase, "ALTER TABLE webs ADD iswebview INTEGER DEFAULT 1 NOT NULL");
                }
                if (i <= 6 && i2 >= 7) {
                    a(sQLiteDatabase, "UPDATE certs SET userid= SUBSTR(cn,1,10) WHERE type=1 AND userid IS NULL");
                }
                if (i <= 7 && i2 >= 8) {
                    a(sQLiteDatabase, "ALTER TABLE certs ADD errtry INTEGER DEFAULT 0 NOT NULL");
                    a(sQLiteDatabase, "ALTER TABLE certs ADD errlimit INTEGER");
                    a(sQLiteDatabase, "ALTER TABLE certs ADD iserasekey INTEGER DEFAULT 0 NOT NULL");
                    a(sQLiteDatabase, "ALTER TABLE certs ADD errtime INTEGER");
                    a(sQLiteDatabase, "ALTER TABLE certs ADD isdevicebinding INTEGER DEFAULT 0 NOT NULL");
                    a(sQLiteDatabase, "ALTER TABLE temp_keys ADD errlimit INTEGER");
                    a(sQLiteDatabase, "ALTER TABLE temp_keys ADD iserasekey INTEGER DEFAULT 0 NOT NULL");
                    a(sQLiteDatabase, "ALTER TABLE temp_keys ADD isdevicebinding INTEGER DEFAULT 0 NOT NULL");
                }
                if (i <= 8 && i2 >= 9) {
                    e(sQLiteDatabase);
                    c(sQLiteDatabase);
                }
                if (i <= 9 && i2 >= 10) {
                    a(sQLiteDatabase, "ALTER TABLE temp_keys ADD certname TEXT");
                }
                if (i <= 10 && i2 >= 11) {
                    a(sQLiteDatabase, "ALTER TABLE certs ADD patternpwd BLOB");
                }
                if (i <= 11 && i2 >= 12) {
                    a(sQLiteDatabase, "ALTER TABLE certs ADD certclass TEXT");
                    a(sQLiteDatabase, "ALTER TABLE webs ADD allowwebsn TEXT DEFAULT '*' NOT NULL");
                    a(sQLiteDatabase);
                    a(sQLiteDatabase, "DROP VIEW IF EXISTS certs_with_app");
                    a(sQLiteDatabase, "CREATE VIEW certs_with_app AS SELECT c._id,c.userid,c.state,c.cn,c.sn,c.issdn,c.subdn,c.type,c.ntb,c.nta,c.chn,c.preauth,c.certname,c.pwdcached,c.pwdset,c.isdevicebinding,c.patternpwd NOTNULL AS app_pattern_enabled,c.certclass,c.certkeyusage,c.comno AS comno,b.com AS app_com,b.comno AS app_comno FROM certs AS c LEFT JOIN (SELECT w.sn,w.com,w.comno FROM webs AS w UNION ALL SELECT a.sn,a.appcom,a.appcomno FROM apps AS a) AS b ON c.appwebsn=b.sn");
                }
                if (i <= 12 && i2 >= 13) {
                    logger.debug("update db schema to version 13");
                    a(sQLiteDatabase, "ALTER TABLE certs ADD certkeyusage TEXT");
                    a(sQLiteDatabase, "ALTER TABLE apps ADD authiv TEXT");
                    a(sQLiteDatabase, "ALTER TABLE webs ADD authiv TEXT");
                    b(sQLiteDatabase);
                    a(sQLiteDatabase, "DROP VIEW IF EXISTS certs_with_app");
                    a(sQLiteDatabase, "CREATE VIEW certs_with_app AS SELECT c._id,c.userid,c.state,c.cn,c.sn,c.issdn,c.subdn,c.type,c.ntb,c.nta,c.chn,c.preauth,c.certname,c.pwdcached,c.pwdset,c.isdevicebinding,c.patternpwd NOTNULL AS app_pattern_enabled,c.certclass,c.certkeyusage,c.comno AS comno,b.com AS app_com,b.comno AS app_comno FROM certs AS c LEFT JOIN (SELECT w.sn,w.com,w.comno FROM webs AS w UNION ALL SELECT a.sn,a.appcom,a.appcomno FROM apps AS a) AS b ON c.appwebsn=b.sn");
                }
                if (i <= 13 && i2 >= 14) {
                    logger.debug("update db schema to version 14");
                    a(sQLiteDatabase, "CREATE TABLE conf (key TEXT NOT NULL,value TEXT NOT NULL,PRIMARY KEY(key) ON CONFLICT REPLACE)");
                }
                if (i <= 14 && i2 >= 15) {
                    a(sQLiteDatabase, "ALTER TABLE webs ADD autoapplycert INTEGER DEFAULT 0");
                    a(sQLiteDatabase, "ALTER TABLE webs ADD isloading INTEGER DEFAULT 1");
                    a(sQLiteDatabase, "ALTER TABLE webs ADD isdevicebound INTEGER DEFAULT 0");
                    a(sQLiteDatabase, "ALTER TABLE webs ADD isneedpwd INTEGER DEFAULT 0");
                    a(sQLiteDatabase, "ALTER TABLE webs ADD isshowpartnerlist INTEGER DEFAULT 1");
                }
                if (i <= 15 && i2 >= 16) {
                    a(sQLiteDatabase, "DROP VIEW IF EXISTS certs_with_app");
                    a(sQLiteDatabase, "CREATE VIEW certs_with_app AS SELECT c._id,c.userid,c.state,c.cn,c.sn,c.issdn,c.subdn,c.type,c.ntb,c.nta,c.chn,c.preauth,c.certname,c.pwdcached,c.pwdset,c.isdevicebinding,c.patternpwd NOTNULL AS app_pattern_enabled,c.certclass,c.certkeyusage,c.comno AS comno,b.com AS app_com,b.comno AS app_comno FROM certs AS c LEFT JOIN (SELECT w.sn,w.com,w.comno FROM webs AS w UNION ALL SELECT a.sn,a.appcom,a.appcomno FROM apps AS a) AS b ON c.appwebsn=b.sn");
                }
                if (i <= 16) {
                    a(sQLiteDatabase, "ALTER TABLE certs ADD keystore INTEGER DEFAULT 0");
                    a(sQLiteDatabase, "ALTER TABLE certs ADD keylabel TEXT");
                    a(sQLiteDatabase, "ALTER TABLE temp_keys ADD keystore INTEGER DEFAULT 0");
                    a(sQLiteDatabase, "ALTER TABLE temp_keys ADD keylabel TEXT");
                }
                sQLiteDatabase.setTransactionSuccessful();
                logger.debug("onUpgrade db done.");
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }
}
