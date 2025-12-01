package androidx.core.app;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import com.silkimen.http.HttpRequest;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class AppLocalesStorageHelper {
    static final String APPLICATION_LOCALES_RECORD_FILE = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
    static final boolean DEBUG = false;
    static final String LOCALE_RECORD_ATTRIBUTE_TAG = "application_locales";
    static final String LOCALE_RECORD_FILE_TAG = "locales";
    static final String TAG = "AppLocalesStorageHelper";
    private static final Object sAppLocaleStorageSync = new Object();

    private AppLocalesStorageHelper() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r6 = r5.getAttributeValue(null, androidx.core.app.AppLocalesStorageHelper.LOCALE_RECORD_ATTRIBUTE_TAG);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String readLocales(android.content.Context r8) {
        /*
            java.lang.Object r7 = androidx.core.app.AppLocalesStorageHelper.sAppLocaleStorageSync
            monitor-enter(r7)
            java.lang.String r6 = ""
            java.lang.String r0 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r4 = r8.openFileInput(r0)     // Catch: java.io.FileNotFoundException -> L66 java.lang.Throwable -> L68
            org.xmlpull.v1.XmlPullParser r5 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L5f
            java.lang.String r0 = "UTF-8"
            r5.setInput(r4, r0)     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L5f
            int r3 = r5.getDepth()     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L5f
        L18:
            int r2 = r5.next()     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L5f
            r0 = 1
            if (r2 == r0) goto L41
            r1 = 3
            if (r2 != r1) goto L28
            int r0 = r5.getDepth()     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L5f
            if (r0 <= r3) goto L41
        L28:
            if (r2 == r1) goto L18
            r0 = 4
            if (r2 != r0) goto L2e
            goto L18
        L2e:
            java.lang.String r1 = r5.getName()     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L5f
            java.lang.String r0 = "locales"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L5f
            if (r0 == 0) goto L18
            java.lang.String r1 = "application_locales"
            r0 = 0
            java.lang.String r6 = r5.getAttributeValue(r0, r1)     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L5f
        L41:
            if (r4 == 0) goto L50
            goto L4d
        L44:
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r0 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            android.util.Log.w(r1, r0)     // Catch: java.lang.Throwable -> L5f
            if (r4 == 0) goto L50
        L4d:
            r4.close()     // Catch: java.io.IOException -> L50 java.lang.Throwable -> L68
        L50:
            boolean r0 = r6.isEmpty()     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L58
        L56:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L68
            goto L5e
        L58:
            java.lang.String r0 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r0)     // Catch: java.lang.Throwable -> L68
            goto L56
        L5e:
            return r6
        L5f:
            r0 = move-exception
            if (r4 == 0) goto L65
            r4.close()     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L68
        L65:
            throw r0     // Catch: java.lang.Throwable -> L68
        L66:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L68
            return r6
        L68:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L68
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppLocalesStorageHelper.readLocales(android.content.Context):java.lang.String");
    }

    public static void persistLocales(Context context, String str) {
        synchronized (sAppLocaleStorageSync) {
            if (str.equals("")) {
                context.deleteFile(APPLICATION_LOCALES_RECORD_FILE);
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(APPLICATION_LOCALES_RECORD_FILE, 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument(HttpRequest.CHARSET_UTF8, true);
                        xmlSerializerNewSerializer.startTag(null, LOCALE_RECORD_FILE_TAG);
                        xmlSerializerNewSerializer.attribute(null, LOCALE_RECORD_ATTRIBUTE_TAG, str);
                        xmlSerializerNewSerializer.endTag(null, LOCALE_RECORD_FILE_TAG);
                        xmlSerializerNewSerializer.endDocument();
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    Log.w(TAG, "Storing App Locales : Failed to persist app-locales in storage ", e);
                    if (fileOutputStreamOpenFileOutput != null) {
                    }
                }
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (FileNotFoundException unused3) {
                Log.w(TAG, String.format("Storing App Locales : FileNotFoundException: Cannot open file %s for writing ", APPLICATION_LOCALES_RECORD_FILE));
            }
        }
    }
}
