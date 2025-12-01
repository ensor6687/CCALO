package com.vidyo.lmi;

import android.util.Log;
import com.adobe.phonegap.push.PushConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;

/* compiled from: Logger.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0005\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0082 \u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a0\u0010\b\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0080\bø\u0001\u0000\u001a&\u0010\u000e\u001a\u00020\u000f*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0080\bø\u0001\u0000\u001a*\u0010\u0010\u001a\u00020\u0001*\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0080\bø\u0001\u0000\u001a*\u0010\u0011\u001a\u00020\u0001*\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0080\bø\u0001\u0000\u001a*\u0010\u0012\u001a\u00020\u0001*\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0080\bø\u0001\u0000\u001a*\u0010\u0013\u001a\u00020\u0001*\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0080\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"logNative", "", FirebaseAnalytics.Param.LEVEL, "", PushConstants.MESSAGE, "", "printLogMessage", "Lcom/vidyo/lmi/LogLevel;", "log", "Lcom/vidyo/lmi/Loggable;", "exception", "", "block", "Lkotlin/Function0;", "logAndThrowE", "", "logD", "logE", "logI", "logW", "library_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class LoggerKt {
    private static final native void logNative(int i, String str);

    public static /* synthetic */ void logD$default(Loggable loggable, Throwable th, Function0 block, int i, Object obj) {
        String str;
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Debug;
        String str2 = (String) block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + str2;
        } else {
            str = loggable.getLogTag() + ": " + str2 + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(logLevel, str);
    }

    public static final void logD(Loggable loggable, Throwable th, Function0<String> block) {
        String str;
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Debug;
        String strInvoke = block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + strInvoke;
        } else {
            str = loggable.getLogTag() + ": " + strInvoke + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(logLevel, str);
    }

    public static /* synthetic */ void logI$default(Loggable loggable, Throwable th, Function0 block, int i, Object obj) {
        String str;
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Info;
        String str2 = (String) block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + str2;
        } else {
            str = loggable.getLogTag() + ": " + str2 + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(logLevel, str);
    }

    public static final void logI(Loggable loggable, Throwable th, Function0<String> block) {
        String str;
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Info;
        String strInvoke = block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + strInvoke;
        } else {
            str = loggable.getLogTag() + ": " + strInvoke + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(logLevel, str);
    }

    public static /* synthetic */ void logW$default(Loggable loggable, Throwable th, Function0 block, int i, Object obj) {
        String str;
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Warning;
        String str2 = (String) block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + str2;
        } else {
            str = loggable.getLogTag() + ": " + str2 + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(logLevel, str);
    }

    public static final void logW(Loggable loggable, Throwable th, Function0<String> block) {
        String str;
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Warning;
        String strInvoke = block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + strInvoke;
        } else {
            str = loggable.getLogTag() + ": " + strInvoke + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(logLevel, str);
    }

    public static /* synthetic */ void logE$default(Loggable loggable, Throwable th, Function0 block, int i, Object obj) {
        String str;
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Error;
        String str2 = (String) block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + str2;
        } else {
            str = loggable.getLogTag() + ": " + str2 + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(logLevel, str);
    }

    public static final void logE(Loggable loggable, Throwable th, Function0<String> block) {
        String str;
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Error;
        String strInvoke = block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + strInvoke;
        } else {
            str = loggable.getLogTag() + ": " + strInvoke + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(logLevel, str);
    }

    public static final void log(Loggable loggable, LogLevel level, Throwable th, Function0<String> block) {
        String str;
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(block, "block");
        String strInvoke = block.invoke();
        if (th == null) {
            str = loggable.getLogTag() + ": " + strInvoke;
        } else {
            str = loggable.getLogTag() + ": " + strInvoke + IOUtils.LINE_SEPARATOR_UNIX + th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
        }
        printLogMessage(level, str);
    }

    public static final void printLogMessage(LogLevel level, String message) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        logNative(level.getJniValue(), message);
    }

    public static final Void logAndThrowE(Loggable loggable, Throwable exception, Function0<String> block) throws Throwable {
        Intrinsics.checkNotNullParameter(loggable, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(block, "block");
        LogLevel logLevel = LogLevel.Error;
        String strInvoke = block.invoke();
        printLogMessage(logLevel, loggable.getLogTag() + ": " + strInvoke + IOUtils.LINE_SEPARATOR_UNIX + exception.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(exception));
        throw exception;
    }
}
