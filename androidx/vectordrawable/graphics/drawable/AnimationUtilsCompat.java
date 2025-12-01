package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class AnimationUtilsCompat {
    public static Interpolator loadInterpolator(Context context, int i) throws Resources.NotFoundException {
        return AnimationUtils.loadInterpolator(context, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c7, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.view.animation.Interpolator createInterpolatorFromXml(android.content.Context r4, android.content.res.Resources r5, android.content.res.Resources.Theme r6, org.xmlpull.v1.XmlPullParser r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            int r2 = r7.getDepth()
            r0 = 0
        L5:
            int r3 = r7.next()
            r1 = 3
            if (r3 != r1) goto L12
            int r1 = r7.getDepth()
            if (r1 <= r2) goto Lc7
        L12:
            r1 = 1
            if (r3 == r1) goto Lc7
            r1 = 2
            if (r3 == r1) goto L19
            goto L5
        L19:
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r7)
            java.lang.String r3 = r7.getName()
            java.lang.String r0 = "linearInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L2f
            android.view.animation.LinearInterpolator r0 = new android.view.animation.LinearInterpolator
            r0.<init>()
            goto L5
        L2f:
            java.lang.String r0 = "accelerateInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3d
            android.view.animation.AccelerateInterpolator r0 = new android.view.animation.AccelerateInterpolator
            r0.<init>(r4, r1)
        L3c:
            goto L5
        L3d:
            java.lang.String r0 = "decelerateInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4b
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>(r4, r1)
            goto L3c
        L4b:
            java.lang.String r0 = "accelerateDecelerateInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L59
            android.view.animation.AccelerateDecelerateInterpolator r0 = new android.view.animation.AccelerateDecelerateInterpolator
            r0.<init>()
            goto L5
        L59:
            java.lang.String r0 = "cycleInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L67
            android.view.animation.CycleInterpolator r0 = new android.view.animation.CycleInterpolator
            r0.<init>(r4, r1)
            goto L3c
        L67:
            java.lang.String r0 = "anticipateInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L75
            android.view.animation.AnticipateInterpolator r0 = new android.view.animation.AnticipateInterpolator
            r0.<init>(r4, r1)
            goto L3c
        L75:
            java.lang.String r0 = "overshootInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L83
            android.view.animation.OvershootInterpolator r0 = new android.view.animation.OvershootInterpolator
            r0.<init>(r4, r1)
            goto L3c
        L83:
            java.lang.String r0 = "anticipateOvershootInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L91
            android.view.animation.AnticipateOvershootInterpolator r0 = new android.view.animation.AnticipateOvershootInterpolator
            r0.<init>(r4, r1)
            goto L3c
        L91:
            java.lang.String r0 = "bounceInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La0
            android.view.animation.BounceInterpolator r0 = new android.view.animation.BounceInterpolator
            r0.<init>()
            goto L5
        La0:
            java.lang.String r0 = "pathInterpolator"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lae
            androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat r0 = new androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat
            r0.<init>(r4, r1, r7)
            goto L3c
        Lae:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown interpolator name: "
            r1.<init>(r0)
            java.lang.String r0 = r7.getName()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        Lc7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.createInterpolatorFromXml(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser):android.view.animation.Interpolator");
    }

    private AnimationUtilsCompat() {
    }
}
