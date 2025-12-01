package com.google.android.gms.auth.api.phone;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.p001authapiphone.zzp;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/google/android/gms/auth/api/phone/IncomingCallRetriever;", "", "<init>", "()V", "PHONE_VERIFICATION_STATUS_INTENT_ACTION", "", IncomingCallRetriever.PHONE_VERIFICATION_STATUS_INTENT_EXTRA, "SEND_PERMISSION", "ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE", "ACTIVITY_RESULT_INTENT_EXTRA_STATUS_CODE", "getClient", "Lcom/google/android/gms/auth/api/phone/IncomingCallRetrieverClient;", "context", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "java.com.google.android.gmscore.integ.client.auth-api-phone_auth-api-phone"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class IncomingCallRetriever {
    public static final String ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE = "MESSAGE";
    public static final String ACTIVITY_RESULT_INTENT_EXTRA_STATUS_CODE = "STATUS_CODE";
    public static final IncomingCallRetriever INSTANCE = new IncomingCallRetriever();
    public static final String PHONE_VERIFICATION_STATUS_INTENT_ACTION = "com.google.android.gms.auth.api.phone.PHONE_VERIFICATION_STATUS_INTENT_ACTION";
    public static final String PHONE_VERIFICATION_STATUS_INTENT_EXTRA = "PHONE_VERIFICATION_STATUS_INTENT_EXTRA";
    public static final String SEND_PERMISSION = "com.google.android.gms.auth.api.phone.permission.SEND";

    private IncomingCallRetriever() {
    }

    @JvmStatic
    public static final IncomingCallRetrieverClient getClient(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new zzp(activity);
    }

    @JvmStatic
    public static final IncomingCallRetrieverClient getClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new zzp(context);
    }
}
