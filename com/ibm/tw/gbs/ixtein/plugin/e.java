package com.ibm.tw.gbs.ixtein.plugin;

import android.app.Activity;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import org.apache.commons.io.IOUtils;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e extends AbstractC0096c {
    public static String a(FileInputStream fileInputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line).append(IOUtils.LINE_SEPARATOR_UNIX);
        }
    }

    public final void b(CallbackContext callbackContext) {
        try {
            callbackContext.success(String.valueOf(Settings.System.getFloat(((Activity) this.f21a.getContext()).getContentResolver(), "font_scale")));
        } catch (Exception e) {
            Log.i("###CALLBACK", "Error " + e.getMessage());
            Log.e(JWKParameterNames.RSA_EXPONENT, "Error: ", e);
        }
    }

    public final void a(CallbackContext callbackContext) throws IOException {
        String strA;
        String str = ((Activity) this.f21a.getContext()).getFilesDir().getAbsolutePath() + "/directupdate/logcat.txt";
        Log.d("IXTEIN", "write logcat to " + str);
        Runtime.getRuntime().exec(new String[]{"logcat", "| grep", ((Activity) this.f21a.getContext()).getPackageName(), "-f", str});
        File file = new File(str);
        if (file.exists()) {
            Log.d("IXTEIN", "File exist!! ");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                strA = a(fileInputStream);
                fileInputStream.close();
            } catch (Exception unused) {
                fileInputStream.close();
                strA = "";
            } catch (Throwable th) {
                fileInputStream.close();
                throw th;
            }
            callbackContext.success(strA);
        }
        callbackContext.success("");
    }

    @Override // com.ibm.tw.gbs.ixtein.plugin.AbstractC0096c
    public final void a(JSONArray jSONArray, CallbackContext callbackContext) {
        String strA;
        try {
            String string = jSONArray.get(0).toString();
            if ("getMacAddress".equals(string)) {
                Log.d("IXTEIN", "##$## execute device task : GET_MAC_ADDRESS");
                strA = a("wlan0");
                a("eth0");
            } else if ("getFileList".equals(string)) {
                Log.d("IXTEIN", "##$## execute device task : GET_FILE_LIST");
                strA = a("wlan0");
                a("eth0");
            } else {
                if ("deviceLog".equals(string)) {
                    Log.d("IXTEIN", "##$## execute device task : DEVICE_LOG");
                    a(callbackContext);
                    return;
                }
                if ("fontsize".equals(string)) {
                    Log.d("IXTEIN", "##$## execute device task : FONT_SIZE");
                    b(callbackContext);
                    return;
                } else {
                    if ("networkInformation".equals(string)) {
                        Log.d("IXTEIN", "##$## execute device task : NETWORK_INFOMATION");
                        try {
                            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, a(((ConnectivityManager) ((Activity) this.f21a.getContext()).getSystemService("connectivity")).getActiveNetworkInfo())));
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
            }
            callbackContext.success(strA);
        } catch (Exception e2) {
            Log.e("IXTEIN", e2.getMessage());
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, e2.getMessage()));
        }
    }

    public static String a(String str) throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.getName().equals(str)) {
                    byte[] hardwareAddress = networkInterfaceNextElement.getHardwareAddress();
                    StringBuilder sb = new StringBuilder();
                    for (byte b : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "<EMPTY>";
        } catch (SocketException e) {
            Log.e("Socket", "Get Mac Address Error", e);
            return "<ERROR>";
        }
    }

    public final String a(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnected()) {
            return "none";
        }
        String lowerCase = networkInfo.getTypeName().toLowerCase();
        if (lowerCase.equals("wifi")) {
            return "wifi";
        }
        if (lowerCase.toLowerCase().equals("ethernet") || lowerCase.toLowerCase().startsWith("eth")) {
            return "ethernet";
        }
        if (lowerCase.equals("mobile") || lowerCase.equals("cellular")) {
            TelephonyManager telephonyManager = (TelephonyManager) ((Activity) this.f21a.getContext()).getSystemService("phone");
            if (ActivityCompat.checkSelfPermission((Activity) this.f21a.getContext(), "android.permission.READ_PHONE_STATE") != 0) {
                return "no-permission";
            }
            int dataNetworkType = telephonyManager.getDataNetworkType();
            if (dataNetworkType != 0) {
                if (dataNetworkType == 20) {
                    return "5g";
                }
                switch (dataNetworkType) {
                }
                return "none";
            }
        }
        return "unknown";
    }
}
