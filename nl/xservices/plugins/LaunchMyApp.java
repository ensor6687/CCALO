package nl.xservices.plugins;

import android.content.Intent;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URLEncoder;
import java.util.Locale;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaActivity;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;
import org.bouncycastle.math.ec.rfc8032.Ed448;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class LaunchMyApp extends CordovaPlugin {
    private static final String ACTION_CHECKINTENT = "checkIntent";
    private static final String ACTION_CLEARINTENT = "clearIntent";
    private static final String ACTION_GETLASTINTENT = "getLastIntent";
    private String lastIntentString = null;
    private boolean resetIntent;

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        this.resetIntent = this.preferences.getBoolean("resetIntent", false) || this.preferences.getBoolean("CustomURLSchemePluginClearsAndroidIntent", false);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (ACTION_CLEARINTENT.equalsIgnoreCase(str)) {
            Intent intent = ((CordovaActivity) this.webView.getContext()).getIntent();
            if (this.resetIntent) {
                intent.setData(null);
            }
            return true;
        }
        if (ACTION_CHECKINTENT.equalsIgnoreCase(str)) {
            Intent intent2 = ((CordovaActivity) this.webView.getContext()).getIntent();
            String dataString = intent2.getDataString();
            if (dataString == null || intent2.getScheme() == null) {
                callbackContext.error("App was not started via the launchmyapp URL scheme. Ignoring this errorcallback is the best approach.");
            } else {
                this.lastIntentString = dataString;
                callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, intent2.getDataString()));
            }
            return true;
        }
        if (ACTION_GETLASTINTENT.equalsIgnoreCase(str)) {
            if (this.lastIntentString != null) {
                callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, this.lastIntentString));
            } else {
                callbackContext.error("No intent received so far.");
            }
            return true;
        }
        callbackContext.error("This plugin only responds to the checkIntent action.");
        return false;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onNewIntent(Intent intent) {
        String dataString = intent.getDataString();
        if (dataString == null || intent.getScheme() == null) {
            return;
        }
        if (this.resetIntent) {
            intent.setData(null);
        }
        try {
            StringWriter stringWriter = new StringWriter(dataString.length() * 2);
            escapeJavaStyleString(stringWriter, dataString, true, false);
            this.webView.loadUrl("javascript:handleOpenURL('" + URLEncoder.encode(stringWriter.toString()) + "');");
        } catch (IOException unused) {
        }
    }

    private static void escapeJavaStyleString(Writer writer, String str, boolean z, boolean z2) throws IOException {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null");
        }
        if (str == null) {
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt > 4095) {
                writer.write("\\u" + hex(cCharAt));
            } else if (cCharAt > 255) {
                writer.write("\\u0" + hex(cCharAt));
            } else if (cCharAt > 127) {
                writer.write("\\u00" + hex(cCharAt));
            } else if (cCharAt < ' ') {
                switch (cCharAt) {
                    case '\b':
                        writer.write(92);
                        writer.write(98);
                        break;
                    case '\t':
                        writer.write(92);
                        writer.write(116);
                        break;
                    case '\n':
                        writer.write(92);
                        writer.write(110);
                        break;
                    case 11:
                    default:
                        if (cCharAt > 15) {
                            writer.write("\\u00" + hex(cCharAt));
                            break;
                        } else {
                            writer.write("\\u000" + hex(cCharAt));
                            break;
                        }
                    case '\f':
                        writer.write(92);
                        writer.write(102);
                        break;
                    case '\r':
                        writer.write(92);
                        writer.write(Ed448.SIGNATURE_SIZE);
                        break;
                }
            } else if (cCharAt == '\"') {
                writer.write(92);
                writer.write(34);
            } else if (cCharAt == '\'') {
                if (z) {
                    writer.write(92);
                }
                writer.write(39);
            } else if (cCharAt == '/') {
                if (z2) {
                    writer.write(92);
                }
                writer.write(47);
            } else if (cCharAt == '\\') {
                writer.write(92);
                writer.write(92);
            } else {
                writer.write(cCharAt);
            }
        }
    }

    private static String hex(char c) {
        return Integer.toHexString(c).toUpperCase(Locale.ENGLISH);
    }
}
