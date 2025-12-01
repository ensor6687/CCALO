package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.PendingResults;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.logging.Logger;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-auth@@18.1.0 */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzg {
    private static Logger zzcb = new Logger("GoogleSignInCommon", new String[0]);

    public static Intent zzc(Context context, GoogleSignInOptions googleSignInOptions) {
        zzcb.d("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    public static Intent zzd(Context context, GoogleSignInOptions googleSignInOptions) {
        zzcb.d("getFallbackSignInIntent()", new Object[0]);
        Intent intentZzc = zzc(context, googleSignInOptions);
        intentZzc.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
        return intentZzc;
    }

    public static Intent zze(Context context, GoogleSignInOptions googleSignInOptions) {
        zzcb.d("getNoImplementationSignInIntent()", new Object[0]);
        Intent intentZzc = zzc(context, googleSignInOptions);
        intentZzc.setAction("com.google.android.gms.auth.NO_IMPL");
        return intentZzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.common.api.OptionalPendingResult<com.google.android.gms.auth.api.signin.GoogleSignInResult> zzc(com.google.android.gms.common.api.GoogleApiClient r6, android.content.Context r7, com.google.android.gms.auth.api.signin.GoogleSignInOptions r8, boolean r9) {
        /*
            com.google.android.gms.common.logging.Logger r2 = com.google.android.gms.auth.api.signin.internal.zzg.zzcb
            r4 = 0
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "silentSignIn()"
            r2.d(r0, r1)
            com.google.android.gms.common.logging.Logger r2 = com.google.android.gms.auth.api.signin.internal.zzg.zzcb
            java.lang.String r1 = "getEligibleSavedSignInResult()"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.d(r1, r0)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            com.google.android.gms.auth.api.signin.internal.zzo r0 = com.google.android.gms.auth.api.signin.internal.zzo.zzd(r7)
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r3 = r0.zzm()
            r5 = 0
            if (r3 == 0) goto L96
            android.accounts.Account r1 = r3.getAccount()
            android.accounts.Account r0 = r8.getAccount()
            if (r1 != 0) goto L91
            if (r0 != 0) goto L8f
            r0 = 1
        L2e:
            if (r0 == 0) goto L96
            boolean r0 = r8.isServerAuthCodeRequested()
            if (r0 != 0) goto L96
            boolean r0 = r8.isIdTokenRequested()
            if (r0 == 0) goto L50
            boolean r0 = r3.isIdTokenRequested()
            if (r0 == 0) goto L96
            java.lang.String r1 = r8.getServerClientId()
            java.lang.String r0 = r3.getServerClientId()
            boolean r0 = com.google.android.gms.common.internal.Objects.equal(r1, r0)
            if (r0 == 0) goto L96
        L50:
            java.util.HashSet r2 = new java.util.HashSet
            java.util.ArrayList r0 = r3.getScopes()
            r2.<init>(r0)
            java.util.HashSet r1 = new java.util.HashSet
            java.util.ArrayList r0 = r8.getScopes()
            r1.<init>(r0)
            boolean r0 = r2.containsAll(r1)
            if (r0 == 0) goto L96
            com.google.android.gms.auth.api.signin.internal.zzo r0 = com.google.android.gms.auth.api.signin.internal.zzo.zzd(r7)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r1 = r0.zzl()
            if (r1 == 0) goto L96
            boolean r0 = r1.isExpired()
            if (r0 != 0) goto L96
            com.google.android.gms.auth.api.signin.GoogleSignInResult r3 = new com.google.android.gms.auth.api.signin.GoogleSignInResult
            com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.RESULT_SUCCESS
            r3.<init>(r1, r0)
        L7f:
            if (r3 == 0) goto L98
            com.google.android.gms.common.logging.Logger r2 = com.google.android.gms.auth.api.signin.internal.zzg.zzcb
            java.lang.String r1 = "Eligible saved sign in result found"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.d(r1, r0)
            com.google.android.gms.common.api.OptionalPendingResult r0 = com.google.android.gms.common.api.PendingResults.immediatePendingResult(r3, r6)
            return r0
        L8f:
            r0 = r4
            goto L2e
        L91:
            boolean r0 = r1.equals(r0)
            goto L2e
        L96:
            r3 = r5
            goto L7f
        L98:
            if (r9 == 0) goto Laa
            com.google.android.gms.auth.api.signin.GoogleSignInResult r2 = new com.google.android.gms.auth.api.signin.GoogleSignInResult
            com.google.android.gms.common.api.Status r1 = new com.google.android.gms.common.api.Status
            r0 = 4
            r1.<init>(r0)
            r2.<init>(r5, r1)
            com.google.android.gms.common.api.OptionalPendingResult r0 = com.google.android.gms.common.api.PendingResults.immediatePendingResult(r2, r6)
            return r0
        Laa:
            com.google.android.gms.common.logging.Logger r2 = com.google.android.gms.auth.api.signin.internal.zzg.zzcb
            java.lang.String r1 = "trySilentSignIn()"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.d(r1, r0)
            com.google.android.gms.auth.api.signin.internal.zzj r0 = new com.google.android.gms.auth.api.signin.internal.zzj
            r0.<init>(r6, r7, r8)
            com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl r1 = r6.enqueue(r0)
            com.google.android.gms.common.api.internal.OptionalPendingResultImpl r0 = new com.google.android.gms.common.api.internal.OptionalPendingResultImpl
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.internal.zzg.zzc(com.google.android.gms.common.api.GoogleApiClient, android.content.Context, com.google.android.gms.auth.api.signin.GoogleSignInOptions, boolean):com.google.android.gms.common.api.OptionalPendingResult");
    }

    public static PendingResult<Status> zzc(GoogleApiClient googleApiClient, Context context, boolean z) {
        zzcb.d("Signing out", new Object[0]);
        zzc(context);
        if (z) {
            return PendingResults.immediatePendingResult(Status.RESULT_SUCCESS, googleApiClient);
        }
        return googleApiClient.execute(new zzl(googleApiClient));
    }

    public static PendingResult<Status> zzd(GoogleApiClient googleApiClient, Context context, boolean z) {
        zzcb.d("Revoking access", new Object[0]);
        String savedRefreshToken = Storage.getInstance(context).getSavedRefreshToken();
        zzc(context);
        if (z) {
            return zzc.zzf(savedRefreshToken);
        }
        return googleApiClient.execute(new zzn(googleApiClient));
    }

    private static void zzc(Context context) {
        zzo.zzd(context).clear();
        Iterator<GoogleApiClient> it2 = GoogleApiClient.getAllClients().iterator();
        while (it2.hasNext()) {
            it2.next().maybeSignOut();
        }
        GoogleApiManager.reportSignOut();
    }

    public static GoogleSignInResult getSignInResultFromIntent(Intent intent) {
        if (intent == null) {
            return new GoogleSignInResult(null, Status.RESULT_INTERNAL_ERROR);
        }
        Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
        if (googleSignInAccount == null) {
            if (status == null) {
                status = Status.RESULT_INTERNAL_ERROR;
            }
            return new GoogleSignInResult(null, status);
        }
        return new GoogleSignInResult(googleSignInAccount, Status.RESULT_SUCCESS);
    }
}
