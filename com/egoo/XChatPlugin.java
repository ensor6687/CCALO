package com.egoo;

import android.os.Build;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libsdl.app.Log;
import org.libsdl.app.SDLActivity;
import qe.AbstractC0237Lv;
import qe.C0222Hv;
import qe.C0234Kv;
import qe.C0320gv;
import qe.C0409qP;
import qe.C0430tK;
import qe.PW;
import qe.YV;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class XChatPlugin extends CordovaPlugin {
    private static final int PERMISSIONS_REQUEST_CAMERA = 100;
    private static final int PERMISSIONS_REQUEST_PHONE = 200;
    private static final String TAG = "XChatPlugin";
    static SDLActivity.CallEventListener tempContext = null;
    CallbackContext xchatCallbackContext;
    private static String[] permissionsForPhone_old_p = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE", "android.permission.RECORD_AUDIO"};
    private static String[] permissionsForPhone = {"android.permission.CAMERA", "android.permission.READ_PHONE_STATE", "android.permission.RECORD_AUDIO"};
    private static String[] permissionsForCamera_old_p = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE", "android.permission.RECORD_AUDIO"};
    private static String[] permissionsForCamera = {"android.permission.CAMERA", "android.permission.READ_PHONE_STATE", "android.permission.RECORD_AUDIO"};
    private static String pass_str = "";
    private static int loaded_count = 0;
    private static boolean g_miniScreen_first = false;
    private static boolean E_EventEstablished = false;
    private static boolean E_EventConferenceStarted = false;
    private static boolean E_LeaveConference = false;
    private static String lserver = null;
    private static String fuser = null;
    public static String sbc_host_ip = "";

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean check_if_openWindow(boolean z, boolean z2) {
        return z && z2;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    @Override // org.apache.cordova.CordovaPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRequestPermissionResult(int r7, java.lang.String[] r8, int[] r9) throws org.json.JSONException {
        /*
            r6 = this;
            super.onRequestPermissionResult(r7, r8, r9)
            r0 = 100
            r5 = 0
            r4 = 1
            r3 = 0
            if (r7 == r0) goto L27
            r0 = 200(0xc8, float:2.8E-43)
            if (r7 == r0) goto Lf
            goto L3f
        Lf:
            int r0 = r9.length
            if (r0 <= 0) goto L25
            int r2 = r9.length
            r1 = r5
        L14:
            if (r1 >= r2) goto L25
            r0 = r9[r1]
            if (r0 == 0) goto L22
            java.lang.String r3 = "CSDP001004"
        L1c:
            if (r5 == 0) goto L3f
            r6.invokeMessage()
            goto L3f
        L22:
            int r1 = r1 + 1
            goto L14
        L25:
            r5 = r4
            goto L1c
        L27:
            int r0 = r9.length
            if (r0 <= 0) goto L3d
            int r2 = r9.length
            r1 = r5
        L2c:
            if (r1 >= r2) goto L3d
            r0 = r9[r1]
            if (r0 == 0) goto L3a
            java.lang.String r3 = "CSDP001003"
        L34:
            if (r5 == 0) goto L3f
            r6.invokeMessage()
            goto L3f
        L3a:
            int r1 = r1 + 1
            goto L2c
        L3d:
            r5 = r4
            goto L34
        L3f:
            org.apache.cordova.CallbackContext r0 = r6.xchatCallbackContext     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L5f
            if (r3 == 0) goto L5f
            org.apache.cordova.PluginResult r1 = new org.apache.cordova.PluginResult     // Catch: java.lang.Exception -> L55
            org.apache.cordova.PluginResult$Status r0 = org.apache.cordova.PluginResult.Status.ERROR     // Catch: java.lang.Exception -> L55
            r1.<init>(r0, r3)     // Catch: java.lang.Exception -> L55
            r1.setKeepCallback(r4)     // Catch: java.lang.Exception -> L55
            org.apache.cordova.CallbackContext r0 = r6.xchatCallbackContext     // Catch: java.lang.Exception -> L55
            r0.sendPluginResult(r1)     // Catch: java.lang.Exception -> L55
            goto L5f
        L55:
            r0 = move-exception
            java.lang.String r1 = com.egoo.XChatPlugin.TAG
            java.lang.String r0 = r0.toString()
            org.libsdl.app.Log.e(r1, r0)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.egoo.XChatPlugin.onRequestPermissionResult(int, java.lang.String[], int[]):void");
    }

    private void addListener(SDLActivity.CallEventListener callEventListener) {
        SDLActivity.addCallEventListener(callEventListener);
    }

    private void invokeMessage() {
        addListener(tempContext);
        SDLActivity.initXChatKit(this.f221cordova.getActivity(), pass_str);
        SDLActivity.SendMessage(pass_str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeJoin(CallbackContext callbackContext) {
        addListener(tempContext);
        requestPermissionForCamera(callbackContext);
        SDLActivity.initXChatKit(this.f221cordova.getActivity(), pass_str);
        SDLActivity.JoinConference(pass_str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeLeave(CallbackContext callbackContext) {
        addListener(tempContext);
        SDLActivity.initXChatKit(this.f221cordova.getActivity(), pass_str);
        SDLActivity.LeaveConference();
    }

    public void requestPermissionForCamera(CallbackContext callbackContext) {
        if (Build.VERSION.SDK_INT <= 28) {
            this.f221cordova.requestPermissions(this, 100, permissionsForCamera_old_p);
        } else {
            this.f221cordova.requestPermissions(this, 100, permissionsForCamera);
        }
    }

    public void requestPermissionForPhone(CallbackContext callbackContext) {
        if (Build.VERSION.SDK_INT <= 28) {
            this.f221cordova.requestPermissions(this, 200, permissionsForPhone_old_p);
        } else {
            this.f221cordova.requestPermissions(this, 200, permissionsForPhone);
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, final CallbackContext callbackContext) throws JSONException {
        if (loaded_count == 0) {
            tempContext = new SDLActivity.CallEventListener() { // from class: com.egoo.XChatPlugin.1
                @Override // org.libsdl.app.SDLActivity.CallEventListener
                public void onMessage(String str2) {
                    MessageHandler messageHandler = new MessageHandler();
                    messageHandler.message = str2;
                    XChatPlugin.this.f221cordova.getActivity().runOnUiThread(messageHandler);
                }
            };
            loaded_count++;
        }
        if (str.equals("onMessageFromAgent")) {
            return true;
        }
        if (str.equals("SendMessage")) {
            this.xchatCallbackContext = callbackContext;
            JSONObject jSONObject = jSONArray.getJSONObject(0);
            String strOptString = jSONObject.optString("calltype");
            String strOptString2 = jSONObject.optString("miniScreen");
            lserver = jSONObject.optString("logSrv");
            fuser = jSONObject.optString("fromuser");
            pass_str = jSONObject.toString();
            if ("1".equals(strOptString2)) {
                g_miniScreen_first = true;
                Log.i(TAG, "g_miniScreen_first set to 1.");
            } else {
                g_miniScreen_first = false;
            }
            E_EventEstablished = false;
            E_EventConferenceStarted = false;
            E_LeaveConference = false;
            if ("sip".equals(strOptString)) {
                this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.egoo.XChatPlugin.2
                    @Override // java.lang.Runnable
                    public void run() {
                        XChatPlugin.this.requestPermissionForPhone(callbackContext);
                    }
                });
            } else if ("vidyo".equals(strOptString)) {
                this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.egoo.XChatPlugin.3
                    @Override // java.lang.Runnable
                    public void run() {
                        XChatPlugin.this.requestPermissionForCamera(callbackContext);
                    }
                });
            }
            return true;
        }
        if (str.equals("JoinConference")) {
            this.xchatCallbackContext = callbackContext;
            JSONObject jSONObject2 = jSONArray.getJSONObject(0);
            String strOptString3 = jSONObject2.optString("miniScreen");
            pass_str = jSONObject2.toString();
            if ("1".equals(strOptString3)) {
                g_miniScreen_first = true;
                Log.i(TAG, "g_miniScreen_first set to 1.");
            } else {
                g_miniScreen_first = false;
            }
            E_EventEstablished = false;
            E_EventConferenceStarted = false;
            E_LeaveConference = false;
            this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.egoo.XChatPlugin.4
                @Override // java.lang.Runnable
                public void run() {
                    XChatPlugin.this.invokeJoin(callbackContext);
                }
            });
            return true;
        }
        if (!str.equals("LeaveConference")) {
            return str.equals("onMakeCallViaVidyo") || str.equals("onMakeCallViaSIP") || str.equals("onSendMessage") || str.equals("onCreateVidyoRoom") || str.equals("onDeleteVidyoRoom") || str.equals("onJoinVidyoRoom");
        }
        this.xchatCallbackContext = callbackContext;
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: com.egoo.XChatPlugin.5
            @Override // java.lang.Runnable
            public void run() {
                XChatPlugin.this.invokeLeave(callbackContext);
            }
        });
        return true;
    }

    public String getIpByHost(String str) throws UnknownHostException {
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            if (allByName != null && allByName.length > 0) {
                return allByName[0].getHostAddress();
            }
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
        return str;
    }

    public class MessageHandler implements Runnable {
        public String message;

        private MessageHandler() {
        }

        /* JADX WARN: Can't wrap try/catch for region: R(13:93|3|(3:7|(1:9)|10)|11|(1:13)(9:14|(3:16|(3:18|(1:20)|21)(1:24)|22)(5:25|26|(2:28|(1:30))(2:31|(2:33|(2:35|(1:37)))(2:38|(1:40)(2:41|(2:44|(3:46|(3:48|(1:50)|51)(1:53)|52)(2:54|(2:56|(1:58))(2:59|(2:61|(1:63))(2:64|(2:66|68)(2:69|(1:71)(2:72|(1:74)))))))(1:43))))|67|68)|23|94|76|79|(1:83)|84|(1:97)(1:(2:88|98)(2:89|99)))|75|23|94|76|79|(2:81|83)|84|(1:97)(1:96)) */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x01fe, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x01ff, code lost:
        
            org.libsdl.app.Log.e(com.egoo.XChatPlugin.TAG, r0.toString());
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws org.json.JSONException, java.lang.InterruptedException {
            /*
                Method dump skipped, instructions count: 611
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.egoo.XChatPlugin.MessageHandler.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFailCode(String str) {
        if (str.equals("VIDYO_CONNECTORFAILREASON_ConnectionFailed")) {
            return "CSDP004101";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_ConnectionLost")) {
            return "CSDP004102";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_ConnectionTimeout")) {
            return "CSDP004103";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_NoResponse")) {
            return "CSDP004104";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_Terminated")) {
            return "CSDP004105";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_InvalidToken")) {
            return "CSDP004106";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_UnableToCreateResource")) {
            return "CSDP004107";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_NoResponseFromResource")) {
            return "CSDP004108";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_InvalidResourceId")) {
            return "CSDP004109";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_ResourceFull")) {
            return "CSDP004110";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_NotMember")) {
            return "CSDP004111";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_Banned")) {
            return "CSDP004112";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_MediaNotEnabled")) {
            return "CSDP004113";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_MediaFailed")) {
            return "CSDP004114";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_MiscLocalError")) {
            return "CSDP004115";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_MiscRemoteError")) {
            return "CSDP004116";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_MiscError")) {
            return "CSDP004117";
        }
        if (str.equals("VIDYO_CONNECTORFAILREASON_InvalidDisplayNameLength")) {
            return "CSDP004118";
        }
        return "CSDP004100";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getDisconnectCode(String str) {
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_Disconnected")) {
            return "CSDP004201";
        }
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_ConnectionLost")) {
            return "CSDP004202";
        }
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_ConnectionTimeout")) {
            return "CSDP004203";
        }
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_NoResponse")) {
            return "CSDP004204";
        }
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_Terminated")) {
            return null;
        }
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_MiscLocalError")) {
            return "CSDP004206";
        }
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_MiscRemoteError")) {
            return "CSDP004207";
        }
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_MiscError")) {
            return "CSDP004208";
        }
        if (str.equals("VIDYO_CONNECTORDISCONNECTREASON_Booted")) {
            return null;
        }
        return "CSDP004200";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void performPostRequest(String str, String str2) {
        try {
            C0222Hv c0222HvNvU = ((PW) new YV().mnz(363381, (C0234Kv) ((C0320gv) ((C0320gv) new C0320gv().mnz(406861, str)).mnz(133909, C0430tK.bU((C0409qP) C0409qP.gVz(355355, "application/json; charset=utf-8"), str2.toString()))).mnz(236902, new Object[0]))).NvU();
            if (((Boolean) c0222HvNvU.mnz(211159, new Object[0])).booleanValue()) {
                Log.e(TAG, "Response: " + ((AbstractC0237Lv) c0222HvNvU.mnz(401701, new Object[0])).yS());
            } else {
                Log.e(TAG, "Error: " + ((Integer) c0222HvNvU.mnz(190555, new Object[0])).intValue() + " - " + ((String) c0222HvNvU.mnz(82410, new Object[0])));
            }
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
    }
}
