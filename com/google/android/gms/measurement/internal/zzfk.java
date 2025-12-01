package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.nimbusds.jose.jwk.JWKParameterNames;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzfk {
    final /* synthetic */ zzfp zza;
    private final String zzb;
    private final Bundle zzc;
    private Bundle zzd;

    public zzfk(zzfp zzfpVar, String str, Bundle bundle) {
        this.zza = zzfpVar;
        Preconditions.checkNotEmpty("default_event_parameters");
        this.zzb = "default_event_parameters";
        this.zzc = new Bundle();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c A[Catch: NumberFormatException | JSONException -> 0x00a4, NumberFormatException | JSONException -> 0x00a4, TRY_LEAVE, TryCatch #0 {NumberFormatException | JSONException -> 0x00a4, blocks: (B:11:0x0028, B:33:0x0084, B:33:0x0084, B:32:0x0072, B:32:0x0072, B:34:0x0090, B:34:0x0090, B:35:0x009c, B:35:0x009c), top: B:43:0x0028, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle zza() {
        /*
            r11 = this;
            android.os.Bundle r0 = r11.zzd
            if (r0 == 0) goto L7
        L4:
            android.os.Bundle r0 = r11.zzd
            return r0
        L7:
            com.google.android.gms.measurement.internal.zzfp r0 = r11.zza
            android.content.SharedPreferences r2 = r0.zza()
            java.lang.String r1 = r11.zzb
            r0 = 0
            java.lang.String r0 = r2.getString(r1, r0)
            if (r0 == 0) goto Lcd
            android.os.Bundle r4 = new android.os.Bundle     // Catch: org.json.JSONException -> Lbc
            r4.<init>()     // Catch: org.json.JSONException -> Lbc
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: org.json.JSONException -> Lbc
            r3.<init>(r0)     // Catch: org.json.JSONException -> Lbc
            r10 = 0
            r2 = r10
        L22:
            int r0 = r3.length()     // Catch: org.json.JSONException -> Lbc
            if (r2 >= r0) goto Lb9
            org.json.JSONObject r9 = r3.getJSONObject(r2)     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = "n"
            java.lang.String r5 = r9.getString(r0)     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = "t"
            java.lang.String r6 = r9.getString(r0)     // Catch: java.lang.Throwable -> La4
            int r1 = r6.hashCode()     // Catch: java.lang.Throwable -> La4
            r0 = 100
            r8 = 2
            r7 = 1
            if (r1 == r0) goto L68
            r0 = 108(0x6c, float:1.51E-43)
            if (r1 == r0) goto L5e
            r0 = 115(0x73, float:1.61E-43)
            if (r1 == r0) goto L54
        L4a:
            r1 = -1
        L4b:
            java.lang.String r0 = "v"
            if (r1 == 0) goto L9c
            if (r1 == r7) goto L90
            if (r1 == r8) goto L84
            goto L72
        L54:
            java.lang.String r0 = "s"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4a
            r1 = r10
            goto L4b
        L5e:
            java.lang.String r0 = "l"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4a
            r1 = r8
            goto L4b
        L68:
            java.lang.String r0 = "d"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4a
            r1 = r7
            goto L4b
        L72:
            com.google.android.gms.measurement.internal.zzfp r0 = r11.zza     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzd()     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            java.lang.String r0 = "Unrecognized persisted bundle type. Type"
            r1.zzb(r0, r6)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            goto Lb5
        L84:
            java.lang.String r0 = r9.getString(r0)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            r4.putLong(r5, r0)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            goto Lb5
        L90:
            java.lang.String r0 = r9.getString(r0)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            double r0 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            r4.putDouble(r5, r0)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            goto Lb5
        L9c:
            java.lang.String r0 = r9.getString(r0)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            r4.putString(r5, r0)     // Catch: java.lang.Throwable -> La4 java.lang.Throwable -> La4
            goto Lb5
        La4:
            com.google.android.gms.measurement.internal.zzfp r0 = r11.zza     // Catch: org.json.JSONException -> Lbc
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs     // Catch: org.json.JSONException -> Lbc
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()     // Catch: org.json.JSONException -> Lbc
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzd()     // Catch: org.json.JSONException -> Lbc
            java.lang.String r0 = "Error reading value from SharedPreferences. Value dropped"
            r1.zza(r0)     // Catch: org.json.JSONException -> Lbc
        Lb5:
            int r2 = r2 + 1
            goto L22
        Lb9:
            r11.zzd = r4     // Catch: org.json.JSONException -> Lbc
            goto Lcd
        Lbc:
            com.google.android.gms.measurement.internal.zzfp r0 = r11.zza
            com.google.android.gms.measurement.internal.zzgk r0 = r0.zzs
            com.google.android.gms.measurement.internal.zzfa r0 = r0.zzay()
            com.google.android.gms.measurement.internal.zzey r1 = r0.zzd()
            java.lang.String r0 = "Error loading bundle from SharedPreferences. Values will be lost"
            r1.zza(r0)
        Lcd:
            android.os.Bundle r0 = r11.zzd
            if (r0 != 0) goto L4
            android.os.Bundle r0 = r11.zzc
            r11.zzd = r0
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfk.zza():android.os.Bundle");
    }

    public final void zzb(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor editorEdit = this.zza.zza().edit();
        if (bundle.size() == 0) {
            editorEdit.remove(this.zzb);
        } else {
            String str = this.zzb;
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(JWKParameterNames.RSA_MODULUS, str2);
                        jSONObject.put("v", obj.toString());
                        if (obj instanceof String) {
                            jSONObject.put(JWKParameterNames.RSA_OTHER_PRIMES__FACTOR_CRT_COEFFICIENT, "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put(JWKParameterNames.RSA_OTHER_PRIMES__FACTOR_CRT_COEFFICIENT, "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put(JWKParameterNames.RSA_OTHER_PRIMES__FACTOR_CRT_COEFFICIENT, "d");
                        } else {
                            this.zza.zzs.zzay().zzd().zzb("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        this.zza.zzs.zzay().zzd().zzb("Cannot serialize bundle value to SharedPreferences", e);
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.zzd = bundle;
    }
}
