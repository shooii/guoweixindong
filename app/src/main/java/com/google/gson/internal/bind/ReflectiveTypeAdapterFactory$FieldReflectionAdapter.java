package com.google.gson.internal.bind;

import com.google.gson.internal.ObjectConstructor;
import com.google.gson.stream.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ReflectiveTypeAdapterFactory$FieldReflectionAdapter<T> extends ReflectiveTypeAdapterFactory$Adapter<T, T> {
    private final ObjectConstructor<T> constructor;

    public ReflectiveTypeAdapterFactory$FieldReflectionAdapter(ObjectConstructor<T> objectConstructor, ReflectiveTypeAdapterFactory$FieldsData reflectiveTypeAdapterFactory$FieldsData) {
        super(reflectiveTypeAdapterFactory$FieldsData);
        this.constructor = objectConstructor;
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
    public T createAccumulator() {
        return this.constructor.construct();
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
    public void readField(T t, JsonReader jsonReader, ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField) throws IllegalAccessException, IOException {
        reflectiveTypeAdapterFactory$BoundField.readIntoField(jsonReader, t);
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
    public T finalize(T t) {
        return t;
    }
}
