package org.altbeacon.beacon.logging;

import android.util.Log;
import com.adobe.phonegap.push.PushConstants;
import com.nimbusds.jose.HeaderParameterNames;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.MissingFormatArgumentException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* compiled from: ApiTrackingLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ9\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011JC\u0010\u000b\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J9\u0010\u0015\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011JC\u0010\u0015\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J/\u0010\u0016\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0002\u0010\u0017J\u0011\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\u0002\u0010\u0019J9\u0010\u001a\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011JC\u0010\u001a\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J\u0012\u0010\u001b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0002J9\u0010\u001c\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011JC\u0010\u001c\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014J9\u0010\u001d\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011JC\u0010\u001d\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0014R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lorg/altbeacon/beacon/logging/ApiTrackingLogger;", "Lorg/altbeacon/beacon/logging/Logger;", "()V", "apiCalls", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "dateformat", "Ljava/text/SimpleDateFormat;", "clearApiCalls", "", "d", HeaderParameterNames.AUTHENTICATION_TAG, PushConstants.MESSAGE, "args", "", "", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", JWKParameterNames.RSA_OTHER_PRIMES__FACTOR_CRT_COEFFICIENT, "", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", JWKParameterNames.RSA_EXPONENT, "formatString", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "getApiCalls", "()[Ljava/lang/String;", "i", "trackApiLogs", "v", "w", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class ApiTrackingLogger implements Logger {
    private ArrayList<String> apiCalls = new ArrayList<>();
    private final SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    protected final String formatString(String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            if (args.length != 0 && message != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                return str;
            }
            Intrinsics.checkNotNull(message);
            return message;
        } catch (MissingFormatArgumentException unused) {
            Intrinsics.checkNotNull(message);
            return message;
        }
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void v(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.v(tag, new VerboseAndroidLogger().formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void v(Throwable t, String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.v(tag, formatString(message, Arrays.copyOf(args, args.length)), t);
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void d(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.d(tag, formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void d(Throwable t, String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.d(tag, formatString(message, Arrays.copyOf(args, args.length)), t);
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void i(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.i(tag, formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void i(Throwable t, String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.i(tag, formatString(message, Arrays.copyOf(args, args.length)), t);
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void w(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.w(tag, formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void w(Throwable t, String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.w(tag, formatString(message, Arrays.copyOf(args, args.length)), t);
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void e(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.e(tag, formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void e(Throwable t, String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        Log.e(tag, formatString(message, Arrays.copyOf(args, args.length)), t);
    }

    private final void trackApiLogs(String message) {
        if (message == null || StringsKt.indexOf$default((CharSequence) message, "API", 0, false, 6, (Object) null) != 0) {
            return;
        }
        this.apiCalls.add(this.dateformat.format(new Date()) + " " + message);
    }

    public final String[] getApiCalls() {
        Object[] array = this.apiCalls.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void clearApiCalls() {
        this.apiCalls.clear();
    }
}
