package com.google.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class TypeAdapter$NullSafeTypeAdapter<T> extends TypeAdapter<T> {
    final /* synthetic */ TypeAdapter this$0;

    private TypeAdapter$NullSafeTypeAdapter(TypeAdapter typeAdapter) {
        this.this$0 = typeAdapter;
    }

    @Override // com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return (T) this.this$0.read(jsonReader);
        }
        jsonReader.nextNull();
        return null;
    }

    public String toString() {
        return "NullSafeTypeAdapter[" + this.this$0 + "]";
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t) throws IOException {
        if (t == null) {
            jsonWriter.nullValue();
        } else {
            this.this$0.write(jsonWriter, t);
        }
    }

    public /* synthetic */ TypeAdapter$NullSafeTypeAdapter(TypeAdapter typeAdapter, TypeAdapter$1 typeAdapter$1) {
        this(typeAdapter);
    }
}
