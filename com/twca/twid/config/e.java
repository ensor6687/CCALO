package com.twca.twid.config;

import android.content.Context;
import com.twca.twid.cert.m;
import com.twca.twid.client.e0;
import com.twca.twid.client.r;
import com.twca.twid.client.u;
import com.twca.twid.core.R;
import com.twca.twid.crypto.j;
import com.twca.twid.crypto.n;
import dagger.internal.Preconditions;
import java.util.EnumMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f158a = LoggerFactory.getLogger((Class<?>) e.class);
    public static f b = null;

    public static synchronized a a(b bVar) {
        b bVar2;
        f158a.info("initiate twid core component");
        bVar2 = (b) Preconditions.checkNotNull(bVar);
        Preconditions.checkBuilderRequirement(bVar2, b.class);
        return new a(bVar2, new n(), new com.twca.twid.data.c(), new m(), new u());
    }

    public static synchronized void a(Context context) {
        b(context);
    }

    public static synchronized void b(Context context) {
        if (b != null) {
            f158a.warn("already initialized");
            return;
        }
        a aVarA = a(new b(context));
        b = aVarA;
        com.twca.twid.crypto.f.e = aVarA.f.get();
        j.f170a = ((a) b).c.get();
        f158a.info("setup static component with current locale");
        EnumMap<r, String> enumMap = r.p;
        enumMap.put((EnumMap<r, String>) r.OK, (r) context.getString(R.string.twid_client_error_ok));
        enumMap.put((EnumMap<r, String>) r.TWID_NOT_INSTALLED, (r) context.getString(R.string.twid_client_error_twid_not_installed));
        enumMap.put((EnumMap<r, String>) r.PARAM_INVALID, (r) context.getString(R.string.twid_client_error_param_invalid));
        enumMap.put((EnumMap<r, String>) r.PLAINTEXT_ABSENT, (r) context.getString(R.string.twid_client_error_plaintext_absent));
        enumMap.put((EnumMap<r, String>) r.APPNAME_UNAVAILABLE, (r) context.getString(R.string.twid_client_error_appname_unavailable));
        enumMap.put((EnumMap<r, String>) r.TOKEN_UNAVAILABLE, (r) context.getString(R.string.twid_client_error_token_unavailable));
        enumMap.put((EnumMap<r, String>) r.APPNAME_INVALID, (r) context.getString(R.string.twid_client_error_appname_invalid));
        enumMap.put((EnumMap<r, String>) r.TOKEN_INVALID, (r) context.getString(R.string.twid_client_error_token_invalid));
        enumMap.put((EnumMap<r, String>) r.TOKEN_EXPIRED, (r) context.getString(R.string.twid_client_error_token_expired));
        enumMap.put((EnumMap<r, String>) r.TOKEN_UNKNOWN_ERROR, (r) context.getString(R.string.twid_client_error_unknown_error));
        enumMap.put((EnumMap<r, String>) r.CERT_NOT_APPLIED, (r) context.getString(R.string.twid_client_error_cert_not_applied));
        enumMap.put((EnumMap<r, String>) r.CERT_UNAVAILABLE, (r) context.getString(R.string.twid_client_error_cert_unavailable));
        enumMap.put((EnumMap<r, String>) r.SIGNING_TIME_UNAVAILABLE, (r) context.getString(R.string.twid_client_error_signing_time_unavailable));
        enumMap.put((EnumMap<r, String>) r.GENERAL_ERROR, (r) context.getString(R.string.twid_client_error_general));
        enumMap.put((EnumMap<r, String>) r.APP_OUT_OF_DATE, (r) context.getString(R.string.twid_client_error_app_out_of_date));
        EnumMap<e0, String> enumMap2 = e0.Q;
        enumMap2.put((EnumMap<e0, String>) e0.OK, (e0) context.getString(R.string.twid_web_client_error_ok));
        enumMap2.put((EnumMap<e0, String>) e0.ERROR, (e0) context.getString(R.string.twid_web_client_error_general));
        enumMap2.put((EnumMap<e0, String>) e0.INVALID_PARAM, (e0) context.getString(R.string.twid_web_client_error_invalid_param));
        enumMap2.put((EnumMap<e0, String>) e0.OPERATION_CANCELED, (e0) context.getString(R.string.twid_web_client_error_operation_canceled));
        enumMap2.put((EnumMap<e0, String>) e0.UNAUTHORIZED_WEBCOM, (e0) context.getString(R.string.twid_web_client_error_unauthorized_webcom));
        enumMap2.put((EnumMap<e0, String>) e0.INVALID_TRUST_TOKEN, (e0) context.getString(R.string.twid_web_client_error_invalid_trust_token));
        enumMap2.put((EnumMap<e0, String>) e0.SERVER_TIME_UNAVAILABLE, (e0) context.getString(R.string.twid_web_client_error_server_time_unavailable));
        enumMap2.put((EnumMap<e0, String>) e0.UNAUTHORIZED_DOMAIN, (e0) context.getString(R.string.twid_web_client_error_unauthorized_domain));
        enumMap2.put((EnumMap<e0, String>) e0.TEMPLATE_UNAVAILABLE, (e0) context.getString(R.string.twid_web_client_error_template_unavailable));
        enumMap2.put((EnumMap<e0, String>) e0.PHONE_PERMISSION_NOT_GRANTED, (e0) context.getString(R.string.twid_web_client_error_phone_permission_not_granted));
        enumMap2.put((EnumMap<e0, String>) e0.BIOMETRIC_DEVICE_CHECK, (e0) "裝置不符FIDO使用限制");
        enumMap2.put((EnumMap<e0, String>) e0.CERT_NOT_FOUND, (e0) context.getString(R.string.twid_web_client_error_cert_not_found));
        enumMap2.put((EnumMap<e0, String>) e0.CERT_ID_NOT_MATCH, (e0) context.getString(R.string.twid_web_client_error_cert_id_not_match));
        enumMap2.put((EnumMap<e0, String>) e0.INVALID_CERT, (e0) context.getString(R.string.twid_web_client_error_invalid_cert));
        enumMap2.put((EnumMap<e0, String>) e0.STORE_CERT_ERROR, (e0) context.getString(R.string.twid_web_client_error_store_cert));
        enumMap2.put((EnumMap<e0, String>) e0.IMPORT_CERT_ERROR, (e0) context.getString(R.string.twid_web_client_error_import_cert));
        enumMap2.put((EnumMap<e0, String>) e0.LOAD_CERT_ERROR, (e0) context.getString(R.string.twid_web_client_error_load_cert));
        enumMap2.put((EnumMap<e0, String>) e0.DELETE_CERT_ERROR, (e0) context.getString(R.string.twid_web_client_error_delete_cert));
        enumMap2.put((EnumMap<e0, String>) e0.PASSWORD_INVALID, (e0) context.getString(R.string.twid_web_client_error_password_invalid));
        enumMap2.put((EnumMap<e0, String>) e0.KEY_LOCKED, (e0) context.getString(R.string.twid_web_client_error_key_locked));
        enumMap2.put((EnumMap<e0, String>) e0.KEY_ERASED, (e0) context.getString(R.string.twid_web_client_error_key_erased));
        enumMap2.put((EnumMap<e0, String>) e0.CERT_NO_PASSWORD, (e0) context.getString(R.string.twid_web_client_error_cert_no_password));
        enumMap2.put((EnumMap<e0, String>) e0.CHANGE_PASSWORD_ERROR, (e0) context.getString(R.string.twid_web_client_error_change_password));
        enumMap2.put((EnumMap<e0, String>) e0.INVALID_KEY_BITS, (e0) context.getString(R.string.twid_web_client_error_invalid_key_bits));
        enumMap2.put((EnumMap<e0, String>) e0.UNMATCHED_KEY, (e0) context.getString(R.string.twid_web_client_error_unmatched_key));
        enumMap2.put((EnumMap<e0, String>) e0.GEN_KEY_ERROR, (e0) context.getString(R.string.twid_web_client_error_gen_key));
        enumMap2.put((EnumMap<e0, String>) e0.GEN_KEY_IN_HARDWARE_ERROR, (e0) "產生硬體金鑰失敗");
        enumMap2.put((EnumMap<e0, String>) e0.EXISTENT_KEY, (e0) context.getString(R.string.twid_web_client_error_existent_key));
        enumMap2.put((EnumMap<e0, String>) e0.STORE_KEY_ERROR, (e0) context.getString(R.string.twid_web_client_error_store_key));
        enumMap2.put((EnumMap<e0, String>) e0.LOAD_KEY_ERROR, (e0) context.getString(R.string.twid_web_client_error_load_key));
        enumMap2.put((EnumMap<e0, String>) e0.SIGN_ERROR, (e0) context.getString(R.string.twid_web_client_error_sign));
        enumMap2.put((EnumMap<e0, String>) e0.SIGNER_NOT_SELECTED, (e0) context.getString(R.string.twid_web_client_error_signer_not_selected));
        enumMap2.put((EnumMap<e0, String>) e0.NOT_BOUND_KEY_IRREVERSIBLE_ERROR, (e0) context.getString(R.string.twid_web_client_error_not_bounded_cert_irreversible));
        enumMap2.put((EnumMap<e0, String>) e0.BOUND_KEY_IRREVERSIBLE_ERROR, (e0) context.getString(R.string.twid_web_client_error_bounded_cert_irreversible));
        enumMap2.put((EnumMap<e0, String>) e0.P7_VERIFY_ERROR, (e0) context.getString(R.string.twid_web_client_error_p7verify));
        enumMap2.put((EnumMap<e0, String>) e0.P7_VERIFY_CERT_VERIFY_ERROR, (e0) context.getString(R.string.twid_web_client_error_p7verify_cert_verify_error));
        enumMap2.put((EnumMap<e0, String>) e0.P7_VERIFY_NO_SIGNER_CERT, (e0) context.getString(R.string.twid_web_client_error_p7verify_no_signer_cert));
        enumMap2.put((EnumMap<e0, String>) e0.P7_VERIFY_NO_DATA, (e0) context.getString(R.string.twid_web_client_error_p7verify_no_data));
        enumMap2.put((EnumMap<e0, String>) e0.P7_VERIFY_NO_ROOT_CERT, (e0) context.getString(R.string.twid_web_client_error_p7verify_no_root_cert));
        enumMap2.put((EnumMap<e0, String>) e0.P7_VERIFY_CERT_CHAIN_INVALID, (e0) context.getString(R.string.twid_web_client_error_p7verify_cert_chain_invalid));
        enumMap2.put((EnumMap<e0, String>) e0.P7_VERIFY_SIGNER_NOT_SELECTED, (e0) context.getString(R.string.twid_web_client_error_p7verify_signer_not_selected));
    }
}
