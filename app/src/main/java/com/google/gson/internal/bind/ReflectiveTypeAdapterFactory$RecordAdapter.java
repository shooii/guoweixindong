package com.google.gson.internal.bind;

import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.stream.JsonReader;
import defpackage.uy4;
import defpackage.wf0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ReflectiveTypeAdapterFactory$RecordAdapter<T> extends ReflectiveTypeAdapterFactory$Adapter<T, Object[]> {
    static final Map<Class<?>, Object> PRIMITIVE_DEFAULTS = primitiveDefaults();
    private final Map<String, Integer> componentIndices;
    private final Constructor<T> constructor;
    private final Object[] constructorArgsDefaults;

    public ReflectiveTypeAdapterFactory$RecordAdapter(Class<T> cls, ReflectiveTypeAdapterFactory$FieldsData reflectiveTypeAdapterFactory$FieldsData, boolean z) {
        super(reflectiveTypeAdapterFactory$FieldsData);
        this.componentIndices = new HashMap();
        Constructor<T> canonicalRecordConstructor = ReflectionHelper.getCanonicalRecordConstructor(cls);
        this.constructor = canonicalRecordConstructor;
        if (z) {
            ReflectiveTypeAdapterFactory.access$000(null, canonicalRecordConstructor);
        } else {
            ReflectionHelper.makeAccessible(canonicalRecordConstructor);
        }
        String[] recordComponentNames = ReflectionHelper.getRecordComponentNames(cls);
        for (int i = 0; i < recordComponentNames.length; i++) {
            this.componentIndices.put(recordComponentNames[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.constructor.getParameterTypes();
        this.constructorArgsDefaults = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.constructorArgsDefaults[i2] = PRIMITIVE_DEFAULTS.get(parameterTypes[i2]);
        }
    }

    private static Map<Class<?>, Object> primitiveDefaults() {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        return map;
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
    /* JADX INFO: renamed from: createAccumulator, reason: avoid collision after fix types in other method */
    public Object[] createAccumulator2() {
        return (Object[]) this.constructorArgsDefaults.clone();
    }

    /* JADX INFO: renamed from: finalize, reason: avoid collision after fix types in other method */
    public T finalize2(Object[] objArr) {
        try {
            return this.constructor.newInstance(objArr);
        } catch (IllegalAccessException e) {
            throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
        } catch (IllegalArgumentException | InstantiationException e2) {
            throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.constructor) + "' with args " + Arrays.toString(objArr), e2);
        } catch (InvocationTargetException e3) {
            uy4.a("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.constructor) + "' with args " + Arrays.toString(objArr), e3.getCause());
            return null;
        }
    }

    /* JADX INFO: renamed from: readField, reason: avoid collision after fix types in other method */
    public void readField2(Object[] objArr, JsonReader jsonReader, ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField) throws IOException {
        Integer num = this.componentIndices.get(reflectiveTypeAdapterFactory$BoundField.fieldName);
        if (num != null) {
            reflectiveTypeAdapterFactory$BoundField.readIntoArray(jsonReader, num.intValue(), objArr);
        } else {
            wf0.a("Could not find the index in the constructor '", ReflectionHelper.constructorToString(this.constructor), "' for field with name '", reflectiveTypeAdapterFactory$BoundField.fieldName, "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
    public /* bridge */ /* synthetic */ Object[] createAccumulator() {
        return createAccumulator2();
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
    public /* bridge */ /* synthetic */ void readField(Object[] objArr, JsonReader jsonReader, ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField) throws IllegalAccessException, IOException {
        readField2(objArr, jsonReader, reflectiveTypeAdapterFactory$BoundField);
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
    public /* bridge */ /* synthetic */ Object finalize(Object[] objArr) {
        return finalize2(objArr);
    }
}
