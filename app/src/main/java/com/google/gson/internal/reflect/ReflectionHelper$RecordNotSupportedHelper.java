package com.google.gson.internal.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectionHelper$RecordNotSupportedHelper extends ReflectionHelper$RecordHelper {
    private ReflectionHelper$RecordNotSupportedHelper() {
        super(null);
    }

    @Override // com.google.gson.internal.reflect.ReflectionHelper$RecordHelper
    public Method getAccessor(Class<?> cls, Field field) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override // com.google.gson.internal.reflect.ReflectionHelper$RecordHelper
    public <T> Constructor<T> getCanonicalRecordConstructor(Class<T> cls) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override // com.google.gson.internal.reflect.ReflectionHelper$RecordHelper
    public String[] getRecordComponentNames(Class<?> cls) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override // com.google.gson.internal.reflect.ReflectionHelper$RecordHelper
    public boolean isRecord(Class<?> cls) {
        return false;
    }

    public /* synthetic */ ReflectionHelper$RecordNotSupportedHelper(ReflectionHelper$1 reflectionHelper$1) {
        this();
    }
}
