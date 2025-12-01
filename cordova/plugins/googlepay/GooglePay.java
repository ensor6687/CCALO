package cordova.plugins.googlepay;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.nfc.cardemulation.CardEmulation;
import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tapandpay.TapAndPayClient;
import com.google.android.gms.tapandpay.issuer.PushTokenizeRequest;
import com.google.android.gms.tapandpay.issuer.TokenStatus;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterfaceImpl;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class GooglePay extends CordovaPlugin {
    private CallbackContext currentCallbackContext;
    private final String TAG = "Google Pay";
    private final int REQUEST_CREATE_WALLET = 1;
    private final int REQUEST_PUSH_TOKENIZE = 2;
    private final int REQUEST_SELECT_TOKEN = 3;
    private final int REQUEST_SET_DEFAULT_PAYMENTS = 4;
    private int createWalletRetry = 0;

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        this.f221cordova.setActivityResultCallback(this);
        ((CordovaInterfaceImpl) this.f221cordova).setActivityResultRequestCode(-1);
        if ("getActiveWalletId".equals(str)) {
            getActiveWalletId(callbackContext);
            return true;
        }
        if ("checkTokenStatus".equals(str)) {
            checkTokenStatus(jSONArray.getJSONArray(0), callbackContext);
            return true;
        }
        if ("checkTokenSelected".equals(str)) {
            checkTokenSelected(jSONArray.getJSONArray(0), callbackContext);
            return true;
        }
        if ("createGoogleWalletIfNotExist".equals(str)) {
            createGoogleWalletIfNotExist(jSONArray.getInt(0), callbackContext);
            return true;
        }
        if ("getStableHardwareId".equals(str)) {
            getStableHardwareId(callbackContext);
            return true;
        }
        if ("pushTokenize".equals(str)) {
            pushTokenize(jSONArray.getJSONObject(0), callbackContext);
            return true;
        }
        if ("requestSelectToken".equals(str)) {
            requestSelectToken(jSONArray.getJSONObject(0), callbackContext);
            return true;
        }
        if (!"setGooglePayToNFC".equals(str)) {
            return false;
        }
        setGooglePayToNFC(callbackContext);
        return true;
    }

    private void getActiveWalletId(final CallbackContext callbackContext) {
        Log.i("Google Pay", "getActiveWalletId() start");
        TapAndPayClient.getClient(this.webView.getContext()).getActiveWalletId().addOnCompleteListener(new OnCompleteListener<String>() { // from class: cordova.plugins.googlepay.GooglePay.1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<String> task) {
                Log.i("Google Pay", "getActiveWalletId() completed, isSuccdessful: " + task.isSuccessful());
                if (task.isSuccessful()) {
                    callbackContext.success(task.getResult());
                    return;
                }
                ApiException apiException = (ApiException) task.getException();
                Log.e("Google Pay", "getActiveWalletId() status code: " + apiException.getStatusCode(), apiException);
                if (15002 == apiException.getStatusCode()) {
                    callbackContext.success("");
                } else {
                    callbackContext.error(apiException.getStatusCode());
                }
            }
        });
    }

    private void checkTokenStatus(JSONArray jSONArray, final CallbackContext callbackContext) {
        int i;
        Log.i("Google Pay", "checkTokenStatus() start");
        try {
            final JSONArray jSONArray2 = new JSONArray();
            ArrayList arrayList = new ArrayList();
            TapAndPayClient client = TapAndPayClient.getClient(this.webView.getContext());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                final JSONObject jSONObject = (JSONObject) jSONArray.get(i2);
                if ("02".equals(jSONObject.getString("tspType"))) {
                    i = 4;
                } else {
                    i = "03".equals(jSONObject.getString("tspType")) ? 3 : -1;
                }
                arrayList.add(client.getTokenStatus(i, jSONObject.getString("tknRefID")).addOnCompleteListener(new OnCompleteListener<TokenStatus>() { // from class: cordova.plugins.googlepay.GooglePay.2
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public void onComplete(Task<TokenStatus> task) {
                        try {
                            Log.i("Google Pay", "checkTokenStatus() token: " + jSONObject.getString("tknRefID") + ", isSuccessful: " + task.isSuccessful());
                            if (task.isSuccessful() && task.getResult().getTokenState() == 5) {
                                Log.i("Google Pay", "checkTokenStatus() token state: TOKEN_STATE_ACTIVE");
                                jSONArray2.put(jSONObject);
                            }
                        } catch (Exception e) {
                            Log.e("Google Pay", "checkTokenStatus() error: " + e.getMessage(), e);
                        }
                    }
                }));
            }
            Tasks.whenAll(arrayList).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: cordova.plugins.googlepay.GooglePay.3
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public void onComplete(Task<Void> task) {
                    callbackContext.success(jSONArray2);
                }
            });
        } catch (Exception e) {
            Log.e("Google Pay", "checkTokenStatus() error: " + e.getMessage(), e);
            callbackContext.error(e.getMessage());
        }
    }

    private void checkTokenSelected(JSONArray jSONArray, final CallbackContext callbackContext) {
        int i;
        Log.i("Google Pay", "checkTokenSelected() start");
        try {
            final JSONArray jSONArray2 = new JSONArray();
            ArrayList arrayList = new ArrayList();
            TapAndPayClient client = TapAndPayClient.getClient(this.webView.getContext());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                final JSONObject jSONObject = (JSONObject) jSONArray.get(i2);
                if ("02".equals(jSONObject.getString("tspType"))) {
                    i = 4;
                } else {
                    i = "03".equals(jSONObject.getString("tspType")) ? 3 : -1;
                }
                arrayList.add(client.getTokenStatus(i, jSONObject.getString("tknRefID")).addOnCompleteListener(new OnCompleteListener<TokenStatus>() { // from class: cordova.plugins.googlepay.GooglePay.4
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public void onComplete(Task<TokenStatus> task) {
                        try {
                            Log.i("Google Pay", "checkTokenSelected() token: " + jSONObject.getString("tknRefID") + ", isSuccessful: " + task.isSuccessful());
                            if (task.isSuccessful() && task.getResult().isSelected()) {
                                Log.i("Google Pay", "checkTokenSelected() token is selected");
                                jSONArray2.put(jSONObject);
                            }
                        } catch (Exception e) {
                            Log.e("Google Pay", "checkTokenSelected() error: " + e.getMessage(), e);
                        }
                    }
                }));
            }
            Tasks.whenAll(arrayList).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: cordova.plugins.googlepay.GooglePay.5
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public void onComplete(Task<Void> task) {
                    callbackContext.success(jSONArray2);
                }
            });
        } catch (Exception e) {
            Log.e("Google Pay", "checkTokenSelected() error: " + e.getMessage(), e);
            callbackContext.error(e.getMessage());
        }
    }

    private void createGoogleWalletIfNotExist(final int i, final CallbackContext callbackContext) {
        Log.i("Google Pay", "createGoogleWalletIfNotExist() start");
        final TapAndPayClient client = TapAndPayClient.getClient((Activity) this.f221cordova.getActivity());
        client.getActiveWalletId().addOnCompleteListener(new OnCompleteListener<String>() { // from class: cordova.plugins.googlepay.GooglePay.6
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<String> task) {
                Log.i("Google Pay", "createGoogleWalletIfNotExist() completed, isSuccdessful: " + task.isSuccessful());
                if (task.isSuccessful()) {
                    callbackContext.success(task.getResult());
                    return;
                }
                ApiException apiException = (ApiException) task.getException();
                Log.e("Google Pay", "createGoogleWalletIfNotExist() status code: " + apiException.getStatusCode(), apiException);
                if (15002 == apiException.getStatusCode()) {
                    GooglePay.this.currentCallbackContext = callbackContext;
                    GooglePay.this.createWalletRetry = i;
                    client.createWallet(GooglePay.this.f221cordova.getActivity(), 1);
                    return;
                }
                callbackContext.error(apiException.getStatusCode());
            }
        });
    }

    private void getStableHardwareId(final CallbackContext callbackContext) {
        Log.i("Google Pay", "getStableHardwareId() start");
        TapAndPayClient.getClient((Activity) this.f221cordova.getActivity()).getStableHardwareId().addOnCompleteListener(new OnCompleteListener<String>() { // from class: cordova.plugins.googlepay.GooglePay.7
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<String> task) {
                if (task.isSuccessful()) {
                    Log.i("Google Pay", "getStableHardwareId() hardware id: " + task.getResult());
                    callbackContext.success(task.getResult());
                } else {
                    ApiException apiException = (ApiException) task.getException();
                    Log.e("Google Pay", "getStableHardwareId() fail: " + apiException.getStatusCode(), apiException);
                    callbackContext.error(apiException.getStatusCode());
                }
            }
        });
    }

    private void pushTokenize(JSONObject jSONObject, CallbackContext callbackContext) {
        int i;
        Log.i("Google Pay", "pushTokenize() start");
        try {
            if ("4".equals(jSONObject.getString("network"))) {
                i = 4;
            } else {
                i = "5".equals(jSONObject.getString("network")) ? 3 : Integer.MIN_VALUE;
            }
            PushTokenizeRequest pushTokenizeRequestBuild = new PushTokenizeRequest.Builder().setOpaquePaymentCard(jSONObject.getString("opc").getBytes()).setNetwork(i).setTokenServiceProvider(i).setDisplayName(jSONObject.getString("displayName")).setLastDigits(jSONObject.getString("lastDigits")).build();
            this.currentCallbackContext = callbackContext;
            TapAndPayClient.getClient((Activity) this.f221cordova.getActivity()).pushTokenize(this.f221cordova.getActivity(), pushTokenizeRequestBuild, 2);
        } catch (Exception e) {
            Log.e("Google Pay", "pushTokenize() error: " + e.getMessage(), e);
            callbackContext.error(e.getMessage());
        }
    }

    private void requestSelectToken(JSONObject jSONObject, CallbackContext callbackContext) {
        int i;
        Log.i("Google Pay", "requestSelectToken() start");
        try {
            if ("4".equals(jSONObject.getString("network"))) {
                i = 4;
            } else {
                i = "5".equals(jSONObject.getString("network")) ? 3 : Integer.MIN_VALUE;
            }
            this.currentCallbackContext = callbackContext;
            TapAndPayClient.getClient((Activity) this.f221cordova.getActivity()).requestSelectToken(this.f221cordova.getActivity(), jSONObject.getString("tokenReferenceId"), i, 3);
        } catch (Exception e) {
            Log.e("Google Pay", "requestSelectToken() error: " + e.getMessage(), e);
            callbackContext.error(e.getMessage());
        }
    }

    private void setGooglePayToNFC(CallbackContext callbackContext) {
        Log.i("Google Pay", "setGooglePayToNFC() start");
        Intent intent = new Intent("android.nfc.cardemulation.action.ACTION_CHANGE_DEFAULT");
        intent.putExtra("category", "payment");
        intent.putExtra("component", new ComponentName("com.google.android.gms", "com.google.android.gms.tapandpay.hce.service.TpHceService"));
        this.currentCallbackContext = callbackContext;
        this.f221cordova.startActivityForResult(this, intent, 4);
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        Log.i("Google Pay", "############## onActivityResult() requestCode: " + i + ", resultCode: " + i2);
        if (this.currentCallbackContext == null) {
            return;
        }
        boolean z = true;
        if (1 == i) {
            Log.i("Google Pay", "createGoogleWalletIfNotExist() resultCode: " + i2);
            if (i2 == -1) {
                getActiveWalletId(this.currentCallbackContext);
                return;
            }
            Log.i("Google Pay", "createGoogleWalletIfNotExist() retry: " + this.createWalletRetry);
            int i3 = this.createWalletRetry;
            if (i3 <= 0) {
                this.currentCallbackContext.success(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                return;
            } else {
                this.createWalletRetry = i3 - 1;
                TapAndPayClient.getClient((Activity) this.f221cordova.getActivity()).createWallet(this.f221cordova.getActivity(), 1);
                return;
            }
        }
        if (2 == i) {
            Log.i("Google Pay", "pushTokenize() resultCode " + i2);
            if (i2 == -1) {
                String stringExtra = intent.getStringExtra(TapAndPay.EXTRA_ISSUER_TOKEN_ID);
                Log.i("Google Pay", "pushTokenize() tokenId " + stringExtra);
                this.currentCallbackContext.success(stringExtra);
                return;
            } else if (i2 == 0) {
                this.currentCallbackContext.success("cancel");
                return;
            } else {
                this.currentCallbackContext.error(i2);
                return;
            }
        }
        if (3 != i) {
            if (4 != i) {
                super.onActivityResult(i, i2, intent);
                return;
            }
            Log.i("Google Pay", "setGooglePayToNFC() resultCode: " + i2);
            if (i2 == -1) {
                this.currentCallbackContext.success();
                return;
            }
            if (i2 != 0) {
                this.currentCallbackContext.error(i2);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", "cancel");
                this.currentCallbackContext.success(jSONObject);
                return;
            } catch (Exception unused) {
                this.currentCallbackContext.error(i2);
                return;
            }
        }
        Log.i("Google Pay", "requestSelectToken() resultCode " + i2);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("supportNFC", false);
            jSONObject2.put("userGooglePay", false);
            if (i2 != -1) {
                if (i2 != 0) {
                    this.currentCallbackContext.error(i2);
                    return;
                } else {
                    jSONObject2.put("result", "cancel");
                    this.currentCallbackContext.success(jSONObject2);
                    return;
                }
            }
            if (NfcAdapter.getDefaultAdapter(this.f221cordova.getActivity()) == null) {
                z = false;
            }
            boolean zIsDefaultServiceForCategory = z ? CardEmulation.getInstance(((NfcManager) this.f221cordova.getActivity().getSystemService("nfc")).getDefaultAdapter()).isDefaultServiceForCategory(new ComponentName("com.google.android.gms", "com.google.android.gms.tapandpay.hce.service.TpHceService"), "payment") : false;
            Log.i("Google Pay", "requestSelectToken() supportNFC: " + z);
            Log.i("Google Pay", "requestSelectToken() useGooglePay: " + zIsDefaultServiceForCategory);
            jSONObject2.put("supportNFC", z);
            jSONObject2.put("useGooglePay", zIsDefaultServiceForCategory);
            jSONObject2.put("result", "");
            this.currentCallbackContext.success(jSONObject2);
        } catch (Exception e) {
            Log.e("Google Pay", "requestSelectToken() error: " + e.getMessage(), e);
            this.currentCallbackContext.error(e.getMessage());
        }
    }
}
