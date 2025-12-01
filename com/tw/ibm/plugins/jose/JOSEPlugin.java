package com.tw.ibm.plugins.jose;

import java.io.StringWriter;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.RSAPublicKeySpec;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class JOSEPlugin extends CordovaPlugin {
    private static final String LOG_TAG = "JOSEPlugin";

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        str.hashCode();
        switch (str) {
            case "deleteKeyPair":
                return deleteKeyPair(callbackContext);
            case "generateKeyPair":
                return generateKeyPair(callbackContext);
            case "getSignature":
                return generateJWS(jSONArray.getString(0), callbackContext);
            case "getPublicKey":
                return getPublicKey(callbackContext);
            default:
                return false;
        }
    }

    private boolean generateKeyPair(CallbackContext callbackContext) {
        try {
            KeyStoreUtil.generateKeyPair();
            callbackContext.success();
            return true;
        } catch (Exception e) {
            callbackContext.error("Unable to generate key pair");
            LOG.e(LOG_TAG, e.getMessage(), e);
            return false;
        }
    }

    private boolean getPublicKey(CallbackContext callbackContext) {
        try {
            PublicKey publicKey = KeyStoreUtil.getPublicKey();
            String strConvertPublicKeyToPKCS1 = "";
            if (publicKey != null) {
                strConvertPublicKeyToPKCS1 = convertPublicKeyToPKCS1(publicKey);
            }
            callbackContext.success(strConvertPublicKeyToPKCS1);
            return true;
        } catch (Exception e) {
            callbackContext.error("Unable to get public key");
            LOG.e(LOG_TAG, e.getMessage(), e);
            return false;
        }
    }

    private static String convertPublicKeyToPKCS1(PublicKey publicKey) throws Exception {
        RSAPublicKeySpec rSAPublicKeySpec = (RSAPublicKeySpec) KeyFactory.getInstance("RSA").getKeySpec(publicKey, RSAPublicKeySpec.class);
        byte[] encoded = new DERSequence(new ASN1Integer[]{new ASN1Integer(rSAPublicKeySpec.getModulus()), new ASN1Integer(rSAPublicKeySpec.getPublicExponent())}).getEncoded();
        StringWriter stringWriter = new StringWriter();
        PemWriter pemWriter = new PemWriter(stringWriter);
        try {
            pemWriter.writeObject(new PemObject("RSA PUBLIC KEY", encoded));
            pemWriter.close();
            return stringWriter.toString();
        } catch (Throwable th) {
            try {
                pemWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private boolean generateJWS(String str, CallbackContext callbackContext) {
        try {
            callbackContext.success(JWSUtil.generateJWS(str));
            return true;
        } catch (Exception e) {
            callbackContext.error("Unable to generate JWS");
            LOG.e(LOG_TAG, e.getMessage(), e);
            return false;
        }
    }

    private boolean deleteKeyPair(CallbackContext callbackContext) {
        try {
            KeyStoreUtil.deleteKeyPair();
            callbackContext.success();
            return true;
        } catch (Exception e) {
            callbackContext.error("Unable to delete key");
            LOG.e(LOG_TAG, e.getMessage(), e);
            return false;
        }
    }
}
