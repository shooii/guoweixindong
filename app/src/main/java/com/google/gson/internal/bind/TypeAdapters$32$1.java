package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: Add missing generic type declarations: [T1] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TypeAdapters$32$1<T1> extends TypeAdapter<T1> {
    final /* synthetic */ TypeAdapters$32 this$0;
    final /* synthetic */ Class val$requestedType;

    public TypeAdapters$32$1(TypeAdapters$32 typeAdapters$32, Class cls) {
        this.this$0 = typeAdapters$32;
        this.val$requestedType = cls;
    }

    @Override // com.google.gson.TypeAdapter
    public T1 read(JsonReader jsonReader) throws IOException {
        T1 t1 = (T1) this.this$0.val$typeAdapter.read(jsonReader);
        if (t1 == null || this.val$requestedType.isInstance(t1)) {
            return t1;
        }
        throw new JsonSyntaxException("Expected a " + this.val$requestedType.getName() + " but was " + t1.getClass().getName() + "; at path " + jsonReader.getPreviousPath());
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T1 t1) throws IOException {
        this.this$0.val$typeAdapter.write(jsonWriter, t1);
    }
}
