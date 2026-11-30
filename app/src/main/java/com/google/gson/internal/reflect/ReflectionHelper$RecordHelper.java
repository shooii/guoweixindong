package com.google.gson.internal.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ReflectionHelper$RecordHelper {
    private ReflectionHelper$RecordHelper() {
    }

    public abstract Method getAccessor(Class<?> cls, Field field);

    public abstract <T> Constructor<T> getCanonicalRecordConstructor(Class<T> cls);

    public abstract String[] getRecordComponentNames(Class<?> cls);

    public abstract boolean isRecord(Class<?> cls);

    public /* synthetic */ ReflectionHelper$RecordHelper(ReflectionHelper$1 reflectionHelper$1) {
        this();
    }
}
