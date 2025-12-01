package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.adobe.phonegap.push.PushConstants;
import java.io.IOException;
import java.util.ArrayList;
import net.lingala.zip4j.util.InternalZipConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ConstraintLayoutStates {
    private static final boolean DEBUG = false;
    public static final String TAG = "ConstraintLayoutStates";
    private final ConstraintLayout mConstraintLayout;
    ConstraintSet mDefaultConstraintSet;
    int mCurrentStateId = -1;
    int mCurrentConstraintNumber = -1;
    private SparseArray<State> mStateList = new SparseArray<>();
    private SparseArray<ConstraintSet> mConstraintSetMap = new SparseArray<>();
    private ConstraintsChangedListener mConstraintsChangedListener = null;

    ConstraintLayoutStates(Context context, ConstraintLayout layout, int resourceID) throws XmlPullParserException, Resources.NotFoundException, IOException, NumberFormatException {
        this.mConstraintLayout = layout;
        load(context, resourceID);
    }

    public boolean needsToChange(int id, float width, float height) {
        int i = this.mCurrentStateId;
        if (i != id) {
            return true;
        }
        State stateValueAt = id == -1 ? this.mStateList.valueAt(0) : this.mStateList.get(i);
        return (this.mCurrentConstraintNumber == -1 || !stateValueAt.mVariants.get(this.mCurrentConstraintNumber).match(width, height)) && this.mCurrentConstraintNumber != stateValueAt.findMatch(width, height);
    }

    public void updateConstraints(int id, float width, float height) {
        ConstraintSet constraintSet;
        int i;
        State stateValueAt;
        int iFindMatch;
        ConstraintSet constraintSet2;
        int i2 = this.mCurrentStateId;
        if (i2 == id) {
            if (id == -1) {
                stateValueAt = this.mStateList.valueAt(0);
            } else {
                stateValueAt = this.mStateList.get(i2);
            }
            if ((this.mCurrentConstraintNumber == -1 || !stateValueAt.mVariants.get(this.mCurrentConstraintNumber).match(width, height)) && this.mCurrentConstraintNumber != (iFindMatch = stateValueAt.findMatch(width, height))) {
                if (iFindMatch == -1) {
                    constraintSet2 = this.mDefaultConstraintSet;
                } else {
                    constraintSet2 = stateValueAt.mVariants.get(iFindMatch).mConstraintSet;
                }
                int i3 = iFindMatch == -1 ? stateValueAt.mConstraintID : stateValueAt.mVariants.get(iFindMatch).mConstraintID;
                if (constraintSet2 == null) {
                    return;
                }
                this.mCurrentConstraintNumber = iFindMatch;
                ConstraintsChangedListener constraintsChangedListener = this.mConstraintsChangedListener;
                if (constraintsChangedListener != null) {
                    constraintsChangedListener.preLayoutChange(-1, i3);
                }
                constraintSet2.applyTo(this.mConstraintLayout);
                ConstraintsChangedListener constraintsChangedListener2 = this.mConstraintsChangedListener;
                if (constraintsChangedListener2 != null) {
                    constraintsChangedListener2.postLayoutChange(-1, i3);
                    return;
                }
                return;
            }
            return;
        }
        this.mCurrentStateId = id;
        State state = this.mStateList.get(id);
        int iFindMatch2 = state.findMatch(width, height);
        if (iFindMatch2 == -1) {
            constraintSet = state.mConstraintSet;
        } else {
            constraintSet = state.mVariants.get(iFindMatch2).mConstraintSet;
        }
        if (iFindMatch2 == -1) {
            i = state.mConstraintID;
        } else {
            i = state.mVariants.get(iFindMatch2).mConstraintID;
        }
        if (constraintSet == null) {
            Log.v("ConstraintLayoutStates", new StringBuilder(79).append("NO Constraint set found ! id=").append(id).append(", dim =").append(width).append(", ").append(height).toString());
            return;
        }
        this.mCurrentConstraintNumber = iFindMatch2;
        ConstraintsChangedListener constraintsChangedListener3 = this.mConstraintsChangedListener;
        if (constraintsChangedListener3 != null) {
            constraintsChangedListener3.preLayoutChange(id, i);
        }
        constraintSet.applyTo(this.mConstraintLayout);
        ConstraintsChangedListener constraintsChangedListener4 = this.mConstraintsChangedListener;
        if (constraintsChangedListener4 != null) {
            constraintsChangedListener4.postLayoutChange(id, i);
        }
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.mConstraintsChangedListener = constraintsChangedListener;
    }

    public static class State {
        int mConstraintID;
        ConstraintSet mConstraintSet;
        int mId;
        ArrayList<Variant> mVariants = new ArrayList<>();

        public State(Context context, XmlPullParser parser) throws Resources.NotFoundException {
            this.mConstraintID = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.State_android_id) {
                    this.mId = typedArrayObtainStyledAttributes.getResourceId(index, this.mId);
                } else if (index == R.styleable.State_constraints) {
                    this.mConstraintID = typedArrayObtainStyledAttributes.getResourceId(index, this.mConstraintID);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.mConstraintID);
                    context.getResources().getResourceName(this.mConstraintID);
                    if ("layout".equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.mConstraintSet = constraintSet;
                        constraintSet.clone(context, this.mConstraintID);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void add(Variant size) {
            this.mVariants.add(size);
        }

        public int findMatch(float width, float height) {
            for (int i = 0; i < this.mVariants.size(); i++) {
                if (this.mVariants.get(i).match(width, height)) {
                    return i;
                }
            }
            return -1;
        }
    }

    public static class Variant {
        int mConstraintID;
        ConstraintSet mConstraintSet;
        int mId;
        float mMaxHeight;
        float mMaxWidth;
        float mMinHeight;
        float mMinWidth;

        public Variant(Context context, XmlPullParser parser) throws Resources.NotFoundException {
            this.mMinWidth = Float.NaN;
            this.mMinHeight = Float.NaN;
            this.mMaxWidth = Float.NaN;
            this.mMaxHeight = Float.NaN;
            this.mConstraintID = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.mConstraintID = typedArrayObtainStyledAttributes.getResourceId(index, this.mConstraintID);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.mConstraintID);
                    context.getResources().getResourceName(this.mConstraintID);
                    if ("layout".equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.mConstraintSet = constraintSet;
                        constraintSet.clone(context, this.mConstraintID);
                    }
                } else if (index == R.styleable.Variant_region_heightLessThan) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimension(index, this.mMaxHeight);
                } else if (index == R.styleable.Variant_region_heightMoreThan) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimension(index, this.mMinHeight);
                } else if (index == R.styleable.Variant_region_widthLessThan) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimension(index, this.mMaxWidth);
                } else if (index == R.styleable.Variant_region_widthMoreThan) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimension(index, this.mMinWidth);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean match(float widthDp, float heightDp) {
            if (!Float.isNaN(this.mMinWidth) && widthDp < this.mMinWidth) {
                return false;
            }
            if (!Float.isNaN(this.mMinHeight) && heightDp < this.mMinHeight) {
                return false;
            }
            if (Float.isNaN(this.mMaxWidth) || widthDp <= this.mMaxWidth) {
                return Float.isNaN(this.mMaxHeight) || heightDp <= this.mMaxHeight;
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void load(android.content.Context r9, int r10) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException, java.lang.NumberFormatException {
        /*
            r8 = this;
            android.content.res.Resources r0 = r9.getResources()
            android.content.res.XmlResourceParser r3 = r0.getXml(r10)
            int r0 = r3.getEventType()     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            r2 = 0
        Ld:
            r7 = 1
            if (r0 == r7) goto L8b
            if (r0 == 0) goto L76
            r5 = 2
            if (r0 == r5) goto L16
            goto L7d
        L16:
            java.lang.String r6 = r3.getName()     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            int r0 = r6.hashCode()     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            r4 = 4
            r1 = 3
            switch(r0) {
                case -1349929691: goto L24;
                case 80204913: goto L2e;
                case 1382829617: goto L38;
                case 1657696882: goto L41;
                case 1901439077: goto L4b;
                default: goto L23;
            }     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
        L23:
            goto L54
        L24:
            java.lang.String r0 = "ConstraintSet"
            boolean r0 = r6.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            if (r0 == 0) goto L54
            r7 = r4
            goto L57
        L2e:
            java.lang.String r0 = "State"
            boolean r0 = r6.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            if (r0 == 0) goto L54
            r7 = r5
            goto L57
        L38:
            java.lang.String r0 = "StateSet"
            boolean r0 = r6.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            if (r0 == 0) goto L54
            goto L57
        L41:
            java.lang.String r0 = "layoutDescription"
            boolean r0 = r6.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            if (r0 == 0) goto L54
            r7 = 0
            goto L57
        L4b:
            java.lang.String r0 = "Variant"
            boolean r0 = r6.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            if (r0 == 0) goto L54
            goto L56
        L54:
            r7 = -1
            goto L57
        L56:
            r7 = r1
        L57:
            if (r7 == r5) goto L69
            if (r7 == r1) goto L5e
            if (r7 == r4) goto L7a
            goto L7d
        L5e:
            androidx.constraintlayout.widget.ConstraintLayoutStates$Variant r0 = new androidx.constraintlayout.widget.ConstraintLayoutStates$Variant     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            r0.<init>(r9, r3)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            if (r2 == 0) goto L7d
            r2.add(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            goto L7d
        L69:
            androidx.constraintlayout.widget.ConstraintLayoutStates$State r2 = new androidx.constraintlayout.widget.ConstraintLayoutStates$State     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            r2.<init>(r9, r3)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            android.util.SparseArray<androidx.constraintlayout.widget.ConstraintLayoutStates$State> r1 = r8.mStateList     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            int r0 = r2.mId     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            r1.put(r0, r2)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            goto L7d
        L76:
            r3.getName()     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            goto L7d
        L7a:
            r8.parseConstraintSet(r9, r3)     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
        L7d:
            int r0 = r3.next()     // Catch: org.xmlpull.v1.XmlPullParserException -> L82 java.io.IOException -> L87
            goto Ld
        L82:
            r0 = move-exception
            r0.printStackTrace()
            goto L8b
        L87:
            r0 = move-exception
            r0.printStackTrace()
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayoutStates.load(android.content.Context, int):void");
    }

    private void parseConstraintSet(Context context, XmlPullParser parser) throws NumberFormatException {
        int identifier;
        ConstraintSet constraintSet = new ConstraintSet();
        int attributeCount = parser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = parser.getAttributeName(i);
            String attributeValue = parser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && PushConstants.CHANNEL_ID.equals(attributeName)) {
                if (attributeValue.contains(InternalZipConstants.ZIP_FILE_SEPARATOR)) {
                    identifier = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), PushConstants.CHANNEL_ID, context.getPackageName());
                } else {
                    identifier = -1;
                }
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                constraintSet.load(context, parser);
                this.mConstraintSetMap.put(identifier, constraintSet);
                return;
            }
        }
    }
}
