package androidx.transition;

import android.animation.LayoutTransition;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
class ViewGroupUtilsApi14 {
    private static final int LAYOUT_TRANSITION_CHANGING = 4;
    private static final String TAG = "ViewGroupUtilsApi14";
    private static Method sCancelMethod = null;
    private static boolean sCancelMethodFetched = false;
    private static LayoutTransition sEmptyLayoutTransition = null;
    private static Field sLayoutSuppressedField = null;
    private static boolean sLayoutSuppressedFieldFetched = false;

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void suppressLayout(android.view.ViewGroup r6, boolean r7) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition
            r5 = 1
            r4 = 0
            r3 = 0
            if (r0 != 0) goto L28
            androidx.transition.ViewGroupUtilsApi14$1 r1 = new androidx.transition.ViewGroupUtilsApi14$1
            r1.<init>()
            androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition = r1
            r0 = 2
            r1.setAnimator(r0, r3)
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition
            r0.setAnimator(r5, r3)
            android.animation.LayoutTransition r1 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition
            r0 = 3
            r1.setAnimator(r0, r3)
            android.animation.LayoutTransition r1 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition
            r0 = 4
            r1.setAnimator(r0, r3)
        L28:
            if (r7 == 0) goto L48
            android.animation.LayoutTransition r1 = r6.getLayoutTransition()
            if (r1 == 0) goto L42
            boolean r0 = r1.isRunning()
            if (r0 == 0) goto L39
            cancelLayoutTransition(r1)
        L39:
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition
            if (r1 == r0) goto L42
            int r0 = androidx.transition.R.id.transition_layout_save
            r6.setTag(r0, r1)
        L42:
            android.animation.LayoutTransition r0 = androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition
            r6.setLayoutTransition(r0)
        L47:
            return
        L48:
            r6.setLayoutTransition(r3)
            boolean r0 = androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedFieldFetched
            java.lang.String r2 = "ViewGroupUtilsApi14"
            if (r0 != 0) goto L66
            java.lang.Class<android.view.ViewGroup> r1 = android.view.ViewGroup.class
            java.lang.String r0 = "mLayoutSuppressed"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> L5f
            androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField = r0     // Catch: java.lang.NoSuchFieldException -> L5f
            r0.setAccessible(r5)     // Catch: java.lang.NoSuchFieldException -> L5f
            goto L64
        L5f:
            java.lang.String r0 = "Failed to access mLayoutSuppressed field by reflection"
            android.util.Log.i(r2, r0)
        L64:
            androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedFieldFetched = r5
        L66:
            java.lang.reflect.Field r0 = androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField
            if (r0 == 0) goto L7d
            boolean r1 = r0.getBoolean(r6)     // Catch: java.lang.IllegalAccessException -> L78
            if (r1 == 0) goto L75
            java.lang.reflect.Field r0 = androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField     // Catch: java.lang.IllegalAccessException -> L77
            r0.setBoolean(r6, r4)     // Catch: java.lang.IllegalAccessException -> L77
        L75:
            r4 = r1
            goto L7d
        L77:
            r4 = r1
        L78:
            java.lang.String r0 = "Failed to get mLayoutSuppressed field by reflection"
            android.util.Log.i(r2, r0)
        L7d:
            if (r4 == 0) goto L82
            r6.requestLayout()
        L82:
            int r0 = androidx.transition.R.id.transition_layout_save
            java.lang.Object r1 = r6.getTag(r0)
            android.animation.LayoutTransition r1 = (android.animation.LayoutTransition) r1
            if (r1 == 0) goto L47
            int r0 = androidx.transition.R.id.transition_layout_save
            r6.setTag(r0, r3)
            r6.setLayoutTransition(r1)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ViewGroupUtilsApi14.suppressLayout(android.view.ViewGroup, boolean):void");
    }

    private static void cancelLayoutTransition(LayoutTransition layoutTransition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!sCancelMethodFetched) {
            try {
                Method declaredMethod = LayoutTransition.class.getDeclaredMethod("cancel", new Class[0]);
                sCancelMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i(TAG, "Failed to access cancel method by reflection");
            }
            sCancelMethodFetched = true;
        }
        Method method = sCancelMethod;
        if (method != null) {
            try {
                method.invoke(layoutTransition, new Object[0]);
            } catch (IllegalAccessException unused2) {
                Log.i(TAG, "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i(TAG, "Failed to invoke cancel method by reflection");
            }
        }
    }

    private ViewGroupUtilsApi14() {
    }
}
