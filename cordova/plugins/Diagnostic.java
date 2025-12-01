package cordova.plugins;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import com.adobe.phonegap.push.PushConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.apache.commons.io.IOUtils;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Diagnostic extends CordovaPlugin {
    private static final String BLUETOOTH_STATE_POWERED_OFF = "powered_off";
    private static final String BLUETOOTH_STATE_POWERED_ON = "powered_on";
    private static final String BLUETOOTH_STATE_POWERING_OFF = "powering_off";
    private static final String BLUETOOTH_STATE_POWERING_ON = "powering_on";
    private static final String BLUETOOTH_STATE_UNKNOWN = "unknown";
    private static final Integer GET_EXTERNAL_SD_CARD_DETAILS_PERMISSION_REQUEST;
    private static final String LOCATION_MODE_BATTERY_SAVING = "battery_saving";
    private static final String LOCATION_MODE_DEVICE_ONLY = "device_only";
    private static final String LOCATION_MODE_HIGH_ACCURACY = "high_accuracy";
    private static final String LOCATION_MODE_OFF = "location_off";
    private static final String LOCATION_MODE_UNKNOWN = "unknown";
    public static final String NFC_STATE_OFF = "powered_off";
    public static final String NFC_STATE_ON = "powered_on";
    public static final String NFC_STATE_TURNING_OFF = "powering_off";
    public static final String NFC_STATE_TURNING_ON = "powering_on";
    public static final String NFC_STATE_UNKNOWN = "unknown";
    public static final int NFC_STATE_VALUE_OFF = 1;
    public static final int NFC_STATE_VALUE_ON = 3;
    public static final int NFC_STATE_VALUE_TURNING_OFF = 4;
    public static final int NFC_STATE_VALUE_TURNING_ON = 2;
    public static final int NFC_STATE_VALUE_UNKNOWN = 0;
    private static final String STATUS_DENIED = "DENIED";
    private static final String STATUS_GRANTED = "GRANTED";
    private static final String STATUS_NOT_REQUESTED_OR_DENIED_ALWAYS = "STATUS_NOT_REQUESTED_OR_DENIED_ALWAYS";
    public static final String TAG = "Diagnostic";
    private static String externalStoragePermission = null;
    private static String gpsLocationPermission = null;
    public static Diagnostic instance = null;
    public static LocationManager locationManager = null;
    private static String networkLocationPermission = null;
    public static NfcManager nfcManager = null;
    private static final Map<String, String> permissionsMap;
    protected CallbackContext currentContext;
    private HashMap<String, CallbackContext> callbackContexts = new HashMap<>();
    private HashMap<String, JSONObject> permissionStatuses = new HashMap<>();
    private boolean bluetoothListenerInitialized = false;
    private String currentLocationMode = null;
    private String currentNFCState = "unknown";
    private final BroadcastReceiver blueoothStateChangeReceiver = new BroadcastReceiver() { // from class: cordova.plugins.Diagnostic.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str;
            if (intent.getAction().equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE)) {
                    case 10:
                        str = "powered_off";
                        break;
                    case 11:
                        str = "powering_on";
                        break;
                    case 12:
                        str = "powered_on";
                        break;
                    case 13:
                        str = "powering_off";
                        break;
                    default:
                        str = "unknown";
                        break;
                }
                Diagnostic.instance.executeGlobalJavascript("_onBluetoothStateChange(\"" + str + "\");");
            }
        }
    };

    static {
        HashMap map = new HashMap();
        addBiDirMapEntry(map, "READ_CALENDAR", "android.permission.READ_CALENDAR");
        addBiDirMapEntry(map, "WRITE_CALENDAR", "android.permission.WRITE_CALENDAR");
        addBiDirMapEntry(map, "CAMERA", "android.permission.CAMERA");
        addBiDirMapEntry(map, "READ_CONTACTS", "android.permission.READ_CONTACTS");
        addBiDirMapEntry(map, "WRITE_CONTACTS", "android.permission.WRITE_CONTACTS");
        addBiDirMapEntry(map, "GET_ACCOUNTS", "android.permission.GET_ACCOUNTS");
        addBiDirMapEntry(map, "ACCESS_FINE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");
        addBiDirMapEntry(map, "ACCESS_COARSE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
        addBiDirMapEntry(map, "RECORD_AUDIO", "android.permission.RECORD_AUDIO");
        addBiDirMapEntry(map, "READ_PHONE_STATE", "android.permission.READ_PHONE_STATE");
        addBiDirMapEntry(map, "CALL_PHONE", "android.permission.CALL_PHONE");
        addBiDirMapEntry(map, "ADD_VOICEMAIL", "com.android.voicemail.permission.ADD_VOICEMAIL");
        addBiDirMapEntry(map, "USE_SIP", "android.permission.USE_SIP");
        addBiDirMapEntry(map, "PROCESS_OUTGOING_CALLS", "android.permission.PROCESS_OUTGOING_CALLS");
        addBiDirMapEntry(map, "SEND_SMS", "android.permission.SEND_SMS");
        addBiDirMapEntry(map, "RECEIVE_SMS", "android.permission.RECEIVE_SMS");
        addBiDirMapEntry(map, "READ_SMS", "android.permission.READ_SMS");
        addBiDirMapEntry(map, "RECEIVE_WAP_PUSH", "android.permission.RECEIVE_WAP_PUSH");
        addBiDirMapEntry(map, "RECEIVE_MMS", "android.permission.RECEIVE_MMS");
        addBiDirMapEntry(map, "WRITE_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE");
        addBiDirMapEntry(map, "READ_CALL_LOG", "android.permission.READ_CALL_LOG");
        addBiDirMapEntry(map, "WRITE_CALL_LOG", "android.permission.WRITE_CALL_LOG");
        addBiDirMapEntry(map, "READ_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        addBiDirMapEntry(map, "BODY_SENSORS", "android.permission.BODY_SENSORS");
        addBiDirMapEntry(map, "BLUETOOTH_SCAN", "android.permission.BLUETOOTH_SCAN");
        addBiDirMapEntry(map, "POST_NOTIFICATIONS", "android.permission.POST_NOTIFICATIONS");
        addBiDirMapEntry(map, "READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_AUDIO");
        addBiDirMapEntry(map, "READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_IMAGES");
        addBiDirMapEntry(map, "READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VIDEO");
        addBiDirMapEntry(map, "READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        permissionsMap = Collections.unmodifiableMap(map);
        gpsLocationPermission = "ACCESS_FINE_LOCATION";
        networkLocationPermission = "ACCESS_COARSE_LOCATION";
        externalStoragePermission = "READ_EXTERNAL_STORAGE";
        GET_EXTERNAL_SD_CARD_DETAILS_PERMISSION_REQUEST = 1000;
        instance = null;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        Log.d(TAG, "initialize()");
        instance = this;
        locationManager = (LocationManager) this.f221cordova.getActivity().getSystemService(FirebaseAnalytics.Param.LOCATION);
        nfcManager = (NfcManager) this.f221cordova.getActivity().getApplicationContext().getSystemService("nfc");
        this.currentNFCState = isNFCAvailable() ? "powered_on" : "powered_off";
        super.initialize(cordovaInterface, cordovaWebView);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onDestroy() {
        try {
            if (this.bluetoothListenerInitialized) {
                this.f221cordova.getActivity().unregisterReceiver(this.blueoothStateChangeReceiver);
            }
        } catch (Exception e) {
            Log.w(TAG, "Unable to unregister Bluetooth receiver: " + e.getMessage());
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        this.currentContext = callbackContext;
        try {
            if (str.equals("switchToSettings")) {
                switchToAppSettings();
                callbackContext.success();
            } else if (str.equals("switchToLocationSettings")) {
                switchToLocationSettings();
                callbackContext.success();
            } else if (str.equals("switchToMobileDataSettings")) {
                switchToMobileDataSettings();
                callbackContext.success();
            } else if (str.equals("switchToBluetoothSettings")) {
                switchToBluetoothSettings();
                callbackContext.success();
            } else if (str.equals("switchToWifiSettings")) {
                switchToWifiSettings();
                callbackContext.success();
            } else if (str.equals("switchToWirelessSettings")) {
                switchToWirelessSettings();
                callbackContext.success();
            } else if (str.equals("switchToNFCSettings")) {
                switchToNFCSettings();
                callbackContext.success();
            } else if (str.equals("isLocationAvailable")) {
                callbackContext.success((isGpsLocationAvailable() || isNetworkLocationAvailable()) ? 1 : 0);
            } else if (str.equals("isLocationEnabled")) {
                callbackContext.success((isGpsLocationEnabled() || isNetworkLocationEnabled()) ? 1 : 0);
            } else if (str.equals("isGpsLocationAvailable")) {
                callbackContext.success(isGpsLocationAvailable() ? 1 : 0);
            } else if (str.equals("isNetworkLocationAvailable")) {
                callbackContext.success(isNetworkLocationAvailable() ? 1 : 0);
            } else if (str.equals("isGpsLocationEnabled")) {
                callbackContext.success(isGpsLocationEnabled() ? 1 : 0);
            } else if (str.equals("isNetworkLocationEnabled")) {
                callbackContext.success(isNetworkLocationEnabled() ? 1 : 0);
            } else if (str.equals("getLocationMode")) {
                callbackContext.success(getLocationModeName());
            } else if (str.equals("isDataRoamingEnabled")) {
                callbackContext.success(isDataRoamingEnabled() ? 1 : 0);
            } else if (str.equals("isWifiAvailable")) {
                callbackContext.success(isWifiAvailable() ? 1 : 0);
            } else if (str.equals("isCameraPresent")) {
                callbackContext.success(isCameraPresent() ? 1 : 0);
            } else if (str.equals("isBluetoothAvailable")) {
                callbackContext.success(isBluetoothAvailable() ? 1 : 0);
            } else if (str.equals("isBluetoothEnabled")) {
                callbackContext.success(isBluetoothEnabled() ? 1 : 0);
            } else if (str.equals("hasBluetoothSupport")) {
                callbackContext.success(hasBluetoothSupport() ? 1 : 0);
            } else if (str.equals("hasBluetoothLESupport")) {
                callbackContext.success(hasBluetoothLESupport() ? 1 : 0);
            } else if (str.equals("hasBluetoothLEPeripheralSupport")) {
                callbackContext.success(hasBluetoothLEPeripheralSupport() ? 1 : 0);
            } else if (str.equals("setWifiState")) {
                setWifiState(jSONArray.getBoolean(0));
                callbackContext.success();
            } else if (str.equals("setBluetoothState")) {
                setBluetoothState(jSONArray.getBoolean(0));
                callbackContext.success();
            } else if (str.equals("getBluetoothState")) {
                callbackContext.success(getBluetoothState());
            } else if (str.equals("initializeBluetoothListener")) {
                initializeBluetoothListener();
                callbackContext.success();
            } else if (str.equals("getPermissionAuthorizationStatus")) {
                getPermissionAuthorizationStatus(jSONArray);
            } else if (str.equals("getPermissionsAuthorizationStatus")) {
                getPermissionsAuthorizationStatus(jSONArray);
            } else if (str.equals("requestRuntimePermission")) {
                requestRuntimePermission(jSONArray);
            } else if (str.equals("requestRuntimePermissions")) {
                requestRuntimePermissions(jSONArray);
            } else if (str.equals("getExternalSdCardDetails")) {
                getExternalSdCardDetails();
            } else if (str.equals("isNFCPresent")) {
                callbackContext.success(isNFCPresent() ? 1 : 0);
            } else if (str.equals("isNFCEnabled")) {
                callbackContext.success(isNFCEnabled() ? 1 : 0);
            } else if (str.equals("isNFCAvailable")) {
                callbackContext.success(isNFCAvailable() ? 1 : 0);
            } else if (str.equals("isRemoteNotificationsEnabled")) {
                callbackContext.success(isRemoteNotificationsEnabled() ? 1 : 0);
            } else if (str.equals("isADBModeEnabled")) {
                callbackContext.success(isADBModeEnabled() ? 1 : 0);
            } else {
                if (!str.equals("isDeviceRooted")) {
                    handleError("Invalid action");
                    return false;
                }
                callbackContext.success(isDeviceRooted() ? 1 : 0);
            }
            return true;
        } catch (Exception e) {
            handleError("Exception occurred: ".concat(e.getMessage()));
            return false;
        }
    }

    public boolean isGpsLocationAvailable() throws Exception {
        boolean z = isGpsLocationEnabled() && isLocationAuthorized();
        Log.d(TAG, "GPS location available: " + z);
        return z;
    }

    public boolean isGpsLocationEnabled() throws Exception {
        int locationMode = getLocationMode();
        boolean z = true;
        if (locationMode != 3 && locationMode != 1) {
            z = false;
        }
        Log.d(TAG, "GPS location setting enabled: " + z);
        return z;
    }

    public boolean isNetworkLocationAvailable() throws Exception {
        boolean z = isNetworkLocationEnabled() && isLocationAuthorized();
        Log.d(TAG, "Network location available: " + z);
        return z;
    }

    public boolean isNetworkLocationEnabled() throws Exception {
        int locationMode = getLocationMode();
        boolean z = locationMode == 3 || locationMode == 2;
        Log.d(TAG, "Network location setting enabled: " + z);
        return z;
    }

    public String getLocationModeName() throws Exception {
        String str;
        int locationMode = getLocationMode();
        if (locationMode == 0) {
            str = LOCATION_MODE_OFF;
        } else if (locationMode == 1) {
            str = LOCATION_MODE_DEVICE_ONLY;
        } else if (locationMode == 2) {
            str = LOCATION_MODE_BATTERY_SAVING;
        } else if (locationMode == 3) {
            str = LOCATION_MODE_HIGH_ACCURACY;
        } else {
            str = "unknown";
        }
        this.currentLocationMode = str;
        return str;
    }

    public void notifyLocationStateChange() {
        try {
            if (getLocationModeName().equals(this.currentLocationMode)) {
                return;
            }
            Log.d(TAG, "Location mode change to: " + getLocationModeName());
            executeGlobalJavascript("_onLocationStateChange(\"" + getLocationModeName() + "\");");
        } catch (Exception e) {
            Log.e(TAG, "Error retrieving current location mode on location state change: " + e.toString());
        }
    }

    public boolean isDataRoamingEnabled() throws Exception {
        return Settings.Global.getInt(this.f221cordova.getActivity().getContentResolver(), "data_roaming", 0) == 1;
    }

    public boolean isWifiAvailable() {
        return ((WifiManager) this.f221cordova.getActivity().getApplicationContext().getSystemService("wifi")).isWifiEnabled();
    }

    public boolean isCameraPresent() {
        return this.f221cordova.getActivity().getPackageManager().hasSystemFeature("android.hardware.camera");
    }

    public boolean isBluetoothAvailable() {
        return hasBluetoothSupport() && isBluetoothEnabled();
    }

    public boolean isBluetoothEnabled() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }

    public boolean hasBluetoothSupport() {
        return this.f221cordova.getActivity().getPackageManager().hasSystemFeature("android.hardware.bluetooth");
    }

    public boolean hasBluetoothLESupport() {
        return this.f221cordova.getActivity().getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public boolean hasBluetoothLEPeripheralSupport() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isMultipleAdvertisementSupported();
    }

    public void switchToAppSettings() {
        Log.d(TAG, "Switch to App Settings");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.f221cordova.getActivity().getPackageName(), null));
        this.f221cordova.getActivity().startActivity(intent);
    }

    public void switchToLocationSettings() {
        Log.d(TAG, "Switch to Location Settings");
        this.f221cordova.getActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    public void switchToMobileDataSettings() {
        Log.d(TAG, "Switch to Mobile Data Settings");
        this.f221cordova.getActivity().startActivity(new Intent("android.settings.DATA_ROAMING_SETTINGS"));
    }

    public void switchToBluetoothSettings() {
        Log.d(TAG, "Switch to Bluetooth Settings");
        this.f221cordova.getActivity().startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
    }

    public void switchToWifiSettings() {
        Log.d(TAG, "Switch to Wifi Settings");
        this.f221cordova.getActivity().startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    public void switchToWirelessSettings() {
        Log.d(TAG, "Switch to wireless Settings");
        this.f221cordova.getActivity().startActivity(new Intent("android.settings.WIRELESS_SETTINGS"));
    }

    public void switchToNFCSettings() {
        Log.d(TAG, "Switch to NFC Settings");
        new Intent("android.settings.WIRELESS_SETTINGS");
        this.f221cordova.getActivity().startActivity(new Intent("android.settings.NFC_SETTINGS"));
    }

    public void setWifiState(boolean z) {
        WifiManager wifiManager = (WifiManager) this.f221cordova.getActivity().getApplicationContext().getSystemService("wifi");
        if (!z || wifiManager.isWifiEnabled()) {
            if (z || !wifiManager.isWifiEnabled()) {
                return;
            }
            wifiManager.setWifiEnabled(false);
            return;
        }
        wifiManager.setWifiEnabled(true);
    }

    public static boolean setBluetoothState(boolean z) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        boolean zIsEnabled = defaultAdapter.isEnabled();
        if (z && !zIsEnabled) {
            return defaultAdapter.enable();
        }
        if (z || !zIsEnabled) {
            return true;
        }
        return defaultAdapter.disable();
    }

    public String getBluetoothState() {
        if (hasBluetoothSupport()) {
            switch (BluetoothAdapter.getDefaultAdapter().getState()) {
                case 10:
                    return "powered_off";
                case 11:
                    return "powering_on";
                case 12:
                    return "powered_on";
                case 13:
                    return "powering_off";
            }
        }
        return "unknown";
    }

    public void getPermissionsAuthorizationStatus(JSONArray jSONArray) throws Exception {
        this.currentContext.success(_getPermissionsAuthorizationStatus(jsonArrayToStringArray(jSONArray.getJSONArray(0))));
    }

    public void getPermissionAuthorizationStatus(JSONArray jSONArray) throws Exception {
        String string = jSONArray.getString(0);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(string);
        this.currentContext.success(_getPermissionsAuthorizationStatus(jsonArrayToStringArray(jSONArray2)).getString(string));
    }

    public void requestRuntimePermissions(JSONArray jSONArray) throws Exception {
        _requestRuntimePermissions(jSONArray.getJSONArray(0), storeContextByRequestId());
    }

    public void requestRuntimePermission(JSONArray jSONArray) throws Exception {
        requestRuntimePermission(jSONArray.getString(0));
    }

    public void requestRuntimePermission(String str) throws Exception {
        requestRuntimePermission(str, storeContextByRequestId());
    }

    public void requestRuntimePermission(String str, int i) throws Exception {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        _requestRuntimePermissions(jSONArray, i);
    }

    public void getExternalSdCardDetails() throws Exception {
        String str = permissionsMap.get(externalStoragePermission);
        if (hasPermission(str)) {
            _getExternalSdCardDetails();
        } else {
            requestRuntimePermission(str, GET_EXTERNAL_SD_CARD_DETAILS_PERMISSION_REQUEST.intValue());
        }
    }

    public boolean isNFCPresent() {
        try {
            return nfcManager.getDefaultAdapter() != null;
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
            return false;
        }
    }

    public boolean isNFCEnabled() {
        try {
            NfcAdapter defaultAdapter = nfcManager.getDefaultAdapter();
            if (defaultAdapter != null) {
                return defaultAdapter.isEnabled();
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
            return false;
        }
    }

    public boolean isNFCAvailable() {
        return isNFCPresent() && isNFCEnabled();
    }

    public void notifyNFCStateChange(String str) {
        try {
            if (str != this.currentNFCState) {
                Log.d(TAG, "NFC state changed to: " + str);
                executeGlobalJavascript("_onNFCStateChange(\"" + str + "\");");
                this.currentNFCState = str;
            }
        } catch (Exception e) {
            Log.e(TAG, "Error retrieving current NFC state on state change: " + e.toString());
        }
    }

    public boolean isRemoteNotificationsEnabled() {
        NotificationManager notificationManager = (NotificationManager) this.f221cordova.getActivity().getApplicationContext().getSystemService("notification");
        if (!notificationManager.areNotificationsEnabled()) {
            return false;
        }
        Iterator<NotificationChannel> it2 = notificationManager.getNotificationChannels().iterator();
        while (it2.hasNext()) {
            if (it2.next().getImportance() == 0) {
                return false;
            }
        }
        return true;
    }

    public int getADBMode() {
        return Settings.Global.getInt(this.f221cordova.getActivity().getApplicationContext().getContentResolver(), "adb_enabled", 0);
    }

    public boolean isADBModeEnabled() {
        boolean z = false;
        try {
            if (getADBMode() == 1) {
                z = true;
            }
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
        }
        Log.d(TAG, "ADB mode enabled: " + z);
        return z;
    }

    public boolean isDeviceRooted() {
        String str = Build.TAGS;
        if (str != null && str.contains("test-keys")) {
            return true;
        }
        try {
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
            for (int i = 0; i < 9; i++) {
                if (new File(strArr[i]).exists()) {
                    return true;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
        }
        Process processExec = null;
        try {
            try {
                processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
            } catch (Exception e2) {
                Log.e(TAG, e2.getMessage());
                if (processExec != null) {
                }
            }
            if (new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null) {
                return true;
            }
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        } finally {
            if (processExec != null) {
                processExec.destroy();
            }
        }
    }

    private void handleError(String str, CallbackContext callbackContext) {
        try {
            Log.e(TAG, str);
            callbackContext.error(str);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
    }

    private void handleError(String str) {
        handleError(str, this.currentContext);
    }

    private void handleError(String str, int i) {
        CallbackContext callbackContext;
        String strValueOf = String.valueOf(i);
        if (this.callbackContexts.containsKey(strValueOf)) {
            callbackContext = this.callbackContexts.get(strValueOf);
        } else {
            callbackContext = this.currentContext;
        }
        handleError(str, callbackContext);
        clearRequest(i);
    }

    private int getLocationMode() throws Exception {
        return Settings.Secure.getInt(this.f221cordova.getActivity().getContentResolver(), "location_mode");
    }

    private boolean isLocationAuthorized() throws Exception {
        Map<String, String> map = permissionsMap;
        boolean z = hasPermission(map.get(gpsLocationPermission)) || hasPermission(map.get(networkLocationPermission));
        Log.v(TAG, "Location permission is ".concat(z ? "authorized" : "unauthorized"));
        return z;
    }

    private boolean isLocationProviderEnabled(String str) {
        return locationManager.isProviderEnabled(str);
    }

    private void initializeBluetoothListener() {
        if (this.bluetoothListenerInitialized) {
            return;
        }
        this.f221cordova.getActivity().registerReceiver(this.blueoothStateChangeReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        this.bluetoothListenerInitialized = true;
    }

    private JSONObject _getPermissionsAuthorizationStatus(String[] strArr) throws Exception {
        JSONObject jSONObject = new JSONObject();
        for (String str : strArr) {
            Map<String, String> map = permissionsMap;
            if (!map.containsKey(str)) {
                throw new Exception("Permission name '" + str + "' is not a valid permission");
            }
            String str2 = map.get(str);
            Log.v(TAG, "Get authorisation status for " + str2);
            if (hasPermission(str2)) {
                jSONObject.put(str, STATUS_GRANTED);
            } else if (!shouldShowRequestPermissionRationale(this.f221cordova.getActivity(), str2)) {
                jSONObject.put(str, STATUS_NOT_REQUESTED_OR_DENIED_ALWAYS);
            } else {
                jSONObject.put(str, STATUS_DENIED);
            }
        }
        return jSONObject;
    }

    private void _requestRuntimePermissions(JSONArray jSONArray, int i) throws Exception {
        JSONObject jSONObject_getPermissionsAuthorizationStatus = _getPermissionsAuthorizationStatus(jsonArrayToStringArray(jSONArray));
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONObject_getPermissionsAuthorizationStatus.names().length(); i2++) {
            String string = jSONObject_getPermissionsAuthorizationStatus.names().getString(i2);
            if (jSONObject_getPermissionsAuthorizationStatus.getString(string) == STATUS_GRANTED) {
                Log.d(TAG, "Permission already granted for " + string);
                JSONObject jSONObject = this.permissionStatuses.get(String.valueOf(i));
                jSONObject.put(string, STATUS_GRANTED);
                this.permissionStatuses.put(String.valueOf(i), jSONObject);
            } else {
                String str = permissionsMap.get(string);
                Log.d(TAG, "Requesting permission for " + str);
                jSONArray2.put(str);
            }
        }
        if (jSONArray2.length() > 0) {
            Log.v(TAG, "Requesting permissions");
            requestPermissions(this, i, jsonArrayToStringArray(jSONArray2));
        } else {
            Log.d(TAG, "No permissions to request: returning result");
            sendRuntimeRequestResult(i);
        }
    }

    private void sendRuntimeRequestResult(int i) {
        String strValueOf = String.valueOf(i);
        CallbackContext callbackContext = this.callbackContexts.get(strValueOf);
        JSONObject jSONObject = this.permissionStatuses.get(strValueOf);
        Log.v(TAG, "Sending runtime request result for id=" + strValueOf);
        callbackContext.success(jSONObject);
    }

    private int storeContextByRequestId() {
        String strGenerateRandomRequestId = generateRandomRequestId();
        this.callbackContexts.put(strGenerateRandomRequestId, this.currentContext);
        this.permissionStatuses.put(strGenerateRandomRequestId, new JSONObject());
        return Integer.valueOf(strGenerateRandomRequestId).intValue();
    }

    private String generateRandomRequestId() {
        while (true) {
            String strGenerateRandom = null;
            while (strGenerateRandom == null) {
                strGenerateRandom = generateRandom();
                if (this.callbackContexts.containsKey(strGenerateRandom)) {
                    break;
                }
            }
            return strGenerateRandom;
        }
    }

    private String generateRandom() {
        return Integer.toString(new Random().nextInt(1000000) + 1);
    }

    private String[] jsonArrayToStringArray(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArray.optString(i);
        }
        return strArr;
    }

    private CallbackContext getContextById(String str) throws Exception {
        if (!this.callbackContexts.containsKey(str)) {
            throw new Exception("No context found for request id=" + str);
        }
        return this.callbackContexts.get(str);
    }

    private void clearRequest(int i) {
        String strValueOf = String.valueOf(i);
        if (this.callbackContexts.containsKey(strValueOf)) {
            this.callbackContexts.remove(strValueOf);
            this.permissionStatuses.remove(strValueOf);
        }
    }

    private static void addBiDirMapEntry(Map map, Object obj, Object obj2) {
        map.put(obj, obj2);
        map.put(obj2, obj);
    }

    private boolean hasPermission(String str) throws Exception {
        boolean zBooleanValue = true;
        try {
            zBooleanValue = ((Boolean) this.f221cordova.getClass().getMethod(PushConstants.HAS_PERMISSION, str.getClass()).invoke(this.f221cordova, str)).booleanValue();
            return zBooleanValue;
        } catch (NoSuchMethodException unused) {
            Log.w(TAG, "Cordova v10.1.0 does not support runtime permissions so defaulting to GRANTED for " + str);
            return zBooleanValue;
        }
    }

    private void requestPermissions(CordovaPlugin cordovaPlugin, int i, String[] strArr) throws Exception {
        try {
            this.f221cordova.getClass().getMethod("requestPermissions", CordovaPlugin.class, Integer.TYPE, String[].class).invoke(this.f221cordova, cordovaPlugin, Integer.valueOf(i), strArr);
        } catch (NoSuchMethodException unused) {
            throw new Exception("requestPermissions() method not found in CordovaInterface implementation of Cordova v10.1.0");
        }
    }

    private boolean shouldShowRequestPermissionRationale(Activity activity, String str) throws Exception {
        try {
            return ((Boolean) ActivityCompat.class.getMethod("shouldShowRequestPermissionRationale", Activity.class, String.class).invoke(null, activity, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            throw new Exception("shouldShowRequestPermissionRationale() method not found in ActivityCompat class. Check you have Android Support Library v23+ installed");
        }
    }

    public void executeGlobalJavascript(final String str) {
        this.f221cordova.getActivity().runOnUiThread(new Runnable() { // from class: cordova.plugins.Diagnostic.1
            @Override // java.lang.Runnable
            public void run() {
                Diagnostic.this.webView.loadUrl("javascript:cordova.plugins.diagnostic." + str);
            }
        });
    }

    protected void _getExternalSdCardDetails() throws JSONException, InterruptedException, IOException {
        String[] storageDirectories = getStorageDirectories();
        JSONArray jSONArray = new JSONArray();
        for (String str : storageDirectories) {
            File file = new File(str);
            JSONObject jSONObject = new JSONObject();
            if (file.canRead()) {
                jSONObject.put("path", str);
                jSONObject.put("filePath", "file://" + str);
                jSONObject.put("canWrite", file.canWrite());
                jSONObject.put("freeSpace", getFreeSpaceInBytes(str));
                if (str.contains("Android")) {
                    jSONObject.put("type", "application");
                } else {
                    jSONObject.put("type", "root");
                }
                jSONArray.put(jSONObject);
            }
        }
        this.currentContext.success(jSONArray);
    }

    private long getFreeSpaceInBytes(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (IllegalArgumentException unused) {
            return 0L;
        }
    }

    public String[] getStorageDirectories() throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        for (File file : this.f221cordova.getActivity().getApplicationContext().getExternalFilesDirs(null)) {
            if (file != null) {
                String path = file.getPath();
                String str = path.split("/Android")[0];
                if (Environment.isExternalStorageRemovable(file)) {
                    arrayList.add(str);
                    arrayList.add(path);
                }
            }
        }
        if (arrayList.isEmpty()) {
            String str2 = "";
            try {
                Process processStart = new ProcessBuilder(new String[0]).command("mount | grep /dev/block/vold").redirectErrorStream(true).start();
                processStart.waitFor();
                InputStream inputStream = processStart.getInputStream();
                byte[] bArr = new byte[1024];
                while (inputStream.read(bArr) != -1) {
                    str2 = str2 + new String(bArr);
                }
                inputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!str2.trim().isEmpty()) {
                for (String str3 : str2.split(IOUtils.LINE_SEPARATOR_UNIX)) {
                    arrayList.add(str3.split(" ")[2]);
                }
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            if (!((String) arrayList.get(i)).toLowerCase().matches(".*[0-9a-f]{4}[-][0-9a-f]{4}.*")) {
                Log.d(TAG, ((String) arrayList.get(i)) + " might not be extSDcard");
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        String[] strArr = new String[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            strArr[i2] = (String) arrayList.get(i2);
        }
        return strArr;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
        String str;
        String strValueOf = String.valueOf(i);
        Log.v(TAG, "Received result for permissions request id=" + strValueOf);
        try {
            CallbackContext contextById = getContextById(strValueOf);
            JSONObject jSONObject = this.permissionStatuses.get(strValueOf);
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                String str2 = strArr[i2];
                String str3 = permissionsMap.get(str2);
                if (iArr[i2] == -1) {
                    if (!shouldShowRequestPermissionRationale(this.f221cordova.getActivity(), str2)) {
                        str = STATUS_NOT_REQUESTED_OR_DENIED_ALWAYS;
                    } else {
                        str = STATUS_DENIED;
                    }
                } else {
                    str = STATUS_GRANTED;
                }
                jSONObject.put(str3, str);
                Log.v(TAG, "Authorisation for " + str3 + " is " + jSONObject.get(str3));
                clearRequest(i);
            }
            if (i == GET_EXTERNAL_SD_CARD_DETAILS_PERMISSION_REQUEST.intValue()) {
                _getExternalSdCardDetails();
            } else {
                contextById.success(jSONObject);
            }
        } catch (Exception e) {
            handleError("Exception occurred onRequestPermissionsResult: ".concat(e.getMessage()), i);
        }
    }

    public static class LocationProviderChangedReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (Diagnostic.instance != null) {
                Log.v(Diagnostic.TAG, "onReceiveLocationProviderChange");
                Diagnostic.instance.notifyLocationStateChange();
            }
        }
    }

    public static class NFCStateChangedReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str;
            int intExtra = intent.getIntExtra("android.nfc.extra.ADAPTER_STATE", -1);
            if (Diagnostic.instance != null) {
                if (intExtra == 1) {
                    str = "powered_off";
                } else if (intExtra == 2) {
                    str = "powering_on";
                } else if (intExtra == 3) {
                    str = "powered_on";
                } else if (intExtra == 4) {
                    str = "powering_off";
                } else {
                    str = "unknown";
                }
                Log.v(Diagnostic.TAG, "onReceiveNFCStateChange: ".concat(str));
                Diagnostic.instance.notifyNFCStateChange(str);
            }
        }
    }
}
