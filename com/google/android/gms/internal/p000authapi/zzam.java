package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.common.Feature;

/* compiled from: com.google.android.gms:play-services-auth@@18.1.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzam {
    public static final Feature zzcz;
    public static final Feature zzda;
    private static final Feature zzdb;
    private static final Feature zzdc;
    private static final Feature zzdd;
    private static final Feature zzde;
    private static final Feature zzdf;
    public static final Feature[] zzdg;

    static {
        Feature feature = new Feature("auth_api_credentials_begin_sign_in", 4L);
        zzcz = feature;
        Feature feature2 = new Feature("auth_api_credentials_sign_out", 2L);
        zzda = feature2;
        Feature feature3 = new Feature("auth_api_credentials_authorize", 1L);
        zzdb = feature3;
        Feature feature4 = new Feature("auth_api_credentials_revoke_access", 1L);
        zzdc = feature4;
        Feature feature5 = new Feature("auth_api_credentials_save_password", 3L);
        zzdd = feature5;
        Feature feature6 = new Feature("auth_api_credentials_get_sign_in_intent", 3L);
        zzde = feature6;
        Feature feature7 = new Feature("auth_api_credentials_save_account_linking_token", 2L);
        zzdf = feature7;
        zzdg = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7};
    }
}
