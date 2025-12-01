package com.twca.twid.client;

import java.util.EnumMap;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public enum e0 implements com.twca.android.task.e {
    OK(0),
    ERROR(5001),
    INVALID_PARAM(5005),
    OPERATION_CANCELED(5070),
    UNAUTHORIZED_WEBCOM(2001),
    INVALID_TRUST_TOKEN(2002),
    SERVER_TIME_UNAVAILABLE(2003),
    UNAUTHORIZED_DOMAIN(2004),
    TEMPLATE_UNAVAILABLE(2005),
    PHONE_PERMISSION_NOT_GRANTED(2006),
    BIOMETRIC_DEVICE_CHECK(3009),
    CERT_NOT_FOUND(5010),
    CERT_ID_NOT_MATCH(5011),
    INVALID_CERT(5040),
    STORE_CERT_ERROR(5110),
    IMPORT_CERT_ERROR(5111),
    LOAD_CERT_ERROR(5112),
    DELETE_CERT_ERROR(5113),
    PASSWORD_INVALID(5071),
    KEY_LOCKED(5073),
    KEY_ERASED(5074),
    CERT_NO_PASSWORD(5120),
    CHANGE_PASSWORD_ERROR(5121),
    INVALID_KEY_BITS(5301),
    UNMATCHED_KEY(5060),
    GEN_KEY_ERROR(5065),
    GEN_KEY_IN_HARDWARE_ERROR(5077),
    EXISTENT_KEY(5101),
    STORE_KEY_ERROR(5102),
    LOAD_KEY_ERROR(5103),
    SIGN_ERROR(5061),
    SIGNER_NOT_SELECTED(5067),
    NOT_BOUND_KEY_IRREVERSIBLE_ERROR(5075),
    BOUND_KEY_IRREVERSIBLE_ERROR(5076),
    P7_VERIFY_ERROR(6601),
    P7_VERIFY_CERT_VERIFY_ERROR(6602),
    P7_VERIFY_NO_SIGNER_CERT(6603),
    P7_VERIFY_NO_DATA(6604),
    P7_VERIFY_NO_ROOT_CERT(6605),
    P7_VERIFY_CERT_CHAIN_INVALID(6606),
    P7_VERIFY_SIGNER_NOT_SELECTED(6607);

    public static final EnumMap<e0, String> Q = new EnumMap<>(e0.class);

    /* renamed from: a, reason: collision with root package name */
    public final int f134a;

    e0(int i) {
        this.f134a = i;
    }

    public static e0 a(String str) {
        try {
            int iIntValue = Integer.valueOf(str).intValue();
            for (e0 e0Var : values()) {
                if (e0Var.f134a == iIntValue) {
                    return e0Var;
                }
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // com.twca.android.task.e
    public final String a() {
        return String.valueOf(this.f134a);
    }

    @Override // com.twca.android.task.e
    public final String b() {
        String str = Q.get(this);
        return str != null ? str : "";
    }
}
