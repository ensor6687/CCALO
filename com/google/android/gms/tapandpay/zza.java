package com.google.android.gms.tapandpay;

import com.google.android.gms.common.Feature;

/* compiled from: com.google.android.gms:play-services-tapandpay@@17.0.1 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zza {
    public static final Feature zza;
    public static final Feature[] zzb;
    private static final Feature zzc;
    private static final Feature zzd;
    private static final Feature zze;
    private static final Feature zzf;
    private static final Feature zzg;
    private static final Feature zzh;
    private static final Feature zzi;
    private static final Feature zzj;
    private static final Feature zzk;

    static {
        Feature feature = new Feature("tapandpay", 1L);
        zzc = feature;
        Feature feature2 = new Feature("tapandpay_account_linking", 1L);
        zza = feature2;
        Feature feature3 = new Feature("tapandpay_block_payment_cards", 1L);
        zzd = feature3;
        Feature feature4 = new Feature("tapandpay_get_all_cards_for_account", 1L);
        zze = feature4;
        Feature feature5 = new Feature("tapandpay_global_actions", 1L);
        zzf = feature5;
        Feature feature6 = new Feature("tapandpay_issuer_api", 1L);
        zzg = feature6;
        Feature feature7 = new Feature("tapandpay_secureelement", 1L);
        zzh = feature7;
        Feature feature8 = new Feature("tapandpay_sync_device_info", 1L);
        zzi = feature8;
        Feature feature9 = new Feature("tapandpay_tokenize_account", 1L);
        zzj = feature9;
        Feature feature10 = new Feature("tapandpay_tokenize_cache", 1L);
        zzk = feature10;
        zzb = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9, feature10};
    }
}
