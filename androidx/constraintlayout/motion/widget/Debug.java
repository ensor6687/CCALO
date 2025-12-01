package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.CharBuffer;
import me.leolin.shortcutbadger.BuildConfig;
import org.apache.commons.io.FilenameUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Debug {
    public static void logStack(String tag, String msg, int n) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(n, stackTrace.length - 1);
        String strConcat = " ";
        for (int i = 1; i <= iMin; i++) {
            String fileName = stackTrace[i].getFileName();
            int lineNumber = stackTrace[i].getLineNumber();
            String methodName = stackTrace[i].getMethodName();
            String string = new StringBuilder(String.valueOf(fileName).length() + 16 + String.valueOf(methodName).length()).append(".(").append(fileName).append(":").append(lineNumber).append(") ").append(methodName).toString();
            strConcat = String.valueOf(strConcat).concat(" ");
            Log.v(tag, new StringBuilder(String.valueOf(msg).length() + String.valueOf(strConcat).length() + String.valueOf(string).length() + String.valueOf(strConcat).length()).append(msg).append(strConcat).append(string).append(strConcat).toString());
        }
    }

    public static void printStack(String msg, int n) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(n, stackTrace.length - 1);
        String strConcat = " ";
        for (int i = 1; i <= iMin; i++) {
            String fileName = stackTrace[i].getFileName();
            String string = new StringBuilder(String.valueOf(fileName).length() + 16).append(".(").append(fileName).append(":").append(stackTrace[i].getLineNumber()).append(") ").toString();
            strConcat = String.valueOf(strConcat).concat(" ");
            System.out.println(new StringBuilder(String.valueOf(msg).length() + String.valueOf(strConcat).length() + String.valueOf(string).length() + String.valueOf(strConcat).length()).append(msg).append(strConcat).append(string).append(strConcat).toString());
        }
    }

    public static String getName(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static void dumpPoc(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        String string = new StringBuilder(String.valueOf(fileName).length() + 15).append(".(").append(fileName).append(":").append(stackTraceElement.getLineNumber()).append(")").toString();
        Class<?> cls = obj.getClass();
        PrintStream printStream = System.out;
        String name = cls.getName();
        printStream.println(new StringBuilder(String.valueOf(string).length() + 35 + String.valueOf(name).length()).append(string).append("------------- ").append(name).append(" --------------------").toString());
        for (Field field : cls.getFields()) {
            try {
                Object obj2 = field.get(obj);
                if (field.getName().startsWith("layout_constraint") && ((!(obj2 instanceof Integer) || !obj2.toString().equals("-1")) && ((!(obj2 instanceof Integer) || !obj2.toString().equals("0")) && ((!(obj2 instanceof Float) || !obj2.toString().equals(BuildConfig.VERSION_NAME)) && (!(obj2 instanceof Float) || !obj2.toString().equals("0.5")))))) {
                    PrintStream printStream2 = System.out;
                    String name2 = field.getName();
                    String strValueOf = String.valueOf(obj2);
                    printStream2.println(new StringBuilder(String.valueOf(string).length() + 5 + String.valueOf(name2).length() + String.valueOf(strValueOf).length()).append(string).append("    ").append(name2).append(" ").append(strValueOf).toString());
                }
            } catch (IllegalAccessException unused) {
            }
        }
        PrintStream printStream3 = System.out;
        String simpleName = cls.getSimpleName();
        printStream3.println(new StringBuilder(String.valueOf(string).length() + 35 + String.valueOf(simpleName).length()).append(string).append("------------- ").append(simpleName).append(" --------------------").toString());
    }

    public static String getName(Context context, int id) {
        if (id != -1) {
            try {
                return context.getResources().getResourceEntryName(id);
            } catch (Exception unused) {
                return new StringBuilder(12).append("?").append(id).toString();
            }
        }
        return "UNKNOWN";
    }

    public static String getName(Context context, int[] id) throws Resources.NotFoundException {
        String string;
        try {
            String string2 = new StringBuilder(12).append(id.length).append("[").toString();
            int i = 0;
            while (i < id.length) {
                String strValueOf = String.valueOf(string2);
                String str = i == 0 ? "" : " ";
                String strConcat = str.length() != 0 ? strValueOf.concat(str) : new String(strValueOf);
                try {
                    string = context.getResources().getResourceEntryName(id[i]);
                } catch (Resources.NotFoundException unused) {
                    string = new StringBuilder(14).append("? ").append(id[i]).append(" ").toString();
                }
                String strValueOf2 = String.valueOf(strConcat);
                String strValueOf3 = String.valueOf(string);
                string2 = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
                i++;
            }
            return String.valueOf(string2).concat("]");
        } catch (Exception e) {
            Log.v("DEBUG", e.toString());
            return "UNKNOWN";
        }
    }

    public static String getState(MotionLayout layout, int stateId) {
        return getState(layout, stateId, -1);
    }

    public static String getState(MotionLayout layout, int stateId, int len) throws Resources.NotFoundException {
        int length;
        if (stateId == -1) {
            return "UNDEFINED";
        }
        String resourceEntryName = layout.getContext().getResources().getResourceEntryName(stateId);
        if (len == -1) {
            return resourceEntryName;
        }
        if (resourceEntryName.length() > len) {
            resourceEntryName = resourceEntryName.replaceAll("([^_])[aeiou]+", "$1");
        }
        return (resourceEntryName.length() <= len || (length = resourceEntryName.replaceAll("[^_]", "").length()) <= 0) ? resourceEntryName : resourceEntryName.replaceAll(String.valueOf(CharBuffer.allocate((resourceEntryName.length() - len) / length).toString().replace((char) 0, FilenameUtils.EXTENSION_SEPARATOR)).concat("_"), "_");
    }

    public static String getActionType(MotionEvent event) throws SecurityException {
        int action = event.getAction();
        for (Field field : MotionEvent.class.getFields()) {
            if (Modifier.isStatic(field.getModifiers()) && field.getType().equals(Integer.TYPE) && field.getInt(null) == action) {
                return field.getName();
            }
        }
        return "---";
    }

    public static String getLocation() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        return new StringBuilder(String.valueOf(fileName).length() + 15).append(".(").append(fileName).append(":").append(stackTraceElement.getLineNumber()).append(")").toString();
    }

    public static String getLoc() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        String methodName = stackTraceElement.getMethodName();
        return new StringBuilder(String.valueOf(fileName).length() + 18 + String.valueOf(methodName).length()).append(".(").append(fileName).append(":").append(lineNumber).append(") ").append(methodName).append("()").toString();
    }

    public static String getLocation2() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        String fileName = stackTraceElement.getFileName();
        return new StringBuilder(String.valueOf(fileName).length() + 15).append(".(").append(fileName).append(":").append(stackTraceElement.getLineNumber()).append(")").toString();
    }

    public static String getCallFrom(int n) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[n + 2];
        String fileName = stackTraceElement.getFileName();
        return new StringBuilder(String.valueOf(fileName).length() + 15).append(".(").append(fileName).append(":").append(stackTraceElement.getLineNumber()).append(")").toString();
    }

    public static void dumpLayoutParams(ViewGroup layout, String str) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        String string = new StringBuilder(String.valueOf(fileName).length() + 18 + String.valueOf(str).length()).append(".(").append(fileName).append(":").append(stackTraceElement.getLineNumber()).append(") ").append(str).append("  ").toString();
        int childCount = layout.getChildCount();
        System.out.println(new StringBuilder(String.valueOf(str).length() + 21).append(str).append(" children ").append(childCount).toString());
        for (int i = 0; i < childCount; i++) {
            View childAt = layout.getChildAt(i);
            PrintStream printStream = System.out;
            String name = getName(childAt);
            printStream.println(new StringBuilder(String.valueOf(string).length() + 5 + String.valueOf(name).length()).append(string).append("     ").append(name).toString());
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            for (Field field : layoutParams.getClass().getFields()) {
                try {
                    Object obj = field.get(layoutParams);
                    if (field.getName().contains("To") && !obj.toString().equals("-1")) {
                        PrintStream printStream2 = System.out;
                        String name2 = field.getName();
                        String strValueOf = String.valueOf(obj);
                        printStream2.println(new StringBuilder(String.valueOf(string).length() + 8 + String.valueOf(name2).length() + String.valueOf(strValueOf).length()).append(string).append("       ").append(name2).append(" ").append(strValueOf).toString());
                    }
                } catch (IllegalAccessException unused) {
                }
            }
        }
    }

    public static void dumpLayoutParams(ViewGroup.LayoutParams param, String str) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String fileName = stackTraceElement.getFileName();
        String string = new StringBuilder(String.valueOf(fileName).length() + 18 + String.valueOf(str).length()).append(".(").append(fileName).append(":").append(stackTraceElement.getLineNumber()).append(") ").append(str).append("  ").toString();
        PrintStream printStream = System.out;
        String name = param.getClass().getName();
        printStream.println(new StringBuilder(String.valueOf(string).length() + 28 + String.valueOf(name).length()).append(" >>>>>>>>>>>>>>>>>>. dump ").append(string).append("  ").append(name).toString());
        for (Field field : param.getClass().getFields()) {
            try {
                Object obj = field.get(param);
                String name2 = field.getName();
                if (name2.contains("To") && !obj.toString().equals("-1")) {
                    PrintStream printStream2 = System.out;
                    String strValueOf = String.valueOf(obj);
                    printStream2.println(new StringBuilder(String.valueOf(string).length() + 8 + String.valueOf(name2).length() + String.valueOf(strValueOf).length()).append(string).append("       ").append(name2).append(" ").append(strValueOf).toString());
                }
            } catch (IllegalAccessException unused) {
            }
        }
        PrintStream printStream3 = System.out;
        String strValueOf2 = String.valueOf(string);
        printStream3.println(strValueOf2.length() != 0 ? " <<<<<<<<<<<<<<<<< dump ".concat(strValueOf2) : new String(" <<<<<<<<<<<<<<<<< dump "));
    }
}
