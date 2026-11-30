package com.google.gson.internal;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ReflectionAccessFilterHelper$AccessChecker {
    static final ReflectionAccessFilterHelper$AccessChecker INSTANCE;

    static {
        ReflectionAccessFilterHelper$AccessChecker reflectionAccessFilterHelper$AccessChecker$1;
        if (JavaVersion.isJava9OrLater()) {
            try {
                reflectionAccessFilterHelper$AccessChecker$1 = new ReflectionAccessFilterHelper$AccessChecker$1(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
                reflectionAccessFilterHelper$AccessChecker$1 = null;
            }
        } else {
            reflectionAccessFilterHelper$AccessChecker$1 = null;
        }
        if (reflectionAccessFilterHelper$AccessChecker$1 == null) {
            reflectionAccessFilterHelper$AccessChecker$1 = new ReflectionAccessFilterHelper$AccessChecker$2();
        }
        INSTANCE = reflectionAccessFilterHelper$AccessChecker$1;
    }

    private ReflectionAccessFilterHelper$AccessChecker() {
    }

    public abstract boolean canAccess(AccessibleObject accessibleObject, Object obj);

    public /* synthetic */ ReflectionAccessFilterHelper$AccessChecker(ReflectionAccessFilterHelper$1 reflectionAccessFilterHelper$1) {
        this();
    }
}
