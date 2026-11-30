package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ReflectiveTypeAdapterFactory$Adapter<T, A> extends TypeAdapter<T> {
    private final ReflectiveTypeAdapterFactory$FieldsData fieldsData;

    public ReflectiveTypeAdapterFactory$Adapter(ReflectiveTypeAdapterFactory$FieldsData reflectiveTypeAdapterFactory$FieldsData) {
        this.fieldsData = reflectiveTypeAdapterFactory$FieldsData;
    }

    public abstract A createAccumulator();

    public abstract T finalize(A a);

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        A aCreateAccumulator = createAccumulator();
        Map<String, ReflectiveTypeAdapterFactory$BoundField> map = this.fieldsData.deserializedFields;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField = map.get(jsonReader.nextName());
                if (reflectiveTypeAdapterFactory$BoundField == null) {
                    jsonReader.skipValue();
                } else {
                    readField(aCreateAccumulator, jsonReader, reflectiveTypeAdapterFactory$BoundField);
                }
            }
            jsonReader.endObject();
            return finalize(aCreateAccumulator);
        } catch (IllegalAccessException e) {
            throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
        } catch (IllegalStateException e2) {
            throw new JsonSyntaxException(e2);
        }
    }

    public abstract void readField(A a, JsonReader jsonReader, ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField) throws IllegalAccessException, IOException;

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t) throws IOException {
        if (t == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        try {
            Iterator<ReflectiveTypeAdapterFactory$BoundField> it = this.fieldsData.serializedFields.iterator();
            while (it.hasNext()) {
                it.next().write(jsonWriter, t);
            }
            jsonWriter.endObject();
        } catch (IllegalAccessException e) {
            throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
        }
    }
}
