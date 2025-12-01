package org.junit;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public @interface Test {
    Class<? extends Throwable> expected() default None.class;

    long timeout() default 0;

    public static class None extends Throwable {
        private static final long serialVersionUID = 1;

        private None() {
        }
    }
}
