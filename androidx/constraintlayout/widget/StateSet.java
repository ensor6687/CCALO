package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class StateSet {
    private static final boolean DEBUG = false;
    public static final String TAG = "ConstraintLayoutStates";
    ConstraintSet mDefaultConstraintSet;
    int mDefaultState = -1;
    int mCurrentStateId = -1;
    int mCurrentConstraintNumber = -1;
    private SparseArray<State> mStateList = new SparseArray<>();
    private SparseArray<ConstraintSet> mConstraintSetMap = new SparseArray<>();
    private ConstraintsChangedListener mConstraintsChangedListener = null;

    public StateSet(Context context, XmlPullParser parser) throws XmlPullParserException, IOException {
        load(context, parser);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void load(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r8 = this;
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r10)
            int[] r0 = androidx.constraintlayout.widget.R.styleable.StateSet
            android.content.res.TypedArray r4 = r9.obtainStyledAttributes(r1, r0)
            int r3 = r4.getIndexCount()
            r7 = 0
            r2 = r7
        L10:
            if (r2 >= r3) goto L25
            int r1 = r4.getIndex(r2)
            int r0 = androidx.constraintlayout.widget.R.styleable.StateSet_defaultState
            if (r1 != r0) goto L22
            int r0 = r8.mDefaultState
            int r0 = r4.getResourceId(r1, r0)
            r8.mDefaultState = r0
        L22:
            int r2 = r2 + 1
            goto L10
        L25:
            r4.recycle()
            int r0 = r10.getEventType()     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            r2 = 0
        L2d:
            r6 = 1
            if (r0 == r6) goto La9
            if (r0 == 0) goto L93
            java.lang.String r5 = "StateSet"
            r4 = 3
            r3 = 2
            if (r0 == r3) goto L46
            if (r0 == r4) goto L3b
            goto L9a
        L3b:
            java.lang.String r0 = r10.getName()     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            boolean r0 = r5.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            if (r0 == 0) goto L9a
            goto L9f
        L46:
            java.lang.String r1 = r10.getName()     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            int r0 = r1.hashCode()     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            switch(r0) {
                case 80204913: goto L52;
                case 1301459538: goto L5c;
                case 1382829617: goto L66;
                case 1901439077: goto L6d;
                default: goto L51;
            }     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
        L51:
            goto L76
        L52:
            java.lang.String r0 = "State"
            boolean r0 = r1.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            if (r0 == 0) goto L76
            r6 = r3
            goto L79
        L5c:
            java.lang.String r0 = "LayoutDescription"
            boolean r0 = r1.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            if (r0 == 0) goto L76
            r6 = r7
            goto L79
        L66:
            boolean r0 = r1.equals(r5)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            if (r0 == 0) goto L76
            goto L79
        L6d:
            java.lang.String r0 = "Variant"
            boolean r0 = r1.equals(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            if (r0 == 0) goto L76
            goto L78
        L76:
            r6 = -1
            goto L79
        L78:
            r6 = r4
        L79:
            if (r6 == r3) goto L86
            if (r6 == r4) goto L7e
            goto L9a
        L7e:
            androidx.constraintlayout.widget.StateSet$Variant r0 = new androidx.constraintlayout.widget.StateSet$Variant     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            r0.<init>(r9, r10)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            if (r2 == 0) goto L9a
            goto L97
        L86:
            androidx.constraintlayout.widget.StateSet$State r2 = new androidx.constraintlayout.widget.StateSet$State     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            r2.<init>(r9, r10)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            android.util.SparseArray<androidx.constraintlayout.widget.StateSet$State> r1 = r8.mStateList     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            int r0 = r2.mId     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            r1.put(r0, r2)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            goto L9a
        L93:
            r10.getName()     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            goto L9a
        L97:
            r2.add(r0)     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
        L9a:
            int r0 = r10.next()     // Catch: org.xmlpull.v1.XmlPullParserException -> La0 java.io.IOException -> La5
            goto L2d
        L9f:
            return
        La0:
            r0 = move-exception
            r0.printStackTrace()
            goto La9
        La5:
            r0 = move-exception
            r0.printStackTrace()
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.load(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public boolean needsToChange(int id, float width, float height) {
        int i = this.mCurrentStateId;
        if (i != id) {
            return true;
        }
        State stateValueAt = id == -1 ? this.mStateList.valueAt(0) : this.mStateList.get(i);
        return (this.mCurrentConstraintNumber == -1 || !stateValueAt.mVariants.get(this.mCurrentConstraintNumber).match(width, height)) && this.mCurrentConstraintNumber != stateValueAt.findMatch(width, height);
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.mConstraintsChangedListener = constraintsChangedListener;
    }

    public int stateGetConstraintID(int id, int width, int height) {
        return updateConstraints(-1, id, width, height);
    }

    public int convertToConstraintSet(int currentConstrainSettId, int stateId, float width, float height) {
        State state = this.mStateList.get(stateId);
        if (state == null) {
            return stateId;
        }
        if (width == -1.0f || height == -1.0f) {
            if (state.mConstraintID == currentConstrainSettId) {
                return currentConstrainSettId;
            }
            Iterator<Variant> it2 = state.mVariants.iterator();
            while (it2.hasNext()) {
                if (currentConstrainSettId == it2.next().mConstraintID) {
                    return currentConstrainSettId;
                }
            }
            return state.mConstraintID;
        }
        Iterator<Variant> it3 = state.mVariants.iterator();
        Variant variant = null;
        while (it3.hasNext()) {
            Variant next = it3.next();
            if (next.match(width, height)) {
                if (currentConstrainSettId == next.mConstraintID) {
                    return currentConstrainSettId;
                }
                variant = next;
            }
        }
        if (variant != null) {
            return variant.mConstraintID;
        }
        return state.mConstraintID;
    }

    public int updateConstraints(int currentId, int id, float width, float height) {
        int iFindMatch;
        if (currentId == id) {
            State stateValueAt = id == -1 ? this.mStateList.valueAt(0) : this.mStateList.get(this.mCurrentStateId);
            if (stateValueAt == null) {
                return -1;
            }
            return ((this.mCurrentConstraintNumber == -1 || !stateValueAt.mVariants.get(currentId).match(width, height)) && currentId != (iFindMatch = stateValueAt.findMatch(width, height))) ? iFindMatch == -1 ? stateValueAt.mConstraintID : stateValueAt.mVariants.get(iFindMatch).mConstraintID : currentId;
        }
        State state = this.mStateList.get(id);
        if (state == null) {
            return -1;
        }
        int iFindMatch2 = state.findMatch(width, height);
        return iFindMatch2 == -1 ? state.mConstraintID : state.mVariants.get(iFindMatch2).mConstraintID;
    }

    /* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
    public static class State {
        int mConstraintID;
        int mId;
        boolean mIsLayout;
        ArrayList<Variant> mVariants = new ArrayList<>();

        public State(Context context, XmlPullParser parser) throws Resources.NotFoundException {
            this.mConstraintID = -1;
            this.mIsLayout = false;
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
                        this.mIsLayout = true;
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
        int mId;
        boolean mIsLayout;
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
            this.mIsLayout = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.mConstraintID = typedArrayObtainStyledAttributes.getResourceId(index, this.mConstraintID);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.mConstraintID);
                    context.getResources().getResourceName(this.mConstraintID);
                    if ("layout".equals(resourceTypeName)) {
                        this.mIsLayout = true;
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
}
