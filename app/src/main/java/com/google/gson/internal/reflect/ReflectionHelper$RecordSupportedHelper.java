package com.google.gson.internal.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectionHelper$RecordSupportedHelper extends ReflectionHelper$RecordHelper {
    private final Method getName;
    private final Method getRecordComponents;
    private final Method getType;
    private final Method isRecord;

    private ReflectionHelper$RecordSupportedHelper() throws NoSuchMethodException, ClassNotFoundException {
        super(null);
        this.isRecord = Class.class.getMethod("isRecord", null);
        this.getRecordComponents = Class.class.getMethod("getRecordComponents", null);
        Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
        this.getName = cls.getMethod("getName", null);
        this.getType = cls.getMethod("getType", null);
    }

    @Override // com.google.gson.internal.reflect.ReflectionHelper$RecordHelper
    public Method getAccessor(Class<?> cls, Field field) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e) {
            throw ReflectionHelper.access$300(e);
        }
    }

    @Override // com.google.gson.internal.reflect.ReflectionHelper$RecordHelper
    public <T> Constructor<T> getCanonicalRecordConstructor(Class<T> cls) {
        try {
            Object[] objArr = (Object[]) this.getRecordComponents.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = (Class) this.getType.invoke(objArr[i], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e) {
            throw ReflectionHelper.access$300(e);
        }
    }

    @Override // com.google.gson.internal.reflect.ReflectionHelper$RecordHelper
    public String[] getRecordComponentNames(Class<?> cls) {
        try {
            Object[] objArr = (Object[]) this.getRecordComponents.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                strArr[i] = (String) this.getName.invoke(objArr[i], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e) {
            throw ReflectionHelper.access$300(e);
        }
    }

    @Override // com.google.gson.internal.reflect.ReflectionHelper$RecordHelper
    public boolean isRecord(Class<?> cls) {
        try {
            return ((Boolean) this.isRecord.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e) {
            throw ReflectionHelper.access$300(e);
        }
    }

    public /* synthetic */ ReflectionHelper$RecordSupportedHelper(ReflectionHelper$1 reflectionHelper$1) throws NoSuchMethodException, ClassNotFoundException {
        this();
    }
}
