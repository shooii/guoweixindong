package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectiveTypeAdapterFactory$1<T> extends TypeAdapter<T> {
    final /* synthetic */ ReflectiveTypeAdapterFactory this$0;

    public ReflectiveTypeAdapterFactory$1(ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory) {
        this.this$0 = reflectiveTypeAdapterFactory;
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IOException {
        jsonReader.skipValue();
        return null;
    }

    public String toString() {
        return "AnonymousOrNonStaticLocalClassAdapter";
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t) throws IOException {
        jsonWriter.nullValue();
    }
}
