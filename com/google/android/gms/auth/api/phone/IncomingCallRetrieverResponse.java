package com.google.android.gms.auth.api.phone;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0013B+\b\u0007\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/google/android/gms/auth/api/phone/IncomingCallRetrieverResponse;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "Lcom/google/android/gms/common/internal/ReflectedParcelable;", "phoneNumber", "", "incomingCallVerificationStatusCode", "errorDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhoneNumber", "()Ljava/lang/String;", "getIncomingCallVerificationStatusCode", "getErrorDetails", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "Companion", "java.com.google.android.gmscore.integ.client.auth-api-phone_auth-api-phone"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SafeParcelable.Class(creator = "IncomingCallRetrieverResponseCreator")
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class IncomingCallRetrieverResponse extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getPhoneNumber", id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getIncomingCallVerificationStatusCode", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getErrorDetails", id = 3)
    private final String zzc;
    public static final Parcelable.Creator<IncomingCallRetrieverResponse> CREATOR = new zzb();

    @SafeParcelable.Constructor
    public IncomingCallRetrieverResponse(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String incomingCallVerificationStatusCode, @SafeParcelable.Param(id = 3) String str2) {
        Intrinsics.checkNotNullParameter(incomingCallVerificationStatusCode, "incomingCallVerificationStatusCode");
        this.zza = str;
        this.zzb = incomingCallVerificationStatusCode;
        this.zzc = str2;
        if (str != null && !Intrinsics.areEqual(incomingCallVerificationStatusCode, IncomingCallRetrieverStatusCodes.INSTANCE.getVerificationStatusCodeString(0))) {
            throw new IllegalArgumentException("incomingCallVerificationStatusCode should be SUCCESS when phone number is set.");
        }
        if (str == null && Intrinsics.areEqual(incomingCallVerificationStatusCode, IncomingCallRetrieverStatusCodes.INSTANCE.getVerificationStatusCodeString(0))) {
            throw new IllegalArgumentException("Phone number must not be null when verificationStatus is SUCCESS.");
        }
    }

    /* renamed from: getErrorDetails, reason: from getter */
    public final String getZzc() {
        return this.zzc;
    }

    /* renamed from: getIncomingCallVerificationStatusCode, reason: from getter */
    public final String getZzb() {
        return this.zzb;
    }

    /* renamed from: getPhoneNumber, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeString(dest, 1, getZza(), false);
        SafeParcelWriter.writeString(dest, 2, getZzb(), false);
        SafeParcelWriter.writeString(dest, 3, getZzc(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
