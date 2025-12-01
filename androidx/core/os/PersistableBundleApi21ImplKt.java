package androidx.core.os;

import android.os.PersistableBundle;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;

/* compiled from: PersistableBundle.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0007¨\u0006\r"}, d2 = {"Landroidx/core/os/PersistableBundleApi21ImplKt;", "", "()V", "createPersistableBundle", "Landroid/os/PersistableBundle;", "capacity", "", "putValue", "", "persistableBundle", "key", "", "value", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class PersistableBundleApi21ImplKt {
    public static final PersistableBundleApi21ImplKt INSTANCE = new PersistableBundleApi21ImplKt();

    private PersistableBundleApi21ImplKt() {
    }

    @JvmStatic
    public static final PersistableBundle createPersistableBundle(int capacity) {
        return new PersistableBundle(capacity);
    }

    @JvmStatic
    public static final void putValue(PersistableBundle persistableBundle, String key, Object value) {
        if (value == null) {
            persistableBundle.putString(key, null);
            return;
        }
        if (value instanceof Boolean) {
            PersistableBundleApi22ImplKt.putBoolean(persistableBundle, key, ((Boolean) value).booleanValue());
            return;
        }
        if (!(value instanceof Double)) {
            if (!(value instanceof Integer)) {
                if (!(value instanceof Long)) {
                    if (!(value instanceof String)) {
                        if (value instanceof boolean[]) {
                            PersistableBundleApi22ImplKt.putBooleanArray(persistableBundle, key, (boolean[]) value);
                            return;
                        }
                        if (!(value instanceof double[])) {
                            if (!(value instanceof int[])) {
                                if (!(value instanceof long[])) {
                                    if (value instanceof Object[]) {
                                        Class<?> componentType = value.getClass().getComponentType();
                                        Intrinsics.checkNotNull(componentType);
                                        if (String.class.isAssignableFrom(componentType)) {
                                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                                            persistableBundle.putStringArray(key, (String[]) value);
                                            return;
                                        } else {
                                            throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + key + Typography.quote);
                                        }
                                    }
                                    throw new IllegalArgumentException("Illegal value type " + value.getClass().getCanonicalName() + " for key \"" + key + Typography.quote);
                                }
                                persistableBundle.putLongArray(key, (long[]) value);
                                return;
                            }
                            persistableBundle.putIntArray(key, (int[]) value);
                            return;
                        }
                        persistableBundle.putDoubleArray(key, (double[]) value);
                        return;
                    }
                    persistableBundle.putString(key, (String) value);
                    return;
                }
                persistableBundle.putLong(key, ((Number) value).longValue());
                return;
            }
            persistableBundle.putInt(key, ((Number) value).intValue());
            return;
        }
        persistableBundle.putDouble(key, ((Number) value).doubleValue());
    }
}
